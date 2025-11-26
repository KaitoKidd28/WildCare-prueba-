/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.wildcarearnaucalvo.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author arnau
 */
public class Refugi {

    private String nom;
    private String tipusAnimal;
    private int capacitat;
    private List<Animal> animals;

    public Refugi(String nom, String tipusAnimal, int capacitat) {
        this.nom = nom;
        this.tipusAnimal = tipusAnimal;
        this.capacitat = capacitat;
        animals = new ArrayList<>();
    }

    public List<Animal> getAnimals() {
        return animals;
    }

    public void setAnimals(List<Animal> animals) {
        this.animals = animals;
    }
    
    

    public String getNom() {
        return nom;
    }

    public String getTipusAnimal() {
        return tipusAnimal;
    }

    public int getCapacitat() {
        return capacitat;
    }

}
