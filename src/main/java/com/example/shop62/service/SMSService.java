package com.example.shop62.service;

import com.example.shop62.model.SMS;

import com.example.shop62.repository.SMSRepository;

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

    //Просьба к репозиторию найти сообщение по id.
    public SMS findSMS(Long id) {
        return smsRepository.getById(id);
    }

}

