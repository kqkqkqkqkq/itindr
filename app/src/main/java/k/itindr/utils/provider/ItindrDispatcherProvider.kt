package k.itindr.utils.provider

import kotlinx.coroutines.Dispatchers

class ItindrDispatcherProvider : DispatcherProvider {
    override val main = Dispatchers.Main
    override val io = Dispatchers.IO
    override val default = Dispatchers.Default
    override val unconfined = Dispatchers.Unconfined
}
