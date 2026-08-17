package br.edu.ifsp.scl.sc303500x.trucoscoreboard

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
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
    private var partidasVencidasEquipeA = 0
    private var partidasVencidasEquipeB = 0

    private lateinit var etNomeEquipeA: EditText
    private lateinit var etNomeEquipeB: EditText
    private lateinit var tvPontosEquipeA: TextView
    private lateinit var tvPontosEquipeB: TextView
    private lateinit var tvPlacarPartidas: TextView
    private lateinit var tvAvisoMaoDeOnze: TextView
    private lateinit var tvVencedor: TextView

    private lateinit var btnMais1EquipeA: Button
    private lateinit var btnMais3EquipeA: Button
    private lateinit var btnMais1EquipeB: Button
    private lateinit var btnMais3EquipeB: Button
    private lateinit var btnNovaMao: Button
    private lateinit var btnZerarPlacar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        inicializarViews()
        configurarListeners()
        atualizarUI()
        atualizarPlacarDePartidas()
    }

    private fun inicializarViews() {
        etNomeEquipeA = findViewById(R.id.etNomeEquipeA)
        etNomeEquipeB = findViewById(R.id.etNomeEquipeB)
        tvPontosEquipeA = findViewById(R.id.tvPontosEquipeA)
        tvPontosEquipeB = findViewById(R.id.tvPontosEquipeB)
        tvPlacarPartidas = findViewById(R.id.tvPlacarPartidas)
        tvAvisoMaoDeOnze = findViewById(R.id.tvAvisoMaoDeOnze)
        tvVencedor = findViewById(R.id.tvVencedor)

        btnMais1EquipeA = findViewById(R.id.btnMais1EquipeA)
        btnMais3EquipeA = findViewById(R.id.btnMais3EquipeA)
        btnMais1EquipeB = findViewById(R.id.btnMais1EquipeB)
        btnMais3EquipeB = findViewById(R.id.btnMais3EquipeB)
        btnNovaMao = findViewById(R.id.btnNovaMao)
        btnZerarPlacar = findViewById(R.id.btnZerarPlacar)
    }

    private fun configurarListeners() {
        btnMais1EquipeA.setOnClickListener { adicionarPontos(equipe = 'A', pontos = 1) }
        btnMais3EquipeA.setOnClickListener { adicionarPontos(equipe = 'A', pontos = 3) }
        btnMais1EquipeB.setOnClickListener { adicionarPontos(equipe = 'B', pontos = 1) }
        btnMais3EquipeB.setOnClickListener { adicionarPontos(equipe = 'B', pontos = 3) }
        btnNovaMao.setOnClickListener { iniciarNovaMao() }
        btnZerarPlacar.setOnClickListener { zerarPlacarDePartidas() }
    }

    private fun adicionarPontos(equipe: Char, pontos: Int) {
        if (jogoFinalizado) return

        if (equipe == 'A') {
            pontosEquipeA = (pontosEquipeA + pontos).coerceAtMost(PONTUACAO_MAXIMA)
        } else {
            pontosEquipeB = (pontosEquipeB + pontos).coerceAtMost(PONTUACAO_MAXIMA)
        }

        travarNomesDasEquipes()
        atualizarUI()
        verificarMaoDeOnze()
        verificarFimDeJogo()
    }

    private fun travarNomesDasEquipes() {
        etNomeEquipeA.isEnabled = false
        etNomeEquipeB.isEnabled = false
    }

    private fun destravarNomesDasEquipes() {
        etNomeEquipeA.isEnabled = true
        etNomeEquipeB.isEnabled = true
    }

    private fun nomeEquipeA(): String =
        etNomeEquipeA.text.toString().trim().ifEmpty { "Equipe A" }

    private fun nomeEquipeB(): String =
        etNomeEquipeB.text.toString().trim().ifEmpty { "Equipe B" }

    private fun verificarMaoDeOnze() {
        val equipeAEmMaoDeOnze = pontosEquipeA == MAO_DE_ONZE
        val equipeBEmMaoDeOnze = pontosEquipeB == MAO_DE_ONZE

        when {
            equipeAEmMaoDeOnze && equipeBEmMaoDeOnze -> {
                tvAvisoMaoDeOnze.text = "Mão de 11 para ${nomeEquipeA()} e ${nomeEquipeB()}!"
                tvAvisoMaoDeOnze.visibility = TextView.VISIBLE
            }
            equipeAEmMaoDeOnze -> {
                tvAvisoMaoDeOnze.text = "${nomeEquipeA()} entrou na mão de 11!"
                tvAvisoMaoDeOnze.visibility = TextView.VISIBLE
            }
            equipeBEmMaoDeOnze -> {
                tvAvisoMaoDeOnze.text = "${nomeEquipeB()} entrou na mão de 11!"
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

            val equipeAVenceu = pontosEquipeA >= PONTUACAO_MAXIMA
            val nomeVencedor = if (equipeAVenceu) nomeEquipeA() else nomeEquipeB()

            if (equipeAVenceu) {
                partidasVencidasEquipeA++
            } else {
                partidasVencidasEquipeB++
            }

            tvVencedor.text = "$nomeVencedor venceu a partida!"
            tvVencedor.visibility = TextView.VISIBLE

            tvAvisoMaoDeOnze.visibility = TextView.INVISIBLE

            desabilitarBotoesDePontuacao()
            atualizarPlacarDePartidas()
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

    private fun iniciarNovaMao() {
        pontosEquipeA = 0
        pontosEquipeB = 0
        jogoFinalizado = false

        tvAvisoMaoDeOnze.visibility = TextView.INVISIBLE
        tvVencedor.visibility = TextView.GONE

        habilitarBotoesDePontuacao()
        destravarNomesDasEquipes()
        atualizarUI()
    }

    private fun zerarPlacarDePartidas() {
        partidasVencidasEquipeA = 0
        partidasVencidasEquipeB = 0
        atualizarPlacarDePartidas()
        iniciarNovaMao()
    }

    private fun atualizarPlacarDePartidas() {
        tvPlacarPartidas.text = "Partidas: $partidasVencidasEquipeA x $partidasVencidasEquipeB"
    }

    private fun atualizarUI() {
        tvPontosEquipeA.text = pontosEquipeA.toString()
        tvPontosEquipeB.text = pontosEquipeB.toString()
    }
}