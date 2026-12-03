package com.metrolist.music.viewmodels;

import android.content.Context;
import androidx.compose.runtime.Recomposer$join$2;
import androidx.datastore.preferences.core.MutablePreferences;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.constants.StatPeriod;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.utils.UtilsKt;
import com.yalantis.ucrop.R;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class StatsViewModel$syncMostPlaylistsIfNeeded$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $force;
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public int I$4;
    public int I$5;
    public long J$0;
    public Mutex L$0;
    public StatsViewModel L$1;
    public LocalDateTime L$2;
    public MutablePreferences L$3;
    public boolean Z$0;
    public byte label;
    public final /* synthetic */ StatsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatsViewModel$syncMostPlaylistsIfNeeded$1(StatsViewModel statsViewModel, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = statsViewModel;
        this.$force = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StatsViewModel$syncMostPlaylistsIfNeeded$1(this.this$0, this.$force, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StatsViewModel$syncMostPlaylistsIfNeeded$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x023b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0284 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x028d A[Catch: all -> 0x008f, TryCatch #7 {all -> 0x008f, blocks: (B:128:0x030f, B:132:0x032e, B:23:0x007f, B:88:0x01fa, B:90:0x020a, B:93:0x0213, B:101:0x023d, B:103:0x024d, B:106:0x0258, B:117:0x028d, B:121:0x02a9), top: B:165:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x030f A[Catch: all -> 0x008f, TryCatch #7 {all -> 0x008f, blocks: (B:128:0x030f, B:132:0x032e, B:23:0x007f, B:88:0x01fa, B:90:0x020a, B:93:0x0213, B:101:0x023d, B:103:0x024d, B:106:0x0258, B:117:0x028d, B:121:0x02a9), top: B:165:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x038d A[Catch: all -> 0x00c4, TRY_ENTER, TryCatch #2 {all -> 0x00c4, blocks: (B:139:0x038d, B:146:0x039d, B:33:0x00bf), top: B:157:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0128 A[Catch: all -> 0x0139, PHI: r0 r2 r3 r4 r5 r12
      0x0128: PHI (r0v9 boolean) = (r0v6 boolean), (r0v16 boolean) binds: [B:48:0x0125, B:39:0x00d3] A[DONT_GENERATE, DONT_INLINE]
      0x0128: PHI (r2v4 kotlinx.coroutines.sync.Mutex) = (r2v1 kotlinx.coroutines.sync.Mutex), (r2v6 kotlinx.coroutines.sync.Mutex) binds: [B:48:0x0125, B:39:0x00d3] A[DONT_GENERATE, DONT_INLINE]
      0x0128: PHI (r3v8 java.lang.Object) = (r3v6 java.lang.Object), (r3v13 java.lang.Object) binds: [B:48:0x0125, B:39:0x00d3] A[DONT_GENERATE, DONT_INLINE]
      0x0128: PHI (r4v2 java.time.LocalDateTime) = (r4v1 java.time.LocalDateTime), (r4v5 java.time.LocalDateTime) binds: [B:48:0x0125, B:39:0x00d3] A[DONT_GENERATE, DONT_INLINE]
      0x0128: PHI (r5v3 com.metrolist.music.viewmodels.StatsViewModel) = (r5v1 com.metrolist.music.viewmodels.StatsViewModel), (r5v5 com.metrolist.music.viewmodels.StatsViewModel) binds: [B:48:0x0125, B:39:0x00d3] A[DONT_GENERATE, DONT_INLINE]
      0x0128: PHI (r12v1 long) = (r12v0 long), (r12v2 long) binds: [B:48:0x0125, B:39:0x00d3] A[DONT_GENERATE, DONT_INLINE], TryCatch #6 {all -> 0x0139, blocks: (B:77:0x01af, B:50:0x0128, B:52:0x0134, B:56:0x013e, B:58:0x0148, B:61:0x0150, B:70:0x017b, B:47:0x0103), top: B:164:0x0103 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0134 A[Catch: all -> 0x0139, TryCatch #6 {all -> 0x0139, blocks: (B:77:0x01af, B:50:0x0128, B:52:0x0134, B:56:0x013e, B:58:0x0148, B:61:0x0150, B:70:0x017b, B:47:0x0103), top: B:164:0x0103 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0148 A[Catch: all -> 0x0139, TryCatch #6 {all -> 0x0139, blocks: (B:77:0x01af, B:50:0x0128, B:52:0x0134, B:56:0x013e, B:58:0x0148, B:61:0x0150, B:70:0x017b, B:47:0x0103), top: B:164:0x0103 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0150 A[Catch: all -> 0x0139, TryCatch #6 {all -> 0x0139, blocks: (B:77:0x01af, B:50:0x0128, B:52:0x0134, B:56:0x013e, B:58:0x0148, B:61:0x0150, B:70:0x017b, B:47:0x0103), top: B:164:0x0103 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017b A[Catch: all -> 0x0139, TryCatch #6 {all -> 0x0139, blocks: (B:77:0x01af, B:50:0x0128, B:52:0x0134, B:56:0x013e, B:58:0x0148, B:61:0x0150, B:70:0x017b, B:47:0x0103), top: B:164:0x0103 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0237  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v19, types: [int] */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v7, types: [int] */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2;
        Mutex mutex;
        Mutex mutex2;
        StatsViewModel statsViewModel;
        boolean z;
        LocalDateTime localDateTimeNow;
        long jCurrentTimeMillis;
        Object objFirst;
        boolean zBooleanValue;
        Object objFirst2;
        boolean z2;
        int i;
        MutablePreferences mutablePreferences;
        LocalDateTime localDateTime;
        Mutex mutex3;
        ?? r10;
        Object objFirst3;
        boolean z3;
        int i2;
        MutablePreferences mutablePreferences2;
        int i3;
        StatsViewModel statsViewModel2;
        LocalDateTime localDateTime2;
        Mutex mutex4;
        int i4;
        long j;
        boolean z4;
        int i5;
        boolean z5;
        CoroutineSingletons coroutineSingletons;
        boolean z6;
        int i6;
        StatsViewModel statsViewModel3;
        CoroutineSingletons coroutineSingletons2;
        long j2;
        int i7;
        int i8;
        int i9;
        boolean z7;
        StatsViewModel statsViewModel4;
        LocalDateTime localDateTime3;
        int i10;
        int i11;
        Mutex mutex5;
        long j3;
        Unit unit;
        boolean z8;
        ?? r102;
        ?? r9;
        CoroutineSingletons coroutineSingletons3;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z9;
        long j4;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Mutex mutex6;
        int i21;
        boolean z10;
        long j5;
        StatsViewModel statsViewModel5;
        int i22;
        Mutex mutex7;
        byte b = this.label;
        Unit unit2 = Unit.INSTANCE;
        ?? r1 = 2;
        char c = 2;
        CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            switch (b) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    StatsViewModel statsViewModel6 = this.this$0;
                    mutex2 = statsViewModel6.periodicMostPlaylistSyncMutex;
                    this.L$0 = mutex2;
                    this.L$1 = statsViewModel6;
                    boolean z11 = this.$force;
                    this.Z$0 = z11;
                    this.label = (byte) 1;
                    if (mutex2.lock(this) != coroutineSingletons4) {
                        statsViewModel = statsViewModel6;
                        z = z11;
                        try {
                            localDateTimeNow = LocalDateTime.now();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            Flow data = UtilsKt.getDataStore(statsViewModel.context).getData();
                            this.L$0 = mutex2;
                            this.L$1 = statsViewModel;
                            this.L$2 = localDateTimeNow;
                            this.Z$0 = z;
                            this.J$0 = jCurrentTimeMillis;
                            this.label = (byte) 2;
                            objFirst = StateFlowKt.first(data, this);
                            if (objFirst == coroutineSingletons4) {
                                MutablePreferences mutablePreferences3 = (MutablePreferences) objFirst;
                                Boolean bool = (Boolean) mutablePreferences3.get(PreferenceKeysKt.HideVideoSongsKey);
                                ?? BooleanValue = bool == null ? bool.booleanValue() : 0;
                                Boolean bool2 = (Boolean) mutablePreferences3.get(PreferenceKeysKt.ShowMostStatsPlaylistsKey);
                                zBooleanValue = bool2 == null ? bool2.booleanValue() : true;
                                if (zBooleanValue) {
                                    this.L$0 = mutex2;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.J$0 = jCurrentTimeMillis;
                                    this.I$0 = zBooleanValue ? 1 : 0;
                                    this.I$1 = BooleanValue;
                                    this.label = (byte) 3;
                                    Object objWithTransaction = statsViewModel.database.withTransaction(new Recomposer$join$2(c, null, (byte) 11), this);
                                    if (objWithTransaction != coroutineSingletons4) {
                                        objWithTransaction = unit2;
                                    }
                                    if (objWithTransaction != coroutineSingletons4) {
                                        mutex3 = mutex2;
                                        unit = unit2;
                                        mutex3.unlock(null);
                                        return unit;
                                    }
                                } else {
                                    MusicDatabase musicDatabase = statsViewModel.database;
                                    musicDatabase.getClass();
                                    Flow flowPlaylist = musicDatabase.$$delegate_0.playlist("LP_WEEKLY_MOST");
                                    this.L$0 = mutex2;
                                    this.L$1 = statsViewModel;
                                    this.L$2 = localDateTimeNow;
                                    this.L$3 = mutablePreferences3;
                                    this.Z$0 = z;
                                    this.J$0 = jCurrentTimeMillis;
                                    this.I$0 = zBooleanValue ? 1 : 0;
                                    this.I$1 = BooleanValue;
                                    this.label = (byte) 4;
                                    objFirst2 = StateFlowKt.first(flowPlaylist, this);
                                    if (objFirst2 != coroutineSingletons4) {
                                        LocalDateTime localDateTime4 = localDateTimeNow;
                                        z2 = z;
                                        i = BooleanValue;
                                        mutablePreferences = mutablePreferences3;
                                        localDateTime = localDateTime4;
                                        r10 = zBooleanValue;
                                        int i23 = objFirst2 == null ? 1 : 0;
                                        MusicDatabase musicDatabase2 = statsViewModel.database;
                                        musicDatabase2.getClass();
                                        Flow flowPlaylist2 = musicDatabase2.$$delegate_0.playlist("LP_MONTHLY_MOST");
                                        this.L$0 = mutex2;
                                        this.L$1 = statsViewModel;
                                        this.L$2 = localDateTime;
                                        this.L$3 = mutablePreferences;
                                        this.Z$0 = z2;
                                        this.J$0 = jCurrentTimeMillis;
                                        this.I$0 = r10;
                                        this.I$1 = i;
                                        this.I$2 = i23;
                                        this.label = (byte) 5;
                                        objFirst3 = StateFlowKt.first(flowPlaylist2, this);
                                        if (objFirst3 != coroutineSingletons4) {
                                            z3 = z2;
                                            int i24 = r10;
                                            i2 = i;
                                            mutablePreferences2 = mutablePreferences;
                                            i3 = i23;
                                            statsViewModel2 = statsViewModel;
                                            localDateTime2 = localDateTime;
                                            long j6 = jCurrentTimeMillis;
                                            mutex4 = mutex2;
                                            i4 = i24;
                                            j = j6;
                                            if (objFirst3 == null) {
                                                i5 = 1;
                                                z4 = true;
                                            } else {
                                                z4 = true;
                                                i5 = 0;
                                            }
                                            int i25 = i2;
                                            if (!z3 || i3 == 0) {
                                                z5 = z4;
                                                if (!z3 || i5 == 0) {
                                                    coroutineSingletons = coroutineSingletons4;
                                                } else {
                                                    Long l = (Long) mutablePreferences2.get(PreferenceKeysKt.LastMonthlyMostPlaylistSyncKey);
                                                    localDateTime2.getClass();
                                                    statsViewModel2.getClass();
                                                    if (l == null || l.longValue() <= 0) {
                                                        coroutineSingletons = coroutineSingletons4;
                                                        z8 = z4;
                                                    } else {
                                                        coroutineSingletons = coroutineSingletons4;
                                                        z8 = !LocalDateTime.ofInstant(Instant.ofEpochMilli(l.longValue()), ZoneId.systemDefault()).plusMonths(1L).isAfter(localDateTime2);
                                                    }
                                                    if (!z8) {
                                                        z6 = false;
                                                        if (z5 && !z6) {
                                                            unit = unit2;
                                                            mutex3 = mutex4;
                                                        } else if (z5) {
                                                            String string = statsViewModel2.context.getString(R.string.weekly_most_playlist_name);
                                                            string.getClass();
                                                            LocalDateTime localDateTime5 = StatPeriod.WEEK_1.toLocalDateTime();
                                                            boolean z12 = i25 != 0 ? z4 : false;
                                                            localDateTime2.getClass();
                                                            this.L$0 = mutex4;
                                                            this.L$1 = statsViewModel2;
                                                            this.L$2 = localDateTime2;
                                                            StatsViewModel statsViewModel7 = statsViewModel2;
                                                            this.L$3 = null;
                                                            this.Z$0 = z3;
                                                            this.J$0 = j;
                                                            this.I$0 = i4;
                                                            this.I$1 = i25;
                                                            this.I$2 = i3;
                                                            this.I$3 = i5;
                                                            this.I$4 = z5 ? 1 : 0;
                                                            this.I$5 = z6 ? 1 : 0;
                                                            this.label = (byte) 6;
                                                            long j7 = j;
                                                            coroutineSingletons2 = coroutineSingletons;
                                                            if (statsViewModel7.syncMostPlaylist("LP_WEEKLY_MOST", string, localDateTime5, z12, localDateTime2, this) == coroutineSingletons2) {
                                                                return coroutineSingletons2;
                                                            }
                                                            i7 = i3;
                                                            i8 = z5 ? 1 : 0;
                                                            i9 = i25;
                                                            z7 = z3;
                                                            statsViewModel4 = statsViewModel7;
                                                            localDateTime3 = localDateTime2;
                                                            i10 = z6 ? 1 : 0;
                                                            i11 = i4;
                                                            mutex5 = mutex4;
                                                            j3 = j7;
                                                            i6 = i9;
                                                            Mutex mutex8 = mutex5;
                                                            r102 = i10;
                                                            statsViewModel3 = statsViewModel4;
                                                            z3 = z7;
                                                            i3 = i7;
                                                            j2 = j3;
                                                            i4 = i11;
                                                            localDateTime2 = localDateTime3;
                                                            mutex4 = mutex8;
                                                            r9 = i8;
                                                            if (r102 != 0) {
                                                                CoroutineSingletons coroutineSingletons5 = coroutineSingletons2;
                                                                String string2 = statsViewModel3.context.getString(R.string.monthly_most_playlist_name);
                                                                string2.getClass();
                                                                LocalDateTime localDateTime6 = StatPeriod.MONTH_1.toLocalDateTime();
                                                                boolean z13 = i6 != 0 ? z4 : false;
                                                                localDateTime2.getClass();
                                                                this.L$0 = mutex4;
                                                                this.L$1 = statsViewModel3;
                                                                this.L$2 = null;
                                                                this.L$3 = null;
                                                                this.Z$0 = z3;
                                                                this.J$0 = j2;
                                                                this.I$0 = i4;
                                                                this.I$1 = i6;
                                                                this.I$2 = i3;
                                                                this.I$3 = i5;
                                                                this.I$4 = r9;
                                                                this.I$5 = r102;
                                                                this.label = (byte) 7;
                                                                unit = unit2;
                                                                coroutineSingletons3 = coroutineSingletons5;
                                                                long j8 = j2;
                                                                if (statsViewModel3.syncMostPlaylist("LP_MONTHLY_MOST", string2, localDateTime6, z13, localDateTime2, this) == coroutineSingletons3) {
                                                                    return coroutineSingletons3;
                                                                }
                                                                i12 = i3;
                                                                i18 = r9;
                                                                i19 = i6;
                                                                i20 = i4;
                                                                mutex6 = mutex4;
                                                                i21 = i5;
                                                                z10 = z3;
                                                                j5 = j8;
                                                                statsViewModel5 = statsViewModel3;
                                                                i22 = r102;
                                                                int i26 = i19;
                                                                i14 = i22;
                                                                statsViewModel3 = statsViewModel5;
                                                                i16 = i21;
                                                                i13 = i18;
                                                                mutex3 = mutex6;
                                                                z9 = z10;
                                                                i17 = i20;
                                                                i15 = i26;
                                                                j4 = j5;
                                                                if (!z9) {
                                                                    Context context = statsViewModel3.context;
                                                                    StatsViewModel$syncMostPlaylistsIfNeeded$1$1$1 statsViewModel$syncMostPlaylistsIfNeeded$1$1$1 = new StatsViewModel$syncMostPlaylistsIfNeeded$1$1$1(i13 != 0 ? z4 : false, j4, i14 != 0 ? z4 : false, null);
                                                                    this.L$0 = mutex3;
                                                                    this.L$1 = null;
                                                                    this.L$2 = null;
                                                                    this.L$3 = null;
                                                                    this.J$0 = j4;
                                                                    this.I$0 = i17;
                                                                    this.I$1 = i15;
                                                                    this.I$2 = i12;
                                                                    this.I$3 = i16;
                                                                    this.I$4 = i13;
                                                                    this.I$5 = i14;
                                                                    this.label = (byte) 8;
                                                                    if (UtilsKt.safeDataStoreEdit(context, statsViewModel$syncMostPlaylistsIfNeeded$1$1$1, this) == coroutineSingletons3) {
                                                                        return coroutineSingletons3;
                                                                    }
                                                                }
                                                            } else {
                                                                long j9 = j2;
                                                                unit = unit2;
                                                                coroutineSingletons3 = coroutineSingletons2;
                                                                i12 = i3;
                                                                i13 = r9;
                                                                i14 = r102;
                                                                i15 = i6;
                                                                mutex3 = mutex4;
                                                                z9 = z3;
                                                                j4 = j9;
                                                                i16 = i5;
                                                                i17 = i4;
                                                                if (!z9) {
                                                                }
                                                            }
                                                        } else {
                                                            i6 = i25;
                                                            statsViewModel3 = statsViewModel2;
                                                            long j10 = j;
                                                            coroutineSingletons2 = coroutineSingletons;
                                                            j2 = j10;
                                                            r9 = z5;
                                                            r102 = z6;
                                                            if (r102 != 0) {
                                                            }
                                                        }
                                                    }
                                                }
                                                z6 = z4;
                                                if (z5) {
                                                }
                                                if (z5) {
                                                }
                                            } else {
                                                Long l2 = (Long) mutablePreferences2.get(PreferenceKeysKt.LastWeeklyMostPlaylistSyncKey);
                                                localDateTime2.getClass();
                                                statsViewModel2.getClass();
                                                if ((l2 == null || l2.longValue() <= 0) ? z4 : !LocalDateTime.ofInstant(Instant.ofEpochMilli(l2.longValue()), ZoneId.systemDefault()).plusWeeks(1L).isAfter(localDateTime2)) {
                                                    z5 = z4;
                                                    if (z3) {
                                                        coroutineSingletons = coroutineSingletons4;
                                                        z6 = z4;
                                                        if (z5) {
                                                        }
                                                        if (z5) {
                                                        }
                                                    }
                                                } else {
                                                    z5 = false;
                                                    if (z3) {
                                                    }
                                                }
                                            }
                                            mutex3.unlock(null);
                                            return unit;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            r1 = mutex2;
                            obj2 = null;
                            mutex = r1;
                            mutex.unlock(obj2);
                            throw th;
                        }
                    }
                    return coroutineSingletons4;
                case 1:
                    z = this.Z$0;
                    StatsViewModel statsViewModel8 = this.L$1;
                    Mutex mutex9 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    statsViewModel = statsViewModel8;
                    mutex2 = mutex9;
                    localDateTimeNow = LocalDateTime.now();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    Flow data2 = UtilsKt.getDataStore(statsViewModel.context).getData();
                    this.L$0 = mutex2;
                    this.L$1 = statsViewModel;
                    this.L$2 = localDateTimeNow;
                    this.Z$0 = z;
                    this.J$0 = jCurrentTimeMillis;
                    this.label = (byte) 2;
                    objFirst = StateFlowKt.first(data2, this);
                    if (objFirst == coroutineSingletons4) {
                    }
                    return coroutineSingletons4;
                case 2:
                    long j11 = this.J$0;
                    z = this.Z$0;
                    localDateTimeNow = this.L$2;
                    statsViewModel = this.L$1;
                    Mutex mutex10 = this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        jCurrentTimeMillis = j11;
                        mutex2 = mutex10;
                        objFirst = obj;
                        MutablePreferences mutablePreferences32 = (MutablePreferences) objFirst;
                        Boolean bool3 = (Boolean) mutablePreferences32.get(PreferenceKeysKt.HideVideoSongsKey);
                        if (bool3 == null) {
                        }
                        Boolean bool22 = (Boolean) mutablePreferences32.get(PreferenceKeysKt.ShowMostStatsPlaylistsKey);
                        if (bool22 == null) {
                        }
                        if (zBooleanValue) {
                        }
                        return coroutineSingletons4;
                    } catch (Throwable th2) {
                        th = th2;
                        r1 = mutex10;
                        obj2 = null;
                        mutex = r1;
                        mutex.unlock(obj2);
                        throw th;
                    }
                case 3:
                    Mutex mutex11 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    mutex3 = mutex11;
                    unit = unit2;
                    mutex3.unlock(null);
                    return unit;
                case 4:
                    i = this.I$1;
                    int i27 = this.I$0;
                    long j12 = this.J$0;
                    z2 = this.Z$0;
                    MutablePreferences mutablePreferences4 = this.L$3;
                    LocalDateTime localDateTime7 = this.L$2;
                    StatsViewModel statsViewModel9 = this.L$1;
                    Mutex mutex12 = this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        mutex2 = mutex12;
                        jCurrentTimeMillis = j12;
                        localDateTime = localDateTime7;
                        mutablePreferences = mutablePreferences4;
                        statsViewModel = statsViewModel9;
                        r10 = i27;
                        objFirst2 = obj;
                        if (objFirst2 == null) {
                        }
                        MusicDatabase musicDatabase22 = statsViewModel.database;
                        musicDatabase22.getClass();
                        Flow flowPlaylist22 = musicDatabase22.$$delegate_0.playlist("LP_MONTHLY_MOST");
                        this.L$0 = mutex2;
                        this.L$1 = statsViewModel;
                        this.L$2 = localDateTime;
                        this.L$3 = mutablePreferences;
                        this.Z$0 = z2;
                        this.J$0 = jCurrentTimeMillis;
                        this.I$0 = r10;
                        this.I$1 = i;
                        this.I$2 = i23;
                        this.label = (byte) 5;
                        objFirst3 = StateFlowKt.first(flowPlaylist22, this);
                        if (objFirst3 != coroutineSingletons4) {
                        }
                        return coroutineSingletons4;
                    } catch (Throwable th3) {
                        th = th3;
                        r1 = mutex12;
                        obj2 = null;
                        mutex = r1;
                        mutex.unlock(obj2);
                        throw th;
                    }
                case 5:
                    int i28 = this.I$2;
                    int i29 = this.I$1;
                    int i30 = this.I$0;
                    long j13 = this.J$0;
                    boolean z14 = this.Z$0;
                    MutablePreferences mutablePreferences5 = this.L$3;
                    LocalDateTime localDateTime8 = this.L$2;
                    StatsViewModel statsViewModel10 = this.L$1;
                    mutex4 = this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        i3 = i28;
                        mutablePreferences2 = mutablePreferences5;
                        objFirst3 = obj;
                        z3 = z14;
                        localDateTime2 = localDateTime8;
                        i2 = i29;
                        statsViewModel2 = statsViewModel10;
                        i4 = i30;
                        j = j13;
                        if (objFirst3 == null) {
                        }
                        int i252 = i2;
                        if (z3) {
                            z5 = z4;
                            if (z3) {
                            }
                        }
                        mutex3.unlock(null);
                        return unit;
                    } catch (Throwable th4) {
                        th = th4;
                        r1 = mutex4;
                        obj2 = null;
                        mutex = r1;
                        mutex.unlock(obj2);
                        throw th;
                    }
                case 6:
                    i10 = this.I$5;
                    i8 = this.I$4;
                    int i31 = this.I$3;
                    i7 = this.I$2;
                    i9 = this.I$1;
                    i11 = this.I$0;
                    j3 = this.J$0;
                    z7 = this.Z$0;
                    LocalDateTime localDateTime9 = this.L$2;
                    statsViewModel4 = this.L$1;
                    mutex5 = this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        z4 = true;
                        localDateTime3 = localDateTime9;
                        i5 = i31;
                        coroutineSingletons2 = coroutineSingletons4;
                        i6 = i9;
                        Mutex mutex82 = mutex5;
                        r102 = i10;
                        statsViewModel3 = statsViewModel4;
                        z3 = z7;
                        i3 = i7;
                        j2 = j3;
                        i4 = i11;
                        localDateTime2 = localDateTime3;
                        mutex4 = mutex82;
                        r9 = i8;
                        if (r102 != 0) {
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        r1 = mutex5;
                        obj2 = null;
                        mutex = r1;
                        mutex.unlock(obj2);
                        throw th;
                    }
                    break;
                case 7:
                    i22 = this.I$5;
                    i18 = this.I$4;
                    i21 = this.I$3;
                    i12 = this.I$2;
                    i19 = this.I$1;
                    i20 = this.I$0;
                    j5 = this.J$0;
                    z10 = this.Z$0;
                    statsViewModel5 = this.L$1;
                    mutex6 = this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        unit = unit2;
                        z4 = true;
                        coroutineSingletons3 = coroutineSingletons4;
                        int i262 = i19;
                        i14 = i22;
                        statsViewModel3 = statsViewModel5;
                        i16 = i21;
                        i13 = i18;
                        mutex3 = mutex6;
                        z9 = z10;
                        i17 = i20;
                        i15 = i262;
                        j4 = j5;
                        if (!z9) {
                        }
                        mutex3.unlock(null);
                        return unit;
                    } catch (Throwable th6) {
                        th = th6;
                        mutex7 = mutex6;
                        obj2 = null;
                        mutex = mutex7;
                        mutex.unlock(obj2);
                        throw th;
                    }
                case 8:
                    mutex7 = this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        mutex3 = mutex7;
                        unit = unit2;
                        mutex3.unlock(null);
                        return unit;
                    } catch (Throwable th7) {
                        th = th7;
                        obj2 = null;
                        mutex = mutex7;
                        mutex.unlock(obj2);
                        throw th;
                    }
                default:
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }
}
