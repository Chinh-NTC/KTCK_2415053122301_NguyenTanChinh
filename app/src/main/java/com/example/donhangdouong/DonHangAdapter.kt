package com.example.donhangdouong

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.donhangdouong.databinding.ItemDonHangBinding

class DonHangAdapter(
    private val dsDon_2301: MutableList<DonHang>,
    private val onChonDon_2301: (DonHang) -> Unit
): RecyclerView.Adapter<DonHangAdapter.DonHangViewHolder>(){
    inner class DonHangViewHolder(val binding: ItemDonHangBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DonHangViewHolder {
        val binding = ItemDonHangBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return DonHangViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: DonHangViewHolder,
        position: Int
    ) {
        val item = dsDon_2301[position]
        val tienGoc = item.soLuong_2301 * 1000
        holder.binding.tvDongChinh.text = "${item.maDon_2301} + ${item.tenKhach_2301} + ${item.soLuong_2301} + ${tienGoc}"
    }

    override fun getItemCount(): Int = dsDon_2301.size


}