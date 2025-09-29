package com.goharsha.kmptasksofaffirmation

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform