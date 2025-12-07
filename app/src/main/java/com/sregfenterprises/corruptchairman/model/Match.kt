package com.sregfenterprises.corruptchairman.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "matches")
data class Match(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val homeClubName: String,         // Store name instead of full Club object
    val awayClubName: String,         // Store name instead of full Club object
    val league: String,               // League name for filtering
    val date: String,                 // Match date
    val competitionType: CompetitionType,
    var homeGoals: Int? = null,       // Nullable to show blank initially
    var awayGoals: Int? = null,       // Nullable to show blank initially
    var played: Boolean = false,
    val week: Int = 1                 // Week number of the season
)

enum class CompetitionType {
    LEAGUE,
    CUP,
    PRESEASON,
    POSTSEASON
}
