package com.girsang.server_cetak_stiker

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ServerApp

fun main(args: Array<String>) {
    runApplication<ServerApp>(*args)
}
