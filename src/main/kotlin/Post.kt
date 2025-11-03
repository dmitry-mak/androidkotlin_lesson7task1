package ru.netology.exceptions
import ru.netology.exceptions.Attachment

data class Post(
    val id: Int = 0,
    val ownerId: Int = 0,
    val fromId: Int = 0,
    val createdBy: Int? = null, // админ, опубликовавший post. Может быть null
    val date: Int = 0,
    val text: String = "",
    val replyOwnerId: Int? = null, // в ответ на запись
    val replyPostId: Int? = null, // Id родительского поста
    val friendsOnly: Boolean = false,
    val comments: Comments = Comments(),
    val likes: Like = Like(),
    val reposts: Reposts = Reposts(),
    val views: Views? = null,
    val postType: String = "post", //"post", "copy", "reply", "postpone", "suggest"
    val signerId: Int? = null, // подпись поста от имени группы
    val canPin: Boolean = false,
    val canDelete: Boolean = false,
    val canEdit: Boolean = false,
    val isPinned: Boolean = false,
    val markedAsAds: Boolean = false,
    val isFavorite: Boolean = false,
    val donut: Donut? = null,
    val postponedId: Int? = null, // если отложенная запись
    val attachments: Array<Attachment> = emptyArray()
)

