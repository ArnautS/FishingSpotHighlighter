# Fishing Spot Timer
This plugin shows a timer above each fishing spot, starting when it last moved. Since fishing spots don't have a set move time, the length of the timer is configurable in the settings. The intended use for this plugin is when afk fishing and your spot just moved, you want to start fishing on the spot that moved last, allowing maximum afk time.

## Settings
### Max move time
The maximum expected time after which a fishing spot will move in seconds. After this time the timer is completed and will turn red.

### Min move time
The minimum expected time after which a fishing spot will move in seconds. After this time the timer will turn yellow.

### Examples
[Data from wiki](https://oldschool.runescape.wiki/w/Fishing_spots)

#### Default, applies to most fishing spots
- Max move time = 300s
- Min move time = 150s

#### Sacred/Infernal eels
- Max move time = 180s
- Min move time = 60s

#### Anglerfish
- Max move time = 500s
- Min move time = 5s