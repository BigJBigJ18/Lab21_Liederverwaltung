package com.example.lab21_liederverwaltungv3.control;

import com.example.lab21_liederverwaltungv3.model.Lied;
import com.example.lab21_liederverwaltungv3.model.Liederverwaltung;
import com.example.lab21_liederverwaltungv3.view.LVPane;
import javafx.collections.ObservableList;

public class LVController {
    private Liederverwaltung lv;
    private LVPane pane;

    public LVController(LVPane pane){
        lv=new Liederverwaltung();
        this.pane=pane;
    }

    public ObservableList<Lied> getLieder(){
        return lv.getlieder();
    }

    public void addLied(Lied lied){
        lv.addLied(lied);
    }

    public void delLied(Lied l){
        lv.removeLied(l);
    }
}
