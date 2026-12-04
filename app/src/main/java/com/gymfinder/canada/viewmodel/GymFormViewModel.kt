package com.gymfinder.canada.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.gymfinder.canada.di.AppContainerProvider
import com.gymfinder.canada.domain.model.City
import com.gymfinder.canada.domain.model.Gym
import com.gymfinder.canada.domain.repository.GymRepository
import com.gymfinder.canada.domain.validation.GymFormValidator
import com.gymfinder.canada.domain.validation.ValidationResult
import com.gymfinder.canada.util.CityDataProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

data class GymFormUiState(
    val gymId: String? = null,
    val name: String = "",
    val nameError: String? = null,
    val selectedCity: City = CityDataProvider.defaultCity,
    val address: String = "",
    val addressError: String? = null,
    val description: String = "",
    val descriptionError: String? = null,
    val category: String = "General Fitness",
    val monthlyPrice: String = "",
    val monthlyPriceError: String? = null,
    val annualPrice: String = "",
    val annualPriceError: String? = null,
    val joiningFee: String = "",
    val joiningFeeError: String? = null,
    val rating: String = "4.5",
    val ratingError: String? = null,
    val openingHours: String = "24/7 Access",
    val phone: String = "(416) 555-0199",
    val email: String = "contact@example.com",
    val emailError: String? = null,
    val phoneError: String? = null,
    val isOpen24Hours: Boolean = true,
    val hasParking: Boolean = true,
    val hasSwimmingPool: Boolean = false,
    val hasSauna: Boolean = false,
    val hasPersonalTraining: Boolean = true,
    val hasGroupClasses: Boolean = true,
    val hasWiFi: Boolean = true,
    val hasShowers: Boolean = true,
    val isWomenOnly: Boolean = false,
    val isFeatured: Boolean = false,
    val imageReference: String = "ic_gym_ironpeak",
    val isEditing: Boolean = false,
    val isLoading: Boolean = false,
    val isSavedSuccess: Boolean = false,
    val snackbarMessage: String? = null
)

class GymFormViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository: GymRepository = AppContainerProvider.getContainer(application).gymRepository

    private val _uiState = MutableStateFlow(GymFormUiState())
    val uiState: StateFlow<GymFormUiState> = _uiState.asStateFlow()

    fun initializeForCreation(defaultCity: City) {
        _uiState.update {
            GymFormUiState(
                selectedCity = defaultCity,
                isEditing = false
            )
        }
    }

    fun loadGymForEditing(gymId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val gym = repository.getGymById(gymId).firstOrNull()
            if (gym != null) {
                val city = CityDataProvider.getCityById(gym.cityId)
                _uiState.update {
                    it.copy(
                        gymId = gym.id,
                        name = gym.name,
                        selectedCity = city,
                        address = gym.address,
                        description = gym.description,
                        category = gym.category,
                        monthlyPrice = gym.monthlyPrice.toString(),
                        annualPrice = gym.annualPrice.toString(),
                        joiningFee = gym.joiningFee.toString(),
                        rating = gym.rating.toString(),
                        openingHours = gym.openingHours,
                        phone = gym.phone,
                        email = gym.email,
                        isOpen24Hours = gym.isOpen24Hours,
                        hasParking = gym.hasParking,
                        hasSwimmingPool = gym.hasSwimmingPool,
                        hasSauna = gym.hasSauna,
                        hasPersonalTraining = gym.hasPersonalTraining,
                        hasGroupClasses = gym.hasGroupClasses,
                        hasWiFi = gym.hasWiFi,
                        hasShowers = gym.hasShowers,
                        isWomenOnly = gym.isWomenOnly,
                        isFeatured = gym.isFeatured,
                        imageReference = gym.imageReference,
                        isEditing = true,
                        isLoading = false
                    )
                }
            } else {
                _uiState.update { it.copy(isLoading = false, snackbarMessage = "Gym not found for editing.") }
            }
        }
    }

    fun onNameChanged(value: String) { _uiState.update { it.copy(name = value, nameError = null) } }
    fun onCitySelected(city: City) { _uiState.update { it.copy(selectedCity = city) } }
    fun onAddressChanged(value: String) { _uiState.update { it.copy(address = value, addressError = null) } }
    fun onDescriptionChanged(value: String) { _uiState.update { it.copy(description = value, descriptionError = null) } }
    fun onCategoryChanged(value: String) { _uiState.update { it.copy(category = value) } }
    fun onMonthlyPriceChanged(value: String) { _uiState.update { it.copy(monthlyPrice = value, monthlyPriceError = null) } }
    fun onAnnualPriceChanged(value: String) { _uiState.update { it.copy(annualPrice = value, annualPriceError = null) } }
    fun onJoiningFeeChanged(value: String) { _uiState.update { it.copy(joiningFee = value, joiningFeeError = null) } }
    fun onRatingChanged(value: String) { _uiState.update { it.copy(rating = value, ratingError = null) } }
    fun onOpeningHoursChanged(value: String) { _uiState.update { it.copy(openingHours = value) } }
    fun onPhoneChanged(value: String) { _uiState.update { it.copy(phone = value, phoneError = null) } }
    fun onEmailChanged(value: String) { _uiState.update { it.copy(email = value, emailError = null) } }
    fun onImageReferenceSelected(ref: String) { _uiState.update { it.copy(imageReference = ref) } }

    fun toggle247() { _uiState.update { it.copy(isOpen24Hours = !it.isOpen24Hours) } }
    fun toggleParking() { _uiState.update { it.copy(hasParking = !it.hasParking) } }
    fun togglePool() { _uiState.update { it.copy(hasSwimmingPool = !it.hasSwimmingPool) } }
    fun toggleSauna() { _uiState.update { it.copy(hasSauna = !it.hasSauna) } }
    fun toggleTraining() { _uiState.update { it.copy(hasPersonalTraining = !it.hasPersonalTraining) } }
    fun toggleClasses() { _uiState.update { it.copy(hasGroupClasses = !it.hasGroupClasses) } }
    fun toggleWifi() { _uiState.update { it.copy(hasWiFi = !it.hasWiFi) } }
    fun toggleShowers() { _uiState.update { it.copy(hasShowers = !it.hasShowers) } }
    fun toggleWomenOnly() { _uiState.update { it.copy(isWomenOnly = !it.isWomenOnly) } }
    fun toggleFeatured() { _uiState.update { it.copy(isFeatured = !it.isFeatured) } }

    fun saveGym() {
        val s = _uiState.value

        val nameRes = GymFormValidator.validateName(s.name)
        val addressRes = GymFormValidator.validateAddress(s.address)
        val descRes = GymFormValidator.validateDescription(s.description)
        val priceRes = GymFormValidator.validateMonthlyPrice(s.monthlyPrice)
        val annualRes = GymFormValidator.validateAnnualPrice(s.annualPrice)
        val feeRes = GymFormValidator.validateJoiningFee(s.joiningFee)
        val ratingRes = GymFormValidator.validateRating(s.rating)
        val emailRes = GymFormValidator.validateEmail(s.email)
        val phoneRes = GymFormValidator.validatePhone(s.phone)

        val hasError = nameRes is ValidationResult.Error ||
                addressRes is ValidationResult.Error ||
                descRes is ValidationResult.Error ||
                priceRes is ValidationResult.Error ||
                annualRes is ValidationResult.Error ||
                feeRes is ValidationResult.Error ||
                ratingRes is ValidationResult.Error ||
                emailRes is ValidationResult.Error ||
                phoneRes is ValidationResult.Error

        if (hasError) {
            _uiState.update {
                it.copy(
                    nameError = (nameRes as? ValidationResult.Error)?.message,
                    addressError = (addressRes as? ValidationResult.Error)?.message,
                    descriptionError = (descRes as? ValidationResult.Error)?.message,
                    monthlyPriceError = (priceRes as? ValidationResult.Error)?.message,
                    annualPriceError = (annualRes as? ValidationResult.Error)?.message,
                    joiningFeeError = (feeRes as? ValidationResult.Error)?.message,
                    ratingError = (ratingRes as? ValidationResult.Error)?.message,
                    emailError = (emailRes as? ValidationResult.Error)?.message,
                    phoneError = (phoneRes as? ValidationResult.Error)?.message,
                    snackbarMessage = "Please correct the highlighted fields."
                )
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val monthly = s.monthlyPrice.toDouble()
            val annual = s.annualPrice.toDoubleOrNull() ?: (monthly * 10)
            val fee = s.joiningFee.toDoubleOrNull() ?: 0.0
            val rat = s.rating.toDoubleOrNull() ?: 4.5

            val gymToSave = Gym(
                id = s.gymId ?: "gym_custom_${UUID.randomUUID()}",
                name = s.name.trim(),
                cityId = s.selectedCity.id,
                cityName = s.selectedCity.name,
                province = s.selectedCity.province,
                address = s.address.trim(),
                description = s.description.trim(),
                monthlyPrice = monthly,
                annualPrice = annual,
                joiningFee = fee,
                rating = rat,
                reviewCount = if (s.isEditing) 150 else 0,
                openingHours = s.openingHours.trim(),
                isOpen24Hours = s.isOpen24Hours,
                hasParking = s.hasParking,
                hasSwimmingPool = s.hasSwimmingPool,
                hasSauna = s.hasSauna,
                hasPersonalTraining = s.hasPersonalTraining,
                hasGroupClasses = s.hasGroupClasses,
                hasWiFi = s.hasWiFi,
                hasShowers = s.hasShowers,
                isWomenOnly = s.isWomenOnly,
                category = s.category,
                imageReference = s.imageReference,
                phone = s.phone.trim(),
                email = s.email.trim(),
                isFeatured = s.isFeatured,
                createdAt = System.currentTimeMillis(),
                updatedAt = System.currentTimeMillis()
            )

            if (s.isEditing) {
                repository.updateGym(gymToSave)
                _uiState.update { it.copy(isLoading = false, isSavedSuccess = true, snackbarMessage = "Gym updated successfully.") }
            } else {
                repository.insertGym(gymToSave)
                _uiState.update { it.copy(isLoading = false, isSavedSuccess = true, snackbarMessage = "Gym added successfully.") }
            }
        }
    }

    fun clearSnackbarMessage() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }
}
