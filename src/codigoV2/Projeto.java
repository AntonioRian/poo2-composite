package codigoV2;

import codigoV2.Atividade;
import java.util.ArrayList;
import java.util.List;

public class Projeto implements Atividade {
    private String titulo;
    private List<Atividade> listaDeAtividades = new ArrayList<>();

    public Projeto(String titulo) {
        this.titulo = titulo;
    }

    public void adicionar(Atividade atividade) {
        this.listaDeAtividades.add(atividade);
    }

    @Override
    public int getTempoEstimado() {
        int totalHoras = 0;
        // O polimorfismo resolve tudo aqui.
        // Ele chama getTempoEstimado() sem saber se é tarefa ou sub-projeto.
        for (Atividade a : listaDeAtividades) {
            totalHoras += a.getTempoEstimado();
        }
        return totalHoras;
    }

    @Override
    public String getTitulo() {
        return this.titulo;
    }
}