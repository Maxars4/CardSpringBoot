package org.maxars.repository;

import org.maxars.model.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CardRepository extends JpaRepository<Card, Long> {
    List<Card> findAllByCategoryId(long id);

    List<Card> findAllByCategoryUserId(long id);
}
