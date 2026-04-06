package com.example.logronocityguide.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Museum
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.TipsAndUpdates
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.logronocityguide.data.LogronoRepository
import com.example.logronocityguide.model.LogronoCategory
import com.example.logronocityguide.model.Recommendation

private const val CATEGORIES_ROUTE = "categories"
private const val RECOMMENDATIONS_ROUTE = "recommendations"
private const val DETAIL_ROUTE = "detail"

@Composable
fun LogronoCityGuideApp(
    viewModel: LogronoViewModel = viewModel(),
) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        if (maxWidth >= 840.dp) {
            ExpandedLogronoLayout(viewModel = viewModel)
        } else {
            CompactLogronoLayout(viewModel = viewModel)
        }
    }
}

@Composable
private fun CompactLogronoLayout(
    viewModel: LogronoViewModel,
    navController: NavHostController = rememberNavController(),
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val route = backStackEntry?.destination?.route.orEmpty()
    val currentCategory = viewModel.selectedCategory()
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            CompactTopBar(
                route = route,
                title = when {
                    route.startsWith(DETAIL_ROUTE) -> viewModel.selectedRecommendation().name
                    route.startsWith(RECOMMENDATIONS_ROUTE) -> currentCategory.title
                    else -> "Logrono imprescindible"
                },
                canGoBack = navController.previousBackStackEntry != null,
                onBack = { navController.navigateUp() },
            )
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = CATEGORIES_ROUTE,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            composable(CATEGORIES_ROUTE) {
                CategoryScreen(
                    categories = viewModel.categories,
                    selectedCategoryId = uiState.selectedCategoryId,
                    onCategoryClick = { category ->
                        viewModel.selectCategory(category.id)
                        navController.navigate("$RECOMMENDATIONS_ROUTE/${category.id}")
                    },
                )
            }
            composable(
                route = "$RECOMMENDATIONS_ROUTE/{categoryId}",
                arguments = listOf(navArgument("categoryId") { type = NavType.StringType }),
            ) { entry ->
                val categoryId = entry.arguments?.getString("categoryId").orEmpty()
                viewModel.selectCategory(categoryId)
                RecommendationListScreen(
                    category = LogronoCategory.fromId(categoryId),
                    recommendations = LogronoRepository.recommendationsFor(categoryId),
                    selectedRecommendationId = viewModel.uiState.collectAsState().value.selectedRecommendationId,
                    onRecommendationClick = { recommendation ->
                        viewModel.selectRecommendation(recommendation.id)
                        navController.navigate("$DETAIL_ROUTE/$categoryId/${recommendation.id}")
                    },
                )
            }
            composable(
                route = "$DETAIL_ROUTE/{categoryId}/{recommendationId}",
                arguments = listOf(
                    navArgument("categoryId") { type = NavType.StringType },
                    navArgument("recommendationId") { type = NavType.StringType },
                ),
            ) { entry ->
                val categoryId = entry.arguments?.getString("categoryId").orEmpty()
                val recommendationId = entry.arguments?.getString("recommendationId").orEmpty()
                viewModel.selectCategory(categoryId)
                viewModel.selectRecommendation(recommendationId)
                RecommendationDetailScreen(
                    category = LogronoCategory.fromId(categoryId),
                    recommendation = LogronoRepository.recommendation(categoryId, recommendationId),
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }
    }
}

