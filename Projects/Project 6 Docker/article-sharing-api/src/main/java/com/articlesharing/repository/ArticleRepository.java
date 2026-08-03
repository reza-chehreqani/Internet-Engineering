package com.articlesharing.repository;

import com.articlesharing.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    boolean existsByTitleIgnoreCase(String title);

    @Query("""
    SELECT a
    FROM Article a
    ORDER BY SIZE(a.citedBy) DESC,
             a.publishedAt DESC
    """)
    List<Article> findAllSorted();

    @Query("""
    SELECT a
    FROM Article a
    WHERE LOWER(a.title) LIKE LOWER(CONCAT('%', :q, '%'))
       OR LOWER(a.abstractText) LIKE LOWER(CONCAT('%', :q, '%'))
    ORDER BY
        CASE
            WHEN LOWER(a.title) LIKE LOWER(CONCAT('%', :q, '%'))
            THEN 0
            ELSE 1
        END,
        SIZE(a.citedBy) DESC,
        a.publishedAt DESC
    """)
    List<Article> search(@Param("q") String q);
}
