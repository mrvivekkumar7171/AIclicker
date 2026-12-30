package com.thesoftmax.aiclicker.feature.overlay.config.dumb.domain.usecase

import android.content.Context
import android.os.Build

import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.R
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.domain.DumbEditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.testDumbClick
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.testDumbPause
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.testDumbScenario
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.copy.toDumbActionDetails

import io.mockk.every
import io.mockk.mockk

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class GetEditedDumbActionsDetailsUseCaseTest {

    private val editedDumbScenario = MutableStateFlow<DumbScenario?>(null)
    private val mockDumbEditionRepository: DumbEditionRepository = mockk {
        every { editedDumbScenario } returns this@GetEditedDumbActionsDetailsUseCaseTest.editedDumbScenario
    }

    private lateinit var context: Context
    private lateinit var useCase: GetEditedDumbActionsDetailsUseCase

    @Before
    fun setUp() {
        context = RuntimeEnvironment.getApplication()
        useCase = GetEditedDumbActionsDetailsUseCase(context, mockDumbEditionRepository)
    }

    @Test
    fun noEditedScenario_returnsNull() = runTest {
        assertNull(useCase(withPositions = true).first())
    }

    @Test
    fun editedScenario_returnsActionsDetailsInOrder() = runTest {
        val actions = listOf(testDumbPause(id = 1L), testDumbClick(id = 2L))
        editedDumbScenario.value = testDumbScenario(actions = actions)

        assertEquals(
            actions.map { it.toDumbActionDetails(context, withPositions = true) },
            useCase(withPositions = true).first(),
        )
    }

    @Test
    fun withPositions_clickDetailsContainsPosition() = runTest {
        editedDumbScenario.value = testDumbScenario(actions = listOf(testDumbClick()))

        val withPositions = useCase(withPositions = true).first()!!.single().detailsText
        val withoutPositions = useCase(withPositions = false).first()!!.single().detailsText

        assertTrue(withPositions.contains("[0, 0]"))
        assertEquals(context.getString(R.string.item_desc_dumb_action_duration, "50ms"), withoutPositions)
    }

    @Test
    fun invalidAction_detailsInError() = runTest {
        editedDumbScenario.value = testDumbScenario(actions = listOf(testDumbClick(name = "")))

        val details = useCase(withPositions = true).first()!!.single()

        assertTrue(details.haveError)
        assertEquals(context.getString(R.string.item_error_action_invalid_generic), details.detailsText)
    }
}
