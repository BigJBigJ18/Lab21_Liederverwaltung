package com.example.lab21_liederverwaltungv3.view;

import com.example.lab21_liederverwaltungv3.control.LVController;
import com.example.lab21_liederverwaltungv3.model.Lied;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.File;
import java.util.Optional;


public class LVPane extends BorderPane {
    private Stage stage;
    private LVController controller;

    public LVPane(Stage stage) {
        this.stage = stage;
        this.controller=new LVController(this);

        init();
    }

    public void init(){
        initTop();
        initCenter();
    }

    public void initTop(){
        MenuBar mb=new MenuBar();
        Menu mVerwaltung = new Menu("Verwaltung");
        Menu mLied = new Menu("Lied");
        Menu mEinstellungen = new Menu("Einstellungen");
        MenuItem miVerwaltung=new MenuItem("Verwaltung");
        MenuItem miWiedergabeliste=new MenuItem("Wiedergabeliste");
        MenuItem miLied=new MenuItem("Lied");
        MenuItem miEinstellungen=new MenuItem("Einstellungen");

        miVerwaltung.setOnAction(e-> {
            setCenter(generateVerwaltungCenter());
        });

        miWiedergabeliste.setOnAction(e->{

        });

        mVerwaltung.getItems().addAll(miVerwaltung, miWiedergabeliste);
        mLied.getItems().add(miLied);
        mEinstellungen.getItems().add(miEinstellungen);

        mb.getMenus().addAll(mVerwaltung,mLied,mEinstellungen);
        setTop(mb);
    }

    public void initCenter(){
        setCenter(generateVerwaltungCenter());
    }

    public Node generateVerwaltungCenter(){
        SplitPane sp=new SplitPane();
        ObservableList<Lied> lieder=controller.getLieder();
        ListView lv=new ListView(lieder);
        Button addBt=new Button("Add");


        addBt.setOnAction(e->{
            Dialog<Lied> ad=new AddDialog(this);
            Optional<Lied> lied=ad.showAndWait();
            if(lied!=null && lied.isPresent()){
                controller.addLied(lied.get());
            }
        });

        sp.getItems().addAll(lv,addBt);
        return sp;
    }

    public void changeDialog(Lied l){
        ChangeDialog cd=new ChangeDialog(l, this);
        Optional<Lied> l2 = cd.showAndWait();
        if(l2.isPresent()){
            controller.delLied(l);
            controller.addLied(l2.get());
        }
    }

    public void delLied(Lied l){
        controller.delLied(l);
    }
}
