// commands/CommandRepository.kt
package com.devhub.commands

import android.content.Context
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton
import dagger.hilt.android.qualifiers.ApplicationContext

@Singleton
class CommandRepository @Inject constructor(@ApplicationContext private val context: Context) {

    private val json = Json { ignoreUnknownKeys = true }
    private var cache: List<Command>? = null

    fun getAll(): List<Command> {
        if (cache != null) return cache!!
        val raw = context.assets.open("commands.json")
            .bufferedReader()
            .readText()
        cache = json.decodeFromString<CommandConfig>(raw).commands
        return cache!!
    }

    fun findById(id: String): Command? = getAll().find { it.id == id }

    /** Force reload — useful when editing commands.json at runtime */
    fun invalidate() { cache = null }
}