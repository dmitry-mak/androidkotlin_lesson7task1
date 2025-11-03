package ru.netology.exceptions

data class Comment(
    val id: Int = 0,
    val fromId: Int = 0,
    val date: Int = 0,
    val text: String = "",
    val donut: CommentDonut? = null,
    val replyToUser: Int? = null,
    val replyToComment: Int? = null,
    val attachments: Array<Attachment> = emptyArray(),
    val parentsStack: Array<Int>, // массив идентификаторов родительских комментариев
    val thread: Thread? = null
)

data class CommentDonut(
    val isDon: Boolean = false,
    val placeholder: String? = null
)

data class Thread(
    val count: Int = 0,
    val items: Array<Comment> = emptyArray(), //массив объектов комментариев к записи (только для метода wall.getComments)
    val canPost: Boolean = true, // может ли текущий пользователь оставлять комментарии в этой ветке
    val showReplyButton: Boolean = true, // нужно ли отображать кнопку "ответить" в ветке
    val groupsCanPost: Boolean = false // могут ли сообщества оставлять комментарии в ветке
)