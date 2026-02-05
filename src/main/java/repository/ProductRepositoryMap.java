package repository;

import model.Product;
import model.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductRepositoryMap implements  ProductRepository{
    //Создаём внутреннее “хранилище в памяти”, чтобы сохранить продукт по его id
    private Map<Long, Product> storage = new HashMap<>();

    //Создаём счетчик для id продукта
    private  long currentId;

    //Конструктор
    public ProductRepositoryMap() {
        initStorage();
    }

    //Метод для заполнения хранилища
    private void initStorage() {
        storage = new HashMap<>();
        currentId = 0;

        save(new Product(null, "Хлеб", "Белый хлеб", 1.20));
        save(new Product(null, "Молоко", "Молоко 2.5%", 0.99));
        save(new Product(null, "Сыр", "Твёрдый сыр", 3.50));

    }

    @Override
    public Product save(Product product) {
        // Увеличиваем счётчик id на 1
        // и присваиваем новое уникальное id продукту
        product.setId(++currentId);

        // Сохраняем продукт в хранилище (Map),
        // где ключ — id продукта, значение — сам продукт
        storage.put(product.getId(), product);

        // Возвращаем сохранённый продукт
        return product;
    }


    @Override
    public Product delete(long id) {
        // Удаляем продукт из хранилища по его id
        // Если продукт был — он вернётся
        // Если продукта не было — вернётся null
        return storage.remove(id);

    }

    @Override
    public Product update(Product product) {
        // Берём id из продукта, который пришёл на обновление
        // По этому id мы будем искать существующий продукт в хранилище
        Long id = product.getId();

        // Пытаемся найти продукт с таким id в хранилище (Map)
        // Если продукта нет — вернётся null
        Product storedProduct = storage.get(id);

        // Если продукт с таким id не найден,
        // обновлять нечего — выходим из метода
        if (storedProduct == null) return null;

        // Обновляем данные существующего продукта
        // Перезаписываем поля новыми значениями
        storedProduct.setTitle(product.getTitle());
        storedProduct.setDescription(product.getDescription());
        storedProduct.setPrice(product.getPrice());

        // Возвращаем обновлённый продукт
        return storedProduct;
    }


    @Override
    public Product findById(long id) {
        // Ищем продукт по id в хранилище (Map)
        // Если продукта с таким id нет — вернётся null
        return storage.getOrDefault(id, null);
    }

    @Override
    public Product findByTitle(String title) {
        return storage.values().stream()
                // Проходим по всем продуктам, которые есть в хранилище
                .filter(product -> product.getTitle().equals(title))
                // Берём первый подходящий продукт
                .findFirst()
                // Если ничего не нашли — возвращаем null
                .orElse(null);
    }

    @Override
    public List<Product> getAll() {
        // Возвращаем список всех продуктов из хранилища
        return storage.values().stream().toList();

    }
}
