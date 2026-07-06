package com.bookshare.app.ui.bookDetails


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

import androidx.lifecycle.viewmodel.compose.viewModel
import com.bookshare.app.viewmodel.BookViewModel

@Composable
fun BookDetailsScreen(
    bookId: Int
) {

    val context = LocalContext.current

    val viewModel: BookViewModel= viewModel()

    LaunchedEffect(Unit) {

        viewModel.loadBook(

            context,

            bookId
        )
    }
    val book = viewModel.selectedBook

            if (book == null) { CircularProgressIndicator() }
            else {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text(book.title,
                        style =MaterialTheme.typography.headlineMedium
                    )

                    Spacer(Modifier.height(12.dp))

                    Text("Author: ${book.author}")

                    Text("Owner: ${book.owner}")

                    Text("Category: ${book.category}")

                    Text("Language: ${book.language}")

                    Text("Condition: ${book.condition}")

                    Spacer(Modifier.height(12.dp))

                    Text(book.description)
                }
            }
}