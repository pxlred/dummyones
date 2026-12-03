# Decompiled apps

| Folder | APK | SHA-256 |
|---|---|---|
| `auvalys-5.0.0/` | `apk/Auvalys-5.0.0.apk` (com.auvalys.music 5.0.0) | `5b1b9bffd07b075cfb045c0cb9c201646890031817c5af5d6e80fa95250dc3c9` |
| `auralys-4.1.0/` | `apk/auralys.4.1.0.final.apk` (com.auralyst.app 4.1.0) | `011479a95386ad048368682c088bc13960851d8efc10f3cc5124818fdbf34e43` |

Produced with [jadx](https://github.com/skylot/jadx) 1.5.3:

```sh
jadx -d <folder> --show-bad-code -j 6 <apk>
```

`sources/` is the decompiled Java, `resources/` the decoded manifest, resources and assets.
Compiled native libraries (`*.so`) were left out to keep the repository small; they are inside the APKs.

Auvalys is obfuscated with R8: most classes sit in `sources/defpackage/` with short names (`w02`, `l80`, …).
Auralys 4.1.0 is not obfuscated; its code is still in `sources/com/metrolist/…`.
