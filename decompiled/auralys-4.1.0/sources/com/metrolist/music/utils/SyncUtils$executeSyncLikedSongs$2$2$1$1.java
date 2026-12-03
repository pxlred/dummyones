package com.metrolist.music.utils;

import androidx.compose.material3.SliderKt$$ExternalSyntheticLambda8;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.music.db.DatabaseDao$$ExternalSyntheticLambda0;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.SongEntity;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.HexFormatKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SyncUtils$executeSyncLikedSongs$2$2$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ LocalDateTime $now;
    public final /* synthetic */ List $remoteSongs;
    public final /* synthetic */ Set $removed;
    public final /* synthetic */ Set $songIdsWithoutArtists;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public Object L$2;
    public Set L$3;
    public Iterator L$4;
    public SongItem L$6;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncUtils$executeSyncLikedSongs$2$2$1$1(Set set, List list, LocalDateTime localDateTime, Set set2, Continuation continuation) {
        super(2, continuation);
        this.$removed = set;
        this.$remoteSongs = list;
        this.$now = localDateTime;
        this.$songIdsWithoutArtists = set2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SyncUtils$executeSyncLikedSongs$2$2$1$1 syncUtils$executeSyncLikedSongs$2$2$1$1 = new SyncUtils$executeSyncLikedSongs$2$2$1$1(this.$removed, this.$remoteSongs, this.$now, this.$songIdsWithoutArtists, continuation);
        syncUtils$executeSyncLikedSongs$2$2$1$1.L$0 = obj;
        return syncUtils$executeSyncLikedSongs$2$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SyncUtils$executeSyncLikedSongs$2$2$1$1) create((MusicDatabase) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0066, code lost:
    
        if (r8 == r7) goto L26;
     */
    /* JADX WARN: Path cross not found for [B:30:0x00de, B:32:0x00e2], limit reached: 50 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0066 -> B:16:0x0069). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00d4 -> B:28:0x00d9). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Iterator it2;
        int i;
        LocalDateTime localDateTime;
        Set set;
        LocalDateTime localDateTimeMinusSeconds;
        MusicDatabase musicDatabase = (MusicDatabase) this.L$0;
        byte b = this.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (b == 0) {
            ResultKt.throwOnFailure(obj);
            it = this.$removed.iterator();
            if (it.hasNext()) {
            }
        } else if (b == 1) {
            it = (Iterator) this.L$2;
            ResultKt.throwOnFailure(obj);
            Object objSongEntity = obj;
            SongEntity songEntity = (SongEntity) objSongEntity;
            if (songEntity != null) {
                SongEntity songEntityCopy$default = SongEntity.copy$default(songEntity, null, 0, null, null, null, false, null, null, null, null, null, 0, false, false, false, null, 134214655);
                musicDatabase.getClass();
                musicDatabase.$$delegate_0.update(songEntityCopy$default);
            }
            if (it.hasNext()) {
                it2 = this.$remoteSongs.iterator();
                i = 0;
                localDateTime = this.$now;
                set = this.$songIdsWithoutArtists;
                if (it2.hasNext()) {
                }
            } else {
                String str = (String) it.next();
                this.L$0 = musicDatabase;
                this.L$2 = it;
                this.L$3 = null;
                this.L$4 = null;
                this.label = (byte) 1;
                objSongEntity = musicDatabase.$$delegate_0.songEntity(str, this);
            }
        } else {
            if (b != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.I$1;
            int i2 = this.I$0;
            SongItem songItem = this.L$6;
            it2 = this.L$4;
            set = this.L$3;
            localDateTime = (LocalDateTime) this.L$2;
            ResultKt.throwOnFailure(obj);
            Object objSongEntity2 = obj;
            SongEntity songEntity2 = (SongEntity) objSongEntity2;
            if (songEntity2 != null || (localDateTimeMinusSeconds = songEntity2.likedDate) == null) {
                localDateTimeMinusSeconds = localDateTime.minusSeconds(i);
            }
            boolean zIsVideoSong = songItem.isVideoSong();
            if (songEntity2 != null) {
                if (set.contains(songItem.id)) {
                    musicDatabase.insert(HexFormatKt.toMediaMetadata(songItem), new DatabaseDao$$ExternalSyntheticLambda0((byte) 0));
                }
                if (!songEntity2.liked || songEntity2.likedDate == null || songEntity2.isVideo != zIsVideoSong) {
                    SongEntity songEntityCopy$default2 = SongEntity.copy$default(songEntity2, null, 0, null, null, null, true, localDateTimeMinusSeconds, null, null, null, null, 0, false, false, zIsVideoSong, null, 130020351);
                    musicDatabase.getClass();
                    musicDatabase.$$delegate_0.update(songEntityCopy$default2);
                }
            } else {
                musicDatabase.insert(HexFormatKt.toMediaMetadata(songItem), new SliderKt$$ExternalSyntheticLambda8(localDateTimeMinusSeconds, zIsVideoSong, (byte) 6));
            }
            i = i2;
            if (it2.hasNext()) {
                Object next = it2.next();
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__IterablesKt.throwIndexOverflow();
                    throw null;
                }
                SongItem songItem2 = (SongItem) next;
                String str2 = songItem2.id;
                this.L$0 = musicDatabase;
                this.L$2 = localDateTime;
                this.L$3 = set;
                this.L$4 = it2;
                this.L$6 = songItem2;
                this.I$0 = i3;
                this.I$1 = i;
                this.label = (byte) 2;
                objSongEntity2 = musicDatabase.$$delegate_0.songEntity(str2, this);
                if (objSongEntity2 != coroutineSingletons) {
                    songItem = songItem2;
                    i2 = i3;
                    SongEntity songEntity22 = (SongEntity) objSongEntity2;
                    if (songEntity22 != null) {
                    }
                    localDateTimeMinusSeconds = localDateTime.minusSeconds(i);
                    boolean zIsVideoSong2 = songItem.isVideoSong();
                    if (songEntity22 != null) {
                    }
                    i = i2;
                    if (it2.hasNext()) {
                        return Unit.INSTANCE;
                    }
                }
                return coroutineSingletons;
            }
        }
    }
}
