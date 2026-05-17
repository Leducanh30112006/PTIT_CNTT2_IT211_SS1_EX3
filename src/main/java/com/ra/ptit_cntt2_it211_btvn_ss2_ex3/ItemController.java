package com.ra.ptit_cntt2_it211_btvn_ss2_ex3;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/items")
public class ItemController {

    private List<Item> inventory = new ArrayList<>();

    // Model với annotation để hỗ trợ XML
    static class Item {
        private Long id;
        private String name;
        private Integer quantity;

        public Item() {}
        public Item(Long id, String name, Integer quantity) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
        }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
    }

    // 1. GET ALL (Hỗ trợ kiểm thử Content Negotiation)
    @GetMapping(produces = {"application/json", "application/xml"})
    public List<Item> getAllItems() {
        return inventory;
    }

    // 2. GET BY ID - Xử lý 404
    @GetMapping("/{id}")
    public ResponseEntity<Item> getItem(@PathVariable Long id) {
        return inventory.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst()
                .map(item -> ResponseEntity.ok(item))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // 3. POST - Trả về 201 Created
    @PostMapping
    public ResponseEntity<Item> createItem(@RequestBody Item item) {
        inventory.add(item);
        return new ResponseEntity<>(item, HttpStatus.CREATED);
    }

    // 4. PUT - Cập nhật hoặc 404
    @PutMapping("/{id}")
    public ResponseEntity<Item> updateItem(@PathVariable Long id, @RequestBody Item itemUpdates) {
        for (Item item : inventory) {
            if (item.getId().equals(id)) {
                item.setName(itemUpdates.getName());
                item.setQuantity(itemUpdates.getQuantity());
                return ResponseEntity.ok(item);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // 5. DELETE - Trả về 204 No Content hoặc 404
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        boolean removed = inventory.removeIf(i -> i.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build(); // Status 204
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}