package itsd.spring1.repos;
import itsd.spring1.Entity.MenuItem;
import org.springframework.data.repository.CrudRepository;

public interface MenuItemRepo extends CrudRepository<MenuItem, String> {
    Iterable<MenuItem> findByCategory_Id(String categoryId);
}
