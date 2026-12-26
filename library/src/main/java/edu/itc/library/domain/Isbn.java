package edu.itc.library.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public record Isbn(@Column(name = "isbn") String value) implements Serializable {}
