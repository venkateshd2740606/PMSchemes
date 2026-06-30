package com.pmschemes.di

import android.content.Context
import androidx.room.Room
import com.pmschemes.data.local.database.PMSchemesDatabase
import com.pmschemes.data.local.database.dao.AchievementDao
import com.pmschemes.data.local.database.dao.ChallengeDao
import com.pmschemes.data.local.database.dao.EconomyDao
import com.pmschemes.data.local.database.dao.GameDao
import com.pmschemes.data.local.database.dao.ProfileDao
import com.pmschemes.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): PMSchemesDatabase =
        Room.databaseBuilder(context, PMSchemesDatabase::class.java, "pmschemes.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: PMSchemesDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: PMSchemesDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: PMSchemesDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: PMSchemesDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: PMSchemesDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: PMSchemesDatabase): ProfileDao = db.profileDao()
}
