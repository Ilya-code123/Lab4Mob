package com.example.city.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.navigation.fragment.findNavController  // Добавить этот импорт
import com.example.city.R
import com.example.city.adapter.RecommendationAdapter
import com.example.city.model.Recommendation

class CategoryFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: RecommendationAdapter
    private lateinit var tvEmpty: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_category, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recyclerView)
        tvEmpty = view.findViewById(R.id.tvEmpty)

        val category = arguments?.getString("category") ?: ""

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val recommendations = getRecommendationsByCategory(category)

        if (recommendations.isEmpty()) {
            recyclerView.visibility = View.GONE
            tvEmpty.visibility = View.VISIBLE
            tvEmpty.text = "Нет рекомендаций в категории $category"
        } else {
            recyclerView.visibility = View.VISIBLE
            tvEmpty.visibility = View.GONE

            adapter = RecommendationAdapter(recommendations) { recommendation ->
                val bundle = Bundle().apply {
                    putInt("recommendationId", recommendation.id)
                }
                findNavController().navigate(R.id.detailFragment, bundle)  // Теперь работает
            }
            recyclerView.adapter = adapter
        }
    }

    private fun getRecommendationsByCategory(category: String): List<Recommendation> {
        return getMockRecommendations().filter { it.category == category }
    }

    private fun getMockRecommendations(): List<Recommendation> {
        return listOf(
            Recommendation(
                1, "Кремль", "Древняя крепость в центре города",
                R.drawable.ic_attraction, "Достопримечательности",
                "ул. Кремлевская, 1", "10:00 - 18:00", 4.8f
            ),
            Recommendation(
                2, "Театр оперы и балета", "Главный театр города",
                R.drawable.ic_theater, "Достопримечательности",
                "Театральная пл., 2", "12:00 - 20:00", 4.6f
            ),
            Recommendation(
                3, "Центральный парк", "Парк для прогулок и отдыха",
                R.drawable.ic_park, "Парки",
                "ул. Парковая, 5", "Круглосуточно", 4.7f
            ),
            Recommendation(
                4, "Парк Горького", "Центральный парк культуры",
                R.drawable.ic_park, "Парки",
                "ул. Парковая, 10", "08:00 - 22:00", 4.6f
            ),
            Recommendation(
                5, "Ресторан 'Вкусно'", "Ресторан русской кухни",
                R.drawable.ic_restaurant, "Рестораны",
                "ул. Центральная, 15", "12:00 - 23:00", 4.4f
            ),
            Recommendation(
                6, "Кофейня 'Арома'", "Уютная кофейня",
                R.drawable.ic_cafe, "Рестораны",
                "ул. Кофейная, 7", "09:00 - 21:00", 4.3f
            ),
            Recommendation(
                7, "Пиццерия 'Италия'", "Итальянская пицца",
                R.drawable.ic_restaurant, "Рестораны",
                "ул. Пиццейная, 3", "11:00 - 23:00", 4.2f
            ),
            Recommendation(
                8, "Музей искусств", "Художественный музей",
                R.drawable.ic_museum, "Музеи",
                "ул. Музейная, 10", "11:00 - 19:00", 4.5f
            ),
            Recommendation(
                9, "Исторический музей", "Музей истории города",
                R.drawable.ic_museum, "Музеи",
                "ул. Историческая, 5", "10:00 - 18:00", 4.7f
            ),
            Recommendation(
                10, "Музей космонавтики", "Музей космоса",
                R.drawable.ic_museum, "Музеи",
                "пр. Космонавтов, 20", "10:00 - 19:00", 4.8f
            )
        )
    }
}