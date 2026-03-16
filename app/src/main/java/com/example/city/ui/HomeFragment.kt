package com.example.city.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.navigation.fragment.findNavController
import com.example.city.R
import com.example.city.adapter.RecommendationAdapter
import com.example.city.model.Recommendation

class HomeFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: RecommendationAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        adapter = RecommendationAdapter(getMockRecommendations()) { recommendation ->
            val bundle = Bundle().apply {
                putInt("recommendationId", recommendation.id)
            }

            // Используем findNavController для навигации
            findNavController().navigate(R.id.detailFragment, bundle)
        }

        recyclerView.adapter = adapter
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
                4, "Ресторан 'Вкусно'", "Ресторан русской кухни",
                R.drawable.ic_restaurant, "Рестораны",
                "ул. Центральная, 15", "12:00 - 23:00", 4.4f
            ),
            Recommendation(
                5, "Музей искусств", "Художественный музей",
                R.drawable.ic_museum, "Музеи",
                "ул. Музейная, 10", "11:00 - 19:00", 4.5f
            )
        )
    }
}