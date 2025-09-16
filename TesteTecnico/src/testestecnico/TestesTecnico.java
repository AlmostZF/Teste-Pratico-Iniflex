
package testestecnico;

import java.io.PrintStream;
import java.util.*;
import java.util.ArrayList;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
/**
 *
 * @author ZF
 */
public class TestesTecnico {

    /**
     * @param args the command line arguments
     */
    private static BigDecimal aplicarAumento(BigDecimal salario, BigDecimal percentual) {
        return salario.add(salario.multiply(percentual).divide(BigDecimal.valueOf(100)));
    }
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        
        List<Funcionario> funcionarios = new ArrayList<>();

        // 3.1 – Inserir os funcionários
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 15), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        // 3.2 – Remover o funcionário João da lista
        funcionarios.removeIf(funcionario -> funcionario.getNome().equals("João"));

        // 3.3 – Imprimir todos os funcionários da lista
        System.out.println("Lista de funcionários:");
        funcionarios.forEach(funcionario -> System.out.println(funcionario));

        // 3.4 – Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.
        
        BigDecimal percentual = BigDecimal.valueOf(10);
        funcionarios.forEach(funcionario -> {
            BigDecimal aumento = aplicarAumento(funcionario.getSalario(), percentual);
            funcionario.setSalario(aumento);
        });
        
        System.out.println("-----------------------------");
        System.out.println(String.format("Lista de funcionários com o aumento de salário de %s%%:", percentual));
        funcionarios.forEach(funcionario -> System.out.println(funcionario));
        
        // 3.5 – Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.
        // 3.6 – Imprimir os funcionários, agrupados por função.
        Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        System.out.println("-----------------------------");
                System.out.println("Lista de funcionários agrupador por função:");
        funcionariosPorFuncao.forEach((funcao, listaFuncionarios) -> {
            System.out.println("Função: " + funcao);
            listaFuncionarios.forEach(funcionario -> System.out.println(" - " + funcionario.getNome()));
        });

        // 3.8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12.
        System.out.println("-----------------------------");
        System.out.println("Funcionários que fazem aniversário em outubro e dezembro:");
        funcionarios.stream()
                .filter(funcionario -> {
                    int mes = funcionario.getDataNascimento().getMonthValue();
                    return mes == 10 || mes == 12;
                })
                .forEach(funcionario -> System.out.println(funcionario.getNome() + " - Aniversário: " + funcionario.getDataNascimento().format(DateTimeFormatter.ofPattern("dd/MM"))));

        // 3.9 – Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.
        System.out.println("-----------------------------");
        Funcionario funcionarioMaisVelho = funcionarios.stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento))
                .orElse(null);
            if (funcionarioMaisVelho != null) {
                LocalDate nascimento = funcionarioMaisVelho.getDataNascimento();
                LocalDate hoje = LocalDate.now();

                int idade = hoje.getYear() - nascimento.getYear();

                if (hoje.getMonthValue() < nascimento.getMonthValue() ||
                    (hoje.getMonthValue() == nascimento.getMonthValue() && hoje.getDayOfMonth() < nascimento.getDayOfMonth())) {
                    idade--;
                }

                System.out.println("Funcionário mais velho: " + funcionarioMaisVelho.getNome() + ", Idade: " + idade + " anos");
            }

        // 3.10 – Imprimir a lista de funcionários por ordem alfabética.
        System.out.println("-----------------------------");
        System.out.println("Funcionários em ordem alfabética:");
        funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(funcionario -> System.out.println(funcionario.getNome()));

        // 3.11 – Imprimir o total dos salários dos funcionários.
        System.out.println("-----------------------------");
        BigDecimal totalSalarios = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Total dos salários dos funcionários: " + "R$ "+ totalSalarios );
        
        // 3.12 – Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        System.out.println("-----------------------------");
        System.out.println("Salários em relação ao salário mínimo (R$1212.00):");
        funcionarios.forEach(funcionario -> {
            BigDecimal salariosMinimos = funcionario.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.println(funcionario.getNome() + " ganha " + salariosMinimos + " salários mínimos.");
        });
    }
    
}
