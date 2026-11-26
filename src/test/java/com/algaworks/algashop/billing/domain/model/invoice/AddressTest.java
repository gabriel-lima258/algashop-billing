package com.algaworks.algashop.billing.domain.model.invoice;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

// O complemento e opcional em todo o caminho (contrato, snapshot do comando, coluna):
// endereco sem complemento precisa virar Address. Os outros campos seguem obrigatorios.
class AddressTest {

    @Test
    void shouldAcceptAddressWithoutComplement() {
        Address address = anAddress().complement(null).build();

        Assertions.assertThat(address.getComplement()).isNull();
        Assertions.assertThat(address.getNumber()).isEqualTo("2000");
    }

    @Test
    void shouldStillRequireNumber() {
        Assertions.assertThatThrownBy(() -> anAddress().number(null).build())
                .isInstanceOf(NullPointerException.class);
        Assertions.assertThatThrownBy(() -> anAddress().number(" ").build())
                .isInstanceOf(IllegalArgumentException.class);
    }

    private Address.AddressBuilder anAddress() {
        return Address.builder()
                .street("Bourbon Street")
                .number("2000")
                .complement("Apt 1")
                .neighborhood("North Ville")
                .city("Yostfort")
                .state("South Carolina")
                .zipCode("12345");
    }
}
