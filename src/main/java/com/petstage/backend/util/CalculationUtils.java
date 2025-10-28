package com.petstage.backend.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * 계산 관련 유틸리티 클래스
 * 
 * @author PetStage Team
 * @since 1.0.0
 */
public class CalculationUtils {

    private CalculationUtils() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * 두 숫자를 더한다 (null-safe)
     *
     * @param a 첫 번째 숫자
     * @param b 두 번째 숫자
     * @return 합계 (null인 경우 0으로 처리)
     */
    public static BigDecimal add(BigDecimal a, BigDecimal b) {
        BigDecimal valueA = a != null ? a : BigDecimal.ZERO;
        BigDecimal valueB = b != null ? b : BigDecimal.ZERO;
        return valueA.add(valueB);
    }

    /**
     * 두 숫자를 뺀다 (null-safe)
     *
     * @param a 첫 번째 숫자
     * @param b 두 번째 숫자
     * @return 차이 (null인 경우 0으로 처리)
     */
    public static BigDecimal subtract(BigDecimal a, BigDecimal b) {
        BigDecimal valueA = a != null ? a : BigDecimal.ZERO;
        BigDecimal valueB = b != null ? b : BigDecimal.ZERO;
        return valueA.subtract(valueB);
    }

    /**
     * 두 숫자를 곱한다 (null-safe)
     *
     * @param a 첫 번째 숫자
     * @param b 두 번째 숫자
     * @return 곱 (null인 경우 0으로 처리)
     */
    public static BigDecimal multiply(BigDecimal a, BigDecimal b) {
        BigDecimal valueA = a != null ? a : BigDecimal.ZERO;
        BigDecimal valueB = b != null ? b : BigDecimal.ZERO;
        return valueA.multiply(valueB);
    }

