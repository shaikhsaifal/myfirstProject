package E.digest.myfirstProject.controller;

import E.digest.myfirstProject.entity.User;
import E.digest.myfirstProject.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // ✅ Get all users
    @GetMapping
    public List<User> getAll() {
        return userService.getAll();
    }

    // ✅ Create new user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.saveEntry(user);
    }

//    // ✅ Get user by userName
//    @GetMapping("/{userName}")
//    public Optional<User> getUserByUserName(@PathVariable String userName) {
//        return userService.findByUserName(userName);
//    }
//
//    // ✅ Delete user by userName
//    @DeleteMapping("/{userName}")
//    public void deleteByUserName(@PathVariable String userName) {
//        userService.deleteByUserName(userName);
//    }

    // ✅ Update user by userName
    @PutMapping("/{userName}")
    public User updateUser(@RequestBody User user,@PathVariable String userName){
        User userInDb = userService.findByUserName(user.getUserName());
        if (userInDb != null){
            userInDb.setUserName(user.getUserName());
            userInDb.setPassword(user.getPassword());
            return userService.saveEntry(userInDb);
        }
        return null; // or better: throw an exception / return 404
    }


}
