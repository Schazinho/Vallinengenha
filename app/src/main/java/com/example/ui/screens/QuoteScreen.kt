package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.QuoteRequestEntity
import com.example.data.model.BuildingProfile
import com.example.data.model.ConstructionSystem
import com.example.data.model.ReportScope
import com.example.data.model.VallimCatalog
import com.example.ui.VallimUiState
import com.example.ui.components.BrandFooter
import com.example.ui.components.CategoryPill
import com.example.ui.components.EngineerContactCard
import com.example.ui.components.SectionEyebrow
import com.example.ui.components.formatBrl
import com.example.ui.components.formatDatePtBr
import com.example.ui.theme.LoraFontFamily
import com.example.ui.theme.VallimThemeTokens
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuoteScreen(
  uiState: VallimUiState,
  savedRequests: List<QuoteRequestEntity>,
  onSelectService: (String) -> Unit,
  onAreaChange: (Float) -> Unit,
  onSystemSelect: (ConstructionSystem) -> Unit,
  onProfileSelect: (BuildingProfile) -> Unit,
  onReportScopeSelect: (ReportScope) -> Unit,
  onNameChange: (String) -> Unit,
  onCompanyChange: (String) -> Unit,
  onPhoneChange: (String) -> Unit,
  onCityChange: (String) -> Unit,
  onNotesChange: (String) -> Unit,
  onSendWhatsAppSubmit: () -> Unit,
  onSaveDraftClick: () -> Unit,
  onResendSavedRequest: (QuoteRequestEntity) -> Unit,
  onDeleteSavedRequest: (Long) -> Unit,
  onToggleFaq: (String) -> Unit,
  onDirectWhatsApp: () -> Unit,
  onCallClick: () -> Unit,
  onCopyPhoneClick: () -> Unit,
  onInstagramClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val listState = rememberLazyListState()
  val extended = VallimThemeTokens.extended
  val service = uiState.estimatorService
  val estimate = uiState.estimate

  LaunchedEffect(uiState.scrollQuoteToEstimator) {
    if (uiState.scrollQuoteToEstimator > 0) {
      listState.animateScrollToItem(0)
    }
  }
  LaunchedEffect(uiState.scrollQuoteToForm) {
    if (uiState.scrollQuoteToForm > 0) {
      listState.animateScrollToItem(2)
    }
  }

  LazyColumn(
    state = listState,
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 18.dp),
    verticalArrangement = Arrangement.spacedBy(18.dp),
  ) {
    // 1. Header
    item(key = "estimator_header") {
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionEyebrow(stringResource(R.string.section_estimator_eyebrow))
        Text(
          text = stringResource(R.string.section_estimator_title),
          style = MaterialTheme.typography.headlineLarge,
          color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
          text = "Simule uma faixa referencial para o seu projeto ou laudo e envie os dados diretamente para proposta fechada por escrito.",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }

    // 2. Interactive Estimator Card
    item(key = "estimator_card") {
      Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          // Service selection
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Tipo de serviço", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              VallimCatalog.services.forEach { item ->
                val selected = item.id == uiState.estimatorServiceId
                FilterChip(
                  selected = selected,
                  onClick = { onSelectService(item.id) },
                  label = { Text(item.shortTitle) },
                  modifier = Modifier.testTag("estimator_service_${item.id}"),
                  colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                  ),
                )
              }
            }
          }

          // Building Profile
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Perfil da edificação", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
            FlowRow(
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              BuildingProfile.entries.forEach { profile ->
                val selected = profile == uiState.buildingProfile
                FilterChip(
                  selected = selected,
                  onClick = { onProfileSelect(profile) },
                  label = { Text(profile.label) },
                  modifier = Modifier.testTag("estimator_profile_${profile.name.lowercase()}"),
                  colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    selectedLabelColor = MaterialTheme.colorScheme.primary,
                  ),
                )
              }
            }
          }

          // Conditional controls: Report scope vs Area + Construction System
          if (service.isReport) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              Text("Complexidade do laudo", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
              ReportScope.entries.forEach { scope ->
                val selected = scope == uiState.reportScope
                Surface(
                  modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onReportScopeSelect(scope) }
                    .testTag("estimator_scope_${scope.name.lowercase()}"),
                  shape = RoundedCornerShape(10.dp),
                  color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                  border = BorderStroke(
                    width = if (selected) 1.5.dp else 1.dp,
                    color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                  ),
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                  ) {
                    Text(
                      text = scope.label,
                      style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                      ),
                      color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                      text = "${scope.minDays}–${scope.maxDays}d",
                      style = MaterialTheme.typography.labelMedium,
                      color = MaterialTheme.colorScheme.primary,
                    )
                  }
                }
              }
            }
          } else {
            // Area slider
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text("Área construída estimada", style = MaterialTheme.typography.titleSmall)
                Text(
                  text = "${uiState.areaSqm.roundToInt()} m²",
                  fontFamily = LoraFontFamily,
                  fontWeight = FontWeight.Bold,
                  fontSize = 18.sp,
                  color = MaterialTheme.colorScheme.primary,
                )
              }
              Slider(
                value = uiState.areaSqm,
                onValueChange = onAreaChange,
                valueRange = 50f..5000f,
                modifier = Modifier.testTag("estimator_area_slider"),
                colors = SliderDefaults.colors(
                  thumbColor = MaterialTheme.colorScheme.primary,
                  activeTrackColor = MaterialTheme.colorScheme.primary,
                ),
              )
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Text("50 m²", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("2.500 m²", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("5.000 m²", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
              }
            }

            // Construction system
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              Text("Sistema construtivo", style = MaterialTheme.typography.titleSmall)
              FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                ConstructionSystem.entries.forEach { system ->
                  val selected = system == uiState.constructionSystem
                  FilterChip(
                    selected = selected,
                    onClick = { onSystemSelect(system) },
                    label = { Text(system.label) },
                    modifier = Modifier.testTag("estimator_system_${system.name.lowercase()}"),
                    colors = FilterChipDefaults.filterChipColors(
                      selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                      selectedLabelColor = MaterialTheme.colorScheme.primary,
                    ),
                  )
                }
              }
            }
          }

          // Result Display Banner
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .background(
                Brush.linearGradient(
                  listOf(Color(0xFF0A2E44), Color(0xFF134662)),
                ),
                RoundedCornerShape(14.dp),
              )
              .padding(16.dp),
          ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              Text(
                text = "FAIXA REFERENCIAL ESTIMADA",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF9ACBE5),
              )
              Text(
                text = "${formatBrl(estimate.minTotal)} — ${formatBrl(estimate.maxTotal)}",
                fontFamily = LoraFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                lineHeight = 30.sp,
                color = Color.White,
                modifier = Modifier.testTag("estimator_result_value"),
              )
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = Icons.Outlined.Schedule,
                  contentDescription = null,
                  tint = Color(0xFF9ACBE5),
                  modifier = Modifier.size(16.dp),
                )
                Text(
                  text = "Prazo médio: ${estimate.minDays} a ${estimate.maxDays} dias úteis",
                  style = MaterialTheme.typography.bodySmall,
                  color = Color.White.copy(alpha = 0.9f),
                )
              }
              Text(
                text = estimate.includedSummary,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.78f),
              )
            }
          }

          Row(
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.Info,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier
                .padding(top = 2.dp)
                .size(16.dp),
            )
            Text(
              text = stringResource(R.string.section_estimator_disclaimer),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }

    // 3. Written Quote Request Form
    item(key = "quote_form") {
      val form = uiState.form
      Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
              text = stringResource(R.string.section_form_title),
              style = MaterialTheme.typography.headlineMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = stringResource(R.string.section_form_subtitle),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }

          CategoryPill(
            text = "Serviço selecionado: ${service.title}",
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.primary,
          )

          OutlinedTextField(
            value = form.clientName,
            onValueChange = onNameChange,
            label = { Text(stringResource(R.string.field_name_label)) },
            isError = form.nameError,
            supportingText = if (form.nameError) {
              { Text(stringResource(R.string.field_error_required)) }
            } else null,
            singleLine = true,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("quote_name_input"),
          )

          OutlinedTextField(
            value = form.company,
            onValueChange = onCompanyChange,
            label = { Text(stringResource(R.string.field_company_label)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("quote_company_input"),
          )

          OutlinedTextField(
            value = form.phone,
            onValueChange = onPhoneChange,
            label = { Text(stringResource(R.string.field_phone_label)) },
            isError = form.phoneError,
            supportingText = if (form.phoneError) {
              { Text(stringResource(R.string.field_error_phone)) }
            } else null,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("quote_phone_input"),
          )

          OutlinedTextField(
            value = form.city,
            onValueChange = onCityChange,
            label = { Text(stringResource(R.string.field_city_label)) },
            isError = form.cityError,
            supportingText = if (form.cityError) {
              { Text(stringResource(R.string.field_error_required)) }
            } else null,
            singleLine = true,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("quote_city_input"),
          )

          OutlinedTextField(
            value = form.notes,
            onValueChange = onNotesChange,
            label = { Text(stringResource(R.string.field_notes_label)) },
            isError = form.notesError,
            supportingText = if (form.notesError) {
              { Text(stringResource(R.string.field_error_required)) }
            } else null,
            minLines = 3,
            maxLines = 5,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("quote_notes_input"),
          )

          Button(
            onClick = onSendWhatsAppSubmit,
            modifier = Modifier
              .fillMaxWidth()
              .height(52.dp)
              .testTag("quote_send_whatsapp_button"),
            colors = ButtonDefaults.buttonColors(
              containerColor = extended.emeraldCta,
              contentColor = extended.onEmeraldCta,
            ),
            shape = RoundedCornerShape(12.dp),
          ) {
            Icon(Icons.Rounded.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(stringResource(R.string.cta_send_whatsapp))
          }

          OutlinedButton(
            onClick = onSaveDraftClick,
            modifier = Modifier
              .fillMaxWidth()
              .height(48.dp)
              .testTag("quote_save_draft_button"),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            shape = RoundedCornerShape(12.dp),
          ) {
            Icon(Icons.Outlined.Save, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(stringResource(R.string.cta_save_draft))
          }
        }
      }
    }

    // 4. Saved Requests History (Room persisted)
    item(key = "saved_header") {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = stringResource(R.string.section_saved_title),
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onBackground,
        )
        if (savedRequests.isNotEmpty()) {
          CategoryPill(text = "${savedRequests.size} salva(s)")
        }
      }
    }

    if (savedRequests.isEmpty()) {
      item(key = "saved_empty") {
        Surface(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(14.dp),
          color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        ) {
          Column(
            modifier = Modifier.padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.FolderOpen,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(32.dp),
            )
            Text(
              text = stringResource(R.string.section_saved_empty),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    } else {
      items(savedRequests, key = { it.id }) { req ->
        SavedQuoteCard(
          request = req,
          onResend = { onResendSavedRequest(req) },
          onDelete = { onDeleteSavedRequest(req.id) },
        )
      }
    }

    // 5. FAQ Accordion
    item(key = "faq_section") {
      Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Text(
          text = stringResource(R.string.section_faq_title),
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onBackground,
        )
        Surface(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        ) {
          Column(modifier = Modifier.fillMaxWidth()) {
            VallimCatalog.faqs.forEachIndexed { idx, faq ->
              val expanded = faq.id in uiState.expandedFaqIds
              Column(
                modifier = Modifier
                  .fillMaxWidth()
                  .clickable { onToggleFaq(faq.id) }
                  .padding(horizontal = 16.dp, vertical = 14.dp)
                  .testTag("faq_item_${faq.id}"),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Text(
                    text = faq.question,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f),
                  )
                  Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = stringResource(R.string.cd_toggle_faq),
                    tint = MaterialTheme.colorScheme.primary,
                  )
                }
                AnimatedVisibility(
                  visible = expanded,
                  enter = fadeIn() + expandVertically(),
                  exit = fadeOut() + shrinkVertically(),
                ) {
                  Text(
                    text = faq.answer,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp),
                  )
                }
              }
              if (idx < VallimCatalog.faqs.lastIndex) {
                HorizontalDivider(
                  modifier = Modifier.padding(horizontal = 16.dp),
                  color = MaterialTheme.colorScheme.outlineVariant,
                )
              }
            }
          }
        }
      }
    }

    // 6. Direct Engineer Contact Card
    item(key = "quote_contact") {
      EngineerContactCard(
        onWhatsAppClick = onDirectWhatsApp,
        onCallClick = onCallClick,
        onCopyClick = onCopyPhoneClick,
        onInstagramClick = onInstagramClick,
      )
    }

    item(key = "footer") {
      BrandFooter()
    }
  }
}

