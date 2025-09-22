package me.zaksen.se.event

import net.minestom.server.MinecraftServer
import net.minestom.server.coordinate.Pos
import net.minestom.server.entity.GameMode
import net.minestom.server.event.player.AsyncPlayerConfigurationEvent
import net.minestom.server.instance.Instance

object DefaultHandlers {
    private val mainNode = MinecraftServer.getGlobalEventHandler()

    fun setupGlobalHandlers(lobbyInstance: Instance) {
        mainNode.addListener(AsyncPlayerConfigurationEvent::class.java) { event ->
            event.spawningInstance = lobbyInstance
            event.player.respawnPoint = Pos(8.5, -60.0, 8.5)
            event.player.gameMode = GameMode.ADVENTURE
        }
    }
}