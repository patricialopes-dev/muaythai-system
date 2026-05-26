package model;

public class Aluno {

    private String nome;
    private int idade;
    private String faixa;
    private String telefone;
    private String plano;
    private String dataInicio;
    private boolean ativo;
    private boolean pagamentoEmdia;

    public Aluno(
            String nome,
            int idade,
            String faixa,
            String telefone,
            String plano,
            String dataInicio,
            boolean ativo
    ) {

        this.nome = nome;
        this.idade = idade;
        this.faixa = faixa;
        this.telefone = telefone;
        this.plano = plano;
        this.dataInicio = dataInicio;
        this.ativo = ativo;

        // aluno começa pendente
        this.pagamentoEmdia = false;

    }

    public void exibirDados() {

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Faixa: " + faixa);
        System.out.println("Telefone: " + telefone);
        System.out.println("Plano: " + plano);
        System.out.println("Data Inicio: " + dataInicio);

        System.out.println(
                "Status: " +
                (ativo ? "Ativo" : "Inativo")
        );

        System.out.println(
                "Pagamento: " +
                (pagamentoEmdia ? "Em dia" : "Pendente")
        );

    }

    public String getTelefone() {

        return telefone;

    }

    public String getNome() {

        return nome;

    }

    public void inativar() {

        this.ativo = false;

    }

    public void pagarMensalidade() {

        pagamentoEmdia = true;

    }

    public boolean isPagamentoEmDia() {

        return pagamentoEmdia;

    }

}