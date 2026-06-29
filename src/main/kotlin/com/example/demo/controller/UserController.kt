package com.example.demo.controller

import com.example.demo.entity.User
import com.example.demo.repository.UserRepository
import org.springframework.web.bind.annotation.*

@RestController
class UserController(
    private val userRepository: UserRepository
) {

    @GetMapping("/users")
    fun getAllUsers(): Iterable<User> {
        return userRepository.findAll()
    }

    @GetMapping("/users/{id}")
    fun getUserById(@PathVariable id: Int): User? {
        return userRepository.findById(id).orElse(null)
    }

    @PostMapping("/users")
    fun createUser(@RequestBody newUser: User): String {
        userRepository.save(newUser)
        return "User ${newUser.name} saved to Database successfully!"
    }
}
