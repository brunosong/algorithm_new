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
 * [문제] 놀이기구탑승 (12-02, 그리디, 투 포인터)
 * 비슷한 원래 문제: 프로그래머스 "구명보트". 지문과 데이터는 새로 만들었습니다.
 * 목표 시간: 40분. 넘기면 D:\SideProject\algorithm_new\풀이 를 봅니다.
 * 확인: IntelliJ에서 클래스 옆 실행 버튼, 또는 mvnw test -Dtest=놀이기구탑승
 * 테스트: 예제와 경계값, 큰 입력(시간 제한), 추가 케이스 25개. 전부 통과해야 푼 것입니다.
 *
 * 놀이기구 한 칸에는 많아야 2명이 타고, 탄 사람의 몸무게 합이 limit 이하여야 합니다. people[i]는 i번째 사람의 몸무게입니다.
 * 모든 사람을 태우는 데 필요한 칸 수의 최솟값을 return 해 주세요.
 *
 * [제한사항]
 * - people의 길이는 1 이상 50,000 이하입니다.
 * - 몸무게와 limit은 40 이상 240 이하이고, 모든 사람의 몸무게는 limit 이하입니다.
 *
 * [입출력 예]
 *   입력                     result
 *   {60, 90, 40, 50}, 100    3
 *   {45, 45, 45}, 90         2
 *   {100, 100}, 200          1
 *
 * [입출력 예 설명]
 * 입출력 예 #1: 90은 누구와도 같이 못 탑니다. 40과 60이 같이 타고 50이 혼자 타면 3칸입니다.
 */
public class 놀이기구탑승 {

    public int solution(int[] people, int limit) {
        Arrays.sort(people);
        
        int lt = 0;
        int rt = people.length - 1;

        int cnt = 0;
        while (lt <= rt) {
            int sum = people[lt] + people[rt];
            if (limit < sum) {
                rt--;
                cnt++;
            } else {
                cnt++;
                lt++;
                rt--;
            }
        }
        return cnt;
    }

    // ---------------- 테스트 ----------------

    @Test void 예제1() { assertEquals(3, solution(new int[]{60, 90, 40, 50}, 100)); }
    @Test void 예제2() { assertEquals(2, solution(new int[]{45, 45, 45}, 90)); }
    @Test void 예제3() { assertEquals(1, solution(new int[]{100, 100}, 200)); }
    @Test void 한명() { assertEquals(1, solution(new int[]{120}, 120)); }
    @Test @Timeout(2) void 큰입력_다짝() {
        int[] p = new int[50000]; for (int i = 0; i < p.length; i++) p[i] = i % 2 == 0 ? 40 : 200;
        assertEquals(25000, solution(p, 240));
    }
    @Test @Timeout(2) void 큰입력_다혼자() {
        int[] p = new int[50000]; Arrays.fill(p, 200);
        assertEquals(50000, solution(p, 240));
    }

    static Stream<Arguments> 추가케이스() {
        return Stream.of(
                Arguments.of(new int[]{101, 120, 131, 87}, 140, 4),
                Arguments.of(new int[]{118, 102}, 212, 2),
                Arguments.of(new int[]{72, 95}, 128, 2),
                Arguments.of(new int[]{75, 62, 62, 43, 86, 74, 69, 63, 80, 55}, 99, 9),
                Arguments.of(new int[]{55, 53, 58, 42, 57, 53}, 66, 6),
                Arguments.of(new int[]{95, 65, 74, 96, 44, 133}, 137, 5),
                Arguments.of(new int[]{60, 62, 73}, 74, 3),
                Arguments.of(new int[]{40}, 40, 1),
                Arguments.of(new int[]{77, 47, 62, 41, 42, 90, 45, 77, 41}, 92, 7),
                Arguments.of(new int[]{163, 115, 140}, 215, 3),
                Arguments.of(new int[]{125, 54, 47, 101}, 165, 3),
                Arguments.of(new int[]{107, 108, 86, 114}, 118, 4),
                Arguments.of(new int[]{47, 44, 198, 175, 196, 103, 175}, 207, 6),
                Arguments.of(new int[]{202, 94, 127, 148, 60, 165, 189, 176, 120}, 233, 7),
                Arguments.of(new int[]{45, 44, 55, 55, 46, 58, 57}, 72, 7),
                Arguments.of(new int[]{44, 71, 85, 40, 87, 81}, 87, 5),
                Arguments.of(new int[]{78, 46, 65, 71, 44}, 81, 5),
                Arguments.of(new int[]{58, 51, 69, 67, 43, 50, 65}, 69, 7),
                Arguments.of(new int[]{112, 44, 78, 61, 77}, 113, 4),
                Arguments.of(new int[]{151, 134, 156, 204, 113, 128, 138, 181}, 205, 8),
                Arguments.of(new int[]{42, 46, 50, 60, 44, 55, 49, 43, 47}, 61, 9),
                Arguments.of(new int[]{76}, 106, 1),
                Arguments.of(new int[]{142}, 171, 1),
                Arguments.of(new int[]{63, 80, 96, 69, 99, 56}, 118, 6),
                Arguments.of(new int[]{52, 64, 73, 104, 139, 72, 117, 72}, 173, 5)
        );
    }

    @ParameterizedTest(name = "[{index}] {arguments}")
    @MethodSource("추가케이스")
    void 추가케이스(int[] people, int limit, int expected) {
        assertEquals(expected, solution(people, limit));
    }
}
