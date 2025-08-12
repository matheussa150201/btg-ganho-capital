/*
 * Copyright (c) 2025 Matheus Sá de Jesus Crepaldi
 *
 * Este código foi entregue exclusivamente para fins de avaliação no processo seletivo da empresa BTG.
 *
 * É proibido copiar, reutilizar, distribuir, modificar ou utilizar este código para quaisquer outros fins
 * sem autorização expressa do autor.
 *
 * Todo o direito sobre este código é reservado ao autor, exceto para uso restrito para avaliação nesta vaga.
 */


package com.btg.ganho.capital.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaxResponse {
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal tax;
}
