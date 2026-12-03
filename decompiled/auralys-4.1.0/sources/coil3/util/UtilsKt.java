package coil3.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.Trace;
import android.util.Size;
import android.util.SizeF;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.compose.BackHandlerInfo;
import androidx.activity.compose.BackHandlerKt$$ExternalSyntheticLambda2;
import androidx.activity.compose.BackHandlerKt$$ExternalSyntheticLambda3;
import androidx.activity.compose.ComposeBackHandler;
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner;
import androidx.activity.compose.internal.BackHandlerDispatcherCompat;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.collection.IntListKt;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableObjectList;
import androidx.collection.internal.Lock;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.ScrollState$$ExternalSyntheticLambda0;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.Arrangement$Horizontal;
import androidx.compose.foundation.layout.Arrangement$Vertical;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.OffsetKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.LazyListMeasureKt$$ExternalSyntheticLambda2;
import androidx.compose.foundation.lazy.LazyListScrollPosition;
import androidx.compose.foundation.lazy.grid.DefaultLazyGridCacheWindow;
import androidx.compose.foundation.lazy.grid.GridSlotCache;
import androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsState;
import androidx.compose.foundation.lazy.grid.LazyGridCacheWindowPrefetchStrategy;
import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazySemanticsKt$rememberLazyGridSemanticState$1$1;
import androidx.compose.foundation.lazy.layout.CacheWindowLogic;
import androidx.compose.foundation.lazy.layout.CachedItem;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScopeImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.StickyHeaderBringIntoViewSpec;
import androidx.compose.foundation.lazy.layout.StickyItemsPlacement$Companion;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerState$scrollToPage$2;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.selection.CrossStatus;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionAdjustment$Companion;
import androidx.compose.material3.SliderKt$$ExternalSyntheticLambda8;
import androidx.compose.material3.carousel.Keyline;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda6;
import androidx.compose.runtime.RememberObserverHolder;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.composer.gapbuffer.GapAnchor;
import androidx.compose.runtime.composer.gapbuffer.SlotReader;
import androidx.compose.runtime.composer.gapbuffer.SlotTableKt;
import androidx.compose.runtime.composer.gapbuffer.SlotWriter;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.tooling.ReaderTraceBuilder;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.input.pointer.HistoricalChange;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.util.DataPointAtTime;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTracker1D;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.GapBuffer;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.concurrent.futures.AbstractResolvableFuture;
import androidx.core.provider.RequestExecutor$ReplyRunnable;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.emoji2.text.EmojiProcessor;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider$Factory;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.session.MediaLibrarySessionImpl;
import androidx.media3.session.MediaSessionImpl$1;
import androidx.navigation.Navigator;
import androidx.navigation.NavigatorProvider;
import androidx.navigationevent.NavigationEventDispatcher;
import androidx.navigationevent.NavigationEventDispatcherOwner;
import androidx.navigationevent.compose.LocalNavigationEventDispatcherOwner;
import androidx.palette.graphics.ColorCutQuantizer;
import androidx.room.RoomDatabase;
import androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1;
import androidx.room.RoomExternalOperationElement;
import androidx.room.TransactionElement;
import androidx.room.TransactionExecutor;
import androidx.room.util.ForeignKeyWithSequence;
import androidx.room.util.TableInfo;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import coil3.Image;
import coil3.memory.RealStrongMemoryCache;
import coil3.network.SourceResponseBody;
import coil3.network.internal.UtilsKt$readBuffer$1;
import coil3.request.ErrorResult;
import coil3.request.ImageRequest;
import coil3.request.NullRequestDataException;
import coil3.util.UtilsKt;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda29;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.metrolist.music.playback.DownloadUtil;
import com.metrolist.music.ui.player.ThumbnailKt$$ExternalSyntheticLambda3;
import com.metrolist.music.ui.screens.HomeScreenKt$$ExternalSyntheticLambda57;
import com.metrolist.music.utils.DataStoreKt$dataStore$2$2;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.http.ContentDisposition;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.utils.io.ByteChannelKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty0;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Dispatcher;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.http.StatusLine;
import okio.Buffer;
import okio.Okio__OkioKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class UtilsKt {
    public static final void BackHandler(boolean z, Function0 function0, Composer composer, int i, int i2) {
        boolean z2;
        int i3;
        boolean z3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-361453782);
        int i4 = i2 & 1;
        byte b = 2;
        if (i4 != 0) {
            i3 = i | 6;
            z2 = z;
        } else if ((i & 6) == 0) {
            z2 = z;
            i3 = i | (gapComposer.changed(z2) ? 4 : 2);
        } else {
            z2 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer.changedInstance(function0) ? 32 : 16;
        }
        byte b2 = 0;
        byte b3 = 1;
        if (gapComposer.shouldExecute(i3 & 1, (i3 & 19) != 18)) {
            boolean z4 = i4 != 0 ? true : z2;
            Object current = LocalNavigationEventDispatcherOwner.getCurrent(gapComposer);
            if (current == null) {
                gapComposer.startReplaceGroup(535274673);
                current = LocalOnBackPressedDispatcherOwner.getCurrent(gapComposer);
            } else {
                gapComposer.startReplaceGroup(535271790);
            }
            gapComposer.end(false);
            if (current == null) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            boolean zChanged = gapComposer.changed(current);
            Object objRememberedValue = gapComposer.rememberedValue();
            Object obj = Composer.Companion.Empty;
            if (zChanged || objRememberedValue == obj) {
                NavigationEventDispatcherOwner navigationEventDispatcherOwner = current instanceof NavigationEventDispatcherOwner ? (NavigationEventDispatcherOwner) current : null;
                NavigationEventDispatcher navigationEventDispatcher = navigationEventDispatcherOwner != null ? navigationEventDispatcherOwner.getNavigationEventDispatcher() : null;
                OnBackPressedDispatcherOwner onBackPressedDispatcherOwner = current instanceof OnBackPressedDispatcherOwner ? (OnBackPressedDispatcherOwner) current : null;
                objRememberedValue = new BackHandlerDispatcherCompat(navigationEventDispatcher, onBackPressedDispatcherOwner != null ? onBackPressedDispatcherOwner.getOnBackPressedDispatcher() : null);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            Object obj2 = (BackHandlerDispatcherCompat) objRememberedValue;
            long j = gapComposer.compositeKeyHashCode;
            boolean zChanged2 = gapComposer.changed(obj2) | gapComposer.changed(j);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            Object obj3 = objRememberedValue2;
            if (zChanged2 || objRememberedValue2 == obj) {
                ComposeBackHandler composeBackHandler = new ComposeBackHandler(new BackHandlerInfo(j, current));
                composeBackHandler.currentOnBackCompleted = new ScrollKt$$ExternalSyntheticLambda0(b);
                gapComposer.updateRememberedValue(composeBackHandler);
                obj3 = composeBackHandler;
            }
            Object obj4 = (ComposeBackHandler) obj3;
            gapComposer.startReplaceGroup(-585307852);
            boolean zChangedInstance = gapComposer.changedInstance(obj4) | ((i3 & 112) == 32);
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == obj) {
                objRememberedValue3 = new Recomposer$$ExternalSyntheticLambda6(obj4, function0, b3);
                gapComposer.updateRememberedValue(objRememberedValue3);
            }
            Stack.SideEffect((Function0) objRememberedValue3, gapComposer);
            Boolean boolValueOf = Boolean.valueOf(z4);
            int i5 = i3 & 14;
            boolean zChangedInstance2 = (i5 == 4) | gapComposer.changedInstance(obj4);
            Object objRememberedValue4 = gapComposer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue4 == obj) {
                objRememberedValue4 = new SliderKt$$ExternalSyntheticLambda8(obj4, z4, b3);
                gapComposer.updateRememberedValue(objRememberedValue4);
            }
            LifecyclesKt.LifecycleStartEffect(boolValueOf, obj4, null, (Function1) objRememberedValue4, gapComposer, i5);
            boolean zChangedInstance3 = gapComposer.changedInstance(obj2) | gapComposer.changedInstance(obj4);
            Object objRememberedValue5 = gapComposer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue5 == obj) {
                objRememberedValue5 = new BackHandlerKt$$ExternalSyntheticLambda2(obj2, obj4, b2);
                gapComposer.updateRememberedValue(objRememberedValue5);
            }
            Stack.DisposableEffect(obj2, obj4, (Function1) objRememberedValue5, gapComposer);
            gapComposer.end(false);
            z3 = z4;
        } else {
            gapComposer.skipToGroupEnd();
            z3 = z2;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new BackHandlerKt$$ExternalSyntheticLambda3(z3, function0, i, i2, (byte) 0);
        }
    }

    /* renamed from: DpSize-YgX7TsA, reason: not valid java name */
    public static final long m890DpSizeYgX7TsA(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final ErrorResult ErrorResult(ImageRequest imageRequest, Throwable th) {
        Image image;
        if (th instanceof NullRequestDataException) {
            Function1 function1 = imageRequest.fallbackFactory;
            ImageRequest.Defaults defaults = imageRequest.defaults;
            image = (Image) function1.invoke(imageRequest);
            if (image == null) {
                image = (Image) defaults.fallbackFactory.invoke(imageRequest);
            }
            if (image == null && (image = (Image) imageRequest.errorFactory.invoke(imageRequest)) == null) {
                image = (Image) defaults.errorFactory.invoke(imageRequest);
            }
        } else {
            image = (Image) imageRequest.errorFactory.invoke(imageRequest);
            if (image == null) {
                image = (Image) imageRequest.defaults.errorFactory.invoke(imageRequest);
            }
        }
        return new ErrorResult(image, imageRequest, th);
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x02fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LazyGrid(Modifier modifier, final LazyGridState lazyGridState, final GridSlotCache gridSlotCache, final PaddingValues paddingValues, final boolean z, final FlingBehavior flingBehavior, final boolean z2, final AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, final Arrangement$Vertical arrangement$Vertical, final Arrangement$Horizontal arrangement$Horizontal, final LazyLayoutCacheWindow lazyLayoutCacheWindow, final Function1 function1, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        Modifier modifier2;
        boolean z3;
        GapComposer gapComposer;
        int i5;
        Object obj;
        final LazyGridState lazyGridState2;
        NeverEqualPolicy neverEqualPolicy;
        GapComposer gapComposer2;
        int i6;
        KProperty0 kProperty0;
        byte b;
        Modifier modifierLazyLayoutBeyondBoundsModifier;
        GapComposer gapComposer3 = (GapComposer) composer;
        gapComposer3.startRestartGroup(-225647110);
        if ((i & 6) == 0) {
            i3 = (gapComposer3.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer3.changed(lazyGridState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? gapComposer3.changed(gridSlotCache) : gapComposer3.changedInstance(gridSlotCache) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gapComposer3.changed(paddingValues) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gapComposer3.changed(false) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= gapComposer3.changed(z) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= gapComposer3.changed(flingBehavior) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= gapComposer3.changed(z2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= gapComposer3.changed(androidEdgeEffectOverscrollEffect) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= gapComposer3.changed(arrangement$Vertical) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
        }
        int i7 = i3;
        if ((i2 & 6) == 0) {
            i4 = (gapComposer3.changed(arrangement$Horizontal) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gapComposer3.changed(lazyLayoutCacheWindow) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gapComposer3.changedInstance(function1) ? 256 : 128;
        }
        if (gapComposer3.shouldExecute(i7 & 1, ((i7 & 306783379) == 306783378 && (i4 & 147) == 146) ? false : true)) {
            gapComposer3.startDefaults();
            if ((i & 1) != 0 && !gapComposer3.getDefaultsInvalid()) {
                gapComposer3.skipToGroupEnd();
            }
            gapComposer3.endDefaults();
            int i8 = i7 >> 3;
            int i9 = i8 & 14;
            int i10 = i9 | ((i4 >> 3) & 112);
            MutableState mutableStateRememberUpdatedState = Stack.rememberUpdatedState(function1, gapComposer3);
            byte b2 = 6;
            boolean z4 = (((i10 & 14) ^ 6) > 4 && gapComposer3.changed(lazyGridState)) || (i10 & 6) == 4;
            Object objRememberedValue = gapComposer3.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
            if (z4 || objRememberedValue == neverEqualPolicy2) {
                NeverEqualPolicy neverEqualPolicy3 = NeverEqualPolicy.INSTANCE$1;
                MainActivity$$ExternalSyntheticLambda29 mainActivity$$ExternalSyntheticLambda29 = new MainActivity$$ExternalSyntheticLambda29(mutableStateRememberUpdatedState, (byte) 2);
                EmojiProcessor emojiProcessor = SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel;
                objRememberedValue = new DataStoreKt$dataStore$2$2(new DerivedSnapshotState(new Recomposer$$ExternalSyntheticLambda6(new DerivedSnapshotState(mainActivity$$ExternalSyntheticLambda29, neverEqualPolicy3), lazyGridState, b2), neverEqualPolicy3), State.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 2);
                gapComposer3.updateRememberedValue(objRememberedValue);
            }
            final KProperty0 kProperty02 = (KProperty0) objRememberedValue;
            int i11 = i9 | ((i7 >> 9) & 112);
            boolean z5 = ((((i11 & 14) ^ 6) > 4 && gapComposer3.changed(lazyGridState)) || (i11 & 6) == 4) | ((((i11 & 112) ^ 48) > 32 && gapComposer3.changed(false)) || (i11 & 48) == 32);
            Object objRememberedValue2 = gapComposer3.rememberedValue();
            if (z5 || objRememberedValue2 == neverEqualPolicy2) {
                objRememberedValue2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.grid.LazySemanticsKt$rememberLazyGridSemanticState$1$1
                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final CollectionInfo collectionInfo() {
                        return new CollectionInfo(-1, -1);
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final int getContentPadding() {
                        LazyGridState lazyGridState3 = lazyGridState;
                        return (-lazyGridState3.getLayoutInfo().viewportStartOffset) + lazyGridState3.getLayoutInfo().afterContentPadding;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final float getMaxScrollOffset() {
                        LazyGridState lazyGridState3 = lazyGridState;
                        int firstVisibleItemIndex = lazyGridState3.getFirstVisibleItemIndex();
                        int firstVisibleItemScrollOffset = lazyGridState3.getFirstVisibleItemScrollOffset();
                        return lazyGridState3.getCanScrollForward() ? (firstVisibleItemIndex * CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION) + firstVisibleItemScrollOffset + 100.0f : (firstVisibleItemIndex * CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION) + firstVisibleItemScrollOffset;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final float getScrollOffset() {
                        int firstVisibleItemIndex = lazyGridState.getFirstVisibleItemIndex();
                        return (firstVisibleItemIndex * CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION) + r1.getFirstVisibleItemScrollOffset();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final int getViewport() {
                        LazyGridState lazyGridState3 = lazyGridState;
                        return (int) (lazyGridState3.getLayoutInfo().orientation == Orientation.Vertical ? lazyGridState3.getLayoutInfo().m168getViewportSizeYbymL2g() & 4294967295L : lazyGridState3.getLayoutInfo().m168getViewportSizeYbymL2g() >> 32);
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final Object scrollToItem(int i12, PagerState$scrollToPage$2 pagerState$scrollToPage$2) {
                        Object objScrollToItem$default = LazyGridState.scrollToItem$default(lazyGridState, i12, pagerState$scrollToPage$2);
                        return objScrollToItem$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objScrollToItem$default : Unit.INSTANCE;
                    }
                };
                gapComposer3.updateRememberedValue(objRememberedValue2);
            }
            LazySemanticsKt$rememberLazyGridSemanticState$1$1 lazySemanticsKt$rememberLazyGridSemanticState$1$1 = (LazySemanticsKt$rememberLazyGridSemanticState$1$1) objRememberedValue2;
            Object objRememberedValue3 = gapComposer3.rememberedValue();
            if (objRememberedValue3 == neverEqualPolicy2) {
                objRememberedValue3 = Stack.createCompositionCoroutineScope(gapComposer3);
                gapComposer3.updateRememberedValue(objRememberedValue3);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue3;
            final GraphicsContext graphicsContext = (GraphicsContext) gapComposer3.consume(CompositionLocalsKt.LocalGraphicsContext);
            boolean zBooleanValue = ((Boolean) gapComposer3.consume(CompositionLocalsKt.LocalProvidableScrollCaptureInProgress)).booleanValue();
            int i12 = i7 & 112;
            boolean z6 = (i12 == 32) | ((i4 & 112) == 32);
            Object objRememberedValue4 = gapComposer3.rememberedValue();
            if (z6 || objRememberedValue4 == neverEqualPolicy2) {
                lazyGridState.getClass();
                if (!(lazyLayoutCacheWindow instanceof DefaultLazyGridCacheWindow) && lazyLayoutCacheWindow == null) {
                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                    return;
                } else {
                    LazyGridCacheWindowPrefetchStrategy lazyGridCacheWindowPrefetchStrategy = new LazyGridCacheWindowPrefetchStrategy(lazyLayoutCacheWindow);
                    objRememberedValue4 = lazyGridCacheWindowPrefetchStrategy;
                    gapComposer3.updateRememberedValue(objRememberedValue4);
                }
            }
            final LazyGridCacheWindowPrefetchStrategy lazyGridCacheWindowPrefetchStrategy2 = (LazyGridCacheWindowPrefetchStrategy) objRememberedValue4;
            boolean zChanged = (i12 == 32) | gapComposer3.changed(lazyGridCacheWindowPrefetchStrategy2);
            Object objRememberedValue5 = gapComposer3.rememberedValue();
            if (zChanged || objRememberedValue5 == neverEqualPolicy2) {
                lazyGridState.getClass();
                lazyGridCacheWindowPrefetchStrategy2.getClass();
                i5 = i4;
                objRememberedValue5 = new LazyLayoutPrefetchState(new BackHandlerKt$$ExternalSyntheticLambda2(lazyGridCacheWindowPrefetchStrategy2, lazyGridState, (byte) 22));
                gapComposer3.updateRememberedValue(objRememberedValue5);
            } else {
                i5 = i4;
            }
            final LazyLayoutPrefetchState lazyLayoutPrefetchState = (LazyLayoutPrefetchState) objRememberedValue5;
            final CachedItem.NoKey noKey = !zBooleanValue ? StickyItemsPlacement$Companion.StickToTopPlacement : null;
            int i13 = (i7 & 524272) | ((i5 << 18) & 3670016) | ((i7 >> 6) & 29360128);
            boolean z7 = ((((i13 & 896) ^ 384) > 256 && gapComposer3.changed(gridSlotCache)) || (i13 & 384) == 256) | ((((i13 & 112) ^ 48) > 32 && gapComposer3.changed(lazyGridState)) || (i13 & 48) == 32) | ((((i13 & 7168) ^ 3072) > 2048 && gapComposer3.changed(paddingValues)) || (i13 & 3072) == 2048);
            if (((57344 & i13) ^ 24576) <= 16384 || !gapComposer3.changed(false)) {
                boolean z8 = (i13 & 24576) == 16384;
                boolean zChanged2 = ((((i13 & 29360128) ^ 12582912) > 8388608 && gapComposer3.changed(arrangement$Vertical)) || (i13 & 12582912) == 8388608) | z7 | z8 | ((((458752 & i13) ^ 196608) > 131072 && gapComposer3.changed(z)) || (i13 & 196608) == 131072) | ((((i13 & 3670016) ^ 1572864) > 1048576 && gapComposer3.changed(arrangement$Horizontal)) || (i13 & 1572864) == 1048576) | gapComposer3.changed(graphicsContext) | gapComposer3.changed(lazyLayoutPrefetchState) | gapComposer3.changed(lazyGridCacheWindowPrefetchStrategy2);
                Object objRememberedValue6 = gapComposer3.rememberedValue();
                if (zChanged2 || objRememberedValue6 == neverEqualPolicy2) {
                    lazyGridState2 = lazyGridState;
                    neverEqualPolicy = neverEqualPolicy2;
                    gapComposer2 = gapComposer3;
                    i6 = 32;
                    obj = new LazyLayoutMeasurePolicy() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1
                        /* JADX WARN: Removed duplicated region for block: B:145:0x03b7  */
                        /* JADX WARN: Removed duplicated region for block: B:185:0x0455  */
                        /* JADX WARN: Removed duplicated region for block: B:191:0x046a  */
                        /* JADX WARN: Removed duplicated region for block: B:196:0x047e  */
                        /* JADX WARN: Removed duplicated region for block: B:208:0x04c0  */
                        /* JADX WARN: Removed duplicated region for block: B:209:0x04c3  */
                        /* JADX WARN: Removed duplicated region for block: B:211:0x04c7 A[ADDED_TO_REGION] */
                        /* JADX WARN: Removed duplicated region for block: B:253:0x0582  */
                        /* JADX WARN: Removed duplicated region for block: B:256:0x058b  */
                        /* JADX WARN: Removed duplicated region for block: B:259:0x0596  */
                        /* JADX WARN: Removed duplicated region for block: B:283:0x060e  */
                        /* JADX WARN: Removed duplicated region for block: B:285:0x0612 A[ADDED_TO_REGION] */
                        /* JADX WARN: Removed duplicated region for block: B:288:0x0618  */
                        /* JADX WARN: Removed duplicated region for block: B:290:0x0623  */
                        /* JADX WARN: Removed duplicated region for block: B:298:0x0647  */
                        /* JADX WARN: Removed duplicated region for block: B:299:0x064f  */
                        /* JADX WARN: Removed duplicated region for block: B:301:0x0658  */
                        /* JADX WARN: Removed duplicated region for block: B:303:0x065e  */
                        /* JADX WARN: Removed duplicated region for block: B:307:0x066a  */
                        /* JADX WARN: Removed duplicated region for block: B:310:0x0672  */
                        /* JADX WARN: Removed duplicated region for block: B:311:0x0674  */
                        /* JADX WARN: Removed duplicated region for block: B:314:0x067b  */
                        /* JADX WARN: Removed duplicated region for block: B:315:0x067e  */
                        /* JADX WARN: Removed duplicated region for block: B:322:0x0691 A[LOOP:14: B:321:0x068f->B:322:0x0691, LOOP_END] */
                        /* JADX WARN: Removed duplicated region for block: B:325:0x06ad  */
                        /* JADX WARN: Removed duplicated region for block: B:357:0x073b  */
                        /* JADX WARN: Removed duplicated region for block: B:375:0x07e9  */
                        /* JADX WARN: Removed duplicated region for block: B:390:0x083a  */
                        /* JADX WARN: Removed duplicated region for block: B:394:0x086a A[ADDED_TO_REGION] */
                        /* JADX WARN: Removed duplicated region for block: B:397:0x086f  */
                        /* JADX WARN: Removed duplicated region for block: B:400:0x089c  */
                        /* JADX WARN: Removed duplicated region for block: B:401:0x089f  */
                        /* JADX WARN: Removed duplicated region for block: B:404:0x08a9 A[LOOP:19: B:403:0x08a7->B:404:0x08a9, LOOP_END] */
                        /* JADX WARN: Removed duplicated region for block: B:463:0x04bc A[EDGE_INSN: B:463:0x04bc->B:206:0x04bc BREAK  A[LOOP:6: B:194:0x047a->B:205:0x04b5], SYNTHETIC] */
                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy
                        /* renamed from: measure-0kLqBqw */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final MeasureResult mo159measure0kLqBqw(LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl, long j) {
                            LazyGridSlots lazyGridSlots;
                            float fMo112getSpacingD9Ej5fM;
                            StatusLine statusLine;
                            Function1 readObserver;
                            LazyGridItemProviderImpl lazyGridItemProviderImpl;
                            int lineIndexOfItem;
                            int firstVisibleItemScrollOffset;
                            LazyGridState lazyGridState3;
                            int i14;
                            int i15;
                            int i16;
                            int i17;
                            LazyGridMeasuredLine lazyGridMeasuredLine;
                            int i18;
                            LazyGridMeasuredLine lazyGridMeasuredLine2;
                            int i19;
                            int i20;
                            int i21;
                            int i22;
                            LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider;
                            List list;
                            List list2;
                            int i23;
                            float f;
                            List arrayList;
                            int i24;
                            List arrayList2;
                            int i25;
                            int size;
                            int i26;
                            LazyGridMeasuredLine lazyGridMeasuredLine3;
                            long j2;
                            int iM792constrainWidthK40F9xA;
                            boolean z9;
                            int size2;
                            int i27;
                            boolean z10;
                            ArrayList arrayList3;
                            int i28;
                            long j3;
                            int i29;
                            int i30;
                            LazyGridMeasuredLine lazyGridMeasuredLine4;
                            int iM791constrainHeightK40F9xA;
                            int size3;
                            int i31;
                            LazyGridMeasureResult lazyGridMeasureResult;
                            LazyGridKt$rememberLazyGridMeasurePolicy$1$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1;
                            SubcomposeMeasureScope subcomposeMeasureScope;
                            int[] iArr;
                            ArrayList arrayList4;
                            int i32;
                            int[] iArr2;
                            LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1;
                            LazyGridMeasuredItem lazyGridMeasuredItem;
                            int i33;
                            SubcomposeMeasureScope subcomposeMeasureScope2 = lazyLayoutMeasureScopeImpl.subcomposeMeasureScope;
                            LazyGridState lazyGridState4 = lazyGridState2;
                            lazyGridState4.measurementScopeInvalidator.getValue();
                            boolean z11 = lazyGridState4.hasLookaheadOccurred || subcomposeMeasureScope2.isLookingAhead();
                            Orientation orientation = Orientation.Horizontal;
                            Orientation orientation2 = Orientation.Vertical;
                            boolean z12 = z;
                            ImageKt.m44checkScrollableContainerConstraintsK40F9xA(j, z12 ? orientation2 : orientation);
                            PaddingValues paddingValues2 = paddingValues;
                            int iMo75roundToPx0680j_4 = z12 ? subcomposeMeasureScope2.mo75roundToPx0680j_4(paddingValues2.mo123calculateLeftPaddingu2uoSUM(subcomposeMeasureScope2.getLayoutDirection())) : subcomposeMeasureScope2.mo75roundToPx0680j_4(OffsetKt.calculateStartPadding(paddingValues2, subcomposeMeasureScope2.getLayoutDirection()));
                            int iMo75roundToPx0680j_42 = z12 ? subcomposeMeasureScope2.mo75roundToPx0680j_4(paddingValues2.mo124calculateRightPaddingu2uoSUM(subcomposeMeasureScope2.getLayoutDirection())) : subcomposeMeasureScope2.mo75roundToPx0680j_4(OffsetKt.calculateEndPadding(paddingValues2, subcomposeMeasureScope2.getLayoutDirection()));
                            int iMo75roundToPx0680j_43 = subcomposeMeasureScope2.mo75roundToPx0680j_4(paddingValues2.mo125calculateTopPaddingD9Ej5fM());
                            int iMo75roundToPx0680j_44 = subcomposeMeasureScope2.mo75roundToPx0680j_4(paddingValues2.mo122calculateBottomPaddingD9Ej5fM()) + iMo75roundToPx0680j_43;
                            int i34 = iMo75roundToPx0680j_4 + iMo75roundToPx0680j_42;
                            int i35 = z12 ? iMo75roundToPx0680j_44 : i34;
                            int i36 = z12 ? iMo75roundToPx0680j_43 : !z12 ? iMo75roundToPx0680j_4 : iMo75roundToPx0680j_42;
                            int i37 = i35 - i36;
                            long jM793offsetNN6EwU = ConstraintsKt.m793offsetNN6EwU(-i34, -iMo75roundToPx0680j_44, j);
                            LazyGridItemProviderImpl lazyGridItemProviderImpl2 = (LazyGridItemProviderImpl) kProperty02.invoke();
                            LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider2 = lazyGridItemProviderImpl2.intervalContent.spanLayoutProvider;
                            GridSlotCache gridSlotCache2 = gridSlotCache;
                            if (gridSlotCache2.cachedSizes != null && Constraints.m778equalsimpl0(gridSlotCache2.cachedConstraints, jM793offsetNN6EwU) && gridSlotCache2.cachedDensity == subcomposeMeasureScope2.getDensity()) {
                                lazyGridSlots = gridSlotCache2.cachedSizes;
                                lazyGridSlots.getClass();
                            } else {
                                gridSlotCache2.cachedConstraints = jM793offsetNN6EwU;
                                gridSlotCache2.cachedDensity = subcomposeMeasureScope2.getDensity();
                                LazyGridSlots lazyGridSlots2 = (LazyGridSlots) gridSlotCache2.calculation.invoke(lazyLayoutMeasureScopeImpl, new Constraints(jM793offsetNN6EwU));
                                gridSlotCache2.cachedSizes = lazyGridSlots2;
                                lazyGridSlots = lazyGridSlots2;
                            }
                            int length = lazyGridSlots.sizes.length;
                            if (length != lazyGridSpanLayoutProvider2.slotsPerLine) {
                                lazyGridSpanLayoutProvider2.slotsPerLine = length;
                                ArrayList arrayList5 = lazyGridSpanLayoutProvider2.buckets;
                                arrayList5.clear();
                                arrayList5.add(new LazyGridSpanLayoutProvider.Bucket(0, 0));
                                lazyGridSpanLayoutProvider2.lastLineIndex = 0;
                                lazyGridSpanLayoutProvider2.lastLineStartItemIndex = 0;
                                lazyGridSpanLayoutProvider2.lastLineStartKnownSpan = 0;
                                lazyGridSpanLayoutProvider2.cachedBucketIndex = -1;
                                lazyGridSpanLayoutProvider2.cachedBucket.clear();
                            }
                            Arrangement$Horizontal arrangement$Horizontal2 = arrangement$Horizontal;
                            Arrangement$Vertical arrangement$Vertical2 = arrangement$Vertical;
                            if (z12) {
                                if (arrangement$Vertical2 == null) {
                                    throw Fragment$5$$ExternalSyntheticOutline0.m("null verticalArrangement when isVertical == true");
                                }
                                fMo112getSpacingD9Ej5fM = arrangement$Vertical2.mo112getSpacingD9Ej5fM();
                            } else {
                                if (arrangement$Horizontal2 == null) {
                                    throw Fragment$5$$ExternalSyntheticOutline0.m("null horizontalArrangement when isVertical == false");
                                }
                                fMo112getSpacingD9Ej5fM = arrangement$Horizontal2.mo112getSpacingD9Ej5fM();
                            }
                            int iMo75roundToPx0680j_45 = subcomposeMeasureScope2.mo75roundToPx0680j_4(fMo112getSpacingD9Ej5fM);
                            int itemCount = lazyGridItemProviderImpl2.getItemCount();
                            int iM783getMaxHeightimpl = z12 ? Constraints.m783getMaxHeightimpl(j) - iMo75roundToPx0680j_44 : Constraints.m784getMaxWidthimpl(j) - i34;
                            LazyGridSlots lazyGridSlots3 = lazyGridSlots;
                            int i38 = i36;
                            LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$12 = new LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1(lazyGridItemProviderImpl2, lazyLayoutMeasureScopeImpl, iMo75roundToPx0680j_45, lazyGridState2, z, i38, i37, (iMo75roundToPx0680j_4 << 32) | (iMo75roundToPx0680j_43 & 4294967295L));
                            LazyGridItemProviderImpl lazyGridItemProviderImpl3 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$12.itemProvider;
                            StatusLine statusLine2 = lazyGridItemProviderImpl3.keyIndexMap;
                            LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 = new LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1(z, lazyGridSlots3, itemCount, iMo75roundToPx0680j_45, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$12, lazyGridSpanLayoutProvider2);
                            BackHandlerKt$$ExternalSyntheticLambda2 backHandlerKt$$ExternalSyntheticLambda2 = new BackHandlerKt$$ExternalSyntheticLambda2(lazyGridSpanLayoutProvider2, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1, (byte) 23);
                            ScrollState$$ExternalSyntheticLambda0 scrollState$$ExternalSyntheticLambda0 = new ScrollState$$ExternalSyntheticLambda0((byte) 15, lazyGridSpanLayoutProvider2);
                            Snapshot currentThreadSnapshot = Lock.getCurrentThreadSnapshot();
                            if (currentThreadSnapshot != null) {
                                statusLine = statusLine2;
                                readObserver = currentThreadSnapshot.getReadObserver();
                            } else {
                                statusLine = statusLine2;
                                readObserver = null;
                            }
                            Snapshot snapshotMakeCurrentNonObservable = Lock.makeCurrentNonObservable(currentThreadSnapshot);
                            LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1;
                            try {
                                int firstVisibleItemIndex = lazyGridState4.getFirstVisibleItemIndex();
                                LazyListScrollPosition lazyListScrollPosition = lazyGridState4.scrollPosition;
                                int iFindIndexByKey = LazyLayoutKt.findIndexByKey(firstVisibleItemIndex, lazyGridItemProviderImpl2, lazyListScrollPosition.lastKnownFirstItemKey);
                                if (firstVisibleItemIndex != iFindIndexByKey) {
                                    lazyGridItemProviderImpl = lazyGridItemProviderImpl3;
                                    lazyListScrollPosition.index$delegate.setIntValue(iFindIndexByKey);
                                    lazyListScrollPosition.nearestRangeState.update(firstVisibleItemIndex);
                                } else {
                                    lazyGridItemProviderImpl = lazyGridItemProviderImpl3;
                                }
                                if (iFindIndexByKey < itemCount || itemCount <= 0) {
                                    lineIndexOfItem = lazyGridSpanLayoutProvider2.getLineIndexOfItem(iFindIndexByKey);
                                    firstVisibleItemScrollOffset = lazyGridState4.getFirstVisibleItemScrollOffset();
                                } else {
                                    lineIndexOfItem = lazyGridSpanLayoutProvider2.getLineIndexOfItem(itemCount - 1);
                                    firstVisibleItemScrollOffset = 0;
                                }
                                Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                                MutableIntList mutableIntListCalculateLazyLayoutPinnedIndices = LazyLayoutKt.calculateLazyLayoutPinnedIndices(lazyGridItemProviderImpl2, lazyGridState4.pinnedItems, lazyGridState4.beyondBoundsInfo);
                                float fFloatValue = (subcomposeMeasureScope2.isLookingAhead() || !z11) ? lazyGridState4.scrollToBeConsumed : ((Number) ((AnimationState) lazyGridState4._lazyLayoutScrollDeltaBetweenPasses.referenceQueue).value$delegate.getValue()).floatValue();
                                LazyLayoutItemAnimator lazyLayoutItemAnimator = lazyGridState4.itemAnimator;
                                boolean zIsLookingAhead = subcomposeMeasureScope2.isLookingAhead();
                                LazyGridMeasureResult lazyGridMeasureResult2 = lazyGridState4.approachLayoutInfo;
                                MutableState mutableState = lazyGridState4.placementScopeInvalidator;
                                if (i38 < 0) {
                                    InlineClassHelperKt.throwIllegalArgumentException("negative beforeContentPadding");
                                }
                                if (i37 < 0) {
                                    InlineClassHelperKt.throwIllegalArgumentException("negative afterContentPadding");
                                }
                                EmptyMap emptyMap = EmptyMap.INSTANCE;
                                boolean z13 = z;
                                int i39 = lineIndexOfItem;
                                CoroutineScope coroutineScope2 = coroutineScope;
                                GraphicsContext graphicsContext2 = graphicsContext;
                                LazyLayoutPrefetchState lazyLayoutPrefetchState2 = lazyLayoutPrefetchState;
                                LazyGridCacheWindowPrefetchStrategy lazyGridCacheWindowPrefetchStrategy3 = lazyGridCacheWindowPrefetchStrategy2;
                                List list3 = EmptyList.INSTANCE;
                                if (itemCount <= 0) {
                                    int iM786getMinWidthimpl = Constraints.m786getMinWidthimpl(jM793offsetNN6EwU);
                                    int iM785getMinHeightimpl = Constraints.m785getMinHeightimpl(jM793offsetNN6EwU);
                                    lazyLayoutItemAnimator.onMeasured(0, iM786getMinWidthimpl, iM785getMinHeightimpl, new ArrayList(), statusLine, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$12, z13, zIsLookingAhead, length, z11, 0, 0, coroutineScope2, graphicsContext2, true);
                                    if (!zIsLookingAhead) {
                                        long jM173getMinSizeToFitDisappearingItemsYbymL2g = lazyLayoutItemAnimator.m173getMinSizeToFitDisappearingItemsYbymL2g();
                                        if (!IntSize.m810equalsimpl0(jM173getMinSizeToFitDisappearingItemsYbymL2g, 0L)) {
                                            iM786getMinWidthimpl = ConstraintsKt.m792constrainWidthK40F9xA((int) (jM173getMinSizeToFitDisappearingItemsYbymL2g >> 32), jM793offsetNN6EwU);
                                            iM785getMinHeightimpl = ConstraintsKt.m791constrainHeightK40F9xA((int) (jM173getMinSizeToFitDisappearingItemsYbymL2g & 4294967295L), jM793offsetNN6EwU);
                                        }
                                    }
                                    subcomposeMeasureScope = subcomposeMeasureScope2;
                                    lazyGridState3 = lazyGridState4;
                                    lazyGridMeasureResult = new LazyGridMeasureResult(null, 0, false, CropImageView.DEFAULT_ASPECT_RATIO, subcomposeMeasureScope2.layout(ConstraintsKt.m792constrainWidthK40F9xA(iM786getMinWidthimpl + i34, j), ConstraintsKt.m791constrainHeightK40F9xA(iM785getMinHeightimpl + iMo75roundToPx0680j_44, j), emptyMap, new OffsetKt$$ExternalSyntheticLambda0((byte) 16)), CropImageView.DEFAULT_ASPECT_RATIO, false, coroutineScope2, lazyLayoutMeasureScopeImpl, length, backHandlerKt$$ExternalSyntheticLambda2, scrollState$$ExternalSyntheticLambda0, 0, lazyLayoutPrefetchState2, lazyGridCacheWindowPrefetchStrategy3, list3, -i38, iM783getMaxHeightimpl + i37, 0, z13 ? orientation2 : orientation, i37, iMo75roundToPx0680j_45);
                                    lazyGridKt$rememberLazyGridMeasurePolicy$1$1 = this;
                                } else {
                                    LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$13 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$12;
                                    BackHandlerKt$$ExternalSyntheticLambda2 backHandlerKt$$ExternalSyntheticLambda22 = backHandlerKt$$ExternalSyntheticLambda2;
                                    lazyGridState3 = lazyGridState4;
                                    int iRound = Math.round(fFloatValue);
                                    int i40 = firstVisibleItemScrollOffset - iRound;
                                    if (i39 == 0 && i40 < 0) {
                                        iRound += i40;
                                        i40 = 0;
                                    }
                                    ArrayDeque arrayDeque = new ArrayDeque();
                                    int i41 = -i38;
                                    float f2 = fFloatValue;
                                    int i42 = i41 + (iMo75roundToPx0680j_45 < 0 ? iMo75roundToPx0680j_45 : 0);
                                    int i43 = i40 + i42;
                                    while (i43 < 0 && i39 > 0) {
                                        MutableState mutableState2 = mutableState;
                                        int i44 = i39 - 1;
                                        BackHandlerKt$$ExternalSyntheticLambda2 backHandlerKt$$ExternalSyntheticLambda23 = backHandlerKt$$ExternalSyntheticLambda22;
                                        LazyGridMeasuredLine andMeasure = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12.getAndMeasure(i44);
                                        i39 = i44;
                                        arrayDeque.add(0, andMeasure);
                                        i43 += andMeasure.mainAxisSizeWithSpacings;
                                        mutableState = mutableState2;
                                        backHandlerKt$$ExternalSyntheticLambda22 = backHandlerKt$$ExternalSyntheticLambda23;
                                    }
                                    MutableState mutableState3 = mutableState;
                                    BackHandlerKt$$ExternalSyntheticLambda2 backHandlerKt$$ExternalSyntheticLambda24 = backHandlerKt$$ExternalSyntheticLambda22;
                                    if (i43 < i42) {
                                        iRound -= i42 - i43;
                                        i43 = i42;
                                    }
                                    int i45 = iRound;
                                    int i46 = i43 - i42;
                                    int i47 = iM783getMaxHeightimpl + i37;
                                    int i48 = i47 < 0 ? 0 : i47;
                                    int i49 = -i46;
                                    int i50 = i39;
                                    int i51 = 0;
                                    boolean z14 = false;
                                    while (i51 < arrayDeque.size) {
                                        if (i49 >= i48) {
                                            arrayDeque.removeAt(i51);
                                            z14 = true;
                                        } else {
                                            i50++;
                                            i49 += ((LazyGridMeasuredLine) arrayDeque.get(i51)).mainAxisSizeWithSpacings;
                                            i51++;
                                        }
                                    }
                                    int i52 = i46;
                                    boolean z15 = z14;
                                    int i53 = i50;
                                    while (i53 < itemCount && (i49 < i48 || i49 <= 0 || arrayDeque.isEmpty())) {
                                        int i54 = i48;
                                        LazyGridMeasuredLine andMeasure2 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12.getAndMeasure(i53);
                                        int i55 = i53;
                                        int i56 = andMeasure2.mainAxisSizeWithSpacings;
                                        LazyGridMeasuredItem[] lazyGridMeasuredItemArr = andMeasure2.items;
                                        i14 = i52;
                                        if (lazyGridMeasuredItemArr.length == 0) {
                                            break;
                                        }
                                        i49 += i56;
                                        if (i49 > i42) {
                                            arrayDeque.addLast(andMeasure2);
                                            i52 = i14;
                                        } else {
                                            if (lazyGridMeasuredItemArr.length == 0) {
                                                PathKt$$ExternalSyntheticBUOutline0.m$1("Array is empty.");
                                                return null;
                                            }
                                            if (lazyGridMeasuredItemArr[lazyGridMeasuredItemArr.length - 1].index != itemCount - 1) {
                                                i52 = i14 - i56;
                                                i39 = i55 + 1;
                                                z15 = true;
                                            }
                                        }
                                        i53 = i55 + 1;
                                        i48 = i54;
                                    }
                                    i14 = i52;
                                    if (i49 < iM783getMaxHeightimpl) {
                                        int i57 = iM783getMaxHeightimpl - i49;
                                        i17 = i14 - i57;
                                        int i58 = i49 + i57;
                                        while (i17 < i38 && i39 > 0) {
                                            int i59 = i39 - 1;
                                            LazyGridMeasuredLine andMeasure3 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12.getAndMeasure(i59);
                                            arrayDeque.add(0, andMeasure3);
                                            i17 += andMeasure3.mainAxisSizeWithSpacings;
                                            i57 = i57;
                                            i39 = i59;
                                        }
                                        i16 = i45 + i57;
                                        if (i17 < 0) {
                                            i16 += i17;
                                            i15 = i58 + i17;
                                            i17 = 0;
                                        } else {
                                            i15 = i58;
                                        }
                                    } else {
                                        i15 = i49;
                                        i16 = i45;
                                        i17 = i14;
                                    }
                                    float f3 = (Integer.signum(Math.round(f2)) != Integer.signum(i16) || Math.abs(Math.round(f2)) < Math.abs(i16)) ? f2 : i16;
                                    float f4 = f2 - f3;
                                    float f5 = CropImageView.DEFAULT_ASPECT_RATIO;
                                    if (zIsLookingAhead && i16 > i45 && f4 <= CropImageView.DEFAULT_ASPECT_RATIO) {
                                        f5 = (i16 - i45) + f4;
                                    }
                                    float f6 = f5;
                                    if (i17 < 0) {
                                        InlineClassHelperKt.throwIllegalArgumentException("negative initial offset");
                                    }
                                    int i60 = -i17;
                                    LazyGridMeasuredLine lazyGridMeasuredLine5 = (LazyGridMeasuredLine) arrayDeque.firstOrNull();
                                    if (lazyGridMeasuredLine5 != null) {
                                        LazyGridMeasuredItem[] lazyGridMeasuredItemArr2 = lazyGridMeasuredLine5.items;
                                        lazyGridMeasuredLine = lazyGridMeasuredLine5;
                                        LazyGridMeasuredItem lazyGridMeasuredItem2 = lazyGridMeasuredItemArr2.length == 0 ? null : lazyGridMeasuredItemArr2[0];
                                        i18 = lazyGridMeasuredItem2 != null ? lazyGridMeasuredItem2.index : 0;
                                        lazyGridMeasuredLine2 = (LazyGridMeasuredLine) arrayDeque.lastOrNull();
                                        if (lazyGridMeasuredLine2 == null) {
                                            LazyGridMeasuredItem[] lazyGridMeasuredItemArr3 = lazyGridMeasuredLine2.items;
                                            i19 = i38;
                                            LazyGridMeasuredItem lazyGridMeasuredItem3 = lazyGridMeasuredItemArr3.length == 0 ? null : lazyGridMeasuredItemArr3[lazyGridMeasuredItemArr3.length - 1];
                                            i20 = lazyGridMeasuredItem3 != null ? lazyGridMeasuredItem3.index : 0;
                                            int[] iArr3 = mutableIntListCalculateLazyLayoutPinnedIndices.content;
                                            i21 = mutableIntListCalculateLazyLayoutPinnedIndices._size;
                                            int i61 = i17;
                                            List list4 = null;
                                            i22 = 0;
                                            while (true) {
                                                lazyGridSpanLayoutProvider = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12.spanLayoutProvider;
                                                if (i22 >= i21) {
                                                    break;
                                                }
                                                int i62 = i21;
                                                int i63 = iArr3[i22];
                                                if (i63 < 0 || i63 >= i18) {
                                                    i33 = i18;
                                                } else {
                                                    i33 = i18;
                                                    int i64 = lazyGridSpanLayoutProvider.slotsPerLine;
                                                    int iSpanOf = lazyGridSpanLayoutProvider.spanOf(i63);
                                                    LazyGridMeasuredItem lazyGridMeasuredItemM166getAndMeasurem8Kt_7k = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$13.m166getAndMeasurem8Kt_7k(i63, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12.m167childConstraintsJhjzzOo$foundation(0, iSpanOf), 0, iSpanOf, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$13.defaultMainAxisSpacing);
                                                    List arrayList6 = list4 == null ? new ArrayList() : list4;
                                                    arrayList6.add(lazyGridMeasuredItemM166getAndMeasurem8Kt_7k);
                                                    list4 = arrayList6;
                                                }
                                                i22++;
                                                i21 = i62;
                                                i18 = i33;
                                            }
                                            int i65 = i18;
                                            list = list4 == null ? list3 : list4;
                                            if (!zIsLookingAhead || lazyGridMeasureResult2 == null) {
                                                list2 = list;
                                                i23 = i20;
                                                f = f3;
                                                arrayList = null;
                                                if (arrayList == null) {
                                                    arrayList = list3;
                                                }
                                                int[] iArr4 = mutableIntListCalculateLazyLayoutPinnedIndices.content;
                                                i24 = mutableIntListCalculateLazyLayoutPinnedIndices._size;
                                                arrayList2 = null;
                                                i25 = 0;
                                                while (i25 < i24) {
                                                    int i66 = iArr4[i25];
                                                    if (i23 + 1 > i66 || i66 >= itemCount) {
                                                        i32 = i24;
                                                        iArr2 = iArr4;
                                                    } else {
                                                        if (zIsLookingAhead) {
                                                            int size4 = arrayList.size();
                                                            i32 = i24;
                                                            int i67 = 0;
                                                            while (i67 < size4) {
                                                                int i68 = i67;
                                                                LazyGridMeasuredItem[] lazyGridMeasuredItemArr4 = ((LazyGridMeasuredLine) arrayList.get(i67)).items;
                                                                iArr2 = iArr4;
                                                                int length2 = lazyGridMeasuredItemArr4.length;
                                                                int i69 = 0;
                                                                while (i69 < length2) {
                                                                    int i70 = i69;
                                                                    if (lazyGridMeasuredItemArr4[i70].index != i66) {
                                                                        i69 = i70 + 1;
                                                                    }
                                                                }
                                                                i67 = i68 + 1;
                                                                iArr4 = iArr2;
                                                            }
                                                        } else {
                                                            i32 = i24;
                                                        }
                                                        iArr2 = iArr4;
                                                        int i71 = lazyGridSpanLayoutProvider.slotsPerLine;
                                                        int iSpanOf2 = lazyGridSpanLayoutProvider.spanOf(i66);
                                                        lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$13;
                                                        LazyGridMeasuredItem lazyGridMeasuredItemM166getAndMeasurem8Kt_7k2 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1.m166getAndMeasurem8Kt_7k(i66, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12.m167childConstraintsJhjzzOo$foundation(0, iSpanOf2), 0, iSpanOf2, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$13.defaultMainAxisSpacing);
                                                        if (arrayList2 == null) {
                                                            arrayList2 = new ArrayList();
                                                        }
                                                        arrayList2.add(lazyGridMeasuredItemM166getAndMeasurem8Kt_7k2);
                                                        i25++;
                                                        i24 = i32;
                                                        iArr4 = iArr2;
                                                        lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$13 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1;
                                                    }
                                                    lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$13;
                                                    i25++;
                                                    i24 = i32;
                                                    iArr4 = iArr2;
                                                    lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$13 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1;
                                                }
                                                LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$14 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$13;
                                                if (arrayList2 == null) {
                                                    arrayList2 = list3;
                                                }
                                                if (i19 <= 0 || iMo75roundToPx0680j_45 < 0) {
                                                    size = arrayDeque.getSize();
                                                    LazyGridMeasuredLine lazyGridMeasuredLine6 = lazyGridMeasuredLine;
                                                    int i72 = i61;
                                                    i26 = 0;
                                                    while (i26 < size) {
                                                        int i73 = ((LazyGridMeasuredLine) arrayDeque.get(i26)).mainAxisSizeWithSpacings;
                                                        if (i72 == 0 || i73 > i72 || i26 == arrayDeque.getSize() - 1) {
                                                            break;
                                                        }
                                                        i72 -= i73;
                                                        i26++;
                                                        lazyGridMeasuredLine6 = (LazyGridMeasuredLine) arrayDeque.get(i26);
                                                    }
                                                    i61 = i72;
                                                    lazyGridMeasuredLine3 = lazyGridMeasuredLine6;
                                                } else {
                                                    lazyGridMeasuredLine3 = lazyGridMeasuredLine;
                                                }
                                                if (z13) {
                                                    j2 = jM793offsetNN6EwU;
                                                    iM792constrainWidthK40F9xA = ConstraintsKt.m792constrainWidthK40F9xA(i15, j2);
                                                } else {
                                                    iM792constrainWidthK40F9xA = Constraints.m784getMaxWidthimpl(jM793offsetNN6EwU);
                                                    j2 = jM793offsetNN6EwU;
                                                }
                                                int iM791constrainHeightK40F9xA2 = !z13 ? ConstraintsKt.m791constrainHeightK40F9xA(i15, j2) : Constraints.m783getMaxHeightimpl(j2);
                                                List listPlus = arrayDeque;
                                                if (!arrayList.isEmpty()) {
                                                    listPlus = CollectionsKt.plus((Iterable) arrayList, (Collection) arrayDeque);
                                                }
                                                long j4 = j2;
                                                int i74 = !z13 ? iM791constrainHeightK40F9xA2 : iM792constrainWidthK40F9xA;
                                                z9 = i15 >= Math.min(i74, iM783getMaxHeightimpl);
                                                if (z9 && i60 != 0) {
                                                    InlineClassHelperKt.throwIllegalStateException("non-zero firstLineScrollOffset");
                                                }
                                                size2 = listPlus.size();
                                                i27 = 0;
                                                int length3 = 0;
                                                while (i27 < size2) {
                                                    length3 += ((LazyGridMeasuredLine) listPlus.get(i27)).items.length;
                                                    i27++;
                                                    z9 = z9;
                                                }
                                                z10 = z9;
                                                ArrayList arrayList7 = new ArrayList(length3);
                                                if (z10) {
                                                    arrayList3 = arrayList7;
                                                    i28 = i65;
                                                    j3 = j4;
                                                    int size5 = list2.size() - 1;
                                                    if (size5 >= 0) {
                                                        int mainAxisSizeWithSpacings = i60;
                                                        while (true) {
                                                            int i75 = size5 - 1;
                                                            LazyGridMeasuredItem lazyGridMeasuredItem4 = (LazyGridMeasuredItem) list2.get(size5);
                                                            mainAxisSizeWithSpacings -= lazyGridMeasuredItem4.getMainAxisSizeWithSpacings();
                                                            lazyGridMeasuredItem4.position(mainAxisSizeWithSpacings, 0, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2);
                                                            arrayList3.add(lazyGridMeasuredItem4);
                                                            if (i75 < 0) {
                                                                break;
                                                            }
                                                            size5 = i75;
                                                        }
                                                    }
                                                    int size6 = listPlus.size();
                                                    int mainAxisSizeWithSpacings2 = i60;
                                                    int i76 = 0;
                                                    while (i76 < size6) {
                                                        int i77 = size6;
                                                        LazyGridMeasuredLine lazyGridMeasuredLine7 = (LazyGridMeasuredLine) listPlus.get(i76);
                                                        int i78 = i76;
                                                        LazyGridMeasuredItem[] lazyGridMeasuredItemArrPosition = lazyGridMeasuredLine7.position(mainAxisSizeWithSpacings2, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2);
                                                        int i79 = mainAxisSizeWithSpacings2;
                                                        int i80 = 0;
                                                        for (int length4 = lazyGridMeasuredItemArrPosition.length; i80 < length4; length4 = length4) {
                                                            arrayList3.add(lazyGridMeasuredItemArrPosition[i80]);
                                                            i80++;
                                                        }
                                                        mainAxisSizeWithSpacings2 = i79 + lazyGridMeasuredLine7.mainAxisSizeWithSpacings;
                                                        i76 = i78 + 1;
                                                        size6 = i77;
                                                    }
                                                    int i81 = 0;
                                                    for (int size7 = arrayList2.size(); i81 < size7; size7 = size7) {
                                                        LazyGridMeasuredItem lazyGridMeasuredItem5 = (LazyGridMeasuredItem) arrayList2.get(i81);
                                                        lazyGridMeasuredItem5.position(mainAxisSizeWithSpacings2, 0, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2);
                                                        arrayList3.add(lazyGridMeasuredItem5);
                                                        mainAxisSizeWithSpacings2 += lazyGridMeasuredItem5.getMainAxisSizeWithSpacings();
                                                        i81++;
                                                    }
                                                } else {
                                                    if (!list2.isEmpty() || !arrayList2.isEmpty()) {
                                                        InlineClassHelperKt.throwIllegalArgumentException("no items");
                                                    }
                                                    int size8 = listPlus.size();
                                                    int[] iArr5 = new int[size8];
                                                    for (int i82 = 0; i82 < size8; i82++) {
                                                        iArr5[i82] = ((LazyGridMeasuredLine) listPlus.get(i82)).mainAxisSize;
                                                    }
                                                    int[] iArr6 = new int[size8];
                                                    if (z13) {
                                                        if (arrangement$Vertical2 == null) {
                                                            throw Fragment$5$$ExternalSyntheticOutline0.m("null verticalArrangement");
                                                        }
                                                        arrangement$Vertical2.arrange(lazyLayoutMeasureScopeImpl, i74, iArr5, iArr6);
                                                        arrayList4 = arrayList7;
                                                        iArr = iArr6;
                                                        i28 = i65;
                                                    } else {
                                                        if (arrangement$Horizontal2 == null) {
                                                            throw Fragment$5$$ExternalSyntheticOutline0.m("null horizontalArrangement");
                                                        }
                                                        iArr = iArr6;
                                                        arrayList4 = arrayList7;
                                                        i28 = i65;
                                                        arrangement$Horizontal2.arrange(lazyLayoutMeasureScopeImpl, i74, iArr5, LayoutDirection.Ltr, iArr);
                                                    }
                                                    IntRange indices = ArraysKt.getIndices(iArr);
                                                    int i83 = indices.last;
                                                    int i84 = indices.step;
                                                    if ((i84 > 0 && i83 >= 0) || (i84 < 0 && i83 <= 0)) {
                                                        int i85 = 0;
                                                        while (true) {
                                                            LazyGridMeasuredItem[] lazyGridMeasuredItemArrPosition2 = ((LazyGridMeasuredLine) listPlus.get(i85)).position(iArr[i85], iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2);
                                                            int length5 = lazyGridMeasuredItemArrPosition2.length;
                                                            int i86 = i84;
                                                            int i87 = 0;
                                                            while (i87 < length5) {
                                                                int i88 = i87;
                                                                arrayList4.add(lazyGridMeasuredItemArrPosition2[i88]);
                                                                i87 = i88 + 1;
                                                            }
                                                            if (i85 == i83) {
                                                                break;
                                                            }
                                                            i85 += i86;
                                                            i84 = i86;
                                                        }
                                                    }
                                                    arrayList3 = arrayList4;
                                                    j3 = j4;
                                                }
                                                float f7 = f;
                                                ArrayList arrayList8 = arrayList3;
                                                i29 = i15;
                                                lazyLayoutItemAnimator.onMeasured((int) f7, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2, arrayList8, statusLine, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$14, z13, zIsLookingAhead, length, z11, i61, i29, coroutineScope2, graphicsContext2, true);
                                                int i89 = i19;
                                                if (zIsLookingAhead) {
                                                    long jM173getMinSizeToFitDisappearingItemsYbymL2g2 = lazyLayoutItemAnimator.m173getMinSizeToFitDisappearingItemsYbymL2g();
                                                    i30 = itemCount;
                                                    lazyGridMeasuredLine4 = lazyGridMeasuredLine3;
                                                    if (!IntSize.m810equalsimpl0(jM173getMinSizeToFitDisappearingItemsYbymL2g2, 0L)) {
                                                        int i90 = z13 ? iM791constrainHeightK40F9xA2 : iM792constrainWidthK40F9xA;
                                                        iM792constrainWidthK40F9xA = ConstraintsKt.m792constrainWidthK40F9xA(Math.max(iM792constrainWidthK40F9xA, (int) (jM173getMinSizeToFitDisappearingItemsYbymL2g2 >> 32)), j3);
                                                        iM791constrainHeightK40F9xA = ConstraintsKt.m791constrainHeightK40F9xA(Math.max(iM791constrainHeightK40F9xA2, (int) (jM173getMinSizeToFitDisappearingItemsYbymL2g2 & 4294967295L)), j3);
                                                        int i91 = z13 ? iM791constrainHeightK40F9xA : iM792constrainWidthK40F9xA;
                                                        if (i91 != i90) {
                                                            int size9 = arrayList8.size();
                                                            for (int i92 = 0; i92 < size9; i92++) {
                                                                LazyGridMeasuredItem lazyGridMeasuredItem6 = (LazyGridMeasuredItem) arrayList8.get(i92);
                                                                lazyGridMeasuredItem6.mainAxisLayoutSize = i91;
                                                                lazyGridMeasuredItem6.maxMainAxisOffset = lazyGridMeasuredItem6.afterContentPadding + i91;
                                                            }
                                                        }
                                                    }
                                                    int i93 = iM792constrainWidthK40F9xA;
                                                    lazyGridItemProviderImpl.intervalContent.getClass();
                                                    int i94 = i23;
                                                    int i95 = iM791constrainHeightK40F9xA;
                                                    List listApplyStickyItems = LazyLayoutKt.applyStickyItems(noKey, i28, i94, arrayList8, IntListKt.EmptyIntList, i89, i93, i95, z13, new BackHandlerKt$$ExternalSyntheticLambda2(lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$14, (byte) 24));
                                                    boolean z16 = i94 != i30 + (-1) || i29 > iM783getMaxHeightimpl;
                                                    MeasureResult measureResultLayout = subcomposeMeasureScope2.layout(ConstraintsKt.m792constrainWidthK40F9xA(i93 + i34, j), ConstraintsKt.m791constrainHeightK40F9xA(i95 + iMo75roundToPx0680j_44, j), emptyMap, new LazyListMeasureKt$$ExternalSyntheticLambda2(mutableState3, arrayList8, listApplyStickyItems, zIsLookingAhead, (byte) 1));
                                                    List listUpdatedVisibleItems = LazyLayoutKt.updatedVisibleItems(i28, i94, arrayList8, listApplyStickyItems);
                                                    Orientation orientation3 = !z13 ? orientation2 : orientation;
                                                    size3 = listApplyStickyItems.size();
                                                    int i96 = 0;
                                                    for (i31 = 0; i31 < size3; i31++) {
                                                        i96 += ((LazyGridMeasuredItem) listApplyStickyItems.get(i31)).mainAxisSize;
                                                    }
                                                    lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12;
                                                    lazyGridKt$rememberLazyGridMeasurePolicy$1$1 = this;
                                                    subcomposeMeasureScope = subcomposeMeasureScope2;
                                                    lazyGridMeasureResult = new LazyGridMeasureResult(lazyGridMeasuredLine4, i61, z16, f7, measureResultLayout, f6, z15, coroutineScope2, lazyLayoutMeasureScopeImpl, length, backHandlerKt$$ExternalSyntheticLambda24, scrollState$$ExternalSyntheticLambda0, i96, lazyLayoutPrefetchState2, lazyGridCacheWindowPrefetchStrategy3, listUpdatedVisibleItems, i41, i47, i30, orientation3, i37, iMo75roundToPx0680j_45);
                                                } else {
                                                    i30 = itemCount;
                                                    lazyGridMeasuredLine4 = lazyGridMeasuredLine3;
                                                }
                                                iM791constrainHeightK40F9xA = iM791constrainHeightK40F9xA2;
                                                int i932 = iM792constrainWidthK40F9xA;
                                                lazyGridItemProviderImpl.intervalContent.getClass();
                                                int i942 = i23;
                                                int i952 = iM791constrainHeightK40F9xA;
                                                List listApplyStickyItems2 = LazyLayoutKt.applyStickyItems(noKey, i28, i942, arrayList8, IntListKt.EmptyIntList, i89, i932, i952, z13, new BackHandlerKt$$ExternalSyntheticLambda2(lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$14, (byte) 24));
                                                if (i942 != i30 + (-1)) {
                                                    MeasureResult measureResultLayout2 = subcomposeMeasureScope2.layout(ConstraintsKt.m792constrainWidthK40F9xA(i932 + i34, j), ConstraintsKt.m791constrainHeightK40F9xA(i952 + iMo75roundToPx0680j_44, j), emptyMap, new LazyListMeasureKt$$ExternalSyntheticLambda2(mutableState3, arrayList8, listApplyStickyItems2, zIsLookingAhead, (byte) 1));
                                                    List listUpdatedVisibleItems2 = LazyLayoutKt.updatedVisibleItems(i28, i942, arrayList8, listApplyStickyItems2);
                                                    if (!z13) {
                                                    }
                                                    size3 = listApplyStickyItems2.size();
                                                    int i962 = 0;
                                                    while (i31 < size3) {
                                                    }
                                                    lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12;
                                                    lazyGridKt$rememberLazyGridMeasurePolicy$1$1 = this;
                                                    subcomposeMeasureScope = subcomposeMeasureScope2;
                                                    lazyGridMeasureResult = new LazyGridMeasureResult(lazyGridMeasuredLine4, i61, z16, f7, measureResultLayout2, f6, z15, coroutineScope2, lazyLayoutMeasureScopeImpl, length, backHandlerKt$$ExternalSyntheticLambda24, scrollState$$ExternalSyntheticLambda0, i962, lazyLayoutPrefetchState2, lazyGridCacheWindowPrefetchStrategy3, listUpdatedVisibleItems2, i41, i47, i30, orientation3, i37, iMo75roundToPx0680j_45);
                                                }
                                            } else {
                                                List list5 = lazyGridMeasureResult2.visibleItemsInfo;
                                                if (!list5.isEmpty()) {
                                                    int size10 = list5.size();
                                                    while (true) {
                                                        size10--;
                                                        if (-1 >= size10) {
                                                            lazyGridMeasuredItem = null;
                                                            break;
                                                        }
                                                        if (((LazyGridMeasuredItem) list5.get(size10)).index > i20 && (size10 == 0 || ((LazyGridMeasuredItem) list5.get(size10 - 1)).index <= i20)) {
                                                            break;
                                                        }
                                                    }
                                                    lazyGridMeasuredItem = (LazyGridMeasuredItem) list5.get(size10);
                                                    LazyGridMeasuredItem lazyGridMeasuredItem7 = (LazyGridMeasuredItem) CollectionsKt.last(list5);
                                                    LazyGridMeasuredLine lazyGridMeasuredLine8 = (LazyGridMeasuredLine) CollectionsKt.lastOrNull(arrayDeque);
                                                    int i97 = lazyGridMeasuredLine8 != null ? lazyGridMeasuredLine8.index + 1 : 0;
                                                    if (lazyGridMeasuredItem != null) {
                                                        int i98 = lazyGridMeasuredItem.index;
                                                        i23 = i20;
                                                        int iMin = Math.min(lazyGridMeasuredItem7.index, itemCount - 1);
                                                        if (i98 <= iMin) {
                                                            arrayList = null;
                                                            while (true) {
                                                                if (arrayList != null) {
                                                                    f = f3;
                                                                    int size11 = arrayList.size();
                                                                    list2 = list;
                                                                    int i99 = 0;
                                                                    while (i99 < size11) {
                                                                        int i100 = i99;
                                                                        LazyGridMeasuredItem[] lazyGridMeasuredItemArr5 = ((LazyGridMeasuredLine) arrayList.get(i99)).items;
                                                                        List list6 = arrayList;
                                                                        int length6 = lazyGridMeasuredItemArr5.length;
                                                                        int i101 = 0;
                                                                        while (i101 < length6) {
                                                                            int i102 = i101;
                                                                            if (lazyGridMeasuredItemArr5[i102].index == i98) {
                                                                                arrayList = list6;
                                                                                break;
                                                                            }
                                                                            i101 = i102 + 1;
                                                                        }
                                                                        i99 = i100 + 1;
                                                                        arrayList = list6;
                                                                    }
                                                                } else {
                                                                    list2 = list;
                                                                    f = f3;
                                                                }
                                                                List list7 = arrayList;
                                                                arrayList = list7 == null ? new ArrayList() : list7;
                                                                LazyGridMeasuredLine andMeasure4 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12.getAndMeasure(i97);
                                                                i97++;
                                                                arrayList.add(andMeasure4);
                                                                if (i98 == iMin) {
                                                                    break;
                                                                }
                                                                i98++;
                                                                list = list2;
                                                                f3 = f;
                                                            }
                                                            if (arrayList == null) {
                                                            }
                                                            int[] iArr42 = mutableIntListCalculateLazyLayoutPinnedIndices.content;
                                                            i24 = mutableIntListCalculateLazyLayoutPinnedIndices._size;
                                                            arrayList2 = null;
                                                            i25 = 0;
                                                            while (i25 < i24) {
                                                            }
                                                            LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$142 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$13;
                                                            if (arrayList2 == null) {
                                                            }
                                                            if (i19 <= 0) {
                                                                size = arrayDeque.getSize();
                                                                LazyGridMeasuredLine lazyGridMeasuredLine62 = lazyGridMeasuredLine;
                                                                int i722 = i61;
                                                                i26 = 0;
                                                                while (i26 < size) {
                                                                }
                                                                i61 = i722;
                                                                lazyGridMeasuredLine3 = lazyGridMeasuredLine62;
                                                                if (z13) {
                                                                }
                                                                int iM791constrainHeightK40F9xA22 = !z13 ? ConstraintsKt.m791constrainHeightK40F9xA(i15, j2) : Constraints.m783getMaxHeightimpl(j2);
                                                                List listPlus2 = arrayDeque;
                                                                if (!arrayList.isEmpty()) {
                                                                }
                                                                long j42 = j2;
                                                                if (!z13) {
                                                                }
                                                                if (i15 >= Math.min(i74, iM783getMaxHeightimpl)) {
                                                                }
                                                                if (z9) {
                                                                    InlineClassHelperKt.throwIllegalStateException("non-zero firstLineScrollOffset");
                                                                }
                                                                size2 = listPlus2.size();
                                                                i27 = 0;
                                                                int length32 = 0;
                                                                while (i27 < size2) {
                                                                }
                                                                z10 = z9;
                                                                ArrayList arrayList72 = new ArrayList(length32);
                                                                if (z10) {
                                                                }
                                                                float f72 = f;
                                                                ArrayList arrayList82 = arrayList3;
                                                                i29 = i15;
                                                                lazyLayoutItemAnimator.onMeasured((int) f72, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA22, arrayList82, statusLine, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$142, z13, zIsLookingAhead, length, z11, i61, i29, coroutineScope2, graphicsContext2, true);
                                                                int i892 = i19;
                                                                if (zIsLookingAhead) {
                                                                }
                                                                iM791constrainHeightK40F9xA = iM791constrainHeightK40F9xA22;
                                                                int i9322 = iM792constrainWidthK40F9xA;
                                                                lazyGridItemProviderImpl.intervalContent.getClass();
                                                                int i9422 = i23;
                                                                int i9522 = iM791constrainHeightK40F9xA;
                                                                List listApplyStickyItems22 = LazyLayoutKt.applyStickyItems(noKey, i28, i9422, arrayList82, IntListKt.EmptyIntList, i892, i9322, i9522, z13, new BackHandlerKt$$ExternalSyntheticLambda2(lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$142, (byte) 24));
                                                                if (i9422 != i30 + (-1)) {
                                                                }
                                                            }
                                                        } else {
                                                            list2 = list;
                                                        }
                                                    }
                                                    f = f3;
                                                    arrayList = null;
                                                    if (arrayList == null) {
                                                    }
                                                    int[] iArr422 = mutableIntListCalculateLazyLayoutPinnedIndices.content;
                                                    i24 = mutableIntListCalculateLazyLayoutPinnedIndices._size;
                                                    arrayList2 = null;
                                                    i25 = 0;
                                                    while (i25 < i24) {
                                                    }
                                                    LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1422 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$13;
                                                    if (arrayList2 == null) {
                                                    }
                                                    if (i19 <= 0) {
                                                    }
                                                }
                                            }
                                        } else {
                                            i19 = i38;
                                        }
                                        int[] iArr32 = mutableIntListCalculateLazyLayoutPinnedIndices.content;
                                        i21 = mutableIntListCalculateLazyLayoutPinnedIndices._size;
                                        int i612 = i17;
                                        List list42 = null;
                                        i22 = 0;
                                        while (true) {
                                            lazyGridSpanLayoutProvider = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12.spanLayoutProvider;
                                            if (i22 >= i21) {
                                            }
                                            i22++;
                                            i21 = i62;
                                            i18 = i33;
                                        }
                                        int i652 = i18;
                                        if (list42 == null) {
                                        }
                                        if (zIsLookingAhead) {
                                            list2 = list;
                                            i23 = i20;
                                            f = f3;
                                            arrayList = null;
                                            if (arrayList == null) {
                                            }
                                            int[] iArr4222 = mutableIntListCalculateLazyLayoutPinnedIndices.content;
                                            i24 = mutableIntListCalculateLazyLayoutPinnedIndices._size;
                                            arrayList2 = null;
                                            i25 = 0;
                                            while (i25 < i24) {
                                            }
                                            LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$14222 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$13;
                                            if (arrayList2 == null) {
                                            }
                                            if (i19 <= 0) {
                                            }
                                        }
                                    } else {
                                        lazyGridMeasuredLine = lazyGridMeasuredLine5;
                                    }
                                    lazyGridMeasuredLine2 = (LazyGridMeasuredLine) arrayDeque.lastOrNull();
                                    if (lazyGridMeasuredLine2 == null) {
                                    }
                                    int[] iArr322 = mutableIntListCalculateLazyLayoutPinnedIndices.content;
                                    i21 = mutableIntListCalculateLazyLayoutPinnedIndices._size;
                                    int i6122 = i17;
                                    List list422 = null;
                                    i22 = 0;
                                    while (true) {
                                        lazyGridSpanLayoutProvider = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12.spanLayoutProvider;
                                        if (i22 >= i21) {
                                        }
                                        i22++;
                                        i21 = i62;
                                        i18 = i33;
                                    }
                                    int i6522 = i18;
                                    if (list422 == null) {
                                    }
                                    if (zIsLookingAhead) {
                                    }
                                }
                                lazyGridState3.applyMeasureResult$foundation(lazyGridMeasureResult, subcomposeMeasureScope.isLookingAhead(), false);
                                LazyGridCacheWindowPrefetchStrategy lazyGridCacheWindowPrefetchStrategy4 = lazyGridCacheWindowPrefetchStrategy2;
                                LazyGridCacheWindowPrefetchStrategy lazyGridCacheWindowPrefetchStrategy5 = lazyGridCacheWindowPrefetchStrategy4 instanceof CacheWindowLogic ? lazyGridCacheWindowPrefetchStrategy4 : null;
                                if (lazyGridCacheWindowPrefetchStrategy5 == null) {
                                    return lazyGridMeasureResult;
                                }
                                List list8 = lazyGridMeasureResult.visibleItemsInfo;
                                Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
                                try {
                                    if (lazyGridCacheWindowPrefetchStrategy5.hasValidBounds() && !list8.isEmpty()) {
                                        LazyGridMeasuredItem lazyGridMeasuredItem8 = (LazyGridMeasuredItem) CollectionsKt.first(list8);
                                        Orientation orientation4 = lazyGridMeasureResult.orientation;
                                        int i103 = orientation4 == orientation2 ? lazyGridMeasuredItem8.row : lazyGridMeasuredItem8.column;
                                        LazyGridMeasuredItem lazyGridMeasuredItem9 = (LazyGridMeasuredItem) CollectionsKt.last(list8);
                                        int i104 = orientation4 == orientation2 ? lazyGridMeasuredItem9.row : lazyGridMeasuredItem9.column;
                                        int i105 = lazyGridCacheWindowPrefetchStrategy5.getPerLaneCacheWindowStartIndex()[0];
                                        while (i105 < i103) {
                                            LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$13 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12;
                                            lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$13.getAndMeasure(i105);
                                            i105++;
                                            lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$13;
                                        }
                                        LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$14 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$12;
                                        int i106 = i104 + 1;
                                        int i107 = lazyGridCacheWindowPrefetchStrategy5.getPerLaneCacheWindowEndItemIndex()[0];
                                        if (i106 <= i107) {
                                            while (true) {
                                                lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$14.getAndMeasure(i106);
                                                if (i106 == i107) {
                                                    break;
                                                }
                                                i106++;
                                            }
                                        }
                                    }
                                    return lazyGridMeasureResult;
                                } finally {
                                    Trace.endSection();
                                }
                            } finally {
                                Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                            }
                        }
                    };
                    z3 = z;
                    kProperty0 = kProperty02;
                    gapComposer2.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue6;
                    z3 = z;
                    neverEqualPolicy = neverEqualPolicy2;
                    gapComposer2 = gapComposer3;
                    i6 = 32;
                    lazyGridState2 = lazyGridState;
                    kProperty0 = kProperty02;
                }
                LazyLayoutMeasurePolicy lazyLayoutMeasurePolicy = (LazyLayoutMeasurePolicy) obj;
                boolean z9 = i12 == i6;
                Object objRememberedValue7 = gapComposer2.rememberedValue();
                NeverEqualPolicy neverEqualPolicy4 = neverEqualPolicy;
                if (z9 || objRememberedValue7 == neverEqualPolicy4) {
                    b = 1;
                    objRememberedValue7 = new ThumbnailKt$$ExternalSyntheticLambda3(lazyGridState2, b);
                    gapComposer2.updateRememberedValue(objRememberedValue7);
                } else {
                    b = 1;
                }
                StickyHeaderBringIntoViewSpec stickyHeaderBringIntoViewSpecRememberLazyLayoutBringIntoViewSpec = LazyLayoutKt.rememberLazyLayoutBringIntoViewSpec((i7 >> 12) & 126, gapComposer2, (Function0) objRememberedValue7, z3);
                Orientation orientation = z3 ? Orientation.Vertical : Orientation.Horizontal;
                if (z2) {
                    gapComposer2.startReplaceGroup(-624995557);
                    byte b3 = (((i9 ^ 6) <= 4 || !gapComposer2.changed(lazyGridState2)) && (i8 & 6) != 4) ? (byte) 0 : b;
                    Object objRememberedValue8 = gapComposer2.rememberedValue();
                    if (b3 != 0 || objRememberedValue8 == neverEqualPolicy4) {
                        objRememberedValue8 = new LazyGridBeyondBoundsState(lazyGridState2);
                        gapComposer2.updateRememberedValue(objRememberedValue8);
                    }
                    modifierLazyLayoutBeyondBoundsModifier = LazyLayoutKt.lazyLayoutBeyondBoundsModifier((LazyGridBeyondBoundsState) objRememberedValue8, lazyGridState2.beyondBoundsInfo, orientation);
                    gapComposer2.end(false);
                } else {
                    gapComposer2.startReplaceGroup(-624699352);
                    gapComposer2.end(false);
                    modifierLazyLayoutBeyondBoundsModifier = Modifier.Companion.$$INSTANCE;
                }
                modifier2 = modifier;
                gapComposer = gapComposer2;
                LazyLayoutKt.LazyLayout(kProperty0, ImageKt.scrollableArea(LazyLayoutKt.lazyLayoutItemAnimator(LazyLayoutKt.lazyLayoutSemantics(modifier2.then(lazyGridState2.remeasurementModifier).then(lazyGridState2.awaitLayoutModifier), kProperty0, lazySemanticsKt$rememberLazyGridSemanticState$1$1, orientation, z2).then(modifierLazyLayoutBeyondBoundsModifier), lazyGridState2.itemAnimator), lazyGridState2, orientation, androidEdgeEffectOverscrollEffect, z2, flingBehavior, lazyGridState2.internalInteractionSource, stickyHeaderBringIntoViewSpecRememberLazyLayoutBringIntoViewSpec), lazyLayoutPrefetchState, lazyLayoutMeasurePolicy, gapComposer, 0);
            }
        } else {
            modifier2 = modifier;
            z3 = z;
            gapComposer = gapComposer3;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            final boolean z10 = z3;
            final Modifier modifier3 = modifier2;
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(i2);
                    UtilsKt.LazyGrid(modifier3, lazyGridState, gridSlotCache, paddingValues, z10, flingBehavior, z2, androidEdgeEffectOverscrollEffect, arrangement$Vertical, arrangement$Horizontal, lazyLayoutCacheWindow, function1, (Composer) obj2, iUpdateChangedFlags, iUpdateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: addPointerInputChange-0AR0LA0, reason: not valid java name */
    public static final void m891addPointerInputChange0AR0LA0(VelocityTracker velocityTracker, PointerInputChange pointerInputChange, long j) {
        RealStrongMemoryCache realStrongMemoryCache = velocityTracker.platformVelocityTracker;
        VelocityTracker1D velocityTracker1D = (VelocityTracker1D) realStrongMemoryCache.cache;
        VelocityTracker1D velocityTracker1D2 = (VelocityTracker1D) realStrongMemoryCache.weakMemoryCache;
        boolean zChangedToDownIgnoreConsumed = PointerIconKt.changedToDownIgnoreConsumed(pointerInputChange);
        long j2 = pointerInputChange.uptimeMillis;
        if (zChangedToDownIgnoreConsumed) {
            DataPointAtTime[] dataPointAtTimeArr = velocityTracker1D2.samples;
            ArraysKt.fill(0, dataPointAtTimeArr.length, null, dataPointAtTimeArr);
            velocityTracker1D2.index = 0;
            DataPointAtTime[] dataPointAtTimeArr2 = velocityTracker1D.samples;
            ArraysKt.fill(0, dataPointAtTimeArr2.length, null, dataPointAtTimeArr2);
            velocityTracker1D.index = 0;
            realStrongMemoryCache.initialMaxSize = 0L;
        }
        if (!PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange)) {
            List historical = pointerInputChange.getHistorical();
            int i = 0;
            for (int size = historical.size(); i < size; size = size) {
                HistoricalChange historicalChange = (HistoricalChange) historical.get(i);
                realStrongMemoryCache.m857addPositionUv8p0NA(historicalChange.uptimeMillis, Offset.m439plusMKHz9U(historicalChange.originalEventPosition, j));
                i++;
            }
            realStrongMemoryCache.m857addPositionUv8p0NA(j2, Offset.m439plusMKHz9U(pointerInputChange.originalEventPosition, j));
        }
        if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange) && j2 - realStrongMemoryCache.initialMaxSize > 40) {
            DataPointAtTime[] dataPointAtTimeArr3 = velocityTracker1D2.samples;
            ArraysKt.fill(0, dataPointAtTimeArr3.length, null, dataPointAtTimeArr3);
            velocityTracker1D2.index = 0;
            DataPointAtTime[] dataPointAtTimeArr4 = velocityTracker1D.samples;
            ArraysKt.fill(0, dataPointAtTimeArr4.length, null, dataPointAtTimeArr4);
            velocityTracker1D.index = 0;
            realStrongMemoryCache.initialMaxSize = 0L;
        }
        realStrongMemoryCache.initialMaxSize = j2;
    }

    public static final Selection adjustToBoundaries(MediaSessionImpl$1 mediaSessionImpl$1, SelectionAdjustment$Companion selectionAdjustment$Companion) {
        CrossStatus crossStatus = mediaSessionImpl$1.getCrossStatus();
        GapBuffer gapBuffer = (GapBuffer) mediaSessionImpl$1.this$0;
        boolean z = crossStatus == CrossStatus.CROSSED;
        return new Selection(anchorOnBoundary(gapBuffer, z, true, selectionAdjustment$Companion), anchorOnBoundary(gapBuffer, z, false, selectionAdjustment$Companion), z);
    }

    public static final Selection.AnchorInfo anchorOnBoundary(GapBuffer gapBuffer, boolean z, boolean z2, SelectionAdjustment$Companion selectionAdjustment$Companion) {
        long jTextRange;
        long j;
        int i = z2 ? gapBuffer.capacity : gapBuffer.gapStart;
        switch (selectionAdjustment$Companion.$r8$classId) {
            case 1:
                String str = ((TextLayoutResult) gapBuffer.buffer).layoutInput.text.text;
                jTextRange = TextRangeKt.TextRange(BasicTextKt.findParagraphStart(str, i), BasicTextKt.findParagraphEnd(str, i));
                break;
            default:
                jTextRange = ((TextLayoutResult) gapBuffer.buffer).m736getWordBoundaryjx7JFs(i);
                break;
        }
        if (z ^ z2) {
            int i2 = TextRange.$r8$clinit;
            j = jTextRange >> 32;
        } else {
            int i3 = TextRange.$r8$clinit;
            j = 4294967295L & jTextRange;
        }
        return gapBuffer.anchorForOffset((int) j);
    }

    public static String badPositionIndex(int i, int i2, String str) {
        if (i < 0) {
            return SQLite.lenientFormat("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return SQLite.lenientFormat("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1(IntIntPair$$ExternalSyntheticOutline0.m(i2, "negative size: "));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.runtime.tooling.ReaderTraceBuilder, androidx.media3.extractor.flv.TagPayloadReader] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.compose.runtime.composer.gapbuffer.GapAnchor] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Integer] */
    public static final List buildTrace(SlotWriter slotWriter, Integer num, int i, Integer num2) {
        int iParent;
        int iGroupKey;
        MutableObjectList mutableObjectList;
        if (slotWriter.closed || slotWriter.getSize$runtime() == 0) {
            return EmptyList.INSTANCE;
        }
        ?? readerTraceBuilder = new ReaderTraceBuilder((byte) 1, slotWriter);
        if (num2 != null) {
            iParent = num2.intValue();
        } else {
            iParent = slotWriter.parent;
            if (iParent < 0) {
                iParent = slotWriter.parent(i, slotWriter.groups);
            }
        }
        if (num == 0) {
            int iSlotIndex = slotWriter.currentSlot - slotWriter.slotIndex(slotWriter.groupIndexToAddress(i), slotWriter.groups);
            MutableIntObjectMap mutableIntObjectMap = slotWriter.deferredSlotWrites;
            num = Integer.valueOf(iSlotIndex + ((mutableIntObjectMap == null || (mutableObjectList = (MutableObjectList) mutableIntObjectMap.get(i)) == null) ? 0 : mutableObjectList._size));
        }
        int iGroupIndexToAddress = slotWriter.groupIndexToAddress(i) * 5;
        int[] iArr = slotWriter.groups;
        if (iGroupIndexToAddress < iArr.length) {
            iGroupKey = slotWriter.groupKey(i);
        } else {
            int iParent2 = iParent >= 0 ? slotWriter.parent(iParent, iArr) : iParent;
            iGroupKey = slotWriter.groupKey(iParent);
            int i2 = iParent;
            iParent = iParent2;
            i = i2;
        }
        while (i >= 0) {
            readerTraceBuilder.processEdge(iGroupKey, (slotWriter.groups[(slotWriter.groupIndexToAddress(i) * 5) + 1] & 536870912) != 0 ? slotWriter.groupObjectKey(i) : Composer.Companion.Empty, slotWriter.sourceInformationOf$runtime(i), num);
            num = slotWriter.anchor(i);
            if (iParent >= 0) {
                int iParent3 = slotWriter.parent(iParent, slotWriter.groups);
                iGroupKey = slotWriter.groupKey(iParent);
                int i3 = iParent;
                iParent = iParent3;
                i = i3;
            } else {
                i = iParent;
            }
        }
        return (ArrayList) readerTraceBuilder.output;
    }

    public static final Bundle bundleOf(Pair... pairArr) {
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair pair : pairArr) {
            String str = (String) pair.first;
            Object obj = pair.second;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("Illegal value array type ", componentType.getCanonicalName(), " for key \"", str, 34);
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("Illegal value type ", obj.getClass().getCanonicalName(), " for key \"", str, 34);
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final Selection.AnchorInfo changeOffset(Selection.AnchorInfo anchorInfo, GapBuffer gapBuffer, int i) {
        return new Selection.AnchorInfo(((TextLayoutResult) gapBuffer.buffer).getBidiRunDirection(i), i, anchorInfo.selectableId);
    }

    public static void checkArgument(String str, int i, int i2, boolean z) {
        if (z) {
            return;
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1(SQLite.lenientFormat(str, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void checkElementIndex(int i, int i2) {
        String strLenientFormat;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strLenientFormat = SQLite.lenientFormat("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$1(IntIntPair$$ExternalSyntheticOutline0.m(i2, "negative size: "));
                    return;
                }
                strLenientFormat = SQLite.lenientFormat("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strLenientFormat);
        }
    }

    public static void checkNotNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        PathKt$$ExternalSyntheticBUOutline0.m(str);
    }

    public static void checkPositionIndex(int i, int i2) {
        if (i < 0 || i > i2) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m(badPositionIndex(i, i2, "index"));
        }
    }

    public static void checkPositionIndexes(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? badPositionIndex(i, i3, "start index") : (i2 < 0 || i2 > i3) ? badPositionIndex(i2, i3, "end index") : SQLite.lenientFormat("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static void checkState(boolean z) {
        if (z) {
            return;
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m();
    }

    public static final Object compatTransactionCoroutineExecute(RoomDatabase roomDatabase, Continuation continuation, Function1 function1) {
        return (roomDatabase.inCompatibilityMode() && roomDatabase.isOpenInternal$room_runtime() && roomDatabase.inTransaction()) ? function1.invoke(continuation) : continuation.getContext().get(RoomExternalOperationElement.INSTANCE) == null ? function1.invoke(continuation) : withTransactionContext(roomDatabase, continuation, function1);
    }

    public static Intent createMediaButtonIntentInternal(Context context, int i, Bundle bundle, String str, Class cls) {
        checkArgument(isSupportedKeyCode(i));
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setData(MediaLibrarySessionImpl.createSessionUri(str));
        intent.setComponent(new ComponentName(context, (Class<?>) cls));
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, i));
        return intent;
    }

    public static final long currentAbsoluteScrollOffset(PagerState pagerState) {
        return MathKt.roundToLong(pagerState.getCurrentPageOffsetFraction() * pagerState.getPageSizeWithSpacing$foundation()) + (pagerState.getCurrentPage() * pagerState.getPageSizeWithSpacing$foundation());
    }

    public static final float dot(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = CropImageView.DEFAULT_ASPECT_RATIO;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    public static final float dragGestureDelta(PagerState pagerState) {
        return pagerState.getLayoutInfo().orientation == Orientation.Horizontal ? Float.intBitsToFloat((int) (pagerState.m180getUpDownDifferenceF1C5BW0$foundation() >> 32)) : Float.intBitsToFloat((int) (pagerState.m180getUpDownDifferenceF1C5BW0$foundation() & 4294967295L));
    }

    public static final Integer findSubcompositionContextGroup$lambda$0$scanGroup(SlotReader slotReader, CompositionContext compositionContext, int i, int i2) {
        Integer numFindSubcompositionContextGroup$lambda$0$scanGroup;
        int[] iArr = slotReader.groups;
        while (true) {
            if (i >= i2) {
                return null;
            }
            int i3 = iArr[(i * 5) + 3] + i;
            if (slotReader.hasMark(i) && slotReader.groupKey(i) == 206 && Intrinsics.areEqual(slotReader.objectKey(i, iArr), ComposerKt.reference)) {
                Object objGroupGet = slotReader.groupGet(i, 0);
                RememberObserverHolder rememberObserverHolder = objGroupGet instanceof RememberObserverHolder ? (RememberObserverHolder) objGroupGet : null;
                Object wrapped = rememberObserverHolder != null ? rememberObserverHolder.getWrapped() : null;
                GapComposer.CompositionContextHolder compositionContextHolder = wrapped instanceof GapComposer.CompositionContextHolder ? (GapComposer.CompositionContextHolder) wrapped : null;
                if (compositionContextHolder != null && compositionContextHolder.ref == compositionContext) {
                    return Integer.valueOf(i);
                }
            }
            if (slotReader.containsMark(i) && (numFindSubcompositionContextGroup$lambda$0$scanGroup = findSubcompositionContextGroup$lambda$0$scanGroup(slotReader, compositionContext, i + 1, i3)) != null) {
                return Integer.valueOf(numFindSubcompositionContextGroup$lambda$0$scanGroup.intValue());
            }
            i = i3;
        }
    }

    public static final SavedStateRegistryOwner get(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
            SavedStateRegistryOwner savedStateRegistryOwner = tag instanceof SavedStateRegistryOwner ? (SavedStateRegistryOwner) tag : null;
            if (savedStateRegistryOwner != null) {
                return savedStateRegistryOwner;
            }
            Object parentOrViewTreeDisjointParent = DatabaseDao_Impl.AnonymousClass17.getParentOrViewTreeDisjointParent(view);
            view = parentOrViewTreeDisjointParent instanceof View ? (View) parentOrViewTreeDisjointParent : null;
        }
        return null;
    }

    public static String getNameForNavigator$navigation_common_release(Class cls) {
        LinkedHashMap linkedHashMap = NavigatorProvider.annotationNames;
        String strValue = (String) linkedHashMap.get(cls);
        if (strValue == null) {
            Navigator.Name name = (Navigator.Name) cls.getAnnotation(Navigator.Name.class);
            strValue = name != null ? name.value() : null;
            if (strValue == null || strValue.length() <= 0) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$1((Object) "No @Navigator.Name annotation found for ".concat(cls.getSimpleName()));
                return null;
            }
            linkedHashMap.put(cls, strValue);
        }
        strValue.getClass();
        return strValue;
    }

    public static final long getPositionInRoot(DrawResult drawResult) {
        DragEvent dragEvent = (DragEvent) drawResult.block;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        return (Float.floatToRawIntBits(x) << 32) | (Float.floatToRawIntBits(y) & 4294967295L);
    }

    public static boolean isNotTrailingByte(byte b) {
        return b > -65;
    }

    public static boolean isPunctuation$ui_text(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean isScrollingForward(PagerState pagerState, float f) {
        pagerState.getLayoutInfo().getClass();
        return !(((pagerState.isNotGestureAction$foundation() ? -f : dragGestureDelta(pagerState)) > CropImageView.DEFAULT_ASPECT_RATIO ? 1 : ((pagerState.isNotGestureAction$foundation() ? -f : dragGestureDelta(pagerState)) == CropImageView.DEFAULT_ASPECT_RATIO ? 0 : -1)) > 0);
    }

    public static boolean isSupportedKeyCode(int i) {
        return i == 87 || i == 88 || i == 86 || i == 90 || i == 89 || i == 85;
    }

    public static final Keyline lerp(Keyline keyline, Keyline keyline2, float f) {
        return new Keyline(LifecyclesKt.lerp(keyline.size, keyline2.size, f), LifecyclesKt.lerp(keyline.offset, keyline2.offset, f), LifecyclesKt.lerp(keyline.unadjustedOffset, keyline2.unadjustedOffset, f), f < 0.5f ? keyline.isFocal : keyline2.isFocal, f < 0.5f ? keyline.isAnchor : keyline2.isAnchor, (f < 0.5f ? keyline : keyline2).isPivot, LifecyclesKt.lerp(keyline.cutoff, keyline2.cutoff, f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List moveGroup(SlotWriter slotWriter, int i, SlotWriter slotWriter2, boolean z, boolean z2, boolean z3) {
        EmptyList emptyList;
        boolean z4;
        int i2;
        int i3;
        int iGroupSize = slotWriter.groupSize(i);
        int i4 = i + iGroupSize;
        int iDataIndex = slotWriter.dataIndex(slotWriter.groupIndexToAddress(i), slotWriter.groups);
        int iDataIndex2 = slotWriter.dataIndex(slotWriter.groupIndexToAddress(i4), slotWriter.groups);
        int i5 = iDataIndex2 - iDataIndex;
        boolean z5 = i >= 0 && (slotWriter.groups[(slotWriter.groupIndexToAddress(i) * 5) + 1] & 201326592) != 0;
        slotWriter2.insertGroups(iGroupSize);
        slotWriter2.insertSlots(i5, slotWriter2.currentGroup);
        if (slotWriter.groupGapStart < i4) {
            slotWriter.moveGroupGapTo(i4);
        }
        if (slotWriter.slotsGapStart < iDataIndex2) {
            slotWriter.moveSlotGapTo(iDataIndex2, i4);
        }
        int[] iArr = slotWriter2.groups;
        int i6 = slotWriter2.currentGroup;
        int i7 = i6 * 5;
        ArraysKt.copyInto(i7, i * 5, i4 * 5, slotWriter.groups, iArr);
        Object[] objArr = slotWriter2.slots;
        int i8 = slotWriter2.currentSlot;
        System.arraycopy(slotWriter.slots, iDataIndex, objArr, i8, i5);
        int i9 = slotWriter2.parent;
        iArr[i7 + 2] = i9;
        int i10 = i6 - i;
        int i11 = i6 + iGroupSize;
        int iDataIndex3 = i8 - slotWriter2.dataIndex(i6, iArr);
        int i12 = slotWriter2.slotsGapOwner;
        int i13 = slotWriter2.slotsGapLen;
        int length = objArr.length;
        boolean z6 = z5;
        int i14 = i12;
        int i15 = i6;
        while (i15 < i11) {
            if (i15 != i6) {
                int i16 = (i15 * 5) + 2;
                iArr[i16] = iArr[i16] + i10;
            }
            int[] iArr2 = iArr;
            int iDataIndex4 = slotWriter2.dataIndex(i15, iArr) + iDataIndex3;
            if (i14 < i15) {
                i2 = i6;
                i3 = 0;
            } else {
                i2 = i6;
                i3 = slotWriter2.slotsGapStart;
            }
            iArr2[(i15 * 5) + 4] = SlotWriter.dataIndexToDataAnchor(iDataIndex4, i3, i13, length);
            if (i15 == i14) {
                i14++;
            }
            i15++;
            i6 = i2;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        slotWriter2.slotsGapOwner = i14;
        int iLocationOf = SlotTableKt.locationOf(slotWriter.anchors, i, slotWriter.getSize$runtime());
        int iLocationOf2 = SlotTableKt.locationOf(slotWriter.anchors, i4, slotWriter.getSize$runtime());
        if (iLocationOf < iLocationOf2) {
            ArrayList arrayList = slotWriter.anchors;
            ArrayList arrayList2 = new ArrayList(iLocationOf2 - iLocationOf);
            for (int i17 = iLocationOf; i17 < iLocationOf2; i17++) {
                GapAnchor gapAnchor = (GapAnchor) arrayList.get(i17);
                gapAnchor.location += i10;
                arrayList2.add(gapAnchor);
            }
            slotWriter2.anchors.addAll(SlotTableKt.locationOf(slotWriter2.anchors, slotWriter2.currentGroup, slotWriter2.getSize$runtime()), arrayList2);
            arrayList.subList(iLocationOf, iLocationOf2).clear();
            emptyList = arrayList2;
        } else {
            emptyList = EmptyList.INSTANCE;
        }
        if (!emptyList.isEmpty()) {
            HashMap map = slotWriter.sourceInformationMap;
            HashMap map2 = slotWriter2.sourceInformationMap;
            if (map != null && map2 != null) {
                int size = emptyList.size();
                for (int i18 = 0; i18 < size; i18++) {
                }
            }
        }
        int i19 = slotWriter2.parent;
        slotWriter2.sourceInformationOf$runtime(i9);
        int iParent = slotWriter.parent(i, slotWriter.groups);
        if (!z3) {
            z4 = false;
        } else if (z) {
            boolean z7 = iParent >= 0;
            if (z7) {
                slotWriter.startGroup();
                slotWriter.advanceBy(iParent - slotWriter.currentGroup);
                slotWriter.startGroup();
            }
            slotWriter.advanceBy(i - slotWriter.currentGroup);
            boolean zRemoveGroup = slotWriter.removeGroup();
            if (z7) {
                slotWriter.skipToGroupEnd();
                slotWriter.endGroup();
                slotWriter.skipToGroupEnd();
                slotWriter.endGroup();
            }
            z4 = zRemoveGroup;
        } else {
            boolean zRemoveGroups = slotWriter.removeGroups(i, iGroupSize);
            slotWriter.removeSlots(iDataIndex, i5, i - 1);
            z4 = zRemoveGroups;
        }
        if (z4) {
            ComposerKt.composeImmediateRuntimeError("Unexpectedly removed anchors");
        }
        int i20 = slotWriter2.nodeCount;
        int i21 = iArr3[i7 + 1];
        slotWriter2.nodeCount = i20 + ((1073741824 & i21) != 0 ? 1 : i21 & 67108863);
        if (z2) {
            slotWriter2.currentGroup = i11;
            slotWriter2.currentSlot = i8 + i5;
        }
        if (z6) {
            slotWriter2.updateContainsMark(i9);
        }
        return emptyList;
    }

    public static final void polyFitLeastSquares(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException("At least one point must be provided");
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] fArr7 = fArr5[i9];
            float[] fArr8 = fArr4[i9];
            fArr8.getClass();
            fArr7.getClass();
            System.arraycopy(fArr8, 0, fArr7, 0, i);
            for (int i10 = 0; i10 < i9; i10++) {
                float[] fArr9 = fArr5[i10];
                float fDot = dot(fArr7, fArr9);
                for (int i11 = 0; i11 < i; i11++) {
                    fArr7[i11] = fArr7[i11] - (fArr9[i11] * fDot);
                }
            }
            float fSqrt = (float) Math.sqrt(dot(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f = 1.0f / fSqrt;
            for (int i12 = 0; i12 < i; i12++) {
                fArr7[i12] = fArr7[i12] * f;
            }
            float[] fArr10 = fArr6[i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr10[i13] = i13 < i9 ? CropImageView.DEFAULT_ASPECT_RATIO : dot(fArr7, fArr4[i13]);
                i13++;
            }
            i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float fDot2 = dot(fArr5[i14], fArr2);
            float[] fArr11 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    fDot2 -= fArr11[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = fDot2 / fArr11[i14];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readBuffer(SourceResponseBody sourceResponseBody, ContinuationImpl continuationImpl) throws Exception {
        UtilsKt$readBuffer$1 utilsKt$readBuffer$1;
        SourceResponseBody sourceResponseBody2;
        Throwable th;
        Buffer buffer;
        if (continuationImpl instanceof UtilsKt$readBuffer$1) {
            utilsKt$readBuffer$1 = (UtilsKt$readBuffer$1) continuationImpl;
            int i = utilsKt$readBuffer$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                utilsKt$readBuffer$1.label = i - Integer.MIN_VALUE;
            } else {
                utilsKt$readBuffer$1 = new UtilsKt$readBuffer$1(continuationImpl);
            }
        }
        Object obj = utilsKt$readBuffer$1.result;
        int i2 = utilsKt$readBuffer$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            buffer = utilsKt$readBuffer$1.L$3;
            sourceResponseBody2 = utilsKt$readBuffer$1.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                StringsKt__IndentKt.closeFinally(sourceResponseBody2, null);
                return buffer;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    StringsKt__IndentKt.closeFinally(sourceResponseBody2, th);
                    throw th3;
                }
            }
        }
        ResultKt.throwOnFailure(obj);
        try {
            Buffer buffer2 = new Buffer();
            utilsKt$readBuffer$1.L$1 = sourceResponseBody;
            utilsKt$readBuffer$1.L$3 = buffer2;
            utilsKt$readBuffer$1.label = 1;
            sourceResponseBody.source.readAll(buffer2);
            Unit unit = Unit.INSTANCE;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (unit == coroutineSingletons) {
                return coroutineSingletons;
            }
            sourceResponseBody2 = sourceResponseBody;
            buffer = buffer2;
            StringsKt__IndentKt.closeFinally(sourceResponseBody2, null);
            return buffer;
        } catch (Throwable th4) {
            sourceResponseBody2 = sourceResponseBody;
            th = th4;
            throw th;
        }
    }

    public static final List readForeignKeyFieldMappings(SQLiteStatement sQLiteStatement) {
        int iColumnIndexOf = LifecyclesKt.columnIndexOf(sQLiteStatement, "id");
        int iColumnIndexOf2 = LifecyclesKt.columnIndexOf(sQLiteStatement, "seq");
        int iColumnIndexOf3 = LifecyclesKt.columnIndexOf(sQLiteStatement, "from");
        int iColumnIndexOf4 = LifecyclesKt.columnIndexOf(sQLiteStatement, "to");
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__IterablesKt.createListBuilder();
        while (sQLiteStatement.step()) {
            listBuilderCreateListBuilder.add(new ForeignKeyWithSequence((int) sQLiteStatement.getLong(iColumnIndexOf), (int) sQLiteStatement.getLong(iColumnIndexOf2), sQLiteStatement.getText(iColumnIndexOf3), sQLiteStatement.getText(iColumnIndexOf4)));
        }
        return CollectionsKt.sorted(CollectionsKt__IterablesKt.build(listBuilderCreateListBuilder));
    }

    public static final TableInfo.Index readIndex(SQLiteConnection sQLiteConnection, String str, boolean z) throws Exception {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iColumnIndexOf = LifecyclesKt.columnIndexOf(sQLiteStatementPrepare, "seqno");
            int iColumnIndexOf2 = LifecyclesKt.columnIndexOf(sQLiteStatementPrepare, "cid");
            int iColumnIndexOf3 = LifecyclesKt.columnIndexOf(sQLiteStatementPrepare, ContentDisposition.Parameters.Name);
            int iColumnIndexOf4 = LifecyclesKt.columnIndexOf(sQLiteStatementPrepare, "desc");
            if (iColumnIndexOf != -1 && iColumnIndexOf2 != -1 && iColumnIndexOf3 != -1 && iColumnIndexOf4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (sQLiteStatementPrepare.step()) {
                    if (((int) sQLiteStatementPrepare.getLong(iColumnIndexOf2)) >= 0) {
                        int i = (int) sQLiteStatementPrepare.getLong(iColumnIndexOf);
                        String text = sQLiteStatementPrepare.getText(iColumnIndexOf3);
                        String str2 = sQLiteStatementPrepare.getLong(iColumnIndexOf4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i), text);
                        linkedHashMap2.put(Integer.valueOf(i), str2);
                    }
                }
                List listSortedWith = CollectionsKt.sortedWith(linkedHashMap.entrySet(), new ColorCutQuantizer.AnonymousClass1((byte) 1));
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                Iterator it = listSortedWith.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List list = CollectionsKt.toList(arrayList);
                List listSortedWith2 = CollectionsKt.sortedWith(linkedHashMap2.entrySet(), new ColorCutQuantizer.AnonymousClass1((byte) 2));
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith2, 10));
                Iterator it2 = listSortedWith2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                TableInfo.Index index = new TableInfo.Index(str, z, list, CollectionsKt.toList(arrayList2));
                StringsKt__IndentKt.closeFinally(sQLiteStatementPrepare, null);
                return index;
            }
            StringsKt__IndentKt.closeFinally(sQLiteStatementPrepare, null);
            return null;
        } finally {
        }
    }

    public static final Object runBlockingUninterruptible(Function2 function2) {
        Thread.interrupted();
        return AwaitKt.runBlockingK(EmptyCoroutineContext.INSTANCE, new DownloadUtil.AnonymousClass2((Object) function2, (Continuation) null, (byte) 6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean sniff(DefaultExtractorInput defaultExtractorInput, boolean z) {
        int i;
        ParsableByteArray parsableByteArray = new ParsableByteArray(16);
        boolean z2 = true;
        while (true) {
            parsableByteArray.reset(8);
            if (!defaultExtractorInput.peekFully(parsableByteArray.data, 0, 8, true)) {
                break;
            }
            long unsignedInt = parsableByteArray.readUnsignedInt();
            int i2 = parsableByteArray.readInt();
            if (unsignedInt != 1) {
                i = 8;
            } else {
                if (!defaultExtractorInput.peekFully(parsableByteArray.data, 8, 8, true)) {
                    break;
                }
                unsignedInt = parsableByteArray.readUnsignedLongToLong();
                i = 16;
            }
            long j = i;
            if (unsignedInt < j) {
                break;
            }
            int i3 = (int) (unsignedInt - j);
            if (z2) {
                if (i2 != 1718909296 || i3 < 8) {
                    break;
                }
                parsableByteArray.reset(4);
                defaultExtractorInput.peekFully(parsableByteArray.data, 0, 4, false);
                if (parsableByteArray.readInt() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                defaultExtractorInput.advancePeekPosition(i3 - 4, false);
                z2 = false;
            } else {
                if (i2 == 1836086884) {
                    break;
                }
                if (i3 != 0) {
                    defaultExtractorInput.advancePeekPosition(i3, false);
                }
            }
        }
        return true;
    }

    public static int toActivityTransitResId(Context context, int i) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(android.R.style.Animation.Activity, new int[]{i});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static final ExtractedText toExtractedText(TextFieldValue textFieldValue) {
        ExtractedText extractedText = new ExtractedText();
        String str = textFieldValue.annotatedString.text;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = textFieldValue.selection;
        extractedText.selectionStart = TextRange.m744getMinimpl(j);
        extractedText.selectionEnd = TextRange.m743getMaximpl(j);
        extractedText.flags = !StringsKt.contains$default(textFieldValue.annotatedString.text, '\n') ? 1 : 0;
        return extractedText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.runtime.tooling.ReaderTraceBuilder, androidx.media3.extractor.flv.TagPayloadReader] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final ArrayList traceForGroup(SlotReader slotReader, int i, Integer num) {
        ?? readerTraceBuilder = new ReaderTraceBuilder((byte) 0, slotReader);
        int iParent = slotReader.parent(i);
        GapAnchor gapAnchorAnchor = slotReader.anchor(i);
        while (i >= 0) {
            readerTraceBuilder.processEdge(slotReader.groupKey(i), slotReader.hasObjectKey(i) ? slotReader.objectKey(i, slotReader.groups) : Composer.Companion.Empty, slotReader.table.sourceInformationOf(i), num);
            if (iParent >= 0) {
                GapAnchor gapAnchor = gapAnchorAnchor;
                gapAnchorAnchor = slotReader.anchor(iParent);
                i = iParent;
                iParent = slotReader.parent(iParent);
                num = gapAnchor;
            } else {
                i = iParent;
                num = gapAnchorAnchor;
            }
        }
        return (ArrayList) readerTraceBuilder.output;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Selection.AnchorInfo updateSelectionBoundary(final MediaSessionImpl$1 mediaSessionImpl$1, final GapBuffer gapBuffer, Selection.AnchorInfo anchorInfo) {
        int i = gapBuffer.gapStart;
        int i2 = gapBuffer.capacity;
        boolean z = mediaSessionImpl$1.val$callOnPlayerInteractionFinished;
        final int i3 = z ? i2 : i;
        TextLayoutResult textLayoutResult = (TextLayoutResult) gapBuffer.buffer;
        int i4 = gapBuffer.gapEnd;
        HomeScreenKt$$ExternalSyntheticLambda57 homeScreenKt$$ExternalSyntheticLambda57 = new HomeScreenKt$$ExternalSyntheticLambda57(gapBuffer, i3, (byte) 1);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Lazy lazy = ResultKt.lazy(lazyThreadSafetyMode, homeScreenKt$$ExternalSyntheticLambda57);
        final int i5 = z ? i : i2;
        Lazy lazy2 = ResultKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustmentKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                GapBuffer gapBuffer2 = gapBuffer;
                TextLayoutResult textLayoutResult2 = (TextLayoutResult) gapBuffer2.buffer;
                int iIntValue = ((Number) lazy.getValue()).intValue();
                MediaSessionImpl$1 mediaSessionImpl$12 = mediaSessionImpl$1;
                boolean z2 = mediaSessionImpl$12.val$callOnPlayerInteractionFinished;
                boolean z3 = mediaSessionImpl$12.getCrossStatus() == CrossStatus.CROSSED;
                int i6 = i3;
                long jM736getWordBoundaryjx7JFs = textLayoutResult2.m736getWordBoundaryjx7JFs(i6);
                MultiParagraph multiParagraph = textLayoutResult2.multiParagraph;
                int i7 = TextRange.$r8$clinit;
                int lineStart = (int) (jM736getWordBoundaryjx7JFs >> 32);
                int i8 = multiParagraph.lineCount;
                if (multiParagraph.getLineForOffset(lineStart) != iIntValue) {
                    lineStart = iIntValue >= i8 ? textLayoutResult2.getLineStart(i8 - 1) : textLayoutResult2.getLineStart(iIntValue);
                }
                int lineEnd = (int) (jM736getWordBoundaryjx7JFs & 4294967295L);
                if (multiParagraph.getLineForOffset(lineEnd) != iIntValue) {
                    lineEnd = iIntValue >= i8 ? multiParagraph.getLineEnd(i8 - 1, false) : multiParagraph.getLineEnd(iIntValue, false);
                }
                int i9 = i5;
                if (lineStart == i9) {
                    return gapBuffer2.anchorForOffset(lineEnd);
                }
                if (lineEnd == i9) {
                    return gapBuffer2.anchorForOffset(lineStart);
                }
                if (!(z2 ^ z3) ? i6 >= lineStart : i6 > lineEnd) {
                    lineStart = lineEnd;
                }
                return gapBuffer2.anchorForOffset(lineStart);
            }
        });
        if (1 != anchorInfo.selectableId) {
            return (Selection.AnchorInfo) lazy2.getValue();
        }
        if (i3 == i4) {
            return anchorInfo;
        }
        if (((Number) lazy.getValue()).intValue() != textLayoutResult.multiParagraph.getLineForOffset(i4)) {
            return (Selection.AnchorInfo) lazy2.getValue();
        }
        int i6 = anchorInfo.offset;
        long jM736getWordBoundaryjx7JFs = textLayoutResult.m736getWordBoundaryjx7JFs(i6);
        if (i4 != -1) {
            if (i3 != i4) {
                CrossStatus crossStatus = CrossStatus.CROSSED;
                if (((z ? 1 : 0) ^ ((i2 < i ? CrossStatus.NOT_CROSSED : i2 > i ? crossStatus : CrossStatus.COLLAPSED) != crossStatus ? (byte) 0 : (byte) 1)) == 0) {
                }
            }
            return gapBuffer.anchorForOffset(i3);
        }
        int i7 = TextRange.$r8$clinit;
        return (i6 == ((int) (jM736getWordBoundaryjx7JFs >> 32)) || i6 == ((int) (jM736getWordBoundaryjx7JFs & 4294967295L))) ? (Selection.AnchorInfo) lazy2.getValue() : gapBuffer.anchorForOffset(i3);
    }

    public static final ViewModel viewModel(ClassReference classReference, ViewModelStoreOwner viewModelStoreOwner, ViewModelProvider$Factory viewModelProvider$Factory, CreationExtras creationExtras, Composer composer) {
        if (viewModelProvider$Factory == null) {
            viewModelProvider$Factory = ViewModelKt.getViewModelProviderFactory(viewModelStoreOwner);
        }
        viewModelProvider$Factory.getClass();
        creationExtras.getClass();
        ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
        viewModelStore.getClass();
        Dispatcher dispatcher = new Dispatcher(viewModelStore, viewModelProvider$Factory, creationExtras);
        String qualifiedName = classReference.getQualifiedName();
        if (qualifiedName != null) {
            return dispatcher.getViewModel$lifecycle_viewmodel(classReference, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public static final Object withTransactionContext(RoomDatabase roomDatabase, Continuation continuation, Function1 function1) {
        TransactionExecutor transactionExecutor;
        RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1 roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1 = new RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1(function1, null);
        TransactionElement transactionElement = (TransactionElement) continuation.getContext().get(TransactionElement.Key);
        CoroutineDispatcher coroutineDispatcher = transactionElement != null ? transactionElement.transactionDispatcher : null;
        if (coroutineDispatcher != null) {
            return AwaitKt.withContext(coroutineDispatcher, roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1, continuation);
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, Okio__OkioKt.intercepted(continuation));
        cancellableContinuationImpl.initCancellability();
        try {
            transactionExecutor = roomDatabase.internalTransactionExecutor;
        } catch (RejectedExecutionException e) {
            cancellableContinuationImpl.cancel(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
        if (transactionExecutor != null) {
            transactionExecutor.execute(new RequestExecutor$ReplyRunnable(cancellableContinuationImpl, roomDatabase, roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1));
            return cancellableContinuationImpl.getResult();
        }
        Intrinsics.throwUninitializedPropertyAccessException("internalTransactionExecutor");
        throw null;
    }

    public boolean casListeners(AbstractResolvableFuture abstractResolvableFuture, AbstractResolvableFuture.Listener listener, AbstractResolvableFuture.Listener listener2) {
        synchronized (abstractResolvableFuture) {
            try {
                if (abstractResolvableFuture.listeners != listener) {
                    return false;
                }
                abstractResolvableFuture.listeners = listener2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean casValue(AbstractResolvableFuture abstractResolvableFuture, Object obj, Object obj2) {
        synchronized (abstractResolvableFuture) {
            try {
                if (abstractResolvableFuture.value != obj) {
                    return false;
                }
                abstractResolvableFuture.value = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean casWaiters(AbstractResolvableFuture abstractResolvableFuture, AbstractResolvableFuture.Waiter waiter, AbstractResolvableFuture.Waiter waiter2) {
        synchronized (abstractResolvableFuture) {
            try {
                if (abstractResolvableFuture.waiters != waiter) {
                    return false;
                }
                abstractResolvableFuture.waiters = waiter2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void putNext(AbstractResolvableFuture.Waiter waiter, AbstractResolvableFuture.Waiter waiter2) {
        waiter.next = waiter2;
    }

    public void putThread(AbstractResolvableFuture.Waiter waiter, Thread thread) {
        waiter.thread = thread;
    }

    public static void checkNotNull(Object obj) {
        obj.getClass();
    }

    public static void checkState(String str, boolean z) {
        if (z) {
            return;
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$2(str);
    }

    public static void checkArgument(String str, boolean z) {
        if (z) {
            return;
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1(str);
    }

    public static void checkArgument(String str, int i, boolean z) {
        if (z) {
            return;
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1(SQLite.lenientFormat(str, Integer.valueOf(i)));
    }

    public static void checkArgument(long j, String str, boolean z) {
        if (z) {
            return;
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1(SQLite.lenientFormat(str, Long.valueOf(j)));
    }

    public static void checkArgument(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1(SQLite.lenientFormat(str, obj));
    }

    public static void checkArgument(boolean z) {
        if (z) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m();
    }
}
