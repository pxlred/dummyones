package com.metrolist.music.utils;

import com.metrolist.innertube.models.SongItem;
import com.metrolist.music.db.DatabaseDao$$ExternalSyntheticLambda0;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.SongEntity;
import io.ktor.http.MimesKt$$ExternalSyntheticLambda0;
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
public final class SyncUtils$executeSyncLibrarySongs$2$2$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ LocalDateTime $now;
    public final /* synthetic */ List $remoteSongs;
    public final /* synthetic */ Set $removed;
    public final /* synthetic */ Set $songIdsWithoutArtists;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public Object L$2;
    public List L$3;
    public Set L$4;
    public Iterator L$5;
    public SongItem L$7;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncUtils$executeSyncLibrarySongs$2$2$1$1(Set set, List list, LocalDateTime localDateTime, Set set2, Continuation continuation) {
        super(2, continuation);
        this.$removed = set;
        this.$remoteSongs = list;
        this.$now = localDateTime;
        this.$songIdsWithoutArtists = set2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SyncUtils$executeSyncLibrarySongs$2$2$1$1 syncUtils$executeSyncLibrarySongs$2$2$1$1 = new SyncUtils$executeSyncLibrarySongs$2$2$1$1(this.$removed, this.$remoteSongs, this.$now, this.$songIdsWithoutArtists, continuation);
        syncUtils$executeSyncLibrarySongs$2$2$1$1.L$0 = obj;
        return syncUtils$executeSyncLibrarySongs$2$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SyncUtils$executeSyncLibrarySongs$2$2$1$1) create((MusicDatabase) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
    
        if (r8 == r7) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0138  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0068 -> B:16:0x006c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e1 -> B:28:0x00e6). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Iterator it;
        List list;
        int i;
        LocalDateTime localDateTime;
        Set set;
        Iterator it2;
        MusicDatabase musicDatabase = (MusicDatabase) this.L$0;
        byte b = this.label;
        byte b2 = 0;
        Throwable th = null;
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
                LocalDateTime.now().getClass();
                SongEntity songEntityCopy$default = SongEntity.copy$default(songEntity, null, 0, null, null, null, false, null, null, null, null, null, 0, false, false, false, null, 134209535);
                musicDatabase.getClass();
                musicDatabase.$$delegate_0.update(songEntityCopy$default);
            }
            if (it.hasNext()) {
                List list2 = this.$remoteSongs;
                Iterator it3 = list2.iterator();
                list = list2;
                i = 0;
                localDateTime = this.$now;
                set = this.$songIdsWithoutArtists;
                it2 = it3;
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
            SongItem songItem = this.L$7;
            it2 = this.L$5;
            set = this.L$4;
            list = this.L$3;
            localDateTime = (LocalDateTime) this.L$2;
            ResultKt.throwOnFailure(obj);
            Object objSongEntity2 = obj;
            SongEntity songEntity2 = (SongEntity) objSongEntity2;
            int lastIndex = CollectionsKt__IterablesKt.getLastIndex(list) - i;
            Throwable th2 = th;
            CoroutineSingletons coroutineSingletons2 = coroutineSingletons;
            LocalDateTime localDateTimeMinusSeconds = localDateTime.minusSeconds(lastIndex);
            if (songEntity2 != null) {
                if (set.contains(songItem.id)) {
                    musicDatabase.insert(HexFormatKt.toMediaMetadata(songItem), new DatabaseDao$$ExternalSyntheticLambda0(b2));
                }
                if (songEntity2.inLibrary == null) {
                    localDateTimeMinusSeconds.getClass();
                    SongEntity songEntityWithLibraryMembership = songEntity2.withLibraryMembership(true, localDateTimeMinusSeconds);
                    musicDatabase.getClass();
                    musicDatabase.$$delegate_0.update(songEntityWithLibraryMembership);
                }
            } else {
                musicDatabase.insert(HexFormatKt.toMediaMetadata(songItem), new MimesKt$$ExternalSyntheticLambda0((byte) 19, localDateTimeMinusSeconds));
            }
            th = th2;
            i = i2;
            coroutineSingletons = coroutineSingletons2;
            if (it2.hasNext()) {
                Object next = it2.next();
                int i3 = i + 1;
                if (i < 0) {
                    Throwable th3 = th;
                    CollectionsKt__IterablesKt.throwIndexOverflow();
                    throw th3;
                }
                SongItem songItem2 = (SongItem) next;
                String str2 = songItem2.id;
                this.L$0 = musicDatabase;
                this.L$2 = localDateTime;
                this.L$3 = list;
                this.L$4 = set;
                this.L$5 = it2;
                this.L$7 = songItem2;
                this.I$0 = i3;
                this.I$1 = i;
                this.label = (byte) 2;
                objSongEntity2 = musicDatabase.$$delegate_0.songEntity(str2, this);
                if (objSongEntity2 != coroutineSingletons) {
                    songItem = songItem2;
                    i2 = i3;
                    SongEntity songEntity22 = (SongEntity) objSongEntity2;
                    int lastIndex2 = CollectionsKt__IterablesKt.getLastIndex(list) - i;
                    Throwable th22 = th;
                    CoroutineSingletons coroutineSingletons22 = coroutineSingletons;
                    LocalDateTime localDateTimeMinusSeconds2 = localDateTime.minusSeconds(lastIndex2);
                    if (songEntity22 != null) {
                    }
                    th = th22;
                    i = i2;
                    coroutineSingletons = coroutineSingletons22;
                    if (it2.hasNext()) {
                        return Unit.INSTANCE;
                    }
                }
                return coroutineSingletons;
            }
        }
    }
}
