package jp.gr.java_conf.stardiopside.jnotes.backend.value;

public record Node<E, K>(E item, K prev, K next) {
}
