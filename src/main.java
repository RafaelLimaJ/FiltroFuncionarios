import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static void main(String[] args) {
        List<Empresa> empresas = getEmpresas();

        System.out.println("--- 1. Funcionários (1975-1985) com salário <= R$ 3000,00 ---");
        List<Funcionario> filtrados = ProcessadorDados.filtrarFuncionarios(empresas);
        filtrados.forEach(f ->
                System.out.println("- " + f.nome() + " (Nascimento: " + f.dataNascimento().getYear() + ", Salário: R$" + f.salario() + ")")
        );

        System.out.println("\n--- 2. Soma dos números pares ---");
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 14, 15);
        int somaPares = ProcessadorDados.somarNumerosPares(numeros);
        System.out.println("Lista de números: " + numeros);
        System.out.println("Soma dos pares: " + somaPares);

        System.out.println("\n--- 3. Top 30 maiores salários (CLT, menos de 25 anos) ---");
        List<Double> maioresSalarios = ProcessadorDados.obterMaioresSalariosJovensCLT(empresas);

        int posicao = 1;
        for (Double salario : maioresSalarios) {
            System.out.println(posicao + "º Maior Salário: R$ " + salario);
            posicao++;
        }
    }

    private static List<Empresa> getEmpresas() {
        List<Funcionario> funcionariosDataHex = new ArrayList<>();
        List<Funcionario> funcionariosAlterdata = new ArrayList<>();

        funcionariosDataHex.add(new Funcionario("Ana (Passa no Filtro 1)", LocalDate.of(1980, 5, 15), 2500.0, "CLT"));
        funcionariosDataHex.add(new Funcionario("Roberto (Falha: salário alto)", LocalDate.of(1982, 3, 10), 3500.0, "PJ"));
        funcionariosAlterdata.add(new Funcionario("Beatriz (Passa no Filtro 1)", LocalDate.of(1976, 11, 20), 3000.0, "CLT"));
        funcionariosAlterdata.add(new Funcionario("Carlos (Falha: nasceu em 1990)", LocalDate.of(1990, 8, 20), 2000.0, "CLT"));

        for (int i = 1; i <= 45; i++) {
            double salarioGerado = 1000.0 + (i * 100); // Ex: 1100, 1200, 1300... até 5500

            Funcionario jovem = new Funcionario("Jovem " + i, LocalDate.of(2004, 1, 1), salarioGerado, "CLT");

            if (i % 2 == 0) {
                funcionariosDataHex.add(jovem);
            } else {
                funcionariosAlterdata.add(jovem);
            }
        }

        funcionariosDataHex.add(new Funcionario("Jovem Rico PJ 1", LocalDate.of(2005, 5, 5), 15000.0, "PJ"));
        funcionariosAlterdata.add(new Funcionario("Jovem Rico PJ 2", LocalDate.of(2003, 10, 10), 20000.0, "PJ"));

        Empresa dataHex = new Empresa("DataHex", funcionariosDataHex);
        Empresa alterdata = new Empresa("Alterdata", funcionariosAlterdata);

        return Arrays.asList(dataHex, alterdata);
    }
}