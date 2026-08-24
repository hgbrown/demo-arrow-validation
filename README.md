# Demo: Functional Domain Validation with Kotlin and Arrow

This project is a small Kotlin example of modelling a domain with Domain-Driven Design (DDD) principles and a functional approach to validation.

The domain contains a `BlogPost` with a `BlogPostId`, `Title`, `Content` and `AuthorId`. Construction is kept behind a validation boundary, so callers receive either a valid `BlogPost` or a typed collection of `DomainError` values.

## What the example demonstrates

- Kotlin value classes for distinguishing domain concepts that are represented by strings.
- A private data-class constructor to keep aggregate creation in one place.
- Kotlin context parameters for passing Arrow's `Raise<DomainError>` capability to validation helpers.
- Arrow's `Either` for modelling success or expected business failure.
- `zipOrAccumulate` for reporting multiple independent validation errors together.
- `@ConsistentCopyVisibility` to prevent a generated `copy()` method from bypassing validation.
- Fast, framework-free unit tests for the domain model.

## Example

~~~kotlin
val result = BlogPost.validateThenCreate(
    id = BlogPostId("post-1"),
    title = Title("A useful post"),
    content = Content("Some content"),
    authorId = AuthorId("author-1")
)

when (result) {
    is Either.Left -> result.value.all.forEach(::println)
    is Either.Right -> publish(result.value)
}
~~~

The factory accepts nullable values because it represents an input boundary where data may be incomplete. A successful result contains a `BlogPost` whose required fields are non-null and have passed the model's rules.

The value classes provide type distinctions, but they do not validate their underlying strings by themselves. In this example, title and content validation is owned by `BlogPost.validateThenCreate`. A larger model could apply the same private-constructor and validated-factory pattern to individual value objects.

## Requirements

- JDK 21
- Kotlin 2.4.10
- Gradle Wrapper

Arrow Core and Arrow Fx Coroutines are declared as project dependencies.

## Run the tests

~~~shell
./gradlew test
~~~

On Windows:

~~~shell
gradlew.bat test
~~~

## Project structure

~~~text
src/main/kotlin/dev/hbrown/demo/
├── AuthorId.kt
├── BlogPost.kt
├── BlogPostId.kt
├── Content.kt
├── DomainError.kt
└── Title.kt

src/test/kotlin/dev/hbrown/demo/
└── BlogPostTest.kt
~~~

The production code contains only the domain model and its error type. The tests cover successful construction, accumulated validation failures, whitespace-only values and the visibility of generated construction methods.
