package dev.hbrown.demo

@JvmInline
value class Content(val value: String) {

    override fun toString(): String = value
}
