package com.nhnacademy.todo.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

// TODO 1번까지의 작업이 원활하게 진행되는지 테스트하기 위한 코드
public class TodoStatusTest {
    @Test // 성공하게 설계한 테스트
    @DisplayName("fromString()_successCase")
    void fromStringTest_case1() {
        TodoStatus actual = TodoStatus.fromString("READY");
        Assertions.assertEquals(TodoStatus.READY, actual);
    }

    @Test // 실패하게 설계한 테스트
    @DisplayName("fromString()_failCase")
    void fromStringTest_case2() {
        Executable executable = new Executable() {

            @Override
            public void execute() throws Throwable {
                TodoStatus.fromString("java");
            }
        };
        Assertions.assertThrows(IllegalArgumentException.class, executable); // 매개체1 : 추측되는 예외 상황, 매개체2 : 

        // @Test // 실패하게 설계한 테스트2, 위의 실패하게 설계한 테스트와 동시에 실행할 수 없고 선택하여 테스트
        // Assertions.assertThrows(IllegaArgumentException.class, ()->TodoStatus.fromString("java"));
    }
}                                     
