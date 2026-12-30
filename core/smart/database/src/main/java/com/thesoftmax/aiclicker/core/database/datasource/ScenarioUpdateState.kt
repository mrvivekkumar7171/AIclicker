package com.thesoftmax.aiclicker.core.database.datasource

import com.thesoftmax.aiclicker.core.base.identifier.Identifier

internal class ScenarioUpdateState {

    /** Keep track of the event groups identifiers (DomainId to DatabaseId]. */
    private val eventGroupsDomainToDbIdMap = mutableMapOf<Long, Long>()
    /** Keep track of the events identifiers (DomainId to DatabaseId]. */
    private val eventsDomainToDbIdMap = mutableMapOf<Long, Long>()
    /** Keep track of the conditions identifiers (DomainId to DatabaseId]. */
    private val conditionsDomainToDbIdMap = mutableMapOf<Long, Long>()
    /** Keep track of the actions identifiers (DomainId to DatabaseId]. */
    private val actionsDomainToDbIdMap = mutableMapOf<Long, Long>()

    fun initUpdateState() {
        eventGroupsDomainToDbIdMap.clear()
        eventsDomainToDbIdMap.clear()
        conditionsDomainToDbIdMap.clear()
        actionsDomainToDbIdMap.clear()
    }

    fun addEventGroupIdMapping(domainId: Long, dbId: Long) {
        eventGroupsDomainToDbIdMap[domainId] = dbId
    }

    fun getEventGroupDbId(identifier: Identifier?): Long = when {
        identifier != null && identifier.tempId == null && identifier.databaseId != 0L -> identifier.databaseId
        identifier != null -> eventGroupsDomainToDbIdMap[identifier.tempId]
            ?: throw IllegalStateException("Identifier is not found in event group map for $identifier")
        else -> throw IllegalStateException("Database id can't be found for null event group identifier")
    }

    fun addEventIdMapping(domainId: Long, dbId: Long) {
        eventsDomainToDbIdMap[domainId] = dbId
    }

    fun getEventDbId(identifier: Identifier?): Long = when {
        identifier != null && identifier.tempId == null && identifier.databaseId != 0L -> identifier.databaseId
        identifier != null -> eventsDomainToDbIdMap[identifier.tempId] ?: throw IllegalStateException("Identifier is not found in event map for $identifier")
        else -> throw IllegalStateException("Event database id can't be found")
    }

    fun addConditionIdMapping(domainId: Long, dbId: Long) {
        conditionsDomainToDbIdMap[domainId] = dbId
    }

    fun getConditionDbId(identifier: Identifier?): Long = when {
        identifier != null && identifier.tempId == null && identifier.databaseId != 0L -> identifier.databaseId
        identifier != null -> conditionsDomainToDbIdMap[identifier.tempId]
            ?: throw IllegalStateException("Identifier is not found in condition map for $identifier")
        else -> throw IllegalStateException("Database id can't be found for null condition identifier")
    }

    fun addActionIdMapping(domainId: Long, dbId: Long) {
        actionsDomainToDbIdMap[domainId] = dbId
    }

    fun getActionDbId(identifier: Identifier?): Long = when {
        identifier != null && identifier.tempId == null && identifier.databaseId != 0L -> identifier.databaseId
        identifier != null -> actionsDomainToDbIdMap[identifier.tempId]
            ?: throw IllegalStateException("Identifier is not found in action map for $identifier")
        else -> throw IllegalStateException("Database id can't be found for null action identifier")
    }
}