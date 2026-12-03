package com.metrolist.music;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.collection.ArrayMap;
import androidx.collection.internal.Lock;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.Transition$animateTo$1$1$1;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.text.KeyboardActionRunner;
import androidx.compose.material3.IconKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.text.MultiParagraph$$ExternalSyntheticLambda1;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$1;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import androidx.navigation.NavHostController;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import coil3.util.FileSystemsKt;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.Artist;
import com.metrolist.innertube.models.ArtistItem;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.YTItem;
import com.metrolist.innertube.pages.AlbumPage;
import com.metrolist.innertube.pages.ArtistPage;
import com.metrolist.innertube.pages.HomePage;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.db.Converters;
import com.metrolist.music.db.DatabaseDao$$ExternalSyntheticLambda0;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.metrolist.music.db.DatabaseDao_Impl$$ExternalSyntheticLambda120;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.AlbumArtistMap;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.FormatEntity;
import com.metrolist.music.db.entities.LyricsEntity;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongAlbumMap;
import com.metrolist.music.db.entities.SongArtistMap;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.db.entities.SongWithStats;
import com.metrolist.music.listentogether.ListenTogetherManager;
import com.metrolist.music.lyrics.LyricsProviderRegistry;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.MusicService$$ExternalSyntheticLambda7;
import com.metrolist.music.playback.alarm.MusicAlarmStore$loadBlocking$1;
import com.metrolist.music.ui.component.DraggableLyricsProviderItem;
import com.metrolist.music.ui.component.ItemsKt$$ExternalSyntheticLambda9;
import com.metrolist.music.ui.menu.AlbumMenuKt;
import com.metrolist.music.ui.menu.CustomThumbnailMenuKt$$ExternalSyntheticLambda2;
import com.metrolist.music.ui.menu.PlayerMenuKt$$ExternalSyntheticLambda67;
import com.metrolist.music.ui.menu.QueueMenuKt$QueueMenu$7$1$1$1;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda4;
import com.metrolist.music.ui.menu.SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3;
import com.metrolist.music.ui.menu.YouTubePlaylistMenuKt$YouTubePlaylistMenu$lambda$35$0$$inlined$items$default$4;
import com.metrolist.music.ui.menu.YouTubeSongMenuKt$YouTubeSongMenu$8$1$1$3$1$1;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda74;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda21;
import com.metrolist.music.ui.screens.AccountScreenKt$AccountScreen$lambda$9$0$$inlined$itemsIndexed$default$4;
import com.metrolist.music.ui.screens.HomeScreenKt$$ExternalSyntheticLambda104;
import com.metrolist.music.ui.screens.HomeScreenKt$HomeScreen$lambda$52$0$2$0$3$0$0$$inlined$items$default$4;
import com.metrolist.music.ui.screens.HomeSection;
import com.metrolist.music.ui.screens.StatsScreenKt$StatsScreen$6$1$1$10$2$1$1;
import com.metrolist.music.ui.screens.StatsScreenKt$StatsScreen$lambda$56$0$0$$inlined$items$3;
import com.metrolist.music.ui.screens.artist.ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1;
import com.metrolist.music.ui.screens.equalizer.EQViewModel;
import com.metrolist.music.ui.screens.library.LibraryScreenKt;
import com.metrolist.music.ui.screens.library.LibraryScreenKt$$ExternalSyntheticLambda7;
import com.metrolist.music.ui.screens.search.LocalSearchScreenKt$$ExternalSyntheticLambda5;
import com.metrolist.music.ui.screens.settings.AlarmSettingsKt$AlarmEditorDialog$lambda$27$0$0$$inlined$items$default$3;
import com.metrolist.music.ui.theme.UiStyle;
import com.metrolist.music.ui.utils.YouTubeUtilsKt;
import com.metrolist.music.utils.ArtistNameAliases;
import com.metrolist.music.utils.DataStoreKt$get$1;
import com.metrolist.music.utils.InnerTubeXPlayer$$ExternalSyntheticLambda3;
import com.metrolist.music.utils.SyncOperation;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.SyncUtils$createPlaylist$1;
import com.metrolist.music.utils.UtilsKt;
import com.metrolist.music.viewmodels.LocalPlaylistViewModel;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import dev.chrisbanes.haze.ScrimBlurEffect$drawEffect$$inlined$withAlpha$1$1;
import io.ktor.http.CodecsKt$$ExternalSyntheticLambda0;
import io.ktor.http.LinkHeader;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;
import kotlin.text.HexFormatKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.ConnectionPool;
import okhttp3.internal.ws.RealWebSocket$$ExternalSyntheticLambda2;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class MainActivity$$ExternalSyntheticLambda21 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ MainActivity$$ExternalSyntheticLambda21(State state, NavHostController navHostController, MutableState mutableState) {
        this.$r8$classId = (byte) 24;
        this.f$1 = state;
        this.f$0 = navHostController;
        this.f$2 = mutableState;
    }

    private final Object invoke$com$metrolist$music$ui$component$GlassComponentsKt$$ExternalSyntheticLambda5(Object obj) {
        State state = (State) this.f$0;
        State state2 = (State) this.f$1;
        State state3 = (State) this.f$2;
        CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
        cacheDrawScope.getClass();
        int iRoundToInt = MathKt.roundToInt(Float.intBitsToFloat((int) (cacheDrawScope.cacheParams.mo398getSizeNHjbRc() >> 32)));
        if (iRoundToInt < 1) {
            iRoundToInt = 1;
        }
        int iRoundToInt2 = MathKt.roundToInt(Float.intBitsToFloat((int) (cacheDrawScope.cacheParams.mo398getSizeNHjbRc() & 4294967295L)));
        if (iRoundToInt2 < 1) {
            iRoundToInt2 = 1;
        }
        int i = iRoundToInt / 4;
        if (i < 1) {
            i = 1;
        }
        int i2 = iRoundToInt2 / 4;
        int i3 = i2 >= 1 ? i2 : 1;
        AndroidImageBitmap androidImageBitmapM488ImageBitmapx__hDU$default = ColorKt.m488ImageBitmapx__hDU$default(i, i3, 0, 28);
        CanvasDrawScope canvasDrawScope = new CanvasDrawScope();
        LayoutDirection layoutDirection = cacheDrawScope.cacheParams.getLayoutDirection();
        AndroidCanvas androidCanvasActualCanvas = AndroidCanvas_androidKt.ActualCanvas(androidImageBitmapM488ImageBitmapx__hDU$default);
        float f = i;
        float f2 = i3;
        int i4 = iRoundToInt2;
        CanvasDrawScope.DrawParams drawParams = canvasDrawScope.drawParams;
        Density density = drawParams.density;
        LayoutDirection layoutDirection2 = drawParams.layoutDirection;
        Canvas canvas = drawParams.canvas;
        long j = drawParams.size;
        drawParams.density = cacheDrawScope;
        drawParams.layoutDirection = layoutDirection;
        drawParams.canvas = androidCanvasActualCanvas;
        drawParams.size = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        androidCanvasActualCanvas.save();
        Color color = (Color) state.getValue();
        long j2 = color.value;
        DrawScope.m549drawRectAsUm42w$default(canvasDrawScope, Lock.m10radialGradientP_VxKs$default(CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{color, new Color(0L)}), (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) & 4294967295L) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) << 32), 1.15f * f), 0L, 0L, CropImageView.DEFAULT_ASPECT_RATIO, null, null, 0, 126);
        Color color2 = (Color) state2.getValue();
        long j3 = color2.value;
        DrawScope.m549drawRectAsUm42w$default(canvasDrawScope, Lock.m10radialGradientP_VxKs$default(CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{color2, new Color(0L)}), (Float.floatToRawIntBits(f * 1.0f) << 32) | (Float.floatToRawIntBits(0.42f * f2) & 4294967295L), 0.95f * f), 0L, 0L, CropImageView.DEFAULT_ASPECT_RATIO, null, null, 0, 126);
        Color color3 = (Color) state3.getValue();
        long j4 = color3.value;
        DrawScope.m549drawRectAsUm42w$default(canvasDrawScope, Lock.m10radialGradientP_VxKs$default(CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{color3, new Color(0L)}), (Float.floatToRawIntBits(f2 * 1.0f) & 4294967295L) | (Float.floatToRawIntBits(0.05f * f) << 32), 1.1f * f), 0L, 0L, CropImageView.DEFAULT_ASPECT_RATIO, null, null, 0, 126);
        androidCanvasActualCanvas.restore();
        drawParams.density = density;
        drawParams.layoutDirection = layoutDirection2;
        drawParams.canvas = canvas;
        drawParams.size = j;
        return cacheDrawScope.onDrawWithContent(new CodecsKt$$ExternalSyntheticLambda0(new MultiParagraph$$ExternalSyntheticLambda1(androidImageBitmapM488ImageBitmapx__hDU$default, iRoundToInt, i4, (byte) 2), (byte) 11));
    }

    private final Object invoke$com$metrolist$music$ui$menu$PlayerMenuKt$$ExternalSyntheticLambda29(Object obj) {
        MutableState mutableState = (MutableState) this.f$0;
        MutableState mutableState2 = (MutableState) this.f$1;
        ListenTogetherManager listenTogetherManager = (ListenTogetherManager) this.f$2;
        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
        lazyListIntervalContent.getClass();
        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -1286807175, new QueueKt$$ExternalSyntheticLambda21(mutableState, (byte) 11)), 3);
        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.lambda$1395532898, 3);
        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -2137553087, new PlayerMenuKt$$ExternalSyntheticLambda67(mutableState2, listenTogetherManager, mutableState, (byte) 0)), 3);
        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.f87lambda$1375671776, 3);
        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -613790465, new PlayerMenuKt$$ExternalSyntheticLambda67(mutableState2, mutableState, listenTogetherManager)), 3);
        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.lambda$148090846, 3);
        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 909972157, new PlayerMenuKt$$ExternalSyntheticLambda67(mutableState2, listenTogetherManager, mutableState, (byte) 2)), 3);
        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, AlbumMenuKt.lambda$1671853468, 3);
        return Unit.INSTANCE;
    }

    private final Object invoke$com$metrolist$music$ui$menu$YouTubePlaylistMenuKt$$ExternalSyntheticLambda3(Object obj) {
        MutableState mutableState = (MutableState) this.f$0;
        MutableState mutableState2 = (MutableState) this.f$1;
        Map map = (Map) this.f$2;
        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
        lazyListIntervalContent.getClass();
        LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -144848943, new QueueKt$$ExternalSyntheticLambda21(mutableState, (byte) 15)), 3);
        List list = (List) mutableState2.getValue();
        lazyListIntervalContent.items(list.size(), null, new SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3(list, (byte) 13), new ComposableLambdaImpl(true, 802480018, new YouTubePlaylistMenuKt$YouTubePlaylistMenu$lambda$35$0$$inlined$items$default$4(list, map, (byte) 0)));
        return Unit.INSTANCE;
    }

    private final Object invoke$com$metrolist$music$ui$menu$YouTubeSelectionSongMenuKt$$ExternalSyntheticLambda27(Object obj) {
        ArrayList arrayList = (ArrayList) this.f$0;
        SyncUtils syncUtils = (SyncUtils) this.f$1;
        MutableState mutableState = (MutableState) this.f$2;
        MusicDatabase musicDatabase = (MusicDatabase) obj;
        musicDatabase.getClass();
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            MediaMetadata mediaMetadata = HexFormatKt.toMediaMetadata((SongItem) obj2);
            if (!((Boolean) mutableState.getValue()).booleanValue() || ((Boolean) mutableState.getValue()).booleanValue()) {
                musicDatabase.insert(mediaMetadata, new DatabaseDao$$ExternalSyntheticLambda0(b));
                String str = mediaMetadata.id;
                String str2 = mediaMetadata.title;
                int i2 = mediaMetadata.duration;
                String str3 = mediaMetadata.thumbnailUrl;
                MediaMetadata.Album album = mediaMetadata.album;
                SongEntity songEntity = new SongEntity(str, str2, i2, str3, album != null ? album.id : null, album != null ? album.title : null, false, true, mediaMetadata.libraryAddToken, mediaMetadata.libraryRemoveToken, false, false, null, 133974976);
                musicDatabase.$$delegate_0.update(songEntity);
                syncUtils.getClass();
                syncUtils.enqueue(new SyncOperation.LikeSong(songEntity));
            }
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$metrolist$music$ui$menu$YouTubeSongMenuKt$$ExternalSyntheticLambda44(Object obj) {
        SongEntity songEntity;
        State state = (State) this.f$0;
        SongItem songItem = (SongItem) this.f$1;
        SyncUtils syncUtils = (SyncUtils) this.f$2;
        MusicDatabase musicDatabase = (MusicDatabase) obj;
        musicDatabase.getClass();
        Song song = (Song) state.getValue();
        if (song == null) {
            musicDatabase.insert(HexFormatKt.toMediaMetadata(songItem), YouTubeSongMenuKt$YouTubeSongMenu$8$1$1$3$1$1.INSTANCE);
            songEntity = HexFormatKt.toMediaMetadata(songItem).toSongEntity().toggleLike(true);
        } else {
            SongEntity songEntity2 = song.song.toggleLike(true);
            musicDatabase.$$delegate_0.update(songEntity2);
            songEntity = songEntity2;
        }
        syncUtils.getClass();
        syncUtils.enqueue(new SyncOperation.LikeSong(songEntity));
        return Unit.INSTANCE;
    }

    private final Object invoke$com$metrolist$music$ui$screens$HomeScreenKt$$ExternalSyntheticLambda88(Object obj) {
        HomePage.Section section = (HomePage.Section) this.f$0;
        HomeSection.HomePageSection homePageSection = (HomeSection.HomePageSection) this.f$1;
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$2;
        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
        lazyListIntervalContent.getClass();
        List list = section.items;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (hashSet.add(((YTItem) obj2).getId())) {
                arrayList.add(obj2);
            }
        }
        lazyListIntervalContent.items(arrayList.size(), new StatsScreenKt$StatsScreen$6$1$1$10$2$1$1(new HomeScreenKt$$ExternalSyntheticLambda104(homePageSection, (byte) 0), arrayList, (byte) 12), new AndroidPopup_androidKt$SimpleStack$1$1.AnonymousClass3(arrayList, (byte) 19), new ComposableLambdaImpl(true, 802480018, new HomeScreenKt$HomeScreen$lambda$52$0$2$0$3$0$0$$inlined$items$default$4(arrayList, composableLambdaImpl, (byte) 6)));
        return Unit.INSTANCE;
    }

    private final Object invoke$com$metrolist$music$ui$screens$equalizer$EqScreenKt$$ExternalSyntheticLambda0(Object obj) throws IOException {
        int columnIndex;
        String string;
        Context context = (Context) this.f$0;
        EQViewModel eQViewModel = (EQViewModel) this.f$1;
        MutableState mutableState = (MutableState) this.f$2;
        Uri uri = (Uri) obj;
        if (uri != null) {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = "custom_eq.txt";
                Cursor cursorQuery = contentResolver.query(uri, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_display_name")) >= 0 && (string = cursorQuery.getString(columnIndex)) != null && !StringsKt.isBlank(string)) {
                            ref$ObjectRef.element = string;
                        }
                        cursorQuery.close();
                    } finally {
                    }
                }
                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    String str = (String) ref$ObjectRef.element;
                    RealWebSocket$$ExternalSyntheticLambda2 realWebSocket$$ExternalSyntheticLambda2 = new RealWebSocket$$ExternalSyntheticLambda2(ref$ObjectRef, (byte) 2);
                    MainActivity$$ExternalSyntheticLambda21 mainActivity$$ExternalSyntheticLambda21 = new MainActivity$$ExternalSyntheticLambda21((Object) ref$ObjectRef, (Object) context, (Object) mutableState, (byte) 21);
                    str.getClass();
                    AwaitKt.launch$default(ViewModelKt.getViewModelScope(eQViewModel), null, null, new QueueMenuKt$QueueMenu$7$1$1$1((Object) inputStreamOpenInputStream, (Object) mainActivity$$ExternalSyntheticLambda21, (Object) str, (Object) eQViewModel, (Object) realWebSocket$$ExternalSyntheticLambda2, (Continuation) null, (byte) 7), 3);
                } else {
                    mutableState.setValue(context.getString(R.string.error_file_read));
                }
            } catch (Exception e) {
                mutableState.setValue(context.getString(R.string.error_file_open, e.getMessage()));
            }
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$metrolist$music$ui$screens$equalizer$EqScreenKt$$ExternalSyntheticLambda21(Object obj) {
        Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f$0;
        Context context = (Context) this.f$1;
        MutableState mutableState = (MutableState) this.f$2;
        Exception exc = (Exception) obj;
        exc.getClass();
        ConnectionPool connectionPool = Timber.Forest;
        Objects.toString(ref$ObjectRef.element);
        connectionPool.getClass();
        ConnectionPool.d(new Object[0]);
        mutableState.setValue(context.getString(R.string.import_error_title) + ": " + exc.getMessage());
        return Unit.INSTANCE;
    }

    private final Object invoke$com$metrolist$music$ui$screens$library$LibraryPodcastsScreenKt$$ExternalSyntheticLambda5(Object obj) {
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$1;
        State state = (State) this.f$2;
        NavHostController navHostController = (NavHostController) this.f$0;
        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
        lazyListIntervalContent.getClass();
        lazyListIntervalContent.item("filter", 0, new ComposableLambdaImpl(true, -981776212, new ItemsKt$$ExternalSyntheticLambda9(composableLambdaImpl, (byte) 23)));
        lazyListIntervalContent.item("channels_count", 0, new ComposableLambdaImpl(true, -1556555627, new PlayerKt$$ExternalSyntheticLambda74(state, (byte) 4)));
        List list = (List) state.getValue();
        lazyListIntervalContent.items(list.size(), new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(new LibraryScreenKt$$ExternalSyntheticLambda7((byte) 17), list, (byte) 25), new AlarmSettingsKt$AlarmEditorDialog$lambda$27$0$0$$inlined$items$default$3(list, (byte) 3), new ComposableLambdaImpl(true, 2039820996, new AccountScreenKt$AccountScreen$lambda$9$0$$inlined$itemsIndexed$default$4(list, navHostController, (byte) 3)));
        if (((List) state.getValue()).isEmpty()) {
            LazyListIntervalContent.item$default(lazyListIntervalContent, "empty", null, LibraryScreenKt.lambda$1407590897, 2);
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$metrolist$music$ui$screens$recognition$RecognitionHistoryScreenKt$$ExternalSyntheticLambda8(Object obj) {
        State state = (State) this.f$1;
        NavHostController navHostController = (NavHostController) this.f$0;
        MutableState mutableState = (MutableState) this.f$2;
        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
        lazyListIntervalContent.getClass();
        List list = (List) state.getValue();
        lazyListIntervalContent.items(list.size(), new ScrimBlurEffect$drawEffect$$inlined$withAlpha$1$1(new LocalSearchScreenKt$$ExternalSyntheticLambda5((byte) 20), list, (byte) 8), new AlarmSettingsKt$AlarmEditorDialog$lambda$27$0$0$$inlined$items$default$3(list, (byte) 11), new ComposableLambdaImpl(true, 802480018, new StatsScreenKt$StatsScreen$lambda$56$0$0$$inlined$items$3(list, navHostController, mutableState, (byte) 2)));
        return Unit.INSTANCE;
    }

    private final Object invoke$com$metrolist$music$ui$screens$recognition$RecognitionScreenKt$$ExternalSyntheticLambda1(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.f$0;
        MutableState mutableState = (MutableState) this.f$1;
        Context context = (Context) this.f$2;
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue = bool.booleanValue();
        mutableState.setValue(bool);
        if (zBooleanValue) {
            AwaitKt.launch$default(coroutineScope, null, null, new MusicAlarmStore$loadBlocking$1(context, (Continuation) null, (byte) 2), 3);
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$metrolist$music$ui$screens$settings$AlarmSettingsKt$$ExternalSyntheticLambda38(Object obj) {
        List list = (List) this.f$0;
        MutableState mutableState = (MutableState) this.f$1;
        MutableState mutableState2 = (MutableState) this.f$2;
        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
        lazyListIntervalContent.getClass();
        lazyListIntervalContent.items(list.size(), new ScrimBlurEffect$drawEffect$$inlined$withAlpha$1$1(new InnerTubeXPlayer$$ExternalSyntheticLambda3((byte) 5), list, (byte) 20), new AlarmSettingsKt$AlarmEditorDialog$lambda$27$0$0$$inlined$items$default$3(list, (byte) 0), new ComposableLambdaImpl(true, 802480018, new StatsScreenKt$StatsScreen$lambda$56$0$0$$inlined$items$3(list, mutableState, mutableState2, (byte) 3)));
        return Unit.INSTANCE;
    }

    private final Object invoke$com$metrolist$music$ui$screens$settings$AppearanceSettingsKt$$ExternalSyntheticLambda140(Object obj) {
        Function1 function1 = (Function1) this.f$0;
        Function1 function12 = (Function1) this.f$1;
        MutableState mutableState = (MutableState) this.f$2;
        UiStyle uiStyle = (UiStyle) obj;
        uiStyle.getClass();
        function1.invoke(uiStyle);
        function12.invoke(Boolean.valueOf(uiStyle == UiStyle.GLASS));
        mutableState.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    private final Object invoke$com$metrolist$music$ui$screens$settings$ContentSettingsKt$$ExternalSyntheticLambda96(Object obj) {
        ArrayList arrayList = (ArrayList) this.f$0;
        Function1 function1 = (Function1) this.f$1;
        Set set = (Set) this.f$2;
        List list = (List) obj;
        list.getClass();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((DraggableLyricsProviderItem) it.next()).id);
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (!set.contains((String) obj2)) {
                arrayList3.add(obj2);
            }
        }
        Map map = LyricsProviderRegistry.providerMap;
        function1.invoke(LyricsProviderRegistry.serializeProviderOrder(CollectionsKt.plus((Iterable) arrayList3, (Collection) arrayList2)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v9, types: [int] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        String text;
        int i;
        int i2;
        int i3;
        Integer numValueOf;
        String text2;
        int i4;
        int i5;
        String text3;
        int i6;
        int i7;
        int i8;
        boolean z;
        String str;
        byte b = this.$r8$classId;
        byte b2 = 5;
        int i9 = 2;
        byte b3 = 0;
        int i10 = 0;
        int i11 = 0;
        Continuation continuation = null;
        byte b4 = 1;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.f$2;
        Object obj3 = this.f$1;
        Object obj4 = this.f$0;
        switch (b) {
            case 0:
                NavHostController navHostController = (NavHostController) obj4;
                MainActivity mainActivity = (MainActivity) obj3;
                MusicDatabase musicDatabase = (MusicDatabase) obj2;
                String str2 = (String) obj;
                int i12 = MainActivity.$r8$clinit;
                str2.getClass();
                if (str2.length() > 0) {
                    NavHostController.navigate$default(navHostController, "search/" + Uri.encode("__metrolist_search_query__".concat(str2)));
                    if (!Intrinsics.areEqual(UtilsKt.get(UtilsKt.getDataStore(mainActivity), PreferenceKeysKt.PauseSearchHistoryKey), Boolean.TRUE)) {
                        LifecycleCoroutineScopeImpl coroutineScope = ViewModelKt.getCoroutineScope(mainActivity.getLifecycle());
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        AwaitKt.launch$default(coroutineScope, DefaultIoScheduler.INSTANCE, null, new SyncUtils$createPlaylist$1.AnonymousClass1(musicDatabase, str2, null, b2), 2);
                    }
                }
                return unit;
            case 1:
                Object obj5 = null;
                List list = (List) obj3;
                DatabaseDao_Impl databaseDao_Impl = (DatabaseDao_Impl) obj2;
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare((String) obj4);
                try {
                    Iterator it = list.iterator();
                    int i13 = 1;
                    while (it.hasNext()) {
                        sQLiteStatementPrepare.bindText(i13, (String) it.next());
                        i13++;
                    }
                    int columnIndexOrThrow = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
                    int columnIndexOrThrow2 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, LinkHeader.Parameters.Title);
                    int columnIndexOrThrow3 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "duration");
                    int columnIndexOrThrow4 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "thumbnailUrl");
                    int columnIndexOrThrow5 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "albumId");
                    int columnIndexOrThrow6 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "albumName");
                    int columnIndexOrThrow7 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "explicit");
                    int columnIndexOrThrow8 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "year");
                    int columnIndexOrThrow9 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
                    int columnIndexOrThrow10 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "dateModified");
                    int columnIndexOrThrow11 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "liked");
                    int columnIndexOrThrow12 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "likedDate");
                    int columnIndexOrThrow13 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "totalPlayTime");
                    int columnIndexOrThrow14 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "inLibrary");
                    int columnIndexOrThrow15 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "dateDownload");
                    int columnIndexOrThrow16 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLocal");
                    int columnIndexOrThrow17 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "libraryAddToken");
                    int columnIndexOrThrow18 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "libraryRemoveToken");
                    int columnIndexOrThrow19 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "lyricsOffset");
                    int columnIndexOrThrow20 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "romanizeLyrics");
                    int columnIndexOrThrow21 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isDownloaded");
                    int columnIndexOrThrow22 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isUploaded");
                    int columnIndexOrThrow23 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isVideo");
                    int columnIndexOrThrow24 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isEpisode");
                    int columnIndexOrThrow25 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "playbackPosition");
                    int columnIndexOrThrow26 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "uploadEntityId");
                    int columnIndexOrThrow27 = FileSystemsKt.getColumnIndexOrThrow(sQLiteStatementPrepare, "isCached");
                    int i14 = columnIndexOrThrow12;
                    ArrayMap arrayMap = new ArrayMap(0);
                    int i15 = columnIndexOrThrow11;
                    ArrayMap arrayMap2 = new ArrayMap(0);
                    int i16 = columnIndexOrThrow10;
                    ArrayMap arrayMap3 = new ArrayMap(0);
                    int i17 = columnIndexOrThrow9;
                    ArrayMap arrayMap4 = new ArrayMap(0);
                    while (sQLiteStatementPrepare.step()) {
                        String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                        if (arrayMap.containsKey(text4)) {
                            i8 = columnIndexOrThrow8;
                        } else {
                            i8 = columnIndexOrThrow8;
                            arrayMap.put(text4, new ArrayList());
                        }
                        String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                        if (!arrayMap2.containsKey(text5)) {
                            arrayMap2.put(text5, new ArrayList());
                        }
                        Object obj6 = obj5;
                        arrayMap3.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), obj6);
                        arrayMap4.put(sQLiteStatementPrepare.getText(columnIndexOrThrow), obj6);
                        columnIndexOrThrow8 = i8;
                        obj5 = null;
                    }
                    int i18 = columnIndexOrThrow8;
                    sQLiteStatementPrepare.reset();
                    databaseDao_Impl.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection, arrayMap);
                    databaseDao_Impl.__fetchRelationshipsongArtistMapAscomMetrolistMusicDbEntitiesSongArtistMap(sQLiteConnection, arrayMap2);
                    databaseDao_Impl.__fetchRelationshipalbumAscomMetrolistMusicDbEntitiesAlbumEntity(sQLiteConnection, arrayMap3);
                    databaseDao_Impl.__fetchRelationshipformatAscomMetrolistMusicDbEntitiesFormatEntity(sQLiteConnection, arrayMap4);
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementPrepare.step()) {
                        String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                        String text7 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                        int i19 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                        String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                        String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                        if (sQLiteStatementPrepare.isNull(columnIndexOrThrow6)) {
                            text = null;
                            i2 = columnIndexOrThrow2;
                            i = columnIndexOrThrow3;
                        } else {
                            text = sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                            i = columnIndexOrThrow3;
                            i2 = columnIndexOrThrow2;
                        }
                        boolean z2 = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)) != 0;
                        int i20 = i18;
                        if (sQLiteStatementPrepare.isNull(i20)) {
                            i3 = columnIndexOrThrow4;
                            numValueOf = null;
                        } else {
                            i3 = columnIndexOrThrow4;
                            numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i20));
                        }
                        int i21 = i17;
                        LocalDateTime localDateTimeFromTimestamp = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i21) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i21)));
                        int i22 = i16;
                        LocalDateTime localDateTimeFromTimestamp2 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i22) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i22)));
                        i17 = i21;
                        int i23 = i15;
                        boolean z3 = ((int) sQLiteStatementPrepare.getLong(i23)) != 0;
                        int i24 = i14;
                        LocalDateTime localDateTimeFromTimestamp3 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i24) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i24)));
                        int i25 = columnIndexOrThrow13;
                        long j = sQLiteStatementPrepare.getLong(i25);
                        int i26 = columnIndexOrThrow14;
                        LocalDateTime localDateTimeFromTimestamp4 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i26) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i26)));
                        columnIndexOrThrow14 = i26;
                        int i27 = columnIndexOrThrow15;
                        LocalDateTime localDateTimeFromTimestamp5 = Converters.fromTimestamp(sQLiteStatementPrepare.isNull(i27) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i27)));
                        columnIndexOrThrow15 = i27;
                        columnIndexOrThrow13 = i25;
                        int i28 = columnIndexOrThrow16;
                        boolean z4 = ((int) sQLiteStatementPrepare.getLong(i28)) != 0;
                        int i29 = columnIndexOrThrow17;
                        String text10 = sQLiteStatementPrepare.isNull(i29) ? null : sQLiteStatementPrepare.getText(i29);
                        int i30 = columnIndexOrThrow18;
                        if (sQLiteStatementPrepare.isNull(i30)) {
                            text2 = null;
                            i5 = i28;
                            i4 = i29;
                        } else {
                            text2 = sQLiteStatementPrepare.getText(i30);
                            i4 = i29;
                            i5 = i28;
                        }
                        int i31 = columnIndexOrThrow19;
                        int i32 = (int) sQLiteStatementPrepare.getLong(i31);
                        int i33 = columnIndexOrThrow20;
                        boolean z5 = ((int) sQLiteStatementPrepare.getLong(i33)) != 0;
                        int i34 = columnIndexOrThrow21;
                        boolean z6 = ((int) sQLiteStatementPrepare.getLong(i34)) != 0;
                        int i35 = columnIndexOrThrow22;
                        int i36 = columnIndexOrThrow5;
                        boolean z7 = ((int) sQLiteStatementPrepare.getLong(i35)) != 0;
                        int i37 = columnIndexOrThrow23;
                        boolean z8 = ((int) sQLiteStatementPrepare.getLong(i37)) != 0;
                        int i38 = columnIndexOrThrow24;
                        boolean z9 = ((int) sQLiteStatementPrepare.getLong(i38)) != 0;
                        int i39 = columnIndexOrThrow25;
                        Long lValueOf = sQLiteStatementPrepare.isNull(i39) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(i39));
                        int i40 = columnIndexOrThrow26;
                        if (sQLiteStatementPrepare.isNull(i40)) {
                            text3 = null;
                            i7 = i38;
                            i6 = i39;
                        } else {
                            text3 = sQLiteStatementPrepare.getText(i40);
                            i6 = i39;
                            i7 = i38;
                        }
                        int i41 = columnIndexOrThrow27;
                        SongEntity songEntity = new SongEntity(text6, text7, i19, text8, text9, text, z2, numValueOf, localDateTimeFromTimestamp, localDateTimeFromTimestamp2, z3, localDateTimeFromTimestamp3, j, localDateTimeFromTimestamp4, localDateTimeFromTimestamp5, z4, text10, text2, i32, z5, z6, z7, z8, z9, lValueOf, text3, ((int) sQLiteStatementPrepare.getLong(i41)) != 0);
                        Object value = MapsKt__MapsKt.getValue(arrayMap, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                        value.getClass();
                        List list2 = (List) value;
                        Object value2 = MapsKt__MapsKt.getValue(arrayMap2, sQLiteStatementPrepare.getText(columnIndexOrThrow));
                        value2.getClass();
                        arrayList.add(new Song(songEntity, list2, (List) value2, (AlbumEntity) arrayMap3.get(sQLiteStatementPrepare.getText(columnIndexOrThrow)), (FormatEntity) arrayMap4.get(sQLiteStatementPrepare.getText(columnIndexOrThrow))));
                        columnIndexOrThrow3 = i;
                        columnIndexOrThrow4 = i3;
                        i18 = i20;
                        i16 = i22;
                        i15 = i23;
                        i14 = i24;
                        columnIndexOrThrow16 = i5;
                        columnIndexOrThrow17 = i4;
                        columnIndexOrThrow18 = i30;
                        columnIndexOrThrow19 = i31;
                        columnIndexOrThrow20 = i33;
                        columnIndexOrThrow21 = i34;
                        columnIndexOrThrow5 = i36;
                        columnIndexOrThrow22 = i35;
                        columnIndexOrThrow23 = i37;
                        columnIndexOrThrow24 = i7;
                        columnIndexOrThrow25 = i6;
                        columnIndexOrThrow26 = i40;
                        columnIndexOrThrow27 = i41;
                        columnIndexOrThrow2 = i2;
                    }
                    sQLiteStatementPrepare.close();
                    return arrayList;
                } catch (Throwable th) {
                    sQLiteStatementPrepare.close();
                    throw th;
                }
            case 2:
                String str3 = (String) obj4;
                String str4 = (String) obj3;
                String str5 = (String) obj2;
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                SQLiteStatement sQLiteStatementPrepare2 = sQLiteConnection2.prepare("UPDATE song SET libraryAddToken = ?, libraryRemoveToken = ? WHERE id = ?");
                try {
                    if (str3 == null) {
                        sQLiteStatementPrepare2.bindNull(1);
                    } else {
                        sQLiteStatementPrepare2.bindText(1, str3);
                    }
                    if (str4 == null) {
                        sQLiteStatementPrepare2.bindNull(2);
                    } else {
                        sQLiteStatementPrepare2.bindText(2, str4);
                    }
                    sQLiteStatementPrepare2.bindText(3, str5);
                    sQLiteStatementPrepare2.step();
                    sQLiteStatementPrepare2.close();
                    return unit;
                } catch (Throwable th2) {
                    sQLiteStatementPrepare2.close();
                    throw th2;
                }
            case 3:
                DatabaseDao_Impl databaseDao_Impl2 = (DatabaseDao_Impl) obj4;
                LocalDateTime localDateTime = (LocalDateTime) obj3;
                LocalDateTime localDateTime2 = (LocalDateTime) obj2;
                SQLiteConnection sQLiteConnection3 = (SQLiteConnection) obj;
                sQLiteConnection3.getClass();
                SQLiteStatement sQLiteStatementPrepare3 = sQLiteConnection3.prepare("\n        SELECT s.id, s.title, s.thumbnailUrl, s.isVideo,\n               (SELECT name FROM artist WHERE id = sam.artistId) as artistName,\n               (SELECT COUNT(1)\n                FROM event\n                WHERE songId = s.id\n                  AND timestamp > ? AND timestamp <= ?) AS songCountListened,\n               (SELECT SUM(event.playTime)\n                FROM event\n                WHERE songId = s.id\n                  AND timestamp > ? AND timestamp <= ?) AS timeListened\n        FROM song s\n        LEFT JOIN song_artist_map sam ON s.id = sam.songId\n        JOIN (SELECT songId\n              FROM event\n              WHERE timestamp > ?\n                AND timestamp <= ?\n              GROUP BY songId\n              ORDER BY SUM(playTime) DESC\n              LIMIT ? OFFSET ?) AS top_songs ON s.id = top_songs.songId\n        GROUP BY s.id\n        ORDER BY timeListened DESC\n        ");
                try {
                    Long lDateToTimestamp = Converters.dateToTimestamp(localDateTime);
                    if (lDateToTimestamp == null) {
                        sQLiteStatementPrepare3.bindNull(1);
                    } else {
                        sQLiteStatementPrepare3.bindLong(1, lDateToTimestamp.longValue());
                    }
                    Long lDateToTimestamp2 = Converters.dateToTimestamp(localDateTime2);
                    if (lDateToTimestamp2 == null) {
                        sQLiteStatementPrepare3.bindNull(2);
                    } else {
                        sQLiteStatementPrepare3.bindLong(2, lDateToTimestamp2.longValue());
                    }
                    Long lDateToTimestamp3 = Converters.dateToTimestamp(localDateTime);
                    if (lDateToTimestamp3 == null) {
                        sQLiteStatementPrepare3.bindNull(3);
                    } else {
                        sQLiteStatementPrepare3.bindLong(3, lDateToTimestamp3.longValue());
                    }
                    Long lDateToTimestamp4 = Converters.dateToTimestamp(localDateTime2);
                    if (lDateToTimestamp4 == null) {
                        sQLiteStatementPrepare3.bindNull(4);
                    } else {
                        sQLiteStatementPrepare3.bindLong(4, lDateToTimestamp4.longValue());
                    }
                    Long lDateToTimestamp5 = Converters.dateToTimestamp(localDateTime);
                    if (lDateToTimestamp5 == null) {
                        sQLiteStatementPrepare3.bindNull(5);
                    } else {
                        sQLiteStatementPrepare3.bindLong(5, lDateToTimestamp5.longValue());
                    }
                    Long lDateToTimestamp6 = Converters.dateToTimestamp(localDateTime2);
                    if (lDateToTimestamp6 == null) {
                        sQLiteStatementPrepare3.bindNull(6);
                    } else {
                        sQLiteStatementPrepare3.bindLong(6, lDateToTimestamp6.longValue());
                    }
                    sQLiteStatementPrepare3.bindLong(7, -1L);
                    sQLiteStatementPrepare3.bindLong(8, 0L);
                    int i42 = 0;
                    ArrayMap arrayMap5 = new ArrayMap(0);
                    while (sQLiteStatementPrepare3.step()) {
                        String text11 = sQLiteStatementPrepare3.getText(i42);
                        if (!arrayMap5.containsKey(text11)) {
                            arrayMap5.put(text11, new ArrayList());
                        }
                        i42 = 0;
                    }
                    sQLiteStatementPrepare3.reset();
                    databaseDao_Impl2.__fetchRelationshipartistAscomMetrolistMusicDbEntitiesArtistEntity(sQLiteConnection3, arrayMap5);
                    ArrayList arrayList2 = new ArrayList();
                    while (sQLiteStatementPrepare3.step()) {
                        String text12 = sQLiteStatementPrepare3.getText(0);
                        String text13 = sQLiteStatementPrepare3.getText(1);
                        String text14 = sQLiteStatementPrepare3.getText(2);
                        boolean z10 = ((int) sQLiteStatementPrepare3.getLong(3)) != 0;
                        String text15 = sQLiteStatementPrepare3.isNull(4) ? null : sQLiteStatementPrepare3.getText(4);
                        int i43 = (int) sQLiteStatementPrepare3.getLong(5);
                        Long lValueOf2 = sQLiteStatementPrepare3.isNull(6) ? null : Long.valueOf(sQLiteStatementPrepare3.getLong(6));
                        Object value3 = MapsKt__MapsKt.getValue(arrayMap5, sQLiteStatementPrepare3.getText(0));
                        value3.getClass();
                        arrayList2.add(new SongWithStats(text12, text13, (List) value3, text14, text15, i43, lValueOf2, z10));
                    }
                    sQLiteStatementPrepare3.close();
                    return arrayList2;
                } catch (Throwable th3) {
                    sQLiteStatementPrepare3.close();
                    throw th3;
                }
            case 4:
                DatabaseDao_Impl databaseDao_Impl3 = (DatabaseDao_Impl) obj4;
                ArtistEntity artistEntity = (ArtistEntity) obj3;
                ArtistPage artistPage = (ArtistPage) obj2;
                ((SQLiteConnection) obj).getClass();
                artistEntity.getClass();
                artistPage.getClass();
                ArtistNameAliases artistNameAliases = ArtistNameAliases.INSTANCE;
                String str6 = artistEntity.id;
                ArtistItem artistItem = artistPage.artist;
                String strResolve = ArtistNameAliases.resolve(str6, artistItem.title);
                String str7 = artistItem.thumbnail;
                String strResize = str7 != null ? YouTubeUtilsKt.resize(str7, 1080, 1080) : null;
                LocalDateTime localDateTimeNow = LocalDateTime.now();
                localDateTimeNow.getClass();
                databaseDao_Impl3.update(ArtistEntity.copy$default(artistEntity, strResolve, strResize, null, localDateTimeNow, null, false, null, 489));
                return unit;
            case 5:
                DatabaseDao_Impl databaseDao_Impl4 = (DatabaseDao_Impl) obj4;
                AlbumEntity albumEntity = (AlbumEntity) obj3;
                AlbumPage albumPage = (AlbumPage) obj2;
                ((SQLiteConnection) obj).getClass();
                albumEntity.getClass();
                albumPage.getClass();
                AlbumItem albumItem = albumPage.album;
                String str8 = albumItem.browseId;
                String str9 = albumItem.playlistId;
                String str10 = albumItem.title;
                Integer num = albumItem.year;
                String str11 = albumItem.thumbnail;
                List list3 = albumPage.songs;
                int size = list3.size();
                Iterator it2 = list3.iterator();
                int iIntValue = 0;
                while (it2.hasNext()) {
                    Integer num2 = ((SongItem) it2.next()).duration;
                    iIntValue += num2 != null ? num2.intValue() : 0;
                }
                if (albumItem.explicit) {
                    z = true;
                } else {
                    if (!list3.isEmpty()) {
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            if (((SongItem) it3.next()).explicit) {
                                z = true;
                            }
                        }
                    }
                    z = false;
                }
                databaseDao_Impl4.update(AlbumEntity.copy$default(albumEntity, str8, str9, str10, num, str11, size, iIntValue, z, null, false, 32288));
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator it4 = list3.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(HexFormatKt.toMediaMetadata((SongItem) it4.next()));
                }
                int size2 = arrayList3.size();
                int i44 = 0;
                while (i44 < size2) {
                    Object obj7 = arrayList3.get(i44);
                    i44++;
                    databaseDao_Impl4.insert((MediaMetadata) obj7, new DatabaseDao$$ExternalSyntheticLambda0(b3));
                }
                int size3 = arrayList3.size();
                int i45 = 0;
                while (i45 < size3) {
                    Object obj8 = arrayList3.get(i45);
                    i45++;
                    MediaMetadata mediaMetadata = (MediaMetadata) obj8;
                    Song songByIdBlocking = databaseDao_Impl4.getSongByIdBlocking(mediaMetadata.id);
                    if (songByIdBlocking != null) {
                        databaseDao_Impl4.update(songByIdBlocking, mediaMetadata, false, false);
                    }
                }
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                int size4 = arrayList3.size();
                int i46 = 0;
                int i47 = 0;
                while (i47 < size4) {
                    Object obj9 = arrayList3.get(i47);
                    i47++;
                    int i48 = i46 + 1;
                    if (i46 < 0) {
                        ?? r17 = continuation;
                        CollectionsKt__IterablesKt.throwIndexOverflow();
                        throw r17;
                    }
                    arrayList4.add(new SongAlbumMap(((MediaMetadata) obj9).id, str8, i46));
                    i46 = i48;
                    continuation = continuation;
                }
                ?? r172 = continuation;
                int size5 = arrayList4.size();
                int i49 = 0;
                while (i49 < size5) {
                    Object obj10 = arrayList4.get(i49);
                    i49++;
                    databaseDao_Impl4.upsert((SongAlbumMap) obj10);
                }
                List<Artist> list4 = albumItem.artists;
                if (list4 != null) {
                    String str12 = albumEntity.id;
                    str12.getClass();
                    for (AlbumArtistMap albumArtistMap : (List) DatabaseDao_Impl.AnonymousClass17.performBlocking(databaseDao_Impl4.__db, true, true, new IconKt$$ExternalSyntheticLambda1(str12, (byte) 23))) {
                        albumArtistMap.getClass();
                        DatabaseDao_Impl.AnonymousClass17.performBlocking(databaseDao_Impl4.__db, false, true, new DatabaseDao_Impl$$ExternalSyntheticLambda120(databaseDao_Impl4, albumArtistMap, b4));
                    }
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                    for (Artist artist : list4) {
                        String strGenerateLocalId = artist.id;
                        String str13 = artist.name;
                        if (strGenerateLocalId == null) {
                            ArtistEntity artistEntityArtistByName = databaseDao_Impl4.artistByName(str13);
                            strGenerateLocalId = artistEntityArtistByName != null ? artistEntityArtistByName.id : r172;
                            if (strGenerateLocalId == null) {
                                strGenerateLocalId = CollectionsKt__IterablesKt.generateLocalId("LA");
                            }
                        }
                        String str14 = strGenerateLocalId;
                        ArtistNameAliases artistNameAliases2 = ArtistNameAliases.INSTANCE;
                        arrayList5.add(new ArtistEntity(str14, ArtistNameAliases.resolve(artist.id, str13), null, null, null, false, null, 508));
                    }
                    int size6 = arrayList5.size();
                    int i50 = 0;
                    while (i50 < size6) {
                        Object obj11 = arrayList5.get(i50);
                        i50++;
                        databaseDao_Impl4.insert((ArtistEntity) obj11);
                    }
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
                    int size7 = arrayList5.size();
                    int i51 = 0;
                    int i52 = 0;
                    while (i52 < size7) {
                        Object obj12 = arrayList5.get(i52);
                        i52++;
                        int i53 = i51 + 1;
                        if (i51 < 0) {
                            CollectionsKt__IterablesKt.throwIndexOverflow();
                            throw r172;
                        }
                        arrayList6.add(new AlbumArtistMap(str8, ((ArtistEntity) obj12).id, i51));
                        i51 = i53;
                    }
                    int size8 = arrayList6.size();
                    while (b3 < size8) {
                        databaseDao_Impl4.insert((AlbumArtistMap) arrayList6.get(b3));
                        b3++;
                    }
                }
                return unit;
            case 6:
                String str15 = (String) obj3;
                List list5 = (List) obj2;
                SQLiteConnection sQLiteConnection4 = (SQLiteConnection) obj;
                sQLiteConnection4.getClass();
                SQLiteStatement sQLiteStatementPrepare4 = sQLiteConnection4.prepare((String) obj4);
                try {
                    sQLiteStatementPrepare4.bindText(1, str15);
                    Iterator it5 = list5.iterator();
                    while (it5.hasNext()) {
                        sQLiteStatementPrepare4.bindText(i9, (String) it5.next());
                        i9++;
                    }
                    ArrayList arrayList7 = new ArrayList();
                    while (sQLiteStatementPrepare4.step()) {
                        arrayList7.add(sQLiteStatementPrepare4.getText(0));
                    }
                    sQLiteStatementPrepare4.close();
                    return arrayList7;
                } catch (Throwable th4) {
                    sQLiteStatementPrepare4.close();
                    throw th4;
                }
            case 7:
                DatabaseDao_Impl databaseDao_Impl5 = (DatabaseDao_Impl) obj4;
                MediaMetadata mediaMetadata2 = (MediaMetadata) obj3;
                Function1 function1 = (Function1) obj2;
                ((SQLiteConnection) obj).getClass();
                mediaMetadata2.getClass();
                String str16 = mediaMetadata2.id;
                function1.getClass();
                if (databaseDao_Impl5.insert((SongEntity) function1.invoke(mediaMetadata2.toSongEntity())) != -1 || databaseDao_Impl5.songArtistMap(str16).isEmpty()) {
                    for (Object obj13 : mediaMetadata2.artists) {
                        int i54 = i11 + 1;
                        if (i11 < 0) {
                            CollectionsKt__IterablesKt.throwIndexOverflow();
                            throw null;
                        }
                        MediaMetadata.Artist artist2 = (MediaMetadata.Artist) obj13;
                        String strGenerateLocalId2 = artist2.id;
                        if (strGenerateLocalId2 == null) {
                            ArtistEntity artistEntityArtistByName2 = databaseDao_Impl5.artistByName(artist2.name);
                            strGenerateLocalId2 = artistEntityArtistByName2 != null ? artistEntityArtistByName2.id : null;
                            if (strGenerateLocalId2 == null) {
                                strGenerateLocalId2 = CollectionsKt__IterablesKt.generateLocalId("LA");
                            }
                        }
                        String str17 = strGenerateLocalId2;
                        databaseDao_Impl5.insert(new ArtistEntity(str17, artist2.name, null, artist2.id, null, false, null, CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION));
                        databaseDao_Impl5.insert(new SongArtistMap(str16, str17, i11));
                        i11 = i54;
                    }
                }
                return unit;
            case 8:
                DatabaseDao_Impl databaseDao_Impl6 = (DatabaseDao_Impl) obj4;
                String str18 = (String) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ((SQLiteConnection) obj).getClass();
                str18.getClass();
                Iterator it6 = databaseDao_Impl6.songArtistMap(str18).iterator();
                while (it6.hasNext()) {
                    databaseDao_Impl6.delete((SongArtistMap) it6.next());
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList9 = new ArrayList();
                int size9 = arrayList8.size();
                int i55 = 0;
                while (i55 < size9) {
                    Object obj14 = arrayList8.get(i55);
                    i55++;
                    if (hashSet.add(((ArtistEntity) obj14).id)) {
                        arrayList9.add(obj14);
                    }
                }
                int size10 = arrayList9.size();
                int i56 = 0;
                while (i56 < size10) {
                    Object obj15 = arrayList9.get(i56);
                    i56++;
                    int i57 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt__IterablesKt.throwIndexOverflow();
                        throw null;
                    }
                    ArtistEntity artistEntity2 = (ArtistEntity) obj15;
                    databaseDao_Impl6.insert(artistEntity2);
                    databaseDao_Impl6.insert(new SongArtistMap(str18, artistEntity2.id, i10));
                    i10 = i57;
                }
                return unit;
            case 9:
                AwaitKt.launch$default((CoroutineScope) obj4, null, null, new Transition$animateTo$1$1$1((Animatable) obj3, (Density) obj2, ((Float) obj).floatValue(), (Continuation) null), 3);
                return unit;
            case 10:
                return invoke$com$metrolist$music$ui$component$GlassComponentsKt$$ExternalSyntheticLambda5(obj);
            case 11:
                Function0 function0 = (Function0) obj3;
                LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
                lazyListIntervalContent.getClass();
                LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -2109889665, new CustomThumbnailMenuKt$$ExternalSyntheticLambda2((Function0) obj4, function0, b3)), 3);
                LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 1767999784, new CustomThumbnailMenuKt$$ExternalSyntheticLambda2((Function0) obj2, function0, b4)), 3);
                return unit;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                String str19 = (String) obj;
                str19.getClass();
                ((MusicDatabase) obj2).query(new MainActivity$$ExternalSyntheticLambda21(obj4, (Object) str19, obj3, (byte) 13));
                return unit;
            case 13:
                String str20 = (String) obj3;
                MusicDatabase musicDatabase2 = (MusicDatabase) obj;
                musicDatabase2.getClass();
                String str21 = ((MediaMetadata) ((Function0) obj4).invoke()).id;
                LyricsEntity lyricsEntity = (LyricsEntity) ((Function0) obj2).invoke();
                if (lyricsEntity == null || (str = lyricsEntity.provider) == null) {
                    str = "Manual";
                }
                musicDatabase2.$$delegate_0.upsert(new LyricsEntity(str21, str20, str));
                return unit;
            case 14:
                MusicDatabase musicDatabase3 = (MusicDatabase) obj2;
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                ((MutableState) obj3).setValue(bool);
                SongEntity songEntity2 = (SongEntity) ((Function0) obj4).invoke();
                if (songEntity2 != null) {
                    musicDatabase3.query(new MusicService$$ExternalSyntheticLambda7(songEntity2, zBooleanValue, (byte) 1));
                }
                return unit;
            case 15:
                return invoke$com$metrolist$music$ui$menu$PlayerMenuKt$$ExternalSyntheticLambda29(obj);
            case 16:
                return invoke$com$metrolist$music$ui$menu$YouTubePlaylistMenuKt$$ExternalSyntheticLambda3(obj);
            case 17:
                return invoke$com$metrolist$music$ui$menu$YouTubeSelectionSongMenuKt$$ExternalSyntheticLambda27(obj);
            case 18:
                return invoke$com$metrolist$music$ui$menu$YouTubeSongMenuKt$$ExternalSyntheticLambda44(obj);
            case 19:
                return invoke$com$metrolist$music$ui$screens$HomeScreenKt$$ExternalSyntheticLambda88(obj);
            case 20:
                return invoke$com$metrolist$music$ui$screens$equalizer$EqScreenKt$$ExternalSyntheticLambda0(obj);
            case 21:
                return invoke$com$metrolist$music$ui$screens$equalizer$EqScreenKt$$ExternalSyntheticLambda21(obj);
            case 22:
                return invoke$com$metrolist$music$ui$screens$library$LibraryPodcastsScreenKt$$ExternalSyntheticLambda5(obj);
            case 23:
                PlaylistEntity playlistEntity = (PlaylistEntity) obj3;
                String str22 = (String) obj;
                str22.getClass();
                ((MusicDatabase) obj2).query(new SongMenuKt$$ExternalSyntheticLambda4((Object) playlistEntity, (Object) str22, (byte) 19));
                CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope((LocalPlaylistViewModel) obj4);
                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                AwaitKt.launch$default(viewModelScope, DefaultIoScheduler.INSTANCE, null, new DataStoreKt$get$1((Object) playlistEntity, (Object) str22, continuation, (byte) 14), 2);
                return unit;
            case 24:
                return invoke$com$metrolist$music$ui$screens$recognition$RecognitionHistoryScreenKt$$ExternalSyntheticLambda8(obj);
            case 25:
                return invoke$com$metrolist$music$ui$screens$recognition$RecognitionScreenKt$$ExternalSyntheticLambda1(obj);
            case 26:
                return invoke$com$metrolist$music$ui$screens$settings$AlarmSettingsKt$$ExternalSyntheticLambda38(obj);
            case 27:
                return invoke$com$metrolist$music$ui$screens$settings$AppearanceSettingsKt$$ExternalSyntheticLambda140(obj);
            case 28:
                return invoke$com$metrolist$music$ui$screens$settings$ContentSettingsKt$$ExternalSyntheticLambda96(obj);
            default:
                ((KeyboardActionRunner) obj).getClass();
                ((Function1) obj4).invoke((String) ((MutableState) obj2).getValue());
                ((Function0) obj3).invoke();
                return unit;
        }
    }

    public /* synthetic */ MainActivity$$ExternalSyntheticLambda21(ComposableLambdaImpl composableLambdaImpl, MutableState mutableState, NavHostController navHostController) {
        this.$r8$classId = (byte) 22;
        this.f$1 = composableLambdaImpl;
        this.f$2 = mutableState;
        this.f$0 = navHostController;
    }

    public /* synthetic */ MainActivity$$ExternalSyntheticLambda21(DatabaseDao_Impl databaseDao_Impl, AlbumEntity albumEntity, AlbumPage albumPage, List list) {
        this.$r8$classId = (byte) 5;
        this.f$0 = databaseDao_Impl;
        this.f$1 = albumEntity;
        this.f$2 = albumPage;
    }

    public /* synthetic */ MainActivity$$ExternalSyntheticLambda21(MusicDatabase musicDatabase, Object obj, Object obj2, byte b) {
        this.$r8$classId = b;
        this.f$2 = musicDatabase;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    public /* synthetic */ MainActivity$$ExternalSyntheticLambda21(Object obj, Object obj2, Object obj3, byte b) {
        this.$r8$classId = b;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }
}
