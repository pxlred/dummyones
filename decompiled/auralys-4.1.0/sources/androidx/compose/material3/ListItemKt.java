package androidx.compose.material3;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.collection.internal.Lock;
import androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1$1;
import androidx.compose.animation.core.AnimateAsState;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionInstance;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$1$1;
import androidx.compose.material3.internal.FloatProducer;
import androidx.compose.material3.internal.Icons$Filled;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.layout.LayoutKt$$ExternalSyntheticLambda0;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicyImpl;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.extractor.flv.TagPayloadReader;
import coil3.RealImageLoader$execute$result$1;
import coil3.compose.internal.UtilsKt$$ExternalSyntheticLambda0;
import coil3.network.okhttp.internal.CallsKt$await$2$1;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.http.CookieKt$$ExternalSyntheticLambda3;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.uuid.UuidKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class ListItemKt {
    public static final float InteractiveListVerticalAlignmentBreakpoint;

    static {
        PaddingValuesImpl paddingValuesImpl = ListItemDefaults.ContentPadding;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = PrecisionPointer.shouldUsePrecisionPointerComponentSizing;
        InteractiveListVerticalAlignmentBreakpoint = (((80.0f - (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue() ? 12.0f : 10.0f)) + CropImageView.DEFAULT_ASPECT_RATIO) - (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue() ? 12.0f : 10.0f)) + CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public static final void CollectInteractionsAsState(final InteractionSource interactionSource, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, Composer composer, final int i) {
        final InteractionSource interactionSource2;
        final MutableState mutableState5;
        MutableState mutableState6;
        MutableState mutableState7;
        MutableState mutableState8;
        int i2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(844822063);
        int i3 = (gapComposer.changed(interactionSource) ? 4 : 2) | i;
        if (!gapComposer.shouldExecute(i3 & 1, (i3 & 9363) != 9362)) {
            interactionSource2 = interactionSource;
            mutableState5 = mutableState;
            mutableState6 = mutableState2;
            mutableState7 = mutableState3;
            mutableState8 = mutableState4;
            i2 = i;
            gapComposer.skipToGroupEnd();
        } else {
            if (interactionSource == null) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final byte b = 0;
                    recomposeScopeImplEndRestartGroup.block = new Function2(interactionSource, mutableState, mutableState2, mutableState3, mutableState4, i, b) { // from class: androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda5
                        public final /* synthetic */ byte $r8$classId;
                        public final /* synthetic */ InteractionSource f$0;
                        public final /* synthetic */ MutableState f$1;
                        public final /* synthetic */ MutableState f$2;
                        public final /* synthetic */ MutableState f$3;
                        public final /* synthetic */ MutableState f$4;

                        {
                            this.$r8$classId = b;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b2 = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iUpdateChangedFlags = Stack.updateChangedFlags(28081);
                                    ListItemKt.CollectInteractionsAsState(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj, iUpdateChangedFlags);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(28081);
                                    ListItemKt.CollectInteractionsAsState(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj, iUpdateChangedFlags2);
                                    break;
                            }
                            return unit;
                        }
                    };
                    return;
                }
                return;
            }
            interactionSource2 = interactionSource;
            mutableState5 = mutableState;
            mutableState6 = mutableState2;
            i2 = i;
            boolean z = false;
            mutableState7 = mutableState3;
            if ((i3 & 14) == 4) {
                z = true;
            }
            Object objRememberedValue = gapComposer.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.Empty) {
                mutableState8 = mutableState4;
                RealImageLoader$execute$result$1 realImageLoader$execute$result$1 = new RealImageLoader$execute$result$1((Object) mutableState5, (Object) mutableState6, (Object) mutableState7, (Object) mutableState8, (Object) interactionSource2, (Continuation) null, (byte) 6);
                mutableState5 = mutableState5;
                interactionSource2 = interactionSource2;
                gapComposer.updateRememberedValue(realImageLoader$execute$result$1);
                objRememberedValue = realImageLoader$execute$result$1;
            } else {
                mutableState8 = mutableState4;
            }
            Stack.LaunchedEffect(gapComposer, interactionSource2, (Function2) objRememberedValue);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            final byte b2 = 1;
            final int i4 = i2;
            final MutableState mutableState9 = mutableState8;
            final MutableState mutableState10 = mutableState7;
            final MutableState mutableState11 = mutableState6;
            recomposeScopeImplEndRestartGroup2.block = new Function2(interactionSource2, mutableState5, mutableState11, mutableState10, mutableState9, i4, b2) { // from class: androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda5
                public final /* synthetic */ byte $r8$classId;
                public final /* synthetic */ InteractionSource f$0;
                public final /* synthetic */ MutableState f$1;
                public final /* synthetic */ MutableState f$2;
                public final /* synthetic */ MutableState f$3;
                public final /* synthetic */ MutableState f$4;

                {
                    this.$r8$classId = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b22 = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    switch (b22) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iUpdateChangedFlags = Stack.updateChangedFlags(28081);
                            ListItemKt.CollectInteractionsAsState(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj, iUpdateChangedFlags);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iUpdateChangedFlags2 = Stack.updateChangedFlags(28081);
                            ListItemKt.CollectInteractionsAsState(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj, iUpdateChangedFlags2);
                            break;
                    }
                    return unit;
                }
            };
        }
    }

    /* renamed from: ContentDecorator-rcwGITA, reason: not valid java name */
    public static final void m299ContentDecoratorrcwGITA(long j, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        long j2;
        ComposableLambdaImpl composableLambdaImpl2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(526602478);
        int i2 = (gapComposer.changed(j) ? 4 : 2) | i | (gapComposer.changed(0) ? 32 : 16) | (gapComposer.changedInstance(composableLambdaImpl) ? 256 : 128);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, Modifier.Companion.$$INSTANCE);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(LayoutNode.Constructor);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            j2 = j;
            composableLambdaImpl2 = composableLambdaImpl;
            Icons$Filled.m370ProvideContentColorTextStyle3JVO9M(j2, CardKt.getValue(0, gapComposer), composableLambdaImpl2, gapComposer, i2 & 910);
            gapComposer.end(true);
        } else {
            j2 = j;
            composableLambdaImpl2 = composableLambdaImpl;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ListItemKt$$ExternalSyntheticLambda14(j2, composableLambdaImpl2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x075a  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0805  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0857  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x087c  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x08e0  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x08e7  */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v8, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InteractiveListItem(final Modifier modifier, final ComposableLambdaImpl composableLambdaImpl, final Function2 function2, final Function2 function22, final Function2 function23, final Alignment.Vertical vertical, final boolean z, final Function1 function1, final ListItemColors listItemColors, final ListItemShapes listItemShapes, final ListItemElevation listItemElevation, final PaddingValues paddingValues, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        Function2 function24;
        int i5;
        GapComposer gapComposer;
        ?? r4;
        Shape shape;
        boolean z2;
        AnimatedShapeKt$rememberAnimatedShape$1$1 animatedShapeKt$rememberAnimatedShape$1$1RememberAnimatedShape;
        TransitionInstance transitionInstanceUpdateTransition;
        ColorSpace colorSpaceM483getColorSpaceimpl;
        boolean zChanged;
        Object objRememberedValue;
        ColorVectorConverterKt$ColorToVector$1$1 colorVectorConverterKt$ColorToVector$1$1;
        ?? r1;
        Object objM;
        boolean zChanged2;
        Object objRememberedValue2;
        boolean zChanged3;
        Object objRememberedValue3;
        ColorSpace colorSpaceM483getColorSpaceimpl2;
        boolean zChanged4;
        Object objRememberedValue4;
        boolean z3;
        Object objM2;
        boolean zChanged5;
        Object objRememberedValue5;
        boolean zChanged6;
        Object objRememberedValue6;
        ColorSpace colorSpaceM483getColorSpaceimpl3;
        boolean zChanged7;
        Object objRememberedValue7;
        boolean z4;
        Object objM3;
        boolean zChanged8;
        Object objRememberedValue8;
        boolean zChanged9;
        Object objRememberedValue9;
        ColorSpace colorSpaceM483getColorSpaceimpl4;
        boolean zChanged10;
        Object objRememberedValue10;
        boolean z5;
        Object objM4;
        boolean zChanged11;
        Object objRememberedValue11;
        boolean zChanged12;
        Object objRememberedValue12;
        ColorSpace colorSpaceM483getColorSpaceimpl5;
        boolean zChanged13;
        Object objRememberedValue13;
        boolean z6;
        Object objM5;
        boolean zChanged14;
        Object objRememberedValue14;
        boolean zChanged15;
        Object objRememberedValue15;
        ColorSpace colorSpaceM483getColorSpaceimpl6;
        boolean zChanged16;
        Object objRememberedValue16;
        boolean z7;
        Object objM6;
        boolean zChanged17;
        Object objRememberedValue17;
        boolean zChanged18;
        Object objRememberedValue18;
        float f;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1408227475);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer2.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gapComposer2.changedInstance(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gapComposer2.changedInstance(function22) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gapComposer2.changedInstance(null) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i4 = 196608;
            function24 = function23;
            i3 |= gapComposer2.changedInstance(function24) ? 131072 : 65536;
        } else {
            i4 = 196608;
            function24 = function23;
        }
        if ((i & 1572864) == 0) {
            i3 |= gapComposer2.changed(vertical) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= gapComposer2.changed(z) ? 8388608 : 4194304;
        }
        int i6 = i3;
        if ((i & 100663296) == 0) {
            i6 |= gapComposer2.changed(false) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i6 |= gapComposer2.changedInstance(function1) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
        }
        if ((i2 & 6) == 0) {
            i5 = i2 | (gapComposer2.changedInstance(null) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= gapComposer2.changedInstance(null) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= gapComposer2.changed((Object) null) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= gapComposer2.changed((Object) null) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= gapComposer2.changed(listItemColors) ? 16384 : 8192;
        }
        if ((i2 & i4) == 0) {
            i5 |= gapComposer2.changed(listItemShapes) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= gapComposer2.changed(listItemElevation) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= gapComposer2.changed(paddingValues) ? 8388608 : 4194304;
        }
        if (gapComposer2.shouldExecute(i6 & 1, ((i6 & 306783379) == 306783378 && (i5 & 4793491) == 4793490) ? false : true)) {
            gapComposer2.startReplaceGroup(736618201);
            gapComposer2.end(false);
            Object objRememberedValue19 = gapComposer2.rememberedValue();
            Object obj = Composer.Companion.Empty;
            if (objRememberedValue19 == obj) {
                objRememberedValue19 = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer2.updateRememberedValue(objRememberedValue19);
            }
            MutableState mutableState = (MutableState) objRememberedValue19;
            Object objRememberedValue20 = gapComposer2.rememberedValue();
            if (objRememberedValue20 == obj) {
                objRememberedValue20 = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer2.updateRememberedValue(objRememberedValue20);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue20;
            Object objRememberedValue21 = gapComposer2.rememberedValue();
            if (objRememberedValue21 == obj) {
                objRememberedValue21 = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer2.updateRememberedValue(objRememberedValue21);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue21;
            Object objRememberedValue22 = gapComposer2.rememberedValue();
            if (objRememberedValue22 == obj) {
                objRememberedValue22 = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer2.updateRememberedValue(objRememberedValue22);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue22;
            final MutableInteractionSourceImpl mutableInteractionSourceImpl = null;
            CollectInteractionsAsState(null, mutableState, mutableState2, mutableState3, mutableState4, gapComposer2, 28080);
            FiniteAnimationSpec finiteAnimationSpecM272valueyDoVZcs = CardKt.m272valueyDoVZcs(3, gapComposer2);
            FiniteAnimationSpec finiteAnimationSpecM272valueyDoVZcs2 = CardKt.m272valueyDoVZcs(1, gapComposer2);
            FiniteAnimationSpec finiteAnimationSpecM272valueyDoVZcs3 = CardKt.m272valueyDoVZcs(1, gapComposer2);
            boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) mutableState2.getValue()).booleanValue();
            boolean zBooleanValue3 = ((Boolean) mutableState3.getValue()).booleanValue();
            boolean zBooleanValue4 = ((Boolean) mutableState4.getValue()).booleanValue();
            gapComposer2.startReplaceGroup(2080718032);
            Shape shape2 = zBooleanValue ? listItemShapes.pressedShape : zBooleanValue4 ? listItemShapes.draggedShape : zBooleanValue2 ? listItemShapes.focusedShape : zBooleanValue3 ? listItemShapes.hoveredShape : listItemShapes.shape;
            Shape shape3 = listItemShapes.shape;
            Shape shape4 = listItemShapes.draggedShape;
            Shape shape5 = listItemShapes.hoveredShape;
            Shape shape6 = listItemShapes.focusedShape;
            Shape shape7 = shape2;
            Shape shape8 = listItemShapes.pressedShape;
            Shape shape9 = listItemShapes.selectedShape;
            if ((shape3 instanceof RoundedCornerShape) && (shape9 instanceof RoundedCornerShape) && (shape8 instanceof RoundedCornerShape) && (shape6 instanceof RoundedCornerShape) && (shape5 instanceof RoundedCornerShape) && (shape4 instanceof RoundedCornerShape)) {
                gapComposer2.startReplaceGroup(1703365676);
                gapComposer2.startMovableGroup(-1884714849, listItemShapes);
                shape7.getClass();
                z2 = false;
                animatedShapeKt$rememberAnimatedShape$1$1RememberAnimatedShape = Icons$Filled.rememberAnimatedShape((RoundedCornerShape) shape7, finiteAnimationSpecM272valueyDoVZcs2, gapComposer2, 0);
                Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, false, false, false);
            } else if ((shape3 instanceof RoundedCornerShape) && (shape9 instanceof RoundedCornerShape) && (shape8 instanceof RoundedCornerShape) && (shape6 instanceof RoundedCornerShape) && (shape5 instanceof RoundedCornerShape) && (shape4 instanceof RoundedCornerShape)) {
                gapComposer2.startReplaceGroup(1703498542);
                gapComposer2.startMovableGroup(-1884710563, listItemShapes);
                shape7.getClass();
                z2 = false;
                animatedShapeKt$rememberAnimatedShape$1$1RememberAnimatedShape = Icons$Filled.rememberAnimatedShape((RoundedCornerShape) shape7, finiteAnimationSpecM272valueyDoVZcs2, gapComposer2, 0);
                Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, false, false, false);
            } else {
                r4 = 0;
                gapComposer2.startReplaceGroup(1703594642);
                gapComposer2.end(false);
                gapComposer2.end(false);
                shape = shape7;
                transitionInstanceUpdateTransition = ArcSplineKt.updateTransition(new InteractiveListColorState(z, ((Boolean) mutableState4.getValue()).booleanValue()), "ListColor", gapComposer2, 48, r4);
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = transitionInstanceUpdateTransition.targetState$delegate;
                TagPayloadReader tagPayloadReader = transitionInstanceUpdateTransition.transitionState;
                InteractiveListColorState interactiveListColorState = (InteractiveListColorState) parcelableSnapshotMutableState.getValue();
                gapComposer2.startReplaceGroup(519559029);
                long jM293containerColorXeAY9LY = listItemColors.m293containerColorXeAY9LY(interactiveListColorState.enabled, interactiveListColorState.dragged);
                gapComposer2.end(r4);
                colorSpaceM483getColorSpaceimpl = Color.m483getColorSpaceimpl(jM293containerColorXeAY9LY);
                zChanged = gapComposer2.changed(colorSpaceM483getColorSpaceimpl);
                objRememberedValue = gapComposer2.rememberedValue();
                colorVectorConverterKt$ColorToVector$1$1 = ColorVectorConverterKt$ColorToVector$1$1.INSTANCE;
                if (!zChanged || objRememberedValue == obj) {
                    objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(colorVectorConverterKt$ColorToVector$1$1, new CallsKt$await$2$1((byte) 1, colorSpaceM483getColorSpaceimpl), gapComposer2);
                }
                TwoWayConverterImpl twoWayConverterImpl = (TwoWayConverterImpl) objRememberedValue;
                if (transitionInstanceUpdateTransition.isSeeking()) {
                    gapComposer2.startReplaceGroup(1666573488);
                    boolean zChanged19 = gapComposer2.changed(transitionInstanceUpdateTransition);
                    objM = gapComposer2.rememberedValue();
                    if (zChanged19 || objM == obj) {
                        Snapshot currentThreadSnapshot = Lock.getCurrentThreadSnapshot();
                        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                        Snapshot snapshotMakeCurrentNonObservable = Lock.makeCurrentNonObservable(currentThreadSnapshot);
                        try {
                            Object currentState = tagPayloadReader.getCurrentState();
                            Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                            gapComposer2.updateRememberedValue(currentState);
                            objM = currentState;
                        } finally {
                        }
                    }
                    r1 = 0;
                    gapComposer2.end(false);
                } else {
                    r1 = 0;
                    objM = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2, 1666827533, false, tagPayloadReader);
                }
                InteractiveListColorState interactiveListColorState2 = (InteractiveListColorState) objM;
                gapComposer2.startReplaceGroup(519559029);
                final Shape shape10 = shape;
                Color colorM = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, (boolean) r1, listItemColors.m293containerColorXeAY9LY(interactiveListColorState2.enabled, interactiveListColorState2.dragged));
                zChanged2 = gapComposer2.changed(transitionInstanceUpdateTransition);
                objRememberedValue2 = gapComposer2.rememberedValue();
                if (!zChanged2 || objRememberedValue2 == obj) {
                    objRememberedValue2 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, r1));
                    gapComposer2.updateRememberedValue(objRememberedValue2);
                }
                InteractiveListColorState interactiveListColorState3 = (InteractiveListColorState) ((State) objRememberedValue2).getValue();
                gapComposer2.startReplaceGroup(519559029);
                Color colorM2 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, (boolean) r1, listItemColors.m293containerColorXeAY9LY(interactiveListColorState3.enabled, interactiveListColorState3.dragged));
                zChanged3 = gapComposer2.changed(transitionInstanceUpdateTransition);
                objRememberedValue3 = gapComposer2.rememberedValue();
                if (!zChanged3 || objRememberedValue3 == obj) {
                    objRememberedValue3 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 10));
                    gapComposer2.updateRememberedValue(objRememberedValue3);
                }
                gapComposer2.startReplaceGroup(1215615335);
                gapComposer2.end(false);
                final Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, colorM, colorM2, finiteAnimationSpecM272valueyDoVZcs, twoWayConverterImpl, gapComposer2, 0);
                InteractiveListColorState interactiveListColorState4 = (InteractiveListColorState) parcelableSnapshotMutableState.getValue();
                gapComposer2.startReplaceGroup(-154619267);
                long jM294contentColorXeAY9LY = listItemColors.m294contentColorXeAY9LY(interactiveListColorState4.enabled, interactiveListColorState4.dragged);
                gapComposer2.end(false);
                colorSpaceM483getColorSpaceimpl2 = Color.m483getColorSpaceimpl(jM294contentColorXeAY9LY);
                zChanged4 = gapComposer2.changed(colorSpaceM483getColorSpaceimpl2);
                objRememberedValue4 = gapComposer2.rememberedValue();
                if (!zChanged4 || objRememberedValue4 == obj) {
                    objRememberedValue4 = IntIntPair$$ExternalSyntheticOutline0.m(colorVectorConverterKt$ColorToVector$1$1, new CallsKt$await$2$1((byte) 1, colorSpaceM483getColorSpaceimpl2), gapComposer2);
                }
                TwoWayConverterImpl twoWayConverterImpl2 = (TwoWayConverterImpl) objRememberedValue4;
                if (transitionInstanceUpdateTransition.isSeeking()) {
                    gapComposer2.startReplaceGroup(1666573488);
                    boolean zChanged20 = gapComposer2.changed(transitionInstanceUpdateTransition);
                    objM2 = gapComposer2.rememberedValue();
                    if (zChanged20 || objM2 == obj) {
                        Snapshot currentThreadSnapshot2 = Lock.getCurrentThreadSnapshot();
                        Function1 readObserver2 = currentThreadSnapshot2 != null ? currentThreadSnapshot2.getReadObserver() : null;
                        Snapshot snapshotMakeCurrentNonObservable2 = Lock.makeCurrentNonObservable(currentThreadSnapshot2);
                        try {
                            Object currentState2 = tagPayloadReader.getCurrentState();
                            Lock.restoreNonObservable(currentThreadSnapshot2, snapshotMakeCurrentNonObservable2, readObserver2);
                            gapComposer2.updateRememberedValue(currentState2);
                            objM2 = currentState2;
                        } finally {
                        }
                    }
                    z3 = false;
                    gapComposer2.end(false);
                } else {
                    z3 = false;
                    objM2 = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2, 1666827533, false, tagPayloadReader);
                }
                InteractiveListColorState interactiveListColorState5 = (InteractiveListColorState) objM2;
                gapComposer2.startReplaceGroup(-154619267);
                Color colorM3 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, z3, listItemColors.m294contentColorXeAY9LY(interactiveListColorState5.enabled, interactiveListColorState5.dragged));
                zChanged5 = gapComposer2.changed(transitionInstanceUpdateTransition);
                objRememberedValue5 = gapComposer2.rememberedValue();
                if (!zChanged5 || objRememberedValue5 == obj) {
                    objRememberedValue5 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 11));
                    gapComposer2.updateRememberedValue(objRememberedValue5);
                }
                InteractiveListColorState interactiveListColorState6 = (InteractiveListColorState) ((State) objRememberedValue5).getValue();
                gapComposer2.startReplaceGroup(-154619267);
                Color colorM4 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, false, listItemColors.m294contentColorXeAY9LY(interactiveListColorState6.enabled, interactiveListColorState6.dragged));
                zChanged6 = gapComposer2.changed(transitionInstanceUpdateTransition);
                objRememberedValue6 = gapComposer2.rememberedValue();
                if (!zChanged6 || objRememberedValue6 == obj) {
                    objRememberedValue6 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 12));
                    gapComposer2.updateRememberedValue(objRememberedValue6);
                }
                gapComposer2.startReplaceGroup(1119846639);
                gapComposer2.end(false);
                final Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation2 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, colorM3, colorM4, finiteAnimationSpecM272valueyDoVZcs, twoWayConverterImpl2, gapComposer2, 0);
                InteractiveListColorState interactiveListColorState7 = (InteractiveListColorState) parcelableSnapshotMutableState.getValue();
                gapComposer2.startReplaceGroup(-836285680);
                long jM295leadingContentColorXeAY9LY = listItemColors.m295leadingContentColorXeAY9LY(interactiveListColorState7.enabled, interactiveListColorState7.dragged);
                gapComposer2.end(false);
                colorSpaceM483getColorSpaceimpl3 = Color.m483getColorSpaceimpl(jM295leadingContentColorXeAY9LY);
                zChanged7 = gapComposer2.changed(colorSpaceM483getColorSpaceimpl3);
                objRememberedValue7 = gapComposer2.rememberedValue();
                if (!zChanged7 || objRememberedValue7 == obj) {
                    objRememberedValue7 = IntIntPair$$ExternalSyntheticOutline0.m(colorVectorConverterKt$ColorToVector$1$1, new CallsKt$await$2$1((byte) 1, colorSpaceM483getColorSpaceimpl3), gapComposer2);
                }
                TwoWayConverterImpl twoWayConverterImpl3 = (TwoWayConverterImpl) objRememberedValue7;
                if (transitionInstanceUpdateTransition.isSeeking()) {
                    gapComposer2.startReplaceGroup(1666573488);
                    boolean zChanged21 = gapComposer2.changed(transitionInstanceUpdateTransition);
                    objM3 = gapComposer2.rememberedValue();
                    if (zChanged21 || objM3 == obj) {
                        Snapshot currentThreadSnapshot3 = Lock.getCurrentThreadSnapshot();
                        Function1 readObserver3 = currentThreadSnapshot3 != null ? currentThreadSnapshot3.getReadObserver() : null;
                        Snapshot snapshotMakeCurrentNonObservable3 = Lock.makeCurrentNonObservable(currentThreadSnapshot3);
                        try {
                            Object currentState3 = tagPayloadReader.getCurrentState();
                            Lock.restoreNonObservable(currentThreadSnapshot3, snapshotMakeCurrentNonObservable3, readObserver3);
                            gapComposer2.updateRememberedValue(currentState3);
                            objM3 = currentState3;
                        } finally {
                        }
                    }
                    z4 = false;
                    gapComposer2.end(false);
                } else {
                    z4 = false;
                    objM3 = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2, 1666827533, false, tagPayloadReader);
                }
                InteractiveListColorState interactiveListColorState8 = (InteractiveListColorState) objM3;
                gapComposer2.startReplaceGroup(-836285680);
                Color colorM5 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, z4, listItemColors.m295leadingContentColorXeAY9LY(interactiveListColorState8.enabled, interactiveListColorState8.dragged));
                zChanged8 = gapComposer2.changed(transitionInstanceUpdateTransition);
                objRememberedValue8 = gapComposer2.rememberedValue();
                if (!zChanged8 || objRememberedValue8 == obj) {
                    objRememberedValue8 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 13));
                    gapComposer2.updateRememberedValue(objRememberedValue8);
                }
                InteractiveListColorState interactiveListColorState9 = (InteractiveListColorState) ((State) objRememberedValue8).getValue();
                gapComposer2.startReplaceGroup(-836285680);
                Color colorM6 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, false, listItemColors.m295leadingContentColorXeAY9LY(interactiveListColorState9.enabled, interactiveListColorState9.dragged));
                zChanged9 = gapComposer2.changed(transitionInstanceUpdateTransition);
                objRememberedValue9 = gapComposer2.rememberedValue();
                if (!zChanged9 || objRememberedValue9 == obj) {
                    objRememberedValue9 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 14));
                    gapComposer2.updateRememberedValue(objRememberedValue9);
                }
                gapComposer2.startReplaceGroup(438180226);
                gapComposer2.end(false);
                final Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation3 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, colorM5, colorM6, finiteAnimationSpecM272valueyDoVZcs, twoWayConverterImpl3, gapComposer2, 0);
                InteractiveListColorState interactiveListColorState10 = (InteractiveListColorState) parcelableSnapshotMutableState.getValue();
                gapComposer2.startReplaceGroup(-1629003078);
                long jM298trailingContentColorXeAY9LY = listItemColors.m298trailingContentColorXeAY9LY(interactiveListColorState10.enabled, interactiveListColorState10.dragged);
                gapComposer2.end(false);
                colorSpaceM483getColorSpaceimpl4 = Color.m483getColorSpaceimpl(jM298trailingContentColorXeAY9LY);
                zChanged10 = gapComposer2.changed(colorSpaceM483getColorSpaceimpl4);
                objRememberedValue10 = gapComposer2.rememberedValue();
                if (!zChanged10 || objRememberedValue10 == obj) {
                    objRememberedValue10 = IntIntPair$$ExternalSyntheticOutline0.m(colorVectorConverterKt$ColorToVector$1$1, new CallsKt$await$2$1((byte) 1, colorSpaceM483getColorSpaceimpl4), gapComposer2);
                }
                TwoWayConverterImpl twoWayConverterImpl4 = (TwoWayConverterImpl) objRememberedValue10;
                if (transitionInstanceUpdateTransition.isSeeking()) {
                    gapComposer2.startReplaceGroup(1666573488);
                    boolean zChanged22 = gapComposer2.changed(transitionInstanceUpdateTransition);
                    objM4 = gapComposer2.rememberedValue();
                    if (zChanged22 || objM4 == obj) {
                        Snapshot currentThreadSnapshot4 = Lock.getCurrentThreadSnapshot();
                        Function1 readObserver4 = currentThreadSnapshot4 != null ? currentThreadSnapshot4.getReadObserver() : null;
                        Snapshot snapshotMakeCurrentNonObservable4 = Lock.makeCurrentNonObservable(currentThreadSnapshot4);
                        try {
                            Object currentState4 = tagPayloadReader.getCurrentState();
                            Lock.restoreNonObservable(currentThreadSnapshot4, snapshotMakeCurrentNonObservable4, readObserver4);
                            gapComposer2.updateRememberedValue(currentState4);
                            objM4 = currentState4;
                        } finally {
                        }
                    }
                    z5 = false;
                    gapComposer2.end(false);
                } else {
                    z5 = false;
                    objM4 = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2, 1666827533, false, tagPayloadReader);
                }
                InteractiveListColorState interactiveListColorState11 = (InteractiveListColorState) objM4;
                gapComposer2.startReplaceGroup(-1629003078);
                Color colorM7 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, z5, listItemColors.m298trailingContentColorXeAY9LY(interactiveListColorState11.enabled, interactiveListColorState11.dragged));
                zChanged11 = gapComposer2.changed(transitionInstanceUpdateTransition);
                objRememberedValue11 = gapComposer2.rememberedValue();
                if (!zChanged11 || objRememberedValue11 == obj) {
                    objRememberedValue11 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 15));
                    gapComposer2.updateRememberedValue(objRememberedValue11);
                }
                InteractiveListColorState interactiveListColorState12 = (InteractiveListColorState) ((State) objRememberedValue11).getValue();
                gapComposer2.startReplaceGroup(-1629003078);
                Color colorM8 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, false, listItemColors.m298trailingContentColorXeAY9LY(interactiveListColorState12.enabled, interactiveListColorState12.dragged));
                zChanged12 = gapComposer2.changed(transitionInstanceUpdateTransition);
                objRememberedValue12 = gapComposer2.rememberedValue();
                if (!zChanged12 || objRememberedValue12 == obj) {
                    objRememberedValue12 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 16));
                    gapComposer2.updateRememberedValue(objRememberedValue12);
                }
                gapComposer2.startReplaceGroup(-775265656);
                gapComposer2.end(false);
                final Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation4 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, colorM7, colorM8, finiteAnimationSpecM272valueyDoVZcs, twoWayConverterImpl4, gapComposer2, 0);
                InteractiveListColorState interactiveListColorState13 = (InteractiveListColorState) parcelableSnapshotMutableState.getValue();
                gapComposer2.startReplaceGroup(984715150);
                long jM296overlineContentColorXeAY9LY = listItemColors.m296overlineContentColorXeAY9LY(interactiveListColorState13.enabled, interactiveListColorState13.dragged);
                gapComposer2.end(false);
                colorSpaceM483getColorSpaceimpl5 = Color.m483getColorSpaceimpl(jM296overlineContentColorXeAY9LY);
                zChanged13 = gapComposer2.changed(colorSpaceM483getColorSpaceimpl5);
                objRememberedValue13 = gapComposer2.rememberedValue();
                if (!zChanged13 || objRememberedValue13 == obj) {
                    objRememberedValue13 = IntIntPair$$ExternalSyntheticOutline0.m(colorVectorConverterKt$ColorToVector$1$1, new CallsKt$await$2$1((byte) 1, colorSpaceM483getColorSpaceimpl5), gapComposer2);
                }
                TwoWayConverterImpl twoWayConverterImpl5 = (TwoWayConverterImpl) objRememberedValue13;
                if (transitionInstanceUpdateTransition.isSeeking()) {
                    gapComposer2.startReplaceGroup(1666573488);
                    boolean zChanged23 = gapComposer2.changed(transitionInstanceUpdateTransition);
                    objM5 = gapComposer2.rememberedValue();
                    if (zChanged23 || objM5 == obj) {
                        Snapshot currentThreadSnapshot5 = Lock.getCurrentThreadSnapshot();
                        Function1 readObserver5 = currentThreadSnapshot5 != null ? currentThreadSnapshot5.getReadObserver() : null;
                        Snapshot snapshotMakeCurrentNonObservable5 = Lock.makeCurrentNonObservable(currentThreadSnapshot5);
                        try {
                            Object currentState5 = tagPayloadReader.getCurrentState();
                            Lock.restoreNonObservable(currentThreadSnapshot5, snapshotMakeCurrentNonObservable5, readObserver5);
                            gapComposer2.updateRememberedValue(currentState5);
                            objM5 = currentState5;
                        } finally {
                        }
                    }
                    z6 = false;
                    gapComposer2.end(false);
                } else {
                    z6 = false;
                    objM5 = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2, 1666827533, false, tagPayloadReader);
                }
                InteractiveListColorState interactiveListColorState14 = (InteractiveListColorState) objM5;
                gapComposer2.startReplaceGroup(984715150);
                Color colorM9 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, z6, listItemColors.m296overlineContentColorXeAY9LY(interactiveListColorState14.enabled, interactiveListColorState14.dragged));
                zChanged14 = gapComposer2.changed(transitionInstanceUpdateTransition);
                objRememberedValue14 = gapComposer2.rememberedValue();
                if (!zChanged14 || objRememberedValue14 == obj) {
                    objRememberedValue14 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 17));
                    gapComposer2.updateRememberedValue(objRememberedValue14);
                }
                InteractiveListColorState interactiveListColorState15 = (InteractiveListColorState) ((State) objRememberedValue14).getValue();
                gapComposer2.startReplaceGroup(984715150);
                Color colorM10 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, false, listItemColors.m296overlineContentColorXeAY9LY(interactiveListColorState15.enabled, interactiveListColorState15.dragged));
                zChanged15 = gapComposer2.changed(transitionInstanceUpdateTransition);
                objRememberedValue15 = gapComposer2.rememberedValue();
                if (!zChanged15 || objRememberedValue15 == obj) {
                    objRememberedValue15 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 7));
                    gapComposer2.updateRememberedValue(objRememberedValue15);
                }
                gapComposer2.startReplaceGroup(1838452572);
                gapComposer2.end(false);
                final Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation5 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, colorM9, colorM10, finiteAnimationSpecM272valueyDoVZcs, twoWayConverterImpl5, gapComposer2, 0);
                InteractiveListColorState interactiveListColorState16 = (InteractiveListColorState) parcelableSnapshotMutableState.getValue();
                gapComposer2.startReplaceGroup(-1535703933);
                long jM297supportingContentColorXeAY9LY = listItemColors.m297supportingContentColorXeAY9LY(interactiveListColorState16.enabled, interactiveListColorState16.dragged);
                gapComposer2.end(false);
                colorSpaceM483getColorSpaceimpl6 = Color.m483getColorSpaceimpl(jM297supportingContentColorXeAY9LY);
                zChanged16 = gapComposer2.changed(colorSpaceM483getColorSpaceimpl6);
                objRememberedValue16 = gapComposer2.rememberedValue();
                if (!zChanged16 || objRememberedValue16 == obj) {
                    objRememberedValue16 = IntIntPair$$ExternalSyntheticOutline0.m(colorVectorConverterKt$ColorToVector$1$1, new CallsKt$await$2$1((byte) 1, colorSpaceM483getColorSpaceimpl6), gapComposer2);
                }
                TwoWayConverterImpl twoWayConverterImpl6 = (TwoWayConverterImpl) objRememberedValue16;
                if (transitionInstanceUpdateTransition.isSeeking()) {
                    gapComposer2.startReplaceGroup(1666573488);
                    boolean zChanged24 = gapComposer2.changed(transitionInstanceUpdateTransition);
                    Object objRememberedValue23 = gapComposer2.rememberedValue();
                    if (zChanged24 || objRememberedValue23 == obj) {
                        Snapshot currentThreadSnapshot6 = Lock.getCurrentThreadSnapshot();
                        Function1 readObserver6 = currentThreadSnapshot6 != null ? currentThreadSnapshot6.getReadObserver() : null;
                        Snapshot snapshotMakeCurrentNonObservable6 = Lock.makeCurrentNonObservable(currentThreadSnapshot6);
                        try {
                            Object currentState6 = tagPayloadReader.getCurrentState();
                            Lock.restoreNonObservable(currentThreadSnapshot6, snapshotMakeCurrentNonObservable6, readObserver6);
                            gapComposer2.updateRememberedValue(currentState6);
                            objRememberedValue23 = currentState6;
                        } finally {
                        }
                    }
                    gapComposer2.end(false);
                    Object obj2 = objRememberedValue23;
                    z7 = false;
                    objM6 = obj2;
                } else {
                    z7 = false;
                    objM6 = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2, 1666827533, false, tagPayloadReader);
                }
                InteractiveListColorState interactiveListColorState17 = (InteractiveListColorState) objM6;
                gapComposer2.startReplaceGroup(-1535703933);
                Color colorM11 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, z7, listItemColors.m297supportingContentColorXeAY9LY(interactiveListColorState17.enabled, interactiveListColorState17.dragged));
                zChanged17 = gapComposer2.changed(transitionInstanceUpdateTransition);
                objRememberedValue17 = gapComposer2.rememberedValue();
                if (!zChanged17 || objRememberedValue17 == obj) {
                    objRememberedValue17 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 8));
                    gapComposer2.updateRememberedValue(objRememberedValue17);
                }
                InteractiveListColorState interactiveListColorState18 = (InteractiveListColorState) ((State) objRememberedValue17).getValue();
                gapComposer2.startReplaceGroup(-1535703933);
                Color colorM12 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, false, listItemColors.m297supportingContentColorXeAY9LY(interactiveListColorState18.enabled, interactiveListColorState18.dragged));
                zChanged18 = gapComposer2.changed(transitionInstanceUpdateTransition);
                objRememberedValue18 = gapComposer2.rememberedValue();
                if (!zChanged18 || objRememberedValue18 == obj) {
                    objRememberedValue18 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 9));
                    gapComposer2.updateRememberedValue(objRememberedValue18);
                }
                gapComposer2.startReplaceGroup(-1432794927);
                gapComposer2.end(false);
                final Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation6 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, colorM11, colorM12, finiteAnimationSpecM272valueyDoVZcs, twoWayConverterImpl6, gapComposer2, 0);
                if (((Boolean) mutableState4.getValue()).booleanValue()) {
                    listItemElevation.getClass();
                    f = CropImageView.DEFAULT_ASPECT_RATIO;
                } else {
                    listItemElevation.getClass();
                    f = 8.0f;
                }
                final AnimateAsState animateAsStateM18animateDpAsStateAjpBEmI = AnimateAsStateKt.m18animateDpAsStateAjpBEmI(f, finiteAnimationSpecM272valueyDoVZcs3, null, gapComposer2, 0, 12);
                final Density density = (Density) gapComposer2.consume(CompositionLocalsKt.LocalDensity);
                final LayoutDirection layoutDirection = (LayoutDirection) gapComposer2.consume(CompositionLocalsKt.LocalLayoutDirection);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = ContentColorKt.LocalContentColor;
                Color color = (Color) transitionAnimationStateCreateTransitionAnimation2.getValue();
                long j = color.value;
                final Function2 function25 = function24;
                GapComposer gapComposer3 = gapComposer2;
                Stack.CompositionLocalProvider(staticProvidableCompositionLocal.defaultProvidedValue$runtime(color), Expect_jvmKt.rememberComposableLambda(-1377981779, new Function2(function1, animateAsStateM18animateDpAsStateAjpBEmI, density, shape10, mutableInteractionSourceImpl, z, paddingValues, vertical, transitionAnimationStateCreateTransitionAnimation, layoutDirection, function2, transitionAnimationStateCreateTransitionAnimation3, function22, transitionAnimationStateCreateTransitionAnimation4, transitionAnimationStateCreateTransitionAnimation5, function25, transitionAnimationStateCreateTransitionAnimation6, composableLambdaImpl, transitionAnimationStateCreateTransitionAnimation2) { // from class: androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda3
                    public final /* synthetic */ Function1 f$1;
                    public final /* synthetic */ PaddingValues f$10;
                    public final /* synthetic */ Alignment.Vertical f$11;
                    public final /* synthetic */ State f$12;
                    public final /* synthetic */ LayoutDirection f$13;
                    public final /* synthetic */ Function2 f$15;
                    public final /* synthetic */ State f$16;
                    public final /* synthetic */ Function2 f$18;
                    public final /* synthetic */ State f$19;
                    public final /* synthetic */ State f$22;
                    public final /* synthetic */ Function2 f$24;
                    public final /* synthetic */ State f$25;
                    public final /* synthetic */ ComposableLambdaImpl f$27;
                    public final /* synthetic */ Transition.TransitionAnimationState f$28;
                    public final /* synthetic */ State f$3;
                    public final /* synthetic */ Density f$4;
                    public final /* synthetic */ Shape f$5;

                    {
                        this.f$10 = paddingValues;
                        this.f$11 = vertical;
                        this.f$12 = transitionAnimationStateCreateTransitionAnimation;
                        this.f$13 = layoutDirection;
                        this.f$15 = function2;
                        this.f$16 = transitionAnimationStateCreateTransitionAnimation3;
                        this.f$18 = function22;
                        this.f$19 = transitionAnimationStateCreateTransitionAnimation4;
                        this.f$22 = transitionAnimationStateCreateTransitionAnimation5;
                        this.f$24 = function25;
                        this.f$25 = transitionAnimationStateCreateTransitionAnimation6;
                        this.f$27 = composableLambdaImpl;
                        this.f$28 = transitionAnimationStateCreateTransitionAnimation2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Composer composer2 = (Composer) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        byte b = 0;
                        GapComposer gapComposer4 = (GapComposer) composer2;
                        if (gapComposer4.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                            Modifier modifierSemantics = SemanticsModifierKt.semantics(this.f$0, true, this.f$1);
                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                            Modifier modifierThen = modifierSemantics.then(companion);
                            State state = this.f$3;
                            boolean zChanged25 = gapComposer4.changed(state);
                            Object objRememberedValue24 = gapComposer4.rememberedValue();
                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                            if (zChanged25 || objRememberedValue24 == neverEqualPolicy) {
                                objRememberedValue24 = new AppBarKt$$ExternalSyntheticLambda5((byte) 1, state);
                                gapComposer4.updateRememberedValue(objRememberedValue24);
                            }
                            Modifier modifierLayout = RulerKt.layout(modifierThen, new ListItemKt$$ExternalSyntheticLambda17(b, (FloatProducer) objRememberedValue24));
                            Density density2 = this.f$4;
                            boolean zChanged26 = gapComposer4.changed(density2) | gapComposer4.changed(state);
                            Shape shape11 = this.f$5;
                            boolean zChanged27 = zChanged26 | gapComposer4.changed(shape11);
                            Object objRememberedValue25 = gapComposer4.rememberedValue();
                            if (zChanged27 || objRememberedValue25 == neverEqualPolicy) {
                                objRememberedValue25 = new UtilsKt$$ExternalSyntheticLambda0((Object) density2, (Object) shape11, (Object) state, (byte) 15);
                                gapComposer4.updateRememberedValue(objRememberedValue25);
                            }
                            Modifier modifierThen2 = ClipKt.clip(ImageKt.m39backgroundbw27NRU(ColorKt.graphicsLayer(modifierLayout, (Function1) objRememberedValue25), ((Color) this.f$12.getValue()).value, shape11), shape11).then(companion);
                            final PaddingValues paddingValues2 = this.f$10;
                            Modifier modifierPadding = OffsetKt.padding(modifierThen2, paddingValues2);
                            float fMo122calculateBottomPaddingD9Ej5fM = paddingValues2.mo122calculateBottomPaddingD9Ej5fM() + paddingValues2.mo125calculateTopPaddingD9Ej5fM() + CropImageView.DEFAULT_ASPECT_RATIO;
                            final byte b2 = 0;
                            final LayoutDirection layoutDirection2 = this.f$13;
                            final Function2 function26 = this.f$15;
                            final State state2 = this.f$16;
                            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1109808834, new Function2() { // from class: androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj5, Object obj6) {
                                    byte b3 = b2;
                                    Unit unit = Unit.INSTANCE;
                                    State state3 = state2;
                                    LayoutDirection layoutDirection3 = layoutDirection2;
                                    PaddingValues paddingValues3 = paddingValues2;
                                    Composer composer3 = (Composer) obj5;
                                    switch (b3) {
                                        case 0:
                                            int iIntValue2 = ((Integer) obj6).intValue();
                                            GapComposer gapComposer5 = (GapComposer) composer3;
                                            if (!gapComposer5.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                gapComposer5.skipToGroupEnd();
                                                break;
                                            } else {
                                                ListItemKt.m301LeadingDecoratorYv3_QuU(OffsetKt.calculateStartPadding(paddingValues3, layoutDirection3), ((Color) state3.getValue()).value, function26, gapComposer5, 0);
                                                break;
                                            }
                                        default:
                                            int iIntValue3 = ((Integer) obj6).intValue();
                                            GapComposer gapComposer6 = (GapComposer) composer3;
                                            if (!gapComposer6.shouldExecute(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                gapComposer6.skipToGroupEnd();
                                                break;
                                            } else {
                                                ListItemKt.m304TrailingDecoratorYv3_QuU(OffsetKt.calculateEndPadding(paddingValues3, layoutDirection3), ((Color) state3.getValue()).value, function26, gapComposer6, 0);
                                                break;
                                            }
                                    }
                                    return unit;
                                }
                            }, gapComposer4);
                            final byte b3 = 1;
                            final Function2 function27 = this.f$18;
                            final State state3 = this.f$19;
                            ListItemKt.m300InteractiveListItemLayoutAFY4PWA(modifierPadding, this.f$11, fMo122calculateBottomPaddingD9Ej5fM, composableLambdaImplRememberComposableLambda, Expect_jvmKt.rememberComposableLambda(-1884904385, new Function2() { // from class: androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj5, Object obj6) {
                                    byte b32 = b3;
                                    Unit unit = Unit.INSTANCE;
                                    State state32 = state3;
                                    LayoutDirection layoutDirection3 = layoutDirection2;
                                    PaddingValues paddingValues3 = paddingValues2;
                                    Composer composer3 = (Composer) obj5;
                                    switch (b32) {
                                        case 0:
                                            int iIntValue2 = ((Integer) obj6).intValue();
                                            GapComposer gapComposer5 = (GapComposer) composer3;
                                            if (!gapComposer5.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                gapComposer5.skipToGroupEnd();
                                                break;
                                            } else {
                                                ListItemKt.m301LeadingDecoratorYv3_QuU(OffsetKt.calculateStartPadding(paddingValues3, layoutDirection3), ((Color) state32.getValue()).value, function27, gapComposer5, 0);
                                                break;
                                            }
                                        default:
                                            int iIntValue3 = ((Integer) obj6).intValue();
                                            GapComposer gapComposer6 = (GapComposer) composer3;
                                            if (!gapComposer6.shouldExecute(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                gapComposer6.skipToGroupEnd();
                                                break;
                                            } else {
                                                ListItemKt.m304TrailingDecoratorYv3_QuU(OffsetKt.calculateEndPadding(paddingValues3, layoutDirection3), ((Color) state32.getValue()).value, function27, gapComposer6, 0);
                                                break;
                                            }
                                    }
                                    return unit;
                                }
                            }, gapComposer4), Expect_jvmKt.rememberComposableLambda(1634967360, new ListItemKt$$ExternalSyntheticLambda11(this.f$22, b), gapComposer4), Expect_jvmKt.rememberComposableLambda(859871809, new ButtonKt$$ExternalSyntheticLambda1(this.f$24, this.f$25, (byte) 18), gapComposer4), Expect_jvmKt.rememberComposableLambda(84776258, new ButtonKt$$ExternalSyntheticLambda1(this.f$27, this.f$28, (byte) 19), gapComposer4), gapComposer4, 14380032);
                        } else {
                            gapComposer4.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }, gapComposer3), gapComposer3, 56);
                gapComposer = gapComposer3;
            }
            shape = animatedShapeKt$rememberAnimatedShape$1$1RememberAnimatedShape;
            r4 = z2;
            transitionInstanceUpdateTransition = ArcSplineKt.updateTransition(new InteractiveListColorState(z, ((Boolean) mutableState4.getValue()).booleanValue()), "ListColor", gapComposer2, 48, r4);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = transitionInstanceUpdateTransition.targetState$delegate;
            TagPayloadReader tagPayloadReader2 = transitionInstanceUpdateTransition.transitionState;
            InteractiveListColorState interactiveListColorState19 = (InteractiveListColorState) parcelableSnapshotMutableState2.getValue();
            gapComposer2.startReplaceGroup(519559029);
            long jM293containerColorXeAY9LY2 = listItemColors.m293containerColorXeAY9LY(interactiveListColorState19.enabled, interactiveListColorState19.dragged);
            gapComposer2.end(r4);
            colorSpaceM483getColorSpaceimpl = Color.m483getColorSpaceimpl(jM293containerColorXeAY9LY2);
            zChanged = gapComposer2.changed(colorSpaceM483getColorSpaceimpl);
            objRememberedValue = gapComposer2.rememberedValue();
            colorVectorConverterKt$ColorToVector$1$1 = ColorVectorConverterKt$ColorToVector$1$1.INSTANCE;
            if (!zChanged) {
                objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(colorVectorConverterKt$ColorToVector$1$1, new CallsKt$await$2$1((byte) 1, colorSpaceM483getColorSpaceimpl), gapComposer2);
                TwoWayConverterImpl twoWayConverterImpl7 = (TwoWayConverterImpl) objRememberedValue;
                if (transitionInstanceUpdateTransition.isSeeking()) {
                }
                InteractiveListColorState interactiveListColorState22 = (InteractiveListColorState) objM;
                gapComposer2.startReplaceGroup(519559029);
                final Shape shape102 = shape;
                Color colorM13 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, (boolean) r1, listItemColors.m293containerColorXeAY9LY(interactiveListColorState22.enabled, interactiveListColorState22.dragged));
                zChanged2 = gapComposer2.changed(transitionInstanceUpdateTransition);
                objRememberedValue2 = gapComposer2.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue2 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, r1));
                    gapComposer2.updateRememberedValue(objRememberedValue2);
                    InteractiveListColorState interactiveListColorState32 = (InteractiveListColorState) ((State) objRememberedValue2).getValue();
                    gapComposer2.startReplaceGroup(519559029);
                    Color colorM22 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, (boolean) r1, listItemColors.m293containerColorXeAY9LY(interactiveListColorState32.enabled, interactiveListColorState32.dragged));
                    zChanged3 = gapComposer2.changed(transitionInstanceUpdateTransition);
                    objRememberedValue3 = gapComposer2.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue3 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 10));
                        gapComposer2.updateRememberedValue(objRememberedValue3);
                        gapComposer2.startReplaceGroup(1215615335);
                        gapComposer2.end(false);
                        final Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation7 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, colorM13, colorM22, finiteAnimationSpecM272valueyDoVZcs, twoWayConverterImpl7, gapComposer2, 0);
                        InteractiveListColorState interactiveListColorState42 = (InteractiveListColorState) parcelableSnapshotMutableState2.getValue();
                        gapComposer2.startReplaceGroup(-154619267);
                        long jM294contentColorXeAY9LY2 = listItemColors.m294contentColorXeAY9LY(interactiveListColorState42.enabled, interactiveListColorState42.dragged);
                        gapComposer2.end(false);
                        colorSpaceM483getColorSpaceimpl2 = Color.m483getColorSpaceimpl(jM294contentColorXeAY9LY2);
                        zChanged4 = gapComposer2.changed(colorSpaceM483getColorSpaceimpl2);
                        objRememberedValue4 = gapComposer2.rememberedValue();
                        if (!zChanged4) {
                            objRememberedValue4 = IntIntPair$$ExternalSyntheticOutline0.m(colorVectorConverterKt$ColorToVector$1$1, new CallsKt$await$2$1((byte) 1, colorSpaceM483getColorSpaceimpl2), gapComposer2);
                            TwoWayConverterImpl twoWayConverterImpl22 = (TwoWayConverterImpl) objRememberedValue4;
                            if (transitionInstanceUpdateTransition.isSeeking()) {
                            }
                            InteractiveListColorState interactiveListColorState52 = (InteractiveListColorState) objM2;
                            gapComposer2.startReplaceGroup(-154619267);
                            Color colorM32 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, z3, listItemColors.m294contentColorXeAY9LY(interactiveListColorState52.enabled, interactiveListColorState52.dragged));
                            zChanged5 = gapComposer2.changed(transitionInstanceUpdateTransition);
                            objRememberedValue5 = gapComposer2.rememberedValue();
                            if (!zChanged5) {
                                objRememberedValue5 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 11));
                                gapComposer2.updateRememberedValue(objRememberedValue5);
                                InteractiveListColorState interactiveListColorState62 = (InteractiveListColorState) ((State) objRememberedValue5).getValue();
                                gapComposer2.startReplaceGroup(-154619267);
                                Color colorM42 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, false, listItemColors.m294contentColorXeAY9LY(interactiveListColorState62.enabled, interactiveListColorState62.dragged));
                                zChanged6 = gapComposer2.changed(transitionInstanceUpdateTransition);
                                objRememberedValue6 = gapComposer2.rememberedValue();
                                if (!zChanged6) {
                                    objRememberedValue6 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 12));
                                    gapComposer2.updateRememberedValue(objRememberedValue6);
                                    gapComposer2.startReplaceGroup(1119846639);
                                    gapComposer2.end(false);
                                    final Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation22 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, colorM32, colorM42, finiteAnimationSpecM272valueyDoVZcs, twoWayConverterImpl22, gapComposer2, 0);
                                    InteractiveListColorState interactiveListColorState72 = (InteractiveListColorState) parcelableSnapshotMutableState2.getValue();
                                    gapComposer2.startReplaceGroup(-836285680);
                                    long jM295leadingContentColorXeAY9LY2 = listItemColors.m295leadingContentColorXeAY9LY(interactiveListColorState72.enabled, interactiveListColorState72.dragged);
                                    gapComposer2.end(false);
                                    colorSpaceM483getColorSpaceimpl3 = Color.m483getColorSpaceimpl(jM295leadingContentColorXeAY9LY2);
                                    zChanged7 = gapComposer2.changed(colorSpaceM483getColorSpaceimpl3);
                                    objRememberedValue7 = gapComposer2.rememberedValue();
                                    if (!zChanged7) {
                                        objRememberedValue7 = IntIntPair$$ExternalSyntheticOutline0.m(colorVectorConverterKt$ColorToVector$1$1, new CallsKt$await$2$1((byte) 1, colorSpaceM483getColorSpaceimpl3), gapComposer2);
                                        TwoWayConverterImpl twoWayConverterImpl32 = (TwoWayConverterImpl) objRememberedValue7;
                                        if (transitionInstanceUpdateTransition.isSeeking()) {
                                        }
                                        InteractiveListColorState interactiveListColorState82 = (InteractiveListColorState) objM3;
                                        gapComposer2.startReplaceGroup(-836285680);
                                        Color colorM52 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, z4, listItemColors.m295leadingContentColorXeAY9LY(interactiveListColorState82.enabled, interactiveListColorState82.dragged));
                                        zChanged8 = gapComposer2.changed(transitionInstanceUpdateTransition);
                                        objRememberedValue8 = gapComposer2.rememberedValue();
                                        if (!zChanged8) {
                                            objRememberedValue8 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 13));
                                            gapComposer2.updateRememberedValue(objRememberedValue8);
                                            InteractiveListColorState interactiveListColorState92 = (InteractiveListColorState) ((State) objRememberedValue8).getValue();
                                            gapComposer2.startReplaceGroup(-836285680);
                                            Color colorM62 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, false, listItemColors.m295leadingContentColorXeAY9LY(interactiveListColorState92.enabled, interactiveListColorState92.dragged));
                                            zChanged9 = gapComposer2.changed(transitionInstanceUpdateTransition);
                                            objRememberedValue9 = gapComposer2.rememberedValue();
                                            if (!zChanged9) {
                                                objRememberedValue9 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 14));
                                                gapComposer2.updateRememberedValue(objRememberedValue9);
                                                gapComposer2.startReplaceGroup(438180226);
                                                gapComposer2.end(false);
                                                final Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation32 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, colorM52, colorM62, finiteAnimationSpecM272valueyDoVZcs, twoWayConverterImpl32, gapComposer2, 0);
                                                InteractiveListColorState interactiveListColorState102 = (InteractiveListColorState) parcelableSnapshotMutableState2.getValue();
                                                gapComposer2.startReplaceGroup(-1629003078);
                                                long jM298trailingContentColorXeAY9LY2 = listItemColors.m298trailingContentColorXeAY9LY(interactiveListColorState102.enabled, interactiveListColorState102.dragged);
                                                gapComposer2.end(false);
                                                colorSpaceM483getColorSpaceimpl4 = Color.m483getColorSpaceimpl(jM298trailingContentColorXeAY9LY2);
                                                zChanged10 = gapComposer2.changed(colorSpaceM483getColorSpaceimpl4);
                                                objRememberedValue10 = gapComposer2.rememberedValue();
                                                if (!zChanged10) {
                                                    objRememberedValue10 = IntIntPair$$ExternalSyntheticOutline0.m(colorVectorConverterKt$ColorToVector$1$1, new CallsKt$await$2$1((byte) 1, colorSpaceM483getColorSpaceimpl4), gapComposer2);
                                                    TwoWayConverterImpl twoWayConverterImpl42 = (TwoWayConverterImpl) objRememberedValue10;
                                                    if (transitionInstanceUpdateTransition.isSeeking()) {
                                                    }
                                                    InteractiveListColorState interactiveListColorState112 = (InteractiveListColorState) objM4;
                                                    gapComposer2.startReplaceGroup(-1629003078);
                                                    Color colorM72 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, z5, listItemColors.m298trailingContentColorXeAY9LY(interactiveListColorState112.enabled, interactiveListColorState112.dragged));
                                                    zChanged11 = gapComposer2.changed(transitionInstanceUpdateTransition);
                                                    objRememberedValue11 = gapComposer2.rememberedValue();
                                                    if (!zChanged11) {
                                                        objRememberedValue11 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 15));
                                                        gapComposer2.updateRememberedValue(objRememberedValue11);
                                                        InteractiveListColorState interactiveListColorState122 = (InteractiveListColorState) ((State) objRememberedValue11).getValue();
                                                        gapComposer2.startReplaceGroup(-1629003078);
                                                        Color colorM82 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, false, listItemColors.m298trailingContentColorXeAY9LY(interactiveListColorState122.enabled, interactiveListColorState122.dragged));
                                                        zChanged12 = gapComposer2.changed(transitionInstanceUpdateTransition);
                                                        objRememberedValue12 = gapComposer2.rememberedValue();
                                                        if (!zChanged12) {
                                                            objRememberedValue12 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 16));
                                                            gapComposer2.updateRememberedValue(objRememberedValue12);
                                                            gapComposer2.startReplaceGroup(-775265656);
                                                            gapComposer2.end(false);
                                                            final Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation42 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, colorM72, colorM82, finiteAnimationSpecM272valueyDoVZcs, twoWayConverterImpl42, gapComposer2, 0);
                                                            InteractiveListColorState interactiveListColorState132 = (InteractiveListColorState) parcelableSnapshotMutableState2.getValue();
                                                            gapComposer2.startReplaceGroup(984715150);
                                                            long jM296overlineContentColorXeAY9LY2 = listItemColors.m296overlineContentColorXeAY9LY(interactiveListColorState132.enabled, interactiveListColorState132.dragged);
                                                            gapComposer2.end(false);
                                                            colorSpaceM483getColorSpaceimpl5 = Color.m483getColorSpaceimpl(jM296overlineContentColorXeAY9LY2);
                                                            zChanged13 = gapComposer2.changed(colorSpaceM483getColorSpaceimpl5);
                                                            objRememberedValue13 = gapComposer2.rememberedValue();
                                                            if (!zChanged13) {
                                                                objRememberedValue13 = IntIntPair$$ExternalSyntheticOutline0.m(colorVectorConverterKt$ColorToVector$1$1, new CallsKt$await$2$1((byte) 1, colorSpaceM483getColorSpaceimpl5), gapComposer2);
                                                                TwoWayConverterImpl twoWayConverterImpl52 = (TwoWayConverterImpl) objRememberedValue13;
                                                                if (transitionInstanceUpdateTransition.isSeeking()) {
                                                                }
                                                                InteractiveListColorState interactiveListColorState142 = (InteractiveListColorState) objM5;
                                                                gapComposer2.startReplaceGroup(984715150);
                                                                Color colorM92 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, z6, listItemColors.m296overlineContentColorXeAY9LY(interactiveListColorState142.enabled, interactiveListColorState142.dragged));
                                                                zChanged14 = gapComposer2.changed(transitionInstanceUpdateTransition);
                                                                objRememberedValue14 = gapComposer2.rememberedValue();
                                                                if (!zChanged14) {
                                                                    objRememberedValue14 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 17));
                                                                    gapComposer2.updateRememberedValue(objRememberedValue14);
                                                                    InteractiveListColorState interactiveListColorState152 = (InteractiveListColorState) ((State) objRememberedValue14).getValue();
                                                                    gapComposer2.startReplaceGroup(984715150);
                                                                    Color colorM102 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, false, listItemColors.m296overlineContentColorXeAY9LY(interactiveListColorState152.enabled, interactiveListColorState152.dragged));
                                                                    zChanged15 = gapComposer2.changed(transitionInstanceUpdateTransition);
                                                                    objRememberedValue15 = gapComposer2.rememberedValue();
                                                                    if (!zChanged15) {
                                                                        objRememberedValue15 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 7));
                                                                        gapComposer2.updateRememberedValue(objRememberedValue15);
                                                                        gapComposer2.startReplaceGroup(1838452572);
                                                                        gapComposer2.end(false);
                                                                        final Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation52 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, colorM92, colorM102, finiteAnimationSpecM272valueyDoVZcs, twoWayConverterImpl52, gapComposer2, 0);
                                                                        InteractiveListColorState interactiveListColorState162 = (InteractiveListColorState) parcelableSnapshotMutableState2.getValue();
                                                                        gapComposer2.startReplaceGroup(-1535703933);
                                                                        long jM297supportingContentColorXeAY9LY2 = listItemColors.m297supportingContentColorXeAY9LY(interactiveListColorState162.enabled, interactiveListColorState162.dragged);
                                                                        gapComposer2.end(false);
                                                                        colorSpaceM483getColorSpaceimpl6 = Color.m483getColorSpaceimpl(jM297supportingContentColorXeAY9LY2);
                                                                        zChanged16 = gapComposer2.changed(colorSpaceM483getColorSpaceimpl6);
                                                                        objRememberedValue16 = gapComposer2.rememberedValue();
                                                                        if (!zChanged16) {
                                                                            objRememberedValue16 = IntIntPair$$ExternalSyntheticOutline0.m(colorVectorConverterKt$ColorToVector$1$1, new CallsKt$await$2$1((byte) 1, colorSpaceM483getColorSpaceimpl6), gapComposer2);
                                                                            TwoWayConverterImpl twoWayConverterImpl62 = (TwoWayConverterImpl) objRememberedValue16;
                                                                            if (transitionInstanceUpdateTransition.isSeeking()) {
                                                                            }
                                                                            InteractiveListColorState interactiveListColorState172 = (InteractiveListColorState) objM6;
                                                                            gapComposer2.startReplaceGroup(-1535703933);
                                                                            Color colorM112 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, z7, listItemColors.m297supportingContentColorXeAY9LY(interactiveListColorState172.enabled, interactiveListColorState172.dragged));
                                                                            zChanged17 = gapComposer2.changed(transitionInstanceUpdateTransition);
                                                                            objRememberedValue17 = gapComposer2.rememberedValue();
                                                                            if (!zChanged17) {
                                                                                objRememberedValue17 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 8));
                                                                                gapComposer2.updateRememberedValue(objRememberedValue17);
                                                                                InteractiveListColorState interactiveListColorState182 = (InteractiveListColorState) ((State) objRememberedValue17).getValue();
                                                                                gapComposer2.startReplaceGroup(-1535703933);
                                                                                Color colorM122 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, false, listItemColors.m297supportingContentColorXeAY9LY(interactiveListColorState182.enabled, interactiveListColorState182.dragged));
                                                                                zChanged18 = gapComposer2.changed(transitionInstanceUpdateTransition);
                                                                                objRememberedValue18 = gapComposer2.rememberedValue();
                                                                                if (!zChanged18) {
                                                                                    objRememberedValue18 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 9));
                                                                                    gapComposer2.updateRememberedValue(objRememberedValue18);
                                                                                    gapComposer2.startReplaceGroup(-1432794927);
                                                                                    gapComposer2.end(false);
                                                                                    final Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation62 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, colorM112, colorM122, finiteAnimationSpecM272valueyDoVZcs, twoWayConverterImpl62, gapComposer2, 0);
                                                                                    if (((Boolean) mutableState4.getValue()).booleanValue()) {
                                                                                    }
                                                                                    final AnimateAsState animateAsStateM18animateDpAsStateAjpBEmI2 = AnimateAsStateKt.m18animateDpAsStateAjpBEmI(f, finiteAnimationSpecM272valueyDoVZcs3, null, gapComposer2, 0, 12);
                                                                                    final Density density2 = (Density) gapComposer2.consume(CompositionLocalsKt.LocalDensity);
                                                                                    final LayoutDirection layoutDirection2 = (LayoutDirection) gapComposer2.consume(CompositionLocalsKt.LocalLayoutDirection);
                                                                                    StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = ContentColorKt.LocalContentColor;
                                                                                    Color color2 = (Color) transitionAnimationStateCreateTransitionAnimation22.getValue();
                                                                                    long j2 = color2.value;
                                                                                    final Function2 function252 = function24;
                                                                                    GapComposer gapComposer32 = gapComposer2;
                                                                                    Stack.CompositionLocalProvider(staticProvidableCompositionLocal2.defaultProvidedValue$runtime(color2), Expect_jvmKt.rememberComposableLambda(-1377981779, new Function2(function1, animateAsStateM18animateDpAsStateAjpBEmI2, density2, shape102, mutableInteractionSourceImpl, z, paddingValues, vertical, transitionAnimationStateCreateTransitionAnimation7, layoutDirection2, function2, transitionAnimationStateCreateTransitionAnimation32, function22, transitionAnimationStateCreateTransitionAnimation42, transitionAnimationStateCreateTransitionAnimation52, function252, transitionAnimationStateCreateTransitionAnimation62, composableLambdaImpl, transitionAnimationStateCreateTransitionAnimation22) { // from class: androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda3
                                                                                        public final /* synthetic */ Function1 f$1;
                                                                                        public final /* synthetic */ PaddingValues f$10;
                                                                                        public final /* synthetic */ Alignment.Vertical f$11;
                                                                                        public final /* synthetic */ State f$12;
                                                                                        public final /* synthetic */ LayoutDirection f$13;
                                                                                        public final /* synthetic */ Function2 f$15;
                                                                                        public final /* synthetic */ State f$16;
                                                                                        public final /* synthetic */ Function2 f$18;
                                                                                        public final /* synthetic */ State f$19;
                                                                                        public final /* synthetic */ State f$22;
                                                                                        public final /* synthetic */ Function2 f$24;
                                                                                        public final /* synthetic */ State f$25;
                                                                                        public final /* synthetic */ ComposableLambdaImpl f$27;
                                                                                        public final /* synthetic */ Transition.TransitionAnimationState f$28;
                                                                                        public final /* synthetic */ State f$3;
                                                                                        public final /* synthetic */ Density f$4;
                                                                                        public final /* synthetic */ Shape f$5;

                                                                                        {
                                                                                            this.f$10 = paddingValues;
                                                                                            this.f$11 = vertical;
                                                                                            this.f$12 = transitionAnimationStateCreateTransitionAnimation7;
                                                                                            this.f$13 = layoutDirection2;
                                                                                            this.f$15 = function2;
                                                                                            this.f$16 = transitionAnimationStateCreateTransitionAnimation32;
                                                                                            this.f$18 = function22;
                                                                                            this.f$19 = transitionAnimationStateCreateTransitionAnimation42;
                                                                                            this.f$22 = transitionAnimationStateCreateTransitionAnimation52;
                                                                                            this.f$24 = function252;
                                                                                            this.f$25 = transitionAnimationStateCreateTransitionAnimation62;
                                                                                            this.f$27 = composableLambdaImpl;
                                                                                            this.f$28 = transitionAnimationStateCreateTransitionAnimation22;
                                                                                        }

                                                                                        @Override // kotlin.jvm.functions.Function2
                                                                                        public final Object invoke(Object obj3, Object obj4) {
                                                                                            Composer composer2 = (Composer) obj3;
                                                                                            int iIntValue = ((Integer) obj4).intValue();
                                                                                            byte b = 0;
                                                                                            GapComposer gapComposer4 = (GapComposer) composer2;
                                                                                            if (gapComposer4.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                                                                Modifier modifierSemantics = SemanticsModifierKt.semantics(this.f$0, true, this.f$1);
                                                                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                                                                Modifier modifierThen = modifierSemantics.then(companion);
                                                                                                State state = this.f$3;
                                                                                                boolean zChanged25 = gapComposer4.changed(state);
                                                                                                Object objRememberedValue24 = gapComposer4.rememberedValue();
                                                                                                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                                                                if (zChanged25 || objRememberedValue24 == neverEqualPolicy) {
                                                                                                    objRememberedValue24 = new AppBarKt$$ExternalSyntheticLambda5((byte) 1, state);
                                                                                                    gapComposer4.updateRememberedValue(objRememberedValue24);
                                                                                                }
                                                                                                Modifier modifierLayout = RulerKt.layout(modifierThen, new ListItemKt$$ExternalSyntheticLambda17(b, (FloatProducer) objRememberedValue24));
                                                                                                Density density22 = this.f$4;
                                                                                                boolean zChanged26 = gapComposer4.changed(density22) | gapComposer4.changed(state);
                                                                                                Shape shape11 = this.f$5;
                                                                                                boolean zChanged27 = zChanged26 | gapComposer4.changed(shape11);
                                                                                                Object objRememberedValue25 = gapComposer4.rememberedValue();
                                                                                                if (zChanged27 || objRememberedValue25 == neverEqualPolicy) {
                                                                                                    objRememberedValue25 = new UtilsKt$$ExternalSyntheticLambda0((Object) density22, (Object) shape11, (Object) state, (byte) 15);
                                                                                                    gapComposer4.updateRememberedValue(objRememberedValue25);
                                                                                                }
                                                                                                Modifier modifierThen2 = ClipKt.clip(ImageKt.m39backgroundbw27NRU(ColorKt.graphicsLayer(modifierLayout, (Function1) objRememberedValue25), ((Color) this.f$12.getValue()).value, shape11), shape11).then(companion);
                                                                                                final PaddingValues paddingValues2 = this.f$10;
                                                                                                Modifier modifierPadding = OffsetKt.padding(modifierThen2, paddingValues2);
                                                                                                float fMo122calculateBottomPaddingD9Ej5fM = paddingValues2.mo122calculateBottomPaddingD9Ej5fM() + paddingValues2.mo125calculateTopPaddingD9Ej5fM() + CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                                final byte b2 = 0;
                                                                                                final LayoutDirection layoutDirection22 = this.f$13;
                                                                                                final Function2 function26 = this.f$15;
                                                                                                final State state2 = this.f$16;
                                                                                                ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1109808834, new Function2() { // from class: androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda9
                                                                                                    @Override // kotlin.jvm.functions.Function2
                                                                                                    public final Object invoke(Object obj5, Object obj6) {
                                                                                                        byte b32 = b2;
                                                                                                        Unit unit = Unit.INSTANCE;
                                                                                                        State state32 = state2;
                                                                                                        LayoutDirection layoutDirection3 = layoutDirection22;
                                                                                                        PaddingValues paddingValues3 = paddingValues2;
                                                                                                        Composer composer3 = (Composer) obj5;
                                                                                                        switch (b32) {
                                                                                                            case 0:
                                                                                                                int iIntValue2 = ((Integer) obj6).intValue();
                                                                                                                GapComposer gapComposer5 = (GapComposer) composer3;
                                                                                                                if (!gapComposer5.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                                                                                    gapComposer5.skipToGroupEnd();
                                                                                                                    break;
                                                                                                                } else {
                                                                                                                    ListItemKt.m301LeadingDecoratorYv3_QuU(OffsetKt.calculateStartPadding(paddingValues3, layoutDirection3), ((Color) state32.getValue()).value, function26, gapComposer5, 0);
                                                                                                                    break;
                                                                                                                }
                                                                                                            default:
                                                                                                                int iIntValue3 = ((Integer) obj6).intValue();
                                                                                                                GapComposer gapComposer6 = (GapComposer) composer3;
                                                                                                                if (!gapComposer6.shouldExecute(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                                                                                    gapComposer6.skipToGroupEnd();
                                                                                                                    break;
                                                                                                                } else {
                                                                                                                    ListItemKt.m304TrailingDecoratorYv3_QuU(OffsetKt.calculateEndPadding(paddingValues3, layoutDirection3), ((Color) state32.getValue()).value, function26, gapComposer6, 0);
                                                                                                                    break;
                                                                                                                }
                                                                                                        }
                                                                                                        return unit;
                                                                                                    }
                                                                                                }, gapComposer4);
                                                                                                final byte b3 = 1;
                                                                                                final Function2 function27 = this.f$18;
                                                                                                final State state3 = this.f$19;
                                                                                                ListItemKt.m300InteractiveListItemLayoutAFY4PWA(modifierPadding, this.f$11, fMo122calculateBottomPaddingD9Ej5fM, composableLambdaImplRememberComposableLambda, Expect_jvmKt.rememberComposableLambda(-1884904385, new Function2() { // from class: androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda9
                                                                                                    @Override // kotlin.jvm.functions.Function2
                                                                                                    public final Object invoke(Object obj5, Object obj6) {
                                                                                                        byte b32 = b3;
                                                                                                        Unit unit = Unit.INSTANCE;
                                                                                                        State state32 = state3;
                                                                                                        LayoutDirection layoutDirection3 = layoutDirection22;
                                                                                                        PaddingValues paddingValues3 = paddingValues2;
                                                                                                        Composer composer3 = (Composer) obj5;
                                                                                                        switch (b32) {
                                                                                                            case 0:
                                                                                                                int iIntValue2 = ((Integer) obj6).intValue();
                                                                                                                GapComposer gapComposer5 = (GapComposer) composer3;
                                                                                                                if (!gapComposer5.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                                                                                    gapComposer5.skipToGroupEnd();
                                                                                                                    break;
                                                                                                                } else {
                                                                                                                    ListItemKt.m301LeadingDecoratorYv3_QuU(OffsetKt.calculateStartPadding(paddingValues3, layoutDirection3), ((Color) state32.getValue()).value, function27, gapComposer5, 0);
                                                                                                                    break;
                                                                                                                }
                                                                                                            default:
                                                                                                                int iIntValue3 = ((Integer) obj6).intValue();
                                                                                                                GapComposer gapComposer6 = (GapComposer) composer3;
                                                                                                                if (!gapComposer6.shouldExecute(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                                                                                    gapComposer6.skipToGroupEnd();
                                                                                                                    break;
                                                                                                                } else {
                                                                                                                    ListItemKt.m304TrailingDecoratorYv3_QuU(OffsetKt.calculateEndPadding(paddingValues3, layoutDirection3), ((Color) state32.getValue()).value, function27, gapComposer6, 0);
                                                                                                                    break;
                                                                                                                }
                                                                                                        }
                                                                                                        return unit;
                                                                                                    }
                                                                                                }, gapComposer4), Expect_jvmKt.rememberComposableLambda(1634967360, new ListItemKt$$ExternalSyntheticLambda11(this.f$22, b), gapComposer4), Expect_jvmKt.rememberComposableLambda(859871809, new ButtonKt$$ExternalSyntheticLambda1(this.f$24, this.f$25, (byte) 18), gapComposer4), Expect_jvmKt.rememberComposableLambda(84776258, new ButtonKt$$ExternalSyntheticLambda1(this.f$27, this.f$28, (byte) 19), gapComposer4), gapComposer4, 14380032);
                                                                                            } else {
                                                                                                gapComposer4.skipToGroupEnd();
                                                                                            }
                                                                                            return Unit.INSTANCE;
                                                                                        }
                                                                                    }, gapComposer32), gapComposer32, 56);
                                                                                    gapComposer = gapComposer32;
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
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            gapComposer2.skipToGroupEnd();
            gapComposer = gapComposer2;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(i2);
                    ListItemKt.InteractiveListItem(modifier, composableLambdaImpl, function2, function22, function23, vertical, z, function1, listItemColors, listItemShapes, listItemElevation, paddingValues, (Composer) obj3, iUpdateChangedFlags, iUpdateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: InteractiveListItemLayout-AFY4PWA, reason: not valid java name */
    public static final void m300InteractiveListItemLayoutAFY4PWA(final Modifier modifier, final Alignment.Vertical vertical, final float f, final ComposableLambdaImpl composableLambdaImpl, final ComposableLambdaImpl composableLambdaImpl2, final ComposableLambdaImpl composableLambdaImpl3, final ComposableLambdaImpl composableLambdaImpl4, final ComposableLambdaImpl composableLambdaImpl5, Composer composer, final int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1749613557);
        int i2 = i | (gapComposer.changed(modifier) ? 4 : 2) | (gapComposer.changed(vertical) ? 32 : 16) | (gapComposer.changed(f) ? 256 : 128);
        byte b = 0;
        if (gapComposer.shouldExecute(i2 & 1, (4793491 & i2) != 4793490)) {
            boolean z = ((i2 & 896) == 256) | ((i2 & 112) == 32);
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (z || objRememberedValue == neverEqualPolicy) {
                objRememberedValue = new InteractiveListItemMeasurePolicy(vertical, f);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            InteractiveListItemMeasurePolicy interactiveListItemMeasurePolicy = (InteractiveListItemMeasurePolicy) objRememberedValue;
            ComposableLambdaImpl composableLambdaImpl6 = new ComposableLambdaImpl(true, 1271844412, new LayoutKt$$ExternalSyntheticLambda0(CollectionsKt__IterablesKt.listOf((Object[]) new Function2[]{composableLambdaImpl, composableLambdaImpl2, composableLambdaImpl3, composableLambdaImpl4, composableLambdaImpl5}), b));
            boolean zChanged = gapComposer.changed(interactiveListItemMeasurePolicy);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = new MultiContentMeasurePolicyImpl(interactiveListItemMeasurePolicy);
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue2;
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
            Stack.m390setimpl(gapComposer, measurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            Fragment$5$$ExternalSyntheticOutline0.m(0, composableLambdaImpl6, gapComposer, true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(vertical, f, composableLambdaImpl, composableLambdaImpl2, composableLambdaImpl3, composableLambdaImpl4, composableLambdaImpl5, i) { // from class: androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda16
                public final /* synthetic */ Alignment.Vertical f$1;
                public final /* synthetic */ float f$2;
                public final /* synthetic */ ComposableLambdaImpl f$3;
                public final /* synthetic */ ComposableLambdaImpl f$4;
                public final /* synthetic */ ComposableLambdaImpl f$5;
                public final /* synthetic */ ComposableLambdaImpl f$6;
                public final /* synthetic */ ComposableLambdaImpl f$7;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(14380033);
                    ListItemKt.m300InteractiveListItemLayoutAFY4PWA(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: LeadingDecorator-Yv3_QuU, reason: not valid java name */
    public static final void m301LeadingDecoratorYv3_QuU(float f, long j, Function2 function2, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(724431569);
        int i2 = i | (gapComposer.changed(f) ? 4 : 2) | (gapComposer.changed(j) ? 32 : 16) | (gapComposer.changed(13) ? 256 : 128) | (gapComposer.changedInstance(function2) ? 2048 : 1024);
        if (!gapComposer.shouldExecute(i2 & 1, (i2 & 1171) != 1170)) {
            gapComposer.skipToGroupEnd();
        } else if (function2 != null) {
            gapComposer.startReplaceGroup(-669606954);
            Modifier modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(Modifier.Companion.$$INSTANCE, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 12.0f, CropImageView.DEFAULT_ASPECT_RATIO, 11);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM139paddingqDBjuR0$default);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(LayoutNode.Constructor);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            float f2 = 12.0f + f + CropImageView.DEFAULT_ASPECT_RATIO;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = InteractiveComponentSizeKt.LocalMinimumInteractiveComponentSize;
            float f3 = ((Dp) gapComposer.consume(staticProvidableCompositionLocal)).value;
            if (Float.isNaN(f3)) {
                f3 = 0.0f;
            }
            Icons$Filled.m371ProvideContentColorTextStyleKTwxG1Y(j, CardKt.getValue(13, gapComposer), new ProvidedValue[]{staticProvidableCompositionLocal.defaultProvidedValue$runtime((Dp) UuidKt.coerceAtLeast(new Dp((f3 - f2) + CropImageView.DEFAULT_ASPECT_RATIO), new Dp(CropImageView.DEFAULT_ASPECT_RATIO)))}, function2, gapComposer, ((i2 >> 3) & 14) | 512 | (i2 & 7168));
            gapComposer.end(true);
            gapComposer.end(false);
        } else {
            gapComposer.startReplaceGroup(-668935215);
            gapComposer.end(false);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new TooltipKt$$ExternalSyntheticLambda10(f, j, function2, i, (byte) 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ListItem(Modifier modifier, boolean z, final Function2 function2, Function2 function22, Function2 function23, Alignment.Vertical vertical, ListItemShapes listItemShapes, final ListItemColors listItemColors, ListItemElevation listItemElevation, PaddingValues paddingValues, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Function2 function24;
        int i4;
        final Function2 function25;
        int i5;
        GapComposer gapComposer;
        final boolean z2;
        final Alignment.Vertical vertical2;
        final ListItemShapes listItemShapes2;
        final ListItemElevation listItemElevation2;
        final PaddingValues paddingValues2;
        final Modifier modifier3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        ListItemShapes listItemShapes3;
        int i6;
        Alignment.Vertical vertical3;
        ListItemShapes listItemShapes4;
        ListItemElevation listItemElevation3;
        PaddingValues paddingValues3;
        boolean z3;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1740297960);
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            i3 = (gapComposer2.changed(modifier2) ? 4 : 2) | i;
        }
        int i8 = i3 | 48;
        int i9 = i2 & 8;
        if (i9 != 0) {
            i8 = i3 | 3120;
        } else {
            if ((i & 3072) == 0) {
                function24 = function22;
                i8 |= gapComposer2.changedInstance(function24) ? 2048 : 1024;
            }
            int i10 = i8 | 24576;
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    function25 = function23;
                    i10 |= gapComposer2.changedInstance(function25) ? 131072 : 65536;
                }
                i5 = i10 | 4718592 | (gapComposer2.changed(listItemColors) ? 67108864 : 33554432) | WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                if (gapComposer2.shouldExecute(i5 & 1, (306783379 & i5) != 306783378)) {
                    gapComposer2.startDefaults();
                    int i11 = i & 1;
                    Object obj = Composer.Companion.Empty;
                    if (i11 == 0 || gapComposer2.getDefaultsInvalid()) {
                        if (i7 != 0) {
                            modifier2 = Modifier.Companion.$$INSTANCE;
                        }
                        if (i9 != 0) {
                            function24 = null;
                        }
                        if (i4 != 0) {
                            function25 = null;
                        }
                        PaddingValuesImpl paddingValuesImpl = ListItemDefaults.ContentPadding;
                        final Density density = (Density) gapComposer2.consume(CompositionLocalsKt.LocalDensity);
                        boolean zChanged = gapComposer2.changed(density);
                        Object objRememberedValue = gapComposer2.rememberedValue();
                        if (zChanged || objRememberedValue == obj) {
                            objRememberedValue = new Alignment.Vertical() { // from class: androidx.compose.material3.ListItemDefaults$$ExternalSyntheticLambda0
                                @Override // androidx.compose.ui.Alignment.Vertical
                                public final int align(int i12, int i13) {
                                    return (i13 < density.mo75roundToPx0680j_4(ListItemKt.InteractiveListVerticalAlignmentBreakpoint) ? Alignment.Companion.CenterVertically : Alignment.Companion.Top).align(i12, i13);
                                }
                            };
                            gapComposer2.updateRememberedValue(objRememberedValue);
                        }
                        Alignment.Vertical vertical4 = (Alignment.Vertical) objRememberedValue;
                        Shapes shapes = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).shapes;
                        ListItemShapes listItemShapes5 = shapes.defaultListItemShapesCached;
                        if (listItemShapes5 == null) {
                            listItemShapes3 = new ListItemShapes(ShapesKt.m325fromTokenCLvlw10(shapes, 4), ShapesKt.m325fromTokenCLvlw10(shapes, 7), ShapesKt.m325fromTokenCLvlw10(shapes, 7), ShapesKt.m325fromTokenCLvlw10(shapes, 7), ShapesKt.m325fromTokenCLvlw10(shapes, 12), ShapesKt.m325fromTokenCLvlw10(shapes, 7));
                            shapes.defaultListItemShapesCached = listItemShapes3;
                        } else {
                            listItemShapes3 = listItemShapes5;
                        }
                        i6 = i5 & (-1912078337);
                        vertical3 = vertical4;
                        listItemShapes4 = listItemShapes3;
                        listItemElevation3 = new ListItemElevation();
                        paddingValues3 = ListItemDefaults.ContentPadding;
                        z3 = true;
                    } else {
                        gapComposer2.skipToGroupEnd();
                        vertical3 = vertical;
                        listItemShapes4 = listItemShapes;
                        listItemElevation3 = listItemElevation;
                        paddingValues3 = paddingValues;
                        i6 = i5 & (-1912078337);
                        z3 = z;
                    }
                    Function2 function26 = function24;
                    Function2 function27 = function25;
                    gapComposer2.endDefaults();
                    Object objRememberedValue2 = gapComposer2.rememberedValue();
                    if (objRememberedValue2 == obj) {
                        objRememberedValue2 = new CookieKt$$ExternalSyntheticLambda3((byte) 1, z3);
                        gapComposer2.updateRememberedValue(objRememberedValue2);
                    }
                    gapComposer = gapComposer2;
                    boolean z4 = z3;
                    Modifier modifier4 = modifier2;
                    InteractiveListItem(modifier4, composableLambdaImpl, function2, function26, function27, vertical3, z4, (Function1) objRememberedValue2, listItemColors, listItemShapes4, listItemElevation3, paddingValues3, gapComposer, (i6 & 14) | 100663728 | (i6 & 7168) | 24576 | (458752 & i6) | 12582912, (57344 & (i6 >> 12)) | 12586422);
                    modifier3 = modifier4;
                    function24 = function26;
                    function25 = function27;
                    vertical2 = vertical3;
                    z2 = z4;
                    listItemShapes2 = listItemShapes4;
                    listItemElevation2 = listItemElevation3;
                    paddingValues2 = paddingValues3;
                } else {
                    gapComposer = gapComposer2;
                    gapComposer.skipToGroupEnd();
                    z2 = z;
                    vertical2 = vertical;
                    listItemShapes2 = listItemShapes;
                    listItemElevation2 = listItemElevation;
                    paddingValues2 = paddingValues;
                    modifier3 = modifier2;
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                            ListItemKt.ListItem(modifier3, z2, function2, function24, function25, vertical2, listItemShapes2, listItemColors, listItemElevation2, paddingValues2, composableLambdaImpl, (Composer) obj2, iUpdateChangedFlags, i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i10 = 221184 | i8;
            function25 = function23;
            i5 = i10 | 4718592 | (gapComposer2.changed(listItemColors) ? 67108864 : 33554432) | WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
            if (gapComposer2.shouldExecute(i5 & 1, (306783379 & i5) != 306783378)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        function24 = function22;
        int i102 = i8 | 24576;
        i4 = i2 & 32;
        if (i4 != 0) {
        }
        function25 = function23;
        i5 = i102 | 4718592 | (gapComposer2.changed(listItemColors) ? 67108864 : 33554432) | WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
        if (gapComposer2.shouldExecute(i5 & 1, (306783379 & i5) != 306783378)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    /* renamed from: OverlineDecorator-rcwGITA, reason: not valid java name */
    public static final void m302OverlineDecoratorrcwGITA(long j, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(242327385);
        int i2 = (gapComposer.changed(j) ? 4 : 2) | i | (gapComposer.changed(11) ? 32 : 16) | (gapComposer.changedInstance(null) ? 256 : 128);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            gapComposer.startReplaceGroup(-664553815);
            gapComposer.end(false);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ListItemKt$$ExternalSyntheticLambda18(j, i);
        }
    }

    /* renamed from: SupportingDecorator-rcwGITA, reason: not valid java name */
    public static final void m303SupportingDecoratorrcwGITA(long j, Function2 function2, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(430226372);
        int i2 = i | (gapComposer.changed(j) ? 4 : 2) | (gapComposer.changed(1) ? 32 : 16) | (gapComposer.changedInstance(function2) ? 256 : 128);
        if (!gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            gapComposer.skipToGroupEnd();
        } else if (function2 != null) {
            gapComposer.startReplaceGroup(691586193);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, Modifier.Companion.$$INSTANCE);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(LayoutNode.Constructor);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            Icons$Filled.m370ProvideContentColorTextStyle3JVO9M(j, CardKt.getValue(1, gapComposer), function2, gapComposer, i2 & 910);
            gapComposer.end(true);
            gapComposer.end(false);
        } else {
            gapComposer.startReplaceGroup(691783198);
            gapComposer.end(false);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ChipKt$$ExternalSyntheticLambda13(j, function2, i, (byte) 2);
        }
    }

    /* renamed from: TrailingDecorator-Yv3_QuU, reason: not valid java name */
    public static final void m304TrailingDecoratorYv3_QuU(float f, long j, Function2 function2, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1549722463);
        int i2 = i | (gapComposer.changed(f) ? 4 : 2) | (gapComposer.changed(j) ? 32 : 16) | (gapComposer.changed(11) ? 256 : 128) | (gapComposer.changedInstance(function2) ? 2048 : 1024);
        if (!gapComposer.shouldExecute(i2 & 1, (i2 & 1171) != 1170)) {
            gapComposer.skipToGroupEnd();
        } else if (function2 != null) {
            gapComposer.startReplaceGroup(1178612904);
            Modifier modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(Modifier.Companion.$$INSTANCE, 12.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 14);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM139paddingqDBjuR0$default);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(LayoutNode.Constructor);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            float f2 = 12.0f + f + CropImageView.DEFAULT_ASPECT_RATIO;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = InteractiveComponentSizeKt.LocalMinimumInteractiveComponentSize;
            float f3 = ((Dp) gapComposer.consume(staticProvidableCompositionLocal)).value;
            if (Float.isNaN(f3)) {
                f3 = 0.0f;
            }
            Icons$Filled.m371ProvideContentColorTextStyleKTwxG1Y(j, CardKt.getValue(11, gapComposer), new ProvidedValue[]{staticProvidableCompositionLocal.defaultProvidedValue$runtime((Dp) UuidKt.coerceAtLeast(new Dp((f3 - f2) + CropImageView.DEFAULT_ASPECT_RATIO), new Dp(CropImageView.DEFAULT_ASPECT_RATIO)))}, function2, gapComposer, ((i2 >> 3) & 14) | 512 | (i2 & 7168));
            gapComposer.end(true);
            gapComposer.end(false);
        } else {
            gapComposer.startReplaceGroup(1179284643);
            gapComposer.end(false);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new TooltipKt$$ExternalSyntheticLambda10(f, j, function2, i, (byte) 1);
        }
    }
}
