package com.gymfinder.canada.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gymfinder.canada.domain.model.City
import com.gymfinder.canada.domain.model.ThemeMode
import com.gymfinder.canada.ui.theme.CardBackground
import com.gymfinder.canada.ui.theme.MainBackground
import com.gymfinder.canada.ui.theme.PrimaryOrange
import com.gymfinder.canada.ui.theme.PrimaryText
import com.gymfinder.canada.ui.theme.SecondaryText
import com.gymfinder.canada.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(
    currentSelectedCity: City,
    onCityClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MainBackground)
            .padding(horizontal = 20.dp, vertical = 16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Top Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(CardBackground)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = PrimaryText
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = "Settings",
                    color = PrimaryText,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Personalize your GymFinder experience.",
                    color = SecondaryText,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // SECTION 1: Appearance
        SettingsHeader("Appearance", Icons.Default.Palette)

        ThemeOptionCard("Dark Theme", "Classic GymFinder dark fitness aesthetic", uiState.themeMode == ThemeMode.DARK) {
            viewModel.setThemeMode(ThemeMode.DARK)
        }
        Spacer(modifier = Modifier.height(8.dp))
        ThemeOptionCard("Light Theme", "Clean, high-contrast light theme", uiState.themeMode == ThemeMode.LIGHT) {
            viewModel.setThemeMode(ThemeMode.LIGHT)
        }
        Spacer(modifier = Modifier.height(8.dp))
        ThemeOptionCard("System Default", "Follow your Android device system theme", uiState.themeMode == ThemeMode.SYSTEM) {
            viewModel.setThemeMode(ThemeMode.SYSTEM)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // SECTION 2: Location
        SettingsHeader("Default Location", Icons.Default.LocationOn)

        Card(
            colors = CardDefaults.cardColors(containerColor = CardBackground),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onCityClick)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Selected City", color = SecondaryText, fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(text = currentSelectedCity.displayName, color = PrimaryText, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
                Text(text = "Change City", color = PrimaryOrange, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                Icon(imageVector = Icons.Default.ChevronRight, contentDescription = "Change", tint = PrimaryOrange)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // SECTION 3: App Info & Group Members
        SettingsHeader("Application Info", Icons.Default.Info)

        Card(
            colors = CardDefaults.cardColors(containerColor = CardBackground),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "GymFinder Canada", color = PrimaryText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(text = "Version 2.0.0 (Milestone 3)", color = PrimaryOrange, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "College Course: PROG3211 – Programming Mobile Applications II", color = SecondaryText, fontSize = 12.sp)

                Spacer(modifier = Modifier.height(12.dp))
                Text(text = "Group Members:", color = PrimaryText, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                Text(text = "• Karan Patel (Student ID: 8911445)", color = SecondaryText, fontSize = 12.sp)
                Text(text = "• Aryan Patel (Student ID: 8836568)", color = SecondaryText, fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // SECTION 4: Cloud Sync Notice
        SettingsHeader("Cloud Synchronization", Icons.Default.CloudOff)

        Card(
            colors = CardDefaults.cardColors(containerColor = CardBackground),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(imageVector = Icons.Default.CloudOff, contentDescription = "Sync", tint = SecondaryText, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = "Cloud synchronization is not yet configured. (Reserved for Milestone 4)", color = SecondaryText, fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Demo Data Disclaimer
        Card(
            colors = CardDefaults.cardColors(containerColor = CardBackground),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Academic Disclaimer", color = PrimaryOrange, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "GymFinder Canada is an academic demonstration application. Gym listings, membership prices, ratings, contact details and reviews are fictional and are provided for educational purposes only.",
                    color = SecondaryText,
                    fontSize = 11.sp,
                    lineHeight = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
fun SettingsHeader(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(bottom = 10.dp)
    ) {
        Icon(imageVector = icon, contentDescription = title, tint = PrimaryOrange, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = title, color = PrimaryText, fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ThemeOptionCard(title: String, subtitle: String, selected: Boolean, onClick: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = selected,
                onClick = onClick,
                colors = RadioButtonDefaults.colors(selectedColor = PrimaryOrange, unselectedColor = SecondaryText)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, color = PrimaryText, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                Text(text = subtitle, color = SecondaryText, fontSize = 11.sp)
            }
        }
    }
}
