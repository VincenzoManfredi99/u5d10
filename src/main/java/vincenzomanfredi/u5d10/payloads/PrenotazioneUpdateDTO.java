package vincenzomanfredi.u5d10.payloads;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record PrenotazioneUpdateDTO(

        @NotNull(message = "La data è obbligatoria")
        LocalDate data,

        @NotBlank(message = "Le note non possono essere vuote")
        String note
) {
}
