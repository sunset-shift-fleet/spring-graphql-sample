package com.adeliosys.sample.graphql;

import com.adeliosys.sample.model.Author;
import com.adeliosys.sample.model.Book;
import com.adeliosys.sample.model.Editor;
import com.adeliosys.sample.model.Language;
import com.adeliosys.sample.repository.AuthorRepository;
import com.adeliosys.sample.repository.BookRepository;
import com.adeliosys.sample.repository.EditorRepository;
import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ResolverCharacterizationTest {

    private AuthorRepository authorRepository;
    private BookRepository bookRepository;
    private EditorRepository editorRepository;
    private Query query;
    private Mutation mutation;

    @Before
    public void setUp() {
        authorRepository = Mockito.mock(AuthorRepository.class);
        bookRepository = Mockito.mock(BookRepository.class);
        editorRepository = Mockito.mock(EditorRepository.class);
        query = new Query();
        ReflectionTestUtils.setField(query, "authorRepository", authorRepository);
        ReflectionTestUtils.setField(query, "bookRepository", bookRepository);
        ReflectionTestUtils.setField(query, "editorRepository", editorRepository);
        mutation = new Mutation();
        ReflectionTestUtils.setField(mutation, "authorRepository", authorRepository);
        ReflectionTestUtils.setField(mutation, "bookRepository", bookRepository);
    }

    @Test
    public void getAuthorsDelegatesToFindAll() {
        List<Author> authors = Collections.singletonList(new Author());
        when(authorRepository.findAll()).thenReturn(authors);
        assertSame(authors, query.getAuthors());
    }

    @Test
    public void getBooksUsesPageRequest() {
        Page<Book> page = new PageImpl<>(Collections.singletonList(new Book()));
        when(bookRepository.findAll(PageRequest.of(1, 2))).thenReturn(page);
        assertSame(page, query.getBooks(1, 2));
    }

    @Test
    public void getBooksByLanguageDelegates() {
        List<Book> books = Collections.singletonList(new Book());
        when(bookRepository.findByLanguage(Language.EN)).thenReturn(books);
        assertSame(books, query.getBooksByLanguage(Language.EN));
        verify(bookRepository).findByLanguage(Language.EN);
    }

    @Test
    public void getEditorsDelegatesToFindAll() {
        List<Editor> editors = Collections.singletonList(new Editor());
        when(editorRepository.findAll()).thenReturn(editors);
        assertSame(editors, query.getEditors());
    }

    @Test
    public void createAuthorUsesMaxIdPlusOne() {
        when(authorRepository.getMaxId()).thenReturn(2002);
        when(authorRepository.save(any(Author.class))).thenAnswer(i -> i.getArgument(0));
        Author result = mutation.createAuthor("John", "Doe");
        ArgumentCaptor<Author> captor = ArgumentCaptor.forClass(Author.class);
        verify(authorRepository).save(captor.capture());
        assertSame(result, captor.getValue());
        assertEquals(Long.valueOf(2003L), result.getId());
        assertEquals("John", result.getFirstName());
        assertEquals("Doe", result.getLastName());
    }

    @Test
    public void updateBookReturnsTrueAndSavesWhenFound() {
        Book book = new Book();
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        assertTrue(mutation.updateBook(1L, "New", Language.FR));
        assertEquals("New", book.getTitle());
        assertEquals(Language.FR, book.getLanguage());
        verify(bookRepository).save(book);
    }

    @Test
    public void updateBookReturnsFalseWhenMissing() {
        when(bookRepository.findById(9L)).thenReturn(Optional.empty());
        assertFalse(mutation.updateBook(9L, "New", Language.FR));
        verify(bookRepository, never()).save(any(Book.class));
    }
}
