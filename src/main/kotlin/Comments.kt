package ru.netology.exceptions


data class Comments(
    val count: Int = 0, // количество комментариев
    val canPost: Boolean = true, // может ли пользователь оставлять комментарии
    val groupsCanPost: Boolean = false, // могут ли сообщества комментировать запись
    val canClose: Boolean = false, // может ли пользователь закрыть комментарии к записи
    val canOpen: Boolean = false // может ли пользователь открыть комментарии к записи
)
