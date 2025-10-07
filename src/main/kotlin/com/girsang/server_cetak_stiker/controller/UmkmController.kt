package com.girsang.server_cetak_stiker.controller

import com.girsang.server_cetak_stiker.model.UmkmData
import com.girsang.server_cetak_stiker.repository.UmkmRepository
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("api/umkmdata")
@CrossOrigin(origins = ["*"])
class UmkmController (private val repo: UmkmRepository) {

    @GetMapping
    fun semua(): List<UmkmData> = repo.findAll()

    @GetMapping("/{id}")
    fun cariId(@PathVariable id: Long): UmkmData = repo.findById(id).orElseThrow()

    @PostMapping
    fun simpan(@RequestBody umkmData: UmkmData): UmkmData = repo.save(umkmData)

    @PutMapping("/{id}")
    fun ubah(@PathVariable id: Long, @RequestBody umkmData: UmkmData): UmkmData{
        val existing = repo.findById(id).orElseThrow()
        val ubah = existing.copy(namaPemilik = umkmData.namaPemilik, namaUMKM = umkmData.namaUMKM)
        return  repo.save(ubah)
    }
    @DeleteMapping("/{id}")
    fun hapus(@PathVariable id: Long) = repo.deleteById(id)
}