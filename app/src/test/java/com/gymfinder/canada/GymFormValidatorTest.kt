package com.gymfinder.canada

import com.gymfinder.canada.domain.validation.GymFormValidator
import com.gymfinder.canada.domain.validation.ValidationResult
import org.junit.Assert.assertTrue
import org.junit.Test

class GymFormValidatorTest {

    @Test
    fun validateName_emptyName_returnsError() {
        val result = GymFormValidator.validateName("   ")
        assertTrue(result is ValidationResult.Error)
    }

    @Test
    fun validateName_validName_returnsSuccess() {
        val result = GymFormValidator.validateName("IronPeak Fitness")
        assertTrue(result is ValidationResult.Success)
    }

    @Test
    fun validateMonthlyPrice_negativeOrZero_returnsError() {
        val resZero = GymFormValidator.validateMonthlyPrice("0")
        val resNeg = GymFormValidator.validateMonthlyPrice("-15.00")
        val resInvalid = GymFormValidator.validateMonthlyPrice("abc")

        assertTrue(resZero is ValidationResult.Error)
        assertTrue(resNeg is ValidationResult.Error)
        assertTrue(resInvalid is ValidationResult.Error)
    }

    @Test
    fun validateMonthlyPrice_validPositive_returnsSuccess() {
        val result = GymFormValidator.validateMonthlyPrice("39.99")
        assertTrue(result is ValidationResult.Success)
    }

    @Test
    fun validateRating_outOfRange_returnsError() {
        val resNeg = GymFormValidator.validateRating("-1.0")
        val resOver = GymFormValidator.validateRating("5.5")

        assertTrue(resNeg is ValidationResult.Error)
        assertTrue(resOver is ValidationResult.Error)
    }

    @Test
    fun validateRating_valid_returnsSuccess() {
        val result = GymFormValidator.validateRating("4.8")
        assertTrue(result is ValidationResult.Success)
    }
}
