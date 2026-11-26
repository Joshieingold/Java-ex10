package itsd.spring1.Controllers;
import itsd.spring1.Entity.MenuCategory;
import itsd.spring1.Entity.MenuItem;
import itsd.spring1.repos.MenuCategoryRepo;
import itsd.spring1.repos.MenuItemRepo;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MenuCategoryController {
    MenuCategoryRepo mcRepo;
    MenuItemRepo miRepo;
    public MenuCategoryController(MenuCategoryRepo mcRepo,
                                  MenuItemRepo miRepo) {
        this.mcRepo = mcRepo;
        this.miRepo = miRepo;
    }
    @GetMapping("/MenuCategory")
    public Iterable<MenuCategory> getAllCategories() {
        System.out.println("getAllCategories");
        return mcRepo.findAll();
    }
    @GetMapping("/MenuCategory/{id}")
    public ResponseEntity<MenuCategory> getCategory(@PathVariable String id) {
        System.out.println("getCategory, id=" + id);
        Optional<MenuCategory> mc = mcRepo.findById(id);
        if (mc.isPresent()) {
            return ResponseEntity.ok(mc.get());
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    @GetMapping("/MenuCategory/{id}/Items")
    public Iterable<MenuItem> getItemsWithCategory(@PathVariable String id) {
        return miRepo.findByCategory_Id(id);
    }
}
