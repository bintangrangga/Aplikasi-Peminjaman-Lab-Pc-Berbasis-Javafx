package com.peminjaman.aplikasipeminjamanpc;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DataPCController {

    private void bukaHalaman(ActionEvent event, String fileFXML) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource(fileFXML));

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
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
    private void tambahData(ActionEvent event) {
        System.out.println("Tambah Data PC");
    }

    @FXML
    private void editData(ActionEvent event) {
        System.out.println("Edit Data PC");
    }

    @FXML
    private void hapusData(ActionEvent event) {
        System.out.println("Hapus Data PC");
    }

    @FXML
    private void resetData(ActionEvent event) {
        System.out.println("Reset Form");
    }
}