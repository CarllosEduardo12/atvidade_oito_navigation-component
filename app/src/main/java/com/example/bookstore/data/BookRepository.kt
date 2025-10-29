package com.example.bookstore.data

import com.example.bookstore.models.Book

object BookRepository {
    private val books = mutableListOf(
        Book(1, "Clean Code", "Robert Martin", "Manual sobre boas praticas de programacao", 85.00, "Tecnologia", 464, 4.8f),
        Book(2, "1984", "George Orwell", "Distopia sobre vigilancia e totalitarismo", 42.00, "Ficcao", 328, 4.9f),
        Book(3, "O Hobbit", "J.R.R. Tolkien", "Aventura de Bilbo Bolseiro na Terra Media", 55.00, "Fantasia", 310, 4.7f),
        Book(4, "Sapiens", "Yuval Harari", "Historia da humanidade desde a pre-historia", 68.00, "Historia", 464, 4.6f),
        Book(5, "O Poder do Habito", "Charles Duhigg", "Como os habitos funcionam e como muda-los", 48.00, "Autoajuda", 408, 4.5f),
        Book(6, "Harry Potter e a Pedra Filosofal", "J.K. Rowling", "Primeiro livro da saga do bruxo Harry Potter", 39.90, "Fantasia", 264, 4.9f),
        Book(7, "Codigo Limpo", "Robert Martin", "Habilidades praticas do Agile Software", 92.00, "Tecnologia", 425, 4.7f),
        Book(8, "O Senhor dos Aneis", "J.R.R. Tolkien", "Trilogia epica de fantasia", 120.00, "Fantasia", 1178, 4.9f),
        Book(9, "A Revolucao dos Bichos", "George Orwell", "Satira sobre totalitarismo", 35.00, "Ficcao", 152, 4.6f),
        Book(10, "Mindset", "Carol Dweck", "A nova psicologia do sucesso", 52.00, "Autoajuda", 312, 4.5f),
        Book(11, "Steve Jobs", "Walter Isaacson", "Biografia do fundador da Apple", 78.00, "Biografia", 656, 4.7f),
        Book(12, "O Homem Mais Rico da Babilonia", "George Clason", "Licoes sobre riqueza e prosperidade", 25.00, "Financas", 160, 4.8f),
        Book(13, "Algoritmos", "Thomas Cormen", "Introducao aos algoritmos", 185.00, "Tecnologia", 1312, 4.6f),
        Book(14, "Dom Casmurro", "Machado de Assis", "Romance brasileiro classico", 28.00, "Classicos", 256, 4.4f),
        Book(15, "A Arte da Guerra", "Sun Tzu", "Tratado militar chines", 22.00, "Classicos", 128, 4.7f),
        Book(16, "Pai Rico Pai Pobre", "Robert Kiyosaki", "O que os ricos ensinam sobre dinheiro", 42.00, "Financas", 336, 4.5f),
        Book(17, "O Pequeno Principe", "Antoine de Saint-Exupery", "Fabula poetica e filosofica", 32.00, "Infantil", 96, 4.8f),
        Book(18, "A Culpa e das Estrelas", "John Green", "Romance sobre dois jovens com cancer", 38.00, "Romance", 288, 4.6f)
    )

    fun getAllBooks(): List<Book> = books

    fun getBookById(id: Int): Book? = books.find { it.id == id }

    fun getFavoriteBooks(): List<Book> = books.filter { it.isFavorite }

    fun toggleFavorite(bookId: Int) {
        books.find { it.id == bookId }?.let {
            it.isFavorite = !it.isFavorite
        }
    }

    fun getBooksByCategory(category: String): List<Book> {
        return if (category == "Todos") books else books.filter { it.category == category }
    }

    fun getCategories(): List<String> {
        return listOf("Todos") + books.map { it.category }.distinct()
    }
}
