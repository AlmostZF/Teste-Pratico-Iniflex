package testestecnico;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Funcionario extends Pessoa {
    private BigDecimal salario;
    private String funcao;

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getFuncao() {
        return funcao;
    }

    @Override
    public String toString() {
        return String.format(
            "Nome: %s, Data Nascimento: %s, Salário: %s, Função: %s",
            getNome(),
            getDataNascimento().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
            String.format("%,.2f", salario).replace('.', ','),
            funcao
        );
    }
}
