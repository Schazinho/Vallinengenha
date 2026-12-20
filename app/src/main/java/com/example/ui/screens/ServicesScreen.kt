package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.ServiceCategory
import com.example.data.model.ServiceItem
import com.example.data.model.VallimCatalog
import com.example.ui.components.BrandFooter
import com.example.ui.components.CadBlueprintBanner
import com.example.ui.components.CategoryPill
import com.example.ui.components.SectionEyebrow
import com.example.ui.theme.LoraFontFamily
import com.example.ui.theme.VallimThemeTokens

@Composable
fun ServicesScreen(
  selectedFilter: ServiceCategory,
  isWideLayout: Boolean,
  onFilterSelect: (ServiceCategory) -> Unit,
  onServiceClick: (ServiceItem) -> Unit,
  modifier: Modifier = Modifier,
) {
  val filtered = remember(selectedFilter) {
    if (selectedFilter == ServiceCategory.ALL) {
      VallimCatalog.services
    } else {
      VallimCatalog.services.filter { it.category == selectedFilter }
    }
  }

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 18.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    item(key = "header") {
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionEyebrow(stringResource(R.string.section_services_eyebrow))
        Text(
          text = stringResource(R.string.section_services_title),
          style = MaterialTheme.typography.headlineLarge,
          color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
          text = stringResource(R.string.section_services_subtitle),
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }

    item(key = "filters") {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        ServiceCategory.entries.forEach { category ->
          val selected = category == selectedFilter
          FilterChip(
            selected = selected,
            onClick = { onFilterSelect(category) },
            label = { Text(category.label) },
            modifier = Modifier.testTag("service_filter_${category.name.lowercase()}"),
            colors = FilterChipDefaults.filterChipColors(
              selectedContainerColor = MaterialTheme.colorScheme.primary,
              selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
            ),
          )
        }
      }
    }

    if (isWideLayout) {
      val chunked = filtered.chunked(2)
      items(chunked, key = { row -> row.joinToString("-") { it.id } }) { pair ->
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          pair.forEach { service ->
            ServiceCatalogCard(
              service = service,
              onClick = { onServiceClick(service) },
              modifier = Modifier.weight(1f),
            )
          }
          if (pair.size == 1) {
            Spacer(modifier = Modifier.weight(1f))
          }
        }
      }
    } else {
      items(filtered, key = { it.id }) { service ->
        ServiceCatalogCard(
          service = service,
          onClick = { onServiceClick(service) },
        )
      }
    }

    // 4-step workflow timeline
    item(key = "process") {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        SectionEyebrow(stringResource(R.string.section_process_eyebrow))
        Text(
          text = stringResource(R.string.section_process_title),
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onBackground,
        )
        Surface(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            VallimCatalog.processSteps.forEachIndexed { idx, step ->
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.Top,
              ) {
                Box(
                  modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                  contentAlignment = Alignment.Center,
                ) {
                  Text(
                    text = step.number,
                    fontFamily = LoraFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.primary,
                  )
                }
                Column(
                  modifier = Modifier.weight(1f),
                  verticalArrangement = Arrangement.spacedBy(3.dp),
                ) {
                  Text(
                    text = step.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = step.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
              if (idx < VallimCatalog.processSteps.lastIndex) {
                Box(
                  modifier = Modifier
                    .padding(start = 18.dp)
                    .width(2.dp)
                    .height(10.dp)
                    .background(MaterialTheme.colorScheme.outline),
                )
              }
            }
          }
        }
      }
    }

    item(key = "footer") {
      BrandFooter()
    }
  }
}

@Composable
private fun ServiceCatalogCard(
  service: ServiceItem,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VallimThemeTokens.extended
  Surface(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(16.dp))
      .clickable(onClick = onClick)
      .testTag("service_card_${service.id}"),
    shape = RoundedCornerShape(16.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
  ) {
    Column(
      modifier = Modifier.padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      CadBlueprintBanner(
        type = service.blueprintType,
        height = 128.dp,
        caption = service.badge,
      )
      Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
          text = service.title,
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = service.summary,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          Icon(
            imageVector = Icons.Outlined.Schedule,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(15.dp),
          )
          Text(
            text = service.estimatedTimeline,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(5.dp),
          modifier = Modifier.weight(1f),
        ) {
          Icon(
            imageVector = Icons.Outlined.Public,
            contentDescription = null,
            tint = extended.emeraldCta,
            modifier = Modifier.size(15.dp),
          )
          Text(
            text = service.coverage,
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp),
            color = extended.emeraldCta,
          )
        }
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          Text(
            text = "Ver escopo",
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp),
            color = MaterialTheme.colorScheme.primary,
          )
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(16.dp),
          )
        }
      }
      Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        service.standards.take(3).forEach { std ->
          CategoryPill(
            text = std,
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    }
  }
}

@Composable
fun ServiceDetailContent(
  service: ServiceItem,
  onRequestQuote: () -> Unit,
  onAskWhatsApp: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VallimThemeTokens.extended
  Column(
    modifier = modifier
      .fillMaxWidth()
      .padding(horizontal = 20.dp)
      .padding(bottom = 28.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    CadBlueprintBanner(
      type = service.blueprintType,
      height = 148.dp,
      caption = service.badge,
    )
    Text(
      text = service.title,
      style = MaterialTheme.typography.headlineMedium,
      color = MaterialTheme.colorScheme.onSurface,
    )
    Text(
      text = service.description,
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Surface(
        modifier = Modifier.weight(1f),
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
      ) {
        Column(modifier = Modifier.padding(12.dp)) {
          Text("PRAZO ESTIMADO", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
          Spacer(modifier = Modifier.height(2.dp))
          Text(service.estimatedTimeline, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
        }
      }
      Surface(
        modifier = Modifier.weight(1f),
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
      ) {
        Column(modifier = Modifier.padding(12.dp)) {
          Text("ABRANGÊNCIA", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
          Spacer(modifier = Modifier.height(2.dp))
          Text(service.coverage, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
        }
      }
    }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
      Text(
        text = "O que está incluso",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      service.deliverables.forEach { item ->
        Row(
          verticalAlignment = Alignment.Top,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Icon(
            imageVector = Icons.Rounded.CheckCircle,
            contentDescription = null,
            tint = extended.emeraldCta,
            modifier = Modifier
              .padding(top = 2.dp)
              .size(16.dp),
          )
          Text(
            text = item,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    }
    Row(
      modifier = Modifier.horizontalScroll(rememberScrollState()),
      horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      service.standards.forEach { std ->
        CategoryPill(text = std)
      }
    }
    Spacer(modifier = Modifier.height(2.dp))
    androidx.compose.material3.Button(
      onClick = onRequestQuote,
      modifier = Modifier
        .fillMaxWidth()
        .height(50.dp)
        .testTag("sheet_request_quote_button"),
      shape = RoundedCornerShape(12.dp),
    ) {
      Text(stringResource(R.string.cta_request_this_service))
    }
    androidx.compose.material3.OutlinedButton(
      onClick = onAskWhatsApp,
      modifier = Modifier
        .fillMaxWidth()
        .height(48.dp)
        .testTag("sheet_whatsapp_button"),
      border = BorderStroke(1.dp, extended.emeraldCta),
      shape = RoundedCornerShape(12.dp),
    ) {
      Text(
        text = stringResource(R.string.cta_ask_whatsapp),
        color = extended.emeraldCta,
      )
    }
  }
}
