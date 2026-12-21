package spmc.smpmod.utils

import net.minecraft.commands.suggestions.SuggestionContext
import net.minecraft.commands.suggestions.SuggestionProviders
import spmc.smpmod.core.NPCManager

object CustomSuggestionProviders {
	var NPC_SUGGESTION = SuggestionProviders.serverOnly { _, _, builder -> SuggestionContext.suggest(NPCManager.allIds, builder) }
	fun <T> getStreamedSuggestion(set: Set<T>) = SuggestionProviders.serverOnly { _, _, builder -> SuggestionContext.suggest(set.map { toString() }, builder) }
}
