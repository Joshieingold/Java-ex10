package itsd.spring1.Controllers;
import itsd.spring1.Entity.MenuItem;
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
public class MenuItemController {
    MenuItemRepo miRepo;
    public MenuItemController(MenuItemRepo miRepo) { this.miRepo = miRepo; }
    @GetMapping("/MenuItem")
    public Iterable<MenuItem> getAllMenuItems() {
        System.out.println("getAllMenuItems");
        return miRepo.findAll();
    }
    @GetMapping("/MenuItem/{id}")
    public ResponseEntity<itsd.spring1.Entity.MenuItem>
    getItem(@PathVariable String id) {
        System.out.println("getItem, id=" + id);
        Optional<MenuItem> mc = miRepo.findById(id);
        if (mc.isPresent()) {
            return ResponseEntity.ok(mc.get());
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
}
