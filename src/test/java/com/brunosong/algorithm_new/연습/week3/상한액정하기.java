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
 * [문제] 상한액정하기 (12-04, 이분 탐색)
 * 비슷한 원래 문제: 백준 2512 "예산". 지문과 데이터는 새로 만들었습니다.
 * 목표 시간: 40분. 넘기면 D:\SideProject\algorithm_new\풀이 를 봅니다.
 * 확인: IntelliJ에서 클래스 옆 실행 버튼, 또는 mvnw test -Dtest=상한액정하기
 * 테스트: 예제와 경계값, 큰 입력(시간 제한), 추가 케이스 25개. 전부 통과해야 푼 것입니다.
 *
 * 지역마다 예산 요청 requests가 들어왔고, 전체 예산은 budget입니다.
 * 요청 합이 budget 이하이면 요청대로 다 주고, 이때는 가장 큰 요청 금액을 return 합니다.
 * 넘으면 상한액 C(정수)를 정해서 C 이하인 요청은 그대로, C보다 큰 요청은 C만 줍니다. 배정 합이 budget 이하가 되는 C 중 가장 큰 값을 return 해 주세요.
 *
 * [제한사항]
 * - requests의 길이는 1 이상 10,000 이하이고, 각 요청은 1 이상 100,000 이하입니다.
 * - budget은 requests의 길이 이상 1,000,000,000 이하입니다.
 *
 * [입출력 예]
 *   입력                      result
 *   {30, 70, 50, 100}, 200    60
 *   {10, 20}, 100             20
 *   {5, 5, 5}, 3              1
 *
 * [입출력 예 설명]
 * 입출력 예 #1: 요청 합 250이 200을 넘습니다. 상한 60이면 30 + 60 + 50 + 60 = 200이고, 61이면 202라 넘습니다.
 */
public class 상한액정하기 {

    public int solution(int[] requests, int budget) {

        Arrays.sort(requests);

        int left = 1;
        int right = requests[requests.length-1];

        int sum = Arrays.stream(requests).sum();
        if (sum <= budget) {
            return Arrays.stream(requests).max().getAsInt();
        }

        int answer = 0;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (isOk(mid, requests, budget)) {
                answer = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return answer;
    }

    public boolean isOk(int mid, int[] requests, int budget) {
        int sum = 0;
        for (int x : requests) {
            if (mid < x) {
                sum += mid;
            } else {
                sum += x;
            }
            if (sum > budget) return false;
        }
        return sum <= budget;
    }

    // ---------------- 테스트 ----------------

    @Test void 예제1() { assertEquals(60, solution(new int[]{30, 70, 50, 100}, 200)); }
    @Test void 예제2() { assertEquals(20, solution(new int[]{10, 20}, 100)); }
    @Test void 예제3() { assertEquals(1, solution(new int[]{5, 5, 5}, 3)); }
    @Test void 딱맞음() { assertEquals(60, solution(new int[]{40, 60}, 100)); }
    @Test @Timeout(1) void 큰입력() {
        int[] r = new int[10000]; Arrays.fill(r, 100000);
        assertEquals(100000, solution(r, 1000000000));
        assertEquals(50000, solution(r, 500000000));
    }

    static Stream<Arguments> 추가케이스() {
        return Stream.of(
                Arguments.of(new int[]{22, 35, 19}, 95, 35),
                Arguments.of(new int[]{49, 2, 52, 26, 49, 26, 60, 32}, 251, 41),
                Arguments.of(new int[]{46, 34}, 24, 12),
                Arguments.of(new int[]{17, 37, 10, 5, 35}, 72, 20),
                Arguments.of(new int[]{54, 9, 38, 39, 20, 20}, 75, 13),
                Arguments.of(new int[]{5, 57, 16, 23, 42, 30}, 192, 57),
                Arguments.of(new int[]{21, 3, 1}, 41, 21),
                Arguments.of(new int[]{53, 38, 46, 53, 32, 17, 27}, 61, 8),
                Arguments.of(new int[]{39, 50, 60, 22, 29, 50, 3, 7}, 218, 39),
                Arguments.of(new int[]{58, 58, 2, 4, 42}, 126, 40),
                Arguments.of(new int[]{4, 57, 52, 7}, 61, 25),
                Arguments.of(new int[]{51, 39, 10, 9, 4, 8, 13, 52}, 84, 13),
                Arguments.of(new int[]{19, 4, 39, 22, 17, 21}, 77, 14),
                Arguments.of(new int[]{19}, 24, 19),
                Arguments.of(new int[]{39, 10, 34, 25, 24, 3}, 32, 5),
                Arguments.of(new int[]{35}, 41, 35),
                Arguments.of(new int[]{10, 43, 7}, 40, 23),
                Arguments.of(new int[]{28}, 32, 28),
                Arguments.of(new int[]{3, 59, 7, 36, 7, 13, 3, 23}, 124, 34),
                Arguments.of(new int[]{46, 10, 8, 12, 24, 24, 44}, 54, 7),
                Arguments.of(new int[]{5, 25, 32, 45}, 50, 15),
                Arguments.of(new int[]{13, 45, 32, 54}, 5, 1),
                Arguments.of(new int[]{5, 57, 56, 8, 34, 55, 20}, 181, 38),
                Arguments.of(new int[]{47, 46, 34, 31, 33}, 64, 12),
                Arguments.of(new int[]{14, 4, 22, 8, 38, 27, 50, 44}, 75, 10)
        );
    }

    @ParameterizedTest(name = "[{index}] {arguments}")
    @MethodSource("추가케이스")
    void 추가케이스(int[] requests, int budget, int expected) {
        assertEquals(expected, solution(requests, budget));
    }
}
