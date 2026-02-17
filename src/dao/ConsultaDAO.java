package dao;

import model.Consulta;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO implements IConsultaDAO {

    // Simulando banco com lista
    private List<Consulta> consultas = new ArrayList<>();
    private int contadorId = 1;

    // ===============================
    // SALVAR CONSULTA
    // ===============================
    public void salvar(Consulta c) {

        c.setIdConsulta(contadorId++);
        consultas.add(c);

    }

    // ===============================
    // LISTAR CONSULTAS
    // ===============================
    public List<Consulta> listar() {
        return new ArrayList<>(consultas);
    }

    // ===============================
    // EXCLUIR CONSULTA
    // ===============================
    public void excluir(int idConsulta) {

        consultas.removeIf(c -> c.getIdConsulta() == idConsulta);

        System.out.println("Consulta removida com sucesso!");
    }
}
