package com.example.data.model

import androidx.annotation.DrawableRes

enum class AppTab(val label: String) {
  HOME("Início"),
  SERVICES("Serviços"),
  PORTFOLIO("Obras"),
  QUOTE("Orçamento"),
}

enum class ServiceCategory(val label: String) {
  ALL("Todos"),
  DESIGN("Projetos"),
  REPORT("Laudos"),
  EXECUTION("Obras"),
}

enum class PortfolioCategory(val label: String) {
  ALL("Todas"),
  LOGISTICS("Logística"),
  COMMERCIAL("Comercial"),
  STRUCTURAL("Estrutural"),
  REPORTS("Laudos"),
}

enum class BlueprintType {
  STRUCTURAL_FRAME,
  EXECUTIVE_GRID,
  INSPECTION_REPORT,
  REINFORCEMENT,
  COMMERCIAL_LAYOUT,
}

enum class ConstructionSystem(val label: String, val multiplier: Double) {
  REINFORCED_CONCRETE("Concreto armado", 1.0),
  STEEL_STRUCTURE("Estrutura metálica", 1.18),
  STRUCTURAL_MASONRY("Alvenaria estrutural", 0.90),
  MIXED_SYSTEM("Sistema misto", 1.10),
}

enum class BuildingProfile(val label: String, val multiplier: Double) {
  COMMERCIAL("Comercial / Corporativo", 1.0),
  LOGISTICS("Galpão / Logístico", 0.88),
  INDUSTRIAL("Industrial", 1.22),
  RESIDENTIAL("Residencial", 0.95),
}

enum class ReportScope(
  val label: String,
  val minPrice: Int,
  val maxPrice: Int,
  val minDays: Int,
  val maxDays: Int,
) {
  VISUAL_INSPECTION("Vistoria pontual / trincas", 1200, 2600, 5, 8),
  COMPLETE_REPORT("Laudo estrutural completo", 2800, 6800, 10, 15),
  COMPLEX_EXPERTISE("Laudo com ensaios ou grande porte", 8500, 18000, 15, 25),
}

data class MetricItem(
  val value: String,
  val description: String,
)

data class ServiceItem(
  val id: String,
  val title: String,
  val shortTitle: String,
  val category: ServiceCategory,
  val badge: String,
  val summary: String,
  val description: String,
  val deliverables: List<String>,
  val standards: List<String>,
  val estimatedTimeline: String,
  val coverage: String,
  val blueprintType: BlueprintType,
  val isReport: Boolean = false,
  val baseRateMinPerSqm: Double = 18.0,
  val baseRateMaxPerSqm: Double = 36.0,
  val minimumFee: Int = 2800,
)

data class PortfolioProject(
  val id: String,
  val badge: String,
  val category: PortfolioCategory,
  val title: String,
  val subtitle: String,
  val challenge: String,
  val solution: String,
  val highlights: List<String>,
  val relatedServiceId: String,
  @DrawableRes val imageRes: Int? = null,
  val imageContentDesc: String? = null,
  val blueprintType: BlueprintType? = null,
  val locationLabel: String,
  val scopeLabel: String,
)

data class ProcessStep(
  val number: String,
  val title: String,
  val description: String,
)

data class FaqItem(
  val id: String,
  val question: String,
  val answer: String,
)

data class EstimateResult(
  val minTotal: Int,
  val maxTotal: Int,
  val minDays: Int,
  val maxDays: Int,
  val unitNote: String,
  val includedSummary: String,
)
