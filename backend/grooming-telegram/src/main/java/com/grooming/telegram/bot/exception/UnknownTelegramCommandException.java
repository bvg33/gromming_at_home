package com.grooming.telegram.bot.exception;

public class UnknownTelegramCommandException extends RuntimeException
{
    public UnknownTelegramCommandException(String message)
    {
        super(message);
    }
}
