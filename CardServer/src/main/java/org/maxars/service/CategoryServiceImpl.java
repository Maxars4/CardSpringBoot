package org.maxars.service;

import org.maxars.model.Category;
import org.maxars.model.User;
import org.maxars.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private CategoryRepository categoryRepository;

    private UserService userService;

    @Autowired
    public void setCategoryRepository(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Autowired
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void add(long userId, Category category) {
        try {
            User user = this.userService.get(userId);
            category.setUser(user);

            this.categoryRepository.save(category);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException("Категория с таким именем уже существует");
        }
    }

    @Override
    public List<Category> getByUserId(long userId) {
        this.userService.get(userId);

        return this.categoryRepository.findAllByUserId(userId);
    }

    @Override
    public List<Category> get() {
        return this.categoryRepository.findAll();
    }

    @Override
    public Category get(long id) {
        return this.categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Категории с таким ID не существует"));
    }

    @Override
    public Category update(Category category) {
        try {
            Category old = this.get(category.getId());
            old.setName(category.getName());

            this.categoryRepository.save(old);

            return old;
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException("Категория с таким именем уже существует");
        }
    }

    @Override
    public Category delete(long id) {
        Category category = this.get(id);

        this.categoryRepository.deleteById(category.getId());

        return category;
    }
}
