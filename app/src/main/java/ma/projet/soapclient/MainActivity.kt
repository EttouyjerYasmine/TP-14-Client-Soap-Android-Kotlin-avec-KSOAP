package ma.projet.soapclient

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ma.projet.soapclient.adapter.CompteAdapter
import ma.projet.soapclient.ws.Service

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CompteAdapter
    private val service = Service()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // ⚠️ utilise le layout XML

        recyclerView = findViewById(R.id.recyclerComptes)
        adapter = CompteAdapter()
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Charger les comptes depuis le service SOAP
        Thread {
            val comptes = service.getComptes()
            runOnUiThread {
                adapter.updateComptes(comptes)
            }
        }.start()

        // Gestion des clics
        adapter.onEditClick = { compte ->
            // TODO: ouvrir un écran de modification
        }
        adapter.onDeleteClick = { compte ->
            Thread {
                val success = service.deleteCompte(compte.id ?: -1)
                if (success) {
                    runOnUiThread {
                        adapter.removeCompte(compte)
                    }
                }
            }.start()
        }
    }
}
