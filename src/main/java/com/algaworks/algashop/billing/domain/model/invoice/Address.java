package com.algaworks.algashop.billing.domain.model.invoice;

import com.algaworks.algashop.billing.domain.model.FieldValidations;
import jakarta.persistence.Embeddable;
import lombok.*;

/// /////////////////////////////
/// VALUE OBJECT
/// ////////////////////////////

@Getter
@Setter(AccessLevel.PRIVATE)
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Embeddable
public class Address {
    private String street;
    private String number;
    private String complement;
    private String neighborhood;
    private String city;
    private String state;
    private String zipCode;

    @Builder
    public Address(String street, String number, String complement, String neighborhood, String city, String state, String zipCode) {
        FieldValidations.requiresNonBlank(street);
        FieldValidations.requiresNonBlank(number);
        // complement e OPCIONAL (casa, sem apartamento): o contrato nao o lista em required,
        // o AddressSnapshot do comando nao tem @NotBlank e a coluna aceita nulo. Exigir aqui
        // derrubava o IssueInvoice de todo pedido sem complemento (NPE -> retries -> DLT).
        FieldValidations.requiresNonBlank(neighborhood);
        FieldValidations.requiresNonBlank(city);
        FieldValidations.requiresNonBlank(state);
        FieldValidations.requiresNonBlank(zipCode);
        
        this.street = street;
        this.number = number;
        this.complement = complement;
        this.neighborhood = neighborhood;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
    }
}
