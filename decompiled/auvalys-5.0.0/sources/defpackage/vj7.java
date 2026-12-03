package defpackage;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class vj7 {
    public final int a;
    public final String b;
    public final String c;

    public vj7(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public void a(pm7 pm7Var) {
        pm7Var.getClass();
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `song` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `artistNames` TEXT NOT NULL, `artistIds` TEXT NOT NULL, `albumId` TEXT, `albumTitle` TEXT, `durationSec` INTEGER, `thumbnailUrl` TEXT, `explicit` INTEGER NOT NULL, `isVideo` INTEGER NOT NULL, `likedAt` INTEGER, `addedAt` INTEGER, `playCount` INTEGER NOT NULL, `totalPlayMs` INTEGER NOT NULL, `lastPlayedAt` INTEGER, `localUri` TEXT, `blocked` INTEGER NOT NULL, `uploaded` INTEGER NOT NULL, `episode` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_song_likedAt` ON `song` (`likedAt`)");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_song_addedAt` ON `song` (`addedAt`)");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_song_lastPlayedAt` ON `song` (`lastPlayedAt`)");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_song_albumId` ON `song` (`albumId`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `artist` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `thumbnailUrl` TEXT, `isChannel` INTEGER NOT NULL, `followedAt` INTEGER, `updatedAt` INTEGER NOT NULL, `podcastChannel` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_artist_followedAt` ON `artist` (`followedAt`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `album` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `artistNames` TEXT NOT NULL, `artistIds` TEXT NOT NULL, `year` INTEGER, `thumbnailUrl` TEXT, `playlistId` TEXT, `songCount` INTEGER, `savedAt` INTEGER, `updatedAt` INTEGER NOT NULL, `uploaded` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_album_savedAt` ON `album` (`savedAt`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `playlist` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `author` TEXT, `thumbnailUrl` TEXT, `remoteId` TEXT, `editable` INTEGER NOT NULL, `pinned` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `importedFrom` TEXT, `remoteSongCount` INTEGER, PRIMARY KEY(`id`))");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_playlist_remoteId` ON `playlist` (`remoteId`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `playlist_song` (`playlistId` TEXT NOT NULL, `position` INTEGER NOT NULL, `songId` TEXT NOT NULL, `setVideoId` TEXT, `addedAt` INTEGER NOT NULL, PRIMARY KEY(`playlistId`, `position`))");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_playlist_song_songId` ON `playlist_song` (`songId`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `play_event` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `songId` TEXT NOT NULL, `startedAt` INTEGER NOT NULL, `playedMs` INTEGER NOT NULL)");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_play_event_songId` ON `play_event` (`songId`)");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_play_event_startedAt` ON `play_event` (`startedAt`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `search_query` (`query` TEXT NOT NULL, `usedAt` INTEGER NOT NULL, PRIMARY KEY(`query`))");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `lyrics` (`songId` TEXT NOT NULL, `source` TEXT NOT NULL, `synced` TEXT, `plain` TEXT, `offsetMs` INTEGER NOT NULL, `pinned` INTEGER NOT NULL, `fetchedAt` INTEGER NOT NULL, `translation` TEXT, `translationLang` TEXT, `translationMode` TEXT, `romanize` INTEGER NOT NULL, PRIMARY KEY(`songId`))");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_lyrics_pinned` ON `lyrics` (`pinned`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `lyrics_previous` (`songId` TEXT NOT NULL, `text` TEXT NOT NULL, `source` TEXT NOT NULL, `savedAt` INTEGER NOT NULL, `handMade` INTEGER NOT NULL, PRIMARY KEY(`songId`))");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_lyrics_previous_savedAt` ON `lyrics_previous` (`savedAt`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `lyrics_pick` (`songId` TEXT NOT NULL, `source` TEXT NOT NULL, `pickedAt` INTEGER NOT NULL, PRIMARY KEY(`songId`))");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_lyrics_pick_pickedAt` ON `lyrics_pick` (`pickedAt`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `download` (`songId` TEXT NOT NULL, `state` TEXT NOT NULL, `bytes` INTEGER NOT NULL, `totalBytes` INTEGER NOT NULL, `itag` INTEGER, `createdAt` INTEGER NOT NULL, `error` TEXT, `doneAt` INTEGER, `filePath` TEXT, `mimeType` TEXT, PRIMARY KEY(`songId`))");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `format` (`songId` TEXT NOT NULL, `itag` INTEGER NOT NULL, `mimeType` TEXT NOT NULL, `bitrate` INTEGER NOT NULL, `sampleRate` INTEGER, `contentLength` INTEGER, `loudnessDb` REAL, PRIMARY KEY(`songId`))");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `local_file` (`songId` TEXT NOT NULL, `mediaId` INTEGER NOT NULL, `uri` TEXT NOT NULL, `folder` TEXT NOT NULL, `fileName` TEXT NOT NULL, `volume` TEXT NOT NULL, `dateModified` INTEGER NOT NULL, `durationSec` INTEGER NOT NULL, `sizeBytes` INTEGER NOT NULL, `missingSince` INTEGER, PRIMARY KEY(`songId`))");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_local_file_mediaId` ON `local_file` (`mediaId`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `cached_song` (`songId` TEXT NOT NULL, `cachedAt` INTEGER NOT NULL, `bytes` INTEGER NOT NULL, PRIMARY KEY(`songId`))");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `speed_dial_pin` (`id` TEXT NOT NULL, `type` TEXT NOT NULL, `targetId` TEXT NOT NULL, `title` TEXT NOT NULL, `subtitle` TEXT, `thumbnailUrl` TEXT, `explicit` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `podcast` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `author` TEXT, `thumbnailUrl` TEXT, `channelId` TEXT, `savedAt` INTEGER, `updatedAt` INTEGER NOT NULL, `episodeCount` INTEGER, PRIMARY KEY(`id`))");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_podcast_savedAt` ON `podcast` (`savedAt`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `recognition` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `recognizedAt` INTEGER NOT NULL, `title` TEXT NOT NULL, `artist` TEXT NOT NULL, `album` TEXT, `matchedVideoId` TEXT, `artworkUrl` TEXT, `artworkLargeUrl` TEXT, `recordLabel` TEXT, `released` TEXT, `genreName` TEXT, `isrcCode` TEXT, `appleLink` TEXT, `spotifyLink` TEXT, `shazamLink` TEXT)");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_recognition_recognizedAt` ON `recognition` (`recognizedAt`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `song_remote` (`songId` TEXT NOT NULL, `uploadEntityId` TEXT, `uploadedAt` INTEGER, `libraryAddToken` TEXT, `libraryRemoveToken` TEXT, `episode` INTEGER NOT NULL, `laterAt` INTEGER, `laterSetVideoId` TEXT, `positionMs` INTEGER NOT NULL, PRIMARY KEY(`songId`))");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_song_remote_uploadEntityId` ON `song_remote` (`uploadEntityId`)");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_song_remote_laterAt` ON `song_remote` (`laterAt`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `artist_extra` (`artistId` TEXT NOT NULL, `channelId` TEXT, `podcastChannel` INTEGER NOT NULL, `pageJson` TEXT, `pageAt` INTEGER NOT NULL, PRIMARY KEY(`artistId`))");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `album_song` (`albumId` TEXT NOT NULL, `position` INTEGER NOT NULL, `songId` TEXT NOT NULL, PRIMARY KEY(`albumId`, `position`))");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_album_song_songId` ON `album_song` (`songId`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `related_song` (`songId` TEXT NOT NULL, `relatedId` TEXT NOT NULL, `position` INTEGER NOT NULL, PRIMARY KEY(`songId`, `relatedId`))");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_related_song_relatedId` ON `related_song` (`relatedId`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `play_removal` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `songId` TEXT NOT NULL, `day` INTEGER NOT NULL, `at` INTEGER NOT NULL)");
        w02.Q(pm7Var, "CREATE INDEX IF NOT EXISTS `index_play_removal_songId_day` ON `play_removal` (`songId`, `day`)");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS `playlist_remote` (`playlistId` TEXT NOT NULL, `remoteCount` INTEGER, `syncedAt` INTEGER NOT NULL, `editingUntil` INTEGER NOT NULL, PRIMARY KEY(`playlistId`))");
        w02.Q(pm7Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        w02.Q(pm7Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '06f0388a91c2b8e3da043103087404c2')");
    }

    public void b(pm7 pm7Var) {
        pm7Var.getClass();
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `song`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `artist`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `album`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `playlist`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `playlist_song`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `play_event`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `search_query`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `lyrics`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `lyrics_previous`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `lyrics_pick`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `download`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `format`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `local_file`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `cached_song`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `speed_dial_pin`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `podcast`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `recognition`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `song_remote`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `artist_extra`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `album_song`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `related_song`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `play_removal`");
        w02.Q(pm7Var, "DROP TABLE IF EXISTS `playlist_remote`");
    }

    public void c(pm7 pm7Var) {
        pm7Var.getClass();
    }

    public void d(pm7 pm7Var) {
        pm7Var.getClass();
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public void e(pm7 pm7Var) {
        pm7Var.getClass();
    }

    public void f(pm7 pm7Var) {
        pm7Var.getClass();
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public kx0 g(pm7 pm7Var) {
        pm7Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("id", new nx8(1, 1, "id", "TEXT", null, true));
        linkedHashMap.put("title", new nx8(0, 1, "title", "TEXT", null, true));
        linkedHashMap.put("artistNames", new nx8(0, 1, "artistNames", "TEXT", null, true));
        linkedHashMap.put("artistIds", new nx8(0, 1, "artistIds", "TEXT", null, true));
        linkedHashMap.put("albumId", new nx8(0, 1, "albumId", "TEXT", null, false));
        linkedHashMap.put("albumTitle", new nx8(0, 1, "albumTitle", "TEXT", null, false));
        linkedHashMap.put("durationSec", new nx8(0, 1, "durationSec", "INTEGER", null, false));
        linkedHashMap.put("thumbnailUrl", new nx8(0, 1, "thumbnailUrl", "TEXT", null, false));
        linkedHashMap.put("explicit", new nx8(0, 1, "explicit", "INTEGER", null, true));
        linkedHashMap.put("isVideo", new nx8(0, 1, "isVideo", "INTEGER", null, true));
        linkedHashMap.put("likedAt", new nx8(0, 1, "likedAt", "INTEGER", null, false));
        linkedHashMap.put("addedAt", new nx8(0, 1, "addedAt", "INTEGER", null, false));
        linkedHashMap.put("playCount", new nx8(0, 1, "playCount", "INTEGER", null, true));
        linkedHashMap.put("totalPlayMs", new nx8(0, 1, "totalPlayMs", "INTEGER", null, true));
        linkedHashMap.put("lastPlayedAt", new nx8(0, 1, "lastPlayedAt", "INTEGER", null, false));
        linkedHashMap.put("localUri", new nx8(0, 1, "localUri", "TEXT", null, false));
        linkedHashMap.put("blocked", new nx8(0, 1, "blocked", "INTEGER", null, true));
        linkedHashMap.put("uploaded", new nx8(0, 1, "uploaded", "INTEGER", null, true));
        LinkedHashSet linkedHashSetR = wl1.r(linkedHashMap, "episode", new nx8(0, 1, "episode", "INTEGER", null, true));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new px8("index_song_likedAt", false, r55.Y("likedAt"), r55.Y("ASC")));
        linkedHashSet.add(new px8("index_song_addedAt", false, r55.Y("addedAt"), r55.Y("ASC")));
        linkedHashSet.add(new px8("index_song_lastPlayedAt", false, r55.Y("lastPlayedAt"), r55.Y("ASC")));
        linkedHashSet.add(new px8("index_song_albumId", false, r55.Y("albumId"), r55.Y("ASC")));
        qx8 qx8Var = new qx8("song", linkedHashMap, linkedHashSetR, linkedHashSet);
        qx8 qx8VarD = tm8.d(pm7Var, "song");
        if (!qx8Var.equals(qx8VarD)) {
            return new kx0(false, wl1.m("song(com.auvalys.music.core.db.SongEntity).\n Expected:\n", qx8Var, "\n Found:\n", qx8VarD));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("id", new nx8(1, 1, "id", "TEXT", null, true));
        linkedHashMap2.put("name", new nx8(0, 1, "name", "TEXT", null, true));
        linkedHashMap2.put("thumbnailUrl", new nx8(0, 1, "thumbnailUrl", "TEXT", null, false));
        linkedHashMap2.put("isChannel", new nx8(0, 1, "isChannel", "INTEGER", null, true));
        linkedHashMap2.put("followedAt", new nx8(0, 1, "followedAt", "INTEGER", null, false));
        linkedHashMap2.put("updatedAt", new nx8(0, 1, "updatedAt", "INTEGER", null, true));
        LinkedHashSet linkedHashSetR2 = wl1.r(linkedHashMap2, "podcastChannel", new nx8(0, 1, "podcastChannel", "INTEGER", null, true));
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new px8("index_artist_followedAt", false, r55.Y("followedAt"), r55.Y("ASC")));
        qx8 qx8Var2 = new qx8("artist", linkedHashMap2, linkedHashSetR2, linkedHashSet2);
        qx8 qx8VarD2 = tm8.d(pm7Var, "artist");
        if (!qx8Var2.equals(qx8VarD2)) {
            return new kx0(false, wl1.m("artist(com.auvalys.music.core.db.ArtistEntity).\n Expected:\n", qx8Var2, "\n Found:\n", qx8VarD2));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("id", new nx8(1, 1, "id", "TEXT", null, true));
        linkedHashMap3.put("title", new nx8(0, 1, "title", "TEXT", null, true));
        linkedHashMap3.put("artistNames", new nx8(0, 1, "artistNames", "TEXT", null, true));
        linkedHashMap3.put("artistIds", new nx8(0, 1, "artistIds", "TEXT", null, true));
        linkedHashMap3.put("year", new nx8(0, 1, "year", "INTEGER", null, false));
        linkedHashMap3.put("thumbnailUrl", new nx8(0, 1, "thumbnailUrl", "TEXT", null, false));
        linkedHashMap3.put("playlistId", new nx8(0, 1, "playlistId", "TEXT", null, false));
        linkedHashMap3.put("songCount", new nx8(0, 1, "songCount", "INTEGER", null, false));
        linkedHashMap3.put("savedAt", new nx8(0, 1, "savedAt", "INTEGER", null, false));
        linkedHashMap3.put("updatedAt", new nx8(0, 1, "updatedAt", "INTEGER", null, true));
        LinkedHashSet linkedHashSetR3 = wl1.r(linkedHashMap3, "uploaded", new nx8(0, 1, "uploaded", "INTEGER", null, true));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        linkedHashSet3.add(new px8("index_album_savedAt", false, r55.Y("savedAt"), r55.Y("ASC")));
        qx8 qx8Var3 = new qx8("album", linkedHashMap3, linkedHashSetR3, linkedHashSet3);
        qx8 qx8VarD3 = tm8.d(pm7Var, "album");
        if (!qx8Var3.equals(qx8VarD3)) {
            return new kx0(false, wl1.m("album(com.auvalys.music.core.db.AlbumEntity).\n Expected:\n", qx8Var3, "\n Found:\n", qx8VarD3));
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("id", new nx8(1, 1, "id", "TEXT", null, true));
        linkedHashMap4.put("title", new nx8(0, 1, "title", "TEXT", null, true));
        linkedHashMap4.put("author", new nx8(0, 1, "author", "TEXT", null, false));
        linkedHashMap4.put("thumbnailUrl", new nx8(0, 1, "thumbnailUrl", "TEXT", null, false));
        linkedHashMap4.put("remoteId", new nx8(0, 1, "remoteId", "TEXT", null, false));
        linkedHashMap4.put("editable", new nx8(0, 1, "editable", "INTEGER", null, true));
        linkedHashMap4.put("pinned", new nx8(0, 1, "pinned", "INTEGER", null, true));
        linkedHashMap4.put("createdAt", new nx8(0, 1, "createdAt", "INTEGER", null, true));
        linkedHashMap4.put("updatedAt", new nx8(0, 1, "updatedAt", "INTEGER", null, true));
        linkedHashMap4.put("importedFrom", new nx8(0, 1, "importedFrom", "TEXT", null, false));
        LinkedHashSet linkedHashSetR4 = wl1.r(linkedHashMap4, "remoteSongCount", new nx8(0, 1, "remoteSongCount", "INTEGER", null, false));
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new px8("index_playlist_remoteId", false, r55.Y("remoteId"), r55.Y("ASC")));
        qx8 qx8Var4 = new qx8("playlist", linkedHashMap4, linkedHashSetR4, linkedHashSet4);
        qx8 qx8VarD4 = tm8.d(pm7Var, "playlist");
        if (!qx8Var4.equals(qx8VarD4)) {
            return new kx0(false, wl1.m("playlist(com.auvalys.music.core.db.PlaylistEntity).\n Expected:\n", qx8Var4, "\n Found:\n", qx8VarD4));
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("playlistId", new nx8(1, 1, "playlistId", "TEXT", null, true));
        linkedHashMap5.put("position", new nx8(2, 1, "position", "INTEGER", null, true));
        linkedHashMap5.put("songId", new nx8(0, 1, "songId", "TEXT", null, true));
        linkedHashMap5.put("setVideoId", new nx8(0, 1, "setVideoId", "TEXT", null, false));
        LinkedHashSet linkedHashSetR5 = wl1.r(linkedHashMap5, "addedAt", new nx8(0, 1, "addedAt", "INTEGER", null, true));
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        linkedHashSet5.add(new px8("index_playlist_song_songId", false, r55.Y("songId"), r55.Y("ASC")));
        qx8 qx8Var5 = new qx8("playlist_song", linkedHashMap5, linkedHashSetR5, linkedHashSet5);
        qx8 qx8VarD5 = tm8.d(pm7Var, "playlist_song");
        if (!qx8Var5.equals(qx8VarD5)) {
            return new kx0(false, wl1.m("playlist_song(com.auvalys.music.core.db.PlaylistSongEntity).\n Expected:\n", qx8Var5, "\n Found:\n", qx8VarD5));
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("id", new nx8(1, 1, "id", "INTEGER", null, true));
        linkedHashMap6.put("songId", new nx8(0, 1, "songId", "TEXT", null, true));
        linkedHashMap6.put("startedAt", new nx8(0, 1, "startedAt", "INTEGER", null, true));
        LinkedHashSet linkedHashSetR6 = wl1.r(linkedHashMap6, "playedMs", new nx8(0, 1, "playedMs", "INTEGER", null, true));
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        linkedHashSet6.add(new px8("index_play_event_songId", false, r55.Y("songId"), r55.Y("ASC")));
        linkedHashSet6.add(new px8("index_play_event_startedAt", false, r55.Y("startedAt"), r55.Y("ASC")));
        qx8 qx8Var6 = new qx8("play_event", linkedHashMap6, linkedHashSetR6, linkedHashSet6);
        qx8 qx8VarD6 = tm8.d(pm7Var, "play_event");
        if (!qx8Var6.equals(qx8VarD6)) {
            return new kx0(false, wl1.m("play_event(com.auvalys.music.core.db.PlayEventEntity).\n Expected:\n", qx8Var6, "\n Found:\n", qx8VarD6));
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("query", new nx8(1, 1, "query", "TEXT", null, true));
        qx8 qx8Var7 = new qx8("search_query", linkedHashMap7, wl1.r(linkedHashMap7, "usedAt", new nx8(0, 1, "usedAt", "INTEGER", null, true)), new LinkedHashSet());
        qx8 qx8VarD7 = tm8.d(pm7Var, "search_query");
        if (!qx8Var7.equals(qx8VarD7)) {
            return new kx0(false, wl1.m("search_query(com.auvalys.music.core.db.SearchQueryEntity).\n Expected:\n", qx8Var7, "\n Found:\n", qx8VarD7));
        }
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        linkedHashMap8.put("songId", new nx8(1, 1, "songId", "TEXT", null, true));
        linkedHashMap8.put("source", new nx8(0, 1, "source", "TEXT", null, true));
        linkedHashMap8.put("synced", new nx8(0, 1, "synced", "TEXT", null, false));
        linkedHashMap8.put("plain", new nx8(0, 1, "plain", "TEXT", null, false));
        linkedHashMap8.put("offsetMs", new nx8(0, 1, "offsetMs", "INTEGER", null, true));
        linkedHashMap8.put("pinned", new nx8(0, 1, "pinned", "INTEGER", null, true));
        linkedHashMap8.put("fetchedAt", new nx8(0, 1, "fetchedAt", "INTEGER", null, true));
        linkedHashMap8.put("translation", new nx8(0, 1, "translation", "TEXT", null, false));
        linkedHashMap8.put("translationLang", new nx8(0, 1, "translationLang", "TEXT", null, false));
        linkedHashMap8.put("translationMode", new nx8(0, 1, "translationMode", "TEXT", null, false));
        LinkedHashSet linkedHashSetR7 = wl1.r(linkedHashMap8, "romanize", new nx8(0, 1, "romanize", "INTEGER", null, true));
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        linkedHashSet7.add(new px8("index_lyrics_pinned", false, r55.Y("pinned"), r55.Y("ASC")));
        qx8 qx8Var8 = new qx8("lyrics", linkedHashMap8, linkedHashSetR7, linkedHashSet7);
        qx8 qx8VarD8 = tm8.d(pm7Var, "lyrics");
        if (!qx8Var8.equals(qx8VarD8)) {
            return new kx0(false, wl1.m("lyrics(com.auvalys.music.core.db.LyricsEntity).\n Expected:\n", qx8Var8, "\n Found:\n", qx8VarD8));
        }
        LinkedHashMap linkedHashMap9 = new LinkedHashMap();
        linkedHashMap9.put("songId", new nx8(1, 1, "songId", "TEXT", null, true));
        linkedHashMap9.put("text", new nx8(0, 1, "text", "TEXT", null, true));
        linkedHashMap9.put("source", new nx8(0, 1, "source", "TEXT", null, true));
        linkedHashMap9.put("savedAt", new nx8(0, 1, "savedAt", "INTEGER", null, true));
        LinkedHashSet linkedHashSetR8 = wl1.r(linkedHashMap9, "handMade", new nx8(0, 1, "handMade", "INTEGER", null, true));
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        linkedHashSet8.add(new px8("index_lyrics_previous_savedAt", false, r55.Y("savedAt"), r55.Y("ASC")));
        qx8 qx8Var9 = new qx8("lyrics_previous", linkedHashMap9, linkedHashSetR8, linkedHashSet8);
        qx8 qx8VarD9 = tm8.d(pm7Var, "lyrics_previous");
        if (!qx8Var9.equals(qx8VarD9)) {
            return new kx0(false, wl1.m("lyrics_previous(com.auvalys.music.core.db.LyricsPreviousEntity).\n Expected:\n", qx8Var9, "\n Found:\n", qx8VarD9));
        }
        LinkedHashMap linkedHashMap10 = new LinkedHashMap();
        linkedHashMap10.put("songId", new nx8(1, 1, "songId", "TEXT", null, true));
        linkedHashMap10.put("source", new nx8(0, 1, "source", "TEXT", null, true));
        LinkedHashSet linkedHashSetR9 = wl1.r(linkedHashMap10, "pickedAt", new nx8(0, 1, "pickedAt", "INTEGER", null, true));
        LinkedHashSet linkedHashSet9 = new LinkedHashSet();
        linkedHashSet9.add(new px8("index_lyrics_pick_pickedAt", false, r55.Y("pickedAt"), r55.Y("ASC")));
        qx8 qx8Var10 = new qx8("lyrics_pick", linkedHashMap10, linkedHashSetR9, linkedHashSet9);
        qx8 qx8VarD10 = tm8.d(pm7Var, "lyrics_pick");
        if (!qx8Var10.equals(qx8VarD10)) {
            return new kx0(false, wl1.m("lyrics_pick(com.auvalys.music.core.db.LyricsPickEntity).\n Expected:\n", qx8Var10, "\n Found:\n", qx8VarD10));
        }
        LinkedHashMap linkedHashMap11 = new LinkedHashMap();
        linkedHashMap11.put("songId", new nx8(1, 1, "songId", "TEXT", null, true));
        linkedHashMap11.put("state", new nx8(0, 1, "state", "TEXT", null, true));
        linkedHashMap11.put("bytes", new nx8(0, 1, "bytes", "INTEGER", null, true));
        linkedHashMap11.put("totalBytes", new nx8(0, 1, "totalBytes", "INTEGER", null, true));
        linkedHashMap11.put("itag", new nx8(0, 1, "itag", "INTEGER", null, false));
        linkedHashMap11.put("createdAt", new nx8(0, 1, "createdAt", "INTEGER", null, true));
        linkedHashMap11.put("error", new nx8(0, 1, "error", "TEXT", null, false));
        linkedHashMap11.put("doneAt", new nx8(0, 1, "doneAt", "INTEGER", null, false));
        linkedHashMap11.put("filePath", new nx8(0, 1, "filePath", "TEXT", null, false));
        qx8 qx8Var11 = new qx8("download", linkedHashMap11, wl1.r(linkedHashMap11, "mimeType", new nx8(0, 1, "mimeType", "TEXT", null, false)), new LinkedHashSet());
        qx8 qx8VarD11 = tm8.d(pm7Var, "download");
        if (!qx8Var11.equals(qx8VarD11)) {
            return new kx0(false, wl1.m("download(com.auvalys.music.core.db.DownloadEntity).\n Expected:\n", qx8Var11, "\n Found:\n", qx8VarD11));
        }
        LinkedHashMap linkedHashMap12 = new LinkedHashMap();
        linkedHashMap12.put("songId", new nx8(1, 1, "songId", "TEXT", null, true));
        linkedHashMap12.put("itag", new nx8(0, 1, "itag", "INTEGER", null, true));
        linkedHashMap12.put("mimeType", new nx8(0, 1, "mimeType", "TEXT", null, true));
        linkedHashMap12.put("bitrate", new nx8(0, 1, "bitrate", "INTEGER", null, true));
        linkedHashMap12.put("sampleRate", new nx8(0, 1, "sampleRate", "INTEGER", null, false));
        linkedHashMap12.put("contentLength", new nx8(0, 1, "contentLength", "INTEGER", null, false));
        qx8 qx8Var12 = new qx8("format", linkedHashMap12, wl1.r(linkedHashMap12, "loudnessDb", new nx8(0, 1, "loudnessDb", "REAL", null, false)), new LinkedHashSet());
        qx8 qx8VarD12 = tm8.d(pm7Var, "format");
        if (!qx8Var12.equals(qx8VarD12)) {
            return new kx0(false, wl1.m("format(com.auvalys.music.core.db.FormatEntity).\n Expected:\n", qx8Var12, "\n Found:\n", qx8VarD12));
        }
        LinkedHashMap linkedHashMap13 = new LinkedHashMap();
        linkedHashMap13.put("songId", new nx8(1, 1, "songId", "TEXT", null, true));
        linkedHashMap13.put("mediaId", new nx8(0, 1, "mediaId", "INTEGER", null, true));
        linkedHashMap13.put("uri", new nx8(0, 1, "uri", "TEXT", null, true));
        linkedHashMap13.put("folder", new nx8(0, 1, "folder", "TEXT", null, true));
        linkedHashMap13.put("fileName", new nx8(0, 1, "fileName", "TEXT", null, true));
        linkedHashMap13.put("volume", new nx8(0, 1, "volume", "TEXT", null, true));
        linkedHashMap13.put("dateModified", new nx8(0, 1, "dateModified", "INTEGER", null, true));
        linkedHashMap13.put("durationSec", new nx8(0, 1, "durationSec", "INTEGER", null, true));
        linkedHashMap13.put("sizeBytes", new nx8(0, 1, "sizeBytes", "INTEGER", null, true));
        LinkedHashSet linkedHashSetR10 = wl1.r(linkedHashMap13, "missingSince", new nx8(0, 1, "missingSince", "INTEGER", null, false));
        LinkedHashSet linkedHashSet10 = new LinkedHashSet();
        linkedHashSet10.add(new px8("index_local_file_mediaId", false, r55.Y("mediaId"), r55.Y("ASC")));
        qx8 qx8Var13 = new qx8("local_file", linkedHashMap13, linkedHashSetR10, linkedHashSet10);
        qx8 qx8VarD13 = tm8.d(pm7Var, "local_file");
        if (!qx8Var13.equals(qx8VarD13)) {
            return new kx0(false, wl1.m("local_file(com.auvalys.music.core.db.LocalFileEntity).\n Expected:\n", qx8Var13, "\n Found:\n", qx8VarD13));
        }
        LinkedHashMap linkedHashMap14 = new LinkedHashMap();
        linkedHashMap14.put("songId", new nx8(1, 1, "songId", "TEXT", null, true));
        linkedHashMap14.put("cachedAt", new nx8(0, 1, "cachedAt", "INTEGER", null, true));
        qx8 qx8Var14 = new qx8("cached_song", linkedHashMap14, wl1.r(linkedHashMap14, "bytes", new nx8(0, 1, "bytes", "INTEGER", null, true)), new LinkedHashSet());
        qx8 qx8VarD14 = tm8.d(pm7Var, "cached_song");
        if (!qx8Var14.equals(qx8VarD14)) {
            return new kx0(false, wl1.m("cached_song(com.auvalys.music.core.db.CachedSongEntity).\n Expected:\n", qx8Var14, "\n Found:\n", qx8VarD14));
        }
        LinkedHashMap linkedHashMap15 = new LinkedHashMap();
        linkedHashMap15.put("id", new nx8(1, 1, "id", "TEXT", null, true));
        linkedHashMap15.put("type", new nx8(0, 1, "type", "TEXT", null, true));
        linkedHashMap15.put("targetId", new nx8(0, 1, "targetId", "TEXT", null, true));
        linkedHashMap15.put("title", new nx8(0, 1, "title", "TEXT", null, true));
        linkedHashMap15.put("subtitle", new nx8(0, 1, "subtitle", "TEXT", null, false));
        linkedHashMap15.put("thumbnailUrl", new nx8(0, 1, "thumbnailUrl", "TEXT", null, false));
        linkedHashMap15.put("explicit", new nx8(0, 1, "explicit", "INTEGER", null, true));
        qx8 qx8Var15 = new qx8("speed_dial_pin", linkedHashMap15, wl1.r(linkedHashMap15, "createdAt", new nx8(0, 1, "createdAt", "INTEGER", null, true)), new LinkedHashSet());
        qx8 qx8VarD15 = tm8.d(pm7Var, "speed_dial_pin");
        if (!qx8Var15.equals(qx8VarD15)) {
            return new kx0(false, wl1.m("speed_dial_pin(com.auvalys.music.core.db.PinEntity).\n Expected:\n", qx8Var15, "\n Found:\n", qx8VarD15));
        }
        LinkedHashMap linkedHashMap16 = new LinkedHashMap();
        linkedHashMap16.put("id", new nx8(1, 1, "id", "TEXT", null, true));
        linkedHashMap16.put("title", new nx8(0, 1, "title", "TEXT", null, true));
        linkedHashMap16.put("author", new nx8(0, 1, "author", "TEXT", null, false));
        linkedHashMap16.put("thumbnailUrl", new nx8(0, 1, "thumbnailUrl", "TEXT", null, false));
        linkedHashMap16.put("channelId", new nx8(0, 1, "channelId", "TEXT", null, false));
        linkedHashMap16.put("savedAt", new nx8(0, 1, "savedAt", "INTEGER", null, false));
        linkedHashMap16.put("updatedAt", new nx8(0, 1, "updatedAt", "INTEGER", null, true));
        LinkedHashSet linkedHashSetR11 = wl1.r(linkedHashMap16, "episodeCount", new nx8(0, 1, "episodeCount", "INTEGER", null, false));
        LinkedHashSet linkedHashSet11 = new LinkedHashSet();
        linkedHashSet11.add(new px8("index_podcast_savedAt", false, r55.Y("savedAt"), r55.Y("ASC")));
        qx8 qx8Var16 = new qx8("podcast", linkedHashMap16, linkedHashSetR11, linkedHashSet11);
        qx8 qx8VarD16 = tm8.d(pm7Var, "podcast");
        if (!qx8Var16.equals(qx8VarD16)) {
            return new kx0(false, wl1.m("podcast(com.auvalys.music.core.db.PodcastEntity).\n Expected:\n", qx8Var16, "\n Found:\n", qx8VarD16));
        }
        LinkedHashMap linkedHashMap17 = new LinkedHashMap();
        linkedHashMap17.put("id", new nx8(1, 1, "id", "INTEGER", null, true));
        linkedHashMap17.put("recognizedAt", new nx8(0, 1, "recognizedAt", "INTEGER", null, true));
        linkedHashMap17.put("title", new nx8(0, 1, "title", "TEXT", null, true));
        linkedHashMap17.put("artist", new nx8(0, 1, "artist", "TEXT", null, true));
        linkedHashMap17.put("album", new nx8(0, 1, "album", "TEXT", null, false));
        linkedHashMap17.put("matchedVideoId", new nx8(0, 1, "matchedVideoId", "TEXT", null, false));
        linkedHashMap17.put("artworkUrl", new nx8(0, 1, "artworkUrl", "TEXT", null, false));
        linkedHashMap17.put("artworkLargeUrl", new nx8(0, 1, "artworkLargeUrl", "TEXT", null, false));
        linkedHashMap17.put("recordLabel", new nx8(0, 1, "recordLabel", "TEXT", null, false));
        linkedHashMap17.put("released", new nx8(0, 1, "released", "TEXT", null, false));
        linkedHashMap17.put("genreName", new nx8(0, 1, "genreName", "TEXT", null, false));
        linkedHashMap17.put("isrcCode", new nx8(0, 1, "isrcCode", "TEXT", null, false));
        linkedHashMap17.put("appleLink", new nx8(0, 1, "appleLink", "TEXT", null, false));
        linkedHashMap17.put("spotifyLink", new nx8(0, 1, "spotifyLink", "TEXT", null, false));
        LinkedHashSet linkedHashSetR12 = wl1.r(linkedHashMap17, "shazamLink", new nx8(0, 1, "shazamLink", "TEXT", null, false));
        LinkedHashSet linkedHashSet12 = new LinkedHashSet();
        linkedHashSet12.add(new px8("index_recognition_recognizedAt", false, r55.Y("recognizedAt"), r55.Y("ASC")));
        qx8 qx8Var17 = new qx8("recognition", linkedHashMap17, linkedHashSetR12, linkedHashSet12);
        qx8 qx8VarD17 = tm8.d(pm7Var, "recognition");
        if (!qx8Var17.equals(qx8VarD17)) {
            return new kx0(false, wl1.m("recognition(com.auvalys.music.core.db.RecognitionEntity).\n Expected:\n", qx8Var17, "\n Found:\n", qx8VarD17));
        }
        LinkedHashMap linkedHashMap18 = new LinkedHashMap();
        linkedHashMap18.put("songId", new nx8(1, 1, "songId", "TEXT", null, true));
        linkedHashMap18.put("uploadEntityId", new nx8(0, 1, "uploadEntityId", "TEXT", null, false));
        linkedHashMap18.put("uploadedAt", new nx8(0, 1, "uploadedAt", "INTEGER", null, false));
        linkedHashMap18.put("libraryAddToken", new nx8(0, 1, "libraryAddToken", "TEXT", null, false));
        linkedHashMap18.put("libraryRemoveToken", new nx8(0, 1, "libraryRemoveToken", "TEXT", null, false));
        linkedHashMap18.put("episode", new nx8(0, 1, "episode", "INTEGER", null, true));
        linkedHashMap18.put("laterAt", new nx8(0, 1, "laterAt", "INTEGER", null, false));
        linkedHashMap18.put("laterSetVideoId", new nx8(0, 1, "laterSetVideoId", "TEXT", null, false));
        LinkedHashSet linkedHashSetR13 = wl1.r(linkedHashMap18, "positionMs", new nx8(0, 1, "positionMs", "INTEGER", null, true));
        LinkedHashSet linkedHashSet13 = new LinkedHashSet();
        linkedHashSet13.add(new px8("index_song_remote_uploadEntityId", false, r55.Y("uploadEntityId"), r55.Y("ASC")));
        linkedHashSet13.add(new px8("index_song_remote_laterAt", false, r55.Y("laterAt"), r55.Y("ASC")));
        qx8 qx8Var18 = new qx8("song_remote", linkedHashMap18, linkedHashSetR13, linkedHashSet13);
        qx8 qx8VarD18 = tm8.d(pm7Var, "song_remote");
        if (!qx8Var18.equals(qx8VarD18)) {
            return new kx0(false, wl1.m("song_remote(com.auvalys.music.core.db.SongRemoteEntity).\n Expected:\n", qx8Var18, "\n Found:\n", qx8VarD18));
        }
        LinkedHashMap linkedHashMap19 = new LinkedHashMap();
        linkedHashMap19.put("artistId", new nx8(1, 1, "artistId", "TEXT", null, true));
        linkedHashMap19.put("channelId", new nx8(0, 1, "channelId", "TEXT", null, false));
        linkedHashMap19.put("podcastChannel", new nx8(0, 1, "podcastChannel", "INTEGER", null, true));
        linkedHashMap19.put("pageJson", new nx8(0, 1, "pageJson", "TEXT", null, false));
        qx8 qx8Var19 = new qx8("artist_extra", linkedHashMap19, wl1.r(linkedHashMap19, "pageAt", new nx8(0, 1, "pageAt", "INTEGER", null, true)), new LinkedHashSet());
        qx8 qx8VarD19 = tm8.d(pm7Var, "artist_extra");
        if (!qx8Var19.equals(qx8VarD19)) {
            return new kx0(false, wl1.m("artist_extra(com.auvalys.music.core.db.ArtistExtraEntity).\n Expected:\n", qx8Var19, "\n Found:\n", qx8VarD19));
        }
        LinkedHashMap linkedHashMap20 = new LinkedHashMap();
        linkedHashMap20.put("albumId", new nx8(1, 1, "albumId", "TEXT", null, true));
        linkedHashMap20.put("position", new nx8(2, 1, "position", "INTEGER", null, true));
        LinkedHashSet linkedHashSetR14 = wl1.r(linkedHashMap20, "songId", new nx8(0, 1, "songId", "TEXT", null, true));
        LinkedHashSet linkedHashSet14 = new LinkedHashSet();
        linkedHashSet14.add(new px8("index_album_song_songId", false, r55.Y("songId"), r55.Y("ASC")));
        qx8 qx8Var20 = new qx8("album_song", linkedHashMap20, linkedHashSetR14, linkedHashSet14);
        qx8 qx8VarD20 = tm8.d(pm7Var, "album_song");
        if (!qx8Var20.equals(qx8VarD20)) {
            return new kx0(false, wl1.m("album_song(com.auvalys.music.core.db.AlbumSongEntity).\n Expected:\n", qx8Var20, "\n Found:\n", qx8VarD20));
        }
        LinkedHashMap linkedHashMap21 = new LinkedHashMap();
        linkedHashMap21.put("songId", new nx8(1, 1, "songId", "TEXT", null, true));
        linkedHashMap21.put("relatedId", new nx8(2, 1, "relatedId", "TEXT", null, true));
        LinkedHashSet linkedHashSetR15 = wl1.r(linkedHashMap21, "position", new nx8(0, 1, "position", "INTEGER", null, true));
        LinkedHashSet linkedHashSet15 = new LinkedHashSet();
        linkedHashSet15.add(new px8("index_related_song_relatedId", false, r55.Y("relatedId"), r55.Y("ASC")));
        qx8 qx8Var21 = new qx8("related_song", linkedHashMap21, linkedHashSetR15, linkedHashSet15);
        qx8 qx8VarD21 = tm8.d(pm7Var, "related_song");
        if (!qx8Var21.equals(qx8VarD21)) {
            return new kx0(false, wl1.m("related_song(com.auvalys.music.core.db.RelatedSongEntity).\n Expected:\n", qx8Var21, "\n Found:\n", qx8VarD21));
        }
        LinkedHashMap linkedHashMap22 = new LinkedHashMap();
        linkedHashMap22.put("id", new nx8(1, 1, "id", "INTEGER", null, true));
        linkedHashMap22.put("songId", new nx8(0, 1, "songId", "TEXT", null, true));
        linkedHashMap22.put("day", new nx8(0, 1, "day", "INTEGER", null, true));
        LinkedHashSet linkedHashSetR16 = wl1.r(linkedHashMap22, "at", new nx8(0, 1, "at", "INTEGER", null, true));
        LinkedHashSet linkedHashSet16 = new LinkedHashSet();
        linkedHashSet16.add(new px8("index_play_removal_songId_day", false, r55.Z("songId", "day"), r55.Z("ASC", "ASC")));
        qx8 qx8Var22 = new qx8("play_removal", linkedHashMap22, linkedHashSetR16, linkedHashSet16);
        qx8 qx8VarD22 = tm8.d(pm7Var, "play_removal");
        if (!qx8Var22.equals(qx8VarD22)) {
            return new kx0(false, wl1.m("play_removal(com.auvalys.music.core.db.PlayRemovalEntity).\n Expected:\n", qx8Var22, "\n Found:\n", qx8VarD22));
        }
        LinkedHashMap linkedHashMap23 = new LinkedHashMap();
        linkedHashMap23.put("playlistId", new nx8(1, 1, "playlistId", "TEXT", null, true));
        linkedHashMap23.put("remoteCount", new nx8(0, 1, "remoteCount", "INTEGER", null, false));
        linkedHashMap23.put("syncedAt", new nx8(0, 1, "syncedAt", "INTEGER", null, true));
        qx8 qx8Var23 = new qx8("playlist_remote", linkedHashMap23, wl1.r(linkedHashMap23, "editingUntil", new nx8(0, 1, "editingUntil", "INTEGER", null, true)), new LinkedHashSet());
        qx8 qx8VarD23 = tm8.d(pm7Var, "playlist_remote");
        return !qx8Var23.equals(qx8VarD23) ? new kx0(false, wl1.m("playlist_remote(com.auvalys.music.core.db.PlaylistRemoteEntity).\n Expected:\n", qx8Var23, "\n Found:\n", qx8VarD23)) : new kx0(true, (String) null);
    }
}
