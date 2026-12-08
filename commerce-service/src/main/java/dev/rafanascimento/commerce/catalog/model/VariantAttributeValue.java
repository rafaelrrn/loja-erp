package dev.rafanascimento.commerce.catalog.model;

import jakarta.persistence.*;


@Entity
@Table(name = "variant_attribute_value")
public class VariantAttributeValue extends AttributeValue{

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "variant_id", nullable = false)
    private ProductVariant variant;

    protected VariantAttributeValue() {}

    public VariantAttributeValue(ProductVariant variant, Attribute attribute) {
        super(attribute);
        this.variant = variant;
    }

    public ProductVariant getVariant() {return variant;}

}
