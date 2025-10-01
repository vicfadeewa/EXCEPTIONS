public class ShopRepository {
    private Product[] products = new Product[0];

    // Вспомогательный метод для добавления элемента в массив
    private Product[] addToArray(Product[] current, Product product) {
        Product[] tmp = new Product[current.length + 1];
        for (int i = 0; i < current.length; i++) {
            tmp[i] = current[i];
        }
        tmp[tmp.length - 1] = product;
        return tmp;
    }

    // Добавление товара
    public void add(Product product) {
        products = addToArray(products, product);
    }

    // Получение всех товаров
    public Product[] findAll() {
        return products;
    }

    // Удаление товара по ID (исправленное!)
    public void removeById(int id) {
        Product removingProduct = findById(id);
        if (removingProduct == null) {
            throw new NotFoundException(id); // Используем конструктор с int
        }

        Product[] tmp = new Product[products.length - 1];
        int copyToIndex = 0;
        for (Product product : products) {
            if (product.getId() != id) {
                tmp[copyToIndex] = product; // Исправлена индексация
                copyToIndex++;
            }
        }
        products = tmp;
    }

    // Поиск товара по ID
    public Product findById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }
}
