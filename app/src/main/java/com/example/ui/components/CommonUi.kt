package com.example.ui.components

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.MetricItem
import com.example.data.model.VallimCatalog
import com.example.ui.theme.LoraFontFamily
import com.example.ui.theme.VallimThemeTokens
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatBrl(amount: Int): String {
  val format = NumberFormat.getCurrencyInstance(Locale("pt", "BR")).apply {
    maximumFractionDigits = 0
  }
  return format.format(amount)
}

fun formatDatePtBr(millis: Long): String {
  val sdf = SimpleDateFormat("dd/MM/yyyy 'às' HH:mm", Locale("pt", "BR"))
  return sdf.format(Date(millis))
}

fun openWhatsApp(context: Context, message: String, onError: () -> Unit) {
  val encoded = Uri.encode(message)
  val url = "https://wa.me/${VallimCatalog.WHATSAPP_NUMBER}?text=$encoded"
  try {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    context.startActivity(intent)
  } catch (_: ActivityNotFoundException) {
    onError()
  }
}

fun openDialer(context: Context, onError: () -> Unit) {
  try {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse(VallimCatalog.PHONE_DIAL))
    context.startActivity(intent)
  } catch (_: ActivityNotFoundException) {
    onError()
  }
}

fun openInstagram(context: Context, onError: () -> Unit) {
  try {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(VallimCatalog.INSTAGRAM_URL))
    context.startActivity(intent)
  } catch (_: ActivityNotFoundException) {
    onError()
  }
}

fun copyPhoneToClipboard(context: Context, onCopied: () -> Unit) {
  val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
  clipboard?.setPrimaryClip(ClipData.newPlainText("Telefone Vallim Engenharia", VallimCatalog.PHONE_DISPLAY))
  onCopied()
}

@Composable
fun SectionEyebrow(
  text: String,
  modifier: Modifier = Modifier,
  color: Color = MaterialTheme.colorScheme.primary,
) {
  Row(
    modifier = modifier,
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    Box(
      modifier = Modifier
        .width(18.dp)
        .height(2.dp)
        .background(color, RoundedCornerShape(1.dp)),
    )
    Text(
      text = text.uppercase(),
      style = MaterialTheme.typography.labelMedium,
      color = color,
    )
  }
}

@Composable
fun CategoryPill(
  text: String,
  modifier: Modifier = Modifier,
  containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
  contentColor: Color = MaterialTheme.colorScheme.primary,
) {
  Surface(
    modifier = modifier,
    color = containerColor,
    contentColor = contentColor,
    shape = RoundedCornerShape(6.dp),
    border = BorderStroke(1.dp, contentColor.copy(alpha = 0.16f)),
  ) {
    Text(
      text = text.uppercase(),
      style = MaterialTheme.typography.labelSmall,
      modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )
  }
}

@Composable
fun MetricCard(
  item: MetricItem,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(14.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Text(
        text = item.value,
        fontFamily = LoraFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 23.sp,
        lineHeight = 27.sp,
        color = MaterialTheme.colorScheme.primary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
      Text(
        text = item.description,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 2,
      )
    }
  }
}

@Composable
fun TrustLineItem(
  icon: ImageVector,
  text: String,
  modifier: Modifier = Modifier,
) {
  Row(
    modifier = modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    Box(
      modifier = Modifier
        .size(28.dp)
        .clip(CircleShape)
        .background(VallimThemeTokens.extended.emeraldSoft),
      contentAlignment = Alignment.Center,
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = VallimThemeTokens.extended.emeraldCta,
        modifier = Modifier.size(16.dp),
      )
    }
    Text(
      text = text,
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onBackground,
    )
  }
}

@Composable
fun EngineerContactCard(
  onWhatsAppClick: () -> Unit,
  onCallClick: () -> Unit,
  onCopyClick: () -> Unit,
  onInstagramClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = VallimThemeTokens.extended
  Surface(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(18.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
  ) {
    Column(
      modifier = Modifier.padding(18.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Box(
          modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primary),
          contentAlignment = Alignment.Center,
        ) {
          Text(
            text = "CV",
            fontFamily = LoraFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.onPrimary,
          )
        }
        Column(modifier = Modifier.weight(1f)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
          ) {
            Text(
              text = stringResource(R.string.engineer_name),
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Icon(
              imageVector = Icons.Rounded.Verified,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(16.dp),
            )
          }
          Text(
            text = stringResource(R.string.engineer_role),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      HorizontalDivider(color = extended.subtleDivider)

      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.LocationOn,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(16.dp),
            )
            Text(
              text = stringResource(R.string.region_campinas),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.Public,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(16.dp),
            )
            Text(
              text = stringResource(R.string.coverage_brazil),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
        IconButton(
          onClick = onCopyClick,
          modifier = Modifier.testTag("copy_phone_button"),
        ) {
          Icon(
            imageVector = Icons.Outlined.ContentCopy,
            contentDescription = stringResource(R.string.cta_copy_phone),
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(20.dp),
          )
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Button(
          onClick = onWhatsAppClick,
          modifier = Modifier
            .weight(1f)
            .testTag("contact_whatsapp_button"),
          colors = ButtonDefaults.buttonColors(
            containerColor = extended.emeraldCta,
            contentColor = extended.onEmeraldCta,
          ),
          shape = RoundedCornerShape(10.dp),
        ) {
          Icon(
            imageVector = Icons.Rounded.Chat,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(text = "WhatsApp", maxLines = 1)
        }
        OutlinedButton(
          onClick = onCallClick,
          modifier = Modifier
            .weight(1f)
            .testTag("contact_call_button"),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
          shape = RoundedCornerShape(10.dp),
        ) {
          Icon(
            imageVector = Icons.Outlined.Call,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(text = stringResource(R.string.phone_display), maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
      }

      OutlinedButton(
        onClick = onInstagramClick,
        modifier = Modifier
          .fillMaxWidth()
          .testTag("contact_instagram_button"),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        shape = RoundedCornerShape(10.dp),
      ) {
        Text(
          text = "Instagram · ${VallimCatalog.INSTAGRAM_HANDLE}",
          color = MaterialTheme.colorScheme.onSurface,
        )
      }
    }
  }
}

@Composable
fun BrandFooter(modifier: Modifier = Modifier) {
  Column(
    modifier = modifier
      .fillMaxWidth()
      .padding(top = 8.dp, bottom = 24.dp),
    verticalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    HorizontalDivider(color = MaterialTheme.colorScheme.outline)
    Spacer(modifier = Modifier.height(4.dp))
    VallimBrandLockup(markSize = 26.dp)
    Text(
      text = stringResource(R.string.office_summary),
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Text(
      text = "${stringResource(R.string.copyright_notice)}\n${stringResource(R.string.engineer_footer_credit)}",
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
    )
  }
}
