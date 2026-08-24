package dev.hbrown.demo

import arrow.core.Either.Left
import arrow.core.Either.Right
import arrow.core.NonEmptyList
import java.lang.reflect.Modifier
import kotlin.test.*

class BlogPostTest {

    @Test
    fun `creates a blog post when every invariant is satisfied`() {
        val result = BlogPost.validateThenCreate(
            id = BlogPostId("post-1"),
            title = Title("A useful post"),
            content = Content("Some content"),
            authorId = AuthorId("author-1")
        )

        val post = assertIs<Right<BlogPost>>(result).value
        assertEquals(BlogPostId("post-1"), post.id)
        assertEquals(Title("A useful post"), post.title)
        assertEquals(Content("Some content"), post.content)
        assertEquals(AuthorId("author-1"), post.authorId)
    }

    @Test
    fun `rejects every nullable required field`() {
        val result = BlogPost.validateThenCreate(
            id = null,
            title = null,
            content = null,
            authorId = null
        )

        val errors = assertIs<Left<NonEmptyList<DomainError>>>(result).value
        assertEquals(
            setOf(
                "Blog Post ID must not be null",
                "Title must not be blank",
                "Content must not be blank",
                "Author ID must not be null"
            ),
            errors.all.map(DomainError::message).toSet()
        )
    }

    @Test
    fun `rejects blank title and content including whitespace`() {
        val result = BlogPost.validateThenCreate(
            id = BlogPostId("post-1"),
            title = Title(" \t\n"),
            content = Content("  "),
            authorId = AuthorId("author-1")
        )

        val errors = assertIs<Left<NonEmptyList<DomainError>>>(result).value
        assertEquals(
            setOf("Title must not be blank", "Content must not be blank"),
            errors.all.map(DomainError::message).toSet()
        )
    }

    @Test
    fun `generated constructor and copy are not public escape hatches`() {
        val blogPostClass = BlogPost::class.java

        // Kotlin emits a synthetic JVM constructor for its ABI; it is not a
        // source-level constructor and must not be mistaken for a public API.
        assertTrue(
            blogPostClass.declaredConstructors
                .filterNot { it.isSynthetic }
                .all { !Modifier.isPublic(it.modifiers) }
        )
        assertFalse(
            blogPostClass.declaredMethods.any {
                it.name.startsWith("copy") && Modifier.isPublic(it.modifiers)
            }
        )
    }
}
