# 03 · Sound styles: identical presets

## Auralys — app/src/main/kotlin/com/metrolist/music/playback/audio/SoundVibe.kt:8-22
```kotlin
enum class SoundVibe(
    val speed: Float,
    val pitch: Float,
    val reverbAmount: Float = 0f,
    val lofi: Boolean = false,
    val spatial: Boolean = false,
) {
    NORMAL(1f, 1f),
    SPED_UP(1.25f, 1.25f),
    SLOWED_REVERB(0.85f, 0.85f, reverbAmount = 1f),
    NIGHTCORE(1.4f, 1.4f),
    LOFI(0.94f, 0.94f, reverbAmount = 0.45f, lofi = true),
    SPATIAL_8D(1f, 1f, reverbAmount = 0.35f, spatial = true),
    CONCERT(1f, 1f, reverbAmount = 0.75f),
    ;
```

## Auvalys 5.0.0 — defpackage/yd8.java:21-23 (enum constructor arguments: name, ordinal, speed, reverb, lofi, spatial)
```java
new yd8("NORMAL", 0, 1.0f, 0.0f, false, false
new yd8("SPED_UP", 1, 1.25f, 0.0f, false, false
new yd8("SLOWED_REVERB", 2, 0.85f, 1.0f, false, false
new yd8("NIGHTCORE", 3, 1.4f, 0.0f, false, false
new yd8("LOFI", 4, 0.94f, 0.45f, true, false
new yd8("EIGHT_D", 5, 1.0f, 0.35f, false, true
new yd8("CONCERT", 6, 1.0f, 0.75f, false, false
```
