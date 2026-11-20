package CompactChat

import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style
import java.util.Optional

object PowderChest {
    private val Messages = setOf(
        "You uncovered a treasure chest!",
        "You have successfully picked the lock on this chest!",
        "You received 1 Wishing Compass.",
        "You received 1 Ascension Rope.",
        "You received 1 Oil Barrel.",
    )
    private var InsideRewards = false

    @JvmStatic fun Hide(Message: Component): Boolean {
        val Text = ChatFormatting.stripFormatting(Message.string).orEmpty().trim()
        if (Text == "▬".repeat(64) && IsChestColour(Message)) {
            InsideRewards = !InsideRewards
            return true
        }
        return InsideRewards || Text in Messages
    }

    private fun IsChestColour(Message: Component): Boolean {
        val Colour = Message.visit({ Style, _ -> Optional.ofNullable(Style.color?.serialize()) }, Style.EMPTY).orElse(Message.string.take(2))
        return Colour in setOf("yellow", "light_purple", "§e", "§d")
    }
}
