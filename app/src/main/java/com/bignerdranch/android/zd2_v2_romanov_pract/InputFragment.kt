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
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import kotlinx.coroutines.launch
import org.json.JSONObject

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [InputFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class InputFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    lateinit var queryButton: Button
    lateinit var queryText : EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        queryButton = view.findViewById(R.id.queryBtn)

        queryButton.setOnClickListener{
            GetResult(view)
        }

    }

    fun GetResult(view: View)
    {
        val apiKey = "&apiKey=d7941dceb122401d84919919eb0e2034"
        val url = "https://api.spoonacular.com/recipes/complexSearch?"
        val nutrition = "&addRecipeNutrition=true"
        var query = ""

        Dependencies.init(requireContext())

        queryText = view.findViewById(R.id.queryText)
        if (queryText.text.isNullOrEmpty())
        {
            val alert = AlertDialog.Builder(requireContext())
                .setTitle("Ошибка")
                .setMessage("Введите название блюда")
                .setPositiveButton("OK",null)
                .create()
                .show()
            return
        }

        query = "query="+queryText.text.toString()

        val fullQuery = url+query+nutrition+apiKey

        val queue = Volley.newRequestQueue(requireContext())
        val stringRequest = StringRequest(
            Request.Method.GET,
            fullQuery,
            { response ->
                lifecycleScope.launch {
                    try {
                        val obj = JSONObject(response)
                        val results = obj.getJSONArray("results")

                        if (results == null || results.length() == 0) {
                            Log.d("MyLog", "Ничего не найдено по запросу: $id")
                            return@launch
                        }

                        // чистка таблицы
                        Dependencies.recipeRepository.getRecipes()
                            .forEach { Dependencies.recipeRepository.deleteRecipe(it) }





                        //  выбирает, что меньше 10 или длина списка объектов
                        val count = minOf(10, results.length())

                        for (i in 0 until count) {
                            val resultsObj = results.getJSONObject(i)

                            val title = resultsObj.getString("title")
                            val recipeId = resultsObj.getString("id")

                            val nutritionObj = resultsObj.getJSONObject("nutrition")
                            val nutrientsArray = nutritionObj.getJSONArray("nutrients")

                            var calories = 0.0
                            var protein = 0.0

                            for (j in 0 until nutrientsArray.length())
                            {
                                val nutrient = nutrientsArray.getJSONObject(j)
                                when(nutrient.getString("name")){
                                    "Calories" -> calories = nutrient.getDouble("amount")
                                    "Protein" -> protein = nutrient.getDouble("amount")
                                }
                            }


                            val recipe = Recipe(recipeId,title,calories,protein)
                            Dependencies.recipeRepository.updateOrInsertRecipe(recipe)

                        }

                        Log.d("MyLog", "Сохранено рецептов: $count")

                        // переходим на OutputFragment
                        parentFragmentManager.beginTransaction()
                            .replace(R.id.fragmentContainer, OutputFragment())
                            .addToBackStack(InputFragment::class.java.simpleName)
                            .commit()

                    } catch (e: Exception) {
                        Log.d("MyLog", "JSON Parsing error: ${e.message}")
                    }
                }
            },
            {
                Log.d("MyLog", "Volley error: $it")

            }
        )
        queue.add(stringRequest)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_input, container, false)
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment InputFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            InputFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}