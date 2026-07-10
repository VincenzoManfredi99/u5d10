package vincenzomanfredi.u5d10.payloads;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record ViaggioUpdateDTO(
        @NotBlank(message = "La destinazione non può essere vuota")
        String destinazione,

        LocalDate data,

        String stato
) {
}
