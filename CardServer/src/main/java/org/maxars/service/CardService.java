package org.maxars.service;

import org.maxars.model.Card;

import java.util.List;

public interface CardService {

    void add (long categoryId, Card card);

    List<Card> getByCategoryId(long categoryId);

    List<Card> getByUserId(long userId);

    List<Card> get();

    Card get(long id);

    Card update(Card card);

    Card delete(long id);
}
