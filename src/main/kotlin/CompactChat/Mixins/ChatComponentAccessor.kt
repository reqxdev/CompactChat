package CompactChat.Mixins

import net.minecraft.client.gui.components.ChatComponent
import net.minecraft.client.multiplayer.chat.GuiMessage
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.gen.Accessor
import org.spongepowered.asm.mixin.gen.Invoker

@Mixin(ChatComponent::class)
interface ChatComponentAccessor {
    @Accessor("allMessages") fun AllMessages(): MutableList<GuiMessage>
    @Invoker("refreshTrimmedMessages") fun RefreshTrimmedMessages()
}
