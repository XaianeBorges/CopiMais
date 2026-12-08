package com.gerenciamento.copimais.dtos;

import java.math.BigDecimal;

public record ItemVendaRequestDTO(
    Long id,
    Integer quantidade,
    String tipo,
    BigDecimal precoUnitario
) {}
