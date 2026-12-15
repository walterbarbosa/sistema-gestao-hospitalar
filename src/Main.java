import model.*;
import service.*;
import exception.*;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PacienteService pacienteService = new PacienteService();
        MedicoService medicoService = new MedicoService();
        AgendamentoService agendamentoService = new AgendamentoService();
        EstoqueService estoqueService = new EstoqueService();

        Scanner sc = new Scanner(System.in);
        int opcao;
        

        do {
            System.out.println("1 - Pacientes");
            System.out.println("2 - Médicos");
            System.out.println("3 - Consultas e Prontuários");
            System.out.println("4 - Estoque OPME");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();sc.nextLine();
        
            try {
                switch (opcao) {
                case 1:
                    menuPaciente(sc, pacienteService);
                    break;
                case 2:
                    menuMedico(sc, medicoService);
                    break;
                case 3:
                    
                    break;
                case 4:
                    
                    break;
                case 0:
                    
                    break;
            
                default:
                    break;
            }
            } catch (RegraDeNegocioException | EntidadeNaoEncontradaException e) {
                System.out.println("Erro: " + e.getMessage());
            }
            
            
            

            
            
        } while (opcao != 0);
    }
    
    public static void menuPaciente(Scanner sc, PacienteService pacienteService) {
       int escolha;
        do {
            System.out.println("1-Cadastrar Paciente");
            System.out.println("2 - Listar Pacientes");
            System.out.println("3 - Remover Paciente");
            System.out.println("0 - Voltar ao Menu Principal");
             escolha = sc.nextInt();sc.nextLine();

            switch (escolha) {
                case 1:
                    System.out.println("Nome do Paciente: ");
                    String nome = sc.nextLine();
                    System.out.println("CPF: ");
                    String cpf = sc.nextLine();
                    System.out.println("Telefone: ");
                    String telefone = sc.nextLine();
                    System.out.println("Convênio: ");
                    String convenio = sc.nextLine();
                    System.out.println("Idade: ");
                    int idade = sc.nextInt();sc.nextLine();

                    Paciente paciente = new Paciente(nome, cpf, telefone, convenio, idade);

                    pacienteService.cadastrar(paciente);

                    System.out.println("Paciente cadastrado com sucesso!");
                    break;

                case 2:
                    List<Paciente> lista = pacienteService.listarTodos();
                    int i = 1;
                    if (lista.isEmpty()) {
                        System.out.println("Lista vazia, nenhuma paciente cadastrado!");
                    } else {
                    for (Paciente p : lista) {
                        System.out.println(i + " - | Nome: "+ p.getNome() + " | Cpf: " + p.getCpf() + " | Telefone: " + p.getTelefone() + " | Idade: " + p.getIdade() + " | Convênio: " + p.getConvenio());
                        i++;
                    }
                }
                    
                    break;

                case 3:
                   List<Paciente> pacientes = pacienteService.listarTodos();

                   if (pacientes.isEmpty()) {
                    System.out.println("Lista vazia, nenhuma paciente cadastrado!");
                   } else {

                    System.out.println("Qual cpf do cliente que deseja remover?");
                    String cpfParaRemover = sc.nextLine();
                    pacienteService.removerPorCpf(cpfParaRemover);
                    System.out.println("´Paciente removido com sucesso!"); 
                   }
                    break;

                case 0:
                    System.out.println("Voltando ao menu Principal");
                    break;
            
                default: System.out.println("Opção inválida!");
                    break;
            }
            
        } while (escolha != 0);
    }

    public static void menuMedico(Scanner sc, MedicoService medicoService) {
        int escolha1;
        do {
            System.out.println("1 - Cadastrar Médico");
            System.out.println("2 - Listar todos");
            System.out.println("3 - Buscar por Especialidade");
            System.out.println("0 - Voltar ao Menu Principal");

             escolha1 = sc.nextInt(); sc.nextLine();

            switch (escolha1) {
                case 1:
                    System.out.println("Nome do Médico: ");
                    String nome= sc.nextLine();
                    System.out.println("CPF: ");
                    String cpf = sc.nextLine();
                    System.out.println("Telefone: ");
                    String telefone = sc.nextLine();
                    System.out.println("Crm: ");
                    String crm = sc.nextLine();
                    System.out.println("Escolha uma Especialidade: ");
                    Especialidade[] opcoes = Especialidade.values();
                    for (int i = 0; i < opcoes.length; i++) {
                        System.out.println((i + 1) + " - " + opcoes[i]);
                    }
                    int indice = sc.nextInt();
                    Especialidade especialidade = opcoes[indice - 1];
                    Medico medico = new Medico(nome, cpf, telefone, crm, especialidade);
                    
                    medicoService.cadastrar(medico);

                    break;

                case 2:
                    List<Medico> medicos = medicoService.listarTodos();
                    int i = 1;
                    if (medicos.isEmpty()) {
                        System.out.println("Lista vazia, nenhum médico cadastrado.");
                    } else {
                        for (Medico m : medicos) {
                             System.out.println(i + " - | Nome: "+ m.getNome() + " | Cpf: " + m.getCpf() + " | Telefone: " + m.getTelefone() + " | Crm: " + m.getCrm() + " | Especialidade: " + m.getEspecialidade());
                            i++;
                        }

                    }

                    break;
                
                case 3:
                    System.out.println("Escolha uma Especialidade: ");
                    Especialidade[] medicosEspecialidade = Especialidade.values();
                    for (int j = 0; j < medicosEspecialidade.length; j++) {
                        System.out.println((j + 1) + " - " + medicosEspecialidade[j]);
                    }
                    int posicao = sc.nextInt();
                    Especialidade especialidadeEscolhida = medicosEspecialidade[posicao - 1];
                    List<Medico> resultado = medicoService.buscarPorEspecialidade(especialidadeEscolhida);
                    int x = 1;
                    if (resultado.isEmpty()) {
                        System.out.println("Nenhum médico cadastrado nessa especialidade.");
                    } else {
                        System.out.println("=== MÉDICOS CADASTRADOS DA "+ especialidadeEscolhida +" ===");
                    for (Medico m : resultado) {
                        System.out.println(x + " - Nome: " + m.getNome() + " | Crm: " + m.getCrm());
                        x++;
                    }
                }
                    
                    break;
                      
                case 0:
                    System.out.println("Voltando ao Menu Principal..");
                    break;
            
                default:System.out.println("Opção inválida!");
                    break;
            }

        } while (escolha1 != 0);
    }
}
