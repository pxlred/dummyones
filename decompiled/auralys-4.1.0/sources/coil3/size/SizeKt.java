package coil3.size;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.Trace;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.EdgeEffect;
import androidx.activity.compose.BackHandlerKt$$ExternalSyntheticLambda2;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.collection.FloatFloatPair;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.internal.Lock;
import androidx.compose.animation.FlingCalculator;
import androidx.compose.animation.core.AnimateAsState;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.BringIntoViewSpec;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.interaction.FocusInteractionKt$collectIsFocusedAsState$1$1;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.OffsetKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScopeImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.MultiLaneCacheWindow;
import androidx.compose.foundation.pager.PageSize;
import androidx.compose.foundation.pager.PagerBeyondBoundsState;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerState$$ExternalSyntheticLambda2;
import androidx.compose.foundation.pager.PagerWrapperFlingBehavior;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda14;
import androidx.compose.material3.ScrimKt$Scrim$dismissModifier$1$1;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda2;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda3;
import androidx.compose.material3.internal.FloatProducer;
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults;
import androidx.compose.material3.pulltorefresh.PullToRefreshElement;
import androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda6;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.composer.gapbuffer.changelist.Operations;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.autofill.ContentDataType$Companion;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.TailModifierNode;
import androidx.compose.ui.relocation.BringIntoViewModifierNode;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.MultiParagraph$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.font.AndroidFontResolveInterceptor;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.FontWeightAdjustmentHelperApi31;
import androidx.compose.ui.text.intl.Locale;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry;
import androidx.core.provider.FontsContractCompat$FontInfo;
import androidx.core.view.KeyEventDispatcher$Component;
import androidx.core.view.ViewCompat;
import androidx.core.widget.EdgeEffectCompat$Api31Impl;
import androidx.emoji2.text.EmojiProcessor;
import androidx.graphics.shapes.CornerRounding;
import androidx.graphics.shapes.Cubic;
import androidx.graphics.shapes.Feature;
import androidx.graphics.shapes.RoundedCorner;
import androidx.graphics.shapes.RoundedPolygon;
import androidx.graphics.shapes.Utils;
import androidx.media3.datasource.DataSource;
import androidx.media3.extractor.text.ttml.TtmlStyle;
import androidx.navigation.NamedNavArgument;
import androidx.navigation.NavArgument;
import androidx.navigation.NavArgumentBuilder;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavType;
import androidx.navigation.NavigatorProvider;
import androidx.navigation.compose.ComposeNavigator;
import androidx.navigation.compose.ComposeNavigatorDestinationBuilder;
import androidx.navigation.internal.NavContext;
import androidx.room.RoomDatabase$$ExternalSyntheticLambda0;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import coil3.ComponentRegistry$Builder$$ExternalSyntheticLambda2;
import coil3.size.Dimension;
import coil3.size.SizeKt;
import coil3.util.LifecyclesKt;
import coil3.util.UtilsKt;
import com.dokar.quickjs.QuickJsException;
import com.google.common.math.IntMath;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.metrolist.music.lyrics.LyricsUtils$$ExternalSyntheticLambda0;
import com.metrolist.music.ui.component.TimeTransferKt$$ExternalSyntheticLambda3;
import com.metrolist.music.ui.screens.StatsScreenKt$$ExternalSyntheticLambda6;
import com.metrolist.music.utils.DataStoreKt$dataStore$2$2;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.utils.io.ByteChannelKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.IntIterator;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.LinesSequence;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeReference;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KProperty0;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.TransformingSequence;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__IndentKt$$ExternalSyntheticLambda0;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.ConnectionSpec;
import okhttp3.Dispatcher;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.Okio__OkioKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class SizeKt {
    public static boolean sActionBarFieldsFetched = false;
    public static Method sActionBarOnMenuKeyMethod = null;
    public static boolean sDialogFieldsFetched = false;
    public static Field sDialogKeyListenerField;

    public SizeKt() {
        new ConcurrentHashMap();
    }

    /* renamed from: CircularArrowProgressIndicator-RPmYEkk, reason: not valid java name */
    public static final void m860CircularArrowProgressIndicatorRPmYEkk(FloatProducer floatProducer, long j, Composer composer, int i) {
        GapComposer gapComposer;
        Modifier modifier;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1353562852);
        int i2 = i | (gapComposer2.changed(floatProducer) ? 4 : 2) | (gapComposer2.changed(j) ? 32 : 16);
        if (gapComposer2.shouldExecute(i2 & 1, (i2 & 19) != 18)) {
            Object objRememberedValue = gapComposer2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            Object obj = objRememberedValue;
            if (objRememberedValue == neverEqualPolicy) {
                AndroidPath androidPathPath = AndroidPath_androidKt.Path();
                androidPathPath.m471setFillTypeoQ8Xj4U(1);
                gapComposer2.updateRememberedValue(androidPathPath);
                obj = androidPathPath;
            }
            AndroidPath androidPath = (AndroidPath) obj;
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new RoomDatabase$$ExternalSyntheticLambda0(b, floatProducer));
                gapComposer2.updateRememberedValue(objRememberedValue2);
            }
            AnimateAsState animateAsStateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(((Number) ((State) objRememberedValue2).getValue()).floatValue(), CardKt.m272valueyDoVZcs(3, gapComposer2), null, gapComposer2, 0, 28);
            gapComposer = gapComposer2;
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (z || objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = new TextKt$$ExternalSyntheticLambda2((byte) 9, floatProducer);
                gapComposer.updateRememberedValue(objRememberedValue3);
            }
            Modifier modifierM151size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m151size3ABfNKs(SemanticsModifierKt.clearAndSetSemantics(Modifier.Companion.$$INSTANCE, (Function1) objRememberedValue3), 16.0f);
            int i4 = (i3 != 4 ? (char) 0 : (char) 1) | (gapComposer.changed(animateAsStateAnimateFloatAsState) ? 1 : 0) | ((i2 & 112) != 32 ? (byte) 0 : (byte) 1) | (gapComposer.changedInstance(androidPath) ? 1 : 0);
            Object objRememberedValue4 = gapComposer.rememberedValue();
            if (i4 != 0 || objRememberedValue4 == neverEqualPolicy) {
                modifier = modifierM151size3ABfNKs;
                MultiParagraph$$ExternalSyntheticLambda0 multiParagraph$$ExternalSyntheticLambda0 = new MultiParagraph$$ExternalSyntheticLambda0(floatProducer, animateAsStateAnimateFloatAsState, j, androidPath, (byte) 2);
                gapComposer.updateRememberedValue(multiParagraph$$ExternalSyntheticLambda0);
                objRememberedValue4 = multiParagraph$$ExternalSyntheticLambda0;
            } else {
                modifier = modifierM151size3ABfNKs;
            }
            ImageKt.Canvas(0, gapComposer, modifier, (Function1) objRememberedValue4);
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ListItemKt$$ExternalSyntheticLambda14(floatProducer, j, i, (byte) 1);
        }
    }

    public static final long Offset(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x0385 A[PHI: r3
      0x0385: PHI (r3v50 int) = (r3v43 int), (r3v51 int) binds: [B:248:0x0383, B:244:0x037c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04a8  */
    /* renamed from: Pager-WMpiP2s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m861PagerWMpiP2s(final Modifier modifier, PagerState pagerState, final PaddingValuesImpl paddingValuesImpl, final Orientation orientation, SnapFlingBehavior snapFlingBehavior, final boolean z, final AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, int i, final float f, final PageSize pageSize, NestedScrollConnection nestedScrollConnection, final Alignment.Horizontal horizontal, final Alignment.Vertical vertical, final SnapPosition snapPosition, final BringIntoViewSpec bringIntoViewSpec, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        NestedScrollConnection nestedScrollConnection2;
        SnapFlingBehavior snapFlingBehavior2;
        GapComposer gapComposer;
        final int i6;
        PagerState pagerState2;
        int i7;
        boolean z2;
        boolean zChanged;
        Object obj;
        int i8;
        final Orientation orientation2;
        final CoroutineScope coroutineScope;
        int i9;
        final PagerState pagerState3;
        KProperty0 kProperty0;
        final boolean z3;
        boolean zChanged2;
        Object objRememberedValue;
        boolean z4;
        Object objRememberedValue2;
        Modifier modifierLazyLayoutBeyondBoundsModifier;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1281159999);
        if ((i2 & 6) == 0) {
            i4 = i2 | (gapComposer2.changed(modifier) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gapComposer2.changed(pagerState) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gapComposer2.changed(paddingValuesImpl) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= gapComposer2.changed(false) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= gapComposer2.changed(orientation.ordinal()) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= gapComposer2.changed(snapFlingBehavior) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= gapComposer2.changed(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= gapComposer2.changed(androidEdgeEffectOverscrollEffect) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= gapComposer2.changed(i) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= gapComposer2.changed(f) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (gapComposer2.changed(pageSize) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= gapComposer2.changedInstance(nestedScrollConnection) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= gapComposer2.changedInstance(null) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= gapComposer2.changed(horizontal) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= gapComposer2.changed(vertical) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= gapComposer2.changed(snapPosition) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= gapComposer2.changed(bringIntoViewSpec) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= gapComposer2.changedInstance(composableLambdaImpl) ? 8388608 : 4194304;
        }
        int i10 = i5;
        if (gapComposer2.shouldExecute(i4 & 1, ((i4 & 306783379) == 306783378 && (4793491 & i10) == 4793490) ? false : true)) {
            if (i < 0) {
                InlineClassHelperKt.throwIllegalArgumentException("beyondViewportPageCount should be greater than or equal to 0, you selected " + i);
            }
            int i11 = i4 & 112;
            boolean z5 = i11 == 32;
            Object objRememberedValue3 = gapComposer2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (z5 || objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = new PagerState$$ExternalSyntheticLambda2(pagerState, (byte) 1);
                gapComposer2.updateRememberedValue(objRememberedValue3);
            }
            Function0 function0 = (Function0) objRememberedValue3;
            int i12 = i4 >> 3;
            int i13 = i12 & 14;
            int i14 = i13 | ((i10 >> 18) & 112) | (i10 & 896);
            MutableState mutableStateRememberUpdatedState = Stack.rememberUpdatedState(composableLambdaImpl, gapComposer2);
            MutableState mutableStateRememberUpdatedState2 = Stack.rememberUpdatedState(null, gapComposer2);
            boolean zChanged3 = ((((i14 & 14) ^ 6) > 4 && gapComposer2.changed(pagerState)) || (i14 & 6) == 4) | gapComposer2.changed(mutableStateRememberUpdatedState) | gapComposer2.changed(mutableStateRememberUpdatedState2) | gapComposer2.changed(function0);
            Object objRememberedValue4 = gapComposer2.rememberedValue();
            if (zChanged3 || objRememberedValue4 == neverEqualPolicy) {
                NeverEqualPolicy neverEqualPolicy2 = NeverEqualPolicy.INSTANCE$1;
                TimeTransferKt$$ExternalSyntheticLambda3 timeTransferKt$$ExternalSyntheticLambda3 = new TimeTransferKt$$ExternalSyntheticLambda3(mutableStateRememberUpdatedState, mutableStateRememberUpdatedState2, function0, (byte) 1);
                EmojiProcessor emojiProcessor = SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel;
                objRememberedValue4 = new DataStoreKt$dataStore$2$2(new DerivedSnapshotState(new Recomposer$$ExternalSyntheticLambda6((Object) new DerivedSnapshotState(timeTransferKt$$ExternalSyntheticLambda3, neverEqualPolicy2), (Object) pagerState, (byte) 8), neverEqualPolicy2), State.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 3);
                gapComposer2.updateRememberedValue(objRememberedValue4);
            }
            final KProperty0 kProperty02 = (KProperty0) objRememberedValue4;
            Object objRememberedValue5 = gapComposer2.rememberedValue();
            if (objRememberedValue5 == neverEqualPolicy) {
                objRememberedValue5 = Stack.createCompositionCoroutineScope(gapComposer2);
                gapComposer2.updateRememberedValue(objRememberedValue5);
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue5;
            boolean z6 = i11 == 32;
            Object objRememberedValue6 = gapComposer2.rememberedValue();
            if (z6 || objRememberedValue6 == neverEqualPolicy) {
                objRememberedValue6 = new PagerState$$ExternalSyntheticLambda2(pagerState, (byte) 2);
                gapComposer2.updateRememberedValue(objRememberedValue6);
            }
            final Function0 function02 = (Function0) objRememberedValue6;
            int i15 = i4 >> 9;
            int i16 = (i4 & 65520) | (i15 & 458752) | (i15 & 3670016) | ((i10 << 21) & 29360128);
            int i17 = i10 << 15;
            int i18 = i16 | (i17 & 234881024) | (i17 & 1879048192);
            int i19 = i10 >> 15;
            boolean zChanged4 = ((((i18 & 896) ^ 384) > 256 && gapComposer2.changed(paddingValuesImpl)) || (i18 & 384) == 256) | ((((i18 & 112) ^ 48) > 32 && gapComposer2.changed(pagerState)) || (i18 & 48) == 32) | ((((i18 & 7168) ^ 3072) > 2048 && gapComposer2.changed(false)) || (i18 & 3072) == 2048) | ((((57344 & i18) ^ 24576) > 16384 && gapComposer2.changed(orientation.ordinal())) || (i18 & 24576) == 16384) | ((((i18 & 234881024) ^ 100663296) > 67108864 && gapComposer2.changed(horizontal)) || (i18 & 100663296) == 67108864) | ((((i18 & 1879048192) ^ 805306368) > 536870912 && gapComposer2.changed(vertical)) || (i18 & 805306368) == 536870912) | ((((i18 & 3670016) ^ 1572864) > 1048576 && gapComposer2.changed(f)) || (i18 & 1572864) == 1048576) | ((((i18 & 29360128) ^ 12582912) > 8388608 && gapComposer2.changed(pageSize)) || (i18 & 12582912) == 8388608) | ((((i19 & 14) ^ 6) > 4 && gapComposer2.changed(snapPosition)) || (i19 & 6) == 4) | gapComposer2.changed(function02);
            if (((i18 & 458752) ^ 196608) > 131072) {
                i7 = i;
                if (gapComposer2.changed(i7)) {
                    z2 = true;
                    zChanged = zChanged4 | z2 | gapComposer2.changed(coroutineScope2);
                    Object objRememberedValue7 = gapComposer2.rememberedValue();
                    if (!zChanged || objRememberedValue7 == neverEqualPolicy) {
                        i8 = i11;
                        gapComposer = gapComposer2;
                        orientation2 = orientation;
                        coroutineScope = coroutineScope2;
                        i6 = i7;
                        i9 = 4;
                        pagerState3 = pagerState;
                        obj = new LazyLayoutMeasurePolicy() { // from class: androidx.compose.foundation.pager.PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r13v21, types: [kotlin.collections.EmptyList] */
                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy
                            /* renamed from: measure-0kLqBqw */
                            public final MeasureResult mo159measure0kLqBqw(LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl, long j) {
                                int i20;
                                int iM783getMaxHeightimpl;
                                SubcomposeMeasureScope subcomposeMeasureScope;
                                int i21;
                                int iM784getMaxWidthimpl;
                                int i22;
                                int iM783getMaxHeightimpl2;
                                int i23;
                                Alignment.Vertical vertical2;
                                MutableState mutableState;
                                Alignment.Horizontal horizontal2;
                                PagerState pagerState4;
                                int i24;
                                ArrayDeque arrayDeque;
                                long j2;
                                int i25;
                                int i26;
                                int i27;
                                int i28;
                                int i29;
                                int i30;
                                int i31;
                                int i32;
                                ArrayDeque arrayDeque2;
                                int i33;
                                int i34;
                                int i35;
                                int i36;
                                int i37;
                                int i38;
                                int i39;
                                MeasuredPage measuredPage;
                                int i40;
                                ArrayDeque arrayDeque3;
                                int i41;
                                int i42;
                                long j3;
                                int i43;
                                ArrayList arrayList;
                                int i44;
                                int i45;
                                ArrayList arrayList2;
                                int i46;
                                ArrayList arrayList3;
                                int i47;
                                int i48;
                                int i49;
                                MeasuredPage measuredPage2;
                                long j4;
                                Orientation orientation3;
                                ArrayDeque arrayDeque4;
                                int i50;
                                SubcomposeMeasureScope subcomposeMeasureScope2;
                                ArrayList arrayList4;
                                int i51;
                                ArrayList arrayList5;
                                ArrayList arrayList6;
                                ArrayList arrayList7;
                                ArrayList arrayList8;
                                SnapPosition snapPosition2;
                                Object obj2;
                                PagerMeasureResult pagerMeasureResult;
                                LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl2;
                                int i52;
                                int i53;
                                int i54;
                                Orientation orientation4;
                                Alignment.Horizontal horizontal3;
                                long j5;
                                Alignment.Vertical vertical3;
                                int i55;
                                int i56;
                                int i57;
                                MutableIntList mutableIntList;
                                ArrayDeque arrayDeque5;
                                PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1 pagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1 = this;
                                SubcomposeMeasureScope subcomposeMeasureScope3 = lazyLayoutMeasureScopeImpl.subcomposeMeasureScope;
                                PagerState pagerState5 = pagerState3;
                                pagerState5.measurementScopeInvalidator.getValue();
                                Orientation orientation5 = orientation2;
                                Orientation orientation6 = Orientation.Vertical;
                                boolean z7 = orientation5 == orientation6;
                                ImageKt.m44checkScrollableContainerConstraintsK40F9xA(j, z7 ? orientation6 : Orientation.Horizontal);
                                PaddingValuesImpl paddingValuesImpl2 = paddingValuesImpl;
                                int iMo75roundToPx0680j_4 = z7 ? subcomposeMeasureScope3.mo75roundToPx0680j_4(paddingValuesImpl2.mo123calculateLeftPaddingu2uoSUM(subcomposeMeasureScope3.getLayoutDirection())) : subcomposeMeasureScope3.mo75roundToPx0680j_4(OffsetKt.calculateStartPadding(paddingValuesImpl2, subcomposeMeasureScope3.getLayoutDirection()));
                                int iMo75roundToPx0680j_42 = z7 ? subcomposeMeasureScope3.mo75roundToPx0680j_4(paddingValuesImpl2.mo124calculateRightPaddingu2uoSUM(subcomposeMeasureScope3.getLayoutDirection())) : subcomposeMeasureScope3.mo75roundToPx0680j_4(OffsetKt.calculateEndPadding(paddingValuesImpl2, subcomposeMeasureScope3.getLayoutDirection()));
                                int iMo75roundToPx0680j_43 = subcomposeMeasureScope3.mo75roundToPx0680j_4(paddingValuesImpl2.top);
                                int iMo75roundToPx0680j_44 = subcomposeMeasureScope3.mo75roundToPx0680j_4(paddingValuesImpl2.bottom) + iMo75roundToPx0680j_43;
                                int i58 = iMo75roundToPx0680j_4 + iMo75roundToPx0680j_42;
                                int i59 = z7 ? iMo75roundToPx0680j_44 : i58;
                                if (z7) {
                                    iMo75roundToPx0680j_42 = iMo75roundToPx0680j_43;
                                } else if (!z7) {
                                    iMo75roundToPx0680j_42 = iMo75roundToPx0680j_4;
                                }
                                int i60 = i59 - iMo75roundToPx0680j_42;
                                long jM793offsetNN6EwU = ConstraintsKt.m793offsetNN6EwU(-i58, -iMo75roundToPx0680j_44, j);
                                pagerState5.density = lazyLayoutMeasureScopeImpl;
                                int iMo75roundToPx0680j_45 = subcomposeMeasureScope3.mo75roundToPx0680j_4(f);
                                int iM783getMaxHeightimpl3 = z7 ? Constraints.m783getMaxHeightimpl(j) - iMo75roundToPx0680j_44 : Constraints.m784getMaxWidthimpl(j) - i58;
                                long j6 = (iMo75roundToPx0680j_4 << 32) | (iMo75roundToPx0680j_43 & 4294967295L);
                                int iCalculateMainAxisPageSize = pageSize.calculateMainAxisPageSize(iM783getMaxHeightimpl3, iMo75roundToPx0680j_45);
                                int i61 = iCalculateMainAxisPageSize < 0 ? 0 : iCalculateMainAxisPageSize;
                                int iM784getMaxWidthimpl2 = orientation5 == orientation6 ? Constraints.m784getMaxWidthimpl(jM793offsetNN6EwU) : i61;
                                if (orientation5 != orientation6) {
                                    i20 = iMo75roundToPx0680j_45;
                                    iM783getMaxHeightimpl = Constraints.m783getMaxHeightimpl(jM793offsetNN6EwU);
                                } else {
                                    i20 = iMo75roundToPx0680j_45;
                                    iM783getMaxHeightimpl = i61;
                                }
                                long j7 = j6;
                                ConstraintsKt.Constraints$default(0, iM784getMaxWidthimpl2, 0, iM783getMaxHeightimpl, 5);
                                PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider = (PagerLazyLayoutItemProvider) kProperty02.invoke();
                                SnapPosition snapPosition3 = snapPosition;
                                Snapshot currentThreadSnapshot = Lock.getCurrentThreadSnapshot();
                                Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                                int i62 = iM783getMaxHeightimpl3;
                                Snapshot snapshotMakeCurrentNonObservable = Lock.makeCurrentNonObservable(currentThreadSnapshot);
                                try {
                                    int currentPage = pagerState5.getCurrentPage();
                                    int i63 = i61;
                                    PagerScrollPosition pagerScrollPosition = pagerState5.scrollPosition;
                                    int iFindIndexByKey = LazyLayoutKt.findIndexByKey(currentPage, pagerLazyLayoutItemProvider, pagerScrollPosition.lastKnownCurrentPageKey);
                                    if (currentPage != iFindIndexByKey) {
                                        subcomposeMeasureScope = subcomposeMeasureScope3;
                                        pagerScrollPosition.currentPage$delegate.setIntValue(iFindIndexByKey);
                                        pagerScrollPosition.nearestRangeState.update(currentPage);
                                    } else {
                                        subcomposeMeasureScope = subcomposeMeasureScope3;
                                    }
                                    int currentPage2 = pagerState5.getCurrentPage();
                                    float currentPageOffsetFraction = pagerState5.getCurrentPageOffsetFraction();
                                    float fPosition = snapPosition3.position(currentPage2, pagerState5.getPageCount());
                                    int i64 = i63 + i20;
                                    int iRoundToInt = MathKt.roundToInt(fPosition - (currentPageOffsetFraction * i64));
                                    Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                                    MutableIntList mutableIntListCalculateLazyLayoutPinnedIndices = LazyLayoutKt.calculateLazyLayoutPinnedIndices(pagerLazyLayoutItemProvider, pagerState5.pinnedPages, pagerState5.beyondBoundsInfo);
                                    MutableIntObjectMap mutableIntObjectMap = IntObjectMapKt.EmptyIntObjectMap;
                                    MutableIntObjectMap mutableIntObjectMap2 = new MutableIntObjectMap();
                                    int iIntValue = ((Number) function02.invoke()).intValue();
                                    MutableState mutableState2 = pagerState5.placementScopeInvalidator;
                                    if (iMo75roundToPx0680j_42 < 0) {
                                        InlineClassHelperKt.throwIllegalArgumentException("negative beforeContentPadding");
                                    }
                                    if (i60 < 0) {
                                        InlineClassHelperKt.throwIllegalArgumentException("negative afterContentPadding");
                                    }
                                    int i65 = i64 < 0 ? 0 : i64;
                                    int i66 = iRoundToInt;
                                    int i67 = i6;
                                    if (i67 > iIntValue) {
                                        i67 = iIntValue;
                                    }
                                    if (orientation5 == orientation6) {
                                        i21 = i67;
                                        iM784getMaxWidthimpl = Constraints.m784getMaxWidthimpl(jM793offsetNN6EwU);
                                    } else {
                                        i21 = i67;
                                        iM784getMaxWidthimpl = i63;
                                    }
                                    if (orientation5 != orientation6) {
                                        i22 = i64;
                                        iM783getMaxHeightimpl2 = Constraints.m783getMaxHeightimpl(jM793offsetNN6EwU);
                                    } else {
                                        i22 = i64;
                                        iM783getMaxHeightimpl2 = i63;
                                    }
                                    long jConstraints$default = ConstraintsKt.Constraints$default(0, iM784getMaxWidthimpl, 0, iM783getMaxHeightimpl2, 5);
                                    EmptyMap emptyMap = EmptyMap.INSTANCE;
                                    SnapPosition snapPosition4 = snapPosition;
                                    int i68 = i65;
                                    CoroutineScope coroutineScope3 = coroutineScope;
                                    if (iIntValue <= 0) {
                                        int i69 = i20;
                                        int i70 = i21;
                                        pagerMeasureResult = new PagerMeasureResult(i63, i69, i60, orientation5, -iMo75roundToPx0680j_42, i62 + i60, i70, snapPosition4, subcomposeMeasureScope.layout(ConstraintsKt.m792constrainWidthK40F9xA(Constraints.m786getMinWidthimpl(jM793offsetNN6EwU) + i58, j), ConstraintsKt.m791constrainHeightK40F9xA(Constraints.m785getMinHeightimpl(jM793offsetNN6EwU) + iMo75roundToPx0680j_44, j), emptyMap, new OffsetKt$$ExternalSyntheticLambda0((byte) 21)), coroutineScope3, lazyLayoutMeasureScopeImpl, jConstraints$default);
                                        lazyLayoutMeasureScopeImpl2 = lazyLayoutMeasureScopeImpl;
                                        pagerState4 = pagerState5;
                                    } else {
                                        int i71 = i20;
                                        long j8 = jM793offsetNN6EwU;
                                        while (iFindIndexByKey > 0 && i66 > 0) {
                                            iFindIndexByKey--;
                                            i66 -= i68;
                                        }
                                        int i72 = i66 * (-1);
                                        if (iFindIndexByKey >= iIntValue) {
                                            iFindIndexByKey = iIntValue - 1;
                                            i23 = 0;
                                        } else {
                                            i23 = i72;
                                        }
                                        ArrayDeque arrayDeque6 = new ArrayDeque();
                                        int i73 = -iMo75roundToPx0680j_42;
                                        int i74 = i73 + (i71 < 0 ? i71 : 0);
                                        int i75 = i23 + i74;
                                        int i76 = iFindIndexByKey;
                                        int iMax = 0;
                                        int i77 = iIntValue;
                                        long j9 = jConstraints$default;
                                        Orientation orientation7 = orientation5;
                                        while (true) {
                                            vertical2 = vertical;
                                            mutableState = mutableState2;
                                            horizontal2 = horizontal;
                                            if (i75 >= 0 || i76 <= 0) {
                                                break;
                                            }
                                            i76--;
                                            Orientation orientation8 = orientation6;
                                            int i78 = iMax;
                                            long j10 = j7;
                                            MutableIntObjectMap mutableIntObjectMap3 = mutableIntObjectMap2;
                                            int i79 = i63;
                                            MeasuredPage measuredPageM886getAndMeasureG5IdpRk = LifecyclesKt.m886getAndMeasureG5IdpRk(lazyLayoutMeasureScopeImpl, i76, j9, pagerLazyLayoutItemProvider, j10, orientation7, horizontal2, vertical2, subcomposeMeasureScope.getLayoutDirection(), i79, mutableIntObjectMap3);
                                            mutableIntObjectMap2 = mutableIntObjectMap3;
                                            arrayDeque6.add(0, measuredPageM886getAndMeasureG5IdpRk);
                                            iMax = Math.max(i78, measuredPageM886getAndMeasureG5IdpRk.crossAxisSize);
                                            pagerLazyLayoutItemProvider = pagerLazyLayoutItemProvider;
                                            j9 = j9;
                                            j7 = j10;
                                            orientation7 = orientation7;
                                            i63 = i79;
                                            iMo75roundToPx0680j_42 = iMo75roundToPx0680j_42;
                                            j8 = j8;
                                            i71 = i71;
                                            i77 = i77;
                                            mutableState2 = mutableState;
                                            emptyMap = emptyMap;
                                            orientation6 = orientation8;
                                            i75 += i68;
                                            pagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1 = this;
                                        }
                                        EmptyMap emptyMap2 = emptyMap;
                                        int i80 = i71;
                                        Orientation orientation9 = orientation6;
                                        int i81 = i77;
                                        Orientation orientation10 = orientation7;
                                        Alignment.Horizontal horizontal4 = horizontal2;
                                        Alignment.Vertical vertical4 = vertical2;
                                        int i82 = iMo75roundToPx0680j_42;
                                        int i83 = iMax;
                                        int i84 = i75;
                                        int i85 = 0;
                                        long j11 = j8;
                                        int i86 = i62;
                                        int i87 = i63;
                                        int i88 = i21;
                                        pagerState4 = pagerState5;
                                        PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider2 = pagerLazyLayoutItemProvider;
                                        long j12 = j7;
                                        long j13 = j9;
                                        int i89 = i84;
                                        if (i89 < i74) {
                                            i89 = i74;
                                        }
                                        int i90 = i89 - i74;
                                        int i91 = i86 + i60;
                                        int i92 = i91 < 0 ? 0 : i91;
                                        int i93 = -i90;
                                        int i94 = i83;
                                        boolean z8 = false;
                                        int i95 = i76;
                                        while (i85 < arrayDeque6.size) {
                                            if (i93 >= i92) {
                                                arrayDeque6.removeAt(i85);
                                                z8 = true;
                                            } else {
                                                i95++;
                                                i93 += i68;
                                                i85++;
                                            }
                                        }
                                        int i96 = i95;
                                        int i97 = i90;
                                        int i98 = i96;
                                        int i99 = i93;
                                        int i100 = i81;
                                        boolean z9 = z8;
                                        while (true) {
                                            if (i98 >= i100) {
                                                i24 = i99;
                                                arrayDeque = arrayDeque6;
                                                j2 = j13;
                                                i25 = i94;
                                                i26 = i100;
                                                i27 = i98;
                                                i28 = i86;
                                                break;
                                            }
                                            if (i99 >= i92 && i99 > 0 && !arrayDeque6.isEmpty()) {
                                                i24 = i99;
                                                arrayDeque = arrayDeque6;
                                                j2 = j13;
                                                i25 = i94;
                                                i28 = i86;
                                                i26 = i100;
                                                i27 = i98;
                                                break;
                                            }
                                            long j14 = j13;
                                            int i101 = i92;
                                            int i102 = i99;
                                            ArrayDeque arrayDeque7 = arrayDeque6;
                                            int i103 = i94;
                                            int i104 = i86;
                                            int i105 = i100;
                                            MeasuredPage measuredPageM886getAndMeasureG5IdpRk2 = LifecyclesKt.m886getAndMeasureG5IdpRk(lazyLayoutMeasureScopeImpl, i98, j14, pagerLazyLayoutItemProvider2, j12, orientation10, horizontal4, vertical4, subcomposeMeasureScope.getLayoutDirection(), i87, mutableIntObjectMap2);
                                            int i106 = i98;
                                            int i107 = i105 - 1;
                                            int i108 = i102 + (i106 == i107 ? i87 : i68);
                                            if (i108 > i74 || i106 == i107) {
                                                int iMax2 = Math.max(i103, measuredPageM886getAndMeasureG5IdpRk2.crossAxisSize);
                                                arrayDeque5 = arrayDeque7;
                                                arrayDeque5.addLast(measuredPageM886getAndMeasureG5IdpRk2);
                                                i94 = iMax2;
                                            } else {
                                                i97 -= i68;
                                                i76 = i106 + 1;
                                                i94 = i103;
                                                arrayDeque5 = arrayDeque7;
                                                z9 = true;
                                            }
                                            i98 = i106 + 1;
                                            i99 = i108;
                                            i100 = i105;
                                            i92 = i101;
                                            j13 = j14;
                                            i86 = i104;
                                            arrayDeque6 = arrayDeque5;
                                        }
                                        if (i24 < i28) {
                                            int i109 = i28 - i24;
                                            int i110 = i24 + i109;
                                            int iMax3 = i25;
                                            int i111 = i97 - i109;
                                            int i112 = i82;
                                            while (i111 < i112 && i76 > 0) {
                                                i76--;
                                                int i113 = i111;
                                                ArrayDeque arrayDeque8 = arrayDeque;
                                                MeasuredPage measuredPageM886getAndMeasureG5IdpRk3 = LifecyclesKt.m886getAndMeasureG5IdpRk(lazyLayoutMeasureScopeImpl, i76, j2, pagerLazyLayoutItemProvider2, j12, orientation10, horizontal4, vertical4, subcomposeMeasureScope.getLayoutDirection(), i87, mutableIntObjectMap2);
                                                arrayDeque8.add(0, measuredPageM886getAndMeasureG5IdpRk3);
                                                iMax3 = Math.max(iMax3, measuredPageM886getAndMeasureG5IdpRk3.crossAxisSize);
                                                arrayDeque = arrayDeque8;
                                                i28 = i28;
                                                i112 = i112;
                                                i111 = i113 + i68;
                                                i27 = i27;
                                            }
                                            i29 = i27;
                                            i32 = i112;
                                            i30 = i28;
                                            int i114 = i111;
                                            int i115 = iMax3;
                                            arrayDeque2 = arrayDeque;
                                            if (i114 < 0) {
                                                i31 = i115;
                                                i33 = i110 + i114;
                                                i34 = 0;
                                            } else {
                                                i31 = i115;
                                                i34 = i114;
                                                i33 = i110;
                                            }
                                        } else {
                                            i29 = i27;
                                            i30 = i28;
                                            i31 = i25;
                                            i32 = i82;
                                            arrayDeque2 = arrayDeque;
                                            i33 = i24;
                                            i34 = i97;
                                        }
                                        if (i34 < 0) {
                                            InlineClassHelperKt.throwIllegalArgumentException("invalid currentFirstPageScrollOffset");
                                        }
                                        int i116 = -i34;
                                        MeasuredPage measuredPage3 = (MeasuredPage) arrayDeque2.first();
                                        if (i32 > 0 || i80 < 0) {
                                            int size = arrayDeque2.getSize();
                                            int i117 = 0;
                                            while (i117 < size && i34 != 0) {
                                                i35 = i33;
                                                int i118 = i68;
                                                if (i118 > i34) {
                                                    i68 = i118;
                                                    break;
                                                }
                                                i68 = i118;
                                                i36 = 1;
                                                if (i117 == arrayDeque2.getSize() - 1) {
                                                    break;
                                                }
                                                i34 -= i68;
                                                i117++;
                                                measuredPage3 = (MeasuredPage) arrayDeque2.get(i117);
                                                i33 = i35;
                                            }
                                            i35 = i33;
                                            i36 = 1;
                                            i37 = i34;
                                            i38 = i88;
                                        } else {
                                            i35 = i33;
                                            i36 = 1;
                                            i38 = i88;
                                            i37 = i34;
                                        }
                                        int iMax4 = Math.max(0, i76 - i38);
                                        int i119 = i76 - 1;
                                        if (iMax4 <= i119) {
                                            ArrayList arrayList9 = null;
                                            while (true) {
                                                if (arrayList9 == null) {
                                                    arrayList9 = new ArrayList();
                                                }
                                                i39 = i116;
                                                measuredPage = measuredPage3;
                                                int i120 = i119;
                                                i40 = i37;
                                                i41 = i26;
                                                j3 = j2;
                                                i43 = iMax4;
                                                arrayList = arrayList9;
                                                arrayDeque3 = arrayDeque2;
                                                i42 = i38;
                                                arrayList.add(LifecyclesKt.m886getAndMeasureG5IdpRk(lazyLayoutMeasureScopeImpl, i120, j3, pagerLazyLayoutItemProvider2, j12, orientation10, horizontal4, vertical4, subcomposeMeasureScope.getLayoutDirection(), i87, mutableIntObjectMap2));
                                                if (i120 == i43) {
                                                    break;
                                                }
                                                int i121 = i120 - 1;
                                                j2 = j3;
                                                i38 = i42;
                                                arrayList9 = arrayList;
                                                arrayDeque2 = arrayDeque3;
                                                i116 = i39;
                                                measuredPage3 = measuredPage;
                                                i26 = i41;
                                                i119 = i121;
                                                iMax4 = i43;
                                                i37 = i40;
                                            }
                                        } else {
                                            i39 = i116;
                                            measuredPage = measuredPage3;
                                            i40 = i37;
                                            arrayDeque3 = arrayDeque2;
                                            i41 = i26;
                                            i42 = i38;
                                            j3 = j2;
                                            i43 = iMax4;
                                            arrayList = null;
                                        }
                                        MutableIntList mutableIntList2 = mutableIntListCalculateLazyLayoutPinnedIndices;
                                        int[] iArr = mutableIntList2.content;
                                        int i122 = mutableIntList2._size;
                                        ArrayList arrayList10 = arrayList;
                                        int i123 = 0;
                                        while (i123 < i122) {
                                            int[] iArr2 = iArr;
                                            int i124 = iArr2[i123];
                                            if (i124 < i43) {
                                                if (arrayList10 == null) {
                                                    arrayList10 = new ArrayList();
                                                }
                                                i56 = i43;
                                                ArrayList arrayList11 = arrayList10;
                                                i57 = i123;
                                                i55 = i122;
                                                mutableIntList = mutableIntList2;
                                                arrayList11.add(LifecyclesKt.m886getAndMeasureG5IdpRk(lazyLayoutMeasureScopeImpl, i124, j3, pagerLazyLayoutItemProvider2, j12, orientation10, horizontal4, vertical4, subcomposeMeasureScope.getLayoutDirection(), i87, mutableIntObjectMap2));
                                                arrayList10 = arrayList11;
                                            } else {
                                                i55 = i122;
                                                i56 = i43;
                                                i57 = i123;
                                                mutableIntList = mutableIntList2;
                                            }
                                            MutableIntList mutableIntList3 = mutableIntList;
                                            i123 = i57 + 1;
                                            mutableIntList2 = mutableIntList3;
                                            iArr = iArr2;
                                            i43 = i56;
                                            i122 = i55;
                                        }
                                        MutableIntList mutableIntList4 = mutableIntList2;
                                        ?? r13 = EmptyList.INSTANCE;
                                        ArrayList arrayList12 = arrayList10 == null ? r13 : arrayList10;
                                        int size2 = arrayList12.size();
                                        int iMax5 = i31;
                                        int i125 = 0;
                                        while (i125 < size2) {
                                            iMax5 = Math.max(iMax5, ((MeasuredPage) arrayList12.get(i125)).crossAxisSize);
                                            i125++;
                                            arrayList12 = arrayList12;
                                        }
                                        ArrayList arrayList13 = arrayList12;
                                        int i126 = ((MeasuredPage) arrayDeque3.last()).index;
                                        int iMin = Math.min(i42, (i41 - i126) - 1) + i126;
                                        int i127 = i126 + 1;
                                        if (i127 <= iMin) {
                                            ArrayList arrayList14 = null;
                                            while (true) {
                                                if (arrayList14 == null) {
                                                    arrayList14 = new ArrayList();
                                                }
                                                i45 = i42;
                                                arrayList2 = arrayList13;
                                                arrayList3 = arrayList14;
                                                i44 = iMax5;
                                                i46 = iMin;
                                                int i128 = i127;
                                                arrayList3.add(LifecyclesKt.m886getAndMeasureG5IdpRk(lazyLayoutMeasureScopeImpl, i128, j3, pagerLazyLayoutItemProvider2, j12, orientation10, horizontal4, vertical4, subcomposeMeasureScope.getLayoutDirection(), i87, mutableIntObjectMap2));
                                                if (i128 == i46) {
                                                    break;
                                                }
                                                i127 = i128 + 1;
                                                iMin = i46;
                                                arrayList14 = arrayList3;
                                                iMax5 = i44;
                                                arrayList13 = arrayList2;
                                                i42 = i45;
                                            }
                                        } else {
                                            i44 = iMax5;
                                            i45 = i42;
                                            arrayList2 = arrayList13;
                                            i46 = iMin;
                                            arrayList3 = null;
                                        }
                                        int[] iArr3 = mutableIntList4.content;
                                        int i129 = mutableIntList4._size;
                                        ArrayList arrayList15 = arrayList3;
                                        int i130 = 0;
                                        while (i130 < i129) {
                                            ArrayList arrayList16 = arrayList15;
                                            int i131 = iArr3[i130];
                                            int[] iArr4 = iArr3;
                                            if (i46 + 1 <= i131) {
                                                int i132 = i41;
                                                if (i131 < i132) {
                                                    if (arrayList16 == null) {
                                                        arrayList16 = new ArrayList();
                                                    }
                                                    int i133 = i130;
                                                    ArrayList arrayList17 = arrayList16;
                                                    i54 = i133;
                                                    i52 = i46;
                                                    i53 = i132;
                                                    MeasuredPage measuredPageM886getAndMeasureG5IdpRk4 = LifecyclesKt.m886getAndMeasureG5IdpRk(lazyLayoutMeasureScopeImpl, i131, j3, pagerLazyLayoutItemProvider2, j12, orientation10, horizontal4, vertical4, subcomposeMeasureScope.getLayoutDirection(), i87, mutableIntObjectMap2);
                                                    Alignment.Vertical vertical5 = vertical4;
                                                    orientation4 = orientation10;
                                                    horizontal3 = horizontal4;
                                                    j5 = j3;
                                                    vertical3 = vertical5;
                                                    arrayList17.add(measuredPageM886getAndMeasureG5IdpRk4);
                                                    arrayList15 = arrayList17;
                                                    i130 = i54 + 1;
                                                    i41 = i53;
                                                    iArr3 = iArr4;
                                                    i46 = i52;
                                                    Orientation orientation11 = orientation4;
                                                    vertical4 = vertical3;
                                                    horizontal4 = horizontal3;
                                                    j3 = j5;
                                                    orientation10 = orientation11;
                                                } else {
                                                    i52 = i46;
                                                    i53 = i132;
                                                    i54 = i130;
                                                }
                                            } else {
                                                i52 = i46;
                                                i53 = i41;
                                                i54 = i130;
                                            }
                                            Alignment.Vertical vertical6 = vertical4;
                                            orientation4 = orientation10;
                                            horizontal3 = horizontal4;
                                            j5 = j3;
                                            vertical3 = vertical6;
                                            arrayList15 = arrayList16;
                                            i130 = i54 + 1;
                                            i41 = i53;
                                            iArr3 = iArr4;
                                            i46 = i52;
                                            Orientation orientation112 = orientation4;
                                            vertical4 = vertical3;
                                            horizontal4 = horizontal3;
                                            j3 = j5;
                                            orientation10 = orientation112;
                                        }
                                        ArrayList arrayList18 = arrayList15;
                                        Orientation orientation12 = orientation10;
                                        int i134 = i41;
                                        long j15 = j3;
                                        if (arrayList18 == null) {
                                            arrayList18 = r13;
                                        }
                                        int size3 = arrayList18.size();
                                        int iMax6 = i44;
                                        for (int i135 = 0; i135 < size3; i135++) {
                                            iMax6 = Math.max(iMax6, ((MeasuredPage) arrayList18.get(i135)).crossAxisSize);
                                        }
                                        MeasuredPage measuredPage4 = measuredPage;
                                        int i136 = (Intrinsics.areEqual(measuredPage4, arrayDeque3.first()) && arrayList2.isEmpty() && arrayList18.isEmpty()) ? i36 : 0;
                                        int iM792constrainWidthK40F9xA = ConstraintsKt.m792constrainWidthK40F9xA(orientation12 == orientation9 ? iMax6 : i35, j11);
                                        if (orientation12 == orientation9) {
                                            iMax6 = i35;
                                        }
                                        int iM791constrainHeightK40F9xA = ConstraintsKt.m791constrainHeightK40F9xA(iMax6, j11);
                                        int i137 = orientation12 == orientation9 ? iM791constrainHeightK40F9xA : iM792constrainWidthK40F9xA;
                                        int i138 = i30;
                                        int i139 = i35;
                                        int i140 = i139 < Math.min(i137, i138) ? i36 : 0;
                                        if (i140 == 0 || i39 == 0) {
                                            i47 = i138;
                                            i48 = i140;
                                            i49 = i39;
                                        } else {
                                            i47 = i138;
                                            i48 = i140;
                                            StringBuilder sb = new StringBuilder("non-zero pagesScrollOffset=");
                                            i49 = i39;
                                            sb.append(i49);
                                            InlineClassHelperKt.throwIllegalStateException(sb.toString());
                                        }
                                        int i141 = i49;
                                        ArrayList arrayList19 = new ArrayList(arrayList18.size() + arrayList2.size() + arrayDeque3.getSize());
                                        if (i48 != 0) {
                                            if (!arrayList2.isEmpty() || !arrayList18.isEmpty()) {
                                                InlineClassHelperKt.throwIllegalArgumentException("No extra pages");
                                            }
                                            int size4 = arrayDeque3.getSize();
                                            int[] iArr5 = new int[size4];
                                            for (int i142 = 0; i142 < size4; i142++) {
                                                iArr5[i142] = i87;
                                            }
                                            int[] iArr6 = new int[size4];
                                            measuredPage2 = measuredPage4;
                                            j4 = j15;
                                            Arrangement$SpacedAligned arrangement$SpacedAligned = new Arrangement$SpacedAligned(subcomposeMeasureScope.mo78toDpu2uoSUM(i80), false, null);
                                            if (orientation12 == orientation9) {
                                                arrangement$SpacedAligned.arrange(lazyLayoutMeasureScopeImpl, i137, iArr5, iArr6);
                                                arrayList4 = arrayList19;
                                                i50 = i47;
                                                subcomposeMeasureScope2 = subcomposeMeasureScope;
                                                orientation3 = orientation12;
                                                i51 = i139;
                                            } else {
                                                arrayList4 = arrayList19;
                                                i50 = i47;
                                                subcomposeMeasureScope2 = subcomposeMeasureScope;
                                                orientation3 = orientation12;
                                                i51 = i139;
                                                arrangement$SpacedAligned.arrange(lazyLayoutMeasureScopeImpl, i137, iArr5, LayoutDirection.Ltr, iArr6);
                                            }
                                            IntRange indices = ArraysKt.getIndices(iArr6);
                                            int i143 = indices.last;
                                            int i144 = indices.step;
                                            if ((i144 > 0 && i143 >= 0) || (i144 < 0 && i143 <= 0)) {
                                                int i145 = 0;
                                                while (true) {
                                                    int i146 = iArr6[i145];
                                                    arrayDeque4 = arrayDeque3;
                                                    int i147 = i144;
                                                    MeasuredPage measuredPage5 = (MeasuredPage) arrayDeque4.get(i145);
                                                    measuredPage5.position(i146, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA);
                                                    arrayList4.add(measuredPage5);
                                                    if (i145 == i143) {
                                                        break;
                                                    }
                                                    i145 += i147;
                                                    arrayDeque3 = arrayDeque4;
                                                    i144 = i147;
                                                }
                                            } else {
                                                arrayDeque4 = arrayDeque3;
                                            }
                                            arrayList5 = arrayList2;
                                        } else {
                                            measuredPage2 = measuredPage4;
                                            j4 = j15;
                                            orientation3 = orientation12;
                                            arrayDeque4 = arrayDeque3;
                                            i50 = i47;
                                            subcomposeMeasureScope2 = subcomposeMeasureScope;
                                            arrayList4 = arrayList19;
                                            i51 = i139;
                                            int size5 = arrayList2.size();
                                            int i148 = i141;
                                            for (int i149 = 0; i149 < size5; i149++) {
                                                MeasuredPage measuredPage6 = (MeasuredPage) arrayList2.get(i149);
                                                i148 -= i22;
                                                measuredPage6.position(i148, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA);
                                                arrayList4.add(measuredPage6);
                                            }
                                            arrayList5 = arrayList2;
                                            int size6 = arrayDeque4.getSize();
                                            int i150 = i141;
                                            for (int i151 = 0; i151 < size6; i151++) {
                                                MeasuredPage measuredPage7 = (MeasuredPage) arrayDeque4.get(i151);
                                                measuredPage7.position(i150, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA);
                                                arrayList4.add(measuredPage7);
                                                i150 += i22;
                                            }
                                            int size7 = arrayList18.size();
                                            for (int i152 = 0; i152 < size7; i152++) {
                                                MeasuredPage measuredPage8 = (MeasuredPage) arrayList18.get(i152);
                                                measuredPage8.position(i150, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA);
                                                arrayList4.add(measuredPage8);
                                                i150 += i22;
                                            }
                                        }
                                        if (i136 != 0) {
                                            arrayList6 = arrayList4;
                                        } else {
                                            ArrayList arrayList20 = new ArrayList(arrayList4.size());
                                            int size8 = arrayList4.size();
                                            int i153 = 0;
                                            while (i153 < size8) {
                                                Object obj3 = arrayList4.get(i153);
                                                MeasuredPage measuredPage9 = (MeasuredPage) obj3;
                                                int i154 = size8;
                                                ArrayList arrayList21 = arrayList5;
                                                if (measuredPage9.index >= ((MeasuredPage) arrayDeque4.first()).index && measuredPage9.index <= ((MeasuredPage) arrayDeque4.last()).index) {
                                                    arrayList20.add(obj3);
                                                }
                                                i153++;
                                                size8 = i154;
                                                arrayList5 = arrayList21;
                                            }
                                            arrayList6 = arrayList20;
                                        }
                                        if (arrayList5.isEmpty()) {
                                            arrayList7 = r13;
                                        } else {
                                            arrayList7 = new ArrayList(arrayList4.size());
                                            int size9 = arrayList4.size();
                                            int i155 = 0;
                                            while (i155 < size9) {
                                                Object obj4 = arrayList4.get(i155);
                                                int i156 = size9;
                                                if (((MeasuredPage) obj4).index < ((MeasuredPage) arrayDeque4.first()).index) {
                                                    arrayList7.add(obj4);
                                                }
                                                i155++;
                                                size9 = i156;
                                            }
                                        }
                                        if (arrayList18.isEmpty()) {
                                            arrayList8 = r13;
                                        } else {
                                            arrayList8 = new ArrayList(arrayList4.size());
                                            int size10 = arrayList4.size();
                                            int i157 = 0;
                                            arrayList7 = arrayList7;
                                            while (i157 < size10) {
                                                Object obj5 = arrayList4.get(i157);
                                                ArrayList arrayList22 = arrayList7;
                                                if (((MeasuredPage) obj5).index > ((MeasuredPage) arrayDeque4.last()).index) {
                                                    arrayList8.add(obj5);
                                                }
                                                i157++;
                                                arrayList7 = arrayList22;
                                            }
                                        }
                                        ArrayList arrayList23 = arrayList7;
                                        if (arrayList6.isEmpty()) {
                                            snapPosition2 = snapPosition4;
                                            obj2 = null;
                                        } else {
                                            Object obj6 = arrayList6.get(0);
                                            MeasuredPage measuredPage10 = (MeasuredPage) obj6;
                                            snapPosition2 = snapPosition4;
                                            float f2 = -Math.abs(measuredPage10.offset - snapPosition2.position(measuredPage10.index, i134));
                                            int size11 = arrayList6.size() - 1;
                                            int i158 = i36;
                                            if (i158 <= size11) {
                                                int i159 = i158;
                                                while (true) {
                                                    Object obj7 = arrayList6.get(i159);
                                                    MeasuredPage measuredPage11 = (MeasuredPage) obj7;
                                                    Object obj8 = obj6;
                                                    float f3 = -Math.abs(measuredPage11.offset - snapPosition2.position(measuredPage11.index, i134));
                                                    if (Float.compare(f2, f3) < 0) {
                                                        f2 = f3;
                                                        obj6 = obj7;
                                                    } else {
                                                        obj6 = obj8;
                                                    }
                                                    if (i159 == size11) {
                                                        break;
                                                    }
                                                    i159++;
                                                }
                                            }
                                            obj2 = obj6;
                                        }
                                        MeasuredPage measuredPage12 = (MeasuredPage) obj2;
                                        float fCoerceIn = i68 == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : UuidKt.coerceIn((snapPosition2.position(measuredPage12 != null ? measuredPage12.index : 0, i134) - (measuredPage12 != null ? measuredPage12.offset : 0)) / i68, -0.5f, 0.5f);
                                        BackHandlerKt$$ExternalSyntheticLambda2 backHandlerKt$$ExternalSyntheticLambda2 = new BackHandlerKt$$ExternalSyntheticLambda2(mutableState, arrayList4, (byte) 29);
                                        float f4 = fCoerceIn;
                                        ArrayList arrayList24 = arrayList6;
                                        MeasureResult measureResultLayout = subcomposeMeasureScope2.layout(ConstraintsKt.m792constrainWidthK40F9xA(iM792constrainWidthK40F9xA + i58, j), ConstraintsKt.m791constrainHeightK40F9xA(iM791constrainHeightK40F9xA + iMo75roundToPx0680j_44, j), emptyMap2, backHandlerKt$$ExternalSyntheticLambda2);
                                        subcomposeMeasureScope = subcomposeMeasureScope2;
                                        pagerMeasureResult = new PagerMeasureResult(arrayList24, i87, i80, i60, orientation3, i73, i91, i45, measuredPage2, measuredPage12, f4, i40, i29 < i134 || i51 > i50, snapPosition2, measureResultLayout, z9, arrayList23, arrayList8, coroutineScope3, lazyLayoutMeasureScopeImpl, j4);
                                        lazyLayoutMeasureScopeImpl2 = lazyLayoutMeasureScopeImpl;
                                    }
                                    PagerState pagerState6 = pagerState4;
                                    pagerState6.applyMeasureResult$foundation(pagerMeasureResult, subcomposeMeasureScope.isLookingAhead(), false);
                                    PagerCacheWindowLogic pagerCacheWindowLogic = pagerState6.cacheWindowLogic;
                                    List list = pagerMeasureResult.visiblePagesInfo;
                                    Trace.beginSection("compose:pager:cache_window:keepAroundItems");
                                    try {
                                        MultiLaneCacheWindow multiLaneCacheWindow = pagerCacheWindowLogic.$$delegate_0;
                                        MultiLaneCacheWindow multiLaneCacheWindow2 = pagerCacheWindowLogic.$$delegate_0;
                                        if (multiLaneCacheWindow.hasValidBounds() && !list.isEmpty()) {
                                            int i160 = ((MeasuredPage) CollectionsKt.first(list)).index;
                                            int i161 = ((MeasuredPage) CollectionsKt.last(list)).index;
                                            for (int i162 = multiLaneCacheWindow2.perLaneCacheWindowStartIndex[0]; i162 < i160; i162++) {
                                                lazyLayoutMeasureScopeImpl2.compose(i162);
                                            }
                                            int i163 = i161 + 1;
                                            int i164 = multiLaneCacheWindow2.perLaneCacheWindowEndItemIndex[0];
                                            if (i163 <= i164) {
                                                while (true) {
                                                    lazyLayoutMeasureScopeImpl2.compose(i163);
                                                    if (i163 == i164) {
                                                        break;
                                                    }
                                                    i163++;
                                                }
                                            }
                                        }
                                        return pagerMeasureResult;
                                    } finally {
                                        Trace.endSection();
                                    }
                                } catch (Throwable th) {
                                    Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                                    throw th;
                                }
                            }
                        };
                        kProperty0 = kProperty02;
                        gapComposer.updateRememberedValue(obj);
                    } else {
                        coroutineScope = coroutineScope2;
                        i8 = i11;
                        i9 = 4;
                        obj = objRememberedValue7;
                        gapComposer = gapComposer2;
                        kProperty0 = kProperty02;
                        orientation2 = orientation;
                        i6 = i7;
                        pagerState3 = pagerState;
                    }
                    LazyLayoutMeasurePolicy lazyLayoutMeasurePolicy = (LazyLayoutMeasurePolicy) obj;
                    Orientation orientation3 = Orientation.Vertical;
                    z3 = orientation2 != orientation3;
                    zChanged2 = (((i13 ^ 6) <= i9 && gapComposer.changed(pagerState3)) || (i12 & 6) == i9) | gapComposer.changed(z3);
                    objRememberedValue = gapComposer.rememberedValue();
                    if (zChanged2 || objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.pager.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final CollectionInfo collectionInfo() {
                                boolean z7 = z3;
                                PagerState pagerState4 = pagerState3;
                                return z7 ? new CollectionInfo(pagerState4.getPageCount(), 1) : new CollectionInfo(1, pagerState4.getPageCount());
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final int getContentPadding() {
                                PagerState pagerState4 = pagerState3;
                                return (-pagerState4.getLayoutInfo().viewportStartOffset) + pagerState4.getLayoutInfo().afterContentPadding;
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final float getMaxScrollOffset() {
                                PagerState pagerState4 = pagerState3;
                                return PagerStateKt.calculateNewMaxScrollOffset(pagerState4.getLayoutInfo(), pagerState4.getPageCount());
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final float getScrollOffset() {
                                return UtilsKt.currentAbsoluteScrollOffset(pagerState3);
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final int getViewport() {
                                PagerState pagerState4 = pagerState3;
                                return (int) (pagerState4.getLayoutInfo().orientation == Orientation.Vertical ? pagerState4.getLayoutInfo().m179getViewportSizeYbymL2g() & 4294967295L : pagerState4.getLayoutInfo().m179getViewportSizeYbymL2g() >> 32);
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final Object scrollToItem(int i20, PagerState$scrollToPage$2 pagerState$scrollToPage$2) {
                                PagerState pagerState4 = pagerState3;
                                Object objScroll = pagerState4.scroll(MutatePriority.Default, new PagerState$scrollToPage$2(pagerState4, i20, null, (byte) 0), pagerState$scrollToPage$2);
                                Unit unit = Unit.INSTANCE;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (objScroll != coroutineSingletons) {
                                    objScroll = unit;
                                }
                                return objScroll == coroutineSingletons ? objScroll : unit;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue);
                    }
                    LazyLayoutSemanticState lazyLayoutSemanticState = (LazyLayoutSemanticState) objRememberedValue;
                    z4 = (i8 != 32) | ((i4 & 458752) != 131072);
                    objRememberedValue2 = gapComposer.rememberedValue();
                    if (!z4 || objRememberedValue2 == neverEqualPolicy) {
                        snapFlingBehavior2 = snapFlingBehavior;
                        objRememberedValue2 = new PagerWrapperFlingBehavior(snapFlingBehavior2, pagerState3);
                        gapComposer.updateRememberedValue(objRememberedValue2);
                    } else {
                        snapFlingBehavior2 = snapFlingBehavior;
                    }
                    PagerWrapperFlingBehavior pagerWrapperFlingBehavior = (PagerWrapperFlingBehavior) objRememberedValue2;
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    if (z) {
                        gapComposer.startReplaceGroup(-1954533023);
                        gapComposer.end(false);
                        modifierLazyLayoutBeyondBoundsModifier = companion;
                    } else {
                        gapComposer.startReplaceGroup(-1954962807);
                        int i20 = i13 | ((i4 >> 21) & 112);
                        boolean z7 = ((((i20 & 14) ^ 6) > i9 && gapComposer.changed(pagerState3)) || (i20 & 6) == i9) | ((((i20 & 112) ^ 48) > 32 && gapComposer.changed(i6)) || (i20 & 48) == 32);
                        Object objRememberedValue8 = gapComposer.rememberedValue();
                        if (z7 || objRememberedValue8 == neverEqualPolicy) {
                            objRememberedValue8 = new PagerBeyondBoundsState(pagerState3, i6);
                            gapComposer.updateRememberedValue(objRememberedValue8);
                        }
                        modifierLazyLayoutBeyondBoundsModifier = LazyLayoutKt.lazyLayoutBeyondBoundsModifier((PagerBeyondBoundsState) objRememberedValue8, pagerState3.beyondBoundsInfo, orientation2);
                        gapComposer.end(false);
                    }
                    Modifier modifierLazyLayoutSemantics = LazyLayoutKt.lazyLayoutSemantics(modifier.then(pagerState3.remeasurementModifier).then(pagerState3.awaitLayoutModifier), kProperty0, lazyLayoutSemanticState, orientation2, z);
                    pagerState2 = pagerState3;
                    Modifier modifierThen = ImageKt.scrollableArea((!z ? modifierLazyLayoutSemantics.then(SemanticsModifierKt.semantics(companion, false, new LyricsUtils$$ExternalSyntheticLambda0(orientation2 != orientation3, (Object) pagerState3, (Object) coroutineScope, (byte) 1))) : modifierLazyLayoutSemantics.then(companion)).then(modifierLazyLayoutBeyondBoundsModifier), pagerState3, orientation, androidEdgeEffectOverscrollEffect, z, pagerWrapperFlingBehavior, pagerState3.internalInteractionSource, bringIntoViewSpec).then(SuspendingPointerInputFilterKt.pointerInput(companion, pagerState2, new ScrimKt$Scrim$dismissModifier$1$1((byte) 2, pagerState2)));
                    nestedScrollConnection2 = nestedScrollConnection;
                    LazyLayoutKt.LazyLayout(kProperty0, NestedScrollModifierKt.nestedScroll(modifierThen, nestedScrollConnection2, null), pagerState2.prefetchState, lazyLayoutMeasurePolicy, gapComposer, 0);
                }
            } else {
                i7 = i;
            }
            if ((i18 & 196608) != 131072) {
                z2 = false;
            }
            zChanged = zChanged4 | z2 | gapComposer2.changed(coroutineScope2);
            Object objRememberedValue72 = gapComposer2.rememberedValue();
            if (zChanged) {
                i8 = i11;
                gapComposer = gapComposer2;
                orientation2 = orientation;
                coroutineScope = coroutineScope2;
                i6 = i7;
                i9 = 4;
                pagerState3 = pagerState;
                obj = new LazyLayoutMeasurePolicy() { // from class: androidx.compose.foundation.pager.PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r13v21, types: [kotlin.collections.EmptyList] */
                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy
                    /* renamed from: measure-0kLqBqw */
                    public final MeasureResult mo159measure0kLqBqw(LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl, long j) {
                        int i202;
                        int iM783getMaxHeightimpl;
                        SubcomposeMeasureScope subcomposeMeasureScope;
                        int i21;
                        int iM784getMaxWidthimpl;
                        int i22;
                        int iM783getMaxHeightimpl2;
                        int i23;
                        Alignment.Vertical vertical2;
                        MutableState mutableState;
                        Alignment.Horizontal horizontal2;
                        PagerState pagerState4;
                        int i24;
                        ArrayDeque arrayDeque;
                        long j2;
                        int i25;
                        int i26;
                        int i27;
                        int i28;
                        int i29;
                        int i30;
                        int i31;
                        int i32;
                        ArrayDeque arrayDeque2;
                        int i33;
                        int i34;
                        int i35;
                        int i36;
                        int i37;
                        int i38;
                        int i39;
                        MeasuredPage measuredPage;
                        int i40;
                        ArrayDeque arrayDeque3;
                        int i41;
                        int i42;
                        long j3;
                        int i43;
                        ArrayList arrayList;
                        int i44;
                        int i45;
                        ArrayList arrayList2;
                        int i46;
                        ArrayList arrayList3;
                        int i47;
                        int i48;
                        int i49;
                        MeasuredPage measuredPage2;
                        long j4;
                        Orientation orientation32;
                        ArrayDeque arrayDeque4;
                        int i50;
                        SubcomposeMeasureScope subcomposeMeasureScope2;
                        ArrayList arrayList4;
                        int i51;
                        ArrayList arrayList5;
                        ArrayList arrayList6;
                        ArrayList arrayList7;
                        ArrayList arrayList8;
                        SnapPosition snapPosition2;
                        Object obj2;
                        PagerMeasureResult pagerMeasureResult;
                        LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl2;
                        int i52;
                        int i53;
                        int i54;
                        Orientation orientation4;
                        Alignment.Horizontal horizontal3;
                        long j5;
                        Alignment.Vertical vertical3;
                        int i55;
                        int i56;
                        int i57;
                        MutableIntList mutableIntList;
                        ArrayDeque arrayDeque5;
                        PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1 pagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1 = this;
                        SubcomposeMeasureScope subcomposeMeasureScope3 = lazyLayoutMeasureScopeImpl.subcomposeMeasureScope;
                        PagerState pagerState5 = pagerState3;
                        pagerState5.measurementScopeInvalidator.getValue();
                        Orientation orientation5 = orientation2;
                        Orientation orientation6 = Orientation.Vertical;
                        boolean z72 = orientation5 == orientation6;
                        ImageKt.m44checkScrollableContainerConstraintsK40F9xA(j, z72 ? orientation6 : Orientation.Horizontal);
                        PaddingValuesImpl paddingValuesImpl2 = paddingValuesImpl;
                        int iMo75roundToPx0680j_4 = z72 ? subcomposeMeasureScope3.mo75roundToPx0680j_4(paddingValuesImpl2.mo123calculateLeftPaddingu2uoSUM(subcomposeMeasureScope3.getLayoutDirection())) : subcomposeMeasureScope3.mo75roundToPx0680j_4(OffsetKt.calculateStartPadding(paddingValuesImpl2, subcomposeMeasureScope3.getLayoutDirection()));
                        int iMo75roundToPx0680j_42 = z72 ? subcomposeMeasureScope3.mo75roundToPx0680j_4(paddingValuesImpl2.mo124calculateRightPaddingu2uoSUM(subcomposeMeasureScope3.getLayoutDirection())) : subcomposeMeasureScope3.mo75roundToPx0680j_4(OffsetKt.calculateEndPadding(paddingValuesImpl2, subcomposeMeasureScope3.getLayoutDirection()));
                        int iMo75roundToPx0680j_43 = subcomposeMeasureScope3.mo75roundToPx0680j_4(paddingValuesImpl2.top);
                        int iMo75roundToPx0680j_44 = subcomposeMeasureScope3.mo75roundToPx0680j_4(paddingValuesImpl2.bottom) + iMo75roundToPx0680j_43;
                        int i58 = iMo75roundToPx0680j_4 + iMo75roundToPx0680j_42;
                        int i59 = z72 ? iMo75roundToPx0680j_44 : i58;
                        if (z72) {
                            iMo75roundToPx0680j_42 = iMo75roundToPx0680j_43;
                        } else if (!z72) {
                            iMo75roundToPx0680j_42 = iMo75roundToPx0680j_4;
                        }
                        int i60 = i59 - iMo75roundToPx0680j_42;
                        long jM793offsetNN6EwU = ConstraintsKt.m793offsetNN6EwU(-i58, -iMo75roundToPx0680j_44, j);
                        pagerState5.density = lazyLayoutMeasureScopeImpl;
                        int iMo75roundToPx0680j_45 = subcomposeMeasureScope3.mo75roundToPx0680j_4(f);
                        int iM783getMaxHeightimpl3 = z72 ? Constraints.m783getMaxHeightimpl(j) - iMo75roundToPx0680j_44 : Constraints.m784getMaxWidthimpl(j) - i58;
                        long j6 = (iMo75roundToPx0680j_4 << 32) | (iMo75roundToPx0680j_43 & 4294967295L);
                        int iCalculateMainAxisPageSize = pageSize.calculateMainAxisPageSize(iM783getMaxHeightimpl3, iMo75roundToPx0680j_45);
                        int i61 = iCalculateMainAxisPageSize < 0 ? 0 : iCalculateMainAxisPageSize;
                        int iM784getMaxWidthimpl2 = orientation5 == orientation6 ? Constraints.m784getMaxWidthimpl(jM793offsetNN6EwU) : i61;
                        if (orientation5 != orientation6) {
                            i202 = iMo75roundToPx0680j_45;
                            iM783getMaxHeightimpl = Constraints.m783getMaxHeightimpl(jM793offsetNN6EwU);
                        } else {
                            i202 = iMo75roundToPx0680j_45;
                            iM783getMaxHeightimpl = i61;
                        }
                        long j7 = j6;
                        ConstraintsKt.Constraints$default(0, iM784getMaxWidthimpl2, 0, iM783getMaxHeightimpl, 5);
                        PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider = (PagerLazyLayoutItemProvider) kProperty02.invoke();
                        SnapPosition snapPosition3 = snapPosition;
                        Snapshot currentThreadSnapshot = Lock.getCurrentThreadSnapshot();
                        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                        int i62 = iM783getMaxHeightimpl3;
                        Snapshot snapshotMakeCurrentNonObservable = Lock.makeCurrentNonObservable(currentThreadSnapshot);
                        try {
                            int currentPage = pagerState5.getCurrentPage();
                            int i63 = i61;
                            PagerScrollPosition pagerScrollPosition = pagerState5.scrollPosition;
                            int iFindIndexByKey = LazyLayoutKt.findIndexByKey(currentPage, pagerLazyLayoutItemProvider, pagerScrollPosition.lastKnownCurrentPageKey);
                            if (currentPage != iFindIndexByKey) {
                                subcomposeMeasureScope = subcomposeMeasureScope3;
                                pagerScrollPosition.currentPage$delegate.setIntValue(iFindIndexByKey);
                                pagerScrollPosition.nearestRangeState.update(currentPage);
                            } else {
                                subcomposeMeasureScope = subcomposeMeasureScope3;
                            }
                            int currentPage2 = pagerState5.getCurrentPage();
                            float currentPageOffsetFraction = pagerState5.getCurrentPageOffsetFraction();
                            float fPosition = snapPosition3.position(currentPage2, pagerState5.getPageCount());
                            int i64 = i63 + i202;
                            int iRoundToInt = MathKt.roundToInt(fPosition - (currentPageOffsetFraction * i64));
                            Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                            MutableIntList mutableIntListCalculateLazyLayoutPinnedIndices = LazyLayoutKt.calculateLazyLayoutPinnedIndices(pagerLazyLayoutItemProvider, pagerState5.pinnedPages, pagerState5.beyondBoundsInfo);
                            MutableIntObjectMap mutableIntObjectMap = IntObjectMapKt.EmptyIntObjectMap;
                            MutableIntObjectMap mutableIntObjectMap2 = new MutableIntObjectMap();
                            int iIntValue = ((Number) function02.invoke()).intValue();
                            MutableState mutableState2 = pagerState5.placementScopeInvalidator;
                            if (iMo75roundToPx0680j_42 < 0) {
                                InlineClassHelperKt.throwIllegalArgumentException("negative beforeContentPadding");
                            }
                            if (i60 < 0) {
                                InlineClassHelperKt.throwIllegalArgumentException("negative afterContentPadding");
                            }
                            int i65 = i64 < 0 ? 0 : i64;
                            int i66 = iRoundToInt;
                            int i67 = i6;
                            if (i67 > iIntValue) {
                                i67 = iIntValue;
                            }
                            if (orientation5 == orientation6) {
                                i21 = i67;
                                iM784getMaxWidthimpl = Constraints.m784getMaxWidthimpl(jM793offsetNN6EwU);
                            } else {
                                i21 = i67;
                                iM784getMaxWidthimpl = i63;
                            }
                            if (orientation5 != orientation6) {
                                i22 = i64;
                                iM783getMaxHeightimpl2 = Constraints.m783getMaxHeightimpl(jM793offsetNN6EwU);
                            } else {
                                i22 = i64;
                                iM783getMaxHeightimpl2 = i63;
                            }
                            long jConstraints$default = ConstraintsKt.Constraints$default(0, iM784getMaxWidthimpl, 0, iM783getMaxHeightimpl2, 5);
                            EmptyMap emptyMap = EmptyMap.INSTANCE;
                            SnapPosition snapPosition4 = snapPosition;
                            int i68 = i65;
                            CoroutineScope coroutineScope3 = coroutineScope;
                            if (iIntValue <= 0) {
                                int i69 = i202;
                                int i70 = i21;
                                pagerMeasureResult = new PagerMeasureResult(i63, i69, i60, orientation5, -iMo75roundToPx0680j_42, i62 + i60, i70, snapPosition4, subcomposeMeasureScope.layout(ConstraintsKt.m792constrainWidthK40F9xA(Constraints.m786getMinWidthimpl(jM793offsetNN6EwU) + i58, j), ConstraintsKt.m791constrainHeightK40F9xA(Constraints.m785getMinHeightimpl(jM793offsetNN6EwU) + iMo75roundToPx0680j_44, j), emptyMap, new OffsetKt$$ExternalSyntheticLambda0((byte) 21)), coroutineScope3, lazyLayoutMeasureScopeImpl, jConstraints$default);
                                lazyLayoutMeasureScopeImpl2 = lazyLayoutMeasureScopeImpl;
                                pagerState4 = pagerState5;
                            } else {
                                int i71 = i202;
                                long j8 = jM793offsetNN6EwU;
                                while (iFindIndexByKey > 0 && i66 > 0) {
                                    iFindIndexByKey--;
                                    i66 -= i68;
                                }
                                int i72 = i66 * (-1);
                                if (iFindIndexByKey >= iIntValue) {
                                    iFindIndexByKey = iIntValue - 1;
                                    i23 = 0;
                                } else {
                                    i23 = i72;
                                }
                                ArrayDeque arrayDeque6 = new ArrayDeque();
                                int i73 = -iMo75roundToPx0680j_42;
                                int i74 = i73 + (i71 < 0 ? i71 : 0);
                                int i75 = i23 + i74;
                                int i76 = iFindIndexByKey;
                                int iMax = 0;
                                int i77 = iIntValue;
                                long j9 = jConstraints$default;
                                Orientation orientation7 = orientation5;
                                while (true) {
                                    vertical2 = vertical;
                                    mutableState = mutableState2;
                                    horizontal2 = horizontal;
                                    if (i75 >= 0 || i76 <= 0) {
                                        break;
                                    }
                                    i76--;
                                    Orientation orientation8 = orientation6;
                                    int i78 = iMax;
                                    long j10 = j7;
                                    MutableIntObjectMap mutableIntObjectMap3 = mutableIntObjectMap2;
                                    int i79 = i63;
                                    MeasuredPage measuredPageM886getAndMeasureG5IdpRk = LifecyclesKt.m886getAndMeasureG5IdpRk(lazyLayoutMeasureScopeImpl, i76, j9, pagerLazyLayoutItemProvider, j10, orientation7, horizontal2, vertical2, subcomposeMeasureScope.getLayoutDirection(), i79, mutableIntObjectMap3);
                                    mutableIntObjectMap2 = mutableIntObjectMap3;
                                    arrayDeque6.add(0, measuredPageM886getAndMeasureG5IdpRk);
                                    iMax = Math.max(i78, measuredPageM886getAndMeasureG5IdpRk.crossAxisSize);
                                    pagerLazyLayoutItemProvider = pagerLazyLayoutItemProvider;
                                    j9 = j9;
                                    j7 = j10;
                                    orientation7 = orientation7;
                                    i63 = i79;
                                    iMo75roundToPx0680j_42 = iMo75roundToPx0680j_42;
                                    j8 = j8;
                                    i71 = i71;
                                    i77 = i77;
                                    mutableState2 = mutableState;
                                    emptyMap = emptyMap;
                                    orientation6 = orientation8;
                                    i75 += i68;
                                    pagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1 = this;
                                }
                                EmptyMap emptyMap2 = emptyMap;
                                int i80 = i71;
                                Orientation orientation9 = orientation6;
                                int i81 = i77;
                                Orientation orientation10 = orientation7;
                                Alignment.Horizontal horizontal4 = horizontal2;
                                Alignment.Vertical vertical4 = vertical2;
                                int i82 = iMo75roundToPx0680j_42;
                                int i83 = iMax;
                                int i84 = i75;
                                int i85 = 0;
                                long j11 = j8;
                                int i86 = i62;
                                int i87 = i63;
                                int i88 = i21;
                                pagerState4 = pagerState5;
                                PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider2 = pagerLazyLayoutItemProvider;
                                long j12 = j7;
                                long j13 = j9;
                                int i89 = i84;
                                if (i89 < i74) {
                                    i89 = i74;
                                }
                                int i90 = i89 - i74;
                                int i91 = i86 + i60;
                                int i92 = i91 < 0 ? 0 : i91;
                                int i93 = -i90;
                                int i94 = i83;
                                boolean z8 = false;
                                int i95 = i76;
                                while (i85 < arrayDeque6.size) {
                                    if (i93 >= i92) {
                                        arrayDeque6.removeAt(i85);
                                        z8 = true;
                                    } else {
                                        i95++;
                                        i93 += i68;
                                        i85++;
                                    }
                                }
                                int i96 = i95;
                                int i97 = i90;
                                int i98 = i96;
                                int i99 = i93;
                                int i100 = i81;
                                boolean z9 = z8;
                                while (true) {
                                    if (i98 >= i100) {
                                        i24 = i99;
                                        arrayDeque = arrayDeque6;
                                        j2 = j13;
                                        i25 = i94;
                                        i26 = i100;
                                        i27 = i98;
                                        i28 = i86;
                                        break;
                                    }
                                    if (i99 >= i92 && i99 > 0 && !arrayDeque6.isEmpty()) {
                                        i24 = i99;
                                        arrayDeque = arrayDeque6;
                                        j2 = j13;
                                        i25 = i94;
                                        i28 = i86;
                                        i26 = i100;
                                        i27 = i98;
                                        break;
                                    }
                                    long j14 = j13;
                                    int i101 = i92;
                                    int i102 = i99;
                                    ArrayDeque arrayDeque7 = arrayDeque6;
                                    int i103 = i94;
                                    int i104 = i86;
                                    int i105 = i100;
                                    MeasuredPage measuredPageM886getAndMeasureG5IdpRk2 = LifecyclesKt.m886getAndMeasureG5IdpRk(lazyLayoutMeasureScopeImpl, i98, j14, pagerLazyLayoutItemProvider2, j12, orientation10, horizontal4, vertical4, subcomposeMeasureScope.getLayoutDirection(), i87, mutableIntObjectMap2);
                                    int i106 = i98;
                                    int i107 = i105 - 1;
                                    int i108 = i102 + (i106 == i107 ? i87 : i68);
                                    if (i108 > i74 || i106 == i107) {
                                        int iMax2 = Math.max(i103, measuredPageM886getAndMeasureG5IdpRk2.crossAxisSize);
                                        arrayDeque5 = arrayDeque7;
                                        arrayDeque5.addLast(measuredPageM886getAndMeasureG5IdpRk2);
                                        i94 = iMax2;
                                    } else {
                                        i97 -= i68;
                                        i76 = i106 + 1;
                                        i94 = i103;
                                        arrayDeque5 = arrayDeque7;
                                        z9 = true;
                                    }
                                    i98 = i106 + 1;
                                    i99 = i108;
                                    i100 = i105;
                                    i92 = i101;
                                    j13 = j14;
                                    i86 = i104;
                                    arrayDeque6 = arrayDeque5;
                                }
                                if (i24 < i28) {
                                    int i109 = i28 - i24;
                                    int i110 = i24 + i109;
                                    int iMax3 = i25;
                                    int i111 = i97 - i109;
                                    int i112 = i82;
                                    while (i111 < i112 && i76 > 0) {
                                        i76--;
                                        int i113 = i111;
                                        ArrayDeque arrayDeque8 = arrayDeque;
                                        MeasuredPage measuredPageM886getAndMeasureG5IdpRk3 = LifecyclesKt.m886getAndMeasureG5IdpRk(lazyLayoutMeasureScopeImpl, i76, j2, pagerLazyLayoutItemProvider2, j12, orientation10, horizontal4, vertical4, subcomposeMeasureScope.getLayoutDirection(), i87, mutableIntObjectMap2);
                                        arrayDeque8.add(0, measuredPageM886getAndMeasureG5IdpRk3);
                                        iMax3 = Math.max(iMax3, measuredPageM886getAndMeasureG5IdpRk3.crossAxisSize);
                                        arrayDeque = arrayDeque8;
                                        i28 = i28;
                                        i112 = i112;
                                        i111 = i113 + i68;
                                        i27 = i27;
                                    }
                                    i29 = i27;
                                    i32 = i112;
                                    i30 = i28;
                                    int i114 = i111;
                                    int i115 = iMax3;
                                    arrayDeque2 = arrayDeque;
                                    if (i114 < 0) {
                                        i31 = i115;
                                        i33 = i110 + i114;
                                        i34 = 0;
                                    } else {
                                        i31 = i115;
                                        i34 = i114;
                                        i33 = i110;
                                    }
                                } else {
                                    i29 = i27;
                                    i30 = i28;
                                    i31 = i25;
                                    i32 = i82;
                                    arrayDeque2 = arrayDeque;
                                    i33 = i24;
                                    i34 = i97;
                                }
                                if (i34 < 0) {
                                    InlineClassHelperKt.throwIllegalArgumentException("invalid currentFirstPageScrollOffset");
                                }
                                int i116 = -i34;
                                MeasuredPage measuredPage3 = (MeasuredPage) arrayDeque2.first();
                                if (i32 > 0 || i80 < 0) {
                                    int size = arrayDeque2.getSize();
                                    int i117 = 0;
                                    while (i117 < size && i34 != 0) {
                                        i35 = i33;
                                        int i118 = i68;
                                        if (i118 > i34) {
                                            i68 = i118;
                                            break;
                                        }
                                        i68 = i118;
                                        i36 = 1;
                                        if (i117 == arrayDeque2.getSize() - 1) {
                                            break;
                                        }
                                        i34 -= i68;
                                        i117++;
                                        measuredPage3 = (MeasuredPage) arrayDeque2.get(i117);
                                        i33 = i35;
                                    }
                                    i35 = i33;
                                    i36 = 1;
                                    i37 = i34;
                                    i38 = i88;
                                } else {
                                    i35 = i33;
                                    i36 = 1;
                                    i38 = i88;
                                    i37 = i34;
                                }
                                int iMax4 = Math.max(0, i76 - i38);
                                int i119 = i76 - 1;
                                if (iMax4 <= i119) {
                                    ArrayList arrayList9 = null;
                                    while (true) {
                                        if (arrayList9 == null) {
                                            arrayList9 = new ArrayList();
                                        }
                                        i39 = i116;
                                        measuredPage = measuredPage3;
                                        int i120 = i119;
                                        i40 = i37;
                                        i41 = i26;
                                        j3 = j2;
                                        i43 = iMax4;
                                        arrayList = arrayList9;
                                        arrayDeque3 = arrayDeque2;
                                        i42 = i38;
                                        arrayList.add(LifecyclesKt.m886getAndMeasureG5IdpRk(lazyLayoutMeasureScopeImpl, i120, j3, pagerLazyLayoutItemProvider2, j12, orientation10, horizontal4, vertical4, subcomposeMeasureScope.getLayoutDirection(), i87, mutableIntObjectMap2));
                                        if (i120 == i43) {
                                            break;
                                        }
                                        int i121 = i120 - 1;
                                        j2 = j3;
                                        i38 = i42;
                                        arrayList9 = arrayList;
                                        arrayDeque2 = arrayDeque3;
                                        i116 = i39;
                                        measuredPage3 = measuredPage;
                                        i26 = i41;
                                        i119 = i121;
                                        iMax4 = i43;
                                        i37 = i40;
                                    }
                                } else {
                                    i39 = i116;
                                    measuredPage = measuredPage3;
                                    i40 = i37;
                                    arrayDeque3 = arrayDeque2;
                                    i41 = i26;
                                    i42 = i38;
                                    j3 = j2;
                                    i43 = iMax4;
                                    arrayList = null;
                                }
                                MutableIntList mutableIntList2 = mutableIntListCalculateLazyLayoutPinnedIndices;
                                int[] iArr = mutableIntList2.content;
                                int i122 = mutableIntList2._size;
                                ArrayList arrayList10 = arrayList;
                                int i123 = 0;
                                while (i123 < i122) {
                                    int[] iArr2 = iArr;
                                    int i124 = iArr2[i123];
                                    if (i124 < i43) {
                                        if (arrayList10 == null) {
                                            arrayList10 = new ArrayList();
                                        }
                                        i56 = i43;
                                        ArrayList arrayList11 = arrayList10;
                                        i57 = i123;
                                        i55 = i122;
                                        mutableIntList = mutableIntList2;
                                        arrayList11.add(LifecyclesKt.m886getAndMeasureG5IdpRk(lazyLayoutMeasureScopeImpl, i124, j3, pagerLazyLayoutItemProvider2, j12, orientation10, horizontal4, vertical4, subcomposeMeasureScope.getLayoutDirection(), i87, mutableIntObjectMap2));
                                        arrayList10 = arrayList11;
                                    } else {
                                        i55 = i122;
                                        i56 = i43;
                                        i57 = i123;
                                        mutableIntList = mutableIntList2;
                                    }
                                    MutableIntList mutableIntList3 = mutableIntList;
                                    i123 = i57 + 1;
                                    mutableIntList2 = mutableIntList3;
                                    iArr = iArr2;
                                    i43 = i56;
                                    i122 = i55;
                                }
                                MutableIntList mutableIntList4 = mutableIntList2;
                                ?? r13 = EmptyList.INSTANCE;
                                ArrayList arrayList12 = arrayList10 == null ? r13 : arrayList10;
                                int size2 = arrayList12.size();
                                int iMax5 = i31;
                                int i125 = 0;
                                while (i125 < size2) {
                                    iMax5 = Math.max(iMax5, ((MeasuredPage) arrayList12.get(i125)).crossAxisSize);
                                    i125++;
                                    arrayList12 = arrayList12;
                                }
                                ArrayList arrayList13 = arrayList12;
                                int i126 = ((MeasuredPage) arrayDeque3.last()).index;
                                int iMin = Math.min(i42, (i41 - i126) - 1) + i126;
                                int i127 = i126 + 1;
                                if (i127 <= iMin) {
                                    ArrayList arrayList14 = null;
                                    while (true) {
                                        if (arrayList14 == null) {
                                            arrayList14 = new ArrayList();
                                        }
                                        i45 = i42;
                                        arrayList2 = arrayList13;
                                        arrayList3 = arrayList14;
                                        i44 = iMax5;
                                        i46 = iMin;
                                        int i128 = i127;
                                        arrayList3.add(LifecyclesKt.m886getAndMeasureG5IdpRk(lazyLayoutMeasureScopeImpl, i128, j3, pagerLazyLayoutItemProvider2, j12, orientation10, horizontal4, vertical4, subcomposeMeasureScope.getLayoutDirection(), i87, mutableIntObjectMap2));
                                        if (i128 == i46) {
                                            break;
                                        }
                                        i127 = i128 + 1;
                                        iMin = i46;
                                        arrayList14 = arrayList3;
                                        iMax5 = i44;
                                        arrayList13 = arrayList2;
                                        i42 = i45;
                                    }
                                } else {
                                    i44 = iMax5;
                                    i45 = i42;
                                    arrayList2 = arrayList13;
                                    i46 = iMin;
                                    arrayList3 = null;
                                }
                                int[] iArr3 = mutableIntList4.content;
                                int i129 = mutableIntList4._size;
                                ArrayList arrayList15 = arrayList3;
                                int i130 = 0;
                                while (i130 < i129) {
                                    ArrayList arrayList16 = arrayList15;
                                    int i131 = iArr3[i130];
                                    int[] iArr4 = iArr3;
                                    if (i46 + 1 <= i131) {
                                        int i132 = i41;
                                        if (i131 < i132) {
                                            if (arrayList16 == null) {
                                                arrayList16 = new ArrayList();
                                            }
                                            int i133 = i130;
                                            ArrayList arrayList17 = arrayList16;
                                            i54 = i133;
                                            i52 = i46;
                                            i53 = i132;
                                            MeasuredPage measuredPageM886getAndMeasureG5IdpRk4 = LifecyclesKt.m886getAndMeasureG5IdpRk(lazyLayoutMeasureScopeImpl, i131, j3, pagerLazyLayoutItemProvider2, j12, orientation10, horizontal4, vertical4, subcomposeMeasureScope.getLayoutDirection(), i87, mutableIntObjectMap2);
                                            Alignment.Vertical vertical5 = vertical4;
                                            orientation4 = orientation10;
                                            horizontal3 = horizontal4;
                                            j5 = j3;
                                            vertical3 = vertical5;
                                            arrayList17.add(measuredPageM886getAndMeasureG5IdpRk4);
                                            arrayList15 = arrayList17;
                                            i130 = i54 + 1;
                                            i41 = i53;
                                            iArr3 = iArr4;
                                            i46 = i52;
                                            Orientation orientation112 = orientation4;
                                            vertical4 = vertical3;
                                            horizontal4 = horizontal3;
                                            j3 = j5;
                                            orientation10 = orientation112;
                                        } else {
                                            i52 = i46;
                                            i53 = i132;
                                            i54 = i130;
                                        }
                                    } else {
                                        i52 = i46;
                                        i53 = i41;
                                        i54 = i130;
                                    }
                                    Alignment.Vertical vertical6 = vertical4;
                                    orientation4 = orientation10;
                                    horizontal3 = horizontal4;
                                    j5 = j3;
                                    vertical3 = vertical6;
                                    arrayList15 = arrayList16;
                                    i130 = i54 + 1;
                                    i41 = i53;
                                    iArr3 = iArr4;
                                    i46 = i52;
                                    Orientation orientation1122 = orientation4;
                                    vertical4 = vertical3;
                                    horizontal4 = horizontal3;
                                    j3 = j5;
                                    orientation10 = orientation1122;
                                }
                                ArrayList arrayList18 = arrayList15;
                                Orientation orientation12 = orientation10;
                                int i134 = i41;
                                long j15 = j3;
                                if (arrayList18 == null) {
                                    arrayList18 = r13;
                                }
                                int size3 = arrayList18.size();
                                int iMax6 = i44;
                                for (int i135 = 0; i135 < size3; i135++) {
                                    iMax6 = Math.max(iMax6, ((MeasuredPage) arrayList18.get(i135)).crossAxisSize);
                                }
                                MeasuredPage measuredPage4 = measuredPage;
                                int i136 = (Intrinsics.areEqual(measuredPage4, arrayDeque3.first()) && arrayList2.isEmpty() && arrayList18.isEmpty()) ? i36 : 0;
                                int iM792constrainWidthK40F9xA = ConstraintsKt.m792constrainWidthK40F9xA(orientation12 == orientation9 ? iMax6 : i35, j11);
                                if (orientation12 == orientation9) {
                                    iMax6 = i35;
                                }
                                int iM791constrainHeightK40F9xA = ConstraintsKt.m791constrainHeightK40F9xA(iMax6, j11);
                                int i137 = orientation12 == orientation9 ? iM791constrainHeightK40F9xA : iM792constrainWidthK40F9xA;
                                int i138 = i30;
                                int i139 = i35;
                                int i140 = i139 < Math.min(i137, i138) ? i36 : 0;
                                if (i140 == 0 || i39 == 0) {
                                    i47 = i138;
                                    i48 = i140;
                                    i49 = i39;
                                } else {
                                    i47 = i138;
                                    i48 = i140;
                                    StringBuilder sb = new StringBuilder("non-zero pagesScrollOffset=");
                                    i49 = i39;
                                    sb.append(i49);
                                    InlineClassHelperKt.throwIllegalStateException(sb.toString());
                                }
                                int i141 = i49;
                                ArrayList arrayList19 = new ArrayList(arrayList18.size() + arrayList2.size() + arrayDeque3.getSize());
                                if (i48 != 0) {
                                    if (!arrayList2.isEmpty() || !arrayList18.isEmpty()) {
                                        InlineClassHelperKt.throwIllegalArgumentException("No extra pages");
                                    }
                                    int size4 = arrayDeque3.getSize();
                                    int[] iArr5 = new int[size4];
                                    for (int i142 = 0; i142 < size4; i142++) {
                                        iArr5[i142] = i87;
                                    }
                                    int[] iArr6 = new int[size4];
                                    measuredPage2 = measuredPage4;
                                    j4 = j15;
                                    Arrangement$SpacedAligned arrangement$SpacedAligned = new Arrangement$SpacedAligned(subcomposeMeasureScope.mo78toDpu2uoSUM(i80), false, null);
                                    if (orientation12 == orientation9) {
                                        arrangement$SpacedAligned.arrange(lazyLayoutMeasureScopeImpl, i137, iArr5, iArr6);
                                        arrayList4 = arrayList19;
                                        i50 = i47;
                                        subcomposeMeasureScope2 = subcomposeMeasureScope;
                                        orientation32 = orientation12;
                                        i51 = i139;
                                    } else {
                                        arrayList4 = arrayList19;
                                        i50 = i47;
                                        subcomposeMeasureScope2 = subcomposeMeasureScope;
                                        orientation32 = orientation12;
                                        i51 = i139;
                                        arrangement$SpacedAligned.arrange(lazyLayoutMeasureScopeImpl, i137, iArr5, LayoutDirection.Ltr, iArr6);
                                    }
                                    IntRange indices = ArraysKt.getIndices(iArr6);
                                    int i143 = indices.last;
                                    int i144 = indices.step;
                                    if ((i144 > 0 && i143 >= 0) || (i144 < 0 && i143 <= 0)) {
                                        int i145 = 0;
                                        while (true) {
                                            int i146 = iArr6[i145];
                                            arrayDeque4 = arrayDeque3;
                                            int i147 = i144;
                                            MeasuredPage measuredPage5 = (MeasuredPage) arrayDeque4.get(i145);
                                            measuredPage5.position(i146, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA);
                                            arrayList4.add(measuredPage5);
                                            if (i145 == i143) {
                                                break;
                                            }
                                            i145 += i147;
                                            arrayDeque3 = arrayDeque4;
                                            i144 = i147;
                                        }
                                    } else {
                                        arrayDeque4 = arrayDeque3;
                                    }
                                    arrayList5 = arrayList2;
                                } else {
                                    measuredPage2 = measuredPage4;
                                    j4 = j15;
                                    orientation32 = orientation12;
                                    arrayDeque4 = arrayDeque3;
                                    i50 = i47;
                                    subcomposeMeasureScope2 = subcomposeMeasureScope;
                                    arrayList4 = arrayList19;
                                    i51 = i139;
                                    int size5 = arrayList2.size();
                                    int i148 = i141;
                                    for (int i149 = 0; i149 < size5; i149++) {
                                        MeasuredPage measuredPage6 = (MeasuredPage) arrayList2.get(i149);
                                        i148 -= i22;
                                        measuredPage6.position(i148, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA);
                                        arrayList4.add(measuredPage6);
                                    }
                                    arrayList5 = arrayList2;
                                    int size6 = arrayDeque4.getSize();
                                    int i150 = i141;
                                    for (int i151 = 0; i151 < size6; i151++) {
                                        MeasuredPage measuredPage7 = (MeasuredPage) arrayDeque4.get(i151);
                                        measuredPage7.position(i150, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA);
                                        arrayList4.add(measuredPage7);
                                        i150 += i22;
                                    }
                                    int size7 = arrayList18.size();
                                    for (int i152 = 0; i152 < size7; i152++) {
                                        MeasuredPage measuredPage8 = (MeasuredPage) arrayList18.get(i152);
                                        measuredPage8.position(i150, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA);
                                        arrayList4.add(measuredPage8);
                                        i150 += i22;
                                    }
                                }
                                if (i136 != 0) {
                                    arrayList6 = arrayList4;
                                } else {
                                    ArrayList arrayList20 = new ArrayList(arrayList4.size());
                                    int size8 = arrayList4.size();
                                    int i153 = 0;
                                    while (i153 < size8) {
                                        Object obj3 = arrayList4.get(i153);
                                        MeasuredPage measuredPage9 = (MeasuredPage) obj3;
                                        int i154 = size8;
                                        ArrayList arrayList21 = arrayList5;
                                        if (measuredPage9.index >= ((MeasuredPage) arrayDeque4.first()).index && measuredPage9.index <= ((MeasuredPage) arrayDeque4.last()).index) {
                                            arrayList20.add(obj3);
                                        }
                                        i153++;
                                        size8 = i154;
                                        arrayList5 = arrayList21;
                                    }
                                    arrayList6 = arrayList20;
                                }
                                if (arrayList5.isEmpty()) {
                                    arrayList7 = r13;
                                } else {
                                    arrayList7 = new ArrayList(arrayList4.size());
                                    int size9 = arrayList4.size();
                                    int i155 = 0;
                                    while (i155 < size9) {
                                        Object obj4 = arrayList4.get(i155);
                                        int i156 = size9;
                                        if (((MeasuredPage) obj4).index < ((MeasuredPage) arrayDeque4.first()).index) {
                                            arrayList7.add(obj4);
                                        }
                                        i155++;
                                        size9 = i156;
                                    }
                                }
                                if (arrayList18.isEmpty()) {
                                    arrayList8 = r13;
                                } else {
                                    arrayList8 = new ArrayList(arrayList4.size());
                                    int size10 = arrayList4.size();
                                    int i157 = 0;
                                    arrayList7 = arrayList7;
                                    while (i157 < size10) {
                                        Object obj5 = arrayList4.get(i157);
                                        ArrayList arrayList22 = arrayList7;
                                        if (((MeasuredPage) obj5).index > ((MeasuredPage) arrayDeque4.last()).index) {
                                            arrayList8.add(obj5);
                                        }
                                        i157++;
                                        arrayList7 = arrayList22;
                                    }
                                }
                                ArrayList arrayList23 = arrayList7;
                                if (arrayList6.isEmpty()) {
                                    snapPosition2 = snapPosition4;
                                    obj2 = null;
                                } else {
                                    Object obj6 = arrayList6.get(0);
                                    MeasuredPage measuredPage10 = (MeasuredPage) obj6;
                                    snapPosition2 = snapPosition4;
                                    float f2 = -Math.abs(measuredPage10.offset - snapPosition2.position(measuredPage10.index, i134));
                                    int size11 = arrayList6.size() - 1;
                                    int i158 = i36;
                                    if (i158 <= size11) {
                                        int i159 = i158;
                                        while (true) {
                                            Object obj7 = arrayList6.get(i159);
                                            MeasuredPage measuredPage11 = (MeasuredPage) obj7;
                                            Object obj8 = obj6;
                                            float f3 = -Math.abs(measuredPage11.offset - snapPosition2.position(measuredPage11.index, i134));
                                            if (Float.compare(f2, f3) < 0) {
                                                f2 = f3;
                                                obj6 = obj7;
                                            } else {
                                                obj6 = obj8;
                                            }
                                            if (i159 == size11) {
                                                break;
                                            }
                                            i159++;
                                        }
                                    }
                                    obj2 = obj6;
                                }
                                MeasuredPage measuredPage12 = (MeasuredPage) obj2;
                                float fCoerceIn = i68 == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : UuidKt.coerceIn((snapPosition2.position(measuredPage12 != null ? measuredPage12.index : 0, i134) - (measuredPage12 != null ? measuredPage12.offset : 0)) / i68, -0.5f, 0.5f);
                                BackHandlerKt$$ExternalSyntheticLambda2 backHandlerKt$$ExternalSyntheticLambda2 = new BackHandlerKt$$ExternalSyntheticLambda2(mutableState, arrayList4, (byte) 29);
                                float f4 = fCoerceIn;
                                ArrayList arrayList24 = arrayList6;
                                MeasureResult measureResultLayout = subcomposeMeasureScope2.layout(ConstraintsKt.m792constrainWidthK40F9xA(iM792constrainWidthK40F9xA + i58, j), ConstraintsKt.m791constrainHeightK40F9xA(iM791constrainHeightK40F9xA + iMo75roundToPx0680j_44, j), emptyMap2, backHandlerKt$$ExternalSyntheticLambda2);
                                subcomposeMeasureScope = subcomposeMeasureScope2;
                                pagerMeasureResult = new PagerMeasureResult(arrayList24, i87, i80, i60, orientation32, i73, i91, i45, measuredPage2, measuredPage12, f4, i40, i29 < i134 || i51 > i50, snapPosition2, measureResultLayout, z9, arrayList23, arrayList8, coroutineScope3, lazyLayoutMeasureScopeImpl, j4);
                                lazyLayoutMeasureScopeImpl2 = lazyLayoutMeasureScopeImpl;
                            }
                            PagerState pagerState6 = pagerState4;
                            pagerState6.applyMeasureResult$foundation(pagerMeasureResult, subcomposeMeasureScope.isLookingAhead(), false);
                            PagerCacheWindowLogic pagerCacheWindowLogic = pagerState6.cacheWindowLogic;
                            List list = pagerMeasureResult.visiblePagesInfo;
                            Trace.beginSection("compose:pager:cache_window:keepAroundItems");
                            try {
                                MultiLaneCacheWindow multiLaneCacheWindow = pagerCacheWindowLogic.$$delegate_0;
                                MultiLaneCacheWindow multiLaneCacheWindow2 = pagerCacheWindowLogic.$$delegate_0;
                                if (multiLaneCacheWindow.hasValidBounds() && !list.isEmpty()) {
                                    int i160 = ((MeasuredPage) CollectionsKt.first(list)).index;
                                    int i161 = ((MeasuredPage) CollectionsKt.last(list)).index;
                                    for (int i162 = multiLaneCacheWindow2.perLaneCacheWindowStartIndex[0]; i162 < i160; i162++) {
                                        lazyLayoutMeasureScopeImpl2.compose(i162);
                                    }
                                    int i163 = i161 + 1;
                                    int i164 = multiLaneCacheWindow2.perLaneCacheWindowEndItemIndex[0];
                                    if (i163 <= i164) {
                                        while (true) {
                                            lazyLayoutMeasureScopeImpl2.compose(i163);
                                            if (i163 == i164) {
                                                break;
                                            }
                                            i163++;
                                        }
                                    }
                                }
                                return pagerMeasureResult;
                            } finally {
                                Trace.endSection();
                            }
                        } catch (Throwable th) {
                            Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                            throw th;
                        }
                    }
                };
                kProperty0 = kProperty02;
                gapComposer.updateRememberedValue(obj);
                LazyLayoutMeasurePolicy lazyLayoutMeasurePolicy2 = (LazyLayoutMeasurePolicy) obj;
                Orientation orientation32 = Orientation.Vertical;
                if (orientation2 != orientation32) {
                }
                if ((i13 ^ 6) <= i9) {
                    zChanged2 = (((i13 ^ 6) <= i9 && gapComposer.changed(pagerState3)) || (i12 & 6) == i9) | gapComposer.changed(z3);
                    objRememberedValue = gapComposer.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.pager.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final CollectionInfo collectionInfo() {
                                boolean z72 = z3;
                                PagerState pagerState4 = pagerState3;
                                return z72 ? new CollectionInfo(pagerState4.getPageCount(), 1) : new CollectionInfo(1, pagerState4.getPageCount());
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final int getContentPadding() {
                                PagerState pagerState4 = pagerState3;
                                return (-pagerState4.getLayoutInfo().viewportStartOffset) + pagerState4.getLayoutInfo().afterContentPadding;
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final float getMaxScrollOffset() {
                                PagerState pagerState4 = pagerState3;
                                return PagerStateKt.calculateNewMaxScrollOffset(pagerState4.getLayoutInfo(), pagerState4.getPageCount());
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final float getScrollOffset() {
                                return UtilsKt.currentAbsoluteScrollOffset(pagerState3);
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final int getViewport() {
                                PagerState pagerState4 = pagerState3;
                                return (int) (pagerState4.getLayoutInfo().orientation == Orientation.Vertical ? pagerState4.getLayoutInfo().m179getViewportSizeYbymL2g() & 4294967295L : pagerState4.getLayoutInfo().m179getViewportSizeYbymL2g() >> 32);
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final Object scrollToItem(int i202, PagerState$scrollToPage$2 pagerState$scrollToPage$2) {
                                PagerState pagerState4 = pagerState3;
                                Object objScroll = pagerState4.scroll(MutatePriority.Default, new PagerState$scrollToPage$2(pagerState4, i202, null, (byte) 0), pagerState$scrollToPage$2);
                                Unit unit = Unit.INSTANCE;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (objScroll != coroutineSingletons) {
                                    objScroll = unit;
                                }
                                return objScroll == coroutineSingletons ? objScroll : unit;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue);
                        LazyLayoutSemanticState lazyLayoutSemanticState2 = (LazyLayoutSemanticState) objRememberedValue;
                        z4 = (i8 != 32) | ((i4 & 458752) != 131072);
                        objRememberedValue2 = gapComposer.rememberedValue();
                        if (z4) {
                            snapFlingBehavior2 = snapFlingBehavior;
                            objRememberedValue2 = new PagerWrapperFlingBehavior(snapFlingBehavior2, pagerState3);
                            gapComposer.updateRememberedValue(objRememberedValue2);
                            PagerWrapperFlingBehavior pagerWrapperFlingBehavior2 = (PagerWrapperFlingBehavior) objRememberedValue2;
                            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                            if (z) {
                            }
                            Modifier modifierLazyLayoutSemantics2 = LazyLayoutKt.lazyLayoutSemantics(modifier.then(pagerState3.remeasurementModifier).then(pagerState3.awaitLayoutModifier), kProperty0, lazyLayoutSemanticState2, orientation2, z);
                            pagerState2 = pagerState3;
                            Modifier modifierThen2 = ImageKt.scrollableArea((!z ? modifierLazyLayoutSemantics2.then(SemanticsModifierKt.semantics(companion2, false, new LyricsUtils$$ExternalSyntheticLambda0(orientation2 != orientation32, (Object) pagerState3, (Object) coroutineScope, (byte) 1))) : modifierLazyLayoutSemantics2.then(companion2)).then(modifierLazyLayoutBeyondBoundsModifier), pagerState3, orientation, androidEdgeEffectOverscrollEffect, z, pagerWrapperFlingBehavior2, pagerState3.internalInteractionSource, bringIntoViewSpec).then(SuspendingPointerInputFilterKt.pointerInput(companion2, pagerState2, new ScrimKt$Scrim$dismissModifier$1$1((byte) 2, pagerState2)));
                            nestedScrollConnection2 = nestedScrollConnection;
                            LazyLayoutKt.LazyLayout(kProperty0, NestedScrollModifierKt.nestedScroll(modifierThen2, nestedScrollConnection2, null), pagerState2.prefetchState, lazyLayoutMeasurePolicy2, gapComposer, 0);
                        }
                    }
                } else {
                    zChanged2 = (((i13 ^ 6) <= i9 && gapComposer.changed(pagerState3)) || (i12 & 6) == i9) | gapComposer.changed(z3);
                    objRememberedValue = gapComposer.rememberedValue();
                    if (zChanged2) {
                    }
                }
            }
        } else {
            nestedScrollConnection2 = nestedScrollConnection;
            snapFlingBehavior2 = snapFlingBehavior;
            gapComposer = gapComposer2;
            i6 = i;
            pagerState2 = pagerState;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            final NestedScrollConnection nestedScrollConnection3 = nestedScrollConnection2;
            final PagerState pagerState4 = pagerState2;
            final int i21 = i6;
            final SnapFlingBehavior snapFlingBehavior3 = snapFlingBehavior2;
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.pager.LazyLayoutPagerKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(i2 | 1);
                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(i3);
                    SizeKt.m861PagerWMpiP2s(modifier, pagerState4, paddingValuesImpl, orientation, snapFlingBehavior3, z, androidEdgeEffectOverscrollEffect, i21, f, pageSize, nestedScrollConnection3, horizontal, vertical, snapPosition, bringIntoViewSpec, composableLambdaImpl, (Composer) obj2, iUpdateChangedFlags, iUpdateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: PullToRefreshBox-gMrHQkA, reason: not valid java name */
    public static final void m862PullToRefreshBoxgMrHQkA(final boolean z, final Function0 function0, Modifier modifier, final PullToRefreshStateImpl pullToRefreshStateImpl, Alignment alignment, Function3 function3, boolean z2, float f, ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        final Function3 function32;
        final ComposableLambdaImpl composableLambdaImpl2;
        final Modifier modifier2;
        final Alignment alignment2;
        final boolean z3;
        final float f2;
        Alignment alignment3;
        float f3;
        Modifier modifier3;
        boolean z4;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(492221845);
        int i2 = i | (gapComposer.changed(z) ? 4 : 2) | (gapComposer.changedInstance(function0) ? 32 : 16) | 384 | (gapComposer.changed(pullToRefreshStateImpl) ? 2048 : 1024) | 14180352;
        if (gapComposer.shouldExecute(i2 & 1, (38347923 & i2) != 38347922)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                alignment3 = Alignment.Companion.TopStart;
                f3 = PullToRefreshDefaults.PositionalThreshold;
                modifier3 = Modifier.Companion.$$INSTANCE;
                z4 = true;
            } else {
                gapComposer.skipToGroupEnd();
                modifier3 = modifier;
                alignment3 = alignment;
                z4 = z2;
                f3 = f;
            }
            gapComposer.endDefaults();
            Modifier modifierThen = modifier3.then(new PullToRefreshElement(z, function0, z4, pullToRefreshStateImpl, f3));
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(alignment3, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen);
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
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composableLambdaImpl2 = composableLambdaImpl;
            composableLambdaImpl2.invoke((Object) boxScopeInstance, (Object) gapComposer, (Object) 54);
            function32 = function3;
            function32.invoke(boxScopeInstance, gapComposer, 54);
            gapComposer.end(true);
            Alignment alignment4 = alignment3;
            f2 = f3;
            alignment2 = alignment4;
            z3 = z4;
            modifier2 = modifier3;
        } else {
            function32 = function3;
            composableLambdaImpl2 = composableLambdaImpl;
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
            alignment2 = alignment;
            z3 = z2;
            f2 = f;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(z, function0, modifier2, pullToRefreshStateImpl, alignment2, function32, z3, f2, composableLambdaImpl2, i) { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$$ExternalSyntheticLambda1
                public final /* synthetic */ boolean f$0;
                public final /* synthetic */ Function0 f$1;
                public final /* synthetic */ Modifier f$2;
                public final /* synthetic */ PullToRefreshStateImpl f$3;
                public final /* synthetic */ Alignment f$4;
                public final /* synthetic */ Function3 f$5;
                public final /* synthetic */ boolean f$6;
                public final /* synthetic */ float f$7;
                public final /* synthetic */ ComposableLambdaImpl f$8;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(100859905);
                    SizeKt.m862PullToRefreshBoxgMrHQkA(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final RoundedPolygon RoundedPolygon(float[] fArr, CornerRounding cornerRounding, AbstractList abstractList, float f, float f2) {
        float f3;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        List listListOf;
        Cubic Cubic;
        CornerRounding cornerRounding2;
        float f4 = 1.0f;
        Float fValueOf = Float.valueOf(1.0f);
        cornerRounding.getClass();
        RoundedPolygon roundedPolygon = null;
        if (fArr.length < 6) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Polygons must have at least 3 vertices");
            return null;
        }
        int i2 = 2;
        int i3 = 1;
        if (fArr.length % 2 == 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("The vertices array should have even size");
            return null;
        }
        if (abstractList != null && abstractList.size() * 2 != fArr.length) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("perVertexRounding list should be either null or the same size as the number of vertices (vertices.size / 2)");
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        int length = fArr.length / 2;
        ArrayList arrayList4 = new ArrayList();
        int i4 = 0;
        int i5 = 0;
        while (i5 < length) {
            CornerRounding cornerRounding3 = (abstractList == null || (cornerRounding2 = (CornerRounding) abstractList.get(i5)) == null) ? cornerRounding : cornerRounding2;
            int i6 = (((i5 + length) - 1) % length) * 2;
            int i7 = i5 + 1;
            int i8 = (i7 % length) * 2;
            int i9 = i5 * 2;
            arrayList4.add(new RoundedCorner(FloatFloatPair.m0constructorimpl(fArr[i6], fArr[i6 + 1]), FloatFloatPair.m0constructorimpl(fArr[i9], fArr[i9 + 1]), FloatFloatPair.m0constructorimpl(fArr[i8], fArr[i8 + 1]), cornerRounding3));
            i5 = i7;
            f4 = f4;
        }
        float f5 = f4;
        IntRange intRangeUntil = UuidKt.until(0, length);
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator it = intRangeUntil.iterator();
        while (true) {
            boolean z = ((IntProgressionIterator) it).hasNext;
            f3 = CropImageView.DEFAULT_ASPECT_RATIO;
            if (!z) {
                break;
            }
            int iNextInt = ((IntIterator) it).nextInt();
            int i10 = (iNextInt + 1) % length;
            float f6 = ((RoundedCorner) arrayList4.get(iNextInt)).expectedRoundCut + ((RoundedCorner) arrayList4.get(i10)).expectedRoundCut;
            float expectedCut = ((RoundedCorner) arrayList4.get(i10)).getExpectedCut() + ((RoundedCorner) arrayList4.get(iNextInt)).getExpectedCut();
            int i11 = iNextInt * 2;
            float f7 = fArr[i11];
            float f8 = fArr[i11 + 1];
            int i12 = i10 * 2;
            float f9 = f7 - fArr[i12];
            float f10 = f8 - fArr[i12 + 1];
            float f11 = Utils.FloatPi;
            float fSqrt = (float) Math.sqrt((f10 * f10) + (f9 * f9));
            arrayList5.add(f6 > fSqrt ? new Pair(Float.valueOf(fSqrt / f6), Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO)) : expectedCut > fSqrt ? new Pair(fValueOf, Float.valueOf((fSqrt - f6) / (expectedCut - f6))) : new Pair(fValueOf, fValueOf));
        }
        for (int i13 = 0; i13 < length; i13 = i + 1) {
            float[] fArrCopyOf = new float[i2];
            int i14 = i4;
            int i15 = i14;
            while (i14 < i2) {
                RoundedPolygon roundedPolygon2 = roundedPolygon;
                Pair pair = (Pair) arrayList5.get((((i13 + length) - 1) + i14) % length);
                int i16 = i4;
                float f12 = f3;
                int i17 = i2;
                float expectedCut2 = ((((RoundedCorner) arrayList4.get(i13)).getExpectedCut() - ((RoundedCorner) arrayList4.get(i13)).expectedRoundCut) * ((Number) pair.second).floatValue()) + (((RoundedCorner) arrayList4.get(i13)).expectedRoundCut * ((Number) pair.first).floatValue());
                int i18 = i15 + 1;
                if (fArrCopyOf.length < i18) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, Math.max(i18, (fArrCopyOf.length * 3) / 2));
                }
                fArrCopyOf[i15] = expectedCut2;
                i14++;
                f3 = f12;
                i15 = i18;
                fArrCopyOf = fArrCopyOf;
                i4 = i16;
                roundedPolygon = roundedPolygon2;
                i2 = i17;
            }
            int i19 = i2;
            RoundedPolygon roundedPolygon3 = roundedPolygon;
            int i20 = i4;
            float f13 = f3;
            RoundedCorner roundedCorner = (RoundedCorner) arrayList4.get(i13);
            if (i15 <= 0) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m("Index must be between 0 and size");
                return roundedPolygon3;
            }
            float f14 = fArrCopyOf[i20];
            if (i3 >= i15) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m("Index must be between 0 and size");
                return roundedPolygon3;
            }
            float f15 = fArrCopyOf[i3];
            long j = roundedCorner.d2;
            long j2 = roundedCorner.d1;
            int i21 = i3;
            float f16 = roundedCorner.cornerRadius;
            ArrayList arrayList6 = arrayList3;
            long j3 = roundedCorner.p1;
            float fMin = Math.min(f14, f15);
            float f17 = roundedCorner.expectedRoundCut;
            if (f17 < 1.0E-4f || fMin < 1.0E-4f || f16 < 1.0E-4f) {
                i = i13;
                arrayList = arrayList5;
                arrayList2 = arrayList4;
                roundedCorner.center = j3;
                float fM1063getXDnnuFBc = DatabaseDao_Impl.AnonymousClass17.m1063getXDnnuFBc(j3);
                float fM1064getYDnnuFBc = DatabaseDao_Impl.AnonymousClass17.m1064getYDnnuFBc(j3);
                float fM1063getXDnnuFBc2 = DatabaseDao_Impl.AnonymousClass17.m1063getXDnnuFBc(j3);
                float fM1064getYDnnuFBc2 = DatabaseDao_Impl.AnonymousClass17.m1064getYDnnuFBc(j3);
                listListOf = CollectionsKt__IterablesKt.listOf(SQLite.Cubic(fM1063getXDnnuFBc, fM1064getYDnnuFBc, Utils.interpolate(fM1063getXDnnuFBc, fM1063getXDnnuFBc2, 0.33333334f), Utils.interpolate(fM1064getYDnnuFBc, fM1064getYDnnuFBc2, 0.33333334f), Utils.interpolate(fM1063getXDnnuFBc, fM1063getXDnnuFBc2, 0.6666667f), Utils.interpolate(fM1064getYDnnuFBc, fM1064getYDnnuFBc2, 0.6666667f), fM1063getXDnnuFBc2, fM1064getYDnnuFBc2));
            } else {
                float fMin2 = Math.min(fMin, f17);
                float fCalculateActualSmoothingValue = roundedCorner.calculateActualSmoothingValue(f14);
                float fCalculateActualSmoothingValue2 = roundedCorner.calculateActualSmoothingValue(f15);
                float f18 = (f16 * fMin2) / f17;
                float f19 = Utils.FloatPi;
                int i22 = i13;
                float fSqrt2 = (float) Math.sqrt((fMin2 * fMin2) + (f18 * f18));
                arrayList = arrayList5;
                long jM1059divso9K2fw = DatabaseDao_Impl.AnonymousClass17.m1059divso9K2fw(DatabaseDao_Impl.AnonymousClass17.m1066plusybeJwSQ(j2, j), 2.0f);
                float fM1062getDistanceDnnuFBc = DatabaseDao_Impl.AnonymousClass17.m1062getDistanceDnnuFBc(jM1059divso9K2fw);
                if (fM1062getDistanceDnnuFBc <= f13) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Can't get the direction of a 0-length vector");
                    return roundedPolygon3;
                }
                roundedCorner.center = DatabaseDao_Impl.AnonymousClass17.m1066plusybeJwSQ(j3, DatabaseDao_Impl.AnonymousClass17.m1067timesso9K2fw(DatabaseDao_Impl.AnonymousClass17.m1059divso9K2fw(jM1059divso9K2fw, fM1062getDistanceDnnuFBc), fSqrt2));
                long jM1066plusybeJwSQ = DatabaseDao_Impl.AnonymousClass17.m1066plusybeJwSQ(j3, DatabaseDao_Impl.AnonymousClass17.m1067timesso9K2fw(j2, fMin2));
                long jM1066plusybeJwSQ2 = DatabaseDao_Impl.AnonymousClass17.m1066plusybeJwSQ(j3, DatabaseDao_Impl.AnonymousClass17.m1067timesso9K2fw(j, fMin2));
                Cubic cubicM834computeFlankingCurveoAJzIJU = RoundedCorner.m834computeFlankingCurveoAJzIJU(fMin2, fCalculateActualSmoothingValue, roundedCorner.p1, roundedCorner.p0, jM1066plusybeJwSQ, jM1066plusybeJwSQ2, roundedCorner.center, f18);
                Cubic cubicM834computeFlankingCurveoAJzIJU2 = RoundedCorner.m834computeFlankingCurveoAJzIJU(fMin2, fCalculateActualSmoothingValue2, roundedCorner.p1, roundedCorner.p2, jM1066plusybeJwSQ2, jM1066plusybeJwSQ, roundedCorner.center, f18);
                float anchor1X = cubicM834computeFlankingCurveoAJzIJU2.getAnchor1X();
                float anchor1Y = cubicM834computeFlankingCurveoAJzIJU2.getAnchor1Y();
                float[] fArr2 = cubicM834computeFlankingCurveoAJzIJU2.points;
                Cubic Cubic2 = SQLite.Cubic(anchor1X, anchor1Y, fArr2[4], fArr2[5], fArr2[i19], fArr2[3], fArr2[i20], fArr2[i21]);
                float fM1063getXDnnuFBc3 = DatabaseDao_Impl.AnonymousClass17.m1063getXDnnuFBc(roundedCorner.center);
                float fM1064getYDnnuFBc3 = DatabaseDao_Impl.AnonymousClass17.m1064getYDnnuFBc(roundedCorner.center);
                float anchor1X2 = cubicM834computeFlankingCurveoAJzIJU.getAnchor1X();
                float anchor1Y2 = cubicM834computeFlankingCurveoAJzIJU.getAnchor1Y();
                float[] fArr3 = Cubic2.points;
                float f20 = fArr3[i20];
                float f21 = fArr3[i21];
                long jDirectionVector = Utils.directionVector(anchor1X2 - fM1063getXDnnuFBc3, anchor1Y2 - fM1064getYDnnuFBc3);
                float f22 = f20 - fM1063getXDnnuFBc3;
                float f23 = f21 - fM1064getYDnnuFBc3;
                arrayList2 = arrayList4;
                i = i22;
                long jDirectionVector2 = Utils.directionVector(f22, f23);
                long jM0constructorimpl = FloatFloatPair.m0constructorimpl(-DatabaseDao_Impl.AnonymousClass17.m1064getYDnnuFBc(jDirectionVector), DatabaseDao_Impl.AnonymousClass17.m1063getXDnnuFBc(jDirectionVector));
                long jM0constructorimpl2 = FloatFloatPair.m0constructorimpl(-DatabaseDao_Impl.AnonymousClass17.m1064getYDnnuFBc(jDirectionVector2), DatabaseDao_Impl.AnonymousClass17.m1063getXDnnuFBc(jDirectionVector2));
                int i23 = (DatabaseDao_Impl.AnonymousClass17.m1064getYDnnuFBc(jM0constructorimpl) * f23) + (DatabaseDao_Impl.AnonymousClass17.m1063getXDnnuFBc(jM0constructorimpl) * f22) >= f13 ? i21 : i20;
                float fM1060dotProductybeJwSQ = DatabaseDao_Impl.AnonymousClass17.m1060dotProductybeJwSQ(jDirectionVector, jDirectionVector2);
                if (fM1060dotProductybeJwSQ > 0.999f) {
                    Cubic = SQLite.Cubic(anchor1X2, anchor1Y2, Utils.interpolate(anchor1X2, f20, 0.33333334f), Utils.interpolate(anchor1Y2, f21, 0.33333334f), Utils.interpolate(anchor1X2, f20, 0.6666667f), Utils.interpolate(anchor1Y2, f21, 0.6666667f), f20, f21);
                } else {
                    float fSqrt3 = (((((float) Math.sqrt(2.0f * r6)) - ((float) Math.sqrt(f5 - (fM1060dotProductybeJwSQ * fM1060dotProductybeJwSQ)))) * ((((float) Math.sqrt((r13 * r13) + (r12 * r12))) * 4.0f) / 3.0f)) / (f5 - fM1060dotProductybeJwSQ)) * (i23 != 0 ? f5 : -1.0f);
                    Cubic = SQLite.Cubic(anchor1X2, anchor1Y2, (DatabaseDao_Impl.AnonymousClass17.m1063getXDnnuFBc(jM0constructorimpl) * fSqrt3) + anchor1X2, (DatabaseDao_Impl.AnonymousClass17.m1064getYDnnuFBc(jM0constructorimpl) * fSqrt3) + anchor1Y2, f20 - (DatabaseDao_Impl.AnonymousClass17.m1063getXDnnuFBc(jM0constructorimpl2) * fSqrt3), f21 - (DatabaseDao_Impl.AnonymousClass17.m1064getYDnnuFBc(jM0constructorimpl2) * fSqrt3), f20, f21);
                }
                listListOf = CollectionsKt__IterablesKt.listOf((Object[]) new Cubic[]{cubicM834computeFlankingCurveoAJzIJU, Cubic, Cubic2});
            }
            arrayList6.add(listListOf);
            f3 = f13;
            arrayList3 = arrayList6;
            arrayList5 = arrayList;
            arrayList4 = arrayList2;
            i4 = i20;
            roundedPolygon = roundedPolygon3;
            i3 = i21;
            i2 = i19;
        }
        ArrayList arrayList7 = arrayList3;
        int i24 = i2;
        RoundedPolygon roundedPolygon4 = roundedPolygon;
        int i25 = i3;
        int i26 = i4;
        float f24 = f3;
        ArrayList arrayList8 = new ArrayList();
        int i27 = i26;
        while (i27 < length) {
            int i28 = i27 + 1;
            int i29 = i28 % length;
            int i30 = i27 * 2;
            long jM0constructorimpl3 = FloatFloatPair.m0constructorimpl(fArr[i30], fArr[i30 + 1]);
            int i31 = (((i27 + length) - 1) % length) * 2;
            long jM0constructorimpl4 = FloatFloatPair.m0constructorimpl(fArr[i31], fArr[i31 + 1]);
            int i32 = i29 * 2;
            long jM0constructorimpl5 = FloatFloatPair.m0constructorimpl(fArr[i32], fArr[i32 + 1]);
            float f25 = Utils.FloatPi;
            long jM1065minusybeJwSQ = DatabaseDao_Impl.AnonymousClass17.m1065minusybeJwSQ(jM0constructorimpl3, jM0constructorimpl4);
            long jM1065minusybeJwSQ2 = DatabaseDao_Impl.AnonymousClass17.m1065minusybeJwSQ(jM0constructorimpl5, jM0constructorimpl3);
            arrayList8.add(new Feature.Corner((List) arrayList7.get(i27), (DatabaseDao_Impl.AnonymousClass17.m1064getYDnnuFBc(jM1065minusybeJwSQ2) * DatabaseDao_Impl.AnonymousClass17.m1063getXDnnuFBc(jM1065minusybeJwSQ)) - (DatabaseDao_Impl.AnonymousClass17.m1063getXDnnuFBc(jM1065minusybeJwSQ2) * DatabaseDao_Impl.AnonymousClass17.m1064getYDnnuFBc(jM1065minusybeJwSQ)) > f24 ? i25 : i26));
            float anchor1X3 = ((Cubic) CollectionsKt.last((List) arrayList7.get(i27))).getAnchor1X();
            float anchor1Y3 = ((Cubic) CollectionsKt.last((List) arrayList7.get(i27))).getAnchor1Y();
            float f26 = ((Cubic) CollectionsKt.first((List) arrayList7.get(i29))).points[i26];
            float f27 = ((Cubic) CollectionsKt.first((List) arrayList7.get(i29))).points[i25];
            arrayList8.add(new Feature.Edge(CollectionsKt__IterablesKt.listOf(SQLite.Cubic(anchor1X3, anchor1Y3, Utils.interpolate(anchor1X3, f26, 0.33333334f), Utils.interpolate(anchor1Y3, f27, 0.33333334f), Utils.interpolate(anchor1X3, f26, 0.6666667f), Utils.interpolate(anchor1Y3, f27, 0.6666667f), f26, f27))));
            i27 = i28;
        }
        long jCalculateCenter = (f == Float.MIN_VALUE || f2 == Float.MIN_VALUE) ? calculateCenter(fArr) : FloatFloatPair.m0constructorimpl(f, f2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jCalculateCenter >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jCalculateCenter & 4294967295L));
        if (arrayList8.size() < i24) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Polygons must have at least 2 features");
            return roundedPolygon4;
        }
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__IterablesKt.createListBuilder();
        int size = arrayList8.size();
        int i33 = i26;
        while (i33 < size) {
            Object obj = arrayList8.get(i33);
            i33++;
            for (Cubic cubic : ((Feature) obj).cubics) {
                listBuilderCreateListBuilder.add(Float.valueOf(cubic.points[i26]));
                listBuilderCreateListBuilder.add(Float.valueOf(cubic.points[i25]));
            }
        }
        float[] floatArray = CollectionsKt.toFloatArray(CollectionsKt__IterablesKt.build(listBuilderCreateListBuilder));
        if (Float.isNaN(fIntBitsToFloat)) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (calculateCenter(floatArray) >> 32));
        }
        if (Float.isNaN(fIntBitsToFloat2)) {
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (calculateCenter(floatArray) & 4294967295L));
        }
        return new RoundedPolygon(arrayList8, FloatFloatPair.m0constructorimpl(fIntBitsToFloat, fIntBitsToFloat2));
    }

    public static final Size Size(int i, int i2) {
        Dimension.Pixels.m859constructorimpl(i);
        Dimension.Pixels pixels = new Dimension.Pixels(i);
        Dimension.Pixels.m859constructorimpl(i2);
        return new Size(pixels, new Dimension.Pixels(i2));
    }

    public static final Object bringIntoView(DelegatableNode delegatableNode, Function0 function0, ContinuationImpl continuationImpl) {
        Object obj;
        NodeCoordinator nodeCoordinatorRequireLayoutCoordinates;
        Object objBringIntoView;
        NodeChain nodeChain;
        if (((Modifier.Node) delegatableNode).node.isAttached) {
            Modifier.Node node = (Modifier.Node) delegatableNode;
            if (!node.node.isAttached) {
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node2 = node.node.parent;
            LayoutNode layoutNodeRequireLayoutNode = HitTestResultKt.requireLayoutNode(delegatableNode);
            loop0: while (true) {
                obj = null;
                if (layoutNodeRequireLayoutNode == null) {
                    break;
                }
                if ((((Modifier.Node) layoutNodeRequireLayoutNode.nodes.head).aggregateChildKindSet & 524288) != 0) {
                    while (node2 != null) {
                        if ((node2.kindSet & 524288) != 0) {
                            Modifier.Node nodePop = node2;
                            MutableVector mutableVector = null;
                            while (nodePop != null) {
                                if (nodePop instanceof BringIntoViewModifierNode) {
                                    obj = nodePop;
                                    break loop0;
                                }
                                if ((nodePop.kindSet & 524288) != 0 && (nodePop instanceof DelegatingNode)) {
                                    int i = 0;
                                    for (Modifier.Node node3 = ((DelegatingNode) nodePop).delegate; node3 != null; node3 = node3.child) {
                                        if ((node3.kindSet & 524288) != 0) {
                                            i++;
                                            if (i == 1) {
                                                nodePop = node3;
                                            } else {
                                                if (mutableVector == null) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (nodePop != null) {
                                                    mutableVector.add(nodePop);
                                                    nodePop = null;
                                                }
                                                mutableVector.add(node3);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                nodePop = HitTestResultKt.pop(mutableVector);
                            }
                        }
                        node2 = node2.parent;
                    }
                }
                layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui();
                node2 = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : (TailModifierNode) nodeChain.tail;
            }
            BringIntoViewModifierNode bringIntoViewModifierNode = (BringIntoViewModifierNode) obj;
            if (bringIntoViewModifierNode != null && (objBringIntoView = bringIntoViewModifierNode.bringIntoView((nodeCoordinatorRequireLayoutCoordinates = HitTestResultKt.requireLayoutCoordinates(delegatableNode)), new ComponentRegistry$Builder$$ExternalSyntheticLambda2((Object) function0, (Object) nodeCoordinatorRequireLayoutCoordinates, (byte) 2), continuationImpl)) == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objBringIntoView;
            }
        }
        return Unit.INSTANCE;
    }

    public static final long calculateCenter(float[] fArr) {
        float f = CropImageView.DEFAULT_ASPECT_RATIO;
        int i = 0;
        float f2 = 0.0f;
        while (i < fArr.length) {
            int i2 = i + 1;
            f += fArr[i];
            i += 2;
            f2 += fArr[i2];
        }
        return FloatFloatPair.m0constructorimpl(f / (fArr.length / 2), f2 / (fArr.length / 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object castValueOr(Object obj, TypeReference typeReference, Function1 function1) throws QuickJsException {
        String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        if (obj == null) {
            return null;
        }
        KClassifier kClassifier = typeReference.classifier;
        kClassifier.getClass();
        KClass kClass = (KClass) kClassifier;
        if (kClass.isInstance(obj)) {
            return obj;
        }
        Class javaClass = Okio__OkioKt.getJavaClass(kClass);
        if (javaClass.equals(Boolean.TYPE)) {
            if (obj instanceof Boolean) {
                return Boolean.valueOf(obj.equals(Boolean.TRUE));
            }
        } else if (!javaClass.equals(Long.TYPE)) {
            int i = 2;
            if (javaClass.equals(Byte.TYPE)) {
                if (obj instanceof Long) {
                    long jLongValue = ((Number) obj).longValue();
                    if (jLongValue < -128 || jLongValue > 127) {
                        throw new QuickJsException(IntIntPair$$ExternalSyntheticOutline0.m(jLongValue, "Cannot cast Long(", ") to Byte: value out of range."), str, i, objArr7 == true ? 1 : 0);
                    }
                    return Byte.valueOf((byte) jLongValue);
                }
            } else if (javaClass.equals(Short.TYPE)) {
                if (obj instanceof Long) {
                    long jLongValue2 = ((Number) obj).longValue();
                    if (jLongValue2 < -32768 || jLongValue2 > 32767) {
                        throw new QuickJsException(IntIntPair$$ExternalSyntheticOutline0.m(jLongValue2, "Cannot cast Long(", ") to Short: value out of range."), objArr6 == true ? 1 : 0, i, objArr5 == true ? 1 : 0);
                    }
                    return Short.valueOf((short) jLongValue2);
                }
            } else if (javaClass.equals(Integer.class) || javaClass.equals(Integer.TYPE)) {
                if (obj instanceof Long) {
                    long jLongValue3 = ((Number) obj).longValue();
                    if (jLongValue3 < -2147483648L || jLongValue3 > 2147483647L) {
                        throw new QuickJsException(IntIntPair$$ExternalSyntheticOutline0.m(jLongValue3, "Cannot cast Long(", ") to Int: value out of range."), objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
                    }
                    return Integer.valueOf((int) jLongValue3);
                }
                if (obj instanceof Integer) {
                    return obj;
                }
            } else if (javaClass.equals(Float.class) || javaClass.equals(Float.TYPE)) {
                if (obj instanceof Double) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    if (dDoubleValue >= 1.401298464324817E-45d && dDoubleValue <= 3.4028234663852886E38d) {
                        return Float.valueOf((float) dDoubleValue);
                    }
                    throw new QuickJsException("Cannot cast Double(" + dDoubleValue + ") to Float: value out of range.", objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0);
                }
                if (obj instanceof Float) {
                    return obj;
                }
                if (obj instanceof Long) {
                    return Float.valueOf(((Number) obj).longValue());
                }
            } else if (javaClass.equals(Double.class) || javaClass.equals(Double.TYPE)) {
                if (obj instanceof Double) {
                    return obj;
                }
                if (obj instanceof Long) {
                    return Double.valueOf(((Number) obj).longValue());
                }
            }
        } else if (obj instanceof Long) {
            return obj;
        }
        return function1.invoke(obj);
    }

    public static void closeQuietly(DataSource dataSource) {
        if (dataSource != null) {
            try {
                dataSource.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final MutableState collectIsPressedAsState(MutableInteractionSourceImpl mutableInteractionSourceImpl, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        Object objRememberedValue = gapComposer.rememberedValue();
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        if (objRememberedValue == neverEqualPolicy) {
            objRememberedValue = Stack.mutableStateOf$default(Boolean.FALSE);
            gapComposer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        byte b = 1;
        boolean z = (((i & 14) ^ 6) > 4 && gapComposer.changed(mutableInteractionSourceImpl)) || (i & 6) == 4;
        Object objRememberedValue2 = gapComposer.rememberedValue();
        if (z || objRememberedValue2 == neverEqualPolicy) {
            objRememberedValue2 = new FocusInteractionKt$collectIsFocusedAsState$1$1(mutableInteractionSourceImpl, mutableState, null, b);
            gapComposer.updateRememberedValue(objRememberedValue2);
        }
        Stack.LaunchedEffect(gapComposer, mutableInteractionSourceImpl, (Function2) objRememberedValue2);
        return mutableState;
    }

    public static void composable$default(NavGraphBuilder navGraphBuilder, String str, List list, StatsScreenKt$$ExternalSyntheticLambda6 statsScreenKt$$ExternalSyntheticLambda6, StatsScreenKt$$ExternalSyntheticLambda6 statsScreenKt$$ExternalSyntheticLambda62, StatsScreenKt$$ExternalSyntheticLambda6 statsScreenKt$$ExternalSyntheticLambda63, StatsScreenKt$$ExternalSyntheticLambda6 statsScreenKt$$ExternalSyntheticLambda64, ComposableLambdaImpl composableLambdaImpl, int i) {
        if ((i & 2) != 0) {
            list = EmptyList.INSTANCE;
        }
        if ((i & 8) != 0) {
            statsScreenKt$$ExternalSyntheticLambda6 = null;
        }
        if ((i & 16) != 0) {
            statsScreenKt$$ExternalSyntheticLambda62 = null;
        }
        if ((i & 32) != 0) {
            statsScreenKt$$ExternalSyntheticLambda63 = statsScreenKt$$ExternalSyntheticLambda6;
        }
        if ((i & 64) != 0) {
            statsScreenKt$$ExternalSyntheticLambda64 = statsScreenKt$$ExternalSyntheticLambda62;
        }
        NavigatorProvider navigatorProvider = navGraphBuilder.provider;
        navigatorProvider.getClass();
        ComposeNavigatorDestinationBuilder composeNavigatorDestinationBuilder = new ComposeNavigatorDestinationBuilder((ComposeNavigator) navigatorProvider.getNavigator(UtilsKt.getNameForNavigator$navigation_common_release(ComposeNavigator.class)), str, composableLambdaImpl);
        for (NamedNavArgument namedNavArgument : list) {
            composeNavigatorDestinationBuilder.arguments.put(namedNavArgument.name, namedNavArgument.argument);
        }
        composeNavigatorDestinationBuilder.enterTransition = statsScreenKt$$ExternalSyntheticLambda6;
        composeNavigatorDestinationBuilder.exitTransition = statsScreenKt$$ExternalSyntheticLambda62;
        composeNavigatorDestinationBuilder.popEnterTransition = statsScreenKt$$ExternalSyntheticLambda63;
        composeNavigatorDestinationBuilder.popExitTransition = statsScreenKt$$ExternalSyntheticLambda64;
        navGraphBuilder.destinations.add(composeNavigatorDestinationBuilder.build());
    }

    /* renamed from: computeDstSize-sEdh43o, reason: not valid java name */
    public static final long m863computeDstSizesEdh43o(int i, int i2, Size size, Scale scale, Size size2) {
        int i3;
        int i4;
        if (!Intrinsics.areEqual(size, Size.ORIGINAL)) {
            i = toPx(size.width, scale);
            i2 = toPx(size.height, scale);
        }
        Dimension dimension = size2.width;
        Dimension dimension2 = size2.height;
        if ((dimension instanceof Dimension.Pixels) && i != Integer.MIN_VALUE && i != Integer.MAX_VALUE && i > (i4 = ((Dimension.Pixels) dimension).px)) {
            i = i4;
        }
        if ((dimension2 instanceof Dimension.Pixels) && i2 != Integer.MIN_VALUE && i2 != Integer.MAX_VALUE && i2 > (i3 = ((Dimension.Pixels) dimension2).px)) {
            i2 = i3;
        }
        return (i2 & 4294967295L) | (i << 32);
    }

    public static final double computeSizeMultiplier(int i, int i2, int i3, int i4, Scale scale, Size size) {
        double dMax;
        double d = i;
        double d2 = i3 / d;
        double d3 = i2;
        double d4 = i4 / d3;
        int iOrdinal = scale.ordinal();
        if (iOrdinal == 0) {
            dMax = Math.max(d2, d4);
        } else {
            if (iOrdinal != 1) {
                PathKt$$ExternalSyntheticBUOutline0.m$1();
                return 0.0d;
            }
            dMax = Math.min(d2, d4);
        }
        if (size.width instanceof Dimension.Pixels) {
            double d5 = ((Dimension.Pixels) r9).px / d;
            if (dMax > d5) {
                dMax = d5;
            }
        }
        if (size.height instanceof Dimension.Pixels) {
            double d6 = ((Dimension.Pixels) r9).px / d3;
            if (dMax > d6) {
                return d6;
            }
        }
        return dMax;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m864constructorimpl(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final FontFamilyResolverImpl createFontFamilyResolver(Context context) {
        return new FontFamilyResolverImpl(new NavContext(context, (byte) 1), new AndroidFontResolveInterceptor(Build.VERSION.SDK_INT >= 31 ? FontWeightAdjustmentHelperApi31.INSTANCE.fontWeightAdjustment(context) : 0));
    }

    public static final boolean defaultValueEqualsCommon(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    int i4 = i3 + 1;
                    if (i3 == 0 && cCharAt != '(') {
                        break;
                    }
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt == ')' && i2 - 1 == 0 && i3 != str.length() - 1) {
                        break;
                    }
                    i++;
                    i3 = i4;
                } else if (i2 == 0) {
                    return Intrinsics.areEqual(StringsKt.trim(str.substring(1, str.length() - 1)).toString(), str2);
                }
            }
        }
        return false;
    }

    public static boolean dispatchKeyEvent(KeyEventDispatcher$Component keyEventDispatcher$Component, View view, Window.Callback callback, KeyEvent keyEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue = false;
        if (keyEventDispatcher$Component != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                return keyEventDispatcher$Component.superDispatchKeyEvent(keyEvent);
            }
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window = activity.getWindow();
                if (window.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!sActionBarFieldsFetched) {
                            try {
                                sActionBarOnMenuKeyMethod = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            sActionBarFieldsFetched = true;
                        }
                        Method method = sActionBarOnMenuKeyMethod;
                        if (method != null) {
                            try {
                                Object objInvoke = method.invoke(actionBar, keyEvent);
                                if (objInvoke != null) {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        }
                        if (zBooleanValue) {
                            return true;
                        }
                    }
                }
                if (window.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window.getDecorView();
                if (ViewCompat.dispatchUnhandledKeyEventBeforeCallback(decorView, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
            }
            if (callback instanceof Dialog) {
                Dialog dialog = (Dialog) callback;
                if (!sDialogFieldsFetched) {
                    try {
                        Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                        sDialogKeyListenerField = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException unused3) {
                    }
                    sDialogFieldsFetched = true;
                }
                Field field = sDialogKeyListenerField;
                if (field != null) {
                    try {
                        onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                    } catch (IllegalAccessException unused4) {
                    }
                } else {
                    onKeyListener = null;
                }
                if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                    return true;
                }
                Window window2 = dialog.getWindow();
                if (window2.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView2 = window2.getDecorView();
                if (ViewCompat.dispatchUnhandledKeyEventBeforeCallback(decorView2, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
            }
            if ((view != null && ViewCompat.dispatchUnhandledKeyEventBeforeCallback(view, keyEvent)) || keyEventDispatcher$Component.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: drawArrow-uDrxG_w, reason: not valid java name */
    public static final void m865drawArrowuDrxG_w(DrawScope drawScope, AndroidPath androidPath, Rect rect, long j, float f, FlingCalculator flingCalculator) {
        androidPath.reset();
        androidPath.moveTo(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
        float fMo81toPx0680j_4 = drawScope.mo81toPx0680j_4(10.0f);
        float f2 = flingCalculator.magicPhysicalCoefficient;
        androidPath.lineTo((fMo81toPx0680j_4 * f2) / 2.0f, drawScope.mo81toPx0680j_4(5.0f) * f2);
        androidPath.lineTo(drawScope.mo81toPx0680j_4(10.0f) * f2, CropImageView.DEFAULT_ASPECT_RATIO);
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (rect.m443getCenterF1C5BW0() >> 32)) + (Math.min(rect.right - rect.left, rect.bottom - rect.top) / 2.0f)) - ((drawScope.mo81toPx0680j_4(10.0f) * f2) / 2.0f);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (rect.m443getCenterF1C5BW0() & 4294967295L)) - drawScope.mo81toPx0680j_4(2.5f);
        androidPath.m472translatek4lQ0M((Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L));
        float fMo81toPx0680j_42 = flingCalculator.friction - drawScope.mo81toPx0680j_4(2.5f);
        long jMo555getCenterF1C5BW0 = drawScope.mo555getCenterF1C5BW0();
        EmojiProcessor drawContext = drawScope.getDrawContext();
        long jM831getSizeNHjbRc = drawContext.m831getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            ((DrawResult) drawContext.mSpanFactory).m402rotateUv8p0NA(jMo555getCenterF1C5BW0, fMo81toPx0680j_42);
            DrawScope.m548drawPathLG529CI$default(drawScope, androidPath, j, f, new Stroke(drawScope.mo81toPx0680j_4(2.5f), CropImageView.DEFAULT_ASPECT_RATIO, 0, 0, 30), 48);
        } finally {
            IntIntPair$$ExternalSyntheticOutline0.m(drawContext, jM831getSizeNHjbRc);
        }
    }

    public static final String formatString(Collection collection) {
        return !collection.isEmpty() ? SequencesKt.joinToString$default(new TransformingSequence(new LinesSequence((byte) 5, CollectionsKt.joinToString$default(collection, ",\n", "\n", "\n", null, 56)), new StringsKt__IndentKt$$ExternalSyntheticLambda0("    ", (byte) 0)), "\n").concat("},") : " }";
    }

    /* renamed from: getCenter-ozmzZPI, reason: not valid java name */
    public static final long m866getCenterozmzZPI(long j) {
        return (((j << 32) >> 33) & 4294967295L) | ((j >> 33) << 32);
    }

    public static float getDistance(EdgeEffect edgeEffect) {
        return Build.VERSION.SDK_INT >= 31 ? EdgeEffectCompat$Api31Impl.getDistance(edgeEffect) : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public static Drawable getDrawable(Context context, int i) {
        return ResourceManagerInternal.get().getDrawable(context, i);
    }

    public static long getSignificand(double d) {
        UtilsKt.checkArgument("not a normal value", isFinite(d));
        int exponent = Math.getExponent(d);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    public static final boolean isAutofillable(SemanticsConfiguration semanticsConfiguration) {
        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.ContentDataType;
        MutableScatterMap mutableScatterMap = semanticsConfiguration.props;
        Object obj = mutableScatterMap.get(semanticsPropertyKey);
        if (obj == null) {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, ContentDataType$Companion.None)) {
            return false;
        }
        return mutableScatterMap.contains(SemanticsActions.OnAutofillText) || mutableScatterMap.contains(SemanticsActions.OnFillData);
    }

    public static boolean isFinite(double d) {
        return Math.getExponent(d) <= 1023;
    }

    public static final String joinToStringEndWithIndent(Collection collection) {
        return SequencesKt.joinToString$default(new TransformingSequence(new LinesSequence((byte) 5, CollectionsKt.joinToString$default(collection, ",", null, null, null, 62)), new StringsKt__IndentKt$$ExternalSyntheticLambda0("    ", (byte) 0)), "\n").concat(SequencesKt.joinToString$default(new TransformingSequence(new LinesSequence((byte) 5, " }"), new StringsKt__IndentKt$$ExternalSyntheticLambda0("    ", (byte) 0)), "\n"));
    }

    public static final String joinToStringMiddleWithIndent(Collection collection) {
        return SequencesKt.joinToString$default(new TransformingSequence(new LinesSequence((byte) 5, CollectionsKt.joinToString$default(collection, ",", null, null, null, 62)), new StringsKt__IndentKt$$ExternalSyntheticLambda0("    ", (byte) 0)), "\n").concat(SequencesKt.joinToString$default(new TransformingSequence(new LinesSequence((byte) 5, "},"), new StringsKt__IndentKt$$ExternalSyntheticLambda0("    ", (byte) 0)), "\n"));
    }

    /* renamed from: lerp-Wko1d7g, reason: not valid java name */
    public static final long m867lerpWko1d7g(long j, long j2, float f) {
        float fLerp = LifecyclesKt.lerp(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), f);
        float fLerp2 = LifecyclesKt.lerp(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f);
        return (Float.floatToRawIntBits(fLerp) << 32) | (Float.floatToRawIntBits(fLerp2) & 4294967295L);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final NamedNavArgument navArgument(String str, Function1 function1) {
        NavArgumentBuilder navArgumentBuilder = new NavArgumentBuilder();
        function1.invoke(navArgumentBuilder);
        ConnectionSpec.Builder builder = navArgumentBuilder.builder;
        NavType navType = (NavType) builder.cipherSuites;
        if (navType == null) {
            Object obj = (Boolean) builder.tlsVersions;
            NavType parcelableType = obj instanceof int[] ? NavType.IntArrayType : obj instanceof long[] ? NavType.LongArrayType : obj instanceof float[] ? NavType.FloatArrayType : obj != null ? NavType.BoolType : obj instanceof boolean[] ? NavType.BoolArrayType : obj == null ? NavType.StringType : null;
            if (parcelableType != null) {
                navType = parcelableType;
            } else if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                navType = NavType.StringArrayType;
            } else {
                obj.getClass();
                if (obj.getClass().isArray()) {
                    Class<?> componentType = obj.getClass().getComponentType();
                    componentType.getClass();
                    if (Parcelable.class.isAssignableFrom(componentType)) {
                        Class<?> componentType2 = obj.getClass().getComponentType();
                        componentType2.getClass();
                        parcelableType = new NavType.ParcelableArrayType(componentType2);
                    } else if (obj.getClass().isArray()) {
                        Class<?> componentType3 = obj.getClass().getComponentType();
                        componentType3.getClass();
                        if (Serializable.class.isAssignableFrom(componentType3)) {
                            Class<?> componentType4 = obj.getClass().getComponentType();
                            componentType4.getClass();
                            parcelableType = new NavType.SerializableArrayType(componentType4);
                        } else {
                            parcelableType = obj instanceof Parcelable ? new NavType.ParcelableType(obj.getClass()) : new NavType.SerializableType(obj.getClass());
                        }
                    }
                    navType = parcelableType;
                }
            }
        }
        return new NamedNavArgument(str, new NavArgument(navType, builder.tls, (Boolean) builder.tlsVersions, builder.supportsTlsExtensions));
    }

    public static float onPullDistance(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return EdgeEffectCompat$Api31Impl.onPullDistance(edgeEffect, f, f2);
        }
        edgeEffect.onPull(f, f2);
        return f;
    }

    public static final PullToRefreshStateImpl rememberPullToRefreshState(Composer composer) {
        Object[] objArr = new Object[0];
        GapComposer gapComposer = (GapComposer) composer;
        Object objRememberedValue = gapComposer.rememberedValue();
        if (objRememberedValue == Composer.Companion.Empty) {
            objRememberedValue = new TextKt$$ExternalSyntheticLambda3((byte) 10);
            gapComposer.updateRememberedValue(objRememberedValue);
        }
        return (PullToRefreshStateImpl) SaverKt.m393rememberSaveable(objArr, (Saver) PullToRefreshStateImpl.Saver, (Function0) objRememberedValue, (Composer) gapComposer, 384);
    }

    /* renamed from: resolveLineHeightInPx-o2QH7mI, reason: not valid java name */
    public static final float m869resolveLineHeightInPxo2QH7mI(long j, float f, Density density) {
        float fM814getValueimpl;
        long jM813getTypeUIouoOA = TextUnit.m813getTypeUIouoOA(j);
        if (TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA, 4294967296L)) {
            if (density.getFontScale() <= 1.05d) {
                return density.mo80toPxR2X_6o(j);
            }
            fM814getValueimpl = TextUnit.m814getValueimpl(j) / TextUnit.m814getValueimpl(density.mo84toSpkPz2Gy4(f));
        } else {
            if (!TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA, 8589934592L)) {
                return Float.NaN;
            }
            fM814getValueimpl = TextUnit.m814getValueimpl(j);
        }
        return fM814getValueimpl * f;
    }

    public static TtmlStyle resolveStyle(TtmlStyle ttmlStyle, String[] strArr, Map map) {
        int i = 0;
        if (ttmlStyle == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (TtmlStyle) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                TtmlStyle ttmlStyle2 = new TtmlStyle();
                int length = strArr.length;
                while (i < length) {
                    ttmlStyle2.chain((TtmlStyle) map.get(strArr[i]));
                    i++;
                }
                return ttmlStyle2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                ttmlStyle.chain((TtmlStyle) map.get(strArr[0]));
                return ttmlStyle;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    ttmlStyle.chain((TtmlStyle) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return ttmlStyle;
    }

    /* renamed from: roundToIntSize-uvyYCjk, reason: not valid java name */
    public static final long m870roundToIntSizeuvyYCjk(long j) {
        return (Math.round(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (Math.round(Float.intBitsToFloat((int) (j >> 32))) << 32);
    }

    /* renamed from: setColor-RPmYEkk, reason: not valid java name */
    public static final void m871setColorRPmYEkk(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(ColorKt.m498toArgb8_81llA(j)), i, i2, 33);
        }
    }

    /* renamed from: setFontSize-KmRG4DE, reason: not valid java name */
    public static final void m872setFontSizeKmRG4DE(Spannable spannable, long j, Density density, int i, int i2) {
        long jM813getTypeUIouoOA = TextUnit.m813getTypeUIouoOA(j);
        if (TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(MathKt.roundToInt(density.mo80toPxR2X_6o(j)), false), i, i2, 33);
        } else if (TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(TextUnit.m814getValueimpl(j)), i, i2, 33);
        }
    }

    public static final void setLocaleList(Spannable spannable, LocaleList localeList, int i, int i2) {
        if (localeList != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(localeList, 10));
            Iterator it = localeList.localeList.iterator();
            while (it.hasNext()) {
                arrayList.add(((Locale) it.next()).platformLocale);
            }
            java.util.Locale[] localeArr = (java.util.Locale[]) arrayList.toArray(new java.util.Locale[0]);
            spannable.setSpan(new LocaleSpan(new android.os.LocaleList((java.util.Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i, i2, 33);
        }
    }

    /* renamed from: setObject-sGr0YRc, reason: not valid java name */
    public static final void m873setObjectsGr0YRc(Operations operations, int i, Object obj) {
        operations.objectArgs[(operations.objectArgsSize - operations.opCodes[operations.opCodesSize - 1].objects) + i] = obj;
    }

    /* renamed from: setObjects-EsEZvaA, reason: not valid java name */
    public static final void m874setObjectsEsEZvaA(Operations operations, int i, Object obj, int i2, Object obj2) {
        int i3 = operations.objectArgsSize - operations.opCodes[operations.opCodesSize - 1].objects;
        Object[] objArr = operations.objectArgs;
        objArr[i + i3] = obj;
        objArr[i3 + i2] = obj2;
    }

    /* renamed from: toIntSize-uvyYCjk, reason: not valid java name */
    public static final long m875toIntSizeuvyYCjk(long j) {
        return (((int) Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (((int) Float.intBitsToFloat((int) (j >> 32))) << 32);
    }

    public static int toPx(Dimension dimension, Scale scale) {
        if (dimension instanceof Dimension.Pixels) {
            return ((Dimension.Pixels) dimension).px;
        }
        int iOrdinal = scale.ordinal();
        if (iOrdinal == 0) {
            return Integer.MIN_VALUE;
        }
        if (iOrdinal == 1) {
            return Integer.MAX_VALUE;
        }
        PathKt$$ExternalSyntheticBUOutline0.m$1();
        return 0;
    }

    /* renamed from: toSize-ozmzZPI, reason: not valid java name */
    public static final long m876toSizeozmzZPI(long j) {
        return (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m877toStringimpl(long j) {
        return "InlineDensity(density=" + Float.intBitsToFloat((int) (j >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j & 4294967295L)) + ")";
    }

    public static final Rect visibleBounds(LayoutCoordinates layoutCoordinates) {
        Rect rectBoundsInWindow = RulerKt.boundsInWindow(layoutCoordinates, true);
        long jMo612windowToLocalMKHz9U = layoutCoordinates.mo612windowToLocalMKHz9U(rectBoundsInWindow.m445getTopLeftF1C5BW0());
        float f = rectBoundsInWindow.right;
        float f2 = rectBoundsInWindow.bottom;
        return IntMath.m895Rect0a9Yr6o(jMo612windowToLocalMKHz9U, layoutCoordinates.mo612windowToLocalMKHz9U((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L)));
    }

    public abstract void bind(SQLiteStatement sQLiteStatement, Object obj);

    public abstract Typeface createFromFontFamilyFilesResourceEntry(Context context, FontResourcesParserCompat$FontFamilyFilesResourceEntry fontResourcesParserCompat$FontFamilyFilesResourceEntry, Resources resources, int i);

    public abstract Typeface createFromFontInfo(Context context, FontsContractCompat$FontInfo[] fontsContractCompat$FontInfoArr, int i);

    public Typeface createFromFontInfoWithFallback(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public abstract Typeface createFromResourcesFontFile(Context context, Resources resources, int i, String str);

    public abstract String createQuery();

    public void insert(SQLiteConnection sQLiteConnection, Object obj) throws Exception {
        sQLiteConnection.getClass();
        if (obj == null) {
            return;
        }
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(createQuery());
        try {
            bind(sQLiteStatementPrepare, obj);
            sQLiteStatementPrepare.step();
            StringsKt__IndentKt.closeFinally(sQLiteStatementPrepare, null);
        } finally {
        }
    }

    public long insertAndReturnId(SQLiteConnection sQLiteConnection, Object obj) throws Exception {
        if (obj == null) {
            return -1L;
        }
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(createQuery());
        try {
            bind(sQLiteStatementPrepare, obj);
            sQLiteStatementPrepare.step();
            StringsKt__IndentKt.closeFinally(sQLiteStatementPrepare, null);
            if (MathKt.getTotalChangedRows(sQLiteConnection) == 0) {
                return -1L;
            }
            sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT last_insert_rowid()");
            try {
                sQLiteStatementPrepare.step();
                long j = sQLiteStatementPrepare.getLong(0);
                StringsKt__IndentKt.closeFinally(sQLiteStatementPrepare, null);
                return j;
            } finally {
            }
        } finally {
        }
    }

    public abstract void onFailed(Throwable th);

    public abstract void onLoaded(Dispatcher dispatcher);
}
