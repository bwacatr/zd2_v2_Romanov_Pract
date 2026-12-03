package com.bignerdranch.android.zd2_v2_romanov_pract

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Recipe::class],
    version = 2
)

abstract class RecipeDatabase: RoomDatabase() {
    abstract fun getRecipeDao() : RecipeDao
}

object Dependencies {

    private lateinit var  applicationContext: Context

    fun init(context: Context)
    {
        applicationContext = context
    }

    private  val recipeDatabase: RecipeDatabase by lazy {
        Room.databaseBuilder(applicationContext, RecipeDatabase::class.java, "database.db")
            .fallbackToDestructiveMigration()
            .build()
    }

    val recipeRepository: RecipeRepository by lazy {
        RecipeRepository(recipeDatabase.getRecipeDao())
    }
}