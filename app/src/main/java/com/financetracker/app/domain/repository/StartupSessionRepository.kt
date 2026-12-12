package com.financetracker.app.domain.repository

import com.financetracker.app.domain.model.AuthStatus

/**
 * Abstraction for resolving startup session readiness without coupling UI to data sources.
 */
interface StartupSessionRepository {
    suspend fun resolveAuthStatus(): AuthStatus
}
