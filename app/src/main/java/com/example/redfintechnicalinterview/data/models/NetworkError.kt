package com.example.redfintechnicalinterview.data.models

// MARK: - Network Errors
sealed class NetworkError(val message: String? = null) : Exception() {
    data object InvalidURL : NetworkError()
    data object NoData : NetworkError()
    data class DecodingError(val error: Throwable) :
        NetworkError(error.localizedMessage)
    data class HttpError(val statusCode: Int) : NetworkError("HTTP Error:
        $statusCode")
    data object NetworkUnavailable : NetworkError()
    data class Unknown(val error: Throwable) :
        NetworkError(error.localizedMessage)
}