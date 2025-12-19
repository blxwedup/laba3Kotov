package com.labs.laba3Kotov;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    // READ ALL
    @GetMapping
    public List<User> getAll() {
        return repository.findAll();
    }

    // READ ONE
    @GetMapping("/{id}")
    public User getOne(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    // CREATE
    @PostMapping
    public User create(@RequestBody User user) {
        return repository.save(user);
    }

    // UPDATE
    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User data) {
        User user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        user.setName(data.getName());
        user.setEmail(data.getEmail());

        return repository.save(user);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
