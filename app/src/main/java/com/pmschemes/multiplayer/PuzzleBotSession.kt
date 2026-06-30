package com.pmschemes.multiplayer

import com.pmschemes.domain.model.PMSchemesGame
import com.pmschemes.domain.model.Difficulty
import com.pmschemes.domain.model.MultiplayerMode
import com.pmschemes.domain.model.MultiplayerSession
import com.pmschemes.engine.PMSchemesEngine
import com.pmschemes.engine.PMSchemesGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: PMSchemesGame? = null
    private var botGame: PMSchemesGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = PMSchemesGenerator.generate(seed, 1, difficulty)
        val game = PMSchemesEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): PMSchemesGame? = playerGame

    fun applyPlayerTubeClick(tubeId: Int): PMSchemesGame? {
        val game = playerGame ?: return null
        val updated = PMSchemesEngine.onTubeSelected(game, tubeId)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): PMSchemesGame? {
        val game = botGame ?: return null
        val hint = PMSchemesEngine.getHintMove(game) ?: return game
        var updated = PMSchemesEngine.onTubeSelected(game, hint.first)
        if (updated.selectedTubeId != null) {
            updated = PMSchemesEngine.onTubeSelected(updated, hint.second)
        }
        playerGame = updated
        botGame = updated
        val session = _session.value
        if (session != null) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + if (updated.isCompleted) 1 else 0,
                activePlayerName = playerName
            )
        }
        return updated
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = PMSchemesGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = PMSchemesEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun isBotThinking(): Boolean = false

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
