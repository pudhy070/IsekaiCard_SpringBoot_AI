package com.card.isekai.application.dto;

import com.card.isekai.application.CardApplication;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

public class CardApplicationDto {

    @Getter
    @Setter
    public static class CreateRequest {
        private String cardType;
        private String name;
        private String email;
        private String phone;
        private String address;

        public CardApplication toEntity() {
            return new CardApplication(cardType, name, email, phone, address);
        }
    }

    // 클라이언트에게 보낼 응답 DTO
    @Getter
    @Setter
    public static class Response {
        private Long id;
        private String cardType;
        private String name;
        private String email;
        private String phone;
        private String address;
        private String status;
        private LocalDateTime applicationDate;

        public Response(CardApplication entity) {
            this.id = entity.getId();
            this.cardType = entity.getCardType();
            this.name = entity.getName();
            this.email = entity.getEmail();
            this.phone = entity.getPhone();
            this.address = entity.getAddress();
            this.status = entity.getStatus();
            this.applicationDate = entity.getApplicationDate();
        }
    }
}