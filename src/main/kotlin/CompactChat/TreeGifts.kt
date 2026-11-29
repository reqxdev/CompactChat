package CompactChat

import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style
import java.util.Optional

object TreeGifts {
    private val Divider = "▬".repeat(64)
    private var Inside = false

    @JvmStatic fun Hide(Message: Component): Boolean {
        val Text = ChatFormatting.stripFormatting(Message.string).orEmpty().trim()
        if (Text == Divider) {
            if (Inside) {
                Inside = false
                return true
            }
            Inside = IsGiftColour(Message)
            return Inside
        }
        if (Text == "TREE GIFT") Inside = true
        return Inside
    }

    private fun IsGiftColour(Message: Component): Boolean {
        val Colour = Message.visit({ Style, _ -> Optional.ofNullable(Style.color?.serialize()) }, Style.EMPTY).orElse(Message.string.take(2))
        return Colour == "dark_green" || Colour == "§2"
    }
}
