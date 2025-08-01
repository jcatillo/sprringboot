package com.peewoop.db;


import com.peewoop.db.domain.dto.AuthorDto;
import com.peewoop.db.domain.dto.BookDto;
import com.peewoop.db.domain.entities.AuthorEntity;
import com.peewoop.db.domain.entities.BookEntity;

public final class TestDataUtil {

    private TestDataUtil(){}

    public static AuthorEntity createTestAuthorA() {
        return AuthorEntity.builder()
                .name("Abigail Rose")
                .age(80)
                .build();
    }

    public static AuthorEntity createTestAuthorB() {
        return AuthorEntity.builder()
                .name("John Carl Atillo")
                .age(21)
                .build();
    }

    public static AuthorEntity createTestAuthorC() {
        return AuthorEntity.builder()
                .name("Ken Andre Villafuerte")
                .age(22)
                .build();
    }

    public static BookEntity createTestBookDataA(final AuthorEntity author) {
        return BookEntity.builder()
                .isbn("123-456-789")
                .title("Percy Jackson - The Lightning Thief")
                .author(author)
                .build();
    }

    public static BookDto createTestBookDtoA(final AuthorDto author) {
        return BookDto.builder()
                .isbn("123-456-789")
                .title("Percy Jackson - The Lightning Thief")
                .author(author)
                .build();
    }

    public static BookEntity createTestBookDataB(final AuthorEntity author) {
        return BookEntity.builder()
                .isbn("987-654-321")
                .title("Percy Jackson - Sea of Monster")
                .author(author)
                .build();
    }

    public static BookEntity createTestBookDataC(final AuthorEntity author) {
        return BookEntity.builder()
                .isbn("321-654-987")
                .title("Percy Jackson - Titan's Curse")
                .author(author)
                .build();
    }
}
