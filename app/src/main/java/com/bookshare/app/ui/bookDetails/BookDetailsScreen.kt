package com.bookshare.app.ui.bookDetails


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope

import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bookshare.app.data.datastore.TokenManager
import com.bookshare.app.viewmodel.BookViewModel
import com.bookshare.app.viewmodel.BorrowViewModel
import kotlinx.coroutines.launch

@Composable
fun BookDetailsScreen(
    bookId: Int
) {

    val context = LocalContext.current

    val viewModel: BookViewModel= viewModel()
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {

        viewModel.loadBook(context, bookId)
    }
    val book = viewModel.selectedBook

            if (book == null) { CircularProgressIndicator() }
            else {

                Column(modifier = Modifier.padding(16.dp)) {
                    val borrowViewModel: BorrowViewModel= viewModel()

                    Spacer(
                        modifier = Modifier.height(24.dp)
                    )


                    Button(
                        onClick = {

                            scope.launch {

                                val token =TokenManager(context).getAccessToken()

                                if (token != null) {
                                    borrowViewModel.borrowBook(token, book.id)
                                }
                            }
                        }
                    ) {
                        Text(text = "Borrow Book")
                    }


                    Text(book.title, style =MaterialTheme.typography.headlineMedium)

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