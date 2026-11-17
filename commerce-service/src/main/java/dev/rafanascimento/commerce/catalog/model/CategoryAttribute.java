package dev.rafanascimento.commerce.catalog.model;

import jakarta.persistence.*;

@Entity
@Table(name = "category_attribute")
public class CategoryAttribute {

    @EmbeddedId
    private CategoryAttributeId id;

    @MapsId("categoryId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @MapsId("attributeId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attribute_id")
    private Attribute attribute;

    @Column(nullable = false)
    private boolean mandatory;

    @Column(nullable = false)
    private boolean visible;

    protected CategoryAttribute() {
    }

    public CategoryAttribute(Category category, Attribute attribute, boolean mandatory, boolean visible) {
        this.id = new CategoryAttributeId(category.getId(), attribute.getId());
        this.category = category;
        this.attribute = attribute;
        this.mandatory = mandatory;
        this.visible = visible;
    }


    public CategoryAttributeId getId() {
        return id;
    }

    public Category getCategory() {
        return category;
    }

    public Attribute getAttribute() {
        return attribute;
    }

    public boolean isMandatory() {
        return mandatory;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setMandatory(boolean mandatory) {
        this.mandatory = mandatory;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }
}
