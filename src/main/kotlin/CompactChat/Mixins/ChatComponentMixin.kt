package CompactChat.Mixins

import CompactChat.CompactChat
import CompactChat.PowderChest
import CompactChat.TreeGifts
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod
import com.llamalad7.mixinextras.injector.wrapoperation.Operation
import net.minecraft.client.gui.components.ChatComponent
import net.minecraft.client.multiplayer.chat.GuiMessageSource
import net.minecraft.client.multiplayer.chat.GuiMessageTag
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.MessageSignature
import org.spongepowered.asm.mixin.Mixin

@Mixin(ChatComponent::class)
abstract class ChatComponentMixin {
    @WrapMethod(method = ["addMessage"])
    private fun `compactchat$AddMessage`(Message: Component, Signature: MessageSignature?, Source: GuiMessageSource, Tag: GuiMessageTag?, Original: Operation<Void>) {
        if (!PowderChest.Hide(Message) && !TreeGifts.Hide(Message)) Original.call(CompactChat.Compact(this as Any as ChatComponentAccessor, Message), Signature, Source, Tag)
    }
}
