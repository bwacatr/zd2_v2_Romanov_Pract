package com.bignerdranch.android.zd2_v2_romanov_pract

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RecipeAdapter (
    val recipes : MutableList<Recipe>) : RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder>()
{
        inner class RecipeViewHolder(view : View) : RecyclerView.ViewHolder(view)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecipeViewHolder {

        val view = LayoutInflater.from(parent.context).inflate(R.layout.recipe_element,parent,false)
        return RecipeViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecipeViewHolder, position: Int) {
        holder.itemView.findViewById<TextView>(R.id.titlePage).apply{
            text = recipes[position].title
        }

        holder.itemView.findViewById<TextView>(R.id.pageId).apply{
            text = context.getString(R.string.pageId) + recipes[position].pageId
        }

        holder.itemView.findViewById<TextView>(R.id.elementId).apply{
            text = recipes[position].id.toString()
        }

        holder.itemView.findViewById<TextView>(R.id.calories).apply{
            text = context.getString(R.string.calories) + recipes[position].calories.toString()
        }

        holder.itemView.findViewById<TextView>(R.id.protein).apply{
            text = context.getString(R.string.protein) + recipes[position].protein.toString()
        }


    }
    override fun getItemCount() : Int {
        return recipes.size
    }

    fun useList(newRecipes: List<Recipe>)
    {
        recipes.clear()
        newRecipes.forEach{ recipes.add(it)}
        notifyDataSetChanged()
    }

    }
