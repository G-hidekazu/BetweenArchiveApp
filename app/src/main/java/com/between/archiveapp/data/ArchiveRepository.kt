package com.between.archiveapp.data

import kotlinx.coroutines.flow.Flow

class ArchiveRepository(private val dao: ArchivedMessageDao) {
    fun observeMessages(): Flow<List<ArchivedMessage>> = dao.observeAll()

    suspend fun addMessage(sender: String, content: String, receivedAt: Long) {
        dao.insert(
            ArchivedMessage(
                sender = sender,
                content = content,
                receivedAt = receivedAt,
            ),
        )
    }

    suspend fun clearAll() {
        dao.clearAll()
    }
}
