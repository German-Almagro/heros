package com.example.examenrpg.viewmodels
import androidx.lifecycle.ViewModel
import com.example.examenrpg.recycler.Heroe
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
class ListViewModel : ViewModel() {
    private val items = listOf(
        Heroe(1, "Aldric", "Guerrero", 12),
        Heroe(2, "Selene", "Maga", 18),
        Heroe(3, "Borin", "Paladín", 9),
        Heroe(4, "Kira", "Arquera", 15),
        Heroe(5, "Thorn", "Druida", 21),
        Heroe(6, "Mira", "Clériga", 7)
    )
    private var searchText = ""
    private var ascending = true
    private val _uiState = MutableStateFlow<List<Heroe>>(items.toList())
    val uiState: StateFlow<List<Heroe>> = _uiState.asStateFlow()
    init {
        update()
    }
    fun setSearchText(text: String) {
        searchText = text
        update()
    }
    fun toggleSort() {
        ascending = !ascending
        update()
    }
    private fun update() {
        var result = items.toList()
        if (searchText.isNotBlank()) {
            result = result.filter { it.nombre.contains(searchText, ignoreCase = true) }
        }
        result = if (ascending) {
            result.sortedBy { it.nombre }
        } else {
            result.sortedByDescending { it.nombre }
        }
        _uiState.value = result
    }
}