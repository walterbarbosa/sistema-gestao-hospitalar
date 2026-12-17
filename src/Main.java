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
                    menuConsulta(sc, agendamentoService, medicoService, pacienteService, estoqueService);
                    break;
                case 4:
                    menuEstoque(sc, estoqueService);
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
            
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
            } catch (RegraDeNegocioException | EntidadeNaoEncontradaException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 0);

        sc.close();
    }

    public static Consulta buscarConsultaPorCpf(String cpf, AgendamentoService agendamentoService) {
        int indice= 0;
        List<Consulta> listaConsultas = agendamentoService.listarConsultas();
        for (Consulta consulta : listaConsultas) {
            if (consulta.getPaciente().getCpf().equalsIgnoreCase(cpf)) {
                indice = consulta.getId();
            }
            }
         Consulta consulta = listaConsultas.get(indice - 1);
        return consulta;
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
                    System.out.println("Paciente removido com sucesso!"); 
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
                    System.out.println("Médico cadastrado com sucesso!");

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

    public static void menuConsulta(Scanner sc, AgendamentoService agendamentoService, MedicoService medicoService, PacienteService pacienteService, EstoqueService estoqueService) {
        int escolha2;
        do {
            System.out.println("=== MENU CONSULTAS ===");
            System.out.println("1 - Agendar consulta");
            System.out.println("2- Listar todas");
            System.out.println("3 - Buscar consulta");
            System.out.println("4 - Cancelar consulta");
            System.out.println("5 - Concluir consulta");
            System.out.println("0 - Voltar ao Menu Principal");
            escolha2 = sc.nextInt(); sc.nextLine();

            switch (escolha2) {
                case 1:
                    System.out.println("Qual o CPF do Paciente:");
                    String cpf = sc.nextLine();
                    Paciente paciente = pacienteService.buscarPorCpf(cpf);
    

                    System.out.println("Selecione o medico para qual deseja marcar");
                    List<Medico> medicos = medicoService.listarTodos();
                    int i = 1;
                    if (medicos.isEmpty()) {
                        System.out.println("Lista vazia, nenhum médico cadastrado.");
                    } else {
                        for (Medico m : medicos) {
                             System.out.println(i + " - | Nome: "+ m.getNome() +  " | Especialidade: " + m.getEspecialidade());
                            i++;
                        }

                        int indice = sc.nextInt();
                        Medico medico = medicos.get(indice - 1);
                        LocalDateTime dataHora = LocalDateTime.now();
                        Consulta novaConsulta = agendamentoService.agendar(paciente, medico, dataHora);
                        System.out.println("Consulta marcada com sucesso");
                        System.out.println("Dados da consulta");
                        agendamentoService.exibirConsulta(novaConsulta);

                    }
                    
                    break;

                case 2:
                    List<Consulta> consultas = agendamentoService.listarConsultas();
                    System.out.println("=== CONSULTAS AGENDADAS ===");
                    for (Consulta consulta : consultas) {
                        System.out.println(consulta.getId() +" - Paciente: " + consulta.getPaciente().getNome() + " | Médico: " + consulta.getMedico().getNome() + " | Data/Horário: " + consulta.getDataHora());
                    }
                    System.out.println("=== FIM DA AGENDADA ===");
                    break;

                case 3:
                    System.out.println("Qual o cpf do Paciente que deseja verificar se tem consulta Agenda");
                    String cpfProcurado = sc.nextLine();
                    Consulta consulta = buscarConsultaPorCpf(cpfProcurado, agendamentoService);
                    agendamentoService.exibirConsulta(consulta);
                    break;

                case 4:
                    System.out.println("Qual o cpf do Paciente que deseja cancelar a consulta Agenda");
                    String cpfParaCancelar = sc.nextLine();
                    Consulta consulta1 = buscarConsultaPorCpf(cpfParaCancelar, agendamentoService);
                    agendamentoService.cancelar(consulta1.getId());
                    System.out.println("Consulta cancelada com sucesso!");
                    break;
                
                case 5:
                    StatusConsulta status = StatusConsulta.AGENDADA;
                    agendamentoService.listarConsultasAgendadas(status);
                    System.out.println("Qual o numero da consulta deseja concluir?");
                    int numero = sc.nextInt(); sc.nextLine();
                    Consulta consulta2 = agendamentoService.buscarConsultaPorId(numero);
                    System.out.println("Qual o diagnostico: ");
                    String diagnostico = sc.nextLine();
                    System.out.println("Qual a prescrição");
                    String prescricao = sc.nextLine();
                    Prontuario prontuario = agendamentoService.concluir(consulta2.getId(), diagnostico, prescricao);
                    System.out.println("Consulta concluida com sucesso, segue Prontuario do paciente");
                    System.out.println("=== PRONTUÁRIO ===");
                    System.out.println(prontuario.getId()+ " - " + " Paciente: "+ prontuario.getPaciente().getNome() + " Médico: " + prontuario.getMedico().getNome() + " Diagnostico: " + prontuario.getDiagnostico() + " Prescrição: " + prontuario.getPrescricao() );


                    
                
                break;

            
                default:System.out.println("Opção inválida!");
                    break;
            }
            
        } while (escolha2 != 0);

        
    }

    public static void menuEstoque(Scanner sc, EstoqueService estoqueService) {
          int opcao;  
        do {
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar todos cadastrados ");
            System.out.println("3 - Atualizar cadastro");
            System.out.println("4 - Dar baixa no estoque");
            System.out.println("5 - Excluir item");
            System.out.println("0 - Voltar ao Menu Principal");
            opcao = sc.nextInt();sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Qual o nome do Opme: ");
                    String nome = sc.nextLine();
                    System.out.println("Qual a quantidade: ");
                    int quantidade = sc.nextInt();
                    System.out.println("Qual o valor unitário: ");
                    double preco = sc.nextDouble();
                    estoqueService.cadastrar(nome, quantidade, preco);
                    break;
                
                case 2:
                    List<Opme> opmes = estoqueService.listarTodos();
                    if (opmes.isEmpty()) {
                        System.out.println("Lista vazia, nenhum opme cadastrado.");
                    } else {
                    for (Opme opme : opmes) {
                        System.out.println(opme.getId() +" - Opme: " + opme.getNome() + " | Quantidade: " + opme.getQuantidade() + " | Preço: " + opme.getPreco());
                    }
                }
                    break;

                case 3:
                    System.out.println("Qual o id do item que deseja atualizar: ");
                    int id = sc.nextInt();sc.nextLine();
                    Opme opme = estoqueService.buscarPorId(id);
                    System.out.println(opme.getId() +" - Opme: " + opme.getNome() + " | Quantidade: " + opme.getQuantidade() + " | Preço: " + opme.getPreco());
                    System.out.println("\nQual o novo nome: ");
                    String novoNome = sc.nextLine();
                    System.out.println("Qual a nova quantidade: ");
                    int novaQuantidade = sc.nextInt();
                    System.out.println("Qual o novo preço:");
                    double novoPreco = sc.nextDouble();

                    estoqueService.atualizar(id, novoNome, novaQuantidade, novoPreco);
                    System.out.println("Item atualizado com sucesso");
                    break;

                case 4:
                    List<Opme> lista = estoqueService.listarTodos();
                    if (lista.isEmpty()) {
                        System.out.println("Lista vazia, nenhum opme cadastrado.");
                    } else {
                    for (Opme item : lista) {
                        System.out.println(item.getId() +" - Opme: " + item.getNome() + " | Quantidade: " + item.getQuantidade() + " | Preço: " + item.getPreco());
                    }
                    System.out.println("Qual o numero do item que deseja cancelar: ");
                    int indice = sc.nextInt();
                    System.out.println("Qual a quantidade utilizada: ");
                    int  quantidadeUsada = sc.nextInt();
                    Opme opme2 = estoqueService.baixarEstoque(indice, quantidadeUsada);
                    System.out.println("estoque do(a) " + opme2.getNome() + " atualizado!");
                }
                    break;
                case 5:
                    List<Opme> listaRemover = estoqueService.listarTodos();
                    if (listaRemover.isEmpty()) {
                        System.out.println("Lista vazia, nenhum opme cadastrado.");
                    } else {
                        for (Opme item : listaRemover) {
                            System.out.println(item.getId() + " - Opme: " + item.getNome() + " | Quantidade: " + item.getQuantidade() + " | Preço: " + item.getPreco());
                        }
                        System.out.println("Qual o numero do item que deseja excluir: ");
                        int idRemover = sc.nextInt();
                        sc.nextLine();
                        estoqueService.remover(idRemover);
                        System.out.println("Item removido com sucesso!");
                    }
                    break;
                case 0:
                    System.out.println("Voltando ao Menu Principal..");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (opcao != 0);
    }
}

