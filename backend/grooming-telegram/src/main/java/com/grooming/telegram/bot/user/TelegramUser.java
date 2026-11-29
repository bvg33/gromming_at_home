package com.grooming.telegram.bot.user;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "users")
public class TelegramUser
{
    @Id
    private Long telegramUserId;

    private Long chatId;
}
