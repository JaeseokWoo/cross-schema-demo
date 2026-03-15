package com.example.demo.controller

import com.example.demo.entity.MemberStatus
import com.example.demo.repository.*
import com.example.demo.service.WithdrawalService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api")
class WithdrawalController(
    private val withdrawalService: WithdrawalService,
    private val memberRepository: MemberRepository,
    private val addressRepository: AddressRepository,
    private val paymentMethodRepository: PaymentMethodRepository,
    private val archivedMemberRepository: ArchivedMemberRepository,
    private val archivedAddressRepository: ArchivedAddressRepository,
    private val archivedPaymentMethodRepository: ArchivedPaymentMethodRepository,
) {
    /**
     * 회원 탈퇴 실행
     * POST /api/withdraw/1001
     */
    @PostMapping("/withdraw/{userId}")
    fun withdraw(@PathVariable userId: Long): ResponseEntity<Map<String, Any>> {
        withdrawalService.withdraw(userId)
        return ResponseEntity.ok(mapOf(
            "message" to "회원 탈퇴 완료",
            "userId" to userId,
        ))
    }

    /**
     * 롤백 테스트 - archive 저장 후 예외 발생, 전체 롤백 확인
     * POST /api/withdraw-with-error/1002
     */
    @PostMapping("/withdraw-with-error/{userId}")
    fun withdrawWithError(@PathVariable userId: Long): ResponseEntity<Map<String, Any>> {
        return try {
            withdrawalService.withdrawWithError(userId)
            ResponseEntity.ok(mapOf("message" to "완료"))
        } catch (e: Exception) {
            ResponseEntity.ok(mapOf(
                "message" to "예외 발생 → 트랜잭션 롤백됨",
                "error" to (e.message ?: "unknown"),
                "userId" to userId,
            ))
        }
    }

    /**
     * 전체 데이터 조회 (public + archive)
     * GET /api/data
     */
    @GetMapping("/data")
    fun getAllData(): ResponseEntity<Map<String, Any>> {
        return ResponseEntity.ok(mapOf(
            "public" to mapOf(
                "members" to memberRepository.findAll().map {
                    mapOf("userId" to it.userId, "name" to it.name, "email" to it.email,
                        "phone" to it.phone, "status" to it.status)
                },
                "addresses" to addressRepository.findAll().map {
                    mapOf("userId" to it.userId, "address" to it.address,
                        "detail" to it.detail, "zipcode" to it.zipcode)
                },
                "paymentMethods" to paymentMethodRepository.findAll().map {
                    mapOf("userId" to it.userId, "cardNumber" to it.cardNumber,
                        "cardHolder" to it.cardHolder)
                },
            ),
            "archive" to mapOf(
                "members" to archivedMemberRepository.findAll().map {
                    mapOf("userId" to it.userId, "name" to it.name, "email" to it.email,
                        "phone" to it.phone, "archivedAt" to it.archivedAt)
                },
                "addresses" to archivedAddressRepository.findAll().map {
                    mapOf("userId" to it.userId, "address" to it.address,
                        "detail" to it.detail, "archivedAt" to it.archivedAt)
                },
                "paymentMethods" to archivedPaymentMethodRepository.findAll().map {
                    mapOf("userId" to it.userId, "cardNumber" to it.cardNumber,
                        "cardHolder" to it.cardHolder, "archivedAt" to it.archivedAt)
                },
            ),
        ))
    }
}
