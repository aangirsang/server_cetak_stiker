package com.girsang.server_cetak_stiker

import javafx.application.Application
import javafx.fxml.FXMLLoader
import javafx.scene.Scene
import javafx.stage.Stage

class ServerUI : Application() {
    override fun start(primaryStage: Stage) {
        val fxml = javaClass.getResource("/main.fxml")
        val root = FXMLLoader.load<javafx.scene.layout.VBox>(fxml)
        val scene = Scene(root)
        primaryStage.title = "Server Cetak Stiker"
        primaryStage.scene = scene
        primaryStage.show()
    }
}

fun main() {
    Application.launch(ServerUI::class.java)
}