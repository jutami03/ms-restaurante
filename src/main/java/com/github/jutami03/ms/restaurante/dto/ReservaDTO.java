package com.github.jutami03.ms.restaurante.dto;

import com.github.jutami03.ms.restaurante.entities.Reserva;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ReservaDTO {
    private Long id;

    @NotNull(message = "O campo dataReserva é requerido")
    @FutureOrPresent(message = "Data da reserva deve ser atual ou futura")
    private LocalDate dataReserva;

    @NotBlank(message = "Campo nomeCliente é requerido")
    @Size(min = 3, max = 100, message = "O campo nome deve ter entre 3 e 100 caracteres")
    private String nomeCliente;

    @NotNull(message = "O campo qtdePessoas é requerido")
    @Positive(message = "Quantide de pessoas deve ser um número inteiro maior que zero")
    private Integer qtdePessoas;

    public ReservaDTO(Reserva reserva) {
        id = reserva.getId();
        dataReserva = reserva.getDataReserva();
        nomeCliente = reserva.getNomeCliente();
        qtdePessoas = reserva.getQtdePessoas();
    }
}
