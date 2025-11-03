package ru.netology.exceptions

fun main() {

//    val post = Post(1, 2, "author", "content", 0)
//
//    val repost = Repost(2, 2, "another author", "repost", 0, post)
//
//    println(repost)

    val wallService = WallService

    val post1 = Post(id = 1, ownerId = 11, fromId = 22, createdBy = 29102025, text = "First post text")

    wallService.addPost(post1)

    val post2 = Post(id = 2, ownerId = 11, fromId = 33, createdBy = 29102025, text = "Second post text")
    wallService.addPost(post2)
    val result =wallService.createComment(
        postId = 2,
        comment = Comment(
            fromId = 33,
            date = 29102025,
            text = "First comment to second post",
            parentsStack = emptyArray()
        )
    )

    println(result)
}