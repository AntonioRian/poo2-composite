package codigoV2;

import codigo2.Atividade;

public class TarefaSimples implements Atividade {
    private String titulo;
    private int horas;

    public TarefaSimples(String titulo, int horas) {
        this.titulo = titulo;
        this.horas = horas;
    }

    @Override
    public int getTempoEstimado() {
        return this.horas;
    }

    @Override
    public String getTitulo() {
        return this.titulo;
    }
}