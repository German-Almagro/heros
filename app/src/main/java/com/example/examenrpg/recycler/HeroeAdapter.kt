package com.example.examenrpg.recycler
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.examenrpg.databinding.ItemHeroeBinding


class HeroeAdapter(
    private var heroes: List<Heroe>
) : RecyclerView.Adapter<HeroeAdapter.ItemViewHolder>() {
    inner class ItemViewHolder(private val binding: ItemHeroeBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Heroe) {
            binding.tvClase.text = item.clase
            binding.tvNivel.text = "Nivel ${item.nivel}"
            binding.tvNombre.text = item.nombre
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemHeroeBinding.inflate(inflater, parent, false)
        return ItemViewHolder(binding)
    }
    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        holder.bind(heroes[position])
    }
    override fun getItemCount(): Int = heroes.size
    fun updateList(newItems: List<Heroe>) {
        heroes = newItems
        notifyDataSetChanged()
    }
}