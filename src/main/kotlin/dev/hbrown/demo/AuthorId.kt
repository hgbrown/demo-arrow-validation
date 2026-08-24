package dev.hbrown.demo

@JvmInline
value class AuthorId(val value: String) {
    override fun toString(): String = value
}
