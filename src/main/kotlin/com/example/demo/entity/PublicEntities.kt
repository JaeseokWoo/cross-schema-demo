package com.example.demo.entity

import jakarta.persistence.*
import java.time.LocalDateTime

// =============================================
// public 스키마 엔티티
// =============================================

@Entity
@Table(name = "member", schema = "public")
class Member(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false, unique = true)
    val userId: Long,

    @Column(nullable = false, length = 100)
    var name: String,

    @Column(nullable = false, length = 200)
    var email: String,

    @Column(length = 20)
    var phone: String? = null,

    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    var status: MemberStatus = MemberStatus.ACTIVE,

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = false)
    var updatedAt: LocalDateTime = LocalDateTime.now(),
)

enum class MemberStatus {
    ACTIVE, WITHDRAWN
}

@Entity
@Table(name = "address", schema = "public")
class Address(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val userId: Long,

    @Column(nullable = false, length = 500)
    var address: String,

    @Column(length = 200)
    var detail: String? = null,

    @Column(length = 10)
    var zipcode: String? = null,

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
)

@Entity
@Table(name = "payment_method", schema = "public")
class PaymentMethod(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val userId: Long,

    @Column(nullable = false, length = 20)
    var cardNumber: String,

    @Column(nullable = false, length = 100)
    var cardHolder: String,

    @Column(nullable = false, length = 10)
    var expiryDate: String,

    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
)
