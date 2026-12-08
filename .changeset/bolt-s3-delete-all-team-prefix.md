---
"java-slack-sdk": patch
---

`AmazonS3InstallationService#deleteAll` now deletes only the given team's installer and bot objects, and no longer also deletes those of teams whose IDs start with the same characters.
