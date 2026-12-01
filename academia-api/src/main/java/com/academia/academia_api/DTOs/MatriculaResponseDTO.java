package com.academia.academia_api.DTOs;

import com.academia.academia_api.entity.enums.MatriculaStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dados de resposta detalhados de uma matrícula")
public class MatriculaResponseDTO {

    @Schema(
            description = "Identificador único ou código da matrícula",
            example = "10"
    )
    private Long matricula;

    @Schema(
            description = "Dados do plano vinculado à matrícula",
            example = "{\"id\": 1, \"nome\": \"Plano Anual\", \"preco\": 99.90}"
    )
    private PlanoResponseDTO plano;

    @Schema(
            description = "Dados do aluno vinculado à matrícula",
            example = "{\"id\": 3, \"nome\": \"João Silva\"}"
    )
    private AlunoResponseDTO aluno;

    @Schema(
            description = "Status de ativação da matrícula",
            example = "false"
    )
    private boolean ativa;

    @Schema(
            description = "ID do pagamento gerado no sistema", example = "1"
    )
    private Long pagamentoId;

    @Schema(
            description = "Código Copia e Cola do Pix para o cliente pagar no app do banco"
    )
    private String pixCopiaECola;

    @Schema(
            description = "Imagem do QR Code em Base64 para exibição na tela"
    )
    private String qrCodeBase64;

    @Schema(
            description = "Status atual da matricula."
    )
    private MatriculaStatusEnum status;

    @Schema(
            description = "Dia de vencimento escolhido pelo aluno na contratação. É fixo."
    )
    private Integer diaVencimento;

    @Schema(
            description = "Data de vencimento do plano atual."
    )

    private LocalDate dataVencimento;

    @Schema(description = "Plano agendado para valer a partir do próximo vencimento (se houver)")
    private PlanoResponseDTO planoAgendado;

    @Schema(description = "Data em que a matrícula foi bloqueada por falta de pagamento (se aplicável)")
    private LocalDate dataBloqueio;
}
