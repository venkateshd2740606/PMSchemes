package com.pmschemes.domain.repository

import com.pmschemes.domain.model.Achievement
import com.pmschemes.domain.model.ChallengeRecord
import com.pmschemes.domain.model.ChallengeType
import com.pmschemes.domain.model.PMSchemesGame
import com.pmschemes.domain.model.PMSchemesLevel
import com.pmschemes.domain.model.Difficulty
import com.pmschemes.domain.model.EconomyState
import com.pmschemes.domain.model.PuzzleProfile
import com.pmschemes.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): PMSchemesGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): PMSchemesGame
    suspend fun createTutorialGame(tutorialIndex: Int): PMSchemesGame?
    suspend fun createEndlessGame(wave: Int): PMSchemesGame
    suspend fun saveGame(game: PMSchemesGame): Long
    suspend fun getGame(gameId: Long): PMSchemesGame?
    suspend fun getInProgressGame(): PMSchemesGame?
    fun observeInProgressGame(): Flow<PMSchemesGame?>
    suspend fun completeGame(game: PMSchemesGame): PMSchemesGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): PMSchemesLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): PMSchemesGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: PMSchemesGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: PMSchemesGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.pmschemes.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.pmschemes.domain.model.UserPreferences) -> com.pmschemes.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
