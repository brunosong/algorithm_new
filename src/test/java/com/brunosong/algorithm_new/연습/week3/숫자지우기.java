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
 * [문제] 숫자지우기 (12-04, 그리디, 스택)
 * 비슷한 원래 문제: 프로그래머스 "큰 수 만들기". 지문과 데이터는 새로 만들었습니다.
 * 목표 시간: 40분. 넘기면 D:\SideProject\algorithm_new\풀이 를 봅니다.
 * 확인: IntelliJ에서 클래스 옆 실행 버튼, 또는 mvnw test -Dtest=숫자지우기
 * 테스트: 예제와 경계값, 큰 입력(시간 제한), 추가 케이스 25개. 전부 통과해야 푼 것입니다.
 *
 * 숫자로 된 문자열 number에서 숫자 k개를 지웁니다. 남은 숫자의 순서는 바꾸지 않습니다.
 * 남은 숫자로 만들 수 있는 가장 큰 수를 문자열로 return 해 주세요.
 *
 * [제한사항]
 * - number의 길이는 2 이상 1,000,000 이하이고, 첫 자리는 0이 아닙니다.
 * - k는 1 이상 number의 길이 미만입니다.
 *
 * [입출력 예]
 *   입력          result
 *   "3814", 2     "84"
 *   "4321", 1     "432"
 *   "10200", 1    "1200"
 *
 * [입출력 예 설명]
 * 입출력 예 #1: 3과 1을 지우면 84가 가장 큽니다. 입출력 예 #2: 앞에서 지울 숫자가 없으니 맨 뒤 1을 지웁니다.
 */
public class 숫자지우기 {

    public String solution(String number, int k) {
        StringBuilder sb = new StringBuilder();
        for (char ch : number.toCharArray()) {
            while ( (k > 0 && !sb.isEmpty()) && sb.charAt(sb.length() - 1) < ch) {
                sb.deleteCharAt(sb.length() - 1);
                k--;
            }
            sb.append(ch);
        }
        sb.setLength(sb.length() - k);   // 덜 지운 만큼 뒤에서 자름
        return sb.toString();
    }

    // ---------------- 테스트 ----------------

    @Test void 예제1() { assertEquals("84", solution("3814", 2)); }
    @Test void 예제2() { assertEquals("432", solution("4321", 1)); }
    @Test void 예제3() { assertEquals("1200", solution("10200", 1)); }
    @Test void 같은숫자() { assertEquals("77", solution("7777", 2)); }
    @Test @Timeout(2) void 큰입력() {
        String s = "1".repeat(500000) + "9".repeat(500000);
        assertEquals("9".repeat(500000), solution(s, 500000));
    }

    static Stream<Arguments> 추가케이스() {
        return Stream.of(
                Arguments.of("36614", 4, "6"),
                Arguments.of("37511", 4, "7"),
                Arguments.of("23579627", 5, "967"),
                Arguments.of("4533", 1, "533"),
                Arguments.of("957857986", 5, "9986"),
                Arguments.of("50510", 2, "551"),
                Arguments.of("48979747", 7, "9"),
                Arguments.of("4051", 3, "5"),
                Arguments.of("27826", 1, "7826"),
                Arguments.of("20855", 1, "2855"),
                Arguments.of("510703", 3, "703"),
                Arguments.of("9719538948", 4, "998948"),
                Arguments.of("9318996", 3, "9996"),
                Arguments.of("8656051", 4, "866"),
                Arguments.of("7610157001", 3, "7657001"),
                Arguments.of("711658", 1, "71658"),
                Arguments.of("41", 1, "4"),
                Arguments.of("73", 1, "7"),
                Arguments.of("9513", 2, "95"),
                Arguments.of("842265", 2, "8465"),
                Arguments.of("87414", 4, "8"),
                Arguments.of("65875", 2, "875"),
                Arguments.of("1050896974", 7, "997"),
                Arguments.of("2315219", 4, "529"),
                Arguments.of("287", 2, "8")
        );
    }

    @ParameterizedTest(name = "[{index}] {arguments}")
    @MethodSource("추가케이스")
    void 추가케이스(String number, int k, String expected) {
        assertEquals(expected, solution(number, k));
    }
}
