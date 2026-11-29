package com.grooming.telegram.bot.repository;
import com.grooming.telegram.bot.user.TelegramUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelegramUserRepository extends JpaRepository<TelegramUser, Long>
{

}
