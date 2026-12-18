package spmc.smpmod.utils

import com.mojang.brigadier.context.CommandContext
import com.mojang.brigadier.suggestion.SuggestionProvider
import com.mojang.brigadier.suggestion.Suggestions
import com.mojang.brigadier.suggestion.SuggestionsBuilder
import net.minecraft.commands.CommandSourceStack
import spmc.smpmod.core.NPCManager
import java.util.concurrent.CompletableFuture

class NPCSuggestionProvider: SuggestionProvider<CommandSourceStack> {
	override fun getSuggestions(context: CommandContext<CommandSourceStack>, builder: SuggestionsBuilder): CompletableFuture<Suggestions> {
		NPCManager.allIds.forEach { builder.suggest(it) }
		return builder.buildFuture()
	}
}

class StreamedSuggestionProvider<T>(val set: Set<T>): SuggestionProvider<CommandSourceStack> {
	override fun getSuggestions(context: CommandContext<CommandSourceStack>, builder: SuggestionsBuilder): CompletableFuture<Suggestions> {
		set.forEach { builder.suggest(it.toString()) }
		return builder.buildFuture()
	}
}
