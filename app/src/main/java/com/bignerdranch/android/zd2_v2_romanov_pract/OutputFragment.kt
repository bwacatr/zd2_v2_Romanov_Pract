package com.bignerdranch.android.zd2_v2_romanov_pract

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [OutputFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class OutputFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    lateinit var adapter : RecipeAdapter
    lateinit var recyclerView : RecyclerView

    lateinit var deleteBtn : Button
    lateinit var upsertBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_output, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?)
    {
        super.onViewCreated(view, savedInstanceState)
        Dependencies.init(requireContext())




        recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)

        var recipes :List<Recipe> = emptyList()
        adapter = RecipeAdapter(mutableListOf())
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        lifecycleScope.launch{
            recipes = Dependencies.recipeRepository.getRecipes()
            Log.d("MyLog", "Loaded ${recipes.size} recipes from DB")
            adapter.useList(recipes)

        }

        upsertBtn = view.findViewById(R.id.UpsertBtn)


        upsertBtn.setOnClickListener {

            if (view.findViewById<EditText>(R.id.enterId).text.toString().isBlank() ||
                view.findViewById<EditText>(R.id.enterTitle).text.toString().isBlank() ||
                view.findViewById<EditText>(R.id.enterPageId).text.toString().isBlank() ||
                view.findViewById<EditText>(R.id.enterProtein).text.toString().isBlank() ||
                view.findViewById<EditText>(R.id.enterCalories).text.toString().isBlank())
            {
                val alert = AlertDialog.Builder(requireContext())
                    .setTitle("Ошибка")
                    .setMessage("Заполните все поля")
                    .setPositiveButton("OK", null)
                    .create()
                    .show()
                return@setOnClickListener
            }

            val recipeId: Int = view.findViewById<EditText>(R.id.enterId).text.toString().toInt()
            val recipeTitle = view.findViewById<EditText>(R.id.enterTitle).text.toString()
            val recipePageId = view.findViewById<EditText>(R.id.enterPageId).text.toString()

            val caloriesText = view.findViewById<EditText>(R.id.enterCalories).text.toString()
            val proteinText = view.findViewById<EditText>(R.id.enterProtein).text.toString()

            if (caloriesText.toDoubleOrNull() == null || proteinText.toDoubleOrNull() == null )
            {
                return@setOnClickListener
            }



            val recipe = Recipe(recipePageId,recipeTitle,caloriesText.toDouble(),proteinText.toDouble(),recipeId)

            lifecycleScope.launch {
                Dependencies.recipeRepository.updateOrInsertRecipe(recipe)
                adapter.useList(Dependencies.recipeRepository.getRecipes())
                adapter.notifyDataSetChanged()

            }

        }

        deleteBtn = view.findViewById(R.id.DeleteBtn)


        deleteBtn.setOnClickListener {

            if (  view.findViewById<EditText>(R.id.enterId).text.toString().isBlank()  )
            {
                val alert = AlertDialog.Builder(requireContext())
                    .setTitle("Ошибка")
                    .setMessage("Введите id элемента")
                    .setPositiveButton("OK", null)
                    .create()
                    .show()
                return@setOnClickListener
            }
            val recipeId: Int = view.findViewById<EditText>(R.id.enterId).text.toString().toInt()



            lifecycleScope.launch {
                Dependencies.recipeRepository.deleteRecipeById(recipeId)
                adapter.useList(Dependencies.recipeRepository.getRecipes())
                adapter.notifyDataSetChanged()
            }

        }
    }
    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment OutputFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            OutputFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}