package com.shortflix.app.data

data class Movie(
    val id: Int,
    val title: String,
    val genre: String,
    val description: String,
    val posterUrl: String,
    val videoUrl: String
)

val sampleMovies = listOf(
    Movie(
        id = 1,
        title = "Skyline Chase",
        genre = "Action",
        description = "An ex-pilot must outrun a rogue AI before the city grid collapses.",
        posterUrl = "https://images.unsplash.com/photo-1489599849927-2ee91cede3ba?auto=format&fit=crop&w=800&q=80",
        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"
    ),
    Movie(
        id = 2,
        title = "Glass Harbor",
        genre = "Drama",
        description = "A journalist uncovers a family secret in a fading coastal town.",
        posterUrl = "https://images.unsplash.com/photo-1478720568477-152d9b164e26?auto=format&fit=crop&w=800&q=80",
        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4"
    ),
    Movie(
        id = 3,
        title = "Neon Circuit",
        genre = "Sci-Fi",
        description = "In a neon megacity, a coder discovers memories can be rewritten.",
        posterUrl = "https://images.unsplash.com/photo-1517604931442-7e0c8ed2963c?auto=format&fit=crop&w=800&q=80",
        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4"
    )
)
