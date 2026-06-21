package k.itindr.features.match

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import ru.k.domain_chat.ChatsRepository
import ru.k.domain_chat.usecase.CreateNewChatUseCase
import ru.k.domain_chat.usecase.SendMessageToChatUseCase
import javax.inject.Inject

class MatchScreenViewModel @Inject constructor(
    private val createNewChatUseCase: CreateNewChatUseCase,
) : ViewModel() {

    fun onCreateNewChat(
        matchedUserId: String,
        navigateToNewChat: (String) -> Unit,
    ) {
        viewModelScope.launch {
            createNewChatUseCase(matchedUserId).onSuccess { chat ->
                navigateToNewChat(chat.id)
            }.onFailure {

            }
        }
    }
}
