package com.drdisagree.teledrive.presentation.settings.sections

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.UnfoldLess
import androidx.compose.material.icons.filled.ViewColumn
import androidx.compose.material.icons.filled.ViewComfy
import androidx.compose.material.icons.filled.ViewModule
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.drdisagree.teledrive.domain.model.AppLanguage
import com.drdisagree.teledrive.domain.model.AppTheme
import com.drdisagree.teledrive.domain.model.LauncherIcon
import com.drdisagree.teledrive.domain.model.LayoutDensity
import com.drdisagree.teledrive.domain.model.ThemeStyle
import com.drdisagree.teledrive.domain.model.ViewMode
import com.drdisagree.teledrive.presentation.components.ChoiceDialog
import com.drdisagree.teledrive.presentation.platform.LocalLauncherIconOptions
import com.drdisagree.teledrive.presentation.settings.LauncherIconPicker
import com.drdisagree.teledrive.presentation.settings.SettingsClickRow
import com.drdisagree.teledrive.presentation.settings.SettingsGroup
import com.drdisagree.teledrive.presentation.settings.SettingsSliderRow
import com.drdisagree.teledrive.presentation.settings.SettingsSwitchRow
import com.drdisagree.teledrive.presentation.settings.SettingsUiState
import com.drdisagree.teledrive.presentation.settings.SettingsViewModel
import com.drdisagree.teledrive.resources.Res
import com.drdisagree.teledrive.resources.language_labels
import com.drdisagree.teledrive.resources.launcher_icon_labels
import com.drdisagree.teledrive.resources.settings_app_icon
import com.drdisagree.teledrive.resources.settings_archived_shortcut
import com.drdisagree.teledrive.resources.settings_compact_layout
import com.drdisagree.teledrive.resources.settings_gallery_grid_columns
import com.drdisagree.teledrive.resources.settings_gallery_grid_view
import com.drdisagree.teledrive.resources.settings_grid_columns
import com.drdisagree.teledrive.resources.settings_grid_view
import com.drdisagree.teledrive.resources.settings_group_content
import com.drdisagree.teledrive.resources.settings_group_layout
import com.drdisagree.teledrive.resources.settings_hidden_shortcut
import com.drdisagree.teledrive.resources.settings_language
import com.drdisagree.teledrive.resources.settings_link_previews
import com.drdisagree.teledrive.resources.settings_link_previews_subtitle
import com.drdisagree.teledrive.resources.settings_recent_files
import com.drdisagree.teledrive.resources.settings_recent_files_subtitle
import com.drdisagree.teledrive.resources.settings_shows_archived_collection_home
import com.drdisagree.teledrive.resources.settings_shows_hidden_collection_home
import com.drdisagree.teledrive.resources.settings_theme
import com.drdisagree.teledrive.resources.settings_tighter_list_rows_without
import com.drdisagree.teledrive.resources.theme_dark
import com.drdisagree.teledrive.resources.theme_light
import java.text.Collator
import java.util.Locale
import org.jetbrains.compose.resources.stringArrayResource
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun AppearanceSection(state: SettingsUiState, viewModel: SettingsViewModel) {
    val prefs = state.preferences
    var showLanguageDialog by remember { mutableStateOf(false) }

    val iconOptions = LocalLauncherIconOptions.current
    val iconLabels = LauncherIcon.entries.zip(stringArrayResource(Res.array.launcher_icon_labels)).toMap()

    val languageLabels = stringArrayResource(Res.array.language_labels)
    val languageOptions = remember(languageLabels) {
        val collator = Collator.getInstance(Locale.ROOT)
        val options = AppLanguage.entries.zip(languageLabels)
        options.take(1) + options.drop(1).sortedWith(compareBy(collator) { it.second })
    }

    if (showLanguageDialog) {
        ChoiceDialog(
            title = stringResource(Res.string.settings_language),
            options = languageOptions,
            selected = prefs.language,
            onSelect = { choice ->
                showLanguageDialog = false
                viewModel.update { it.copy(language = choice) }
            },
            onDismiss = { showLanguageDialog = false }
        )
    }

    SettingsGroup {
        add {
            SettingsClickRow(
                icon = Icons.Filled.Language,
                title = stringResource(Res.string.settings_language),
                subtitle = languageLabels.getOrNull(prefs.language.ordinal).orEmpty(),
                onClick = { showLanguageDialog = true }
            )
        }
    }

    if (iconOptions != null) {
        SettingsGroup(stringResource(Res.string.settings_app_icon)) {
            add {
                LauncherIconPicker(
                    options = iconOptions,
                    labels = iconLabels,
                    selected = prefs.launcherIcon,
                    onSelect = { choice -> viewModel.update { it.copy(launcherIcon = choice) } }
                )
            }
        }
    }

    // Side-by-side Theme selector (Light Neo-Brutalism & ui-sdk.dev Dark)
    SettingsGroup(stringResource(Res.string.settings_theme)) {
        add {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ThemeCard(
                    modifier = Modifier.weight(1f),
                    label = stringResource(Res.string.theme_light),
                    icon = Icons.Filled.LightMode,
                    selected = prefs.theme == AppTheme.LIGHT,
                    previewBg = Color(0xFFFFFEF0),
                    previewFg = Color(0xFF0A0A0A),
                    onClick = {
                        viewModel.update {
                            it.copy(
                                theme = AppTheme.LIGHT,
                                themeStyle = ThemeStyle.NEO_BRUTALISM_LIGHT,
                                pureBlack = false,
                                liquidGlass = false
                            )
                        }
                    }
                )
                ThemeCard(
                    modifier = Modifier.weight(1f),
                    label = stringResource(Res.string.theme_dark),
                    icon = Icons.Filled.DarkMode,
                    selected = prefs.theme == AppTheme.DARK,
                    previewBg = Color(0xFF09090B),
                    previewFg = Color(0xFFFAFAFA),
                    onClick = {
                        viewModel.update {
                            it.copy(
                                theme = AppTheme.DARK,
                                themeStyle = ThemeStyle.NEO_BRUTALISM_AMOLED_DARK,
                                pureBlack = false,
                                liquidGlass = false
                            )
                        }
                    }
                )
            }
        }
    }

    SettingsGroup(stringResource(Res.string.settings_group_layout)) {
        add {
            SettingsSwitchRow(
                icon = Icons.Filled.GridView,
                title = stringResource(Res.string.settings_grid_view),
                checked = prefs.viewMode == ViewMode.GRID,
                onChange = { value ->
                    viewModel.update {
                        it.copy(viewMode = if (value) ViewMode.GRID else ViewMode.LIST)
                    }
                }
            )
        }

        add(visible = prefs.viewMode == ViewMode.GRID) {
            SettingsSliderRow(
                icon = Icons.Filled.ViewColumn,
                title = stringResource(Res.string.settings_grid_columns),
                value = prefs.gridSize,
                range = 2..6,
                onChange = { value -> viewModel.update { it.copy(gridSize = value) } }
            )
        }

        add {
            SettingsSwitchRow(
                icon = Icons.Filled.ViewModule,
                title = stringResource(Res.string.settings_gallery_grid_view),
                checked = prefs.galleryViewMode == ViewMode.GRID,
                onChange = { value ->
                    viewModel.update {
                        it.copy(galleryViewMode = if (value) ViewMode.GRID else ViewMode.LIST)
                    }
                }
            )
        }

        add(visible = prefs.galleryViewMode == ViewMode.GRID) {
            SettingsSliderRow(
                icon = Icons.Filled.ViewComfy,
                title = stringResource(Res.string.settings_gallery_grid_columns),
                value = prefs.galleryGridSize,
                range = 2..6,
                onChange = { value -> viewModel.update { it.copy(galleryGridSize = value) } }
            )
        }

        add(visible = prefs.viewMode == ViewMode.LIST || prefs.galleryViewMode == ViewMode.LIST) {
            SettingsSwitchRow(
                icon = Icons.Filled.UnfoldLess,
                title = stringResource(Res.string.settings_compact_layout),
                subtitle = stringResource(Res.string.settings_tighter_list_rows_without),
                checked = prefs.layoutDensity == LayoutDensity.COMPACT,
                onChange = { value ->
                    viewModel.update {
                        it.copy(
                            layoutDensity = if (value) LayoutDensity.COMPACT
                            else LayoutDensity.COMFORTABLE
                        )
                    }
                }
            )
        }
    }

    SettingsGroup(stringResource(Res.string.settings_group_content)) {
        add {
            SettingsSwitchRow(
                icon = Icons.Filled.Link,
                title = stringResource(Res.string.settings_link_previews),
                subtitle = stringResource(Res.string.settings_link_previews_subtitle),
                checked = prefs.linkPreviews,
                onChange = { value -> viewModel.update { it.copy(linkPreviews = value) } }
            )
        }

        add {
            SettingsSwitchRow(
                icon = Icons.Filled.History,
                title = stringResource(Res.string.settings_recent_files),
                subtitle = stringResource(Res.string.settings_recent_files_subtitle),
                checked = prefs.showRecentFiles,
                onChange = { value -> viewModel.update { it.copy(showRecentFiles = value) } }
            )
        }

        add {
            SettingsSwitchRow(
                icon = Icons.Filled.VisibilityOff,
                title = stringResource(Res.string.settings_hidden_shortcut),
                subtitle = stringResource(Res.string.settings_shows_hidden_collection_home),
                checked = prefs.showHiddenFiles,
                onChange = { value -> viewModel.update { it.copy(showHiddenFiles = value) } }
            )
        }

        add {
            SettingsSwitchRow(
                icon = Icons.Filled.Archive,
                title = stringResource(Res.string.settings_archived_shortcut),
                subtitle = stringResource(Res.string.settings_shows_archived_collection_home),
                checked = prefs.showArchivedFiles,
                onChange = { value ->
                    viewModel.update { it.copy(showArchivedFiles = value) }
                }
            )
        }
    }
}

@Composable
private fun ThemeCard(
    modifier: Modifier = Modifier,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    previewBg: Color,
    previewFg: Color,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(4.dp)
    val borderColor = if (selected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.outline
    val borderWidth = if (selected) 2.5.dp else 1.5.dp

    Column(
        modifier = modifier
            .clip(shape)
            .background(previewBg)
            .border(borderWidth, borderColor, shape)
            .clickable(onClick = onClick)
            .padding(vertical = 14.dp, horizontal = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = previewFg,
            modifier = Modifier.size(22.dp)
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = label,
            color = previewFg,
            style = MaterialTheme.typography.labelLarge.copy(
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
            )
        )
    }
}