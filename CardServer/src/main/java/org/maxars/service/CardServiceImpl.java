package org.maxars.service;

import org.maxars.model.Card;
import org.maxars.model.Category;
import org.maxars.repository.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CardServiceImpl implements CardService {

    private CardRepository cardRepository;

    private CategoryService categoryService;

    @Autowired
    public void setCardRepository(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    @Autowired
    public void setCategoryService(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @Override
    public void add(long categoryId, Card card) {
        Category category = this.categoryService.get(categoryId);
        card.setCategory(category);

        try {
            this.cardRepository.save(card);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException("Карточка с таким вопросом или ответом уже существует");
        }
    }

    @Override
    public List<Card> getByCategoryId(long categoryId) {
        this.categoryService.get(categoryId);

        return this.cardRepository.findAllByCategoryId(categoryId);
    }

    @Override
    public List<Card> getByUserId(long userId) {
        this.categoryService.getByUserId(userId);

        return this.cardRepository.findAllByCategoryUserId(userId);
    }

    @Override
    public List<Card> get() {
        return this.cardRepository.findAll();
    }

    @Override
    public Card get(long id) {
        return this.cardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Карточки с таким ID не существует"));
    }

    @Override
    public Card update(Card card) {
        try {
            Card old = this.get(card.getId());
            old.setQuestion(card.getQuestion());
            old.setAnswer(card.getAnswer());

            this.cardRepository.save(old);

            return old;
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException("Карточка с таким вопросом или ответом уже существует");
        }
    }

    @Override
    public Card delete(long id) {
        Card card = this.get(id);

        this.cardRepository.deleteById(card.getId());

        return card;
    }
}
