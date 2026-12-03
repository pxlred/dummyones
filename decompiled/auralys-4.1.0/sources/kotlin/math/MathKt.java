package kotlin.math;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.collection.IntListKt;
import androidx.collection.MutableIntList;
import androidx.collection.internal.Lock;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.ScrollState$$ExternalSyntheticLambda0;
import androidx.compose.foundation.gestures.BringIntoViewSpec;
import androidx.compose.foundation.gestures.BringIntoViewSpec_androidKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.Arrangement$Horizontal;
import androidx.compose.foundation.layout.Arrangement$Vertical;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.OffsetKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListBeyondBoundsState;
import androidx.compose.foundation.lazy.LazyListKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.CacheWindowLogic;
import androidx.compose.foundation.lazy.layout.CachedItem;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScopeImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.StickyItemsPlacement$Companion;
import androidx.compose.foundation.pager.DefaultPagerBringIntoViewSpec;
import androidx.compose.foundation.pager.DefaultPagerNestedScrollConnection;
import androidx.compose.foundation.pager.PageSize;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerState$scrollToPage$2;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.ScrimKt$Scrim$dismissModifier$1$1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.GapComposer$$ExternalSyntheticLambda0;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.autofill.AndroidContentType;
import androidx.compose.ui.autofill.ContentType;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.ParagraphInfo;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.DensityWithConverter;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.LinearFontScaleConverter;
import androidx.compose.ui.unit.fontscaling.FontScaleConverter;
import androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory;
import androidx.core.os.BuildCompat;
import androidx.core.os.BundleCompat$Api33Impl;
import androidx.core.provider.CallbackWrapper;
import androidx.customview.poolingcontainer.PoolingContainerListenerHolder;
import androidx.emoji2.text.EmojiProcessor;
import androidx.emoji2.text.flatbuffer.MetadataList;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.lifecycle.ViewModelProvider$Factory;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactory;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceInputStream;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.exoplayer.drm.MediaDrmCallback$Response;
import androidx.media3.exoplayer.drm.MediaDrmCallbackException;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.navigation.NavControllerViewModel;
import androidx.navigation.NavControllerViewModelKt;
import androidx.navigation.NavHostController;
import androidx.navigation.NavigatorProvider;
import androidx.navigation.compose.ComposeNavGraphNavigator;
import androidx.navigation.compose.ComposeNavigator;
import androidx.navigation.compose.DialogNavigator;
import androidx.navigation.internal.NavControllerImpl;
import androidx.room.PooledConnection;
import androidx.room.RoomDatabase$$ExternalSyntheticLambda2;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import coil3.decode.FileImageSource;
import coil3.disk.RealDiskCache;
import coil3.size.Scale;
import coil3.size.Size;
import coil3.size.SizeKt;
import coil3.util.FileSystemsKt;
import coil3.util.UtilsKt;
import coil3.util.Utils_androidKt;
import com.google.common.io.ByteStreams;
import com.google.common.math.IntMath;
import com.google.common.math.LongMath$1;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda29;
import com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda67;
import com.metrolist.music.utils.DataStoreKt$dataStore$2$2;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import dagger.hilt.android.internal.lifecycle.HiltViewModelFactory;
import io.ktor.http.HttpHeaders;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.utils.io.ByteChannelKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty0;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Dispatcher;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.http.StatusLine;
import okio.FileSystem;
import okio.Okio__OkioKt;
import okio.Path;

/* loaded from: classes.dex */
public abstract class MathKt {
    public static final AndroidContentType ContentType(String str) {
        return new AndroidContentType(CharsKt.setOf(str));
    }

