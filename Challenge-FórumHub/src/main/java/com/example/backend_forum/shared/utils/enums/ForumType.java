package com.example.backend_forum.shared.utils.enums;

public enum ForumType {
    OPEN_DISCUSSION,     // Fórum aberto geral
    OPEN_QUESTION,       // Fórum de dúvidas aberto
    COURSE_GENERAL,      // Fórum de curso geral
    COURSE_QA;

    public boolean isOpen() {
        return this.name().startsWith("OPEN");
    }

    public boolean isCourse() {
        return this.name().startsWith("COURSE");
    }

    public boolean isDiscussion() {
        return this == OPEN_DISCUSSION || this == COURSE_GENERAL;
    }

    public boolean isQuestion() {
        return this == OPEN_QUESTION || this == COURSE_QA;
    }

    public boolean supports(TopicType topicType) {
        return switch (this) {
            case OPEN_DISCUSSION, COURSE_GENERAL -> topicType == TopicType.DISCUSSION;
            case OPEN_QUESTION, COURSE_QA -> topicType == TopicType.DOUBT;
        };
    }
}
