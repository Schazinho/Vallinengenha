package com.example.data.repository

import com.example.data.local.QuoteRequestDao
import com.example.data.local.QuoteRequestEntity
import kotlinx.coroutines.flow.Flow

class QuoteRepository(private val dao: QuoteRequestDao) {
  val requests: Flow<List<QuoteRequestEntity>> = dao.observeAll()

  suspend fun saveRequest(request: QuoteRequestEntity): Long = dao.insert(request)

  suspend fun deleteRequest(id: Long) = dao.deleteById(id)
}
