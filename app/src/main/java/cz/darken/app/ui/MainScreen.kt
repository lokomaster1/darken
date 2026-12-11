package cz.darken.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp
import cz.darken.app.R
import cz.darken.app.data.PreferencesRepository
import cz.darken.app.model.TintPreset
import cz.darken.app.ui.components.DarkenCard

@Composable
fun MainScreen(
    dimLevel: Int,
    defaultDimLevel: Int,
    hasSavedDefault: Boolean,
    overlayActive: Boolean,
    canDrawOverlays: Boolean,
    batteryUnrestricted: Boolean,
    onDimLevelChange: (Int) -> Unit,
    onToggleOverlay: (Boolean) -> Unit,
    onSaveDefault: () -> Unit,
    onOpenPermissions: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenTimer: () -> Unit,
    onExitApp: () -> Unit,
    colorFilterExpanded: Boolean,
    onColorFilterExpandedChange: (Boolean) -> Unit,
    tintPreset: String,
    resolvedTintArgb: Int,
    savedTintPresets: Map<String, TintPreset>,
    onTintPresetSelected: (String) -> Unit,
    onCustomTintClick: () -> Unit,
    snackbarMessage: String?,
    onSnackbarShown: () -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackbarMessage) {
        if (snackbarMessage != null) {
            snackbarHostState.showSnackbar(snackbarMessage)
            onSnackbarShown()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        DarkenPalette.NavyDeep,
                        DarkenPalette.NavyMid,
                        DarkenPalette.NavyDeep,
                    ),
                ),
            ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.statusBars)
                .windowInsetsPadding(WindowInsets.navigationBars),
        ) {
            BoxWithConstraints(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
            ) {
                AdaptiveHeaderColumn(
                    viewportHeight = (maxHeight - 24.dp).coerceAtLeast(0.dp),
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp)
                        .padding(top = 16.dp, bottom = 8.dp),
                    header = { height ->
                        HeaderCard(
                            height = height,
                            overlayActive = overlayActive,
                            canDrawOverlays = canDrawOverlays,
                            enabled = canDrawOverlays,
                            onToggle = onToggleOverlay,
                        )
                    },
                ) {
                    if (!canDrawOverlays) {
                        DarkenCard {
                            Text(
                                text = stringResource(R.string.permission_overlay_missing),
                                style = MaterialTheme.typography.bodySmall,
                                color = DarkenPalette.Gold,
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            TextButton(onClick = onOpenPermissions) {
                                Text(
                                    text = stringResource(R.string.permission_overlay_button),
                                    color = DarkenPalette.Gold,
                                )
                            }
                        }
                    }

                    ToggleCard(
                        overlayActive = overlayActive,
                        enabled = canDrawOverlays,
                        onToggle = onToggleOverlay,
                    )

                    ControlCard(
                        dimLevel = dimLevel,
                        defaultDimLevel = defaultDimLevel,
                        hasSavedDefault = hasSavedDefault,
                        enabled = canDrawOverlays,
                        onDimLevelChange = onDimLevelChange,
                        onSaveDefault = onSaveDefault,
                    )

                    ColorFilterCard(
                        expanded = colorFilterExpanded,
                        onExpandedChange = onColorFilterExpandedChange,
                        tintPreset = tintPreset,
                        resolvedTintArgb = resolvedTintArgb,
                        savedTintPresets = savedTintPresets,
                        enabled = canDrawOverlays,
                        onPresetSelected = onTintPresetSelected,
                        onCustomClick = onCustomTintClick,
                    )
                }
            }

            Column(
                modifier = Modifier.padding(horizontal = 20.dp),
            ) {
                ExitSection(onExitApp = onExitApp)
                BottomBar(
                    onOpenPermissions = onOpenPermissions,
                    onOpenSettings = onOpenSettings,
                    onOpenTimer = onOpenTimer,
                )
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(bottom = 72.dp),
        )
    }
}

