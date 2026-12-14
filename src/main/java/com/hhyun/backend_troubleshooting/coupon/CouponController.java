package com.hhyun.backend_troubleshooting.coupon;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;

    @PostMapping("/coupons/{couponId}/issue")
    public void issue(@PathVariable Long couponId) {
        couponService.issue(couponId);
    }
}