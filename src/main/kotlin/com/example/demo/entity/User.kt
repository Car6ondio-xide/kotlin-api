package com.example.demo.entity

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "users")
class User(
    @Id
    var id: Int = 0,
    var name: String = "",
    var email: String = ""
)
