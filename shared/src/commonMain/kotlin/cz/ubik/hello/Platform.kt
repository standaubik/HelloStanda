package cz.ubik.hello

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
