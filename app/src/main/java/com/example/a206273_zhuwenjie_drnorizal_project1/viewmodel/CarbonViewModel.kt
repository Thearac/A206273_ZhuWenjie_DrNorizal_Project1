package com.example.a206273_zhuwenjie_drnorizal_project1.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.a206273_zhuwenjie_drnorizal_project1.data.ActionRecord
import com.example.a206273_zhuwenjie_drnorizal_project1.data.CarbonAction
import com.example.a206273_zhuwenjie_drnorizal_project1.data.sampleActions

class CarbonViewModel : ViewModel() {

    var userName by mutableStateOf("")
        private set

    var isLoggedIn by mutableStateOf(false)
        private set

    val actions: List<CarbonAction> = sampleActions

    val records = mutableStateListOf<ActionRecord>()

    private var nextId = 0

    val totalPoints: Int
        get() = records.sumOf { it.points }

    fun login(name: String) {
        if (name.isNotBlank()) {
            userName = name
            isLoggedIn = true
        }
    }

    fun logout() {
        userName = ""
        isLoggedIn = false
        records.clear()
    }

    fun addRecord(action: CarbonAction) {
        records.add(
            ActionRecord(
                id = nextId++,
                emoji = action.emoji,
                title = action.title,
                points = action.points,
                detail = action.detail
            )
        )
    }

    fun addCustomRecord(emoji: String, title: String, points: Int, detail: String) {
        records.add(
            ActionRecord(
                id = nextId++,
                emoji = emoji,
                title = title,
                points = points,
                detail = detail
            )
        )
    }

    fun deleteRecord(record: ActionRecord) {
        records.remove(record)
    }

    fun getRecordById(id: Int): ActionRecord? =
        records.firstOrNull { it.id == id }
}