package com.metrolist.music.ui.screens.library;

import android.content.Context;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$$ExternalSyntheticLambda3;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.InsetsPaddingValues;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.LimitInsets;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.grid.GridCells$Adaptive;
import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.material3.ButtonKt$$ExternalSyntheticLambda6;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ChipKt$$ExternalSyntheticLambda0;
import androidx.compose.material3.ChipKt$$ExternalSyntheticLambda1;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda3;
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults;
import androidx.compose.material3.pulltorefresh.PullToRefreshElement;
import androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImpl;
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
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavHostController;
import androidx.navigation.compose.NavHostKt$$ExternalSyntheticLambda12;
import coil3.compose.AsyncImageKt;
import coil3.util.FileSystemsKt;
import coil3.util.LifecyclesKt;
import coil3.util.UtilsKt;
import com.google.common.math.IntMath;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda0;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda2;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda21;
import com.metrolist.music.MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1;
import com.metrolist.music.MainActivityKt;
import com.metrolist.music.constants.AlbumFilter;
import com.metrolist.music.constants.AlbumSortType;
import com.metrolist.music.constants.ArtistFilter;
import com.metrolist.music.constants.ArtistSortType;
import com.metrolist.music.constants.DimensionsKt;
import com.metrolist.music.constants.GridItemSize;
import com.metrolist.music.constants.LibraryFilter;
import com.metrolist.music.constants.LibraryViewType;
import com.metrolist.music.constants.MixSortType;
import com.metrolist.music.constants.PlaylistSortType;
import com.metrolist.music.constants.PodcastFilter;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.constants.SongFilter;
import com.metrolist.music.constants.SongSortType;
import com.metrolist.music.db.DatabaseDao$songs$lambda$0$$inlined$compareBy$1;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Album;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.Artist;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.LocalItem;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.db.entities.PodcastEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.extensions.StringExtKt;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.ui.component.BottomSheetMenuKt;
import com.metrolist.music.ui.component.DialogKt;
import com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda9;
import com.metrolist.music.ui.component.LibraryKt;
import com.metrolist.music.ui.component.Material3MenuItemData;
import com.metrolist.music.ui.component.MenuKt;
import com.metrolist.music.ui.component.MenuState;
import com.metrolist.music.ui.component.SettingsSleepTimerDialogKt$$ExternalSyntheticLambda9;
import com.metrolist.music.ui.menu.LyricsMenuKt$$ExternalSyntheticLambda8;
import com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda65;
import com.metrolist.music.ui.menu.PlaylistMenuKt$$ExternalSyntheticLambda42;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda4;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda40;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda35;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda7;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda74;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda21;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda24;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda39;
import com.metrolist.music.ui.screens.AccountScreenKt$$ExternalSyntheticLambda20;
import com.metrolist.music.ui.screens.AlbumScreenKt$$ExternalSyntheticLambda8;
import com.metrolist.music.ui.screens.HistoryScreenKt$HistoryScreen$lambda$28$0$0$2$$inlined$itemsIndexed$3;
import com.metrolist.music.ui.screens.HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2;
import com.metrolist.music.ui.screens.HomeScreenKt$HomeScreen$3$1;
import com.metrolist.music.ui.screens.LoginScreenKt$$ExternalSyntheticLambda4;
import com.metrolist.music.ui.screens.NewReleaseScreenKt$$ExternalSyntheticLambda1;
import com.metrolist.music.ui.screens.StatsScreenKt$$ExternalSyntheticLambda37;
import com.metrolist.music.ui.screens.StatsScreenKt$$ExternalSyntheticLambda9;
import com.metrolist.music.ui.screens.artist.ArtistScreenKt$ArtistScreen$4$2$1;
import com.metrolist.music.ui.screens.artist.ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1;
import com.metrolist.music.ui.screens.artist.ArtistSongsScreenKt$$ExternalSyntheticLambda1;
import com.metrolist.music.ui.screens.equalizer.ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1;
import com.metrolist.music.ui.screens.equalizer.ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda5;
import com.metrolist.music.ui.screens.equalizer.EqScreenKt$$ExternalSyntheticLambda35;
import com.metrolist.music.ui.screens.search.LocalSearchScreenKt$$ExternalSyntheticLambda5;
import com.metrolist.music.ui.screens.search.SearchScreenKt$$ExternalSyntheticLambda0;
import com.metrolist.music.ui.screens.search.SearchScreenKt$$ExternalSyntheticLambda11;
import com.metrolist.music.ui.screens.search.SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1;
import com.metrolist.music.ui.utils.YouTubeUtilsKt;
import com.metrolist.music.utils.DataStoreKt$get$1;
import com.metrolist.music.utils.DataStoreKt$rememberPreference$1$1;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.Updater$checkForUpdate$2;
import com.metrolist.music.viewmodels.LibraryAlbumsViewModel;
import com.metrolist.music.viewmodels.LibraryArtistsViewModel;
import com.metrolist.music.viewmodels.LibraryMixViewModel;
import com.metrolist.music.viewmodels.LibraryPlaylistsViewModel;
import com.metrolist.music.viewmodels.LibraryPodcastsViewModel;
import com.metrolist.music.viewmodels.LibrarySongsViewModel;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.http.MimesKt$$ExternalSyntheticLambda0;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.text.Collator;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.Headers;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class LibraryScreenKt {

    /* renamed from: lambda$-1550870679, reason: not valid java name */
    public static final ComposableLambdaImpl f371lambda$1550870679 = new ComposableLambdaImpl(false, -1550870679, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(16));
    public static final ComposableLambdaImpl lambda$768255174 = new ComposableLambdaImpl(false, 768255174, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(17));
    public static final ComposableLambdaImpl lambda$306992480 = new ComposableLambdaImpl(false, 306992480, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(18));
    public static final ComposableLambdaImpl lambda$1780954809 = new ComposableLambdaImpl(false, 1780954809, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(19));
    public static final ComposableLambdaImpl lambda$2015318076 = new ComposableLambdaImpl(false, 2015318076, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(20));
    public static final ComposableLambdaImpl lambda$138781026 = new ComposableLambdaImpl(false, 138781026, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(21));
    public static final ComposableLambdaImpl lambda$1841139844 = new ComposableLambdaImpl(false, 1841139844, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(22));

    /* renamed from: lambda$-653225796, reason: not valid java name */
    public static final ComposableLambdaImpl f378lambda$653225796 = new ComposableLambdaImpl(false, -653225796, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(23));

    /* renamed from: lambda$-1098905367, reason: not valid java name */
    public static final ComposableLambdaImpl f367lambda$1098905367 = new ComposableLambdaImpl(false, -1098905367, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(24));

    /* renamed from: lambda$-273147912, reason: not valid java name */
    public static final ComposableLambdaImpl f375lambda$273147912 = new ComposableLambdaImpl(false, -273147912, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(25));
    public static final ComposableLambdaImpl lambda$1372482218 = new ComposableLambdaImpl(false, 1372482218, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(26));
    public static final ComposableLambdaImpl lambda$796068548 = new ComposableLambdaImpl(false, 796068548, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda5(3));
    public static final ComposableLambdaImpl lambda$1853827769 = new ComposableLambdaImpl(false, 1853827769, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda5(4));
    public static final ComposableLambdaImpl lambda$119083619 = new ComposableLambdaImpl(false, 119083619, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(27));

    /* renamed from: lambda$-1801157478, reason: not valid java name */
    public static final ComposableLambdaImpl f373lambda$1801157478 = new ComposableLambdaImpl(false, -1801157478, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(28));
    public static final ComposableLambdaImpl lambda$321452699 = new ComposableLambdaImpl(false, 321452699, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda1(29));
    public static final ComposableLambdaImpl lambda$1605724367 = new ComposableLambdaImpl(false, 1605724367, new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 1));

    /* renamed from: lambda$-549649172, reason: not valid java name */
    public static final ComposableLambdaImpl f376lambda$549649172 = new ComposableLambdaImpl(false, -549649172, new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 2));
    public static final ComposableLambdaImpl lambda$1407590897 = new ComposableLambdaImpl(false, 1407590897, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda5(5));
    public static final ComposableLambdaImpl lambda$623940510 = new ComposableLambdaImpl(false, 623940510, new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 3));
    public static final ComposableLambdaImpl lambda$839618674 = new ComposableLambdaImpl(false, 839618674, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda5(6));

    /* renamed from: lambda$-1107604815, reason: not valid java name */
    public static final ComposableLambdaImpl f368lambda$1107604815 = new ComposableLambdaImpl(false, -1107604815, new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 4));
    public static final ComposableLambdaImpl lambda$2075926179 = new ComposableLambdaImpl(false, 2075926179, new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 5));

    /* renamed from: lambda$-952970332, reason: not valid java name */
    public static final ComposableLambdaImpl f381lambda$952970332 = new ComposableLambdaImpl(false, -952970332, new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 6));

    /* renamed from: lambda$-709019292, reason: not valid java name */
    public static final ComposableLambdaImpl f380lambda$709019292 = new ComposableLambdaImpl(false, -709019292, new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 7));
    public static final ComposableLambdaImpl lambda$557051493 = new ComposableLambdaImpl(false, 557051493, new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 8));

    /* renamed from: lambda$-1246923554, reason: not valid java name */
    public static final ComposableLambdaImpl f370lambda$1246923554 = new ComposableLambdaImpl(false, -1246923554, new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 9));

    /* renamed from: lambda$-1662250371, reason: not valid java name */
    public static final ComposableLambdaImpl f372lambda$1662250371 = new ComposableLambdaImpl(false, -1662250371, new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 10));

    /* renamed from: lambda$-1928926927, reason: not valid java name */
    public static final ComposableLambdaImpl f374lambda$1928926927 = new ComposableLambdaImpl(false, -1928926927, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda5(7));

    /* renamed from: lambda$-1061755591, reason: not valid java name */
    public static final ComposableLambdaImpl f366lambda$1061755591 = new ComposableLambdaImpl(false, -1061755591, new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 11));

    /* renamed from: lambda$-609666692, reason: not valid java name */
    public static final ComposableLambdaImpl f377lambda$609666692 = new ComposableLambdaImpl(false, -609666692, new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 12));

    /* renamed from: lambda$-1218611378, reason: not valid java name */
    public static final ComposableLambdaImpl f369lambda$1218611378 = new ComposableLambdaImpl(false, -1218611378, new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 13));
    public static final ComposableLambdaImpl lambda$2135480189 = new ComposableLambdaImpl(false, 2135480189, new ComposableSingletons$EqScreenKt$$ExternalSyntheticLambda5(8));

    /* renamed from: lambda$-68880943, reason: not valid java name */
    public static final ComposableLambdaImpl f379lambda$68880943 = new ComposableLambdaImpl(false, -68880943, new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 14));

    public static final void AutoPlaylistCard(String str, String str2, String str3, Function0 function0, Modifier modifier, Composer composer, int i) {
        String str4;
        Modifier modifier2;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0;
        StaticProvidableCompositionLocal staticProvidableCompositionLocal;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03;
        int i2;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04;
        Modifier.Companion companion;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-426513110);
        int i3 = i | (gapComposer.changed(str) ? 4 : 2) | (gapComposer.changed(str2) ? 32 : 16) | (gapComposer.changed(str3) ? 256 : 128) | (gapComposer.changedInstance(function0) ? 2048 : 1024) | 24576;
        if (gapComposer.shouldExecute(i3 & 1, (i3 & 9363) != 9362)) {
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            Modifier modifierM136paddingVpY3zN4 = OffsetKt.m136paddingVpY3zN4(ImageKt.m46clickableoSLSa3U$default(SizeKt.fillMaxWidth(companion2, 1.0f), false, null, function0, 15), 20.0f, 10.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Start, vertical, gapComposer, 48);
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
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer, rowMeasurePolicy, updater$$ExternalSyntheticLambda05);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda06 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda06);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda07 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda07);
            Stack.m389reconcileimpl(gapComposer);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda08 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda08);
            Modifier modifierM151size3ABfNKs = SizeKt.m151size3ABfNKs(companion2, 56.0f);
            SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
            Modifier modifierM = Format$$ExternalSyntheticOutline0.m(18.0f, 10.0f, gapComposer, modifierM151size3ABfNKs);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = MaterialThemeKt._localMaterialTheme;
            Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(modifierM, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal2)).colorScheme.surfaceContainerHigh, ColorKt.RectangleShape);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM39backgroundbw27NRU);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda05);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda06);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda07, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda08);
            if (str2 != null) {
                gapComposer.startReplaceGroup(1873085657);
                updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda07;
                staticProvidableCompositionLocal = staticProvidableCompositionLocal2;
                updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda06;
                updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda08;
                AsyncImageKt.m849AsyncImage10Xjiaw(YouTubeUtilsKt.resize(str2, 168, 168), Format$$ExternalSyntheticOutline0.m(18.0f, 10.0f, gapComposer, SizeKt.m151size3ABfNKs(companion2, 56.0f)), ContentScale.Companion.Crop, gapComposer, 1572912, 1976);
                gapComposer = gapComposer;
                i2 = 0;
                gapComposer.end(false);
                companion = companion2;
                updater$$ExternalSyntheticLambda04 = updater$$ExternalSyntheticLambda05;
            } else {
                updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda06;
                staticProvidableCompositionLocal = staticProvidableCompositionLocal2;
                updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda08;
                updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda07;
                i2 = 0;
                gapComposer.startReplaceGroup(1873509241);
                updater$$ExternalSyntheticLambda04 = updater$$ExternalSyntheticLambda05;
                companion = companion2;
                IconKt.m290Iconww6aTOc(IntMath.painterResource(R.drawable.queue_music, 0, gapComposer), (String) null, SizeKt.m151size3ABfNKs(companion2, 28.0f), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant, gapComposer, 440, 0);
                gapComposer.end(false);
            }
            gapComposer.end(true);
            OffsetKt.Spacer(gapComposer, SizeKt.m155width3ABfNKs(companion, 12.0f));
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer, i2);
            int iHashCode3 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer, layoutWeightElement);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, columnMeasurePolicy, updater$$ExternalSyntheticLambda04);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda0);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda02);
            GapComposer gapComposer2 = gapComposer;
            TextKt.m352TextNvy7gAk(str, null, 0L, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.bodyLarge, gapComposer2, i3 & 14, 24960, 110590);
            StringBuilder sb = new StringBuilder();
            sb.append(MathKt.stringResource(R.string.auto_playlist, gapComposer2));
            if (str3 == null || StringsKt.isBlank(str3)) {
                str4 = str3;
            } else {
                sb.append(" • ");
                str4 = str3;
                sb.append(str4);
            }
            TextKt.m352TextNvy7gAk(sb.toString(), null, ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, ((MaterialTheme$Values) gapComposer2.consume(staticProvidableCompositionLocal)).typography.bodyMedium, gapComposer2, 0, 24960, 110586);
            gapComposer = gapComposer2;
            gapComposer.end(true);
            gapComposer.end(true);
            modifier2 = companion;
        } else {
            str4 = str3;
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new AccountScreenKt$$ExternalSyntheticLambda20(str, str2, str4, function0, modifier2, i, (byte) 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v20, types: [java.util.ArrayList] */
    public static final void LibraryAlbumsScreen(final NavHostController navHostController, final Function0 function0, LibraryAlbumsViewModel libraryAlbumsViewModel, Composer composer, final int i) {
        final LibraryAlbumsViewModel libraryAlbumsViewModel2;
        GapComposer gapComposer;
        LibraryAlbumsViewModel libraryAlbumsViewModel3;
        CoroutineScope coroutineScope;
        MenuState menuState;
        MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda0;
        boolean z;
        ?? arrayList;
        ComposableLambdaImpl composableLambdaImpl;
        LibraryAlbumsViewModel libraryAlbumsViewModel4;
        MutableState mutableState;
        MutableState mutableState2;
        Object obj;
        MutableState mutableStateCollectAsStateWithLifecycle;
        LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$2 libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$2;
        LazyListState lazyListState;
        GapComposer gapComposer2;
        SavedStateHandle savedStateHandle;
        navHostController.getClass();
        function0.getClass();
        GapComposer gapComposer3 = (GapComposer) composer;
        gapComposer3.startRestartGroup(1009854441);
        int i2 = i | (gapComposer3.changedInstance(navHostController) ? 4 : 2) | (gapComposer3.changedInstance(function0) ? 32 : 16) | 128;
        if (gapComposer3.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            gapComposer3.startDefaults();
            if ((i & 1) == 0 || gapComposer3.getDefaultsInvalid()) {
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) gapComposer3.consume(LocalViewModelStoreOwner.LocalViewModelStoreOwner);
                if (viewModelStoreOwner == null) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                libraryAlbumsViewModel3 = (LibraryAlbumsViewModel) UtilsKt.viewModel(Reflection.getOrCreateKotlinClass(LibraryAlbumsViewModel.class), viewModelStoreOwner, MathKt.rememberHiltViewModelFactory(ViewModelKt.getViewModelProviderFactory(viewModelStoreOwner), gapComposer3), ViewModelKt.getViewModelCreationExtras(viewModelStoreOwner), gapComposer3);
            } else {
                gapComposer3.skipToGroupEnd();
                libraryAlbumsViewModel3 = libraryAlbumsViewModel;
            }
            gapComposer3.endDefaults();
            MenuState menuState2 = (MenuState) gapComposer3.consume(BottomSheetMenuKt.LocalMenuState);
            SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) gapComposer3.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
            Object objRememberedValue = gapComposer3.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer3);
                gapComposer3.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue;
            PlayerConnection playerConnection = (PlayerConnection) gapComposer3.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection == null) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer3.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final byte b = 0;
                    final LibraryAlbumsViewModel libraryAlbumsViewModel5 = libraryAlbumsViewModel3;
                    recomposeScopeImplEndRestartGroup.block = new Function2(navHostController, function0, libraryAlbumsViewModel5, i, b) { // from class: com.metrolist.music.ui.screens.library.LibraryAlbumsScreenKt$$ExternalSyntheticLambda0
                        public final /* synthetic */ byte $r8$classId;
                        public final /* synthetic */ NavHostController f$0;
                        public final /* synthetic */ Function0 f$1;
                        public final /* synthetic */ LibraryAlbumsViewModel f$2;

                        {
                            this.$r8$classId = b;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            byte b2 = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            LibraryAlbumsViewModel libraryAlbumsViewModel6 = this.f$2;
                            Function0 function02 = this.f$1;
                            NavHostController navHostController2 = this.f$0;
                            Composer composer2 = (Composer) obj2;
                            ((Integer) obj3).getClass();
                            switch (b2) {
                                case 0:
                                    LibraryScreenKt.LibraryAlbumsScreen(navHostController2, function02, libraryAlbumsViewModel6, composer2, Stack.updateChangedFlags(1));
                                    break;
                                default:
                                    LibraryScreenKt.LibraryAlbumsScreen(navHostController2, function02, libraryAlbumsViewModel6, composer2, Stack.updateChangedFlags(1));
                                    break;
                            }
                            return unit;
                        }
                    };
                    return;
                }
                return;
            }
            LibraryAlbumsViewModel libraryAlbumsViewModel6 = libraryAlbumsViewModel3;
            MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle(playerConnection.isEffectivelyPlaying, gapComposer3);
            MutableState mutableStateCollectAsStateWithLifecycle3 = FileSystemsKt.collectAsStateWithLifecycle(playerConnection.mediaMetadata, gapComposer3);
            Preferences$Key preferences$Key = PreferenceKeysKt.AlbumViewTypeKey;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = AndroidCompositionLocals_androidKt.LocalContext;
            Context context = (Context) gapComposer3.consume(staticProvidableCompositionLocal);
            Object objRememberedValue2 = gapComposer3.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = Stack.createCompositionCoroutineScope(gapComposer3);
                gapComposer3.updateRememberedValue(objRememberedValue2);
            }
            CoroutineScope coroutineScope3 = (CoroutineScope) objRememberedValue2;
            Object objRememberedValue3 = gapComposer3.rememberedValue();
            if (objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = StateFlowKt.distinctUntilChanged(new MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context).getData(), preferences$Key, (byte) 29));
                gapComposer3.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableStateCollectAsStateWithLifecycle4 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue3, LibraryViewType.GRID, gapComposer3, 48);
            Object objRememberedValue4 = gapComposer3.rememberedValue();
            if (objRememberedValue4 == neverEqualPolicy) {
                objRememberedValue4 = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$2(mutableStateCollectAsStateWithLifecycle4, coroutineScope3, context, preferences$Key);
                gapComposer3.updateRememberedValue(objRememberedValue4);
            }
            LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$2 libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$22 = (LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$2) objRememberedValue4;
            Preferences$Key preferences$Key2 = PreferenceKeysKt.AlbumFilterKey;
            Context context2 = (Context) gapComposer3.consume(staticProvidableCompositionLocal);
            Object objRememberedValue5 = gapComposer3.rememberedValue();
            if (objRememberedValue5 == neverEqualPolicy) {
                objRememberedValue5 = Stack.createCompositionCoroutineScope(gapComposer3);
                gapComposer3.updateRememberedValue(objRememberedValue5);
            }
            CoroutineScope coroutineScope4 = (CoroutineScope) objRememberedValue5;
            Object objRememberedValue6 = gapComposer3.rememberedValue();
            if (objRememberedValue6 == neverEqualPolicy) {
                coroutineScope = coroutineScope2;
                objRememberedValue6 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context2).getData(), preferences$Key2, (byte) 1));
                gapComposer3.updateRememberedValue(objRememberedValue6);
            } else {
                coroutineScope = coroutineScope2;
            }
            MutableState mutableStateCollectAsStateWithLifecycle5 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue6, AlbumFilter.LIKED, gapComposer3, 48);
            Object objRememberedValue7 = gapComposer3.rememberedValue();
            if (objRememberedValue7 == neverEqualPolicy) {
                objRememberedValue7 = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$4(mutableStateCollectAsStateWithLifecycle5, coroutineScope4, context2, preferences$Key2);
                gapComposer3.updateRememberedValue(objRememberedValue7);
            }
            LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$4 libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$4 = (LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$4) objRememberedValue7;
            Preferences$Key preferences$Key3 = PreferenceKeysKt.AlbumSortTypeKey;
            Context context3 = (Context) gapComposer3.consume(staticProvidableCompositionLocal);
            Object objRememberedValue8 = gapComposer3.rememberedValue();
            if (objRememberedValue8 == neverEqualPolicy) {
                objRememberedValue8 = Stack.createCompositionCoroutineScope(gapComposer3);
                gapComposer3.updateRememberedValue(objRememberedValue8);
            }
            CoroutineScope coroutineScope5 = (CoroutineScope) objRememberedValue8;
            Object objRememberedValue9 = gapComposer3.rememberedValue();
            if (objRememberedValue9 == neverEqualPolicy) {
                menuState = menuState2;
                objRememberedValue9 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context3).getData(), preferences$Key3, (byte) 2));
                gapComposer3.updateRememberedValue(objRememberedValue9);
            } else {
                menuState = menuState2;
            }
            MutableState mutableStateCollectAsStateWithLifecycle6 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue9, AlbumSortType.CREATE_DATE, gapComposer3, 48);
            Object objRememberedValue10 = gapComposer3.rememberedValue();
            if (objRememberedValue10 == neverEqualPolicy) {
                objRememberedValue10 = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$6(mutableStateCollectAsStateWithLifecycle6, coroutineScope5, context3, preferences$Key3);
                gapComposer3.updateRememberedValue(objRememberedValue10);
            }
            LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$6 libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$6 = (LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$6) objRememberedValue10;
            AlbumSortType albumSortType = (AlbumSortType) libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$6.component1();
            HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2 anonymousClass2 = new HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2(libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$6, (byte) 10);
            Preferences$Key preferences$Key4 = PreferenceKeysKt.AlbumSortDescendingKey;
            Boolean bool = Boolean.TRUE;
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = com.metrolist.music.utils.UtilsKt.rememberPreference(preferences$Key4, bool, gapComposer3, 48);
            boolean zBooleanValue = ((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue()).booleanValue();
            MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda02 = new MimesKt$$ExternalSyntheticLambda0((byte) 18, dataStoreKt$rememberPreference$1$1RememberPreference);
            Preferences$Key preferences$Key5 = PreferenceKeysKt.GridItemsSizeKey;
            Context context4 = (Context) gapComposer3.consume(staticProvidableCompositionLocal);
            Object objRememberedValue11 = gapComposer3.rememberedValue();
            if (objRememberedValue11 == neverEqualPolicy) {
                objRememberedValue11 = Stack.createCompositionCoroutineScope(gapComposer3);
                gapComposer3.updateRememberedValue(objRememberedValue11);
            }
            CoroutineScope coroutineScope6 = (CoroutineScope) objRememberedValue11;
            Object objRememberedValue12 = gapComposer3.rememberedValue();
            if (objRememberedValue12 == neverEqualPolicy) {
                mimesKt$$ExternalSyntheticLambda0 = mimesKt$$ExternalSyntheticLambda02;
                z = zBooleanValue;
                objRememberedValue12 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context4).getData(), preferences$Key5, (byte) 3));
                gapComposer3.updateRememberedValue(objRememberedValue12);
            } else {
                mimesKt$$ExternalSyntheticLambda0 = mimesKt$$ExternalSyntheticLambda02;
                z = zBooleanValue;
            }
            GridItemSize gridItemSize = GridItemSize.BIG;
            MutableState mutableStateCollectAsStateWithLifecycle7 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue12, gridItemSize, gapComposer3, 48);
            Object objRememberedValue13 = gapComposer3.rememberedValue();
            if (objRememberedValue13 == neverEqualPolicy) {
                objRememberedValue13 = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$8(mutableStateCollectAsStateWithLifecycle7, coroutineScope6, context4, preferences$Key5);
                gapComposer3.updateRememberedValue(objRememberedValue13);
            }
            LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$8 libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$8 = (LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$8) objRememberedValue13;
            boolean zBooleanValue2 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.YtmSyncKey, bool, gapComposer3, 48).$state.getValue()).booleanValue();
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference2 = com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.HideExplicitKey, Boolean.FALSE, gapComposer3, 48);
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(624547424, new EqScreenKt$$ExternalSyntheticLambda35(function0, libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$4, (byte) 1), gapComposer3);
            boolean zChanged = gapComposer3.changed(zBooleanValue2) | gapComposer3.changedInstance(libraryAlbumsViewModel6);
            Object objRememberedValue14 = gapComposer3.rememberedValue();
            Continuation continuation = null;
            if (zChanged || objRememberedValue14 == neverEqualPolicy) {
                objRememberedValue14 = new Updater$checkForUpdate$2(zBooleanValue2, (Object) libraryAlbumsViewModel6, continuation, (byte) 5);
                gapComposer3.updateRememberedValue(objRememberedValue14);
            }
            Stack.LaunchedEffect(gapComposer3, Unit.INSTANCE, (Function2) objRememberedValue14);
            MutableState mutableStateCollectAsStateWithLifecycle8 = FileSystemsKt.collectAsStateWithLifecycle(libraryAlbumsViewModel6.allAlbums, gapComposer3);
            Object[] objArr = new Object[0];
            Object objRememberedValue15 = gapComposer3.rememberedValue();
            if (objRememberedValue15 == neverEqualPolicy) {
                objRememberedValue15 = new LoginScreenKt$$ExternalSyntheticLambda4((byte) 18);
                gapComposer3.updateRememberedValue(objRememberedValue15);
            }
            MutableState mutableState3 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue15, gapComposer3, 48);
            MutableState mutableStateCollectAsStateWithLifecycle9 = FileSystemsKt.collectAsStateWithLifecycle(libraryAlbumsViewModel6.searchQuery, gapComposer3);
            boolean zChanged2 = gapComposer3.changed((String) mutableStateCollectAsStateWithLifecycle9.getValue());
            Object objRememberedValue16 = gapComposer3.rememberedValue();
            if (zChanged2 || objRememberedValue16 == neverEqualPolicy) {
                objRememberedValue16 = StringExtKt.normalizeForSearch((String) mutableStateCollectAsStateWithLifecycle9.getValue());
                gapComposer3.updateRememberedValue(objRememberedValue16);
            }
            String str = (String) objRememberedValue16;
            boolean zChanged3 = gapComposer3.changed(((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference2.$state.getValue()).booleanValue()) | gapComposer3.changed((List) mutableStateCollectAsStateWithLifecycle8.getValue()) | gapComposer3.changed(str);
            Object objRememberedValue17 = gapComposer3.rememberedValue();
            if (zChanged3 || objRememberedValue17 == neverEqualPolicy) {
                if (((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference2.$state.getValue()).booleanValue()) {
                    List list = (List) mutableStateCollectAsStateWithLifecycle8.getValue();
                    arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Iterator it2 = it;
                        if (!((Album) next).album.explicit) {
                            arrayList.add(next);
                        }
                        it = it2;
                    }
                } else {
                    arrayList = (List) mutableStateCollectAsStateWithLifecycle8.getValue();
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImplRememberComposableLambda;
                    Album album = (Album) next2;
                    LibraryAlbumsViewModel libraryAlbumsViewModel7 = libraryAlbumsViewModel6;
                    List list2 = album.artists;
                    Iterator it4 = it3;
                    MutableState mutableState4 = mutableState3;
                    MutableState mutableState5 = mutableStateCollectAsStateWithLifecycle9;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator it5 = list2.iterator();
                    while (it5.hasNext()) {
                        arrayList3.add(((ArtistEntity) it5.next()).name);
                    }
                    String[] strArr = (String[]) arrayList3.toArray(new String[0]);
                    Headers.Builder builder = new Headers.Builder(2);
                    builder.add(album.album.title);
                    builder.addSpread(strArr);
                    ArrayList arrayList4 = builder.namesAndValues;
                    if (StringExtKt.matchesNormalizedQuery(str, (String[]) arrayList4.toArray(new String[arrayList4.size()]))) {
                        arrayList2.add(next2);
                    }
                    composableLambdaImplRememberComposableLambda = composableLambdaImpl2;
                    mutableStateCollectAsStateWithLifecycle9 = mutableState5;
                    it3 = it4;
                    libraryAlbumsViewModel6 = libraryAlbumsViewModel7;
                    mutableState3 = mutableState4;
                }
                composableLambdaImpl = composableLambdaImplRememberComposableLambda;
                libraryAlbumsViewModel4 = libraryAlbumsViewModel6;
                mutableState = mutableState3;
                mutableState2 = mutableStateCollectAsStateWithLifecycle9;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    if (hashSet.add(((Album) obj2).album.id)) {
                        arrayList5.add(obj2);
                    }
                }
                gapComposer3.updateRememberedValue(arrayList5);
                obj = arrayList5;
            } else {
                composableLambdaImpl = composableLambdaImplRememberComposableLambda;
                libraryAlbumsViewModel4 = libraryAlbumsViewModel6;
                mutableState = mutableState3;
                mutableState2 = mutableStateCollectAsStateWithLifecycle9;
                obj = objRememberedValue17;
            }
            List list3 = (List) obj;
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(gapComposer3);
            LazyGridState lazyGridStateRememberLazyGridState = LazyGridStateKt.rememberLazyGridState(gapComposer3);
            MutableState mutableStateCurrentBackStackEntryAsState = IntMath.currentBackStackEntryAsState(navHostController, gapComposer3);
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) mutableStateCurrentBackStackEntryAsState.getValue();
            ReadonlyStateFlow stateFlow = (navBackStackEntry == null || (savedStateHandle = navBackStackEntry.getSavedStateHandle()) == null) ? null : savedStateHandle.getStateFlow(Boolean.FALSE, "scrollToTop");
            if (stateFlow == null) {
                gapComposer3.startReplaceGroup(-1668249061);
                gapComposer3.end(false);
                mutableStateCollectAsStateWithLifecycle = null;
            } else {
                gapComposer3.startReplaceGroup(-192361818);
                mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(stateFlow, gapComposer3);
                gapComposer3.end(false);
            }
            Boolean bool2 = mutableStateCollectAsStateWithLifecycle != null ? (Boolean) mutableStateCollectAsStateWithLifecycle.getValue() : null;
            boolean zChanged4 = gapComposer3.changed(mutableStateCollectAsStateWithLifecycle) | gapComposer3.changed(libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$22) | gapComposer3.changed(lazyListStateRememberLazyListState) | gapComposer3.changed(lazyGridStateRememberLazyGridState) | gapComposer3.changed(mutableStateCurrentBackStackEntryAsState);
            Object objRememberedValue18 = gapComposer3.rememberedValue();
            if (zChanged4 || objRememberedValue18 == neverEqualPolicy) {
                libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$2 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$22;
                objRememberedValue18 = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$2$1(mutableStateCollectAsStateWithLifecycle, lazyListStateRememberLazyListState, lazyGridStateRememberLazyGridState, libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$2, mutableStateCurrentBackStackEntryAsState, null, (byte) 0);
                lazyListState = lazyListStateRememberLazyListState;
                gapComposer3.updateRememberedValue(objRememberedValue18);
            } else {
                lazyListState = lazyListStateRememberLazyListState;
                libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$2 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$22;
            }
            Stack.LaunchedEffect(gapComposer3, bool2, (Function2) objRememberedValue18);
            MutableState mutableState6 = mutableState2;
            LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$2 libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$23 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$2;
            LibraryAlbumsViewModel libraryAlbumsViewModel8 = libraryAlbumsViewModel4;
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda2 = Expect_jvmKt.rememberComposableLambda(1376468277, new ChipKt$$ExternalSyntheticLambda1((ViewModel) libraryAlbumsViewModel8, mutableState, softwareKeyboardController, mutableState6, (Enum) albumSortType, z, (Function1) anonymousClass2, (Function1) mimesKt$$ExternalSyntheticLambda0, (Object) list3, (Object) libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$23, (byte) 2), gapComposer3);
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(gapComposer3.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer3.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer3, fillElement);
            ComposeUiNode.Companion.getClass();
            gapComposer3.startReusableNode();
            if (gapComposer3.inserting) {
                gapComposer3.createNode(LayoutNode.Constructor);
            } else {
                gapComposer3.useNode();
            }
            Stack.m390setimpl(gapComposer3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(gapComposer3, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(gapComposer3);
            Stack.m390setimpl(gapComposer3, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            int iOrdinal = ((LibraryViewType) libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$23.getValue()).ordinal();
            if (iOrdinal == 0) {
                ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl;
                MenuState menuState3 = menuState;
                gapComposer3.startReplaceGroup(735322259);
                InsetsPaddingValues insetsPaddingValuesAsPaddingValues = OffsetKt.asPaddingValues((WindowInsets) gapComposer3.consume(MainActivityKt.LocalPlayerAwareWindowInsets), gapComposer3);
                boolean zChangedInstance = gapComposer3.changedInstance(list3) | gapComposer3.changed(mutableState6) | gapComposer3.changed(mutableStateCollectAsStateWithLifecycle3) | gapComposer3.changed(mutableStateCollectAsStateWithLifecycle2) | gapComposer3.changed(menuState3);
                Object objRememberedValue19 = gapComposer3.rememberedValue();
                if (zChangedInstance || objRememberedValue19 == neverEqualPolicy) {
                    objRememberedValue19 = new NavHostKt$$ExternalSyntheticLambda12(list3, composableLambdaImpl3, composableLambdaImplRememberComposableLambda2, mutableState6, menuState3, mutableStateCollectAsStateWithLifecycle3, mutableStateCollectAsStateWithLifecycle2);
                    gapComposer3.updateRememberedValue(objRememberedValue19);
                }
                IntMath.LazyColumn(null, lazyListState, insetsPaddingValuesAsPaddingValues, null, null, null, false, null, (Function1) objRememberedValue19, gapComposer3, 0, 505);
                GapComposer gapComposer4 = gapComposer3;
                gapComposer4.end(false);
                gapComposer2 = gapComposer4;
            } else {
                if (iOrdinal != 1) {
                    throw Format$$ExternalSyntheticOutline0.m(gapComposer3, -1915941621, false);
                }
                gapComposer3.startReplaceGroup(737528777);
                SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
                GridCells$Adaptive gridCells$Adaptive = new GridCells$Adaptive(128.0f + (((GridItemSize) libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$8.getValue()) == gridItemSize ? 24.0f : -24.0f) + CropImageView.DEFAULT_ASPECT_RATIO);
                InsetsPaddingValues insetsPaddingValuesAsPaddingValues2 = OffsetKt.asPaddingValues((WindowInsets) gapComposer3.consume(MainActivityKt.LocalPlayerAwareWindowInsets), gapComposer3);
                MenuState menuState4 = menuState;
                CoroutineScope coroutineScope7 = coroutineScope;
                boolean zChangedInstance2 = gapComposer3.changedInstance(list3) | gapComposer3.changed(mutableState6) | gapComposer3.changed(mutableStateCollectAsStateWithLifecycle3) | gapComposer3.changed(mutableStateCollectAsStateWithLifecycle2) | gapComposer3.changed(menuState4) | gapComposer3.changedInstance(coroutineScope7);
                Object objRememberedValue20 = gapComposer3.rememberedValue();
                if (zChangedInstance2 || objRememberedValue20 == neverEqualPolicy) {
                    objRememberedValue20 = new NewReleaseScreenKt$$ExternalSyntheticLambda1(list3, composableLambdaImpl, composableLambdaImplRememberComposableLambda2, mutableState6, menuState4, coroutineScope7, mutableStateCollectAsStateWithLifecycle3, mutableStateCollectAsStateWithLifecycle2);
                    gapComposer3.updateRememberedValue(objRememberedValue20);
                }
                LifecyclesKt.LazyVerticalGrid(gridCells$Adaptive, null, lazyGridStateRememberLazyGridState, insetsPaddingValuesAsPaddingValues2, null, null, null, false, null, null, (Function1) objRememberedValue20, gapComposer3, 0, 2034);
                gapComposer3.end(false);
                gapComposer2 = gapComposer3;
            }
            gapComposer2.end(true);
            libraryAlbumsViewModel2 = libraryAlbumsViewModel8;
            gapComposer = gapComposer2;
        } else {
            gapComposer3.skipToGroupEnd();
            libraryAlbumsViewModel2 = libraryAlbumsViewModel;
            gapComposer = gapComposer3;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            final byte b2 = 1;
            recomposeScopeImplEndRestartGroup2.block = new Function2(navHostController, function0, libraryAlbumsViewModel2, i, b2) { // from class: com.metrolist.music.ui.screens.library.LibraryAlbumsScreenKt$$ExternalSyntheticLambda0
                public final /* synthetic */ byte $r8$classId;
                public final /* synthetic */ NavHostController f$0;
                public final /* synthetic */ Function0 f$1;
                public final /* synthetic */ LibraryAlbumsViewModel f$2;

                {
                    this.$r8$classId = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj22, Object obj3) {
                    byte b22 = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    LibraryAlbumsViewModel libraryAlbumsViewModel62 = this.f$2;
                    Function0 function02 = this.f$1;
                    NavHostController navHostController2 = this.f$0;
                    Composer composer2 = (Composer) obj22;
                    ((Integer) obj3).getClass();
                    switch (b22) {
                        case 0:
                            LibraryScreenKt.LibraryAlbumsScreen(navHostController2, function02, libraryAlbumsViewModel62, composer2, Stack.updateChangedFlags(1));
                            break;
                        default:
                            LibraryScreenKt.LibraryAlbumsScreen(navHostController2, function02, libraryAlbumsViewModel62, composer2, Stack.updateChangedFlags(1));
                            break;
                    }
                    return unit;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0393  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LibraryArtistsScreen(NavHostController navHostController, Function0 function0, LibraryArtistsViewModel libraryArtistsViewModel, Composer composer, int i) {
        LibraryArtistsViewModel libraryArtistsViewModel2;
        LibraryArtistsViewModel libraryArtistsViewModel3;
        boolean z;
        MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda0;
        MutableState mutableState;
        ComposableLambdaImpl composableLambdaImpl;
        ReadonlyStateFlow stateFlow;
        MutableState mutableStateCollectAsStateWithLifecycle;
        boolean zChanged;
        MutableState mutableState2;
        Object objRememberedValue;
        LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$2 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$2;
        MutableState mutableState3;
        LazyListState lazyListState;
        LazyGridState lazyGridState;
        int iOrdinal;
        boolean z2;
        navHostController.getClass();
        function0.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1133893177);
        int i2 = i | (gapComposer.changedInstance(navHostController) ? 4 : 2) | (gapComposer.changedInstance(function0) ? 32 : 16) | 128;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) gapComposer.consume(LocalViewModelStoreOwner.LocalViewModelStoreOwner);
                if (viewModelStoreOwner == null) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                libraryArtistsViewModel3 = (LibraryArtistsViewModel) UtilsKt.viewModel(Reflection.getOrCreateKotlinClass(LibraryArtistsViewModel.class), viewModelStoreOwner, MathKt.rememberHiltViewModelFactory(ViewModelKt.getViewModelProviderFactory(viewModelStoreOwner), gapComposer), ViewModelKt.getViewModelCreationExtras(viewModelStoreOwner), gapComposer);
            } else {
                gapComposer.skipToGroupEnd();
                libraryArtistsViewModel3 = libraryArtistsViewModel;
            }
            gapComposer.endDefaults();
            final MenuState menuState = (MenuState) gapComposer.consume(BottomSheetMenuKt.LocalMenuState);
            SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) gapComposer.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue2;
            Preferences$Key preferences$Key = PreferenceKeysKt.ArtistViewTypeKey;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = AndroidCompositionLocals_androidKt.LocalContext;
            Context context = (Context) gapComposer.consume(staticProvidableCompositionLocal);
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue3);
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue3;
            Object objRememberedValue4 = gapComposer.rememberedValue();
            if (objRememberedValue4 == neverEqualPolicy) {
                objRememberedValue4 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context).getData(), preferences$Key, (byte) 4));
                gapComposer.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue4, LibraryViewType.GRID, gapComposer, 48);
            Object objRememberedValue5 = gapComposer.rememberedValue();
            if (objRememberedValue5 == neverEqualPolicy) {
                objRememberedValue5 = new LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$2(mutableStateCollectAsStateWithLifecycle2, coroutineScope2, context, preferences$Key);
                gapComposer.updateRememberedValue(objRememberedValue5);
            }
            LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$2 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$22 = (LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$2) objRememberedValue5;
            Preferences$Key preferences$Key2 = PreferenceKeysKt.ArtistFilterKey;
            Context context2 = (Context) gapComposer.consume(staticProvidableCompositionLocal);
            Object objRememberedValue6 = gapComposer.rememberedValue();
            if (objRememberedValue6 == neverEqualPolicy) {
                objRememberedValue6 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue6);
            }
            CoroutineScope coroutineScope3 = (CoroutineScope) objRememberedValue6;
            Object objRememberedValue7 = gapComposer.rememberedValue();
            if (objRememberedValue7 == neverEqualPolicy) {
                objRememberedValue7 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context2).getData(), preferences$Key2, (byte) 5));
                gapComposer.updateRememberedValue(objRememberedValue7);
            }
            MutableState mutableStateCollectAsStateWithLifecycle3 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue7, ArtistFilter.LIKED, gapComposer, 48);
            Object objRememberedValue8 = gapComposer.rememberedValue();
            if (objRememberedValue8 == neverEqualPolicy) {
                objRememberedValue8 = new LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$4(mutableStateCollectAsStateWithLifecycle3, coroutineScope3, context2, preferences$Key2);
                gapComposer.updateRememberedValue(objRememberedValue8);
            }
            LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$4 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$4 = (LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$4) objRememberedValue8;
            Preferences$Key preferences$Key3 = PreferenceKeysKt.ArtistSortTypeKey;
            Context context3 = (Context) gapComposer.consume(staticProvidableCompositionLocal);
            Object objRememberedValue9 = gapComposer.rememberedValue();
            if (objRememberedValue9 == neverEqualPolicy) {
                objRememberedValue9 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue9);
            }
            CoroutineScope coroutineScope4 = (CoroutineScope) objRememberedValue9;
            Object objRememberedValue10 = gapComposer.rememberedValue();
            if (objRememberedValue10 == neverEqualPolicy) {
                objRememberedValue10 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context3).getData(), preferences$Key3, (byte) 6));
                gapComposer.updateRememberedValue(objRememberedValue10);
            }
            MutableState mutableStateCollectAsStateWithLifecycle4 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue10, ArtistSortType.CREATE_DATE, gapComposer, 48);
            Object objRememberedValue11 = gapComposer.rememberedValue();
            if (objRememberedValue11 == neverEqualPolicy) {
                objRememberedValue11 = new LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$6(mutableStateCollectAsStateWithLifecycle4, coroutineScope4, context3, preferences$Key3);
                gapComposer.updateRememberedValue(objRememberedValue11);
            }
            LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$6 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$6 = (LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$6) objRememberedValue11;
            ArtistSortType artistSortType = (ArtistSortType) libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$6.component1();
            HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2 anonymousClass2 = new HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2(libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$6, (byte) 14);
            Preferences$Key preferences$Key4 = PreferenceKeysKt.ArtistSortDescendingKey;
            Boolean bool = Boolean.TRUE;
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = com.metrolist.music.utils.UtilsKt.rememberPreference(preferences$Key4, bool, gapComposer, 48);
            boolean zBooleanValue = ((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue()).booleanValue();
            MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda02 = new MimesKt$$ExternalSyntheticLambda0((byte) 18, dataStoreKt$rememberPreference$1$1RememberPreference);
            Preferences$Key preferences$Key5 = PreferenceKeysKt.GridItemsSizeKey;
            Context context4 = (Context) gapComposer.consume(staticProvidableCompositionLocal);
            Object objRememberedValue12 = gapComposer.rememberedValue();
            if (objRememberedValue12 == neverEqualPolicy) {
                objRememberedValue12 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue12);
            }
            CoroutineScope coroutineScope5 = (CoroutineScope) objRememberedValue12;
            Object objRememberedValue13 = gapComposer.rememberedValue();
            if (objRememberedValue13 == neverEqualPolicy) {
                z = zBooleanValue;
                mimesKt$$ExternalSyntheticLambda0 = mimesKt$$ExternalSyntheticLambda02;
                objRememberedValue13 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context4).getData(), preferences$Key5, (byte) 7));
                gapComposer.updateRememberedValue(objRememberedValue13);
            } else {
                z = zBooleanValue;
                mimesKt$$ExternalSyntheticLambda0 = mimesKt$$ExternalSyntheticLambda02;
            }
            GridItemSize gridItemSize = GridItemSize.BIG;
            MutableState mutableStateCollectAsStateWithLifecycle5 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue13, gridItemSize, gapComposer, 48);
            Object objRememberedValue14 = gapComposer.rememberedValue();
            if (objRememberedValue14 == neverEqualPolicy) {
                objRememberedValue14 = new LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$8(mutableStateCollectAsStateWithLifecycle5, coroutineScope5, context4, preferences$Key5);
                gapComposer.updateRememberedValue(objRememberedValue14);
            }
            LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$8 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$8 = (LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$8) objRememberedValue14;
            boolean zBooleanValue2 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.YtmSyncKey, bool, gapComposer, 48).$state.getValue()).booleanValue();
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1394835358, new EqScreenKt$$ExternalSyntheticLambda35(function0, libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$4, (byte) 2), gapComposer);
            boolean zChanged2 = gapComposer.changed(zBooleanValue2) | gapComposer.changedInstance(libraryArtistsViewModel3);
            Object objRememberedValue15 = gapComposer.rememberedValue();
            Continuation continuation = null;
            if (zChanged2 || objRememberedValue15 == neverEqualPolicy) {
                objRememberedValue15 = new Updater$checkForUpdate$2(zBooleanValue2, (Object) libraryArtistsViewModel3, continuation, (byte) 6);
                gapComposer.updateRememberedValue(objRememberedValue15);
            }
            Stack.LaunchedEffect(gapComposer, Unit.INSTANCE, (Function2) objRememberedValue15);
            Object[] objArr = new Object[0];
            Object objRememberedValue16 = gapComposer.rememberedValue();
            if (objRememberedValue16 == neverEqualPolicy) {
                objRememberedValue16 = new LoginScreenKt$$ExternalSyntheticLambda4((byte) 19);
                gapComposer.updateRememberedValue(objRememberedValue16);
            }
            MutableState mutableState4 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue16, gapComposer, 48);
            MutableState mutableStateCollectAsStateWithLifecycle6 = FileSystemsKt.collectAsStateWithLifecycle(libraryArtistsViewModel3.searchQuery, gapComposer);
            MutableState mutableStateCollectAsStateWithLifecycle7 = FileSystemsKt.collectAsStateWithLifecycle(libraryArtistsViewModel3.filteredArtists, gapComposer);
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(gapComposer);
            LazyGridState lazyGridStateRememberLazyGridState = LazyGridStateKt.rememberLazyGridState(gapComposer);
            MutableState mutableStateCurrentBackStackEntryAsState = IntMath.currentBackStackEntryAsState(navHostController, gapComposer);
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) mutableStateCurrentBackStackEntryAsState.getValue();
            LibraryArtistsViewModel libraryArtistsViewModel4 = libraryArtistsViewModel3;
            if (navBackStackEntry != null) {
                SavedStateHandle savedStateHandle = navBackStackEntry.getSavedStateHandle();
                mutableState = mutableStateCollectAsStateWithLifecycle6;
                if (savedStateHandle != null) {
                    composableLambdaImpl = composableLambdaImplRememberComposableLambda;
                    stateFlow = savedStateHandle.getStateFlow(Boolean.FALSE, "scrollToTop");
                }
                if (stateFlow != null) {
                    gapComposer.startReplaceGroup(-103058037);
                    gapComposer.end(false);
                    mutableStateCollectAsStateWithLifecycle = null;
                } else {
                    gapComposer.startReplaceGroup(-1250250442);
                    mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(stateFlow, gapComposer);
                    gapComposer.end(false);
                }
                Boolean bool2 = mutableStateCollectAsStateWithLifecycle == null ? (Boolean) mutableStateCollectAsStateWithLifecycle.getValue() : null;
                zChanged = gapComposer.changed(mutableStateCollectAsStateWithLifecycle) | gapComposer.changed(libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$22) | gapComposer.changed(lazyListStateRememberLazyListState) | gapComposer.changed(lazyGridStateRememberLazyGridState) | gapComposer.changed(mutableStateCurrentBackStackEntryAsState);
                mutableState2 = mutableStateCollectAsStateWithLifecycle;
                objRememberedValue = gapComposer.rememberedValue();
                if (!zChanged || objRememberedValue == neverEqualPolicy) {
                    libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$2 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$22;
                    mutableState3 = mutableStateCollectAsStateWithLifecycle7;
                    objRememberedValue = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$2$1(mutableState2, lazyListStateRememberLazyListState, lazyGridStateRememberLazyGridState, libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$2, mutableStateCurrentBackStackEntryAsState, null, (byte) 1);
                    lazyListState = lazyListStateRememberLazyListState;
                    lazyGridState = lazyGridStateRememberLazyGridState;
                    gapComposer.updateRememberedValue(objRememberedValue);
                } else {
                    mutableState3 = mutableStateCollectAsStateWithLifecycle7;
                    lazyListState = lazyListStateRememberLazyListState;
                    lazyGridState = lazyGridStateRememberLazyGridState;
                    libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$2 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$22;
                }
                Stack.LaunchedEffect(gapComposer, bool2, (Function2) objRememberedValue);
                final MutableState mutableState5 = mutableState;
                LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$2 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$23 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$2;
                ChipKt$$ExternalSyntheticLambda1 chipKt$$ExternalSyntheticLambda1 = new ChipKt$$ExternalSyntheticLambda1((ViewModel) libraryArtistsViewModel4, mutableState4, softwareKeyboardController, mutableState5, (Enum) artistSortType, z, (Function1) anonymousClass2, (Function1) mimesKt$$ExternalSyntheticLambda0, (Object) libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$23, (Object) mutableState3, (byte) 3);
                final MutableState mutableState6 = mutableState3;
                final ComposableLambdaImpl composableLambdaImplRememberComposableLambda2 = Expect_jvmKt.rememberComposableLambda(824847725, chipKt$$ExternalSyntheticLambda1, gapComposer);
                FillElement fillElement = SizeKt.FillWholeMaxSize;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, fillElement);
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
                iOrdinal = ((LibraryViewType) libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$23.getValue()).ordinal();
                if (iOrdinal != 0) {
                    final ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                    z2 = true;
                    gapComposer.startReplaceGroup(1615336762);
                    InsetsPaddingValues insetsPaddingValuesAsPaddingValues = OffsetKt.asPaddingValues((WindowInsets) gapComposer.consume(MainActivityKt.LocalPlayerAwareWindowInsets), gapComposer);
                    boolean zChanged3 = gapComposer.changed(mutableState6) | gapComposer.changed(mutableState5) | gapComposer.changed(menuState) | gapComposer.changedInstance(coroutineScope);
                    Object objRememberedValue17 = gapComposer.rememberedValue();
                    if (zChanged3 || objRememberedValue17 == neverEqualPolicy) {
                        final byte b = 0;
                        Function1 function1 = new Function1() { // from class: com.metrolist.music.ui.screens.library.LibraryArtistsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                byte b2 = b;
                                Unit unit = Unit.INSTANCE;
                                final CoroutineScope coroutineScope6 = coroutineScope;
                                final MenuState menuState2 = menuState;
                                State state = mutableState5;
                                State state2 = mutableState6;
                                ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImplRememberComposableLambda2;
                                ComposableLambdaImpl composableLambdaImpl4 = composableLambdaImpl2;
                                byte b3 = 2;
                                final byte b4 = 1;
                                switch (b2) {
                                    case 0:
                                        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
                                        lazyListIntervalContent.getClass();
                                        lazyListIntervalContent.item("filter", 0, new ComposableLambdaImpl(true, -1041303220, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl4, (byte) 12)));
                                        lazyListIntervalContent.item("header", 0, new ComposableLambdaImpl(true, 305093571, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl3, (byte) 13)));
                                        final List list = (List) state2.getValue();
                                        if (list.isEmpty()) {
                                            LazyListIntervalContent.item$default(lazyListIntervalContent, "empty_placeholder", null, new ComposableLambdaImpl(true, -1122646467, new PlayerKt$$ExternalSyntheticLambda74(state, (byte) 3)), 2);
                                        }
                                        LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda5 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 2);
                                        StatsScreenKt$$ExternalSyntheticLambda9 statsScreenKt$$ExternalSyntheticLambda9 = new StatsScreenKt$$ExternalSyntheticLambda9((byte) 25);
                                        int size = list.size();
                                        ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 = new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda5, list, (byte) 12);
                                        ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$12 = new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(statsScreenKt$$ExternalSyntheticLambda9, list, (byte) 13);
                                        final byte b5 = 0;
                                        lazyListIntervalContent.items(size, artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1, artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$12, new ComposableLambdaImpl(true, 802480018, new Function4() { // from class: com.metrolist.music.ui.screens.library.LibraryArtistsScreenKt$LibraryArtistsScreen$lambda$15$0$0$2$$inlined$items$3
                                            @Override // kotlin.jvm.functions.Function4
                                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                                int i3;
                                                int i4;
                                                byte b6 = b5;
                                                Unit unit2 = Unit.INSTANCE;
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                List list2 = list;
                                                switch (b6) {
                                                    case 0:
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj2;
                                                        int iIntValue = ((Number) obj3).intValue();
                                                        Composer composer2 = (Composer) obj4;
                                                        int iIntValue2 = ((Number) obj5).intValue();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            i3 = iIntValue2 | (((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2);
                                                        } else {
                                                            i3 = iIntValue2;
                                                        }
                                                        if ((iIntValue2 & 48) == 0) {
                                                            i3 |= ((GapComposer) composer2).changed(iIntValue) ? 32 : 16;
                                                        }
                                                        GapComposer gapComposer2 = (GapComposer) composer2;
                                                        if (!gapComposer2.shouldExecute(i3 & 1, (i3 & 147) != 146)) {
                                                            gapComposer2.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Artist artist = (Artist) list2.get(iIntValue);
                                                            gapComposer2.startReplaceGroup(-1607709659);
                                                            LibraryKt.LibraryArtistListItem(menuState2, coroutineScope6, artist, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, companion), gapComposer2, 0);
                                                            gapComposer2.end(false);
                                                            break;
                                                        }
                                                    default:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj2;
                                                        int iIntValue3 = ((Number) obj3).intValue();
                                                        Composer composer3 = (Composer) obj4;
                                                        int iIntValue4 = ((Number) obj5).intValue();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            i4 = iIntValue4 | (((GapComposer) composer3).changed(lazyGridItemScopeImpl) ? 4 : 2);
                                                        } else {
                                                            i4 = iIntValue4;
                                                        }
                                                        if ((iIntValue4 & 48) == 0) {
                                                            i4 |= ((GapComposer) composer3).changed(iIntValue3) ? 32 : 16;
                                                        }
                                                        GapComposer gapComposer3 = (GapComposer) composer3;
                                                        if (!gapComposer3.shouldExecute(i4 & 1, (i4 & 147) != 146)) {
                                                            gapComposer3.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Artist artist2 = (Artist) list2.get(iIntValue3);
                                                            gapComposer3.startReplaceGroup(-244469462);
                                                            LibraryKt.LibraryArtistGridItem(menuState2, coroutineScope6, artist2, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, companion), gapComposer3, 0);
                                                            gapComposer3.end(false);
                                                            break;
                                                        }
                                                }
                                                return unit2;
                                            }
                                        }));
                                        break;
                                    default:
                                        LazyGridIntervalContent lazyGridIntervalContent = (LazyGridIntervalContent) obj;
                                        lazyGridIntervalContent.getClass();
                                        lazyGridIntervalContent.item("filter", new StatsScreenKt$$ExternalSyntheticLambda9((byte) 26), 0, new ComposableLambdaImpl(true, 2001537965, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl4, (byte) 10)));
                                        lazyGridIntervalContent.item("header", new StatsScreenKt$$ExternalSyntheticLambda9((byte) 27), 0, new ComposableLambdaImpl(true, 1576382934, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl3, (byte) 11)));
                                        final List list2 = (List) state2.getValue();
                                        if (list2.isEmpty()) {
                                            LazyGridIntervalContent.item$default(lazyGridIntervalContent, null, new StatsScreenKt$$ExternalSyntheticLambda9((byte) 28), null, new ComposableLambdaImpl(true, -1886922062, new PlayerKt$$ExternalSyntheticLambda74(state, b3)), 5);
                                        }
                                        lazyGridIntervalContent.items(list2.size(), new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(new StatsScreenKt$$ExternalSyntheticLambda9((byte) 29), list2, (byte) 14), null, new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 1), list2, (byte) 15), new ComposableLambdaImpl(true, -1117249557, new Function4() { // from class: com.metrolist.music.ui.screens.library.LibraryArtistsScreenKt$LibraryArtistsScreen$lambda$15$0$0$2$$inlined$items$3
                                            @Override // kotlin.jvm.functions.Function4
                                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                                int i3;
                                                int i4;
                                                byte b6 = b4;
                                                Unit unit2 = Unit.INSTANCE;
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                List list22 = list2;
                                                switch (b6) {
                                                    case 0:
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj2;
                                                        int iIntValue = ((Number) obj3).intValue();
                                                        Composer composer2 = (Composer) obj4;
                                                        int iIntValue2 = ((Number) obj5).intValue();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            i3 = iIntValue2 | (((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2);
                                                        } else {
                                                            i3 = iIntValue2;
                                                        }
                                                        if ((iIntValue2 & 48) == 0) {
                                                            i3 |= ((GapComposer) composer2).changed(iIntValue) ? 32 : 16;
                                                        }
                                                        GapComposer gapComposer2 = (GapComposer) composer2;
                                                        if (!gapComposer2.shouldExecute(i3 & 1, (i3 & 147) != 146)) {
                                                            gapComposer2.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Artist artist = (Artist) list22.get(iIntValue);
                                                            gapComposer2.startReplaceGroup(-1607709659);
                                                            LibraryKt.LibraryArtistListItem(menuState2, coroutineScope6, artist, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, companion), gapComposer2, 0);
                                                            gapComposer2.end(false);
                                                            break;
                                                        }
                                                    default:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj2;
                                                        int iIntValue3 = ((Number) obj3).intValue();
                                                        Composer composer3 = (Composer) obj4;
                                                        int iIntValue4 = ((Number) obj5).intValue();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            i4 = iIntValue4 | (((GapComposer) composer3).changed(lazyGridItemScopeImpl) ? 4 : 2);
                                                        } else {
                                                            i4 = iIntValue4;
                                                        }
                                                        if ((iIntValue4 & 48) == 0) {
                                                            i4 |= ((GapComposer) composer3).changed(iIntValue3) ? 32 : 16;
                                                        }
                                                        GapComposer gapComposer3 = (GapComposer) composer3;
                                                        if (!gapComposer3.shouldExecute(i4 & 1, (i4 & 147) != 146)) {
                                                            gapComposer3.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Artist artist2 = (Artist) list22.get(iIntValue3);
                                                            gapComposer3.startReplaceGroup(-244469462);
                                                            LibraryKt.LibraryArtistGridItem(menuState2, coroutineScope6, artist2, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, companion), gapComposer3, 0);
                                                            gapComposer3.end(false);
                                                            break;
                                                        }
                                                }
                                                return unit2;
                                            }
                                        }));
                                        break;
                                }
                                return unit;
                            }
                        };
                        gapComposer.updateRememberedValue(function1);
                        objRememberedValue17 = function1;
                    }
                    IntMath.LazyColumn(null, lazyListState, insetsPaddingValuesAsPaddingValues, null, null, null, false, null, (Function1) objRememberedValue17, gapComposer, 0, 505);
                    gapComposer.end(false);
                } else {
                    if (iOrdinal != 1) {
                        throw Format$$ExternalSyntheticOutline0.m(gapComposer, 1615337240, false);
                    }
                    gapComposer.startReplaceGroup(-1461886421);
                    SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
                    GridCells$Adaptive gridCells$Adaptive = new GridCells$Adaptive(128.0f + (((GridItemSize) libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$8.getValue()) == gridItemSize ? 24.0f : -24.0f) + CropImageView.DEFAULT_ASPECT_RATIO);
                    InsetsPaddingValues insetsPaddingValuesAsPaddingValues2 = OffsetKt.asPaddingValues((WindowInsets) gapComposer.consume(MainActivityKt.LocalPlayerAwareWindowInsets), gapComposer);
                    boolean zChanged4 = gapComposer.changed(mutableState6) | gapComposer.changed(mutableState5) | gapComposer.changed(menuState) | gapComposer.changedInstance(coroutineScope);
                    Object objRememberedValue18 = gapComposer.rememberedValue();
                    if (zChanged4 || objRememberedValue18 == neverEqualPolicy) {
                        final byte b2 = 1;
                        final ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl;
                        Function1 function12 = new Function1() { // from class: com.metrolist.music.ui.screens.library.LibraryArtistsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                byte b22 = b2;
                                Unit unit = Unit.INSTANCE;
                                final CoroutineScope coroutineScope6 = coroutineScope;
                                final MenuState menuState2 = menuState;
                                State state = mutableState5;
                                State state2 = mutableState6;
                                ComposableLambdaImpl composableLambdaImpl32 = composableLambdaImplRememberComposableLambda2;
                                ComposableLambdaImpl composableLambdaImpl4 = composableLambdaImpl3;
                                byte b3 = 2;
                                final byte b4 = 1;
                                switch (b22) {
                                    case 0:
                                        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
                                        lazyListIntervalContent.getClass();
                                        lazyListIntervalContent.item("filter", 0, new ComposableLambdaImpl(true, -1041303220, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl4, (byte) 12)));
                                        lazyListIntervalContent.item("header", 0, new ComposableLambdaImpl(true, 305093571, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl32, (byte) 13)));
                                        final List list = (List) state2.getValue();
                                        if (list.isEmpty()) {
                                            LazyListIntervalContent.item$default(lazyListIntervalContent, "empty_placeholder", null, new ComposableLambdaImpl(true, -1122646467, new PlayerKt$$ExternalSyntheticLambda74(state, (byte) 3)), 2);
                                        }
                                        LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda5 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 2);
                                        StatsScreenKt$$ExternalSyntheticLambda9 statsScreenKt$$ExternalSyntheticLambda9 = new StatsScreenKt$$ExternalSyntheticLambda9((byte) 25);
                                        int size = list.size();
                                        ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 = new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda5, list, (byte) 12);
                                        ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$12 = new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(statsScreenKt$$ExternalSyntheticLambda9, list, (byte) 13);
                                        final byte b5 = 0;
                                        lazyListIntervalContent.items(size, artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1, artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$12, new ComposableLambdaImpl(true, 802480018, new Function4() { // from class: com.metrolist.music.ui.screens.library.LibraryArtistsScreenKt$LibraryArtistsScreen$lambda$15$0$0$2$$inlined$items$3
                                            @Override // kotlin.jvm.functions.Function4
                                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                                int i3;
                                                int i4;
                                                byte b6 = b5;
                                                Unit unit2 = Unit.INSTANCE;
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                List list22 = list;
                                                switch (b6) {
                                                    case 0:
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj2;
                                                        int iIntValue = ((Number) obj3).intValue();
                                                        Composer composer2 = (Composer) obj4;
                                                        int iIntValue2 = ((Number) obj5).intValue();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            i3 = iIntValue2 | (((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2);
                                                        } else {
                                                            i3 = iIntValue2;
                                                        }
                                                        if ((iIntValue2 & 48) == 0) {
                                                            i3 |= ((GapComposer) composer2).changed(iIntValue) ? 32 : 16;
                                                        }
                                                        GapComposer gapComposer2 = (GapComposer) composer2;
                                                        if (!gapComposer2.shouldExecute(i3 & 1, (i3 & 147) != 146)) {
                                                            gapComposer2.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Artist artist = (Artist) list22.get(iIntValue);
                                                            gapComposer2.startReplaceGroup(-1607709659);
                                                            LibraryKt.LibraryArtistListItem(menuState2, coroutineScope6, artist, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, companion), gapComposer2, 0);
                                                            gapComposer2.end(false);
                                                            break;
                                                        }
                                                    default:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj2;
                                                        int iIntValue3 = ((Number) obj3).intValue();
                                                        Composer composer3 = (Composer) obj4;
                                                        int iIntValue4 = ((Number) obj5).intValue();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            i4 = iIntValue4 | (((GapComposer) composer3).changed(lazyGridItemScopeImpl) ? 4 : 2);
                                                        } else {
                                                            i4 = iIntValue4;
                                                        }
                                                        if ((iIntValue4 & 48) == 0) {
                                                            i4 |= ((GapComposer) composer3).changed(iIntValue3) ? 32 : 16;
                                                        }
                                                        GapComposer gapComposer3 = (GapComposer) composer3;
                                                        if (!gapComposer3.shouldExecute(i4 & 1, (i4 & 147) != 146)) {
                                                            gapComposer3.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Artist artist2 = (Artist) list22.get(iIntValue3);
                                                            gapComposer3.startReplaceGroup(-244469462);
                                                            LibraryKt.LibraryArtistGridItem(menuState2, coroutineScope6, artist2, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, companion), gapComposer3, 0);
                                                            gapComposer3.end(false);
                                                            break;
                                                        }
                                                }
                                                return unit2;
                                            }
                                        }));
                                        break;
                                    default:
                                        LazyGridIntervalContent lazyGridIntervalContent = (LazyGridIntervalContent) obj;
                                        lazyGridIntervalContent.getClass();
                                        lazyGridIntervalContent.item("filter", new StatsScreenKt$$ExternalSyntheticLambda9((byte) 26), 0, new ComposableLambdaImpl(true, 2001537965, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl4, (byte) 10)));
                                        lazyGridIntervalContent.item("header", new StatsScreenKt$$ExternalSyntheticLambda9((byte) 27), 0, new ComposableLambdaImpl(true, 1576382934, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl32, (byte) 11)));
                                        final List list2 = (List) state2.getValue();
                                        if (list2.isEmpty()) {
                                            LazyGridIntervalContent.item$default(lazyGridIntervalContent, null, new StatsScreenKt$$ExternalSyntheticLambda9((byte) 28), null, new ComposableLambdaImpl(true, -1886922062, new PlayerKt$$ExternalSyntheticLambda74(state, b3)), 5);
                                        }
                                        lazyGridIntervalContent.items(list2.size(), new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(new StatsScreenKt$$ExternalSyntheticLambda9((byte) 29), list2, (byte) 14), null, new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 1), list2, (byte) 15), new ComposableLambdaImpl(true, -1117249557, new Function4() { // from class: com.metrolist.music.ui.screens.library.LibraryArtistsScreenKt$LibraryArtistsScreen$lambda$15$0$0$2$$inlined$items$3
                                            @Override // kotlin.jvm.functions.Function4
                                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                                int i3;
                                                int i4;
                                                byte b6 = b4;
                                                Unit unit2 = Unit.INSTANCE;
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                List list22 = list2;
                                                switch (b6) {
                                                    case 0:
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj2;
                                                        int iIntValue = ((Number) obj3).intValue();
                                                        Composer composer2 = (Composer) obj4;
                                                        int iIntValue2 = ((Number) obj5).intValue();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            i3 = iIntValue2 | (((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2);
                                                        } else {
                                                            i3 = iIntValue2;
                                                        }
                                                        if ((iIntValue2 & 48) == 0) {
                                                            i3 |= ((GapComposer) composer2).changed(iIntValue) ? 32 : 16;
                                                        }
                                                        GapComposer gapComposer2 = (GapComposer) composer2;
                                                        if (!gapComposer2.shouldExecute(i3 & 1, (i3 & 147) != 146)) {
                                                            gapComposer2.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Artist artist = (Artist) list22.get(iIntValue);
                                                            gapComposer2.startReplaceGroup(-1607709659);
                                                            LibraryKt.LibraryArtistListItem(menuState2, coroutineScope6, artist, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, companion), gapComposer2, 0);
                                                            gapComposer2.end(false);
                                                            break;
                                                        }
                                                    default:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj2;
                                                        int iIntValue3 = ((Number) obj3).intValue();
                                                        Composer composer3 = (Composer) obj4;
                                                        int iIntValue4 = ((Number) obj5).intValue();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            i4 = iIntValue4 | (((GapComposer) composer3).changed(lazyGridItemScopeImpl) ? 4 : 2);
                                                        } else {
                                                            i4 = iIntValue4;
                                                        }
                                                        if ((iIntValue4 & 48) == 0) {
                                                            i4 |= ((GapComposer) composer3).changed(iIntValue3) ? 32 : 16;
                                                        }
                                                        GapComposer gapComposer3 = (GapComposer) composer3;
                                                        if (!gapComposer3.shouldExecute(i4 & 1, (i4 & 147) != 146)) {
                                                            gapComposer3.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Artist artist2 = (Artist) list22.get(iIntValue3);
                                                            gapComposer3.startReplaceGroup(-244469462);
                                                            LibraryKt.LibraryArtistGridItem(menuState2, coroutineScope6, artist2, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, companion), gapComposer3, 0);
                                                            gapComposer3.end(false);
                                                            break;
                                                        }
                                                }
                                                return unit2;
                                            }
                                        }));
                                        break;
                                }
                                return unit;
                            }
                        };
                        gapComposer.updateRememberedValue(function12);
                        objRememberedValue18 = function12;
                    }
                    z2 = true;
                    LifecyclesKt.LazyVerticalGrid(gridCells$Adaptive, null, lazyGridState, insetsPaddingValuesAsPaddingValues2, null, null, null, false, null, null, (Function1) objRememberedValue18, gapComposer, 0, 2034);
                    gapComposer = gapComposer;
                    gapComposer.end(false);
                }
                gapComposer.end(z2);
                libraryArtistsViewModel2 = libraryArtistsViewModel4;
            } else {
                mutableState = mutableStateCollectAsStateWithLifecycle6;
            }
            composableLambdaImpl = composableLambdaImplRememberComposableLambda;
            stateFlow = null;
            if (stateFlow != null) {
            }
            if (mutableStateCollectAsStateWithLifecycle == null) {
            }
            zChanged = gapComposer.changed(mutableStateCollectAsStateWithLifecycle) | gapComposer.changed(libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$22) | gapComposer.changed(lazyListStateRememberLazyListState) | gapComposer.changed(lazyGridStateRememberLazyGridState) | gapComposer.changed(mutableStateCurrentBackStackEntryAsState);
            mutableState2 = mutableStateCollectAsStateWithLifecycle;
            objRememberedValue = gapComposer.rememberedValue();
            if (zChanged) {
                libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$2 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$22;
                mutableState3 = mutableStateCollectAsStateWithLifecycle7;
                objRememberedValue = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$2$1(mutableState2, lazyListStateRememberLazyListState, lazyGridStateRememberLazyGridState, libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$2, mutableStateCurrentBackStackEntryAsState, null, (byte) 1);
                lazyListState = lazyListStateRememberLazyListState;
                lazyGridState = lazyGridStateRememberLazyGridState;
                gapComposer.updateRememberedValue(objRememberedValue);
                Stack.LaunchedEffect(gapComposer, bool2, (Function2) objRememberedValue);
                final MutableState mutableState52 = mutableState;
                LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$2 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$232 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$2;
                ChipKt$$ExternalSyntheticLambda1 chipKt$$ExternalSyntheticLambda12 = new ChipKt$$ExternalSyntheticLambda1((ViewModel) libraryArtistsViewModel4, mutableState4, softwareKeyboardController, mutableState52, (Enum) artistSortType, z, (Function1) anonymousClass2, (Function1) mimesKt$$ExternalSyntheticLambda0, (Object) libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$232, (Object) mutableState3, (byte) 3);
                final MutableState mutableState62 = mutableState3;
                final ComposableLambdaImpl composableLambdaImplRememberComposableLambda22 = Expect_jvmKt.rememberComposableLambda(824847725, chipKt$$ExternalSyntheticLambda12, gapComposer);
                FillElement fillElement2 = SizeKt.FillWholeMaxSize;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, fillElement2);
                ComposeUiNode.Companion.getClass();
                gapComposer.startReusableNode();
                if (gapComposer.inserting) {
                }
                Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                Stack.m389reconcileimpl(gapComposer);
                Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                iOrdinal = ((LibraryViewType) libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$232.getValue()).ordinal();
                if (iOrdinal != 0) {
                }
                gapComposer.end(z2);
                libraryArtistsViewModel2 = libraryArtistsViewModel4;
            }
        } else {
            gapComposer.skipToGroupEnd();
            libraryArtistsViewModel2 = libraryArtistsViewModel;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new AlbumScreenKt$$ExternalSyntheticLambda8((byte) 7, i, navHostController, function0, libraryArtistsViewModel2);
        }
    }

    public static final void LibraryMixScreen(final NavHostController navHostController, final ComposableLambdaImpl composableLambdaImpl, final LibraryViewType libraryViewType, final Function1 function1, LibraryMixViewModel libraryMixViewModel, Composer composer, final int i) {
        GapComposer gapComposer;
        final LibraryMixViewModel libraryMixViewModel2;
        int i2;
        LibraryMixViewModel libraryMixViewModel3;
        PlayerConnection playerConnection;
        MutableState mutableState;
        GridItemSize gridItemSize;
        MenuState menuState;
        MutableState mutableState2;
        MixSortType mixSortType;
        MutableState mutableState3;
        HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2 anonymousClass2;
        MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda0;
        Object obj;
        String str;
        SoftwareKeyboardController softwareKeyboardController;
        boolean z;
        GapComposer gapComposer2;
        Playlist playlist;
        Object obj2;
        boolean z2;
        List listSortedWith;
        Playlist playlist2;
        boolean z3;
        boolean z4;
        char c;
        LocalItem localItem;
        Playlist playlist3;
        boolean z5;
        boolean zMatchesNormalizedQuery;
        MutableState mutableStateCollectAsStateWithLifecycle;
        LazyListState lazyListState;
        LazyGridState lazyGridState;
        Object artistScreenKt$ArtistScreen$4$2$1;
        ComposableLambdaImpl composableLambdaImpl2;
        boolean z6;
        FillElement fillElement;
        LibraryMixViewModel libraryMixViewModel4;
        PullToRefreshStateImpl pullToRefreshStateImpl;
        Object obj3;
        Object obj4;
        ProvidableCompositionLocal providableCompositionLocal;
        ProvidableCompositionLocal providableCompositionLocal2;
        ProvidableCompositionLocal providableCompositionLocal3;
        Object obj5;
        GridCells$Adaptive gridCells$Adaptive;
        GapComposer gapComposer3;
        SavedStateHandle savedStateHandle;
        boolean z7;
        navHostController.getClass();
        libraryViewType.getClass();
        function1.getClass();
        GapComposer gapComposer4 = (GapComposer) composer;
        gapComposer4.startRestartGroup(-1925025701);
        int i3 = i | (gapComposer4.changedInstance(navHostController) ? 4 : 2) | (gapComposer4.changed(libraryViewType.ordinal()) ? 256 : 128) | (gapComposer4.changedInstance(function1) ? 2048 : 1024) | 8192;
        if (gapComposer4.shouldExecute(i3 & 1, (i3 & 9363) != 9362)) {
            gapComposer4.startDefaults();
            if ((i & 1) == 0 || gapComposer4.getDefaultsInvalid()) {
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) gapComposer4.consume(LocalViewModelStoreOwner.LocalViewModelStoreOwner);
                if (viewModelStoreOwner == null) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-57345);
                    libraryMixViewModel3 = (LibraryMixViewModel) UtilsKt.viewModel(Reflection.getOrCreateKotlinClass(LibraryMixViewModel.class), viewModelStoreOwner, MathKt.rememberHiltViewModelFactory(ViewModelKt.getViewModelProviderFactory(viewModelStoreOwner), gapComposer4), ViewModelKt.getViewModelCreationExtras(viewModelStoreOwner), gapComposer4);
                }
            } else {
                gapComposer4.skipToGroupEnd();
                i2 = i3 & (-57345);
                libraryMixViewModel3 = libraryMixViewModel;
            }
            int i4 = i2;
            gapComposer4.endDefaults();
            MenuState menuState2 = (MenuState) gapComposer4.consume(BottomSheetMenuKt.LocalMenuState);
            final HapticFeedback hapticFeedback = (HapticFeedback) gapComposer4.consume(CompositionLocalsKt.LocalHapticFeedback);
            SoftwareKeyboardController softwareKeyboardController2 = (SoftwareKeyboardController) gapComposer4.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
            String strStringResource = MathKt.stringResource(R.string.queue_searched_songs, gapComposer4);
            PlayerConnection playerConnection2 = (PlayerConnection) gapComposer4.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection2 == null) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer4.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final byte b = 0;
                    final LibraryMixViewModel libraryMixViewModel5 = libraryMixViewModel3;
                    recomposeScopeImplEndRestartGroup.block = new Function2(navHostController, composableLambdaImpl, libraryViewType, function1, libraryMixViewModel5, i, b) { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda0
                        public final /* synthetic */ byte $r8$classId;
                        public final /* synthetic */ NavHostController f$0;
                        public final /* synthetic */ ComposableLambdaImpl f$1;
                        public final /* synthetic */ LibraryViewType f$2;
                        public final /* synthetic */ Function1 f$3;
                        public final /* synthetic */ LibraryMixViewModel f$4;

                        {
                            this.$r8$classId = b;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj6, Object obj7) {
                            byte b2 = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj7).getClass();
                                    int iUpdateChangedFlags = Stack.updateChangedFlags(49);
                                    LibraryScreenKt.LibraryMixScreen(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj6, iUpdateChangedFlags);
                                    break;
                                default:
                                    ((Integer) obj7).getClass();
                                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(49);
                                    LibraryScreenKt.LibraryMixScreen(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj6, iUpdateChangedFlags2);
                                    break;
                            }
                            return unit;
                        }
                    };
                    return;
                }
                return;
            }
            MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle(playerConnection2.isEffectivelyPlaying, gapComposer4);
            MutableState mutableStateCollectAsStateWithLifecycle3 = FileSystemsKt.collectAsStateWithLifecycle(playerConnection2.mediaMetadata, gapComposer4);
            Preferences$Key preferences$Key = PreferenceKeysKt.MixSortTypeKey;
            ProvidableCompositionLocal providableCompositionLocal4 = AndroidCompositionLocals_androidKt.LocalContext;
            Context context = (Context) gapComposer4.consume(providableCompositionLocal4);
            Object objRememberedValue = gapComposer4.rememberedValue();
            Object obj6 = Composer.Companion.Empty;
            if (objRememberedValue == obj6) {
                objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer4);
                gapComposer4.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            Object objRememberedValue2 = gapComposer4.rememberedValue();
            if (objRememberedValue2 == obj6) {
                objRememberedValue2 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context).getData(), preferences$Key, (byte) 8));
                gapComposer4.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableStateCollectAsStateWithLifecycle4 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue2, MixSortType.CREATE_DATE, gapComposer4, 48);
            Object objRememberedValue3 = gapComposer4.rememberedValue();
            if (objRememberedValue3 == obj6) {
                objRememberedValue3 = new LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$2(mutableStateCollectAsStateWithLifecycle4, coroutineScope, context, preferences$Key);
                gapComposer4.updateRememberedValue(objRememberedValue3);
            }
            LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$2 libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$2 = (LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$2) objRememberedValue3;
            MixSortType mixSortType2 = (MixSortType) libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$2.component1();
            HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2 anonymousClass22 = new HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2(libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$2, (byte) 16);
            Preferences$Key preferences$Key2 = PreferenceKeysKt.MixSortDescendingKey;
            Boolean bool = Boolean.TRUE;
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = com.metrolist.music.utils.UtilsKt.rememberPreference(preferences$Key2, bool, gapComposer4, 48);
            boolean zBooleanValue = ((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue()).booleanValue();
            MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda02 = new MimesKt$$ExternalSyntheticLambda0((byte) 18, dataStoreKt$rememberPreference$1$1RememberPreference);
            Preferences$Key preferences$Key3 = PreferenceKeysKt.GridItemsSizeKey;
            Context context2 = (Context) gapComposer4.consume(providableCompositionLocal4);
            Object objRememberedValue4 = gapComposer4.rememberedValue();
            if (objRememberedValue4 == obj6) {
                objRememberedValue4 = Stack.createCompositionCoroutineScope(gapComposer4);
                gapComposer4.updateRememberedValue(objRememberedValue4);
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue4;
            Object objRememberedValue5 = gapComposer4.rememberedValue();
            if (objRememberedValue5 == obj6) {
                objRememberedValue5 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context2).getData(), preferences$Key3, (byte) 9));
                gapComposer4.updateRememberedValue(objRememberedValue5);
            }
            GridItemSize gridItemSize2 = GridItemSize.BIG;
            MutableState mutableStateCollectAsStateWithLifecycle5 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue5, gridItemSize2, gapComposer4, 48);
            Object objRememberedValue6 = gapComposer4.rememberedValue();
            if (objRememberedValue6 == obj6) {
                objRememberedValue6 = new LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$4(mutableStateCollectAsStateWithLifecycle5, coroutineScope2, context2, preferences$Key3);
                gapComposer4.updateRememberedValue(objRememberedValue6);
            }
            LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$4 libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$4 = (LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$4) objRememberedValue6;
            boolean zBooleanValue2 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.YtmSyncKey, bool, gapComposer4, 48).$state.getValue()).booleanValue();
            Object[] objArr = new Object[0];
            Object objRememberedValue7 = gapComposer4.rememberedValue();
            if (objRememberedValue7 == obj6) {
                objRememberedValue7 = new SearchScreenKt$$ExternalSyntheticLambda0((byte) 1);
                gapComposer4.updateRememberedValue(objRememberedValue7);
            }
            MutableState mutableState4 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue7, gapComposer4, 48);
            final MutableState mutableStateCollectAsStateWithLifecycle6 = FileSystemsKt.collectAsStateWithLifecycle(libraryMixViewModel3.searchQuery, gapComposer4);
            MutableState mutableStateCollectAsStateWithLifecycle7 = FileSystemsKt.collectAsStateWithLifecycle(libraryMixViewModel3.debouncedSearchQuery, gapComposer4);
            Object[] objArr2 = new Object[0];
            Object objRememberedValue8 = gapComposer4.rememberedValue();
            if (objRememberedValue8 == obj6) {
                objRememberedValue8 = new SearchScreenKt$$ExternalSyntheticLambda0((byte) 2);
                gapComposer4.updateRememberedValue(objRememberedValue8);
            }
            MutableState mutableState5 = (MutableState) SaverKt.rememberSaveable(objArr2, (Function0) objRememberedValue8, gapComposer4, 48);
            if (((Boolean) mutableState5.getValue()).booleanValue()) {
                gapComposer4.startReplaceGroup(-2035868986);
                boolean zChanged = gapComposer4.changed(mutableState5);
                Object objRememberedValue9 = gapComposer4.rememberedValue();
                if (zChanged || objRememberedValue9 == obj6) {
                    objRememberedValue9 = new PlayerKt$$ExternalSyntheticLambda7(mutableState5, (byte) 27);
                    gapComposer4.updateRememberedValue(objRememberedValue9);
                }
                Function0 function0 = (Function0) objRememberedValue9;
                boolean zChanged2 = gapComposer4.changed(mutableState5) | gapComposer4.changedInstance(navHostController);
                Object objRememberedValue10 = gapComposer4.rememberedValue();
                if (zChanged2 || objRememberedValue10 == obj6) {
                    z7 = false;
                    objRememberedValue10 = new LibraryMixScreenKt$$ExternalSyntheticLambda7(navHostController, mutableState5, (byte) 0);
                    gapComposer4.updateRememberedValue(objRememberedValue10);
                } else {
                    z7 = false;
                }
                gridItemSize = gridItemSize2;
                menuState = menuState2;
                mutableState2 = mutableStateCollectAsStateWithLifecycle3;
                mixSortType = mixSortType2;
                mutableState3 = mutableStateCollectAsStateWithLifecycle2;
                playerConnection = playerConnection2;
                mimesKt$$ExternalSyntheticLambda0 = mimesKt$$ExternalSyntheticLambda02;
                mutableState = mutableState5;
                anonymousClass2 = anonymousClass22;
                str = strStringResource;
                softwareKeyboardController = softwareKeyboardController2;
                obj = obj6;
                z = zBooleanValue;
                DialogKt.CreatePlaylistDialog(function0, null, false, (Function1) objRememberedValue10, gapComposer4, 0, 6);
                GapComposer gapComposer5 = gapComposer4;
                gapComposer5.end(z7);
                gapComposer2 = gapComposer5;
            } else {
                playerConnection = playerConnection2;
                mutableState = mutableState5;
                gridItemSize = gridItemSize2;
                GapComposer gapComposer6 = gapComposer4;
                menuState = menuState2;
                mutableState2 = mutableStateCollectAsStateWithLifecycle3;
                mixSortType = mixSortType2;
                mutableState3 = mutableStateCollectAsStateWithLifecycle2;
                anonymousClass2 = anonymousClass22;
                mimesKt$$ExternalSyntheticLambda0 = mimesKt$$ExternalSyntheticLambda02;
                obj = obj6;
                str = strStringResource;
                softwareKeyboardController = softwareKeyboardController2;
                z = zBooleanValue;
                gapComposer6.startReplaceGroup(-2035591257);
                gapComposer6.end(false);
                gapComposer2 = gapComposer6;
            }
            boolean zChanged3 = gapComposer2.changed(((Boolean) mutableState4.getValue()).booleanValue()) | gapComposer2.changed((String) mutableStateCollectAsStateWithLifecycle6.getValue()) | gapComposer2.changed((String) mutableStateCollectAsStateWithLifecycle7.getValue());
            Object objRememberedValue11 = gapComposer2.rememberedValue();
            if (zChanged3 || objRememberedValue11 == obj) {
                objRememberedValue11 = ((Boolean) mutableState4.getValue()).booleanValue() ? StringExtKt.normalizeForSearch((String) mutableStateCollectAsStateWithLifecycle6.getValue()) : StringExtKt.normalizeForSearch((String) mutableStateCollectAsStateWithLifecycle7.getValue());
                gapComposer2.updateRememberedValue(objRememberedValue11);
            }
            String str2 = (String) objRememberedValue11;
            final MutableState mutableStateCollectAsStateWithLifecycle8 = FileSystemsKt.collectAsStateWithLifecycle(libraryMixViewModel3.topValue, 50, gapComposer2, 48);
            String string = UUID.randomUUID().toString();
            string.getClass();
            String strStringResource2 = MathKt.stringResource(R.string.liked, gapComposer2);
            PlaylistEntity playlistEntity = new PlaylistEntity(string, strStringResource2, null, null, false, null, null, null, null, null, null, 16380);
            EmptyList emptyList = EmptyList.INSTANCE;
            Playlist playlist4 = new Playlist(playlistEntity, 0, emptyList);
            String string2 = UUID.randomUUID().toString();
            string2.getClass();
            String strStringResource3 = MathKt.stringResource(R.string.offline, gapComposer2);
            final Playlist playlist5 = new Playlist(new PlaylistEntity(string2, strStringResource3, null, null, false, null, null, null, null, null, null, 16380), 0, emptyList);
            String string3 = UUID.randomUUID().toString();
            string3.getClass();
            String str3 = MathKt.stringResource(R.string.my_top, gapComposer2) + ServerSentEventKt.SPACE + mutableStateCollectAsStateWithLifecycle8.getValue();
            final Playlist playlist6 = new Playlist(new PlaylistEntity(string3, str3, null, null, false, null, null, null, null, null, null, 16380), 0, emptyList);
            String string4 = UUID.randomUUID().toString();
            string4.getClass();
            String strStringResource4 = MathKt.stringResource(R.string.cached_playlist, gapComposer2);
            Playlist playlist7 = new Playlist(new PlaylistEntity(string4, strStringResource4, null, null, false, null, null, null, null, null, null, 16380), 0, emptyList);
            String string5 = UUID.randomUUID().toString();
            string5.getClass();
            String strStringResource5 = MathKt.stringResource(R.string.uploaded_playlist, gapComposer2);
            final Playlist playlist8 = new Playlist(new PlaylistEntity(string5, strStringResource5, null, null, false, null, null, null, null, null, null, 16380), 0, emptyList);
            boolean zBooleanValue3 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.ShowLikedPlaylistKey, bool, gapComposer2, 48).$state.getValue()).booleanValue();
            boolean zBooleanValue4 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.ShowDownloadedPlaylistKey, bool, gapComposer2, 48).$state.getValue()).booleanValue();
            boolean zBooleanValue5 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.ShowTopPlaylistKey, bool, gapComposer2, 48).$state.getValue()).booleanValue();
            boolean zBooleanValue6 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.ShowCachedPlaylistKey, bool, gapComposer2, 48).$state.getValue()).booleanValue();
            boolean zBooleanValue7 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.ShowUploadedPlaylistKey, bool, gapComposer2, 48).$state.getValue()).booleanValue();
            boolean z8 = zBooleanValue3 && StringExtKt.matchesNormalizedQuery(str2, strStringResource2);
            boolean z9 = zBooleanValue4 && StringExtKt.matchesNormalizedQuery(str2, strStringResource3);
            boolean z10 = zBooleanValue5 && StringExtKt.matchesNormalizedQuery(str2, str3);
            boolean z11 = zBooleanValue7 && StringExtKt.matchesNormalizedQuery(str2, strStringResource5);
            boolean z12 = zBooleanValue6 && StringExtKt.matchesNormalizedQuery(str2, strStringResource4);
            final boolean z13 = z11;
            MutableState mutableStateCollectAsStateWithLifecycle9 = FileSystemsKt.collectAsStateWithLifecycle(libraryMixViewModel3.albums, gapComposer2);
            MutableState mutableStateCollectAsStateWithLifecycle10 = FileSystemsKt.collectAsStateWithLifecycle(libraryMixViewModel3.artists, gapComposer2);
            MutableState mutableStateCollectAsStateWithLifecycle11 = FileSystemsKt.collectAsStateWithLifecycle(libraryMixViewModel3.songs, gapComposer2);
            final boolean z14 = z10;
            ArrayList arrayListPlus = CollectionsKt.plus((Iterable) FileSystemsKt.collectAsStateWithLifecycle(libraryMixViewModel3.playlists, gapComposer2).getValue(), (Collection) CollectionsKt.plus((Iterable) mutableStateCollectAsStateWithLifecycle10.getValue(), (Collection) mutableStateCollectAsStateWithLifecycle9.getValue()));
            Locale locale = ((androidx.compose.ui.text.intl.Locale) gapComposer2.consume(CompositionLocalsKt.LocalLocale)).platformLocale;
            boolean zChanged4 = gapComposer2.changed(locale);
            Object objRememberedValue12 = gapComposer2.rememberedValue();
            if (zChanged4 || objRememberedValue12 == obj) {
                Collator collator = Collator.getInstance(locale);
                playlist = playlist7;
                collator.setStrength(0);
                gapComposer2.updateRememberedValue(collator);
                obj2 = collator;
            } else {
                playlist = playlist7;
                obj2 = objRememberedValue12;
            }
            Collator collator2 = (Collator) obj2;
            int iOrdinal = mixSortType.ordinal();
            if (iOrdinal != 0) {
                z2 = z12;
                if (iOrdinal == 1) {
                    collator2.getClass();
                    listSortedWith = CollectionsKt.sortedWith(arrayListPlus, new DatabaseDao$songs$lambda$0$$inlined$compareBy$1(collator2, (byte) 20));
                } else if (iOrdinal != 2) {
                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                    return;
                } else {
                    final byte b2 = 1;
                    listSortedWith = CollectionsKt.sortedWith(arrayListPlus, new Comparator() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$LibraryMixScreen$$inlined$sortedBy$1
                        @Override // java.util.Comparator
                        public final int compare(Object obj7, Object obj8) {
                            LocalDateTime localDateTimeNow;
                            LocalDateTime localDateTimeNow2;
                            LocalDateTime localDateTimeNow3;
                            LocalDateTime localDateTimeNow4;
                            switch (b2) {
                                case 0:
                                    LocalItem localItem2 = (LocalItem) obj7;
                                    if (localItem2 != null) {
                                        if (localItem2 instanceof Album) {
                                            localDateTimeNow = ((Album) localItem2).album.bookmarkedAt;
                                        } else if (localItem2 instanceof Artist) {
                                            localDateTimeNow = ((Artist) localItem2).artist.bookmarkedAt;
                                        } else if (localItem2 instanceof Playlist) {
                                            localDateTimeNow = ((Playlist) localItem2).playlist.createdAt;
                                        } else if (localItem2 instanceof Song) {
                                            localDateTimeNow = LocalDateTime.now();
                                        }
                                        LocalItem localItem3 = (LocalItem) obj8;
                                        if (localItem3 != null) {
                                            if (localItem3 instanceof Album) {
                                                localDateTimeNow2 = ((Album) localItem3).album.bookmarkedAt;
                                            } else if (localItem3 instanceof Artist) {
                                                localDateTimeNow2 = ((Artist) localItem3).artist.bookmarkedAt;
                                            } else if (localItem3 instanceof Playlist) {
                                                localDateTimeNow2 = ((Playlist) localItem3).playlist.createdAt;
                                            } else if (localItem3 instanceof Song) {
                                                localDateTimeNow2 = LocalDateTime.now();
                                            }
                                            break;
                                        }
                                    }
                                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                                    break;
                                default:
                                    LocalItem localItem4 = (LocalItem) obj7;
                                    if (localItem4 != null) {
                                        if (localItem4 instanceof Album) {
                                            localDateTimeNow3 = ((Album) localItem4).album.lastUpdateTime;
                                        } else if (localItem4 instanceof Artist) {
                                            localDateTimeNow3 = ((Artist) localItem4).artist.lastUpdateTime;
                                        } else if (localItem4 instanceof Playlist) {
                                            localDateTimeNow3 = ((Playlist) localItem4).playlist.lastUpdateTime;
                                        } else if (localItem4 instanceof Song) {
                                            localDateTimeNow3 = LocalDateTime.now();
                                        }
                                        LocalItem localItem5 = (LocalItem) obj8;
                                        if (localItem5 != null) {
                                            if (localItem5 instanceof Album) {
                                                localDateTimeNow4 = ((Album) localItem5).album.lastUpdateTime;
                                            } else if (localItem5 instanceof Artist) {
                                                localDateTimeNow4 = ((Artist) localItem5).artist.lastUpdateTime;
                                            } else if (localItem5 instanceof Playlist) {
                                                localDateTimeNow4 = ((Playlist) localItem5).playlist.lastUpdateTime;
                                            } else if (localItem5 instanceof Song) {
                                                localDateTimeNow4 = LocalDateTime.now();
                                            }
                                            break;
                                        }
                                    }
                                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                                    break;
                            }
                            return 0;
                        }
                    });
                }
            } else {
                z2 = z12;
                final byte b3 = 0;
                listSortedWith = CollectionsKt.sortedWith(arrayListPlus, new Comparator() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$LibraryMixScreen$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj7, Object obj8) {
                        LocalDateTime localDateTimeNow;
                        LocalDateTime localDateTimeNow2;
                        LocalDateTime localDateTimeNow3;
                        LocalDateTime localDateTimeNow4;
                        switch (b3) {
                            case 0:
                                LocalItem localItem2 = (LocalItem) obj7;
                                if (localItem2 != null) {
                                    if (localItem2 instanceof Album) {
                                        localDateTimeNow = ((Album) localItem2).album.bookmarkedAt;
                                    } else if (localItem2 instanceof Artist) {
                                        localDateTimeNow = ((Artist) localItem2).artist.bookmarkedAt;
                                    } else if (localItem2 instanceof Playlist) {
                                        localDateTimeNow = ((Playlist) localItem2).playlist.createdAt;
                                    } else if (localItem2 instanceof Song) {
                                        localDateTimeNow = LocalDateTime.now();
                                    }
                                    LocalItem localItem3 = (LocalItem) obj8;
                                    if (localItem3 != null) {
                                        if (localItem3 instanceof Album) {
                                            localDateTimeNow2 = ((Album) localItem3).album.bookmarkedAt;
                                        } else if (localItem3 instanceof Artist) {
                                            localDateTimeNow2 = ((Artist) localItem3).artist.bookmarkedAt;
                                        } else if (localItem3 instanceof Playlist) {
                                            localDateTimeNow2 = ((Playlist) localItem3).playlist.createdAt;
                                        } else if (localItem3 instanceof Song) {
                                            localDateTimeNow2 = LocalDateTime.now();
                                        }
                                        break;
                                    }
                                }
                                PathKt$$ExternalSyntheticBUOutline0.m$1();
                                break;
                            default:
                                LocalItem localItem4 = (LocalItem) obj7;
                                if (localItem4 != null) {
                                    if (localItem4 instanceof Album) {
                                        localDateTimeNow3 = ((Album) localItem4).album.lastUpdateTime;
                                    } else if (localItem4 instanceof Artist) {
                                        localDateTimeNow3 = ((Artist) localItem4).artist.lastUpdateTime;
                                    } else if (localItem4 instanceof Playlist) {
                                        localDateTimeNow3 = ((Playlist) localItem4).playlist.lastUpdateTime;
                                    } else if (localItem4 instanceof Song) {
                                        localDateTimeNow3 = LocalDateTime.now();
                                    }
                                    LocalItem localItem5 = (LocalItem) obj8;
                                    if (localItem5 != null) {
                                        if (localItem5 instanceof Album) {
                                            localDateTimeNow4 = ((Album) localItem5).album.lastUpdateTime;
                                        } else if (localItem5 instanceof Artist) {
                                            localDateTimeNow4 = ((Artist) localItem5).artist.lastUpdateTime;
                                        } else if (localItem5 instanceof Playlist) {
                                            localDateTimeNow4 = ((Playlist) localItem5).playlist.lastUpdateTime;
                                        } else if (localItem5 instanceof Song) {
                                            localDateTimeNow4 = LocalDateTime.now();
                                        }
                                        break;
                                    }
                                }
                                PathKt$$ExternalSyntheticBUOutline0.m$1();
                                break;
                        }
                        return 0;
                    }
                });
            }
            Collection collectionReversed = CollectionsKt__IterablesKt.reversed(listSortedWith, z);
            if (!StringsKt.isBlank(str2)) {
                collectionReversed = CollectionsKt.plus((Iterable) mutableStateCollectAsStateWithLifecycle11.getValue(), collectionReversed);
            }
            boolean zChanged5 = gapComposer2.changed(collectionReversed) | gapComposer2.changed(str2) | gapComposer2.changed(collator2);
            Object objRememberedValue13 = gapComposer2.rememberedValue();
            if (zChanged5 || objRememberedValue13 == obj) {
                ArrayList arrayList = new ArrayList();
                Iterator it = collectionReversed.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Iterator it2 = it;
                    LocalItem localItem2 = (LocalItem) next;
                    boolean z15 = z;
                    if (localItem2 == null) {
                        localItem = localItem2;
                        c = 65535;
                    } else if (localItem2 instanceof Song) {
                        localItem = localItem2;
                        c = 0;
                    } else if (localItem2 instanceof Album) {
                        localItem = localItem2;
                        c = 1;
                    } else if (localItem2 instanceof Artist) {
                        localItem = localItem2;
                        c = 2;
                    } else if (localItem2 instanceof Playlist) {
                        localItem = localItem2;
                        c = 3;
                    } else {
                        c = 65534;
                        localItem = localItem2;
                    }
                    if (c == 0) {
                        playlist3 = playlist4;
                        z5 = z9;
                        Song song = (Song) localItem;
                        List orderedArtists = song.getOrderedArtists();
                        SongEntity songEntity = song.song;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(orderedArtists, 10));
                        Iterator it3 = orderedArtists.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((ArtistEntity) it3.next()).name);
                        }
                        String[] strArr = (String[]) arrayList2.toArray(new String[0]);
                        Headers.Builder builder = new Headers.Builder(3);
                        builder.add(songEntity.title);
                        builder.add(songEntity.albumName);
                        builder.addSpread(strArr);
                        ArrayList arrayList3 = builder.namesAndValues;
                        zMatchesNormalizedQuery = StringExtKt.matchesNormalizedQuery(str2, (String[]) arrayList3.toArray(new String[arrayList3.size()]));
                    } else if (c != 1) {
                        if (c == 2) {
                            zMatchesNormalizedQuery = StringExtKt.matchesNormalizedQuery(str2, ((Artist) localItem).artist.name);
                        } else {
                            if (c != 3) {
                                PathKt$$ExternalSyntheticBUOutline0.m$1();
                                return;
                            }
                            zMatchesNormalizedQuery = StringExtKt.matchesNormalizedQuery(str2, ((Playlist) localItem).playlist.name);
                        }
                        playlist3 = playlist4;
                        z5 = z9;
                    } else {
                        Album album = (Album) localItem;
                        List list = album.artists;
                        z5 = z9;
                        playlist3 = playlist4;
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(((ArtistEntity) it4.next()).name);
                        }
                        String[] strArr2 = (String[]) arrayList4.toArray(new String[0]);
                        Headers.Builder builder2 = new Headers.Builder(2);
                        builder2.add(album.album.title);
                        builder2.addSpread(strArr2);
                        ArrayList arrayList5 = builder2.namesAndValues;
                        zMatchesNormalizedQuery = StringExtKt.matchesNormalizedQuery(str2, (String[]) arrayList5.toArray(new String[arrayList5.size()]));
                    }
                    if (zMatchesNormalizedQuery) {
                        arrayList.add(next);
                    }
                    it = it2;
                    z = z15;
                    z9 = z5;
                    playlist4 = playlist3;
                }
                playlist2 = playlist4;
                z3 = z9;
                z4 = z;
                if (StringsKt.isBlank(str2)) {
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList6 = new ArrayList();
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj7 = arrayList.get(i5);
                        i5++;
                        if (hashSet.add(((LocalItem) obj7).getId())) {
                            arrayList6.add(obj7);
                        }
                    }
                    objRememberedValue13 = arrayList6;
                } else {
                    List listSortedWith2 = CollectionsKt.sortedWith(arrayList, new ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0((byte) 2, new MainActivity$$ExternalSyntheticLambda0((byte) 16, collator2)));
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj8 : listSortedWith2) {
                        if (hashSet2.add(((LocalItem) obj8).getId())) {
                            arrayList7.add(obj8);
                        }
                    }
                    objRememberedValue13 = arrayList7;
                }
                gapComposer2.updateRememberedValue(objRememberedValue13);
            } else {
                playlist2 = playlist4;
                z3 = z9;
                z4 = z;
            }
            final List list2 = (List) objRememberedValue13;
            Object objRememberedValue14 = gapComposer2.rememberedValue();
            if (objRememberedValue14 == obj) {
                objRememberedValue14 = Stack.createCompositionCoroutineScope(gapComposer2);
                gapComposer2.updateRememberedValue(objRememberedValue14);
            }
            final CoroutineScope coroutineScope3 = (CoroutineScope) objRememberedValue14;
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(gapComposer2);
            LazyGridState lazyGridStateRememberLazyGridState = LazyGridStateKt.rememberLazyGridState(gapComposer2);
            MutableState mutableStateCurrentBackStackEntryAsState = IntMath.currentBackStackEntryAsState(navHostController, gapComposer2);
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) mutableStateCurrentBackStackEntryAsState.getValue();
            ReadonlyStateFlow stateFlow = (navBackStackEntry == null || (savedStateHandle = navBackStackEntry.getSavedStateHandle()) == null) ? null : savedStateHandle.getStateFlow(Boolean.FALSE, "scrollToTop");
            if (stateFlow == null) {
                gapComposer2.startReplaceGroup(-2027778359);
                gapComposer2.end(false);
                mutableStateCollectAsStateWithLifecycle = null;
            } else {
                gapComposer2.startReplaceGroup(1181513784);
                mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(stateFlow, gapComposer2);
                gapComposer2.end(false);
            }
            Boolean bool2 = mutableStateCollectAsStateWithLifecycle != null ? (Boolean) mutableStateCollectAsStateWithLifecycle.getValue() : null;
            boolean zChanged6 = gapComposer2.changed(mutableStateCollectAsStateWithLifecycle) | ((i4 & 896) == 256) | gapComposer2.changed(lazyListStateRememberLazyListState) | gapComposer2.changed(lazyGridStateRememberLazyGridState) | gapComposer2.changed(mutableStateCurrentBackStackEntryAsState);
            Object objRememberedValue15 = gapComposer2.rememberedValue();
            if (zChanged6 || objRememberedValue15 == obj) {
                lazyListState = lazyListStateRememberLazyListState;
                lazyGridState = lazyGridStateRememberLazyGridState;
                objRememberedValue15 = new LibraryMixScreenKt$LibraryMixScreen$6$1(mutableStateCollectAsStateWithLifecycle, libraryViewType, lazyListState, lazyGridState, mutableStateCurrentBackStackEntryAsState, null, (byte) 0);
                gapComposer2.updateRememberedValue(objRememberedValue15);
            } else {
                lazyListState = lazyListStateRememberLazyListState;
                lazyGridState = lazyGridStateRememberLazyGridState;
            }
            Stack.LaunchedEffect(gapComposer2, bool2, (Function2) objRememberedValue15);
            boolean zChanged7 = gapComposer2.changed(zBooleanValue2) | gapComposer2.changedInstance(libraryMixViewModel3);
            Object objRememberedValue16 = gapComposer2.rememberedValue();
            if (zChanged7 || objRememberedValue16 == obj) {
                objRememberedValue16 = new Updater$checkForUpdate$2(zBooleanValue2, (Object) libraryMixViewModel3, (Continuation) null, (byte) 7);
                gapComposer2.updateRememberedValue(objRememberedValue16);
            }
            Stack.LaunchedEffect(gapComposer2, Unit.INSTANCE, (Function2) objRememberedValue16);
            final MenuState menuState3 = menuState;
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(1121020815, new ChipKt$$ExternalSyntheticLambda1((ViewModel) libraryMixViewModel3, mutableState4, softwareKeyboardController, mutableStateCollectAsStateWithLifecycle6, (Enum) mixSortType, z4, (Function1) anonymousClass2, (Function1) mimesKt$$ExternalSyntheticLambda0, (Object) function1, (Object) libraryViewType, (byte) 4), gapComposer2);
            MutableState mutableStateCollectAsStateWithLifecycle12 = FileSystemsKt.collectAsStateWithLifecycle(libraryMixViewModel3.isRefreshing, gapComposer2);
            PullToRefreshStateImpl pullToRefreshStateImplRememberPullToRefreshState = coil3.size.SizeKt.rememberPullToRefreshState(gapComposer2);
            FillElement fillElement2 = SizeKt.FillWholeMaxSize;
            boolean zBooleanValue8 = ((Boolean) mutableStateCollectAsStateWithLifecycle12.getValue()).booleanValue();
            boolean zChangedInstance = gapComposer2.changedInstance(libraryMixViewModel3);
            Object objRememberedValue17 = gapComposer2.rememberedValue();
            if (zChangedInstance || objRememberedValue17 == obj) {
                LibraryMixViewModel libraryMixViewModel6 = libraryMixViewModel3;
                composableLambdaImpl2 = composableLambdaImplRememberComposableLambda;
                z6 = zBooleanValue8;
                fillElement = fillElement2;
                artistScreenKt$ArtistScreen$4$2$1 = new ArtistScreenKt$ArtistScreen$4$2$1(0, libraryMixViewModel6, LibraryMixViewModel.class, "refresh", "refresh()V", 0, (byte) 23);
                libraryMixViewModel4 = libraryMixViewModel6;
                gapComposer2.updateRememberedValue(artistScreenKt$ArtistScreen$4$2$1);
            } else {
                composableLambdaImpl2 = composableLambdaImplRememberComposableLambda;
                libraryMixViewModel4 = libraryMixViewModel3;
                z6 = zBooleanValue8;
                artistScreenKt$ArtistScreen$4$2$1 = objRememberedValue17;
                fillElement = fillElement2;
            }
            Modifier modifierThen = fillElement.then(new PullToRefreshElement(z6, (Function0) ((KFunction) artistScreenKt$ArtistScreen$4$2$1), true, pullToRefreshStateImplRememberPullToRefreshState, PullToRefreshDefaults.PositionalThreshold));
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(gapComposer2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer2, modifierThen);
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
            int iOrdinal2 = libraryViewType.ordinal();
            if (iOrdinal2 == 0) {
                final ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl2;
                final boolean z16 = z8;
                Object obj9 = obj;
                pullToRefreshStateImpl = pullToRefreshStateImplRememberPullToRefreshState;
                final PlayerConnection playerConnection3 = playerConnection;
                final Playlist playlist9 = playlist;
                final boolean z17 = z2;
                final boolean z18 = z3;
                final Playlist playlist10 = playlist2;
                gapComposer2.startReplaceGroup(-1563856221);
                ProvidableCompositionLocal providableCompositionLocal5 = MainActivityKt.LocalPlayerAwareWindowInsets;
                InsetsPaddingValues insetsPaddingValuesAsPaddingValues = OffsetKt.asPaddingValues((WindowInsets) gapComposer2.consume(providableCompositionLocal5), gapComposer2);
                boolean zChanged8 = gapComposer2.changed(z16) | gapComposer2.changedInstance(navHostController) | gapComposer2.changed(playlist10) | gapComposer2.changed(z18) | gapComposer2.changed(playlist5) | gapComposer2.changed(z17) | gapComposer2.changed(playlist9) | gapComposer2.changed(z14) | gapComposer2.changed(mutableStateCollectAsStateWithLifecycle8) | gapComposer2.changed(playlist6) | gapComposer2.changed(z13) | gapComposer2.changed(playlist8) | gapComposer2.changedInstance(list2) | gapComposer2.changedInstance(hapticFeedback) | gapComposer2.changed(menuState3) | gapComposer2.changedInstance(coroutineScope3) | gapComposer2.changed(mutableState2) | gapComposer2.changed(mutableState3) | gapComposer2.changedInstance(playerConnection3) | gapComposer2.changed(str) | gapComposer2.changed(mutableStateCollectAsStateWithLifecycle6);
                GapComposer gapComposer7 = gapComposer2;
                Object objRememberedValue18 = gapComposer7.rememberedValue();
                if (zChanged8) {
                    obj3 = obj9;
                } else {
                    obj3 = obj9;
                    if (objRememberedValue18 != obj3) {
                        providableCompositionLocal = providableCompositionLocal5;
                        obj4 = obj3;
                        gapComposer = gapComposer7;
                    }
                    IntMath.LazyColumn(null, lazyListState, insetsPaddingValuesAsPaddingValues, null, null, null, false, null, (Function1) objRememberedValue18, gapComposer, 0, 505);
                    gapComposer.end(false);
                    providableCompositionLocal2 = providableCompositionLocal;
                }
                final byte b4 = 1;
                final String str4 = str;
                obj4 = obj3;
                final MutableState mutableState6 = mutableState3;
                final MutableState mutableState7 = mutableState2;
                providableCompositionLocal = providableCompositionLocal5;
                objRememberedValue18 = new Function1() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj10) {
                        byte b5 = b4;
                        MutableState mutableState8 = mutableStateCollectAsStateWithLifecycle6;
                        final Playlist playlist11 = playlist8;
                        final Playlist playlist12 = playlist6;
                        final MutableState mutableState9 = mutableStateCollectAsStateWithLifecycle8;
                        final Playlist playlist13 = playlist9;
                        final Playlist playlist14 = playlist5;
                        final Playlist playlist15 = playlist10;
                        ComposableLambdaImpl composableLambdaImpl4 = composableLambdaImpl3;
                        ComposableLambdaImpl composableLambdaImpl5 = composableLambdaImpl;
                        boolean z19 = z13;
                        boolean z20 = z14;
                        boolean z21 = z17;
                        boolean z22 = z18;
                        boolean z23 = z16;
                        switch (b5) {
                            case 0:
                                LazyGridIntervalContent lazyGridIntervalContent = (LazyGridIntervalContent) obj10;
                                lazyGridIntervalContent.getClass();
                                lazyGridIntervalContent.item("filter", new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 5), 0, new ComposableLambdaImpl(true, -1311929905, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl5, (byte) 16)));
                                lazyGridIntervalContent.item("header", new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 9), 0, new ComposableLambdaImpl(true, -1642035976, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl4, (byte) 17)));
                                final NavHostController navHostController2 = navHostController;
                                if (z23) {
                                    final byte b6 = 5;
                                    LazyGridIntervalContent.item$default(lazyGridIntervalContent, "likedPlaylist", null, new LoginScreenKt$$ExternalSyntheticLambda4((byte) 27), new ComposableLambdaImpl(true, 1969182548, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                            byte b7 = b6;
                                            Unit unit = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                            NavHostController navHostController3 = navHostController2;
                                            switch (b7) {
                                                case 0:
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl.getClass();
                                                    if ((iIntValue & 6) == 0) {
                                                        iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer8 = (GapComposer) composer2;
                                                    if (!gapComposer8.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                        gapComposer8.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance2 = gapComposer8.changedInstance(navHostController3);
                                                        Object objRememberedValue19 = gapComposer8.rememberedValue();
                                                        if (zChangedInstance2 || objRememberedValue19 == neverEqualPolicy) {
                                                            objRememberedValue19 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController3, (byte) 1);
                                                            gapComposer8.updateRememberedValue(objRememberedValue19);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue19, 15)), true, null, null, gapComposer8, 384, 24);
                                                        break;
                                                    }
                                                case 1:
                                                    LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                    Composer composer3 = (Composer) obj12;
                                                    int iIntValue2 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl2.getClass();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer9 = (GapComposer) composer3;
                                                    if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                        gapComposer9.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController3);
                                                        Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                        if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                            objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 23);
                                                            gapComposer9.updateRememberedValue(objRememberedValue20);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                        break;
                                                    }
                                                case 2:
                                                    LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                    Composer composer4 = (Composer) obj12;
                                                    int iIntValue3 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl3.getClass();
                                                    if ((iIntValue3 & 6) == 0) {
                                                        iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer10 = (GapComposer) composer4;
                                                    if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                        gapComposer10.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController3);
                                                        Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                        if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                            objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 25);
                                                            gapComposer10.updateRememberedValue(objRememberedValue21);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                        break;
                                                    }
                                                case 3:
                                                    LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                    Composer composer5 = (Composer) obj12;
                                                    int iIntValue4 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl4.getClass();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer11 = (GapComposer) composer5;
                                                    if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                        gapComposer11.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController3);
                                                        Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                        if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                            objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 28);
                                                            gapComposer11.updateRememberedValue(objRememberedValue22);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                        break;
                                                    }
                                                case 4:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer6 = (Composer) obj12;
                                                    int iIntValue5 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl.getClass();
                                                    if ((iIntValue5 & 6) == 0) {
                                                        iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer12 = (GapComposer) composer6;
                                                    if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                        gapComposer12.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController3);
                                                        Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                        if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                            objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 24);
                                                            gapComposer12.updateRememberedValue(objRememberedValue23);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                        break;
                                                    }
                                                case 5:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer7 = (Composer) obj12;
                                                    int iIntValue6 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl2.getClass();
                                                    if ((iIntValue6 & 6) == 0) {
                                                        iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer13 = (GapComposer) composer7;
                                                    if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                        gapComposer13.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController3);
                                                        Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                        if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                            objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 26);
                                                            gapComposer13.updateRememberedValue(objRememberedValue24);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                        break;
                                                    }
                                                case 6:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer8 = (Composer) obj12;
                                                    int iIntValue7 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl3.getClass();
                                                    if ((iIntValue7 & 6) == 0) {
                                                        iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer14 = (GapComposer) composer8;
                                                    if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                        gapComposer14.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController3);
                                                        Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                        if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                            objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 29);
                                                            gapComposer14.updateRememberedValue(objRememberedValue25);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                        break;
                                                    }
                                                default:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer9 = (Composer) obj12;
                                                    int iIntValue8 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl4.getClass();
                                                    if ((iIntValue8 & 6) == 0) {
                                                        iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer15 = (GapComposer) composer9;
                                                    if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                        gapComposer15.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController3);
                                                        Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                        if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                            objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 27);
                                                            gapComposer15.updateRememberedValue(objRememberedValue26);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                        break;
                                                    }
                                            }
                                            return unit;
                                        }
                                    }), 2);
                                }
                                if (z22) {
                                    final byte b7 = 6;
                                    LazyGridIntervalContent.item$default(lazyGridIntervalContent, "downloadedPlaylist", null, new LoginScreenKt$$ExternalSyntheticLambda4((byte) 28), new ComposableLambdaImpl(true, -998963907, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                            byte b72 = b7;
                                            Unit unit = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                            NavHostController navHostController3 = navHostController2;
                                            switch (b72) {
                                                case 0:
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl.getClass();
                                                    if ((iIntValue & 6) == 0) {
                                                        iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer8 = (GapComposer) composer2;
                                                    if (!gapComposer8.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                        gapComposer8.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance2 = gapComposer8.changedInstance(navHostController3);
                                                        Object objRememberedValue19 = gapComposer8.rememberedValue();
                                                        if (zChangedInstance2 || objRememberedValue19 == neverEqualPolicy) {
                                                            objRememberedValue19 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController3, (byte) 1);
                                                            gapComposer8.updateRememberedValue(objRememberedValue19);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue19, 15)), true, null, null, gapComposer8, 384, 24);
                                                        break;
                                                    }
                                                case 1:
                                                    LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                    Composer composer3 = (Composer) obj12;
                                                    int iIntValue2 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl2.getClass();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer9 = (GapComposer) composer3;
                                                    if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                        gapComposer9.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController3);
                                                        Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                        if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                            objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 23);
                                                            gapComposer9.updateRememberedValue(objRememberedValue20);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                        break;
                                                    }
                                                case 2:
                                                    LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                    Composer composer4 = (Composer) obj12;
                                                    int iIntValue3 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl3.getClass();
                                                    if ((iIntValue3 & 6) == 0) {
                                                        iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer10 = (GapComposer) composer4;
                                                    if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                        gapComposer10.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController3);
                                                        Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                        if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                            objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 25);
                                                            gapComposer10.updateRememberedValue(objRememberedValue21);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                        break;
                                                    }
                                                case 3:
                                                    LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                    Composer composer5 = (Composer) obj12;
                                                    int iIntValue4 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl4.getClass();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer11 = (GapComposer) composer5;
                                                    if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                        gapComposer11.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController3);
                                                        Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                        if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                            objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 28);
                                                            gapComposer11.updateRememberedValue(objRememberedValue22);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                        break;
                                                    }
                                                case 4:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer6 = (Composer) obj12;
                                                    int iIntValue5 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl.getClass();
                                                    if ((iIntValue5 & 6) == 0) {
                                                        iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer12 = (GapComposer) composer6;
                                                    if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                        gapComposer12.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController3);
                                                        Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                        if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                            objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 24);
                                                            gapComposer12.updateRememberedValue(objRememberedValue23);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                        break;
                                                    }
                                                case 5:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer7 = (Composer) obj12;
                                                    int iIntValue6 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl2.getClass();
                                                    if ((iIntValue6 & 6) == 0) {
                                                        iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer13 = (GapComposer) composer7;
                                                    if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                        gapComposer13.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController3);
                                                        Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                        if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                            objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 26);
                                                            gapComposer13.updateRememberedValue(objRememberedValue24);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                        break;
                                                    }
                                                case 6:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer8 = (Composer) obj12;
                                                    int iIntValue7 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl3.getClass();
                                                    if ((iIntValue7 & 6) == 0) {
                                                        iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer14 = (GapComposer) composer8;
                                                    if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                        gapComposer14.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController3);
                                                        Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                        if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                            objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 29);
                                                            gapComposer14.updateRememberedValue(objRememberedValue25);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                        break;
                                                    }
                                                default:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer9 = (Composer) obj12;
                                                    int iIntValue8 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl4.getClass();
                                                    if ((iIntValue8 & 6) == 0) {
                                                        iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer15 = (GapComposer) composer9;
                                                    if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                        gapComposer15.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController3);
                                                        Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                        if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                            objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 27);
                                                            gapComposer15.updateRememberedValue(objRememberedValue26);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                        break;
                                                    }
                                            }
                                            return unit;
                                        }
                                    }), 2);
                                }
                                if (z21) {
                                    final byte b8 = 7;
                                    LazyGridIntervalContent.item$default(lazyGridIntervalContent, "cachedPlaylist", null, new LoginScreenKt$$ExternalSyntheticLambda4((byte) 29), new ComposableLambdaImpl(true, -285765988, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                            byte b72 = b8;
                                            Unit unit = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                            NavHostController navHostController3 = navHostController2;
                                            switch (b72) {
                                                case 0:
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl.getClass();
                                                    if ((iIntValue & 6) == 0) {
                                                        iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer8 = (GapComposer) composer2;
                                                    if (!gapComposer8.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                        gapComposer8.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance2 = gapComposer8.changedInstance(navHostController3);
                                                        Object objRememberedValue19 = gapComposer8.rememberedValue();
                                                        if (zChangedInstance2 || objRememberedValue19 == neverEqualPolicy) {
                                                            objRememberedValue19 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController3, (byte) 1);
                                                            gapComposer8.updateRememberedValue(objRememberedValue19);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue19, 15)), true, null, null, gapComposer8, 384, 24);
                                                        break;
                                                    }
                                                case 1:
                                                    LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                    Composer composer3 = (Composer) obj12;
                                                    int iIntValue2 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl2.getClass();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer9 = (GapComposer) composer3;
                                                    if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                        gapComposer9.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController3);
                                                        Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                        if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                            objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 23);
                                                            gapComposer9.updateRememberedValue(objRememberedValue20);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                        break;
                                                    }
                                                case 2:
                                                    LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                    Composer composer4 = (Composer) obj12;
                                                    int iIntValue3 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl3.getClass();
                                                    if ((iIntValue3 & 6) == 0) {
                                                        iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer10 = (GapComposer) composer4;
                                                    if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                        gapComposer10.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController3);
                                                        Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                        if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                            objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 25);
                                                            gapComposer10.updateRememberedValue(objRememberedValue21);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                        break;
                                                    }
                                                case 3:
                                                    LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                    Composer composer5 = (Composer) obj12;
                                                    int iIntValue4 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl4.getClass();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer11 = (GapComposer) composer5;
                                                    if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                        gapComposer11.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController3);
                                                        Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                        if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                            objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 28);
                                                            gapComposer11.updateRememberedValue(objRememberedValue22);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                        break;
                                                    }
                                                case 4:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer6 = (Composer) obj12;
                                                    int iIntValue5 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl.getClass();
                                                    if ((iIntValue5 & 6) == 0) {
                                                        iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer12 = (GapComposer) composer6;
                                                    if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                        gapComposer12.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController3);
                                                        Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                        if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                            objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 24);
                                                            gapComposer12.updateRememberedValue(objRememberedValue23);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                        break;
                                                    }
                                                case 5:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer7 = (Composer) obj12;
                                                    int iIntValue6 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl2.getClass();
                                                    if ((iIntValue6 & 6) == 0) {
                                                        iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer13 = (GapComposer) composer7;
                                                    if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                        gapComposer13.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController3);
                                                        Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                        if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                            objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 26);
                                                            gapComposer13.updateRememberedValue(objRememberedValue24);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                        break;
                                                    }
                                                case 6:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer8 = (Composer) obj12;
                                                    int iIntValue7 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl3.getClass();
                                                    if ((iIntValue7 & 6) == 0) {
                                                        iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer14 = (GapComposer) composer8;
                                                    if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                        gapComposer14.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController3);
                                                        Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                        if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                            objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 29);
                                                            gapComposer14.updateRememberedValue(objRememberedValue25);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                        break;
                                                    }
                                                default:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer9 = (Composer) obj12;
                                                    int iIntValue8 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl4.getClass();
                                                    if ((iIntValue8 & 6) == 0) {
                                                        iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer15 = (GapComposer) composer9;
                                                    if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                        gapComposer15.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController3);
                                                        Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                        if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                            objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 27);
                                                            gapComposer15.updateRememberedValue(objRememberedValue26);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                        break;
                                                    }
                                            }
                                            return unit;
                                        }
                                    }), 2);
                                }
                                if (z20) {
                                    final byte b9 = 1;
                                    LazyGridIntervalContent.item$default(lazyGridIntervalContent, "TopPlaylist", null, new LoginScreenKt$$ExternalSyntheticLambda4((byte) 25), new ComposableLambdaImpl(true, 427431931, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda25
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                            byte b10 = b9;
                                            Unit unit = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                            MutableState mutableState10 = mutableState9;
                                            NavHostController navHostController3 = navHostController2;
                                            switch (b10) {
                                                case 0:
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl.getClass();
                                                    if ((iIntValue & 6) == 0) {
                                                        iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer8 = (GapComposer) composer2;
                                                    if (!gapComposer8.shouldExecute(1 & iIntValue, (iIntValue & 19) != 18)) {
                                                        gapComposer8.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance2 = gapComposer8.changedInstance(navHostController3) | gapComposer8.changed(mutableState10);
                                                        Object objRememberedValue19 = gapComposer8.rememberedValue();
                                                        if (zChangedInstance2 || objRememberedValue19 == neverEqualPolicy) {
                                                            objRememberedValue19 = new StatsScreenKt$$ExternalSyntheticLambda37(navHostController3, mutableState10, (byte) 4);
                                                            gapComposer8.updateRememberedValue(objRememberedValue19);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist12, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue19, 15)), true, null, null, gapComposer8, 384, 24);
                                                        break;
                                                    }
                                                default:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer3 = (Composer) obj12;
                                                    int iIntValue2 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl.getClass();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        iIntValue2 |= ((GapComposer) composer3).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer9 = (GapComposer) composer3;
                                                    if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                        gapComposer9.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController3) | gapComposer9.changed(mutableState10);
                                                        Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                        if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                            objRememberedValue20 = new StatsScreenKt$$ExternalSyntheticLambda37(navHostController3, mutableState10, (byte) 3);
                                                            gapComposer9.updateRememberedValue(objRememberedValue20);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist12, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 255)), true, null, true, gapComposer9, 24960, 8);
                                                        break;
                                                    }
                                            }
                                            return unit;
                                        }
                                    }), 2);
                                }
                                if (z19) {
                                    final byte b10 = 4;
                                    LazyGridIntervalContent.item$default(lazyGridIntervalContent, "uploadedPlaylist", null, new LoginScreenKt$$ExternalSyntheticLambda4((byte) 26), new ComposableLambdaImpl(true, 1140629850, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                            byte b72 = b10;
                                            Unit unit = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                            NavHostController navHostController3 = navHostController2;
                                            switch (b72) {
                                                case 0:
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl.getClass();
                                                    if ((iIntValue & 6) == 0) {
                                                        iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer8 = (GapComposer) composer2;
                                                    if (!gapComposer8.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                        gapComposer8.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance2 = gapComposer8.changedInstance(navHostController3);
                                                        Object objRememberedValue19 = gapComposer8.rememberedValue();
                                                        if (zChangedInstance2 || objRememberedValue19 == neverEqualPolicy) {
                                                            objRememberedValue19 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController3, (byte) 1);
                                                            gapComposer8.updateRememberedValue(objRememberedValue19);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist11, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue19, 15)), true, null, null, gapComposer8, 384, 24);
                                                        break;
                                                    }
                                                case 1:
                                                    LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                    Composer composer3 = (Composer) obj12;
                                                    int iIntValue2 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl2.getClass();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer9 = (GapComposer) composer3;
                                                    if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                        gapComposer9.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController3);
                                                        Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                        if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                            objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 23);
                                                            gapComposer9.updateRememberedValue(objRememberedValue20);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist11, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                        break;
                                                    }
                                                case 2:
                                                    LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                    Composer composer4 = (Composer) obj12;
                                                    int iIntValue3 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl3.getClass();
                                                    if ((iIntValue3 & 6) == 0) {
                                                        iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer10 = (GapComposer) composer4;
                                                    if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                        gapComposer10.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController3);
                                                        Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                        if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                            objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 25);
                                                            gapComposer10.updateRememberedValue(objRememberedValue21);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist11, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                        break;
                                                    }
                                                case 3:
                                                    LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                    Composer composer5 = (Composer) obj12;
                                                    int iIntValue4 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl4.getClass();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer11 = (GapComposer) composer5;
                                                    if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                        gapComposer11.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController3);
                                                        Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                        if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                            objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 28);
                                                            gapComposer11.updateRememberedValue(objRememberedValue22);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist11, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                        break;
                                                    }
                                                case 4:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer6 = (Composer) obj12;
                                                    int iIntValue5 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl.getClass();
                                                    if ((iIntValue5 & 6) == 0) {
                                                        iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer12 = (GapComposer) composer6;
                                                    if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                        gapComposer12.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController3);
                                                        Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                        if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                            objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 24);
                                                            gapComposer12.updateRememberedValue(objRememberedValue23);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist11, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                        break;
                                                    }
                                                case 5:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer7 = (Composer) obj12;
                                                    int iIntValue6 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl2.getClass();
                                                    if ((iIntValue6 & 6) == 0) {
                                                        iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer13 = (GapComposer) composer7;
                                                    if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                        gapComposer13.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController3);
                                                        Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                        if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                            objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 26);
                                                            gapComposer13.updateRememberedValue(objRememberedValue24);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist11, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                        break;
                                                    }
                                                case 6:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer8 = (Composer) obj12;
                                                    int iIntValue7 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl3.getClass();
                                                    if ((iIntValue7 & 6) == 0) {
                                                        iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer14 = (GapComposer) composer8;
                                                    if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                        gapComposer14.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController3);
                                                        Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                        if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                            objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 29);
                                                            gapComposer14.updateRememberedValue(objRememberedValue25);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist11, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                        break;
                                                    }
                                                default:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer9 = (Composer) obj12;
                                                    int iIntValue8 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl4.getClass();
                                                    if ((iIntValue8 & 6) == 0) {
                                                        iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer15 = (GapComposer) composer9;
                                                    if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                        gapComposer15.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController3);
                                                        Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                        if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                            objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController3, (byte) 27);
                                                            gapComposer15.updateRememberedValue(objRememberedValue26);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist11, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                        break;
                                                    }
                                            }
                                            return unit;
                                        }
                                    }), 2);
                                }
                                LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda5 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 6);
                                LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda52 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 7);
                                List list3 = list2;
                                lazyGridIntervalContent.items(list3.size(), new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda5, list3, (byte) 18), null, new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda52, list3, (byte) 19), new ComposableLambdaImpl(true, -1117249557, new HistoryScreenKt$HistoryScreen$lambda$28$0$0$2$$inlined$itemsIndexed$3(list3, hapticFeedback, menuState3, coroutineScope3, navHostController2, mutableState7, playerConnection3, list3, str4, mutableState6, (byte) 2)));
                                if (list3.isEmpty() && !z23 && !z22 && !z21 && !z20 && !z19 && !StringsKt.isBlank((String) mutableState8.getValue())) {
                                    LazyGridIntervalContent.item$default(lazyGridIntervalContent, "empty_search_result", new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 8), null, LibraryScreenKt.lambda$1853827769, 4);
                                }
                                break;
                            default:
                                final byte b11 = 0;
                                LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj10;
                                lazyListIntervalContent.getClass();
                                final byte b12 = 1;
                                lazyListIntervalContent.item("filter", 0, new ComposableLambdaImpl(true, 985156206, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl5, (byte) 14)));
                                lazyListIntervalContent.item("header", 0, new ComposableLambdaImpl(true, -1159301147, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl4, (byte) 15)));
                                final NavHostController navHostController3 = navHostController;
                                if (z23) {
                                    lazyListIntervalContent.item("likedPlaylist", new LoginScreenKt$$ExternalSyntheticLambda4((byte) 21), new ComposableLambdaImpl(true, 1298372873, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                            byte b72 = b12;
                                            Unit unit = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                            NavHostController navHostController32 = navHostController3;
                                            switch (b72) {
                                                case 0:
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl.getClass();
                                                    if ((iIntValue & 6) == 0) {
                                                        iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer8 = (GapComposer) composer2;
                                                    if (!gapComposer8.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                        gapComposer8.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance2 = gapComposer8.changedInstance(navHostController32);
                                                        Object objRememberedValue19 = gapComposer8.rememberedValue();
                                                        if (zChangedInstance2 || objRememberedValue19 == neverEqualPolicy) {
                                                            objRememberedValue19 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController32, (byte) 1);
                                                            gapComposer8.updateRememberedValue(objRememberedValue19);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue19, 15)), true, null, null, gapComposer8, 384, 24);
                                                        break;
                                                    }
                                                case 1:
                                                    LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                    Composer composer3 = (Composer) obj12;
                                                    int iIntValue2 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl2.getClass();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer9 = (GapComposer) composer3;
                                                    if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                        gapComposer9.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32);
                                                        Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                        if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                            objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 23);
                                                            gapComposer9.updateRememberedValue(objRememberedValue20);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                        break;
                                                    }
                                                case 2:
                                                    LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                    Composer composer4 = (Composer) obj12;
                                                    int iIntValue3 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl3.getClass();
                                                    if ((iIntValue3 & 6) == 0) {
                                                        iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer10 = (GapComposer) composer4;
                                                    if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                        gapComposer10.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController32);
                                                        Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                        if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                            objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 25);
                                                            gapComposer10.updateRememberedValue(objRememberedValue21);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                        break;
                                                    }
                                                case 3:
                                                    LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                    Composer composer5 = (Composer) obj12;
                                                    int iIntValue4 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl4.getClass();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer11 = (GapComposer) composer5;
                                                    if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                        gapComposer11.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController32);
                                                        Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                        if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                            objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 28);
                                                            gapComposer11.updateRememberedValue(objRememberedValue22);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                        break;
                                                    }
                                                case 4:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer6 = (Composer) obj12;
                                                    int iIntValue5 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl.getClass();
                                                    if ((iIntValue5 & 6) == 0) {
                                                        iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer12 = (GapComposer) composer6;
                                                    if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                        gapComposer12.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController32);
                                                        Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                        if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                            objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 24);
                                                            gapComposer12.updateRememberedValue(objRememberedValue23);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                        break;
                                                    }
                                                case 5:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer7 = (Composer) obj12;
                                                    int iIntValue6 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl2.getClass();
                                                    if ((iIntValue6 & 6) == 0) {
                                                        iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer13 = (GapComposer) composer7;
                                                    if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                        gapComposer13.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController32);
                                                        Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                        if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                            objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 26);
                                                            gapComposer13.updateRememberedValue(objRememberedValue24);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                        break;
                                                    }
                                                case 6:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer8 = (Composer) obj12;
                                                    int iIntValue7 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl3.getClass();
                                                    if ((iIntValue7 & 6) == 0) {
                                                        iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer14 = (GapComposer) composer8;
                                                    if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                        gapComposer14.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController32);
                                                        Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                        if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                            objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 29);
                                                            gapComposer14.updateRememberedValue(objRememberedValue25);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                        break;
                                                    }
                                                default:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer9 = (Composer) obj12;
                                                    int iIntValue8 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl4.getClass();
                                                    if ((iIntValue8 & 6) == 0) {
                                                        iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer15 = (GapComposer) composer9;
                                                    if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                        gapComposer15.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController32);
                                                        Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                        if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                            objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 27);
                                                            gapComposer15.updateRememberedValue(objRememberedValue26);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                        break;
                                                    }
                                            }
                                            return unit;
                                        }
                                    }));
                                }
                                final byte b13 = 2;
                                if (z22) {
                                    lazyListIntervalContent.item("downloadedPlaylist", new LoginScreenKt$$ExternalSyntheticLambda4((byte) 22), new ComposableLambdaImpl(true, -805794880, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                            byte b72 = b13;
                                            Unit unit = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                            NavHostController navHostController32 = navHostController3;
                                            switch (b72) {
                                                case 0:
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl.getClass();
                                                    if ((iIntValue & 6) == 0) {
                                                        iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer8 = (GapComposer) composer2;
                                                    if (!gapComposer8.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                        gapComposer8.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance2 = gapComposer8.changedInstance(navHostController32);
                                                        Object objRememberedValue19 = gapComposer8.rememberedValue();
                                                        if (zChangedInstance2 || objRememberedValue19 == neverEqualPolicy) {
                                                            objRememberedValue19 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController32, (byte) 1);
                                                            gapComposer8.updateRememberedValue(objRememberedValue19);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue19, 15)), true, null, null, gapComposer8, 384, 24);
                                                        break;
                                                    }
                                                case 1:
                                                    LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                    Composer composer3 = (Composer) obj12;
                                                    int iIntValue2 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl2.getClass();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer9 = (GapComposer) composer3;
                                                    if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                        gapComposer9.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32);
                                                        Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                        if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                            objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 23);
                                                            gapComposer9.updateRememberedValue(objRememberedValue20);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                        break;
                                                    }
                                                case 2:
                                                    LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                    Composer composer4 = (Composer) obj12;
                                                    int iIntValue3 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl3.getClass();
                                                    if ((iIntValue3 & 6) == 0) {
                                                        iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer10 = (GapComposer) composer4;
                                                    if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                        gapComposer10.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController32);
                                                        Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                        if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                            objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 25);
                                                            gapComposer10.updateRememberedValue(objRememberedValue21);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                        break;
                                                    }
                                                case 3:
                                                    LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                    Composer composer5 = (Composer) obj12;
                                                    int iIntValue4 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl4.getClass();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer11 = (GapComposer) composer5;
                                                    if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                        gapComposer11.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController32);
                                                        Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                        if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                            objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 28);
                                                            gapComposer11.updateRememberedValue(objRememberedValue22);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                        break;
                                                    }
                                                case 4:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer6 = (Composer) obj12;
                                                    int iIntValue5 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl.getClass();
                                                    if ((iIntValue5 & 6) == 0) {
                                                        iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer12 = (GapComposer) composer6;
                                                    if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                        gapComposer12.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController32);
                                                        Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                        if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                            objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 24);
                                                            gapComposer12.updateRememberedValue(objRememberedValue23);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                        break;
                                                    }
                                                case 5:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer7 = (Composer) obj12;
                                                    int iIntValue6 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl2.getClass();
                                                    if ((iIntValue6 & 6) == 0) {
                                                        iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer13 = (GapComposer) composer7;
                                                    if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                        gapComposer13.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController32);
                                                        Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                        if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                            objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 26);
                                                            gapComposer13.updateRememberedValue(objRememberedValue24);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                        break;
                                                    }
                                                case 6:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer8 = (Composer) obj12;
                                                    int iIntValue7 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl3.getClass();
                                                    if ((iIntValue7 & 6) == 0) {
                                                        iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer14 = (GapComposer) composer8;
                                                    if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                        gapComposer14.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController32);
                                                        Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                        if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                            objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 29);
                                                            gapComposer14.updateRememberedValue(objRememberedValue25);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                        break;
                                                    }
                                                default:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer9 = (Composer) obj12;
                                                    int iIntValue8 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl4.getClass();
                                                    if ((iIntValue8 & 6) == 0) {
                                                        iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer15 = (GapComposer) composer9;
                                                    if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                        gapComposer15.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController32);
                                                        Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                        if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                            objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 27);
                                                            gapComposer15.updateRememberedValue(objRememberedValue26);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                        break;
                                                    }
                                            }
                                            return unit;
                                        }
                                    }));
                                }
                                final byte b14 = 3;
                                if (z21) {
                                    lazyListIntervalContent.item("cachedPlaylist", new LoginScreenKt$$ExternalSyntheticLambda4((byte) 23), new ComposableLambdaImpl(true, 1742154625, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                            byte b72 = b14;
                                            Unit unit = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                            NavHostController navHostController32 = navHostController3;
                                            switch (b72) {
                                                case 0:
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl.getClass();
                                                    if ((iIntValue & 6) == 0) {
                                                        iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer8 = (GapComposer) composer2;
                                                    if (!gapComposer8.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                        gapComposer8.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance2 = gapComposer8.changedInstance(navHostController32);
                                                        Object objRememberedValue19 = gapComposer8.rememberedValue();
                                                        if (zChangedInstance2 || objRememberedValue19 == neverEqualPolicy) {
                                                            objRememberedValue19 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController32, (byte) 1);
                                                            gapComposer8.updateRememberedValue(objRememberedValue19);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue19, 15)), true, null, null, gapComposer8, 384, 24);
                                                        break;
                                                    }
                                                case 1:
                                                    LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                    Composer composer3 = (Composer) obj12;
                                                    int iIntValue2 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl2.getClass();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer9 = (GapComposer) composer3;
                                                    if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                        gapComposer9.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32);
                                                        Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                        if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                            objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 23);
                                                            gapComposer9.updateRememberedValue(objRememberedValue20);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                        break;
                                                    }
                                                case 2:
                                                    LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                    Composer composer4 = (Composer) obj12;
                                                    int iIntValue3 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl3.getClass();
                                                    if ((iIntValue3 & 6) == 0) {
                                                        iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer10 = (GapComposer) composer4;
                                                    if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                        gapComposer10.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController32);
                                                        Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                        if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                            objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 25);
                                                            gapComposer10.updateRememberedValue(objRememberedValue21);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                        break;
                                                    }
                                                case 3:
                                                    LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                    Composer composer5 = (Composer) obj12;
                                                    int iIntValue4 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl4.getClass();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer11 = (GapComposer) composer5;
                                                    if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                        gapComposer11.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController32);
                                                        Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                        if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                            objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 28);
                                                            gapComposer11.updateRememberedValue(objRememberedValue22);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                        break;
                                                    }
                                                case 4:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer6 = (Composer) obj12;
                                                    int iIntValue5 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl.getClass();
                                                    if ((iIntValue5 & 6) == 0) {
                                                        iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer12 = (GapComposer) composer6;
                                                    if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                        gapComposer12.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController32);
                                                        Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                        if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                            objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 24);
                                                            gapComposer12.updateRememberedValue(objRememberedValue23);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                        break;
                                                    }
                                                case 5:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer7 = (Composer) obj12;
                                                    int iIntValue6 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl2.getClass();
                                                    if ((iIntValue6 & 6) == 0) {
                                                        iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer13 = (GapComposer) composer7;
                                                    if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                        gapComposer13.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController32);
                                                        Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                        if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                            objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 26);
                                                            gapComposer13.updateRememberedValue(objRememberedValue24);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                        break;
                                                    }
                                                case 6:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer8 = (Composer) obj12;
                                                    int iIntValue7 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl3.getClass();
                                                    if ((iIntValue7 & 6) == 0) {
                                                        iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer14 = (GapComposer) composer8;
                                                    if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                        gapComposer14.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController32);
                                                        Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                        if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                            objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 29);
                                                            gapComposer14.updateRememberedValue(objRememberedValue25);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                        break;
                                                    }
                                                default:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer9 = (Composer) obj12;
                                                    int iIntValue8 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl4.getClass();
                                                    if ((iIntValue8 & 6) == 0) {
                                                        iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer15 = (GapComposer) composer9;
                                                    if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                        gapComposer15.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController32);
                                                        Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                        if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                            objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 27);
                                                            gapComposer15.updateRememberedValue(objRememberedValue26);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                        break;
                                                    }
                                            }
                                            return unit;
                                        }
                                    }));
                                }
                                if (z20) {
                                    lazyListIntervalContent.item("TopPlaylist", new LoginScreenKt$$ExternalSyntheticLambda4((byte) 24), new ComposableLambdaImpl(true, -4863166, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda25
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                            byte b102 = b11;
                                            Unit unit = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                            MutableState mutableState10 = mutableState9;
                                            NavHostController navHostController32 = navHostController3;
                                            switch (b102) {
                                                case 0:
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl.getClass();
                                                    if ((iIntValue & 6) == 0) {
                                                        iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer8 = (GapComposer) composer2;
                                                    if (!gapComposer8.shouldExecute(1 & iIntValue, (iIntValue & 19) != 18)) {
                                                        gapComposer8.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance2 = gapComposer8.changedInstance(navHostController32) | gapComposer8.changed(mutableState10);
                                                        Object objRememberedValue19 = gapComposer8.rememberedValue();
                                                        if (zChangedInstance2 || objRememberedValue19 == neverEqualPolicy) {
                                                            objRememberedValue19 = new StatsScreenKt$$ExternalSyntheticLambda37(navHostController32, mutableState10, (byte) 4);
                                                            gapComposer8.updateRememberedValue(objRememberedValue19);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist12, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue19, 15)), true, null, null, gapComposer8, 384, 24);
                                                        break;
                                                    }
                                                default:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer3 = (Composer) obj12;
                                                    int iIntValue2 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl.getClass();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        iIntValue2 |= ((GapComposer) composer3).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer9 = (GapComposer) composer3;
                                                    if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                        gapComposer9.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32) | gapComposer9.changed(mutableState10);
                                                        Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                        if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                            objRememberedValue20 = new StatsScreenKt$$ExternalSyntheticLambda37(navHostController32, mutableState10, (byte) 3);
                                                            gapComposer9.updateRememberedValue(objRememberedValue20);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist12, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 255)), true, null, true, gapComposer9, 24960, 8);
                                                        break;
                                                    }
                                            }
                                            return unit;
                                        }
                                    }));
                                }
                                if (z19) {
                                    final byte b15 = 0;
                                    lazyListIntervalContent.item("uploadedPlaylist", new LoginScreenKt$$ExternalSyntheticLambda4((byte) 20), new ComposableLambdaImpl(true, -1751880957, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                            byte b72 = b15;
                                            Unit unit = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                            NavHostController navHostController32 = navHostController3;
                                            switch (b72) {
                                                case 0:
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl.getClass();
                                                    if ((iIntValue & 6) == 0) {
                                                        iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer8 = (GapComposer) composer2;
                                                    if (!gapComposer8.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                        gapComposer8.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance2 = gapComposer8.changedInstance(navHostController32);
                                                        Object objRememberedValue19 = gapComposer8.rememberedValue();
                                                        if (zChangedInstance2 || objRememberedValue19 == neverEqualPolicy) {
                                                            objRememberedValue19 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController32, (byte) 1);
                                                            gapComposer8.updateRememberedValue(objRememberedValue19);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist11, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue19, 15)), true, null, null, gapComposer8, 384, 24);
                                                        break;
                                                    }
                                                case 1:
                                                    LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                    Composer composer3 = (Composer) obj12;
                                                    int iIntValue2 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl2.getClass();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer9 = (GapComposer) composer3;
                                                    if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                        gapComposer9.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32);
                                                        Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                        if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                            objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 23);
                                                            gapComposer9.updateRememberedValue(objRememberedValue20);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist11, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                        break;
                                                    }
                                                case 2:
                                                    LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                    Composer composer4 = (Composer) obj12;
                                                    int iIntValue3 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl3.getClass();
                                                    if ((iIntValue3 & 6) == 0) {
                                                        iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer10 = (GapComposer) composer4;
                                                    if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                        gapComposer10.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController32);
                                                        Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                        if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                            objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 25);
                                                            gapComposer10.updateRememberedValue(objRememberedValue21);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist11, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                        break;
                                                    }
                                                case 3:
                                                    LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                    Composer composer5 = (Composer) obj12;
                                                    int iIntValue4 = ((Integer) obj13).intValue();
                                                    lazyItemScopeImpl4.getClass();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer11 = (GapComposer) composer5;
                                                    if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                        gapComposer11.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController32);
                                                        Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                        if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                            objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 28);
                                                            gapComposer11.updateRememberedValue(objRememberedValue22);
                                                        }
                                                        MenuKt.PlaylistListItem(playlist11, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                        break;
                                                    }
                                                case 4:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer6 = (Composer) obj12;
                                                    int iIntValue5 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl.getClass();
                                                    if ((iIntValue5 & 6) == 0) {
                                                        iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer12 = (GapComposer) composer6;
                                                    if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                        gapComposer12.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController32);
                                                        Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                        if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                            objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 24);
                                                            gapComposer12.updateRememberedValue(objRememberedValue23);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist11, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                        break;
                                                    }
                                                case 5:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer7 = (Composer) obj12;
                                                    int iIntValue6 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl2.getClass();
                                                    if ((iIntValue6 & 6) == 0) {
                                                        iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer13 = (GapComposer) composer7;
                                                    if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                        gapComposer13.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController32);
                                                        Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                        if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                            objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 26);
                                                            gapComposer13.updateRememberedValue(objRememberedValue24);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist11, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                        break;
                                                    }
                                                case 6:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer8 = (Composer) obj12;
                                                    int iIntValue7 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl3.getClass();
                                                    if ((iIntValue7 & 6) == 0) {
                                                        iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer14 = (GapComposer) composer8;
                                                    if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                        gapComposer14.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController32);
                                                        Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                        if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                            objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 29);
                                                            gapComposer14.updateRememberedValue(objRememberedValue25);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist11, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                        break;
                                                    }
                                                default:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                    Composer composer9 = (Composer) obj12;
                                                    int iIntValue8 = ((Integer) obj13).intValue();
                                                    lazyGridItemScopeImpl4.getClass();
                                                    if ((iIntValue8 & 6) == 0) {
                                                        iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                    }
                                                    GapComposer gapComposer15 = (GapComposer) composer9;
                                                    if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                        gapComposer15.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                        boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController32);
                                                        Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                        if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                            objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 27);
                                                            gapComposer15.updateRememberedValue(objRememberedValue26);
                                                        }
                                                        MenuKt.PlaylistGridItem(playlist11, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                        break;
                                                    }
                                            }
                                            return unit;
                                        }
                                    }));
                                }
                                LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda53 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 3);
                                LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda54 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 4);
                                List list4 = list2;
                                lazyListIntervalContent.items(list4.size(), new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda53, list4, (byte) 16), new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda54, list4, (byte) 17), new ComposableLambdaImpl(true, 802480018, new HistoryScreenKt$HistoryScreen$lambda$28$0$0$2$$inlined$itemsIndexed$3(list4, hapticFeedback, menuState3, coroutineScope3, navHostController3, mutableState7, playerConnection3, list4, str4, mutableState6, (byte) 1)));
                                if (list4.isEmpty() && !z23 && !z22 && !z21 && !z20 && !z19 && !StringsKt.isBlank((String) mutableState8.getValue())) {
                                    LazyListIntervalContent.item$default(lazyListIntervalContent, "empty_search_result", null, LibraryScreenKt.lambda$796068548, 2);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                };
                gapComposer = gapComposer7;
                gapComposer.updateRememberedValue(objRememberedValue18);
                IntMath.LazyColumn(null, lazyListState, insetsPaddingValuesAsPaddingValues, null, null, null, false, null, (Function1) objRememberedValue18, gapComposer, 0, 505);
                gapComposer.end(false);
                providableCompositionLocal2 = providableCompositionLocal;
            } else {
                if (iOrdinal2 != 1) {
                    throw Format$$ExternalSyntheticOutline0.m(gapComposer2, 2027775860, false);
                }
                gapComposer2.startReplaceGroup(-1546840910);
                SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
                GridCells$Adaptive gridCells$Adaptive2 = new GridCells$Adaptive(128.0f + (((GridItemSize) ((Enum) libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$4.$state.getValue())) == gridItemSize ? 24.0f : -24.0f) + CropImageView.DEFAULT_ASPECT_RATIO);
                ProvidableCompositionLocal providableCompositionLocal6 = MainActivityKt.LocalPlayerAwareWindowInsets;
                InsetsPaddingValues insetsPaddingValuesAsPaddingValues2 = OffsetKt.asPaddingValues((WindowInsets) gapComposer2.consume(providableCompositionLocal6), gapComposer2);
                final Playlist playlist11 = playlist2;
                final boolean z19 = z3;
                boolean zChanged9 = gapComposer2.changed(z8) | gapComposer2.changedInstance(navHostController) | gapComposer2.changed(playlist11) | gapComposer2.changed(z19) | gapComposer2.changed(playlist5) | gapComposer2.changed(z2) | gapComposer2.changed(playlist) | gapComposer2.changed(z14) | gapComposer2.changed(mutableStateCollectAsStateWithLifecycle8) | gapComposer2.changed(playlist6) | gapComposer2.changed(z13) | gapComposer2.changed(playlist8) | gapComposer2.changedInstance(list2) | gapComposer2.changedInstance(hapticFeedback) | gapComposer2.changed(menuState3) | gapComposer2.changedInstance(coroutineScope3) | gapComposer2.changed(mutableState2) | gapComposer2.changed(mutableState3) | gapComposer2.changedInstance(playerConnection);
                final String str5 = str;
                boolean zChanged10 = zChanged9 | gapComposer2.changed(str5) | gapComposer2.changed(mutableStateCollectAsStateWithLifecycle6);
                GapComposer gapComposer8 = gapComposer2;
                Object objRememberedValue19 = gapComposer8.rememberedValue();
                if (zChanged10 || objRememberedValue19 == obj) {
                    final byte b5 = 0;
                    final boolean z20 = z8;
                    providableCompositionLocal3 = providableCompositionLocal6;
                    obj5 = obj;
                    pullToRefreshStateImpl = pullToRefreshStateImplRememberPullToRefreshState;
                    gridCells$Adaptive = gridCells$Adaptive2;
                    final PlayerConnection playerConnection4 = playerConnection;
                    final MutableState mutableState8 = mutableState3;
                    final MutableState mutableState9 = mutableState2;
                    final Playlist playlist12 = playlist;
                    final boolean z21 = z2;
                    final ComposableLambdaImpl composableLambdaImpl4 = composableLambdaImpl2;
                    objRememberedValue19 = new Function1() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj10) {
                            byte b52 = b5;
                            MutableState mutableState82 = mutableStateCollectAsStateWithLifecycle6;
                            final Playlist playlist112 = playlist8;
                            final Playlist playlist122 = playlist6;
                            final MutableState mutableState92 = mutableStateCollectAsStateWithLifecycle8;
                            final Playlist playlist13 = playlist12;
                            final Playlist playlist14 = playlist5;
                            final Playlist playlist15 = playlist11;
                            ComposableLambdaImpl composableLambdaImpl42 = composableLambdaImpl4;
                            ComposableLambdaImpl composableLambdaImpl5 = composableLambdaImpl;
                            boolean z192 = z13;
                            boolean z202 = z14;
                            boolean z212 = z21;
                            boolean z22 = z19;
                            boolean z23 = z20;
                            switch (b52) {
                                case 0:
                                    LazyGridIntervalContent lazyGridIntervalContent = (LazyGridIntervalContent) obj10;
                                    lazyGridIntervalContent.getClass();
                                    lazyGridIntervalContent.item("filter", new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 5), 0, new ComposableLambdaImpl(true, -1311929905, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl5, (byte) 16)));
                                    lazyGridIntervalContent.item("header", new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 9), 0, new ComposableLambdaImpl(true, -1642035976, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl42, (byte) 17)));
                                    final NavHostController navHostController2 = navHostController;
                                    if (z23) {
                                        final byte b6 = 5;
                                        LazyGridIntervalContent.item$default(lazyGridIntervalContent, "likedPlaylist", null, new LoginScreenKt$$ExternalSyntheticLambda4((byte) 27), new ComposableLambdaImpl(true, 1969182548, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                                byte b72 = b6;
                                                Unit unit = Unit.INSTANCE;
                                                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                NavHostController navHostController32 = navHostController2;
                                                switch (b72) {
                                                    case 0:
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                        Composer composer2 = (Composer) obj12;
                                                        int iIntValue = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl.getClass();
                                                        if ((iIntValue & 6) == 0) {
                                                            iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer82 = (GapComposer) composer2;
                                                        if (!gapComposer82.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                            gapComposer82.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance2 = gapComposer82.changedInstance(navHostController32);
                                                            Object objRememberedValue192 = gapComposer82.rememberedValue();
                                                            if (zChangedInstance2 || objRememberedValue192 == neverEqualPolicy) {
                                                                objRememberedValue192 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController32, (byte) 1);
                                                                gapComposer82.updateRememberedValue(objRememberedValue192);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue192, 15)), true, null, null, gapComposer82, 384, 24);
                                                            break;
                                                        }
                                                    case 1:
                                                        LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                        Composer composer3 = (Composer) obj12;
                                                        int iIntValue2 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl2.getClass();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer9 = (GapComposer) composer3;
                                                        if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                            gapComposer9.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32);
                                                            Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                            if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 23);
                                                                gapComposer9.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                            break;
                                                        }
                                                    case 2:
                                                        LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                        Composer composer4 = (Composer) obj12;
                                                        int iIntValue3 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl3.getClass();
                                                        if ((iIntValue3 & 6) == 0) {
                                                            iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer10 = (GapComposer) composer4;
                                                        if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                            gapComposer10.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController32);
                                                            Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                            if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                                objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 25);
                                                                gapComposer10.updateRememberedValue(objRememberedValue21);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                            break;
                                                        }
                                                    case 3:
                                                        LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                        Composer composer5 = (Composer) obj12;
                                                        int iIntValue4 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl4.getClass();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer11 = (GapComposer) composer5;
                                                        if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                            gapComposer11.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController32);
                                                            Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                            if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                                objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 28);
                                                                gapComposer11.updateRememberedValue(objRememberedValue22);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                            break;
                                                        }
                                                    case 4:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer6 = (Composer) obj12;
                                                        int iIntValue5 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl.getClass();
                                                        if ((iIntValue5 & 6) == 0) {
                                                            iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer12 = (GapComposer) composer6;
                                                        if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                            gapComposer12.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController32);
                                                            Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                            if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                                objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 24);
                                                                gapComposer12.updateRememberedValue(objRememberedValue23);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                            break;
                                                        }
                                                    case 5:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer7 = (Composer) obj12;
                                                        int iIntValue6 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl2.getClass();
                                                        if ((iIntValue6 & 6) == 0) {
                                                            iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer13 = (GapComposer) composer7;
                                                        if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                            gapComposer13.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController32);
                                                            Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                            if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                                objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 26);
                                                                gapComposer13.updateRememberedValue(objRememberedValue24);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                            break;
                                                        }
                                                    case 6:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer8 = (Composer) obj12;
                                                        int iIntValue7 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl3.getClass();
                                                        if ((iIntValue7 & 6) == 0) {
                                                            iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer14 = (GapComposer) composer8;
                                                        if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                            gapComposer14.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController32);
                                                            Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                            if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                                objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 29);
                                                                gapComposer14.updateRememberedValue(objRememberedValue25);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                            break;
                                                        }
                                                    default:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer9 = (Composer) obj12;
                                                        int iIntValue8 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl4.getClass();
                                                        if ((iIntValue8 & 6) == 0) {
                                                            iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer15 = (GapComposer) composer9;
                                                        if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                            gapComposer15.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController32);
                                                            Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                            if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                                objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 27);
                                                                gapComposer15.updateRememberedValue(objRememberedValue26);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                            break;
                                                        }
                                                }
                                                return unit;
                                            }
                                        }), 2);
                                    }
                                    if (z22) {
                                        final byte b7 = 6;
                                        LazyGridIntervalContent.item$default(lazyGridIntervalContent, "downloadedPlaylist", null, new LoginScreenKt$$ExternalSyntheticLambda4((byte) 28), new ComposableLambdaImpl(true, -998963907, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                                byte b72 = b7;
                                                Unit unit = Unit.INSTANCE;
                                                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                NavHostController navHostController32 = navHostController2;
                                                switch (b72) {
                                                    case 0:
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                        Composer composer2 = (Composer) obj12;
                                                        int iIntValue = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl.getClass();
                                                        if ((iIntValue & 6) == 0) {
                                                            iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer82 = (GapComposer) composer2;
                                                        if (!gapComposer82.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                            gapComposer82.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance2 = gapComposer82.changedInstance(navHostController32);
                                                            Object objRememberedValue192 = gapComposer82.rememberedValue();
                                                            if (zChangedInstance2 || objRememberedValue192 == neverEqualPolicy) {
                                                                objRememberedValue192 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController32, (byte) 1);
                                                                gapComposer82.updateRememberedValue(objRememberedValue192);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue192, 15)), true, null, null, gapComposer82, 384, 24);
                                                            break;
                                                        }
                                                    case 1:
                                                        LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                        Composer composer3 = (Composer) obj12;
                                                        int iIntValue2 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl2.getClass();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer9 = (GapComposer) composer3;
                                                        if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                            gapComposer9.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32);
                                                            Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                            if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 23);
                                                                gapComposer9.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                            break;
                                                        }
                                                    case 2:
                                                        LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                        Composer composer4 = (Composer) obj12;
                                                        int iIntValue3 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl3.getClass();
                                                        if ((iIntValue3 & 6) == 0) {
                                                            iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer10 = (GapComposer) composer4;
                                                        if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                            gapComposer10.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController32);
                                                            Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                            if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                                objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 25);
                                                                gapComposer10.updateRememberedValue(objRememberedValue21);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                            break;
                                                        }
                                                    case 3:
                                                        LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                        Composer composer5 = (Composer) obj12;
                                                        int iIntValue4 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl4.getClass();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer11 = (GapComposer) composer5;
                                                        if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                            gapComposer11.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController32);
                                                            Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                            if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                                objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 28);
                                                                gapComposer11.updateRememberedValue(objRememberedValue22);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                            break;
                                                        }
                                                    case 4:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer6 = (Composer) obj12;
                                                        int iIntValue5 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl.getClass();
                                                        if ((iIntValue5 & 6) == 0) {
                                                            iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer12 = (GapComposer) composer6;
                                                        if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                            gapComposer12.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController32);
                                                            Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                            if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                                objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 24);
                                                                gapComposer12.updateRememberedValue(objRememberedValue23);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                            break;
                                                        }
                                                    case 5:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer7 = (Composer) obj12;
                                                        int iIntValue6 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl2.getClass();
                                                        if ((iIntValue6 & 6) == 0) {
                                                            iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer13 = (GapComposer) composer7;
                                                        if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                            gapComposer13.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController32);
                                                            Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                            if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                                objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 26);
                                                                gapComposer13.updateRememberedValue(objRememberedValue24);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                            break;
                                                        }
                                                    case 6:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer8 = (Composer) obj12;
                                                        int iIntValue7 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl3.getClass();
                                                        if ((iIntValue7 & 6) == 0) {
                                                            iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer14 = (GapComposer) composer8;
                                                        if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                            gapComposer14.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController32);
                                                            Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                            if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                                objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 29);
                                                                gapComposer14.updateRememberedValue(objRememberedValue25);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                            break;
                                                        }
                                                    default:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer9 = (Composer) obj12;
                                                        int iIntValue8 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl4.getClass();
                                                        if ((iIntValue8 & 6) == 0) {
                                                            iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer15 = (GapComposer) composer9;
                                                        if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                            gapComposer15.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController32);
                                                            Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                            if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                                objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 27);
                                                                gapComposer15.updateRememberedValue(objRememberedValue26);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                            break;
                                                        }
                                                }
                                                return unit;
                                            }
                                        }), 2);
                                    }
                                    if (z212) {
                                        final byte b8 = 7;
                                        LazyGridIntervalContent.item$default(lazyGridIntervalContent, "cachedPlaylist", null, new LoginScreenKt$$ExternalSyntheticLambda4((byte) 29), new ComposableLambdaImpl(true, -285765988, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                                byte b72 = b8;
                                                Unit unit = Unit.INSTANCE;
                                                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                NavHostController navHostController32 = navHostController2;
                                                switch (b72) {
                                                    case 0:
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                        Composer composer2 = (Composer) obj12;
                                                        int iIntValue = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl.getClass();
                                                        if ((iIntValue & 6) == 0) {
                                                            iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer82 = (GapComposer) composer2;
                                                        if (!gapComposer82.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                            gapComposer82.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance2 = gapComposer82.changedInstance(navHostController32);
                                                            Object objRememberedValue192 = gapComposer82.rememberedValue();
                                                            if (zChangedInstance2 || objRememberedValue192 == neverEqualPolicy) {
                                                                objRememberedValue192 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController32, (byte) 1);
                                                                gapComposer82.updateRememberedValue(objRememberedValue192);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue192, 15)), true, null, null, gapComposer82, 384, 24);
                                                            break;
                                                        }
                                                    case 1:
                                                        LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                        Composer composer3 = (Composer) obj12;
                                                        int iIntValue2 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl2.getClass();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer9 = (GapComposer) composer3;
                                                        if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                            gapComposer9.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32);
                                                            Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                            if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 23);
                                                                gapComposer9.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                            break;
                                                        }
                                                    case 2:
                                                        LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                        Composer composer4 = (Composer) obj12;
                                                        int iIntValue3 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl3.getClass();
                                                        if ((iIntValue3 & 6) == 0) {
                                                            iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer10 = (GapComposer) composer4;
                                                        if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                            gapComposer10.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController32);
                                                            Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                            if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                                objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 25);
                                                                gapComposer10.updateRememberedValue(objRememberedValue21);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                            break;
                                                        }
                                                    case 3:
                                                        LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                        Composer composer5 = (Composer) obj12;
                                                        int iIntValue4 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl4.getClass();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer11 = (GapComposer) composer5;
                                                        if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                            gapComposer11.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController32);
                                                            Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                            if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                                objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 28);
                                                                gapComposer11.updateRememberedValue(objRememberedValue22);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                            break;
                                                        }
                                                    case 4:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer6 = (Composer) obj12;
                                                        int iIntValue5 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl.getClass();
                                                        if ((iIntValue5 & 6) == 0) {
                                                            iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer12 = (GapComposer) composer6;
                                                        if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                            gapComposer12.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController32);
                                                            Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                            if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                                objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 24);
                                                                gapComposer12.updateRememberedValue(objRememberedValue23);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                            break;
                                                        }
                                                    case 5:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer7 = (Composer) obj12;
                                                        int iIntValue6 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl2.getClass();
                                                        if ((iIntValue6 & 6) == 0) {
                                                            iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer13 = (GapComposer) composer7;
                                                        if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                            gapComposer13.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController32);
                                                            Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                            if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                                objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 26);
                                                                gapComposer13.updateRememberedValue(objRememberedValue24);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                            break;
                                                        }
                                                    case 6:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer8 = (Composer) obj12;
                                                        int iIntValue7 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl3.getClass();
                                                        if ((iIntValue7 & 6) == 0) {
                                                            iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer14 = (GapComposer) composer8;
                                                        if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                            gapComposer14.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController32);
                                                            Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                            if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                                objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 29);
                                                                gapComposer14.updateRememberedValue(objRememberedValue25);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                            break;
                                                        }
                                                    default:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer9 = (Composer) obj12;
                                                        int iIntValue8 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl4.getClass();
                                                        if ((iIntValue8 & 6) == 0) {
                                                            iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer15 = (GapComposer) composer9;
                                                        if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                            gapComposer15.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController32);
                                                            Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                            if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                                objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 27);
                                                                gapComposer15.updateRememberedValue(objRememberedValue26);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                            break;
                                                        }
                                                }
                                                return unit;
                                            }
                                        }), 2);
                                    }
                                    if (z202) {
                                        final byte b9 = 1;
                                        LazyGridIntervalContent.item$default(lazyGridIntervalContent, "TopPlaylist", null, new LoginScreenKt$$ExternalSyntheticLambda4((byte) 25), new ComposableLambdaImpl(true, 427431931, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda25
                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                                byte b102 = b9;
                                                Unit unit = Unit.INSTANCE;
                                                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                MutableState mutableState10 = mutableState92;
                                                NavHostController navHostController32 = navHostController2;
                                                switch (b102) {
                                                    case 0:
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                        Composer composer2 = (Composer) obj12;
                                                        int iIntValue = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl.getClass();
                                                        if ((iIntValue & 6) == 0) {
                                                            iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer82 = (GapComposer) composer2;
                                                        if (!gapComposer82.shouldExecute(1 & iIntValue, (iIntValue & 19) != 18)) {
                                                            gapComposer82.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance2 = gapComposer82.changedInstance(navHostController32) | gapComposer82.changed(mutableState10);
                                                            Object objRememberedValue192 = gapComposer82.rememberedValue();
                                                            if (zChangedInstance2 || objRememberedValue192 == neverEqualPolicy) {
                                                                objRememberedValue192 = new StatsScreenKt$$ExternalSyntheticLambda37(navHostController32, mutableState10, (byte) 4);
                                                                gapComposer82.updateRememberedValue(objRememberedValue192);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist122, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue192, 15)), true, null, null, gapComposer82, 384, 24);
                                                            break;
                                                        }
                                                    default:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer3 = (Composer) obj12;
                                                        int iIntValue2 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl.getClass();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            iIntValue2 |= ((GapComposer) composer3).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer9 = (GapComposer) composer3;
                                                        if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                            gapComposer9.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32) | gapComposer9.changed(mutableState10);
                                                            Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                            if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new StatsScreenKt$$ExternalSyntheticLambda37(navHostController32, mutableState10, (byte) 3);
                                                                gapComposer9.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist122, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 255)), true, null, true, gapComposer9, 24960, 8);
                                                            break;
                                                        }
                                                }
                                                return unit;
                                            }
                                        }), 2);
                                    }
                                    if (z192) {
                                        final byte b10 = 4;
                                        LazyGridIntervalContent.item$default(lazyGridIntervalContent, "uploadedPlaylist", null, new LoginScreenKt$$ExternalSyntheticLambda4((byte) 26), new ComposableLambdaImpl(true, 1140629850, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                                byte b72 = b10;
                                                Unit unit = Unit.INSTANCE;
                                                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                NavHostController navHostController32 = navHostController2;
                                                switch (b72) {
                                                    case 0:
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                        Composer composer2 = (Composer) obj12;
                                                        int iIntValue = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl.getClass();
                                                        if ((iIntValue & 6) == 0) {
                                                            iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer82 = (GapComposer) composer2;
                                                        if (!gapComposer82.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                            gapComposer82.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance2 = gapComposer82.changedInstance(navHostController32);
                                                            Object objRememberedValue192 = gapComposer82.rememberedValue();
                                                            if (zChangedInstance2 || objRememberedValue192 == neverEqualPolicy) {
                                                                objRememberedValue192 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController32, (byte) 1);
                                                                gapComposer82.updateRememberedValue(objRememberedValue192);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist112, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue192, 15)), true, null, null, gapComposer82, 384, 24);
                                                            break;
                                                        }
                                                    case 1:
                                                        LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                        Composer composer3 = (Composer) obj12;
                                                        int iIntValue2 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl2.getClass();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer9 = (GapComposer) composer3;
                                                        if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                            gapComposer9.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32);
                                                            Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                            if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 23);
                                                                gapComposer9.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist112, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                            break;
                                                        }
                                                    case 2:
                                                        LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                        Composer composer4 = (Composer) obj12;
                                                        int iIntValue3 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl3.getClass();
                                                        if ((iIntValue3 & 6) == 0) {
                                                            iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer10 = (GapComposer) composer4;
                                                        if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                            gapComposer10.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController32);
                                                            Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                            if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                                objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 25);
                                                                gapComposer10.updateRememberedValue(objRememberedValue21);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist112, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                            break;
                                                        }
                                                    case 3:
                                                        LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                        Composer composer5 = (Composer) obj12;
                                                        int iIntValue4 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl4.getClass();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer11 = (GapComposer) composer5;
                                                        if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                            gapComposer11.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController32);
                                                            Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                            if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                                objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 28);
                                                                gapComposer11.updateRememberedValue(objRememberedValue22);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist112, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                            break;
                                                        }
                                                    case 4:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer6 = (Composer) obj12;
                                                        int iIntValue5 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl.getClass();
                                                        if ((iIntValue5 & 6) == 0) {
                                                            iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer12 = (GapComposer) composer6;
                                                        if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                            gapComposer12.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController32);
                                                            Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                            if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                                objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 24);
                                                                gapComposer12.updateRememberedValue(objRememberedValue23);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist112, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                            break;
                                                        }
                                                    case 5:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer7 = (Composer) obj12;
                                                        int iIntValue6 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl2.getClass();
                                                        if ((iIntValue6 & 6) == 0) {
                                                            iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer13 = (GapComposer) composer7;
                                                        if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                            gapComposer13.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController32);
                                                            Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                            if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                                objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 26);
                                                                gapComposer13.updateRememberedValue(objRememberedValue24);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist112, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                            break;
                                                        }
                                                    case 6:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer8 = (Composer) obj12;
                                                        int iIntValue7 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl3.getClass();
                                                        if ((iIntValue7 & 6) == 0) {
                                                            iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer14 = (GapComposer) composer8;
                                                        if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                            gapComposer14.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController32);
                                                            Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                            if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                                objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 29);
                                                                gapComposer14.updateRememberedValue(objRememberedValue25);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist112, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                            break;
                                                        }
                                                    default:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer9 = (Composer) obj12;
                                                        int iIntValue8 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl4.getClass();
                                                        if ((iIntValue8 & 6) == 0) {
                                                            iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer15 = (GapComposer) composer9;
                                                        if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                            gapComposer15.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController32);
                                                            Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                            if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                                objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 27);
                                                                gapComposer15.updateRememberedValue(objRememberedValue26);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist112, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                            break;
                                                        }
                                                }
                                                return unit;
                                            }
                                        }), 2);
                                    }
                                    LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda5 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 6);
                                    LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda52 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 7);
                                    List list3 = list2;
                                    lazyGridIntervalContent.items(list3.size(), new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda5, list3, (byte) 18), null, new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda52, list3, (byte) 19), new ComposableLambdaImpl(true, -1117249557, new HistoryScreenKt$HistoryScreen$lambda$28$0$0$2$$inlined$itemsIndexed$3(list3, hapticFeedback, menuState3, coroutineScope3, navHostController2, mutableState9, playerConnection4, list3, str5, mutableState8, (byte) 2)));
                                    if (list3.isEmpty() && !z23 && !z22 && !z212 && !z202 && !z192 && !StringsKt.isBlank((String) mutableState82.getValue())) {
                                        LazyGridIntervalContent.item$default(lazyGridIntervalContent, "empty_search_result", new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 8), null, LibraryScreenKt.lambda$1853827769, 4);
                                    }
                                    break;
                                default:
                                    final byte b11 = 0;
                                    LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj10;
                                    lazyListIntervalContent.getClass();
                                    final byte b12 = 1;
                                    lazyListIntervalContent.item("filter", 0, new ComposableLambdaImpl(true, 985156206, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl5, (byte) 14)));
                                    lazyListIntervalContent.item("header", 0, new ComposableLambdaImpl(true, -1159301147, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl42, (byte) 15)));
                                    final NavHostController navHostController3 = navHostController;
                                    if (z23) {
                                        lazyListIntervalContent.item("likedPlaylist", new LoginScreenKt$$ExternalSyntheticLambda4((byte) 21), new ComposableLambdaImpl(true, 1298372873, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                                byte b72 = b12;
                                                Unit unit = Unit.INSTANCE;
                                                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                NavHostController navHostController32 = navHostController3;
                                                switch (b72) {
                                                    case 0:
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                        Composer composer2 = (Composer) obj12;
                                                        int iIntValue = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl.getClass();
                                                        if ((iIntValue & 6) == 0) {
                                                            iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer82 = (GapComposer) composer2;
                                                        if (!gapComposer82.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                            gapComposer82.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance2 = gapComposer82.changedInstance(navHostController32);
                                                            Object objRememberedValue192 = gapComposer82.rememberedValue();
                                                            if (zChangedInstance2 || objRememberedValue192 == neverEqualPolicy) {
                                                                objRememberedValue192 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController32, (byte) 1);
                                                                gapComposer82.updateRememberedValue(objRememberedValue192);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue192, 15)), true, null, null, gapComposer82, 384, 24);
                                                            break;
                                                        }
                                                    case 1:
                                                        LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                        Composer composer3 = (Composer) obj12;
                                                        int iIntValue2 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl2.getClass();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer9 = (GapComposer) composer3;
                                                        if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                            gapComposer9.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32);
                                                            Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                            if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 23);
                                                                gapComposer9.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                            break;
                                                        }
                                                    case 2:
                                                        LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                        Composer composer4 = (Composer) obj12;
                                                        int iIntValue3 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl3.getClass();
                                                        if ((iIntValue3 & 6) == 0) {
                                                            iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer10 = (GapComposer) composer4;
                                                        if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                            gapComposer10.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController32);
                                                            Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                            if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                                objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 25);
                                                                gapComposer10.updateRememberedValue(objRememberedValue21);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                            break;
                                                        }
                                                    case 3:
                                                        LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                        Composer composer5 = (Composer) obj12;
                                                        int iIntValue4 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl4.getClass();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer11 = (GapComposer) composer5;
                                                        if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                            gapComposer11.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController32);
                                                            Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                            if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                                objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 28);
                                                                gapComposer11.updateRememberedValue(objRememberedValue22);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist15, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                            break;
                                                        }
                                                    case 4:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer6 = (Composer) obj12;
                                                        int iIntValue5 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl.getClass();
                                                        if ((iIntValue5 & 6) == 0) {
                                                            iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer12 = (GapComposer) composer6;
                                                        if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                            gapComposer12.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController32);
                                                            Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                            if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                                objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 24);
                                                                gapComposer12.updateRememberedValue(objRememberedValue23);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                            break;
                                                        }
                                                    case 5:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer7 = (Composer) obj12;
                                                        int iIntValue6 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl2.getClass();
                                                        if ((iIntValue6 & 6) == 0) {
                                                            iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer13 = (GapComposer) composer7;
                                                        if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                            gapComposer13.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController32);
                                                            Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                            if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                                objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 26);
                                                                gapComposer13.updateRememberedValue(objRememberedValue24);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                            break;
                                                        }
                                                    case 6:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer8 = (Composer) obj12;
                                                        int iIntValue7 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl3.getClass();
                                                        if ((iIntValue7 & 6) == 0) {
                                                            iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer14 = (GapComposer) composer8;
                                                        if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                            gapComposer14.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController32);
                                                            Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                            if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                                objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 29);
                                                                gapComposer14.updateRememberedValue(objRememberedValue25);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                            break;
                                                        }
                                                    default:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer9 = (Composer) obj12;
                                                        int iIntValue8 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl4.getClass();
                                                        if ((iIntValue8 & 6) == 0) {
                                                            iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer15 = (GapComposer) composer9;
                                                        if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                            gapComposer15.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController32);
                                                            Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                            if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                                objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 27);
                                                                gapComposer15.updateRememberedValue(objRememberedValue26);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist15, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                            break;
                                                        }
                                                }
                                                return unit;
                                            }
                                        }));
                                    }
                                    final byte b13 = 2;
                                    if (z22) {
                                        lazyListIntervalContent.item("downloadedPlaylist", new LoginScreenKt$$ExternalSyntheticLambda4((byte) 22), new ComposableLambdaImpl(true, -805794880, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                                byte b72 = b13;
                                                Unit unit = Unit.INSTANCE;
                                                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                NavHostController navHostController32 = navHostController3;
                                                switch (b72) {
                                                    case 0:
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                        Composer composer2 = (Composer) obj12;
                                                        int iIntValue = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl.getClass();
                                                        if ((iIntValue & 6) == 0) {
                                                            iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer82 = (GapComposer) composer2;
                                                        if (!gapComposer82.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                            gapComposer82.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance2 = gapComposer82.changedInstance(navHostController32);
                                                            Object objRememberedValue192 = gapComposer82.rememberedValue();
                                                            if (zChangedInstance2 || objRememberedValue192 == neverEqualPolicy) {
                                                                objRememberedValue192 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController32, (byte) 1);
                                                                gapComposer82.updateRememberedValue(objRememberedValue192);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue192, 15)), true, null, null, gapComposer82, 384, 24);
                                                            break;
                                                        }
                                                    case 1:
                                                        LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                        Composer composer3 = (Composer) obj12;
                                                        int iIntValue2 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl2.getClass();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer9 = (GapComposer) composer3;
                                                        if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                            gapComposer9.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32);
                                                            Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                            if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 23);
                                                                gapComposer9.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                            break;
                                                        }
                                                    case 2:
                                                        LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                        Composer composer4 = (Composer) obj12;
                                                        int iIntValue3 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl3.getClass();
                                                        if ((iIntValue3 & 6) == 0) {
                                                            iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer10 = (GapComposer) composer4;
                                                        if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                            gapComposer10.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController32);
                                                            Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                            if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                                objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 25);
                                                                gapComposer10.updateRememberedValue(objRememberedValue21);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                            break;
                                                        }
                                                    case 3:
                                                        LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                        Composer composer5 = (Composer) obj12;
                                                        int iIntValue4 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl4.getClass();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer11 = (GapComposer) composer5;
                                                        if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                            gapComposer11.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController32);
                                                            Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                            if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                                objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 28);
                                                                gapComposer11.updateRememberedValue(objRememberedValue22);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist14, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                            break;
                                                        }
                                                    case 4:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer6 = (Composer) obj12;
                                                        int iIntValue5 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl.getClass();
                                                        if ((iIntValue5 & 6) == 0) {
                                                            iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer12 = (GapComposer) composer6;
                                                        if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                            gapComposer12.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController32);
                                                            Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                            if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                                objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 24);
                                                                gapComposer12.updateRememberedValue(objRememberedValue23);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                            break;
                                                        }
                                                    case 5:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer7 = (Composer) obj12;
                                                        int iIntValue6 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl2.getClass();
                                                        if ((iIntValue6 & 6) == 0) {
                                                            iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer13 = (GapComposer) composer7;
                                                        if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                            gapComposer13.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController32);
                                                            Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                            if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                                objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 26);
                                                                gapComposer13.updateRememberedValue(objRememberedValue24);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                            break;
                                                        }
                                                    case 6:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer8 = (Composer) obj12;
                                                        int iIntValue7 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl3.getClass();
                                                        if ((iIntValue7 & 6) == 0) {
                                                            iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer14 = (GapComposer) composer8;
                                                        if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                            gapComposer14.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController32);
                                                            Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                            if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                                objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 29);
                                                                gapComposer14.updateRememberedValue(objRememberedValue25);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                            break;
                                                        }
                                                    default:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer9 = (Composer) obj12;
                                                        int iIntValue8 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl4.getClass();
                                                        if ((iIntValue8 & 6) == 0) {
                                                            iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer15 = (GapComposer) composer9;
                                                        if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                            gapComposer15.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController32);
                                                            Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                            if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                                objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 27);
                                                                gapComposer15.updateRememberedValue(objRememberedValue26);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist14, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                            break;
                                                        }
                                                }
                                                return unit;
                                            }
                                        }));
                                    }
                                    final byte b14 = 3;
                                    if (z212) {
                                        lazyListIntervalContent.item("cachedPlaylist", new LoginScreenKt$$ExternalSyntheticLambda4((byte) 23), new ComposableLambdaImpl(true, 1742154625, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                                byte b72 = b14;
                                                Unit unit = Unit.INSTANCE;
                                                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                NavHostController navHostController32 = navHostController3;
                                                switch (b72) {
                                                    case 0:
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                        Composer composer2 = (Composer) obj12;
                                                        int iIntValue = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl.getClass();
                                                        if ((iIntValue & 6) == 0) {
                                                            iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer82 = (GapComposer) composer2;
                                                        if (!gapComposer82.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                            gapComposer82.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance2 = gapComposer82.changedInstance(navHostController32);
                                                            Object objRememberedValue192 = gapComposer82.rememberedValue();
                                                            if (zChangedInstance2 || objRememberedValue192 == neverEqualPolicy) {
                                                                objRememberedValue192 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController32, (byte) 1);
                                                                gapComposer82.updateRememberedValue(objRememberedValue192);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue192, 15)), true, null, null, gapComposer82, 384, 24);
                                                            break;
                                                        }
                                                    case 1:
                                                        LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                        Composer composer3 = (Composer) obj12;
                                                        int iIntValue2 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl2.getClass();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer9 = (GapComposer) composer3;
                                                        if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                            gapComposer9.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32);
                                                            Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                            if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 23);
                                                                gapComposer9.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                            break;
                                                        }
                                                    case 2:
                                                        LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                        Composer composer4 = (Composer) obj12;
                                                        int iIntValue3 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl3.getClass();
                                                        if ((iIntValue3 & 6) == 0) {
                                                            iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer10 = (GapComposer) composer4;
                                                        if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                            gapComposer10.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController32);
                                                            Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                            if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                                objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 25);
                                                                gapComposer10.updateRememberedValue(objRememberedValue21);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                            break;
                                                        }
                                                    case 3:
                                                        LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                        Composer composer5 = (Composer) obj12;
                                                        int iIntValue4 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl4.getClass();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer11 = (GapComposer) composer5;
                                                        if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                            gapComposer11.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController32);
                                                            Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                            if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                                objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 28);
                                                                gapComposer11.updateRememberedValue(objRememberedValue22);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist13, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                            break;
                                                        }
                                                    case 4:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer6 = (Composer) obj12;
                                                        int iIntValue5 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl.getClass();
                                                        if ((iIntValue5 & 6) == 0) {
                                                            iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer12 = (GapComposer) composer6;
                                                        if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                            gapComposer12.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController32);
                                                            Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                            if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                                objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 24);
                                                                gapComposer12.updateRememberedValue(objRememberedValue23);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                            break;
                                                        }
                                                    case 5:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer7 = (Composer) obj12;
                                                        int iIntValue6 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl2.getClass();
                                                        if ((iIntValue6 & 6) == 0) {
                                                            iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer13 = (GapComposer) composer7;
                                                        if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                            gapComposer13.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController32);
                                                            Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                            if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                                objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 26);
                                                                gapComposer13.updateRememberedValue(objRememberedValue24);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                            break;
                                                        }
                                                    case 6:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer8 = (Composer) obj12;
                                                        int iIntValue7 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl3.getClass();
                                                        if ((iIntValue7 & 6) == 0) {
                                                            iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer14 = (GapComposer) composer8;
                                                        if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                            gapComposer14.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController32);
                                                            Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                            if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                                objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 29);
                                                                gapComposer14.updateRememberedValue(objRememberedValue25);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                            break;
                                                        }
                                                    default:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer9 = (Composer) obj12;
                                                        int iIntValue8 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl4.getClass();
                                                        if ((iIntValue8 & 6) == 0) {
                                                            iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer15 = (GapComposer) composer9;
                                                        if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                            gapComposer15.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController32);
                                                            Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                            if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                                objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 27);
                                                                gapComposer15.updateRememberedValue(objRememberedValue26);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist13, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                            break;
                                                        }
                                                }
                                                return unit;
                                            }
                                        }));
                                    }
                                    if (z202) {
                                        lazyListIntervalContent.item("TopPlaylist", new LoginScreenKt$$ExternalSyntheticLambda4((byte) 24), new ComposableLambdaImpl(true, -4863166, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda25
                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                                byte b102 = b11;
                                                Unit unit = Unit.INSTANCE;
                                                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                MutableState mutableState10 = mutableState92;
                                                NavHostController navHostController32 = navHostController3;
                                                switch (b102) {
                                                    case 0:
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                        Composer composer2 = (Composer) obj12;
                                                        int iIntValue = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl.getClass();
                                                        if ((iIntValue & 6) == 0) {
                                                            iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer82 = (GapComposer) composer2;
                                                        if (!gapComposer82.shouldExecute(1 & iIntValue, (iIntValue & 19) != 18)) {
                                                            gapComposer82.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance2 = gapComposer82.changedInstance(navHostController32) | gapComposer82.changed(mutableState10);
                                                            Object objRememberedValue192 = gapComposer82.rememberedValue();
                                                            if (zChangedInstance2 || objRememberedValue192 == neverEqualPolicy) {
                                                                objRememberedValue192 = new StatsScreenKt$$ExternalSyntheticLambda37(navHostController32, mutableState10, (byte) 4);
                                                                gapComposer82.updateRememberedValue(objRememberedValue192);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist122, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue192, 15)), true, null, null, gapComposer82, 384, 24);
                                                            break;
                                                        }
                                                    default:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer3 = (Composer) obj12;
                                                        int iIntValue2 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl.getClass();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            iIntValue2 |= ((GapComposer) composer3).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer9 = (GapComposer) composer3;
                                                        if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                            gapComposer9.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32) | gapComposer9.changed(mutableState10);
                                                            Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                            if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new StatsScreenKt$$ExternalSyntheticLambda37(navHostController32, mutableState10, (byte) 3);
                                                                gapComposer9.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist122, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 255)), true, null, true, gapComposer9, 24960, 8);
                                                            break;
                                                        }
                                                }
                                                return unit;
                                            }
                                        }));
                                    }
                                    if (z192) {
                                        final byte b15 = 0;
                                        lazyListIntervalContent.item("uploadedPlaylist", new LoginScreenKt$$ExternalSyntheticLambda4((byte) 20), new ComposableLambdaImpl(true, -1751880957, new Function3() { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda14
                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                                byte b72 = b15;
                                                Unit unit = Unit.INSTANCE;
                                                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                NavHostController navHostController32 = navHostController3;
                                                switch (b72) {
                                                    case 0:
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                        Composer composer2 = (Composer) obj12;
                                                        int iIntValue = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl.getClass();
                                                        if ((iIntValue & 6) == 0) {
                                                            iIntValue |= ((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer82 = (GapComposer) composer2;
                                                        if (!gapComposer82.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                            gapComposer82.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance2 = gapComposer82.changedInstance(navHostController32);
                                                            Object objRememberedValue192 = gapComposer82.rememberedValue();
                                                            if (zChangedInstance2 || objRememberedValue192 == neverEqualPolicy) {
                                                                objRememberedValue192 = new SearchScreenKt$$ExternalSyntheticLambda11(navHostController32, (byte) 1);
                                                                gapComposer82.updateRememberedValue(objRememberedValue192);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist112, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue192, 15)), true, null, null, gapComposer82, 384, 24);
                                                            break;
                                                        }
                                                    case 1:
                                                        LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj11;
                                                        Composer composer3 = (Composer) obj12;
                                                        int iIntValue2 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl2.getClass();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            iIntValue2 |= ((GapComposer) composer3).changed(lazyItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer9 = (GapComposer) composer3;
                                                        if (!gapComposer9.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                            gapComposer9.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance3 = gapComposer9.changedInstance(navHostController32);
                                                            Object objRememberedValue20 = gapComposer9.rememberedValue();
                                                            if (zChangedInstance3 || objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 23);
                                                                gapComposer9.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist112, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 15)), true, null, null, gapComposer9, 384, 24);
                                                            break;
                                                        }
                                                    case 2:
                                                        LazyItemScopeImpl lazyItemScopeImpl3 = (LazyItemScopeImpl) obj11;
                                                        Composer composer4 = (Composer) obj12;
                                                        int iIntValue3 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl3.getClass();
                                                        if ((iIntValue3 & 6) == 0) {
                                                            iIntValue3 |= ((GapComposer) composer4).changed(lazyItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer10 = (GapComposer) composer4;
                                                        if (!gapComposer10.shouldExecute(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                            gapComposer10.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth3 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance4 = gapComposer10.changedInstance(navHostController32);
                                                            Object objRememberedValue21 = gapComposer10.rememberedValue();
                                                            if (zChangedInstance4 || objRememberedValue21 == neverEqualPolicy) {
                                                                objRememberedValue21 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 25);
                                                                gapComposer10.updateRememberedValue(objRememberedValue21);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist112, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl3, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth3, false, null, (Function0) objRememberedValue21, 15)), true, null, null, gapComposer10, 384, 24);
                                                            break;
                                                        }
                                                    case 3:
                                                        LazyItemScopeImpl lazyItemScopeImpl4 = (LazyItemScopeImpl) obj11;
                                                        Composer composer5 = (Composer) obj12;
                                                        int iIntValue4 = ((Integer) obj13).intValue();
                                                        lazyItemScopeImpl4.getClass();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            iIntValue4 |= ((GapComposer) composer5).changed(lazyItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer11 = (GapComposer) composer5;
                                                        if (!gapComposer11.shouldExecute(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                            gapComposer11.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth4 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance5 = gapComposer11.changedInstance(navHostController32);
                                                            Object objRememberedValue22 = gapComposer11.rememberedValue();
                                                            if (zChangedInstance5 || objRememberedValue22 == neverEqualPolicy) {
                                                                objRememberedValue22 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 28);
                                                                gapComposer11.updateRememberedValue(objRememberedValue22);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist112, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl4, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth4, false, null, (Function0) objRememberedValue22, 15)), true, null, null, gapComposer11, 384, 24);
                                                            break;
                                                        }
                                                    case 4:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer6 = (Composer) obj12;
                                                        int iIntValue5 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl.getClass();
                                                        if ((iIntValue5 & 6) == 0) {
                                                            iIntValue5 |= ((GapComposer) composer6).changed(lazyGridItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer12 = (GapComposer) composer6;
                                                        if (!gapComposer12.shouldExecute(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                            gapComposer12.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth5 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance6 = gapComposer12.changedInstance(navHostController32);
                                                            Object objRememberedValue23 = gapComposer12.rememberedValue();
                                                            if (zChangedInstance6 || objRememberedValue23 == neverEqualPolicy) {
                                                                objRememberedValue23 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 24);
                                                                gapComposer12.updateRememberedValue(objRememberedValue23);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist112, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth5, false, null, (Function0) objRememberedValue23, 15)), true, null, true, gapComposer12, 24960, 8);
                                                            break;
                                                        }
                                                    case 5:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl2 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer7 = (Composer) obj12;
                                                        int iIntValue6 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl2.getClass();
                                                        if ((iIntValue6 & 6) == 0) {
                                                            iIntValue6 |= ((GapComposer) composer7).changed(lazyGridItemScopeImpl2) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer13 = (GapComposer) composer7;
                                                        if (!gapComposer13.shouldExecute(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                                                            gapComposer13.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth6 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance7 = gapComposer13.changedInstance(navHostController32);
                                                            Object objRememberedValue24 = gapComposer13.rememberedValue();
                                                            if (zChangedInstance7 || objRememberedValue24 == neverEqualPolicy) {
                                                                objRememberedValue24 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 26);
                                                                gapComposer13.updateRememberedValue(objRememberedValue24);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist112, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth6, false, null, (Function0) objRememberedValue24, 255)), true, null, true, gapComposer13, 24960, 8);
                                                            break;
                                                        }
                                                    case 6:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl3 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer8 = (Composer) obj12;
                                                        int iIntValue7 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl3.getClass();
                                                        if ((iIntValue7 & 6) == 0) {
                                                            iIntValue7 |= ((GapComposer) composer8).changed(lazyGridItemScopeImpl3) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer14 = (GapComposer) composer8;
                                                        if (!gapComposer14.shouldExecute(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                                            gapComposer14.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth7 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance8 = gapComposer14.changedInstance(navHostController32);
                                                            Object objRememberedValue25 = gapComposer14.rememberedValue();
                                                            if (zChangedInstance8 || objRememberedValue25 == neverEqualPolicy) {
                                                                objRememberedValue25 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 29);
                                                                gapComposer14.updateRememberedValue(objRememberedValue25);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist112, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl3, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth7, false, null, (Function0) objRememberedValue25, 255)), true, null, true, gapComposer14, 24960, 8);
                                                            break;
                                                        }
                                                    default:
                                                        LazyGridItemScopeImpl lazyGridItemScopeImpl4 = (LazyGridItemScopeImpl) obj11;
                                                        Composer composer9 = (Composer) obj12;
                                                        int iIntValue8 = ((Integer) obj13).intValue();
                                                        lazyGridItemScopeImpl4.getClass();
                                                        if ((iIntValue8 & 6) == 0) {
                                                            iIntValue8 |= ((GapComposer) composer9).changed(lazyGridItemScopeImpl4) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer15 = (GapComposer) composer9;
                                                        if (!gapComposer15.shouldExecute(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                                            gapComposer15.skipToGroupEnd();
                                                            break;
                                                        } else {
                                                            Modifier modifierFillMaxWidth8 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChangedInstance9 = gapComposer15.changedInstance(navHostController32);
                                                            Object objRememberedValue26 = gapComposer15.rememberedValue();
                                                            if (zChangedInstance9 || objRememberedValue26 == neverEqualPolicy) {
                                                                objRememberedValue26 = new MainActivity$$ExternalSyntheticLambda2(navHostController32, (byte) 27);
                                                                gapComposer15.updateRememberedValue(objRememberedValue26);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist112, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl4, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth8, false, null, (Function0) objRememberedValue26, 255)), true, null, true, gapComposer15, 24960, 8);
                                                            break;
                                                        }
                                                }
                                                return unit;
                                            }
                                        }));
                                    }
                                    LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda53 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 3);
                                    LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda54 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 4);
                                    List list4 = list2;
                                    lazyListIntervalContent.items(list4.size(), new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda53, list4, (byte) 16), new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda54, list4, (byte) 17), new ComposableLambdaImpl(true, 802480018, new HistoryScreenKt$HistoryScreen$lambda$28$0$0$2$$inlined$itemsIndexed$3(list4, hapticFeedback, menuState3, coroutineScope3, navHostController3, mutableState9, playerConnection4, list4, str5, mutableState8, (byte) 1)));
                                    if (list4.isEmpty() && !z23 && !z22 && !z212 && !z202 && !z192 && !StringsKt.isBlank((String) mutableState82.getValue())) {
                                        LazyListIntervalContent.item$default(lazyListIntervalContent, "empty_search_result", null, LibraryScreenKt.lambda$796068548, 2);
                                    }
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    gapComposer3 = gapComposer8;
                    gapComposer3.updateRememberedValue(objRememberedValue19);
                } else {
                    providableCompositionLocal3 = providableCompositionLocal6;
                    obj5 = obj;
                    pullToRefreshStateImpl = pullToRefreshStateImplRememberPullToRefreshState;
                    gridCells$Adaptive = gridCells$Adaptive2;
                    gapComposer3 = gapComposer8;
                }
                GapComposer gapComposer9 = gapComposer3;
                LifecyclesKt.LazyVerticalGrid(gridCells$Adaptive, null, lazyGridState, insetsPaddingValuesAsPaddingValues2, null, null, null, false, null, null, (Function1) objRememberedValue19, gapComposer9, 0, 2034);
                gapComposer9.end(false);
                gapComposer = gapComposer9;
                providableCompositionLocal2 = providableCompositionLocal3;
                obj4 = obj5;
            }
            MutableState mutableState10 = mutableState;
            boolean zChanged11 = gapComposer.changed(mutableState10);
            Object objRememberedValue20 = gapComposer.rememberedValue();
            if (zChanged11 || objRememberedValue20 == obj4) {
                objRememberedValue20 = new PlayerKt$$ExternalSyntheticLambda7(mutableState10, (byte) 25);
                gapComposer.updateRememberedValue(objRememberedValue20);
            }
            Function0 function02 = (Function0) objRememberedValue20;
            BiasAlignment biasAlignment = Alignment.Companion.BottomEnd;
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            CardKt.m259FloatingActionButtonXz6DiA(function02, OffsetKt.m135padding3ABfNKs(OffsetKt.windowInsetsPadding(boxScopeInstance.align(companion, biasAlignment), new LimitInsets((WindowInsets) gapComposer.consume(providableCompositionLocal2), 47)), 16.0f), null, 0L, 0L, null, lambda$119083619, gapComposer, 12582912, 124);
            PullToRefreshDefaults.INSTANCE.m378Indicator2poqoh4(pullToRefreshStateImpl, ((Boolean) mutableStateCollectAsStateWithLifecycle12.getValue()).booleanValue(), OffsetKt.padding(boxScopeInstance.align(companion, Alignment.Companion.TopCenter), OffsetKt.asPaddingValues((WindowInsets) gapComposer.consume(providableCompositionLocal2), gapComposer)), 0L, 0L, CropImageView.DEFAULT_ASPECT_RATIO, gapComposer, 1572864);
            gapComposer.end(true);
            libraryMixViewModel2 = libraryMixViewModel4;
        } else {
            gapComposer = gapComposer4;
            gapComposer.skipToGroupEnd();
            libraryMixViewModel2 = libraryMixViewModel;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            final byte b6 = 1;
            recomposeScopeImplEndRestartGroup2.block = new Function2(navHostController, composableLambdaImpl, libraryViewType, function1, libraryMixViewModel2, i, b6) { // from class: com.metrolist.music.ui.screens.library.LibraryMixScreenKt$$ExternalSyntheticLambda0
                public final /* synthetic */ byte $r8$classId;
                public final /* synthetic */ NavHostController f$0;
                public final /* synthetic */ ComposableLambdaImpl f$1;
                public final /* synthetic */ LibraryViewType f$2;
                public final /* synthetic */ Function1 f$3;
                public final /* synthetic */ LibraryMixViewModel f$4;

                {
                    this.$r8$classId = b6;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj62, Object obj72) {
                    byte b22 = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    switch (b22) {
                        case 0:
                            ((Integer) obj72).getClass();
                            int iUpdateChangedFlags = Stack.updateChangedFlags(49);
                            LibraryScreenKt.LibraryMixScreen(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj62, iUpdateChangedFlags);
                            break;
                        default:
                            ((Integer) obj72).getClass();
                            int iUpdateChangedFlags2 = Stack.updateChangedFlags(49);
                            LibraryScreenKt.LibraryMixScreen(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj62, iUpdateChangedFlags2);
                            break;
                    }
                    return unit;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v57, types: [java.lang.Boolean] */
    public static final void LibraryPlaylistsScreen(final NavHostController navHostController, final ComposableLambdaImpl composableLambdaImpl, LibraryViewType libraryViewType, Function1 function1, LibraryPlaylistsViewModel libraryPlaylistsViewModel, boolean z, Composer composer, int i) {
        boolean z2;
        LibraryPlaylistsViewModel libraryPlaylistsViewModel2;
        int i2;
        boolean z3;
        HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2 anonymousClass2;
        boolean z4;
        boolean z5;
        boolean z6;
        MutableState mutableStateCollectAsStateWithLifecycle;
        Continuation continuation;
        LazyListState lazyListState;
        LazyGridState lazyGridState;
        Object obj;
        CoroutineScope coroutineScope;
        int i3;
        boolean z7;
        MutableState mutableState;
        Object obj2;
        StaticProvidableCompositionLocal staticProvidableCompositionLocal;
        boolean z8;
        Object obj3;
        Object obj4;
        MutableState mutableState2;
        SavedStateHandle savedStateHandle;
        navHostController.getClass();
        libraryViewType.getClass();
        function1.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1998928803);
        int i4 = i | (gapComposer.changedInstance(navHostController) ? 4 : 2) | (gapComposer.changed(libraryViewType.ordinal()) ? 256 : 128) | (gapComposer.changedInstance(function1) ? 2048 : 1024) | 1777664;
        if (gapComposer.shouldExecute(i4 & 1, (599187 & i4) != 599186)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) gapComposer.consume(LocalViewModelStoreOwner.LocalViewModelStoreOwner);
                if (viewModelStoreOwner == null) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    libraryPlaylistsViewModel2 = (LibraryPlaylistsViewModel) UtilsKt.viewModel(Reflection.getOrCreateKotlinClass(LibraryPlaylistsViewModel.class), viewModelStoreOwner, MathKt.rememberHiltViewModelFactory(ViewModelKt.getViewModelProviderFactory(viewModelStoreOwner), gapComposer), ViewModelKt.getViewModelCreationExtras(viewModelStoreOwner), gapComposer);
                    i2 = i4 & (-57345);
                    z3 = true;
                }
            } else {
                gapComposer.skipToGroupEnd();
                i2 = i4 & (-57345);
                libraryPlaylistsViewModel2 = libraryPlaylistsViewModel;
                z3 = z;
            }
            gapComposer.endDefaults();
            final MenuState menuState = (MenuState) gapComposer.consume(BottomSheetMenuKt.LocalMenuState);
            SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) gapComposer.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
            Object objRememberedValue = gapComposer.rememberedValue();
            Object obj5 = Composer.Companion.Empty;
            if (objRememberedValue == obj5) {
                objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue;
            Preferences$Key preferences$Key = PreferenceKeysKt.PlaylistSortTypeKey;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = AndroidCompositionLocals_androidKt.LocalContext;
            Context context = (Context) gapComposer.consume(staticProvidableCompositionLocal2);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (objRememberedValue2 == obj5) {
                objRememberedValue2 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            CoroutineScope coroutineScope3 = (CoroutineScope) objRememberedValue2;
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (objRememberedValue3 == obj5) {
                objRememberedValue3 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context).getData(), preferences$Key, (byte) 10));
                gapComposer.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue3, PlaylistSortType.CREATE_DATE, gapComposer, 48);
            Object objRememberedValue4 = gapComposer.rememberedValue();
            if (objRememberedValue4 == obj5) {
                objRememberedValue4 = new LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$2(mutableStateCollectAsStateWithLifecycle2, coroutineScope3, context, preferences$Key);
                gapComposer.updateRememberedValue(objRememberedValue4);
            }
            LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$2 libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$2 = (LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$2) objRememberedValue4;
            PlaylistSortType playlistSortType = (PlaylistSortType) libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$2.component1();
            HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2 anonymousClass22 = new HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2(libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$2, (byte) 18);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.PlaylistSortDescendingKey, Boolean.TRUE, gapComposer, 48);
            boolean zBooleanValue = ((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue()).booleanValue();
            MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda0 = new MimesKt$$ExternalSyntheticLambda0((byte) 18, dataStoreKt$rememberPreference$1$1RememberPreference);
            Preferences$Key preferences$Key2 = PreferenceKeysKt.GridItemsSizeKey;
            Context context2 = (Context) gapComposer.consume(staticProvidableCompositionLocal2);
            Object objRememberedValue5 = gapComposer.rememberedValue();
            if (objRememberedValue5 == obj5) {
                objRememberedValue5 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue5);
            }
            CoroutineScope coroutineScope4 = (CoroutineScope) objRememberedValue5;
            Object objRememberedValue6 = gapComposer.rememberedValue();
            if (objRememberedValue6 == obj5) {
                anonymousClass2 = anonymousClass22;
                objRememberedValue6 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context2).getData(), preferences$Key2, (byte) 11));
                gapComposer.updateRememberedValue(objRememberedValue6);
            } else {
                anonymousClass2 = anonymousClass22;
            }
            GridItemSize gridItemSize = GridItemSize.BIG;
            MutableState mutableStateCollectAsStateWithLifecycle3 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue6, gridItemSize, gapComposer, 48);
            Object objRememberedValue7 = gapComposer.rememberedValue();
            if (objRememberedValue7 == obj5) {
                objRememberedValue7 = new LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$4(mutableStateCollectAsStateWithLifecycle3, coroutineScope4, context2, preferences$Key2);
                gapComposer.updateRememberedValue(objRememberedValue7);
            }
            LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$4 libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$4 = (LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$4) objRememberedValue7;
            MutableState mutableStateCollectAsStateWithLifecycle4 = FileSystemsKt.collectAsStateWithLifecycle(libraryPlaylistsViewModel2.allPlaylists, gapComposer);
            Object[] objArr = new Object[0];
            Object objRememberedValue8 = gapComposer.rememberedValue();
            if (objRememberedValue8 == obj5) {
                objRememberedValue8 = new SearchScreenKt$$ExternalSyntheticLambda0((byte) 3);
                gapComposer.updateRememberedValue(objRememberedValue8);
            }
            MutableState mutableState3 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue8, gapComposer, 48);
            final MutableState mutableStateCollectAsStateWithLifecycle5 = FileSystemsKt.collectAsStateWithLifecycle(libraryPlaylistsViewModel2.searchQuery, gapComposer);
            boolean zChanged = gapComposer.changed((String) mutableStateCollectAsStateWithLifecycle5.getValue());
            Object objRememberedValue9 = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue9 == obj5) {
                objRememberedValue9 = StringExtKt.normalizeForSearch((String) mutableStateCollectAsStateWithLifecycle5.getValue());
                gapComposer.updateRememberedValue(objRememberedValue9);
            }
            String str = (String) objRememberedValue9;
            boolean zChanged2 = gapComposer.changed((List) mutableStateCollectAsStateWithLifecycle4.getValue()) | gapComposer.changed(str);
            Object objRememberedValue10 = gapComposer.rememberedValue();
            if (zChanged2 || objRememberedValue10 == obj5) {
                if (StringsKt.isBlank(str)) {
                    objRememberedValue10 = (List) mutableStateCollectAsStateWithLifecycle4.getValue();
                } else {
                    List list = (List) mutableStateCollectAsStateWithLifecycle4.getValue();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Iterator it2 = it;
                        if (StringExtKt.matchesNormalizedQuery(str, ((Playlist) next).playlist.name)) {
                            arrayList.add(next);
                        }
                        it = it2;
                    }
                    objRememberedValue10 = arrayList;
                }
                gapComposer.updateRememberedValue(objRememberedValue10);
            }
            List list2 = (List) objRememberedValue10;
            MutableState mutableStateCollectAsStateWithLifecycle6 = FileSystemsKt.collectAsStateWithLifecycle(libraryPlaylistsViewModel2.topValue, 50, gapComposer, 48);
            String string = UUID.randomUUID().toString();
            string.getClass();
            String strStringResource = MathKt.stringResource(R.string.liked, gapComposer);
            PlaylistEntity playlistEntity = new PlaylistEntity(string, strStringResource, null, null, false, null, null, null, null, null, null, 16380);
            EmptyList emptyList = EmptyList.INSTANCE;
            boolean z9 = z3;
            Playlist playlist = new Playlist(playlistEntity, 0, emptyList);
            String string2 = UUID.randomUUID().toString();
            string2.getClass();
            String strStringResource2 = MathKt.stringResource(R.string.offline, gapComposer);
            Playlist playlist2 = new Playlist(new PlaylistEntity(string2, strStringResource2, null, null, false, null, null, null, null, null, null, 16380), 0, emptyList);
            String string3 = UUID.randomUUID().toString();
            string3.getClass();
            String str2 = MathKt.stringResource(R.string.my_top, gapComposer) + ServerSentEventKt.SPACE + mutableStateCollectAsStateWithLifecycle6.getValue();
            Playlist playlist3 = new Playlist(new PlaylistEntity(string3, str2, null, null, false, null, null, null, null, null, null, 16380), 0, emptyList);
            String string4 = UUID.randomUUID().toString();
            string4.getClass();
            String strStringResource3 = MathKt.stringResource(R.string.uploaded_playlist, gapComposer);
            Playlist playlist4 = new Playlist(new PlaylistEntity(string4, strStringResource3, null, null, false, null, null, null, null, null, null, 16380), 0, emptyList);
            String string5 = UUID.randomUUID().toString();
            string5.getClass();
            String strStringResource4 = MathKt.stringResource(R.string.cached_playlist, gapComposer);
            Playlist playlist5 = new Playlist(new PlaylistEntity(string5, strStringResource4, null, null, false, null, null, null, null, null, null, 16380), 0, emptyList);
            Preferences$Key preferences$Key3 = PreferenceKeysKt.ShowLikedPlaylistKey;
            Boolean bool = Boolean.TRUE;
            boolean zBooleanValue2 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(preferences$Key3, bool, gapComposer, 48).$state.getValue()).booleanValue();
            boolean zBooleanValue3 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.ShowDownloadedPlaylistKey, bool, gapComposer, 48).$state.getValue()).booleanValue();
            boolean zBooleanValue4 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.ShowTopPlaylistKey, bool, gapComposer, 48).$state.getValue()).booleanValue();
            boolean zBooleanValue5 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.ShowUploadedPlaylistKey, bool, gapComposer, 48).$state.getValue()).booleanValue();
            boolean zBooleanValue6 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.ShowCachedPlaylistKey, bool, gapComposer, 48).$state.getValue()).booleanValue();
            boolean z10 = zBooleanValue2 && StringExtKt.matchesNormalizedQuery(str, strStringResource);
            boolean z11 = zBooleanValue3 && StringExtKt.matchesNormalizedQuery(str, strStringResource2);
            boolean z12 = zBooleanValue6 && StringExtKt.matchesNormalizedQuery(str, strStringResource4);
            boolean z13 = zBooleanValue4 && StringExtKt.matchesNormalizedQuery(str, str2);
            int i5 = i2;
            boolean z14 = zBooleanValue5 && StringExtKt.matchesNormalizedQuery(str, strStringResource3);
            boolean zChanged3 = gapComposer.changed(list2) | gapComposer.changed(z10) | gapComposer.changed(z11) | gapComposer.changed(z12) | gapComposer.changed(z13) | gapComposer.changed(z14) | gapComposer.changed(mutableStateCollectAsStateWithLifecycle6.getValue());
            boolean z15 = z14;
            Object objRememberedValue11 = gapComposer.rememberedValue();
            boolean z16 = z12;
            if (zChanged3 || objRememberedValue11 == obj5) {
                ListBuilder listBuilderCreateListBuilder = CollectionsKt__IterablesKt.createListBuilder();
                if (z10) {
                    z4 = z13;
                    z5 = true;
                    listBuilderCreateListBuilder.add(new VisiblePlaylistItem("likedPlaylist", playlist, true, "auto_playlist/liked"));
                } else {
                    z4 = z13;
                    z5 = true;
                }
                if (z11) {
                    listBuilderCreateListBuilder.add(new VisiblePlaylistItem("downloadedPlaylist", playlist2, z5, "auto_playlist/downloaded"));
                }
                if (z16) {
                    listBuilderCreateListBuilder.add(new VisiblePlaylistItem("cachedPlaylist", playlist5, z5, "cache_playlist/cached"));
                }
                if (z4) {
                    z6 = true;
                    listBuilderCreateListBuilder.add(new VisiblePlaylistItem("TopPlaylist", playlist3, true, "top_playlist/" + mutableStateCollectAsStateWithLifecycle6.getValue()));
                } else {
                    z6 = true;
                }
                if (z15) {
                    listBuilderCreateListBuilder.add(new VisiblePlaylistItem("uploadedPlaylist", playlist4, z6, "auto_playlist/uploaded"));
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj6 : list2) {
                    if (hashSet.add(((Playlist) obj6).playlist.id)) {
                        arrayList2.add(obj6);
                    }
                }
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj7 = arrayList2.get(i6);
                    i6++;
                    Playlist playlist6 = (Playlist) obj7;
                    listBuilderCreateListBuilder.add(new VisiblePlaylistItem(playlist6.playlist.id, playlist6, false, null));
                }
                objRememberedValue11 = CollectionsKt__IterablesKt.build(listBuilderCreateListBuilder);
                gapComposer.updateRememberedValue(objRememberedValue11);
            }
            final List list3 = (List) objRememberedValue11;
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(gapComposer);
            LazyGridState lazyGridStateRememberLazyGridState = LazyGridStateKt.rememberLazyGridState(gapComposer);
            MutableState mutableStateCurrentBackStackEntryAsState = IntMath.currentBackStackEntryAsState(navHostController, gapComposer);
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) mutableStateCurrentBackStackEntryAsState.getValue();
            ReadonlyStateFlow stateFlow = (navBackStackEntry == null || (savedStateHandle = navBackStackEntry.getSavedStateHandle()) == null) ? null : savedStateHandle.getStateFlow(Boolean.FALSE, "scrollToTop");
            if (stateFlow == null) {
                gapComposer.startReplaceGroup(373043553);
                gapComposer.end(false);
                mutableStateCollectAsStateWithLifecycle = null;
            } else {
                gapComposer.startReplaceGroup(1120412320);
                mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(stateFlow, gapComposer);
                gapComposer.end(false);
            }
            String str3 = (String) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.InnerTubeCookieKey, "", gapComposer, 48).$state.getValue();
            boolean zChanged4 = gapComposer.changed(str3);
            Object objRememberedValue12 = gapComposer.rememberedValue();
            if (zChanged4 || objRememberedValue12 == obj5) {
                objRememberedValue12 = Boolean.valueOf(StringsKt__IndentKt.parseCookieString(str3).containsKey("SAPISID"));
                gapComposer.updateRememberedValue(objRememberedValue12);
            }
            ((Boolean) objRememberedValue12).getClass();
            boolean zBooleanValue7 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.YtmSyncKey, Boolean.TRUE, gapComposer, 48).$state.getValue()).booleanValue();
            boolean zChanged5 = gapComposer.changed(zBooleanValue7) | gapComposer.changedInstance(libraryPlaylistsViewModel2);
            Object objRememberedValue13 = gapComposer.rememberedValue();
            if (zChanged5 || objRememberedValue13 == obj5) {
                continuation = null;
                objRememberedValue13 = new Updater$checkForUpdate$2(zBooleanValue7, (Object) libraryPlaylistsViewModel2, continuation, (byte) 8);
                gapComposer.updateRememberedValue(objRememberedValue13);
            } else {
                continuation = null;
            }
            Stack.LaunchedEffect(gapComposer, Unit.INSTANCE, (Function2) objRememberedValue13);
            if (mutableStateCollectAsStateWithLifecycle != null) {
                continuation = (Boolean) mutableStateCollectAsStateWithLifecycle.getValue();
            }
            boolean zChanged6 = gapComposer.changed(mutableStateCollectAsStateWithLifecycle) | ((i5 & 896) == 256) | gapComposer.changed(lazyListStateRememberLazyListState) | gapComposer.changed(lazyGridStateRememberLazyGridState) | gapComposer.changed(mutableStateCurrentBackStackEntryAsState);
            Object objRememberedValue14 = gapComposer.rememberedValue();
            if (zChanged6 || objRememberedValue14 == obj5) {
                lazyListState = lazyListStateRememberLazyListState;
                lazyGridState = lazyGridStateRememberLazyGridState;
                objRememberedValue14 = new LibraryMixScreenKt$LibraryMixScreen$6$1(mutableStateCollectAsStateWithLifecycle, libraryViewType, lazyListState, lazyGridState, mutableStateCurrentBackStackEntryAsState, null, (byte) 1);
                gapComposer.updateRememberedValue(objRememberedValue14);
            } else {
                lazyListState = lazyListStateRememberLazyListState;
                lazyGridState = lazyGridStateRememberLazyGridState;
            }
            Stack.LaunchedEffect(gapComposer, continuation, (Function2) objRememberedValue14);
            Object[] objArr2 = new Object[0];
            Object objRememberedValue15 = gapComposer.rememberedValue();
            if (objRememberedValue15 == obj5) {
                objRememberedValue15 = new SearchScreenKt$$ExternalSyntheticLambda0((byte) 4);
                gapComposer.updateRememberedValue(objRememberedValue15);
            }
            MutableState mutableState4 = (MutableState) SaverKt.rememberSaveable(objArr2, (Function0) objRememberedValue15, gapComposer, 48);
            if (((Boolean) mutableState4.getValue()).booleanValue()) {
                gapComposer.startReplaceGroup(373959418);
                boolean zChanged7 = gapComposer.changed(mutableState4);
                Object objRememberedValue16 = gapComposer.rememberedValue();
                if (zChanged7 || objRememberedValue16 == obj5) {
                    objRememberedValue16 = new PlayerKt$$ExternalSyntheticLambda7(mutableState4, (byte) 29);
                    gapComposer.updateRememberedValue(objRememberedValue16);
                }
                Function0 function0 = (Function0) objRememberedValue16;
                boolean zChanged8 = gapComposer.changed(mutableState4) | gapComposer.changedInstance(navHostController);
                Object objRememberedValue17 = gapComposer.rememberedValue();
                if (zChanged8 || objRememberedValue17 == obj5) {
                    i3 = 1;
                    objRememberedValue17 = new LibraryMixScreenKt$$ExternalSyntheticLambda7(navHostController, mutableState4, (byte) 1);
                    gapComposer.updateRememberedValue(objRememberedValue17);
                } else {
                    i3 = 1;
                }
                Function1 function12 = (Function1) objRememberedValue17;
                obj = obj5;
                coroutineScope = coroutineScope2;
                DialogKt.CreatePlaylistDialog(function0, null, z9, function12, gapComposer, 432, 0);
                gapComposer = gapComposer;
                z7 = false;
                gapComposer.end(false);
            } else {
                obj = obj5;
                coroutineScope = coroutineScope2;
                i3 = 1;
                z7 = false;
                gapComposer.startReplaceGroup(374333247);
                gapComposer.end(false);
            }
            LibraryPlaylistsViewModel libraryPlaylistsViewModel3 = libraryPlaylistsViewModel2;
            int i7 = i3;
            Object obj8 = obj;
            final ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1156221201, new ChipKt$$ExternalSyntheticLambda0(libraryPlaylistsViewModel3, mutableState3, softwareKeyboardController, mutableStateCollectAsStateWithLifecycle5, playlistSortType, zBooleanValue, anonymousClass2, mimesKt$$ExternalSyntheticLambda0, list3, function1, libraryViewType), gapComposer);
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, z7);
            final CoroutineScope coroutineScope5 = coroutineScope;
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, fillElement);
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
            int iOrdinal = libraryViewType.ordinal();
            if (iOrdinal == 0) {
                mutableState = mutableState4;
                obj2 = obj8;
                libraryPlaylistsViewModel = libraryPlaylistsViewModel3;
                gapComposer.startReplaceGroup(-1149652379);
                staticProvidableCompositionLocal = MainActivityKt.LocalPlayerAwareWindowInsets;
                InsetsPaddingValues insetsPaddingValuesAsPaddingValues = OffsetKt.asPaddingValues((WindowInsets) gapComposer.consume(staticProvidableCompositionLocal), gapComposer);
                boolean zChangedInstance = gapComposer.changedInstance(list3) | gapComposer.changed(mutableStateCollectAsStateWithLifecycle5) | gapComposer.changedInstance(navHostController) | gapComposer.changed(menuState) | gapComposer.changedInstance(coroutineScope5);
                Object objRememberedValue18 = gapComposer.rememberedValue();
                if (zChangedInstance || objRememberedValue18 == obj2) {
                    final byte b = 0;
                    Function1 function13 = new Function1() { // from class: com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj9) {
                            byte b2 = b;
                            Unit unit = Unit.INSTANCE;
                            MutableState mutableState5 = mutableStateCollectAsStateWithLifecycle5;
                            ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImplRememberComposableLambda;
                            ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl;
                            switch (b2) {
                                case 0:
                                    LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj9;
                                    lazyListIntervalContent.getClass();
                                    lazyListIntervalContent.item("filter", 0, new ComposableLambdaImpl(true, -1565642768, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl3, (byte) 21)));
                                    lazyListIntervalContent.item("header", 0, new ComposableLambdaImpl(true, 1602080089, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl2, (byte) 18)));
                                    final List list4 = list3;
                                    if (list4.isEmpty()) {
                                        LazyListIntervalContent.item$default(lazyListIntervalContent, "empty_placeholder", null, new ComposableLambdaImpl(true, -2124390219, new QueueKt$$ExternalSyntheticLambda21(mutableState5, (byte) 20)), 2);
                                    }
                                    LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda5 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 10);
                                    LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda52 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 11);
                                    int size2 = list4.size();
                                    ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 = new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda5, list4, (byte) 20);
                                    ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$12 = new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda52, list4, (byte) 21);
                                    final byte b3 = 0;
                                    final NavHostController navHostController2 = navHostController;
                                    final MenuState menuState2 = menuState;
                                    final CoroutineScope coroutineScope6 = coroutineScope5;
                                    lazyListIntervalContent.items(size2, artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1, artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$12, new ComposableLambdaImpl(true, 802480018, new Function4() { // from class: com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$lambda$20$0$0$$inlined$items$3
                                        @Override // kotlin.jvm.functions.Function4
                                        public final Object invoke(Object obj10, Object obj11, Object obj12, Object obj13) {
                                            int i8;
                                            int i9;
                                            GapComposer gapComposer2;
                                            byte b4 = b3;
                                            Unit unit2 = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                            List list5 = list4;
                                            final NavHostController navHostController3 = navHostController2;
                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                            final byte b5 = 0;
                                            final byte b6 = 1;
                                            switch (b4) {
                                                case 0:
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj10;
                                                    int iIntValue = ((Number) obj11).intValue();
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue2 = ((Number) obj13).intValue();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        i8 = iIntValue2 | (((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2);
                                                    } else {
                                                        i8 = iIntValue2;
                                                    }
                                                    if ((iIntValue2 & 48) == 0) {
                                                        i8 |= ((GapComposer) composer2).changed(iIntValue) ? 32 : 16;
                                                    }
                                                    GapComposer gapComposer3 = (GapComposer) composer2;
                                                    if (!gapComposer3.shouldExecute(i8 & 1, (i8 & 147) != 146)) {
                                                        gapComposer3.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        final VisiblePlaylistItem visiblePlaylistItem = (VisiblePlaylistItem) list5.get(iIntValue);
                                                        gapComposer3.startReplaceGroup(-470926478);
                                                        if (visiblePlaylistItem.autoPlaylist) {
                                                            gapComposer3.startReplaceGroup(-470887543);
                                                            Playlist playlist7 = visiblePlaylistItem.playlist;
                                                            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChanged9 = gapComposer3.changed(visiblePlaylistItem) | gapComposer3.changedInstance(navHostController3);
                                                            Object objRememberedValue19 = gapComposer3.rememberedValue();
                                                            if (zChanged9 || objRememberedValue19 == neverEqualPolicy) {
                                                                objRememberedValue19 = new Function0() { // from class: com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$5$1$1$6$1$1
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        byte b7 = b5;
                                                                        Unit unit3 = Unit.INSTANCE;
                                                                        NavHostController navHostController4 = navHostController3;
                                                                        VisiblePlaylistItem visiblePlaylistItem2 = visiblePlaylistItem;
                                                                        switch (b7) {
                                                                            case 0:
                                                                                String str4 = visiblePlaylistItem2.route;
                                                                                if (str4 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str4);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            default:
                                                                                String str5 = visiblePlaylistItem2.route;
                                                                                if (str5 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str5);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        return unit3;
                                                                    }
                                                                };
                                                                gapComposer3.updateRememberedValue(objRememberedValue19);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist7, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue19, 15)), true, null, null, gapComposer3, 384, 24);
                                                            gapComposer3.end(false);
                                                        } else {
                                                            gapComposer3.startReplaceGroup(-470327776);
                                                            LibraryKt.LibraryPlaylistListItem(menuState2, coroutineScope6, visiblePlaylistItem.playlist, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, companion), gapComposer3, 0);
                                                            gapComposer3.end(false);
                                                        }
                                                        gapComposer3.end(false);
                                                        break;
                                                    }
                                                default:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj10;
                                                    int iIntValue3 = ((Number) obj11).intValue();
                                                    Composer composer3 = (Composer) obj12;
                                                    int iIntValue4 = ((Number) obj13).intValue();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        i9 = iIntValue4 | (((GapComposer) composer3).changed(lazyGridItemScopeImpl) ? 4 : 2);
                                                    } else {
                                                        i9 = iIntValue4;
                                                    }
                                                    if ((iIntValue4 & 48) == 0) {
                                                        i9 |= ((GapComposer) composer3).changed(iIntValue3) ? 32 : 16;
                                                    }
                                                    GapComposer gapComposer4 = (GapComposer) composer3;
                                                    if (!gapComposer4.shouldExecute(i9 & 1, (i9 & 147) != 146)) {
                                                        gapComposer4.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        final VisiblePlaylistItem visiblePlaylistItem2 = (VisiblePlaylistItem) list5.get(iIntValue3);
                                                        gapComposer4.startReplaceGroup(2041268716);
                                                        if (visiblePlaylistItem2.autoPlaylist) {
                                                            gapComposer4.startReplaceGroup(2041307651);
                                                            Playlist playlist8 = visiblePlaylistItem2.playlist;
                                                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChanged10 = gapComposer4.changed(visiblePlaylistItem2) | gapComposer4.changedInstance(navHostController3);
                                                            Object objRememberedValue20 = gapComposer4.rememberedValue();
                                                            if (zChanged10 || objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new Function0() { // from class: com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$5$1$1$6$1$1
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        byte b7 = b6;
                                                                        Unit unit3 = Unit.INSTANCE;
                                                                        NavHostController navHostController4 = navHostController3;
                                                                        VisiblePlaylistItem visiblePlaylistItem22 = visiblePlaylistItem2;
                                                                        switch (b7) {
                                                                            case 0:
                                                                                String str4 = visiblePlaylistItem22.route;
                                                                                if (str4 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str4);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            default:
                                                                                String str5 = visiblePlaylistItem22.route;
                                                                                if (str5 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str5);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        return unit3;
                                                                    }
                                                                };
                                                                gapComposer4.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist8, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 255)), true, null, true, gapComposer4, 24960, 8);
                                                            gapComposer2 = gapComposer4;
                                                            gapComposer2.end(false);
                                                        } else {
                                                            gapComposer2 = gapComposer4;
                                                            gapComposer2.startReplaceGroup(2042027905);
                                                            LibraryKt.LibraryPlaylistGridItem(menuState2, coroutineScope6, visiblePlaylistItem2.playlist, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, companion), gapComposer2, 0);
                                                            gapComposer2.end(false);
                                                        }
                                                        gapComposer2.end(false);
                                                        break;
                                                    }
                                            }
                                            return unit2;
                                        }
                                    }));
                                    break;
                                default:
                                    LazyGridIntervalContent lazyGridIntervalContent = (LazyGridIntervalContent) obj9;
                                    lazyGridIntervalContent.getClass();
                                    lazyGridIntervalContent.item("filter", new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 12), 0, new ComposableLambdaImpl(true, 478552239, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl3, (byte) 19)));
                                    lazyGridIntervalContent.item("header", new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 13), 0, new ComposableLambdaImpl(true, 1909780134, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl2, (byte) 20)));
                                    final List list5 = list3;
                                    if (list5.isEmpty()) {
                                        LazyGridIntervalContent.item$default(lazyGridIntervalContent, null, new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 14), null, new ComposableLambdaImpl(true, 10672074, new QueueKt$$ExternalSyntheticLambda21(mutableState5, (byte) 21)), 5);
                                    }
                                    LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda53 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 15);
                                    LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda54 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 16);
                                    int size3 = list5.size();
                                    ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$13 = new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda53, list5, (byte) 22);
                                    ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$14 = new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda54, list5, (byte) 23);
                                    final byte b4 = 1;
                                    final NavHostController navHostController3 = navHostController;
                                    final MenuState menuState3 = menuState;
                                    final CoroutineScope coroutineScope7 = coroutineScope5;
                                    lazyGridIntervalContent.items(size3, artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$13, null, artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$14, new ComposableLambdaImpl(true, -1117249557, new Function4() { // from class: com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$lambda$20$0$0$$inlined$items$3
                                        @Override // kotlin.jvm.functions.Function4
                                        public final Object invoke(Object obj10, Object obj11, Object obj12, Object obj13) {
                                            int i8;
                                            int i9;
                                            GapComposer gapComposer2;
                                            byte b42 = b4;
                                            Unit unit2 = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                            List list52 = list5;
                                            final NavHostController navHostController32 = navHostController3;
                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                            final byte b5 = 0;
                                            final byte b6 = 1;
                                            switch (b42) {
                                                case 0:
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj10;
                                                    int iIntValue = ((Number) obj11).intValue();
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue2 = ((Number) obj13).intValue();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        i8 = iIntValue2 | (((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2);
                                                    } else {
                                                        i8 = iIntValue2;
                                                    }
                                                    if ((iIntValue2 & 48) == 0) {
                                                        i8 |= ((GapComposer) composer2).changed(iIntValue) ? 32 : 16;
                                                    }
                                                    GapComposer gapComposer3 = (GapComposer) composer2;
                                                    if (!gapComposer3.shouldExecute(i8 & 1, (i8 & 147) != 146)) {
                                                        gapComposer3.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        final VisiblePlaylistItem visiblePlaylistItem = (VisiblePlaylistItem) list52.get(iIntValue);
                                                        gapComposer3.startReplaceGroup(-470926478);
                                                        if (visiblePlaylistItem.autoPlaylist) {
                                                            gapComposer3.startReplaceGroup(-470887543);
                                                            Playlist playlist7 = visiblePlaylistItem.playlist;
                                                            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChanged9 = gapComposer3.changed(visiblePlaylistItem) | gapComposer3.changedInstance(navHostController32);
                                                            Object objRememberedValue19 = gapComposer3.rememberedValue();
                                                            if (zChanged9 || objRememberedValue19 == neverEqualPolicy) {
                                                                objRememberedValue19 = new Function0() { // from class: com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$5$1$1$6$1$1
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        byte b7 = b5;
                                                                        Unit unit3 = Unit.INSTANCE;
                                                                        NavHostController navHostController4 = navHostController32;
                                                                        VisiblePlaylistItem visiblePlaylistItem22 = visiblePlaylistItem;
                                                                        switch (b7) {
                                                                            case 0:
                                                                                String str4 = visiblePlaylistItem22.route;
                                                                                if (str4 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str4);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            default:
                                                                                String str5 = visiblePlaylistItem22.route;
                                                                                if (str5 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str5);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        return unit3;
                                                                    }
                                                                };
                                                                gapComposer3.updateRememberedValue(objRememberedValue19);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist7, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue19, 15)), true, null, null, gapComposer3, 384, 24);
                                                            gapComposer3.end(false);
                                                        } else {
                                                            gapComposer3.startReplaceGroup(-470327776);
                                                            LibraryKt.LibraryPlaylistListItem(menuState3, coroutineScope7, visiblePlaylistItem.playlist, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, companion), gapComposer3, 0);
                                                            gapComposer3.end(false);
                                                        }
                                                        gapComposer3.end(false);
                                                        break;
                                                    }
                                                default:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj10;
                                                    int iIntValue3 = ((Number) obj11).intValue();
                                                    Composer composer3 = (Composer) obj12;
                                                    int iIntValue4 = ((Number) obj13).intValue();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        i9 = iIntValue4 | (((GapComposer) composer3).changed(lazyGridItemScopeImpl) ? 4 : 2);
                                                    } else {
                                                        i9 = iIntValue4;
                                                    }
                                                    if ((iIntValue4 & 48) == 0) {
                                                        i9 |= ((GapComposer) composer3).changed(iIntValue3) ? 32 : 16;
                                                    }
                                                    GapComposer gapComposer4 = (GapComposer) composer3;
                                                    if (!gapComposer4.shouldExecute(i9 & 1, (i9 & 147) != 146)) {
                                                        gapComposer4.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        final VisiblePlaylistItem visiblePlaylistItem2 = (VisiblePlaylistItem) list52.get(iIntValue3);
                                                        gapComposer4.startReplaceGroup(2041268716);
                                                        if (visiblePlaylistItem2.autoPlaylist) {
                                                            gapComposer4.startReplaceGroup(2041307651);
                                                            Playlist playlist8 = visiblePlaylistItem2.playlist;
                                                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChanged10 = gapComposer4.changed(visiblePlaylistItem2) | gapComposer4.changedInstance(navHostController32);
                                                            Object objRememberedValue20 = gapComposer4.rememberedValue();
                                                            if (zChanged10 || objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new Function0() { // from class: com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$5$1$1$6$1$1
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        byte b7 = b6;
                                                                        Unit unit3 = Unit.INSTANCE;
                                                                        NavHostController navHostController4 = navHostController32;
                                                                        VisiblePlaylistItem visiblePlaylistItem22 = visiblePlaylistItem2;
                                                                        switch (b7) {
                                                                            case 0:
                                                                                String str4 = visiblePlaylistItem22.route;
                                                                                if (str4 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str4);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            default:
                                                                                String str5 = visiblePlaylistItem22.route;
                                                                                if (str5 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str5);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        return unit3;
                                                                    }
                                                                };
                                                                gapComposer4.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist8, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 255)), true, null, true, gapComposer4, 24960, 8);
                                                            gapComposer2 = gapComposer4;
                                                            gapComposer2.end(false);
                                                        } else {
                                                            gapComposer2 = gapComposer4;
                                                            gapComposer2.startReplaceGroup(2042027905);
                                                            LibraryKt.LibraryPlaylistGridItem(menuState3, coroutineScope7, visiblePlaylistItem2.playlist, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, companion), gapComposer2, 0);
                                                            gapComposer2.end(false);
                                                        }
                                                        gapComposer2.end(false);
                                                        break;
                                                    }
                                            }
                                            return unit2;
                                        }
                                    }));
                                    break;
                            }
                            return unit;
                        }
                    };
                    gapComposer.updateRememberedValue(function13);
                    objRememberedValue18 = function13;
                }
                IntMath.LazyColumn(null, lazyListState, insetsPaddingValuesAsPaddingValues, null, null, null, false, null, (Function1) objRememberedValue18, gapComposer, 0, 505);
                gapComposer.end(false);
            } else {
                if (iOrdinal != i7) {
                    throw Format$$ExternalSyntheticOutline0.m(gapComposer, 1764031239, false);
                }
                gapComposer.startReplaceGroup(-1147010559);
                SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
                GridCells$Adaptive gridCells$Adaptive = new GridCells$Adaptive(128.0f + (((GridItemSize) ((Enum) libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$4.$state.getValue())) == gridItemSize ? 24.0f : -24.0f) + CropImageView.DEFAULT_ASPECT_RATIO);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = MainActivityKt.LocalPlayerAwareWindowInsets;
                InsetsPaddingValues insetsPaddingValuesAsPaddingValues2 = OffsetKt.asPaddingValues((WindowInsets) gapComposer.consume(staticProvidableCompositionLocal3), gapComposer);
                boolean zChangedInstance2 = gapComposer.changedInstance(list3) | gapComposer.changed(mutableStateCollectAsStateWithLifecycle5) | gapComposer.changedInstance(navHostController) | gapComposer.changed(menuState) | gapComposer.changedInstance(coroutineScope5);
                Object objRememberedValue19 = gapComposer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue19 == obj8) {
                    obj4 = obj8;
                    final byte b2 = 1;
                    mutableState2 = mutableState4;
                    obj3 = new Function1() { // from class: com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj9) {
                            byte b22 = b2;
                            Unit unit = Unit.INSTANCE;
                            MutableState mutableState5 = mutableStateCollectAsStateWithLifecycle5;
                            ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImplRememberComposableLambda;
                            ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl;
                            switch (b22) {
                                case 0:
                                    LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj9;
                                    lazyListIntervalContent.getClass();
                                    lazyListIntervalContent.item("filter", 0, new ComposableLambdaImpl(true, -1565642768, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl3, (byte) 21)));
                                    lazyListIntervalContent.item("header", 0, new ComposableLambdaImpl(true, 1602080089, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl2, (byte) 18)));
                                    final List list4 = list3;
                                    if (list4.isEmpty()) {
                                        LazyListIntervalContent.item$default(lazyListIntervalContent, "empty_placeholder", null, new ComposableLambdaImpl(true, -2124390219, new QueueKt$$ExternalSyntheticLambda21(mutableState5, (byte) 20)), 2);
                                    }
                                    LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda5 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 10);
                                    LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda52 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 11);
                                    int size2 = list4.size();
                                    ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 = new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda5, list4, (byte) 20);
                                    ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$12 = new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda52, list4, (byte) 21);
                                    final byte b3 = 0;
                                    final NavHostController navHostController2 = navHostController;
                                    final MenuState menuState2 = menuState;
                                    final CoroutineScope coroutineScope6 = coroutineScope5;
                                    lazyListIntervalContent.items(size2, artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1, artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$12, new ComposableLambdaImpl(true, 802480018, new Function4() { // from class: com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$lambda$20$0$0$$inlined$items$3
                                        @Override // kotlin.jvm.functions.Function4
                                        public final Object invoke(Object obj10, Object obj11, Object obj12, Object obj13) {
                                            int i8;
                                            int i9;
                                            GapComposer gapComposer2;
                                            byte b42 = b3;
                                            Unit unit2 = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                            List list52 = list4;
                                            final NavHostController navHostController32 = navHostController2;
                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                            final byte b5 = 0;
                                            final byte b6 = 1;
                                            switch (b42) {
                                                case 0:
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj10;
                                                    int iIntValue = ((Number) obj11).intValue();
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue2 = ((Number) obj13).intValue();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        i8 = iIntValue2 | (((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2);
                                                    } else {
                                                        i8 = iIntValue2;
                                                    }
                                                    if ((iIntValue2 & 48) == 0) {
                                                        i8 |= ((GapComposer) composer2).changed(iIntValue) ? 32 : 16;
                                                    }
                                                    GapComposer gapComposer3 = (GapComposer) composer2;
                                                    if (!gapComposer3.shouldExecute(i8 & 1, (i8 & 147) != 146)) {
                                                        gapComposer3.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        final VisiblePlaylistItem visiblePlaylistItem = (VisiblePlaylistItem) list52.get(iIntValue);
                                                        gapComposer3.startReplaceGroup(-470926478);
                                                        if (visiblePlaylistItem.autoPlaylist) {
                                                            gapComposer3.startReplaceGroup(-470887543);
                                                            Playlist playlist7 = visiblePlaylistItem.playlist;
                                                            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChanged9 = gapComposer3.changed(visiblePlaylistItem) | gapComposer3.changedInstance(navHostController32);
                                                            Object objRememberedValue192 = gapComposer3.rememberedValue();
                                                            if (zChanged9 || objRememberedValue192 == neverEqualPolicy) {
                                                                objRememberedValue192 = new Function0() { // from class: com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$5$1$1$6$1$1
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        byte b7 = b5;
                                                                        Unit unit3 = Unit.INSTANCE;
                                                                        NavHostController navHostController4 = navHostController32;
                                                                        VisiblePlaylistItem visiblePlaylistItem22 = visiblePlaylistItem;
                                                                        switch (b7) {
                                                                            case 0:
                                                                                String str4 = visiblePlaylistItem22.route;
                                                                                if (str4 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str4);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            default:
                                                                                String str5 = visiblePlaylistItem22.route;
                                                                                if (str5 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str5);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        return unit3;
                                                                    }
                                                                };
                                                                gapComposer3.updateRememberedValue(objRememberedValue192);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist7, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue192, 15)), true, null, null, gapComposer3, 384, 24);
                                                            gapComposer3.end(false);
                                                        } else {
                                                            gapComposer3.startReplaceGroup(-470327776);
                                                            LibraryKt.LibraryPlaylistListItem(menuState2, coroutineScope6, visiblePlaylistItem.playlist, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, companion), gapComposer3, 0);
                                                            gapComposer3.end(false);
                                                        }
                                                        gapComposer3.end(false);
                                                        break;
                                                    }
                                                default:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj10;
                                                    int iIntValue3 = ((Number) obj11).intValue();
                                                    Composer composer3 = (Composer) obj12;
                                                    int iIntValue4 = ((Number) obj13).intValue();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        i9 = iIntValue4 | (((GapComposer) composer3).changed(lazyGridItemScopeImpl) ? 4 : 2);
                                                    } else {
                                                        i9 = iIntValue4;
                                                    }
                                                    if ((iIntValue4 & 48) == 0) {
                                                        i9 |= ((GapComposer) composer3).changed(iIntValue3) ? 32 : 16;
                                                    }
                                                    GapComposer gapComposer4 = (GapComposer) composer3;
                                                    if (!gapComposer4.shouldExecute(i9 & 1, (i9 & 147) != 146)) {
                                                        gapComposer4.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        final VisiblePlaylistItem visiblePlaylistItem2 = (VisiblePlaylistItem) list52.get(iIntValue3);
                                                        gapComposer4.startReplaceGroup(2041268716);
                                                        if (visiblePlaylistItem2.autoPlaylist) {
                                                            gapComposer4.startReplaceGroup(2041307651);
                                                            Playlist playlist8 = visiblePlaylistItem2.playlist;
                                                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChanged10 = gapComposer4.changed(visiblePlaylistItem2) | gapComposer4.changedInstance(navHostController32);
                                                            Object objRememberedValue20 = gapComposer4.rememberedValue();
                                                            if (zChanged10 || objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new Function0() { // from class: com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$5$1$1$6$1$1
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        byte b7 = b6;
                                                                        Unit unit3 = Unit.INSTANCE;
                                                                        NavHostController navHostController4 = navHostController32;
                                                                        VisiblePlaylistItem visiblePlaylistItem22 = visiblePlaylistItem2;
                                                                        switch (b7) {
                                                                            case 0:
                                                                                String str4 = visiblePlaylistItem22.route;
                                                                                if (str4 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str4);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            default:
                                                                                String str5 = visiblePlaylistItem22.route;
                                                                                if (str5 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str5);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        return unit3;
                                                                    }
                                                                };
                                                                gapComposer4.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist8, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 255)), true, null, true, gapComposer4, 24960, 8);
                                                            gapComposer2 = gapComposer4;
                                                            gapComposer2.end(false);
                                                        } else {
                                                            gapComposer2 = gapComposer4;
                                                            gapComposer2.startReplaceGroup(2042027905);
                                                            LibraryKt.LibraryPlaylistGridItem(menuState2, coroutineScope6, visiblePlaylistItem2.playlist, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, companion), gapComposer2, 0);
                                                            gapComposer2.end(false);
                                                        }
                                                        gapComposer2.end(false);
                                                        break;
                                                    }
                                            }
                                            return unit2;
                                        }
                                    }));
                                    break;
                                default:
                                    LazyGridIntervalContent lazyGridIntervalContent = (LazyGridIntervalContent) obj9;
                                    lazyGridIntervalContent.getClass();
                                    lazyGridIntervalContent.item("filter", new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 12), 0, new ComposableLambdaImpl(true, 478552239, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl3, (byte) 19)));
                                    lazyGridIntervalContent.item("header", new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 13), 0, new ComposableLambdaImpl(true, 1909780134, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl2, (byte) 20)));
                                    final List list5 = list3;
                                    if (list5.isEmpty()) {
                                        LazyGridIntervalContent.item$default(lazyGridIntervalContent, null, new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 14), null, new ComposableLambdaImpl(true, 10672074, new QueueKt$$ExternalSyntheticLambda21(mutableState5, (byte) 21)), 5);
                                    }
                                    LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda53 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 15);
                                    LocalSearchScreenKt$$ExternalSyntheticLambda5 localSearchScreenKt$$ExternalSyntheticLambda54 = new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 16);
                                    int size3 = list5.size();
                                    ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$13 = new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda53, list5, (byte) 22);
                                    ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$14 = new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(localSearchScreenKt$$ExternalSyntheticLambda54, list5, (byte) 23);
                                    final byte b4 = 1;
                                    final NavHostController navHostController3 = navHostController;
                                    final MenuState menuState3 = menuState;
                                    final CoroutineScope coroutineScope7 = coroutineScope5;
                                    lazyGridIntervalContent.items(size3, artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$13, null, artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$14, new ComposableLambdaImpl(true, -1117249557, new Function4() { // from class: com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$lambda$20$0$0$$inlined$items$3
                                        @Override // kotlin.jvm.functions.Function4
                                        public final Object invoke(Object obj10, Object obj11, Object obj12, Object obj13) {
                                            int i8;
                                            int i9;
                                            GapComposer gapComposer2;
                                            byte b42 = b4;
                                            Unit unit2 = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                            List list52 = list5;
                                            final NavHostController navHostController32 = navHostController3;
                                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                            final byte b5 = 0;
                                            final byte b6 = 1;
                                            switch (b42) {
                                                case 0:
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj10;
                                                    int iIntValue = ((Number) obj11).intValue();
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue2 = ((Number) obj13).intValue();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        i8 = iIntValue2 | (((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2);
                                                    } else {
                                                        i8 = iIntValue2;
                                                    }
                                                    if ((iIntValue2 & 48) == 0) {
                                                        i8 |= ((GapComposer) composer2).changed(iIntValue) ? 32 : 16;
                                                    }
                                                    GapComposer gapComposer3 = (GapComposer) composer2;
                                                    if (!gapComposer3.shouldExecute(i8 & 1, (i8 & 147) != 146)) {
                                                        gapComposer3.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        final VisiblePlaylistItem visiblePlaylistItem = (VisiblePlaylistItem) list52.get(iIntValue);
                                                        gapComposer3.startReplaceGroup(-470926478);
                                                        if (visiblePlaylistItem.autoPlaylist) {
                                                            gapComposer3.startReplaceGroup(-470887543);
                                                            Playlist playlist7 = visiblePlaylistItem.playlist;
                                                            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChanged9 = gapComposer3.changed(visiblePlaylistItem) | gapComposer3.changedInstance(navHostController32);
                                                            Object objRememberedValue192 = gapComposer3.rememberedValue();
                                                            if (zChanged9 || objRememberedValue192 == neverEqualPolicy) {
                                                                objRememberedValue192 = new Function0() { // from class: com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$5$1$1$6$1$1
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        byte b7 = b5;
                                                                        Unit unit3 = Unit.INSTANCE;
                                                                        NavHostController navHostController4 = navHostController32;
                                                                        VisiblePlaylistItem visiblePlaylistItem22 = visiblePlaylistItem;
                                                                        switch (b7) {
                                                                            case 0:
                                                                                String str4 = visiblePlaylistItem22.route;
                                                                                if (str4 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str4);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            default:
                                                                                String str5 = visiblePlaylistItem22.route;
                                                                                if (str5 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str5);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        return unit3;
                                                                    }
                                                                };
                                                                gapComposer3.updateRememberedValue(objRememberedValue192);
                                                            }
                                                            MenuKt.PlaylistListItem(playlist7, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, ImageKt.m46clickableoSLSa3U$default(modifierFillMaxWidth, false, null, (Function0) objRememberedValue192, 15)), true, null, null, gapComposer3, 384, 24);
                                                            gapComposer3.end(false);
                                                        } else {
                                                            gapComposer3.startReplaceGroup(-470327776);
                                                            LibraryKt.LibraryPlaylistListItem(menuState3, coroutineScope7, visiblePlaylistItem.playlist, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl, companion), gapComposer3, 0);
                                                            gapComposer3.end(false);
                                                        }
                                                        gapComposer3.end(false);
                                                        break;
                                                    }
                                                default:
                                                    LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj10;
                                                    int iIntValue3 = ((Number) obj11).intValue();
                                                    Composer composer3 = (Composer) obj12;
                                                    int iIntValue4 = ((Number) obj13).intValue();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        i9 = iIntValue4 | (((GapComposer) composer3).changed(lazyGridItemScopeImpl) ? 4 : 2);
                                                    } else {
                                                        i9 = iIntValue4;
                                                    }
                                                    if ((iIntValue4 & 48) == 0) {
                                                        i9 |= ((GapComposer) composer3).changed(iIntValue3) ? 32 : 16;
                                                    }
                                                    GapComposer gapComposer4 = (GapComposer) composer3;
                                                    if (!gapComposer4.shouldExecute(i9 & 1, (i9 & 147) != 146)) {
                                                        gapComposer4.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        final VisiblePlaylistItem visiblePlaylistItem2 = (VisiblePlaylistItem) list52.get(iIntValue3);
                                                        gapComposer4.startReplaceGroup(2041268716);
                                                        if (visiblePlaylistItem2.autoPlaylist) {
                                                            gapComposer4.startReplaceGroup(2041307651);
                                                            Playlist playlist8 = visiblePlaylistItem2.playlist;
                                                            Modifier modifierFillMaxWidth2 = SizeKt.fillMaxWidth(companion, 1.0f);
                                                            boolean zChanged10 = gapComposer4.changed(visiblePlaylistItem2) | gapComposer4.changedInstance(navHostController32);
                                                            Object objRememberedValue20 = gapComposer4.rememberedValue();
                                                            if (zChanged10 || objRememberedValue20 == neverEqualPolicy) {
                                                                objRememberedValue20 = new Function0() { // from class: com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$5$1$1$6$1$1
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        byte b7 = b6;
                                                                        Unit unit3 = Unit.INSTANCE;
                                                                        NavHostController navHostController4 = navHostController32;
                                                                        VisiblePlaylistItem visiblePlaylistItem22 = visiblePlaylistItem2;
                                                                        switch (b7) {
                                                                            case 0:
                                                                                String str4 = visiblePlaylistItem22.route;
                                                                                if (str4 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str4);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            default:
                                                                                String str5 = visiblePlaylistItem22.route;
                                                                                if (str5 != null) {
                                                                                    NavHostController.navigate$default(navHostController4, str5);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        return unit3;
                                                                    }
                                                                };
                                                                gapComposer4.updateRememberedValue(objRememberedValue20);
                                                            }
                                                            MenuKt.PlaylistGridItem(playlist8, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth2, false, null, (Function0) objRememberedValue20, 255)), true, null, true, gapComposer4, 24960, 8);
                                                            gapComposer2 = gapComposer4;
                                                            gapComposer2.end(false);
                                                        } else {
                                                            gapComposer2 = gapComposer4;
                                                            gapComposer2.startReplaceGroup(2042027905);
                                                            LibraryKt.LibraryPlaylistGridItem(menuState3, coroutineScope7, visiblePlaylistItem2.playlist, LazyGridItemScopeImpl.animateItem$default(lazyGridItemScopeImpl, companion), gapComposer2, 0);
                                                            gapComposer2.end(false);
                                                        }
                                                        gapComposer2.end(false);
                                                        break;
                                                    }
                                            }
                                            return unit2;
                                        }
                                    }));
                                    break;
                            }
                            return unit;
                        }
                    };
                    gapComposer.updateRememberedValue(obj3);
                } else {
                    mutableState2 = mutableState4;
                    obj3 = objRememberedValue19;
                    obj4 = obj8;
                }
                mutableState = mutableState2;
                GapComposer gapComposer2 = gapComposer;
                libraryPlaylistsViewModel = libraryPlaylistsViewModel3;
                obj2 = obj4;
                LifecyclesKt.LazyVerticalGrid(gridCells$Adaptive, null, lazyGridState, insetsPaddingValuesAsPaddingValues2, null, null, null, false, null, null, (Function1) obj3, gapComposer2, 0, 2034);
                gapComposer = gapComposer2;
                gapComposer.end(false);
                staticProvidableCompositionLocal = staticProvidableCompositionLocal3;
            }
            MutableState mutableState5 = mutableState;
            boolean zChanged9 = gapComposer.changed(mutableState5);
            Object objRememberedValue20 = gapComposer.rememberedValue();
            if (zChanged9 || objRememberedValue20 == obj2) {
                z8 = true;
                objRememberedValue20 = new LibrarySongsScreenKt$$ExternalSyntheticLambda17(mutableState5, (byte) 1);
                gapComposer.updateRememberedValue(objRememberedValue20);
            } else {
                z8 = true;
            }
            CardKt.m259FloatingActionButtonXz6DiA((Function0) objRememberedValue20, OffsetKt.m135padding3ABfNKs(OffsetKt.windowInsetsPadding(BoxScopeInstance.INSTANCE.align(Modifier.Companion.$$INSTANCE, Alignment.Companion.BottomEnd), new LimitInsets((WindowInsets) gapComposer.consume(staticProvidableCompositionLocal), 47)), 16.0f), null, 0L, 0L, null, lambda$321452699, gapComposer, 12582912, 124);
            gapComposer.end(z8);
            z2 = z9;
        } else {
            gapComposer.skipToGroupEnd();
            z2 = z;
        }
        LibraryPlaylistsViewModel libraryPlaylistsViewModel4 = libraryPlaylistsViewModel;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ButtonKt$$ExternalSyntheticLambda6(navHostController, composableLambdaImpl, libraryViewType, function1, libraryPlaylistsViewModel4, z2, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0407  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LibraryPodcastsScreen(final NavHostController navHostController, final Function0 function0, LibraryPodcastsViewModel libraryPodcastsViewModel, Composer composer, final int i) {
        final LibraryPodcastsViewModel libraryPodcastsViewModel2;
        LibraryPodcastsViewModel libraryPodcastsViewModel3;
        MenuState menuState;
        MusicDatabase musicDatabase;
        String str;
        PlayerConnection playerConnection;
        ReadonlyStateFlow stateFlow;
        MutableState mutableStateCollectAsStateWithLifecycle;
        LazyListState lazyListState;
        Object obj;
        MutableState mutableState;
        LibraryPodcastsViewModel libraryPodcastsViewModel4;
        PullToRefreshStateImpl pullToRefreshStateImpl;
        ProvidableCompositionLocal providableCompositionLocal;
        Object obj2;
        Object obj3;
        PlayerConnection playerConnection2;
        boolean zChangedInstance;
        Object objRememberedValue;
        SavedStateHandle savedStateHandle;
        navHostController.getClass();
        function0.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(2143611688);
        int i2 = i | (gapComposer.changedInstance(navHostController) ? 4 : 2) | (gapComposer.changedInstance(function0) ? 32 : 16) | 128;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) gapComposer.consume(LocalViewModelStoreOwner.LocalViewModelStoreOwner);
                if (viewModelStoreOwner == null) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                libraryPodcastsViewModel3 = (LibraryPodcastsViewModel) UtilsKt.viewModel(Reflection.getOrCreateKotlinClass(LibraryPodcastsViewModel.class), viewModelStoreOwner, MathKt.rememberHiltViewModelFactory(ViewModelKt.getViewModelProviderFactory(viewModelStoreOwner), gapComposer), ViewModelKt.getViewModelCreationExtras(viewModelStoreOwner), gapComposer);
            } else {
                gapComposer.skipToGroupEnd();
                libraryPodcastsViewModel3 = libraryPodcastsViewModel;
            }
            gapComposer.endDefaults();
            String strStringResource = MathKt.stringResource(R.string.downloaded_episodes, gapComposer);
            MusicDatabase musicDatabase2 = (MusicDatabase) gapComposer.consume(MainActivityKt.LocalDatabase);
            MenuState menuState2 = (MenuState) gapComposer.consume(BottomSheetMenuKt.LocalMenuState);
            PlayerConnection playerConnection3 = (PlayerConnection) gapComposer.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection3 == null) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final LibraryPodcastsViewModel libraryPodcastsViewModel5 = libraryPodcastsViewModel3;
                    final byte b = 0;
                    recomposeScopeImplEndRestartGroup.block = new Function2(navHostController, function0, libraryPodcastsViewModel5, i, b) { // from class: com.metrolist.music.ui.screens.library.LibraryPodcastsScreenKt$$ExternalSyntheticLambda0
                        public final /* synthetic */ byte $r8$classId;
                        public final /* synthetic */ NavHostController f$0;
                        public final /* synthetic */ Function0 f$1;
                        public final /* synthetic */ LibraryPodcastsViewModel f$2;

                        {
                            this.$r8$classId = b;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            byte b2 = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            LibraryPodcastsViewModel libraryPodcastsViewModel6 = this.f$2;
                            Function0 function02 = this.f$1;
                            NavHostController navHostController2 = this.f$0;
                            Composer composer2 = (Composer) obj4;
                            ((Integer) obj5).getClass();
                            switch (b2) {
                                case 0:
                                    LibraryScreenKt.LibraryPodcastsScreen(navHostController2, function02, libraryPodcastsViewModel6, composer2, Stack.updateChangedFlags(1));
                                    break;
                                default:
                                    LibraryScreenKt.LibraryPodcastsScreen(navHostController2, function02, libraryPodcastsViewModel6, composer2, Stack.updateChangedFlags(1));
                                    break;
                            }
                            return unit;
                        }
                    };
                    return;
                }
                return;
            }
            LibraryPodcastsViewModel libraryPodcastsViewModel6 = libraryPodcastsViewModel3;
            MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle(playerConnection3.isEffectivelyPlaying, gapComposer);
            MutableState mutableStateCollectAsStateWithLifecycle3 = FileSystemsKt.collectAsStateWithLifecycle(playerConnection3.mediaMetadata, gapComposer);
            Preferences$Key preferences$Key = PreferenceKeysKt.PodcastFilterKey;
            ProvidableCompositionLocal providableCompositionLocal2 = AndroidCompositionLocals_androidKt.LocalContext;
            Context context = (Context) gapComposer.consume(providableCompositionLocal2);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            Object obj4 = Composer.Companion.Empty;
            if (objRememberedValue2 == obj4) {
                objRememberedValue2 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue2;
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (objRememberedValue3 == obj4) {
                musicDatabase = musicDatabase2;
                menuState = menuState2;
                objRememberedValue3 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context).getData(), preferences$Key, (byte) 12));
                gapComposer.updateRememberedValue(objRememberedValue3);
            } else {
                menuState = menuState2;
                musicDatabase = musicDatabase2;
            }
            MutableState mutableStateCollectAsStateWithLifecycle4 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue3, PodcastFilter.EPISODES, gapComposer, 48);
            Object objRememberedValue4 = gapComposer.rememberedValue();
            if (objRememberedValue4 == obj4) {
                objRememberedValue4 = new LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$2(mutableStateCollectAsStateWithLifecycle4, coroutineScope, context, preferences$Key);
                gapComposer.updateRememberedValue(objRememberedValue4);
            }
            LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$2 libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$2 = (LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$2) objRememberedValue4;
            Preferences$Key preferences$Key2 = PreferenceKeysKt.SongSortTypeKey;
            Context context2 = (Context) gapComposer.consume(providableCompositionLocal2);
            Object objRememberedValue5 = gapComposer.rememberedValue();
            if (objRememberedValue5 == obj4) {
                objRememberedValue5 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue5);
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue5;
            Object objRememberedValue6 = gapComposer.rememberedValue();
            if (objRememberedValue6 == obj4) {
                objRememberedValue6 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context2).getData(), preferences$Key2, (byte) 13));
                gapComposer.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableStateCollectAsStateWithLifecycle5 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue6, SongSortType.CREATE_DATE, gapComposer, 48);
            Object objRememberedValue7 = gapComposer.rememberedValue();
            if (objRememberedValue7 == obj4) {
                objRememberedValue7 = new LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$4(mutableStateCollectAsStateWithLifecycle5, coroutineScope2, context2, preferences$Key2);
                gapComposer.updateRememberedValue(objRememberedValue7);
            }
            LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$4 libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$4 = (LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$4) objRememberedValue7;
            SongSortType songSortType = (SongSortType) libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$4.component1();
            HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2 anonymousClass2 = new HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2(libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$4, (byte) 21);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.SongSortDescendingKey, Boolean.TRUE, gapComposer, 48);
            boolean zBooleanValue = ((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue()).booleanValue();
            MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda0 = new MimesKt$$ExternalSyntheticLambda0((byte) 18, dataStoreKt$rememberPreference$1$1RememberPreference);
            MutableState mutableStateCollectAsStateWithLifecycle6 = FileSystemsKt.collectAsStateWithLifecycle(libraryPodcastsViewModel6.subscribedChannels, gapComposer);
            MutableState mutableStateCollectAsStateWithLifecycle7 = FileSystemsKt.collectAsStateWithLifecycle(libraryPodcastsViewModel6.downloadedEpisodes, gapComposer);
            MutableState mutableStateCollectAsStateWithLifecycle8 = FileSystemsKt.collectAsStateWithLifecycle(libraryPodcastsViewModel6.savedEpisodes, gapComposer);
            MutableState mutableStateCollectAsStateWithLifecycle9 = FileSystemsKt.collectAsStateWithLifecycle(libraryPodcastsViewModel6.sePlaylist, gapComposer);
            MutableState mutableStateCollectAsStateWithLifecycle10 = FileSystemsKt.collectAsStateWithLifecycle(libraryPodcastsViewModel6.podcastChannels, gapComposer);
            MutableState mutableStateCollectAsStateWithLifecycle11 = FileSystemsKt.collectAsStateWithLifecycle(libraryPodcastsViewModel6.rdpnPlaylist, gapComposer);
            Object obj5 = (LifecycleOwner) gapComposer.consume(LocalLifecycleOwnerKt.LocalLifecycleOwner);
            boolean zChangedInstance2 = gapComposer.changedInstance(libraryPodcastsViewModel6) | gapComposer.changedInstance(obj5);
            Object objRememberedValue8 = gapComposer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue8 == obj4) {
                str = strStringResource;
                objRememberedValue8 = new SongMenuKt$$ExternalSyntheticLambda4(obj5, (Object) libraryPodcastsViewModel6, (byte) 17);
                gapComposer.updateRememberedValue(objRememberedValue8);
            } else {
                str = strStringResource;
            }
            Stack.DisposableEffect(obj5, (Function1) objRememberedValue8, gapComposer);
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(gapComposer);
            MutableState mutableStateCurrentBackStackEntryAsState = IntMath.currentBackStackEntryAsState(navHostController, gapComposer);
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) mutableStateCurrentBackStackEntryAsState.getValue();
            Continuation continuation = null;
            if (navBackStackEntry == null || (savedStateHandle = navBackStackEntry.getSavedStateHandle()) == null) {
                playerConnection = playerConnection3;
                stateFlow = null;
            } else {
                playerConnection = playerConnection3;
                stateFlow = savedStateHandle.getStateFlow(Boolean.FALSE, "scrollToTop");
            }
            if (stateFlow == null) {
                gapComposer.startReplaceGroup(-1530817124);
                gapComposer.end(false);
                mutableStateCollectAsStateWithLifecycle = null;
            } else {
                gapComposer.startReplaceGroup(-1573401851);
                mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(stateFlow, gapComposer);
                gapComposer.end(false);
            }
            Boolean bool = mutableStateCollectAsStateWithLifecycle != null ? (Boolean) mutableStateCollectAsStateWithLifecycle.getValue() : null;
            boolean zChanged = gapComposer.changed(mutableStateCollectAsStateWithLifecycle) | gapComposer.changed(lazyListStateRememberLazyListState) | gapComposer.changed(mutableStateCurrentBackStackEntryAsState);
            MutableState mutableState2 = mutableStateCollectAsStateWithLifecycle;
            Object objRememberedValue9 = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue9 == obj4) {
                lazyListState = lazyListStateRememberLazyListState;
                objRememberedValue9 = new HomeScreenKt$HomeScreen$3$1(mutableState2, lazyListState, mutableStateCurrentBackStackEntryAsState, continuation, (byte) 2);
                gapComposer.updateRememberedValue(objRememberedValue9);
            } else {
                lazyListState = lazyListStateRememberLazyListState;
            }
            Stack.LaunchedEffect(gapComposer, bool, (Function2) objRememberedValue9);
            Object objRememberedValue10 = gapComposer.rememberedValue();
            if (objRememberedValue10 == obj4) {
                objRememberedValue10 = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer.updateRememberedValue(objRememberedValue10);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue10;
            Object objRememberedValue11 = gapComposer.rememberedValue();
            if (objRememberedValue11 == obj4) {
                objRememberedValue11 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue11);
            }
            Object obj6 = (CoroutineScope) objRememberedValue11;
            PullToRefreshStateImpl pullToRefreshStateImplRememberPullToRefreshState = coil3.size.SizeKt.rememberPullToRefreshState(gapComposer);
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            boolean zBooleanValue2 = ((Boolean) mutableState3.getValue()).booleanValue();
            boolean zChangedInstance3 = gapComposer.changedInstance(obj6) | gapComposer.changedInstance(libraryPodcastsViewModel6);
            Object objRememberedValue12 = gapComposer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue12 == obj4) {
                obj = obj4;
                objRememberedValue12 = new QueueKt$$ExternalSyntheticLambda24(obj6, (Object) mutableState3, (Object) libraryPodcastsViewModel6, (byte) 7);
                gapComposer.updateRememberedValue(objRememberedValue12);
            } else {
                obj = obj4;
            }
            Modifier modifierThen = fillElement.then(new PullToRefreshElement(zBooleanValue2, (Function0) objRememberedValue12, true, pullToRefreshStateImplRememberPullToRefreshState, PullToRefreshDefaults.PositionalThreshold));
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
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
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(1062067206, new EqScreenKt$$ExternalSyntheticLambda35(function0, libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$2, (byte) 3), gapComposer);
            int iOrdinal = ((PodcastFilter) libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$2.getValue()).ordinal();
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (iOrdinal == 0) {
                mutableState = mutableState3;
                libraryPodcastsViewModel4 = libraryPodcastsViewModel6;
                pullToRefreshStateImpl = pullToRefreshStateImplRememberPullToRefreshState;
                MenuState menuState3 = menuState;
                Object obj7 = obj;
                gapComposer.startReplaceGroup(127396673);
                ProvidableCompositionLocal providableCompositionLocal3 = MainActivityKt.LocalPlayerAwareWindowInsets;
                InsetsPaddingValues insetsPaddingValuesAsPaddingValues = OffsetKt.asPaddingValues((WindowInsets) gapComposer.consume(providableCompositionLocal3), gapComposer);
                boolean zChanged2 = gapComposer.changed(mutableStateCollectAsStateWithLifecycle11) | gapComposer.changedInstance(navHostController) | gapComposer.changed(mutableStateCollectAsStateWithLifecycle9) | gapComposer.changed(mutableStateCollectAsStateWithLifecycle8) | gapComposer.changed(mutableStateCollectAsStateWithLifecycle6) | gapComposer.changed(menuState3);
                MusicDatabase musicDatabase3 = musicDatabase;
                boolean zChangedInstance4 = zChanged2 | gapComposer.changedInstance(musicDatabase3);
                Object objRememberedValue13 = gapComposer.rememberedValue();
                if (zChangedInstance4 || objRememberedValue13 == obj7) {
                    Object newReleaseScreenKt$$ExternalSyntheticLambda1 = new NewReleaseScreenKt$$ExternalSyntheticLambda1(composableLambdaImplRememberComposableLambda, navHostController, mutableStateCollectAsStateWithLifecycle11, mutableStateCollectAsStateWithLifecycle9, mutableStateCollectAsStateWithLifecycle8, mutableStateCollectAsStateWithLifecycle6, menuState3, musicDatabase3);
                    gapComposer.updateRememberedValue(newReleaseScreenKt$$ExternalSyntheticLambda1);
                    objRememberedValue13 = newReleaseScreenKt$$ExternalSyntheticLambda1;
                }
                providableCompositionLocal = providableCompositionLocal3;
                IntMath.LazyColumn(null, lazyListState, insetsPaddingValuesAsPaddingValues, null, null, null, false, null, (Function1) objRememberedValue13, gapComposer, 0, 505);
                gapComposer.end(false);
            } else if (iOrdinal == 1) {
                mutableState = mutableState3;
                libraryPodcastsViewModel4 = libraryPodcastsViewModel6;
                pullToRefreshStateImpl = pullToRefreshStateImplRememberPullToRefreshState;
                Object obj8 = obj;
                LazyListState lazyListState2 = lazyListState;
                gapComposer.startReplaceGroup(130526960);
                ProvidableCompositionLocal providableCompositionLocal4 = MainActivityKt.LocalPlayerAwareWindowInsets;
                InsetsPaddingValues insetsPaddingValuesAsPaddingValues2 = OffsetKt.asPaddingValues((WindowInsets) gapComposer.consume(providableCompositionLocal4), gapComposer);
                boolean zChanged3 = gapComposer.changed(mutableStateCollectAsStateWithLifecycle10) | gapComposer.changedInstance(navHostController);
                Object objRememberedValue14 = gapComposer.rememberedValue();
                if (zChanged3 || objRememberedValue14 == obj8) {
                    objRememberedValue14 = new MainActivity$$ExternalSyntheticLambda21(composableLambdaImplRememberComposableLambda, mutableStateCollectAsStateWithLifecycle10, navHostController);
                    gapComposer.updateRememberedValue(objRememberedValue14);
                }
                providableCompositionLocal = providableCompositionLocal4;
                IntMath.LazyColumn(null, lazyListState2, insetsPaddingValuesAsPaddingValues2, null, null, null, false, null, (Function1) objRememberedValue14, gapComposer, 0, 505);
                gapComposer.end(false);
            } else {
                if (iOrdinal != 2) {
                    throw Format$$ExternalSyntheticOutline0.m(gapComposer, -1104263256, false);
                }
                gapComposer.startReplaceGroup(133765003);
                ProvidableCompositionLocal providableCompositionLocal5 = MainActivityKt.LocalPlayerAwareWindowInsets;
                InsetsPaddingValues insetsPaddingValuesAsPaddingValues3 = OffsetKt.asPaddingValues((WindowInsets) gapComposer.consume(providableCompositionLocal5), gapComposer);
                boolean zChanged4 = gapComposer.changed(songSortType.ordinal()) | gapComposer.changed(zBooleanValue) | gapComposer.changed(anonymousClass2) | gapComposer.changed(mimesKt$$ExternalSyntheticLambda0) | gapComposer.changed(mutableStateCollectAsStateWithLifecycle7) | gapComposer.changed(mutableStateCollectAsStateWithLifecycle3) | gapComposer.changed(mutableStateCollectAsStateWithLifecycle2) | gapComposer.changedInstance(playerConnection) | gapComposer.changed(str) | gapComposer.changed(menuState);
                Object objRememberedValue15 = gapComposer.rememberedValue();
                if (zChanged4) {
                    obj2 = obj;
                } else {
                    obj2 = obj;
                    if (objRememberedValue15 != obj2) {
                        obj3 = str;
                    }
                    Object obj9 = obj2;
                    playerConnection2 = playerConnection;
                    mutableState = mutableState3;
                    pullToRefreshStateImpl = pullToRefreshStateImplRememberPullToRefreshState;
                    LazyListState lazyListState3 = lazyListState;
                    libraryPodcastsViewModel4 = libraryPodcastsViewModel6;
                    IntMath.LazyColumn(null, lazyListState3, insetsPaddingValuesAsPaddingValues3, null, null, null, false, null, (Function1) objRememberedValue15, gapComposer, 0, 505);
                    boolean z = !((List) mutableStateCollectAsStateWithLifecycle7.getValue()).isEmpty();
                    zChangedInstance = gapComposer.changedInstance(playerConnection2) | gapComposer.changed(obj3) | gapComposer.changed(mutableStateCollectAsStateWithLifecycle7);
                    objRememberedValue = gapComposer.rememberedValue();
                    if (!zChangedInstance || objRememberedValue == obj9) {
                        objRememberedValue = new QueueKt$$ExternalSyntheticLambda24(playerConnection2, obj3, (Object) mutableStateCollectAsStateWithLifecycle7, (byte) 8);
                        gapComposer.updateRememberedValue(objRememberedValue);
                    }
                    MenuKt.HideOnScrollFAB(boxScopeInstance, z, lazyListState3, R.drawable.shuffle, (Function0) objRememberedValue, null, gapComposer, 6, 16);
                    boxScopeInstance = boxScopeInstance;
                    gapComposer.end(false);
                    providableCompositionLocal = providableCompositionLocal5;
                }
                PlayerConnection playerConnection4 = playerConnection;
                Object artistSongsScreenKt$$ExternalSyntheticLambda1 = new ArtistSongsScreenKt$$ExternalSyntheticLambda1(composableLambdaImplRememberComposableLambda, songSortType, zBooleanValue, anonymousClass2, mimesKt$$ExternalSyntheticLambda0, mutableStateCollectAsStateWithLifecycle7, mutableStateCollectAsStateWithLifecycle3, playerConnection4, str, mutableStateCollectAsStateWithLifecycle2, menuState);
                playerConnection = playerConnection4;
                obj3 = str;
                gapComposer.updateRememberedValue(artistSongsScreenKt$$ExternalSyntheticLambda1);
                objRememberedValue15 = artistSongsScreenKt$$ExternalSyntheticLambda1;
                Object obj92 = obj2;
                playerConnection2 = playerConnection;
                mutableState = mutableState3;
                pullToRefreshStateImpl = pullToRefreshStateImplRememberPullToRefreshState;
                LazyListState lazyListState32 = lazyListState;
                libraryPodcastsViewModel4 = libraryPodcastsViewModel6;
                IntMath.LazyColumn(null, lazyListState32, insetsPaddingValuesAsPaddingValues3, null, null, null, false, null, (Function1) objRememberedValue15, gapComposer, 0, 505);
                boolean z2 = !((List) mutableStateCollectAsStateWithLifecycle7.getValue()).isEmpty();
                zChangedInstance = gapComposer.changedInstance(playerConnection2) | gapComposer.changed(obj3) | gapComposer.changed(mutableStateCollectAsStateWithLifecycle7);
                objRememberedValue = gapComposer.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue = new QueueKt$$ExternalSyntheticLambda24(playerConnection2, obj3, (Object) mutableStateCollectAsStateWithLifecycle7, (byte) 8);
                    gapComposer.updateRememberedValue(objRememberedValue);
                    MenuKt.HideOnScrollFAB(boxScopeInstance, z2, lazyListState32, R.drawable.shuffle, (Function0) objRememberedValue, null, gapComposer, 6, 16);
                    boxScopeInstance = boxScopeInstance;
                    gapComposer.end(false);
                    providableCompositionLocal = providableCompositionLocal5;
                }
            }
            PullToRefreshDefaults.INSTANCE.m378Indicator2poqoh4(pullToRefreshStateImpl, ((Boolean) mutableState.getValue()).booleanValue(), OffsetKt.padding(boxScopeInstance.align(Modifier.Companion.$$INSTANCE, Alignment.Companion.TopCenter), OffsetKt.asPaddingValues((WindowInsets) gapComposer.consume(providableCompositionLocal), gapComposer)), 0L, 0L, CropImageView.DEFAULT_ASPECT_RATIO, gapComposer, 1572864);
            gapComposer.end(true);
            libraryPodcastsViewModel2 = libraryPodcastsViewModel4;
        } else {
            gapComposer.skipToGroupEnd();
            libraryPodcastsViewModel2 = libraryPodcastsViewModel;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            final byte b2 = 1;
            recomposeScopeImplEndRestartGroup2.block = new Function2(navHostController, function0, libraryPodcastsViewModel2, i, b2) { // from class: com.metrolist.music.ui.screens.library.LibraryPodcastsScreenKt$$ExternalSyntheticLambda0
                public final /* synthetic */ byte $r8$classId;
                public final /* synthetic */ NavHostController f$0;
                public final /* synthetic */ Function0 f$1;
                public final /* synthetic */ LibraryPodcastsViewModel f$2;

                {
                    this.$r8$classId = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj42, Object obj52) {
                    byte b22 = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    LibraryPodcastsViewModel libraryPodcastsViewModel62 = this.f$2;
                    Function0 function02 = this.f$1;
                    NavHostController navHostController2 = this.f$0;
                    Composer composer2 = (Composer) obj42;
                    ((Integer) obj52).getClass();
                    switch (b22) {
                        case 0:
                            LibraryScreenKt.LibraryPodcastsScreen(navHostController2, function02, libraryPodcastsViewModel62, composer2, Stack.updateChangedFlags(1));
                            break;
                        default:
                            LibraryScreenKt.LibraryPodcastsScreen(navHostController2, function02, libraryPodcastsViewModel62, composer2, Stack.updateChangedFlags(1));
                            break;
                    }
                    return unit;
                }
            };
        }
    }

    public static final void LibraryScreen(int i, Composer composer) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-418049397);
        final byte b = 1;
        final byte b2 = 0;
        if (gapComposer.shouldExecute(i & 1, i != 0)) {
            NavHostController navHostController = (NavHostController) gapComposer.consume(MainActivityKt.LocalNavController);
            Preferences$Key preferences$Key = PreferenceKeysKt.ChipSortTypeKey;
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = AndroidCompositionLocals_androidKt.LocalContext;
            Context context = (Context) gapComposer.consume(staticProvidableCompositionLocal);
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context).getData(), preferences$Key, (byte) 14));
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue2, LibraryFilter.LIBRARY, gapComposer, 48);
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = new LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2(mutableStateCollectAsStateWithLifecycle, coroutineScope, context, preferences$Key);
                gapComposer.updateRememberedValue(objRememberedValue3);
            }
            final LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2 libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2 = (LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2) objRememberedValue3;
            Preferences$Key preferences$Key2 = PreferenceKeysKt.AlbumViewTypeKey;
            Context context2 = (Context) gapComposer.consume(staticProvidableCompositionLocal);
            Object objRememberedValue4 = gapComposer.rememberedValue();
            if (objRememberedValue4 == neverEqualPolicy) {
                objRememberedValue4 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue4);
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue4;
            Object objRememberedValue5 = gapComposer.rememberedValue();
            if (objRememberedValue5 == neverEqualPolicy) {
                objRememberedValue5 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context2).getData(), preferences$Key2, (byte) 15));
                gapComposer.updateRememberedValue(objRememberedValue5);
            }
            LibraryViewType libraryViewType = LibraryViewType.GRID;
            MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue5, libraryViewType, gapComposer, 48);
            Object objRememberedValue6 = gapComposer.rememberedValue();
            if (objRememberedValue6 == neverEqualPolicy) {
                objRememberedValue6 = new LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$4(mutableStateCollectAsStateWithLifecycle2, coroutineScope2, context2, preferences$Key2);
                gapComposer.updateRememberedValue(objRememberedValue6);
            }
            LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$4 libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$4 = (LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$4) objRememberedValue6;
            Preferences$Key preferences$Key3 = PreferenceKeysKt.PlaylistViewTypeKey;
            Context context3 = (Context) gapComposer.consume(staticProvidableCompositionLocal);
            Object objRememberedValue7 = gapComposer.rememberedValue();
            if (objRememberedValue7 == neverEqualPolicy) {
                objRememberedValue7 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue7);
            }
            CoroutineScope coroutineScope3 = (CoroutineScope) objRememberedValue7;
            Object objRememberedValue8 = gapComposer.rememberedValue();
            if (objRememberedValue8 == neverEqualPolicy) {
                objRememberedValue8 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context3).getData(), preferences$Key3, (byte) 16));
                gapComposer.updateRememberedValue(objRememberedValue8);
            }
            MutableState mutableStateCollectAsStateWithLifecycle3 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue8, libraryViewType, gapComposer, 48);
            Object objRememberedValue9 = gapComposer.rememberedValue();
            if (objRememberedValue9 == neverEqualPolicy) {
                objRememberedValue9 = new LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$6(mutableStateCollectAsStateWithLifecycle3, coroutineScope3, context3, preferences$Key3);
                gapComposer.updateRememberedValue(objRememberedValue9);
            }
            LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$6 libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$6 = (LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$6) objRememberedValue9;
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-917634110, new QueueKt$$ExternalSyntheticLambda39(libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2, (byte) 10), gapComposer);
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, fillElement);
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
            int iOrdinal = ((LibraryFilter) libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2.getValue()).ordinal();
            if (iOrdinal != 0) {
                final byte b3 = 2;
                if (iOrdinal == 1) {
                    gapComposer.startReplaceGroup(-276024353);
                    boolean zChanged = gapComposer.changed(libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2);
                    Object objRememberedValue10 = gapComposer.rememberedValue();
                    if (zChanged || objRememberedValue10 == neverEqualPolicy) {
                        objRememberedValue10 = new Function0() { // from class: com.metrolist.music.ui.screens.library.LibraryScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                Unit unit = Unit.INSTANCE;
                                LibraryFilter libraryFilter = LibraryFilter.LIBRARY;
                                LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2 libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2;
                                switch (b4) {
                                    case 0:
                                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                        break;
                                    case 1:
                                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                        break;
                                    case 2:
                                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                        break;
                                    default:
                                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                        break;
                                }
                                return unit;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue10);
                    }
                    LibraryArtistsScreen(navHostController, (Function0) objRememberedValue10, null, gapComposer, 0);
                    gapComposer.end(false);
                } else if (iOrdinal != 2) {
                    final byte b4 = 3;
                    if (iOrdinal == 3) {
                        gapComposer.startReplaceGroup(-276043117);
                        LibraryViewType libraryViewType2 = (LibraryViewType) libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$6.getValue();
                        boolean zChanged2 = gapComposer.changed(libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$6);
                        Object objRememberedValue11 = gapComposer.rememberedValue();
                        if (zChanged2 || objRememberedValue11 == neverEqualPolicy) {
                            objRememberedValue11 = new MimesKt$$ExternalSyntheticLambda0((byte) 12, libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$6);
                            gapComposer.updateRememberedValue(objRememberedValue11);
                        }
                        LibraryPlaylistsScreen(navHostController, composableLambdaImplRememberComposableLambda, libraryViewType2, (Function1) objRememberedValue11, null, false, gapComposer, 48);
                        gapComposer = gapComposer;
                        gapComposer.end(false);
                    } else if (iOrdinal == 4) {
                        gapComposer.startReplaceGroup(-276019200);
                        boolean zChanged3 = gapComposer.changed(libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2);
                        Object objRememberedValue12 = gapComposer.rememberedValue();
                        if (zChanged3 || objRememberedValue12 == neverEqualPolicy) {
                            objRememberedValue12 = new Function0() { // from class: com.metrolist.music.ui.screens.library.LibraryScreenKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b42 = b4;
                                    Unit unit = Unit.INSTANCE;
                                    LibraryFilter libraryFilter = LibraryFilter.LIBRARY;
                                    LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2 libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2;
                                    switch (b42) {
                                        case 0:
                                            libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                            break;
                                        case 1:
                                            libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                            break;
                                        case 2:
                                            libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                            break;
                                        default:
                                            libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                            break;
                                    }
                                    return unit;
                                }
                            };
                            gapComposer.updateRememberedValue(objRememberedValue12);
                        }
                        LibraryPodcastsScreen(navHostController, (Function0) objRememberedValue12, null, gapComposer, 0);
                        gapComposer.end(false);
                    } else {
                        if (iOrdinal != 5) {
                            throw Format$$ExternalSyntheticOutline0.m(gapComposer, -276052608, false);
                        }
                        gapComposer.startReplaceGroup(-276051765);
                        LibraryViewType libraryViewType3 = (LibraryViewType) libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$4.getValue();
                        boolean zChanged4 = gapComposer.changed(libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$4);
                        Object objRememberedValue13 = gapComposer.rememberedValue();
                        if (zChanged4 || objRememberedValue13 == neverEqualPolicy) {
                            objRememberedValue13 = new MimesKt$$ExternalSyntheticLambda0((byte) 11, libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$4);
                            gapComposer.updateRememberedValue(objRememberedValue13);
                        }
                        LibraryMixScreen(navHostController, composableLambdaImplRememberComposableLambda, libraryViewType3, (Function1) objRememberedValue13, null, gapComposer, 48);
                        gapComposer.end(false);
                    }
                } else {
                    gapComposer.startReplaceGroup(-276029442);
                    boolean zChanged5 = gapComposer.changed(libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2);
                    Object objRememberedValue14 = gapComposer.rememberedValue();
                    if (zChanged5 || objRememberedValue14 == neverEqualPolicy) {
                        objRememberedValue14 = new Function0() { // from class: com.metrolist.music.ui.screens.library.LibraryScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b42 = b;
                                Unit unit = Unit.INSTANCE;
                                LibraryFilter libraryFilter = LibraryFilter.LIBRARY;
                                LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2 libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2;
                                switch (b42) {
                                    case 0:
                                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                        break;
                                    case 1:
                                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                        break;
                                    case 2:
                                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                        break;
                                    default:
                                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                        break;
                                }
                                return unit;
                            }
                        };
                        gapComposer.updateRememberedValue(objRememberedValue14);
                    }
                    LibraryAlbumsScreen(navHostController, (Function0) objRememberedValue14, null, gapComposer, 0);
                    gapComposer.end(false);
                }
            } else {
                gapComposer.startReplaceGroup(-276034467);
                boolean zChanged6 = gapComposer.changed(libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2);
                Object objRememberedValue15 = gapComposer.rememberedValue();
                if (zChanged6 || objRememberedValue15 == neverEqualPolicy) {
                    objRememberedValue15 = new Function0() { // from class: com.metrolist.music.ui.screens.library.LibraryScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b42 = b2;
                            Unit unit = Unit.INSTANCE;
                            LibraryFilter libraryFilter = LibraryFilter.LIBRARY;
                            LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2 libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$2;
                            switch (b42) {
                                case 0:
                                    libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                    break;
                                case 1:
                                    libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                    break;
                                case 2:
                                    libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                    break;
                                default:
                                    libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$22.setValue((Enum) libraryFilter);
                                    break;
                            }
                            return unit;
                        }
                    };
                    gapComposer.updateRememberedValue(objRememberedValue15);
                }
                LibrarySongsScreen(navHostController, (Function0) objRememberedValue15, null, gapComposer, 0);
                gapComposer.end(false);
            }
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new LibraryScreenKt$$ExternalSyntheticLambda7(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v31, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v32, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v48, types: [java.util.ArrayList] */
    public static final void LibrarySongsScreen(final NavHostController navHostController, final Function0 function0, LibrarySongsViewModel librarySongsViewModel, Composer composer, final int i) {
        int i2;
        LibrarySongsViewModel librarySongsViewModel2;
        MutableState mutableState;
        boolean z;
        Boolean bool;
        DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1;
        int i3;
        Object librarySongsScreenKt$$ExternalSyntheticLambda2;
        PlayerConnection playerConnection;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState;
        MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda0;
        String str;
        String str2;
        LibrarySongsViewModel librarySongsViewModel3;
        MutableState mutableState2;
        MutableState mutableState3;
        MutableState mutableState4;
        String str3;
        ReadonlyStateFlow stateFlow;
        MutableState mutableStateCollectAsStateWithLifecycle;
        LazyListState lazyListState;
        Continuation continuation;
        ?? arrayList;
        SoftwareKeyboardController softwareKeyboardController;
        MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda02;
        Object obj;
        PlayerConnection playerConnection2;
        HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2 anonymousClass2;
        boolean z2;
        Object lyricsMenuKt$$ExternalSyntheticLambda8;
        boolean z3;
        boolean z4;
        Object obj2;
        ManagedActivityResultLauncher managedActivityResultLauncher;
        ArrayList arrayList2;
        LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$4 librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$4;
        PlayerConnection playerConnection3;
        String str4;
        SavedStateHandle savedStateHandle;
        navHostController.getClass();
        function0.getClass();
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-307091001);
        int i4 = i | (gapComposer.changedInstance(navHostController) ? 4 : 2) | (gapComposer.changedInstance(function0) ? 32 : 16) | 128;
        if (gapComposer.shouldExecute(i4 & 1, (i4 & 147) != 146)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) gapComposer.consume(LocalViewModelStoreOwner.LocalViewModelStoreOwner);
                if (viewModelStoreOwner == null) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i4 & (-897);
                    librarySongsViewModel2 = (LibrarySongsViewModel) UtilsKt.viewModel(Reflection.getOrCreateKotlinClass(LibrarySongsViewModel.class), viewModelStoreOwner, MathKt.rememberHiltViewModelFactory(ViewModelKt.getViewModelProviderFactory(viewModelStoreOwner), gapComposer), ViewModelKt.getViewModelCreationExtras(viewModelStoreOwner), gapComposer);
                }
            } else {
                gapComposer.skipToGroupEnd();
                i2 = i4 & (-897);
                librarySongsViewModel2 = librarySongsViewModel;
            }
            int i5 = i2;
            gapComposer.endDefaults();
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = AndroidCompositionLocals_androidKt.LocalContext;
            Context context = (Context) gapComposer.consume(staticProvidableCompositionLocal);
            SoftwareKeyboardController softwareKeyboardController2 = (SoftwareKeyboardController) gapComposer.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
            MenuState menuState = (MenuState) gapComposer.consume(BottomSheetMenuKt.LocalMenuState);
            String strStringResource = MathKt.stringResource(R.string.upload_unsupported_format, gapComposer);
            String strStringResource2 = MathKt.stringResource(R.string.upload_file_too_large, gapComposer);
            String strStringResource3 = MathKt.stringResource(R.string.upload_failed, gapComposer);
            String strStringResource4 = MathKt.stringResource(R.string.upload_complete, gapComposer);
            String strStringResource5 = MathKt.stringResource(R.string.queue_all_songs, gapComposer);
            PlayerConnection playerConnection4 = (PlayerConnection) gapComposer.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection4 == null) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final byte b = 0;
                    final LibrarySongsViewModel librarySongsViewModel4 = librarySongsViewModel2;
                    recomposeScopeImplEndRestartGroup.block = new Function2(navHostController, function0, librarySongsViewModel4, i, b) { // from class: com.metrolist.music.ui.screens.library.LibrarySongsScreenKt$$ExternalSyntheticLambda0
                        public final /* synthetic */ byte $r8$classId;
                        public final /* synthetic */ NavHostController f$0;
                        public final /* synthetic */ Function0 f$1;
                        public final /* synthetic */ LibrarySongsViewModel f$2;

                        {
                            this.$r8$classId = b;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            byte b2 = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            LibrarySongsViewModel librarySongsViewModel5 = this.f$2;
                            Function0 function02 = this.f$1;
                            NavHostController navHostController2 = this.f$0;
                            Composer composer2 = (Composer) obj3;
                            ((Integer) obj4).getClass();
                            switch (b2) {
                                case 0:
                                    LibraryScreenKt.LibrarySongsScreen(navHostController2, function02, librarySongsViewModel5, composer2, Stack.updateChangedFlags(1));
                                    break;
                                default:
                                    LibraryScreenKt.LibrarySongsScreen(navHostController2, function02, librarySongsViewModel5, composer2, Stack.updateChangedFlags(1));
                                    break;
                            }
                            return unit;
                        }
                    };
                    return;
                }
                return;
            }
            LibrarySongsViewModel librarySongsViewModel5 = librarySongsViewModel2;
            MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle(playerConnection4.isEffectivelyPlaying, gapComposer);
            MutableState mutableStateCollectAsStateWithLifecycle3 = FileSystemsKt.collectAsStateWithLifecycle(playerConnection4.mediaMetadata, gapComposer);
            Object objRememberedValue = gapComposer.rememberedValue();
            Object obj3 = Composer.Companion.Empty;
            if (objRememberedValue == obj3) {
                objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            Preferences$Key preferences$Key = PreferenceKeysKt.SongSortTypeKey;
            Context context2 = (Context) gapComposer.consume(staticProvidableCompositionLocal);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (objRememberedValue2 == obj3) {
                objRememberedValue2 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue2;
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (objRememberedValue3 == obj3) {
                mutableState = mutableStateCollectAsStateWithLifecycle3;
                objRememberedValue3 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context2).getData(), preferences$Key, (byte) 17));
                gapComposer.updateRememberedValue(objRememberedValue3);
            } else {
                mutableState = mutableStateCollectAsStateWithLifecycle3;
            }
            MutableState mutableStateCollectAsStateWithLifecycle4 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue3, SongSortType.CREATE_DATE, gapComposer, 48);
            Object objRememberedValue4 = gapComposer.rememberedValue();
            if (objRememberedValue4 == obj3) {
                objRememberedValue4 = new LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$2(mutableStateCollectAsStateWithLifecycle4, coroutineScope2, context2, preferences$Key);
                gapComposer.updateRememberedValue(objRememberedValue4);
            }
            LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$2 librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$2 = (LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$2) objRememberedValue4;
            SongSortType songSortType = (SongSortType) librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$2.component1();
            HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2 anonymousClass22 = new HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$2.AnonymousClass2(librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$2, (byte) 25);
            Preferences$Key preferences$Key2 = PreferenceKeysKt.SongSortDescendingKey;
            Boolean bool2 = Boolean.TRUE;
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = com.metrolist.music.utils.UtilsKt.rememberPreference(preferences$Key2, bool2, gapComposer, 48);
            boolean zBooleanValue = ((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue()).booleanValue();
            MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda03 = new MimesKt$$ExternalSyntheticLambda0((byte) 18, dataStoreKt$rememberPreference$1$1RememberPreference);
            boolean zBooleanValue2 = ((Boolean) com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.YtmSyncKey, bool2, gapComposer, 48).$state.getValue()).booleanValue();
            Preferences$Key preferences$Key3 = PreferenceKeysKt.HideExplicitKey;
            Boolean bool3 = Boolean.FALSE;
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference2 = com.metrolist.music.utils.UtilsKt.rememberPreference(preferences$Key3, bool3, gapComposer, 48);
            MutableState mutableStateCollectAsStateWithLifecycle5 = FileSystemsKt.collectAsStateWithLifecycle(librarySongsViewModel5.allSongs, gapComposer);
            Object[] objArr = new Object[0];
            Object objRememberedValue5 = gapComposer.rememberedValue();
            if (objRememberedValue5 == obj3) {
                z = zBooleanValue;
                objRememberedValue5 = new SearchScreenKt$$ExternalSyntheticLambda0((byte) 5);
                gapComposer.updateRememberedValue(objRememberedValue5);
            } else {
                z = zBooleanValue;
            }
            MutableState mutableState5 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue5, gapComposer, 48);
            MutableState mutableStateCollectAsStateWithLifecycle6 = FileSystemsKt.collectAsStateWithLifecycle(librarySongsViewModel5.searchQuery, gapComposer);
            MutableState mutableStateCollectAsStateWithLifecycle7 = FileSystemsKt.collectAsStateWithLifecycle(librarySongsViewModel5.debouncedSearchQuery, gapComposer);
            boolean zChanged = gapComposer.changed((String) mutableStateCollectAsStateWithLifecycle7.getValue());
            Object objRememberedValue6 = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue6 == obj3) {
                objRememberedValue6 = StringExtKt.normalizeForSearch((String) mutableStateCollectAsStateWithLifecycle7.getValue());
                gapComposer.updateRememberedValue(objRememberedValue6);
            }
            String str5 = (String) objRememberedValue6;
            Preferences$Key preferences$Key4 = PreferenceKeysKt.SongFilterKey;
            Context context3 = (Context) gapComposer.consume(staticProvidableCompositionLocal);
            Object objRememberedValue7 = gapComposer.rememberedValue();
            if (objRememberedValue7 == obj3) {
                objRememberedValue7 = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue7);
            }
            CoroutineScope coroutineScope3 = (CoroutineScope) objRememberedValue7;
            Object objRememberedValue8 = gapComposer.rememberedValue();
            if (objRememberedValue8 == obj3) {
                dataStoreKt$rememberPreference$1$1 = dataStoreKt$rememberPreference$1$1RememberPreference2;
                bool = bool3;
                objRememberedValue8 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(com.metrolist.music.utils.UtilsKt.getDataStore(context3).getData(), preferences$Key4, (byte) 18));
                gapComposer.updateRememberedValue(objRememberedValue8);
            } else {
                bool = bool3;
                dataStoreKt$rememberPreference$1$1 = dataStoreKt$rememberPreference$1$1RememberPreference2;
            }
            MutableState mutableStateCollectAsStateWithLifecycle8 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue8, SongFilter.LIKED, gapComposer, 48);
            Object objRememberedValue9 = gapComposer.rememberedValue();
            if (objRememberedValue9 == obj3) {
                objRememberedValue9 = new LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$4(mutableStateCollectAsStateWithLifecycle8, coroutineScope3, context3, preferences$Key4);
                gapComposer.updateRememberedValue(objRememberedValue9);
            }
            LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$4 librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$42 = (LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$4) objRememberedValue9;
            Object objRememberedValue10 = gapComposer.rememberedValue();
            if (objRememberedValue10 == obj3) {
                objRememberedValue10 = Stack.mutableStateOf$default(bool);
                gapComposer.updateRememberedValue(objRememberedValue10);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue10;
            Object objRememberedValue11 = gapComposer.rememberedValue();
            if (objRememberedValue11 == obj3) {
                objRememberedValue11 = Format$$ExternalSyntheticOutline0.m(CropImageView.DEFAULT_ASPECT_RATIO, gapComposer);
            }
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) objRememberedValue11;
            Object objRememberedValue12 = gapComposer.rememberedValue();
            if (objRememberedValue12 == obj3) {
                i3 = 0;
                objRememberedValue12 = Fragment$5$$ExternalSyntheticOutline0.m(0, gapComposer);
            } else {
                i3 = 0;
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = (ParcelableSnapshotMutableIntState) objRememberedValue12;
            Object objRememberedValue13 = gapComposer.rememberedValue();
            if (objRememberedValue13 == obj3) {
                objRememberedValue13 = Fragment$5$$ExternalSyntheticOutline0.m(i3, gapComposer);
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState3 = (ParcelableSnapshotMutableIntState) objRememberedValue13;
            Object objRememberedValue14 = gapComposer.rememberedValue();
            if (objRememberedValue14 == obj3) {
                objRememberedValue14 = Stack.mutableStateOf$default("");
                gapComposer.updateRememberedValue(objRememberedValue14);
            }
            MutableState mutableState7 = (MutableState) objRememberedValue14;
            Object objRememberedValue15 = gapComposer.rememberedValue();
            if (objRememberedValue15 == obj3) {
                objRememberedValue15 = Stack.mutableStateOf$default(bool);
                gapComposer.updateRememberedValue(objRememberedValue15);
            }
            MutableState mutableState8 = (MutableState) objRememberedValue15;
            Object objRememberedValue16 = gapComposer.rememberedValue();
            if (objRememberedValue16 == obj3) {
                objRememberedValue16 = Stack.mutableStateOf$default(null);
                gapComposer.updateRememberedValue(objRememberedValue16);
            }
            MutableState mutableState9 = (MutableState) objRememberedValue16;
            FragmentManager.FragmentIntentSenderContract fragmentIntentSenderContract = new FragmentManager.FragmentIntentSenderContract((byte) 4);
            boolean zChangedInstance = gapComposer.changedInstance(context) | gapComposer.changedInstance(coroutineScope) | gapComposer.changed(strStringResource) | gapComposer.changed(strStringResource2) | gapComposer.changed(strStringResource3) | gapComposer.changed(strStringResource4) | gapComposer.changedInstance(librarySongsViewModel5);
            Object objRememberedValue17 = gapComposer.rememberedValue();
            if (zChangedInstance || objRememberedValue17 == obj3) {
                playerConnection = playerConnection4;
                parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState3;
                mimesKt$$ExternalSyntheticLambda0 = mimesKt$$ExternalSyntheticLambda03;
                str = str5;
                str2 = strStringResource5;
                librarySongsScreenKt$$ExternalSyntheticLambda2 = new LibrarySongsScreenKt$$ExternalSyntheticLambda2(coroutineScope, context, strStringResource4, librarySongsViewModel5, mutableState8, mutableState6, parcelableSnapshotMutableIntState, strStringResource, strStringResource2, strStringResource3, parcelableSnapshotMutableIntState2, parcelableSnapshotMutableFloatState, mutableState7, mutableState9, (byte) 0);
                librarySongsViewModel3 = librarySongsViewModel5;
                mutableState2 = mutableState8;
                mutableState3 = mutableState6;
                mutableState4 = mutableState9;
                parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState;
                gapComposer.updateRememberedValue(librarySongsScreenKt$$ExternalSyntheticLambda2);
            } else {
                mutableState3 = mutableState6;
                mutableState4 = mutableState9;
                librarySongsScreenKt$$ExternalSyntheticLambda2 = objRememberedValue17;
                librarySongsViewModel3 = librarySongsViewModel5;
                mutableState2 = mutableState8;
                mimesKt$$ExternalSyntheticLambda0 = mimesKt$$ExternalSyntheticLambda03;
                playerConnection = playerConnection4;
                str2 = strStringResource5;
                str = str5;
                parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState3;
            }
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = LifecyclesKt.rememberLauncherForActivityResult(fragmentIntentSenderContract, (Function1) librarySongsScreenKt$$ExternalSyntheticLambda2, gapComposer, 0);
            boolean zChanged2 = gapComposer.changed(zBooleanValue2) | gapComposer.changed(librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$42) | gapComposer.changedInstance(librarySongsViewModel3);
            Object objRememberedValue18 = gapComposer.rememberedValue();
            if (zChanged2 || objRememberedValue18 == obj3) {
                objRememberedValue18 = new DataStoreKt$get$1(zBooleanValue2, librarySongsViewModel3, librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$42, (Continuation) null);
                gapComposer.updateRememberedValue(objRememberedValue18);
            }
            Stack.LaunchedEffect(gapComposer, Unit.INSTANCE, (Function2) objRememberedValue18);
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(gapComposer);
            MutableState mutableStateCurrentBackStackEntryAsState = IntMath.currentBackStackEntryAsState(navHostController, gapComposer);
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) mutableStateCurrentBackStackEntryAsState.getValue();
            if (navBackStackEntry == null || (savedStateHandle = navBackStackEntry.getSavedStateHandle()) == null) {
                str3 = str2;
                stateFlow = null;
            } else {
                str3 = str2;
                stateFlow = savedStateHandle.getStateFlow(bool, "scrollToTop");
            }
            if (stateFlow == null) {
                gapComposer.startReplaceGroup(-260422851);
                gapComposer.end(false);
                mutableStateCollectAsStateWithLifecycle = null;
            } else {
                gapComposer.startReplaceGroup(1238525252);
                mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(stateFlow, gapComposer);
                gapComposer.end(false);
            }
            Boolean bool4 = mutableStateCollectAsStateWithLifecycle != null ? (Boolean) mutableStateCollectAsStateWithLifecycle.getValue() : null;
            boolean zChanged3 = gapComposer.changed(mutableStateCollectAsStateWithLifecycle) | gapComposer.changed(lazyListStateRememberLazyListState) | gapComposer.changed(mutableStateCurrentBackStackEntryAsState);
            MutableState mutableState10 = mutableStateCollectAsStateWithLifecycle;
            Object objRememberedValue19 = gapComposer.rememberedValue();
            if (zChanged3 || objRememberedValue19 == obj3) {
                lazyListState = lazyListStateRememberLazyListState;
                continuation = null;
                objRememberedValue19 = new HomeScreenKt$HomeScreen$3$1(mutableState10, lazyListState, mutableStateCurrentBackStackEntryAsState, continuation, (byte) 3);
                gapComposer.updateRememberedValue(objRememberedValue19);
            } else {
                lazyListState = lazyListStateRememberLazyListState;
                continuation = null;
            }
            Stack.LaunchedEffect(gapComposer, bool4, (Function2) objRememberedValue19);
            if (((Boolean) dataStoreKt$rememberPreference$1$1.$state.getValue()).booleanValue()) {
                List list = (List) mutableStateCollectAsStateWithLifecycle5.getValue();
                arrayList = new ArrayList();
                for (Object obj4 : list) {
                    if (!((Song) obj4).song.explicit) {
                        arrayList.add(obj4);
                    }
                }
            } else {
                arrayList = (List) mutableStateCollectAsStateWithLifecycle5.getValue();
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Song song = (Song) next;
                List list2 = song.artists;
                Iterator it2 = it;
                PlayerConnection playerConnection5 = playerConnection;
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(((ArtistEntity) it3.next()).name);
                }
                String[] strArr = (String[]) arrayList4.toArray(new String[0]);
                Headers.Builder builder = new Headers.Builder(3);
                builder.add(song.song.title);
                AlbumEntity albumEntity = song.album;
                builder.add(albumEntity != null ? albumEntity.title : continuation);
                builder.addSpread(strArr);
                ArrayList arrayList5 = builder.namesAndValues;
                if (StringExtKt.matchesNormalizedQuery(str, (String[]) arrayList5.toArray(new String[arrayList5.size()]))) {
                    arrayList3.add(next);
                }
                it = it2;
                playerConnection = playerConnection5;
            }
            PlayerConnection playerConnection6 = playerConnection;
            if (((Boolean) mutableState3.getValue()).booleanValue()) {
                gapComposer.startReplaceGroup(-259721320);
                Object objRememberedValue20 = gapComposer.rememberedValue();
                if (objRememberedValue20 == obj3) {
                    objRememberedValue20 = new PlayerMenuKt$$ExternalSyntheticLambda65(mutableState2, mutableState4, mutableState3, (byte) 3);
                    gapComposer.updateRememberedValue(objRememberedValue20);
                }
                ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(1534444916, new SettingsSleepTimerDialogKt$$ExternalSyntheticLambda9(mutableState2, mutableState4, mutableState3, (byte) 6), gapComposer);
                ComposableLambdaImpl composableLambdaImplRememberComposableLambda2 = Expect_jvmKt.rememberComposableLambda(167417290, new LibrarySongsScreenKt$$ExternalSyntheticLambda5(parcelableSnapshotMutableIntState2, parcelableSnapshotMutableIntState, mutableState7, parcelableSnapshotMutableFloatState, (byte) 0), gapComposer);
                mimesKt$$ExternalSyntheticLambda02 = mimesKt$$ExternalSyntheticLambda0;
                softwareKeyboardController = softwareKeyboardController2;
                obj = obj3;
                playerConnection2 = playerConnection6;
                anonymousClass2 = anonymousClass22;
                DialogKt.DefaultDialog((Function0) objRememberedValue20, null, f370lambda$1246923554, f372lambda$1662250371, composableLambdaImplRememberComposableLambda, null, composableLambdaImplRememberComposableLambda2, gapComposer, 1600902, 34);
                gapComposer = gapComposer;
                z2 = false;
                gapComposer.end(false);
            } else {
                softwareKeyboardController = softwareKeyboardController2;
                mimesKt$$ExternalSyntheticLambda02 = mimesKt$$ExternalSyntheticLambda0;
                obj = obj3;
                playerConnection2 = playerConnection6;
                anonymousClass2 = anonymousClass22;
                z2 = false;
                gapComposer.startReplaceGroup(-258180837);
                gapComposer.end(false);
            }
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, z2);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, fillElement);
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
            InsetsPaddingValues insetsPaddingValuesAsPaddingValues = OffsetKt.asPaddingValues((WindowInsets) gapComposer.consume(MainActivityKt.LocalPlayerAwareWindowInsets), gapComposer);
            boolean z5 = (i5 & 112) == 32 ? true : z2;
            boolean z6 = z;
            MutableState mutableState11 = mutableState;
            PlayerConnection playerConnection7 = playerConnection2;
            String str6 = str3;
            boolean zChanged4 = z5 | gapComposer.changed(librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$42) | gapComposer.changed(mutableState5) | gapComposer.changed(mutableStateCollectAsStateWithLifecycle6) | gapComposer.changedInstance(librarySongsViewModel3) | gapComposer.changed(softwareKeyboardController) | gapComposer.changed(songSortType.ordinal()) | gapComposer.changed(z6) | gapComposer.changed(anonymousClass2) | gapComposer.changed(mimesKt$$ExternalSyntheticLambda02) | gapComposer.changedInstance(arrayList3) | gapComposer.changed(mutableState11) | gapComposer.changed(mutableStateCollectAsStateWithLifecycle2) | gapComposer.changedInstance(playerConnection7) | gapComposer.changed(str6) | gapComposer.changed(menuState);
            Object objRememberedValue21 = gapComposer.rememberedValue();
            Object obj5 = obj;
            if (zChanged4 || objRememberedValue21 == obj5) {
                z3 = true;
                z4 = false;
                SoftwareKeyboardController softwareKeyboardController3 = softwareKeyboardController;
                LibrarySongsViewModel librarySongsViewModel6 = librarySongsViewModel3;
                obj2 = obj5;
                managedActivityResultLauncher = managedActivityResultLauncherRememberLauncherForActivityResult;
                lyricsMenuKt$$ExternalSyntheticLambda8 = new LyricsMenuKt$$ExternalSyntheticLambda8(arrayList3, function0, librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$42, librarySongsViewModel6, mutableState5, softwareKeyboardController3, mutableStateCollectAsStateWithLifecycle6, songSortType, z6, anonymousClass2, mimesKt$$ExternalSyntheticLambda02, mutableState11, playerConnection7, str6, mutableStateCollectAsStateWithLifecycle2, menuState);
                arrayList2 = arrayList3;
                librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$4 = librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$42;
                librarySongsViewModel3 = librarySongsViewModel6;
                playerConnection3 = playerConnection7;
                str4 = str6;
                gapComposer.updateRememberedValue(lyricsMenuKt$$ExternalSyntheticLambda8);
            } else {
                lyricsMenuKt$$ExternalSyntheticLambda8 = objRememberedValue21;
                obj2 = obj5;
                str4 = str6;
                librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$4 = librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$42;
                arrayList2 = arrayList3;
                managedActivityResultLauncher = managedActivityResultLauncherRememberLauncherForActivityResult;
                z3 = true;
                z4 = false;
                playerConnection3 = playerConnection7;
            }
            Object obj6 = obj2;
            GapComposer gapComposer2 = gapComposer;
            librarySongsViewModel = librarySongsViewModel3;
            ManagedActivityResultLauncher managedActivityResultLauncher2 = managedActivityResultLauncher;
            IntMath.LazyColumn(null, lazyListState, insetsPaddingValuesAsPaddingValues, null, null, null, false, null, (Function1) lyricsMenuKt$$ExternalSyntheticLambda8, gapComposer2, 0, 505);
            gapComposer = gapComposer2;
            SongFilter songFilter = (SongFilter) librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$4.getValue();
            SongFilter songFilter2 = SongFilter.UPLOADED;
            boolean z7 = (songFilter != songFilter2 && arrayList2.isEmpty()) ? z4 : true;
            int i6 = ((SongFilter) librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$4.getValue()) == songFilter2 ? R.drawable.upload : R.drawable.shuffle;
            ArrayList arrayList6 = arrayList2;
            boolean zChanged5 = gapComposer.changed(librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$4) | gapComposer.changedInstance(managedActivityResultLauncher2) | gapComposer.changedInstance(playerConnection3) | gapComposer.changed(str4) | gapComposer.changedInstance(arrayList6);
            Object objRememberedValue22 = gapComposer.rememberedValue();
            if (zChanged5 || objRememberedValue22 == obj6) {
                objRememberedValue22 = new SongMenuKt$$ExternalSyntheticLambda40((Object) managedActivityResultLauncher2, (Object) playerConnection3, (Object) str4, (Object) arrayList6, (Object) librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$4, (byte) 18);
                gapComposer.updateRememberedValue(objRememberedValue22);
            }
            MenuKt.HideOnScrollFAB(BoxScopeInstance.INSTANCE, z7, lazyListState, i6, (Function0) objRememberedValue22, null, gapComposer, 6, 16);
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        final LibrarySongsViewModel librarySongsViewModel7 = librarySongsViewModel;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            final byte b2 = 1;
            recomposeScopeImplEndRestartGroup2.block = new Function2(navHostController, function0, librarySongsViewModel7, i, b2) { // from class: com.metrolist.music.ui.screens.library.LibrarySongsScreenKt$$ExternalSyntheticLambda0
                public final /* synthetic */ byte $r8$classId;
                public final /* synthetic */ NavHostController f$0;
                public final /* synthetic */ Function0 f$1;
                public final /* synthetic */ LibrarySongsViewModel f$2;

                {
                    this.$r8$classId = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj32, Object obj42) {
                    byte b22 = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    LibrarySongsViewModel librarySongsViewModel52 = this.f$2;
                    Function0 function02 = this.f$1;
                    NavHostController navHostController2 = this.f$0;
                    Composer composer2 = (Composer) obj32;
                    ((Integer) obj42).getClass();
                    switch (b22) {
                        case 0:
                            LibraryScreenKt.LibrarySongsScreen(navHostController2, function02, librarySongsViewModel52, composer2, Stack.updateChangedFlags(1));
                            break;
                        default:
                            LibraryScreenKt.LibrarySongsScreen(navHostController2, function02, librarySongsViewModel52, composer2, Stack.updateChangedFlags(1));
                            break;
                    }
                    return unit;
                }
            };
        }
    }

    public static final void PodcastArtistChannelItem(String str, String str2, Modifier modifier, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1289713517);
        int i2 = i | (gapComposer.changed(str) ? 4 : 2) | (gapComposer.changed(str2) ? 32 : 16) | (gapComposer.changed(modifier) ? 256 : 128);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            Modifier modifierM136paddingVpY3zN4 = OffsetKt.m136paddingVpY3zN4(modifier, 20.0f, 8.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Start, vertical, gapComposer, 48);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM136paddingVpY3zN4);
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
            String strResize = str != null ? YouTubeUtilsKt.resize(str, 168, 168) : null;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM151size3ABfNKs = SizeKt.m151size3ABfNKs(companion, 56.0f);
            SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
            AsyncImageKt.m849AsyncImage10Xjiaw(strResize, Format$$ExternalSyntheticOutline0.m(18.0f, 10.0f, gapComposer, modifierM151size3ABfNKs), ContentScale.Companion.Crop, gapComposer, 1572912, 1976);
            OffsetKt.Spacer(gapComposer, SizeKt.m155width3ABfNKs(companion, 12.0f));
            TextKt.m352TextNvy7gAk(str2, new LayoutWeightElement(1.0f, true), 0L, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).typography.bodyLarge, gapComposer, (i2 >> 3) & 14, 24960, 110588);
            gapComposer = gapComposer;
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new AlbumScreenKt$$ExternalSyntheticLambda8((byte) 9, i, str, str2, modifier);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    /* JADX WARN: Type inference failed for: r14v7 */
    public static final void PodcastEpisodePlaylistItem(PodcastEntity podcastEntity, Function0 function0, Function0 function02, Modifier modifier, Composer composer, int i) {
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0;
        Modifier.Companion companion;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03;
        ?? r14;
        TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1946684975);
        int i2 = i | (gapComposer.changed(podcastEntity) ? 4 : 2) | (gapComposer.changedInstance(function0) ? 32 : 16) | (gapComposer.changedInstance(function02) ? 256 : 128) | (gapComposer.changed(modifier) ? 2048 : 1024);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 1171) != 1170)) {
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            Modifier modifierM136paddingVpY3zN4 = OffsetKt.m136paddingVpY3zN4(ImageKt.m46clickableoSLSa3U$default(modifier, false, null, function0, 15), 20.0f, 8.0f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Start, vertical, gapComposer, 48);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM136paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = LayoutNode.Constructor;
            if (z) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda32);
            } else {
                gapComposer.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer, rowMeasurePolicy, updater$$ExternalSyntheticLambda05);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda06 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda06);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda07 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda07);
            Stack.m389reconcileimpl(gapComposer);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda08 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda08);
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            Modifier modifierM151size3ABfNKs = SizeKt.m151size3ABfNKs(companion2, 56.0f);
            SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
            Modifier modifierM = Format$$ExternalSyntheticOutline0.m(18.0f, 10.0f, gapComposer, modifierM151size3ABfNKs);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(modifierM, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.surfaceContainerHigh, ColorKt.RectangleShape);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM39backgroundbw27NRU);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda32);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda05);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda06);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda07, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda08);
            if (podcastEntity.thumbnailUrl != null) {
                gapComposer.startReplaceGroup(2059452983);
                String str = podcastEntity.thumbnailUrl;
                String strResize = str != null ? YouTubeUtilsKt.resize(str, 168, 168) : null;
                updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda07;
                updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda06;
                companion = companion2;
                updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda08;
                AsyncImageKt.m849AsyncImage10Xjiaw(strResize, Format$$ExternalSyntheticOutline0.m(18.0f, 10.0f, gapComposer, SizeKt.m151size3ABfNKs(companion2, 56.0f)), ContentScale.Companion.Crop, gapComposer, 1572912, 1976);
                gapComposer = gapComposer;
                r14 = 0;
                gapComposer.end(false);
                updater$$ExternalSyntheticLambda04 = updater$$ExternalSyntheticLambda05;
                textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
            } else {
                updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda06;
                companion = companion2;
                updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda08;
                updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda07;
                r14 = 0;
                gapComposer.startReplaceGroup(2059885216);
                textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                updater$$ExternalSyntheticLambda04 = updater$$ExternalSyntheticLambda05;
                IconKt.m290Iconww6aTOc(IntMath.painterResource(R.drawable.queue_music, 0, gapComposer), (String) null, SizeKt.m151size3ABfNKs(companion, 28.0f), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant, gapComposer, 440, 0);
                gapComposer.end(false);
            }
            gapComposer.end(true);
            OffsetKt.Spacer(gapComposer, SizeKt.m155width3ABfNKs(companion, 12.0f));
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer, r14);
            int iHashCode3 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer, layoutWeightElement);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, columnMeasurePolicy, updater$$ExternalSyntheticLambda04);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda0);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda02);
            GapComposer gapComposer2 = gapComposer;
            boolean z2 = r14;
            TextKt.m352TextNvy7gAk(podcastEntity.title, null, 0L, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).typography.bodyLarge, gapComposer2, 0, 24960, 110590);
            GapComposer gapComposer3 = gapComposer2;
            String str2 = podcastEntity.author;
            if (str2 == null || StringsKt.isBlank(str2)) {
                gapComposer3.startReplaceGroup(-1583206823);
                gapComposer3.end(z2);
            } else {
                gapComposer3.startReplaceGroup(-1583500362);
                TextKt.m352TextNvy7gAk(podcastEntity.author, null, ((MaterialTheme$Values) gapComposer3.consume(staticProvidableCompositionLocal)).colorScheme.onSurfaceVariant, 0L, null, null, null, 0L, null, 0L, 2, false, 1, 0, ((MaterialTheme$Values) gapComposer3.consume(staticProvidableCompositionLocal)).typography.bodyMedium, gapComposer3, 0, 24960, 110586);
                gapComposer3 = gapComposer3;
                gapComposer3.end(z2);
            }
            gapComposer3.end(true);
            GapComposer gapComposer4 = gapComposer3;
            CardKt.IconButton(function02, null, false, null, null, f368lambda$1107604815, gapComposer4, ((i2 >> 6) & 14) | 1572864, 62);
            gapComposer = gapComposer4;
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new CrossfadeKt$$ExternalSyntheticLambda3(podcastEntity, function0, function02, modifier, i, (byte) 13);
        }
    }

    public static final void PodcastEpisodePlaylistMenu(PodcastEntity podcastEntity, MusicDatabase musicDatabase, Function0 function0, Composer composer, int i) {
        int i2;
        MusicDatabase musicDatabase2;
        boolean z;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-362447646);
        int i3 = i | (gapComposer.changed(podcastEntity) ? 4 : 2) | (gapComposer.changedInstance(musicDatabase) ? 32 : 16) | (gapComposer.changedInstance(function0) ? 256 : 128);
        if (gapComposer.shouldExecute(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) gapComposer.consume(AndroidCompositionLocals_androidKt.LocalContext);
            Object objRememberedValue = gapComposer.rememberedValue();
            Object obj = Composer.Companion.Empty;
            if (objRememberedValue == obj) {
                objRememberedValue = Stack.createCompositionCoroutineScope(gapComposer);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            SyncUtils syncUtils = (SyncUtils) gapComposer.consume(MainActivityKt.LocalSyncUtils);
            MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(musicDatabase.delegate.getSpeedDialDao().isPinned(podcastEntity.id), Boolean.FALSE, gapComposer, 48);
            String strConcat = "https://music.youtube.com/playlist?list=".concat(StringsKt.removePrefix(podcastEntity.id, "MPSP"));
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            OffsetKt.Spacer(gapComposer, SizeKt.m145height3ABfNKs(companion, 12.0f));
            int i4 = i3 & 112;
            int i5 = i3 & 14;
            int i6 = i3 & 896;
            boolean zChangedInstance = (i6 == 256) | gapComposer.changedInstance(coroutineScope) | (i4 == 32 || gapComposer.changedInstance(musicDatabase)) | (i5 == 4) | gapComposer.changedInstance(syncUtils);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == obj) {
                i2 = i6;
                musicDatabase2 = musicDatabase;
                Object songMenuKt$$ExternalSyntheticLambda40 = new SongMenuKt$$ExternalSyntheticLambda40(coroutineScope, function0, musicDatabase2, syncUtils, podcastEntity);
                gapComposer.updateRememberedValue(songMenuKt$$ExternalSyntheticLambda40);
                objRememberedValue2 = songMenuKt$$ExternalSyntheticLambda40;
            } else {
                i2 = i6;
                musicDatabase2 = musicDatabase;
            }
            Material3MenuItemData material3MenuItemData = new Material3MenuItemData(lambda$2075926179, f381lambda$952970332, null, (Function0) objRememberedValue2, null, null, 52);
            boolean zChanged = gapComposer.changed(strConcat) | gapComposer.changedInstance(context) | (i2 == 256);
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue3 == obj) {
                z = true;
                objRememberedValue3 = new PlaylistMenuKt$$ExternalSyntheticLambda42(context, function0, strConcat, (byte) 1);
                gapComposer.updateRememberedValue(objRememberedValue3);
            } else {
                z = true;
            }
            Material3MenuItemData material3MenuItemData2 = new Material3MenuItemData(f380lambda$709019292, lambda$557051493, null, (Function0) objRememberedValue3, null, null, 52);
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(801002533, new PlayerKt$$ExternalSyntheticLambda35(mutableStateCollectAsStateWithLifecycle, (byte) 5), gapComposer);
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda2 = Expect_jvmKt.rememberComposableLambda(2067073318, new PlayerKt$$ExternalSyntheticLambda35(mutableStateCollectAsStateWithLifecycle, (byte) 6), gapComposer);
            boolean zChangedInstance2 = gapComposer.changedInstance(coroutineScope) | gapComposer.changed(mutableStateCollectAsStateWithLifecycle) | ((i4 == 32 || gapComposer.changedInstance(musicDatabase2)) ? z : false) | (i5 == 4 ? z : false) | (i2 == 256 ? z : false);
            Object objRememberedValue4 = gapComposer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue4 == obj) {
                Object songMenuKt$$ExternalSyntheticLambda402 = new SongMenuKt$$ExternalSyntheticLambda40((Object) coroutineScope, function0, (Object) musicDatabase2, (Object) podcastEntity, (Object) mutableStateCollectAsStateWithLifecycle, (byte) 17);
                gapComposer.updateRememberedValue(songMenuKt$$ExternalSyntheticLambda402);
                objRememberedValue4 = songMenuKt$$ExternalSyntheticLambda402;
            }
            MenuKt.Material3MenuGroup(CollectionsKt__IterablesKt.listOf((Object[]) new Material3MenuItemData[]{material3MenuItemData, material3MenuItemData2, new Material3MenuItemData(composableLambdaImplRememberComposableLambda, composableLambdaImplRememberComposableLambda2, null, (Function0) objRememberedValue4, null, null, 52)}), gapComposer, 0);
            OffsetKt.Spacer(gapComposer, SizeKt.m145height3ABfNKs(companion, 12.0f));
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new AlbumScreenKt$$ExternalSyntheticLambda8((byte) 8, i, podcastEntity, musicDatabase, function0);
        }
    }
}
