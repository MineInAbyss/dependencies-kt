package com.mineinabyss.dependencies.impl

private val resolving = mutableSetOf<Any>()

internal actual fun resolvingOnCurrentThread(): MutableSet<Any> = resolving
