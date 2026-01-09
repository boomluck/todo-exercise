package com.nhnacademy.todo.validation;

import java.time.LocalDate;
import java.util.Objects;

public class TodoValidator {
    /**
     * TODO#4-1: 필드 유효성 검사를 수행합니다.
     * ID: 반드시 0보다 큰 양수여야 합니다.
     * 제목: null이 아니며 비어있거나 공백이면 안 됩니다.
     * 마감일: null이 아니며 현재 날짜와 같거나 이후여야 합니다.
     */
    public static void validateFields(long id, String title, LocalDate dueDate) {
        // TODO#4-1: 유효성 검사 로직을 구현하세요.
        // 잘못된 값 입력 시 IllegalArgumentException을 던집니다.
        // try {
        //     if ( id > 0 ) {
        //         if ( title != null && !title.isBlank() ) {
        //             if ( dueDate != null && (LocalDate.now().isEqual(dueDate) || LocalDate.now().isAfter(dueDate)) ) {
        //                 System.out.println("유효한 id, title, dueDate 입력입니다.");
        //             }
        //         }
        //     }
        // }
        // catch (IllegalArgumentException e) {
        //     System.out.println("유효하지 않은 입력입니다.");
        // }

        // if(id <= 0) {
        //     throw new IllegalArgumentException("ID는 0보다 큰 정수여야 합니다.");
        // }
        // if(title == null || title.isEmpty()) {
        //     throw new IllegalArgumentException("제목이 비어 있거나 null 상태입니다.");
        // }
        // if(dueDate.isBefore(LocalDate.now())) {
        //     throw new IllegalArgumentException("마감일이 이미 지났습니다.");
        // }

        if(id <= 0){
            throw new IllegalArgumentException("ID는 0보다 큰 양수여야 합니다.");
        }
        if(Objects.isNull(title) || title.trim().length()==0){
            throw new IllegalArgumentException("제목은 null이 아니며 비어있거나 공백이면 안 됩니다.");
        }
        if(Objects.isNull(dueDate) || dueDate.isBefore(LocalDate.now())){
            throw new IllegalArgumentException("마감일은 null이 아니며 현재 날짜와 같거나 이후여야 합니다.");
        }
    }

    
    /**
     * TODO#4-2: 수정 시 필드 유효성 검사를 수행합니다. (제목, 마감일)
     */
    public static void validateUpdateFields(String title, LocalDate dueDate) {
        // TODO#4-2: 수정 시 유효성 검사 로직을 구현하세요.
        // if ( !title.isBlank() ) {
        //     if ( !dueDate.isBefore(LocalDate.now()) ) {
        //         System.out.println("유효한 title, dueDate 입력입니다.");
        //     }
        // }

        if(Objects.isNull(title) || title.trim().length()==0){
            throw new IllegalArgumentException("제목은 null이 아니며 비어있거나 공백이면 안 됩니다.");
        }
        if(Objects.isNull(dueDate) || dueDate.isBefore(LocalDate.now())){
            throw new IllegalArgumentException("마감일은 null이 아니며 현재 날짜와 같거나 이후여야 합니다.");
        }
    }

    // TODO#4-3: TodoValidator 구현이 완료되었습니다. 다음 단계인 Exception 정의(TODO#5)로 넘어가세요.
}
