package com.peminjaman.aplikasipeminjamanpc;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class AplikasiPeminjamanPCBaru extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // Cek apakah Dashboard.fxml ditemukan
        URL url = AplikasiPeminjamanPCBaru.class.getResource(
                "/com/peminjaman/aplikasipeminjamanpc/Dashboard.fxml");

        System.out.println("Lokasi FXML = " + url);

        if (url == null) {
            throw new RuntimeException("Dashboard.fxml tidak ditemukan!");
        }

        FXMLLoader loader = new FXMLLoader(url);

        Scene scene = new Scene(loader.load(), 800, 600);

        stage.setTitle("Aplikasi Peminjaman PC");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}