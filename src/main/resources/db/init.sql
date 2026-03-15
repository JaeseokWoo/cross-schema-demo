-- public 스키마 테이블 (Spring JPA ddl-auto로 생성해도 되지만 명시적으로)
CREATE TABLE IF NOT EXISTS public.member (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(200) NOT NULL,
    phone VARCHAR(20),
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS public.address (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    address VARCHAR(500) NOT NULL,
    detail VARCHAR(200),
    zipcode VARCHAR(10),
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS public.payment_method (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    card_number VARCHAR(20) NOT NULL,
    card_holder VARCHAR(100) NOT NULL,
    expiry_date VARCHAR(10) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

-- archive 스키마 생성
CREATE SCHEMA IF NOT EXISTS archive;

-- archive 스키마 테이블 (원본 + archived_at 컬럼)
CREATE TABLE IF NOT EXISTS archive.member (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(200) NOT NULL,
    phone VARCHAR(20),
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    archived_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS archive.address (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    address VARCHAR(500) NOT NULL,
    detail VARCHAR(200),
    zipcode VARCHAR(10),
    created_at TIMESTAMP NOT NULL,
    archived_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS archive.payment_method (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    card_number VARCHAR(20) NOT NULL,
    card_holder VARCHAR(100) NOT NULL,
    expiry_date VARCHAR(10) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    archived_at TIMESTAMP NOT NULL DEFAULT NOW()
);

-- 테스트 데이터
INSERT INTO public.member (user_id, name, email, phone, status)
VALUES
    (1001, '홍길동', 'hong@example.com', '010-1234-5678', 'ACTIVE'),
    (1002, '김철수', 'kim@example.com', '010-9876-5432', 'ACTIVE');

INSERT INTO public.address (user_id, address, detail, zipcode)
VALUES
    (1001, '서울시 강남구 역삼동 123-45', '101동 202호', '06234'),
    (1001, '서울시 서초구 서초동 678-90', '오피스텔 301호', '06543'),
    (1002, '부산시 해운대구 우동 111-22', '해운대아파트 501호', '48094');

INSERT INTO public.payment_method (user_id, card_number, card_holder, expiry_date)
VALUES
    (1001, '1234-5678-9012-3456', '홍길동', '2027-12'),
    (1002, '9876-5432-1098-7654', '김철수', '2026-06');
