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


package com.btg.ganho.capital.dto.request;

import com.btg.ganho.capital.enums.OperationTypeEnum;
import com.fasterxml.jackson.annotation.JsonAlias;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OperationRequest {

    @Schema(description = "Tipo de operação", example = "buy")
    private OperationTypeEnum operation;

    @Schema(description = "Custo unitário da operação", example = "10.50")
    @JsonAlias({"unitCost", "unit-cost"})
    private BigDecimal unitCost;

    @Schema(description = "Quantidade de unidades na operação", example = "100")
    private int quantity;
}
