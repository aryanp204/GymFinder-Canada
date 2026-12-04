package com.gymfinder.canada.ui.gymform

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gymfinder.canada.domain.model.City
import com.gymfinder.canada.ui.components.PrimaryButton
import com.gymfinder.canada.ui.theme.CardBackground
import com.gymfinder.canada.ui.theme.CardBorder
import com.gymfinder.canada.ui.theme.DarkOrangeAccent
import com.gymfinder.canada.ui.theme.MainBackground
import com.gymfinder.canada.ui.theme.PrimaryOrange
import com.gymfinder.canada.ui.theme.PrimaryText
import com.gymfinder.canada.ui.theme.SecondaryBackground
import com.gymfinder.canada.ui.theme.SecondaryText
import com.gymfinder.canada.util.CityDataProvider
import com.gymfinder.canada.util.ImageResolver
import com.gymfinder.canada.viewmodel.GymFormViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GymFormScreen(
    gymIdToEdit: String?,
    defaultCity: City,
    onBackClick: () -> Unit,
    onSaveSuccess: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: GymFormViewModel = viewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()
    var isCityDropdownExpanded by remember { mutableStateOf(false) }

    LaunchedEffect(gymIdToEdit) {
        if (!gymIdToEdit.isNullOrEmpty()) {
            viewModel.loadGymForEditing(gymIdToEdit)
        } else {
            viewModel.initializeForCreation(defaultCity)
        }
    }

    LaunchedEffect(uiState.isSavedSuccess) {
        if (uiState.isSavedSuccess) {
            onSaveSuccess()
        }
    }

    LaunchedEffect(uiState.snackbarMessage) {
        uiState.snackbarMessage?.let { msg ->
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            viewModel.clearSnackbarMessage()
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
            Text(
                text = if (uiState.isEditing) "Edit Gym" else "Add New Gym",
                color = PrimaryText,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // SECTION 1: General Info
        FormSectionTitle("General Information")

        CustomTextField(
            label = "Gym Name *",
            value = uiState.name,
            onValueChange = viewModel::onNameChanged,
            errorMessage = uiState.nameError
        )

        // City Selector Dropdown
        Text("City *", color = SecondaryText, fontSize = 12.sp, modifier = Modifier.padding(top = 10.dp, bottom = 4.dp))
        Box(modifier = Modifier.fillMaxWidth()) {
            Card(
                colors = CardDefaults.cardColors(containerColor = CardBackground),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isCityDropdownExpanded = true }
                    .border(1.dp, CardBorder, RoundedCornerShape(12.dp))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = uiState.selectedCity.displayName, color = PrimaryText, fontSize = 14.sp)
                    Icon(imageVector = Icons.Default.ChevronRight, contentDescription = "Select City", tint = PrimaryOrange)
                }
            }

            DropdownMenu(
                expanded = isCityDropdownExpanded,
                onDismissRequest = { isCityDropdownExpanded = false },
                modifier = Modifier.background(SecondaryBackground)
            ) {
                CityDataProvider.cities.forEach { city ->
                    DropdownMenuItem(
                        text = { Text(text = city.displayName, color = PrimaryText) },
                        onClick = {
                            viewModel.onCitySelected(city)
                            isCityDropdownExpanded = false
                        }
                    )
                }
            }
        }

        CustomTextField(
            label = "Street Address *",
            value = uiState.address,
            onValueChange = viewModel::onAddressChanged,
            errorMessage = uiState.addressError
        )

        CustomTextField(
            label = "Description *",
            value = uiState.description,
            onValueChange = viewModel::onDescriptionChanged,
            errorMessage = uiState.descriptionError,
            singleLine = false
        )

        CustomTextField(
            label = "Category",
            value = uiState.category,
            onValueChange = viewModel::onCategoryChanged
        )

        Spacer(modifier = Modifier.height(20.dp))

        // SECTION 2: Membership Pricing
        FormSectionTitle("Membership & Fees (CAD)")

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CustomTextField(
                label = "Monthly ($) *",
                value = uiState.monthlyPrice,
                onValueChange = viewModel::onMonthlyPriceChanged,
                errorMessage = uiState.monthlyPriceError,
                keyboardType = KeyboardType.Number,
                modifier = Modifier.weight(1f)
            )
            CustomTextField(
                label = "Annual ($)",
                value = uiState.annualPrice,
                onValueChange = viewModel::onAnnualPriceChanged,
                errorMessage = uiState.annualPriceError,
                keyboardType = KeyboardType.Number,
                modifier = Modifier.weight(1f)
            )
        }

        CustomTextField(
            label = "Joining Fee ($)",
            value = uiState.joiningFee,
            onValueChange = viewModel::onJoiningFeeChanged,
            errorMessage = uiState.joiningFeeError,
            keyboardType = KeyboardType.Number
        )

        Spacer(modifier = Modifier.height(20.dp))

        // SECTION 3: Details & Contact
        FormSectionTitle("Details & Contact")

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CustomTextField(
                label = "Rating (0-5) *",
                value = uiState.rating,
                onValueChange = viewModel::onRatingChanged,
                errorMessage = uiState.ratingError,
                keyboardType = KeyboardType.Number,
                modifier = Modifier.weight(1f)
            )
            CustomTextField(
                label = "Opening Hours",
                value = uiState.openingHours,
                onValueChange = viewModel::onOpeningHoursChanged,
                modifier = Modifier.weight(1f)
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CustomTextField(
                label = "Phone",
                value = uiState.phone,
                onValueChange = viewModel::onPhoneChanged,
                errorMessage = uiState.phoneError,
                keyboardType = KeyboardType.Phone,
                modifier = Modifier.weight(1f)
            )
            CustomTextField(
                label = "Email",
                value = uiState.email,
                onValueChange = viewModel::onEmailChanged,
                errorMessage = uiState.emailError,
                keyboardType = KeyboardType.Email,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // SECTION 4: Facilities
        FormSectionTitle("Facilities & Amenities")

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            CheckboxRow("24/7 Access", uiState.isOpen24Hours, viewModel::toggle247)
            CheckboxRow("Parking", uiState.hasParking, viewModel::toggleParking)
            CheckboxRow("Swimming Pool", uiState.hasSwimmingPool, viewModel::togglePool)
            CheckboxRow("Sauna", uiState.hasSauna, viewModel::toggleSauna)
            CheckboxRow("Personal Training", uiState.hasPersonalTraining, viewModel::toggleTraining)
            CheckboxRow("Group Classes", uiState.hasGroupClasses, viewModel::toggleClasses)
            CheckboxRow("Wi-Fi", uiState.hasWiFi, viewModel::toggleWifi)
            CheckboxRow("Showers", uiState.hasShowers, viewModel::toggleShowers)
            CheckboxRow("Women Only", uiState.isWomenOnly, viewModel::toggleWomenOnly)
            CheckboxRow("Featured Gym", uiState.isFeatured, viewModel::toggleFeatured)
        }

        Spacer(modifier = Modifier.height(20.dp))

        // SECTION 5: Image Selection
        FormSectionTitle("Select Cover Photograph")

        val availableImages = listOf(
            "ic_gym_ironpeak",
            "ic_gym_urbanfit",
            "ic_gym_elitecore",
            "ic_gym_northstar"
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(availableImages) { imgRef ->
                val isSelected = uiState.imageReference == imgRef
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { viewModel.onImageReferenceSelected(imgRef) }
                        .then(
                            if (isSelected) Modifier.border(2.dp, PrimaryOrange, RoundedCornerShape(12.dp))
                            else Modifier
                        )
                ) {
                    Image(
                        painter = painterResource(id = ImageResolver.getDrawableResId(imgRef)),
                        contentDescription = "Cover Image",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    if (isSelected) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(6.dp)
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(PrimaryOrange),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(imageVector = Icons.Default.Check, contentDescription = "Selected", tint = Color.White, modifier = Modifier.size(14.dp))
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Save Button
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = PrimaryOrange)
            }
        } else {
            PrimaryButton(
                text = if (uiState.isEditing) "Save Changes" else "Add Gym",
                onClick = { viewModel.saveGym() },
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
fun FormSectionTitle(title: String) {
    Text(
        text = title,
        color = PrimaryOrange,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 6.dp)
    )
}

@Composable
fun CustomTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    errorMessage: String? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true
) {
    Column(modifier = modifier.padding(vertical = 4.dp)) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            singleLine = singleLine,
            isError = errorMessage != null,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = CardBackground,
                unfocusedContainerColor = CardBackground,
                focusedBorderColor = PrimaryOrange,
                unfocusedBorderColor = CardBorder,
                focusedLabelColor = PrimaryOrange,
                unfocusedLabelColor = SecondaryText,
                focusedTextColor = PrimaryText,
                unfocusedTextColor = PrimaryText
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )
        if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = Color.Red,
                fontSize = 11.sp,
                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
            )
        }
    }
}

@Composable
fun CheckboxRow(label: String, checked: Boolean, onCheckedChange: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(CardBackground)
            .clickable(onClick = onCheckedChange)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = { onCheckedChange() },
            colors = CheckboxDefaults.colors(
                checkedColor = PrimaryOrange,
                uncheckedColor = SecondaryText
            )
        )
        Text(text = label, color = PrimaryText, fontSize = 12.sp)
    }
}
