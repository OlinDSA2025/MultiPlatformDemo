package edu.datastructures.heapdemo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform