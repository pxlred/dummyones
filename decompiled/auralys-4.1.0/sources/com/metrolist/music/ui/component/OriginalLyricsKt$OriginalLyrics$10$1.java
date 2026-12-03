package com.metrolist.music.ui.component;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.lyrics.LyricsEntry;
import com.metrolist.music.lyrics.LyricsUtils;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.ui.player.PlayerKt$BottomSheetPlayer$13$1;
import com.metrolist.music.ui.screens.StatsScreenKt$$ExternalSyntheticLambda0;
import com.metrolist.music.viewmodels.BackupRestoreViewModel;
import com.metrolist.music.viewmodels.CsvImportState;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class OriginalLyricsKt$OriginalLyrics$10$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ParcelableSnapshotMutableIntState $currentLineIndex$delegate;
    public final /* synthetic */ Object $currentPlaybackPosition$delegate;
    public final /* synthetic */ State $currentSong$delegate;
    public final /* synthetic */ MutableState $isSeeking$delegate;
    public final /* synthetic */ List $lines;
    public final /* synthetic */ Object $lyrics;
    public final /* synthetic */ Object $playerConnection;
    public final /* synthetic */ byte $r8$classId = 1;
    public final /* synthetic */ Object $sliderPositionProvider;
    public /* synthetic */ Object L$0;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OriginalLyricsKt$OriginalLyrics$10$1(BackupRestoreViewModel backupRestoreViewModel, Context context, Uri uri, CsvImportState csvImportState, SnapshotStateList snapshotStateList, SnapshotStateList snapshotStateList2, ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.L$0 = backupRestoreViewModel;
        this.$lyrics = context;
        this.$sliderPositionProvider = uri;
        this.$playerConnection = csvImportState;
        this.$lines = snapshotStateList;
        this.$currentPlaybackPosition$delegate = snapshotStateList2;
        this.$currentLineIndex$delegate = parcelableSnapshotMutableIntState;
        this.$isSeeking$delegate = mutableState;
        this.$currentSong$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$currentPlaybackPosition$delegate;
        Object obj3 = this.$playerConnection;
        Object obj4 = this.$sliderPositionProvider;
        Object obj5 = this.$lyrics;
        switch (b) {
            case 0:
                State state = this.$currentSong$delegate;
                OriginalLyricsKt$OriginalLyrics$10$1 originalLyricsKt$OriginalLyrics$10$1 = new OriginalLyricsKt$OriginalLyrics$10$1((String) obj5, (Function0) obj4, (PlayerConnection) obj3, this.$lines, this.$currentLineIndex$delegate, this.$isSeeking$delegate, (ParcelableSnapshotMutableLongState) obj2, state, continuation);
                originalLyricsKt$OriginalLyrics$10$1.L$0 = obj;
                return originalLyricsKt$OriginalLyrics$10$1;
            default:
                return new OriginalLyricsKt$OriginalLyrics$10$1((BackupRestoreViewModel) this.L$0, (Context) obj5, (Uri) obj4, (CsvImportState) obj3, (SnapshotStateList) this.$lines, (SnapshotStateList) obj2, this.$currentLineIndex$delegate, this.$isSeeking$delegate, (MutableState) this.$currentSong$delegate, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
        }
        return ((OriginalLyricsKt$OriginalLyrics$10$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:44:0x010c, B:47:0x0113], limit reached: 64 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013d A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00d0 -> B:34:0x00d5). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineScope coroutineScope;
        int size;
        SongEntity songEntity;
        Object objWithContext;
        OriginalLyricsKt$OriginalLyrics$10$1 originalLyricsKt$OriginalLyrics$10$1 = this;
        byte b = originalLyricsKt$OriginalLyrics$10$1.$r8$classId;
        Unit unit = Unit.INSTANCE;
        State state = originalLyricsKt$OriginalLyrics$10$1.$currentSong$delegate;
        MutableState mutableState = originalLyricsKt$OriginalLyrics$10$1.$isSeeking$delegate;
        Object obj2 = originalLyricsKt$OriginalLyrics$10$1.$playerConnection;
        Object obj3 = originalLyricsKt$OriginalLyrics$10$1.$sliderPositionProvider;
        Object obj4 = originalLyricsKt$OriginalLyrics$10$1.$lyrics;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = originalLyricsKt$OriginalLyrics$10$1.$currentLineIndex$delegate;
        Object obj5 = originalLyricsKt$OriginalLyrics$10$1.$currentPlaybackPosition$delegate;
        List list = originalLyricsKt$OriginalLyrics$10$1.$lines;
        boolean z = false;
        boolean z2 = true;
        switch (b) {
            case 0:
                String str = (String) obj4;
                CoroutineScope coroutineScope2 = (CoroutineScope) originalLyricsKt$OriginalLyrics$10$1.L$0;
                boolean z3 = originalLyricsKt$OriginalLyrics$10$1.label;
                if (!z3) {
                    ResultKt.throwOnFailure(obj);
                    if (str == null || str.length() == 0 || !StringsKt__StringsJVMKt.startsWith(str, "[", false)) {
                        int i = OriginalLyricsKt.$r8$clinit;
                        parcelableSnapshotMutableIntState.setIntValue(-1);
                        break;
                    }
                    if (AwaitKt.isActive(coroutineScope2)) {
                    }
                } else if (!z3) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    Long l = (Long) ((Function0) obj3).invoke();
                    boolean z4 = l == null ? z2 : z;
                    int i2 = OriginalLyricsKt.$r8$clinit;
                    mutableState.setValue(Boolean.valueOf(z4));
                    long jLongValue = l == null ? l.longValue() : ((PlayerConnection) obj2).getPlayerSafe().getCurrentPosition();
                    ((ParcelableSnapshotMutableLongState) obj5).setLongValue(jLongValue);
                    Song song = (Song) state.getValue();
                    ?? r9 = (song != null || (songEntity = song.song) == null) ? z : songEntity.lyricsOffset;
                    LyricsUtils lyricsUtils = LyricsUtils.INSTANCE;
                    boolean z5 = z2;
                    long j = jLongValue + ((long) r9);
                    int size2 = list.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            coroutineScope = coroutineScope2;
                            if (((LyricsEntry) list.get(i3)).time >= j + 100) {
                                size = i3 - 1;
                            } else {
                                i3++;
                                coroutineScope2 = coroutineScope;
                            }
                        } else {
                            coroutineScope = coroutineScope2;
                            size = list.size() - 1;
                        }
                    }
                    parcelableSnapshotMutableIntState.setIntValue(size);
                    originalLyricsKt$OriginalLyrics$10$1 = this;
                    coroutineScope2 = coroutineScope;
                    z2 = z5;
                    z = false;
                    if (AwaitKt.isActive(coroutineScope2)) {
                        originalLyricsKt$OriginalLyrics$10$1.L$0 = coroutineScope2;
                        originalLyricsKt$OriginalLyrics$10$1.label = z2;
                        if (AwaitKt.delay(8L, originalLyricsKt$OriginalLyrics$10$1) == coroutineSingletons) {
                            break;
                        }
                        Long l2 = (Long) ((Function0) obj3).invoke();
                        if (l2 == null) {
                        }
                        int i22 = OriginalLyricsKt.$r8$clinit;
                        mutableState.setValue(Boolean.valueOf(z4));
                        if (l2 == null) {
                        }
                        ((ParcelableSnapshotMutableLongState) obj5).setLongValue(jLongValue);
                        Song song2 = (Song) state.getValue();
                        if (song2 != null) {
                        }
                        LyricsUtils lyricsUtils2 = LyricsUtils.INSTANCE;
                        boolean z52 = z2;
                        long j2 = jLongValue + ((long) r9);
                        int size22 = list.size();
                        int i32 = 0;
                        while (true) {
                            if (i32 >= size22) {
                            }
                            i32++;
                            coroutineScope2 = coroutineScope;
                        }
                        parcelableSnapshotMutableIntState.setIntValue(size);
                        originalLyricsKt$OriginalLyrics$10$1 = this;
                        coroutineScope2 = coroutineScope;
                        z2 = z52;
                        z = false;
                        if (AwaitKt.isActive(coroutineScope2)) {
                        }
                    }
                }
                break;
            default:
                SnapshotStateList snapshotStateList = (SnapshotStateList) list;
                SnapshotStateList snapshotStateList2 = (SnapshotStateList) obj5;
                boolean z6 = originalLyricsKt$OriginalLyrics$10$1.label;
                if (!z6) {
                    ResultKt.throwOnFailure(obj);
                    BackupRestoreViewModel backupRestoreViewModel = (BackupRestoreViewModel) originalLyricsKt$OriginalLyrics$10$1.L$0;
                    Uri uri = (Uri) obj3;
                    CsvImportState csvImportState = (CsvImportState) obj2;
                    BottomSheetKt$$ExternalSyntheticLambda9 bottomSheetKt$$ExternalSyntheticLambda9 = new BottomSheetKt$$ExternalSyntheticLambda9(parcelableSnapshotMutableIntState, (byte) 7);
                    StatsScreenKt$$ExternalSyntheticLambda0 statsScreenKt$$ExternalSyntheticLambda0 = new StatsScreenKt$$ExternalSyntheticLambda0(snapshotStateList2, (byte) 1);
                    originalLyricsKt$OriginalLyrics$10$1.label = true;
                    backupRestoreViewModel.getClass();
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    objWithContext = AwaitKt.withContext(DefaultIoScheduler.INSTANCE, new PlayerKt$BottomSheetPlayer$13$1((Context) obj4, uri, csvImportState, backupRestoreViewModel, statsScreenKt$$ExternalSyntheticLambda0, bottomSheetKt$$ExternalSyntheticLambda9, null), originalLyricsKt$OriginalLyrics$10$1);
                    if (objWithContext == coroutineSingletons) {
                        break;
                    }
                } else if (!z6) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                }
                ArrayList arrayList = (ArrayList) objWithContext;
                snapshotStateList.clear();
                snapshotStateList.addAll(arrayList);
                if (!arrayList.isEmpty()) {
                    mutableState.setValue(Boolean.FALSE);
                    parcelableSnapshotMutableIntState.setIntValue(0);
                    snapshotStateList2.clear();
                    ((MutableState) state).setValue(Boolean.TRUE);
                    break;
                }
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OriginalLyricsKt$OriginalLyrics$10$1(String str, Function0 function0, PlayerConnection playerConnection, List list, ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState, MutableState mutableState, ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState, State state, Continuation continuation) {
        super(2, continuation);
        this.$lyrics = str;
        this.$sliderPositionProvider = function0;
        this.$playerConnection = playerConnection;
        this.$lines = list;
        this.$currentLineIndex$delegate = parcelableSnapshotMutableIntState;
        this.$isSeeking$delegate = mutableState;
        this.$currentPlaybackPosition$delegate = parcelableSnapshotMutableLongState;
        this.$currentSong$delegate = state;
    }
}
