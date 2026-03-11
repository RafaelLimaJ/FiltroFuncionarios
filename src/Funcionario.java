import java.time.LocalDate;
import java.time.Period;

public record Funcionario(String nome, LocalDate dataNascimento, double salario, String tipoContrato) {

    public int getIdade() {
        return Period.between(this.dataNascimento, LocalDate.now()).getYears();
    }
}

