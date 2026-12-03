package com.bignerdranch.android.zd2_v2_romanov_pract
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity

data class Recipe(val pageId:String, val title: String, val calories : Double,val protein : Double, @PrimaryKey(autoGenerate = true) val id: Int = 0)
