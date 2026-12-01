package com.brunosong.algorithm_new.연습.week3;

import lombok.extern.slf4j.Slf4j;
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
 * [문제] 창구심사 (12-01, 이분 탐색)
 * 비슷한 원래 문제: 프로그래머스 "입국심사". 지문과 데이터는 새로 만들었습니다.
 * 목표 시간: 40분. 넘기면 D:\SideProject\algorithm_new\풀이 를 봅니다.
 * 확인: IntelliJ에서 클래스 옆 실행 버튼, 또는 mvnw test -Dtest=창구심사
 * 테스트: 예제와 경계값, 큰 입력(시간 제한), 추가 케이스 25개. 전부 통과해야 푼 것입니다.
 *
 * n명이 심사를 기다립니다. 창구가 times.length개 있고, i번 창구는 한 명을 심사하는 데 times[i]분이 걸립니다.
 * 처음에는 모든 창구가 비어 있고, 한 창구는 한 번에 한 명만 봅니다. 사람은 빈 창구로 바로 가도 되고, 더 빠른 창구가 빌 때까지 기다렸다 가도 됩니다.
 * 모든 사람이 심사를 마치는 가장 빠른 시각을 return 해 주세요.
 *
 * [제한사항]
 * - n은 1 이상 1,000,000,000 이하입니다.
 * - times의 길이는 1 이상 100,000 이하이고, 각 값은 1 이상 1,000,000,000 이하입니다.
 * - 답은 int 범위를 넘을 수 있습니다. 중간 계산이 long 범위를 넘지 않는지도 생각해 봅니다.
 *
 * [입출력 예]
 *   입력             result
 *   5, {3, 8}        12
 *   1, {4, 2, 9}     2
 *   10, {1, 1, 1}    4
 *
 * [입출력 예 설명]
 * 입출력 예 #1: 12분이면 3분 창구가 4명, 8분 창구가 1명을 봐서 5명이 끝납니다. 11분이면 3명 + 1명 = 4명뿐입니다.
 */
@Slf4j
public class 창구심사 {

    public long solution(int n, int[] times) {
        int minTime = times[0];
        for (int t : times) {
            minTime = Math.min(minTime, t);
        }

        long left = 1;
        long right = (long) minTime * n;

        long answer = right;
        while (left <= right) {
            long  mid = left + (right - left) / 2;
            boolean b = canFinish(mid, n, times);
            if (b) {
                // 여기는 끝난다.
                answer = mid;
                right = mid - 1;
            } else {
                // 여기는 안되기 때문에 시간을 늘린다.
                left = mid + 1;
            }
        }
        return answer;
    }

    private boolean canFinish(long T, int n, int[] times) {
        long count = 0; // T분 동안 처리한 사람 수

        for (int t : times) {
            count += T / t;

            if (count >= n) {
                return true;
            }
        }
        return false;
    }

    // ---------------- 테스트 ----------------

    @Test void 예제1() { assertEquals(12L, solution(5, new int[]{3, 8})); }
    @Test void 예제2() { assertEquals(2L, solution(1, new int[]{4, 2, 9})); }
    @Test void 예제3() { assertEquals(4L, solution(10, new int[]{1, 1, 1})); }
    @Test void 한창구() { assertEquals(1000000000000000000L, solution(1000000000, new int[]{1000000000})); }
    @Test @Timeout(2) void 큰입력_창구많음() {
        int[] t = new int[100000]; Arrays.fill(t, 1000000000);
        assertEquals(10000000000000L, solution(1000000000, t));
    }
    @Test @Timeout(2) void 큰입력_합계넘침() {
        int[] t = new int[100000]; Arrays.fill(t, 1); t[0] = 1000000000;
        assertEquals(10001L, solution(1000000000, t));
    }

    static Stream<Arguments> 추가케이스() {
        return Stream.of(
                Arguments.of(32, new int[]{5, 11, 13, 27}, 81L),
                Arguments.of(33, new int[]{15, 18, 30, 10, 1}, 29L),
                Arguments.of(45, new int[]{6, 25, 19}, 175L),
                Arguments.of(15, new int[]{28}, 420L),
                Arguments.of(38, new int[]{27, 7}, 216L),
                Arguments.of(59, new int[]{2, 11}, 100L),
                Arguments.of(21, new int[]{15, 23, 21, 22, 23}, 92L),
                Arguments.of(12, new int[]{16, 7, 7, 12}, 32L),
                Arguments.of(25, new int[]{27, 1}, 25L),
                Arguments.of(49, new int[]{15, 12, 28, 18}, 210L),
                Arguments.of(30, new int[]{24, 14, 19}, 190L),
                Arguments.of(60, new int[]{10, 4, 25, 7, 4}, 80L),
                Arguments.of(43, new int[]{11, 1, 4}, 33L),
                Arguments.of(50, new int[]{27, 24, 26}, 432L),
                Arguments.of(30, new int[]{25}, 750L),
                Arguments.of(38, new int[]{29, 30}, 570L),
                Arguments.of(13, new int[]{28, 22}, 168L),
                Arguments.of(4, new int[]{11, 19, 12, 6, 18}, 12L),
                Arguments.of(30, new int[]{3, 5, 9, 15}, 45L),
                Arguments.of(34, new int[]{22, 14}, 294L),
                Arguments.of(8, new int[]{22, 22, 16, 5}, 25L),
                Arguments.of(40, new int[]{2, 2}, 40L),
                Arguments.of(15, new int[]{8, 9, 14, 17}, 45L),
                Arguments.of(40, new int[]{18}, 720L),
                Arguments.of(24, new int[]{24, 19, 13, 9}, 91L)
        );
    }

    @ParameterizedTest(name = "[{index}] {arguments}")
    @MethodSource("추가케이스")
    void 추가케이스(int n, int[] times, long expected) {
        assertEquals(expected, solution(n, times));
    }
}
