package com.example.bookstore.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.bookstore.data.BookRepository
import com.example.bookstore.databinding.FragmentBookDetailBinding

class BookDetailFragment : Fragment() {
    private var _binding: FragmentBookDetailBinding? = null
    private val binding get() = _binding!!
    private val args: BookDetailFragmentArgs by navArgs()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentBookDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val book = args.book
        
        binding.tvBookTitle.text = book.title
        binding.tvBookAuthor.text = "Autor: ${book.author}"
        binding.tvBookDescription.text = book.description
        binding.tvBookPrice.text = "R$ %.2f".format(book.price)
        binding.tvBookCategory.text = book.category
        binding.tvBookPages.text = "${book.pages} paginas"
        binding.tvBookRating.text = "%.1f".format(book.rating)
        
        binding.btnFavorite.text = if (book.isFavorite) "Remover Favorito" else "Adicionar Favorito"
        
        binding.btnFavorite.setOnClickListener {
            BookRepository.toggleFavorite(book.id)
            val updatedBook = BookRepository.getBookById(book.id)
            binding.btnFavorite.text = if (updatedBook?.isFavorite == true) "Remover Favorito" else "Adicionar Favorito"
        }
        
        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }
        
        binding.btnBuy.setOnClickListener {
            binding.btnBuy.text = "Compra Realizada!"
            binding.btnBuy.isEnabled = false
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
