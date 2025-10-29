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
import com.example.bookstore.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var bookAdapter: BookAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        loadPopularBooks()
    }

    private fun setupRecyclerView() {
        bookAdapter = BookAdapter(
            books = emptyList(),
            onBookClick = { book ->
                val action = HomeFragmentDirections.actionHomeToDetail(book)
                findNavController().navigate(action)
            },
            onFavoriteClick = { book ->
                BookRepository.toggleFavorite(book.id)
                bookAdapter.notifyDataSetChanged()
            }
        )
        binding.rvPopularBooks.layoutManager = LinearLayoutManager(requireContext())
        binding.rvPopularBooks.adapter = bookAdapter
    }

    private fun loadPopularBooks() {
        val popularBooks = BookRepository.getAllBooks().sortedByDescending { it.rating }.take(6)
        bookAdapter.updateBooks(popularBooks)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
