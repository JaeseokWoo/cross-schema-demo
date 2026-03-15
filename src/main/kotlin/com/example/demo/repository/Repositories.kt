package com.example.demo.repository

import com.example.demo.entity.*
import org.springframework.data.jpa.repository.JpaRepository

// public 스키마
interface MemberRepository : JpaRepository<Member, Long> {
    fun findByUserId(userId: Long): Member?
}

interface AddressRepository : JpaRepository<Address, Long> {
    fun findAllByUserId(userId: Long): List<Address>
}

interface PaymentMethodRepository : JpaRepository<PaymentMethod, Long> {
    fun findAllByUserId(userId: Long): List<PaymentMethod>
}

// archive 스키마
interface ArchivedMemberRepository : JpaRepository<ArchivedMember, Long>
interface ArchivedAddressRepository : JpaRepository<ArchivedAddress, Long>
interface ArchivedPaymentMethodRepository : JpaRepository<ArchivedPaymentMethod, Long>
