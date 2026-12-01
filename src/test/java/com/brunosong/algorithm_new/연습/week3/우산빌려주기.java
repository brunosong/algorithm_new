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
 * [문제] 우산빌려주기 (12-01, 그리디)
 * 비슷한 원래 문제: 프로그래머스 "체육복". 지문과 데이터는 새로 만들었습니다.
 * 목표 시간: 40분. 넘기면 D:\SideProject\algorithm_new\풀이 를 봅니다.
 * 확인: IntelliJ에서 클래스 옆 실행 버튼, 또는 mvnw test -Dtest=우산빌려주기
 * 테스트: 예제와 경계값, 큰 입력(시간 제한), 추가 케이스 25개. 전부 통과해야 푼 것입니다.
 *
 * 비 오는 날 학생 n명(1번 ~ n번)이 우산을 하나씩 가져와야 합니다. lost에 있는 학생은 우산을 잃어버렸고, reserve에 있는 학생은 우산을 하나 더 가져왔습니다.
 * 여분 우산은 번호가 바로 앞이거나 바로 뒤인 학생에게만 빌려줄 수 있습니다. 여분을 가져온 학생이 자기 우산을 잃어버렸다면 여분은 자기가 쓰고, 남에게 빌려주지 못합니다.
 * 우산을 쓰고 집에 갈 수 있는 학생 수의 최댓값을 return 해 주세요.
 *
 * [제한사항]
 * - n은 2 이상 30 이하입니다.
 * - lost의 길이는 1 이상 n 이하, reserve의 길이는 0 이상 n 이하이고, 각각 안에 같은 번호는 없습니다.
 * - lost와 reserve는 정렬되어 있지 않을 수 있습니다.
 *
 * [입출력 예]
 *   입력                    result
 *   5, {2, 4}, {3}          4
 *   6, {1, 2, 3}, {2, 4}    5
 *   4, {4, 2}, {3, 1}       4
 *
 * [입출력 예 설명]
 * 입출력 예 #2: 2번은 여분을 자기가 씁니다. 4번이 3번에게 빌려주면 1번만 우산이 없어 5명입니다. 입출력 예 #3: 1번이 2번에게, 3번이 4번에게 빌려주면 4명 모두 갑니다.
 */
public class 우산빌려주기 {

    public int solution(int n, int[] lost, int[] reserve) {
        // 1 단계 : 학생별 우산 개수 (0번은 안씀)
        int[] umbrella = new int[n + 2];
        for (int i = 1; i <= n; i++) {
            umbrella[i] = 1;
        }

        for (int l : lost) {
            umbrella[l]--;
        }

        for (int r : reserve) {
            umbrella[r]++;
        }

        // 우산이 없는 학생에게 이웃이 빌려주기
        for (int i = 1; i <= n; i++) {
            if (umbrella[i] == 0) {  // 우산이 없으면
                if (umbrella[i - 1] == 2) { // 앞사람 한테 물어봄
                    umbrella[i - 1]--;
                    umbrella[i]++;
                } else if (umbrella[i + 1] == 2) {
                    umbrella[i + 1]--;
                    umbrella[i]++;
                }
            }
        }

        // 3단계: 우산 있는 학생 수 세기
        int cnt = 0;
        for (int i = 1; i <= n; i++) {
            if (umbrella[i] >= 1) {
                cnt++;
            }
        }
        return cnt;
    }

    // ---------------- 테스트 ----------------

    @Test void 예제1() { assertEquals(4, solution(5, new int[]{2, 4}, new int[]{3})); }
    @Test void 예제2() { assertEquals(5, solution(6, new int[]{1, 2, 3}, new int[]{2, 4})); }
    @Test void 예제3() { assertEquals(4, solution(4, new int[]{4, 2}, new int[]{3, 1})); }
    @Test void 자기것먼저() { assertEquals(3, solution(3, new int[]{2}, new int[]{2})); }
    @Test void 여분없음() { assertEquals(1, solution(3, new int[]{1, 3}, new int[]{})); }

    static Stream<Arguments> 추가케이스() {
        return Stream.of(
                Arguments.of(4, new int[]{3, 2, 4, 1}, new int[]{}, 0),
                Arguments.of(7, new int[]{5, 4, 7, 3, 2}, new int[]{1, 7}, 4),
                Arguments.of(9, new int[]{2, 7, 8}, new int[]{7, 9, 3, 8, 1, 6, 4, 2}, 9),
                Arguments.of(2, new int[]{1}, new int[]{1}, 2),
                Arguments.of(7, new int[]{5}, new int[]{3, 1, 6, 7}, 7),
                Arguments.of(6, new int[]{4, 1}, new int[]{1}, 5),
                Arguments.of(10, new int[]{2, 4, 10, 8, 6, 3, 1, 5, 7, 9}, new int[]{10, 1, 5, 4, 3, 9, 2, 8, 6}, 9),
                Arguments.of(4, new int[]{3, 1, 2}, new int[]{}, 1),
                Arguments.of(8, new int[]{7, 1, 2, 6, 3, 8}, new int[]{4, 3}, 3),
                Arguments.of(7, new int[]{6, 5}, new int[]{1, 7, 3, 2, 4, 5}, 7),
                Arguments.of(9, new int[]{1}, new int[]{6, 7, 5, 9, 1, 3}, 9),
                Arguments.of(12, new int[]{10, 1, 2, 7, 6, 4, 12, 8, 11, 9}, new int[]{3, 6}, 4),
                Arguments.of(11, new int[]{9, 3, 6, 5, 2, 7, 4, 1, 8}, new int[]{10, 8, 1, 9, 4, 6, 11, 2, 5, 7, 3}, 11),
                Arguments.of(5, new int[]{1, 3, 5, 4}, new int[]{3, 4, 1, 5, 2}, 5),
                Arguments.of(9, new int[]{2, 9, 6, 4, 5, 3, 8, 7, 1}, new int[]{8, 6, 1, 4}, 4),
                Arguments.of(5, new int[]{4, 1, 2, 3}, new int[]{4, 5}, 2),
                Arguments.of(5, new int[]{2, 4, 1, 3, 5}, new int[]{}, 0),
                Arguments.of(10, new int[]{6, 10, 1}, new int[]{7, 8, 2, 4, 1, 5, 10, 6, 3, 9}, 10),
                Arguments.of(9, new int[]{2, 7, 5, 6, 9, 1}, new int[]{1, 7, 3, 9, 5, 4, 8, 2, 6}, 9),
                Arguments.of(11, new int[]{1, 11, 8}, new int[]{3, 2, 8}, 10),
                Arguments.of(5, new int[]{2, 1, 4, 5}, new int[]{4, 2, 1, 3}, 4),
                Arguments.of(3, new int[]{3, 2, 1}, new int[]{}, 0),
                Arguments.of(9, new int[]{5, 2, 4, 8, 9, 6, 1}, new int[]{8, 5, 2, 3, 6}, 7),
                Arguments.of(2, new int[]{2, 1}, new int[]{1, 2}, 2),
                Arguments.of(3, new int[]{3}, new int[]{2, 3}, 3)
        );
    }

    @ParameterizedTest(name = "[{index}] {arguments}")
    @MethodSource("추가케이스")
    void 추가케이스(int n, int[] lost, int[] reserve, int expected) {
        assertEquals(expected, solution(n, lost, reserve));
    }
}
