package com.example.bookstore.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.bookstore.adapters.BookAdapter
import com.example.bookstore.data.BookRepository
import com.example.bookstore.databinding.FragmentCatalogBinding
import com.google.android.material.chip.Chip

class CatalogFragment : Fragment() {
    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!
    private lateinit var bookAdapter: BookAdapter
    private var selectedCategory = "Todos"

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCatalogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCategoryChips()
        setupRecyclerView()
        loadBooks()
    }

    private fun setupCategoryChips() {
        val categories = BookRepository.getCategories()
        categories.forEach { category ->
            val chip = Chip(requireContext())
            chip.text = category
            chip.isCheckable = true
            chip.isChecked = category == "Todos"
            chip.setOnClickListener {
                selectedCategory = category
                loadBooks()
            }
            binding.chipGroupCategories.addView(chip)
        }
    }

    private fun setupRecyclerView() {
        bookAdapter = BookAdapter(
            books = emptyList(),
            onBookClick = { book ->
                val action = CatalogFragmentDirections.actionCatalogToDetail(book)
                findNavController().navigate(action)
            },
            onFavoriteClick = { book ->
                BookRepository.toggleFavorite(book.id)
                bookAdapter.notifyDataSetChanged()
            }
        )
        binding.rvCatalogBooks.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvCatalogBooks.adapter = bookAdapter
    }

    private fun loadBooks() {
        val books = BookRepository.getBooksByCategory(selectedCategory)
        bookAdapter.updateBooks(books)
        binding.tvBookCount.text = "${books.size} livros"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
