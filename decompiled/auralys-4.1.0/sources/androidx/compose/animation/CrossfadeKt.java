package androidx.compose.animation;

import androidx.activity.SystemBarStyle$Companion$$ExternalSyntheticLambda0;
import androidx.activity.compose.BackHandlerKt$$ExternalSyntheticLambda2;
import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.DeferredTransition;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionInstance;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.ScrollKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.ScrollState$$ExternalSyntheticLambda3;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material3.IconButtonKt$$ExternalSyntheticLambda7;
import androidx.compose.material3.IconButtonKt$$ExternalSyntheticLambda8;
import androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda10;
import androidx.compose.material3.SliderKt$$ExternalSyntheticLambda4;
import androidx.compose.material3.SliderState$$ExternalSyntheticLambda0;
import androidx.compose.material3.TimePickerKt$$ExternalSyntheticLambda25;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda0;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$1$1;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.StateListIterator;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.Velocity;
import androidx.media3.extractor.flv.TagPayloadReader;
import coil3.RealImageLoader;
import coil3.network.okhttp.internal.CallsKt$await$2$1;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda15;
import com.metrolist.music.ui.component.BottomSheetKt$$ExternalSyntheticLambda6;
import com.metrolist.music.ui.component.DialogKt$$ExternalSyntheticLambda6;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda11;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda34;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.utils.io.ByteChannelKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class CrossfadeKt {
    public static final ProvidableModifierLocal ModifierLocalSharedMutableTransformState = new ProvidableModifierLocal(new ScrollKt$$ExternalSyntheticLambda0((byte) 6));

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AnimatedContent(Object obj, Modifier modifier, Function1 function1, Alignment alignment, String str, Function1 function12, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        int i3;
        Function1 function13;
        int i4;
        Modifier modifier2;
        Alignment alignment2;
        Function1 function14;
        Function1 function15;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1501828832);
        byte b = 4;
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? gapComposer.changed(obj) : gapComposer.changedInstance(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | 48;
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                function13 = function1;
                i5 |= gapComposer.changedInstance(function13) ? 256 : 128;
            }
            int i7 = i5 | 3072;
            if ((i & 24576) == 0) {
                i7 |= gapComposer.changed(str) ? 16384 : 8192;
            }
            i4 = i7 | 196608;
            if ((1572864 & i) == 0) {
                i4 |= gapComposer.changedInstance(composableLambdaImpl) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
            if (gapComposer.shouldExecute(i4 & 1, (599187 & i4) == 599186)) {
                gapComposer.skipToGroupEnd();
                modifier2 = modifier;
                alignment2 = alignment;
                function14 = function12;
                function15 = function13;
            } else {
                Object obj2 = Composer.Companion.Empty;
                if (i6 != 0) {
                    Object objRememberedValue = gapComposer.rememberedValue();
                    if (objRememberedValue == obj2) {
                        objRememberedValue = new SystemBarStyle$Companion$$ExternalSyntheticLambda0(b);
                        gapComposer.updateRememberedValue(objRememberedValue);
                    }
                    function13 = (Function1) objRememberedValue;
                }
                Function1 function16 = function13;
                BiasAlignment biasAlignment = Alignment.Companion.TopStart;
                Object objRememberedValue2 = gapComposer.rememberedValue();
                if (objRememberedValue2 == obj2) {
                    objRememberedValue2 = new SystemBarStyle$Companion$$ExternalSyntheticLambda0((byte) 5);
                    gapComposer.updateRememberedValue(objRememberedValue2);
                }
                Function1 function17 = (Function1) objRememberedValue2;
                TransitionInstance transitionInstanceUpdateTransition = ArcSplineKt.updateTransition(obj, str, gapComposer, (i4 & 14) | ((i4 >> 9) & 112), 0);
                int i8 = i4 >> 3;
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                AnimatedContent(transitionInstanceUpdateTransition, companion, function16, biasAlignment, function17, composableLambdaImpl, gapComposer, (i4 & 8176) | (57344 & i8) | (i8 & 458752));
                modifier2 = companion;
                function15 = function16;
                alignment2 = biasAlignment;
                function14 = function17;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new DialogKt$$ExternalSyntheticLambda6(obj, modifier2, function15, alignment2, str, function14, composableLambdaImpl, i, i2);
                return;
            }
            return;
        }
        i5 = i3 | 432;
        function13 = function1;
        int i72 = i5 | 3072;
        if ((i & 24576) == 0) {
        }
        i4 = i72 | 196608;
        if ((1572864 & i) == 0) {
        }
        if (gapComposer.shouldExecute(i4 & 1, (599187 & i4) == 599186)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0265 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0300 A[LOOP:3: B:174:0x02fe->B:175:0x0300, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0474  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AnimatedContentImpl(final Transition transition, Modifier modifier, Function1 function1, Alignment alignment, final Function1 function12, Function1 function13, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        Function1 function14;
        GapComposer gapComposer;
        TagPayloadReader tagPayloadReader;
        boolean z;
        Object value;
        boolean zChanged;
        Object objRememberedValue;
        PendingAnimatedContentTransitionScope pendingAnimatedContentTransitionScope;
        boolean zChanged2;
        Object objRememberedValue2;
        int size;
        int i2;
        MutableScatterMap mutableScatterMap;
        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl;
        Object obj;
        boolean z2;
        Object obj2;
        boolean zChanged3;
        Object objRememberedValue3;
        Transition transition2;
        boolean zChanged4;
        Object objRememberedValue4;
        boolean zBooleanValue;
        Transition.DeferredAnimation deferredAnimation;
        Object objRememberedValue5;
        int size2;
        int i3;
        boolean z3;
        int i4;
        int i5;
        Function1 function15 = function1;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1935038908);
        int i6 = (i & 6) == 0 ? (gapComposer2.changed(transition) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i6 |= gapComposer2.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i6 |= gapComposer2.changedInstance(function15) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i6 |= gapComposer2.changed(alignment) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i6 |= gapComposer2.changedInstance(function12) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i6 |= gapComposer2.changedInstance(function13) ? 131072 : 65536;
        }
        ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
        if ((1572864 & i) == 0) {
            i6 |= gapComposer2.changedInstance(composableLambdaImpl2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (gapComposer2.shouldExecute(i6 & 1, (599187 & i6) != 599186)) {
            int i7 = i6 & 14;
            boolean z4 = i7 == 4;
            Object objRememberedValue6 = gapComposer2.rememberedValue();
            Object obj3 = Composer.Companion.Empty;
            if (z4 || objRememberedValue6 == obj3) {
                objRememberedValue6 = new AnimatedContentTransitionScopeImpl(transition, alignment);
                gapComposer2.updateRememberedValue(objRememberedValue6);
            }
            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl2 = (AnimatedContentTransitionScopeImpl) objRememberedValue6;
            boolean z5 = i7 == 4;
            Object objRememberedValue7 = gapComposer2.rememberedValue();
            Object obj4 = objRememberedValue7;
            if (z5 || objRememberedValue7 == obj3) {
                Object[] objArr = {transition.transitionState.getCurrentState()};
                SnapshotStateList snapshotStateList = new SnapshotStateList();
                snapshotStateList.addAll(ArraysKt.toList(objArr));
                gapComposer2.updateRememberedValue(snapshotStateList);
                obj4 = snapshotStateList;
            }
            SnapshotStateList snapshotStateList2 = (SnapshotStateList) obj4;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = transition.pendingTargetState$delegate;
            TagPayloadReader tagPayloadReader2 = transition.transitionState;
            int i8 = i6;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = transition.targetState$delegate;
            boolean zChanged5 = gapComposer2.changed(parcelableSnapshotMutableState.getValue()) | (i7 == 4);
            Object objRememberedValue8 = gapComposer2.rememberedValue();
            if (zChanged5 || objRememberedValue8 == obj3) {
                long[] jArr = ScatterMapKt.EmptyGroup;
                objRememberedValue8 = new MutableScatterMap();
                gapComposer2.updateRememberedValue(objRememberedValue8);
            }
            MutableScatterMap mutableScatterMap2 = (MutableScatterMap) objRememberedValue8;
            if (!snapshotStateList2.contains(tagPayloadReader2.getCurrentState())) {
                snapshotStateList2.clear();
                snapshotStateList2.add(tagPayloadReader2.getCurrentState());
            }
            if (Intrinsics.areEqual(tagPayloadReader2.getCurrentState(), parcelableSnapshotMutableState2.getValue()) && parcelableSnapshotMutableState.getValue() == null) {
                if (snapshotStateList2.size() != 1 || !Intrinsics.areEqual(snapshotStateList2.get(0), tagPayloadReader2.getCurrentState())) {
                    snapshotStateList2.clear();
                    snapshotStateList2.add(tagPayloadReader2.getCurrentState());
                }
                if (mutableScatterMap2._size != 1 || mutableScatterMap2.containsKey(tagPayloadReader2.getCurrentState())) {
                    mutableScatterMap2.clear();
                }
                animatedContentTransitionScopeImpl2.contentAlignment = alignment;
            }
            Object value2 = parcelableSnapshotMutableState.getValue();
            if (value2 == null || value2.equals(tagPayloadReader2.getCurrentState())) {
                tagPayloadReader = tagPayloadReader2;
            } else {
                Object objInvoke = function12.invoke(value2);
                tagPayloadReader = tagPayloadReader2;
                if (!Intrinsics.areEqual(objInvoke, function12.invoke(parcelableSnapshotMutableState2.getValue()))) {
                    ListIterator listIterator = snapshotStateList2.listIterator();
                    int i9 = 0;
                    while (true) {
                        StateListIterator stateListIterator = (StateListIterator) listIterator;
                        if (!stateListIterator.hasNext()) {
                            i5 = -1;
                            break;
                        }
                        ListIterator listIterator2 = listIterator;
                        if (Intrinsics.areEqual(function12.invoke(stateListIterator.next()), objInvoke)) {
                            i5 = i9;
                            break;
                        } else {
                            i9++;
                            listIterator = listIterator2;
                        }
                    }
                    if (i5 == -1) {
                        snapshotStateList2.add(value2);
                    } else if (!Intrinsics.areEqual(snapshotStateList2.get(i5), value2)) {
                        snapshotStateList2.set(i5, value2);
                    }
                }
            }
            if (Intrinsics.areEqual(tagPayloadReader.getCurrentState(), parcelableSnapshotMutableState2.getValue())) {
                z = true;
                value = parcelableSnapshotMutableState.getValue();
                zChanged = gapComposer2.changed(value);
                objRememberedValue = gapComposer2.rememberedValue();
                if (!zChanged) {
                }
            } else {
                ListIterator listIterator3 = snapshotStateList2.listIterator();
                int i10 = 0;
                while (true) {
                    StateListIterator stateListIterator2 = (StateListIterator) listIterator3;
                    if (!stateListIterator2.hasNext()) {
                        i4 = -1;
                        break;
                    }
                    ListIterator listIterator4 = listIterator3;
                    if (Intrinsics.areEqual(function12.invoke(stateListIterator2.next()), function12.invoke(parcelableSnapshotMutableState2.getValue()))) {
                        i4 = i10;
                        break;
                    } else {
                        i10++;
                        listIterator3 = listIterator4;
                    }
                }
                if (i4 == -1) {
                    snapshotStateList2.add(parcelableSnapshotMutableState2.getValue());
                    z = true;
                    value = parcelableSnapshotMutableState.getValue();
                    zChanged = gapComposer2.changed(value);
                    objRememberedValue = gapComposer2.rememberedValue();
                    if (!zChanged || objRememberedValue == obj3) {
                        objRememberedValue = value == null ? new PendingAnimatedContentTransitionScope(animatedContentTransitionScopeImpl2, parcelableSnapshotMutableState2.getValue(), value) : null;
                        gapComposer2.updateRememberedValue(objRememberedValue);
                    }
                    pendingAnimatedContentTransitionScope = (PendingAnimatedContentTransitionScope) objRememberedValue;
                    zChanged2 = gapComposer2.changed(pendingAnimatedContentTransitionScope) | ((i8 & 458752) != 131072 ? z : false);
                    objRememberedValue2 = gapComposer2.rememberedValue();
                    if (!zChanged2 || objRememberedValue2 == obj3) {
                        objRememberedValue2 = pendingAnimatedContentTransitionScope == 0 ? !Intrinsics.areEqual(function12.invoke(pendingAnimatedContentTransitionScope.overrideInitialState), function12.invoke(pendingAnimatedContentTransitionScope.overrideTargetState)) ? (MutableContentTransform) function13.invoke(pendingAnimatedContentTransitionScope) : new MutableContentTransform() : null;
                        gapComposer2.updateRememberedValue(objRememberedValue2);
                    }
                    MutableContentTransform mutableContentTransform = (MutableContentTransform) objRememberedValue2;
                    if (!mutableScatterMap2.contains(parcelableSnapshotMutableState2.getValue()) && mutableScatterMap2.contains(tagPayloadReader.getCurrentState()) && (value == null || mutableScatterMap2.contains(value))) {
                        gapComposer2.startReplaceGroup(-296483994);
                        gapComposer2.end(false);
                        mutableScatterMap = mutableScatterMap2;
                        function14 = function15;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl2;
                        obj = obj3;
                        z2 = z;
                        obj2 = pendingAnimatedContentTransitionScope;
                    } else {
                        gapComposer2.startReplaceGroup(-301762767);
                        mutableScatterMap2.clear();
                        size = snapshotStateList2.size();
                        i2 = 0;
                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl3 = pendingAnimatedContentTransitionScope;
                        while (i2 < size) {
                            final Object obj5 = value;
                            final Object obj6 = snapshotStateList2.get(i2);
                            MutableScatterMap mutableScatterMap3 = mutableScatterMap2;
                            final MutableContentTransform mutableContentTransform2 = mutableContentTransform;
                            final Function1 function16 = function15;
                            Object obj7 = obj3;
                            final ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl2;
                            final AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl4 = animatedContentTransitionScopeImpl2;
                            final PendingAnimatedContentTransitionScope pendingAnimatedContentTransitionScope2 = animatedContentTransitionScopeImpl3;
                            final SnapshotStateList snapshotStateList3 = snapshotStateList2;
                            snapshotStateList2 = snapshotStateList3;
                            mutableScatterMap3.set(obj6, Expect_jvmKt.rememberComposableLambda(427839334, new Function2() { // from class: androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj8, Object obj9) {
                                    int iIndexOf;
                                    Composer composer2 = (Composer) obj8;
                                    int iIntValue = ((Integer) obj9).intValue();
                                    GapComposer gapComposer3 = (GapComposer) composer2;
                                    if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        Transition transition3 = transition;
                                        ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = transition3.pendingTargetState$delegate;
                                        ParcelableSnapshotMutableState parcelableSnapshotMutableState4 = transition3.targetState$delegate;
                                        Object value3 = parcelableSnapshotMutableState3.getValue();
                                        Object obj10 = obj6;
                                        boolean zChanged6 = gapComposer3.changed(Intrinsics.areEqual(obj10, value3));
                                        Object objRememberedValue9 = gapComposer3.rememberedValue();
                                        PendingAnimatedContentTransitionScope pendingAnimatedContentTransitionScope3 = pendingAnimatedContentTransitionScope2;
                                        Function1 function17 = function16;
                                        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl5 = animatedContentTransitionScopeImpl4;
                                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                        if (zChanged6 || objRememberedValue9 == neverEqualPolicy) {
                                            objRememberedValue9 = (!Intrinsics.areEqual(obj10, parcelableSnapshotMutableState3.getValue()) || pendingAnimatedContentTransitionScope3 == null) ? (Intrinsics.areEqual(obj10, transition3.getSegment().getInitialState()) || Intrinsics.areEqual(obj10, transition3.getSegment().getTargetState())) ? (ContentTransform) function17.invoke(animatedContentTransitionScopeImpl5) : (ContentTransform) function17.invoke(new PendingAnimatedContentTransitionScope(animatedContentTransitionScopeImpl5, transition3.getSegment().getInitialState(), obj10)) : (ContentTransform) function17.invoke(pendingAnimatedContentTransitionScope3);
                                            gapComposer3.updateRememberedValue(objRememberedValue9);
                                        }
                                        ContentTransform contentTransform = (ContentTransform) objRememberedValue9;
                                        boolean zChanged7 = gapComposer3.changed(Intrinsics.areEqual(transition3.getSegment().getTargetState(), obj10)) | gapComposer3.changed(Intrinsics.areEqual(obj10, parcelableSnapshotMutableState3.getValue()));
                                        Object objRememberedValue10 = gapComposer3.rememberedValue();
                                        if (zChanged7 || objRememberedValue10 == neverEqualPolicy) {
                                            objRememberedValue10 = (Intrinsics.areEqual(transition3.getSegment().getTargetState(), obj10) || (Intrinsics.areEqual(obj10, parcelableSnapshotMutableState3.getValue()) && pendingAnimatedContentTransitionScope3 != null)) ? ExitTransitionImpl.None : (Intrinsics.areEqual(obj10, transition3.getSegment().getInitialState()) || Intrinsics.areEqual(obj10, transition3.getSegment().getTargetState())) ? ((ContentTransform) function17.invoke(animatedContentTransitionScopeImpl5)).initialContentExit : ((ContentTransform) function17.invoke(new PendingAnimatedContentTransitionScope(animatedContentTransitionScopeImpl5, obj10, transition3.getSegment().getInitialState()))).initialContentExit;
                                            gapComposer3.updateRememberedValue(objRememberedValue10);
                                        }
                                        ExitTransitionImpl exitTransitionImpl = (ExitTransitionImpl) objRememberedValue10;
                                        Object objRememberedValue11 = gapComposer3.rememberedValue();
                                        if (objRememberedValue11 == neverEqualPolicy) {
                                            objRememberedValue11 = new AnimatedContentTransitionScopeImpl.ChildData(Intrinsics.areEqual(obj10, parcelableSnapshotMutableState4.getValue()));
                                            gapComposer3.updateRememberedValue(objRememberedValue11);
                                        }
                                        AnimatedContentTransitionScopeImpl.ChildData childData = (AnimatedContentTransitionScopeImpl.ChildData) objRememberedValue11;
                                        EnterTransitionImpl enterTransitionImpl = contentTransform.targetContentEnter;
                                        ZIndexModifierElement zIndexModifierElement = new ZIndexModifierElement(contentTransform.targetContentZIndex$delegate.getFloatValue(), obj10);
                                        childData.isTarget$delegate.setValue(Boolean.valueOf(Intrinsics.areEqual(obj10, parcelableSnapshotMutableState4.getValue())));
                                        Function1 function18 = function12;
                                        Object objInvoke2 = function18.invoke(obj10);
                                        Object obj11 = obj5;
                                        childData.isPendingTarget$delegate.setValue(Boolean.valueOf((obj11 == null || !Intrinsics.areEqual(objInvoke2, function18.invoke(obj11)) || Intrinsics.areEqual(objInvoke2, function18.invoke(parcelableSnapshotMutableState4.getValue())) || Intrinsics.areEqual(objInvoke2, function18.invoke(transition3.transitionState.getCurrentState()))) ? false : true));
                                        Modifier modifierThen = zIndexModifierElement.then(childData);
                                        MutableContentTransform mutableContentTransform3 = mutableContentTransform2;
                                        MutableTransform mutableTransform = null;
                                        if (mutableContentTransform3 != null) {
                                            if (Intrinsics.areEqual(obj10, parcelableSnapshotMutableState3.getValue())) {
                                                mutableTransform = mutableContentTransform3.targetTransform;
                                            } else if (Intrinsics.areEqual(obj10, parcelableSnapshotMutableState4.getValue())) {
                                                mutableTransform = mutableContentTransform3.initialTransform;
                                            }
                                        }
                                        MutableTransform mutableTransform2 = mutableTransform;
                                        boolean z6 = transition3 instanceof DeferredTransition;
                                        SnapshotStateList snapshotStateList4 = snapshotStateList3;
                                        boolean z7 = z6 && (iIndexOf = snapshotStateList4.indexOf(obj10)) >= 0 && iIndexOf >= snapshotStateList4.size() + (-3);
                                        boolean zChangedInstance = gapComposer3.changedInstance(obj10);
                                        Object objRememberedValue12 = gapComposer3.rememberedValue();
                                        if (zChangedInstance || objRememberedValue12 == neverEqualPolicy) {
                                            objRememberedValue12 = new CrossfadeKt$$ExternalSyntheticLambda2((byte) 1, obj10);
                                            gapComposer3.updateRememberedValue(objRememberedValue12);
                                        }
                                        Function1 function19 = (Function1) objRememberedValue12;
                                        boolean zChanged8 = gapComposer3.changed(exitTransitionImpl);
                                        Object objRememberedValue13 = gapComposer3.rememberedValue();
                                        if (zChanged8 || objRememberedValue13 == neverEqualPolicy) {
                                            objRememberedValue13 = new ComposerKt$$ExternalSyntheticLambda0((byte) 1, exitTransitionImpl);
                                            gapComposer3.updateRememberedValue(objRememberedValue13);
                                        }
                                        CrossfadeKt.AnimatedEnterExitImpl(transition3, function19, modifierThen, enterTransitionImpl, exitTransitionImpl, (Function2) objRememberedValue13, mutableTransform2, z7, Expect_jvmKt.rememberComposableLambda(-519005224, new SongMenuKt$$ExternalSyntheticLambda34(obj10, snapshotStateList4, animatedContentTransitionScopeImpl5, composableLambdaImpl3, (byte) 1), gapComposer3), gapComposer3, 805306368, 64);
                                    } else {
                                        gapComposer3.skipToGroupEnd();
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, gapComposer2));
                            i2++;
                            mutableScatterMap2 = mutableScatterMap3;
                            mutableContentTransform = mutableContentTransform2;
                            function15 = function16;
                            animatedContentTransitionScopeImpl3 = pendingAnimatedContentTransitionScope2;
                            animatedContentTransitionScopeImpl2 = animatedContentTransitionScopeImpl4;
                            obj3 = obj7;
                            size = size;
                            value = obj5;
                            composableLambdaImpl2 = composableLambdaImpl;
                            z = z;
                        }
                        mutableScatterMap = mutableScatterMap2;
                        function14 = function15;
                        animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl2;
                        obj = obj3;
                        z2 = z;
                        obj2 = animatedContentTransitionScopeImpl3;
                        gapComposer2.end(false);
                    }
                    zChanged3 = gapComposer2.changed(transition.getSegment()) | gapComposer2.changed(obj2) | gapComposer2.changed(animatedContentTransitionScopeImpl);
                    objRememberedValue3 = gapComposer2.rememberedValue();
                    if (!zChanged3 || objRememberedValue3 == obj) {
                        if (obj2 == null) {
                            obj2 = animatedContentTransitionScopeImpl;
                        }
                        objRememberedValue3 = (ContentTransform) function14.invoke(obj2);
                        gapComposer2.updateRememberedValue(objRememberedValue3);
                    }
                    ContentTransform contentTransform = (ContentTransform) objRememberedValue3;
                    transition2 = animatedContentTransitionScopeImpl.transition;
                    zChanged4 = gapComposer2.changed(animatedContentTransitionScopeImpl);
                    objRememberedValue4 = gapComposer2.rememberedValue();
                    if (!zChanged4 || objRememberedValue4 == obj) {
                        objRememberedValue4 = Stack.mutableStateOf$default(Boolean.FALSE);
                        gapComposer2.updateRememberedValue(objRememberedValue4);
                    }
                    MutableState mutableState = (MutableState) objRememberedValue4;
                    MutableState mutableStateRememberUpdatedState = Stack.rememberUpdatedState(contentTransform.sizeTransform, gapComposer2);
                    if (!Intrinsics.areEqual(transition2.transitionState.getCurrentState(), transition2.targetState$delegate.getValue())) {
                        mutableState.setValue(Boolean.FALSE);
                    } else if (mutableStateRememberUpdatedState.getValue() != null) {
                        mutableState.setValue(Boolean.TRUE);
                    }
                    zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
                    Modifier modifier2 = Modifier.Companion.$$INSTANCE;
                    if (zBooleanValue) {
                        gapComposer = gapComposer2;
                        gapComposer.startReplaceGroup(1353343539);
                        gapComposer.end(false);
                        deferredAnimation = null;
                    } else {
                        gapComposer2.startReplaceGroup(1353077497);
                        gapComposer = gapComposer2;
                        Transition.DeferredAnimation deferredAnimationCreateDeferredAnimation = ArcSplineKt.createDeferredAnimation(animatedContentTransitionScopeImpl.transition, ArcSplineKt.IntSizeToVector, null, gapComposer, 0, 2);
                        boolean zChanged6 = gapComposer.changed(deferredAnimationCreateDeferredAnimation);
                        Object objRememberedValue9 = gapComposer.rememberedValue();
                        if (zChanged6 || objRememberedValue9 == obj) {
                            objRememberedValue9 = ClipKt.clipToBounds(modifier2);
                            gapComposer.updateRememberedValue(objRememberedValue9);
                        }
                        modifier2 = (Modifier) objRememberedValue9;
                        gapComposer.end(false);
                        deferredAnimation = deferredAnimationCreateDeferredAnimation;
                    }
                    Modifier modifierThen = modifier.then(modifier2.then(new AnimatedContentTransitionScopeImpl.SizeModifierElement(deferredAnimation, mutableStateRememberUpdatedState, animatedContentTransitionScopeImpl)));
                    objRememberedValue5 = gapComposer.rememberedValue();
                    if (objRememberedValue5 == obj) {
                        objRememberedValue5 = new AnimatedContentMeasurePolicy(animatedContentTransitionScopeImpl);
                        gapComposer.updateRememberedValue(objRememberedValue5);
                    }
                    AnimatedContentMeasurePolicy animatedContentMeasurePolicy = (AnimatedContentMeasurePolicy) objRememberedValue5;
                    int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen);
                    ComposeUiNode.Companion.getClass();
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.useNode();
                    } else {
                        gapComposer.createNode(LayoutNode.Constructor);
                    }
                    Stack.m390setimpl(gapComposer, animatedContentMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Stack.m386initimpl(gapComposer, Integer.valueOf(iHashCode));
                    Stack.m389reconcileimpl(gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    gapComposer.startReplaceGroup(758586195);
                    size2 = snapshotStateList2.size();
                    for (i3 = 0; i3 < size2; i3++) {
                        Object obj8 = snapshotStateList2.get(i3);
                        gapComposer.startMovableGroup(1420119555, function12.invoke(obj8));
                        Function2 function2 = (Function2) mutableScatterMap.get(obj8);
                        if (function2 == null) {
                            gapComposer.startReplaceGroup(1074069702);
                            z3 = false;
                        } else {
                            z3 = false;
                            gapComposer.startReplaceGroup(1420120731);
                            function2.invoke(gapComposer, 0);
                        }
                        gapComposer.end(z3);
                        gapComposer.end(z3);
                    }
                    gapComposer.end(false);
                    gapComposer.end(z2);
                } else {
                    if (Intrinsics.areEqual(snapshotStateList2.get(i4), parcelableSnapshotMutableState2.getValue())) {
                        z = true;
                        if (i4 != snapshotStateList2.size() - 1) {
                        }
                        value = parcelableSnapshotMutableState.getValue();
                        zChanged = gapComposer2.changed(value);
                        objRememberedValue = gapComposer2.rememberedValue();
                        if (!zChanged) {
                            if (value == null) {
                            }
                            gapComposer2.updateRememberedValue(objRememberedValue);
                            pendingAnimatedContentTransitionScope = (PendingAnimatedContentTransitionScope) objRememberedValue;
                            zChanged2 = gapComposer2.changed(pendingAnimatedContentTransitionScope) | ((i8 & 458752) != 131072 ? z : false);
                            objRememberedValue2 = gapComposer2.rememberedValue();
                            if (!zChanged2) {
                                if (pendingAnimatedContentTransitionScope == 0) {
                                }
                                gapComposer2.updateRememberedValue(objRememberedValue2);
                                MutableContentTransform mutableContentTransform3 = (MutableContentTransform) objRememberedValue2;
                                if (!mutableScatterMap2.contains(parcelableSnapshotMutableState2.getValue())) {
                                    gapComposer2.startReplaceGroup(-301762767);
                                    mutableScatterMap2.clear();
                                    size = snapshotStateList2.size();
                                    i2 = 0;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl32 = pendingAnimatedContentTransitionScope;
                                    while (i2 < size) {
                                    }
                                    mutableScatterMap = mutableScatterMap2;
                                    function14 = function15;
                                    animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl2;
                                    obj = obj3;
                                    z2 = z;
                                    obj2 = animatedContentTransitionScopeImpl32;
                                    gapComposer2.end(false);
                                    zChanged3 = gapComposer2.changed(transition.getSegment()) | gapComposer2.changed(obj2) | gapComposer2.changed(animatedContentTransitionScopeImpl);
                                    objRememberedValue3 = gapComposer2.rememberedValue();
                                    if (!zChanged3) {
                                        if (obj2 == null) {
                                        }
                                        objRememberedValue3 = (ContentTransform) function14.invoke(obj2);
                                        gapComposer2.updateRememberedValue(objRememberedValue3);
                                        ContentTransform contentTransform2 = (ContentTransform) objRememberedValue3;
                                        transition2 = animatedContentTransitionScopeImpl.transition;
                                        zChanged4 = gapComposer2.changed(animatedContentTransitionScopeImpl);
                                        objRememberedValue4 = gapComposer2.rememberedValue();
                                        if (!zChanged4) {
                                            objRememberedValue4 = Stack.mutableStateOf$default(Boolean.FALSE);
                                            gapComposer2.updateRememberedValue(objRememberedValue4);
                                            MutableState mutableState2 = (MutableState) objRememberedValue4;
                                            MutableState mutableStateRememberUpdatedState2 = Stack.rememberUpdatedState(contentTransform2.sizeTransform, gapComposer2);
                                            if (!Intrinsics.areEqual(transition2.transitionState.getCurrentState(), transition2.targetState$delegate.getValue())) {
                                            }
                                            zBooleanValue = ((Boolean) mutableState2.getValue()).booleanValue();
                                            Modifier modifier22 = Modifier.Companion.$$INSTANCE;
                                            if (zBooleanValue) {
                                            }
                                            Modifier modifierThen2 = modifier.then(modifier22.then(new AnimatedContentTransitionScopeImpl.SizeModifierElement(deferredAnimation, mutableStateRememberUpdatedState2, animatedContentTransitionScopeImpl)));
                                            objRememberedValue5 = gapComposer.rememberedValue();
                                            if (objRememberedValue5 == obj) {
                                            }
                                            AnimatedContentMeasurePolicy animatedContentMeasurePolicy2 = (AnimatedContentMeasurePolicy) objRememberedValue5;
                                            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                                            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen2);
                                            ComposeUiNode.Companion.getClass();
                                            gapComposer.startReusableNode();
                                            if (gapComposer.inserting) {
                                            }
                                            Stack.m390setimpl(gapComposer, animatedContentMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                                            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                            Stack.m386initimpl(gapComposer, Integer.valueOf(iHashCode2));
                                            Stack.m389reconcileimpl(gapComposer);
                                            Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                                            gapComposer.startReplaceGroup(758586195);
                                            size2 = snapshotStateList2.size();
                                            while (i3 < size2) {
                                            }
                                            gapComposer.end(false);
                                            gapComposer.end(z2);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        z = true;
                    }
                    Intrinsics.areEqual(parcelableSnapshotMutableState2.getValue(), snapshotStateList2.get(i4));
                    snapshotStateList2.remove(i4);
                    snapshotStateList2.add(parcelableSnapshotMutableState2.getValue());
                    value = parcelableSnapshotMutableState.getValue();
                    zChanged = gapComposer2.changed(value);
                    objRememberedValue = gapComposer2.rememberedValue();
                    if (!zChanged) {
                    }
                }
            }
        } else {
            function14 = function15;
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda15(transition, modifier, function14, alignment, function12, function13, composableLambdaImpl, i, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x055e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x07aa  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x07ad  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x07f1  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0816  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x085c  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x08e8  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0918  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x093a  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x095e  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0964  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x099b  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x09a6  */
    /* JADX WARN: Removed duplicated region for block: B:472:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d5  */
    /* JADX WARN: Type inference failed for: r9v33, types: [androidx.compose.runtime.internal.ComposableLambdaImpl] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AnimatedEnterExitImpl(Transition transition, Function1 function1, Modifier modifier, EnterTransitionImpl enterTransitionImpl, ExitTransitionImpl exitTransitionImpl, Function2 function2, MutableTransform mutableTransform, boolean z, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        boolean z2;
        int i3;
        Modifier modifier2;
        boolean z3;
        ComposableLambdaImpl composableLambdaImpl2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        boolean z4;
        int i4;
        boolean z5;
        Object objRememberedValue;
        TransitionInstance transitionInstance;
        boolean zChanged;
        Object objRememberedValue2;
        boolean z6;
        Object objRememberedValue3;
        SharedMutableTransformState sharedMutableTransformState;
        boolean z7;
        boolean z8;
        boolean zChanged2;
        Object objRememberedValue4;
        boolean zChangedInstance;
        Object objRememberedValue5;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState;
        TagPayloadReader tagPayloadReader;
        boolean zChanged3;
        Object objRememberedValue6;
        Object currentState;
        Object value;
        EnterExitState enterExitState;
        EnterExitState enterExitState2;
        boolean zChanged4;
        Object objRememberedValue7;
        SharedMutableTransformState sharedMutableTransformState2;
        VeilConfig veilConfig;
        ExitTransitionImpl exitTransitionImpl2;
        MutableState mutableStateRememberUpdatedState;
        boolean zChanged5;
        Object objRememberedValue8;
        Function2 function22;
        Object objRememberedValue9;
        MutableState mutableState;
        boolean zChangedInstance2;
        Object objRememberedValue10;
        boolean z9;
        Object objRememberedValue11;
        Object objRememberedValue12;
        EnterExitTransitionConfig enterExitTransitionConfig;
        ChangeSizeConfig changeSizeConfig;
        VeilConfig veilConfig2;
        EnterExitTransitionConfig enterExitTransitionConfig2;
        TransitionInstance transitionInstance2;
        ChangeSizeConfig changeSizeConfig2;
        boolean z10;
        EnterExitTransitionConfig enterExitTransitionConfig3;
        SharedMutableTransformState sharedMutableTransformState3;
        boolean z11;
        boolean z12;
        TwoWayConverterImpl twoWayConverterImpl;
        NeverEqualPolicy neverEqualPolicy;
        VeilConfig veilConfig3;
        ChangeSizeConfig changeSizeConfig3;
        TransitionInstance transitionInstance3;
        Transition.DeferredAnimation deferredAnimation;
        Transition.DeferredAnimation deferredAnimation2;
        Transition.DeferredAnimation deferredAnimation3;
        ChangeSizeConfig changeSizeConfig4;
        boolean z13;
        ColorSpace colorSpaceM483getColorSpaceimpl;
        ExitTransitionImpl exitTransitionImpl3;
        Modifier modifier3;
        SharedMutableTransformState sharedMutableTransformState4;
        Modifier modifier4;
        boolean zBooleanValue;
        boolean z14;
        boolean z15;
        Transition.DeferredAnimation deferredAnimation4;
        boolean z16;
        Transition.DeferredAnimation deferredAnimation5;
        boolean z17;
        Transition.DeferredAnimation deferredAnimation6;
        Transition.DeferredAnimation deferredAnimation7;
        Transition.DeferredAnimation deferredAnimationCreateDeferredAnimation;
        boolean zChangedInstance3;
        Object objRememberedValue13;
        ExitTransitionImpl exitTransitionImpl4;
        SharedMutableTransformState sharedMutableTransformState5;
        boolean zChanged6;
        Object objRememberedValue14;
        Object objRememberedValue15;
        boolean z18;
        ComposableLambdaImpl composableLambdaImpl3;
        EnterExitState enterExitStateTargetEnterExit;
        ComposableLambdaImpl composableLambdaImpl4;
        ComposableLambdaImpl composableLambdaImpl5 = composableLambdaImpl;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(978633943);
        int i5 = (i & 6) == 0 ? (gapComposer.changed(transition) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i5 |= gapComposer.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= gapComposer.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= gapComposer.changed(enterTransitionImpl) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i5 |= gapComposer.changed(exitTransitionImpl) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i5 |= gapComposer.changedInstance(function2) ? 131072 : 65536;
        }
        int i6 = i5 | 1572864;
        if ((12582912 & i) == 0) {
            i6 |= gapComposer.changedInstance(mutableTransform) ? 8388608 : 4194304;
        }
        int i7 = i2 & 256;
        if (i7 == 0) {
            if ((100663296 & i) == 0) {
                z2 = z;
                i6 |= gapComposer.changed(z2) ? 67108864 : 33554432;
            }
            if ((805306368 & i) == 0) {
                i6 |= gapComposer.changedInstance(composableLambdaImpl5) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
            }
            i3 = i6;
            if (gapComposer.shouldExecute(i3 & 1, (306783379 & i6) == 306783378)) {
                modifier2 = modifier;
                gapComposer.skipToGroupEnd();
                z3 = z2;
                composableLambdaImpl2 = composableLambdaImpl5;
            } else {
                boolean z19 = i7 != 0 ? false : z2;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = transition.pendingTargetState$delegate;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = transition.targetState$delegate;
                TagPayloadReader tagPayloadReader2 = transition.transitionState;
                Object value2 = parcelableSnapshotMutableState2.getValue();
                if (z19 || ((Boolean) function1.invoke(parcelableSnapshotMutableState3.getValue())).booleanValue() || ((Boolean) function1.invoke(tagPayloadReader2.getCurrentState())).booleanValue() || ((value2 != null && ((Boolean) function1.invoke(value2)).booleanValue()) || transition.isSeeking() || transition.getHasInitialValueAnimations())) {
                    gapComposer.startReplaceGroup(246708267);
                    int i8 = i3 & 14;
                    int i9 = i8 | 48;
                    z4 = z19;
                    int i10 = i9 & 14;
                    boolean z20 = ((i10 ^ 6) > 4 && gapComposer.changed(transition)) || (i9 & 6) == 4;
                    Object objRememberedValue16 = gapComposer.rememberedValue();
                    NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
                    if (z20 || objRememberedValue16 == neverEqualPolicy2) {
                        objRememberedValue16 = tagPayloadReader2.getCurrentState();
                        gapComposer.updateRememberedValue(objRememberedValue16);
                    }
                    if (transition.isSeeking()) {
                        objRememberedValue16 = tagPayloadReader2.getCurrentState();
                    }
                    gapComposer.startReplaceGroup(-1260162954);
                    EnterExitState enterExitStateTargetEnterExit2 = targetEnterExit(transition, function1, objRememberedValue16, gapComposer);
                    gapComposer.end(false);
                    Object value3 = parcelableSnapshotMutableState3.getValue();
                    gapComposer.startReplaceGroup(-1260162954);
                    EnterExitState enterExitStateTargetEnterExit3 = targetEnterExit(transition, function1, value3, gapComposer);
                    gapComposer.end(false);
                    int i11 = i10 | 3072;
                    int i12 = (i11 & 14) ^ 6;
                    if (i12 <= 4 || !gapComposer.changed(transition)) {
                        i4 = i11;
                        if ((i4 & 6) != 4) {
                            z5 = false;
                        }
                        objRememberedValue = gapComposer.rememberedValue();
                        if (!z5 || objRememberedValue == neverEqualPolicy2) {
                            objRememberedValue = new TransitionInstance(new MutableTransitionState(enterExitStateTargetEnterExit2), transition, transition.label + " > EnterExitTransition");
                            gapComposer.updateRememberedValue(objRememberedValue);
                        }
                        transitionInstance = (TransitionInstance) objRememberedValue;
                        zChanged = ((i12 <= 4 && gapComposer.changed(transition)) || (i4 & 6) == 4) | gapComposer.changed(transitionInstance);
                        objRememberedValue2 = gapComposer.rememberedValue();
                        if (zChanged || objRememberedValue2 == neverEqualPolicy2) {
                            objRememberedValue2 = new BackHandlerKt$$ExternalSyntheticLambda2(transition, transitionInstance, (byte) 5);
                            gapComposer.updateRememberedValue(objRememberedValue2);
                        }
                        Stack.DisposableEffect(transitionInstance, (Function1) objRememberedValue2, gapComposer);
                        if (transition.isSeeking()) {
                            transitionInstance.updateTarget$animation_core(enterExitStateTargetEnterExit3);
                            transitionInstance.isSeeking$delegate.setValue(Boolean.FALSE);
                        } else {
                            transitionInstance.seek(enterExitStateTargetEnterExit2, enterExitStateTargetEnterExit3);
                        }
                        if (transition.isSeeking()) {
                            gapComposer.startReplaceGroup(782386797);
                            Object value4 = transition.pendingTargetState$delegate.getValue();
                            if (value4 == null) {
                                gapComposer.startReplaceGroup(782437481);
                                gapComposer.end(false);
                                enterExitStateTargetEnterExit = null;
                            } else {
                                gapComposer.startReplaceGroup(782437482);
                                gapComposer.startReplaceGroup(-1260162954);
                                enterExitStateTargetEnterExit = targetEnterExit(transition, function1, value4, gapComposer);
                                gapComposer.end(false);
                                gapComposer.end(false);
                            }
                            TagPayloadReader tagPayloadReader3 = transitionInstance.transitionState;
                            ParcelableSnapshotMutableState parcelableSnapshotMutableState4 = transitionInstance.targetState$delegate;
                            ParcelableSnapshotMutableState parcelableSnapshotMutableState5 = transitionInstance.pendingTargetState$delegate;
                            Object value5 = parcelableSnapshotMutableState5.getValue();
                            boolean z21 = value5 != null && enterExitStateTargetEnterExit == null && Intrinsics.areEqual(parcelableSnapshotMutableState4.getValue(), tagPayloadReader3.getCurrentState());
                            parcelableSnapshotMutableState5.setValue(enterExitStateTargetEnterExit);
                            if (z21) {
                                transitionInstance.segment$delegate.setValue(new Transition.SegmentImpl(value5, parcelableSnapshotMutableState4.getValue()));
                                tagPayloadReader3.setCurrentState$animation_core(value5);
                                if (transitionInstance.startTimeNanos$delegate.getLongValue() == Long.MIN_VALUE) {
                                    transitionInstance.setUpdateChildrenNeeded(true);
                                }
                                SnapshotStateList snapshotStateList = transitionInstance._animations;
                                int size = snapshotStateList.size();
                                for (int i13 = 0; i13 < size; i13++) {
                                    ((Transition.TransitionAnimationState) snapshotStateList.get(i13)).resetSnapValue$delegate.setFloatValue(-2.0f);
                                }
                            }
                            gapComposer.end(false);
                        } else {
                            gapComposer.startReplaceGroup(782538635);
                            gapComposer.end(false);
                        }
                        z6 = i8 != 4;
                        objRememberedValue3 = gapComposer.rememberedValue();
                        if (!z6 || objRememberedValue3 == neverEqualPolicy2) {
                            objRememberedValue3 = new SharedMutableTransformState();
                            gapComposer.updateRememberedValue(objRememberedValue3);
                        }
                        sharedMutableTransformState = (SharedMutableTransformState) objRememberedValue3;
                        if (mutableTransform != null) {
                            sharedMutableTransformState.getClass();
                        }
                        sharedMutableTransformState.mutableData = mutableTransform;
                        SystemBarStyle$Companion$$ExternalSyntheticLambda0 systemBarStyle$Companion$$ExternalSyntheticLambda0 = EnterExitTransitionKt.NeutralSlideOffset;
                        ParcelableSnapshotMutableState parcelableSnapshotMutableState6 = sharedMutableTransformState.mutationPhase$delegate;
                        gapComposer.startReplaceGroup(-31257052);
                        gapComposer.end(false);
                        z7 = transitionInstance.pendingTargetState$delegate.getValue() == null && sharedMutableTransformState.mutableData != null;
                        z8 = transitionInstance.transitionState.getCurrentState() != transitionInstance.targetState$delegate.getValue();
                        MutationPhase mutationPhase$animation = sharedMutableTransformState.getMutationPhase$animation();
                        MutationPhase mutationPhase = MutationPhase.MutatingPendingCatchUp;
                        MutationPhase mutationPhase2 = MutationPhase.Mutating;
                        MutationPhase mutationPhase3 = MutationPhase.Handoff;
                        if (z7) {
                            if (mutationPhase$animation == mutationPhase || mutationPhase$animation == MutationPhase.MutatingCatchingUp || mutationPhase$animation == mutationPhase2) {
                                parcelableSnapshotMutableState6.setValue(mutationPhase3);
                                VelocityTracker velocityTracker = sharedMutableTransformState.scaleVelocityTracker;
                                float fFloatValue = CropImageView.DEFAULT_ASPECT_RATIO;
                                if (velocityTracker != null) {
                                    float fM819getXimpl = Velocity.m819getXimpl(velocityTracker.m595calculateVelocity9UxMQ8M());
                                    Float fValueOf = Float.valueOf(fM819getXimpl);
                                    if (Float.isNaN(fM819getXimpl)) {
                                        fValueOf = null;
                                    }
                                    float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : 0.0f;
                                    sharedMutableTransformState.scaleHandoffVelocity = new AnimationVector1D(fFloatValue2);
                                    float fM819getXimpl2 = Velocity.m819getXimpl(0L);
                                    Float fValueOf2 = Float.valueOf(fM819getXimpl2);
                                    if (Float.isNaN(fM819getXimpl2)) {
                                        fValueOf2 = null;
                                    }
                                    float fFloatValue3 = fValueOf2 != null ? fValueOf2.floatValue() : 0.0f;
                                    float fM820getYimpl = Velocity.m820getYimpl(0L);
                                    Float fValueOf3 = Float.valueOf(fM820getYimpl);
                                    if (Float.isNaN(fM820getYimpl)) {
                                        fValueOf3 = null;
                                    }
                                    if (fValueOf3 != null) {
                                        fFloatValue = fValueOf3.floatValue();
                                    }
                                    sharedMutableTransformState.slideHandoffVelocity = new AnimationVector2D(fFloatValue3, fFloatValue);
                                }
                            }
                        } else if (mutationPhase$animation == MutationPhase.Idle || mutationPhase$animation == mutationPhase3) {
                            sharedMutableTransformState.transformScope.reset();
                            if (z8) {
                                mutationPhase = mutationPhase2;
                            }
                            parcelableSnapshotMutableState6.setValue(mutationPhase);
                            sharedMutableTransformState.scaleHandoffVelocity = null;
                            sharedMutableTransformState.slideHandoffVelocity = null;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z7);
                        zChanged2 = gapComposer.changed(z7) | gapComposer.changed(z8) | gapComposer.changedInstance(sharedMutableTransformState);
                        objRememberedValue4 = gapComposer.rememberedValue();
                        if (!zChanged2 || objRememberedValue4 == neverEqualPolicy2) {
                            objRememberedValue4 = new EnterExitTransitionKt$trackActiveMutableState$1$1(z7, z8, sharedMutableTransformState, null);
                            gapComposer.updateRememberedValue(objRememberedValue4);
                        }
                        Stack.LaunchedEffect(gapComposer, boolValueOf, (Function2) objRememberedValue4);
                        zChangedInstance = gapComposer.changedInstance(sharedMutableTransformState);
                        objRememberedValue5 = gapComposer.rememberedValue();
                        if (!zChangedInstance || objRememberedValue5 == neverEqualPolicy2) {
                            objRememberedValue5 = new SliderState$$ExternalSyntheticLambda0((byte) 3, sharedMutableTransformState);
                            gapComposer.updateRememberedValue(objRememberedValue5);
                        }
                        EnterExitTransitionKt.DeferredTransitionCleanupEffect(transitionInstance, (Function0) objRememberedValue5, gapComposer, 0);
                        parcelableSnapshotMutableState = transitionInstance.targetState$delegate;
                        tagPayloadReader = transitionInstance.transitionState;
                        zChanged3 = gapComposer.changed(transitionInstance);
                        objRememberedValue6 = gapComposer.rememberedValue();
                        if (!zChanged3 || objRememberedValue6 == neverEqualPolicy2) {
                            objRememberedValue6 = Stack.mutableStateOf$default(enterTransitionImpl);
                            gapComposer.updateRememberedValue(objRememberedValue6);
                        }
                        MutableState mutableState2 = (MutableState) objRememberedValue6;
                        currentState = tagPayloadReader.getCurrentState();
                        value = parcelableSnapshotMutableState.getValue();
                        enterExitState = EnterExitState.PostExit;
                        enterExitState2 = EnterExitState.Visible;
                        if (currentState == value || tagPayloadReader.getCurrentState() != enterExitState2) {
                            if (parcelableSnapshotMutableState.getValue() != enterExitState) {
                                mutableState2.setValue(((EnterTransitionImpl) mutableState2.getValue()).plus(EnterTransitionImpl.None.plus(enterTransitionImpl)));
                            }
                        } else if (transitionInstance.isSeeking()) {
                            mutableState2.setValue(enterTransitionImpl);
                        } else {
                            mutableState2.setValue(EnterTransitionImpl.None);
                        }
                        EnterTransitionImpl enterTransitionImpl2 = (EnterTransitionImpl) mutableState2.getValue();
                        zChanged4 = gapComposer.changed(transitionInstance);
                        objRememberedValue7 = gapComposer.rememberedValue();
                        if (!zChanged4 || objRememberedValue7 == neverEqualPolicy2) {
                            objRememberedValue7 = Stack.mutableStateOf$default(exitTransitionImpl);
                            gapComposer.updateRememberedValue(objRememberedValue7);
                        }
                        MutableState mutableState3 = (MutableState) objRememberedValue7;
                        if (tagPayloadReader.getCurrentState() == parcelableSnapshotMutableState.getValue() || tagPayloadReader.getCurrentState() != enterExitState2) {
                            if (parcelableSnapshotMutableState.getValue() == enterExitState2) {
                                if (sharedMutableTransformState.isMutating()) {
                                    exitTransitionImpl2 = (ExitTransitionImpl) mutableState3.getValue();
                                    sharedMutableTransformState2 = sharedMutableTransformState;
                                } else {
                                    EnterExitTransitionConfig enterExitTransitionConfig4 = ((ExitTransitionImpl) mutableState3.getValue()).config;
                                    FadeConfig fadeConfig = ((ExitTransitionImpl) mutableState3.getValue()).config.fade;
                                    FadeConfig fadeConfig2 = fadeConfig != null ? new FadeConfig(1.0f, fadeConfig.animationSpec) : null;
                                    ScaleConfig scaleConfig = ((ExitTransitionImpl) mutableState3.getValue()).config.scale;
                                    ScaleConfig scaleConfig2 = scaleConfig != null ? new ScaleConfig(1.0f, scaleConfig.transformOrigin, scaleConfig.animationSpec) : null;
                                    SlideConfig slideConfig = ((ExitTransitionImpl) mutableState3.getValue()).config.slide;
                                    SlideConfig slideConfig2 = slideConfig != null ? new SlideConfig(EnterExitTransitionKt.NeutralSlideOffset, slideConfig.animationSpec) : null;
                                    ChangeSizeConfig changeSizeConfig5 = ((ExitTransitionImpl) mutableState3.getValue()).config.changeSize;
                                    ChangeSizeConfig changeSizeConfig6 = changeSizeConfig5 != null ? new ChangeSizeConfig(changeSizeConfig5.alignment, EnterExitTransitionKt.NeutralChangeSize, changeSizeConfig5.animationSpec, changeSizeConfig5.clip) : null;
                                    VeilConfig veilConfig4 = ((ExitTransitionImpl) mutableState3.getValue()).config.veil;
                                    sharedMutableTransformState2 = sharedMutableTransformState;
                                    if (veilConfig4 != null) {
                                        long j = veilConfig4.initialColor;
                                        veilConfig = new VeilConfig(j, j, veilConfig4.animationSpec, veilConfig4.matchParentSize);
                                    } else {
                                        veilConfig = null;
                                    }
                                    exitTransitionImpl2 = new ExitTransitionImpl(new EnterExitTransitionConfig(fadeConfig2, slideConfig2, changeSizeConfig6, scaleConfig2, veilConfig, enterExitTransitionConfig4.hold, enterExitTransitionConfig4.effectsMap));
                                }
                                mutableState3.setValue(exitTransitionImpl2.plus(ExitTransitionImpl.None).plus(exitTransitionImpl));
                            }
                            ExitTransitionImpl exitTransitionImpl5 = (ExitTransitionImpl) mutableState3.getValue();
                            mutableStateRememberUpdatedState = Stack.rememberUpdatedState(function2, gapComposer);
                            Object objInvoke = function2.invoke(tagPayloadReader.getCurrentState(), parcelableSnapshotMutableState.getValue());
                            zChanged5 = gapComposer.changed(transitionInstance) | gapComposer.changed(mutableStateRememberUpdatedState);
                            objRememberedValue8 = gapComposer.rememberedValue();
                            if (zChanged5 || objRememberedValue8 == neverEqualPolicy2) {
                                objRememberedValue8 = new RealImageLoader.AnonymousClass2(transitionInstance, mutableStateRememberUpdatedState, null, (byte) 1);
                                gapComposer.updateRememberedValue(objRememberedValue8);
                            }
                            function22 = (Function2) objRememberedValue8;
                            objRememberedValue9 = gapComposer.rememberedValue();
                            if (objRememberedValue9 == neverEqualPolicy2) {
                                objRememberedValue9 = Stack.mutableStateOf$default(objInvoke);
                                gapComposer.updateRememberedValue(objRememberedValue9);
                            }
                            mutableState = (MutableState) objRememberedValue9;
                            zChangedInstance2 = gapComposer.changedInstance(function22);
                            objRememberedValue10 = gapComposer.rememberedValue();
                            if (!zChangedInstance2 || objRememberedValue10 == neverEqualPolicy2) {
                                objRememberedValue10 = new SnapshotStateKt__ProduceStateKt$produceState$1$1(function22, mutableState, null, (byte) 0);
                                gapComposer.updateRememberedValue(objRememberedValue10);
                            }
                            Stack.LaunchedEffect(gapComposer, Unit.INSTANCE, (Function2) objRememberedValue10);
                            if (tagPayloadReader.getCurrentState() != enterExitState && parcelableSnapshotMutableState.getValue() == enterExitState && ((Boolean) mutableState.getValue()).booleanValue()) {
                                gapComposer.startReplaceGroup(250085035);
                                z18 = false;
                                gapComposer.end(false);
                                modifier2 = modifier;
                                composableLambdaImpl3 = composableLambdaImpl;
                            } else {
                                gapComposer.startReplaceGroup(248647379);
                                z9 = i8 != 4;
                                objRememberedValue11 = gapComposer.rememberedValue();
                                if (!z9 || objRememberedValue11 == neverEqualPolicy2) {
                                    objRememberedValue11 = new AnimatedVisibilityScopeImpl();
                                    gapComposer.updateRememberedValue(objRememberedValue11);
                                }
                                AnimatedVisibilityScopeImpl animatedVisibilityScopeImpl = (AnimatedVisibilityScopeImpl) objRememberedValue11;
                                TwoWayConverterImpl twoWayConverterImpl2 = ArcSplineKt.IntOffsetToVector;
                                objRememberedValue12 = gapComposer.rememberedValue();
                                if (objRememberedValue12 == neverEqualPolicy2) {
                                    objRememberedValue12 = new ScrollKt$$ExternalSyntheticLambda0((byte) 7);
                                    gapComposer.updateRememberedValue(objRememberedValue12);
                                }
                                Function0 function0 = (Function0) objRememberedValue12;
                                gapComposer.startReplaceGroup(1018346543);
                                gapComposer.end(false);
                                gapComposer.startReplaceGroup(1018554181);
                                gapComposer.end(false);
                                gapComposer.startReplaceGroup(1018736678);
                                gapComposer.end(false);
                                enterExitTransitionConfig = enterTransitionImpl2.config;
                                changeSizeConfig = enterExitTransitionConfig.changeSize;
                                veilConfig2 = enterExitTransitionConfig.veil;
                                if (veilConfig2 == null || exitTransitionImpl5.config.veil != null) {
                                    enterExitTransitionConfig2 = enterExitTransitionConfig;
                                    transitionInstance2 = transitionInstance;
                                    changeSizeConfig2 = changeSizeConfig;
                                } else {
                                    enterExitTransitionConfig2 = enterExitTransitionConfig;
                                    transitionInstance2 = transitionInstance;
                                    changeSizeConfig2 = changeSizeConfig;
                                    if (ULong.m1869equalsimpl0(sharedMutableTransformState2.lastVeil, 0L)) {
                                        z10 = false;
                                    }
                                    enterExitTransitionConfig3 = enterExitTransitionConfig2;
                                    if (enterExitTransitionConfig3.slide == null && exitTransitionImpl5.config.slide == null) {
                                        sharedMutableTransformState3 = sharedMutableTransformState2;
                                        if (IntOffset.m804equalsimpl0(sharedMutableTransformState2.lastSlide, 0L)) {
                                            z11 = false;
                                        }
                                        z12 = (changeSizeConfig2 == null && exitTransitionImpl5.config.changeSize == null) ? false : true;
                                        if (z11) {
                                            twoWayConverterImpl = twoWayConverterImpl2;
                                            neverEqualPolicy = neverEqualPolicy2;
                                            veilConfig3 = veilConfig2;
                                            changeSizeConfig3 = changeSizeConfig2;
                                            transitionInstance3 = transitionInstance2;
                                            gapComposer.startReplaceGroup(1019392390);
                                            gapComposer.end(false);
                                            deferredAnimation = null;
                                        } else {
                                            gapComposer.startReplaceGroup(1019286587);
                                            Object objRememberedValue17 = gapComposer.rememberedValue();
                                            if (objRememberedValue17 == neverEqualPolicy2) {
                                                objRememberedValue17 = "Built-in slide";
                                                gapComposer.updateRememberedValue("Built-in slide");
                                            }
                                            String str = (String) objRememberedValue17;
                                            changeSizeConfig3 = changeSizeConfig2;
                                            veilConfig3 = veilConfig2;
                                            neverEqualPolicy = neverEqualPolicy2;
                                            transitionInstance3 = transitionInstance2;
                                            Transition.DeferredAnimation deferredAnimationCreateDeferredAnimation2 = ArcSplineKt.createDeferredAnimation(transitionInstance3, twoWayConverterImpl2, str, gapComposer, 384, 0);
                                            twoWayConverterImpl = twoWayConverterImpl2;
                                            gapComposer.end(false);
                                            deferredAnimation = deferredAnimationCreateDeferredAnimation2;
                                        }
                                        if (z12) {
                                            gapComposer.startReplaceGroup(1019595005);
                                            gapComposer.end(false);
                                            deferredAnimation2 = null;
                                        } else {
                                            gapComposer.startReplaceGroup(1019484181);
                                            TwoWayConverterImpl twoWayConverterImpl3 = ArcSplineKt.IntSizeToVector;
                                            Object objRememberedValue18 = gapComposer.rememberedValue();
                                            if (objRememberedValue18 == neverEqualPolicy) {
                                                objRememberedValue18 = "Built-in shrink/expand";
                                                gapComposer.updateRememberedValue("Built-in shrink/expand");
                                            }
                                            Transition.DeferredAnimation deferredAnimationCreateDeferredAnimation3 = ArcSplineKt.createDeferredAnimation(transitionInstance3, twoWayConverterImpl3, (String) objRememberedValue18, gapComposer, 384, 0);
                                            gapComposer.end(false);
                                            deferredAnimation2 = deferredAnimationCreateDeferredAnimation3;
                                        }
                                        if (z12) {
                                            gapComposer.startReplaceGroup(1019839037);
                                            gapComposer.end(false);
                                            deferredAnimation3 = null;
                                        } else {
                                            gapComposer.startReplaceGroup(1019668631);
                                            Object objRememberedValue19 = gapComposer.rememberedValue();
                                            if (objRememberedValue19 == neverEqualPolicy) {
                                                objRememberedValue19 = "Built-in InterruptionHandlingOffset";
                                                gapComposer.updateRememberedValue("Built-in InterruptionHandlingOffset");
                                            }
                                            Transition.DeferredAnimation deferredAnimationCreateDeferredAnimation4 = ArcSplineKt.createDeferredAnimation(transitionInstance3, twoWayConverterImpl, (String) objRememberedValue19, gapComposer, 384, 0);
                                            gapComposer.end(false);
                                            deferredAnimation3 = deferredAnimationCreateDeferredAnimation4;
                                        }
                                        z13 = (changeSizeConfig3 == null && !changeSizeConfig3.clip) || !(((changeSizeConfig4 = exitTransitionImpl5.config.changeSize) == null || changeSizeConfig4.clip) && z12);
                                        if (veilConfig3 == null || (colorSpaceM483getColorSpaceimpl = Color.m483getColorSpaceimpl(veilConfig3.initialColor)) == null) {
                                            if (veilConfig3 == null) {
                                                colorSpaceM483getColorSpaceimpl = Color.m483getColorSpaceimpl(veilConfig3.targetColor);
                                            } else {
                                                VeilConfig veilConfig5 = exitTransitionImpl5.config.veil;
                                                colorSpaceM483getColorSpaceimpl = veilConfig5 != null ? Color.m483getColorSpaceimpl(veilConfig5.initialColor) : null;
                                                if (colorSpaceM483getColorSpaceimpl == null) {
                                                    VeilConfig veilConfig6 = exitTransitionImpl5.config.veil;
                                                    colorSpaceM483getColorSpaceimpl = veilConfig6 != null ? Color.m483getColorSpaceimpl(veilConfig6.targetColor) : null;
                                                    if (colorSpaceM483getColorSpaceimpl == null) {
                                                        colorSpaceM483getColorSpaceimpl = ColorSpaces.Srgb;
                                                    }
                                                }
                                            }
                                        }
                                        Modifier modifier5 = Modifier.Companion.$$INSTANCE;
                                        if (z10) {
                                            exitTransitionImpl3 = exitTransitionImpl5;
                                            modifier3 = modifier5;
                                            sharedMutableTransformState4 = sharedMutableTransformState3;
                                            gapComposer.startReplaceGroup(1020676162);
                                            gapComposer.end(false);
                                            modifier4 = modifier3;
                                        } else {
                                            gapComposer.startReplaceGroup(1020378035);
                                            CallsKt$await$2$1 callsKt$await$2$1 = new CallsKt$await$2$1((byte) 1, colorSpaceM483getColorSpaceimpl);
                                            modifier3 = modifier5;
                                            TwoWayConverterImpl twoWayConverterImpl4 = new TwoWayConverterImpl(ColorVectorConverterKt$ColorToVector$1$1.INSTANCE, callsKt$await$2$1);
                                            Object objRememberedValue20 = gapComposer.rememberedValue();
                                            if (objRememberedValue20 == neverEqualPolicy) {
                                                objRememberedValue20 = "Built-in veil";
                                                gapComposer.updateRememberedValue("Built-in veil");
                                            }
                                            Modifier veilModifierElement = new VeilModifierElement(transitionInstance3, ArcSplineKt.createDeferredAnimation(transitionInstance3, twoWayConverterImpl4, (String) objRememberedValue20, gapComposer, 384, 0), enterTransitionImpl2, exitTransitionImpl5, sharedMutableTransformState3);
                                            exitTransitionImpl3 = exitTransitionImpl5;
                                            sharedMutableTransformState4 = sharedMutableTransformState3;
                                            gapComposer.end(false);
                                            modifier4 = veilModifierElement;
                                        }
                                        if (veilConfig3 == null) {
                                            zBooleanValue = veilConfig3.matchParentSize;
                                        } else {
                                            VeilConfig veilConfig7 = exitTransitionImpl3.config.veil;
                                            if (veilConfig7 != null) {
                                                zBooleanValue = veilConfig7.matchParentSize;
                                            } else {
                                                Boolean bool = sharedMutableTransformState4.mutableData != null ? Boolean.FALSE : null;
                                                zBooleanValue = bool != null ? bool.booleanValue() : false;
                                            }
                                        }
                                        TwoWayConverterImpl twoWayConverterImpl5 = ArcSplineKt.FloatToVector;
                                        z14 = (enterExitTransitionConfig3.fade != null && exitTransitionImpl3.config.fade == null && sharedMutableTransformState4.lastAlpha == 1.0f) ? false : true;
                                        z15 = (enterExitTransitionConfig3.scale != null && exitTransitionImpl3.config.scale == null && sharedMutableTransformState4.lastScale == 1.0f) ? false : true;
                                        if (z14) {
                                            gapComposer.startReplaceGroup(-1511688190);
                                            gapComposer.end(false);
                                            deferredAnimation4 = null;
                                        } else {
                                            gapComposer.startReplaceGroup(-1511857635);
                                            Object objRememberedValue21 = gapComposer.rememberedValue();
                                            if (objRememberedValue21 == neverEqualPolicy) {
                                                objRememberedValue21 = "Built-in alpha";
                                                gapComposer.updateRememberedValue("Built-in alpha");
                                            }
                                            Transition.DeferredAnimation deferredAnimationCreateDeferredAnimation5 = ArcSplineKt.createDeferredAnimation(transitionInstance3, twoWayConverterImpl5, (String) objRememberedValue21, gapComposer, 384, 0);
                                            gapComposer.end(false);
                                            deferredAnimation4 = deferredAnimationCreateDeferredAnimation5;
                                        }
                                        if (z15) {
                                            z16 = zBooleanValue;
                                            deferredAnimation5 = deferredAnimation4;
                                            z17 = false;
                                            gapComposer.startReplaceGroup(-1511451102);
                                            gapComposer.end(false);
                                            deferredAnimation6 = null;
                                        } else {
                                            gapComposer.startReplaceGroup(-1511620547);
                                            Object objRememberedValue22 = gapComposer.rememberedValue();
                                            if (objRememberedValue22 == neverEqualPolicy) {
                                                objRememberedValue22 = "Built-in scale";
                                                gapComposer.updateRememberedValue("Built-in scale");
                                            }
                                            z16 = zBooleanValue;
                                            deferredAnimation5 = deferredAnimation4;
                                            Transition.DeferredAnimation deferredAnimationCreateDeferredAnimation6 = ArcSplineKt.createDeferredAnimation(transitionInstance3, twoWayConverterImpl5, (String) objRememberedValue22, gapComposer, 384, 0);
                                            z17 = false;
                                            gapComposer.end(false);
                                            deferredAnimation6 = deferredAnimationCreateDeferredAnimation6;
                                        }
                                        if (z15) {
                                            deferredAnimation7 = deferredAnimation6;
                                            gapComposer.startReplaceGroup(-1511201118);
                                            gapComposer.end(z17);
                                            deferredAnimationCreateDeferredAnimation = null;
                                        } else {
                                            gapComposer.startReplaceGroup(-1511373446);
                                            deferredAnimation7 = deferredAnimation6;
                                            deferredAnimationCreateDeferredAnimation = ArcSplineKt.createDeferredAnimation(transitionInstance3, EnterExitTransitionKt.TransformOriginVectorConverter, "TransformOriginInterruptionHandling", gapComposer, 384, 0);
                                            gapComposer.end(z17);
                                        }
                                        zChangedInstance3 = gapComposer.changedInstance(deferredAnimation5) | gapComposer.changed(enterTransitionImpl2) | gapComposer.changed(exitTransitionImpl3) | gapComposer.changedInstance(sharedMutableTransformState4) | gapComposer.changedInstance(deferredAnimation7) | gapComposer.changed(transitionInstance3) | gapComposer.changedInstance(deferredAnimationCreateDeferredAnimation);
                                        objRememberedValue13 = gapComposer.rememberedValue();
                                        if (!zChangedInstance3 || objRememberedValue13 == neverEqualPolicy) {
                                            SharedMutableTransformState sharedMutableTransformState6 = sharedMutableTransformState4;
                                            exitTransitionImpl4 = exitTransitionImpl3;
                                            objRememberedValue13 = new EnterExitTransitionKt$$ExternalSyntheticLambda7(deferredAnimation5, sharedMutableTransformState6, deferredAnimation7, transitionInstance3, enterTransitionImpl2, exitTransitionImpl4, deferredAnimationCreateDeferredAnimation);
                                            sharedMutableTransformState5 = sharedMutableTransformState6;
                                            gapComposer.updateRememberedValue(objRememberedValue13);
                                        } else {
                                            sharedMutableTransformState5 = sharedMutableTransformState4;
                                            exitTransitionImpl4 = exitTransitionImpl3;
                                        }
                                        EnterExitTransitionKt$$ExternalSyntheticLambda7 enterExitTransitionKt$$ExternalSyntheticLambda7 = (EnterExitTransitionKt$$ExternalSyntheticLambda7) objRememberedValue13;
                                        Modifier modifier6 = !z16 ? modifier4 : modifier3;
                                        zChanged6 = gapComposer.changed(z13) | gapComposer.changed(function0);
                                        objRememberedValue14 = gapComposer.rememberedValue();
                                        if (!zChanged6 || objRememberedValue14 == neverEqualPolicy) {
                                            objRememberedValue14 = new NavigationRailKt$$ExternalSyntheticLambda10((byte) 1, function0, z13);
                                            gapComposer.updateRememberedValue(objRememberedValue14);
                                        }
                                        Modifier modifierThen = modifier6.then(ColorKt.graphicsLayer(modifier3, (Function1) objRememberedValue14)).then(new EnterExitTransitionElement(transitionInstance3, deferredAnimation2, deferredAnimation3, deferredAnimation, enterTransitionImpl2, exitTransitionImpl4, sharedMutableTransformState5, function0, enterExitTransitionKt$$ExternalSyntheticLambda7)).then(z16 ? modifier4 : modifier3);
                                        gapComposer.startReplaceGroup(-130485473);
                                        gapComposer.end(false);
                                        modifier2 = modifier;
                                        Modifier modifierThen2 = modifier2.then(modifierThen.then(modifier3));
                                        objRememberedValue15 = gapComposer.rememberedValue();
                                        if (objRememberedValue15 == neverEqualPolicy) {
                                            objRememberedValue15 = new AnimatedEnterExitMeasurePolicy(animatedVisibilityScopeImpl);
                                            gapComposer.updateRememberedValue(objRememberedValue15);
                                        }
                                        AnimatedEnterExitMeasurePolicy animatedEnterExitMeasurePolicy = (AnimatedEnterExitMeasurePolicy) objRememberedValue15;
                                        int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                                        Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen2);
                                        ComposeUiNode.Companion.getClass();
                                        gapComposer.startReusableNode();
                                        if (gapComposer.inserting) {
                                            gapComposer.useNode();
                                        } else {
                                            gapComposer.createNode(LayoutNode.Constructor);
                                        }
                                        Stack.m390setimpl(gapComposer, animatedEnterExitMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                        Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                        Stack.m386initimpl(gapComposer, Integer.valueOf(iHashCode));
                                        Stack.m389reconcileimpl(gapComposer);
                                        Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                                        ?? r9 = composableLambdaImpl;
                                        r9.invoke(animatedVisibilityScopeImpl, gapComposer, Integer.valueOf((i3 >> 24) & 112));
                                        gapComposer.end(true);
                                        z18 = false;
                                        gapComposer.end(false);
                                        composableLambdaImpl3 = r9;
                                    } else {
                                        sharedMutableTransformState3 = sharedMutableTransformState2;
                                    }
                                    z11 = true;
                                    if (changeSizeConfig2 == null) {
                                        if (z11) {
                                        }
                                        if (z12) {
                                        }
                                        if (z12) {
                                        }
                                        if (changeSizeConfig3 == null) {
                                            if (veilConfig3 == null) {
                                                if (veilConfig3 == null) {
                                                }
                                                Modifier modifier52 = Modifier.Companion.$$INSTANCE;
                                                if (z10) {
                                                }
                                                if (veilConfig3 == null) {
                                                }
                                                TwoWayConverterImpl twoWayConverterImpl52 = ArcSplineKt.FloatToVector;
                                                if (enterExitTransitionConfig3.fade != null) {
                                                    if (enterExitTransitionConfig3.scale != null) {
                                                        if (z14) {
                                                        }
                                                        if (z15) {
                                                        }
                                                        if (z15) {
                                                        }
                                                        zChangedInstance3 = gapComposer.changedInstance(deferredAnimation5) | gapComposer.changed(enterTransitionImpl2) | gapComposer.changed(exitTransitionImpl3) | gapComposer.changedInstance(sharedMutableTransformState4) | gapComposer.changedInstance(deferredAnimation7) | gapComposer.changed(transitionInstance3) | gapComposer.changedInstance(deferredAnimationCreateDeferredAnimation);
                                                        objRememberedValue13 = gapComposer.rememberedValue();
                                                        if (zChangedInstance3) {
                                                            SharedMutableTransformState sharedMutableTransformState62 = sharedMutableTransformState4;
                                                            exitTransitionImpl4 = exitTransitionImpl3;
                                                            objRememberedValue13 = new EnterExitTransitionKt$$ExternalSyntheticLambda7(deferredAnimation5, sharedMutableTransformState62, deferredAnimation7, transitionInstance3, enterTransitionImpl2, exitTransitionImpl4, deferredAnimationCreateDeferredAnimation);
                                                            sharedMutableTransformState5 = sharedMutableTransformState62;
                                                            gapComposer.updateRememberedValue(objRememberedValue13);
                                                            EnterExitTransitionKt$$ExternalSyntheticLambda7 enterExitTransitionKt$$ExternalSyntheticLambda72 = (EnterExitTransitionKt$$ExternalSyntheticLambda7) objRememberedValue13;
                                                            if (!z16) {
                                                            }
                                                            zChanged6 = gapComposer.changed(z13) | gapComposer.changed(function0);
                                                            objRememberedValue14 = gapComposer.rememberedValue();
                                                            if (!zChanged6) {
                                                                objRememberedValue14 = new NavigationRailKt$$ExternalSyntheticLambda10((byte) 1, function0, z13);
                                                                gapComposer.updateRememberedValue(objRememberedValue14);
                                                                Modifier modifierThen3 = modifier6.then(ColorKt.graphicsLayer(modifier3, (Function1) objRememberedValue14)).then(new EnterExitTransitionElement(transitionInstance3, deferredAnimation2, deferredAnimation3, deferredAnimation, enterTransitionImpl2, exitTransitionImpl4, sharedMutableTransformState5, function0, enterExitTransitionKt$$ExternalSyntheticLambda72)).then(z16 ? modifier4 : modifier3);
                                                                gapComposer.startReplaceGroup(-130485473);
                                                                gapComposer.end(false);
                                                                modifier2 = modifier;
                                                                Modifier modifierThen22 = modifier2.then(modifierThen3.then(modifier3));
                                                                objRememberedValue15 = gapComposer.rememberedValue();
                                                                if (objRememberedValue15 == neverEqualPolicy) {
                                                                }
                                                                AnimatedEnterExitMeasurePolicy animatedEnterExitMeasurePolicy2 = (AnimatedEnterExitMeasurePolicy) objRememberedValue15;
                                                                int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                                                                Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen22);
                                                                ComposeUiNode.Companion.getClass();
                                                                gapComposer.startReusableNode();
                                                                if (gapComposer.inserting) {
                                                                }
                                                                Stack.m390setimpl(gapComposer, animatedEnterExitMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                Stack.m386initimpl(gapComposer, Integer.valueOf(iHashCode2));
                                                                Stack.m389reconcileimpl(gapComposer);
                                                                Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                                                                ?? r92 = composableLambdaImpl;
                                                                r92.invoke(animatedVisibilityScopeImpl, gapComposer, Integer.valueOf((i3 >> 24) & 112));
                                                                gapComposer.end(true);
                                                                z18 = false;
                                                                gapComposer.end(false);
                                                                composableLambdaImpl3 = r92;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (veilConfig3 == null) {
                                        }
                                    }
                                }
                                z10 = true;
                                enterExitTransitionConfig3 = enterExitTransitionConfig2;
                                if (enterExitTransitionConfig3.slide == null) {
                                    sharedMutableTransformState3 = sharedMutableTransformState2;
                                    z11 = true;
                                    if (changeSizeConfig2 == null) {
                                    }
                                }
                            }
                            gapComposer.end(z18);
                            composableLambdaImpl4 = composableLambdaImpl3;
                        } else if (transitionInstance.isSeeking()) {
                            mutableState3.setValue(exitTransitionImpl);
                        } else {
                            mutableState3.setValue(ExitTransitionImpl.None);
                        }
                        sharedMutableTransformState2 = sharedMutableTransformState;
                        ExitTransitionImpl exitTransitionImpl52 = (ExitTransitionImpl) mutableState3.getValue();
                        mutableStateRememberUpdatedState = Stack.rememberUpdatedState(function2, gapComposer);
                        Object objInvoke2 = function2.invoke(tagPayloadReader.getCurrentState(), parcelableSnapshotMutableState.getValue());
                        zChanged5 = gapComposer.changed(transitionInstance) | gapComposer.changed(mutableStateRememberUpdatedState);
                        objRememberedValue8 = gapComposer.rememberedValue();
                        if (zChanged5) {
                            objRememberedValue8 = new RealImageLoader.AnonymousClass2(transitionInstance, mutableStateRememberUpdatedState, null, (byte) 1);
                            gapComposer.updateRememberedValue(objRememberedValue8);
                            function22 = (Function2) objRememberedValue8;
                            objRememberedValue9 = gapComposer.rememberedValue();
                            if (objRememberedValue9 == neverEqualPolicy2) {
                            }
                            mutableState = (MutableState) objRememberedValue9;
                            zChangedInstance2 = gapComposer.changedInstance(function22);
                            objRememberedValue10 = gapComposer.rememberedValue();
                            if (!zChangedInstance2) {
                                objRememberedValue10 = new SnapshotStateKt__ProduceStateKt$produceState$1$1(function22, mutableState, null, (byte) 0);
                                gapComposer.updateRememberedValue(objRememberedValue10);
                                Stack.LaunchedEffect(gapComposer, Unit.INSTANCE, (Function2) objRememberedValue10);
                                if (tagPayloadReader.getCurrentState() != enterExitState) {
                                    gapComposer.startReplaceGroup(248647379);
                                    if (i8 != 4) {
                                    }
                                    objRememberedValue11 = gapComposer.rememberedValue();
                                    if (!z9) {
                                        objRememberedValue11 = new AnimatedVisibilityScopeImpl();
                                        gapComposer.updateRememberedValue(objRememberedValue11);
                                        AnimatedVisibilityScopeImpl animatedVisibilityScopeImpl2 = (AnimatedVisibilityScopeImpl) objRememberedValue11;
                                        TwoWayConverterImpl twoWayConverterImpl22 = ArcSplineKt.IntOffsetToVector;
                                        objRememberedValue12 = gapComposer.rememberedValue();
                                        if (objRememberedValue12 == neverEqualPolicy2) {
                                        }
                                        Function0 function02 = (Function0) objRememberedValue12;
                                        gapComposer.startReplaceGroup(1018346543);
                                        gapComposer.end(false);
                                        gapComposer.startReplaceGroup(1018554181);
                                        gapComposer.end(false);
                                        gapComposer.startReplaceGroup(1018736678);
                                        gapComposer.end(false);
                                        enterExitTransitionConfig = enterTransitionImpl2.config;
                                        changeSizeConfig = enterExitTransitionConfig.changeSize;
                                        veilConfig2 = enterExitTransitionConfig.veil;
                                        if (veilConfig2 == null) {
                                            enterExitTransitionConfig2 = enterExitTransitionConfig;
                                            transitionInstance2 = transitionInstance;
                                            changeSizeConfig2 = changeSizeConfig;
                                            z10 = true;
                                            enterExitTransitionConfig3 = enterExitTransitionConfig2;
                                            if (enterExitTransitionConfig3.slide == null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        i4 = i11;
                    }
                    z5 = true;
                    objRememberedValue = gapComposer.rememberedValue();
                    if (!z5) {
                        objRememberedValue = new TransitionInstance(new MutableTransitionState(enterExitStateTargetEnterExit2), transition, transition.label + " > EnterExitTransition");
                        gapComposer.updateRememberedValue(objRememberedValue);
                        transitionInstance = (TransitionInstance) objRememberedValue;
                        if (i12 <= 4) {
                            zChanged = ((i12 <= 4 && gapComposer.changed(transition)) || (i4 & 6) == 4) | gapComposer.changed(transitionInstance);
                            objRememberedValue2 = gapComposer.rememberedValue();
                            if (zChanged) {
                                objRememberedValue2 = new BackHandlerKt$$ExternalSyntheticLambda2(transition, transitionInstance, (byte) 5);
                                gapComposer.updateRememberedValue(objRememberedValue2);
                                Stack.DisposableEffect(transitionInstance, (Function1) objRememberedValue2, gapComposer);
                                if (transition.isSeeking()) {
                                }
                                if (transition.isSeeking()) {
                                }
                                if (i8 != 4) {
                                }
                                objRememberedValue3 = gapComposer.rememberedValue();
                                if (!z6) {
                                    objRememberedValue3 = new SharedMutableTransformState();
                                    gapComposer.updateRememberedValue(objRememberedValue3);
                                    sharedMutableTransformState = (SharedMutableTransformState) objRememberedValue3;
                                    if (mutableTransform != null) {
                                    }
                                    sharedMutableTransformState.mutableData = mutableTransform;
                                    SystemBarStyle$Companion$$ExternalSyntheticLambda0 systemBarStyle$Companion$$ExternalSyntheticLambda02 = EnterExitTransitionKt.NeutralSlideOffset;
                                    ParcelableSnapshotMutableState parcelableSnapshotMutableState62 = sharedMutableTransformState.mutationPhase$delegate;
                                    gapComposer.startReplaceGroup(-31257052);
                                    gapComposer.end(false);
                                    if (transitionInstance.pendingTargetState$delegate.getValue() == null) {
                                        if (transitionInstance.transitionState.getCurrentState() != transitionInstance.targetState$delegate.getValue()) {
                                        }
                                        MutationPhase mutationPhase$animation2 = sharedMutableTransformState.getMutationPhase$animation();
                                        MutationPhase mutationPhase4 = MutationPhase.MutatingPendingCatchUp;
                                        MutationPhase mutationPhase22 = MutationPhase.Mutating;
                                        MutationPhase mutationPhase32 = MutationPhase.Handoff;
                                        if (z7) {
                                        }
                                        Boolean boolValueOf2 = Boolean.valueOf(z7);
                                        zChanged2 = gapComposer.changed(z7) | gapComposer.changed(z8) | gapComposer.changedInstance(sharedMutableTransformState);
                                        objRememberedValue4 = gapComposer.rememberedValue();
                                        if (!zChanged2) {
                                            objRememberedValue4 = new EnterExitTransitionKt$trackActiveMutableState$1$1(z7, z8, sharedMutableTransformState, null);
                                            gapComposer.updateRememberedValue(objRememberedValue4);
                                            Stack.LaunchedEffect(gapComposer, boolValueOf2, (Function2) objRememberedValue4);
                                            zChangedInstance = gapComposer.changedInstance(sharedMutableTransformState);
                                            objRememberedValue5 = gapComposer.rememberedValue();
                                            if (!zChangedInstance) {
                                                objRememberedValue5 = new SliderState$$ExternalSyntheticLambda0((byte) 3, sharedMutableTransformState);
                                                gapComposer.updateRememberedValue(objRememberedValue5);
                                                EnterExitTransitionKt.DeferredTransitionCleanupEffect(transitionInstance, (Function0) objRememberedValue5, gapComposer, 0);
                                                parcelableSnapshotMutableState = transitionInstance.targetState$delegate;
                                                tagPayloadReader = transitionInstance.transitionState;
                                                zChanged3 = gapComposer.changed(transitionInstance);
                                                objRememberedValue6 = gapComposer.rememberedValue();
                                                if (!zChanged3) {
                                                    objRememberedValue6 = Stack.mutableStateOf$default(enterTransitionImpl);
                                                    gapComposer.updateRememberedValue(objRememberedValue6);
                                                    MutableState mutableState22 = (MutableState) objRememberedValue6;
                                                    currentState = tagPayloadReader.getCurrentState();
                                                    value = parcelableSnapshotMutableState.getValue();
                                                    enterExitState = EnterExitState.PostExit;
                                                    enterExitState2 = EnterExitState.Visible;
                                                    if (currentState == value) {
                                                        if (parcelableSnapshotMutableState.getValue() != enterExitState) {
                                                        }
                                                        EnterTransitionImpl enterTransitionImpl22 = (EnterTransitionImpl) mutableState22.getValue();
                                                        zChanged4 = gapComposer.changed(transitionInstance);
                                                        objRememberedValue7 = gapComposer.rememberedValue();
                                                        if (!zChanged4) {
                                                            objRememberedValue7 = Stack.mutableStateOf$default(exitTransitionImpl);
                                                            gapComposer.updateRememberedValue(objRememberedValue7);
                                                            MutableState mutableState32 = (MutableState) objRememberedValue7;
                                                            if (tagPayloadReader.getCurrentState() == parcelableSnapshotMutableState.getValue()) {
                                                                if (parcelableSnapshotMutableState.getValue() == enterExitState2) {
                                                                    sharedMutableTransformState2 = sharedMutableTransformState;
                                                                }
                                                                ExitTransitionImpl exitTransitionImpl522 = (ExitTransitionImpl) mutableState32.getValue();
                                                                mutableStateRememberUpdatedState = Stack.rememberUpdatedState(function2, gapComposer);
                                                                Object objInvoke22 = function2.invoke(tagPayloadReader.getCurrentState(), parcelableSnapshotMutableState.getValue());
                                                                zChanged5 = gapComposer.changed(transitionInstance) | gapComposer.changed(mutableStateRememberUpdatedState);
                                                                objRememberedValue8 = gapComposer.rememberedValue();
                                                                if (zChanged5) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            zChanged = ((i12 <= 4 && gapComposer.changed(transition)) || (i4 & 6) == 4) | gapComposer.changed(transitionInstance);
                            objRememberedValue2 = gapComposer.rememberedValue();
                            if (zChanged) {
                            }
                        }
                    }
                } else {
                    gapComposer.startReplaceGroup(250090987);
                    gapComposer.end(false);
                    modifier2 = modifier;
                    z4 = z19;
                    composableLambdaImpl4 = composableLambdaImpl5;
                }
                z3 = z4;
                composableLambdaImpl2 = composableLambdaImpl4;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new SliderKt$$ExternalSyntheticLambda4(transition, function1, modifier2, enterTransitionImpl, exitTransitionImpl, function2, mutableTransform, z3, composableLambdaImpl2, i, i2);
                return;
            }
            return;
        }
        i6 |= 100663296;
        z2 = z;
        if ((805306368 & i) == 0) {
        }
        i3 = i6;
        if (gapComposer.shouldExecute(i3 & 1, (306783379 & i6) == 306783378)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AnimatedVisibility(ColumnScopeInstance columnScopeInstance, boolean z, Modifier modifier, EnterTransitionImpl enterTransitionImpl, ExitTransitionImpl exitTransitionImpl, String str, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        int i3;
        EnterTransitionImpl enterTransitionImplPlus;
        int i4;
        ExitTransitionImpl exitTransitionImplPlus;
        int i5;
        Modifier modifier2;
        ExitTransitionImpl exitTransitionImpl2;
        EnterTransitionImpl enterTransitionImpl2;
        GapComposer gapComposer;
        String str2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1799879339);
        if ((i & 48) == 0) {
            i3 = (gapComposer2.changed(z) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        int i6 = i3 | 384;
        int i7 = i2 & 4;
        if (i7 != 0) {
            i6 = i3 | 3456;
        } else {
            if ((i & 3072) == 0) {
                enterTransitionImplPlus = enterTransitionImpl;
                i6 |= gapComposer2.changed(enterTransitionImplPlus) ? 2048 : 1024;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    exitTransitionImplPlus = exitTransitionImpl;
                    i6 |= gapComposer2.changed(exitTransitionImplPlus) ? 16384 : 8192;
                }
                i5 = i6 | 196608;
                if ((1572864 & i) == 0) {
                    i5 |= gapComposer2.changedInstance(composableLambdaImpl) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                }
                if (gapComposer2.shouldExecute(i5 & 1, (599185 & i5) != 599184)) {
                    if (i7 != 0) {
                        enterTransitionImplPlus = EnterExitTransitionKt.fadeIn$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3).plus(EnterExitTransitionKt.expandVertically$default(null, 15));
                    }
                    EnterTransitionImpl enterTransitionImpl3 = enterTransitionImplPlus;
                    if (i4 != 0) {
                        exitTransitionImplPlus = EnterExitTransitionKt.fadeOut$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3).plus(EnterExitTransitionKt.shrinkVertically$default(null, 15));
                    }
                    TransitionInstance transitionInstanceUpdateTransition = ArcSplineKt.updateTransition(Boolean.valueOf(z), "AnimatedVisibility", gapComposer2, ((i5 >> 3) & 14) | ((i5 >> 12) & 112), 0);
                    Object objRememberedValue = gapComposer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.Empty) {
                        objRememberedValue = new SystemBarStyle$Companion$$ExternalSyntheticLambda0((byte) 6);
                        gapComposer2.updateRememberedValue(objRememberedValue);
                    }
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    AnimatedVisibilityImpl(transitionInstanceUpdateTransition, (Function1) objRememberedValue, companion, enterTransitionImpl3, exitTransitionImplPlus, composableLambdaImpl, gapComposer2, (i5 & 3670016) | (i5 & 896) | 48 | (i5 & 7168) | (57344 & i5));
                    exitTransitionImpl2 = exitTransitionImplPlus;
                    gapComposer = gapComposer2;
                    str2 = "AnimatedVisibility";
                    enterTransitionImpl2 = enterTransitionImpl3;
                    modifier2 = companion;
                } else {
                    gapComposer2.skipToGroupEnd();
                    modifier2 = modifier;
                    exitTransitionImpl2 = exitTransitionImplPlus;
                    enterTransitionImpl2 = enterTransitionImplPlus;
                    gapComposer = gapComposer2;
                    str2 = str;
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new BottomSheetKt$$ExternalSyntheticLambda6(columnScopeInstance, z, modifier2, enterTransitionImpl2, exitTransitionImpl2, str2, composableLambdaImpl, i, i2);
                    return;
                }
                return;
            }
            i6 |= 24576;
            exitTransitionImplPlus = exitTransitionImpl;
            i5 = i6 | 196608;
            if ((1572864 & i) == 0) {
            }
            if (gapComposer2.shouldExecute(i5 & 1, (599185 & i5) != 599184)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        enterTransitionImplPlus = enterTransitionImpl;
        i4 = i2 & 8;
        if (i4 != 0) {
        }
        exitTransitionImplPlus = exitTransitionImpl;
        i5 = i6 | 196608;
        if ((1572864 & i) == 0) {
        }
        if (gapComposer2.shouldExecute(i5 & 1, (599185 & i5) != 599184)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    public static final void AnimatedVisibilityImpl(TransitionInstance transitionInstance, Function1 function1, Modifier modifier, EnterTransitionImpl enterTransitionImpl, ExitTransitionImpl exitTransitionImpl, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        int i2;
        ComposableLambdaImpl composableLambdaImpl2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-497872534);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (gapComposer.changed(transitionInstance) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gapComposer.changed(enterTransitionImpl) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gapComposer.changed(exitTransitionImpl) ? 16384 : 8192;
        }
        int i3 = i2 | 196608;
        if ((1572864 & i) == 0) {
            composableLambdaImpl2 = composableLambdaImpl;
            i3 |= gapComposer.changedInstance(composableLambdaImpl2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            composableLambdaImpl2 = composableLambdaImpl;
        }
        byte b2 = 1;
        if (gapComposer.shouldExecute(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = i3 & 112;
            int i5 = i3 & 14;
            boolean z = (i4 == 32) | (i5 == 4);
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (z || objRememberedValue == neverEqualPolicy) {
                objRememberedValue = new AlbumMenuKt$$ExternalSyntheticLambda11(function1, transitionInstance, b2);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierLayout = RulerKt.layout(modifier, (Function3) objRememberedValue);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = new ScrollState$$ExternalSyntheticLambda3(b);
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            AnimatedEnterExitImpl(transitionInstance, function1, modifierLayout, enterTransitionImpl, exitTransitionImpl, (Function2) objRememberedValue2, null, false, composableLambdaImpl2, gapComposer, ((i3 << 9) & 1879048192) | i5 | 196608 | i4 | (i3 & 7168) | (57344 & i3) | (29360128 & (i3 << 6)), 320);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new TimePickerKt$$ExternalSyntheticLambda25(transitionInstance, function1, modifier, enterTransitionImpl, exitTransitionImpl, composableLambdaImpl, i);
        }
    }

    public static final void Crossfade(TransitionInstance transitionInstance, Modifier modifier, FiniteAnimationSpec finiteAnimationSpec, Function1 function1, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        Object obj;
        Function1 function12;
        TransitionInstance transitionInstance2 = transitionInstance;
        TagPayloadReader tagPayloadReader = transitionInstance2.transitionState;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1877370462);
        int i2 = (i & 6) == 0 ? (gapComposer.changed(transitionInstance2) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= gapComposer.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changedInstance(finiteAnimationSpec) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            obj = composableLambdaImpl;
            i3 |= gapComposer.changedInstance(obj) ? 16384 : 8192;
        } else {
            obj = composableLambdaImpl;
        }
        if (gapComposer.shouldExecute(i3 & 1, (i3 & 9363) != 9362)) {
            Object objRememberedValue = gapComposer.rememberedValue();
            Object obj2 = Composer.Companion.Empty;
            if (objRememberedValue == obj2) {
                objRememberedValue = new SystemBarStyle$Companion$$ExternalSyntheticLambda0((byte) 5);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            Function1 function13 = (Function1) objRememberedValue;
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (objRememberedValue2 == obj2) {
                objRememberedValue2 = CollectionsKt__IterablesKt.mutableListOf(tagPayloadReader.getCurrentState());
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            List list = (List) objRememberedValue2;
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (objRememberedValue3 == obj2) {
                long[] jArr = ScatterMapKt.EmptyGroup;
                objRememberedValue3 = new MutableScatterMap();
                gapComposer.updateRememberedValue(objRememberedValue3);
            }
            MutableScatterMap mutableScatterMap = (MutableScatterMap) objRememberedValue3;
            Object value = transitionInstance2.targetState$delegate.getValue();
            if (Intrinsics.areEqual(tagPayloadReader.getCurrentState(), value)) {
                gapComposer.startReplaceGroup(321155112);
                if (list.size() == 1 && Intrinsics.areEqual(list.get(0), value)) {
                    gapComposer.startReplaceGroup(321479744);
                    gapComposer.end(false);
                } else {
                    gapComposer.startReplaceGroup(321289466);
                    boolean zChangedInstance = gapComposer.changedInstance(value);
                    Object objRememberedValue4 = gapComposer.rememberedValue();
                    if (zChangedInstance || objRememberedValue4 == obj2) {
                        objRememberedValue4 = new CrossfadeKt$$ExternalSyntheticLambda2((byte) 0, value);
                        gapComposer.updateRememberedValue(objRememberedValue4);
                    }
                    CollectionsKt__MutableCollectionsKt.removeAll(list, (Function1) objRememberedValue4);
                    mutableScatterMap.clear();
                    gapComposer.end(false);
                }
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(321485696);
                gapComposer.end(false);
            }
            if (mutableScatterMap.contains(value)) {
                gapComposer.startReplaceGroup(322289216);
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(321546363);
                Iterator it = list.iterator();
                int i4 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i4 = -1;
                        break;
                    } else if (Intrinsics.areEqual(function13.invoke(it.next()), function13.invoke(value))) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (i4 == -1) {
                    list.add(value);
                } else {
                    list.set(i4, value);
                }
                mutableScatterMap.clear();
                int size = list.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj3 = list.get(i5);
                    mutableScatterMap.set(obj3, Expect_jvmKt.rememberComposableLambda(-934471669, new CrossfadeKt$$ExternalSyntheticLambda3(transitionInstance2, finiteAnimationSpec, obj3, obj, (byte) 0), gapComposer));
                    i5++;
                    transitionInstance2 = transitionInstance;
                    obj = composableLambdaImpl;
                }
                gapComposer.end(false);
            }
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifier);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(LayoutNode.Constructor);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m386initimpl(gapComposer, Integer.valueOf(iHashCode));
            Stack.m389reconcileimpl(gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            gapComposer.startReplaceGroup(-1312707512);
            int size2 = list.size();
            for (int i6 = 0; i6 < size2; i6++) {
                Object obj4 = list.get(i6);
                gapComposer.startMovableGroup(1171574969, function13.invoke(obj4));
                Function2 function2 = (Function2) mutableScatterMap.get(obj4);
                if (function2 == null) {
                    gapComposer.startReplaceGroup(1959122128);
                } else {
                    gapComposer.startReplaceGroup(1171576145);
                    function2.invoke(gapComposer, 0);
                }
                gapComposer.end(false);
                gapComposer.end(false);
            }
            gapComposer.end(false);
            gapComposer.end(true);
            function12 = function13;
        } else {
            gapComposer.skipToGroupEnd();
            function12 = function1;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new CrossfadeKt$$ExternalSyntheticLambda4((Object) transitionInstance, (Object) modifier, (Object) finiteAnimationSpec, (Object) function12, (Function2) composableLambdaImpl, i, (byte) 0);
        }
    }

    public static Modifier animateContentSize$default(Modifier modifier, SpringSpec springSpec, int i) {
        if ((i & 1) != 0) {
            Map map = VisibilityThresholdsKt.VisibilityThresholdMap;
            springSpec = ArcSplineKt.spring$default(CropImageView.DEFAULT_ASPECT_RATIO, 400.0f, new IntSize(4294967297L), 1);
        }
        return ClipKt.clipToBounds(modifier).then(new SizeAnimationModifierElement(springSpec));
    }

    public static final EnterExitState targetEnterExit(Transition transition, Function1 function1, Object obj, Composer composer) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startMovableGroup(-422486566, transition);
        boolean zIsSeeking = transition.isSeeking();
        TagPayloadReader tagPayloadReader = transition.transitionState;
        EnterExitState enterExitState = EnterExitState.PostExit;
        EnterExitState enterExitState2 = EnterExitState.Visible;
        EnterExitState enterExitState3 = EnterExitState.PreEnter;
        if (zIsSeeking) {
            gapComposer.startReplaceGroup(-212166497);
            gapComposer.end(false);
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                enterExitState = enterExitState2;
            } else if (!((Boolean) function1.invoke(tagPayloadReader.getCurrentState())).booleanValue()) {
                enterExitState = enterExitState3;
            }
        } else {
            gapComposer.startReplaceGroup(-211886815);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Object value = transition.pendingTargetState$delegate.getValue();
            if (((Boolean) function1.invoke(tagPayloadReader.getCurrentState())).booleanValue() || (value != null && ((Boolean) function1.invoke(value)).booleanValue())) {
                mutableState.setValue(Boolean.TRUE);
            }
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                enterExitState = enterExitState2;
            } else if ((value != null && ((Boolean) function1.invoke(value)).booleanValue()) || !((Boolean) mutableState.getValue()).booleanValue()) {
                enterExitState = enterExitState3;
            }
            gapComposer.end(false);
        }
        gapComposer.end(false);
        return enterExitState;
    }

    public static final ContentTransform togetherWith(EnterTransitionImpl enterTransitionImpl, ExitTransitionImpl exitTransitionImpl) {
        new ScrollState$$ExternalSyntheticLambda3((byte) 1);
        return new ContentTransform(enterTransitionImpl, exitTransitionImpl, CropImageView.DEFAULT_ASPECT_RATIO, new SizeTransformImpl());
    }

    public static final void AnimatedContent(Transition transition, Modifier modifier, Function1 function1, Alignment alignment, Function1 function12, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        int i2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(511725103);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changed(transition) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gapComposer.changed(alignment) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gapComposer.changedInstance(function12) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= gapComposer.changedInstance(composableLambdaImpl) ? 131072 : 65536;
        }
        if (gapComposer.shouldExecute(i2 & 1, (74899 & i2) != 74898)) {
            Object objRememberedValue = gapComposer.rememberedValue();
            byte b = 3;
            if (objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new SystemBarStyle$Companion$$ExternalSyntheticLambda0(b);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            AnimatedContentImpl(transition, modifier, function1, alignment, function12, (Function1) objRememberedValue, composableLambdaImpl, gapComposer, 196608 | (i2 & 14) | (i2 & 112) | (i2 & 896) | (i2 & 7168) | (57344 & i2) | ((i2 << 3) & 3670016));
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new TimePickerKt$$ExternalSyntheticLambda25(transition, modifier, function1, alignment, function12, composableLambdaImpl, i);
        }
    }

    public static final void AnimatedVisibility(boolean z, Modifier modifier, EnterTransitionImpl enterTransitionImpl, ExitTransitionImpl exitTransitionImpl, String str, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        Modifier modifier2;
        String str2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(234057107);
        int i2 = (gapComposer.changed(z) ? 32 : 16) | i | 384;
        if ((i & 3072) == 0) {
            i2 |= gapComposer.changed(enterTransitionImpl) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gapComposer.changed(exitTransitionImpl) ? 16384 : 8192;
        }
        int i3 = i2 | 196608;
        if (gapComposer.shouldExecute(i3 & 1, (599185 & i3) != 599184)) {
            str2 = "AnimatedVisibility";
            TransitionInstance transitionInstanceUpdateTransition = ArcSplineKt.updateTransition(Boolean.valueOf(z), "AnimatedVisibility", gapComposer, ((i3 >> 3) & 14) | 48, 0);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new SystemBarStyle$Companion$$ExternalSyntheticLambda0((byte) 6);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            AnimatedVisibilityImpl(transitionInstanceUpdateTransition, (Function1) objRememberedValue, companion, enterTransitionImpl, exitTransitionImpl, composableLambdaImpl, gapComposer, (i3 & 57344) | (i3 & 7168) | 432 | 1572864);
            modifier2 = companion;
        } else {
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
            str2 = str;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new IconButtonKt$$ExternalSyntheticLambda8(z, modifier2, enterTransitionImpl, exitTransitionImpl, str2, composableLambdaImpl, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AnimatedVisibility(boolean z, Modifier modifier, EnterTransitionImpl enterTransitionImpl, ExitTransitionImpl exitTransitionImpl, String str, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        String str2;
        Modifier modifier3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1448730565);
        if ((i & 6) == 0) {
            i3 = (gapComposer.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= gapComposer.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i3 |= gapComposer.changed(enterTransitionImpl) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= gapComposer.changed(exitTransitionImpl) ? 2048 : 1024;
            }
            i4 = i3 | 24576;
            if ((196608 & i) == 0) {
                i4 |= gapComposer.changedInstance(composableLambdaImpl) ? 131072 : 65536;
            }
            if (!gapComposer.shouldExecute(i4 & 1, (74899 & i4) == 74898)) {
                Modifier modifier4 = i5 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                TransitionInstance transitionInstanceUpdateTransition = ArcSplineKt.updateTransition(Boolean.valueOf(z), "AnimatedVisibility", gapComposer, (i4 & 14) | ((i4 >> 9) & 112), 0);
                Object objRememberedValue = gapComposer.rememberedValue();
                if (objRememberedValue == Composer.Companion.Empty) {
                    objRememberedValue = new SystemBarStyle$Companion$$ExternalSyntheticLambda0((byte) 6);
                    gapComposer.updateRememberedValue(objRememberedValue);
                }
                int i6 = i4 << 3;
                AnimatedVisibilityImpl(transitionInstanceUpdateTransition, (Function1) objRememberedValue, modifier4, enterTransitionImpl, exitTransitionImpl, composableLambdaImpl, gapComposer, (i6 & 896) | 48 | (i6 & 7168) | (57344 & i6) | (i6 & 3670016));
                str2 = "AnimatedVisibility";
                modifier3 = modifier4;
            } else {
                gapComposer.skipToGroupEnd();
                str2 = str;
                modifier3 = modifier2;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new IconButtonKt$$ExternalSyntheticLambda7(z, modifier3, enterTransitionImpl, exitTransitionImpl, str2, composableLambdaImpl, i, i2);
                return;
            }
            return;
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        i4 = i3 | 24576;
        if ((196608 & i) == 0) {
        }
        if (!gapComposer.shouldExecute(i4 & 1, (74899 & i4) == 74898)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Crossfade(final Object obj, Modifier modifier, final FiniteAnimationSpec finiteAnimationSpec, String str, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        final Modifier modifier2;
        final String str3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-513216493);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? gapComposer.changed(obj) : gapComposer.changedInstance(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= gapComposer.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gapComposer.changedInstance(finiteAnimationSpec) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                str2 = str;
                i3 |= gapComposer.changed(str2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= gapComposer.changedInstance(composableLambdaImpl) ? 16384 : 8192;
            }
            if (!gapComposer.shouldExecute(i3 & 1, (i3 & 9363) == 9362)) {
                if (i4 != 0) {
                    modifier = Modifier.Companion.$$INSTANCE;
                }
                Modifier modifier3 = modifier;
                String str4 = i5 != 0 ? "Crossfade" : str2;
                Crossfade(ArcSplineKt.updateTransition(obj, str4, gapComposer, (i3 & 14) | ((i3 >> 6) & 112), 0), modifier3, finiteAnimationSpec, null, composableLambdaImpl, gapComposer, i3 & 58352);
                str3 = str4;
                modifier2 = modifier3;
            } else {
                gapComposer.skipToGroupEnd();
                modifier2 = modifier;
                str3 = str2;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.animation.CrossfadeKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        CrossfadeKt.Crossfade(obj, modifier2, finiteAnimationSpec, str3, composableLambdaImpl, (Composer) obj2, Stack.updateChangedFlags(i | 1), i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 3072;
        str2 = str;
        if ((i & 24576) == 0) {
        }
        if (!gapComposer.shouldExecute(i3 & 1, (i3 & 9363) == 9362)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }
}
