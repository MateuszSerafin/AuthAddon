# AuthAddon
## The Problem
When running a hybrid server aka Forge + Bukkit, if you are going to use login plugin. The plugin can only block Bukkit side. If a mod uses packets such as FTBTeams you can effectively be in a situation where player is not logged in but is allowed to mess around with teams, take quests (This is applying to multitude of mods) <br>
Example: <br>
![](readmestuff/Without.webp)

## The Solution
The solution is literary to just block packets till player is not logged in <br>
![](readmestuff/With.webp)

## Usage
Make sure you use one of supported plugins <br>
1. Download mod, put it on your server
2. If you see client side issues use ``DebugPackets`` command which will log player packets <br> 
   As an example you will see <br>
   ```
    [23Sep2025 12:19:53.053] [Netty Epoll Server IO #1/INFO] [pl.techblock.auth.AuthAddon/]: Found OpeNLogin
    [23Sep2025 12:19:53.053] [Netty Epoll Server IO #1/INFO] [pl.techblock.auth.AuthAddon/]: Letting through packet:"minecraft:register" for player 81a47002-62ad-3ef3-b860-7ec9deeb7837
    [23Sep2025 12:19:53.074] [Server thread/INFO] [net.minecraft.server.MinecraftServer/]: FfFn6XCqhpxY joined the game
    [23Sep2025 12:19:53.394] [Netty Epoll Server IO #1/INFO] [pl.techblock.auth.AuthAddon/]: Skipping packet:"ftbquests:request_team_data_message" for player 81a47002-62ad-3ef3-b860-7ec9deeb7837
    [23Sep2025 12:20:06.931] [Netty Epoll Server IO #1/INFO] [pl.techblock.auth.AuthAddon/]: Skipping packet:"ftbteams:open_gui" for player 81a47002-62ad-3ef3-b860-7ec9deeb7837
    ```
    In my case I saw that quests were bugging out, and It was probably related to ``ftbquests:request_team_data_message`` <br> 
    If you see something similar edit ``config/AuthAddon.conf`` and paste your packet <br>
    ```
      whiteListedPackets:
       - minecraft:register
       - jpremium:state
       - ftbquests:request_team_data_message
   ```
   In this example, FTBQuests will be able to pull initial data and not lockout quests (client side) while also blocking other packets (such as taking rewards from quests) <br>
3. Done

## Supported Login Plugins
Adding support for login plugins is pretty easy but adding all of them is infeasible <br>
Currently supported: <br>
- JPremium
- AuthMeReloaded 
- OpeNLogin