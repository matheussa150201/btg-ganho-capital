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


package com.btg.ganho.capital.service.impl;

import com.btg.ganho.capital.dto.request.OperationRequest;
import com.btg.ganho.capital.dto.response.TaxResponse;
import com.btg.ganho.capital.service.GanhoCapitalServiceInterface;
import com.btg.ganho.capital.util.OperationRequestParser;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Service
public class GanhoCapitalService implements GanhoCapitalServiceInterface {

    @Autowired
    private OperationRequestParser operationRequestParser;

    private static final BigDecimal LIMITE_ISENCAO = new BigDecimal("20000.00");
    private static final BigDecimal ALIQUOTA = new BigDecimal("0.20");
    private static final int SCALE = 2;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

    private BigDecimal precoMedio = BigDecimal.ZERO;
    private int quantidadeTotal = 0;
    private BigDecimal prejuizoAcumulado = BigDecimal.ZERO;

    @Override
    public Object calcularImpostos(JsonNode jsonNode) {
        Object parsed = operationRequestParser.parse(jsonNode);

        if (parsed instanceof List) {
            List<?> list = (List<?>) parsed;

            if (!list.isEmpty() && list.get(0) instanceof List) {
                @SuppressWarnings("unchecked")
                List<List<OperationRequest>> listOfLists = (List<List<OperationRequest>>) parsed;
                return calcularImpostosListaDeListas(listOfLists);
            } else {
                @SuppressWarnings("unchecked")
                List<OperationRequest> operations = (List<OperationRequest>) parsed;
                return calcularImpostos(operations);
            }
        } else {
            throw new IllegalArgumentException("Formato inválido da lista de operações");
        }
    }

    public List<TaxResponse> calcularImpostos(List<OperationRequest> operations) {
        resetEstado();

        List<TaxResponse> impostos = new ArrayList<>();
        for (OperationRequest op : operations) {
            BigDecimal imposto = processarOperacao(op);
            impostos.add(new TaxResponse(imposto.setScale(SCALE, ROUNDING_MODE)));
        }
        return impostos;
    }

    public List<List<TaxResponse>> calcularImpostosListaDeListas(List<List<OperationRequest>> listOfOperations) {
        List<List<TaxResponse>> resultado = new ArrayList<>();
        for (List<OperationRequest> operations : listOfOperations) {
            resultado.add(calcularImpostos(operations));
        }
        return resultado;
    }

    private void resetEstado() {
        precoMedio = BigDecimal.ZERO;
        quantidadeTotal = 0;
        prejuizoAcumulado = BigDecimal.ZERO;
    }

    private BigDecimal processarOperacao(OperationRequest op) {
        switch (op.getOperation()) {
            case buy:
                processarCompra(op);
                return BigDecimal.ZERO;

            case sell:
                return processarVenda(op);

            default:
                return BigDecimal.ZERO;
        }
    }

    private void processarCompra(OperationRequest op) {
        BigDecimal quantidadeAtualBD = new BigDecimal(quantidadeTotal);
        BigDecimal quantidadeCompraBD = new BigDecimal(op.getQuantity());

        BigDecimal totalAtual = precoMedio.multiply(quantidadeAtualBD);
        BigDecimal totalCompra = op.getUnitCost().multiply(quantidadeCompraBD);

        int novaQuantidadeTotal = quantidadeTotal + op.getQuantity();

        precoMedio = totalAtual.add(totalCompra)
                .divide(new BigDecimal(novaQuantidadeTotal), 10, ROUNDING_MODE);

        quantidadeTotal = novaQuantidadeTotal;
    }

    private BigDecimal processarVenda(OperationRequest op) {
        BigDecimal quantidadeVendaBD = new BigDecimal(op.getQuantity());
        BigDecimal valorTotalOperacao = op.getUnitCost().multiply(quantidadeVendaBD);

        BigDecimal lucro = op.getUnitCost().subtract(precoMedio).multiply(quantidadeVendaBD);

        BigDecimal imposto;

        if (valorTotalOperacao.compareTo(LIMITE_ISENCAO) <= 0) {
            imposto = BigDecimal.ZERO;
            atualizarPrejuizoSeNecessario(lucro);
        } else if (lucro.compareTo(BigDecimal.ZERO) <= 0) {
            prejuizoAcumulado = prejuizoAcumulado.add(lucro.abs());
            imposto = BigDecimal.ZERO;
        } else {
            imposto = calcularImpostoSobreLucro(lucro);
        }

        quantidadeTotal -= op.getQuantity();
        return imposto.setScale(SCALE, ROUNDING_MODE);
    }

    private void atualizarPrejuizoSeNecessario(BigDecimal lucro) {
        if (lucro.compareTo(BigDecimal.ZERO) < 0) {
            prejuizoAcumulado = prejuizoAcumulado.add(lucro.abs());
        }
    }

    private BigDecimal calcularImpostoSobreLucro(BigDecimal lucro) {
        BigDecimal lucroTributavel = lucro.subtract(prejuizoAcumulado);
        if (lucroTributavel.compareTo(BigDecimal.ZERO) <= 0) {
            prejuizoAcumulado = prejuizoAcumulado.subtract(lucro);
            return BigDecimal.ZERO;
        } else {
            prejuizoAcumulado = BigDecimal.ZERO;
            return lucroTributavel.multiply(ALIQUOTA);
        }
    }
}
