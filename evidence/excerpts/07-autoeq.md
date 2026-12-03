# 07 · AutoEQ download

## Metrolist (pre-v14, `c99c3e065`, 2026-01-03) — eq/data/GitHubAutoEqSearch.kt:84-96
```kotlin
            if (treeResponse.truncated) {
                Timber.tag(TAG).w("GitHub tree response was truncated, some entries may be missing")
            }

            // Filter to only ParametricEQ.txt blobs under results/
            val eqNodes = treeResponse.tree.filter { node ->
                node.type == "blob" &&
                        node.path.startsWith("results/") &&
                        node.path.endsWith(" ParametricEQ.txt")
            }

            val newEntries = mutableListOf<Entry>()
            for (node in eqNodes) {
```

## Auvalys 5.0.0
```java
s20.java:26: String string = rp8.D0(rp8.n0((String) i81.R0(listR0), " ParametricEQ.txt")).toString();
w10.java:287: if (zp8.N(str14, "results/", false) && zp8.F(str14, " ParametricEQ.txt", false)) {
w20.java:157: if (zp8.F(strR, " ParametricEQ.txt", false)) {
"https://api.github.com/repos/jaakkopasanen/AutoEq/git/trees/"
```

UI text, identical in both: `Download AutoEQ database (17 MB)` / `Unduh database AutoEQ (17 MB)`
