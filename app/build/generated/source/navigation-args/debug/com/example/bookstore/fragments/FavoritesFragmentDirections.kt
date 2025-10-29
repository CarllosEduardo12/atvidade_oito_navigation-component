package com.example.bookstore.fragments

import android.os.Bundle
import android.os.Parcelable
import androidx.navigation.NavDirections
import com.example.bookstore.R
import com.example.bookstore.models.Book
import java.io.Serializable
import java.lang.UnsupportedOperationException
import kotlin.Int
import kotlin.Suppress

public class FavoritesFragmentDirections private constructor() {
  private data class ActionFavoritesToDetail(
    public val book: Book,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_favorites_to_detail

    public override val arguments: Bundle
      @Suppress("CAST_NEVER_SUCCEEDS")
      get() {
        val result = Bundle()
        if (Parcelable::class.java.isAssignableFrom(Book::class.java)) {
          result.putParcelable("book", this.book as Parcelable)
        } else if (Serializable::class.java.isAssignableFrom(Book::class.java)) {
          result.putSerializable("book", this.book as Serializable)
        } else {
          throw UnsupportedOperationException(Book::class.java.name +
              " must implement Parcelable or Serializable or must be an Enum.")
        }
        return result
      }
  }

  public companion object {
    public fun actionFavoritesToDetail(book: Book): NavDirections = ActionFavoritesToDetail(book)
  }
}
