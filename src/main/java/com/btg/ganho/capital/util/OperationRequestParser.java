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


package com.btg.ganho.capital.util;

import com.btg.ganho.capital.dto.request.OperationRequest;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OperationRequestParser {

    @Autowired
    private ObjectMapper objectMapper;
    public Object parse(JsonNode jsonNode) {
        if (jsonNode == null || !jsonNode.isArray()) {
            throw new IllegalArgumentException("JSON inválido: deve ser uma lista ou lista de listas");
        }

        JsonNode first = jsonNode.get(0);

        try {
            if (first.isArray()) {
                return objectMapper.convertValue(jsonNode, new TypeReference<List<List<OperationRequest>>>() {
                });
            } else {
                return objectMapper.convertValue(jsonNode, new TypeReference<List<OperationRequest>>() {
                });
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao converter JSON: " + e.getMessage());
        }
    }
}
