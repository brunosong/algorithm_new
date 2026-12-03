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
 * [문제] 강의실예약 (12-03, 그리디)
 * 비슷한 원래 문제: 백준 1931 "회의실 배정". 지문과 데이터는 새로 만들었습니다.
 * 목표 시간: 40분. 넘기면 D:\SideProject\algorithm_new\풀이 를 봅니다.
 * 확인: IntelliJ에서 클래스 옆 실행 버튼, 또는 mvnw test -Dtest=강의실예약
 * 테스트: 예제와 경계값, 큰 입력(시간 제한), 추가 케이스 25개. 전부 통과해야 푼 것입니다.
 *
 * 강의실 하나에 예약 신청 meetings가 들어왔습니다. meetings[i]는 [시작 시각, 끝 시각]입니다.
 * 한 예약이 끝나는 시각에 다음 예약을 바로 시작할 수 있습니다. 시작 시각과 끝 시각이 같은 예약도 있고, 이런 예약은 그 시각에 잠깐 쓰고 바로 비웁니다.
 * 서로 겹치지 않게 받을 수 있는 예약 수의 최댓값을 return 해 주세요.
 *
 * [제한사항]
 * - meetings의 길이는 1 이상 100,000 이하입니다.
 * - 0 <= 시작 시각 <= 끝 시각 <= 1,000,000,000입니다.
 *
 * [입출력 예]
 *   입력                                        result
 *   {{1, 3}, {2, 5}, {3, 6}, {6, 8}, {4, 7}}    3
 *   {{0, 10}, {1, 2}, {2, 3}}                   2
 *   {{2, 2}, {1, 2}, {2, 2}}                    3
 *
 * [입출력 예 설명]
 * 입출력 예 #1: [1, 3], [3, 6], [6, 8]을 받으면 3개입니다. 입출력 예 #3: [1, 2]를 받고 2시에 [2, 2]를 두 번 받아 3개입니다.
 */
public class 강의실예약 {

    public int solution(int[][] meetings) {
        List<int[]> list = new ArrayList<>();
        for (int[] a : meetings) {
            list.add(a);
        }

        list.sort((a,b) -> {
            if (a[1] == b[1]) {
                return  a[0] - b[0];
            }
            return a[1] - b[1];
        });

        int cnt = 1;
        int[] last = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            int[] ints = list.get(i);
            if (last[1] > ints[0]) {
                continue;
            }
            cnt++;
            last = ints;
        }

        return cnt;
    }

    // ---------------- 테스트 ----------------

    @Test void 예제1() { assertEquals(3, solution(new int[][]{{1, 3}, {2, 5}, {3, 6}, {6, 8}, {4, 7}})); }
    @Test void 예제2() { assertEquals(2, solution(new int[][]{{0, 10}, {1, 2}, {2, 3}})); }
    @Test void 예제3() { assertEquals(3, solution(new int[][]{{2, 2}, {1, 2}, {2, 2}})); }
    @Test void 끝같은예약() { assertEquals(2, solution(new int[][]{{3, 3}, {1, 3}})); }
    @Test void 하나() { assertEquals(1, solution(new int[][]{{0, 1000000000}})); }
    @Test @Timeout(2) void 큰입력_한칸씩() {
        int n = 100000; int[][] m = new int[n][];
        for (int i = 0; i < n; i++) { int k = (int) ((long) i * 7919 % n); m[i] = new int[]{k, k + 1}; }
        assertEquals(100000, solution(m));
    }
    @Test @Timeout(2) void 큰입력_두칸씩() {
        int n = 100000; int[][] m = new int[n][];
        for (int i = 0; i < n; i++) { int k = (int) ((long) i * 7919 % n); m[i] = new int[]{k, k + 2}; }
        assertEquals(50000, solution(m));
    }

    static Stream<Arguments> 추가케이스() {
        return Stream.of(
                Arguments.of(new int[][]{{4, 5}, {8, 9}, {0, 4}, {1, 2}, {8, 8}, {0, 4}, {3, 8}}, 4),
                Arguments.of(new int[][]{{10, 14}, {8, 12}, {4, 9}, {7, 9}, {1, 5}, {6, 11}}, 3),
                Arguments.of(new int[][]{{5, 9}, {0, 4}, {7, 8}}, 2),
                Arguments.of(new int[][]{{12, 16}, {12, 14}, {8, 12}, {3, 6}, {2, 2}, {4, 4}}, 4),
                Arguments.of(new int[][]{{10, 12}, {0, 3}, {6, 11}, {5, 10}, {6, 6}, {9, 9}, {2, 7}, {5, 9}, {6, 9}}, 5),
                Arguments.of(new int[][]{{5, 7}, {10, 10}, {9, 12}, {2, 4}, {7, 12}, {8, 10}}, 4),
                Arguments.of(new int[][]{{7, 9}, {10, 14}, {9, 13}, {1, 1}, {2, 5}, {9, 9}}, 5),
                Arguments.of(new int[][]{{9, 12}, {10, 13}, {5, 5}, {5, 9}, {0, 3}, {8, 8}, {4, 4}, {3, 7}, {0, 4}}, 5),
                Arguments.of(new int[][]{{3, 8}}, 1),
                Arguments.of(new int[][]{{11, 15}, {2, 3}, {11, 16}, {11, 11}, {10, 10}, {0, 1}, {8, 11}, {8, 10}, {1, 6}}, 6),
                Arguments.of(new int[][]{{0, 5}, {9, 14}, {7, 10}, {12, 14}, {5, 7}}, 4),
                Arguments.of(new int[][]{{2, 5}, {2, 2}, {4, 5}, {3, 7}}, 2),
                Arguments.of(new int[][]{{7, 12}, {8, 10}, {4, 9}, {3, 4}, {3, 5}}, 2),
                Arguments.of(new int[][]{{3, 3}, {9, 13}, {1, 2}, {0, 1}, {3, 5}, {12, 16}}, 5),
                Arguments.of(new int[][]{{1, 6}, {10, 12}, {8, 10}}, 3),
                Arguments.of(new int[][]{{1, 1}, {5, 8}, {8, 10}, {5, 5}, {7, 9}, {6, 6}, {1, 6}}, 4),
                Arguments.of(new int[][]{{6, 11}}, 1),
                Arguments.of(new int[][]{{2, 4}, {0, 5}, {10, 13}, {7, 7}}, 3),
                Arguments.of(new int[][]{{11, 15}, {3, 4}, {4, 8}, {7, 11}, {11, 13}, {0, 1}, {9, 10}}, 5),
                Arguments.of(new int[][]{{7, 11}}, 1),
                Arguments.of(new int[][]{{8, 11}, {11, 12}, {7, 9}, {6, 11}, {3, 6}, {5, 8}}, 3),
                Arguments.of(new int[][]{{6, 7}, {11, 11}, {0, 0}}, 3),
                Arguments.of(new int[][]{{9, 12}, {5, 5}, {1, 6}, {10, 12}, {2, 3}, {5, 7}, {7, 11}, {12, 17}, {9, 10}}, 6),
                Arguments.of(new int[][]{{1, 4}, {2, 4}}, 1),
                Arguments.of(new int[][]{{2, 7}, {3, 7}, {8, 11}, {3, 3}, {10, 11}, {1, 2}, {5, 10}}, 4)
        );
    }

    @ParameterizedTest(name = "[{index}] {arguments}")
    @MethodSource("추가케이스")
    void 추가케이스(int[][] meetings, int expected) {
        assertEquals(expected, solution(meetings));
    }
}
