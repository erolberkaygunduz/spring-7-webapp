package guru.springframework.spring7webapp.services;

import guru.springframework.spring7webapp.domain.Author;

public interface AuthorsService {

    Iterable<Author> findAll();
}
