package guru.springframework.spring7webapp.services;

import guru.springframework.spring7webapp.domain.Book;

public interface BookServices {

    Iterable<Book> findAll();

}
