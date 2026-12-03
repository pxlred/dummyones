package com.metrolist.music.db;

import android.database.Cursor;
import android.database.SQLException;
import androidx.room.migration.AutoMigrationSpec;
import androidx.sqlite.SQLite;
import androidx.sqlite.db.framework.FrameworkSQLiteDatabase;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import io.ktor.http.ContentDisposition;
import io.ktor.http.LinkHeader;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.chrono.ChronoZonedDateTime;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ConnectionPool;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class Converters implements AutoMigrationSpec {
    public final /* synthetic */ byte $r8$classId;

    public static Long dateToTimestamp(LocalDateTime localDateTime) {
        ChronoZonedDateTime<LocalDate> chronoZonedDateTimeAtZone;
        Instant instant;
        if (localDateTime == null || (chronoZonedDateTimeAtZone = localDateTime.atZone((ZoneId) ZoneOffset.UTC)) == null || (instant = chronoZonedDateTimeAtZone.toInstant()) == null) {
            return null;
        }
        return Long.valueOf(instant.toEpochMilli());
    }

    public static LocalDateTime fromTimestamp(Long l) {
        if (l != null) {
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(l.longValue()), ZoneOffset.UTC);
        }
        return null;
    }

    /* JADX WARN: Finally extract failed */
    @Override // androidx.room.migration.AutoMigrationSpec
    public void onPostMigrate(FrameworkSQLiteDatabase frameworkSQLiteDatabase) throws IOException, SQLException {
        Cursor cursorQuery;
        ChronoZonedDateTime<LocalDate> chronoZonedDateTimeAtZone;
        Instant instant;
        ChronoZonedDateTime<LocalDate> chronoZonedDateTimeAtZone2;
        Instant instant2;
        boolean z;
        Long lValueOf = null;
        boolean z2 = true;
        boolean z3 = false;
        switch (this.$r8$classId) {
            case 1:
                frameworkSQLiteDatabase.getClass();
                frameworkSQLiteDatabase.execSQL("UPDATE album SET bookmarkedAt = lastUpdateTime");
                cursorQuery = frameworkSQLiteDatabase.query("SELECT DISTINCT albumId, albumName FROM song");
                while (cursorQuery.moveToNext()) {
                    try {
                        frameworkSQLiteDatabase.insert("album", 4, SQLite.contentValuesOf(new Pair("id", cursorQuery.getString(0)), new Pair(LinkHeader.Parameters.Title, cursorQuery.getString(1)), new Pair("songCount", 0), new Pair("duration", 0), new Pair("lastUpdateTime", 0)));
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                cursorQuery.close();
                frameworkSQLiteDatabase.query("CREATE INDEX IF NOT EXISTS `index_song_albumId` ON `song` (`albumId`)");
                return;
            case 2:
                frameworkSQLiteDatabase.getClass();
                return;
            case 3:
                frameworkSQLiteDatabase.getClass();
                LocalDateTime localDateTimeNow = LocalDateTime.now();
                frameworkSQLiteDatabase.execSQL("UPDATE playlist SET createdAt = '" + ((localDateTimeNow == null || (chronoZonedDateTimeAtZone2 = localDateTimeNow.atZone((ZoneId) ZoneOffset.UTC)) == null || (instant2 = chronoZonedDateTimeAtZone2.toInstant()) == null) ? null : Long.valueOf(instant2.toEpochMilli())) + "'");
                LocalDateTime localDateTimeNow2 = LocalDateTime.now();
                if (localDateTimeNow2 != null && (chronoZonedDateTimeAtZone = localDateTimeNow2.atZone((ZoneId) ZoneOffset.UTC)) != null && (instant = chronoZonedDateTimeAtZone.toInstant()) != null) {
                    lValueOf = Long.valueOf(instant.toEpochMilli());
                }
                frameworkSQLiteDatabase.execSQL("UPDATE playlist SET lastUpdateTime = '" + lValueOf + "'");
                return;
            case 4:
                frameworkSQLiteDatabase.getClass();
                frameworkSQLiteDatabase.execSQL("UPDATE playlist SET bookmarkedAt = lastUpdateTime");
                frameworkSQLiteDatabase.execSQL("UPDATE playlist SET isEditable = 1 WHERE browseId IS NOT NULL");
                return;
            case 5:
                frameworkSQLiteDatabase.getClass();
                frameworkSQLiteDatabase.execSQL("UPDATE song SET explicit = 0 WHERE explicit IS NULL");
                return;
            case 6:
                frameworkSQLiteDatabase.getClass();
                frameworkSQLiteDatabase.execSQL("UPDATE song SET explicit = 0 WHERE explicit IS NULL");
                return;
            case 7:
                frameworkSQLiteDatabase.getClass();
                try {
                    frameworkSQLiteDatabase.execSQL("ALTER TABLE song ADD COLUMN libraryAddToken TEXT DEFAULT ''");
                } catch (Exception unused) {
                    Timber.Forest.tag("Migration21To22");
                    ConnectionPool.w$1(new Object[0]);
                }
                try {
                    frameworkSQLiteDatabase.execSQL("ALTER TABLE song ADD COLUMN libraryRemoveToken TEXT DEFAULT ''");
                } catch (Exception unused2) {
                    Timber.Forest.tag("Migration21To22");
                    ConnectionPool.w$1(new Object[0]);
                }
                try {
                    frameworkSQLiteDatabase.execSQL("ALTER TABLE song ADD COLUMN romanizeLyrics INTEGER NOT NULL DEFAULT 1");
                } catch (Exception unused3) {
                    Timber.Forest.tag("Migration21To22");
                    ConnectionPool.w$1(new Object[0]);
                }
                try {
                    frameworkSQLiteDatabase.execSQL("ALTER TABLE song ADD COLUMN isDownloaded INTEGER NOT NULL DEFAULT 0");
                    return;
                } catch (Exception unused4) {
                    Timber.Forest.tag("Migration21To22");
                    ConnectionPool.w$1(new Object[0]);
                    return;
                }
            case 8:
                frameworkSQLiteDatabase.getClass();
                return;
            case 9:
                frameworkSQLiteDatabase.getClass();
                MusicDatabaseKt.addVersion24ColumnsIfMissing(frameworkSQLiteDatabase);
                return;
            case 10:
                frameworkSQLiteDatabase.getClass();
                cursorQuery = frameworkSQLiteDatabase.query("PRAGMA table_info('song')");
                try {
                    int columnIndex = cursorQuery.getColumnIndex(ContentDisposition.Parameters.Name);
                    while (true) {
                        if (cursorQuery.moveToNext()) {
                            if (Intrinsics.areEqual(columnIndex >= 0 ? cursorQuery.getString(columnIndex) : null, "isVideo")) {
                                z = true;
                            }
                        } else {
                            z = false;
                        }
                    }
                    cursorQuery.close();
                    if (!z) {
                        frameworkSQLiteDatabase.execSQL("ALTER TABLE song ADD COLUMN isVideo INTEGER NOT NULL DEFAULT 0");
                    }
                    cursorQuery = frameworkSQLiteDatabase.query("PRAGMA table_info('lyrics')");
                    try {
                        int columnIndex2 = cursorQuery.getColumnIndex(ContentDisposition.Parameters.Name);
                        while (true) {
                            if (cursorQuery.moveToNext()) {
                                if (Intrinsics.areEqual(columnIndex2 >= 0 ? cursorQuery.getString(columnIndex2) : null, "provider")) {
                                }
                            } else {
                                z2 = false;
                            }
                        }
                        cursorQuery.close();
                        if (z2) {
                            return;
                        }
                        frameworkSQLiteDatabase.execSQL("ALTER TABLE lyrics ADD COLUMN provider TEXT NOT NULL DEFAULT 'Unknown'");
                        return;
                    } catch (Throwable th) {
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                    }
                }
            case 11:
                frameworkSQLiteDatabase.getClass();
                cursorQuery = frameworkSQLiteDatabase.query("PRAGMA table_info('song')");
                try {
                    int columnIndex3 = cursorQuery.getColumnIndex(ContentDisposition.Parameters.Name);
                    boolean z4 = false;
                    boolean z5 = false;
                    while (cursorQuery.moveToNext()) {
                        String string = columnIndex3 >= 0 ? cursorQuery.getString(columnIndex3) : null;
                        if (string != null) {
                            int iHashCode = string.hashCode();
                            if (iHashCode != -694013204) {
                                if (iHashCode != -412055452) {
                                    if (iHashCode == 1659462015 && string.equals("uploadEntityId")) {
                                        z4 = true;
                                    }
                                } else if (string.equals("playbackPosition")) {
                                    z3 = true;
                                }
                            } else if (string.equals("isCached")) {
                                z5 = true;
                            }
                        }
                    }
                    cursorQuery.close();
                    if (!z3) {
                        frameworkSQLiteDatabase.execSQL("ALTER TABLE song ADD COLUMN playbackPosition INTEGER DEFAULT NULL");
                    }
                    if (!z4) {
                        frameworkSQLiteDatabase.execSQL("ALTER TABLE song ADD COLUMN uploadEntityId TEXT DEFAULT NULL");
                    }
                    if (z5) {
                        return;
                    }
                    frameworkSQLiteDatabase.execSQL("ALTER TABLE song ADD COLUMN isCached INTEGER NOT NULL DEFAULT 0");
                    return;
                } finally {
                    try {
                        throw th2;
                    } finally {
                    }
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                frameworkSQLiteDatabase.getClass();
                cursorQuery = frameworkSQLiteDatabase.query("SELECT id FROM playlist WHERE id NOT LIKE 'LP%'");
                while (cursorQuery.moveToNext()) {
                    try {
                        frameworkSQLiteDatabase.execSQL("UPDATE playlist SET browseId = '" + cursorQuery.getString(0) + "' WHERE id = '" + cursorQuery.getString(0) + "'");
                    } finally {
                    }
                }
                cursorQuery.close();
                return;
            default:
                frameworkSQLiteDatabase.getClass();
                cursorQuery = frameworkSQLiteDatabase.query("SELECT id, createDate FROM song");
                while (cursorQuery.moveToNext()) {
                    try {
                        frameworkSQLiteDatabase.execSQL("UPDATE song SET inLibrary = " + cursorQuery.getLong(1) + " WHERE id = '" + cursorQuery.getString(0) + "'");
                    } finally {
                    }
                }
                cursorQuery.close();
                return;
        }
    }
}
