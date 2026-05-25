package net.minevn.dotman

import me.clip.placeholderapi.expansion.PlaceholderExpansion
import net.minevn.dotman.config.TimeFrame
import net.minevn.dotman.utils.TopType
import net.minevn.dotman.utils.Utils.Companion.format
import org.bukkit.entity.Player

class Expansion : PlaceholderExpansion() {
    init {
        register()
    }

    override fun getIdentifier() = "DotMan"

    override fun getAuthor() = "MineVN"

    override fun getVersion() = "1.0"

    @Suppress("NAME_SHADOWING")
    override fun onPlaceholderRequest(player: Player?, params: String): String? {
        val params = params.lowercase()
        val args = params.lowercase().split("_").dropLastWhile { it.isEmpty() }
        val isTopPlaceholder = listOf("top", "topweek", "topmonth", "topday", "topframe")
            .any { params.startsWith(it) } && args.size >= 4
        val isDataPlaceholder = listOf("data_", "dataweek_", "datamonth_", "dataday_", "dataframe_")
            .any { params.startsWith(it) } && args.size >= 2
        val isMasterDataPlaceholder = listOf("masterdata_", "masterdataweek_", "masterdatamonth_", "masterdataday_", "masterdataframe_")
            .any { params.startsWith(it) } && args.size >= 2

        val lbKey = if (isTopPlaceholder || isDataPlaceholder || isMasterDataPlaceholder) run {
            val topName = args[0]
            if (args[0].contains("frame")) {
                val topKeyArr = if (isTopPlaceholder) {
                    args.drop(2).dropLast(2)
                } else {
                    args.drop(2)
                }
                val topKey = topKeyArr.joinToString("_").uppercase()
                val frameId = args[1]
                val dummyFrame = TimeFrame.Component(frameId, "dummy")
                return@run dummyFrame.parseKey(topKey)
            }
            val topType = when (topName) {
                "top", "data", "masterdata" -> TopType.ALL_TIME
                "topweek", "dataweek", "masterdataweek" -> TopType.WEEK
                "topmonth", "datamonth", "masterdatamonth" -> TopType.MONTH
                "topday", "dataday", "masterdataday" -> TopType.DAY
                else -> throw IllegalStateException("Invalid top type") // should never happen
            }
            val topKeyArr = if (isTopPlaceholder) {
                args.drop(1).dropLast(2)
            } else {
                args.drop(1)
            }
            val topKey = topKeyArr.joinToString("_").uppercase()
            topType.parseKey(topKey)
        } else "nokey"

        if (isTopPlaceholder) run top@{
            val last2 = args.takeLast(2)
            val rank = last2[0].toIntOrNull() ?: return@top
            val type = last2[1].takeIf { it in listOf("player", "value") } ?: return@top
            val isPlayer = type == "player"
            val top = LeaderBoard[lbKey]
            val target = top[rank] ?: return if (isPlayer) "Chưa xếp hạng" else "0"
            return if (isPlayer) target.first else target.second.format()
        }

        if (isDataPlaceholder && player != null) {
            val playerData = PlayerData[player]
            return playerData.dataMap[lbKey]?.format() ?: "0"
        }

        if (isMasterDataPlaceholder) {
            val masterData = MasterData[lbKey]
            return masterData.value.toString()
        }

        return null
    }
}
