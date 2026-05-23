package guru.springframework.spring7webapp.services.impl;

import guru.springframework.spring7webapp.domain.Book;
import guru.springframework.spring7webapp.repositories.BookRepository;
import guru.springframework.spring7webapp.services.BookServices;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookServices {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Iterable<Book> findAll() {
        return bookRepository.findAll();
    }
}
