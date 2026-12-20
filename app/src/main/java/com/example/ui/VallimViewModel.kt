package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.QuoteRequestEntity
import com.example.data.model.AppTab
import com.example.data.model.BuildingProfile
import com.example.data.model.ConstructionSystem
import com.example.data.model.EstimateResult
import com.example.data.model.PortfolioCategory
import com.example.data.model.PortfolioProject
import com.example.data.model.ReportScope
import com.example.data.model.ServiceCategory
import com.example.data.model.ServiceItem
import com.example.data.model.VallimCatalog
import com.example.data.repository.QuoteRepository
import java.text.NumberFormat
import java.util.Locale
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

data class QuoteFormState(
  val clientName: String = "",
  val company: String = "",
  val phone: String = "",
  val city: String = "",
  val notes: String = "",
  val nameError: Boolean = false,
  val phoneError: Boolean = false,
  val cityError: Boolean = false,
  val notesError: Boolean = false,
)

data class VallimUiState(
  val currentTab: AppTab = AppTab.HOME,
  val serviceFilter: ServiceCategory = ServiceCategory.ALL,
  val portfolioFilter: PortfolioCategory = PortfolioCategory.ALL,
  val selectedService: ServiceItem? = null,
  val selectedProject: PortfolioProject? = null,
  val showContactSheet: Boolean = false,
  val estimatorServiceId: String = VallimCatalog.services.first().id,
  val areaSqm: Float = 350f,
  val constructionSystem: ConstructionSystem = ConstructionSystem.REINFORCED_CONCRETE,
  val buildingProfile: BuildingProfile = BuildingProfile.COMMERCIAL,
  val reportScope: ReportScope = ReportScope.COMPLETE_REPORT,
  val expandedFaqIds: Set<String> = setOf("faq_1"),
  val form: QuoteFormState = QuoteFormState(),
  val scrollQuoteToEstimator: Int = 0,
  val scrollQuoteToForm: Int = 0,
) {
  val estimatorService: ServiceItem
    get() = VallimCatalog.services.firstOrNull { it.id == estimatorServiceId }
      ?: VallimCatalog.services.first()

  val estimate: EstimateResult
    get() = VallimCatalog.calculateEstimate(
      service = estimatorService,
      areaSqm = areaSqm,
      system = constructionSystem,
      profile = buildingProfile,
      reportScope = reportScope,
    )
}

