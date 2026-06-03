package k.itindr.datastore.token

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import k.itindr.datastore.token.entity.TokenDso
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TokenStore @Inject constructor(
    private val context: Context,
) {

    private val Context.tokenStore by dataStore(
        fileName = TOKEN_PREFERENCES_STORE,
        serializer = TokenPreferencesSerializer,
    )

    val tokenStore: DataStore<TokenDso> by lazy {
        context.tokenStore
    }

    companion object {
        const val TOKEN_PREFERENCES_STORE = "TOKEN_STORE"
    }
}
