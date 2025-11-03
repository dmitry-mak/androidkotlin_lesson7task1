import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import ru.netology.exceptions.Comment
import ru.netology.exceptions.Post
import ru.netology.exceptions.PostNotFoundException
import ru.netology.exceptions.WallService

class WallServiceTest {
    @Before
    fun setUp() {
        WallService.clear()
    }

    @Test
    fun shouldAddPost() {

        val wallService = WallService
        val startingPostsLength = wallService.getPostsTotalCount()
        val post = Post(id = 1, ownerId = 11, fromId = 66, createdBy = 13102025, text = "First post")
        WallService.addPost(post)
        val endingPostsLength = wallService.getPostsTotalCount()
        assertEquals(startingPostsLength + 1, endingPostsLength)
    }

    @Test
    fun shouldReturnTrueForSuccessfulPostUpdate() {
        val wallService = WallService
        val post = Post(id = 1, ownerId = 11, fromId = 66, createdBy = 13102025, text = "First post")
        wallService.addPost(post)
        val updatedPost = Post(id = 1, ownerId = 11, fromId = 66, createdBy = 13102025, text = "Updated first post")
        assertTrue(WallService.updatePost(updatedPost))
    }

    @Test
    fun shouldReturnFalseForUnknownIdPostUpdate() {
        val wallService = WallService
        val post = Post(id = 1, ownerId = 11, fromId = 66, createdBy = 13102025, text = "First post")
        wallService.addPost(post)
        val updatedPost = Post(id = 2, ownerId = 11, fromId = 66, createdBy = 13102025, text = "Updated first post")
        assertFalse(WallService.updatePost(updatedPost))
    }


    @Test
    fun shouldAddCommentForExistingPost() {
        val wallService = WallService

        val post1 = Post(id = 1, ownerId = 11, fromId = 66, createdBy = 27102025, text = "First post")
        wallService.addPost(post1)
        val post2 = Post(id = 2, ownerId = 11, fromId = 66, createdBy = 27102025, text = "Second post")
        wallService.addPost(post2)
        val comment =
            Comment(id = 2, fromId = 1, date = 27102025, text = "comment to second post", parentsStack = emptyArray())

        val result = wallService.createComment(postId = 2, comment = comment)
        assertEquals(comment, result)
    }

    @Test(expected = PostNotFoundException::class)
    fun shouldThrowPostNotFoundExceptionForUnknownPostId() {
        val wallService = WallService
        val post1 = Post(id = 1, ownerId = 11, fromId = 66, createdBy = 27102025, text = "First post")
        wallService.addPost(post1)
        val post2 = Post(id = 2, ownerId = 11, fromId = 66, createdBy = 27102025, text = "Second post")
        wallService.addPost(post2)

        wallService.createComment(
            postId = 3,
            comment = Comment(id = 1, fromId = 1, date = 27102025, text = "comment", parentsStack = emptyArray())
        )
    }
}