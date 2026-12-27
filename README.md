# IdeoBox
Paper 1.21.4 plugin built with Java 21.
Counts successfully broken blocks and stores player totals in plugins/IdeoBox/data.yml.
Requires PlaceholderAPI for placeholders:
- %block_mined_1%, %block_name_1%, continuing for all leaderboard positions
- %block_mined% for the player whose placeholder is resolved
Commands: /blocktop [page], /ideobox top [page], /ideobox reload.
Build with Gradle 8.10.2+ and Java 21. GitHub Actions uploads the jar as an artifact.
