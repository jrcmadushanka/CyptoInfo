package com.civdevops.cyptoinfo.presentation.coindetails

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.civdevops.cyptoinfo.common.Constants.PARAM_COIN_ID
import com.civdevops.cyptoinfo.common.Resource
import com.civdevops.cyptoinfo.domain.usecases.GetCoinDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class CoinDetailsViewModel @Inject constructor(
    private val useCase: GetCoinDetailsUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = mutableStateOf(CoinDetailsState())
    val state = _state

    init {
        savedStateHandle.get<String>(PARAM_COIN_ID)?.let {
            getCoinDetails(it)
        }
    }

    private fun getCoinDetails(coinId: String) {
        useCase(coinId = coinId).onEach { coin ->
            when (coin) {
                is Resource.Loading -> {
                    _state.value = CoinDetailsState(isLoading = true)
                }

                is Resource.Error -> {
                    _state.value = CoinDetailsState(error = coin.message)
                }

                is Resource.Success -> {
                    _state.value = CoinDetailsState(data = coin.data)
                }
            }
        }.launchIn(viewModelScope)
    }
}