package com.example.shop62.repository;

import com.example.shop62.model.SMS;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//Этот класс - это “фальш-база данных”, которая живёт в памяти программы.
@Component
public class SMSRepositoryMap implements SMSRepository {
    //Хранилище СМС в памяти
    private Map<Long, SMS> memoryStorage = new HashMap<>();

    //Назначаю счетчик для ID
    private long currentId = 0;

    //“положим в коробку фейковых пользователей,
    //чтобы было с чем работать на уроках”
    public SMSRepositoryMap() {
        initStorage();
    }

    //Данные
    private void initStorage() {
        save(new SMS(
                "Hallo",
                "+380665953645",
                LocalDateTime.of(2026, 1, 20, 0, 0)
        ));
        save(new SMS("Code 1234", "+4915112345678", LocalDateTime.of(2026, 1, 21, 9, 15)));

        save(new SMS("Login bestätigt", "+4915223456789", LocalDateTime.of(2026, 1, 21, 10, 30)));

        save(new SMS("Passwort zurücksetzen", "+380501112233", LocalDateTime.of(2026, 1, 22, 8, 0)));

        save(new SMS("Ihre Bestellung wurde versendet", "+420777888999", LocalDateTime.of(2026, 1, 22, 14, 45)));

        save(new SMS("Termin Erinnerung", "+436601234567", LocalDateTime.of(2026, 1, 23, 7, 50)));

        save(new SMS("Bestätigungscode: 9876", "+33712345678", LocalDateTime.of(2026, 1, 23, 18, 10)));

        save(new SMS("Willkommen im System", "+390312345678", LocalDateTime.of(2026, 1, 24, 11, 5)));

        save(new SMS("Zahlung erfolgreich", "+34161234567", LocalDateTime.of(2026, 1, 24, 16, 20)));

        save(new SMS("Achtung: neues Login", "+447911123456", LocalDateTime.of(2026, 1, 25, 6, 40)));

        save(new SMS("Support-Code: 4567", "+48501122334", LocalDateTime.of(2026, 1, 25, 21, 0)));


    }

    //Возвращаем список всех пользователей, которые сейчас лежат в памяти (в Map)
    @Override
    public List<SMS> getAll() {
        return memoryStorage.values().stream().toList();
    }

    //Этот метод присваивает каждой новой смс уникальный id, сохраняет SMS в хранилище (Map), возвращает сохранённую SMS
    @Override
    public SMS save(SMS sms) {
        sms.setId(++currentId);
        memoryStorage.put(sms.getId(), sms);
        return sms;
    }
    //Находим СМС по ID
    @Override
    public SMS getById(long id) {return memoryStorage.getOrDefault(id, null);}

    //Находим СМС по номеру телефона
    @Override
    public SMS getByNumber(String number) {
        //если номер не введен, то ничего не выведет
        if(number == null) return null;
        return memoryStorage.values().stream()
                .filter(sms -> sms.getTelephoneNumber().equals(number))
                .findFirst().orElse(null);
    }

    //Удалить СМС
    @Override
    public SMS deleteById(long id) {return memoryStorage.remove(id);}

}
