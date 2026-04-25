package uceva.cleanarchitecture.infrastructure.datasource;

import com.github.javafaker.Faker;
import uceva.cleanarchitecture.domain.entity.Category;
import java.util.ArrayList;
import java.util.List;

public class CategoryDatasource {
    private Faker faker = new Faker();

    public List<Category> getAll(int countCategories) {
        List<Category> categories = new ArrayList<>();
        for (int i = 1; i <= countCategories; i++) {
            categories.add(generateCategory(i));
        }
        return categories;
    }

    private Category generateCategory(Integer id) {
        return new Category(
            id,
            faker.commerce().department(),
            faker.lorem().sentence()
        );
    }
}