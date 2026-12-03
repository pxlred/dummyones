# 02 · Sync protocol keeps the Auralys name

## Auralys — app/src/main/kotlin/com/metrolist/music/sync/SyncProtocol.kt
```kotlin
    const val DIRECTION_PHONE_TO_PC: Byte = 0x01
    const val DIRECTION_PC_TO_PHONE: Byte = 0x02
    val AAD_PREFIX: ByteArray = "auralys-sync-v1".toByteArray(Charsets.US_ASCII)
    const val KEY_BYTES = 32

    companion object {
        private const val PREFIX = "auralys://sync"

        /** @throws SyncException (BAD_CODE) with a short reason. */
        fun parse(rawText: String): SyncInvite {
            val text = rawText.trim()
            if (!text.startsWith(PREFIX, ignoreCase = true)) bad("not an auralys://sync code")
```

## Auvalys 5.0.0 (decompiled)
```java
// defpackage/vv8.java:38
byte[] bytes = "auralys-sync-v1".getBytes(cx0.b);
// defpackage/lu8.java:14
public static final List a = r55.Z("zaneva://sync", "auralys://sync");
```
