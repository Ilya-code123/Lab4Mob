package com.example.city.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.city.R
import com.example.city.model.Recommendation
import androidx.navigation.fragment.findNavController

class DetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recommendationId = arguments?.getInt("recommendationId") ?: 1
        val recommendation = getRecommendationById(recommendationId)

        val ivIcon: ImageView = view.findViewById(R.id.ivDetailIcon)
        val tvTitle: TextView = view.findViewById(R.id.tvDetailTitle)
        val tvDescription: TextView = view.findViewById(R.id.tvDetailDescription)
        val tvAddress: TextView = view.findViewById(R.id.tvDetailAddress)
        val tvHours: TextView = view.findViewById(R.id.tvDetailHours)
        val ratingBar: RatingBar = view.findViewById(R.id.ratingBar)

        recommendation?.let {
            ivIcon.setImageResource(it.iconRes)
            tvTitle.text = it.title
            tvDescription.text = it.description
            tvAddress.text = "Адрес: ${it.address}"
            tvHours.text = "Часы работы: ${it.workingHours}"
            ratingBar.rating = it.rating
        }
    }

    private fun getRecommendationById(id: Int): Recommendation? {
        return getMockRecommendations().find { it.id == id }
    }

    private fun getMockRecommendations(): List<Recommendation> {
        return listOf(
            Recommendation(
                1, "Кремль", "Древняя крепость в центре города. Уникальный архитектурный памятник, включенный в список Всемирного наследия ЮНЕСКО. На территории находятся соборы, дворцы и музеи.",
                R.drawable.ic_attraction, "Достопримечательности",
                "ул. Кремлевская, 1", "10:00 - 18:00 (вт-вс)", 4.8f
            ),
            Recommendation(
                2, "Театр оперы и балета", "Главный театр города с богатой историей. Здесь проходят оперные и балетные постановки, концерты классической музыки.",
                R.drawable.ic_theater, "Достопримечательности",
                "Театральная пл., 2", "12:00 - 20:00 (ежедневно)", 4.6f
            ),
            Recommendation(
                3, "Центральный парк", "Парк для прогулок и отдыха. Идеальное место для семейного отдыха: аттракционы, кафе, велодорожки, пруд с лодками.",
                R.drawable.ic_park, "Парки",
                "ул. Парковая, 5", "Круглосуточно", 4.7f
            ),
            Recommendation(
                4, "Ресторан 'Вкусно'", "Ресторан русской кухни с авторским меню. Интерьер в традиционном стиле, живая музыка по вечерам.",
                R.drawable.ic_restaurant, "Рестораны",
                "ул. Центральная, 15", "12:00 - 23:00 (пн-вс)", 4.4f
            ),
            Recommendation(
                5, "Музей искусств", "Художественный музей с коллекцией живописи от икон до авангарда. Регулярно проводятся выставки современных художников.",
                R.drawable.ic_museum, "Музеи",
                "ул. Музейная, 10", "11:00 - 19:00 (вт-вс)", 4.5f
            )
        )
    }
}