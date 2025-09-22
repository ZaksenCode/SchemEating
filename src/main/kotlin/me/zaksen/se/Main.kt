package me.zaksen.se

import me.zaksen.se.command.ReadyCommand
import me.zaksen.se.event.DefaultHandlers
import net.hollowcube.polar.PolarLoader
import net.minestom.server.MinecraftServer
import net.minestom.server.instance.LightingChunk
import java.nio.file.Paths

/**
 * Server entrypoint.
 */
fun main(args: Array<String>) {
    val minecraftServer = MinecraftServer.init()
    // Create new match
    val match = Match(mutableSetOf())
    // Setup lobby instance
    val lobbyInstance = MinecraftServer.getInstanceManager().createInstanceContainer(PolarLoader(Paths.get("data/lobby.polar")))
    lobbyInstance.setChunkSupplier { i, x, y -> LightingChunk(i, x, y) }
    lobbyInstance.timeRate = 0
    lobbyInstance.time = 5000
    // Load default handlers
    DefaultHandlers.setupGlobalHandlers(lobbyInstance)
    // Register ready command
    MinecraftServer.getCommandManager().register(ReadyCommand(match))
    startServer(minecraftServer, args)
}

/**
 * Launch minecraft server from arguments (ip, port).
 */
fun startServer(server: MinecraftServer, args: Array<String>) {
    val ip: String = if (args.isEmpty()) { "0.0.0.0" } else { args[0] }
    val port: Int = if (args.size < 2) { 25565 } else { args[1].toInt() }
    server.start(ip, port)
}