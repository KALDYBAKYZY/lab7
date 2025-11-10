package com.example.lab7.service.impl;

import com.example.lab7.dto.RecipeDTO;
import com.example.lab7.model.Recipe;
import com.example.lab7.repository.RecipeRepository;
import com.example.lab7.service.RecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class RecipeServiceImpl implements RecipeService {
    private final RecipeRepository recipeRepository;
    @Override
    public List<RecipeDTO> getRecipes() {
        List<Recipe> recipes = recipeRepository.findAll();
        List<RecipeDTO> recipesDTO = new ArrayList<>();
        recipes.forEach(recipe -> {
            RecipeDTO recipeDTO = toDTO(recipe);
            recipesDTO.add(recipeDTO);
        });
        return recipesDTO;
    }
    @Override
    public RecipeDTO getRecipe(Long id) {
        Recipe recipe = recipeRepository.findById(id).orElse(null);
        if (Objects.isNull(recipe)) {
            return null;
        }
        return toDTO(recipe);
    }
    @Override
    public RecipeDTO addRecipe(RecipeDTO dto) {
        Recipe recipe = toEntity(dto);
        Recipe saved = recipeRepository.save(recipe);
        return toDTO(saved);
    }
    @Override
    public RecipeDTO updateRecipe(Long id, RecipeDTO dto) {
        Recipe recipe = recipeRepository.findById(id).orElse(null);
        if (recipe == null) {
            return null;
        }
        recipe.setTitle(dto.getTitle());
        recipe.setIngredients(dto.getIngredients());
        recipe.setCookingTime(dto.getCookingTime());
        recipe.setInstructions(dto.getInstructions());
        Recipe updated = recipeRepository.save(recipe);
        return toDTO(updated);
    }
    @Override
    public boolean deleteRecipe(Long id) {
        if (recipeRepository.existsById(id)) {
            recipeRepository.deleteById(id);
            return true;
        }
        return false;
    }
    private RecipeDTO toDTO(Recipe recipe){
        RecipeDTO recipeDTO = RecipeDTO
                .builder()
                .id(recipe.getId())
                .title(recipe.getTitle())
                .ingredients(recipe.getIngredients())
                .cookingTime(recipe.getCookingTime())
                .instructions(recipe.getInstructions())
                .build();
        return recipeDTO;
    }
    private Recipe toEntity(RecipeDTO dto) {
        Recipe recipe = new Recipe();
        recipe.setId(dto.getId());
        recipe.setTitle(dto.getTitle());
        recipe.setIngredients(dto.getIngredients());
        recipe.setCookingTime(dto.getCookingTime());
        recipe.setInstructions(dto.getInstructions());
        return recipe;
    }
}
