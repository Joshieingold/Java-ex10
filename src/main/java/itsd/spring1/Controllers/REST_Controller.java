package itsd.spring1.Controllers;
import itsd.spring1.Entity.MenuCategory;
import itsd.spring1.Entity.MenuItem;
import itsd.spring1.Entity.UserInfo;
import itsd.spring1.repos.MenuItemRepo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class REST_Controller {
    private final MenuItemRepo mir;
    public REST_Controller(MenuItemRepo mir) { this.mir = mir; }
    @GetMapping("/test1")
    public String test1() {
        System.out.println("test1");
        return "test1";
    }
    @GetMapping("/test2")
    public UserInfo test2() {
        System.out.println("test2");
        UserInfo testUser = new UserInfo();
        testUser.setId(6969);
        testUser.setUsername("Joshua Lynch");
        testUser.setPasswordHash("AwesomePass6767");
        return testUser;
    }
    @GetMapping("/test3")
    public MenuCategory test3() {
        System.out.println("test3");
        return new MenuCategory("APP", "Appetizers");
    }
    @GetMapping("/GetUser")
    public MenuItem GetMenuItem(@RequestParam String id) {
        var result = mir.findById(id);
        MenuItem item = result.orElse(null);
        return item;
    }
}
