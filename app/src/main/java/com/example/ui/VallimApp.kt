package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Architecture
import androidx.compose.material.icons.outlined.Apartment
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.rounded.Apartment
import androidx.compose.material.icons.rounded.Architecture
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.model.AppTab
import com.example.data.model.VallimCatalog
import com.example.ui.components.EngineerContactCard
import com.example.ui.components.VallimBrandLockup
import com.example.ui.components.copyPhoneToClipboard
import com.example.ui.components.openDialer
import com.example.ui.components.openInstagram
import com.example.ui.components.openWhatsApp
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PortfolioScreen
import com.example.ui.screens.ProjectDetailContent
import com.example.ui.screens.QuoteScreen
import com.example.ui.screens.ServiceDetailContent
import com.example.ui.screens.ServicesScreen
import com.example.ui.theme.VallimThemeTokens
import kotlinx.coroutines.launch

private data class NavDestination(
  val tab: AppTab,
  val labelRes: Int,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
)

private val Destinations = listOf(
  NavDestination(AppTab.HOME, R.string.nav_home, Icons.Rounded.Home, Icons.Outlined.Home, "nav_home"),
  NavDestination(AppTab.SERVICES, R.string.nav_services, Icons.Rounded.Architecture, Icons.Outlined.Architecture, "nav_services"),
  NavDestination(AppTab.PORTFOLIO, R.string.nav_portfolio, Icons.Rounded.Apartment, Icons.Outlined.Apartment, "nav_portfolio"),
  NavDestination(AppTab.QUOTE, R.string.nav_quote, Icons.Rounded.Calculate, Icons.Outlined.Calculate, "nav_quote"),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VallimApp(viewModel: VallimViewModel) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val savedRequests by viewModel.savedRequests.collectAsStateWithLifecycle()
  val context = LocalContext.current
  val snackbarHostState = remember { SnackbarHostState() }
  val coroutineScope = rememberCoroutineScope()
  val extended = VallimThemeTokens.extended

  val externalErrorMsg = stringResource(R.string.feedback_external_error)
  val phoneCopiedMsg = stringResource(R.string.feedback_phone_copied)
  val draftSavedMsg = stringResource(R.string.feedback_draft_saved)
  val draftDeletedMsg = stringResource(R.string.feedback_draft_deleted)

  fun showMessage(message: String) {
    coroutineScope.launch { snackbarHostState.showSnackbar(message) }
  }

  fun launchWhatsApp(message: String) {
    openWhatsApp(context, message) { showMessage(externalErrorMsg) }
  }

  // Handle back press cleanly across modal sheets and secondary tabs
  BackHandler(
    enabled = uiState.selectedService != null ||
      uiState.selectedProject != null ||
      uiState.showContactSheet ||
      uiState.currentTab != AppTab.HOME,
  ) {
    when {
      uiState.selectedService != null -> viewModel.closeServiceDetail()
      uiState.selectedProject != null -> viewModel.closeProjectDetail()
      uiState.showContactSheet -> viewModel.closeContactSheet()
      uiState.currentTab != AppTab.HOME -> viewModel.selectTab(AppTab.HOME)
    }
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val isWideLayout = maxWidth >= 600.dp

    Scaffold(
      modifier = Modifier.fillMaxSize(),
      containerColor = MaterialTheme.colorScheme.background,
      contentWindowInsets = WindowInsets(0, 0, 0, 0),
      snackbarHost = { SnackbarHost(snackbarHostState) },
      topBar = {
        Surface(
          color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
          tonalElevation = 1.dp,
        ) {
          Column(modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              VallimBrandLockup(markSize = 30.dp)
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                IconButton(
                  onClick = { viewModel.openContactSheet() },
                  modifier = Modifier.testTag("top_contact_button"),
                ) {
                  Icon(
                    imageVector = Icons.Outlined.Call,
                    contentDescription = stringResource(R.string.direct_contact_label),
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(22.dp),
                  )
                }
                Surface(
                  onClick = { viewModel.openQuoteForm() },
                  shape = RoundedCornerShape(10.dp),
                  color = MaterialTheme.colorScheme.primary,
                  modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("top_quote_button"),
                ) {
                  Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(horizontal = 14.dp),
                  ) {
                    Text(
                      text = stringResource(R.string.cta_request_quote),
                      style = MaterialTheme.typography.labelLarge,
                      color = MaterialTheme.colorScheme.onPrimary,
                    )
                  }
                }
              }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outline)
          }
        }
      },
      bottomBar = {
        if (!isWideLayout) {
          Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp,
          ) {
            Column {
              HorizontalDivider(color = MaterialTheme.colorScheme.outline)
              NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                windowInsets = WindowInsets.navigationBars,
                tonalElevation = 0.dp,
              ) {
                Destinations.forEach { dest ->
                  val selected = uiState.currentTab == dest.tab
                  NavigationBarItem(
                    selected = selected,
                    onClick = { viewModel.selectTab(dest.tab) },
                    icon = {
                      Icon(
                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                        contentDescription = stringResource(dest.labelRes),
                      )
                    },
                    label = { Text(stringResource(dest.labelRes), maxLines = 1) },
                    modifier = Modifier.testTag(dest.testTag),
                  )
                }
              }
            }
          }
        }
      },
      floatingActionButton = {
        if (uiState.currentTab != AppTab.QUOTE) {
          FloatingActionButton(
            onClick = {
              launchWhatsApp("Olá, Eng. Camila! Vim pelo aplicativo da Vallim Engenharia e gostaria de falar sobre uma obra.")
            },
            containerColor = extended.emeraldCta,
            contentColor = extended.onEmeraldCta,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
              .then(if (isWideLayout) Modifier.windowInsetsPadding(WindowInsets.navigationBars) else Modifier)
              .testTag("fab_whatsapp"),
          ) {
            Icon(
              imageVector = Icons.Rounded.Chat,
              contentDescription = stringResource(R.string.cd_open_whatsapp),
            )
          }
        }
      },
    ) { innerPadding ->
      Row(
        modifier = Modifier
          .fillMaxSize()
          .padding(innerPadding),
      ) {
        if (isWideLayout) {
          Surface(
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxHeight(),
          ) {
            NavigationRail(
              containerColor = MaterialTheme.colorScheme.surface,
              windowInsets = WindowInsets.navigationBars,
              modifier = Modifier.padding(top = 12.dp),
            ) {
              Destinations.forEach { dest ->
                val selected = uiState.currentTab == dest.tab
                NavigationRailItem(
                  selected = selected,
                  onClick = { viewModel.selectTab(dest.tab) },
                  icon = {
                    Icon(
                      imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                      contentDescription = stringResource(dest.labelRes),
                    )
                  },
                  label = { Text(stringResource(dest.labelRes)) },
                  modifier = Modifier.testTag(dest.testTag),
                )
              }
            }
          }
        }

        Box(
          modifier = Modifier.fillMaxSize(),
          contentAlignment = Alignment.TopCenter,
        ) {
          AnimatedContent(
            targetState = uiState.currentTab,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "vallim_tab_transition",
            modifier = Modifier
              .fillMaxSize()
              .widthIn(max = 920.dp),
          ) { tab ->
            when (tab) {
              AppTab.HOME -> HomeScreen(
                isWideLayout = isWideLayout,
                onTalkEngineerClick = {
                  launchWhatsApp("Olá, Eng. Camila! Vim pelo app da Vallim Engenharia e gostaria de solicitar um orçamento.")
                },
                onEstimatorClick = { viewModel.openEstimator() },
                onViewAllPortfolioClick = { viewModel.selectTab(AppTab.PORTFOLIO) },
                onViewAllServicesClick = { viewModel.selectTab(AppTab.SERVICES) },
                onProjectClick = { viewModel.openProjectDetail(it) },
                onServiceClick = { viewModel.openServiceDetail(it) },
                onCallClick = { openDialer(context) { showMessage(externalErrorMsg) } },
                onCopyPhoneClick = { copyPhoneToClipboard(context) { showMessage(phoneCopiedMsg) } },
                onInstagramClick = { openInstagram(context) { showMessage(externalErrorMsg) } },
              )

              AppTab.SERVICES -> ServicesScreen(
                selectedFilter = uiState.serviceFilter,
                isWideLayout = isWideLayout,
                onFilterSelect = { viewModel.setServiceFilter(it) },
                onServiceClick = { viewModel.openServiceDetail(it) },
              )

              AppTab.PORTFOLIO -> PortfolioScreen(
                selectedFilter = uiState.portfolioFilter,
                isWideLayout = isWideLayout,
                onFilterSelect = { viewModel.setPortfolioFilter(it) },
                onProjectClick = { viewModel.openProjectDetail(it) },
              )

              AppTab.QUOTE -> QuoteScreen(
                uiState = uiState,
                savedRequests = savedRequests,
                onSelectService = { viewModel.selectEstimatorService(it) },
                onAreaChange = { viewModel.setAreaSqm(it) },
                onSystemSelect = { viewModel.setConstructionSystem(it) },
                onProfileSelect = { viewModel.setBuildingProfile(it) },
                onReportScopeSelect = { viewModel.setReportScope(it) },
                onNameChange = { viewModel.updateClientName(it) },
                onCompanyChange = { viewModel.updateCompany(it) },
                onPhoneChange = { viewModel.updatePhone(it) },
                onCityChange = { viewModel.updateCity(it) },
                onNotesChange = { viewModel.updateNotes(it) },
                onSendWhatsAppSubmit = {
                  if (viewModel.validateForm()) {
                    val saved = viewModel.saveQuoteRequest(
                      status = "Enviado via WhatsApp",
                      clearForm = true,
                    )
                    launchWhatsApp(viewModel.buildWhatsAppMessage(saved))
                  }
                },
                onSaveDraftClick = {
                  viewModel.saveQuoteRequest(status = "Rascunho", clearForm = false)
                  showMessage(draftSavedMsg)
                },
                onResendSavedRequest = { req ->
                  launchWhatsApp(viewModel.buildWhatsAppMessage(req))
                },
                onDeleteSavedRequest = { id ->
                  viewModel.deleteQuoteRequest(id)
                  showMessage(draftDeletedMsg)
                },
                onToggleFaq = { viewModel.toggleFaq(it) },
                onDirectWhatsApp = {
                  launchWhatsApp("Olá, Eng. Camila! Gostaria de tirar uma dúvida sobre um projeto ou laudo.")
                },
                onCallClick = { openDialer(context) { showMessage(externalErrorMsg) } },
                onCopyPhoneClick = { copyPhoneToClipboard(context) { showMessage(phoneCopiedMsg) } },
                onInstagramClick = { openInstagram(context) { showMessage(externalErrorMsg) } },
              )
            }
          }
        }
      }
    }

    // Service Detail Bottom Sheet
    val serviceDetail = uiState.selectedService
    if (serviceDetail != null) {
      val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
      ModalBottomSheet(
        onDismissRequest = { viewModel.closeServiceDetail() },
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
      ) {
        Box(modifier = Modifier.verticalScroll(rememberScrollState())) {
          ServiceDetailContent(
            service = serviceDetail,
            onRequestQuote = { viewModel.openQuoteForm(serviceDetail.id) },
            onAskWhatsApp = {
              viewModel.closeServiceDetail()
              launchWhatsApp("Olá, Eng. Camila! Gostaria de tirar uma dúvida sobre ${serviceDetail.title}.")
            },
          )
        }
      }
    }

    // Portfolio Case Detail Bottom Sheet
    val projectDetail = uiState.selectedProject
    if (projectDetail != null) {
      val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
      ModalBottomSheet(
        onDismissRequest = { viewModel.closeProjectDetail() },
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
      ) {
        Box(modifier = Modifier.verticalScroll(rememberScrollState())) {
          ProjectDetailContent(
            project = projectDetail,
            onRequestSimilar = { viewModel.openQuoteForm(projectDetail.relatedServiceId) },
            onAskWhatsApp = {
              viewModel.closeProjectDetail()
              launchWhatsApp("Olá, Eng. Camila! Vi o caso '${projectDetail.title}' no app da Vallim Engenharia e tenho uma obra semelhante.")
            },
          )
        }
      }
    }

    // Direct Contact Bottom Sheet
    if (uiState.showContactSheet) {
      val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
      ModalBottomSheet(
        onDismissRequest = { viewModel.closeContactSheet() },
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(bottom = 28.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Text(
            text = stringResource(R.string.direct_contact_label),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Text(
            text = "Fale diretamente com ${VallimCatalog.ENGINEER_NAME}, engenheira civil responsável técnica.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          EngineerContactCard(
            onWhatsAppClick = {
              viewModel.closeContactSheet()
              launchWhatsApp("Olá, Eng. Camila! Gostaria de conversar sobre um projeto ou laudo.")
            },
            onCallClick = { openDialer(context) { showMessage(externalErrorMsg) } },
            onCopyClick = { copyPhoneToClipboard(context) { showMessage(phoneCopiedMsg) } },
            onInstagramClick = { openInstagram(context) { showMessage(externalErrorMsg) } },
          )
          Spacer(modifier = Modifier.width(1.dp))
        }
      }
    }
  }
}
