package service;

import java.util.ArrayList;
import java.util.List;

import exception.EntidadeNaoEncontradaException;
import exception.RegraDeNegocioException;
import model.Opme;

public class EstoqueService {
    private List<Opme> opmes = new ArrayList<>();
    private int proximoIdOpme = 1;

    public Opme cadastrar(String nome, int quantidade, double preco) {
        Opme opme = new Opme(proximoIdOpme, nome, quantidade, preco);
        opmes.add(opme);
        proximoIdOpme++;
        return opme;
    }

    public Opme buscarPorId(int id) {
        for (Opme opme : opmes) {
            if (opme.getId() == id) {
                return opme;
            }
        }
        throw new EntidadeNaoEncontradaException("Opme não cadastrado.");
    }

    public List<Opme> listarTodos() {
        return new ArrayList<>(opmes);
    }

    public void atualizar(int id, String novoNome, int novaQuantidade, double novoPreco) {
       Opme opme =  buscarPorId(id);
       opme.setNome(novoNome);
       opme.setPreco(novoPreco);
       opme.setQuantidade(novaQuantidade);
    }

    public Opme baixarEstoque(int idOpme, int quantidadeUsada) {
        Opme opme = buscarPorId(idOpme);
        if (opme.getQuantidade() < quantidadeUsada || quantidadeUsada <= 0) {
            throw new RegraDeNegocioException("Estoque insuficiente.");
        }
        int novaQuantidade = opme.getQuantidade() - quantidadeUsada;
        opme.setQuantidade(novaQuantidade);
        return opme;
    }

    public void remover(int id) {
        Opme opme = buscarPorId(id);
         opmes.remove(opme);   
            
    }

    

}
