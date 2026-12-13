package service;

import java.util.ArrayList;
import java.util.List;

import exception.EntidadeNaoEncontradaException;
import exception.RegraDeNegocioException;
import model.Especialidade;
import model.Medico;

public class MedicoService {
    private List<Medico> medicos = new ArrayList<>();

    public void  cadastrar(Medico medico) {
        
        for (Medico m : medicos) {
            if (m.getCpf().equalsIgnoreCase(medico.getCpf()) || m.getCrm().equalsIgnoreCase(medico.getCrm())) {
                throw new RegraDeNegocioException("Médico ja cadastrado");
            }
        }
        medicos.add(medico);
    }

    public Medico buscarPorCrm(String crm) {
        for (Medico medico : medicos) {
            if (medico.getCrm().equalsIgnoreCase(crm)) {
                return medico;
            }
        }
        throw new EntidadeNaoEncontradaException("Médico não cadastrado");
    }

    public List<Medico> listarTodos() {
        return new ArrayList<>(medicos);
    }

    public List<Medico> buscarPorEspecialidade(Especialidade especialidade) {
        List<Medico> resultado = new ArrayList<>();

        for (Medico medico : medicos) {
            if (medico.getEspecialidade() == especialidade) {
                resultado.add(medico);
            }
        }
        if (resultado.isEmpty()) {
        throw new EntidadeNaoEncontradaException("Especialidade não cadastrada.");
        } else {
            return resultado;
        }
        
    }
}
