package service;

import java.util.ArrayList;
import java.util.List;

import model.*;
import exception.*;

public class PacienteService {
    private List<Paciente> pacientes = new ArrayList<>();

    public void cadastrar(Paciente paciente) {
        
        for (Paciente p : pacientes) {
            if (p.getCpf().equalsIgnoreCase(paciente.getCpf())) {
                throw new RegraDeNegocioException("Paciente já existe");
            }
        }
       
            pacientes.add(paciente);
        
    }

    public Paciente buscarPorCpf(String cpf) {
        
        for (Paciente paciente : pacientes) {
            if (paciente.getCpf().equalsIgnoreCase(cpf)) {
                return paciente;
            }
        }
        throw new EntidadeNaoEncontradaException("Paciente não encontrado");
    }

    public List<Paciente> listarTodos() {
        return new ArrayList<>(pacientes);
    }

    public void removerPorCpf(String cpf) {
        Paciente pacienteParaRemover = buscarPorCpf(cpf);

        pacientes.remove(pacienteParaRemover);

    }
}
