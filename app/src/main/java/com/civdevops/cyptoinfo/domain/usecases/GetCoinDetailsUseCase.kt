package com.civdevops.cyptoinfo.domain.usecases

import com.civdevops.cyptoinfo.common.Resource
import com.civdevops.cyptoinfo.data.remote.dto.toCoinDetail
import com.civdevops.cyptoinfo.domain.models.CoinDetail
import com.civdevops.cyptoinfo.domain.repository.CoinRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException

class GetCoinDetailsUseCase @Inject constructor(
    private val repository: CoinRepository
) {
    operator fun invoke(coinId: String): Flow<Resource<CoinDetail>> = flow {

        try {
            emit(Resource.Loading())
            val coinDetails = repository.getCoin(coinId).toCoinDetail()
            emit(Resource.Success(data = coinDetails))
        } catch (e: HttpException) {
            emit(Resource.Error(message = e.message() ?: "An Unexpected error occurred!"))
        } catch (e: IOException) {
            emit(Resource.Error(message = e.localizedMessage ?: "An Unexpected network error occurred! \n Please check you internet connectivity"))
        }
    }
}