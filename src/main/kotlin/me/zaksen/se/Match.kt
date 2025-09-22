package me.zaksen.se

import net.hollowcube.schem.Schematic
import net.hollowcube.schem.reader.SpongeSchematicReader
import net.minestom.server.MinecraftServer
import net.minestom.server.coordinate.Pos
import net.minestom.server.entity.GameMode
import net.minestom.server.entity.Player
import net.minestom.server.instance.Instance
import net.minestom.server.instance.LightingChunk
import java.nio.file.Paths
import java.util.concurrent.CompletableFuture
import kotlin.io.path.readBytes

class Match(
    val players: MutableSet<Player>
) {
    val schemReader = SpongeSchematicReader()
    val matchInstance: Instance

    init {
        val newInstance = MinecraftServer.getInstanceManager().createInstanceContainer()
        newInstance.setChunkSupplier(::LightingChunk)
        matchInstance = newInstance
    }

    fun startMatch() {
        generateSchem()
        players.forEach {
            // Looks like player spawning pos resulting into different states of 'corruption'
            // it.setInstance(matchInstance, Pos(16.0, 8.0, 16.0))
            it.instance = matchInstance
            it.gameMode = GameMode.SPECTATOR
        }
    }

    fun generateSchem() {
        val schem = schemReader.read(Paths.get("data/shaft_start_1.schem").readBytes())
        buildSchem(schem, Pos(0.0, 0.0, 0.0))
    }

    private fun buildSchem(schem: Schematic, pos: Pos) {
        val loadingFeatures = mutableSetOf<CompletableFuture<*>>()
        val batch = schem.createBatch()

        val xSize = (schem.size().x() / 16).toInt()
        val zSize = (schem.size().z() / 16).toInt()

        for(x in 0..xSize) {
            for(z in 0..zSize) {
                loadingFeatures.add(matchInstance.loadChunk(pos.chunkX() + x, pos.chunkZ() + z))
            }
        }

        CompletableFuture.allOf(*loadingFeatures.toTypedArray()).thenApply {
            batch.apply(matchInstance, pos, null)
        }
    }
}