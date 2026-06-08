/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dados;

import java.time.LocalDate;

/**
 *
 * @author andre-nonaka
 */
public class Cliente {

    private int id;
    private String nome;
    private LocalDate nascimento;
    private String endereco;
    private String telefone;

    public Cliente(
        int id,
        String nome,
        LocalDate nascimento,
        String endereco,
        String telefone
    ) {
        this.id = id;
        this.nome = nome;
        this.nascimento = nascimento;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    public Cliente(
            String nome,
            LocalDate nascimento,
            String endereco,
            String telefone
    ) {
        this(-1, nome, nascimento, endereco, telefone);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getNascimento() {
        return nascimento;
    }

    public void setNascimento(LocalDate Nascimento) {
        this.nascimento = Nascimento;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    @Override
        public String toString() {
            return nome;
        }
    
   
    
}
