package repository;

import model.Category;
import model.Product;
import model.User;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static model.ProductStatus.ACTIVE;

public class ProductRepositoryMap implements ProductRepository {
    //Создаём внутреннее “хранилище в памяти”, чтобы сохранить продукт по его id
    private Map<Long, Product> storage = new HashMap<>();

    //Создаём счетчик для id продукта
    private long currentId;

    //Конструктор
    public ProductRepositoryMap() {
        initStorage();
    }

    //Метод для заполнения хранилища
    private void initStorage() {
        storage = new HashMap<>();
        currentId = 0;

        save(new Product("Milk", "Dairy food product", new BigDecimal("1.5"), 1500, ACTIVE, new Category(1L, "Food product"), "https://www.altimus.ae/cdn/shop/files/New_Project_69_1200x902.jpg?v=1729755134"));
        save(new Product(
                "Bread",
                "Fresh wheat bread",
                new BigDecimal("1.2"),
                800,
                ACTIVE,
                new Category(1L, "Food product"),
                "https://example.com/images/bread.jpg"
        ));

        save(new Product(
                "Butter",
                "Creamy butter 82%",
                new BigDecimal("2.8"),
                400,
                ACTIVE,
                new Category(1L, "Food product"),
                "https://example.com/images/butter.jpg"
        ));

        save(new Product(
                "Cheese",
                "Hard cheese",
                new BigDecimal("4.5"),
                250,
                ACTIVE,
                new Category(1L, "Food product"),
                "https://example.com/images/cheese.jpg"
        ));

        save(new Product(
                "Apple",
                "Fresh red apples",
                new BigDecimal("0.5"),
                2000,
                ACTIVE,
                new Category(1L, "Food product"),
                "https://example.com/images/apple.jpg"
        ));

        save(new Product(
                "Orange Juice",
                "100% natural juice",
                new BigDecimal("2.3"),
                600,
                ACTIVE,
                new Category(1L, "Food product"),
                "https://example.com/images/juice.jpg"
        ));

        save(new Product(
                "Eggs",
                "Chicken eggs, 10 pcs",
                new BigDecimal("3.0"),
                300,
                ACTIVE,
                new Category(1L, "Food product"),
                "https://example.com/images/eggs.jpg"
        ));

        save(new Product(
                "Yogurt",
                "Natural yogurt",
                new BigDecimal("0.9"),
                700,
                ACTIVE,
                new Category(1L, "Food product"),
                "https://example.com/images/yogurt.jpg"
        ));

        save(new Product(
                "Pasta",
                "Italian pasta",
                new BigDecimal("1.7"),
                900,
                ACTIVE,
                new Category(1L, "Food product"),
                "https://example.com/images/pasta.jpg"
        ));

        save(new Product(
                "Rice",
                "White long-grain rice",
                new BigDecimal("2.1"),
                1000,
                ACTIVE,
                new Category(1L, "Food product"),
                "https://example.com/images/rice.jpg"
        ));

        save(new Product(
                "Chocolate",
                "Dark chocolate 70%",
                new BigDecimal("2.5"),
                500,
                ACTIVE,
                new Category(1L, "Food product"),
                "https://example.com/images/chocolate.jpg"
        ));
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
