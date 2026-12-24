---
"java-slack-sdk": patch
---

`FileInstallationService#deleteAll` now deletes all of the given team's bot and installer files, including the `-latest` and timestamped ones. Before, it left everything on disk except a bot file saved without historical data.