    public static final DensityWithConverter Density(Context context) {
        float f = context.getResources().getConfiguration().fontScale;
        float f2 = context.getResources().getDisplayMetrics().density;
        FontScaleConverter fontScaleConverterForScale = FontScaleConverterFactory.forScale(f);
        if (fontScaleConverterForScale == null) {
            fontScaleConverterForScale = new LinearFontScaleConverter(f);
        }
        return new DensityWithConverter(f2, f, fontScaleConverterForScale);
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0133  */
    /* renamed from: HorizontalPager-IOMxRjY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1872HorizontalPagerIOMxRjY(final PagerState pagerState, final Modifier modifier, final PaddingValuesImpl paddingValuesImpl, PageSize pageSize, int i, final float f, Alignment.Vertical vertical, SnapFlingBehavior snapFlingBehavior, boolean z, NestedScrollConnection nestedScrollConnection, SnapPosition snapPosition, AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, BringIntoViewSpec bringIntoViewSpec, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i2, final int i3) {
        int i4;
        PageSize pageSize2;
        int i5;
        int i6;
        SnapFlingBehavior snapFlingBehavior2;
        int i7;
        boolean z2;
        int i8;
        int i9;
        int i10;
        BringIntoViewSpec bringIntoViewSpec2;
        int i11;
        final Alignment.Vertical vertical2;
        final boolean z3;
        final NestedScrollConnection nestedScrollConnection2;
        final SnapFlingBehavior snapFlingBehavior3;
        final BringIntoViewSpec bringIntoViewSpec3;
        final SnapPosition snapPosition2;
        final int i12;
        final PageSize pageSize3;
        final AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Alignment.Vertical vertical3;
        int i13;
        Orientation orientation;
        PagerState pagerState2;
        SnapFlingBehavior snapFlingBehaviorFlingBehavior;
        boolean z4;
        SnapPosition snapPosition3;
        SnapFlingBehavior snapFlingBehavior4;
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect3;
        BringIntoViewSpec bringIntoViewSpec4;
        int i14;
        int i15;
        int i16;
        boolean z5;
        SnapPosition snapPosition4;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1864473085);
        if ((i2 & 6) == 0) {
            i4 = (gapComposer.changed(pagerState) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gapComposer.changed(modifier) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gapComposer.changed(paddingValuesImpl) ? 256 : 128;
        }
        int i17 = i3 & 8;
        if (i17 != 0) {
            i4 |= 3072;
        } else {
            if ((i2 & 3072) == 0) {
                pageSize2 = pageSize;
                i4 |= gapComposer.changed(pageSize2) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else {
                if ((i2 & 24576) == 0) {
                    i6 = i;
                    i4 |= gapComposer.changed(i6) ? 16384 : 8192;
                }
                if ((i2 & 196608) == 0) {
                    i4 |= gapComposer.changed(f) ? 131072 : 65536;
                }
                int i18 = i4 | 1572864;
                if ((i2 & 12582912) == 0) {
                    if ((i3 & 128) == 0) {
                        snapFlingBehavior2 = snapFlingBehavior;
                        int i19 = gapComposer.changed(snapFlingBehavior2) ? 8388608 : 4194304;
                        i18 |= i19;
                    } else {
                        snapFlingBehavior2 = snapFlingBehavior;
                    }
                    i18 |= i19;
                } else {
                    snapFlingBehavior2 = snapFlingBehavior;
                }
                i7 = i3 & 256;
                if (i7 != 0) {
                    i18 |= 100663296;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i2 & 100663296) == 0) {
                        i18 |= gapComposer.changed(z2) ? 67108864 : 33554432;
                    }
                }
                i8 = i18 | 805306368;
                i9 = i3 & 4096;
                if (i9 != 0) {
                    i10 = 197014;
                } else {
                    i10 = 196630 | (gapComposer.changed(snapPosition) ? 256 : 128);
                }
                int i20 = i10 | 1024;
                if ((i3 & 16384) == 0) {
                    bringIntoViewSpec2 = bringIntoViewSpec;
                    int i21 = gapComposer.changed(bringIntoViewSpec2) ? 16384 : 8192;
                    i11 = i20 | i21;
                    boolean z6 = true;
                    if (gapComposer.shouldExecute(i8 & 1, (i8 & 306783379) == 306783378 || (74899 & i11) != 74898)) {
                        gapComposer.skipToGroupEnd();
                        vertical2 = vertical;
                        z3 = z;
                        nestedScrollConnection2 = nestedScrollConnection;
                        snapFlingBehavior3 = snapFlingBehavior2;
                        bringIntoViewSpec3 = bringIntoViewSpec2;
                        snapPosition2 = snapPosition;
                        i12 = i6;
                        pageSize3 = pageSize2;
                        androidEdgeEffectOverscrollEffect2 = androidEdgeEffectOverscrollEffect;
                    } else {
                        gapComposer.startDefaults();
                        int i22 = i2 & 1;
                        Orientation orientation2 = Orientation.Horizontal;
                        if (i22 == 0 || gapComposer.getDefaultsInvalid()) {
                            if (i17 != 0) {
                                pageSize2 = PageSize.Fill.INSTANCE;
                            }
                            int i23 = i5 != 0 ? 0 : i6;
                            vertical3 = Alignment.Companion.CenterVertically;
                            if ((i3 & 128) != 0) {
                                i13 = i11;
                                orientation = orientation2;
                                pagerState2 = pagerState;
                                snapFlingBehaviorFlingBehavior = IntMath.flingBehavior(pagerState2, null, null, gapComposer, (i8 & 14) | 196608, 30);
                                i8 &= -29360129;
                            } else {
                                i13 = i11;
                                orientation = orientation2;
                                pagerState2 = pagerState;
                                snapFlingBehaviorFlingBehavior = snapFlingBehavior2;
                            }
                            boolean z7 = i7 != 0 ? true : z;
                            int i24 = (i8 & 14) | 432;
                            LayoutDirection layoutDirection = (LayoutDirection) gapComposer.consume(CompositionLocalsKt.LocalLayoutDirection);
                            SnapFlingBehavior snapFlingBehavior5 = snapFlingBehaviorFlingBehavior;
                            boolean zChanged = ((((i24 & 14) ^ 6) > 4 && gapComposer.changed(pagerState2)) || (i24 & 6) == 4) | gapComposer.changed(layoutDirection.ordinal());
                            Object objRememberedValue = gapComposer.rememberedValue();
                            Object obj = Composer.Companion.Empty;
                            if (zChanged || objRememberedValue == obj) {
                                objRememberedValue = new DefaultPagerNestedScrollConnection(pagerState2, orientation, layoutDirection);
                                gapComposer.updateRememberedValue(objRememberedValue);
                            }
                            DefaultPagerNestedScrollConnection defaultPagerNestedScrollConnection = (DefaultPagerNestedScrollConnection) objRememberedValue;
                            SnapPosition snapPosition5 = i9 != 0 ? SnapPosition.Start.INSTANCE : snapPosition;
                            AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffectRememberOverscrollEffect = OverscrollKt.rememberOverscrollEffect(gapComposer);
                            int i25 = i13 & (-7281);
                            if ((i3 & 16384) != 0) {
                                int i26 = (i8 & 14) | 48;
                                BringIntoViewSpec bringIntoViewSpec5 = (BringIntoViewSpec) gapComposer.consume(BringIntoViewSpec_androidKt.LocalBringIntoViewSpec);
                                LayoutDirection layoutDirection2 = (LayoutDirection) gapComposer.consume(CompositionLocalsKt.LocalLayoutDirection);
                                z4 = z7;
                                snapPosition3 = snapPosition5;
                                if ((((i26 & 14) ^ 6) <= 4 || !gapComposer.changed(pagerState2)) && (i26 & 6) != 4) {
                                    z6 = false;
                                }
                                boolean zChanged2 = z6 | gapComposer.changed(bringIntoViewSpec5) | gapComposer.changed(layoutDirection2.ordinal());
                                Object objRememberedValue2 = gapComposer.rememberedValue();
                                if (zChanged2 || objRememberedValue2 == obj) {
                                    objRememberedValue2 = new DefaultPagerBringIntoViewSpec(pagerState2, bringIntoViewSpec5, layoutDirection2);
                                    gapComposer.updateRememberedValue(objRememberedValue2);
                                }
                                DefaultPagerBringIntoViewSpec defaultPagerBringIntoViewSpec = (DefaultPagerBringIntoViewSpec) objRememberedValue2;
                                snapFlingBehavior4 = snapFlingBehavior5;
                                nestedScrollConnection2 = defaultPagerNestedScrollConnection;
                                bringIntoViewSpec4 = defaultPagerBringIntoViewSpec;
                                i15 = i13 & (-64625);
                                androidEdgeEffectOverscrollEffect3 = androidEdgeEffectOverscrollEffectRememberOverscrollEffect;
                                i14 = i23;
                            } else {
                                z4 = z7;
                                snapPosition3 = snapPosition5;
                                snapFlingBehavior4 = snapFlingBehavior5;
                                nestedScrollConnection2 = defaultPagerNestedScrollConnection;
                                androidEdgeEffectOverscrollEffect3 = androidEdgeEffectOverscrollEffectRememberOverscrollEffect;
                                bringIntoViewSpec4 = bringIntoViewSpec2;
                                i14 = i23;
                                i15 = i25;
                            }
                            i16 = i8;
                            z5 = z4;
                            snapPosition4 = snapPosition3;
                        } else {
                            gapComposer.skipToGroupEnd();
                            if ((i3 & 128) != 0) {
                                i8 &= -29360129;
                            }
                            i15 = i11 & (-7281);
                            if ((i3 & 16384) != 0) {
                                i15 = i11 & (-64625);
                            }
                            vertical3 = vertical;
                            nestedScrollConnection2 = nestedScrollConnection;
                            snapPosition4 = snapPosition;
                            androidEdgeEffectOverscrollEffect3 = androidEdgeEffectOverscrollEffect;
                            i14 = i6;
                            snapFlingBehavior4 = snapFlingBehavior2;
                            z5 = z2;
                            bringIntoViewSpec4 = bringIntoViewSpec2;
                            orientation = orientation2;
                            i16 = i8;
                        }
                        gapComposer.endDefaults();
                        int i27 = i16 >> 6;
                        int i28 = i16 << 12;
                        PageSize pageSize4 = pageSize2;
                        Alignment.Vertical vertical4 = vertical3;
                        SizeKt.m861PagerWMpiP2s(modifier, pagerState, paddingValuesImpl, orientation, snapFlingBehavior4, z5, androidEdgeEffectOverscrollEffect3, i14, f, pageSize4, nestedScrollConnection2, Alignment.Companion.CenterHorizontally, vertical4, snapPosition4, bringIntoViewSpec4, composableLambdaImpl, gapComposer, (i16 & 896) | ((i16 >> 3) & 14) | 24576 | ((i16 << 3) & 112) | ((i16 >> 18) & 7168) | (i27 & 458752) | (i27 & 3670016) | (i28 & 234881024) | (i28 & 1879048192), ((i15 << 9) & 458752) | ((i16 >> 9) & 14) | 3456 | (i27 & 57344) | ((i15 << 6) & 3670016) | 12582912);
                        gapComposer = gapComposer;
                        snapFlingBehavior3 = snapFlingBehavior4;
                        pageSize3 = pageSize4;
                        snapPosition2 = snapPosition4;
                        bringIntoViewSpec3 = bringIntoViewSpec4;
                        z3 = z5;
                        i12 = i14;
                        vertical2 = vertical4;
                        androidEdgeEffectOverscrollEffect2 = androidEdgeEffectOverscrollEffect3;
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.pager.PagerKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                int iUpdateChangedFlags = Stack.updateChangedFlags(i2 | 1);
                                MathKt.m1872HorizontalPagerIOMxRjY(pagerState, modifier, paddingValuesImpl, pageSize3, i12, f, vertical2, snapFlingBehavior3, z3, nestedScrollConnection2, snapPosition2, androidEdgeEffectOverscrollEffect2, bringIntoViewSpec3, composableLambdaImpl, (Composer) obj2, iUpdateChangedFlags, i3);
                                return Unit.INSTANCE;
                            }
                        };
                        return;
                    }
                    return;
                }
                bringIntoViewSpec2 = bringIntoViewSpec;
                i11 = i20 | i21;
                boolean z62 = true;
                if (gapComposer.shouldExecute(i8 & 1, (i8 & 306783379) == 306783378 || (74899 & i11) != 74898)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            i6 = i;
            if ((i2 & 196608) == 0) {
            }
            int i182 = i4 | 1572864;
            if ((i2 & 12582912) == 0) {
            }
            i7 = i3 & 256;
            if (i7 != 0) {
            }
            i8 = i182 | 805306368;
            i9 = i3 & 4096;
            if (i9 != 0) {
            }
            int i202 = i10 | 1024;
            if ((i3 & 16384) == 0) {
            }
            i11 = i202 | i21;
            boolean z622 = true;
            if (gapComposer.shouldExecute(i8 & 1, (i8 & 306783379) == 306783378 || (74899 & i11) != 74898)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        pageSize2 = pageSize;
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        i6 = i;
        if ((i2 & 196608) == 0) {
        }
        int i1822 = i4 | 1572864;
        if ((i2 & 12582912) == 0) {
        }
        i7 = i3 & 256;
        if (i7 != 0) {
        }
        i8 = i1822 | 805306368;
        i9 = i3 & 4096;
        if (i9 != 0) {
        }
        int i2022 = i10 | 1024;
        if ((i3 & 16384) == 0) {
        }
        i11 = i2022 | i21;
        boolean z6222 = true;
        if (gapComposer.shouldExecute(i8 & 1, (i8 & 306783379) == 306783378 || (74899 & i11) != 74898)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    public static FileImageSource ImageSource$default(Path path, FileSystem fileSystem, String str, RealDiskCache.RealSnapshot realSnapshot, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            realSnapshot = null;
        }
        return new FileImageSource(path, fileSystem, str, realSnapshot);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x025d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0385 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LazyList(Modifier modifier, final LazyListState lazyListState, final PaddingValues paddingValues, final boolean z, final FlingBehavior flingBehavior, final boolean z2, final AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, Alignment.Horizontal horizontal, Arrangement$Vertical arrangement$Vertical, Alignment.Vertical vertical, Arrangement$Horizontal arrangement$Horizontal, final Function1 function1, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        Modifier modifier2;
        LazyListState lazyListState2;
        GapComposer gapComposer;
        final Alignment.Horizontal horizontal2;
        final Arrangement$Vertical arrangement$Vertical2;
        final Alignment.Vertical vertical2;
        final Arrangement$Horizontal arrangement$Horizontal2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        int i8;
        Alignment.Horizontal horizontal3;
        Arrangement$Vertical arrangement$Vertical3;
        final Alignment.Vertical vertical3;
        int i9;
        final Arrangement$Horizontal arrangement$Horizontal3;
        MutableState mutableStateRememberUpdatedState;
        boolean z3;
        Object objRememberedValue;
        NeverEqualPolicy neverEqualPolicy;
        final KProperty0 kProperty0;
        boolean z4;
        Object objRememberedValue2;
        Object objRememberedValue3;
        final CoroutineScope coroutineScope;
        final GraphicsContext graphicsContext;
        final CachedItem.NoKey noKey;
        boolean zChanged;
        Object obj;
        GapComposer gapComposer2;
        final LazyListState lazyListState3;
        int i10;
        boolean z5;
        KProperty0 kProperty02;
        Arrangement$Vertical arrangement$Vertical4;
        Arrangement$Horizontal arrangement$Horizontal4;
        Modifier modifierLazyLayoutBeyondBoundsModifier;
        boolean z6;
        Object objRememberedValue4;
        GapComposer gapComposer3 = (GapComposer) composer;
        gapComposer3.startRestartGroup(924924659);
        if ((i & 6) == 0) {
            i4 = (gapComposer3.changed(modifier) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= gapComposer3.changed(lazyListState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= gapComposer3.changed(paddingValues) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= gapComposer3.changed(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= gapComposer3.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= gapComposer3.changed(flingBehavior) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= gapComposer3.changed(z2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= gapComposer3.changed(androidEdgeEffectOverscrollEffect) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= 33554432;
        }
        int i11 = i3 & 512;
        if (i11 != 0) {
            i4 |= 805306368;
        } else if ((i & 805306368) == 0) {
            i4 |= gapComposer3.changed(horizontal) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
        }
        int i12 = i3 & 1024;
        if (i12 != 0) {
            i6 = i2 | 6;
            i5 = i4;
        } else if ((i2 & 6) == 0) {
            i5 = i4;
            i6 = i2 | (gapComposer3.changed(arrangement$Vertical) ? 4 : 2);
        } else {
            i5 = i4;
            i6 = i2;
        }
        int i13 = i3 & 2048;
        if (i13 != 0) {
            i6 |= 48;
            i7 = i13;
        } else if ((i2 & 48) == 0) {
            i7 = i13;
            i6 |= gapComposer3.changed(vertical) ? 32 : 16;
        } else {
            i7 = i13;
        }
        int i14 = i6;
        int i15 = i3 & 4096;
        if (i15 == 0) {
            if ((i2 & 384) == 0) {
                i14 |= gapComposer3.changed(arrangement$Horizontal) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i14 |= gapComposer3.changedInstance(function1) ? 2048 : 1024;
            }
            if (gapComposer3.shouldExecute(i5 & 1, (i5 & 306783379) == 306783378 || (i14 & 1171) != 1170)) {
                modifier2 = modifier;
                lazyListState2 = lazyListState;
                gapComposer = gapComposer3;
                gapComposer.skipToGroupEnd();
                horizontal2 = horizontal;
                arrangement$Vertical2 = arrangement$Vertical;
                vertical2 = vertical;
                arrangement$Horizontal2 = arrangement$Horizontal;
            } else {
                gapComposer3.startDefaults();
                if ((i & 1) == 0 || gapComposer3.getDefaultsInvalid()) {
                    i8 = i5 & (-234881025);
                    horizontal3 = i11 != 0 ? null : horizontal;
                    arrangement$Vertical3 = i12 != 0 ? null : arrangement$Vertical;
                    vertical3 = i7 != 0 ? null : vertical;
                    if (i15 != 0) {
                        i9 = i14;
                        arrangement$Horizontal3 = null;
                    }
                    gapComposer3.endDefaults();
                    int i16 = i8 >> 3;
                    int i17 = i16 & 14;
                    int i18 = i17 | ((i9 >> 6) & 112);
                    mutableStateRememberUpdatedState = Stack.rememberUpdatedState(function1, gapComposer3);
                    int i19 = i8;
                    int i20 = i9;
                    z3 = (((i18 & 14) ^ 6) <= 4 && gapComposer3.changed(lazyListState)) || (i18 & 6) == 4;
                    objRememberedValue = gapComposer3.rememberedValue();
                    neverEqualPolicy = Composer.Companion.Empty;
                    if (z3 || objRememberedValue == neverEqualPolicy) {
                        LazyItemScopeImpl lazyItemScopeImpl = new LazyItemScopeImpl();
                        lazyItemScopeImpl.maxWidthState = new ParcelableSnapshotMutableIntState(Integer.MAX_VALUE);
                        lazyItemScopeImpl.maxHeightState = new ParcelableSnapshotMutableIntState(Integer.MAX_VALUE);
                        NeverEqualPolicy neverEqualPolicy2 = NeverEqualPolicy.INSTANCE$1;
                        MainActivity$$ExternalSyntheticLambda29 mainActivity$$ExternalSyntheticLambda29 = new MainActivity$$ExternalSyntheticLambda29(mutableStateRememberUpdatedState, (byte) 1);
                        EmojiProcessor emojiProcessor = SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel;
                        objRememberedValue = new DataStoreKt$dataStore$2$2(new DerivedSnapshotState(new GapComposer$$ExternalSyntheticLambda0(new DerivedSnapshotState(mainActivity$$ExternalSyntheticLambda29, neverEqualPolicy2), lazyListState, lazyItemScopeImpl, (byte) 2), neverEqualPolicy2), State.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 1);
                        gapComposer3.updateRememberedValue(objRememberedValue);
                    }
                    kProperty0 = (KProperty0) objRememberedValue;
                    int i21 = i19 >> 9;
                    int i22 = i17 | (i21 & 112);
                    z4 = ((((i22 & 112) ^ 48) > 32 && gapComposer3.changed(z)) || (i22 & 48) == 32) | ((((i22 & 14) ^ 6) <= 4 && gapComposer3.changed(lazyListState)) || (i22 & 6) == 4);
                    objRememberedValue2 = gapComposer3.rememberedValue();
                    if (z4 || objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = new LazyLayoutSemanticState(z) { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                            public final /* synthetic */ boolean $isVertical;
                            public final DerivedSnapshotState totalItemsCount$delegate;

                            {
                                this.$isVertical = z;
                                this.totalItemsCount$delegate = SnapshotStateKt__DerivedStateKt.derivedStateOf(new LazyListKt$$ExternalSyntheticLambda0(this.$state, (byte) 1));
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final CollectionInfo collectionInfo() {
                                boolean z7 = this.$isVertical;
                                DerivedSnapshotState derivedSnapshotState = this.totalItemsCount$delegate;
                                return z7 ? new CollectionInfo(((Number) derivedSnapshotState.getValue()).intValue(), 1) : new CollectionInfo(1, ((Number) derivedSnapshotState.getValue()).intValue());
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final int getContentPadding() {
                                LazyListState lazyListState4 = this.$state;
                                return (-lazyListState4.getLayoutInfo().viewportStartOffset) + lazyListState4.getLayoutInfo().afterContentPadding;
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final float getMaxScrollOffset() {
                                LazyListState lazyListState4 = this.$state;
                                int firstVisibleItemIndex = lazyListState4.getFirstVisibleItemIndex();
                                int firstVisibleItemScrollOffset = lazyListState4.getFirstVisibleItemScrollOffset();
                                return lazyListState4.getCanScrollForward() ? (firstVisibleItemIndex * CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION) + firstVisibleItemScrollOffset + 100.0f : (firstVisibleItemIndex * CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION) + firstVisibleItemScrollOffset;
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final float getScrollOffset() {
                                int firstVisibleItemIndex = this.$state.getFirstVisibleItemIndex();
                                return (firstVisibleItemIndex * CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION) + r1.getFirstVisibleItemScrollOffset();
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final int getViewport() {
                                LazyListState lazyListState4 = this.$state;
                                return (int) (lazyListState4.getLayoutInfo().orientation == Orientation.Vertical ? lazyListState4.getLayoutInfo().m162getViewportSizeYbymL2g() & 4294967295L : lazyListState4.getLayoutInfo().m162getViewportSizeYbymL2g() >> 32);
                            }

                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                            public final Object scrollToItem(int i23, PagerState$scrollToPage$2 pagerState$scrollToPage$2) {
                                Object objScrollToItem$default = LazyListState.scrollToItem$default(this.$state, i23, pagerState$scrollToPage$2);
                                return objScrollToItem$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objScrollToItem$default : Unit.INSTANCE;
                            }
                        };
                        gapComposer3.updateRememberedValue(objRememberedValue2);
                    }
                    LazyLayoutSemanticState lazyLayoutSemanticState = (LazyLayoutSemanticState) objRememberedValue2;
                    objRememberedValue3 = gapComposer3.rememberedValue();
                    if (objRememberedValue3 == neverEqualPolicy) {
                        objRememberedValue3 = Stack.createCompositionCoroutineScope(gapComposer3);
                        gapComposer3.updateRememberedValue(objRememberedValue3);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue3;
                    graphicsContext = (GraphicsContext) gapComposer3.consume(CompositionLocalsKt.LocalGraphicsContext);
                    noKey = ((Boolean) gapComposer3.consume(CompositionLocalsKt.LocalProvidableScrollCaptureInProgress)).booleanValue() ? null : StickyItemsPlacement$Companion.StickToTopPlacement;
                    int i23 = i19 & 112;
                    int i24 = i20 << 18;
                    int i25 = (i19 & 65520) | (i21 & 3670016) | (i24 & 29360128) | (i24 & 234881024) | ((i20 << 27) & 1879048192);
                    zChanged = ((((i25 & 896) ^ 384) > 256 && gapComposer3.changed(paddingValues)) || (i25 & 384) == 256) | ((((i25 & 112) ^ 48) <= 32 && gapComposer3.changed(lazyListState)) || (i25 & 48) == 32) | ((((i25 & 7168) ^ 3072) > 2048 && gapComposer3.changed(false)) || (i25 & 3072) == 2048) | ((((57344 & i25) ^ 24576) > 16384 && gapComposer3.changed(z)) || (i25 & 24576) == 16384) | gapComposer3.changed(0) | ((((i25 & 3670016) ^ 1572864) > 1048576 && gapComposer3.changed(horizontal3)) || (i25 & 1572864) == 1048576) | ((((i25 & 29360128) ^ 12582912) > 8388608 && gapComposer3.changed(vertical3)) || (i25 & 12582912) == 8388608) | ((((i25 & 234881024) ^ 100663296) > 67108864 && gapComposer3.changed(arrangement$Horizontal3)) || (i25 & 100663296) == 67108864) | ((((i25 & 1879048192) ^ 805306368) > 536870912 && gapComposer3.changed(arrangement$Vertical3)) || (i25 & 805306368) == 536870912) | gapComposer3.changed(graphicsContext) | gapComposer3.changed(noKey);
                    Object objRememberedValue5 = gapComposer3.rememberedValue();
                    if (zChanged || objRememberedValue5 == neverEqualPolicy) {
                        gapComposer2 = gapComposer3;
                        final Arrangement$Vertical arrangement$Vertical5 = arrangement$Vertical3;
                        lazyListState3 = lazyListState;
                        horizontal2 = horizontal3;
                        i10 = 4;
                        obj = new LazyLayoutMeasurePolicy() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:301:0x06ea  */
                            /* JADX WARN: Removed duplicated region for block: B:302:0x06ef  */
                            /* JADX WARN: Removed duplicated region for block: B:305:0x06f9  */
                            /* JADX WARN: Removed duplicated region for block: B:307:0x0700  */
                            /* JADX WARN: Removed duplicated region for block: B:311:0x070c  */
                            /* JADX WARN: Removed duplicated region for block: B:314:0x072c  */
                            /* JADX WARN: Removed duplicated region for block: B:317:0x073b  */
                            /* JADX WARN: Removed duplicated region for block: B:318:0x073e  */
                            /* JADX WARN: Removed duplicated region for block: B:322:0x074e  */
                            /* JADX WARN: Removed duplicated region for block: B:326:0x075f  */
                            /* JADX WARN: Removed duplicated region for block: B:327:0x0762  */
                            /* JADX WARN: Removed duplicated region for block: B:334:0x0779  */
                            /* JADX WARN: Removed duplicated region for block: B:337:0x07a4  */
                            /* JADX WARN: Removed duplicated region for block: B:338:0x07a9  */
                            /* JADX WARN: Removed duplicated region for block: B:340:0x07ad  */
                            /* JADX WARN: Removed duplicated region for block: B:341:0x07b2  */
                            /* JADX WARN: Removed duplicated region for block: B:345:0x07bb  */
                            /* JADX WARN: Removed duplicated region for block: B:348:0x07c6 A[LOOP:15: B:347:0x07c4->B:348:0x07c6, LOOP_END] */
                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy
                            /* renamed from: measure-0kLqBqw, reason: not valid java name */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final MeasureResult mo159measure0kLqBqw(LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl, long j) {
                                float fMo112getSpacingD9Ej5fM;
                                StatusLine statusLine;
                                LazyListState lazyListState4;
                                long j2;
                                int i26;
                                int i27;
                                int i28;
                                int i29;
                                int i30;
                                int i31;
                                int i32;
                                float f;
                                int i33;
                                LazyListMeasuredItem lazyListMeasuredItem;
                                int i34;
                                List arrayList;
                                int i35;
                                float f2;
                                ArrayList arrayList2;
                                int i36;
                                LazyListMeasuredItem lazyListMeasuredItem2;
                                EmptyMap emptyMap;
                                int i37;
                                int i38;
                                ArrayDeque arrayDeque;
                                int iM791constrainHeightK40F9xA;
                                MutableIntList mutableIntList;
                                Integer numValueOf;
                                Integer numValueOf2;
                                int size;
                                int i39;
                                LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1;
                                SubcomposeMeasureScope subcomposeMeasureScope;
                                LazyListMeasureResult lazyListMeasureResult;
                                int i40;
                                LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl2;
                                SubcomposeMeasureScope subcomposeMeasureScope2 = lazyLayoutMeasureScopeImpl.subcomposeMeasureScope;
                                LazyListState lazyListState5 = lazyListState3;
                                lazyListState5.measurementScopeInvalidator.getValue();
                                boolean z7 = lazyListState5.hasLookaheadOccurred || subcomposeMeasureScope2.isLookingAhead();
                                Orientation orientation = Orientation.Horizontal;
                                Orientation orientation2 = Orientation.Vertical;
                                boolean z8 = z;
                                ImageKt.m44checkScrollableContainerConstraintsK40F9xA(j, z8 ? orientation2 : orientation);
                                PaddingValues paddingValues2 = paddingValues;
                                int iMo75roundToPx0680j_4 = z8 ? subcomposeMeasureScope2.mo75roundToPx0680j_4(paddingValues2.mo123calculateLeftPaddingu2uoSUM(subcomposeMeasureScope2.getLayoutDirection())) : subcomposeMeasureScope2.mo75roundToPx0680j_4(OffsetKt.calculateStartPadding(paddingValues2, subcomposeMeasureScope2.getLayoutDirection()));
                                int iMo75roundToPx0680j_42 = z8 ? subcomposeMeasureScope2.mo75roundToPx0680j_4(paddingValues2.mo124calculateRightPaddingu2uoSUM(subcomposeMeasureScope2.getLayoutDirection())) : subcomposeMeasureScope2.mo75roundToPx0680j_4(OffsetKt.calculateEndPadding(paddingValues2, subcomposeMeasureScope2.getLayoutDirection()));
                                int iMo75roundToPx0680j_43 = subcomposeMeasureScope2.mo75roundToPx0680j_4(paddingValues2.mo125calculateTopPaddingD9Ej5fM());
                                int iMo75roundToPx0680j_44 = subcomposeMeasureScope2.mo75roundToPx0680j_4(paddingValues2.mo122calculateBottomPaddingD9Ej5fM()) + iMo75roundToPx0680j_43;
                                int i41 = iMo75roundToPx0680j_4 + iMo75roundToPx0680j_42;
                                int i42 = z8 ? iMo75roundToPx0680j_44 : i41;
                                int i43 = z8 ? iMo75roundToPx0680j_43 : !z8 ? iMo75roundToPx0680j_4 : iMo75roundToPx0680j_42;
                                int i44 = i42 - i43;
                                long jM793offsetNN6EwU = ConstraintsKt.m793offsetNN6EwU(-i41, -iMo75roundToPx0680j_44, j);
                                LazyListItemProviderImpl lazyListItemProviderImpl = (LazyListItemProviderImpl) kProperty0.invoke();
                                LazyItemScopeImpl lazyItemScopeImpl2 = lazyListItemProviderImpl.itemScope;
                                int iM784getMaxWidthimpl = Constraints.m784getMaxWidthimpl(jM793offsetNN6EwU);
                                int iM783getMaxHeightimpl = Constraints.m783getMaxHeightimpl(jM793offsetNN6EwU);
                                lazyItemScopeImpl2.maxWidthState.setIntValue(iM784getMaxWidthimpl);
                                lazyItemScopeImpl2.maxHeightState.setIntValue(iM783getMaxHeightimpl);
                                Arrangement$Horizontal arrangement$Horizontal5 = arrangement$Horizontal3;
                                Arrangement$Vertical arrangement$Vertical6 = arrangement$Vertical5;
                                if (z8) {
                                    if (arrangement$Vertical6 == null) {
                                        throw Fragment$5$$ExternalSyntheticOutline0.m("null verticalArrangement when isVertical == true");
                                    }
                                    fMo112getSpacingD9Ej5fM = arrangement$Vertical6.mo112getSpacingD9Ej5fM();
                                } else {
                                    if (arrangement$Horizontal5 == null) {
                                        throw Fragment$5$$ExternalSyntheticOutline0.m("null horizontalAlignment when isVertical == false");
                                    }
                                    fMo112getSpacingD9Ej5fM = arrangement$Horizontal5.mo112getSpacingD9Ej5fM();
                                }
                                int iMo75roundToPx0680j_45 = subcomposeMeasureScope2.mo75roundToPx0680j_4(fMo112getSpacingD9Ej5fM);
                                int itemCount = lazyListItemProviderImpl.getItemCount();
                                long j3 = (iMo75roundToPx0680j_4 << 32) | (iMo75roundToPx0680j_43 & 4294967295L);
                                int iM783getMaxHeightimpl2 = z8 ? Constraints.m783getMaxHeightimpl(j) - iMo75roundToPx0680j_44 : Constraints.m784getMaxWidthimpl(j) - i41;
                                int i45 = i43;
                                LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12 = new LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1(jM793offsetNN6EwU, z, lazyListItemProviderImpl, lazyLayoutMeasureScopeImpl, itemCount, iMo75roundToPx0680j_45, horizontal2, vertical3, i45, i44, j3, lazyListState3);
                                int i46 = itemCount;
                                LazyListItemProviderImpl lazyListItemProviderImpl2 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.itemProvider;
                                StatusLine statusLine2 = lazyListItemProviderImpl2.keyIndexMap;
                                Snapshot currentThreadSnapshot = Lock.getCurrentThreadSnapshot();
                                Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                                Snapshot snapshotMakeCurrentNonObservable = Lock.makeCurrentNonObservable(currentThreadSnapshot);
                                try {
                                    int firstVisibleItemIndex = lazyListState5.getFirstVisibleItemIndex();
                                    LazyListScrollPosition lazyListScrollPosition = lazyListState5.scrollPosition;
                                    LazyListItemProviderImpl lazyListItemProviderImpl3 = lazyListItemProviderImpl2;
                                    int iFindIndexByKey = LazyLayoutKt.findIndexByKey(firstVisibleItemIndex, lazyListItemProviderImpl, lazyListScrollPosition.lastKnownFirstItemKey);
                                    if (firstVisibleItemIndex != iFindIndexByKey) {
                                        statusLine = statusLine2;
                                        lazyListScrollPosition.index$delegate.setIntValue(iFindIndexByKey);
                                        lazyListScrollPosition.nearestRangeState.update(firstVisibleItemIndex);
                                    } else {
                                        statusLine = statusLine2;
                                    }
                                    int firstVisibleItemScrollOffset = lazyListState5.getFirstVisibleItemScrollOffset();
                                    Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                                    MutableIntList mutableIntListCalculateLazyLayoutPinnedIndices = LazyLayoutKt.calculateLazyLayoutPinnedIndices(lazyListItemProviderImpl, lazyListState5.pinnedItems, lazyListState5.beyondBoundsInfo);
                                    float fFloatValue = (subcomposeMeasureScope2.isLookingAhead() || !z7) ? lazyListState5.scrollToBeConsumed : ((Number) ((AnimationState) lazyListState5._lazyLayoutScrollDeltaBetweenPasses.referenceQueue).value$delegate.getValue()).floatValue();
                                    LazyLayoutItemAnimator lazyLayoutItemAnimator = lazyListState5.itemAnimator;
                                    boolean zIsLookingAhead = subcomposeMeasureScope2.isLookingAhead();
                                    MutableState mutableState = lazyListState5.placementScopeInvalidator;
                                    boolean z9 = !lazyListState5.skipItemPlacementAnimation;
                                    if (i45 < 0) {
                                        InlineClassHelperKt.throwIllegalArgumentException("invalid beforeContentPadding");
                                    }
                                    if (i44 < 0) {
                                        InlineClassHelperKt.throwIllegalArgumentException("invalid afterContentPadding");
                                    }
                                    EmptyMap emptyMap2 = EmptyMap.INSTANCE;
                                    boolean z10 = z;
                                    int i47 = firstVisibleItemScrollOffset;
                                    CoroutineScope coroutineScope2 = coroutineScope;
                                    GraphicsContext graphicsContext2 = graphicsContext;
                                    EmptyList emptyList = EmptyList.INSTANCE;
                                    if (i46 <= 0) {
                                        int iM786getMinWidthimpl = Constraints.m786getMinWidthimpl(jM793offsetNN6EwU);
                                        int iM785getMinHeightimpl = Constraints.m785getMinHeightimpl(jM793offsetNN6EwU);
                                        lazyLayoutItemAnimator.onMeasured(0, iM786getMinWidthimpl, iM785getMinHeightimpl, new ArrayList(), statusLine, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12, z10, zIsLookingAhead, 1, z7, 0, 0, coroutineScope2, graphicsContext2, true);
                                        if (!zIsLookingAhead) {
                                            long jM173getMinSizeToFitDisappearingItemsYbymL2g = lazyLayoutItemAnimator.m173getMinSizeToFitDisappearingItemsYbymL2g();
                                            if (!IntSize.m810equalsimpl0(jM173getMinSizeToFitDisappearingItemsYbymL2g, 0L)) {
                                                iM786getMinWidthimpl = ConstraintsKt.m792constrainWidthK40F9xA((int) (jM173getMinSizeToFitDisappearingItemsYbymL2g >> 32), jM793offsetNN6EwU);
                                                iM785getMinHeightimpl = ConstraintsKt.m791constrainHeightK40F9xA((int) (jM173getMinSizeToFitDisappearingItemsYbymL2g & 4294967295L), jM793offsetNN6EwU);
                                            }
                                        }
                                        MeasureResult measureResultLayout = subcomposeMeasureScope2.layout(ConstraintsKt.m792constrainWidthK40F9xA(iM786getMinWidthimpl + i41, j), ConstraintsKt.m791constrainHeightK40F9xA(iM785getMinHeightimpl + iMo75roundToPx0680j_44, j), emptyMap2, new OffsetKt$$ExternalSyntheticLambda0((byte) 13));
                                        int i48 = -i45;
                                        int i49 = iM783getMaxHeightimpl2 + i44;
                                        if (!z10) {
                                            orientation2 = orientation;
                                        }
                                        subcomposeMeasureScope = subcomposeMeasureScope2;
                                        lazyListState4 = lazyListState5;
                                        lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, CropImageView.DEFAULT_ASPECT_RATIO, measureResultLayout, CropImageView.DEFAULT_ASPECT_RATIO, false, coroutineScope2, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.childConstraints, 0, emptyList, i48, i49, 0, orientation2, i44, iMo75roundToPx0680j_45);
                                        lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                    } else {
                                        lazyListState4 = lazyListState5;
                                        int i50 = iMo75roundToPx0680j_44;
                                        if (iFindIndexByKey >= i46) {
                                            iFindIndexByKey = i46 - 1;
                                            i47 = 0;
                                        }
                                        int iRound = Math.round(fFloatValue);
                                        int i51 = i47 - iRound;
                                        if (iFindIndexByKey == 0 && i51 < 0) {
                                            iRound += i51;
                                            i51 = 0;
                                        }
                                        ArrayDeque arrayDeque2 = new ArrayDeque();
                                        int i52 = -i45;
                                        int i53 = iFindIndexByKey;
                                        int i54 = i52 + (iMo75roundToPx0680j_45 < 0 ? iMo75roundToPx0680j_45 : 0);
                                        int mainAxisSizeWithSpacings = i51 + i54;
                                        float f3 = fFloatValue;
                                        int iMax = 0;
                                        while (true) {
                                            j2 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.childConstraints;
                                            if (mainAxisSizeWithSpacings >= 0 || i53 <= 0) {
                                                break;
                                            }
                                            int i55 = i50;
                                            int i56 = i53 - 1;
                                            LazyListMeasuredItem lazyListMeasuredItemM161getAndMeasure0kLqBqw = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m161getAndMeasure0kLqBqw(i56, j2);
                                            arrayDeque2.add(0, lazyListMeasuredItemM161getAndMeasure0kLqBqw);
                                            iMax = Math.max(iMax, lazyListMeasuredItemM161getAndMeasure0kLqBqw.crossAxisSize);
                                            mainAxisSizeWithSpacings += lazyListMeasuredItemM161getAndMeasure0kLqBqw.getMainAxisSizeWithSpacings();
                                            i53 = i56;
                                            i50 = i55;
                                        }
                                        int i57 = i50;
                                        if (mainAxisSizeWithSpacings < i54) {
                                            iRound -= i54 - mainAxisSizeWithSpacings;
                                            mainAxisSizeWithSpacings = i54;
                                        }
                                        int i58 = iRound;
                                        int i59 = mainAxisSizeWithSpacings - i54;
                                        int i60 = iM783getMaxHeightimpl2 + i44;
                                        int i61 = i60 >= 0 ? i60 : 0;
                                        int i62 = iMax;
                                        int mainAxisSizeWithSpacings2 = -i59;
                                        int i63 = i53;
                                        int i64 = 0;
                                        boolean z11 = false;
                                        while (i64 < arrayDeque2.size) {
                                            if (mainAxisSizeWithSpacings2 >= i61) {
                                                arrayDeque2.removeAt(i64);
                                                z11 = true;
                                            } else {
                                                i63++;
                                                int mainAxisSizeWithSpacings3 = ((LazyListMeasuredItem) arrayDeque2.get(i64)).getMainAxisSizeWithSpacings() + mainAxisSizeWithSpacings2;
                                                i64++;
                                                mainAxisSizeWithSpacings2 = mainAxisSizeWithSpacings3;
                                            }
                                        }
                                        int iMax2 = i62;
                                        int mainAxisSizeWithSpacings4 = i59;
                                        boolean z12 = z11;
                                        int i65 = i63;
                                        while (i65 < i46 && (mainAxisSizeWithSpacings2 < i61 || mainAxisSizeWithSpacings2 <= 0 || arrayDeque2.isEmpty())) {
                                            int i66 = i61;
                                            LazyListMeasuredItem lazyListMeasuredItemM161getAndMeasure0kLqBqw2 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m161getAndMeasure0kLqBqw(i65, j2);
                                            mainAxisSizeWithSpacings2 = lazyListMeasuredItemM161getAndMeasure0kLqBqw2.getMainAxisSizeWithSpacings() + mainAxisSizeWithSpacings2;
                                            if (mainAxisSizeWithSpacings2 <= i54) {
                                                i40 = i54;
                                                if (i65 != i46 - 1) {
                                                    i53 = i65 + 1;
                                                    mainAxisSizeWithSpacings4 -= lazyListMeasuredItemM161getAndMeasure0kLqBqw2.getMainAxisSizeWithSpacings();
                                                    z12 = true;
                                                }
                                                i65++;
                                                i61 = i66;
                                                i54 = i40;
                                            } else {
                                                i40 = i54;
                                            }
                                            iMax2 = Math.max(iMax2, lazyListMeasuredItemM161getAndMeasure0kLqBqw2.crossAxisSize);
                                            arrayDeque2.addLast(lazyListMeasuredItemM161getAndMeasure0kLqBqw2);
                                            i65++;
                                            i61 = i66;
                                            i54 = i40;
                                        }
                                        if (mainAxisSizeWithSpacings2 < iM783getMaxHeightimpl2) {
                                            int i67 = iM783getMaxHeightimpl2 - mainAxisSizeWithSpacings2;
                                            int i68 = mainAxisSizeWithSpacings2 + i67;
                                            int mainAxisSizeWithSpacings5 = mainAxisSizeWithSpacings4 - i67;
                                            while (mainAxisSizeWithSpacings5 < i45 && i53 > 0) {
                                                int i69 = i67;
                                                int i70 = i53 - 1;
                                                int i71 = i68;
                                                LazyListMeasuredItem lazyListMeasuredItemM161getAndMeasure0kLqBqw3 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m161getAndMeasure0kLqBqw(i70, j2);
                                                i53 = i70;
                                                arrayDeque2.add(0, lazyListMeasuredItemM161getAndMeasure0kLqBqw3);
                                                iMax2 = Math.max(iMax2, lazyListMeasuredItemM161getAndMeasure0kLqBqw3.crossAxisSize);
                                                mainAxisSizeWithSpacings5 += lazyListMeasuredItemM161getAndMeasure0kLqBqw3.getMainAxisSizeWithSpacings();
                                                i68 = i71;
                                                i67 = i69;
                                            }
                                            int i72 = i67;
                                            int i73 = i68;
                                            i26 = i58;
                                            int i74 = i26 + i72;
                                            if (mainAxisSizeWithSpacings5 < 0) {
                                                int i75 = i74 + mainAxisSizeWithSpacings5;
                                                int i76 = i73 + mainAxisSizeWithSpacings5;
                                                i29 = iMax2;
                                                i27 = i76;
                                                i30 = i53;
                                                i31 = i75;
                                                i28 = 0;
                                            } else {
                                                i28 = mainAxisSizeWithSpacings5;
                                                i27 = i73;
                                                i29 = iMax2;
                                                i30 = i53;
                                                i31 = i74;
                                            }
                                        } else {
                                            i26 = i58;
                                            i27 = mainAxisSizeWithSpacings2;
                                            i28 = mainAxisSizeWithSpacings4;
                                            i29 = iMax2;
                                            i30 = i53;
                                            i31 = i26;
                                        }
                                        int i77 = i65;
                                        if (Integer.signum(Math.round(f3)) != Integer.signum(i31) || Math.abs(Math.round(f3)) < Math.abs(i31)) {
                                            i32 = i31;
                                            f = f3;
                                        } else {
                                            i32 = i31;
                                            f = i32;
                                        }
                                        float f4 = f3 - f;
                                        float f5 = CropImageView.DEFAULT_ASPECT_RATIO;
                                        if (zIsLookingAhead && i32 > i26 && f4 <= CropImageView.DEFAULT_ASPECT_RATIO) {
                                            f5 = (i32 - i26) + f4;
                                        }
                                        float f6 = f5;
                                        if (i28 < 0) {
                                            InlineClassHelperKt.throwIllegalArgumentException("negative currentFirstItemScrollOffset");
                                        }
                                        int i78 = -i28;
                                        LazyListMeasuredItem lazyListMeasuredItem3 = (LazyListMeasuredItem) arrayDeque2.first();
                                        if (i45 > 0 || iMo75roundToPx0680j_45 < 0) {
                                            i33 = i78;
                                            int size2 = arrayDeque2.getSize();
                                            LazyListMeasuredItem lazyListMeasuredItem4 = lazyListMeasuredItem3;
                                            int i79 = 0;
                                            while (i79 < size2) {
                                                int i80 = size2;
                                                int mainAxisSizeWithSpacings6 = ((LazyListMeasuredItem) arrayDeque2.get(i79)).getMainAxisSizeWithSpacings();
                                                if (i28 == 0 || mainAxisSizeWithSpacings6 > i28 || i79 == arrayDeque2.getSize() - 1) {
                                                    break;
                                                }
                                                i28 -= mainAxisSizeWithSpacings6;
                                                i79++;
                                                lazyListMeasuredItem4 = (LazyListMeasuredItem) arrayDeque2.get(i79);
                                                size2 = i80;
                                            }
                                            lazyListMeasuredItem = lazyListMeasuredItem4;
                                        } else {
                                            i33 = i78;
                                            lazyListMeasuredItem = lazyListMeasuredItem3;
                                        }
                                        int i81 = i28;
                                        int iMax3 = Math.max(0, i30);
                                        int i82 = i30 - 1;
                                        if (iMax3 <= i82) {
                                            List arrayList3 = null;
                                            while (true) {
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                }
                                                i34 = i46;
                                                arrayList = arrayList3;
                                                arrayList.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m161getAndMeasure0kLqBqw(i82, j2));
                                                if (i82 == iMax3) {
                                                    break;
                                                }
                                                i82--;
                                                arrayList3 = arrayList;
                                                i46 = i34;
                                            }
                                        } else {
                                            i34 = i46;
                                            arrayList = null;
                                        }
                                        int[] iArr = mutableIntListCalculateLazyLayoutPinnedIndices.content;
                                        for (int i83 = mutableIntListCalculateLazyLayoutPinnedIndices._size - 1; -1 < i83; i83--) {
                                            int i84 = iArr[i83];
                                            if (i84 < iMax3) {
                                                if (arrayList == null) {
                                                    arrayList = new ArrayList();
                                                }
                                                arrayList.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m161getAndMeasure0kLqBqw(i84, j2));
                                            }
                                        }
                                        if (arrayList == null) {
                                            arrayList = emptyList;
                                        }
                                        int iMax4 = i29;
                                        int i85 = 0;
                                        for (int size3 = arrayList.size(); i85 < size3; size3 = size3) {
                                            iMax4 = Math.max(iMax4, ((LazyListMeasuredItem) arrayList.get(i85)).crossAxisSize);
                                            i85++;
                                        }
                                        int iMin = Math.min(((LazyListMeasuredItem) CollectionsKt.last(arrayDeque2)).index, i34 - 1);
                                        int i86 = ((LazyListMeasuredItem) CollectionsKt.last(arrayDeque2)).index + 1;
                                        if (i86 <= iMin) {
                                            ArrayList arrayList4 = null;
                                            while (true) {
                                                if (arrayList4 == null) {
                                                    arrayList4 = new ArrayList();
                                                }
                                                i35 = iMax4;
                                                f2 = f;
                                                arrayList2 = arrayList4;
                                                arrayList2.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m161getAndMeasure0kLqBqw(i86, j2));
                                                if (i86 == iMin) {
                                                    break;
                                                }
                                                i86++;
                                                arrayList4 = arrayList2;
                                                iMax4 = i35;
                                                f = f2;
                                            }
                                        } else {
                                            i35 = iMax4;
                                            f2 = f;
                                            arrayList2 = null;
                                        }
                                        if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.last(arrayList2)).index > iMin) {
                                            iMin = ((LazyListMeasuredItem) CollectionsKt.last(arrayList2)).index;
                                        }
                                        int[] iArr2 = mutableIntListCalculateLazyLayoutPinnedIndices.content;
                                        int i87 = mutableIntListCalculateLazyLayoutPinnedIndices._size;
                                        List arrayList5 = arrayList2;
                                        int i88 = 0;
                                        while (i88 < i87) {
                                            int i89 = i87;
                                            int i90 = iArr2[i88];
                                            if (i90 > iMin) {
                                                if (arrayList5 == null) {
                                                    arrayList5 = new ArrayList();
                                                }
                                                arrayList5.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m161getAndMeasure0kLqBqw(i90, j2));
                                            }
                                            i88++;
                                            i87 = i89;
                                        }
                                        if (arrayList5 == null) {
                                            arrayList5 = emptyList;
                                        }
                                        int size4 = arrayList5.size();
                                        int iMax5 = i35;
                                        for (int i91 = 0; i91 < size4; i91++) {
                                            iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList5.get(i91)).crossAxisSize);
                                        }
                                        boolean z13 = Intrinsics.areEqual(lazyListMeasuredItem, arrayDeque2.first()) && arrayList.isEmpty() && arrayList5.isEmpty();
                                        int iM792constrainWidthK40F9xA = ConstraintsKt.m792constrainWidthK40F9xA(z10 ? iMax5 : i27, jM793offsetNN6EwU);
                                        if (z10) {
                                            iMax5 = i27;
                                        }
                                        int iM791constrainHeightK40F9xA2 = ConstraintsKt.m791constrainHeightK40F9xA(iMax5, jM793offsetNN6EwU);
                                        int i92 = z10 ? iM791constrainHeightK40F9xA2 : iM792constrainWidthK40F9xA;
                                        boolean z14 = i27 < Math.min(i92, iM783getMaxHeightimpl2);
                                        if (z14 && i33 != 0) {
                                            InlineClassHelperKt.throwIllegalStateException("non-zero itemsScrollOffset");
                                        }
                                        boolean z15 = z13;
                                        ArrayList arrayList6 = new ArrayList(arrayList5.size() + arrayList.size() + arrayDeque2.getSize());
                                        if (z14) {
                                            if (!arrayList.isEmpty() || !arrayList5.isEmpty()) {
                                                InlineClassHelperKt.throwIllegalArgumentException("no extra items");
                                            }
                                            int size5 = arrayDeque2.getSize();
                                            int[] iArr3 = new int[size5];
                                            for (int i93 = 0; i93 < size5; i93++) {
                                                iArr3[i93] = ((LazyListMeasuredItem) arrayDeque2.get(i93)).size;
                                            }
                                            int[] iArr4 = new int[size5];
                                            if (z10) {
                                                if (arrangement$Vertical6 == null) {
                                                    throw Fragment$5$$ExternalSyntheticOutline0.m("null verticalArrangement when isVertical == true");
                                                }
                                                arrangement$Vertical6.arrange(lazyLayoutMeasureScopeImpl, i92, iArr3, iArr4);
                                                i36 = iM783getMaxHeightimpl2;
                                                lazyListMeasuredItem2 = lazyListMeasuredItem;
                                                i38 = 0;
                                            } else {
                                                if (arrangement$Horizontal5 == null) {
                                                    throw Fragment$5$$ExternalSyntheticOutline0.m("null horizontalArrangement when isVertical == false");
                                                }
                                                i36 = iM783getMaxHeightimpl2;
                                                lazyListMeasuredItem2 = lazyListMeasuredItem;
                                                i38 = 0;
                                                arrangement$Horizontal5.arrange(lazyLayoutMeasureScopeImpl, i92, iArr3, LayoutDirection.Ltr, iArr4);
                                            }
                                            IntRange indices = ArraysKt.getIndices(iArr4);
                                            int i94 = indices.last;
                                            int i95 = indices.step;
                                            if ((i95 > 0 && i94 >= 0) || (i95 < 0 && i94 <= 0)) {
                                                int i96 = i38;
                                                while (true) {
                                                    int i97 = iArr4[i96];
                                                    LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque2.get(i96);
                                                    lazyListMeasuredItem5.position(i97, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2);
                                                    arrayList6.add(lazyListMeasuredItem5);
                                                    if (i96 == i94) {
                                                        break;
                                                    }
                                                    i96 += i95;
                                                }
                                            }
                                            emptyMap = emptyMap2;
                                            i37 = i77;
                                        } else {
                                            i36 = iM783getMaxHeightimpl2;
                                            lazyListMeasuredItem2 = lazyListMeasuredItem;
                                            emptyMap = emptyMap2;
                                            i37 = i77;
                                            i38 = 0;
                                            int size6 = arrayList.size();
                                            int mainAxisSizeWithSpacings7 = i33;
                                            int i98 = 0;
                                            while (i98 < size6) {
                                                int i99 = size6;
                                                LazyListMeasuredItem lazyListMeasuredItem6 = (LazyListMeasuredItem) arrayList.get(i98);
                                                mainAxisSizeWithSpacings7 -= lazyListMeasuredItem6.getMainAxisSizeWithSpacings();
                                                lazyListMeasuredItem6.position(mainAxisSizeWithSpacings7, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2);
                                                arrayList6.add(lazyListMeasuredItem6);
                                                i98++;
                                                size6 = i99;
                                            }
                                            int size7 = arrayDeque2.getSize();
                                            int mainAxisSizeWithSpacings8 = i33;
                                            for (int i100 = 0; i100 < size7; i100++) {
                                                LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) arrayDeque2.get(i100);
                                                lazyListMeasuredItem7.position(mainAxisSizeWithSpacings8, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2);
                                                arrayList6.add(lazyListMeasuredItem7);
                                                mainAxisSizeWithSpacings8 += lazyListMeasuredItem7.getMainAxisSizeWithSpacings();
                                            }
                                            int size8 = arrayList5.size();
                                            for (int i101 = 0; i101 < size8; i101++) {
                                                LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayList5.get(i101);
                                                lazyListMeasuredItem8.position(mainAxisSizeWithSpacings8, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2);
                                                arrayList6.add(lazyListMeasuredItem8);
                                                mainAxisSizeWithSpacings8 += lazyListMeasuredItem8.getMainAxisSizeWithSpacings();
                                            }
                                        }
                                        float f7 = f2;
                                        int i102 = i27;
                                        lazyLayoutItemAnimator.onMeasured((int) f7, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2, arrayList6, statusLine, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12, z10, zIsLookingAhead, 1, z7, i81, i102, coroutineScope2, graphicsContext2, z9);
                                        if (zIsLookingAhead) {
                                            arrayDeque = arrayDeque2;
                                        } else {
                                            long jM173getMinSizeToFitDisappearingItemsYbymL2g2 = lazyLayoutItemAnimator.m173getMinSizeToFitDisappearingItemsYbymL2g();
                                            arrayDeque = arrayDeque2;
                                            if (!IntSize.m810equalsimpl0(jM173getMinSizeToFitDisappearingItemsYbymL2g2, 0L)) {
                                                int i103 = z10 ? iM791constrainHeightK40F9xA2 : iM792constrainWidthK40F9xA;
                                                iM792constrainWidthK40F9xA = ConstraintsKt.m792constrainWidthK40F9xA(Math.max(iM792constrainWidthK40F9xA, (int) (jM173getMinSizeToFitDisappearingItemsYbymL2g2 >> 32)), jM793offsetNN6EwU);
                                                iM791constrainHeightK40F9xA = ConstraintsKt.m791constrainHeightK40F9xA(Math.max(iM791constrainHeightK40F9xA2, (int) (jM173getMinSizeToFitDisappearingItemsYbymL2g2 & 4294967295L)), jM793offsetNN6EwU);
                                                int i104 = z10 ? iM791constrainHeightK40F9xA : iM792constrainWidthK40F9xA;
                                                if (i104 != i103) {
                                                    int size9 = arrayList6.size();
                                                    for (int i105 = i38; i105 < size9; i105++) {
                                                        LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList6.get(i105);
                                                        lazyListMeasuredItem9.mainAxisLayoutSize = i104;
                                                        lazyListMeasuredItem9.maxMainAxisOffset = lazyListMeasuredItem9.afterContentPadding + i104;
                                                    }
                                                }
                                            }
                                            int i106 = iM792constrainWidthK40F9xA;
                                            LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) arrayDeque.firstOrNull();
                                            int i107 = lazyListMeasuredItem10 == null ? lazyListMeasuredItem10.index : i38;
                                            LazyListMeasuredItem lazyListMeasuredItem11 = (LazyListMeasuredItem) arrayDeque.lastOrNull();
                                            int i108 = lazyListMeasuredItem11 == null ? lazyListMeasuredItem11.index : i38;
                                            mutableIntList = lazyListItemProviderImpl3.intervalContent._headerIndexes;
                                            if (mutableIntList == null) {
                                                mutableIntList = IntListKt.EmptyIntList;
                                            }
                                            int i109 = iM791constrainHeightK40F9xA;
                                            List listApplyStickyItems = LazyLayoutKt.applyStickyItems(noKey, i107, i108, arrayList6, mutableIntList, i45, i106, i109, z10, new ScrollState$$ExternalSyntheticLambda0((byte) 13, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12));
                                            if (z15) {
                                                LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) arrayDeque.firstOrNull();
                                                if (lazyListMeasuredItem12 != null) {
                                                    numValueOf = Integer.valueOf(lazyListMeasuredItem12.index);
                                                }
                                                if (z15) {
                                                }
                                            } else {
                                                LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) CollectionsKt.firstOrNull((List) arrayList6);
                                                numValueOf = lazyListMeasuredItem13 != null ? Integer.valueOf(lazyListMeasuredItem13.index) : null;
                                                if (z15) {
                                                    LazyListMeasuredItem lazyListMeasuredItem14 = (LazyListMeasuredItem) arrayDeque.lastOrNull();
                                                    if (lazyListMeasuredItem14 != null) {
                                                        numValueOf2 = Integer.valueOf(lazyListMeasuredItem14.index);
                                                    }
                                                    int i110 = i34;
                                                    if (i37 >= i110) {
                                                        MeasureResult measureResultLayout2 = subcomposeMeasureScope2.layout(ConstraintsKt.m792constrainWidthK40F9xA(i106 + i41, j), ConstraintsKt.m791constrainHeightK40F9xA(i109 + i57, j), emptyMap, new LazyListMeasureKt$$ExternalSyntheticLambda2(mutableState, arrayList6, listApplyStickyItems, zIsLookingAhead, (byte) 0));
                                                        List listUpdatedVisibleItems = LazyLayoutKt.updatedVisibleItems(numValueOf == null ? numValueOf.intValue() : i38, numValueOf2 == null ? numValueOf2.intValue() : i38, arrayList6, listApplyStickyItems);
                                                        if (!z10) {
                                                        }
                                                        size = listApplyStickyItems.size();
                                                        i39 = i38;
                                                        int i111 = i39;
                                                        while (i39 < size) {
                                                        }
                                                        lazyListItemProviderImpl3 = lazyListItemProviderImpl3;
                                                        lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                                        subcomposeMeasureScope = subcomposeMeasureScope2;
                                                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i81, i, f7, measureResultLayout2, f6, z12, coroutineScope2, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.childConstraints, i111, listUpdatedVisibleItems, i52, i60, i110, orientation2, i44, iMo75roundToPx0680j_45);
                                                    }
                                                } else {
                                                    LazyListMeasuredItem lazyListMeasuredItem15 = (LazyListMeasuredItem) CollectionsKt.lastOrNull(arrayList6);
                                                    numValueOf2 = lazyListMeasuredItem15 != null ? Integer.valueOf(lazyListMeasuredItem15.index) : null;
                                                    int i1102 = i34;
                                                    int i112 = (i37 >= i1102 || i102 > i36) ? 1 : i38;
                                                    MeasureResult measureResultLayout22 = subcomposeMeasureScope2.layout(ConstraintsKt.m792constrainWidthK40F9xA(i106 + i41, j), ConstraintsKt.m791constrainHeightK40F9xA(i109 + i57, j), emptyMap, new LazyListMeasureKt$$ExternalSyntheticLambda2(mutableState, arrayList6, listApplyStickyItems, zIsLookingAhead, (byte) 0));
                                                    List listUpdatedVisibleItems2 = LazyLayoutKt.updatedVisibleItems(numValueOf == null ? numValueOf.intValue() : i38, numValueOf2 == null ? numValueOf2.intValue() : i38, arrayList6, listApplyStickyItems);
                                                    if (!z10) {
                                                        orientation2 = orientation;
                                                    }
                                                    size = listApplyStickyItems.size();
                                                    i39 = i38;
                                                    int i1112 = i39;
                                                    while (i39 < size) {
                                                        i1112 += ((LazyListMeasuredItem) listApplyStickyItems.get(i39)).size;
                                                        i39++;
                                                    }
                                                    lazyListItemProviderImpl3 = lazyListItemProviderImpl3;
                                                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                                    subcomposeMeasureScope = subcomposeMeasureScope2;
                                                    lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i81, i112, f7, measureResultLayout22, f6, z12, coroutineScope2, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.childConstraints, i1112, listUpdatedVisibleItems2, i52, i60, i1102, orientation2, i44, iMo75roundToPx0680j_45);
                                                }
                                            }
                                        }
                                        iM791constrainHeightK40F9xA = iM791constrainHeightK40F9xA2;
                                        int i1062 = iM792constrainWidthK40F9xA;
                                        LazyListMeasuredItem lazyListMeasuredItem102 = (LazyListMeasuredItem) arrayDeque.firstOrNull();
                                        if (lazyListMeasuredItem102 == null) {
                                        }
                                        LazyListMeasuredItem lazyListMeasuredItem112 = (LazyListMeasuredItem) arrayDeque.lastOrNull();
                                        if (lazyListMeasuredItem112 == null) {
                                        }
                                        mutableIntList = lazyListItemProviderImpl3.intervalContent._headerIndexes;
                                        if (mutableIntList == null) {
                                        }
                                        int i1092 = iM791constrainHeightK40F9xA;
                                        List listApplyStickyItems2 = LazyLayoutKt.applyStickyItems(noKey, i107, i108, arrayList6, mutableIntList, i45, i1062, i1092, z10, new ScrollState$$ExternalSyntheticLambda0((byte) 13, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12));
                                        if (z15) {
                                        }
                                    }
                                    LazyListMeasureResult lazyListMeasureResult2 = lazyListMeasureResult;
                                    LazyListState lazyListState6 = lazyListState4;
                                    lazyListState6.applyMeasureResult$foundation(lazyListMeasureResult2, subcomposeMeasureScope.isLookingAhead(), false);
                                    Object obj2 = lazyListState6.prefetchStrategy;
                                    CacheWindowLogic cacheWindowLogic = obj2 instanceof CacheWindowLogic ? (CacheWindowLogic) obj2 : null;
                                    if (cacheWindowLogic == null) {
                                        return lazyListMeasureResult2;
                                    }
                                    List list = lazyListMeasureResult2.visibleItemsInfo;
                                    Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
                                    try {
                                        if (cacheWindowLogic.hasValidBounds() && !list.isEmpty()) {
                                            int i113 = ((LazyListMeasuredItem) CollectionsKt.first(list)).index;
                                            int i114 = ((LazyListMeasuredItem) CollectionsKt.last(list)).index;
                                            int i115 = cacheWindowLogic.getPerLaneCacheWindowStartIndex()[0];
                                            LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$13 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1;
                                            while (true) {
                                                lazyLayoutMeasureScopeImpl2 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$13.measureScope;
                                                if (i115 >= i113) {
                                                    break;
                                                }
                                                if (i115 >= 0 && i115 < lazyListItemProviderImpl3.getItemCount()) {
                                                    lazyLayoutMeasureScopeImpl2.compose(i115);
                                                }
                                                i115++;
                                            }
                                            int i116 = i114 + 1;
                                            int i117 = cacheWindowLogic.getPerLaneCacheWindowEndItemIndex()[0];
                                            if (i116 <= i117) {
                                                while (true) {
                                                    if (i116 >= 0) {
                                                        if (i116 < lazyListItemProviderImpl3.getItemCount()) {
                                                            lazyLayoutMeasureScopeImpl2.compose(i116);
                                                        }
                                                    }
                                                    if (i116 == i117) {
                                                        break;
                                                    }
                                                    i116++;
                                                }
                                            }
                                        }
                                        return lazyListMeasureResult2;
                                    } finally {
                                        Trace.endSection();
                                    }
                                } catch (Throwable th) {
                                    Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                                    throw th;
                                }
                            }
                        };
                        z5 = z;
                        kProperty02 = kProperty0;
                        arrangement$Vertical4 = arrangement$Vertical5;
                        arrangement$Horizontal4 = arrangement$Horizontal3;
                        gapComposer2.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue5;
                        horizontal2 = horizontal3;
                        gapComposer2 = gapComposer3;
                        arrangement$Horizontal4 = arrangement$Horizontal3;
                        arrangement$Vertical4 = arrangement$Vertical3;
                        i10 = 4;
                        lazyListState3 = lazyListState;
                        z5 = z;
                        kProperty02 = kProperty0;
                    }
                    LazyLayoutMeasurePolicy lazyLayoutMeasurePolicy = (LazyLayoutMeasurePolicy) obj;
                    Orientation orientation = !z5 ? Orientation.Vertical : Orientation.Horizontal;
                    if (z2) {
                        gapComposer2.startReplaceGroup(-2076718545);
                        gapComposer2.end(false);
                        modifierLazyLayoutBeyondBoundsModifier = Modifier.Companion.$$INSTANCE;
                    } else {
                        gapComposer2.startReplaceGroup(-2077147368);
                        boolean zChanged2 = ((((i16 & 14) ^ 6) > i10 && gapComposer2.changed(lazyListState3)) || (i16 & 6) == i10) | gapComposer2.changed(0);
                        Object objRememberedValue6 = gapComposer2.rememberedValue();
                        if (zChanged2 || objRememberedValue6 == neverEqualPolicy) {
                            objRememberedValue6 = new LazyListBeyondBoundsState(lazyListState3);
                            gapComposer2.updateRememberedValue(objRememberedValue6);
                        }
                        modifierLazyLayoutBeyondBoundsModifier = LazyLayoutKt.lazyLayoutBeyondBoundsModifier((LazyListBeyondBoundsState) objRememberedValue6, lazyListState3.beyondBoundsInfo, orientation);
                        gapComposer2.end(false);
                    }
                    z6 = i23 != 32;
                    objRememberedValue4 = gapComposer2.rememberedValue();
                    if (!z6 || objRememberedValue4 == neverEqualPolicy) {
                        objRememberedValue4 = new LazyListKt$$ExternalSyntheticLambda0(lazyListState3, (byte) 0);
                        gapComposer2.updateRememberedValue(objRememberedValue4);
                    }
                    modifier2 = modifier;
                    lazyListState2 = lazyListState3;
                    gapComposer = gapComposer2;
                    LazyLayoutKt.LazyLayout(kProperty02, ImageKt.scrollableArea(LazyLayoutKt.lazyLayoutItemAnimator(LazyLayoutKt.lazyLayoutSemantics(modifier2.then(lazyListState3.remeasurementModifier).then(lazyListState3.awaitLayoutModifier), kProperty02, lazyLayoutSemanticState, orientation, z2).then(modifierLazyLayoutBeyondBoundsModifier), lazyListState3.itemAnimator), lazyListState3, orientation, androidEdgeEffectOverscrollEffect, z2, flingBehavior, lazyListState3.internalInteractionSource, LazyLayoutKt.rememberLazyLayoutBringIntoViewSpec(i21 & 126, gapComposer2, (Function0) objRememberedValue4, z5)), lazyListState2.prefetchState, lazyLayoutMeasurePolicy, gapComposer, 0);
                    arrangement$Vertical2 = arrangement$Vertical4;
                    vertical2 = vertical3;
                    arrangement$Horizontal2 = arrangement$Horizontal4;
                } else {
                    gapComposer3.skipToGroupEnd();
                    i8 = i5 & (-234881025);
                    horizontal3 = horizontal;
                    arrangement$Vertical3 = arrangement$Vertical;
                    vertical3 = vertical;
                }
                i9 = i14;
                arrangement$Horizontal3 = arrangement$Horizontal;
                gapComposer3.endDefaults();
                int i162 = i8 >> 3;
                int i172 = i162 & 14;
                int i182 = i172 | ((i9 >> 6) & 112);
                mutableStateRememberUpdatedState = Stack.rememberUpdatedState(function1, gapComposer3);
                int i192 = i8;
                int i202 = i9;
                if (((i182 & 14) ^ 6) <= 4) {
                    objRememberedValue = gapComposer3.rememberedValue();
                    neverEqualPolicy = Composer.Companion.Empty;
                    if (z3) {
                        LazyItemScopeImpl lazyItemScopeImpl2 = new LazyItemScopeImpl();
                        lazyItemScopeImpl2.maxWidthState = new ParcelableSnapshotMutableIntState(Integer.MAX_VALUE);
                        lazyItemScopeImpl2.maxHeightState = new ParcelableSnapshotMutableIntState(Integer.MAX_VALUE);
                        NeverEqualPolicy neverEqualPolicy22 = NeverEqualPolicy.INSTANCE$1;
                        MainActivity$$ExternalSyntheticLambda29 mainActivity$$ExternalSyntheticLambda292 = new MainActivity$$ExternalSyntheticLambda29(mutableStateRememberUpdatedState, (byte) 1);
                        EmojiProcessor emojiProcessor2 = SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel;
                        objRememberedValue = new DataStoreKt$dataStore$2$2(new DerivedSnapshotState(new GapComposer$$ExternalSyntheticLambda0(new DerivedSnapshotState(mainActivity$$ExternalSyntheticLambda292, neverEqualPolicy22), lazyListState, lazyItemScopeImpl2, (byte) 2), neverEqualPolicy22), State.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 1);
                        gapComposer3.updateRememberedValue(objRememberedValue);
                        kProperty0 = (KProperty0) objRememberedValue;
                        int i212 = i192 >> 9;
                        int i222 = i172 | (i212 & 112);
                        if (((i222 & 14) ^ 6) <= 4) {
                            if (((i222 & 112) ^ 48) > 32) {
                                z4 = ((((i222 & 112) ^ 48) > 32 && gapComposer3.changed(z)) || (i222 & 48) == 32) | ((((i222 & 14) ^ 6) <= 4 && gapComposer3.changed(lazyListState)) || (i222 & 6) == 4);
                                objRememberedValue2 = gapComposer3.rememberedValue();
                                if (z4) {
                                    objRememberedValue2 = new LazyLayoutSemanticState(z) { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                                        public final /* synthetic */ boolean $isVertical;
                                        public final DerivedSnapshotState totalItemsCount$delegate;

                                        {
                                            this.$isVertical = z;
                                            this.totalItemsCount$delegate = SnapshotStateKt__DerivedStateKt.derivedStateOf(new LazyListKt$$ExternalSyntheticLambda0(this.$state, (byte) 1));
                                        }

                                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                                        public final CollectionInfo collectionInfo() {
                                            boolean z7 = this.$isVertical;
                                            DerivedSnapshotState derivedSnapshotState = this.totalItemsCount$delegate;
                                            return z7 ? new CollectionInfo(((Number) derivedSnapshotState.getValue()).intValue(), 1) : new CollectionInfo(1, ((Number) derivedSnapshotState.getValue()).intValue());
                                        }

                                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                                        public final int getContentPadding() {
                                            LazyListState lazyListState4 = this.$state;
                                            return (-lazyListState4.getLayoutInfo().viewportStartOffset) + lazyListState4.getLayoutInfo().afterContentPadding;
                                        }

                                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                                        public final float getMaxScrollOffset() {
                                            LazyListState lazyListState4 = this.$state;
                                            int firstVisibleItemIndex = lazyListState4.getFirstVisibleItemIndex();
                                            int firstVisibleItemScrollOffset = lazyListState4.getFirstVisibleItemScrollOffset();
                                            return lazyListState4.getCanScrollForward() ? (firstVisibleItemIndex * CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION) + firstVisibleItemScrollOffset + 100.0f : (firstVisibleItemIndex * CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION) + firstVisibleItemScrollOffset;
                                        }

                                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                                        public final float getScrollOffset() {
                                            int firstVisibleItemIndex = this.$state.getFirstVisibleItemIndex();
                                            return (firstVisibleItemIndex * CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION) + r1.getFirstVisibleItemScrollOffset();
                                        }

                                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                                        public final int getViewport() {
                                            LazyListState lazyListState4 = this.$state;
                                            return (int) (lazyListState4.getLayoutInfo().orientation == Orientation.Vertical ? lazyListState4.getLayoutInfo().m162getViewportSizeYbymL2g() & 4294967295L : lazyListState4.getLayoutInfo().m162getViewportSizeYbymL2g() >> 32);
                                        }

                                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                                        public final Object scrollToItem(int i232, PagerState$scrollToPage$2 pagerState$scrollToPage$2) {
                                            Object objScrollToItem$default = LazyListState.scrollToItem$default(this.$state, i232, pagerState$scrollToPage$2);
                                            return objScrollToItem$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objScrollToItem$default : Unit.INSTANCE;
                                        }
                                    };
                                    gapComposer3.updateRememberedValue(objRememberedValue2);
                                    LazyLayoutSemanticState lazyLayoutSemanticState2 = (LazyLayoutSemanticState) objRememberedValue2;
                                    objRememberedValue3 = gapComposer3.rememberedValue();
                                    if (objRememberedValue3 == neverEqualPolicy) {
                                    }
                                    coroutineScope = (CoroutineScope) objRememberedValue3;
                                    graphicsContext = (GraphicsContext) gapComposer3.consume(CompositionLocalsKt.LocalGraphicsContext);
                                    noKey = ((Boolean) gapComposer3.consume(CompositionLocalsKt.LocalProvidableScrollCaptureInProgress)).booleanValue() ? null : StickyItemsPlacement$Companion.StickToTopPlacement;
                                    int i232 = i192 & 112;
                                    int i242 = i202 << 18;
                                    int i252 = (i192 & 65520) | (i212 & 3670016) | (i242 & 29360128) | (i242 & 234881024) | ((i202 << 27) & 1879048192);
                                    if (((i252 & 112) ^ 48) <= 32) {
                                        if (((i252 & 896) ^ 384) > 256) {
                                            if (((i252 & 7168) ^ 3072) > 2048) {
                                                if (((57344 & i252) ^ 24576) > 16384) {
                                                    if (((i252 & 3670016) ^ 1572864) > 1048576) {
                                                        if (((i252 & 29360128) ^ 12582912) > 8388608) {
                                                            if (((i252 & 234881024) ^ 100663296) > 67108864) {
                                                                if (((i252 & 1879048192) ^ 805306368) > 536870912) {
                                                                    zChanged = ((((i252 & 896) ^ 384) > 256 && gapComposer3.changed(paddingValues)) || (i252 & 384) == 256) | ((((i252 & 112) ^ 48) <= 32 && gapComposer3.changed(lazyListState)) || (i252 & 48) == 32) | ((((i252 & 7168) ^ 3072) > 2048 && gapComposer3.changed(false)) || (i252 & 3072) == 2048) | ((((57344 & i252) ^ 24576) > 16384 && gapComposer3.changed(z)) || (i252 & 24576) == 16384) | gapComposer3.changed(0) | ((((i252 & 3670016) ^ 1572864) > 1048576 && gapComposer3.changed(horizontal3)) || (i252 & 1572864) == 1048576) | ((((i252 & 29360128) ^ 12582912) > 8388608 && gapComposer3.changed(vertical3)) || (i252 & 12582912) == 8388608) | ((((i252 & 234881024) ^ 100663296) > 67108864 && gapComposer3.changed(arrangement$Horizontal3)) || (i252 & 100663296) == 67108864) | ((((i252 & 1879048192) ^ 805306368) > 536870912 && gapComposer3.changed(arrangement$Vertical3)) || (i252 & 805306368) == 536870912) | gapComposer3.changed(graphicsContext) | gapComposer3.changed(noKey);
                                                                    Object objRememberedValue52 = gapComposer3.rememberedValue();
                                                                    if (zChanged) {
                                                                        gapComposer2 = gapComposer3;
                                                                        final Arrangement$Vertical arrangement$Vertical52 = arrangement$Vertical3;
                                                                        lazyListState3 = lazyListState;
                                                                        horizontal2 = horizontal3;
                                                                        i10 = 4;
                                                                        obj = new LazyLayoutMeasurePolicy() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                                                                            /* JADX WARN: Multi-variable type inference failed */
                                                                            /* JADX WARN: Removed duplicated region for block: B:301:0x06ea  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:302:0x06ef  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:305:0x06f9  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:307:0x0700  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:311:0x070c  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:314:0x072c  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:317:0x073b  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:318:0x073e  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:322:0x074e  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:326:0x075f  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:327:0x0762  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:334:0x0779  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:337:0x07a4  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:338:0x07a9  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:340:0x07ad  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:341:0x07b2  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:345:0x07bb  */
                                                                            /* JADX WARN: Removed duplicated region for block: B:348:0x07c6 A[LOOP:15: B:347:0x07c4->B:348:0x07c6, LOOP_END] */
                                                                            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy
                                                                            /* renamed from: measure-0kLqBqw, reason: not valid java name */
                                                                            /*
                                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                                            */
                                                                            public final MeasureResult mo159measure0kLqBqw(LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl, long j) {
                                                                                float fMo112getSpacingD9Ej5fM;
                                                                                StatusLine statusLine;
                                                                                LazyListState lazyListState4;
                                                                                long j2;
                                                                                int i26;
                                                                                int i27;
                                                                                int i28;
                                                                                int i29;
                                                                                int i30;
                                                                                int i31;
                                                                                int i32;
                                                                                float f;
                                                                                int i33;
                                                                                LazyListMeasuredItem lazyListMeasuredItem;
                                                                                int i34;
                                                                                List arrayList;
                                                                                int i35;
                                                                                float f2;
                                                                                ArrayList arrayList2;
                                                                                int i36;
                                                                                LazyListMeasuredItem lazyListMeasuredItem2;
                                                                                EmptyMap emptyMap;
                                                                                int i37;
                                                                                int i38;
                                                                                ArrayDeque arrayDeque;
                                                                                int iM791constrainHeightK40F9xA;
                                                                                MutableIntList mutableIntList;
                                                                                Integer numValueOf;
                                                                                Integer numValueOf2;
                                                                                int size;
                                                                                int i39;
                                                                                LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1;
                                                                                SubcomposeMeasureScope subcomposeMeasureScope;
                                                                                LazyListMeasureResult lazyListMeasureResult;
                                                                                int i40;
                                                                                LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl2;
                                                                                SubcomposeMeasureScope subcomposeMeasureScope2 = lazyLayoutMeasureScopeImpl.subcomposeMeasureScope;
                                                                                LazyListState lazyListState5 = lazyListState3;
                                                                                lazyListState5.measurementScopeInvalidator.getValue();
                                                                                boolean z7 = lazyListState5.hasLookaheadOccurred || subcomposeMeasureScope2.isLookingAhead();
                                                                                Orientation orientation2 = Orientation.Horizontal;
                                                                                Orientation orientation22 = Orientation.Vertical;
                                                                                boolean z8 = z;
                                                                                ImageKt.m44checkScrollableContainerConstraintsK40F9xA(j, z8 ? orientation22 : orientation2);
                                                                                PaddingValues paddingValues2 = paddingValues;
                                                                                int iMo75roundToPx0680j_4 = z8 ? subcomposeMeasureScope2.mo75roundToPx0680j_4(paddingValues2.mo123calculateLeftPaddingu2uoSUM(subcomposeMeasureScope2.getLayoutDirection())) : subcomposeMeasureScope2.mo75roundToPx0680j_4(OffsetKt.calculateStartPadding(paddingValues2, subcomposeMeasureScope2.getLayoutDirection()));
                                                                                int iMo75roundToPx0680j_42 = z8 ? subcomposeMeasureScope2.mo75roundToPx0680j_4(paddingValues2.mo124calculateRightPaddingu2uoSUM(subcomposeMeasureScope2.getLayoutDirection())) : subcomposeMeasureScope2.mo75roundToPx0680j_4(OffsetKt.calculateEndPadding(paddingValues2, subcomposeMeasureScope2.getLayoutDirection()));
                                                                                int iMo75roundToPx0680j_43 = subcomposeMeasureScope2.mo75roundToPx0680j_4(paddingValues2.mo125calculateTopPaddingD9Ej5fM());
                                                                                int iMo75roundToPx0680j_44 = subcomposeMeasureScope2.mo75roundToPx0680j_4(paddingValues2.mo122calculateBottomPaddingD9Ej5fM()) + iMo75roundToPx0680j_43;
                                                                                int i41 = iMo75roundToPx0680j_4 + iMo75roundToPx0680j_42;
                                                                                int i42 = z8 ? iMo75roundToPx0680j_44 : i41;
                                                                                int i43 = z8 ? iMo75roundToPx0680j_43 : !z8 ? iMo75roundToPx0680j_4 : iMo75roundToPx0680j_42;
                                                                                int i44 = i42 - i43;
                                                                                long jM793offsetNN6EwU = ConstraintsKt.m793offsetNN6EwU(-i41, -iMo75roundToPx0680j_44, j);
                                                                                LazyListItemProviderImpl lazyListItemProviderImpl = (LazyListItemProviderImpl) kProperty0.invoke();
                                                                                LazyItemScopeImpl lazyItemScopeImpl22 = lazyListItemProviderImpl.itemScope;
                                                                                int iM784getMaxWidthimpl = Constraints.m784getMaxWidthimpl(jM793offsetNN6EwU);
                                                                                int iM783getMaxHeightimpl = Constraints.m783getMaxHeightimpl(jM793offsetNN6EwU);
                                                                                lazyItemScopeImpl22.maxWidthState.setIntValue(iM784getMaxWidthimpl);
                                                                                lazyItemScopeImpl22.maxHeightState.setIntValue(iM783getMaxHeightimpl);
                                                                                Arrangement$Horizontal arrangement$Horizontal5 = arrangement$Horizontal3;
                                                                                Arrangement$Vertical arrangement$Vertical6 = arrangement$Vertical52;
                                                                                if (z8) {
                                                                                    if (arrangement$Vertical6 == null) {
                                                                                        throw Fragment$5$$ExternalSyntheticOutline0.m("null verticalArrangement when isVertical == true");
                                                                                    }
                                                                                    fMo112getSpacingD9Ej5fM = arrangement$Vertical6.mo112getSpacingD9Ej5fM();
                                                                                } else {
                                                                                    if (arrangement$Horizontal5 == null) {
                                                                                        throw Fragment$5$$ExternalSyntheticOutline0.m("null horizontalAlignment when isVertical == false");
                                                                                    }
                                                                                    fMo112getSpacingD9Ej5fM = arrangement$Horizontal5.mo112getSpacingD9Ej5fM();
                                                                                }
                                                                                int iMo75roundToPx0680j_45 = subcomposeMeasureScope2.mo75roundToPx0680j_4(fMo112getSpacingD9Ej5fM);
                                                                                int itemCount = lazyListItemProviderImpl.getItemCount();
                                                                                long j3 = (iMo75roundToPx0680j_4 << 32) | (iMo75roundToPx0680j_43 & 4294967295L);
                                                                                int iM783getMaxHeightimpl2 = z8 ? Constraints.m783getMaxHeightimpl(j) - iMo75roundToPx0680j_44 : Constraints.m784getMaxWidthimpl(j) - i41;
                                                                                int i45 = i43;
                                                                                LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12 = new LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1(jM793offsetNN6EwU, z, lazyListItemProviderImpl, lazyLayoutMeasureScopeImpl, itemCount, iMo75roundToPx0680j_45, horizontal2, vertical3, i45, i44, j3, lazyListState3);
                                                                                int i46 = itemCount;
                                                                                LazyListItemProviderImpl lazyListItemProviderImpl2 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.itemProvider;
                                                                                StatusLine statusLine2 = lazyListItemProviderImpl2.keyIndexMap;
                                                                                Snapshot currentThreadSnapshot = Lock.getCurrentThreadSnapshot();
                                                                                Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                                                                                Snapshot snapshotMakeCurrentNonObservable = Lock.makeCurrentNonObservable(currentThreadSnapshot);
                                                                                try {
                                                                                    int firstVisibleItemIndex = lazyListState5.getFirstVisibleItemIndex();
                                                                                    LazyListScrollPosition lazyListScrollPosition = lazyListState5.scrollPosition;
                                                                                    LazyListItemProviderImpl lazyListItemProviderImpl3 = lazyListItemProviderImpl2;
                                                                                    int iFindIndexByKey = LazyLayoutKt.findIndexByKey(firstVisibleItemIndex, lazyListItemProviderImpl, lazyListScrollPosition.lastKnownFirstItemKey);
                                                                                    if (firstVisibleItemIndex != iFindIndexByKey) {
                                                                                        statusLine = statusLine2;
                                                                                        lazyListScrollPosition.index$delegate.setIntValue(iFindIndexByKey);
                                                                                        lazyListScrollPosition.nearestRangeState.update(firstVisibleItemIndex);
                                                                                    } else {
                                                                                        statusLine = statusLine2;
                                                                                    }
                                                                                    int firstVisibleItemScrollOffset = lazyListState5.getFirstVisibleItemScrollOffset();
                                                                                    Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                                                                                    MutableIntList mutableIntListCalculateLazyLayoutPinnedIndices = LazyLayoutKt.calculateLazyLayoutPinnedIndices(lazyListItemProviderImpl, lazyListState5.pinnedItems, lazyListState5.beyondBoundsInfo);
                                                                                    float fFloatValue = (subcomposeMeasureScope2.isLookingAhead() || !z7) ? lazyListState5.scrollToBeConsumed : ((Number) ((AnimationState) lazyListState5._lazyLayoutScrollDeltaBetweenPasses.referenceQueue).value$delegate.getValue()).floatValue();
                                                                                    LazyLayoutItemAnimator lazyLayoutItemAnimator = lazyListState5.itemAnimator;
                                                                                    boolean zIsLookingAhead = subcomposeMeasureScope2.isLookingAhead();
                                                                                    MutableState mutableState = lazyListState5.placementScopeInvalidator;
                                                                                    boolean z9 = !lazyListState5.skipItemPlacementAnimation;
                                                                                    if (i45 < 0) {
                                                                                        InlineClassHelperKt.throwIllegalArgumentException("invalid beforeContentPadding");
                                                                                    }
                                                                                    if (i44 < 0) {
                                                                                        InlineClassHelperKt.throwIllegalArgumentException("invalid afterContentPadding");
                                                                                    }
                                                                                    EmptyMap emptyMap2 = EmptyMap.INSTANCE;
                                                                                    boolean z10 = z;
                                                                                    int i47 = firstVisibleItemScrollOffset;
                                                                                    CoroutineScope coroutineScope2 = coroutineScope;
                                                                                    GraphicsContext graphicsContext2 = graphicsContext;
                                                                                    EmptyList emptyList = EmptyList.INSTANCE;
                                                                                    if (i46 <= 0) {
                                                                                        int iM786getMinWidthimpl = Constraints.m786getMinWidthimpl(jM793offsetNN6EwU);
                                                                                        int iM785getMinHeightimpl = Constraints.m785getMinHeightimpl(jM793offsetNN6EwU);
                                                                                        lazyLayoutItemAnimator.onMeasured(0, iM786getMinWidthimpl, iM785getMinHeightimpl, new ArrayList(), statusLine, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12, z10, zIsLookingAhead, 1, z7, 0, 0, coroutineScope2, graphicsContext2, true);
                                                                                        if (!zIsLookingAhead) {
                                                                                            long jM173getMinSizeToFitDisappearingItemsYbymL2g = lazyLayoutItemAnimator.m173getMinSizeToFitDisappearingItemsYbymL2g();
                                                                                            if (!IntSize.m810equalsimpl0(jM173getMinSizeToFitDisappearingItemsYbymL2g, 0L)) {
                                                                                                iM786getMinWidthimpl = ConstraintsKt.m792constrainWidthK40F9xA((int) (jM173getMinSizeToFitDisappearingItemsYbymL2g >> 32), jM793offsetNN6EwU);
                                                                                                iM785getMinHeightimpl = ConstraintsKt.m791constrainHeightK40F9xA((int) (jM173getMinSizeToFitDisappearingItemsYbymL2g & 4294967295L), jM793offsetNN6EwU);
                                                                                            }
                                                                                        }
                                                                                        MeasureResult measureResultLayout = subcomposeMeasureScope2.layout(ConstraintsKt.m792constrainWidthK40F9xA(iM786getMinWidthimpl + i41, j), ConstraintsKt.m791constrainHeightK40F9xA(iM785getMinHeightimpl + iMo75roundToPx0680j_44, j), emptyMap2, new OffsetKt$$ExternalSyntheticLambda0((byte) 13));
                                                                                        int i48 = -i45;
                                                                                        int i49 = iM783getMaxHeightimpl2 + i44;
                                                                                        if (!z10) {
                                                                                            orientation22 = orientation2;
                                                                                        }
                                                                                        subcomposeMeasureScope = subcomposeMeasureScope2;
                                                                                        lazyListState4 = lazyListState5;
                                                                                        lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, CropImageView.DEFAULT_ASPECT_RATIO, measureResultLayout, CropImageView.DEFAULT_ASPECT_RATIO, false, coroutineScope2, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.childConstraints, 0, emptyList, i48, i49, 0, orientation22, i44, iMo75roundToPx0680j_45);
                                                                                        lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                                                                    } else {
                                                                                        lazyListState4 = lazyListState5;
                                                                                        int i50 = iMo75roundToPx0680j_44;
                                                                                        if (iFindIndexByKey >= i46) {
                                                                                            iFindIndexByKey = i46 - 1;
                                                                                            i47 = 0;
                                                                                        }
                                                                                        int iRound = Math.round(fFloatValue);
                                                                                        int i51 = i47 - iRound;
                                                                                        if (iFindIndexByKey == 0 && i51 < 0) {
                                                                                            iRound += i51;
                                                                                            i51 = 0;
                                                                                        }
                                                                                        ArrayDeque arrayDeque2 = new ArrayDeque();
                                                                                        int i52 = -i45;
                                                                                        int i53 = iFindIndexByKey;
                                                                                        int i54 = i52 + (iMo75roundToPx0680j_45 < 0 ? iMo75roundToPx0680j_45 : 0);
                                                                                        int mainAxisSizeWithSpacings = i51 + i54;
                                                                                        float f3 = fFloatValue;
                                                                                        int iMax = 0;
                                                                                        while (true) {
                                                                                            j2 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.childConstraints;
                                                                                            if (mainAxisSizeWithSpacings >= 0 || i53 <= 0) {
                                                                                                break;
                                                                                            }
                                                                                            int i55 = i50;
                                                                                            int i56 = i53 - 1;
                                                                                            LazyListMeasuredItem lazyListMeasuredItemM161getAndMeasure0kLqBqw = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m161getAndMeasure0kLqBqw(i56, j2);
                                                                                            arrayDeque2.add(0, lazyListMeasuredItemM161getAndMeasure0kLqBqw);
                                                                                            iMax = Math.max(iMax, lazyListMeasuredItemM161getAndMeasure0kLqBqw.crossAxisSize);
                                                                                            mainAxisSizeWithSpacings += lazyListMeasuredItemM161getAndMeasure0kLqBqw.getMainAxisSizeWithSpacings();
                                                                                            i53 = i56;
                                                                                            i50 = i55;
                                                                                        }
                                                                                        int i57 = i50;
                                                                                        if (mainAxisSizeWithSpacings < i54) {
                                                                                            iRound -= i54 - mainAxisSizeWithSpacings;
                                                                                            mainAxisSizeWithSpacings = i54;
                                                                                        }
                                                                                        int i58 = iRound;
                                                                                        int i59 = mainAxisSizeWithSpacings - i54;
                                                                                        int i60 = iM783getMaxHeightimpl2 + i44;
                                                                                        int i61 = i60 >= 0 ? i60 : 0;
                                                                                        int i62 = iMax;
                                                                                        int mainAxisSizeWithSpacings2 = -i59;
                                                                                        int i63 = i53;
                                                                                        int i64 = 0;
                                                                                        boolean z11 = false;
                                                                                        while (i64 < arrayDeque2.size) {
                                                                                            if (mainAxisSizeWithSpacings2 >= i61) {
                                                                                                arrayDeque2.removeAt(i64);
                                                                                                z11 = true;
                                                                                            } else {
                                                                                                i63++;
                                                                                                int mainAxisSizeWithSpacings3 = ((LazyListMeasuredItem) arrayDeque2.get(i64)).getMainAxisSizeWithSpacings() + mainAxisSizeWithSpacings2;
                                                                                                i64++;
                                                                                                mainAxisSizeWithSpacings2 = mainAxisSizeWithSpacings3;
                                                                                            }
                                                                                        }
                                                                                        int iMax2 = i62;
                                                                                        int mainAxisSizeWithSpacings4 = i59;
                                                                                        boolean z12 = z11;
                                                                                        int i65 = i63;
                                                                                        while (i65 < i46 && (mainAxisSizeWithSpacings2 < i61 || mainAxisSizeWithSpacings2 <= 0 || arrayDeque2.isEmpty())) {
                                                                                            int i66 = i61;
                                                                                            LazyListMeasuredItem lazyListMeasuredItemM161getAndMeasure0kLqBqw2 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m161getAndMeasure0kLqBqw(i65, j2);
                                                                                            mainAxisSizeWithSpacings2 = lazyListMeasuredItemM161getAndMeasure0kLqBqw2.getMainAxisSizeWithSpacings() + mainAxisSizeWithSpacings2;
                                                                                            if (mainAxisSizeWithSpacings2 <= i54) {
                                                                                                i40 = i54;
                                                                                                if (i65 != i46 - 1) {
                                                                                                    i53 = i65 + 1;
                                                                                                    mainAxisSizeWithSpacings4 -= lazyListMeasuredItemM161getAndMeasure0kLqBqw2.getMainAxisSizeWithSpacings();
                                                                                                    z12 = true;
                                                                                                }
                                                                                                i65++;
                                                                                                i61 = i66;
                                                                                                i54 = i40;
                                                                                            } else {
                                                                                                i40 = i54;
                                                                                            }
                                                                                            iMax2 = Math.max(iMax2, lazyListMeasuredItemM161getAndMeasure0kLqBqw2.crossAxisSize);
                                                                                            arrayDeque2.addLast(lazyListMeasuredItemM161getAndMeasure0kLqBqw2);
                                                                                            i65++;
                                                                                            i61 = i66;
                                                                                            i54 = i40;
                                                                                        }
                                                                                        if (mainAxisSizeWithSpacings2 < iM783getMaxHeightimpl2) {
                                                                                            int i67 = iM783getMaxHeightimpl2 - mainAxisSizeWithSpacings2;
                                                                                            int i68 = mainAxisSizeWithSpacings2 + i67;
                                                                                            int mainAxisSizeWithSpacings5 = mainAxisSizeWithSpacings4 - i67;
                                                                                            while (mainAxisSizeWithSpacings5 < i45 && i53 > 0) {
                                                                                                int i69 = i67;
                                                                                                int i70 = i53 - 1;
                                                                                                int i71 = i68;
                                                                                                LazyListMeasuredItem lazyListMeasuredItemM161getAndMeasure0kLqBqw3 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m161getAndMeasure0kLqBqw(i70, j2);
                                                                                                i53 = i70;
                                                                                                arrayDeque2.add(0, lazyListMeasuredItemM161getAndMeasure0kLqBqw3);
                                                                                                iMax2 = Math.max(iMax2, lazyListMeasuredItemM161getAndMeasure0kLqBqw3.crossAxisSize);
                                                                                                mainAxisSizeWithSpacings5 += lazyListMeasuredItemM161getAndMeasure0kLqBqw3.getMainAxisSizeWithSpacings();
                                                                                                i68 = i71;
                                                                                                i67 = i69;
                                                                                            }
                                                                                            int i72 = i67;
                                                                                            int i73 = i68;
                                                                                            i26 = i58;
                                                                                            int i74 = i26 + i72;
                                                                                            if (mainAxisSizeWithSpacings5 < 0) {
                                                                                                int i75 = i74 + mainAxisSizeWithSpacings5;
                                                                                                int i76 = i73 + mainAxisSizeWithSpacings5;
                                                                                                i29 = iMax2;
                                                                                                i27 = i76;
                                                                                                i30 = i53;
                                                                                                i31 = i75;
                                                                                                i28 = 0;
                                                                                            } else {
                                                                                                i28 = mainAxisSizeWithSpacings5;
                                                                                                i27 = i73;
                                                                                                i29 = iMax2;
                                                                                                i30 = i53;
                                                                                                i31 = i74;
                                                                                            }
                                                                                        } else {
                                                                                            i26 = i58;
                                                                                            i27 = mainAxisSizeWithSpacings2;
                                                                                            i28 = mainAxisSizeWithSpacings4;
                                                                                            i29 = iMax2;
                                                                                            i30 = i53;
                                                                                            i31 = i26;
                                                                                        }
                                                                                        int i77 = i65;
                                                                                        if (Integer.signum(Math.round(f3)) != Integer.signum(i31) || Math.abs(Math.round(f3)) < Math.abs(i31)) {
                                                                                            i32 = i31;
                                                                                            f = f3;
                                                                                        } else {
                                                                                            i32 = i31;
                                                                                            f = i32;
                                                                                        }
                                                                                        float f4 = f3 - f;
                                                                                        float f5 = CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                        if (zIsLookingAhead && i32 > i26 && f4 <= CropImageView.DEFAULT_ASPECT_RATIO) {
                                                                                            f5 = (i32 - i26) + f4;
                                                                                        }
                                                                                        float f6 = f5;
                                                                                        if (i28 < 0) {
                                                                                            InlineClassHelperKt.throwIllegalArgumentException("negative currentFirstItemScrollOffset");
                                                                                        }
                                                                                        int i78 = -i28;
                                                                                        LazyListMeasuredItem lazyListMeasuredItem3 = (LazyListMeasuredItem) arrayDeque2.first();
                                                                                        if (i45 > 0 || iMo75roundToPx0680j_45 < 0) {
                                                                                            i33 = i78;
                                                                                            int size2 = arrayDeque2.getSize();
                                                                                            LazyListMeasuredItem lazyListMeasuredItem4 = lazyListMeasuredItem3;
                                                                                            int i79 = 0;
                                                                                            while (i79 < size2) {
                                                                                                int i80 = size2;
                                                                                                int mainAxisSizeWithSpacings6 = ((LazyListMeasuredItem) arrayDeque2.get(i79)).getMainAxisSizeWithSpacings();
                                                                                                if (i28 == 0 || mainAxisSizeWithSpacings6 > i28 || i79 == arrayDeque2.getSize() - 1) {
                                                                                                    break;
                                                                                                }
                                                                                                i28 -= mainAxisSizeWithSpacings6;
                                                                                                i79++;
                                                                                                lazyListMeasuredItem4 = (LazyListMeasuredItem) arrayDeque2.get(i79);
                                                                                                size2 = i80;
                                                                                            }
                                                                                            lazyListMeasuredItem = lazyListMeasuredItem4;
                                                                                        } else {
                                                                                            i33 = i78;
                                                                                            lazyListMeasuredItem = lazyListMeasuredItem3;
                                                                                        }
                                                                                        int i81 = i28;
                                                                                        int iMax3 = Math.max(0, i30);
                                                                                        int i82 = i30 - 1;
                                                                                        if (iMax3 <= i82) {
                                                                                            List arrayList3 = null;
                                                                                            while (true) {
                                                                                                if (arrayList3 == null) {
                                                                                                    arrayList3 = new ArrayList();
                                                                                                }
                                                                                                i34 = i46;
                                                                                                arrayList = arrayList3;
                                                                                                arrayList.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m161getAndMeasure0kLqBqw(i82, j2));
                                                                                                if (i82 == iMax3) {
                                                                                                    break;
                                                                                                }
                                                                                                i82--;
                                                                                                arrayList3 = arrayList;
                                                                                                i46 = i34;
                                                                                            }
                                                                                        } else {
                                                                                            i34 = i46;
                                                                                            arrayList = null;
                                                                                        }
                                                                                        int[] iArr = mutableIntListCalculateLazyLayoutPinnedIndices.content;
                                                                                        for (int i83 = mutableIntListCalculateLazyLayoutPinnedIndices._size - 1; -1 < i83; i83--) {
                                                                                            int i84 = iArr[i83];
                                                                                            if (i84 < iMax3) {
                                                                                                if (arrayList == null) {
                                                                                                    arrayList = new ArrayList();
                                                                                                }
                                                                                                arrayList.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m161getAndMeasure0kLqBqw(i84, j2));
                                                                                            }
                                                                                        }
                                                                                        if (arrayList == null) {
                                                                                            arrayList = emptyList;
                                                                                        }
                                                                                        int iMax4 = i29;
                                                                                        int i85 = 0;
                                                                                        for (int size3 = arrayList.size(); i85 < size3; size3 = size3) {
                                                                                            iMax4 = Math.max(iMax4, ((LazyListMeasuredItem) arrayList.get(i85)).crossAxisSize);
                                                                                            i85++;
                                                                                        }
                                                                                        int iMin = Math.min(((LazyListMeasuredItem) CollectionsKt.last(arrayDeque2)).index, i34 - 1);
                                                                                        int i86 = ((LazyListMeasuredItem) CollectionsKt.last(arrayDeque2)).index + 1;
                                                                                        if (i86 <= iMin) {
                                                                                            ArrayList arrayList4 = null;
                                                                                            while (true) {
                                                                                                if (arrayList4 == null) {
                                                                                                    arrayList4 = new ArrayList();
                                                                                                }
                                                                                                i35 = iMax4;
                                                                                                f2 = f;
                                                                                                arrayList2 = arrayList4;
                                                                                                arrayList2.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m161getAndMeasure0kLqBqw(i86, j2));
                                                                                                if (i86 == iMin) {
                                                                                                    break;
                                                                                                }
                                                                                                i86++;
                                                                                                arrayList4 = arrayList2;
                                                                                                iMax4 = i35;
                                                                                                f = f2;
                                                                                            }
                                                                                        } else {
                                                                                            i35 = iMax4;
                                                                                            f2 = f;
                                                                                            arrayList2 = null;
                                                                                        }
                                                                                        if (arrayList2 != null && ((LazyListMeasuredItem) CollectionsKt.last(arrayList2)).index > iMin) {
                                                                                            iMin = ((LazyListMeasuredItem) CollectionsKt.last(arrayList2)).index;
                                                                                        }
                                                                                        int[] iArr2 = mutableIntListCalculateLazyLayoutPinnedIndices.content;
                                                                                        int i87 = mutableIntListCalculateLazyLayoutPinnedIndices._size;
                                                                                        List arrayList5 = arrayList2;
                                                                                        int i88 = 0;
                                                                                        while (i88 < i87) {
                                                                                            int i89 = i87;
                                                                                            int i90 = iArr2[i88];
                                                                                            if (i90 > iMin) {
                                                                                                if (arrayList5 == null) {
                                                                                                    arrayList5 = new ArrayList();
                                                                                                }
                                                                                                arrayList5.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m161getAndMeasure0kLqBqw(i90, j2));
                                                                                            }
                                                                                            i88++;
                                                                                            i87 = i89;
                                                                                        }
                                                                                        if (arrayList5 == null) {
                                                                                            arrayList5 = emptyList;
                                                                                        }
                                                                                        int size4 = arrayList5.size();
                                                                                        int iMax5 = i35;
                                                                                        for (int i91 = 0; i91 < size4; i91++) {
                                                                                            iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayList5.get(i91)).crossAxisSize);
                                                                                        }
                                                                                        boolean z13 = Intrinsics.areEqual(lazyListMeasuredItem, arrayDeque2.first()) && arrayList.isEmpty() && arrayList5.isEmpty();
                                                                                        int iM792constrainWidthK40F9xA = ConstraintsKt.m792constrainWidthK40F9xA(z10 ? iMax5 : i27, jM793offsetNN6EwU);
                                                                                        if (z10) {
                                                                                            iMax5 = i27;
                                                                                        }
                                                                                        int iM791constrainHeightK40F9xA2 = ConstraintsKt.m791constrainHeightK40F9xA(iMax5, jM793offsetNN6EwU);
                                                                                        int i92 = z10 ? iM791constrainHeightK40F9xA2 : iM792constrainWidthK40F9xA;
                                                                                        boolean z14 = i27 < Math.min(i92, iM783getMaxHeightimpl2);
                                                                                        if (z14 && i33 != 0) {
                                                                                            InlineClassHelperKt.throwIllegalStateException("non-zero itemsScrollOffset");
                                                                                        }
                                                                                        boolean z15 = z13;
                                                                                        ArrayList arrayList6 = new ArrayList(arrayList5.size() + arrayList.size() + arrayDeque2.getSize());
                                                                                        if (z14) {
                                                                                            if (!arrayList.isEmpty() || !arrayList5.isEmpty()) {
                                                                                                InlineClassHelperKt.throwIllegalArgumentException("no extra items");
                                                                                            }
                                                                                            int size5 = arrayDeque2.getSize();
                                                                                            int[] iArr3 = new int[size5];
                                                                                            for (int i93 = 0; i93 < size5; i93++) {
                                                                                                iArr3[i93] = ((LazyListMeasuredItem) arrayDeque2.get(i93)).size;
                                                                                            }
                                                                                            int[] iArr4 = new int[size5];
                                                                                            if (z10) {
                                                                                                if (arrangement$Vertical6 == null) {
                                                                                                    throw Fragment$5$$ExternalSyntheticOutline0.m("null verticalArrangement when isVertical == true");
                                                                                                }
                                                                                                arrangement$Vertical6.arrange(lazyLayoutMeasureScopeImpl, i92, iArr3, iArr4);
                                                                                                i36 = iM783getMaxHeightimpl2;
                                                                                                lazyListMeasuredItem2 = lazyListMeasuredItem;
                                                                                                i38 = 0;
                                                                                            } else {
                                                                                                if (arrangement$Horizontal5 == null) {
                                                                                                    throw Fragment$5$$ExternalSyntheticOutline0.m("null horizontalArrangement when isVertical == false");
                                                                                                }
                                                                                                i36 = iM783getMaxHeightimpl2;
                                                                                                lazyListMeasuredItem2 = lazyListMeasuredItem;
                                                                                                i38 = 0;
                                                                                                arrangement$Horizontal5.arrange(lazyLayoutMeasureScopeImpl, i92, iArr3, LayoutDirection.Ltr, iArr4);
                                                                                            }
                                                                                            IntRange indices = ArraysKt.getIndices(iArr4);
                                                                                            int i94 = indices.last;
                                                                                            int i95 = indices.step;
                                                                                            if ((i95 > 0 && i94 >= 0) || (i95 < 0 && i94 <= 0)) {
                                                                                                int i96 = i38;
                                                                                                while (true) {
                                                                                                    int i97 = iArr4[i96];
                                                                                                    LazyListMeasuredItem lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque2.get(i96);
                                                                                                    lazyListMeasuredItem5.position(i97, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2);
                                                                                                    arrayList6.add(lazyListMeasuredItem5);
                                                                                                    if (i96 == i94) {
                                                                                                        break;
                                                                                                    }
                                                                                                    i96 += i95;
                                                                                                }
                                                                                            }
                                                                                            emptyMap = emptyMap2;
                                                                                            i37 = i77;
                                                                                        } else {
                                                                                            i36 = iM783getMaxHeightimpl2;
                                                                                            lazyListMeasuredItem2 = lazyListMeasuredItem;
                                                                                            emptyMap = emptyMap2;
                                                                                            i37 = i77;
                                                                                            i38 = 0;
                                                                                            int size6 = arrayList.size();
                                                                                            int mainAxisSizeWithSpacings7 = i33;
                                                                                            int i98 = 0;
                                                                                            while (i98 < size6) {
                                                                                                int i99 = size6;
                                                                                                LazyListMeasuredItem lazyListMeasuredItem6 = (LazyListMeasuredItem) arrayList.get(i98);
                                                                                                mainAxisSizeWithSpacings7 -= lazyListMeasuredItem6.getMainAxisSizeWithSpacings();
                                                                                                lazyListMeasuredItem6.position(mainAxisSizeWithSpacings7, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2);
                                                                                                arrayList6.add(lazyListMeasuredItem6);
                                                                                                i98++;
                                                                                                size6 = i99;
                                                                                            }
                                                                                            int size7 = arrayDeque2.getSize();
                                                                                            int mainAxisSizeWithSpacings8 = i33;
                                                                                            for (int i100 = 0; i100 < size7; i100++) {
                                                                                                LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) arrayDeque2.get(i100);
                                                                                                lazyListMeasuredItem7.position(mainAxisSizeWithSpacings8, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2);
                                                                                                arrayList6.add(lazyListMeasuredItem7);
                                                                                                mainAxisSizeWithSpacings8 += lazyListMeasuredItem7.getMainAxisSizeWithSpacings();
                                                                                            }
                                                                                            int size8 = arrayList5.size();
                                                                                            for (int i101 = 0; i101 < size8; i101++) {
                                                                                                LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayList5.get(i101);
                                                                                                lazyListMeasuredItem8.position(mainAxisSizeWithSpacings8, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2);
                                                                                                arrayList6.add(lazyListMeasuredItem8);
                                                                                                mainAxisSizeWithSpacings8 += lazyListMeasuredItem8.getMainAxisSizeWithSpacings();
                                                                                            }
                                                                                        }
                                                                                        float f7 = f2;
                                                                                        int i102 = i27;
                                                                                        lazyLayoutItemAnimator.onMeasured((int) f7, iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA2, arrayList6, statusLine, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12, z10, zIsLookingAhead, 1, z7, i81, i102, coroutineScope2, graphicsContext2, z9);
                                                                                        if (zIsLookingAhead) {
                                                                                            arrayDeque = arrayDeque2;
                                                                                        } else {
                                                                                            long jM173getMinSizeToFitDisappearingItemsYbymL2g2 = lazyLayoutItemAnimator.m173getMinSizeToFitDisappearingItemsYbymL2g();
                                                                                            arrayDeque = arrayDeque2;
                                                                                            if (!IntSize.m810equalsimpl0(jM173getMinSizeToFitDisappearingItemsYbymL2g2, 0L)) {
                                                                                                int i103 = z10 ? iM791constrainHeightK40F9xA2 : iM792constrainWidthK40F9xA;
                                                                                                iM792constrainWidthK40F9xA = ConstraintsKt.m792constrainWidthK40F9xA(Math.max(iM792constrainWidthK40F9xA, (int) (jM173getMinSizeToFitDisappearingItemsYbymL2g2 >> 32)), jM793offsetNN6EwU);
                                                                                                iM791constrainHeightK40F9xA = ConstraintsKt.m791constrainHeightK40F9xA(Math.max(iM791constrainHeightK40F9xA2, (int) (jM173getMinSizeToFitDisappearingItemsYbymL2g2 & 4294967295L)), jM793offsetNN6EwU);
                                                                                                int i104 = z10 ? iM791constrainHeightK40F9xA : iM792constrainWidthK40F9xA;
                                                                                                if (i104 != i103) {
                                                                                                    int size9 = arrayList6.size();
                                                                                                    for (int i105 = i38; i105 < size9; i105++) {
                                                                                                        LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayList6.get(i105);
                                                                                                        lazyListMeasuredItem9.mainAxisLayoutSize = i104;
                                                                                                        lazyListMeasuredItem9.maxMainAxisOffset = lazyListMeasuredItem9.afterContentPadding + i104;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            int i1062 = iM792constrainWidthK40F9xA;
                                                                                            LazyListMeasuredItem lazyListMeasuredItem102 = (LazyListMeasuredItem) arrayDeque.firstOrNull();
                                                                                            int i107 = lazyListMeasuredItem102 == null ? lazyListMeasuredItem102.index : i38;
                                                                                            LazyListMeasuredItem lazyListMeasuredItem112 = (LazyListMeasuredItem) arrayDeque.lastOrNull();
                                                                                            int i108 = lazyListMeasuredItem112 == null ? lazyListMeasuredItem112.index : i38;
                                                                                            mutableIntList = lazyListItemProviderImpl3.intervalContent._headerIndexes;
                                                                                            if (mutableIntList == null) {
                                                                                                mutableIntList = IntListKt.EmptyIntList;
                                                                                            }
                                                                                            int i1092 = iM791constrainHeightK40F9xA;
                                                                                            List listApplyStickyItems2 = LazyLayoutKt.applyStickyItems(noKey, i107, i108, arrayList6, mutableIntList, i45, i1062, i1092, z10, new ScrollState$$ExternalSyntheticLambda0((byte) 13, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12));
                                                                                            if (z15) {
                                                                                                LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) arrayDeque.firstOrNull();
                                                                                                if (lazyListMeasuredItem12 != null) {
                                                                                                    numValueOf = Integer.valueOf(lazyListMeasuredItem12.index);
                                                                                                }
                                                                                                if (z15) {
                                                                                                }
                                                                                            } else {
                                                                                                LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) CollectionsKt.firstOrNull((List) arrayList6);
                                                                                                numValueOf = lazyListMeasuredItem13 != null ? Integer.valueOf(lazyListMeasuredItem13.index) : null;
                                                                                                if (z15) {
                                                                                                    LazyListMeasuredItem lazyListMeasuredItem14 = (LazyListMeasuredItem) arrayDeque.lastOrNull();
                                                                                                    if (lazyListMeasuredItem14 != null) {
                                                                                                        numValueOf2 = Integer.valueOf(lazyListMeasuredItem14.index);
                                                                                                    }
                                                                                                    int i1102 = i34;
                                                                                                    if (i37 >= i1102) {
                                                                                                        MeasureResult measureResultLayout22 = subcomposeMeasureScope2.layout(ConstraintsKt.m792constrainWidthK40F9xA(i1062 + i41, j), ConstraintsKt.m791constrainHeightK40F9xA(i1092 + i57, j), emptyMap, new LazyListMeasureKt$$ExternalSyntheticLambda2(mutableState, arrayList6, listApplyStickyItems2, zIsLookingAhead, (byte) 0));
                                                                                                        List listUpdatedVisibleItems2 = LazyLayoutKt.updatedVisibleItems(numValueOf == null ? numValueOf.intValue() : i38, numValueOf2 == null ? numValueOf2.intValue() : i38, arrayList6, listApplyStickyItems2);
                                                                                                        if (!z10) {
                                                                                                        }
                                                                                                        size = listApplyStickyItems2.size();
                                                                                                        i39 = i38;
                                                                                                        int i1112 = i39;
                                                                                                        while (i39 < size) {
                                                                                                        }
                                                                                                        lazyListItemProviderImpl3 = lazyListItemProviderImpl3;
                                                                                                        lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                                                                                        subcomposeMeasureScope = subcomposeMeasureScope2;
                                                                                                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i81, i112, f7, measureResultLayout22, f6, z12, coroutineScope2, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.childConstraints, i1112, listUpdatedVisibleItems2, i52, i60, i1102, orientation22, i44, iMo75roundToPx0680j_45);
                                                                                                    }
                                                                                                } else {
                                                                                                    LazyListMeasuredItem lazyListMeasuredItem15 = (LazyListMeasuredItem) CollectionsKt.lastOrNull(arrayList6);
                                                                                                    numValueOf2 = lazyListMeasuredItem15 != null ? Integer.valueOf(lazyListMeasuredItem15.index) : null;
                                                                                                    int i11022 = i34;
                                                                                                    int i112 = (i37 >= i11022 || i102 > i36) ? 1 : i38;
                                                                                                    MeasureResult measureResultLayout222 = subcomposeMeasureScope2.layout(ConstraintsKt.m792constrainWidthK40F9xA(i1062 + i41, j), ConstraintsKt.m791constrainHeightK40F9xA(i1092 + i57, j), emptyMap, new LazyListMeasureKt$$ExternalSyntheticLambda2(mutableState, arrayList6, listApplyStickyItems2, zIsLookingAhead, (byte) 0));
                                                                                                    List listUpdatedVisibleItems22 = LazyLayoutKt.updatedVisibleItems(numValueOf == null ? numValueOf.intValue() : i38, numValueOf2 == null ? numValueOf2.intValue() : i38, arrayList6, listApplyStickyItems2);
                                                                                                    if (!z10) {
                                                                                                        orientation22 = orientation2;
                                                                                                    }
                                                                                                    size = listApplyStickyItems2.size();
                                                                                                    i39 = i38;
                                                                                                    int i11122 = i39;
                                                                                                    while (i39 < size) {
                                                                                                        i11122 += ((LazyListMeasuredItem) listApplyStickyItems2.get(i39)).size;
                                                                                                        i39++;
                                                                                                    }
                                                                                                    lazyListItemProviderImpl3 = lazyListItemProviderImpl3;
                                                                                                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                                                                                    subcomposeMeasureScope = subcomposeMeasureScope2;
                                                                                                    lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem2, i81, i112, f7, measureResultLayout222, f6, z12, coroutineScope2, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.childConstraints, i11122, listUpdatedVisibleItems22, i52, i60, i11022, orientation22, i44, iMo75roundToPx0680j_45);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        iM791constrainHeightK40F9xA = iM791constrainHeightK40F9xA2;
                                                                                        int i10622 = iM792constrainWidthK40F9xA;
                                                                                        LazyListMeasuredItem lazyListMeasuredItem1022 = (LazyListMeasuredItem) arrayDeque.firstOrNull();
                                                                                        if (lazyListMeasuredItem1022 == null) {
                                                                                        }
                                                                                        LazyListMeasuredItem lazyListMeasuredItem1122 = (LazyListMeasuredItem) arrayDeque.lastOrNull();
                                                                                        if (lazyListMeasuredItem1122 == null) {
                                                                                        }
                                                                                        mutableIntList = lazyListItemProviderImpl3.intervalContent._headerIndexes;
                                                                                        if (mutableIntList == null) {
                                                                                        }
                                                                                        int i10922 = iM791constrainHeightK40F9xA;
                                                                                        List listApplyStickyItems22 = LazyLayoutKt.applyStickyItems(noKey, i107, i108, arrayList6, mutableIntList, i45, i10622, i10922, z10, new ScrollState$$ExternalSyntheticLambda0((byte) 13, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12));
                                                                                        if (z15) {
                                                                                        }
                                                                                    }
                                                                                    LazyListMeasureResult lazyListMeasureResult2 = lazyListMeasureResult;
                                                                                    LazyListState lazyListState6 = lazyListState4;
                                                                                    lazyListState6.applyMeasureResult$foundation(lazyListMeasureResult2, subcomposeMeasureScope.isLookingAhead(), false);
                                                                                    Object obj2 = lazyListState6.prefetchStrategy;
                                                                                    CacheWindowLogic cacheWindowLogic = obj2 instanceof CacheWindowLogic ? (CacheWindowLogic) obj2 : null;
                                                                                    if (cacheWindowLogic == null) {
                                                                                        return lazyListMeasureResult2;
                                                                                    }
                                                                                    List list = lazyListMeasureResult2.visibleItemsInfo;
                                                                                    Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
                                                                                    try {
                                                                                        if (cacheWindowLogic.hasValidBounds() && !list.isEmpty()) {
                                                                                            int i113 = ((LazyListMeasuredItem) CollectionsKt.first(list)).index;
                                                                                            int i114 = ((LazyListMeasuredItem) CollectionsKt.last(list)).index;
                                                                                            int i115 = cacheWindowLogic.getPerLaneCacheWindowStartIndex()[0];
                                                                                            LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$13 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1;
                                                                                            while (true) {
                                                                                                lazyLayoutMeasureScopeImpl2 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$13.measureScope;
                                                                                                if (i115 >= i113) {
                                                                                                    break;
                                                                                                }
                                                                                                if (i115 >= 0 && i115 < lazyListItemProviderImpl3.getItemCount()) {
                                                                                                    lazyLayoutMeasureScopeImpl2.compose(i115);
                                                                                                }
                                                                                                i115++;
                                                                                            }
                                                                                            int i116 = i114 + 1;
                                                                                            int i117 = cacheWindowLogic.getPerLaneCacheWindowEndItemIndex()[0];
                                                                                            if (i116 <= i117) {
                                                                                                while (true) {
                                                                                                    if (i116 >= 0) {
                                                                                                        if (i116 < lazyListItemProviderImpl3.getItemCount()) {
                                                                                                            lazyLayoutMeasureScopeImpl2.compose(i116);
                                                                                                        }
                                                                                                    }
                                                                                                    if (i116 == i117) {
                                                                                                        break;
                                                                                                    }
                                                                                                    i116++;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        return lazyListMeasureResult2;
                                                                                    } finally {
                                                                                        Trace.endSection();
                                                                                    }
                                                                                } catch (Throwable th) {
                                                                                    Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                        };
                                                                        z5 = z;
                                                                        kProperty02 = kProperty0;
                                                                        arrangement$Vertical4 = arrangement$Vertical52;
                                                                        arrangement$Horizontal4 = arrangement$Horizontal3;
                                                                        gapComposer2.updateRememberedValue(obj);
                                                                        LazyLayoutMeasurePolicy lazyLayoutMeasurePolicy2 = (LazyLayoutMeasurePolicy) obj;
                                                                        if (!z5) {
                                                                        }
                                                                        if (z2) {
                                                                        }
                                                                        if (i232 != 32) {
                                                                        }
                                                                        objRememberedValue4 = gapComposer2.rememberedValue();
                                                                        if (!z6) {
                                                                            objRememberedValue4 = new LazyListKt$$ExternalSyntheticLambda0(lazyListState3, (byte) 0);
                                                                            gapComposer2.updateRememberedValue(objRememberedValue4);
                                                                            modifier2 = modifier;
                                                                            lazyListState2 = lazyListState3;
                                                                            gapComposer = gapComposer2;
                                                                            LazyLayoutKt.LazyLayout(kProperty02, ImageKt.scrollableArea(LazyLayoutKt.lazyLayoutItemAnimator(LazyLayoutKt.lazyLayoutSemantics(modifier2.then(lazyListState3.remeasurementModifier).then(lazyListState3.awaitLayoutModifier), kProperty02, lazyLayoutSemanticState2, orientation, z2).then(modifierLazyLayoutBeyondBoundsModifier), lazyListState3.itemAnimator), lazyListState3, orientation, androidEdgeEffectOverscrollEffect, z2, flingBehavior, lazyListState3.internalInteractionSource, LazyLayoutKt.rememberLazyLayoutBringIntoViewSpec(i212 & 126, gapComposer2, (Function0) objRememberedValue4, z5)), lazyListState2.prefetchState, lazyLayoutMeasurePolicy2, gapComposer, 0);
                                                                            arrangement$Vertical2 = arrangement$Vertical4;
                                                                            vertical2 = vertical3;
                                                                            arrangement$Horizontal2 = arrangement$Horizontal4;
                                                                        }
                                                                    }
                                                                } else {
                                                                    zChanged = ((((i252 & 896) ^ 384) > 256 && gapComposer3.changed(paddingValues)) || (i252 & 384) == 256) | ((((i252 & 112) ^ 48) <= 32 && gapComposer3.changed(lazyListState)) || (i252 & 48) == 32) | ((((i252 & 7168) ^ 3072) > 2048 && gapComposer3.changed(false)) || (i252 & 3072) == 2048) | ((((57344 & i252) ^ 24576) > 16384 && gapComposer3.changed(z)) || (i252 & 24576) == 16384) | gapComposer3.changed(0) | ((((i252 & 3670016) ^ 1572864) > 1048576 && gapComposer3.changed(horizontal3)) || (i252 & 1572864) == 1048576) | ((((i252 & 29360128) ^ 12582912) > 8388608 && gapComposer3.changed(vertical3)) || (i252 & 12582912) == 8388608) | ((((i252 & 234881024) ^ 100663296) > 67108864 && gapComposer3.changed(arrangement$Horizontal3)) || (i252 & 100663296) == 67108864) | ((((i252 & 1879048192) ^ 805306368) > 536870912 && gapComposer3.changed(arrangement$Vertical3)) || (i252 & 805306368) == 536870912) | gapComposer3.changed(graphicsContext) | gapComposer3.changed(noKey);
                                                                    Object objRememberedValue522 = gapComposer3.rememberedValue();
                                                                    if (zChanged) {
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
                                z4 = ((((i222 & 112) ^ 48) > 32 && gapComposer3.changed(z)) || (i222 & 48) == 32) | ((((i222 & 14) ^ 6) <= 4 && gapComposer3.changed(lazyListState)) || (i222 & 6) == 4);
                                objRememberedValue2 = gapComposer3.rememberedValue();
                                if (z4) {
                                }
                            }
                        }
                    }
                } else {
                    objRememberedValue = gapComposer3.rememberedValue();
                    neverEqualPolicy = Composer.Companion.Empty;
                    if (z3) {
                    }
                }
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                final LazyListState lazyListState4 = lazyListState2;
                final Alignment.Horizontal horizontal4 = horizontal2;
                final Modifier modifier3 = modifier2;
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.lazy.LazyListKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                        int iUpdateChangedFlags2 = Stack.updateChangedFlags(i2);
                        MathKt.LazyList(modifier3, lazyListState4, paddingValues, z, flingBehavior, z2, androidEdgeEffectOverscrollEffect, horizontal4, arrangement$Vertical2, vertical2, arrangement$Horizontal2, function1, (Composer) obj2, iUpdateChangedFlags, iUpdateChangedFlags2, i3);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i14 |= 384;
        if ((i2 & 3072) == 0) {
        }
        if (gapComposer3.shouldExecute(i5 & 1, (i5 & 306783379) == 306783378 || (i14 & 1171) != 1170)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* renamed from: RoundRect-gG7oq9Y, reason: not valid java name */
    public static final RoundRect m1873RoundRectgG7oq9Y(float f, float f2, float f3, float f4, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(fIntBitsToFloat2));
        return new RoundRect(f, f2, f3, f4, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    public static final void TextFieldSelectionHandle(final boolean z, ResolvedTextDirection resolvedTextDirection, final TextFieldSelectionManager textFieldSelectionManager, Composer composer, int i) {
        int i2;
        TextLayoutResultProxy layoutResult;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1344558920);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changed(resolvedTextDirection.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changedInstance(textFieldSelectionManager) ? 256 : 128;
        }
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            int i3 = i2 & 14;
            boolean zChanged = (i3 == 4) | gapComposer.changed(textFieldSelectionManager);
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (zChanged || objRememberedValue == neverEqualPolicy) {
                objRememberedValue = new TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$handleDragObserver$1
                    @Override // androidx.compose.foundation.text.TextDragObserver
                    /* renamed from: onDown-k-4lQ0M */
                    public final void mo200onDownk4lQ0M() {
                        TextLayoutResultProxy layoutResult2;
                        boolean z2 = z;
                        Handle handle = z2 ? Handle.SelectionStart : Handle.SelectionEnd;
                        TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                        textFieldSelectionManager2.setDraggingHandle(handle);
                        long jM229getAdjustedCoordinatesk4lQ0M = SelectionHandlesKt.m229getAdjustedCoordinatesk4lQ0M(textFieldSelectionManager2.m233getHandlePositiontuRUvjQ$foundation(z2));
                        LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager2.state;
                        if (legacyTextFieldState == null || (layoutResult2 = legacyTextFieldState.getLayoutResult()) == null) {
                            return;
                        }
                        long jM207translateInnerToDecorationCoordinatesMKHz9U$foundation = layoutResult2.m207translateInnerToDecorationCoordinatesMKHz9U$foundation(jM229getAdjustedCoordinatesk4lQ0M);
                        textFieldSelectionManager2.dragBeginPosition = jM207translateInnerToDecorationCoordinatesMKHz9U$foundation;
                        textFieldSelectionManager2.m235setCurrentDragPosition_kEHs6E(new Offset(jM207translateInnerToDecorationCoordinatesMKHz9U$foundation));
                        textFieldSelectionManager2.dragTotalDistance = 0L;
                        textFieldSelectionManager2.previousRawDragOffset = -1;
                        LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager2.state;
                        if (legacyTextFieldState2 != null) {
                            legacyTextFieldState2.isInTouchMode$delegate.setValue(Boolean.TRUE);
                        }
                        textFieldSelectionManager2.updateFloatingToolbar(false);
                    }

                    @Override // androidx.compose.foundation.text.TextDragObserver
                    /* renamed from: onDrag-k-4lQ0M */
                    public final void mo201onDragk4lQ0M(long j) {
                        TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                        long jM439plusMKHz9U = Offset.m439plusMKHz9U(textFieldSelectionManager2.dragTotalDistance, j);
                        textFieldSelectionManager2.dragTotalDistance = jM439plusMKHz9U;
                        textFieldSelectionManager2.m235setCurrentDragPosition_kEHs6E(new Offset(Offset.m439plusMKHz9U(textFieldSelectionManager2.dragBeginPosition, jM439plusMKHz9U)));
                        TextFieldValue value$foundation = textFieldSelectionManager2.getValue$foundation();
                        Offset offsetM232getCurrentDragPosition_m7T9E = textFieldSelectionManager2.m232getCurrentDragPosition_m7T9E();
                        offsetM232getCurrentDragPosition_m7T9E.getClass();
                        textFieldSelectionManager2.m236updateSelectionjSglsI8(value$foundation, offsetM232getCurrentDragPosition_m7T9E.packedValue, false, z, SelectionAdjustment$Companion.CharacterWithWordAccelerate, true, new HapticFeedbackType(9));
                        textFieldSelectionManager2.updateFloatingToolbar(false);
                    }

                    @Override // androidx.compose.foundation.text.TextDragObserver
                    public final void onStop() {
                        TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                        textFieldSelectionManager2.setDraggingHandle(null);
                        textFieldSelectionManager2.m235setCurrentDragPosition_kEHs6E(null);
                        textFieldSelectionManager2.updateFloatingToolbar(true);
                    }

                    @Override // androidx.compose.foundation.text.TextDragObserver
                    public final void onUp() {
                        TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                        textFieldSelectionManager2.setDraggingHandle(null);
                        textFieldSelectionManager2.m235setCurrentDragPosition_kEHs6E(null);
                        textFieldSelectionManager2.updateFloatingToolbar(true);
                    }

                    @Override // androidx.compose.foundation.text.TextDragObserver
                    public final void onCancel() {
                    }

                    @Override // androidx.compose.foundation.text.TextDragObserver
                    /* renamed from: onStart-3MmeM6k */
                    public final void mo202onStart3MmeM6k(long j, MarqueeSpacing$Companion$$ExternalSyntheticLambda0 marqueeSpacing$Companion$$ExternalSyntheticLambda0) {
                    }
                };
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            TextDragObserver textDragObserver = (TextDragObserver) objRememberedValue;
            boolean zChangedInstance = (i3 == 4) | gapComposer.changedInstance(textFieldSelectionManager);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = new OffsetProvider() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$1$1
                    @Override // androidx.compose.foundation.text.selection.OffsetProvider
                    /* renamed from: provide-F1C5BW0 */
                    public final long mo194provideF1C5BW0() {
                        return textFieldSelectionManager.m233getHandlePositiontuRUvjQ$foundation(z);
                    }
                };
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            OffsetProvider offsetProvider = (OffsetProvider) objRememberedValue2;
            boolean zM745getReversedimpl = TextRange.m745getReversedimpl(textFieldSelectionManager.getValue$foundation().selection);
            int i4 = (int) (z ? textFieldSelectionManager.getValue$foundation().selection >> 32 : textFieldSelectionManager.getValue$foundation().selection & 4294967295L);
            LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
            float lineHeight = CropImageView.DEFAULT_ASPECT_RATIO;
            if (legacyTextFieldState != null && (layoutResult = legacyTextFieldState.getLayoutResult()) != null) {
                TextLayoutResult textLayoutResult = layoutResult.value;
                if (i4 >= 0) {
                    TextLayoutInput textLayoutInput = textLayoutResult.layoutInput;
                    MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
                    if (textLayoutInput.text.text.length() != 0) {
                        int iMin = Math.min(multiParagraph.getLineForOffset(i4), Math.min(multiParagraph.maxLines - 1, multiParagraph.lineCount - 1));
                        if (i4 <= multiParagraph.getLineEnd(iMin, false)) {
                            multiParagraph.requireLineIndexInRange(iMin);
                            ArrayList arrayList = multiParagraph.paragraphInfoList;
                            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(TextRangeKt.findParagraphByLineIndex(iMin, arrayList));
                            lineHeight = paragraphInfo.paragraph.layout.getLineHeight(iMin - paragraphInfo.startLineIndex);
                        }
                    }
                }
            }
            float f = lineHeight;
            boolean zChangedInstance2 = gapComposer.changedInstance(textDragObserver);
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = new ScrimKt$Scrim$dismissModifier$1$1((byte) 7, textDragObserver);
                gapComposer.updateRememberedValue(objRememberedValue3);
            }
            FileSystemsKt.m878SelectionHandlewLIcFTc(offsetProvider, z, resolvedTextDirection, zM745getReversedimpl, 0L, f, SuspendingPointerInputFilterKt.pointerInput(Modifier.Companion.$$INSTANCE, textDragObserver, (PointerInputEventHandler) objRememberedValue3), gapComposer, (i2 << 3) & 1008);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ItemsKt$$ExternalSyntheticLambda67(z, resolvedTextDirection, textFieldSelectionManager, i);
        }
    }

    public static final long Velocity(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r3 == 1.0d) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap convertToBitmap(Drawable drawable, Bitmap.Config config, Size size, Scale scale, Size size2, boolean z) {
        Bitmap.Config config2 = config;
        Scale scale2 = scale;
        Size size3 = size2;
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (bitmap.getConfig() == ((config2 == null || config2 == Bitmap.Config.HARDWARE) ? Bitmap.Config.ARGB_8888 : config2)) {
                if (!z) {
                    long jM863computeDstSizesEdh43o = SizeKt.m863computeDstSizesEdh43o(bitmap.getWidth(), bitmap.getHeight(), size, scale2, size3);
                    double dComputeSizeMultiplier = SizeKt.computeSizeMultiplier(bitmap.getWidth(), bitmap.getHeight(), (int) (jM863computeDstSizesEdh43o >> 32), (int) (jM863computeDstSizesEdh43o & 4294967295L), scale, size3);
                    scale2 = scale;
                    size3 = size3;
                }
                return bitmap;
            }
        }
        Drawable drawableMutate = drawable.mutate();
        int width = Utils_androidKt.getWidth(drawableMutate);
        if (width <= 0) {
            width = 512;
        }
        int height = Utils_androidKt.getHeight(drawableMutate);
        int i = height > 0 ? height : 512;
        long jM863computeDstSizesEdh43o2 = SizeKt.m863computeDstSizesEdh43o(width, i, size, scale2, size3);
        int i2 = i;
        int i3 = width;
        double dComputeSizeMultiplier2 = SizeKt.computeSizeMultiplier(i3, i2, (int) (jM863computeDstSizesEdh43o2 >> 32), (int) (jM863computeDstSizesEdh43o2 & 4294967295L), scale2, size3);
        int iRoundToInt = roundToInt(i3 * dComputeSizeMultiplier2);
        int iRoundToInt2 = roundToInt(dComputeSizeMultiplier2 * i2);
        if (config2 == null || config2 == Bitmap.Config.HARDWARE) {
            config2 = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRoundToInt, iRoundToInt2, config2);
        Rect bounds = drawableMutate.getBounds();
        int i4 = bounds.left;
        int i5 = bounds.top;
        int i6 = bounds.right;
        int i7 = bounds.bottom;
        drawableMutate.setBounds(0, 0, iRoundToInt, iRoundToInt2);
        drawableMutate.draw(new Canvas(bitmapCreateBitmap));
        drawableMutate.setBounds(i4, i5, i6, i7);
        return bitmapCreateBitmap;
    }

    public static final NavHostController createNavController$NavHostControllerKt__NavHostController_androidKt(Context context) {
        context.getClass();
        NavHostController navHostController = new NavHostController(context);
        NavControllerImpl navControllerImpl = navHostController.impl;
        NavigatorProvider navigatorProvider = navControllerImpl._navigatorProvider;
        navigatorProvider.addNavigator(new ComposeNavGraphNavigator(navigatorProvider));
        NavigatorProvider navigatorProvider2 = navControllerImpl._navigatorProvider;
        navigatorProvider2.addNavigator(new ComposeNavigator());
        navigatorProvider2.addNavigator(new DialogNavigator());
        return navHostController;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static long divide(long j, long j2, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j3 = j / j2;
        long j4 = j - (j2 * j3);
        if (j4 == 0) {
            return j3;
        }
        int i = ((int) ((j ^ j2) >> 63)) | 1;
        switch (LongMath$1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                FileSystemsKt.checkRoundingUnnecessary(j4 == 0);
                return j3;
            case 2:
                return j3;
            case 3:
                if (i >= 0) {
                    return j3;
                }
                return j3 + i;
            case 4:
                return j3 + i;
            case 5:
                if (i <= 0) {
                    return j3;
                }
                return j3 + i;
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j4);
                long jAbs2 = jAbs - (Math.abs(j2) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j3) == 0)) {
                        return j3;
                    }
                } else if (jAbs2 <= 0) {
                    return j3;
                }
                return j3 + i;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: dot-Cue6Qto, reason: not valid java name */
    public static final float[] m1874dotCue6Qto(float f, float f2, float f3, float[] fArr) {
        return new float[]{(fArr[2] * f3) + (fArr[1] * f2) + (fArr[0] * f), (fArr[5] * f3) + (fArr[4] * f2) + (fArr[3] * f), (fArr[8] * f3) + (fArr[7] * f2) + (fArr[6] * f)};
    }

    /* renamed from: dotDiagonal-Cue6Qto, reason: not valid java name */
    public static final float[] m1875dotDiagonalCue6Qto(float f, float f2, float f3, float[] fArr) {
        fArr.getClass();
        return new float[]{fArr[0] * f, fArr[1] * f2, fArr[2] * f3, fArr[3] * f, fArr[4] * f2, fArr[5] * f3, fArr[6] * f, fArr[7] * f2, fArr[8] * f3};
    }

    public static final float dot_sRJ3GRI$f(int i, int i2, float[] fArr, float[] fArr2) {
        int i3 = i2 * 3;
        return (fArr[i3 + 2] * fArr2[6 + i]) + (fArr[i3 + 1] * fArr2[3 + i]) + (fArr2[i] * fArr[i3]);
    }

    public static final Object execSQL(PooledConnection pooledConnection, String str, ContinuationImpl continuationImpl) {
        Object objUsePrepared = pooledConnection.usePrepared(str, new RoomDatabase$$ExternalSyntheticLambda2((byte) 18), continuationImpl);
        return objUsePrepared == CoroutineSingletons.COROUTINE_SUSPENDED ? objUsePrepared : Unit.INSTANCE;
    }

    public static MediaDrmCallback$Response executePost(DataSource dataSource, String str, byte[] bArr, Map map) throws Throwable {
        Throwable th;
        Map map2;
        List list;
        byte[] byteArray;
        DataSpec dataSpec;
        StatsDataSource statsDataSource = new StatsDataSource(dataSource);
        Map map3 = Collections.EMPTY_MAP;
        Uri uri = Uri.parse(str);
        UtilsKt.checkNotNull(uri, "The uri must be set.");
        DataSpec dataSpec2 = new DataSpec(uri, 0L, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        DataSpec dataSpecBuild = dataSpec2;
        while (true) {
            try {
                DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(statsDataSource, dataSpecBuild);
                try {
                    byteArray = ByteStreams.toByteArray(dataSourceInputStream);
                    dataSpec = dataSpec2;
                } catch (HttpDataSource$InvalidResponseCodeException e) {
                    e = e;
                }
                try {
                    LoadEventInfo loadEventInfo = new LoadEventInfo(dataSpec, statsDataSource.lastOpenedUri, statsDataSource.lastResponseHeaders, SystemClock.elapsedRealtime(), byteArray.length);
                    CallbackWrapper callbackWrapper = new CallbackWrapper((byte) 21, (Object) byteArray);
                    callbackWrapper.mExecutor = loadEventInfo;
                    MediaDrmCallback$Response mediaDrmCallback$Response = new MediaDrmCallback$Response(callbackWrapper);
                    Util.closeQuietly(dataSourceInputStream);
                    return mediaDrmCallback$Response;
                } catch (HttpDataSource$InvalidResponseCodeException e2) {
                    e = e2;
                    dataSpec2 = dataSpec;
                    try {
                        int i2 = e.responseCode;
                        String str2 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.headerFields) != null && (list = (List) map2.get(HttpHeaders.Location)) != null && !list.isEmpty()) {
                            str2 = (String) list.get(0);
                        }
                        if (str2 == null) {
                            throw e;
                        }
                        i++;
                        DataSpec.Builder builderBuildUpon = dataSpecBuild.buildUpon();
                        builderBuildUpon.uri = Uri.parse(str2);
                        dataSpecBuild = builderBuildUpon.build();
                        Util.closeQuietly(dataSourceInputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        Util.closeQuietly(dataSourceInputStream);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    Util.closeQuietly(dataSourceInputStream);
                    throw th32;
                }
                Util.closeQuietly(dataSourceInputStream);
            } catch (Exception e3) {
                throw new MediaDrmCallbackException(dataSpec2, statsDataSource.lastOpenedUri, statsDataSource.dataSource.getResponseHeaders(), statsDataSource.bytesRead, e3);
            }
        }
    }

    public static long gcd(long j, long j2) {
        FileSystemsKt.checkNonNegative(j, "a");
        FileSystemsKt.checkNonNegative(j2, "b");
        if (j == 0) {
            return j2;
        }
        if (j2 == 0) {
            return j;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
        long jNumberOfTrailingZeros = j >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j2);
        long j3 = j2 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j3) {
            long j4 = jNumberOfTrailingZeros - j3;
            long j5 = (j4 >> 63) & j4;
            long j6 = (j4 - j5) - j5;
            j3 += j5;
            jNumberOfTrailingZeros = j6 >> Long.numberOfTrailingZeros(j6);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static final String[] getContentHints(ContentType contentType) {
        contentType.getClass();
        return (String[]) ((AndroidContentType) contentType).androidAutofillHints.toArray(new String[0]);
    }

    public static NavControllerViewModel getInstance(ViewModelStore viewModelStore) {
        InitializerViewModelFactory initializerViewModelFactory = NavControllerViewModelKt.FACTORY;
        CreationExtras.Empty empty = CreationExtras.Empty.INSTANCE;
        initializerViewModelFactory.getClass();
        empty.getClass();
        Dispatcher dispatcher = new Dispatcher(viewModelStore, initializerViewModelFactory, empty);
        ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(NavControllerViewModel.class);
        String qualifiedName = orCreateKotlinClass.getQualifiedName();
        if (qualifiedName != null) {
            return (NavControllerViewModel) dispatcher.getViewModel$lifecycle_viewmodel(orCreateKotlinClass, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Local and anonymous classes can not be ViewModels");
        return null;
    }

    /* renamed from: getInt-impl, reason: not valid java name */
    public static final int m1876getIntimpl(String str, Bundle bundle) {
        int i = bundle.getInt(str, Integer.MIN_VALUE);
        if (i != Integer.MIN_VALUE || bundle.getInt(str, Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i;
        }
        FileSystemsKt.keyOrValueNotFoundError(str);
        throw null;
    }

    public static final PoolingContainerListenerHolder getPoolingContainerListenerHolder(View view) {
        PoolingContainerListenerHolder poolingContainerListenerHolder = (PoolingContainerListenerHolder) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (poolingContainerListenerHolder != null) {
            return poolingContainerListenerHolder;
        }
        PoolingContainerListenerHolder poolingContainerListenerHolder2 = new PoolingContainerListenerHolder();
        view.setTag(R.id.pooling_container_listener_holder_tag, poolingContainerListenerHolder2);
        return poolingContainerListenerHolder2;
    }

    /* renamed from: getSavedStateList-impl, reason: not valid java name */
    public static final ArrayList m1877getSavedStateListimpl(String str, Bundle bundle) {
        ArrayList parcelableArrayList = Build.VERSION.SDK_INT >= 34 ? BundleCompat$Api33Impl.getParcelableArrayList(bundle, str, Okio__OkioKt.getJavaClass(Reflection.getOrCreateKotlinClass(Bundle.class))) : bundle.getParcelableArrayList(str);
        if (parcelableArrayList != null) {
            return parcelableArrayList;
        }
        FileSystemsKt.keyOrValueNotFoundError(str);
        throw null;
    }

    public static final int getTotalChangedRows(SQLiteConnection sQLiteConnection) throws Exception {
        sQLiteConnection.getClass();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT changes()");
        try {
            sQLiteStatementPrepare.step();
            int i = (int) sQLiteStatementPrepare.getLong(0);
            StringsKt__IndentKt.closeFinally(sQLiteStatementPrepare, null);
            return i;
        } finally {
        }
    }

    public static final boolean hasLinks(AnnotatedString annotatedString) {
        int length = annotatedString.text.length();
        List list = annotatedString.annotations;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                AnnotatedString.Range range = (AnnotatedString.Range) list.get(i);
                if ((range.item instanceof LinkAnnotation) && AnnotatedStringKt.intersect(0, length, range.start, range.end)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final int indexSegment(int i, int i2) {
        return (i >> i2) & 31;
    }

    /* renamed from: inverse-M2Qqt3Q$default, reason: not valid java name */
    public static float[] m1878inverseM2Qqt3Q$default(float[] fArr) {
        double d = fArr[0];
        double d2 = fArr[1];
        double d3 = fArr[2];
        double d4 = fArr[3];
        double d5 = fArr[4];
        double d6 = fArr[5];
        double d7 = fArr[6];
        double d8 = fArr[7];
        double d9 = fArr[8];
        double d10 = (d5 * d9) - (d8 * d6);
        double d11 = (d8 * d3) - (d2 * d9);
        double d12 = (d2 * d6) - (d5 * d3);
        double d13 = (d7 * d12) + (d4 * d11) + (d * d10);
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        fArrCopyOf[0] = (float) (d10 / d13);
        fArrCopyOf[3] = (float) IntIntPair$$ExternalSyntheticOutline0.m(d4, d9, d7 * d6, d13);
        fArrCopyOf[6] = (float) IntIntPair$$ExternalSyntheticOutline0.m(d7, d5, d4 * d8, d13);
        fArrCopyOf[1] = (float) (d11 / d13);
        fArrCopyOf[4] = (float) IntIntPair$$ExternalSyntheticOutline0.m(d7, d3, d * d9, d13);
        fArrCopyOf[7] = (float) IntIntPair$$ExternalSyntheticOutline0.m(d, d8, d7 * d2, d13);
        fArrCopyOf[2] = (float) (d12 / d13);
        fArrCopyOf[5] = (float) IntIntPair$$ExternalSyntheticOutline0.m(d, d6, d4 * d3, d13);
        fArrCopyOf[8] = (float) IntIntPair$$ExternalSyntheticOutline0.m(d4, d2, d * d5, d13);
        return fArrCopyOf;
    }

    public static boolean isFailureToConstructNotProvisionedException(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean isFailureToConstructResourceBusyException(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }

    /* renamed from: isNull-impl, reason: not valid java name */
    public static final boolean m1879isNullimpl(String str, Bundle bundle) {
        str.getClass();
        return bundle.containsKey(str) && bundle.get(str) == null;
    }

    public static final boolean isSelectionHandleInVisibleBoundDefault(TextFieldSelectionManager textFieldSelectionManager, boolean z) {
        LayoutCoordinates layoutCoordinates;
        LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
        if (legacyTextFieldState == null || (layoutCoordinates = legacyTextFieldState.getLayoutCoordinates()) == null) {
            return false;
        }
        androidx.compose.ui.geometry.Rect rectVisibleBounds = SizeKt.visibleBounds(layoutCoordinates);
        long jM233getHandlePositiontuRUvjQ$foundation = textFieldSelectionManager.m233getHandlePositiontuRUvjQ$foundation(z);
        float f = rectVisibleBounds.left;
        float f2 = rectVisibleBounds.right;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM233getHandlePositiontuRUvjQ$foundation >> 32));
        if (f > fIntBitsToFloat || fIntBitsToFloat > f2) {
            return false;
        }
        float f3 = rectVisibleBounds.top;
        float f4 = rectVisibleBounds.bottom;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM233getHandlePositiontuRUvjQ$foundation & 4294967295L));
        return f3 <= fIntBitsToFloat2 && fIntBitsToFloat2 <= f4;
    }

    public static final boolean isSimple(RoundRect roundRect) {
        long j = roundRect.topLeftCornerRadius;
        return (j >>> 32) == (4294967295L & j) && j == roundRect.topRightCornerRadius && j == roundRect.bottomRightCornerRadius && j == roundRect.bottomLeftCornerRadius;
    }

    public static final String pluralStringResource(int i, int i2, Object[] objArr, Composer composer) {
        return ((Resources) ((GapComposer) composer).consume(AndroidCompositionLocals_androidKt.LocalResources)).getQuantityString(i, i2, Arrays.copyOf(objArr, objArr.length));
    }

    public static MetadataList read(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i = byteBufferDuplicate.getShort() & 65535;
        if (i > 100) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$3("Cannot read metadata.");
            return null;
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = byteBufferDuplicate.getInt() & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - byteBufferDuplicate.position())));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j2 = byteBufferDuplicate.getInt() & 4294967295L;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = byteBufferDuplicate.getInt();
                long j3 = byteBufferDuplicate.getInt() & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    byteBufferDuplicate.position((int) (j3 + j));
                    MetadataList metadataList = new MetadataList();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    metadataList.bb = byteBufferDuplicate;
                    metadataList.bb_pos = iPosition;
                    int i6 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    metadataList.vtable_start = i6;
                    metadataList.vtable_size = ((ByteBuffer) metadataList.bb).getShort(i6);
                    return metadataList;
                }
            }
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$3("Cannot read metadata.");
        return null;
    }

    public static long readPcrFromPacket(ParsableByteArray parsableByteArray, int i, int i2) {
        parsableByteArray.setPosition(i);
        if (parsableByteArray.bytesLeft() < 5) {
            return -9223372036854775807L;
        }
        int i3 = parsableByteArray.readInt();
        if ((8388608 & i3) != 0 || ((2096896 & i3) >> 8) != i2 || (i3 & 32) == 0 || parsableByteArray.readUnsignedByte() < 7 || parsableByteArray.bytesLeft() < 7 || (parsableByteArray.readUnsignedByte() & 16) != 16) {
            return -9223372036854775807L;
        }
        parsableByteArray.readBytes(new byte[6], 0, 6);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }

    public static final ViewModelProvider$Factory rememberHiltViewModelFactory(ViewModelProvider$Factory viewModelProvider$Factory, Composer composer) {
        GapComposer gapComposer = (GapComposer) composer;
        Context baseContext = (Context) gapComposer.consume(AndroidCompositionLocals_androidKt.LocalContext);
        boolean zChanged = gapComposer.changed(baseContext) | gapComposer.changed(viewModelProvider$Factory);
        Object objRememberedValue = gapComposer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.Empty) {
            baseContext.getClass();
            viewModelProvider$Factory.getClass();
            while (baseContext instanceof ContextWrapper) {
                if (baseContext instanceof ComponentActivity) {
                    objRememberedValue = HiltViewModelFactory.createInternal((ComponentActivity) baseContext, viewModelProvider$Factory);
                    gapComposer.updateRememberedValue(objRememberedValue);
                } else {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    baseContext.getClass();
                }
            }
            PathKt$$ExternalSyntheticBUOutline0.m$1(baseContext, "Expected an activity context for creating a HiltViewModelFactory but instead found: ");
            return null;
        }
        return (ViewModelProvider$Factory) objRememberedValue;
    }

    public static int roundToInt(double d) {
        if (Double.isNaN(d)) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Cannot round NaN value.");
            return 0;
        }
        if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    public static long roundToLong(double d) {
        if (!Double.isNaN(d)) {
            return Math.round(d);
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Cannot round NaN value.");
        return 0L;
    }

    public static long saturatedMultiply(long j, long j2) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j);
        if (iNumberOfLeadingZeros > 65) {
            return j * j2;
        }
        long j3 = ((j ^ j2) >>> 63) + Long.MAX_VALUE;
        if (!((iNumberOfLeadingZeros < 64) | ((j2 == Long.MIN_VALUE) & (j < 0)))) {
            long j4 = j * j2;
            if (j == 0 || j4 / j == j2) {
                return j4;
            }
        }
        return j3;
    }

    public static void setDecorFitsSystemWindows(Window window, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            window.setDecorFitsSystemWindows(z);
        } else {
            if (i >= 30) {
                BuildCompat.Api30Impl.setDecorFitsSystemWindows(window, z);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    public static final String stringResource(int i, Object[] objArr, Composer composer) {
        return ((Resources) ((GapComposer) composer).consume(AndroidCompositionLocals_androidKt.LocalResources)).getString(i, Arrays.copyOf(objArr, objArr.length));
    }

    public static Bitmap toBitmap$default(Drawable drawable, int i) {
        int intrinsicWidth = (i & 1) != 0 ? drawable.getIntrinsicWidth() : 168;
        int intrinsicHeight = (i & 2) != 0 ? drawable.getIntrinsicHeight() : 168;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return (intrinsicWidth == bitmapDrawable.getBitmap().getWidth() && intrinsicHeight == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), intrinsicWidth, intrinsicHeight, true);
            }
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("bitmap is null");
            return null;
        }
        Rect bounds = drawable.getBounds();
        int i2 = bounds.left;
        int i3 = bounds.top;
        int i4 = bounds.right;
        int i5 = bounds.bottom;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        drawable.setBounds(i2, i3, i4, i5);
        return bitmapCreateBitmap;
    }

    public static final String stringResource(int i, Composer composer) {
        return ((Resources) ((GapComposer) composer).consume(AndroidCompositionLocals_androidKt.LocalResources)).getString(i);
    }

    public static int roundToInt(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Cannot round NaN value.");
        return 0;
    }
}
