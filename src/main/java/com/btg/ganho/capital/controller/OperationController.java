package com.btg.ganho.capital.controller;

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


import com.btg.ganho.capital.dto.response.ErrorResponse;
import com.btg.ganho.capital.service.GanhoCapitalServiceInterface;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/operations")
public class OperationController extends AbstractRestController {

    @Autowired
    private GanhoCapitalServiceInterface ganhoCapitalService;

    @Autowired
    private ObjectMapper objectMapper;

    public OperationController(MessageSource messageSource) {
        super(messageSource);
    }

    @Operation(
            summary = "Recebe uma lista simples ou lista de listas de operações",
            description = "Este endpoint aceita uma lista simples de operações ou uma lista de listas de operações do tipo BUY ou SELL, contendo custo unitário e quantidade."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Operações recebidas com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida", content = @Content),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor", content = @Content)
    })
    @PostMapping
    public ResponseEntity<?> receiveOperations(@RequestBody JsonNode jsonNode) {
        try {
            Object resultado = ganhoCapitalService.calcularImpostos(jsonNode);
            return ResponseEntity.ok(resultado);
        } catch (IllegalArgumentException e) {
            String valorInvalido = e.getMessage();
            ErrorResponse error = new ErrorResponse(
                    HttpStatus.BAD_REQUEST.value(),
                    "Bad Request",
                    getMessageInvalidOperation(valorInvalido)
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        } catch (Exception e) {
            ErrorResponse error = new ErrorResponse(
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    "Internal Server Error",
                    getMessageError()
            );
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}
