package net.xexplotion.offline_players;

//import net.xexplotion.

import net.xexplotion.x_explotion_utils.annotation.Config;
import net.xexplotion.x_explotion_utils.annotation.ConfigValue;
import net.xexplotion.x_explotion_utils.config.ModConfig;

@Config(OfflinePlayers.MOD_ID)

public class OfflinePlayersConfig extends ModConfig {
    @ConfigValue(name = "show_playercount", comment = "Enables/disables the player count in tab list.")
    public boolean showPlayerCount = true;
    @ConfigValue(name = "max_logout_time", comment = "The maximum logout time for a player before they disappear from tab list. Example: 2yr 1mo 3d, 5h 3m, or never")
    public String maxLogoutTime = "never";

//    @ConfigValue(name = "show_playercount", comment = "Enables/disables the player count in tablist")
//    private boolean showPlayerCount = true;
}
