package com.pluralsight.foodtruck.controllers;

import com.pluralsight.foodtruck.models.MenuItem;
import com.pluralsight.foodtruck.service.MenuItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/menu-items")
@CrossOrigin
public class MenuItemController {
    private MenuItemService menuItemService;

    public MenuItemController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    @GetMapping
    public List<MenuItem> getAll() {
        return menuItemService.getAll();
    }

   @GetMapping("/{id}")
    public MenuItem getById(@PathVariable int id) {
        MenuItem item = menuItemService.getById(id);
        if(item == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No menu item with id " + id);
        }
        return item;
    }

    @PostMapping
    public ResponseEntity<MenuItem> create(@RequestBody MenuItem menuItem) {
        MenuItem saved = menuItemService.create(menuItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public MenuItem update(@PathVariable int id, @RequestBody MenuItem menuItem) {
       MenuItem updated = menuItemService.update(id, menuItem);
       if (updated == null){
           throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No menu item with id " + id);
       }
       return updated;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        if (menuItemService.getById(id) == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No menu item with id " + id);
        }
        menuItemService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
