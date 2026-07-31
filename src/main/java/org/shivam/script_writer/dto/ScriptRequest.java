package org.shivam.script_writer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ScriptRequest(
         @NotBlank(message = "Title is required")
         String title,

         @NotBlank(message = "Description is required")
         String description,

         LocalDate videoShootDay,

         @NotNull(message = "Category is required")
         Long categoryId
) {
}
