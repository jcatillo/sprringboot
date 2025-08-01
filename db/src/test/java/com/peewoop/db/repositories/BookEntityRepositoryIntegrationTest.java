package com.peewoop.db.repositories;

import com.peewoop.db.TestDataUtil;
import com.peewoop.db.domain.entities.AuthorEntity;
import com.peewoop.db.domain.entities.BookEntity;
import com.peewoop.db.respositories.AuthorRepository;
import com.peewoop.db.respositories.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class BookEntityRepositoryIntegrationTest {

    private final BookRepository undertest;
    private final AuthorRepository authorRepository;

    @Autowired
    public BookEntityRepositoryIntegrationTest(BookRepository undertest, AuthorRepository authorRepository){
        this.undertest = undertest;
        this.authorRepository = authorRepository;
    }

    @Test
    public void testThatBookCanBeCreatedAndRecalled(){
        AuthorEntity author = authorRepository.save(TestDataUtil.createTestAuthorA());
        BookEntity bookEntity = TestDataUtil.createTestBookDataA(author);
        undertest.save(bookEntity);

        Optional<BookEntity> result = undertest.findById(bookEntity.getIsbn());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(bookEntity);
    }

    @Test
    public void testThatMultipleBooksCanBeCreatedAndRecalled(){
        AuthorEntity author = authorRepository.save(TestDataUtil.createTestAuthorA());

        BookEntity bookEntityA = TestDataUtil.createTestBookDataA(author);
        undertest.save(bookEntityA);

        BookEntity bookEntityB = TestDataUtil.createTestBookDataB(author);
        undertest.save(bookEntityB);

        BookEntity bookEntityC = TestDataUtil.createTestBookDataC(author);
        undertest.save(bookEntityC);

        Iterable<BookEntity> result = undertest.findAll();

        assertThat(result).hasSize(3).containsExactly(bookEntityA, bookEntityB, bookEntityC);
    }

    @Test
    public void testThatBookCanBeCreatedAndUpdated(){
        AuthorEntity author = authorRepository.save(TestDataUtil.createTestAuthorA());

        BookEntity bookEntity = TestDataUtil.createTestBookDataA(author);
        undertest.save(bookEntity);

        bookEntity.setTitle("UPDATED");
        undertest.save(bookEntity);

        Optional<BookEntity> result = undertest.findById(bookEntity.getIsbn());

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(bookEntity);
    }

    @Test
    public void testThatBookCanBeDeleted(){
        AuthorEntity author = authorRepository.save(TestDataUtil.createTestAuthorA());

        BookEntity bookEntity = TestDataUtil.createTestBookDataA(author);
        undertest.save(bookEntity);

        undertest.deleteById(bookEntity.getIsbn());

        Optional<BookEntity> result = undertest.findById(bookEntity.getIsbn());

        assertThat(result).isNotPresent();
    }
}
