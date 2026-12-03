package com.metrolist.music.ui.component;

import android.content.Context;
import android.graphics.Paint;
import android.os.Trace;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.collection.internal.Lock;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.CrossfadeKt$$ExternalSyntheticLambda3;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimateAsState;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.BorderKt$$ExternalSyntheticLambda1;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.ScrollKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.ScrollState$$ExternalSyntheticLambda3;
import androidx.compose.foundation.gestures.DefaultDraggableState;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.AspectRatioElement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt$$ExternalSyntheticLambda1;
import androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.FlowRowOverflow;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.LimitInsets;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.UnionInsets;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.layout.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.TextLinkScope$$ExternalSyntheticLambda10;
import androidx.compose.material3.AlertDialogKt;
import androidx.compose.material3.AlertDialogKt$$ExternalSyntheticLambda3;
import androidx.compose.material3.AppBarKt$$ExternalSyntheticLambda3;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt$$ExternalSyntheticLambda2;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt$$ExternalSyntheticLambda1;
import androidx.compose.material3.IconButtonKt$$ExternalSyntheticLambda4;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.IconKt$$ExternalSyntheticLambda2;
import androidx.compose.material3.InteractiveComponentSizeKt;
import androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda17;
import androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda18;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.compose.material3.RippleKt;
import androidx.compose.material3.RippleNodeFactory;
import androidx.compose.material3.ScrimKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SliderKt$$ExternalSyntheticLambda1;
import androidx.compose.material3.SliderState;
import androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda7;
import androidx.compose.material3.SwitchColors;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldDefaults;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda2;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda3;
import androidx.compose.material3.TimePickerKt$$ExternalSyntheticLambda45;
import androidx.compose.material3.TimePickerKt$$ExternalSyntheticLambda46;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda3;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda5;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda7;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.WavyProgressIndicatorDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater$$ExternalSyntheticLambda0;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.StateListIterator;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RectangleShapeKt$RectangleShape$1;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.ContentScale$Companion$Fit$1;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.LayoutKt$$ExternalSyntheticLambda0;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.layout.VerticalAlignmentLine;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextLinkStyles;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.window.PopupProperties;
import androidx.core.provider.CallbackWrapper;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.emoji2.text.EmojiProcessor;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.offline.Download;
import androidx.navigation.NavDeepLinkRequest;
import androidx.navigation.NavHostController;
import androidx.room.RoomDatabase$$ExternalSyntheticLambda2;
import coil3.Extras;
import coil3.ImageLoader$Builder$$ExternalSyntheticLambda1;
import coil3.RealImageLoader;
import coil3.SingletonImageLoader;
import coil3.compose.AsyncImageKt;
import coil3.compose.AsyncImageModelEqualityDelegate$Companion$Default$1;
import coil3.compose.AsyncImagePainter;
import coil3.compose.LocalAsyncImageModelEqualityDelegateKt;
import coil3.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil3.request.CachePolicy;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import coil3.request.ImageRequests_androidKt;
import coil3.util.FileSystemsKt;
import com.dokar.quickjs.QuickJs$$ExternalSyntheticLambda1;
import com.google.common.math.IntMath;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.ArtistItem;
import com.metrolist.innertube.models.EpisodeItem;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.PodcastItem;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.YTItem;
import com.metrolist.innertubex.InnerTube$$ExternalSyntheticLambda2;
import com.metrolist.music.App;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda0;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda1;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda29;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda59;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda6;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda7;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda9;
import com.metrolist.music.MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1;
import com.metrolist.music.MainActivityKt;
import com.metrolist.music.constants.DimensionsKt;
import com.metrolist.music.constants.GridItemSize;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.db.entities.Album;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.Artist;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.db.entities.SongWithStats;
import com.metrolist.music.lyrics.LyricsEntry;
import com.metrolist.music.lyrics.LyricsTranslationHelper;
import com.metrolist.music.lyrics.WordTimestamp;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.DownloadUtil;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda11;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda13;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda3;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda40;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda6;
import com.metrolist.music.ui.menu.ArtistMenuKt$$ExternalSyntheticLambda5;
import com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda49;
import com.metrolist.music.ui.menu.QueueMenuKt$$ExternalSyntheticLambda9;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda3;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda40;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda48;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda63;
import com.metrolist.music.ui.player.MiniPlayerKt$$ExternalSyntheticLambda2;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda1;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda78;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda82;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda84;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda92;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda40;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda41;
import com.metrolist.music.ui.screens.LoginScreenKt$$ExternalSyntheticLambda17;
import com.metrolist.music.ui.screens.settings.LyricsPosition;
import com.metrolist.music.ui.theme.FontKt;
import com.metrolist.music.ui.theme.UiStyle;
import com.metrolist.music.ui.theme.UiStyleKt;
import com.metrolist.music.ui.utils.AppBarKt;
import com.metrolist.music.ui.utils.YouTubeUtilsKt;
import com.metrolist.music.utils.ArtistNameAliases;
import com.metrolist.music.utils.DataStoreKt$get$2;
import com.metrolist.music.utils.DataStoreKt$rememberPreference$1$1;
import com.metrolist.music.utils.UtilsKt;
import com.metrolist.music.viewmodels.LyricsViewModel;
import com.metrolist.music.viewmodels.StatsViewModel;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import dev.chrisbanes.haze.BlurEffectKt$$ExternalSyntheticLambda0;
import io.ktor.client.plugins.HttpRequestRetryConfig$$ExternalSyntheticLambda4;
import io.ktor.http.CodecsKt$$ExternalSyntheticLambda0;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.util.StringValuesKt$$ExternalSyntheticLambda0;
import io.ktor.util.StringValuesKt$$ExternalSyntheticLambda1;
import io.ktor.utils.io.ByteChannelKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.io.IOException;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatRange;
import kotlin.ranges.IntProgressionIterator;
import kotlin.text.HexFormatKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt$$ExternalSyntheticLambda1;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.Handshake$$ExternalSyntheticLambda0;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class MenuKt {
    public static final void ActiveCoverChip(boolean z, Modifier modifier, Composer composer, int i) {
        int i2;
        GapComposer gapComposer;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1535235721);
        int i3 = i & 6;
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        if (i3 == 0) {
            i2 = (gapComposer2.changed(boxScopeInstance) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer2.changed(z) ? 32 : 16;
        }
        int i4 = i2 | 384;
        if (gapComposer2.shouldExecute(i4 & 1, (i4 & 147) != 146)) {
            BiasAlignment biasAlignment = Alignment.Companion.Center;
            BiasAlignment biasAlignment2 = Alignment.Companion.BottomEnd;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(boxScopeInstance.align(companion, biasAlignment2), 4.0f);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            Modifier modifierM136paddingVpY3zN4 = OffsetKt.m136paddingVpY3zN4(ImageKt.m39backgroundbw27NRU(modifierM135padding3ABfNKs, ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.surface, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(4.0f)), 4.0f, 3.0f);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int iHashCode = Long.hashCode(gapComposer2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM136paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            gapComposer2.startReusableNode();
            if (gapComposer2.inserting) {
                gapComposer2.createNode(LayoutNode.Constructor);
            } else {
                gapComposer2.useNode();
            }
            Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(gapComposer2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(gapComposer2);
            Stack.m390setimpl(gapComposer2, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            if (z) {
                gapComposer2.startReplaceGroup(-1291290037);
                gapComposer = gapComposer2;
                m1489PlayingIndicatorc5303Zs(((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.primary, SizeKt.m152sizeVpY3zN4(companion, 18.0f, 10.0f), 0, 2.0f, 1.0f, gapComposer, 27696, 4);
                gapComposer.end(false);
            } else {
                gapComposer2.startReplaceGroup(-1291030257);
                IconKt.m290Iconww6aTOc(IntMath.painterResource(R.drawable.play, 0, gapComposer2), (String) null, SizeKt.m151size3ABfNKs(companion, 14.0f), ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.primary, gapComposer2, 440, 0);
                gapComposer = gapComposer2;
                gapComposer.end(false);
            }
            gapComposer.end(true);
            modifier = companion;
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ItemsKt$$ExternalSyntheticLambda72(z, modifier, i, (byte) 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AlbumGridItem(Album album, Modifier modifier, CoroutineScope coroutineScope, Function3 function3, boolean z, boolean z2, boolean z3, Composer composer, int i, int i2) {
        int i3;
        boolean z4;
        GapComposer gapComposer;
        boolean z5;
        Function3 function32;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        album.getClass();
        coroutineScope.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1876808282);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changed(album) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer2.changed(modifier) ? 32 : 16;
        }
        int i4 = i3 | 3072;
        if ((i & 24576) == 0) {
            i4 |= gapComposer2.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= gapComposer2.changed(z2) ? 131072 : 65536;
        }
        int i5 = i2 & 64;
        if (i5 == 0) {
            if ((1572864 & i) == 0) {
                z4 = z3;
                i4 |= gapComposer2.changed(z4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
            byte b = 0;
            if (gapComposer2.shouldExecute(i4 & 1, (599059 & i4) == 599058)) {
                gapComposer = gapComposer2;
                gapComposer.skipToGroupEnd();
                z5 = z4;
                function32 = function3;
            } else {
                byte b2 = 6;
                ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1993243716, new ListItemKt$$ExternalSyntheticLambda17(b2, album), gapComposer2);
                boolean z6 = i5 != 0 ? false : z4;
                gapComposer = gapComposer2;
                GridItem(modifier, Expect_jvmKt.rememberComposableLambda(-1645207187, new StringsKt__StringsKt$$ExternalSyntheticLambda1(album, z, b2), gapComposer2), Expect_jvmKt.rememberComposableLambda(-1395928786, new ItemsKt$$ExternalSyntheticLambda4(album, b), gapComposer2), composableLambdaImplRememberComposableLambda, Expect_jvmKt.rememberComposableLambda(-1046613391, new ItemsKt$$ExternalSyntheticLambda5(album, z, z2, b), gapComposer2), CropImageView.DEFAULT_ASPECT_RATIO, z6, gapComposer, ((i4 >> 3) & 14) | 25008 | (i4 & 7168) | (i4 & 3670016), 32);
                function32 = composableLambdaImplRememberComposableLambda;
                z5 = z6;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new ItemsKt$$ExternalSyntheticLambda6(album, modifier, coroutineScope, function32, z, z2, z5, i, i2);
                return;
            }
            return;
        }
        i4 |= 1572864;
        z4 = z3;
        byte b3 = 0;
        if (gapComposer2.shouldExecute(i4 & 1, (599059 & i4) == 599058)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AlbumListItem(Album album, Modifier modifier, boolean z, Function3 function3, boolean z2, boolean z3, Function3 function32, Composer composer, int i, int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z4;
        int i5;
        Function3 function33;
        int i6;
        int i7;
        boolean z5;
        int i8;
        int i9;
        GapComposer gapComposer;
        boolean z6;
        Modifier modifier3;
        boolean z7;
        Function3 function34;
        boolean z8;
        Function3 function35;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Function3 function36;
        boolean z9;
        Modifier modifierDrawBehind;
        TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3;
        album.getClass();
        AlbumEntity albumEntity = album.album;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(38463722);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changed(album) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= gapComposer2.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    z4 = z;
                    i3 |= gapComposer2.changed(z4) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        function33 = function3;
                        i3 |= gapComposer2.changedInstance(function33) ? 2048 : 1024;
                    }
                    i6 = i2 & 16;
                    if (i6 != 0) {
                        if ((i & 24576) == 0) {
                            i3 |= gapComposer2.changed(z2) ? 16384 : 8192;
                        }
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= 196608;
                            z5 = z3;
                        } else {
                            z5 = z3;
                            if ((i & 196608) == 0) {
                                i3 |= gapComposer2.changed(z5) ? 131072 : 65536;
                            }
                        }
                        i8 = i2 & 64;
                        if (i8 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            i3 |= gapComposer2.changedInstance(function32) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                        }
                        i9 = i3;
                        if (gapComposer2.shouldExecute(i9 & 1, (i9 & 599187) != 599186)) {
                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                            if (i10 != 0) {
                                modifier2 = companion;
                            }
                            boolean z10 = i4 != 0 ? true : z4;
                            Function3 function3RememberComposableLambda = i5 != 0 ? Expect_jvmKt.rememberComposableLambda(1089204372, new SliderKt$$ExternalSyntheticLambda1((Object) album, z10, (byte) 4), gapComposer2) : function33;
                            boolean z11 = i6 != 0 ? false : z2;
                            boolean z12 = i7 != 0 ? false : z5;
                            Function3 function37 = i8 != 0 ? DialogKt.lambda$139505329 : function32;
                            String str = albumEntity.title;
                            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(1721936738, new AlbumMenuKt$$ExternalSyntheticLambda11(function3RememberComposableLambda, album, (byte) 10), gapComposer2);
                            int i11 = ((i9 >> 3) & 14) | 384 | ((i9 >> 6) & 57344);
                            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                            long j = ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.outlineVariant;
                            long jColor = ColorKt.Color(Color.m485getRedimpl(j), Color.m484getGreenimpl(j), Color.m482getBlueimpl(j), 0.35f, Color.m483getColorSpaceimpl(j));
                            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                            gapComposer2.startReplaceGroup(980878578);
                            gapComposer2.startReplaceGroup(342807021);
                            gapComposer2.end(false);
                            gapComposer2.startReplaceGroup(343091420);
                            Modifier modifierPressScale = DialogKt.pressScale(modifier2, 0.985f);
                            SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
                            boolean z13 = z10;
                            Modifier modifierM1473hairlineBottomiJQMabo = DialogKt.m1473hairlineBottomiJQMabo(SizeKt.m145height3ABfNKs(modifierPressScale, 64.0f), gapComposer2, 0);
                            if (UiStyleKt.isGlassStyle(gapComposer2)) {
                                gapComposer2.startReplaceGroup(343275033);
                                boolean zChanged = gapComposer2.changed(jColor);
                                Object objRememberedValue = gapComposer2.rememberedValue();
                                function36 = function3RememberComposableLambda;
                                if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                                    objRememberedValue = new ItemsKt$ListItem$2$1(jColor);
                                    gapComposer2.updateRememberedValue(objRememberedValue);
                                }
                                modifierDrawBehind = ClipKt.drawBehind(companion, (Function1) objRememberedValue);
                                z9 = false;
                                gapComposer2.end(false);
                            } else {
                                function36 = function3RememberComposableLambda;
                                z9 = false;
                                gapComposer2.startReplaceGroup(343633486);
                                gapComposer2.end(false);
                                modifierDrawBehind = companion;
                            }
                            Modifier modifierThen = modifierM1473hairlineBottomiJQMabo.then(modifierDrawBehind);
                            gapComposer2.end(z9);
                            gapComposer2.end(z9);
                            Modifier modifierM137paddingVpY3zN4$default = OffsetKt.m137paddingVpY3zN4$default(modifierThen, 14.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                            Arrangement$End$1 arrangement$End$1 = OffsetKt.Start;
                            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, gapComposer2, 48);
                            Modifier modifier4 = modifier2;
                            int iHashCode = Long.hashCode(gapComposer2.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer2.currentCompositionLocalScope();
                            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM137paddingVpY3zN4$default);
                            ComposeUiNode.Companion.getClass();
                            gapComposer2.startReusableNode();
                            boolean z14 = gapComposer2.inserting;
                            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = LayoutNode.Constructor;
                            if (z14) {
                                gapComposer2.createNode(textKt$$ExternalSyntheticLambda32);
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
                            boolean z15 = z11;
                            Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(companion, 6.0f);
                            boolean z16 = z12;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                            int iHashCode2 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer2.currentCompositionLocalScope();
                            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM135padding3ABfNKs);
                            gapComposer2.startReusableNode();
                            if (gapComposer2.inserting) {
                                gapComposer2.createNode(textKt$$ExternalSyntheticLambda32);
                            } else {
                                gapComposer2.useNode();
                            }
                            Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
                            Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
                            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer2, updater$$ExternalSyntheticLambda03, gapComposer2);
                            Stack.m390setimpl(gapComposer2, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                            int i12 = i11 >> 9;
                            Function3 function38 = function37;
                            ItemThumbnail(albumEntity.thumbnailUrl, z15, z16, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(10.0f), SizeKt.m151size3ABfNKs(companion, 48.0f), null, false, CropImageView.DEFAULT_ASPECT_RATIO, 0, gapComposer2, (i9 >> 9) & 1008, 480);
                            gapComposer2.startReplaceGroup(813683088);
                            gapComposer2.end(false);
                            gapComposer2.end(true);
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            Modifier modifierM137paddingVpY3zN4$default2 = OffsetKt.m137paddingVpY3zN4$default(rowScopeInstance.weight(companion, 1.0f, true), 6.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer2, 0);
                            int iHashCode3 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer2.currentCompositionLocalScope();
                            Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM137paddingVpY3zN4$default2);
                            gapComposer2.startReusableNode();
                            if (gapComposer2.inserting) {
                                textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                                gapComposer2.createNode(textKt$$ExternalSyntheticLambda3);
                            } else {
                                textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                                gapComposer2.useNode();
                            }
                            Stack.m390setimpl(gapComposer2, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
                            Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
                            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer2, updater$$ExternalSyntheticLambda03, gapComposer2);
                            Stack.m390setimpl(gapComposer2, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda04);
                            TextStyle textStyle = ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).typography.titleMedium;
                            gapComposer2.startReplaceGroup(-1898635093);
                            long j2 = ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.onSurface;
                            gapComposer2.end(false);
                            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda33 = textKt$$ExternalSyntheticLambda3;
                            TextKt.m352TextNvy7gAk(str, null, ((Color) SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j2, ArcSplineKt.tween$default(200, 0, null, 6), "listItemTitleColor", gapComposer2, 432, 8).getValue()).value, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, textStyle, gapComposer2, 0, 24960, 110586);
                            gapComposer = gapComposer2;
                            gapComposer.startReplaceGroup(1272118042);
                            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, gapComposer, 48);
                            int iHashCode4 = Long.hashCode(gapComposer.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = gapComposer.currentCompositionLocalScope();
                            Modifier modifierMaterializeModifier4 = ZIndexModifierKt.materializeModifier(gapComposer, companion);
                            gapComposer.startReusableNode();
                            if (gapComposer.inserting) {
                                gapComposer.createNode(textKt$$ExternalSyntheticLambda33);
                            } else {
                                gapComposer.useNode();
                            }
                            Stack.m390setimpl(gapComposer, rowMeasurePolicy2, updater$$ExternalSyntheticLambda0);
                            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, updater$$ExternalSyntheticLambda02);
                            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode4, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
                            Stack.m390setimpl(gapComposer, modifierMaterializeModifier4, updater$$ExternalSyntheticLambda04);
                            composableLambdaImplRememberComposableLambda.invoke((Object) rowScopeInstance, (Object) gapComposer, (Object) 54);
                            gapComposer.end(true);
                            gapComposer.end(false);
                            gapComposer.end(true);
                            function38.invoke(rowScopeInstance, gapComposer, Integer.valueOf(6 | (i12 & 112)));
                            gapComposer.end(true);
                            function35 = function38;
                            z7 = z13;
                            function34 = function36;
                            modifier3 = modifier4;
                            z8 = z15;
                            z6 = z16;
                        } else {
                            gapComposer = gapComposer2;
                            gapComposer.skipToGroupEnd();
                            z6 = z5;
                            modifier3 = modifier2;
                            z7 = z4;
                            function34 = function33;
                            z8 = z2;
                            function35 = function32;
                        }
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup != null) {
                            recomposeScopeImplEndRestartGroup.block = new ItemsKt$$ExternalSyntheticLambda6(album, modifier3, z7, function34, z8, z6, function35, i, i2);
                            return;
                        }
                        return;
                    }
                    i3 |= 24576;
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                    }
                    i9 = i3;
                    if (gapComposer2.shouldExecute(i9 & 1, (i9 & 599187) != 599186)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup != null) {
                    }
                }
                function33 = function3;
                i6 = i2 & 16;
                if (i6 != 0) {
                }
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                }
                i9 = i3;
                if (gapComposer2.shouldExecute(i9 & 1, (i9 & 599187) != 599186)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                }
            }
            z4 = z;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            function33 = function3;
            i6 = i2 & 16;
            if (i6 != 0) {
            }
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            i8 = i2 & 64;
            if (i8 != 0) {
            }
            i9 = i3;
            if (gapComposer2.shouldExecute(i9 & 1, (i9 & 599187) != 599186)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z4 = z;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        function33 = function3;
        i6 = i2 & 16;
        if (i6 != 0) {
        }
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        i8 = i2 & 64;
        if (i8 != 0) {
        }
        i9 = i3;
        if (gapComposer2.shouldExecute(i9 & 1, (i9 & 599187) != 599186)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    public static final void AlbumPlayButton(BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl, boolean z, Function0 function0, Composer composer, int i) {
        int i2;
        function0.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1609302486);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changed(boxWithConstraintsScopeImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changedInstance(function0) ? 256 : 128;
        }
        if (!gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            gapComposer.skipToGroupEnd();
        } else if (z) {
            gapComposer.startReplaceGroup(-1989439146);
            BiasAlignment biasAlignment = Alignment.Companion.Center;
            BiasAlignment biasAlignment2 = Alignment.Companion.BottomEnd;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierClip = ClipKt.clip(SizeKt.m151size3ABfNKs(OffsetKt.m135padding3ABfNKs(boxWithConstraintsScopeImpl.align(companion, biasAlignment2), 8.0f), 32.0f), RoundedCornerShapeKt.CircleShape);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            Modifier modifierM46clickableoSLSa3U$default = ImageKt.m46clickableoSLSa3U$default(ImageKt.m39backgroundbw27NRU(modifierClip, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primary, ColorKt.RectangleShape), false, null, function0, 15);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM46clickableoSLSa3U$default);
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
            IconKt.m290Iconww6aTOc(IntMath.painterResource(R.drawable.play, 0, gapComposer), (String) null, SizeKt.m151size3ABfNKs(companion, 20.0f), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onPrimary, gapComposer, 440, 0);
            gapComposer.end(true);
            gapComposer.end(false);
        } else {
            gapComposer.startReplaceGroup(-1988858516);
            gapComposer.end(false);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ItemsKt$$ExternalSyntheticLambda67(boxWithConstraintsScopeImpl, z, function0, i, (byte) 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ArtistGridItem(Artist artist, Modifier modifier, Function3 function3, boolean z, Composer composer, int i, int i2) {
        int i3;
        boolean z2;
        Function3 function32;
        boolean z3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        String strPluralStringResource;
        artist.getClass();
        int i4 = artist.songCount;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-625595510);
        byte b = 2;
        if ((i & 6) == 0) {
            i3 = (gapComposer.changed(artist) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer.changed(modifier) ? 32 : 16;
        }
        int i5 = i3 | 384;
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i5 |= gapComposer.changed(z2) ? 2048 : 1024;
            }
            byte b2 = 1;
            if (gapComposer.shouldExecute(i5 & 1, (i5 & 1171) == 1170)) {
                gapComposer.skipToGroupEnd();
                function32 = function3;
                z3 = z2;
            } else {
                ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(1103904180, new ItemsKt$$ExternalSyntheticLambda20(artist, b2), gapComposer);
                boolean z4 = i6 != 0 ? false : z2;
                String str = artist.artist.name;
                if (i4 > 0) {
                    gapComposer.startReplaceGroup(98147284);
                    strPluralStringResource = MathKt.pluralStringResource(R.plurals.n_song, i4, new Object[]{Integer.valueOf(i4)}, gapComposer);
                    gapComposer.end(false);
                } else {
                    gapComposer.startReplaceGroup(-1252324364);
                    gapComposer.end(false);
                    strPluralStringResource = "";
                }
                GridItem(modifier, str, strPluralStringResource, composableLambdaImplRememberComposableLambda, Expect_jvmKt.rememberComposableLambda(-1807039777, new ItemsKt$$ExternalSyntheticLambda20(artist, b), gapComposer), CropImageView.DEFAULT_ASPECT_RATIO, z4, gapComposer, ((i5 >> 3) & 14) | 24576 | ((i5 << 3) & 7168) | ((i5 << 9) & 3670016));
                function32 = composableLambdaImplRememberComposableLambda;
                z3 = z4;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new ItemsKt$$ExternalSyntheticLambda25(artist, modifier, function32, z3, i, i2);
                return;
            }
            return;
        }
        i5 = i3 | 3456;
        z2 = z;
        byte b22 = 1;
        if (gapComposer.shouldExecute(i5 & 1, (i5 & 1171) == 1170)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* renamed from: ArtistLinksText-gjfJZyY, reason: not valid java name */
    public static final void m1483ArtistLinksTextgjfJZyY(final List list, final Modifier modifier, final TextStyle textStyle, final long j, final int i, final int i2, Composer composer, final int i3) {
        int i4;
        GapComposer gapComposer;
        int i5;
        GapComposer gapComposer2;
        int i6;
        Iterator it;
        NavHostController navHostController;
        int i7;
        String str;
        GapComposer gapComposer3 = (GapComposer) composer;
        gapComposer3.startRestartGroup(-952008057);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? gapComposer3.changed(list) : gapComposer3.changedInstance(list) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= gapComposer3.changed(modifier) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= gapComposer3.changed(textStyle) ? 256 : 128;
        }
        long j2 = j;
        if ((i3 & 3072) == 0) {
            i4 |= gapComposer3.changed(j2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= gapComposer3.changed(i) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= gapComposer3.changed(i2) ? 131072 : 65536;
        }
        if (gapComposer3.shouldExecute(i4 & 1, (74899 & i4) != 74898)) {
            NavHostController navHostController2 = (NavHostController) gapComposer3.consume(MainActivityKt.LocalNavController);
            String strStringResource = MathKt.stringResource(R.string.and, gapComposer3);
            Map map = (Map) gapComposer3.consume(MainActivityKt.LocalArtistNameAliases);
            boolean zChanged = ((i4 & 14) == 4 || ((i4 & 8) != 0 && gapComposer3.changed(list))) | gapComposer3.changed(strStringResource) | ((i4 & 7168) == 2048) | gapComposer3.changed(map);
            Object objRememberedValue = gapComposer3.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                AnnotatedString.Builder builder = new AnnotatedString.Builder();
                Iterator it2 = list.iterator();
                int i8 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i9 = i8 + 1;
                    String str2 = strStringResource;
                    if (i8 < 0) {
                        CollectionsKt__IterablesKt.throwIndexOverflow();
                        throw null;
                    }
                    ArtistLink artistLink = (ArtistLink) next;
                    int i10 = i8;
                    String str3 = artistLink.id;
                    String str4 = artistLink.name;
                    if (str3 != null) {
                        navHostController = navHostController2;
                        i7 = i10;
                        gapComposer2 = gapComposer3;
                        i6 = i4;
                        it = it2;
                        str = str2;
                        AnnotatedString.Builder.MutableRange mutableRange = new AnnotatedString.Builder.MutableRange(new LinkAnnotation.Clickable(str3, new TextLinkStyles(new SpanStyle(j2, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65534), null, null, null), new TextLinkScope$$ExternalSyntheticLambda10(navHostController, artistLink, (byte) 26)), builder.text.length(), 0, null, 12);
                        ArrayList arrayList = builder.styleStack;
                        arrayList.add(mutableRange);
                        builder.annotations.add(mutableRange);
                        int size = arrayList.size() - 1;
                        try {
                            ArtistNameAliases artistNameAliases = ArtistNameAliases.INSTANCE;
                            builder.append(ArtistNameAliases.resolve(artistLink.id, str4, map));
                        } finally {
                            builder.pop(size);
                        }
                    } else {
                        gapComposer2 = gapComposer3;
                        i6 = i4;
                        it = it2;
                        navHostController = navHostController2;
                        i7 = i10;
                        str = str2;
                        ArtistNameAliases artistNameAliases2 = ArtistNameAliases.INSTANCE;
                        builder.append(ArtistNameAliases.resolve(null, str4, map));
                    }
                    if (i7 != list.size() - 1) {
                        builder.append(i7 == list.size() + (-2) ? IntIntPair$$ExternalSyntheticOutline0.m(ServerSentEventKt.SPACE, str, ServerSentEventKt.SPACE) : ", ");
                    }
                    j2 = j;
                    navHostController2 = navHostController;
                    strStringResource = str;
                    i8 = i9;
                    i4 = i6;
                    it2 = it;
                    gapComposer3 = gapComposer2;
                }
                i5 = i4;
                objRememberedValue = builder.toAnnotatedString();
                gapComposer3.updateRememberedValue(objRememberedValue);
            } else {
                i5 = i4;
            }
            gapComposer = gapComposer3;
            TextKt.m353TextZ58ophY((AnnotatedString) objRememberedValue, modifier, 0L, 0L, null, 0L, null, 0L, i2, false, i, 0, null, null, textStyle, gapComposer, i5 & 112, ((i5 >> 9) & 896) | (i5 & 57344) | ((i5 << 18) & 234881024), 241660);
        } else {
            gapComposer = gapComposer3;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda61
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    MenuKt.m1483ArtistLinksTextgjfJZyY(list, modifier, textStyle, j, i, i2, (Composer) obj, Stack.updateChangedFlags(i3 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ArtistListItem(Artist artist, Modifier modifier, Function3 function3, Function3 function32, Composer composer, int i, int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Function3 function33;
        int i5;
        Modifier modifier3;
        Function3 function34;
        Function3 function35;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        int i6;
        Modifier modifier4;
        String strPluralStringResource;
        artist.getClass();
        int i7 = artist.songCount;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1802168186);
        if ((i & 6) == 0) {
            i3 = (gapComposer.changed(artist) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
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
                    function33 = function3;
                    i3 |= gapComposer.changedInstance(function33) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 == 0) {
                    if ((i & 3072) == 0) {
                        i3 |= gapComposer.changedInstance(function32) ? 2048 : 1024;
                    }
                    byte b = 0;
                    byte b2 = 1;
                    if (gapComposer.shouldExecute(i3 & 1, (i3 & 1171) == 1170)) {
                        gapComposer.skipToGroupEnd();
                        modifier3 = modifier2;
                        function34 = function33;
                        function35 = function32;
                    } else {
                        if (i8 != 0) {
                            modifier4 = Modifier.Companion.$$INSTANCE;
                            i6 = i4;
                        } else {
                            i6 = i4;
                            modifier4 = modifier2;
                        }
                        Function3 function3RememberComposableLambda = i6 != 0 ? Expect_jvmKt.rememberComposableLambda(1654602672, new ItemsKt$$ExternalSyntheticLambda20(artist, b), gapComposer) : function33;
                        Function3 function36 = i5 != 0 ? DialogKt.lambda$1633512845 : function32;
                        String str = artist.artist.name;
                        if (i7 > 0) {
                            gapComposer.startReplaceGroup(-1011785840);
                            strPluralStringResource = MathKt.pluralStringResource(R.plurals.n_song, i7, new Object[]{Integer.valueOf(i7)}, gapComposer);
                            gapComposer.end(false);
                        } else {
                            gapComposer.startReplaceGroup(-1300512777);
                            gapComposer.end(false);
                            strPluralStringResource = null;
                        }
                        ListItem(modifier4, str, strPluralStringResource, function3RememberComposableLambda, Expect_jvmKt.rememberComposableLambda(649846756, new ArtistMenuKt$$ExternalSyntheticLambda5(artist, b2), gapComposer), function36, null, false, gapComposer, ((i3 >> 3) & 14) | 24576 | ((i3 << 3) & 7168) | ((i3 << 6) & 458752), 192);
                        modifier3 = modifier4;
                        function34 = function3RememberComposableLambda;
                        function35 = function36;
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                        recomposeScopeImplEndRestartGroup.block = new AlertDialogKt$$ExternalSyntheticLambda3(artist, modifier3, function34, function35, i, i2, (byte) 2);
                        return;
                    }
                    return;
                }
                i3 |= 3072;
                byte b3 = 0;
                byte b22 = 1;
                if (gapComposer.shouldExecute(i3 & 1, (i3 & 1171) == 1170)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            function33 = function3;
            i5 = i2 & 8;
            if (i5 == 0) {
            }
            byte b32 = 0;
            byte b222 = 1;
            if (gapComposer.shouldExecute(i3 & 1, (i3 & 1171) == 1170)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function33 = function3;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        byte b322 = 0;
        byte b2222 = 1;
        if (gapComposer.shouldExecute(i3 & 1, (i3 & 1171) == 1170)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ClickableArtistTextEntities(List list, Modifier modifier, TextStyle textStyle, long j, int i, int i2, Composer composer, int i3) {
        int i4;
        int i5;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1655762704);
        int i6 = i3 | (gapComposer.changed(list) ? 4 : 2) | (gapComposer.changed(textStyle) ? 256 : 128) | (gapComposer.changed(j) ? 2048 : 1024) | 196608;
        if (gapComposer.shouldExecute(i6 & 1, (74899 & i6) != 74898)) {
            gapComposer.startDefaults();
            if ((i3 & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                i5 = 2;
            } else {
                gapComposer.skipToGroupEnd();
                i5 = i2;
            }
            gapComposer.endDefaults();
            boolean z = (i6 & 14) == 4;
            Object objRememberedValue = gapComposer.rememberedValue();
            if (!z) {
                Object obj = objRememberedValue;
                if (objRememberedValue == Composer.Companion.Empty) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ArtistEntity artistEntity = (ArtistEntity) it.next();
                        arrayList.add(new ArtistLink(artistEntity.id, artistEntity.name));
                    }
                    gapComposer.updateRememberedValue(arrayList);
                    obj = arrayList;
                }
                m1483ArtistLinksTextgjfJZyY((List) obj, modifier, textStyle, j, i, i5, gapComposer, i6 & 524272);
                i4 = i5;
            }
        } else {
            gapComposer.skipToGroupEnd();
            i4 = i2;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new IconKt$$ExternalSyntheticLambda2(list, modifier, textStyle, j, i, i4, i3);
        }
    }

    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [boolean, int] */
    public static final void GlassToggle(boolean z, final Function1 function1, final Modifier modifier, final boolean z2, Composer composer, final int i) {
        int i2;
        AnimateAsState animateAsState;
        RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$1;
        AnimateAsState animateAsState2;
        NeverEqualPolicy neverEqualPolicy;
        ?? r3;
        Modifier modifierPointerInput;
        final boolean z3 = z;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1254146753);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changed(z3) ? 4 : 2) | i;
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
            i2 |= gapComposer.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gapComposer.changed((Object) null) ? 16384 : 8192;
        }
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 9363) != 9362)) {
            ColorScheme colorScheme = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme;
            boolean z4 = ColorKt.m494luminance8_81llA(colorScheme.surface) < 0.5f;
            gapComposer.startReplaceGroup(-365100004);
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy2) {
                objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer);
            }
            MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) objRememberedValue;
            gapComposer.end(false);
            MutableState mutableStateCollectIsPressedAsState = coil3.size.SizeKt.collectIsPressedAsState(mutableInteractionSourceImpl, gapComposer, 0);
            final HapticFeedback hapticFeedback = (HapticFeedback) gapComposer.consume(CompositionLocalsKt.LocalHapticFeedback);
            int i3 = i2;
            AnimateAsState animateAsStateM18animateDpAsStateAjpBEmI = AnimateAsStateKt.m18animateDpAsStateAjpBEmI(((Boolean) mutableStateCollectIsPressedAsState.getValue()).booleanValue() ? 46.0f : 38.0f, ArcSplineKt.spring$default(0.55f, 600.0f, null, 4), "toggleThumbW", gapComposer, 432, 8);
            AnimateAsState animateAsStateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(z3 ? 1.0f : 0.0f, ArcSplineKt.spring$default(0.6f, 520.0f, null, 4), "toggleFraction", gapComposer, 3120, 20);
            boolean z5 = z4;
            AnimateAsState animateAsStateM17animateColorAsStateeuL9pac = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(z ? colorScheme.primary : z5 ? ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.22f, Color.m483getColorSpaceimpl(-4294967296L)) : ColorKt.Color(Color.m485getRedimpl(-72057594037927936L), Color.m484getGreenimpl(-72057594037927936L), Color.m482getBlueimpl(-72057594037927936L), 0.16f, Color.m483getColorSpaceimpl(-72057594037927936L)), null, "toggleTrack", gapComposer, 384, 10);
            gapComposer = gapComposer;
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy2) {
                objRememberedValue2 = RoundedCornerShapeKt.RoundedCornerShape(50);
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            RoundedCornerShape roundedCornerShape = (RoundedCornerShape) objRememberedValue2;
            boolean z6 = z2 && function1 != null;
            Modifier modifierClip = ClipKt.clip(ClipKt.alpha(SizeKt.m152sizeVpY3zN4(modifier, 54.0f, 32.0f), z2 ? 1.0f : 0.45f), roundedCornerShape);
            long j = ((Color) animateAsStateM17animateColorAsStateeuL9pac.getValue()).value;
            RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$12 = ColorKt.RectangleShape;
            Modifier modifierM43borderziNgDLE = ImageKt.m43borderziNgDLE(ImageKt.m39backgroundbw27NRU(modifierClip, j, rectangleShapeKt$RectangleShape$12), 0.8f, Lock.m11verticalGradient8A3gB4$default(CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), z5 ? 0.28f : 0.6f, Color.m483getColorSpaceimpl(-4294967296L))), new Color(ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.05f, Color.m483getColorSpaceimpl(-4294967296L)))}), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 14), roundedCornerShape);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            if (z6) {
                gapComposer.startReplaceGroup(-363664177);
                Role role = new Role(2);
                boolean zChangedInstance = gapComposer.changedInstance(hapticFeedback);
                int i4 = i3 & 112;
                boolean z7 = zChangedInstance | (i4 == 32);
                Object objRememberedValue3 = gapComposer.rememberedValue();
                if (z7 || objRememberedValue3 == neverEqualPolicy2) {
                    objRememberedValue3 = new QuickJs$$ExternalSyntheticLambda1(hapticFeedback, function1, (byte) 28);
                    gapComposer.updateRememberedValue(objRememberedValue3);
                }
                z3 = z;
                rectangleShapeKt$RectangleShape$1 = rectangleShapeKt$RectangleShape$12;
                animateAsState2 = animateAsStateAnimateFloatAsState;
                neverEqualPolicy = neverEqualPolicy2;
                animateAsState = animateAsStateM18animateDpAsStateAjpBEmI;
                Modifier modifierM182toggleableO2vRcR0 = SelectableKt.m182toggleableO2vRcR0(companion, z3, mutableInteractionSourceImpl, null, true, role, (Function1) objRememberedValue3);
                Boolean boolValueOf = Boolean.valueOf(z3);
                boolean zChangedInstance2 = ((i3 & 14) == 4) | gapComposer.changedInstance(hapticFeedback) | (i4 == 32);
                Object objRememberedValue4 = gapComposer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue4 == neverEqualPolicy) {
                    objRememberedValue4 = new PointerInputEventHandler() { // from class: com.metrolist.music.ui.component.GlassSwitchKt$GlassToggle$2$1
                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
                            Object objDetectHorizontalDragGestures = ScrollableKt.detectHorizontalDragGestures(pointerInputScope, new BorderKt$$ExternalSyntheticLambda1((byte) 26), new ScrollKt$$ExternalSyntheticLambda0((byte) 15), new ScrollKt$$ExternalSyntheticLambda0((byte) 16), new StringValuesKt$$ExternalSyntheticLambda1(z3, (Object) hapticFeedback, (Object) function1, (byte) 4), continuation);
                            return objDetectHorizontalDragGestures == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                        }
                    };
                    gapComposer.updateRememberedValue(objRememberedValue4);
                }
                modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM182toggleableO2vRcR0, boolValueOf, (PointerInputEventHandler) objRememberedValue4);
                r3 = 0;
                gapComposer.end(false);
            } else {
                z3 = z;
                animateAsState = animateAsStateM18animateDpAsStateAjpBEmI;
                rectangleShapeKt$RectangleShape$1 = rectangleShapeKt$RectangleShape$12;
                animateAsState2 = animateAsStateAnimateFloatAsState;
                neverEqualPolicy = neverEqualPolicy2;
                r3 = 0;
                gapComposer.startReplaceGroup(1650877383);
                gapComposer.end(false);
                modifierPointerInput = companion;
            }
            Modifier modifierThen = modifierM43borderziNgDLE.then(modifierPointerInput);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, r3);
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
            Modifier modifierAlign = BoxScopeInstance.INSTANCE.align(companion, Alignment.Companion.CenterStart);
            boolean zChanged = gapComposer.changed(animateAsState) | gapComposer.changed(animateAsState2);
            Object objRememberedValue5 = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue5 == neverEqualPolicy) {
                objRememberedValue5 = new TooltipKt$$ExternalSyntheticLambda7(animateAsState, animateAsState2, (byte) 2);
                gapComposer.updateRememberedValue(objRememberedValue5);
            }
            Modifier modifierM152sizeVpY3zN4 = SizeKt.m152sizeVpY3zN4(OffsetKt.offset(modifierAlign, (Function1) objRememberedValue5), ((Dp) animateAsState.getValue()).value, 28.0f);
            boolean zChanged2 = gapComposer.changed(mutableStateCollectIsPressedAsState);
            Object objRememberedValue6 = gapComposer.rememberedValue();
            byte b = 12;
            if (zChanged2 || objRememberedValue6 == neverEqualPolicy) {
                objRememberedValue6 = new TooltipKt$$ExternalSyntheticLambda5(mutableStateCollectIsPressedAsState, b);
                gapComposer.updateRememberedValue(objRememberedValue6);
            }
            Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(ClipKt.clip(ColorKt.graphicsLayer(modifierM152sizeVpY3zN4, (Function1) objRememberedValue6), RoundedCornerShapeKt.RoundedCornerShape(50)), ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), ((Boolean) mutableStateCollectIsPressedAsState.getValue()).booleanValue() ? 0.9f : 0.98f, Color.m483getColorSpaceimpl(-4294967296L)), rectangleShapeKt$RectangleShape$1);
            Object objRememberedValue7 = gapComposer.rememberedValue();
            if (objRememberedValue7 == neverEqualPolicy) {
                objRememberedValue7 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 12);
                gapComposer.updateRememberedValue(objRememberedValue7);
            }
            BoxKt.Box(ClipKt.drawWithContent(modifierM39backgroundbw27NRU, (Function1) objRememberedValue7), gapComposer, r3);
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.GlassSwitchKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    MenuKt.GlassToggle(z3, function1, modifier, z2, (Composer) obj, Stack.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0223  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void GridItem(final Modifier modifier, final ComposableLambdaImpl composableLambdaImpl, final ComposableLambdaImpl composableLambdaImpl2, Function3 function3, final ComposableLambdaImpl composableLambdaImpl3, float f, final boolean z, Composer composer, final int i, final int i2) {
        int i3;
        Function3 function32;
        int i4;
        float f2;
        final Function3 function33;
        final float f3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0;
        Modifier modifierDrawBehind;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-430340242);
        if ((i & 6) == 0) {
            i3 = (gapComposer.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gapComposer.changedInstance(composableLambdaImpl2) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else {
            if ((i & 3072) == 0) {
                function32 = function3;
                i3 |= gapComposer.changedInstance(function32) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= gapComposer.changedInstance(composableLambdaImpl3) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    i3 |= gapComposer.changed(f2) ? 131072 : 65536;
                }
                if ((1572864 & i) == 0) {
                    i3 |= gapComposer.changed(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                }
                if (gapComposer.shouldExecute(i3 & 1, (599187 & i3) != 599186)) {
                    Function3 function34 = i5 != 0 ? DialogKt.f14lambda$127042684 : function32;
                    float f4 = i4 != 0 ? 1.0f : f2;
                    float fCurrentGridThumbnailHeight = currentGridThumbnailHeight(gapComposer);
                    long j = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.onSurface;
                    long jColor = ColorKt.Color(Color.m485getRedimpl(j), Color.m484getGreenimpl(j), Color.m482getBlueimpl(j), 0.08f, Color.m483getColorSpaceimpl(j));
                    Modifier modifierFillMaxWidth = z ? SizeKt.fillMaxWidth(OffsetKt.m136paddingVpY3zN4(DialogKt.pressScale(modifier, 0.97f), 12.0f, 8.0f), 1.0f) : SizeKt.m155width3ABfNKs(OffsetKt.m136paddingVpY3zN4(DialogKt.pressScale(modifier, 0.97f), 12.0f, 8.0f), (fCurrentGridThumbnailHeight * f4) + CropImageView.DEFAULT_ASPECT_RATIO);
                    int i6 = i3;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer, 0);
                    int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierFillMaxWidth);
                    ComposeUiNode.Companion.getClass();
                    gapComposer.startReusableNode();
                    boolean z2 = gapComposer.inserting;
                    TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
                    if (z2) {
                        gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Stack.m390setimpl(gapComposer, columnMeasurePolicy, updater$$ExternalSyntheticLambda02);
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda03);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda04);
                    Stack.m389reconcileimpl(gapComposer);
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05 = ComposeUiNode.Companion.SetModifier;
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda05);
                    BiasAlignment biasAlignment = Alignment.Companion.Center;
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier modifierThen = (z ? SizeKt.fillMaxWidth(companion, 1.0f) : SizeKt.m145height3ABfNKs(companion, fCurrentGridThumbnailHeight)).then(new AspectRatioElement(f4));
                    if (UiStyleKt.isGlassStyle(gapComposer)) {
                        gapComposer.startReplaceGroup(-1731515002);
                        gapComposer.end(false);
                        updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda03;
                        modifierDrawBehind = companion;
                    } else {
                        gapComposer.startReplaceGroup(-1731440602);
                        boolean zChanged = gapComposer.changed(jColor);
                        updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda03;
                        Object objRememberedValue = gapComposer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                            objRememberedValue = new InnerTube$$ExternalSyntheticLambda2(jColor, (byte) 7);
                            gapComposer.updateRememberedValue(objRememberedValue);
                        }
                        modifierDrawBehind = ClipKt.drawBehind(companion, (Function1) objRememberedValue);
                        gapComposer.end(false);
                    }
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda0;
                    float f5 = f4;
                    OffsetKt.BoxWithConstraints(modifierThen.then(modifierDrawBehind), biasAlignment, Expect_jvmKt.rememberComposableLambda(1314702906, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl3, (byte) 4), gapComposer), gapComposer, 3120, 4);
                    OffsetKt.Spacer(gapComposer, SizeKt.m145height3ABfNKs(companion, 8.0f));
                    composableLambdaImpl.invoke(gapComposer, Integer.valueOf((i6 >> 3) & 14));
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Start, Alignment.Companion.CenterVertically, gapComposer, 48);
                    int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, companion);
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Stack.m390setimpl(gapComposer, rowMeasurePolicy, updater$$ExternalSyntheticLambda02);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda06);
                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda04, gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda05);
                    int i7 = i6 >> 6;
                    function34.invoke(RowScopeInstance.INSTANCE, gapComposer, Integer.valueOf(6 | (i7 & 112)));
                    composableLambdaImpl2.invoke(gapComposer, Integer.valueOf(i7 & 14));
                    gapComposer.end(true);
                    gapComposer.end(true);
                    function33 = function34;
                    f3 = f5;
                } else {
                    gapComposer.skipToGroupEnd();
                    function33 = function32;
                    f3 = f2;
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            MenuKt.GridItem(modifier, composableLambdaImpl, composableLambdaImpl2, function33, composableLambdaImpl3, f3, z, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 196608;
            f2 = f;
            if ((1572864 & i) == 0) {
            }
            if (gapComposer.shouldExecute(i3 & 1, (599187 & i3) != 599186)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        function32 = function3;
        if ((i & 24576) == 0) {
        }
        i4 = i2 & 32;
        if (i4 != 0) {
        }
        f2 = f;
        if ((1572864 & i) == 0) {
        }
        if (gapComposer.shouldExecute(i3 & 1, (599187 & i3) != 599186)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void HideOnScrollFAB(final BoxScope boxScope, boolean z, final LazyListState lazyListState, final int i, final Function0 function0, Function0 function02, Composer composer, final int i2, final int i3) {
        int i4;
        boolean z2;
        int i5;
        Function0 function03;
        final boolean z3;
        final Function0 function04;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        boolean z4;
        lazyListState.getClass();
        function0.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-213761725);
        if ((i2 & 6) == 0) {
            i4 = (gapComposer.changed(boxScope) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                z2 = z;
                i4 |= gapComposer.changed(z2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i4 |= gapComposer.changed(lazyListState) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                i4 |= gapComposer.changed(i) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                i4 |= gapComposer.changedInstance(function0) ? 16384 : 8192;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((196608 & i2) == 0) {
                    function03 = function02;
                    i4 |= gapComposer.changedInstance(function03) ? 131072 : 65536;
                }
                if (gapComposer.shouldExecute(i4 & 1, (74899 & i4) != 74898)) {
                    if (i6 != 0) {
                        z2 = true;
                    }
                    Function0 function05 = i5 != 0 ? null : function03;
                    if (z2) {
                        gapComposer.startReplaceGroup(733420914);
                        boolean zIsScrollingUp = AppBarKt.isScrollingUp(lazyListState, gapComposer, (i4 >> 6) & 14);
                        gapComposer.end(false);
                        z4 = zIsScrollingUp;
                    } else {
                        gapComposer.startReplaceGroup(1261213091);
                        gapComposer.end(false);
                        z4 = false;
                    }
                    Object objRememberedValue = gapComposer.rememberedValue();
                    NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                    if (objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 13);
                        gapComposer.updateRememberedValue(objRememberedValue);
                    }
                    EnterTransitionImpl enterTransitionImplSlideInVertically$default = EnterExitTransitionKt.slideInVertically$default(1, (Function1) objRememberedValue);
                    Object objRememberedValue2 = gapComposer.rememberedValue();
                    if (objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 13);
                        gapComposer.updateRememberedValue(objRememberedValue2);
                    }
                    CrossfadeKt.AnimatedVisibility(z4, OffsetKt.windowInsetsPadding(boxScope.align(Modifier.Companion.$$INSTANCE, Alignment.Companion.BottomEnd), new LimitInsets((WindowInsets) gapComposer.consume(MainActivityKt.LocalPlayerAwareWindowInsets), 47)), enterTransitionImplSlideInVertically$default, EnterExitTransitionKt.slideOutVertically$default(1, (Function1) objRememberedValue2), null, Expect_jvmKt.rememberComposableLambda(-540400277, new HideOnScrollFABKt$$ExternalSyntheticLambda1(function05, function0, i), gapComposer), gapComposer, 200064, 16);
                    boolean z5 = z2;
                    function04 = function05;
                    z3 = z5;
                } else {
                    gapComposer.skipToGroupEnd();
                    z3 = z2;
                    function04 = function03;
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.HideOnScrollFABKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            MenuKt.HideOnScrollFAB(boxScope, z3, lazyListState, i, function0, function04, (Composer) obj, Stack.updateChangedFlags(i2 | 1), i3);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i4 |= 196608;
            function03 = function02;
            if (gapComposer.shouldExecute(i4 & 1, (74899 & i4) != 74898)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        z2 = z;
        if ((i2 & 384) == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        i5 = i3 & 16;
        if (i5 != 0) {
        }
        function03 = function02;
        if (gapComposer.shouldExecute(i4 & 1, (74899 & i4) != 74898)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    public static final void IconButton(Function0 function0, Function0 function02, Modifier modifier, boolean z, IconButtonColors iconButtonColors, MutableInteractionSourceImpl mutableInteractionSourceImpl, Function2 function2, Composer composer, int i) {
        Function2 function22;
        Modifier modifier2;
        boolean z2;
        IconButtonColors iconButtonColors2;
        MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        IconButtonColors iconButtonColors3;
        Modifier modifier3;
        boolean z3;
        MutableInteractionSourceImpl mutableInteractionSourceImpl3;
        function0.getClass();
        function02.getClass();
        function2.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(9226754);
        int i2 = i | (gapComposer.changedInstance(function0) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= gapComposer.changedInstance(function02) ? 32 : 16;
        }
        int i3 = i2 | 208256;
        if (gapComposer.shouldExecute(i3 & 1, (599187 & i3) != 599186)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                IconButtonColors iconButtonColors4 = CardKt.iconButtonColors(gapComposer);
                Object objRememberedValue = gapComposer.rememberedValue();
                if (objRememberedValue == Composer.Companion.Empty) {
                    objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer);
                }
                iconButtonColors3 = iconButtonColors4;
                modifier3 = Modifier.Companion.$$INSTANCE;
                z3 = true;
                mutableInteractionSourceImpl3 = (MutableInteractionSourceImpl) objRememberedValue;
            } else {
                gapComposer.skipToGroupEnd();
                modifier3 = modifier;
                z3 = z;
                iconButtonColors3 = iconButtonColors;
                mutableInteractionSourceImpl3 = mutableInteractionSourceImpl;
            }
            gapComposer.endDefaults();
            HorizontalAlignmentLine horizontalAlignmentLine = InteractiveComponentSizeKt.MinimumInteractiveTopAlignmentLine;
            Modifier modifierM47combinedClickableauXiCPI$default = ImageKt.m47combinedClickableauXiCPI$default(ImageKt.m39backgroundbw27NRU(ClipKt.clip(SizeKt.m154sizeInqDBjuR0$default(modifier3.then(MinimumInteractiveModifier.INSTANCE), 48.0f, 48.0f, CropImageView.DEFAULT_ASPECT_RATIO, 12), RoundedCornerShapeKt.CircleShape), iconButtonColors3.containerColor, ColorKt.RectangleShape), mutableInteractionSourceImpl3, RippleKt.m313rippleOu1YvPQ$default(false, 24.0f, 0L, null, 252), z3, new Role(0), function02, function0, 424);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM47combinedClickableauXiCPI$default);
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
            function22 = function2;
            Stack.CompositionLocalProvider(Fragment$5$$ExternalSyntheticOutline0.m(iconButtonColors3.contentColor, ContentColorKt.LocalContentColor), function22, gapComposer, 56);
            gapComposer.end(true);
            mutableInteractionSourceImpl2 = mutableInteractionSourceImpl3;
            z2 = z3;
            iconButtonColors2 = iconButtonColors3;
            modifier2 = modifier3;
        } else {
            function22 = function2;
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
            z2 = z;
            iconButtonColors2 = iconButtonColors;
            mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new IconButtonKt$$ExternalSyntheticLambda4(function0, function02, modifier2, z2, iconButtonColors2, mutableInteractionSourceImpl2, function22, i);
        }
    }

    public static final void IntegrationCard(String str, List list, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1754160303);
        int i2 = (gapComposer.changed(str) ? 4 : 2) | i | (gapComposer.changedInstance(list) ? 32 : 16);
        byte b = 10;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 19) != 18)) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IntegrationCardItem integrationCardItem = (IntegrationCardItem) it.next();
                arrayList.add(new Material3SettingsItem(integrationCardItem.icon, integrationCardItem.title, integrationCardItem.description, integrationCardItem.trailingContent, false, false, integrationCardItem.onClick, 130));
            }
            Material3SettingsGroup(str, arrayList, null, gapComposer, i2 & 14, 12);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda1(str, list, i, b);
        }
    }

    /* renamed from: IntervalIndicator-FHprtrg, reason: not valid java name */
    public static final void m1484IntervalIndicatorFHprtrg(final long j, final long j2, final Function0 function0, final boolean z, final long j3, final Modifier modifier, Composer composer, final int i) {
        function0.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(193132319);
        int i2 = i | (gapComposer.changed(j) ? 4 : 2) | (gapComposer.changed(j2) ? 32 : 16) | (gapComposer.changedInstance(function0) ? 256 : 128) | (gapComposer.changed(z) ? 2048 : 1024) | (gapComposer.changed(j3) ? 16384 : 8192) | (gapComposer.changed(modifier) ? 131072 : 65536);
        if (gapComposer.shouldExecute(i2 & 1, (74899 & i2) != 74898)) {
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = ArcSplineKt.Animatable$default(CropImageView.DEFAULT_ASPECT_RATIO);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            Animatable animatable = (Animatable) objRememberedValue;
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = ArcSplineKt.Animatable$default(CropImageView.DEFAULT_ASPECT_RATIO);
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            Animatable animatable2 = (Animatable) objRememberedValue2;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zChangedInstance = ((i2 & 7168) == 2048) | gapComposer.changedInstance(animatable2) | gapComposer.changedInstance(animatable);
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = new EditorialComponentsKt$popWhen$1$1$1(z, animatable2, animatable, (Continuation) null);
                gapComposer.updateRememberedValue(objRememberedValue3);
            }
            Stack.LaunchedEffect(gapComposer, boolValueOf, (Function2) objRememberedValue3);
            Modifier modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(SizeKt.m145height3ABfNKs(modifier, (((Number) animatable2.getValue()).floatValue() * 72.0f) + CropImageView.DEFAULT_ASPECT_RATIO), CropImageView.DEFAULT_ASPECT_RATIO, (((Number) animatable2.getValue()).floatValue() * 16.0f) + CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 13);
            boolean zChangedInstance2 = gapComposer.changedInstance(animatable);
            Object objRememberedValue4 = gapComposer.rememberedValue();
            byte b = 6;
            if (zChangedInstance2 || objRememberedValue4 == neverEqualPolicy) {
                objRememberedValue4 = new MiniPlayerKt$$ExternalSyntheticLambda2(animatable, b);
                gapComposer.updateRememberedValue(objRememberedValue4);
            }
            Modifier modifierGraphicsLayer = ColorKt.graphicsLayer(modifierM139paddingqDBjuR0$default, (Function1) objRememberedValue4);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierGraphicsLayer);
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
            Modifier modifierM151size3ABfNKs = SizeKt.m151size3ABfNKs(Modifier.Companion.$$INSTANCE, 32.0f);
            long jColor = ColorKt.Color(Color.m485getRedimpl(j3), Color.m484getGreenimpl(j3), Color.m482getBlueimpl(j3), 0.2f, Color.m483getColorSpaceimpl(j3));
            boolean z2 = ((i2 & 112) == 32) | ((i2 & 14) == 4) | ((i2 & 896) == 256);
            Object objRememberedValue5 = gapComposer.rememberedValue();
            if (z2 || objRememberedValue5 == neverEqualPolicy) {
                Function0 function02 = new Function0() { // from class: com.metrolist.music.ui.component.LyricsCommonKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        long j4 = j2;
                        long j5 = j;
                        float fCoerceIn = CropImageView.DEFAULT_ASPECT_RATIO;
                        if (j4 > j5) {
                            fCoerceIn = UuidKt.coerceIn((((Number) function0.invoke()).longValue() - j5) / (j4 - j5), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                        }
                        return Float.valueOf(fCoerceIn);
                    }
                };
                gapComposer.updateRememberedValue(function02);
                objRememberedValue5 = function02;
            }
            DialogKt.m1463CircularProgressIndicatorIyT6zlY((Function0) objRememberedValue5, modifierM151size3ABfNKs, j3, 2.0f, jColor, 0, CropImageView.DEFAULT_ASPECT_RATIO, gapComposer, ((i2 >> 6) & 896) | 3120);
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(j, j2, function0, z, j3, modifier, i) { // from class: com.metrolist.music.ui.component.LyricsCommonKt$$ExternalSyntheticLambda2
                public final /* synthetic */ long f$0;
                public final /* synthetic */ long f$1;
                public final /* synthetic */ Function0 f$2;
                public final /* synthetic */ boolean f$3;
                public final /* synthetic */ long f$4;
                public final /* synthetic */ Modifier f$5;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(1);
                    MenuKt.m1484IntervalIndicatorFHprtrg(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ItemThumbnail(final String str, final boolean z, final boolean z2, final RoundedCornerShape roundedCornerShape, Modifier modifier, Integer num, boolean z3, float f, int i, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        Integer num2;
        int i6;
        boolean z4;
        int i7;
        int i8;
        int i9;
        final int i10;
        final Modifier modifier3;
        final Integer num3;
        final boolean z5;
        final float f2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        boolean z6;
        GapComposer gapComposer;
        FillElement fillElement;
        boolean z7;
        boolean z8;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1637489862);
        if ((i2 & 6) == 0) {
            i4 = (gapComposer2.changed(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gapComposer2.changed(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gapComposer2.changed(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= gapComposer2.changed(roundedCornerShape) ? 2048 : 1024;
        }
        int i11 = i3 & 16;
        if (i11 != 0) {
            i4 |= 24576;
        } else {
            if ((i2 & 24576) == 0) {
                modifier2 = modifier;
                i4 |= gapComposer2.changed(modifier2) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 == 0) {
                i4 |= 196608;
            } else {
                if ((196608 & i2) == 0) {
                    num2 = num;
                    i4 |= gapComposer2.changed(num2) ? 131072 : 65536;
                }
                i6 = i3 & 64;
                if (i6 != 0) {
                    i4 |= 1572864;
                } else {
                    if ((1572864 & i2) == 0) {
                        z4 = z3;
                        i4 |= gapComposer2.changed(z4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                    }
                    i7 = 12582912 | i4;
                    i8 = i3 & 256;
                    if (i8 != 0) {
                        if ((100663296 & i2) == 0) {
                            i7 |= gapComposer2.changed(i) ? 67108864 : 33554432;
                        }
                        i9 = i7;
                        if (gapComposer2.shouldExecute(i9 & 1, (i7 & 38347923) != 38347922)) {
                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                            if (i11 != 0) {
                                modifier2 = companion;
                            }
                            Integer num4 = i5 != 0 ? null : num2;
                            boolean z9 = i6 != 0 ? false : z4;
                            int i12 = i8 != 0 ? 544 : i;
                            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = UtilsKt.rememberPreference(PreferenceKeysKt.CropAlbumArtKey, Boolean.FALSE, gapComposer2, 48);
                            Context context = (Context) gapComposer2.consume(AndroidCompositionLocals_androidKt.LocalContext);
                            boolean z10 = ((i9 & 14) == 4) | ((i9 & 234881024) == 67108864);
                            Object objRememberedValue = gapComposer2.rememberedValue();
                            if (z10 || objRememberedValue == Composer.Companion.Empty) {
                                ImageRequest.Builder builder = new ImageRequest.Builder(context);
                                builder.data = str != null ? YouTubeUtilsKt.resize(str, Integer.valueOf(i12), Integer.valueOf(i12)) : null;
                                CachePolicy cachePolicy = CachePolicy.ENABLED;
                                builder.memoryCachePolicy = cachePolicy;
                                builder.diskCachePolicy = cachePolicy;
                                builder.networkCachePolicy = cachePolicy;
                                objRememberedValue = builder.build();
                                gapComposer2.updateRememberedValue(objRememberedValue);
                            }
                            ImageRequest imageRequest = (ImageRequest) objRememberedValue;
                            BiasAlignment biasAlignment = Alignment.Companion.Center;
                            FillElement fillElement2 = SizeKt.FillWholeMaxSize;
                            Modifier modifierClip = ClipKt.clip(modifier2.then(fillElement2).then(new AspectRatioElement(1.0f)), roundedCornerShape);
                            int i13 = i12;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                            Integer num5 = num4;
                            Modifier modifier4 = modifier2;
                            int iHashCode = Long.hashCode(gapComposer2.compositeKeyHashCode);
                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer2.currentCompositionLocalScope();
                            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer2, modifierClip);
                            ComposeUiNode.Companion.getClass();
                            gapComposer2.startReusableNode();
                            boolean z11 = gapComposer2.inserting;
                            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
                            if (z11) {
                                gapComposer2.createNode(textKt$$ExternalSyntheticLambda3);
                            } else {
                                gapComposer2.useNode();
                            }
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
                            Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                            Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            boolean z12 = z9;
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
                            Stack.m390setimpl(gapComposer2, numValueOf, updater$$ExternalSyntheticLambda03);
                            Stack.m389reconcileimpl(gapComposer2);
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
                            Stack.m390setimpl(gapComposer2, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
                            if (num5 == null) {
                                gapComposer2.startReplaceGroup(-1226378866);
                                AsyncImageKt.m849AsyncImage10Xjiaw(imageRequest, ClipKt.clip(SizeKt.fillMaxWidth(companion, 1.0f), roundedCornerShape), ((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue()).booleanValue() ? ContentScale.Companion.Crop : ContentScale.Companion.Fit, gapComposer2, 48, 1976);
                                gapComposer2 = gapComposer2;
                                z6 = false;
                                gapComposer2.end(false);
                            } else {
                                z6 = false;
                                gapComposer2.startReplaceGroup(-1226084490);
                                gapComposer2.end(false);
                            }
                            if (num5 != null) {
                                gapComposer2.startReplaceGroup(-1226023513);
                                if (z) {
                                    gapComposer2.startReplaceGroup(-1226004572);
                                    if (z2) {
                                        gapComposer2.startReplaceGroup(-1225960676);
                                        GapComposer gapComposer3 = gapComposer2;
                                        z8 = false;
                                        fillElement = fillElement2;
                                        m1489PlayingIndicatorc5303Zs(((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary, SizeKt.m145height3ABfNKs(companion, 18.0f), 0, 3.0f, 1.0f, gapComposer3, 27696, 4);
                                        gapComposer = gapComposer3;
                                        gapComposer.end(false);
                                    } else {
                                        z8 = z6;
                                        GapComposer gapComposer4 = gapComposer2;
                                        fillElement = fillElement2;
                                        gapComposer4.startReplaceGroup(-1225688837);
                                        IconKt.m290Iconww6aTOc(IntMath.painterResource(R.drawable.play, z8 ? 1 : 0, gapComposer4), (String) null, (Modifier) null, ((MaterialTheme$Values) gapComposer4.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary, gapComposer4, 56, 4);
                                        gapComposer = gapComposer4;
                                        gapComposer.end(z8);
                                    }
                                    gapComposer.end(z8);
                                } else {
                                    GapComposer gapComposer5 = gapComposer2;
                                    fillElement = fillElement2;
                                    gapComposer5.startReplaceGroup(-1225403451);
                                    String strValueOf = String.valueOf(num5.intValue());
                                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                                    TextKt.m352TextNvy7gAk(strValueOf, null, ((MaterialTheme$Values) gapComposer5.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer5.consume(staticProvidableCompositionLocal)).typography.labelLarge, gapComposer5, 0, 0, 131066);
                                    gapComposer = gapComposer5;
                                    z8 = false;
                                    gapComposer.end(false);
                                }
                                gapComposer.end(z8);
                            } else {
                                gapComposer = gapComposer2;
                                fillElement = fillElement2;
                                if (z) {
                                    gapComposer.startReplaceGroup(-1225157032);
                                    ActiveCoverChip(z2, null, gapComposer, ((i9 >> 3) & 112) | 6);
                                    gapComposer.end(false);
                                } else {
                                    gapComposer.startReplaceGroup(-1225097450);
                                    gapComposer.end(false);
                                }
                            }
                            if (z12) {
                                gapComposer.startReplaceGroup(-1225028723);
                                Modifier modifierZIndex = ZIndexModifierKt.zIndex(fillElement, 1.0f);
                                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = MaterialThemeKt._localMaterialTheme;
                                Modifier modifierM42borderxT4_qwU = ImageKt.m42borderxT4_qwU(modifierZIndex, 2.0f, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal2)).colorScheme.primary, roundedCornerShape);
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM42borderxT4_qwU);
                                gapComposer.startReusableNode();
                                if (gapComposer.inserting) {
                                    gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                                } else {
                                    gapComposer.useNode();
                                }
                                Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy2, updater$$ExternalSyntheticLambda0);
                                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
                                Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                                Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(OffsetKt.m135padding3ABfNKs(BoxScopeInstance.INSTANCE.align(companion, Alignment.Companion.TopStart), 4.0f), 18.0f), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal2)).colorScheme.primary, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(4.0f));
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                int iHashCode3 = Long.hashCode(gapComposer.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM39backgroundbw27NRU);
                                gapComposer.startReusableNode();
                                if (gapComposer.inserting) {
                                    gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                                } else {
                                    gapComposer.useNode();
                                }
                                Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy3, updater$$ExternalSyntheticLambda0);
                                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
                                Stack.m390setimpl(gapComposer, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda04);
                                GapComposer gapComposer6 = gapComposer;
                                IconKt.m290Iconww6aTOc(IntMath.painterResource(R.drawable.done, 0, gapComposer), (String) null, SizeKt.m151size3ABfNKs(companion, 14.0f), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal2)).colorScheme.onPrimary, gapComposer6, 440, 0);
                                gapComposer2 = gapComposer6;
                                z7 = true;
                                Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, true, true, false);
                            } else {
                                gapComposer2 = gapComposer;
                                z7 = true;
                                gapComposer2.startReplaceGroup(-1224118346);
                                gapComposer2.end(false);
                            }
                            gapComposer2.end(z7);
                            i10 = i13;
                            num3 = num5;
                            modifier3 = modifier4;
                            z5 = z12;
                            f2 = 1.0f;
                        } else {
                            gapComposer2.skipToGroupEnd();
                            i10 = i;
                            modifier3 = modifier2;
                            num3 = num2;
                            z5 = z4;
                            f2 = f;
                        }
                        recomposeScopeImplEndRestartGroup = gapComposer2.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup != null) {
                            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda54
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    MenuKt.ItemThumbnail(str, z, z2, roundedCornerShape, modifier3, num3, z5, f2, i10, (Composer) obj, Stack.updateChangedFlags(i2 | 1), i3);
                                    return Unit.INSTANCE;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i7 = 113246208 | i4;
                    i9 = i7;
                    if (gapComposer2.shouldExecute(i9 & 1, (i7 & 38347923) != 38347922)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer2.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup != null) {
                    }
                }
                z4 = z3;
                i7 = 12582912 | i4;
                i8 = i3 & 256;
                if (i8 != 0) {
                }
                i9 = i7;
                if (gapComposer2.shouldExecute(i9 & 1, (i7 & 38347923) != 38347922)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer2.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                }
            }
            num2 = num;
            i6 = i3 & 64;
            if (i6 != 0) {
            }
            z4 = z3;
            i7 = 12582912 | i4;
            i8 = i3 & 256;
            if (i8 != 0) {
            }
            i9 = i7;
            if (gapComposer2.shouldExecute(i9 & 1, (i7 & 38347923) != 38347922)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer2.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 32;
        if (i5 == 0) {
        }
        num2 = num;
        i6 = i3 & 64;
        if (i6 != 0) {
        }
        z4 = z3;
        i7 = 12582912 | i4;
        i8 = i3 & 256;
        if (i8 != 0) {
        }
        i9 = i7;
        if (gapComposer2.shouldExecute(i9 & 1, (i7 & 38347923) != 38347922)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer2.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    public static final void LibrarySearchEmptyPlaceholder(int i, final int i2, final int i3, Composer composer, final Modifier modifier, String str) {
        int i4;
        final int i5;
        final String str2;
        int i6;
        int i7;
        int i8;
        String str3;
        String strM;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1312870066);
        int i9 = (gapComposer.changed(modifier) ? 4 : 2) | i2 | (((i3 & 2) == 0 && gapComposer.changed(i)) ? 32 : 16);
        int i10 = i3 & 4;
        if (i10 != 0) {
            i4 = i9 | 384;
        } else {
            i4 = i9 | (gapComposer.changed(str) ? 256 : 128);
        }
        if (gapComposer.shouldExecute(i4 & 1, (i4 & 147) != 146)) {
            gapComposer.startDefaults();
            if ((i2 & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                    i6 = R.drawable.search;
                } else {
                    i6 = i;
                }
                if (i10 != 0) {
                    int i11 = i6;
                    i7 = i4;
                    i8 = i11;
                    str3 = null;
                } else {
                    int i12 = i6;
                    i7 = i4;
                    i8 = i12;
                    str3 = str;
                }
            } else {
                gapComposer.skipToGroupEnd();
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                }
                str3 = str;
                i7 = i4;
                i8 = i;
            }
            gapComposer.endDefaults();
            if (str3 == null) {
                strM = Format$$ExternalSyntheticOutline0.m(gapComposer, -1052245125, R.string.no_results_found, gapComposer, false);
            } else {
                gapComposer.startReplaceGroup(-1052245373);
                gapComposer.end(false);
                strM = str3;
            }
            DialogKt.EmptyPlaceholder(i8, ((i7 << 6) & 896) | ((i7 >> 3) & 14), 0, gapComposer, modifier, strM);
            i5 = i8;
            str2 = str3;
        } else {
            gapComposer.skipToGroupEnd();
            i5 = i;
            str2 = str;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(i5, i2, i3, modifier, str2) { // from class: com.metrolist.music.ui.component.LibrarySearchHeaderKt$$ExternalSyntheticLambda2
                public final /* synthetic */ Modifier f$0;
                public final /* synthetic */ int f$1;
                public final /* synthetic */ String f$2;
                public final /* synthetic */ byte f$4;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.f$0 = modifier;
                    this.f$2 = str2;
                    this.f$4 = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(1);
                    MenuKt.LibrarySearchEmptyPlaceholder(this.f$1, iUpdateChangedFlags, this.f$4, (Composer) obj, this.f$0, this.f$2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void LibrarySearchHeader(boolean z, String str, Function1 function1, Function0 function0, SoftwareKeyboardController softwareKeyboardController, Modifier modifier, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        ComposableLambdaImpl composableLambdaImpl2;
        FocusRequester focusRequester;
        Object c01391;
        SoftwareKeyboardController softwareKeyboardController2;
        boolean z2;
        str.getClass();
        function1.getClass();
        function0.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1447046979);
        int i2 = i | (gapComposer.changed(z) ? 4 : 2) | (gapComposer.changed(str) ? 32 : 16) | (gapComposer.changedInstance(function1) ? 256 : 128) | (gapComposer.changedInstance(function0) ? 2048 : 1024) | (gapComposer.changed(softwareKeyboardController) ? 16384 : 8192);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 599187) != 599186)) {
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = new FocusRequester();
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            FocusRequester focusRequester2 = (FocusRequester) objRememberedValue;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i3 = i2 & 57344;
            boolean z3 = ((i2 & 14) == 4) | (i3 == 16384);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            Continuation continuation = null;
            if (z3 || objRememberedValue2 == neverEqualPolicy) {
                focusRequester = focusRequester2;
                c01391 = new App.C01391((byte) 28, focusRequester, softwareKeyboardController, continuation, z);
                softwareKeyboardController2 = softwareKeyboardController;
                gapComposer.updateRememberedValue(c01391);
            } else {
                focusRequester = focusRequester2;
                softwareKeyboardController2 = softwareKeyboardController;
                c01391 = objRememberedValue2;
            }
            Stack.LaunchedEffect(gapComposer, boolValueOf, (Function2) c01391);
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(modifier, 1.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Start, vertical, gapComposer, 48);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierFillMaxWidth);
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (z) {
                gapComposer.startReplaceGroup(337319757);
                TextStyle textStyle = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium;
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, 3, 119);
                boolean z4 = i3 == 16384;
                Object objRememberedValue3 = gapComposer.rememberedValue();
                if (z4 || objRememberedValue3 == neverEqualPolicy) {
                    objRememberedValue3 = new DiskLruCache$$ExternalSyntheticLambda0((byte) 27, softwareKeyboardController2);
                    gapComposer.updateRememberedValue(objRememberedValue3);
                }
                KeyboardActions keyboardActions = new KeyboardActions(null, (Function1) objRememberedValue3, 47);
                FocusRequester focusRequester3 = focusRequester;
                TextFieldColors textFieldColorsM348colors0hiis_0 = TextFieldDefaults.m348colors0hiis_0(0L, 0L, 0L, 0L, gapComposer, 2147469263);
                Modifier modifierGlass = Modifier.Companion.$$INSTANCE;
                Modifier modifierWeight = rowScopeInstance.weight(modifierGlass, 1.0f, true);
                if (UiStyleKt.isGlassStyle(gapComposer)) {
                    gapComposer.startReplaceGroup(-1513103402);
                    modifierGlass = GlassComponentsKt.glass(modifierGlass, RoundedCornerShapeKt.RoundedCornerShape(50), false, gapComposer, 6, 2);
                    z2 = false;
                } else {
                    z2 = false;
                    gapComposer.startReplaceGroup(-1513102303);
                }
                gapComposer.end(z2);
                int i4 = i2 >> 3;
                ScrimKt.TextField(str, function1, FocusTraversalKt.focusRequester(modifierWeight.then(modifierGlass), focusRequester3), false, textStyle, null, DialogKt.lambda$56008067, null, keyboardOptions, keyboardActions, true, 0, 0, null, textFieldColorsM348colors0hiis_0, gapComposer, (i4 & 14) | 12582912 | (i4 & 112), 12779520, 3964760);
                CardKt.IconButton(function0, null, false, null, null, DialogKt.lambda$1295355648, gapComposer, ((i2 >> 9) & 14) | 1572864, 62);
                gapComposer = gapComposer;
                gapComposer.end(false);
                composableLambdaImpl2 = composableLambdaImpl;
            } else {
                gapComposer.startReplaceGroup(338799232);
                composableLambdaImpl2 = composableLambdaImpl;
                composableLambdaImpl2.invoke((Object) rowScopeInstance, (Object) gapComposer, (Object) 54);
                gapComposer.end(false);
            }
            gapComposer.end(true);
        } else {
            composableLambdaImpl2 = composableLambdaImpl;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new IconButtonKt$$ExternalSyntheticLambda1(z, str, function1, function0, softwareKeyboardController, modifier, composableLambdaImpl2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ListItem(Modifier modifier, String str, String str2, Function3 function3, ComposableLambdaImpl composableLambdaImpl, Function3 function32, Boolean bool, boolean z, Composer composer, int i, int i2) {
        int i3;
        boolean z2;
        Function3 function33;
        Boolean bool2;
        boolean z3;
        GapComposer gapComposer;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        boolean z4;
        boolean z5;
        Modifier modifierDrawBehind;
        Modifier modifierThen;
        ?? r12;
        long j;
        long jColor;
        str.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1688758845);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer2.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gapComposer2.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gapComposer2.changedInstance(function3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gapComposer2.changedInstance(composableLambdaImpl) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= gapComposer2.changedInstance(function32) ? 131072 : 65536;
        }
        int i4 = 1572864 | i3;
        int i5 = i2 & 128;
        if (i5 == 0) {
            if ((12582912 & i) == 0) {
                z2 = z;
                i4 |= gapComposer2.changed(z2) ? 8388608 : 4194304;
            }
            if (gapComposer2.shouldExecute(i4 & 1, (4793491 & i4) == 4793490)) {
                function33 = function32;
                gapComposer2.skipToGroupEnd();
                bool2 = bool;
                z3 = z2;
                gapComposer = gapComposer2;
            } else {
                Boolean bool3 = Boolean.FALSE;
                if (i5 != 0) {
                    z2 = false;
                }
                ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(1688441931, new AlbumMenuKt$$ExternalSyntheticLambda11(function3, str2, (byte) 9), gapComposer2);
                int i6 = (i4 & 14) | 384 | (i4 & 112);
                int i7 = i4 >> 3;
                int i8 = (i7 & 7168) | i6 | (57344 & i7) | (458752 & i7) | (i7 & 3670016);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                long j2 = ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.outlineVariant;
                long jColor2 = ColorKt.Color(Color.m485getRedimpl(j2), Color.m484getGreenimpl(j2), Color.m482getBlueimpl(j2), 0.35f, Color.m483getColorSpaceimpl(j2));
                BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                gapComposer2.startReplaceGroup(980878578);
                boolean zAreEqual = Intrinsics.areEqual(bool3, Boolean.TRUE);
                boolean z6 = z2;
                RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$1 = ColorKt.RectangleShape;
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                if (zAreEqual) {
                    gapComposer2.startReplaceGroup(342458772);
                    Modifier modifierPressScale = DialogKt.pressScale(modifier, 0.985f);
                    SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
                    Modifier modifierM = Format$$ExternalSyntheticOutline0.m(20.0f, 8.0f, gapComposer2, SizeKt.m145height3ABfNKs(modifierPressScale, 64.0f));
                    if (UiStyleKt.isGlassStyle(gapComposer2)) {
                        gapComposer2.startReplaceGroup(980886255);
                        long j3 = ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.primary;
                        jColor = ColorKt.Color(Color.m485getRedimpl(j3), Color.m484getGreenimpl(j3), Color.m482getBlueimpl(j3), 0.28f, Color.m483getColorSpaceimpl(j3));
                        z5 = false;
                    } else {
                        z5 = false;
                        gapComposer2.startReplaceGroup(980887888);
                        jColor = ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.surfaceContainerHigh;
                    }
                    gapComposer2.end(z5);
                    modifierThen = ImageKt.m39backgroundbw27NRU(modifierM, jColor, rectangleShapeKt$RectangleShape$1);
                    gapComposer2.end(z5);
                } else {
                    if (z6) {
                        gapComposer2.startReplaceGroup(980889576);
                        boolean zIsGlassStyle = UiStyleKt.isGlassStyle(gapComposer2);
                        gapComposer2.end(false);
                        z4 = zIsGlassStyle;
                    } else {
                        gapComposer2.startReplaceGroup(342807021);
                        gapComposer2.end(false);
                        z4 = false;
                    }
                    if (z4) {
                        gapComposer2.startReplaceGroup(342826990);
                        Modifier modifierPressScale2 = DialogKt.pressScale(modifier, 0.985f);
                        SpringSpec springSpec2 = DimensionsKt.NavigationBarAnimationSpec;
                        Modifier modifierClip = ClipKt.clip(SizeKt.m145height3ABfNKs(modifierPressScale2, 64.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(20.0f));
                        long j4 = ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.primary;
                        modifierThen = ImageKt.m39backgroundbw27NRU(modifierClip, ColorKt.Color(Color.m485getRedimpl(j4), Color.m484getGreenimpl(j4), Color.m482getBlueimpl(j4), 0.2f, Color.m483getColorSpaceimpl(j4)), rectangleShapeKt$RectangleShape$1);
                        z5 = false;
                        gapComposer2.end(false);
                    } else {
                        gapComposer2.startReplaceGroup(343091420);
                        Modifier modifierPressScale3 = DialogKt.pressScale(modifier, 0.985f);
                        SpringSpec springSpec3 = DimensionsKt.NavigationBarAnimationSpec;
                        Modifier modifierM1473hairlineBottomiJQMabo = DialogKt.m1473hairlineBottomiJQMabo(SizeKt.m145height3ABfNKs(modifierPressScale3, 64.0f), gapComposer2, 0);
                        if (UiStyleKt.isGlassStyle(gapComposer2)) {
                            gapComposer2.startReplaceGroup(343275033);
                            boolean zChanged = gapComposer2.changed(jColor2);
                            Object objRememberedValue = gapComposer2.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                                objRememberedValue = new ItemsKt$ListItem$2$1(jColor2);
                                gapComposer2.updateRememberedValue(objRememberedValue);
                            }
                            modifierDrawBehind = ClipKt.drawBehind(companion, (Function1) objRememberedValue);
                            z5 = false;
                            gapComposer2.end(false);
                        } else {
                            z5 = false;
                            gapComposer2.startReplaceGroup(343633486);
                            gapComposer2.end(false);
                            modifierDrawBehind = companion;
                        }
                        modifierThen = modifierM1473hairlineBottomiJQMabo.then(modifierDrawBehind);
                        gapComposer2.end(z5);
                    }
                }
                gapComposer2.end(z5);
                Modifier modifierM137paddingVpY3zN4$default = OffsetKt.m137paddingVpY3zN4$default(modifierThen, 14.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                Arrangement$End$1 arrangement$End$1 = OffsetKt.Start;
                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, gapComposer2, 48);
                int iHashCode = Long.hashCode(gapComposer2.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer2.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM137paddingVpY3zN4$default);
                ComposeUiNode.Companion.getClass();
                gapComposer2.startReusableNode();
                boolean z7 = gapComposer2.inserting;
                TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
                if (z7) {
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
                Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(companion, 6.0f);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                int iHashCode2 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer2.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM135padding3ABfNKs);
                gapComposer2.startReusableNode();
                if (gapComposer2.inserting) {
                    gapComposer2.createNode(textKt$$ExternalSyntheticLambda3);
                } else {
                    gapComposer2.useNode();
                }
                Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
                Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer2, updater$$ExternalSyntheticLambda03, gapComposer2);
                Stack.m390setimpl(gapComposer2, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                int i9 = i8 >> 9;
                composableLambdaImpl.invoke(gapComposer2, Integer.valueOf(i9 & 14));
                gapComposer2.startReplaceGroup(813683088);
                gapComposer2.end(false);
                gapComposer2.end(true);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                Modifier modifierM137paddingVpY3zN4$default2 = OffsetKt.m137paddingVpY3zN4$default(rowScopeInstance.weight(companion, 1.0f, true), 6.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer2, 0);
                int iHashCode3 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer2.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM137paddingVpY3zN4$default2);
                gapComposer2.startReusableNode();
                if (gapComposer2.inserting) {
                    gapComposer2.createNode(textKt$$ExternalSyntheticLambda3);
                } else {
                    gapComposer2.useNode();
                }
                Stack.m390setimpl(gapComposer2, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
                Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer2, updater$$ExternalSyntheticLambda03, gapComposer2);
                Stack.m390setimpl(gapComposer2, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda04);
                TextStyle textStyle = ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).typography.titleMedium;
                if (z6) {
                    gapComposer2.startReplaceGroup(-1898636343);
                    j = ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.primary;
                    r12 = 0;
                } else {
                    r12 = 0;
                    gapComposer2.startReplaceGroup(-1898635093);
                    j = ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.onSurface;
                }
                gapComposer2.end(r12);
                TextKt.m352TextNvy7gAk(str, null, ((Color) SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j, ArcSplineKt.tween$default(200, r12, null, 6), "listItemTitleColor", gapComposer2, 432, 8).getValue()).value, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, textStyle, gapComposer2, (i8 >> 3) & 14, 24960, 110586);
                GapComposer gapComposer3 = gapComposer2;
                gapComposer3.startReplaceGroup(1272118042);
                RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, gapComposer3, 48);
                int iHashCode4 = Long.hashCode(gapComposer3.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = gapComposer3.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier4 = ZIndexModifierKt.materializeModifier(gapComposer3, companion);
                gapComposer3.startReusableNode();
                if (gapComposer3.inserting) {
                    gapComposer3.createNode(textKt$$ExternalSyntheticLambda3);
                } else {
                    gapComposer3.useNode();
                }
                Stack.m390setimpl(gapComposer3, rowMeasurePolicy2, updater$$ExternalSyntheticLambda0);
                Stack.m390setimpl(gapComposer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, updater$$ExternalSyntheticLambda02);
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode4, gapComposer3, updater$$ExternalSyntheticLambda03, gapComposer3);
                Stack.m390setimpl(gapComposer3, modifierMaterializeModifier4, updater$$ExternalSyntheticLambda04);
                composableLambdaImplRememberComposableLambda.invoke((Object) rowScopeInstance, (Object) gapComposer3, (Object) 54);
                gapComposer3.end(true);
                gapComposer3.end(false);
                gapComposer3.end(true);
                Function3 function34 = function32;
                function34.invoke(rowScopeInstance, gapComposer3, Integer.valueOf(6 | (i9 & 112)));
                gapComposer3.end(true);
                z3 = z6;
                bool2 = bool3;
                function33 = function34;
                gapComposer = gapComposer3;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new ButtonKt$$ExternalSyntheticLambda2(modifier, str, str2, function3, composableLambdaImpl, function33, bool2, z3, i, i2);
                return;
            }
            return;
        }
        i4 = 14155776 | i3;
        z2 = z;
        if (gapComposer2.shouldExecute(i4 & 1, (4793491 & i4) == 4793490)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    public static final void LocalAlbumsGrid(String str, String str2, Function3 function3, String str3, boolean z, boolean z2, Modifier modifier, Composer composer, int i) {
        Function3 function32;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(250927177);
        int i2 = i | (gapComposer.changed(str) ? 4 : 2) | (gapComposer.changed(str2) ? 32 : 16) | 384 | (gapComposer.changed(str3) ? 2048 : 1024) | (gapComposer.changed(z) ? 16384 : 8192) | (gapComposer.changed(z2) ? 131072 : 65536) | 1572864 | (gapComposer.changed(modifier) ? 8388608 : 4194304);
        byte b = 1;
        if (gapComposer.shouldExecute(i2 & 1, (4793491 & i2) != 4793490)) {
            ComposableLambdaImpl composableLambdaImpl = DialogKt.lambda$25624799;
            GridItem(modifier, Expect_jvmKt.rememberComposableLambda(-518719920, new MainActivity$$ExternalSyntheticLambda6(str, (byte) 11), gapComposer), Expect_jvmKt.rememberComposableLambda(-1480345135, new MainActivity$$ExternalSyntheticLambda6(str2, (byte) 12), gapComposer), composableLambdaImpl, Expect_jvmKt.rememberComposableLambda(-795699628, new ItemsKt$$ExternalSyntheticLambda77(str3, z, z2, b), gapComposer), CropImageView.DEFAULT_ASPECT_RATIO, false, gapComposer, ((i2 >> 21) & 14) | 1600944, 32);
            function32 = composableLambdaImpl;
        } else {
            gapComposer.skipToGroupEnd();
            function32 = function3;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ItemsKt$$ExternalSyntheticLambda78(str, str2, function32, str3, z, z2, modifier, i, (byte) 1);
        }
    }

    public static final void LocalArtistsGrid(String str, String str2, Function3 function3, String str3, Modifier modifier, Composer composer, int i) {
        Function3 function32;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(450939863);
        int i2 = i | (gapComposer.changed(str) ? 4 : 2) | (gapComposer.changed(str2) ? 32 : 16) | 384 | (gapComposer.changed(str3) ? 2048 : 1024) | 1572864 | (gapComposer.changed(modifier) ? 8388608 : 4194304);
        if (gapComposer.shouldExecute(i2 & 1, (4719763 & i2) != 4719762)) {
            ComposableLambdaImpl composableLambdaImpl = DialogKt.lambda$2056500737;
            GridItem(modifier, Expect_jvmKt.rememberComposableLambda(-1933283664, new MainActivity$$ExternalSyntheticLambda6(str, (byte) 9), gapComposer), Expect_jvmKt.rememberComposableLambda(-1678894257, new MainActivity$$ExternalSyntheticLambda6(str2, (byte) 10), gapComposer), composableLambdaImpl, Expect_jvmKt.rememberComposableLambda(-1929720020, new MainActivity$$ExternalSyntheticLambda7(str3, (byte) 3), gapComposer), CropImageView.DEFAULT_ASPECT_RATIO, false, gapComposer, ((i2 >> 21) & 14) | 1600944, 32);
            function32 = composableLambdaImpl;
        } else {
            gapComposer.skipToGroupEnd();
            function32 = function3;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new PlayerKt$$ExternalSyntheticLambda92(str, str2, function32, str3, modifier, i, (byte) 2);
        }
    }

    public static final void LocalSongsGrid(String str, String str2, Function3 function3, String str3, boolean z, boolean z2, Modifier modifier, Composer composer, int i) {
        Function3 function32;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1618700535);
        int i2 = i | (gapComposer.changed(str) ? 4 : 2) | (gapComposer.changed(str2) ? 32 : 16) | 384 | (gapComposer.changed(str3) ? 2048 : 1024) | (gapComposer.changed(z) ? 16384 : 8192) | (gapComposer.changed(z2) ? 131072 : 65536) | 1572864 | (gapComposer.changed(modifier) ? 8388608 : 4194304);
        byte b = 0;
        if (gapComposer.shouldExecute(i2 & 1, (4793491 & i2) != 4793490)) {
            ComposableLambdaImpl composableLambdaImpl = DialogKt.f34lambda$933231693;
            GridItem(modifier, Expect_jvmKt.rememberComposableLambda(1265966114, new MainActivity$$ExternalSyntheticLambda6(str, (byte) 7), gapComposer), Expect_jvmKt.rememberComposableLambda(403661953, new MainActivity$$ExternalSyntheticLambda6(str2, (byte) 8), gapComposer), composableLambdaImpl, Expect_jvmKt.rememberComposableLambda(-1652462690, new ItemsKt$$ExternalSyntheticLambda77(str3, z, z2, b), gapComposer), CropImageView.DEFAULT_ASPECT_RATIO, false, gapComposer, ((i2 >> 21) & 14) | 1600944, 32);
            function32 = composableLambdaImpl;
        } else {
            gapComposer.skipToGroupEnd();
            function32 = function3;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ItemsKt$$ExternalSyntheticLambda78(str, str2, function32, str3, z, z2, modifier, i, (byte) 0);
        }
    }

    public static final void LocalThumbnail(final String str, final boolean z, final boolean z2, final RoundedCornerShape roundedCornerShape, final Modifier modifier, final boolean z3, final boolean z4, float f, Composer composer, final int i) {
        final float f2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1290257248);
        int i2 = (gapComposer.changed(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= gapComposer.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changed(z2) ? 256 : 128;
        }
        int i3 = i2 | (gapComposer.changed(roundedCornerShape) ? 2048 : 1024) | (gapComposer.changed(modifier) ? 16384 : 8192) | 12582912;
        if (gapComposer.shouldExecute(i3 & 1, (4203667 & i3) != 4203666)) {
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = UtilsKt.rememberPreference(PreferenceKeysKt.CropAlbumArtKey, Boolean.FALSE, gapComposer, 48);
            Context context = (Context) gapComposer.consume(AndroidCompositionLocals_androidKt.LocalContext);
            boolean z5 = (i3 & 14) == 4;
            Object objRememberedValue = gapComposer.rememberedValue();
            if (z5 || objRememberedValue == Composer.Companion.Empty) {
                ImageRequest.Builder builder = new ImageRequest.Builder(context);
                builder.data = str;
                CachePolicy cachePolicy = CachePolicy.ENABLED;
                builder.memoryCachePolicy = cachePolicy;
                builder.diskCachePolicy = cachePolicy;
                builder.networkCachePolicy = cachePolicy;
                objRememberedValue = builder.build();
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            ImageRequest imageRequest = (ImageRequest) objRememberedValue;
            BiasAlignment biasAlignment = Alignment.Companion.Center;
            Modifier modifierClip = ClipKt.clip(modifier.then(new AspectRatioElement(1.0f)), roundedCornerShape);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierClip);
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
            AsyncImageKt.m849AsyncImage10Xjiaw(imageRequest, SizeKt.FillWholeMaxSize, ((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue()).booleanValue() ? ContentScale.Companion.Crop : ContentScale.Companion.Fit, gapComposer, 432, 1976);
            if (z) {
                gapComposer.startReplaceGroup(441908554);
                ActiveCoverChip(z2, null, gapComposer, ((i3 >> 3) & 112) | 6);
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(441968136);
                gapComposer.end(false);
            }
            gapComposer.end(true);
            f2 = 1.0f;
        } else {
            gapComposer.skipToGroupEnd();
            f2 = f;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda90
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    MenuKt.LocalThumbnail(str, z, z2, roundedCornerShape, modifier, z3, z4, f2, (Composer) obj, Stack.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void Lyrics(Function0 function0, Modifier modifier, boolean z, LyricsViewModel lyricsViewModel, Composer composer, int i) {
        boolean z2;
        Modifier modifier2;
        Function0 function02;
        LyricsViewModel lyricsViewModel2;
        function0.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1041540573);
        int i2 = (gapComposer.changedInstance(function0) ? 4 : 2) | i | (gapComposer.changed(z) ? 256 : 128) | 1024;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 1171) != 1170)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) gapComposer.consume(LocalViewModelStoreOwner.LocalViewModelStoreOwner);
                if (viewModelStoreOwner == null) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                lyricsViewModel = (LyricsViewModel) coil3.util.UtilsKt.viewModel(Reflection.getOrCreateKotlinClass(LyricsViewModel.class), viewModelStoreOwner, MathKt.rememberHiltViewModelFactory(ViewModelKt.getViewModelProviderFactory(viewModelStoreOwner), gapComposer), ViewModelKt.getViewModelCreationExtras(viewModelStoreOwner), gapComposer);
            } else {
                gapComposer.skipToGroupEnd();
            }
            int i3 = i2 & (-7169);
            LyricsViewModel lyricsViewModel3 = lyricsViewModel;
            gapComposer.endDefaults();
            if (((Boolean) UtilsKt.rememberPreference(PreferenceKeysKt.ExperimentalLyricsKey, Boolean.TRUE, gapComposer, 48).$state.getValue()).booleanValue()) {
                gapComposer.startReplaceGroup(1691772391);
                int i4 = i3 & 1022;
                Regex regex = LyricsViewModel.timestampRegex;
                z2 = z;
                DialogKt.ExperimentalLyrics(function0, modifier, z2, lyricsViewModel3, gapComposer, i4 | 4096);
                function02 = function0;
                modifier2 = modifier;
                gapComposer.end(false);
            } else {
                z2 = z;
                modifier2 = modifier;
                function02 = function0;
                gapComposer.startReplaceGroup(1691996986);
                OriginalLyricsKt.OriginalLyrics(i3 & 1022, gapComposer, modifier2, function02, z2);
                gapComposer.end(false);
            }
            lyricsViewModel2 = lyricsViewModel3;
        } else {
            z2 = z;
            modifier2 = modifier;
            function02 = function0;
            gapComposer.skipToGroupEnd();
            lyricsViewModel2 = lyricsViewModel;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new PlayerKt$$ExternalSyntheticLambda84(function02, modifier2, z2, lyricsViewModel2, i);
        }
    }

    public static final void LyricsActionOverlay(final boolean z, final boolean z2, final boolean z3, final boolean z4, final Function0 function0, final Function0 function02, final Function0 function03, final Modifier modifier, Composer composer, final int i) {
        byte b;
        function0.getClass();
        function02.getClass();
        function03.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(113972741);
        int i2 = i | (gapComposer.changed(z) ? 4 : 2) | (gapComposer.changed(z2) ? 32 : 16) | (gapComposer.changed(z3) ? 256 : 128) | (gapComposer.changed(z4) ? 2048 : 1024) | (gapComposer.changedInstance(function0) ? 16384 : 8192) | (gapComposer.changedInstance(function02) ? 131072 : 65536) | (gapComposer.changedInstance(function03) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (gapComposer.changed(modifier) ? 8388608 : 4194304);
        if (gapComposer.shouldExecute(i2 & 1, (4793491 & i2) != 4793490)) {
            Modifier modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(modifier, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 16.0f, 7);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.BottomCenter, false);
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
            boolean z5 = (z || !z2 || z3) ? false : true;
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 13);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            byte b2 = 3;
            EnterTransitionImpl enterTransitionImplPlus = EnterExitTransitionKt.slideInVertically$default(1, (Function1) objRememberedValue).plus(EnterExitTransitionKt.fadeIn$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3));
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 13);
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            CrossfadeKt.AnimatedVisibility(z5, null, enterTransitionImplPlus, EnterExitTransitionKt.slideOutVertically$default(1, (Function1) objRememberedValue2).plus(EnterExitTransitionKt.fadeOut$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3)), null, Expect_jvmKt.rememberComposableLambda(893978595, new PlayerMenuKt$$ExternalSyntheticLambda49(function0, (byte) 2), gapComposer), gapComposer, 200064, 18);
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (objRememberedValue3 == neverEqualPolicy) {
                b = 13;
                objRememberedValue3 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 13);
                gapComposer.updateRememberedValue(objRememberedValue3);
            } else {
                b = 13;
            }
            EnterTransitionImpl enterTransitionImplPlus2 = EnterExitTransitionKt.slideInVertically$default(1, (Function1) objRememberedValue3).plus(EnterExitTransitionKt.fadeIn$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3));
            Object objRememberedValue4 = gapComposer.rememberedValue();
            if (objRememberedValue4 == neverEqualPolicy) {
                objRememberedValue4 = new AlbumMenuKt$$ExternalSyntheticLambda13(b);
                gapComposer.updateRememberedValue(objRememberedValue4);
            }
            CrossfadeKt.AnimatedVisibility(z3, null, enterTransitionImplPlus2, EnterExitTransitionKt.slideOutVertically$default(1, (Function1) objRememberedValue4).plus(EnterExitTransitionKt.fadeOut$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3)), null, Expect_jvmKt.rememberComposableLambda(2011954010, new LoginScreenKt$$ExternalSyntheticLambda17(function02, function03, z4, b2), gapComposer), gapComposer, 200064 | ((i2 >> 6) & 14), 18);
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(z, z2, z3, z4, function0, function02, function03, modifier, i) { // from class: com.metrolist.music.ui.component.LyricsComponentsKt$$ExternalSyntheticLambda9
                public final /* synthetic */ boolean f$0;
                public final /* synthetic */ boolean f$1;
                public final /* synthetic */ boolean f$2;
                public final /* synthetic */ boolean f$3;
                public final /* synthetic */ Function0 f$4;
                public final /* synthetic */ Function0 f$5;
                public final /* synthetic */ Function0 f$6;
                public final /* synthetic */ Modifier f$7;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(1);
                    MenuKt.LyricsActionOverlay(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void LyricsColorPickerDialog(final String str, final String str2, final String str3, final String str4, LyricsPosition lyricsPosition, Function0 function0, final Function4 function4, Composer composer, int i) {
        GapComposer gapComposer;
        Context context;
        final SnapshotStateList snapshotStateList;
        str.getClass();
        str2.getClass();
        str3.getClass();
        lyricsPosition.getClass();
        function0.getClass();
        function4.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-773228818);
        int i2 = i | (gapComposer2.changed(str) ? 4 : 2) | (gapComposer2.changed(str2) ? 32 : 16) | (gapComposer2.changed(str3) ? 256 : 128) | (gapComposer2.changed(str4) ? 2048 : 1024) | (gapComposer2.changed(lyricsPosition.ordinal()) ? 16384 : 8192) | (gapComposer2.changedInstance(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (gapComposer2.shouldExecute(i2 & 1, (599187 & i2) != 599186)) {
            Context context2 = (Context) gapComposer2.consume(AndroidCompositionLocals_androidKt.LocalContext);
            Object objRememberedValue = gapComposer2.rememberedValue();
            Object obj = Composer.Companion.Empty;
            if (objRememberedValue == obj) {
                objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer2);
                gapComposer2.updateRememberedValue(objRememberedValue);
            }
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            if (objRememberedValue2 == obj) {
                objRememberedValue2 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2);
            }
            SnapshotStateList snapshotStateList2 = (SnapshotStateList) objRememberedValue2;
            Object objRememberedValue3 = gapComposer2.rememberedValue();
            if (objRememberedValue3 == obj) {
                objRememberedValue3 = Stack.mutableStateOf$default(LyricsBackgroundStyle.SOLID);
                gapComposer2.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState = (MutableState) objRememberedValue3;
            Object objRememberedValue4 = gapComposer2.rememberedValue();
            if (objRememberedValue4 == obj) {
                context = context2;
                objRememberedValue4 = Stack.mutableStateOf$default(new Color(-61884757838921728L));
                gapComposer2.updateRememberedValue(objRememberedValue4);
            } else {
                context = context2;
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue4;
            Object objRememberedValue5 = gapComposer2.rememberedValue();
            if (objRememberedValue5 == obj) {
                objRememberedValue5 = Stack.mutableStateOf$default(new Color(-4294967296L));
                gapComposer2.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue5;
            Object objRememberedValue6 = gapComposer2.rememberedValue();
            if (objRememberedValue6 == obj) {
                objRememberedValue6 = Stack.mutableStateOf$default(new Color(ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.7f, Color.m483getColorSpaceimpl(-4294967296L))));
                gapComposer2.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue6;
            int iOrdinal = lyricsPosition.ordinal();
            final int i3 = iOrdinal != 0 ? iOrdinal != 1 ? 2 : 3 : 1;
            Context context3 = context;
            boolean zChangedInstance = gapComposer2.changedInstance(context3) | ((i2 & 7168) == 2048);
            Object objRememberedValue7 = gapComposer2.rememberedValue();
            if (zChangedInstance || objRememberedValue7 == obj) {
                Object originalLyricsKt$OriginalLyrics$13$9$1 = new OriginalLyricsKt$OriginalLyrics$13$9$1(str4, context3, snapshotStateList2, (Continuation) null, (byte) 2);
                snapshotStateList = snapshotStateList2;
                gapComposer2.updateRememberedValue(originalLyricsKt$OriginalLyrics$13$9$1);
                objRememberedValue7 = originalLyricsKt$OriginalLyrics$13$9$1;
            } else {
                snapshotStateList = snapshotStateList2;
            }
            Stack.LaunchedEffect(gapComposer2, str4, (Function2) objRememberedValue7);
            gapComposer = gapComposer2;
            AlertDialogKt.BasicAlertDialog(function0, null, null, Expect_jvmKt.rememberComposableLambda(703282292, new Function2() { // from class: com.metrolist.music.ui.component.LyricsComponentsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Composer composer2 = (Composer) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    GapComposer gapComposer3 = (GapComposer) composer2;
                    if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                        RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f);
                        Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), 20.0f);
                        final Function4 function42 = function4;
                        final MutableState mutableState5 = mutableState;
                        final String str5 = str;
                        final String str6 = str3;
                        final String str7 = str2;
                        final String str8 = str4;
                        final int i4 = i3;
                        final MutableState mutableState6 = mutableState2;
                        final MutableState mutableState7 = mutableState3;
                        final MutableState mutableState8 = mutableState4;
                        final SnapshotStateList snapshotStateList3 = snapshotStateList;
                        CardKt.Card(modifierM135padding3ABfNKs, roundedCornerShapeM185RoundedCornerShape0680j_4, null, null, null, Expect_jvmKt.rememberComposableLambda(-1589070234, new Function3() { // from class: com.metrolist.music.ui.component.LyricsComponentsKt$$ExternalSyntheticLambda5
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3;
                                MutableState mutableState9;
                                NeverEqualPolicy neverEqualPolicy;
                                MutableState mutableState10;
                                int i5;
                                long j;
                                MutableState mutableState11;
                                int i6;
                                long j2;
                                MutableState mutableState12;
                                int i7;
                                long j3;
                                boolean z;
                                int i8;
                                int i9;
                                Composer composer3 = (Composer) obj5;
                                int iIntValue2 = ((Integer) obj6).intValue();
                                BiasAlignment.Vertical vertical = Alignment.Companion.Top;
                                ((ColumnScopeInstance) obj4).getClass();
                                int i10 = 1;
                                GapComposer gapComposer4 = (GapComposer) composer3;
                                if (gapComposer4.shouldExecute(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                                    ScrollState scrollStateRememberScrollState = ImageKt.rememberScrollState(gapComposer4);
                                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                    Modifier modifierM135padding3ABfNKs2 = OffsetKt.m135padding3ABfNKs(ImageKt.scroll$default(companion, scrollStateRememberScrollState, true), 20.0f);
                                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, horizontal, gapComposer4, 48);
                                    int iHashCode = Long.hashCode(gapComposer4.compositeKeyHashCode);
                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer4.currentCompositionLocalScope();
                                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer4, modifierM135padding3ABfNKs2);
                                    ComposeUiNode.Companion.getClass();
                                    gapComposer4.startReusableNode();
                                    boolean z2 = gapComposer4.inserting;
                                    TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = LayoutNode.Constructor;
                                    if (z2) {
                                        gapComposer4.createNode(textKt$$ExternalSyntheticLambda32);
                                    } else {
                                        gapComposer4.useNode();
                                    }
                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
                                    Stack.m390setimpl(gapComposer4, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                    Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode, gapComposer4, updater$$ExternalSyntheticLambda03, gapComposer4);
                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
                                    Stack.m390setimpl(gapComposer4, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
                                    String strStringResource = MathKt.stringResource(R.string.customize_colors, gapComposer4);
                                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                                    TextKt.m352TextNvy7gAk(strStringResource, SizeKt.fillMaxWidth(companion, 1.0f), 0L, 0L, null, null, null, 0L, new TextAlign(3), 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer4.consume(staticProvidableCompositionLocal)).typography.headlineSmall, gapComposer4, 48, 0, 130044);
                                    TextKt.m352TextNvy7gAk(Format$$ExternalSyntheticOutline0.m$1(companion, 12.0f, gapComposer4, R.string.player_background_style, gapComposer4), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer4.consume(staticProvidableCompositionLocal)).typography.titleMedium, gapComposer4, 0, 0, 131070);
                                    GapComposer gapComposer5 = gapComposer4;
                                    Arrangement$SpacedAligned arrangement$SpacedAligned = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                    Modifier modifierM137paddingVpY3zN4$default = OffsetKt.m137paddingVpY3zN4$default(companion, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$SpacedAligned, vertical, gapComposer5, 6);
                                    int iHashCode2 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer5.currentCompositionLocalScope();
                                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer5, modifierM137paddingVpY3zN4$default);
                                    gapComposer5.startReusableNode();
                                    if (gapComposer5.inserting) {
                                        textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                                        gapComposer5.createNode(textKt$$ExternalSyntheticLambda3);
                                    } else {
                                        textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                                        gapComposer5.useNode();
                                    }
                                    Stack.m390setimpl(gapComposer5, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
                                    Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer5, updater$$ExternalSyntheticLambda03, gapComposer5);
                                    Stack.m390setimpl(gapComposer5, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                                    gapComposer5.startReplaceGroup(-2029153080);
                                    Iterator it = LyricsBackgroundStyle.$ENTRIES.iterator();
                                    while (true) {
                                        boolean zHasNext = it.hasNext();
                                        mutableState9 = mutableState5;
                                        neverEqualPolicy = Composer.Companion.Empty;
                                        if (!zHasNext) {
                                            break;
                                        }
                                        LyricsBackgroundStyle lyricsBackgroundStyle = (LyricsBackgroundStyle) it.next();
                                        int iOrdinal2 = lyricsBackgroundStyle.ordinal();
                                        if (iOrdinal2 == 0) {
                                            z = false;
                                            i8 = -1046651416;
                                            i9 = R.string.player_background_solid;
                                        } else if (iOrdinal2 != i10) {
                                            i8 = -1046645319;
                                            i9 = R.string.gradient;
                                            z = false;
                                        } else {
                                            z = false;
                                            i8 = -1046647993;
                                            i9 = R.string.player_background_blur;
                                        }
                                        String strM = Format$$ExternalSyntheticOutline0.m(gapComposer5, i8, i9, gapComposer5, z);
                                        int i11 = ((LyricsBackgroundStyle) mutableState9.getValue()) == lyricsBackgroundStyle ? i10 : 0;
                                        boolean zChanged = gapComposer5.changed(lyricsBackgroundStyle.ordinal());
                                        Object objRememberedValue8 = gapComposer5.rememberedValue();
                                        if (zChanged || objRememberedValue8 == neverEqualPolicy) {
                                            objRememberedValue8 = new OriginalLyricsKt$$ExternalSyntheticLambda38(lyricsBackgroundStyle, mutableState9, (byte) 1);
                                            gapComposer5.updateRememberedValue(objRememberedValue8);
                                        }
                                        GapComposer gapComposer6 = gapComposer5;
                                        ChipKt.FilterChip(i11, (Function0) objRememberedValue8, Expect_jvmKt.rememberComposableLambda(771901547, new MainActivity$$ExternalSyntheticLambda6(strM, (byte) 13), gapComposer5), null, false, null, null, null, null, null, null, null, gapComposer6, 384, 0, 16376);
                                        textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda3;
                                        gapComposer5 = gapComposer6;
                                        vertical = vertical;
                                        i10 = 1;
                                    }
                                    BiasAlignment.Vertical vertical2 = vertical;
                                    TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda33 = textKt$$ExternalSyntheticLambda3;
                                    gapComposer5.end(false);
                                    gapComposer5.end(true);
                                    Modifier modifierClip = ClipKt.clip(OffsetKt.m135padding3ABfNKs(SizeKt.fillMaxWidth(companion, 1.0f).then(new AspectRatioElement(1.0f)), 8.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f));
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                    int iHashCode3 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer5.currentCompositionLocalScope();
                                    Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer5, modifierClip);
                                    ComposeUiNode.Companion.getClass();
                                    gapComposer5.startReusableNode();
                                    if (gapComposer5.inserting) {
                                        gapComposer5.createNode(textKt$$ExternalSyntheticLambda33);
                                    } else {
                                        gapComposer5.useNode();
                                    }
                                    Stack.m390setimpl(gapComposer5, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
                                    Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer5, updater$$ExternalSyntheticLambda03, gapComposer5);
                                    Stack.m390setimpl(gapComposer5, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda04);
                                    MediaMetadata mediaMetadata = new MediaMetadata("", str7, CollectionsKt__IterablesKt.listOf(new MediaMetadata.Artist(null, str6)), 0, str8, null, null, null, false, null, null, null, false, null, 131040);
                                    MutableState mutableState13 = mutableState6;
                                    Color color = (Color) mutableState13.getValue();
                                    long j4 = color.value;
                                    LyricsBackgroundStyle lyricsBackgroundStyle2 = (LyricsBackgroundStyle) mutableState9.getValue();
                                    MutableState mutableState14 = mutableState7;
                                    Color color2 = (Color) mutableState14.getValue();
                                    long j5 = color2.value;
                                    MutableState mutableState15 = mutableState8;
                                    Color color3 = (Color) mutableState15.getValue();
                                    GapComposer gapComposer7 = gapComposer5;
                                    long j6 = color3.value;
                                    MutableState mutableState16 = mutableState14;
                                    MutableState mutableState17 = mutableState15;
                                    MenuKt.m1485LyricsImageCardlt3F8c8(str5, mediaMetadata, true, color, lyricsBackgroundStyle2, color2, color3, i4, gapComposer7, 384, 0);
                                    gapComposer7.end(true);
                                    OffsetKt.Spacer(gapComposer7, SizeKt.m145height3ABfNKs(companion, 18.0f));
                                    MutableState mutableState18 = mutableState13;
                                    TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.background_color, gapComposer7), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer7.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer7, 0, 0, 131070);
                                    Arrangement$SpacedAligned arrangement$SpacedAligned2 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                    Modifier modifierM137paddingVpY3zN4$default2 = OffsetKt.m137paddingVpY3zN4$default(companion, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                    BiasAlignment.Vertical vertical3 = vertical2;
                                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned2, vertical3, gapComposer7, 6);
                                    int iHashCode4 = Long.hashCode(gapComposer7.compositeKeyHashCode);
                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = gapComposer7.currentCompositionLocalScope();
                                    Modifier modifierMaterializeModifier4 = ZIndexModifierKt.materializeModifier(gapComposer7, modifierM137paddingVpY3zN4$default2);
                                    gapComposer7.startReusableNode();
                                    if (gapComposer7.inserting) {
                                        gapComposer7.createNode(textKt$$ExternalSyntheticLambda33);
                                    } else {
                                        gapComposer7.useNode();
                                    }
                                    Stack.m390setimpl(gapComposer7, rowMeasurePolicy2, updater$$ExternalSyntheticLambda0);
                                    Stack.m390setimpl(gapComposer7, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, updater$$ExternalSyntheticLambda02);
                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode4, gapComposer7, updater$$ExternalSyntheticLambda03, gapComposer7);
                                    Stack.m390setimpl(gapComposer7, modifierMaterializeModifier4, updater$$ExternalSyntheticLambda04);
                                    gapComposer7.startReplaceGroup(-283319216);
                                    List listListOf = CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(-61884757838921728L), new Color(-66971175938424832L), new Color(-4294967296L), new Color(-72057594037927936L), new Color(-2825792128024576L)});
                                    SnapshotStateList snapshotStateList4 = snapshotStateList3;
                                    Iterator it2 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) listListOf, (Collection) snapshotStateList4))), 8).iterator();
                                    while (it2.hasNext()) {
                                        long j7 = ((Color) it2.next()).value;
                                        Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion, 32.0f), j7, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                        boolean zChanged2 = gapComposer7.changed(j7);
                                        Object objRememberedValue9 = gapComposer7.rememberedValue();
                                        if (zChanged2 || objRememberedValue9 == neverEqualPolicy) {
                                            mutableState12 = mutableState18;
                                            objRememberedValue9 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j7, mutableState12, (byte) 1);
                                            gapComposer7.updateRememberedValue(objRememberedValue9);
                                        } else {
                                            mutableState12 = mutableState18;
                                        }
                                        Iterator it3 = it2;
                                        BiasAlignment.Vertical vertical4 = vertical3;
                                        Modifier modifierM46clickableoSLSa3U$default = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU, false, null, (Function0) objRememberedValue9, 15);
                                        if (ULong.m1869equalsimpl0(((Color) mutableState12.getValue()).value, j7)) {
                                            gapComposer7.startReplaceGroup(1904934186);
                                            j3 = ((MaterialTheme$Values) gapComposer7.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                            i7 = 0;
                                            gapComposer7.end(false);
                                        } else {
                                            i7 = 0;
                                            gapComposer7.startReplaceGroup(1904934798);
                                            gapComposer7.end(false);
                                            j3 = 0;
                                        }
                                        BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default, 2.0f, j3, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer7, i7);
                                        mutableState18 = mutableState12;
                                        vertical3 = vertical4;
                                        it2 = it3;
                                    }
                                    BiasAlignment.Vertical vertical5 = vertical3;
                                    gapComposer7.end(false);
                                    gapComposer7.end(true);
                                    TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.text_color, gapComposer7), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer7.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer7, 0, 0, 131070);
                                    Arrangement$SpacedAligned arrangement$SpacedAligned3 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                    Modifier modifierM137paddingVpY3zN4$default3 = OffsetKt.m137paddingVpY3zN4$default(companion, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned3, vertical5, gapComposer7, 6);
                                    int iHashCode5 = Long.hashCode(gapComposer7.compositeKeyHashCode);
                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = gapComposer7.currentCompositionLocalScope();
                                    Modifier modifierMaterializeModifier5 = ZIndexModifierKt.materializeModifier(gapComposer7, modifierM137paddingVpY3zN4$default3);
                                    ComposeUiNode.Companion.getClass();
                                    gapComposer7.startReusableNode();
                                    if (gapComposer7.inserting) {
                                        gapComposer7.createNode(textKt$$ExternalSyntheticLambda33);
                                    } else {
                                        gapComposer7.useNode();
                                    }
                                    Stack.m390setimpl(gapComposer7, rowMeasurePolicy3, updater$$ExternalSyntheticLambda0);
                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05 = updater$$ExternalSyntheticLambda02;
                                    Stack.m390setimpl(gapComposer7, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, updater$$ExternalSyntheticLambda05);
                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode5, gapComposer7, updater$$ExternalSyntheticLambda03, gapComposer7);
                                    Stack.m390setimpl(gapComposer7, modifierMaterializeModifier5, updater$$ExternalSyntheticLambda04);
                                    gapComposer7.startReplaceGroup(-368129915);
                                    Iterator it4 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(-4294967296L), new Color(-72057594037927936L), new Color(-63691049284927488L)}), (Collection) snapshotStateList4))), 8).iterator();
                                    while (it4.hasNext()) {
                                        long j8 = ((Color) it4.next()).value;
                                        Modifier modifierM39backgroundbw27NRU2 = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion, 32.0f), j8, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                        boolean zChanged3 = gapComposer7.changed(j8);
                                        Object objRememberedValue10 = gapComposer7.rememberedValue();
                                        if (zChanged3 || objRememberedValue10 == neverEqualPolicy) {
                                            mutableState11 = mutableState16;
                                            objRememberedValue10 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j8, mutableState11, (byte) 2);
                                            gapComposer7.updateRememberedValue(objRememberedValue10);
                                        } else {
                                            mutableState11 = mutableState16;
                                        }
                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda05;
                                        Iterator it5 = it4;
                                        Modifier modifierM46clickableoSLSa3U$default2 = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU2, false, null, (Function0) objRememberedValue10, 15);
                                        if (ULong.m1869equalsimpl0(((Color) mutableState11.getValue()).value, j8)) {
                                            gapComposer7.startReplaceGroup(1820124331);
                                            j2 = ((MaterialTheme$Values) gapComposer7.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                            i6 = 0;
                                            gapComposer7.end(false);
                                        } else {
                                            i6 = 0;
                                            gapComposer7.startReplaceGroup(1820124943);
                                            gapComposer7.end(false);
                                            j2 = 0;
                                        }
                                        BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default2, 2.0f, j2, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer7, i6);
                                        mutableState16 = mutableState11;
                                        updater$$ExternalSyntheticLambda05 = updater$$ExternalSyntheticLambda06;
                                        it4 = it5;
                                    }
                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda07 = updater$$ExternalSyntheticLambda05;
                                    MutableState mutableState19 = mutableState16;
                                    gapComposer7.end(false);
                                    gapComposer7.end(true);
                                    TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.secondary_text_color, gapComposer7), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer7.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer7, 0, 0, 131070);
                                    Arrangement$SpacedAligned arrangement$SpacedAligned4 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                    Modifier modifierM137paddingVpY3zN4$default4 = OffsetKt.m137paddingVpY3zN4$default(companion, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                    RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned4, vertical5, gapComposer7, 6);
                                    int iHashCode6 = Long.hashCode(gapComposer7.compositeKeyHashCode);
                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = gapComposer7.currentCompositionLocalScope();
                                    Modifier modifierMaterializeModifier6 = ZIndexModifierKt.materializeModifier(gapComposer7, modifierM137paddingVpY3zN4$default4);
                                    ComposeUiNode.Companion.getClass();
                                    gapComposer7.startReusableNode();
                                    if (gapComposer7.inserting) {
                                        gapComposer7.createNode(textKt$$ExternalSyntheticLambda33);
                                    } else {
                                        gapComposer7.useNode();
                                    }
                                    Stack.m390setimpl(gapComposer7, rowMeasurePolicy4, updater$$ExternalSyntheticLambda0);
                                    Stack.m390setimpl(gapComposer7, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, updater$$ExternalSyntheticLambda07);
                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode6, gapComposer7, updater$$ExternalSyntheticLambda03, gapComposer7);
                                    Stack.m390setimpl(gapComposer7, modifierMaterializeModifier6, updater$$ExternalSyntheticLambda04);
                                    gapComposer7.startReplaceGroup(-452937192);
                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList4, 10));
                                    ListIterator listIterator = snapshotStateList4.listIterator();
                                    while (true) {
                                        StateListIterator stateListIterator = (StateListIterator) listIterator;
                                        if (!stateListIterator.hasNext()) {
                                            break;
                                        }
                                        long j9 = ((Color) stateListIterator.next()).value;
                                        arrayList.add(new Color(ColorKt.Color(Color.m485getRedimpl(j9), Color.m484getGreenimpl(j9), Color.m482getBlueimpl(j9), 0.7f, Color.m483getColorSpaceimpl(j9))));
                                    }
                                    Iterator it6 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.7f, Color.m483getColorSpaceimpl(-4294967296L))), new Color(ColorKt.Color(Color.m485getRedimpl(-72057594037927936L), Color.m484getGreenimpl(-72057594037927936L), Color.m482getBlueimpl(-72057594037927936L), 0.7f, Color.m483getColorSpaceimpl(-72057594037927936L))), new Color(-63691049284927488L)}), (Collection) arrayList))), 8).iterator();
                                    while (it6.hasNext()) {
                                        long j10 = ((Color) it6.next()).value;
                                        Modifier modifierM39backgroundbw27NRU3 = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion, 32.0f), j10, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                        boolean zChanged4 = gapComposer7.changed(j10);
                                        Object objRememberedValue11 = gapComposer7.rememberedValue();
                                        if (zChanged4 || objRememberedValue11 == neverEqualPolicy) {
                                            mutableState10 = mutableState17;
                                            objRememberedValue11 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j10, mutableState10, (byte) 3);
                                            gapComposer7.updateRememberedValue(objRememberedValue11);
                                        } else {
                                            mutableState10 = mutableState17;
                                        }
                                        Modifier modifierM46clickableoSLSa3U$default3 = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU3, false, null, (Function0) objRememberedValue11, 15);
                                        if (ULong.m1869equalsimpl0(((Color) mutableState10.getValue()).value, j10)) {
                                            gapComposer7.startReplaceGroup(1735315436);
                                            j = ((MaterialTheme$Values) gapComposer7.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                            i5 = 0;
                                            gapComposer7.end(false);
                                        } else {
                                            i5 = 0;
                                            gapComposer7.startReplaceGroup(1735316048);
                                            gapComposer7.end(false);
                                            j = 0;
                                        }
                                        BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default3, 2.0f, j, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer7, i5);
                                        mutableState17 = mutableState10;
                                    }
                                    MutableState mutableState20 = mutableState17;
                                    gapComposer7.end(false);
                                    gapComposer7.end(true);
                                    OffsetKt.Spacer(gapComposer7, SizeKt.m145height3ABfNKs(companion, 12.0f));
                                    Function4 function43 = function42;
                                    boolean zChanged5 = gapComposer7.changed(function43);
                                    Object objRememberedValue12 = gapComposer7.rememberedValue();
                                    if (zChanged5 || objRememberedValue12 == neverEqualPolicy) {
                                        objRememberedValue12 = new SongMenuKt$$ExternalSyntheticLambda40((Object) function43, (Object) mutableState18, (Object) mutableState19, (Object) mutableState20, (Object) mutableState9, (byte) 3);
                                        gapComposer7.updateRememberedValue(objRememberedValue12);
                                    }
                                    CardKt.Button((Function0) objRememberedValue12, SizeKt.fillMaxWidth(companion, 1.0f), false, null, null, null, null, null, null, DialogKt.f31lambda$416583220, gapComposer7, 805306416, 508);
                                    gapComposer7.end(true);
                                } else {
                                    gapComposer4.skipToGroupEnd();
                                }
                                return Unit.INSTANCE;
                            }
                        }, gapComposer3), gapComposer3, 196614, 28);
                    } else {
                        gapComposer3.skipToGroupEnd();
                    }
                    return Unit.INSTANCE;
                }
            }, gapComposer2), gapComposer, 3078, 6);
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new PlayerKt$$ExternalSyntheticLambda78(str, str2, str3, str4, lyricsPosition, function0, function4, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0092  */
    /* renamed from: LyricsImageCard-lt3F8c8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1485LyricsImageCardlt3F8c8(final String str, MediaMetadata mediaMetadata, boolean z, final Color color, final LyricsBackgroundStyle lyricsBackgroundStyle, final Color color2, final Color color3, final int i, Composer composer, final int i2, final int i3) {
        boolean z2;
        int i4;
        MediaMetadata mediaMetadata2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        long jColor;
        str.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(93747932);
        int i5 = (gapComposer.changed(str) ? 4 : 2) | i2 | (gapComposer.changed(mediaMetadata) ? 32 : 16);
        int i6 = i3 & 4;
        if (i6 == 0) {
            if ((i2 & 384) == 0) {
                z2 = z;
                i5 |= gapComposer.changed(z2) ? 256 : 128;
            }
            i4 = i5 | (!gapComposer.changed(color) ? 2048 : 1024) | (!gapComposer.changed(color2) ? 131072 : 65536) | (!gapComposer.changed(color3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (!gapComposer.changed(i) ? 8388608 : 4194304);
            if (gapComposer.shouldExecute(i4 & 1, (4785299 & i4) == 4785298)) {
                mediaMetadata2 = mediaMetadata;
                gapComposer.skipToGroupEnd();
            } else {
                gapComposer.startDefaults();
                if ((i2 & 1) != 0 && !gapComposer.getDefaultsInvalid()) {
                    gapComposer.skipToGroupEnd();
                } else if (i6 != 0) {
                    z2 = true;
                }
                boolean z3 = z2;
                gapComposer.endDefaults();
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = AndroidCompositionLocals_androidKt.LocalContext;
                Context context = (Context) gapComposer.consume(staticProvidableCompositionLocal);
                final Density density = (Density) gapComposer.consume(CompositionLocalsKt.LocalDensity);
                long j = z3 ? -66971175938424832L : -2825792128024576L;
                if (color != null) {
                    j = color.value;
                }
                long j2 = color2 != null ? color2.value : z3 ? -4294967296L : -72057594037927936L;
                if (color3 != null) {
                    jColor = color3.value;
                } else {
                    long j3 = z3 ? -4294967296L : -72057594037927936L;
                    jColor = ColorKt.Color(Color.m485getRedimpl(j3), Color.m484getGreenimpl(j3), Color.m482getBlueimpl(j3), 0.7f, Color.m483getColorSpaceimpl(j3));
                }
                ImageRequest.Builder builder = new ImageRequest.Builder(context);
                builder.data = mediaMetadata.thumbnailUrl;
                Extras.Key key = ImageRequestsKt.transformationsKey;
                ImageRequests_androidKt.crossfade(builder, 0);
                ImageRequest imageRequestBuild = builder.build();
                RoomDatabase$$ExternalSyntheticLambda2 roomDatabase$$ExternalSyntheticLambda2 = AsyncImagePainter.DefaultTransform;
                ContentScale$Companion$Fit$1 contentScale$Companion$Fit$1 = ContentScale.Companion.Fit;
                RealImageLoader realImageLoader = SingletonImageLoader.get((Context) gapComposer.consume(staticProvidableCompositionLocal));
                AsyncImageModelEqualityDelegate$Companion$Default$1 asyncImageModelEqualityDelegate$Companion$Default$1 = (AsyncImageModelEqualityDelegate$Companion$Default$1) gapComposer.consume(LocalAsyncImageModelEqualityDelegateKt.LocalAsyncImageModelEqualityDelegate);
                gapComposer.startReplaceGroup(-1242991349);
                Trace.beginSection("rememberAsyncImagePainter");
                try {
                    ImageRequest imageRequestRequestOf = coil3.compose.internal.UtilsKt.requestOf(imageRequestBuild, gapComposer);
                    coil3.compose.internal.UtilsKt.validateRequest(imageRequestRequestOf);
                    AsyncImagePainter.Input input = new AsyncImagePainter.Input(realImageLoader, imageRequestRequestOf, asyncImageModelEqualityDelegate$Companion$Default$1);
                    Object objRememberedValue = gapComposer.rememberedValue();
                    NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                    if (objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = new AsyncImagePainter(input);
                        gapComposer.updateRememberedValue(objRememberedValue);
                    }
                    AsyncImagePainter asyncImagePainter = (AsyncImagePainter) objRememberedValue;
                    Object objRememberedValue2 = gapComposer.rememberedValue();
                    if (objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = Stack.createCompositionCoroutineScope(gapComposer);
                        gapComposer.updateRememberedValue(objRememberedValue2);
                    }
                    asyncImagePainter.scope = (CoroutineScope) objRememberedValue2;
                    asyncImagePainter.transform = roomDatabase$$ExternalSyntheticLambda2;
                    asyncImagePainter.onState = null;
                    asyncImagePainter.contentScale = contentScale$Companion$Fit$1;
                    asyncImagePainter.previewHandler = coil3.compose.internal.UtilsKt.previewHandler(gapComposer);
                    asyncImagePainter.set_input$io_coil_kt_coil3_coil_compose_core(input);
                    gapComposer.end(false);
                    Trace.endSection();
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$1 = ColorKt.RectangleShape;
                    Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(companion, -72057594037927936L, rectangleShapeKt$RectangleShape$1);
                    FillElement fillElement = SizeKt.FillWholeMaxSize;
                    Modifier modifierThen = modifierM39backgroundbw27NRU.then(fillElement);
                    BiasAlignment biasAlignment = Alignment.Companion.Center;
                    long j4 = jColor;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                    int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen);
                    ComposeUiNode.Companion.getClass();
                    gapComposer.startReusableNode();
                    boolean z4 = gapComposer.inserting;
                    TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
                    if (z4) {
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
                    BiasAlignment biasAlignment2 = Alignment.Companion.TopStart;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment2, false);
                    final long j5 = j2;
                    int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, fillElement);
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy2, updater$$ExternalSyntheticLambda0);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                    BoxKt.Box(ImageKt.m39backgroundbw27NRU(fillElement, j, rectangleShapeKt$RectangleShape$1), gapComposer, 0);
                    gapComposer.end(true);
                    Modifier modifierClip = ClipKt.clip(fillElement, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(20.0f));
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment2, false);
                    int iHashCode3 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer, modifierClip);
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy3, updater$$ExternalSyntheticLambda0);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda04);
                    BoxKt.Box(ImageKt.m39backgroundbw27NRU(fillElement, j, rectangleShapeKt$RectangleShape$1), gapComposer, 0);
                    BoxKt.Box(ImageKt.m42borderxT4_qwU(fillElement, 1.0f, ColorKt.Color(Color.m485getRedimpl(j5), Color.m484getGreenimpl(j5), Color.m482getBlueimpl(j5), 0.09f, Color.m483getColorSpaceimpl(j5)), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(20.0f)), gapComposer, 0);
                    Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(fillElement, 28.0f);
                    FlowRowOverflow flowRowOverflow = OffsetKt.SpaceBetween;
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(flowRowOverflow, horizontal, gapComposer, 6);
                    int iHashCode4 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier4 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM135padding3ABfNKs);
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Stack.m390setimpl(gapComposer, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, updater$$ExternalSyntheticLambda02);
                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode4, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier4, updater$$ExternalSyntheticLambda04);
                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                    Modifier modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion, 1.0f), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 12.0f, 7);
                    Arrangement$End$1 arrangement$End$1 = OffsetKt.Start;
                    long j6 = j;
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, gapComposer, 48);
                    int iHashCode5 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier5 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM139paddingqDBjuR0$default);
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Stack.m390setimpl(gapComposer, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, updater$$ExternalSyntheticLambda02);
                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode5, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier5, updater$$ExternalSyntheticLambda04);
                    ImageKt.Image(asyncImagePainter, null, ImageKt.m42borderxT4_qwU(ClipKt.clip(SizeKt.m151size3ABfNKs(companion, 64.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(3.0f)), 1.0f, ColorKt.Color(Color.m485getRedimpl(j5), Color.m484getGreenimpl(j5), Color.m482getBlueimpl(j5), 0.16f, Color.m483getColorSpaceimpl(j5)), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(3.0f)), null, ContentScale.Companion.Crop, CropImageView.DEFAULT_ASPECT_RATIO, null, gapComposer, 24624, 104);
                    OffsetKt.Spacer(gapComposer, SizeKt.m155width3ABfNKs(companion, 16.0f));
                    FlowRowOverflow flowRowOverflow2 = OffsetKt.Center;
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(flowRowOverflow2, horizontal, gapComposer, 54);
                    int iHashCode6 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier6 = ZIndexModifierKt.materializeModifier(gapComposer, layoutWeightElement);
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Stack.m390setimpl(gapComposer, columnMeasurePolicy2, updater$$ExternalSyntheticLambda0);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, updater$$ExternalSyntheticLambda02);
                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode6, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier6, updater$$ExternalSyntheticLambda04);
                    String str2 = mediaMetadata.title;
                    long sp = IntMath.getSp(20);
                    FontWeight fontWeight = FontWeight.Bold;
                    mediaMetadata2 = mediaMetadata;
                    TextKt.m352TextNvy7gAk(str2, OffsetKt.m139paddingqDBjuR0$default(companion, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 2.0f, 7), j5, sp, null, fontWeight, null, 0L, null, 0L, 2, false, 1, 0, null, gapComposer, 1597488, 24960, 241576);
                    List list = mediaMetadata2.artists;
                    Object objRememberedValue3 = gapComposer.rememberedValue();
                    if (objRememberedValue3 == neverEqualPolicy) {
                        objRememberedValue3 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 17);
                        gapComposer.updateRememberedValue(objRememberedValue3);
                    }
                    TextKt.m352TextNvy7gAk(CollectionsKt.joinToString$default(list, null, null, null, (Function1) objRememberedValue3, 31), null, j4, IntMath.getSp(16), null, null, null, 0L, null, 0L, 2, false, 1, 0, null, gapComposer, 24576, 24960, 241642);
                    gapComposer.end(true);
                    gapComposer.end(true);
                    OffsetKt.BoxWithConstraints(OffsetKt.m137paddingVpY3zN4$default(SizeKt.fillMaxWidth(new LayoutWeightElement(1.0f, true), 1.0f), CropImageView.DEFAULT_ASPECT_RATIO, 6.0f, 1), (i == 1 || i == 5) ? Alignment.Companion.CenterStart : (i == 2 || i == 6) ? Alignment.Companion.CenterEnd : biasAlignment, Expect_jvmKt.rememberComposableLambda(-163401683, new Function3() { // from class: com.metrolist.music.ui.component.LyricsImageCardKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = (BoxWithConstraintsScopeImpl) obj;
                            Composer composer2 = (Composer) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            boxWithConstraintsScopeImpl.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((GapComposer) composer2).changed(boxWithConstraintsScopeImpl) ? 4 : 2;
                            }
                            GapComposer gapComposer2 = (GapComposer) composer2;
                            if (gapComposer2.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                float fM118getMaxWidthD9Ej5fM = boxWithConstraintsScopeImpl.m118getMaxWidthD9Ej5fM();
                                float fM117getMaxHeightD9Ej5fM = boxWithConstraintsScopeImpl.m117getMaxHeightD9Ej5fM();
                                FontWeight fontWeight2 = FontWeight.Bold;
                                long jPack = IntMath.pack(8589934592L, 0.005f);
                                long j7 = j5;
                                int i7 = i;
                                TextStyle textStyle = new TextStyle(j7, 0L, fontWeight2, null, null, jPack, i7, 0L, null, null, 16744314);
                                TextMeasurer textMeasurerRememberTextMeasurer = TextRangeKt.rememberTextMeasurer(gapComposer2);
                                String str3 = str;
                                long jM1498rememberAdjustedFontSizeQZzena4 = MenuKt.m1498rememberAdjustedFontSizeQZzena4(str3, (fM118getMaxWidthD9Ej5fM - 8.0f) + CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO + (fM117getMaxHeightD9Ej5fM - 8.0f), density, str3.length() < 50 ? IntMath.getSp(24) : str3.length() < 100 ? IntMath.getSp(20) : str3.length() < 200 ? IntMath.getSp(17) : str3.length() < 300 ? IntMath.getSp(15) : IntMath.getSp(13), IntMath.getSp(18), textStyle, textMeasurerRememberTextMeasurer, gapComposer2, 196608);
                                long jPack2 = IntMath.pack(4294967296L, TextUnit.m814getValueimpl(jM1498rememberAdjustedFontSizeQZzena4));
                                IntMath.m898checkArithmeticR2X_6o(jPack2);
                                TextKt.m352TextNvy7gAk(str3, SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), 0L, 0L, null, null, null, 0L, new TextAlign(i7), 0L, 2, false, 0, 0, TextStyle.m750copyp1EtxEg$default(textStyle, 0L, jM1498rememberAdjustedFontSizeQZzena4, null, null, null, null, 0L, IntMath.pack(1095216660480L & jPack2, TextUnit.m814getValueimpl(jPack2) * 1.2f), null, null, 16646141), gapComposer2, 48, 384, 125948);
                            } else {
                                gapComposer2.skipToGroupEnd();
                            }
                            return Unit.INSTANCE;
                        }
                    }, gapComposer), gapComposer, 3072, 4);
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, gapComposer, 48);
                    int iHashCode7 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier7 = ZIndexModifierKt.materializeModifier(gapComposer, modifierFillMaxWidth);
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Stack.m390setimpl(gapComposer, rowMeasurePolicy2, updater$$ExternalSyntheticLambda0);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, updater$$ExternalSyntheticLambda02);
                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode7, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier7, updater$$ExternalSyntheticLambda04);
                    Modifier modifierM39backgroundbw27NRU2 = ImageKt.m39backgroundbw27NRU(ClipKt.clip(SizeKt.m151size3ABfNKs(companion, 44.0f), RoundedCornerShapeKt.RoundedCornerShape(50)), j4, rectangleShapeKt$RectangleShape$1);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                    int iHashCode8 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier8 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM39backgroundbw27NRU2);
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy4, updater$$ExternalSyntheticLambda0);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, updater$$ExternalSyntheticLambda02);
                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode8, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier8, updater$$ExternalSyntheticLambda04);
                    ImageKt.Image(IntMath.painterResource(R.drawable.small_icon, 0, gapComposer), null, SizeKt.m151size3ABfNKs(companion, 38.0f), null, null, CropImageView.DEFAULT_ASPECT_RATIO, new BlendModeColorFilter(j6, 5), gapComposer, 440, 56);
                    gapComposer.end(true);
                    OffsetKt.Spacer(gapComposer, SizeKt.m155width3ABfNKs(companion, 8.0f));
                    TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.app_name, gapComposer), null, j4, IntMath.getSp(14), null, fontWeight, null, 0L, null, 0L, 0, false, 0, 0, null, gapComposer, 1597440, 0, 262058);
                    gapComposer = gapComposer;
                    gapComposer.end(true);
                    gapComposer.end(true);
                    gapComposer.end(true);
                    gapComposer.end(true);
                    z2 = z3;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                final MediaMetadata mediaMetadata3 = mediaMetadata2;
                final boolean z5 = z2;
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.LyricsImageCardKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        MenuKt.m1485LyricsImageCardlt3F8c8(str, mediaMetadata3, z5, color, lyricsBackgroundStyle, color2, color3, i, (Composer) obj, Stack.updateChangedFlags(i2 | 1), i3);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i5 |= 384;
        z2 = z;
        i4 = i5 | (!gapComposer.changed(color) ? 2048 : 1024) | (!gapComposer.changed(color2) ? 131072 : 65536) | (!gapComposer.changed(color3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (!gapComposer.changed(i) ? 8388608 : 4194304);
        if (gapComposer.shouldExecute(i4 & 1, (4785299 & i4) == 4785298)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0399  */
    /* renamed from: LyricsLine-qf1pgW4, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1486LyricsLineqf1pgW4(final int i, final LyricsEntry lyricsEntry, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final Function0 function0, final long j, final PlayerConnection playerConnection, final long j2, final LyricsPosition lyricsPosition, final boolean z6, final boolean z7, final int i2, final boolean z8, final List list, final boolean z9, final Function1 function1, final Function0 function02, final Function0 function03, Modifier modifier, Composer composer, final int i3) throws Throwable {
        GapComposer gapComposer;
        final Modifier modifier2;
        Modifier.Companion companion;
        long j3;
        float f;
        int iOrdinal;
        float f2;
        int iOrdinal2;
        int iOrdinal3;
        final int i4;
        boolean z10;
        int iOrdinal4;
        boolean z11;
        Modifier.Companion companion2;
        BiasAlignment.Horizontal horizontal = Alignment.Companion.End;
        BiasAlignment.Horizontal horizontal2 = Alignment.Companion.Start;
        BiasAlignment biasAlignment = Alignment.Companion.Center;
        BiasAlignment.Horizontal horizontal3 = Alignment.Companion.CenterHorizontally;
        boolean z12 = lyricsEntry.isBackground;
        String str = lyricsEntry.agent;
        function0.getClass();
        lyricsPosition.getClass();
        list.getClass();
        function1.getClass();
        function02.getClass();
        function03.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1828768605);
        int i5 = i3 | (gapComposer2.changed(i) ? 4 : 2) | (gapComposer2.changed(lyricsEntry) ? 32 : 16) | (gapComposer2.changed(z) ? 256 : 128) | (gapComposer2.changed(z2) ? 2048 : 1024) | (gapComposer2.changed(z3) ? 16384 : 8192) | (gapComposer2.changed(z4) ? 131072 : 65536) | (gapComposer2.changed(z5) ? 1048576 : 524288) | (gapComposer2.changed(j) ? 67108864 : 33554432) | (gapComposer2.changedInstance(playerConnection) ? 536870912 : 268435456);
        int i6 = '6' | (gapComposer2.changed(j2) ? (char) 256 : (char) 128) | (gapComposer2.changed(lyricsPosition.ordinal()) ? (char) 2048 : (char) 1024) | (gapComposer2.changed(z6) ? (char) 16384 : (char) 8192) | (gapComposer2.changed(z7) ? (char) 0 : (char) 0) | (gapComposer2.changed(i2) ? (char) 0 : (char) 0) | (gapComposer2.changed(z8) ? 8388608 : 4194304) | (gapComposer2.changed(list) ? (char) 0 : (char) 0) | (gapComposer2.changed(z9) ? (char) 0 : (char) 0);
        int i7 = (gapComposer2.changedInstance(function1) ? (char) 4 : (char) 2) | (gapComposer2.changedInstance(function02) ? ' ' : (char) 16) | (gapComposer2.changedInstance(function03) ? (char) 256 : (char) 128) | 3072;
        if (gapComposer2.shouldExecute(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 306783379) == 306783378 && (i7 & 1171) == 1170) ? false : true)) {
            Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion3, 1.0f);
            boolean z13 = (i7 & 14) == 4;
            Object objRememberedValue = gapComposer2.rememberedValue();
            if (z13 || objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new CodecsKt$$ExternalSyntheticLambda0(function1, (byte) 14);
                gapComposer2.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM48combinedClickablehoGz1lA$default = ImageKt.m48combinedClickablehoGz1lA$default(ClipKt.clip(RulerKt.onSizeChanged(modifierFillMaxWidth, (Function1) objRememberedValue), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), false, function03, function02, 239);
            if (z4 && z5) {
                gapComposer2.startReplaceGroup(-804968998);
                companion = companion3;
                j3 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainerHighest;
                gapComposer2.end(false);
            } else {
                companion = companion3;
                gapComposer2.startReplaceGroup(-804967890);
                gapComposer2.end(false);
                j3 = 0;
            }
            Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(modifierM48combinedClickablehoGz1lA$default, j3, ColorKt.RectangleShape);
            int iOrdinal5 = lyricsPosition.ordinal();
            if (iOrdinal5 != 0) {
                if (iOrdinal5 == 1) {
                    f = 24.0f;
                    iOrdinal = lyricsPosition.ordinal();
                    if (iOrdinal == 0) {
                        f2 = 11.0f;
                        Modifier modifierM138paddingqDBjuR0 = OffsetKt.m138paddingqDBjuR0(modifierM39backgroundbw27NRU, f, z12 ? CropImageView.DEFAULT_ASPECT_RATIO : 12.0f, f2, z12 ? 2.0f : 12.0f);
                        if (!z6 || !Intrinsics.areEqual(str, "v1")) {
                            if (z6 || !Intrinsics.areEqual(str, "v2")) {
                                if ((z6 || !Intrinsics.areEqual(str, "v1000")) && !z12) {
                                    iOrdinal2 = lyricsPosition.ordinal();
                                    if (iOrdinal2 == 0) {
                                        horizontal3 = horizontal2;
                                    } else if (iOrdinal2 != 1) {
                                        if (iOrdinal2 != 2) {
                                            PathKt$$ExternalSyntheticBUOutline0.m$1();
                                            return;
                                        }
                                        horizontal3 = horizontal;
                                    }
                                }
                                if (!z6 && Intrinsics.areEqual(str, "v1")) {
                                    z10 = z12;
                                    i4 = 1;
                                    if (z6) {
                                    }
                                } else if (z6 || !Intrinsics.areEqual(str, "v2")) {
                                    if ((z6 || !Intrinsics.areEqual(str, "v1000")) && !z12) {
                                        iOrdinal3 = lyricsPosition.ordinal();
                                        if (iOrdinal3 != 0) {
                                            if (iOrdinal3 != 1) {
                                                if (iOrdinal3 != 2) {
                                                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                    return;
                                                }
                                                z10 = z12;
                                                i4 = 2;
                                                if (z6 && Intrinsics.areEqual(str, "v1")) {
                                                    biasAlignment = Alignment.Companion.CenterStart;
                                                } else if (z6 || !Intrinsics.areEqual(str, "v2")) {
                                                    if (z10 && (!z6 || !Intrinsics.areEqual(str, "v1000"))) {
                                                        iOrdinal4 = lyricsPosition.ordinal();
                                                        if (iOrdinal4 != 0) {
                                                            biasAlignment = Alignment.Companion.CenterStart;
                                                        } else if (iOrdinal4 != 1) {
                                                            if (iOrdinal4 != 2) {
                                                                PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                                return;
                                                            }
                                                            biasAlignment = Alignment.Companion.CenterEnd;
                                                        }
                                                        z11 = false;
                                                    }
                                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, z11);
                                                    int iHashCode = Long.hashCode(gapComposer2.compositeKeyHashCode);
                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer2.currentCompositionLocalScope();
                                                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM138paddingqDBjuR0);
                                                    ComposeUiNode.Companion.getClass();
                                                    gapComposer2.startReusableNode();
                                                    if (gapComposer2.inserting) {
                                                        gapComposer2.useNode();
                                                    } else {
                                                        gapComposer2.createNode(LayoutNode.Constructor);
                                                    }
                                                    Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                    Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                    Stack.m390setimpl(gapComposer2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                                                    Stack.m389reconcileimpl(gapComposer2);
                                                    Stack.m390setimpl(gapComposer2, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                                                    if (z10) {
                                                        companion2 = companion;
                                                        gapComposer2.startReplaceGroup(-833538177);
                                                        LyricsLine_qf1pgW4$lambda$1$LyricContent(horizontal3, lyricsEntry, z, z2, z7, i2, i, j2, z8, i4, function0, j, playerConnection, z9, list, gapComposer2);
                                                        gapComposer = gapComposer2;
                                                        gapComposer.end(false);
                                                    } else {
                                                        gapComposer2.startReplaceGroup(-833799011);
                                                        final BiasAlignment.Horizontal horizontal4 = horizontal3;
                                                        companion2 = companion;
                                                        gapComposer = gapComposer2;
                                                        CrossfadeKt.AnimatedVisibility(z3, null, EnterExitTransitionKt.fadeIn$default(ArcSplineKt.tween$default(250, 100, null, 4), CropImageView.DEFAULT_ASPECT_RATIO, 2), EnterExitTransitionKt.fadeOut$default(ArcSplineKt.tween$default(250, 0, null, 6), CropImageView.DEFAULT_ASPECT_RATIO, 2), null, Expect_jvmKt.rememberComposableLambda(318894986, new Function3() { // from class: com.metrolist.music.ui.component.LyricsLineKt$$ExternalSyntheticLambda1
                                                            @Override // kotlin.jvm.functions.Function3
                                                            public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
                                                                Composer composer2 = (Composer) obj2;
                                                                int iIntValue = ((Integer) obj3).intValue();
                                                                ((AnimatedVisibilityScope) obj).getClass();
                                                                GapComposer gapComposer3 = (GapComposer) composer2;
                                                                if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                                    MenuKt.LyricsLine_qf1pgW4$lambda$1$LyricContent(horizontal4, lyricsEntry, z, z2, z7, i2, i, j2, z8, i4, function0, j, playerConnection, z9, list, gapComposer3);
                                                                } else {
                                                                    gapComposer3.skipToGroupEnd();
                                                                }
                                                                return Unit.INSTANCE;
                                                            }
                                                        }, gapComposer), gapComposer, ((i5 >> 12) & 14) | 200064, 18);
                                                        gapComposer.end(false);
                                                    }
                                                    gapComposer.end(true);
                                                    modifier2 = companion2;
                                                } else {
                                                    biasAlignment = Alignment.Companion.CenterEnd;
                                                }
                                                z11 = false;
                                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, z11);
                                                int iHashCode2 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer2.currentCompositionLocalScope();
                                                Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM138paddingqDBjuR0);
                                                ComposeUiNode.Companion.getClass();
                                                gapComposer2.startReusableNode();
                                                if (gapComposer2.inserting) {
                                                }
                                                Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                                                Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                Stack.m390setimpl(gapComposer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                                                Stack.m389reconcileimpl(gapComposer2);
                                                Stack.m390setimpl(gapComposer2, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                                                if (z10) {
                                                }
                                                gapComposer.end(true);
                                                modifier2 = companion2;
                                            }
                                        }
                                        z10 = z12;
                                        i4 = 1;
                                        if (z6) {
                                            if (z6) {
                                                if (z10) {
                                                    z11 = false;
                                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy22 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, z11);
                                                    int iHashCode22 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope22 = gapComposer2.currentCompositionLocalScope();
                                                    Modifier modifierMaterializeModifier22 = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM138paddingqDBjuR0);
                                                    ComposeUiNode.Companion.getClass();
                                                    gapComposer2.startReusableNode();
                                                    if (gapComposer2.inserting) {
                                                    }
                                                    Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy22, ComposeUiNode.Companion.SetMeasurePolicy);
                                                    Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope22, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                    Stack.m390setimpl(gapComposer2, Integer.valueOf(iHashCode22), ComposeUiNode.Companion.SetCompositeKeyHash);
                                                    Stack.m389reconcileimpl(gapComposer2);
                                                    Stack.m390setimpl(gapComposer2, modifierMaterializeModifier22, ComposeUiNode.Companion.SetModifier);
                                                    if (z10) {
                                                    }
                                                    gapComposer.end(true);
                                                    modifier2 = companion2;
                                                } else {
                                                    iOrdinal4 = lyricsPosition.ordinal();
                                                    if (iOrdinal4 != 0) {
                                                    }
                                                    z11 = false;
                                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy222 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, z11);
                                                    int iHashCode222 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope222 = gapComposer2.currentCompositionLocalScope();
                                                    Modifier modifierMaterializeModifier222 = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM138paddingqDBjuR0);
                                                    ComposeUiNode.Companion.getClass();
                                                    gapComposer2.startReusableNode();
                                                    if (gapComposer2.inserting) {
                                                    }
                                                    Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy222, ComposeUiNode.Companion.SetMeasurePolicy);
                                                    Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope222, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                    Stack.m390setimpl(gapComposer2, Integer.valueOf(iHashCode222), ComposeUiNode.Companion.SetCompositeKeyHash);
                                                    Stack.m389reconcileimpl(gapComposer2);
                                                    Stack.m390setimpl(gapComposer2, modifierMaterializeModifier222, ComposeUiNode.Companion.SetModifier);
                                                    if (z10) {
                                                    }
                                                    gapComposer.end(true);
                                                    modifier2 = companion2;
                                                }
                                            }
                                        }
                                    }
                                    i4 = 3;
                                    z10 = z12;
                                    if (z6) {
                                    }
                                } else {
                                    z10 = z12;
                                    i4 = 2;
                                    if (z6) {
                                    }
                                }
                            } else {
                                horizontal3 = horizontal;
                                if (!z6) {
                                    if (z6) {
                                        if (z6) {
                                            iOrdinal3 = lyricsPosition.ordinal();
                                            if (iOrdinal3 != 0) {
                                            }
                                            z10 = z12;
                                            i4 = 1;
                                            if (z6) {
                                            }
                                        } else {
                                            iOrdinal3 = lyricsPosition.ordinal();
                                            if (iOrdinal3 != 0) {
                                            }
                                            z10 = z12;
                                            i4 = 1;
                                            if (z6) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            PathKt$$ExternalSyntheticBUOutline0.m$1();
                            return;
                        }
                        f2 = 11.0f;
                        Modifier modifierM138paddingqDBjuR02 = OffsetKt.m138paddingqDBjuR0(modifierM39backgroundbw27NRU, f, z12 ? CropImageView.DEFAULT_ASPECT_RATIO : 12.0f, f2, z12 ? 2.0f : 12.0f);
                        if (!z6) {
                            if (z6) {
                                if (z6) {
                                    iOrdinal2 = lyricsPosition.ordinal();
                                    if (iOrdinal2 == 0) {
                                    }
                                    if (!z6) {
                                    }
                                } else {
                                    iOrdinal2 = lyricsPosition.ordinal();
                                    if (iOrdinal2 == 0) {
                                    }
                                    if (!z6) {
                                    }
                                }
                            }
                        }
                    } else {
                        f2 = 24.0f;
                        Modifier modifierM138paddingqDBjuR022 = OffsetKt.m138paddingqDBjuR0(modifierM39backgroundbw27NRU, f, z12 ? CropImageView.DEFAULT_ASPECT_RATIO : 12.0f, f2, z12 ? 2.0f : 12.0f);
                        if (!z6) {
                        }
                    }
                } else if (iOrdinal5 != 2) {
                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                    return;
                }
            }
            f = 11.0f;
            iOrdinal = lyricsPosition.ordinal();
            if (iOrdinal == 0) {
            }
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(i, lyricsEntry, z, z2, z3, z4, z5, function0, j, playerConnection, j2, lyricsPosition, z6, z7, i2, z8, list, z9, function1, function02, function03, modifier2, i3) { // from class: com.metrolist.music.ui.component.LyricsLineKt$$ExternalSyntheticLambda2
                public final /* synthetic */ int f$0;
                public final /* synthetic */ LyricsEntry f$1;
                public final /* synthetic */ long f$12;
                public final /* synthetic */ LyricsPosition f$13;
                public final /* synthetic */ boolean f$14;
                public final /* synthetic */ boolean f$15;
                public final /* synthetic */ int f$16;
                public final /* synthetic */ boolean f$17;
                public final /* synthetic */ List f$18;
                public final /* synthetic */ boolean f$19;
                public final /* synthetic */ boolean f$2;
                public final /* synthetic */ Function1 f$20;
                public final /* synthetic */ Function0 f$21;
                public final /* synthetic */ Function0 f$22;
                public final /* synthetic */ Modifier f$23;
                public final /* synthetic */ boolean f$3;
                public final /* synthetic */ boolean f$4;
                public final /* synthetic */ boolean f$5;
                public final /* synthetic */ boolean f$6;
                public final /* synthetic */ Function0 f$7;
                public final /* synthetic */ long f$8;
                public final /* synthetic */ PlayerConnection f$9;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(1086324737);
                    MenuKt.m1486LyricsLineqf1pgW4(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$12, this.f$13, this.f$14, this.f$15, this.f$16, this.f$17, this.f$18, this.f$19, this.f$20, this.f$21, this.f$22, this.f$23, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void LyricsLine_qf1pgW4$lambda$1$LyricContent(BiasAlignment.Horizontal horizontal, LyricsEntry lyricsEntry, boolean z, boolean z2, boolean z3, int i, int i2, long j, boolean z4, int i3, Function0 function0, long j2, PlayerConnection playerConnection, boolean z5, List list, Composer composer) throws Throwable {
        boolean z6;
        List listListOf;
        Object obj;
        int i4;
        boolean z7;
        long j3;
        Modifier.Companion companion;
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion2, 1.0f);
        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, horizontal, composer, 0);
        GapComposer gapComposer = (GapComposer) composer;
        int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
        Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierFillMaxWidth);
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
        boolean zIsGlassStyle = UiStyleKt.isGlassStyle(gapComposer);
        boolean z8 = lyricsEntry.isBackground;
        long j4 = lyricsEntry.time;
        List list2 = lyricsEntry.words;
        String str = lyricsEntry.text;
        float f = 0.45f;
        float f2 = z8 ? zIsGlassStyle ? 0.25f : 0.2f : zIsGlassStyle ? 0.45f : 0.38f;
        float f3 = z8 ? 0.55f : 0.38f;
        if (!z || z8 || z2) {
            f = 1.0f;
        } else if (!z3 || i < 0) {
            f = f2;
        } else {
            int iAbs = Math.abs(i2 - i);
            if (iAbs == 0) {
                f = f3;
            } else if (iAbs != 1) {
                if (iAbs != 2) {
                    f = 0.3f;
                    if (iAbs != 3) {
                        if (iAbs == 4) {
                            f = zIsGlassStyle ? 0.33f : 0.28f;
                        } else if (!zIsGlassStyle) {
                            f = 0.26f;
                        }
                    } else if (zIsGlassStyle) {
                        f = 0.36f;
                    }
                } else {
                    f = zIsGlassStyle ? 0.4f : 0.34f;
                }
            } else if (!zIsGlassStyle) {
                f = 0.38f;
            }
        }
        GapComposer gapComposer2 = gapComposer;
        long jColor = ColorKt.Color(Color.m485getRedimpl(j), Color.m484getGreenimpl(j), Color.m482getBlueimpl(j), z8 ? f3 : ((Number) AnimateAsStateKt.animateFloatAsState(f, ArcSplineKt.tween$default(250, 0, null, 6), "lyricsLineAlpha", gapComposer, 3120, 20).getValue()).floatValue(), Color.m483getColorSpaceimpl(j));
        MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry.romanizedTextFlow, gapComposer2);
        boolean z9 = ((String) mutableStateCollectAsStateWithLifecycle.getValue()) != null;
        String strRemoveSuffix = (z4 && z9) ? (String) mutableStateCollectAsStateWithLifecycle.getValue() : str;
        if (!z4 || !z9) {
            str = (String) mutableStateCollectAsStateWithLifecycle.getValue();
        }
        if (z8) {
            strRemoveSuffix = strRemoveSuffix != null ? StringsKt.removeSuffix(StringsKt.removePrefix(strRemoveSuffix, "("), ")") : null;
        }
        String strRemoveSuffix2 = z8 ? str != null ? StringsKt.removeSuffix(StringsKt.removePrefix(str, "("), ")") : null : str;
        long jPack = IntMath.pack(4294967296L, z8 ? 25.199999f : (zIsGlassStyle ? 1.0f : 1.12f) * 36.0f);
        FontWeight fontWeight = zIsGlassStyle ? FontWeight.Bold : FontWeight.Medium;
        long jPack2 = IntMath.pack(4294967296L, z8 ? 32.76f : 36.0f * (zIsGlassStyle ? 1.0f : 1.12f) * 1.3f);
        long sp = IntMath.getSp(-0.5d);
        FontFamily fontFamily = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).typography.headlineSmall.spanStyle.fontFamily;
        PlatformTextStyle platformTextStyle = new PlatformTextStyle();
        LineHeightStyle.Alignment.m771constructorimpl(0.5f);
        LineHeightStyle lineHeightStyle = new LineHeightStyle(0.5f, 17, 0);
        FontStyle fontStyle = new FontStyle(z8 ? 1 : 0);
        String str2 = strRemoveSuffix;
        TextStyle textStyle = new TextStyle(0L, jPack, fontWeight, fontStyle, fontFamily, sp, i3, jPack2, platformTextStyle, lineHeightStyle, 15040337);
        if (list2 != null && (!list2.isEmpty())) {
            gapComposer2.startReplaceGroup(1513700379);
            z6 = false;
            gapComposer2.end(false);
        } else if (str2 != null) {
            gapComposer2.startReplaceGroup(1513801346);
            boolean zChanged = gapComposer2.changed(str2) | gapComposer2.changed(j4);
            Object objRememberedValue = gapComposer2.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                Pattern patternCompile = Pattern.compile("\\s+");
                patternCompile.getClass();
                StringsKt.requireNonNegativeLimit(0);
                Matcher matcher = patternCompile.matcher(str2);
                if (matcher.find()) {
                    ArrayList arrayList = new ArrayList(10);
                    int iEnd = 0;
                    do {
                        arrayList.add(str2.subSequence(iEnd, matcher.start()).toString());
                        iEnd = matcher.end();
                    } while (matcher.find());
                    arrayList.add(str2.subSequence(iEnd, str2.length()).toString());
                    listListOf = arrayList;
                } else {
                    listListOf = CollectionsKt__IterablesKt.listOf(str2.toString());
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listListOf) {
                    if (!StringsKt.isBlank((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                double d = j4 / 1000.0d;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                int size = arrayList2.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size) {
                    Object obj3 = arrayList2.get(i6);
                    i6++;
                    int i7 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__IterablesKt.throwIndexOverflow();
                        throw null;
                    }
                    double d2 = (i5 * 0.03d) + d;
                    arrayList3.add(new WordTimestamp((String) obj3, d2, d2 + 0.18d, i5 < arrayList2.size() - 1));
                    i5 = i7;
                }
                gapComposer2.updateRememberedValue(arrayList3);
                obj = arrayList3;
            } else {
                obj = objRememberedValue;
            }
            list2 = (List) obj;
            z6 = false;
            gapComposer2.end(false);
        } else {
            z6 = false;
            gapComposer2.startReplaceGroup(1514586792);
            gapComposer2.end(false);
            list2 = null;
        }
        if (!z || list2 == null || ((!z2 && Math.abs(i2 - i) > 3) || str2 == null)) {
            i4 = i3;
            z7 = z6;
            j3 = j;
            gapComposer2.startReplaceGroup(1515493884);
            String str3 = str2 == null ? "" : str2;
            companion = companion2;
            TextKt.m352TextNvy7gAk(str3, SizeKt.fillMaxWidth(companion, 1.0f), 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, TextStyle.m750copyp1EtxEg$default(textStyle, z2 ? j3 : jColor, 0L, null, null, null, null, 0L, 0L, null, null, 16777214), gapComposer2, 48, 0, 131068);
            gapComposer2.end(z7);
        } else {
            gapComposer2.startReplaceGroup(1514755185);
            z7 = z6;
            m1497WordLevelLyricsFe2fZg(str2, list2, z2, function0, j2, playerConnection, textStyle, jColor, j, lyricsEntry.isBackground, f3, i3, gapComposer2, 262144);
            j3 = j;
            i4 = i3;
            gapComposer2 = gapComposer2;
            gapComposer2.end(z7);
            companion = companion2;
        }
        if (!z5 || list.isEmpty()) {
            gapComposer2.startReplaceGroup(1516300845);
            gapComposer2.end(z7);
        } else {
            gapComposer2.startReplaceGroup(-1475121505);
            if (strRemoveSuffix2 == null) {
                gapComposer2.startReplaceGroup(1515873602);
                gapComposer2.end(z7);
            } else {
                gapComposer2.startReplaceGroup(1515873603);
                TextKt.m352TextNvy7gAk(strRemoveSuffix2, OffsetKt.m139paddingqDBjuR0$default(companion, CropImageView.DEFAULT_ASPECT_RATIO, 2.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 13), ColorKt.Color(Color.m485getRedimpl(j3), Color.m484getGreenimpl(j3), Color.m482getBlueimpl(j3), 0.6f, Color.m483getColorSpaceimpl(j3)), IntMath.getSp(18), null, FontWeight.Normal, null, 0L, new TextAlign(i4), 0L, 0, false, 0, 0, null, gapComposer2, 1597488, 0, 261032);
                gapComposer2.end(z7);
            }
            gapComposer2.end(z7);
        }
        String str4 = (String) FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry.translatedTextFlow, gapComposer2).getValue();
        if (str4 == null) {
            gapComposer2.startReplaceGroup(1516443878);
            gapComposer2.end(z7);
        } else {
            gapComposer2.startReplaceGroup(1516443879);
            TextKt.m352TextNvy7gAk(str4, OffsetKt.m139paddingqDBjuR0$default(companion, CropImageView.DEFAULT_ASPECT_RATIO, 4.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 13), ColorKt.Color(Color.m485getRedimpl(j3), Color.m484getGreenimpl(j3), Color.m482getBlueimpl(j3), 0.5f, Color.m483getColorSpaceimpl(j3)), IntMath.getSp(16), null, FontWeight.Normal, null, 0L, new TextAlign(i4), 0L, 0, false, 0, 0, null, gapComposer2, 1597488, 0, 261032);
            gapComposer2.end(z7);
        }
        gapComposer2.end(true);
    }

    public static final void LyricsShareDialog(String str, String str2, String str3, String str4, Function0 function0, Function0 function02, Composer composer, int i) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        function0.getClass();
        function02.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-703928649);
        int i2 = i | (gapComposer.changed(str) ? 4 : 2) | (gapComposer.changed(str2) ? 32 : 16) | (gapComposer.changed(str3) ? 256 : 128) | (gapComposer.changed(str4) ? 2048 : 1024);
        if (gapComposer.shouldExecute(i2 & 1, (74899 & i2) != 74898)) {
            AlertDialogKt.BasicAlertDialog(function0, null, null, Expect_jvmKt.rememberComposableLambda(-1598949007, new PlayerKt$$ExternalSyntheticLambda78(str, str2, str3, str4, (Context) gapComposer.consume(AndroidCompositionLocals_androidKt.LocalContext), function0, function02), gapComposer), gapComposer, 3078, 6);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new TooltipKt$$ExternalSyntheticLambda3(str, str2, str3, str4, function0, function02, i, (byte) 1);
        }
    }

    public static final void LyricsTranslationHeader(LyricsTranslationHelper.TranslationStatus translationStatus, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        translationStatus.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(724988428);
        int i2 = (gapComposer.changedInstance(translationStatus) ? 4 : 2) | i;
        byte b = 1;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 19) != 18)) {
            modifier2 = modifier;
            CrossfadeKt.AnimatedVisibility(!(translationStatus instanceof LyricsTranslationHelper.TranslationStatus.Idle), modifier2, EnterExitTransitionKt.fadeIn$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3), EnterExitTransitionKt.fadeOut$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3), null, Expect_jvmKt.rememberComposableLambda(-483266844, new OriginalLyricsKt$$ExternalSyntheticLambda21(translationStatus, b), gapComposer), gapComposer, 200112, 16);
        } else {
            modifier2 = modifier;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda1(translationStatus, modifier2, i, (byte) 12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Material3MenuGroup(List list, Composer composer, int i) {
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02;
        Material3MenuItemData material3MenuItemData;
        Modifier.Companion companion;
        Modifier modifierM39backgroundbw27NRU;
        list.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1201696321);
        int i2 = (gapComposer.changed(list) ? 4 : 2) | i;
        boolean z = true;
        boolean z2 = false;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 3) != 2)) {
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(GlassComponentsKt.glassCard(SizeKt.fillMaxWidth(companion2, 1.0f), GlassComponentsKt.m1480glassShapeixp7dh8(22.0f, 12.0f, gapComposer), gapComposer), UiStyleKt.isGlassStyle(gapComposer) ? 4.0f : 0.0f);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement$SpacedAligned(UiStyleKt.isGlassStyle(gapComposer) ? 2.0f : 0.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5)), Alignment.Companion.Start, gapComposer, 0);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM135padding3ABfNKs);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z3 = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z3) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer, columnMeasurePolicy, updater$$ExternalSyntheticLambda03);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda04);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05 = ComposeUiNode.Companion.SetCompositeKeyHash;
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode, gapComposer, updater$$ExternalSyntheticLambda05, gapComposer);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda06 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda06);
            gapComposer.startReplaceGroup(1700136755);
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__IterablesKt.throwIndexOverflow();
                    throw null;
                }
                Material3MenuItemData material3MenuItemData2 = (Material3MenuItemData) obj;
                if (UiStyleKt.isGlassStyle(gapComposer) || i3 <= 0) {
                    updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda05;
                    updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda06;
                    material3MenuItemData = material3MenuItemData2;
                    gapComposer.startReplaceGroup(-2091691560);
                } else {
                    gapComposer.startReplaceGroup(-760211140);
                    material3MenuItemData = material3MenuItemData2;
                    updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda06;
                    updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda05;
                    DialogKt.m1467EditorialDivideriJQMabo(null, 0L, gapComposer, 0, 3);
                }
                gapComposer.end(z2);
                Modifier modifierM = Format$$ExternalSyntheticOutline0.m(14.0f, CropImageView.DEFAULT_ASPECT_RATIO, gapComposer, SizeKt.fillMaxWidth(companion2, 1.0f));
                CardColors cardColors = material3MenuItemData.cardColors;
                if (cardColors != null) {
                    long j = cardColors.containerColor;
                    Color color = new Color(j);
                    Modifier.Companion companion3 = companion2;
                    if (ULong.m1869equalsimpl0(j, ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, ColorSpaces.Unspecified))) {
                        color = null;
                    }
                    if (color != null) {
                        companion = companion3;
                        modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(companion, color.value, ColorKt.RectangleShape);
                        if (modifierM39backgroundbw27NRU == null) {
                        }
                        Modifier modifierThen = modifierM.then(modifierM39backgroundbw27NRU);
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                        int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen);
                        ComposeUiNode.Companion.getClass();
                        gapComposer.startReusableNode();
                        if (gapComposer.inserting) {
                            gapComposer.useNode();
                        } else {
                            gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                        }
                        Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda03);
                        Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda04);
                        updater$$ExternalSyntheticLambda05 = updater$$ExternalSyntheticLambda0;
                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda05, gapComposer);
                        updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda02;
                        Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda06);
                        Material3MenuItemRow(material3MenuItemData, gapComposer, 0);
                        gapComposer.end(true);
                        z2 = false;
                        z = true;
                        companion2 = companion;
                        i3 = i4;
                    } else {
                        companion = companion3;
                    }
                } else {
                    companion = companion2;
                }
                modifierM39backgroundbw27NRU = companion;
                Modifier modifierThen2 = modifierM.then(modifierM39backgroundbw27NRU);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                int iHashCode22 = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope22 = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier22 = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen2);
                ComposeUiNode.Companion.getClass();
                gapComposer.startReusableNode();
                if (gapComposer.inserting) {
                }
                Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy2, updater$$ExternalSyntheticLambda03);
                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope22, updater$$ExternalSyntheticLambda04);
                updater$$ExternalSyntheticLambda05 = updater$$ExternalSyntheticLambda0;
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode22, gapComposer, updater$$ExternalSyntheticLambda05, gapComposer);
                updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda02;
                Stack.m390setimpl(gapComposer, modifierMaterializeModifier22, updater$$ExternalSyntheticLambda06);
                Material3MenuItemRow(material3MenuItemData, gapComposer, 0);
                gapComposer.end(true);
                z2 = false;
                z = true;
                companion2 = companion;
                i3 = i4;
            }
            gapComposer.end(z2);
            gapComposer.end(z);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new LayoutKt$$ExternalSyntheticLambda0(i, list);
        }
    }

    public static final void Material3MenuItemRow(Material3MenuItemData material3MenuItemData, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-932897415);
        int i2 = (gapComposer.changed(material3MenuItemData) ? 4 : 2) | i;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 3) != 2)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierPressScale = DialogKt.pressScale(SizeKt.fillMaxWidth(companion, 1.0f), 0.99f);
            boolean z = material3MenuItemData.onClick != null;
            boolean z2 = (i2 & 14) == 4;
            Object objRememberedValue = gapComposer.rememberedValue();
            if (z2 || objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new ImageLoader$Builder$$ExternalSyntheticLambda1((byte) 11, material3MenuItemData);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM136paddingVpY3zN4 = OffsetKt.m136paddingVpY3zN4(ImageKt.m46clickableoSLSa3U$default(modifierPressScale, z, null, (Function0) objRememberedValue, 14), 16.0f, 14.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Start, Alignment.Companion.CenterVertically, gapComposer, 48);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM136paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z3 = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z3) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda03);
            Stack.m389reconcileimpl(gapComposer);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
            Function2 function2 = material3MenuItemData.icon;
            if (function2 == null) {
                gapComposer.startReplaceGroup(2083570661);
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(2083570662);
                function2.invoke(gapComposer, 0);
                OffsetKt.Spacer(gapComposer, SizeKt.m155width3ABfNKs(companion, 16.0f));
                gapComposer.end(false);
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer, 0);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, layoutWeightElement);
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
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            TextKt.ProvideTextStyle(((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.titleMedium, Expect_jvmKt.rememberComposableLambda(2106035332, new MenuKt$$ExternalSyntheticLambda2(material3MenuItemData), gapComposer), gapComposer, 48);
            Function2 function22 = material3MenuItemData.description;
            if (function22 == null) {
                gapComposer.startReplaceGroup(183061656);
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(183061657);
                OffsetKt.Spacer(gapComposer, SizeKt.m145height3ABfNKs(companion, 2.0f));
                TextKt.ProvideTextStyle(TextStyle.m750copyp1EtxEg$default(((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.bodyMedium, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant, 0L, null, null, null, null, 0L, 0L, null, null, 16777214), Expect_jvmKt.rememberComposableLambda(-1206890390, new StringValuesKt$$ExternalSyntheticLambda0(function22, (byte) 10), gapComposer), gapComposer, 48);
                gapComposer.end(false);
            }
            gapComposer.end(true);
            Function2 function23 = material3MenuItemData.trailingContent;
            if (function23 == null) {
                gapComposer.startReplaceGroup(2084259326);
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(2084259327);
                OffsetKt.Spacer(gapComposer, SizeKt.m155width3ABfNKs(companion, 8.0f));
                function23.invoke(gapComposer, 0);
                gapComposer.end(false);
            }
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MenuKt$$ExternalSyntheticLambda2(material3MenuItemData, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Material3SettingsGroup(String str, List list, Modifier modifier, Composer composer, int i, int i2) {
        String str2;
        int i3;
        Modifier modifier2;
        Modifier modifier3;
        GapComposer gapComposer;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        BiasAlignment.Horizontal horizontal;
        Modifier modifier4;
        Arrangement$Top$1 arrangement$Top$1;
        TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3;
        boolean z;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0;
        Modifier.Companion companion;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03;
        String str3;
        GapComposer gapComposer2;
        GapComposer gapComposer3;
        ?? r0;
        list.getClass();
        GapComposer gapComposer4 = (GapComposer) composer;
        gapComposer4.startRestartGroup(-1419799398);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            str2 = str;
        } else if ((i & 6) == 0) {
            str2 = str;
            i3 = (gapComposer4.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? gapComposer4.changed(list) : gapComposer4.changedInstance(list) ? 32 : 16;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= gapComposer4.changed(modifier2) ? 2048 : 1024;
            }
            if (gapComposer4.shouldExecute(i3 & 1, (i3 & 1043) == 1042)) {
                gapComposer4.skipToGroupEnd();
                modifier3 = modifier2;
                gapComposer = gapComposer4;
            } else {
                if (i4 != 0) {
                    str2 = null;
                }
                Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                Modifier modifier5 = i5 != 0 ? companion2 : modifier2;
                boolean zIsGlassStyle = UiStyleKt.isGlassStyle(gapComposer4);
                float f = 1.0f;
                Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(modifier5, 1.0f);
                Arrangement$Top$1 arrangement$Top$12 = OffsetKt.Top;
                BiasAlignment.Horizontal horizontal2 = Alignment.Companion.Start;
                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$12, horizontal2, gapComposer4, 0);
                int iHashCode = Long.hashCode(gapComposer4.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer4.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer4, modifierFillMaxWidth);
                ComposeUiNode.Companion.getClass();
                gapComposer4.startReusableNode();
                boolean z2 = gapComposer4.inserting;
                TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = LayoutNode.Constructor;
                if (z2) {
                    gapComposer4.createNode(textKt$$ExternalSyntheticLambda32);
                } else {
                    gapComposer4.useNode();
                }
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetMeasurePolicy;
                Stack.m390setimpl(gapComposer4, columnMeasurePolicy, updater$$ExternalSyntheticLambda04);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda05);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda06 = ComposeUiNode.Companion.SetCompositeKeyHash;
                Stack.m390setimpl(gapComposer4, numValueOf, updater$$ExternalSyntheticLambda06);
                Stack.m389reconcileimpl(gapComposer4);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda07 = ComposeUiNode.Companion.SetModifier;
                Stack.m390setimpl(gapComposer4, modifierMaterializeModifier, updater$$ExternalSyntheticLambda07);
                if (str2 == null) {
                    gapComposer4.startReplaceGroup(-420873148);
                    gapComposer4.end(false);
                    horizontal = horizontal2;
                    modifier4 = modifier5;
                    str3 = str2;
                    arrangement$Top$1 = arrangement$Top$12;
                    textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                    r0 = 0;
                    updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda05;
                    updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda07;
                    updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda06;
                    gapComposer3 = gapComposer4;
                } else {
                    gapComposer4.startReplaceGroup(-420873147);
                    if (zIsGlassStyle) {
                        gapComposer4.startReplaceGroup(-201717797);
                        String upperCase = str2.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                        horizontal = horizontal2;
                        modifier4 = modifier5;
                        String str4 = str2;
                        z = false;
                        arrangement$Top$1 = arrangement$Top$12;
                        textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                        TextKt.m352TextNvy7gAk(upperCase, OffsetKt.m139paddingqDBjuR0$default(companion2, 16.0f, 8.0f, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 4), ((MaterialTheme$Values) gapComposer4.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, TextStyle.m750copyp1EtxEg$default(((MaterialTheme$Values) gapComposer4.consume(staticProvidableCompositionLocal)).typography.labelMedium, 0L, 0L, FontWeight.SemiBold, null, null, null, IntMath.getSp(0.8d), 0L, null, null, 16777083), gapComposer4, 0, 0, 131064);
                        GapComposer gapComposer5 = gapComposer4;
                        gapComposer5.end(false);
                        str3 = str4;
                        companion = companion2;
                        updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda05;
                        updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda06;
                        updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda07;
                        gapComposer2 = gapComposer5;
                    } else {
                        horizontal = horizontal2;
                        modifier4 = modifier5;
                        String str5 = str2;
                        arrangement$Top$1 = arrangement$Top$12;
                        textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                        z = false;
                        gapComposer4.startReplaceGroup(-201337954);
                        Modifier modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, CropImageView.DEFAULT_ASPECT_RATIO, 10.0f, 5);
                        ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, gapComposer4, 0);
                        int iHashCode2 = Long.hashCode(gapComposer4.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer4.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer4, modifierM139paddingqDBjuR0$default);
                        gapComposer4.startReusableNode();
                        if (gapComposer4.inserting) {
                            gapComposer4.createNode(textKt$$ExternalSyntheticLambda3);
                        } else {
                            gapComposer4.useNode();
                        }
                        Stack.m390setimpl(gapComposer4, columnMeasurePolicy2, updater$$ExternalSyntheticLambda04);
                        Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda05);
                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer4, updater$$ExternalSyntheticLambda06, gapComposer4);
                        Stack.m390setimpl(gapComposer4, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda07);
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = MaterialThemeKt._localMaterialTheme;
                        updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda06;
                        companion = companion2;
                        updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda05;
                        updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda07;
                        TextKt.m352TextNvy7gAk(str5, null, ((MaterialTheme$Values) gapComposer4.consume(staticProvidableCompositionLocal2)).colorScheme.onSurface, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, TextStyle.m750copyp1EtxEg$default(((MaterialTheme$Values) gapComposer4.consume(staticProvidableCompositionLocal2)).typography.titleMedium, 0L, 0L, FontWeight.Medium, new FontStyle(1), FontKt.NewsreaderFamily, null, 0L, 0L, null, null, 16777171), gapComposer4, 0, 0, 131066);
                        str3 = str5;
                        GapComposer gapComposer6 = gapComposer4;
                        gapComposer6.end(true);
                        gapComposer6.end(false);
                        gapComposer2 = gapComposer6;
                    }
                    gapComposer2.end(z);
                    companion2 = companion;
                    f = 1.0f;
                    r0 = z;
                    gapComposer3 = gapComposer2;
                }
                Modifier modifierGlassCard = GlassComponentsKt.glassCard(SizeKt.fillMaxWidth(companion2, f), GlassComponentsKt.m1480glassShapeixp7dh8(22.0f, 12.0f, gapComposer3), gapComposer3);
                ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, gapComposer3, r0);
                int iHashCode3 = Long.hashCode(gapComposer3.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer3.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer3, modifierGlassCard);
                gapComposer3.startReusableNode();
                if (gapComposer3.inserting) {
                    gapComposer3.createNode(textKt$$ExternalSyntheticLambda3);
                } else {
                    gapComposer3.useNode();
                }
                Stack.m390setimpl(gapComposer3, columnMeasurePolicy3, updater$$ExternalSyntheticLambda04);
                Stack.m390setimpl(gapComposer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer3, updater$$ExternalSyntheticLambda0, gapComposer3);
                Stack.m390setimpl(gapComposer3, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda03);
                gapComposer3.startReplaceGroup(1845415959);
                int i6 = r0;
                for (Object obj : list) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt__IterablesKt.throwIndexOverflow();
                        throw null;
                    }
                    Material3SettingsItem material3SettingsItem = (Material3SettingsItem) obj;
                    if (i6 > 0) {
                        gapComposer3.startReplaceGroup(-1228813054);
                        if (zIsGlassStyle) {
                            gapComposer3.startReplaceGroup(-1228779326);
                            DialogKt.m1467EditorialDivideriJQMabo(OffsetKt.m139paddingqDBjuR0$default(companion2, material3SettingsItem.icon == null ? 16.0f : 60.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 14), 0L, gapComposer3, 0, 2);
                            gapComposer3.end(r0);
                        } else {
                            gapComposer3.startReplaceGroup(-1228564713);
                            DialogKt.m1467EditorialDivideriJQMabo(null, 0L, gapComposer3, 0, 3);
                            gapComposer3.end(r0);
                        }
                        gapComposer3.end(r0);
                    } else {
                        gapComposer3.startReplaceGroup(-1228483431);
                        gapComposer3.end(r0);
                    }
                    Material3SettingsItemRow(material3SettingsItem, i6, gapComposer3, 8);
                    i6 = i7;
                }
                Fragment$5$$ExternalSyntheticOutline0.m(gapComposer3, (boolean) r0, true, true);
                str2 = str3;
                modifier3 = modifier4;
                gapComposer = gapComposer3;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new BoxWithConstraintsKt$$ExternalSyntheticLambda1(str2, list, modifier3, i, i2);
                return;
            }
            return;
        }
        i3 |= 3072;
        modifier2 = modifier;
        if (gapComposer4.shouldExecute(i3 & 1, (i3 & 1043) == 1042)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean, int] */
    public static final void Material3SettingsItemRow(final Material3SettingsItem material3SettingsItem, int i, Composer composer, int i2) {
        Material3SettingsItem material3SettingsItem2;
        Modifier.Companion companion;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0;
        TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3;
        ColorScheme colorScheme;
        int i3;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02;
        ColorScheme colorScheme2;
        float f;
        long jColor;
        long jColor2;
        boolean z;
        float f2;
        Function2 function2;
        ?? r10;
        Modifier modifierM151size3ABfNKs;
        final long jColor3;
        boolean z2;
        float f3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1886797487);
        int i4 = i2 | (gapComposer.changedInstance(material3SettingsItem) ? 4 : 2) | (gapComposer.changed(i) ? 32 : 16);
        if (gapComposer.shouldExecute(i4 & 1, (i4 & 19) != 18)) {
            boolean zIsGlassStyle = UiStyleKt.isGlassStyle(gapComposer);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            ColorScheme colorScheme3 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme;
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            Modifier modifierPressScale = DialogKt.pressScale(SizeKt.fillMaxWidth(companion2, 1.0f), 0.99f);
            boolean z3 = material3SettingsItem.enabled;
            Function2 function22 = material3SettingsItem.trailingContent;
            Function0 function0 = material3SettingsItem.onClick;
            boolean z4 = z3 && function0 != null;
            boolean z5 = (i4 & 14) == 4 || gapComposer.changedInstance(material3SettingsItem);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (z5 || objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new ImageLoader$Builder$$ExternalSyntheticLambda1((byte) 10, material3SettingsItem);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM136paddingVpY3zN4 = OffsetKt.m136paddingVpY3zN4(ImageKt.m46clickableoSLSa3U$default(modifierPressScale, z4, null, (Function0) objRememberedValue, 14), 16.0f, zIsGlassStyle ? 11.0f : 14.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Start, Alignment.Companion.CenterVertically, gapComposer, 48);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM136paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z6 = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = LayoutNode.Constructor;
            if (z6) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda32);
            } else {
                gapComposer.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer, rowMeasurePolicy, updater$$ExternalSyntheticLambda03);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda04);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda05);
            Stack.m389reconcileimpl(gapComposer);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda06 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda06);
            if (material3SettingsItem.icon != null) {
                gapComposer.startReplaceGroup(1801692386);
                int i5 = i % 3;
                long jColor4 = i5 != 0 ? i5 != 1 ? colorScheme3.tertiary : colorScheme3.secondary : colorScheme3.primary;
                if (zIsGlassStyle) {
                    Modifier modifierClip = ClipKt.clip(SizeKt.m151size3ABfNKs(companion2, 30.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                    if (!z3) {
                        jColor4 = ColorKt.Color(Color.m485getRedimpl(jColor4), Color.m484getGreenimpl(jColor4), Color.m482getBlueimpl(jColor4), 0.4f, Color.m483getColorSpaceimpl(jColor4));
                    }
                    modifierM151size3ABfNKs = ImageKt.m39backgroundbw27NRU(modifierClip, jColor4, ColorKt.RectangleShape);
                } else {
                    modifierM151size3ABfNKs = SizeKt.m151size3ABfNKs(companion2, 24.0f);
                }
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM151size3ABfNKs);
                gapComposer.startReusableNode();
                if (gapComposer.inserting) {
                    gapComposer.createNode(textKt$$ExternalSyntheticLambda32);
                } else {
                    gapComposer.useNode();
                }
                Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda03);
                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda04);
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda05, gapComposer);
                Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda06);
                if (zIsGlassStyle) {
                    jColor3 = -4294967296L;
                } else if (z3) {
                    jColor3 = material3SettingsItem.isHighlighted ? colorScheme3.primary : colorScheme3.onSurfaceVariant;
                } else {
                    long j = colorScheme3.onSurface;
                    jColor3 = ColorKt.Color(Color.m485getRedimpl(j), Color.m484getGreenimpl(j), Color.m482getBlueimpl(j), 0.38f, Color.m483getColorSpaceimpl(j));
                }
                final float f4 = zIsGlassStyle ? 18.0f : 22.0f;
                if (material3SettingsItem.showBadge) {
                    gapComposer.startReplaceGroup(-141836280);
                    CardKt.BadgedBox(Expect_jvmKt.rememberComposableLambda(2136454848, new ListItemKt$$ExternalSyntheticLambda17((byte) 7, (Object) colorScheme3), gapComposer), null, Expect_jvmKt.rememberComposableLambda(-841746690, new Function3() { // from class: com.metrolist.music.ui.component.Material3SettingsGroupKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Composer composer2 = (Composer) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((BoxScope) obj).getClass();
                            GapComposer gapComposer2 = (GapComposer) composer2;
                            if (gapComposer2.shouldExecute(iIntValue & 1, (iIntValue & 17) != 16)) {
                                IconKt.m290Iconww6aTOc(material3SettingsItem.icon, (String) null, SizeKt.m151size3ABfNKs(Modifier.Companion.$$INSTANCE, f4), jColor3, gapComposer2, 56, 0);
                            } else {
                                gapComposer2.skipToGroupEnd();
                            }
                            return Unit.INSTANCE;
                        }
                    }, gapComposer), gapComposer, 390);
                    z2 = 0;
                    gapComposer.end(false);
                    companion = companion2;
                    updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda04;
                    textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                    colorScheme = colorScheme3;
                    f3 = 16.0f;
                    updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda06;
                } else {
                    z2 = 0;
                    gapComposer.startReplaceGroup(-141562116);
                    colorScheme = colorScheme3;
                    companion = companion2;
                    updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda04;
                    f3 = 16.0f;
                    updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda06;
                    textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                    IconKt.m290Iconww6aTOc(material3SettingsItem.icon, (String) null, SizeKt.m151size3ABfNKs(companion2, f4), jColor3, gapComposer, 56, 0);
                    gapComposer.end(false);
                }
                gapComposer.end(true);
                OffsetKt.Spacer(gapComposer, SizeKt.m155width3ABfNKs(companion, zIsGlassStyle ? 14.0f : f3));
                gapComposer.end(z2);
                i3 = z2;
            } else {
                companion = companion2;
                updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda04;
                textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                colorScheme = colorScheme3;
                i3 = 0;
                updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda06;
                gapComposer.startReplaceGroup(1803088719);
                gapComposer.end(false);
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer, i3);
            int iHashCode3 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer, layoutWeightElement);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, columnMeasurePolicy, updater$$ExternalSyntheticLambda03);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda0);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer, updater$$ExternalSyntheticLambda05, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda02);
            TextStyle textStyle = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.titleMedium;
            if (z3) {
                colorScheme2 = colorScheme;
                f = 0.38f;
                jColor = colorScheme2.onSurface;
            } else {
                colorScheme2 = colorScheme;
                long j2 = colorScheme2.onSurface;
                f = 0.38f;
                jColor = ColorKt.Color(Color.m485getRedimpl(j2), Color.m484getGreenimpl(j2), Color.m482getBlueimpl(j2), 0.38f, Color.m483getColorSpaceimpl(j2));
            }
            byte b = 9;
            material3SettingsItem2 = material3SettingsItem;
            TextKt.ProvideTextStyle(TextStyle.m750copyp1EtxEg$default(textStyle, jColor, 0L, null, null, null, null, 0L, 0L, null, null, 16777214), Expect_jvmKt.rememberComposableLambda(-1143495174, new MainActivity$$ExternalSyntheticLambda0(b, material3SettingsItem2), gapComposer), gapComposer, 48);
            Function2 function23 = material3SettingsItem2.description;
            if (function23 == null) {
                gapComposer.startReplaceGroup(-1492024228);
                z = false;
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(-1492024227);
                OffsetKt.Spacer(gapComposer, SizeKt.m145height3ABfNKs(companion, 2.0f));
                TextStyle textStyle2 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.bodyMedium;
                if (z3) {
                    jColor2 = colorScheme2.onSurfaceVariant;
                } else {
                    long j3 = colorScheme2.onSurface;
                    jColor2 = ColorKt.Color(Color.m485getRedimpl(j3), Color.m484getGreenimpl(j3), Color.m482getBlueimpl(j3), f, Color.m483getColorSpaceimpl(j3));
                }
                TextKt.ProvideTextStyle(TextStyle.m750copyp1EtxEg$default(textStyle2, jColor2, 0L, null, null, null, null, 0L, 0L, null, null, 16777214), Expect_jvmKt.rememberComposableLambda(-1695041952, new StringValuesKt$$ExternalSyntheticLambda0(function23, (byte) 8), gapComposer), gapComposer, 48);
                z = false;
                gapComposer.end(false);
            }
            gapComposer.end(true);
            if (function22 == null) {
                gapComposer.startReplaceGroup(1803805996);
                gapComposer.end(z);
                function2 = function22;
                f2 = 8.0f;
                r10 = z;
            } else {
                gapComposer.startReplaceGroup(1803805997);
                f2 = 8.0f;
                OffsetKt.Spacer(gapComposer, SizeKt.m155width3ABfNKs(companion, 8.0f));
                function2 = function22;
                TextKt.ProvideTextStyle(TextStyle.m750copyp1EtxEg$default(((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.bodyMedium, colorScheme2.onSurfaceVariant, 0L, null, null, null, null, 0L, 0L, null, null, 16777214), Expect_jvmKt.rememberComposableLambda(-1471389334, new StringValuesKt$$ExternalSyntheticLambda0(function2, b), gapComposer), gapComposer, 48);
                r10 = 0;
                gapComposer.end(false);
            }
            if (function2 == null && function0 != null && z3) {
                gapComposer.startReplaceGroup(1804117144);
                OffsetKt.Spacer(gapComposer, SizeKt.m155width3ABfNKs(companion, f2));
                Painter painterPainterResource = IntMath.painterResource(R.drawable.navigate_next, r10, gapComposer);
                long j4 = colorScheme2.onSurfaceVariant;
                IconKt.m290Iconww6aTOc(painterPainterResource, (String) null, SizeKt.m151size3ABfNKs(companion, zIsGlassStyle ? 20.0f : 18.0f), ColorKt.Color(Color.m485getRedimpl(j4), Color.m484getGreenimpl(j4), Color.m482getBlueimpl(j4), zIsGlassStyle ? 0.6f : 0.8f, Color.m483getColorSpaceimpl(j4)), gapComposer, 56, 0);
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(1804477519);
                gapComposer.end(r10);
            }
            gapComposer.end(true);
        } else {
            material3SettingsItem2 = material3SettingsItem;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ItemsKt$$ExternalSyntheticLambda34(material3SettingsItem2, i, i2);
        }
    }

    public static final void MediaMetadataListItem(MediaMetadata mediaMetadata, Modifier modifier, Function3 function3, Composer composer, int i) {
        Function3 function32;
        Modifier modifier2;
        Modifier modifierDrawBehind;
        TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1000389278);
        int i2 = i | (gapComposer.changed(mediaMetadata) ? 4 : 2) | 28080;
        if (gapComposer.shouldExecute(i2 & 1, (74899 & i2) != 74898)) {
            Map map = (Map) gapComposer.consume(MainActivityKt.LocalArtistNameAliases);
            String str = mediaMetadata.title;
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1976892454, new AlbumMenuKt$$ExternalSyntheticLambda11(mediaMetadata, map, (byte) 11), gapComposer);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            long j = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.outlineVariant;
            long jColor = ColorKt.Color(Color.m485getRedimpl(j), Color.m484getGreenimpl(j), Color.m482getBlueimpl(j), 0.35f, Color.m483getColorSpaceimpl(j));
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            gapComposer.startReplaceGroup(980878578);
            gapComposer.startReplaceGroup(342807021);
            gapComposer.end(false);
            gapComposer.startReplaceGroup(343091420);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierPressScale = DialogKt.pressScale(companion, 0.985f);
            SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
            Modifier modifierM1473hairlineBottomiJQMabo = DialogKt.m1473hairlineBottomiJQMabo(SizeKt.m145height3ABfNKs(modifierPressScale, 64.0f), gapComposer, 0);
            if (UiStyleKt.isGlassStyle(gapComposer)) {
                gapComposer.startReplaceGroup(343275033);
                boolean zChanged = gapComposer.changed(jColor);
                Object objRememberedValue = gapComposer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                    objRememberedValue = new ItemsKt$ListItem$2$1(jColor);
                    gapComposer.updateRememberedValue(objRememberedValue);
                }
                modifierDrawBehind = ClipKt.drawBehind(companion, (Function1) objRememberedValue);
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(343633486);
                gapComposer.end(false);
                modifierDrawBehind = companion;
            }
            Modifier modifierThen = modifierM1473hairlineBottomiJQMabo.then(modifierDrawBehind);
            gapComposer.end(false);
            gapComposer.end(false);
            Modifier modifierM137paddingVpY3zN4$default = OffsetKt.m137paddingVpY3zN4$default(modifierThen, 14.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2);
            Arrangement$End$1 arrangement$End$1 = OffsetKt.Start;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, gapComposer, 48);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM137paddingVpY3zN4$default);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = LayoutNode.Constructor;
            if (z) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda32);
            } else {
                gapComposer.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda03);
            Stack.m389reconcileimpl(gapComposer);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
            Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(companion, 6.0f);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM135padding3ABfNKs);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda32);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
            ItemThumbnail(mediaMetadata.thumbnailUrl, false, false, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(10.0f), SizeKt.m151size3ABfNKs(companion, 48.0f), null, false, CropImageView.DEFAULT_ASPECT_RATIO, 0, gapComposer, 1769904, 384);
            gapComposer.startReplaceGroup(813683088);
            gapComposer.end(false);
            gapComposer.end(true);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier modifierM137paddingVpY3zN4$default2 = OffsetKt.m137paddingVpY3zN4$default(rowScopeInstance.weight(companion, 1.0f, true), 6.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer, 0);
            int iHashCode3 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM137paddingVpY3zN4$default2);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda04);
            TextStyle textStyle = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.titleMedium;
            gapComposer.startReplaceGroup(-1898635093);
            long j2 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurface;
            gapComposer.end(false);
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda33 = textKt$$ExternalSyntheticLambda3;
            TextKt.m352TextNvy7gAk(str, null, ((Color) SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j2, ArcSplineKt.tween$default(200, 0, null, 6), "listItemTitleColor", gapComposer, 432, 8).getValue()).value, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, textStyle, gapComposer, 0, 24960, 110586);
            gapComposer = gapComposer;
            gapComposer.startReplaceGroup(1272118042);
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, gapComposer, 48);
            int iHashCode4 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier4 = ZIndexModifierKt.materializeModifier(gapComposer, companion);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda33);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, rowMeasurePolicy2, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode4, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier4, updater$$ExternalSyntheticLambda04);
            composableLambdaImplRememberComposableLambda.invoke((Object) rowScopeInstance, (Object) gapComposer, (Object) 54);
            Fragment$5$$ExternalSyntheticOutline0.m(gapComposer, true, false, true);
            function32 = function3;
            function32.invoke(rowScopeInstance, gapComposer, 54);
            gapComposer.end(true);
            modifier2 = companion;
        } else {
            function32 = function3;
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda9((byte) 18, i, mediaMetadata, modifier2, function32);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void NavigationTitle(final String str, Modifier modifier, String str2, Function2 function2, Function0 function0, Function0 function02, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        String str3;
        int i4;
        int i5;
        Function2 function22;
        int i6;
        Function0 function03;
        int i7;
        int i8;
        Function0 function04;
        int i9;
        final Modifier modifier3;
        final String str4;
        final Function2 function23;
        final Function0 function05;
        final Function0 function06;
        GapComposer gapComposer;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        ?? r2;
        Modifier.Companion companion;
        boolean z;
        float f;
        GapComposer gapComposer2;
        long jColor;
        Function0 function07;
        GapComposer gapComposer3;
        str.getClass();
        GapComposer gapComposer4 = (GapComposer) composer;
        gapComposer4.startRestartGroup(-384887588);
        int i10 = (gapComposer4.changed(str) ? 4 : 2) | i;
        int i11 = i2 & 2;
        if (i11 != 0) {
            i10 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i10 |= gapComposer4.changed(modifier2) ? 32 : 16;
            }
            i3 = i2 & 4;
            if (i3 == 0) {
                i4 = i10 | 384;
                str3 = str2;
            } else {
                str3 = str2;
                i4 = i10 | (gapComposer4.changed(str3) ? 256 : 128);
            }
            i5 = i2 & 8;
            if (i5 != 0) {
                if ((i & 3072) == 0) {
                    function22 = function2;
                    i4 |= gapComposer4.changedInstance(function22) ? 2048 : 1024;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    i7 = i4 | 24576;
                    function03 = function0;
                } else {
                    function03 = function0;
                    i7 = i4 | (gapComposer4.changedInstance(function03) ? 16384 : 8192);
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i9 = i7 | 196608;
                    function04 = function02;
                } else {
                    function04 = function02;
                    i9 = i7 | (gapComposer4.changedInstance(function04) ? 131072 : 65536);
                }
                if (gapComposer4.shouldExecute(i9 & 1, (74899 & i9) != 74898)) {
                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                    if (i11 != 0) {
                        modifier2 = companion2;
                    }
                    if (i3 != 0) {
                        str3 = null;
                    }
                    Function2 function24 = i5 != 0 ? null : function22;
                    Function0 function08 = i6 != 0 ? null : function03;
                    Function0 function09 = i8 != 0 ? null : function04;
                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                    Arrangement$SpacedAligned arrangement$SpacedAligned = new Arrangement$SpacedAligned(12.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(modifier2, 1.0f);
                    WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                    Modifier modifierWindowInsetsPadding = OffsetKt.windowInsetsPadding(modifierFillMaxWidth, new LimitInsets(OffsetKt.current(gapComposer4).systemBars, 15));
                    boolean z2 = function08 != null;
                    boolean z3 = (57344 & i9) == 16384;
                    Object objRememberedValue = gapComposer4.rememberedValue();
                    if (z3 || objRememberedValue == Composer.Companion.Empty) {
                        objRememberedValue = new Handshake$$ExternalSyntheticLambda0(function08, (byte) 13);
                        gapComposer4.updateRememberedValue(objRememberedValue);
                    }
                    Modifier modifierM136paddingVpY3zN4 = OffsetKt.m136paddingVpY3zN4(ImageKt.m46clickableoSLSa3U$default(modifierWindowInsetsPadding, z2, null, (Function0) objRememberedValue, 14), 12.0f, 12.0f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$SpacedAligned, vertical, gapComposer4, 54);
                    int iHashCode = Long.hashCode(gapComposer4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer4, modifierM136paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    gapComposer4.startReusableNode();
                    boolean z4 = gapComposer4.inserting;
                    TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
                    if (z4) {
                        gapComposer4.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer4.useNode();
                    }
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Stack.m390setimpl(gapComposer4, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Stack.m390setimpl(gapComposer4, numValueOf, updater$$ExternalSyntheticLambda03);
                    Stack.m389reconcileimpl(gapComposer4);
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
                    Stack.m390setimpl(gapComposer4, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
                    if (function24 == null) {
                        gapComposer4.startReplaceGroup(-1340575391);
                        gapComposer4.end(false);
                    } else {
                        gapComposer4.startReplaceGroup(-597433696);
                        function24.invoke(gapComposer4, Integer.valueOf((i9 >> 9) & 14));
                        gapComposer4.end(false);
                    }
                    FlowRowOverflow flowRowOverflow = OffsetKt.Center;
                    int i12 = i9;
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(flowRowOverflow, Alignment.Companion.Start, gapComposer4, 6);
                    int iHashCode2 = Long.hashCode(gapComposer4.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer4.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer4, layoutWeightElement);
                    gapComposer4.startReusableNode();
                    Modifier modifier4 = modifier2;
                    if (gapComposer4.inserting) {
                        gapComposer4.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer4.useNode();
                    }
                    Stack.m390setimpl(gapComposer4, columnMeasurePolicy, updater$$ExternalSyntheticLambda0);
                    Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer4, updater$$ExternalSyntheticLambda03, gapComposer4);
                    Stack.m390setimpl(gapComposer4, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                    if (str3 == null) {
                        gapComposer4.startReplaceGroup(1719113166);
                        r2 = 0;
                        gapComposer4.end(false);
                        companion = companion2;
                        f = 12.0f;
                        z = true;
                        gapComposer2 = gapComposer4;
                    } else {
                        r2 = 0;
                        gapComposer4.startReplaceGroup(1719113167);
                        String upperCase = str3.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                        TextStyle textStyle = ((MaterialTheme$Values) gapComposer4.consume(staticProvidableCompositionLocal)).typography.labelSmall;
                        long j = ((MaterialTheme$Values) gapComposer4.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant;
                        companion = companion2;
                        z = true;
                        f = 12.0f;
                        TextKt.m352TextNvy7gAk(upperCase, null, j, 0L, null, null, null, 0L, null, 0L, 2, false, 0, 0, textStyle, gapComposer4, 0, 384, 126970);
                        GapComposer gapComposer5 = gapComposer4;
                        gapComposer5.end(false);
                        gapComposer2 = gapComposer5;
                    }
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = MaterialThemeKt._localMaterialTheme;
                    GapComposer gapComposer6 = gapComposer2;
                    TextKt.m352TextNvy7gAk(str, null, ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal2)).colorScheme.onSurface, 0L, null, FontWeight.Medium, null, 0L, null, 0L, 2, false, 1, 0, ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal2)).typography.titleLarge, gapComposer6, (i12 & 14) | 1572864, 24960, 110522);
                    GapComposer gapComposer7 = gapComposer6;
                    gapComposer7.end(z);
                    if (function09 == null) {
                        gapComposer7.startReplaceGroup(-1339743847);
                        gapComposer7.end(r2);
                        function07 = function09;
                        gapComposer3 = gapComposer7;
                    } else {
                        gapComposer7.startReplaceGroup(-1339743846);
                        RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_4 = UiStyleKt.isGlassStyle(gapComposer7) ? RoundedCornerShapeKt.CircleShape : RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(f);
                        long j2 = ((MaterialTheme$Values) gapComposer7.consume(staticProvidableCompositionLocal2)).colorScheme.primary;
                        BorderStroke borderStrokeM38BorderStrokecXLIe8U = ImageKt.m38BorderStrokecXLIe8U(ColorKt.Color(Color.m485getRedimpl(j2), Color.m484getGreenimpl(j2), Color.m482getBlueimpl(j2), UiStyleKt.isGlassStyle(gapComposer7) ? 0.6f : 0.5f, Color.m483getColorSpaceimpl(j2)), 1.0f);
                        PaddingValuesImpl paddingValuesImpl = ButtonDefaults.ContentPadding;
                        long j3 = ((MaterialTheme$Values) gapComposer7.consume(staticProvidableCompositionLocal2)).colorScheme.primary;
                        if (UiStyleKt.isGlassStyle(gapComposer7)) {
                            gapComposer7.startReplaceGroup(225241697);
                            long j4 = ((MaterialTheme$Values) gapComposer7.consume(staticProvidableCompositionLocal2)).colorScheme.primary;
                            jColor = ColorKt.Color(Color.m485getRedimpl(j4), Color.m484getGreenimpl(j4), Color.m482getBlueimpl(j4), 0.18f, Color.m483getColorSpaceimpl(j4));
                            gapComposer7.end(r2);
                        } else {
                            gapComposer7.startReplaceGroup(225242681);
                            gapComposer7.end(r2);
                            jColor = 0;
                        }
                        long j5 = jColor;
                        Rgb rgb = ColorSpaces.Unspecified;
                        ButtonColors buttonColorsM246copyjRlVdoo = ButtonDefaults.getDefaultOutlinedButtonColors$material3(((MaterialTheme$Values) gapComposer7.consume(staticProvidableCompositionLocal2)).colorScheme).m246copyjRlVdoo(j5, j3, ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb), ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb));
                        float f2 = f;
                        Function0 function010 = function09;
                        CardKt.OutlinedButton(function010, SizeKt.m145height3ABfNKs(companion, UiStyleKt.isGlassStyle(gapComposer7) ? 28.0f : 24.0f), false, roundedCornerShapeM185RoundedCornerShape0680j_4, buttonColorsM246copyjRlVdoo, borderStrokeM38BorderStrokecXLIe8U, new PaddingValuesImpl(f2, 2.0f, f2, 2.0f), DialogKt.f33lambda$908072932, gapComposer7, 817889280, 292);
                        function07 = function010;
                        GapComposer gapComposer8 = gapComposer7;
                        gapComposer8.end(r2);
                        gapComposer3 = gapComposer8;
                    }
                    if (function08 != null) {
                        gapComposer3.startReplaceGroup(-1338768586);
                        IconKt.m290Iconww6aTOc(IntMath.painterResource(R.drawable.arrow_forward, r2, gapComposer3), (String) null, (Modifier) null, ((MaterialTheme$Values) gapComposer3.consume(staticProvidableCompositionLocal2)).colorScheme.primary, gapComposer3, 56, 4);
                        gapComposer3.end(r2);
                    } else {
                        gapComposer3.startReplaceGroup(-1338564854);
                        gapComposer3.end(r2);
                    }
                    gapComposer3.end(z);
                    str4 = str3;
                    function05 = function08;
                    modifier3 = modifier4;
                    function06 = function07;
                    function23 = function24;
                    gapComposer = gapComposer3;
                } else {
                    gapComposer4.skipToGroupEnd();
                    modifier3 = modifier2;
                    str4 = str3;
                    function23 = function22;
                    function05 = function03;
                    function06 = function04;
                    gapComposer = gapComposer4;
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.NavigationTitleKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            MenuKt.NavigationTitle(str, modifier3, str4, function23, function05, function06, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i4 |= 3072;
            function22 = function2;
            i6 = i2 & 16;
            if (i6 != 0) {
            }
            i8 = i2 & 32;
            if (i8 != 0) {
            }
            if (gapComposer4.shouldExecute(i9 & 1, (74899 & i9) != 74898)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i3 = i2 & 4;
        if (i3 == 0) {
        }
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        function22 = function2;
        i6 = i2 & 16;
        if (i6 != 0) {
        }
        i8 = i2 & 32;
        if (i8 != 0) {
        }
        if (gapComposer4.shouldExecute(i9 & 1, (74899 & i9) != 74898)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    /* renamed from: NewActionButton-WMdw5o4, reason: not valid java name */
    public static final void m1487NewActionButtonWMdw5o4(Function2 function2, String str, ComposableLambdaImpl composableLambdaImpl, Modifier modifier, long j, long j2, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1543484837);
        int i2 = i | (gapComposer.changedInstance(function2) ? 4 : 2) | (gapComposer.changed(str) ? 32 : 16) | (gapComposer.changedInstance(composableLambdaImpl) ? 256 : 128) | (gapComposer.changed(modifier) ? 2048 : 1024) | (gapComposer.changed(true) ? 16384 : 8192) | (gapComposer.changed(j) ? 131072 : 65536) | (gapComposer.changed(j2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (gapComposer.shouldExecute(i2 & 1, (599187 & i2) != 599186)) {
            gapComposer.startDefaults();
            if ((i & 1) != 0 && !gapComposer.getDefaultsInvalid()) {
                gapComposer.skipToGroupEnd();
            }
            gapComposer.endDefaults();
            AnimateAsState animateAsStateM17animateColorAsStateeuL9pac = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j, ArcSplineKt.tween$default(200, 0, null, 6), "background", gapComposer, 432, 8);
            AnimateAsState animateAsStateM17animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j2, ArcSplineKt.tween$default(200, 0, null, 6), "content", gapComposer, 432, 8);
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                gapComposer.startReplaceGroup(37729593);
                composableLambdaImpl.invoke(gapComposer, Integer.valueOf((i2 >> 6) & 14));
                Object objRememberedValue2 = gapComposer.rememberedValue();
                if (objRememberedValue2 == neverEqualPolicy) {
                    objRememberedValue2 = new NewMenuComponentsKt$NewActionButton$1$1(mutableState, null, (byte) 0);
                    gapComposer.updateRememberedValue(objRememberedValue2);
                }
                Stack.LaunchedEffect(gapComposer, Unit.INSTANCE, (Function2) objRememberedValue2);
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(37825693);
                gapComposer.end(false);
            }
            Modifier modifierGlass = GlassComponentsKt.glass(DialogKt.pressScale(modifier, 0.95f), GlassComponentsKt.m1480glassShapeixp7dh8(14.0f, 12.0f, gapComposer), false, gapComposer, 0, 2);
            boolean zIsGlassStyle = UiStyleKt.isGlassStyle(gapComposer);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierThen = modifierGlass.then(zIsGlassStyle ? companion : ImageKt.m39backgroundbw27NRU(companion, ((Color) animateAsStateM17animateColorAsStateeuL9pac.getValue()).value, ColorKt.RectangleShape));
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = new MainActivity$$ExternalSyntheticLambda29(mutableState, (byte) 17);
                gapComposer.updateRememberedValue(objRememberedValue3);
            }
            Modifier modifierM46clickableoSLSa3U$default = ImageKt.m46clickableoSLSa3U$default(modifierThen, true, null, (Function0) objRememberedValue3, 14);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM46clickableoSLSa3U$default);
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
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda03);
            Stack.m389reconcileimpl(gapComposer);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
            Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(SizeKt.fillMaxWidth(companion, 1.0f), 12.0f);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Center, Alignment.Companion.CenterHorizontally, gapComposer, 54);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM135padding3ABfNKs);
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
            Modifier modifierM151size3ABfNKs = SizeKt.m151size3ABfNKs(companion, 28.0f);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode3 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM151size3ABfNKs);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy2, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda04);
            function2.invoke(gapComposer, Integer.valueOf(i2 & 14));
            gapComposer.end(true);
            OffsetKt.Spacer(gapComposer, SizeKt.m145height3ABfNKs(companion, 6.0f));
            TextKt.m352TextNvy7gAk(str, null, ((Color) animateAsStateM17animateColorAsStateeuL9pac2.getValue()).value, 0L, null, null, null, 0L, new TextAlign(3), 0L, 2, false, 2, 0, ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).typography.labelMedium, gapComposer, (i2 >> 3) & 14, 24960, 109562);
            gapComposer = gapComposer;
            gapComposer.end(true);
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new SnackbarKt$$ExternalSyntheticLambda7(function2, str, composableLambdaImpl, modifier, j, j2, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void NewActionGrid(final List list, final Modifier modifier, int i, Composer composer, final int i2, final int i3) {
        final int i4;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        boolean z;
        boolean z2;
        list.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-2052789819);
        int i5 = (gapComposer.changed(list) ? 4 : 2) | i2;
        int i6 = i3 & 4;
        if (i6 == 0) {
            if ((i2 & 384) == 0) {
                i4 = i;
                i5 |= gapComposer.changed(i4) ? 256 : 128;
            }
            boolean z3 = true;
            if (gapComposer.shouldExecute(i5 & 1, (i5 & 147) == 146)) {
                gapComposer.skipToGroupEnd();
            } else {
                int i7 = i6 != 0 ? 3 : i4;
                ArrayList arrayListChunked = CollectionsKt.chunked(i7, list);
                byte b = 5;
                float f = 12.0f;
                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement$SpacedAligned(12.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5)), Alignment.Companion.Start, gapComposer, 6);
                int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifier);
                ComposeUiNode.Companion.getClass();
                gapComposer.startReusableNode();
                boolean z4 = gapComposer.inserting;
                TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
                if (z4) {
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
                gapComposer.startReplaceGroup(-1827049163);
                int size = arrayListChunked.size();
                int i8 = 0;
                while (i8 < size) {
                    int i9 = i8 + 1;
                    List list2 = (List) arrayListChunked.get(i8);
                    int i10 = i7;
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(new Arrangement$SpacedAligned(f, z3, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0(b)), Alignment.Companion.Top, gapComposer, 6);
                    int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, Modifier.Companion.$$INSTANCE);
                    ComposeUiNode.Companion.getClass();
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Stack.m390setimpl(gapComposer, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
                    Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode2), updater$$ExternalSyntheticLambda03);
                    Stack.m389reconcileimpl(gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                    gapComposer.startReplaceGroup(3542256);
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        NewAction newAction = (NewAction) it.next();
                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05 = updater$$ExternalSyntheticLambda04;
                        Function2 function2 = newAction.icon;
                        long j = newAction.contentColor;
                        Iterator it2 = it;
                        long j2 = newAction.backgroundColor;
                        ArrayList arrayList = arrayListChunked;
                        String str = newAction.text;
                        ComposableLambdaImpl composableLambdaImpl = newAction.onClick;
                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda02;
                        if (1.0f <= 0.0d) {
                            InlineClassHelperKt.throwIllegalArgumentException("invalid weight; must be greater than zero");
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                        Rgb rgb = ColorSpaces.Unspecified;
                        if (ULong.m1869equalsimpl0(j2, ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb))) {
                            z = false;
                            gapComposer.startReplaceGroup(1612470883);
                            j2 = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainer;
                        } else {
                            gapComposer.startReplaceGroup(1612378999);
                            z = false;
                        }
                        gapComposer.end(z);
                        if (ULong.m1869equalsimpl0(j, ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rgb))) {
                            z2 = false;
                            gapComposer.startReplaceGroup(1612838698);
                            j = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.onSurface;
                        } else {
                            gapComposer.startReplaceGroup(1612749914);
                            z2 = false;
                        }
                        gapComposer.end(z2);
                        TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = textKt$$ExternalSyntheticLambda3;
                        m1487NewActionButtonWMdw5o4(function2, str, composableLambdaImpl, layoutWeightElement, j2, j, gapComposer, 0);
                        size = size;
                        updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda03;
                        updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda0;
                        textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                        updater$$ExternalSyntheticLambda04 = updater$$ExternalSyntheticLambda05;
                        it = it2;
                        arrayListChunked = arrayList;
                        updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda06;
                    }
                    ArrayList arrayList2 = arrayListChunked;
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda07 = updater$$ExternalSyntheticLambda02;
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda08 = updater$$ExternalSyntheticLambda04;
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda09 = updater$$ExternalSyntheticLambda0;
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda010 = updater$$ExternalSyntheticLambda03;
                    int i11 = size;
                    TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda33 = textKt$$ExternalSyntheticLambda3;
                    gapComposer.end(false);
                    gapComposer.startReplaceGroup(3576541);
                    int size2 = i10 - list2.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        if (1.0f <= 0.0d) {
                            InlineClassHelperKt.throwIllegalArgumentException("invalid weight; must be greater than zero");
                        }
                        OffsetKt.Spacer(gapComposer, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                    }
                    gapComposer.end(false);
                    gapComposer.end(true);
                    size = i11;
                    updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda010;
                    updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda09;
                    textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda33;
                    z3 = true;
                    i8 = i9;
                    i7 = i10;
                    b = 5;
                    updater$$ExternalSyntheticLambda04 = updater$$ExternalSyntheticLambda08;
                    arrayListChunked = arrayList2;
                    updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda07;
                    f = 12.0f;
                }
                gapComposer.end(false);
                gapComposer.end(z3);
                i4 = i7;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.NewMenuComponentsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        MenuKt.NewActionGrid(list, modifier, i4, (Composer) obj, Stack.updateChangedFlags(i2 | 1), i3);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i5 |= 384;
        i4 = i;
        boolean z32 = true;
        if (gapComposer.shouldExecute(i5 & 1, (i5 & 147) == 146)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    public static final void OverlayEditButton(Function0 function0, BiasAlignment biasAlignment, Composer composer, int i) {
        BiasAlignment biasAlignment2 = Alignment.Companion.Center;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(291869348);
        int i2 = (gapComposer.changedInstance(function0) ? 256 : 128) | i;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 1171) != 1170)) {
            gapComposer.startReplaceGroup(2066113231);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierClip = ClipKt.clip(SizeKt.m151size3ABfNKs(boxScopeInstance.align(companion, biasAlignment).then(biasAlignment.equals(Alignment.Companion.BottomEnd) ? OffsetKt.m135padding3ABfNKs(companion, 8.0f) : companion), 36.0f), RoundedCornerShapeKt.CircleShape);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            Modifier modifierM46clickableoSLSa3U$default = ImageKt.m46clickableoSLSa3U$default(ImageKt.m39backgroundbw27NRU(modifierClip, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primary, ColorKt.RectangleShape), false, null, function0, 15);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment2, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM46clickableoSLSa3U$default);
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
            IconKt.m290Iconww6aTOc(IntMath.painterResource(R.drawable.edit, 0, gapComposer), (String) null, SizeKt.m151size3ABfNKs(companion, 20.0f), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onPrimary, gapComposer, 440, 0);
            gapComposer.end(true);
            gapComposer.end(false);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda1(function0, biasAlignment, i, (byte) 11);
        }
    }

    public static final void OverlayPlayButton(BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1267715371);
        int i2 = i & 1;
        byte b = 0;
        if (!gapComposer.shouldExecute(i2, i2 != 0)) {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ItemsKt$$ExternalSyntheticLambda34(boxWithConstraintsScopeImpl, i, b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* renamed from: PlayerSliderTrack--jt2gSs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1488PlayerSliderTrackjt2gSs(final SliderState sliderState, Modifier modifier, final SliderColors sliderColors, float f, Composer composer, final int i, final int i2) {
        int i3;
        float f2;
        final Modifier modifier2;
        final float f3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        final float f4;
        Modifier modifier3;
        Modifier modifier4;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(644914661);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? gapComposer.changed(sliderState) : gapComposer.changedInstance(sliderState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i3 | 48;
        if ((i & 384) == 0) {
            i4 |= gapComposer.changed(sliderColors) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                f2 = f;
                i4 |= gapComposer.changed(f2) ? 2048 : 1024;
            }
            if (gapComposer.shouldExecute(i4 & 1, (i4 & 1171) == 1170)) {
                gapComposer.skipToGroupEnd();
                modifier2 = modifier;
                f3 = f2;
            } else {
                gapComposer.startDefaults();
                if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    f4 = i5 != 0 ? 3.0f : f2;
                    modifier3 = companion;
                } else {
                    gapComposer.skipToGroupEnd();
                    modifier3 = modifier;
                    f4 = f2;
                }
                gapComposer.endDefaults();
                final long j = sliderColors.inactiveTrackColor;
                final long j2 = sliderColors.activeTrackColor;
                boolean z = true;
                final long j3 = sliderColors.inactiveTickColor;
                final long j4 = sliderColors.activeTickColor;
                final ClosedFloatRange closedFloatRange = sliderState.trackRange;
                Modifier modifierM145height3ABfNKs = SizeKt.m145height3ABfNKs(SizeKt.fillMaxWidth(modifier3, 1.0f), f4);
                Modifier modifier5 = modifier3;
                boolean zChanged = ((i4 & 14) == 4 || ((i4 & 8) != 0 && gapComposer.changedInstance(sliderState))) | gapComposer.changed(closedFloatRange) | gapComposer.changed(j) | gapComposer.changed(j2) | gapComposer.changed(j3) | gapComposer.changed(j4);
                if ((i4 & 7168) != 2048) {
                    z = false;
                }
                boolean z2 = zChanged | z;
                Object objRememberedValue = gapComposer.rememberedValue();
                if (z2 || objRememberedValue == Composer.Companion.Empty) {
                    modifier4 = modifier5;
                    Function1 function1 = new Function1() { // from class: com.metrolist.music.ui.component.PlayerSliderKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            float[] fArr;
                            PlayerSliderKt$$ExternalSyntheticLambda0 playerSliderKt$$ExternalSyntheticLambda0 = this;
                            DrawScope drawScope = (DrawScope) obj;
                            drawScope.getClass();
                            SliderState sliderState2 = sliderState;
                            int i6 = sliderState2.steps;
                            if (i6 == 0) {
                                fArr = new float[0];
                            } else {
                                int i7 = i6 + 2;
                                float[] fArr2 = new float[i7];
                                for (int i8 = 0; i8 < i7; i8++) {
                                    fArr2[i8] = i8 / (i6 + 1);
                                }
                                fArr = fArr2;
                            }
                            ClosedFloatRange closedFloatRange2 = closedFloatRange;
                            float f5 = closedFloatRange2._start;
                            float f6 = closedFloatRange2._endInclusive;
                            float fCoerceIn = UuidKt.coerceIn(sliderState2.valueState$delegate.getFloatValue(), closedFloatRange2._start, f6);
                            float f7 = f6 - f5;
                            float fCoerceIn2 = UuidKt.coerceIn(f7 == CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : (fCoerceIn - f5) / f7, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                            boolean z3 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
                            long jFloatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo555getCenterF1C5BW0() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) << 32);
                            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo555getCenterF1C5BW0() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() >> 32))) << 32);
                            boolean z4 = z3;
                            long j5 = z3 ? jFloatToRawIntBits2 : jFloatToRawIntBits;
                            long j6 = z4 ? jFloatToRawIntBits : jFloatToRawIntBits2;
                            float fMo81toPx0680j_4 = drawScope.mo81toPx0680j_4(2.0f);
                            float fMo81toPx0680j_42 = drawScope.mo81toPx0680j_4(f4);
                            drawScope.mo535drawLineNGM6Ib0(j, j5, j6, fMo81toPx0680j_42, (496 & 16) != 0 ? 0 : 1, 3);
                            int i9 = (int) (j5 >> 32);
                            int i10 = (int) (j6 >> 32);
                            float[] fArr3 = fArr;
                            long j7 = j6;
                            long j8 = j5;
                            drawScope.mo535drawLineNGM6Ib0(j2, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo555getCenterF1C5BW0() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(((Float.intBitsToFloat(i10) - Float.intBitsToFloat(i9)) * CropImageView.DEFAULT_ASPECT_RATIO) + Float.intBitsToFloat(i9)) << 32), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo555getCenterF1C5BW0() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(((Float.intBitsToFloat(i10) - Float.intBitsToFloat(i9)) * fCoerceIn2) + Float.intBitsToFloat(i9)) << 32), fMo81toPx0680j_42, (496 & 16) != 0 ? 0 : 1, 3);
                            int length = fArr3.length;
                            int i11 = 0;
                            while (i11 < length) {
                                float f8 = fArr3[i11];
                                long j9 = (f8 > fCoerceIn2 || f8 < CropImageView.DEFAULT_ASPECT_RATIO) ? j3 : j4;
                                long jFloatToRawIntBits3 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo555getCenterF1C5BW0() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (coil3.size.SizeKt.m867lerpWko1d7g(j8, j7, f8) >> 32))) << 32);
                                drawScope = drawScope;
                                DrawScope.m543drawCircleVaOC9Bg$default(drawScope, j9, fMo81toPx0680j_4 / 2.0f, jFloatToRawIntBits3, null, 0, 120);
                                i11++;
                                length = length;
                                playerSliderKt$$ExternalSyntheticLambda0 = this;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    gapComposer.updateRememberedValue(function1);
                    objRememberedValue = function1;
                } else {
                    modifier4 = modifier5;
                }
                ImageKt.Canvas(0, gapComposer, modifierM145height3ABfNKs, (Function1) objRememberedValue);
                f3 = f4;
                modifier2 = modifier4;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.PlayerSliderKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        MenuKt.m1488PlayerSliderTrackjt2gSs(sliderState, modifier2, sliderColors, f3, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 3072;
        f2 = f;
        if (gapComposer.shouldExecute(i4 & 1, (i4 & 1171) == 1170)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: PlayingIndicator-c5303Zs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1489PlayingIndicatorc5303Zs(final long j, Modifier modifier, int i, float f, float f2, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        float f3;
        float f4;
        final int i5;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        int i6;
        Object objRememberedValue;
        NeverEqualPolicy neverEqualPolicy;
        List<Animatable> list;
        boolean zChangedInstance;
        Object objRememberedValue2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1911301381);
        int i7 = (gapComposer.changed(j) ? 4 : 2) | i2;
        int i8 = i3 & 4;
        if (i8 == 0) {
            if ((i2 & 384) == 0) {
                i4 = i;
                i7 |= gapComposer.changed(i4) ? 256 : 128;
            }
            byte b = 0;
            if (gapComposer.shouldExecute(i7 & 1, (i7 & 9363) == 9362)) {
                modifier2 = modifier;
                f3 = f;
                f4 = f2;
                gapComposer.skipToGroupEnd();
                i5 = i4;
            } else {
                gapComposer.startDefaults();
                if ((i2 & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                    if (i8 != 0) {
                        i6 = 3;
                    }
                    gapComposer.endDefaults();
                    objRememberedValue = gapComposer.rememberedValue();
                    neverEqualPolicy = Composer.Companion.Empty;
                    Object obj = objRememberedValue;
                    if (objRememberedValue == neverEqualPolicy) {
                        ArrayList arrayList = new ArrayList(i6);
                        for (int i9 = 0; i9 < i6; i9++) {
                            arrayList.add(ArcSplineKt.Animatable$default(0.1f));
                        }
                        gapComposer.updateRememberedValue(arrayList);
                        obj = arrayList;
                    }
                    list = (List) obj;
                    zChangedInstance = gapComposer.changedInstance(list);
                    objRememberedValue2 = gapComposer.rememberedValue();
                    if (!zChangedInstance || objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = new PlayingIndicatorKt$PlayingIndicator$1$1(list, null, b);
                        gapComposer.updateRememberedValue(objRememberedValue2);
                    }
                    Stack.LaunchedEffect(gapComposer, Unit.INSTANCE, (Function2) objRememberedValue2);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(new Arrangement$SpacedAligned(6.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5)), Alignment.Companion.Bottom, gapComposer, 54);
                    int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                    modifier2 = modifier;
                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifier2);
                    ComposeUiNode.Companion.getClass();
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.useNode();
                    } else {
                        gapComposer.createNode(LayoutNode.Constructor);
                    }
                    Stack.m390setimpl(gapComposer, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Stack.m389reconcileimpl(gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    gapComposer.startReplaceGroup(-992318284);
                    for (Animatable animatable : list) {
                        Modifier modifierM155width3ABfNKs = SizeKt.m155width3ABfNKs(SizeKt.FillWholeMaxHeight, f);
                        boolean zChangedInstance2 = ((i7 & 14) == 4) | gapComposer.changedInstance(animatable);
                        Object objRememberedValue3 = gapComposer.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue3 == neverEqualPolicy) {
                            objRememberedValue3 = new BlurEffectKt$$ExternalSyntheticLambda0(j, animatable, f2);
                            gapComposer.updateRememberedValue(objRememberedValue3);
                        }
                        ImageKt.Canvas(0, gapComposer, modifierM155width3ABfNKs, (Function1) objRememberedValue3);
                    }
                    f3 = f;
                    f4 = f2;
                    gapComposer.end(false);
                    gapComposer.end(true);
                    i5 = i6;
                } else {
                    gapComposer.skipToGroupEnd();
                }
                i6 = i4;
                gapComposer.endDefaults();
                objRememberedValue = gapComposer.rememberedValue();
                neverEqualPolicy = Composer.Companion.Empty;
                Object obj2 = objRememberedValue;
                if (objRememberedValue == neverEqualPolicy) {
                }
                list = (List) obj2;
                zChangedInstance = gapComposer.changedInstance(list);
                objRememberedValue2 = gapComposer.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue2 = new PlayingIndicatorKt$PlayingIndicator$1$1(list, null, b);
                    gapComposer.updateRememberedValue(objRememberedValue2);
                    Stack.LaunchedEffect(gapComposer, Unit.INSTANCE, (Function2) objRememberedValue2);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(new Arrangement$SpacedAligned(6.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5)), Alignment.Companion.Bottom, gapComposer, 54);
                    int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                    modifier2 = modifier;
                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifier2);
                    ComposeUiNode.Companion.getClass();
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                    }
                    Stack.m390setimpl(gapComposer, rowMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Stack.m389reconcileimpl(gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                    gapComposer.startReplaceGroup(-992318284);
                    while (r6.hasNext()) {
                    }
                    f3 = f;
                    f4 = f2;
                    gapComposer.end(false);
                    gapComposer.end(true);
                    i5 = i6;
                }
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                final float f5 = f3;
                final float f6 = f4;
                final Modifier modifier3 = modifier2;
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.PlayingIndicatorKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        MenuKt.m1489PlayingIndicatorc5303Zs(j, modifier3, i5, f5, f6, (Composer) obj3, Stack.updateChangedFlags(i2 | 1), i3);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i7 |= 384;
        i4 = i;
        byte b2 = 0;
        if (gapComposer.shouldExecute(i7 & 1, (i7 & 9363) == 9362)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PlaylistGridItem(final Playlist playlist, final Modifier modifier, boolean z, Function3 function3, boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z3;
        int i4;
        int i5;
        boolean z4;
        final boolean z5;
        final boolean z6;
        final Function3 function32;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        playlist.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(2078221702);
        if ((i & 6) == 0) {
            i3 = (gapComposer.changed(playlist) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= gapComposer.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                z3 = z;
                i3 |= gapComposer.changed(z3) ? 256 : 128;
            }
            i4 = i3 | 3072;
            i5 = i2 & 16;
            if (i5 != 0) {
                if ((i & 24576) == 0) {
                    z4 = z2;
                    i4 |= gapComposer.changed(z4) ? 16384 : 8192;
                }
                byte b = 0;
                byte b2 = 1;
                if (gapComposer.shouldExecute(i4 & 1, (i4 & 9363) != 9362)) {
                    if (i6 != 0) {
                        z3 = false;
                    }
                    ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(1240025264, new ItemsKt$$ExternalSyntheticLambda38(playlist, b2), gapComposer);
                    boolean z7 = i5 != 0 ? false : z4;
                    GridItem(modifier2, Expect_jvmKt.rememberComposableLambda(-170660129, new ItemsKt$$ExternalSyntheticLambda63(playlist, b), gapComposer), Expect_jvmKt.rememberComposableLambda(-832249602, new ItemsKt$$ExternalSyntheticLambda39(z3, playlist), gapComposer), composableLambdaImplRememberComposableLambda, Expect_jvmKt.rememberComposableLambda(-238394021, new SliderKt$$ExternalSyntheticLambda1((Object) playlist, z3, (byte) 3), gapComposer), CropImageView.DEFAULT_ASPECT_RATIO, z7, gapComposer, ((i4 >> 3) & 14) | 25008 | (i4 & 7168) | ((i4 << 6) & 3670016), 32);
                    z6 = z3;
                    function32 = composableLambdaImplRememberComposableLambda;
                    z5 = z7;
                } else {
                    gapComposer.skipToGroupEnd();
                    z5 = z4;
                    z6 = z3;
                    function32 = function3;
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda66
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            MenuKt.PlaylistGridItem(playlist, modifier, z6, function32, z5, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i4 = i3 | 27648;
            z4 = z2;
            byte b3 = 0;
            byte b22 = 1;
            if (gapComposer.shouldExecute(i4 & 1, (i4 & 9363) != 9362)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        z3 = z;
        i4 = i3 | 3072;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        z4 = z2;
        byte b32 = 0;
        byte b222 = 1;
        if (gapComposer.shouldExecute(i4 & 1, (i4 & 9363) != 9362)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PlaylistListItem(final Playlist playlist, Modifier modifier, boolean z, Function3 function3, Function3 function32, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        Function3 function33;
        final Function3 function34;
        final boolean z3;
        final Function3 function35;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        String strPluralStringResource;
        playlist.getClass();
        int i7 = playlist.songCount;
        PlaylistEntity playlistEntity = playlist.playlist;
        Integer num = playlistEntity.remoteSongCount;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(2123967106);
        if ((i & 6) == 0) {
            i3 = (gapComposer.changed(playlist) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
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
                    z2 = z;
                    i3 |= gapComposer.changed(z2) ? 256 : 128;
                }
                i5 = i3 | 3072;
                i6 = i2 & 16;
                if (i6 == 0) {
                    if ((i & 24576) == 0) {
                        function33 = function32;
                        i5 |= gapComposer.changedInstance(function33) ? 16384 : 8192;
                    }
                    byte b = 0;
                    if (gapComposer.shouldExecute(i5 & 1, (i5 & 9363) == 9362)) {
                        gapComposer.skipToGroupEnd();
                        function34 = function33;
                        z3 = z2;
                        function35 = function3;
                    } else {
                        if (i8 != 0) {
                            modifier2 = Modifier.Companion.$$INSTANCE;
                        }
                        boolean z4 = i4 != 0 ? false : z2;
                        ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1727668564, new ItemsKt$$ExternalSyntheticLambda38(playlist, b), gapComposer);
                        if (i6 != 0) {
                            function33 = DialogKt.lambda$1713319177;
                        }
                        Function3 function36 = function33;
                        String str = playlistEntity.name;
                        if (z4) {
                            gapComposer.startReplaceGroup(1647212750);
                            gapComposer.end(false);
                            strPluralStringResource = "";
                        } else {
                            gapComposer.startReplaceGroup(1647250074);
                            if (i7 != 0 || num == null) {
                                gapComposer.startReplaceGroup(1647522812);
                                strPluralStringResource = MathKt.pluralStringResource(R.plurals.n_song, i7, new Object[]{Integer.valueOf(i7)}, gapComposer);
                                gapComposer.end(false);
                            } else {
                                gapComposer.startReplaceGroup(1647325342);
                                strPluralStringResource = MathKt.pluralStringResource(R.plurals.n_song, num.intValue(), new Object[]{num}, gapComposer);
                                gapComposer.end(false);
                            }
                            gapComposer.end(false);
                        }
                        ListItem(modifier2, str, strPluralStringResource, composableLambdaImplRememberComposableLambda, Expect_jvmKt.rememberComposableLambda(1978258656, new ItemsKt$$ExternalSyntheticLambda39(playlist, z4, b), gapComposer), function36, null, false, gapComposer, ((i5 >> 3) & 14) | 24576 | (i5 & 7168) | (458752 & (i5 << 3)), 192);
                        z3 = z4;
                        function35 = composableLambdaImplRememberComposableLambda;
                        function34 = function36;
                    }
                    final Modifier modifier3 = modifier2;
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda40
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                MenuKt.PlaylistListItem(playlist, modifier3, z3, function35, function34, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                                return Unit.INSTANCE;
                            }
                        };
                        return;
                    }
                    return;
                }
                i5 = i3 | 27648;
                function33 = function32;
                byte b2 = 0;
                if (gapComposer.shouldExecute(i5 & 1, (i5 & 9363) == 9362)) {
                }
                final Modifier modifier32 = modifier2;
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            z2 = z;
            i5 = i3 | 3072;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            function33 = function32;
            byte b22 = 0;
            if (gapComposer.shouldExecute(i5 & 1, (i5 & 9363) == 9362)) {
            }
            final Modifier modifier322 = modifier2;
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = z;
        i5 = i3 | 3072;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        function33 = function32;
        byte b222 = 0;
        if (gapComposer.shouldExecute(i5 & 1, (i5 & 9363) == 9362)) {
        }
        final Modifier modifier3222 = modifier2;
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* renamed from: PlaylistThumbnail-EUb7tLY, reason: not valid java name */
    public static final void m1490PlaylistThumbnailEUb7tLY(final List list, final float f, ComposableLambdaImpl composableLambdaImpl, RoundedCornerShape roundedCornerShape, Composer composer, final int i) {
        final ComposableLambdaImpl composableLambdaImpl2;
        final RoundedCornerShape roundedCornerShape2 = roundedCornerShape;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1312661961);
        int i2 = i | (gapComposer.changed(list) ? 4 : 2) | (gapComposer.changed(f) ? 32 : 16) | (gapComposer.changed(roundedCornerShape2) ? 2048 : 1024);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 1171) != 1170)) {
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = UtilsKt.rememberPreference(PreferenceKeysKt.CropAlbumArtKey, Boolean.FALSE, gapComposer, 48);
            int size = list.size();
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetModifier;
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetMeasurePolicy;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (size != 0) {
                CachePolicy cachePolicy = CachePolicy.ENABLED;
                ContentScale$Companion$Fit$1 contentScale$Companion$Fit$1 = ContentScale.Companion.Fit;
                ContentScale$Companion$Fit$1 contentScale$Companion$Fit$12 = ContentScale.Companion.Crop;
                if (size != 1) {
                    gapComposer.startReplaceGroup(1252286121);
                    Modifier modifierClip = ClipKt.clip(SizeKt.m151size3ABfNKs(companion, f), roundedCornerShape2);
                    BiasAlignment biasAlignment = Alignment.Companion.TopStart;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                    int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierClip);
                    ComposeUiNode.Companion.getClass();
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                        gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        gapComposer.useNode();
                    }
                    Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda04);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda03);
                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode, gapComposer, updater$$ExternalSyntheticLambda02, gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda0);
                    gapComposer.startReplaceGroup(-979368005);
                    List listListOf = CollectionsKt__IterablesKt.listOf((Object[]) new Alignment[]{biasAlignment, Alignment.Companion.TopEnd, Alignment.Companion.BottomStart, Alignment.Companion.BottomEnd});
                    int size2 = listListOf.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        Alignment alignment = (Alignment) listListOf.get(i3);
                        ImageRequest.Builder builder = new ImageRequest.Builder((Context) gapComposer.consume(AndroidCompositionLocals_androidKt.LocalContext));
                        String str = (String) CollectionsKt.getOrNull(i3, list);
                        builder.data = str != null ? YouTubeUtilsKt.resize(str, Integer.valueOf((int) (f * 1.5d)), null) : null;
                        builder.memoryCachePolicy = cachePolicy;
                        builder.diskCachePolicy = cachePolicy;
                        builder.networkCachePolicy = cachePolicy;
                        AsyncImageKt.m851AsyncImagex1rPTaM(builder.build(), SizeKt.m151size3ABfNKs(BoxScopeInstance.INSTANCE.align(companion, alignment), (f / 2.0f) + CropImageView.DEFAULT_ASPECT_RATIO), IntMath.painterResource(R.drawable.queue_music, 0, gapComposer), IntMath.painterResource(R.drawable.queue_music, 0, gapComposer), ((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue()).booleanValue() ? contentScale$Companion$Fit$12 : contentScale$Companion$Fit$1, gapComposer, 0);
                    }
                    Fragment$5$$ExternalSyntheticOutline0.m(gapComposer, false, true, false);
                    composableLambdaImpl2 = composableLambdaImpl;
                    roundedCornerShape2 = roundedCornerShape;
                } else {
                    gapComposer.startReplaceGroup(165319897);
                    ImageRequest.Builder builder2 = new ImageRequest.Builder((Context) gapComposer.consume(AndroidCompositionLocals_androidKt.LocalContext));
                    builder2.data = YouTubeUtilsKt.resize((String) list.get(0), Integer.valueOf((int) (3.0f * f)), null);
                    builder2.memoryCachePolicy = cachePolicy;
                    builder2.diskCachePolicy = cachePolicy;
                    builder2.networkCachePolicy = cachePolicy;
                    ImageRequest imageRequestBuild = builder2.build();
                    roundedCornerShape2 = roundedCornerShape;
                    AsyncImageKt.m851AsyncImagex1rPTaM(imageRequestBuild, ClipKt.clip(SizeKt.m151size3ABfNKs(companion, f), roundedCornerShape2), IntMath.painterResource(R.drawable.queue_music, 0, gapComposer), IntMath.painterResource(R.drawable.queue_music, 0, gapComposer), ((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue()).booleanValue() ? contentScale$Companion$Fit$12 : contentScale$Companion$Fit$1, gapComposer, 0);
                    gapComposer.end(false);
                    composableLambdaImpl2 = composableLambdaImpl;
                }
            } else {
                gapComposer.startReplaceGroup(165028869);
                BiasAlignment biasAlignment2 = Alignment.Companion.Center;
                Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(ClipKt.clip(SizeKt.m151size3ABfNKs(companion, f), roundedCornerShape2), ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainer, ColorKt.RectangleShape);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment2, false);
                int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM39backgroundbw27NRU);
                ComposeUiNode.Companion.getClass();
                gapComposer.startReusableNode();
                if (gapComposer.inserting) {
                    gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                } else {
                    gapComposer.useNode();
                }
                Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy2, updater$$ExternalSyntheticLambda04);
                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda03);
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda02, gapComposer);
                Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda0);
                composableLambdaImpl2 = composableLambdaImpl;
                composableLambdaImpl2.invoke((Object) gapComposer, (Object) 6);
                gapComposer.end(true);
                gapComposer.end(false);
            }
        } else {
            composableLambdaImpl2 = composableLambdaImpl;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(list, f, composableLambdaImpl2, roundedCornerShape2, i) { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda79
                public final /* synthetic */ List f$0;
                public final /* synthetic */ float f$1;
                public final /* synthetic */ ComposableLambdaImpl f$2;
                public final /* synthetic */ RoundedCornerShape f$3;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(385);
                    MenuKt.m1490PlaylistThumbnailEUb7tLY(this.f$0, this.f$1, this.f$2, this.f$3, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void RandomizeGridItem(int i, Composer composer, Modifier modifier, Function0 function0, boolean z) {
        Modifier modifier2;
        AnimateAsState animateAsState;
        Modifier modifierM42borderxT4_qwU;
        StaticProvidableCompositionLocal staticProvidableCompositionLocal;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0;
        function0.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1110525757);
        int i2 = i | (gapComposer.changed(z) ? 4 : 2) | (gapComposer.changedInstance(function0) ? 32 : 16) | 384;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            AnimateAsState animateAsStateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(z ? 0.0f : 1.0f, ArcSplineKt.tween$default(600, 0, null, 6), "dotOffset", gapComposer, 3120, 20);
            AnimateAsState animateAsStateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(z ? 1.0f : 0.0f, ArcSplineKt.tween$default(400, 0, null, 6), "loadingAlpha", gapComposer, 3120, 20);
            modifier2 = Modifier.Companion.$$INSTANCE;
            Modifier modifierThen = modifier2.then(new AspectRatioElement(1.0f));
            boolean zIsGlassStyle = UiStyleKt.isGlassStyle(gapComposer);
            RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$1 = ColorKt.RectangleShape;
            if (zIsGlassStyle) {
                gapComposer.startReplaceGroup(-459473688);
                modifierM42borderxT4_qwU = GlassComponentsKt.glassCard(modifier2, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(18.0f), gapComposer);
                gapComposer.end(false);
                animateAsState = animateAsStateAnimateFloatAsState;
            } else {
                gapComposer.startReplaceGroup(-459367699);
                SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
                Modifier modifierClip = ClipKt.clip(modifier2, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(10.0f));
                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = MaterialThemeKt._localMaterialTheme;
                animateAsState = animateAsStateAnimateFloatAsState;
                modifierM42borderxT4_qwU = ImageKt.m42borderxT4_qwU(ImageKt.m39backgroundbw27NRU(modifierClip, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal2)).colorScheme.surfaceContainer, rectangleShapeKt$RectangleShape$1), 1.0f, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal2)).colorScheme.outlineVariant, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(10.0f));
                gapComposer.end(false);
            }
            Modifier modifierM46clickableoSLSa3U$default = ImageKt.m46clickableoSLSa3U$default(modifierThen.then(modifierM42borderxT4_qwU), false, null, function0, 15);
            BiasAlignment biasAlignment = Alignment.Companion.Center;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM46clickableoSLSa3U$default);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z2 = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z2) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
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
            StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = MaterialThemeKt._localMaterialTheme;
            long j = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal3)).colorScheme.primary;
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier modifierAlign = boxScopeInstance.align(modifier2, biasAlignment);
            AnimateAsState animateAsState2 = animateAsState;
            boolean zChanged = gapComposer.changed(animateAsState2);
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (zChanged || objRememberedValue == neverEqualPolicy) {
                staticProvidableCompositionLocal = staticProvidableCompositionLocal3;
                objRememberedValue = new AppBarKt$$ExternalSyntheticLambda3(animateAsState2, (byte) 5);
                gapComposer.updateRememberedValue(objRememberedValue);
            } else {
                staticProvidableCompositionLocal = staticProvidableCompositionLocal3;
            }
            Modifier modifierM151size3ABfNKs = SizeKt.m151size3ABfNKs(OffsetKt.offset(modifierAlign, (Function1) objRememberedValue), 14.0f);
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
            BoxKt.Box(ImageKt.m39backgroundbw27NRU(ClipKt.clip(modifierM151size3ABfNKs, roundedCornerShape), j, rectangleShapeKt$RectangleShape$1), gapComposer, 0);
            Modifier modifierAlign2 = boxScopeInstance.align(modifier2, biasAlignment);
            boolean zChanged2 = gapComposer.changed(animateAsState2);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda04;
                objRememberedValue2 = new AppBarKt$$ExternalSyntheticLambda3(animateAsState2, (byte) 6);
                gapComposer.updateRememberedValue(objRememberedValue2);
            } else {
                updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda04;
            }
            BoxKt.Box(ImageKt.m39backgroundbw27NRU(ClipKt.clip(SizeKt.m151size3ABfNKs(OffsetKt.offset(modifierAlign2, (Function1) objRememberedValue2), 14.0f), roundedCornerShape), j, rectangleShapeKt$RectangleShape$1), gapComposer, 0);
            BoxKt.Box(ImageKt.m39backgroundbw27NRU(ClipKt.clip(SizeKt.m151size3ABfNKs(boxScopeInstance.align(modifier2, biasAlignment), 14.0f), roundedCornerShape), j, rectangleShapeKt$RectangleShape$1), gapComposer, 0);
            Modifier modifierAlign3 = boxScopeInstance.align(modifier2, biasAlignment);
            boolean zChanged3 = gapComposer.changed(animateAsState2);
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = new AppBarKt$$ExternalSyntheticLambda3(animateAsState2, (byte) 7);
                gapComposer.updateRememberedValue(objRememberedValue3);
            }
            BoxKt.Box(ImageKt.m39backgroundbw27NRU(ClipKt.clip(SizeKt.m151size3ABfNKs(OffsetKt.offset(modifierAlign3, (Function1) objRememberedValue3), 14.0f), roundedCornerShape), j, rectangleShapeKt$RectangleShape$1), gapComposer, 0);
            Modifier modifierAlign4 = boxScopeInstance.align(modifier2, biasAlignment);
            boolean zChanged4 = gapComposer.changed(animateAsState2);
            Object objRememberedValue4 = gapComposer.rememberedValue();
            if (zChanged4 || objRememberedValue4 == neverEqualPolicy) {
                objRememberedValue4 = new AppBarKt$$ExternalSyntheticLambda3(animateAsState2, (byte) 8);
                gapComposer.updateRememberedValue(objRememberedValue4);
            }
            BoxKt.Box(ImageKt.m39backgroundbw27NRU(ClipKt.clip(SizeKt.m151size3ABfNKs(OffsetKt.offset(modifierAlign4, (Function1) objRememberedValue4), 14.0f), roundedCornerShape), j, rectangleShapeKt$RectangleShape$1), gapComposer, 0);
            Modifier modifierAlpha = ClipKt.alpha(modifier2, ((Number) animateAsStateAnimateFloatAsState2.getValue()).floatValue());
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierAlpha);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy2, updater$$ExternalSyntheticLambda02);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda03);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda0, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda05);
            DialogKt.m1468LoadingIndicatoriJQMabo(6, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primary, gapComposer, SizeKt.m151size3ABfNKs(modifier2, 48.0f));
            gapComposer.end(true);
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new StringValuesKt$$ExternalSyntheticLambda1(i, modifier2, function0, z);
        }
    }

    /* renamed from: ResizableIconButton-FU0evQE, reason: not valid java name */
    public static final void m1491ResizableIconButtonFU0evQE(int i, Modifier modifier, long j, boolean z, Function0 function0, Composer composer, int i2) {
        boolean z2;
        boolean z3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-846966998);
        int i3 = i2 | (gapComposer.changed(i) ? 4 : 2) | (gapComposer.changed(j) ? 256 : 128) | 27648 | (gapComposer.changedInstance(function0) ? 131072 : 65536);
        if (gapComposer.shouldExecute(i3 & 1, (74899 & i3) != 74898)) {
            gapComposer.startDefaults();
            if ((i2 & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                z3 = true;
            } else {
                gapComposer.skipToGroupEnd();
                z3 = z;
            }
            gapComposer.endDefaults();
            Painter painterPainterResource = IntMath.painterResource(i, i3 & 14, gapComposer);
            BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(j, 5);
            RippleNodeFactory rippleNodeFactoryM313rippleOu1YvPQ$default = RippleKt.m313rippleOu1YvPQ$default(false, CropImageView.DEFAULT_ASPECT_RATIO, 0L, null, 254);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer);
            }
            boolean z4 = z3;
            ImageKt.Image(painterPainterResource, null, ClipKt.alpha(ImageKt.m45clickableO2vRcR0$default(modifier, (MutableInteractionSourceImpl) objRememberedValue, rippleNodeFactoryM313rippleOu1YvPQ$default, z3, null, function0, 24), z4 ? 1.0f : 0.5f), null, null, CropImageView.DEFAULT_ASPECT_RATIO, blendModeColorFilter, gapComposer, 56, 56);
            z2 = z4;
        } else {
            gapComposer.skipToGroupEnd();
            z2 = z;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ChipsRowKt$$ExternalSyntheticLambda12(i, modifier, j, z2, function0, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SongGridItem(final Song song, final Modifier modifier, boolean z, boolean z2, boolean z3, Function3 function3, final boolean z4, final boolean z5, boolean z6, Composer composer, final int i, final int i2) {
        int i3;
        boolean z7;
        int i4;
        int i5;
        final boolean z8;
        GapComposer gapComposer;
        final boolean z9;
        final Function3 function32;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        song.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1355170198);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changed(song) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer2.changed(modifier) ? 32 : 16;
        }
        int i6 = i3 | 384;
        int i7 = i2 & 8;
        if (i7 != 0) {
            i6 = i3 | 3456;
        } else {
            if ((i & 3072) == 0) {
                z7 = z2;
                i6 |= gapComposer2.changed(z7) ? 2048 : 1024;
            }
            i4 = i6 | 221184;
            if ((1572864 & i) == 0) {
                i4 |= gapComposer2.changed(z4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
            if ((12582912 & i) == 0) {
                i4 |= gapComposer2.changed(z5) ? 8388608 : 4194304;
            }
            i5 = i2 & 256;
            if (i5 != 0) {
                if ((100663296 & i) == 0) {
                    z8 = z6;
                    i4 |= gapComposer2.changed(z8) ? 67108864 : 33554432;
                }
                final boolean z10 = true;
                char c = 1;
                if (gapComposer2.shouldExecute(i4 & 1, (38347923 & i4) != 38347922)) {
                    if (i7 != 0) {
                        z7 = false;
                    }
                    ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(1799620288, new SliderKt$$ExternalSyntheticLambda1((Object) song, z7, (byte) 2), gapComposer2);
                    boolean z11 = i5 != 0 ? false : z8;
                    int i8 = ((i4 >> 3) & 14) | 25008;
                    int i9 = i4 >> 6;
                    gapComposer = gapComposer2;
                    GridItem(modifier, Expect_jvmKt.rememberComposableLambda(268095471, new StringsKt__StringsKt$$ExternalSyntheticLambda1((Object) song, z4, (byte) 5), gapComposer2), Expect_jvmKt.rememberComposableLambda(-483453682, new SongMenuKt$$ExternalSyntheticLambda48(song, c == true ? 1 : 0), gapComposer2), composableLambdaImplRememberComposableLambda, Expect_jvmKt.rememberComposableLambda(1423217259, new ItemsKt$$ExternalSyntheticLambda5(song, z4, z5, (byte) 2), gapComposer2), CropImageView.DEFAULT_ASPECT_RATIO, z11, gapComposer, i8 | (i9 & 7168) | (i9 & 3670016), 32);
                    z9 = true;
                    function32 = composableLambdaImplRememberComposableLambda;
                    z8 = z11;
                } else {
                    gapComposer = gapComposer2;
                    gapComposer.skipToGroupEnd();
                    z10 = z;
                    z9 = z3;
                    function32 = function3;
                }
                final boolean z12 = z7;
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            MenuKt.SongGridItem(song, modifier, z10, z12, z9, function32, z4, z5, z8, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i4 |= 100663296;
            z8 = z6;
            final boolean z102 = true;
            char c2 = 1;
            if (gapComposer2.shouldExecute(i4 & 1, (38347923 & i4) != 38347922)) {
            }
            final boolean z122 = z7;
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        z7 = z2;
        i4 = i6 | 221184;
        if ((1572864 & i) == 0) {
        }
        if ((12582912 & i) == 0) {
        }
        i5 = i2 & 256;
        if (i5 != 0) {
        }
        z8 = z6;
        final boolean z1022 = true;
        char c22 = 1;
        if (gapComposer2.shouldExecute(i4 & 1, (38347923 & i4) != 38347922)) {
        }
        final boolean z1222 = z7;
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SongListItem(final Song song, Modifier modifier, Integer num, boolean z, boolean z2, boolean z3, String str, Function3 function3, boolean z4, boolean z5, boolean z6, Function3 function32, Integer num2, Composer composer, final int i, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        int i5;
        int i6;
        final boolean z7;
        int i7;
        final boolean z8;
        int i8;
        String str2;
        int i9;
        int i10;
        Function3 function3RememberComposableLambda;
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
        int i21;
        int i22;
        final Integer num3;
        final boolean z9;
        final boolean z10;
        final Integer num4;
        final boolean z11;
        final boolean z12;
        final Function3 function33;
        final String str3;
        final boolean z13;
        final Function3 function34;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        song.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1274505685);
        int i23 = (gapComposer.changed(song) ? 4 : 2) | i;
        int i24 = i3 & 2;
        if (i24 != 0) {
            i4 = i23 | 48;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            i4 = i23 | (gapComposer.changed(modifier2) ? 32 : 16);
        }
        int i25 = i3 & 4;
        if (i25 != 0) {
            i5 = i4 | 384;
        } else {
            i5 = i4 | (gapComposer.changed(num) ? 256 : 128);
        }
        int i26 = i3 & 8;
        if (i26 != 0) {
            i5 |= 3072;
        } else {
            if ((i & 3072) == 0) {
                i5 |= gapComposer.changed(z) ? 2048 : 1024;
            }
            i6 = i3 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    z7 = z2;
                    i5 |= gapComposer.changed(z7) ? 16384 : 8192;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    i5 |= 196608;
                    z8 = z3;
                } else {
                    z8 = z3;
                    if ((i & 196608) == 0) {
                        i5 |= gapComposer.changed(z8) ? 131072 : 65536;
                    }
                }
                i8 = i3 & 64;
                if (i8 != 0) {
                    i9 = i5 | 1572864;
                    str2 = str;
                } else {
                    str2 = str;
                    i9 = i5 | (gapComposer.changed(str2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
                }
                i10 = i3 & 128;
                if (i10 != 0) {
                    i9 |= 12582912;
                    function3RememberComposableLambda = function3;
                } else {
                    function3RememberComposableLambda = function3;
                    if ((i & 12582912) == 0) {
                        i9 |= gapComposer.changedInstance(function3RememberComposableLambda) ? 8388608 : 4194304;
                    }
                }
                int i27 = i9 | 100663296;
                int i28 = i9;
                i11 = i3 & 512;
                if (i11 != 0) {
                    i13 = i28 | 905969664;
                    i12 = i11;
                } else {
                    i12 = i11;
                    i13 = i27 | (gapComposer.changed(z4) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE);
                }
                i14 = i3 & 1024;
                if (i14 != 0) {
                    i16 = i2 | 6;
                    i15 = i14;
                } else {
                    i15 = i14;
                    i16 = i2 | (gapComposer.changed(z5) ? 4 : 2);
                }
                i17 = i3 & 2048;
                if (i17 != 0) {
                    i16 |= 48;
                    i18 = i17;
                } else if ((i2 & 48) == 0) {
                    i18 = i17;
                    i16 |= gapComposer.changed(z6) ? 32 : 16;
                } else {
                    i18 = i17;
                }
                int i29 = i16;
                i19 = i3 & 4096;
                if (i19 != 0) {
                    i20 = i29 | 384;
                } else {
                    int i30 = i29;
                    if ((i2 & 384) == 0) {
                        i30 |= gapComposer.changedInstance(function32) ? 256 : 128;
                    }
                    i20 = i30;
                }
                i21 = i3 & 8192;
                if (i21 != 0) {
                    i22 = i20 | 3072;
                } else {
                    i22 = i20 | (gapComposer.changed(num2) ? 2048 : 1024);
                }
                if (gapComposer.shouldExecute(i13 & 1, ((i13 & 306783379) == 306783378 && (i22 & 1171) == 1170) ? false : true)) {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    if (i24 != 0) {
                        modifier2 = companion;
                    }
                    Integer num5 = i25 != 0 ? null : num;
                    final boolean z14 = i26 != 0 ? true : z;
                    if (i6 != 0) {
                        z7 = false;
                    }
                    if (i7 != 0) {
                        z8 = true;
                    }
                    if (i8 != 0) {
                        str2 = null;
                    }
                    if (i10 != 0) {
                        function3RememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1253377343, new Function3() { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Composer composer2 = (Composer) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ((RowScope) obj).getClass();
                                GapComposer gapComposer2 = (GapComposer) composer2;
                                if (gapComposer2.shouldExecute(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    boolean z15 = z14;
                                    Song song2 = song;
                                    Icon icon = Icon.INSTANCE;
                                    if (z15 && song2.song.liked) {
                                        gapComposer2.startReplaceGroup(1081294938);
                                        icon.Favorite(6, gapComposer2);
                                        gapComposer2.end(false);
                                    } else {
                                        gapComposer2.startReplaceGroup(1081332417);
                                        gapComposer2.end(false);
                                    }
                                    SongEntity songEntity = song2.song;
                                    if (songEntity.explicit) {
                                        gapComposer2.startReplaceGroup(1081366362);
                                        icon.Explicit(6, gapComposer2);
                                        gapComposer2.end(false);
                                    } else {
                                        gapComposer2.startReplaceGroup(1081403841);
                                        gapComposer2.end(false);
                                    }
                                    if (!z7 || songEntity.inLibrary == null) {
                                        gapComposer2.startReplaceGroup(1081504033);
                                        gapComposer2.end(false);
                                    } else {
                                        gapComposer2.startReplaceGroup(1081467515);
                                        icon.Library(6, gapComposer2);
                                        gapComposer2.end(false);
                                    }
                                    if (z8) {
                                        gapComposer2.startReplaceGroup(1081540830);
                                        Download download = (Download) FileSystemsKt.collectAsStateWithLifecycle(((DownloadUtil) gapComposer2.consume(MainActivityKt.LocalDownloadUtil)).getDownload(songEntity.id), null, gapComposer2, 48).getValue();
                                        icon.Download(download != null ? Integer.valueOf(download.state) : null, gapComposer2, 48);
                                        gapComposer2.end(false);
                                    } else {
                                        gapComposer2.startReplaceGroup(1081728225);
                                        gapComposer2.end(false);
                                    }
                                } else {
                                    gapComposer2.skipToGroupEnd();
                                }
                                return Unit.INSTANCE;
                            }
                        }, gapComposer);
                    }
                    boolean z15 = i12 != 0 ? false : z4;
                    boolean z16 = i15 != 0 ? false : z5;
                    boolean z17 = i18 == 0 ? z6 : true;
                    Function3 function35 = i19 != 0 ? DialogKt.lambda$1577977796 : function32;
                    Integer num6 = i21 == 0 ? num2 : null;
                    final Map map = (Map) gapComposer.consume(MainActivityKt.LocalArtistNameAliases);
                    final Integer num7 = num6;
                    final Integer num8 = num5;
                    DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = UtilsKt.rememberPreference(PreferenceKeysKt.SwipeToSongKey, Boolean.FALSE, gapComposer, 48);
                    final Function3 function36 = function3RememberComposableLambda;
                    final Modifier modifier3 = modifier2;
                    final boolean z18 = z15;
                    final String str4 = str2;
                    final boolean z19 = z16;
                    final Function3 function37 = function35;
                    ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-252981204, new Function2() { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda8
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r12v11 */
                        /* JADX WARN: Type inference failed for: r12v7 */
                        /* JADX WARN: Type inference failed for: r12v8, types: [boolean, int] */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            boolean zIsGlassStyle;
                            boolean z20;
                            Modifier modifierDrawBehind;
                            Modifier modifierThen;
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0;
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02;
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03;
                            BiasAlignment.Vertical vertical;
                            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3;
                            Function3 function38;
                            boolean z21;
                            Function3 function39;
                            ?? r12;
                            long j;
                            boolean z22;
                            long j2;
                            Composer composer2 = (Composer) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            GapComposer gapComposer2 = (GapComposer) composer2;
                            if (gapComposer2.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                Song song2 = song;
                                String str5 = song2.song.title;
                                Function3 function310 = function36;
                                String str6 = str4;
                                Map map2 = map;
                                Integer num9 = num7;
                                Function3 function3RememberComposableLambda2 = Expect_jvmKt.rememberComposableLambda(687836852, new QueueMenuKt$$ExternalSyntheticLambda9((Object) function310, (Object) str6, (Object) song2, (Object) map2, (Object) num9, (byte) 1), gapComposer2);
                                Function3 playerKt$$ExternalSyntheticLambda82 = new PlayerKt$$ExternalSyntheticLambda82(num9, song2, function37, (byte) 3);
                                long j3 = CardKt.getColorScheme(gapComposer2).outlineVariant;
                                long jColor = ColorKt.Color(Color.m485getRedimpl(j3), Color.m484getGreenimpl(j3), Color.m482getBlueimpl(j3), 0.35f, Color.m483getColorSpaceimpl(j3));
                                BiasAlignment.Vertical vertical2 = Alignment.Companion.CenterVertically;
                                gapComposer2.startReplaceGroup(980878578);
                                boolean z23 = z18;
                                if (z23) {
                                    gapComposer2.startReplaceGroup(980889576);
                                    zIsGlassStyle = UiStyleKt.isGlassStyle(gapComposer2);
                                    gapComposer2.end(false);
                                } else {
                                    gapComposer2.startReplaceGroup(342807021);
                                    gapComposer2.end(false);
                                    zIsGlassStyle = false;
                                }
                                Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                Modifier modifier4 = modifier3;
                                if (zIsGlassStyle) {
                                    gapComposer2.startReplaceGroup(342826990);
                                    Modifier modifierPressScale = DialogKt.pressScale(modifier4, 0.985f);
                                    SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
                                    Modifier modifierClip = ClipKt.clip(SizeKt.m145height3ABfNKs(modifierPressScale, 64.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(20.0f));
                                    long j4 = CardKt.getColorScheme(gapComposer2).primary;
                                    modifierThen = ImageKt.m39backgroundbw27NRU(modifierClip, ColorKt.Color(Color.m485getRedimpl(j4), Color.m484getGreenimpl(j4), Color.m482getBlueimpl(j4), 0.2f, Color.m483getColorSpaceimpl(j4)), ColorKt.RectangleShape);
                                    gapComposer2.end(false);
                                    z20 = false;
                                } else {
                                    gapComposer2.startReplaceGroup(343091420);
                                    Modifier modifierPressScale2 = DialogKt.pressScale(modifier4, 0.985f);
                                    SpringSpec springSpec2 = DimensionsKt.NavigationBarAnimationSpec;
                                    Modifier modifierM1473hairlineBottomiJQMabo = DialogKt.m1473hairlineBottomiJQMabo(SizeKt.m145height3ABfNKs(modifierPressScale2, 64.0f), gapComposer2, 0);
                                    if (UiStyleKt.isGlassStyle(gapComposer2)) {
                                        gapComposer2.startReplaceGroup(343275033);
                                        boolean zChanged = gapComposer2.changed(jColor);
                                        Object objRememberedValue = gapComposer2.rememberedValue();
                                        if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                                            objRememberedValue = new ItemsKt$ListItem$2$1(jColor);
                                            gapComposer2.updateRememberedValue(objRememberedValue);
                                        }
                                        modifierDrawBehind = ClipKt.drawBehind(companion2, (Function1) objRememberedValue);
                                        z20 = false;
                                        gapComposer2.end(false);
                                    } else {
                                        z20 = false;
                                        gapComposer2.startReplaceGroup(343633486);
                                        gapComposer2.end(false);
                                        modifierDrawBehind = companion2;
                                    }
                                    modifierThen = modifierM1473hairlineBottomiJQMabo.then(modifierDrawBehind);
                                    gapComposer2.end(z20);
                                }
                                gapComposer2.end(z20);
                                Modifier modifierM137paddingVpY3zN4$default = OffsetKt.m137paddingVpY3zN4$default(modifierThen, 14.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                                Arrangement$End$1 arrangement$End$1 = OffsetKt.Start;
                                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$1, vertical2, gapComposer2, 48);
                                int iHashCode = Long.hashCode(gapComposer2.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer2.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM137paddingVpY3zN4$default);
                                ComposeUiNode.Companion.getClass();
                                gapComposer2.startReusableNode();
                                boolean z24 = gapComposer2.inserting;
                                TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = LayoutNode.Constructor;
                                if (z24) {
                                    gapComposer2.createNode(textKt$$ExternalSyntheticLambda32);
                                } else {
                                    gapComposer2.useNode();
                                }
                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetMeasurePolicy;
                                Stack.m390setimpl(gapComposer2, rowMeasurePolicy, updater$$ExternalSyntheticLambda04);
                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda05);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda06 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                Stack.m390setimpl(gapComposer2, numValueOf, updater$$ExternalSyntheticLambda06);
                                Stack.m389reconcileimpl(gapComposer2);
                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda07 = ComposeUiNode.Companion.SetModifier;
                                Stack.m390setimpl(gapComposer2, modifierMaterializeModifier, updater$$ExternalSyntheticLambda07);
                                Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(companion2, 6.0f);
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                                int iHashCode2 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer2.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM135padding3ABfNKs);
                                gapComposer2.startReusableNode();
                                if (gapComposer2.inserting) {
                                    gapComposer2.createNode(textKt$$ExternalSyntheticLambda32);
                                } else {
                                    gapComposer2.useNode();
                                }
                                Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda04);
                                Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda05);
                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer2, updater$$ExternalSyntheticLambda06, gapComposer2);
                                Stack.m390setimpl(gapComposer2, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda07);
                                RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical2, gapComposer2, 48);
                                int iHashCode3 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer2.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer2, companion2);
                                gapComposer2.startReusableNode();
                                if (gapComposer2.inserting) {
                                    gapComposer2.createNode(textKt$$ExternalSyntheticLambda32);
                                } else {
                                    gapComposer2.useNode();
                                }
                                Stack.m390setimpl(gapComposer2, rowMeasurePolicy2, updater$$ExternalSyntheticLambda04);
                                Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda05);
                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer2, updater$$ExternalSyntheticLambda06, gapComposer2);
                                Stack.m390setimpl(gapComposer2, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda07);
                                if (num9 != null) {
                                    gapComposer2.startReplaceGroup(620501295);
                                    String strValueOf = String.valueOf(num9.intValue());
                                    TextStyle textStyle = CardKt.getTypography(gapComposer2).labelSmall;
                                    if (z23) {
                                        gapComposer2.startReplaceGroup(297117304);
                                        j2 = CardKt.getColorScheme(gapComposer2).primary;
                                        z22 = false;
                                    } else {
                                        z22 = false;
                                        gapComposer2.startReplaceGroup(297118561);
                                        j2 = CardKt.getColorScheme(gapComposer2).onSurfaceVariant;
                                    }
                                    gapComposer2.end(z22);
                                    z21 = z23;
                                    function38 = function3RememberComposableLambda2;
                                    updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda05;
                                    vertical = vertical2;
                                    updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda04;
                                    long j5 = j2;
                                    updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda06;
                                    textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                                    function39 = playerKt$$ExternalSyntheticLambda82;
                                    TextKt.m352TextNvy7gAk(strValueOf, SizeKt.m155width3ABfNKs(companion2, 22.0f), j5, 0L, null, null, null, 0L, new TextAlign(5), 0L, 0, false, 0, 0, textStyle, gapComposer2, 48, 0, 130040);
                                    gapComposer2 = gapComposer2;
                                    gapComposer2.end(false);
                                } else {
                                    updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda06;
                                    updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda04;
                                    updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda05;
                                    vertical = vertical2;
                                    textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                                    function38 = function3RememberComposableLambda2;
                                    z21 = z23;
                                    function39 = playerKt$$ExternalSyntheticLambda82;
                                    gapComposer2.startReplaceGroup(620925809);
                                    gapComposer2.end(false);
                                }
                                SongEntity songEntity = song2.song;
                                String strResize = songEntity.thumbnailUrl;
                                if (strResize == null) {
                                    strResize = null;
                                } else if (!songEntity.isDownloaded) {
                                    strResize = YouTubeUtilsKt.resize(strResize, 200, 200);
                                }
                                GapComposer gapComposer3 = gapComposer2;
                                MenuKt.ItemThumbnail(strResize, z21, z19, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(10.0f), SizeKt.m151size3ABfNKs(companion2, 48.0f), num8, false, CropImageView.DEFAULT_ASPECT_RATIO, 168, gapComposer3, 100663296, 128);
                                gapComposer3.end(true);
                                gapComposer3.startReplaceGroup(813683088);
                                gapComposer3.end(false);
                                gapComposer3.end(true);
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                Modifier modifierM137paddingVpY3zN4$default2 = OffsetKt.m137paddingVpY3zN4$default(rowScopeInstance.weight(companion2, 1.0f, true), 6.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer3, 0);
                                int iHashCode4 = Long.hashCode(gapComposer3.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = gapComposer3.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier4 = ZIndexModifierKt.materializeModifier(gapComposer3, modifierM137paddingVpY3zN4$default2);
                                gapComposer3.startReusableNode();
                                if (gapComposer3.inserting) {
                                    gapComposer3.createNode(textKt$$ExternalSyntheticLambda3);
                                } else {
                                    gapComposer3.useNode();
                                }
                                Stack.m390setimpl(gapComposer3, columnMeasurePolicy, updater$$ExternalSyntheticLambda02);
                                Stack.m390setimpl(gapComposer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, updater$$ExternalSyntheticLambda03);
                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode4, gapComposer3, updater$$ExternalSyntheticLambda0, gapComposer3);
                                Stack.m390setimpl(gapComposer3, modifierMaterializeModifier4, updater$$ExternalSyntheticLambda07);
                                TextStyle textStyle2 = CardKt.getTypography(gapComposer3).titleMedium;
                                if (z21) {
                                    gapComposer3.startReplaceGroup(-1898636343);
                                    j = CardKt.getColorScheme(gapComposer3).primary;
                                    r12 = 0;
                                } else {
                                    r12 = 0;
                                    gapComposer3.startReplaceGroup(-1898635093);
                                    j = CardKt.getColorScheme(gapComposer3).onSurface;
                                }
                                gapComposer3.end(r12);
                                TextKt.m352TextNvy7gAk(str5, null, ((Color) SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j, ArcSplineKt.tween$default(200, r12, null, 6), "listItemTitleColor", gapComposer3, 432, 8).getValue()).value, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, textStyle2, gapComposer3, 0, 24960, 110586);
                                gapComposer3.startReplaceGroup(1272118042);
                                RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, gapComposer3, 48);
                                int iHashCode5 = Long.hashCode(gapComposer3.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = gapComposer3.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier5 = ZIndexModifierKt.materializeModifier(gapComposer3, companion2);
                                gapComposer3.startReusableNode();
                                if (gapComposer3.inserting) {
                                    gapComposer3.createNode(textKt$$ExternalSyntheticLambda3);
                                } else {
                                    gapComposer3.useNode();
                                }
                                Stack.m390setimpl(gapComposer3, rowMeasurePolicy3, updater$$ExternalSyntheticLambda02);
                                Stack.m390setimpl(gapComposer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, updater$$ExternalSyntheticLambda03);
                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode5, gapComposer3, updater$$ExternalSyntheticLambda0, gapComposer3);
                                Stack.m390setimpl(gapComposer3, modifierMaterializeModifier5, updater$$ExternalSyntheticLambda07);
                                function38.invoke(rowScopeInstance, gapComposer3, 54);
                                gapComposer3.end(true);
                                gapComposer3.end(false);
                                gapComposer3.end(true);
                                function39.invoke(rowScopeInstance, gapComposer3, 6);
                                gapComposer3.end(true);
                            } else {
                                gapComposer2.skipToGroupEnd();
                            }
                            return Unit.INSTANCE;
                        }
                    }, gapComposer);
                    if (z17 && ((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue()).booleanValue()) {
                        gapComposer.startReplaceGroup(-1283542175);
                        z5 = z19;
                        SwipeToSongBox(SizeKt.fillMaxWidth(companion, 1.0f), UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(song)), Expect_jvmKt.rememberComposableLambda(-2058648755, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImplRememberComposableLambda, (byte) 0), gapComposer), gapComposer, 390);
                        gapComposer.end(false);
                    } else {
                        z5 = z19;
                        gapComposer.startReplaceGroup(-1283385346);
                        composableLambdaImplRememberComposableLambda.invoke((Object) gapComposer, (Object) 6);
                        gapComposer.end(false);
                    }
                    num3 = num8;
                    z9 = z14;
                    z12 = z8;
                    function33 = function3RememberComposableLambda;
                    num4 = num7;
                    z10 = z17;
                    z13 = z18;
                    z11 = z7;
                    str3 = str2;
                    function34 = function35;
                } else {
                    gapComposer.skipToGroupEnd();
                    num3 = num;
                    z9 = z;
                    z10 = z6;
                    num4 = num2;
                    z11 = z7;
                    z12 = z8;
                    function33 = function3RememberComposableLambda;
                    str3 = str2;
                    z13 = z4;
                    function34 = function32;
                }
                final boolean z20 = z5;
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final Modifier modifier4 = modifier2;
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                            int iUpdateChangedFlags2 = Stack.updateChangedFlags(i2);
                            MenuKt.SongListItem(song, modifier4, num3, z9, z11, z12, str3, function33, z13, z20, z10, function34, num4, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2, i3);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i5 |= 24576;
            z7 = z2;
            i7 = i3 & 32;
            if (i7 != 0) {
            }
            i8 = i3 & 64;
            if (i8 != 0) {
            }
            i10 = i3 & 128;
            if (i10 != 0) {
            }
            int i272 = i9 | 100663296;
            int i282 = i9;
            i11 = i3 & 512;
            if (i11 != 0) {
            }
            i14 = i3 & 1024;
            if (i14 != 0) {
            }
            i17 = i3 & 2048;
            if (i17 != 0) {
            }
            int i292 = i16;
            i19 = i3 & 4096;
            if (i19 != 0) {
            }
            i21 = i3 & 8192;
            if (i21 != 0) {
            }
            if (gapComposer.shouldExecute(i13 & 1, ((i13 & 306783379) == 306783378 && (i22 & 1171) == 1170) ? false : true)) {
            }
            final boolean z202 = z5;
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        i6 = i3 & 16;
        if (i6 != 0) {
        }
        z7 = z2;
        i7 = i3 & 32;
        if (i7 != 0) {
        }
        i8 = i3 & 64;
        if (i8 != 0) {
        }
        i10 = i3 & 128;
        if (i10 != 0) {
        }
        int i2722 = i9 | 100663296;
        int i2822 = i9;
        i11 = i3 & 512;
        if (i11 != 0) {
        }
        i14 = i3 & 1024;
        if (i14 != 0) {
        }
        i17 = i3 & 2048;
        if (i17 != 0) {
        }
        int i2922 = i16;
        i19 = i3 & 4096;
        if (i19 != 0) {
        }
        i21 = i3 & 8192;
        if (i21 != 0) {
        }
        if (gapComposer.shouldExecute(i13 & 1, ((i13 & 306783379) == 306783378 && (i22 & 1171) == 1170) ? false : true)) {
        }
        final boolean z2022 = z5;
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    public static final void SongSelectDropdown(String str, List list, final MutableState mutableState, Composer composer, int i) {
        GapComposer gapComposer;
        byte b;
        str.getClass();
        list.getClass();
        mutableState.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1699774346);
        int i2 = i | (gapComposer2.changed(str) ? 4 : 2) | (gapComposer2.changed(list) ? 32 : 16);
        if (gapComposer2.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            Object objRememberedValue = gapComposer2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer2.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue;
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = Stack.mutableStateOf$default("");
                gapComposer2.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue2;
            Object objRememberedValue3 = gapComposer2.rememberedValue();
            if (objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = Fragment$5$$ExternalSyntheticOutline0.m(0, gapComposer2);
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) objRememberedValue3;
            Density density = (Density) gapComposer2.consume(CompositionLocalsKt.LocalDensity);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (StringsKt.contains(((SongWithStats) obj).title, (String) mutableState3.getValue(), true)) {
                    arrayList.add(obj);
                }
            }
            final List listTake = CollectionsKt.take(arrayList, 75);
            final int size = arrayList.size() - listTake.size();
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(gapComposer2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer2, modifierFillMaxWidth);
            ComposeUiNode.Companion.getClass();
            gapComposer2.startReusableNode();
            boolean z = gapComposer2.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z) {
                gapComposer2.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer2.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer2, numValueOf, updater$$ExternalSyntheticLambda03);
            Stack.m389reconcileimpl(gapComposer2);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer2, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Start, Alignment.Companion.CenterVertically, gapComposer2, 48);
            int iHashCode2 = Long.hashCode(gapComposer2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer2, companion);
            gapComposer2.startReusableNode();
            if (gapComposer2.inserting) {
                gapComposer2.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer2.useNode();
            }
            Stack.m390setimpl(gapComposer2, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer2, updater$$ExternalSyntheticLambda03, gapComposer2);
            Stack.m390setimpl(gapComposer2, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
            String str2 = (String) mutableState3.getValue();
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            Object objRememberedValue4 = gapComposer2.rememberedValue();
            if (objRememberedValue4 == neverEqualPolicy) {
                objRememberedValue4 = new BottomSheetKt$$ExternalSyntheticLambda9(parcelableSnapshotMutableIntState, (byte) 2);
                gapComposer2.updateRememberedValue(objRememberedValue4);
            }
            Modifier modifierOnGloballyPositioned = RulerKt.onGloballyPositioned(layoutWeightElement, (Function1) objRememberedValue4);
            Object objRememberedValue5 = gapComposer2.rememberedValue();
            if (objRememberedValue5 == neverEqualPolicy) {
                b = 1;
                objRememberedValue5 = new TimePickerKt$$ExternalSyntheticLambda46(mutableState, mutableState3, mutableState2, b);
                gapComposer2.updateRememberedValue(objRememberedValue5);
            } else {
                b = 1;
            }
            ScrimKt.TextField(str2, (Function1) objRememberedValue5, modifierOnGloballyPositioned, false, null, Expect_jvmKt.rememberComposableLambda(-750451836, new MainActivity$$ExternalSyntheticLambda6(str, (byte) 16), gapComposer2), null, null, null, null, false, 0, 0, null, null, gapComposer2, 1572864, 0, 8388536);
            OffsetKt.Spacer(gapComposer2, SizeKt.m155width3ABfNKs(companion, 8.0f));
            gapComposer2.end(true);
            boolean zBooleanValue = ((Boolean) mutableState2.getValue()).booleanValue();
            Object objRememberedValue6 = gapComposer2.rememberedValue();
            if (objRememberedValue6 == neverEqualPolicy) {
                objRememberedValue6 = new AlbumMenuKt$$ExternalSyntheticLambda6(mutableState2, (byte) 3);
                gapComposer2.updateRememberedValue(objRememberedValue6);
            }
            CardKt.m256DropdownMenuIlH_yew(zBooleanValue, (Function0) objRememberedValue6, SizeKt.m155width3ABfNKs(companion, density.mo78toDpu2uoSUM(parcelableSnapshotMutableIntState.getIntValue())), 0L, null, new PopupProperties(false, 30), null, 0L, CropImageView.DEFAULT_ASPECT_RATIO, Expect_jvmKt.rememberComposableLambda(-1915543233, new Function3() { // from class: com.metrolist.music.ui.component.SongDropdownSelectKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    NeverEqualPolicy neverEqualPolicy2;
                    Composer composer2 = (Composer) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((ColumnScopeInstance) obj2).getClass();
                    byte b2 = 1;
                    GapComposer gapComposer3 = (GapComposer) composer2;
                    if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 17) != 16)) {
                        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                        Modifier modifierScroll$default = ImageKt.scroll$default(SizeKt.m147heightInVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 160.0f, 1), ImageKt.rememberScrollState(gapComposer3), true);
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer3, 0);
                        int iHashCode3 = Long.hashCode(gapComposer3.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer3.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer3, modifierScroll$default);
                        ComposeUiNode.Companion.getClass();
                        gapComposer3.startReusableNode();
                        if (gapComposer3.inserting) {
                            gapComposer3.createNode(LayoutNode.Constructor);
                        } else {
                            gapComposer3.useNode();
                        }
                        Stack.m390setimpl(gapComposer3, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        Stack.m390setimpl(gapComposer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        Stack.m390setimpl(gapComposer3, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.SetCompositeKeyHash);
                        Stack.m389reconcileimpl(gapComposer3);
                        Stack.m390setimpl(gapComposer3, modifierMaterializeModifier3, ComposeUiNode.Companion.SetModifier);
                        gapComposer3.startReplaceGroup(1049399337);
                        Iterator it = listTake.iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            neverEqualPolicy2 = Composer.Companion.Empty;
                            if (!zHasNext) {
                                break;
                            }
                            SongWithStats songWithStats = (SongWithStats) it.next();
                            ScrollState scrollStateRememberScrollState = ImageKt.rememberScrollState(gapComposer3);
                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion2, 1.0f);
                            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1352650734, new MainActivity$$ExternalSyntheticLambda1((Object) scrollStateRememberScrollState, (Object) songWithStats, (byte) 13), gapComposer3);
                            boolean zChanged = gapComposer3.changed(songWithStats);
                            MutableState mutableState4 = mutableState;
                            boolean zChanged2 = zChanged | gapComposer3.changed(mutableState4);
                            Object objRememberedValue7 = gapComposer3.rememberedValue();
                            if (zChanged2 || objRememberedValue7 == neverEqualPolicy2) {
                                SongMenuKt$$ExternalSyntheticLambda63 songMenuKt$$ExternalSyntheticLambda63 = new SongMenuKt$$ExternalSyntheticLambda63((Object) songWithStats, (Object) mutableState4, (Object) mutableState3, (Object) mutableState2, (byte) 6);
                                gapComposer3.updateRememberedValue(songMenuKt$$ExternalSyntheticLambda63);
                                objRememberedValue7 = songMenuKt$$ExternalSyntheticLambda63;
                            }
                            CardKt.DropdownMenuItem(composableLambdaImplRememberComposableLambda, (Function0) objRememberedValue7, modifierFillMaxWidth2, null, null, false, null, null, gapComposer3, 390, 504);
                        }
                        gapComposer3.end(false);
                        int i3 = size;
                        if (i3 > 0) {
                            gapComposer3.startReplaceGroup(-1826845220);
                            Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion2, 1.0f);
                            ComposableLambdaImpl composableLambdaImplRememberComposableLambda2 = Expect_jvmKt.rememberComposableLambda(182768992, new HideOnScrollFABKt$$ExternalSyntheticLambda3(b2, i3), gapComposer3);
                            Object objRememberedValue8 = gapComposer3.rememberedValue();
                            if (objRememberedValue8 == neverEqualPolicy2) {
                                objRememberedValue8 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 3);
                                gapComposer3.updateRememberedValue(objRememberedValue8);
                            }
                            CardKt.DropdownMenuItem(composableLambdaImplRememberComposableLambda2, (Function0) objRememberedValue8, modifierFillMaxWidth3, null, null, false, null, null, gapComposer3, 197046, 472);
                            gapComposer3.end(false);
                        } else {
                            gapComposer3.startReplaceGroup(-1826318995);
                            gapComposer3.end(false);
                        }
                        gapComposer3.end(true);
                    } else {
                        gapComposer3.skipToGroupEnd();
                    }
                    return Unit.INSTANCE;
                }
            }, gapComposer2), gapComposer2, 196656, 2008);
            gapComposer = gapComposer2;
            gapComposer.end(true);
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda9((byte) 19, i, str, list, mutableState);
        }
    }

    /* renamed from: SortHeader$lambda-1, reason: not valid java name */
    public static final boolean m1492SortHeader$lambda1(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    public static final void SpeedDialGridItem(YTItem yTItem, boolean z, Modifier modifier, boolean z2, boolean z3, Composer composer, int i) {
        Modifier.Companion companion;
        boolean z4;
        long j;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1875019449);
        int i2 = i | (gapComposer.changedInstance(yTItem) ? 4 : 2) | (gapComposer.changed(z) ? 32 : 16) | (gapComposer.changed(modifier) ? 256 : 128) | (gapComposer.changed(z2) ? 2048 : 1024) | (gapComposer.changed(z3) ? 16384 : 8192);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 9363) != 9362)) {
            Context context = (Context) gapComposer.consume(AndroidCompositionLocals_androidKt.LocalContext);
            boolean zChanged = gapComposer.changed(yTItem.getThumbnail());
            Object objRememberedValue = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                ImageRequest.Builder builder = new ImageRequest.Builder(context);
                String thumbnail = yTItem.getThumbnail();
                builder.data = thumbnail != null ? YouTubeUtilsKt.resize(thumbnail, 320, 320) : null;
                objRememberedValue = builder.build();
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            ImageRequest imageRequest = (ImageRequest) objRememberedValue;
            Modifier modifierThen = modifier.then(SizeKt.FillWholeMaxSize);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer, 0);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z5 = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z5) {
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
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(new LayoutWeightElement(1.0f, true), 1.0f);
            SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
            AsyncImageKt.m849AsyncImage10Xjiaw(imageRequest, Format$$ExternalSyntheticOutline0.m(18.0f, 10.0f, gapComposer, modifierFillMaxWidth), ContentScale.Companion.Crop, gapComposer, 1572912, 1976);
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            OffsetKt.Spacer(gapComposer, SizeKt.m145height3ABfNKs(companion2, 6.0f));
            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion2, 1.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Start, Alignment.Companion.CenterVertically, gapComposer, 48);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierFillMaxWidth2);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
            if (z2) {
                gapComposer.startReplaceGroup(-328517225);
                companion = companion2;
                IconKt.m290Iconww6aTOc(IntMath.painterResource(z3 ? R.drawable.pause : R.drawable.play, 0, gapComposer), (String) null, SizeKt.m151size3ABfNKs(companion2, 12.0f), ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary, gapComposer, 440, 0);
                OffsetKt.Spacer(gapComposer, SizeKt.m155width3ABfNKs(companion, 4.0f));
                gapComposer.end(false);
            } else {
                companion = companion2;
                gapComposer.startReplaceGroup(-328169343);
                gapComposer.end(false);
            }
            String title = yTItem.getTitle();
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            TextStyle textStyle = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.labelLarge;
            if (z2) {
                gapComposer.startReplaceGroup(959250952);
                j = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.primary;
                z4 = false;
            } else {
                z4 = false;
                gapComposer.startReplaceGroup(959252202);
                j = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurface;
            }
            gapComposer.end(z4);
            Modifier.Companion companion3 = companion;
            TextKt.m352TextNvy7gAk(title, new LayoutWeightElement(1.0f, true), j, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, textStyle, gapComposer, 0, 24960, 110584);
            gapComposer = gapComposer;
            if (z) {
                gapComposer.startReplaceGroup(-327750471);
                IconKt.m290Iconww6aTOc(IntMath.painterResource(R.drawable.ic_push_pin, 0, gapComposer), (String) null, SizeKt.m151size3ABfNKs(companion3, 12.0f), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant, gapComposer, 440, 0);
                gapComposer.end(false);
            } else if (yTItem instanceof SongItem) {
                gapComposer.startReplaceGroup(-327158495);
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(-327428009);
                IconKt.m290Iconww6aTOc(IntMath.painterResource(R.drawable.navigate_next, 0, gapComposer), (String) null, SizeKt.m151size3ABfNKs(companion3, 16.0f), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant, gapComposer, 440, 0);
                gapComposer.end(false);
            }
            gapComposer.end(true);
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ItemsKt$$ExternalSyntheticLambda44(yTItem, z, modifier, z2, z3, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SquigglySlider(final float f, final Function1 function1, final Modifier modifier, final boolean z, final ClosedFloatRange closedFloatRange, Function0 function0, final SliderColors sliderColors, final boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        Function0 function02;
        GapComposer gapComposer;
        final Function0 function03;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Function0 function04;
        long j;
        Object objRememberedValue;
        NeverEqualPolicy neverEqualPolicy;
        MutableState mutableState;
        Object objRememberedValue2;
        Object objRememberedValue3;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState;
        Object objRememberedValue4;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2;
        Object objRememberedValue5;
        CoroutineScope coroutineScope;
        Boolean boolValueOf;
        boolean zChangedInstance;
        Object dataStoreKt$get$2;
        long j2;
        int i4;
        boolean z3;
        MutableState mutableState2;
        final Function0 function05;
        Boolean bool;
        final float f2;
        boolean z4;
        float f3;
        long j3;
        Modifier modifierPointerInput;
        long j4;
        boolean zChanged;
        Object objRememberedValue6;
        Object obj;
        Modifier modifier2;
        float f4 = closedFloatRange._start;
        function1.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1791353392);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer2.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gapComposer2.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gapComposer2.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gapComposer2.changed(closedFloatRange) ? 16384 : 8192;
        }
        int i5 = i2 & 32;
        if (i5 == 0) {
            if ((196608 & i) == 0) {
                function02 = function0;
                i3 |= gapComposer2.changedInstance(function02) ? 131072 : 65536;
            }
            if ((i & 1572864) == 0) {
                i3 |= gapComposer2.changed(sliderColors) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
            if ((i & 12582912) == 0) {
                i3 |= gapComposer2.changed(z2) ? 8388608 : 4194304;
            }
            if (gapComposer2.shouldExecute(i3 & 1, (i3 & 4793491) == 4793490)) {
                gapComposer = gapComposer2;
                gapComposer.skipToGroupEnd();
                function03 = function02;
            } else {
                gapComposer2.startDefaults();
                if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                    if (i5 != 0) {
                        function04 = null;
                    }
                    gapComposer2.endDefaults();
                    j = sliderColors.activeTrackColor;
                    long j5 = sliderColors.inactiveTrackColor;
                    objRememberedValue = gapComposer2.rememberedValue();
                    neverEqualPolicy = Composer.Companion.Empty;
                    if (objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = Stack.mutableStateOf$default(Boolean.FALSE);
                        gapComposer2.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    objRememberedValue2 = gapComposer2.rememberedValue();
                    if (objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = Format$$ExternalSyntheticOutline0.m(f, gapComposer2);
                    }
                    final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState3 = (ParcelableSnapshotMutableFloatState) objRememberedValue2;
                    float floatValue = !((Boolean) mutableState.getValue()).booleanValue() ? parcelableSnapshotMutableFloatState3.getFloatValue() : f;
                    final float f5 = closedFloatRange._endInclusive - f4;
                    float f6 = floatValue - f4;
                    objRememberedValue3 = gapComposer2.rememberedValue();
                    float f7 = CropImageView.DEFAULT_ASPECT_RATIO;
                    if (objRememberedValue3 == neverEqualPolicy) {
                        objRememberedValue3 = Format$$ExternalSyntheticOutline0.m(CropImageView.DEFAULT_ASPECT_RATIO, gapComposer2);
                    }
                    parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) objRememberedValue3;
                    objRememberedValue4 = gapComposer2.rememberedValue();
                    if (objRememberedValue4 == neverEqualPolicy) {
                        if (z2) {
                            f7 = 1.0f;
                        }
                        objRememberedValue4 = Format$$ExternalSyntheticOutline0.m(f7, gapComposer2);
                    }
                    parcelableSnapshotMutableFloatState2 = (ParcelableSnapshotMutableFloatState) objRememberedValue4;
                    objRememberedValue5 = gapComposer2.rememberedValue();
                    if (objRememberedValue5 == neverEqualPolicy) {
                        objRememberedValue5 = Stack.createCompositionCoroutineScope(gapComposer2);
                        gapComposer2.updateRememberedValue(objRememberedValue5);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue5;
                    boolValueOf = Boolean.valueOf(z2);
                    Boolean bool2 = (Boolean) mutableState.getValue();
                    bool2.getClass();
                    zChangedInstance = gapComposer2.changedInstance(coroutineScope) | ((i3 & 29360128) != 8388608);
                    Object objRememberedValue7 = gapComposer2.rememberedValue();
                    if (!zChangedInstance || objRememberedValue7 == neverEqualPolicy) {
                        j2 = j;
                        i4 = 16384;
                        z3 = false;
                        mutableState2 = mutableState;
                        function05 = function04;
                        bool = boolValueOf;
                        dataStoreKt$get$2 = new DataStoreKt$get$2(coroutineScope, z2, mutableState2, parcelableSnapshotMutableFloatState2, null, (byte) 8);
                        gapComposer2.updateRememberedValue(dataStoreKt$get$2);
                    } else {
                        function05 = function04;
                        j2 = j;
                        bool = boolValueOf;
                        z3 = false;
                        dataStoreKt$get$2 = objRememberedValue7;
                        mutableState2 = mutableState;
                        i4 = 16384;
                    }
                    Stack.LaunchedEffect(bool, bool2, (Function2) dataStoreKt$get$2, gapComposer2);
                    Modifier modifierM145height3ABfNKs = SizeKt.m145height3ABfNKs(SizeKt.fillMaxWidth(modifier, 1.0f), 48.0f);
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    if (z) {
                        f2 = f5;
                        gapComposer = gapComposer2;
                        z4 = z3;
                        f3 = f6;
                        j3 = j5;
                        gapComposer.startReplaceGroup(1244269346);
                        gapComposer.end(z4);
                        modifierPointerInput = companion;
                    } else {
                        gapComposer2.startReplaceGroup(1242493666);
                        int i6 = (57344 & i3) ^ 24576;
                        int i7 = i3 & 112;
                        int i8 = 458752 & i3;
                        boolean zChanged2 = gapComposer2.changed(f5) | (((i6 <= i4 || !gapComposer2.changed(closedFloatRange)) && (i3 & 24576) != i4) ? z3 : true) | (i7 == 32 ? true : z3) | (i8 == 131072 ? true : z3);
                        Object objRememberedValue8 = gapComposer2.rememberedValue();
                        if (zChanged2 || objRememberedValue8 == neverEqualPolicy) {
                            objRememberedValue8 = new PointerInputEventHandler() { // from class: com.metrolist.music.ui.component.SquigglySliderKt$SquigglySlider$2$1
                                @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                                public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
                                    Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, new TimePickerKt$$ExternalSyntheticLambda45(pointerInputScope, f5, closedFloatRange, function1, function05, (byte) 2), continuation, 7);
                                    return objDetectTapGestures$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectTapGestures$default : Unit.INSTANCE;
                                }
                            };
                            gapComposer2.updateRememberedValue(objRememberedValue8);
                        }
                        Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(companion, closedFloatRange, (PointerInputEventHandler) objRememberedValue8);
                        boolean zChanged3 = (((i6 <= 16384 || !gapComposer2.changed(closedFloatRange)) && (i3 & 24576) != 16384) ? z3 : true) | gapComposer2.changed(f5) | (i7 == 32 ? true : z3) | (i8 == 131072 ? true : z3);
                        Object objRememberedValue9 = gapComposer2.rememberedValue();
                        if (zChanged3 || objRememberedValue9 == neverEqualPolicy) {
                            modifier2 = modifierPointerInput2;
                            f2 = f5;
                            gapComposer = gapComposer2;
                            final MutableState mutableState3 = mutableState2;
                            z4 = z3;
                            f3 = f6;
                            j3 = j5;
                            obj = new PointerInputEventHandler() { // from class: com.metrolist.music.ui.component.SquigglySliderKt$SquigglySlider$3$1
                                @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                                public final Object invoke(final PointerInputScope pointerInputScope, Continuation continuation) {
                                    final float f8 = f2;
                                    final ClosedFloatRange closedFloatRange2 = closedFloatRange;
                                    final Function1 function12 = function1;
                                    MutableState mutableState4 = mutableState3;
                                    final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState4 = parcelableSnapshotMutableFloatState3;
                                    Object objDetectDragGestures = ScrollableKt.detectDragGestures(pointerInputScope, new SquigglySliderKt$SquigglySlider$3$1$$ExternalSyntheticLambda0(pointerInputScope, f8, closedFloatRange2, function12, mutableState4, parcelableSnapshotMutableFloatState4), new SongMenuKt$$ExternalSyntheticLambda3(function05, mutableState4, (byte) 1), new AlbumMenuKt$$ExternalSyntheticLambda6(mutableState4, (byte) 4), new Function2() { // from class: com.metrolist.music.ui.component.SquigglySliderKt$SquigglySlider$3$1$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj2, Object obj3) {
                                            PointerInputChange pointerInputChange = (PointerInputChange) obj2;
                                            pointerInputChange.getClass();
                                            pointerInputChange.consume();
                                            float fIntBitsToFloat = Float.intBitsToFloat((int) (pointerInputChange.position >> 32)) / ((int) (((SuspendingPointerInputModifierNodeImpl) pointerInputScope).boundsSize >> 32));
                                            float f9 = f8;
                                            float fCoerceIn = UuidKt.coerceIn(fIntBitsToFloat * f9, CropImageView.DEFAULT_ASPECT_RATIO, f9) + closedFloatRange2._start;
                                            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState4;
                                            parcelableSnapshotMutableFloatState5.setFloatValue(fCoerceIn);
                                            function12.invoke(Float.valueOf(parcelableSnapshotMutableFloatState5.getFloatValue()));
                                            return Unit.INSTANCE;
                                        }
                                    }, continuation);
                                    return objDetectDragGestures == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectDragGestures : Unit.INSTANCE;
                                }
                            };
                            gapComposer.updateRememberedValue(obj);
                        } else {
                            modifier2 = modifierPointerInput2;
                            obj = objRememberedValue9;
                            gapComposer = gapComposer2;
                            z4 = z3;
                            j3 = j5;
                            f2 = f5;
                            f3 = f6;
                        }
                        modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifier2, closedFloatRange, (PointerInputEventHandler) obj);
                        gapComposer.end(z4);
                    }
                    Modifier modifierThen = modifierM145height3ABfNKs.then(modifierPointerInput);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, z4);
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
                    Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Stack.m389reconcileimpl(gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                    Modifier modifierM145height3ABfNKs2 = SizeKt.m145height3ABfNKs(SizeKt.fillMaxWidth(companion, 1.0f), 48.0f);
                    j4 = j2;
                    zChanged = gapComposer.changed(f2) | gapComposer.changed(f3) | gapComposer.changed(j3) | gapComposer.changed(j4);
                    objRememberedValue6 = gapComposer.rememberedValue();
                    if (!zChanged || objRememberedValue6 == neverEqualPolicy) {
                        objRememberedValue6 = new SquigglySliderKt$$ExternalSyntheticLambda0(f2, f3, j3, j4, parcelableSnapshotMutableFloatState, parcelableSnapshotMutableFloatState2);
                        gapComposer.updateRememberedValue(objRememberedValue6);
                    }
                    ImageKt.Canvas(6, gapComposer, modifierM145height3ABfNKs2, (Function1) objRememberedValue6);
                    gapComposer.end(true);
                    function03 = function05;
                } else {
                    gapComposer2.skipToGroupEnd();
                }
                function04 = function02;
                gapComposer2.endDefaults();
                j = sliderColors.activeTrackColor;
                long j52 = sliderColors.inactiveTrackColor;
                objRememberedValue = gapComposer2.rememberedValue();
                neverEqualPolicy = Composer.Companion.Empty;
                if (objRememberedValue == neverEqualPolicy) {
                }
                mutableState = (MutableState) objRememberedValue;
                objRememberedValue2 = gapComposer2.rememberedValue();
                if (objRememberedValue2 == neverEqualPolicy) {
                }
                final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState32 = (ParcelableSnapshotMutableFloatState) objRememberedValue2;
                if (!((Boolean) mutableState.getValue()).booleanValue()) {
                }
                final float f52 = closedFloatRange._endInclusive - f4;
                float f62 = floatValue - f4;
                objRememberedValue3 = gapComposer2.rememberedValue();
                float f72 = CropImageView.DEFAULT_ASPECT_RATIO;
                if (objRememberedValue3 == neverEqualPolicy) {
                }
                parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) objRememberedValue3;
                objRememberedValue4 = gapComposer2.rememberedValue();
                if (objRememberedValue4 == neverEqualPolicy) {
                }
                parcelableSnapshotMutableFloatState2 = (ParcelableSnapshotMutableFloatState) objRememberedValue4;
                objRememberedValue5 = gapComposer2.rememberedValue();
                if (objRememberedValue5 == neverEqualPolicy) {
                }
                coroutineScope = (CoroutineScope) objRememberedValue5;
                boolValueOf = Boolean.valueOf(z2);
                Boolean bool22 = (Boolean) mutableState.getValue();
                bool22.getClass();
                zChangedInstance = gapComposer2.changedInstance(coroutineScope) | ((i3 & 29360128) != 8388608);
                Object objRememberedValue72 = gapComposer2.rememberedValue();
                if (zChangedInstance) {
                    j2 = j;
                    i4 = 16384;
                    z3 = false;
                    mutableState2 = mutableState;
                    function05 = function04;
                    bool = boolValueOf;
                    dataStoreKt$get$2 = new DataStoreKt$get$2(coroutineScope, z2, mutableState2, parcelableSnapshotMutableFloatState2, null, (byte) 8);
                    gapComposer2.updateRememberedValue(dataStoreKt$get$2);
                    Stack.LaunchedEffect(bool, bool22, (Function2) dataStoreKt$get$2, gapComposer2);
                    Modifier modifierM145height3ABfNKs3 = SizeKt.m145height3ABfNKs(SizeKt.fillMaxWidth(modifier, 1.0f), 48.0f);
                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                    if (z) {
                    }
                    Modifier modifierThen2 = modifierM145height3ABfNKs3.then(modifierPointerInput);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, z4);
                    int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen2);
                    ComposeUiNode.Companion.getClass();
                    gapComposer.startReusableNode();
                    if (gapComposer.inserting) {
                    }
                    Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                    Stack.m389reconcileimpl(gapComposer);
                    Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                    Modifier modifierM145height3ABfNKs22 = SizeKt.m145height3ABfNKs(SizeKt.fillMaxWidth(companion2, 1.0f), 48.0f);
                    j4 = j2;
                    zChanged = gapComposer.changed(f2) | gapComposer.changed(f3) | gapComposer.changed(j3) | gapComposer.changed(j4);
                    objRememberedValue6 = gapComposer.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue6 = new SquigglySliderKt$$ExternalSyntheticLambda0(f2, f3, j3, j4, parcelableSnapshotMutableFloatState, parcelableSnapshotMutableFloatState2);
                        gapComposer.updateRememberedValue(objRememberedValue6);
                        ImageKt.Canvas(6, gapComposer, modifierM145height3ABfNKs22, (Function1) objRememberedValue6);
                        gapComposer.end(true);
                        function03 = function05;
                    }
                }
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.SquigglySliderKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        MenuKt.SquigglySlider(f, function1, modifier, z, closedFloatRange, function03, sliderColors, z2, (Composer) obj2, Stack.updateChangedFlags(i | 1), i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 196608;
        function02 = function0;
        if ((i & 1572864) == 0) {
        }
        if ((i & 12582912) == 0) {
        }
        if (gapComposer2.shouldExecute(i3 & 1, (i3 & 4793491) == 4793490)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    public static final float SquigglySlider$lambda$15$0$0$computeAmplitude(float f, ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState, float f2, float f3) {
        return parcelableSnapshotMutableFloatState.getFloatValue() * f3 * CropImageView.DEFAULT_ASPECT_RATIO * UuidKt.coerceIn(((60.0f + f) - f2) / 120.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
    }

    public static final void SquigglySlider$lambda$15$0$0$drawPathSegment(DrawScope drawScope, float f, float f2, AndroidPath androidPath, float f3, float f4, float f5, long j) {
        if (f5 <= f4) {
            return;
        }
        float f6 = f - f2;
        float f7 = f + f2;
        EmojiProcessor drawContext = drawScope.getDrawContext();
        long jM831getSizeNHjbRc = drawContext.m831getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            ((DrawResult) drawContext.mSpanFactory).m401clipRectN_I0leg(f4, f6, f5, f7, 1);
            DrawScope.m548drawPathLG529CI$default(drawScope, androidPath, j, CropImageView.DEFAULT_ASPECT_RATIO, new Stroke(f3, CropImageView.DEFAULT_ASPECT_RATIO, 1, 0, 26), 52);
        } finally {
            IntIntPair$$ExternalSyntheticOutline0.m(drawContext, jM831getSizeNHjbRc);
        }
    }

    public static final float SquigglySlider$lambda$15$0$0$getWaveY(float f, float f2, float f3, ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState, float f4) {
        float f5 = (f4 - f) / 80.0f;
        return (parcelableSnapshotMutableFloatState.getFloatValue() * ((float) Math.cos((f5 - ((float) Math.floor(f5))) * 2.0f * 3.1415927f)) * CropImageView.DEFAULT_ASPECT_RATIO * UuidKt.coerceIn(((60.0f + f2) - f4) / 120.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)) + f3;
    }

    public static final void SwipeToSongBox(Modifier modifier, MediaItem mediaItem, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        GapComposer gapComposer;
        float f;
        Modifier.Companion companion;
        Quadruple quadruple;
        BiasAlignment biasAlignment;
        Modifier.Companion companion2;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03;
        Object obj;
        float f2;
        RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$1;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-2077632025);
        int i2 = i | (gapComposer2.changedInstance(mediaItem) ? 32 : 16);
        byte b = 1;
        if (gapComposer2.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) gapComposer2.consume(AndroidCompositionLocals_androidKt.LocalContext);
            PlayerConnection playerConnection = (PlayerConnection) gapComposer2.consume(MainActivityKt.LocalPlayerConnection);
            Object objRememberedValue = gapComposer2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer2);
                gapComposer2.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = Format$$ExternalSyntheticOutline0.m(CropImageView.DEFAULT_ASPECT_RATIO, gapComposer2);
            }
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = (ParcelableSnapshotMutableFloatState) objRememberedValue2;
            Object objRememberedValue3 = gapComposer2.rememberedValue();
            byte b2 = 2;
            if (objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = new PlayerKt$$ExternalSyntheticLambda1(parcelableSnapshotMutableFloatState2, b2);
                gapComposer2.updateRememberedValue(objRememberedValue3);
            }
            DraggableKt$NoOpOnDragStarted$1 draggableKt$NoOpOnDragStarted$1 = DraggableKt.NoOpOnDragStarted;
            MutableState mutableStateRememberUpdatedState = Stack.rememberUpdatedState((Function1) objRememberedValue3, gapComposer2);
            Object objRememberedValue4 = gapComposer2.rememberedValue();
            if (objRememberedValue4 == neverEqualPolicy) {
                DefaultDraggableState defaultDraggableState = new DefaultDraggableState(new TooltipKt$$ExternalSyntheticLambda5(mutableStateRememberUpdatedState, b));
                gapComposer2.updateRememberedValue(defaultDraggableState);
                objRememberedValue4 = defaultDraggableState;
            }
            DraggableState draggableState = (DraggableState) objRememberedValue4;
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(modifier, 1.0f);
            boolean zChangedInstance = gapComposer2.changedInstance(playerConnection) | gapComposer2.changedInstance(mediaItem) | gapComposer2.changedInstance(context) | gapComposer2.changedInstance(coroutineScope);
            Object objRememberedValue5 = gapComposer2.rememberedValue();
            if (zChangedInstance || objRememberedValue5 == neverEqualPolicy) {
                f = 1.0f;
                objRememberedValue5 = new ItemsKt$SwipeToSongBox$1$1(parcelableSnapshotMutableFloatState2, playerConnection, mediaItem, context, coroutineScope, null);
                gapComposer2.updateRememberedValue(objRememberedValue5);
            } else {
                f = 1.0f;
            }
            Function3 function3 = (Function3) objRememberedValue5;
            float f3 = f;
            Modifier modifierDraggable$default = DraggableKt.draggable$default(modifierFillMaxWidth, draggableState, Orientation.Horizontal, false, null, false, function3, false, 188);
            BiasAlignment biasAlignment2 = Alignment.Companion.TopStart;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment2, false);
            int iHashCode = Long.hashCode(gapComposer2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer2, modifierDraggable$default);
            ComposeUiNode.Companion.getClass();
            gapComposer2.startReusableNode();
            boolean z = gapComposer2.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z) {
                gapComposer2.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer2.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda04);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda05);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda06 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer2, numValueOf, updater$$ExternalSyntheticLambda06);
            Stack.m389reconcileimpl(gapComposer2);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda07 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer2, modifierMaterializeModifier, updater$$ExternalSyntheticLambda07);
            float floatValue = parcelableSnapshotMutableFloatState2.getFloatValue();
            RectangleShapeKt$RectangleShape$1 rectangleShapeKt$RectangleShape$12 = ColorKt.RectangleShape;
            Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (floatValue == CropImageView.DEFAULT_ASPECT_RATIO) {
                gapComposer2.startReplaceGroup(1522067605);
                gapComposer2.end(false);
                f2 = f3;
                obj = boxScopeInstance;
                updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda07;
                updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda06;
                gapComposer = gapComposer2;
                companion2 = companion3;
                biasAlignment = biasAlignment2;
                parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState2;
                updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda05;
                rectangleShapeKt$RectangleShape$1 = rectangleShapeKt$RectangleShape$12;
            } else {
                gapComposer2.startReplaceGroup(1520910561);
                if (parcelableSnapshotMutableFloatState2.getFloatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                    gapComposer2.startReplaceGroup(-2029146443);
                    Integer numValueOf2 = Integer.valueOf(R.drawable.playlist_play);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
                    companion = companion3;
                    quadruple = new Quadruple(numValueOf2, new Color(((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.secondary), new Color(((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.onSecondary), Alignment.Companion.CenterStart);
                    gapComposer2.end(false);
                } else {
                    companion = companion3;
                    gapComposer2.startReplaceGroup(-2029138323);
                    Integer numValueOf3 = Integer.valueOf(R.drawable.queue_music);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = MaterialThemeKt._localMaterialTheme;
                    quadruple = new Quadruple(numValueOf3, new Color(((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal2)).colorScheme.primary), new Color(((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal2)).colorScheme.onPrimary), Alignment.Companion.CenterEnd);
                    gapComposer2.end(false);
                }
                int iIntValue = quadruple.first.intValue();
                long j = quadruple.second.value;
                long j2 = quadruple.third.value;
                biasAlignment = biasAlignment2;
                companion2 = companion;
                Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(boxScopeInstance.align(SizeKt.m145height3ABfNKs(SizeKt.fillMaxWidth(companion2, 1.0f), 60.0f), Alignment.Companion.Center), j, rectangleShapeKt$RectangleShape$12);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(quadruple.fourth, false);
                int iHashCode2 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer2.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM39backgroundbw27NRU);
                gapComposer2.startReusableNode();
                if (gapComposer2.inserting) {
                    gapComposer2.createNode(textKt$$ExternalSyntheticLambda3);
                } else {
                    gapComposer2.useNode();
                }
                Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy2, updater$$ExternalSyntheticLambda04);
                Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda05);
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer2, updater$$ExternalSyntheticLambda06, gapComposer2);
                Stack.m390setimpl(gapComposer2, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda07);
                gapComposer = gapComposer2;
                updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda05;
                updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda07;
                updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda06;
                obj = boxScopeInstance;
                f2 = 1.0f;
                rectangleShapeKt$RectangleShape$1 = rectangleShapeKt$RectangleShape$12;
                parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState2;
                IconKt.m290Iconww6aTOc(IntMath.painterResource(iIntValue, 0, gapComposer2), (String) null, ClipKt.alpha(SizeKt.m151size3ABfNKs(OffsetKt.m137paddingVpY3zN4$default(companion2, 24.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2), 30.0f), 0.9f), j2, gapComposer, 440, 0);
                gapComposer.end(true);
                gapComposer.end(false);
            }
            Object objRememberedValue6 = gapComposer.rememberedValue();
            if (objRememberedValue6 == neverEqualPolicy) {
                objRememberedValue6 = new PlayerKt$$ExternalSyntheticLambda1(parcelableSnapshotMutableFloatState, (byte) 3);
                gapComposer.updateRememberedValue(objRememberedValue6);
            }
            Modifier modifierM39backgroundbw27NRU2 = ImageKt.m39backgroundbw27NRU(SizeKt.fillMaxWidth(OffsetKt.offset(companion2, (Function1) objRememberedValue6), f2), ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surface, rectangleShapeKt$RectangleShape$1);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int iHashCode3 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM39backgroundbw27NRU2);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy3, updater$$ExternalSyntheticLambda04);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda0);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda02);
            composableLambdaImpl.invoke(obj, (Object) gapComposer, (Object) 54);
            gapComposer.end(true);
            gapComposer.end(true);
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda9((byte) 17, i, modifier, mediaItem, composableLambdaImpl);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Switch(boolean z, Function1 function1, Modifier modifier, Function2 function2, boolean z2, SwitchColors switchColors, Composer composer, int i, int i2) {
        int i3;
        Function1 function12;
        Modifier modifier2;
        int i4;
        Function2 function22;
        int i5;
        boolean z3;
        SwitchColors switchColors2;
        int i6;
        Modifier modifier3;
        Function2 function23;
        boolean z4;
        SwitchColors switchColors3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        boolean z5;
        boolean z6;
        Function2 function24;
        SwitchColors switchColors4;
        Modifier modifier4;
        int i7;
        SwitchColors switchColors5;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-536233298);
        if ((i & 6) == 0) {
            i3 = (gapComposer.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            function12 = function1;
            i3 |= gapComposer.changedInstance(function12) ? 32 : 16;
        } else {
            function12 = function1;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= gapComposer.changed(modifier2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    function22 = function2;
                    i3 |= gapComposer.changedInstance(function22) ? 2048 : 1024;
                }
                i5 = i2 & 16;
                if (i5 == 0) {
                    if ((i & 24576) == 0) {
                        z3 = z2;
                        i3 |= gapComposer.changed(z3) ? 16384 : 8192;
                    }
                    if ((196608 & i) != 0) {
                        if ((i2 & 32) == 0) {
                            switchColors2 = switchColors;
                            int i9 = gapComposer.changed(switchColors2) ? 131072 : 65536;
                            i3 |= i9;
                        } else {
                            switchColors2 = switchColors;
                        }
                        i3 |= i9;
                    } else {
                        switchColors2 = switchColors;
                    }
                    i6 = i3 | 1572864;
                    if (gapComposer.shouldExecute(i6 & 1, (599187 & i6) == 599186)) {
                        gapComposer.skipToGroupEnd();
                        modifier3 = modifier2;
                        function23 = function22;
                        z4 = z3;
                        switchColors3 = switchColors2;
                    } else {
                        gapComposer.startDefaults();
                        if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                            Modifier modifier5 = i8 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                            Function2 function25 = i4 != 0 ? null : function22;
                            if (i5 != 0) {
                                z3 = true;
                            }
                            if ((i2 & 32) != 0) {
                                ColorScheme colorScheme = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme;
                                SwitchColors switchColors6 = colorScheme.defaultSwitchColorsCached;
                                long j = colorScheme.surface;
                                if (switchColors6 == null) {
                                    long jM284fromToken_Htp75A = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 9);
                                    long jM284fromToken_Htp75A2 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 25);
                                    long jM284fromToken_Htp75A3 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 10);
                                    long jM284fromToken_Htp75A4 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 23);
                                    long jM284fromToken_Htp75A5 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 38);
                                    long jM284fromToken_Htp75A6 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 23);
                                    long jM284fromToken_Htp75A7 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 38);
                                    i7 = -458753;
                                    long jM284fromToken_Htp75A8 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 34);
                                    long jM489compositeOverOWjLjI = ColorKt.m489compositeOverOWjLjI(ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A8), Color.m484getGreenimpl(jM284fromToken_Htp75A8), Color.m482getBlueimpl(jM284fromToken_Htp75A8), 1.0f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A8)), j);
                                    long jM284fromToken_Htp75A9 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                                    long jM489compositeOverOWjLjI2 = ColorKt.m489compositeOverOWjLjI(ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A9), Color.m484getGreenimpl(jM284fromToken_Htp75A9), Color.m482getBlueimpl(jM284fromToken_Htp75A9), 0.12f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A9)), j);
                                    long jM284fromToken_Htp75A10 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                                    long jM489compositeOverOWjLjI3 = ColorKt.m489compositeOverOWjLjI(ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A10), Color.m484getGreenimpl(jM284fromToken_Htp75A10), Color.m482getBlueimpl(jM284fromToken_Htp75A10), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A10)), j);
                                    long jM284fromToken_Htp75A11 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                                    long jM489compositeOverOWjLjI4 = ColorKt.m489compositeOverOWjLjI(ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A11), Color.m484getGreenimpl(jM284fromToken_Htp75A11), Color.m482getBlueimpl(jM284fromToken_Htp75A11), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A11)), j);
                                    z5 = z3;
                                    long jM284fromToken_Htp75A12 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 38);
                                    long jM489compositeOverOWjLjI5 = ColorKt.m489compositeOverOWjLjI(ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A12), Color.m484getGreenimpl(jM284fromToken_Htp75A12), Color.m482getBlueimpl(jM284fromToken_Htp75A12), 0.12f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A12)), j);
                                    long jM284fromToken_Htp75A13 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                                    long jM489compositeOverOWjLjI6 = ColorKt.m489compositeOverOWjLjI(ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A13), Color.m484getGreenimpl(jM284fromToken_Htp75A13), Color.m482getBlueimpl(jM284fromToken_Htp75A13), 0.12f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A13)), j);
                                    long jM284fromToken_Htp75A14 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 38);
                                    switchColors5 = new SwitchColors(jM284fromToken_Htp75A, jM284fromToken_Htp75A2, jM284fromToken_Htp75A3, jM284fromToken_Htp75A4, jM284fromToken_Htp75A5, jM284fromToken_Htp75A6, jM284fromToken_Htp75A7, jM489compositeOverOWjLjI, jM489compositeOverOWjLjI2, jM489compositeOverOWjLjI3, jM489compositeOverOWjLjI4, jM489compositeOverOWjLjI5, jM489compositeOverOWjLjI6, ColorKt.m489compositeOverOWjLjI(ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A14), Color.m484getGreenimpl(jM284fromToken_Htp75A14), Color.m482getBlueimpl(jM284fromToken_Htp75A14), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A14)), j));
                                    colorScheme.defaultSwitchColorsCached = switchColors5;
                                } else {
                                    z5 = z3;
                                    i7 = -458753;
                                    switchColors5 = switchColors6;
                                }
                                i6 &= i7;
                                switchColors2 = switchColors5;
                            } else {
                                z5 = z3;
                            }
                            z6 = z5;
                            function24 = function25;
                            switchColors4 = switchColors2;
                            modifier4 = modifier5;
                        } else {
                            gapComposer.skipToGroupEnd();
                            if ((i2 & 32) != 0) {
                                i6 &= -458753;
                            }
                            function24 = function22;
                            z6 = z3;
                            switchColors4 = switchColors2;
                            modifier4 = modifier2;
                        }
                        gapComposer.endDefaults();
                        if (gapComposer.consume(UiStyleKt.LocalUiStyle) != UiStyle.GLASS) {
                            gapComposer.startReplaceGroup(-1942446238);
                            CardKt.Switch(z, function12, modifier4, function24, z6, switchColors4, gapComposer, i6 & 4194302);
                            gapComposer.end(false);
                            RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
                            if (recomposeScopeImplEndRestartGroup2 != null) {
                                recomposeScopeImplEndRestartGroup2.block = new QueueKt$$ExternalSyntheticLambda41(z, function1, modifier4, function24, z6, switchColors4, i, i2, (byte) 1);
                                return;
                            }
                            return;
                        }
                        gapComposer.startReplaceGroup(-1942121420);
                        gapComposer.end(false);
                        GlassToggle(z, function1, modifier4, z6, gapComposer, (i6 & 1022) | ((i6 >> 3) & 7168) | ((i6 >> 6) & 57344));
                        modifier3 = modifier4;
                        function23 = function24;
                        z4 = z6;
                        switchColors3 = switchColors4;
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                        recomposeScopeImplEndRestartGroup.block = new QueueKt$$ExternalSyntheticLambda41(z, function1, modifier3, function23, z4, switchColors3, i, i2, (byte) 2);
                        return;
                    }
                    return;
                }
                i3 |= 24576;
                z3 = z2;
                if ((196608 & i) != 0) {
                }
                i6 = i3 | 1572864;
                if (gapComposer.shouldExecute(i6 & 1, (599187 & i6) == 599186)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            function22 = function2;
            i5 = i2 & 16;
            if (i5 == 0) {
            }
            z3 = z2;
            if ((196608 & i) != 0) {
            }
            i6 = i3 | 1572864;
            if (gapComposer.shouldExecute(i6 & 1, (599187 & i6) == 599186)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        function22 = function2;
        i5 = i2 & 16;
        if (i5 == 0) {
        }
        z3 = z2;
        if ((196608 & i) != 0) {
        }
        i6 = i3 | 1572864;
        if (gapComposer.shouldExecute(i6 & 1, (599187 & i6) == 599186)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    public static final void TimeTransfer(Function0 function0, StatsViewModel statsViewModel, Composer composer, int i) {
        Function0 function02;
        function0.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(521331663);
        int i2 = (gapComposer.changedInstance(function0) ? 4 : 2) | i | 16;
        byte b = 14;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 19) != 18)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) gapComposer.consume(LocalViewModelStoreOwner.LocalViewModelStoreOwner);
                if (viewModelStoreOwner == null) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                statsViewModel = (StatsViewModel) coil3.util.UtilsKt.viewModel(Reflection.getOrCreateKotlinClass(StatsViewModel.class), viewModelStoreOwner, MathKt.rememberHiltViewModelFactory(ViewModelKt.getViewModelProviderFactory(viewModelStoreOwner), gapComposer), ViewModelKt.getViewModelCreationExtras(viewModelStoreOwner), gapComposer);
            } else {
                gapComposer.skipToGroupEnd();
            }
            int i3 = i2 & (-113);
            StatsViewModel statsViewModel2 = statsViewModel;
            gapComposer.endDefaults();
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = Stack.mutableStateOf$default(null);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = Stack.mutableStateOf$default(null);
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(statsViewModel2.mostPlayedSongsStats, gapComposer);
            ComposableLambdaImpl composableLambdaImpl = DialogKt.lambda$2099584596;
            QueueMenuKt$$ExternalSyntheticLambda9 queueMenuKt$$ExternalSyntheticLambda9 = new QueueMenuKt$$ExternalSyntheticLambda9(mutableState, (MutableState) objRememberedValue2, statsViewModel2, function0, mutableStateCollectAsStateWithLifecycle);
            statsViewModel = statsViewModel2;
            function02 = function0;
            DialogKt.DefaultDialog(function02, null, null, composableLambdaImpl, null, null, Expect_jvmKt.rememberComposableLambda(1787957095, queueMenuKt$$ExternalSyntheticLambda9, gapComposer), gapComposer, (i3 & 14) | 1575936, 54);
        } else {
            function02 = function0;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda1(function02, statsViewModel, i, b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* renamed from: TopAppBar-GHTll3U, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m1493TopAppBarGHTll3U(final Function2 function2, Modifier modifier, Function2 function22, Function3 function3, float f, WindowInsets windowInsets, TopAppBarColors topAppBarColors, NavDeepLinkRequest navDeepLinkRequest, Composer composer, final int i, final int i2) {
        Function2 function23;
        int i3;
        Modifier modifier2;
        int i4;
        Function2 function24;
        int i5;
        Function3 function32;
        int i6;
        NavDeepLinkRequest navDeepLinkRequest2;
        GapComposer gapComposer;
        final float f2;
        final TopAppBarColors topAppBarColors2;
        final Modifier modifier3;
        final Function2 function25;
        final Function3 function33;
        final WindowInsets windowInsets2;
        final NavDeepLinkRequest navDeepLinkRequest3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Modifier modifier4;
        int i7;
        GapComposer gapComposer2;
        int i8;
        TopAppBarColors defaultTopAppBarColors$material3;
        NavDeepLinkRequest navDeepLinkRequest4;
        float f3;
        WindowInsets windowInsets3;
        Function2 function26;
        Function3 function34;
        TopAppBarColors topAppBarColors3;
        function2.getClass();
        GapComposer gapComposer3 = (GapComposer) composer;
        gapComposer3.startRestartGroup(968814685);
        if ((i & 6) == 0) {
            function23 = function2;
            i3 = (gapComposer3.changedInstance(function23) ? 4 : 2) | i;
        } else {
            function23 = function2;
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= gapComposer3.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    function24 = function22;
                    i3 |= gapComposer3.changedInstance(function24) ? 256 : 128;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        function32 = function3;
                        i3 |= gapComposer3.changedInstance(function32) ? 2048 : 1024;
                    }
                    if ((i & 24576) == 0) {
                        i3 |= 8192;
                    }
                    if ((196608 & i) == 0) {
                        i3 |= 65536;
                    }
                    if ((1572864 & i) == 0) {
                        i3 |= ((i2 & 64) == 0 && gapComposer3.changed(topAppBarColors)) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                    }
                    i6 = i2 & 128;
                    if (i6 != 0) {
                        if ((12582912 & i) == 0) {
                            navDeepLinkRequest2 = navDeepLinkRequest;
                            i3 |= gapComposer3.changed(navDeepLinkRequest2) ? 8388608 : 4194304;
                        }
                        if (gapComposer3.shouldExecute(i3 & 1, (4793491 & i3) != 4793490)) {
                            gapComposer3.startDefaults();
                            if ((i & 1) == 0 || gapComposer3.getDefaultsInvalid()) {
                                modifier4 = i9 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                                if (i4 != 0) {
                                    function24 = DialogKt.f24lambda$1831116798;
                                }
                                if (i5 != 0) {
                                    function32 = DialogKt.f36lambda$988255900;
                                }
                                float f4 = TopAppBarDefaults.TopAppBarExpandedHeight;
                                WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                                LimitInsets limitInsets = new LimitInsets(new UnionInsets(OffsetKt.current(gapComposer3).systemBars, OffsetKt.current(gapComposer3).displayCutout), 31);
                                i7 = i3 & (-516097);
                                if ((i2 & 64) != 0) {
                                    if (gapComposer3.consume(UiStyleKt.LocalUiStyle) == UiStyle.GLASS) {
                                        gapComposer3.startReplaceGroup(-585498592);
                                        long j = ((MaterialTheme$Values) gapComposer3.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainer;
                                        i8 = i6;
                                        defaultTopAppBarColors$material3 = TopAppBarDefaults.m363topAppBarColors5tl4gsc(0L, j, 0L, 0L, 0L, gapComposer3, 60);
                                        gapComposer2 = gapComposer3;
                                        gapComposer2.end(false);
                                    } else {
                                        gapComposer2 = gapComposer3;
                                        i8 = i6;
                                        gapComposer2.startReplaceGroup(-585309430);
                                        defaultTopAppBarColors$material3 = TopAppBarDefaults.getDefaultTopAppBarColors$material3(((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme);
                                        gapComposer2.end(false);
                                    }
                                    i7 = i3 & (-4186113);
                                } else {
                                    gapComposer2 = gapComposer3;
                                    i8 = i6;
                                    defaultTopAppBarColors$material3 = topAppBarColors;
                                }
                                navDeepLinkRequest4 = i8 != 0 ? null : navDeepLinkRequest;
                                f3 = f4;
                                windowInsets3 = limitInsets;
                                function26 = function24;
                                function34 = function32;
                                topAppBarColors3 = defaultTopAppBarColors$material3;
                            } else {
                                gapComposer3.skipToGroupEnd();
                                int i10 = i3 & (-516097);
                                if ((i2 & 64) != 0) {
                                    i10 = i3 & (-4186113);
                                }
                                f3 = f;
                                windowInsets3 = windowInsets;
                                topAppBarColors3 = topAppBarColors;
                                gapComposer2 = gapComposer3;
                                i7 = i10;
                                modifier4 = modifier2;
                                function34 = function32;
                                navDeepLinkRequest4 = navDeepLinkRequest2;
                                function26 = function24;
                            }
                            gapComposer2.endDefaults();
                            GapComposer gapComposer4 = gapComposer2;
                            Modifier modifier5 = modifier4;
                            androidx.compose.material3.AppBarKt.m244TopAppBargNPyAyM(function23, modifier5, function26, function34, f3, windowInsets3, topAppBarColors3, navDeepLinkRequest4, null, gapComposer4, i7 & 33554430);
                            gapComposer = gapComposer4;
                            modifier3 = modifier5;
                            function25 = function26;
                            function33 = function34;
                            f2 = f3;
                            windowInsets2 = windowInsets3;
                            topAppBarColors2 = topAppBarColors3;
                            navDeepLinkRequest3 = navDeepLinkRequest4;
                        } else {
                            gapComposer = gapComposer3;
                            gapComposer.skipToGroupEnd();
                            f2 = f;
                            topAppBarColors2 = topAppBarColors;
                            modifier3 = modifier2;
                            function25 = function24;
                            function33 = function32;
                            windowInsets2 = windowInsets;
                            navDeepLinkRequest3 = navDeepLinkRequest;
                        }
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup != null) {
                            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.StyledTopAppBarKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    MenuKt.m1493TopAppBarGHTll3U(function2, modifier3, function25, function33, f2, windowInsets2, topAppBarColors2, navDeepLinkRequest3, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                                    return Unit.INSTANCE;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i3 |= 12582912;
                    navDeepLinkRequest2 = navDeepLinkRequest;
                    if (gapComposer3.shouldExecute(i3 & 1, (4793491 & i3) != 4793490)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup != null) {
                    }
                }
                function32 = function3;
                if ((i & 24576) == 0) {
                }
                if ((196608 & i) == 0) {
                }
                if ((1572864 & i) == 0) {
                }
                i6 = i2 & 128;
                if (i6 != 0) {
                }
                navDeepLinkRequest2 = navDeepLinkRequest;
                if (gapComposer3.shouldExecute(i3 & 1, (4793491 & i3) != 4793490)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                }
            }
            function24 = function22;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            function32 = function3;
            if ((i & 24576) == 0) {
            }
            if ((196608 & i) == 0) {
            }
            if ((1572864 & i) == 0) {
            }
            i6 = i2 & 128;
            if (i6 != 0) {
            }
            navDeepLinkRequest2 = navDeepLinkRequest;
            if (gapComposer3.shouldExecute(i3 & 1, (4793491 & i3) != 4793490)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function24 = function22;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        function32 = function3;
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        i6 = i2 & 128;
        if (i6 != 0) {
        }
        navDeepLinkRequest2 = navDeepLinkRequest;
        if (gapComposer3.shouldExecute(i3 & 1, (4793491 & i3) != 4793490)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    /* renamed from: TranslationCard-dgg9oW8, reason: not valid java name */
    public static final void m1494TranslationCarddgg9oW8(long j, long j2, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        ComposableLambdaImpl composableLambdaImpl2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-520243021);
        int i2 = i | (gapComposer.changed(j) ? 4 : 2) | (gapComposer.changed(j2) ? 32 : 16);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            composableLambdaImpl2 = composableLambdaImpl;
            CardKt.Card(null, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f), CardKt.m267cardColorsro_MJ88(j, j2, gapComposer, 12), CardKt.m268cardElevationaqJV_2Y(CropImageView.DEFAULT_ASPECT_RATIO), null, Expect_jvmKt.rememberComposableLambda(-787303807, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl2, (byte) 5), gapComposer), gapComposer, 196608, 17);
            gapComposer = gapComposer;
        } else {
            composableLambdaImpl2 = composableLambdaImpl;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new HttpRequestRetryConfig$$ExternalSyntheticLambda4(j, j2, composableLambdaImpl2, i);
        }
    }

    /* renamed from: VolumeSlider-V-9fs2A, reason: not valid java name */
    public static final void m1495VolumeSliderV9fs2A(final float f, final Function1 function1, final Modifier modifier, boolean z, final long j, Composer composer, final int i) {
        final boolean z2;
        boolean z3;
        function1.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(733138863);
        int i2 = i | (gapComposer.changed(f) ? 4 : 2) | (gapComposer.changedInstance(function1) ? 32 : 16) | (gapComposer.changed(modifier) ? 256 : 128) | 27648 | (gapComposer.changed(j) ? 131072 : 65536);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 74899) != 74898)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                z3 = true;
            } else {
                gapComposer.skipToGroupEnd();
                z3 = z;
            }
            gapComposer.endDefaults();
            Object objRememberedValue = gapComposer.rememberedValue();
            Object obj = Composer.Companion.Empty;
            if (objRememberedValue == obj) {
                objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer);
            }
            MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) objRememberedValue;
            VerticalAlignmentLine verticalAlignmentLine = SliderKt.CornerSizeAlignmentLine;
            final ClosedFloatRange closedFloatRange = new ClosedFloatRange(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
            Object[] objArr = new Object[0];
            CallbackWrapper callbackWrapperListSaver = SaverKt.listSaver(new ScrollState$$ExternalSyntheticLambda3((byte) 18), new TextKt$$ExternalSyntheticLambda2((byte) 5, closedFloatRange));
            boolean zChanged = ((((i2 & 14) ^ 6) > 4 && gapComposer.changed(f)) || (i2 & 6) == 4) | gapComposer.changed(0) | gapComposer.changed(closedFloatRange);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue2 == obj) {
                objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.SliderKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return new SliderState(f, 0, closedFloatRange);
                    }
                };
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            SliderState sliderState = (SliderState) SaverKt.m393rememberSaveable(objArr, (Saver) callbackWrapperListSaver, (Function0) objRememberedValue2, (Composer) gapComposer, 0);
            sliderState.setValue(f);
            final Painter painterPainterResource = IntMath.painterResource(R.drawable.volume_off, 0, gapComposer);
            Painter painterPainterResource2 = f <= CropImageView.DEFAULT_ASPECT_RATIO ? painterPainterResource : f < 0.33f ? IntMath.painterResource(R.drawable.volume_mute, 0, gapComposer) : f < 0.66f ? IntMath.painterResource(R.drawable.volume_down, 0, gapComposer) : IntMath.painterResource(R.drawable.volume_up, 0, gapComposer);
            SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            final boolean z4 = z3;
            final SliderColors sliderColorsM328colorsq0g_0yA = SliderDefaults.m328colorsq0g_0yA(j, j, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onPrimary, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.surfaceVariant, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant, 0L, 0L, 0L, gapComposer, 992);
            gapComposer = gapComposer;
            final long j2 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant;
            final Painter painter = painterPainterResource2;
            SliderKt.Slider(sliderState, modifier, z4, function1, null, sliderColorsM328colorsq0g_0yA, mutableInteractionSourceImpl, null, Expect_jvmKt.rememberComposableLambda(274512115, new Function3() { // from class: com.metrolist.music.ui.component.VolumeSliderKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    final float f2;
                    Function2 function2;
                    SliderState sliderState2 = (SliderState) obj2;
                    Composer composer2 = (Composer) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    sliderState2.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= (iIntValue & 8) == 0 ? ((GapComposer) composer2).changed(sliderState2) : ((GapComposer) composer2).changedInstance(sliderState2) ? 4 : 2;
                    }
                    GapComposer gapComposer2 = (GapComposer) composer2;
                    if (gapComposer2.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                        final long jM890DpSizeYgX7TsA = coil3.util.UtilsKt.m890DpSizeYgX7TsA(24.0f, 24.0f);
                        SliderColors sliderColors = sliderColorsM328colorsq0g_0yA;
                        final long j3 = sliderColors.activeTickColor;
                        final long j4 = sliderColors.inactiveTickColor;
                        SliderDefaults sliderDefaults2 = SliderDefaults.INSTANCE;
                        Modifier modifierM145height3ABfNKs = SizeKt.m145height3ABfNKs(Modifier.Companion.$$INSTANCE, 40.0f);
                        float f3 = f;
                        boolean zChanged2 = gapComposer2.changed(f3);
                        final Painter painter2 = painter;
                        boolean zChangedInstance = zChanged2 | gapComposer2.changedInstance(painter2) | gapComposer2.changed(j3) | gapComposer2.changed(j4);
                        final Painter painter3 = painterPainterResource;
                        boolean zChangedInstance2 = zChangedInstance | gapComposer2.changedInstance(painter3);
                        Object objRememberedValue3 = gapComposer2.rememberedValue();
                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                        if (zChangedInstance2 || objRememberedValue3 == neverEqualPolicy) {
                            f2 = f3;
                            Function1 function12 = new Function1() { // from class: com.metrolist.music.ui.component.VolumeSliderKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    Painter painter4 = painter2;
                                    long j5 = j3;
                                    long j6 = j4;
                                    Painter painter5 = painter3;
                                    LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj5;
                                    layoutNodeDrawScope.getClass();
                                    layoutNodeDrawScope.drawContent();
                                    CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (canvasDrawScope.mo556getSizeNHjbRc() & 4294967295L)) / 2.0f;
                                    long j7 = jM890DpSizeYgX7TsA;
                                    float fIntBitsToFloat2 = fIntBitsToFloat - (Float.intBitsToFloat((int) (4294967295L & canvasDrawScope.mo82toSizeXkaWNTQ(j7))) / 2.0f);
                                    float fCoerceIn = UuidKt.coerceIn(f2, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                    float fMo81toPx0680j_4 = layoutNodeDrawScope.mo81toPx0680j_4(6.0f);
                                    float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (canvasDrawScope.mo556getSizeNHjbRc() >> 32)) * fCoerceIn) - fMo81toPx0680j_4;
                                    float f4 = (fMo81toPx0680j_4 * 2.0f) + fIntBitsToFloat3;
                                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (canvasDrawScope.mo556getSizeNHjbRc() >> 32)) - f4;
                                    long jMo82toSizeXkaWNTQ = canvasDrawScope.mo82toSizeXkaWNTQ(j7);
                                    float fMo81toPx0680j_42 = layoutNodeDrawScope.mo81toPx0680j_4(10.0f);
                                    float fIntBitsToFloat5 = (fMo81toPx0680j_42 * 2.0f) + Float.intBitsToFloat((int) (jMo82toSizeXkaWNTQ >> 32));
                                    if (fIntBitsToFloat3 >= fIntBitsToFloat5) {
                                        ((DrawResult) canvasDrawScope.drawContext.mSpanFactory).translate(fMo81toPx0680j_42, fIntBitsToFloat2);
                                        try {
                                            painter4.m575drawx_KDEd0(layoutNodeDrawScope, jMo82toSizeXkaWNTQ, 1.0f, new BlendModeColorFilter(j5, 5));
                                        } finally {
                                            ((DrawResult) canvasDrawScope.drawContext.mSpanFactory).translate(-fMo81toPx0680j_42, -fIntBitsToFloat2);
                                        }
                                    } else if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
                                        float f5 = f4 + fMo81toPx0680j_42;
                                        ((DrawResult) canvasDrawScope.drawContext.mSpanFactory).translate(f5, fIntBitsToFloat2);
                                        try {
                                            painter5.m575drawx_KDEd0(layoutNodeDrawScope, jMo82toSizeXkaWNTQ, 1.0f, new BlendModeColorFilter(j6, 5));
                                        } finally {
                                            ((DrawResult) canvasDrawScope.drawContext.mSpanFactory).translate(-f5, -fIntBitsToFloat2);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            gapComposer2.updateRememberedValue(function12);
                            objRememberedValue3 = function12;
                        } else {
                            f2 = f3;
                        }
                        Modifier modifierDrawWithContent = ClipKt.drawWithContent(modifierM145height3ABfNKs, (Function1) objRememberedValue3);
                        if (f2 < 0.9f) {
                            gapComposer2.startReplaceGroup(374684302);
                            long j5 = j2;
                            boolean zChanged3 = gapComposer2.changed(j5);
                            Object objRememberedValue4 = gapComposer2.rememberedValue();
                            if (zChanged3 || objRememberedValue4 == neverEqualPolicy) {
                                objRememberedValue4 = new ListItemKt$$ExternalSyntheticLambda18(j5, (byte) 1);
                                gapComposer2.updateRememberedValue(objRememberedValue4);
                            }
                            function2 = (Function2) objRememberedValue4;
                            gapComposer2.end(false);
                        } else {
                            gapComposer2.startReplaceGroup(374937354);
                            gapComposer2.end(false);
                            function2 = null;
                        }
                        sliderDefaults2.m334TrackmnvyFg4(sliderState2, modifierDrawWithContent, z4, sliderColors, function2, null, CropImageView.DEFAULT_ASPECT_RATIO, gapComposer2, 817889336 | (iIntValue & 14));
                    } else {
                        gapComposer2.skipToGroupEnd();
                    }
                    return Unit.INSTANCE;
                }
            }, gapComposer), gapComposer, ((i2 >> 3) & 112) | 102236552 | ((i2 << 6) & 7168) | 24576, 128);
            z2 = z4;
        } else {
            gapComposer.skipToGroupEnd();
            z2 = z;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(f, function1, modifier, z2, j, i) { // from class: com.metrolist.music.ui.component.VolumeSliderKt$$ExternalSyntheticLambda1
                public final /* synthetic */ float f$0;
                public final /* synthetic */ Function1 f$1;
                public final /* synthetic */ Modifier f$2;
                public final /* synthetic */ boolean f$3;
                public final /* synthetic */ long f$5;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(1);
                    MenuKt.m1495VolumeSliderV9fs2A(this.f$0, this.f$1, this.f$2, this.f$3, this.f$5, (Composer) obj2, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: WavySlider-f2iHHTE, reason: not valid java name */
    public static final void m1496WavySliderf2iHHTE(final float f, final Function1 function1, final Modifier modifier, final ClosedFloatRange closedFloatRange, Function0 function0, final SliderColors sliderColors, final boolean z, final boolean z2, float f2, float f3, float f4, float f5, Composer composer, final int i, final int i2) {
        int i3;
        Function0 function02;
        int i4;
        GapComposer gapComposer;
        final float f6;
        final float f7;
        final float f8;
        final float f9;
        final Function0 function03;
        final Function0 function04;
        float f10;
        float f11;
        float f12;
        float f13;
        boolean z3;
        float f14;
        NeverEqualPolicy neverEqualPolicy;
        final Function0 function05;
        float f15;
        long j;
        boolean z4;
        float f16 = closedFloatRange._start;
        function1.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(128877168);
        if ((i & 6) == 0) {
            i3 = i | (gapComposer2.changed(f) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer2.changedInstance(function1) ? 32 : 16;
        }
        int i5 = i3 | (gapComposer2.changed(modifier) ? 256 : 128) | (gapComposer2.changed(closedFloatRange) ? 2048 : 1024);
        int i6 = i2 & 16;
        if (i6 != 0) {
            i4 = i5 | 24576;
            function02 = function0;
        } else {
            function02 = function0;
            i4 = i5 | (gapComposer2.changedInstance(function02) ? 16384 : 8192);
        }
        int i7 = i4 | (gapComposer2.changed(sliderColors) ? 131072 : 65536);
        if ((i & 1572864) == 0) {
            i7 |= gapComposer2.changed(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i7 |= gapComposer2.changed(z2) ? 8388608 : 4194304;
        }
        int i8 = i7 | 905969664;
        if (gapComposer2.shouldExecute(i8 & 1, (306783379 & i8) != 306783378)) {
            gapComposer2.startDefaults();
            if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                function04 = i6 != 0 ? null : function02;
                f10 = WavyProgressIndicatorDefaults.LinearDeterminateWavelength;
                f11 = f10;
                f12 = 4.0f;
                f13 = 6.0f;
            } else {
                gapComposer2.skipToGroupEnd();
                f12 = f2;
                f10 = f4;
                f11 = f5;
                function04 = function02;
                f13 = f3;
            }
            gapComposer2.endDefaults();
            Density density = (Density) gapComposer2.consume(CompositionLocalsKt.LocalDensity);
            float fMo81toPx0680j_4 = density.mo81toPx0680j_4(f12);
            final float fMo81toPx0680j_42 = density.mo81toPx0680j_4(f13);
            boolean zChanged = gapComposer2.changed(fMo81toPx0680j_4);
            Object objRememberedValue = gapComposer2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
            if (zChanged || objRememberedValue == neverEqualPolicy2) {
                objRememberedValue = new Stroke(fMo81toPx0680j_4, CropImageView.DEFAULT_ASPECT_RATIO, 1, 0, 26);
                gapComposer2.updateRememberedValue(objRememberedValue);
            }
            float fCoerceIn = UuidKt.coerceIn((f - f16) / (closedFloatRange._endInclusive - f16), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy2) {
                objRememberedValue2 = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer2.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            Object objRememberedValue3 = gapComposer2.rememberedValue();
            if (objRememberedValue3 == neverEqualPolicy2) {
                objRememberedValue3 = Format$$ExternalSyntheticOutline0.m(fCoerceIn, gapComposer2);
            }
            final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) objRememberedValue3;
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                fCoerceIn = parcelableSnapshotMutableFloatState.getFloatValue();
            }
            float f17 = fCoerceIn;
            float f18 = f12;
            if (z) {
                f14 = 1.0f;
                z3 = 1065353216;
            } else {
                z3 = 1065353216;
                f14 = 0.0f;
            }
            float f19 = f13;
            AnimateAsStateKt.animateFloatAsState(f14, CardKt.ProgressAnimationSpec, "amplitude", gapComposer2, 3072, 20);
            final long j2 = sliderColors.activeTrackColor;
            long j3 = sliderColors.inactiveTrackColor;
            gapComposer = gapComposer2;
            final long j4 = sliderColors.thumbColor;
            Dp dp = new Dp(WavyProgressIndicatorDefaults.LinearContainerHeight);
            Dp dp2 = new Dp((2.0f * f19) + CropImageView.DEFAULT_ASPECT_RATIO);
            if (dp.compareTo(dp2) < 0) {
                dp = dp2;
            }
            Modifier modifierM145height3ABfNKs = SizeKt.m145height3ABfNKs(SizeKt.fillMaxWidth(modifier, 1.0f), dp.value);
            if (z2) {
                gapComposer.startReplaceGroup(-319258066);
                int i9 = (i8 & 7168) ^ 3072;
                int i10 = i8 & 112;
                int i11 = i8 & 57344;
                boolean z5 = ((i9 > 2048 && gapComposer.changed(closedFloatRange)) || (i8 & 3072) == 2048) | (i10 == 32) | (i11 == 16384);
                Object objRememberedValue4 = gapComposer.rememberedValue();
                if (z5 || objRememberedValue4 == neverEqualPolicy2) {
                    objRememberedValue4 = new PointerInputEventHandler() { // from class: com.metrolist.music.ui.component.WavySliderKt$WavySlider$interactiveModifier$1$1
                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
                            Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, new MainActivity$$ExternalSyntheticLambda59(pointerInputScope, closedFloatRange, function1, function04, (byte) 11), continuation, 7);
                            return objDetectTapGestures$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectTapGestures$default : Unit.INSTANCE;
                        }
                    };
                    gapComposer.updateRememberedValue(objRememberedValue4);
                }
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM145height3ABfNKs, closedFloatRange, (PointerInputEventHandler) objRememberedValue4);
                boolean z6 = (i10 == 32) | ((i9 > 2048 && gapComposer.changed(closedFloatRange)) || (i8 & 3072) == 2048) | (i11 == 16384);
                Object objRememberedValue5 = gapComposer.rememberedValue();
                if (z6 || objRememberedValue5 == neverEqualPolicy2) {
                    neverEqualPolicy = neverEqualPolicy2;
                    function05 = function04;
                    f15 = f17;
                    j = j3;
                    z4 = false;
                    PointerInputEventHandler pointerInputEventHandler = new PointerInputEventHandler() { // from class: com.metrolist.music.ui.component.WavySliderKt$WavySlider$interactiveModifier$2$1
                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
                            ClosedFloatRange closedFloatRange2 = closedFloatRange;
                            Function1 function12 = function1;
                            MutableState mutableState2 = mutableState;
                            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = parcelableSnapshotMutableFloatState;
                            Object objDetectHorizontalDragGestures = ScrollableKt.detectHorizontalDragGestures(pointerInputScope, new AlbumMenuKt$$ExternalSyntheticLambda40(pointerInputScope, closedFloatRange2, function12, mutableState2, parcelableSnapshotMutableFloatState2), new SongMenuKt$$ExternalSyntheticLambda3(function05, mutableState2, (byte) 2), new AlbumMenuKt$$ExternalSyntheticLambda6(mutableState2, (byte) 5), new CrossfadeKt$$ExternalSyntheticLambda3(pointerInputScope, closedFloatRange2, function12, parcelableSnapshotMutableFloatState2, (byte) 5), continuation);
                            return objDetectHorizontalDragGestures == CoroutineSingletons.COROUTINE_SUSPENDED ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                        }
                    };
                    gapComposer.updateRememberedValue(pointerInputEventHandler);
                    objRememberedValue5 = pointerInputEventHandler;
                } else {
                    neverEqualPolicy = neverEqualPolicy2;
                    function05 = function04;
                    f15 = f17;
                    j = j3;
                    z4 = false;
                }
                modifierM145height3ABfNKs = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, closedFloatRange, (PointerInputEventHandler) objRememberedValue5);
                gapComposer.end(z4);
            } else {
                neverEqualPolicy = neverEqualPolicy2;
                function05 = function04;
                f15 = f17;
                j = j3;
                z4 = false;
                gapComposer.startReplaceGroup(-317802058);
                gapComposer.end(false);
            }
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, z4);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM145height3ABfNKs);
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
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            boolean zChanged2 = gapComposer.changed(f15) | gapComposer.changed(j) | gapComposer.changed(j2) | gapComposer.changed(j4) | gapComposer.changed(fMo81toPx0680j_42);
            Object objRememberedValue6 = gapComposer.rememberedValue();
            if (zChanged2 || objRememberedValue6 == neverEqualPolicy) {
                final long j5 = j;
                final float f20 = f15;
                objRememberedValue6 = new Function1() { // from class: com.metrolist.music.ui.component.WavySliderKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        DrawScope drawScope = (DrawScope) obj;
                        drawScope.getClass();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() >> 32)) * f20;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() & 4294967295L)) / 2.0f;
                        float fMo81toPx0680j_43 = drawScope.mo81toPx0680j_4(3.0f);
                        drawScope.mo535drawLineNGM6Ib0(j5, (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) << 32), (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() >> 32))) << 32), fMo81toPx0680j_43, (496 & 16) != 0 ? 0 : 1, 3);
                        drawScope.mo535drawLineNGM6Ib0(j2, (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) << 32), (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), fMo81toPx0680j_43, (496 & 16) != 0 ? 0 : 1, 3);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L;
                        DrawScope.m543drawCircleVaOC9Bg$default(drawScope, j4, fMo81toPx0680j_42, jFloatToRawIntBits | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), null, 0, 120);
                        return Unit.INSTANCE;
                    }
                };
                gapComposer.updateRememberedValue(objRememberedValue6);
            }
            ImageKt.Canvas(6, gapComposer, fillElement, (Function1) objRememberedValue6);
            gapComposer.end(true);
            function03 = function05;
            f8 = f10;
            f9 = f11;
            f6 = f18;
            f7 = f19;
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
            f6 = f2;
            f7 = f3;
            f8 = f4;
            f9 = f5;
            function03 = function02;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.WavySliderKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                    MenuKt.m1496WavySliderf2iHHTE(f, function1, modifier, closedFloatRange, function03, sliderColors, z, z2, f6, f7, f8, f9, (Composer) obj, iUpdateChangedFlags, i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v38, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.util.ArrayList] */
    /* renamed from: WordLevelLyrics-Fe2-fZg, reason: not valid java name */
    public static final void m1497WordLevelLyricsFe2fZg(final String str, final List list, final boolean z, final Function0 function0, final long j, final PlayerConnection playerConnection, final TextStyle textStyle, final long j2, final long j3, final boolean z2, final float f, final int i, Composer composer, final int i2) throws Throwable {
        GapComposer gapComposer;
        Density density;
        Object obj;
        int i3;
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState;
        NeverEqualPolicy neverEqualPolicy;
        int i4;
        boolean z3;
        Throwable th;
        Iterator it;
        ?? ListOf;
        ?? arrayList;
        String str2;
        List list2;
        List list3;
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState2;
        int[] iArr;
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState3;
        Iterator it2;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(436161920);
        int i5 = i2 | (gapComposer2.changed(str) ? 4 : 2) | (gapComposer2.changed(list) ? 32 : 16) | (gapComposer2.changed(z) ? 256 : 128) | (gapComposer2.changedInstance(function0) ? 2048 : 1024) | (gapComposer2.changed(j) ? 16384 : 8192) | (gapComposer2.changedInstance(playerConnection) ? 131072 : 65536) | (gapComposer2.changed(textStyle) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (gapComposer2.changed(j2) ? 8388608 : 4194304) | (gapComposer2.changed(j3) ? 67108864 : 33554432) | (gapComposer2.changed(z2) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE);
        if (gapComposer2.shouldExecute(i5 & 1, ((i5 & 306783379) == 306783378 && (((gapComposer2.changed(f) ? (char) 4 : (char) 2) | (gapComposer2.changed(i) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            Density density2 = (Density) gapComposer2.consume(CompositionLocalsKt.LocalDensity);
            final TextMeasurer textMeasurerRememberTextMeasurer = TextRangeKt.rememberTextMeasurer(gapComposer2);
            Object objRememberedValue = gapComposer2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy2) {
                Paint paint = new Paint();
                density = density2;
                paint.setAntiAlias(true);
                gapComposer2.updateRememberedValue(paint);
                obj = paint;
            } else {
                density = density2;
                obj = objRememberedValue;
            }
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy2) {
                objRememberedValue2 = new ParcelableSnapshotMutableLongState(((Number) function0.invoke()).longValue() + j);
                gapComposer2.updateRememberedValue(objRememberedValue2);
            }
            ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState4 = (ParcelableSnapshotMutableLongState) objRememberedValue2;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i6 = i5 & 896;
            int i7 = i5 & 57344;
            boolean z4 = (i6 == 256) | ((i5 & 458752) == 131072 || gapComposer2.changedInstance(playerConnection)) | (i7 == 16384);
            Object objRememberedValue3 = gapComposer2.rememberedValue();
            if (z4 || objRememberedValue3 == neverEqualPolicy2) {
                i3 = i7;
                parcelableSnapshotMutableLongState = parcelableSnapshotMutableLongState4;
                neverEqualPolicy = neverEqualPolicy2;
                i4 = i5;
                z3 = true;
                objRememberedValue3 = new LyricsLineKt$WordLevelLyrics$1$1(z, playerConnection, j, parcelableSnapshotMutableLongState, null);
                gapComposer2.updateRememberedValue(objRememberedValue3);
            } else {
                i3 = i7;
                neverEqualPolicy = neverEqualPolicy2;
                parcelableSnapshotMutableLongState = parcelableSnapshotMutableLongState4;
                i4 = i5;
                z3 = true;
            }
            Stack.LaunchedEffect(gapComposer2, boolValueOf, (Function2) objRememberedValue3);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            boolean z5 = ((i4 & 7168) == 2048 ? z3 : false) | (i6 == 256 ? z3 : false) | (i3 == 16384 ? z3 : false);
            Object objRememberedValue4 = gapComposer2.rememberedValue();
            if (z5 || objRememberedValue4 == neverEqualPolicy) {
                objRememberedValue4 = new LyricsLineKt$WordLevelLyrics$2$1(z, function0, j, parcelableSnapshotMutableLongState, null);
                gapComposer2.updateRememberedValue(objRememberedValue4);
            }
            Stack.LaunchedEffect(gapComposer2, boolValueOf2, (Function2) objRememberedValue4);
            int i8 = 1879048192 & i4;
            boolean z6 = (i8 == 536870912 ? z3 : false) | ((i4 & 112) != 32 ? false : z3);
            Object objRememberedValue5 = gapComposer2.rememberedValue();
            if (z6 || objRememberedValue5 == neverEqualPolicy) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = list.iterator();
                int i9 = 0;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        CollectionsKt__IterablesKt.throwIndexOverflow();
                        throw null;
                    }
                    WordTimestamp wordTimestamp = (WordTimestamp) next;
                    String str3 = wordTimestamp.text;
                    double d = wordTimestamp.startTime;
                    boolean z7 = wordTimestamp.hasTrailingSpace;
                    if (StringsKt.contains$default(str3, '-')) {
                        it = it3;
                        if (str3.length() > 1 && (!z7 || list.size() == 1)) {
                            ArrayList arrayList3 = new ArrayList();
                            int length = str3.length();
                            int i11 = 0;
                            int i12 = 0;
                            while (i11 < length) {
                                int i13 = i11;
                                if (str3.charAt(i11) == '-') {
                                    int i14 = i13 + 1;
                                    arrayList3.add(str3.substring(i12, i14));
                                    i12 = i14;
                                }
                                i11 = i13 + 1;
                            }
                            if (i12 < str3.length()) {
                                arrayList3.add(str3.substring(i12));
                            }
                            if (arrayList3.size() > 1) {
                                double size = (wordTimestamp.endTime - d) / arrayList3.size();
                                ListOf = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                                int size2 = arrayList3.size();
                                int i15 = 0;
                                int i16 = 0;
                                while (i16 < size2) {
                                    Object obj2 = arrayList3.get(i16);
                                    i16++;
                                    ArrayList arrayList4 = arrayList3;
                                    int i17 = i15 + 1;
                                    if (i15 < 0) {
                                        CollectionsKt__IterablesKt.throwIndexOverflow();
                                        throw null;
                                    }
                                    double d2 = size;
                                    ListOf.add(new Pair(new WordTimestamp((String) obj2, (i15 * d2) + d, (i17 * d2) + d, i15 == arrayList4.size() + (-1) ? z7 : false), Integer.valueOf(i9)));
                                    i15 = i17;
                                    arrayList3 = arrayList4;
                                    size = d2;
                                }
                            } else {
                                ListOf = CollectionsKt__IterablesKt.listOf(new Pair(wordTimestamp, Integer.valueOf(i9)));
                            }
                        }
                        CollectionsKt__MutableCollectionsKt.addAll(ListOf, arrayList2);
                        i9 = i10;
                        it3 = it;
                    } else {
                        it = it3;
                    }
                    ListOf = CollectionsKt__IterablesKt.listOf(new Pair(wordTimestamp, Integer.valueOf(i9)));
                    CollectionsKt__MutableCollectionsKt.addAll(ListOf, arrayList2);
                    i9 = i10;
                    it3 = it;
                }
                th = null;
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                int size3 = arrayList2.size();
                int i18 = 0;
                while (i18 < size3) {
                    Object obj3 = arrayList2.get(i18);
                    i18++;
                    arrayList5.add((WordTimestamp) ((Pair) obj3).first);
                }
                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                int size4 = arrayList2.size();
                int i19 = 0;
                while (i19 < size4) {
                    Object obj4 = arrayList2.get(i19);
                    i19++;
                    arrayList6.add(Integer.valueOf(((Number) ((Pair) obj4).second).intValue()));
                }
                Pair pair = new Pair(arrayList5, arrayList6);
                gapComposer2.updateRememberedValue(pair);
                objRememberedValue5 = pair;
            } else {
                th = null;
            }
            Pair pair2 = (Pair) objRememberedValue5;
            final List list4 = (List) pair2.first;
            List list5 = (List) pair2.second;
            int i20 = i4 & 14;
            boolean z8 = i20 == 4;
            Object objRememberedValue6 = gapComposer2.rememberedValue();
            if (z8 || objRememberedValue6 == neverEqualPolicy) {
                if (str.length() != 0) {
                    arrayList = new ArrayList();
                    BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                    str2 = str;
                    characterInstance.setText(str2);
                    int iFirst = characterInstance.first();
                    int next2 = characterInstance.next();
                    while (true) {
                        int i21 = next2;
                        int i22 = iFirst;
                        iFirst = i21;
                        if (iFirst == -1) {
                            break;
                        }
                        arrayList.add(str2.substring(i22, iFirst));
                        next2 = characterInstance.next();
                    }
                } else {
                    arrayList = EmptyList.INSTANCE;
                    str2 = str;
                }
                objRememberedValue6 = arrayList;
                gapComposer2.updateRememberedValue(objRememberedValue6);
            } else {
                str2 = str;
            }
            List list6 = (List) objRememberedValue6;
            final int size5 = list6.size();
            boolean z9 = i20 == 4;
            ?? RememberedValue = gapComposer2.rememberedValue();
            int[] iArr2 = RememberedValue;
            if (z9 || RememberedValue == neverEqualPolicy) {
                int[] iArr3 = new int[size5];
                int i23 = 0;
                int length2 = 0;
                for (Object obj5 : list6) {
                    int i24 = i23 + 1;
                    if (i23 < 0) {
                        CollectionsKt__IterablesKt.throwIndexOverflow();
                        throw th;
                    }
                    iArr3[i23] = length2;
                    length2 = ((String) obj5).length() + length2;
                    i23 = i24;
                }
                gapComposer2.updateRememberedValue(iArr3);
                iArr2 = iArr3;
            }
            int[] iArr4 = iArr2;
            boolean zChanged = (i8 == 536870912) | (i20 == 4) | gapComposer2.changed(list4) | gapComposer2.changed(list6) | gapComposer2.changed(iArr4);
            Object objRememberedValue7 = gapComposer2.rememberedValue();
            if (zChanged || objRememberedValue7 == neverEqualPolicy) {
                int[] iArr5 = new int[size5];
                for (int i25 = 0; i25 < size5; i25++) {
                    iArr5[i25] = -1;
                }
                int[] iArr6 = new int[size5];
                int[] iArr7 = new int[size5];
                for (int i26 = 0; i26 < size5; i26++) {
                    iArr7[i26] = 1;
                }
                list2 = list5;
                int length3 = 0;
                int i27 = 0;
                int i28 = 0;
                for (Object obj6 : list4) {
                    int i29 = i27 + 1;
                    if (i27 < 0) {
                        CollectionsKt__IterablesKt.throwIndexOverflow();
                        throw th;
                    }
                    List list7 = list6;
                    String strRemoveSuffix = ((WordTimestamp) obj6).text;
                    if (z2) {
                        parcelableSnapshotMutableLongState3 = parcelableSnapshotMutableLongState;
                        if (i27 == 0) {
                            strRemoveSuffix = StringsKt.removePrefix(strRemoveSuffix, "(");
                        }
                        if (i27 == list4.size() - 1) {
                            strRemoveSuffix = StringsKt.removeSuffix(strRemoveSuffix, ")");
                        }
                    } else {
                        parcelableSnapshotMutableLongState3 = parcelableSnapshotMutableLongState;
                    }
                    int i30 = i27;
                    int[] iArr8 = iArr4;
                    int iIndexOf$default = StringsKt.indexOf$default(str2, strRemoveSuffix, length3, false, 4);
                    if (iIndexOf$default != -1) {
                        length3 = strRemoveSuffix.length() + iIndexOf$default;
                        int i31 = i28;
                        while (i31 < size5 && iArr8[i31] < iIndexOf$default) {
                            i31++;
                        }
                        ArrayList arrayList7 = new ArrayList();
                        while (i31 < size5 && iArr8[i31] < length3) {
                            arrayList7.add(Integer.valueOf(i31));
                            i31++;
                        }
                        int size6 = arrayList7.size();
                        int size7 = arrayList7.size();
                        int i32 = 0;
                        int i33 = 0;
                        while (i32 < size7) {
                            Object obj7 = arrayList7.get(i32);
                            i32++;
                            int i34 = i33 + 1;
                            if (i33 < 0) {
                                CollectionsKt__IterablesKt.throwIndexOverflow();
                                throw th;
                            }
                            int iIntValue = ((Number) obj7).intValue();
                            iArr5[iIntValue] = i30;
                            iArr6[iIntValue] = i33;
                            iArr7[iIntValue] = size6;
                            i33 = i34;
                        }
                        if (i31 < size5 && iArr8[i31] == length3 && length3 < str2.length()) {
                            if (str2.charAt(length3) == ' ') {
                                iArr5[i31] = i30;
                                iArr6[i31] = size6;
                                iArr7[i31] = size6 + 1;
                                i31++;
                            }
                        }
                        i28 = i31;
                    }
                    parcelableSnapshotMutableLongState = parcelableSnapshotMutableLongState3;
                    i27 = i29;
                    list6 = list7;
                    iArr4 = iArr8;
                }
                list3 = list6;
                parcelableSnapshotMutableLongState2 = parcelableSnapshotMutableLongState;
                iArr = iArr4;
                Triple triple = new Triple(iArr5, iArr6, iArr7);
                gapComposer2.updateRememberedValue(triple);
                objRememberedValue7 = triple;
            } else {
                list2 = list5;
                list3 = list6;
                parcelableSnapshotMutableLongState2 = parcelableSnapshotMutableLongState;
                iArr = iArr4;
            }
            final Triple triple2 = (Triple) objRememberedValue7;
            boolean zChanged2 = gapComposer2.changed(list4);
            Object objRememberedValue8 = gapComposer2.rememberedValue();
            Object obj8 = objRememberedValue8;
            if (zChanged2 || objRememberedValue8 == neverEqualPolicy) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ArrayList arrayList8 = new ArrayList();
                Iterator it4 = list4.iterator();
                int i35 = 0;
                while (it4.hasNext()) {
                    Object next3 = it4.next();
                    int i36 = i35 + 1;
                    if (i35 < 0) {
                        CollectionsKt__IterablesKt.throwIndexOverflow();
                        throw th;
                    }
                    WordTimestamp wordTimestamp2 = (WordTimestamp) next3;
                    arrayList8.add(Integer.valueOf(i35));
                    if (StringsKt__StringsJVMKt.endsWith(wordTimestamp2.text, "-", false)) {
                        it2 = it4;
                    } else {
                        if (arrayList8.size() > 1) {
                            int size8 = arrayList8.size();
                            long j4 = (long) (((WordTimestamp) list4.get(((Number) CollectionsKt.first((List) arrayList8)).intValue())).startTime * 1000.0d);
                            long j5 = (long) (wordTimestamp2.endTime * 1000.0d);
                            int size9 = arrayList8.size();
                            it2 = it4;
                            int i37 = 0;
                            int i38 = 0;
                            while (i38 < size9) {
                                Object obj9 = arrayList8.get(i38);
                                i38++;
                                int i39 = i37 + 1;
                                if (i37 < 0) {
                                    CollectionsKt__IterablesKt.throwIndexOverflow();
                                    throw th;
                                }
                                ArrayList arrayList9 = arrayList8;
                                long j6 = j4;
                                linkedHashMap.put(Integer.valueOf(((Number) obj9).intValue()), new HyphenGroupWord(i37, size8, i37 == size8 + (-1), j6, j5));
                                i37 = i39;
                                arrayList8 = arrayList9;
                                j4 = j6;
                            }
                        } else {
                            it2 = it4;
                        }
                        arrayList8 = new ArrayList();
                    }
                    it4 = it2;
                    i35 = i36;
                }
                gapComposer2.updateRememberedValue(linkedHashMap);
                obj8 = linkedHashMap;
            }
            final Map map = (Map) obj8;
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f);
            final String str4 = str2;
            final List list8 = list2;
            final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState5 = parcelableSnapshotMutableLongState2;
            final Density density3 = density;
            final List list9 = list3;
            final int[] iArr9 = iArr;
            Function3 function3 = new Function3() { // from class: com.metrolist.music.ui.component.LyricsLineKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj10, Object obj11, Object obj12) {
                    BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = (BoxWithConstraintsScopeImpl) obj10;
                    Composer composer2 = (Composer) obj11;
                    int iIntValue2 = ((Integer) obj12).intValue();
                    boxWithConstraintsScopeImpl.getClass();
                    if ((iIntValue2 & 6) == 0) {
                        iIntValue2 |= ((GapComposer) composer2).changed(boxWithConstraintsScopeImpl) ? 4 : 2;
                    }
                    boolean z10 = true;
                    GapComposer gapComposer3 = (GapComposer) composer2;
                    if (gapComposer3.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                        int iM784getMaxWidthimpl = Constraints.m784getMaxWidthimpl(boxWithConstraintsScopeImpl.constraints);
                        final String str5 = str4;
                        boolean zChanged3 = gapComposer3.changed(str5) | gapComposer3.changed(iM784getMaxWidthimpl);
                        TextStyle textStyle2 = textStyle;
                        boolean zChanged4 = zChanged3 | gapComposer3.changed(textStyle2);
                        Object objRememberedValue9 = gapComposer3.rememberedValue();
                        TextMeasurer textMeasurer = textMeasurerRememberTextMeasurer;
                        NeverEqualPolicy neverEqualPolicy3 = Composer.Companion.Empty;
                        if (zChanged4 || objRememberedValue9 == neverEqualPolicy3) {
                            objRememberedValue9 = TextMeasurer.m737measurewNUYSr0$default(textMeasurer, str5, textStyle2, ConstraintsKt.Constraints$default(iM784getMaxWidthimpl, iM784getMaxWidthimpl, 0, 0, 12), 980);
                            textStyle2 = textStyle2;
                            gapComposer3.updateRememberedValue(objRememberedValue9);
                        }
                        final TextLayoutResult textLayoutResult = (TextLayoutResult) objRememberedValue9;
                        boolean zChanged5 = gapComposer3.changed(str5) | gapComposer3.changed(textStyle2);
                        Object objRememberedValue10 = gapComposer3.rememberedValue();
                        Object obj13 = objRememberedValue10;
                        if (zChanged5 || objRememberedValue10 == neverEqualPolicy3) {
                            List list10 = list9;
                            ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list10, 10));
                            Iterator it5 = list10.iterator();
                            while (it5.hasNext()) {
                                TextMeasurer textMeasurer2 = textMeasurer;
                                arrayList10.add(TextMeasurer.m737measurewNUYSr0$default(textMeasurer2, (String) it5.next(), textStyle2, 0L, 1020));
                                textMeasurer = textMeasurer2;
                            }
                            gapComposer3.updateRememberedValue(arrayList10);
                            obj13 = arrayList10;
                        }
                        final List list11 = (List) obj13;
                        boolean zChanged6 = gapComposer3.changed(str5);
                        Object objRememberedValue11 = gapComposer3.rememberedValue();
                        if (zChanged6 || objRememberedValue11 == neverEqualPolicy3) {
                            int length4 = str5.length();
                            int i40 = 0;
                            while (true) {
                                if (i40 >= length4) {
                                    int i41 = 0;
                                    while (true) {
                                        if (i41 >= str5.length()) {
                                            z10 = false;
                                            break;
                                        }
                                        char cCharAt = str5.charAt(i41);
                                        if (2304 <= cCharAt && cCharAt < 3584) {
                                            break;
                                        }
                                        i41++;
                                    }
                                } else {
                                    byte directionality = Character.getDirectionality(str5.charAt(i40));
                                    if (directionality == 1 || directionality == 2) {
                                        break;
                                    }
                                    i40++;
                                }
                            }
                            objRememberedValue11 = Boolean.valueOf(z10);
                            gapComposer3.updateRememberedValue(objRememberedValue11);
                        }
                        final boolean zBooleanValue = ((Boolean) objRememberedValue11).booleanValue();
                        Modifier modifierM145height3ABfNKs = SizeKt.m145height3ABfNKs(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), density3.mo78toDpu2uoSUM((int) (textLayoutResult.size & 4294967295L)));
                        boolean zChanged7 = gapComposer3.changed(str5);
                        final boolean z11 = z;
                        boolean zChanged8 = zChanged7 | gapComposer3.changed(z11) | gapComposer3.changedInstance(textLayoutResult);
                        final long j7 = j2;
                        boolean zChanged9 = zChanged8 | gapComposer3.changed(j7) | gapComposer3.changed(zBooleanValue);
                        final Triple triple3 = triple2;
                        boolean zChangedInstance = zChanged9 | gapComposer3.changedInstance(triple3);
                        final List list12 = list4;
                        boolean zChangedInstance2 = zChangedInstance | gapComposer3.changedInstance(list12);
                        final float f2 = f;
                        boolean zChanged10 = zChangedInstance2 | gapComposer3.changed(f2);
                        final int i42 = size5;
                        boolean zChanged11 = zChanged10 | gapComposer3.changed(i42);
                        final int[] iArr10 = iArr9;
                        boolean zChangedInstance3 = zChanged11 | gapComposer3.changedInstance(iArr10);
                        final long j8 = j3;
                        boolean zChanged12 = zChangedInstance3 | gapComposer3.changed(j8);
                        final List list13 = list;
                        boolean zChangedInstance4 = zChanged12 | gapComposer3.changedInstance(list13);
                        final List list14 = list8;
                        boolean zChangedInstance5 = zChangedInstance4 | gapComposer3.changedInstance(list14);
                        final Map map2 = map;
                        boolean zChangedInstance6 = zChangedInstance5 | gapComposer3.changedInstance(map2);
                        final int i43 = i;
                        boolean zChanged13 = zChangedInstance6 | gapComposer3.changed(i43) | gapComposer3.changedInstance(list11);
                        Object objRememberedValue12 = gapComposer3.rememberedValue();
                        if (zChanged13 || objRememberedValue12 == neverEqualPolicy3) {
                            final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState6 = parcelableSnapshotMutableLongState5;
                            Function1 function1 = new Function1() { // from class: com.metrolist.music.ui.component.LyricsLineKt$$ExternalSyntheticLambda5
                                /* JADX WARN: Removed duplicated region for block: B:106:0x02f6  */
                                /* JADX WARN: Removed duplicated region for block: B:228:0x06bc A[Catch: all -> 0x069e, TryCatch #9 {all -> 0x069e, blocks: (B:217:0x0663, B:219:0x0687, B:226:0x06ae, B:228:0x06bc, B:233:0x06e4, B:235:0x06ee, B:238:0x06f8), top: B:321:0x0663 }] */
                                /* JADX WARN: Removed duplicated region for block: B:234:0x06ec  */
                                /* JADX WARN: Removed duplicated region for block: B:237:0x06f7  */
                                /* JADX WARN: Removed duplicated region for block: B:298:0x0853  */
                                @Override // kotlin.jvm.functions.Function1
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final Object invoke(Object obj14) throws Throwable {
                                    float[] fArr;
                                    List list15;
                                    float[] fArr2;
                                    Map map3;
                                    int[] iArr11;
                                    Triple triple4;
                                    float f3;
                                    float f4;
                                    Float f5;
                                    float f6;
                                    float f7;
                                    WordTimestamp wordTimestamp3;
                                    ArrayList arrayList11;
                                    float f8;
                                    float fCoerceIn;
                                    float f9;
                                    float fExp;
                                    float f10;
                                    float f11;
                                    float fExp2;
                                    EmojiProcessor emojiProcessor;
                                    long j9;
                                    Float f12;
                                    int i44;
                                    float f13;
                                    float fSin;
                                    float f14;
                                    DrawScope drawScope;
                                    long j10;
                                    int i45;
                                    EmojiProcessor emojiProcessor2;
                                    long j11;
                                    long j12;
                                    int i46;
                                    int i47;
                                    long j13;
                                    TextLayoutResult textLayoutResult2;
                                    EmojiProcessor emojiProcessor3;
                                    long j14;
                                    Triple triple5;
                                    Unit unit;
                                    DrawScope drawScope2;
                                    float f15;
                                    Float f16;
                                    float f17;
                                    float fExp3;
                                    float f18;
                                    float fCoerceIn2;
                                    float f19;
                                    float fExp4;
                                    float f20;
                                    float fCoerceIn3;
                                    TextLayoutResult textLayoutResult3;
                                    Iterator it6;
                                    long j15;
                                    DrawScope drawScope3;
                                    long j16;
                                    DrawScope drawScope4;
                                    long j17;
                                    DrawScope drawScope5;
                                    float fCoerceIn4;
                                    LyricsLineKt$$ExternalSyntheticLambda5 lyricsLineKt$$ExternalSyntheticLambda5 = this;
                                    List list16 = list11;
                                    DrawScope drawScope6 = (DrawScope) obj14;
                                    Float fValueOf = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                                    drawScope6.getClass();
                                    int length5 = str5.length();
                                    Unit unit2 = Unit.INSTANCE;
                                    if (length5 != 0) {
                                        boolean z12 = z11;
                                        TextLayoutResult textLayoutResult4 = textLayoutResult;
                                        long j18 = j7;
                                        if (!z12) {
                                            TextRangeKt.m748drawTextd8rzKo$default(drawScope6, textLayoutResult4, j18, 0L, 252);
                                            return unit2;
                                        }
                                        boolean z13 = zBooleanValue;
                                        Triple triple6 = triple3;
                                        List list17 = list12;
                                        float f21 = f2;
                                        int i48 = i42;
                                        int[] iArr12 = iArr10;
                                        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState7 = parcelableSnapshotMutableLongState6;
                                        long j19 = j8;
                                        if (!z13) {
                                            TextLayoutResult textLayoutResult5 = textLayoutResult4;
                                            long j20 = j19;
                                            DrawScope drawScope7 = drawScope6;
                                            float f22 = 1.0f;
                                            int[] iArr13 = (int[]) triple6.first;
                                            int[] iArr14 = (int[]) triple6.second;
                                            int[] iArr15 = (int[]) triple6.third;
                                            ArrayList arrayList12 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list17, 10));
                                            Iterator it7 = list17.iterator();
                                            while (it7.hasNext()) {
                                                WordTimestamp wordTimestamp4 = (WordTimestamp) it7.next();
                                                long j21 = (long) (wordTimestamp4.startTime * 1000.0d);
                                                Iterator it8 = it7;
                                                DrawScope drawScope8 = drawScope7;
                                                long j22 = (long) (wordTimestamp4.endTime * 1000.0d);
                                                boolean z14 = parcelableSnapshotMutableLongState7.getLongValue() > j22;
                                                long longValue = parcelableSnapshotMutableLongState7.getLongValue();
                                                boolean z15 = j21 <= longValue && longValue <= j22;
                                                if (z14) {
                                                    fCoerceIn3 = f22;
                                                } else if (z15) {
                                                    float longValue2 = parcelableSnapshotMutableLongState7.getLongValue() - j21;
                                                    long j23 = j22 - j21;
                                                    if (j23 < 1) {
                                                        j23 = 1;
                                                    }
                                                    fCoerceIn3 = UuidKt.coerceIn(longValue2 / j23, CropImageView.DEFAULT_ASPECT_RATIO, f22);
                                                } else {
                                                    fCoerceIn3 = CropImageView.DEFAULT_ASPECT_RATIO;
                                                }
                                                arrayList12.add(new Triple(Float.valueOf(fCoerceIn3), wordTimestamp4, Boolean.valueOf(z14)));
                                                drawScope7 = drawScope8;
                                                it7 = it8;
                                                f22 = 1.0f;
                                            }
                                            DrawScope drawScope9 = drawScope7;
                                            List list18 = list13;
                                            float[] fArr3 = new float[list18.size()];
                                            int i49 = 0;
                                            for (Object obj15 : list18) {
                                                int i50 = i49 + 1;
                                                if (i49 < 0) {
                                                    CollectionsKt__IterablesKt.throwIndexOverflow();
                                                    throw null;
                                                }
                                                float longValue3 = parcelableSnapshotMutableLongState7.getLongValue() - ((long) (((WordTimestamp) obj15).startTime * 1000.0d));
                                                if (CropImageView.DEFAULT_ASPECT_RATIO > longValue3 || longValue3 > 750.0f) {
                                                    f20 = CropImageView.DEFAULT_ASPECT_RATIO;
                                                } else if (longValue3 < 125.0f) {
                                                    f20 = longValue3 / 125.0f;
                                                } else {
                                                    f20 = 1.0f - ((longValue3 - 125.0f) / 625.0f);
                                                    if (f20 < CropImageView.DEFAULT_ASPECT_RATIO) {
                                                    }
                                                }
                                                fArr3[i49] = f20;
                                                i49 = i50;
                                            }
                                            MultiParagraph multiParagraph = textLayoutResult5.multiParagraph;
                                            int i51 = multiParagraph.lineCount;
                                            float[] fArr4 = new float[i51];
                                            float[] fArr5 = new float[i51];
                                            int i52 = 0;
                                            while (true) {
                                                fArr = fArr5;
                                                list15 = list14;
                                                fArr2 = fArr4;
                                                map3 = map2;
                                                iArr11 = iArr13;
                                                if (i52 >= i48) {
                                                    break;
                                                }
                                                int i53 = iArr12[i52];
                                                int lineForOffset = multiParagraph.getLineForOffset(i53);
                                                float[] fArr6 = fArr3;
                                                int i54 = iArr11[i52];
                                                int i55 = i52;
                                                int iIntValue3 = i54 != -1 ? ((Number) list15.get(i54)).intValue() : -1;
                                                if (i54 != -1) {
                                                    triple5 = (Triple) arrayList12.get(i54);
                                                    unit = unit2;
                                                    drawScope2 = drawScope9;
                                                } else {
                                                    unit = unit2;
                                                    drawScope2 = drawScope9;
                                                    triple5 = new Triple(fValueOf, null, Boolean.FALSE);
                                                }
                                                float fFloatValue = ((Number) triple5.first).floatValue();
                                                WordTimestamp wordTimestamp5 = (WordTimestamp) triple5.second;
                                                boolean zBooleanValue2 = ((Boolean) triple5.third).booleanValue();
                                                float f23 = iIntValue3 != -1 ? fArr6[iIntValue3] : CropImageView.DEFAULT_ASPECT_RATIO;
                                                HyphenGroupWord hyphenGroupWord = i54 != -1 ? (HyphenGroupWord) map3.get(Integer.valueOf(i54)) : null;
                                                if (hyphenGroupWord != null) {
                                                    int i56 = hyphenGroupWord.pos;
                                                    f16 = fValueOf;
                                                    f17 = fFloatValue;
                                                    f15 = f23;
                                                    float fCoerceIn5 = UuidKt.coerceIn((parcelableSnapshotMutableLongState7.getLongValue() - hyphenGroupWord.groupEndMs) / 600.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                    if (fCoerceIn5 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                                        fExp3 = ((i56 * 0.012f) + 0.06f) * ((float) Math.exp((-2.5f) * fCoerceIn5)) * ((float) Math.cos(10.0f * fCoerceIn5 * 3.1415927f)) * (1.0f - fCoerceIn5);
                                                    } else {
                                                        if (hyphenGroupWord.isLast) {
                                                            f19 = i56 * 0.012f;
                                                            fExp4 = (1.0f - ((1.0f - f17) * (((float) Math.exp((-2.5f) * f17)) * ((float) Math.cos((f17 * 10.0f) * 3.1415927f))))) * 0.06f;
                                                        } else {
                                                            f19 = f17 > CropImageView.DEFAULT_ASPECT_RATIO ? (1.0f - f17) * 0.02f : CropImageView.DEFAULT_ASPECT_RATIO;
                                                            fExp4 = i56 * 0.012f;
                                                        }
                                                        fExp3 = f19 + fExp4;
                                                    }
                                                } else {
                                                    f15 = f23;
                                                    f16 = fValueOf;
                                                    f17 = fFloatValue;
                                                    fExp3 = CropImageView.DEFAULT_ASPECT_RATIO;
                                                }
                                                if (wordTimestamp5 != null) {
                                                    double d3 = wordTimestamp5.startTime * 1000.0d;
                                                    double d4 = (wordTimestamp5.endTime * 1000.0d) - d3;
                                                    double longValue4 = (parcelableSnapshotMutableLongState7.getLongValue() - d3) / (d4 >= 100.0d ? d4 : 100.0d);
                                                    double d5 = iArr14[i55];
                                                    f18 = fExp3;
                                                    double d6 = iArr15[i55];
                                                    fCoerceIn2 = (float) UuidKt.coerceIn((longValue4 - (d5 / d6)) * d6, 0.0d, 1.0d);
                                                } else {
                                                    f18 = fExp3;
                                                    fCoerceIn2 = CropImageView.DEFAULT_ASPECT_RATIO;
                                                }
                                                float fExp5 = (wordTimestamp5 == null || zBooleanValue2 || f17 <= CropImageView.DEFAULT_ASPECT_RATIO) ? CropImageView.DEFAULT_ASPECT_RATIO : ((float) Math.exp(fCoerceIn2 * (-3.0f))) * ((float) Math.sin(fCoerceIn2 * 3.1415927f)) * 0.038f;
                                                Rect boundingBox = textLayoutResult5.getBoundingBox(i53);
                                                fArr[lineForOffset] = ((((fExp5 * 0.3f) + (((f15 * 0.025f) + 1.0f) + f18)) - 1.0f) * (boundingBox.right - boundingBox.left)) + fArr[lineForOffset];
                                                i52 = i55 + 1;
                                                fArr5 = fArr;
                                                fArr4 = fArr2;
                                                iArr13 = iArr11;
                                                fArr3 = fArr6;
                                                unit2 = unit;
                                                drawScope9 = drawScope2;
                                                fValueOf = f16;
                                            }
                                            float[] fArr7 = fArr3;
                                            Float f24 = fValueOf;
                                            Unit unit3 = unit2;
                                            DrawScope drawScope10 = drawScope9;
                                            int i57 = 0;
                                            while (i57 < i48) {
                                                int i58 = iArr12[i57];
                                                int lineForOffset2 = multiParagraph.getLineForOffset(i58);
                                                Rect boundingBox2 = textLayoutResult5.getBoundingBox(i58);
                                                float f25 = boundingBox2.bottom;
                                                float f26 = boundingBox2.right;
                                                float f27 = boundingBox2.top;
                                                float f28 = boundingBox2.left;
                                                MultiParagraph multiParagraph2 = multiParagraph;
                                                int i59 = iArr11[i57];
                                                int iIntValue4 = i59 != -1 ? ((Number) list15.get(i59)).intValue() : -1;
                                                TextLayoutResult textLayoutResult6 = textLayoutResult5;
                                                List list19 = list15;
                                                int i60 = i43;
                                                float f29 = i60 == 3 ? (-fArr[lineForOffset2]) / 2.0f : i60 == 2 ? -fArr[lineForOffset2] : CropImageView.DEFAULT_ASPECT_RATIO;
                                                if (i59 != -1) {
                                                    triple4 = (Triple) arrayList12.get(i59);
                                                    f3 = f29;
                                                    f4 = f27;
                                                    f5 = f24;
                                                } else {
                                                    f3 = f29;
                                                    f4 = f27;
                                                    f5 = f24;
                                                    triple4 = new Triple(f5, null, Boolean.FALSE);
                                                }
                                                float fFloatValue2 = ((Number) triple4.first).floatValue();
                                                WordTimestamp wordTimestamp6 = (WordTimestamp) triple4.second;
                                                boolean zBooleanValue3 = ((Boolean) triple4.third).booleanValue();
                                                float f30 = iIntValue4 != -1 ? fArr7[iIntValue4] : CropImageView.DEFAULT_ASPECT_RATIO;
                                                float f31 = f30 * 0.025f;
                                                float f32 = f30 * 0.015f;
                                                if (wordTimestamp6 != null) {
                                                    arrayList11 = arrayList12;
                                                    f8 = f31;
                                                    double d7 = wordTimestamp6.startTime * 1000.0d;
                                                    double d8 = (wordTimestamp6.endTime * 1000.0d) - d7;
                                                    if (d8 < 100.0d) {
                                                        d8 = 100.0d;
                                                    }
                                                    f7 = f32;
                                                    wordTimestamp3 = wordTimestamp6;
                                                    double longValue5 = (parcelableSnapshotMutableLongState7.getLongValue() - d7) / d8;
                                                    double d9 = iArr14[i57];
                                                    f6 = fFloatValue2;
                                                    double d10 = iArr15[i57];
                                                    fCoerceIn = (float) UuidKt.coerceIn((longValue5 - (d9 / d10)) * d10, 0.0d, 1.0d);
                                                } else {
                                                    f6 = fFloatValue2;
                                                    f7 = f32;
                                                    wordTimestamp3 = wordTimestamp6;
                                                    arrayList11 = arrayList12;
                                                    f8 = f31;
                                                    fCoerceIn = CropImageView.DEFAULT_ASPECT_RATIO;
                                                }
                                                if (wordTimestamp3 != null && !zBooleanValue3) {
                                                    int i61 = (f6 > 0.001f ? 1 : (f6 == 0.001f ? 0 : -1));
                                                }
                                                HyphenGroupWord hyphenGroupWord2 = i59 != -1 ? (HyphenGroupWord) map3.get(Integer.valueOf(i59)) : null;
                                                if (hyphenGroupWord2 != null) {
                                                    int i62 = hyphenGroupWord2.pos;
                                                    f9 = fCoerceIn;
                                                    float fCoerceIn6 = UuidKt.coerceIn((parcelableSnapshotMutableLongState7.getLongValue() - hyphenGroupWord2.groupEndMs) / 600.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                    if (fCoerceIn6 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                                        fExp = (1.0f - fCoerceIn6) * ((float) Math.cos(fCoerceIn6 * 5.0f * 3.1415927f)) * ((i62 * 0.012f) + 0.06f) * ((float) Math.exp((-3.5f) * fCoerceIn6));
                                                    } else if (hyphenGroupWord2.isLast) {
                                                        fExp = ((1.0f - ((1.0f - f6) * (((float) Math.exp((-3.5f) * f6)) * ((float) Math.cos((f6 * 5.0f) * 3.1415927f))))) * 0.06f) + (i62 * 0.012f);
                                                    } else {
                                                        fExp = (f6 > CropImageView.DEFAULT_ASPECT_RATIO ? (1.0f - f6) * 0.02f : CropImageView.DEFAULT_ASPECT_RATIO) + (i62 * 0.012f);
                                                    }
                                                    f10 = fExp;
                                                } else {
                                                    f9 = fCoerceIn;
                                                    fExp = CropImageView.DEFAULT_ASPECT_RATIO;
                                                    f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                                                }
                                                if (wordTimestamp3 == null || zBooleanValue3 || f6 <= CropImageView.DEFAULT_ASPECT_RATIO) {
                                                    f11 = f10;
                                                    fExp2 = CropImageView.DEFAULT_ASPECT_RATIO;
                                                } else {
                                                    f11 = f10;
                                                    fExp2 = ((float) Math.exp(f9 * (-3.0f))) * ((float) Math.sin(f9 * 3.1415927f)) * 0.038f;
                                                }
                                                float f33 = (fExp2 * 0.3f) + f8 + 1.0f + fExp;
                                                float f34 = f7 + 1.0f + f11 + fExp2;
                                                EmojiProcessor drawContext = drawScope10.getDrawContext();
                                                Map map4 = map3;
                                                long jM831getSizeNHjbRc = drawContext.m831getSizeNHjbRc();
                                                drawContext.getCanvas().save();
                                                try {
                                                    DrawResult drawResult = (DrawResult) drawContext.mSpanFactory;
                                                    if (hyphenGroupWord2 != null) {
                                                        f12 = f5;
                                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                                        long longValue6 = parcelableSnapshotMutableLongState7.getLongValue();
                                                        i44 = lineForOffset2;
                                                        f13 = f25;
                                                        emojiProcessor = drawContext;
                                                        try {
                                                            float fCoerceIn7 = UuidKt.coerceIn((hyphenGroupWord2.groupEndMs - longValue6) / 200.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f) * UuidKt.coerceIn((longValue6 - hyphenGroupWord2.groupStartMs) / 200.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                            if (fCoerceIn7 > 0.01f) {
                                                                fSin = ((float) Math.sin((jCurrentTimeMillis * 0.006f) + (i57 * 0.4f))) * 3.24f * fCoerceIn7;
                                                            }
                                                            drawResult.translate(f3 + fArr2[i44] + f28, f4 + fSin);
                                                            if (i59 != -1) {
                                                                drawResult.m403scale0AR0LA0(f33, f34, (Float.floatToRawIntBits(f13 - f4) & 4294967295L) | (Float.floatToRawIntBits((f26 - f28) / 2.0f) << 32));
                                                            }
                                                            f14 = (!zBooleanValue3 || f9 > 0.99f) ? 1.0f : ((1.0f - f21) * f6) + f21;
                                                            TextLayoutResult textLayoutResult7 = (TextLayoutResult) list16.get(i57);
                                                            if (i59 == -1) {
                                                                f14 = f21;
                                                            }
                                                            long j24 = j20;
                                                            drawScope = drawScope10;
                                                            f24 = f12;
                                                            ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState8 = parcelableSnapshotMutableLongState7;
                                                            float f35 = f21;
                                                            j9 = jM831getSizeNHjbRc;
                                                            j10 = j24;
                                                            try {
                                                                TextRangeKt.m748drawTextd8rzKo$default(drawScope, textLayoutResult7, ColorKt.Color(Color.m485getRedimpl(j24), Color.m484getGreenimpl(j24), Color.m482getBlueimpl(j24), f14, Color.m483getColorSpaceimpl(j24)), 0L, 252);
                                                                if (!zBooleanValue3 || f9 <= CropImageView.DEFAULT_ASPECT_RATIO || f9 >= 1.0f) {
                                                                    i45 = i57;
                                                                } else {
                                                                    float f36 = f26 - f28;
                                                                    float f37 = f36 * f9;
                                                                    float f38 = f36 * 0.45f;
                                                                    float f39 = f38 < 1.0f ? 1.0f : f38;
                                                                    float f40 = f37 - f39;
                                                                    float f41 = f40 < CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : f40;
                                                                    if (f41 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                                                        float f42 = f13 - f4;
                                                                        try {
                                                                            EmojiProcessor drawContext2 = drawScope.getDrawContext();
                                                                            long jM831getSizeNHjbRc2 = drawContext2.m831getSizeNHjbRc();
                                                                            drawContext2.getCanvas().save();
                                                                            try {
                                                                                ((DrawResult) drawContext2.mSpanFactory).m401clipRectN_I0leg(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f41, f42, 1);
                                                                                emojiProcessor2 = emojiProcessor;
                                                                                j14 = jM831getSizeNHjbRc2;
                                                                                try {
                                                                                    TextRangeKt.m748drawTextd8rzKo$default(drawScope, (TextLayoutResult) list16.get(i57), j10, 0L, 252);
                                                                                    j11 = j10;
                                                                                    try {
                                                                                        drawContext2.getCanvas().restore();
                                                                                        drawContext2.m832setSizeuvyYCjk(j14);
                                                                                    } catch (Throwable th2) {
                                                                                        th = th2;
                                                                                        emojiProcessor = emojiProcessor2;
                                                                                    }
                                                                                } catch (Throwable th3) {
                                                                                    th = th3;
                                                                                    emojiProcessor3 = drawContext2;
                                                                                    emojiProcessor3.getCanvas().restore();
                                                                                    emojiProcessor3.m832setSizeuvyYCjk(j14);
                                                                                    throw th;
                                                                                }
                                                                            } catch (Throwable th4) {
                                                                                th = th4;
                                                                                emojiProcessor3 = drawContext2;
                                                                                j14 = jM831getSizeNHjbRc2;
                                                                            }
                                                                        } catch (Throwable th5) {
                                                                            th = th5;
                                                                        }
                                                                    } else {
                                                                        emojiProcessor2 = emojiProcessor;
                                                                        j11 = j10;
                                                                    }
                                                                    int i63 = 0;
                                                                    while (i63 < 12) {
                                                                        float f43 = i63;
                                                                        float f44 = ((f43 * f39) / 12.0f) + f41;
                                                                        int i64 = i63 + 1;
                                                                        float f45 = ((i64 * f39) / 12.0f) + f41 + 0.5f;
                                                                        float f46 = f45 > f37 ? f37 : f45;
                                                                        if (f46 > f44) {
                                                                            float f47 = f13 - f4;
                                                                            EmojiProcessor drawContext3 = drawScope.getDrawContext();
                                                                            long jM831getSizeNHjbRc3 = drawContext3.m831getSizeNHjbRc();
                                                                            drawContext3.getCanvas().save();
                                                                            try {
                                                                                ((DrawResult) drawContext3.mSpanFactory).m401clipRectN_I0leg(f44, CropImageView.DEFAULT_ASPECT_RATIO, f46, f47, 1);
                                                                                textLayoutResult2 = (TextLayoutResult) list16.get(i57);
                                                                                i46 = i57;
                                                                                i47 = i64;
                                                                                j13 = jM831getSizeNHjbRc3;
                                                                                j12 = j11;
                                                                            } catch (Throwable th6) {
                                                                                th = th6;
                                                                                j13 = jM831getSizeNHjbRc3;
                                                                            }
                                                                            try {
                                                                                TextRangeKt.m748drawTextd8rzKo$default(drawScope, textLayoutResult2, ColorKt.Color(Color.m485getRedimpl(j11), Color.m484getGreenimpl(j11), Color.m482getBlueimpl(j11), 1.0f - ((f43 + 0.5f) / 12.0f), Color.m483getColorSpaceimpl(j11)), 0L, 252);
                                                                                drawContext3.getCanvas().restore();
                                                                                drawContext3.m832setSizeuvyYCjk(j13);
                                                                            } catch (Throwable th7) {
                                                                                th = th7;
                                                                                drawContext3.getCanvas().restore();
                                                                                drawContext3.m832setSizeuvyYCjk(j13);
                                                                                throw th;
                                                                            }
                                                                        } else {
                                                                            j12 = j11;
                                                                            i46 = i57;
                                                                            i47 = i64;
                                                                        }
                                                                        i63 = i47;
                                                                        j11 = j12;
                                                                        i57 = i46;
                                                                    }
                                                                    j10 = j11;
                                                                    i45 = i57;
                                                                    emojiProcessor = emojiProcessor2;
                                                                }
                                                                IntIntPair$$ExternalSyntheticOutline0.m(emojiProcessor, j9);
                                                                fArr2[i44] = ((f33 - 1.0f) * (f26 - f28)) + fArr2[i44];
                                                                i57 = i45 + 1;
                                                                lyricsLineKt$$ExternalSyntheticLambda5 = this;
                                                                drawScope10 = drawScope;
                                                                f21 = f35;
                                                                parcelableSnapshotMutableLongState7 = parcelableSnapshotMutableLongState8;
                                                                multiParagraph = multiParagraph2;
                                                                textLayoutResult5 = textLayoutResult6;
                                                                list15 = list19;
                                                                arrayList12 = arrayList11;
                                                                map3 = map4;
                                                                j20 = j10;
                                                            } catch (Throwable th8) {
                                                                th = th8;
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            j9 = jM831getSizeNHjbRc;
                                                            IntIntPair$$ExternalSyntheticOutline0.m(emojiProcessor, j9);
                                                            throw th;
                                                        }
                                                    } else {
                                                        f12 = f5;
                                                        i44 = lineForOffset2;
                                                        f13 = f25;
                                                        emojiProcessor = drawContext;
                                                    }
                                                    fSin = CropImageView.DEFAULT_ASPECT_RATIO;
                                                    drawResult.translate(f3 + fArr2[i44] + f28, f4 + fSin);
                                                    if (i59 != -1) {
                                                    }
                                                    if (zBooleanValue3) {
                                                        TextLayoutResult textLayoutResult72 = (TextLayoutResult) list16.get(i57);
                                                        if (i59 == -1) {
                                                        }
                                                        long j242 = j20;
                                                        drawScope = drawScope10;
                                                        f24 = f12;
                                                        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState82 = parcelableSnapshotMutableLongState7;
                                                        float f352 = f21;
                                                        j9 = jM831getSizeNHjbRc;
                                                        j10 = j242;
                                                        TextRangeKt.m748drawTextd8rzKo$default(drawScope, textLayoutResult72, ColorKt.Color(Color.m485getRedimpl(j242), Color.m484getGreenimpl(j242), Color.m482getBlueimpl(j242), f14, Color.m483getColorSpaceimpl(j242)), 0L, 252);
                                                        if (zBooleanValue3) {
                                                            i45 = i57;
                                                        }
                                                        IntIntPair$$ExternalSyntheticOutline0.m(emojiProcessor, j9);
                                                        fArr2[i44] = ((f33 - 1.0f) * (f26 - f28)) + fArr2[i44];
                                                        i57 = i45 + 1;
                                                        lyricsLineKt$$ExternalSyntheticLambda5 = this;
                                                        drawScope10 = drawScope;
                                                        f21 = f352;
                                                        parcelableSnapshotMutableLongState7 = parcelableSnapshotMutableLongState82;
                                                        multiParagraph = multiParagraph2;
                                                        textLayoutResult5 = textLayoutResult6;
                                                        list15 = list19;
                                                        arrayList12 = arrayList11;
                                                        map3 = map4;
                                                        j20 = j10;
                                                    }
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    emojiProcessor = drawContext;
                                                }
                                                IntIntPair$$ExternalSyntheticOutline0.m(emojiProcessor, j9);
                                                throw th;
                                            }
                                            return unit3;
                                        }
                                        int[] iArr16 = (int[]) triple6.first;
                                        ArrayList arrayList13 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list17, 10));
                                        Iterator it9 = list17.iterator();
                                        while (it9.hasNext()) {
                                            WordTimestamp wordTimestamp7 = (WordTimestamp) it9.next();
                                            Iterator it10 = it9;
                                            TextLayoutResult textLayoutResult8 = textLayoutResult4;
                                            long j25 = (long) (wordTimestamp7.startTime * 1000.0d);
                                            long j26 = (long) (wordTimestamp7.endTime * 1000.0d);
                                            boolean z16 = parcelableSnapshotMutableLongState7.getLongValue() > j26;
                                            long longValue7 = parcelableSnapshotMutableLongState7.getLongValue();
                                            boolean z17 = j25 <= longValue7 && longValue7 <= j26;
                                            if (z16) {
                                                fCoerceIn4 = 1.0f;
                                            } else if (z17) {
                                                float longValue8 = parcelableSnapshotMutableLongState7.getLongValue() - j25;
                                                long j27 = j26 - j25;
                                                if (j27 < 1) {
                                                    j27 = 1;
                                                }
                                                fCoerceIn4 = UuidKt.coerceIn(longValue8 / j27, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                            } else {
                                                fCoerceIn4 = CropImageView.DEFAULT_ASPECT_RATIO;
                                            }
                                            arrayList13.add(new Triple(Float.valueOf(fCoerceIn4), Boolean.valueOf(z16), Boolean.valueOf(z17)));
                                            it9 = it10;
                                            textLayoutResult4 = textLayoutResult8;
                                        }
                                        long j28 = j19;
                                        DrawScope drawScope11 = drawScope6;
                                        float f48 = 1.0f;
                                        TextLayoutResult textLayoutResult9 = textLayoutResult4;
                                        TextRangeKt.m748drawTextd8rzKo$default(drawScope11, textLayoutResult9, ColorKt.Color(Color.m485getRedimpl(j18), Color.m484getGreenimpl(j18), Color.m482getBlueimpl(j18), f21, Color.m483getColorSpaceimpl(j18)), 0L, 252);
                                        Iterator it11 = CollectionsKt__IterablesKt.getIndices(list17).iterator();
                                        while (((IntProgressionIterator) it11).hasNext) {
                                            int iNextInt = ((IntIterator) it11).nextInt();
                                            Triple triple7 = (Triple) arrayList13.get(iNextInt);
                                            float fFloatValue3 = ((Number) triple7.first).floatValue();
                                            boolean zBooleanValue4 = ((Boolean) triple7.second).booleanValue();
                                            boolean zBooleanValue5 = ((Boolean) triple7.third).booleanValue();
                                            float fMax = Float.MIN_VALUE;
                                            int[] iArr17 = iArr16;
                                            ArrayList arrayList14 = arrayList13;
                                            float f49 = f48;
                                            float fMin = Float.MAX_VALUE;
                                            float f50 = Float.MAX_VALUE;
                                            int i65 = 0;
                                            boolean z18 = false;
                                            float fMax2 = Float.MIN_VALUE;
                                            while (i65 < i48) {
                                                int i66 = i65;
                                                if (iArr17[i66] == iNextInt) {
                                                    Rect boundingBox3 = textLayoutResult9.getBoundingBox(iArr12[i66]);
                                                    drawScope5 = drawScope11;
                                                    float fMin2 = Math.min(f50, boundingBox3.left);
                                                    fMax = Math.max(fMax, boundingBox3.right);
                                                    fMin = Math.min(fMin, boundingBox3.top);
                                                    fMax2 = Math.max(fMax2, boundingBox3.bottom);
                                                    f50 = fMin2;
                                                    z18 = true;
                                                } else {
                                                    drawScope5 = drawScope11;
                                                }
                                                i65 = i66 + 1;
                                                drawScope11 = drawScope5;
                                            }
                                            DrawScope drawScope12 = drawScope11;
                                            if (z18) {
                                                if (zBooleanValue4) {
                                                    EmojiProcessor drawContext4 = drawScope12.getDrawContext();
                                                    long jM831getSizeNHjbRc4 = drawContext4.m831getSizeNHjbRc();
                                                    drawContext4.getCanvas().save();
                                                    try {
                                                        ((DrawResult) drawContext4.mSpanFactory).m401clipRectN_I0leg(f50, fMin, fMax, fMax2, 1);
                                                        it6 = it11;
                                                        drawScope4 = drawScope12;
                                                        j17 = jM831getSizeNHjbRc4;
                                                        long j29 = j28;
                                                        try {
                                                            TextRangeKt.m748drawTextd8rzKo$default(drawScope4, textLayoutResult9, j29, 0L, 252);
                                                            j16 = j29;
                                                            IntIntPair$$ExternalSyntheticOutline0.m(drawContext4, j17);
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            IntIntPair$$ExternalSyntheticOutline0.m(drawContext4, j17);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th12) {
                                                        th = th12;
                                                        j17 = jM831getSizeNHjbRc4;
                                                    }
                                                } else {
                                                    float f51 = fMin;
                                                    float f52 = fMax;
                                                    float f53 = f50;
                                                    it6 = it11;
                                                    float f54 = fMax2;
                                                    j16 = j28;
                                                    drawScope4 = drawScope12;
                                                    if (zBooleanValue5 && fFloatValue3 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                                        EmojiProcessor drawContext5 = drawScope4.getDrawContext();
                                                        long jM831getSizeNHjbRc5 = drawContext5.m831getSizeNHjbRc();
                                                        drawContext5.getCanvas().save();
                                                        try {
                                                            ((DrawResult) drawContext5.mSpanFactory).m401clipRectN_I0leg(f53, f51, f52, f54, 1);
                                                            j15 = j16;
                                                            TextRangeKt.m748drawTextd8rzKo$default(drawScope4, textLayoutResult9, ColorKt.Color(Color.m485getRedimpl(j16), Color.m484getGreenimpl(j16), Color.m482getBlueimpl(j16), ((f49 - f21) * fFloatValue3) + f21, Color.m483getColorSpaceimpl(j16)), 0L, 252);
                                                            textLayoutResult3 = textLayoutResult9;
                                                            drawScope3 = drawScope4;
                                                        } finally {
                                                            IntIntPair$$ExternalSyntheticOutline0.m(drawContext5, jM831getSizeNHjbRc5);
                                                        }
                                                    }
                                                }
                                                textLayoutResult3 = textLayoutResult9;
                                                j15 = j16;
                                                drawScope3 = drawScope4;
                                            } else {
                                                textLayoutResult3 = textLayoutResult9;
                                                it6 = it11;
                                                j15 = j28;
                                                drawScope3 = drawScope12;
                                            }
                                            it11 = it6;
                                            drawScope11 = drawScope3;
                                            textLayoutResult9 = textLayoutResult3;
                                            f48 = f49;
                                            arrayList13 = arrayList14;
                                            j28 = j15;
                                            iArr16 = iArr17;
                                        }
                                    }
                                    return unit2;
                                }
                            };
                            gapComposer3.updateRememberedValue(function1);
                            objRememberedValue12 = function1;
                        }
                        ImageKt.Canvas(0, gapComposer3, modifierM145height3ABfNKs, (Function1) objRememberedValue12);
                    } else {
                        gapComposer3.skipToGroupEnd();
                    }
                    return Unit.INSTANCE;
                }
            };
            gapComposer = gapComposer2;
            OffsetKt.BoxWithConstraints(modifierFillMaxWidth, null, Expect_jvmKt.rememberComposableLambda(1953331946, function3, gapComposer), gapComposer, 3078, 6);
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(str, list, z, function0, j, playerConnection, textStyle, j2, j3, z2, f, i, i2) { // from class: com.metrolist.music.ui.component.LyricsLineKt$$ExternalSyntheticLambda4
                public final /* synthetic */ String f$0;
                public final /* synthetic */ List f$1;
                public final /* synthetic */ float f$10;
                public final /* synthetic */ int f$11;
                public final /* synthetic */ boolean f$2;
                public final /* synthetic */ Function0 f$3;
                public final /* synthetic */ long f$4;
                public final /* synthetic */ PlayerConnection f$5;
                public final /* synthetic */ TextStyle f$6;
                public final /* synthetic */ long f$7;
                public final /* synthetic */ long f$8;
                public final /* synthetic */ boolean f$9;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj10, Object obj11) throws Throwable {
                    ((Integer) obj11).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(262145);
                    MenuKt.m1497WordLevelLyricsFe2fZg(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, (Composer) obj10, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void YouTubeGridItem(final YTItem yTItem, final Modifier modifier, CoroutineScope coroutineScope, Function3 function3, float f, boolean z, boolean z2, boolean z3, Composer composer, final int i, final int i2) {
        int i3;
        float f2;
        final boolean z4;
        int i4;
        boolean z5;
        int i5;
        boolean z6;
        GapComposer gapComposer;
        final CoroutineScope coroutineScope2;
        final float f3;
        final boolean z7;
        final boolean z8;
        final Function3 function32;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        int i6;
        CoroutineScope coroutineScope3;
        Function3 function33;
        float f4;
        boolean z9;
        yTItem.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-399972867);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changedInstance(yTItem) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer2.changed(modifier) ? 32 : 16;
        }
        int i7 = i3 | 3072;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                f2 = f;
                int i8 = gapComposer2.changed(f2) ? 16384 : 8192;
                i7 |= i8;
            } else {
                f2 = f;
            }
            i7 |= i8;
        } else {
            f2 = f;
        }
        int i9 = i2 & 32;
        if (i9 != 0) {
            i7 |= 196608;
        } else {
            if ((196608 & i) == 0) {
                z4 = z;
                i7 |= gapComposer2.changed(z4) ? 131072 : 65536;
            }
            i4 = i2 & 64;
            if (i4 == 0) {
                i7 |= 1572864;
            } else {
                if ((1572864 & i) == 0) {
                    z5 = z2;
                    i7 |= gapComposer2.changed(z5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                }
                i5 = i2 & 128;
                if (i5 == 0) {
                    if ((12582912 & i) == 0) {
                        z6 = z3;
                        i7 |= gapComposer2.changed(z6) ? 8388608 : 4194304;
                    }
                    if (gapComposer2.shouldExecute(i7 & 1, (4793363 & i7) == 4793362)) {
                        gapComposer = gapComposer2;
                        gapComposer.skipToGroupEnd();
                        coroutineScope2 = coroutineScope;
                        f3 = f2;
                        z7 = z5;
                        z8 = z6;
                        function32 = function3;
                    } else {
                        gapComposer2.startDefaults();
                        if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                            CoroutineScope coroutineScope4 = (i2 & 4) != 0 ? null : coroutineScope;
                            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(1514801319, new ItemsKt$$ExternalSyntheticLambda11(yTItem, (byte) 0), gapComposer2);
                            if ((i2 & 16) != 0) {
                                f2 = yTItem instanceof SongItem ? 1.7777778f : 1.0f;
                                i7 &= -57345;
                            }
                            if (i9 != 0) {
                                z4 = false;
                            }
                            if (i4 != 0) {
                                z5 = false;
                            }
                            i6 = i7;
                            coroutineScope3 = coroutineScope4;
                            function33 = composableLambdaImplRememberComposableLambda;
                            f4 = f2;
                            z9 = i5 != 0 ? false : z6;
                        } else {
                            gapComposer2.skipToGroupEnd();
                            if ((i2 & 16) != 0) {
                                i7 &= -57345;
                            }
                            function33 = function3;
                            i6 = i7;
                            f4 = f2;
                            z9 = z6;
                            coroutineScope3 = coroutineScope;
                        }
                        gapComposer2.endDefaults();
                        int i10 = i6 >> 3;
                        gapComposer = gapComposer2;
                        GridItem(modifier, Expect_jvmKt.rememberComposableLambda(-1401732586, new StringsKt__StringsKt$$ExternalSyntheticLambda1((Object) yTItem, z4, (byte) 4), gapComposer2), Expect_jvmKt.rememberComposableLambda(-2085962891, new MainActivity$$ExternalSyntheticLambda0((byte) 8, yTItem), gapComposer2), function33, Expect_jvmKt.rememberComposableLambda(568743314, new ItemsKt$$ExternalSyntheticLambda5(yTItem, z4, z5, (byte) 1), gapComposer2), f4, z9, gapComposer, ((i6 << 3) & 458752) | (i10 & 14) | 25008 | (i6 & 7168) | (i10 & 3670016), 0);
                        coroutineScope2 = coroutineScope3;
                        z7 = z5;
                        function32 = function33;
                        f3 = f4;
                        z8 = z9;
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                MenuKt.YouTubeGridItem(yTItem, modifier, coroutineScope2, function32, f3, z4, z7, z8, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                                return Unit.INSTANCE;
                            }
                        };
                        return;
                    }
                    return;
                }
                i7 |= 12582912;
                z6 = z3;
                if (gapComposer2.shouldExecute(i7 & 1, (4793363 & i7) == 4793362)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            z5 = z2;
            i5 = i2 & 128;
            if (i5 == 0) {
            }
            z6 = z3;
            if (gapComposer2.shouldExecute(i7 & 1, (4793363 & i7) == 4793362)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        z4 = z;
        i4 = i2 & 64;
        if (i4 == 0) {
        }
        z5 = z2;
        i5 = i2 & 128;
        if (i5 == 0) {
        }
        z6 = z3;
        if (gapComposer2.shouldExecute(i7 & 1, (4793363 & i7) == 4793362)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void YouTubeListItem(final YTItem yTItem, Modifier modifier, boolean z, boolean z2, boolean z3, boolean z4, Integer num, final ComposableLambdaImpl composableLambdaImpl, Function3 function3, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        int i5;
        int i6;
        final boolean z5;
        int i7;
        int i8;
        boolean z6;
        int i9;
        int i10;
        int i11;
        int i12;
        final boolean z7;
        final Function3 function32;
        final Modifier modifier3;
        final boolean z8;
        final boolean z9;
        final boolean z10;
        final Integer num2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        yTItem.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(52375957);
        if ((i & 6) == 0) {
            i3 = (gapComposer.changedInstance(yTItem) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= gapComposer.changed(modifier2) ? 32 : 16;
            }
            i4 = i3 | 384;
            i5 = i2 & 8;
            if (i5 == 0) {
                i4 = i3 | 3456;
            } else {
                if ((i & 3072) == 0) {
                    i4 |= gapComposer.changed(z) ? 2048 : 1024;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    i4 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        z5 = z2;
                        i4 |= gapComposer.changed(z5) ? 16384 : 8192;
                    }
                    i7 = i2 & 32;
                    if (i7 == 0) {
                        i4 |= 196608;
                    } else {
                        if ((196608 & i) == 0) {
                            i4 |= gapComposer.changed(z3) ? 131072 : 65536;
                        }
                        i8 = i2 & 64;
                        if (i8 != 0) {
                            i4 |= 1572864;
                        } else {
                            if ((1572864 & i) == 0) {
                                z6 = z4;
                                i4 |= gapComposer.changed(z6) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                            }
                            i9 = i2 & 128;
                            if (i9 == 0) {
                                i4 |= 12582912;
                            } else {
                                if ((i & 12582912) == 0) {
                                    i10 = i9;
                                    i4 |= gapComposer.changed(num) ? 8388608 : 4194304;
                                }
                                if ((i & 100663296) == 0) {
                                    i4 |= gapComposer.changedInstance(composableLambdaImpl) ? 67108864 : 33554432;
                                }
                                i11 = i2 & 512;
                                if (i11 == 0) {
                                    if ((i & 805306368) == 0) {
                                        i12 = i11;
                                        i4 |= gapComposer.changedInstance(function3) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                                    }
                                    byte b = 1;
                                    if (gapComposer.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378)) {
                                        gapComposer.skipToGroupEnd();
                                        z7 = z3;
                                        function32 = function3;
                                        modifier3 = modifier2;
                                        z8 = z5;
                                        z9 = z6;
                                        z10 = z;
                                        num2 = num;
                                    } else {
                                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                        final Modifier modifier4 = i13 != 0 ? companion : modifier2;
                                        final boolean z11 = i5 != 0 ? false : z;
                                        if (i6 != 0) {
                                            z5 = false;
                                        }
                                        final boolean z12 = i7 != 0 ? false : z3;
                                        if (i8 != 0) {
                                            z6 = true;
                                        }
                                        final Integer num3 = i10 != 0 ? null : num;
                                        final Function3 function3RememberComposableLambda = i12 != 0 ? Expect_jvmKt.rememberComposableLambda(355673515, new ItemsKt$$ExternalSyntheticLambda11(yTItem, b), gapComposer) : function3;
                                        DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = UtilsKt.rememberPreference(PreferenceKeysKt.SwipeToSongKey, Boolean.FALSE, gapComposer, 48);
                                        final Map map = (Map) gapComposer.consume(MainActivityKt.LocalArtistNameAliases);
                                        final String strM = IntIntPair$$ExternalSyntheticOutline0.m(ServerSentEventKt.SPACE, MathKt.stringResource(R.string.and, gapComposer), ServerSentEventKt.SPACE);
                                        boolean z13 = z6;
                                        ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(930245334, new Function2() { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda17
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) throws IOException {
                                                String title;
                                                String strResolve;
                                                String strJoinToArtistString;
                                                Composer composer2 = (Composer) obj;
                                                int iIntValue = ((Integer) obj2).intValue();
                                                GapComposer gapComposer2 = (GapComposer) composer2;
                                                if (gapComposer2.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                    YTItem yTItem2 = yTItem;
                                                    boolean z14 = yTItem2 instanceof ArtistItem;
                                                    Map map2 = map;
                                                    if (z14) {
                                                        ArtistNameAliases artistNameAliases = ArtistNameAliases.INSTANCE;
                                                        ArtistItem artistItem = (ArtistItem) yTItem2;
                                                        title = ArtistNameAliases.resolve(artistItem.id, artistItem.title, map2);
                                                    } else {
                                                        title = yTItem2.getTitle();
                                                    }
                                                    if (yTItem2 != null) {
                                                        boolean z15 = yTItem2 instanceof SongItem;
                                                        String str = strM;
                                                        Integer num4 = num3;
                                                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                        String strMakeTimeString = null;
                                                        String strJoinByBullet = null;
                                                        String strResolve2 = null;
                                                        String strResolve3 = null;
                                                        if (z15) {
                                                            gapComposer2.startReplaceGroup(612579326);
                                                            SongItem songItem = (SongItem) yTItem2;
                                                            List list = songItem.artists;
                                                            boolean zChangedInstance = gapComposer2.changedInstance(map2);
                                                            Object objRememberedValue = gapComposer2.rememberedValue();
                                                            Object obj3 = objRememberedValue;
                                                            if (zChangedInstance || objRememberedValue == neverEqualPolicy) {
                                                                QueueKt$$ExternalSyntheticLambda40 queueKt$$ExternalSyntheticLambda40 = new QueueKt$$ExternalSyntheticLambda40(map2, (byte) 1);
                                                                gapComposer2.updateRememberedValue(queueKt$$ExternalSyntheticLambda40);
                                                                obj3 = queueKt$$ExternalSyntheticLambda40;
                                                            }
                                                            String strJoinToArtistString2 = UtilsKt.joinToArtistString(list, str, (Function1) obj3);
                                                            if (num4 == null) {
                                                                strMakeTimeString = UtilsKt.makeTimeString(songItem.duration != null ? Long.valueOf(r3.intValue() * 1000) : null);
                                                            }
                                                            strJoinByBullet = UtilsKt.joinByBullet(strJoinToArtistString2, strMakeTimeString);
                                                            gapComposer2.end(false);
                                                        } else if (yTItem2 instanceof AlbumItem) {
                                                            gapComposer2.startReplaceGroup(612591496);
                                                            AlbumItem albumItem = (AlbumItem) yTItem2;
                                                            List list2 = albumItem.artists;
                                                            if (list2 == null) {
                                                                gapComposer2.startReplaceGroup(1810514995);
                                                                gapComposer2.end(false);
                                                                strJoinToArtistString = null;
                                                            } else {
                                                                gapComposer2.startReplaceGroup(612593038);
                                                                boolean zChangedInstance2 = gapComposer2.changedInstance(map2);
                                                                Object objRememberedValue2 = gapComposer2.rememberedValue();
                                                                Object obj4 = objRememberedValue2;
                                                                if (zChangedInstance2 || objRememberedValue2 == neverEqualPolicy) {
                                                                    QueueKt$$ExternalSyntheticLambda40 queueKt$$ExternalSyntheticLambda402 = new QueueKt$$ExternalSyntheticLambda40(map2, (byte) 2);
                                                                    gapComposer2.updateRememberedValue(queueKt$$ExternalSyntheticLambda402);
                                                                    obj4 = queueKt$$ExternalSyntheticLambda402;
                                                                }
                                                                strJoinToArtistString = UtilsKt.joinToArtistString(list2, str, (Function1) obj4);
                                                                gapComposer2.end(false);
                                                            }
                                                            Integer num5 = albumItem.year;
                                                            strJoinByBullet = UtilsKt.joinByBullet(strJoinToArtistString, num5 != null ? String.valueOf(num5.intValue()) : null);
                                                            gapComposer2.end(false);
                                                        } else if (yTItem2 instanceof ArtistItem) {
                                                            gapComposer2.startReplaceGroup(1810765351);
                                                            gapComposer2.end(false);
                                                        } else if (yTItem2 instanceof PlaylistItem) {
                                                            gapComposer2.startReplaceGroup(612603216);
                                                            gapComposer2.end(false);
                                                            PlaylistItem playlistItem = (PlaylistItem) yTItem2;
                                                            com.metrolist.innertube.models.Artist artist = playlistItem.author;
                                                            if (artist != null) {
                                                                ArtistNameAliases artistNameAliases2 = ArtistNameAliases.INSTANCE;
                                                                strResolve2 = ArtistNameAliases.resolve(artist.id, artist.name, map2);
                                                            }
                                                            strJoinByBullet = UtilsKt.joinByBullet(strResolve2, playlistItem.songCountText);
                                                        } else if (yTItem2 instanceof PodcastItem) {
                                                            gapComposer2.startReplaceGroup(612610963);
                                                            gapComposer2.end(false);
                                                            PodcastItem podcastItem = (PodcastItem) yTItem2;
                                                            com.metrolist.innertube.models.Artist artist2 = podcastItem.author;
                                                            if (artist2 != null) {
                                                                ArtistNameAliases artistNameAliases3 = ArtistNameAliases.INSTANCE;
                                                                strResolve3 = ArtistNameAliases.resolve(artist2.id, artist2.name, map2);
                                                            }
                                                            strJoinByBullet = UtilsKt.joinByBullet(strResolve3, podcastItem.episodeCountText);
                                                        } else if (yTItem2 instanceof EpisodeItem) {
                                                            gapComposer2.startReplaceGroup(612618825);
                                                            gapComposer2.end(false);
                                                            EpisodeItem episodeItem = (EpisodeItem) yTItem2;
                                                            com.metrolist.innertube.models.Artist artist3 = episodeItem.author;
                                                            if (artist3 != null) {
                                                                ArtistNameAliases artistNameAliases4 = ArtistNameAliases.INSTANCE;
                                                                strResolve = ArtistNameAliases.resolve(artist3.id, artist3.name, map2);
                                                            } else {
                                                                strResolve = null;
                                                            }
                                                            strJoinByBullet = UtilsKt.joinByBullet(strResolve, UtilsKt.makeTimeString(episodeItem.duration != null ? Long.valueOf(r3.intValue() * 1000) : null));
                                                        }
                                                        boolean z16 = z5;
                                                        MenuKt.ListItem(modifier4, title, strJoinByBullet, function3RememberComposableLambda, Expect_jvmKt.rememberComposableLambda(1783884984, new ItemsKt$$ExternalSyntheticLambda44(num4, z16, yTItem2, z12, z11), gapComposer2), Expect_jvmKt.rememberComposableLambda(867838177, new PlayerKt$$ExternalSyntheticLambda82(num4, yTItem2, composableLambdaImpl, (byte) 2), gapComposer2), null, z16, gapComposer2, 221184, 64);
                                                    }
                                                    throw Format$$ExternalSyntheticOutline0.m(gapComposer2, 612578446, false);
                                                }
                                                gapComposer2.skipToGroupEnd();
                                                return Unit.INSTANCE;
                                            }
                                        }, gapComposer);
                                        if ((yTItem instanceof SongItem) && z13 && ((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue()).booleanValue()) {
                                            gapComposer.startReplaceGroup(1264008515);
                                            SongItem songItem = (SongItem) yTItem;
                                            SwipeToSongBox(SizeKt.fillMaxWidth(companion, 1.0f), UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(SongItem.copy$default(songItem, null, null, YouTubeUtilsKt.resize(songItem.thumbnail, 1080, 1080), 130815))), Expect_jvmKt.rememberComposableLambda(-1059633865, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImplRememberComposableLambda, (byte) 3), gapComposer), gapComposer, 390);
                                            gapComposer.end(false);
                                        } else {
                                            gapComposer.startReplaceGroup(1264215316);
                                            composableLambdaImplRememberComposableLambda.invoke((Object) gapComposer, (Object) 6);
                                            gapComposer.end(false);
                                        }
                                        boolean z14 = z5;
                                        num2 = num3;
                                        z8 = z14;
                                        modifier3 = modifier4;
                                        z7 = z12;
                                        z10 = z11;
                                        function32 = function3RememberComposableLambda;
                                        z9 = z13;
                                    }
                                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                                    if (recomposeScopeImplEndRestartGroup == null) {
                                        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda19
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                ((Integer) obj2).getClass();
                                                MenuKt.YouTubeListItem(yTItem, modifier3, z10, z8, z7, z9, num2, composableLambdaImpl, function32, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        return;
                                    }
                                    return;
                                }
                                i4 |= 805306368;
                                i12 = i11;
                                byte b2 = 1;
                                if (gapComposer.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378)) {
                                }
                                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                                if (recomposeScopeImplEndRestartGroup == null) {
                                }
                            }
                            i10 = i9;
                            if ((i & 100663296) == 0) {
                            }
                            i11 = i2 & 512;
                            if (i11 == 0) {
                            }
                            i12 = i11;
                            byte b22 = 1;
                            if (gapComposer.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378)) {
                            }
                            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                            if (recomposeScopeImplEndRestartGroup == null) {
                            }
                        }
                        z6 = z4;
                        i9 = i2 & 128;
                        if (i9 == 0) {
                        }
                        i10 = i9;
                        if ((i & 100663296) == 0) {
                        }
                        i11 = i2 & 512;
                        if (i11 == 0) {
                        }
                        i12 = i11;
                        byte b222 = 1;
                        if (gapComposer.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378)) {
                        }
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup == null) {
                        }
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                    }
                    z6 = z4;
                    i9 = i2 & 128;
                    if (i9 == 0) {
                    }
                    i10 = i9;
                    if ((i & 100663296) == 0) {
                    }
                    i11 = i2 & 512;
                    if (i11 == 0) {
                    }
                    i12 = i11;
                    byte b2222 = 1;
                    if (gapComposer.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                    }
                }
                z5 = z2;
                i7 = i2 & 32;
                if (i7 == 0) {
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                }
                z6 = z4;
                i9 = i2 & 128;
                if (i9 == 0) {
                }
                i10 = i9;
                if ((i & 100663296) == 0) {
                }
                i11 = i2 & 512;
                if (i11 == 0) {
                }
                i12 = i11;
                byte b22222 = 1;
                if (gapComposer.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            i6 = i2 & 16;
            if (i6 != 0) {
            }
            z5 = z2;
            i7 = i2 & 32;
            if (i7 == 0) {
            }
            i8 = i2 & 64;
            if (i8 != 0) {
            }
            z6 = z4;
            i9 = i2 & 128;
            if (i9 == 0) {
            }
            i10 = i9;
            if ((i & 100663296) == 0) {
            }
            i11 = i2 & 512;
            if (i11 == 0) {
            }
            i12 = i11;
            byte b222222 = 1;
            if (gapComposer.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i3 | 384;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        i6 = i2 & 16;
        if (i6 != 0) {
        }
        z5 = z2;
        i7 = i2 & 32;
        if (i7 == 0) {
        }
        i8 = i2 & 64;
        if (i8 != 0) {
        }
        z6 = z4;
        i9 = i2 & 128;
        if (i9 == 0) {
        }
        i10 = i9;
        if ((i & 100663296) == 0) {
        }
        i11 = i2 & 512;
        if (i11 == 0) {
        }
        i12 = i11;
        byte b2222222 = 1;
        if (gapComposer.shouldExecute(i4 & 1, (i4 & 306783379) == 306783378)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    public static final float currentGridThumbnailHeight(Composer composer) {
        Preferences$Key preferences$Key = PreferenceKeysKt.GridItemsSizeKey;
        GapComposer gapComposer = (GapComposer) composer;
        Context context = (Context) gapComposer.consume(AndroidCompositionLocals_androidKt.LocalContext);
        Object objRememberedValue = gapComposer.rememberedValue();
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        if (objRememberedValue == neverEqualPolicy) {
            objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer);
            gapComposer.updateRememberedValue(objRememberedValue);
        }
        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
        Object objRememberedValue2 = gapComposer.rememberedValue();
        if (objRememberedValue2 == neverEqualPolicy) {
            objRememberedValue2 = StateFlowKt.distinctUntilChanged(new MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1(UtilsKt.getDataStore(context).getData(), preferences$Key, (byte) 6));
            gapComposer.updateRememberedValue(objRememberedValue2);
        }
        GridItemSize gridItemSize = GridItemSize.BIG;
        MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue2, gridItemSize, gapComposer, 48);
        Object objRememberedValue3 = gapComposer.rememberedValue();
        if (objRememberedValue3 == neverEqualPolicy) {
            objRememberedValue3 = new ItemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$2(mutableStateCollectAsStateWithLifecycle, coroutineScope, context, preferences$Key);
            gapComposer.updateRememberedValue(objRememberedValue3);
        }
        if (((GridItemSize) ((ItemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$2) objRememberedValue3).getValue()) == gridItemSize) {
            SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
            return 128.0f;
        }
        SpringSpec springSpec2 = DimensionsKt.NavigationBarAnimationSpec;
        return 104.0f;
    }

    public static final String formatMillis(Long l) {
        if (l == null) {
            return "00:00:00";
        }
        return String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(l.longValue() / 3600000), Long.valueOf((l.longValue() / 60000) % 60), Long.valueOf((l.longValue() / 1000) % 60)}, 3));
    }

    /* renamed from: rememberAdjustedFontSize-QZzena4, reason: not valid java name */
    public static final long m1498rememberAdjustedFontSizeQZzena4(String str, float f, float f2, Density density, long j, long j2, TextStyle textStyle, TextMeasurer textMeasurer, GapComposer gapComposer, int i) {
        TextMeasurer textMeasurer2;
        TextMeasurer textMeasurer3;
        long jPack;
        MutableState mutableState;
        Dp dp;
        Dp dp2;
        str.getClass();
        density.getClass();
        if (textMeasurer == null) {
            gapComposer.startReplaceGroup(-1996842185);
            TextMeasurer textMeasurerRememberTextMeasurer = TextRangeKt.rememberTextMeasurer(gapComposer);
            gapComposer.end(false);
            textMeasurer2 = textMeasurerRememberTextMeasurer;
        } else {
            gapComposer.startReplaceGroup(-1996842681);
            gapComposer.end(false);
            textMeasurer2 = textMeasurer;
        }
        int i2 = (i & 896) ^ 384;
        boolean zChanged = gapComposer.changed(str) | gapComposer.changed(f) | ((i2 > 256 && gapComposer.changed(f2)) || (i & 384) == 256) | gapComposer.changed(textStyle) | gapComposer.changed(density);
        Object objRememberedValue = gapComposer.rememberedValue();
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        if (zChanged || objRememberedValue == neverEqualPolicy) {
            if (str.length() < 50) {
                textMeasurer3 = textMeasurer2;
                jPack = j;
            } else {
                textMeasurer3 = textMeasurer2;
                jPack = str.length() < 100 ? IntMath.pack(4294967296L, TextUnit.m814getValueimpl(j) * 0.8f) : str.length() < 200 ? IntMath.pack(4294967296L, TextUnit.m814getValueimpl(j) * 0.6f) : IntMath.pack(4294967296L, TextUnit.m814getValueimpl(j) * 0.5f);
            }
            objRememberedValue = Stack.mutableStateOf$default(new TextUnit(jPack));
            gapComposer.updateRememberedValue(objRememberedValue);
        } else {
            textMeasurer3 = textMeasurer2;
        }
        MutableState mutableState2 = (MutableState) objRememberedValue;
        Dp dp3 = new Dp(f);
        Dp dp4 = new Dp(f2);
        TextMeasurer textMeasurer4 = textMeasurer3;
        boolean zChanged2 = ((i2 > 256 && gapComposer.changed(f2)) || (i & 384) == 256) | gapComposer.changed(density) | gapComposer.changed(f) | gapComposer.changed(str) | gapComposer.changed(mutableState2) | ((((57344 & i) ^ 24576) > 16384 && gapComposer.changed(j)) || (i & 24576) == 16384) | gapComposer.changed(textMeasurer4) | gapComposer.changed(textStyle);
        Object objRememberedValue2 = gapComposer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
            mutableState = mutableState2;
            dp = dp4;
            dp2 = dp3;
            LyricsImageCardKt$rememberAdjustedFontSize$1$1 lyricsImageCardKt$rememberAdjustedFontSize$1$1 = new LyricsImageCardKt$rememberAdjustedFontSize$1$1(density, str, j2, j, textMeasurer4, textStyle, f, f2, mutableState, null);
            gapComposer.updateRememberedValue(lyricsImageCardKt$rememberAdjustedFontSize$1$1);
            objRememberedValue2 = lyricsImageCardKt$rememberAdjustedFontSize$1$1;
        } else {
            dp = dp4;
            mutableState = mutableState2;
            dp2 = dp3;
        }
        Stack.LaunchedEffect(str, dp2, dp, (Function2) objRememberedValue2, gapComposer);
        return ((TextUnit) mutableState.getValue()).packedValue;
    }

    public static final void GridItem(final Modifier modifier, final String str, final String str2, final Function3 function3, final ComposableLambdaImpl composableLambdaImpl, float f, final boolean z, Composer composer, final int i) {
        int i2;
        GapComposer gapComposer;
        final float f2;
        str.getClass();
        str2.getClass();
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(804365008);
        if ((i & 6) == 0) {
            i2 = (gapComposer2.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer2.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer2.changed(str2) ? 256 : 128;
        }
        if ((i & 24576) == 0) {
            i2 |= gapComposer2.changedInstance(composableLambdaImpl) ? 16384 : 8192;
        }
        int i3 = i2 | 196608;
        if ((1572864 & i) == 0) {
            i3 |= gapComposer2.changed(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (gapComposer2.shouldExecute(i3 & 1, (598163 & i3) != 598162)) {
            gapComposer = gapComposer2;
            GridItem(modifier, Expect_jvmKt.rememberComposableLambda(40361047, new MainActivity$$ExternalSyntheticLambda6(str, (byte) 5), gapComposer2), Expect_jvmKt.rememberComposableLambda(742295640, new MainActivity$$ExternalSyntheticLambda6(str2, (byte) 6), gapComposer2), null, composableLambdaImpl, 1.0f, z, gapComposer, (i3 & 14) | 432 | (57344 & i3) | (458752 & i3) | (i3 & 3670016), 8);
            f2 = 1.0f;
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
            f2 = f;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda59
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    MenuKt.GridItem(modifier, str, str2, function3, composableLambdaImpl, f2, z, (Composer) obj, Stack.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
