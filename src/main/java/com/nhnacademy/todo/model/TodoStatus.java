package com.nhnacademy.todo.model;

public enum TodoStatus {
    // TODO#1-1: 진행중(IN_PROGRESS), 완료(COMPLETED) 상태를 정의합니다.
    // 대기(READY) 상태도 추가합니다.
    IN_PROGRESS("진행중"),
    COMPLETED("완료"),
    READY("대기");

    private String status;

    public String getStatus() {
        // TODO#1-3: 상태 문자열을 반환하도록 수정하세요.
        return status;
    }

    TodoStatus(String status) {
        // TODO#1-4: 생성자를 구현하세요.
        this.status = status;
    }

    /**
     * TODO#1-2: 문자열을 입력받아 TodoStatus를 반환합니다.
     * "완료" -> COMPLETED, "진행중" -> IN_PROGRESS, "대기" -> READY
     * 일치하는 문자열이 없으면 IllegalArgumentException을 던집니다.
     * @param text "완료", "진행중", "대기" 또는 Enum name (예: "COMPLETED")
     * @return TodoStatus
     */
    public static TodoStatus fromString(String text) {
        // TODO#1-2: 문자열을 입력받아 TodoStatus를 반환합니다.
        try {
            for(TodoStatus t : values()) {
                if(t.getStatus().equals(text) || t.name().equalsIgnoreCase(text)) {
                    return t;
                }
            }
        }
        catch(IllegalArgumentException e) {
            System.out.println("유효하지 않은 입력입니다." + e.getMessage());
        }
    }
    // TODO#1-5: TodoStatus 구현이 완료되었습니다. 다음 단계인 Todo(TODO#2)로 넘어가세요.
}
