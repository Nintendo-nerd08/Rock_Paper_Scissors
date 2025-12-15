package com.example.rockpaperscissors

/*
 ============================================
  Rock–Paper–Scissors – Student Version
 ============================================

 Your goals:

 • Read each  comment and fill in the arguments or logic.
 • Keep the structure (which composables are used and how they are nested) the same.
 • Focus on:
     - Completing the RpsState data class
     - Wiring up the UI arguments
     - Implementing the game-logic functions at the bottom
*/

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RpsApp()
        }
    }
}

@Composable
fun RpsApp() {
    // Basic app scaffold is already done for you.
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            RpsGame()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RpsAppPreview() {
    RpsApp()
}

// --- Data Model ---

// All possible choices in Rock–Paper–Scissors.
enum class Choice {
    ROCK, PAPER, SCISSORS
}

// Possible round outcomes.
enum class RoundResult {
    PLAYER_WIN, COMPUTER_WIN, DRAW
}

// Implement the RpsState data class with these properties:

data class RpsState(
    val playerScore: Int = 0, //playerScore: Int, default value 0
    val computerScore: Int = 0, // computerScore: Int, default value 0
    val lastPlayerChoice: Choice? = null, // lastPlayerChoice: Choice?, default value null
    val lastComputerChoice: Choice? = null, // lastComputerChoice: Choice?, default value nul
    val lastResult: RoundResult? = null  // lastResult: RoundResult?, default value null
)

// --- UI ---

@Composable
fun RpsGame() {
    var state by remember { mutableStateOf(RpsState()) } //  Create a mutable state variable named "state" of type RpsState.
    //       It should be remembered across recompositions using remember + mutableStateOf.
    //       This will store all current game information (scores, last choices, etc.).

        val statusText = when (state.lastResult){
            RoundResult.PLAYER_WIN -> "You won the last round! 🎉"
            RoundResult.COMPUTER_WIN -> "Computer won the last round! 🤖"
            RoundResult.DRAW ->  "Last round was a draw. 😐"
            null -> "Choose Rock, Paper, or Scissors to start!"
        }
    // Create a String named "statusText" describing the last round.
    //       It should depend on state.lastResult:
    //         • If PLAYER_WIN  → "You won the last round! 🎉"
    //         • If COMPUTER_WIN → "Computer won the last round! 🤖"
    //         • If DRAW        → "Last round was a draw. 😐"
    //         • If null        → "Choose Rock, Paper, or Scissors to start!"
    //       A when-expression on state.lastResult is a good way to do this.

    Box(
        modifier = Modifier.fillMaxSize(), // Make this Box fill the whole screen and use a dark background color.
        contentAlignment = Alignment.Center // Keep the Column centered inside the Box.
    ) {
        Column(
            modifier = Modifier.padding(), //  Make this Column as wide as the screen and add some padding around it
            horizontalAlignment = Alignment.CenterHorizontally //  Center the children of this Column horizontally.

        ) {

            Text(
                text = "Rock - Paper - Scissor", // Set the title text to something like "Rock – Paper – Scissors".
                color = Color.White, // Use a white color for the text.
                fontSize = 28.sp, // Use a large font size (around 28.sp).
                fontWeight = FontWeight.Bold,//Use a bold font weight for the title.
                modifier = Modifier.padding(3.dp) // Add some space below the title (bottom padding).
            )


            Text(
                text = "who won the last round or what to do next", // Status Text (who won last round or what to do next), // Display the statusText string you computed above.
                color = Color.White, //  Use white text here.
                fontSize = 18.sp, //  Use a medium font size (around 18.sp).
                modifier = Modifier.padding(3.dp) // Add some bottom padding to separate it from the next section.
            )

            // Display last choices
            LastChoicesDisplay(
                playerChoice = state.lastPlayerChoice, //  Pass the last player choice from the current state.
                computerChoice = state.lastComputerChoice // Pass the last computer choice from the current state.
            )

            Spacer(
                // TODO: Add some vertical space between the choices display and the buttons
                //       (for example, a fixed height).
                modifier = Modifier
            )

            // Buttons for Rock / Paper / Scissors
            ChoiceButtons(
                onChoiceSelected = { choice ->
                    // TODO: When a button is clicked:
                    //       • Use handlePlayerChoice to calculate a new RpsState
                    //         based on the current state and the chosen value.
                    //       • Store that new RpsState back into your "state" variable.
                }
            )

            Spacer(
                // TODO: Add more vertical space between the buttons and the scoreboard.
                modifier = Modifier
            )

            // Scoreboard
            ScoreBoard(
                playerScore = state.playerScore, // Pass the player's score from the state.
                computerScore = state.computerScore // Pass the computer's score from the state.

            )

            Spacer(
                // TODO: Add a small vertical gap before the reset button.
                modifier = Modifier
            )

            // Reset button
            Button(
                onClick = {
                    // TODO: Reset the game by assigning a brand new RpsState()
                    //       to your "state" variable. This should clear scores
                    //       and last-round information.
                }
            ) {
                Text(
                    // TODO: Give this button a label, for example: "Reset Scores".
                )
            }
        }
    }
}

@Composable
fun LastChoicesDisplay(
    playerChoice: Choice?,
    computerChoice: Choice?
) {
    // TODO: Build two strings using choiceLabel():
    //       • playerText should look like: "You: " followed by the label for playerChoice.
    //       • computerText should look like: "Computer: " followed by the label for computerChoice.
    val playerText = ""   // TODO: Replace with the correct string using choiceLabel(playerChoice).
    val computerText =
        "" // TODO: Replace with the correct string using choiceLabel(computerChoice).

    Column(
        // TODO: Keep both texts centered horizontally inside this Column.
    ) {
        Text(
            text = playerText, //  Display playerText here.
            color = Color.White, //  Use a white text color.
            fontSize = 16.sp //  Use a reasonable font size (around 16.sp).
        )
        Text(
            text = computerText, //Display computerText here.
            color = Color.White, //  Use a white text color.
            fontSize = 16.sp // Use a similar font size to the one above.

        )
    }
}

@Composable
fun ChoiceButtons(
    onChoiceSelected: (Choice) -> Unit
) {
    Column(
        // TODO: Center the Row of buttons horizontally.
    ) {
        Row(
            // TODO: Add some horizontal spacing between the three buttons
            //       using an appropriate Arrangement value.
        ) {
            // Rock button
            Button(
                onClick = {
                    // TODO: When this button is tapped, call onChoiceSelected
                    //       with the ROCK value.
                }
            ) {
                Text(
                    // TODO: Give this button a label, e.g. "🪨 Rock".
                )
            }

            // Paper button
            Button(
                onClick = {
                    // TODO: When this button is tapped, call onChoiceSelected
                    //       with the PAPER value.
                }
            ) {
                Text(
                    // TODO: Give this button a label, e.g. "📄 Paper".
                )
            }

            // Scissors button
            Button(
                onClick = {
                    // TODO: When this button is tapped, call onChoiceSelected
                    //       with the SCISSORS value.
                }
            ) {
                Text(
                    // TODO: Give this button a label, e.g. "✂️ Scissors".
                )
            }
        }
    }
}

@Composable
fun ScoreBoard(
    playerScore: Int,
    computerScore: Int
) {
    Row(
        // TODO: Add a little top padding above the scores so they don’t touch
        //       the elements above them.
        modifier = Modifier,
        // TODO: Add horizontal spacing between the “player” column and “computer” column.
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                // TODO: Label this column, e.g. "Your Score".
                // TODO: Use white text with a smaller size (around 16.sp).
            )
            Text(
                // TODO: Display the player's score value here (convert playerScore to a String).
                // TODO: Use white text with a larger size (around 22.sp).
                // TODO: Use a bold font weight to emphasize the score.
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                // TODO: Label this column, e.g. "Computer Score".
                // TODO: Use white text with a smaller size (around 16.sp).
            )
            Text(
                // TODO: Display the computer's score value here (convert computerScore to a String).
                // TODO: Use white text with a larger size (around 22.sp).
                // TODO: Use a bold font weight here as well.
            )
        }
    }
}

