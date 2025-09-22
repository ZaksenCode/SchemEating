package me.zaksen.se.command

import me.zaksen.se.Match
import net.minestom.server.command.builder.Command
import net.minestom.server.entity.Player

class ReadyCommand(match: Match): Command("ready") {

    init {
        setDefaultExecutor { sender, context ->
            if(sender !is Player) {
                return@setDefaultExecutor
            }
            match.players.add(sender)
            match.startMatch()
        }
    }
}