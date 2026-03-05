package br.edu.ifsp.scl.sc3045366.trucoscoreboard

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import br.edu.ifsp.scl.sc3045366.trucoscoreboard.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val amb: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    private var scoreA = 0
    private var scoreB = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(amb.root)

        with(amb) {
            add1ABt.setOnClickListener { updateScore("A", 1) }
            add3ABt.setOnClickListener { updateScore("A", 3) }

            add1BBt.setOnClickListener { updateScore("B", 1) }
            add3BBt.setOnClickListener { updateScore("B", 3) }

            resetBt.setOnClickListener {
                scoreA = 0
                scoreB = 0
                scoreATv.text = getString(R.string.score_initial)
                scoreBTv.text = getString(R.string.score_initial)
                statusTv.text = getString(R.string.status_initial)
                setControlsEnabled(true)
            }
        }
    }

    private fun updateScore(team: String, points: Int) {
        if (team == "A") {
            scoreA += points
            amb.scoreATv.text = scoreA.toString()
            checkGameStatus(scoreA, getString(R.string.team_a))
        } else {
            scoreB += points
            amb.scoreBTv.text = scoreB.toString()
            checkGameStatus(scoreB, getString(R.string.team_b))
        }
    }

    private fun checkGameStatus(currentScore: Int, teamName: String) {
        if (currentScore == 11) {
            amb.statusTv.text = getString(R.string.hand_of_11, teamName)
        }
        else if (currentScore >= 12) {
            amb.statusTv.text = getString(R.string.winner, teamName)
            setControlsEnabled(false)
        }
    }

    private fun setControlsEnabled(enabled: Boolean) {
        val visibility = if (enabled) View.VISIBLE else View.GONE
        amb.add1ABt.visibility = visibility
        amb.add3ABt.visibility = visibility
        amb.add1BBt.visibility = visibility
        amb.add3BBt.visibility = visibility
    }
}