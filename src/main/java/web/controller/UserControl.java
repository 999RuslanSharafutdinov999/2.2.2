package web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.model.User;
import web.service.UserService;

import java.util.List;

@Controller
public class UserControl {

    private final UserService userService;

    @Autowired
    public UserControl(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public String users(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "users";
    }

    @PostMapping("/addUser")
    public String addUser(@RequestParam ("name") String name,
                          @RequestParam ("lastname") String lastname,
                          @RequestParam (value = "yearOfRegistration", required = false) Integer yearOfRegistration) {
        User user = new User(name, lastname, yearOfRegistration);
        userService.saveUser(user);
        return "redirect:/users";
    }

    @GetMapping("/editUser")
    public String editUser(@RequestParam ("id") Long id, Model model) {
        User user = userService.getById(id);
        model.addAttribute("user", user);
        return "editUser";
    }

    @PostMapping("/updateUser")
    public String updateUser(@RequestParam ("id") Long id,
                             @RequestParam ("name") String name,
                             @RequestParam ("lastname") String lastname,
                             @RequestParam(value = "yearOfRegistration", required = false)  Integer yearOfRegistration) {
        User user = userService.getById(id);
        if (user != null) {
            user.setName(name);
            user.setLastname(lastname);
            user.setYearOfRegistration(yearOfRegistration);
            userService.updateUser(user);
        }
        return "redirect:/users";
    }

    @PostMapping("/deleteUser")
    public String deleteUser(@RequestParam ("id") Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }
}
