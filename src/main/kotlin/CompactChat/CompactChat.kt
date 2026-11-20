package CompactChat

import CompactChat.Mixins.ChatComponentAccessor
import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component

object CompactChat {
    private val Counts = HashMap<Component, Int>()

    @JvmStatic fun Compact(Chat: ChatComponentAccessor, Message: Component): Component {
        val Text = ChatFormatting.stripFormatting(Message.string).orEmpty()
        if (Text.isBlank() || Text.all { it in "-=▬" }) return Message
        val Count = Counts.remove(Message) ?: 1
        val Previous = WithCount(Message, Count)
        if (!Chat.AllMessages().removeIf { it.content() == Previous }) return Message
        Chat.RefreshTrimmedMessages()
        Counts[Message] = Count + 1
        return WithCount(Message, Count + 1)
    }

    private fun WithCount(Message: Component, Count: Int) =
        if (Count == 1) Message else Message.copy().append(Component.literal(" ($Count)").withStyle(ChatFormatting.GRAY))
}
