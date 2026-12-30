package org.minsait.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;


import org.eclipse.microprofile.openapi.annotations.media.Schema;

public record LivroRequestDTO(

        @NotBlank(message = "O titulo do livro é obrigatório")
        @Schema(description = "titulo do livro", examples = "A sutil arte de ligar o foda-se")
        String titulo,

        @NotNull(message = "O nome do autor é obrigatório")
        @Schema(description = "O nome do autor do livro", examples = "Mark Manson")
        String autor,

        @NotNull(message = "O código de edição é obrigatório")
        @Schema(description = "Código de edição", examples = "9788551002490")
        @Size(min = 13, max = 13, message = "O código de edição deve ter 13 caracteres")
        String isbn,

        @NotNull(message = "O ano de publicação é obrigatório")
        @Schema(description = "Ano de publicação", examples = "2017")
        @Min(value = 1500, message = "Ano de publicação não deve ser menor que 1500")
        Integer anoPublicacao
) {}