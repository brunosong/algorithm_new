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
 * [문제] 점수구간 (11-30, 이분 탐색)
 * 비슷한 원래 문제: 백준 10816 "숫자 카드 2". 지문과 데이터는 새로 만들었습니다.
 * 목표 시간: 40분. 넘기면 D:\SideProject\algorithm_new\풀이 를 봅니다.
 * 확인: IntelliJ에서 클래스 옆 실행 버튼, 또는 mvnw test -Dtest=점수구간
 * 테스트: 예제와 경계값, 큰 입력(시간 제한), 추가 케이스 25개. 전부 통과해야 푼 것입니다.
 *
 * 시험 점수 scores가 있습니다(정렬되어 있지 않습니다). 질문 queries[i]는 [lo, hi]이고, 점수가 lo 이상 hi 이하인 사람이 몇 명인지 묻습니다.
 * 질문마다 답을 구해 queries 순서대로 배열에 담아 return 해 주세요.
 *
 * [제한사항]
 * - scores의 길이는 1 이상 100,000 이하이고, 점수는 0 이상 1,000,000,000 이하입니다.
 * - queries의 길이는 1 이상 100,000 이하이고, 0 <= lo <= hi <= 1,000,000,000입니다.
 * - 질문마다 scores를 처음부터 끝까지 세면 100,000 x 100,000번이라 시간 안에 안 끝납니다.
 *
 * [입출력 예]
 *   입력                                                                   result
 *   {70, 85, 85, 90, 60, 100}, {{80, 90}, {0, 59}, {85, 85}, {60, 100}}    {3, 0, 2, 6}
 *   {5}, {{5, 5}, {6, 10}}                                                 {1, 0}
 *   {3, 1, 2, 3, 3}, {{3, 3}, {1, 2}}                                      {3, 2}
 *
 * [입출력 예 설명]
 * 입출력 예 #1: 80 이상 90 이하는 85, 85, 90으로 3명입니다. 59 이하는 없고, 정확히 85점은 2명, 60 이상 100 이하는 6명 전부입니다.
 */
public class 점수구간 {

    public int[] solution(int[] scores, int[][] queries) {
        // 여기에 풀이를 작성합니다.
        Arrays.sort(scores);

        int idx = 0;
        int[] result = new int[queries.length];
        for (int[] q : queries) {
            int lo = q[0];
            int hi = q[1];

            int p1 = 0;
            int p2 = scores.length - 1;
            while (p1 <= p2) {
                if (lo <= scores[p1] && hi >= scores[p2]) {
                    break;
                }
                if (lo > scores[p1]) {
                    p1++;
                }
                if (hi < scores[p2]) {
                    p2--;
                }
            }
            result[idx++] = p2 - p1 + 1;
        }

        return result;
    }

    // ================= 정답 풀이 (이분 탐색) =================
    public int[] solution2(int[] scores, int[][] queries) {
        // 1. 이분 탐색은 정렬된 배열에서만 쓸 수 있으므로 먼저 정렬합니다.
        //    원본 배열을 건드리지 않으려고 복사해서 정렬합니다.
        int[] sorted = scores.clone();
        Arrays.sort(sorted);

        int[] result = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int lo = queries[i][0];
            int hi = queries[i][1];

            // 2. lo 이상인 값이 처음 나오는 위치
            int start = lowerBound(sorted, lo);

            // 3. hi보다 큰 값이 처음 나오는 위치
            //    점수는 정수라서 "hi보다 크다" == "hi + 1 이상"입니다.
            int end = lowerBound(sorted, hi + 1);

            // 4. [start, end) 구간에 있는 값들이 lo 이상 hi 이하인 점수들입니다.
            //    구간이 비어 있으면 start == end 라서 0이 나옵니다.
            result[i] = end - start;
        }