@Composable
private fun ExpandedLogronoLayout(
    viewModel: LogronoViewModel,
) {
    val uiState by viewModel.uiState.collectAsState()
    val selectedCategory = LogronoCategory.fromId(uiState.selectedCategoryId)
    val recommendations = LogronoRepository.recommendationsFor(uiState.selectedCategoryId)
    val selectedRecommendation = LogronoRepository.recommendation(
        categoryId = uiState.selectedCategoryId,
        recommendationId = uiState.selectedRecommendationId,
    )

    Row(modifier = Modifier.fillMaxSize()) {
        NavigationRail(
            modifier = Modifier.fillMaxHeight(),
            containerColor = MaterialTheme.colorScheme.surface,
        ) {
            Spacer(modifier = Modifier.height(12.dp))
            viewModel.categories.forEach { category ->
                NavigationRailItem(
                    selected = uiState.selectedCategoryId == category.id,
                    onClick = { viewModel.selectCategory(category.id) },
                    icon = {
                        Icon(
                            imageVector = category.icon(),
                            contentDescription = category.title,
                        )
                    },
                    label = { Text(category.title) },
                )
            }
        }

        Surface(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
        ) {
            RecommendationListScreen(
                category = selectedCategory,
                recommendations = recommendations,
                selectedRecommendationId = uiState.selectedRecommendationId,
                onRecommendationClick = { viewModel.selectRecommendation(it.id) },
                modifier = Modifier.padding(16.dp),
                showHero = true,
            )
        }

        Surface(
            modifier = Modifier
                .weight(1.3f)
                .fillMaxHeight(),
        ) {
            RecommendationDetailScreen(
                category = selectedCategory,
                recommendation = selectedRecommendation,
                modifier = Modifier.padding(16.dp),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CompactTopBar(
    route: String,
    title: String,
    canGoBack: Boolean,
    onBack: () -> Unit,
) {
    CenterAlignedTopAppBar(
        title = { Text(title) },
        navigationIcon = {
            if (canGoBack && route != CATEGORIES_ROUTE) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver",
                    )
                }
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
    )
}

@Composable
private fun CategoryScreen(
    categories: List<LogronoCategory>,
    selectedCategoryId: String,
    onCategoryClick: (LogronoCategory) -> Unit,
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.colorScheme.background,
                    ),
                ),
            )
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Column(modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)) {
                Text(
                    text = "Logrono imprescindible",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Una guia sencilla con planes para comer, pasear y visitar la ciudad.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        items(categories) { category ->
            CategoryCard(
                category = category,
                isSelected = category.id == selectedCategoryId,
                onClick = { onCategoryClick(category) },
            )
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun CategoryCard(
    category: LogronoCategory,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) {
                MaterialTheme.colorScheme.secondaryContainer
            } else {
                MaterialTheme.colorScheme.surface
            },
        ),
        shape = RoundedCornerShape(24.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                        shape = RoundedCornerShape(16.dp),
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = category.icon(),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = category.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = category.tagline,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun RecommendationListScreen(
    category: LogronoCategory,
    recommendations: List<Recommendation>,
    selectedRecommendationId: String,
    onRecommendationClick: (Recommendation) -> Unit,
    modifier: Modifier = Modifier,
    showHero: Boolean = false,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = if (showHero) 8.dp else 16.dp, bottom = 8.dp),
            ) {
                if (showHero) {
                    Text(
                        text = "Categoria seleccionada",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                }
                Text(
                    text = category.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = category.tagline,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        items(recommendations) { recommendation ->
            RecommendationCard(
                recommendation = recommendation,
                selected = recommendation.id == selectedRecommendationId,
                onClick = { onRecommendationClick(recommendation) },
            )
        }
        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun RecommendationCard(
    recommendation: Recommendation,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                MaterialTheme.colorScheme.surface
            },
        ),
        shape = RoundedCornerShape(24.dp),
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = recommendation.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = recommendation.shortDescription,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun RecommendationDetailScreen(
    category: LogronoCategory,
    recommendation: Recommendation,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Card(
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                ),
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = category.title,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = recommendation.name,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = recommendation.longDescription,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }
        }
        item {
            DetailInfoCard(
                icon = Icons.Filled.Place,
                label = "Direccion",
                text = recommendation.address,
            )
        }
        item {
            DetailInfoCard(
                icon = Icons.Filled.Schedule,
                label = "Mejor momento",
                text = recommendation.bestMoment,
            )
        }
        item {
            DetailInfoCard(
                icon = Icons.Filled.TipsAndUpdates,
                label = "Consejo rapido",
                text = recommendation.tip,
            )
        }
    }
}

@Composable
private fun DetailInfoCard(
    icon: ImageVector,
    label: String,
    text: String,
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        }
    }
}

private fun LogronoCategory.icon(): ImageVector = when (this) {
    LogronoCategory.PINCHOS -> Icons.Filled.LocalCafe
    LogronoCategory.CULTURA -> Icons.Filled.Museum
    LogronoCategory.PARQUES -> Icons.Filled.Park
    LogronoCategory.FAMILIA -> Icons.Filled.ChildCare
}
