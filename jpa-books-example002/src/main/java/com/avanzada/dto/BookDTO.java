package com.avanzada.dto;

import java.math.BigDecimal;

public record BookDTO(
        String title,
        BigDecimal price
) {
}
