package br.com.fabioc.api_questoes.questao;

public record QuestaoResponse(
        Long id,
        String enunciado,
        Banca banca,
        Integer ano,
        String tema,
        Dificuldade dificuldade
) {
    public static QuestaoResponse de(Questao questao) {
        return new QuestaoResponse(
                questao.getId(),
                questao.getEnunciado(),
                questao.getBanca(),
                questao.getAno(),
                questao.getTema().getNome(),
                questao.getDificuldade()
        );
    }
}