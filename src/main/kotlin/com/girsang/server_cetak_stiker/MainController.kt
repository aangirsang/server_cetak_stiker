package com.girsang.server_cetak_stiker

import javafx.application.Platform
import javafx.fxml.FXML
import javafx.fxml.Initializable
import javafx.scene.control.Button
import javafx.scene.control.Label
import kotlinx.coroutines.*
import org.springframework.boot.SpringApplication
import org.springframework.context.ConfigurableApplicationContext
import java.net.URL
import java.util.*

class MainController : Initializable {

    @FXML
    private lateinit var btnStart: Button

    @FXML
    private lateinit var btnStop: Button

    @FXML
    private lateinit var lblStatus: Label

    private var serverContext: ConfigurableApplicationContext? = null
    private var serverJob: Job? = null

    override fun initialize(location: URL?, resources: ResourceBundle?) {
        lblStatus.text = "Server belum berjalan"
        btnStart.setOnAction { startServer() }
        btnStop.setOnAction { stopServer() }
    }

    private fun startServer() {
        if (serverJob?.isActive == true) {
            Platform.runLater { lblStatus.text = "Server sudah berjalan!" }
            return
        }

        serverJob = GlobalScope.launch(Dispatchers.IO) {
            try {
                Platform.runLater { lblStatus.text = "Menjalankan server..." }
                serverContext = SpringApplication.run(ServerApp::class.java)
                Platform.runLater { lblStatus.text = "Server berjalan di http://localhost:8080" }
            } catch (e: Exception) {
                e.printStackTrace()
                Platform.runLater { lblStatus.text = "Gagal menjalankan server: ${e.message}" }
            }
        }
    }

    private fun stopServer() {
        GlobalScope.launch(Dispatchers.IO) {
            try {
                serverContext?.close()
                serverJob?.cancel()
                Platform.runLater { lblStatus.text = "Server dihentikan" }
            } catch (e: Exception) {
                Platform.runLater { lblStatus.text = "Gagal menghentikan server: ${e.message}" }
            }
        }
    }
}
