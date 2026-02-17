package clinpetrefatorado;

import dao.ConsultaDAO;
import dao.IConsultaDAO;
import model.Consulta;
import service.ConsultaService;

public class Main {

    public static void main(String[] args) {

        // Injeção de dependência
        IConsultaDAO dao = new ConsultaDAO();
        ConsultaService service = new ConsultaService(dao);

        // ===============================
        // TESTE 1 - SALVAR
        // ===============================
        Consulta consulta1 = new Consulta();
        consulta1.setNomePet("Rex");
        consulta1.setNomeTutor("João");

        service.salvar(consulta1);

        Consulta consulta2 = new Consulta();
        consulta2.setNomePet("Luna");
        consulta2.setNomeTutor("Maria");

        service.salvar(consulta2);

        System.out.println("Consultas cadastradas:");

        // ===============================
        // TESTE 2 - LISTAR
        // ===============================
        for (Consulta c : service.listar()) {
            System.out.println("ID: " + c.getIdConsulta()
                    + " | Pet: " + c.getNomePet()
                    + " | Tutor: " + c.getNomeTutor());
        }

        // ===============================
        // TESTE 3 - EXCLUIR
        // ===============================
        service.excluir(1);

        System.out.println("\nApós excluir a consulta ID 1:");

        for (Consulta c : service.listar()) {
            System.out.println("ID: " + c.getIdConsulta()
                    + " | Pet: " + c.getNomePet()
                    + " | Tutor: " + c.getNomeTutor());
        }

        System.out.println("\nTeste finalizado com sucesso!");
    }
}