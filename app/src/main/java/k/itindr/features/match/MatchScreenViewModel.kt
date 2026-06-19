package k.itindr.features.match

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import ru.k.domain_chat.ChatsRepository
import javax.inject.Inject

class MatchScreenViewModel @Inject constructor (
    private val chatsRepository: ChatsRepository,
): ViewModel() {


    fun onCreateNewChat(
        matchedUserId: String,
        navigateToNewChat: (String) -> Unit,
    ) {
        viewModelScope.launch {
            chatsRepository.createNewChat(matchedUserId).onSuccess {
//                navigateToNewChat()
            }.onFailure {

            }
        }
    }
}
