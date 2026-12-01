package com.example.donhangdouong

fun String.chuanHoaTen_2301(): String{
    return  this.trim()
}

fun String.vietTatTen_2301(): String{
    val daTrim = this.trim()
    if(daTrim.isEmpty()) return ""
    return daTrim.split(Regex("\\s+")).filter { it.isNotEmpty() }.joinToString(""){
        it.first().uppercaseChar().toString()
    }
}
object QuyTacDon_2301 {
    fun taoMaDon_2301(soThuTu: Int): String{
        return "D$soThuTu"
    }

    fun phanLoai_2301(soLuong: Int): String{
        return when(soLuong){
            in 1..3 -> "Đơn nhỏ"
            in 4..6 -> "Đơn vừa"
            in 7..9 -> "Đơn lớn"
            else -> "Không hợp lệ"
        }
    }
}