@Composable
private fun BottomBar(
    onOpenPermissions: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenTimer: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(R.string.manage_permissions),
            style = MaterialTheme.typography.bodySmall,
            color = DarkenPalette.TextMuted,
            modifier = Modifier
                .weight(1f)
                .clickable(onClick = onOpenPermissions)
                .padding(horizontal = 8.dp, vertical = 12.dp),
        )
        Row(
            modifier = Modifier
                .offset(x = (-6).dp, y = (-6).dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onOpenTimer) {
                Icon(
                    painter = painterResource(R.drawable.ic_timer),
                    contentDescription = stringResource(R.string.timer_title),
                    tint = DarkenPalette.Gold,
                    modifier = Modifier.size(26.dp),
                )
            }
            IconButton(
                onClick = onOpenSettings,
                modifier = Modifier.padding(end = 4.dp),
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_settings),
                    contentDescription = stringResource(R.string.settings_title),
                    tint = DarkenPalette.Gold,
                    modifier = Modifier.size(26.dp),
                )
            }
        }
    }
}

@Composable
private fun ExitSection(onExitApp: () -> Unit) {
    OutlinedButton(
        onClick = onExitApp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 4.dp),
        shape = RoundedCornerShape(16.dp),
    ) {
        Text(
            text = stringResource(R.string.exit_app),
            color = DarkenPalette.TextMuted,
        )
    }
}

private val HeaderIconSize = 48.dp
private val HeaderIconTitleGap = 12.dp

/** Matches stacked layout before icon-beside-title: icon + 12 + title + 8 + status. */
private val HeaderCardContentHeight = 124.dp
private val HeaderCardMaxHeight = HeaderCardContentHeight + 40.dp
private val HeaderCardMinHeight = 96.dp

/** Measures the controls first so only the header gives up space before scrolling. */
@Composable
private fun AdaptiveHeaderColumn(
    viewportHeight: Dp,
    modifier: Modifier = Modifier,
    header: @Composable (Dp) -> Unit,
    content: @Composable () -> Unit,
) {
    SubcomposeLayout(modifier = modifier) { constraints ->
        val childConstraints = Constraints(
            minWidth = constraints.maxWidth,
            maxWidth = constraints.maxWidth,
        )
        val body = subcompose("controls") {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) { content() }
        }.single().measure(childConstraints)
        val gap = 16.dp.roundToPx()
        val headerHeight = (viewportHeight.roundToPx() - body.height - gap)
            .coerceIn(HeaderCardMinHeight.roundToPx(), HeaderCardMaxHeight.roundToPx())
        val headerPlaceable = subcompose("header") {
            header(headerHeight.toDp())
        }.single().measure(childConstraints)

        layout(constraints.maxWidth, headerPlaceable.height + gap + body.height) {
            headerPlaceable.placeRelative(0, 0)
            body.placeRelative(0, headerPlaceable.height + gap)
        }
    }
}

@Composable
private fun HeaderCard(
    height: Dp,
    overlayActive: Boolean,
    canDrawOverlays: Boolean,
    enabled: Boolean,
    onToggle: (Boolean) -> Unit,
) {
    val titleOffset = (HeaderIconSize + HeaderIconTitleGap) / 2

    DarkenCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = enabled) { onToggle(!overlayActive) },
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = height - 20.dp),
            contentAlignment = Alignment.Center,
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center,
                ) {
                    Row(
                        modifier = Modifier.offset(x = -titleOffset),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_moon_header),
                            contentDescription = null,
                            tint = DarkenPalette.Gold,
                            modifier = Modifier.size(HeaderIconSize),
                        )
                        Spacer(modifier = Modifier.size(HeaderIconTitleGap))
                        Text(
                            text = stringResource(R.string.app_name).uppercase(),
                            style = MaterialTheme.typography.headlineMedium,
                            color = DarkenPalette.TextPrimary,
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                StatusLine(active = overlayActive && canDrawOverlays)
            }
        }
    }
}

@Composable
private fun StatusLine(active: Boolean) {
    val statusWord = if (active) {
        stringResource(R.string.status_active)
    } else {
        stringResource(R.string.status_inactive)
    }
    Text(
        text = buildAnnotatedString {
            append(stringResource(R.string.status_prefix))
            append(" ")
            withStyle(SpanStyle(color = DarkenPalette.Gold, fontWeight = FontWeight.Bold)) {
                append(statusWord)
            }
        },
        style = MaterialTheme.typography.bodyMedium,
        color = DarkenPalette.TextMuted,
    )
}

