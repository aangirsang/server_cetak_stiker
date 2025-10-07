package com.girsang.server_cetak_stiker.repository

import com.girsang.server_cetak_stiker.model.UmkmData
import org.springframework.data.jpa.repository.JpaRepository

interface UmkmRepository : JpaRepository<UmkmData, Long>