        return result;
    }

    /*
     * 정렬된 배열 arr에서 "x 이상인 값이 처음 나오는 위치"를 찾습니다.
     * x 이상인 값이 하나도 없으면 arr.length를 돌려줍니다.
     *
     * 예) arr = {60, 70, 85, 85, 90, 100}
     *     lowerBound(arr, 80)  -> 2   (85가 처음 나오는 곳)
     *     lowerBound(arr, 85)  -> 2   (같은 값이 여러 개면 맨 앞)
     *     lowerBound(arr, 91)  -> 5   (100이 있는 곳)
     *     lowerBound(arr, 200) -> 6   (없으면 배열 길이)
     *
     * 생각하는 방법:
     *   배열을 "x보다 작은 값들 | x 이상인 값들" 두 덩어리로 나눈다고 생각합니다.
     *   정렬되어 있으니 왼쪽은 전부 작고, 오른쪽은 전부 크거나 같습니다.
     *   우리가 찾는 건 그 경계선의 위치입니다.
     */
    private int lowerBound(int[] arr, int x) {
        // 답이 될 수 있는 범위는 0 ~ arr.length 입니다.
        // (전부 x보다 작으면 답이 arr.length 이므로 right를 length로 잡습니다.)
        int left = 0;
        int right = arr.length;

        // left == right 가 되면 후보가 하나로 좁혀진 것이니 멈춥니다.
        while (left < right) {
            // 가운데 위치를 봅니다.
            int mid = (left + right) / 2;

            if (arr[mid] >= x) {
                // mid 값이 x 이상이다.
                // -> 경계는 mid 이거나 그보다 왼쪽에 있다.
                // -> mid 자신도 답일 수 있으니 버리지 않고 right = mid.
                right = mid;
            } else {
                // mid 값이 x보다 작다.
                // -> mid 와 그 왼쪽은 전부 x보다 작으니 답이 될 수 없다.
                // -> mid 다음 칸부터 다시 찾는다.
                left = mid + 1;
            }
        }

        // 반복이 끝나면 left == right 이고, 그 위치가 경계입니다.
        return left;
    }

    // ---------------- 테스트 ----------------

    @Test void 정답_예제1() { assertArrayEquals(new int[]{3, 0, 2, 6}, solution2(new int[]{70, 85, 85, 90, 60, 100}, new int[][]{{80, 90}, {0, 59}, {85, 85}, {60, 100}})); }
    @Test void 정답_양끝값() { assertArrayEquals(new int[]{2, 1}, solution2(new int[]{0, 1000000000}, new int[][]{{0, 1000000000}, {1000000000, 1000000000}})); }
    @Test @Timeout(2) void 정답_큰입력() {
        int n = 100000; int[] s = new int[n];
        for (int i = 0; i < n; i++) s[i] = (int) ((long) i * 7919 % n);
        int[][] q = new int[n][]; int[] exp = new int[n];
        for (int i = 0; i < n; i++) { q[i] = new int[]{i, i + 999}; exp[i] = Math.min(i + 999, n - 1) - i + 1; }
        assertArrayEquals(exp, solution2(s, q));
    }
    @ParameterizedTest(name = "정답 [{index}] {arguments}")
    @MethodSource("추가케이스")
    void 정답_추가케이스(int[] scores, int[][] queries, int[] expected) {
        assertArrayEquals(expected, solution2(scores, queries));
    }

    @Test void 예제1() { assertArrayEquals(new int[]{3, 0, 2, 6}, solution(new int[]{70, 85, 85, 90, 60, 100}, new int[][]{{80, 90}, {0, 59}, {85, 85}, {60, 100}})); }
    @Test void 예제2() { assertArrayEquals(new int[]{1, 0}, solution(new int[]{5}, new int[][]{{5, 5}, {6, 10}})); }
    @Test void 예제3() { assertArrayEquals(new int[]{3, 2}, solution(new int[]{3, 1, 2, 3, 3}, new int[][]{{3, 3}, {1, 2}})); }
    @Test void 양끝값() { assertArrayEquals(new int[]{2, 1}, solution(new int[]{0, 1000000000}, new int[][]{{0, 1000000000}, {1000000000, 1000000000}})); }
    @Test @Timeout(2) void 큰입력() {
        int n = 100000; int[] s = new int[n];
        for (int i = 0; i < n; i++) s[i] = (int) ((long) i * 7919 % n);
        int[][] q = new int[n][]; int[] exp = new int[n];
        for (int i = 0; i < n; i++) { q[i] = new int[]{i, i + 999}; exp[i] = Math.min(i + 999, n - 1) - i + 1; }
        assertArrayEquals(exp, solution(s, q));
    }

    static Stream<Arguments> 추가케이스() {
        return Stream.of(
                Arguments.of(new int[]{15, 5, 5, 9, 17, 4, 10, 13}, new int[][]{{9, 13}, {18, 21}, {4, 8}}, new int[]{3, 0, 3}),
                Arguments.of(new int[]{18}, new int[][]{{4, 20}, {8, 10}, {4, 7}, {3, 9}, {5, 8}}, new int[]{1, 0, 0, 0, 0}),
                Arguments.of(new int[]{1, 14, 18, 4, 1, 2, 0, 4, 10, 18, 3, 6}, new int[][]{{18, 20}, {3, 15}, {9, 10}, {3, 3}, {5, 6}}, new int[]{2, 6, 1, 1, 1}),
                Arguments.of(new int[]{15, 20, 16, 8, 1, 2, 1, 16, 17, 3}, new int[][]{{0, 10}, {2, 15}, {15, 21}}, new int[]{5, 4, 5}),
                Arguments.of(new int[]{12, 10, 1, 10}, new int[][]{{3, 4}}, new int[]{0}),
                Arguments.of(new int[]{3, 16, 2, 20, 13, 8, 7, 7}, new int[][]{{3, 18}, {1, 3}}, new int[]{6, 2}),
                Arguments.of(new int[]{6, 5, 5, 8, 17}, new int[][]{{4, 11}, {4, 20}, {1, 12}}, new int[]{4, 5, 4}),
                Arguments.of(new int[]{17, 20, 20, 6}, new int[][]{{1, 16}, {6, 17}, {11, 17}, {12, 16}}, new int[]{1, 2, 1, 0}),
                Arguments.of(new int[]{8, 11, 19, 18, 12, 18, 3, 19}, new int[][]{{12, 12}, {3, 9}, {3, 22}, {6, 8}}, new int[]{1, 2, 8, 1}),
                Arguments.of(new int[]{16, 2, 4, 11, 2, 0, 7}, new int[][]{{5, 19}, {0, 20}, {9, 22}, {9, 17}, {7, 11}}, new int[]{3, 7, 2, 2, 2}),
                Arguments.of(new int[]{0, 2, 20, 6, 18, 9, 7, 8, 11}, new int[][]{{15, 21}, {3, 10}, {5, 15}, {4, 14}}, new int[]{2, 4, 5, 5}),
                Arguments.of(new int[]{16, 16, 9, 16, 14, 1, 6, 18, 7, 2}, new int[][]{{15, 19}, {2, 18}, {9, 22}}, new int[]{4, 9, 6}),
                Arguments.of(new int[]{7, 8, 0}, new int[][]{{7, 20}, {10, 19}, {6, 19}, {9, 12}}, new int[]{2, 0, 2, 0}),
                Arguments.of(new int[]{3, 1, 12, 18, 8, 5, 10, 5, 1}, new int[][]{{3, 20}}, new int[]{7}),
                Arguments.of(new int[]{19, 19, 9, 1, 5, 5, 8, 6, 14, 4, 11}, new int[][]{{1, 5}, {8, 20}, {20, 21}, {1, 7}}, new int[]{4, 6, 0, 5}),
                Arguments.of(new int[]{11, 15, 9, 15, 11, 18, 1, 16}, new int[][]{{2, 18}, {4, 6}, {0, 17}, {4, 4}, {7, 20}}, new int[]{7, 0, 7, 0, 7}),
                Arguments.of(new int[]{11, 1, 5, 0}, new int[][]{{7, 17}}, new int[]{1}),
                Arguments.of(new int[]{16, 0}, new int[][]{{1, 20}}, new int[]{1}),
                Arguments.of(new int[]{18, 6, 10, 9, 10}, new int[][]{{5, 16}, {6, 6}, {3, 4}, {2, 13}, {12, 15}}, new int[]{4, 1, 0, 4, 0}),
                Arguments.of(new int[]{12, 16, 4, 18, 3, 8, 2, 10}, new int[][]{{8, 20}, {3, 19}}, new int[]{5, 7}),
                Arguments.of(new int[]{19, 3, 2, 10, 11, 1, 14, 9, 0, 5}, new int[][]{{7, 21}}, new int[]{5}),
                Arguments.of(new int[]{15, 7, 18, 12, 9, 17, 12, 3}, new int[][]{{1, 5}, {2, 8}, {6, 10}}, new int[]{1, 2, 2}),
                Arguments.of(new int[]{4, 13}, new int[][]{{4, 14}, {1, 12}, {6, 22}, {5, 16}}, new int[]{2, 1, 1, 1}),
                Arguments.of(new int[]{11, 12, 20, 2}, new int[][]{{9, 12}, {12, 14}, {4, 5}}, new int[]{2, 1, 0}),
                Arguments.of(new int[]{8, 3, 14, 1, 16}, new int[][]{{11, 18}, {12, 15}, {8, 21}, {2, 20}, {0, 1}}, new int[]{2, 1, 3, 4, 1})
        );
    }

    @ParameterizedTest(name = "[{index}] {arguments}")
    @MethodSource("추가케이스")
    void 추가케이스(int[] scores, int[][] queries, int[] expected) {
        assertArrayEquals(expected, solution(scores, queries));
    }
}
