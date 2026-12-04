package com.gymfinder.canada

import com.gymfinder.canada.viewmodel.CompareUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CompareLogicTest {

    @Test
    fun addSlot1_succeeds() {
        var state = CompareUiState()
        val gymId = "gym_1"

        state = state.copy(slot1Id = gymId)
        assertEquals(gymId, state.slot1Id)
        assertNull(state.slot2Id)
    }

    @Test
    fun addDuplicateGym_fails() {
        val gymId = "gym_1"
        val state = CompareUiState(slot1Id = gymId)

        val isDuplicate = (state.slot1Id == gymId || state.slot2Id == gymId)
        assertTrue(isDuplicate)
    }

    @Test
    fun addTwoDistinctGyms_bothSlotsOccupied() {
        val state = CompareUiState(slot1Id = "gym_1", slot2Id = "gym_2")

        assertEquals("gym_1", state.slot1Id)
        assertEquals("gym_2", state.slot2Id)
        assertTrue(state.slot1Id != null && state.slot2Id != null)
    }

    @Test
    fun removeSlot1_clearsSlot1() {
        val state = CompareUiState(slot1Id = "gym_1", slot2Id = "gym_2")
        val updated = state.copy(slot1Id = null, slot1Gym = null)

        assertNull(updated.slot1Id)
        assertEquals("gym_2", updated.slot2Id)
    }
}
