package com.metrolist.music.ui.screens.playlist;

import android.content.Context;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.InsetsPaddingValues;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.UnionInsets;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticLambda6;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ScrimKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.SwipeToDismissBoxState;
import androidx.compose.material3.SwipeToDismissBoxValue;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda3;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticLambda2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater$$ExternalSyntheticLambda0;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.ComposedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.ContentScale$Companion$Fit$1;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.TextAlign;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.navigation.NavHostController;
import coil3.compose.AsyncImageKt;
import coil3.intercept.EngineInterceptor;
import coil3.util.FileSystemsKt;
import coil3.util.LifecyclesKt;
import com.google.common.math.IntMath;
import com.metrolist.innertube.models.Artist;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda1;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda21;
import com.metrolist.music.MainActivityKt;
import com.metrolist.music.constants.PlaylistSongSortType;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.db.entities.PlaylistSong;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.DownloadUtil;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.playback.queues.ListQueue;
import com.metrolist.music.ui.component.BottomSheetMenuKt;
import com.metrolist.music.ui.component.DialogKt;
import com.metrolist.music.ui.component.GlassComponentsKt;
import com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda38;
import com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda63;
import com.metrolist.music.ui.component.MenuKt;
import com.metrolist.music.ui.component.MenuState;
import com.metrolist.music.ui.menu.AlbumMenuKt;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda16;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda20;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda8;
import com.metrolist.music.ui.menu.PlaylistMenuKt$$ExternalSyntheticLambda25;
import com.metrolist.music.ui.menu.PlaylistMenuKt$PlaylistMenu$1$1;
import com.metrolist.music.ui.menu.QueueMenuKt$$ExternalSyntheticLambda12;
import com.metrolist.music.ui.menu.QueueMenuKt$$ExternalSyntheticLambda9;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda40;
import com.metrolist.music.ui.menu.YouTubePlaylistMenuKt$YouTubePlaylistMenu$6$1;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda78;
import com.metrolist.music.ui.player.PlayerKt$BottomSheetPlayer$13$1;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda21;
import com.metrolist.music.ui.player.QueueKt$Queue$5$1$1;
import com.metrolist.music.ui.player.QueueKt$Queue$5$4$1$1$4$1;
import com.metrolist.music.ui.player.QueueKt$Queue$5$reorderableState$1$1;
import com.metrolist.music.ui.screens.AccountScreenKt$AccountScreen$1$1$11$1$1;
import com.metrolist.music.ui.screens.HomeScreenKt$$ExternalSyntheticLambda120;
import com.metrolist.music.ui.screens.HomeScreenKt$$ExternalSyntheticLambda40;
import com.metrolist.music.ui.screens.StatsScreenKt$$ExternalSyntheticLambda19;
import com.metrolist.music.ui.screens.StatsScreenKt$StatsScreen$1$1;
import com.metrolist.music.ui.screens.equalizer.EqScreenKt$$ExternalSyntheticLambda11;
import com.metrolist.music.ui.screens.library.LibrarySongsScreenKt$$ExternalSyntheticLambda17;
import com.metrolist.music.ui.screens.search.SearchScreenKt$$ExternalSyntheticLambda0;
import com.metrolist.music.ui.screens.search.SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1;
import com.metrolist.music.ui.screens.settings.AlarmSettingsKt$AlarmEditorDialog$lambda$27$0$0$$inlined$items$default$3;
import com.metrolist.music.ui.screens.settings.BackupAndRestoreKt$$ExternalSyntheticLambda4;
import com.metrolist.music.ui.screens.settings.DarkMode;
import com.metrolist.music.ui.theme.UiStyleKt;
import com.metrolist.music.utils.DataStoreKt$rememberPreference$1$1;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.SyncUtils$createPlaylist$1;
import com.metrolist.music.utils.UtilsKt;
import com.metrolist.music.viewmodels.LocalPlaylistViewModel;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import dev.chrisbanes.haze.RenderScriptBlurEffect$updateSurface$2$4;
import dev.chrisbanes.haze.ScrimBlurEffect$drawEffect$$inlined$withAlpha$1$1;
import io.ktor.http.MimesKt$$ExternalSyntheticLambda0;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Function;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.reflect.KFunction;
import kotlin.text.CharsKt;
import kotlin.text.HexFormatKt;
import kotlin.text.StringsKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import sh.calvin.reorderable.DragGestureDetector$Press;
import sh.calvin.reorderable.ReorderableCollectionItemScopeImpl;
import sh.calvin.reorderable.ReorderableCollectionItemScopeImpl$draggableHandle$1;
import sh.calvin.reorderable.ReorderableLazyCollectionState$findTargetItem$1;
import sh.calvin.reorderable.ReorderableLazyListState;
import sh.calvin.reorderable.Scroller$ScrollInfo$Companion$Null$1;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class LocalPlaylistScreenKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x08da  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x08df  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x08e9  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0958  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x097e  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x098f  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x09a0  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x09b7  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x09e2  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x09e4  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x09ec  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x09ee  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x09fe  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0a2d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0a3b  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0a6b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0a83  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0a98  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0a9a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0aa0  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0aa2  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0ae0  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0af1  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0b03  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0b1a  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0b41  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0b43  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0b49  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0b4b  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0b7d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x029f  */
    /* JADX WARN: Type inference failed for: r13v1, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.GapComposer] */
    /* JADX WARN: Type inference failed for: r26v2, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.GapComposer] */
    /* JADX WARN: Type inference failed for: r3v17, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.GapComposer] */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r52v1, types: [androidx.compose.ui.Modifier] */
    /* JADX WARN: Type inference failed for: r8v15, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LocalPlaylistHeader(final Playlist playlist, final List list, final PlaylistItem playlistItem, final Function0 function0, final Function0 function02, final Function0 function03, final Function0 function04, final SnackbarHostState snackbarHostState, final Modifier modifier, Composer composer, final int i) {
        GapComposer gapComposer;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Function2 function2;
        NavHostController navHostController;
        PlayerConnection playerConnection;
        Object objRememberedValue;
        Object objRememberedValue2;
        MutableState mutableState;
        Object objRememberedValue3;
        Object objRememberedValue4;
        MusicDatabase musicDatabase;
        ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult;
        Object objRememberedValue5;
        Object objRememberedValue6;
        DownloadUtil downloadUtil;
        boolean z;
        Object objRememberedValue7;
        DarkMode darkMode;
        ColorScheme colorScheme;
        boolean z2;
        boolean zChangedInstance;
        Object objRememberedValue8;
        Context context;
        BiasAlignment.Vertical vertical;
        final PlayerConnection playerConnection2;
        MutableState mutableState2;
        DownloadUtil downloadUtil2;
        boolean zChangedInstance2;
        Object objRememberedValue9;
        List list2;
        DownloadUtil downloadUtil3;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState;
        boolean z3;
        float f;
        float f2;
        DownloadUtil downloadUtil4;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02;
        int i2;
        GapComposer gapComposer2;
        ManagedActivityResultLauncher managedActivityResultLauncher;
        Context context2;
        char c;
        Playlist playlist2;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03;
        Object obj;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04;
        boolean z4;
        int size;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda06;
        Playlist playlist3;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda07;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda08;
        Object obj2;
        MenuState menuState;
        CoroutineScope coroutineScope;
        Modifier.Companion companion;
        Brush solidColor;
        float f3;
        boolean z5;
        final ?? r8;
        Composer composer2;
        int iIntValue;
        String strMakeTimeString;
        Artist artist;
        CoroutineScope coroutineScope2;
        PlaylistItem playlistItem2;
        float f4;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda09;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda010;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda011;
        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda012;
        String str;
        int i3;
        MenuState menuState2;
        float f5;
        String str2;
        BiasAlignment.Vertical vertical2;
        long j;
        BorderStroke borderStrokeM38BorderStrokecXLIe8U;
        boolean zChangedInstance3;
        Object objRememberedValue10;
        final Playlist playlist4;
        final List list3;
        ?? r26;
        long j2;
        Modifier.Companion companion2;
        boolean zChangedInstance4;
        Object objRememberedValue11;
        boolean z6;
        long j3;
        BorderStroke borderStrokeM38BorderStrokecXLIe8U2;
        final MenuState menuState3;
        final Context context3;
        final CoroutineScope coroutineScope3;
        final DownloadUtil downloadUtil5;
        boolean zChangedInstance5;
        Object objRememberedValue12;
        Integer num;
        Brush solidColor2;
        BiasAlignment biasAlignment;
        ManagedActivityResultLauncher managedActivityResultLauncher2;
        boolean z7;
        GapComposer gapComposer3;
        boolean z8;
        Brush solidColor3;
        final Playlist playlist5;
        Modifier.Companion companion3;
        Object obj3;
        final MenuState menuState4;
        final CoroutineScope coroutineScope4;
        boolean z9;
        MutableState mutableState3;
        Function0 function05;
        BiasAlignment.Vertical vertical3 = Alignment.Companion.CenterVertically;
        BiasAlignment biasAlignment2 = Alignment.Companion.BottomEnd;
        PlaylistEntity playlistEntity = playlist.playlist;
        list.getClass();
        function0.getClass();
        function02.getClass();
        function03.getClass();
        function04.getClass();
        snackbarHostState.getClass();
        modifier.getClass();
        ?? r13 = (GapComposer) composer;
        r13.startRestartGroup(-296222819);
        int i4 = i | (r13.changed(playlist) ? 4 : 2) | (r13.changed(list) ? 32 : 16) | (r13.changedInstance(playlistItem) ? 256 : 128) | (r13.changed(modifier) ? 67108864 : 33554432);
        if (r13.shouldExecute(i4 & 1, (i4 & 37823635) != 37823634)) {
            NavHostController navHostController2 = (NavHostController) r13.consume(MainActivityKt.LocalNavController);
            PlayerConnection playerConnection3 = (PlayerConnection) r13.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection3 == null) {
                recomposeScopeImplEndRestartGroup = r13.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final byte b = 0;
                    function2 = new Function2(playlist, list, playlistItem, function0, function02, function03, function04, snackbarHostState, modifier, i, b) { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda42
                        public final /* synthetic */ byte $r8$classId;
                        public final /* synthetic */ Playlist f$0;
                        public final /* synthetic */ List f$1;
                        public final /* synthetic */ PlaylistItem f$2;
                        public final /* synthetic */ Function0 f$3;
                        public final /* synthetic */ Function0 f$4;
                        public final /* synthetic */ Function0 f$5;
                        public final /* synthetic */ Function0 f$6;
                        public final /* synthetic */ SnackbarHostState f$7;
                        public final /* synthetic */ Modifier f$8;

                        {
                            this.$r8$classId = b;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            byte b2 = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    int iUpdateChangedFlags = Stack.updateChangedFlags(12807169);
                                    LocalPlaylistScreenKt.LocalPlaylistHeader(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, (Composer) obj4, iUpdateChangedFlags);
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(12807169);
                                    LocalPlaylistScreenKt.LocalPlaylistHeader(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, (Composer) obj4, iUpdateChangedFlags2);
                                    break;
                            }
                            return unit;
                        }
                    };
                    recomposeScopeImplEndRestartGroup.block = function2;
                }
                return;
            }
            Context context4 = (Context) r13.consume(AndroidCompositionLocals_androidKt.LocalContext);
            MusicDatabase musicDatabase2 = (MusicDatabase) r13.consume(MainActivityKt.LocalDatabase);
            final MenuState menuState5 = (MenuState) r13.consume(BottomSheetMenuKt.LocalMenuState);
            final SyncUtils syncUtils = (SyncUtils) r13.consume(MainActivityKt.LocalSyncUtils);
            Object objRememberedValue13 = r13.rememberedValue();
            Object obj4 = Composer.Companion.Empty;
            if (objRememberedValue13 == obj4) {
                objRememberedValue13 = Stack.createCompositionCoroutineScope(r13);
                r13.updateRememberedValue(objRememberedValue13);
            }
            final CoroutineScope coroutineScope5 = (CoroutineScope) objRememberedValue13;
            String strStringResource = MathKt.stringResource(R.string.edit_playlist_cover, r13);
            final String strStringResource2 = MathKt.stringResource(R.string.playlist_synced, r13);
            int i5 = i4 & 112;
            boolean z10 = i5 == 32;
            Object objRememberedValue14 = r13.rememberedValue();
            if (z10 || objRememberedValue14 == obj4) {
                int size2 = list.size();
                int i6 = 0;
                for (int i7 = 0; i7 < size2; i7++) {
                    i6 += ((PlaylistSong) list.get(i7)).song.song.duration;
                }
                objRememberedValue14 = Integer.valueOf(i6);
                r13.updateRememberedValue(objRememberedValue14);
            }
            int iIntValue2 = ((Number) objRememberedValue14).intValue();
            DownloadUtil downloadUtil6 = (DownloadUtil) r13.consume(MainActivityKt.LocalDownloadUtil);
            Object objRememberedValue15 = r13.rememberedValue();
            if (objRememberedValue15 == obj4) {
                navHostController = navHostController2;
                objRememberedValue15 = Fragment$5$$ExternalSyntheticOutline0.m(1, (GapComposer) r13);
            } else {
                navHostController = navHostController2;
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = (ParcelableSnapshotMutableIntState) objRememberedValue15;
            boolean z11 = playlistEntity.isEditable;
            Object objRememberedValue16 = r13.rememberedValue();
            Continuation continuation = null;
            if (objRememberedValue16 == obj4) {
                objRememberedValue16 = Stack.mutableStateOf$default(null);
                r13.updateRememberedValue(objRememberedValue16);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue16;
            final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            String str3 = (String) CollectionsKt.firstOrNull(playlist.getThumbnails());
            if (str3 != null) {
                playerConnection = playerConnection3;
                boolean z12 = StringsKt.contains(str3, "studio_square_thumbnail", false) || StringsKt.contains(str3, "content://com.metrolist.music", false);
                ref$BooleanRef.element = z12;
                objRememberedValue = r13.rememberedValue();
                if (objRememberedValue == obj4) {
                    objRememberedValue = Stack.mutableStateOf$default(null);
                    r13.updateRememberedValue(objRememberedValue);
                }
                MutableState mutableState5 = (MutableState) objRememberedValue;
                objRememberedValue2 = r13.rememberedValue();
                if (objRememberedValue2 == obj4) {
                    objRememberedValue2 = Stack.mutableStateOf$default(null);
                    r13.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                objRememberedValue3 = r13.rememberedValue();
                if (objRememberedValue3 == obj4) {
                    objRememberedValue3 = Stack.mutableStateOf$default(Boolean.FALSE);
                    r13.updateRememberedValue(objRememberedValue3);
                }
                MutableState mutableState6 = (MutableState) objRememberedValue3;
                FragmentManager.FragmentIntentSenderContract fragmentIntentSenderContract = new FragmentManager.FragmentIntentSenderContract((byte) 8);
                objRememberedValue4 = r13.rememberedValue();
                if (objRememberedValue4 != obj4) {
                    musicDatabase = musicDatabase2;
                    objRememberedValue4 = new AlbumMenuKt$$ExternalSyntheticLambda8(mutableState5, mutableState, (byte) 3);
                    r13.updateRememberedValue(objRememberedValue4);
                } else {
                    musicDatabase = musicDatabase2;
                }
                managedActivityResultLauncherRememberLauncherForActivityResult = LifecyclesKt.rememberLauncherForActivityResult(fragmentIntentSenderContract, (Function1) objRememberedValue4, r13, 48);
                Preferences$Key preferences$Key = PreferenceKeysKt.DarkModeKey;
                Context context5 = (Context) r13.consume(AndroidCompositionLocals_androidKt.LocalContext);
                objRememberedValue5 = r13.rememberedValue();
                if (objRememberedValue5 == obj4) {
                    objRememberedValue5 = Stack.createCompositionCoroutineScope(r13);
                    r13.updateRememberedValue(objRememberedValue5);
                }
                CoroutineScope coroutineScope6 = (CoroutineScope) objRememberedValue5;
                objRememberedValue6 = r13.rememberedValue();
                if (objRememberedValue6 != obj4) {
                    downloadUtil = downloadUtil6;
                    z = z11;
                    objRememberedValue6 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(UtilsKt.getDataStore(context5).getData(), preferences$Key, (byte) 21));
                    r13.updateRememberedValue(objRememberedValue6);
                } else {
                    downloadUtil = downloadUtil6;
                    z = z11;
                }
                DarkMode darkMode2 = DarkMode.AUTO;
                MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue6, darkMode2, r13, 48);
                objRememberedValue7 = r13.rememberedValue();
                if (objRememberedValue7 == obj4) {
                    objRememberedValue7 = new LocalPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$2(mutableStateCollectAsStateWithLifecycle, coroutineScope6, context5, preferences$Key);
                    r13.updateRememberedValue(objRememberedValue7);
                }
                darkMode = (DarkMode) ((LocalPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$2) objRememberedValue7).component1();
                colorScheme = CardKt.getColorScheme(r13);
                if (darkMode != DarkMode.ON) {
                    r13.startReplaceGroup(1385989691);
                    r13.end(false);
                    z2 = true;
                } else {
                    r13.startReplaceGroup(-1202215761);
                    if (darkMode == darkMode2) {
                        r13.startReplaceGroup(-1202214862);
                        boolean zIsSystemInDarkTheme = ImageKt.isSystemInDarkTheme(r13);
                        r13.end(false);
                        z2 = zIsSystemInDarkTheme;
                    } else {
                        r13.startReplaceGroup(1386046179);
                        r13.end(false);
                        z2 = false;
                    }
                    r13.end(false);
                }
                FragmentManager.FragmentIntentSenderContract fragmentIntentSenderContract2 = new FragmentManager.FragmentIntentSenderContract((byte) 5);
                zChangedInstance = r13.changedInstance(context4) | r13.changed(strStringResource) | r13.changed(z2) | r13.changed(colorScheme) | r13.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
                objRememberedValue8 = r13.rememberedValue();
                if (!zChangedInstance || objRememberedValue8 == obj4) {
                    objRememberedValue8 = new CoreTextFieldKt$$ExternalSyntheticLambda6(context4, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState, strStringResource, z2, colorScheme);
                    context = context4;
                    r13.updateRememberedValue(objRememberedValue8);
                } else {
                    context = context4;
                }
                ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult2 = LifecyclesKt.rememberLauncherForActivityResult(fragmentIntentSenderContract2, (Function1) objRememberedValue8, r13, 0);
                vertical = vertical3;
                NavHostController navHostController3 = navHostController;
                playerConnection2 = playerConnection;
                mutableState2 = mutableState6;
                downloadUtil2 = downloadUtil;
                Context context6 = context;
                Stack.LaunchedEffect((Composer) r13, mutableState5.getValue(), new EngineInterceptor.AnonymousClass2(mutableState5, playlist, mutableState4, ref$BooleanRef, musicDatabase, context, snackbarHostState, null, (byte) 4));
                zChangedInstance2 = (i5 != 32) | r13.changedInstance(downloadUtil2);
                objRememberedValue9 = r13.rememberedValue();
                if (!zChangedInstance2 || objRememberedValue9 == obj4) {
                    YouTubePlaylistMenuKt$YouTubePlaylistMenu$6$1 youTubePlaylistMenuKt$YouTubePlaylistMenu$6$1 = new YouTubePlaylistMenuKt$YouTubePlaylistMenu$6$1(list, downloadUtil2, parcelableSnapshotMutableIntState2, continuation, (byte) 2);
                    list2 = list;
                    downloadUtil3 = downloadUtil2;
                    parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState2;
                    r13.updateRememberedValue(youTubePlaylistMenuKt$YouTubePlaylistMenu$6$1);
                    objRememberedValue9 = youTubePlaylistMenuKt$YouTubePlaylistMenu$6$1;
                } else {
                    list2 = list;
                    downloadUtil3 = downloadUtil2;
                    parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState2;
                }
                Stack.LaunchedEffect((Composer) r13, list2, (Function2) objRememberedValue9);
                Modifier modifierM138paddingqDBjuR0 = OffsetKt.m138paddingqDBjuR0(SizeKt.fillMaxWidth(modifier, 1.0f), 20.0f, 8.0f, 20.0f, 20.0f);
                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, r13, 48);
                int iHashCode = Long.hashCode(r13.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = r13.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(r13, modifierM138paddingqDBjuR0);
                ComposeUiNode.Companion.getClass();
                r13.startReusableNode();
                z3 = r13.inserting;
                TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
                if (z3) {
                    r13.useNode();
                } else {
                    r13.createNode(textKt$$ExternalSyntheticLambda3);
                }
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda013 = ComposeUiNode.Companion.SetMeasurePolicy;
                Stack.m390setimpl(r13, columnMeasurePolicy, updater$$ExternalSyntheticLambda013);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda014 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                Stack.m390setimpl(r13, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda014);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda015 = ComposeUiNode.Companion.SetCompositeKeyHash;
                Stack.m390setimpl(r13, numValueOf, updater$$ExternalSyntheticLambda015);
                Stack.m389reconcileimpl(r13);
                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda016 = ComposeUiNode.Companion.SetModifier;
                Stack.m390setimpl(r13, modifierMaterializeModifier, updater$$ExternalSyntheticLambda016);
                if (((Boolean) mutableState2.getValue()).booleanValue()) {
                    f = 20.0f;
                    f2 = 8.0f;
                    downloadUtil4 = downloadUtil3;
                    updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda014;
                    updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda016;
                    i2 = i5;
                    gapComposer2 = r13;
                    managedActivityResultLauncher = managedActivityResultLauncherRememberLauncherForActivityResult2;
                    context2 = context6;
                    c = 4;
                    playlist2 = playlist;
                    updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda015;
                    obj = obj4;
                    updater$$ExternalSyntheticLambda04 = updater$$ExternalSyntheticLambda013;
                    z4 = false;
                    gapComposer2.startReplaceGroup(149657211);
                    gapComposer2.end(false);
                } else {
                    r13.startReplaceGroup(148573203);
                    String strStringResource3 = MathKt.stringResource(R.string.edit_playlist_cover, r13);
                    Object objRememberedValue17 = r13.rememberedValue();
                    if (objRememberedValue17 == obj4) {
                        mutableState3 = mutableState2;
                        objRememberedValue17 = new LibrarySongsScreenKt$$ExternalSyntheticLambda17(mutableState3, (byte) 18);
                        r13.updateRememberedValue(objRememberedValue17);
                    } else {
                        mutableState3 = mutableState2;
                    }
                    Function0 function06 = (Function0) objRememberedValue17;
                    boolean zChangedInstance6 = r13.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult2);
                    Object objRememberedValue18 = r13.rememberedValue();
                    if (zChangedInstance6 || objRememberedValue18 == obj4) {
                        objRememberedValue18 = new EqScreenKt$$ExternalSyntheticLambda11(managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState3, (byte) 1);
                        r13.updateRememberedValue(objRememberedValue18);
                    }
                    Function0 function07 = (Function0) objRememberedValue18;
                    Object objRememberedValue19 = r13.rememberedValue();
                    if (objRememberedValue19 == obj4) {
                        function05 = function07;
                        objRememberedValue19 = new LibrarySongsScreenKt$$ExternalSyntheticLambda17(mutableState3, (byte) 19);
                        r13.updateRememberedValue(objRememberedValue19);
                    } else {
                        function05 = function07;
                    }
                    ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(739469127, new ItemsKt$$ExternalSyntheticLambda38(playlist, (byte) 4), r13);
                    managedActivityResultLauncher = managedActivityResultLauncherRememberLauncherForActivityResult2;
                    downloadUtil4 = downloadUtil3;
                    mutableState2 = mutableState3;
                    i2 = i5;
                    context2 = context6;
                    updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda015;
                    updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda016;
                    c = 4;
                    f2 = 8.0f;
                    f = 20.0f;
                    updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda014;
                    playlist2 = playlist;
                    Function0 function08 = function05;
                    obj = obj4;
                    updater$$ExternalSyntheticLambda04 = updater$$ExternalSyntheticLambda013;
                    DialogKt.ActionPromptDialog(strStringResource3, null, function06, function08, null, (Function0) objRememberedValue19, composableLambdaImplRememberComposableLambda, r13, 1769856, 18);
                    gapComposer2 = r13;
                    z4 = false;
                    gapComposer2.end(false);
                }
                Modifier.Companion companion4 = Modifier.Companion.$$INSTANCE;
                Modifier modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(companion4, CropImageView.DEFAULT_ASPECT_RATIO, f2, CropImageView.DEFAULT_ASPECT_RATIO, f, 5);
                float f6 = f2;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, z4);
                int iHashCode2 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer2.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM139paddingqDBjuR0$default);
                gapComposer2.startReusableNode();
                if (gapComposer2.inserting) {
                    gapComposer2.useNode();
                } else {
                    gapComposer2.createNode(textKt$$ExternalSyntheticLambda3);
                }
                Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda04);
                Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda0);
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer2, updater$$ExternalSyntheticLambda03, gapComposer2);
                Stack.m390setimpl(gapComposer2, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda02);
                size = playlist2.getThumbnails().size();
                if (size == 0) {
                    if (size != 1) {
                        gapComposer2.startReplaceGroup(-796230586);
                        Modifier modifierM151size3ABfNKs = SizeKt.m151size3ABfNKs(companion4, 240.0f);
                        if (UiStyleKt.isGlassStyle(gapComposer2)) {
                            gapComposer2.startReplaceGroup(1775432843);
                            solidColor3 = GlassComponentsKt.glassRim(gapComposer2);
                        } else {
                            gapComposer2.startReplaceGroup(1775433397);
                            solidColor3 = new SolidColor(CardKt.getColorScheme(gapComposer2).outlineVariant);
                        }
                        gapComposer2.end(z4);
                        Modifier modifierM43borderziNgDLE = ImageKt.m43borderziNgDLE(modifierM151size3ABfNKs, 1.0f, solidColor3, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(UiStyleKt.m1516styledRadiusi1RSzL4(24.0f, f6, gapComposer2)));
                        RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(UiStyleKt.m1516styledRadiusi1RSzL4(24.0f, f6, gapComposer2));
                        ComposableLambdaImpl composableLambdaImplRememberComposableLambda2 = Expect_jvmKt.rememberComposableLambda(883406277, new ItemsKt$$ExternalSyntheticLambda63(playlist2, (byte) 1), gapComposer2);
                        final ManagedActivityResultLauncher managedActivityResultLauncher3 = managedActivityResultLauncher;
                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda017 = updater$$ExternalSyntheticLambda04;
                        Object obj5 = obj;
                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda018 = updater$$ExternalSyntheticLambda02;
                        GapComposer gapComposer4 = gapComposer2;
                        SurfaceKt.m337SurfaceT9BRK9s(modifierM43borderziNgDLE, roundedCornerShapeM185RoundedCornerShape0680j_4, 0L, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, composableLambdaImplRememberComposableLambda2, gapComposer4, 12582912, 124);
                        if (z) {
                            gapComposer4.startReplaceGroup(-794865284);
                            final byte b2 = 0;
                            z9 = false;
                            playlist5 = playlist;
                            companion3 = companion4;
                            updater$$ExternalSyntheticLambda07 = updater$$ExternalSyntheticLambda018;
                            obj3 = obj5;
                            menuState4 = menuState5;
                            coroutineScope4 = coroutineScope5;
                            final MutableState mutableState7 = mutableState2;
                            updater$$ExternalSyntheticLambda08 = updater$$ExternalSyntheticLambda017;
                            final MusicDatabase musicDatabase3 = musicDatabase;
                            MenuKt.OverlayEditButton(new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b3 = b2;
                                    Unit unit = Unit.INSTANCE;
                                    MutableState mutableState8 = mutableState7;
                                    switch (b3) {
                                        case 0:
                                            final Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                                            if (!ref$BooleanRef2.element) {
                                                mutableState8.setValue(Boolean.TRUE);
                                                break;
                                            } else {
                                                final byte b4 = 0;
                                                final ManagedActivityResultLauncher managedActivityResultLauncher4 = managedActivityResultLauncher3;
                                                final MenuState menuState6 = menuState4;
                                                final Playlist playlist6 = playlist5;
                                                final MutableState mutableState9 = mutableState4;
                                                final MusicDatabase musicDatabase4 = musicDatabase3;
                                                final CoroutineScope coroutineScope7 = coroutineScope4;
                                                menuState6.show(new ComposableLambdaImpl(true, 935703962, new Function3() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda58
                                                    @Override // kotlin.jvm.functions.Function3
                                                    public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                                        byte b5 = b4;
                                                        Unit unit2 = Unit.INSTANCE;
                                                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                        ManagedActivityResultLauncher managedActivityResultLauncher5 = managedActivityResultLauncher4;
                                                        switch (b5) {
                                                            case 0:
                                                                Composer composer3 = (Composer) obj7;
                                                                int iIntValue3 = ((Integer) obj8).intValue();
                                                                ((ColumnScopeInstance) obj6).getClass();
                                                                GapComposer gapComposer5 = (GapComposer) composer3;
                                                                if (!gapComposer5.shouldExecute(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                                    gapComposer5.skipToGroupEnd();
                                                                    break;
                                                                } else {
                                                                    boolean zChangedInstance7 = gapComposer5.changedInstance(managedActivityResultLauncher5);
                                                                    Object objRememberedValue20 = gapComposer5.rememberedValue();
                                                                    if (zChangedInstance7 || objRememberedValue20 == neverEqualPolicy) {
                                                                        objRememberedValue20 = new BackupAndRestoreKt$$ExternalSyntheticLambda4(managedActivityResultLauncher5, (byte) 3);
                                                                        gapComposer5.updateRememberedValue(objRememberedValue20);
                                                                    }
                                                                    Function0 function09 = (Function0) objRememberedValue20;
                                                                    final byte b6 = 1;
                                                                    final Playlist playlist7 = playlist6;
                                                                    final MutableState mutableState10 = mutableState9;
                                                                    final MusicDatabase musicDatabase5 = musicDatabase4;
                                                                    final CoroutineScope coroutineScope8 = coroutineScope7;
                                                                    final Ref$BooleanRef ref$BooleanRef3 = ref$BooleanRef2;
                                                                    Function0 function010 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda62
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            byte b7 = b6;
                                                                            Unit unit3 = Unit.INSTANCE;
                                                                            Ref$BooleanRef ref$BooleanRef4 = ref$BooleanRef3;
                                                                            CoroutineScope coroutineScope9 = coroutineScope8;
                                                                            switch (b7) {
                                                                                case 0:
                                                                                    Playlist playlist8 = playlist7;
                                                                                    String str4 = playlist8.playlist.browseId;
                                                                                    MutableState mutableState11 = mutableState10;
                                                                                    MusicDatabase musicDatabase6 = musicDatabase5;
                                                                                    if (str4 == null) {
                                                                                        mutableState11.setValue(null);
                                                                                        musicDatabase6.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist8, (byte) 2));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope9, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist8, mutableState11, musicDatabase6, null, (byte) 1), 2);
                                                                                    }
                                                                                    ref$BooleanRef4.element = false;
                                                                                    break;
                                                                                default:
                                                                                    Playlist playlist9 = playlist7;
                                                                                    String str5 = playlist9.playlist.browseId;
                                                                                    MutableState mutableState12 = mutableState10;
                                                                                    MusicDatabase musicDatabase7 = musicDatabase5;
                                                                                    if (str5 == null) {
                                                                                        mutableState12.setValue(null);
                                                                                        musicDatabase7.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist9, (byte) 1));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope9, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist9, mutableState12, musicDatabase7, null, (byte) 2), 2);
                                                                                    }
                                                                                    ref$BooleanRef4.element = false;
                                                                                    break;
                                                                            }
                                                                            return unit3;
                                                                        }
                                                                    };
                                                                    MenuState menuState7 = menuState6;
                                                                    boolean zChanged = gapComposer5.changed(menuState7);
                                                                    Object objRememberedValue21 = gapComposer5.rememberedValue();
                                                                    if (zChanged || objRememberedValue21 == neverEqualPolicy) {
                                                                        AutoPlaylistScreenKt$AutoPlaylistScreen$12$1 autoPlaylistScreenKt$AutoPlaylistScreen$12$1 = new AutoPlaylistScreenKt$AutoPlaylistScreen$12$1(0, menuState7, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 15);
                                                                        gapComposer5.updateRememberedValue(autoPlaylistScreenKt$AutoPlaylistScreen$12$1);
                                                                        objRememberedValue21 = autoPlaylistScreenKt$AutoPlaylistScreen$12$1;
                                                                    }
                                                                    AlbumMenuKt.CustomThumbnailMenu(function09, function010, (Function0) ((KFunction) objRememberedValue21), gapComposer5, 0);
                                                                    break;
                                                                }
                                                            default:
                                                                Composer composer4 = (Composer) obj7;
                                                                int iIntValue4 = ((Integer) obj8).intValue();
                                                                ((ColumnScopeInstance) obj6).getClass();
                                                                GapComposer gapComposer6 = (GapComposer) composer4;
                                                                if (!gapComposer6.shouldExecute(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                                    gapComposer6.skipToGroupEnd();
                                                                    break;
                                                                } else {
                                                                    boolean zChangedInstance8 = gapComposer6.changedInstance(managedActivityResultLauncher5);
                                                                    Object objRememberedValue22 = gapComposer6.rememberedValue();
                                                                    if (zChangedInstance8 || objRememberedValue22 == neverEqualPolicy) {
                                                                        objRememberedValue22 = new BackupAndRestoreKt$$ExternalSyntheticLambda4(managedActivityResultLauncher5, (byte) 2);
                                                                        gapComposer6.updateRememberedValue(objRememberedValue22);
                                                                    }
                                                                    Function0 function011 = (Function0) objRememberedValue22;
                                                                    final byte b7 = 0;
                                                                    final Playlist playlist8 = playlist6;
                                                                    final MutableState mutableState11 = mutableState9;
                                                                    final MusicDatabase musicDatabase6 = musicDatabase4;
                                                                    final CoroutineScope coroutineScope9 = coroutineScope7;
                                                                    final Ref$BooleanRef ref$BooleanRef4 = ref$BooleanRef2;
                                                                    Function0 function012 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda62
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            byte b72 = b7;
                                                                            Unit unit3 = Unit.INSTANCE;
                                                                            Ref$BooleanRef ref$BooleanRef42 = ref$BooleanRef4;
                                                                            CoroutineScope coroutineScope92 = coroutineScope9;
                                                                            switch (b72) {
                                                                                case 0:
                                                                                    Playlist playlist82 = playlist8;
                                                                                    String str4 = playlist82.playlist.browseId;
                                                                                    MutableState mutableState112 = mutableState11;
                                                                                    MusicDatabase musicDatabase62 = musicDatabase6;
                                                                                    if (str4 == null) {
                                                                                        mutableState112.setValue(null);
                                                                                        musicDatabase62.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist82, (byte) 2));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope92, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist82, mutableState112, musicDatabase62, null, (byte) 1), 2);
                                                                                    }
                                                                                    ref$BooleanRef42.element = false;
                                                                                    break;
                                                                                default:
                                                                                    Playlist playlist9 = playlist8;
                                                                                    String str5 = playlist9.playlist.browseId;
                                                                                    MutableState mutableState12 = mutableState11;
                                                                                    MusicDatabase musicDatabase7 = musicDatabase6;
                                                                                    if (str5 == null) {
                                                                                        mutableState12.setValue(null);
                                                                                        musicDatabase7.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist9, (byte) 1));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope92, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist9, mutableState12, musicDatabase7, null, (byte) 2), 2);
                                                                                    }
                                                                                    ref$BooleanRef42.element = false;
                                                                                    break;
                                                                            }
                                                                            return unit3;
                                                                        }
                                                                    };
                                                                    MenuState menuState8 = menuState6;
                                                                    boolean zChanged2 = gapComposer6.changed(menuState8);
                                                                    Object objRememberedValue23 = gapComposer6.rememberedValue();
                                                                    if (zChanged2 || objRememberedValue23 == neverEqualPolicy) {
                                                                        AutoPlaylistScreenKt$AutoPlaylistScreen$12$1 autoPlaylistScreenKt$AutoPlaylistScreen$12$12 = new AutoPlaylistScreenKt$AutoPlaylistScreen$12$1(0, menuState8, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 14);
                                                                        gapComposer6.updateRememberedValue(autoPlaylistScreenKt$AutoPlaylistScreen$12$12);
                                                                        objRememberedValue23 = autoPlaylistScreenKt$AutoPlaylistScreen$12$12;
                                                                    }
                                                                    AlbumMenuKt.CustomThumbnailMenu(function011, function012, (Function0) ((KFunction) objRememberedValue23), gapComposer6, 0);
                                                                    break;
                                                                }
                                                        }
                                                        return unit2;
                                                    }
                                                }));
                                                break;
                                            }
                                        default:
                                            final Ref$BooleanRef ref$BooleanRef3 = ref$BooleanRef;
                                            if (!ref$BooleanRef3.element) {
                                                mutableState8.setValue(Boolean.TRUE);
                                                break;
                                            } else {
                                                final byte b5 = 1;
                                                final ManagedActivityResultLauncher managedActivityResultLauncher5 = managedActivityResultLauncher3;
                                                final MenuState menuState7 = menuState4;
                                                final Playlist playlist7 = playlist5;
                                                final MutableState mutableState10 = mutableState4;
                                                final MusicDatabase musicDatabase5 = musicDatabase3;
                                                final CoroutineScope coroutineScope8 = coroutineScope4;
                                                menuState7.show(new ComposableLambdaImpl(true, -399953990, new Function3() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda58
                                                    @Override // kotlin.jvm.functions.Function3
                                                    public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                                        byte b52 = b5;
                                                        Unit unit2 = Unit.INSTANCE;
                                                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                        ManagedActivityResultLauncher managedActivityResultLauncher52 = managedActivityResultLauncher5;
                                                        switch (b52) {
                                                            case 0:
                                                                Composer composer3 = (Composer) obj7;
                                                                int iIntValue3 = ((Integer) obj8).intValue();
                                                                ((ColumnScopeInstance) obj6).getClass();
                                                                GapComposer gapComposer5 = (GapComposer) composer3;
                                                                if (!gapComposer5.shouldExecute(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                                    gapComposer5.skipToGroupEnd();
                                                                    break;
                                                                } else {
                                                                    boolean zChangedInstance7 = gapComposer5.changedInstance(managedActivityResultLauncher52);
                                                                    Object objRememberedValue20 = gapComposer5.rememberedValue();
                                                                    if (zChangedInstance7 || objRememberedValue20 == neverEqualPolicy) {
                                                                        objRememberedValue20 = new BackupAndRestoreKt$$ExternalSyntheticLambda4(managedActivityResultLauncher52, (byte) 3);
                                                                        gapComposer5.updateRememberedValue(objRememberedValue20);
                                                                    }
                                                                    Function0 function09 = (Function0) objRememberedValue20;
                                                                    final byte b6 = 1;
                                                                    final Playlist playlist72 = playlist7;
                                                                    final MutableState mutableState102 = mutableState10;
                                                                    final MusicDatabase musicDatabase52 = musicDatabase5;
                                                                    final CoroutineScope coroutineScope82 = coroutineScope8;
                                                                    final Ref$BooleanRef ref$BooleanRef32 = ref$BooleanRef3;
                                                                    Function0 function010 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda62
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            byte b72 = b6;
                                                                            Unit unit3 = Unit.INSTANCE;
                                                                            Ref$BooleanRef ref$BooleanRef42 = ref$BooleanRef32;
                                                                            CoroutineScope coroutineScope92 = coroutineScope82;
                                                                            switch (b72) {
                                                                                case 0:
                                                                                    Playlist playlist82 = playlist72;
                                                                                    String str4 = playlist82.playlist.browseId;
                                                                                    MutableState mutableState112 = mutableState102;
                                                                                    MusicDatabase musicDatabase62 = musicDatabase52;
                                                                                    if (str4 == null) {
                                                                                        mutableState112.setValue(null);
                                                                                        musicDatabase62.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist82, (byte) 2));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope92, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist82, mutableState112, musicDatabase62, null, (byte) 1), 2);
                                                                                    }
                                                                                    ref$BooleanRef42.element = false;
                                                                                    break;
                                                                                default:
                                                                                    Playlist playlist9 = playlist72;
                                                                                    String str5 = playlist9.playlist.browseId;
                                                                                    MutableState mutableState12 = mutableState102;
                                                                                    MusicDatabase musicDatabase7 = musicDatabase52;
                                                                                    if (str5 == null) {
                                                                                        mutableState12.setValue(null);
                                                                                        musicDatabase7.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist9, (byte) 1));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope92, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist9, mutableState12, musicDatabase7, null, (byte) 2), 2);
                                                                                    }
                                                                                    ref$BooleanRef42.element = false;
                                                                                    break;
                                                                            }
                                                                            return unit3;
                                                                        }
                                                                    };
                                                                    MenuState menuState72 = menuState7;
                                                                    boolean zChanged = gapComposer5.changed(menuState72);
                                                                    Object objRememberedValue21 = gapComposer5.rememberedValue();
                                                                    if (zChanged || objRememberedValue21 == neverEqualPolicy) {
                                                                        AutoPlaylistScreenKt$AutoPlaylistScreen$12$1 autoPlaylistScreenKt$AutoPlaylistScreen$12$1 = new AutoPlaylistScreenKt$AutoPlaylistScreen$12$1(0, menuState72, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 15);
                                                                        gapComposer5.updateRememberedValue(autoPlaylistScreenKt$AutoPlaylistScreen$12$1);
                                                                        objRememberedValue21 = autoPlaylistScreenKt$AutoPlaylistScreen$12$1;
                                                                    }
                                                                    AlbumMenuKt.CustomThumbnailMenu(function09, function010, (Function0) ((KFunction) objRememberedValue21), gapComposer5, 0);
                                                                    break;
                                                                }
                                                            default:
                                                                Composer composer4 = (Composer) obj7;
                                                                int iIntValue4 = ((Integer) obj8).intValue();
                                                                ((ColumnScopeInstance) obj6).getClass();
                                                                GapComposer gapComposer6 = (GapComposer) composer4;
                                                                if (!gapComposer6.shouldExecute(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                                    gapComposer6.skipToGroupEnd();
                                                                    break;
                                                                } else {
                                                                    boolean zChangedInstance8 = gapComposer6.changedInstance(managedActivityResultLauncher52);
                                                                    Object objRememberedValue22 = gapComposer6.rememberedValue();
                                                                    if (zChangedInstance8 || objRememberedValue22 == neverEqualPolicy) {
                                                                        objRememberedValue22 = new BackupAndRestoreKt$$ExternalSyntheticLambda4(managedActivityResultLauncher52, (byte) 2);
                                                                        gapComposer6.updateRememberedValue(objRememberedValue22);
                                                                    }
                                                                    Function0 function011 = (Function0) objRememberedValue22;
                                                                    final byte b7 = 0;
                                                                    final Playlist playlist8 = playlist7;
                                                                    final MutableState mutableState11 = mutableState10;
                                                                    final MusicDatabase musicDatabase6 = musicDatabase5;
                                                                    final CoroutineScope coroutineScope9 = coroutineScope8;
                                                                    final Ref$BooleanRef ref$BooleanRef4 = ref$BooleanRef3;
                                                                    Function0 function012 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda62
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            byte b72 = b7;
                                                                            Unit unit3 = Unit.INSTANCE;
                                                                            Ref$BooleanRef ref$BooleanRef42 = ref$BooleanRef4;
                                                                            CoroutineScope coroutineScope92 = coroutineScope9;
                                                                            switch (b72) {
                                                                                case 0:
                                                                                    Playlist playlist82 = playlist8;
                                                                                    String str4 = playlist82.playlist.browseId;
                                                                                    MutableState mutableState112 = mutableState11;
                                                                                    MusicDatabase musicDatabase62 = musicDatabase6;
                                                                                    if (str4 == null) {
                                                                                        mutableState112.setValue(null);
                                                                                        musicDatabase62.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist82, (byte) 2));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope92, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist82, mutableState112, musicDatabase62, null, (byte) 1), 2);
                                                                                    }
                                                                                    ref$BooleanRef42.element = false;
                                                                                    break;
                                                                                default:
                                                                                    Playlist playlist9 = playlist8;
                                                                                    String str5 = playlist9.playlist.browseId;
                                                                                    MutableState mutableState12 = mutableState11;
                                                                                    MusicDatabase musicDatabase7 = musicDatabase6;
                                                                                    if (str5 == null) {
                                                                                        mutableState12.setValue(null);
                                                                                        musicDatabase7.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist9, (byte) 1));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope92, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist9, mutableState12, musicDatabase7, null, (byte) 2), 2);
                                                                                    }
                                                                                    ref$BooleanRef42.element = false;
                                                                                    break;
                                                                            }
                                                                            return unit3;
                                                                        }
                                                                    };
                                                                    MenuState menuState8 = menuState7;
                                                                    boolean zChanged2 = gapComposer6.changed(menuState8);
                                                                    Object objRememberedValue23 = gapComposer6.rememberedValue();
                                                                    if (zChanged2 || objRememberedValue23 == neverEqualPolicy) {
                                                                        AutoPlaylistScreenKt$AutoPlaylistScreen$12$1 autoPlaylistScreenKt$AutoPlaylistScreen$12$12 = new AutoPlaylistScreenKt$AutoPlaylistScreen$12$1(0, menuState8, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 14);
                                                                        gapComposer6.updateRememberedValue(autoPlaylistScreenKt$AutoPlaylistScreen$12$12);
                                                                        objRememberedValue23 = autoPlaylistScreenKt$AutoPlaylistScreen$12$12;
                                                                    }
                                                                    AlbumMenuKt.CustomThumbnailMenu(function011, function012, (Function0) ((KFunction) objRememberedValue23), gapComposer6, 0);
                                                                    break;
                                                                }
                                                        }
                                                        return unit2;
                                                    }
                                                }));
                                                break;
                                            }
                                    }
                                    return unit;
                                }
                            }, biasAlignment2, gapComposer4, 3126);
                            gapComposer4.end(false);
                        } else {
                            playlist5 = playlist;
                            companion3 = companion4;
                            updater$$ExternalSyntheticLambda07 = updater$$ExternalSyntheticLambda018;
                            obj3 = obj5;
                            menuState4 = menuState5;
                            coroutineScope4 = coroutineScope5;
                            updater$$ExternalSyntheticLambda08 = updater$$ExternalSyntheticLambda017;
                            z9 = false;
                            gapComposer4.startReplaceGroup(-791978719);
                            gapComposer4.end(false);
                        }
                        gapComposer4.end(z9);
                        playlist3 = playlist5;
                        coroutineScope = coroutineScope4;
                        updater$$ExternalSyntheticLambda05 = updater$$ExternalSyntheticLambda0;
                        updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda03;
                        gapComposer3 = gapComposer4;
                        z8 = z9;
                        obj2 = obj3;
                        companion = companion3;
                        z5 = true;
                        menuState = menuState4;
                    } else {
                        final Playlist playlist6 = playlist2;
                        updater$$ExternalSyntheticLambda07 = updater$$ExternalSyntheticLambda02;
                        updater$$ExternalSyntheticLambda08 = updater$$ExternalSyntheticLambda04;
                        ManagedActivityResultLauncher managedActivityResultLauncher4 = managedActivityResultLauncher;
                        final MutableState mutableState8 = mutableState2;
                        final MusicDatabase musicDatabase4 = musicDatabase;
                        boolean z13 = z4;
                        GapComposer gapComposer5 = gapComposer2;
                        gapComposer5.startReplaceGroup(-800068975);
                        Modifier modifierM151size3ABfNKs2 = SizeKt.m151size3ABfNKs(companion4, 240.0f);
                        if (UiStyleKt.isGlassStyle(gapComposer5)) {
                            gapComposer5.startReplaceGroup(1775309643);
                            solidColor2 = GlassComponentsKt.glassRim(gapComposer5);
                            gapComposer5.end(z13);
                            biasAlignment = biasAlignment2;
                            managedActivityResultLauncher2 = managedActivityResultLauncher4;
                        } else {
                            gapComposer5.startReplaceGroup(1775310197);
                            biasAlignment = biasAlignment2;
                            managedActivityResultLauncher2 = managedActivityResultLauncher4;
                            solidColor2 = new SolidColor(CardKt.getColorScheme(gapComposer5).outlineVariant);
                            gapComposer5.end(false);
                        }
                        Modifier modifierM43borderziNgDLE2 = ImageKt.m43borderziNgDLE(modifierM151size3ABfNKs2, 1.0f, solidColor2, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(UiStyleKt.m1516styledRadiusi1RSzL4(24.0f, 8.0f, gapComposer5)));
                        RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(UiStyleKt.m1516styledRadiusi1RSzL4(24.0f, 8.0f, gapComposer5));
                        ComposableLambdaImpl composableLambdaImplRememberComposableLambda3 = Expect_jvmKt.rememberComposableLambda(-1503059355, new MainActivity$$ExternalSyntheticLambda1((Object) mutableState4, (Object) playlist6, (byte) 28), gapComposer5);
                        Object obj6 = obj;
                        SurfaceKt.m337SurfaceT9BRK9s(modifierM43borderziNgDLE2, roundedCornerShapeM185RoundedCornerShape0680j_42, 0L, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, composableLambdaImplRememberComposableLambda3, gapComposer5, 12582912, 124);
                        if (z) {
                            gapComposer5.startReplaceGroup(-799298532);
                            final byte b3 = 1;
                            updater$$ExternalSyntheticLambda05 = updater$$ExternalSyntheticLambda0;
                            companion = companion4;
                            final ManagedActivityResultLauncher managedActivityResultLauncher5 = managedActivityResultLauncher2;
                            updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda03;
                            obj2 = obj6;
                            Function0 function09 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b32 = b3;
                                    Unit unit = Unit.INSTANCE;
                                    MutableState mutableState82 = mutableState8;
                                    switch (b32) {
                                        case 0:
                                            final Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                                            if (!ref$BooleanRef2.element) {
                                                mutableState82.setValue(Boolean.TRUE);
                                                break;
                                            } else {
                                                final byte b4 = 0;
                                                final ManagedActivityResultLauncher managedActivityResultLauncher42 = managedActivityResultLauncher5;
                                                final MenuState menuState6 = menuState5;
                                                final Playlist playlist62 = playlist6;
                                                final MutableState mutableState9 = mutableState4;
                                                final MusicDatabase musicDatabase42 = musicDatabase4;
                                                final CoroutineScope coroutineScope7 = coroutineScope5;
                                                menuState6.show(new ComposableLambdaImpl(true, 935703962, new Function3() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda58
                                                    @Override // kotlin.jvm.functions.Function3
                                                    public final Object invoke(Object obj62, Object obj7, Object obj8) {
                                                        byte b52 = b4;
                                                        Unit unit2 = Unit.INSTANCE;
                                                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                        ManagedActivityResultLauncher managedActivityResultLauncher52 = managedActivityResultLauncher42;
                                                        switch (b52) {
                                                            case 0:
                                                                Composer composer3 = (Composer) obj7;
                                                                int iIntValue3 = ((Integer) obj8).intValue();
                                                                ((ColumnScopeInstance) obj62).getClass();
                                                                GapComposer gapComposer52 = (GapComposer) composer3;
                                                                if (!gapComposer52.shouldExecute(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                                    gapComposer52.skipToGroupEnd();
                                                                    break;
                                                                } else {
                                                                    boolean zChangedInstance7 = gapComposer52.changedInstance(managedActivityResultLauncher52);
                                                                    Object objRememberedValue20 = gapComposer52.rememberedValue();
                                                                    if (zChangedInstance7 || objRememberedValue20 == neverEqualPolicy) {
                                                                        objRememberedValue20 = new BackupAndRestoreKt$$ExternalSyntheticLambda4(managedActivityResultLauncher52, (byte) 3);
                                                                        gapComposer52.updateRememberedValue(objRememberedValue20);
                                                                    }
                                                                    Function0 function092 = (Function0) objRememberedValue20;
                                                                    final byte b6 = 1;
                                                                    final Playlist playlist72 = playlist62;
                                                                    final MutableState mutableState102 = mutableState9;
                                                                    final MusicDatabase musicDatabase52 = musicDatabase42;
                                                                    final CoroutineScope coroutineScope82 = coroutineScope7;
                                                                    final Ref$BooleanRef ref$BooleanRef32 = ref$BooleanRef2;
                                                                    Function0 function010 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda62
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            byte b72 = b6;
                                                                            Unit unit3 = Unit.INSTANCE;
                                                                            Ref$BooleanRef ref$BooleanRef42 = ref$BooleanRef32;
                                                                            CoroutineScope coroutineScope92 = coroutineScope82;
                                                                            switch (b72) {
                                                                                case 0:
                                                                                    Playlist playlist82 = playlist72;
                                                                                    String str4 = playlist82.playlist.browseId;
                                                                                    MutableState mutableState112 = mutableState102;
                                                                                    MusicDatabase musicDatabase62 = musicDatabase52;
                                                                                    if (str4 == null) {
                                                                                        mutableState112.setValue(null);
                                                                                        musicDatabase62.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist82, (byte) 2));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope92, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist82, mutableState112, musicDatabase62, null, (byte) 1), 2);
                                                                                    }
                                                                                    ref$BooleanRef42.element = false;
                                                                                    break;
                                                                                default:
                                                                                    Playlist playlist9 = playlist72;
                                                                                    String str5 = playlist9.playlist.browseId;
                                                                                    MutableState mutableState12 = mutableState102;
                                                                                    MusicDatabase musicDatabase7 = musicDatabase52;
                                                                                    if (str5 == null) {
                                                                                        mutableState12.setValue(null);
                                                                                        musicDatabase7.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist9, (byte) 1));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope92, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist9, mutableState12, musicDatabase7, null, (byte) 2), 2);
                                                                                    }
                                                                                    ref$BooleanRef42.element = false;
                                                                                    break;
                                                                            }
                                                                            return unit3;
                                                                        }
                                                                    };
                                                                    MenuState menuState72 = menuState6;
                                                                    boolean zChanged = gapComposer52.changed(menuState72);
                                                                    Object objRememberedValue21 = gapComposer52.rememberedValue();
                                                                    if (zChanged || objRememberedValue21 == neverEqualPolicy) {
                                                                        AutoPlaylistScreenKt$AutoPlaylistScreen$12$1 autoPlaylistScreenKt$AutoPlaylistScreen$12$1 = new AutoPlaylistScreenKt$AutoPlaylistScreen$12$1(0, menuState72, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 15);
                                                                        gapComposer52.updateRememberedValue(autoPlaylistScreenKt$AutoPlaylistScreen$12$1);
                                                                        objRememberedValue21 = autoPlaylistScreenKt$AutoPlaylistScreen$12$1;
                                                                    }
                                                                    AlbumMenuKt.CustomThumbnailMenu(function092, function010, (Function0) ((KFunction) objRememberedValue21), gapComposer52, 0);
                                                                    break;
                                                                }
                                                            default:
                                                                Composer composer4 = (Composer) obj7;
                                                                int iIntValue4 = ((Integer) obj8).intValue();
                                                                ((ColumnScopeInstance) obj62).getClass();
                                                                GapComposer gapComposer6 = (GapComposer) composer4;
                                                                if (!gapComposer6.shouldExecute(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                                    gapComposer6.skipToGroupEnd();
                                                                    break;
                                                                } else {
                                                                    boolean zChangedInstance8 = gapComposer6.changedInstance(managedActivityResultLauncher52);
                                                                    Object objRememberedValue22 = gapComposer6.rememberedValue();
                                                                    if (zChangedInstance8 || objRememberedValue22 == neverEqualPolicy) {
                                                                        objRememberedValue22 = new BackupAndRestoreKt$$ExternalSyntheticLambda4(managedActivityResultLauncher52, (byte) 2);
                                                                        gapComposer6.updateRememberedValue(objRememberedValue22);
                                                                    }
                                                                    Function0 function011 = (Function0) objRememberedValue22;
                                                                    final byte b7 = 0;
                                                                    final Playlist playlist8 = playlist62;
                                                                    final MutableState mutableState11 = mutableState9;
                                                                    final MusicDatabase musicDatabase6 = musicDatabase42;
                                                                    final CoroutineScope coroutineScope9 = coroutineScope7;
                                                                    final Ref$BooleanRef ref$BooleanRef4 = ref$BooleanRef2;
                                                                    Function0 function012 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda62
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            byte b72 = b7;
                                                                            Unit unit3 = Unit.INSTANCE;
                                                                            Ref$BooleanRef ref$BooleanRef42 = ref$BooleanRef4;
                                                                            CoroutineScope coroutineScope92 = coroutineScope9;
                                                                            switch (b72) {
                                                                                case 0:
                                                                                    Playlist playlist82 = playlist8;
                                                                                    String str4 = playlist82.playlist.browseId;
                                                                                    MutableState mutableState112 = mutableState11;
                                                                                    MusicDatabase musicDatabase62 = musicDatabase6;
                                                                                    if (str4 == null) {
                                                                                        mutableState112.setValue(null);
                                                                                        musicDatabase62.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist82, (byte) 2));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope92, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist82, mutableState112, musicDatabase62, null, (byte) 1), 2);
                                                                                    }
                                                                                    ref$BooleanRef42.element = false;
                                                                                    break;
                                                                                default:
                                                                                    Playlist playlist9 = playlist8;
                                                                                    String str5 = playlist9.playlist.browseId;
                                                                                    MutableState mutableState12 = mutableState11;
                                                                                    MusicDatabase musicDatabase7 = musicDatabase6;
                                                                                    if (str5 == null) {
                                                                                        mutableState12.setValue(null);
                                                                                        musicDatabase7.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist9, (byte) 1));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope92, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist9, mutableState12, musicDatabase7, null, (byte) 2), 2);
                                                                                    }
                                                                                    ref$BooleanRef42.element = false;
                                                                                    break;
                                                                            }
                                                                            return unit3;
                                                                        }
                                                                    };
                                                                    MenuState menuState8 = menuState6;
                                                                    boolean zChanged2 = gapComposer6.changed(menuState8);
                                                                    Object objRememberedValue23 = gapComposer6.rememberedValue();
                                                                    if (zChanged2 || objRememberedValue23 == neverEqualPolicy) {
                                                                        AutoPlaylistScreenKt$AutoPlaylistScreen$12$1 autoPlaylistScreenKt$AutoPlaylistScreen$12$12 = new AutoPlaylistScreenKt$AutoPlaylistScreen$12$1(0, menuState8, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 14);
                                                                        gapComposer6.updateRememberedValue(autoPlaylistScreenKt$AutoPlaylistScreen$12$12);
                                                                        objRememberedValue23 = autoPlaylistScreenKt$AutoPlaylistScreen$12$12;
                                                                    }
                                                                    AlbumMenuKt.CustomThumbnailMenu(function011, function012, (Function0) ((KFunction) objRememberedValue23), gapComposer6, 0);
                                                                    break;
                                                                }
                                                        }
                                                        return unit2;
                                                    }
                                                }));
                                                break;
                                            }
                                        default:
                                            final Ref$BooleanRef ref$BooleanRef3 = ref$BooleanRef;
                                            if (!ref$BooleanRef3.element) {
                                                mutableState82.setValue(Boolean.TRUE);
                                                break;
                                            } else {
                                                final byte b5 = 1;
                                                final ManagedActivityResultLauncher managedActivityResultLauncher52 = managedActivityResultLauncher5;
                                                final MenuState menuState7 = menuState5;
                                                final Playlist playlist7 = playlist6;
                                                final MutableState mutableState10 = mutableState4;
                                                final MusicDatabase musicDatabase5 = musicDatabase4;
                                                final CoroutineScope coroutineScope8 = coroutineScope5;
                                                menuState7.show(new ComposableLambdaImpl(true, -399953990, new Function3() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda58
                                                    @Override // kotlin.jvm.functions.Function3
                                                    public final Object invoke(Object obj62, Object obj7, Object obj8) {
                                                        byte b52 = b5;
                                                        Unit unit2 = Unit.INSTANCE;
                                                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                        ManagedActivityResultLauncher managedActivityResultLauncher522 = managedActivityResultLauncher52;
                                                        switch (b52) {
                                                            case 0:
                                                                Composer composer3 = (Composer) obj7;
                                                                int iIntValue3 = ((Integer) obj8).intValue();
                                                                ((ColumnScopeInstance) obj62).getClass();
                                                                GapComposer gapComposer52 = (GapComposer) composer3;
                                                                if (!gapComposer52.shouldExecute(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                                    gapComposer52.skipToGroupEnd();
                                                                    break;
                                                                } else {
                                                                    boolean zChangedInstance7 = gapComposer52.changedInstance(managedActivityResultLauncher522);
                                                                    Object objRememberedValue20 = gapComposer52.rememberedValue();
                                                                    if (zChangedInstance7 || objRememberedValue20 == neverEqualPolicy) {
                                                                        objRememberedValue20 = new BackupAndRestoreKt$$ExternalSyntheticLambda4(managedActivityResultLauncher522, (byte) 3);
                                                                        gapComposer52.updateRememberedValue(objRememberedValue20);
                                                                    }
                                                                    Function0 function092 = (Function0) objRememberedValue20;
                                                                    final byte b6 = 1;
                                                                    final Playlist playlist72 = playlist7;
                                                                    final MutableState mutableState102 = mutableState10;
                                                                    final MusicDatabase musicDatabase52 = musicDatabase5;
                                                                    final CoroutineScope coroutineScope82 = coroutineScope8;
                                                                    final Ref$BooleanRef ref$BooleanRef32 = ref$BooleanRef3;
                                                                    Function0 function010 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda62
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            byte b72 = b6;
                                                                            Unit unit3 = Unit.INSTANCE;
                                                                            Ref$BooleanRef ref$BooleanRef42 = ref$BooleanRef32;
                                                                            CoroutineScope coroutineScope92 = coroutineScope82;
                                                                            switch (b72) {
                                                                                case 0:
                                                                                    Playlist playlist82 = playlist72;
                                                                                    String str4 = playlist82.playlist.browseId;
                                                                                    MutableState mutableState112 = mutableState102;
                                                                                    MusicDatabase musicDatabase62 = musicDatabase52;
                                                                                    if (str4 == null) {
                                                                                        mutableState112.setValue(null);
                                                                                        musicDatabase62.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist82, (byte) 2));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope92, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist82, mutableState112, musicDatabase62, null, (byte) 1), 2);
                                                                                    }
                                                                                    ref$BooleanRef42.element = false;
                                                                                    break;
                                                                                default:
                                                                                    Playlist playlist9 = playlist72;
                                                                                    String str5 = playlist9.playlist.browseId;
                                                                                    MutableState mutableState12 = mutableState102;
                                                                                    MusicDatabase musicDatabase7 = musicDatabase52;
                                                                                    if (str5 == null) {
                                                                                        mutableState12.setValue(null);
                                                                                        musicDatabase7.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist9, (byte) 1));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope92, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist9, mutableState12, musicDatabase7, null, (byte) 2), 2);
                                                                                    }
                                                                                    ref$BooleanRef42.element = false;
                                                                                    break;
                                                                            }
                                                                            return unit3;
                                                                        }
                                                                    };
                                                                    MenuState menuState72 = menuState7;
                                                                    boolean zChanged = gapComposer52.changed(menuState72);
                                                                    Object objRememberedValue21 = gapComposer52.rememberedValue();
                                                                    if (zChanged || objRememberedValue21 == neverEqualPolicy) {
                                                                        AutoPlaylistScreenKt$AutoPlaylistScreen$12$1 autoPlaylistScreenKt$AutoPlaylistScreen$12$1 = new AutoPlaylistScreenKt$AutoPlaylistScreen$12$1(0, menuState72, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 15);
                                                                        gapComposer52.updateRememberedValue(autoPlaylistScreenKt$AutoPlaylistScreen$12$1);
                                                                        objRememberedValue21 = autoPlaylistScreenKt$AutoPlaylistScreen$12$1;
                                                                    }
                                                                    AlbumMenuKt.CustomThumbnailMenu(function092, function010, (Function0) ((KFunction) objRememberedValue21), gapComposer52, 0);
                                                                    break;
                                                                }
                                                            default:
                                                                Composer composer4 = (Composer) obj7;
                                                                int iIntValue4 = ((Integer) obj8).intValue();
                                                                ((ColumnScopeInstance) obj62).getClass();
                                                                GapComposer gapComposer6 = (GapComposer) composer4;
                                                                if (!gapComposer6.shouldExecute(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                                    gapComposer6.skipToGroupEnd();
                                                                    break;
                                                                } else {
                                                                    boolean zChangedInstance8 = gapComposer6.changedInstance(managedActivityResultLauncher522);
                                                                    Object objRememberedValue22 = gapComposer6.rememberedValue();
                                                                    if (zChangedInstance8 || objRememberedValue22 == neverEqualPolicy) {
                                                                        objRememberedValue22 = new BackupAndRestoreKt$$ExternalSyntheticLambda4(managedActivityResultLauncher522, (byte) 2);
                                                                        gapComposer6.updateRememberedValue(objRememberedValue22);
                                                                    }
                                                                    Function0 function011 = (Function0) objRememberedValue22;
                                                                    final byte b7 = 0;
                                                                    final Playlist playlist8 = playlist7;
                                                                    final MutableState mutableState11 = mutableState10;
                                                                    final MusicDatabase musicDatabase6 = musicDatabase5;
                                                                    final CoroutineScope coroutineScope9 = coroutineScope8;
                                                                    final Ref$BooleanRef ref$BooleanRef4 = ref$BooleanRef3;
                                                                    Function0 function012 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda62
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            byte b72 = b7;
                                                                            Unit unit3 = Unit.INSTANCE;
                                                                            Ref$BooleanRef ref$BooleanRef42 = ref$BooleanRef4;
                                                                            CoroutineScope coroutineScope92 = coroutineScope9;
                                                                            switch (b72) {
                                                                                case 0:
                                                                                    Playlist playlist82 = playlist8;
                                                                                    String str4 = playlist82.playlist.browseId;
                                                                                    MutableState mutableState112 = mutableState11;
                                                                                    MusicDatabase musicDatabase62 = musicDatabase6;
                                                                                    if (str4 == null) {
                                                                                        mutableState112.setValue(null);
                                                                                        musicDatabase62.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist82, (byte) 2));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope92, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist82, mutableState112, musicDatabase62, null, (byte) 1), 2);
                                                                                    }
                                                                                    ref$BooleanRef42.element = false;
                                                                                    break;
                                                                                default:
                                                                                    Playlist playlist9 = playlist8;
                                                                                    String str5 = playlist9.playlist.browseId;
                                                                                    MutableState mutableState12 = mutableState11;
                                                                                    MusicDatabase musicDatabase7 = musicDatabase6;
                                                                                    if (str5 == null) {
                                                                                        mutableState12.setValue(null);
                                                                                        musicDatabase7.query(new PlaylistMenuKt$$ExternalSyntheticLambda25(playlist9, (byte) 1));
                                                                                    } else {
                                                                                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                                                                        AwaitKt.launch$default(coroutineScope92, DefaultIoScheduler.INSTANCE, null, new PlaylistMenuKt$PlaylistMenu$1$1(playlist9, mutableState12, musicDatabase7, null, (byte) 2), 2);
                                                                                    }
                                                                                    ref$BooleanRef42.element = false;
                                                                                    break;
                                                                            }
                                                                            return unit3;
                                                                        }
                                                                    };
                                                                    MenuState menuState8 = menuState7;
                                                                    boolean zChanged2 = gapComposer6.changed(menuState8);
                                                                    Object objRememberedValue23 = gapComposer6.rememberedValue();
                                                                    if (zChanged2 || objRememberedValue23 == neverEqualPolicy) {
                                                                        AutoPlaylistScreenKt$AutoPlaylistScreen$12$1 autoPlaylistScreenKt$AutoPlaylistScreen$12$12 = new AutoPlaylistScreenKt$AutoPlaylistScreen$12$1(0, menuState8, MenuState.class, "dismiss", "dismiss()V", 0, (byte) 14);
                                                                        gapComposer6.updateRememberedValue(autoPlaylistScreenKt$AutoPlaylistScreen$12$12);
                                                                        objRememberedValue23 = autoPlaylistScreenKt$AutoPlaylistScreen$12$12;
                                                                    }
                                                                    AlbumMenuKt.CustomThumbnailMenu(function011, function012, (Function0) ((KFunction) objRememberedValue23), gapComposer6, 0);
                                                                    break;
                                                                }
                                                        }
                                                        return unit2;
                                                    }
                                                }));
                                                break;
                                            }
                                    }
                                    return unit;
                                }
                            };
                            playlist3 = playlist6;
                            coroutineScope = coroutineScope5;
                            menuState = menuState5;
                            MenuKt.OverlayEditButton(function09, biasAlignment, gapComposer5, 3126);
                            z7 = false;
                            gapComposer5.end(false);
                        } else {
                            playlist3 = playlist6;
                            coroutineScope = coroutineScope5;
                            updater$$ExternalSyntheticLambda05 = updater$$ExternalSyntheticLambda0;
                            updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda03;
                            companion = companion4;
                            z7 = false;
                            obj2 = obj6;
                            menuState = menuState5;
                            gapComposer5.startReplaceGroup(-796411967);
                            gapComposer5.end(false);
                        }
                        gapComposer5.end(z7);
                        gapComposer3 = gapComposer5;
                        z5 = true;
                        z8 = z7;
                    }
                    f3 = 24.0f;
                    composer2 = gapComposer3;
                    r8 = z8;
                } else {
                    boolean z14 = z4;
                    updater$$ExternalSyntheticLambda05 = updater$$ExternalSyntheticLambda0;
                    updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda03;
                    playlist3 = playlist2;
                    updater$$ExternalSyntheticLambda07 = updater$$ExternalSyntheticLambda02;
                    updater$$ExternalSyntheticLambda08 = updater$$ExternalSyntheticLambda04;
                    obj2 = obj;
                    menuState = menuState5;
                    coroutineScope = coroutineScope5;
                    companion = companion4;
                    GapComposer gapComposer6 = gapComposer2;
                    gapComposer6.startReplaceGroup(-801238605);
                    Modifier modifierM151size3ABfNKs3 = SizeKt.m151size3ABfNKs(companion, 240.0f);
                    if (UiStyleKt.isGlassStyle(gapComposer6)) {
                        gapComposer6.startReplaceGroup(1775274667);
                        solidColor = GlassComponentsKt.glassRim(gapComposer6);
                    } else {
                        gapComposer6.startReplaceGroup(1775275221);
                        solidColor = new SolidColor(CardKt.getColorScheme(gapComposer6).outlineVariant);
                    }
                    gapComposer6.end(z14);
                    f3 = 24.0f;
                    SurfaceKt.m337SurfaceT9BRK9s(ImageKt.m43borderziNgDLE(modifierM151size3ABfNKs3, 1.0f, solidColor, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(UiStyleKt.m1516styledRadiusi1RSzL4(24.0f, 8.0f, gapComposer6))), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(UiStyleKt.m1516styledRadiusi1RSzL4(24.0f, 8.0f, gapComposer6)), CardKt.getColorScheme(gapComposer6).surfaceVariant, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, TopPlaylistScreenKt.f392lambda$1701036626, gapComposer6, 12582912, 120);
                    GapComposer gapComposer7 = gapComposer6;
                    gapComposer7.end(z14);
                    z5 = true;
                    composer2 = gapComposer7;
                    r8 = z14;
                }
                composer2.end(z5);
                TextKt.m352TextNvy7gAk(playlistEntity.name, OffsetKt.m137paddingVpY3zN4$default(companion, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 2), 0L, 0L, null, null, null, 0L, new TextAlign(5), 0L, 2, false, 2, 0, CardKt.getTypography(composer2).headlineMedium, composer2, 48, 24960, 109564);
                OffsetKt.Spacer(composer2, SizeKt.m145height3ABfNKs(companion, 8.0f));
                iIntValue = playlist3.songCount;
                if (iIntValue == 0 && (num = playlistEntity.remoteSongCount) != null) {
                    iIntValue = num.intValue();
                }
                String strPluralStringResource = MathKt.pluralStringResource(R.plurals.n_song, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, composer2);
                strMakeTimeString = iIntValue2 <= 0 ? UtilsKt.makeTimeString(Long.valueOf(iIntValue2 * 1000)) : null;
                StringBuilder sbM = Format$$ExternalSyntheticOutline0.m(strPluralStringResource);
                if (strMakeTimeString != null) {
                    sbM.append(ServerSentEventKt.SPACE);
                    sbM.append(strMakeTimeString);
                }
                TextKt.m352TextNvy7gAk(sbM.toString(), null, CardKt.getColorScheme(composer2).onSurfaceVariant, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, CardKt.getTypography(composer2).bodySmall, composer2, 0, 0, 131066);
                artist = playlistItem == null ? playlistItem.author : null;
                if (artist == null) {
                    composer2.startReplaceGroup(160543047);
                    OffsetKt.Spacer(composer2, SizeKt.m145height3ABfNKs(companion, 4.0f));
                    Arrangement$SpacedAligned arrangement$SpacedAligned = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                    boolean zChangedInstance7 = composer2.changedInstance(artist) | composer2.changedInstance(navHostController3);
                    Object objRememberedValue20 = composer2.rememberedValue();
                    if (zChangedInstance7 || objRememberedValue20 == obj2) {
                        objRememberedValue20 = new LocalPlaylistScreenKt$$ExternalSyntheticLambda44(artist, navHostController3, r8);
                        composer2.updateRememberedValue(objRememberedValue20);
                    }
                    Modifier modifierM48combinedClickablehoGz1lA$default = ImageKt.m48combinedClickablehoGz1lA$default(companion, r8, null, (Function0) objRememberedValue20, 255);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$SpacedAligned, vertical, composer2, 54);
                    int iHashCode3 = Long.hashCode(composer2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = composer2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(composer2, modifierM48combinedClickablehoGz1lA$default);
                    composer2.startReusableNode();
                    if (composer2.inserting) {
                        composer2.createNode(textKt$$ExternalSyntheticLambda3);
                    } else {
                        composer2.useNode();
                    }
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda019 = updater$$ExternalSyntheticLambda08;
                    Stack.m390setimpl(composer2, rowMeasurePolicy, updater$$ExternalSyntheticLambda019);
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda020 = updater$$ExternalSyntheticLambda05;
                    Stack.m390setimpl(composer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda020);
                    updater$$ExternalSyntheticLambda09 = updater$$ExternalSyntheticLambda06;
                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, (GapComposer) composer2, updater$$ExternalSyntheticLambda09, (GapComposer) composer2);
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda021 = updater$$ExternalSyntheticLambda07;
                    Stack.m390setimpl(composer2, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda021);
                    if (playlistItem.authorAvatarUrl != null) {
                        composer2.startReplaceGroup(-389826086);
                        String str4 = playlistItem.authorAvatarUrl;
                        Modifier modifierClip = ClipKt.clip(SizeKt.m151size3ABfNKs(companion, f3), RoundedCornerShapeKt.CircleShape);
                        ContentScale$Companion$Fit$1 contentScale$Companion$Fit$1 = ContentScale.Companion.Crop;
                        menuState2 = menuState;
                        coroutineScope2 = coroutineScope;
                        updater$$ExternalSyntheticLambda012 = updater$$ExternalSyntheticLambda021;
                        updater$$ExternalSyntheticLambda011 = updater$$ExternalSyntheticLambda019;
                        updater$$ExternalSyntheticLambda010 = updater$$ExternalSyntheticLambda020;
                        f5 = CropImageView.DEFAULT_ASPECT_RATIO;
                        i3 = 2;
                        str = null;
                        AsyncImageKt.m849AsyncImage10Xjiaw(str4, modifierClip, contentScale$Companion$Fit$1, composer2, 1572912, 1976);
                        composer2.end(r8);
                    } else {
                        updater$$ExternalSyntheticLambda011 = updater$$ExternalSyntheticLambda019;
                        updater$$ExternalSyntheticLambda010 = updater$$ExternalSyntheticLambda020;
                        updater$$ExternalSyntheticLambda012 = updater$$ExternalSyntheticLambda021;
                        menuState2 = menuState;
                        coroutineScope2 = coroutineScope;
                        f5 = CropImageView.DEFAULT_ASPECT_RATIO;
                        i3 = 2;
                        str = null;
                        composer2.startReplaceGroup(-389447855);
                        composer2.end(r8);
                    }
                    playlistItem2 = playlistItem;
                    vertical = vertical;
                    f4 = 4.0f;
                    TextKt.m352TextNvy7gAk(artist.name, null, CardKt.getColorScheme(composer2).primary, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, CardKt.getTypography(composer2).bodyMedium, composer2, 0, 0, 131066);
                    composer2.end(true);
                    composer2.end(r8);
                } else {
                    coroutineScope2 = coroutineScope;
                    playlistItem2 = playlistItem;
                    f4 = 4.0f;
                    updater$$ExternalSyntheticLambda09 = updater$$ExternalSyntheticLambda06;
                    updater$$ExternalSyntheticLambda010 = updater$$ExternalSyntheticLambda05;
                    updater$$ExternalSyntheticLambda011 = updater$$ExternalSyntheticLambda08;
                    updater$$ExternalSyntheticLambda012 = updater$$ExternalSyntheticLambda07;
                    str = null;
                    i3 = 2;
                    menuState2 = menuState;
                    f5 = CropImageView.DEFAULT_ASPECT_RATIO;
                    composer2.startReplaceGroup(161761595);
                    composer2.end(r8);
                }
                str2 = playlistItem2 == null ? playlistItem2.description : str;
                if (str2 != null || StringsKt.isBlank(str2)) {
                    vertical2 = vertical;
                    composer2.startReplaceGroup(162102843);
                    composer2.end(r8);
                } else {
                    composer2.startReplaceGroup(161866437);
                    OffsetKt.Spacer(composer2, SizeKt.m145height3ABfNKs(companion, f4));
                    vertical2 = vertical;
                    DialogKt.ExpandableText(str2, null, OffsetKt.m137paddingVpY3zN4$default(companion, f5, f5, i3), composer2, 3456, 2);
                    composer2.end(r8);
                }
                OffsetKt.Spacer(composer2, SizeKt.m145height3ABfNKs(companion, 24.0f));
                Modifier modifierM137paddingVpY3zN4$default = OffsetKt.m137paddingVpY3zN4$default(SizeKt.fillMaxWidth(companion, 1.0f), f5, f5, i3);
                RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5)), vertical2, composer2, 54);
                int iHashCode4 = Long.hashCode(composer2.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = composer2.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier4 = ZIndexModifierKt.materializeModifier(composer2, modifierM137paddingVpY3zN4$default);
                composer2.startReusableNode();
                if (composer2.inserting) {
                    composer2.useNode();
                } else {
                    composer2.createNode(textKt$$ExternalSyntheticLambda3);
                }
                Stack.m390setimpl(composer2, rowMeasurePolicy2, updater$$ExternalSyntheticLambda011);
                Stack.m390setimpl(composer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, updater$$ExternalSyntheticLambda010);
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode4, (GapComposer) composer2, updater$$ExternalSyntheticLambda09, (GapComposer) composer2);
                Stack.m390setimpl(composer2, modifierMaterializeModifier4, updater$$ExternalSyntheticLambda012);
                RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_43 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(UiStyleKt.m1516styledRadiusi1RSzL4(50.0f, 8.0f, composer2));
                if (UiStyleKt.isGlassStyle(composer2)) {
                    composer2.startReplaceGroup(-269806418);
                    composer2.end(r8);
                    j = 0;
                } else {
                    composer2.startReplaceGroup(-269808082);
                    long jGlassFill = GlassComponentsKt.glassFill(r8, composer2, 1);
                    composer2.end(r8);
                    j = jGlassFill;
                }
                if (UiStyleKt.isGlassStyle(composer2)) {
                    composer2.startReplaceGroup(-269801633);
                    borderStrokeM38BorderStrokecXLIe8U = ImageKt.m38BorderStrokecXLIe8U(CardKt.getColorScheme(composer2).outlineVariant, 1.0f);
                } else {
                    composer2.startReplaceGroup(-269803711);
                    borderStrokeM38BorderStrokecXLIe8U = new BorderStroke(1.0f, GlassComponentsKt.glassRim(composer2));
                }
                composer2.end(r8);
                BorderStroke borderStroke = borderStrokeM38BorderStrokecXLIe8U;
                Modifier modifierPressScale = DialogKt.pressScale(SizeKt.m151size3ABfNKs(companion, 48.0f), 0.96f);
                int i8 = i4 & 14;
                int i9 = i2;
                zChangedInstance3 = composer2.changedInstance(playerConnection2) | (i8 != 4 ? true : r8) | (i9 == 32 ? r8 : true);
                objRememberedValue10 = composer2.rememberedValue();
                if (!zChangedInstance3 || objRememberedValue10 == obj2) {
                    playlist4 = playlist;
                    list3 = list;
                    objRememberedValue10 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda45
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = r8;
                            Unit unit = Unit.INSTANCE;
                            List list4 = list3;
                            Playlist playlist7 = playlist4;
                            PlayerConnection playerConnection4 = playerConnection2;
                            switch (b4) {
                                case 0:
                                    String str5 = playlist7.playlist.name;
                                    List listShuffled = CollectionsKt__IterablesKt.shuffled(list4);
                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listShuffled, 10));
                                    ArrayList arrayList2 = (ArrayList) listShuffled;
                                    int size3 = arrayList2.size();
                                    int i10 = 0;
                                    while (i10 < size3) {
                                        Object obj7 = arrayList2.get(i10);
                                        i10++;
                                        arrayList.add(UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(((PlaylistSong) obj7).song)));
                                    }
                                    playerConnection4.playQueue(new ListQueue(str5, arrayList, 0, 0L, 12, null));
                                    break;
                                default:
                                    String str6 = playlist7.playlist.name;
                                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                                    Iterator it = list4.iterator();
                                    while (it.hasNext()) {
                                        arrayList3.add(UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(((PlaylistSong) it.next()).song)));
                                    }
                                    playerConnection4.playQueue(new ListQueue(str6, arrayList3, 0, 0L, 12, null));
                                    break;
                            }
                            return unit;
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                } else {
                    playlist4 = playlist;
                    list3 = list;
                }
                r26 = composer2;
                SurfaceKt.m339Surfaceo_FOJdg((Function0) objRememberedValue10, modifierPressScale, false, roundedCornerShapeM185RoundedCornerShape0680j_43, j, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, borderStroke, null, TopPlaylistScreenKt.f385lambda$1251647144, r26, 0, 740);
                if (UiStyleKt.isGlassStyle(r26)) {
                    r26.startReplaceGroup(-269766678);
                    long j4 = CardKt.getColorScheme(r26).primary;
                    r26.end(r8);
                    j2 = j4;
                } else {
                    r26.startReplaceGroup(-269768050);
                    r26.end(r8);
                    j2 = 0;
                }
                RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_44 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(UiStyleKt.m1516styledRadiusi1RSzL4(50.0f, 8.0f, r26));
                Modifier modifierPressScale2 = DialogKt.pressScale(SizeKt.m145height3ABfNKs(new LayoutWeightElement(1.0f, true), 48.0f), 0.96f);
                if (UiStyleKt.isGlassStyle(r26)) {
                    r26.startReplaceGroup(-269760021);
                    r26.end(r8);
                    companion2 = companion;
                } else {
                    r26.startReplaceGroup(-269761368);
                    ?? M1481glassTintedFNF3uiM = GlassComponentsKt.m1481glassTintedFNF3uiM(companion, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(UiStyleKt.m1516styledRadiusi1RSzL4(50.0f, 8.0f, r26)), r26);
                    r26.end(r8);
                    companion2 = M1481glassTintedFNF3uiM;
                }
                Modifier modifierThen = modifierPressScale2.then(companion2);
                zChangedInstance4 = r26.changedInstance(playerConnection2) | (i8 != 4 ? true : r8) | (i9 == 32 ? r8 : true);
                objRememberedValue11 = r26.rememberedValue();
                if (!zChangedInstance4 || objRememberedValue11 == obj2) {
                    final byte b4 = 1;
                    objRememberedValue11 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda45
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b42 = b4;
                            Unit unit = Unit.INSTANCE;
                            List list4 = list3;
                            Playlist playlist7 = playlist4;
                            PlayerConnection playerConnection4 = playerConnection2;
                            switch (b42) {
                                case 0:
                                    String str5 = playlist7.playlist.name;
                                    List listShuffled = CollectionsKt__IterablesKt.shuffled(list4);
                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listShuffled, 10));
                                    ArrayList arrayList2 = (ArrayList) listShuffled;
                                    int size3 = arrayList2.size();
                                    int i10 = 0;
                                    while (i10 < size3) {
                                        Object obj7 = arrayList2.get(i10);
                                        i10++;
                                        arrayList.add(UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(((PlaylistSong) obj7).song)));
                                    }
                                    playerConnection4.playQueue(new ListQueue(str5, arrayList, 0, 0L, 12, null));
                                    break;
                                default:
                                    String str6 = playlist7.playlist.name;
                                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                                    Iterator it = list4.iterator();
                                    while (it.hasNext()) {
                                        arrayList3.add(UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(((PlaylistSong) it.next()).song)));
                                    }
                                    playerConnection4.playQueue(new ListQueue(str6, arrayList3, 0, 0L, 12, null));
                                    break;
                            }
                            return unit;
                        }
                    };
                    r26.updateRememberedValue(objRememberedValue11);
                }
                SurfaceKt.m339Surfaceo_FOJdg((Function0) objRememberedValue11, modifierThen, false, roundedCornerShapeM185RoundedCornerShape0680j_44, j2, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, null, TopPlaylistScreenKt.lambda$1476062977, r26, 0, 996);
                RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_45 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(UiStyleKt.m1516styledRadiusi1RSzL4(50.0f, 8.0f, r26));
                if (UiStyleKt.isGlassStyle(r26)) {
                    z6 = true;
                    r26.startReplaceGroup(-269653010);
                    r26.end(r8);
                    j3 = 0;
                } else {
                    r26.startReplaceGroup(-269654674);
                    z6 = true;
                    long jGlassFill2 = GlassComponentsKt.glassFill(r8, r26, 1);
                    r26.end(r8);
                    j3 = jGlassFill2;
                }
                if (UiStyleKt.isGlassStyle(r26)) {
                    r26.startReplaceGroup(-269648225);
                    borderStrokeM38BorderStrokecXLIe8U2 = ImageKt.m38BorderStrokecXLIe8U(CardKt.getColorScheme(r26).outlineVariant, 1.0f);
                } else {
                    r26.startReplaceGroup(-269650303);
                    borderStrokeM38BorderStrokecXLIe8U2 = new BorderStroke(1.0f, GlassComponentsKt.glassRim(r26));
                }
                r26.end(r8);
                BorderStroke borderStroke2 = borderStrokeM38BorderStrokecXLIe8U2;
                Modifier modifierPressScale3 = DialogKt.pressScale(SizeKt.m151size3ABfNKs(companion, 48.0f), 0.96f);
                menuState3 = menuState2;
                boolean zChanged = r26.changed(menuState3) | (i8 != 4 ? z6 : r8) | (i9 == 32 ? r8 : z6);
                context3 = context2;
                coroutineScope3 = coroutineScope2;
                downloadUtil5 = downloadUtil4;
                zChangedInstance5 = zChanged | r26.changedInstance(context3) | r26.changedInstance(coroutineScope3) | r26.changedInstance(syncUtils) | r26.changed(strStringResource2) | r26.changedInstance(downloadUtil5) | r26.changedInstance(playerConnection2);
                objRememberedValue12 = r26.rememberedValue();
                if (!zChangedInstance5 || objRememberedValue12 == obj2) {
                    final List list4 = list3;
                    final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState3 = parcelableSnapshotMutableIntState;
                    Function0 function010 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda47
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            final Context context7 = context3;
                            final SnackbarHostState snackbarHostState2 = snackbarHostState;
                            final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState4 = parcelableSnapshotMutableIntState3;
                            final Playlist playlist7 = playlist;
                            final DownloadUtil downloadUtil7 = downloadUtil5;
                            final PlayerConnection playerConnection4 = playerConnection2;
                            final MenuState menuState6 = menuState3;
                            final SyncUtils syncUtils2 = syncUtils;
                            final String str5 = strStringResource2;
                            final List list5 = list4;
                            final Function0 function011 = function0;
                            final Function0 function012 = function03;
                            final Function0 function013 = function02;
                            final CoroutineScope coroutineScope7 = coroutineScope3;
                            menuState6.show(new ComposableLambdaImpl(true, 1640083651, new Function3() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda60
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj7, Object obj8, Object obj9) {
                                    Playlist playlist8;
                                    List list6;
                                    Context context8;
                                    Composer composer3 = (Composer) obj8;
                                    int iIntValue3 = ((Integer) obj9).intValue();
                                    ((ColumnScopeInstance) obj7).getClass();
                                    GapComposer gapComposer8 = (GapComposer) composer3;
                                    if (gapComposer8.shouldExecute(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState5 = parcelableSnapshotMutableIntState4;
                                        int intValue = parcelableSnapshotMutableIntState5.getIntValue();
                                        CoroutineScope coroutineScope8 = coroutineScope7;
                                        boolean zChangedInstance8 = gapComposer8.changedInstance(coroutineScope8);
                                        SyncUtils syncUtils3 = syncUtils2;
                                        boolean zChangedInstance9 = zChangedInstance8 | gapComposer8.changedInstance(syncUtils3);
                                        Playlist playlist9 = playlist7;
                                        boolean zChanged2 = zChangedInstance9 | gapComposer8.changed(playlist9);
                                        SnackbarHostState snackbarHostState3 = snackbarHostState2;
                                        boolean zChanged3 = zChanged2 | gapComposer8.changed(snackbarHostState3);
                                        String str6 = str5;
                                        boolean zChanged4 = zChanged3 | gapComposer8.changed(str6);
                                        Object objRememberedValue21 = gapComposer8.rememberedValue();
                                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                        if (zChanged4 || objRememberedValue21 == neverEqualPolicy) {
                                            playlist8 = playlist9;
                                            SongMenuKt$$ExternalSyntheticLambda40 songMenuKt$$ExternalSyntheticLambda40 = new SongMenuKt$$ExternalSyntheticLambda40(coroutineScope8, syncUtils3, playlist8, snackbarHostState3, str6);
                                            gapComposer8.updateRememberedValue(songMenuKt$$ExternalSyntheticLambda40);
                                            objRememberedValue21 = songMenuKt$$ExternalSyntheticLambda40;
                                        } else {
                                            playlist8 = playlist9;
                                        }
                                        Function0 function014 = (Function0) objRememberedValue21;
                                        Function0 function015 = function013;
                                        boolean zChanged5 = gapComposer8.changed(function015);
                                        List list7 = list5;
                                        boolean zChangedInstance10 = zChanged5 | gapComposer8.changedInstance(list7);
                                        Context context9 = context7;
                                        boolean zChangedInstance11 = zChangedInstance10 | gapComposer8.changedInstance(context9);
                                        DownloadUtil downloadUtil8 = downloadUtil7;
                                        boolean zChangedInstance12 = zChangedInstance11 | gapComposer8.changedInstance(downloadUtil8);
                                        Object objRememberedValue22 = gapComposer8.rememberedValue();
                                        if (zChangedInstance12 || objRememberedValue22 == neverEqualPolicy) {
                                            objRememberedValue22 = new SongMenuKt$$ExternalSyntheticLambda40(function015, (Object) list7, (MutableState) parcelableSnapshotMutableIntState5, (Object) context9, (Object) downloadUtil8, (byte) 23);
                                            list6 = list7;
                                            context8 = context9;
                                            gapComposer8.updateRememberedValue(objRememberedValue22);
                                        } else {
                                            list6 = list7;
                                            context8 = context9;
                                        }
                                        Function0 function016 = (Function0) objRememberedValue22;
                                        PlayerConnection playerConnection5 = playerConnection4;
                                        boolean zChangedInstance13 = gapComposer8.changedInstance(playerConnection5) | gapComposer8.changedInstance(list6);
                                        Object objRememberedValue23 = gapComposer8.rememberedValue();
                                        if (zChangedInstance13 || objRememberedValue23 == neverEqualPolicy) {
                                            objRememberedValue23 = new TopPlaylistScreenKt$$ExternalSyntheticLambda37(playerConnection5, list6, (byte) 5);
                                            gapComposer8.updateRememberedValue(objRememberedValue23);
                                        }
                                        Function0 function017 = (Function0) objRememberedValue23;
                                        MenuState menuState7 = menuState6;
                                        boolean zChanged6 = gapComposer8.changed(menuState7);
                                        Object objRememberedValue24 = gapComposer8.rememberedValue();
                                        if (zChanged6 || objRememberedValue24 == neverEqualPolicy) {
                                            objRememberedValue24 = new HomeScreenKt$$ExternalSyntheticLambda120(menuState7, (byte) 3);
                                            gapComposer8.updateRememberedValue(objRememberedValue24);
                                        }
                                        AlbumMenuKt.LocalPlaylistMenu(playlist8, list6, context8, intValue, function011, function014, function012, function016, function017, (Function0) objRememberedValue24, gapComposer8, 0);
                                    } else {
                                        gapComposer8.skipToGroupEnd();
                                    }
                                    return Unit.INSTANCE;
                                }
                            }));
                            return Unit.INSTANCE;
                        }
                    };
                    r26.updateRememberedValue(function010);
                    objRememberedValue12 = function010;
                }
                gapComposer = r26;
                SurfaceKt.m339Surfaceo_FOJdg((Function0) objRememberedValue12, modifierPressScale3, false, roundedCornerShapeM185RoundedCornerShape0680j_45, j3, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, borderStroke2, null, TopPlaylistScreenKt.f394lambda$1812223072, gapComposer, 0, 740);
                gapComposer.end(true);
                gapComposer.end(true);
            } else {
                playerConnection = playerConnection3;
            }
            ref$BooleanRef.element = z12;
            objRememberedValue = r13.rememberedValue();
            if (objRememberedValue == obj4) {
            }
            MutableState mutableState52 = (MutableState) objRememberedValue;
            objRememberedValue2 = r13.rememberedValue();
            if (objRememberedValue2 == obj4) {
            }
            mutableState = (MutableState) objRememberedValue2;
            objRememberedValue3 = r13.rememberedValue();
            if (objRememberedValue3 == obj4) {
            }
            MutableState mutableState62 = (MutableState) objRememberedValue3;
            FragmentManager.FragmentIntentSenderContract fragmentIntentSenderContract3 = new FragmentManager.FragmentIntentSenderContract((byte) 8);
            objRememberedValue4 = r13.rememberedValue();
            if (objRememberedValue4 != obj4) {
            }
            managedActivityResultLauncherRememberLauncherForActivityResult = LifecyclesKt.rememberLauncherForActivityResult(fragmentIntentSenderContract3, (Function1) objRememberedValue4, r13, 48);
            Preferences$Key preferences$Key2 = PreferenceKeysKt.DarkModeKey;
            Context context52 = (Context) r13.consume(AndroidCompositionLocals_androidKt.LocalContext);
            objRememberedValue5 = r13.rememberedValue();
            if (objRememberedValue5 == obj4) {
            }
            CoroutineScope coroutineScope62 = (CoroutineScope) objRememberedValue5;
            objRememberedValue6 = r13.rememberedValue();
            if (objRememberedValue6 != obj4) {
            }
            DarkMode darkMode22 = DarkMode.AUTO;
            MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue6, darkMode22, r13, 48);
            objRememberedValue7 = r13.rememberedValue();
            if (objRememberedValue7 == obj4) {
            }
            darkMode = (DarkMode) ((LocalPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$2) objRememberedValue7).component1();
            colorScheme = CardKt.getColorScheme(r13);
            if (darkMode != DarkMode.ON) {
            }
            FragmentManager.FragmentIntentSenderContract fragmentIntentSenderContract22 = new FragmentManager.FragmentIntentSenderContract((byte) 5);
            zChangedInstance = r13.changedInstance(context4) | r13.changed(strStringResource) | r13.changed(z2) | r13.changed(colorScheme) | r13.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
            objRememberedValue8 = r13.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue8 = new CoreTextFieldKt$$ExternalSyntheticLambda6(context4, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState, strStringResource, z2, colorScheme);
                context = context4;
                r13.updateRememberedValue(objRememberedValue8);
                ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult22 = LifecyclesKt.rememberLauncherForActivityResult(fragmentIntentSenderContract22, (Function1) objRememberedValue8, r13, 0);
                vertical = vertical3;
                NavHostController navHostController32 = navHostController;
                playerConnection2 = playerConnection;
                mutableState2 = mutableState62;
                downloadUtil2 = downloadUtil;
                Context context62 = context;
                Stack.LaunchedEffect((Composer) r13, mutableState52.getValue(), new EngineInterceptor.AnonymousClass2(mutableState52, playlist, mutableState4, ref$BooleanRef, musicDatabase, context, snackbarHostState, null, (byte) 4));
                zChangedInstance2 = (i5 != 32) | r13.changedInstance(downloadUtil2);
                objRememberedValue9 = r13.rememberedValue();
                if (zChangedInstance2) {
                    YouTubePlaylistMenuKt$YouTubePlaylistMenu$6$1 youTubePlaylistMenuKt$YouTubePlaylistMenu$6$12 = new YouTubePlaylistMenuKt$YouTubePlaylistMenu$6$1(list, downloadUtil2, parcelableSnapshotMutableIntState2, continuation, (byte) 2);
                    list2 = list;
                    downloadUtil3 = downloadUtil2;
                    parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState2;
                    r13.updateRememberedValue(youTubePlaylistMenuKt$YouTubePlaylistMenu$6$12);
                    objRememberedValue9 = youTubePlaylistMenuKt$YouTubePlaylistMenu$6$12;
                    Stack.LaunchedEffect((Composer) r13, list2, (Function2) objRememberedValue9);
                    Modifier modifierM138paddingqDBjuR02 = OffsetKt.m138paddingqDBjuR0(SizeKt.fillMaxWidth(modifier, 1.0f), 20.0f, 8.0f, 20.0f, 20.0f);
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, r13, 48);
                    int iHashCode5 = Long.hashCode(r13.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = r13.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier5 = ZIndexModifierKt.materializeModifier(r13, modifierM138paddingqDBjuR02);
                    ComposeUiNode.Companion.getClass();
                    r13.startReusableNode();
                    z3 = r13.inserting;
                    TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = LayoutNode.Constructor;
                    if (z3) {
                    }
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0132 = ComposeUiNode.Companion.SetMeasurePolicy;
                    Stack.m390setimpl(r13, columnMeasurePolicy2, updater$$ExternalSyntheticLambda0132);
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0142 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    Stack.m390setimpl(r13, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, updater$$ExternalSyntheticLambda0142);
                    Integer numValueOf2 = Integer.valueOf(iHashCode5);
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0152 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Stack.m390setimpl(r13, numValueOf2, updater$$ExternalSyntheticLambda0152);
                    Stack.m389reconcileimpl(r13);
                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0162 = ComposeUiNode.Companion.SetModifier;
                    Stack.m390setimpl(r13, modifierMaterializeModifier5, updater$$ExternalSyntheticLambda0162);
                    if (((Boolean) mutableState2.getValue()).booleanValue()) {
                    }
                    Modifier.Companion companion42 = Modifier.Companion.$$INSTANCE;
                    Modifier modifierM139paddingqDBjuR0$default2 = OffsetKt.m139paddingqDBjuR0$default(companion42, CropImageView.DEFAULT_ASPECT_RATIO, f2, CropImageView.DEFAULT_ASPECT_RATIO, f, 5);
                    float f62 = f2;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, z4);
                    int iHashCode22 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope22 = gapComposer2.currentCompositionLocalScope();
                    Modifier modifierMaterializeModifier22 = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM139paddingqDBjuR0$default2);
                    gapComposer2.startReusableNode();
                    if (gapComposer2.inserting) {
                    }
                    Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy2, updater$$ExternalSyntheticLambda04);
                    Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope22, updater$$ExternalSyntheticLambda0);
                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode22, gapComposer2, updater$$ExternalSyntheticLambda03, gapComposer2);
                    Stack.m390setimpl(gapComposer2, modifierMaterializeModifier22, updater$$ExternalSyntheticLambda02);
                    size = playlist2.getThumbnails().size();
                    if (size == 0) {
                    }
                    composer2.end(z5);
                    TextKt.m352TextNvy7gAk(playlistEntity.name, OffsetKt.m137paddingVpY3zN4$default(companion, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 2), 0L, 0L, null, null, null, 0L, new TextAlign(5), 0L, 2, false, 2, 0, CardKt.getTypography(composer2).headlineMedium, composer2, 48, 24960, 109564);
                    OffsetKt.Spacer(composer2, SizeKt.m145height3ABfNKs(companion, 8.0f));
                    iIntValue = playlist3.songCount;
                    if (iIntValue == 0) {
                        iIntValue = num.intValue();
                    }
                    String strPluralStringResource2 = MathKt.pluralStringResource(R.plurals.n_song, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, composer2);
                    if (iIntValue2 <= 0) {
                    }
                    StringBuilder sbM2 = Format$$ExternalSyntheticOutline0.m(strPluralStringResource2);
                    if (strMakeTimeString != null) {
                    }
                    TextKt.m352TextNvy7gAk(sbM2.toString(), null, CardKt.getColorScheme(composer2).onSurfaceVariant, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, CardKt.getTypography(composer2).bodySmall, composer2, 0, 0, 131066);
                    if (playlistItem == null) {
                    }
                    if (artist == null) {
                    }
                    if (playlistItem2 == null) {
                    }
                    if (str2 != null) {
                        vertical2 = vertical;
                        composer2.startReplaceGroup(162102843);
                        composer2.end(r8);
                        OffsetKt.Spacer(composer2, SizeKt.m145height3ABfNKs(companion, 24.0f));
                        Modifier modifierM137paddingVpY3zN4$default2 = OffsetKt.m137paddingVpY3zN4$default(SizeKt.fillMaxWidth(companion, 1.0f), f5, f5, i3);
                        RowMeasurePolicy rowMeasurePolicy22 = RowKt.rowMeasurePolicy(new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5)), vertical2, composer2, 54);
                        int iHashCode42 = Long.hashCode(composer2.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope42 = composer2.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier42 = ZIndexModifierKt.materializeModifier(composer2, modifierM137paddingVpY3zN4$default2);
                        composer2.startReusableNode();
                        if (composer2.inserting) {
                        }
                        Stack.m390setimpl(composer2, rowMeasurePolicy22, updater$$ExternalSyntheticLambda011);
                        Stack.m390setimpl(composer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope42, updater$$ExternalSyntheticLambda010);
                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode42, (GapComposer) composer2, updater$$ExternalSyntheticLambda09, (GapComposer) composer2);
                        Stack.m390setimpl(composer2, modifierMaterializeModifier42, updater$$ExternalSyntheticLambda012);
                        RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_432 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(UiStyleKt.m1516styledRadiusi1RSzL4(50.0f, 8.0f, composer2));
                        if (UiStyleKt.isGlassStyle(composer2)) {
                        }
                        if (UiStyleKt.isGlassStyle(composer2)) {
                        }
                        composer2.end(r8);
                        BorderStroke borderStroke3 = borderStrokeM38BorderStrokecXLIe8U;
                        Modifier modifierPressScale4 = DialogKt.pressScale(SizeKt.m151size3ABfNKs(companion, 48.0f), 0.96f);
                        int i82 = i4 & 14;
                        int i92 = i2;
                        zChangedInstance3 = composer2.changedInstance(playerConnection2) | (i82 != 4 ? true : r8) | (i92 == 32 ? r8 : true);
                        objRememberedValue10 = composer2.rememberedValue();
                        if (zChangedInstance3) {
                            playlist4 = playlist;
                            list3 = list;
                            objRememberedValue10 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda45
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b42 = r8;
                                    Unit unit = Unit.INSTANCE;
                                    List list42 = list3;
                                    Playlist playlist7 = playlist4;
                                    PlayerConnection playerConnection4 = playerConnection2;
                                    switch (b42) {
                                        case 0:
                                            String str5 = playlist7.playlist.name;
                                            List listShuffled = CollectionsKt__IterablesKt.shuffled(list42);
                                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listShuffled, 10));
                                            ArrayList arrayList2 = (ArrayList) listShuffled;
                                            int size3 = arrayList2.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj7 = arrayList2.get(i10);
                                                i10++;
                                                arrayList.add(UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(((PlaylistSong) obj7).song)));
                                            }
                                            playerConnection4.playQueue(new ListQueue(str5, arrayList, 0, 0L, 12, null));
                                            break;
                                        default:
                                            String str6 = playlist7.playlist.name;
                                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list42, 10));
                                            Iterator it = list42.iterator();
                                            while (it.hasNext()) {
                                                arrayList3.add(UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(((PlaylistSong) it.next()).song)));
                                            }
                                            playerConnection4.playQueue(new ListQueue(str6, arrayList3, 0, 0L, 12, null));
                                            break;
                                    }
                                    return unit;
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue10);
                            r26 = composer2;
                            SurfaceKt.m339Surfaceo_FOJdg((Function0) objRememberedValue10, modifierPressScale4, false, roundedCornerShapeM185RoundedCornerShape0680j_432, j, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, borderStroke3, null, TopPlaylistScreenKt.f385lambda$1251647144, r26, 0, 740);
                            if (UiStyleKt.isGlassStyle(r26)) {
                            }
                            RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_442 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(UiStyleKt.m1516styledRadiusi1RSzL4(50.0f, 8.0f, r26));
                            Modifier modifierPressScale22 = DialogKt.pressScale(SizeKt.m145height3ABfNKs(new LayoutWeightElement(1.0f, true), 48.0f), 0.96f);
                            if (UiStyleKt.isGlassStyle(r26)) {
                            }
                            Modifier modifierThen2 = modifierPressScale22.then(companion2);
                            zChangedInstance4 = r26.changedInstance(playerConnection2) | (i82 != 4 ? true : r8) | (i92 == 32 ? r8 : true);
                            objRememberedValue11 = r26.rememberedValue();
                            if (!zChangedInstance4) {
                                final byte b42 = 1;
                                objRememberedValue11 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda45
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        byte b422 = b42;
                                        Unit unit = Unit.INSTANCE;
                                        List list42 = list3;
                                        Playlist playlist7 = playlist4;
                                        PlayerConnection playerConnection4 = playerConnection2;
                                        switch (b422) {
                                            case 0:
                                                String str5 = playlist7.playlist.name;
                                                List listShuffled = CollectionsKt__IterablesKt.shuffled(list42);
                                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listShuffled, 10));
                                                ArrayList arrayList2 = (ArrayList) listShuffled;
                                                int size3 = arrayList2.size();
                                                int i10 = 0;
                                                while (i10 < size3) {
                                                    Object obj7 = arrayList2.get(i10);
                                                    i10++;
                                                    arrayList.add(UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(((PlaylistSong) obj7).song)));
                                                }
                                                playerConnection4.playQueue(new ListQueue(str5, arrayList, 0, 0L, 12, null));
                                                break;
                                            default:
                                                String str6 = playlist7.playlist.name;
                                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list42, 10));
                                                Iterator it = list42.iterator();
                                                while (it.hasNext()) {
                                                    arrayList3.add(UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(((PlaylistSong) it.next()).song)));
                                                }
                                                playerConnection4.playQueue(new ListQueue(str6, arrayList3, 0, 0L, 12, null));
                                                break;
                                        }
                                        return unit;
                                    }
                                };
                                r26.updateRememberedValue(objRememberedValue11);
                                SurfaceKt.m339Surfaceo_FOJdg((Function0) objRememberedValue11, modifierThen2, false, roundedCornerShapeM185RoundedCornerShape0680j_442, j2, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, null, TopPlaylistScreenKt.lambda$1476062977, r26, 0, 996);
                                RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_452 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(UiStyleKt.m1516styledRadiusi1RSzL4(50.0f, 8.0f, r26));
                                if (UiStyleKt.isGlassStyle(r26)) {
                                }
                                if (UiStyleKt.isGlassStyle(r26)) {
                                }
                                r26.end(r8);
                                BorderStroke borderStroke22 = borderStrokeM38BorderStrokecXLIe8U2;
                                Modifier modifierPressScale32 = DialogKt.pressScale(SizeKt.m151size3ABfNKs(companion, 48.0f), 0.96f);
                                menuState3 = menuState2;
                                boolean zChanged2 = r26.changed(menuState3) | (i82 != 4 ? z6 : r8) | (i92 == 32 ? r8 : z6);
                                context3 = context2;
                                coroutineScope3 = coroutineScope2;
                                downloadUtil5 = downloadUtil4;
                                zChangedInstance5 = zChanged2 | r26.changedInstance(context3) | r26.changedInstance(coroutineScope3) | r26.changedInstance(syncUtils) | r26.changed(strStringResource2) | r26.changedInstance(downloadUtil5) | r26.changedInstance(playerConnection2);
                                objRememberedValue12 = r26.rememberedValue();
                                if (!zChangedInstance5) {
                                    final List list42 = list3;
                                    final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState32 = parcelableSnapshotMutableIntState;
                                    Function0 function0102 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda47
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            final Context context7 = context3;
                                            final SnackbarHostState snackbarHostState2 = snackbarHostState;
                                            final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState4 = parcelableSnapshotMutableIntState32;
                                            final Playlist playlist7 = playlist;
                                            final DownloadUtil downloadUtil7 = downloadUtil5;
                                            final PlayerConnection playerConnection4 = playerConnection2;
                                            final MenuState menuState6 = menuState3;
                                            final SyncUtils syncUtils2 = syncUtils;
                                            final String str5 = strStringResource2;
                                            final List list5 = list42;
                                            final Function0 function011 = function0;
                                            final Function0 function012 = function03;
                                            final Function0 function013 = function02;
                                            final CoroutineScope coroutineScope7 = coroutineScope3;
                                            menuState6.show(new ComposableLambdaImpl(true, 1640083651, new Function3() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda60
                                                @Override // kotlin.jvm.functions.Function3
                                                public final Object invoke(Object obj7, Object obj8, Object obj9) {
                                                    Playlist playlist8;
                                                    List list6;
                                                    Context context8;
                                                    Composer composer3 = (Composer) obj8;
                                                    int iIntValue3 = ((Integer) obj9).intValue();
                                                    ((ColumnScopeInstance) obj7).getClass();
                                                    GapComposer gapComposer8 = (GapComposer) composer3;
                                                    if (gapComposer8.shouldExecute(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState5 = parcelableSnapshotMutableIntState4;
                                                        int intValue = parcelableSnapshotMutableIntState5.getIntValue();
                                                        CoroutineScope coroutineScope8 = coroutineScope7;
                                                        boolean zChangedInstance8 = gapComposer8.changedInstance(coroutineScope8);
                                                        SyncUtils syncUtils3 = syncUtils2;
                                                        boolean zChangedInstance9 = zChangedInstance8 | gapComposer8.changedInstance(syncUtils3);
                                                        Playlist playlist9 = playlist7;
                                                        boolean zChanged22 = zChangedInstance9 | gapComposer8.changed(playlist9);
                                                        SnackbarHostState snackbarHostState3 = snackbarHostState2;
                                                        boolean zChanged3 = zChanged22 | gapComposer8.changed(snackbarHostState3);
                                                        String str6 = str5;
                                                        boolean zChanged4 = zChanged3 | gapComposer8.changed(str6);
                                                        Object objRememberedValue21 = gapComposer8.rememberedValue();
                                                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                                                        if (zChanged4 || objRememberedValue21 == neverEqualPolicy) {
                                                            playlist8 = playlist9;
                                                            SongMenuKt$$ExternalSyntheticLambda40 songMenuKt$$ExternalSyntheticLambda40 = new SongMenuKt$$ExternalSyntheticLambda40(coroutineScope8, syncUtils3, playlist8, snackbarHostState3, str6);
                                                            gapComposer8.updateRememberedValue(songMenuKt$$ExternalSyntheticLambda40);
                                                            objRememberedValue21 = songMenuKt$$ExternalSyntheticLambda40;
                                                        } else {
                                                            playlist8 = playlist9;
                                                        }
                                                        Function0 function014 = (Function0) objRememberedValue21;
                                                        Function0 function015 = function013;
                                                        boolean zChanged5 = gapComposer8.changed(function015);
                                                        List list7 = list5;
                                                        boolean zChangedInstance10 = zChanged5 | gapComposer8.changedInstance(list7);
                                                        Context context9 = context7;
                                                        boolean zChangedInstance11 = zChangedInstance10 | gapComposer8.changedInstance(context9);
                                                        DownloadUtil downloadUtil8 = downloadUtil7;
                                                        boolean zChangedInstance12 = zChangedInstance11 | gapComposer8.changedInstance(downloadUtil8);
                                                        Object objRememberedValue22 = gapComposer8.rememberedValue();
                                                        if (zChangedInstance12 || objRememberedValue22 == neverEqualPolicy) {
                                                            objRememberedValue22 = new SongMenuKt$$ExternalSyntheticLambda40(function015, (Object) list7, (MutableState) parcelableSnapshotMutableIntState5, (Object) context9, (Object) downloadUtil8, (byte) 23);
                                                            list6 = list7;
                                                            context8 = context9;
                                                            gapComposer8.updateRememberedValue(objRememberedValue22);
                                                        } else {
                                                            list6 = list7;
                                                            context8 = context9;
                                                        }
                                                        Function0 function016 = (Function0) objRememberedValue22;
                                                        PlayerConnection playerConnection5 = playerConnection4;
                                                        boolean zChangedInstance13 = gapComposer8.changedInstance(playerConnection5) | gapComposer8.changedInstance(list6);
                                                        Object objRememberedValue23 = gapComposer8.rememberedValue();
                                                        if (zChangedInstance13 || objRememberedValue23 == neverEqualPolicy) {
                                                            objRememberedValue23 = new TopPlaylistScreenKt$$ExternalSyntheticLambda37(playerConnection5, list6, (byte) 5);
                                                            gapComposer8.updateRememberedValue(objRememberedValue23);
                                                        }
                                                        Function0 function017 = (Function0) objRememberedValue23;
                                                        MenuState menuState7 = menuState6;
                                                        boolean zChanged6 = gapComposer8.changed(menuState7);
                                                        Object objRememberedValue24 = gapComposer8.rememberedValue();
                                                        if (zChanged6 || objRememberedValue24 == neverEqualPolicy) {
                                                            objRememberedValue24 = new HomeScreenKt$$ExternalSyntheticLambda120(menuState7, (byte) 3);
                                                            gapComposer8.updateRememberedValue(objRememberedValue24);
                                                        }
                                                        AlbumMenuKt.LocalPlaylistMenu(playlist8, list6, context8, intValue, function011, function014, function012, function016, function017, (Function0) objRememberedValue24, gapComposer8, 0);
                                                    } else {
                                                        gapComposer8.skipToGroupEnd();
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }));
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    r26.updateRememberedValue(function0102);
                                    objRememberedValue12 = function0102;
                                    gapComposer = r26;
                                    SurfaceKt.m339Surfaceo_FOJdg((Function0) objRememberedValue12, modifierPressScale32, false, roundedCornerShapeM185RoundedCornerShape0680j_452, j3, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, borderStroke22, null, TopPlaylistScreenKt.f394lambda$1812223072, gapComposer, 0, 740);
                                    gapComposer.end(true);
                                    gapComposer.end(true);
                                }
                            }
                        }
                    }
                }
            }
            recomposeScopeImplEndRestartGroup.block = function2;
        }
        gapComposer = r13;
        gapComposer.skipToGroupEnd();
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            final byte b5 = 1;
            function2 = new Function2(playlist, list, playlistItem, function0, function02, function03, function04, snackbarHostState, modifier, i, b5) { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda42
                public final /* synthetic */ byte $r8$classId;
                public final /* synthetic */ Playlist f$0;
                public final /* synthetic */ List f$1;
                public final /* synthetic */ PlaylistItem f$2;
                public final /* synthetic */ Function0 f$3;
                public final /* synthetic */ Function0 f$4;
                public final /* synthetic */ Function0 f$5;
                public final /* synthetic */ Function0 f$6;
                public final /* synthetic */ SnackbarHostState f$7;
                public final /* synthetic */ Modifier f$8;

                {
                    this.$r8$classId = b5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj42, Object obj52) {
                    byte b22 = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    switch (b22) {
                        case 0:
                            ((Integer) obj52).getClass();
                            int iUpdateChangedFlags = Stack.updateChangedFlags(12807169);
                            LocalPlaylistScreenKt.LocalPlaylistHeader(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, (Composer) obj42, iUpdateChangedFlags);
                            break;
                        default:
                            ((Integer) obj52).getClass();
                            int iUpdateChangedFlags2 = Stack.updateChangedFlags(12807169);
                            LocalPlaylistScreenKt.LocalPlaylistHeader(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, (Composer) obj42, iUpdateChangedFlags2);
                            break;
                    }
                    return unit;
                }
            };
            recomposeScopeImplEndRestartGroup.block = function2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0741  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0814  */
    /* JADX WARN: Type inference failed for: r15v9, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.GapComposer] */
    /* JADX WARN: Type inference failed for: r2v36, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v9, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LocalPlaylistScreen(final NavHostController navHostController, LocalPlaylistViewModel localPlaylistViewModel, Composer composer, final int i) {
        final byte b;
        final NavHostController navHostController2;
        final LocalPlaylistViewModel localPlaylistViewModel2;
        GapComposer gapComposer;
        final LocalPlaylistViewModel localPlaylistViewModel3;
        RenderScriptBlurEffect$updateSurface$2$4 renderScriptBlurEffect$updateSurface$2$4;
        ArrayList arrayList;
        PlaylistSongSortType playlistSongSortType;
        final PlayerConnection playerConnection;
        Object obj;
        FocusRequester focusRequester;
        MutableState mutableState;
        final MutableState mutableState2;
        Function0 function0;
        boolean zChanged;
        Object objRememberedValue;
        PlaylistEntity playlistEntity;
        FocusRequester focusRequester2;
        MutableState mutableState3;
        final SnapshotStateList snapshotStateList;
        final MutableState mutableState4;
        boolean zChanged2;
        Object objRememberedValue2;
        SnapshotStateList snapshotStateList2;
        MutableState mutableState5;
        Object objRememberedValue3;
        MutableState mutableState6;
        SnapshotStateList snapshotStateList3;
        MutableState mutableState7;
        MusicDatabase musicDatabase;
        MutableState mutableState8;
        Object obj2;
        MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda0;
        boolean z;
        MenuState menuState;
        byte b2;
        GapComposer gapComposer2;
        Object objRememberedValue4;
        MutableState mutableState9;
        List list;
        final MutableState mutableState10;
        boolean z2;
        boolean z3;
        MutableState mutableState11;
        MutableState mutableState12;
        Object objRememberedValue5;
        MutableState mutableState13;
        LocalPlaylistViewModel localPlaylistViewModel4;
        final MutableState mutableState14;
        boolean z4;
        final MutableState mutableState15;
        DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1;
        SyncUtils syncUtils;
        Function0 function02;
        MutableState mutableState16;
        SnapshotStateList snapshotStateList4;
        MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda02;
        MutableState mutableState17;
        Continuation continuation;
        LazyListState lazyListStateRememberLazyListState;
        Object objRememberedValue6;
        MutableState mutableState18;
        StaticProvidableCompositionLocal staticProvidableCompositionLocal;
        Object objRememberedValue7;
        ReorderableLazyListState reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M;
        Boolean boolValueOf;
        boolean zChanged3;
        Object objRememberedValue8;
        StaticProvidableCompositionLocal staticProvidableCompositionLocal2;
        ReorderableLazyListState reorderableLazyListState;
        Boolean bool;
        boolean z5;
        MusicDatabase musicDatabase2;
        LazyListState lazyListState;
        LocalPlaylistViewModel localPlaylistViewModel5;
        Object objRememberedValue9;
        final MutableState mutableState19;
        final boolean z6;
        final RenderScriptBlurEffect$updateSurface$2$4 renderScriptBlurEffect$updateSurface$2$42;
        final SnapshotStateList snapshotStateList5;
        final MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda03;
        final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$12;
        final SyncUtils syncUtils2;
        boolean zChangedInstance;
        Object objRememberedValue10;
        SnackbarHostState snackbarHostState;
        MutableState mutableState20;
        byte b3;
        boolean z7;
        GapComposer gapComposer3;
        navHostController.getClass();
        GapComposer gapComposer4 = (GapComposer) composer;
        gapComposer4.startRestartGroup(79195026);
        int i2 = (gapComposer4.changedInstance(navHostController) ? 4 : 2) | i | 16;
        final byte b4 = 0;
        if (gapComposer4.shouldExecute(i2 & 1, (i2 & 19) != 18)) {
            gapComposer4.startDefaults();
            if ((i & 1) == 0 || gapComposer4.getDefaultsInvalid()) {
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) gapComposer4.consume(LocalViewModelStoreOwner.LocalViewModelStoreOwner);
                if (viewModelStoreOwner == null) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                localPlaylistViewModel3 = (LocalPlaylistViewModel) coil3.util.UtilsKt.viewModel(Reflection.getOrCreateKotlinClass(LocalPlaylistViewModel.class), viewModelStoreOwner, MathKt.rememberHiltViewModelFactory(ViewModelKt.getViewModelProviderFactory(viewModelStoreOwner), gapComposer4), ViewModelKt.getViewModelCreationExtras(viewModelStoreOwner), gapComposer4);
            } else {
                gapComposer4.skipToGroupEnd();
                localPlaylistViewModel3 = localPlaylistViewModel;
            }
            gapComposer4.endDefaults();
            Context context = (Context) gapComposer4.consume(AndroidCompositionLocals_androidKt.LocalContext);
            MenuState menuState2 = (MenuState) gapComposer4.consume(BottomSheetMenuKt.LocalMenuState);
            MusicDatabase musicDatabase3 = (MusicDatabase) gapComposer4.consume(MainActivityKt.LocalDatabase);
            final HapticFeedback hapticFeedback = (HapticFeedback) gapComposer4.consume(CompositionLocalsKt.LocalHapticFeedback);
            PlayerConnection playerConnection2 = (PlayerConnection) gapComposer4.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection2 == null) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer4.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2(navHostController, localPlaylistViewModel3, i, b4) { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda0
                        public final /* synthetic */ byte $r8$classId;
                        public final /* synthetic */ NavHostController f$0;
                        public final /* synthetic */ LocalPlaylistViewModel f$1;

                        {
                            this.$r8$classId = b4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            byte b5 = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            LocalPlaylistViewModel localPlaylistViewModel6 = this.f$1;
                            NavHostController navHostController3 = this.f$0;
                            Composer composer2 = (Composer) obj3;
                            ((Integer) obj4).getClass();
                            switch (b5) {
                                case 0:
                                    LocalPlaylistScreenKt.LocalPlaylistScreen(navHostController3, localPlaylistViewModel6, composer2, Stack.updateChangedFlags(1));
                                    break;
                                default:
                                    LocalPlaylistScreenKt.LocalPlaylistScreen(navHostController3, localPlaylistViewModel6, composer2, Stack.updateChangedFlags(1));
                                    break;
                            }
                            return unit;
                        }
                    };
                    return;
                }
                return;
            }
            final MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(playerConnection2.isEffectivelyPlaying, gapComposer4);
            final MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle(playerConnection2.mediaMetadata, gapComposer4);
            MutableState mutableStateCollectAsStateWithLifecycle3 = FileSystemsKt.collectAsStateWithLifecycle(localPlaylistViewModel3.playlist, gapComposer4);
            MutableState mutableStateCollectAsStateWithLifecycle4 = FileSystemsKt.collectAsStateWithLifecycle(localPlaylistViewModel3.playlistSongs, gapComposer4);
            MutableState mutableStateCollectAsStateWithLifecycle5 = FileSystemsKt.collectAsStateWithLifecycle(localPlaylistViewModel3.onlinePlaylist, gapComposer4);
            Object objRememberedValue11 = gapComposer4.rememberedValue();
            Object obj3 = Composer.Companion.Empty;
            if (objRememberedValue11 == obj3) {
                objRememberedValue11 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer4);
            }
            SnapshotStateList snapshotStateList6 = (SnapshotStateList) objRememberedValue11;
            boolean zChanged4 = gapComposer4.changed((List) mutableStateCollectAsStateWithLifecycle4.getValue());
            Object objRememberedValue12 = gapComposer4.rememberedValue();
            if (zChanged4 || objRememberedValue12 == obj3) {
                List list2 = (List) mutableStateCollectAsStateWithLifecycle4.getValue();
                int size = list2.size();
                int i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 += ((PlaylistSong) list2.get(i4)).song.song.duration;
                }
                objRememberedValue12 = Integer.valueOf(i3);
                gapComposer4.updateRememberedValue(objRememberedValue12);
            }
            ((Number) objRememberedValue12).intValue();
            Preferences$Key preferences$Key = PreferenceKeysKt.PlaylistSongSortTypeKey;
            Context context2 = (Context) gapComposer4.consume(AndroidCompositionLocals_androidKt.LocalContext);
            Object objRememberedValue13 = gapComposer4.rememberedValue();
            if (objRememberedValue13 == obj3) {
                objRememberedValue13 = Stack.createCompositionCoroutineScope(gapComposer4);
                gapComposer4.updateRememberedValue(objRememberedValue13);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue13;
            Object objRememberedValue14 = gapComposer4.rememberedValue();
            if (objRememberedValue14 == obj3) {
                objRememberedValue14 = StateFlowKt.distinctUntilChanged(new SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(UtilsKt.getDataStore(context2).getData(), preferences$Key, (byte) 22));
                gapComposer4.updateRememberedValue(objRememberedValue14);
            }
            MutableState mutableStateCollectAsStateWithLifecycle6 = FileSystemsKt.collectAsStateWithLifecycle((Flow) objRememberedValue14, PlaylistSongSortType.CUSTOM, gapComposer4, 48);
            Object objRememberedValue15 = gapComposer4.rememberedValue();
            if (objRememberedValue15 == obj3) {
                objRememberedValue15 = new LocalPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$2(mutableStateCollectAsStateWithLifecycle6, coroutineScope, context2, preferences$Key);
                gapComposer4.updateRememberedValue(objRememberedValue15);
            }
            LocalPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$2 localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$2 = (LocalPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$2) objRememberedValue15;
            PlaylistSongSortType playlistSongSortType2 = (PlaylistSongSortType) localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$2.component1();
            RenderScriptBlurEffect$updateSurface$2$4 renderScriptBlurEffect$updateSurface$2$43 = new RenderScriptBlurEffect$updateSurface$2$4((byte) 1, localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$2);
            Preferences$Key preferences$Key2 = PreferenceKeysKt.PlaylistSongSortDescendingKey;
            Boolean bool2 = Boolean.TRUE;
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = UtilsKt.rememberPreference(preferences$Key2, bool2, gapComposer4, 48);
            boolean zBooleanValue = ((Boolean) dataStoreKt$rememberPreference$1$1RememberPreference.$state.getValue()).booleanValue();
            MimesKt$$ExternalSyntheticLambda0 mimesKt$$ExternalSyntheticLambda04 = new MimesKt$$ExternalSyntheticLambda0((byte) 18, dataStoreKt$rememberPreference$1$1RememberPreference);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference2 = UtilsKt.rememberPreference(PreferenceKeysKt.PlaylistEditLockKey, bool2, gapComposer4, 48);
            Object objRememberedValue16 = gapComposer4.rememberedValue();
            if (objRememberedValue16 == obj3) {
                objRememberedValue16 = Stack.createCompositionCoroutineScope(gapComposer4);
                gapComposer4.updateRememberedValue(objRememberedValue16);
            }
            SyncUtils syncUtils3 = (SyncUtils) gapComposer4.consume(MainActivityKt.LocalSyncUtils);
            Object objRememberedValue17 = gapComposer4.rememberedValue();
            if (objRememberedValue17 == obj3) {
                objRememberedValue17 = new SnackbarHostState();
                gapComposer4.updateRememberedValue(objRememberedValue17);
            }
            final SnackbarHostState snackbarHostState2 = (SnackbarHostState) objRememberedValue17;
            Object[] objArr = new Object[0];
            Object objRememberedValue18 = gapComposer4.rememberedValue();
            byte b5 = 12;
            if (objRememberedValue18 == obj3) {
                objRememberedValue18 = new SearchScreenKt$$ExternalSyntheticLambda0(b5);
                gapComposer4.updateRememberedValue(objRememberedValue18);
            }
            MutableState mutableState21 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) objRememberedValue18, gapComposer4, 48);
            Object[] objArr2 = new Object[0];
            Object objRememberedValue19 = gapComposer4.rememberedValue();
            if (objRememberedValue19 == obj3) {
                renderScriptBlurEffect$updateSurface$2$4 = renderScriptBlurEffect$updateSurface$2$43;
                objRememberedValue19 = new SearchScreenKt$$ExternalSyntheticLambda0((byte) 13);
                gapComposer4.updateRememberedValue(objRememberedValue19);
            } else {
                renderScriptBlurEffect$updateSurface$2$4 = renderScriptBlurEffect$updateSurface$2$43;
            }
            MutableState mutableStateRememberSaveable = SaverKt.rememberSaveable(objArr2, (Saver) TextFieldValue.Saver, (Function0) objRememberedValue19, (Composer) gapComposer4, 384);
            boolean zChanged5 = gapComposer4.changed((List) mutableStateCollectAsStateWithLifecycle4.getValue()) | gapComposer4.changed((TextFieldValue) mutableStateRememberSaveable.getValue());
            Object objRememberedValue20 = gapComposer4.rememberedValue();
            if (zChanged5 || objRememberedValue20 == obj3) {
                if (((TextFieldValue) mutableStateRememberSaveable.getValue()).annotatedString.text.length() == 0) {
                    arrayList = (List) mutableStateCollectAsStateWithLifecycle4.getValue();
                } else {
                    List list3 = (List) mutableStateCollectAsStateWithLifecycle4.getValue();
                    arrayList = new ArrayList();
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Iterator it2 = it;
                        PlaylistSong playlistSong = (PlaylistSong) next;
                        PlaylistSongSortType playlistSongSortType3 = playlistSongSortType2;
                        PlayerConnection playerConnection3 = playerConnection2;
                        if (StringsKt.contains(playlistSong.song.song.title, ((TextFieldValue) mutableStateRememberSaveable.getValue()).annotatedString.text, true)) {
                            arrayList.add(next);
                            break;
                            break;
                        }
                        List list4 = playlistSong.song.artists;
                        int size2 = list4.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            List list5 = list4;
                            int i6 = size2;
                            if (StringsKt.contains(((ArtistEntity) list4.get(i5)).name, ((TextFieldValue) mutableStateRememberSaveable.getValue()).annotatedString.text, true)) {
                                arrayList.add(next);
                                break;
                            } else {
                                i5++;
                                size2 = i6;
                                list4 = list5;
                            }
                        }
                        it = it2;
                        playlistSongSortType2 = playlistSongSortType3;
                        playerConnection2 = playerConnection3;
                    }
                }
                playlistSongSortType = playlistSongSortType2;
                playerConnection = playerConnection2;
                gapComposer4.updateRememberedValue(arrayList);
                obj = arrayList;
            } else {
                playlistSongSortType = playlistSongSortType2;
                playerConnection = playerConnection2;
                obj = objRememberedValue20;
            }
            List list6 = (List) obj;
            Object objRememberedValue21 = gapComposer4.rememberedValue();
            if (objRememberedValue21 == obj3) {
                objRememberedValue21 = new FocusRequester();
                gapComposer4.updateRememberedValue(objRememberedValue21);
            }
            FocusRequester focusRequester3 = (FocusRequester) objRememberedValue21;
            Boolean boolValueOf2 = Boolean.valueOf(((Boolean) mutableState21.getValue()).booleanValue());
            boolean zChanged6 = gapComposer4.changed(mutableState21);
            Object objRememberedValue22 = gapComposer4.rememberedValue();
            if (zChanged6 || objRememberedValue22 == obj3) {
                objRememberedValue22 = new StatsScreenKt$StatsScreen$1$1(focusRequester3, mutableState21, null, (byte) 4);
                gapComposer4.updateRememberedValue(objRememberedValue22);
            }
            Stack.LaunchedEffect(gapComposer4, boolValueOf2, (Function2) objRememberedValue22);
            Object objRememberedValue23 = gapComposer4.rememberedValue();
            if (objRememberedValue23 == obj3) {
                objRememberedValue23 = Stack.mutableStateOf$default(Boolean.FALSE);
                gapComposer4.updateRememberedValue(objRememberedValue23);
            }
            MutableState mutableState22 = (MutableState) objRememberedValue23;
            Object objRememberedValue24 = gapComposer4.rememberedValue();
            if (objRememberedValue24 == obj3) {
                objRememberedValue24 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer4);
            }
            SnapshotStateList snapshotStateList7 = (SnapshotStateList) objRememberedValue24;
            Object objRememberedValue25 = gapComposer4.rememberedValue();
            if (objRememberedValue25 == obj3) {
                objRememberedValue25 = Stack.mutableStateOf$default(null);
                gapComposer4.updateRememberedValue(objRememberedValue25);
            }
            MutableState mutableState23 = (MutableState) objRememberedValue25;
            Object objRememberedValue26 = gapComposer4.rememberedValue();
            if (objRememberedValue26 == obj3) {
                focusRequester = focusRequester3;
                objRememberedValue26 = new LocalPlaylistScreenKt$$ExternalSyntheticLambda12(snapshotStateList7, mutableState22, mutableState23, (byte) 0);
                gapComposer4.updateRememberedValue(objRememberedValue26);
            } else {
                focusRequester = focusRequester3;
            }
            Function0 function03 = (Function0) objRememberedValue26;
            if (((Boolean) mutableState21.getValue()).booleanValue()) {
                gapComposer4.startReplaceGroup(1364630020);
                boolean zChanged7 = gapComposer4.changed(mutableState21) | gapComposer4.changed(mutableStateRememberSaveable);
                mutableState2 = mutableState22;
                Object objRememberedValue27 = gapComposer4.rememberedValue();
                if (zChanged7 || objRememberedValue27 == obj3) {
                    objRememberedValue27 = new TooltipKt$$ExternalSyntheticLambda2(mutableState21, mutableStateRememberSaveable, (byte) 11);
                    gapComposer4.updateRememberedValue(objRememberedValue27);
                }
                mutableState = mutableStateRememberSaveable;
                coil3.util.UtilsKt.BackHandler(false, (Function0) objRememberedValue27, gapComposer4, 0, 1);
                gapComposer4.end(false);
            } else {
                mutableState = mutableStateRememberSaveable;
                mutableState2 = mutableState22;
                if (LocalPlaylistScreen$lambda$21(mutableState2)) {
                    gapComposer4.startReplaceGroup(1364759383);
                    coil3.util.UtilsKt.BackHandler(false, function03, gapComposer4, 48, 1);
                    gapComposer4.end(false);
                } else {
                    gapComposer4.startReplaceGroup(1364814160);
                    gapComposer4.end(false);
                }
            }
            DownloadUtil downloadUtil = (DownloadUtil) gapComposer4.consume(MainActivityKt.LocalDownloadUtil);
            Object objRememberedValue28 = gapComposer4.rememberedValue();
            if (objRememberedValue28 == obj3) {
                objRememberedValue28 = Fragment$5$$ExternalSyntheticOutline0.m(1, gapComposer4);
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) objRememberedValue28;
            Playlist playlist = (Playlist) mutableStateCollectAsStateWithLifecycle3.getValue();
            if (playlist != null) {
                function0 = function03;
                boolean z8 = playlist.playlist.isEditable;
                List list7 = (List) mutableStateCollectAsStateWithLifecycle4.getValue();
                zChanged = gapComposer4.changed(mutableStateCollectAsStateWithLifecycle4);
                boolean z9 = z8;
                objRememberedValue = gapComposer4.rememberedValue();
                if (!zChanged || objRememberedValue == obj3) {
                    objRememberedValue = new SyncUtils$createPlaylist$1.AnonymousClass1((Object) snapshotStateList7, (Object) mutableStateCollectAsStateWithLifecycle4, (Object) mutableState23, (Continuation) null, (byte) 15);
                    playlistEntity = null;
                    focusRequester2 = focusRequester;
                    mutableState3 = mutableState;
                    snapshotStateList = snapshotStateList7;
                    mutableState4 = mutableState23;
                    gapComposer4.updateRememberedValue(objRememberedValue);
                } else {
                    focusRequester2 = focusRequester;
                    mutableState3 = mutableState;
                    snapshotStateList = snapshotStateList7;
                    mutableState4 = mutableState23;
                    playlistEntity = null;
                }
                Stack.LaunchedEffect(gapComposer4, list7, (Function2) objRememberedValue);
                List list8 = (List) mutableStateCollectAsStateWithLifecycle4.getValue();
                zChanged2 = gapComposer4.changed(mutableStateCollectAsStateWithLifecycle4) | gapComposer4.changedInstance(downloadUtil);
                objRememberedValue2 = gapComposer4.rememberedValue();
                if (!zChanged2 || objRememberedValue2 == obj3) {
                    objRememberedValue2 = new TopPlaylistScreenKt$TopPlaylistScreen$4$1(snapshotStateList6, downloadUtil, mutableStateCollectAsStateWithLifecycle4, parcelableSnapshotMutableIntState, null, (byte) 2);
                    snapshotStateList2 = snapshotStateList6;
                    mutableState5 = mutableStateCollectAsStateWithLifecycle4;
                    gapComposer4.updateRememberedValue(objRememberedValue2);
                } else {
                    mutableState5 = mutableStateCollectAsStateWithLifecycle4;
                    snapshotStateList2 = snapshotStateList6;
                }
                Stack.LaunchedEffect(gapComposer4, list8, (Function2) objRememberedValue2);
                objRememberedValue3 = gapComposer4.rememberedValue();
                if (objRememberedValue3 == obj3) {
                    objRememberedValue3 = Stack.mutableStateOf$default(Boolean.FALSE);
                    gapComposer4.updateRememberedValue(objRememberedValue3);
                }
                mutableState6 = (MutableState) objRememberedValue3;
                if (((Boolean) mutableState6.getValue()).booleanValue()) {
                    snapshotStateList3 = snapshotStateList2;
                    mutableState7 = mutableState21;
                    musicDatabase = musicDatabase3;
                    mutableState8 = mutableStateCollectAsStateWithLifecycle5;
                    obj2 = obj3;
                    mimesKt$$ExternalSyntheticLambda0 = mimesKt$$ExternalSyntheticLambda04;
                    z = zBooleanValue;
                    menuState = menuState2;
                    b2 = 23;
                    gapComposer4.startReplaceGroup(1367610608);
                    gapComposer4.end(false);
                    gapComposer2 = gapComposer4;
                } else {
                    gapComposer4.startReplaceGroup(-1202846259);
                    Playlist playlist2 = (Playlist) mutableStateCollectAsStateWithLifecycle3.getValue();
                    PlaylistEntity playlistEntity2 = playlist2 != null ? playlist2.playlist : playlistEntity;
                    if (playlistEntity2 == null) {
                        gapComposer4.startReplaceGroup(1366471636);
                        z7 = false;
                        gapComposer4.end(false);
                        snapshotStateList3 = snapshotStateList2;
                        mutableState7 = mutableState21;
                        musicDatabase = musicDatabase3;
                        mutableState8 = mutableStateCollectAsStateWithLifecycle5;
                        obj2 = obj3;
                        mimesKt$$ExternalSyntheticLambda0 = mimesKt$$ExternalSyntheticLambda04;
                        z = zBooleanValue;
                        menuState = menuState2;
                        b2 = 23;
                        gapComposer3 = gapComposer4;
                    } else {
                        gapComposer4.startReplaceGroup(1366471637);
                        String str = playlistEntity2.name;
                        int length = str.length();
                        snapshotStateList3 = snapshotStateList2;
                        mutableState7 = mutableState21;
                        TextFieldValue textFieldValue = new TextFieldValue(4, TextRangeKt.TextRange(length, length), str);
                        ComposableLambdaImpl composableLambdaImpl = TopPlaylistScreenKt.lambda$1599347233;
                        ComposableLambdaImpl composableLambdaImpl2 = TopPlaylistScreenKt.lambda$1768598818;
                        boolean zChangedInstance2 = gapComposer4.changedInstance(musicDatabase3) | gapComposer4.changed(playlistEntity2) | gapComposer4.changedInstance(localPlaylistViewModel3);
                        Object objRememberedValue29 = gapComposer4.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue29 == obj3) {
                            b3 = 23;
                            objRememberedValue29 = new MainActivity$$ExternalSyntheticLambda21(musicDatabase3, (Object) localPlaylistViewModel3, (Object) playlistEntity2, b3);
                            gapComposer4.updateRememberedValue(objRememberedValue29);
                        } else {
                            b3 = 23;
                        }
                        Function1 function1 = (Function1) objRememberedValue29;
                        Object objRememberedValue30 = gapComposer4.rememberedValue();
                        if (objRememberedValue30 == obj3) {
                            objRememberedValue30 = new LibrarySongsScreenKt$$ExternalSyntheticLambda17(mutableState6, (byte) 7);
                            gapComposer4.updateRememberedValue(objRememberedValue30);
                        }
                        Function0 function04 = (Function0) objRememberedValue30;
                        menuState = menuState2;
                        mimesKt$$ExternalSyntheticLambda0 = mimesKt$$ExternalSyntheticLambda04;
                        mutableState8 = mutableStateCollectAsStateWithLifecycle5;
                        b2 = b3;
                        z = zBooleanValue;
                        musicDatabase = musicDatabase3;
                        obj2 = obj3;
                        DialogKt.m1470TextFieldDialog5RwOfIE(null, composableLambdaImpl, composableLambdaImpl2, textFieldValue, false, false, 0, null, 0, function1, null, null, null, function04, false, null, gapComposer4, 432, 24576, 113649);
                        GapComposer gapComposer5 = gapComposer4;
                        z7 = false;
                        gapComposer5.end(false);
                        gapComposer3 = gapComposer5;
                    }
                    gapComposer3.end(z7);
                    gapComposer2 = gapComposer3;
                }
                objRememberedValue4 = gapComposer2.rememberedValue();
                if (objRememberedValue4 == obj2) {
                    objRememberedValue4 = Stack.mutableStateOf$default(Boolean.FALSE);
                    gapComposer2.updateRememberedValue(objRememberedValue4);
                }
                mutableState9 = (MutableState) objRememberedValue4;
                if (((Boolean) mutableState9.getValue()).booleanValue()) {
                    list = list6;
                    mutableState10 = mutableState9;
                    z2 = z9;
                    z3 = false;
                    mutableState11 = mutableState5;
                    mutableState12 = mutableStateCollectAsStateWithLifecycle3;
                    gapComposer2.startReplaceGroup(1369322800);
                    gapComposer2.end(false);
                } else {
                    gapComposer2.startReplaceGroup(1367779434);
                    Object objRememberedValue31 = gapComposer2.rememberedValue();
                    if (objRememberedValue31 == obj2) {
                        objRememberedValue31 = new LibrarySongsScreenKt$$ExternalSyntheticLambda17(mutableState9, (byte) 8);
                        gapComposer2.updateRememberedValue(objRememberedValue31);
                    }
                    MutableState mutableState24 = mutableState5;
                    mutableState12 = mutableStateCollectAsStateWithLifecycle3;
                    mutableState10 = mutableState9;
                    list = list6;
                    mutableState11 = mutableState24;
                    z2 = z9;
                    DialogKt.DefaultDialog((Function0) objRememberedValue31, null, null, null, Expect_jvmKt.rememberComposableLambda(-1568133321, new AlbumMenuKt$$ExternalSyntheticLambda16(context, mutableStateCollectAsStateWithLifecycle3, mutableState24, mutableState9, musicDatabase, z9), gapComposer2), null, Expect_jvmKt.rememberComposableLambda(-746677619, new QueueKt$$ExternalSyntheticLambda21(mutableState12, (byte) 22), gapComposer2), gapComposer2, 1597446, 46);
                    z3 = false;
                    gapComposer2.end(false);
                }
                objRememberedValue5 = gapComposer2.rememberedValue();
                if (objRememberedValue5 == obj2) {
                    objRememberedValue5 = Stack.mutableStateOf$default(Boolean.FALSE);
                    gapComposer2.updateRememberedValue(objRememberedValue5);
                }
                mutableState13 = (MutableState) objRememberedValue5;
                if (((Boolean) mutableState13.getValue()).booleanValue()) {
                    localPlaylistViewModel4 = localPlaylistViewModel3;
                    mutableState14 = mutableState6;
                    z4 = z;
                    mutableState15 = mutableState13;
                    dataStoreKt$rememberPreference$1$1 = dataStoreKt$rememberPreference$1$1RememberPreference2;
                    syncUtils = syncUtils3;
                    function02 = function0;
                    mutableState16 = mutableState7;
                    snapshotStateList4 = snapshotStateList3;
                    mimesKt$$ExternalSyntheticLambda02 = mimesKt$$ExternalSyntheticLambda0;
                    mutableState17 = mutableState8;
                    continuation = null;
                    gapComposer2.startReplaceGroup(1370870320);
                    gapComposer2.end(z3);
                } else {
                    gapComposer2.startReplaceGroup(1369485519);
                    Object objRememberedValue32 = gapComposer2.rememberedValue();
                    if (objRememberedValue32 == obj2) {
                        objRememberedValue32 = new LibrarySongsScreenKt$$ExternalSyntheticLambda17(mutableState13, (byte) 9);
                        gapComposer2.updateRememberedValue(objRememberedValue32);
                    }
                    mutableState14 = mutableState6;
                    z4 = z;
                    function02 = function0;
                    continuation = null;
                    byte b6 = b2;
                    localPlaylistViewModel4 = localPlaylistViewModel3;
                    mutableState15 = mutableState13;
                    mutableState16 = mutableState7;
                    dataStoreKt$rememberPreference$1$1 = dataStoreKt$rememberPreference$1$1RememberPreference2;
                    syncUtils = syncUtils3;
                    snapshotStateList4 = snapshotStateList3;
                    mimesKt$$ExternalSyntheticLambda02 = mimesKt$$ExternalSyntheticLambda0;
                    mutableState17 = mutableState8;
                    DialogKt.DefaultDialog((Function0) objRememberedValue32, null, null, null, Expect_jvmKt.rememberComposableLambda(1832899064, new QueueMenuKt$$ExternalSyntheticLambda9(mutableState12, mutableState13, navHostController, musicDatabase, localPlaylistViewModel4), gapComposer2), null, Expect_jvmKt.rememberComposableLambda(-1640612530, new QueueKt$$ExternalSyntheticLambda21(mutableState12, b6), gapComposer2), gapComposer2, 1597446, 46);
                    gapComposer2.end(z3);
                }
                lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(gapComposer2);
                objRememberedValue6 = gapComposer2.rememberedValue();
                if (objRememberedValue6 == obj2) {
                    objRememberedValue6 = Stack.mutableStateOf$default(continuation);
                    gapComposer2.updateRememberedValue(objRememberedValue6);
                }
                mutableState18 = (MutableState) objRememberedValue6;
                staticProvidableCompositionLocal = MainActivityKt.LocalPlayerAwareWindowInsets;
                InsetsPaddingValues insetsPaddingValuesAsPaddingValues = OffsetKt.asPaddingValues((WindowInsets) gapComposer2.consume(staticProvidableCompositionLocal), gapComposer2);
                objRememberedValue7 = gapComposer2.rememberedValue();
                if (objRememberedValue7 != obj2) {
                    objRememberedValue7 = new QueueKt$Queue$5$reorderableState$1$1(snapshotStateList4, mutableState18, continuation, (byte) 1);
                    gapComposer2.updateRememberedValue(objRememberedValue7);
                }
                reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M = CharsKt.m1880rememberReorderableLazyListStateTN_CM5M(lazyListStateRememberLazyListState, insetsPaddingValuesAsPaddingValues, (Function4) objRememberedValue7, gapComposer2, 12);
                boolValueOf = Boolean.valueOf(reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M.isAnyItemDragging());
                zChanged3 = gapComposer2.changed(reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M) | gapComposer2.changedInstance(localPlaylistViewModel4) | gapComposer2.changedInstance(musicDatabase);
                objRememberedValue8 = gapComposer2.rememberedValue();
                if (!zChanged3 || objRememberedValue8 == obj2) {
                    LocalPlaylistViewModel localPlaylistViewModel6 = localPlaylistViewModel4;
                    staticProvidableCompositionLocal2 = staticProvidableCompositionLocal;
                    reorderableLazyListState = reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M;
                    bool = boolValueOf;
                    z5 = true;
                    musicDatabase2 = musicDatabase;
                    lazyListState = lazyListStateRememberLazyListState;
                    QueueKt$Queue$5$1$1 queueKt$Queue$5$1$1 = new QueueKt$Queue$5$1$1(reorderableLazyListState, mutableState18, localPlaylistViewModel6, musicDatabase2, null, (byte) 7);
                    localPlaylistViewModel5 = localPlaylistViewModel6;
                    gapComposer2.updateRememberedValue(queueKt$Queue$5$1$1);
                    objRememberedValue8 = queueKt$Queue$5$1$1;
                } else {
                    localPlaylistViewModel5 = localPlaylistViewModel4;
                    staticProvidableCompositionLocal2 = staticProvidableCompositionLocal;
                    reorderableLazyListState = reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M;
                    bool = boolValueOf;
                    z5 = true;
                    musicDatabase2 = musicDatabase;
                    lazyListState = lazyListStateRememberLazyListState;
                }
                Stack.LaunchedEffect(gapComposer2, bool, (Function2) objRememberedValue8);
                objRememberedValue9 = gapComposer2.rememberedValue();
                if (objRememberedValue9 == obj2) {
                    objRememberedValue9 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new LazyListKt$$ExternalSyntheticLambda0(lazyListState, (byte) 6));
                    gapComposer2.updateRememberedValue(objRememberedValue9);
                }
                State state = (State) objRememberedValue9;
                FillElement fillElement = SizeKt.FillWholeMaxSize;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                int iHashCode = Long.hashCode(gapComposer2.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer2.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer2, fillElement);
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
                WindowInsets windowInsets = (WindowInsets) gapComposer2.consume(staticProvidableCompositionLocal2);
                WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                InsetsPaddingValues insetsPaddingValuesAsPaddingValues2 = OffsetKt.asPaddingValues(new UnionInsets(windowInsets, OffsetKt.current(gapComposer2).ime), gapComposer2);
                mutableState19 = mutableState17;
                z6 = z4;
                renderScriptBlurEffect$updateSurface$2$42 = renderScriptBlurEffect$updateSurface$2$4;
                snapshotStateList5 = snapshotStateList4;
                mimesKt$$ExternalSyntheticLambda03 = mimesKt$$ExternalSyntheticLambda02;
                boolean zChanged8 = gapComposer2.changed(mutableState12) | gapComposer2.changed(mutableState16) | gapComposer2.changed(mutableState11) | gapComposer2.changed(mutableState19) | gapComposer2.changed(playlistSongSortType.ordinal()) | gapComposer2.changed(z6) | gapComposer2.changed(renderScriptBlurEffect$updateSurface$2$42) | gapComposer2.changed(mimesKt$$ExternalSyntheticLambda03) | gapComposer2.changed(z2);
                dataStoreKt$rememberPreference$1$12 = dataStoreKt$rememberPreference$1$1;
                boolean zChanged9 = zChanged8 | gapComposer2.changed(dataStoreKt$rememberPreference$1$12) | gapComposer2.changedInstance(list) | gapComposer2.changed(reorderableLazyListState) | gapComposer2.changedInstance(musicDatabase2);
                syncUtils2 = syncUtils;
                zChangedInstance = zChanged9 | gapComposer2.changedInstance(syncUtils2) | gapComposer2.changed(mutableStateCollectAsStateWithLifecycle2) | gapComposer2.changed(mutableStateCollectAsStateWithLifecycle) | gapComposer2.changedInstance(hapticFeedback) | gapComposer2.changedInstance(playerConnection) | gapComposer2.changed(menuState);
                objRememberedValue10 = gapComposer2.rememberedValue();
                if (!zChangedInstance || objRememberedValue10 == obj2) {
                    final List list9 = list;
                    final MutableState mutableState25 = mutableState12;
                    final MutableState mutableState26 = mutableState11;
                    final ReorderableLazyListState reorderableLazyListState2 = reorderableLazyListState;
                    final PlaylistSongSortType playlistSongSortType4 = playlistSongSortType;
                    final MenuState menuState3 = menuState;
                    final boolean z10 = z2;
                    final MusicDatabase musicDatabase4 = musicDatabase2;
                    final MutableState mutableState27 = mutableState16;
                    objRememberedValue10 = new Function1() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            final PlaylistSongSortType playlistSongSortType5;
                            boolean z11;
                            MutableState mutableState28;
                            final MutableState mutableState29;
                            boolean z12;
                            int i7;
                            String str2;
                            Integer num;
                            LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj4;
                            lazyListIntervalContent.getClass();
                            final MutableState mutableState30 = mutableState25;
                            Playlist playlist3 = (Playlist) mutableState30.getValue();
                            MutableState mutableState31 = mutableState27;
                            final MutableState mutableState32 = mutableState26;
                            PlaylistSongSortType playlistSongSortType6 = playlistSongSortType4;
                            boolean z13 = z10;
                            MutableState mutableState33 = dataStoreKt$rememberPreference$1$12;
                            if (playlist3 == null) {
                                playlistSongSortType5 = playlistSongSortType6;
                                z11 = z13;
                                mutableState28 = mutableState33;
                                mutableState29 = mutableState31;
                                z12 = true;
                            } else if (playlist3.songCount == 0 && (num = playlist3.playlist.remoteSongCount) != null && num.intValue() == 0) {
                                LazyListIntervalContent.item$default(lazyListIntervalContent, "empty_placeholder", null, TopPlaylistScreenKt.f399lambda$412743085, 2);
                                playlistSongSortType5 = playlistSongSortType6;
                                z11 = z13;
                                mutableState28 = mutableState33;
                                mutableState29 = mutableState31;
                                z12 = true;
                            } else {
                                if (((Boolean) mutableState31.getValue()).booleanValue()) {
                                    mutableState29 = mutableState31;
                                    i7 = 2;
                                    str2 = null;
                                } else {
                                    mutableState29 = mutableState31;
                                    ComposableLambdaImpl composableLambdaImpl3 = new ComposableLambdaImpl(true, 1700853551, new AlbumMenuKt$$ExternalSyntheticLambda20(playlist3, mutableState31, snackbarHostState2, mutableState32, mutableState19, mutableState14, mutableState10, mutableState15));
                                    i7 = 2;
                                    str2 = null;
                                    LazyListIntervalContent.item$default(lazyListIntervalContent, "playlist_header", null, composableLambdaImpl3, 2);
                                }
                                z11 = z13;
                                mutableState28 = mutableState33;
                                z12 = true;
                                playlistSongSortType5 = playlistSongSortType6;
                                LazyListIntervalContent.item$default(lazyListIntervalContent, "controls_row", str2, new ComposableLambdaImpl(true, 2122362666, new HomeScreenKt$$ExternalSyntheticLambda40(playlistSongSortType6, z6, renderScriptBlurEffect$updateSurface$2$42, mimesKt$$ExternalSyntheticLambda03, z11, mutableState28)), i7);
                            }
                            final List list10 = ((Boolean) mutableState29.getValue()).booleanValue() ? list9 : snapshotStateList5;
                            TopPlaylistScreenKt$$ExternalSyntheticLambda8 topPlaylistScreenKt$$ExternalSyntheticLambda8 = new TopPlaylistScreenKt$$ExternalSyntheticLambda8((byte) 7);
                            int size3 = list10.size();
                            ScrimBlurEffect$drawEffect$$inlined$withAlpha$1$1 scrimBlurEffect$drawEffect$$inlined$withAlpha$1$1 = new ScrimBlurEffect$drawEffect$$inlined$withAlpha$1$1(topPlaylistScreenKt$$ExternalSyntheticLambda8, list10, (byte) 3);
                            AlarmSettingsKt$AlarmEditorDialog$lambda$27$0$0$$inlined$items$default$3 alarmSettingsKt$AlarmEditorDialog$lambda$27$0$0$$inlined$items$default$3 = new AlarmSettingsKt$AlarmEditorDialog$lambda$27$0$0$$inlined$items$default$3(list10, (byte) 7);
                            boolean z14 = z12;
                            final ReorderableLazyListState reorderableLazyListState3 = reorderableLazyListState2;
                            final MusicDatabase musicDatabase5 = musicDatabase4;
                            final SyncUtils syncUtils4 = syncUtils2;
                            final SnapshotStateList snapshotStateList8 = snapshotStateList;
                            final HapticFeedback hapticFeedback2 = hapticFeedback;
                            final State state2 = mutableStateCollectAsStateWithLifecycle2;
                            final PlayerConnection playerConnection4 = playerConnection;
                            final State state3 = mutableStateCollectAsStateWithLifecycle;
                            final MutableState mutableState34 = mutableState2;
                            final MutableState mutableState35 = mutableState4;
                            final MenuState menuState4 = menuState3;
                            final List list11 = list10;
                            final MutableState mutableState36 = mutableState28;
                            final boolean z15 = z11;
                            lazyListIntervalContent.items(size3, scrimBlurEffect$drawEffect$$inlined$withAlpha$1$1, alarmSettingsKt$AlarmEditorDialog$lambda$27$0$0$$inlined$items$default$3, new ComposableLambdaImpl(z14, 2039820996, new Function4() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$LocalPlaylistScreen$lambda$57$0$0$$inlined$itemsIndexed$default$3
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj5, Object obj6, Object obj7, Object obj8) {
                                    int i8;
                                    final LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj5;
                                    final int iIntValue = ((Number) obj6).intValue();
                                    Composer composer2 = (Composer) obj7;
                                    int iIntValue2 = ((Number) obj8).intValue();
                                    if ((iIntValue2 & 6) == 0) {
                                        i8 = (((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2) | iIntValue2;
                                    } else {
                                        i8 = iIntValue2;
                                    }
                                    if ((iIntValue2 & 48) == 0) {
                                        i8 |= ((GapComposer) composer2).changed(iIntValue) ? 32 : 16;
                                    }
                                    int i9 = i8;
                                    GapComposer gapComposer6 = (GapComposer) composer2;
                                    if (gapComposer6.shouldExecute(i9 & 1, (i9 & 147) != 146)) {
                                        final PlaylistSong playlistSong2 = (PlaylistSong) list10.get(iIntValue);
                                        gapComposer6.startReplaceGroup(-1047776051);
                                        Integer numValueOf = Integer.valueOf(playlistSong2.map.id);
                                        final MutableState mutableState37 = mutableState36;
                                        final MutableState mutableState38 = mutableState29;
                                        final MutableState mutableState39 = mutableState30;
                                        final MusicDatabase musicDatabase6 = musicDatabase5;
                                        final SyncUtils syncUtils5 = syncUtils4;
                                        final SnapshotStateList snapshotStateList9 = snapshotStateList8;
                                        final HapticFeedback hapticFeedback3 = hapticFeedback2;
                                        final List list12 = list11;
                                        final State state4 = state2;
                                        final PlayerConnection playerConnection5 = playerConnection4;
                                        final MutableState mutableState40 = mutableState32;
                                        final State state5 = state3;
                                        final MutableState mutableState41 = mutableState34;
                                        final MutableState mutableState42 = mutableState35;
                                        final MenuState menuState5 = menuState4;
                                        final PlaylistSongSortType playlistSongSortType7 = playlistSongSortType5;
                                        final boolean z16 = z15;
                                        CharsKt.ReorderableItem(lazyItemScopeImpl, reorderableLazyListState3, numValueOf, null, false, null, Expect_jvmKt.rememberComposableLambda(137257390, new Function4() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$LocalPlaylistScreen$13$1$1$3$1
                                            @Override // kotlin.jvm.functions.Function4
                                            public final Object invoke(Object obj9, Object obj10, Object obj11, Object obj12) {
                                                SwipeToDismissBoxValue swipeToDismissBoxValue;
                                                Object obj13;
                                                SwipeToDismissBoxState swipeToDismissBoxState;
                                                DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$13;
                                                final ReorderableCollectionItemScopeImpl reorderableCollectionItemScopeImpl = (ReorderableCollectionItemScopeImpl) obj9;
                                                ((Boolean) obj10).getClass();
                                                Composer composer3 = (Composer) obj11;
                                                int iIntValue3 = ((Number) obj12).intValue();
                                                reorderableCollectionItemScopeImpl.getClass();
                                                byte b7 = 2;
                                                if ((iIntValue3 & 6) == 0) {
                                                    iIntValue3 |= ((GapComposer) composer3).changed(reorderableCollectionItemScopeImpl) ? 4 : 2;
                                                }
                                                GapComposer gapComposer7 = (GapComposer) composer3;
                                                if (gapComposer7.shouldExecute(iIntValue3 & 1, (iIntValue3 & 131) != 130)) {
                                                    final PlaylistSong playlistSong3 = playlistSong2;
                                                    MutableState mutableStateRememberUpdatedState = Stack.rememberUpdatedState(playlistSong3, gapComposer7);
                                                    Preferences$Key preferences$Key3 = PreferenceKeysKt.SwipeToRemoveSongKey;
                                                    Boolean bool3 = Boolean.FALSE;
                                                    DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference3 = UtilsKt.rememberPreference(preferences$Key3, bool3, gapComposer7, 48);
                                                    Object objRememberedValue33 = gapComposer7.rememberedValue();
                                                    Object obj14 = Composer.Companion.Empty;
                                                    if (objRememberedValue33 == obj14) {
                                                        objRememberedValue33 = CachePlaylistScreenKt$CachePlaylistScreen$sortedSongs$1$sorted$3$1.INSTANCE$1;
                                                        gapComposer7.updateRememberedValue(objRememberedValue33);
                                                    }
                                                    SwipeToDismissBoxState swipeToDismissBoxStateRememberSwipeToDismissBoxState = ScrimKt.rememberSwipeToDismissBoxState((Function1) objRememberedValue33, gapComposer7);
                                                    Object objRememberedValue34 = gapComposer7.rememberedValue();
                                                    if (objRememberedValue34 == obj14) {
                                                        objRememberedValue34 = Stack.mutableStateOf$default(bool3);
                                                        gapComposer7.updateRememberedValue(objRememberedValue34);
                                                    }
                                                    MutableState mutableState43 = (MutableState) objRememberedValue34;
                                                    SwipeToDismissBoxValue currentValue = swipeToDismissBoxStateRememberSwipeToDismissBoxState.getCurrentValue();
                                                    boolean zChangedInstance3 = gapComposer7.changedInstance(swipeToDismissBoxStateRememberSwipeToDismissBoxState) | gapComposer7.changed(dataStoreKt$rememberPreference$1$1RememberPreference3);
                                                    final MutableState mutableState44 = mutableState39;
                                                    boolean zChanged10 = zChangedInstance3 | gapComposer7.changed(mutableState44) | gapComposer7.changed(mutableStateRememberUpdatedState) | gapComposer7.changedInstance(musicDatabase6) | gapComposer7.changedInstance(syncUtils5);
                                                    Object objRememberedValue35 = gapComposer7.rememberedValue();
                                                    if (zChanged10 || objRememberedValue35 == obj14) {
                                                        swipeToDismissBoxValue = currentValue;
                                                        obj13 = obj14;
                                                        Object playerKt$BottomSheetPlayer$13$1 = new PlayerKt$BottomSheetPlayer$13$1(swipeToDismissBoxStateRememberSwipeToDismissBoxState, dataStoreKt$rememberPreference$1$1RememberPreference3, mutableState43, musicDatabase6, syncUtils5, mutableState44, mutableStateRememberUpdatedState, (Continuation) null);
                                                        swipeToDismissBoxState = swipeToDismissBoxStateRememberSwipeToDismissBoxState;
                                                        dataStoreKt$rememberPreference$1$13 = dataStoreKt$rememberPreference$1$1RememberPreference3;
                                                        gapComposer7.updateRememberedValue(playerKt$BottomSheetPlayer$13$1);
                                                        objRememberedValue35 = playerKt$BottomSheetPlayer$13$1;
                                                    } else {
                                                        swipeToDismissBoxState = swipeToDismissBoxStateRememberSwipeToDismissBoxState;
                                                        swipeToDismissBoxValue = currentValue;
                                                        obj13 = obj14;
                                                        dataStoreKt$rememberPreference$1$13 = dataStoreKt$rememberPreference$1$1RememberPreference3;
                                                    }
                                                    Stack.LaunchedEffect(gapComposer7, swipeToDismissBoxValue, (Function2) objRememberedValue35);
                                                    boolean zChangedInstance4 = gapComposer7.changedInstance(playlistSong3);
                                                    Object objRememberedValue36 = gapComposer7.rememberedValue();
                                                    if (zChangedInstance4 || objRememberedValue36 == obj13) {
                                                        objRememberedValue36 = new ScrimBlurEffect$drawEffect$$inlined$withAlpha$1$1(snapshotStateList9, playlistSong3, b7);
                                                        gapComposer7.updateRememberedValue(objRememberedValue36);
                                                    }
                                                    final Function1 function12 = (Function1) objRememberedValue36;
                                                    final MutableState mutableState45 = mutableState37;
                                                    final MutableState mutableState46 = mutableState38;
                                                    final HapticFeedback hapticFeedback4 = hapticFeedback3;
                                                    final List list13 = list12;
                                                    final int i10 = iIntValue;
                                                    final State state6 = state4;
                                                    final PlayerConnection playerConnection6 = playerConnection5;
                                                    final MutableState mutableState47 = mutableState40;
                                                    final State state7 = state5;
                                                    final SnapshotStateList snapshotStateList10 = snapshotStateList9;
                                                    final MutableState mutableState48 = mutableState41;
                                                    final MutableState mutableState49 = mutableState42;
                                                    final MenuState menuState6 = menuState5;
                                                    final PlaylistSongSortType playlistSongSortType8 = playlistSongSortType7;
                                                    final boolean z17 = z16;
                                                    ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(227958157, new Function2() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$LocalPlaylistScreen$13$1$1$3$1$content$1
                                                        @Override // kotlin.jvm.functions.Function2
                                                        public final Object invoke(Object obj15, Object obj16) {
                                                            Song song;
                                                            boolean z18;
                                                            NeverEqualPolicy neverEqualPolicy;
                                                            Function1 function13;
                                                            Modifier modifier;
                                                            Composer composer4 = (Composer) obj15;
                                                            int iIntValue4 = ((Number) obj16).intValue();
                                                            GapComposer gapComposer8 = (GapComposer) composer4;
                                                            if (gapComposer8.shouldExecute(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                                                final PlaylistSong playlistSong4 = playlistSong3;
                                                                Song song2 = playlistSong4.song;
                                                                String str3 = song2.song.id;
                                                                State state8 = state6;
                                                                MediaMetadata mediaMetadata = (MediaMetadata) state8.getValue();
                                                                boolean zAreEqual = Intrinsics.areEqual(str3, mediaMetadata != null ? mediaMetadata.id : null);
                                                                boolean zBooleanValue2 = ((Boolean) state7.getValue()).booleanValue();
                                                                Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f);
                                                                boolean zChangedInstance5 = gapComposer8.changedInstance(hapticFeedback4);
                                                                Function1 function14 = function12;
                                                                boolean zChanged11 = zChangedInstance5 | gapComposer8.changed(function14) | gapComposer8.changedInstance(playlistSong4);
                                                                List list14 = list13;
                                                                boolean zChangedInstance6 = zChanged11 | gapComposer8.changedInstance(list14) | gapComposer8.changed(i10);
                                                                Object objRememberedValue37 = gapComposer8.rememberedValue();
                                                                NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
                                                                if (zChangedInstance6 || objRememberedValue37 == neverEqualPolicy2) {
                                                                    song = song2;
                                                                    z18 = zAreEqual;
                                                                    neverEqualPolicy = neverEqualPolicy2;
                                                                    function13 = function14;
                                                                    modifier = modifierFillMaxWidth;
                                                                    OnlinePlaylistScreenKt$OnlinePlaylistScreen$4$1$1$2$4$1$1 onlinePlaylistScreenKt$OnlinePlaylistScreen$4$1$1$2$4$1$1 = new OnlinePlaylistScreenKt$OnlinePlaylistScreen$4$1$1$2$4$1$1(hapticFeedback4, function12, playlistSong4, i10, list14, snapshotStateList10, mutableState48, mutableState49, (byte) 1);
                                                                    gapComposer8.updateRememberedValue(onlinePlaylistScreenKt$OnlinePlaylistScreen$4$1$1$2$4$1$1);
                                                                    objRememberedValue37 = onlinePlaylistScreenKt$OnlinePlaylistScreen$4$1$1$2$4$1$1;
                                                                } else {
                                                                    song = song2;
                                                                    z18 = zAreEqual;
                                                                    modifier = modifierFillMaxWidth;
                                                                    function13 = function14;
                                                                    neverEqualPolicy = neverEqualPolicy2;
                                                                }
                                                                Function0 function05 = (Function0) objRememberedValue37;
                                                                boolean zChanged12 = gapComposer8.changed(function13) | gapComposer8.changedInstance(playlistSong4) | gapComposer8.changed(state8);
                                                                PlayerConnection playerConnection7 = playerConnection6;
                                                                boolean zChangedInstance7 = zChanged12 | gapComposer8.changedInstance(playerConnection7);
                                                                final MutableState mutableState50 = mutableState44;
                                                                boolean zChanged13 = zChangedInstance7 | gapComposer8.changed(mutableState50);
                                                                MutableState mutableState51 = mutableState47;
                                                                boolean zChanged14 = zChanged13 | gapComposer8.changed(mutableState51);
                                                                Object objRememberedValue38 = gapComposer8.rememberedValue();
                                                                if (zChanged14 || objRememberedValue38 == neverEqualPolicy) {
                                                                    TopPlaylistScreenKt$TopPlaylistScreen$8$1$1$4$2$1 topPlaylistScreenKt$TopPlaylistScreen$8$1$1$4$2$1 = new TopPlaylistScreenKt$TopPlaylistScreen$8$1$1$4$2$1(function12, snapshotStateList10, playlistSong4, playerConnection7, mutableState48, state6, mutableState50, mutableState51);
                                                                    gapComposer8.updateRememberedValue(topPlaylistScreenKt$TopPlaylistScreen$8$1$1$4$2$1);
                                                                    objRememberedValue38 = topPlaylistScreenKt$TopPlaylistScreen$8$1$1$4$2$1;
                                                                }
                                                                Modifier modifierM48combinedClickablehoGz1lA$default = ImageKt.m48combinedClickablehoGz1lA$default(modifier, false, function05, (Function0) objRememberedValue38, 239);
                                                                final MutableState mutableState52 = mutableState45;
                                                                final MutableState mutableState53 = mutableState46;
                                                                final SnapshotStateList snapshotStateList11 = snapshotStateList10;
                                                                final Function1 function15 = function12;
                                                                final MenuState menuState7 = menuState6;
                                                                final PlaylistSongSortType playlistSongSortType9 = playlistSongSortType8;
                                                                final boolean z19 = z17;
                                                                final ReorderableCollectionItemScopeImpl reorderableCollectionItemScopeImpl2 = reorderableCollectionItemScopeImpl;
                                                                final MutableState mutableState54 = mutableState48;
                                                                MenuKt.SongListItem(song, modifierM48combinedClickablehoGz1lA$default, null, false, true, false, null, null, z18, zBooleanValue2, false, Expect_jvmKt.rememberComposableLambda(-385861879, new Function3() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$LocalPlaylistScreen$13$1$1$3$1$content$1.3
                                                                    @Override // kotlin.jvm.functions.Function3
                                                                    public final Object invoke(Object obj17, Object obj18, Object obj19) {
                                                                        Composer composer5 = (Composer) obj18;
                                                                        int iIntValue5 = ((Number) obj19).intValue();
                                                                        ((RowScope) obj17).getClass();
                                                                        GapComposer gapComposer9 = (GapComposer) composer5;
                                                                        if (gapComposer9.shouldExecute(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                                            MutableState mutableState55 = mutableState54;
                                                                            boolean zLocalPlaylistScreen$lambda$21 = LocalPlaylistScreenKt.LocalPlaylistScreen$lambda$21(mutableState55);
                                                                            PlaylistSong playlistSong5 = playlistSong4;
                                                                            if (zLocalPlaylistScreen$lambda$21) {
                                                                                gapComposer9.startReplaceGroup(-1878693020);
                                                                                CardKt.Checkbox(snapshotStateList11.contains(Integer.valueOf(playlistSong5.map.id)), function15, null, false, null, gapComposer9, 0);
                                                                                gapComposer9.end(false);
                                                                            } else {
                                                                                gapComposer9.startReplaceGroup(-1878365474);
                                                                                MenuState menuState8 = menuState7;
                                                                                boolean zChanged15 = gapComposer9.changed(menuState8) | gapComposer9.changedInstance(playlistSong5);
                                                                                MutableState mutableState56 = mutableState50;
                                                                                boolean zChanged16 = zChanged15 | gapComposer9.changed(mutableState56);
                                                                                Object objRememberedValue39 = gapComposer9.rememberedValue();
                                                                                NeverEqualPolicy neverEqualPolicy3 = Composer.Companion.Empty;
                                                                                if (zChanged16 || objRememberedValue39 == neverEqualPolicy3) {
                                                                                    objRememberedValue39 = new AccountScreenKt$AccountScreen$1$1$11$1$1(menuState8, (Object) playlistSong5, (Object) mutableState56, (byte) 3);
                                                                                    gapComposer9.updateRememberedValue(objRememberedValue39);
                                                                                }
                                                                                CardKt.IconButton((Function0) objRememberedValue39, null, false, null, null, TopPlaylistScreenKt.lambda$1093025671, gapComposer9, 1572864, 62);
                                                                                GapComposer gapComposer10 = gapComposer9;
                                                                                if (playlistSongSortType9 != PlaylistSongSortType.CUSTOM || ((Boolean) mutableState52.getValue()).booleanValue() || ((Boolean) mutableState55.getValue()).booleanValue() || ((Boolean) mutableState53.getValue()).booleanValue() || !z19) {
                                                                                    gapComposer10.startReplaceGroup(-1876681895);
                                                                                    gapComposer10.end(false);
                                                                                } else {
                                                                                    gapComposer10.startReplaceGroup(-1877247924);
                                                                                    Object objRememberedValue40 = gapComposer10.rememberedValue();
                                                                                    if (objRememberedValue40 == neverEqualPolicy3) {
                                                                                        objRememberedValue40 = LocalPlaylistScreenKt$LocalPlaylistScreen$13$1$1$3$1$content$1$3$2$1.INSTANCE;
                                                                                        gapComposer10.updateRememberedValue(objRememberedValue40);
                                                                                    }
                                                                                    CardKt.IconButton((Function0) objRememberedValue40, Modifier.Companion.$$INSTANCE.then(new ComposedModifier(new ReorderableCollectionItemScopeImpl$draggableHandle$1(reorderableCollectionItemScopeImpl2, DragGestureDetector$Press.INSTANCE, ReorderableLazyCollectionState$findTargetItem$1.INSTANCE$1, Scroller$ScrollInfo$Companion$Null$1.INSTANCE$1))), false, null, null, TopPlaylistScreenKt.lambda$1521997836, gapComposer10, 1572870, 60);
                                                                                    gapComposer10 = gapComposer10;
                                                                                    gapComposer10.end(false);
                                                                                }
                                                                                gapComposer10.end(false);
                                                                            }
                                                                        } else {
                                                                            gapComposer9.skipToGroupEnd();
                                                                        }
                                                                        return Unit.INSTANCE;
                                                                    }
                                                                }, gapComposer8), null, gapComposer8, 24576, 384, 10732);
                                                            } else {
                                                                gapComposer8.skipToGroupEnd();
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    }, gapComposer7);
                                                    boolean zBooleanValue2 = ((Boolean) mutableState37.getValue()).booleanValue();
                                                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                    LazyItemScopeImpl lazyItemScopeImpl2 = lazyItemScopeImpl;
                                                    if (zBooleanValue2 || LocalPlaylistScreenKt.LocalPlaylistScreen$lambda$21(mutableState41) || !((Boolean) dataStoreKt$rememberPreference$1$13.getValue()).booleanValue()) {
                                                        gapComposer7.startReplaceGroup(234329596);
                                                        Modifier modifierAnimateItem$default = LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, companion);
                                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                                        int iHashCode2 = Long.hashCode(gapComposer7.compositeKeyHashCode);
                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer7.currentCompositionLocalScope();
                                                        Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer7, modifierAnimateItem$default);
                                                        ComposeUiNode.Companion.getClass();
                                                        gapComposer7.startReusableNode();
                                                        if (gapComposer7.inserting) {
                                                            gapComposer7.createNode(LayoutNode.Constructor);
                                                        } else {
                                                            gapComposer7.useNode();
                                                        }
                                                        Stack.m390setimpl(gapComposer7, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                                                        Stack.m390setimpl(gapComposer7, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                        Stack.m390setimpl(gapComposer7, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                                                        Stack.m389reconcileimpl(gapComposer7);
                                                        Stack.m390setimpl(gapComposer7, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                                                        composableLambdaImplRememberComposableLambda.invoke((Object) gapComposer7, (Object) 6);
                                                        gapComposer7.end(true);
                                                        gapComposer7.end(false);
                                                    } else {
                                                        gapComposer7.startReplaceGroup(234491726);
                                                        ScrimKt.SwipeToDismissBox(swipeToDismissBoxState, TopPlaylistScreenKt.f407lambda$965880408, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, companion), false, false, false, null, Expect_jvmKt.rememberComposableLambda(680189614, new QueueKt$Queue$5$4$1$1$4$1.AnonymousClass2(composableLambdaImplRememberComposableLambda, (byte) 1), gapComposer7), gapComposer7, 12582968, 120);
                                                        gapComposer7.end(false);
                                                    }
                                                } else {
                                                    gapComposer7.skipToGroupEnd();
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }, gapComposer6), gapComposer6, (i9 & 14) | 1572864);
                                        gapComposer6.end(false);
                                    } else {
                                        gapComposer6.skipToGroupEnd();
                                    }
                                    return Unit.INSTANCE;
                                }
                            }));
                            return Unit.INSTANCE;
                        }
                    };
                    snackbarHostState = snackbarHostState2;
                    mutableState20 = mutableState26;
                    gapComposer2.updateRememberedValue(objRememberedValue10);
                } else {
                    mutableState20 = mutableState11;
                    snackbarHostState = snackbarHostState2;
                }
                GapComposer gapComposer6 = gapComposer2;
                LazyListState lazyListState2 = lazyListState;
                IntMath.LazyColumn(null, lazyListState2, insetsPaddingValuesAsPaddingValues2, null, null, null, false, null, (Function1) objRememberedValue10, gapComposer6, 0, 505);
                InsetsPaddingValues insetsPaddingValuesAsPaddingValues3 = OffsetKt.asPaddingValues(new UnionInsets((WindowInsets) gapComposer6.consume(staticProvidableCompositionLocal2), OffsetKt.current(gapComposer6).ime), gapComposer6);
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Modifier modifierPadding = OffsetKt.padding(companion, insetsPaddingValuesAsPaddingValues3);
                BiasAlignment biasAlignment = Alignment.Companion.CenterEnd;
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                DialogKt.m1466DraggableScrollbartao0HgU(lazyListState2, boxScopeInstance.align(modifierPadding, biasAlignment), 0L, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0, 0, 2, gapComposer6, 0);
                navHostController2 = navHostController;
                ?? r7 = z5;
                MenuKt.m1493TopAppBarGHTll3U(Expect_jvmKt.rememberComposableLambda(967669844, new PlayerKt$$ExternalSyntheticLambda78(snapshotStateList, focusRequester2, mutableState3, mutableState2, mutableState16, state, mutableState12), gapComposer6), null, Expect_jvmKt.rememberComposableLambda(1181286930, new StatsScreenKt$$ExternalSyntheticLambda19(function02, mutableState16, mutableState3, navHostController, mutableState2, (byte) 2), gapComposer6), Expect_jvmKt.rememberComposableLambda(646929993, new QueueMenuKt$$ExternalSyntheticLambda12((List) snapshotStateList, mutableState20, (Object) menuState, (Object) mutableState16, (Object) mutableState2, (Function) function02, (byte) 9), gapComposer6), CropImageView.DEFAULT_ASPECT_RATIO, null, null, null, gapComposer6, 3462, 242);
                ?? r15 = gapComposer6;
                WindowInsets windowInsets2 = (WindowInsets) r15.consume(staticProvidableCompositionLocal2);
                WeakHashMap weakHashMap2 = WindowInsetsHolder.viewMap;
                ScrimKt.SnackbarHost(snackbarHostState, boxScopeInstance.align(OffsetKt.windowInsetsPadding(companion, new UnionInsets(windowInsets2, OffsetKt.current(r15).ime)), Alignment.Companion.BottomCenter), null, r15, 6, 4);
                r15.end(r7);
                localPlaylistViewModel2 = localPlaylistViewModel5;
                b = r7;
                gapComposer = r15;
            } else {
                function0 = function03;
            }
            List list72 = (List) mutableStateCollectAsStateWithLifecycle4.getValue();
            zChanged = gapComposer4.changed(mutableStateCollectAsStateWithLifecycle4);
            boolean z92 = z8;
            objRememberedValue = gapComposer4.rememberedValue();
            if (zChanged) {
                objRememberedValue = new SyncUtils$createPlaylist$1.AnonymousClass1((Object) snapshotStateList7, (Object) mutableStateCollectAsStateWithLifecycle4, (Object) mutableState23, (Continuation) null, (byte) 15);
                playlistEntity = null;
                focusRequester2 = focusRequester;
                mutableState3 = mutableState;
                snapshotStateList = snapshotStateList7;
                mutableState4 = mutableState23;
                gapComposer4.updateRememberedValue(objRememberedValue);
                Stack.LaunchedEffect(gapComposer4, list72, (Function2) objRememberedValue);
                List list82 = (List) mutableStateCollectAsStateWithLifecycle4.getValue();
                zChanged2 = gapComposer4.changed(mutableStateCollectAsStateWithLifecycle4) | gapComposer4.changedInstance(downloadUtil);
                objRememberedValue2 = gapComposer4.rememberedValue();
                if (zChanged2) {
                    objRememberedValue2 = new TopPlaylistScreenKt$TopPlaylistScreen$4$1(snapshotStateList6, downloadUtil, mutableStateCollectAsStateWithLifecycle4, parcelableSnapshotMutableIntState, null, (byte) 2);
                    snapshotStateList2 = snapshotStateList6;
                    mutableState5 = mutableStateCollectAsStateWithLifecycle4;
                    gapComposer4.updateRememberedValue(objRememberedValue2);
                    Stack.LaunchedEffect(gapComposer4, list82, (Function2) objRememberedValue2);
                    objRememberedValue3 = gapComposer4.rememberedValue();
                    if (objRememberedValue3 == obj3) {
                    }
                    mutableState6 = (MutableState) objRememberedValue3;
                    if (((Boolean) mutableState6.getValue()).booleanValue()) {
                    }
                    objRememberedValue4 = gapComposer2.rememberedValue();
                    if (objRememberedValue4 == obj2) {
                    }
                    mutableState9 = (MutableState) objRememberedValue4;
                    if (((Boolean) mutableState9.getValue()).booleanValue()) {
                    }
                    objRememberedValue5 = gapComposer2.rememberedValue();
                    if (objRememberedValue5 == obj2) {
                    }
                    mutableState13 = (MutableState) objRememberedValue5;
                    if (((Boolean) mutableState13.getValue()).booleanValue()) {
                    }
                    lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(gapComposer2);
                    objRememberedValue6 = gapComposer2.rememberedValue();
                    if (objRememberedValue6 == obj2) {
                    }
                    mutableState18 = (MutableState) objRememberedValue6;
                    staticProvidableCompositionLocal = MainActivityKt.LocalPlayerAwareWindowInsets;
                    InsetsPaddingValues insetsPaddingValuesAsPaddingValues4 = OffsetKt.asPaddingValues((WindowInsets) gapComposer2.consume(staticProvidableCompositionLocal), gapComposer2);
                    objRememberedValue7 = gapComposer2.rememberedValue();
                    if (objRememberedValue7 != obj2) {
                    }
                    reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M = CharsKt.m1880rememberReorderableLazyListStateTN_CM5M(lazyListStateRememberLazyListState, insetsPaddingValuesAsPaddingValues4, (Function4) objRememberedValue7, gapComposer2, 12);
                    boolValueOf = Boolean.valueOf(reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M.isAnyItemDragging());
                    zChanged3 = gapComposer2.changed(reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M) | gapComposer2.changedInstance(localPlaylistViewModel4) | gapComposer2.changedInstance(musicDatabase);
                    objRememberedValue8 = gapComposer2.rememberedValue();
                    if (zChanged3) {
                        LocalPlaylistViewModel localPlaylistViewModel62 = localPlaylistViewModel4;
                        staticProvidableCompositionLocal2 = staticProvidableCompositionLocal;
                        reorderableLazyListState = reorderableLazyListStateM1880rememberReorderableLazyListStateTN_CM5M;
                        bool = boolValueOf;
                        z5 = true;
                        musicDatabase2 = musicDatabase;
                        lazyListState = lazyListStateRememberLazyListState;
                        QueueKt$Queue$5$1$1 queueKt$Queue$5$1$12 = new QueueKt$Queue$5$1$1(reorderableLazyListState, mutableState18, localPlaylistViewModel62, musicDatabase2, null, (byte) 7);
                        localPlaylistViewModel5 = localPlaylistViewModel62;
                        gapComposer2.updateRememberedValue(queueKt$Queue$5$1$12);
                        objRememberedValue8 = queueKt$Queue$5$1$12;
                        Stack.LaunchedEffect(gapComposer2, bool, (Function2) objRememberedValue8);
                        objRememberedValue9 = gapComposer2.rememberedValue();
                        if (objRememberedValue9 == obj2) {
                        }
                        State state2 = (State) objRememberedValue9;
                        FillElement fillElement2 = SizeKt.FillWholeMaxSize;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                        int iHashCode2 = Long.hashCode(gapComposer2.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer2.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer2, fillElement2);
                        ComposeUiNode.Companion.getClass();
                        gapComposer2.startReusableNode();
                        if (gapComposer2.inserting) {
                        }
                        Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                        Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        Stack.m390setimpl(gapComposer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                        Stack.m389reconcileimpl(gapComposer2);
                        Stack.m390setimpl(gapComposer2, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                        WindowInsets windowInsets3 = (WindowInsets) gapComposer2.consume(staticProvidableCompositionLocal2);
                        WeakHashMap weakHashMap3 = WindowInsetsHolder.viewMap;
                        InsetsPaddingValues insetsPaddingValuesAsPaddingValues22 = OffsetKt.asPaddingValues(new UnionInsets(windowInsets3, OffsetKt.current(gapComposer2).ime), gapComposer2);
                        mutableState19 = mutableState17;
                        z6 = z4;
                        renderScriptBlurEffect$updateSurface$2$42 = renderScriptBlurEffect$updateSurface$2$4;
                        snapshotStateList5 = snapshotStateList4;
                        mimesKt$$ExternalSyntheticLambda03 = mimesKt$$ExternalSyntheticLambda02;
                        boolean zChanged82 = gapComposer2.changed(mutableState12) | gapComposer2.changed(mutableState16) | gapComposer2.changed(mutableState11) | gapComposer2.changed(mutableState19) | gapComposer2.changed(playlistSongSortType.ordinal()) | gapComposer2.changed(z6) | gapComposer2.changed(renderScriptBlurEffect$updateSurface$2$42) | gapComposer2.changed(mimesKt$$ExternalSyntheticLambda03) | gapComposer2.changed(z2);
                        dataStoreKt$rememberPreference$1$12 = dataStoreKt$rememberPreference$1$1;
                        boolean zChanged92 = zChanged82 | gapComposer2.changed(dataStoreKt$rememberPreference$1$12) | gapComposer2.changedInstance(list) | gapComposer2.changed(reorderableLazyListState) | gapComposer2.changedInstance(musicDatabase2);
                        syncUtils2 = syncUtils;
                        zChangedInstance = zChanged92 | gapComposer2.changedInstance(syncUtils2) | gapComposer2.changed(mutableStateCollectAsStateWithLifecycle2) | gapComposer2.changed(mutableStateCollectAsStateWithLifecycle) | gapComposer2.changedInstance(hapticFeedback) | gapComposer2.changedInstance(playerConnection) | gapComposer2.changed(menuState);
                        objRememberedValue10 = gapComposer2.rememberedValue();
                        if (zChangedInstance) {
                            final List list92 = list;
                            final MutableState mutableState252 = mutableState12;
                            final MutableState mutableState262 = mutableState11;
                            final ReorderableLazyListState reorderableLazyListState22 = reorderableLazyListState;
                            final PlaylistSongSortType playlistSongSortType42 = playlistSongSortType;
                            final MenuState menuState32 = menuState;
                            final boolean z102 = z2;
                            final MusicDatabase musicDatabase42 = musicDatabase2;
                            final MutableState mutableState272 = mutableState16;
                            objRememberedValue10 = new Function1() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    final PlaylistSongSortType playlistSongSortType5;
                                    boolean z11;
                                    MutableState mutableState28;
                                    final MutableState mutableState29;
                                    boolean z12;
                                    int i7;
                                    String str2;
                                    Integer num;
                                    LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj4;
                                    lazyListIntervalContent.getClass();
                                    final MutableState mutableState30 = mutableState252;
                                    Playlist playlist3 = (Playlist) mutableState30.getValue();
                                    MutableState mutableState31 = mutableState272;
                                    final MutableState mutableState32 = mutableState262;
                                    PlaylistSongSortType playlistSongSortType6 = playlistSongSortType42;
                                    boolean z13 = z102;
                                    MutableState mutableState33 = dataStoreKt$rememberPreference$1$12;
                                    if (playlist3 == null) {
                                        playlistSongSortType5 = playlistSongSortType6;
                                        z11 = z13;
                                        mutableState28 = mutableState33;
                                        mutableState29 = mutableState31;
                                        z12 = true;
                                    } else if (playlist3.songCount == 0 && (num = playlist3.playlist.remoteSongCount) != null && num.intValue() == 0) {
                                        LazyListIntervalContent.item$default(lazyListIntervalContent, "empty_placeholder", null, TopPlaylistScreenKt.f399lambda$412743085, 2);
                                        playlistSongSortType5 = playlistSongSortType6;
                                        z11 = z13;
                                        mutableState28 = mutableState33;
                                        mutableState29 = mutableState31;
                                        z12 = true;
                                    } else {
                                        if (((Boolean) mutableState31.getValue()).booleanValue()) {
                                            mutableState29 = mutableState31;
                                            i7 = 2;
                                            str2 = null;
                                        } else {
                                            mutableState29 = mutableState31;
                                            ComposableLambdaImpl composableLambdaImpl3 = new ComposableLambdaImpl(true, 1700853551, new AlbumMenuKt$$ExternalSyntheticLambda20(playlist3, mutableState31, snackbarHostState2, mutableState32, mutableState19, mutableState14, mutableState10, mutableState15));
                                            i7 = 2;
                                            str2 = null;
                                            LazyListIntervalContent.item$default(lazyListIntervalContent, "playlist_header", null, composableLambdaImpl3, 2);
                                        }
                                        z11 = z13;
                                        mutableState28 = mutableState33;
                                        z12 = true;
                                        playlistSongSortType5 = playlistSongSortType6;
                                        LazyListIntervalContent.item$default(lazyListIntervalContent, "controls_row", str2, new ComposableLambdaImpl(true, 2122362666, new HomeScreenKt$$ExternalSyntheticLambda40(playlistSongSortType6, z6, renderScriptBlurEffect$updateSurface$2$42, mimesKt$$ExternalSyntheticLambda03, z11, mutableState28)), i7);
                                    }
                                    final List list10 = ((Boolean) mutableState29.getValue()).booleanValue() ? list92 : snapshotStateList5;
                                    TopPlaylistScreenKt$$ExternalSyntheticLambda8 topPlaylistScreenKt$$ExternalSyntheticLambda8 = new TopPlaylistScreenKt$$ExternalSyntheticLambda8((byte) 7);
                                    int size3 = list10.size();
                                    ScrimBlurEffect$drawEffect$$inlined$withAlpha$1$1 scrimBlurEffect$drawEffect$$inlined$withAlpha$1$1 = new ScrimBlurEffect$drawEffect$$inlined$withAlpha$1$1(topPlaylistScreenKt$$ExternalSyntheticLambda8, list10, (byte) 3);
                                    AlarmSettingsKt$AlarmEditorDialog$lambda$27$0$0$$inlined$items$default$3 alarmSettingsKt$AlarmEditorDialog$lambda$27$0$0$$inlined$items$default$3 = new AlarmSettingsKt$AlarmEditorDialog$lambda$27$0$0$$inlined$items$default$3(list10, (byte) 7);
                                    boolean z14 = z12;
                                    final ReorderableLazyListState reorderableLazyListState3 = reorderableLazyListState22;
                                    final MusicDatabase musicDatabase5 = musicDatabase42;
                                    final SyncUtils syncUtils4 = syncUtils2;
                                    final SnapshotStateList snapshotStateList8 = snapshotStateList;
                                    final HapticFeedback hapticFeedback2 = hapticFeedback;
                                    final State state22 = mutableStateCollectAsStateWithLifecycle2;
                                    final PlayerConnection playerConnection4 = playerConnection;
                                    final State state3 = mutableStateCollectAsStateWithLifecycle;
                                    final MutableState mutableState34 = mutableState2;
                                    final MutableState mutableState35 = mutableState4;
                                    final MenuState menuState4 = menuState32;
                                    final List list11 = list10;
                                    final MutableState mutableState36 = mutableState28;
                                    final boolean z15 = z11;
                                    lazyListIntervalContent.items(size3, scrimBlurEffect$drawEffect$$inlined$withAlpha$1$1, alarmSettingsKt$AlarmEditorDialog$lambda$27$0$0$$inlined$items$default$3, new ComposableLambdaImpl(z14, 2039820996, new Function4() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$LocalPlaylistScreen$lambda$57$0$0$$inlined$itemsIndexed$default$3
                                        @Override // kotlin.jvm.functions.Function4
                                        public final Object invoke(Object obj5, Object obj6, Object obj7, Object obj8) {
                                            int i8;
                                            final LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj5;
                                            final int iIntValue = ((Number) obj6).intValue();
                                            Composer composer2 = (Composer) obj7;
                                            int iIntValue2 = ((Number) obj8).intValue();
                                            if ((iIntValue2 & 6) == 0) {
                                                i8 = (((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2) | iIntValue2;
                                            } else {
                                                i8 = iIntValue2;
                                            }
                                            if ((iIntValue2 & 48) == 0) {
                                                i8 |= ((GapComposer) composer2).changed(iIntValue) ? 32 : 16;
                                            }
                                            int i9 = i8;
                                            GapComposer gapComposer62 = (GapComposer) composer2;
                                            if (gapComposer62.shouldExecute(i9 & 1, (i9 & 147) != 146)) {
                                                final PlaylistSong playlistSong2 = (PlaylistSong) list10.get(iIntValue);
                                                gapComposer62.startReplaceGroup(-1047776051);
                                                Integer numValueOf = Integer.valueOf(playlistSong2.map.id);
                                                final MutableState mutableState37 = mutableState36;
                                                final MutableState mutableState38 = mutableState29;
                                                final MutableState mutableState39 = mutableState30;
                                                final MusicDatabase musicDatabase6 = musicDatabase5;
                                                final SyncUtils syncUtils5 = syncUtils4;
                                                final SnapshotStateList snapshotStateList9 = snapshotStateList8;
                                                final HapticFeedback hapticFeedback3 = hapticFeedback2;
                                                final List list12 = list11;
                                                final State state4 = state22;
                                                final PlayerConnection playerConnection5 = playerConnection4;
                                                final MutableState mutableState40 = mutableState32;
                                                final State state5 = state3;
                                                final MutableState mutableState41 = mutableState34;
                                                final MutableState mutableState42 = mutableState35;
                                                final MenuState menuState5 = menuState4;
                                                final PlaylistSongSortType playlistSongSortType7 = playlistSongSortType5;
                                                final boolean z16 = z15;
                                                CharsKt.ReorderableItem(lazyItemScopeImpl, reorderableLazyListState3, numValueOf, null, false, null, Expect_jvmKt.rememberComposableLambda(137257390, new Function4() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$LocalPlaylistScreen$13$1$1$3$1
                                                    @Override // kotlin.jvm.functions.Function4
                                                    public final Object invoke(Object obj9, Object obj10, Object obj11, Object obj12) {
                                                        SwipeToDismissBoxValue swipeToDismissBoxValue;
                                                        Object obj13;
                                                        SwipeToDismissBoxState swipeToDismissBoxState;
                                                        DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$13;
                                                        final ReorderableCollectionItemScopeImpl reorderableCollectionItemScopeImpl = (ReorderableCollectionItemScopeImpl) obj9;
                                                        ((Boolean) obj10).getClass();
                                                        Composer composer3 = (Composer) obj11;
                                                        int iIntValue3 = ((Number) obj12).intValue();
                                                        reorderableCollectionItemScopeImpl.getClass();
                                                        byte b7 = 2;
                                                        if ((iIntValue3 & 6) == 0) {
                                                            iIntValue3 |= ((GapComposer) composer3).changed(reorderableCollectionItemScopeImpl) ? 4 : 2;
                                                        }
                                                        GapComposer gapComposer7 = (GapComposer) composer3;
                                                        if (gapComposer7.shouldExecute(iIntValue3 & 1, (iIntValue3 & 131) != 130)) {
                                                            final PlaylistSong playlistSong3 = playlistSong2;
                                                            MutableState mutableStateRememberUpdatedState = Stack.rememberUpdatedState(playlistSong3, gapComposer7);
                                                            Preferences$Key preferences$Key3 = PreferenceKeysKt.SwipeToRemoveSongKey;
                                                            Boolean bool3 = Boolean.FALSE;
                                                            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference3 = UtilsKt.rememberPreference(preferences$Key3, bool3, gapComposer7, 48);
                                                            Object objRememberedValue33 = gapComposer7.rememberedValue();
                                                            Object obj14 = Composer.Companion.Empty;
                                                            if (objRememberedValue33 == obj14) {
                                                                objRememberedValue33 = CachePlaylistScreenKt$CachePlaylistScreen$sortedSongs$1$sorted$3$1.INSTANCE$1;
                                                                gapComposer7.updateRememberedValue(objRememberedValue33);
                                                            }
                                                            SwipeToDismissBoxState swipeToDismissBoxStateRememberSwipeToDismissBoxState = ScrimKt.rememberSwipeToDismissBoxState((Function1) objRememberedValue33, gapComposer7);
                                                            Object objRememberedValue34 = gapComposer7.rememberedValue();
                                                            if (objRememberedValue34 == obj14) {
                                                                objRememberedValue34 = Stack.mutableStateOf$default(bool3);
                                                                gapComposer7.updateRememberedValue(objRememberedValue34);
                                                            }
                                                            MutableState mutableState43 = (MutableState) objRememberedValue34;
                                                            SwipeToDismissBoxValue currentValue = swipeToDismissBoxStateRememberSwipeToDismissBoxState.getCurrentValue();
                                                            boolean zChangedInstance3 = gapComposer7.changedInstance(swipeToDismissBoxStateRememberSwipeToDismissBoxState) | gapComposer7.changed(dataStoreKt$rememberPreference$1$1RememberPreference3);
                                                            final MutableState mutableState44 = mutableState39;
                                                            boolean zChanged10 = zChangedInstance3 | gapComposer7.changed(mutableState44) | gapComposer7.changed(mutableStateRememberUpdatedState) | gapComposer7.changedInstance(musicDatabase6) | gapComposer7.changedInstance(syncUtils5);
                                                            Object objRememberedValue35 = gapComposer7.rememberedValue();
                                                            if (zChanged10 || objRememberedValue35 == obj14) {
                                                                swipeToDismissBoxValue = currentValue;
                                                                obj13 = obj14;
                                                                Object playerKt$BottomSheetPlayer$13$1 = new PlayerKt$BottomSheetPlayer$13$1(swipeToDismissBoxStateRememberSwipeToDismissBoxState, dataStoreKt$rememberPreference$1$1RememberPreference3, mutableState43, musicDatabase6, syncUtils5, mutableState44, mutableStateRememberUpdatedState, (Continuation) null);
                                                                swipeToDismissBoxState = swipeToDismissBoxStateRememberSwipeToDismissBoxState;
                                                                dataStoreKt$rememberPreference$1$13 = dataStoreKt$rememberPreference$1$1RememberPreference3;
                                                                gapComposer7.updateRememberedValue(playerKt$BottomSheetPlayer$13$1);
                                                                objRememberedValue35 = playerKt$BottomSheetPlayer$13$1;
                                                            } else {
                                                                swipeToDismissBoxState = swipeToDismissBoxStateRememberSwipeToDismissBoxState;
                                                                swipeToDismissBoxValue = currentValue;
                                                                obj13 = obj14;
                                                                dataStoreKt$rememberPreference$1$13 = dataStoreKt$rememberPreference$1$1RememberPreference3;
                                                            }
                                                            Stack.LaunchedEffect(gapComposer7, swipeToDismissBoxValue, (Function2) objRememberedValue35);
                                                            boolean zChangedInstance4 = gapComposer7.changedInstance(playlistSong3);
                                                            Object objRememberedValue36 = gapComposer7.rememberedValue();
                                                            if (zChangedInstance4 || objRememberedValue36 == obj13) {
                                                                objRememberedValue36 = new ScrimBlurEffect$drawEffect$$inlined$withAlpha$1$1(snapshotStateList9, playlistSong3, b7);
                                                                gapComposer7.updateRememberedValue(objRememberedValue36);
                                                            }
                                                            final Function1 function12 = (Function1) objRememberedValue36;
                                                            final MutableState mutableState45 = mutableState37;
                                                            final MutableState mutableState46 = mutableState38;
                                                            final HapticFeedback hapticFeedback4 = hapticFeedback3;
                                                            final List list13 = list12;
                                                            final int i10 = iIntValue;
                                                            final State state6 = state4;
                                                            final PlayerConnection playerConnection6 = playerConnection5;
                                                            final MutableState mutableState47 = mutableState40;
                                                            final State state7 = state5;
                                                            final SnapshotStateList snapshotStateList10 = snapshotStateList9;
                                                            final MutableState mutableState48 = mutableState41;
                                                            final MutableState mutableState49 = mutableState42;
                                                            final MenuState menuState6 = menuState5;
                                                            final PlaylistSongSortType playlistSongSortType8 = playlistSongSortType7;
                                                            final boolean z17 = z16;
                                                            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(227958157, new Function2() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$LocalPlaylistScreen$13$1$1$3$1$content$1
                                                                @Override // kotlin.jvm.functions.Function2
                                                                public final Object invoke(Object obj15, Object obj16) {
                                                                    Song song;
                                                                    boolean z18;
                                                                    NeverEqualPolicy neverEqualPolicy;
                                                                    Function1 function13;
                                                                    Modifier modifier;
                                                                    Composer composer4 = (Composer) obj15;
                                                                    int iIntValue4 = ((Number) obj16).intValue();
                                                                    GapComposer gapComposer8 = (GapComposer) composer4;
                                                                    if (gapComposer8.shouldExecute(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                                                        final PlaylistSong playlistSong4 = playlistSong3;
                                                                        Song song2 = playlistSong4.song;
                                                                        String str3 = song2.song.id;
                                                                        State state8 = state6;
                                                                        MediaMetadata mediaMetadata = (MediaMetadata) state8.getValue();
                                                                        boolean zAreEqual = Intrinsics.areEqual(str3, mediaMetadata != null ? mediaMetadata.id : null);
                                                                        boolean zBooleanValue2 = ((Boolean) state7.getValue()).booleanValue();
                                                                        Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f);
                                                                        boolean zChangedInstance5 = gapComposer8.changedInstance(hapticFeedback4);
                                                                        Function1 function14 = function12;
                                                                        boolean zChanged11 = zChangedInstance5 | gapComposer8.changed(function14) | gapComposer8.changedInstance(playlistSong4);
                                                                        List list14 = list13;
                                                                        boolean zChangedInstance6 = zChanged11 | gapComposer8.changedInstance(list14) | gapComposer8.changed(i10);
                                                                        Object objRememberedValue37 = gapComposer8.rememberedValue();
                                                                        NeverEqualPolicy neverEqualPolicy2 = Composer.Companion.Empty;
                                                                        if (zChangedInstance6 || objRememberedValue37 == neverEqualPolicy2) {
                                                                            song = song2;
                                                                            z18 = zAreEqual;
                                                                            neverEqualPolicy = neverEqualPolicy2;
                                                                            function13 = function14;
                                                                            modifier = modifierFillMaxWidth;
                                                                            OnlinePlaylistScreenKt$OnlinePlaylistScreen$4$1$1$2$4$1$1 onlinePlaylistScreenKt$OnlinePlaylistScreen$4$1$1$2$4$1$1 = new OnlinePlaylistScreenKt$OnlinePlaylistScreen$4$1$1$2$4$1$1(hapticFeedback4, function12, playlistSong4, i10, list14, snapshotStateList10, mutableState48, mutableState49, (byte) 1);
                                                                            gapComposer8.updateRememberedValue(onlinePlaylistScreenKt$OnlinePlaylistScreen$4$1$1$2$4$1$1);
                                                                            objRememberedValue37 = onlinePlaylistScreenKt$OnlinePlaylistScreen$4$1$1$2$4$1$1;
                                                                        } else {
                                                                            song = song2;
                                                                            z18 = zAreEqual;
                                                                            modifier = modifierFillMaxWidth;
                                                                            function13 = function14;
                                                                            neverEqualPolicy = neverEqualPolicy2;
                                                                        }
                                                                        Function0 function05 = (Function0) objRememberedValue37;
                                                                        boolean zChanged12 = gapComposer8.changed(function13) | gapComposer8.changedInstance(playlistSong4) | gapComposer8.changed(state8);
                                                                        PlayerConnection playerConnection7 = playerConnection6;
                                                                        boolean zChangedInstance7 = zChanged12 | gapComposer8.changedInstance(playerConnection7);
                                                                        final MutableState mutableState50 = mutableState44;
                                                                        boolean zChanged13 = zChangedInstance7 | gapComposer8.changed(mutableState50);
                                                                        MutableState mutableState51 = mutableState47;
                                                                        boolean zChanged14 = zChanged13 | gapComposer8.changed(mutableState51);
                                                                        Object objRememberedValue38 = gapComposer8.rememberedValue();
                                                                        if (zChanged14 || objRememberedValue38 == neverEqualPolicy) {
                                                                            TopPlaylistScreenKt$TopPlaylistScreen$8$1$1$4$2$1 topPlaylistScreenKt$TopPlaylistScreen$8$1$1$4$2$1 = new TopPlaylistScreenKt$TopPlaylistScreen$8$1$1$4$2$1(function12, snapshotStateList10, playlistSong4, playerConnection7, mutableState48, state6, mutableState50, mutableState51);
                                                                            gapComposer8.updateRememberedValue(topPlaylistScreenKt$TopPlaylistScreen$8$1$1$4$2$1);
                                                                            objRememberedValue38 = topPlaylistScreenKt$TopPlaylistScreen$8$1$1$4$2$1;
                                                                        }
                                                                        Modifier modifierM48combinedClickablehoGz1lA$default = ImageKt.m48combinedClickablehoGz1lA$default(modifier, false, function05, (Function0) objRememberedValue38, 239);
                                                                        final MutableState mutableState52 = mutableState45;
                                                                        final MutableState mutableState53 = mutableState46;
                                                                        final SnapshotStateList snapshotStateList11 = snapshotStateList10;
                                                                        final Function1 function15 = function12;
                                                                        final MenuState menuState7 = menuState6;
                                                                        final PlaylistSongSortType playlistSongSortType9 = playlistSongSortType8;
                                                                        final boolean z19 = z17;
                                                                        final ReorderableCollectionItemScopeImpl reorderableCollectionItemScopeImpl2 = reorderableCollectionItemScopeImpl;
                                                                        final MutableState mutableState54 = mutableState48;
                                                                        MenuKt.SongListItem(song, modifierM48combinedClickablehoGz1lA$default, null, false, true, false, null, null, z18, zBooleanValue2, false, Expect_jvmKt.rememberComposableLambda(-385861879, new Function3() { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$LocalPlaylistScreen$13$1$1$3$1$content$1.3
                                                                            @Override // kotlin.jvm.functions.Function3
                                                                            public final Object invoke(Object obj17, Object obj18, Object obj19) {
                                                                                Composer composer5 = (Composer) obj18;
                                                                                int iIntValue5 = ((Number) obj19).intValue();
                                                                                ((RowScope) obj17).getClass();
                                                                                GapComposer gapComposer9 = (GapComposer) composer5;
                                                                                if (gapComposer9.shouldExecute(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                                                                                    MutableState mutableState55 = mutableState54;
                                                                                    boolean zLocalPlaylistScreen$lambda$21 = LocalPlaylistScreenKt.LocalPlaylistScreen$lambda$21(mutableState55);
                                                                                    PlaylistSong playlistSong5 = playlistSong4;
                                                                                    if (zLocalPlaylistScreen$lambda$21) {
                                                                                        gapComposer9.startReplaceGroup(-1878693020);
                                                                                        CardKt.Checkbox(snapshotStateList11.contains(Integer.valueOf(playlistSong5.map.id)), function15, null, false, null, gapComposer9, 0);
                                                                                        gapComposer9.end(false);
                                                                                    } else {
                                                                                        gapComposer9.startReplaceGroup(-1878365474);
                                                                                        MenuState menuState8 = menuState7;
                                                                                        boolean zChanged15 = gapComposer9.changed(menuState8) | gapComposer9.changedInstance(playlistSong5);
                                                                                        MutableState mutableState56 = mutableState50;
                                                                                        boolean zChanged16 = zChanged15 | gapComposer9.changed(mutableState56);
                                                                                        Object objRememberedValue39 = gapComposer9.rememberedValue();
                                                                                        NeverEqualPolicy neverEqualPolicy3 = Composer.Companion.Empty;
                                                                                        if (zChanged16 || objRememberedValue39 == neverEqualPolicy3) {
                                                                                            objRememberedValue39 = new AccountScreenKt$AccountScreen$1$1$11$1$1(menuState8, (Object) playlistSong5, (Object) mutableState56, (byte) 3);
                                                                                            gapComposer9.updateRememberedValue(objRememberedValue39);
                                                                                        }
                                                                                        CardKt.IconButton((Function0) objRememberedValue39, null, false, null, null, TopPlaylistScreenKt.lambda$1093025671, gapComposer9, 1572864, 62);
                                                                                        GapComposer gapComposer10 = gapComposer9;
                                                                                        if (playlistSongSortType9 != PlaylistSongSortType.CUSTOM || ((Boolean) mutableState52.getValue()).booleanValue() || ((Boolean) mutableState55.getValue()).booleanValue() || ((Boolean) mutableState53.getValue()).booleanValue() || !z19) {
                                                                                            gapComposer10.startReplaceGroup(-1876681895);
                                                                                            gapComposer10.end(false);
                                                                                        } else {
                                                                                            gapComposer10.startReplaceGroup(-1877247924);
                                                                                            Object objRememberedValue40 = gapComposer10.rememberedValue();
                                                                                            if (objRememberedValue40 == neverEqualPolicy3) {
                                                                                                objRememberedValue40 = LocalPlaylistScreenKt$LocalPlaylistScreen$13$1$1$3$1$content$1$3$2$1.INSTANCE;
                                                                                                gapComposer10.updateRememberedValue(objRememberedValue40);
                                                                                            }
                                                                                            CardKt.IconButton((Function0) objRememberedValue40, Modifier.Companion.$$INSTANCE.then(new ComposedModifier(new ReorderableCollectionItemScopeImpl$draggableHandle$1(reorderableCollectionItemScopeImpl2, DragGestureDetector$Press.INSTANCE, ReorderableLazyCollectionState$findTargetItem$1.INSTANCE$1, Scroller$ScrollInfo$Companion$Null$1.INSTANCE$1))), false, null, null, TopPlaylistScreenKt.lambda$1521997836, gapComposer10, 1572870, 60);
                                                                                            gapComposer10 = gapComposer10;
                                                                                            gapComposer10.end(false);
                                                                                        }
                                                                                        gapComposer10.end(false);
                                                                                    }
                                                                                } else {
                                                                                    gapComposer9.skipToGroupEnd();
                                                                                }
                                                                                return Unit.INSTANCE;
                                                                            }
                                                                        }, gapComposer8), null, gapComposer8, 24576, 384, 10732);
                                                                    } else {
                                                                        gapComposer8.skipToGroupEnd();
                                                                    }
                                                                    return Unit.INSTANCE;
                                                                }
                                                            }, gapComposer7);
                                                            boolean zBooleanValue2 = ((Boolean) mutableState37.getValue()).booleanValue();
                                                            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                                            LazyItemScopeImpl lazyItemScopeImpl2 = lazyItemScopeImpl;
                                                            if (zBooleanValue2 || LocalPlaylistScreenKt.LocalPlaylistScreen$lambda$21(mutableState41) || !((Boolean) dataStoreKt$rememberPreference$1$13.getValue()).booleanValue()) {
                                                                gapComposer7.startReplaceGroup(234329596);
                                                                Modifier modifierAnimateItem$default = LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, companion2);
                                                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy22 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                                                int iHashCode22 = Long.hashCode(gapComposer7.compositeKeyHashCode);
                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope22 = gapComposer7.currentCompositionLocalScope();
                                                                Modifier modifierMaterializeModifier22 = ZIndexModifierKt.materializeModifier(gapComposer7, modifierAnimateItem$default);
                                                                ComposeUiNode.Companion.getClass();
                                                                gapComposer7.startReusableNode();
                                                                if (gapComposer7.inserting) {
                                                                    gapComposer7.createNode(LayoutNode.Constructor);
                                                                } else {
                                                                    gapComposer7.useNode();
                                                                }
                                                                Stack.m390setimpl(gapComposer7, measurePolicyMaybeCachedBoxMeasurePolicy22, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                Stack.m390setimpl(gapComposer7, persistentCompositionLocalHashMapCurrentCompositionLocalScope22, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                Stack.m390setimpl(gapComposer7, Integer.valueOf(iHashCode22), ComposeUiNode.Companion.SetCompositeKeyHash);
                                                                Stack.m389reconcileimpl(gapComposer7);
                                                                Stack.m390setimpl(gapComposer7, modifierMaterializeModifier22, ComposeUiNode.Companion.SetModifier);
                                                                composableLambdaImplRememberComposableLambda.invoke((Object) gapComposer7, (Object) 6);
                                                                gapComposer7.end(true);
                                                                gapComposer7.end(false);
                                                            } else {
                                                                gapComposer7.startReplaceGroup(234491726);
                                                                ScrimKt.SwipeToDismissBox(swipeToDismissBoxState, TopPlaylistScreenKt.f407lambda$965880408, LazyItemScopeImpl.animateItem$default(lazyItemScopeImpl2, companion2), false, false, false, null, Expect_jvmKt.rememberComposableLambda(680189614, new QueueKt$Queue$5$4$1$1$4$1.AnonymousClass2(composableLambdaImplRememberComposableLambda, (byte) 1), gapComposer7), gapComposer7, 12582968, 120);
                                                                gapComposer7.end(false);
                                                            }
                                                        } else {
                                                            gapComposer7.skipToGroupEnd();
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }, gapComposer62), gapComposer62, (i9 & 14) | 1572864);
                                                gapComposer62.end(false);
                                            } else {
                                                gapComposer62.skipToGroupEnd();
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }));
                                    return Unit.INSTANCE;
                                }
                            };
                            snackbarHostState = snackbarHostState2;
                            mutableState20 = mutableState262;
                            gapComposer2.updateRememberedValue(objRememberedValue10);
                            GapComposer gapComposer62 = gapComposer2;
                            LazyListState lazyListState22 = lazyListState;
                            IntMath.LazyColumn(null, lazyListState22, insetsPaddingValuesAsPaddingValues22, null, null, null, false, null, (Function1) objRememberedValue10, gapComposer62, 0, 505);
                            InsetsPaddingValues insetsPaddingValuesAsPaddingValues32 = OffsetKt.asPaddingValues(new UnionInsets((WindowInsets) gapComposer62.consume(staticProvidableCompositionLocal2), OffsetKt.current(gapComposer62).ime), gapComposer62);
                            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                            Modifier modifierPadding2 = OffsetKt.padding(companion2, insetsPaddingValuesAsPaddingValues32);
                            BiasAlignment biasAlignment2 = Alignment.Companion.CenterEnd;
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            DialogKt.m1466DraggableScrollbartao0HgU(lazyListState22, boxScopeInstance2.align(modifierPadding2, biasAlignment2), 0L, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0, 0, 2, gapComposer62, 0);
                            navHostController2 = navHostController;
                            ?? r72 = z5;
                            MenuKt.m1493TopAppBarGHTll3U(Expect_jvmKt.rememberComposableLambda(967669844, new PlayerKt$$ExternalSyntheticLambda78(snapshotStateList, focusRequester2, mutableState3, mutableState2, mutableState16, state2, mutableState12), gapComposer62), null, Expect_jvmKt.rememberComposableLambda(1181286930, new StatsScreenKt$$ExternalSyntheticLambda19(function02, mutableState16, mutableState3, navHostController, mutableState2, (byte) 2), gapComposer62), Expect_jvmKt.rememberComposableLambda(646929993, new QueueMenuKt$$ExternalSyntheticLambda12((List) snapshotStateList, mutableState20, (Object) menuState, (Object) mutableState16, (Object) mutableState2, (Function) function02, (byte) 9), gapComposer62), CropImageView.DEFAULT_ASPECT_RATIO, null, null, null, gapComposer62, 3462, 242);
                            ?? r152 = gapComposer62;
                            WindowInsets windowInsets22 = (WindowInsets) r152.consume(staticProvidableCompositionLocal2);
                            WeakHashMap weakHashMap22 = WindowInsetsHolder.viewMap;
                            ScrimKt.SnackbarHost(snackbarHostState, boxScopeInstance2.align(OffsetKt.windowInsetsPadding(companion2, new UnionInsets(windowInsets22, OffsetKt.current(r152).ime)), Alignment.Companion.BottomCenter), null, r152, 6, 4);
                            r152.end(r72);
                            localPlaylistViewModel2 = localPlaylistViewModel5;
                            b = r72;
                            gapComposer = r152;
                        }
                    }
                }
            }
        } else {
            b = 1;
            navHostController2 = navHostController;
            gapComposer4.skipToGroupEnd();
            localPlaylistViewModel2 = localPlaylistViewModel;
            gapComposer = gapComposer4;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            recomposeScopeImplEndRestartGroup2.block = new Function2(navHostController2, localPlaylistViewModel2, i, b) { // from class: com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$$ExternalSyntheticLambda0
                public final /* synthetic */ byte $r8$classId;
                public final /* synthetic */ NavHostController f$0;
                public final /* synthetic */ LocalPlaylistViewModel f$1;

                {
                    this.$r8$classId = b;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj32, Object obj4) {
                    byte b52 = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    LocalPlaylistViewModel localPlaylistViewModel63 = this.f$1;
                    NavHostController navHostController3 = this.f$0;
                    Composer composer2 = (Composer) obj32;
                    ((Integer) obj4).getClass();
                    switch (b52) {
                        case 0:
                            LocalPlaylistScreenKt.LocalPlaylistScreen(navHostController3, localPlaylistViewModel63, composer2, Stack.updateChangedFlags(1));
                            break;
                        default:
                            LocalPlaylistScreenKt.LocalPlaylistScreen(navHostController3, localPlaylistViewModel63, composer2, Stack.updateChangedFlags(1));
                            break;
                    }
                    return unit;
                }
            };
        }
    }

    public static final boolean LocalPlaylistScreen$lambda$21(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }
}
