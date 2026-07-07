package com.bookshare.app.data.model

import com.google.gson.annotations.SerializedName

data class BorrowRequest(

    val id: Int,

    val book: Int,

    val borrower: String,

    val status: String,

    @SerializedName("request_date")
    val requestDate: String,

    @SerializedName("due_date")
    val dueDate: String?
)
