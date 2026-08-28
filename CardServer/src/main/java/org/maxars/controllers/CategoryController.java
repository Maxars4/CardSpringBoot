package org.maxars.controllers;

import org.maxars.dto.ResponseResult;
import org.maxars.model.Category;
import org.maxars.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {
    private CategoryService categoryService;

    @Autowired
    public void setCategoryService(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping(path = "/{userId}")
    public ResponseEntity<ResponseResult<Category>> add(@PathVariable long userId, @Valid @RequestBody Category category) {
        this.categoryService.add(userId, category);

        return new ResponseEntity<>(new ResponseResult<>(null, category), HttpStatus.OK);
    }

    @GetMapping(path = "/user/{id}")
    public ResponseEntity<ResponseResult<List<Category>>> getByUserId(@PathVariable long id) {
        List<Category> list = this.categoryService.getByUserId(id);

        return new ResponseEntity<>(new ResponseResult<>(null, list), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<ResponseResult<List<Category>>> get() {
        List<Category> list = this.categoryService.get();

        return new ResponseEntity<>(new ResponseResult<>(null, list), HttpStatus.OK);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<ResponseResult<Category>> get(@PathVariable long id) {
        Category category = this.categoryService.get(id);

        return new ResponseEntity<>(new ResponseResult<>(null, category), HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<ResponseResult<Category>> update(@Valid @RequestBody Category category) {
        Category res = this.categoryService.update(category);

        return new ResponseEntity<>(new ResponseResult<>(null, res), HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<ResponseResult<Category>> delete(@PathVariable long id) {
        Category category = this.categoryService.delete(id);

        return new ResponseEntity<>(new ResponseResult<>(null, category), HttpStatus.OK);
    }
}
