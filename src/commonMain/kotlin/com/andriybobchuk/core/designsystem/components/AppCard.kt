package com.andriybobchuk.core.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.andriybobchuk.core.designsystem.AppDesignSystem

enum class CardVariant { FILLED, OUTLINED, ELEVATED }

@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    variant: CardVariant = CardVariant.FILLED,
    onClick: (() -> Unit)? = null,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    content: @Composable ColumnScope.() -> Unit
) {
    val cardModifier = if (onClick != null) modifier.clickable { onClick() } else modifier

    when (variant) {
        CardVariant.FILLED -> Card(
            modifier = cardModifier, shape = AppDesignSystem.Shapes.card,
            colors = CardDefaults.cardColors(containerColor = containerColor, contentColor = contentColor),
            elevation = CardDefaults.cardElevation(defaultElevation = AppDesignSystem.Elevation.card)
        ) {
            CompositionLocalProvider(LocalContentColor provides contentColor) {
                Column(Modifier.padding(AppDesignSystem.Spacing.cardPadding)) { content() }
            }
        }
        CardVariant.OUTLINED -> OutlinedCard(
            modifier = cardModifier, shape = AppDesignSystem.Shapes.card,
            colors = CardDefaults.outlinedCardColors(containerColor = containerColor, contentColor = contentColor),
            border = BorderStroke(1.dp, AppDesignSystem.Colors.Divider)
        ) {
            CompositionLocalProvider(LocalContentColor provides contentColor) {
                Column(Modifier.padding(AppDesignSystem.Spacing.cardPadding)) { content() }
            }
        }
        CardVariant.ELEVATED -> ElevatedCard(
            modifier = cardModifier, shape = AppDesignSystem.Shapes.card,
            colors = CardDefaults.elevatedCardColors(containerColor = containerColor, contentColor = contentColor),
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = AppDesignSystem.Elevation.level3)
        ) {
            CompositionLocalProvider(LocalContentColor provides contentColor) {
                Column(Modifier.padding(AppDesignSystem.Spacing.cardPadding)) { content() }
            }
        }
    }
}

@Composable
fun AppSummaryCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    icon: ImageVector? = null,
    trend: Float? = null,
    trendLabel: String? = null,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
    onClick: (() -> Unit)? = null
) {
    AppCard(modifier = modifier, onClick = onClick, containerColor = containerColor, contentColor = contentColor) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
            Column(Modifier.weight(1f)) {
                if (icon != null) { Icon(imageVector = icon, contentDescription = null, modifier = Modifier, tint = contentColor.copy(alpha = 0.7f)); Spacer(Modifier.height(8.dp)) }
                Text(text = title, style = AppDesignSystem.Typography.LabelMedium, color = contentColor.copy(alpha = 0.7f))
                Spacer(Modifier.height(4.dp))
                Text(text = value, style = AppDesignSystem.Typography.AmountMedium, color = contentColor)
                if (subtitle != null) { Spacer(Modifier.height(4.dp)); Text(text = subtitle, style = AppDesignSystem.Typography.BodySmall, color = contentColor.copy(alpha = 0.6f)) }
                if (trend != null && trendLabel != null) {
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        val trendColor = when { trend > 0 -> AppDesignSystem.Colors.Success; trend < 0 -> AppDesignSystem.Colors.Error; else -> contentColor }
                        Text(text = "${if (trend >= 0) "+" else ""}${trend}%", style = AppDesignSystem.Typography.LabelSmall, color = trendColor)
                        Spacer(Modifier.width(4.dp))
                        Text(text = trendLabel, style = AppDesignSystem.Typography.LabelSmall, color = contentColor.copy(alpha = 0.6f))
                    }
                }
            }
        }
    }
}
