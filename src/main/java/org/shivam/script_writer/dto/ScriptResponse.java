package org.shivam.script_writer.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ScriptResponse(
        Long id,
        String title,
        String description,
        LocalDateTime createdAt,
        LocalDate videoShootDay,
        Long categoryId,
        String categoryName,
        Long userId
) {
}
