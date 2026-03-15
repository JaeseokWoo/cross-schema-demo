package com.example.demo.service

import com.example.demo.entity.*
import com.example.demo.repository.*
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class WithdrawalService(
    private val memberRepository: MemberRepository,
    private val addressRepository: AddressRepository,
    private val paymentMethodRepository: PaymentMethodRepository,
    private val archivedMemberRepository: ArchivedMemberRepository,
    private val archivedAddressRepository: ArchivedAddressRepository,
    private val archivedPaymentMethodRepository: ArchivedPaymentMethodRepository,
) {
    private val log = LoggerFactory.getLogger(javaClass)

    /**
     * 회원 탈퇴 처리
     * - public 스키마에서 조회
     * - archive 스키마에 분리 보관
     * - public 스키마 마스킹
     * 
     * 핵심: 이 모든 작업이 하나의 @Transactional 안에서 처리됨
     */
    @Transactional
    fun withdraw(userId: Long) {
        log.info("=== 회원 탈퇴 시작: userId={} ===", userId)

        // 1. public에서 조회
        val member = memberRepository.findByUserId(userId)
            ?: throw IllegalArgumentException("회원을 찾을 수 없습니다: userId=$userId")

        val addresses = addressRepository.findAllByUserId(userId)
        val paymentMethods = paymentMethodRepository.findAllByUserId(userId)

        log.info("조회 완료 - member: {}, addresses: {}건, payments: {}건",
            member.name, addresses.size, paymentMethods.size)

        // 2. archive 스키마에 분리 보관
        archivedMemberRepository.save(
            ArchivedMember(
                userId = member.userId,
                name = member.name,
                email = member.email,
                phone = member.phone,
                status = member.status.name,
                createdAt = member.createdAt,
                updatedAt = member.updatedAt,
            )
        )

        archivedAddressRepository.saveAll(
            addresses.map { addr ->
                ArchivedAddress(
                    userId = addr.userId,
                    address = addr.address,
                    detail = addr.detail,
                    zipcode = addr.zipcode,
                    createdAt = addr.createdAt,
                )
            }
        )

        archivedPaymentMethodRepository.saveAll(
            paymentMethods.map { pm ->
                ArchivedPaymentMethod(
                    userId = pm.userId,
                    cardNumber = pm.cardNumber,
                    cardHolder = pm.cardHolder,
                    expiryDate = pm.expiryDate,
                    createdAt = pm.createdAt,
                )
            }
        )

        log.info("archive 스키마 저장 완료")

        // 3. public 스키마 마스킹
        member.name = "***"
        member.email = "***"
        member.phone = "***"
        member.status = MemberStatus.WITHDRAWN
        member.updatedAt = java.time.LocalDateTime.now()

        addresses.forEach { addr ->
            addr.address = "***"
            addr.detail = "***"
            addr.zipcode = "***"
        }

        paymentMethods.forEach { pm ->
            pm.cardNumber = "***"
            pm.cardHolder = "***"
            pm.expiryDate = "***"
        }

        log.info("public 스키마 마스킹 완료")
        log.info("=== 회원 탈퇴 완료: userId={} ===", userId)
    }

    /**
     * 트랜잭션 롤백 테스트
     * archive 저장 후 의도적으로 예외를 발생시켜 전체 롤백 확인
     */
    @Transactional
    fun withdrawWithError(userId: Long) {
        val member = memberRepository.findByUserId(userId)
            ?: throw IllegalArgumentException("회원을 찾을 수 없습니다: userId=$userId")

        // archive에 저장
        archivedMemberRepository.save(
            ArchivedMember(
                userId = member.userId,
                name = member.name,
                email = member.email,
                phone = member.phone,
                status = member.status.name,
                createdAt = member.createdAt,
                updatedAt = member.updatedAt,
            )
        )

        log.info("archive 저장 후 의도적 예외 발생!")
        throw RuntimeException("의도적 예외 - 롤백 테스트")
    }
}
