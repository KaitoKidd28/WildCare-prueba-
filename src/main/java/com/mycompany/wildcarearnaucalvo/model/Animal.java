/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.wildcarearnaucalvo.model;

/**
 *
 * @author arnau
 */
public class Animal {
    
    private int id;
    private String nom;
    private String tipus;
    private int anyIngres;
    private String salut;
    private boolean esBebe;

    public Animal(String nom, String tipus, int anyIngres, String salut, boolean esBebe) {
        this.nom = nom;
        this.tipus = tipus;
        this.anyIngres = anyIngres;
        this.salut = salut;
        this.esBebe = esBebe;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    
    public String getNom() {
        return nom;
    }

    public String getTipus() {
        return tipus;
    }

    public int getAnyIngres() {
        return anyIngres;
    }

    public String getSalut() {
        return salut;
    }

    public boolean isEsBebe() {
        return esBebe;
    }

}
