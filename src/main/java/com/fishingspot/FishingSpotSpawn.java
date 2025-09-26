package com.fishingspot;

import lombok.AllArgsConstructor;
import lombok.Value;
import net.runelite.api.coords.WorldPoint;

import java.time.Instant;

@AllArgsConstructor
@Value
class FishingSpotSpawn
{
    WorldPoint loc;
    Instant time;
}
