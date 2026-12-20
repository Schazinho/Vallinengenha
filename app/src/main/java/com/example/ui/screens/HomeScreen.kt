package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Architecture
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Engineering
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.PortfolioProject
import com.example.data.model.ServiceItem
import com.example.data.model.VallimCatalog
import com.example.ui.components.BrandFooter
import com.example.ui.components.CategoryPill
import com.example.ui.components.EngineerContactCard
import com.example.ui.components.MetricCard
import com.example.ui.components.SectionEyebrow
import com.example.ui.components.TrustLineItem
import com.example.ui.components.blueprintGridBackground
import com.example.ui.theme.LoraFontFamily
import com.example.ui.theme.VallimThemeTokens

@Composable
fun HomeScreen(
  isWideLayout: Boolean,
  onTalkEngineerClick: () -> Unit,
  onEstimatorClick: () -> Unit,
  onViewAllPortfolioClick: () -> Unit,
  onViewAllServicesClick: () -> Unit,
  onProjectClick: (PortfolioProject) -> Unit,
  onServiceClick: (ServiceItem) -> Unit,
  onCallClick: () -> Unit,
  onCopyPhoneClick: () -> Unit,
  onInstagramClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VallimThemeTokens.extended
  val heroBgTop = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
  val heroBgBottom = MaterialTheme.colorScheme.background

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(bottom = 24.dp),
  ) {
    // Architectural Hero Section
    item(key = "hero") {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .background(Brush.verticalGradient(listOf(heroBgTop, heroBgBottom)))
          .blueprintGridBackground(),
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 22.dp),
          verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          Surface(
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
            shape = RoundedCornerShape(999.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)),
          ) {
            Text(
              text = stringResource(R.string.hero_eyebrow),
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.primary,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            )
          }

          val headline = buildAnnotatedString {
            append(stringResource(R.string.hero_title_prefix))
            withStyle(
              SpanStyle(
                color = extended.steelAccent,
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Medium,
              ),
            ) {
              append(stringResource(R.string.hero_title_accent))
            }
            append(stringResource(R.string.hero_title_suffix))
          }

          Text(
            text = headline,
            fontFamily = LoraFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = if (isWideLayout) 38.sp else 30.sp,
            lineHeight = if (isWideLayout) 46.sp else 37.sp,
            letterSpacing = (-0.4).sp,
            color = MaterialTheme.colorScheme.onBackground,
          )

          Text(
            text = stringResource(R.string.hero_description),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )

          // Primary CTAs
          if (isWideLayout) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Button(
                onClick = onTalkEngineerClick,
                modifier = Modifier
                  .height(52.dp)
                  .testTag("hero_whatsapp_button"),
                colors = ButtonDefaults.buttonColors(
                  containerColor = extended.emeraldCta,
                  contentColor = extended.onEmeraldCta,
                ),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 22.dp),
              ) {
                Icon(Icons.Rounded.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.cta_talk_engineer))
              }
              OutlinedButton(
                onClick = onEstimatorClick,
                modifier = Modifier
                  .height(52.dp)
                  .testTag("hero_estimator_button"),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 20.dp),
              ) {
                Icon(Icons.Outlined.Calculate, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.cta_how_much))
              }
            }
          } else {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
              Button(
                onClick = onTalkEngineerClick,
                modifier = Modifier
                  .fillMaxWidth()
                  .height(52.dp)
                  .testTag("hero_whatsapp_button"),
                colors = ButtonDefaults.buttonColors(
                  containerColor = extended.emeraldCta,
                  contentColor = extended.onEmeraldCta,
                ),
                shape = RoundedCornerShape(12.dp),
              ) {
                Icon(Icons.Rounded.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.cta_talk_engineer))
              }
              OutlinedButton(
                onClick = onEstimatorClick,
                modifier = Modifier
                  .fillMaxWidth()
                  .height(50.dp)
                  .testTag("hero_estimator_button"),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                colors = ButtonDefaults.outlinedButtonColors(
                  containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.86f),
                ),
                shape = RoundedCornerShape(12.dp),
              ) {
                Icon(Icons.Outlined.Calculate, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.cta_how_much))
              }
            }
          }

          // Hero Trust Proof Strip
          Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          ) {
            Column(
              modifier = Modifier.padding(14.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              TrustLineItem(Icons.Rounded.LocalShipping, stringResource(R.string.proof_clients))
              TrustLineItem(Icons.Rounded.Engineering, stringResource(R.string.proof_specialist))
              TrustLineItem(Icons.Rounded.Description, stringResource(R.string.proof_proposal))
            }
          }
        }
      }
    }

    // 4 Credential Metrics (from PDF page 2)
    item(key = "metrics") {
      val metrics = VallimCatalog.metrics
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        if (isWideLayout) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            metrics.forEach { MetricCard(it, modifier = Modifier.weight(1f)) }
          }
        } else {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            MetricCard(metrics[0], modifier = Modifier.weight(1f))
            MetricCard(metrics[1], modifier = Modifier.weight(1f))
          }
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            MetricCard(metrics[2], modifier = Modifier.weight(1f))
            MetricCard(metrics[3], modifier = Modifier.weight(1f))
          }
        }
      }
    }

    // Proven Experience Preview with Authentic PDF Photos
    item(key = "experience_header") {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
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

    item(key = "featured_projects") {
      val featured = VallimCatalog.portfolio.take(2)
      if (isWideLayout) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 6.dp),
          horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          featured.forEach { project ->
            FeaturedProjectCard(
              project = project,
              onClick = { onProjectClick(project) },
              modifier = Modifier.weight(1f),
            )
          }
        }
      } else {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 4.dp),
          verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          featured.forEach { project ->
            FeaturedProjectCard(
              project = project,
              onClick = { onProjectClick(project) },
            )
          }
        }
      }
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 12.dp, vertical = 4.dp),
        contentAlignment = Alignment.CenterEnd,
      ) {
        TextButton(
          onClick = onViewAllPortfolioClick,
          modifier = Modifier.testTag("home_view_portfolio_button"),
        ) {
          Text(stringResource(R.string.cta_view_portfolio))
          Spacer(modifier = Modifier.width(6.dp))
          Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
        }
      }
    }

    // Core Services Overview
    item(key = "services_preview") {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          SectionEyebrow(stringResource(R.string.section_services_eyebrow))
          TextButton(
            onClick = onViewAllServicesClick,
            modifier = Modifier.testTag("home_view_services_button"),
          ) {
            Text(stringResource(R.string.cta_view_services))
          }
        }
        Surface(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          color = MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        ) {
          Column(modifier = Modifier.fillMaxWidth()) {
            VallimCatalog.services.forEachIndexed { index, service ->
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .clickable { onServiceClick(service) }
                  .padding(horizontal = 16.dp, vertical = 14.dp)
                  .testTag("home_service_${service.id}"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                Box(
                  modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = if (service.isReport) Icons.Outlined.Description else Icons.Outlined.Architecture,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp),
                  )
                }
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = service.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = service.summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                  )
                }
                Icon(
                  imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
                  modifier = Modifier.size(18.dp),
                )
              }
              if (index < VallimCatalog.services.lastIndex) {
                Box(
                  modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(1.dp)
                    .background(MaterialTheme.colorScheme.outlineVariant),
                )
              }
            }
          }
        }
      }
    }

    // Responsável Técnica & Direct Contact
    item(key = "contact_card") {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        SectionEyebrow(stringResource(R.string.direct_contact_label))
        EngineerContactCard(
          onWhatsAppClick = onTalkEngineerClick,
          onCallClick = onCallClick,
          onCopyClick = onCopyPhoneClick,
          onInstagramClick = onInstagramClick,
        )
      }
    }

    item(key = "footer") {
      BrandFooter(modifier = Modifier.padding(horizontal = 20.dp))
    }
  }
}

@Composable
private fun FeaturedProjectCard(
  project: PortfolioProject,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(16.dp))
      .clickable(onClick = onClick)
      .testTag("featured_project_${project.id}"),
    shape = RoundedCornerShape(16.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
  ) {
    Column {
      if (project.imageRes != null) {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(190.dp),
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
              .height(64.dp)
              .align(Alignment.BottomCenter)
              .background(
                Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.42f))),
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
      }
      Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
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
          maxLines = 3,
          overflow = TextOverflow.Ellipsis,
        )
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Icon(
            imageVector = Icons.Rounded.CheckCircle,
            contentDescription = null,
            tint = VallimThemeTokens.extended.emeraldCta,
            modifier = Modifier.size(16.dp),
          )
          Text(
            text = project.scopeLabel,
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp),
            color = MaterialTheme.colorScheme.primary,
          )
        }
      }
    }
  }
}
