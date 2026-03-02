package com.tuapp.datos_mvvm

class CurrencyActivity :AppCompatActivity() {
    private val viewModel:CurrentViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_currency)

        val etSoles = findViewByld<EditText>(R.id.etSoles)
        val tvRes = findViewByld<TextView>(R.id.tvDolares)

        viewModel.dolares.observe(this) { texto ->
            tvRes.text = texto
        }

        findViewByld<Button>(R.id.btnConvertir).setOnclickListener {
            val monto = etSoles.text.toString().toDoubleOrNull()?:0.0
            viewModel.convertir(monto)
        }
    }
}