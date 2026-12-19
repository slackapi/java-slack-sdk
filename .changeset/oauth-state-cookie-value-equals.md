---
"java-slack-sdk": patch
---

`OAuthStateService#extractStateFromSession` now returns the whole state cookie value, so a custom state value that contains `=` characters, like base64 padding, passes the browser session check instead of being cut at its first `=`, and an empty state cookie fails the check instead of throwing an `ArrayIndexOutOfBoundsException`.
