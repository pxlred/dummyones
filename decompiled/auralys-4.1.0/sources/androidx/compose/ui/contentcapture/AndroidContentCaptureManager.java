package androidx.compose.ui.contentcapture;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.collection.IntObjectMap;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableScatterMap;
import androidx.compose.material3.ButtonKt$$ExternalSyntheticLambda1;
import androidx.compose.ui.ComposedModifierKt$$ExternalSyntheticLambda0;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.InvertMatrixKt;
import androidx.compose.ui.platform.SemanticsNodeCopy;
import androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.AdjustedSemanticsNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsNodeKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.util.ListUtilsKt;
import androidx.core.app.ActivityCompat$$ExternalSyntheticLambda0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.room.RoomDatabase$closeBarrier$1;
import dagger.hilt.EntryPoints;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class AndroidContentCaptureManager implements DefaultLifecycleObserver, View.OnAttachStateChangeListener {
    public boolean checkingForSemanticsChanges;
    public final ActivityCompat$$ExternalSyntheticLambda0 contentCaptureChangeChecker;
    public ContentCaptureSessionWrapper contentCaptureSession;
    public MutableIntObjectMap currentSemanticsNodes;
    public long currentSemanticsNodesSnapshotTimestampMillis;
    public final RoomDatabase$closeBarrier$1 onContentCaptureSession;
    public final MutableIntObjectMap previousSemanticsNodes;
    public SemanticsNodeCopy previousSemanticsRoot;
    public final AndroidComposeView view;
    public final ArrayList bufferedEvents = new ArrayList();
    public TranslateStatus translateStatus = TranslateStatus.SHOW_ORIGINAL;
    public boolean currentSemanticsNodesInvalidated = true;
    public final BufferedChannel boundsUpdateChannel = EntryPoints.Channel$default(1, 6, null);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class TranslateStatus {
        public static final /* synthetic */ TranslateStatus[] $VALUES;
        public static final TranslateStatus SHOW_ORIGINAL;
        public static final TranslateStatus SHOW_TRANSLATED;

        static {
            TranslateStatus translateStatus = new TranslateStatus("SHOW_ORIGINAL", 0);
            SHOW_ORIGINAL = translateStatus;
            TranslateStatus translateStatus2 = new TranslateStatus("SHOW_TRANSLATED", 1);
            SHOW_TRANSLATED = translateStatus2;
            $VALUES = new TranslateStatus[]{translateStatus, translateStatus2};
        }

        public static TranslateStatus valueOf(String str) {
            return (TranslateStatus) Enum.valueOf(TranslateStatus.class, str);
        }

        public static TranslateStatus[] values() {
            return (TranslateStatus[]) $VALUES.clone();
        }
    }

    public AndroidContentCaptureManager(AndroidComposeView androidComposeView, RoomDatabase$closeBarrier$1 roomDatabase$closeBarrier$1) {
        this.view = androidComposeView;
        this.onContentCaptureSession = roomDatabase$closeBarrier$1;
        new Handler(Looper.getMainLooper());
        MutableIntObjectMap mutableIntObjectMap = IntObjectMapKt.EmptyIntObjectMap;
        mutableIntObjectMap.getClass();
        this.currentSemanticsNodes = mutableIntObjectMap;
        this.previousSemanticsNodes = new MutableIntObjectMap();
        this.previousSemanticsRoot = new SemanticsNodeCopy(androidComposeView.getSemanticsOwner().getUnmergedRootSemanticsNode(), mutableIntObjectMap);
        this.contentCaptureChangeChecker = new ActivityCompat$$ExternalSyntheticLambda0((byte) 5, (Object) this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
    
        if (kotlinx.coroutines.AwaitKt.delay(100, r0) == r4) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052 A[PHI: r1 r8
      0x0052: PHI (r1v2 java.lang.Object) = (r1v13 java.lang.Object), (r1v14 java.lang.Object) binds: [B:19:0x004f, B:16:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r8v3 java.lang.Object) = (r8v11 java.lang.Object), (r8v1 java.lang.Object) binds: [B:19:0x004f, B:16:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v8, types: [kotlinx.coroutines.channels.ChannelIterator] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0085 -> B:13:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object boundsUpdatesEventLoop$ui(ContinuationImpl continuationImpl) throws Throwable {
        AndroidContentCaptureManager$boundsUpdatesEventLoop$1 androidContentCaptureManager$boundsUpdatesEventLoop$1;
        BufferedChannel.BufferedChannelIterator bufferedChannelIterator;
        Object obj;
        if (continuationImpl instanceof AndroidContentCaptureManager$boundsUpdatesEventLoop$1) {
            androidContentCaptureManager$boundsUpdatesEventLoop$1 = (AndroidContentCaptureManager$boundsUpdatesEventLoop$1) continuationImpl;
            int i = androidContentCaptureManager$boundsUpdatesEventLoop$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                androidContentCaptureManager$boundsUpdatesEventLoop$1.label = i - Integer.MIN_VALUE;
            } else {
                androidContentCaptureManager$boundsUpdatesEventLoop$1 = new AndroidContentCaptureManager$boundsUpdatesEventLoop$1(this, continuationImpl);
            }
        }
        Object objHasNext = androidContentCaptureManager$boundsUpdatesEventLoop$1.result;
        int i2 = androidContentCaptureManager$boundsUpdatesEventLoop$1.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objHasNext);
            bufferedChannelIterator = this.boundsUpdateChannel.new BufferedChannelIterator();
            androidContentCaptureManager$boundsUpdatesEventLoop$1.L$0 = bufferedChannelIterator;
            androidContentCaptureManager$boundsUpdatesEventLoop$1.label = 1;
            BufferedChannel.BufferedChannelIterator bufferedChannelIterator2 = bufferedChannelIterator;
            objHasNext = bufferedChannelIterator2.hasNext(androidContentCaptureManager$boundsUpdatesEventLoop$1);
            obj = bufferedChannelIterator2;
            if (objHasNext != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ?? r1 = androidContentCaptureManager$boundsUpdatesEventLoop$1.L$0;
            ResultKt.throwOnFailure(objHasNext);
            BufferedChannel.BufferedChannelIterator bufferedChannelIterator3 = r1;
            bufferedChannelIterator = bufferedChannelIterator3;
            androidContentCaptureManager$boundsUpdatesEventLoop$1.L$0 = bufferedChannelIterator;
            androidContentCaptureManager$boundsUpdatesEventLoop$1.label = 1;
            BufferedChannel.BufferedChannelIterator bufferedChannelIterator22 = bufferedChannelIterator;
            objHasNext = bufferedChannelIterator22.hasNext(androidContentCaptureManager$boundsUpdatesEventLoop$1);
            obj = bufferedChannelIterator22;
            if (objHasNext != coroutineSingletons) {
                if (((Boolean) objHasNext).booleanValue()) {
                    return Unit.INSTANCE;
                }
                BufferedChannel.BufferedChannelIterator bufferedChannelIterator4 = (BufferedChannel.BufferedChannelIterator) obj;
                bufferedChannelIterator4.next();
                if (isEnabled$ui()) {
                    notifyContentCaptureChanges();
                }
                Handler handler = this.view.getHandler();
                if (!this.checkingForSemanticsChanges && handler != null) {
                    this.checkingForSemanticsChanges = true;
                    handler.post(this.contentCaptureChangeChecker);
                }
                androidContentCaptureManager$boundsUpdatesEventLoop$1.L$0 = bufferedChannelIterator4;
                androidContentCaptureManager$boundsUpdatesEventLoop$1.label = 2;
                bufferedChannelIterator3 = bufferedChannelIterator4;
            }
            return coroutineSingletons;
        }
        Object obj2 = androidContentCaptureManager$boundsUpdatesEventLoop$1.L$0;
        ResultKt.throwOnFailure(objHasNext);
        obj = obj2;
        if (((Boolean) objHasNext).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void checkForContentCapturePropertyChanges(IntObjectMap intObjectMap) {
        int[] iArr;
        int[] iArr2;
        long j;
        char c;
        long j2;
        int i;
        int i2;
        long j3;
        long j4;
        IntObjectMap intObjectMap2 = intObjectMap;
        int[] iArr3 = intObjectMap2.keys;
        long[] jArr = intObjectMap2.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j5 = jArr[i3];
            char c2 = 7;
            long j6 = -9187201950435737472L;
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((j5 & 255) < 128) {
                        int i7 = iArr3[(i3 << 3) + i6];
                        c = c2;
                        SemanticsNodeCopy semanticsNodeCopy = (SemanticsNodeCopy) this.previousSemanticsNodes.get(i7);
                        AdjustedSemanticsNode adjustedSemanticsNode = (AdjustedSemanticsNode) intObjectMap2.get(i7);
                        SemanticsNode semanticsNode = adjustedSemanticsNode != null ? adjustedSemanticsNode.semanticsNode : null;
                        if (semanticsNode == null) {
                            throw Fragment$5$$ExternalSyntheticOutline0.m$2("no value for specified key");
                        }
                        j2 = j6;
                        int i8 = semanticsNode.id;
                        MutableScatterMap mutableScatterMap = semanticsNode.unmergedConfig.props;
                        if (semanticsNodeCopy == null) {
                            Object[] objArr = mutableScatterMap.keys;
                            long[] jArr2 = mutableScatterMap.metadata;
                            int length2 = jArr2.length - 2;
                            iArr2 = iArr3;
                            if (length2 >= 0) {
                                int i9 = i4;
                                int i10 = 0;
                                while (true) {
                                    long j7 = jArr2[i10];
                                    j = j5;
                                    if ((((~j7) << c) & j7 & j2) != j2) {
                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                        for (int i12 = 0; i12 < i11; i12++) {
                                            if ((j7 & 255) < 128) {
                                                j4 = j7;
                                                SemanticsPropertyKey semanticsPropertyKey = (SemanticsPropertyKey) objArr[(i10 << 3) + i12];
                                                SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.Text;
                                                if (Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey2)) {
                                                    Object obj = mutableScatterMap.get(semanticsPropertyKey2);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    List list = (List) obj;
                                                    sendContentCaptureTextUpdateEvent(i8, String.valueOf(list != null ? (AnnotatedString) CollectionsKt.firstOrNull(list) : null));
                                                }
                                            } else {
                                                j4 = j7;
                                            }
                                            j7 = j4 >> i9;
                                        }
                                        if (i11 != i9) {
                                            break;
                                        }
                                        if (i10 == length2) {
                                            break;
                                        }
                                        i10++;
                                        j5 = j;
                                        i9 = 8;
                                    }
                                }
                            } else {
                                j = j5;
                            }
                        } else {
                            iArr2 = iArr3;
                            j = j5;
                            Object[] objArr2 = mutableScatterMap.keys;
                            long[] jArr3 = mutableScatterMap.metadata;
                            int length3 = jArr3.length - 2;
                            if (length3 >= 0) {
                                long[] jArr4 = jArr3;
                                int i13 = 0;
                                while (true) {
                                    long j8 = jArr4[i13];
                                    long[] jArr5 = jArr4;
                                    i = i6;
                                    if ((((~j8) << c) & j8 & j2) != j2) {
                                        int i14 = 8 - ((~(i13 - length3)) >>> 31);
                                        int i15 = 0;
                                        while (i15 < i14) {
                                            if ((j8 & 255) < 128) {
                                                j3 = j8;
                                                SemanticsPropertyKey semanticsPropertyKey3 = (SemanticsPropertyKey) objArr2[(i13 << 3) + i15];
                                                SemanticsPropertyKey semanticsPropertyKey4 = SemanticsProperties.Text;
                                                if (Intrinsics.areEqual(semanticsPropertyKey3, semanticsPropertyKey4)) {
                                                    Object obj2 = semanticsNodeCopy.unmergedConfig.props.get(semanticsPropertyKey4);
                                                    if (obj2 == null) {
                                                        obj2 = null;
                                                    }
                                                    List list2 = (List) obj2;
                                                    AnnotatedString annotatedString = list2 != null ? (AnnotatedString) CollectionsKt.firstOrNull(list2) : null;
                                                    Object obj3 = mutableScatterMap.get(semanticsPropertyKey4);
                                                    if (obj3 == null) {
                                                        obj3 = null;
                                                    }
                                                    List list3 = (List) obj3;
                                                    AnnotatedString annotatedString2 = list3 != null ? (AnnotatedString) CollectionsKt.firstOrNull(list3) : null;
                                                    if (!Intrinsics.areEqual(annotatedString, annotatedString2)) {
                                                        sendContentCaptureTextUpdateEvent(i8, String.valueOf(annotatedString2));
                                                    }
                                                }
                                            } else {
                                                j3 = j8;
                                            }
                                            i15++;
                                            j8 = j3 >> 8;
                                        }
                                        if (i14 != 8) {
                                            break;
                                        }
                                        if (i13 == length3) {
                                            break;
                                        }
                                        i13++;
                                        i6 = i;
                                        jArr4 = jArr5;
                                    }
                                }
                            }
                            i2 = 8;
                        }
                        i = i6;
                        i2 = 8;
                    } else {
                        iArr2 = iArr3;
                        j = j5;
                        c = c2;
                        j2 = j6;
                        i = i6;
                        i2 = i4;
                    }
                    j5 = j >> i2;
                    i6 = i + 1;
                    i4 = i2;
                    c2 = c;
                    j6 = j2;
                    iArr3 = iArr2;
                    intObjectMap2 = intObjectMap;
                }
                iArr = iArr3;
                if (i5 != i4) {
                    return;
                }
            } else {
                iArr = iArr3;
            }
            if (i3 == length) {
                return;
            }
            i3++;
            intObjectMap2 = intObjectMap;
            iArr3 = iArr;
        }
    }

    public final IntObjectMap getCurrentSemanticsNodes$ui() {
        if (this.currentSemanticsNodesInvalidated) {
            this.currentSemanticsNodesInvalidated = false;
            this.currentSemanticsNodes = SemanticsNodeKt.getAllUncoveredSemanticsNodesToIntObjectMap(this.view.getSemanticsOwner(), new ComposedModifierKt$$ExternalSyntheticLambda0((byte) 2));
            this.currentSemanticsNodesSnapshotTimestampMillis = System.currentTimeMillis();
        }
        return this.currentSemanticsNodes;
    }

    public final boolean isEnabled$ui() {
        return this.contentCaptureSession != null;
    }

    public final void notifyContentCaptureChanges() {
        ContentCaptureSessionWrapper contentCaptureSessionWrapper = this.contentCaptureSession;
        if (contentCaptureSessionWrapper != null && Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.bufferedEvents;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ContentCaptureEvent contentCaptureEvent = (ContentCaptureEvent) arrayList.get(i);
                int iOrdinal = contentCaptureEvent.type.ordinal();
                if (iOrdinal == 0) {
                    DrawResult drawResult = contentCaptureEvent.structureCompat;
                    if (drawResult != null) {
                        ((ContentCaptureSessionCompat) contentCaptureSessionWrapper).notifyViewAppeared((ViewStructure) drawResult.block);
                    }
                } else {
                    if (iOrdinal != 1) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return;
                    }
                    ContentCaptureSessionCompat contentCaptureSessionCompat = (ContentCaptureSessionCompat) contentCaptureSessionWrapper;
                    AutofillId autofillIdNewAutofillId = contentCaptureSessionCompat.newAutofillId(contentCaptureEvent.id);
                    if (autofillIdNewAutofillId != null) {
                        contentCaptureSessionCompat.notifyViewDisappeared(autofillIdNewAutofillId);
                    }
                }
            }
            ((ContentCaptureSessionCompat) contentCaptureSessionWrapper).flush();
            arrayList.clear();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        this.contentCaptureSession = (ContentCaptureSessionWrapper) this.onContentCaptureSession.invoke();
        updateBuffersOnAppeared(-1, this.view.getSemanticsOwner().getUnmergedRootSemanticsNode());
        notifyContentCaptureChanges();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        updateBuffersOnDisappeared(this.view.getSemanticsOwner().getUnmergedRootSemanticsNode());
        notifyContentCaptureChanges();
        this.contentCaptureSession = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.view.getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.contentCaptureChangeChecker);
        }
        this.contentCaptureSession = null;
    }

    public final void sendContentCaptureAppearEvents(SemanticsNode semanticsNode, SemanticsNodeCopy semanticsNodeCopy) {
        ButtonKt$$ExternalSyntheticLambda1 buttonKt$$ExternalSyntheticLambda1 = new ButtonKt$$ExternalSyntheticLambda1(semanticsNodeCopy, this, (byte) 27);
        semanticsNode.getClass();
        List children$ui = semanticsNode.getChildren$ui((4 & 1) != 0 ? !semanticsNode.mergingEnabled : false, (4 & 2) == 0);
        int size = children$ui.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = children$ui.get(i2);
            if (getCurrentSemanticsNodes$ui().containsKey(((SemanticsNode) obj).id)) {
                buttonKt$$ExternalSyntheticLambda1.invoke(Integer.valueOf(i), obj);
                i++;
            }
        }
        List children$ui2 = semanticsNode.getChildren$ui((4 & 1) != 0 ? !semanticsNode.mergingEnabled : false, (4 & 2) == 0);
        int size2 = children$ui2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            SemanticsNode semanticsNode2 = (SemanticsNode) children$ui2.get(i3);
            IntObjectMap currentSemanticsNodes$ui = getCurrentSemanticsNodes$ui();
            int i4 = semanticsNode2.id;
            if (currentSemanticsNodes$ui.containsKey(i4)) {
                MutableIntObjectMap mutableIntObjectMap = this.previousSemanticsNodes;
                if (mutableIntObjectMap.containsKey(i4)) {
                    Object obj2 = mutableIntObjectMap.get(i4);
                    if (obj2 == null) {
                        throw Fragment$5$$ExternalSyntheticOutline0.m$2("node not present in pruned tree before this change");
                    }
                    sendContentCaptureAppearEvents(semanticsNode2, (SemanticsNodeCopy) obj2);
                } else {
                    continue;
                }
            }
        }
    }

    public final void sendContentCaptureTextUpdateEvent(int i, String str) {
        ContentCaptureSessionWrapper contentCaptureSessionWrapper;
        if (Build.VERSION.SDK_INT >= 29 && (contentCaptureSessionWrapper = this.contentCaptureSession) != null) {
            ContentCaptureSessionCompat contentCaptureSessionCompat = (ContentCaptureSessionCompat) contentCaptureSessionWrapper;
            AutofillId autofillIdNewAutofillId = contentCaptureSessionCompat.newAutofillId(i);
            if (autofillIdNewAutofillId == null) {
                throw Fragment$5$$ExternalSyntheticOutline0.m$2("Invalid content capture ID");
            }
            contentCaptureSessionCompat.notifyViewTextChanged(autofillIdNewAutofillId, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009a A[PHI: r5
      0x009a: PHI (r5v6 android.view.autofill.AutofillId) = (r5v5 android.view.autofill.AutofillId), (r5v19 android.view.autofill.AutofillId) binds: [B:39:0x008b, B:41:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateBuffersOnAppeared(int i, SemanticsNode semanticsNode) {
        Function1 function1;
        Rect rectBoundsInImportantForBoundsAncestor;
        DrawResult drawResult;
        String strM713toLegacyClassNameV4PA4sw;
        Function1 function12;
        if (isEnabled$ui()) {
            MutableScatterMap mutableScatterMap = semanticsNode.unmergedConfig.props;
            Object obj = mutableScatterMap.get(SemanticsProperties.IsShowingTextSubstitution);
            if (obj == null) {
                obj = null;
            }
            Boolean bool = (Boolean) obj;
            if (this.translateStatus == TranslateStatus.SHOW_ORIGINAL && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                Object obj2 = mutableScatterMap.get(SemanticsActions.ShowTextSubstitution);
                if (obj2 == null) {
                    obj2 = null;
                }
                AccessibilityAction accessibilityAction = (AccessibilityAction) obj2;
                if (accessibilityAction != null && (function12 = (Function1) accessibilityAction.action) != null) {
                }
            } else if (this.translateStatus == TranslateStatus.SHOW_TRANSLATED && Intrinsics.areEqual(bool, Boolean.FALSE)) {
                Object obj3 = mutableScatterMap.get(SemanticsActions.ShowTextSubstitution);
                if (obj3 == null) {
                    obj3 = null;
                }
                AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj3;
                if (accessibilityAction2 != null && (function1 = (Function1) accessibilityAction2.action) != null) {
                }
            }
            int i2 = semanticsNode.id;
            ContentCaptureSessionWrapper contentCaptureSessionWrapper = this.contentCaptureSession;
            if (contentCaptureSessionWrapper != null && Build.VERSION.SDK_INT >= 29) {
                AutofillId autofillId = this.view.getAutofillId();
                SemanticsNode parent = semanticsNode.getParent();
                int i3 = semanticsNode.id;
                if (parent != null) {
                    autofillId = ((ContentCaptureSessionCompat) contentCaptureSessionWrapper).newAutofillId(parent.id);
                    if (autofillId == null) {
                        drawResult = null;
                    } else {
                        DrawResult drawResultNewVirtualViewStructure = ((ContentCaptureSessionCompat) contentCaptureSessionWrapper).newVirtualViewStructure(autofillId, i3);
                        if (drawResultNewVirtualViewStructure != null) {
                            ViewStructure viewStructure = (ViewStructure) drawResultNewVirtualViewStructure.block;
                            SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
                            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.Password;
                            MutableScatterMap mutableScatterMap2 = semanticsConfiguration.props;
                            if (!mutableScatterMap2.containsKey(semanticsPropertyKey)) {
                                Bundle extras = viewStructure.getExtras();
                                if (extras != null) {
                                    extras.putLong("android.view.contentcapture.EventTimestamp", this.currentSemanticsNodesSnapshotTimestampMillis);
                                    extras.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                                }
                                Object obj4 = mutableScatterMap2.get(SemanticsProperties.TestTag);
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                String str = (String) obj4;
                                if (str != null) {
                                    viewStructure.setId(i3, null, null, str);
                                }
                                Object obj5 = mutableScatterMap2.get(SemanticsProperties.IsTraversalGroup);
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                if (((Boolean) obj5) != null) {
                                    viewStructure.setClassName("android.widget.ViewGroup");
                                }
                                Object obj6 = mutableScatterMap2.get(SemanticsProperties.Text);
                                if (obj6 == null) {
                                    obj6 = null;
                                }
                                List list = (List) obj6;
                                if (list != null) {
                                    viewStructure.setClassName("android.widget.TextView");
                                    viewStructure.setText(ListUtilsKt.fastJoinToString$default(list, "\n", null, 62));
                                }
                                Object obj7 = mutableScatterMap2.get(SemanticsProperties.EditableText);
                                if (obj7 == null) {
                                    obj7 = null;
                                }
                                AnnotatedString annotatedString = (AnnotatedString) obj7;
                                if (annotatedString != null) {
                                    viewStructure.setClassName("android.widget.EditText");
                                    viewStructure.setText(annotatedString);
                                }
                                Object obj8 = mutableScatterMap2.get(SemanticsProperties.ContentDescription);
                                if (obj8 == null) {
                                    obj8 = null;
                                }
                                List list2 = (List) obj8;
                                if (list2 != null) {
                                    viewStructure.setContentDescription(ListUtilsKt.fastJoinToString$default(list2, "\n", null, 62));
                                }
                                Object obj9 = mutableScatterMap2.get(SemanticsProperties.Role);
                                if (obj9 == null) {
                                    obj9 = null;
                                }
                                Role role = (Role) obj9;
                                if (role != null && (strM713toLegacyClassNameV4PA4sw = InvertMatrixKt.m713toLegacyClassNameV4PA4sw(role.value)) != null) {
                                    viewStructure.setClassName(strM713toLegacyClassNameV4PA4sw);
                                }
                                TextLayoutResult textLayoutResult = InvertMatrixKt.getTextLayoutResult(semanticsConfiguration);
                                if (textLayoutResult != null) {
                                    TextLayoutInput textLayoutInput = textLayoutResult.layoutInput;
                                    TextStyle textStyle = textLayoutInput.style;
                                    Density density = textLayoutInput.density;
                                    viewStructure.setTextStyle(density.getFontScale() * density.getDensity() * TextUnit.m814getValueimpl(textStyle.spanStyle.fontSize), 0, 0, 0);
                                }
                                NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui = semanticsNode.findCoordinatorToGetBounds$ui();
                                if (nodeCoordinatorFindCoordinatorToGetBounds$ui == null) {
                                    rectBoundsInImportantForBoundsAncestor = Rect.Zero;
                                    float f = rectBoundsInImportantForBoundsAncestor.left;
                                    float f2 = rectBoundsInImportantForBoundsAncestor.top;
                                    viewStructure.setDimens((int) f, (int) f2, 0, 0, (int) (rectBoundsInImportantForBoundsAncestor.right - f), (int) (rectBoundsInImportantForBoundsAncestor.bottom - f2));
                                    drawResult = drawResultNewVirtualViewStructure;
                                } else {
                                    NodeCoordinator nodeCoordinator = nodeCoordinatorFindCoordinatorToGetBounds$ui.getTail().isAttached ? nodeCoordinatorFindCoordinatorToGetBounds$ui : null;
                                    if (nodeCoordinator != null) {
                                        rectBoundsInImportantForBoundsAncestor = semanticsNode.boundsInImportantForBoundsAncestor(nodeCoordinator);
                                    }
                                    float f3 = rectBoundsInImportantForBoundsAncestor.left;
                                    float f22 = rectBoundsInImportantForBoundsAncestor.top;
                                    viewStructure.setDimens((int) f3, (int) f22, 0, 0, (int) (rectBoundsInImportantForBoundsAncestor.right - f3), (int) (rectBoundsInImportantForBoundsAncestor.bottom - f22));
                                    drawResult = drawResultNewVirtualViewStructure;
                                }
                            }
                        }
                    }
                }
            }
            if (drawResult != null) {
                this.bufferedEvents.add(new ContentCaptureEvent(i2, this.currentSemanticsNodesSnapshotTimestampMillis, ContentCaptureEventType.VIEW_APPEAR, drawResult));
            }
            List children$ui = semanticsNode.getChildren$ui((4 & 1) != 0 ? !semanticsNode.mergingEnabled : false, (4 & 2) == 0);
            int size = children$ui.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                Object obj10 = children$ui.get(i5);
                if (getCurrentSemanticsNodes$ui().containsKey(((SemanticsNode) obj10).id)) {
                    updateBuffersOnAppeared(i4, (SemanticsNode) obj10);
                    i4++;
                }
            }
        }
    }

    public final void updateBuffersOnDisappeared(SemanticsNode semanticsNode) {
        if (isEnabled$ui()) {
            this.bufferedEvents.add(new ContentCaptureEvent(semanticsNode.id, this.currentSemanticsNodesSnapshotTimestampMillis, ContentCaptureEventType.VIEW_DISAPPEAR, null));
            List children$ui = semanticsNode.getChildren$ui((4 & 1) != 0 ? !semanticsNode.mergingEnabled : false, (4 & 2) == 0);
            int size = children$ui.size();
            for (int i = 0; i < size; i++) {
                updateBuffersOnDisappeared((SemanticsNode) children$ui.get(i));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateSemanticsCopy() {
        MutableIntObjectMap mutableIntObjectMap = this.previousSemanticsNodes;
        mutableIntObjectMap.clear();
        IntObjectMap currentSemanticsNodes$ui = getCurrentSemanticsNodes$ui();
        int[] iArr = currentSemanticsNodes$ui.keys;
        Object[] objArr = currentSemanticsNodes$ui.values;
        long[] jArr = currentSemanticsNodes$ui.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            mutableIntObjectMap.set(iArr[i4], new SemanticsNodeCopy(((AdjustedSemanticsNode) objArr[i4]).semanticsNode, getCurrentSemanticsNodes$ui()));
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
        this.previousSemanticsRoot = new SemanticsNodeCopy(this.view.getSemanticsOwner().getUnmergedRootSemanticsNode(), getCurrentSemanticsNodes$ui());
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
