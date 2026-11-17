package dev.rafanascimento.commerce.catalog.model;

import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public record CategoryAttributeId(Long categoryId, Long attributeId) implements Serializable {
}
