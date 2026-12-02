package com.bignerdranch.android.zd2_v2_romanov_pract

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RecipeRepository(private val recipeDao: RecipeDao) {
    suspend fun updateOrInsertRecipe(recipe: Recipe){
        withContext(Dispatchers.IO){
            recipeDao.updateOrInsertRecipe(recipe)
        }
    }

    suspend fun getRecipes() : List<Recipe>{
        return withContext(Dispatchers.IO){
            return@withContext recipeDao.getRecipes()
        }
    }

    suspend fun deleteRecipe(recipe: Recipe) {
        withContext(Dispatchers.IO) {
            recipeDao.deleteRecipe(recipe)
        }
    }

    suspend fun deleteRecipeById(id: Int) {
        withContext(Dispatchers.IO) {
            recipeDao.deleteRecipeById(id)
        }
    }
}