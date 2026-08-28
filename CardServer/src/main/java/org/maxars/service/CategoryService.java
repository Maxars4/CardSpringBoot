package org.maxars.service;

import org.maxars.model.Category;

import java.util.List;

public interface CategoryService {

    void add (long userId, Category category);

    List<Category> getByUserId(long userId);

    List<Category> get();

    Category get(long id);

    Category update(Category category);

    Category delete(long id);
}
