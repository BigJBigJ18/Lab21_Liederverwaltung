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


public class AddDialog extends Dialog<Lied> {
    private Lied lied;
    private LVPane pane;
    private TextField tfTitel=new TextField();
    private TextField tfInterpret=new TextField();
    private TextField tfAlbum=new TextField();
    private TextField tfPfad=new TextField();
    private DatePicker dpErscheinung=new DatePicker();

    public AddDialog(LVPane pane){
        this.pane=pane;

        setTitle("Lied hinzufügen");
        getDialogPane().setContent(generateUI());

        ButtonType buttonTypeCancel = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        ButtonType buttonTypeOk = new ButtonType("OK", ButtonBar.ButtonData.APPLY);
        getDialogPane().getButtonTypes().addAll(buttonTypeOk, buttonTypeCancel);

        Button okButton = (Button) getDialogPane().lookupButton(buttonTypeOk);
        okButton.addEventFilter(ActionEvent.ACTION, e -> {
            if(!valid()){
                e.consume();
            }
        });

        setResultConverter(buttonType ->{
            if(buttonType==buttonTypeOk){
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
        Text titel=new Text("Geben Sie hier die Daten ein um ein neues Lied aufzunehmen");
        VBox vb=new VBox();
        Button chooseBt = new Button("Wähle Lied");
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

        chooseBt.setOnAction(e->{
            FileChooser fc=new FileChooser();
            fc.setInitialDirectory(new File("./"));
            File ret=fc.showOpenDialog(null);
            if(ret==null){
                return;
            }
            try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream(ret))){
                Object o=ois.readObject();
                if(o instanceof Lied){
                    Lied l=(Lied)o;
                    pane.changeDialog(l);
                    close();
                }else {
                    return;
                }
            }catch (Exception ex){
                ex.printStackTrace();
            }


        });

        vb.getChildren().addAll(chooseBt,dataPane);

        sp.setOrientation(Orientation.VERTICAL);
        sp.getItems().addAll(titel,vb);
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