class VallimViewModel(
  private val quoteRepository: QuoteRepository,
) : ViewModel() {

  private val _uiState = MutableStateFlow(VallimUiState())
  val uiState: StateFlow<VallimUiState> = _uiState.asStateFlow()

  val savedRequests: StateFlow<List<QuoteRequestEntity>> =
    quoteRepository.requests.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5_000),
      initialValue = emptyList(),
    )

  fun selectTab(tab: AppTab) {
    _uiState.update { it.copy(currentTab = tab) }
  }

  fun openEstimator() {
    _uiState.update {
      it.copy(
        currentTab = AppTab.QUOTE,
        scrollQuoteToEstimator = it.scrollQuoteToEstimator + 1,
      )
    }
  }

  fun openQuoteForm(preselectedServiceId: String? = null) {
    _uiState.update {
      it.copy(
        currentTab = AppTab.QUOTE,
        selectedService = null,
        selectedProject = null,
        estimatorServiceId = preselectedServiceId ?: it.estimatorServiceId,
        scrollQuoteToForm = it.scrollQuoteToForm + 1,
      )
    }
  }

  fun setServiceFilter(category: ServiceCategory) {
    _uiState.update { it.copy(serviceFilter = category) }
  }

  fun setPortfolioFilter(category: PortfolioCategory) {
    _uiState.update { it.copy(portfolioFilter = category) }
  }

  fun openServiceDetail(service: ServiceItem) {
    _uiState.update { it.copy(selectedService = service) }
  }

  fun closeServiceDetail() {
    _uiState.update { it.copy(selectedService = null) }
  }

  fun openProjectDetail(project: PortfolioProject) {
    _uiState.update { it.copy(selectedProject = project) }
  }

  fun closeProjectDetail() {
    _uiState.update { it.copy(selectedProject = null) }
  }

  fun openContactSheet() {
    _uiState.update { it.copy(showContactSheet = true) }
  }

  fun closeContactSheet() {
    _uiState.update { it.copy(showContactSheet = false) }
  }

  fun selectEstimatorService(serviceId: String) {
    _uiState.update { it.copy(estimatorServiceId = serviceId) }
  }

  fun setAreaSqm(area: Float) {
    _uiState.update { it.copy(areaSqm = area.coerceIn(50f, 5000f)) }
  }

  fun setConstructionSystem(system: ConstructionSystem) {
    _uiState.update { it.copy(constructionSystem = system) }
  }

  fun setBuildingProfile(profile: BuildingProfile) {
    _uiState.update { it.copy(buildingProfile = profile) }
  }

  fun setReportScope(scope: ReportScope) {
    _uiState.update { it.copy(reportScope = scope) }
  }

  fun toggleFaq(faqId: String) {
    _uiState.update { state ->
      val updated = state.expandedFaqIds.toMutableSet()
      if (!updated.add(faqId)) updated.remove(faqId)
      state.copy(expandedFaqIds = updated)
    }
  }

  fun updateClientName(value: String) {
    _uiState.update { it.copy(form = it.form.copy(clientName = value, nameError = false)) }
  }

  fun updateCompany(value: String) {
    _uiState.update { it.copy(form = it.form.copy(company = value)) }
  }

  fun updatePhone(value: String) {
    _uiState.update { it.copy(form = it.form.copy(phone = value, phoneError = false)) }
  }

  fun updateCity(value: String) {
    _uiState.update { it.copy(form = it.form.copy(city = value, cityError = false)) }
  }

  fun updateNotes(value: String) {
    _uiState.update { it.copy(form = it.form.copy(notes = value, notesError = false)) }
  }

  fun validateForm(): Boolean {
    val form = _uiState.value.form
    val nameErr = form.clientName.trim().length < 2
    val digits = form.phone.filter { it.isDigit() }
    val phoneErr = digits.length < 10
    val cityErr = form.city.trim().length < 2
    val notesErr = form.notes.trim().length < 5
    _uiState.update {
      it.copy(
        form = it.form.copy(
          nameError = nameErr,
          phoneError = phoneErr,
          cityError = cityErr,
          notesError = notesErr,
        ),
      )
    }
    return !(nameErr || phoneErr || cityErr || notesErr)
  }

  fun saveQuoteRequest(status: String, clearForm: Boolean): QuoteRequestEntity {
    val state = _uiState.value
    val service = state.estimatorService
    val estimate = state.estimate
    val brl = NumberFormat.getCurrencyInstance(Locale("pt", "BR")).apply {
      maximumFractionDigits = 0
    }
    val rangeLabel = "${brl.format(estimate.minTotal)} a ${brl.format(estimate.maxTotal)}"
    val areaOrScope = if (service.isReport) {
      state.reportScope.label
    } else {
      "${state.areaSqm.roundToInt()} m²"
    }
    val entity = QuoteRequestEntity(
      serviceId = service.id,
      serviceTitle = service.title,
      systemLabel = if (service.isReport) "Vistoria / Laudo" else state.constructionSystem.label,
      profileLabel = state.buildingProfile.label,
      areaOrScopeLabel = areaOrScope,
      estimatedRangeLabel = rangeLabel,
      clientName = state.form.clientName.trim().ifEmpty { "Cliente" },
      company = state.form.company.trim(),
      phone = state.form.phone.trim(),
      city = state.form.city.trim(),
      notes = state.form.notes.trim(),
      status = status,
      createdAtMillis = System.currentTimeMillis(),
    )
    viewModelScope.launch {
      quoteRepository.saveRequest(entity)
    }
    if (clearForm) {
      _uiState.update { it.copy(form = QuoteFormState()) }
    }
    return entity
  }

  fun deleteQuoteRequest(id: Long) {
    viewModelScope.launch {
      quoteRepository.deleteRequest(id)
    }
  }

  fun buildWhatsAppMessage(request: QuoteRequestEntity): String {
    val lines = buildList {
      add("Olá, Eng. Camila! Gostaria de solicitar um orçamento pela Vallim Engenharia.")
      add("")
      add("• Serviço: ${request.serviceTitle}")
      add("• Tipo / Sistema: ${request.systemLabel}")
      add("• Perfil da obra: ${request.profileLabel}")
      add("• Área / Escopo: ${request.areaOrScopeLabel}")
      add("• Faixa referencial no app: ${request.estimatedRangeLabel}")
      if (request.clientName.isNotBlank() && request.clientName != "Cliente") {
        add("• Nome: ${request.clientName}")
      }
      if (request.company.isNotBlank()) add("• Empresa: ${request.company}")
      if (request.phone.isNotBlank()) add("• Telefone: ${request.phone}")
      if (request.city.isNotBlank()) add("• Cidade/UF: ${request.city}")
      if (request.notes.isNotBlank()) {
        add("")
        add("Descrição: ${request.notes}")
      }
    }
    return lines.joinToString("\n")
  }
}

class VallimViewModelFactory(
  private val quoteRepository: QuoteRepository,
) : ViewModelProvider.Factory {
  @Suppress("UNCHECKED_CAST")
  override fun <T : ViewModel> create(modelClass: Class<T>): T {
    if (modelClass.isAssignableFrom(VallimViewModel::class.java)) {
      return VallimViewModel(quoteRepository) as T
    }
    throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
  }
}
