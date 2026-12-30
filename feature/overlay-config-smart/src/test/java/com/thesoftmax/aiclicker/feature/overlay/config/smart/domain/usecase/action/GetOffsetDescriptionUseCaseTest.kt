package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.action

import android.content.Context
import android.os.Build

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.action.position.ConditionTarget
import com.thesoftmax.aiclicker.core.domain.model.action.position.CoordinatesValue
import com.thesoftmax.aiclicker.core.domain.model.action.position.Position
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class GetOffsetDescriptionUseCaseTest {

    private lateinit var context: Context
    private lateinit var useCase: GetOffsetDescriptionUseCase

    @Before
    fun setUp() {
        context = RuntimeEnvironment.getApplication()
        useCase = GetOffsetDescriptionUseCase(context)
    }

    @Test
    fun `missing offset is described as none`() {
        assertEquals(context.getString(R.string.field_click_offset_desc_none), useCase(null))
    }

    @Test
    fun `offset on a condition is described as none`() {
        assertEquals(
            context.getString(R.string.field_click_offset_desc_none),
            useCase(Position.Condition(ConditionTarget.Specific(Identifier(id = 1L)))),
        )
    }

    @Test
    fun `coordinates are described with their literal and counter values`() {
        val offset = Position.Coordinates(x = CoordinatesValue.Literal(-5), y = CoordinatesValue.Counter("dy"))

        assertEquals(context.getString(R.string.field_click_offset_desc, "-5", "{dy}"), useCase(offset))
    }
}
