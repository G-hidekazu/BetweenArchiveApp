package com.between.archiveapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "archived_messages")
data class ArchivedMessage(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val sender: String,
    val content: String,
    val receivedAt: Long,
)