@Composable
private fun SavedQuoteCard(
  request: QuoteRequestEntity,
  onResend: () -> Unit,
  onDelete: () -> Unit,
) {
  val extended = VallimThemeTokens.extended
  val isSent = request.status.contains("WhatsApp", ignoreCase = true)
  Surface(
    modifier = Modifier
      .fillMaxWidth()
      .testTag("saved_quote_${request.id}"),
    shape = RoundedCornerShape(14.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
  ) {
    Column(
      modifier = Modifier.padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        CategoryPill(
          text = request.status,
          containerColor = if (isSent) extended.emeraldSoft else MaterialTheme.colorScheme.surfaceVariant,
          contentColor = if (isSent) extended.emeraldCta else MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
          text = formatDatePtBr(request.createdAtMillis),
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
      Text(
        text = request.serviceTitle,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = "${request.areaOrScopeLabel} · ${request.profileLabel} · ${request.estimatedRangeLabel}",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
      if (request.city.isNotBlank() || request.clientName != "Cliente") {
        Text(
          text = listOf(request.clientName, request.company, request.city)
            .filter { it.isNotBlank() && it != "Cliente" }
            .joinToString(" · "),
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurface,
        )
      }
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        IconButton(
          onClick = onDelete,
          modifier = Modifier.testTag("delete_quote_${request.id}"),
        ) {
          Icon(
            imageVector = Icons.Outlined.DeleteOutline,
            contentDescription = stringResource(R.string.cd_delete_draft),
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier.size(20.dp),
          )
        }
        TextButton(
          onClick = onResend,
          modifier = Modifier.testTag("resend_quote_${request.id}"),
        ) {
          Icon(
            imageVector = Icons.Rounded.Chat,
            contentDescription = null,
            tint = extended.emeraldCta,
            modifier = Modifier.size(16.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "Enviar no WhatsApp",
            color = extended.emeraldCta,
          )
        }
      }
    }
  }
}
