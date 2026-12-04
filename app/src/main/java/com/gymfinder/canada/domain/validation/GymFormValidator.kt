package com.gymfinder.canada.domain.validation

import android.util.Patterns

object GymFormValidator {

    fun validateName(name: String): ValidationResult {
        if (name.isBlank()) {
            return ValidationResult.Error("Gym name is required.")
        }
        return ValidationResult.Success
    }

    fun validateAddress(address: String): ValidationResult {
        if (address.isBlank()) {
            return ValidationResult.Error("Address is required.")
        }
        return ValidationResult.Success
    }

    fun validateDescription(description: String): ValidationResult {
        if (description.isBlank()) {
            return ValidationResult.Error("Description is required.")
        }
        return ValidationResult.Success
    }

    fun validateMonthlyPrice(monthlyPriceStr: String): ValidationResult {
        val price = monthlyPriceStr.toDoubleOrNull()
        if (price == null) {
            return ValidationResult.Error("Monthly price must be a valid number.")
        }
        if (price <= 0.0) {
            return ValidationResult.Error("Monthly price must be greater than $0.")
        }
        return ValidationResult.Success
    }

    fun validateAnnualPrice(annualPriceStr: String): ValidationResult {
        if (annualPriceStr.isBlank()) return ValidationResult.Success
        val price = annualPriceStr.toDoubleOrNull()
        if (price == null || price < 0.0) {
            return ValidationResult.Error("Annual price cannot be negative.")
        }
        return ValidationResult.Success
    }

    fun validateJoiningFee(joiningFeeStr: String): ValidationResult {
        if (joiningFeeStr.isBlank()) return ValidationResult.Success
        val fee = joiningFeeStr.toDoubleOrNull()
        if (fee == null || fee < 0.0) {
            return ValidationResult.Error("Joining fee cannot be negative.")
        }
        return ValidationResult.Success
    }

    fun validateRating(ratingStr: String): ValidationResult {
        val rating = ratingStr.toDoubleOrNull()
        if (rating == null || rating < 0.0 || rating > 5.0) {
            return ValidationResult.Error("Rating must be a number between 0 and 5.")
        }
        return ValidationResult.Success
    }

    fun validateEmail(email: String): ValidationResult {
        if (email.isBlank()) return ValidationResult.Success
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            return ValidationResult.Error("Please enter a valid email address.")
        }
        return ValidationResult.Success
    }

    fun validatePhone(phone: String): ValidationResult {
        if (phone.isBlank()) return ValidationResult.Success
        if (phone.length < 7) {
            return ValidationResult.Error("Please enter a valid phone number.")
        }
        return ValidationResult.Success
    }
}
