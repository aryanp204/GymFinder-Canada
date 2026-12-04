package com.gymfinder.canada.ui.compare

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gymfinder.canada.domain.model.Gym
import com.gymfinder.canada.ui.components.SearchField
import com.gymfinder.canada.ui.theme.CardBackground
import com.gymfinder.canada.ui.theme.CardBorder
import com.gymfinder.canada.ui.theme.DarkOrangeAccent
import com.gymfinder.canada.ui.theme.MainBackground
import com.gymfinder.canada.ui.theme.PrimaryOrange
import com.gymfinder.canada.ui.theme.PrimaryText
import com.gymfinder.canada.ui.theme.SecondaryBackground
import com.gymfinder.canada.ui.theme.SecondaryText
import com.gymfinder.canada.ui.theme.SuccessGreen
import com.gymfinder.canada.util.CurrencyFormatter
import com.gymfinder.canada.util.ImageResolver
import com.gymfinder.canada.viewmodel.CompareViewModel

@Composable
fun CompareScreen(
    onGymClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CompareViewModel = viewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    var activeSelectingSlot by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(uiState.message) {
        uiState.message?.let { msg ->
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            viewModel.clearMessage()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MainBackground)
            .padding(horizontal = 20.dp, vertical = 16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Compare Gyms",
                    color = PrimaryText,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Find the gym that fits your goals.",
                    color = SecondaryText,
                    fontSize = 13.sp
                )
            }

            if (uiState.slot1Gym != null || uiState.slot2Gym != null) {
                OutlinedButton(
                    onClick = { viewModel.clearComparison() },
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(text = "Clear All", color = PrimaryOrange, fontSize = 12.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Side-by-side 2 Slots Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CompareSlotCard(
                slotIndex = 1,
                gym = uiState.slot1Gym,
                onSelectClick = { activeSelectingSlot = 1 },
                onRemoveClick = { viewModel.removeSlot(1) },
                modifier = Modifier.weight(1f)
            )

            CompareSlotCard(
                slotIndex = 2,
                gym = uiState.slot2Gym,
                onSelectClick = { activeSelectingSlot = 2 },
                onRemoveClick = { viewModel.removeSlot(2) },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Comparison Table
        if (uiState.slot1Gym != null || uiState.slot2Gym != null) {
            val g1 = uiState.slot1Gym
            val g2 = uiState.slot2Gym

            Text(
                text = "Detailed Comparison",
                color = PrimaryText,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = CardBackground),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Header Row
                    ComparisonTableRow("Attribute", g1?.name ?: "Slot 1", g2?.name ?: "Slot 2", isHeader = true)

                    ComparisonTableRow("Monthly Price", formatPrice(g1?.monthlyPrice), formatPrice(g2?.monthlyPrice), highlightLower = Pair(g1?.monthlyPrice, g2?.monthlyPrice))
                    ComparisonTableRow("Annual Price", formatPrice(g1?.annualPrice), formatPrice(g2?.annualPrice), highlightLower = Pair(g1?.annualPrice, g2?.annualPrice))
                    ComparisonTableRow("Joining Fee", formatPrice(g1?.joiningFee), formatPrice(g2?.joiningFee), highlightLower = Pair(g1?.joiningFee, g2?.joiningFee))
                    ComparisonTableRow("Rating", formatRating(g1), formatRating(g2))
                    ComparisonTableRow("City", g1?.cityName ?: "-", g2?.cityName ?: "-")
                    ComparisonTableRow("Category", g1?.category ?: "-", g2?.category ?: "-")
                    ComparisonTableRow("24/7 Access", g1?.isOpen24Hours, g2?.isOpen24Hours)
                    ComparisonTableRow("Parking", g1?.hasParking, g2?.hasParking)
                    ComparisonTableRow("Swimming Pool", g1?.hasSwimmingPool, g2?.hasSwimmingPool)
                    ComparisonTableRow("Sauna", g1?.hasSauna, g2?.hasSauna)
                    ComparisonTableRow("Personal Training", g1?.hasPersonalTraining, g2?.hasPersonalTraining)
                    ComparisonTableRow("Group Classes", g1?.hasGroupClasses, g2?.hasGroupClasses)
                    ComparisonTableRow("Wi-Fi", g1?.hasWiFi, g2?.hasWiFi)
                    ComparisonTableRow("Showers", g1?.hasShowers, g2?.hasShowers)
                    ComparisonTableRow("Women Only", g1?.isWomenOnly, g2?.isWomenOnly)
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(CardBackground),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Select two gyms above to compare features, prices, and amenities side-by-side.",
                    color = SecondaryText,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(24.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(80.dp))
    }

    // Gym Selector Dialog
    if (activeSelectingSlot != null) {
        val slot = activeSelectingSlot!!
        Dialog(onDismissRequest = { activeSelectingSlot = null }) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = SecondaryBackground,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(550.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Select Gym for Slot $slot",
                            color = PrimaryText,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        IconButton(onClick = { activeSelectingSlot = null }) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = SecondaryText)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    SearchField(
                        query = uiState.searchQuery,
                        onQueryChange = viewModel::onSearchQueryChanged,
                        placeholder = "Search all gyms by name or city"
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    val allGyms = uiState.allGyms
                    val query = uiState.searchQuery.trim().lowercase()
                    val filtered = if (query.isBlank()) {
                        allGyms
                    } else {
                        allGyms.filter {
                            it.name.lowercase().contains(query) ||
                            it.cityName.lowercase().contains(query) ||
                            it.province.lowercase().contains(query) ||
                            it.category.lowercase().contains(query)
                        }
                    }

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(bottom = 16.dp)
                    ) {
                        items(filtered, key = { it.id }) { gym ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = CardBackground),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        viewModel.selectGymForSlot(slot, gym.id)
                                        activeSelectingSlot = null
                                    }
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Image(
                                        painter = painterResource(id = ImageResolver.getDrawableResId(gym.imageReference)),
                                        contentDescription = gym.name,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.size(48.dp).clip(RoundedCornerShape(8.dp))
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = gym.name, color = PrimaryText, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                        Text(text = "${gym.cityName}, ${gym.province} • $${gym.monthlyPrice}/mo", color = SecondaryText, fontSize = 12.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CompareSlotCard(
    slotIndex: Int,
    gym: Gym?,
    onSelectClick: () -> Unit,
    onRemoveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier.height(180.dp)
    ) {
        if (gym != null) {
            Box(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = ImageResolver.getDrawableResId(gym.imageReference)),
                        contentDescription = gym.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(90.dp)
                            .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    )
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(text = gym.name, color = PrimaryText, fontSize = 14.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text(text = gym.cityName, color = PrimaryOrange, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        Text(text = "$${gym.monthlyPrice} /mo", color = SecondaryText, fontSize = 12.sp)
                    }
                }

                IconButton(
                    onClick = onRemoveClick,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(Color.Black.copy(alpha = 0.6f))
                ) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Remove", tint = Color.White, modifier = Modifier.size(16.dp))
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(onClick = onSelectClick)
                    .border(1.5.dp, CardBorder, RoundedCornerShape(16.dp))
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(DarkOrangeAccent),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Add", tint = PrimaryOrange)
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(text = "Slot $slotIndex", color = SecondaryText, fontSize = 12.sp)
                Text(text = "Select Gym", color = PrimaryOrange, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ComparisonTableRow(
    label: String,
    val1: Any?,
    val2: Any?,
    isHeader: Boolean = false,
    highlightLower: Pair<Double?, Double?>? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            color = if (isHeader) PrimaryOrange else SecondaryText,
            fontSize = if (isHeader) 13.sp else 12.sp,
            fontWeight = if (isHeader) FontWeight.Bold else FontWeight.Normal,
            modifier = Modifier.weight(1.1f)
        )

        val v1IsLower = highlightLower?.first != null && highlightLower.second != null && highlightLower.first!! < highlightLower.second!!
        val v2IsLower = highlightLower?.first != null && highlightLower.second != null && highlightLower.second!! < highlightLower.first!!

        // Slot 1 Value
        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
            RenderCellContent(val1, isHeader, v1IsLower)
        }

        // Slot 2 Value
        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
            RenderCellContent(val2, isHeader, v2IsLower)
        }
    }
}

@Composable
fun RenderCellContent(value: Any?, isHeader: Boolean, isHighlighted: Boolean = false) {
    when (value) {
        is Boolean -> {
            if (value) {
                Icon(imageVector = Icons.Default.Check, contentDescription = "Available", tint = SuccessGreen, modifier = Modifier.size(18.dp))
            } else {
                Icon(imageVector = Icons.Default.Close, contentDescription = "Not Available", tint = SecondaryText, modifier = Modifier.size(18.dp))
            }
        }
        else -> {
            Text(
                text = value?.toString() ?: "-",
                color = if (isHeader) PrimaryOrange else if (isHighlighted) SuccessGreen else PrimaryText,
                fontSize = if (isHeader) 13.sp else 12.sp,
                fontWeight = if (isHeader || isHighlighted) FontWeight.Bold else FontWeight.Medium,
                textAlign = TextAlign.Center
            )
        }
    }
}

private fun formatPrice(p: Double?): String? = if (p != null) CurrencyFormatter.formatMonthlyPrice(p) else null
private fun formatRating(g: Gym?): String? = if (g != null) "★ ${g.rating} (${g.reviewCount})" else null