@Composable
private fun ControlCard(
    dimLevel: Int,
    defaultDimLevel: Int,
    hasSavedDefault: Boolean,
    enabled: Boolean,
    onDimLevelChange: (Int) -> Unit,
    onSaveDefault: () -> Unit,
) {
    DarkenCard(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = stringResource(R.string.slider_hint),
            style = MaterialTheme.typography.bodySmall,
            color = DarkenPalette.TextMuted,
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = stringResource(R.string.intensity_value, dimLevel),
            style = MaterialTheme.typography.titleMedium,
            color = DarkenPalette.TextPrimary,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(modifier = Modifier.height(16.dp))
        DimIntensitySlider(
            value = dimLevel,
            onValueChange = onDimLevelChange,
            enabled = enabled,
        )
        Spacer(modifier = Modifier.height(8.dp))
        DefaultHintAndSaveRow(
            hasSavedDefault = hasSavedDefault,
            defaultDimLevel = defaultDimLevel,
            enabled = enabled,
            onApplyDefault = { onDimLevelChange(defaultDimLevel) },
            onSaveDefault = onSaveDefault,
        )
    }
}

/** One row by default; stacks on very narrow width so the save action stays readable. */
@Composable
private fun DefaultHintAndSaveRow(
    hasSavedDefault: Boolean,
    defaultDimLevel: Int,
    enabled: Boolean,
    onApplyDefault: () -> Unit,
    onSaveDefault: () -> Unit,
) {
    val saveLabel = stringResource(R.string.save_default)
    val hintLabel = if (hasSavedDefault) {
        stringResource(R.string.default_hint, defaultDimLevel)
    } else {
        null
    }

    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val stacked = maxWidth < 300.dp && hintLabel != null
        if (stacked) {
            Column(modifier = Modifier.fillMaxWidth()) {
                DefaultHintText(
                    label = hintLabel!!,
                    enabled = enabled,
                    onClick = onApplyDefault,
                )
                Spacer(modifier = Modifier.height(4.dp))
                SaveDefaultButton(
                    label = saveLabel,
                    enabled = enabled,
                    onClick = onSaveDefault,
                    modifier = Modifier.align(Alignment.End),
                )
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                if (hintLabel != null) {
                    DefaultHintText(
                        label = hintLabel,
                        enabled = enabled,
                        onClick = onApplyDefault,
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp),
                    )
                } else {
                    Spacer(modifier = Modifier.weight(1f))
                }
                SaveDefaultButton(
                    label = saveLabel,
                    enabled = enabled,
                    onClick = onSaveDefault,
                )
            }
        }
    }
}

@Composable
private fun DefaultHintText(
    label: String,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Text(
        text = label,
        style = MaterialTheme.typography.bodySmall,
        color = DarkenPalette.TextPrimary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier.clickable(
            enabled = enabled,
            onClick = onClick,
        ),
    )
}

@Composable
private fun SaveDefaultButton(
    label: String,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    TextButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.wrapContentWidth(),
        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp),
    ) {
        Text(
            text = label,
            color = if (enabled) DarkenPalette.Gold else DarkenPalette.TextMuted,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun ToggleCard(
    overlayActive: Boolean,
    enabled: Boolean,
    onToggle: (Boolean) -> Unit,
) {
    val toggleInteraction = remember { MutableInteractionSource() }
    DarkenCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(
                    enabled = enabled,
                    interactionSource = toggleInteraction,
                    indication = null,
                ) {
                    onToggle(!overlayActive)
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = if (overlayActive) {
                    stringResource(R.string.toggle_on_label)
                } else {
                    stringResource(R.string.toggle_off_label)
                },
                style = MaterialTheme.typography.labelLarge,
                color = if (overlayActive) DarkenPalette.Gold else DarkenPalette.TextMuted,
            )
            Switch(
                checked = overlayActive,
                onCheckedChange = null,
                enabled = enabled,
                interactionSource = toggleInteraction,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = DarkenPalette.TextPrimary,
                    checkedTrackColor = DarkenPalette.Gold,
                    uncheckedThumbColor = DarkenPalette.TextMuted,
                    uncheckedTrackColor = DarkenPalette.NavyTrack,
                    uncheckedBorderColor = DarkenPalette.NavyTrack,
                ),
            )
        }
    }
}
