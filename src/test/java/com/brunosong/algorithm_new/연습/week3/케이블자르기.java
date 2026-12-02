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
 * [문제] 케이블자르기 (12-02, 이분 탐색)
 * 비슷한 원래 문제: 백준 1654 "랜선 자르기". 지문과 데이터는 새로 만들었습니다.
 * 목표 시간: 40분. 넘기면 D:\SideProject\algorithm_new\풀이 를 봅니다.
 * 확인: IntelliJ에서 클래스 옆 실행 버튼, 또는 mvnw test -Dtest=케이블자르기
 * 테스트: 예제와 경계값, 큰 입력(시간 제한), 추가 케이스 25개. 전부 통과해야 푼 것입니다.
 *
 * 길이가 제각각인 케이블 cables가 있습니다. 모든 조각의 길이가 같도록 잘라서, 그 길이짜리 조각을 n개 이상 만들려고 합니다.
 * 남는 자투리는 버리고, 케이블끼리 이어 붙일 수는 없습니다. 만들 수 있는 조각 길이(정수)의 최댓값을 return 해 주세요.
 *
 * [제한사항]
 * - cables의 길이는 1 이상 10,000 이하입니다.
 * - 각 케이블 길이는 1 이상 2,147,483,647(int 최댓값) 이하입니다.
 * - n은 1 이상 1,000,000 이하이고, 길이 1로 자르면 항상 n개 이상 나옵니다.
 *
 * [입출력 예]
 *   입력               result
 *   {90, 70, 50}, 6    30
 *   {10}, 3            3
 *   {5, 5, 5}, 1       5
 *
 * [입출력 예 설명]
 * 입출력 예 #1: 30으로 자르면 3 + 2 + 1 = 6조각입니다. 31로 자르면 2 + 2 + 1 = 5조각이라 모자랍니다.
 */
public class 케이블자르기 {

    public int solution(int[] cables, int n) {
        long left = 1;
        long right = Arrays.stream(cables).max().getAsInt();

        long answer = 0;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            if (isFinish(mid, cables, n)) {
                answer = mid;

                left = mid + 1;
            } else {

                right = mid - 1;
            }
        }
        return (int) answer;
    }

    public boolean isFinish(long mid, int[] cables, int n) {
        long cnt = 0;
        for (int x : cables) {
            cnt += x / mid;
            if (cnt >= n) {
                return true;
            }
        }
        return false;
    }

    // ---------------- 테스트 ----------------

    @Test void 예제1() { assertEquals(30, solution(new int[]{90, 70, 50}, 6)); }
    @Test void 예제2() { assertEquals(3, solution(new int[]{10}, 3)); }
    @Test void 예제3() { assertEquals(5, solution(new int[]{5, 5, 5}, 1)); }
    @Test void int최댓값() { assertEquals(2147483647, solution(new int[]{2147483647}, 1)); }
    @Test @Timeout(2) void 큰입력() {
        int[] c = new int[10000]; Arrays.fill(c, Integer.MAX_VALUE);
        assertEquals(21474836, solution(c, 1000000));
    }

    static Stream<Arguments> 추가케이스() {
        return Stream.of(
                Arguments.of(new int[]{230, 192, 257, 31, 167}, 25, 32),
                Arguments.of(new int[]{46, 35}, 58, 1),
                Arguments.of(new int[]{225, 73, 182, 98}, 1, 225),
                Arguments.of(new int[]{264, 290, 290, 159, 146}, 2, 290),
                Arguments.of(new int[]{103, 64, 199, 282, 19, 29}, 49, 13),
                Arguments.of(new int[]{214}, 38, 5),
                Arguments.of(new int[]{72, 138, 126, 230, 267}, 54, 14),
                Arguments.of(new int[]{163, 229, 159, 81, 36}, 31, 20),
                Arguments.of(new int[]{217, 213}, 53, 8),
                Arguments.of(new int[]{229, 97}, 30, 10),
                Arguments.of(new int[]{73, 241, 55}, 43, 8),
                Arguments.of(new int[]{248, 158, 4, 300}, 53, 13),
                Arguments.of(new int[]{5, 261, 187, 216, 22}, 27, 23),
                Arguments.of(new int[]{280}, 26, 10),
                Arguments.of(new int[]{100, 31, 106, 163, 54, 259}, 3, 129),
                Arguments.of(new int[]{189, 117, 292, 126, 106, 255}, 40, 25),
                Arguments.of(new int[]{277, 287, 225, 127}, 13, 63),
                Arguments.of(new int[]{94, 16, 182}, 58, 4),
                Arguments.of(new int[]{95, 28, 89}, 53, 3),
                Arguments.of(new int[]{203, 34, 175, 154, 119}, 45, 14),
                Arguments.of(new int[]{218, 249, 212, 57, 100, 282}, 15, 62),
                Arguments.of(new int[]{297, 157, 166}, 28, 21),
                Arguments.of(new int[]{7}, 4, 1),
                Arguments.of(new int[]{49, 209}, 51, 4),
                Arguments.of(new int[]{278, 25, 52}, 9, 34)
        );
    }

    @ParameterizedTest(name = "[{index}] {arguments}")
    @MethodSource("추가케이스")
    void 추가케이스(int[] cables, int n, int expected) {
        assertEquals(expected, solution(cables, n));
    }
}
