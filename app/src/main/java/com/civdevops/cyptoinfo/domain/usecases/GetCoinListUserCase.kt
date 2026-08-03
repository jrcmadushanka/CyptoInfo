package com.civdevops.cyptoinfo.domain.usecases

import com.civdevops.cyptoinfo.common.Resource
import com.civdevops.cyptoinfo.data.remote.dto.toCoinModel
import com.civdevops.cyptoinfo.domain.models.CoinModel
import com.civdevops.cyptoinfo.domain.repository.CoinRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class GetCoinListUserCase @Inject constructor(
    private val repository: CoinRepository
) {

    operator fun invoke(): Flow<Resource<List<CoinModel>>> = flow {
        try {
            emit(Resource.Loading())
            emit(Resource.Success(repository.getCoins().map { data -> data.toCoinModel() }))
        } catch (e: HttpException) {
            emit(Resource.Error(message = e.message() ?: "An unexpected error occurred!"))
        } catch (e: IOException) {
            emit(Resource.Error(message = e.localizedMessage ?: "An unexpected network error occurred! Please check your network."))
        }
    }
}