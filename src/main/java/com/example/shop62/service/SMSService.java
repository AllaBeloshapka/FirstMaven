package com.example.shop62.service;

import com.example.shop62.model.SMS;
import com.example.shop62.model.User;
import com.example.shop62.repository.SMSRepository;
import com.example.shop62.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
// Spring сам создаст объект SMSService
public class SMSService {

    // Сервис НЕ хранит SMS сам,
    // он просит репозиторий это делать
    private SMSRepository smsRepository;

    // Spring автоматически передаст сюда SMSRepository
    public SMSService(SMSRepository smsRepository) {
        this.smsRepository = smsRepository;
    }

    public SMS findSMS(Long id) {
        return smsRepository.getById(id);
    }

    //public void setUserRepository(UserRepository userRepository) {
        // Setter для внедрения зависимости
        //
    // this.smsRepository = smsRepository;}
}

