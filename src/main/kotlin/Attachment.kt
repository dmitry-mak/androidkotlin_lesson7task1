package ru.netology.exceptions
import java.util.*


interface Attachment {
    val type: String
}

data class PhotoSize(
    val type: String,
    val url: String,
    val width: Int,
    val height: Int
)

data class Photo(
    val id: Int = 0,
    val albumId: Int = 0,
    val ownerId: Int = 0,
    val userId: Int = 0,
    val text: String = "",
    val date: Int = 0,
    val sizes: Array<PhotoSize> = emptyArray(),
    val width: Int = 0,
    val height: Int = 0
)

data class PhotoAttachment(
    override val type: String = "photo",
    val photo: Photo = Photo()
) : Attachment


data class Video(
    val id: Int = 0,
    val ownerId: Int = 0,
    val title: String = "",
    val description: String? = null,
    val duration: Int = 0,
    val photo130: String? = null,
    val photo320: String? = null,
    val photo640: String? = null,
    val photo800: String? = null,
    val photo1280: String? = null,
    val firstFrame130: String? = null,
    val firstFrame320: String? = null,
    val firstFrame640: String? = null,
    val firstFrame800: String? = null,
    val firstFrame1280: String? = null,
    val date: Int = 0,   // дата создания
    val addingDate: Int = 0, // дата добавления
    val views: Int = 0,
    val comments: Int = 0,
    val player: String? = null, // url плейера
    val platform: String? = null,
    val canEdit: Boolean = false,
    val canAdd: Boolean = false,
    val isPrivate: Boolean = false,
    val accessKey: String? = null,
    val processing: Boolean = false,
    val live: Boolean = false,
    val upcoming: Boolean = false,
    val isFavorite: Boolean = false,
)

data class VideoAttachment(
    override val type: String = "video",
    val video: Video = Video()
) : Attachment


data class Audio(
    val id: Int = 0,
    val ownerId: Int = 0,
    val artist: String = "",
    val title: String = "",
    val duration: Int = 0,
    val url: String? = null,
    val lyricsId: Int = 0,
    val albumId: Int = 0,
    val genreId: Int = 0,
    val date: Int = 0, // дата добавления
    val noSearch: Boolean = false,
    val isHq: Boolean = true
)

data class AudioAttachment(
    override val type: String = "audio",
    val audio: Audio = Audio()
) : Attachment

data class Link(
    val url: String = "",
    val title: String = "",
    val caption: String? = null,
    val description: String? = null,
    val photo: Photo? = null,
    val product: Product? = null,
    val button: Button? = null,
    val previewPage: String? = null,
    val previewUrl: String? = null
)

data class Product(
    val price: Price? = null
)

data class Price(
    val amount: Int = 0,
    val currency: Currency? = null, // здесь используется встроенный класс, а не тот который нужен по документации- с полями id и name
    val text: String = ""
)

data class Button(
//    упрощенная версия. По документации второй параметр- объект класса Action
    val title: String? = null,
//    val action: Action? = null
    val url: String? = null
)

data class LinkAttachment(
    override val type: String = "link",
    val link: Link = Link()
) : Attachment

data class Note(
    val id: Int = 0,
    val ownerId: Int = 0,
    val title: String = "",
    val text: String = "",
    val date: Int = 0,
    val comments: Int = 0,
    val readComments: Int = 0,
    val viewUrl: String = ""
)

data class NoteAttachment(
    override val type: String = "note",
    val note: Note = Note()
) : Attachment