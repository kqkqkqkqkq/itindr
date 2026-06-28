@file:Suppress("PackageName")
package ru.k.core_network

import kotlinx.serialization.json.Json

val itindrJson = Json {
    ignoreUnknownKeys = true
    isLenient = true
    encodeDefaults = true
    explicitNulls = false
    coerceInputValues = true
}
