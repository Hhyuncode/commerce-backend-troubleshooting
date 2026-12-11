package com.hhyun.backend_troubleshooting.coupon;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

@SpringBootTest
class CouponServiceTest {

    @Autowired
    private CouponService couponService;

    @Autowired
    private CouponRepository couponRepository;

    private Long couponId;

    @BeforeEach
    void setUp() {
        Coupon saved = couponRepository.save(new Coupon("선착순 쿠폰", 100));
        couponId = saved.getId();
    }

    @AfterEach
    void tearDown() {
        couponRepository.deleteAll();
    }

    @Test
    void 동시에_1000명이_요청해도_100장만_발급된다() throws InterruptedException {
        int requestCount = 1000;
        ExecutorService executor = Executors.newFixedThreadPool(32);   // 작업자 32명
        CountDownLatch latch = new CountDownLatch(requestCount);       // 1000부터 카운트다운
        AtomicInteger successCount = new AtomicInteger();              // 성공 횟수

        for (int i = 0; i < requestCount; i++) {
            executor.submit(() -> {
                try {
                    couponService.issue(couponId);
                    successCount.incrementAndGet();
                } catch (Exception e) {
                    // 소진 예외는 정상적인 실패라 무시
                } finally {
                    latch.countDown();   // 성공이든 실패든 1개 끝남
                }
            });
        }

        latch.await();        // 1000개 다 끝날 때까지 대기
        executor.shutdown();  // 작업자 해산

        Coupon coupon = couponRepository.findById(couponId).orElseThrow();
        System.out.println("발급 성공 횟수: " + successCount.get());
        System.out.println("DB 남은 수량: " + coupon.getRemainingQuantity());
        assertThat(successCount.get()).isEqualTo(100);
        assertThat(coupon.getRemainingQuantity()).isEqualTo(0);
    }
}