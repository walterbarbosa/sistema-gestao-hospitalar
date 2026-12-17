package service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import exception.EntidadeNaoEncontradaException;
import exception.RegraDeNegocioException;
import model.Consulta;
import model.Medico;
import model.Opme;
import model.Paciente;
import model.Prontuario;
import model.StatusConsulta;

public class AgendamentoService {
    private List<Consulta> consultas = new ArrayList<>();
    private List<Prontuario> prontuarios = new ArrayList<>();
    private int proximoIdConsulta = 1;
    private int proximoIdProntuario = 1;

    public Consulta agendar(Paciente paciente, Medico medico, LocalDateTime dataHora) {
        
        for (Consulta consulta : consultas) {
            if (consulta.getStatus() == StatusConsulta.AGENDADA && 
                consulta.getMedico().getCrm().equalsIgnoreCase(medico.getCrm()) && consulta.getDataHora().equals(dataHora)) {
                throw new RegraDeNegocioException("Não foi possível marcar a consulta.");
            }
        }
        Consulta novaConsulta = new Consulta(proximoIdConsulta, paciente, medico, dataHora);
        consultas.add(novaConsulta);
        proximoIdConsulta++;
        return novaConsulta;
    }

    public void exibirConsulta(Consulta consulta) {
        System.out.println("Id - " +consulta.getId()+ " | Paciente: " + consulta.getPaciente().getNome() + " | Médico: " + consulta.getMedico().getNome() + " | Status: " + consulta.getStatus() + " | Horario: " + consulta.getDataHora());
    }

    public Consulta buscarConsultaPorId(int id) {
        for (Consulta consulta : consultas) {
            if (consulta.getId() == id) {
                return consulta;
            }    
        }

        throw new EntidadeNaoEncontradaException("Consulta não encontrada");
    }

    

    public void cancelar(int idConsulta) {
        Consulta consulta = buscarConsultaPorId(idConsulta);
        if (consulta.getStatus() != StatusConsulta.AGENDADA) {
            throw new RegraDeNegocioException("Consulta não está agendada.");
        }
        consulta.setStatus(StatusConsulta.CANCELADA);
        consultas.remove(consulta);
    }

    public Prontuario concluir(int idConsulta, String diagnostico, String prescricao) {
        Consulta consulta = buscarConsultaPorId(idConsulta);
        if (consulta.getStatus() != StatusConsulta.AGENDADA) {
            throw new RegraDeNegocioException("Consulta não está agendada.");
        }
        consulta.setStatus(StatusConsulta.CONCLUIDA);
        Prontuario prontuario = new Prontuario(
                proximoIdProntuario++,
                consulta.getPaciente(),
                consulta.getMedico(),
                LocalDateTime.now(),
                diagnostico,
                prescricao
        );
        prontuarios.add(prontuario);
        return prontuario;
    }

    public List<Consulta> listarConsultas() {
        return new ArrayList<>(consultas);
    }

    public List<Prontuario> listaProntuarios() {
        return new ArrayList<>(prontuarios);
    }

    public Prontuario buscarProntuarioPorId(int id) {
        for (Prontuario p : prontuarios) {
            if(p.getId() == id) {
                return p;
            }
        }
        throw new EntidadeNaoEncontradaException("Prontuário não encontrado");
    }

    public void adicionarMaterialAoProntuario(int id, Opme material) {
        Prontuario prontuario = buscarProntuarioPorId(id);
        prontuario.adicionarMaterial(material);
    }

    public void listarConsultasAgendadas(StatusConsulta status) {
        if (consultas.isEmpty()) {
            throw new EntidadeNaoEncontradaException("Nenhuma consulta agendada.");
        } else {
        
        for (Consulta consulta : consultas) {
            if (consulta.getStatus() == StatusConsulta.AGENDADA) {
                exibirConsulta(consulta);
            }
        }
    }
}

}