// Helper for nice display text.
fun choiceLabel(choice: Choice?): String =
    when (choice) {
        Choice.ROCK -> "Rock 🪨"
        Choice.PAPER -> "Paper 📄"
        Choice.SCISSORS -> "Scissors ✂️"
        null -> "—"
    }

// --- Game Logic ---

/**
 * Main entry point for a player's move:
 * - oldState is the current game state.
 * - playerChoice is what the human just selected.
 *
 * TODO: Implement the round flow:
 *   • Generate the computer's move by calling randomComputerChoice().
 *   • Determine who won by calling determineRoundResult(playerChoice, computerChoice).
 *   • Start from oldState and compute updated scores:
 *       - If the player wins, increase the player's score by 1.
 *       - If the computer wins, increase the computer's score by 1.
 *       - If it's a draw, leave both scores as they are.
 *   • Return a NEW RpsState based on oldState, but with:
 *       - updated scores
 *       - lastPlayerChoice set to playerChoice
 *       - lastComputerChoice set to the computer's choice
 *       - lastResult set to the result of the round
 */
fun handlePlayerChoice(oldState: RpsState, playerChoice: Choice): RpsState {
    // TODO: Replace this placeholder implementation with your full logic.
    //       For now, the state is unchanged so the app compiles.
    return oldState
}

/**
 * Returns a random choice for the computer.
 *
 * TODO: Implement this function so it randomly returns ROCK, PAPER, or SCISSORS.
 *       A common approach is:
 *         • Get all possible va*