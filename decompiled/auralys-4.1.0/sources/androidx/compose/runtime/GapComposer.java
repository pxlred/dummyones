package androidx.compose.runtime;

import android.os.Trace;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.collection.MutableIntIntMap;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.MutableSetWrapper;
import androidx.collection.ScatterSetKt;
import androidx.compose.foundation.ScrollNode$$ExternalSyntheticLambda2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.collection.MultiValueMap;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.composer.GroupInfo;
import androidx.compose.runtime.composer.gapbuffer.GapAnchor;
import androidx.compose.runtime.composer.gapbuffer.KeyInfo;
import androidx.compose.runtime.composer.gapbuffer.SlotReader;
import androidx.compose.runtime.composer.gapbuffer.SlotTable;
import androidx.compose.runtime.composer.gapbuffer.SlotTableKt;
import androidx.compose.runtime.composer.gapbuffer.SlotWriter;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList;
import androidx.compose.runtime.composer.gapbuffer.changelist.ComposerChangeListWriter;
import androidx.compose.runtime.composer.gapbuffer.changelist.FixupList;
import androidx.compose.runtime.composer.gapbuffer.changelist.Operation;
import androidx.compose.runtime.composer.gapbuffer.changelist.Operations;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.tooling.ComposeStackTrace;
import androidx.compose.runtime.tooling.CompositionData;
import androidx.compose.runtime.tooling.CompositionErrorContextImpl;
import androidx.compose.runtime.tooling.CompositionErrorContextKt;
import androidx.compose.runtime.tooling.InspectionTablesKt;
import androidx.compose.runtime.tooling.ReaderTraceBuilder;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.node.UiApplier;
import androidx.room.RoomDatabase$$ExternalSyntheticLambda0;
import coil3.size.SizeKt;
import coil3.util.FileSystemsKt;
import coil3.util.UtilsKt;
import com.google.common.math.IntMath;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.websocket.ControlFramesKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class GapComposer implements Composer {
    public GapCompositionDataImpl _compositionData;
    public final MutableSetWrapper abandonSet;
    public final UiApplier applier;
    public final CoroutineContext applyCoroutineContext;
    public final ComposerChangeListWriter changeListWriter;
    public final ChangeList changes;
    public int childrenComposing;
    public long compositeKeyHashCode;
    public final CompositionImpl composition;
    public int compositionToken;
    public ChangeList deferredChanges;
    public final GapComposer$derivedStateObserver$1 derivedStateObserver;
    public final CompositionErrorContextImpl errorContext;
    public boolean forceRecomposeScopes;
    public int groupNodeCount;
    public GapAnchor insertAnchor;
    public FixupList insertFixups;
    public SlotTable insertTable;
    public boolean inserting;
    public final ArrayList invalidateStack;
    public boolean isComposing;
    public final ChangeList lateChanges;
    public int[] nodeCountOverrides;
    public MutableIntIntMap nodeCountVirtualOverrides;
    public boolean nodeExpected;
    public int nodeIndex;
    public final DrawResult observerHolder;
    public boolean parentComposing;
    public final CompositionContext parentContext;
    public GapPending pending;
    public PersistentCompositionLocalHashMap providerCache;
    public MutableIntObjectMap providerUpdates;
    public boolean providersInvalid;
    public int rGroupIndex;
    public SlotReader reader;
    public boolean reusing;
    public ShouldPauseCallback shouldPauseCallback;
    public final SlotTable slotTable;
    public boolean sourceMarkersEnabled;
    public SlotWriter writer;
    public boolean writerHasAProvider;
    public final ArrayList pendingStack = new ArrayList();
    public final IntStack parentStateStack = new IntStack();
    public final ArrayList invalidations = new ArrayList();
    public final IntStack entersStack = new IntStack();
    public PersistentCompositionLocalHashMap rootProvider = PersistentCompositionLocalHashMap.Empty;
    public final IntStack providersInvalidStack = new IntStack();
    public int reusingGroup = -1;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class CompositionContextImpl extends CompositionContext {
        public final boolean collectingParameterInformation;
        public final boolean collectingSourceInformation;
        public final MutableScatterSet composers;
        public final long compositeKeyHashCode;
        public final ParcelableSnapshotMutableState compositionLocalScope$delegate;
        public HashSet inspectionTables;

        public CompositionContextImpl(long j, boolean z, boolean z2, DrawResult drawResult) {
            this.compositeKeyHashCode = j;
            this.collectingParameterInformation = z;
            this.collectingSourceInformation = z2;
            MutableScatterSet mutableScatterSet = ScatterSetKt.EmptyScatterSet;
            this.composers = new MutableScatterSet();
            this.compositionLocalScope$delegate = new ParcelableSnapshotMutableState(PersistentCompositionLocalHashMap.Empty, NeverEqualPolicy.INSTANCE$1);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void composeInitial$runtime(CompositionImpl compositionImpl, Function2 function2) {
            GapComposer.this.parentContext.composeInitial$runtime(compositionImpl, function2);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final MutableScatterSet composeInitialPaused$runtime(CompositionImpl compositionImpl, ShouldPauseCallback shouldPauseCallback, Function2 function2) {
            return GapComposer.this.parentContext.composeInitialPaused$runtime(compositionImpl, shouldPauseCallback, function2);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void dispose() {
            MutableScatterSet mutableScatterSet = this.composers;
            if (mutableScatterSet.isNotEmpty()) {
                HashSet hashSet = this.inspectionTables;
                if (hashSet != null) {
                    Object[] objArr = mutableScatterSet.elements;
                    long[] jArr = mutableScatterSet.metadata;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        while (true) {
                            long j = jArr[i];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i2 = 8 - ((~(i - length)) >>> 31);
                                for (int i3 = 0; i3 < i2; i3++) {
                                    if ((255 & j) < 128) {
                                        GapComposer gapComposer = (GapComposer) objArr[(i << 3) + i3];
                                        Iterator it = hashSet.iterator();
                                        while (it.hasNext()) {
                                            ((Set) it.next()).remove(gapComposer.getCompositionData());
                                        }
                                    }
                                    j >>= 8;
                                }
                                if (i2 != 8) {
                                    break;
                                } else if (i == length) {
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                }
                mutableScatterSet.clear();
            }
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void doneComposing$runtime() {
            GapComposer gapComposer = GapComposer.this;
            gapComposer.childrenComposing--;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final boolean getCollectingCallByInformation$runtime() {
            return GapComposer.this.parentContext.getCollectingCallByInformation$runtime();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final boolean getCollectingParameterInformation$runtime() {
            return this.collectingParameterInformation;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final boolean getCollectingSourceInformation$runtime() {
            return this.collectingSourceInformation;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final long getCompositeKeyHashCode$runtime() {
            return this.compositeKeyHashCode;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final Composition getComposition$runtime() {
            return GapComposer.this.composition;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final PersistentCompositionLocalHashMap getCompositionLocalScope$runtime() {
            return (PersistentCompositionLocalHashMap) this.compositionLocalScope$delegate.getValue();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final CoroutineContext getEffectCoroutineContext() {
            return GapComposer.this.parentContext.getEffectCoroutineContext();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final boolean getStackTraceEnabled$runtime() {
            return GapComposer.this.parentContext.getStackTraceEnabled$runtime();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void invalidate$runtime(CompositionImpl compositionImpl) {
            GapComposer gapComposer = GapComposer.this;
            CompositionContext compositionContext = gapComposer.parentContext;
            compositionContext.invalidate$runtime(gapComposer.composition);
            compositionContext.invalidate$runtime(compositionImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final MovableContentState movableContentStateResolve$runtime(MovableContentStateReference movableContentStateReference) {
            return GapComposer.this.parentContext.movableContentStateResolve$runtime(movableContentStateReference);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final MutableScatterSet recomposePaused$runtime(CompositionImpl compositionImpl, ShouldPauseCallback shouldPauseCallback, MutableScatterSet mutableScatterSet) {
            return GapComposer.this.parentContext.recomposePaused$runtime(compositionImpl, shouldPauseCallback, mutableScatterSet);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void recordInspectionTable$runtime(Set set) {
            HashSet hashSet = this.inspectionTables;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.inspectionTables = hashSet;
            }
            hashSet.add(set);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void registerComposer$runtime(GapComposer gapComposer) {
            this.composers.add(gapComposer);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void reportPausedScope$runtime(RecomposeScopeImpl recomposeScopeImpl) {
            GapComposer.this.parentContext.reportPausedScope$runtime(recomposeScopeImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void reportRemovedComposition$runtime(CompositionImpl compositionImpl) {
            GapComposer.this.parentContext.reportRemovedComposition$runtime(compositionImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final CancellationHandle scheduleFrameEndCallback(RoomDatabase$$ExternalSyntheticLambda0 roomDatabase$$ExternalSyntheticLambda0) {
            return GapComposer.this.parentContext.scheduleFrameEndCallback(roomDatabase$$ExternalSyntheticLambda0);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void startComposing$runtime() {
            GapComposer.this.childrenComposing++;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void unregisterComposer$runtime(GapComposer gapComposer) {
            HashSet hashSet = this.inspectionTables;
            if (hashSet != null) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Set set = (Set) it.next();
                    gapComposer.getClass();
                    set.remove(gapComposer.getCompositionData());
                }
            }
            if (gapComposer != null) {
                this.composers.remove(gapComposer);
            }
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void unregisterComposition$runtime(CompositionImpl compositionImpl) {
            GapComposer.this.parentContext.unregisterComposition$runtime(compositionImpl);
        }
    }

    public GapComposer(UiApplier uiApplier, CompositionContext compositionContext, SlotTable slotTable, MutableSetWrapper mutableSetWrapper, ChangeList changeList, ChangeList changeList2, DrawResult drawResult, CompositionImpl compositionImpl) {
        this.applier = uiApplier;
        this.parentContext = compositionContext;
        this.slotTable = slotTable;
        this.abandonSet = mutableSetWrapper;
        this.changes = changeList;
        this.lateChanges = changeList2;
        this.observerHolder = drawResult;
        this.composition = compositionImpl;
        this.sourceMarkersEnabled = compositionContext.getCollectingSourceInformation$runtime() || compositionContext.getCollectingCallByInformation$runtime();
        this.derivedStateObserver = new GapComposer$derivedStateObserver$1((byte) 0, this);
        this.invalidateStack = new ArrayList();
        SlotReader slotReaderOpenReader = slotTable.openReader();
        slotReaderOpenReader.close();
        this.reader = slotReaderOpenReader;
        SlotTable slotTable2 = new SlotTable();
        if (compositionContext.getCollectingSourceInformation$runtime()) {
            slotTable2.collectSourceInformation();
        }
        if (compositionContext.getCollectingCallByInformation$runtime()) {
            slotTable2.calledByMap = new MutableIntObjectMap();
        }
        this.insertTable = slotTable2;
        SlotWriter slotWriterOpenWriter = slotTable2.openWriter();
        slotWriterOpenWriter.close(true);
        this.writer = slotWriterOpenWriter;
        this.changeListWriter = new ComposerChangeListWriter(this, changeList);
        SlotReader slotReaderOpenReader2 = this.insertTable.openReader();
        try {
            GapAnchor gapAnchorAnchor = slotReaderOpenReader2.anchor(0);
            slotReaderOpenReader2.close();
            this.insertAnchor = gapAnchorAnchor;
            this.insertFixups = new FixupList();
            this.errorContext = new CompositionErrorContextImpl(this);
            CoroutineContext effectCoroutineContext = compositionContext.getEffectCoroutineContext();
            CoroutineContext errorContext$runtime = getErrorContext$runtime();
            this.applyCoroutineContext = effectCoroutineContext.plus(errorContext$runtime == null ? EmptyCoroutineContext.INSTANCE : errorContext$runtime);
        } catch (Throwable th) {
            slotReaderOpenReader2.close();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int reportFreeMovableContent$reportGroup(GapComposer gapComposer, int i, boolean z, int i2) {
        int i3;
        long[] jArr;
        Object[] objArr;
        int i4;
        long[] jArr2;
        Object[] objArr2;
        int i5;
        int i6;
        SlotReader slotReader = gapComposer.reader;
        ComposerChangeListWriter composerChangeListWriter = gapComposer.changeListWriter;
        boolean zHasMark = slotReader.hasMark(i);
        int[] iArr = slotReader.groups;
        int i7 = 0;
        if (zHasMark) {
            int iGroupKey = slotReader.groupKey(i);
            Object objObjectKey = slotReader.objectKey(i, iArr);
            if (iGroupKey == 206 && Intrinsics.areEqual(objObjectKey, ComposerKt.reference)) {
                Object objGroupGet = slotReader.groupGet(i, 0);
                RememberObserverHolder rememberObserverHolder = objGroupGet instanceof RememberObserverHolder ? (RememberObserverHolder) objGroupGet : null;
                Object wrapped = rememberObserverHolder != null ? rememberObserverHolder.getWrapped() : null;
                CompositionContextHolder compositionContextHolder = wrapped instanceof CompositionContextHolder ? (CompositionContextHolder) wrapped : null;
                if (compositionContextHolder != null) {
                    MutableScatterSet mutableScatterSet = compositionContextHolder.ref.composers;
                    Object[] objArr3 = mutableScatterSet.elements;
                    long[] jArr3 = mutableScatterSet.metadata;
                    int length = jArr3.length - 2;
                    if (length >= 0) {
                        int i8 = 0;
                        while (true) {
                            long j = jArr3[i8];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i9 = 8;
                                int i10 = 8 - ((~(i8 - length)) >>> 31);
                                int i11 = i7;
                                while (i11 < i10) {
                                    if ((255 & j) < 128) {
                                        GapComposer gapComposer2 = (GapComposer) objArr3[(i8 << 3) + i11];
                                        ComposerChangeListWriter composerChangeListWriter2 = gapComposer2.changeListWriter;
                                        CompositionImpl compositionImpl = gapComposer2.composition;
                                        i5 = i9;
                                        SlotTable slotTable = gapComposer2.slotTable;
                                        if (slotTable.groupsSize <= 0 || (slotTable.groups[1] & 67108864) == 0) {
                                            jArr2 = jArr3;
                                            objArr2 = objArr3;
                                            i6 = 0;
                                        } else {
                                            synchronized (compositionImpl.lock) {
                                                compositionImpl.drainPendingModificationsOutOfBandLocked();
                                                jArr2 = jArr3;
                                                MutableScatterMap mutableScatterMap = compositionImpl.invalidations;
                                                objArr2 = objArr3;
                                                compositionImpl.invalidations = IntMath.m899constructorimpl$default();
                                                try {
                                                    compositionImpl.composer.m385updateComposerInvalidationsRY85e9Y$runtime(mutableScatterMap);
                                                } finally {
                                                }
                                            }
                                            ChangeList changeList = new ChangeList();
                                            gapComposer2.deferredChanges = changeList;
                                            SlotReader slotReaderOpenReader = slotTable.openReader();
                                            try {
                                                gapComposer2.reader = slotReaderOpenReader;
                                                ChangeList changeList2 = composerChangeListWriter2.changeList;
                                                try {
                                                    composerChangeListWriter2.changeList = changeList;
                                                    gapComposer2.reportFreeMovableContent(0);
                                                    composerChangeListWriter2.pushPendingUpsAndDowns();
                                                    if (composerChangeListWriter2.startedGroup) {
                                                        composerChangeListWriter2.changeList.operations.pushOp(Operation.SkipToEndOfCurrentGroup.INSTANCE);
                                                        if (composerChangeListWriter2.startedGroup) {
                                                            i6 = 0;
                                                            composerChangeListWriter2.realizeOperationLocation(false);
                                                            composerChangeListWriter2.realizeOperationLocation(false);
                                                            composerChangeListWriter2.changeList.operations.pushOp(Operation.EndCurrentGroup.INSTANCE);
                                                            composerChangeListWriter2.startedGroup = false;
                                                        } else {
                                                            i6 = 0;
                                                        }
                                                    }
                                                } finally {
                                                }
                                            } finally {
                                                slotReaderOpenReader.close();
                                            }
                                        }
                                        gapComposer.parentContext.reportRemovedComposition$runtime(compositionImpl);
                                    } else {
                                        jArr2 = jArr3;
                                        objArr2 = objArr3;
                                        i5 = i9;
                                        i6 = i7;
                                    }
                                    j >>= i5;
                                    i11++;
                                    objArr3 = objArr2;
                                    i7 = i6;
                                    jArr3 = jArr2;
                                    i9 = i5;
                                }
                                jArr = jArr3;
                                objArr = objArr3;
                                int i12 = i9;
                                i4 = i7;
                                if (i10 != i12) {
                                    break;
                                }
                            } else {
                                jArr = jArr3;
                                objArr = objArr3;
                                i4 = i7;
                            }
                            if (i8 == length) {
                                break;
                            }
                            i8++;
                            objArr3 = objArr;
                            i7 = i4;
                            jArr3 = jArr;
                        }
                    }
                }
                return slotReader.nodeCount(i);
            }
            i3 = 1;
            if (!slotReader.isNode(i)) {
                return slotReader.nodeCount(i);
            }
        } else {
            i3 = 1;
            if (slotReader.containsMark(i)) {
                int i13 = iArr[(i * 5) + 3] + i;
                int iReportFreeMovableContent$reportGroup = 0;
                for (int i14 = i + 1; i14 < i13; i14 += iArr[(i14 * 5) + 3]) {
                    boolean zIsNode = slotReader.isNode(i14);
                    if (zIsNode) {
                        composerChangeListWriter.realizeNodeMovementOperations();
                        Object objNode = slotReader.node(i14);
                        composerChangeListWriter.realizeNodeMovementOperations();
                        composerChangeListWriter.pendingDownNodes.add(objNode);
                    }
                    iReportFreeMovableContent$reportGroup += reportFreeMovableContent$reportGroup(gapComposer, i14, zIsNode || z, zIsNode ? 0 : i2 + iReportFreeMovableContent$reportGroup);
                    if (zIsNode) {
                        composerChangeListWriter.realizeNodeMovementOperations();
                        composerChangeListWriter.moveUp();
                    }
                }
                if (!slotReader.isNode(i)) {
                    return iReportFreeMovableContent$reportGroup;
                }
            } else if (!slotReader.isNode(i)) {
                return slotReader.nodeCount(i);
            }
        }
        return i3;
    }

    public final void abortRoot() {
        if (this.parentComposing) {
            this.parentComposing = false;
            this.parentContext.doneComposing$runtime();
        }
        cleanUpCompose();
        this.pendingStack.clear();
        this.parentStateStack.tos = 0;
        this.entersStack.tos = 0;
        this.providersInvalidStack.tos = 0;
        this.providerUpdates = null;
        FixupList fixupList = this.insertFixups;
        fixupList.pendingOperations.clear();
        fixupList.operations.clear();
        this.compositeKeyHashCode = 0L;
        this.childrenComposing = 0;
        this.nodeExpected = false;
        this.inserting = false;
        this.reusing = false;
        this.isComposing = false;
        this.reusingGroup = -1;
        SlotReader slotReader = this.reader;
        if (!slotReader.closed) {
            slotReader.close();
        }
        if (this.writer.closed) {
            return;
        }
        forceFreshInsertTable();
    }

    public final void apply(Object obj, Function2 function2) {
        if (this.inserting) {
            Operations operations = this.insertFixups.operations;
            operations.pushOp(Operation.UpdateNode.INSTANCE);
            SizeKt.m873setObjectsGr0YRc(operations, 0, obj);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
            SizeKt.m873setObjectsGr0YRc(operations, 1, function2);
            return;
        }
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        composerChangeListWriter.pushPendingUpsAndDowns();
        Operations operations2 = composerChangeListWriter.changeList.operations;
        operations2.pushOp(Operation.UpdateNode.INSTANCE);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
        SizeKt.m874setObjectsEsEZvaA(operations2, 0, obj, 1, function2);
    }

    public final boolean changed(float f) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Float) && f == ((Number) objNextSlot).floatValue()) {
            return false;
        }
        updateValue(Float.valueOf(f));
        return true;
    }

    public final boolean changedInstance(Object obj) {
        if (nextSlot() == obj) {
            return false;
        }
        updateValue(obj);
        return true;
    }

    public final void cleanUpCompose() {
        this.pending = null;
        this.nodeIndex = 0;
        this.groupNodeCount = 0;
        this.compositeKeyHashCode = 0L;
        this.nodeExpected = false;
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        composerChangeListWriter.startedGroup = false;
        composerChangeListWriter.startedGroups.tos = 0;
        composerChangeListWriter.writersReaderDelta = 0;
        composerChangeListWriter.implicitRootStart = true;
        composerChangeListWriter.pendingUps = 0;
        composerChangeListWriter.pendingDownNodes.clear();
        composerChangeListWriter.removeFrom = -1;
        composerChangeListWriter.moveFrom = -1;
        composerChangeListWriter.moveTo = -1;
        composerChangeListWriter.moveCount = 0;
        this.invalidateStack.clear();
        this.nodeCountOverrides = null;
        this.nodeCountVirtualOverrides = null;
    }

    public final Object consume(ProvidableCompositionLocal providableCompositionLocal) {
        return Stack.read(currentCompositionLocalScope(), providableCompositionLocal);
    }

    public final void createNode(Function0 function0) {
        if (!this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.nodeExpected = false;
        if (!this.inserting) {
            ComposerKt.composeImmediateRuntimeError("createNode() can only be called when inserting");
        }
        IntStack intStack = this.parentStateStack;
        int i = intStack.slots[intStack.tos - 1];
        SlotWriter slotWriter = this.writer;
        GapAnchor gapAnchorAnchor = slotWriter.anchor(slotWriter.parent);
        this.groupNodeCount++;
        FixupList fixupList = this.insertFixups;
        Operations operations = fixupList.operations;
        operations.pushOp(Operation.UpdateValue.INSTANCE$1);
        SizeKt.m873setObjectsGr0YRc(operations, 0, function0);
        operations.intArgs[operations.intArgsSize - operations.opCodes[operations.opCodesSize - 1].ints] = i;
        SizeKt.m873setObjectsGr0YRc(operations, 1, gapAnchorAnchor);
        Operations operations2 = fixupList.pendingOperations;
        operations2.pushOp(Operation.UpdateValue.INSTANCE$2);
        operations2.intArgs[operations2.intArgsSize - operations2.opCodes[operations2.opCodesSize - 1].ints] = i;
        SizeKt.m873setObjectsGr0YRc(operations2, 0, gapAnchorAnchor);
    }

    public final PersistentCompositionLocalHashMap currentCompositionLocalScope() {
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMap;
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMap2 = this.providerCache;
        if (persistentCompositionLocalHashMap2 != null) {
            return persistentCompositionLocalHashMap2;
        }
        int iParent = this.reader.parent;
        boolean z = this.inserting;
        OpaqueKey opaqueKey = ComposerKt.compositionLocalMap;
        if (z && this.writerHasAProvider) {
            int iParent2 = this.writer.parent;
            while (iParent2 > 0) {
                if (this.writer.groupKey(iParent2) == 202 && Intrinsics.areEqual(this.writer.groupObjectKey(iParent2), opaqueKey)) {
                    Object objGroupAux = this.writer.groupAux(iParent2);
                    objGroupAux.getClass();
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMap3 = (PersistentCompositionLocalHashMap) objGroupAux;
                    this.providerCache = persistentCompositionLocalHashMap3;
                    return persistentCompositionLocalHashMap3;
                }
                SlotWriter slotWriter = this.writer;
                iParent2 = slotWriter.parent(iParent2, slotWriter.groups);
            }
        }
        if (this.reader.groupsSize > 0) {
            while (iParent > 0) {
                if (this.reader.groupKey(iParent) == 202) {
                    SlotReader slotReader = this.reader;
                    if (Intrinsics.areEqual(slotReader.objectKey(iParent, slotReader.groups), opaqueKey)) {
                        MutableIntObjectMap mutableIntObjectMap = this.providerUpdates;
                        if (mutableIntObjectMap == null || (persistentCompositionLocalHashMap = (PersistentCompositionLocalHashMap) mutableIntObjectMap.get(iParent)) == null) {
                            SlotReader slotReader2 = this.reader;
                            Object objAux = slotReader2.aux(iParent, slotReader2.groups);
                            objAux.getClass();
                            persistentCompositionLocalHashMap = (PersistentCompositionLocalHashMap) objAux;
                        }
                        this.providerCache = persistentCompositionLocalHashMap;
                        return persistentCompositionLocalHashMap;
                    }
                }
                iParent = this.reader.parent(iParent);
            }
        }
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMap4 = this.rootProvider;
        this.providerCache = persistentCompositionLocalHashMap4;
        return persistentCompositionLocalHashMap4;
    }

    public final ComposeStackTrace currentStackTrace() {
        Collection collection;
        if (!this.parentContext.getStackTraceEnabled$runtime()) {
            return null;
        }
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__IterablesKt.createListBuilder();
        SlotWriter slotWriter = this.writer;
        listBuilderCreateListBuilder.addAll(UtilsKt.buildTrace(slotWriter, null, slotWriter.currentGroup, null));
        SlotReader slotReader = this.reader;
        boolean z = slotReader.closed;
        int[] iArr = slotReader.groups;
        if (z || slotReader.groupsSize == 0) {
            collection = EmptyList.INSTANCE;
        } else {
            ReaderTraceBuilder readerTraceBuilder = new ReaderTraceBuilder((byte) 0, slotReader);
            int iParent = slotReader.parent;
            Object objValueOf = Integer.valueOf(slotReader.currentSlot - SlotTableKt.slotAnchor(iParent, iArr));
            while (iParent >= 0) {
                readerTraceBuilder.processEdge(slotReader.groupKey(iParent), slotReader.hasObjectKey(iParent) ? slotReader.objectKey(iParent, iArr) : Composer.Companion.Empty, slotReader.table.sourceInformationOf(iParent), objValueOf);
                objValueOf = slotReader.anchor(iParent);
                iParent = slotReader.parent(iParent);
            }
            collection = (ArrayList) readerTraceBuilder.output;
        }
        listBuilderCreateListBuilder.addAll(collection);
        listBuilderCreateListBuilder.addAll(parentStackTrace$runtime());
        return new ComposeStackTrace(CollectionsKt__IterablesKt.build(listBuilderCreateListBuilder), this.sourceMarkersEnabled);
    }

    /* renamed from: doCompose-aFTiNEg, reason: not valid java name */
    public final void m383doComposeaFTiNEg(MutableScatterMap mutableScatterMap, Function2 function2) {
        ArrayList arrayList = this.invalidations;
        if (this.isComposing) {
            ComposerKt.composeImmediateRuntimeError("Reentrant composition is not supported");
        }
        this.observerHolder.current();
        Trace.beginSection("Compose:recompose");
        try {
            this.compositionToken = Long.hashCode(SnapshotKt.currentSnapshot().getSnapshotId());
            this.providerUpdates = null;
            m385updateComposerInvalidationsRY85e9Y$runtime(mutableScatterMap);
            this.nodeIndex = 0;
            this.isComposing = true;
            try {
                startRoot();
                Object objNextSlot = nextSlot();
                if (objNextSlot != function2 && function2 != null) {
                    updateValue(function2);
                }
                GapComposer$derivedStateObserver$1 gapComposer$derivedStateObserver$1 = this.derivedStateObserver;
                MutableVector mutableVectorDerivedStateObservers = SnapshotStateKt__DerivedStateKt.derivedStateObservers();
                try {
                    mutableVectorDerivedStateObservers.add(gapComposer$derivedStateObserver$1);
                    OpaqueKey opaqueKey = ComposerKt.invocation;
                    if (function2 != null) {
                        startGroup(200, opaqueKey);
                        Expect_jvmKt.invokeComposable(this, function2);
                        end(false);
                    } else if (!this.providersInvalid || objNextSlot == null || objNextSlot.equals(Composer.Companion.Empty)) {
                        skipCurrentGroup();
                    } else {
                        startGroup(200, opaqueKey);
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, objNextSlot);
                        Expect_jvmKt.invokeComposable(this, (Function2) objNextSlot);
                        end(false);
                    }
                    mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.size - 1);
                    endRoot();
                    this.isComposing = false;
                    arrayList.clear();
                    if (!this.writer.closed) {
                        ComposerKt.composeImmediateRuntimeError("Check failed");
                    }
                    forceFreshInsertTable();
                } catch (Throwable th) {
                    mutableVectorDerivedStateObservers.removeAt(mutableVectorDerivedStateObservers.size - 1);
                    throw th;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void doRecordDownsFor(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        doRecordDownsFor(this.reader.parent(i), i2);
        if (this.reader.isNode(i)) {
            Object objNode = this.reader.node(i);
            ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
            composerChangeListWriter.realizeNodeMovementOperations();
            composerChangeListWriter.pendingDownNodes.add(objNode);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x050c  */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void end(boolean z) {
        long jRotateRight;
        IntStack intStack;
        ArrayList arrayList;
        int i;
        ?? r3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        IntStack intStack2;
        int i7;
        int i8;
        ArrayList arrayList2;
        MutableScatterSet mutableScatterSet;
        int i9;
        int i10;
        ArrayList arrayList3;
        ArrayList arrayList4;
        HashSet hashSet;
        int i11;
        GapPending gapPending;
        int i12;
        Object[] objArr;
        long[] jArr;
        int i13;
        Object[] objArr2;
        long[] jArr2;
        int i14;
        Object[] objArr3;
        long[] jArr3;
        int i15;
        Object[] objArr4;
        long[] jArr4;
        long jRotateRight2;
        IntStack intStack3 = this.parentStateStack;
        int i16 = intStack3.slots[intStack3.tos - 2] - 1;
        boolean z2 = this.inserting;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        if (z2) {
            SlotWriter slotWriter = this.writer;
            int i17 = slotWriter.parent;
            int iGroupKey = slotWriter.groupKey(i17);
            Object objGroupObjectKey = this.writer.groupObjectKey(i17);
            Object objGroupAux = this.writer.groupAux(i17);
            if (objGroupObjectKey != null) {
                jRotateRight2 = Long.rotateRight(this.compositeKeyHashCode, 3) ^ (objGroupObjectKey instanceof Enum ? ((Enum) objGroupObjectKey).ordinal() : objGroupObjectKey.hashCode());
            } else if (objGroupAux == null || iGroupKey != 207 || objGroupAux.equals(neverEqualPolicy)) {
                jRotateRight2 = Long.rotateRight(this.compositeKeyHashCode ^ i16, 3) ^ iGroupKey;
            } else {
                this.compositeKeyHashCode = Long.rotateRight(Long.rotateRight(this.compositeKeyHashCode ^ i16, 3) ^ objGroupAux.hashCode(), 3);
            }
            this.compositeKeyHashCode = Long.rotateRight(jRotateRight2, 3);
        } else {
            SlotReader slotReader = this.reader;
            int i18 = slotReader.parent;
            int iGroupKey2 = slotReader.groupKey(i18);
            SlotReader slotReader2 = this.reader;
            Object objObjectKey = slotReader2.objectKey(i18, slotReader2.groups);
            SlotReader slotReader3 = this.reader;
            Object objAux = slotReader3.aux(i18, slotReader3.groups);
            if (objObjectKey != null) {
                jRotateRight = Long.rotateRight(this.compositeKeyHashCode, 3) ^ (objObjectKey instanceof Enum ? ((Enum) objObjectKey).ordinal() : objObjectKey.hashCode());
            } else if (objAux == null || iGroupKey2 != 207 || objAux.equals(neverEqualPolicy)) {
                jRotateRight = Long.rotateRight(this.compositeKeyHashCode ^ i16, 3) ^ iGroupKey2;
            } else {
                this.compositeKeyHashCode = Long.rotateRight(Long.rotateRight(this.compositeKeyHashCode ^ i16, 3) ^ objAux.hashCode(), 3);
            }
            this.compositeKeyHashCode = Long.rotateRight(jRotateRight, 3);
        }
        int i19 = this.groupNodeCount;
        GapPending gapPending2 = this.pending;
        ArrayList arrayList5 = this.invalidations;
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        if (gapPending2 != null) {
            MutableIntObjectMap mutableIntObjectMap = gapPending2.groupInfos;
            int i20 = gapPending2.startIndex;
            ArrayList arrayList6 = gapPending2.keyInfos;
            if (arrayList6.size() > 0) {
                ArrayList arrayList7 = gapPending2.usedKeys;
                HashSet hashSet2 = new HashSet(arrayList7.size());
                int size = arrayList7.size();
                for (int i21 = 0; i21 < size; i21++) {
                    hashSet2.add(arrayList7.get(i21));
                }
                i = -1;
                MutableScatterSet mutableScatterSet2 = ScatterSetKt.EmptyScatterSet;
                MutableScatterSet mutableScatterSet3 = new MutableScatterSet();
                int size2 = arrayList7.size();
                int size3 = arrayList6.size();
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (i22 < size3) {
                    KeyInfo keyInfo = (KeyInfo) arrayList6.get(i22);
                    if (hashSet2.contains(keyInfo)) {
                        intStack2 = intStack3;
                        i7 = i22;
                        if (!mutableScatterSet3.contains(keyInfo)) {
                            int i25 = i23;
                            if (i25 < size2) {
                                KeyInfo keyInfo2 = (KeyInfo) arrayList7.get(i25);
                                if (keyInfo2 != keyInfo) {
                                    GroupInfo groupInfo = (GroupInfo) mutableIntObjectMap.get(keyInfo2.location);
                                    int i26 = groupInfo != null ? groupInfo.nodeIndex : -1;
                                    mutableScatterSet3.add(keyInfo2);
                                    i8 = i25;
                                    i11 = i24;
                                    gapPending = gapPending2;
                                    if (i26 != i11) {
                                        GroupInfo groupInfo2 = (GroupInfo) mutableIntObjectMap.get(keyInfo2.location);
                                        int i27 = groupInfo2 != null ? groupInfo2.nodeCount : keyInfo2.nodes;
                                        mutableScatterSet = mutableScatterSet3;
                                        int i28 = i26 + i20;
                                        i9 = size2;
                                        int i29 = i11 + i20;
                                        if (i27 > 0) {
                                            i10 = i20;
                                            int i30 = composerChangeListWriter.moveCount;
                                            if (i30 > 0) {
                                                arrayList3 = arrayList6;
                                                if (composerChangeListWriter.moveFrom == i28 - i30 && composerChangeListWriter.moveTo == i29 - i30) {
                                                    composerChangeListWriter.moveCount = i30 + i27;
                                                }
                                            } else {
                                                arrayList3 = arrayList6;
                                            }
                                            composerChangeListWriter.realizeNodeMovementOperations();
                                            composerChangeListWriter.moveFrom = i28;
                                            composerChangeListWriter.moveTo = i29;
                                            composerChangeListWriter.moveCount = i27;
                                        } else {
                                            i10 = i20;
                                            arrayList3 = arrayList6;
                                            composerChangeListWriter.getClass();
                                        }
                                        if (i26 > i11) {
                                            Object[] objArr5 = mutableIntObjectMap.values;
                                            long[] jArr5 = mutableIntObjectMap.metadata;
                                            int length = jArr5.length - 2;
                                            if (length >= 0) {
                                                arrayList4 = arrayList7;
                                                hashSet = hashSet2;
                                                int i31 = 0;
                                                while (true) {
                                                    long j = jArr5[i31];
                                                    int i32 = i27;
                                                    arrayList2 = arrayList5;
                                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i33 = 8 - ((~(i31 - length)) >>> 31);
                                                        int i34 = 0;
                                                        while (i34 < i33) {
                                                            if ((j & 255) < 128) {
                                                                i15 = i34;
                                                                GroupInfo groupInfo3 = (GroupInfo) objArr5[(i31 << 3) + i34];
                                                                objArr4 = objArr5;
                                                                int i35 = groupInfo3.nodeIndex;
                                                                jArr4 = jArr5;
                                                                if (i26 <= i35 && i35 < i26 + i32) {
                                                                    groupInfo3.nodeIndex = (i35 - i26) + i11;
                                                                } else if (i11 <= i35 && i35 < i26) {
                                                                    groupInfo3.nodeIndex = i35 + i32;
                                                                }
                                                            } else {
                                                                i15 = i34;
                                                                objArr4 = objArr5;
                                                                jArr4 = jArr5;
                                                            }
                                                            j >>= 8;
                                                            i34 = i15 + 1;
                                                            objArr5 = objArr4;
                                                            jArr5 = jArr4;
                                                        }
                                                        objArr3 = objArr5;
                                                        jArr3 = jArr5;
                                                        if (i33 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr5;
                                                        jArr3 = jArr5;
                                                    }
                                                    if (i31 == length) {
                                                        break;
                                                    }
                                                    i31++;
                                                    arrayList5 = arrayList2;
                                                    i27 = i32;
                                                    objArr5 = objArr3;
                                                    jArr5 = jArr3;
                                                }
                                            } else {
                                                arrayList2 = arrayList5;
                                            }
                                        } else {
                                            int i36 = i27;
                                            arrayList2 = arrayList5;
                                            arrayList4 = arrayList7;
                                            hashSet = hashSet2;
                                            if (i11 > i26) {
                                                Object[] objArr6 = mutableIntObjectMap.values;
                                                long[] jArr6 = mutableIntObjectMap.metadata;
                                                int length2 = jArr6.length - 2;
                                                if (length2 >= 0) {
                                                    int i37 = 0;
                                                    while (true) {
                                                        long j2 = jArr6[i37];
                                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i38 = 8 - ((~(i37 - length2)) >>> 31);
                                                            int i39 = 0;
                                                            while (i39 < i38) {
                                                                if ((j2 & 255) < 128) {
                                                                    objArr2 = objArr6;
                                                                    GroupInfo groupInfo4 = (GroupInfo) objArr6[(i37 << 3) + i39];
                                                                    jArr2 = jArr6;
                                                                    int i40 = groupInfo4.nodeIndex;
                                                                    i14 = i26;
                                                                    if (i26 <= i40 && i40 < i14 + i36) {
                                                                        groupInfo4.nodeIndex = (i40 - i14) + i11;
                                                                    } else if (i14 + 1 <= i40 && i40 < i11) {
                                                                        groupInfo4.nodeIndex = i40 - i36;
                                                                    }
                                                                } else {
                                                                    objArr2 = objArr6;
                                                                    jArr2 = jArr6;
                                                                    i14 = i26;
                                                                }
                                                                j2 >>= 8;
                                                                i39++;
                                                                jArr6 = jArr2;
                                                                objArr6 = objArr2;
                                                                i26 = i14;
                                                            }
                                                            objArr = objArr6;
                                                            jArr = jArr6;
                                                            i13 = i26;
                                                            if (i38 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr6;
                                                            jArr = jArr6;
                                                            i13 = i26;
                                                        }
                                                        if (i37 == length2) {
                                                            break;
                                                        }
                                                        i37++;
                                                        jArr6 = jArr;
                                                        objArr6 = objArr;
                                                        i26 = i13;
                                                    }
                                                }
                                            }
                                        }
                                        i12 = i7;
                                    } else {
                                        arrayList2 = arrayList5;
                                        mutableScatterSet = mutableScatterSet3;
                                        i9 = size2;
                                        i10 = i20;
                                        arrayList3 = arrayList6;
                                    }
                                    arrayList4 = arrayList7;
                                    hashSet = hashSet2;
                                    i12 = i7;
                                } else {
                                    i8 = i25;
                                    arrayList2 = arrayList5;
                                    mutableScatterSet = mutableScatterSet3;
                                    i9 = size2;
                                    i10 = i20;
                                    arrayList3 = arrayList6;
                                    arrayList4 = arrayList7;
                                    hashSet = hashSet2;
                                    i11 = i24;
                                    gapPending = gapPending2;
                                    i12 = i7 + 1;
                                }
                                i23 = i8 + 1;
                                GroupInfo groupInfo5 = (GroupInfo) mutableIntObjectMap.get(keyInfo2.location);
                                int i41 = i11 + (groupInfo5 != null ? groupInfo5.nodeCount : keyInfo2.nodes);
                                i22 = i12;
                                gapPending2 = gapPending;
                                mutableScatterSet3 = mutableScatterSet;
                                size2 = i9;
                                i20 = i10;
                                arrayList6 = arrayList3;
                                arrayList7 = arrayList4;
                                hashSet2 = hashSet;
                                arrayList5 = arrayList2;
                                i24 = i41;
                                intStack3 = intStack2;
                            } else {
                                i23 = i25;
                                intStack3 = intStack2;
                                i22 = i7;
                            }
                        }
                    } else {
                        intStack2 = intStack3;
                        GroupInfo groupInfo6 = (GroupInfo) mutableIntObjectMap.get(keyInfo.location);
                        int i42 = groupInfo6 != null ? groupInfo6.nodeIndex : -1;
                        int i43 = keyInfo.location;
                        i7 = i22;
                        composerChangeListWriter.removeNode(i42 + i20, keyInfo.nodes);
                        gapPending2.updateNodeCount(i43, 0);
                        composerChangeListWriter.writersReaderDelta = (i43 - composerChangeListWriter.composer.reader.currentGroup) + composerChangeListWriter.writersReaderDelta;
                        this.reader.reposition(i43);
                        recordDelete();
                        this.reader.skipGroup();
                        Stack.removeRange(i43, this.reader.groups[(i43 * 5) + 3] + i43, arrayList5);
                    }
                    i22 = i7 + 1;
                    intStack3 = intStack2;
                }
                intStack = intStack3;
                arrayList = arrayList5;
                composerChangeListWriter.realizeNodeMovementOperations();
                if (arrayList6.size() > 0) {
                    SlotReader slotReader4 = this.reader;
                    composerChangeListWriter.writersReaderDelta = (slotReader4.currentEnd - composerChangeListWriter.composer.reader.currentGroup) + composerChangeListWriter.writersReaderDelta;
                    slotReader4.skipToGroupEnd();
                }
            } else {
                intStack = intStack3;
                arrayList = arrayList5;
                i = -1;
            }
        }
        boolean z3 = this.inserting;
        if (!z3) {
            SlotReader slotReader5 = this.reader;
            int i44 = slotReader5.currentSlotEnd - slotReader5.currentSlot;
            if (i44 > 0) {
                if (i44 > 0) {
                    composerChangeListWriter.realizeOperationLocation(false);
                    IntStack intStack4 = composerChangeListWriter.startedGroups;
                    SlotReader slotReader6 = composerChangeListWriter.composer.reader;
                    if (slotReader6.groupsSize > 0 && intStack4.peekOr(-2) != (i6 = slotReader6.parent)) {
                        if (!composerChangeListWriter.startedGroup && composerChangeListWriter.implicitRootStart) {
                            composerChangeListWriter.realizeOperationLocation(false);
                            composerChangeListWriter.changeList.operations.pushOp(Operation.EnsureRootGroupStarted.INSTANCE);
                            composerChangeListWriter.startedGroup = true;
                        }
                        if (i6 > 0) {
                            GapAnchor gapAnchorAnchor = slotReader6.anchor(i6);
                            intStack4.push(i6);
                            composerChangeListWriter.realizeOperationLocation(false);
                            Operations operations = composerChangeListWriter.changeList.operations;
                            operations.pushOp(Operation.EnsureGroupStarted.INSTANCE);
                            SizeKt.m873setObjectsGr0YRc(operations, 0, gapAnchorAnchor);
                            composerChangeListWriter.startedGroup = true;
                        }
                    }
                    Operations operations2 = composerChangeListWriter.changeList.operations;
                    operations2.pushOp(Operation.TrimParentValues.INSTANCE);
                    operations2.intArgs[operations2.intArgsSize - operations2.opCodes[operations2.opCodesSize - 1].ints] = i44;
                } else {
                    composerChangeListWriter.getClass();
                }
            }
        }
        int i45 = this.nodeIndex;
        while (true) {
            SlotReader slotReader7 = this.reader;
            if (slotReader7.emptyCount > 0 || (i5 = slotReader7.currentGroup) == slotReader7.currentEnd) {
                break;
            }
            recordDelete();
            composerChangeListWriter.removeNode(i45, this.reader.skipGroup());
            Stack.removeRange(i5, this.reader.currentGroup, arrayList);
        }
        if (z3) {
            if (z) {
                FixupList fixupList = this.insertFixups;
                Operations operations3 = fixupList.pendingOperations;
                if (operations3.opCodesSize == 0) {
                    ComposerKt.composeImmediateRuntimeError("Cannot end node insertion, there are no pending operations that can be realized.");
                }
                Operations operations4 = fixupList.operations;
                Operation[] operationArr = operations3.opCodes;
                int i46 = operations3.opCodesSize - 1;
                operations3.opCodesSize = i46;
                Operation operation = operationArr[i46];
                operationArr[i46] = null;
                operations4.pushOp(operation);
                Object[] objArr7 = operations3.objectArgs;
                Object[] objArr8 = operations4.objectArgs;
                int i47 = operations4.objectArgsSize;
                int i48 = operation.objects;
                int i49 = operations3.objectArgsSize;
                int i50 = i49 - i48;
                System.arraycopy(objArr7, i50, objArr8, i47 - i48, i49 - i50);
                Object[] objArr9 = operations3.objectArgs;
                int i51 = operations3.objectArgsSize;
                Arrays.fill(objArr9, i51 - i48, i51, (Object) null);
                int[] iArr = operations3.intArgs;
                int[] iArr2 = operations4.intArgs;
                int i52 = operations4.intArgsSize;
                int i53 = operation.ints;
                int i54 = operations3.intArgsSize;
                ArraysKt.copyInto(i52 - i53, i54 - i53, i54, iArr, iArr2);
                operations3.objectArgsSize -= i48;
                operations3.intArgsSize -= i53;
                i19 = 1;
            }
            if (this.reader.emptyCount <= 0) {
                PreconditionsKt.throwIllegalArgumentException("Unbalanced begin/end empty");
            }
            r4.emptyCount--;
            SlotWriter slotWriter2 = this.writer;
            int i55 = slotWriter2.parent;
            slotWriter2.endGroup();
            if (this.reader.emptyCount <= 0) {
                int i56 = (-2) - i55;
                this.writer.endInsert();
                this.writer.close(true);
                GapAnchor gapAnchor = this.insertAnchor;
                boolean zIsEmpty = this.insertFixups.operations.isEmpty();
                SlotTable slotTable = this.insertTable;
                if (zIsEmpty) {
                    composerChangeListWriter.pushPendingUpsAndDowns();
                    composerChangeListWriter.realizeOperationLocation(false);
                    IntStack intStack5 = composerChangeListWriter.startedGroups;
                    SlotReader slotReader8 = composerChangeListWriter.composer.reader;
                    if (slotReader8.groupsSize <= 0 || intStack5.peekOr(-2) == (i4 = slotReader8.parent)) {
                        i3 = 1;
                        composerChangeListWriter.realizeNodeMovementOperations();
                        Operations operations5 = composerChangeListWriter.changeList.operations;
                        operations5.pushOp(Operation.InsertSlots.INSTANCE);
                        SizeKt.m874setObjectsEsEZvaA(operations5, 0, gapAnchor, i3, slotTable);
                        r3 = 0;
                    } else {
                        if (!composerChangeListWriter.startedGroup && composerChangeListWriter.implicitRootStart) {
                            composerChangeListWriter.realizeOperationLocation(false);
                            composerChangeListWriter.changeList.operations.pushOp(Operation.EnsureRootGroupStarted.INSTANCE);
                            composerChangeListWriter.startedGroup = true;
                        }
                        if (i4 > 0) {
                            GapAnchor gapAnchorAnchor2 = slotReader8.anchor(i4);
                            intStack5.push(i4);
                            composerChangeListWriter.realizeOperationLocation(false);
                            Operations operations6 = composerChangeListWriter.changeList.operations;
                            operations6.pushOp(Operation.EnsureGroupStarted.INSTANCE);
                            SizeKt.m873setObjectsGr0YRc(operations6, 0, gapAnchorAnchor2);
                            i3 = 1;
                            composerChangeListWriter.startedGroup = true;
                        }
                        composerChangeListWriter.realizeNodeMovementOperations();
                        Operations operations52 = composerChangeListWriter.changeList.operations;
                        operations52.pushOp(Operation.InsertSlots.INSTANCE);
                        SizeKt.m874setObjectsEsEZvaA(operations52, 0, gapAnchor, i3, slotTable);
                        r3 = 0;
                    }
                } else {
                    FixupList fixupList2 = this.insertFixups;
                    composerChangeListWriter.pushPendingUpsAndDowns();
                    composerChangeListWriter.realizeOperationLocation(false);
                    IntStack intStack6 = composerChangeListWriter.startedGroups;
                    SlotReader slotReader9 = composerChangeListWriter.composer.reader;
                    if (slotReader9.groupsSize > 0 && intStack6.peekOr(-2) != (i2 = slotReader9.parent)) {
                        if (!composerChangeListWriter.startedGroup && composerChangeListWriter.implicitRootStart) {
                            composerChangeListWriter.realizeOperationLocation(false);
                            composerChangeListWriter.changeList.operations.pushOp(Operation.EnsureRootGroupStarted.INSTANCE);
                            composerChangeListWriter.startedGroup = true;
                        }
                        if (i2 > 0) {
                            GapAnchor gapAnchorAnchor3 = slotReader9.anchor(i2);
                            intStack6.push(i2);
                            composerChangeListWriter.realizeOperationLocation(false);
                            Operations operations7 = composerChangeListWriter.changeList.operations;
                            operations7.pushOp(Operation.EnsureGroupStarted.INSTANCE);
                            SizeKt.m873setObjectsGr0YRc(operations7, 0, gapAnchorAnchor3);
                            composerChangeListWriter.startedGroup = true;
                        }
                    }
                    composerChangeListWriter.realizeNodeMovementOperations();
                    Operations operations8 = composerChangeListWriter.changeList.operations;
                    operations8.pushOp(Operation.InsertSlotsWithFixups.INSTANCE);
                    int i57 = operations8.objectArgsSize - operations8.opCodes[operations8.opCodesSize - 1].objects;
                    Object[] objArr10 = operations8.objectArgs;
                    objArr10[i57] = gapAnchor;
                    objArr10[i57 + 1] = slotTable;
                    objArr10[i57 + 2] = fixupList2;
                    this.insertFixups = new FixupList();
                    r3 = 0;
                }
                this.inserting = r3;
                if (this.slotTable.groupsSize != 0) {
                    updateNodeCount(i56, r3);
                    updateNodeCountOverrides(i56, i19);
                }
            }
        } else {
            if (z) {
                composerChangeListWriter.moveUp();
            }
            int i58 = composerChangeListWriter.composer.reader.parent;
            IntStack intStack7 = composerChangeListWriter.startedGroups;
            int i59 = i;
            if (intStack7.peekOr(i59) > i58) {
                ComposerKt.composeImmediateRuntimeError("Missed recording an endGroup");
            }
            if (intStack7.peekOr(i59) == i58) {
                composerChangeListWriter.realizeOperationLocation(false);
                intStack7.pop();
                composerChangeListWriter.changeList.operations.pushOp(Operation.EndCurrentGroup.INSTANCE);
            }
            int i60 = this.reader.parent;
            if (i19 != updatedNodeCount(i60)) {
                updateNodeCountOverrides(i60, i19);
            }
            if (z) {
                i19 = 1;
            }
            this.reader.endGroup();
            composerChangeListWriter.realizeNodeMovementOperations();
        }
        GapPending gapPending3 = (GapPending) Stack.m388popimpl(this.pendingStack);
        if (gapPending3 != null && !z3) {
            gapPending3.groupIndex++;
        }
        this.pending = gapPending3;
        this.nodeIndex = intStack.pop() + i19;
        this.rGroupIndex = intStack.pop();
        this.groupNodeCount = intStack.pop() + i19;
    }

    public final void endDefaults() {
        end(false);
        RecomposeScopeImpl currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime();
        if (currentRecomposeScope$runtime != null) {
            int i = currentRecomposeScope$runtime.flags;
            if ((i & 1) != 0) {
                currentRecomposeScope$runtime.flags = i | 2;
            }
        }
    }

    public final void endNode() {
        end(true);
    }

    public final void endReplaceGroup() {
        end(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031 A[EDGE_INSN: B:60:0x0031->B:11:0x0031 BREAK  A[LOOP:0: B:15:0x003f->B:27:0x0080], EDGE_INSN: B:61:0x0031->B:11:0x0031 BREAK  A[LOOP:0: B:15:0x003f->B:27:0x0080]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RecomposeScopeImpl endRestartGroup() {
        RecomposeScopeImpl recomposeScopeImpl;
        GapAnchor gapAnchorAnchor;
        ScrollNode$$ExternalSyntheticLambda2 scrollNode$$ExternalSyntheticLambda2;
        int i;
        ArrayList arrayList = this.invalidateStack;
        RecomposeScopeImpl recomposeScopeImpl2 = Stack.m387isNotEmptyimpl(arrayList) ? (RecomposeScopeImpl) arrayList.remove(arrayList.size() - 1) : null;
        if (recomposeScopeImpl2 != null) {
            recomposeScopeImpl2.flags &= -9;
            this.observerHolder.current();
            int i2 = this.compositionToken;
            MutableObjectIntMap mutableObjectIntMap = recomposeScopeImpl2.trackedInstances;
            if (mutableObjectIntMap == null || (recomposeScopeImpl2.flags & 16) != 0) {
                scrollNode$$ExternalSyntheticLambda2 = null;
                ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
                if (scrollNode$$ExternalSyntheticLambda2 != null) {
                    Operations operations = composerChangeListWriter.changeList.operations;
                    operations.pushOp(Operation.EndCompositionScope.INSTANCE);
                    SizeKt.m874setObjectsEsEZvaA(operations, 0, scrollNode$$ExternalSyntheticLambda2, 1, this.composition);
                }
                i = recomposeScopeImpl2.flags;
                if ((i & 512) != 0) {
                    recomposeScopeImpl2.flags = i & (-513);
                    Operations operations2 = composerChangeListWriter.changeList.operations;
                    operations2.pushOp(Operation.EndResumingScope.INSTANCE);
                    SizeKt.m873setObjectsGr0YRc(operations2, 0, recomposeScopeImpl2);
                    int i3 = recomposeScopeImpl2.flags;
                    recomposeScopeImpl2.flags = i3 & (-129);
                    if ((i3 & 1024) != 0) {
                        recomposeScopeImpl2.flags = i3 & (-1153);
                        if (this.reusingGroup == this.reader.parent) {
                            this.reusing = false;
                            this.reusingGroup = -1;
                        }
                    }
                }
            } else {
                Object[] objArr = mutableObjectIntMap.keys;
                int[] iArr = mutableObjectIntMap.values;
                long[] jArr = mutableObjectIntMap.metadata;
                byte b = 2;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    loop0: while (true) {
                        long j = jArr[i4];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                            for (int i6 = 0; i6 < i5; i6++) {
                                if ((j & 255) < 128) {
                                    int i7 = (i4 << 3) + i6;
                                    Object obj = objArr[i7];
                                    if (iArr[i7] != i2) {
                                        scrollNode$$ExternalSyntheticLambda2 = new ScrollNode$$ExternalSyntheticLambda2(recomposeScopeImpl2, i2, mutableObjectIntMap, b);
                                        break loop0;
                                    }
                                }
                                j >>= 8;
                            }
                            if (i5 != 8) {
                                break;
                            }
                            if (i4 == length) {
                                break;
                            }
                            i4++;
                        }
                    }
                    scrollNode$$ExternalSyntheticLambda2 = null;
                    ComposerChangeListWriter composerChangeListWriter2 = this.changeListWriter;
                    if (scrollNode$$ExternalSyntheticLambda2 != null) {
                    }
                    i = recomposeScopeImpl2.flags;
                    if ((i & 512) != 0) {
                    }
                }
            }
        }
        if (recomposeScopeImpl2 != null) {
            int i8 = recomposeScopeImpl2.flags;
            if ((i8 & 16) == 0 && ((i8 & 1) != 0 || this.forceRecomposeScopes)) {
                if (recomposeScopeImpl2.anchor == null) {
                    if (this.inserting) {
                        SlotWriter slotWriter = this.writer;
                        gapAnchorAnchor = slotWriter.anchor(slotWriter.parent);
                    } else {
                        SlotReader slotReader = this.reader;
                        gapAnchorAnchor = slotReader.anchor(slotReader.parent);
                    }
                    recomposeScopeImpl2.anchor = gapAnchorAnchor;
                }
                recomposeScopeImpl2.flags &= -5;
                recomposeScopeImpl = recomposeScopeImpl2;
            } else {
                recomposeScopeImpl = null;
            }
        }
        end(false);
        return recomposeScopeImpl;
    }

    public final void endRoot() {
        end(false);
        this.parentComposing = false;
        this.parentContext.doneComposing$runtime();
        end(false);
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        if (composerChangeListWriter.startedGroup) {
            composerChangeListWriter.realizeOperationLocation(false);
            composerChangeListWriter.realizeOperationLocation(false);
            composerChangeListWriter.changeList.operations.pushOp(Operation.EndCurrentGroup.INSTANCE);
            composerChangeListWriter.startedGroup = false;
        }
        composerChangeListWriter.pushPendingUpsAndDowns();
        if (composerChangeListWriter.startedGroups.tos != 0) {
            ComposerKt.composeImmediateRuntimeError("Missed recording an endGroup()");
        }
        if (!this.pendingStack.isEmpty()) {
            ComposerKt.composeImmediateRuntimeError("Start/end imbalance");
        }
        cleanUpCompose();
        this.reader.close();
        this.providersInvalid = this.providersInvalidStack.pop() != 0;
    }

    public final void enterGroup(boolean z, GapPending gapPending) {
        this.pendingStack.add(this.pending);
        this.pending = gapPending;
        int i = this.groupNodeCount;
        IntStack intStack = this.parentStateStack;
        intStack.push(i);
        intStack.push(this.rGroupIndex);
        intStack.push(this.nodeIndex);
        if (z) {
            this.nodeIndex = 0;
        }
        this.groupNodeCount = 0;
        this.rGroupIndex = 0;
    }

    public final void forceFreshInsertTable() {
        SlotTable slotTable = new SlotTable();
        if (this.sourceMarkersEnabled) {
            slotTable.collectSourceInformation();
        }
        if (this.parentContext.getCollectingCallByInformation$runtime()) {
            slotTable.calledByMap = new MutableIntObjectMap();
        }
        this.insertTable = slotTable;
        SlotWriter slotWriterOpenWriter = slotTable.openWriter();
        slotWriterOpenWriter.close(true);
        this.writer = slotWriterOpenWriter;
    }

    public final CompositionData getCompositionData() {
        GapCompositionDataImpl gapCompositionDataImpl = this._compositionData;
        if (gapCompositionDataImpl != null) {
            return gapCompositionDataImpl;
        }
        GapCompositionDataImpl gapCompositionDataImpl2 = new GapCompositionDataImpl(this.composition);
        this._compositionData = gapCompositionDataImpl2;
        return gapCompositionDataImpl2;
    }

    public final CompositionLocalMap getCurrentCompositionLocalMap() {
        return currentCompositionLocalScope();
    }

    public final RecomposeScopeImpl getCurrentRecomposeScope$runtime() {
        if (this.childrenComposing != 0) {
            return null;
        }
        ArrayList arrayList = this.invalidateStack;
        if (Stack.m387isNotEmptyimpl(arrayList)) {
            return (RecomposeScopeImpl) arrayList.get(arrayList.size() - 1);
        }
        return null;
    }

    public final boolean getDefaultsInvalid() {
        if (!getSkipping() || this.providersInvalid) {
            return true;
        }
        RecomposeScopeImpl currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime();
        return (currentRecomposeScope$runtime == null || (currentRecomposeScope$runtime.flags & 4) == 0) ? false : true;
    }

    public final CompositionErrorContextImpl getErrorContext$runtime() {
        if (this.parentContext.getStackTraceEnabled$runtime()) {
            return this.errorContext;
        }
        return null;
    }

    public final boolean getInserting() {
        return this.inserting;
    }

    public final boolean getSkipping() {
        RecomposeScopeImpl currentRecomposeScope$runtime;
        return (this.inserting || this.reusing || this.providersInvalid || (currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime()) == null || (currentRecomposeScope$runtime.flags & 8) != 0) ? false : true;
    }

    public final void insertMovableContentGuarded(ArrayList arrayList) {
        SlotReader slotReader;
        ChangeList changeList;
        GapComposer gapComposer = this;
        ChangeList changeList2 = gapComposer.lateChanges;
        ComposerChangeListWriter composerChangeListWriter = gapComposer.changeListWriter;
        ChangeList changeList3 = composerChangeListWriter.changeList;
        try {
            composerChangeListWriter.changeList = changeList2;
            changeList2.operations.pushOp(Operation.ResetSlots.INSTANCE);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Pair pair = (Pair) arrayList.get(i);
                MovableContentStateReference movableContentStateReference = (MovableContentStateReference) pair.first;
                movableContentStateReference.getClass();
                GapAnchor gapAnchorAsGapAnchor = FileSystemsKt.asGapAnchor(null);
                SlotTable slotTableAsGapBufferSlotTable = SlotTableKt.asGapBufferSlotTable(null);
                int iAnchorIndex = slotTableAsGapBufferSlotTable.anchorIndex(gapAnchorAsGapAnchor);
                IntRef intRef = new IntRef();
                composerChangeListWriter.pushPendingUpsAndDowns();
                Operations operations = composerChangeListWriter.changeList.operations;
                operations.pushOp(Operation.DetermineMovableContentNodeIndex.INSTANCE);
                SizeKt.m874setObjectsEsEZvaA(operations, 0, intRef, 1, gapAnchorAsGapAnchor);
                if (slotTableAsGapBufferSlotTable == gapComposer.insertTable) {
                    if (!gapComposer.writer.closed) {
                        ComposerKt.composeImmediateRuntimeError("Check failed");
                    }
                    gapComposer.forceFreshInsertTable();
                }
                SlotReader slotReaderOpenReader = slotTableAsGapBufferSlotTable.openReader();
                try {
                    slotReaderOpenReader.reposition(iAnchorIndex);
                    composerChangeListWriter.writersReaderDelta = iAnchorIndex;
                    changeList = new ChangeList();
                    try {
                        slotReader = slotReaderOpenReader;
                    } catch (Throwable th) {
                        th = th;
                        slotReader = slotReaderOpenReader;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    slotReader = slotReaderOpenReader;
                }
                try {
                    recomposeMovableContent(null, null, null, EmptyList.INSTANCE, new GapComposer$$ExternalSyntheticLambda0(this, changeList, slotReaderOpenReader, movableContentStateReference, (byte) 0));
                    ChangeList changeList4 = composerChangeListWriter.changeList;
                    changeList4.getClass();
                    if (!changeList.operations.isEmpty()) {
                        Operations operations2 = changeList4.operations;
                        operations2.pushOp(Operation.ApplyChangeList.INSTANCE);
                        SizeKt.m874setObjectsEsEZvaA(operations2, 0, changeList, 1, intRef);
                    }
                    slotReader.close();
                    composerChangeListWriter.changeList.operations.pushOp(Operation.SkipToEndOfCurrentGroup.INSTANCE);
                    i++;
                    gapComposer = this;
                } catch (Throwable th3) {
                    th = th3;
                    slotReader.close();
                    throw th;
                }
            }
            composerChangeListWriter.pushPendingUpsAndDowns();
            composerChangeListWriter.changeList.operations.pushOp(Operation.EndMovableContentPlacement.INSTANCE);
            composerChangeListWriter.writersReaderDelta = 0;
            composerChangeListWriter.changeList = changeList3;
        } catch (Throwable th4) {
            composerChangeListWriter.changeList = changeList3;
            throw th4;
        }
    }

    public final void invokeMovableContentLambda(PersistentCompositionLocalHashMap persistentCompositionLocalHashMap, Object obj) {
        startMovableGroup(126665345, null);
        nextSlot();
        updateValue(obj);
        long j = this.compositeKeyHashCode;
        try {
            this.compositeKeyHashCode = 126665345L;
            if (this.inserting) {
                SlotWriter.markGroup$default(this.writer);
            }
            boolean z = (this.inserting || Intrinsics.areEqual(this.reader.getGroupAux(), persistentCompositionLocalHashMap)) ? false : true;
            if (z) {
                recordProviderUpdate(persistentCompositionLocalHashMap);
            }
            m384startAzEfcrM(202, 0, ComposerKt.compositionLocalMap, persistentCompositionLocalHashMap);
            this.providerCache = null;
            boolean z2 = this.providersInvalid;
            this.providersInvalid = z;
            Expect_jvmKt.invokeComposable(this, new ComposableLambdaImpl(true, -59194059, new ComposerKt$$ExternalSyntheticLambda0((byte) 19, obj)));
            this.providersInvalid = z2;
        } finally {
        }
    }

    public final Object nextSlot() {
        boolean z = this.inserting;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        if (!z) {
            Object next = this.reader.next();
            if (!this.reusing || (next instanceof ReusableGapRememberObserverHolder)) {
                return next;
            }
        } else if (this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
            return neverEqualPolicy;
        }
        return neverEqualPolicy;
    }

    public final List parentStackTrace$runtime() {
        CompositionContext compositionContext = this.parentContext;
        Composition composition$runtime = compositionContext.getComposition$runtime();
        CompositionImpl compositionImpl = composition$runtime != null ? (CompositionImpl) composition$runtime : null;
        if (compositionImpl != null) {
            SlotTable slotTable = compositionImpl.slotStorage;
            SlotReader slotReaderOpenReader = SlotTableKt.asGapBufferSlotTable(slotTable).openReader();
            try {
                Integer numFindSubcompositionContextGroup$lambda$0$scanGroup = UtilsKt.findSubcompositionContextGroup$lambda$0$scanGroup(slotReaderOpenReader, compositionContext, 0, slotReaderOpenReader.groupsSize);
                if (numFindSubcompositionContextGroup$lambda$0$scanGroup != null) {
                    slotReaderOpenReader = SlotTableKt.asGapBufferSlotTable(slotTable).openReader();
                    try {
                        ArrayList arrayListTraceForGroup = UtilsKt.traceForGroup(slotReaderOpenReader, numFindSubcompositionContextGroup$lambda$0$scanGroup.intValue(), 0);
                        slotReaderOpenReader.close();
                        return CollectionsKt.plus((Iterable) compositionImpl.composer.parentStackTrace$runtime(), (Collection) arrayListTraceForGroup);
                    } finally {
                    }
                }
            } finally {
            }
        }
        return EmptyList.INSTANCE;
    }

    public final int rGroupIndexOf(int i) {
        int iParent = this.reader.parent(i) + 1;
        int i2 = 0;
        while (iParent < i) {
            if (!this.reader.hasObjectKey(iParent)) {
                i2++;
            }
            iParent += this.reader.groups[(iParent * 5) + 3];
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0055 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0020, B:12:0x0029, B:11:0x0026, B:15:0x0030, B:20:0x003c, B:22:0x0044, B:24:0x004a, B:25:0x004e, B:26:0x004f, B:28:0x0055, B:21:0x0040), top: B:33:0x0005, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object recomposeMovableContent(CompositionImpl compositionImpl, CompositionImpl compositionImpl2, Integer num, List list, Function0 function0) {
        Object objInvoke;
        boolean z = this.isComposing;
        int i = this.nodeIndex;
        try {
            this.isComposing = true;
            this.nodeIndex = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                Pair pair = (Pair) list.get(i2);
                RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) pair.first;
                Object obj = pair.second;
                if (obj != null) {
                    tryImminentInvalidation$runtime(recomposeScopeImpl, obj);
                } else {
                    tryImminentInvalidation$runtime(recomposeScopeImpl, null);
                }
            }
            if (compositionImpl == null) {
                objInvoke = function0.invoke();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (compositionImpl2 == null || compositionImpl2 == compositionImpl || iIntValue < 0) {
                    objInvoke = function0.invoke();
                } else {
                    compositionImpl.invalidationDelegate = compositionImpl2;
                    compositionImpl.invalidationDelegateGroup = iIntValue;
                    try {
                        objInvoke = function0.invoke();
                        compositionImpl.invalidationDelegate = null;
                        compositionImpl.invalidationDelegateGroup = 0;
                    } catch (Throwable th) {
                        compositionImpl.invalidationDelegate = null;
                        compositionImpl.invalidationDelegateGroup = 0;
                        throw th;
                    }
                }
                if (objInvoke == null) {
                }
            }
            this.isComposing = z;
            this.nodeIndex = i;
            return objInvoke;
        } catch (Throwable th2) {
            this.isComposing = z;
            this.nodeIndex = i;
            throw th2;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void recomposeToGroupEnd() {
        Invalidation invalidation;
        int i;
        boolean z;
        RecomposeScopeImpl recomposeScopeImpl;
        int i2;
        int i3;
        boolean z2;
        int i4;
        long j;
        ArrayList arrayList;
        long j2;
        MutableObjectIntMap mutableObjectIntMap;
        ArrayList arrayList2;
        int iFindLocation;
        long jRotateLeft;
        int iHashCode;
        Object objAux;
        boolean z3 = this.isComposing;
        boolean z4 = true;
        this.isComposing = true;
        SlotReader slotReader = this.reader;
        int i5 = slotReader.parent;
        int i6 = (i5 * 5) + 3;
        int i7 = slotReader.groups[i6] + i5;
        int i8 = this.nodeIndex;
        long j3 = this.compositeKeyHashCode;
        int i9 = this.groupNodeCount;
        int i10 = this.rGroupIndex;
        int i11 = slotReader.currentGroup;
        ArrayList arrayList3 = this.invalidations;
        int iFindLocation2 = Stack.findLocation(i11, arrayList3);
        if (iFindLocation2 < 0) {
            iFindLocation2 = -(iFindLocation2 + 1);
        }
        if (iFindLocation2 < arrayList3.size()) {
            invalidation = (Invalidation) arrayList3.get(iFindLocation2);
            if (invalidation.location >= i7) {
                invalidation = null;
            }
        }
        boolean z5 = false;
        int i12 = i5;
        while (invalidation != null) {
            boolean z6 = z4;
            RecomposeScopeImpl recomposeScopeImpl2 = invalidation.scope;
            int i13 = invalidation.location;
            int iFindLocation3 = Stack.findLocation(i13, arrayList3);
            if (iFindLocation3 >= 0) {
            }
            Object obj = invalidation.instances;
            NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
            int i14 = i6;
            if (obj == null) {
                recomposeScopeImpl2.getClass();
            } else {
                int i15 = 8;
                MutableScatterMap mutableScatterMap = recomposeScopeImpl2.trackedDependencies;
                if (mutableScatterMap != null) {
                    i = i8;
                    if (obj instanceof DerivedSnapshotState) {
                        DerivedSnapshotState derivedSnapshotState = (DerivedSnapshotState) obj;
                        NeverEqualPolicy neverEqualPolicy2 = derivedSnapshotState.policy;
                        if (neverEqualPolicy2 != null) {
                            neverEqualPolicy = neverEqualPolicy2;
                        }
                        z2 = !neverEqualPolicy.equivalent(derivedSnapshotState.getCurrentRecord().result, mutableScatterMap.get(derivedSnapshotState));
                        z = z3;
                        recomposeScopeImpl = recomposeScopeImpl2;
                        i2 = i9;
                        i3 = i10;
                    } else if (obj instanceof MutableScatterSet) {
                        MutableScatterSet mutableScatterSet = (MutableScatterSet) obj;
                        if (mutableScatterSet.isNotEmpty()) {
                            Object[] objArr = mutableScatterSet.elements;
                            long[] jArr = mutableScatterSet.metadata;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                i2 = i9;
                                i3 = i10;
                                int i16 = 0;
                                while (true) {
                                    long j4 = jArr[i16];
                                    z = z3;
                                    recomposeScopeImpl = recomposeScopeImpl2;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i17 = 8 - ((~(i16 - length)) >>> 31);
                                        int i18 = 0;
                                        while (i18 < i17) {
                                            if ((j4 & 255) < 128) {
                                                i4 = i18;
                                                Object obj2 = objArr[(i16 << 3) + i18];
                                                j = j4;
                                                if (!(obj2 instanceof DerivedSnapshotState)) {
                                                    break;
                                                }
                                                DerivedSnapshotState derivedSnapshotState2 = (DerivedSnapshotState) obj2;
                                                NeverEqualPolicy neverEqualPolicy3 = derivedSnapshotState2.policy;
                                                if (neverEqualPolicy3 == null) {
                                                    neverEqualPolicy3 = neverEqualPolicy;
                                                }
                                                if (!neverEqualPolicy3.equivalent(derivedSnapshotState2.getCurrentRecord().result, mutableScatterMap.get(derivedSnapshotState2))) {
                                                    break;
                                                }
                                            } else {
                                                i4 = i18;
                                                j = j4;
                                            }
                                            j4 = j >> i15;
                                            i18 = i4 + 1;
                                        }
                                        if (i17 != i15) {
                                            break;
                                        }
                                        if (i16 == length) {
                                            break;
                                        }
                                        i16++;
                                        z3 = z;
                                        recomposeScopeImpl2 = recomposeScopeImpl;
                                        i15 = 8;
                                    }
                                }
                            } else {
                                z = z3;
                                recomposeScopeImpl = recomposeScopeImpl2;
                                i2 = i9;
                                i3 = i10;
                            }
                            z2 = false;
                        }
                    } else {
                        z = z3;
                        recomposeScopeImpl = recomposeScopeImpl2;
                    }
                    if (z2) {
                        this.reader.reposition(i13);
                        int i19 = this.reader.currentGroup;
                        recordUpsAndDowns(i12, i19, i5);
                        int iParent = this.reader.parent(i19);
                        while (iParent != i5 && !this.reader.isNode(iParent)) {
                            iParent = this.reader.parent(iParent);
                        }
                        int iUpdatedNodeCount = this.reader.isNode(iParent) ? 0 : i;
                        if (iParent != i19) {
                            int iUpdatedNodeCount2 = (updatedNodeCount(iParent) - this.reader.nodeCount(i19)) + iUpdatedNodeCount;
                            while (iUpdatedNodeCount < iUpdatedNodeCount2 && iParent != i13) {
                                iParent++;
                                while (iParent < i13) {
                                    SlotReader slotReader2 = this.reader;
                                    int i20 = slotReader2.groups[(iParent * 5) + 3] + iParent;
                                    if (i13 >= i20) {
                                        iUpdatedNodeCount += slotReader2.isNode(iParent) ? z6 ? 1 : 0 : updatedNodeCount(iParent);
                                        iParent = i20;
                                    }
                                }
                                break;
                            }
                        }
                        this.nodeIndex = iUpdatedNodeCount;
                        this.rGroupIndex = rGroupIndexOf(i19);
                        int iParent2 = this.reader.parent(i19);
                        long jRotateLeft2 = 0;
                        int i21 = 3;
                        int i22 = 0;
                        while (iParent2 >= 0) {
                            if (iParent2 == i5) {
                                jRotateLeft = Long.rotateLeft(j3, i22);
                            } else {
                                SlotReader slotReader3 = this.reader;
                                boolean zHasObjectKey = slotReader3.hasObjectKey(iParent2);
                                int[] iArr = slotReader3.groups;
                                if (zHasObjectKey) {
                                    Object objObjectKey = slotReader3.objectKey(iParent2, iArr);
                                    iHashCode = objObjectKey != null ? objObjectKey instanceof Enum ? ((Enum) objObjectKey).ordinal() : objObjectKey.hashCode() : 0;
                                } else {
                                    int iGroupKey = slotReader3.groupKey(iParent2);
                                    iHashCode = (iGroupKey != 207 || (objAux = slotReader3.aux(iParent2, iArr)) == null || objAux.equals(Composer.Companion.Empty)) ? iGroupKey : objAux.hashCode();
                                }
                                if (iHashCode == 126665345) {
                                    jRotateLeft = Long.rotateLeft(iHashCode, i22);
                                } else {
                                    jRotateLeft2 = (jRotateLeft2 ^ Long.rotateLeft(iHashCode, i21)) ^ Long.rotateLeft(this.reader.hasObjectKey(iParent2) ? 0 : rGroupIndexOf(iParent2), i22);
                                    i21 = (i21 + 6) % 64;
                                    i22 = (i22 + 6) % 64;
                                    iParent2 = this.reader.parent(iParent2);
                                }
                            }
                            jRotateLeft2 ^= jRotateLeft;
                            break;
                        }
                        this.compositeKeyHashCode = jRotateLeft2;
                        this.providerCache = null;
                        Function2 function2 = recomposeScopeImpl.block;
                        if (function2 == null) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Invalid restart scope");
                            return;
                        }
                        function2.invoke(this, Integer.valueOf(z6 ? 1 : 0));
                        this.providerCache = null;
                        SlotReader slotReader4 = this.reader;
                        int i23 = slotReader4.groups[i14] + i5;
                        int i24 = slotReader4.currentGroup;
                        if (i24 < i5 || i24 > i23) {
                            ComposerKt.composeImmediateRuntimeError("Index " + i5 + " is not a parent of " + i24);
                        }
                        slotReader4.parent = i5;
                        slotReader4.currentEnd = i23;
                        slotReader4.currentSlot = 0;
                        slotReader4.currentSlotEnd = 0;
                        i12 = i19;
                        j2 = j3;
                        z5 = z6 ? 1 : 0;
                    } else {
                        RecomposeScopeImpl recomposeScopeImpl3 = recomposeScopeImpl;
                        ArrayList arrayList4 = this.invalidateStack;
                        arrayList4.add(recomposeScopeImpl3);
                        this.observerHolder.current();
                        CompositionImpl compositionImpl = recomposeScopeImpl3.owner;
                        if (compositionImpl == null || (mutableObjectIntMap = recomposeScopeImpl3.trackedInstances) == null) {
                            arrayList = arrayList4;
                            j2 = j3;
                        } else {
                            recomposeScopeImpl3.setRereading(z6);
                            try {
                                Object[] objArr2 = mutableObjectIntMap.keys;
                                int[] iArr2 = mutableObjectIntMap.values;
                                long[] jArr2 = mutableObjectIntMap.metadata;
                                int length2 = jArr2.length - 2;
                                if (length2 >= 0) {
                                    int i25 = 0;
                                    while (true) {
                                        long j5 = jArr2[i25];
                                        j2 = j3;
                                        long[] jArr3 = jArr2;
                                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i26 = 8 - ((~(i25 - length2)) >>> 31);
                                            int i27 = 0;
                                            while (i27 < i26) {
                                                if ((j5 & 255) < 128) {
                                                    int i28 = (i25 << 3) + i27;
                                                    arrayList2 = arrayList4;
                                                    Object obj3 = objArr2[i28];
                                                    int i29 = iArr2[i28];
                                                    compositionImpl.recordReadOf(obj3);
                                                } else {
                                                    arrayList2 = arrayList4;
                                                }
                                                j5 >>= 8;
                                                i27++;
                                                arrayList4 = arrayList2;
                                            }
                                            arrayList = arrayList4;
                                            if (i26 != 8) {
                                                break;
                                            }
                                        } else {
                                            arrayList = arrayList4;
                                        }
                                        if (i25 == length2) {
                                            break;
                                        }
                                        i25++;
                                        jArr2 = jArr3;
                                        j3 = j2;
                                        arrayList4 = arrayList;
                                    }
                                } else {
                                    arrayList = arrayList4;
                                    j2 = j3;
                                }
                                recomposeScopeImpl3.setRereading(false);
                            } catch (Throwable th) {
                                recomposeScopeImpl3.setRereading(false);
                                throw th;
                            }
                        }
                        Stack.m388popimpl(arrayList);
                    }
                    iFindLocation = Stack.findLocation(this.reader.currentGroup, arrayList3);
                    if (iFindLocation < 0) {
                        iFindLocation = -(iFindLocation + 1);
                    }
                    if (iFindLocation < arrayList3.size()) {
                        Invalidation invalidation2 = (Invalidation) arrayList3.get(iFindLocation);
                        invalidation = invalidation2.location < i7 ? invalidation2 : null;
                    }
                    i6 = i14;
                    i8 = i;
                    i9 = i2;
                    i10 = i3;
                    z3 = z;
                    j3 = j2;
                    z4 = true;
                }
                i2 = i9;
                i3 = i10;
                z2 = z6 ? 1 : 0;
                if (z2) {
                }
                iFindLocation = Stack.findLocation(this.reader.currentGroup, arrayList3);
                if (iFindLocation < 0) {
                }
                if (iFindLocation < arrayList3.size()) {
                }
                i6 = i14;
                i8 = i;
                i9 = i2;
                i10 = i3;
                z3 = z;
                j3 = j2;
                z4 = true;
            }
            z = z3;
            recomposeScopeImpl = recomposeScopeImpl2;
            i = i8;
            i2 = i9;
            i3 = i10;
            z2 = z6 ? 1 : 0;
            if (z2) {
            }
            iFindLocation = Stack.findLocation(this.reader.currentGroup, arrayList3);
            if (iFindLocation < 0) {
            }
            if (iFindLocation < arrayList3.size()) {
            }
            i6 = i14;
            i8 = i;
            i9 = i2;
            i10 = i3;
            z3 = z;
            j3 = j2;
            z4 = true;
        }
        boolean z7 = z3;
        int i30 = i8;
        long j6 = j3;
        int i31 = i9;
        int i32 = i10;
        if (z5) {
            recordUpsAndDowns(i12, i5, i5);
            this.reader.skipToGroupEnd();
            int iUpdatedNodeCount3 = updatedNodeCount(i5);
            this.nodeIndex = i30 + iUpdatedNodeCount3;
            this.groupNodeCount = i31 + iUpdatedNodeCount3;
            this.rGroupIndex = i32;
        } else {
            skipReaderToGroupEnd();
        }
        this.compositeKeyHashCode = j6;
        this.isComposing = z7;
    }

    public final void recordDelete() {
        int i;
        reportFreeMovableContent(this.reader.currentGroup);
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        composerChangeListWriter.realizeOperationLocation(false);
        IntStack intStack = composerChangeListWriter.startedGroups;
        GapComposer gapComposer = composerChangeListWriter.composer;
        SlotReader slotReader = gapComposer.reader;
        if (slotReader.groupsSize > 0 && intStack.peekOr(-2) != (i = slotReader.parent)) {
            if (!composerChangeListWriter.startedGroup && composerChangeListWriter.implicitRootStart) {
                composerChangeListWriter.realizeOperationLocation(false);
                composerChangeListWriter.changeList.operations.pushOp(Operation.EnsureRootGroupStarted.INSTANCE);
                composerChangeListWriter.startedGroup = true;
            }
            if (i > 0) {
                GapAnchor gapAnchorAnchor = slotReader.anchor(i);
                intStack.push(i);
                composerChangeListWriter.realizeOperationLocation(false);
                Operations operations = composerChangeListWriter.changeList.operations;
                operations.pushOp(Operation.EnsureGroupStarted.INSTANCE);
                SizeKt.m873setObjectsGr0YRc(operations, 0, gapAnchorAnchor);
                composerChangeListWriter.startedGroup = true;
            }
        }
        composerChangeListWriter.changeList.operations.pushOp(Operation.RemoveCurrentGroup.INSTANCE);
        int i2 = composerChangeListWriter.writersReaderDelta;
        SlotReader slotReader2 = gapComposer.reader;
        composerChangeListWriter.writersReaderDelta = slotReader2.groups[(slotReader2.currentGroup * 5) + 3] + i2;
    }

    public final void recordProviderUpdate(PersistentCompositionLocalHashMap persistentCompositionLocalHashMap) {
        MutableIntObjectMap mutableIntObjectMap = this.providerUpdates;
        if (mutableIntObjectMap == null) {
            mutableIntObjectMap = new MutableIntObjectMap();
            this.providerUpdates = mutableIntObjectMap;
        }
        mutableIntObjectMap.set(this.reader.currentGroup, persistentCompositionLocalHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void recordUpsAndDowns(int i, int i2, int i3) {
        SlotReader slotReader = this.reader;
        if (i != i2) {
            if (i != i3 && i2 != i3) {
                if (slotReader.parent(i) == i2) {
                    i3 = i2;
                } else if (slotReader.parent(i2) == i) {
                    i3 = i;
                } else if (slotReader.parent(i) == slotReader.parent(i2)) {
                    i3 = slotReader.parent(i);
                } else {
                    int iParent = i;
                    int i4 = 0;
                    while (iParent > 0 && iParent != i3) {
                        iParent = slotReader.parent(iParent);
                        i4++;
                    }
                    int iParent2 = i2;
                    int i5 = 0;
                    while (iParent2 > 0 && iParent2 != i3) {
                        iParent2 = slotReader.parent(iParent2);
                        i5++;
                    }
                    int i6 = i4 - i5;
                    int iParent3 = i;
                    for (int i7 = 0; i7 < i6; i7++) {
                        iParent3 = slotReader.parent(iParent3);
                    }
                    int i8 = i5 - i4;
                    int iParent4 = i2;
                    for (int i9 = 0; i9 < i8; i9++) {
                        iParent4 = slotReader.parent(iParent4);
                    }
                    i3 = iParent3;
                    for (int iParent5 = iParent4; i3 != iParent5; iParent5 = slotReader.parent(iParent5)) {
                        i3 = slotReader.parent(i3);
                    }
                }
            }
        }
        while (i > 0 && i != i3) {
            if (slotReader.isNode(i)) {
                this.changeListWriter.moveUp();
            }
            i = slotReader.parent(i);
        }
        doRecordDownsFor(i2, i3);
    }

    public final Object rememberedValue() {
        boolean z = this.inserting;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        if (!z) {
            Object next = this.reader.next();
            if (!this.reusing || (next instanceof ReusableGapRememberObserverHolder)) {
                return next instanceof RememberObserverHolder ? ((RememberObserverHolder) next).getWrapped() : next;
            }
        } else if (this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
            return neverEqualPolicy;
        }
        return neverEqualPolicy;
    }

    public final void reportFreeMovableContent(int i) {
        boolean zIsNode = this.reader.isNode(i);
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        if (zIsNode) {
            composerChangeListWriter.realizeNodeMovementOperations();
            Object objNode = this.reader.node(i);
            composerChangeListWriter.realizeNodeMovementOperations();
            composerChangeListWriter.pendingDownNodes.add(objNode);
        }
        reportFreeMovableContent$reportGroup(this, i, zIsNode, 0);
        composerChangeListWriter.realizeNodeMovementOperations();
        if (zIsNode) {
            composerChangeListWriter.moveUp();
        }
    }

    public final boolean shouldExecute(int i, boolean z) {
        RecomposeScopeImpl currentRecomposeScope$runtime;
        if ((i & 1) == 0 && (this.inserting || this.reusing)) {
            ShouldPauseCallback shouldPauseCallback = this.shouldPauseCallback;
            if (shouldPauseCallback == null || (currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime()) == null || !shouldPauseCallback.shouldPause() || (currentRecomposeScope$runtime.flags & 512) != 0) {
                return true;
            }
            currentRecomposeScope$runtime.setUsed();
            boolean z2 = this.reusing;
            int i2 = currentRecomposeScope$runtime.flags;
            currentRecomposeScope$runtime.flags = (z2 ? i2 | 128 : i2 & (-129)) | 256;
            Operations operations = this.changeListWriter.changeList.operations;
            operations.pushOp(Operation.RememberPausingScope.INSTANCE);
            SizeKt.m873setObjectsGr0YRc(operations, 0, currentRecomposeScope$runtime);
            this.parentContext.reportPausedScope$runtime(currentRecomposeScope$runtime);
            return false;
        }
        if (!z && getSkipping()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void skipCurrentGroup() {
        long jRotateLeft;
        if (this.invalidations.isEmpty()) {
            this.groupNodeCount = this.reader.skipGroup() + this.groupNodeCount;
            return;
        }
        SlotReader slotReader = this.reader;
        int groupKey = slotReader.getGroupKey();
        int[] iArr = slotReader.groups;
        int i = slotReader.currentGroup;
        Object objObjectKey = i < slotReader.currentEnd ? slotReader.objectKey(i, iArr) : null;
        Object groupAux = slotReader.getGroupAux();
        int i2 = this.rGroupIndex;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        if (objObjectKey != null) {
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.compositeKeyHashCode, 3) ^ (objObjectKey instanceof Enum ? ((Enum) objObjectKey).ordinal() : objObjectKey.hashCode()), 3);
        } else {
            if (groupAux != null && groupKey == 207 && !groupAux.equals(neverEqualPolicy)) {
                this.compositeKeyHashCode = Long.rotateLeft(Long.rotateLeft(this.compositeKeyHashCode, 3) ^ groupAux.hashCode(), 3) ^ i2;
                startReaderGroup(null, (iArr[(slotReader.currentGroup * 5) + 1] & 1073741824) != 0);
                recomposeToGroupEnd();
                slotReader.endGroup();
                if (objObjectKey == null) {
                    if (objObjectKey instanceof Enum) {
                        this.compositeKeyHashCode = Long.rotateRight(Long.rotateRight(this.compositeKeyHashCode, 3) ^ ((Enum) objObjectKey).ordinal(), 3);
                        return;
                    } else {
                        this.compositeKeyHashCode = Long.rotateRight(Long.rotateRight(this.compositeKeyHashCode, 3) ^ objObjectKey.hashCode(), 3);
                        return;
                    }
                }
                if (groupAux == null || groupKey != 207 || groupAux.equals(neverEqualPolicy)) {
                    this.compositeKeyHashCode = Long.rotateRight(groupKey ^ Long.rotateRight(this.compositeKeyHashCode ^ i2, 3), 3);
                    return;
                } else {
                    this.compositeKeyHashCode = Long.rotateRight(Long.rotateRight(this.compositeKeyHashCode ^ i2, 3) ^ groupAux.hashCode(), 3);
                    return;
                }
            }
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.compositeKeyHashCode, 3) ^ groupKey, 3) ^ i2;
        }
        this.compositeKeyHashCode = jRotateLeft;
        startReaderGroup(null, (iArr[(slotReader.currentGroup * 5) + 1] & 1073741824) != 0);
        recomposeToGroupEnd();
        slotReader.endGroup();
        if (objObjectKey == null) {
        }
    }

    public final void skipReaderToGroupEnd() {
        SlotReader slotReader = this.reader;
        int i = slotReader.parent;
        this.groupNodeCount = i >= 0 ? slotReader.groups[(i * 5) + 1] & 67108863 : 0;
        slotReader.skipToGroupEnd();
    }

    public final void skipToGroupEnd() {
        if (this.groupNodeCount != 0) {
            ComposerKt.composeImmediateRuntimeError("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.inserting) {
            return;
        }
        RecomposeScopeImpl currentRecomposeScope$runtime = getCurrentRecomposeScope$runtime();
        if (currentRecomposeScope$runtime != null) {
            int i = currentRecomposeScope$runtime.flags;
            if ((i & 128) == 0) {
                currentRecomposeScope$runtime.flags = i | 16;
            }
        }
        if (this.invalidations.isEmpty()) {
            skipReaderToGroupEnd();
        } else {
            recomposeToGroupEnd();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d1  */
    /* renamed from: start-AzEfcrM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m384startAzEfcrM(int i, int i2, Object obj, Object obj2) {
        long jRotateLeft;
        boolean z;
        GapPending gapPending;
        int i3;
        int i4;
        Object[] objArr;
        Object[] objArr2;
        int i5;
        int i6;
        int i7;
        boolean z2;
        int i8;
        Object obj3 = obj;
        if (this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
        }
        int i9 = this.rGroupIndex;
        Object obj4 = Composer.Companion.Empty;
        if (obj3 != null) {
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.compositeKeyHashCode, 3) ^ (obj3 instanceof Enum ? ((Enum) obj3).ordinal() : obj3.hashCode()), 3);
        } else {
            if (obj2 != null && i == 207 && !obj2.equals(obj4)) {
                this.compositeKeyHashCode = Long.rotateLeft(Long.rotateLeft(this.compositeKeyHashCode, 3) ^ obj2.hashCode(), 3) ^ i9;
                if (obj3 != null || (i == 201 && obj3.equals(ComposerKt.provider))) {
                    this.rGroupIndex++;
                }
                boolean z3 = i2 == 0;
                if (!this.inserting) {
                    this.reader.emptyCount++;
                    SlotWriter slotWriter = this.writer;
                    int i10 = slotWriter.currentGroup;
                    if (z3) {
                        slotWriter.startGroup(i, obj4, true, obj4);
                    } else if (obj2 != null) {
                        if (obj3 == null) {
                            obj3 = obj4;
                        }
                        slotWriter.startGroup(i, obj3, false, obj2);
                    } else {
                        if (obj3 == null) {
                            obj3 = obj4;
                        }
                        slotWriter.startGroup(i, obj3, false, obj4);
                    }
                    GapPending gapPending2 = this.pending;
                    if (gapPending2 != null) {
                        int i11 = (-2) - i10;
                        KeyInfo keyInfo = new KeyInfo(-1, i, i11, -1);
                        gapPending2.groupInfos.set(i11, new GroupInfo(-1, this.nodeIndex - gapPending2.startIndex, 0));
                        gapPending2.usedKeys.add(keyInfo);
                    }
                    enterGroup(z3, null);
                    return;
                }
                boolean z4 = i2 == 1 && this.reusing;
                if (this.pending == null) {
                    int groupKey = this.reader.getGroupKey();
                    if (!z4 && groupKey == i) {
                        SlotReader slotReader = this.reader;
                        int i12 = slotReader.currentGroup;
                        if (Intrinsics.areEqual(obj3, i12 < slotReader.currentEnd ? slotReader.objectKey(i12, slotReader.groups) : null)) {
                            startReaderGroup(obj2, z3);
                            z = z4;
                        }
                    }
                    SlotReader slotReader2 = this.reader;
                    int[] iArr = slotReader2.groups;
                    ArrayList arrayList = new ArrayList();
                    if (slotReader2.emptyCount <= 0) {
                        int i13 = slotReader2.currentGroup;
                        while (i13 < slotReader2.currentEnd) {
                            int i14 = i13 * 5;
                            int i15 = iArr[i14];
                            Object objObjectKey = slotReader2.objectKey(i13, iArr);
                            int i16 = iArr[i14 + 1];
                            if ((i16 & 1073741824) != 0) {
                                z2 = z4;
                                i8 = 1;
                            } else {
                                z2 = z4;
                                i8 = i16 & 67108863;
                            }
                            arrayList.add(new KeyInfo(objObjectKey, i15, i13, i8));
                            i13 += iArr[i14 + 3];
                            z4 = z2;
                        }
                    }
                    z = z4;
                    this.pending = new GapPending(this.nodeIndex, arrayList);
                } else {
                    z = z4;
                }
                GapPending gapPending3 = this.pending;
                if (gapPending3 != null) {
                    ArrayList arrayList2 = gapPending3.usedKeys;
                    MutableIntObjectMap mutableIntObjectMap = gapPending3.groupInfos;
                    int i17 = gapPending3.startIndex;
                    Object joinedKey = obj3 != null ? new JoinedKey(Integer.valueOf(i), obj3) : Integer.valueOf(i);
                    MutableScatterMap mutableScatterMap = ((MultiValueMap) gapPending3.keyMap$delegate.getValue()).map;
                    Object obj5 = mutableScatterMap.get(joinedKey);
                    if (obj5 == null) {
                        obj5 = null;
                    } else if (obj5 instanceof MutableObjectList) {
                        MutableObjectList mutableObjectList = (MutableObjectList) obj5;
                        Object objRemoveAt = mutableObjectList.removeAt(0);
                        if (mutableObjectList.isEmpty()) {
                            mutableScatterMap.remove(joinedKey);
                        }
                        if (mutableObjectList._size == 1) {
                            mutableScatterMap.set(joinedKey, mutableObjectList.first());
                        }
                        obj5 = objRemoveAt;
                    } else {
                        mutableScatterMap.remove(joinedKey);
                    }
                    KeyInfo keyInfo2 = (KeyInfo) obj5;
                    if (z || keyInfo2 == null) {
                        this.reader.emptyCount++;
                        this.inserting = true;
                        this.providerCache = null;
                        if (this.writer.closed) {
                            SlotWriter slotWriterOpenWriter = this.insertTable.openWriter();
                            this.writer = slotWriterOpenWriter;
                            slotWriterOpenWriter.skipToGroupEnd();
                            this.writerHasAProvider = false;
                            this.providerCache = null;
                        }
                        this.writer.beginInsert();
                        SlotWriter slotWriter2 = this.writer;
                        int i18 = slotWriter2.currentGroup;
                        if (z3) {
                            slotWriter2.startGroup(i, obj4, true, obj4);
                            i3 = 0;
                        } else if (obj2 != null) {
                            if (obj != null) {
                                obj4 = obj;
                            }
                            i3 = 0;
                            slotWriter2.startGroup(i, obj4, false, obj2);
                        } else {
                            i3 = 0;
                            slotWriter2.startGroup(i, obj == null ? obj4 : obj, false, obj4);
                        }
                        this.insertAnchor = this.writer.anchor(i18);
                        int i19 = (-2) - i18;
                        KeyInfo keyInfo3 = new KeyInfo(-1, i, i19, -1);
                        mutableIntObjectMap.set(i19, new GroupInfo(-1, this.nodeIndex - i17, i3));
                        arrayList2.add(keyInfo3);
                        gapPending = new GapPending(z3 ? i3 : this.nodeIndex, new ArrayList());
                    } else {
                        int i20 = keyInfo2.location;
                        arrayList2.add(keyInfo2);
                        GroupInfo groupInfo = (GroupInfo) mutableIntObjectMap.get(i20);
                        this.nodeIndex = (groupInfo != null ? groupInfo.nodeIndex : -1) + i17;
                        GroupInfo groupInfo2 = (GroupInfo) mutableIntObjectMap.get(i20);
                        int i21 = groupInfo2 != null ? groupInfo2.slotIndex : -1;
                        int i22 = gapPending3.groupIndex;
                        int i23 = i21 - i22;
                        int i24 = 8;
                        if (i21 > i22) {
                            Object[] objArr3 = mutableIntObjectMap.values;
                            long[] jArr = mutableIntObjectMap.metadata;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i25 = 0;
                                while (true) {
                                    long j = jArr[i25];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i26 = 8 - ((~(i25 - length)) >>> 31);
                                        int i27 = 0;
                                        while (i27 < i26) {
                                            if ((j & 255) < 128) {
                                                i7 = i24;
                                                GroupInfo groupInfo3 = (GroupInfo) objArr3[(i25 << 3) + i27];
                                                i6 = i23;
                                                int i28 = groupInfo3.slotIndex;
                                                if (i28 == i21) {
                                                    groupInfo3.slotIndex = i22;
                                                } else if (i22 <= i28 && i28 < i21) {
                                                    groupInfo3.slotIndex = i28 + 1;
                                                }
                                            } else {
                                                i6 = i23;
                                                i7 = i24;
                                            }
                                            j >>= i7;
                                            i27++;
                                            i23 = i6;
                                            i24 = i7;
                                        }
                                        i4 = i23;
                                        if (i26 != i24) {
                                            break;
                                        }
                                    } else {
                                        i4 = i23;
                                    }
                                    if (i25 == length) {
                                        break;
                                    }
                                    i25++;
                                    i23 = i4;
                                    i24 = 8;
                                }
                            } else {
                                i4 = i23;
                            }
                        } else {
                            i4 = i23;
                            if (i22 > i21) {
                                Object[] objArr4 = mutableIntObjectMap.values;
                                long[] jArr2 = mutableIntObjectMap.metadata;
                                int length2 = jArr2.length - 2;
                                if (length2 >= 0) {
                                    int i29 = 0;
                                    while (true) {
                                        long j2 = jArr2[i29];
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i30 = 8 - ((~(i29 - length2)) >>> 31);
                                            int i31 = 0;
                                            while (i31 < i30) {
                                                if ((j2 & 255) >= 128) {
                                                    objArr2 = objArr4;
                                                } else {
                                                    GroupInfo groupInfo4 = (GroupInfo) objArr4[(i29 << 3) + i31];
                                                    int i32 = groupInfo4.slotIndex;
                                                    if (i32 == i21) {
                                                        groupInfo4.slotIndex = i22;
                                                        objArr2 = objArr4;
                                                    } else {
                                                        objArr2 = objArr4;
                                                        if (i21 + 1 <= i32 && i32 < i22) {
                                                            groupInfo4.slotIndex = i32 - 1;
                                                        }
                                                    }
                                                }
                                                j2 >>= 8;
                                                i31++;
                                                objArr4 = objArr2;
                                            }
                                            objArr = objArr4;
                                            if (i30 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr4;
                                        }
                                        if (i29 == length2) {
                                            break;
                                        }
                                        i29++;
                                        objArr4 = objArr;
                                    }
                                }
                            }
                        }
                        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
                        int i33 = composerChangeListWriter.writersReaderDelta;
                        GapComposer gapComposer = composerChangeListWriter.composer;
                        composerChangeListWriter.writersReaderDelta = (i20 - gapComposer.reader.currentGroup) + i33;
                        this.reader.reposition(i20);
                        if (i4 > 0) {
                            composerChangeListWriter.realizeOperationLocation(false);
                            IntStack intStack = composerChangeListWriter.startedGroups;
                            SlotReader slotReader3 = gapComposer.reader;
                            if (slotReader3.groupsSize > 0 && intStack.peekOr(-2) != (i5 = slotReader3.parent)) {
                                if (!composerChangeListWriter.startedGroup && composerChangeListWriter.implicitRootStart) {
                                    composerChangeListWriter.realizeOperationLocation(false);
                                    composerChangeListWriter.changeList.operations.pushOp(Operation.EnsureRootGroupStarted.INSTANCE);
                                    composerChangeListWriter.startedGroup = true;
                                }
                                if (i5 > 0) {
                                    GapAnchor gapAnchorAnchor = slotReader3.anchor(i5);
                                    intStack.push(i5);
                                    composerChangeListWriter.realizeOperationLocation(false);
                                    Operations operations = composerChangeListWriter.changeList.operations;
                                    operations.pushOp(Operation.EnsureGroupStarted.INSTANCE);
                                    SizeKt.m873setObjectsGr0YRc(operations, 0, gapAnchorAnchor);
                                    composerChangeListWriter.startedGroup = true;
                                }
                            }
                            Operations operations2 = composerChangeListWriter.changeList.operations;
                            operations2.pushOp(Operation.MoveCurrentGroup.INSTANCE);
                            operations2.intArgs[operations2.intArgsSize - operations2.opCodes[operations2.opCodesSize - 1].ints] = i4;
                        }
                        startReaderGroup(obj2, z3);
                        gapPending = null;
                    }
                } else {
                    gapPending = null;
                }
                enterGroup(z3, gapPending);
                return;
            }
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.compositeKeyHashCode, 3) ^ i, 3) ^ i9;
        }
        this.compositeKeyHashCode = jRotateLeft;
        if (obj3 != null) {
            this.rGroupIndex++;
        }
        if (i2 == 0) {
        }
        if (!this.inserting) {
        }
    }

    public final void startDefaults() {
        m384startAzEfcrM(-127, 0, null, null);
    }

    public final void startGroup(int i, OpaqueKey opaqueKey) {
        m384startAzEfcrM(i, 0, opaqueKey, null);
    }

    public final void startMovableGroup(int i, Object obj) {
        m384startAzEfcrM(i, 0, obj, null);
    }

    public final void startReaderGroup(Object obj, boolean z) {
        if (z) {
            SlotReader slotReader = this.reader;
            if (slotReader.emptyCount <= 0) {
                if ((slotReader.groups[(slotReader.currentGroup * 5) + 1] & 1073741824) == 0) {
                    PreconditionsKt.throwIllegalArgumentException("Expected a node group");
                }
                slotReader.startGroup();
                return;
            }
            return;
        }
        if (obj != null && this.reader.getGroupAux() != obj) {
            ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
            composerChangeListWriter.getClass();
            composerChangeListWriter.realizeOperationLocation(false);
            Operations operations = composerChangeListWriter.changeList.operations;
            operations.pushOp(Operation.UpdateAuxData.INSTANCE);
            SizeKt.m873setObjectsGr0YRc(operations, 0, obj);
        }
        this.reader.startGroup();
    }

    public final void startReplaceGroup(int i) {
        int i2;
        int i3;
        if (this.pending != null) {
            m384startAzEfcrM(i, 0, null, null);
            return;
        }
        if (this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
        }
        this.compositeKeyHashCode = Long.rotateLeft(Long.rotateLeft(this.compositeKeyHashCode, 3) ^ i, 3) ^ this.rGroupIndex;
        this.rGroupIndex++;
        SlotReader slotReader = this.reader;
        boolean z = this.inserting;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        if (z) {
            slotReader.emptyCount++;
            this.writer.startGroup(i, neverEqualPolicy, false, neverEqualPolicy);
            enterGroup(false, null);
            return;
        }
        if (slotReader.getGroupKey() == i && ((i3 = slotReader.currentGroup) >= slotReader.currentEnd || (slotReader.groups[(i3 * 5) + 1] & 536870912) == 0)) {
            slotReader.startGroup();
            enterGroup(false, null);
            return;
        }
        if (slotReader.emptyCount <= 0 && (i2 = slotReader.currentGroup) != slotReader.currentEnd) {
            int i4 = this.nodeIndex;
            recordDelete();
            this.changeListWriter.removeNode(i4, slotReader.skipGroup());
            Stack.removeRange(i2, slotReader.currentGroup, this.invalidations);
        }
        slotReader.emptyCount++;
        this.inserting = true;
        this.providerCache = null;
        if (this.writer.closed) {
            SlotWriter slotWriterOpenWriter = this.insertTable.openWriter();
            this.writer = slotWriterOpenWriter;
            slotWriterOpenWriter.skipToGroupEnd();
            this.writerHasAProvider = false;
            this.providerCache = null;
        }
        SlotWriter slotWriter = this.writer;
        slotWriter.beginInsert();
        int i5 = slotWriter.currentGroup;
        slotWriter.startGroup(i, neverEqualPolicy, false, neverEqualPolicy);
        this.insertAnchor = slotWriter.anchor(i5);
        enterGroup(false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Composer startRestartGroup(int i) {
        RecomposeScopeImpl recomposeScopeImpl;
        boolean z;
        startReplaceGroup(i);
        boolean z2 = this.inserting;
        DrawResult drawResult = this.observerHolder;
        ArrayList arrayList = this.invalidateStack;
        CompositionImpl compositionImpl = this.composition;
        if (z2) {
            RecomposeScopeImpl recomposeScopeImpl2 = new RecomposeScopeImpl(compositionImpl);
            arrayList.add(recomposeScopeImpl2);
            updateValue(recomposeScopeImpl2);
            recomposeScopeImpl2.currentToken = this.compositionToken;
            recomposeScopeImpl2.flags &= -17;
            drawResult.current();
            return this;
        }
        int i2 = this.reader.parent;
        ArrayList arrayList2 = this.invalidations;
        int iFindLocation = Stack.findLocation(i2, arrayList2);
        Invalidation invalidation = iFindLocation >= 0 ? (Invalidation) arrayList2.remove(iFindLocation) : null;
        Object next = this.reader.next();
        if (Intrinsics.areEqual(next, Composer.Companion.Empty)) {
            recomposeScopeImpl = new RecomposeScopeImpl(compositionImpl);
            updateValue(recomposeScopeImpl);
        } else {
            next.getClass();
            recomposeScopeImpl = (RecomposeScopeImpl) next;
        }
        if (invalidation == null) {
            int i3 = recomposeScopeImpl.flags;
            boolean z3 = (i3 & 64) != 0;
            if (z3) {
                recomposeScopeImpl.flags = i3 & (-65);
            }
            z = z3;
        }
        int i4 = recomposeScopeImpl.flags;
        recomposeScopeImpl.flags = z ? i4 | 8 : i4 & (-9);
        arrayList.add(recomposeScopeImpl);
        recomposeScopeImpl.currentToken = this.compositionToken;
        recomposeScopeImpl.flags &= -17;
        drawResult.current();
        int i5 = recomposeScopeImpl.flags;
        if ((i5 & 256) != 0) {
            recomposeScopeImpl.flags = (i5 & (-257)) | 512;
            Operations operations = this.changeListWriter.changeList.operations;
            operations.pushOp(Operation.StartResumingScope.INSTANCE);
            SizeKt.m873setObjectsGr0YRc(operations, 0, recomposeScopeImpl);
            if (!this.reusing) {
                int i6 = recomposeScopeImpl.flags;
                if ((i6 & 128) != 0) {
                    this.reusing = true;
                    this.reusingGroup = this.reader.parent;
                    recomposeScopeImpl.flags = i6 | 1024;
                }
            }
        }
        return this;
    }

    public final void startReusableGroup(Object obj) {
        if (!this.inserting && this.reader.getGroupKey() == 207 && !Intrinsics.areEqual(this.reader.getGroupAux(), obj) && this.reusingGroup < 0) {
            this.reusingGroup = this.reader.currentGroup;
            this.reusing = true;
        }
        m384startAzEfcrM(207, 0, null, obj);
    }

    public final void startReusableNode() {
        m384startAzEfcrM(ControlFramesKt.MAX_CONTROL_FRAME_PAYLOAD_SIZE, 2, null, null);
        this.nodeExpected = true;
    }

    public final void startRoot() {
        this.rGroupIndex = 0;
        this.reader = this.slotTable.openReader();
        m384startAzEfcrM(100, 0, null, null);
        CompositionContext compositionContext = this.parentContext;
        compositionContext.startComposing$runtime();
        this.parentComposing = true;
        PersistentCompositionLocalHashMap compositionLocalScope$runtime = compositionContext.getCompositionLocalScope$runtime();
        this.providersInvalidStack.push(this.providersInvalid ? 1 : 0);
        this.providersInvalid = changed(compositionLocalScope$runtime);
        this.providerCache = null;
        if (!this.forceRecomposeScopes) {
            this.forceRecomposeScopes = compositionContext.getCollectingParameterInformation$runtime();
        }
        boolean collectingSourceInformation$runtime = this.sourceMarkersEnabled;
        if (!collectingSourceInformation$runtime) {
            collectingSourceInformation$runtime = compositionContext.getCollectingSourceInformation$runtime();
            this.sourceMarkersEnabled = collectingSourceInformation$runtime;
        }
        if (collectingSourceInformation$runtime) {
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionErrorContextKt.LocalCompositionErrorContext;
            staticProvidableCompositionLocal.getClass();
            compositionLocalScope$runtime = compositionLocalScope$runtime.putValue(staticProvidableCompositionLocal, new StaticValueHolder(getErrorContext$runtime()));
        }
        this.rootProvider = compositionLocalScope$runtime;
        Set set = (Set) Stack.read(compositionLocalScope$runtime, InspectionTablesKt.LocalInspectionTables);
        if (set != null) {
            set.add(getCompositionData());
            compositionContext.recordInspectionTable$runtime(set);
        }
        m384startAzEfcrM(Long.hashCode(compositionContext.getCompositeKeyHashCode$runtime()), 0, null, null);
    }

    public final boolean tryImminentInvalidation$runtime(RecomposeScopeImpl recomposeScopeImpl, Object obj) {
        GapAnchor gapAnchor = recomposeScopeImpl.anchor;
        if (gapAnchor == null) {
            return false;
        }
        int iAnchorIndex = this.reader.table.anchorIndex(FileSystemsKt.asGapAnchor(gapAnchor));
        if (!this.isComposing || iAnchorIndex < this.reader.currentGroup) {
            return false;
        }
        ArrayList arrayList = this.invalidations;
        int iFindLocation = Stack.findLocation(iAnchorIndex, arrayList);
        if (iFindLocation < 0) {
            int i = -(iFindLocation + 1);
            if (!(obj instanceof DerivedSnapshotState)) {
                obj = null;
            }
            arrayList.add(i, new Invalidation(recomposeScopeImpl, iAnchorIndex, obj));
            return true;
        }
        Invalidation invalidation = (Invalidation) arrayList.get(iFindLocation);
        if (!(obj instanceof DerivedSnapshotState)) {
            invalidation.instances = null;
            return true;
        }
        Object obj2 = invalidation.instances;
        if (obj2 == null) {
            invalidation.instances = obj;
            return true;
        }
        if (obj2 instanceof MutableScatterSet) {
            ((MutableScatterSet) obj2).add(obj);
            return true;
        }
        MutableScatterSet mutableScatterSet = ScatterSetKt.EmptyScatterSet;
        MutableScatterSet mutableScatterSet2 = new MutableScatterSet(2);
        mutableScatterSet2.plusAssign(obj2);
        mutableScatterSet2.plusAssign(obj);
        invalidation.instances = mutableScatterSet2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
    /* renamed from: updateComposerInvalidations-RY85e9Y$runtime, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m385updateComposerInvalidationsRY85e9Y$runtime(MutableScatterMap mutableScatterMap) {
        ArrayList arrayList = this.invalidations;
        for (int lastIndex = CollectionsKt__IterablesKt.getLastIndex(arrayList); -1 < lastIndex; lastIndex--) {
            Invalidation invalidation = (Invalidation) arrayList.get(lastIndex);
            GapAnchor gapAnchor = invalidation.scope.anchor;
            GapAnchor gapAnchorAsGapAnchor = gapAnchor != null ? FileSystemsKt.asGapAnchor(gapAnchor) : null;
            if (gapAnchorAsGapAnchor == null || !gapAnchorAsGapAnchor.getValid()) {
                arrayList.remove(lastIndex);
            } else {
                int i = invalidation.location;
                int i2 = gapAnchorAsGapAnchor.location;
                if (i != i2) {
                    invalidation.location = i2;
                }
            }
        }
        Object[] objArr = mutableScatterMap.keys;
        Object[] objArr2 = mutableScatterMap.values;
        long[] jArr = mutableScatterMap.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj = objArr[i6];
                            Object obj2 = objArr2[i6];
                            obj.getClass();
                            RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) obj;
                            GapAnchor gapAnchor2 = recomposeScopeImpl.anchor;
                            if (gapAnchor2 != null) {
                                int i7 = FileSystemsKt.asGapAnchor(gapAnchor2).location;
                                if (obj2 == NeverEqualPolicy.INSTANCE$2) {
                                    obj2 = null;
                                }
                                arrayList.add(new Invalidation(recomposeScopeImpl, i7, obj2));
                            }
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 == length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, Stack.InvalidationLocationAscending);
    }

    public final void updateNodeCount(int i, int i2) {
        if (updatedNodeCount(i) != i2) {
            if (i < 0) {
                MutableIntIntMap mutableIntIntMap = this.nodeCountVirtualOverrides;
                if (mutableIntIntMap == null) {
                    mutableIntIntMap = new MutableIntIntMap();
                    this.nodeCountVirtualOverrides = mutableIntIntMap;
                }
                mutableIntIntMap.set(i, i2);
                return;
            }
            int[] iArr = this.nodeCountOverrides;
            if (iArr == null) {
                int i3 = this.reader.groupsSize;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.nodeCountOverrides = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final void updateNodeCountOverrides(int i, int i2) {
        int iUpdatedNodeCount = updatedNodeCount(i);
        if (iUpdatedNodeCount != i2) {
            int i3 = i2 - iUpdatedNodeCount;
            ArrayList arrayList = this.pendingStack;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int iUpdatedNodeCount2 = updatedNodeCount(i) + i3;
                updateNodeCount(i, iUpdatedNodeCount2);
                int i4 = size;
                while (true) {
                    if (-1 < i4) {
                        GapPending gapPending = (GapPending) arrayList.get(i4);
                        if (gapPending != null && gapPending.updateNodeCount(i, iUpdatedNodeCount2)) {
                            size = i4 - 1;
                            break;
                        }
                        i4--;
                    } else {
                        break;
                    }
                }
                SlotReader slotReader = this.reader;
                if (i < 0) {
                    i = slotReader.parent;
                } else if (slotReader.isNode(i)) {
                    return;
                } else {
                    i = this.reader.parent(i);
                }
            }
        }
    }

    public final void updateRememberedValue(Object obj) {
        if (obj instanceof RememberObserver) {
            GapRememberObserverHolder gapRememberObserverHolder = new GapRememberObserverHolder((RememberObserver) obj, this.rGroupIndex - 1);
            if (this.inserting) {
                Operations operations = this.changeListWriter.changeList.operations;
                operations.pushOp(Operation.Remember.INSTANCE);
                SizeKt.m873setObjectsGr0YRc(operations, 0, gapRememberObserverHolder);
            }
            this.abandonSet.add(obj);
            obj = gapRememberObserverHolder;
        }
        updateValue(obj);
    }

    public final void updateValue(Object obj) {
        if (this.inserting) {
            SlotWriter slotWriter = this.writer;
            if (slotWriter.insertCount <= 0 || slotWriter.currentSlot == slotWriter.slotsGapStart) {
                slotWriter.rawUpdate(obj);
                return;
            }
            MutableIntObjectMap mutableIntObjectMap = slotWriter.deferredSlotWrites;
            if (mutableIntObjectMap == null) {
                mutableIntObjectMap = new MutableIntObjectMap();
            }
            slotWriter.deferredSlotWrites = mutableIntObjectMap;
            int i = slotWriter.parent;
            Object mutableObjectList = mutableIntObjectMap.get(i);
            if (mutableObjectList == null) {
                mutableObjectList = new MutableObjectList();
                mutableIntObjectMap.set(i, mutableObjectList);
            }
            ((MutableObjectList) mutableObjectList).add(obj);
            return;
        }
        SlotReader slotReader = this.reader;
        boolean z = slotReader.hadNext;
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        if (!z) {
            GapAnchor gapAnchorAnchor = slotReader.anchor(slotReader.parent);
            Operations operations = composerChangeListWriter.changeList.operations;
            operations.pushOp(Operation.AppendValue.INSTANCE);
            SizeKt.m874setObjectsEsEZvaA(operations, 0, gapAnchorAnchor, 1, obj);
            return;
        }
        int iSlotAnchor = (slotReader.currentSlot - SlotTableKt.slotAnchor(slotReader.parent, slotReader.groups)) - 1;
        if (composerChangeListWriter.composer.reader.parent - composerChangeListWriter.writersReaderDelta >= 0) {
            composerChangeListWriter.realizeOperationLocation(true);
            Operations operations2 = composerChangeListWriter.changeList.operations;
            operations2.pushOp(Operation.UpdateValue.INSTANCE);
            SizeKt.m873setObjectsGr0YRc(operations2, 0, obj);
            operations2.intArgs[operations2.intArgsSize - operations2.opCodes[operations2.opCodesSize - 1].ints] = iSlotAnchor;
            return;
        }
        SlotReader slotReader2 = this.reader;
        GapAnchor gapAnchorAnchor2 = slotReader2.anchor(slotReader2.parent);
        Operations operations3 = composerChangeListWriter.changeList.operations;
        operations3.pushOp(Operation.UpdateValue.INSTANCE$3);
        SizeKt.m874setObjectsEsEZvaA(operations3, 0, obj, 1, gapAnchorAnchor2);
        operations3.intArgs[operations3.intArgsSize - operations3.opCodes[operations3.opCodesSize - 1].ints] = iSlotAnchor;
    }

    public final int updatedNodeCount(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.nodeCountOverrides;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.reader.nodeCount(i) : i2;
        }
        MutableIntIntMap mutableIntIntMap = this.nodeCountVirtualOverrides;
        if (mutableIntIntMap == null || mutableIntIntMap.findKeyIndex(i) < 0) {
            return 0;
        }
        int iFindKeyIndex = mutableIntIntMap.findKeyIndex(i);
        if (iFindKeyIndex >= 0) {
            return mutableIntIntMap.values[iFindKeyIndex];
        }
        PathKt$$ExternalSyntheticBUOutline0.m$1(IntIntPair$$ExternalSyntheticOutline0.m(i, "Cannot find value for key "));
        return 0;
    }

    public final void useNode() {
        if (!this.nodeExpected) {
            ComposerKt.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.nodeExpected = false;
        if (this.inserting) {
            ComposerKt.composeImmediateRuntimeError("useNode() called while inserting");
        }
        SlotReader slotReader = this.reader;
        Object objNode = slotReader.node(slotReader.parent);
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        composerChangeListWriter.realizeNodeMovementOperations();
        composerChangeListWriter.pendingDownNodes.add(objNode);
        if (this.reusing && (objNode instanceof ComposeNodeLifecycleCallback)) {
            composerChangeListWriter.pushPendingUpsAndDowns();
            composerChangeListWriter.changeList.operations.pushOp(Operation.UseCurrentNode.INSTANCE);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class CompositionContextHolder implements RememberObserver {
        public final CompositionContextImpl ref;

        public CompositionContextHolder(CompositionContextImpl compositionContextImpl) {
            this.ref = compositionContextImpl;
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void onAbandoned() {
            this.ref.dispose();
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void onForgotten() {
            this.ref.dispose();
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void onRemembered() {
        }
    }

    public final boolean changed(boolean z) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Boolean) && z == ((Boolean) objNextSlot).booleanValue()) {
            return false;
        }
        updateValue(Boolean.valueOf(z));
        return true;
    }

    public final boolean changed(Object obj) {
        if (Intrinsics.areEqual(nextSlot(), obj)) {
            return false;
        }
        updateValue(obj);
        return true;
    }

    public final boolean changed(long j) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Long) && j == ((Number) objNextSlot).longValue()) {
            return false;
        }
        updateValue(Long.valueOf(j));
        return true;
    }

    public final boolean changed(double d) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Double) && d == ((Number) objNextSlot).doubleValue()) {
            return false;
        }
        updateValue(Double.valueOf(d));
        return true;
    }

    public final boolean changed(int i) {
        Object objNextSlot = nextSlot();
        if ((objNextSlot instanceof Integer) && i == ((Number) objNextSlot).intValue()) {
            return false;
        }
        updateValue(Integer.valueOf(i));
        return true;
    }
}
