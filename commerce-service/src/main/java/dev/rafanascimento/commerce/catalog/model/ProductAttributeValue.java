package dev.rafanascimento.commerce.catalog.model;

import jakarta.persistence.*;


@Entity
@Table(name = "product_attribute_value")
public class ProductAttributeValue extends AttributeValue {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    protected ProductAttributeValue() {}

    public ProductAttributeValue(Product product, Attribute attribute) {
        super(attribute);
        this.product = product;
    }

    public Product getProduct() {
        return product;
    }




}
