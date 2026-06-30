package com.pmschemes.di

import com.pmschemes.data.repository.ChallengeRepositoryImpl
import com.pmschemes.data.repository.GameRepositoryImpl
import com.pmschemes.data.repository.PreferencesRepositoryImpl
import com.pmschemes.data.repository.ProgressionRepositoryImpl
import com.pmschemes.domain.repository.ChallengeRepository
import com.pmschemes.domain.repository.GameRepository
import com.pmschemes.domain.repository.PreferencesRepository
import com.pmschemes.domain.repository.ProgressionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindGameRepository(impl: GameRepositoryImpl): GameRepository
    @Binds @Singleton abstract fun bindChallengeRepository(impl: ChallengeRepositoryImpl): ChallengeRepository
    @Binds @Singleton abstract fun bindProgressionRepository(impl: ProgressionRepositoryImpl): ProgressionRepository
    @Binds @Singleton abstract fun bindPreferencesRepository(impl: PreferencesRepositoryImpl): PreferencesRepository
}
