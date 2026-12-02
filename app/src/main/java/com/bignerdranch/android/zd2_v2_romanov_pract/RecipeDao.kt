package com.bignerdranch.android.zd2_v2_romanov_pract

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert

@Dao

interface RecipeDao {

    @Upsert
    fun updateOrInsertRecipe(recipe: Recipe)

    @Delete
    fun deleteRecipe(recipe: Recipe)

    @Query("DELETE FROM recipe WHERE id = :id")
    fun deleteRecipeById(id:Int)

    @Query("SELECT * FROM recipe")
    fun getRecipes(): List<Recipe>


}