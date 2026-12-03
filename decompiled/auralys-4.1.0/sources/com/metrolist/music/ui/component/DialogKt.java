package com.metrolist.music.ui.component;

import android.content.Context;
import androidx.activity.SystemBarStyle$Companion$$ExternalSyntheticLambda0;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedContentScopeImpl;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimateAsState;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.BorderKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.DefaultDraggableState;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.FlowRowOverflow;
import androidx.compose.foundation.layout.LimitInsets;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.lazy.LazyListMeasureResult;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.pager.PagerState$scrollToPage$2;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.material3.AppBarKt$$ExternalSyntheticLambda2;
import androidx.compose.material3.AssistChipDefaults;
import androidx.compose.material3.BottomSheetKt$$ExternalSyntheticLambda13;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ChipColors;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.FilterChipDefaults;
import androidx.compose.material3.IconButtonKt$$ExternalSyntheticLambda5;
import androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda11;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ProgressIndicatorKt$$ExternalSyntheticLambda13;
import androidx.compose.material3.ScrimKt;
import androidx.compose.material3.SelectableChipColors;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda3;
import androidx.compose.material3.TimePickerKt$$ExternalSyntheticLambda0;
import androidx.compose.material3.TimePickerKt$$ExternalSyntheticLambda41;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda5;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater$$ExternalSyntheticLambda0;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.ComposedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.emoji2.text.EmojiProcessor;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.sqlite.SQLite;
import coil3.network.NetworkFetcher$doFetch$fetchResult$1;
import com.dokar.quickjs.QuickJs$$ExternalSyntheticLambda1;
import com.google.common.math.IntMath;
import com.metrolist.innertubex.InnerTube$$ExternalSyntheticLambda2;
import com.metrolist.music.App;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda0;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda21;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda29;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda30;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda44;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda59;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda6;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda9;
import com.metrolist.music.MainActivityKt;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.db.entities.CachedItem$$ExternalSyntheticLambda0;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda13;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda40;
import com.metrolist.music.ui.menu.LoadingScreenKt$$ExternalSyntheticLambda4;
import com.metrolist.music.ui.menu.QueueMenuKt$$ExternalSyntheticLambda6;
import com.metrolist.music.ui.menu.SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3;
import com.metrolist.music.ui.player.MiniPlayerKt$$ExternalSyntheticLambda2;
import com.metrolist.music.ui.player.MiniPlayerKt$$ExternalSyntheticLambda25;
import com.metrolist.music.ui.player.MiniPlayerKt$NewMiniPlayer$2$1$1$4$1;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda0;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda7;
import com.metrolist.music.ui.player.QueueKt$Queue$5$1$1;
import com.metrolist.music.ui.player.QueueKt$Queue$5$reorderableState$1$1;
import com.metrolist.music.ui.player.ThumbnailKt$ThumbnailImage$1$1;
import com.metrolist.music.ui.screens.OptionStats;
import com.metrolist.music.ui.theme.UiStyle;
import com.metrolist.music.ui.theme.UiStyleKt;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.Updater$checkForUpdate$2;
import com.metrolist.music.utils.UtilsKt;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.utils.io.ByteChannelKt;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.CharsKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.http2.Http2Connection;
import sh.calvin.reorderable.ReorderableLazyListState;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class DialogKt {
    public static final float[] SunBands = {150.0f, 250.0f, 258.0f, 278.0f, 290.0f, 304.0f, 320.0f, 326.0f};

    /* renamed from: lambda$-1173103151, reason: not valid java name */
    public static final ComposableLambdaImpl f12lambda$1173103151;

    /* renamed from: lambda$-1243164339, reason: not valid java name */
    public static final ComposableLambdaImpl f13lambda$1243164339;

    /* renamed from: lambda$-127042684, reason: not valid java name */
    public static final ComposableLambdaImpl f14lambda$127042684;

    /* renamed from: lambda$-1292083341, reason: not valid java name */
    public static final ComposableLambdaImpl f15lambda$1292083341;

    /* renamed from: lambda$-1295239762, reason: not valid java name */
    public static final ComposableLambdaImpl f16lambda$1295239762;

    /* renamed from: lambda$-1300370856, reason: not valid java name */
    public static final ComposableLambdaImpl f17lambda$1300370856;

    /* renamed from: lambda$-1370294970, reason: not valid java name */
    public static final ComposableLambdaImpl f18lambda$1370294970;

    /* renamed from: lambda$-1382044806, reason: not valid java name */
    public static final ComposableLambdaImpl f19lambda$1382044806;

    /* renamed from: lambda$-1495682491, reason: not valid java name */
    public static final ComposableLambdaImpl f20lambda$1495682491;

    /* renamed from: lambda$-1502782614, reason: not valid java name */
    public static final ComposableLambdaImpl f21lambda$1502782614;

    /* renamed from: lambda$-1695936880, reason: not valid java name */
    public static final ComposableLambdaImpl f22lambda$1695936880;

    /* renamed from: lambda$-1816687740, reason: not valid java name */
    public static final ComposableLambdaImpl f23lambda$1816687740;

    /* renamed from: lambda$-1831116798, reason: not valid java name */
    public static final ComposableLambdaImpl f24lambda$1831116798;

    /* renamed from: lambda$-1875698990, reason: not valid java name */
    public static final ComposableLambdaImpl f25lambda$1875698990;

    /* renamed from: lambda$-2095624441, reason: not valid java name */
    public static final ComposableLambdaImpl f26lambda$2095624441;

    /* renamed from: lambda$-2107686734, reason: not valid java name */
    public static final ComposableLambdaImpl f27lambda$2107686734;

    /* renamed from: lambda$-2215896, reason: not valid java name */
    public static final ComposableLambdaImpl f28lambda$2215896;

    /* renamed from: lambda$-341175415, reason: not valid java name */
    public static final ComposableLambdaImpl f29lambda$341175415;

    /* renamed from: lambda$-394851107, reason: not valid java name */
    public static final ComposableLambdaImpl f30lambda$394851107;

    /* renamed from: lambda$-416583220, reason: not valid java name */
    public static final ComposableLambdaImpl f31lambda$416583220;

    /* renamed from: lambda$-521944103, reason: not valid java name */
    public static final ComposableLambdaImpl f32lambda$521944103;

    /* renamed from: lambda$-908072932, reason: not valid java name */
    public static final ComposableLambdaImpl f33lambda$908072932;

    /* renamed from: lambda$-933231693, reason: not valid java name */
    public static final ComposableLambdaImpl f34lambda$933231693;

    /* renamed from: lambda$-967816641, reason: not valid java name */
    public static final ComposableLambdaImpl f35lambda$967816641;

    /* renamed from: lambda$-988255900, reason: not valid java name */
    public static final ComposableLambdaImpl f36lambda$988255900;
    public static final ComposableLambdaImpl lambda$1007107521;
    public static final ComposableLambdaImpl lambda$1106178229;
    public static final ComposableLambdaImpl lambda$1295355648;
    public static final ComposableLambdaImpl lambda$1374912688;
    public static final ComposableLambdaImpl lambda$139505329;
    public static final ComposableLambdaImpl lambda$1421683131;
    public static final ComposableLambdaImpl lambda$1428428444;
    public static final ComposableLambdaImpl lambda$1490944580;
    public static final ComposableLambdaImpl lambda$1502905431;
    public static final ComposableLambdaImpl lambda$1577977796;
    public static final ComposableLambdaImpl lambda$1633512845;
    public static final ComposableLambdaImpl lambda$1713319177;
    public static final ComposableLambdaImpl lambda$1715181715;
    public static final ComposableLambdaImpl lambda$1716948769;
    public static final ComposableLambdaImpl lambda$1743127747;
    public static final ComposableLambdaImpl lambda$1827852123;
    public static final ComposableLambdaImpl lambda$1843256704;
    public static final ComposableLambdaImpl lambda$1988371312;
    public static final ComposableLambdaImpl lambda$2028033804;
    public static final ComposableLambdaImpl lambda$2056500737;
    public static final ComposableLambdaImpl lambda$2082406657;
    public static final ComposableLambdaImpl lambda$2099584596;
    public static final ComposableLambdaImpl lambda$223726883;
    public static final ComposableLambdaImpl lambda$233336693;
    public static final ComposableLambdaImpl lambda$25624799;
    public static final ComposableLambdaImpl lambda$42143121;
    public static final ComposableLambdaImpl lambda$56008067;
    public static final ComposableLambdaImpl lambda$632719135;
    public static final ComposableLambdaImpl lambda$714271667;
    public static final ComposableLambdaImpl lambda$890088552;
    public static volatile boolean shown;

    static {
        byte b = 8;
        byte b2 = 10;
        lambda$2028033804 = new ComposableLambdaImpl(false, 2028033804, new MainActivity$$ExternalSyntheticLambda44(b2));
        byte b3 = 4;
        new ComposableLambdaImpl(false, 1255844089, new MainActivity$$ExternalSyntheticLambda30(b3));
        byte b4 = 5;
        lambda$2082406657 = new ComposableLambdaImpl(false, 2082406657, new MainActivity$$ExternalSyntheticLambda30(b4));
        byte b5 = 11;
        lambda$1374912688 = new ComposableLambdaImpl(false, 1374912688, new MainActivity$$ExternalSyntheticLambda44(b5));
        byte b6 = 6;
        lambda$632719135 = new ComposableLambdaImpl(false, 632719135, new MainActivity$$ExternalSyntheticLambda30(b6));
        byte b7 = 7;
        f12lambda$1173103151 = new ComposableLambdaImpl(false, -1173103151, new MainActivity$$ExternalSyntheticLambda30(b7));
        f25lambda$1875698990 = new ComposableLambdaImpl(false, -1875698990, new MainActivity$$ExternalSyntheticLambda30(b));
        byte b8 = 12;
        new ComposableLambdaImpl(false, -1199305628, new MainActivity$$ExternalSyntheticLambda44(b8));
        byte b9 = 13;
        lambda$714271667 = new ComposableLambdaImpl(false, 714271667, new MainActivity$$ExternalSyntheticLambda44(b9));
        byte b10 = 14;
        lambda$1843256704 = new ComposableLambdaImpl(false, 1843256704, new MainActivity$$ExternalSyntheticLambda44(b10));
        byte b11 = 15;
        f35lambda$967816641 = new ComposableLambdaImpl(false, -967816641, new MainActivity$$ExternalSyntheticLambda44(b11));
        byte b12 = 16;
        f17lambda$1300370856 = new ComposableLambdaImpl(false, -1300370856, new MainActivity$$ExternalSyntheticLambda44(b12));
        f20lambda$1495682491 = new ComposableLambdaImpl(false, -1495682491, new MainActivity$$ExternalSyntheticLambda44((byte) 17));
        f30lambda$394851107 = new ComposableLambdaImpl(false, -394851107, new MainActivity$$ExternalSyntheticLambda30((byte) 9));
        f21lambda$1502782614 = new ComposableLambdaImpl(false, -1502782614, new MainActivity$$ExternalSyntheticLambda44((byte) 18));
        lambda$1428428444 = new ComposableLambdaImpl(false, 1428428444, new MainActivity$$ExternalSyntheticLambda30(b2));
        lambda$1502905431 = new ComposableLambdaImpl(false, 1502905431, new MainActivity$$ExternalSyntheticLambda30(b5));
        new ComposableLambdaImpl(false, -293272359, new MainActivity$$ExternalSyntheticLambda44((byte) 27));
        new ComposableLambdaImpl(false, -1026381540, new MainActivity$$ExternalSyntheticLambda44((byte) 28));
        f14lambda$127042684 = new ComposableLambdaImpl(false, -127042684, new MainActivity$$ExternalSyntheticLambda44((byte) 29));
        new ComposableLambdaImpl(false, 1072399974, new ExperimentalLyricsKt$$ExternalSyntheticLambda25((byte) 1));
        lambda$1577977796 = new ComposableLambdaImpl(false, 1577977796, new ExperimentalLyricsKt$$ExternalSyntheticLambda25((byte) 2));
        lambda$1633512845 = new ComposableLambdaImpl(false, 1633512845, new MainActivity$$ExternalSyntheticLambda44((byte) 20));
        lambda$139505329 = new ComposableLambdaImpl(false, 139505329, new MainActivity$$ExternalSyntheticLambda44((byte) 21));
        lambda$1713319177 = new ComposableLambdaImpl(false, 1713319177, new MainActivity$$ExternalSyntheticLambda44((byte) 22));
        new ComposableLambdaImpl(false, 558171817, new MainActivity$$ExternalSyntheticLambda44((byte) 19));
        new ComposableLambdaImpl(false, 96399470, new MainActivity$$ExternalSyntheticLambda44((byte) 23));
        f34lambda$933231693 = new ComposableLambdaImpl(false, -933231693, new MainActivity$$ExternalSyntheticLambda44((byte) 24));
        lambda$2056500737 = new ComposableLambdaImpl(false, 2056500737, new MainActivity$$ExternalSyntheticLambda44((byte) 25));
        lambda$25624799 = new ComposableLambdaImpl(false, 25624799, new MainActivity$$ExternalSyntheticLambda44((byte) 26));
        lambda$890088552 = new ComposableLambdaImpl(false, 890088552, new MainActivity$$ExternalSyntheticLambda30(b8));
        lambda$223726883 = new ComposableLambdaImpl(false, 223726883, new MainActivity$$ExternalSyntheticLambda30(b9));
        f18lambda$1370294970 = new ComposableLambdaImpl(false, -1370294970, new MainActivity$$ExternalSyntheticLambda30(b10));
        lambda$56008067 = new ComposableLambdaImpl(false, 56008067, new MainActivity$$ExternalSyntheticLambda30(b11));
        lambda$1295355648 = new ComposableLambdaImpl(false, 1295355648, new MainActivity$$ExternalSyntheticLambda30(b12));
        f28lambda$2215896 = new ComposableLambdaImpl(false, -2215896, new ExperimentalLyricsKt$$ExternalSyntheticLambda25((byte) 3));
        lambda$1988371312 = new ComposableLambdaImpl(false, 1988371312, new ExperimentalLyricsKt$$ExternalSyntheticLambda25(b3));
        lambda$1106178229 = new ComposableLambdaImpl(false, 1106178229, new ExperimentalLyricsKt$$ExternalSyntheticLambda25(b4));
        f22lambda$1695936880 = new ComposableLambdaImpl(false, -1695936880, new ExperimentalLyricsKt$$ExternalSyntheticLambda25(b6));
        f26lambda$2095624441 = new ComposableLambdaImpl(false, -2095624441, new ExperimentalLyricsKt$$ExternalSyntheticLambda25(b7));
        f31lambda$416583220 = new ComposableLambdaImpl(false, -416583220, new ExperimentalLyricsKt$$ExternalSyntheticLambda25(b));
        f33lambda$908072932 = new ComposableLambdaImpl(false, -908072932, new ExperimentalLyricsKt$$ExternalSyntheticLambda25((byte) 9));
        lambda$1827852123 = new ComposableLambdaImpl(false, 1827852123, new ExperimentalLyricsKt$$ExternalSyntheticLambda25(b2));
        lambda$1715181715 = new ComposableLambdaImpl(false, 1715181715, new ExperimentalLyricsKt$$ExternalSyntheticLambda25(b5));
        lambda$1490944580 = new ComposableLambdaImpl(false, 1490944580, new ExperimentalLyricsKt$$ExternalSyntheticLambda25(b8));
        f29lambda$341175415 = new ComposableLambdaImpl(false, -341175415, new ExperimentalLyricsKt$$ExternalSyntheticLambda25(b9));
        f27lambda$2107686734 = new ComposableLambdaImpl(false, -2107686734, new ExperimentalLyricsKt$$ExternalSyntheticLambda25(b10));
        lambda$1007107521 = new ComposableLambdaImpl(false, 1007107521, new ExperimentalLyricsKt$$ExternalSyntheticLambda25(b11));
        f15lambda$1292083341 = new ComposableLambdaImpl(false, -1292083341, new MainActivity$$ExternalSyntheticLambda30((byte) 17));
        f32lambda$521944103 = new ComposableLambdaImpl(false, -521944103, new ExperimentalLyricsKt$$ExternalSyntheticLambda25(b12));
        lambda$233336693 = new ComposableLambdaImpl(false, 233336693, new ExperimentalLyricsKt$$ExternalSyntheticLambda25((byte) 17));
        lambda$1743127747 = new ComposableLambdaImpl(false, 1743127747, new MainActivity$$ExternalSyntheticLambda30((byte) 18));
        f19lambda$1382044806 = new ComposableLambdaImpl(false, -1382044806, new MainActivity$$ExternalSyntheticLambda30((byte) 19));
        lambda$1421683131 = new ComposableLambdaImpl(false, 1421683131, new MainActivity$$ExternalSyntheticLambda30((byte) 20));
        lambda$42143121 = new ComposableLambdaImpl(false, 42143121, new ExperimentalLyricsKt$$ExternalSyntheticLambda25((byte) 18));
        f23lambda$1816687740 = new ComposableLambdaImpl(false, -1816687740, new ExperimentalLyricsKt$$ExternalSyntheticLambda25((byte) 19));
        f16lambda$1295239762 = new ComposableLambdaImpl(false, -1295239762, new ExperimentalLyricsKt$$ExternalSyntheticLambda25((byte) 20));
        byte b13 = 21;
        lambda$1716948769 = new ComposableLambdaImpl(false, 1716948769, new ExperimentalLyricsKt$$ExternalSyntheticLambda25(b13));
        f24lambda$1831116798 = new ComposableLambdaImpl(false, -1831116798, new MainActivity$$ExternalSyntheticLambda30(b13));
        byte b14 = 22;
        f36lambda$988255900 = new ComposableLambdaImpl(false, -988255900, new ExperimentalLyricsKt$$ExternalSyntheticLambda25(b14));
        lambda$2099584596 = new ComposableLambdaImpl(false, 2099584596, new MainActivity$$ExternalSyntheticLambda30(b14));
        f13lambda$1243164339 = new ComposableLambdaImpl(false, -1243164339, new ExperimentalLyricsKt$$ExternalSyntheticLambda25((byte) 23));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ActionPromptDialog(String str, Function3 function3, Function0 function0, Function0 function02, Function0 function03, Function0 function04, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        String str2;
        int i3;
        Function3 function32;
        int i4;
        Function0 function05;
        int i5;
        Function3 function33;
        Function0 function06;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        function0.getClass();
        function02.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1914120703);
        int i6 = i2 & 1;
        byte b = 4;
        byte b2 = 2;
        if (i6 != 0) {
            i3 = i | 6;
            str2 = str;
        } else {
            str2 = str;
            i3 = i | (gapComposer.changed(str2) ? 4 : 2);
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                function32 = function3;
                i3 |= gapComposer.changedInstance(function32) ? 32 : 16;
            }
            int i8 = i3 | (!gapComposer.changedInstance(function02) ? 2048 : 1024);
            i4 = i2 & 16;
            if (i4 == 0) {
                i5 = i8 | 24576;
                function05 = function03;
            } else {
                function05 = function03;
                i5 = i8 | (gapComposer.changedInstance(function05) ? 16384 : 8192);
            }
            byte b3 = 0;
            byte b4 = 1;
            if (gapComposer.shouldExecute(i5 & 1, (599187 & i5) == 599186)) {
                gapComposer.skipToGroupEnd();
                function33 = function32;
                function06 = function05;
            } else {
                ComposableLambdaImpl composableLambdaImplRememberComposableLambda = null;
                if (i6 != 0) {
                    str2 = null;
                }
                Function3 function34 = i7 != 0 ? null : function32;
                Function0 function07 = i4 != 0 ? null : function05;
                if (function34 != null) {
                    gapComposer.startReplaceGroup(711315467);
                    composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(1183568033, new AppBarKt$$ExternalSyntheticLambda2(function34, b4), gapComposer);
                    gapComposer.end(false);
                } else if (str2 != null) {
                    gapComposer.startReplaceGroup(711401616);
                    composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1546265142, new MainActivity$$ExternalSyntheticLambda6(str2, b), gapComposer);
                    gapComposer.end(false);
                } else {
                    gapComposer.startReplaceGroup(711701789);
                    gapComposer.end(false);
                }
                DefaultDialog(function0, null, null, composableLambdaImplRememberComposableLambda, Expect_jvmKt.rememberComposableLambda(-783918033, new DialogKt$$ExternalSyntheticLambda4(function07, function04, function02, b3), gapComposer), null, Expect_jvmKt.rememberComposableLambda(-308983911, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl, b2), gapComposer), gapComposer, 1597446, 38);
                function33 = function34;
                function06 = function07;
            }
            String str3 = str2;
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new DialogKt$$ExternalSyntheticLambda6(str3, function33, function0, function02, function06, function04, composableLambdaImpl, i, i2);
                return;
            }
            return;
        }
        i3 |= 48;
        function32 = function3;
        int i82 = i3 | (!gapComposer.changedInstance(function02) ? 2048 : 1024);
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        byte b32 = 0;
        byte b42 = 1;
        if (gapComposer.shouldExecute(i5 & 1, (599187 & i5) == 599186)) {
        }
        String str32 = str2;
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0185  */
    /* renamed from: AnimatedFilterChip-FNF3uiM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1457AnimatedFilterChipFNF3uiM(int i, long j, Composer composer, String str, Function0 function0, boolean z) {
        int i2;
        long j2;
        long j3;
        BorderStroke borderStrokeM38BorderStrokecXLIe8U;
        long j4;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(582868428);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changed(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gapComposer.changedInstance(function0) ? 2048 : 1024;
        }
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 1171) != 1170)) {
            boolean zIsGlassStyle = UiStyleKt.isGlassStyle(gapComposer);
            long jGlassFill = GlassComponentsKt.glassFill(false, gapComposer, 1);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            long j5 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primary;
            if (zIsGlassStyle) {
                if (z) {
                    jGlassFill = ColorKt.Color(Color.m485getRedimpl(j5), Color.m484getGreenimpl(j5), Color.m482getBlueimpl(j5), 0.26f, Color.m483getColorSpaceimpl(j5));
                }
            } else if (z) {
                gapComposer.startReplaceGroup(1790821813);
                jGlassFill = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurface;
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(1790822298);
                gapComposer.end(false);
                jGlassFill = j;
            }
            AnimateAsState animateAsStateM17animateColorAsStateeuL9pac = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(jGlassFill, ArcSplineKt.tween$default(180, 0, null, 6), "chipBg", gapComposer, 432, 8);
            if (!zIsGlassStyle) {
                gapComposer.startReplaceGroup(1790829515);
                if (z) {
                    gapComposer.startReplaceGroup(1790830707);
                    j4 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.surface;
                } else {
                    gapComposer.startReplaceGroup(1790831964);
                    j4 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant;
                }
                gapComposer.end(false);
                j2 = j4;
                gapComposer.end(false);
            } else if (z) {
                gapComposer.startReplaceGroup(1790833395);
                gapComposer.end(false);
                j3 = j5;
                AnimateAsState animateAsStateM17animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j3, ArcSplineKt.tween$default(180, 0, null, 6), "chipFg", gapComposer, 432, 8);
                PaddingValuesImpl paddingValuesImpl = FilterChipDefaults.ContentPadding;
                SelectableChipColors selectableChipColorsM288filterChipColorsXqyqHi0 = FilterChipDefaults.m288filterChipColorsXqyqHi0(((Color) animateAsStateM17animateColorAsStateeuL9pac.getValue()).value, ((Color) animateAsStateM17animateColorAsStateeuL9pac2.getValue()).value, ((Color) animateAsStateM17animateColorAsStateeuL9pac.getValue()).value, ((Color) animateAsStateM17animateColorAsStateeuL9pac2.getValue()).value, 0L, gapComposer, 3452);
                RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_4 = !zIsGlassStyle ? RoundedCornerShapeKt.CircleShape : RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f);
                if (zIsGlassStyle) {
                    borderStrokeM38BorderStrokecXLIe8U = null;
                } else {
                    borderStrokeM38BorderStrokecXLIe8U = ImageKt.m38BorderStrokecXLIe8U(z ? j5 : ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.35f, Color.m483getColorSpaceimpl(-4294967296L)), 1.0f);
                }
                ChipKt.FilterChip(z, function0, Expect_jvmKt.rememberComposableLambda(-921862727, new MainActivity$$ExternalSyntheticLambda6(str, (byte) 2), gapComposer), pressScale(Modifier.Companion.$$INSTANCE, 0.95f), false, null, roundedCornerShapeM185RoundedCornerShape0680j_4, selectableChipColorsM288filterChipColorsXqyqHi0, null, borderStrokeM38BorderStrokecXLIe8U, null, null, gapComposer, ((i2 >> 3) & 14) | 384 | ((i2 >> 6) & 112), 0, 14960);
                gapComposer = gapComposer;
            } else {
                gapComposer.startReplaceGroup(1790834652);
                j2 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant;
                gapComposer.end(false);
            }
            j3 = j2;
            AnimateAsState animateAsStateM17animateColorAsStateeuL9pac22 = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j3, ArcSplineKt.tween$default(180, 0, null, 6), "chipFg", gapComposer, 432, 8);
            PaddingValuesImpl paddingValuesImpl2 = FilterChipDefaults.ContentPadding;
            SelectableChipColors selectableChipColorsM288filterChipColorsXqyqHi02 = FilterChipDefaults.m288filterChipColorsXqyqHi0(((Color) animateAsStateM17animateColorAsStateeuL9pac.getValue()).value, ((Color) animateAsStateM17animateColorAsStateeuL9pac22.getValue()).value, ((Color) animateAsStateM17animateColorAsStateeuL9pac.getValue()).value, ((Color) animateAsStateM17animateColorAsStateeuL9pac22.getValue()).value, 0L, gapComposer, 3452);
            RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_42 = !zIsGlassStyle ? RoundedCornerShapeKt.CircleShape : RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f);
            if (zIsGlassStyle) {
            }
            ChipKt.FilterChip(z, function0, Expect_jvmKt.rememberComposableLambda(-921862727, new MainActivity$$ExternalSyntheticLambda6(str, (byte) 2), gapComposer), pressScale(Modifier.Companion.$$INSTANCE, 0.95f), false, null, roundedCornerShapeM185RoundedCornerShape0680j_42, selectableChipColorsM288filterChipColorsXqyqHi02, null, borderStrokeM38BorderStrokecXLIe8U, null, null, gapComposer, ((i2 >> 3) & 14) | 384 | ((i2 >> 6) & 112), 0, 14960);
            gapComposer = gapComposer;
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ChipsRowKt$$ExternalSyntheticLambda12(i, j, str, function0, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* renamed from: AuralysLoader-RIQooxk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1458AuralysLoaderRIQooxk(final Modifier modifier, final long j, long j2, Composer composer, final int i, final int i2) {
        int i3;
        final long j3;
        int i4;
        GapComposer gapComposer;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        long j4;
        InfiniteTransition.TransitionAnimationState transitionAnimationStateAnimateFloat;
        InfiniteTransition.TransitionAnimationState transitionAnimationStateAnimateFloat2;
        boolean zChanged;
        Object objRememberedValue;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1260132025);
        if ((i & 6) == 0) {
            i3 = i | (gapComposer2.changed(modifier) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i3 | (gapComposer2.changed(j) ? 32 : 16);
        if ((i2 & 4) == 0) {
            j3 = j2;
            int i6 = gapComposer2.changed(j3) ? 256 : 128;
            i4 = i5 | i6;
            if (gapComposer2.shouldExecute(i4 & 1, (i4 & 147) == 146)) {
                gapComposer = gapComposer2;
                gapComposer.skipToGroupEnd();
            } else {
                gapComposer2.startDefaults();
                if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                    if ((i2 & 4) != 0) {
                        j3 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.onSurface;
                        i4 &= -897;
                    }
                    j4 = j3;
                    gapComposer2.endDefaults();
                    InfiniteTransition infiniteTransitionRememberInfiniteTransition = ArcSplineKt.rememberInfiniteTransition(0, gapComposer2);
                    transitionAnimationStateAnimateFloat = ArcSplineKt.animateFloat(infiniteTransitionRememberInfiniteTransition, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, ArcSplineKt.m19infiniteRepeatable9IiC70o$default(ArcSplineKt.tween$default(1300, 0, EasingKt.LinearEasing, 2), null, 0L, 6), "wavePhase", gapComposer2, 29112, 0);
                    transitionAnimationStateAnimateFloat2 = ArcSplineKt.animateFloat(infiniteTransitionRememberInfiniteTransition, 0.82f, 1.0f, ArcSplineKt.m19infiniteRepeatable9IiC70o$default(ArcSplineKt.tween$default(1300, 0, EasingKt.FastOutSlowInEasing, 2), RepeatMode.Reverse, 0L, 4), "sunRise", gapComposer2, 29112, 0);
                    gapComposer = gapComposer2;
                    zChanged = ((((i4 & 112) ^ 48) <= 32 && gapComposer.changed(j)) || (i4 & 48) == 32) | ((((i4 & 896) ^ 384) > 256 && gapComposer.changed(j4)) || (i4 & 384) == 256) | gapComposer.changed(transitionAnimationStateAnimateFloat2) | gapComposer.changed(transitionAnimationStateAnimateFloat);
                    objRememberedValue = gapComposer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                        BorderKt$$ExternalSyntheticLambda0 borderKt$$ExternalSyntheticLambda0 = new BorderKt$$ExternalSyntheticLambda0(j, j4, transitionAnimationStateAnimateFloat2, transitionAnimationStateAnimateFloat, (byte) 1);
                        gapComposer.updateRememberedValue(borderKt$$ExternalSyntheticLambda0);
                        objRememberedValue = borderKt$$ExternalSyntheticLambda0;
                    }
                    ImageKt.Canvas(i4 & 14, gapComposer, modifier, (Function1) objRememberedValue);
                    j3 = j4;
                } else {
                    gapComposer2.skipToGroupEnd();
                    if ((i2 & 4) != 0) {
                        i4 &= -897;
                    }
                    j4 = j3;
                    gapComposer2.endDefaults();
                    InfiniteTransition infiniteTransitionRememberInfiniteTransition2 = ArcSplineKt.rememberInfiniteTransition(0, gapComposer2);
                    transitionAnimationStateAnimateFloat = ArcSplineKt.animateFloat(infiniteTransitionRememberInfiniteTransition2, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, ArcSplineKt.m19infiniteRepeatable9IiC70o$default(ArcSplineKt.tween$default(1300, 0, EasingKt.LinearEasing, 2), null, 0L, 6), "wavePhase", gapComposer2, 29112, 0);
                    transitionAnimationStateAnimateFloat2 = ArcSplineKt.animateFloat(infiniteTransitionRememberInfiniteTransition2, 0.82f, 1.0f, ArcSplineKt.m19infiniteRepeatable9IiC70o$default(ArcSplineKt.tween$default(1300, 0, EasingKt.FastOutSlowInEasing, 2), RepeatMode.Reverse, 0L, 4), "sunRise", gapComposer2, 29112, 0);
                    gapComposer = gapComposer2;
                    if (((i4 & 112) ^ 48) <= 32) {
                        if (((i4 & 896) ^ 384) > 256) {
                            zChanged = ((((i4 & 112) ^ 48) <= 32 && gapComposer.changed(j)) || (i4 & 48) == 32) | ((((i4 & 896) ^ 384) > 256 && gapComposer.changed(j4)) || (i4 & 384) == 256) | gapComposer.changed(transitionAnimationStateAnimateFloat2) | gapComposer.changed(transitionAnimationStateAnimateFloat);
                            objRememberedValue = gapComposer.rememberedValue();
                            if (zChanged) {
                                BorderKt$$ExternalSyntheticLambda0 borderKt$$ExternalSyntheticLambda02 = new BorderKt$$ExternalSyntheticLambda0(j, j4, transitionAnimationStateAnimateFloat2, transitionAnimationStateAnimateFloat, (byte) 1);
                                gapComposer.updateRememberedValue(borderKt$$ExternalSyntheticLambda02);
                                objRememberedValue = borderKt$$ExternalSyntheticLambda02;
                                ImageKt.Canvas(i4 & 14, gapComposer, modifier, (Function1) objRememberedValue);
                                j3 = j4;
                            }
                        } else {
                            zChanged = ((((i4 & 112) ^ 48) <= 32 && gapComposer.changed(j)) || (i4 & 48) == 32) | ((((i4 & 896) ^ 384) > 256 && gapComposer.changed(j4)) || (i4 & 384) == 256) | gapComposer.changed(transitionAnimationStateAnimateFloat2) | gapComposer.changed(transitionAnimationStateAnimateFloat);
                            objRememberedValue = gapComposer.rememberedValue();
                            if (zChanged) {
                            }
                        }
                    }
                }
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.AuralysBrandKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        DialogKt.m1458AuralysLoaderRIQooxk(modifier, j, j3, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        j3 = j2;
        i4 = i5 | i6;
        if (gapComposer2.shouldExecute(i4 & 1, (i4 & 147) == 146)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* renamed from: AuralysMark-qi6gXK8, reason: not valid java name */
    public static final void m1459AuralysMarkqi6gXK8(Modifier modifier, long j, long j2, float f, float f2, Composer composer, final int i) {
        final Modifier modifier2;
        final long j3;
        final long j4;
        final float f3;
        final float f4;
        long j5;
        long j6;
        float f5;
        float f6;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-498872381);
        int i2 = i | 224400;
        if (gapComposer.shouldExecute(i2 & 1, (74899 & i2) != 74898)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                j5 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primary;
                j6 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurface;
                f5 = 1.0f;
                f6 = 1.0f;
            } else {
                gapComposer.skipToGroupEnd();
                j5 = j;
                j6 = j2;
                f5 = f;
                f6 = f2;
            }
            gapComposer.endDefaults();
            boolean zChanged = gapComposer.changed(j5) | gapComposer.changed(j6);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                final float f7 = f5;
                final long j7 = j5;
                final long j8 = j6;
                final float f8 = f6;
                objRememberedValue = new Function1() { // from class: com.metrolist.music.ui.component.AuralysBrandKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        DrawScope drawScope = (DrawScope) obj;
                        drawScope.getClass();
                        DialogKt.m1471drawAuralysMarkRIQooxk(drawScope, j7, j8, f7, f8, CropImageView.DEFAULT_ASPECT_RATIO);
                        return Unit.INSTANCE;
                    }
                };
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            modifier2 = modifier;
            ImageKt.Canvas(6, gapComposer, modifier2, (Function1) objRememberedValue);
            f3 = f5;
            j3 = j5;
            j4 = j6;
            f4 = f6;
        } else {
            modifier2 = modifier;
            gapComposer.skipToGroupEnd();
            j3 = j;
            j4 = j2;
            f3 = f;
            f4 = f2;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(j3, j4, f3, f4, i) { // from class: com.metrolist.music.ui.component.AuralysBrandKt$$ExternalSyntheticLambda4
                public final /* synthetic */ long f$1;
                public final /* synthetic */ long f$2;
                public final /* synthetic */ float f$3;
                public final /* synthetic */ float f$4;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(7);
                    DialogKt.m1459AuralysMarkqi6gXK8(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AuralysSplash(Function0 function0, Function0 function02, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        NeverEqualPolicy neverEqualPolicy;
        long j;
        Animatable animatable;
        boolean zChangedInstance;
        boolean z;
        Object obj;
        function0.getClass();
        function02.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1653540269);
        int i2 = i | (gapComposer.changedInstance(function0) ? 4 : 2) | (gapComposer.changedInstance(function02) ? 32 : 16) | 384;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
            Object obj2 = objRememberedValue;
            if (objRememberedValue == neverEqualPolicy2) {
                Animatable animatableAnimatable$default = ArcSplineKt.Animatable$default(CropImageView.DEFAULT_ASPECT_RATIO);
                gapComposer.updateRememberedValue(animatableAnimatable$default);
                obj2 = animatableAnimatable$default;
            }
            Animatable animatable2 = (Animatable) obj2;
            Object objRememberedValue2 = gapComposer.rememberedValue();
            Object obj3 = objRememberedValue2;
            if (objRememberedValue2 == neverEqualPolicy2) {
                Animatable animatableAnimatable$default2 = ArcSplineKt.Animatable$default(CropImageView.DEFAULT_ASPECT_RATIO);
                gapComposer.updateRememberedValue(animatableAnimatable$default2);
                obj3 = animatableAnimatable$default2;
            }
            Animatable animatable3 = (Animatable) obj3;
            Object objRememberedValue3 = gapComposer.rememberedValue();
            Object obj4 = objRememberedValue3;
            if (objRememberedValue3 == neverEqualPolicy2) {
                Animatable animatableAnimatable$default3 = ArcSplineKt.Animatable$default(CropImageView.DEFAULT_ASPECT_RATIO);
                gapComposer.updateRememberedValue(animatableAnimatable$default3);
                obj4 = animatableAnimatable$default3;
            }
            Animatable animatable4 = (Animatable) obj4;
            Object objRememberedValue4 = gapComposer.rememberedValue();
            Object obj5 = objRememberedValue4;
            if (objRememberedValue4 == neverEqualPolicy2) {
                Animatable animatableAnimatable$default4 = ArcSplineKt.Animatable$default(1.0f);
                gapComposer.updateRememberedValue(animatableAnimatable$default4);
                obj5 = animatableAnimatable$default4;
            }
            Animatable animatable5 = (Animatable) obj5;
            MutableState mutableStateRememberUpdatedState = Stack.rememberUpdatedState(function0, gapComposer);
            MutableState mutableStateRememberUpdatedState2 = Stack.rememberUpdatedState(function02, gapComposer);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            long j2 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primary;
            long j3 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurface;
            long j4 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.surface;
            boolean zChangedInstance2 = gapComposer.changedInstance(animatable2) | gapComposer.changedInstance(animatable3) | gapComposer.changedInstance(animatable4) | gapComposer.changed(mutableStateRememberUpdatedState) | gapComposer.changedInstance(animatable5) | gapComposer.changed(mutableStateRememberUpdatedState2);
            Object objRememberedValue5 = gapComposer.rememberedValue();
            Object obj6 = objRememberedValue5;
            if (zChangedInstance2 || objRememberedValue5 == neverEqualPolicy2) {
                NetworkFetcher$doFetch$fetchResult$1 networkFetcher$doFetch$fetchResult$1 = new NetworkFetcher$doFetch$fetchResult$1(animatable5, animatable2, animatable3, animatable4, mutableStateRememberUpdatedState, mutableStateRememberUpdatedState2, null, (byte) 3);
                gapComposer.updateRememberedValue(networkFetcher$doFetch$fetchResult$1);
                obj6 = networkFetcher$doFetch$fetchResult$1;
            }
            Stack.LaunchedEffect(gapComposer, Unit.INSTANCE, (Function2) obj6);
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            boolean zChangedInstance3 = gapComposer.changedInstance(animatable5);
            Object objRememberedValue6 = gapComposer.rememberedValue();
            Object obj7 = objRememberedValue6;
            if (zChangedInstance3 || objRememberedValue6 == neverEqualPolicy2) {
                MiniPlayerKt$$ExternalSyntheticLambda2 miniPlayerKt$$ExternalSyntheticLambda2 = new MiniPlayerKt$$ExternalSyntheticLambda2(animatable5, (byte) 2);
                gapComposer.updateRememberedValue(miniPlayerKt$$ExternalSyntheticLambda2);
                obj7 = miniPlayerKt$$ExternalSyntheticLambda2;
            }
            Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(ColorKt.graphicsLayer(fillElement, (Function1) obj7), j4, ColorKt.RectangleShape);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM39backgroundbw27NRU);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z2 = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z2) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda03);
            Stack.m389reconcileimpl(gapComposer);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.CenterHorizontally, gapComposer, 48);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, companion);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
            Modifier modifierM151size3ABfNKs = SizeKt.m151size3ABfNKs(companion, 168.0f);
            boolean zChanged = gapComposer.changed(j2) | gapComposer.changed(j3) | gapComposer.changedInstance(animatable2) | gapComposer.changedInstance(animatable3);
            Object objRememberedValue7 = gapComposer.rememberedValue();
            if (zChanged) {
                neverEqualPolicy = neverEqualPolicy2;
            } else {
                neverEqualPolicy = neverEqualPolicy2;
                if (objRememberedValue7 != neverEqualPolicy) {
                    j = j3;
                    animatable = animatable4;
                }
                ImageKt.Canvas(6, gapComposer, modifierM151size3ABfNKs, (Function1) objRememberedValue7);
                OffsetKt.Spacer(gapComposer, SizeKt.m145height3ABfNKs(companion, 6.0f));
                TextStyle textStyle = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.headlineLarge;
                zChangedInstance = gapComposer.changedInstance(animatable);
                Object objRememberedValue8 = gapComposer.rememberedValue();
                if (!zChangedInstance || objRememberedValue8 == neverEqualPolicy) {
                    z = true;
                    MiniPlayerKt$$ExternalSyntheticLambda2 miniPlayerKt$$ExternalSyntheticLambda22 = new MiniPlayerKt$$ExternalSyntheticLambda2(animatable, true ? 1 : 0);
                    gapComposer.updateRememberedValue(miniPlayerKt$$ExternalSyntheticLambda22);
                    obj = miniPlayerKt$$ExternalSyntheticLambda22;
                } else {
                    z = true;
                    obj = objRememberedValue8;
                }
                TextKt.m352TextNvy7gAk("Auralys", ColorKt.graphicsLayer(companion, (Function1) obj), j, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, gapComposer, 6, 0, 131064);
                gapComposer.end(z);
                gapComposer.end(z);
                modifier2 = companion;
            }
            j = j3;
            animatable = animatable4;
            BorderKt$$ExternalSyntheticLambda0 borderKt$$ExternalSyntheticLambda0 = new BorderKt$$ExternalSyntheticLambda0(j2, j, animatable2, animatable3, (byte) 2);
            gapComposer.updateRememberedValue(borderKt$$ExternalSyntheticLambda0);
            objRememberedValue7 = borderKt$$ExternalSyntheticLambda0;
            ImageKt.Canvas(6, gapComposer, modifierM151size3ABfNKs, (Function1) objRememberedValue7);
            OffsetKt.Spacer(gapComposer, SizeKt.m145height3ABfNKs(companion, 6.0f));
            TextStyle textStyle2 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.headlineLarge;
            zChangedInstance = gapComposer.changedInstance(animatable);
            Object objRememberedValue82 = gapComposer.rememberedValue();
            if (zChangedInstance) {
                z = true;
                MiniPlayerKt$$ExternalSyntheticLambda2 miniPlayerKt$$ExternalSyntheticLambda222 = new MiniPlayerKt$$ExternalSyntheticLambda2(animatable, true ? 1 : 0);
                gapComposer.updateRememberedValue(miniPlayerKt$$ExternalSyntheticLambda222);
                obj = miniPlayerKt$$ExternalSyntheticLambda222;
                TextKt.m352TextNvy7gAk("Auralys", ColorKt.graphicsLayer(companion, (Function1) obj), j, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle2, gapComposer, 6, 0, 131064);
                gapComposer.end(z);
                gapComposer.end(z);
                modifier2 = companion;
            }
        } else {
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda9((byte) 15, i, function0, function02, modifier2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Type inference failed for: r35v0, types: [java.lang.Object, kotlin.jvm.functions.Function3] */
    /* JADX WARN: Type inference failed for: r5v7, types: [androidx.compose.runtime.internal.ComposableLambdaImpl] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BottomSheet(final BottomSheetState bottomSheetState, Modifier modifier, Function3 function3, Function0 function0, ComposableLambdaImpl composableLambdaImpl, boolean z, ComposableLambdaImpl composableLambdaImpl2, Composer composer, int i, int i2) {
        int i3;
        int i4;
        Function0 function02;
        boolean z2;
        ComposableLambdaImpl composableLambdaImpl3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        boolean z3;
        Object obj;
        boolean z4;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0;
        NeverEqualPolicy neverEqualPolicy;
        TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3;
        boolean z5;
        BoxScopeInstance boxScopeInstance;
        int i5;
        ComposableLambdaImpl composableLambdaImpl4;
        boolean z6;
        Object obj2;
        ComposableLambdaImpl composableLambdaImpl5 = composableLambdaImpl;
        bottomSheetState.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(2021597860);
        if ((i & 6) == 0) {
            i3 = (gapComposer.changed(bottomSheetState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gapComposer.changedInstance(function3) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                i3 |= gapComposer.changedInstance(function0) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= gapComposer.changedInstance(composableLambdaImpl5) ? 16384 : 8192;
            }
            i4 = i3 | 196608;
            if ((1572864 & i) == 0) {
                i4 |= gapComposer.changedInstance(composableLambdaImpl2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
            final byte b = 0;
            if (gapComposer.shouldExecute(i4 & 1, (599187 & i4) == 599186)) {
                gapComposer.skipToGroupEnd();
                function02 = function0;
                z2 = z;
                composableLambdaImpl3 = composableLambdaImpl5;
            } else {
                Function0 function03 = i6 != 0 ? null : function0;
                float f = UiStyleKt.isGlassStyle(gapComposer) ? 28.0f : 16.0f;
                int i7 = i4 & 14;
                boolean z7 = i7 == 4;
                Object objRememberedValue = gapComposer.rememberedValue();
                NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
                Object obj3 = objRememberedValue;
                if (z7 || objRememberedValue == neverEqualPolicy2) {
                    Function1 function1 = new Function1() { // from class: com.metrolist.music.ui.component.BottomSheetKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            byte b2 = b;
                            Unit unit = Unit.INSTANCE;
                            float f2 = CropImageView.DEFAULT_ASPECT_RATIO;
                            BottomSheetState bottomSheetState2 = bottomSheetState;
                            ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj4;
                            reusableGraphicsLayerScope.getClass();
                            switch (b2) {
                                case 0:
                                    float progress = bottomSheetState2.getProgress();
                                    if (progress < 0.1f) {
                                        progress = 0.1f;
                                    }
                                    reusableGraphicsLayerScope.setAlpha(UuidKt.coerceIn(((float) Math.pow(progress - 0.1f, 0.5d)) * 1.4f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                                    break;
                                case 1:
                                    Comparable comparable = bottomSheetState2.animatable.upperBound;
                                    comparable.getClass();
                                    float density = reusableGraphicsLayerScope.graphicsDensity.getDensity() * ((((Dp) comparable).value - bottomSheetState2.m1456getValueD9Ej5fM()) + CropImageView.DEFAULT_ASPECT_RATIO);
                                    if (density >= CropImageView.DEFAULT_ASPECT_RATIO) {
                                        f2 = density;
                                    }
                                    reusableGraphicsLayerScope.setTranslationY(f2);
                                    break;
                                case 2:
                                    float fCoerceIn = UuidKt.coerceIn(bottomSheetState2.getProgress(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                    float fCoerceIn2 = UuidKt.coerceIn((fCoerceIn - 0.08f) / 0.92f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                    reusableGraphicsLayerScope.setAlpha(UuidKt.coerceIn((fCoerceIn - 0.1f) * 3.2f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                                    float f3 = (0.05f * fCoerceIn2) + 0.95f;
                                    reusableGraphicsLayerScope.setScaleX(f3);
                                    reusableGraphicsLayerScope.setScaleY(f3);
                                    reusableGraphicsLayerScope.setTranslationY(reusableGraphicsLayerScope.graphicsDensity.getDensity() * 36.0f * (1.0f - fCoerceIn2));
                                    reusableGraphicsLayerScope.m517setTransformOrigin__ExYCQ(ColorKt.TransformOrigin(0.5f, 0.35f));
                                    break;
                                default:
                                    float fCoerceIn3 = UuidKt.coerceIn(bottomSheetState2.getProgress(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                    float f4 = 3.2f * fCoerceIn3;
                                    if (f4 > 1.0f) {
                                        f4 = 1.0f;
                                    }
                                    reusableGraphicsLayerScope.setAlpha(1.0f - f4);
                                    float f5 = (fCoerceIn3 * 0.12f) + 1.0f;
                                    reusableGraphicsLayerScope.setScaleX(f5);
                                    reusableGraphicsLayerScope.setScaleY(f5);
                                    reusableGraphicsLayerScope.m517setTransformOrigin__ExYCQ(ColorKt.TransformOrigin(0.5f, CropImageView.DEFAULT_ASPECT_RATIO));
                                    break;
                            }
                            return unit;
                        }
                    };
                    gapComposer.updateRememberedValue(function1);
                    obj3 = function1;
                }
                Modifier modifierGraphicsLayer = ColorKt.graphicsLayer(modifier, (Function1) obj3);
                FillElement fillElement = SizeKt.FillWholeMaxSize;
                Modifier modifierThen = modifierGraphicsLayer.then(fillElement);
                int i8 = (i4 << 3) & 7168;
                BiasAlignment biasAlignment = Alignment.Companion.TopStart;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen);
                ComposeUiNode.Companion.getClass();
                gapComposer.startReusableNode();
                boolean z8 = gapComposer.inserting;
                TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = LayoutNode.Constructor;
                if (z8) {
                    gapComposer.createNode(textKt$$ExternalSyntheticLambda32);
                } else {
                    gapComposer.useNode();
                }
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetMeasurePolicy;
                Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda02);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda03);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetCompositeKeyHash;
                Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda04);
                Stack.m389reconcileimpl(gapComposer);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05 = ComposeUiNode.Companion.SetModifier;
                Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda05);
                Integer numValueOf2 = Integer.valueOf(((i8 >> 6) & 112) | 6);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                function3.invoke(boxScopeInstance2, gapComposer, numValueOf2);
                gapComposer.end(true);
                Modifier modifierThen2 = modifier.then(fillElement);
                boolean z9 = i7 == 4;
                Object objRememberedValue2 = gapComposer.rememberedValue();
                if (z9 || objRememberedValue2 == neverEqualPolicy2) {
                    z3 = true;
                    final boolean z10 = true ? 1 : 0;
                    Function1 function12 = new Function1() { // from class: com.metrolist.music.ui.component.BottomSheetKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            byte b2 = z10;
                            Unit unit = Unit.INSTANCE;
                            float f2 = CropImageView.DEFAULT_ASPECT_RATIO;
                            BottomSheetState bottomSheetState2 = bottomSheetState;
                            ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj4;
                            reusableGraphicsLayerScope.getClass();
                            switch (b2) {
                                case 0:
                                    float progress = bottomSheetState2.getProgress();
                                    if (progress < 0.1f) {
                                        progress = 0.1f;
                                    }
                                    reusableGraphicsLayerScope.setAlpha(UuidKt.coerceIn(((float) Math.pow(progress - 0.1f, 0.5d)) * 1.4f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                                    break;
                                case 1:
                                    Comparable comparable = bottomSheetState2.animatable.upperBound;
                                    comparable.getClass();
                                    float density = reusableGraphicsLayerScope.graphicsDensity.getDensity() * ((((Dp) comparable).value - bottomSheetState2.m1456getValueD9Ej5fM()) + CropImageView.DEFAULT_ASPECT_RATIO);
                                    if (density >= CropImageView.DEFAULT_ASPECT_RATIO) {
                                        f2 = density;
                                    }
                                    reusableGraphicsLayerScope.setTranslationY(f2);
                                    break;
                                case 2:
                                    float fCoerceIn = UuidKt.coerceIn(bottomSheetState2.getProgress(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                    float fCoerceIn2 = UuidKt.coerceIn((fCoerceIn - 0.08f) / 0.92f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                    reusableGraphicsLayerScope.setAlpha(UuidKt.coerceIn((fCoerceIn - 0.1f) * 3.2f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                                    float f3 = (0.05f * fCoerceIn2) + 0.95f;
                                    reusableGraphicsLayerScope.setScaleX(f3);
                                    reusableGraphicsLayerScope.setScaleY(f3);
                                    reusableGraphicsLayerScope.setTranslationY(reusableGraphicsLayerScope.graphicsDensity.getDensity() * 36.0f * (1.0f - fCoerceIn2));
                                    reusableGraphicsLayerScope.m517setTransformOrigin__ExYCQ(ColorKt.TransformOrigin(0.5f, 0.35f));
                                    break;
                                default:
                                    float fCoerceIn3 = UuidKt.coerceIn(bottomSheetState2.getProgress(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                    float f4 = 3.2f * fCoerceIn3;
                                    if (f4 > 1.0f) {
                                        f4 = 1.0f;
                                    }
                                    reusableGraphicsLayerScope.setAlpha(1.0f - f4);
                                    float f5 = (fCoerceIn3 * 0.12f) + 1.0f;
                                    reusableGraphicsLayerScope.setScaleX(f5);
                                    reusableGraphicsLayerScope.setScaleY(f5);
                                    reusableGraphicsLayerScope.m517setTransformOrigin__ExYCQ(ColorKt.TransformOrigin(0.5f, CropImageView.DEFAULT_ASPECT_RATIO));
                                    break;
                            }
                            return unit;
                        }
                    };
                    gapComposer.updateRememberedValue(function12);
                    obj = function12;
                } else {
                    z3 = true;
                    obj = objRememberedValue2;
                }
                Modifier modifierGraphicsLayer2 = ColorKt.graphicsLayer(modifierThen2, (Function1) obj);
                Boolean boolValueOf = Boolean.valueOf(z3);
                int i9 = 458752 & i4;
                int i10 = i4;
                boolean z11 = (i9 == 131072) | (i7 == 4) | ((i4 & 7168) == 2048);
                Object objRememberedValue3 = gapComposer.rememberedValue();
                Object obj4 = objRememberedValue3;
                if (z11 || objRememberedValue3 == neverEqualPolicy2) {
                    BottomSheetKt$BottomSheet$3$1 bottomSheetKt$BottomSheet$3$1 = new BottomSheetKt$BottomSheet$3$1(bottomSheetState, function03, (byte) 0);
                    gapComposer.updateRememberedValue(bottomSheetKt$BottomSheet$3$1);
                    obj4 = bottomSheetKt$BottomSheet$3$1;
                }
                PointerEvent pointerEvent = SuspendingPointerInputFilterKt.EmptyPointerEvent;
                Function0 function04 = function03;
                Modifier modifierThen3 = modifierGraphicsLayer2.then(new SuspendPointerInputElement(bottomSheetState, boolValueOf, (PointerInputEventHandler) obj4, 4));
                boolean zChanged = (i7 == 4) | gapComposer.changed(f);
                Object objRememberedValue4 = gapComposer.rememberedValue();
                Object obj5 = objRememberedValue4;
                if (zChanged || objRememberedValue4 == neverEqualPolicy2) {
                    BottomSheetKt$$ExternalSyntheticLambda13 bottomSheetKt$$ExternalSyntheticLambda13 = new BottomSheetKt$$ExternalSyntheticLambda13(bottomSheetState, f, (byte) 4);
                    gapComposer.updateRememberedValue(bottomSheetKt$$ExternalSyntheticLambda13);
                    obj5 = bottomSheetKt$$ExternalSyntheticLambda13;
                }
                Modifier modifierGraphicsLayer3 = ColorKt.graphicsLayer(modifierThen3, (Function1) obj5);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierGraphicsLayer3);
                gapComposer.startReusableNode();
                if (gapComposer.inserting) {
                    gapComposer.createNode(textKt$$ExternalSyntheticLambda32);
                } else {
                    gapComposer.useNode();
                }
                Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy2, updater$$ExternalSyntheticLambda02);
                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda03);
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda04, gapComposer);
                Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda05);
                if (bottomSheetState.isCollapsed() || bottomSheetState.isDismissed()) {
                    z4 = false;
                    gapComposer.startReplaceGroup(-1438508319);
                    gapComposer.end(false);
                } else {
                    gapComposer.startReplaceGroup(-1439070504);
                    boolean z12 = i7 == 4;
                    Object objRememberedValue5 = gapComposer.rememberedValue();
                    if (z12 || objRememberedValue5 == neverEqualPolicy2) {
                        App.C01391 c01391 = new App.C01391((Object) bottomSheetState, (Continuation) null, (byte) 25);
                        gapComposer.updateRememberedValue(c01391);
                        obj2 = c01391;
                    } else {
                        obj2 = objRememberedValue5;
                    }
                    z4 = false;
                    SQLite.PredictiveBackHandler(false, (Function2) obj2, gapComposer, 0, 1);
                    gapComposer.end(false);
                }
                if (bottomSheetState.isCollapsed()) {
                    updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda05;
                    neverEqualPolicy = neverEqualPolicy2;
                    textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                    z5 = z4;
                    boxScopeInstance = boxScopeInstance2;
                    i5 = 131072;
                    gapComposer.startReplaceGroup(-1437640319);
                    gapComposer.end(z5);
                } else {
                    gapComposer.startReplaceGroup(-1438425456);
                    boolean z13 = i7 == 4 ? true : z4;
                    Object objRememberedValue6 = gapComposer.rememberedValue();
                    Object obj6 = objRememberedValue6;
                    if (z13 || objRememberedValue6 == neverEqualPolicy2) {
                        final byte b2 = 2;
                        Function1 function13 = new Function1() { // from class: com.metrolist.music.ui.component.BottomSheetKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj42) {
                                byte b22 = b2;
                                Unit unit = Unit.INSTANCE;
                                float f2 = CropImageView.DEFAULT_ASPECT_RATIO;
                                BottomSheetState bottomSheetState2 = bottomSheetState;
                                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj42;
                                reusableGraphicsLayerScope.getClass();
                                switch (b22) {
                                    case 0:
                                        float progress = bottomSheetState2.getProgress();
                                        if (progress < 0.1f) {
                                            progress = 0.1f;
                                        }
                                        reusableGraphicsLayerScope.setAlpha(UuidKt.coerceIn(((float) Math.pow(progress - 0.1f, 0.5d)) * 1.4f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                                        break;
                                    case 1:
                                        Comparable comparable = bottomSheetState2.animatable.upperBound;
                                        comparable.getClass();
                                        float density = reusableGraphicsLayerScope.graphicsDensity.getDensity() * ((((Dp) comparable).value - bottomSheetState2.m1456getValueD9Ej5fM()) + CropImageView.DEFAULT_ASPECT_RATIO);
                                        if (density >= CropImageView.DEFAULT_ASPECT_RATIO) {
                                            f2 = density;
                                        }
                                        reusableGraphicsLayerScope.setTranslationY(f2);
                                        break;
                                    case 2:
                                        float fCoerceIn = UuidKt.coerceIn(bottomSheetState2.getProgress(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                        float fCoerceIn2 = UuidKt.coerceIn((fCoerceIn - 0.08f) / 0.92f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                        reusableGraphicsLayerScope.setAlpha(UuidKt.coerceIn((fCoerceIn - 0.1f) * 3.2f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                                        float f3 = (0.05f * fCoerceIn2) + 0.95f;
                                        reusableGraphicsLayerScope.setScaleX(f3);
                                        reusableGraphicsLayerScope.setScaleY(f3);
                                        reusableGraphicsLayerScope.setTranslationY(reusableGraphicsLayerScope.graphicsDensity.getDensity() * 36.0f * (1.0f - fCoerceIn2));
                                        reusableGraphicsLayerScope.m517setTransformOrigin__ExYCQ(ColorKt.TransformOrigin(0.5f, 0.35f));
                                        break;
                                    default:
                                        float fCoerceIn3 = UuidKt.coerceIn(bottomSheetState2.getProgress(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                        float f4 = 3.2f * fCoerceIn3;
                                        if (f4 > 1.0f) {
                                            f4 = 1.0f;
                                        }
                                        reusableGraphicsLayerScope.setAlpha(1.0f - f4);
                                        float f5 = (fCoerceIn3 * 0.12f) + 1.0f;
                                        reusableGraphicsLayerScope.setScaleX(f5);
                                        reusableGraphicsLayerScope.setScaleY(f5);
                                        reusableGraphicsLayerScope.m517setTransformOrigin__ExYCQ(ColorKt.TransformOrigin(0.5f, CropImageView.DEFAULT_ASPECT_RATIO));
                                        break;
                                }
                                return unit;
                            }
                        };
                        gapComposer.updateRememberedValue(function13);
                        obj6 = function13;
                    }
                    updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda05;
                    neverEqualPolicy = neverEqualPolicy2;
                    textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                    boxScopeInstance = boxScopeInstance2;
                    i5 = 131072;
                    z5 = z4;
                    OffsetKt.BoxWithConstraints(ColorKt.graphicsLayer(fillElement, (Function1) obj6), null, composableLambdaImpl2, gapComposer, (i10 >> 9) & 7168, 6);
                    gapComposer.end(z5);
                }
                if (bottomSheetState.isExpanded() || (function04 != null && bottomSheetState.isDismissed())) {
                    composableLambdaImpl4 = composableLambdaImpl;
                    z6 = true;
                    gapComposer.startReplaceGroup(-1436576895);
                    gapComposer.end(z5);
                } else {
                    gapComposer.startReplaceGroup(-1437532129);
                    boolean z14 = i7 == 4 ? true : z5;
                    Object objRememberedValue7 = gapComposer.rememberedValue();
                    final byte b3 = 3;
                    Object obj7 = objRememberedValue7;
                    if (z14 || objRememberedValue7 == neverEqualPolicy) {
                        Function1 function14 = new Function1() { // from class: com.metrolist.music.ui.component.BottomSheetKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj42) {
                                byte b22 = b3;
                                Unit unit = Unit.INSTANCE;
                                float f2 = CropImageView.DEFAULT_ASPECT_RATIO;
                                BottomSheetState bottomSheetState2 = bottomSheetState;
                                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj42;
                                reusableGraphicsLayerScope.getClass();
                                switch (b22) {
                                    case 0:
                                        float progress = bottomSheetState2.getProgress();
                                        if (progress < 0.1f) {
                                            progress = 0.1f;
                                        }
                                        reusableGraphicsLayerScope.setAlpha(UuidKt.coerceIn(((float) Math.pow(progress - 0.1f, 0.5d)) * 1.4f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                                        break;
                                    case 1:
                                        Comparable comparable = bottomSheetState2.animatable.upperBound;
                                        comparable.getClass();
                                        float density = reusableGraphicsLayerScope.graphicsDensity.getDensity() * ((((Dp) comparable).value - bottomSheetState2.m1456getValueD9Ej5fM()) + CropImageView.DEFAULT_ASPECT_RATIO);
                                        if (density >= CropImageView.DEFAULT_ASPECT_RATIO) {
                                            f2 = density;
                                        }
                                        reusableGraphicsLayerScope.setTranslationY(f2);
                                        break;
                                    case 2:
                                        float fCoerceIn = UuidKt.coerceIn(bottomSheetState2.getProgress(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                        float fCoerceIn2 = UuidKt.coerceIn((fCoerceIn - 0.08f) / 0.92f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                        reusableGraphicsLayerScope.setAlpha(UuidKt.coerceIn((fCoerceIn - 0.1f) * 3.2f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                                        float f3 = (0.05f * fCoerceIn2) + 0.95f;
                                        reusableGraphicsLayerScope.setScaleX(f3);
                                        reusableGraphicsLayerScope.setScaleY(f3);
                                        reusableGraphicsLayerScope.setTranslationY(reusableGraphicsLayerScope.graphicsDensity.getDensity() * 36.0f * (1.0f - fCoerceIn2));
                                        reusableGraphicsLayerScope.m517setTransformOrigin__ExYCQ(ColorKt.TransformOrigin(0.5f, 0.35f));
                                        break;
                                    default:
                                        float fCoerceIn3 = UuidKt.coerceIn(bottomSheetState2.getProgress(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                        float f4 = 3.2f * fCoerceIn3;
                                        if (f4 > 1.0f) {
                                            f4 = 1.0f;
                                        }
                                        reusableGraphicsLayerScope.setAlpha(1.0f - f4);
                                        float f5 = (fCoerceIn3 * 0.12f) + 1.0f;
                                        reusableGraphicsLayerScope.setScaleX(f5);
                                        reusableGraphicsLayerScope.setScaleY(f5);
                                        reusableGraphicsLayerScope.m517setTransformOrigin__ExYCQ(ColorKt.TransformOrigin(0.5f, CropImageView.DEFAULT_ASPECT_RATIO));
                                        break;
                                }
                                return unit;
                            }
                        };
                        gapComposer.updateRememberedValue(function14);
                        obj7 = function14;
                    }
                    Modifier modifierGraphicsLayer4 = ColorKt.graphicsLayer(Modifier.Companion.$$INSTANCE, (Function1) obj7);
                    Object objRememberedValue8 = gapComposer.rememberedValue();
                    Object objM = objRememberedValue8;
                    if (objRememberedValue8 == neverEqualPolicy) {
                        objM = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer);
                    }
                    MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) objM;
                    boolean z15 = (i7 == 4 ? true : z5) | (i9 == i5 ? true : z5);
                    Object objRememberedValue9 = gapComposer.rememberedValue();
                    Object obj8 = objRememberedValue9;
                    if (z15 || objRememberedValue9 == neverEqualPolicy) {
                        PlayerKt$$ExternalSyntheticLambda0 playerKt$$ExternalSyntheticLambda0 = new PlayerKt$$ExternalSyntheticLambda0(bottomSheetState, (byte) 1);
                        gapComposer.updateRememberedValue(playerKt$$ExternalSyntheticLambda0);
                        obj8 = playerKt$$ExternalSyntheticLambda0;
                    }
                    Modifier modifierM145height3ABfNKs = SizeKt.m145height3ABfNKs(SizeKt.fillMaxWidth(ImageKt.focusable(ImageKt.m45clickableO2vRcR0$default(modifierGraphicsLayer4, mutableInteractionSourceImpl, null, false, null, (Function0) obj8, 28), z5, null), 1.0f), bottomSheetState.collapsedBound);
                    int i11 = (i10 >> 3) & 7168;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, z5);
                    int iHashCode3 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM145height3ABfNKs);
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy3, updater$$ExternalSyntheticLambda02);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda03);
                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer, updater$$ExternalSyntheticLambda04, gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda0);
                    ?? r5 = composableLambdaImpl;
                    r5.invoke(boxScopeInstance, gapComposer, Integer.valueOf(((i11 >> 6) & 112) | 6));
                    z6 = true;
                    gapComposer.end(true);
                    gapComposer.end(z5);
                    composableLambdaImpl4 = r5;
                }
                gapComposer.end(z6);
                z2 = z6;
                function02 = function04;
                composableLambdaImpl3 = composableLambdaImpl4;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new BottomSheetKt$$ExternalSyntheticLambda6(bottomSheetState, modifier, (Function3) function3, function02, composableLambdaImpl3, z2, composableLambdaImpl2, i, i2);
                return;
            }
            return;
        }
        i3 |= 3072;
        if ((i & 24576) == 0) {
        }
        i4 = i3 | 196608;
        if ((1572864 & i) == 0) {
        }
        final byte b4 = 0;
        if (gapComposer.shouldExecute(i4 & 1, (599187 & i4) == 599186)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* renamed from: CastButton-iJQMabo, reason: not valid java name */
    public static final void m1460CastButtoniJQMabo(Modifier modifier, long j, Composer composer, int i, int i2) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-194457798);
        int i3 = i & 1;
        if (gapComposer.shouldExecute(i3, i3 != 0)) {
            gapComposer.startDefaults();
            if (i3 != 0 && !gapComposer.getDefaultsInvalid()) {
                gapComposer.skipToGroupEnd();
            } else if ((i2 & 1) != 0) {
                modifier = Modifier.Companion.$$INSTANCE;
            }
            gapComposer.endDefaults();
        } else {
            gapComposer.skipToGroupEnd();
        }
        Modifier modifier2 = modifier;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new TimePickerKt$$ExternalSyntheticLambda41(modifier2, j, i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* renamed from: ChipsRow-yrwZFoE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1461ChipsRowyrwZFoE(final List list, final Object obj, final Function1 function1, Modifier modifier, long j, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        final long j2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        long j3;
        int i4;
        function1.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-989326304);
        int i5 = (gapComposer.changed(list) ? 4 : 2) | i | (gapComposer.changed(obj) ? 32 : 16) | (gapComposer.changedInstance(function1) ? 256 : 128);
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i5 |= gapComposer.changed(modifier2) ? 2048 : 1024;
            }
            i3 = i5 | 8192;
            byte b = 0;
            if (gapComposer.shouldExecute(i3 & 1, (i3 & 9363) == 9362)) {
                gapComposer.skipToGroupEnd();
                modifier3 = modifier2;
                j2 = j;
            } else {
                gapComposer.startDefaults();
                int i7 = i & 1;
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                if (i7 == 0 || gapComposer.getDefaultsInvalid()) {
                    if (i6 != 0) {
                        modifier2 = companion;
                    }
                    j3 = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainer;
                    i4 = i3 & (-57345);
                } else {
                    gapComposer.skipToGroupEnd();
                    i4 = i3 & (-57345);
                    j3 = j;
                }
                gapComposer.endDefaults();
                Modifier modifierScroll$default = ImageKt.scroll$default(SizeKt.fillMaxWidth(modifier2, 1.0f), ImageKt.rememberScrollState(gapComposer), false);
                WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                Modifier modifierWindowInsetsPadding = OffsetKt.windowInsetsPadding(modifierScroll$default, new LimitInsets(OffsetKt.current(gapComposer).systemBars, 15));
                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Start, Alignment.Companion.Top, gapComposer, 0);
                Modifier modifier4 = modifier2;
                int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierWindowInsetsPadding);
                ComposeUiNode.Companion.getClass();
                gapComposer.startReusableNode();
                if (gapComposer.inserting) {
                    gapComposer.createNode(LayoutNode.Constructor);
                } else {
                    gapComposer.useNode();
                }
                Stack.m390setimpl(gapComposer, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                Stack.m389reconcileimpl(gapComposer);
                Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                OffsetKt.Spacer(gapComposer, SizeKt.m155width3ABfNKs(companion, 12.0f));
                gapComposer.startReplaceGroup(-502633);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    Object obj2 = pair.first;
                    String str = (String) pair.second;
                    Modifier.Companion companion2 = companion;
                    long j4 = j3;
                    boolean zAreEqual = Intrinsics.areEqual(obj, obj2);
                    boolean zChangedInstance = ((i4 & 896) == 256) | gapComposer.changedInstance(obj2);
                    Object objRememberedValue = gapComposer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.Companion.Empty) {
                        objRememberedValue = new ChipsRowKt$$ExternalSyntheticLambda2(function1, obj2, b);
                        gapComposer.updateRememberedValue(objRememberedValue);
                    }
                    m1457AnimatedFilterChipFNF3uiM(0, j4, gapComposer, str, (Function0) objRememberedValue, zAreEqual);
                    OffsetKt.Spacer(gapComposer, SizeKt.m155width3ABfNKs(companion2, 8.0f));
                    j3 = j4;
                    companion = companion2;
                }
                gapComposer.end(false);
                gapComposer.end(true);
                modifier3 = modifier4;
                j2 = j3;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.ChipsRowKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        DialogKt.m1461ChipsRowyrwZFoE(list, obj, function1, modifier3, j2, (Composer) obj3, Stack.updateChangedFlags(i | 1), i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i5 |= 3072;
        modifier2 = modifier;
        i3 = i5 | 8192;
        byte b2 = 0;
        if (gapComposer.shouldExecute(i3 & 1, (i3 & 9363) == 9362)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* renamed from: ChoiceChipsRow-88mDfTA, reason: not valid java name */
    public static final void m1462ChoiceChipsRow88mDfTA(final List list, final List list2, final OptionStats optionStats, Function1 function1, final Integer num, final Function1 function12, Modifier modifier, long j, Composer composer, final int i) {
        final Modifier modifier2;
        final long j2;
        int i2;
        Modifier modifier3;
        long j3;
        long jGlassFill;
        GapComposer gapComposer;
        long j4;
        long j5;
        final Function1 function13 = function1;
        list.getClass();
        optionStats.getClass();
        function13.getClass();
        function12.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1758454550);
        int i3 = i | (gapComposer2.changed(list) ? 4 : 2) | (gapComposer2.changed(list2) ? 32 : 16) | (gapComposer2.changed(optionStats.ordinal()) ? 256 : 128) | (gapComposer2.changedInstance(function13) ? 2048 : 1024) | (gapComposer2.changed(num) ? 16384 : 8192) | (gapComposer2.changedInstance(function12) ? 131072 : 65536) | 5767168;
        if (gapComposer2.shouldExecute(i3 & 1, (4793491 & i3) != 4793490)) {
            gapComposer2.startDefaults();
            int i4 = i & 1;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            if (i4 == 0 || gapComposer2.getDefaultsInvalid()) {
                i2 = i3 & (-29360129);
                modifier3 = companion;
                j3 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainer;
            } else {
                gapComposer2.skipToGroupEnd();
                j3 = j;
                i2 = i3 & (-29360129);
                modifier3 = modifier;
            }
            gapComposer2.endDefaults();
            Object objRememberedValue = gapComposer2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = Format$$ExternalSyntheticOutline0.m(CropImageView.DEFAULT_ASPECT_RATIO, gapComposer2);
            }
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) objRememberedValue;
            AnimateAsState animateAsStateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(parcelableSnapshotMutableFloatState.getFloatValue(), ArcSplineKt.tween$default(400, 0, null, 6), "", gapComposer2, 3120, 20);
            Modifier modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(SizeKt.fillMaxWidth(modifier3, 1.0f), 12.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 14);
            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
            Modifier modifierWindowInsetsPadding = OffsetKt.windowInsetsPadding(modifierM139paddingqDBjuR0$default, new LimitInsets(OffsetKt.current(gapComposer2).systemBars, 15));
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Start, Alignment.Companion.Top, gapComposer2, 0);
            int iHashCode = Long.hashCode(gapComposer2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer2, modifierWindowInsetsPadding);
            ComposeUiNode.Companion.getClass();
            gapComposer2.startReusableNode();
            boolean z = gapComposer2.inserting;
            Modifier modifier4 = modifier3;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z) {
                gapComposer2.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer2.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer2, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer2, numValueOf, updater$$ExternalSyntheticLambda03);
            Stack.m389reconcileimpl(gapComposer2);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer2, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer2.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState = (MutableState) objRememberedValue2;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer2, 0);
            int iHashCode2 = Long.hashCode(gapComposer2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer2, companion);
            gapComposer2.startReusableNode();
            if (gapComposer2.inserting) {
                gapComposer2.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer2.useNode();
            }
            Stack.m390setimpl(gapComposer2, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer2, updater$$ExternalSyntheticLambda03, gapComposer2);
            Stack.m390setimpl(gapComposer2, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
            RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_4 = UiStyleKt.isGlassStyle(gapComposer2) ? RoundedCornerShapeKt.CircleShape : RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f);
            BorderStroke borderStrokeM38BorderStrokecXLIe8U = UiStyleKt.isGlassStyle(gapComposer2) ? ImageKt.m38BorderStrokecXLIe8U(ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.35f, Color.m483getColorSpaceimpl(-4294967296L)), 1.0f) : null;
            PaddingValuesImpl paddingValuesImpl = AssistChipDefaults.ContentPadding;
            if (UiStyleKt.isGlassStyle(gapComposer2)) {
                gapComposer2.startReplaceGroup(-1703539033);
                jGlassFill = GlassComponentsKt.glassFill(false, gapComposer2, 1);
                gapComposer2.end(false);
            } else {
                gapComposer2.startReplaceGroup(-1703538486);
                gapComposer2.end(false);
                jGlassFill = j3;
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            long j6 = jGlassFill;
            long j7 = ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.onSurface;
            Rgb rgb = ColorSpaces.Unspecified;
            long jColor = ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb);
            long jColor2 = ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb);
            long jColor3 = ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb);
            long jColor4 = ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb);
            long jColor5 = ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb);
            long jColor6 = ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb);
            ColorScheme colorScheme = ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme;
            ChipColors chipColors = colorScheme.defaultAssistChipColorsCached;
            if (chipColors == null) {
                long jM284fromToken_Htp75A = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                long jM284fromToken_Htp75A2 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 25);
                long jM284fromToken_Htp75A3 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 25);
                gapComposer = gapComposer2;
                long jM284fromToken_Htp75A4 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                long jColor7 = ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A4), Color.m484getGreenimpl(jM284fromToken_Htp75A4), Color.m482getBlueimpl(jM284fromToken_Htp75A4), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A4));
                long jM284fromToken_Htp75A5 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                long jColor8 = ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A5), Color.m484getGreenimpl(jM284fromToken_Htp75A5), Color.m482getBlueimpl(jM284fromToken_Htp75A5), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A5));
                long jM284fromToken_Htp75A6 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                chipColors = new ChipColors(0L, jM284fromToken_Htp75A, jM284fromToken_Htp75A2, jM284fromToken_Htp75A3, 0L, jColor7, jColor8, ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A6), Color.m484getGreenimpl(jM284fromToken_Htp75A6), Color.m482getBlueimpl(jM284fromToken_Htp75A6), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A6)));
                colorScheme.defaultAssistChipColorsCached = chipColors;
            } else {
                gapComposer = gapComposer2;
            }
            if (j6 != 16) {
                j5 = j6;
                j4 = 16;
            } else {
                j4 = 16;
                j5 = chipColors.containerColor;
            }
            if (j7 == j4) {
                j7 = chipColors.labelColor;
            }
            ChipColors chipColors2 = new ChipColors(j5, j7, jColor != j4 ? jColor : chipColors.leadingIconContentColor, jColor2 != j4 ? jColor2 : chipColors.trailingIconContentColor, jColor3 != j4 ? jColor3 : chipColors.disabledContainerColor, jColor4 != j4 ? jColor4 : chipColors.disabledLabelColor, jColor5 != j4 ? jColor5 : chipColors.disabledLeadingIconContentColor, jColor6 != j4 ? jColor6 : chipColors.disabledTrailingIconContentColor);
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = new QueueKt$$ExternalSyntheticLambda7(mutableState, parcelableSnapshotMutableFloatState, (byte) 2);
                gapComposer.updateRememberedValue(objRememberedValue3);
            }
            GapComposer gapComposer3 = gapComposer;
            ChipKt.AssistChip((Function0) objRememberedValue3, Expect_jvmKt.rememberComposableLambda(468615929, new MainActivity$$ExternalSyntheticLambda0((byte) 7, optionStats), gapComposer), null, false, Expect_jvmKt.rememberComposableLambda(1565696373, new ListItemKt$$ExternalSyntheticLambda11(animateAsStateAnimateFloatAsState, (byte) 1), gapComposer), roundedCornerShapeM185RoundedCornerShape0680j_4, chipColors2, null, borderStrokeM38BorderStrokecXLIe8U, null, null, gapComposer3, 196662);
            gapComposer2 = gapComposer3;
            boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
            EnterTransitionImpl enterTransitionImplPlus = EnterExitTransitionKt.expandIn$default().plus(EnterExitTransitionKt.fadeIn$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3));
            Map map = VisibilityThresholdsKt.VisibilityThresholdMap;
            function13 = function1;
            CrossfadeKt.AnimatedVisibility(ColumnScopeInstance.INSTANCE, zBooleanValue, null, enterTransitionImplPlus, EnterExitTransitionKt.shrinkOut(ArcSplineKt.spring$default(CropImageView.DEFAULT_ASPECT_RATIO, 400.0f, new IntSize(4294967297L), 1), Alignment.Companion.BottomEnd, new SystemBarStyle$Companion$$ExternalSyntheticLambda0((byte) 20)).plus(EnterExitTransitionKt.fadeOut$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3)), null, Expect_jvmKt.rememberComposableLambda(-824231132, new ChipsRowKt$$ExternalSyntheticLambda7(mutableState, parcelableSnapshotMutableFloatState, list2, function13), gapComposer2), gapComposer2, 1600518, 18);
            gapComposer2.end(true);
            Object objRememberedValue4 = gapComposer2.rememberedValue();
            if (objRememberedValue4 == neverEqualPolicy) {
                objRememberedValue4 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 5);
                gapComposer2.updateRememberedValue(objRememberedValue4);
            }
            final long j8 = j3;
            CrossfadeKt.AnimatedContent(optionStats, null, (Function1) objRememberedValue4, null, "", null, Expect_jvmKt.rememberComposableLambda(1112441677, new Function4() { // from class: com.metrolist.music.ui.component.ChipsRowKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Composer composer2 = (Composer) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((AnimatedContentScopeImpl) obj).getClass();
                    ((OptionStats) obj2).getClass();
                    GapComposer gapComposer4 = (GapComposer) composer2;
                    if (gapComposer4.shouldExecute(iIntValue & 1, (iIntValue & 129) != 128)) {
                        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                        Modifier modifierScroll$default = ImageKt.scroll$default(SizeKt.fillMaxWidth(companion2, 1.0f), ImageKt.rememberScrollState(gapComposer4), false);
                        WeakHashMap weakHashMap2 = WindowInsetsHolder.viewMap;
                        Modifier modifierWindowInsetsPadding2 = OffsetKt.windowInsetsPadding(modifierScroll$default, new LimitInsets(OffsetKt.current(gapComposer4).systemBars, 15));
                        RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(OffsetKt.Start, Alignment.Companion.Top, gapComposer4, 0);
                        int iHashCode3 = Long.hashCode(gapComposer4.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer4.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer4, modifierWindowInsetsPadding2);
                        ComposeUiNode.Companion.getClass();
                        gapComposer4.startReusableNode();
                        if (gapComposer4.inserting) {
                            gapComposer4.createNode(LayoutNode.Constructor);
                        } else {
                            gapComposer4.useNode();
                        }
                        Stack.m390setimpl(gapComposer4, rowMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                        Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        Stack.m390setimpl(gapComposer4, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.SetCompositeKeyHash);
                        Stack.m389reconcileimpl(gapComposer4);
                        Stack.m390setimpl(gapComposer4, modifierMaterializeModifier3, ComposeUiNode.Companion.SetModifier);
                        gapComposer4.startReplaceGroup(1845514212);
                        for (Pair pair : list) {
                            Object obj5 = pair.first;
                            String str = (String) pair.second;
                            OffsetKt.Spacer(gapComposer4, SizeKt.m155width3ABfNKs(companion2, 8.0f));
                            boolean zEquals = num.equals(obj5);
                            Function1 function14 = function12;
                            boolean zChanged = gapComposer4.changed(function14) | gapComposer4.changedInstance(obj5);
                            Object objRememberedValue5 = gapComposer4.rememberedValue();
                            if (zChanged || objRememberedValue5 == Composer.Companion.Empty) {
                                objRememberedValue5 = new ChipsRowKt$$ExternalSyntheticLambda2(function14, obj5, (byte) 1);
                                gapComposer4.updateRememberedValue(objRememberedValue5);
                            }
                            DialogKt.m1457AnimatedFilterChipFNF3uiM(0, j8, gapComposer4, str, (Function0) objRememberedValue5, zEquals);
                        }
                        gapComposer4.end(false);
                        gapComposer4.end(true);
                    } else {
                        gapComposer4.skipToGroupEnd();
                    }
                    return Unit.INSTANCE;
                }
            }, gapComposer2), gapComposer2, ((i2 >> 6) & 14) | 1597824, 42);
            gapComposer2.end(true);
            j2 = j8;
            modifier2 = modifier4;
        } else {
            gapComposer2.skipToGroupEnd();
            modifier2 = modifier;
            j2 = j;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer2.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(list, list2, optionStats, function13, num, function12, modifier2, j2, i) { // from class: com.metrolist.music.ui.component.ChipsRowKt$$ExternalSyntheticLambda10
                public final /* synthetic */ List f$0;
                public final /* synthetic */ List f$1;
                public final /* synthetic */ OptionStats f$2;
                public final /* synthetic */ Function1 f$3;
                public final /* synthetic */ Integer f$4;
                public final /* synthetic */ Function1 f$5;
                public final /* synthetic */ Modifier f$6;
                public final /* synthetic */ long f$7;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(1);
                    DialogKt.m1462ChoiceChipsRow88mDfTA(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: CircularProgressIndicator-IyT6zlY, reason: not valid java name */
    public static final void m1463CircularProgressIndicatorIyT6zlY(Function0 function0, Modifier modifier, long j, float f, long j2, int i, float f2, Composer composer, int i2) {
        int i3;
        GapComposer gapComposer;
        int i4;
        float f3;
        int i5;
        float f4;
        int i6;
        long j3;
        long j4;
        int i7;
        long j5;
        function0.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1151554702);
        if ((i2 & 6) == 0) {
            i3 = (gapComposer2.changedInstance(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= gapComposer2.changed(modifier) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= gapComposer2.changed(j) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= gapComposer2.changed(f) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= gapComposer2.changed(j2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= 65536;
        }
        int i8 = i3 | 1572864;
        if (gapComposer2.shouldExecute(i8 & 1, (599187 & i8) != 599186)) {
            gapComposer2.startDefaults();
            if ((i2 & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                i5 = i8 & (-458753);
                f4 = 4.0f;
                i6 = 1;
            } else {
                gapComposer2.skipToGroupEnd();
                i5 = i8 & (-458753);
                i6 = i;
                f4 = f2;
            }
            gapComposer2.endDefaults();
            gapComposer2.startReplaceGroup(-1457480514);
            if (j != 16) {
                j3 = 16;
                j4 = j;
            } else {
                j3 = 16;
                j4 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
            }
            gapComposer2.end(false);
            gapComposer2.startReplaceGroup(-1457476763);
            if (j2 != j3) {
                i7 = i5;
                j5 = j2;
            } else {
                i7 = i5;
                j5 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.outlineVariant;
            }
            gapComposer2.end(false);
            gapComposer = gapComposer2;
            ProgressIndicatorKt.m308CircularProgressIndicatorIyT6zlY(function0, modifier, j4, f, j5, i6, f4, gapComposer, i7 & 4136062);
            i4 = i6;
            f3 = f4;
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
            i4 = i;
            f3 = f2;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ProgressIndicatorKt$$ExternalSyntheticLambda13(function0, modifier, j, f, j2, i4, f3, i2, (byte) 1);
        }
    }

    /* renamed from: CircularProgressIndicator-LxG7B9w, reason: not valid java name */
    public static final void m1464CircularProgressIndicatorLxG7B9w(float f, int i, final int i2, final int i3, long j, long j2, Composer composer, Modifier modifier) {
        Modifier modifier2;
        int i4;
        long jColor;
        int i5;
        final float f2;
        final int i6;
        final long j3;
        final Modifier modifier3;
        final long j4;
        Modifier modifier4;
        float f3;
        long jColor2;
        long j5;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1785317538);
        int i7 = i3 & 1;
        if (i7 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = i2 | (gapComposer.changed(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        int i8 = i3 & 2;
        if (i8 != 0) {
            i5 = i4 | 48;
            jColor = j;
        } else {
            jColor = j;
            i5 = i4 | (gapComposer.changed(jColor) ? 32 : 16);
        }
        int i9 = 1;
        if (gapComposer.shouldExecute(i5 & 1, (i5 & 19) != 18)) {
            gapComposer.startDefaults();
            if ((i2 & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                Modifier modifier5 = i7 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                if (i8 != 0) {
                    jColor = ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, ColorSpaces.Unspecified);
                }
                modifier4 = modifier5;
                f3 = (i3 & 4) != 0 ? 4.0f : f;
                jColor2 = (i3 & 8) != 0 ? ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, ColorSpaces.Unspecified) : j2;
            } else {
                gapComposer.skipToGroupEnd();
                f3 = f;
                i9 = i;
                jColor2 = j2;
                modifier4 = modifier2;
            }
            long j6 = jColor;
            gapComposer.endDefaults();
            gapComposer.startReplaceGroup(1998210738);
            long j7 = j6 != 16 ? j6 : ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
            gapComposer.end(false);
            if (ULong.m1869equalsimpl0(j6, ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, ColorSpaces.Unspecified))) {
                gapComposer.startReplaceGroup(1998214571);
                j5 = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.onSurface;
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(1998215047);
                gapComposer.end(false);
                j5 = j6;
            }
            m1458AuralysLoaderRIQooxk(SizeKt.m151size3ABfNKs(modifier4, 40.0f), j7, j5, gapComposer, 0, 0);
            f2 = f3;
            i6 = i9;
            j4 = j6;
            j3 = jColor2;
            modifier3 = modifier4;
        } else {
            gapComposer.skipToGroupEnd();
            f2 = f;
            i6 = i;
            j3 = j2;
            modifier3 = modifier2;
            j4 = jColor;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.AuralysBrandKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(i2 | 1);
                    float f4 = f2;
                    boolean z = i6;
                    byte b = i3;
                    long j8 = j4;
                    long j9 = j3;
                    DialogKt.m1464CircularProgressIndicatorLxG7B9w(f4, z ? 1 : 0, iUpdateChangedFlags, b, j8, j9, (Composer) obj, modifier3);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: ContainedLoadingIndicator-eopBjH0, reason: not valid java name */
    public static final void m1465ContainedLoadingIndicatoreopBjH0(Modifier modifier, long j, long j2, Shape shape, Composer composer, int i) {
        Modifier modifier2;
        long j3;
        long j4;
        Shape shape2;
        long jColor;
        Shape shape3;
        Modifier modifier3;
        long j5;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1185905300);
        int i2 = i | 1462;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 1171) != 1170)) {
            gapComposer.startDefaults();
            int i3 = i & 1;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            if (i3 == 0 || gapComposer.getDefaultsInvalid()) {
                Rgb rgb = ColorSpaces.Unspecified;
                jColor = ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb);
                long jColor2 = ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb);
                shape3 = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).shapes.large;
                modifier3 = companion;
                j5 = jColor2;
            } else {
                gapComposer.skipToGroupEnd();
                modifier3 = modifier;
                jColor = j;
                j5 = j2;
                shape3 = shape;
            }
            gapComposer.endDefaults();
            Modifier modifierM151size3ABfNKs = SizeKt.m151size3ABfNKs(modifier3, 56.0f);
            gapComposer.startReplaceGroup(1488669837);
            long j6 = jColor != 16 ? jColor : ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainer;
            gapComposer.end(false);
            Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(modifierM151size3ABfNKs, j6, shape3);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM39backgroundbw27NRU);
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
            Modifier modifierM151size3ABfNKs2 = SizeKt.m151size3ABfNKs(companion, 36.0f);
            gapComposer.startReplaceGroup(2096371274);
            long j7 = j5 != 16 ? j5 : ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
            gapComposer.end(false);
            m1458AuralysLoaderRIQooxk(modifierM151size3ABfNKs2, j7, 0L, gapComposer, 6, 4);
            gapComposer.end(true);
            shape2 = shape3;
            j3 = jColor;
            modifier2 = modifier3;
            j4 = j5;
        } else {
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
            j3 = j;
            j4 = j2;
            shape2 = shape;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MiniPlayerKt$$ExternalSyntheticLambda25(modifier2, j3, j4, shape2, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CreatePlaylistDialog(Function0 function0, String str, boolean z, Function1 function1, Composer composer, int i, int i2) {
        int i3;
        String str2;
        int i4;
        boolean z2;
        int i5;
        Function1 function12;
        GapComposer gapComposer;
        String str3;
        boolean z3;
        Function1 function13;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Context context;
        Function1 function14;
        function0.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1781977434);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                str2 = str;
                i3 |= gapComposer2.changed(str2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    z2 = z;
                    i3 |= gapComposer2.changed(z2) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 == 0) {
                    if ((i & 3072) == 0) {
                        function12 = function1;
                        i3 |= gapComposer2.changedInstance(function12) ? 2048 : 1024;
                    }
                    if (gapComposer2.shouldExecute(i3 & 1, (i3 & 1171) == 1170)) {
                        gapComposer = gapComposer2;
                        gapComposer.skipToGroupEnd();
                        str3 = str2;
                        z3 = z2;
                        function13 = function12;
                    } else {
                        if (i6 != 0) {
                            str2 = null;
                        }
                        boolean z4 = i4 != 0 ? true : z2;
                        Function1 function15 = i5 != 0 ? null : function12;
                        SyncUtils syncUtils = (SyncUtils) gapComposer2.consume(MainActivityKt.LocalSyncUtils);
                        Object objRememberedValue = gapComposer2.rememberedValue();
                        Object obj = Composer.Companion.Empty;
                        if (objRememberedValue == obj) {
                            objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer2);
                            gapComposer2.updateRememberedValue(objRememberedValue);
                        }
                        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
                        Object objRememberedValue2 = gapComposer2.rememberedValue();
                        if (objRememberedValue2 == obj) {
                            objRememberedValue2 = Stack.mutableStateOf$default(Boolean.FALSE);
                            gapComposer2.updateRememberedValue(objRememberedValue2);
                        }
                        MutableState mutableState = (MutableState) objRememberedValue2;
                        Context context2 = (Context) gapComposer2.consume(AndroidCompositionLocals_androidKt.LocalContext);
                        boolean z5 = ((String) UtilsKt.rememberPreference(PreferenceKeysKt.InnerTubeCookieKey, "", gapComposer2, 48).$state.getValue()).length() > 0;
                        String strStringResource = MathKt.stringResource(R.string.not_logged_in_youtube, gapComposer2);
                        String strStringResource2 = MathKt.stringResource(R.string.sync_disabled, gapComposer2);
                        String strStringResource3 = MathKt.stringResource(R.string.playlist_created_locally, gapComposer2);
                        boolean z6 = z5;
                        TextFieldValue textFieldValue = new TextFieldValue(6, 0L, str2 != null ? str2 : "");
                        boolean zChangedInstance = gapComposer2.changedInstance(syncUtils) | gapComposer2.changedInstance(context2) | gapComposer2.changed(strStringResource3) | ((i3 & 7168) == 2048);
                        Object objRememberedValue3 = gapComposer2.rememberedValue();
                        if (zChangedInstance || objRememberedValue3 == obj) {
                            objRememberedValue3 = new AlbumMenuKt$$ExternalSyntheticLambda40(syncUtils, mutableState, context2, strStringResource3, function15);
                            context = context2;
                            function14 = function15;
                            gapComposer2.updateRememberedValue(objRememberedValue3);
                        } else {
                            context = context2;
                            function14 = function15;
                        }
                        z3 = z4;
                        gapComposer = gapComposer2;
                        m1470TextFieldDialog5RwOfIE(null, f12lambda$1173103151, f25lambda$1875698990, textFieldValue, false, false, 0, null, 0, (Function1) objRememberedValue3, null, null, null, function0, false, Expect_jvmKt.rememberComposableLambda(-327759315, new IconButtonKt$$ExternalSyntheticLambda5(z4, coroutineScope, context, z6, strStringResource, strStringResource2, mutableState), gapComposer2), gapComposer, 432, ((i3 << 12) & 57344) | 1572864, 48113);
                        str3 = str2;
                        function13 = function14;
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                        recomposeScopeImplEndRestartGroup.block = new ItemsKt$$ExternalSyntheticLambda25(function0, str3, z3, function13, i, i2);
                        return;
                    }
                    return;
                }
                i3 |= 3072;
                function12 = function1;
                if (gapComposer2.shouldExecute(i3 & 1, (i3 & 1171) == 1170)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            z2 = z;
            i5 = i2 & 8;
            if (i5 == 0) {
            }
            function12 = function1;
            if (gapComposer2.shouldExecute(i3 & 1, (i3 & 1171) == 1170)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        str2 = str;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = z;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        function12 = function1;
        if (gapComposer2.shouldExecute(i3 & 1, (i3 & 1171) == 1170)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DefaultDialog(Function0 function0, Modifier modifier, Function2 function2, Function2 function22, Function3 function3, Alignment.Horizontal horizontal, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Function2 function23;
        int i5;
        Function2 function24;
        int i6;
        Function3 function32;
        int i7;
        Alignment.Horizontal horizontal2;
        ComposableLambdaImpl composableLambdaImpl2;
        int i8;
        Modifier modifier3;
        Function2 function25;
        Function2 function26;
        Function3 function33;
        Alignment.Horizontal horizontal3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        function0.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1942361696);
        if ((i & 6) == 0) {
            i3 = (gapComposer.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= gapComposer.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    function23 = function2;
                    i3 |= gapComposer.changedInstance(function23) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        function24 = function22;
                        i3 |= gapComposer.changedInstance(function24) ? 2048 : 1024;
                    }
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else {
                        if ((i & 24576) == 0) {
                            function32 = function3;
                            i3 |= gapComposer.changedInstance(function32) ? 16384 : 8192;
                        }
                        i7 = i2 & 32;
                        if (i7 == 0) {
                            if ((196608 & i) == 0) {
                                horizontal2 = horizontal;
                                i3 |= gapComposer.changed(horizontal2) ? 131072 : 65536;
                            }
                            if ((1572864 & i) != 0) {
                                composableLambdaImpl2 = composableLambdaImpl;
                                i3 |= gapComposer.changedInstance(composableLambdaImpl2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                            } else {
                                composableLambdaImpl2 = composableLambdaImpl;
                            }
                            i8 = i3;
                            if (gapComposer.shouldExecute(i8 & 1, (599187 & i3) == 599186)) {
                                gapComposer.skipToGroupEnd();
                                modifier3 = modifier2;
                                function25 = function23;
                                function26 = function24;
                                function33 = function32;
                                horizontal3 = horizontal2;
                            } else {
                                Modifier modifier4 = i9 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                                Function2 function27 = i4 != 0 ? null : function23;
                                Function2 function28 = i5 != 0 ? null : function24;
                                Function3 function34 = i6 != 0 ? null : function32;
                                Alignment.Horizontal horizontal4 = i7 != 0 ? Alignment.Companion.CenterHorizontally : horizontal2;
                                AndroidDialog_androidKt.Dialog(function0, new DialogProperties(3), Expect_jvmKt.rememberComposableLambda(-472271511, new DialogKt$$ExternalSyntheticLambda7(modifier4, horizontal4, function27, function28, composableLambdaImpl2, function34, (byte) 0), gapComposer), gapComposer, (i8 & 14) | 432);
                                modifier3 = modifier4;
                                horizontal3 = horizontal4;
                                function25 = function27;
                                function26 = function28;
                                function33 = function34;
                            }
                            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                            if (recomposeScopeImplEndRestartGroup == null) {
                                recomposeScopeImplEndRestartGroup.block = new DialogKt$$ExternalSyntheticLambda6(function0, modifier3, function25, function26, function33, horizontal3, composableLambdaImpl, i, i2);
                                return;
                            }
                            return;
                        }
                        i3 |= 196608;
                        horizontal2 = horizontal;
                        if ((1572864 & i) != 0) {
                        }
                        i8 = i3;
                        if (gapComposer.shouldExecute(i8 & 1, (599187 & i3) == 599186)) {
                        }
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup == null) {
                        }
                    }
                    function32 = function3;
                    i7 = i2 & 32;
                    if (i7 == 0) {
                    }
                    horizontal2 = horizontal;
                    if ((1572864 & i) != 0) {
                    }
                    i8 = i3;
                    if (gapComposer.shouldExecute(i8 & 1, (599187 & i3) == 599186)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                    }
                }
                function24 = function22;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                function32 = function3;
                i7 = i2 & 32;
                if (i7 == 0) {
                }
                horizontal2 = horizontal;
                if ((1572864 & i) != 0) {
                }
                i8 = i3;
                if (gapComposer.shouldExecute(i8 & 1, (599187 & i3) == 599186)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            function23 = function2;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            function24 = function22;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            function32 = function3;
            i7 = i2 & 32;
            if (i7 == 0) {
            }
            horizontal2 = horizontal;
            if ((1572864 & i) != 0) {
            }
            i8 = i3;
            if (gapComposer.shouldExecute(i8 & 1, (599187 & i3) == 599186)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function23 = function2;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        function24 = function22;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        function32 = function3;
        i7 = i2 & 32;
        if (i7 == 0) {
        }
        horizontal2 = horizontal;
        if ((1572864 & i) != 0) {
        }
        i8 = i3;
        if (gapComposer.shouldExecute(i8 & 1, (599187 & i3) == 599186)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    public static final void DraggableLyricsProviderList(List list, Function1 function1, Modifier modifier, Composer composer, int i) {
        List list2;
        ReorderableLazyListState reorderableLazyListState;
        list.getClass();
        function1.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(731019412);
        int i2 = i | (gapComposer.changedInstance(function1) ? 32 : 16) | (gapComposer.changed(modifier) ? 256 : 128);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(gapComposer);
            Object objRememberedValue = gapComposer.rememberedValue();
            Object obj = Composer.Companion.Empty;
            if (objRememberedValue == obj) {
                objRememberedValue = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = gapComposer.rememberedValue();
            Continuation continuation = null;
            if (objRememberedValue2 == obj) {
                objRememberedValue2 = new QueueKt$Queue$5$reorderableState$1$1(list, mutableState, continuation, (byte) 2);
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            ReorderableLazyListState reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M = CharsKt.m1880rememberReorderableLazyListStateTN_CM5M(lazyListStateRememberLazyListState, null, (Function4) objRememberedValue2, gapComposer, 14);
            Boolean boolValueOf = Boolean.valueOf(reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M.isAnyItemDragging());
            boolean zChanged = gapComposer.changed(reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M) | ((i2 & 112) == 32);
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue3 == obj) {
                reorderableLazyListState = reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M;
                Object queueKt$Queue$5$1$1 = new QueueKt$Queue$5$1$1(reorderableLazyListState, function1, list, mutableState, (Continuation) null);
                list2 = list;
                gapComposer.updateRememberedValue(queueKt$Queue$5$1$1);
                objRememberedValue3 = queueKt$Queue$5$1$1;
            } else {
                reorderableLazyListState = reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M;
                list2 = list;
            }
            Stack.LaunchedEffect(gapComposer, boolValueOf, (Function2) objRememberedValue3);
            boolean zChanged2 = gapComposer.changed(reorderableLazyListState);
            Object objRememberedValue4 = gapComposer.rememberedValue();
            if (zChanged2 || objRememberedValue4 == obj) {
                objRememberedValue4 = new QuickJs$$ExternalSyntheticLambda1(list2, reorderableLazyListState, (byte) 26);
                gapComposer.updateRememberedValue(objRememberedValue4);
            }
            IntMath.LazyColumn(modifier, lazyListStateRememberLazyListState, null, null, null, null, false, null, (Function1) objRememberedValue4, gapComposer, (i2 >> 6) & 14, 508);
        } else {
            list2 = list;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda9((byte) 16, i, list2, function1, modifier);
        }
    }

    /* renamed from: DraggableScrollbar-tao0HgU, reason: not valid java name */
    public static final void m1466DraggableScrollbartao0HgU(final LazyListState lazyListState, final Modifier modifier, long j, long j2, float f, float f2, float f3, float f4, int i, int i2, final int i3, Composer composer, final int i4) {
        GapComposer gapComposer;
        final long j3;
        final long j4;
        final float f5;
        final float f6;
        final float f7;
        final float f8;
        final int i5;
        final int i6;
        float f9;
        int i7;
        final int i8;
        boolean z;
        float f10;
        float f11;
        long jColor;
        long j5;
        boolean z2;
        float f12;
        int i9;
        float f13;
        float f14;
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState;
        final int i10;
        final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState;
        Modifier modifier2;
        final float f15;
        final MutableState mutableState;
        LazyListState lazyListState2;
        lazyListState.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(448081265);
        int i11 = i4 | (gapComposer2.changed(lazyListState) ? 4 : 2) | (gapComposer2.changed(modifier) ? 32 : 16) | 920347776;
        if (gapComposer2.shouldExecute(i11 & 1, (306783379 & i11) != 306783378)) {
            gapComposer2.startDefaults();
            if ((i4 & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                long j6 = ((Color) gapComposer2.consume(ContentColorKt.LocalContentColor)).value;
                f9 = 24.0f;
                i7 = i11 & (-8065);
                i8 = 15;
                z = false;
                f10 = 72.0f;
                f11 = 4.0f;
                jColor = ColorKt.Color(Color.m485getRedimpl(j6), Color.m484getGreenimpl(j6), Color.m482getBlueimpl(j6), 0.8f, Color.m483getColorSpaceimpl(j6));
                j5 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.secondary;
                z2 = true;
                f12 = 8.0f;
                i9 = 5;
            } else {
                gapComposer2.skipToGroupEnd();
                jColor = j;
                j5 = j2;
                f11 = f3;
                f9 = f4;
                i9 = i2;
                i7 = i11 & (-8065);
                z = false;
                z2 = true;
                f10 = f;
                f12 = f2;
                i8 = i;
            }
            gapComposer2.endDefaults();
            final Density density = (Density) gapComposer2.consume(CompositionLocalsKt.LocalDensity);
            Object objRememberedValue = gapComposer2.rememberedValue();
            Object obj = Composer.Companion.Empty;
            if (objRememberedValue == obj) {
                objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer2);
                gapComposer2.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            final long j7 = j5;
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            if (objRememberedValue2 == obj) {
                objRememberedValue2 = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer2.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            Object objRememberedValue3 = gapComposer2.rememberedValue();
            if (objRememberedValue3 == obj) {
                f13 = f10;
                f14 = f12;
                objRememberedValue3 = new ParcelableSnapshotMutableLongState(0L);
                gapComposer2.updateRememberedValue(objRememberedValue3);
            } else {
                f13 = f10;
                f14 = f12;
            }
            ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState2 = (ParcelableSnapshotMutableLongState) objRememberedValue3;
            Object objRememberedValue4 = gapComposer2.rememberedValue();
            if (objRememberedValue4 == obj) {
                objRememberedValue4 = Format$$ExternalSyntheticOutline0.m(CropImageView.DEFAULT_ASPECT_RATIO, gapComposer2);
            }
            final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = (ParcelableSnapshotMutableFloatState) objRememberedValue4;
            Object objRememberedValue5 = gapComposer2.rememberedValue();
            if (objRememberedValue5 == obj) {
                objRememberedValue5 = Format$$ExternalSyntheticOutline0.m(CropImageView.DEFAULT_ASPECT_RATIO, gapComposer2);
            }
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState3 = (ParcelableSnapshotMutableFloatState) objRememberedValue5;
            Object objRememberedValue6 = gapComposer2.rememberedValue();
            if (objRememberedValue6 == obj) {
                objRememberedValue6 = Format$$ExternalSyntheticOutline0.m(CropImageView.DEFAULT_ASPECT_RATIO, gapComposer2);
            }
            final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState4 = (ParcelableSnapshotMutableFloatState) objRememberedValue6;
            Object objRememberedValue7 = gapComposer2.rememberedValue();
            if (objRememberedValue7 == obj) {
                objRememberedValue7 = ArcSplineKt.Animatable$default(CropImageView.DEFAULT_ASPECT_RATIO);
                gapComposer2.updateRememberedValue(objRememberedValue7);
            }
            final Animatable animatable = (Animatable) objRememberedValue7;
            int i12 = i7 & 14;
            boolean z3 = i12 == 4 ? z2 : z;
            Object objRememberedValue8 = gapComposer2.rememberedValue();
            if (z3 || objRememberedValue8 == obj) {
                objRememberedValue8 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new LazyListKt$$ExternalSyntheticLambda0(lazyListState, (byte) 2));
                gapComposer2.updateRememberedValue(objRememberedValue8);
            }
            final State state = (State) objRememberedValue8;
            Object objRememberedValue9 = gapComposer2.rememberedValue();
            if (objRememberedValue9 == obj) {
                parcelableSnapshotMutableLongState = parcelableSnapshotMutableLongState2;
                i10 = i3;
                objRememberedValue9 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new Function0() { // from class: com.metrolist.music.ui.component.DraggableScrollBarOverlayKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        LazyListMeasureResult layoutInfo = lazyListState.getLayoutInfo();
                        int i13 = layoutInfo.totalItemsCount;
                        int size = layoutInfo.visibleItemsInfo.size();
                        int i14 = i13 - i10;
                        return Boolean.valueOf(i14 > i8 && i14 > size);
                    }
                });
                gapComposer2.updateRememberedValue(objRememberedValue9);
            } else {
                parcelableSnapshotMutableLongState = parcelableSnapshotMutableLongState2;
                i10 = i3;
            }
            if (!((Boolean) ((State) objRememberedValue9).getValue()).booleanValue()) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer2.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final long j8 = jColor;
                    final float f16 = f11;
                    final int i13 = i8;
                    final float f17 = f9;
                    final byte b = 0;
                    final float f18 = f13;
                    final float f19 = f14;
                    final int i14 = i9;
                    final int i15 = i10;
                    recomposeScopeImplEndRestartGroup.block = new Function2(lazyListState, modifier, j8, j7, f18, f19, f16, f17, i13, i14, i15, i4, b) { // from class: com.metrolist.music.ui.component.DraggableScrollBarOverlayKt$$ExternalSyntheticLambda2
                        public final /* synthetic */ byte $r8$classId;
                        public final /* synthetic */ LazyListState f$0;
                        public final /* synthetic */ Modifier f$1;
                        public final /* synthetic */ byte f$10;
                        public final /* synthetic */ long f$2;
                        public final /* synthetic */ long f$3;
                        public final /* synthetic */ float f$4;
                        public final /* synthetic */ float f$5;
                        public final /* synthetic */ float f$6;
                        public final /* synthetic */ float f$7;
                        public final /* synthetic */ byte f$8;
                        public final /* synthetic */ byte f$9;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.$r8$classId = b;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            byte b2 = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int iUpdateChangedFlags = Stack.updateChangedFlags(1);
                                    DialogKt.m1466DraggableScrollbartao0HgU(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, (Composer) obj2, iUpdateChangedFlags);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(1);
                                    DialogKt.m1466DraggableScrollbartao0HgU(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, (Composer) obj2, iUpdateChangedFlags2);
                                    break;
                            }
                            return unit;
                        }
                    };
                    return;
                }
                return;
            }
            final float f20 = f14;
            int i16 = i8;
            final long j9 = jColor;
            final float f21 = f11;
            final int i17 = i9;
            float f22 = f13;
            Object objRememberedValue10 = gapComposer2.rememberedValue();
            if (objRememberedValue10 == obj) {
                objRememberedValue10 = Fragment$5$$ExternalSyntheticOutline0.m(-1, gapComposer2);
            }
            final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) objRememberedValue10;
            Modifier modifierThen = SizeKt.m155width3ABfNKs(modifier, f9).then(SizeKt.FillWholeMaxHeight);
            boolean zChanged = gapComposer2.changed(density);
            if (i12 != 4) {
                z2 = z;
            }
            boolean zChangedInstance = zChanged | z2 | gapComposer2.changedInstance(coroutineScope);
            Object objRememberedValue11 = gapComposer2.rememberedValue();
            if (zChangedInstance || objRememberedValue11 == obj) {
                parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState3;
                final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState3 = parcelableSnapshotMutableLongState;
                modifier2 = modifierThen;
                f15 = f22;
                mutableState = mutableState2;
                Object obj2 = new PointerInputEventHandler() { // from class: com.metrolist.music.ui.component.DraggableScrollBarOverlayKt$DraggableScrollbar$2$1
                    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                    public final Object invoke(final PointerInputScope pointerInputScope, Continuation continuation) {
                        final Density density2 = density;
                        final MutableState mutableState3 = mutableState;
                        final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState;
                        final float f23 = f15;
                        final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState;
                        SquigglySliderKt$SquigglySlider$3$1$$ExternalSyntheticLambda0 squigglySliderKt$SquigglySlider$3$1$$ExternalSyntheticLambda0 = new SquigglySliderKt$SquigglySlider$3$1$$ExternalSyntheticLambda0(pointerInputScope, density2, mutableState3, parcelableSnapshotMutableIntState2, f23, parcelableSnapshotMutableFloatState5);
                        final byte b2 = 0;
                        final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState4 = parcelableSnapshotMutableLongState3;
                        Function0 function0 = new Function0() { // from class: com.metrolist.music.ui.component.DraggableScrollBarOverlayKt$DraggableScrollbar$2$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b3 = b2;
                                Unit unit = Unit.INSTANCE;
                                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState5 = parcelableSnapshotMutableLongState4;
                                MutableState mutableState4 = mutableState3;
                                switch (b3) {
                                    case 0:
                                        mutableState4.setValue(Boolean.FALSE);
                                        parcelableSnapshotMutableLongState5.setLongValue(0L);
                                        break;
                                    default:
                                        mutableState4.setValue(Boolean.FALSE);
                                        parcelableSnapshotMutableLongState5.setLongValue(0L);
                                        break;
                                }
                                return unit;
                            }
                        };
                        final byte b3 = 1;
                        Function0 function02 = new Function0() { // from class: com.metrolist.music.ui.component.DraggableScrollBarOverlayKt$DraggableScrollbar$2$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b32 = b3;
                                Unit unit = Unit.INSTANCE;
                                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState5 = parcelableSnapshotMutableLongState4;
                                MutableState mutableState4 = mutableState3;
                                switch (b32) {
                                    case 0:
                                        mutableState4.setValue(Boolean.FALSE);
                                        parcelableSnapshotMutableLongState5.setLongValue(0L);
                                        break;
                                    default:
                                        mutableState4.setValue(Boolean.FALSE);
                                        parcelableSnapshotMutableLongState5.setLongValue(0L);
                                        break;
                                }
                                return unit;
                            }
                        };
                        final LazyListState lazyListState3 = lazyListState;
                        final byte b4 = i3;
                        final byte b5 = i17;
                        final CoroutineScope coroutineScope2 = coroutineScope;
                        final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState6 = parcelableSnapshotMutableFloatState2;
                        Object objDetectDragGestures = ScrollableKt.detectDragGestures(pointerInputScope, squigglySliderKt$SquigglySlider$3$1$$ExternalSyntheticLambda0, function0, function02, new Function2() { // from class: com.metrolist.music.ui.component.DraggableScrollBarOverlayKt$DraggableScrollbar$2$1$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                int iMax;
                                PointerInputChange pointerInputChange = (PointerInputChange) obj3;
                                pointerInputChange.getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                float f24 = (int) (((SuspendingPointerInputModifierNodeImpl) pointerInputScope).boundsSize & 4294967295L);
                                float fMo81toPx0680j_4 = density2.mo81toPx0680j_4(f23);
                                int i18 = (int) (pointerInputChange.position & 4294967295L);
                                float fCoerceIn = UuidKt.coerceIn(Float.intBitsToFloat(i18) - (fMo81toPx0680j_4 / 2.0f), CropImageView.DEFAULT_ASPECT_RATIO, f24 - fMo81toPx0680j_4);
                                LazyListState lazyListState4 = lazyListState3;
                                LazyListMeasureResult layoutInfo = lazyListState4.getLayoutInfo();
                                int i19 = layoutInfo.totalItemsCount;
                                byte b6 = b4;
                                int i20 = i19 - b6;
                                float f25 = i20 < 20 ? 0.1f : i20 < 50 ? 0.3f : 0.7f;
                                ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState7 = parcelableSnapshotMutableFloatState5;
                                parcelableSnapshotMutableFloatState7.setFloatValue((fCoerceIn * f25) + ((1.0f - f25) * parcelableSnapshotMutableFloatState7.getFloatValue()));
                                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState5 = parcelableSnapshotMutableLongState4;
                                long longValue = jCurrentTimeMillis - parcelableSnapshotMutableLongState5.getLongValue();
                                Unit unit = Unit.INSTANCE;
                                if (longValue >= 40) {
                                    parcelableSnapshotMutableLongState5.setLongValue(jCurrentTimeMillis);
                                    List list = layoutInfo.visibleItemsInfo;
                                    if (!list.isEmpty() && (iMax = Math.max(1, i20 - list.size())) > b5) {
                                        float fCoerceIn2 = UuidKt.coerceIn(Float.intBitsToFloat(i18) / ((int) (((SuspendingPointerInputModifierNodeImpl) r4).boundsSize & 4294967295L)), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                        float f26 = i20 < 20 ? 0.15f : i20 < 50 ? 0.4f : 0.8f;
                                        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState8 = parcelableSnapshotMutableFloatState6;
                                        parcelableSnapshotMutableFloatState8.setFloatValue((fCoerceIn2 * f26) + ((1.0f - f26) * parcelableSnapshotMutableFloatState8.getFloatValue()));
                                        int iCoerceIn = UuidKt.coerceIn(((int) (parcelableSnapshotMutableFloatState8.getFloatValue() * iMax)) + b6, (int) b6, layoutInfo.totalItemsCount - 1);
                                        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState3 = parcelableSnapshotMutableIntState2;
                                        if (Math.abs(iCoerceIn - parcelableSnapshotMutableIntState3.getIntValue()) >= 1) {
                                            parcelableSnapshotMutableIntState3.setIntValue(iCoerceIn);
                                            AwaitKt.launch$default(coroutineScope2, null, null, new PagerState$scrollToPage$2(lazyListState4, iCoerceIn, null, (byte) 4), 3);
                                        }
                                    }
                                }
                                return unit;
                            }
                        }, continuation);
                        return objDetectDragGestures == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectDragGestures : Unit.INSTANCE;
                    }
                };
                density = density;
                lazyListState2 = lazyListState;
                gapComposer2.updateRememberedValue(obj2);
                objRememberedValue11 = obj2;
            } else {
                mutableState = mutableState2;
                parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState3;
                modifier2 = modifierThen;
                f15 = f22;
                lazyListState2 = lazyListState;
            }
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifier2, lazyListState2, (PointerInputEventHandler) objRememberedValue11);
            final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState;
            float f23 = f9;
            final MutableState mutableState3 = mutableState;
            final float f24 = f15;
            final LazyListState lazyListState3 = lazyListState2;
            final Density density2 = density;
            Function3 function3 = new Function3() { // from class: com.metrolist.music.ui.component.DraggableScrollBarOverlayKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    MutableState mutableState4;
                    Animatable animatable2;
                    BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = (BoxWithConstraintsScopeImpl) obj3;
                    Composer composer2 = (Composer) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    boxWithConstraintsScopeImpl.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((GapComposer) composer2).changed(boxWithConstraintsScopeImpl) ? 4 : 2;
                    }
                    GapComposer gapComposer3 = (GapComposer) composer2;
                    if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fM117getMaxHeightD9Ej5fM = boxWithConstraintsScopeImpl.m117getMaxHeightD9Ej5fM();
                        Density density3 = density2;
                        final float fMo81toPx0680j_4 = density3.mo81toPx0680j_4(fM117getMaxHeightD9Ej5fM);
                        final float fMo81toPx0680j_42 = density3.mo81toPx0680j_4(f24);
                        Object objRememberedValue12 = gapComposer3.rememberedValue();
                        final LazyListState lazyListState4 = lazyListState3;
                        final int i18 = i3;
                        Object obj6 = Composer.Companion.Empty;
                        if (objRememberedValue12 == obj6) {
                            final byte b2 = i17;
                            final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState6 = parcelableSnapshotMutableFloatState4;
                            objRememberedValue12 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new Function0() { // from class: com.metrolist.music.ui.component.DraggableScrollBarOverlayKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    float floatValue;
                                    float fCoerceIn;
                                    LazyListState lazyListState5 = lazyListState4;
                                    LazyListMeasureResult layoutInfo = lazyListState5.getLayoutInfo();
                                    List list = layoutInfo.visibleItemsInfo;
                                    boolean zIsEmpty = list.isEmpty();
                                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState7 = parcelableSnapshotMutableFloatState6;
                                    if (zIsEmpty) {
                                        fCoerceIn = parcelableSnapshotMutableFloatState7.getFloatValue();
                                    } else {
                                        int i19 = layoutInfo.totalItemsCount;
                                        byte b3 = i18;
                                        int i20 = i19 - b3;
                                        int iMax = Math.max(1, i20 - list.size());
                                        if (iMax <= b2) {
                                            fCoerceIn = parcelableSnapshotMutableFloatState7.getFloatValue();
                                        } else {
                                            int firstVisibleItemIndex = lazyListState5.getFirstVisibleItemIndex() - b3;
                                            if (firstVisibleItemIndex < 0) {
                                                firstVisibleItemIndex = 0;
                                            }
                                            float f25 = fMo81toPx0680j_4;
                                            float f26 = fMo81toPx0680j_42;
                                            if (i20 < 30) {
                                                floatValue = ((firstVisibleItemIndex / iMax) * 0.2f) + ((parcelableSnapshotMutableFloatState7.getFloatValue() / (f25 - f26)) * 0.8f);
                                            } else {
                                                floatValue = firstVisibleItemIndex / iMax;
                                            }
                                            float f27 = f25 - f26;
                                            fCoerceIn = UuidKt.coerceIn(floatValue * f27, CropImageView.DEFAULT_ASPECT_RATIO, f27);
                                            parcelableSnapshotMutableFloatState7.setFloatValue(fCoerceIn);
                                        }
                                    }
                                    return Float.valueOf(fCoerceIn);
                                }
                            });
                            gapComposer3.updateRememberedValue(objRememberedValue12);
                        }
                        State state2 = (State) objRememberedValue12;
                        Float fValueOf = Float.valueOf(((Number) state2.getValue()).floatValue());
                        MutableState mutableState5 = mutableState3;
                        Boolean bool = (Boolean) mutableState5.getValue();
                        bool.getClass();
                        State state3 = state;
                        Boolean bool2 = (Boolean) state3.getValue();
                        bool2.getClass();
                        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState7 = parcelableSnapshotMutableFloatState5;
                        Object[] objArr = {fValueOf, bool, bool2, Float.valueOf(parcelableSnapshotMutableFloatState7.getFloatValue())};
                        boolean zChanged2 = gapComposer3.changed(lazyListState4) | gapComposer3.changed(i18);
                        Animatable animatable3 = animatable;
                        boolean zChangedInstance2 = zChanged2 | gapComposer3.changedInstance(animatable3) | gapComposer3.changed(state3);
                        Object objRememberedValue13 = gapComposer3.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue13 == obj6) {
                            mutableState4 = mutableState5;
                            Object draggableScrollBarOverlayKt$DraggableScrollbar$3$1$1 = new DraggableScrollBarOverlayKt$DraggableScrollbar$3$1$1(lazyListState4, i18, animatable3, mutableState4, parcelableSnapshotMutableFloatState7, state3, state2, null);
                            animatable2 = animatable3;
                            gapComposer3.updateRememberedValue(draggableScrollBarOverlayKt$DraggableScrollbar$3$1$1);
                            objRememberedValue13 = draggableScrollBarOverlayKt$DraggableScrollbar$3$1$1;
                        } else {
                            mutableState4 = mutableState5;
                            animatable2 = animatable3;
                        }
                        Stack.LaunchedEffect(objArr, (Function2) objRememberedValue13, gapComposer3);
                        Modifier modifierAlign = boxWithConstraintsScopeImpl.align(SizeKt.m155width3ABfNKs(Modifier.Companion.$$INSTANCE, f20).then(SizeKt.FillWholeMaxHeight), Alignment.Companion.CenterEnd);
                        long j10 = j7;
                        boolean zChanged3 = gapComposer3.changed(j10);
                        long j11 = j9;
                        boolean zChanged4 = zChanged3 | gapComposer3.changed(j11);
                        float f25 = f21;
                        boolean zChanged5 = zChanged4 | gapComposer3.changed(f25) | gapComposer3.changedInstance(animatable2) | gapComposer3.changed(fMo81toPx0680j_42);
                        Object objRememberedValue14 = gapComposer3.rememberedValue();
                        if (zChanged5 || objRememberedValue14 == obj6) {
                            Object squigglySliderKt$$ExternalSyntheticLambda0 = new SquigglySliderKt$$ExternalSyntheticLambda0(j10, j11, f25, animatable2, fMo81toPx0680j_42, mutableState4);
                            gapComposer3.updateRememberedValue(squigglySliderKt$$ExternalSyntheticLambda0);
                            objRememberedValue14 = squigglySliderKt$$ExternalSyntheticLambda0;
                        }
                        ImageKt.Canvas(0, gapComposer3, modifierAlign, (Function1) objRememberedValue14);
                    } else {
                        gapComposer3.skipToGroupEnd();
                    }
                    return Unit.INSTANCE;
                }
            };
            f6 = f20;
            j4 = j7;
            j3 = j9;
            f7 = f21;
            f5 = f24;
            i6 = i17;
            gapComposer = gapComposer2;
            OffsetKt.BoxWithConstraints(modifierPointerInput, null, Expect_jvmKt.rememberComposableLambda(-1212272185, function3, gapComposer), gapComposer, 3072, 6);
            f8 = f23;
            i5 = i16;
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
            j3 = j;
            j4 = j2;
            f5 = f;
            f6 = f2;
            f7 = f3;
            f8 = f4;
            i5 = i;
            i6 = i2;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            final byte b2 = 1;
            recomposeScopeImplEndRestartGroup2.block = new Function2(lazyListState, modifier, j3, j4, f5, f6, f7, f8, i5, i6, i3, i4, b2) { // from class: com.metrolist.music.ui.component.DraggableScrollBarOverlayKt$$ExternalSyntheticLambda2
                public final /* synthetic */ byte $r8$classId;
                public final /* synthetic */ LazyListState f$0;
                public final /* synthetic */ Modifier f$1;
                public final /* synthetic */ byte f$10;
                public final /* synthetic */ long f$2;
                public final /* synthetic */ long f$3;
                public final /* synthetic */ float f$4;
                public final /* synthetic */ float f$5;
                public final /* synthetic */ float f$6;
                public final /* synthetic */ float f$7;
                public final /* synthetic */ byte f$8;
                public final /* synthetic */ byte f$9;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.$r8$classId = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj22, Object obj3) {
                    byte b22 = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    switch (b22) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iUpdateChangedFlags = Stack.updateChangedFlags(1);
                            DialogKt.m1466DraggableScrollbartao0HgU(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, (Composer) obj22, iUpdateChangedFlags);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iUpdateChangedFlags2 = Stack.updateChangedFlags(1);
                            DialogKt.m1466DraggableScrollbartao0HgU(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, (Composer) obj22, iUpdateChangedFlags2);
                            break;
                    }
                    return unit;
                }
            };
        }
    }

    /* renamed from: EditorialDivider-iJQMabo, reason: not valid java name */
    public static final void m1467EditorialDivideriJQMabo(Modifier modifier, long j, Composer composer, final int i, final int i2) {
        int i3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-2016954811);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = i | (gapComposer.changed(modifier) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i3 | 16;
        if (gapComposer.shouldExecute(i5 & 1, (i5 & 19) != 18)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                if (i4 != 0) {
                    modifier = Modifier.Companion.$$INSTANCE;
                }
                if (gapComposer.consume(UiStyleKt.LocalUiStyle) == UiStyle.GLASS) {
                    gapComposer.startReplaceGroup(-1263317736);
                    long j2 = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.outlineVariant;
                    j = ColorKt.Color(Color.m485getRedimpl(j2), Color.m484getGreenimpl(j2), Color.m482getBlueimpl(j2), 0.35f, Color.m483getColorSpaceimpl(j2));
                    gapComposer.end(false);
                } else {
                    gapComposer.startReplaceGroup(-1263315981);
                    j = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.outlineVariant;
                    gapComposer.end(false);
                }
            } else {
                gapComposer.skipToGroupEnd();
            }
            gapComposer.endDefaults();
            BoxKt.Box(ImageKt.m39backgroundbw27NRU(SizeKt.m145height3ABfNKs(SizeKt.fillMaxWidth(modifier, 1.0f), 1.0f), j, ColorKt.RectangleShape), gapComposer, 0);
        } else {
            gapComposer.skipToGroupEnd();
        }
        final Modifier modifier2 = modifier;
        final long j3 = j;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.EditorialComponentsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    DialogKt.m1467EditorialDivideriJQMabo(modifier2, j3, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void EmptyPlaceholder(final int i, final int i2, final int i3, Composer composer, Modifier modifier, final String str) {
        int i4;
        final Modifier modifier2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Modifier modifierGlassCard;
        str.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(589303227);
        if ((i2 & 6) == 0) {
            i4 = (gapComposer.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gapComposer.changed(str) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 == 0) {
            if ((i2 & 384) == 0) {
                modifier2 = modifier;
                i4 |= gapComposer.changed(modifier2) ? 256 : 128;
            }
            if (gapComposer.shouldExecute(i4 & 1, (i4 & 147) == 146)) {
                gapComposer.skipToGroupEnd();
            } else {
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Modifier modifier3 = i5 != 0 ? companion : modifier2;
                BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                FlowRowOverflow flowRowOverflow = OffsetKt.Center;
                Modifier modifierM136paddingVpY3zN4 = OffsetKt.m136paddingVpY3zN4(modifier3.then(SizeKt.FillWholeMaxSize), 32.0f, 24.0f);
                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(flowRowOverflow, horizontal, gapComposer, 54);
                int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM136paddingVpY3zN4);
                ComposeUiNode.Companion.getClass();
                gapComposer.startReusableNode();
                boolean z = gapComposer.inserting;
                TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
                if (z) {
                    gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                } else {
                    gapComposer.useNode();
                }
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
                Stack.m390setimpl(gapComposer, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
                Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda03);
                Stack.m389reconcileimpl(gapComposer);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
                Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
                BiasAlignment biasAlignment = Alignment.Companion.Center;
                if (UiStyleKt.isGlassStyle(gapComposer)) {
                    gapComposer.startReplaceGroup(329502023);
                    modifierGlassCard = GlassComponentsKt.glassCard(SizeKt.m151size3ABfNKs(companion, 88.0f), RoundedCornerShapeKt.CircleShape, gapComposer);
                    gapComposer.end(false);
                } else {
                    gapComposer.startReplaceGroup(329502905);
                    gapComposer.end(false);
                    modifierGlassCard = companion;
                }
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                Modifier modifier4 = modifier3;
                int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierGlassCard);
                gapComposer.startReusableNode();
                if (gapComposer.inserting) {
                    gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                } else {
                    gapComposer.useNode();
                }
                Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
                Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                Painter painterPainterResource = IntMath.painterResource(i, i4 & 14, gapComposer);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                ImageKt.Image(painterPainterResource, null, SizeKt.m151size3ABfNKs(companion, 40.0f), null, null, CropImageView.DEFAULT_ASPECT_RATIO, new BlendModeColorFilter(((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primary, 5), gapComposer, 440, 56);
                gapComposer.end(true);
                OffsetKt.Spacer(gapComposer, SizeKt.m145height3ABfNKs(companion, 16.0f));
                TextKt.m352TextNvy7gAk(str, null, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurface, 0L, null, null, null, 0L, new TextAlign(3), 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.titleLarge, gapComposer, (i4 >> 3) & 14, 0, 130042);
                gapComposer = gapComposer;
                gapComposer.end(true);
                modifier2 = modifier4;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.EmptyPlaceholderKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iUpdateChangedFlags = Stack.updateChangedFlags(i2 | 1);
                        DialogKt.EmptyPlaceholder(i, iUpdateChangedFlags, i3, (Composer) obj, modifier2, str);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 384;
        modifier2 = modifier;
        if (gapComposer.shouldExecute(i4 & 1, (i4 & 147) == 146)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    public static final void EnumDialog(final Function0 function0, final Function1 function1, final String str, final Object obj, final List list, final Function3 function3, Function3 function32, Composer composer, final int i, final int i2) {
        int i3;
        Function3 function33;
        int i4;
        final Function3 function34;
        Modifier modifier;
        final int i5;
        function0.getClass();
        function1.getClass();
        str.getClass();
        list.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(2135081216);
        if ((i & 6) == 0) {
            i3 = (gapComposer.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i3 | (gapComposer.changedInstance(function1) ? 32 : 16) | (gapComposer.changed(obj) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i6 |= gapComposer.changed(list) ? 16384 : 8192;
        }
        int i7 = i6 | (gapComposer.changedInstance(function3) ? 131072 : 65536);
        int i8 = i2 & 64;
        if (i8 != 0) {
            i4 = i7 | 1572864;
            function33 = function32;
        } else {
            function33 = function32;
            i4 = i7 | (gapComposer.changedInstance(function33) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        }
        if (gapComposer.shouldExecute(i4 & 1, (599059 & i4) != 599058)) {
            final Function3 function35 = i8 != 0 ? null : function33;
            boolean z = ((57344 & i4) == 16384) | ((i4 & 112) == 32) | ((i4 & 7168) == 2048) | ((458752 & i4) == 131072) | ((3670016 & i4) == 1048576);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.Empty) {
                modifier = null;
                i5 = i4;
                Function1 function12 = new Function1() { // from class: com.metrolist.music.ui.component.EnumDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj2;
                        lazyListIntervalContent.getClass();
                        final List list2 = list;
                        int size = list2.size();
                        SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3 songMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3 = new SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3(list2, (byte) 2);
                        final Function1 function13 = function1;
                        final Object obj3 = obj;
                        final Function3 function36 = function3;
                        final int i9 = i5;
                        final Function3 function37 = function35;
                        lazyListIntervalContent.items(size, null, songMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3, new ComposableLambdaImpl(true, 802480018, new Function4() { // from class: com.metrolist.music.ui.component.EnumDialogKt$EnumDialog$lambda$0$0$$inlined$items$default$4
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj4, Object obj5, Object obj6, Object obj7) {
                                int i10;
                                LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj4;
                                int iIntValue = ((Number) obj5).intValue();
                                Composer composer2 = (Composer) obj6;
                                int iIntValue2 = ((Number) obj7).intValue();
                                if ((iIntValue2 & 6) == 0) {
                                    i10 = (((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2) | iIntValue2;
                                } else {
                                    i10 = iIntValue2;
                                }
                                if ((iIntValue2 & 48) == 0) {
                                    i10 |= ((GapComposer) composer2).changed(iIntValue) ? 32 : 16;
                                }
                                GapComposer gapComposer2 = (GapComposer) composer2;
                                if (gapComposer2.shouldExecute(i10 & 1, (i10 & 147) != 146)) {
                                    Object obj8 = list2.get(iIntValue);
                                    gapComposer2.startReplaceGroup(-1767902668);
                                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                    Function1 function14 = function13;
                                    boolean zChanged = gapComposer2.changed(function14) | gapComposer2.changedInstance(obj8);
                                    Object objRememberedValue2 = gapComposer2.rememberedValue();
                                    if (zChanged || objRememberedValue2 == Composer.Companion.Empty) {
                                        objRememberedValue2 = new Http2Connection.ReaderRunnable(function14, obj8, (byte) 1);
                                        gapComposer2.updateRememberedValue(objRememberedValue2);
                                    }
                                    Modifier modifierM136paddingVpY3zN4 = OffsetKt.m136paddingVpY3zN4(ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue2, 15), 16.0f, 12.0f);
                                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Start, vertical, gapComposer2, 48);
                                    int iHashCode = Long.hashCode(gapComposer2.compositeKeyHashCode);
                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer2.currentCompositionLocalScope();
                                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM136paddingVpY3zN4);
                                    ComposeUiNode.Companion.getClass();
                                    gapComposer2.startReusableNode();
                                    boolean z2 = gapComposer2.inserting;
                                    TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
                                    if (z2) {
                                        gapComposer2.createNode(textKt$$ExternalSyntheticLambda3);
                                    } else {
                                        gapComposer2.useNode();
                                    }
                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
                                    Stack.m390setimpl(gapComposer2, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                    Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                    Stack.m390setimpl(gapComposer2, numValueOf, updater$$ExternalSyntheticLambda03);
                                    Stack.m389reconcileimpl(gapComposer2);
                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
                                    Stack.m390setimpl(gapComposer2, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
                                    ScrimKt.RadioButton(Intrinsics.areEqual(obj8, obj3), null, null, false, null, gapComposer2, 48);
                                    Modifier modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(companion, 16.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 14);
                                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer2, 0);
                                    int iHashCode2 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer2.currentCompositionLocalScope();
                                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM139paddingqDBjuR0$default);
                                    gapComposer2.startReusableNode();
                                    if (gapComposer2.inserting) {
                                        gapComposer2.createNode(textKt$$ExternalSyntheticLambda3);
                                    } else {
                                        gapComposer2.useNode();
                                    }
                                    Stack.m390setimpl(gapComposer2, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
                                    Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer2, updater$$ExternalSyntheticLambda03, gapComposer2);
                                    Stack.m390setimpl(gapComposer2, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                                    int i11 = (i9 >> 9) & 8;
                                    TextKt.m352TextNvy7gAk((String) function36.invoke(obj8, gapComposer2, Integer.valueOf(i11)), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, gapComposer2, 0, 0, 262142);
                                    GapComposer gapComposer3 = gapComposer2;
                                    Function3 function38 = function37;
                                    if (function38 != null) {
                                        gapComposer3.startReplaceGroup(-496200899);
                                        String str2 = (String) function38.invoke(obj8, gapComposer3, Integer.valueOf(i11));
                                        StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                                        TextKt.m352TextNvy7gAk(str2, null, ((MaterialTheme$Values) gapComposer3.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer3.consume(staticProvidableCompositionLocal)).typography.bodySmall, gapComposer3, 0, 0, 131066);
                                        gapComposer3 = gapComposer3;
                                        gapComposer3.end(false);
                                    } else {
                                        gapComposer3.startReplaceGroup(-495945552);
                                        gapComposer3.end(false);
                                    }
                                    Fragment$5$$ExternalSyntheticOutline0.m(gapComposer3, true, true, false);
                                } else {
                                    gapComposer2.skipToGroupEnd();
                                }
                                return Unit.INSTANCE;
                            }
                        }));
                        return Unit.INSTANCE;
                    }
                };
                gapComposer.updateRememberedValue(function12);
                objRememberedValue = function12;
            } else {
                i5 = i4;
                modifier = null;
            }
            ListDialog(function0, modifier, (Function1) objRememberedValue, gapComposer, i5 & 14);
            function34 = function35;
        } else {
            gapComposer.skipToGroupEnd();
            function34 = function33;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.EnumDialogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    DialogKt.EnumDialog(function0, function1, str, obj, list, function3, function34, (Composer) obj2, Stack.updateChangedFlags(i | 1), i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ExpandableText(final String str, List list, Modifier modifier, Composer composer, final int i, final int i2) {
        List list2;
        int i3;
        Modifier modifier2;
        final List list3;
        final Modifier modifier3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        AnnotatedString annotatedString;
        Iterator it;
        long j;
        AnnotatedString annotatedString2;
        MutableState mutableState;
        MutableState mutableState2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(789354139);
        int i4 = (gapComposer.changed(str) ? 4 : 2) | i;
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            list2 = list;
        } else {
            list2 = list;
            i3 = i4 | (gapComposer.changed(list2) ? 32 : 16);
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= gapComposer.changed(modifier2) ? 256 : 128;
            }
            if (gapComposer.shouldExecute(i3 & 1, (i3 & 1171) == 1170)) {
                gapComposer.skipToGroupEnd();
                list3 = list2;
                modifier3 = modifier2;
            } else {
                List list4 = i5 != 0 ? null : list2;
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Modifier modifier4 = i6 != 0 ? companion : modifier2;
                Object[] objArr = new Object[0];
                Object objRememberedValue = gapComposer.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                if (objRememberedValue == neverEqualPolicy) {
                    objRememberedValue = new CachedItem$$ExternalSyntheticLambda0((byte) 13);
                    gapComposer.updateRememberedValue(objRememberedValue);
                }
                MutableState mutableState3 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue, gapComposer, 48);
                Object[] objArr2 = new Object[0];
                Object objRememberedValue2 = gapComposer.rememberedValue();
                byte b = 14;
                if (objRememberedValue2 == neverEqualPolicy) {
                    objRememberedValue2 = new CachedItem$$ExternalSyntheticLambda0(b);
                    gapComposer.updateRememberedValue(objRememberedValue2);
                }
                MutableState mutableState4 = (MutableState) SaverKt.rememberSaveable(objArr2, (Function0) objRememberedValue2, gapComposer, 48);
                UriHandler uriHandler = (UriHandler) gapComposer.consume(CompositionLocalsKt.LocalUriHandler);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                long j2 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primary;
                long j3 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant;
                boolean zChanged = ((i3 & 112) == 32) | ((i3 & 14) == 4) | gapComposer.changed(j2);
                Object objRememberedValue3 = gapComposer.rememberedValue();
                if (zChanged || objRememberedValue3 == neverEqualPolicy) {
                    if (list4 == null || list4.isEmpty()) {
                        annotatedString = new AnnotatedString(str);
                    } else {
                        AnnotatedString.Builder builder = new AnnotatedString.Builder();
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            LinkSegment linkSegment = (LinkSegment) it2.next();
                            String str2 = linkSegment.url;
                            String str3 = linkSegment.text;
                            if (str2 != null) {
                                it = it2;
                                builder.pushStringAnnotation("URL", str2);
                                j = j2;
                                int iPushStyle = builder.pushStyle(new SpanStyle(j, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65534));
                                try {
                                    builder.append(str3);
                                    builder.pop(iPushStyle);
                                    builder.pop();
                                } catch (Throwable th) {
                                    builder.pop(iPushStyle);
                                    throw th;
                                }
                            } else {
                                it = it2;
                                j = j2;
                                builder.append(str3);
                            }
                            it2 = it;
                            j2 = j;
                        }
                        annotatedString = builder.toAnnotatedString();
                    }
                    objRememberedValue3 = annotatedString;
                    gapComposer.updateRememberedValue(objRememberedValue3);
                }
                AnnotatedString annotatedString3 = (AnnotatedString) objRememberedValue3;
                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer, 0);
                Modifier modifier5 = modifier4;
                int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifier5);
                ComposeUiNode.Companion.getClass();
                gapComposer.startReusableNode();
                if (gapComposer.inserting) {
                    gapComposer.createNode(LayoutNode.Constructor);
                } else {
                    gapComposer.useNode();
                }
                Stack.m390setimpl(gapComposer, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                Stack.m389reconcileimpl(gapComposer);
                Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = MaterialThemeKt._localMaterialTheme;
                TextStyle textStyleM750copyp1EtxEg$default = TextStyle.m750copyp1EtxEg$default(((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal2)).typography.bodyMedium, j3, 0L, null, null, null, null, 0L, 0L, null, null, 16777214);
                int i7 = ((Boolean) mutableState3.getValue()).booleanValue() ? Integer.MAX_VALUE : 3;
                boolean zChanged2 = gapComposer.changed(mutableState4);
                Object objRememberedValue4 = gapComposer.rememberedValue();
                if (zChanged2 || objRememberedValue4 == neverEqualPolicy) {
                    objRememberedValue4 = new TooltipKt$$ExternalSyntheticLambda5(mutableState4, (byte) 11);
                    gapComposer.updateRememberedValue(objRememberedValue4);
                }
                Function1 function1 = (Function1) objRememberedValue4;
                boolean zChanged3 = gapComposer.changed(annotatedString3) | gapComposer.changedInstance(uriHandler) | gapComposer.changed(mutableState4) | gapComposer.changed(mutableState3);
                Object objRememberedValue5 = gapComposer.rememberedValue();
                if (zChanged3 || objRememberedValue5 == neverEqualPolicy) {
                    annotatedString2 = annotatedString3;
                    mutableState = mutableState4;
                    mutableState2 = mutableState3;
                    objRememberedValue5 = new MainActivity$$ExternalSyntheticLambda59((Object) annotatedString2, (Object) uriHandler, (Object) mutableState, (Object) mutableState2, (byte) 10);
                    gapComposer.updateRememberedValue(objRememberedValue5);
                } else {
                    annotatedString2 = annotatedString3;
                    mutableState = mutableState4;
                    mutableState2 = mutableState3;
                }
                List list5 = list4;
                BasicTextKt.m188ClickableText4YKlhWE(annotatedString2, null, textStyleM750copyp1EtxEg$default, false, 2, i7, function1, (Function1) objRememberedValue5, gapComposer, 24576, 10);
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                    gapComposer.startReplaceGroup(-1895419290);
                    String strStringResource = MathKt.stringResource(((Boolean) mutableState2.getValue()).booleanValue() ? R.string.show_less : R.string.show_more, gapComposer);
                    TextStyle textStyle = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal2)).typography.labelLarge;
                    long j4 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal2)).colorScheme.primary;
                    Modifier modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(companion, CropImageView.DEFAULT_ASPECT_RATIO, 4.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 13);
                    MutableState mutableState5 = mutableState2;
                    boolean zChanged4 = gapComposer.changed(mutableState5);
                    Object objRememberedValue6 = gapComposer.rememberedValue();
                    if (zChanged4 || objRememberedValue6 == neverEqualPolicy) {
                        objRememberedValue6 = new MainActivity$$ExternalSyntheticLambda29(mutableState5, (byte) 14);
                        gapComposer.updateRememberedValue(objRememberedValue6);
                    }
                    TextKt.m352TextNvy7gAk(strStringResource, ImageKt.m46clickableoSLSa3U$default(modifierM139paddingqDBjuR0$default, false, null, (Function0) objRememberedValue6, 15), j4, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, textStyle, gapComposer, 0, 0, 131064);
                    gapComposer = gapComposer;
                    gapComposer.end(false);
                } else {
                    gapComposer.startReplaceGroup(-1895048995);
                    gapComposer.end(false);
                }
                gapComposer.end(true);
                modifier3 = modifier5;
                list3 = list5;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.ExpandableTextKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        DialogKt.ExpandableText(str, list3, modifier3, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 384;
        modifier2 = modifier;
        if (gapComposer.shouldExecute(i3 & 1, (i3 & 1171) == 1170)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    public static final void ExperimentalLyrics(kotlin.jvm.functions.Function0 r83, androidx.compose.ui.Modifier r84, boolean r85, com.metrolist.music.viewmodels.LyricsViewModel r86, androidx.compose.runtime.Composer r87, int r88) {
        /*
            Method dump skipped, instructions count: 3359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.metrolist.music.ui.component.DialogKt.ExperimentalLyrics(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, com.metrolist.music.viewmodels.LyricsViewModel, androidx.compose.runtime.Composer, int):void");
    }

    public static final List ExperimentalLyrics$lambda$28(MutableState mutableState) {
        return (List) mutableState.getValue();
    }

    public static final boolean ExperimentalLyrics$lambda$71(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    public static final boolean ExperimentalLyrics$lambda$78(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    public static final void ListDialog(Function0 function0, Modifier modifier, Function1 function1, Composer composer, int i) {
        int i2;
        function0.getClass();
        function1.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-266069010);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= gapComposer.changedInstance(function1) ? 256 : 128;
        }
        byte b = 0;
        if (gapComposer.shouldExecute(i3 & 1, (i3 & 147) != 146)) {
            AndroidDialog_androidKt.Dialog(function0, new DialogProperties(3), Expect_jvmKt.rememberComposableLambda(-1806851721, new DialogKt$$ExternalSyntheticLambda0(function1, b), gapComposer), gapComposer, (i3 & 14) | 432);
            modifier = Modifier.Companion.$$INSTANCE;
        } else {
            gapComposer.skipToGroupEnd();
        }
        Modifier modifier2 = modifier;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new TimePickerKt$$ExternalSyntheticLambda0((byte) 15, i, (Object) function0, (Object) modifier2, (Object) function1);
        }
    }

    /* renamed from: LoadingIndicator-iJQMabo, reason: not valid java name */
    public static final void m1468LoadingIndicatoriJQMabo(int i, long j, Composer composer, Modifier modifier) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(929994377);
        int i2 = (gapComposer.changed(j) ? 32 : 16) | i;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 19) != 18)) {
            gapComposer.startReplaceGroup(371402585);
            long j2 = j != 16 ? j : ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
            gapComposer.end(false);
            m1458AuralysLoaderRIQooxk(SizeKt.m151size3ABfNKs(modifier, 48.0f), j2, 0L, gapComposer, 0, 4);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new AuralysBrandKt$$ExternalSyntheticLambda6(i, j, modifier);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* renamed from: MicroLabel-FNF3uiM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1469MicroLabelFNF3uiM(final String str, Modifier modifier, long j, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        long j2;
        int i3;
        GapComposer gapComposer;
        final Modifier modifier3;
        final long j3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Modifier modifier4;
        long j4;
        str.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1491031118);
        int i4 = i | (gapComposer2.changed(str) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i4 |= gapComposer2.changed(modifier2) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                j2 = j;
                int i6 = gapComposer2.changed(j2) ? 256 : 128;
                i3 = i4 | i6;
                if (gapComposer2.shouldExecute(i3 & 1, (i3 & 147) != 146)) {
                    gapComposer2.startDefaults();
                    if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                        modifier4 = i5 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                        if ((i2 & 4) != 0) {
                            j4 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.onSurfaceVariant;
                            i3 &= -897;
                        }
                        gapComposer2.endDefaults();
                        String upperCase = str.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        gapComposer = gapComposer2;
                        TextKt.m352TextNvy7gAk(upperCase, modifier4, j4, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).typography.labelSmall, gapComposer, i3 & 1008, 24960, 110584);
                        modifier3 = modifier4;
                        j3 = j4;
                    } else {
                        gapComposer2.skipToGroupEnd();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        modifier4 = modifier2;
                    }
                    j4 = j2;
                    gapComposer2.endDefaults();
                    String upperCase2 = str.toUpperCase(Locale.ROOT);
                    upperCase2.getClass();
                    gapComposer = gapComposer2;
                    TextKt.m352TextNvy7gAk(upperCase2, modifier4, j4, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).typography.labelSmall, gapComposer, i3 & 1008, 24960, 110584);
                    modifier3 = modifier4;
                    j3 = j4;
                } else {
                    gapComposer = gapComposer2;
                    gapComposer.skipToGroupEnd();
                    modifier3 = modifier2;
                    j3 = j2;
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.EditorialComponentsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            DialogKt.m1469MicroLabelFNF3uiM(str, modifier3, j3, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            j2 = j;
            i3 = i4 | i6;
            if (gapComposer2.shouldExecute(i3 & 1, (i3 & 147) != 146)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i2 & 4) != 0) {
        }
        i3 = i4 | i6;
        if (gapComposer2.shouldExecute(i3 & 1, (i3 & 147) != 146)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0127  */
    /* renamed from: TextFieldDialog-5RwOfIE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1470TextFieldDialog5RwOfIE(Modifier modifier, final Function2 function2, final Function2 function22, TextFieldValue textFieldValue, boolean z, boolean z2, int i, Function1 function1, int i2, Function1 function12, List list, Function2 function23, Function1 function13, final Function0 function0, boolean z3, Function2 function24, Composer composer, final int i3, final int i4, final int i5) {
        TextFieldValue textFieldValue2;
        int i6;
        final boolean z4;
        int i7;
        boolean z5;
        int i8;
        int i9;
        int i10;
        Function1 function14;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        GapComposer gapComposer;
        final Modifier modifier2;
        final boolean z6;
        final Function1 function15;
        final List list2;
        final Function1 function16;
        final Function2 function25;
        final TextFieldValue textFieldValue3;
        final int i21;
        final Function1 function17;
        final int i22;
        final Function2 function26;
        final boolean z7;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        int i23;
        TextFieldValue textFieldValue4;
        boolean z8;
        Function1 function18;
        Modifier modifier3;
        final Function2 function27;
        final Function1 function19;
        final boolean z9;
        final List list3;
        final Function2 function28;
        final Function1 function110;
        final int i24;
        final int i25;
        final boolean z10;
        function0.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1293620601);
        int i26 = i3 | 6;
        int i27 = i5 & 8;
        if (i27 != 0) {
            i6 = i3 | 3078;
            textFieldValue2 = textFieldValue;
        } else {
            textFieldValue2 = textFieldValue;
            i6 = i26 | (gapComposer2.changed(textFieldValue2) ? 2048 : 1024);
        }
        int i28 = i6 | 24576;
        int i29 = i5 & 32;
        if (i29 == 0) {
            if ((i3 & 196608) == 0) {
                z4 = z;
                i28 |= gapComposer2.changed(z4) ? 131072 : 65536;
            }
            i7 = i5 & 64;
            if (i7 == 0) {
                i28 |= 1572864;
                z5 = z2;
            } else {
                z5 = z2;
                if ((i3 & 1572864) == 0) {
                    i28 |= gapComposer2.changed(z5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                }
            }
            if ((i3 & 12582912) != 0) {
                i9 = 65536;
                if ((i5 & 128) == 0) {
                    i8 = i;
                    int i30 = gapComposer2.changed(i8) ? 8388608 : 4194304;
                    i28 |= i30;
                } else {
                    i8 = i;
                }
                i28 |= i30;
            } else {
                i8 = i;
                i9 = 65536;
            }
            i10 = i5 & 256;
            if (i10 == 0) {
                i28 |= 100663296;
                function14 = function1;
            } else {
                function14 = function1;
                if ((i3 & 100663296) == 0) {
                    i28 |= gapComposer2.changedInstance(function14) ? 67108864 : 33554432;
                }
            }
            i11 = i28 | 805306368;
            i12 = i5 & 1024;
            if (i12 == 0) {
                i13 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                i13 = i4 | (gapComposer2.changedInstance(function12) ? 4 : 2);
            } else {
                i13 = i4;
            }
            i14 = i5 & 2048;
            if (i14 == 0) {
                i13 |= 48;
            } else if ((i4 & 48) == 0) {
                i13 |= (i4 & 64) == 0 ? gapComposer2.changed(list) : gapComposer2.changedInstance(list) ? 32 : 16;
            }
            int i31 = i13;
            i15 = i5 & 4096;
            if (i15 == 0) {
                i16 = i31 | 384;
            } else {
                int i32 = i31;
                if ((i4 & 384) == 0) {
                    i32 |= gapComposer2.changedInstance(function23) ? 256 : 128;
                }
                i16 = i32;
            }
            i17 = i5 & 8192;
            if (i17 == 0) {
                i18 = i16 | 3072;
            } else {
                int i33 = i16;
                if ((i4 & 3072) == 0) {
                    i18 = i33 | (gapComposer2.changedInstance(function13) ? 2048 : 1024);
                } else {
                    i18 = i33;
                }
            }
            if ((i4 & 24576) == 0) {
                i18 |= gapComposer2.changedInstance(function0) ? 16384 : 8192;
            }
            i19 = i18 | 196608;
            i20 = i5 & i9;
            if (i20 == 0) {
                i19 = i18 | 1769472;
            } else if ((i4 & 1572864) == 0) {
                i19 |= gapComposer2.changedInstance(function24) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
            if (gapComposer2.shouldExecute(i11 & 1, (i11 & 306783379) == 306783378 || (i19 & 599187) != 599186)) {
                gapComposer = gapComposer2;
                gapComposer.skipToGroupEnd();
                modifier2 = modifier;
                z6 = z2;
                function15 = function12;
                list2 = list;
                function16 = function13;
                function25 = function24;
                textFieldValue3 = textFieldValue2;
                i21 = i8;
                function17 = function14;
                i22 = i2;
                function26 = function23;
                z7 = z3;
            } else {
                gapComposer2.startDefaults();
                int i34 = i3 & 1;
                Object obj = Composer.Companion.Empty;
                if (i34 == 0 || gapComposer2.getDefaultsInvalid()) {
                    byte b = 7;
                    if (i27 != 0) {
                        i23 = i12;
                        textFieldValue4 = new TextFieldValue(7, 0L, (String) null);
                    } else {
                        i23 = i12;
                        textFieldValue4 = textFieldValue2;
                    }
                    if (i29 != 0) {
                        z4 = true;
                    }
                    z8 = i7 != 0 ? true : z2;
                    if ((i5 & 128) != 0) {
                        i11 &= -29360129;
                        i8 = z4 ? 1 : 10;
                    }
                    if (i10 != 0) {
                        Object objRememberedValue = gapComposer2.rememberedValue();
                        if (objRememberedValue == obj) {
                            objRememberedValue = new AlbumMenuKt$$ExternalSyntheticLambda13(b);
                            gapComposer2.updateRememberedValue(objRememberedValue);
                        }
                        function14 = (Function1) objRememberedValue;
                    }
                    if (i23 != 0) {
                        Object objRememberedValue2 = gapComposer2.rememberedValue();
                        if (objRememberedValue2 == obj) {
                            objRememberedValue2 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 6);
                            gapComposer2.updateRememberedValue(objRememberedValue2);
                        }
                        function18 = (Function1) objRememberedValue2;
                    } else {
                        function18 = function12;
                    }
                    List list4 = i14 != 0 ? null : list;
                    Function2 function29 = i15 != 0 ? null : function23;
                    Function1 function111 = i17 != 0 ? null : function13;
                    modifier3 = Modifier.Companion.$$INSTANCE;
                    if (i20 != 0) {
                        function19 = function18;
                        z9 = z4;
                        list3 = list4;
                        function28 = function29;
                        function110 = function111;
                        i24 = i8;
                        i25 = 1;
                        z10 = true;
                        function27 = null;
                    } else {
                        function27 = function24;
                        function19 = function18;
                        z9 = z4;
                        list3 = list4;
                        function28 = function29;
                        function110 = function111;
                        i24 = i8;
                        i25 = 1;
                        z10 = true;
                    }
                } else {
                    gapComposer2.skipToGroupEnd();
                    if ((i5 & 128) != 0) {
                        i11 &= -29360129;
                    }
                    modifier3 = modifier;
                    i25 = i2;
                    function19 = function12;
                    list3 = list;
                    function28 = function23;
                    function110 = function13;
                    z10 = z3;
                    function27 = function24;
                    z9 = z4;
                    z8 = z5;
                    textFieldValue4 = textFieldValue2;
                    i24 = i8;
                }
                gapComposer2.endDefaults();
                Object objRememberedValue3 = gapComposer2.rememberedValue();
                if (objRememberedValue3 == obj) {
                    objRememberedValue3 = Stack.mutableStateOf$default(textFieldValue4);
                    gapComposer2.updateRememberedValue(objRememberedValue3);
                }
                final MutableState mutableState = (MutableState) objRememberedValue3;
                Object objRememberedValue4 = gapComposer2.rememberedValue();
                if (objRememberedValue4 == obj) {
                    objRememberedValue4 = new FocusRequester();
                    gapComposer2.updateRememberedValue(objRememberedValue4);
                }
                final FocusRequester focusRequester = (FocusRequester) objRememberedValue4;
                boolean z11 = (3670016 & i11) == 1048576;
                Object objRememberedValue5 = gapComposer2.rememberedValue();
                if (z11 || objRememberedValue5 == obj) {
                    objRememberedValue5 = new Updater$checkForUpdate$2(z8, (Object) focusRequester, (Continuation) null, (byte) 3);
                    gapComposer2.updateRememberedValue(objRememberedValue5);
                }
                Stack.LaunchedEffect(gapComposer2, Unit.INSTANCE, (Function2) objRememberedValue5);
                DefaultDialog(function0, modifier3, function2, function22, Expect_jvmKt.rememberComposableLambda(-1644797899, new QueueMenuKt$$ExternalSyntheticLambda6(function0, list3, function14, mutableState, function19, z10, function110), gapComposer2), null, Expect_jvmKt.rememberComposableLambda(1005687327, new Function3() { // from class: com.metrolist.music.ui.component.DialogKt$$ExternalSyntheticLambda12
                    /*  JADX ERROR: Type inference failed
                        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
                        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
                        */
                    @Override // kotlin.jvm.functions.Function3
                    public final java.lang.Object invoke(java.lang.Object r40, java.lang.Object r41, java.lang.Object r42) {
                        /*
                            Method dump skipped, instructions count: 774
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.metrolist.music.ui.component.DialogKt$$ExternalSyntheticLambda12.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                }, gapComposer2), gapComposer2, ((i19 >> 12) & 14) | 1600944, 32);
                gapComposer = gapComposer2;
                textFieldValue3 = textFieldValue4;
                z6 = z8;
                modifier2 = modifier3;
                function17 = function14;
                list2 = list3;
                function25 = function27;
                z4 = z9;
                i22 = i25;
                function16 = function110;
                z7 = z10;
                function26 = function28;
                i21 = i24;
                function15 = function19;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.DialogKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iUpdateChangedFlags = Stack.updateChangedFlags(i3 | 1);
                        int iUpdateChangedFlags2 = Stack.updateChangedFlags(i4);
                        Modifier modifier4 = modifier2;
                        Function2 function210 = function2;
                        Function2 function211 = function22;
                        TextFieldValue textFieldValue5 = textFieldValue3;
                        boolean z12 = z4;
                        boolean z13 = z6;
                        byte b2 = i21;
                        Function1 function112 = function17;
                        boolean z14 = i22;
                        Function1 function113 = function15;
                        List list5 = list2;
                        Function2 function212 = function26;
                        Function1 function114 = function16;
                        Function0 function02 = function0;
                        boolean z15 = z7;
                        Function2 function213 = function25;
                        int i35 = i5;
                        DialogKt.m1470TextFieldDialog5RwOfIE(modifier4, function210, function211, textFieldValue5, z12, z13, b2, function112, z14 ? 1 : 0, function113, list5, function212, function114, function02, z15, function213, (Composer) obj2, iUpdateChangedFlags, iUpdateChangedFlags2, i35);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i28 = 221184 | i6;
        z4 = z;
        i7 = i5 & 64;
        if (i7 == 0) {
        }
        if ((i3 & 12582912) != 0) {
        }
        i10 = i5 & 256;
        if (i10 == 0) {
        }
        i11 = i28 | 805306368;
        i12 = i5 & 1024;
        if (i12 == 0) {
        }
        i14 = i5 & 2048;
        if (i14 == 0) {
        }
        int i312 = i13;
        i15 = i5 & 4096;
        if (i15 == 0) {
        }
        i17 = i5 & 8192;
        if (i17 == 0) {
        }
        if ((i4 & 24576) == 0) {
        }
        i19 = i18 | 196608;
        i20 = i5 & i9;
        if (i20 == 0) {
        }
        if (gapComposer2.shouldExecute(i11 & 1, (i11 & 306783379) == 306783378 || (i19 & 599187) != 599186)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    public static final ButtonColors dialogConfirmColors(GapComposer gapComposer) {
        if (!UiStyleKt.isGlassStyle(gapComposer)) {
            gapComposer.startReplaceGroup(73078859);
            PaddingValuesImpl paddingValuesImpl = ButtonDefaults.ContentPadding;
            ButtonColors defaultButtonColors$material3 = ButtonDefaults.getDefaultButtonColors$material3(((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme);
            gapComposer.end(false);
            return defaultButtonColors$material3;
        }
        gapComposer.startReplaceGroup(72770719);
        PaddingValuesImpl paddingValuesImpl2 = ButtonDefaults.ContentPadding;
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
        long j = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onPrimary;
        long j2 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onPrimary;
        ButtonColors buttonColorsM247buttonColorsro_MJ88 = ButtonDefaults.m247buttonColorsro_MJ88(0L, j, ColorKt.Color(Color.m485getRedimpl(j2), Color.m484getGreenimpl(j2), Color.m482getBlueimpl(j2), 0.5f, Color.m483getColorSpaceimpl(j2)), gapComposer, 0);
        gapComposer.end(false);
        return buttonColorsM247buttonColorsro_MJ88;
    }

    public static final String dialogLabel(String str, GapComposer gapComposer) {
        if (UiStyleKt.isGlassStyle(gapComposer)) {
            return str;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return upperCase;
    }

    /* renamed from: drawAuralysMark-RIQooxk, reason: not valid java name */
    public static final void m1471drawAuralysMarkRIQooxk(DrawScope drawScope, long j, long j2, float f, float f2, float f3) {
        float fM448getMinDimensionimpl = Size.m448getMinDimensionimpl(drawScope.mo556getSizeNHjbRc()) / 512.0f;
        char c = ' ';
        float f4 = 512.0f * fM448getMinDimensionimpl;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() >> 32)) - f4) / 2.0f;
        long j3 = 4294967295L;
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() & 4294967295L)) - f4) / 2.0f;
        EmojiProcessor drawContext = drawScope.getDrawContext();
        long jM831getSizeNHjbRc = drawContext.m831getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            DrawResult drawResult = (DrawResult) drawContext.mSpanFactory;
            drawResult.translate(fIntBitsToFloat, fIntBitsToFloat2);
            drawResult.m403scale0AR0LA0(fM448getMinDimensionimpl, fM448getMinDimensionimpl, 0L);
            EmojiProcessor drawContext2 = drawScope.getDrawContext();
            long jM831getSizeNHjbRc2 = drawContext2.m831getSizeNHjbRc();
            drawContext2.getCanvas().save();
            try {
                ((DrawResult) drawContext2.mSpanFactory).m401clipRectN_I0leg(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 512.0f, 340.0f, 1);
                float f5 = (1.0f - f) * 210.0f;
                int i = 0;
                while (true) {
                    float[] fArr = SunBands;
                    if (i >= 8) {
                        break;
                    }
                    float f6 = fArr[i] + f5;
                    float f7 = fArr[i + 1] + f5;
                    drawContext2 = drawScope.getDrawContext();
                    long j4 = j3;
                    jM831getSizeNHjbRc2 = drawContext2.m831getSizeNHjbRc();
                    drawContext2.getCanvas().save();
                    try {
                        ((DrawResult) drawContext2.mSpanFactory).m401clipRectN_I0leg(CropImageView.DEFAULT_ASPECT_RATIO, f6, 512.0f, f7, 1);
                        int i2 = i;
                        char c2 = c;
                        DrawScope.m543drawCircleVaOC9Bg$default(drawScope, j, 190.0f, (Float.floatToRawIntBits(256.0f) << c2) | (Float.floatToRawIntBits(f5 + 340.0f) & j4), null, 0, 120);
                        drawContext2.getCanvas().restore();
                        drawContext2.m832setSizeuvyYCjk(jM831getSizeNHjbRc2);
                        i = i2 + 2;
                        c = c2;
                        j3 = j4;
                    } finally {
                    }
                }
                char c3 = c;
                long j5 = j3;
                drawContext2.getCanvas().restore();
                drawContext2.m832setSizeuvyYCjk(jM831getSizeNHjbRc2);
                DrawScope.m552drawRoundRectuAw5IA$default(drawScope, j2, (Float.floatToRawIntBits(96.0f) << c3) | (Float.floatToRawIntBits(340.0f) & j5), (Float.floatToRawIntBits(320.0f) << c3) | (Float.floatToRawIntBits(10.0f) & j5), (Float.floatToRawIntBits(5.0f) << c3) | (Float.floatToRawIntBits(5.0f) & j5), null, 240);
                if (f2 > 0.001f) {
                    AndroidPath androidPathPath = AndroidPath_androidKt.Path();
                    int iCoerceIn = (int) (UuidKt.coerceIn(f2, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f) * 60.0f);
                    if (iCoerceIn < 1) {
                        iCoerceIn = 1;
                    }
                    if (iCoerceIn >= 0) {
                        int i3 = 0;
                        while (true) {
                            float f8 = i3 / 60.0f;
                            float f9 = (160.0f * f8) + 176.0f;
                            float fSin = 392.0f - (((float) Math.sin(((f8 * 3.0d) + f3) * 6.283185307179586d)) * 12.0f);
                            if (i3 == 0) {
                                androidPathPath.moveTo(f9, fSin);
                            } else {
                                androidPathPath.lineTo(f9, fSin);
                            }
                            if (i3 == iCoerceIn) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                    DrawScope.m548drawPathLG529CI$default(drawScope, androidPathPath, j2, CropImageView.DEFAULT_ASPECT_RATIO, new Stroke(9.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1, 1, 18), 52);
                }
                IntIntPair$$ExternalSyntheticOutline0.m(drawContext, jM831getSizeNHjbRc);
            } finally {
            }
        } catch (Throwable th) {
            IntIntPair$$ExternalSyntheticOutline0.m(drawContext, jM831getSizeNHjbRc);
            throw th;
        }
    }

    /* renamed from: editorialPanel-eaDK9VM, reason: not valid java name */
    public static final Modifier m1472editorialPaneleaDK9VM(Modifier modifier, RoundedCornerShape roundedCornerShape, Composer composer, int i, int i2) {
        modifier.getClass();
        if ((i2 & 1) != 0) {
            roundedCornerShape = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f);
        }
        Rgb rgb = ColorSpaces.Unspecified;
        ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb);
        ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb);
        GapComposer gapComposer = (GapComposer) composer;
        if (gapComposer.consume(UiStyleKt.LocalUiStyle) == UiStyle.GLASS) {
            roundedCornerShape = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(22.0f);
        }
        return GlassComponentsKt.glass(modifier, roundedCornerShape, false, gapComposer, i & 14, 2);
    }

    /* renamed from: hairlineBottom-iJQMabo, reason: not valid java name */
    public static final Modifier m1473hairlineBottomiJQMabo(Modifier modifier, Composer composer, int i) {
        modifier.getClass();
        long j = ((MaterialTheme$Values) ((GapComposer) composer).consume(MaterialThemeKt._localMaterialTheme)).colorScheme.outlineVariant;
        GapComposer gapComposer = (GapComposer) composer;
        if (gapComposer.consume(UiStyleKt.LocalUiStyle) == UiStyle.GLASS) {
            gapComposer.startReplaceGroup(-1687212507);
        } else {
            gapComposer.startReplaceGroup(-1687211889);
            boolean zChanged = gapComposer.changed(j);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new InnerTube$$ExternalSyntheticLambda2(j, (byte) 6);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            modifier = ClipKt.drawBehind(modifier, (Function1) objRememberedValue);
        }
        gapComposer.end(false);
        return modifier;
    }

    /* renamed from: hairlineTop-iJQMabo, reason: not valid java name */
    public static final Modifier m1474hairlineTopiJQMabo(Modifier modifier, GapComposer gapComposer, int i) {
        modifier.getClass();
        long j = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.outlineVariant;
        if (gapComposer.consume(UiStyleKt.LocalUiStyle) == UiStyle.GLASS) {
            gapComposer.startReplaceGroup(802503249);
        } else {
            gapComposer.startReplaceGroup(802503838);
            boolean zChanged = gapComposer.changed(j);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new InnerTube$$ExternalSyntheticLambda2(j, (byte) 5);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            modifier = ClipKt.drawBehind(modifier, (Function1) objRememberedValue);
        }
        gapComposer.end(false);
        return modifier;
    }

    public static final Modifier pressScale(Modifier modifier, final float f) {
        modifier.getClass();
        return modifier.then(new ComposedModifier(new Function3() { // from class: com.metrolist.music.ui.component.EditorialComponentsKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Modifier modifier2 = (Modifier) obj;
                ((Integer) obj3).getClass();
                modifier2.getClass();
                GapComposer gapComposer = (GapComposer) ((Composer) obj2);
                gapComposer.startReplaceGroup(-167156744);
                Object objRememberedValue = gapComposer.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                if (objRememberedValue == neverEqualPolicy) {
                    objRememberedValue = ArcSplineKt.Animatable$default(1.0f);
                    gapComposer.updateRememberedValue(objRememberedValue);
                }
                final Animatable animatable = (Animatable) objRememberedValue;
                Object objRememberedValue2 = gapComposer.rememberedValue();
                if (objRememberedValue2 == neverEqualPolicy) {
                    objRememberedValue2 = Stack.createCompositionCoroutineScope(gapComposer);
                    gapComposer.updateRememberedValue(objRememberedValue2);
                }
                final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue2;
                boolean zChangedInstance = gapComposer.changedInstance(coroutineScope) | gapComposer.changedInstance(animatable);
                final float f2 = f;
                boolean zChanged = zChangedInstance | gapComposer.changed(f2);
                Object objRememberedValue3 = gapComposer.rememberedValue();
                if (zChanged || objRememberedValue3 == neverEqualPolicy) {
                    objRememberedValue3 = new PointerInputEventHandler() { // from class: com.metrolist.music.ui.component.EditorialComponentsKt$pressScale$1$1$1

                        /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
                        /* renamed from: com.metrolist.music.ui.component.EditorialComponentsKt$pressScale$1$1$1$1, reason: invalid class name */
                        public final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
                            public final /* synthetic */ float $pressedScale;
                            public final /* synthetic */ Animatable $scale;
                            public final /* synthetic */ CoroutineScope $scope;
                            public /* synthetic */ Object L$0;
                            public byte label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(CoroutineScope coroutineScope, Animatable animatable, float f, Continuation continuation) {
                                super(2, continuation);
                                this.$scope = coroutineScope;
                                this.$scale = animatable;
                                this.$pressedScale = f;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$scope, this.$scale, this.$pressedScale, continuation);
                                anonymousClass1.L$0 = obj;
                                return anonymousClass1;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((AnonymousClass1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
                            
                                if (androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation(r0, androidx.compose.ui.input.pointer.PointerEventPass.Main, r9) == r8) goto L15;
                             */
                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object invokeSuspend(Object obj) {
                                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                                byte b = this.label;
                                CoroutineScope coroutineScope = this.$scope;
                                Animatable animatable = this.$scale;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (b == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    this.L$0 = pointerEventHandlerCoroutine;
                                    this.label = (byte) 1;
                                    if (TapGestureDetectorKt.awaitFirstDown$default(pointerEventHandlerCoroutine, this, 2) != coroutineSingletons) {
                                    }
                                    return coroutineSingletons;
                                }
                                if (b != 1) {
                                    if (b != 2) {
                                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    ResultKt.throwOnFailure(obj);
                                    AwaitKt.launch$default(coroutineScope, null, null, new ThumbnailKt$ThumbnailImage$1$1(animatable, null, (byte) 5), 3);
                                    return Unit.INSTANCE;
                                }
                                ResultKt.throwOnFailure(obj);
                                AwaitKt.launch$default(coroutineScope, null, null, new MiniPlayerKt$NewMiniPlayer$2$1$1$4$1(animatable, this.$pressedScale, null, (byte) 3), 3);
                                this.L$0 = null;
                                this.label = (byte) 2;
                            }
                        }

                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
                            Object objAwaitEachGesture = ScrollableKt.awaitEachGesture(pointerInputScope, new AnonymousClass1(coroutineScope, animatable, f2, null), continuation);
                            return objAwaitEachGesture == CoroutineSingletons.COROUTINE_SUSPENDED ? objAwaitEachGesture : Unit.INSTANCE;
                        }
                    };
                    gapComposer.updateRememberedValue(objRememberedValue3);
                }
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifier2, Unit.INSTANCE, (PointerInputEventHandler) objRememberedValue3);
                boolean zChangedInstance2 = gapComposer.changedInstance(animatable);
                Object objRememberedValue4 = gapComposer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue4 == neverEqualPolicy) {
                    objRememberedValue4 = new MiniPlayerKt$$ExternalSyntheticLambda2(animatable, (byte) 4);
                    gapComposer.updateRememberedValue(objRememberedValue4);
                }
                Modifier modifierGraphicsLayer = ColorKt.graphicsLayer(modifierPointerInput, (Function1) objRememberedValue4);
                gapComposer.end(false);
                return modifierGraphicsLayer;
            }
        }));
    }

    /* renamed from: rememberBottomSheetState-jTDHpeQ, reason: not valid java name */
    public static final BottomSheetState m1475rememberBottomSheetStatejTDHpeQ(float f, float f2, float f3, Composer composer, int i, int i2) {
        float f4;
        byte b = 1;
        byte b2 = 0;
        int i3 = (i2 & 8) != 0 ? 0 : 1;
        GapComposer gapComposer = (GapComposer) composer;
        Density density = (Density) gapComposer.consume(CompositionLocalsKt.LocalDensity);
        Object objRememberedValue = gapComposer.rememberedValue();
        Object obj = Composer.Companion.Empty;
        if (objRememberedValue == obj) {
            objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer);
            gapComposer.updateRememberedValue(objRememberedValue);
        }
        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
        Object[] objArr = new Object[0];
        boolean z = (((i & 7168) ^ 3072) > 2048 && gapComposer.changed(i3)) || (i & 3072) == 2048;
        Object objRememberedValue2 = gapComposer.rememberedValue();
        if (z || objRememberedValue2 == obj) {
            objRememberedValue2 = new LoadingScreenKt$$ExternalSyntheticLambda4(b, i3);
            gapComposer.updateRememberedValue(objRememberedValue2);
        }
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue2, gapComposer, 0);
        Object objRememberedValue3 = gapComposer.rememberedValue();
        Continuation continuation = null;
        if (objRememberedValue3 == obj) {
            objRememberedValue3 = new Animatable(new Dp(CropImageView.DEFAULT_ASPECT_RATIO), ArcSplineKt.DpToVector, continuation, 12);
            gapComposer.updateRememberedValue(objRememberedValue3);
        }
        Animatable animatable = (Animatable) objRememberedValue3;
        boolean zChanged = ((((i & 14) ^ 6) > 4 && gapComposer.changed(f)) || (i & 6) == 4) | gapComposer.changed(f2) | gapComposer.changed(f3) | gapComposer.changed(coroutineScope);
        Object objRememberedValue4 = gapComposer.rememberedValue();
        if (zChanged || objRememberedValue4 == obj) {
            int intValue = parcelableSnapshotMutableIntState.getIntValue();
            byte b3 = 2;
            if (intValue == 0) {
                f4 = f;
            } else if (intValue == 1) {
                f4 = f3;
            } else {
                if (intValue != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Unknown BottomSheet anchor");
                    return null;
                }
                f4 = f2;
            }
            Dp dp = new Dp(f);
            Dp dp2 = new Dp(f2);
            if (dp.compareTo(dp2) > 0) {
                dp = dp2;
            }
            animatable.updateBounds(dp, new Dp(f2));
            AwaitKt.launch$default(coroutineScope, null, null, new MiniPlayerKt$NewMiniPlayer$2$1$1$4$1(animatable, f4, continuation, b3), 3);
            MainActivity$$ExternalSyntheticLambda21 mainActivity$$ExternalSyntheticLambda21 = new MainActivity$$ExternalSyntheticLambda21((Object) coroutineScope, (Object) animatable, (Object) density, (byte) 9);
            DraggableKt$NoOpOnDragStarted$1 draggableKt$NoOpOnDragStarted$1 = DraggableKt.NoOpOnDragStarted;
            Object bottomSheetState = new BottomSheetState(new DefaultDraggableState(mainActivity$$ExternalSyntheticLambda21), coroutineScope, animatable, new BottomSheetKt$$ExternalSyntheticLambda9(parcelableSnapshotMutableIntState, b2), f3);
            gapComposer.updateRememberedValue(bottomSheetState);
            objRememberedValue4 = bottomSheetState;
        }
        return (BottomSheetState) objRememberedValue4;
    }

    /* renamed from: riseIn-wH6b6FI$default, reason: not valid java name */
    public static Modifier m1476riseInwH6b6FI$default(Modifier modifier, final int i) {
        modifier.getClass();
        return modifier.then(new ComposedModifier(new Function3() { // from class: com.metrolist.music.ui.component.EditorialComponentsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Modifier modifier2 = (Modifier) obj;
                ((Integer) obj3).getClass();
                modifier2.getClass();
                GapComposer gapComposer = (GapComposer) ((Composer) obj2);
                gapComposer.startReplaceGroup(549041854);
                Object objRememberedValue = gapComposer.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                if (objRememberedValue == neverEqualPolicy) {
                    objRememberedValue = ArcSplineKt.Animatable$default(CropImageView.DEFAULT_ASPECT_RATIO);
                    gapComposer.updateRememberedValue(objRememberedValue);
                }
                Animatable animatable = (Animatable) objRememberedValue;
                boolean zChangedInstance = gapComposer.changedInstance(animatable);
                short s = i;
                boolean zChanged = zChangedInstance | gapComposer.changed((int) s);
                Object objRememberedValue2 = gapComposer.rememberedValue();
                if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                    objRememberedValue2 = new EditorialComponentsKt$riseIn$1$1$1(animatable, s, null);
                    gapComposer.updateRememberedValue(objRememberedValue2);
                }
                Stack.LaunchedEffect(gapComposer, Unit.INSTANCE, (Function2) objRememberedValue2);
                boolean zChangedInstance2 = gapComposer.changedInstance(animatable) | gapComposer.changed(14.0f);
                Object objRememberedValue3 = gapComposer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue3 == neverEqualPolicy) {
                    objRememberedValue3 = new MiniPlayerKt$$ExternalSyntheticLambda2(animatable, (byte) 3);
                    gapComposer.updateRememberedValue(objRememberedValue3);
                }
                Modifier modifierGraphicsLayer = ColorKt.graphicsLayer(modifier2, (Function1) objRememberedValue3);
                gapComposer.end(false);
                return modifierGraphicsLayer;
            }
        }));
    }
}
