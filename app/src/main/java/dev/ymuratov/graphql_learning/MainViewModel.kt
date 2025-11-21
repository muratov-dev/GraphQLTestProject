package dev.ymuratov.graphql_learning

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(private val mainRepository: MainRepository) : ViewModel() {
    private val _graphQLResponseModel: MutableStateFlow<List<GetCountriesQuery.Country>?> = MutableStateFlow(null)
    val response = _graphQLResponseModel.asStateFlow()

    init {
        getContinents()
    }

    private fun getContinents() = CoroutineScope(Dispatchers.IO).launch {
        try {
            val apiResponse = mainRepository.getCountries()
            _graphQLResponseModel.update { apiResponse }
        } catch (exception: Exception) {
            Timber.e(exception.message.toString())
        }
    }

}