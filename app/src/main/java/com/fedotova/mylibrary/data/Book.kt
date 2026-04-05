package com.fedotova.mylibrary.data

import androidx.annotation.DrawableRes
import com.fedotova.mylibrary.R

data class Book(
    val id: String,
    @DrawableRes val imageId: Int,
    val title: String,
    val author: String,
    val year: Int,
    val synopsis: String
)

val listOfBooks = listOf(
    Book(
        id = "1",
        imageId = R.drawable.book_cover_1,
        title = "Divine Heresy",
        author = "Polypheus H.",
        year = 2022,
        synopsis = "What happens when the universe starts falling apart at the seams," +
                "and an angel and a human get stolen from Heaven?"
    ),
    Book(
        id = "2",
        imageId = R.drawable.book_cover_2,
        title = "Rekindle",
        author = "Polypheus H.",
        year = 2020,
        synopsis = "Three half human hybrids with barely controllable homicidal urges meet on accident" +
                "and decide to work together to find a way to get a hold of themselves, all while" +
                "navigating a post-apocalyptic world filled with danger and backstabbing." +
                "What could possibly go wrong?"
    ),
    Book(
        id = "3",
        imageId = R.drawable.book_cover_3,
        title = "A Field Of Flowers",
        author = "Polypheus H.",
        year = 2025,
        synopsis = "The story of the first Angel to fall from Grace... One who can't seem to shake" +
                "this young human parasite off of himself. So they make a bet: if the kid can make him" +
                "see the good in humanity, he'll change his ways. If not... Well, best not to think about it."
    ),
    Book(
        id = "4",
        imageId = R.drawable.book_cover_4,
        title = "Sentimentality",
        author = "Polypheus H.",
        year = 2023,
        synopsis = "Three friends, all from different upbringings and troubles," +
                "get teleported into a strange, other world... Will they be able to survive" +
                "with monsters breathing down their necks?"
    ),
    Book(
        id = "5",
        imageId = R.drawable.book_cover_5,
        title = "In The Blink Of An Eye",
        author = "Polypheus H.",
        year = 2026,
        synopsis = "Disappearances and paranormal activity has been happening around a small town in America." +
                "And who's a better choice to investigate these occurrences than a famous model and a tech store worker?"
    )
)