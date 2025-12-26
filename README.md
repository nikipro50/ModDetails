# 🔍 ModDetails

**The ultimate lightweight utility to inspect your modpack, both client-side and server-side.**

**ModDetails** is a streamlined Fabric mod designed for players and developers who need quick access to mod information without opening menus or restarting the game. With simple commands and interactive tooltips, you can see exactly what's running under the hood.

---

## ✨ Key Features

- **Dual-Sided Listing**: Separate logic for client and server mods.
- **Interactive Tooltips**:
  - **Version**: Exactly which build is installed.
  - **Authors**: Credits to the creators.
  - **Mod ID**: Useful for configuration and debugging.
- **LuckPerms Integration**: Secure your server information by restricting server-side list to authorized staff only.
- **Clean UI**: A minimalist, comma-separated list that doesn't clutter your chat history.

---

## 🛠 Commands & Permissions

### 💻 Client-Side
Available to everyone, even when playing on external servers.
 
- **/clientmods** (Aliases: `/cmods`)
- *Displays: Your locally installed mods.*

### 🖥️ Server-Side
Requires specific permission to prevent information leaks.

- **/mods**
- *Permission*: `moddetails.use` (via LuckPerms)
- *Displays: The mods currently running on the server instance.*

---

## 📦 Installation & Dependencies

1. Ensure you hve the **Fabric Loader** and **Fabric API** installed.
2. Install **[LuckPerms](https://luckperms.net/download)** to manage access to the `/mods` command.
3. Drop the `ModDetail.jar` into your mods folder.
