package com.hhyun.backend_troubleshooting.coupon;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter // JPA가 조회 시 빈 객체를 만들 때 사용. 프록시(다른 패키지의 자식 클래스)도 접근해야 해서 PROTECTED
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Coupon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int totalQuantity;
    private int remainingQuantity;

    public Coupon(String name, int totalQuantity) {
        this.name = name;
        this.totalQuantity = totalQuantity; // 발급 전이므로 남은 수량 = 총 수량 (외부에서 따로 받지 않음)
        this.remainingQuantity = totalQuantity;
    }

    public void decrease() {
        if (remainingQuantity <= 0) {
            throw new IllegalStateException("쿠폰이 모두 소진되었습니다");
        }
        remainingQuantity--;
    }
}