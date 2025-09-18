package com.example.kmp_grpc_duplicate_dex_demo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform