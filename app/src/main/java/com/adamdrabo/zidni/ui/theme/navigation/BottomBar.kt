package com.adamdrabo.zidni.ui.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.layout.onPlaced
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import com.adamdrabo.zidni.R
import com.adamdrabo.zidni.ui.theme.ZidniTheme
import com.adamdrabo.zidni.ui.theme.navigation.GlossaryRoute
import com.adamdrabo.zidni.ui.theme.navigation.HomeRoute
import com.adamdrabo.zidni.ui.theme.navigation.LessonsRoute
import kotlinx.coroutines.launch

enum class TopLevelTab(
    val root: NavKey,
    @StringRes val labelRes: Int,
    @DrawableRes val iconRes: Int,
) {
    HOME(HomeRoute, R.string.tab_home, R.drawable.ic_tab_home),
    LESSONS(LessonsRoute, R.string.tab_lessons, R.drawable.ic_tab_lessons),
    GLOSSARY(GlossaryRoute, R.string.tab_glossary, R.drawable.ic_tab_glossary),
}

private data class TabBounds(
    val x: Float,
    val width: Float,
)

internal const val TabDampingRatio = 0.85f
internal const val TabStiffness = Spring.StiffnessMedium

@Composable
fun BottomBar(
    selectedTab: TopLevelTab,
    onTabSelected: (TopLevelTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = ZidniTheme.colors
    val density = LocalDensity.current

    val tabBounds = remember { mutableStateMapOf<TopLevelTab, TabBounds>() }
    val indicatorX = remember { Animatable(0f) }
    val indicatorWidth = remember { Animatable(0f) }
    var isIndicatorPlaced by remember { mutableStateOf(false) }
    val target = tabBounds[selectedTab]

    LaunchedEffect(target) {
        if (target == null) return@LaunchedEffect
        if (!isIndicatorPlaced) {
            indicatorX.snapTo(target.x)
            indicatorWidth.snapTo(target.width)
            isIndicatorPlaced = true
        } else {
            val tabSpring = spring<Float>(dampingRatio = TabDampingRatio, stiffness = TabStiffness)
            launch { indicatorX.animateTo(target.x, tabSpring) }
            launch { indicatorWidth.animateTo(target.width, tabSpring) }
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .clip(CircleShape)
            .background(colors.tabBar)
            .border(width = 1.dp, color = colors.tabBarBorder, shape = CircleShape)
            .padding(horizontal = 6.dp),
    ) {
        BottomBarTabs(
            selectedTab = selectedTab,
            contentColor = colors.tabBarContent,
            onTabSelected = onTabSelected,
            onTabPlaced = { tab, bounds -> tabBounds[tab] = bounds },
        )

        if (isIndicatorPlaced) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .offset(x = with(density) { indicatorX.value.toDp() })
                    .width(with(density) { indicatorWidth.value.toDp() })
                    .height(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.secondary),
            )
        }

        BottomBarTabs(
            selectedTab = selectedTab,
            contentColor = MaterialTheme.colorScheme.onSecondary,
            onTabSelected = null,
            onTabPlaced = null,
            modifier = Modifier
                .clearAndSetSemantics {}
                .drawWithContent {
                    val pillHeight = 48.dp.toPx()
                    val top = (size.height - pillHeight) / 2
                    val pill = Path().apply {
                        addRoundRect(
                            RoundRect(
                                left = indicatorX.value,
                                top = top,
                                right = indicatorX.value + indicatorWidth.value,
                                bottom = top + pillHeight,
                                cornerRadius = CornerRadius(pillHeight / 2),
                            ),
                        )
                    }
                    clipPath(pill) {
                        this@drawWithContent.drawContent()
                    }
                },
        )
    }
}

@Composable
private fun BottomBarTabs(
    selectedTab: TopLevelTab,
    contentColor: Color,
    onTabSelected: ((TopLevelTab) -> Unit)?,
    onTabPlaced: ((TopLevelTab, TabBounds) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxSize()
            .selectableGroup(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TopLevelTab.entries.forEach { tab ->
            BottomBarItem(
                tab = tab,
                selected = tab == selectedTab,
                contentColor = contentColor,
                onClick = onTabSelected?.let { select -> { select(tab) } },
                modifier = if (onTabPlaced != null) {
                    Modifier.onPlaced { coordinates ->
                        onTabPlaced(
                            tab,
                            TabBounds(
                                x = coordinates.positionInParent().x,
                                width = coordinates.size.width.toFloat(),
                            ),
                        )
                    }
                } else {
                    Modifier
                },
            )
        }
    }
}

@Composable
private fun BottomBarItem(
    tab: TopLevelTab,
    selected: Boolean,
    contentColor: Color,
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val label = stringResource(tab.labelRes)
    val horizontalPadding by animateDpAsState(
        targetValue = if (selected) 16.dp else 12.dp,
        animationSpec = spring(dampingRatio = TabDampingRatio, stiffness = TabStiffness),
        label = "tabHorizontalPadding",
    )

    Row(
        modifier = modifier
            .heightIn(min = 48.dp)
            .widthIn(min = 48.dp)
            .clip(CircleShape)
            .then(
                if (onClick != null) {
                    Modifier.selectable(selected = selected, onClick = onClick, role = Role.Tab)
                } else {
                    Modifier
                },
            )
            .padding(horizontal = horizontalPadding),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(tab.iconRes),
            contentDescription = if (selected) null else label,
            tint = contentColor,
            modifier = Modifier.size(24.dp),
        )
        AnimatedVisibility(
            visible = selected,
            enter = fadeIn(spring(stiffness = TabStiffness)) +
                    expandHorizontally(spring(dampingRatio = TabDampingRatio, stiffness = TabStiffness)),
            exit = fadeOut(spring(stiffness = TabStiffness)) +
                    shrinkHorizontally(spring(dampingRatio = TabDampingRatio, stiffness = TabStiffness)),
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium,
                color = contentColor,
                modifier = Modifier.padding(start = 6.dp),
            )
        }
    }
}