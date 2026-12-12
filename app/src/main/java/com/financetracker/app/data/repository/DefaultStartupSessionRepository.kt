package com.financetracker.app.data.repository

import com.financetracker.app.domain.model.AuthStatus
import com.financetracker.app.domain.repository.StartupSessionRepository

/**
 * Default local implementation that evaluates startup auth readiness immediately
 * without imposing any artificial display delay.
 */
class DefaultStartupSessionRepository(
    private val isSignedInProvider: () -> Boolean = { false }
) : StartupSessionRepository {
    override suspend fun resolveAuthStatus(): AuthStatus {
        return if (isSignedInProvider()) {
            AuthStatus.Authenticated
        } else {
            AuthStatus.Unauthenticated
        }
    }
}
