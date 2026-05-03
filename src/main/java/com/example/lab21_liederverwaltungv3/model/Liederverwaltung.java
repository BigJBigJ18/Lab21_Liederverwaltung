package com.example.lab21_liederverwaltungv3.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableArray;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.ArrayList;

public class Liederverwaltung {
    private ObservableList<Lied> lieder = FXCollections.observableArrayList(new ArrayList<>());

    public Liederverwaltung(){
        lieder.add(new Lied("Lied1", "Interpret1", "./Lieder/testLied1", LocalDate.of(2020, 1, 1)));
        lieder.add(new Lied("Lied2", "Interpret2", "./Lieder/testLied2", LocalDate.of(2020, 1, 2)));
        lieder.add(new Lied("Lied3", "Interpret3", "./Lieder/testLied3", LocalDate.of(2020, 1, 3)));
    }

    public ObservableList<Lied> getlieder() {
        return lieder;
    }
    public void addLied(Lied lied){
        lieder.add(lied);
    }
    public void removeLied(Lied lied){
        lied.delLied();
        lieder.remove(lied);
    }
}
