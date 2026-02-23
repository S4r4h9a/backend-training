package com.sarah.training.model;

public class Utente {

    private String nome;
    private String email;
    private String password;
    private String ruolo;
    private boolean attivo;

    public Utente(String nome, String email, String password, String ruolo){
    this.nome = nome;
    this.email = email;
    this.password = password;
    this.ruolo = ruolo;
    this.attivo = true; //di default è attivo
    }

    public void cambiaPassword(String nuovaPassword){
        this.password = nuovaPassword;
    }

    public void disattivaUtente(){
        this.attivo = false;
    }

    public boolean verificaPassword(String passwordInserita){
        return this.password.equals(passwordInserita);
    }

    @Override
    public String toString() {
        return "Utente {" +
                "Nome = '" + nome + '\'' +
                ", Email = '" + email + '\'' +
                ", Ruolo = '" + ruolo + '\'' +
                ", Attivo = " + attivo +
                '}';
    }
}
