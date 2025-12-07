package com.sregfenterprises.corruptchairman.model

import kotlin.random.Random

object MatchSimulator {

    /**
     * Simulate a single match with random goals for now.
     * Can be upgraded later with home advantage, team strength, etc.
     */
    fun simulateMatch(match: Match, maxGoals: Int = 5): Match {
        if (match.played) return match

        var homeGoals = Random.nextInt(0, maxGoals + 1)
        var awayGoals = Random.nextInt(0, maxGoals + 1)

        return match.apply {
            this.homeGoals = homeGoals
            this.awayGoals = awayGoals
            this.played = true
        }
    }

    /**
     * Simulate all unplayed matches in a list
     */
    fun simulateMatches(fixtures: List<Match>, maxGoals: Int = 5): List<Match> {
        return fixtures.map { simulateMatch(it, maxGoals) }
    }
}
