package com.example.lab7.controller;

import com.example.lab7.dto.RecipeDTO;
import com.example.lab7.service.RecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/recipes")
public class RecipeController {
    private final RecipeService recipeService;
    @GetMapping
    public ResponseEntity<?> getRecipes(){
        List<RecipeDTO> recipes = recipeService.getRecipes();
        if (recipes.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else{
            return ResponseEntity.ok(recipes);
        }
    }
    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getRecipe(@PathVariable Long id){
        RecipeDTO recipe = recipeService.getRecipe(id);
        if (Objects.isNull(recipe)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else{
            return ResponseEntity.ok(recipe);
        }
    }
    @PostMapping
    public ResponseEntity<?> addRecipe(@RequestBody RecipeDTO recipeDTO){
        RecipeDTO savedRecipe = recipeService.addRecipe(recipeDTO);
        return new ResponseEntity<>(savedRecipe, HttpStatus.CREATED);
    }
    @PutMapping(value = "/{id}")
    public ResponseEntity<?> updateRecipe(@PathVariable Long id, @RequestBody RecipeDTO recipeDTO){
        RecipeDTO updatedRecipe = recipeService.updateRecipe(id, recipeDTO);

        if (Objects.isNull(updatedRecipe)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else{
            return ResponseEntity.ok(updatedRecipe);
        }
    }
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deleteRecipe(@PathVariable Long id){
        boolean deleted = recipeService.deleteRecipe(id);

        if (deleted){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
