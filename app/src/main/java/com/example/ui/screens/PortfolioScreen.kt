package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.BlueprintType
import com.example.data.model.PortfolioCategory
import com.example.data.model.PortfolioProject
import com.example.data.model.VallimCatalog
import com.example.ui.components.BrandFooter
import com.example.ui.components.CadBlueprintBanner
import com.example.ui.components.CategoryPill
import com.example.ui.components.SectionEyebrow
import com.example.ui.theme.VallimThemeTokens

@Composable
fun PortfolioScreen(
  selectedFilter: PortfolioCategory,
  isWideLayout: Boolean,
  onFilterSelect: (PortfolioCategory) -> Unit,
  onProjectClick: (PortfolioProject) -> Unit,
  modifier: Modifier = Modifier,
) {
  val filtered = remember(selectedFilter) {
    if (selectedFilter == PortfolioCategory.ALL) {
      VallimCatalog.portfolio
    } else {
      VallimCatalog.portfolio.filter { it.category == selectedFilter }
    }
  }

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 18.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    item(key = "header") {
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionEyebrow(stringResource(R.string.section_experience_eyebrow))
        Text(
          text = stringResource(R.string.section_experience_title),
          style = MaterialTheme.typography.headlineLarge,
          color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
          text = stringResource(R.string.section_experience_subtitle),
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
        PortfolioCategory.entries.forEach { category ->
          val selected = category == selectedFilter
          FilterChip(
            selected = selected,
            onClick = { onFilterSelect(category) },
            label = { Text(category.label) },
            modifier = Modifier.testTag("portfolio_filter_${category.name.lowercase()}"),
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
          pair.forEach { project ->
            PortfolioCaseCard(
              project = project,
              onClick = { onProjectClick(project) },
              modifier = Modifier.weight(1f),
            )
          }
          if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
        }
      }
    } else {
      items(filtered, key = { it.id }) { project ->
        PortfolioCaseCard(
          project = project,
          onClick = { onProjectClick(project) },
        )
      }
    }

    item(key = "footer") {
      BrandFooter()
    }
  }
}

@Composable
private fun PortfolioCaseCard(
  project: PortfolioProject,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(16.dp))
      .clickable(onClick = onClick)
      .testTag("portfolio_card_${project.id}"),
    shape = RoundedCornerShape(16.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
  ) {
    Column {
      if (project.imageRes != null) {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        ) {
          Image(
            painter = painterResource(id = project.imageRes),
            contentDescription = project.imageContentDesc,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
          )
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .height(68.dp)
              .align(Alignment.BottomCenter)
              .background(
                Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.45f))),
              ),
          )
          CategoryPill(
            text = project.badge,
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
            contentColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier
              .align(Alignment.BottomStart)
              .padding(12.dp),
          )
        }
      } else {
        CadBlueprintBanner(
          type = project.blueprintType ?: BlueprintType.STRUCTURAL_FRAME,
          height = 160.dp,
          caption = project.badge,
          modifier = Modifier.padding(start = 12.dp, end = 12.dp, top = 12.dp),
        )
      }

      Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Text(
          text = project.title,
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = project.subtitle,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.LocationOn,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(15.dp),
            )
            Text(
              text = project.locationLabel,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Text(
              text = "Ver detalhes",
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
      }
    }
  }
}

@Composable
fun ProjectDetailContent(
  project: PortfolioProject,
  onRequestSimilar: () -> Unit,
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
    if (project.imageRes != null) {
      Image(
        painter = painterResource(id = project.imageRes),
        contentDescription = project.imageContentDesc,
        modifier = Modifier
          .fillMaxWidth()
          .height(190.dp)
          .clip(RoundedCornerShape(14.dp)),
        contentScale = ContentScale.Crop,
      )
    } else {
      CadBlueprintBanner(
        type = project.blueprintType ?: BlueprintType.STRUCTURAL_FRAME,
        height = 154.dp,
        caption = project.badge,
      )
    }

    Row(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      CategoryPill(text = project.badge)
      Text(
        text = project.locationLabel,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }

    Text(
      text = project.title,
      style = MaterialTheme.typography.headlineMedium,
      color = MaterialTheme.colorScheme.onSurface,
    )

    Surface(
      shape = RoundedCornerShape(12.dp),
      color = MaterialTheme.colorScheme.surfaceVariant,
    ) {
      Column(
        modifier = Modifier.padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Text("DESAFIO TÉCNICO", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
        Text(project.challenge, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
      }
    }

    Surface(
      shape = RoundedCornerShape(12.dp),
      color = extended.emeraldSoft,
      border = BorderStroke(1.dp, extended.emeraldBorder),
    ) {
      Column(
        modifier = Modifier.padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Text("SOLUÇÃO VALLIM", style = MaterialTheme.typography.labelSmall, color = extended.emeraldCta)
        Text(project.solution, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
      }
    }

    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
      Text("Destaques da atuação", style = MaterialTheme.typography.titleMedium)
      project.highlights.forEach { hl ->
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
          Text(hl, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
      }
    }

    Button(
      onClick = onRequestSimilar,
      modifier = Modifier
        .fillMaxWidth()
        .height(50.dp)
        .testTag("project_request_similar_button"),
      shape = RoundedCornerShape(12.dp),
    ) {
      Text(stringResource(R.string.cta_request_similar))
    }
    OutlinedButton(
      onClick = onAskWhatsApp,
      modifier = Modifier
        .fillMaxWidth()
        .height(48.dp)
        .testTag("project_whatsapp_button"),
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
