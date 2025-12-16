package codigoV2;

import codigoV2.Atividade;
import codigoV2.TarefaSimples;
import codigoV2.Projeto;

public class SistemaGestao {
    public static void main(String[] args) {
        // 1. Criando tarefas pequenas (Leafs)
        Atividade designBtn = new TarefaSimples("Design do Botão", 2);
        Atividade codarLogin = new TarefaSimples("Lógica de Login (Back)", 5);
        Atividade criarTabela = new TarefaSimples("Criar Tabela SQL", 3);
        Atividade criarAPI = new TarefaSimples("Criar API REST", 4);

        // 2. Criando um Sub-projeto (Composite): O Backend
        Projeto moduloBackend = new Projeto("Módulo Backend");
        moduloBackend.adicionar(criarTabela);
        moduloBackend.adicionar(criarAPI); // Total esperado: 7 horas

        // 3. Criando o Projeto Principal (Composite): O Sistema de Login
        Projeto sistemaLogin = new Projeto("Feature: Sistema de Login");

        sistemaLogin.adicionar(designBtn); // Adiciona tarefa simples (2h)
        sistemaLogin.adicionar(codarLogin); // Adiciona tarefa simples (5h)
        sistemaLogin.adicionar(moduloBackend); // Adiciona o SUB-PROJETO inteiro (7h)

        // 4. O Gerente pergunta: "Quanto tempo pro Login ficar pronto?"
        System.out.println("Projeto: " + sistemaLogin.getTitulo());

        // O cálculo navega toda a árvore, entra no backend, soma tudo e volta.
        System.out.println("Estimativa Total: " + sistemaLogin.getTempoEstimado() + " horas.");
        // Saída esperada: 14 horas (2 + 5 + 3 + 4)
    }
}