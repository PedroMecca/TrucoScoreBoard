package br.edu.ifsp.scl.sc303500x.trucoscoreboard

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        private const val PONTUACAO_MAXIMA = 12
        private const val MAO_DE_ONZE = 11
    }

    private var pontosEquipeA = 0
    private var pontosEquipeB = 0
    private var jogoFinalizado = false

    private lateinit var tvPontosEquipeA: TextView
    private lateinit var tvPontosEquipeB: TextView
    private lateinit var tvAvisoMaoDeOnze: TextView
    private lateinit var tvVencedor: TextView

    private lateinit var btnMais1EquipeA: Button
    private lateinit var btnMais3EquipeA: Button
    private lateinit var btnMais1EquipeB: Button
    private lateinit var btnMais3EquipeB: Button
    private lateinit var btnReiniciar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        inicializarViews()
        configurarListeners()
        atualizarUI()
    }

    private fun inicializarViews() {
        tvPontosEquipeA = findViewById(R.id.tvPontosEquipeA)
        tvPontosEquipeB = findViewById(R.id.tvPontosEquipeB)
        tvAvisoMaoDeOnze = findViewById(R.id.tvAvisoMaoDeOnze)
        tvVencedor = findViewById(R.id.tvVencedor)

        btnMais1EquipeA = findViewById(R.id.btnMais1EquipeA)
        btnMais3EquipeA = findViewById(R.id.btnMais3EquipeA)
        btnMais1EquipeB = findViewById(R.id.btnMais1EquipeB)
        btnMais3EquipeB = findViewById(R.id.btnMais3EquipeB)
        btnReiniciar = findViewById(R.id.btnReiniciar)
    }

    private fun configurarListeners() {
        btnMais1EquipeA.setOnClickListener { adicionarPontos(equipe = 'A', pontos = 1) }
        btnMais3EquipeA.setOnClickListener { adicionarPontos(equipe = 'A', pontos = 3) }
        btnMais1EquipeB.setOnClickListener { adicionarPontos(equipe = 'B', pontos = 1) }
        btnMais3EquipeB.setOnClickListener { adicionarPontos(equipe = 'B', pontos = 3) }
        btnReiniciar.setOnClickListener { reiniciarPartida() }
    }

    private fun adicionarPontos(equipe: Char, pontos: Int) {
        if (jogoFinalizado) return

        if (equipe == 'A') {
            pontosEquipeA = (pontosEquipeA + pontos).coerceAtMost(PONTUACAO_MAXIMA)
        } else {
            pontosEquipeB = (pontosEquipeB + pontos).coerceAtMost(PONTUACAO_MAXIMA)
        }

        atualizarUI()
        verificarMaoDeOnze()
        verificarFimDeJogo()
    }

    private fun verificarMaoDeOnze() {
        val equipeAEmMaoDeOnze = pontosEquipeA == MAO_DE_ONZE
        val equipeBEmMaoDeOnze = pontosEquipeB == MAO_DE_ONZE

        when {
            equipeAEmMaoDeOnze && equipeBEmMaoDeOnze -> {
                tvAvisoMaoDeOnze.text = "Mão de 11 para as duas equipes!"
                tvAvisoMaoDeOnze.visibility = TextView.VISIBLE
            }
            equipeAEmMaoDeOnze -> {
                tvAvisoMaoDeOnze.text = "Equipe A entrou na mão de 11!"
                tvAvisoMaoDeOnze.visibility = TextView.VISIBLE
            }
            equipeBEmMaoDeOnze -> {
                tvAvisoMaoDeOnze.text = "Equipe B entrou na mão de 11!"
                tvAvisoMaoDeOnze.visibility = TextView.VISIBLE
            }
            else -> {
                tvAvisoMaoDeOnze.visibility = TextView.INVISIBLE
            }
        }
    }

    private fun verificarFimDeJogo() {
        if (pontosEquipeA >= PONTUACAO_MAXIMA || pontosEquipeB >= PONTUACAO_MAXIMA) {
            jogoFinalizado = true

            val nomeVencedor = if (pontosEquipeA >= PONTUACAO_MAXIMA) "Equipe A" else "Equipe B"
            tvVencedor.text = "$nomeVencedor venceu a partida!"
            tvVencedor.visibility = TextView.VISIBLE

            tvAvisoMaoDeOnze.visibility = TextView.INVISIBLE

            desabilitarBotoesDePontuacao()
        }
    }

    private fun desabilitarBotoesDePontuacao() {
        btnMais1EquipeA.isEnabled = false
        btnMais3EquipeA.isEnabled = false
        btnMais1EquipeB.isEnabled = false
        btnMais3EquipeB.isEnabled = false
    }

    private fun habilitarBotoesDePontuacao() {
        btnMais1EquipeA.isEnabled = true
        btnMais3EquipeA.isEnabled = true
        btnMais1EquipeB.isEnabled = true
        btnMais3EquipeB.isEnabled = true
    }

    private fun reiniciarPartida() {
        pontosEquipeA = 0
        pontosEquipeB = 0
        jogoFinalizado = false

        tvAvisoMaoDeOnze.visibility = TextView.INVISIBLE
        tvVencedor.visibility = TextView.GONE

        habilitarBotoesDePontuacao()
        atualizarUI()
    }

    private fun atualizarUI() {
        tvPontosEquipeA.text = pontosEquipeA.toString()
        tvPontosEquipeB.text = pontosEquipeB.toString()
    }
}