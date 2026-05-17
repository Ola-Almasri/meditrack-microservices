package com.meditrack.users.controller;
import com.meditrack.users.model.User;
import com.meditrack.users.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/users") @CrossOrigin("*")
public class UserController {
    private final UserService service;
    public UserController(UserService service){this.service=service;}
    @GetMapping public List<User> all(){return service.findAll();}
    @GetMapping("/{id}") public User one(@PathVariable Long id){return service.findById(id);}
    @PostMapping public User create(@Valid @RequestBody User user){return service.create(user);}
    @PutMapping("/{id}") public User update(@PathVariable Long id, @RequestBody User user){return service.update(id,user);}
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
}
