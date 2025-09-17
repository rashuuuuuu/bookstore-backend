package com.bookstore.bookstore.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum StatusConstants {
    CRETAED("CREATED","CREATED"),
    EDITED("EDIT","EDIT"),
    BLOCKED("BLOCKED","BLOCKED"),
    DELETED("DELETED","DELETED"),
    UNBLOCKED("UNBLOCKED","UNBLOCKED");

    private final String name;
    private final String description;
}
