package jp.gr.java_conf.stardiopside.jnotes.core.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ItemNodeDto<E, K> {

    private E item;

    private K prev;

    private K next;

}
