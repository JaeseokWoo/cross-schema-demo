package com.example.demo.entity

import jakarta.persistence.*
import java.time.LocalDateTime

// =============================================
// archive 스키마 엔티티
// =============================================

@Entity
@Table(name = "member", schema = "archive")
class ArchivedMember(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val userId: Long,

    @Column(nullable = false, length = 100)
    val name: String,

    @Column(nullable = false, length = 200)
    val email: String,

    @Column(length = 20)
    val phone: String? = null,

    @Column(nullable = false, length = 20)
    val status: String,

    @Column(nullable = false)
    val createdAt: LocalDateTime,

    @Column(nullable = false)
    val updatedAt: LocalDateTime,

    @Column(nullable = false)
    val archivedAt: LocalDateTime = LocalDateTime.now(),
)

@Entity
@Table(name = "address", schema = "archive")
class ArchivedAddress(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val userId: Long,

    @Column(nullable = false, length = 500)
    val address: String,

    @Column(length = 200)
    val detail: String? = null,

    @Column(length = 10)
    val zipcode: String? = null,

    @Column(nullable = false)
    val createdAt: LocalDateTime,

    @Column(nullable = false)
    val archivedAt: LocalDateTime = LocalDateTime.now(),
)

@Entity
@Table(name = "payment_method", schema = "archive")
class ArchivedPaymentMethod(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val userId: Long,

    @Column(nullable = false, length = 20)
    val cardNumber: String,

    @Column(nullable = false, length = 100)
    val cardHolder: String,

    @Column(nullable = false, length = 10)
    val expiryDate: String,

    @Column(nullable = false)
    val createdAt: LocalDateTime,

    @Column(nullable = false)
    val archivedAt: LocalDateTime = LocalDateTime.now(),
)
