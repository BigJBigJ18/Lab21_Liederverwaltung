package com.example.lab21_liederverwaltungv3.model;

import java.io.*;
import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class Lied implements Serializable {
    private String titel;
    private String intrepret;
    private String file;
    private LocalDate erscheinungsjahr;
    private String album;

    public Lied(String titel, String interpret, String file, LocalDate erscheinungsjahr) {
        setTitel(titel);
        setIntrepret(interpret);
        setFile(file);
        setErscheinungsjahr(erscheinungsjahr);
        saveLied();
    }

    public String getTitel() {
        return titel;
    }
    public String getIntrepret() {
        return intrepret;
    }
    public String getFile() {
        return file;
    }
    public LocalDate getErscheinungsjahr() {
        return erscheinungsjahr;
    }
    public String getAlbum() {
        return album;
    }


    public void setTitel(String titel) {
        if(titel==null || titel.isBlank()){
            throw new IllegalArgumentException("Titel nicht vorhanden");
        }
        this.titel = titel;
    }
    public void setIntrepret(String intrepret) {
        if(intrepret==null || intrepret.isBlank()){
            throw new IllegalArgumentException("Intrepret nicht vorhanden");
        }
        this.intrepret = intrepret;
    }
    public void setFile(String file) {
        if(file==null || file.isBlank()){
            throw new IllegalArgumentException("File nicht vorhanden");
        }
        this.file = file;
    }
    public void setErscheinungsjahr(LocalDate erscheinungsjahr) {
        if(erscheinungsjahr==null){
            throw new IllegalArgumentException("Erscheinungsjahr nicht vorhanden");
        }
        this.erscheinungsjahr = erscheinungsjahr;
    }

    public String toString() {

        String[] fullname=intrepret.split(" ");
        fullname[fullname.length-1]=fullname[fullname.length-1].toUpperCase();

        StringBuilder sb=new StringBuilder();
        sb.append("\""+getTitel()+"\" von \"");
        for (int i = 0; i < fullname.length; i++) {
            sb.append(fullname[i]+" ");
        }
        sb.append("\" abgespeichert im \""+getFile()+"\"; erschienen am"+erscheinungsjahr +")\n");
        return sb.toString();
    }

    public void saveLied(){
        if(file==null || file.equals("unknown") || file.isBlank()){
            return;
        }
        try{
            if(!(new File(getFile()).exists())){
                new File(getFile()).createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try(ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(getFile()))){

            oos.writeObject(this);
            oos.flush();
            System.out.println("File "+getFile()+" wurde erfolgreich gespeichert");
        } catch (Exception e) {
            System.err.println("Lied "+titel+"konnte nicht in "+getFile()+" gespeichert werden");
            System.err.println("Errortext: "+e.getMessage());
            e.printStackTrace();
        }
    }

    public void delLied(){
        try{
            File f=new File(getFile());
            System.out.println(getFile());
            if(f.exists()){
                f.delete();
            }
        }catch (Exception e){
            System.err.println("File "+getFile()+" konnte nicht gelöscht werden");
        }
    }

    public void ausgeben(){
        System.out.println(toString());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Lied lied = (Lied) o;
        return Objects.equals(titel, lied.titel) && Objects.equals(intrepret, lied.intrepret) && Objects.equals(file, lied.file) && Objects.equals(erscheinungsjahr, lied.erscheinungsjahr) && Objects.equals(album, lied.album);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titel, intrepret, file, erscheinungsjahr, album);
    }
}
