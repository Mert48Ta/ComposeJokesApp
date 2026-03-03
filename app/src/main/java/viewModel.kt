import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.merttanriyar.composejoking.model.JokeModel
import com.merttanriyar.composejoking.retrofit.GetData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class viewModels(application: Application) : AndroidViewModel(application) {

    // UI'ın izleyeceği state
    var jokesList by mutableStateOf<List<JokeModel>>(emptyList())
        private set


    private val BASE_URL = "https://raw.githubusercontent.com/"

    // Retrofit'i sadece ihtiyaç duyulduğunda ve bir kez oluşturur
    private val api = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(GetData::class.java)

    fun getDataList() {
        // Eğer liste zaten doluysa tekrar çekme (Opsiyonel: Veri tazeliği önemliyse kaldırabilirsin)
        if (jokesList.isNotEmpty()) return

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = api.getData()
                // Compose State'ini güncellemek thread-safe'dir
                jokesList = response
            } catch (e: Exception) {
                // Hata durumunda log bas veya kullanıcıya göster
                e.printStackTrace()
            }
        }
    }


}