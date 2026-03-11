import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ProcessadorDados {

    public static List<Funcionario> filtrarFuncionarios(List<Empresa> empresas) {
        return empresas.stream()
                .flatMap(empresa -> empresa.getFuncionarios().stream())
                .filter(func -> {
                    int anoNascimento = func.dataNascimento().getYear();
                    return anoNascimento >= 1975 && anoNascimento <= 1985;
                })
                .filter(func -> func.salario() <= 3000.00)
                .collect(Collectors.toList());
    }

    public static int somarNumerosPares(List<Integer> numeros) {
        return numeros.stream()
                .filter(num -> num % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    public static List<Double> obterMaioresSalariosJovensCLT(List<Empresa> empresas) {
        return empresas.stream()
                .flatMap(empresa -> empresa.getFuncionarios().stream())
                .filter(func -> "CLT".equalsIgnoreCase(func.tipoContrato()) && func.getIdade() < 25)
                .map(Funcionario::salario)
                .sorted(Comparator.reverseOrder())
                .limit(30)
                .collect(Collectors.toList());
    }
}