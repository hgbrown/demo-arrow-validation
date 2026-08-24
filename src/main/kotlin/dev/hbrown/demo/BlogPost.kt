package dev.hbrown.demo

import arrow.core.Either
import arrow.core.NonEmptyList
import arrow.core.raise.Raise
import arrow.core.raise.either
import arrow.core.raise.ensure
import arrow.core.raise.ensureNotNull
import arrow.core.raise.zipOrAccumulate

@ConsistentCopyVisibility
data class BlogPost private constructor(
    val id: BlogPostId,
    val title: Title,
    val content: Content,
    val authorId: AuthorId
) {
    companion object {
        fun validateThenCreate(
            id: BlogPostId?,
            title: Title?,
            content: Content?,
            authorId: AuthorId?
        ): Either<NonEmptyList<DomainError>, BlogPost> = either {
            zipOrAccumulate(
                { ensureNotNull(id) { DomainError("Blog Post ID must not be null") } },
                { validateTitle(title) },
                { validateContent(content) },
                { ensureNotNull(authorId) { DomainError("Author ID must not be null") } }
            ) { validId, validTitle, validContent, validAuthorId ->
                BlogPost(validId, validTitle, validContent, validAuthorId)
            }
        }

        context(raise: Raise<DomainError>)
        private fun validateTitle(title: Title?): Title {
            raise.ensureNotNull(title) { DomainError("Title must not be blank") }
            raise.ensure(title.value.isNotBlank()) { DomainError("Title must not be blank") }
            return title
        }

        context(raise: Raise<DomainError>)
        private fun validateContent(content: Content?): Content {
            raise.ensureNotNull(content) { DomainError("Content must not be blank") }
            raise.ensure(content.value.isNotBlank()) { DomainError("Content must not be blank") }
            return content
        }
    }
}
