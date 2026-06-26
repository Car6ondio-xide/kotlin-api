package com.example.demo

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository
import org.springframework.web.bind.annotation.*

@SpringBootApplication
class DemoApplication

fun main(args: Array<String>) {
	runApplication<DemoApplication>(*args)
}

@Entity
@Table(name = "users")
class User(
    @Id
    val id: Int,
    val name: String,
    val email: String
)

@Repository
interface UserRepository : CrudRepository<User, Int>

@RestController
class UserController (
    private val userRepository : UserRepository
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
        return "User ${newUser.name} registered successfully"
    }
}
