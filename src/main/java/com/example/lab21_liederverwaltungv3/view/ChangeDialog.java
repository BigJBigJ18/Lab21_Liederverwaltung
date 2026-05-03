package com.example.lab21_liederverwaltungv3.view;

import com.example.lab21_liederverwaltungv3.model.Lied;
import javafx.event.ActionEvent;
import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Paint;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.util.Callback;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;


public class ChangeDialog extends Dialog<Lied> {
    private Lied lied;
    private Lied oldLied;
    private LVPane pane;
    private TextField tfTitel=new TextField();
    private TextField tfInterpret=new TextField();
    private TextField tfAlbum=new TextField();
    private TextField tfPfad=new TextField();
    private DatePicker dpErscheinung=new DatePicker();

    public ChangeDialog(Lied l, LVPane pane){
        this.pane=pane;
        this.oldLied=l;
        this.lied=l;
        tfTitel.setText(l.getTitel());
        tfInterpret.setText(l.getIntrepret());
        tfAlbum.setText(l.getAlbum());
        tfPfad.setText(l.getFile());
        dpErscheinung.setValue(l.getErscheinungsjahr());


        setTitle("Lied ändern oder löschen");
        getDialogPane().setContent(generateUI());

        ButtonType buttonTypeCancel = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        ButtonType buttonTypeDel = new ButtonType("Löschen", ButtonBar.ButtonData.CANCEL_CLOSE);
        ButtonType buttonTypeChange = new ButtonType("Ändern", ButtonBar.ButtonData.APPLY);
        getDialogPane().getButtonTypes().add(buttonTypeChange);
        getDialogPane().getButtonTypes().add(buttonTypeDel);
        getDialogPane().getButtonTypes().add(buttonTypeCancel);

        Button changeBt = (Button) getDialogPane().lookupButton(buttonTypeChange);
        changeBt.addEventFilter(ActionEvent.ACTION, e -> {
            if(!valid()){
                e.consume();
            }
        });

        Button delBt = (Button) getDialogPane().lookupButton(buttonTypeDel);
        delBt.addEventFilter(ActionEvent.ACTION, e -> {
            System.out.println("Trigger Del Button");
            pane.delLied(oldLied);
        });

        setResultConverter(buttonType ->{
            if(buttonType==buttonTypeChange){
                return lied;
            }
            return null;
        });

        tfPfad.setOnMouseClicked(e->{
            FileChooser fc=new FileChooser();
            fc.setInitialDirectory(new File("./"));
            File ret=fc.showSaveDialog(null);
            if(ret==null){
                return;
            }
            tfPfad.setText(ret.getPath());
        });
    }

    public Node generateUI(){
        SplitPane sp=new SplitPane();
        Text titel=new Text("Geben Sie hier die Daten um das Lied zu ändern oder löschen Sie es");
        GridPane dataPane = new GridPane();

        dataPane.setBorder(new Border(new BorderStroke(Paint.valueOf("FFFFFF"), BorderStrokeStyle.SOLID, new CornerRadii(5), new BorderWidths(1))));
        dataPane.setHgap(10);

        dataPane.add(new Label("Titel:"),0,0);
        dataPane.add(tfTitel,1,0);
        dataPane.add(new Label("Interpret:"),0,1);
        dataPane.add(tfInterpret,1,1);
        dataPane.add(new Label("Album:"),0,2);
        dataPane.add(tfAlbum,1,2);
        dataPane.add(new Label("Pfad:"),0,3);
        dataPane.add(tfPfad,1,3);
        dataPane.add(new Label("Erscheinungsdatum:"),0,4);
        dataPane.add(dpErscheinung,1,4);

        sp.setOrientation(Orientation.VERTICAL);
        sp.getItems().addAll(titel,dataPane);
        return sp;
    }

    public boolean valid(){
        try{
            lied=new Lied(tfTitel.getText(),tfInterpret.getText(), tfPfad.getText(), dpErscheinung.getValue());
            return true;
        }catch(Exception e){
            return false;
        }
    }
}
