package com.peminjaman.aplikasipeminjamanpc;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class PeminjamanController {

    private void bukaHalaman(ActionEvent event, String fileFXML) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource(fileFXML));

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.setScene(new Scene(root));

        stage.setTitle("Aplikasi Peminjaman PC");

        stage.show();
    }

    @FXML
    private void dashboard(ActionEvent event) throws IOException {
        bukaHalaman(event, "Dashboard.fxml");
    }

    @FXML
    private void dataPC(ActionEvent event) throws IOException {
        bukaHalaman(event, "DataPC.fxml");
    }

    @FXML
    private void peminjaman(ActionEvent event) throws IOException {
        bukaHalaman(event, "Peminjaman.fxml");
    }

    @FXML
    private void riwayat(ActionEvent event) throws IOException {
        bukaHalaman(event, "Riwayat.fxml");
    }

    @FXML
    private void simpan(ActionEvent event) {
        System.out.println("Data peminjaman disimpan");
    }

    @FXML
    private void reset(ActionEvent event) {
        System.out.println("Form direset");
    }
}