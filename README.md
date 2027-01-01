# RPG Permissions

Role and permission configuration for the SoulProgress server.

## Target
- Minecraft 1.18.2
- Forge 40.3.12
- Java 17

## Player roles

On the first server start, Forge creates `config/rpg-permissions.toml`.
Add player nicknames to the lists under `[roles]`, then restart the server.

- `player`: regular players (default role when a nickname is not listed elsewhere)
- `moderator`: moderators
- `admin`: administrators
- `owner`: server owners

Nickname matching is case-insensitive. Keep each nickname in only one list.

Example:

```toml
[roles]
player = ["Steve", "Alex"]
moderator = ["ModeratorNick"]
admin = ["AdminNick"]
owner = ["DDapa"]
```

## Commands

Only players listed under `admin` or `owner` can use:
- `/rpg gm survival`
- `/rpg gm creative`
- `/gm s`
- `/gm c`

All checks are performed server-side.
