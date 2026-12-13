package model;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Prontuario {
   private int id;
   private Paciente paciente;
   private Medico medico;
   private LocalDateTime data;
   private String diagnostico;
   private String prescricao;
   private List<Opme> materiaisUtilizados = new ArrayList<>();

   public Prontuario(int id, Paciente paciente, Medico medico, LocalDateTime data, String diagnostico, String prescricao) {
    this.id = id;
    this.paciente = paciente;
    this.medico = medico;
    this.data = data;
    this.diagnostico = diagnostico;
    this.prescricao = prescricao;
   }

   public int getId() {
    return id;
   }

   public Paciente getPaciente() {
    return paciente;
   }

   public Medico getMedico() {
    return medico;
   }

   public LocalDateTime getData() {
    return data;
   }

   public String getDiagnostico() {
    return diagnostico;
   }

   public String getPrescricao() {
    return prescricao;
   }

   public List<Opme> getMateriaisUtilizados() {
    return materiaisUtilizados;
   }
   
   public void adicionarMaterial(Opme material) {
    materiaisUtilizados.add(material);
   }
   
}
