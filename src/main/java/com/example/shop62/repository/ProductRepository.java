package com.example.shop62.repository;

import com.example.shop62.model.Product;

import java.util.List;

public interface ProductRepository{

    //Добавление продукта
    Product save(Product product);

    //Удаление продукта
    Product delete(long id);

    //Обновление продукта
    Product update(Product product);

    //Поиск продукта по id
    Product findById(long id);

    //Поиск продукта по названию
    Product findByTitle(String title);

    //Показать весь список товара
    List<Product> getAll();

}
