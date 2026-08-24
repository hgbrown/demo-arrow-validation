package dev.hbrown.demo

@JvmInline
value class BlogPostId(val value: String) {
    override fun toString(): String = value
}
