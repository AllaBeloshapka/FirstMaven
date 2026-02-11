package com.example.shop62.model;

import java.time.LocalDateTime;
//Что включает в себя СМС?
public class SMS {

    //параметры SMS
    private  Long id;
    private String text;
    private String telephoneNumber;
    private LocalDateTime createdAt;

    //конструктор по умолчанию
    public SMS() {
    }

    // Конструктор с параметрами

    public SMS(String text, String telephoneNumber, LocalDateTime createdAt) {
        this.text = text;
        this.telephoneNumber = telephoneNumber;
        this.createdAt = createdAt;
    }

    //Возвращает уникальный идентификатор SMS
    public Long getId() {
        return id;
    }
    //Возвращает текст СМС
    public String getText() {
        return text;
    }
    //Возвращает номер телефона
    public String getTelephoneNumber() {
        return telephoneNumber;
    }
    //Возвращает время и дату создания СМС
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    //Устанавливает ID
    public void setId(Long id) {
        this.id = id;
    }
    // Текст
    public void setText(String text) {
        this.text = text;
    }
    //Устанавливает номер телефона
    public void setTelephoneNumber(String telephoneNumber) {
        this.telephoneNumber = telephoneNumber;
    }
    //Устанавливает дату и время создания SMS
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}














