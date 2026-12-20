package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quote_requests")
data class QuoteRequestEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val serviceId: String,
  val serviceTitle: String,
  val systemLabel: String,
  val profileLabel: String,
  val areaOrScopeLabel: String,
  val estimatedRangeLabel: String,
  val clientName: String,
  val company: String,
  val phone: String,
  val city: String,
  val notes: String,
  val status: String, // "Rascunho" or "Enviado via WhatsApp"
  val createdAtMillis: Long,
)
