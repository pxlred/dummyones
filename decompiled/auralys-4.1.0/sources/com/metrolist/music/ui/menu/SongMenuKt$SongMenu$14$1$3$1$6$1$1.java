package com.metrolist.music.ui.menu;

import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.SetVideoIdEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.utils.SyncUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SongMenuKt$SongMenu$14$1$3$1$6$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MusicDatabase $database;
    public final /* synthetic */ boolean $isEpisodeSaved;
    public final /* synthetic */ Song $song;
    public final /* synthetic */ SyncUtils $syncUtils;
    public int I$0;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SongMenuKt$SongMenu$14$1$3$1$6$1$1(boolean z, MusicDatabase musicDatabase, Song song, SyncUtils syncUtils, Continuation continuation) {
        super(2, continuation);
        this.$isEpisodeSaved = z;
        this.$database = musicDatabase;
        this.$song = song;
        this.$syncUtils = syncUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SongMenuKt$SongMenu$14$1$3$1$6$1$1(this.$isEpisodeSaved, this.$database, this.$song, this.$syncUtils, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SongMenuKt$SongMenu$14$1$3$1$6$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        Song song = this.$song;
        SongEntity songEntity = song.song;
        boolean z3 = this.label;
        if (!z3) {
            ResultKt.throwOnFailure(obj);
            boolean z4 = this.$isEpisodeSaved;
            z = !z4;
            SongMenuKt$$ExternalSyntheticLambda59 songMenuKt$$ExternalSyntheticLambda59 = new SongMenuKt$$ExternalSyntheticLambda59(song, z, (byte) 1);
            MusicDatabase musicDatabase = this.$database;
            musicDatabase.query(songMenuKt$$ExternalSyntheticLambda59);
            if (z4) {
                String str = songEntity.id;
                this.I$0 = z ? 1 : 0;
                this.label = true;
                obj = musicDatabase.$$delegate_0.getSetVideoId(str, this);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                z2 = z ? 1 : 0;
            }
            this.$syncUtils.saveEpisode(songEntity.id, str, z);
            return Unit.INSTANCE;
        }
        if (!z3) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i = this.I$0;
        ResultKt.throwOnFailure(obj);
        z2 = i;
        SetVideoIdEntity setVideoIdEntity = (SetVideoIdEntity) obj;
        str = setVideoIdEntity != null ? setVideoIdEntity.setVideoId : null;
        z = z2;
        this.$syncUtils.saveEpisode(songEntity.id, str, z);
        return Unit.INSTANCE;
    }
}
