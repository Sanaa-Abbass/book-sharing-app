package com.bookshare.app.data.repository

import com.bookshare.app.data.api.RetrofitClient
import com.bookshare.app.data.model.Book
import com.bookshare.app.data.model.BorrowRequest
import com.bookshare.app.data.model.BorrowRequestCreate
import retrofit2.Response

class BorrowRepository {

    suspend fun createRequest(
        token: String? , request: BorrowRequestCreate
    ) : Response<BorrowRequest>{
        return RetrofitClient.api.createBorrowRequest( "Bearer $token", request )
    }
}