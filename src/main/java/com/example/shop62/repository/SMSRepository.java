package com.example.shop62.repository;

import com.example.shop62.model.SMS;

import java.util.List;

//Что делает СМС?
public interface SMSRepository {
    //Сохраняется в список
    List<SMS> getAll();

    //Сохранить сообщение
    SMS save(SMS sms);

    //Находить СМС по ID
    SMS getById(long id);

    //Найти по номеру телефона
    SMS getByNumber(String number);

    //Удалить СМС по ID
    SMS deleteById(long id);

}
