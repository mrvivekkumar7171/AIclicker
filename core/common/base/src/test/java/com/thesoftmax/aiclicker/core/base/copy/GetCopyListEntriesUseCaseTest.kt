package com.thesoftmax.aiclicker.core.base.copy

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetCopyListEntriesUseCaseTest {

    private val useCase = GetCopyListEntriesUseCase()

    @Test
    fun `no sections gives no entries`() {
        assertTrue(useCase(sections = emptyList<CopySection<String>>(), query = "", nameOf = { it }).isEmpty())
    }

    @Test
    fun `sections are listed with their header, keeping the items order`() {
        val entries = useCase(
            sections = listOf(CopySection(HEADER_1, listOf("b", "a")), CopySection(HEADER_2, listOf("c"))),
            query = "",
            nameOf = { it },
        )

        assertEquals(
            listOf(
                CopyListEntry.Header(HEADER_1),
                CopyListEntry.Item("b"),
                CopyListEntry.Item("a"),
                CopyListEntry.Header(HEADER_2),
                CopyListEntry.Item("c"),
            ),
            entries,
        )
    }

    @Test
    fun `empty sections are not listed`() {
        val entries = useCase(
            sections = listOf(CopySection(HEADER_1, emptyList()), CopySection(HEADER_2, listOf("a"))),
            query = "",
            nameOf = { it },
        )

        assertEquals(listOf(CopyListEntry.Header(HEADER_2), CopyListEntry.Item("a")), entries)
    }

    @Test
    fun `query lists the matching items of all sections, ignoring the case, without headers`() {
        val entries = useCase(
            sections = listOf(
                CopySection(HEADER_1, listOf("Click ad", "Wait")),
                CopySection(HEADER_2, listOf("Ad skip"))
            ),
            query = "ad",
            nameOf = { it },
        )

        assertEquals(listOf(CopyListEntry.Item("Click ad"), CopyListEntry.Item("Ad skip")), entries)
    }

    @Test
    fun `query is matched against the provided name`() {
        val entries = useCase(
            sections = listOf(CopySection(HEADER_1, listOf(1, 2))),
            query = "two",
            nameOf = { item -> if (item == 2) "two" else "one" },
        )

        assertEquals(listOf(CopyListEntry.Item(2)), entries)
    }

    @Test
    fun `query without matches gives no entries`() {
        val entries = useCase(sections = listOf(CopySection(HEADER_1, listOf("a"))), query = "z", nameOf = { it })

        assertTrue(entries.isEmpty())
    }

    @Test
    fun `all items are the items of each section, in order`() {
        assertEquals(
            listOf("b", "a", "c"),
            listOf(CopySection(HEADER_1, listOf("b", "a")), CopySection(HEADER_2, listOf("c"))).allItems(),
        )
    }
}

private const val HEADER_1 = 1
private const val HEADER_2 = 2
