package dao;

import model.Consulta;
import java.util.List;

public interface IConsultaDAO {

    void salvar(Consulta c);

    List<Consulta> listar();

    void excluir(int idConsulta);
}