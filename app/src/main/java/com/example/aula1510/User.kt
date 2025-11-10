package com.example.aula1510

//finalidade é apenas armazenar dados, por isso o data.
data class User (
    val name: String,
    val pass: String
)

fun onEnterClick(user: User): Boolean {
    val correctName = "luiz"
    val correctPass = "1234"

    return user.name == correctName && user.pass == correctPass
}