package com.brunosong.algorithm_new.연습.week3;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.*;
import java.util.stream.Stream;
// 풀이에 필요한 import는 직접 추가합니다.

import static org.junit.jupiter.api.Assertions.*;

/*
 * [문제] 거스름돈 (11-30, 그리디)
 * 비슷한 원래 문제: 백준 11047 "동전 0". 지문과 데이터는 새로 만들었습니다.
 * 목표 시간: 40분. 넘기면 D:\SideProject\algorithm_new\풀이 를 봅니다.
 * 확인: IntelliJ에서 클래스 옆 실행 버튼, 또는 mvnw test -Dtest=거스름돈
 * 테스트: 예제와 경계값, 큰 입력(시간 제한), 추가 케이스 25개. 전부 통과해야 푼 것입니다.
 *
 * 동전 종류 coins가 작은 것부터 주어집니다. 첫 동전은 1원이고, 각 동전은 바로 앞 동전의 배수입니다.
 * 동전은 종류마다 개수 제한 없이 쓸 수 있습니다. amount원을 거슬러 줄 때 필요한 동전 개수의 최솟값을 return 해 주세요.
 *
 * [제한사항]
 * - coins의 길이는 1 이상 10 이하이고, 동전은 1,000,000 이하입니다.
 * - amount는 0 이상 100,000,000 이하입니다.
 *
 * [입출력 예]
 *   입력                              result
 *   {1, 5, 10, 50, 100, 500}, 1260    6
 *   {1, 2, 4}, 7                      3
 *   {1, 10}, 0                        0
 *
 * [입출력 예 설명]
 * 입출력 예 #1: 500원 2개, 100원 2개, 50원 1개, 10원 1개로 6개입니다.
 */
public class 거스름돈 {

    public int solution(int[] coins, int amount) {
        int temp = amount;
        int idx = coins.length - 1;

        int cnt = 0;
        while (temp > 0) {
            int num = temp / coins[idx];
            if (num > 0) {
                cnt += num;
                temp = temp - (num * coins[idx]);
            }
            idx--;
        }
        return cnt;
    }

    // ---------------- 테스트 ----------------

    @Test void 예제1() { assertEquals(6, solution(new int[]{1, 5, 10, 50, 100, 500}, 1260)); }
    @Test void 예제2() { assertEquals(3, solution(new int[]{1, 2, 4}, 7)); }
    @Test void 예제3() { assertEquals(0, solution(new int[]{1, 10}, 0)); }
    @Test void 한종류() { assertEquals(37, solution(new int[]{1}, 37)); }
    @Test @Timeout(1) void 큰금액() { assertEquals(100, solution(new int[]{1, 10, 100, 1000, 10000, 100000, 1000000}, 100000000)); }

    static Stream<Arguments> 추가케이스() {
        return Stream.of(
                Arguments.of(new int[]{1, 2, 4}, 1940, 485),
                Arguments.of(new int[]{1}, 1619, 1619),
                Arguments.of(new int[]{1, 5, 25}, 1936, 80),
                Arguments.of(new int[]{1}, 1821, 1821),
                Arguments.of(new int[]{1}, 1110, 1110),
                Arguments.of(new int[]{1, 10, 100, 300}, 1025, 11),
                Arguments.of(new int[]{1, 5, 25, 50, 150, 300}, 1567, 11),
                Arguments.of(new int[]{1, 3, 15}, 1793, 123),
                Arguments.of(new int[]{1, 2}, 695, 348),
                Arguments.of(new int[]{1, 3}, 0, 0),
                Arguments.of(new int[]{1, 3, 30, 150, 300}, 1365, 10),
                Arguments.of(new int[]{1, 5}, 592, 120),
                Arguments.of(new int[]{1, 10}, 1288, 136),
                Arguments.of(new int[]{1, 10, 50, 250, 2500}, 1818, 17),
                Arguments.of(new int[]{1, 10, 20}, 311, 17),
                Arguments.of(new int[]{1, 2, 4}, 1720, 430),
                Arguments.of(new int[]{1, 2}, 1405, 703),
                Arguments.of(new int[]{1, 5, 15, 45, 450}, 968, 8),
                Arguments.of(new int[]{1, 10, 100}, 775, 19),
                Arguments.of(new int[]{1, 2}, 1928, 964),
                Arguments.of(new int[]{1, 3}, 1010, 338),
                Arguments.of(new int[]{1, 5, 15, 30, 150, 300}, 216, 5),
                Arguments.of(new int[]{1, 10, 50, 250, 750, 3750}, 678, 15),
                Arguments.of(new int[]{1, 5, 50, 500, 2500}, 13, 5),
                Arguments.of(new int[]{1}, 439, 439)
        );
    }

    @ParameterizedTest(name = "[{index}] {arguments}")
    @MethodSource("추가케이스")
    void 추가케이스(int[] coins, int amount, int expected) {
        assertEquals(expected, solution(coins, amount));
    }
}
