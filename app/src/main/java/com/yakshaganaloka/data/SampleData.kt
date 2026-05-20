package com.yakshaganaloka.data

import java.util.Date

val sampleMelas = listOf(
    Mela("1", "Saligrama Mela", "Legendary troupe known for traditional style"),
    Mela("2", "Dharmasthala Mela", "One of the oldest and most popular melas"),
    Mela("3", "Perdoor Mela", "Renowned for its artists and performances")
)

val samplePerformances = listOf(
    Performance("p1", "1", "Saligrama Mela", "Udupi", date = Date(), type = "Bayalata"),
    Performance("p2", "2", "Dharmasthala Mela", "Mangalore", date = Date(), type = "Harake Seve"),
    Performance("p3", "3", "Perdoor Mela", "Kundapura", date = Date(), type = "Bayalata")
)

val sampleArtists = listOf(
    Artist("a1", "Siddakatte Chennappa Shetty", "Bhagavata", "Legendary Bhagavata known for his voice"),
    Artist("a2", "Chittani Ramachandra Hegde", "Veshadhari", "Padma Shri awardee, famous for Bhasmasura role"),
    Artist("a3", "Kondadakuli Ramachandra Hegde", "Veshadhari", "Famous for his powerful roles")
)
