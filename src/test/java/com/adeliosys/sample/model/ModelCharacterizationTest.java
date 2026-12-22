package com.adeliosys.sample.model;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import static org.junit.Assert.*;

public class ModelCharacterizationTest {

    @Test
    public void addressAccessors() {
        Address a = new Address();
        assertNull(a.getId());
        assertNull(a.getStreet());
        assertNull(a.getCity());
        assertNull(a.getCountry());
        a.setId(1L);
        a.setStreet("s");
        a.setCity("c");
        a.setCountry("k");
        assertEquals(Long.valueOf(1L), a.getId());
        assertEquals("s", a.getStreet());
        assertEquals("c", a.getCity());
        assertEquals("k", a.getCountry());
    }

    @Test
    public void bookAccessors() {
        Book b = new Book();
        assertNull(b.getId());
        assertNull(b.getAuthors());
        Date date = new Date(0L);
        Editor editor = new Editor();
        List<Author> authors = Collections.singletonList(new Author());
        b.setId(2L);
        b.setTitle("t");
        b.setLanguage(Language.FR);
        b.setIsbn("123");
        b.setDate(date);
        b.setAuthors(authors);
        b.setEditor(editor);
        assertEquals(Long.valueOf(2L), b.getId());
        assertEquals("t", b.getTitle());
        assertEquals(Language.FR, b.getLanguage());
        assertEquals("123", b.getIsbn());
        assertSame(date, b.getDate());
        assertSame(authors, b.getAuthors());
        assertSame(editor, b.getEditor());
    }

    @Test
    public void authorAccessorsAndConstructor() {
        Author empty = new Author();
        assertNull(empty.getId());
        assertNull(empty.getFirstName());
        Author a = new Author(3L, "John", "Doe");
        assertEquals(Long.valueOf(3L), a.getId());
        assertEquals("John", a.getFirstName());
        assertEquals("Doe", a.getLastName());
        assertNull(a.getAddress());
        assertNull(a.getBooks());
        Address address = new Address();
        List<Book> books = Arrays.asList(new Book(), new Book());
        a.setId(4L);
        a.setFirstName("J");
        a.setLastName("D");
        a.setAddress(address);
        a.setBooks(books);
        assertEquals(Long.valueOf(4L), a.getId());
        assertEquals("J", a.getFirstName());
        assertEquals("D", a.getLastName());
        assertSame(address, a.getAddress());
        assertSame(books, a.getBooks());
    }

    @Test
    public void editorAccessors() {
        Editor e = new Editor();
        assertNull(e.getId());
        assertNull(e.getName());
        assertNull(e.getAddress());
        assertNull(e.getBooks());
        Address address = new Address();
        List<Book> books = Collections.singletonList(new Book());
        e.setId(5L);
        e.setName("n");
        e.setAddress(address);
        e.setBooks(books);
        assertEquals(Long.valueOf(5L), e.getId());
        assertEquals("n", e.getName());
        assertSame(address, e.getAddress());
        assertSame(books, e.getBooks());
    }
}
