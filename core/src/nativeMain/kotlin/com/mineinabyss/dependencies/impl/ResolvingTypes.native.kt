package com.mineinabyss.dependencies.impl

import kotlin.native.concurrent.ThreadLocal

@ThreadLocal
private val resolving = mutableSetOf<Any>()

internal actual fun resolvingOnCurrentThread(): MutableSet<Any> = resolving
