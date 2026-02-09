package com.example.shop62.service;

import com.example.shop62.model.User;
import org.springframework.stereotype.Component;
import com.example.shop62.repository.UserRepository;

@Component
// Теперь UserService — Spring-бин (Spring сам его создаёт)
public class UserService {

    // «Чтобы работать с пользователями,
    //мне нужен кто-то, кто умеет их доставать из базы.
    //Я сам этого делать не буду.»
    private UserRepository userRepository;

    public UserService() {
        // Пустой конструктор не нужен
    }

    // Конструктор с зависимостью
    // Spring автоматически передаст сюда UserRepository
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        // Мы сохраняем репозиторий внутри сервиса
    }

    public User findUser(Long id) {
        // Бизнес-метод сервиса:
        // найти пользователя по id
        return userRepository.getById(id);
        // Сервис не знает, ОТКУДА пользователь
        // Он просто просит репозиторий
    }

    public void setUserRepository(UserRepository userRepository) {
        // Setter для внедрения зависимости
        this.userRepository = userRepository;
    }
}


