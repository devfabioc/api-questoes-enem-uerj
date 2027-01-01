package br.com.fabioc.api_questoes.questao;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class QuestaoService {

    private final QuestaoRepository questaoRepository;
    private final TemaRepository temaRepository;

    public QuestaoService(QuestaoRepository questaoRepository, TemaRepository temaRepository) {
        this.questaoRepository = questaoRepository;
        this.temaRepository = temaRepository;
    }

    @Transactional
    public QuestaoResponse criar(QuestaoRequest request) {
        Tema tema = temaRepository.findById(request.temaId())
                .orElseThrow(() -> new IllegalArgumentException("Tema nao encontrado: " + request.temaId()));
        Questao questao = new Questao();
        questao.setEnunciado(request.enunciado());
        questao.setBanca(request.banca());
        questao.setAno(request.ano());
        questao.setTema(tema);
        questao.setDificuldade(request.dificuldade());
        return QuestaoResponse.de(questaoRepository.save(questao));
    }

    @Transactional(readOnly = true)
    public List<QuestaoResponse> listar() {
        return questaoRepository.findAll().stream()
                .map(QuestaoResponse::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public QuestaoResponse buscar(Long id) {
        return QuestaoResponse.de(buscarEntidade(id));
    }

    @Transactional
    public QuestaoResponse atualizar(Long id, QuestaoRequest request) {
        Questao questao = buscarEntidade(id);
        Tema tema = temaRepository.findById(request.temaId())
                .orElseThrow(() -> new IllegalArgumentException("Tema nao encontrado: " + request.temaId()));
        questao.setEnunciado(request.enunciado());
        questao.setBanca(request.banca());
        questao.setAno(request.ano());
        questao.setTema(tema);
        questao.setDificuldade(request.dificuldade());
        return QuestaoResponse.de(questaoRepository.save(questao));
    }

    @Transactional
    public void apagar(Long id) {
        questaoRepository.delete(buscarEntidade(id));
    }

    private Questao buscarEntidade(Long id) {
        return questaoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Questao nao encontrada: " + id));
    }
}