package dev.rafanascimento.commerce.catalog.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Objects;


@MappedSuperclass
public abstract class AttributeValue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "attribute_id",nullable = false)
    private Attribute attribute;

    @Column(columnDefinition = "text")
    private String valueText;

    @Column(precision = 15, scale = 4)
    private BigDecimal valueNumber;

    private Boolean valueBoolean;

    protected AttributeValue() {}

    protected AttributeValue(Attribute attribute) {
        this.attribute = attribute;
    }

    public Attribute getAttribute() {
        return attribute;
    }

    public Long getId() {
        return id;
    }

    public String getValueText() {
        return valueText;
    }

    public BigDecimal getValueNumber() {
        return valueNumber;
    }

    public Boolean getValueBoolean() {return valueBoolean; }

    public void setValue(String valueText) {
        validateValue(valueText);
        requireType(AttributeDataType.TEXT);
        clearValues();
        this.valueText = valueText;
    }

    public void setValue(BigDecimal valueNumber) {
        validateValue(valueNumber);
        requireType(AttributeDataType.NUMBER);
        clearValues();
        this.valueNumber = valueNumber;
    }

    public void setValue(Boolean valueBoolean) {
        validateValue(valueBoolean);
        requireType(AttributeDataType.BOOLEAN);
        clearValues();
        this.valueBoolean = valueBoolean;
    }

    private void requireType(AttributeDataType expected){
        if (attribute.getDataType() != expected){
            throw new IllegalArgumentException(
                    "Attribute %s is type: %s, cannot receive a %s value."
                            .formatted(attribute.getCode(),attribute.getDataType(),expected)
            );
        }
    }

    private void clearValues(){
        this.valueBoolean = null;
        this.valueNumber = null;
        this.valueText = null;
    }

    private void validateValue(Object value){
        Objects.requireNonNull(value, "value must not be null");
    }
}
