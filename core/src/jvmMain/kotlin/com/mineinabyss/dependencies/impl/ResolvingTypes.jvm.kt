package com.mineinabyss.dependencies.impl

private val resolving = ThreadLocal.withInitial { mutableSetOf<Any>() }

internal actual fun resolvingOnCurrentThread(): MutableSet<Any> = resolving.get()
