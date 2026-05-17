package org.example.ex_03.controller;
import org.example.ex_03.model.Item;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private List<Item> items = new ArrayList<>();
    private AtomicLong nextId = new AtomicLong(1);

    // GET Item theo ID
    @GetMapping(
            value="/{id}",
            produces={
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE
            }
    )
    public ResponseEntity<Item> getItemById(
            @PathVariable Long id) {

        return items.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst()
                .map(item ->
                        new ResponseEntity<>(
                                item,
                                HttpStatus.OK))
                .orElse(
                        new ResponseEntity<>(
                                HttpStatus.NOT_FOUND));
    }

    // POST tạo mới
    @PostMapping(
            produces={
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE
            }
    )
    public ResponseEntity<Item> createItem(
            @RequestBody Item item){

        item.setId(
                nextId.getAndIncrement());

        items.add(item);

        return new ResponseEntity<>(
                item,
                HttpStatus.CREATED);
    }

    // PUT cập nhật
    @PutMapping(
            value="/{id}",
            produces={
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE
            }
    )
    public ResponseEntity<Item> updateItem(
            @PathVariable Long id,
            @RequestBody Item item){

        Optional<Item> existingItem=
                items.stream()
                        .filter(i->i.getId().equals(id))
                        .findFirst();

        if(existingItem.isPresent()){

            Item update=
                    existingItem.get();

            update.setName(
                    item.getName());

            update.setQuantity(
                    item.getQuantity());

            return new ResponseEntity<>(
                    update,
                    HttpStatus.OK);
        }

        return new ResponseEntity<>(
                HttpStatus.NOT_FOUND);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(
            @PathVariable Long id){

        Optional<Item> existingItem=
                items.stream()
                        .filter(i->i.getId().equals(id))
                        .findFirst();

        if(existingItem.isPresent()){

            items.remove(
                    existingItem.get());

            return new ResponseEntity<>(
                    HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(
                HttpStatus.NOT_FOUND);
    }
}