    /**
     * 두 숫자를 나눈다 (null-safe)
     *
     * @param dividend 나눠지는 수
     * @param divisor 나누는 수
     * @param scale 소수점 자리수
     * @param roundingMode 반올림 모드
     * @return 몫 (divisor가 0이거나 null인 경우 0 반환)
     */
    public static BigDecimal divide(BigDecimal dividend, BigDecimal divisor, int scale, RoundingMode roundingMode) {
        if (dividend == null || divisor == null || divisor.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return dividend.divide(divisor, scale, roundingMode);
    }

    /**
     * 퍼센트 계산 (value의 percentage%)
     * 예: calculatePercentage(100, 10) = 10 (100의 10%)
     *
     * @param value 기준 값
     * @param percentage 퍼센트 (10이면 10%)
     * @param scale 소수점 자리수
     * @return 계산된 값
     */
    public static BigDecimal calculatePercentage(BigDecimal value, BigDecimal percentage, int scale) {
        if (value == null || percentage == null) {
            return BigDecimal.ZERO;
        }
        return value.multiply(percentage)
                .divide(BigDecimal.valueOf(100), scale, RoundingMode.HALF_UP);
    }

    /**
     * 할인가 계산
     * 예: calculateDiscountPrice(10000, 10) = 9000 (10% 할인)
     *
     * @param originalPrice 원가
     * @param discountRate 할인율 (10이면 10%)
     * @param scale 소수점 자리수
     * @return 할인된 가격
     */
    public static BigDecimal calculateDiscountPrice(BigDecimal originalPrice, BigDecimal discountRate, int scale) {
        if (originalPrice == null) {
            return BigDecimal.ZERO;
        }
        BigDecimal discountAmount = calculatePercentage(originalPrice, discountRate, scale);
        return originalPrice.subtract(discountAmount);
    }

    /**
     * 증가율 계산 (%)
     * 예: calculateIncreaseRate(100, 120) = 20 (20% 증가)
     *
     * @param oldValue 이전 값
     * @param newValue 새로운 값
     * @param scale 소수점 자리수
     * @return 증가율 (%)
     */
    public static BigDecimal calculateIncreaseRate(BigDecimal oldValue, BigDecimal newValue, int scale) {
        if (oldValue == null || newValue == null || oldValue.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        BigDecimal difference = newValue.subtract(oldValue);
        return difference.divide(oldValue, scale + 2, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .setScale(scale, RoundingMode.HALF_UP);
    }

    /**
     * 숫자 반올림
     *
     * @param value 값
     * @param scale 소수점 자리수
     * @return 반올림된 값
     */
    public static BigDecimal round(BigDecimal value, int scale) {
        if (value == null) {
            return BigDecimal.ZERO;
        }
        return value.setScale(scale, RoundingMode.HALF_UP);
    }

    /**
     * 숫자 올림
     *
     * @param value 값
     * @param scale 소수점 자리수
     * @return 올림된 값
     */
    public static BigDecimal roundUp(BigDecimal value, int scale) {
        if (value == null) {
            return BigDecimal.ZERO;
        }
        return value.setScale(scale, RoundingMode.CEILING);
    }

    /**
     * 숫자 내림
     *
     * @param value 값
     * @param scale 소수점 자리수
     * @return 내림된 값
     */
    public static BigDecimal roundDown(BigDecimal value, int scale) {
        if (value == null) {
            return BigDecimal.ZERO;
        }
        return value.setScale(scale, RoundingMode.FLOOR);
    }

    /**
     * 평균 계산
     *
     * @param values 숫자 리스트
     * @param scale 소수점 자리수
     * @return 평균값 (빈 리스트인 경우 0 반환)
     */
    public static BigDecimal average(List<BigDecimal> values, int scale) {
        if (values == null || values.isEmpty()) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal sum = values.stream()
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        long count = values.stream()
                .filter(Objects::nonNull)
                .count();
        
        if (count == 0) {
            return BigDecimal.ZERO;
        }
        
        return sum.divide(BigDecimal.valueOf(count), scale, RoundingMode.HALF_UP);
    }

    /**
     * 평균 계산 (가변 인자)
     *
     * @param scale 소수점 자리수
     * @param values 숫자들
     * @return 평균값
     */
    public static BigDecimal average(int scale, BigDecimal... values) {
        if (values == null || values.length == 0) {
            return BigDecimal.ZERO;
        }
        return average(Arrays.asList(values), scale);
    }

    /**
     * 합계 계산
     *
     * @param values 숫자 리스트
     * @return 합계
     */
    public static BigDecimal sum(List<BigDecimal> values) {
        if (values == null || values.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return values.stream()
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * 합계 계산 (가변 인자)
     *
     * @param values 숫자들
     * @return 합계
     */
    public static BigDecimal sum(BigDecimal... values) {
        if (values == null || values.length == 0) {
            return BigDecimal.ZERO;
        }
        return sum(Arrays.asList(values));
    }

    /**
     * 최솟값 찾기
     *
     * @param values 숫자 리스트
     * @return 최솟값 (빈 리스트인 경우 null 반환)
     */
    public static BigDecimal min(List<BigDecimal> values) {
        if (values == null || values.isEmpty()) {
            return null;
        }
        return values.stream()
                .filter(Objects::nonNull)
                .min(BigDecimal::compareTo)
                .orElse(null);
    }

    /**
     * 최댓값 찾기
     *
     * @param values 숫자 리스트
     * @return 최댓값 (빈 리스트인 경우 null 반환)
     */
    public static BigDecimal max(List<BigDecimal> values) {
        if (values == null || values.isEmpty()) {
            return null;
        }
        return values.stream()
                .filter(Objects::nonNull)
                .max(BigDecimal::compareTo)
                .orElse(null);
    }

    /**
     * 범위 내 값인지 확인
     *
     * @param value 확인할 값
     * @param min 최솟값
     * @param max 최댓값
     * @return 범위 내에 있으면 true
     */
    public static boolean isInRange(BigDecimal value, BigDecimal min, BigDecimal max) {
        if (value == null || min == null || max == null) {
            return false;
        }
        return value.compareTo(min) >= 0 && value.compareTo(max) <= 0;
    }

    /**
     * 0보다 큰지 확인
     *
     * @param value 확인할 값
     * @return 0보다 크면 true
     */
    public static boolean isPositive(BigDecimal value) {
        return value != null && value.compareTo(BigDecimal.ZERO) > 0;
    }

    /**
     * 0보다 작은지 확인
     *
     * @param value 확인할 값
     * @return 0보다 작으면 true
     */
    public static boolean isNegative(BigDecimal value) {
        return value != null && value.compareTo(BigDecimal.ZERO) < 0;
    }

    /**
     * 0인지 확인
     *
     * @param value 확인할 값
     * @return 0이면 true
     */
    public static boolean isZero(BigDecimal value) {
        return value != null && value.compareTo(BigDecimal.ZERO) == 0;
    }
}
