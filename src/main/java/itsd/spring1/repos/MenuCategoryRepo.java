package itsd.spring1.repos;

import itsd.spring1.Entity.MenuCategory;
import org.springframework.data.repository.CrudRepository;

public interface MenuCategoryRepo extends CrudRepository<MenuCategory, String> {
}
