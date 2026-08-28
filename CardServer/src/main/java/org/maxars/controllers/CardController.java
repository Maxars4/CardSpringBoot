package org.maxars.controllers;

import org.maxars.dto.ResponseResult;
import org.maxars.model.Card;
import org.maxars.service.CardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/card")
public class CardController {

    private CardService cardService;

    @Autowired
    public void setCardService(CardService cardService) {
        this.cardService = cardService;
    }

    @PostMapping(path = "/{id}")
    public ResponseEntity<ResponseResult<Card>> add(@PathVariable long id, @Valid @RequestBody Card card) {
        this.cardService.add(id, card);

        return new ResponseEntity<>(new ResponseResult<>(null, card), HttpStatus.OK);
    }

    @GetMapping(path = "/category/{id}")
    public ResponseEntity<ResponseResult<List<Card>>> getByCategoryId(@PathVariable long id) {
        List<Card> list = this.cardService.getByCategoryId(id);

        return new ResponseEntity<>(new ResponseResult<>(null, list), HttpStatus.OK);
    }

    @GetMapping(path = "/user/{id}")
    public ResponseEntity<ResponseResult<List<Card>>> getByUserId(@PathVariable long id) {
        List<Card> list = this.cardService.getByUserId(id);

        return new ResponseEntity<>(new ResponseResult<>(null, list), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<ResponseResult<List<Card>>> get() {
        List<Card> list = this.cardService.get();

        return new ResponseEntity<>(new ResponseResult<>(null, list), HttpStatus.OK);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<ResponseResult<Card>> get(@PathVariable long id) {
        Card card = this.cardService.get(id);

        return new ResponseEntity<>(new ResponseResult<>(null, card), HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<ResponseResult<Card>> update(@Valid @RequestBody Card card) {
        Card res = this.cardService.update(card);

        return new ResponseEntity<>(new ResponseResult<>(null, res), HttpStatus.OK);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<ResponseResult<Card>> delete(@PathVariable long id) {
        Card card = this.cardService.delete(id);

        return new ResponseEntity<>(new ResponseResult<>(null, card), HttpStatus.OK);
    }
}
