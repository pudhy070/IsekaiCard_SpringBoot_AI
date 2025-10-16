package com.card.isekai.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
public class EventDto {

    @Getter
    @Setter
    public static class Response {
        private Long id;
        private String title;
        private String content;
        private String author;

        // ▼▼▼ 날짜 형식 지정을 위해 어노테이션 2줄 추가 ▼▼▼
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
        private LocalDateTime createdAt;

        // ▼▼▼ 날짜 형식 지정을 위해 어노테이션 2줄 추가 ▼▼▼
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
        private LocalDateTime updatedAt;
    }

    @Getter
    @Setter
    public static class CreateRequest {
        private String title;
        private String content;
        private String author;
    }

    @Getter
    @Setter
    public static class UpdateRequest {
        private String title;
        private String content;
    }
}
