package ai.nova.assistant.memory

data class MemoryItem(val id: String, val text: String, val createdAt: Long)

interface MemoryRepository {
    suspend fun save(text: String): MemoryItem
    suspend fun search(query: String, limit: Int = 10): List<MemoryItem>
    suspend fun delete(id: String)
}
