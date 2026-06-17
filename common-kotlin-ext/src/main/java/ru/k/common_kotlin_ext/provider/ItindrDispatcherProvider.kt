package ru.k.common_kotlin_ext.provider

import kotlinx.coroutines.Dispatchers
import javax.inject.Inject

class ItindrDispatcherProvider @Inject constructor() : DispatcherProvider {
    override val main = Dispatchers.Main
    override val io = Dispatchers.IO
    override val default = Dispatchers.Default
    override val unconfined = Dispatchers.Unconfined
}
