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
 * [문제] 충전소설치 (12-03, 이분 탐색)
 * 비슷한 원래 문제: 백준 2110 "공유기 설치". 지문과 데이터는 새로 만들었습니다.
 * 목표 시간: 40분. 넘기면 D:\SideProject\algorithm_new\풀이 를 봅니다.
 * 확인: IntelliJ에서 클래스 옆 실행 버튼, 또는 mvnw test -Dtest=충전소설치
 * 테스트: 예제와 경계값, 큰 입력(시간 제한), 추가 케이스 25개. 전부 통과해야 푼 것입니다.
 *
 * 직선 도로 위에 충전소를 세울 수 있는 지점 spots가 좌표로 주어집니다(정렬되어 있지 않고, 같은 좌표는 없습니다).
 * 충전소 c개를 서로 다른 지점에 세웁니다. 가장 가까운 두 충전소 사이의 거리가 최대한 크도록 세울 때, 그 거리를 return 해 주세요.
 *
 * [제한사항]
 * - spots의 길이는 2 이상 200,000 이하입니다.
 * - 좌표는 0 이상 1,000,000,000 이하입니다.
 * - c는 2 이상 spots의 길이 이하입니다.
 *
 * [입출력 예]
 *   입력                   result
 *   {0, 3, 4, 10, 6}, 3    4
 *   {5, 1}, 2              4
 *   {0, 1, 2, 3, 4}, 5     1
 *
 * [입출력 예 설명]
 * 입출력 예 #1: 0, 4, 10에 세우면 가장 가까운 거리가 4입니다. 5 이상으로 띄우려면 0, 6 다음에 11 이상인 지점이 필요한데 없습니다.
 */
public class 충전소설치 {

    public int solution(int[] spots, int c) {

        Arrays.sort(spots);
        long left = 0;
        long right = Arrays.stream(spots).max().getAsInt();

        long answer = 0;
        while (left <= right) {
            long mid = (left + right) / 2;
            if (isOk(c, spots, mid)) {
                answer = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return (int)answer;
    }

    public boolean isOk(int n, int[] spots, long mid) {
        long cnt = 1;
        long last = spots[0];
        for (int i = 1; i < spots.length; i++) {
            if (spots[i] - last >= mid) {
                cnt++;
                last = spots[i];
            }
        }
        return cnt >= n;
    }

    // ---------------- 테스트 ----------------

    @Test void 예제1() { assertEquals(4, solution(new int[]{0, 3, 4, 10, 6}, 3)); }
    @Test void 예제2() { assertEquals(4, solution(new int[]{5, 1}, 2)); }
    @Test void 예제3() { assertEquals(1, solution(new int[]{0, 1, 2, 3, 4}, 5)); }
    @Test void 양끝두개() { assertEquals(1000000000, solution(new int[]{1000000000, 0, 500000000}, 2)); }
    @Test @Timeout(2) void 큰입력() {
        int n = 200000; int[] s = new int[n];
        for (int i = 0; i < n; i++) s[i] = (int) ((long) i * 7919 % n) * 5000;
        assertEquals(999995000, solution(s, 2));
        assertEquals(1000000, solution(s, 1000));
        assertEquals(5000, solution(s, n));
    }

    static Stream<Arguments> 추가케이스() {
        return Stream.of(
                Arguments.of(new int[]{8, 23, 38, 19, 35, 9, 33, 24}, 6, 2),
                Arguments.of(new int[]{14, 12, 37}, 3, 2),
                Arguments.of(new int[]{13, 21}, 2, 8),
                Arguments.of(new int[]{25, 33}, 2, 8),
                Arguments.of(new int[]{23, 30, 32, 14, 26, 15, 19}, 6, 2),
                Arguments.of(new int[]{18, 8, 13, 34, 20, 6}, 2, 28),
                Arguments.of(new int[]{22, 14, 13}, 3, 1),
                Arguments.of(new int[]{11, 3}, 2, 8),
                Arguments.of(new int[]{23, 27}, 2, 4),
                Arguments.of(new int[]{30, 14, 4, 0, 27, 34}, 5, 4),
                Arguments.of(new int[]{2, 0, 38}, 2, 38),
                Arguments.of(new int[]{19, 25, 27, 26, 0, 39, 17, 2}, 3, 19),
                Arguments.of(new int[]{29, 18, 13, 35, 4}, 3, 14),
                Arguments.of(new int[]{4, 39, 31, 14, 37}, 3, 10),
                Arguments.of(new int[]{39, 20, 8, 4, 15, 11, 26, 9}, 3, 16),
                Arguments.of(new int[]{36, 33}, 2, 3),
                Arguments.of(new int[]{19, 2, 21, 15, 24, 1}, 3, 9),
                Arguments.of(new int[]{22, 11, 20}, 2, 11),
                Arguments.of(new int[]{8, 36, 12}, 3, 4),
                Arguments.of(new int[]{13, 2, 15, 16, 3, 17}, 6, 1),
                Arguments.of(new int[]{40, 39}, 2, 1),
                Arguments.of(new int[]{0, 38}, 2, 38),
                Arguments.of(new int[]{10, 25, 38, 21}, 4, 4),
                Arguments.of(new int[]{36, 6, 7, 13, 30}, 4, 6),
                Arguments.of(new int[]{20, 2, 29, 4, 32, 15, 25}, 6, 3)
        );
    }

    @ParameterizedTest(name = "[{index}] {arguments}")
    @MethodSource("추가케이스")
    void 추가케이스(int[] spots, int c, int expected) {
        assertEquals(expected, solution(spots, c));
    }
}
