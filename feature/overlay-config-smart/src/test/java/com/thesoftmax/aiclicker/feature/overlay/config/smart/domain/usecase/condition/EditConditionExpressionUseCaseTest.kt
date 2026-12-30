package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.condition

import com.thesoftmax.aiclicker.core.domain.model.AND
import com.thesoftmax.aiclicker.core.domain.model.OR
import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.condition.ConditionLink
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.IEditionState
import com.thesoftmax.aiclicker.feature.overlay.config.smart.utils.testLinkedCondition

import io.mockk.every
import io.mockk.mockk
import io.mockk.verify

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class EditConditionExpressionUseCaseTest {

    private var conditions: List<Condition>? = null

    private val mockEditionState: IEditionState = mockk(relaxed = true)
    private val mockEditionRepository: EditionRepository = mockk(relaxed = true)

    private lateinit var useCase: EditConditionExpressionUseCase

    @Before
    fun setUp() {
        every { mockEditionRepository.editionState } returns mockEditionState
        every { mockEditionState.getEditedEventConditions<Condition>() } answers { conditions }
        every { mockEditionRepository.updateEditedEventConditions(any()) } answers { conditions = firstArg() }
        useCase = EditConditionExpressionUseCase(mockEditionRepository)
    }

    @Test
    fun `start parentheses are opened before the first condition`() {
        conditions = listOf(testLinkedCondition(1L), testLinkedCondition(2L))

        useCase.setStartParentheses(2)

        assertEquals(ConditionLink(AND, openingParentheses = 2, closingParentheses = 0), links()[0])
        assertEquals(ConditionLink(), links()[1])
    }

    @Test
    fun `end parentheses are closed after the last condition`() {
        conditions = listOf(testLinkedCondition(1L), testLinkedCondition(2L))

        useCase.setEndParentheses(3)

        assertEquals(ConditionLink(), links()[0])
        assertEquals(ConditionLink(AND, openingParentheses = 0, closingParentheses = 3), links()[1])
    }

    @Test
    fun `connector is split between the conditions around it`() {
        conditions = listOf(testLinkedCondition(1L), testLinkedCondition(2L), testLinkedCondition(3L))

        useCase.setConnector(index = 1, closing = 1, operator = OR, opening = 2)

        assertEquals(
            listOf(
                ConditionLink(),
                ConditionLink(AND, openingParentheses = 0, closingParentheses = 1),
                ConditionLink(OR, openingParentheses = 2, closingParentheses = 0),
            ),
            links(),
        )
    }

    @Test
    fun `connector after the last condition is ignored`() {
        conditions = listOf(testLinkedCondition(1L), testLinkedCondition(2L))

        useCase.setConnector(index = 1, closing = 1, operator = OR, opening = 1)

        verify(exactly = 0) { mockEditionRepository.updateEditedEventConditions(any()) }
    }

    @Test
    fun `unchanged links are not updated`() {
        conditions = listOf(testLinkedCondition(1L, opening = 1), testLinkedCondition(2L, closing = 1))

        useCase.setStartParentheses(1)

        verify(exactly = 0) { mockEditionRepository.updateEditedEventConditions(any()) }
    }

    @Test
    fun `nothing is updated without conditions`() {
        conditions = null
        useCase.setStartParentheses(1)

        conditions = emptyList()
        useCase.setEndParentheses(1)

        verify(exactly = 0) { mockEditionRepository.updateEditedEventConditions(any()) }
    }

    @Test
    fun `common operator ignores the first condition`() {
        assertEquals(OR, listOf(testLinkedCondition(1L, AND), testLinkedCondition(2L, OR)).getCommonOperator())
        assertNull(
            listOf(testLinkedCondition(1L), testLinkedCondition(2L, OR), testLinkedCondition(3L, AND))
                .getCommonOperator()
        )
    }

    @Test
    fun `common operator of a single condition is the one stored on it`() {
        assertEquals(OR, listOf(testLinkedCondition(1L, OR)).getCommonOperator())
        assertEquals(AND, emptyList<Condition>().getCommonOperator())
    }

    private fun links(): List<ConditionLink> =
        conditions!!.map { it.link }
}
