// package accessment.sk1.lv3.controller;

// import accessment.sk1.lv3.Entity.User;
// import accessment.sk1.lv3.service.UserService;
// import lombok.RequiredArgsConstructor;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api/users")
// @RequiredArgsConstructor
// public class UserController {

//     private final UserService userService;

//     @PostMapping
//     public User createUser(@RequestBody User user) {
//         return userService.createUser(user);
//     }

//     @GetMapping
//     public List<User> getAllUsers() {
//         return userService.getAllUsers();
//     }
// }
