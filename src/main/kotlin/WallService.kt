package ru.netology.exceptions

object WallService {

    private var posts = emptyArray<Post>()
    private var comments = emptyArray<Comment>()
    private var nextId = 1


    fun addPost(post: Post): Post {
        val newPost = post.copy(id = nextId++)
        posts = posts + newPost
        return newPost
    }

    fun updatePost(post: Post): Boolean {
        for ((index, currentPost) in posts.withIndex()) {
            if (currentPost.id == post.id) {
                posts[index] = post
                return true
            }
        }
        return false
    }

    fun createComment(postId: Int, comment: Comment): Comment {
        /**
         * Функция сначала должна проверить, существует ли в массиве posts пост с ID равным postId.
         * Если существует, то добавить комментарий в массив comments и вернуть только что добавленный комментарий.
         *
         * Если не существует, выкинуть исключение PostNotFoundException.
         */
        val isPostExists = posts.any { it.id == postId }

        if (!isPostExists) {
            throw PostNotFoundException("Post with id = $postId not found")
        }
        comments = comments + comment
        return comment
    }


    fun clear() {
        posts = emptyArray()
        comments = emptyArray()
        nextId = 1
    }

    fun getPostsTotalCount() = posts.size
}