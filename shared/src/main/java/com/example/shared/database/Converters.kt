package com.example.shared.database

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromListInt(list: List<Int?>?): String {
        val formatList = mutableListOf<Int>()
        list?.forEach { element ->
            element?.let {
                formatList.add(it)
            }
        }
        return formatList.joinToString(",")
    }

    @TypeConverter
    fun toListInt(data: String): List<Int>? {
        if (data.isEmpty()) return null

        return data.split(",").map { it.toInt() }
    }
}