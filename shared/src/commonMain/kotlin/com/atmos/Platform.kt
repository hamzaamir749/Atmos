package com.atmos

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
