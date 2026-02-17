package service;

import dao.IConsultaDAO;
import model.Consulta;
import java.util.List;

public class ConsultaService {

    private IConsultaDAO consultaDAO;

    // Injeção de Dependência (DIP)
    public ConsultaService(IConsultaDAO consultaDAO) {
        this.consultaDAO = consultaDAO;
    }

    // ===============================
    // SALVAR CONSULTA
    // ===============================
    public void salvar(Consulta consulta) {

        if (consulta == null) {
            throw new IllegalArgumentException("Consulta não pode ser nula");
        }

        if (consulta.getNomePet() == null || consulta.getNomePet().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do pet é obrigatório");
        }

        if (consulta.getNomeTutor() == null || consulta.getNomeTutor().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do tutor é obrigatório");
        }

        consultaDAO.salvar(consulta);
    }

    // ===============================
    // LISTAR CONSULTAS
    // ===============================
    public List<Consulta> listar() {
        return consultaDAO.listar();
    }

    // ===============================
    // EXCLUIR CONSULTA
    // ===============================
    public void excluir(int idConsulta) {

        if (idConsulta <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }

        consultaDAO.excluir(idConsulta);
    }
}