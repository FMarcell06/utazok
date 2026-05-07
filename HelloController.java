package com.example.utazokgui;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HelloController {
    @FXML
    public ListView varosView;
    @FXML
    public ListView utazasVIew;

    List<String> varosok = new ArrayList<>();

    ObservableList<Utazo> utazok = FXCollections.observableArrayList();

    private FileChooser fc = new FileChooser();

    public void initialize(){
        fc.setInitialDirectory(new File("./"));
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV fájlok","*.csv"));
    }

    public void szures(){
        utazasVIew.getItems().clear();
        int varosIndex = varosView.getSelectionModel().getSelectedIndex();
        String selectedVaros = varosok.get(varosIndex);
        List<Utazo> keres = utazok.stream().filter(obj->obj.getVaros().equals(selectedVaros)).toList();
        keres.forEach((obj)->utazasVIew.getItems().add(obj.toString()));
    }

    public void onMegnyitasClick(ActionEvent actionEvent) {
        File fbe = fc.showOpenDialog(varosView.getScene().getWindow());
        varosView.getItems().clear();
        readData(fbe);
        System.out.println("beolvasott adat:" + utazok.size());
        varosok = utazok.stream().map(obj->obj.getVaros()).distinct().sorted().toList();
        varosok.forEach((obj)->varosView.getItems().add(obj));
        varosView.getSelectionModel().select(0);
        szures();
    }

    public void readData(File fbe){
        utazok.clear();
        try(Scanner scanner = new Scanner(fbe)){
            while (scanner.hasNextLine()){
                utazok.add(new Utazo(scanner.nextLine()));
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public void onKilepesClick(ActionEvent actionEvent) {
        Platform.exit();
    }

    public void onNevjegyClick(ActionEvent actionEvent) {
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.setTitle("Névjegy");
        info.setHeaderText(null);
        info.setContentText("Utazók v1.0.0\n (C) Kandó");
        info.showAndWait();
    }
}
