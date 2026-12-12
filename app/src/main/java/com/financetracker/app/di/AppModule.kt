package com.financetracker.app.di

import com.financetracker.app.data.repository.DefaultStartupSessionRepository
import com.financetracker.app.domain.repository.StartupSessionRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Provides Clean Architecture repository bindings via Hilt.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideStartupSessionRepository(): StartupSessionRepository {
        return DefaultStartupSessionRepository()
    }
}
