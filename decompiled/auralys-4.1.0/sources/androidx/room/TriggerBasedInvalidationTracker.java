package androidx.room;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.datastore.core.SimpleActor$offer$2;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import coil3.compose.AsyncImagePainter;
import coil3.disk.UtilsKt$$ExternalSyntheticLambda0;
import coil3.network.NetworkFetcher;
import com.metrolist.music.App;
import com.metrolist.music.db.InternalDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.Dispatcher;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class TriggerBasedInvalidationTracker {
    public static final String[] TRIGGERS = {"INSERT", "UPDATE", "DELETE"};
    public final InternalDatabase_Impl database;
    public final ObservedTableStates observedTableStates;
    public final ObservedTableVersions observedTableVersions;
    public final NetworkFetcher.AnonymousClass2 onInvalidatedTablesIds;
    public final LinkedHashMap shadowTablesMap;
    public final String[] tablesNames;
    public final boolean useTempTable;
    public final LinkedHashMap viewTables;
    public final AtomicBoolean pendingRefresh = new AtomicBoolean(false);
    public Function0 onAllowRefresh = new UtilsKt$$ExternalSyntheticLambda0(14);
    public final LinkedHashMap tableIdLookup = new LinkedHashMap();

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$checkInvalidatedTables$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TriggerBasedInvalidationTracker.this.checkInvalidatedTables(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$1, reason: invalid class name and case insensitive filesystem */
    public final class C00461 extends ContinuationImpl {
        public Dispatcher L$0;
        public int label;
        public /* synthetic */ Object result;

        public C00461(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TriggerBasedInvalidationTracker.this.notifyInvalidation(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$startTrackingTable$1, reason: invalid class name and case insensitive filesystem */
    public final class C00471 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public int I$2;
        public PooledConnection L$0;
        public String L$1;
        public String[] L$2;
        public int label;
        public /* synthetic */ Object result;

        public C00471(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TriggerBasedInvalidationTracker.this.startTrackingTable(null, 0, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1, reason: invalid class name and case insensitive filesystem */
    public final class C00481 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public PooledConnection L$0;
        public String L$1;
        public String[] L$2;
        public int label;
        public /* synthetic */ Object result;

        public C00481(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TriggerBasedInvalidationTracker.this.stopTrackingTable(null, 0, this);
        }
    }

    public TriggerBasedInvalidationTracker(InternalDatabase_Impl internalDatabase_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String[] strArr, boolean z, NetworkFetcher.AnonymousClass2 anonymousClass2) {
        String lowerCase;
        this.database = internalDatabase_Impl;
        this.shadowTablesMap = linkedHashMap;
        this.viewTables = linkedHashMap2;
        this.useTempTable = z;
        this.onInvalidatedTablesIds = anonymousClass2;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            this.tableIdLookup.put(lowerCase2, Integer.valueOf(i));
            String str2 = (String) this.shadowTablesMap.get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.tablesNames = strArr2;
        for (Map.Entry entry : this.shadowTablesMap.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (this.tableIdLookup.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap3 = this.tableIdLookup;
                linkedHashMap3.put(lowerCase4, MapsKt__MapsKt.getValue(linkedHashMap3, lowerCase3));
            }
        }
        this.observedTableStates = new ObservedTableStates(this.tablesNames.length);
        this.observedTableVersions = new ObservedTableVersions(this.tablesNames.length);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkInvalidatedTables(PooledConnection pooledConnection, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object objUsePrepared = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objUsePrepared);
            RoomDatabase$$ExternalSyntheticLambda2 roomDatabase$$ExternalSyntheticLambda2 = new RoomDatabase$$ExternalSyntheticLambda2((byte) 19);
            anonymousClass1.L$0 = pooledConnection;
            anonymousClass1.label = 1;
            objUsePrepared = pooledConnection.usePrepared("SELECT * FROM room_table_modification_log WHERE invalidated = 1", roomDatabase$$ExternalSyntheticLambda2, anonymousClass1);
            if (objUsePrepared != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objUsePrepared);
            return set;
        }
        pooledConnection = (PooledConnection) anonymousClass1.L$0;
        ResultKt.throwOnFailure(objUsePrepared);
        Set set2 = (Set) objUsePrepared;
        if (!set2.isEmpty()) {
            anonymousClass1.L$0 = set2;
            anonymousClass1.label = 2;
            if (MathKt.execSQL(pooledConnection, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", anonymousClass1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return set2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object notifyInvalidation(ContinuationImpl continuationImpl) throws Throwable {
        C00461 c00461;
        Dispatcher dispatcher;
        Object value;
        int[] iArr;
        if (continuationImpl instanceof C00461) {
            c00461 = (C00461) continuationImpl;
            int i = c00461.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00461.label = i - Integer.MIN_VALUE;
            } else {
                c00461 = new C00461(continuationImpl);
            }
        }
        Object objUseConnection = c00461.result;
        int i2 = c00461.label;
        Continuation continuation = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objUseConnection);
            InternalDatabase_Impl internalDatabase_Impl = this.database;
            Dispatcher dispatcher2 = internalDatabase_Impl.closeBarrier;
            boolean zBlock$room_runtime = dispatcher2.block$room_runtime();
            EmptySet emptySet = EmptySet.INSTANCE;
            if (!zBlock$room_runtime) {
                return emptySet;
            }
            try {
                if (!this.pendingRefresh.compareAndSet(true, false)) {
                    dispatcher2.unblock$room_runtime();
                    return emptySet;
                }
                if (!((Boolean) this.onAllowRefresh.invoke()).booleanValue()) {
                    dispatcher2.unblock$room_runtime();
                    return emptySet;
                }
                SimpleActor$offer$2 simpleActor$offer$2 = new SimpleActor$offer$2(this, continuation, (byte) 9);
                c00461.L$0 = dispatcher2;
                c00461.label = 1;
                objUseConnection = internalDatabase_Impl.useConnection(false, simpleActor$offer$2, c00461);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objUseConnection == coroutineSingletons) {
                    return coroutineSingletons;
                }
                dispatcher = dispatcher2;
            } catch (Throwable th) {
                th = th;
                dispatcher = dispatcher2;
                dispatcher.unblock$room_runtime();
                throw th;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dispatcher = c00461.L$0;
            try {
                ResultKt.throwOnFailure(objUseConnection);
            } catch (Throwable th2) {
                th = th2;
                dispatcher.unblock$room_runtime();
                throw th;
            }
        }
        Set set = (Set) objUseConnection;
        if (!set.isEmpty()) {
            ObservedTableVersions observedTableVersions = this.observedTableVersions;
            set.getClass();
            if (!set.isEmpty()) {
                StateFlowImpl stateFlowImpl = observedTableVersions.versions;
                do {
                    value = stateFlowImpl.getValue();
                    int[] iArr2 = (int[]) value;
                    int length = iArr2.length;
                    iArr = new int[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr[i3] = set.contains(Integer.valueOf(i3)) ? iArr2[i3] + 1 : iArr2[i3];
                    }
                } while (!stateFlowImpl.compareAndSet(value, iArr));
            }
            this.onInvalidatedTablesIds.invoke(set);
        }
        dispatcher.unblock$room_runtime();
        return set;
    }

    public final void refreshInvalidationAsync$room_runtime(Function0 function0, Function0 function02) {
        function0.getClass();
        function02.getClass();
        if (this.pendingRefresh.compareAndSet(false, true)) {
            function0.invoke();
            ContextScope contextScope = this.database.coroutineScope;
            Continuation continuation = null;
            if (contextScope != null) {
                AwaitKt.launch$default(contextScope, new CoroutineName("Room Invalidation Tracker Refresh"), null, new App.C01391(this, function02, continuation, (byte) 5), 2);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
                throw null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0075, code lost:
    
        if (kotlin.math.MathKt.execSQL(r1, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d5, code lost:
    
        if (kotlin.math.MathKt.execSQL(r11, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d7, code lost:
    
        return r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.room.PooledConnection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00d5 -> B:28:0x00d8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startTrackingTable(Transactor transactor, int i, ContinuationImpl continuationImpl) {
        C00471 c00471;
        int i2;
        int i3;
        String[] strArr;
        PooledConnection pooledConnection;
        int i4;
        String str;
        Transactor transactor2 = transactor;
        int i5 = i;
        if (continuationImpl instanceof C00471) {
            c00471 = (C00471) continuationImpl;
            int i6 = c00471.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c00471.label = i6 - Integer.MIN_VALUE;
            } else {
                c00471 = new C00471(continuationImpl);
            }
        }
        Object obj = c00471.result;
        int i7 = c00471.label;
        boolean z = true;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = "INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i5 + ", 0)";
            c00471.L$0 = transactor2;
            c00471.I$0 = i5;
            c00471.label = 1;
        } else if (i7 == 1) {
            int i8 = c00471.I$0;
            ?? r2 = c00471.L$0;
            ResultKt.throwOnFailure(obj);
            i5 = i8;
            transactor2 = r2;
        } else {
            if (i7 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i4 = c00471.I$2;
            i3 = c00471.I$1;
            i2 = c00471.I$0;
            strArr = c00471.L$2;
            str = c00471.L$1;
            pooledConnection = c00471.L$0;
            ResultKt.throwOnFailure(obj);
            boolean z2 = true;
            i3++;
            z = z2;
            if (i3 < i4) {
                return Unit.INSTANCE;
            }
            String str3 = strArr[i3];
            z2 = z;
            StringBuilder sbM = IntIntPair$$ExternalSyntheticOutline0.m("CREATE ", this.useTempTable ? "TEMP" : "", " TRIGGER IF NOT EXISTS `", "room_table_modification_trigger_" + str + '_' + str3, "` AFTER ");
            IntIntPair$$ExternalSyntheticOutline0.m6m(sbM, str3, " ON `", str, "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
            String strM = Fragment$5$$ExternalSyntheticOutline0.m(sbM, i2, " AND invalidated = 0; END");
            c00471.L$0 = pooledConnection;
            c00471.L$1 = str;
            c00471.L$2 = strArr;
            c00471.I$0 = i2;
            c00471.I$1 = i3;
            c00471.I$2 = i4;
            c00471.label = 2;
        }
        String str4 = this.tablesNames[i5];
        i2 = i5;
        i3 = 0;
        strArr = TRIGGERS;
        pooledConnection = transactor2;
        i4 = 3;
        str = str4;
        if (i3 < i4) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v4, types: [androidx.room.PooledConnection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007e -> B:19:0x0081). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object stopTrackingTable(Transactor transactor, int i, ContinuationImpl continuationImpl) {
        C00481 c00481;
        String str;
        int i2;
        Transactor transactor2;
        int i3;
        String[] strArr;
        if (continuationImpl instanceof C00481) {
            c00481 = (C00481) continuationImpl;
            int i4 = c00481.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00481.label = i4 - Integer.MIN_VALUE;
            } else {
                c00481 = new C00481(continuationImpl);
            }
        }
        Object obj = c00481.result;
        int i5 = c00481.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            str = this.tablesNames[i];
            i2 = 3;
            transactor2 = transactor;
            i3 = 0;
            strArr = TRIGGERS;
            if (i3 < i2) {
            }
        } else {
            if (i5 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = c00481.I$1;
            i3 = c00481.I$0;
            String[] strArr2 = c00481.L$2;
            str = c00481.L$1;
            ?? r3 = c00481.L$0;
            ResultKt.throwOnFailure(obj);
            strArr = strArr2;
            transactor2 = r3;
            i3++;
            if (i3 < i2) {
                String strM = Format$$ExternalSyntheticOutline0.m('`', "DROP TRIGGER IF EXISTS `", "room_table_modification_trigger_" + str + '_' + strArr[i3]);
                c00481.L$0 = transactor2;
                c00481.L$1 = str;
                c00481.L$2 = strArr;
                c00481.I$0 = i3;
                c00481.I$1 = i2;
                c00481.label = 1;
                Object objExecSQL = MathKt.execSQL(transactor2, strM, c00481);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objExecSQL == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i3++;
                if (i3 < i2) {
                    return Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object syncTriggers$room_runtime(ContinuationImpl continuationImpl) {
        TriggerBasedInvalidationTracker$syncTriggers$1 triggerBasedInvalidationTracker$syncTriggers$1;
        Dispatcher dispatcher;
        if (continuationImpl instanceof TriggerBasedInvalidationTracker$syncTriggers$1) {
            triggerBasedInvalidationTracker$syncTriggers$1 = (TriggerBasedInvalidationTracker$syncTriggers$1) continuationImpl;
            int i = triggerBasedInvalidationTracker$syncTriggers$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                triggerBasedInvalidationTracker$syncTriggers$1.label = i - Integer.MIN_VALUE;
            } else {
                triggerBasedInvalidationTracker$syncTriggers$1 = new TriggerBasedInvalidationTracker$syncTriggers$1(this, continuationImpl);
            }
        }
        Object obj = triggerBasedInvalidationTracker$syncTriggers$1.result;
        int i2 = triggerBasedInvalidationTracker$syncTriggers$1.label;
        Continuation continuation = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            InternalDatabase_Impl internalDatabase_Impl = this.database;
            Dispatcher dispatcher2 = internalDatabase_Impl.closeBarrier;
            if (dispatcher2.block$room_runtime()) {
                try {
                    AsyncImagePainter.AnonymousClass1 anonymousClass1 = new AsyncImagePainter.AnonymousClass1(this, continuation, (byte) 9);
                    triggerBasedInvalidationTracker$syncTriggers$1.L$0 = dispatcher2;
                    triggerBasedInvalidationTracker$syncTriggers$1.label = 1;
                    Object objUseConnection = internalDatabase_Impl.useConnection(false, anonymousClass1, triggerBasedInvalidationTracker$syncTriggers$1);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objUseConnection == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    dispatcher = dispatcher2;
                    dispatcher.unblock$room_runtime();
                } catch (Throwable th) {
                    th = th;
                    dispatcher = dispatcher2;
                    dispatcher.unblock$room_runtime();
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dispatcher = triggerBasedInvalidationTracker$syncTriggers$1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                dispatcher.unblock$room_runtime();
            } catch (Throwable th2) {
                th = th2;
                dispatcher.unblock$room_runtime();
                throw th;
            }
        }
        return Unit.INSTANCE;
    }
}
