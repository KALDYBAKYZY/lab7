package com.example.lab7.service;

import com.example.lab7.dto.RecipeDTO;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public interface RecipeService {
    List<RecipeDTO> getRecipes();
    RecipeDTO getRecipe(Long id);
    RecipeDTO addRecipe(RecipeDTO dto);
    RecipeDTO updateRecipe(Long id, RecipeDTO dto);
    boolean deleteRecipe(Long id);
}
