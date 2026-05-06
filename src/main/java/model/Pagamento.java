package model;

import java.time.LocalDate;

public class Pagamento {

    private String nomeAluno;
    private String formaPagamento;
    private LocalDate dataPagamento;

    public Pagamento(String nomeAluno, String formaPagamento) {

        this.nomeAluno = nomeAluno;
        this. formaPagamento = formaPagamento;
        this. dataPagamento = LocalDate.now();


    }

    public void exibirPagamento() {

        System.out.println("Aluno: " + nomeAluno);
        System.out.println("Forma: " + formaPagamento);
        System.out.println("Data: " + dataPagamento);


    }


}
