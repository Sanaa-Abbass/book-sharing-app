package com.bookshare.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bookshare.app.data.model.BorrowRequestCreate
import com.bookshare.app.data.repository.BorrowRepository
import kotlinx.coroutines.launch

class BorrowViewModel : ViewModel() {
    private val repository=BorrowRepository()

    fun borrowBook(token: String, bookId: Int) {
        viewModelScope.launch {
            val request=BorrowRequestCreate(book=bookId)
            val response=repository.createRequest(token, request)

            if (response.isSuccessful) {
                println("Borrow success = ${response.body()}")

            } else {

                println("Borrow error = ${response.errorBody()?.string()}")
            }

        }

    }
}