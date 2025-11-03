package ru.netology.exceptions

data class Reposts(
    val count: Int = 0, //
    val userReposted: Boolean = false // наличие репоста от текущего пользователя
)
