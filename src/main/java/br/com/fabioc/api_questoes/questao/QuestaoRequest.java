package br.com.fabioc.api_questoes.questao;

public record QuestaoRequest(
        String enunciado,
        Banca banca,
        Integer ano,
        Long temaId,
        Dificuldade dificuldade
) {
}