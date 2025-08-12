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


package com.btg.ganho.capital.service;

import com.fasterxml.jackson.databind.JsonNode;

public interface GanhoCapitalServiceInterface {
    Object calcularImpostos(JsonNode operations);
}
