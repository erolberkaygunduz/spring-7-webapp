package guru.springframework.spring7webapp.services.impl;

import guru.springframework.spring7webapp.domain.Author;
import guru.springframework.spring7webapp.repositories.AuthorRepository;
import guru.springframework.spring7webapp.services.AuthorsService;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

@Service
public class AuthorsServiceImpl implements AuthorsService {

    private final AuthorRepository authorRepository;

    public AuthorsServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public Iterable<Author>  findAll() {
        return authorRepository.findAll();
    }
}
