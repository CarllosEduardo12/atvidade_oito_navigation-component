package com.example.bookstore.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bookstore.adapters.BookAdapter
import com.example.bookstore.data.BookRepository
import com.example.bookstore.databinding.FragmentFavoritesBinding

class FavoritesFragment : Fragment() {
    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!
    private lateinit var bookAdapter: BookAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
    }

    override fun onResume() {
        super.onResume()
        loadFavorites()
    }

    private fun setupRecyclerView() {
        bookAdapter = BookAdapter(
            books = emptyList(),
            onBookClick = { book ->
                val action = FavoritesFragmentDirections.actionFavoritesToDetail(book)
                findNavController().navigate(action)
            },
            onFavoriteClick = { book ->
                BookRepository.toggleFavorite(book.id)
                loadFavorites()
            }
        )
        binding.rvFavoriteBooks.layoutManager = LinearLayoutManager(requireContext())
        binding.rvFavoriteBooks.adapter = bookAdapter
    }

    private fun loadFavorites() {
        val favorites = BookRepository.getFavoriteBooks()
        bookAdapter.updateBooks(favorites)
        binding.tvEmptyState.visibility = if (favorites.isEmpty()) View.VISIBLE else View.GONE
        binding.rvFavoriteBooks.visibility = if (favorites.isEmpty()) View.GONE else View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
