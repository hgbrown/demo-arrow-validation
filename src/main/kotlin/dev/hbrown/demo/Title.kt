package dev.hbrown.demo

@JvmInline
value class Title(val value: String) {
    override fun toString(): String = value
}
