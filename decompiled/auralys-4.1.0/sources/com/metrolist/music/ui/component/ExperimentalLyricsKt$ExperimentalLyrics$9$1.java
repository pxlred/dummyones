package com.metrolist.music.ui.component;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.Stack;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.lyrics.LyricsEntry;
import com.metrolist.music.lyrics.LyricsUtils;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda13;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntProgressionIterator;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class ExperimentalLyricsKt$ExperimentalLyrics$9$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $activeLineIndices$delegate;
    public final /* synthetic */ ParcelableSnapshotMutableLongState $currentPositionState$delegate;
    public final /* synthetic */ MutableState $currentSong$delegate;
    public final /* synthetic */ boolean $hasWordTimings;
    public final /* synthetic */ MutableState $isSeeking$delegate;
    public final /* synthetic */ ParcelableSnapshotMutableIntState $lastMainMaxSeen$delegate;
    public final /* synthetic */ MutableState $lines$delegate;
    public final /* synthetic */ String $lyrics;
    public final /* synthetic */ PlayerConnection $playerConnection;
    public final /* synthetic */ MutableState $previousScrollActiveIndices$delegate;
    public final /* synthetic */ ParcelableSnapshotMutableIntState $scrollTargetIndex$delegate;
    public final /* synthetic */ Function0 $sliderPositionProvider;
    public final /* synthetic */ ParcelableSnapshotMutableLongState $smoothPositionForSync$delegate;
    public long J$0;
    public long J$1;
    public long J$2;
    public /* synthetic */ Object L$0;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExperimentalLyricsKt$ExperimentalLyrics$9$1(String str, PlayerConnection playerConnection, Function0 function0, boolean z, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState, ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState2, MutableState mutableState4, ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState, MutableState mutableState5, ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2, Continuation continuation) {
        super(2, continuation);
        this.$lyrics = str;
        this.$playerConnection = playerConnection;
        this.$sliderPositionProvider = function0;
        this.$hasWordTimings = z;
        this.$lines$delegate = mutableState;
        this.$activeLineIndices$delegate = mutableState2;
        this.$isSeeking$delegate = mutableState3;
        this.$currentPositionState$delegate = parcelableSnapshotMutableLongState;
        this.$smoothPositionForSync$delegate = parcelableSnapshotMutableLongState2;
        this.$currentSong$delegate = mutableState4;
        this.$scrollTargetIndex$delegate = parcelableSnapshotMutableIntState;
        this.$previousScrollActiveIndices$delegate = mutableState5;
        this.$lastMainMaxSeen$delegate = parcelableSnapshotMutableIntState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ExperimentalLyricsKt$ExperimentalLyrics$9$1 experimentalLyricsKt$ExperimentalLyrics$9$1 = new ExperimentalLyricsKt$ExperimentalLyrics$9$1(this.$lyrics, this.$playerConnection, this.$sliderPositionProvider, this.$hasWordTimings, this.$lines$delegate, this.$activeLineIndices$delegate, this.$isSeeking$delegate, this.$currentPositionState$delegate, this.$smoothPositionForSync$delegate, this.$currentSong$delegate, this.$scrollTargetIndex$delegate, this.$previousScrollActiveIndices$delegate, this.$lastMainMaxSeen$delegate, continuation);
        experimentalLyricsKt$ExperimentalLyrics$9$1.L$0 = obj;
        return experimentalLyricsKt$ExperimentalLyrics$9$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ExperimentalLyricsKt$ExperimentalLyrics$9$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Path cross not found for [B:125:0x0286, B:106:0x024a], limit reached: 183 */
    /* JADX WARN: Path cross not found for [B:127:0x0292, B:128:0x0295], limit reached: 183 */
    /* JADX WARN: Path cross not found for [B:40:0x00ee, B:44:0x00ff], limit reached: 183 */
    /* JADX WARN: Path cross not found for [B:46:0x0109, B:49:0x0110], limit reached: 183 */
    /* JADX WARN: Removed duplicated region for block: B:106:0x024a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0295 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0332 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0214  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007b -> B:22:0x007e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        long currentPosition;
        long jCurrentTimeMillis;
        long j;
        long jLongValue;
        Iterator it;
        Iterator it2;
        Iterator it3;
        Integer num;
        int i;
        int iIntValue;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState;
        boolean zBooleanValue;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2;
        boolean z;
        Iterator it4;
        Object next;
        int iIntValue2;
        Iterator it5;
        SongEntity songEntity;
        ExperimentalLyricsKt$ExperimentalLyrics$9$1 experimentalLyricsKt$ExperimentalLyrics$9$1 = this;
        CoroutineScope coroutineScope = (CoroutineScope) experimentalLyricsKt$ExperimentalLyrics$9$1.L$0;
        boolean z2 = experimentalLyricsKt$ExperimentalLyrics$9$1.label;
        Unit unit2 = Unit.INSTANCE;
        MutableState mutableState = experimentalLyricsKt$ExperimentalLyrics$9$1.$activeLineIndices$delegate;
        PlayerConnection playerConnection = experimentalLyricsKt$ExperimentalLyrics$9$1.$playerConnection;
        boolean z3 = true;
        MutableState mutableState2 = experimentalLyricsKt$ExperimentalLyrics$9$1.$lines$delegate;
        if (!z2) {
            unit = unit2;
            ResultKt.throwOnFailure(obj);
            String str = experimentalLyricsKt$ExperimentalLyrics$9$1.$lyrics;
            if (str == null || str.length() == 0 || ((List) mutableState2.getValue()).isEmpty()) {
                mutableState.setValue(EmptySet.INSTANCE);
                return unit;
            }
            currentPosition = playerConnection.getPlayerSafe().getCurrentPosition();
            jCurrentTimeMillis = System.currentTimeMillis();
            j = 0;
            if (AwaitKt.isActive(coroutineScope)) {
            }
        } else {
            if (!z2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = experimentalLyricsKt$ExperimentalLyrics$9$1.J$2;
            jCurrentTimeMillis = experimentalLyricsKt$ExperimentalLyrics$9$1.J$1;
            unit = unit2;
            currentPosition = experimentalLyricsKt$ExperimentalLyrics$9$1.J$0;
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Long l = (Long) experimentalLyricsKt$ExperimentalLyrics$9$1.$sliderPositionProvider.invoke();
            Boolean boolValueOf = Boolean.valueOf(l == null ? z3 : false);
            CoroutineScope coroutineScope2 = coroutineScope;
            MutableState mutableState3 = experimentalLyricsKt$ExperimentalLyrics$9$1.$isSeeking$delegate;
            mutableState3.setValue(boolValueOf);
            if (((Boolean) mutableState3.getValue()).booleanValue()) {
                long currentPosition2 = playerConnection.getPlayerSafe().getCurrentPosition();
                if (currentPosition2 != currentPosition) {
                    jCurrentTimeMillis = jCurrentTimeMillis2;
                    currentPosition = currentPosition2;
                }
                long j2 = jCurrentTimeMillis2 - jCurrentTimeMillis;
                if (!playerConnection.getPlayerSafe().isPlaying()) {
                    j2 = 0;
                }
                jLongValue = currentPosition + j2;
            } else {
                l.getClass();
                jLongValue = l.longValue();
            }
            long j3 = jLongValue;
            long j4 = currentPosition;
            experimentalLyricsKt$ExperimentalLyrics$9$1.$currentPositionState$delegate.setLongValue(j3);
            experimentalLyricsKt$ExperimentalLyrics$9$1.$smoothPositionForSync$delegate.setLongValue(j3);
            if (!((Boolean) mutableState3.getValue()).booleanValue() || jCurrentTimeMillis2 - j >= 33) {
                Song song = (Song) experimentalLyricsKt$ExperimentalLyrics$9$1.$currentSong$delegate.getValue();
                long j5 = j3 + ((song != null || (songEntity = song.song) == null) ? 0 : songEntity.lyricsOffset);
                LyricsUtils lyricsUtils = LyricsUtils.INSTANCE;
                LinkedHashSet linkedHashSetFindActiveLineIndices = LyricsUtils.findActiveLineIndices((List) mutableState2.getValue(), j5);
                LinkedHashSet linkedHashSetFindActiveLineIndices2 = LyricsUtils.findActiveLineIndices((List) mutableState2.getValue(), j5 + (!experimentalLyricsKt$ExperimentalLyrics$9$1.$hasWordTimings ? 0L : 250L));
                Set mutableSet = CollectionsKt.toMutableSet(linkedHashSetFindActiveLineIndices2);
                it = linkedHashSetFindActiveLineIndices2.iterator();
                while (it.hasNext()) {
                    int iIntValue3 = ((Number) it.next()).intValue();
                    LyricsEntry lyricsEntry = (LyricsEntry) CollectionsKt.getOrNull(iIntValue3, (List) mutableState2.getValue());
                    if (lyricsEntry != null && lyricsEntry.isBackground) {
                        while (true) {
                            iIntValue3--;
                            if (-1 < iIntValue3) {
                                LyricsEntry lyricsEntry2 = (LyricsEntry) CollectionsKt.getOrNull(iIntValue3, (List) mutableState2.getValue());
                                if (lyricsEntry2 != null && !lyricsEntry2.isBackground) {
                                    mutableSet.add(new Integer(iIntValue3));
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                }
                Set mutableSet2 = CollectionsKt.toMutableSet(linkedHashSetFindActiveLineIndices);
                it2 = linkedHashSetFindActiveLineIndices.iterator();
                while (it2.hasNext()) {
                    int iIntValue4 = ((Number) it2.next()).intValue();
                    LyricsEntry lyricsEntry3 = (LyricsEntry) CollectionsKt.getOrNull(iIntValue4, (List) mutableState2.getValue());
                    if (lyricsEntry3 != null && lyricsEntry3.isBackground) {
                        while (true) {
                            iIntValue4--;
                            if (-1 < iIntValue4) {
                                LyricsEntry lyricsEntry4 = (LyricsEntry) CollectionsKt.getOrNull(iIntValue4, (List) mutableState2.getValue());
                                if (lyricsEntry4 != null && !lyricsEntry4.isBackground) {
                                    mutableSet2.add(new Integer(iIntValue4));
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                it3 = mutableSet.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    Iterator it6 = it3;
                    LyricsEntry lyricsEntry5 = (LyricsEntry) CollectionsKt.getOrNull(((Number) next2).intValue(), (List) mutableState2.getValue());
                    if (lyricsEntry5 != null && !lyricsEntry5.isBackground) {
                        arrayList.add(next2);
                    }
                    it3 = it6;
                }
                num = (Integer) CollectionsKt.maxOrNull(arrayList);
                if (num == null) {
                    Integer num2 = (Integer) CollectionsKt.maxOrNull(mutableSet);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        i = -1;
                        parcelableSnapshotMutableIntState = experimentalLyricsKt$ExperimentalLyrics$9$1.$scrollTargetIndex$delegate;
                        boolean zContains = mutableSet.contains(new Integer(parcelableSnapshotMutableIntState.getIntValue()));
                        boolean zIsEmpty = mutableSet.isEmpty();
                        zBooleanValue = ((Boolean) mutableState3.getValue()).booleanValue();
                        parcelableSnapshotMutableIntState2 = experimentalLyricsKt$ExperimentalLyrics$9$1.$lastMainMaxSeen$delegate;
                        MutableState mutableState4 = experimentalLyricsKt$ExperimentalLyrics$9$1.$previousScrollActiveIndices$delegate;
                        if (!zBooleanValue && ((zContains || zIsEmpty || i <= parcelableSnapshotMutableIntState.getIntValue()) && ((zContains || !zIsEmpty || ((Set) mutableState4.getValue()).isEmpty()) && ((parcelableSnapshotMutableIntState.getIntValue() != -1 || zIsEmpty) && (!((Set) mutableState4.getValue()).isEmpty() || zIsEmpty || i <= parcelableSnapshotMutableIntState.getIntValue()))))) {
                            z = true;
                        } else {
                            if (!((Boolean) mutableState3.getValue()).booleanValue() && ((zContains || zIsEmpty) && !zContains && zIsEmpty)) {
                                z = true;
                                it4 = UuidKt.until(parcelableSnapshotMutableIntState2.getIntValue() + 1, ((List) mutableState2.getValue()).size()).iterator();
                                while (true) {
                                    if (!((IntProgressionIterator) it4).hasNext) {
                                        next = ((IntIterator) it4).next();
                                        it5 = it4;
                                        LyricsEntry lyricsEntry6 = (LyricsEntry) CollectionsKt.getOrNull(((Number) next).intValue(), (List) mutableState2.getValue());
                                        if (lyricsEntry6 != null && !lyricsEntry6.isBackground) {
                                            break;
                                        }
                                        it4 = it5;
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                Integer num3 = (Integer) next;
                                iIntValue2 = num3 == null ? num3.intValue() : parcelableSnapshotMutableIntState.getIntValue();
                            } else {
                                z = true;
                                iIntValue2 = i;
                            }
                            if (iIntValue2 != -1 && (((Boolean) mutableState3.getValue()).booleanValue() || iIntValue2 > parcelableSnapshotMutableIntState.getIntValue())) {
                                parcelableSnapshotMutableIntState.setIntValue(iIntValue2);
                            }
                        }
                        if (i > parcelableSnapshotMutableIntState2.getIntValue() && i != -1) {
                            parcelableSnapshotMutableIntState2.setIntValue(i);
                        }
                        mutableState4.setValue(mutableSet);
                        mutableState.setValue(mutableSet2);
                        experimentalLyricsKt$ExperimentalLyrics$9$1 = this;
                        coroutineScope = coroutineScope2;
                        z3 = z;
                        currentPosition = j4;
                        j = jCurrentTimeMillis2;
                    }
                } else {
                    iIntValue = num.intValue();
                }
                i = iIntValue;
                parcelableSnapshotMutableIntState = experimentalLyricsKt$ExperimentalLyrics$9$1.$scrollTargetIndex$delegate;
                boolean zContains2 = mutableSet.contains(new Integer(parcelableSnapshotMutableIntState.getIntValue()));
                boolean zIsEmpty2 = mutableSet.isEmpty();
                zBooleanValue = ((Boolean) mutableState3.getValue()).booleanValue();
                parcelableSnapshotMutableIntState2 = experimentalLyricsKt$ExperimentalLyrics$9$1.$lastMainMaxSeen$delegate;
                MutableState mutableState42 = experimentalLyricsKt$ExperimentalLyrics$9$1.$previousScrollActiveIndices$delegate;
                if (zBooleanValue) {
                    z = true;
                    if (i > parcelableSnapshotMutableIntState2.getIntValue()) {
                        parcelableSnapshotMutableIntState2.setIntValue(i);
                    }
                    mutableState42.setValue(mutableSet);
                    mutableState.setValue(mutableSet2);
                    experimentalLyricsKt$ExperimentalLyrics$9$1 = this;
                    coroutineScope = coroutineScope2;
                    z3 = z;
                    currentPosition = j4;
                    j = jCurrentTimeMillis2;
                }
                if (((Boolean) mutableState3.getValue()).booleanValue()) {
                    z = true;
                    it4 = UuidKt.until(parcelableSnapshotMutableIntState2.getIntValue() + 1, ((List) mutableState2.getValue()).size()).iterator();
                    while (true) {
                        if (!((IntProgressionIterator) it4).hasNext) {
                        }
                        it4 = it5;
                    }
                    Integer num32 = (Integer) next;
                    if (num32 == null) {
                    }
                    if (iIntValue2 != -1) {
                        parcelableSnapshotMutableIntState.setIntValue(iIntValue2);
                    }
                    if (i > parcelableSnapshotMutableIntState2.getIntValue()) {
                    }
                    mutableState42.setValue(mutableSet);
                    mutableState.setValue(mutableSet2);
                    experimentalLyricsKt$ExperimentalLyrics$9$1 = this;
                    coroutineScope = coroutineScope2;
                    z3 = z;
                    currentPosition = j4;
                    j = jCurrentTimeMillis2;
                }
                z = true;
                iIntValue2 = i;
                if (iIntValue2 != -1) {
                }
                if (i > parcelableSnapshotMutableIntState2.getIntValue()) {
                }
                mutableState42.setValue(mutableSet);
                mutableState.setValue(mutableSet2);
                experimentalLyricsKt$ExperimentalLyrics$9$1 = this;
                coroutineScope = coroutineScope2;
                z3 = z;
                currentPosition = j4;
                j = jCurrentTimeMillis2;
            } else {
                coroutineScope = coroutineScope2;
                currentPosition = j4;
                z3 = true;
            }
            if (AwaitKt.isActive(coroutineScope)) {
                AlbumMenuKt$$ExternalSyntheticLambda13 albumMenuKt$$ExternalSyntheticLambda13 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 11);
                experimentalLyricsKt$ExperimentalLyrics$9$1.L$0 = coroutineScope;
                experimentalLyricsKt$ExperimentalLyrics$9$1.J$0 = currentPosition;
                experimentalLyricsKt$ExperimentalLyrics$9$1.J$1 = jCurrentTimeMillis;
                experimentalLyricsKt$ExperimentalLyrics$9$1.J$2 = j;
                experimentalLyricsKt$ExperimentalLyrics$9$1.label = z3;
                Object objWithFrameNanos = Stack.getMonotonicFrameClock(experimentalLyricsKt$ExperimentalLyrics$9$1.getContext()).withFrameNanos(albumMenuKt$$ExternalSyntheticLambda13, experimentalLyricsKt$ExperimentalLyrics$9$1);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objWithFrameNanos == coroutineSingletons) {
                    return coroutineSingletons;
                }
                long jCurrentTimeMillis22 = System.currentTimeMillis();
                Long l2 = (Long) experimentalLyricsKt$ExperimentalLyrics$9$1.$sliderPositionProvider.invoke();
                Boolean boolValueOf2 = Boolean.valueOf(l2 == null ? z3 : false);
                CoroutineScope coroutineScope22 = coroutineScope;
                MutableState mutableState32 = experimentalLyricsKt$ExperimentalLyrics$9$1.$isSeeking$delegate;
                mutableState32.setValue(boolValueOf2);
                if (((Boolean) mutableState32.getValue()).booleanValue()) {
                }
                long j32 = jLongValue;
                long j42 = currentPosition;
                experimentalLyricsKt$ExperimentalLyrics$9$1.$currentPositionState$delegate.setLongValue(j32);
                experimentalLyricsKt$ExperimentalLyrics$9$1.$smoothPositionForSync$delegate.setLongValue(j32);
                if (((Boolean) mutableState32.getValue()).booleanValue()) {
                }
                Song song2 = (Song) experimentalLyricsKt$ExperimentalLyrics$9$1.$currentSong$delegate.getValue();
                long j52 = j32 + ((song2 != null || (songEntity = song2.song) == null) ? 0 : songEntity.lyricsOffset);
                LyricsUtils lyricsUtils2 = LyricsUtils.INSTANCE;
                LinkedHashSet linkedHashSetFindActiveLineIndices3 = LyricsUtils.findActiveLineIndices((List) mutableState2.getValue(), j52);
                LinkedHashSet linkedHashSetFindActiveLineIndices22 = LyricsUtils.findActiveLineIndices((List) mutableState2.getValue(), j52 + (!experimentalLyricsKt$ExperimentalLyrics$9$1.$hasWordTimings ? 0L : 250L));
                Set mutableSet3 = CollectionsKt.toMutableSet(linkedHashSetFindActiveLineIndices22);
                it = linkedHashSetFindActiveLineIndices22.iterator();
                while (it.hasNext()) {
                }
                Set mutableSet22 = CollectionsKt.toMutableSet(linkedHashSetFindActiveLineIndices3);
                it2 = linkedHashSetFindActiveLineIndices3.iterator();
                while (it2.hasNext()) {
                }
                ArrayList arrayList2 = new ArrayList();
                it3 = mutableSet3.iterator();
                while (it3.hasNext()) {
                }
                num = (Integer) CollectionsKt.maxOrNull(arrayList2);
                if (num == null) {
                }
                i = iIntValue;
                parcelableSnapshotMutableIntState = experimentalLyricsKt$ExperimentalLyrics$9$1.$scrollTargetIndex$delegate;
                boolean zContains22 = mutableSet3.contains(new Integer(parcelableSnapshotMutableIntState.getIntValue()));
                boolean zIsEmpty22 = mutableSet3.isEmpty();
                zBooleanValue = ((Boolean) mutableState32.getValue()).booleanValue();
                parcelableSnapshotMutableIntState2 = experimentalLyricsKt$ExperimentalLyrics$9$1.$lastMainMaxSeen$delegate;
                MutableState mutableState422 = experimentalLyricsKt$ExperimentalLyrics$9$1.$previousScrollActiveIndices$delegate;
                if (zBooleanValue) {
                }
                if (((Boolean) mutableState32.getValue()).booleanValue()) {
                }
                z = true;
                iIntValue2 = i;
                if (iIntValue2 != -1) {
                }
                if (i > parcelableSnapshotMutableIntState2.getIntValue()) {
                }
                mutableState422.setValue(mutableSet3);
                mutableState.setValue(mutableSet22);
                experimentalLyricsKt$ExperimentalLyrics$9$1 = this;
                coroutineScope = coroutineScope22;
                z3 = z;
                currentPosition = j42;
                j = jCurrentTimeMillis22;
                if (AwaitKt.isActive(coroutineScope)) {
                    return unit;
                }
            }
        }
    }
}
