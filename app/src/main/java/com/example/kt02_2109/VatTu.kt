package com.example.kt02_2109

data class VatTu(
    val maVatTu_2109: String,
    val tenVatTu_2109: String,
    val tonDau_2109: Int,
    val tenVietTat_2109: String,
    val nhomPhanLoai_2109: String
)
    fun String.chuanhoaTen_2109():String=trim()
    fun String.vietTatTen_2109(): String=
        trim().split(Regex("[\\s\\p{Z}]+"))
            .filter {it.isNotEmpty()}
            .joinToString("") {it.first().uppercase()}
    object QuyTacVatTu_2109 {
        fun taoMaVatTu_2109(soThuTu: Int):String =
            "VT$soThuTu"
        fun phanLoai_2109(soLuong: Int):String =
            when (soLuong){
                in 1..3 ->"tồn ít"
                in 4..6 ->"tồn vừa"
                in 7..9 ->"tồn nhiều"
                else -> "không họp lệ"
            }
    }