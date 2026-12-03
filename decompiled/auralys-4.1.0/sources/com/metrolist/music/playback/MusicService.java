package com.metrolist.music.playback;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.renderscript.Allocation;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import android.widget.RemoteViews;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.ScrollNode$$ExternalSyntheticLambda2;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0;
import androidx.compose.foundation.pager.PagerState$scrollToPage$2;
import androidx.compose.foundation.text.TextLinkScope$$ExternalSyntheticLambda10;
import androidx.compose.material3.ListItemKt$$ExternalSyntheticLambda14;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.WeakCache;
import androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.text.input.GapBuffer;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat$Builder;
import androidx.core.provider.CallbackWrapper;
import androidx.core.view.DisplayCompat;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.DataStoreImpl$data$1$5;
import androidx.datastore.core.DataStoreImpl$writeData$2;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.emoji2.text.EmojiProcessor;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.audio.BaseAudioProcessor;
import androidx.media3.common.audio.SonicAudioProcessor;
import androidx.media3.common.util.BitmapLoader;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSourceBitmapLoader;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.ContentMetadata;
import androidx.media3.datasource.cache.SimpleCache;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.ExoPlayer$Builder;
import androidx.media3.exoplayer.ExoPlayer$Builder$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.PlayerMessage;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.analytics.PlaybackStatsListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.audio.MediaCodecAudioRenderer;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.ShuffleOrder$DefaultShuffleOrder;
import androidx.media3.extractor.text.CueDecoder;
import androidx.media3.session.CommandButton;
import androidx.media3.session.DefaultMediaNotificationProvider;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerHolder;
import androidx.media3.session.MediaControllerHolder$$ExternalSyntheticLambda0;
import androidx.media3.session.MediaLibraryService;
import androidx.media3.session.MediaLibrarySessionImpl;
import androidx.media3.session.MediaSession$ControllerInfo;
import androidx.media3.session.MediaSessionImpl$$ExternalSyntheticLambda1;
import androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda81;
import androidx.media3.session.SessionToken;
import androidx.navigation.internal.NavContext;
import androidx.room.RoomDatabase$closeBarrier$1;
import androidx.room.TransactionExecutor$$ExternalSyntheticLambda0;
import androidx.room.concurrent.FileLock;
import coil3.ImageLoader$Builder;
import coil3.ImageLoader$Builder$$ExternalSyntheticLambda1;
import coil3.disk.DiskLruCache$$ExternalSyntheticLambda0;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.dokar.quickjs.QuickJs$$ExternalSyntheticLambda1;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.math.IntMath;
import com.google.common.primitives.ImmutableIntArray;
import com.google.common.util.concurrent.DirectExecutor;
import com.metrolist.innertube.InnerTube;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.BrowseEndpoint;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.WatchEndpoint;
import com.metrolist.innertube.models.response.PlayerResponse$VideoDetails;
import com.metrolist.innertube.pages.ArtistPage;
import com.metrolist.innertube.pages.NextResult;
import com.metrolist.innertube.pages.RelatedPage;
import com.metrolist.innertubex.InnerTube;
import com.metrolist.music.App;
import com.metrolist.music.App$Companion$forgetAccount$2;
import com.metrolist.music.MainActivity;
import com.metrolist.music.MainActivity$MetrolistApp$4$1;
import com.metrolist.music.constants.AudioQuality;
import com.metrolist.music.constants.LoudnessLevel;
import com.metrolist.music.constants.MediaSessionConstants;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.db.DatabaseDao;
import com.metrolist.music.db.DatabaseDao_Impl$$ExternalSyntheticLambda7;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.FormatEntity;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.PlaylistSong;
import com.metrolist.music.db.entities.SetVideoIdEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.discord.DiscordActivity;
import com.metrolist.music.discord.DiscordRpcManager;
import com.metrolist.music.discord.PresenceStatus;
import com.metrolist.music.eq.EqualizerService;
import com.metrolist.music.eq.audio.CustomEqualizerAudioProcessor;
import com.metrolist.music.eq.data.EQProfileRepository;
import com.metrolist.music.eq.data.SavedEQProfile;
import com.metrolist.music.extensions.CoroutineExtKt;
import com.metrolist.music.listentogether.ListenTogetherManager;
import com.metrolist.music.listentogether.proto.Listentogether;
import com.metrolist.music.lyrics.LyricsWithProvider;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.models.PersistPlayerState;
import com.metrolist.music.models.PersistQueue;
import com.metrolist.music.playback.DownloadUtil;
import com.metrolist.music.playback.audio.SilenceDetectorAudioProcessor;
import com.metrolist.music.playback.audio.VolumeNormalizationAudioProcessor;
import com.metrolist.music.playback.queues.EmptyQueue;
import com.metrolist.music.playback.queues.ListQueue;
import com.metrolist.music.playback.queues.Queue;
import com.metrolist.music.playback.queues.QueueKt;
import com.metrolist.music.playback.queues.YouTubePlaylistQueue;
import com.metrolist.music.playback.queues.YouTubeQueue;
import com.metrolist.music.ui.component.BottomSheetState;
import com.metrolist.music.ui.component.LensController;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda13;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda75;
import com.metrolist.music.ui.utils.YouTubeUtilsKt;
import com.metrolist.music.utils.DataStoreKt$get$2;
import com.metrolist.music.utils.InnerTubeXPlayer;
import com.metrolist.music.utils.NetworkConnectivityObserver;
import com.metrolist.music.utils.ScrobbleManager;
import com.metrolist.music.utils.ScrobbleManager$scrobbleSong$1;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.SyncUtils$createPlaylist$1;
import com.metrolist.music.utils.SyncUtils$executeLikeSong$2$1;
import com.metrolist.music.utils.SyncUtils$executeSaveEpisode$2$3;
import com.metrolist.music.utils.SyncUtils$special$$inlined$map$1;
import com.metrolist.music.utils.Updater$checkForUpdate$2;
import com.metrolist.music.utils.Updater$getLatestRelease$2;
import com.metrolist.music.utils.UtilsKt;
import com.metrolist.music.viewmodels.HomeViewModel;
import com.metrolist.music.viewmodels.LocalFilter;
import com.metrolist.music.viewmodels.LocalPlaylistViewModel$2$page$1;
import com.metrolist.music.widget.MetrolistWidgetManager;
import com.metrolist.music.widget.MusicWidgetReceiver;
import com.metrolist.music.widget.PlaylistWidgetReceiver;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import dagger.hilt.EntryPoints;
import dev.chrisbanes.haze.RenderScriptContext;
import io.ktor.http.ContentType;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.UIntArray;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.IntIterator;
import kotlin.collections.ReversedListReadOnly;
import kotlin.comparisons.NaturalOrderComparator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesList;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.random.AbstractPlatformRandom;
import kotlin.random.Random;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.HexFormatKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlin.time.InstantKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__MergeKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.serialization.json.internal.JsonTreeReader;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.ws.RealWebSocket$$ExternalSyntheticLambda2;
import okio.FileMetadata;
import okio.Path;
import okio.PriorityQueue;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class MusicService extends Hilt_MusicService implements Player.Listener {
    public static volatile boolean isRunning;
    public static volatile CompletableDeferredImpl shutdownDeferred;
    public final byte MAX_RETRY_PER_SONG;
    public final short RETRY_DELAY_MS;
    public final StateFlowImpl _playerFlow;
    public final MusicService$audioDeviceCallback$1 audioDeviceCallback;
    public AudioFocusRequest audioFocusRequest;
    public final StateFlowImpl audioFocusVolumeMultiplier;
    public AudioManager audioManager;
    public AudioQuality audioQuality;
    public final StateFlowImpl automixItems;
    public final MusicBinder binder;
    public final LinkedHashSet bypassCacheForQualityChange;
    public volatile boolean cachedAutoLoadMore;
    public volatile boolean cachedAutoplay;
    public volatile boolean cachedDisableLoadMoreWhenRepeatAll;
    public volatile boolean cachedHideExplicit;
    public volatile boolean cachedHideVideoSongs;
    public boolean cachedNormalizationEnabled;
    public Integer cachedNormalizationGainMb;
    public String cachedNormalizationMediaId;
    public volatile boolean cachedPersistentQueue;
    public volatile boolean cachedShufflePlaylistFirst;
    public CastConnectionHandler castConnectionHandler;
    public ConnectivityManager connectivityManager;
    public NetworkConnectivityObserver connectivityObserver;
    public int consecutivePlaybackErr;
    public MediaControllerHolder controllerFuture;
    public boolean crossfadeEnabled;
    public StandaloneCoroutine crossfadeJob;
    public PlayerMessage crossfadeMessage;
    public final ChannelFlowTransformLatest currentFormat;
    public final LinkedHashMap currentMediaIdRetryCount;
    public final StateFlowImpl currentMediaMetadata;
    public Queue currentQueue;
    public final ReadonlyStateFlow currentSong;
    public final StateFlowImpl currentStreamClient;
    public MusicDatabase database;
    public volatile boolean discordIntentionalDisconnect;
    public volatile boolean discordRpcEnabled;
    public SimpleCache downloadCache;
    public DownloadUtil downloadUtil;
    public EQProfileRepository eqProfileRepository;
    public EqualizerService equalizerService;
    public ExoPlayerImpl fadingPlayer;
    public StandaloneCoroutine failedSongsClearJob;
    public boolean hasAudioFocus;
    public String initialBufferRecoveryAttemptedMediaId;
    public StandaloneCoroutine initialBufferRecoveryJob;
    public final StateFlowImpl instantSilenceSkipEnabled;
    public boolean isAudioEffectSessionOpened;
    public boolean isCrossfading;
    public final StateFlowImpl isMuted;
    public final StateFlowImpl isNetworkConnected;
    public boolean isPausedByVolumeMute;
    public final ReadonlyStateFlow isPlayerReady;
    public volatile boolean isScreenOff;
    public boolean isSilenceSkipping;
    public volatile long lastDiscordReconnectAttemptAtMs;
    public float lastPlaybackSpeed;
    public PersistPlayerState lastSavedPlayerState;
    public String lastTransitionedMediaId;
    public volatile Notification latestMediaNotification;
    public ListenTogetherManager listenTogetherManager;
    public volatile LoudnessLevel loudnessLevelCached;
    public long loudnessSetupGeneration;
    public StandaloneCoroutine loudnessSetupJob;
    public ImageLoader$Builder lyricsHelper;
    public MediaLibrarySessionCallback mediaLibrarySessionCallback;
    public MediaLibraryService.MediaLibrarySession mediaSession;
    public volatile boolean normalizationEnabledCached;
    public int openedAudioEffectSessionId;
    public int originalQueueSize;
    public final MusicService$$ExternalSyntheticLambda0 pauseTimeout;
    public boolean pausedDueToNetworkError;
    public Pair pendingWidgetUpdate;
    public final Map playbackUrlCache;
    public ExoPlayerImpl player;
    public SimpleCache playerCache;
    public final HashMap playerEqualizerProcessors;
    public final ReadonlyStateFlow playerFlow;
    public final StateFlowImpl playerInitialized;
    public final HashMap playerNormalizationProcessors;
    public final HashMap playerSilenceProcessors;
    public StateFlowImpl playerVolume;
    public String previousEpisodeId;
    public long previousEpisodePosition;
    public int previousMediaItemIndex;
    public String queueTitle;
    public final LinkedHashSet recentlyFailedSongs;
    public final Set recoveringSongs;
    public boolean reentrantFocusGain;
    public int retryCount;
    public StandaloneCoroutine retryJob;
    public final ContextScope scope;
    public final Handler screenOffHandler;
    public final MusicService$$ExternalSyntheticLambda0 screenOffTimeout;
    public final NetworkTypeObserver.Receiver screenStateReceiver;
    public ScrobbleManager scrobbleManager;
    public ExoPlayerImpl secondaryPlayer;
    public StandaloneCoroutine silenceSkipJob;
    public SleepTimer sleepTimer;
    public final StateFlowImpl sleepTimerVolumeMultiplier;
    public final StreamUrlCache songUrlCache;
    public volatile MutablePreferences startupPrefs;
    public SyncUtils syncUtils;
    public boolean taskCleared;
    public final StateFlowImpl waitingForNetworkConnection;
    public boolean wasPlayingBeforeAudioFocusLoss;
    public boolean wasPlayingBeforeVolumeMute;
    public MetrolistWidgetManager widgetManager;
    public boolean widgetUpdateInFlight;
    public StandaloneCoroutine widgetUpdateJob;
    public float crossfadeDuration = 5000.0f;
    public boolean crossfadeGapless = true;
    public final MusicService$secondaryPlayerListener$1 secondaryPlayerListener = new Player.Listener() { // from class: com.metrolist.music.playback.MusicService$secondaryPlayerListener$1
        @Override // androidx.media3.common.Player.Listener
        public final void onPlayerError(PlaybackException playbackException) {
            playbackException.getClass();
            Timber.Forest.tag("MusicService");
            ConnectionPool.e$1(new Object[0]);
            MusicService musicService = this.this$0;
            ExoPlayerImpl exoPlayerImpl = musicService.secondaryPlayer;
            if (exoPlayerImpl != null) {
                exoPlayerImpl.removeListener(this);
                exoPlayerImpl.stop();
                exoPlayerImpl.clearMediaItems();
                musicService.releaseExoPlayer(exoPlayerImpl);
            }
            musicService.secondaryPlayer = null;
        }
    };

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class MusicBinder extends Binder {
        public MusicBinder() {
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$buildPlaylistWidgetQueue$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public String L$2;
        public String L$3;
        public Object L$4;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            MusicService musicService = MusicService.this;
            boolean z = MusicService.isRunning;
            return musicService.buildPlaylistWidgetQueue(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$fetchArtistThumbnail$1, reason: invalid class name and case insensitive filesystem */
    public final class C01661 extends ContinuationImpl {
        public Song L$0;
        public ArtistEntity L$1;
        public int label;
        public /* synthetic */ Object result;

        public C01661(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            MusicService musicService = MusicService.this;
            boolean z = MusicService.isRunning;
            return musicService.fetchArtistThumbnail(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$getAutomix$1, reason: invalid class name and case insensitive filesystem */
    public final class C01671 extends SuspendLambda implements Function2 {
        public final /* synthetic */ String $playlistId;
        public Object L$0;
        public MusicService L$1;
        public NextResult L$2;
        public MediaMetadata L$3;
        public Object L$4;
        public byte label;
        public final /* synthetic */ MusicService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01671(String str, MusicService musicService, Continuation continuation) {
            super(2, continuation);
            this.$playlistId = str;
            this.this$0 = musicService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C01671(this.$playlistId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C01671) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x00c8 A[Catch: Exception -> 0x025c, TryCatch #0 {Exception -> 0x025c, blocks: (B:10:0x0028, B:90:0x0203, B:92:0x0207, B:94:0x0217, B:96:0x022a, B:97:0x022e, B:99:0x023e, B:100:0x024e, B:102:0x0254, B:15:0x0045, B:79:0x01df, B:82:0x01e4, B:84:0x01e8, B:86:0x01ec, B:18:0x005f, B:59:0x015f, B:61:0x0163, B:62:0x0171, B:64:0x0177, B:66:0x0188, B:67:0x018c, B:69:0x019c, B:70:0x01ac, B:72:0x01b2, B:73:0x01ba, B:75:0x01c0, B:21:0x0074, B:34:0x00c4, B:36:0x00c8, B:37:0x00dc, B:39:0x00e2, B:40:0x00f0, B:41:0x00f6, B:43:0x00fc, B:45:0x0104, B:46:0x0115, B:48:0x011b, B:49:0x0129, B:51:0x0130, B:53:0x0136, B:55:0x013e, B:22:0x007e, B:28:0x009e, B:30:0x00a2, B:25:0x008b), top: B:106:0x0014 }] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x011b A[Catch: Exception -> 0x025c, LOOP:5: B:46:0x0115->B:48:0x011b, LOOP_END, TryCatch #0 {Exception -> 0x025c, blocks: (B:10:0x0028, B:90:0x0203, B:92:0x0207, B:94:0x0217, B:96:0x022a, B:97:0x022e, B:99:0x023e, B:100:0x024e, B:102:0x0254, B:15:0x0045, B:79:0x01df, B:82:0x01e4, B:84:0x01e8, B:86:0x01ec, B:18:0x005f, B:59:0x015f, B:61:0x0163, B:62:0x0171, B:64:0x0177, B:66:0x0188, B:67:0x018c, B:69:0x019c, B:70:0x01ac, B:72:0x01b2, B:73:0x01ba, B:75:0x01c0, B:21:0x0074, B:34:0x00c4, B:36:0x00c8, B:37:0x00dc, B:39:0x00e2, B:40:0x00f0, B:41:0x00f6, B:43:0x00fc, B:45:0x0104, B:46:0x0115, B:48:0x011b, B:49:0x0129, B:51:0x0130, B:53:0x0136, B:55:0x013e, B:22:0x007e, B:28:0x009e, B:30:0x00a2, B:25:0x008b), top: B:106:0x0014 }] */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0136 A[Catch: Exception -> 0x025c, TryCatch #0 {Exception -> 0x025c, blocks: (B:10:0x0028, B:90:0x0203, B:92:0x0207, B:94:0x0217, B:96:0x022a, B:97:0x022e, B:99:0x023e, B:100:0x024e, B:102:0x0254, B:15:0x0045, B:79:0x01df, B:82:0x01e4, B:84:0x01e8, B:86:0x01ec, B:18:0x005f, B:59:0x015f, B:61:0x0163, B:62:0x0171, B:64:0x0177, B:66:0x0188, B:67:0x018c, B:69:0x019c, B:70:0x01ac, B:72:0x01b2, B:73:0x01ba, B:75:0x01c0, B:21:0x0074, B:34:0x00c4, B:36:0x00c8, B:37:0x00dc, B:39:0x00e2, B:40:0x00f0, B:41:0x00f6, B:43:0x00fc, B:45:0x0104, B:46:0x0115, B:48:0x011b, B:49:0x0129, B:51:0x0130, B:53:0x0136, B:55:0x013e, B:22:0x007e, B:28:0x009e, B:30:0x00a2, B:25:0x008b), top: B:106:0x0014 }] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0157  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0159  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0163 A[Catch: Exception -> 0x025c, TryCatch #0 {Exception -> 0x025c, blocks: (B:10:0x0028, B:90:0x0203, B:92:0x0207, B:94:0x0217, B:96:0x022a, B:97:0x022e, B:99:0x023e, B:100:0x024e, B:102:0x0254, B:15:0x0045, B:79:0x01df, B:82:0x01e4, B:84:0x01e8, B:86:0x01ec, B:18:0x005f, B:59:0x015f, B:61:0x0163, B:62:0x0171, B:64:0x0177, B:66:0x0188, B:67:0x018c, B:69:0x019c, B:70:0x01ac, B:72:0x01b2, B:73:0x01ba, B:75:0x01c0, B:21:0x0074, B:34:0x00c4, B:36:0x00c8, B:37:0x00dc, B:39:0x00e2, B:40:0x00f0, B:41:0x00f6, B:43:0x00fc, B:45:0x0104, B:46:0x0115, B:48:0x011b, B:49:0x0129, B:51:0x0130, B:53:0x0136, B:55:0x013e, B:22:0x007e, B:28:0x009e, B:30:0x00a2, B:25:0x008b), top: B:106:0x0014 }] */
        /* JADX WARN: Removed duplicated region for block: B:75:0x01c0 A[Catch: Exception -> 0x025c, TryCatch #0 {Exception -> 0x025c, blocks: (B:10:0x0028, B:90:0x0203, B:92:0x0207, B:94:0x0217, B:96:0x022a, B:97:0x022e, B:99:0x023e, B:100:0x024e, B:102:0x0254, B:15:0x0045, B:79:0x01df, B:82:0x01e4, B:84:0x01e8, B:86:0x01ec, B:18:0x005f, B:59:0x015f, B:61:0x0163, B:62:0x0171, B:64:0x0177, B:66:0x0188, B:67:0x018c, B:69:0x019c, B:70:0x01ac, B:72:0x01b2, B:73:0x01ba, B:75:0x01c0, B:21:0x0074, B:34:0x00c4, B:36:0x00c8, B:37:0x00dc, B:39:0x00e2, B:40:0x00f0, B:41:0x00f6, B:43:0x00fc, B:45:0x0104, B:46:0x0115, B:48:0x011b, B:49:0x0129, B:51:0x0130, B:53:0x0136, B:55:0x013e, B:22:0x007e, B:28:0x009e, B:30:0x00a2, B:25:0x008b), top: B:106:0x0014 }] */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01e3  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0202  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x0207 A[Catch: Exception -> 0x025c, TryCatch #0 {Exception -> 0x025c, blocks: (B:10:0x0028, B:90:0x0203, B:92:0x0207, B:94:0x0217, B:96:0x022a, B:97:0x022e, B:99:0x023e, B:100:0x024e, B:102:0x0254, B:15:0x0045, B:79:0x01df, B:82:0x01e4, B:84:0x01e8, B:86:0x01ec, B:18:0x005f, B:59:0x015f, B:61:0x0163, B:62:0x0171, B:64:0x0177, B:66:0x0188, B:67:0x018c, B:69:0x019c, B:70:0x01ac, B:72:0x01b2, B:73:0x01ba, B:75:0x01c0, B:21:0x0074, B:34:0x00c4, B:36:0x00c8, B:37:0x00dc, B:39:0x00e2, B:40:0x00f0, B:41:0x00f6, B:43:0x00fc, B:45:0x0104, B:46:0x0115, B:48:0x011b, B:49:0x0129, B:51:0x0130, B:53:0x0136, B:55:0x013e, B:22:0x007e, B:28:0x009e, B:30:0x00a2, B:25:0x008b), top: B:106:0x0014 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM1024next0E7RQCE;
            Object obj2;
            NextResult nextResult;
            Object obj3;
            MusicService musicService;
            MediaMetadata currentMetadata;
            Object objM1024next0E7RQCE2;
            Object obj4;
            Object obj5;
            MusicService musicService2;
            Iterator it;
            Object objM1024next0E7RQCE3;
            Object obj6;
            MediaMetadata mediaMetadata;
            MusicService musicService3;
            NextResult nextResult2;
            BrowseEndpoint browseEndpoint;
            Object objM1031relatedgIAlus;
            MusicService musicService4;
            byte b = this.label;
            MusicService musicService5 = this.this$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                YouTube youTube = YouTube.INSTANCE;
                WatchEndpoint watchEndpoint = new WatchEndpoint(61, null, this.$playlistId, null);
                this.label = (byte) 1;
                objM1024next0E7RQCE = youTube.m1024next0E7RQCE(watchEndpoint, null, this);
                if (objM1024next0E7RQCE == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (b != 1) {
                if (b == 2) {
                    nextResult = this.L$2;
                    musicService = this.L$1;
                    obj2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    obj3 = ((Result) obj).value;
                    if (!(obj3 instanceof Result.Failure)) {
                        StateFlowImpl stateFlowImpl = musicService.automixItems;
                        List list = ((NextResult) obj3).items;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(UuidKt.toMediaItem((SongItem) it2.next()));
                        }
                        stateFlowImpl.getClass();
                        stateFlowImpl.updateState(null, arrayList);
                    }
                    if (Result.m1866exceptionOrNullimpl(obj3) != null && !nextResult.items.isEmpty()) {
                        StateFlowImpl stateFlowImpl2 = musicService.automixItems;
                        List list2 = nextResult.items;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(UuidKt.toMediaItem((SongItem) it.next()));
                        }
                        stateFlowImpl2.getClass();
                        stateFlowImpl2.updateState(null, arrayList2);
                    }
                    objM1024next0E7RQCE = obj2;
                    if (Result.m1866exceptionOrNullimpl(objM1024next0E7RQCE) != null && (currentMetadata = IntMath.getCurrentMetadata(musicService5.player)) != null) {
                        YouTube youTube2 = YouTube.INSTANCE;
                        WatchEndpoint watchEndpoint2 = new WatchEndpoint(62, currentMetadata.id, null, null);
                        this.L$0 = objM1024next0E7RQCE;
                        this.L$1 = musicService5;
                        this.L$2 = null;
                        this.L$3 = currentMetadata;
                        this.label = (byte) 3;
                        objM1024next0E7RQCE2 = youTube2.m1024next0E7RQCE(watchEndpoint2, null, this);
                        if (objM1024next0E7RQCE2 != coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        obj4 = objM1024next0E7RQCE;
                        obj5 = objM1024next0E7RQCE2;
                        musicService2 = musicService5;
                        if (!(obj5 instanceof Result.Failure)) {
                        }
                        if (Result.m1866exceptionOrNullimpl(obj5) != null) {
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (b == 3) {
                    MediaMetadata mediaMetadata2 = this.L$3;
                    MusicService musicService6 = this.L$1;
                    Object obj7 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    musicService2 = musicService6;
                    obj4 = obj7;
                    currentMetadata = mediaMetadata2;
                    obj5 = ((Result) obj).value;
                    if (!(obj5 instanceof Result.Failure)) {
                        List list3 = ((NextResult) obj5).items;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj8 : list3) {
                            if (!Intrinsics.areEqual(((SongItem) obj8).id, currentMetadata.id)) {
                                arrayList3.add(obj8);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                        int size = arrayList3.size();
                        int i = 0;
                        while (i < size) {
                            Object obj9 = arrayList3.get(i);
                            i++;
                            arrayList4.add(UuidKt.toMediaItem((SongItem) obj9));
                        }
                        if (!arrayList4.isEmpty()) {
                            StateFlowImpl stateFlowImpl3 = musicService2.automixItems;
                            stateFlowImpl3.getClass();
                            stateFlowImpl3.updateState(null, arrayList4);
                        }
                    }
                    if (Result.m1866exceptionOrNullimpl(obj5) != null) {
                        YouTube youTube3 = YouTube.INSTANCE;
                        WatchEndpoint watchEndpoint3 = new WatchEndpoint(62, currentMetadata.id, null, null);
                        this.L$0 = obj4;
                        this.L$1 = musicService2;
                        this.L$2 = null;
                        this.L$3 = currentMetadata;
                        this.L$4 = obj5;
                        this.label = (byte) 4;
                        objM1024next0E7RQCE3 = youTube3.m1024next0E7RQCE(watchEndpoint3, null, this);
                        if (objM1024next0E7RQCE3 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        obj6 = obj5;
                        mediaMetadata = currentMetadata;
                        musicService3 = musicService2;
                        if (objM1024next0E7RQCE3 instanceof Result.Failure) {
                        }
                        nextResult2 = (NextResult) objM1024next0E7RQCE3;
                        if (nextResult2 != null) {
                            YouTube youTube4 = YouTube.INSTANCE;
                            this.L$0 = obj4;
                            this.L$1 = musicService3;
                            this.L$2 = null;
                            this.L$3 = mediaMetadata;
                            this.L$4 = obj6;
                            this.label = (byte) 5;
                            objM1031relatedgIAlus = youTube4.m1031relatedgIAlus(browseEndpoint, this);
                            if (objM1031relatedgIAlus != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (b == 4) {
                    Object obj10 = this.L$4;
                    MediaMetadata mediaMetadata3 = this.L$3;
                    musicService3 = this.L$1;
                    obj4 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM1024next0E7RQCE3 = ((Result) obj).value;
                    obj6 = obj10;
                    mediaMetadata = mediaMetadata3;
                    if (objM1024next0E7RQCE3 instanceof Result.Failure) {
                        objM1024next0E7RQCE3 = null;
                    }
                    nextResult2 = (NextResult) objM1024next0E7RQCE3;
                    if (nextResult2 != null && (browseEndpoint = nextResult2.relatedEndpoint) != null) {
                        YouTube youTube42 = YouTube.INSTANCE;
                        this.L$0 = obj4;
                        this.L$1 = musicService3;
                        this.L$2 = null;
                        this.L$3 = mediaMetadata;
                        this.L$4 = obj6;
                        this.label = (byte) 5;
                        objM1031relatedgIAlus = youTube42.m1031relatedgIAlus(browseEndpoint, this);
                        if (objM1031relatedgIAlus != coroutineSingletons) {
                            musicService4 = musicService3;
                            if (!(objM1031relatedgIAlus instanceof Result.Failure)) {
                            }
                        }
                        return coroutineSingletons;
                    }
                    return Unit.INSTANCE;
                }
                if (b != 5) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mediaMetadata = this.L$3;
                musicService4 = this.L$1;
                ResultKt.throwOnFailure(obj);
                objM1031relatedgIAlus = ((Result) obj).value;
                if (!(objM1031relatedgIAlus instanceof Result.Failure)) {
                    ArrayList arrayList5 = ((RelatedPage) objM1031relatedgIAlus).songs;
                    ArrayList arrayList6 = new ArrayList();
                    int size2 = arrayList5.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj11 = arrayList5.get(i2);
                        i2++;
                        if (!Intrinsics.areEqual(((SongItem) obj11).id, mediaMetadata.id)) {
                            arrayList6.add(obj11);
                        }
                    }
                    ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
                    int size3 = arrayList6.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj12 = arrayList6.get(i3);
                        i3++;
                        arrayList7.add(UuidKt.toMediaItem((SongItem) obj12));
                    }
                    if (!arrayList7.isEmpty()) {
                        StateFlowImpl stateFlowImpl4 = musicService4.automixItems;
                        stateFlowImpl4.getClass();
                        stateFlowImpl4.updateState(null, arrayList7);
                    }
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            objM1024next0E7RQCE = ((Result) obj).value;
            if (objM1024next0E7RQCE instanceof Result.Failure) {
                if (Result.m1866exceptionOrNullimpl(objM1024next0E7RQCE) != null) {
                }
                return Unit.INSTANCE;
            }
            NextResult nextResult3 = (NextResult) objM1024next0E7RQCE;
            YouTube youTube5 = YouTube.INSTANCE;
            WatchEndpoint watchEndpoint4 = new WatchEndpoint(61, null, nextResult3.endpoint.playlistId, null);
            this.L$0 = objM1024next0E7RQCE;
            this.L$1 = musicService5;
            this.L$2 = nextResult3;
            this.label = (byte) 2;
            Object objM1024next0E7RQCE4 = youTube5.m1024next0E7RQCE(watchEndpoint4, null, this);
            if (objM1024next0E7RQCE4 != coroutineSingletons) {
                obj2 = objM1024next0E7RQCE;
                nextResult = nextResult3;
                obj3 = objM1024next0E7RQCE4;
                musicService = musicService5;
                if (!(obj3 instanceof Result.Failure)) {
                }
                if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                    StateFlowImpl stateFlowImpl22 = musicService.automixItems;
                    List list22 = nextResult.items;
                    ArrayList arrayList22 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list22, 10));
                    it = list22.iterator();
                    while (it.hasNext()) {
                    }
                    stateFlowImpl22.getClass();
                    stateFlowImpl22.updateState(null, arrayList22);
                }
                objM1024next0E7RQCE = obj2;
                if (Result.m1866exceptionOrNullimpl(objM1024next0E7RQCE) != null) {
                    YouTube youTube22 = YouTube.INSTANCE;
                    WatchEndpoint watchEndpoint22 = new WatchEndpoint(62, currentMetadata.id, null, null);
                    this.L$0 = objM1024next0E7RQCE;
                    this.L$1 = musicService5;
                    this.L$2 = null;
                    this.L$3 = currentMetadata;
                    this.label = (byte) 3;
                    objM1024next0E7RQCE2 = youTube22.m1024next0E7RQCE(watchEndpoint22, null, this);
                    if (objM1024next0E7RQCE2 != coroutineSingletons) {
                    }
                }
                return Unit.INSTANCE;
            }
            return coroutineSingletons;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$markCachedIfFullyDownloaded$1, reason: invalid class name and case insensitive filesystem */
    public final class C01681 extends ContinuationImpl {
        public long J$0;
        public String L$0;
        public Song L$1;
        public int label;
        public /* synthetic */ Object result;

        public C01681(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            MusicService musicService = MusicService.this;
            boolean z = MusicService.isRunning;
            return musicService.markCachedIfFullyDownloaded(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$onCreate$12, reason: invalid class name */
    public final class AnonymousClass12 extends SuspendLambda implements Function5 {
        public /* synthetic */ float F$0;
        public /* synthetic */ float F$1;
        public /* synthetic */ float F$2;
        public /* synthetic */ boolean Z$0;

        public AnonymousClass12(Continuation continuation) {
            super(5, continuation);
        }

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            float fFloatValue = ((Number) obj).floatValue();
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            float fFloatValue2 = ((Number) obj3).floatValue();
            float fFloatValue3 = ((Number) obj4).floatValue();
            AnonymousClass12 anonymousClass12 = MusicService.this.new AnonymousClass12((Continuation) obj5);
            anonymousClass12.F$0 = fFloatValue;
            anonymousClass12.Z$0 = zBooleanValue;
            anonymousClass12.F$1 = fFloatValue2;
            anonymousClass12.F$2 = fFloatValue3;
            return anonymousClass12.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f = this.F$0;
            boolean z = this.Z$0;
            float f2 = this.F$1;
            float f3 = this.F$2;
            ResultKt.throwOnFailure(obj);
            boolean z2 = MusicService.isRunning;
            float fCoerceIn = CropImageView.DEFAULT_ASPECT_RATIO;
            if (!z) {
                fCoerceIn = UuidKt.coerceIn(f * f2 * f3, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
            }
            return new Float(fCoerceIn);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$onCreate$15, reason: invalid class name */
    public final class AnonymousClass15 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ MusicService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass15(byte b, MusicService musicService, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = musicService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            MusicService musicService = this.this$0;
            switch (b) {
                case 0:
                    return new AnonymousClass15((byte) 0, musicService, continuation);
                case 1:
                    return new AnonymousClass15((byte) 1, musicService, continuation);
                case 2:
                    return new AnonymousClass15((byte) 2, musicService, continuation);
                case 3:
                    return new AnonymousClass15((byte) 3, musicService, continuation);
                case 4:
                    return new AnonymousClass15((byte) 4, musicService, continuation);
                case 5:
                    return new AnonymousClass15((byte) 5, musicService, continuation);
                case 6:
                    return new AnonymousClass15((byte) 6, musicService, continuation);
                default:
                    return new AnonymousClass15((byte) 7, musicService, continuation);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Throwable {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
                case 0:
                    ((AnonymousClass15) create((Song) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 1:
                    ((AnonymousClass15) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 2:
                    ((AnonymousClass15) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 3:
                    ((AnonymousClass15) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
            }
            return ((AnonymousClass15) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            MusicService musicService = this.this$0;
            switch (b) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MusicService.updateNotification$default(musicService);
                    MusicService.updateWidgetUI$default(musicService, musicService.player.isPlaying());
                    return unit;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    try {
                        DisplayCompat.scheduleFromPreferences(musicService);
                    } catch (Throwable unused) {
                        Timber.Forest.tag("MusicService");
                        ConnectionPool.e$1(new Object[0]);
                    }
                    return unit;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    DisplayCompat.scheduleFromPreferences(musicService);
                    return unit;
                case 3:
                    ResultKt.throwOnFailure(obj);
                    DiscordRpcManager discordRpcManager = DiscordRpcManager.INSTANCE;
                    if (!discordRpcManager.isInitialized()) {
                        Timber.Forest.tag("DiscordSvc");
                        ConnectionPool.i(new Object[0]);
                        discordRpcManager.init(musicService);
                    }
                    String accessToken = discordRpcManager.getAccessToken();
                    accessToken.getClass();
                    discordRpcManager.reconnectWithToken(accessToken);
                    return unit;
                case 4:
                    ResultKt.throwOnFailure(obj);
                    MediaItem currentMediaItem = musicService.player.getCurrentMediaItem();
                    if (currentMediaItem != null) {
                        return currentMediaItem.mediaId;
                    }
                    return null;
                case 5:
                    ResultKt.throwOnFailure(obj);
                    MediaMetadata currentMetadata = IntMath.getCurrentMetadata(musicService.player);
                    return new Pair(currentMetadata != null ? currentMetadata.id : null, Boolean.valueOf(musicService.player.isPlaying()));
                case 6:
                    ResultKt.throwOnFailure(obj);
                    return new Pair(new Long(musicService.player.getCurrentPosition()), new Float(musicService.player.getPlaybackParameters().speed));
                default:
                    ResultKt.throwOnFailure(obj);
                    return new Triple(new Long(musicService.player.getCurrentPosition()), new Float(musicService.player.getPlaybackParameters().speed), Boolean.valueOf(musicService.player.isPlaying()));
            }
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$onCreate$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId;
        public boolean label;
        public final /* synthetic */ MusicService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(byte b, MusicService musicService, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = musicService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            MusicService musicService = this.this$0;
            switch (b) {
                case 0:
                    return new AnonymousClass2((byte) 0, musicService, continuation);
                case 1:
                    return new AnonymousClass2((byte) 1, musicService, continuation);
                case 2:
                    return new AnonymousClass2((byte) 2, musicService, continuation);
                case 3:
                    return new AnonymousClass2((byte) 3, musicService, continuation);
                case 4:
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2((byte) 4, musicService, continuation);
                    anonymousClass2.label = ((Boolean) obj).booleanValue();
                    return anonymousClass2;
                case 5:
                    AnonymousClass2 anonymousClass22 = new AnonymousClass2((byte) 5, musicService, continuation);
                    anonymousClass22.label = ((Boolean) obj).booleanValue();
                    return anonymousClass22;
                case 6:
                    return new AnonymousClass2((byte) 6, musicService, continuation);
                case 7:
                    return new AnonymousClass2((byte) 7, musicService, continuation);
                case 8:
                    AnonymousClass2 anonymousClass23 = new AnonymousClass2((byte) 8, musicService, continuation);
                    anonymousClass23.label = ((Boolean) obj).booleanValue();
                    return anonymousClass23;
                case 9:
                    AnonymousClass2 anonymousClass24 = new AnonymousClass2((byte) 9, musicService, continuation);
                    anonymousClass24.label = ((Boolean) obj).booleanValue();
                    return anonymousClass24;
                case 10:
                    return new AnonymousClass2((byte) 10, musicService, continuation);
                case 11:
                    return new AnonymousClass2((byte) 11, musicService, continuation);
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    return new AnonymousClass2((byte) 12, musicService, continuation);
                case 13:
                    return new AnonymousClass2((byte) 13, musicService, continuation);
                case 14:
                    return new AnonymousClass2((byte) 14, musicService, continuation);
                case 15:
                    return new AnonymousClass2((byte) 15, musicService, continuation);
                case 16:
                    return new AnonymousClass2((byte) 16, musicService, continuation);
                case 17:
                    return new AnonymousClass2((byte) 17, musicService, continuation);
                case 18:
                    return new AnonymousClass2((byte) 18, musicService, continuation);
                case 19:
                    return new AnonymousClass2((byte) 19, musicService, continuation);
                case 20:
                    return new AnonymousClass2((byte) 20, musicService, continuation);
                case 21:
                    return new AnonymousClass2((byte) 21, musicService, continuation);
                default:
                    return new AnonymousClass2((byte) 22, musicService, continuation);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Throwable {
            byte b = this.$r8$classId;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            Unit unit = Unit.INSTANCE;
            switch (b) {
                case 3:
                    ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 4:
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 5:
                    Boolean bool2 = (Boolean) obj;
                    bool2.booleanValue();
                    ((AnonymousClass2) create(bool2, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 6:
                    ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 7:
                    ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 8:
                    Boolean bool3 = (Boolean) obj;
                    bool3.booleanValue();
                    ((AnonymousClass2) create(bool3, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 9:
                    Boolean bool4 = (Boolean) obj;
                    bool4.booleanValue();
                    ((AnonymousClass2) create(bool4, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 17:
                    ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
            }
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x009b A[Catch: all -> 0x0084, Exception -> 0x0088, TRY_ENTER, TryCatch #3 {Exception -> 0x0088, all -> 0x0084, blocks: (B:22:0x007c, B:29:0x0093, B:32:0x009b, B:34:0x00b5, B:37:0x00bb, B:41:0x00cb, B:43:0x00cf, B:46:0x00e8, B:49:0x00f5, B:51:0x00f9, B:53:0x0108, B:55:0x0111, B:45:0x00de, B:39:0x00bf), top: B:322:0x007c }] */
        /* JADX WARN: Type inference failed for: r0v93, types: [com.metrolist.music.widget.MetrolistWidgetManager] */
        /* JADX WARN: Type inference failed for: r13v21, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r5v14 */
        /* JADX WARN: Type inference failed for: r5v7 */
        /* JADX WARN: Type inference failed for: r5v8, types: [com.metrolist.music.db.entities.SongEntity] */
        /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.String] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0129 -> B:60:0x012d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            ScrobbleManager scrobbleManager;
            Object objNextPage;
            Object objWithContext;
            MusicService musicService;
            Pair pair;
            String string;
            String string2;
            Pair pair2;
            CoroutineSingletons coroutineSingletons;
            List list;
            final byte b = 8;
            byte b2 = 18;
            final byte b3 = 3;
            byte b4 = 2;
            final byte b5 = 0;
            boolean z = true;
            Pair pair3 = null;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            switch (this.$r8$classId) {
                case 0:
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z5 = this.label;
                    if (z5) {
                        if (z5) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    Flow data = UtilsKt.getDataStore(this.this$0).getData();
                    this.label = true;
                    Object objFirst = StateFlowKt.first(data, this);
                    return objFirst == coroutineSingletons2 ? coroutineSingletons2 : objFirst;
                case 1:
                    MusicService musicService2 = this.this$0;
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z6 = this.label;
                    if (!z6) {
                        ResultKt.throwOnFailure(obj);
                        this.label = true;
                        if (AwaitKt.delay(300L, this) == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                    } else {
                        if (!z6) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (musicService2.hasAudioFocus && musicService2.wasPlayingBeforeAudioFocusLoss && !musicService2.player.isPlaying()) {
                        CastConnectionHandler castConnectionHandler = musicService2.castConnectionHandler;
                        if (castConnectionHandler == null || !((Boolean) castConnectionHandler.isCasting.getValue()).booleanValue()) {
                            musicService2.player.setPlayWhenReady(true);
                        }
                        musicService2.wasPlayingBeforeAudioFocusLoss = false;
                    }
                    musicService2.reentrantFocusGain = false;
                    return Unit.INSTANCE;
                case 2:
                    CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z7 = this.label;
                    if (!z7) {
                        ResultKt.throwOnFailure(obj);
                        this.label = true;
                        if (AwaitKt.delay(300000L, this) == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                    } else {
                        if (!z7) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.this$0.recentlyFailedSongs.clear();
                    Timber.Forest.tag("MusicService");
                    ConnectionPool.d(new Object[0]);
                    return Unit.INSTANCE;
                case 3:
                    final MusicService musicService3 = this.this$0;
                    CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z8 = this.label;
                    if (!z8) {
                        ResultKt.throwOnFailure(obj);
                        NetworkConnectivityObserver networkConnectivityObserver = musicService3.connectivityObserver;
                        if (networkConnectivityObserver == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("connectivityObserver");
                            throw null;
                        }
                        ReadonlyStateFlow readonlyStateFlow = networkConnectivityObserver.networkStatus;
                        final boolean z9 = z ? 1 : 0;
                        FlowCollector flowCollector = new FlowCollector() { // from class: com.metrolist.music.playback.MusicService$onCreate$9$1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                switch (z9) {
                                    case 0:
                                        SavedEQProfile savedEQProfile = (SavedEQProfile) obj2;
                                        MusicService musicService4 = musicService3;
                                        EqualizerService equalizerService = musicService4.equalizerService;
                                        if (savedEQProfile != null) {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            if (!(equalizerService.m1068applyProfileIoAF18A(savedEQProfile) instanceof Result.Failure) && musicService4.player.getPlaybackState() == 3 && musicService4.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl = musicService4.player;
                                                exoPlayerImpl.seekToCurrentItem(exoPlayerImpl.getCurrentPosition());
                                            }
                                        } else {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            equalizerService.disable();
                                            if (musicService4.player.getPlaybackState() == 3 && musicService4.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl2 = musicService4.player;
                                                exoPlayerImpl2.seekToCurrentItem(exoPlayerImpl2.getCurrentPosition());
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    case 1:
                                        Boolean bool = (Boolean) obj2;
                                        boolean zBooleanValue = bool.booleanValue();
                                        MusicService musicService5 = musicService3;
                                        StateFlowImpl stateFlowImpl = musicService5.isNetworkConnected;
                                        stateFlowImpl.getClass();
                                        stateFlowImpl.updateState(null, bool);
                                        if (zBooleanValue && ((Boolean) musicService5.waitingForNetworkConnection.getValue()).booleanValue()) {
                                            musicService5.triggerRetry();
                                        }
                                        if (zBooleanValue && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService5.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 2:
                                        DiscordRpcManager.Status status = (DiscordRpcManager.Status) obj2;
                                        ConnectionPool connectionPool = Timber.Forest;
                                        connectionPool.tag("DiscordSvc");
                                        ConnectionPool.i(status, Boolean.valueOf(musicService3.discordRpcEnabled), Boolean.valueOf(musicService3.player.isPlaying()));
                                        if (status == DiscordRpcManager.Status.Connected && musicService3.discordRpcEnabled) {
                                            connectionPool.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService3.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 3:
                                        ((Number) obj2).intValue();
                                        if (musicService3.discordRpcEnabled && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService3.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 4:
                                        musicService3.cachedPersistentQueue = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 5:
                                        musicService3.cachedAutoplay = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 6:
                                        musicService3.cachedDisableLoadMoreWhenRepeatAll = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 7:
                                        musicService3.cachedHideExplicit = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 8:
                                        musicService3.cachedHideVideoSongs = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 9:
                                        musicService3.cachedShufflePlaylistFirst = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    default:
                                        musicService3.cachedAutoLoadMore = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                }
                            }
                        };
                        this.label = true;
                        if (readonlyStateFlow.$$delegate_0.collect(flowCollector, this) == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                    } else {
                        if (!z8) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2();
                    return null;
                case 4:
                    boolean z10 = this.label;
                    ResultKt.throwOnFailure(obj);
                    MusicService musicService4 = this.this$0;
                    IntMath.setOffloadEnabled(musicService4.player, z10);
                    ExoPlayerImpl exoPlayerImpl = musicService4.secondaryPlayer;
                    if (exoPlayerImpl != null) {
                        IntMath.setOffloadEnabled(exoPlayerImpl, z10);
                    }
                    return Unit.INSTANCE;
                case 5:
                    boolean z11 = this.label;
                    ResultKt.throwOnFailure(obj);
                    ConnectionPool connectionPool = Timber.Forest;
                    connectionPool.tag("DiscordSvc");
                    Boolean boolValueOf = Boolean.valueOf(z11);
                    DiscordRpcManager discordRpcManager = DiscordRpcManager.INSTANCE;
                    ConnectionPool.i(boolValueOf, Boolean.valueOf(discordRpcManager.isReady()), Boolean.valueOf(discordRpcManager.getAccessToken() != null));
                    this.this$0.discordRpcEnabled = z11;
                    if (z11) {
                        this.this$0.discordIntentionalDisconnect = false;
                        if (discordRpcManager.isReady()) {
                            connectionPool.tag("DiscordSvc");
                            ConnectionPool.i(new Object[0]);
                            this.this$0.syncDiscordState();
                        } else if (discordRpcManager.getAccessToken() != null) {
                            connectionPool.tag("DiscordSvc");
                            ConnectionPool.i(new Object[0]);
                            MusicService musicService5 = this.this$0;
                            ContextScope contextScope = musicService5.scope;
                            DefaultScheduler defaultScheduler = Dispatchers.Default;
                            AwaitKt.launch$default(contextScope, DefaultIoScheduler.INSTANCE, null, new AnonymousClass15(b3, musicService5, z3 ? 1 : 0), 2);
                        } else {
                            connectionPool.tag("DiscordSvc");
                            ConnectionPool.w(new Object[0]);
                        }
                    } else if (discordRpcManager.isReady()) {
                        connectionPool.tag("DiscordSvc");
                        ConnectionPool.i(new Object[0]);
                        ContextScope contextScope2 = this.this$0.scope;
                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                        AwaitKt.launch$default(contextScope2, DefaultIoScheduler.INSTANCE, null, new App$Companion$forgetAccount$2(2, z2 ? 1 : 0, b), 2);
                    }
                    return Unit.INSTANCE;
                case 6:
                    CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z12 = this.label;
                    if (!z12) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow connectionStatus = DiscordRpcManager.INSTANCE.getConnectionStatus();
                        final MusicService musicService6 = this.this$0;
                        final byte b6 = 2;
                        FlowCollector flowCollector2 = new FlowCollector() { // from class: com.metrolist.music.playback.MusicService$onCreate$9$1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                switch (b6) {
                                    case 0:
                                        SavedEQProfile savedEQProfile = (SavedEQProfile) obj2;
                                        MusicService musicService42 = musicService6;
                                        EqualizerService equalizerService = musicService42.equalizerService;
                                        if (savedEQProfile != null) {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            if (!(equalizerService.m1068applyProfileIoAF18A(savedEQProfile) instanceof Result.Failure) && musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl2 = musicService42.player;
                                                exoPlayerImpl2.seekToCurrentItem(exoPlayerImpl2.getCurrentPosition());
                                            }
                                        } else {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            equalizerService.disable();
                                            if (musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl22 = musicService42.player;
                                                exoPlayerImpl22.seekToCurrentItem(exoPlayerImpl22.getCurrentPosition());
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    case 1:
                                        Boolean bool = (Boolean) obj2;
                                        boolean zBooleanValue = bool.booleanValue();
                                        MusicService musicService52 = musicService6;
                                        StateFlowImpl stateFlowImpl = musicService52.isNetworkConnected;
                                        stateFlowImpl.getClass();
                                        stateFlowImpl.updateState(null, bool);
                                        if (zBooleanValue && ((Boolean) musicService52.waitingForNetworkConnection.getValue()).booleanValue()) {
                                            musicService52.triggerRetry();
                                        }
                                        if (zBooleanValue && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService52.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 2:
                                        DiscordRpcManager.Status status = (DiscordRpcManager.Status) obj2;
                                        ConnectionPool connectionPool2 = Timber.Forest;
                                        connectionPool2.tag("DiscordSvc");
                                        ConnectionPool.i(status, Boolean.valueOf(musicService6.discordRpcEnabled), Boolean.valueOf(musicService6.player.isPlaying()));
                                        if (status == DiscordRpcManager.Status.Connected && musicService6.discordRpcEnabled) {
                                            connectionPool2.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService6.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 3:
                                        ((Number) obj2).intValue();
                                        if (musicService6.discordRpcEnabled && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService6.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 4:
                                        musicService6.cachedPersistentQueue = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 5:
                                        musicService6.cachedAutoplay = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 6:
                                        musicService6.cachedDisableLoadMoreWhenRepeatAll = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 7:
                                        musicService6.cachedHideExplicit = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 8:
                                        musicService6.cachedHideVideoSongs = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 9:
                                        musicService6.cachedShufflePlaylistFirst = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    default:
                                        musicService6.cachedAutoLoadMore = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                }
                            }
                        };
                        this.label = true;
                        if (connectionStatus.collect(flowCollector2, this) == coroutineSingletons6) {
                            return coroutineSingletons6;
                        }
                    } else {
                        if (!z12) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2();
                    return null;
                case 7:
                    CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z13 = this.label;
                    if (!z13) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow settingsChanged = DiscordRpcManager.INSTANCE.getSettingsChanged();
                        final MusicService musicService7 = this.this$0;
                        FlowCollector flowCollector3 = new FlowCollector() { // from class: com.metrolist.music.playback.MusicService$onCreate$9$1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                switch (b3) {
                                    case 0:
                                        SavedEQProfile savedEQProfile = (SavedEQProfile) obj2;
                                        MusicService musicService42 = musicService7;
                                        EqualizerService equalizerService = musicService42.equalizerService;
                                        if (savedEQProfile != null) {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            if (!(equalizerService.m1068applyProfileIoAF18A(savedEQProfile) instanceof Result.Failure) && musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl2 = musicService42.player;
                                                exoPlayerImpl2.seekToCurrentItem(exoPlayerImpl2.getCurrentPosition());
                                            }
                                        } else {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            equalizerService.disable();
                                            if (musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl22 = musicService42.player;
                                                exoPlayerImpl22.seekToCurrentItem(exoPlayerImpl22.getCurrentPosition());
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    case 1:
                                        Boolean bool = (Boolean) obj2;
                                        boolean zBooleanValue = bool.booleanValue();
                                        MusicService musicService52 = musicService7;
                                        StateFlowImpl stateFlowImpl = musicService52.isNetworkConnected;
                                        stateFlowImpl.getClass();
                                        stateFlowImpl.updateState(null, bool);
                                        if (zBooleanValue && ((Boolean) musicService52.waitingForNetworkConnection.getValue()).booleanValue()) {
                                            musicService52.triggerRetry();
                                        }
                                        if (zBooleanValue && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService52.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 2:
                                        DiscordRpcManager.Status status = (DiscordRpcManager.Status) obj2;
                                        ConnectionPool connectionPool2 = Timber.Forest;
                                        connectionPool2.tag("DiscordSvc");
                                        ConnectionPool.i(status, Boolean.valueOf(musicService7.discordRpcEnabled), Boolean.valueOf(musicService7.player.isPlaying()));
                                        if (status == DiscordRpcManager.Status.Connected && musicService7.discordRpcEnabled) {
                                            connectionPool2.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService7.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 3:
                                        ((Number) obj2).intValue();
                                        if (musicService7.discordRpcEnabled && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService7.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 4:
                                        musicService7.cachedPersistentQueue = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 5:
                                        musicService7.cachedAutoplay = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 6:
                                        musicService7.cachedDisableLoadMoreWhenRepeatAll = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 7:
                                        musicService7.cachedHideExplicit = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 8:
                                        musicService7.cachedHideVideoSongs = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 9:
                                        musicService7.cachedShufflePlaylistFirst = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    default:
                                        musicService7.cachedAutoLoadMore = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                }
                            }
                        };
                        this.label = true;
                        if (settingsChanged.collect(flowCollector3, this) == coroutineSingletons7) {
                            return coroutineSingletons7;
                        }
                    } else {
                        if (!z13) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2();
                    return null;
                case 8:
                    MusicService musicService8 = this.this$0;
                    boolean z14 = this.label;
                    ResultKt.throwOnFailure(obj);
                    if (z14 && musicService8.scrobbleManager == null) {
                        ScrobbleManager scrobbleManager2 = new ScrobbleManager(musicService8.scope, ((Number) UtilsKt.get(UtilsKt.getDataStore(musicService8), PreferenceKeysKt.ScrobbleMinSongDurationKey, new Integer(30))).intValue(), ((Number) UtilsKt.get(UtilsKt.getDataStore(musicService8), PreferenceKeysKt.ScrobbleDelayPercentKey, new Float(0.5f))).floatValue(), ((Number) UtilsKt.get(UtilsKt.getDataStore(musicService8), PreferenceKeysKt.ScrobbleDelaySecondsKey, new Integer(180))).intValue());
                        musicService8.scrobbleManager = scrobbleManager2;
                        scrobbleManager2.useNowPlaying = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(musicService8), PreferenceKeysKt.LastFMUseNowPlaying, Boolean.FALSE)).booleanValue();
                    } else if (!z14 && (scrobbleManager = musicService8.scrobbleManager) != null) {
                        StandaloneCoroutine standaloneCoroutine = scrobbleManager.scrobbleJob;
                        if (standaloneCoroutine != null) {
                            standaloneCoroutine.cancel(null);
                        }
                        scrobbleManager.scrobbleRemainingMillis = 0L;
                        scrobbleManager.scrobbleTimerStartedAt = 0L;
                        scrobbleManager.songStartedAt = 0L;
                        scrobbleManager.songStarted = false;
                        musicService8.scrobbleManager = null;
                    }
                    return Unit.INSTANCE;
                case 9:
                    boolean z15 = this.label;
                    ResultKt.throwOnFailure(obj);
                    ScrobbleManager scrobbleManager3 = this.this$0.scrobbleManager;
                    if (scrobbleManager3 != null) {
                        scrobbleManager3.useNowPlaying = z15;
                    }
                    return Unit.INSTANCE;
                case 10:
                    final MusicService musicService9 = this.this$0;
                    CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z16 = this.label;
                    if (!z16) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowDistinctUntilChanged = StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(musicService9).getData(), (byte) 15));
                        final byte b7 = 4;
                        FlowCollector flowCollector4 = new FlowCollector() { // from class: com.metrolist.music.playback.MusicService$onCreate$9$1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                switch (b7) {
                                    case 0:
                                        SavedEQProfile savedEQProfile = (SavedEQProfile) obj2;
                                        MusicService musicService42 = musicService9;
                                        EqualizerService equalizerService = musicService42.equalizerService;
                                        if (savedEQProfile != null) {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            if (!(equalizerService.m1068applyProfileIoAF18A(savedEQProfile) instanceof Result.Failure) && musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl2 = musicService42.player;
                                                exoPlayerImpl2.seekToCurrentItem(exoPlayerImpl2.getCurrentPosition());
                                            }
                                        } else {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            equalizerService.disable();
                                            if (musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl22 = musicService42.player;
                                                exoPlayerImpl22.seekToCurrentItem(exoPlayerImpl22.getCurrentPosition());
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    case 1:
                                        Boolean bool = (Boolean) obj2;
                                        boolean zBooleanValue = bool.booleanValue();
                                        MusicService musicService52 = musicService9;
                                        StateFlowImpl stateFlowImpl = musicService52.isNetworkConnected;
                                        stateFlowImpl.getClass();
                                        stateFlowImpl.updateState(null, bool);
                                        if (zBooleanValue && ((Boolean) musicService52.waitingForNetworkConnection.getValue()).booleanValue()) {
                                            musicService52.triggerRetry();
                                        }
                                        if (zBooleanValue && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService52.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 2:
                                        DiscordRpcManager.Status status = (DiscordRpcManager.Status) obj2;
                                        ConnectionPool connectionPool2 = Timber.Forest;
                                        connectionPool2.tag("DiscordSvc");
                                        ConnectionPool.i(status, Boolean.valueOf(musicService9.discordRpcEnabled), Boolean.valueOf(musicService9.player.isPlaying()));
                                        if (status == DiscordRpcManager.Status.Connected && musicService9.discordRpcEnabled) {
                                            connectionPool2.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService9.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 3:
                                        ((Number) obj2).intValue();
                                        if (musicService9.discordRpcEnabled && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService9.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 4:
                                        musicService9.cachedPersistentQueue = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 5:
                                        musicService9.cachedAutoplay = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 6:
                                        musicService9.cachedDisableLoadMoreWhenRepeatAll = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 7:
                                        musicService9.cachedHideExplicit = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 8:
                                        musicService9.cachedHideVideoSongs = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 9:
                                        musicService9.cachedShufflePlaylistFirst = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    default:
                                        musicService9.cachedAutoLoadMore = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                }
                            }
                        };
                        this.label = true;
                        if (flowDistinctUntilChanged.collect(flowCollector4, this) == coroutineSingletons8) {
                            return coroutineSingletons8;
                        }
                    } else {
                        if (!z16) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 11:
                    final MusicService musicService10 = this.this$0;
                    CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z17 = this.label;
                    if (!z17) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowDistinctUntilChanged2 = StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(musicService10).getData(), (byte) 16));
                        final byte b8 = 5;
                        FlowCollector flowCollector5 = new FlowCollector() { // from class: com.metrolist.music.playback.MusicService$onCreate$9$1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                switch (b8) {
                                    case 0:
                                        SavedEQProfile savedEQProfile = (SavedEQProfile) obj2;
                                        MusicService musicService42 = musicService10;
                                        EqualizerService equalizerService = musicService42.equalizerService;
                                        if (savedEQProfile != null) {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            if (!(equalizerService.m1068applyProfileIoAF18A(savedEQProfile) instanceof Result.Failure) && musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl2 = musicService42.player;
                                                exoPlayerImpl2.seekToCurrentItem(exoPlayerImpl2.getCurrentPosition());
                                            }
                                        } else {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            equalizerService.disable();
                                            if (musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl22 = musicService42.player;
                                                exoPlayerImpl22.seekToCurrentItem(exoPlayerImpl22.getCurrentPosition());
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    case 1:
                                        Boolean bool = (Boolean) obj2;
                                        boolean zBooleanValue = bool.booleanValue();
                                        MusicService musicService52 = musicService10;
                                        StateFlowImpl stateFlowImpl = musicService52.isNetworkConnected;
                                        stateFlowImpl.getClass();
                                        stateFlowImpl.updateState(null, bool);
                                        if (zBooleanValue && ((Boolean) musicService52.waitingForNetworkConnection.getValue()).booleanValue()) {
                                            musicService52.triggerRetry();
                                        }
                                        if (zBooleanValue && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService52.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 2:
                                        DiscordRpcManager.Status status = (DiscordRpcManager.Status) obj2;
                                        ConnectionPool connectionPool2 = Timber.Forest;
                                        connectionPool2.tag("DiscordSvc");
                                        ConnectionPool.i(status, Boolean.valueOf(musicService10.discordRpcEnabled), Boolean.valueOf(musicService10.player.isPlaying()));
                                        if (status == DiscordRpcManager.Status.Connected && musicService10.discordRpcEnabled) {
                                            connectionPool2.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService10.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 3:
                                        ((Number) obj2).intValue();
                                        if (musicService10.discordRpcEnabled && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService10.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 4:
                                        musicService10.cachedPersistentQueue = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 5:
                                        musicService10.cachedAutoplay = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 6:
                                        musicService10.cachedDisableLoadMoreWhenRepeatAll = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 7:
                                        musicService10.cachedHideExplicit = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 8:
                                        musicService10.cachedHideVideoSongs = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 9:
                                        musicService10.cachedShufflePlaylistFirst = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    default:
                                        musicService10.cachedAutoLoadMore = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                }
                            }
                        };
                        this.label = true;
                        if (flowDistinctUntilChanged2.collect(flowCollector5, this) == coroutineSingletons9) {
                            return coroutineSingletons9;
                        }
                    } else {
                        if (!z17) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    final MusicService musicService11 = this.this$0;
                    CoroutineSingletons coroutineSingletons10 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z18 = this.label;
                    if (!z18) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowDistinctUntilChanged3 = StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(musicService11).getData(), (byte) 17));
                        final byte b9 = 6;
                        FlowCollector flowCollector6 = new FlowCollector() { // from class: com.metrolist.music.playback.MusicService$onCreate$9$1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                switch (b9) {
                                    case 0:
                                        SavedEQProfile savedEQProfile = (SavedEQProfile) obj2;
                                        MusicService musicService42 = musicService11;
                                        EqualizerService equalizerService = musicService42.equalizerService;
                                        if (savedEQProfile != null) {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            if (!(equalizerService.m1068applyProfileIoAF18A(savedEQProfile) instanceof Result.Failure) && musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl2 = musicService42.player;
                                                exoPlayerImpl2.seekToCurrentItem(exoPlayerImpl2.getCurrentPosition());
                                            }
                                        } else {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            equalizerService.disable();
                                            if (musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl22 = musicService42.player;
                                                exoPlayerImpl22.seekToCurrentItem(exoPlayerImpl22.getCurrentPosition());
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    case 1:
                                        Boolean bool = (Boolean) obj2;
                                        boolean zBooleanValue = bool.booleanValue();
                                        MusicService musicService52 = musicService11;
                                        StateFlowImpl stateFlowImpl = musicService52.isNetworkConnected;
                                        stateFlowImpl.getClass();
                                        stateFlowImpl.updateState(null, bool);
                                        if (zBooleanValue && ((Boolean) musicService52.waitingForNetworkConnection.getValue()).booleanValue()) {
                                            musicService52.triggerRetry();
                                        }
                                        if (zBooleanValue && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService52.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 2:
                                        DiscordRpcManager.Status status = (DiscordRpcManager.Status) obj2;
                                        ConnectionPool connectionPool2 = Timber.Forest;
                                        connectionPool2.tag("DiscordSvc");
                                        ConnectionPool.i(status, Boolean.valueOf(musicService11.discordRpcEnabled), Boolean.valueOf(musicService11.player.isPlaying()));
                                        if (status == DiscordRpcManager.Status.Connected && musicService11.discordRpcEnabled) {
                                            connectionPool2.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService11.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 3:
                                        ((Number) obj2).intValue();
                                        if (musicService11.discordRpcEnabled && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService11.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 4:
                                        musicService11.cachedPersistentQueue = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 5:
                                        musicService11.cachedAutoplay = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 6:
                                        musicService11.cachedDisableLoadMoreWhenRepeatAll = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 7:
                                        musicService11.cachedHideExplicit = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 8:
                                        musicService11.cachedHideVideoSongs = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 9:
                                        musicService11.cachedShufflePlaylistFirst = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    default:
                                        musicService11.cachedAutoLoadMore = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                }
                            }
                        };
                        this.label = true;
                        if (flowDistinctUntilChanged3.collect(flowCollector6, this) == coroutineSingletons10) {
                            return coroutineSingletons10;
                        }
                    } else {
                        if (!z18) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 13:
                    final MusicService musicService12 = this.this$0;
                    CoroutineSingletons coroutineSingletons11 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z19 = this.label;
                    if (!z19) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowDistinctUntilChanged4 = StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(musicService12).getData(), b2));
                        final byte b10 = 7;
                        FlowCollector flowCollector7 = new FlowCollector() { // from class: com.metrolist.music.playback.MusicService$onCreate$9$1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                switch (b10) {
                                    case 0:
                                        SavedEQProfile savedEQProfile = (SavedEQProfile) obj2;
                                        MusicService musicService42 = musicService12;
                                        EqualizerService equalizerService = musicService42.equalizerService;
                                        if (savedEQProfile != null) {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            if (!(equalizerService.m1068applyProfileIoAF18A(savedEQProfile) instanceof Result.Failure) && musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl2 = musicService42.player;
                                                exoPlayerImpl2.seekToCurrentItem(exoPlayerImpl2.getCurrentPosition());
                                            }
                                        } else {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            equalizerService.disable();
                                            if (musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl22 = musicService42.player;
                                                exoPlayerImpl22.seekToCurrentItem(exoPlayerImpl22.getCurrentPosition());
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    case 1:
                                        Boolean bool = (Boolean) obj2;
                                        boolean zBooleanValue = bool.booleanValue();
                                        MusicService musicService52 = musicService12;
                                        StateFlowImpl stateFlowImpl = musicService52.isNetworkConnected;
                                        stateFlowImpl.getClass();
                                        stateFlowImpl.updateState(null, bool);
                                        if (zBooleanValue && ((Boolean) musicService52.waitingForNetworkConnection.getValue()).booleanValue()) {
                                            musicService52.triggerRetry();
                                        }
                                        if (zBooleanValue && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService52.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 2:
                                        DiscordRpcManager.Status status = (DiscordRpcManager.Status) obj2;
                                        ConnectionPool connectionPool2 = Timber.Forest;
                                        connectionPool2.tag("DiscordSvc");
                                        ConnectionPool.i(status, Boolean.valueOf(musicService12.discordRpcEnabled), Boolean.valueOf(musicService12.player.isPlaying()));
                                        if (status == DiscordRpcManager.Status.Connected && musicService12.discordRpcEnabled) {
                                            connectionPool2.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService12.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 3:
                                        ((Number) obj2).intValue();
                                        if (musicService12.discordRpcEnabled && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService12.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 4:
                                        musicService12.cachedPersistentQueue = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 5:
                                        musicService12.cachedAutoplay = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 6:
                                        musicService12.cachedDisableLoadMoreWhenRepeatAll = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 7:
                                        musicService12.cachedHideExplicit = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 8:
                                        musicService12.cachedHideVideoSongs = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 9:
                                        musicService12.cachedShufflePlaylistFirst = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    default:
                                        musicService12.cachedAutoLoadMore = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                }
                            }
                        };
                        this.label = true;
                        if (flowDistinctUntilChanged4.collect(flowCollector7, this) == coroutineSingletons11) {
                            return coroutineSingletons11;
                        }
                    } else {
                        if (!z19) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 14:
                    final MusicService musicService13 = this.this$0;
                    CoroutineSingletons coroutineSingletons12 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z20 = this.label;
                    if (!z20) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowDistinctUntilChanged5 = StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(musicService13).getData(), (byte) 19));
                        FlowCollector flowCollector8 = new FlowCollector() { // from class: com.metrolist.music.playback.MusicService$onCreate$9$1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                switch (b) {
                                    case 0:
                                        SavedEQProfile savedEQProfile = (SavedEQProfile) obj2;
                                        MusicService musicService42 = musicService13;
                                        EqualizerService equalizerService = musicService42.equalizerService;
                                        if (savedEQProfile != null) {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            if (!(equalizerService.m1068applyProfileIoAF18A(savedEQProfile) instanceof Result.Failure) && musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl2 = musicService42.player;
                                                exoPlayerImpl2.seekToCurrentItem(exoPlayerImpl2.getCurrentPosition());
                                            }
                                        } else {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            equalizerService.disable();
                                            if (musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl22 = musicService42.player;
                                                exoPlayerImpl22.seekToCurrentItem(exoPlayerImpl22.getCurrentPosition());
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    case 1:
                                        Boolean bool = (Boolean) obj2;
                                        boolean zBooleanValue = bool.booleanValue();
                                        MusicService musicService52 = musicService13;
                                        StateFlowImpl stateFlowImpl = musicService52.isNetworkConnected;
                                        stateFlowImpl.getClass();
                                        stateFlowImpl.updateState(null, bool);
                                        if (zBooleanValue && ((Boolean) musicService52.waitingForNetworkConnection.getValue()).booleanValue()) {
                                            musicService52.triggerRetry();
                                        }
                                        if (zBooleanValue && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService52.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 2:
                                        DiscordRpcManager.Status status = (DiscordRpcManager.Status) obj2;
                                        ConnectionPool connectionPool2 = Timber.Forest;
                                        connectionPool2.tag("DiscordSvc");
                                        ConnectionPool.i(status, Boolean.valueOf(musicService13.discordRpcEnabled), Boolean.valueOf(musicService13.player.isPlaying()));
                                        if (status == DiscordRpcManager.Status.Connected && musicService13.discordRpcEnabled) {
                                            connectionPool2.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService13.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 3:
                                        ((Number) obj2).intValue();
                                        if (musicService13.discordRpcEnabled && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService13.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 4:
                                        musicService13.cachedPersistentQueue = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 5:
                                        musicService13.cachedAutoplay = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 6:
                                        musicService13.cachedDisableLoadMoreWhenRepeatAll = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 7:
                                        musicService13.cachedHideExplicit = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 8:
                                        musicService13.cachedHideVideoSongs = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 9:
                                        musicService13.cachedShufflePlaylistFirst = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    default:
                                        musicService13.cachedAutoLoadMore = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                }
                            }
                        };
                        this.label = true;
                        if (flowDistinctUntilChanged5.collect(flowCollector8, this) == coroutineSingletons12) {
                            return coroutineSingletons12;
                        }
                    } else {
                        if (!z20) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 15:
                    final MusicService musicService14 = this.this$0;
                    CoroutineSingletons coroutineSingletons13 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z21 = this.label;
                    if (!z21) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowDistinctUntilChanged6 = StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(musicService14).getData(), (byte) 20));
                        final byte b11 = 9;
                        FlowCollector flowCollector9 = new FlowCollector() { // from class: com.metrolist.music.playback.MusicService$onCreate$9$1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                switch (b11) {
                                    case 0:
                                        SavedEQProfile savedEQProfile = (SavedEQProfile) obj2;
                                        MusicService musicService42 = musicService14;
                                        EqualizerService equalizerService = musicService42.equalizerService;
                                        if (savedEQProfile != null) {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            if (!(equalizerService.m1068applyProfileIoAF18A(savedEQProfile) instanceof Result.Failure) && musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl2 = musicService42.player;
                                                exoPlayerImpl2.seekToCurrentItem(exoPlayerImpl2.getCurrentPosition());
                                            }
                                        } else {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            equalizerService.disable();
                                            if (musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl22 = musicService42.player;
                                                exoPlayerImpl22.seekToCurrentItem(exoPlayerImpl22.getCurrentPosition());
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    case 1:
                                        Boolean bool = (Boolean) obj2;
                                        boolean zBooleanValue = bool.booleanValue();
                                        MusicService musicService52 = musicService14;
                                        StateFlowImpl stateFlowImpl = musicService52.isNetworkConnected;
                                        stateFlowImpl.getClass();
                                        stateFlowImpl.updateState(null, bool);
                                        if (zBooleanValue && ((Boolean) musicService52.waitingForNetworkConnection.getValue()).booleanValue()) {
                                            musicService52.triggerRetry();
                                        }
                                        if (zBooleanValue && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService52.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 2:
                                        DiscordRpcManager.Status status = (DiscordRpcManager.Status) obj2;
                                        ConnectionPool connectionPool2 = Timber.Forest;
                                        connectionPool2.tag("DiscordSvc");
                                        ConnectionPool.i(status, Boolean.valueOf(musicService14.discordRpcEnabled), Boolean.valueOf(musicService14.player.isPlaying()));
                                        if (status == DiscordRpcManager.Status.Connected && musicService14.discordRpcEnabled) {
                                            connectionPool2.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService14.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 3:
                                        ((Number) obj2).intValue();
                                        if (musicService14.discordRpcEnabled && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService14.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 4:
                                        musicService14.cachedPersistentQueue = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 5:
                                        musicService14.cachedAutoplay = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 6:
                                        musicService14.cachedDisableLoadMoreWhenRepeatAll = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 7:
                                        musicService14.cachedHideExplicit = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 8:
                                        musicService14.cachedHideVideoSongs = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 9:
                                        musicService14.cachedShufflePlaylistFirst = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    default:
                                        musicService14.cachedAutoLoadMore = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                }
                            }
                        };
                        this.label = true;
                        if (flowDistinctUntilChanged6.collect(flowCollector9, this) == coroutineSingletons13) {
                            return coroutineSingletons13;
                        }
                    } else {
                        if (!z21) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 16:
                    final MusicService musicService15 = this.this$0;
                    CoroutineSingletons coroutineSingletons14 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z22 = this.label;
                    if (!z22) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowDistinctUntilChanged7 = StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(musicService15).getData(), (byte) 21));
                        final byte b12 = 10;
                        FlowCollector flowCollector10 = new FlowCollector() { // from class: com.metrolist.music.playback.MusicService$onCreate$9$1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                switch (b12) {
                                    case 0:
                                        SavedEQProfile savedEQProfile = (SavedEQProfile) obj2;
                                        MusicService musicService42 = musicService15;
                                        EqualizerService equalizerService = musicService42.equalizerService;
                                        if (savedEQProfile != null) {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            if (!(equalizerService.m1068applyProfileIoAF18A(savedEQProfile) instanceof Result.Failure) && musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl2 = musicService42.player;
                                                exoPlayerImpl2.seekToCurrentItem(exoPlayerImpl2.getCurrentPosition());
                                            }
                                        } else {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            equalizerService.disable();
                                            if (musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl22 = musicService42.player;
                                                exoPlayerImpl22.seekToCurrentItem(exoPlayerImpl22.getCurrentPosition());
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    case 1:
                                        Boolean bool = (Boolean) obj2;
                                        boolean zBooleanValue = bool.booleanValue();
                                        MusicService musicService52 = musicService15;
                                        StateFlowImpl stateFlowImpl = musicService52.isNetworkConnected;
                                        stateFlowImpl.getClass();
                                        stateFlowImpl.updateState(null, bool);
                                        if (zBooleanValue && ((Boolean) musicService52.waitingForNetworkConnection.getValue()).booleanValue()) {
                                            musicService52.triggerRetry();
                                        }
                                        if (zBooleanValue && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService52.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 2:
                                        DiscordRpcManager.Status status = (DiscordRpcManager.Status) obj2;
                                        ConnectionPool connectionPool2 = Timber.Forest;
                                        connectionPool2.tag("DiscordSvc");
                                        ConnectionPool.i(status, Boolean.valueOf(musicService15.discordRpcEnabled), Boolean.valueOf(musicService15.player.isPlaying()));
                                        if (status == DiscordRpcManager.Status.Connected && musicService15.discordRpcEnabled) {
                                            connectionPool2.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService15.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 3:
                                        ((Number) obj2).intValue();
                                        if (musicService15.discordRpcEnabled && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService15.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 4:
                                        musicService15.cachedPersistentQueue = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 5:
                                        musicService15.cachedAutoplay = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 6:
                                        musicService15.cachedDisableLoadMoreWhenRepeatAll = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 7:
                                        musicService15.cachedHideExplicit = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 8:
                                        musicService15.cachedHideVideoSongs = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 9:
                                        musicService15.cachedShufflePlaylistFirst = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    default:
                                        musicService15.cachedAutoLoadMore = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                }
                            }
                        };
                        this.label = true;
                        if (flowDistinctUntilChanged7.collect(flowCollector10, this) == coroutineSingletons14) {
                            return coroutineSingletons14;
                        }
                    } else {
                        if (!z22) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 17:
                    CoroutineSingletons coroutineSingletons15 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z23 = this.label;
                    if (!z23) {
                        ResultKt.throwOnFailure(obj);
                        final MusicService musicService16 = this.this$0;
                        EQProfileRepository eQProfileRepository = musicService16.eqProfileRepository;
                        if (eQProfileRepository == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("eqProfileRepository");
                            throw null;
                        }
                        ReadonlyStateFlow readonlyStateFlow2 = eQProfileRepository.activeProfile;
                        FlowCollector flowCollector11 = new FlowCollector() { // from class: com.metrolist.music.playback.MusicService$onCreate$9$1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                switch (b5) {
                                    case 0:
                                        SavedEQProfile savedEQProfile = (SavedEQProfile) obj2;
                                        MusicService musicService42 = musicService16;
                                        EqualizerService equalizerService = musicService42.equalizerService;
                                        if (savedEQProfile != null) {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            if (!(equalizerService.m1068applyProfileIoAF18A(savedEQProfile) instanceof Result.Failure) && musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl2 = musicService42.player;
                                                exoPlayerImpl2.seekToCurrentItem(exoPlayerImpl2.getCurrentPosition());
                                            }
                                        } else {
                                            if (equalizerService == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                                                throw null;
                                            }
                                            equalizerService.disable();
                                            if (musicService42.player.getPlaybackState() == 3 && musicService42.player.isPlaying()) {
                                                ExoPlayerImpl exoPlayerImpl22 = musicService42.player;
                                                exoPlayerImpl22.seekToCurrentItem(exoPlayerImpl22.getCurrentPosition());
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    case 1:
                                        Boolean bool = (Boolean) obj2;
                                        boolean zBooleanValue = bool.booleanValue();
                                        MusicService musicService52 = musicService16;
                                        StateFlowImpl stateFlowImpl = musicService52.isNetworkConnected;
                                        stateFlowImpl.getClass();
                                        stateFlowImpl.updateState(null, bool);
                                        if (zBooleanValue && ((Boolean) musicService52.waitingForNetworkConnection.getValue()).booleanValue()) {
                                            musicService52.triggerRetry();
                                        }
                                        if (zBooleanValue && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService52.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 2:
                                        DiscordRpcManager.Status status = (DiscordRpcManager.Status) obj2;
                                        ConnectionPool connectionPool2 = Timber.Forest;
                                        connectionPool2.tag("DiscordSvc");
                                        ConnectionPool.i(status, Boolean.valueOf(musicService16.discordRpcEnabled), Boolean.valueOf(musicService16.player.isPlaying()));
                                        if (status == DiscordRpcManager.Status.Connected && musicService16.discordRpcEnabled) {
                                            connectionPool2.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService16.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 3:
                                        ((Number) obj2).intValue();
                                        if (musicService16.discordRpcEnabled && DiscordRpcManager.INSTANCE.isReady()) {
                                            Timber.Forest.tag("DiscordSvc");
                                            ConnectionPool.i(new Object[0]);
                                            musicService16.syncDiscordState();
                                        }
                                        return Unit.INSTANCE;
                                    case 4:
                                        musicService16.cachedPersistentQueue = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 5:
                                        musicService16.cachedAutoplay = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 6:
                                        musicService16.cachedDisableLoadMoreWhenRepeatAll = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 7:
                                        musicService16.cachedHideExplicit = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 8:
                                        musicService16.cachedHideVideoSongs = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    case 9:
                                        musicService16.cachedShufflePlaylistFirst = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                    default:
                                        musicService16.cachedAutoLoadMore = ((Boolean) obj2).booleanValue();
                                        return Unit.INSTANCE;
                                }
                            }
                        };
                        this.label = true;
                        if (readonlyStateFlow2.$$delegate_0.collect(flowCollector11, this) == coroutineSingletons15) {
                            return coroutineSingletons15;
                        }
                    } else {
                        if (!z23) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2();
                    return null;
                case 18:
                    CoroutineSingletons coroutineSingletons16 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z24 = this.label;
                    if (!z24) {
                        ResultKt.throwOnFailure(obj);
                        Queue queue = this.this$0.currentQueue;
                        this.label = true;
                        objNextPage = queue.nextPage(this);
                        if (objNextPage == coroutineSingletons16) {
                            return coroutineSingletons16;
                        }
                    } else {
                        if (!z24) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        objNextPage = obj;
                    }
                    return QueueKt.filterVideoSongs(QueueKt.filterExplicit((List) objNextPage, this.this$0.cachedHideExplicit), this.this$0.cachedHideVideoSongs);
                case 19:
                    CoroutineSingletons coroutineSingletons17 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z25 = this.label;
                    if (!z25) {
                        ResultKt.throwOnFailure(obj);
                        DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(b2, this.this$0, z4 ? 1 : 0);
                        this.label = true;
                        objWithContext = AwaitKt.withContext(defaultIoScheduler, anonymousClass2, this);
                        if (objWithContext == coroutineSingletons17) {
                            return coroutineSingletons17;
                        }
                    } else {
                        if (!z25) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        objWithContext = obj;
                    }
                    List list2 = (List) objWithContext;
                    if (this.this$0.player.getPlaybackState() != 1 && !list2.isEmpty()) {
                        this.this$0.player.addMediaItems(list2);
                        ExoPlayerImpl exoPlayerImpl2 = this.this$0.player;
                        exoPlayerImpl2.verifyApplicationThread();
                        if (exoPlayerImpl2.shuffleModeEnabled) {
                            MusicService musicService17 = this.this$0;
                            musicService17.applyShuffleOrder(musicService17.player.getCurrentMediaItemIndex(), this.this$0.cachedShufflePlaylistFirst, this.this$0.player.getMediaItemCount());
                        }
                    }
                    return Unit.INSTANCE;
                case 20:
                    MusicService musicService18 = this.this$0;
                    CoroutineSingletons coroutineSingletons18 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z26 = this.label;
                    if (!z26) {
                        ResultKt.throwOnFailure(obj);
                        this.label = true;
                        if (AwaitKt.delay(1000L, this) == coroutineSingletons18) {
                            return coroutineSingletons18;
                        }
                    } else {
                        if (!z26) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (musicService18.player.getPlayWhenReady() && musicService18.player.getPlaybackState() == 3) {
                        musicService18.syncDiscordState();
                    }
                    return Unit.INSTANCE;
                case 21:
                    MusicService musicService19 = this.this$0;
                    CoroutineSingletons coroutineSingletons19 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z27 = this.label;
                    if (!z27) {
                        ResultKt.throwOnFailure(obj);
                        pair = musicService19.pendingWidgetUpdate;
                        if (pair == null) {
                        }
                    } else {
                        if (!z27) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        try {
                            ResultKt.throwOnFailure(obj);
                            coroutineSingletons = coroutineSingletons19;
                            musicService = musicService19;
                            pair2 = null;
                            musicService19 = musicService;
                            coroutineSingletons19 = coroutineSingletons;
                            pair3 = pair2;
                            b4 = 2;
                            pair = musicService19.pendingWidgetUpdate;
                        } catch (Exception unused) {
                            musicService = musicService19;
                            musicService.widgetUpdateInFlight = false;
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            musicService = musicService19;
                            musicService.widgetUpdateInFlight = false;
                            throw th;
                        }
                        if (pair == null) {
                            musicService19.widgetUpdateInFlight = false;
                            return Unit.INSTANCE;
                        }
                        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
                        Boolean bool = (Boolean) pair.second;
                        musicService19.pendingWidgetUpdate = pair3;
                        Song song = (Song) musicService19.currentSong.$$delegate_0.getValue();
                        ?? r5 = song != null ? song.song : pair3;
                        if (r5 == null || (string = r5.title) == null) {
                            string = musicService19.getString(R.string.no_song_playing);
                            string.getClass();
                        }
                        if (song == null || (list = song.artists) == null || (string2 = UtilsKt.joinToArtistString(list, UtilsKt.getArtistSeparator(musicService19), new AlbumMenuKt$$ExternalSyntheticLambda13(b4))) == null) {
                            string2 = musicService19.getString(R.string.tap_to_open);
                            string2.getClass();
                        }
                        boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
                        CoroutineSingletons coroutineSingletons20 = coroutineSingletons19;
                        ?? r0 = musicService19.widgetManager;
                        if (r0 == null) {
                            musicService = musicService19;
                            ?? r13 = pair3;
                            Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
                            throw r13;
                        }
                        try {
                            Object obj2 = r5 != null ? r5.thumbnailUrl : pair3;
                            long duration = musicService19.player.getDuration() != -9223372036854775807L ? musicService19.player.getDuration() : 0L;
                            long currentPosition = musicService19.player.getCurrentPosition();
                            this.label = true;
                            if (r0.updateWidgets(string, string2, obj2, zBooleanValue, zAreEqual, duration, currentPosition, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            musicService19 = musicService;
                            coroutineSingletons19 = coroutineSingletons;
                            pair3 = pair2;
                            b4 = 2;
                            pair = musicService19.pendingWidgetUpdate;
                            if (pair == null) {
                            }
                        } catch (Exception unused2) {
                            musicService.widgetUpdateInFlight = false;
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            th = th2;
                            musicService.widgetUpdateInFlight = false;
                            throw th;
                        }
                        musicService = musicService19;
                        pair2 = pair3;
                        coroutineSingletons = coroutineSingletons20;
                    }
                    break;
                default:
                    MusicService musicService20 = this.this$0;
                    CoroutineSingletons coroutineSingletons21 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z28 = this.label;
                    if (!z28) {
                        ResultKt.throwOnFailure(obj);
                        long jMin = Math.min((1 << musicService20.retryCount) * 3000, 30000L);
                        Timber.Forest.tag("MusicService");
                        ConnectionPool.d(new Object[0]);
                        this.label = true;
                        if (AwaitKt.delay(jMin, this) == coroutineSingletons21) {
                            return coroutineSingletons21;
                        }
                    } else {
                        if (!z28) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (((Boolean) musicService20.isNetworkConnected.getValue()).booleanValue() && ((Boolean) musicService20.waitingForNetworkConnection.getValue()).booleanValue()) {
                        musicService20.retryCount++;
                        musicService20.triggerRetry();
                    }
                    return Unit.INSTANCE;
            }
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$onCreate$21, reason: invalid class name */
    public final class AnonymousClass21 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId;
        public /* synthetic */ Object L$0;
        public final /* synthetic */ MusicService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass21(byte b, MusicService musicService, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = musicService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            MusicService musicService = this.this$0;
            switch (b) {
                case 0:
                    AnonymousClass21 anonymousClass21 = new AnonymousClass21((byte) 0, musicService, continuation);
                    anonymousClass21.L$0 = obj;
                    return anonymousClass21;
                case 1:
                    AnonymousClass21 anonymousClass212 = new AnonymousClass21((byte) 1, musicService, continuation);
                    anonymousClass212.L$0 = obj;
                    return anonymousClass212;
                case 2:
                    AnonymousClass21 anonymousClass213 = new AnonymousClass21((byte) 2, musicService, continuation);
                    anonymousClass213.L$0 = obj;
                    return anonymousClass213;
                case 3:
                    AnonymousClass21 anonymousClass214 = new AnonymousClass21((byte) 3, musicService, continuation);
                    anonymousClass214.L$0 = obj;
                    return anonymousClass214;
                default:
                    AnonymousClass21 anonymousClass215 = new AnonymousClass21((byte) 4, musicService, continuation);
                    anonymousClass215.L$0 = obj;
                    return anonymousClass215;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
                case 0:
                    ((AnonymousClass21) create((Pair) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 1:
                    ((AnonymousClass21) create((Triple) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 2:
                    ((AnonymousClass21) create((String) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 3:
                    ((AnonymousClass21) create((Triple) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                default:
                    ((AnonymousClass21) create((Triple) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
            }
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StandaloneCoroutine standaloneCoroutine;
            switch (this.$r8$classId) {
                case 0:
                    Pair pair = (Pair) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) pair.second).booleanValue();
                    this.this$0.player.setSkipSilenceEnabled(zBooleanValue);
                    ExoPlayerImpl exoPlayerImpl = this.this$0.secondaryPlayer;
                    if (exoPlayerImpl != null) {
                        exoPlayerImpl.setSkipSilenceEnabled(zBooleanValue);
                    }
                    boolean z = zBooleanValue && zBooleanValue2;
                    StateFlowImpl stateFlowImpl = this.this$0.instantSilenceSkipEnabled;
                    Boolean boolValueOf = Boolean.valueOf(z);
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, boolValueOf);
                    Collection<SilenceDetectorAudioProcessor> collectionValues = this.this$0.playerSilenceProcessors.values();
                    collectionValues.getClass();
                    for (SilenceDetectorAudioProcessor silenceDetectorAudioProcessor : collectionValues) {
                        silenceDetectorAudioProcessor.instantModeEnabled = z;
                        if (!z) {
                            silenceDetectorAudioProcessor.clearSilenceState();
                        }
                    }
                    if (!z && (standaloneCoroutine = this.this$0.silenceSkipJob) != null) {
                        standaloneCoroutine.cancel(null);
                    }
                    break;
                case 1:
                    Triple triple = (Triple) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    boolean zBooleanValue3 = ((Boolean) triple.second).booleanValue();
                    LoudnessLevel loudnessLevel = (LoudnessLevel) triple.third;
                    this.this$0.normalizationEnabledCached = zBooleanValue3;
                    this.this$0.loudnessLevelCached = loudnessLevel;
                    this.this$0.setupAudioNormalization();
                    break;
                case 2:
                    Unit unit = Unit.INSTANCE;
                    String str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    ConnectionPool connectionPool = Timber.Forest;
                    connectionPool.tag("DiscordSvc");
                    Boolean boolValueOf2 = Boolean.valueOf(str != null);
                    DiscordRpcManager discordRpcManager = DiscordRpcManager.INSTANCE;
                    ConnectionPool.i(boolValueOf2, Boolean.valueOf(discordRpcManager.isInitialized()), Boolean.valueOf(discordRpcManager.isAuthorized()), Boolean.valueOf(this.this$0.discordRpcEnabled));
                    if (str == null) {
                        if (discordRpcManager.isReady()) {
                            connectionPool.tag("DiscordSvc");
                            ConnectionPool.i(new Object[0]);
                            discordRpcManager.disconnect();
                            break;
                        }
                    } else if (this.this$0.discordRpcEnabled) {
                        if (!discordRpcManager.isInitialized()) {
                            connectionPool.tag("DiscordSvc");
                            ConnectionPool.i(new Object[0]);
                            discordRpcManager.init(this.this$0);
                        }
                        if (discordRpcManager.isAuthorized()) {
                            connectionPool.tag("DiscordSvc");
                            ConnectionPool.i(new Object[0]);
                            break;
                        } else {
                            connectionPool.tag("DiscordSvc");
                            ConnectionPool.i(new Object[0]);
                            discordRpcManager.reconnectWithToken(str);
                            break;
                        }
                    } else {
                        connectionPool.tag("DiscordSvc");
                        ConnectionPool.i(new Object[0]);
                        break;
                    }
                    break;
                case 3:
                    Triple triple2 = (Triple) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    float fFloatValue = ((Number) triple2.first).floatValue();
                    int iIntValue = ((Number) triple2.second).intValue();
                    int iIntValue2 = ((Number) triple2.third).intValue();
                    ScrobbleManager scrobbleManager = this.this$0.scrobbleManager;
                    if (scrobbleManager != null) {
                        scrobbleManager.scrobbleDelayPercent = fFloatValue;
                        scrobbleManager.minSongDuration = iIntValue;
                        scrobbleManager.scrobbleDelaySeconds = iIntValue2;
                    }
                    break;
                default:
                    Triple triple3 = (Triple) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    boolean zBooleanValue4 = ((Boolean) triple3.first).booleanValue();
                    float fFloatValue2 = ((Number) triple3.second).floatValue();
                    boolean zBooleanValue5 = ((Boolean) triple3.third).booleanValue();
                    MusicService musicService = this.this$0;
                    musicService.crossfadeEnabled = zBooleanValue4;
                    musicService.crossfadeDuration = fFloatValue2 * 1000.0f;
                    musicService.crossfadeGapless = zBooleanValue5;
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$onCreate$24, reason: invalid class name */
    public final class AnonymousClass24 extends SuspendLambda implements Function4 {
        public final /* synthetic */ byte $r8$classId;
        public /* synthetic */ Object L$0;
        public /* synthetic */ Enum L$1;
        public /* synthetic */ boolean Z$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass24(int i, Continuation continuation, byte b) {
            super(i, continuation);
            this.$r8$classId = b;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            int i = 4;
            switch (b) {
                case 0:
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    AnonymousClass24 anonymousClass24 = new AnonymousClass24(i, (Continuation) obj4, (byte) 0);
                    anonymousClass24.L$0 = (FormatEntity) obj;
                    anonymousClass24.Z$0 = zBooleanValue;
                    anonymousClass24.L$1 = (LoudnessLevel) obj3;
                    return anonymousClass24.invokeSuspend(unit);
                default:
                    boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                    AnonymousClass24 anonymousClass242 = new AnonymousClass24(i, (Continuation) obj4, (byte) 1);
                    anonymousClass242.L$0 = (String) obj;
                    anonymousClass242.L$1 = (LocalFilter) obj2;
                    anonymousClass242.Z$0 = zBooleanValue2;
                    return anonymousClass242.invokeSuspend(unit);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    FormatEntity formatEntity = (FormatEntity) this.L$0;
                    boolean z = this.Z$0;
                    LoudnessLevel loudnessLevel = (LoudnessLevel) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    return new Triple(formatEntity, Boolean.valueOf(z), loudnessLevel);
                default:
                    String str = (String) this.L$0;
                    LocalFilter localFilter = (LocalFilter) this.L$1;
                    boolean z2 = this.Z$0;
                    ResultKt.throwOnFailure(obj);
                    return new Triple(str, localFilter, Boolean.valueOf(z2));
            }
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$onCreate$28, reason: invalid class name */
    public final class AnonymousClass28 extends SuspendLambda implements Function3 {
        public /* synthetic */ boolean Z$0;
        public /* synthetic */ boolean Z$1;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass28 anonymousClass28 = new AnonymousClass28(3, (Continuation) obj3);
            anonymousClass28.Z$0 = zBooleanValue;
            anonymousClass28.Z$1 = zBooleanValue2;
            return anonymousClass28.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            ResultKt.throwOnFailure(obj);
            if (z2) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$onCreate$37, reason: invalid class name */
    public final class AnonymousClass37 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId;
        public /* synthetic */ Object L$0;
        public boolean label;
        public final /* synthetic */ MusicService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass37(byte b, MusicService musicService, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = musicService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            MusicService musicService = this.this$0;
            switch (b) {
                case 0:
                    AnonymousClass37 anonymousClass37 = new AnonymousClass37((byte) 0, musicService, continuation);
                    anonymousClass37.L$0 = obj;
                    return anonymousClass37;
                case 1:
                    AnonymousClass37 anonymousClass372 = new AnonymousClass37((byte) 1, musicService, continuation);
                    anonymousClass372.L$0 = obj;
                    return anonymousClass372;
                case 2:
                    AnonymousClass37 anonymousClass373 = new AnonymousClass37((byte) 2, musicService, continuation);
                    anonymousClass373.L$0 = obj;
                    return anonymousClass373;
                default:
                    AnonymousClass37 anonymousClass374 = new AnonymousClass37((byte) 3, musicService, continuation);
                    anonymousClass374.L$0 = obj;
                    return anonymousClass374;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
            }
            return ((AnonymousClass37) create(coroutineScope, continuation)).invokeSuspend(unit);
        }

        /* JADX WARN: Removed duplicated region for block: B:105:0x0245  */
        /* JADX WARN: Removed duplicated region for block: B:109:0x0268  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x013d  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0148  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0170  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x018d  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x019c  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x01a1  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x01d8  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x01fd  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x021a  */
        /* JADX WARN: Removed duplicated region for block: B:95:0x0220  */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v2, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r6v3 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x024f -> B:108:0x0253). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003b -> B:15:0x0040). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0183 -> B:63:0x0187). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x0210 -> B:92:0x0214). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            MusicService musicService;
            MetrolistWidgetManager metrolistWidgetManager;
            double d;
            int iCoerceIn;
            ?? r6 = 1;
            switch (this.$r8$classId) {
                case 0:
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z = this.label;
                    if (!z) {
                        ResultKt.throwOnFailure(obj);
                        if (AwaitKt.isActive(coroutineScope)) {
                        }
                    } else {
                        if (!z) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        Timber.Forest.tag("DiscordSvc");
                        ConnectionPool.v(new Object[0]);
                        MusicService musicService2 = this.this$0;
                        boolean z2 = MusicService.isRunning;
                        musicService2.syncDiscordState();
                        if (AwaitKt.isActive(coroutineScope)) {
                            this.L$0 = coroutineScope;
                            this.label = true;
                            if (AwaitKt.delay(5000L, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            Timber.Forest.tag("DiscordSvc");
                            ConnectionPool.v(new Object[0]);
                            MusicService musicService22 = this.this$0;
                            boolean z22 = MusicService.isRunning;
                            musicService22.syncDiscordState();
                            if (AwaitKt.isActive(coroutineScope)) {
                                return Unit.INSTANCE;
                            }
                        }
                    }
                case 1:
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z3 = this.label;
                    if (!z3) {
                        ResultKt.throwOnFailure(obj);
                        if (AwaitKt.isActive(coroutineScope2)) {
                        }
                    } else {
                        if (!z3) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        if (this.this$0.cachedPersistentQueue) {
                            this.this$0.saveQueueToDisk();
                        }
                        if (AwaitKt.isActive(coroutineScope2)) {
                            Path.Companion companion = Duration.Companion;
                            long duration = InstantKt.toDuration(60, DurationUnit.SECONDS);
                            this.L$0 = coroutineScope2;
                            this.label = true;
                            if (AwaitKt.m1897delayVtjQ1oo(duration, this) == coroutineSingletons2) {
                                return coroutineSingletons2;
                            }
                            if (this.this$0.cachedPersistentQueue) {
                            }
                            if (AwaitKt.isActive(coroutineScope2)) {
                                return Unit.INSTANCE;
                            }
                        }
                    }
                case 2:
                    CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z4 = this.label;
                    if (!z4) {
                        ResultKt.throwOnFailure(obj);
                        if (AwaitKt.isActive(coroutineScope3)) {
                        }
                    } else {
                        if (!z4) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        if (this.this$0.cachedPersistentQueue) {
                            this.this$0.savePlayerStateToDisk();
                        }
                        MediaItem currentMediaItem = this.this$0.player.getCurrentMediaItem();
                        MediaMetadata metadata = currentMediaItem == null ? UuidKt.getMetadata(currentMediaItem) : null;
                        if (metadata != null && metadata.isEpisode && this.this$0.player.isPlaying() && this.this$0.player.getCurrentPosition() > 0) {
                            MusicService musicService3 = this.this$0;
                            musicService3.previousEpisodePosition = musicService3.player.getCurrentPosition();
                            MusicService musicService4 = this.this$0;
                            musicService4.saveEpisodePosition(musicService4.player.getCurrentPosition(), metadata.id);
                        }
                        if (AwaitKt.isActive(coroutineScope3)) {
                            Path.Companion companion2 = Duration.Companion;
                            long duration2 = InstantKt.toDuration(15, DurationUnit.SECONDS);
                            this.L$0 = coroutineScope3;
                            this.label = true;
                            if (AwaitKt.m1897delayVtjQ1oo(duration2, this) == coroutineSingletons3) {
                                return coroutineSingletons3;
                            }
                            if (this.this$0.cachedPersistentQueue) {
                            }
                            MediaItem currentMediaItem2 = this.this$0.player.getCurrentMediaItem();
                            if (currentMediaItem2 == null) {
                            }
                            if (metadata != null) {
                                MusicService musicService32 = this.this$0;
                                musicService32.previousEpisodePosition = musicService32.player.getCurrentPosition();
                                MusicService musicService42 = this.this$0;
                                musicService42.saveEpisodePosition(musicService42.player.getCurrentPosition(), metadata.id);
                            }
                            if (AwaitKt.isActive(coroutineScope3)) {
                                return Unit.INSTANCE;
                            }
                        }
                    }
                default:
                    MusicService musicService5 = this.this$0;
                    CoroutineScope coroutineScope4 = (CoroutineScope) this.L$0;
                    CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z5 = this.label;
                    if (!z5) {
                        ResultKt.throwOnFailure(obj);
                        if (AwaitKt.isActive(coroutineScope4)) {
                        }
                    } else {
                        if (!z5) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        if (musicService5.player.isPlaying()) {
                            MetrolistWidgetManager metrolistWidgetManager2 = musicService5.widgetManager;
                            if (metrolistWidgetManager2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
                                throw null;
                            }
                            long duration3 = musicService5.player.getDuration() != -9223372036854775807L ? musicService5.player.getDuration() : 0L;
                            long currentPosition = musicService5.player.getCurrentPosition();
                            Context context = metrolistWidgetManager2.context;
                            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
                            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) MusicWidgetReceiver.class));
                            appWidgetIds.getClass();
                            ArrayList arrayList = new ArrayList();
                            int length = appWidgetIds.length;
                            int i = 0;
                            while (i < length) {
                                int i2 = appWidgetIds[i];
                                MusicService musicService6 = musicService5;
                                if (appWidgetManager.getAppWidgetOptions(i2).getInt("appWidgetMinHeight") >= 100) {
                                    arrayList.add(Integer.valueOf(i2));
                                }
                                i++;
                                musicService5 = musicService6;
                            }
                            musicService = musicService5;
                            int[] intArray = CollectionsKt.toIntArray(arrayList);
                            if (intArray.length != 0) {
                                if (duration3 > 0) {
                                    d = 10000.0d;
                                    metrolistWidgetManager = metrolistWidgetManager2;
                                    iCoerceIn = UuidKt.coerceIn((int) ((currentPosition / duration3) * 10000.0d), 0, 10000);
                                } else {
                                    metrolistWidgetManager = metrolistWidgetManager2;
                                    d = 10000.0d;
                                    iCoerceIn = 0;
                                }
                                RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.widget_music_player);
                                remoteViews.setInt(R.id.widget_progress_fill, "setImageLevel", iCoerceIn);
                                appWidgetManager.partiallyUpdateAppWidget(intArray, remoteViews);
                            } else {
                                metrolistWidgetManager = metrolistWidgetManager2;
                                d = 10000.0d;
                            }
                            Context context2 = metrolistWidgetManager.playlistWidgetManager.context;
                            AppWidgetManager appWidgetManager2 = AppWidgetManager.getInstance(context2);
                            int[] appWidgetIds2 = appWidgetManager2.getAppWidgetIds(new ComponentName(context2, (Class<?>) PlaylistWidgetReceiver.class));
                            appWidgetIds2.getClass();
                            if (appWidgetIds2.length != 0) {
                                int iCoerceIn2 = duration3 > 0 ? UuidKt.coerceIn((int) ((currentPosition / duration3) * d), 0, 10000) : 0;
                                RemoteViews remoteViews2 = new RemoteViews(context2.getPackageName(), R.layout.widget_playlist);
                                remoteViews2.setInt(R.id.widget_playlist_progress_fill, "setImageLevel", iCoerceIn2);
                                appWidgetManager2.partiallyUpdateAppWidget(appWidgetIds2, remoteViews2);
                            }
                        } else {
                            musicService = musicService5;
                        }
                        musicService5 = musicService;
                        r6 = 1;
                        if (AwaitKt.isActive(coroutineScope4)) {
                            Path.Companion companion3 = Duration.Companion;
                            long duration4 = InstantKt.toDuration((int) r6, DurationUnit.SECONDS);
                            this.L$0 = coroutineScope4;
                            this.label = r6;
                            if (AwaitKt.m1897delayVtjQ1oo(duration4, this) == coroutineSingletons4) {
                                return coroutineSingletons4;
                            }
                            if (musicService5.player.isPlaying()) {
                            }
                            musicService5 = musicService;
                            r6 = 1;
                            if (AwaitKt.isActive(coroutineScope4)) {
                                return Unit.INSTANCE;
                            }
                        }
                    }
            }
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$onCreate$45, reason: invalid class name */
    public final class AnonymousClass45 extends SuspendLambda implements Function3 {
        public /* synthetic */ Triple L$0;
        public /* synthetic */ Listentogether.RoomState L$1;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass45 anonymousClass45 = new AnonymousClass45(3, (Continuation) obj3);
            anonymousClass45.L$0 = (Triple) obj;
            anonymousClass45.L$1 = (Listentogether.RoomState) obj2;
            return anonymousClass45.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Triple triple = this.L$0;
            Listentogether.RoomState roomState = this.L$1;
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = ((Boolean) triple.first).booleanValue();
            float fFloatValue = ((Number) triple.second).floatValue();
            Boolean bool = (Boolean) triple.third;
            bool.getClass();
            return new Triple(Boolean.valueOf(zBooleanValue && roomState == null), new Float(fFloatValue), bool);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$performInstantSilenceSkip$1, reason: invalid class name and case insensitive filesystem */
    public final class C01691 extends ContinuationImpl {
        public int I$0;
        public long J$0;
        public SilenceDetectorAudioProcessor L$0;
        public int label;
        public /* synthetic */ Object result;

        public C01691(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            MusicService musicService = MusicService.this;
            boolean z = MusicService.isRunning;
            return musicService.performInstantSilenceSkip(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$playQueue$2, reason: invalid class name and case insensitive filesystem */
    public final class C01712 extends SuspendLambda implements Function2 {
        public final /* synthetic */ boolean $playWhenReady;
        public final /* synthetic */ Queue $queue;
        public boolean label;
        public final /* synthetic */ MusicService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01712(MusicService musicService, Queue queue, Continuation continuation, boolean z) {
            super(2, continuation);
            this.$queue = queue;
            this.this$0 = musicService;
            this.$playWhenReady = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C01712(this.this$0, this.$queue, continuation, this.$playWhenReady);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C01712) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean z = this.label;
            Queue queue = this.$queue;
            MusicService musicService = this.this$0;
            if (!z) {
                ResultKt.throwOnFailure(obj);
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                MusicService$playQueue$2$initialStatus$1 musicService$playQueue$2$initialStatus$1 = new MusicService$playQueue$2$initialStatus$1(queue, musicService, null);
                this.label = true;
                obj = AwaitKt.withContext(defaultIoScheduler, musicService$playQueue$2$initialStatus$1, this);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (!z) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Queue.Status status = (Queue.Status) obj;
            MediaMetadata preloadItem = queue.getPreloadItem();
            Unit unit = Unit.INSTANCE;
            if (preloadItem == null || musicService.player.getPlaybackState() != 1) {
                if (status.getTitle() != null) {
                    musicService.queueTitle = status.getTitle();
                }
                if (!status.getItems().isEmpty()) {
                    musicService.originalQueueSize = status.getItems().size();
                    MediaMetadata preloadItem2 = queue.getPreloadItem();
                    ExoPlayerImpl exoPlayerImpl = musicService.player;
                    if (preloadItem2 != null) {
                        exoPlayerImpl.addMediaItems(0, status.getItems().subList(0, status.getMediaItemIndex()));
                        musicService.player.addMediaItems(status.getItems().subList(status.getMediaItemIndex() + 1, status.getItems().size()));
                    } else {
                        exoPlayerImpl.setMediaItems(status.getItems(), status.getMediaItemIndex() > 0 ? status.getMediaItemIndex() : 0, status.getPosition());
                        musicService.player.prepare();
                        musicService.player.setPlayWhenReady(this.$playWhenReady);
                    }
                    ExoPlayerImpl exoPlayerImpl2 = musicService.player;
                    exoPlayerImpl2.verifyApplicationThread();
                    if (exoPlayerImpl2.shuffleModeEnabled) {
                        musicService.applyShuffleOrder(musicService.player.getCurrentMediaItemIndex(), ((Boolean) UtilsKt.get(UtilsKt.getDataStore(musicService), PreferenceKeysKt.ShufflePlaylistFirstKey, Boolean.FALSE)).booleanValue(), musicService.player.getMediaItemCount());
                    }
                }
            }
            return unit;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$recoverSong$1, reason: invalid class name and case insensitive filesystem */
    public final class C01721 extends ContinuationImpl {
        public int I$0;
        public String L$0;
        public InnerTubeXPlayer.PlaybackData L$1;
        public Song L$2;
        public int label;
        public /* synthetic */ Object result;

        public C01721(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            MusicService musicService = MusicService.this;
            boolean z = MusicService.isRunning;
            return musicService.recoverSong(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$refreshStreamAndRetry$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public final /* synthetic */ String $mediaId;
        public final /* synthetic */ int $retryIndex;
        public final /* synthetic */ boolean $retryPlayWhenReady;
        public final /* synthetic */ long $retryPosition;
        public final /* synthetic */ String $retryReason;
        public boolean label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, int i, long j, boolean z, String str2, Continuation continuation) {
            super(2, continuation);
            this.$mediaId = str;
            this.$retryIndex = i;
            this.$retryPosition = j;
            this.$retryPlayWhenReady = z;
            this.$retryReason = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MusicService.this.new AnonymousClass3(this.$mediaId, this.$retryIndex, this.$retryPosition, this.$retryPlayWhenReady, this.$retryReason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.label;
            MusicService musicService = MusicService.this;
            if (!z) {
                ResultKt.throwOnFailure(obj);
                long j = musicService.RETRY_DELAY_MS;
                this.label = true;
                Object objDelay = AwaitKt.delay(j, this);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objDelay == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (!z) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            MediaItem currentMediaItem = musicService.player.getCurrentMediaItem();
            boolean zAreEqual = Intrinsics.areEqual(currentMediaItem != null ? currentMediaItem.mediaId : null, this.$mediaId);
            Unit unit = Unit.INSTANCE;
            if (zAreEqual) {
                int currentMediaItemIndex = musicService.player.getCurrentMediaItemIndex();
                int i = this.$retryIndex;
                if (currentMediaItemIndex == i) {
                    long currentPosition = musicService.player.getCurrentPosition();
                    long j2 = this.$retryPosition;
                    if (currentPosition == j2 && musicService.player.getPlayWhenReady() == this.$retryPlayWhenReady) {
                        musicService.retryJob = null;
                        musicService.player.seekTo(i, j2, false);
                        musicService.player.prepare();
                        Timber.Forest.tag("MusicService");
                        ConnectionPool.d(new Object[0]);
                        return unit;
                    }
                }
            }
            Timber.Forest.tag("MusicService");
            ConnectionPool.d(new Object[0]);
            return unit;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$setupAudioNormalization$1, reason: invalid class name and case insensitive filesystem */
    public final class C01731 extends SuspendLambda implements Function2 {
        public final /* synthetic */ long $requestGeneration;
        public String L$0;
        public boolean Z$0;
        public byte label;
        public final /* synthetic */ MusicService this$0;

        /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
        /* renamed from: com.metrolist.music.playback.MusicService$setupAudioNormalization$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00071 extends SuspendLambda implements Function2 {
            public final /* synthetic */ String $currentMediaId;
            public final /* synthetic */ FormatEntity $format;
            public final /* synthetic */ long $requestGeneration;
            public /* synthetic */ Object L$0;
            public final /* synthetic */ MusicService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00071(long j, MusicService musicService, String str, FormatEntity formatEntity, Continuation continuation) {
                super(2, continuation);
                this.$requestGeneration = j;
                this.this$0 = musicService;
                this.$currentMediaId = str;
                this.$format = formatEntity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00071 c00071 = new C00071(this.$requestGeneration, this.this$0, this.$currentMediaId, this.$format, continuation);
                c00071.L$0 = obj;
                return c00071;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C00071 c00071 = (C00071) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c00071.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                VolumeNormalizationAudioProcessor volumeNormalizationAudioProcessor;
                FormatEntity formatEntity;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                boolean zIsActive = AwaitKt.isActive(coroutineScope);
                Unit unit = Unit.INSTANCE;
                if (zIsActive) {
                    long j = this.$requestGeneration;
                    MusicService musicService = this.this$0;
                    if (j == musicService.loudnessSetupGeneration) {
                        MediaItem currentMediaItem = musicService.player.getCurrentMediaItem();
                        String str = currentMediaItem != null ? currentMediaItem.mediaId : null;
                        String str2 = this.$currentMediaId;
                        if (Intrinsics.areEqual(str, str2) && (volumeNormalizationAudioProcessor = (VolumeNormalizationAudioProcessor) musicService.playerNormalizationProcessors.get(musicService.player)) != null && ((formatEntity = this.$format) != null || !Intrinsics.areEqual(musicService.cachedNormalizationMediaId, str2))) {
                            musicService.applyAudioNormalization(volumeNormalizationAudioProcessor, this.$currentMediaId, formatEntity != null ? formatEntity.loudnessDb : null, formatEntity != null ? formatEntity.perceptualLoudnessDb : null, true);
                        }
                    }
                }
                return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01731(long j, MusicService musicService, Continuation continuation) {
            super(2, continuation);
            this.this$0 = musicService;
            this.$requestGeneration = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C01731(this.$requestGeneration, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C01731) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x00b3, code lost:
        
            if (kotlinx.coroutines.AwaitKt.withContext(r2, r5, r16) == r0) goto L34;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objWithContext;
            Object objWithContext2;
            String str;
            boolean z;
            HandlerContext handlerContext;
            C00071 c00071;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            byte b = this.label;
            byte b2 = 4;
            Continuation continuation = null;
            try {
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                e2.printStackTrace();
                Collection collectionValues = this.this$0.playerNormalizationProcessors.values();
                collectionValues.getClass();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((VolumeNormalizationAudioProcessor) it.next()).setEnabled(false);
                }
            }
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher;
                AnonymousClass15 anonymousClass15 = new AnonymousClass15(b2, this.this$0, continuation);
                this.label = (byte) 1;
                objWithContext = AwaitKt.withContext(handlerContext2, anonymousClass15, this);
                if (objWithContext == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (b != 1) {
                if (b != 2) {
                    if (b == 3 || b == 4) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = this.Z$0;
                String str2 = this.L$0;
                ResultKt.throwOnFailure(obj);
                str = str2;
                objWithContext2 = obj;
                FormatEntity formatEntity = (FormatEntity) objWithContext2;
                Timber.Forest.tag("MusicService");
                ConnectionPool.d(new Object[0]);
                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                handlerContext = MainDispatcherLoader.dispatcher;
                c00071 = new C00071(this.$requestGeneration, this.this$0, str, formatEntity, null);
                this.L$0 = null;
                this.Z$0 = z;
                this.label = (byte) 3;
                if (AwaitKt.withContext(handlerContext, c00071, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            objWithContext = obj;
            String str3 = (String) objWithContext;
            boolean z2 = this.this$0.normalizationEnabledCached;
            if (!z2 || str3 == null) {
                DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                HandlerContext handlerContext3 = MainDispatcherLoader.dispatcher;
                MainActivity$MetrolistApp$4$1 mainActivity$MetrolistApp$4$1 = new MainActivity$MetrolistApp$4$1(this.$requestGeneration, this.this$0, null);
                this.L$0 = null;
                this.Z$0 = z2;
                this.label = (byte) 4;
            } else {
                DefaultScheduler defaultScheduler4 = Dispatchers.Default;
                DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                MusicService$handleAlarmTrigger$2 musicService$handleAlarmTrigger$2 = new MusicService$handleAlarmTrigger$2(this.this$0, str3, continuation, (byte) 11);
                this.L$0 = str3;
                this.Z$0 = z2;
                this.label = (byte) 2;
                objWithContext2 = AwaitKt.withContext(defaultIoScheduler, musicService$handleAlarmTrigger$2, this);
                if (objWithContext2 != coroutineSingletons) {
                    str = str3;
                    z = z2;
                    FormatEntity formatEntity2 = (FormatEntity) objWithContext2;
                    Timber.Forest.tag("MusicService");
                    ConnectionPool.d(new Object[0]);
                    DefaultScheduler defaultScheduler22 = Dispatchers.Default;
                    handlerContext = MainDispatcherLoader.dispatcher;
                    c00071 = new C00071(this.$requestGeneration, this.this$0, str, formatEntity2, null);
                    this.L$0 = null;
                    this.Z$0 = z;
                    this.label = (byte) 3;
                    if (AwaitKt.withContext(handlerContext, c00071, this) == coroutineSingletons) {
                    }
                    return Unit.INSTANCE;
                }
            }
            return coroutineSingletons;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$startRadioSeamlessly$1, reason: invalid class name and case insensitive filesystem */
    public final class C01741 extends SuspendLambda implements Function2 {
        public final /* synthetic */ int $currentIndex;
        public final /* synthetic */ String $currentMediaId;
        public int I$0;
        public YouTubeQueue L$0;
        public MusicService L$3;
        public String L$4;
        public byte label;
        public final /* synthetic */ MusicService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01741(String str, MusicService musicService, int i, Continuation continuation) {
            super(2, continuation);
            this.$currentMediaId = str;
            this.this$0 = musicService;
            this.$currentIndex = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C01741(this.$currentMediaId, this.this$0, this.$currentIndex, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C01741) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:53:0x012e A[Catch: Exception -> 0x01b1, TryCatch #1 {Exception -> 0x01b1, blocks: (B:8:0x0017, B:51:0x012a, B:53:0x012e, B:55:0x013c, B:57:0x014d, B:58:0x0151, B:60:0x0162, B:61:0x0172, B:63:0x0184, B:65:0x018d, B:66:0x0192, B:68:0x01a0, B:12:0x0022, B:43:0x00ff, B:45:0x0103, B:47:0x0107, B:40:0x00e9, B:15:0x0029, B:21:0x0055, B:23:0x005d, B:24:0x0065, B:25:0x0074, B:27:0x007a, B:29:0x0089, B:30:0x008d, B:32:0x0093, B:34:0x00a0, B:35:0x00a7, B:37:0x00bc, B:38:0x00e3, B:18:0x003e), top: B:72:0x0009, inners: #0 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            BrowseEndpoint browseEndpoint;
            MusicService musicService;
            int i;
            String str;
            RelatedPage relatedPage;
            YouTubeQueue youTubeQueue;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            byte b = this.label;
            int i2 = 0;
            Object[] objArr = 0;
            int i3 = 2;
            Continuation continuation = null;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            try {
                try {
                } catch (Exception unused) {
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                    MusicService$startRadioSeamlessly$1$nextResult$1 musicService$startRadioSeamlessly$1$nextResult$1 = new MusicService$startRadioSeamlessly$1$nextResult$1(this.$currentMediaId, null);
                    this.L$0 = null;
                    this.label = (byte) 2;
                    obj = AwaitKt.withContext(defaultIoScheduler, musicService$startRadioSeamlessly$1$nextResult$1, this);
                    if (obj == coroutineSingletons) {
                    }
                }
            } catch (Exception unused2) {
            }
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                youTubeQueue = new YouTubeQueue(new WatchEndpoint(62, this.$currentMediaId, null, null), objArr3 == true ? 1 : 0, i3, objArr2 == true ? 1 : 0);
                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                DefaultIoScheduler defaultIoScheduler2 = DefaultIoScheduler.INSTANCE;
                MusicService$startRadioSeamlessly$1$initialStatus$1 musicService$startRadioSeamlessly$1$initialStatus$1 = new MusicService$startRadioSeamlessly$1$initialStatus$1(youTubeQueue, this.this$0, null);
                this.L$0 = youTubeQueue;
                this.label = (byte) 1;
                obj = AwaitKt.withContext(defaultIoScheduler2, musicService$startRadioSeamlessly$1$initialStatus$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (b != 1) {
                    if (b == 2) {
                        ResultKt.throwOnFailure(obj);
                        NextResult nextResult = (NextResult) obj;
                        if (nextResult != null && (browseEndpoint = nextResult.relatedEndpoint) != null) {
                            MusicService musicService2 = this.this$0;
                            int i4 = this.$currentIndex;
                            String str2 = this.$currentMediaId;
                            DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                            DefaultIoScheduler defaultIoScheduler3 = DefaultIoScheduler.INSTANCE;
                            MusicService$startRadioSeamlessly$1$1$relatedPage$1 musicService$startRadioSeamlessly$1$1$relatedPage$1 = new MusicService$startRadioSeamlessly$1$1$relatedPage$1(browseEndpoint, continuation, objArr == true ? 1 : 0);
                            this.L$0 = null;
                            this.L$3 = musicService2;
                            this.L$4 = str2;
                            this.I$0 = i4;
                            this.label = (byte) 3;
                            obj = AwaitKt.withContext(defaultIoScheduler3, musicService$startRadioSeamlessly$1$1$relatedPage$1, this);
                            if (obj != coroutineSingletons) {
                                musicService = musicService2;
                                i = i4;
                                str = str2;
                                relatedPage = (RelatedPage) obj;
                                if (relatedPage != null) {
                                }
                            }
                            return coroutineSingletons;
                        }
                        return Unit.INSTANCE;
                    }
                    if (b != 3) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i = this.I$0;
                    str = this.L$4;
                    musicService = this.L$3;
                    ResultKt.throwOnFailure(obj);
                    relatedPage = (RelatedPage) obj;
                    if (relatedPage != null) {
                        ArrayList arrayList = relatedPage.songs;
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = arrayList.get(i5);
                            i5++;
                            if (!Intrinsics.areEqual(((SongItem) obj2).id, str)) {
                                arrayList2.add(obj2);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList2.get(i2);
                            i2++;
                            arrayList3.add(UuidKt.toMediaItem((SongItem) obj3));
                        }
                        List<MediaItem> listFilterVideoSongs = QueueKt.filterVideoSongs(QueueKt.filterExplicit(arrayList3, musicService.cachedHideExplicit), musicService.cachedHideVideoSongs);
                        if (!listFilterVideoSongs.isEmpty()) {
                            int mediaItemCount = musicService.player.getMediaItemCount();
                            int i6 = i + 1;
                            if (mediaItemCount > i6) {
                                musicService.player.removeMediaItems(i6, mediaItemCount);
                            }
                            musicService.player.addMediaItems(i6, listFilterVideoSongs);
                            ExoPlayerImpl exoPlayerImpl = musicService.player;
                            exoPlayerImpl.verifyApplicationThread();
                            if (exoPlayerImpl.shuffleModeEnabled) {
                                musicService.applyShuffleOrder(musicService.player.getCurrentMediaItemIndex(), musicService.cachedShufflePlaylistFirst, musicService.player.getMediaItemCount());
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                youTubeQueue = this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Queue.Status status = (Queue.Status) obj;
            if (status.getTitle() != null) {
                this.this$0.queueTitle = status.getTitle();
            }
            List<MediaItem> items = status.getItems();
            String str3 = this.$currentMediaId;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : items) {
                if (!Intrinsics.areEqual(((MediaItem) obj4).mediaId, str3)) {
                    arrayList4.add(obj4);
                }
            }
            if (!arrayList4.isEmpty()) {
                int mediaItemCount2 = this.this$0.player.getMediaItemCount();
                int i7 = this.$currentIndex + 1;
                if (mediaItemCount2 > i7) {
                    this.this$0.player.removeMediaItems(i7, mediaItemCount2);
                }
                this.this$0.player.addMediaItems(this.$currentIndex + 1, arrayList4);
                ExoPlayerImpl exoPlayerImpl2 = this.this$0.player;
                exoPlayerImpl2.verifyApplicationThread();
                if (exoPlayerImpl2.shuffleModeEnabled) {
                    boolean zBooleanValue = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(this.this$0), PreferenceKeysKt.ShufflePlaylistFirstKey, Boolean.FALSE)).booleanValue();
                    MusicService musicService3 = this.this$0;
                    musicService3.applyShuffleOrder(musicService3.player.getCurrentMediaItemIndex(), zBooleanValue, this.this$0.player.getMediaItemCount());
                }
            }
            this.this$0.currentQueue = youTubeQueue;
            return Unit.INSTANCE;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$toggleEpisodeSaveForLater$1, reason: invalid class name and case insensitive filesystem */
    public final class C01751 extends ContinuationImpl {
        public int I$1;
        public SongEntity L$0;
        public int label;
        public /* synthetic */ Object result;

        public C01751(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            MusicService musicService = MusicService.this;
            boolean z = MusicService.isRunning;
            return musicService.toggleEpisodeSaveForLater(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$toggleLike$1, reason: invalid class name and case insensitive filesystem */
    public final class C01761 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId;
        public byte label;
        public final /* synthetic */ MusicService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C01761(byte b, MusicService musicService, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = musicService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            MusicService musicService = this.this$0;
            switch (b) {
                case 0:
                    return new C01761((byte) 0, musicService, continuation);
                default:
                    return new C01761((byte) 1, musicService, continuation);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
            }
            return ((C01761) create(coroutineScope, continuation)).invokeSuspend(unit);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
        
            if (r8.performInstantSilenceSkip(r7) == r0) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
        
            if (r0.toggleEpisodeSaveForLater(r8, r7) == r5) goto L35;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    MusicService musicService = this.this$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b = this.label;
                    if (b == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = musicService.currentSong;
                        this.label = (byte) 1;
                        obj = StateFlowKt.first(readonlyStateFlow, this);
                        if (obj != coroutineSingletons) {
                        }
                        break;
                    } else if (b == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else if (b != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    Song song = (Song) obj;
                    if (song != null) {
                        SongEntity songEntity = song.song;
                        if (songEntity.isEpisode) {
                            this.label = (byte) 2;
                            boolean z = MusicService.isRunning;
                            break;
                        } else {
                            SongEntity songEntity2 = songEntity.toggleLike(false);
                            boolean z2 = songEntity2.liked;
                            Boolean boolValueOf = Boolean.valueOf(z2);
                            boolean z3 = MusicService.isRunning;
                            musicService.updateNotification(boolValueOf);
                            musicService.updateWidgetUI(musicService.player.isPlaying(), Boolean.valueOf(z2));
                            musicService.getDatabase().query(new QuickJs$$ExternalSyntheticLambda1(songEntity2, musicService, (byte) 24));
                            musicService.currentMediaMetadata.setValue(IntMath.getCurrentMetadata(musicService.player));
                        }
                    }
                default:
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    byte b2 = this.label;
                    if (b2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = (byte) 1;
                        if (AwaitKt.delay(200L, this) != coroutineSingletons2) {
                        }
                        break;
                    } else if (b2 == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else if (b2 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    MusicService musicService2 = this.this$0;
                    this.label = (byte) 2;
                    boolean z4 = MusicService.isRunning;
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$updateDiscordRPC$1, reason: invalid class name and case insensitive filesystem */
    public final class C01771 extends ContinuationImpl {
        public float F$0;
        public int I$0;
        public long J$0;
        public long J$1;
        public long J$2;
        public long J$3;
        public Song L$0;
        public String L$10;
        public String L$11;
        public String L$12;
        public String L$13;
        public String L$14;
        public String L$15;
        public PresenceStatus L$18;
        public Song L$19;
        public String L$20;
        public String L$21;
        public String L$22;
        public String L$7;
        public String L$9;
        public boolean Z$0;
        public boolean Z$1;
        public boolean Z$2;
        public boolean Z$3;
        public int label;
        public /* synthetic */ Object result;

        public C01771(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            MusicService musicService = MusicService.this;
            boolean z = MusicService.isRunning;
            return musicService.updateDiscordRPC(null, false, this);
        }
    }

    static {
        CompletableDeferredImpl completableDeferredImplCompletableDeferred$default = AwaitKt.CompletableDeferred$default();
        completableDeferredImplCompletableDeferred$default.makeCompleting$kotlinx_coroutines_core(Unit.INSTANCE);
        shutdownDeferred = completableDeferredImplCompletableDeferred$default;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.metrolist.music.playback.MusicService$secondaryPlayerListener$1] */
    public MusicService() {
        byte b = 1;
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        ContextScope contextScopeCoroutineScope = AwaitKt.CoroutineScope(MainDispatcherLoader.dispatcher.plus(AwaitKt.SupervisorJob$default()));
        this.scope = contextScopeCoroutineScope;
        this.binder = new MusicBinder();
        Boolean bool = Boolean.FALSE;
        this.waitingForNetworkConnection = StateFlowKt.MutableStateFlow(bool);
        this.isNetworkConnected = StateFlowKt.MutableStateFlow(bool);
        Continuation continuation = null;
        this.currentStreamClient = StateFlowKt.MutableStateFlow(null);
        this.currentQueue = EmptyQueue.INSTANCE;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.currentMediaMetadata = stateFlowImplMutableStateFlow;
        byte b2 = 0;
        this.currentSong = StateFlowKt.stateIn(FlowKt__MergeKt.transformLatest(stateFlowImplMutableStateFlow, new MusicService$special$$inlined$flatMapLatest$1(b2, this, continuation)), contextScopeCoroutineScope, SharingStarted.Companion.Lazily, null);
        this.currentFormat = FlowKt__MergeKt.transformLatest(stateFlowImplMutableStateFlow, new MusicService$special$$inlined$flatMapLatest$1(b, this, continuation));
        this.isMuted = StateFlowKt.MutableStateFlow(bool);
        Float fValueOf = Float.valueOf(1.0f);
        this.sleepTimerVolumeMultiplier = StateFlowKt.MutableStateFlow(fValueOf);
        this.audioFocusVolumeMultiplier = StateFlowKt.MutableStateFlow(fValueOf);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this.playerInitialized = stateFlowImplMutableStateFlow2;
        this.isPlayerReady = StateFlowKt.asStateFlow(stateFlowImplMutableStateFlow2);
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._playerFlow = stateFlowImplMutableStateFlow3;
        this.playerFlow = StateFlowKt.asStateFlow(stateFlowImplMutableStateFlow3);
        this.playerSilenceProcessors = new HashMap();
        this.instantSilenceSkipEnabled = StateFlowKt.MutableStateFlow(bool);
        this.playerNormalizationProcessors = new HashMap();
        this.playerEqualizerProcessors = new HashMap();
        this.loudnessLevelCached = LoudnessLevel.BALANCED;
        this.screenOffHandler = new Handler(Looper.getMainLooper());
        this.screenOffTimeout = new MusicService$$ExternalSyntheticLambda0(this, b2);
        this.pauseTimeout = new MusicService$$ExternalSyntheticLambda0(this, b);
        this.lastPlaybackSpeed = 1.0f;
        this.automixItems = StateFlowKt.MutableStateFlow(EmptyList.INSTANCE);
        this.cachedPersistentQueue = true;
        this.cachedAutoplay = true;
        this.cachedAutoLoadMore = true;
        this.songUrlCache = new StreamUrlCache();
        this.recoveringSongs = Collections.synchronizedSet(new LinkedHashSet());
        this.playbackUrlCache = Collections.synchronizedMap(new MusicService$playbackUrlCache$1(0, 0.75f, true));
        this.bypassCacheForQualityChange = new LinkedHashSet();
        this.currentMediaIdRetryCount = new LinkedHashMap();
        this.MAX_RETRY_PER_SONG = (byte) 3;
        this.RETRY_DELAY_MS = (short) 1000;
        this.recentlyFailedSongs = new LinkedHashSet();
        this.screenStateReceiver = new NetworkTypeObserver.Receiver((byte) 7, this);
        this.audioDeviceCallback = new MusicService$audioDeviceCallback$1(b2, this);
        this.previousMediaItemIndex = -1;
    }

    public static String cacheKey(String str) {
        YouTube youTube = YouTube.INSTANCE;
        InnerTube innerTube = YouTube.innerTube;
        String str2 = ((InnerTube.SessionSnapshot) innerTube.innerTubeX.session.get()).dataSyncId;
        String str3 = null;
        if (str2 == null || StringsKt.isBlank(str2)) {
            str2 = null;
        }
        if (str2 == null) {
            String str4 = ((InnerTube.SessionSnapshot) innerTube.innerTubeX.session.get()).visitorData;
            if (str4 != null && !StringsKt.isBlank(str4)) {
                str3 = str4;
            }
            str2 = str3 == null ? "" : str3;
        }
        return IntIntPair$$ExternalSyntheticOutline0.m(str2, ServerSentEventKt.COLON, str);
    }

    public static boolean isPageReloadError(PlaybackException playbackException) {
        String lowerCase;
        String lowerCase2;
        Throwable cause;
        String message;
        String message2;
        String message3 = playbackException.getMessage();
        String lowerCase3 = "";
        if (message3 != null) {
            lowerCase = message3.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = "";
        }
        Throwable cause2 = playbackException.getCause();
        if (cause2 == null || (message2 = cause2.getMessage()) == null) {
            lowerCase2 = "";
        } else {
            lowerCase2 = message2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
        }
        Throwable cause3 = playbackException.getCause();
        if (cause3 != null && (cause = cause3.getCause()) != null && (message = cause.getMessage()) != null) {
            lowerCase3 = message.toLowerCase(Locale.ROOT);
            lowerCase3.getClass();
        }
        List<String> listListOf = CollectionsKt__IterablesKt.listOf((Object[]) new String[]{"page needs to be reloaded", "pagina deve essere ricaricata", "la pagina deve essere ricaricata", "page must be reloaded", "reload", "ricaricata"});
        if (!listListOf.isEmpty()) {
            for (String str : listListOf) {
                if (StringsKt.contains(lowerCase, str, false) || StringsKt.contains(lowerCase2, str, false) || StringsKt.contains(lowerCase3, str, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ void playQueue$default(MusicService musicService, Queue queue, boolean z, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        musicService.playQueue(queue, z, false);
    }

    public static void updateNotification$default(MusicService musicService) {
        Boolean boolValueOf;
        SongEntity songEntity;
        Song song = (Song) musicService.currentSong.$$delegate_0.getValue();
        if (song == null || (songEntity = song.song) == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(songEntity.isEpisode ? songEntity.inLibrary != null : songEntity.liked);
        }
        musicService.updateNotification(boolValueOf);
    }

    public static void updateWidgetUI$default(MusicService musicService, boolean z) {
        Boolean boolValueOf;
        SongEntity songEntity;
        Song song = (Song) musicService.currentSong.$$delegate_0.getValue();
        if (song == null || (songEntity = song.song) == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(songEntity.isEpisode ? songEntity.inLibrary != null : songEntity.liked);
        }
        musicService.updateWidgetUI(z, boolValueOf);
    }

    public final void abandonAudioFocus() {
        AudioFocusRequest audioFocusRequest;
        if (!this.hasAudioFocus || (audioFocusRequest = this.audioFocusRequest) == null) {
            return;
        }
        AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            throw null;
        }
        audioManager.abandonAudioFocusRequest(audioFocusRequest);
        this.hasAudioFocus = false;
    }

    public final void addToQueue(List list) {
        if (((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.PreventDuplicateTracksInQueueKey, Boolean.FALSE)).booleanValue()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((MediaItem) it.next()).mediaId);
            }
            Set set = CollectionsKt.toSet(arrayList);
            ArrayList arrayList2 = new ArrayList();
            int currentMediaItemIndex = this.player.getCurrentMediaItemIndex();
            int mediaItemCount = this.player.getMediaItemCount();
            for (int i = 0; i < mediaItemCount; i++) {
                if (i != currentMediaItemIndex && set.contains(this.player.getMediaItemAt(i).mediaId)) {
                    arrayList2.add(Integer.valueOf(i));
                }
            }
            Iterator it2 = CollectionsKt.sortedWith(arrayList2, NaturalOrderComparator.INSTANCE$1).iterator();
            while (it2.hasNext()) {
                this.player.removeMediaItem(((Number) it2.next()).intValue());
            }
        }
        this.player.addMediaItems(list);
        ExoPlayerImpl exoPlayerImpl = this.player;
        exoPlayerImpl.verifyApplicationThread();
        if (exoPlayerImpl.shuffleModeEnabled) {
            applyShuffleOrder(this.player.getCurrentMediaItemIndex(), ((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.ShufflePlaylistFirstKey, Boolean.FALSE)).booleanValue(), this.player.getMediaItemCount());
        }
        this.player.prepare();
    }

    public final void addToQueueAutomix(int i, MediaItem mediaItem) {
        mediaItem.getClass();
        StateFlowImpl stateFlowImpl = this.automixItems;
        ArrayList mutableList = CollectionsKt.toMutableList((Collection) stateFlowImpl.getValue());
        mutableList.remove(i);
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, mutableList);
        addToQueue(CollectionsKt__IterablesKt.listOf(mediaItem));
    }

    public final void applyAudioNormalization(VolumeNormalizationAudioProcessor volumeNormalizationAudioProcessor, String str, Double d, Double d2, boolean z) {
        Integer numValueOf = null;
        if (this.normalizationEnabledCached) {
            float f = this.loudnessLevelCached.targetLufs;
            if (d2 == null) {
                d2 = d != null ? Double.valueOf(d.doubleValue() - 7.0d) : null;
            }
            if (d2 != null) {
                numValueOf = Integer.valueOf(UuidKt.coerceIn((int) ((-(d2.doubleValue() - f)) * 100.0d), -1500, 300));
            }
        }
        if (numValueOf != null) {
            volumeNormalizationAudioProcessor.setTargetGain(numValueOf.intValue());
            volumeNormalizationAudioProcessor.setEnabled(true);
        } else {
            volumeNormalizationAudioProcessor.setTargetGain(0);
            volumeNormalizationAudioProcessor.setEnabled(false);
        }
        if (z) {
            this.cachedNormalizationMediaId = str;
            this.cachedNormalizationGainMb = numValueOf;
            this.cachedNormalizationEnabled = numValueOf != null;
        }
    }

    public final void applyCachedAudioNormalizationNow() {
        VolumeNormalizationAudioProcessor volumeNormalizationAudioProcessor;
        if (this.isCrossfading || (volumeNormalizationAudioProcessor = (VolumeNormalizationAudioProcessor) this.playerNormalizationProcessors.get(this.player)) == null) {
            return;
        }
        try {
            Integer num = this.cachedNormalizationGainMb;
            String str = this.cachedNormalizationMediaId;
            MediaItem currentMediaItem = this.player.getCurrentMediaItem();
            if (!Intrinsics.areEqual(str, currentMediaItem != null ? currentMediaItem.mediaId : null) || !this.cachedNormalizationEnabled || num == null) {
                volumeNormalizationAudioProcessor.setEnabled(false);
            } else {
                volumeNormalizationAudioProcessor.setTargetGain(num.intValue());
                volumeNormalizationAudioProcessor.setEnabled(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
            volumeNormalizationAudioProcessor.setEnabled(false);
        }
    }

    public final void applyEffectiveVolume() {
        ExoPlayerImpl exoPlayerImpl = this.player;
        if (exoPlayerImpl == null || this.isCrossfading) {
            return;
        }
        float fFloatValue = ((Number) ((StateFlowImpl) getPlayerVolume()).getValue()).floatValue();
        boolean zBooleanValue = ((Boolean) this.isMuted.getValue()).booleanValue();
        float fFloatValue2 = ((Number) this.sleepTimerVolumeMultiplier.getValue()).floatValue();
        float fFloatValue3 = ((Number) this.audioFocusVolumeMultiplier.getValue()).floatValue();
        float fCoerceIn = CropImageView.DEFAULT_ASPECT_RATIO;
        if (!zBooleanValue) {
            fCoerceIn = UuidKt.coerceIn(fFloatValue * fFloatValue2 * fFloatValue3, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        }
        exoPlayerImpl.setVolume(fCoerceIn);
    }

    public final void applyShuffleOrder(int i, boolean z, int i2) {
        int i3;
        if (i2 == 0) {
            return;
        }
        int i4 = 0;
        if (!z || (i3 = this.originalQueueSize) <= 0 || i3 >= i2) {
            int[] iArr = new int[i2];
            for (int i5 = 0; i5 < i2; i5++) {
                iArr[i5] = i5;
            }
            AbstractPlatformRandom abstractPlatformRandom = Random.defaultRandom;
            for (int i6 = i2 - 1; i6 > 0; i6--) {
                int iNextInt = Random.defaultRandom.nextInt(i6 + 1);
                int i7 = iArr[i6];
                iArr[i6] = iArr[iNextInt];
                iArr[iNextInt] = i7;
            }
            int i8 = 0;
            while (true) {
                if (i8 >= i2) {
                    i8 = -1;
                    break;
                } else if (i == iArr[i8]) {
                    break;
                } else {
                    i8++;
                }
            }
            if (i8 != -1) {
                int i9 = iArr[0];
                iArr[0] = iArr[i8];
                iArr[i8] = i9;
            }
            this.player.setShuffleOrder(new ShuffleOrder$DefaultShuffleOrder(iArr, System.currentTimeMillis()));
            return;
        }
        IntRange intRangeUntil = UuidKt.until(0, i3);
        ArrayList arrayList = new ArrayList();
        Iterator it = intRangeUntil.iterator();
        while (((IntProgressionIterator) it).hasNext) {
            Object next = ((IntIterator) it).next();
            if (((Number) next).intValue() != i) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        IntRange intRangeUntil2 = UuidKt.until(this.originalQueueSize, i2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = intRangeUntil2.iterator();
        while (((IntProgressionIterator) it2).hasNext) {
            Object next2 = ((IntIterator) it2).next();
            if (((Number) next2).intValue() != i) {
                arrayList3.add(next2);
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList3);
        Collections.shuffle(arrayList2);
        Collections.shuffle(arrayList4);
        int[] iArr2 = new int[i2];
        iArr2[0] = i;
        int i10 = this.originalQueueSize;
        int i11 = 1;
        if (i < i10) {
            int size = arrayList2.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = arrayList2.get(i12);
                i12++;
                iArr2[i11] = ((Number) obj).intValue();
                i11++;
            }
            int size2 = arrayList4.size();
            while (i4 < size2) {
                Object obj2 = arrayList4.get(i4);
                i4++;
                iArr2[i11] = ((Number) obj2).intValue();
                i11++;
            }
        } else {
            ArrayList arrayList5 = (ArrayList) CollectionsKt__IterablesKt.shuffled(UuidKt.until(0, i10));
            int size3 = arrayList5.size();
            int i13 = 0;
            while (i13 < size3) {
                Object obj3 = arrayList5.get(i13);
                i13++;
                iArr2[i11] = ((Number) obj3).intValue();
                i11++;
            }
            int size4 = arrayList4.size();
            while (i4 < size4) {
                Object obj4 = arrayList4.get(i4);
                i4++;
                iArr2[i11] = ((Number) obj4).intValue();
                i11++;
            }
        }
        this.player.setShuffleOrder(new ShuffleOrder$DefaultShuffleOrder(iArr2, System.currentTimeMillis()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00af, code lost:
    
        if (r2 == r7) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a3, code lost:
    
        if (r2 == r7) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x021c, code lost:
    
        if (r2 == r7) goto L119;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0164 A[LOOP:4: B:67:0x015e->B:69:0x0164, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object buildPlaylistWidgetQueue(Intent intent, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        String stringExtra;
        String stringExtra2;
        List list;
        List list2;
        Iterator it;
        String str;
        Playlist playlist;
        String str2;
        Playlist playlist2;
        String str3;
        String str4;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object objFirst = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        List list3 = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (i2) {
            case 0:
                ResultKt.throwOnFailure(objFirst);
                String stringExtra3 = intent.getStringExtra("playlist_widget_target_type");
                if (stringExtra3 != null) {
                    stringExtra = intent.getStringExtra("playlist_widget_target_id");
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    stringExtra2 = intent.getStringExtra("playlist_widget_target_title");
                    switch (stringExtra3.hashCode()) {
                        case -1012222381:
                            if (stringExtra3.equals("online") && !StringsKt.isBlank(stringExtra)) {
                                Flow flowPlaylistByBrowseId = getDatabase().$$delegate_0.playlistByBrowseId(stringExtra);
                                anonymousClass1.L$2 = stringExtra;
                                anonymousClass1.L$3 = stringExtra2;
                                anonymousClass1.label = 3;
                                objFirst = StateFlowKt.first(flowPlaylistByBrowseId, anonymousClass1);
                                if (objFirst != coroutineSingletons) {
                                    playlist = (Playlist) objFirst;
                                    if (playlist == null) {
                                        Flow flowPlaylistSongs = getDatabase().playlistSongs(playlist.playlist.id);
                                        anonymousClass1.L$2 = stringExtra;
                                        anonymousClass1.L$3 = stringExtra2;
                                        anonymousClass1.L$4 = playlist;
                                        anonymousClass1.label = 4;
                                        Object objFirst2 = StateFlowKt.first(flowPlaylistSongs, anonymousClass1);
                                        if (objFirst2 != coroutineSingletons) {
                                            objFirst = objFirst2;
                                            playlist2 = playlist;
                                            str3 = stringExtra;
                                            list3 = (List) objFirst;
                                            playlist = playlist2;
                                            str2 = str3;
                                            String str5 = stringExtra2;
                                            if (list3 == null) {
                                                list3 = EmptyList.INSTANCE;
                                            }
                                            if (list3.isEmpty()) {
                                                return new YouTubePlaylistQueue(str2, str5, null, null, 0, null, 60, null);
                                            }
                                            String str6 = (playlist == null || (str4 = playlist.playlist.name) == null) ? str5 : str4;
                                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                                            Iterator it2 = list3.iterator();
                                            while (it2.hasNext()) {
                                                arrayList.add(UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(((PlaylistSong) it2.next()).song)));
                                            }
                                            return new ListQueue(str6, arrayList, 0, 0L, 12, null);
                                        }
                                    } else {
                                        str2 = stringExtra;
                                        String str52 = stringExtra2;
                                        if (list3 == null) {
                                        }
                                        if (list3.isEmpty()) {
                                        }
                                    }
                                }
                                return coroutineSingletons;
                            }
                            break;
                        case 115029:
                            if (stringExtra3.equals("top")) {
                                Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull(10, stringExtra);
                                int iIntValue = intOrNull != null ? intOrNull.intValue() : 50;
                                MusicDatabase database = getDatabase();
                                LocalDateTime localDateTimeOf = LocalDateTime.of(1970, 1, 1, 0, 0);
                                localDateTimeOf.getClass();
                                Flow flowMostPlayedSongs$default = DatabaseDao.mostPlayedSongs$default(database, localDateTimeOf, iIntValue, null, 12);
                                anonymousClass1.L$2 = null;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.label = 7;
                                objFirst = StateFlowKt.first(flowMostPlayedSongs$default, anonymousClass1);
                                break;
                            }
                            break;
                        case 102974381:
                            if (stringExtra3.equals("liked")) {
                                Flow flowLikedSongsByCreateDateAsc = getDatabase().$$delegate_0.likedSongsByCreateDateAsc();
                                anonymousClass1.L$2 = null;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.label = 5;
                                objFirst = StateFlowKt.first(flowLikedSongsByCreateDateAsc, anonymousClass1);
                                break;
                            }
                            break;
                        case 103145323:
                            if (stringExtra3.equals("local") && !StringsKt.isBlank(stringExtra)) {
                                Flow flowPlaylistSongs2 = getDatabase().$$delegate_0.playlistSongs(stringExtra);
                                anonymousClass1.L$2 = stringExtra;
                                anonymousClass1.L$3 = stringExtra2;
                                anonymousClass1.label = 1;
                                objFirst = StateFlowKt.first(flowPlaylistSongs2, anonymousClass1);
                                if (objFirst != coroutineSingletons) {
                                    list = (List) objFirst;
                                    if (!list.isEmpty()) {
                                        Flow flowPlaylist = getDatabase().playlist(stringExtra);
                                        anonymousClass1.L$2 = null;
                                        anonymousClass1.L$3 = stringExtra2;
                                        anonymousClass1.L$4 = list;
                                        anonymousClass1.label = 2;
                                        Object objFirst3 = StateFlowKt.first(flowPlaylist, anonymousClass1);
                                        if (objFirst3 != coroutineSingletons) {
                                            objFirst = objFirst3;
                                            list2 = list;
                                            Playlist playlist3 = (Playlist) objFirst;
                                            String str7 = (playlist3 != null || (str = playlist3.playlist.name) == null) ? stringExtra2 : str;
                                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                            it = list2.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(((PlaylistSong) it.next()).song)));
                                            }
                                            return new ListQueue(str7, arrayList2, 0, 0L, 12, null);
                                        }
                                    }
                                }
                                return coroutineSingletons;
                            }
                            break;
                        case 2039141159:
                            if (stringExtra3.equals("downloaded")) {
                                Flow flowDownloadedSongsByCreateDateAsc = getDatabase().$$delegate_0.downloadedSongsByCreateDateAsc();
                                anonymousClass1.L$2 = null;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.label = 6;
                                objFirst = StateFlowKt.first(flowDownloadedSongsByCreateDateAsc, anonymousClass1);
                                break;
                            }
                            break;
                    }
                }
                return null;
            case 1:
                stringExtra2 = anonymousClass1.L$3;
                stringExtra = anonymousClass1.L$2;
                ResultKt.throwOnFailure(objFirst);
                list = (List) objFirst;
                if (!list.isEmpty()) {
                }
                return null;
            case 2:
                list2 = (List) anonymousClass1.L$4;
                stringExtra2 = anonymousClass1.L$3;
                ResultKt.throwOnFailure(objFirst);
                Playlist playlist32 = (Playlist) objFirst;
                if (playlist32 != null) {
                    break;
                }
                ArrayList arrayList22 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                it = list2.iterator();
                while (it.hasNext()) {
                }
                return new ListQueue(str7, arrayList22, 0, 0L, 12, null);
            case 3:
                stringExtra2 = anonymousClass1.L$3;
                stringExtra = anonymousClass1.L$2;
                ResultKt.throwOnFailure(objFirst);
                playlist = (Playlist) objFirst;
                if (playlist == null) {
                }
                break;
            case 4:
                playlist2 = (Playlist) anonymousClass1.L$4;
                stringExtra2 = anonymousClass1.L$3;
                str3 = anonymousClass1.L$2;
                ResultKt.throwOnFailure(objFirst);
                list3 = (List) objFirst;
                playlist = playlist2;
                str2 = str3;
                String str522 = stringExtra2;
                if (list3 == null) {
                }
                if (list3.isEmpty()) {
                }
                break;
            case 5:
                ResultKt.throwOnFailure(objFirst);
                List list4 = (List) objFirst;
                if (!list4.isEmpty()) {
                    String string = getString(R.string.liked_songs);
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                    Iterator it3 = list4.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(UuidKt.toMediaItem((Song) it3.next()));
                    }
                    return new ListQueue(string, arrayList3, 0, 0L, 12, null);
                }
                return null;
            case 6:
                ResultKt.throwOnFailure(objFirst);
                List list5 = (List) objFirst;
                if (!list5.isEmpty()) {
                    String string2 = getString(R.string.downloaded_songs);
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                    Iterator it4 = list5.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(UuidKt.toMediaItem((Song) it4.next()));
                    }
                    return new ListQueue(string2, arrayList4, 0, 0L, 12, null);
                }
                return null;
            case 7:
                ResultKt.throwOnFailure(objFirst);
                List list6 = (List) objFirst;
                if (!list6.isEmpty()) {
                    String string3 = getString(R.string.my_top);
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
                    Iterator it5 = list6.iterator();
                    while (it5.hasNext()) {
                        arrayList5.add(UuidKt.toMediaItem((Song) it5.next()));
                    }
                    return new ListQueue(string3, arrayList5, 0, 0L, 12, null);
                }
                return null;
            default:
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public final void clearPersistedQueueFiles() {
        try {
            File filesDir = getFilesDir();
            filesDir.getClass();
            FilesKt.resolve(filesDir, "persistent_queue.data").delete();
        } catch (Throwable unused) {
        }
        try {
            File filesDir2 = getFilesDir();
            filesDir2.getClass();
            FilesKt.resolve(filesDir2, "persistent_automix.data").delete();
        } catch (Throwable unused2) {
        }
        try {
            File filesDir3 = getFilesDir();
            filesDir3.getClass();
            FilesKt.resolve(filesDir3, "persistent_player_state.data").delete();
        } catch (Throwable unused3) {
        }
        this.lastSavedPlayerState = null;
    }

    public final void closeAudioEffectSession(Integer num) {
        int i;
        int iIntValue = num != null ? num.intValue() : this.openedAudioEffectSessionId;
        this.loudnessSetupGeneration++;
        StandaloneCoroutine standaloneCoroutine = this.loudnessSetupJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.loudnessSetupJob = null;
        if (this.isAudioEffectSessionOpened && (i = this.openedAudioEffectSessionId) != 0 && iIntValue == i) {
            this.isAudioEffectSessionOpened = false;
            this.openedAudioEffectSessionId = 0;
        }
        if (iIntValue == 0 || iIntValue <= 0) {
            return;
        }
        Intent intent = new Intent("android.media.action.CLOSE_AUDIO_EFFECT_CONTROL_SESSION");
        intent.putExtra("android.media.extra.AUDIO_SESSION", iIntValue);
        intent.putExtra("android.media.extra.PACKAGE_NAME", getPackageName());
        sendBroadcast(intent);
    }

    public final ExoPlayerImpl createExoPlayer(MutablePreferences mutablePreferences) throws Throwable {
        boolean zBooleanValue;
        Continuation continuation;
        final VolumeNormalizationAudioProcessor volumeNormalizationAudioProcessor = new VolumeNormalizationAudioProcessor();
        volumeNormalizationAudioProcessor.currentGain = new VolumeNormalizationAudioProcessor.GainState(0, 1.0d);
        final CustomEqualizerAudioProcessor customEqualizerAudioProcessor = new CustomEqualizerAudioProcessor();
        customEqualizerAudioProcessor.filters = EmptyList.INSTANCE;
        customEqualizerAudioProcessor.preampGain = 1.0d;
        final SilenceDetectorAudioProcessor silenceDetectorAudioProcessor = new SilenceDetectorAudioProcessor(new ImageLoader$Builder$$ExternalSyntheticLambda1((byte) 7, this));
        Continuation continuation2 = null;
        byte b = 1;
        if (mutablePreferences != null) {
            Boolean bool = (Boolean) mutablePreferences.get(PreferenceKeysKt.SkipSilenceKey);
            boolean zBooleanValue2 = bool != null ? bool.booleanValue() : false;
            Boolean bool2 = (Boolean) mutablePreferences.get(PreferenceKeysKt.SkipSilenceInstantKey);
            silenceDetectorAudioProcessor.instantModeEnabled = zBooleanValue2 && (bool2 != null ? bool2.booleanValue() : false);
            Boolean bool3 = (Boolean) mutablePreferences.get(PreferenceKeysKt.AudioTrackPlaybackParamsKey);
            zBooleanValue = bool3 != null ? bool3.booleanValue() : true;
        } else {
            zBooleanValue = ((Boolean) AwaitKt.runBlockingK(EmptyCoroutineContext.INSTANCE, new DownloadUtil.AnonymousClass2(this, silenceDetectorAudioProcessor, continuation2, (byte) 18))).booleanValue();
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ExoPlayer$Builder exoPlayer$Builder = new ExoPlayer$Builder(this);
        RealWebSocket$$ExternalSyntheticLambda2 realWebSocket$$ExternalSyntheticLambda2 = new RealWebSocket$$ExternalSyntheticLambda2(ref$ObjectRef, b);
        CacheDataSource.Factory factory = new CacheDataSource.Factory();
        factory.cache = getDownloadCache();
        CacheDataSource.Factory factory2 = new CacheDataSource.Factory();
        factory2.cache = getPlayerCache();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.proxy(YouTube.innerTube.configuredProxy);
        final boolean z = zBooleanValue;
        builder.proxyAuthenticator(new PathKt$$ExternalSyntheticBUOutline0((byte) 16));
        factory2.upstreamDataSourceFactory = new WeakCache(this, new CallbackWrapper(new OkHttpClient(builder)));
        factory.upstreamDataSourceFactory = factory2;
        factory.cacheIsReadOnly = true;
        factory.flags = (byte) 2;
        DefaultMediaSourceFactory defaultMediaSourceFactory = new DefaultMediaSourceFactory(new WeakCache((Object) factory, (Object) new MediaSessionStub$$ExternalSyntheticLambda81(this, volumeNormalizationAudioProcessor, realWebSocket$$ExternalSyntheticLambda2, (byte) 5), (byte) 20), new PathKt$$ExternalSyntheticBUOutline0((byte) 15));
        coil3.util.UtilsKt.checkState(!exoPlayer$Builder.buildCalled);
        exoPlayer$Builder.mediaSourceFactorySupplier = new ExoPlayer$Builder$$ExternalSyntheticLambda0((byte) 1, defaultMediaSourceFactory);
        DefaultRenderersFactory defaultRenderersFactory = new DefaultRenderersFactory() { // from class: com.metrolist.music.playback.MusicService$createRenderersFactory$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.this$0);
            }

            @Override // androidx.media3.exoplayer.DefaultRenderersFactory
            public final void buildAudioRenderers(Context context, AudioSink audioSink, Handler handler, ExoPlayerImpl.ComponentListener componentListener, ArrayList arrayList) {
                context.getClass();
                super.buildAudioRenderers(context, audioSink, handler, componentListener, arrayList);
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        i2 = -1;
                        break;
                    }
                    Object obj = arrayList.get(i3);
                    i3++;
                    if (((BaseRenderer) obj) instanceof MediaCodecAudioRenderer) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 == -1) {
                    return;
                }
                arrayList.set(i2, new MusicService$createRenderersFactory$1$buildAudioRenderers$1(context, new NavContext(context, i), handler, componentListener, audioSink));
            }

            @Override // androidx.media3.exoplayer.DefaultRenderersFactory
            public final DefaultAudioSink buildAudioSink(Context context) {
                context.getClass();
                FileMetadata fileMetadata = new FileMetadata(this.this$0);
                fileMetadata.isRegularFile = z;
                fileMetadata.createdAtMillis = new EmojiProcessor(new BaseAudioProcessor[]{volumeNormalizationAudioProcessor, customEqualizerAudioProcessor, silenceDetectorAudioProcessor}, new SilenceSkippingAudioProcessor(2000000L, 0.01f, 0, (short) 256), new SonicAudioProcessor());
                return fileMetadata.build();
            }
        };
        coil3.util.UtilsKt.checkState(!exoPlayer$Builder.buildCalled);
        exoPlayer$Builder.renderersFactorySupplier = new ExoPlayer$Builder$$ExternalSyntheticLambda0((byte) 2, defaultRenderersFactory);
        HashMap map = new HashMap();
        map.put(PlayerId.PRELOAD.name, 144179200);
        DefaultLoadControl.assertGreaterOrEqual(750, 0, "bufferForPlaybackMs", "0");
        DefaultLoadControl.assertGreaterOrEqual(2000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        DefaultLoadControl.assertGreaterOrEqual(50000, 750, "minBufferMs", "bufferForPlaybackMs");
        DefaultLoadControl.assertGreaterOrEqual(50000, 2000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        DefaultLoadControl.assertGreaterOrEqual(50000, 50000, "maxBufferMs", "minBufferMs");
        DefaultLoadControl defaultLoadControl = new DefaultLoadControl(new GapBuffer((byte) 6), 50000, 750, 750, 2000, false, map);
        coil3.util.UtilsKt.checkState(!exoPlayer$Builder.buildCalled);
        exoPlayer$Builder.loadControlSupplier = new ExoPlayer$Builder$$ExternalSyntheticLambda0((byte) 0, defaultLoadControl);
        coil3.util.UtilsKt.checkState(!exoPlayer$Builder.buildCalled);
        exoPlayer$Builder.handleAudioBecomingNoisy = true;
        coil3.util.UtilsKt.checkState(!exoPlayer$Builder.buildCalled);
        exoPlayer$Builder.wakeMode = (byte) 2;
        exoPlayer$Builder.wakeModeSet = true;
        AudioAttributes audioAttributes = new AudioAttributes(2, 0, 1, 1, 0, false, true);
        coil3.util.UtilsKt.checkState(!exoPlayer$Builder.buildCalled);
        exoPlayer$Builder.audioAttributes = audioAttributes;
        coil3.util.UtilsKt.checkState(!exoPlayer$Builder.buildCalled);
        coil3.util.UtilsKt.checkState(!exoPlayer$Builder.buildCalled);
        exoPlayer$Builder.seekForwardIncrementMs = (short) 5000;
        coil3.util.UtilsKt.checkState(!exoPlayer$Builder.buildCalled);
        exoPlayer$Builder.deviceVolumeControlEnabled = true;
        coil3.util.UtilsKt.checkState(!exoPlayer$Builder.buildCalled);
        exoPlayer$Builder.buildCalled = true;
        ExoPlayerImpl exoPlayerImpl = new ExoPlayerImpl(exoPlayer$Builder);
        ref$ObjectRef.element = exoPlayerImpl;
        this.playerNormalizationProcessors.put(exoPlayerImpl, volumeNormalizationAudioProcessor);
        this.playerSilenceProcessors.put(exoPlayerImpl, silenceDetectorAudioProcessor);
        this.playerEqualizerProcessors.put(exoPlayerImpl, customEqualizerAudioProcessor);
        EqualizerService equalizerService = this.equalizerService;
        if (equalizerService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
            throw null;
        }
        ArrayList arrayList = equalizerService.audioProcessors;
        arrayList.add(customEqualizerAudioProcessor);
        Timber.Forest.tag("EqualizerService");
        arrayList.size();
        ConnectionPool.d(new Object[0]);
        if (equalizerService.shouldDisable) {
            customEqualizerAudioProcessor.disable();
        } else {
            SavedEQProfile savedEQProfile = equalizerService.pendingProfile;
            if (savedEQProfile != null) {
                EqualizerService.applyProfileToProcessor(customEqualizerAudioProcessor, savedEQProfile);
            }
        }
        if (mutablePreferences != null) {
            Boolean bool4 = (Boolean) mutablePreferences.get(PreferenceKeysKt.AudioOffload);
            boolean zBooleanValue3 = bool4 != null ? bool4.booleanValue() : false;
            Boolean bool5 = (Boolean) mutablePreferences.get(PreferenceKeysKt.CrossfadeEnabledKey);
            if (bool5 != null ? bool5.booleanValue() : false) {
                zBooleanValue3 = false;
            }
            IntMath.setOffloadEnabled(exoPlayerImpl, zBooleanValue3);
            Boolean bool6 = (Boolean) mutablePreferences.get(PreferenceKeysKt.SkipSilenceKey);
            exoPlayerImpl.setSkipSilenceEnabled(bool6 != null ? bool6.booleanValue() : false);
            continuation = null;
        } else {
            continuation = null;
            AwaitKt.runBlockingK(EmptyCoroutineContext.INSTANCE, new DownloadUtil.AnonymousClass2(this, exoPlayerImpl, continuation, (byte) 17));
        }
        PlaybackStatsListener playbackStatsListener = new PlaybackStatsListener(this);
        DefaultAnalyticsCollector defaultAnalyticsCollector = exoPlayerImpl.analyticsCollector;
        defaultAnalyticsCollector.getClass();
        defaultAnalyticsCollector.listeners.add(playbackStatsListener);
        StateFlowImpl stateFlowImpl = this._playerFlow;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(continuation, exoPlayerImpl);
        return exoPlayerImpl;
    }

    public final Notification createFallbackForegroundNotification() {
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(new NotificationChannel("music_channel_01", getString(R.string.music_player), 2));
        }
        PendingIntent activity = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 67108864);
        NotificationCompat$Builder notificationCompat$Builder = new NotificationCompat$Builder(this, "music_channel_01");
        notificationCompat$Builder.mContentTitle = NotificationCompat$Builder.limitCharSequenceLength(getString(R.string.music_player));
        notificationCompat$Builder.mContentText = NotificationCompat$Builder.limitCharSequenceLength("");
        notificationCompat$Builder.mNotification.icon = R.drawable.small_icon;
        notificationCompat$Builder.mContentIntent = activity;
        notificationCompat$Builder.setFlag(2, true);
        Notification notificationBuild = notificationCompat$Builder.build();
        notificationBuild.getClass();
        return notificationBuild;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0124, code lost:
    
        if (r1 != r12) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchArtistThumbnail(Song song, ContinuationImpl continuationImpl) throws Throwable {
        C01661 c01661;
        MusicService musicService;
        ArtistEntity artistEntity;
        Song song2;
        Song song3;
        ArtistEntity artistEntity2;
        String str;
        ArtistEntity artistEntity3 = song;
        if (continuationImpl instanceof C01661) {
            c01661 = (C01661) continuationImpl;
            int i = c01661.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01661.label = i - Integer.MIN_VALUE;
                musicService = this;
            } else {
                musicService = this;
                c01661 = musicService.new C01661(continuationImpl);
            }
        }
        Object songById = c01661.result;
        int i2 = c01661.label;
        byte b = 1;
        Continuation continuation = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(songById);
                ArtistEntity artistEntity4 = (ArtistEntity) CollectionsKt.firstOrNull(artistEntity3.artists);
                if (artistEntity4 == null) {
                    Timber.Forest.tag("DiscordSvc");
                    ConnectionPool.d(new Object[0]);
                    return null;
                }
                String str2 = artistEntity4.name;
                String str3 = artistEntity4.id;
                String str4 = artistEntity4.channelId;
                if (artistEntity4.thumbnailUrl != null) {
                    Timber.Forest.tag("DiscordSvc");
                    ConnectionPool.d(new Object[0]);
                    return null;
                }
                if (str4 != null && !StringsKt__StringsJVMKt.startsWith(str4, "LA", false) && !StringsKt__StringsJVMKt.startsWith(str4, "FEmusic_library_privately_owned", false)) {
                    str3 = str4;
                } else if (StringsKt__StringsJVMKt.startsWith(str3, "LA", false) || StringsKt__StringsJVMKt.startsWith(str3, "FEmusic_library_privately_owned", false)) {
                    Timber.Forest.tag("DiscordSvc");
                    ConnectionPool.d(str2);
                    return null;
                }
                Timber.Forest.tag("DiscordSvc");
                ConnectionPool.d(str2, str3);
                try {
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                    LocalPlaylistViewModel$2$page$1 localPlaylistViewModel$2$page$1 = new LocalPlaylistViewModel$2$page$1(str3, continuation, b);
                    c01661.L$0 = artistEntity3;
                    c01661.L$1 = artistEntity4;
                    c01661.label = 1;
                    Object objWithContext = AwaitKt.withContext(defaultIoScheduler, localPlaylistViewModel$2$page$1, c01661);
                    if (objWithContext != coroutineSingletons) {
                        artistEntity = artistEntity4;
                        songById = objWithContext;
                        song2 = artistEntity3;
                    }
                    return coroutineSingletons;
                } catch (Exception unused) {
                    artistEntity3 = artistEntity4;
                    Timber.Forest.tag("DiscordSvc");
                    ConnectionPool.w$1(artistEntity3.name);
                    return null;
                }
            }
            if (i2 == 1) {
                ArtistEntity artistEntity5 = c01661.L$1;
                Song song4 = c01661.L$0;
                ResultKt.throwOnFailure(songById);
                artistEntity = artistEntity5;
                song2 = song4;
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ArtistEntity artistEntity6 = c01661.L$1;
                    ResultKt.throwOnFailure(songById);
                    artistEntity3 = artistEntity6;
                    return (Song) songById;
                }
                ArtistEntity artistEntity7 = c01661.L$1;
                song3 = c01661.L$0;
                ResultKt.throwOnFailure(songById);
                artistEntity2 = artistEntity7;
                MusicDatabase database = getDatabase();
                String str5 = song3.song.id;
                c01661.L$0 = null;
                c01661.L$1 = artistEntity2;
                c01661.label = 3;
                songById = database.$$delegate_0.getSongById(str5, c01661);
                artistEntity3 = artistEntity2;
            }
            ArtistPage artistPage = (ArtistPage) songById;
            String strResize = (artistPage == null || (str = artistPage.artist.thumbnail) == null) ? null : YouTubeUtilsKt.resize(str, new Integer(1080), new Integer(1080));
            if (strResize == null) {
                Timber.Forest.tag("DiscordSvc");
                ConnectionPool.d(artistEntity.name);
                return null;
            }
            Timber.Forest.tag("DiscordSvc");
            ConnectionPool.d(artistEntity.name);
            DefaultScheduler defaultScheduler2 = Dispatchers.Default;
            DefaultIoScheduler defaultIoScheduler2 = DefaultIoScheduler.INSTANCE;
            SyncUtils$createPlaylist$1.AnonymousClass1 anonymousClass1 = new SyncUtils$createPlaylist$1.AnonymousClass1((Object) musicService, (Object) artistEntity, (Object) strResize, continuation, (byte) 7);
            c01661.L$0 = song2;
            c01661.L$1 = artistEntity;
            c01661.label = 2;
            if (AwaitKt.withContext(defaultIoScheduler2, anonymousClass1, c01661) != coroutineSingletons) {
                song3 = song2;
                artistEntity2 = artistEntity;
                MusicDatabase database2 = getDatabase();
                String str52 = song3.song.id;
                c01661.L$0 = null;
                c01661.L$1 = artistEntity2;
                c01661.label = 3;
                songById = database2.$$delegate_0.getSongById(str52, c01661);
                artistEntity3 = artistEntity2;
            }
            return coroutineSingletons;
        } catch (Exception unused2) {
            artistEntity3 = artistEntity;
            Timber.Forest.tag("DiscordSvc");
            ConnectionPool.w$1(artistEntity3.name);
            return null;
        }
    }

    public final void getAutomix(String str) {
        str.getClass();
        if (((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.SimilarContent, Boolean.TRUE)).booleanValue()) {
            if (((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.DisableLoadMoreWhenRepeatAllKey, Boolean.FALSE)).booleanValue()) {
                ExoPlayerImpl exoPlayerImpl = this.player;
                exoPlayerImpl.verifyApplicationThread();
                if (exoPlayerImpl.repeatMode == 2) {
                    return;
                }
            }
            AwaitKt.launch$default(this.scope, CoroutineExtKt.SilentHandler, null, new C01671(str, this, null), 2);
        }
    }

    public final MusicDatabase getDatabase() {
        MusicDatabase musicDatabase = this.database;
        if (musicDatabase != null) {
            return musicDatabase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("database");
        throw null;
    }

    public final SimpleCache getDownloadCache() {
        SimpleCache simpleCache = this.downloadCache;
        if (simpleCache != null) {
            return simpleCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("downloadCache");
        throw null;
    }

    public final SimpleCache getPlayerCache() {
        SimpleCache simpleCache = this.playerCache;
        if (simpleCache != null) {
            return simpleCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("playerCache");
        throw null;
    }

    public final MutableStateFlow getPlayerVolume() {
        StateFlowImpl stateFlowImpl = this.playerVolume;
        if (stateFlowImpl != null) {
            return stateFlowImpl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("playerVolume");
        throw null;
    }

    public final void handleFinalFailure() {
        boolean zBooleanValue = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.AutoSkipNextOnErrorKey, Boolean.FALSE)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.AutoplayKey, Boolean.TRUE)).booleanValue();
        boolean zHasNextMediaItem = this.player.hasNextMediaItem();
        if (zBooleanValue || (zBooleanValue2 && zHasNextMediaItem)) {
            Timber.Forest.tag("MusicService");
            ConnectionPool.d(new Object[0]);
            skipOnError();
        } else {
            Timber.Forest.tag("MusicService");
            ConnectionPool.d(new Object[0]);
            this.player.setPlayWhenReady(false);
        }
    }

    public final void handleForegroundServiceStartNotAllowed(IllegalStateException illegalStateException) {
        ConnectionPool connectionPool;
        Object failure;
        if (illegalStateException != null) {
            connectionPool = Timber.Forest;
            connectionPool.tag("MusicService");
            ConnectionPool.w$1(new Object[0]);
        } else {
            connectionPool = Timber.Forest;
            connectionPool.tag("MusicService");
            ConnectionPool.w(new Object[0]);
        }
        Notification notificationCreateFallbackForegroundNotification = this.latestMediaNotification;
        if (notificationCreateFallbackForegroundNotification == null) {
            notificationCreateFallbackForegroundNotification = createFallbackForegroundNotification();
        }
        if (startForegroundSafely(notificationCreateFallbackForegroundNotification, false)) {
            return;
        }
        ExoPlayerImpl exoPlayerImpl = this.player;
        if (exoPlayerImpl == null) {
            stopSelf();
            return;
        }
        if (exoPlayerImpl.isPlaying()) {
            connectionPool.tag("MusicService");
            ConnectionPool.w(new Object[0]);
            return;
        }
        try {
            pauseAllPlayersAndStopSelf();
            failure = Unit.INSTANCE;
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        if (Result.m1866exceptionOrNullimpl(failure) != null) {
            Timber.Forest.tag("MusicService");
            ConnectionPool.w$1(new Object[0]);
            stopSelf();
        }
    }

    public final void incrementRetryCount(String str) {
        LinkedHashMap linkedHashMap = this.currentMediaIdRetryCount;
        Integer num = (Integer) linkedHashMap.get(str);
        linkedHashMap.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        Timber.Forest.tag("MusicService");
        ConnectionPool.d(new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object markCachedIfFullyDownloaded(String str, ContinuationImpl continuationImpl) {
        C01681 c01681;
        Song song;
        long jLongValue;
        long j;
        String str2;
        if (continuationImpl instanceof C01681) {
            c01681 = (C01681) continuationImpl;
            int i = c01681.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01681.label = i - Integer.MIN_VALUE;
            } else {
                c01681 = new C01681(continuationImpl);
            }
        }
        Object objFirst = c01681.result;
        int i2 = c01681.label;
        byte b = 1;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFirst);
            Flow flowSong = getDatabase().$$delegate_0.song(str);
            c01681.L$0 = str;
            c01681.label = 1;
            objFirst = StateFlowKt.first(flowSong, c01681);
            if (objFirst != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j2 = c01681.J$0;
            song = c01681.L$1;
            String str3 = c01681.L$0;
            ResultKt.throwOnFailure(objFirst);
            str2 = str3;
            j = j2;
            if (getPlayerCache().isCached(0L, j, str2)) {
                getDatabase().query(new SongMenuKt$$ExternalSyntheticLambda75(song, b));
            }
            return unit;
        }
        str = c01681.L$0;
        ResultKt.throwOnFailure(objFirst);
        String str4 = str;
        song = (Song) objFirst;
        if (song != null) {
            SongEntity songEntity = song.song;
            if (songEntity.dateDownload == null && !songEntity.isDownloaded) {
                FormatEntity formatEntity = song.format;
                if (formatEntity != null) {
                    jLongValue = formatEntity.contentLength;
                } else {
                    Long l = new Long(ContentMetadata.getContentLength(getPlayerCache().getContentMetadata(str4)));
                    Long l2 = l.longValue() > 0 ? l : null;
                    if (l2 != null) {
                        jLongValue = l2.longValue();
                    }
                }
                long j3 = jLongValue;
                if (!getPlayerCache().isCached(0L, j3, str4)) {
                    c01681.L$0 = str4;
                    c01681.L$1 = song;
                    c01681.J$0 = j3;
                    c01681.label = 2;
                    if (AwaitKt.delay(1000L, c01681) != coroutineSingletons) {
                        j = j3;
                        str2 = str4;
                        if (getPlayerCache().isCached(0L, j, str2)) {
                        }
                    }
                    return coroutineSingletons;
                }
                getDatabase().query(new SongMenuKt$$ExternalSyntheticLambda75(song, b));
            }
        }
        return unit;
    }

    public final void markSongAsFailed(String str) {
        this.recentlyFailedSongs.add(str);
        this.currentMediaIdRetryCount.remove(str);
        StandaloneCoroutine standaloneCoroutine = this.failedSongsClearJob;
        Continuation continuation = null;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.failedSongsClearJob = AwaitKt.launch$default(this.scope, null, null, new AnonymousClass2((byte) 2, this, continuation), 3);
    }

    @Override // androidx.media3.session.MediaLibraryService, androidx.media3.session.MediaSessionService, androidx.lifecycle.LifecycleService, android.app.Service
    public final IBinder onBind(Intent intent) {
        IBinder iBinderOnBind = super.onBind(intent);
        if (iBinderOnBind != null) {
            return iBinderOnBind;
        }
        this.taskCleared = false;
        return this.binder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03e8  */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60, types: [java.lang.Object] */
    @Override // com.metrolist.music.playback.Hilt_MusicService, androidx.media3.session.MediaSessionService, androidx.lifecycle.LifecycleService, android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate() throws Throwable {
        BitmapLoader dataSourceBitmapLoader;
        byte b;
        AudioQuality audioQuality;
        Object failure;
        Object failure2;
        FileInputStream fileInputStream;
        ObjectInputStream objectInputStream;
        Object failure3;
        Object failure4;
        Object failure5;
        AudioQuality next;
        super.onCreate();
        isRunning = true;
        shutdownDeferred = AwaitKt.CompletableDeferred$default();
        ConnectionPool connectionPool = new ConnectionPool(this);
        synchronized (this.lock) {
            this.listener = connectionPool;
        }
        StateFlowImpl stateFlowImpl = this.playerInitialized;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl.getClass();
        Continuation continuation = null;
        stateFlowImpl.updateState(null, bool);
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(new NotificationChannel("music_channel_01", getString(R.string.music_player), 2));
        }
        if (startForegroundSafely(createFallbackForegroundNotification(), true)) {
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            byte b2 = 0;
            this.startupPrefs = (MutablePreferences) AwaitKt.runBlockingK(DefaultIoScheduler.INSTANCE, new AnonymousClass2(b2, this, continuation));
            MutablePreferences mutablePreferences = this.startupPrefs;
            mutablePreferences.getClass();
            Boolean bool2 = (Boolean) mutablePreferences.get(PreferenceKeysKt.AudioNormalizationKey);
            this.normalizationEnabledCached = bool2 != null ? bool2.booleanValue() : true;
            String str = (String) mutablePreferences.get(PreferenceKeysKt.LoudnessLevelKey);
            LoudnessLevel loudnessLevelValueOf = LoudnessLevel.BALANCED;
            if (str != null) {
                try {
                    loudnessLevelValueOf = LoudnessLevel.valueOf(str);
                } catch (IllegalArgumentException unused) {
                }
            }
            this.loudnessLevelCached = loudnessLevelValueOf;
            ConnectionPool connectionPool2 = Timber.Forest;
            connectionPool2.tag("MusicService");
            Objects.toString(this.loudnessLevelCached);
            ConnectionPool.d(new Object[0]);
            byte b3 = 17;
            DefaultMediaNotificationProvider defaultMediaNotificationProvider = new DefaultMediaNotificationProvider(this, new PathKt$$ExternalSyntheticBUOutline0(b3), "music_channel_01", R.string.music_player);
            defaultMediaNotificationProvider.smallIconResourceId = R.drawable.small_icon;
            Util.postOrRun(this.mainHandler, new TransactionExecutor$$ExternalSyntheticLambda0((Object) this, (Object) new FileLock(defaultMediaNotificationProvider, this), (byte) 14));
            MutablePreferences mutablePreferences2 = this.startupPrefs;
            mutablePreferences2.getClass();
            ExoPlayerImpl exoPlayerImplCreateExoPlayer = createExoPlayer(mutablePreferences2);
            this.player = exoPlayerImplCreateExoPlayer;
            exoPlayerImplCreateExoPlayer.listeners.add(this);
            SleepTimer sleepTimer = new SleepTimer(this.scope, this.player, new DiskLruCache$$ExternalSyntheticLambda0((byte) 23, this));
            this.sleepTimer = sleepTimer;
            this.player.listeners.add(sleepTimer);
            StateFlowImpl stateFlowImpl2 = this.playerInitialized;
            Boolean bool3 = Boolean.TRUE;
            stateFlowImpl2.getClass();
            stateFlowImpl2.updateState(null, bool3);
            connectionPool2.tag("MusicService");
            ConnectionPool.d(new Object[0]);
            Object systemService = getSystemService(ContentType.Audio.TYPE);
            systemService.getClass();
            this.audioManager = (AudioManager) systemService;
            this.audioFocusRequest = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setOnAudioFocusChangeListener(new MusicService$$ExternalSyntheticLambda6(b2, this)).setAcceptsDelayedFocusGain(true).build();
            MediaLibrarySessionCallback mediaLibrarySessionCallback = this.mediaLibrarySessionCallback;
            if (mediaLibrarySessionCallback == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaLibrarySessionCallback");
                throw null;
            }
            mediaLibrarySessionCallback.service = this;
            Class<MusicService> cls = MusicService.class;
            int i = 0;
            int i2 = 0;
            mediaLibrarySessionCallback.toggleLike = new RoomDatabase$closeBarrier$1(i2, this, cls, "toggleLike", "toggleLike()V", i, (byte) 6);
            mediaLibrarySessionCallback.toggleStartRadio = new RoomDatabase$closeBarrier$1(i2, this, cls, "toggleStartRadio", "toggleStartRadio()V", i, (byte) 7);
            mediaLibrarySessionCallback.toggleLibrary = new RoomDatabase$closeBarrier$1(i2, this, cls, "toggleLibrary", "toggleLibrary()V", i, (byte) 8);
            mediaLibrarySessionCallback.addToTargetPlaylist = new RoomDatabase$closeBarrier$1(i2, this, cls, "addToTargetPlaylist", "addToTargetPlaylist()V", i, (byte) 9);
            ExoPlayerImpl exoPlayerImpl = this.player;
            MediaLibrarySessionCallback mediaLibrarySessionCallback2 = this.mediaLibrarySessionCallback;
            if (mediaLibrarySessionCallback2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaLibrarySessionCallback");
                throw null;
            }
            MediaLibraryService.MediaLibrarySession.Builder builder = new MediaLibraryService.MediaLibrarySession.Builder(this, exoPlayerImpl, mediaLibrarySessionCallback2);
            PendingIntent activity = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 67108864);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                coil3.util.UtilsKt.checkArgument(DisplayCompat.isActivity(activity));
            }
            activity.getClass();
            builder.sessionActivity = activity;
            builder.bitmapLoader = new Splitter(this, this.scope);
            coil3.util.UtilsKt.checkState(!builder.buildCalled);
            builder.buildCalled = true;
            Context context = builder.context;
            Object obj = MediaLibraryService.MediaLibrarySession.STATIC_LOCK;
            int iIntValue = ((Integer) MediaLibrarySessionImpl.mediaMetadataBitmapMaxSize.get()).intValue();
            if (i3 < 27) {
                iIntValue = Math.max(iIntValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
            }
            BitmapLoader bitmapLoader = builder.bitmapLoader;
            byte b4 = 9;
            if (bitmapLoader == null) {
                JsonTreeReader jsonTreeReader = new JsonTreeReader(context);
                jsonTreeReader.stackDepth = iIntValue;
                jsonTreeReader.isLenient = true;
                dataSourceBitmapLoader = new DataSourceBitmapLoader(jsonTreeReader);
                builder.bitmapLoader = dataSourceBitmapLoader;
            } else {
                BitmapLoader priorityQueue = new PriorityQueue(bitmapLoader, iIntValue, b4);
                builder.bitmapLoader = priorityQueue;
                dataSourceBitmapLoader = priorityQueue;
            }
            byte b5 = 3;
            if (i3 == 29) {
                AtomicReference atomicReference = MediaLibraryService.MediaLibrarySession.Builder.bitmapSizesToAvoidApi29;
                ImmutableIntArray immutableIntArray = (ImmutableIntArray) atomicReference.get();
                if (immutableIntArray != null) {
                    b = 6;
                } else {
                    Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                    Point point = new Point();
                    defaultDisplay.getSize(point);
                    Point point2 = new Point();
                    defaultDisplay.getRealSize(point2);
                    b = 6;
                    int i4 = point2.y;
                    int i5 = point2.x;
                    Point point3 = new Point(i4 - (i5 - point.x), i5 - (i4 - point.y));
                    ImmutableIntArray immutableIntArray2 = new ImmutableIntArray(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)});
                    atomicReference.set(immutableIntArray2);
                    immutableIntArray = immutableIntArray2;
                }
                BitmapLoader splitter = new Splitter(dataSourceBitmapLoader, immutableIntArray, b5);
                builder.bitmapLoader = splitter;
                dataSourceBitmapLoader = splitter;
            } else {
                b = 6;
            }
            builder.bitmapLoader = new CallbackWrapper((byte) 26, (Object) dataSourceBitmapLoader);
            this.mediaSession = new MediaLibraryService.MediaLibrarySession(builder.context, builder.id, builder.player, builder.sessionActivity, builder.customLayout, builder.mediaButtonPreferences, builder.commandButtonsForMediaItems, builder.callback, builder.tokenExtras, builder.sessionExtras, builder.bitmapLoader, builder.playIfSuppressed, builder.isPeriodicPositionUpdateEnabled, builder.libraryErrorReplicationMode);
            ExoPlayerImpl exoPlayerImpl2 = this.player;
            MutablePreferences mutablePreferences3 = this.startupPrefs;
            mutablePreferences3.getClass();
            Integer num = (Integer) mutablePreferences3.get(PreferenceKeysKt.RepeatModeKey);
            exoPlayerImpl2.setRepeatMode(num != null ? num.intValue() : 0);
            MutablePreferences mutablePreferences4 = this.startupPrefs;
            mutablePreferences4.getClass();
            Boolean bool4 = (Boolean) mutablePreferences4.get(PreferenceKeysKt.RememberShuffleAndRepeatKey);
            if (bool4 != null ? bool4.booleanValue() : true) {
                ExoPlayerImpl exoPlayerImpl3 = this.player;
                MutablePreferences mutablePreferences5 = this.startupPrefs;
                mutablePreferences5.getClass();
                Boolean bool5 = (Boolean) mutablePreferences5.get(PreferenceKeysKt.ShuffleModeKey);
                exoPlayerImpl3.setShuffleModeEnabled(bool5 != null ? bool5.booleanValue() : false);
            }
            SessionToken sessionToken = new SessionToken(this, new ComponentName(this, (Class<?>) MusicService.class));
            Bundle bundle = Bundle.EMPTY;
            CueDecoder cueDecoder = new CueDecoder(b3);
            Looper currentOrMainLooper = Util.getCurrentOrMainLooper();
            MediaControllerHolder mediaControllerHolder = new MediaControllerHolder(currentOrMainLooper);
            byte b6 = 3;
            Util.postOrRun(new Handler(currentOrMainLooper), new MediaControllerHolder$$ExternalSyntheticLambda0(mediaControllerHolder, new MediaController(this, sessionToken, bundle, cueDecoder, currentOrMainLooper, mediaControllerHolder, sessionToken.impl.isLegacySession() ? new CallbackWrapper((byte) 26, (Object) new DataSourceBitmapLoader(new JsonTreeReader(this))) : null), (byte) 1));
            this.controllerFuture = mediaControllerHolder;
            mediaControllerHolder.addListener(new MusicService$$ExternalSyntheticLambda0(this, (byte) 2), DirectExecutor.INSTANCE);
            Object systemService2 = getSystemService((Class<Object>) ConnectivityManager.class);
            systemService2.getClass();
            this.connectivityManager = (ConnectivityManager) systemService2;
            this.connectivityObserver = new NetworkConnectivityObserver(this);
            PowerManager powerManager = (PowerManager) getSystemService(PowerManager.class);
            this.isScreenOff = (powerManager == null || powerManager.isInteractive()) ? false : true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            registerReceiver(this.screenStateReceiver, intentFilter);
            AudioManager audioManager = this.audioManager;
            if (audioManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioManager");
                throw null;
            }
            audioManager.registerAudioDeviceCallback(this.audioDeviceCallback, null);
            MutablePreferences mutablePreferences6 = this.startupPrefs;
            mutablePreferences6.getClass();
            String str2 = (String) mutablePreferences6.get(PreferenceKeysKt.AudioQualityKey);
            byte b7 = 5;
            if (str2 == null) {
                audioQuality = AudioQuality.AUTO;
            } else {
                if (str2.equals("VERY_HIGH")) {
                    audioQuality = AudioQuality.HIGH;
                } else {
                    EnumEntriesList enumEntriesList = AudioQuality.$ENTRIES;
                    enumEntriesList.getClass();
                    UIntArray.Iterator iterator = new UIntArray.Iterator((byte) 5, enumEntriesList);
                    while (true) {
                        if (!iterator.hasNext()) {
                            next = 0;
                            break;
                        } else {
                            next = iterator.next();
                            if (Intrinsics.areEqual(((AudioQuality) next).name(), str2)) {
                                break;
                            }
                        }
                    }
                    audioQuality = next;
                }
                if (audioQuality == null) {
                }
            }
            this.audioQuality = audioQuality;
            MutablePreferences mutablePreferences7 = this.startupPrefs;
            mutablePreferences7.getClass();
            Float f = (Float) mutablePreferences7.get(PreferenceKeysKt.PlayerVolumeKey);
            this.playerVolume = StateFlowKt.MutableStateFlow(Float.valueOf(UuidKt.coerceIn(f != null ? f.floatValue() : 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)));
            if (((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.EnableGoogleCastKey, Boolean.TRUE)).booleanValue()) {
                try {
                    this.castConnectionHandler = new CastConnectionHandler(this, this.scope, this);
                    Timber.Forest.getClass();
                    ConnectionPool.d(new Object[0]);
                } catch (Exception unused2) {
                    Timber.Forest.getClass();
                    ConnectionPool.e$1(new Object[0]);
                }
            }
            ImageLoader$Builder imageLoader$Builder = this.lyricsHelper;
            if (imageLoader$Builder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lyricsHelper");
                throw null;
            }
            Continuation continuation2 = null;
            CoroutineExtKt.collectLatest((Flow) imageLoader$Builder.memoryCacheLazy, this.scope, new App$Companion$forgetAccount$2(2, continuation2, (byte) 9));
            AwaitKt.launch$default(this.scope, null, null, new AnonymousClass2(b3, this, continuation2), 3);
            AwaitKt.launch$default(this.scope, null, null, new AnonymousClass2(b6, this, continuation2), 3);
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ref$BooleanRef.element = true;
            byte b8 = 19;
            AwaitKt.launch$default(this.scope, null, null, new App.C01391(this, ref$BooleanRef, continuation2, b8), 3);
            byte b9 = 4;
            byte b10 = 10;
            Continuation continuation3 = null;
            CoroutineExtKt.collectLatest(new DownloadUtil$getDownload$$inlined$map$1(new Flow[]{getPlayerVolume(), this.isMuted, this.sleepTimerVolumeMultiplier, this.audioFocusVolumeMultiplier}, new AnonymousClass12(null), b10), this.scope, new AnonymousClass13(this, (Continuation) null));
            byte b11 = 0;
            CoroutineExtKt.collect(StateFlowKt.debounce(getPlayerVolume(), 1000L), this.scope, new AnonymousClass14(this, continuation3, b11));
            CoroutineExtKt.collect(StateFlowKt.debounce(this.currentSong, 1000L), this.scope, new AnonymousClass15(b11, this, continuation3));
            Continuation continuation4 = null;
            CoroutineExtKt.collectLatest(new FlowKt__ZipKt$combine$$inlined$unsafeFlow$1(StateFlowKt.distinctUntilChangedBy$FlowKt__DistinctKt(this.currentMediaMetadata, new DatabaseDao_Impl$$ExternalSyntheticLambda7((byte) 28), StateFlowKt.defaultAreEquivalent), StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(this).getData(), b7)), new DataStoreImpl$data$1$5(b6, continuation4, (byte) 2), (byte) 0), this.scope, new AnonymousClass19(this, null));
            CoroutineExtKt.collectLatest(StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(this).getData(), b)), this.scope, new AnonymousClass21((byte) 0, this, continuation4));
            byte b12 = 7;
            byte b13 = 8;
            Continuation continuation5 = null;
            CoroutineExtKt.collectLatest(StateFlowKt.combine(this.currentFormat, StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(this).getData(), b12)), StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(this).getData(), b13)), new AnonymousClass24(b9, continuation5, (byte) 0)), this.scope, new AnonymousClass21((byte) 1, this, continuation5));
            CoroutineExtKt.collectLatest(StateFlowKt.distinctUntilChanged(new FlowKt__ZipKt$combine$$inlined$unsafeFlow$1(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(this).getData(), (byte) 9), new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(this).getData(), b10), new AnonymousClass28(3, null), (byte) 0)), this.scope, new AnonymousClass2(b9, this, continuation5));
            Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
            ref$BooleanRef2.element = true;
            byte b14 = 11;
            CoroutineExtKt.collectLatest(StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(this).getData(), b14)), this.scope, new DownloadUtil.AnonymousClass2(ref$BooleanRef2, this, null, b8));
            DiscordRpcManager discordRpcManager = DiscordRpcManager.INSTANCE;
            if (!discordRpcManager.isInitialized()) {
                discordRpcManager.init(this);
            }
            byte b15 = 12;
            Continuation continuation6 = null;
            CoroutineExtKt.collect(StateFlowKt.distinctUntilChanged(StateFlowKt.debounce(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(this).getData(), b15), 300L)), this.scope, new AnonymousClass2(b7, this, continuation6));
            CoroutineExtKt.collectLatest(discordRpcManager.getAccessTokenFlow(), this.scope, new AnonymousClass21((byte) 2, this, continuation6));
            AwaitKt.launch$default(this.scope, null, null, new AnonymousClass2((byte) 6, this, continuation6), 3);
            AwaitKt.launch$default(this.scope, null, null, new AnonymousClass2(b12, this, continuation6), 3);
            AwaitKt.launch$default(this.scope, null, null, new AnonymousClass37((byte) 0, this, continuation6), 3);
            byte b16 = 13;
            CoroutineExtKt.collect(StateFlowKt.distinctUntilChanged(StateFlowKt.debounce(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(this).getData(), b16), 300L)), this.scope, new AnonymousClass2(b13, this, continuation6));
            CoroutineExtKt.collectLatest(StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(this).getData(), (byte) 2)), this.scope, new AnonymousClass2((byte) 9, this, continuation6));
            CoroutineExtKt.collect(StateFlowKt.distinctUntilChanged(new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(this).getData(), b6)), this.scope, new AnonymousClass21(b6, this, continuation6));
            SyncUtils$special$$inlined$map$1 syncUtils$special$$inlined$map$1 = new SyncUtils$special$$inlined$map$1(UtilsKt.getDataStore(this).getData(), b9);
            ListenTogetherManager listenTogetherManager = this.listenTogetherManager;
            if (listenTogetherManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listenTogetherManager");
                throw null;
            }
            CoroutineExtKt.collect(StateFlowKt.distinctUntilChanged(new FlowKt__ZipKt$combine$$inlined$unsafeFlow$1(syncUtils$special$$inlined$map$1, listenTogetherManager.roomState, new AnonymousClass45(3, null), (byte) 0)), this.scope, new AnonymousClass21(b9, this, continuation6));
            AwaitKt.launch$default(this.scope, null, null, new AnonymousClass2(b10, this, continuation6), 3);
            AwaitKt.launch$default(this.scope, null, null, new AnonymousClass2(b14, this, continuation6), 3);
            AwaitKt.launch$default(this.scope, null, null, new AnonymousClass2(b15, this, continuation6), 3);
            AwaitKt.launch$default(this.scope, null, null, new AnonymousClass2(b16, this, continuation6), 3);
            AwaitKt.launch$default(this.scope, null, null, new AnonymousClass2((byte) 14, this, continuation6), 3);
            AwaitKt.launch$default(this.scope, null, null, new AnonymousClass2((byte) 15, this, continuation6), 3);
            AwaitKt.launch$default(this.scope, null, null, new AnonymousClass2((byte) 16, this, continuation6), 3);
            MutablePreferences mutablePreferences8 = this.startupPrefs;
            mutablePreferences8.getClass();
            Boolean bool6 = (Boolean) mutablePreferences8.get(PreferenceKeysKt.PersistentQueueKey);
            if (bool6 != null ? bool6.booleanValue() : true) {
                File filesDir = getFilesDir();
                filesDir.getClass();
                File fileResolve = FilesKt.resolve(filesDir, "persistent_queue.data");
                if (fileResolve.exists()) {
                    try {
                        fileInputStream = new FileInputStream(fileResolve);
                        try {
                            objectInputStream = new ObjectInputStream(fileInputStream);
                            try {
                                Object object = objectInputStream.readObject();
                                object.getClass();
                                Object obj2 = (PersistQueue) object;
                                objectInputStream.close();
                                fileInputStream.close();
                                failure = obj2;
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Throwable th) {
                        failure = new Result.Failure(th);
                    }
                    if (!(failure instanceof Result.Failure)) {
                        try {
                            failure2 = AwaitKt.launch$default(this.scope, null, null, new DataStoreKt$get$2(this, EntryPoints.toQueue((PersistQueue) failure), null, b9), 3);
                        } catch (Throwable th2) {
                            failure2 = new Result.Failure(th2);
                        }
                        if (Result.m1866exceptionOrNullimpl(failure2) != null) {
                            Timber.Forest.tag("MusicService");
                            ConnectionPool.w$1(new Object[0]);
                            clearPersistedQueueFiles();
                        }
                    }
                    if (Result.m1866exceptionOrNullimpl(failure) != null) {
                        Timber.Forest.tag("MusicService");
                        ConnectionPool.w$1(new Object[0]);
                        clearPersistedQueueFiles();
                    }
                }
                File filesDir2 = getFilesDir();
                filesDir2.getClass();
                File fileResolve2 = FilesKt.resolve(filesDir2, "persistent_automix.data");
                if (fileResolve2.exists()) {
                    try {
                        fileInputStream = new FileInputStream(fileResolve2);
                        try {
                            objectInputStream = new ObjectInputStream(fileInputStream);
                            try {
                                Object object2 = objectInputStream.readObject();
                                object2.getClass();
                                Object obj3 = (PersistQueue) object2;
                                objectInputStream.close();
                                fileInputStream.close();
                                failure3 = obj3;
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    } catch (Throwable th3) {
                        failure3 = new Result.Failure(th3);
                    }
                    if (!(failure3 instanceof Result.Failure)) {
                        PersistQueue persistQueue = (PersistQueue) failure3;
                        try {
                            StateFlowImpl stateFlowImpl3 = this.automixItems;
                            List<MediaMetadata> items = persistQueue.getItems();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
                            Iterator it = items.iterator();
                            while (it.hasNext()) {
                                arrayList.add(UuidKt.toMediaItem((MediaMetadata) it.next()));
                            }
                            stateFlowImpl3.getClass();
                            stateFlowImpl3.updateState(null, arrayList);
                            failure4 = Unit.INSTANCE;
                        } catch (Throwable th4) {
                            failure4 = new Result.Failure(th4);
                        }
                        if (Result.m1866exceptionOrNullimpl(failure4) != null) {
                            Timber.Forest.tag("MusicService");
                            ConnectionPool.w$1(new Object[0]);
                            clearPersistedQueueFiles();
                        }
                    }
                    if (Result.m1866exceptionOrNullimpl(failure3) != null) {
                        Timber.Forest.tag("MusicService");
                        ConnectionPool.w$1(new Object[0]);
                        clearPersistedQueueFiles();
                    }
                }
                File filesDir3 = getFilesDir();
                filesDir3.getClass();
                File fileResolve3 = FilesKt.resolve(filesDir3, "persistent_player_state.data");
                if (fileResolve3.exists()) {
                    try {
                        fileInputStream = new FileInputStream(fileResolve3);
                        try {
                            objectInputStream = new ObjectInputStream(fileInputStream);
                            try {
                                Object object3 = objectInputStream.readObject();
                                object3.getClass();
                                failure5 = (PersistPlayerState) object3;
                                objectInputStream.close();
                                fileInputStream.close();
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    } catch (Throwable th5) {
                        failure5 = new Result.Failure(th5);
                    }
                    if (!(failure5 instanceof Result.Failure)) {
                        AwaitKt.launch$default(this.scope, null, null, new App.C01391(this, (PersistPlayerState) failure5, null, (byte) 20), 3);
                    }
                    if (Result.m1866exceptionOrNullimpl(failure5) != null) {
                        Timber.Forest.tag("MusicService");
                        ConnectionPool.w$1(new Object[0]);
                        clearPersistedQueueFiles();
                    }
                }
            }
            Continuation continuation7 = null;
            AwaitKt.launch$default(this.scope, null, null, new AnonymousClass37((byte) 1, this, continuation7), 3);
            AwaitKt.launch$default(this.scope, null, null, new AnonymousClass37((byte) 2, this, continuation7), 3);
        }
    }

    @Override // androidx.media3.session.MediaSessionService, androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() throws Throwable {
        isRunning = false;
        ExoPlayerImpl exoPlayerImpl = this.player;
        Continuation continuation = null;
        if (exoPlayerImpl == null) {
            try {
                AwaitKt.cancel(this.scope, (CancellationException) null);
            } catch (Exception unused) {
            }
            super.onDestroy();
            shutdownDeferred.makeCompleting$kotlinx_coroutines_core(Unit.INSTANCE);
            return;
        }
        MediaItem currentMediaItem = exoPlayerImpl.getCurrentMediaItem();
        MediaMetadata metadata = currentMediaItem != null ? UuidKt.getMetadata(currentMediaItem) : null;
        if (metadata != null && metadata.isEpisode && this.player.getCurrentPosition() > 0) {
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            AwaitKt.runBlockingK(DefaultIoScheduler.INSTANCE, new DownloadUtil.AnonymousClass2(this, metadata, continuation, (byte) 20));
        }
        try {
            unregisterReceiver(this.screenStateReceiver);
        } catch (Exception unused2) {
        }
        AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            throw null;
        }
        audioManager.unregisterAudioDeviceCallback(this.audioDeviceCallback);
        if (((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.PersistentQueueKey, Boolean.TRUE)).booleanValue()) {
            saveQueueToDisk();
            savePlayerStateToDisk();
        }
        this.screenOffHandler.removeCallbacks(this.screenOffTimeout);
        this.screenOffHandler.removeCallbacks(this.pauseTimeout);
        DiscordRpcManager discordRpcManager = DiscordRpcManager.INSTANCE;
        if (discordRpcManager.isReady()) {
            Timber.Forest.tag("DiscordSvc");
            ConnectionPool.i(new Object[0]);
            discordRpcManager.disconnect();
        }
        discordRpcManager.destroy();
        NetworkConnectivityObserver networkConnectivityObserver = this.connectivityObserver;
        if (networkConnectivityObserver == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectivityObserver");
            throw null;
        }
        networkConnectivityObserver.connectivityManager.unregisterNetworkCallback(networkConnectivityObserver.networkCallback);
        abandonAudioFocus();
        closeAudioEffectSession(null);
        MediaLibrarySessionCallback mediaLibrarySessionCallback = this.mediaLibrarySessionCallback;
        if (mediaLibrarySessionCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaLibrarySessionCallback");
            throw null;
        }
        AwaitKt.cancel(mediaLibrarySessionCallback.scope, (CancellationException) null);
        MediaLibraryService.MediaLibrarySession mediaLibrarySession = this.mediaSession;
        if (mediaLibrarySession != null) {
            try {
                synchronized (MediaLibraryService.MediaLibrarySession.STATIC_LOCK) {
                    MediaLibraryService.MediaLibrarySession.SESSION_ID_TO_SESSION_MAP.remove(mediaLibrarySession.impl.sessionId);
                }
                mediaLibrarySession.impl.release();
            } catch (Exception unused3) {
            }
        }
        PlayerMessage playerMessage = this.crossfadeMessage;
        if (playerMessage != null) {
            playerMessage.cancel();
        }
        this.crossfadeMessage = null;
        StandaloneCoroutine standaloneCoroutine = this.crossfadeJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.crossfadeJob = null;
        ExoPlayerImpl exoPlayerImpl2 = this.secondaryPlayer;
        if (exoPlayerImpl2 != null) {
            exoPlayerImpl2.removeListener(this.secondaryPlayerListener);
            releaseExoPlayer(exoPlayerImpl2);
        }
        this.secondaryPlayer = null;
        ExoPlayerImpl exoPlayerImpl3 = this.fadingPlayer;
        if (exoPlayerImpl3 != null) {
            releaseExoPlayer(exoPlayerImpl3);
        }
        this.fadingPlayer = null;
        this.isCrossfading = false;
        this.player.removeListener(this);
        SleepTimer sleepTimer = this.sleepTimer;
        if (sleepTimer != null) {
            this.player.removeListener(sleepTimer);
        }
        StandaloneCoroutine standaloneCoroutine2 = this.initialBufferRecoveryJob;
        if (standaloneCoroutine2 != null) {
            standaloneCoroutine2.cancel(null);
        }
        MediaControllerHolder mediaControllerHolder = this.controllerFuture;
        if (mediaControllerHolder != null) {
            MediaController.releaseFuture(mediaControllerHolder);
        }
        this.controllerFuture = null;
        releaseExoPlayer(this.player);
        AwaitKt.cancel(this.scope, (CancellationException) null);
        super.onDestroy();
        shutdownDeferred.makeCompleting$kotlinx_coroutines_core(Unit.INSTANCE);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onDeviceVolumeChanged(int i, boolean z) {
        boolean zBooleanValue = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.PauseOnMute, Boolean.FALSE)).booleanValue();
        if ((i == 0 || z) && zBooleanValue) {
            if (this.player.isPlaying()) {
                this.wasPlayingBeforeVolumeMute = true;
                this.isPausedByVolumeMute = true;
                this.player.setPlayWhenReady(false);
                return;
            }
            return;
        }
        if (i <= 0 || z || !zBooleanValue || !this.wasPlayingBeforeVolumeMute || this.player.isPlaying()) {
            return;
        }
        CastConnectionHandler castConnectionHandler = this.castConnectionHandler;
        if (castConnectionHandler == null || !((Boolean) castConnectionHandler.isCasting.getValue()).booleanValue()) {
            this.wasPlayingBeforeVolumeMute = false;
            this.isPausedByVolumeMute = false;
            this.player.setPlayWhenReady(true);
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onEvents(Player player, Player.Events events) {
        ScrobbleManager scrobbleManager;
        boolean z;
        player.getClass();
        byte b = 1;
        Continuation continuation = null;
        if (events.flags.containsAny(4, 5)) {
            scheduleCrossfade();
            if ((player.getPlaybackState() == 2 || player.getPlaybackState() == 3) && player.getPlayWhenReady()) {
                if (this.hasAudioFocus) {
                    z = true;
                } else {
                    AudioFocusRequest audioFocusRequest = this.audioFocusRequest;
                    if (audioFocusRequest != null) {
                        AudioManager audioManager = this.audioManager;
                        if (audioManager == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
                            throw null;
                        }
                        z = audioManager.requestAudioFocus(audioFocusRequest) == 1;
                        this.hasAudioFocus = z;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    openAudioEffectSession();
                }
            } else if (player.getPlaybackState() == 1) {
                closeAudioEffectSession(null);
            }
        }
        if (events.flags.containsAny(0, 11)) {
            this.currentMediaMetadata.setValue(IntMath.getCurrentMetadata(player));
        }
        if (events.flags.containsAny(7)) {
            updateWidgetUI$default(this, player.isPlaying());
            if (player.isPlaying()) {
                this.discordIntentionalDisconnect = false;
                this.screenOffHandler.removeCallbacks(this.screenOffTimeout);
                this.screenOffHandler.removeCallbacks(this.pauseTimeout);
                startWidgetUpdates();
            } else {
                StandaloneCoroutine standaloneCoroutine = this.widgetUpdateJob;
                if (standaloneCoroutine != null) {
                    standaloneCoroutine.cancel(null);
                }
                this.widgetUpdateJob = null;
                boolean z2 = this.isScreenOff;
                Handler handler = this.screenOffHandler;
                if (z2) {
                    handler.removeCallbacks(this.screenOffTimeout);
                    this.screenOffHandler.postDelayed(this.screenOffTimeout, 600000L);
                } else {
                    handler.postDelayed(this.pauseTimeout, 60000L);
                }
            }
        }
        if (events.flags.containsAny(1, 7)) {
            syncDiscordState();
        }
        if (!events.flags.containsAny(7) || (scrobbleManager = this.scrobbleManager) == null) {
            return;
        }
        boolean zIsPlaying = player.isPlaying();
        MediaMetadata currentMetadata = IntMath.getCurrentMetadata(player);
        Long lValueOf = Long.valueOf(player.getDuration());
        if (currentMetadata == null) {
            return;
        }
        if (zIsPlaying) {
            if (!scrobbleManager.songStarted) {
                scrobbleManager.onSongStart(currentMetadata, lValueOf);
                return;
            }
            if (scrobbleManager.scrobbleRemainingMillis <= 0) {
                return;
            }
            StandaloneCoroutine standaloneCoroutine2 = scrobbleManager.scrobbleJob;
            if (standaloneCoroutine2 != null) {
                standaloneCoroutine2.cancel(null);
            }
            scrobbleManager.scrobbleTimerStartedAt = System.currentTimeMillis();
            scrobbleManager.scrobbleJob = AwaitKt.launch$default(scrobbleManager.scope, null, null, new ScrobbleManager$scrobbleSong$1(scrobbleManager, currentMetadata, continuation, b), 3);
            return;
        }
        StandaloneCoroutine standaloneCoroutine3 = scrobbleManager.scrobbleJob;
        if (standaloneCoroutine3 != null) {
            standaloneCoroutine3.cancel(null);
        }
        if (scrobbleManager.scrobbleTimerStartedAt != 0) {
            long jCurrentTimeMillis = scrobbleManager.scrobbleRemainingMillis - (System.currentTimeMillis() - scrobbleManager.scrobbleTimerStartedAt);
            scrobbleManager.scrobbleRemainingMillis = jCurrentTimeMillis;
            if (jCurrentTimeMillis < 0) {
                scrobbleManager.scrobbleRemainingMillis = 0L;
            }
            scrobbleManager.scrobbleTimerStartedAt = 0L;
        }
    }

    @Override // androidx.media3.session.MediaLibraryService, androidx.media3.session.MediaSessionService
    /* renamed from: onGetSession$1 */
    public final MediaLibraryService.MediaLibrarySession onGetSession(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        if (!Intrinsics.areEqual(mediaSession$ControllerInfo.remoteUserInfo.impl.packageName, getPackageName())) {
            this.taskCleared = false;
        }
        return this.mediaSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0128  */
    @Override // androidx.media3.common.Player.Listener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMediaItemTransition(int i, MediaItem mediaItem) {
        String str;
        MediaMetadata metadata;
        ScrobbleManager scrobbleManager;
        int i2;
        Continuation continuation = null;
        if ((i == 0 || i == 1) && (str = this.lastTransitionedMediaId) != null) {
            ContextScope contextScope = this.scope;
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            AwaitKt.launch$default(contextScope, DefaultIoScheduler.INSTANCE, null, new MusicService$handleAlarmTrigger$2(this, str, continuation, (byte) 8), 2);
        }
        this.lastTransitionedMediaId = mediaItem != null ? mediaItem.mediaId : null;
        StandaloneCoroutine standaloneCoroutine = this.initialBufferRecoveryJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.initialBufferRecoveryJob = null;
        this.initialBufferRecoveryAttemptedMediaId = null;
        StandaloneCoroutine standaloneCoroutine2 = this.retryJob;
        if (standaloneCoroutine2 != null) {
            standaloneCoroutine2.cancel(null);
        }
        this.retryJob = null;
        updateInitialBufferRecovery(this.player.getPlaybackState());
        String str2 = this.previousEpisodeId;
        if (str2 != null) {
            long j = this.previousEpisodePosition;
            if (j > 0) {
                saveEpisodePosition(j, str2);
            }
        }
        this.previousEpisodeId = null;
        this.previousEpisodePosition = 0L;
        MediaMetadata metadata2 = mediaItem != null ? UuidKt.getMetadata(mediaItem) : null;
        if (metadata2 != null && metadata2.isEpisode) {
            this.previousEpisodeId = metadata2.id;
            AwaitKt.launch$default(this.scope, null, null, new App.C01391(this, metadata2, continuation, (byte) 21), 3);
        }
        if (i == 1) {
            ExoPlayerImpl exoPlayerImpl = this.player;
            exoPlayerImpl.verifyApplicationThread();
            if (exoPlayerImpl.repeatMode == 1 && (i2 = this.previousMediaItemIndex) != -1 && i2 != this.player.getCurrentMediaItemIndex()) {
                this.player.seekTo(this.previousMediaItemIndex, 0L, false);
            }
        }
        this.previousMediaItemIndex = this.player.getCurrentMediaItemIndex();
        this.lastPlaybackSpeed = -1.0f;
        setupAudioNormalization();
        ScrobbleManager scrobbleManager2 = this.scrobbleManager;
        if (scrobbleManager2 != null) {
            StandaloneCoroutine standaloneCoroutine3 = scrobbleManager2.scrobbleJob;
            if (standaloneCoroutine3 != null) {
                standaloneCoroutine3.cancel(null);
            }
            scrobbleManager2.scrobbleJob = null;
            scrobbleManager2.scrobbleRemainingMillis = 0L;
            scrobbleManager2.songStarted = false;
        }
        if (this.player.getPlayWhenReady() && this.player.getPlaybackState() == 3 && (scrobbleManager = this.scrobbleManager) != null) {
            scrobbleManager.onSongStart(IntMath.getCurrentMetadata(this.player), Long.valueOf(this.player.getDuration()));
        }
        CastConnectionHandler castConnectionHandler = this.castConnectionHandler;
        if (castConnectionHandler != null && ((Boolean) castConnectionHandler.isCasting.getValue()).booleanValue() && mediaItem != null && (metadata = UuidKt.getMetadata(mediaItem)) != null && this.castConnectionHandler != null) {
            metadata.id.getClass();
        }
        if (this.cachedAutoLoadMore && i != 0 && this.player.getMediaItemCount() - this.player.getCurrentMediaItemIndex() <= 5 && this.currentQueue.hasNextPage()) {
            if (this.cachedDisableLoadMoreWhenRepeatAll) {
                ExoPlayerImpl exoPlayerImpl2 = this.player;
                exoPlayerImpl2.verifyApplicationThread();
                if (exoPlayerImpl2.repeatMode != 2) {
                    AwaitKt.launch$default(this.scope, CoroutineExtKt.SilentHandler, null, new AnonymousClass2((byte) 19, this, continuation), 2);
                }
            }
        }
        if (this.cachedPersistentQueue) {
            saveQueueToDisk();
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayWhenReadyChanged(int i, boolean z) {
        CastConnectionHandler castConnectionHandler;
        if (z && (castConnectionHandler = this.castConnectionHandler) != null && ((Boolean) castConnectionHandler.isCasting.getValue()).booleanValue()) {
            this.player.setPlayWhenReady(false);
            return;
        }
        if (i == 1) {
            if (z) {
                this.isPausedByVolumeMute = false;
            }
            if (!z && !this.isPausedByVolumeMute) {
                this.wasPlayingBeforeVolumeMute = false;
            }
        }
        if (!z) {
            MediaItem currentMediaItem = this.player.getCurrentMediaItem();
            MediaMetadata metadata = currentMediaItem != null ? UuidKt.getMetadata(currentMediaItem) : null;
            if (metadata != null && metadata.isEpisode && this.player.getCurrentPosition() > 0) {
                saveEpisodePosition(this.player.getCurrentPosition(), metadata.id);
                this.previousEpisodePosition = this.player.getCurrentPosition();
            }
        }
        if (z) {
            applyCachedAudioNormalizationNow();
        }
        updateInitialBufferRecovery(this.player.getPlaybackState());
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        playbackParameters.getClass();
        float f = playbackParameters.speed;
        if (f == this.lastPlaybackSpeed) {
            return;
        }
        Timber.Forest.tag("DiscordSvc");
        ConnectionPool.d(Float.valueOf(this.lastPlaybackSpeed), Float.valueOf(f));
        this.lastPlaybackSpeed = f;
        DiscordRpcManager.INSTANCE.notifySettingsChanged();
        AwaitKt.launch$default(this.scope, null, null, new AnonymousClass2((byte) 20, this, null), 3);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(int i) {
        ScrobbleManager scrobbleManager;
        String str;
        String str2;
        updateInitialBufferRecovery(i);
        Continuation continuation = null;
        if (i == 4) {
            MediaItem currentMediaItem = this.player.getCurrentMediaItem();
            if (currentMediaItem != null && (str2 = currentMediaItem.mediaId) != null) {
                ContextScope contextScope = this.scope;
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                AwaitKt.launch$default(contextScope, DefaultIoScheduler.INSTANCE, null, new MusicService$handleAlarmTrigger$2(this, str2, continuation, (byte) 9), 2);
            }
            SleepTimer sleepTimer = this.sleepTimer;
            if (sleepTimer == null) {
                return;
            }
            if (sleepTimer.isActive() && sleepTimer.getPauseWhenSongEnd()) {
                return;
            }
            ExoPlayerImpl exoPlayerImpl = this.player;
            exoPlayerImpl.verifyApplicationThread();
            int i2 = exoPlayerImpl.repeatMode;
            if (this.player.getPlayWhenReady() && i2 == 2 && this.player.getMediaItemCount() > 0) {
                this.player.seekTo(0, 0L, false);
                this.player.prepare();
                this.player.setPlayWhenReady(true);
                return;
            }
            if (this.player.getPlayWhenReady() && i2 == 1) {
                ExoPlayerImpl exoPlayerImpl2 = this.player;
                exoPlayerImpl2.seekTo(exoPlayerImpl2.getCurrentMediaItemIndex(), 0L, false);
                this.player.prepare();
                this.player.setPlayWhenReady(true);
                return;
            }
            if (this.player.getPlayWhenReady() && this.cachedAutoplay && this.player.hasNextMediaItem()) {
                this.player.seekToNextMediaItem();
                this.player.prepare();
                CastConnectionHandler castConnectionHandler = this.castConnectionHandler;
                if (castConnectionHandler == null || !((Boolean) castConnectionHandler.isCasting.getValue()).booleanValue()) {
                    this.player.setPlayWhenReady(true);
                }
            }
        }
        if (this.cachedPersistentQueue && !this.isSilenceSkipping) {
            saveQueueToDisk();
        }
        if (i == 3) {
            this.consecutivePlaybackErr = 0;
            this.retryCount = 0;
            StateFlowImpl stateFlowImpl = this.waitingForNetworkConnection;
            Boolean bool = Boolean.FALSE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, bool);
            StandaloneCoroutine standaloneCoroutine = this.retryJob;
            if (standaloneCoroutine != null) {
                standaloneCoroutine.cancel(null);
            }
            MediaItem currentMediaItem2 = this.player.getCurrentMediaItem();
            if (currentMediaItem2 != null && (str = currentMediaItem2.mediaId) != null) {
                this.currentMediaIdRetryCount.remove(str);
                this.recentlyFailedSongs.remove(str);
                Timber.Forest.tag("MusicService");
                ConnectionPool.d(new Object[0]);
            }
            scheduleCrossfade();
        }
        if ((i == 1 || i == 4) && (scrobbleManager = this.scrobbleManager) != null) {
            StandaloneCoroutine standaloneCoroutine2 = scrobbleManager.scrobbleJob;
            if (standaloneCoroutine2 != null) {
                standaloneCoroutine2.cancel(null);
            }
            scrobbleManager.scrobbleJob = null;
            scrobbleManager.scrobbleRemainingMillis = 0L;
            scrobbleManager.songStarted = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x0263, code lost:
    
        if (r1.errorCode == 2001) goto L175;
     */
    @Override // androidx.media3.common.Player.Listener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPlayerError(PlaybackException playbackException) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        playbackException.getClass();
        int i = playbackException.errorCode;
        byte b = 0;
        if (!((Boolean) this.playerInitialized.getValue()).booleanValue()) {
            Timber.Forest.tag("MusicService");
            ConnectionPool.e$1(new Object[0]);
            return;
        }
        MediaItem currentMediaItem = this.player.getCurrentMediaItem();
        Continuation continuation = null;
        String str = currentMediaItem != null ? currentMediaItem.mediaId : null;
        String strClientName = str != null ? this.songUrlCache.clientName(str) : null;
        ConnectionPool connectionPool = Timber.Forest;
        connectionPool.tag("MusicService");
        playbackException.getMessage();
        ConnectionPool.w$1(new Object[0]);
        playbackException.printStackTrace();
        if (str != null) {
            Integer num = (Integer) this.currentMediaIdRetryCount.get(str);
            if ((num != null ? num.intValue() : 0) >= this.MAX_RETRY_PER_SONG) {
                connectionPool.tag("MusicService");
                ConnectionPool.w(new Object[0]);
                markSongAsFailed(str);
                handleFinalFailure();
                return;
            }
        }
        if (str != null) {
            performAggressiveCacheClear(str);
        }
        ContextScope contextScope = this.scope;
        if (i != 5002 && i != 5001) {
            Throwable cause = playbackException.getCause();
            PlaybackException playbackException2 = cause instanceof PlaybackException ? (PlaybackException) cause : null;
            if (playbackException2 == null || playbackException2.errorCode != 5002) {
                Throwable cause2 = playbackException.getCause();
                PlaybackException playbackException3 = cause2 instanceof PlaybackException ? (PlaybackException) cause2 : null;
                if (playbackException3 == null || playbackException3.errorCode != 5001) {
                    Throwable cause3 = playbackException.getCause();
                    while (true) {
                        if (cause3 == null) {
                            numValueOf = null;
                            break;
                        } else {
                            if (cause3 instanceof HttpDataSource$InvalidResponseCodeException) {
                                numValueOf = Integer.valueOf(((HttpDataSource$InvalidResponseCodeException) cause3).responseCode);
                                break;
                            }
                            cause3 = cause3.getCause();
                        }
                    }
                    if (numValueOf != null && numValueOf.intValue() == 416) {
                        connectionPool.tag("MusicService");
                        ConnectionPool.d(new Object[0]);
                        if (str == null) {
                            handleFinalFailure();
                            return;
                        }
                        incrementRetryCount(str);
                        StandaloneCoroutine standaloneCoroutine = this.retryJob;
                        if (standaloneCoroutine != null) {
                            standaloneCoroutine.cancel(null);
                        }
                        this.retryJob = AwaitKt.launch$default(contextScope, null, null, new MusicService$handleAlarmTrigger$2(this, str, continuation, (byte) 7), 3);
                        return;
                    }
                    if (isPageReloadError(playbackException)) {
                        connectionPool.tag("MusicService");
                        ConnectionPool.d(new Object[0]);
                        if (str == null) {
                            handleFinalFailure();
                            return;
                        }
                        incrementRetryCount(str);
                        StandaloneCoroutine standaloneCoroutine2 = this.retryJob;
                        if (standaloneCoroutine2 != null) {
                            standaloneCoroutine2.cancel(null);
                        }
                        this.retryJob = AwaitKt.launch$default(contextScope, null, null, new MusicService$handleAlarmTrigger$2(str, this, null), 3);
                        return;
                    }
                    Throwable cause4 = playbackException.getCause();
                    while (true) {
                        if (cause4 == null) {
                            numValueOf2 = null;
                            break;
                        } else {
                            if (cause4 instanceof HttpDataSource$InvalidResponseCodeException) {
                                numValueOf2 = Integer.valueOf(((HttpDataSource$InvalidResponseCodeException) cause4).responseCode);
                                break;
                            }
                            cause4 = cause4.getCause();
                        }
                    }
                    byte b2 = 1;
                    if ((numValueOf2 != null && numValueOf2.intValue() == 403) || (numValueOf2 != null && numValueOf2.intValue() == 410)) {
                        connectionPool.tag("MusicService");
                        ConnectionPool.d(new Object[0]);
                        if (str == null) {
                            handleFinalFailure();
                            return;
                        } else {
                            refreshStreamAndRetry(str, strClientName, "expired URL error", true);
                            return;
                        }
                    }
                    if (i != 2005) {
                        Throwable cause5 = playbackException.getCause();
                        PlaybackException playbackException4 = cause5 instanceof PlaybackException ? (PlaybackException) cause5 : null;
                        if (playbackException4 == null || playbackException4.errorCode != 2005) {
                            if (i == 1001) {
                                connectionPool.tag("MusicService");
                                ConnectionPool.d(new Object[0]);
                                if (str == null) {
                                    handleFinalFailure();
                                    return;
                                } else {
                                    refreshStreamAndRetry(str, strClientName, "expired URL error", true);
                                    return;
                                }
                            }
                            if (!((Boolean) this.isNetworkConnected.getValue()).booleanValue()) {
                                connectionPool.tag("MusicService");
                                ConnectionPool.d(new Object[0]);
                                StateFlowImpl stateFlowImpl = this.waitingForNetworkConnection;
                                if (((Boolean) stateFlowImpl.getValue()).booleanValue()) {
                                    return;
                                }
                                stateFlowImpl.updateState(null, Boolean.TRUE);
                                this.pausedDueToNetworkError = false;
                                if (this.retryCount < 10) {
                                    StandaloneCoroutine standaloneCoroutine3 = this.retryJob;
                                    if (standaloneCoroutine3 != null) {
                                        standaloneCoroutine3.cancel(null);
                                    }
                                    this.retryJob = AwaitKt.launch$default(contextScope, null, null, new AnonymousClass2((byte) 22, this, continuation), 3);
                                    return;
                                }
                                connectionPool.tag("MusicService");
                                ConnectionPool.w(new Object[0]);
                                this.pausedDueToNetworkError = true;
                                this.player.setPlayWhenReady(false);
                                this.retryCount = 0;
                                StandaloneCoroutine standaloneCoroutine4 = this.retryJob;
                                if (standaloneCoroutine4 != null) {
                                    standaloneCoroutine4.cancel(null);
                                    return;
                                }
                                return;
                            }
                            Throwable cause6 = playbackException.getCause();
                            while (true) {
                                if (cause6 == null) {
                                    numValueOf3 = null;
                                    break;
                                } else {
                                    if (cause6 instanceof HttpDataSource$InvalidResponseCodeException) {
                                        numValueOf3 = Integer.valueOf(((HttpDataSource$InvalidResponseCodeException) cause6).responseCode);
                                        break;
                                    }
                                    cause6 = cause6.getCause();
                                }
                            }
                            if ((numValueOf3 == null || numValueOf3.intValue() != 403) && (numValueOf3 == null || numValueOf3.intValue() != 410)) {
                                Throwable cause7 = playbackException.getCause();
                                while (true) {
                                    if (cause7 == null) {
                                        numValueOf4 = null;
                                        break;
                                    } else {
                                        if (cause7 instanceof HttpDataSource$InvalidResponseCodeException) {
                                            numValueOf4 = Integer.valueOf(((HttpDataSource$InvalidResponseCodeException) cause7).responseCode);
                                            break;
                                        }
                                        cause7 = cause7.getCause();
                                    }
                                }
                                if ((numValueOf4 == null || numValueOf4.intValue() != 416) && !isPageReloadError(playbackException)) {
                                    if (i != 2001 && i != 2002 && !(playbackException.getCause() instanceof ConnectException) && !(playbackException.getCause() instanceof UnknownHostException)) {
                                        Throwable cause8 = playbackException.getCause();
                                        PlaybackException playbackException5 = cause8 instanceof PlaybackException ? (PlaybackException) cause8 : null;
                                        if (playbackException5 != null) {
                                        }
                                    }
                                    connectionPool.tag("MusicService");
                                    ConnectionPool.d(new Object[0]);
                                    if (str == null) {
                                        handleFinalFailure();
                                        return;
                                    }
                                    incrementRetryCount(str);
                                    StandaloneCoroutine standaloneCoroutine5 = this.retryJob;
                                    if (standaloneCoroutine5 != null) {
                                        standaloneCoroutine5.cancel(null);
                                    }
                                    this.retryJob = AwaitKt.launch$default(contextScope, null, null, new MusicService$handleAlarmTrigger$2(this, str, continuation, (byte) 5), 3);
                                    return;
                                }
                            }
                            if (i == 2000 || i == 2003 || i == 2004 || i == 3001 || i == 3003 || i == 3002 || i == 3004) {
                                connectionPool.tag("MusicService");
                                ConnectionPool.d(new Object[0]);
                                if (str == null) {
                                    handleFinalFailure();
                                    return;
                                } else {
                                    refreshStreamAndRetry(str, strClientName, "stream client error", false);
                                    return;
                                }
                            }
                            if (((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.AutoSkipNextOnErrorKey, Boolean.FALSE)).booleanValue()) {
                                connectionPool.tag("MusicService");
                                ConnectionPool.d(new Object[0]);
                                skipOnError();
                                return;
                            } else {
                                connectionPool.tag("MusicService");
                                ConnectionPool.d(new Object[0]);
                                this.player.setPlayWhenReady(false);
                                return;
                            }
                        }
                    }
                    connectionPool.tag("MusicService");
                    ConnectionPool.d(new Object[0]);
                    if (str == null) {
                        handleFinalFailure();
                        return;
                    }
                    incrementRetryCount(str);
                    StandaloneCoroutine standaloneCoroutine6 = this.retryJob;
                    if (standaloneCoroutine6 != null) {
                        standaloneCoroutine6.cancel(null);
                    }
                    this.retryJob = AwaitKt.launch$default(contextScope, null, null, new MusicService$onCreate$11$2$1(this, str, continuation, b2), 3);
                    return;
                }
            }
        }
        connectionPool.tag("MusicService");
        ConnectionPool.d(new Object[0]);
        if (str == null) {
            handleFinalFailure();
            return;
        }
        incrementRetryCount(str);
        StandaloneCoroutine standaloneCoroutine7 = this.retryJob;
        if (standaloneCoroutine7 != null) {
            standaloneCoroutine7.cancel(null);
        }
        this.retryJob = AwaitKt.launch$default(contextScope, null, null, new MusicService$handleAudioRendererError$1(this, str, continuation, b), 3);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPositionDiscontinuity(int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2) {
        positionInfo.getClass();
        positionInfo2.getClass();
        if (i == 1) {
            scheduleCrossfade();
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onRepeatModeChanged(int i) {
        updateNotification$default(this);
        AwaitKt.launch$default(this.scope, null, null, new PagerState$scrollToPage$2(this, i, null, (byte) 3), 3);
        if (this.cachedPersistentQueue) {
            saveQueueToDisk();
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onShuffleModeEnabledChanged(boolean z) {
        updateNotification$default(this);
        if (z) {
            if (this.player.getMediaItemCount() == 0) {
                return;
            }
            applyShuffleOrder(this.player.getCurrentMediaItemIndex(), ((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.ShufflePlaylistFirstKey, Boolean.FALSE)).booleanValue(), this.player.getMediaItemCount());
        }
        if (((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.RememberShuffleAndRepeatKey, Boolean.TRUE)).booleanValue()) {
            AwaitKt.launch$default(this.scope, null, null, new Updater$checkForUpdate$2((Object) this, z, (Continuation) null, (byte) 2), 3);
        }
        if (this.cachedPersistentQueue) {
            saveQueueToDisk();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cc  */
    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int onStartCommand(Intent intent, int i, int i2) {
        byte b = 0;
        Continuation continuation = null;
        if (this.taskCleared) {
            if (!Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.MEDIA_BUTTON")) {
                stopSelf();
                return 2;
            }
            this.taskCleared = false;
        }
        byte b2 = 1;
        if (intent == null || !intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false)) {
            Notification notificationCreateFallbackForegroundNotification = this.latestMediaNotification;
            if (notificationCreateFallbackForegroundNotification == null) {
                notificationCreateFallbackForegroundNotification = createFallbackForegroundNotification();
            }
            if (!startForegroundSafely(notificationCreateFallbackForegroundNotification, true)) {
                return 2;
            }
        }
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case -1761542520:
                    if (action.equals("com.metrolist.music.widget.PLAY_PAUSE")) {
                        boolean zIsPlaying = this.player.isPlaying();
                        ExoPlayerImpl exoPlayerImpl = this.player;
                        if (zIsPlaying) {
                            exoPlayerImpl.setPlayWhenReady(false);
                        } else {
                            exoPlayerImpl.setPlayWhenReady(true);
                        }
                        updateWidgetUI$default(this, this.player.isPlaying());
                        break;
                    }
                    break;
                case -402585676:
                    if (action.equals("com.metrolist.music.widget.PREVIOUS")) {
                        this.player.seekToPrevious();
                        updateWidgetUI$default(this, this.player.isPlaying());
                        break;
                    }
                    break;
                case -60233004:
                    if (action.equals("com.metrolist.music.widget.LIKE")) {
                        toggleLike();
                        break;
                    }
                    break;
                case -60176848:
                    if (action.equals("com.metrolist.music.widget.NEXT")) {
                        this.player.seekToNext();
                        updateWidgetUI$default(this, this.player.isPlaying());
                        break;
                    }
                    break;
                case 637149648:
                    if (action.equals("com.metrolist.music.widget.playlists.UPDATE_WIDGET")) {
                        updateWidgetUI$default(this, this.player.isPlaying());
                        break;
                    }
                    break;
                case 1257025375:
                    if (action.equals("com.metrolist.music.action.ALARM_TRIGGER")) {
                        ContextScope contextScope = this.scope;
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                        AwaitKt.launch$default(contextScope, defaultIoScheduler, null, new AnonymousClass15(b2, this, continuation), 2);
                        String stringExtra = intent.getStringExtra("extra_alarm_playlist_id");
                        if (stringExtra == null) {
                            stringExtra = "";
                        }
                        String stringExtra2 = intent.getStringExtra("extra_alarm_id");
                        String str = stringExtra2 != null ? stringExtra2 : "";
                        if (!StringsKt.isBlank(stringExtra)) {
                            AwaitKt.launch$default(contextScope, null, null, new DataStoreImpl$writeData$2(str, intent.getBooleanExtra("extra_alarm_random_song", false), this, stringExtra, (Continuation) null), 3);
                            break;
                        } else if (!StringsKt.isBlank(str)) {
                            AwaitKt.launch$default(contextScope, defaultIoScheduler, null, new MusicService$handleAlarmTrigger$2(this, str, continuation, b), 2);
                            break;
                        }
                    }
                    break;
                case 1522909650:
                    if (action.equals("com.metrolist.music.widget.playlists.PLAY_TARGET")) {
                        AwaitKt.launch$default(this.scope, null, null, new MusicService$handlePlaylistWidgetPlay$1(this, intent, continuation, b), 3);
                        break;
                    }
                    break;
                case 2081418205:
                    if (action.equals("com.metrolist.music.widget.UPDATE_WIDGET")) {
                    }
                    break;
            }
        }
        super.onStartCommand(intent, i, i2);
        return 1;
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public final void onTaskRemoved(Intent intent) {
        Object failure;
        if (!((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.StopMusicOnTaskClearKey, Boolean.FALSE)).booleanValue()) {
            super.onTaskRemoved(intent);
            return;
        }
        Object failure2 = Unit.INSTANCE;
        if (this.taskCleared) {
            return;
        }
        this.taskCleared = true;
        StandaloneCoroutine standaloneCoroutine = this.crossfadeJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.crossfadeJob = null;
        PlayerMessage playerMessage = this.crossfadeMessage;
        if (playerMessage != null) {
            playerMessage.cancel();
        }
        try {
            CastConnectionHandler castConnectionHandler = this.castConnectionHandler;
            if (castConnectionHandler != null) {
                ((Boolean) castConnectionHandler.isCasting.getValue()).getClass();
            }
            ExoPlayerImpl exoPlayerImpl = this.player;
            if (exoPlayerImpl != null) {
                ArrayList arrayListFilterNotNull = ArraysKt.filterNotNull(new ExoPlayerImpl[]{exoPlayerImpl, this.secondaryPlayer, this.fadingPlayer});
                int size = arrayListFilterNotNull.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListFilterNotNull.get(i);
                    i++;
                    ExoPlayerImpl exoPlayerImpl2 = (ExoPlayerImpl) obj;
                    exoPlayerImpl2.setPlayWhenReady(false);
                    exoPlayerImpl2.stop();
                }
                this.wasPlayingBeforeAudioFocusLoss = false;
                abandonAudioFocus();
            }
            failure = failure2;
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        if (Result.m1866exceptionOrNullimpl(failure) != null) {
            Timber.Forest.tag("MusicService");
            ConnectionPool.e$1(new Object[0]);
        }
        MediaControllerHolder mediaControllerHolder = this.controllerFuture;
        if (mediaControllerHolder != null) {
            MediaController.releaseFuture(mediaControllerHolder);
        }
        this.controllerFuture = null;
        this.latestMediaNotification = null;
        stopForeground(1);
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.cancel(888);
        }
        try {
            pauseAllPlayersAndStopSelf();
        } catch (Throwable th2) {
            failure2 = new Result.Failure(th2);
        }
        if (Result.m1866exceptionOrNullimpl(failure2) != null) {
            stopSelf();
        }
    }

    @Override // androidx.media3.session.MediaSessionService
    public final void onUpdateNotification(MediaLibraryService.MediaLibrarySession mediaLibrarySession, boolean z) {
        mediaLibrarySession.getClass();
        if (this.taskCleared) {
            return;
        }
        try {
            super.onUpdateNotification(mediaLibrarySession, z);
        } catch (ForegroundServiceStartNotAllowedException e) {
            handleForegroundServiceStartNotAllowed(e);
        } catch (IllegalStateException e2) {
            if (Build.VERSION.SDK_INT < 31 || !e2.getClass().getName().equals(ForegroundServiceStartNotAllowedException.class.getName())) {
                throw e2;
            }
            handleForegroundServiceStartNotAllowed(e2);
        }
    }

    public final void openAudioEffectSession() {
        int i;
        ExoPlayerImpl exoPlayerImpl = this.player;
        exoPlayerImpl.verifyApplicationThread();
        int iIntValue = ((Integer) exoPlayerImpl.audioSessionIdState.get()).intValue();
        if (iIntValue == 0 || iIntValue <= 0) {
            return;
        }
        boolean z = this.isAudioEffectSessionOpened;
        if (z && this.openedAudioEffectSessionId == iIntValue) {
            return;
        }
        if (z && (i = this.openedAudioEffectSessionId) > 0) {
            closeAudioEffectSession(Integer.valueOf(i));
        }
        this.isAudioEffectSessionOpened = true;
        this.openedAudioEffectSessionId = iIntValue;
        Intent intent = new Intent("android.media.action.OPEN_AUDIO_EFFECT_CONTROL_SESSION");
        intent.putExtra("android.media.extra.AUDIO_SESSION", iIntValue);
        intent.putExtra("android.media.extra.PACKAGE_NAME", getPackageName());
        intent.putExtra("android.media.extra.CONTENT_TYPE", 0);
        sendBroadcast(intent);
    }

    public final void openPlaylistWidgetTarget(Intent intent) {
        Intent intent2 = new Intent(this, (Class<?>) MainActivity.class);
        intent2.setAction("com.metrolist.music.action.OPEN_WIDGET_TARGET");
        intent2.setFlags(805306368);
        intent2.putExtra("widget_target_type", intent.getStringExtra("playlist_widget_target_type"));
        intent2.putExtra("widget_target_id", intent.getStringExtra("playlist_widget_target_id"));
        try {
            startActivity(intent2);
        } catch (Throwable unused) {
            Timber.Forest.tag("MusicService");
            ConnectionPool.e$1(new Object[0]);
        }
    }

    public final void performAggressiveCacheClear(String str) {
        ConnectionPool connectionPool = Timber.Forest;
        connectionPool.tag("MusicService");
        ConnectionPool.d(new Object[0]);
        this.songUrlCache.invalidate(str);
        try {
            getPlayerCache().removeResource(str);
            connectionPool.tag("MusicService");
            ConnectionPool.d(new Object[0]);
        } catch (Exception e) {
            Timber.Forest.tag("MusicService");
            String simpleName = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "unknown";
            }
            "Failed to clear player cache type=".concat(simpleName);
            ConnectionPool.e(new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008e A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:12:0x0033, B:33:0x0084, B:35:0x008e, B:37:0x009c, B:39:0x00a0, B:45:0x00b8, B:50:0x00cb, B:56:0x00e2, B:28:0x0072), top: B:62:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b8 A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:12:0x0033, B:33:0x0084, B:35:0x008e, B:37:0x009c, B:39:0x00a0, B:45:0x00b8, B:50:0x00cb, B:56:0x00e2, B:28:0x0072), top: B:62:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e2 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #0 {all -> 0x0039, blocks: (B:12:0x0033, B:33:0x0084, B:35:0x008e, B:37:0x009c, B:39:0x00a0, B:45:0x00b8, B:50:0x00cb, B:56:0x00e2, B:28:0x0072), top: B:62:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00d9 -> B:13:0x0036). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object performInstantSilenceSkip(ContinuationImpl continuationImpl) {
        C01691 c01691;
        long j;
        SilenceDetectorAudioProcessor silenceDetectorAudioProcessor;
        int i;
        Unit unit = Unit.INSTANCE;
        if (continuationImpl instanceof C01691) {
            c01691 = (C01691) continuationImpl;
            int i2 = c01691.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01691.label = i2 - Integer.MIN_VALUE;
            } else {
                c01691 = new C01691(continuationImpl);
            }
        }
        Object obj = c01691.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = c01691.label;
        Long l = null;
        long j2 = 15000;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                Long l2 = new Long(this.player.getDuration());
                long jLongValue = l2.longValue();
                if (jLongValue != -9223372036854775807L && jLongValue > 0) {
                    l = l2;
                }
                if (l != null) {
                    long jLongValue2 = l.longValue();
                    if (jLongValue2 > 15000) {
                        this.isSilenceSkipping = true;
                        SilenceDetectorAudioProcessor silenceDetectorAudioProcessor2 = (SilenceDetectorAudioProcessor) this.playerSilenceProcessors.get(this.player);
                        if (silenceDetectorAudioProcessor2 == null) {
                            return unit;
                        }
                        j = jLongValue2;
                        silenceDetectorAudioProcessor = silenceDetectorAudioProcessor2;
                        i = 0;
                        if (AwaitKt.isActive(c01691.getContext())) {
                        }
                        if (i > 0) {
                        }
                        return unit;
                    }
                }
                return unit;
            }
            if (i3 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = c01691.I$0;
            j = c01691.J$0;
            silenceDetectorAudioProcessor = c01691.L$0;
            ResultKt.throwOnFailure(obj);
            i = i4;
            j2 = 15000;
            if (AwaitKt.isActive(c01691.getContext()) && ((Boolean) this.instantSilenceSkipEnabled.getValue()).booleanValue() && silenceDetectorAudioProcessor.inSilence) {
                long currentPosition = this.player.getCurrentPosition();
                long j3 = currentPosition + j2;
                long j4 = j - 500;
                long j5 = j3 <= j4 ? j4 : j3;
                if (j5 > currentPosition) {
                    silenceDetectorAudioProcessor.clearSilenceState();
                    this.player.seekToCurrentItem(j5);
                    i4 = i + 1;
                    if (i4 < 80 && j5 < j4) {
                        c01691.L$0 = silenceDetectorAudioProcessor;
                        c01691.J$0 = j;
                        c01691.I$0 = i4;
                        c01691.label = 1;
                        if (AwaitKt.delay(350L, c01691) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i = i4;
                        j2 = 15000;
                        if (AwaitKt.isActive(c01691.getContext())) {
                            long currentPosition2 = this.player.getCurrentPosition();
                            long j32 = currentPosition2 + j2;
                            long j42 = j - 500;
                            if (j32 <= j42) {
                            }
                            if (j5 > currentPosition2) {
                            }
                        }
                    }
                    i = i4;
                }
            }
            if (i > 0) {
                Timber.Forest.tag("MusicService");
                ConnectionPool.d(new Object[0]);
            }
            return unit;
        } finally {
            this.isSilenceSkipping = false;
        }
    }

    public final void playNext(List list) {
        if (this.player.getMediaItemCount() == 0 || this.player.getPlaybackState() == 1) {
            this.player.setMediaItems(list);
            this.player.prepare();
            CastConnectionHandler castConnectionHandler = this.castConnectionHandler;
            if (castConnectionHandler == null || !((Boolean) castConnectionHandler.isCasting.getValue()).booleanValue()) {
                this.player.setPlayWhenReady(true);
                return;
            }
            return;
        }
        if (((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.PreventDuplicateTracksInQueueKey, Boolean.FALSE)).booleanValue()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((MediaItem) it.next()).mediaId);
            }
            Set set = CollectionsKt.toSet(arrayList);
            ArrayList arrayList2 = new ArrayList();
            int currentMediaItemIndex = this.player.getCurrentMediaItemIndex();
            int mediaItemCount = this.player.getMediaItemCount();
            for (int i = 0; i < mediaItemCount; i++) {
                if (i != currentMediaItemIndex && set.contains(this.player.getMediaItemAt(i).mediaId)) {
                    arrayList2.add(Integer.valueOf(i));
                }
            }
            Iterator it2 = CollectionsKt.sortedWith(arrayList2, NaturalOrderComparator.INSTANCE$1).iterator();
            while (it2.hasNext()) {
                this.player.removeMediaItem(((Number) it2.next()).intValue());
            }
        }
        int currentMediaItemIndex2 = this.player.getCurrentMediaItemIndex() + 1;
        ExoPlayerImpl exoPlayerImpl = this.player;
        exoPlayerImpl.verifyApplicationThread();
        boolean z = exoPlayerImpl.shuffleModeEnabled;
        this.player.addMediaItems(currentMediaItemIndex2, list);
        this.player.prepare();
        if (z) {
            Timeline currentTimeline = this.player.getCurrentTimeline();
            currentTimeline.getClass();
            if (currentTimeline.isEmpty()) {
                return;
            }
            int windowCount = currentTimeline.getWindowCount();
            int currentMediaItemIndex3 = this.player.getCurrentMediaItemIndex();
            Set set2 = CollectionsKt.toSet(UuidKt.until(currentMediaItemIndex2, list.size() + currentMediaItemIndex2));
            ArrayList arrayList3 = new ArrayList();
            int nextWindowIndex = currentMediaItemIndex3;
            while (true) {
                nextWindowIndex = currentTimeline.getNextWindowIndex(nextWindowIndex, true, 0);
                if (nextWindowIndex == -1) {
                    break;
                } else if (nextWindowIndex != currentMediaItemIndex3) {
                    arrayList3.add(Integer.valueOf(nextWindowIndex));
                }
            }
            ArrayList arrayList4 = new ArrayList();
            int previousWindowIndex = currentMediaItemIndex3;
            while (true) {
                previousWindowIndex = currentTimeline.getPreviousWindowIndex(previousWindowIndex, true, 0);
                if (previousWindowIndex == -1) {
                    break;
                } else if (previousWindowIndex != currentMediaItemIndex3) {
                    arrayList4.add(Integer.valueOf(previousWindowIndex));
                }
            }
            Collections.reverse(arrayList4);
            ArrayList arrayListPlus = CollectionsKt.plus((Iterable) arrayList3, (Collection) arrayList4);
            ArrayList arrayList5 = new ArrayList();
            int size = arrayListPlus.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListPlus.get(i2);
                i2++;
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue != currentMediaItemIndex3 && !set2.contains(Integer.valueOf(iIntValue))) {
                    arrayList5.add(obj);
                }
            }
            List list2 = CollectionsKt.toList(UuidKt.until(currentMediaItemIndex2, list.size() + currentMediaItemIndex2));
            int[] iArr = new int[windowCount];
            ArrayList arrayList6 = new ArrayList();
            int size2 = arrayList4.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList4.get(i3);
                i3++;
                if (!set2.contains(Integer.valueOf(((Number) obj2).intValue()))) {
                    arrayList6.add(obj2);
                }
            }
            int size3 = arrayList6.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList6.get(i5);
                i5++;
                int iIntValue2 = ((Number) obj3).intValue();
                if (iIntValue2 >= 0 && iIntValue2 < windowCount) {
                    iArr[i4] = iIntValue2;
                    i4++;
                }
            }
            int i6 = i4 + 1;
            iArr[i4] = currentMediaItemIndex3;
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                int iIntValue3 = ((Number) it3.next()).intValue();
                if (iIntValue3 >= 0 && iIntValue3 < windowCount) {
                    iArr[i6] = iIntValue3;
                    i6++;
                }
            }
            ArrayList arrayList7 = new ArrayList();
            int size4 = arrayList3.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj4 = arrayList3.get(i7);
                i7++;
                if (!set2.contains(Integer.valueOf(((Number) obj4).intValue()))) {
                    arrayList7.add(obj4);
                }
            }
            int size5 = arrayList7.size();
            int i8 = 0;
            while (i8 < size5) {
                Object obj5 = arrayList7.get(i8);
                i8++;
                int iIntValue4 = ((Number) obj5).intValue();
                if (i6 < windowCount) {
                    iArr[i6] = iIntValue4;
                    i6++;
                }
            }
            if (i6 < windowCount) {
                for (int i9 = 0; i9 < windowCount; i9++) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= windowCount) {
                            i10 = -1;
                            break;
                        } else if (i9 == iArr[i10]) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (i10 < 0) {
                        int i11 = i6 + 1;
                        iArr[i6] = i9;
                        if (i11 == windowCount) {
                            break;
                        } else {
                            i6 = i11;
                        }
                    }
                }
            }
            this.player.setShuffleOrder(new ShuffleOrder$DefaultShuffleOrder(iArr, System.currentTimeMillis()));
        }
    }

    public final void playQueue(Queue queue, boolean z, boolean z2) {
        queue.getClass();
        if (this.taskCleared) {
            return;
        }
        boolean zBooleanValue = ((Boolean) this.playerInitialized.getValue()).booleanValue();
        ContextScope contextScope = this.scope;
        if (!zBooleanValue) {
            Timber.Forest.tag("MusicService");
            ConnectionPool.w(new Object[0]);
            AwaitKt.launch$default(contextScope, null, null, new C01701(this, queue, (Continuation) null, z), 3);
            return;
        }
        this.currentQueue = queue;
        this.queueTitle = null;
        if (!((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.PersistentShuffleAcrossQueuesKey, Boolean.FALSE)).booleanValue() && !z2) {
            this.player.setShuffleModeEnabled(false);
        }
        this.originalQueueSize = 0;
        if (queue.getPreloadItem() != null) {
            ExoPlayerImpl exoPlayerImpl = this.player;
            MediaMetadata preloadItem = queue.getPreloadItem();
            preloadItem.getClass();
            exoPlayerImpl.setMediaItem(UuidKt.toMediaItem(preloadItem));
            this.player.prepare();
            this.player.setPlayWhenReady(z);
        }
        AwaitKt.launch$default(contextScope, CoroutineExtKt.SilentHandler, null, new C01712(this, queue, null, z), 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0141, code lost:
    
        if (r13 != r8) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc A[PHI: r9
      0x00bc: PHI (r9v3 java.lang.Integer) = (r9v1 java.lang.Integer), (r9v5 java.lang.Integer) binds: [B:46:0x00d2, B:39:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object recoverSong(String str, InnerTubeXPlayer.PlaybackData playbackData, ContinuationImpl continuationImpl) throws Throwable {
        C01721 c01721;
        String str2;
        Song song;
        MediaMetadata mediaMetadata;
        Integer num;
        int iIntValue;
        PlayerResponse$VideoDetails playerResponse$VideoDetails;
        String str3;
        Object objM1024next0E7RQCE;
        String str4;
        SongEntity songEntity;
        NextResult nextResult;
        BrowseEndpoint browseEndpoint;
        Object objM1031relatedgIAlus;
        if (continuationImpl instanceof C01721) {
            c01721 = (C01721) continuationImpl;
            int i = c01721.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01721.label = i - Integer.MIN_VALUE;
            } else {
                c01721 = new C01721(continuationImpl);
            }
        }
        Object objFirst = c01721.result;
        int i2 = c01721.label;
        byte b = 4;
        byte b2 = 2;
        Unit unit = Unit.INSTANCE;
        Object[] objArr = 0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFirst);
            Flow flowSong = getDatabase().$$delegate_0.song(str);
            c01721.L$0 = str;
            c01721.L$1 = playbackData;
            c01721.label = 1;
            objFirst = StateFlowKt.first(flowSong, c01721);
            if (objFirst != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str4 = c01721.L$0;
                    ResultKt.throwOnFailure(objFirst);
                    objM1031relatedgIAlus = ((Result) objFirst).value;
                    RelatedPage relatedPage = (RelatedPage) (objM1031relatedgIAlus instanceof Result.Failure ? null : objM1031relatedgIAlus);
                    if (relatedPage != null) {
                        getDatabase().query(new QuickJs$$ExternalSyntheticLambda1(relatedPage, str4, (byte) 22));
                    }
                    return unit;
                }
                int i3 = c01721.I$0;
                String str5 = c01721.L$0;
                ResultKt.throwOnFailure(objFirst);
                objM1024next0E7RQCE = ((Result) objFirst).value;
                iIntValue = i3;
                str4 = str5;
                if (objM1024next0E7RQCE instanceof Result.Failure) {
                    objM1024next0E7RQCE = null;
                }
                nextResult = (NextResult) objM1024next0E7RQCE;
                if (nextResult != null && (browseEndpoint = nextResult.relatedEndpoint) != null) {
                    YouTube youTube = YouTube.INSTANCE;
                    c01721.L$0 = str4;
                    c01721.L$1 = null;
                    c01721.L$2 = null;
                    c01721.I$0 = iIntValue;
                    c01721.label = 4;
                    objM1031relatedgIAlus = youTube.m1031relatedgIAlus(browseEndpoint, c01721);
                }
                return unit;
            }
            song = c01721.L$2;
            playbackData = c01721.L$1;
            str2 = c01721.L$0;
            ResultKt.throwOnFailure(objFirst);
            mediaMetadata = (MediaMetadata) objFirst;
            if (mediaMetadata == null || song != null) {
                if (song == null && (songEntity = song.song) != null) {
                    num = new Integer(songEntity.duration);
                    if (num.intValue() == -1) {
                        num = null;
                    }
                    if (num != null) {
                    }
                } else if (mediaMetadata == null) {
                    num = new Integer(mediaMetadata.duration);
                    if (num.intValue() == -1) {
                        num = null;
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        Integer num2 = (playbackData == null || (playerResponse$VideoDetails = playbackData.videoDetails) == null || (str3 = playerResponse$VideoDetails.lengthSeconds) == null) ? null : new Integer(Integer.parseInt(str3));
                        iIntValue = num2 != null ? num2.intValue() : -1;
                    }
                    getDatabase().query(new ScrollNode$$ExternalSyntheticLambda2(mediaMetadata, song, iIntValue, b));
                    if (!getDatabase().hasRelatedSongs(str2)) {
                        YouTube youTube2 = YouTube.INSTANCE;
                        WatchEndpoint watchEndpoint = new WatchEndpoint(62, str2, null, null);
                        c01721.L$0 = str2;
                        c01721.L$1 = null;
                        c01721.L$2 = null;
                        c01721.I$0 = iIntValue;
                        c01721.label = 3;
                        objM1024next0E7RQCE = youTube2.m1024next0E7RQCE(watchEndpoint, null, c01721);
                        if (objM1024next0E7RQCE != coroutineSingletons) {
                            str4 = str2;
                            if (objM1024next0E7RQCE instanceof Result.Failure) {
                            }
                            nextResult = (NextResult) objM1024next0E7RQCE;
                            if (nextResult != null) {
                                YouTube youTube3 = YouTube.INSTANCE;
                                c01721.L$0 = str4;
                                c01721.L$1 = null;
                                c01721.L$2 = null;
                                c01721.I$0 = iIntValue;
                                c01721.label = 4;
                                objM1031relatedgIAlus = youTube3.m1031relatedgIAlus(browseEndpoint, c01721);
                            }
                        }
                        return coroutineSingletons;
                    }
                }
            }
            return unit;
        }
        playbackData = c01721.L$1;
        str = c01721.L$0;
        ResultKt.throwOnFailure(objFirst);
        Song song2 = (Song) objFirst;
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
        MusicService$onCreate$11$2$1 musicService$onCreate$11$2$1 = new MusicService$onCreate$11$2$1(this, str, objArr == true ? 1 : 0, b2);
        c01721.L$0 = str;
        c01721.L$1 = playbackData;
        c01721.L$2 = song2;
        c01721.label = 2;
        Object objWithContext = AwaitKt.withContext(handlerContext, musicService$onCreate$11$2$1, c01721);
        if (objWithContext != coroutineSingletons) {
            str2 = str;
            song = song2;
            objFirst = objWithContext;
            mediaMetadata = (MediaMetadata) objFirst;
            if (mediaMetadata == null) {
                if (song == null) {
                    if (mediaMetadata == null) {
                    }
                }
            }
            return unit;
        }
        return coroutineSingletons;
    }

    public final void refreshStreamAndRetry(String str, String str2, String str3, boolean z) {
        Integer num = (Integer) this.currentMediaIdRetryCount.get(str);
        if ((num != null ? num.intValue() : 0) >= this.MAX_RETRY_PER_SONG) {
            Timber.Forest.tag("MusicService");
            ConnectionPool.w(new Object[0]);
            markSongAsFailed(str);
            handleFinalFailure();
            return;
        }
        incrementRetryCount(str);
        this.songUrlCache.invalidate(str);
        if (str2 != null) {
            InnerTubeXPlayer innerTubeXPlayer = InnerTubeXPlayer.INSTANCE;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ConcurrentHashMap concurrentHashMap = InnerTubeXPlayer.streamClientFailures;
            final ListItemKt$$ExternalSyntheticLambda14 listItemKt$$ExternalSyntheticLambda14 = new ListItemKt$$ExternalSyntheticLambda14(jCurrentTimeMillis, str2);
            concurrentHashMap.compute(str, new BiFunction() { // from class: com.metrolist.music.utils.InnerTubeXPlayer$$ExternalSyntheticLambda5
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return (InnerTubeXPlayer.FailedStreamClients) listItemKt$$ExternalSyntheticLambda14.invoke(obj, obj2);
                }
            });
        }
        Timber.Forest.tag("MusicService");
        ConnectionPool.d(new Object[0]);
        ContextScope contextScope = this.scope;
        Continuation continuation = null;
        if (z) {
            AwaitKt.launch$default(contextScope, null, null, new DiscordRpcManager.C01441(2, continuation, (byte) 5), 3);
        }
        long currentPosition = this.player.getCurrentPosition();
        int currentMediaItemIndex = this.player.getCurrentMediaItemIndex();
        boolean playWhenReady = this.player.getPlayWhenReady();
        StandaloneCoroutine standaloneCoroutine = this.retryJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.retryJob = AwaitKt.launch$default(contextScope, null, null, new AnonymousClass3(str, currentMediaItemIndex, currentPosition, playWhenReady, str3, null), 3);
    }

    public final void releaseExoPlayer(ExoPlayerImpl exoPlayerImpl) {
        this.playerNormalizationProcessors.remove(exoPlayerImpl);
        this.playerSilenceProcessors.remove(exoPlayerImpl);
        CustomEqualizerAudioProcessor customEqualizerAudioProcessor = (CustomEqualizerAudioProcessor) this.playerEqualizerProcessors.remove(exoPlayerImpl);
        if (customEqualizerAudioProcessor != null) {
            EqualizerService equalizerService = this.equalizerService;
            if (equalizerService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("equalizerService");
                throw null;
            }
            equalizerService.audioProcessors.remove(customEqualizerAudioProcessor);
        }
        exoPlayerImpl.release();
    }

    public final void saveEpisodePosition(long j, String str) {
        if (j < 3000) {
            return;
        }
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        AwaitKt.launch$default(this.scope, DefaultIoScheduler.INSTANCE.plus(CoroutineExtKt.SilentHandler), null, new MainActivity$MetrolistApp$4$1(this, str, j, (Continuation) null), 2);
    }

    public final void savePlayerStateToDisk() {
        Object failure;
        if (this.player.getMediaItemCount() == 0) {
            return;
        }
        boolean playWhenReady = this.player.getPlayWhenReady();
        ExoPlayerImpl exoPlayerImpl = this.player;
        exoPlayerImpl.verifyApplicationThread();
        int i = exoPlayerImpl.repeatMode;
        ExoPlayerImpl exoPlayerImpl2 = this.player;
        exoPlayerImpl2.verifyApplicationThread();
        PersistPlayerState persistPlayerState = new PersistPlayerState(playWhenReady, i, exoPlayerImpl2.shuffleModeEnabled, ((Number) ((StateFlowImpl) getPlayerVolume()).getValue()).floatValue(), this.player.getCurrentPosition(), this.player.getCurrentMediaItemIndex(), this.player.getPlaybackState(), 0L, 128, null);
        if (persistPlayerState.equals(this.lastSavedPlayerState)) {
            return;
        }
        try {
            File filesDir = getFilesDir();
            filesDir.getClass();
            FileOutputStream fileOutputStream = new FileOutputStream(FilesKt.resolve(filesDir, "persistent_player_state.data"));
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
                try {
                    objectOutputStream.writeObject(persistPlayerState);
                    objectOutputStream.close();
                    fileOutputStream.close();
                    this.lastSavedPlayerState = persistPlayerState;
                    Timber.Forest.tag("MusicService");
                    ConnectionPool.d(new Object[0]);
                    failure = Unit.INSTANCE;
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        Throwable thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(failure);
        if (thM1866exceptionOrNullimpl != null) {
            Timber.Forest.tag("MusicService");
            ConnectionPool.e$1(new Object[0]);
            thM1866exceptionOrNullimpl.printStackTrace();
        }
    }

    public final void saveQueueToDisk() {
        Object failure;
        FileOutputStream fileOutputStream;
        ObjectOutputStream objectOutputStream;
        Object failure2 = Unit.INSTANCE;
        if (this.player.getMediaItemCount() == 0) {
            Timber.Forest.tag("MusicService");
            ConnectionPool.d(new Object[0]);
            return;
        }
        try {
            Queue queue = this.currentQueue;
            String str = this.queueTitle;
            ExoPlayerImpl exoPlayerImpl = this.player;
            exoPlayerImpl.getClass();
            ReversedListReadOnly reversedListReadOnly = new ReversedListReadOnly((byte) 1, exoPlayerImpl);
            ArrayList arrayList = new ArrayList();
            UIntArray.Iterator iterator = new UIntArray.Iterator((byte) 5, reversedListReadOnly);
            while (iterator.hasNext()) {
                MediaMetadata metadata = UuidKt.getMetadata((MediaItem) iterator.next());
                if (metadata != null) {
                    arrayList.add(metadata);
                }
            }
            PersistQueue persistQueue = EntryPoints.toPersistQueue(queue, str, arrayList, this.player.getCurrentMediaItemIndex(), this.player.getCurrentPosition());
            String str2 = "automix";
            Iterable iterable = (Iterable) this.automixItems.getValue();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                MediaMetadata metadata2 = UuidKt.getMetadata((MediaItem) it.next());
                if (metadata2 != null) {
                    arrayList2.add(metadata2);
                }
            }
            PersistQueue persistQueue2 = new PersistQueue(str2, arrayList2, 0, 0L, null, null, 48, null);
            try {
                File filesDir = getFilesDir();
                filesDir.getClass();
                fileOutputStream = new FileOutputStream(FilesKt.resolve(filesDir, "persistent_queue.data"));
                try {
                    objectOutputStream = new ObjectOutputStream(fileOutputStream);
                    try {
                        objectOutputStream.writeObject(persistQueue);
                        objectOutputStream.close();
                        fileOutputStream.close();
                        Timber.Forest.tag("MusicService");
                        ConnectionPool.d(new Object[0]);
                        failure = failure2;
                    } finally {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } catch (Throwable th) {
                failure = new Result.Failure(th);
            }
            Throwable thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(failure);
            if (thM1866exceptionOrNullimpl != null) {
                Timber.Forest.tag("MusicService");
                ConnectionPool.e$1(new Object[0]);
                thM1866exceptionOrNullimpl.printStackTrace();
            }
            try {
                File filesDir2 = getFilesDir();
                filesDir2.getClass();
                fileOutputStream = new FileOutputStream(FilesKt.resolve(filesDir2, "persistent_automix.data"));
            } catch (Throwable th2) {
                failure2 = new Result.Failure(th2);
            }
            try {
                objectOutputStream = new ObjectOutputStream(fileOutputStream);
                try {
                    objectOutputStream.writeObject(persistQueue2);
                    objectOutputStream.close();
                    fileOutputStream.close();
                    Timber.Forest.tag("MusicService");
                    ConnectionPool.d(new Object[0]);
                    Throwable thM1866exceptionOrNullimpl2 = Result.m1866exceptionOrNullimpl(failure2);
                    if (thM1866exceptionOrNullimpl2 != null) {
                        Timber.Forest.tag("MusicService");
                        ConnectionPool.e$1(new Object[0]);
                        thM1866exceptionOrNullimpl2.printStackTrace();
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } finally {
            }
        } catch (Exception e) {
            Timber.Forest.tag("MusicService");
            ConnectionPool.e$1(new Object[0]);
            e.printStackTrace();
        }
    }

    public final void scheduleCrossfade() {
        MediaItem currentMediaItem;
        androidx.media3.common.MediaMetadata mediaMetadata;
        int nextMediaItemIndex;
        PlayerMessage playerMessage = this.crossfadeMessage;
        if (playerMessage != null) {
            playerMessage.cancel();
        }
        this.crossfadeMessage = null;
        float f = this.crossfadeDuration;
        long j = (long) f;
        if (!this.crossfadeEnabled || f <= CropImageView.DEFAULT_ASPECT_RATIO || this.player.getDuration() == -9223372036854775807L || this.player.getDuration() <= j) {
            return;
        }
        if (this.crossfadeGapless && (currentMediaItem = this.player.getCurrentMediaItem()) != null && (mediaMetadata = currentMediaItem.mediaMetadata) != null && (nextMediaItemIndex = this.player.getNextMediaItemIndex()) != -1) {
            androidx.media3.common.MediaMetadata mediaMetadata2 = this.player.getMediaItemAt(nextMediaItemIndex).mediaMetadata;
            mediaMetadata2.getClass();
            CharSequence charSequence = mediaMetadata.albumTitle;
            if (charSequence != null && charSequence.equals(mediaMetadata2.albumTitle)) {
                return;
            }
        }
        if (!this.player.hasNextMediaItem()) {
            ExoPlayerImpl exoPlayerImpl = this.player;
            exoPlayerImpl.verifyApplicationThread();
            if (exoPlayerImpl.repeatMode != 1) {
                return;
            }
        }
        long duration = this.player.getDuration() - j;
        if (duration - this.player.getCurrentPosition() <= 0) {
            return;
        }
        MediaItem currentMediaItem2 = this.player.getCurrentMediaItem();
        String str = currentMediaItem2 != null ? currentMediaItem2.mediaId : null;
        ExoPlayerImpl exoPlayerImpl2 = this.player;
        TextLinkScope$$ExternalSyntheticLambda10 textLinkScope$$ExternalSyntheticLambda10 = new TextLinkScope$$ExternalSyntheticLambda10((Object) this, (Object) str, (byte) 24);
        exoPlayerImpl2.verifyApplicationThread();
        PlayerMessage playerMessageCreateMessageInternal = exoPlayerImpl2.createMessageInternal(textLinkScope$$ExternalSyntheticLambda10);
        Looper mainLooper = Looper.getMainLooper();
        coil3.util.UtilsKt.checkState(!playerMessageCreateMessageInternal.isSent);
        playerMessageCreateMessageInternal.looper = mainLooper;
        coil3.util.UtilsKt.checkState(!playerMessageCreateMessageInternal.isSent);
        playerMessageCreateMessageInternal.positionMs = duration;
        playerMessageCreateMessageInternal.send();
        this.crossfadeMessage = playerMessageCreateMessageInternal;
    }

    public final void setupAudioNormalization() {
        long j = this.loudnessSetupGeneration + 1;
        this.loudnessSetupGeneration = j;
        StandaloneCoroutine standaloneCoroutine = this.loudnessSetupJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.loudnessSetupJob = AwaitKt.launch$default(this.scope, null, null, new C01731(j, this, null), 3);
    }

    public final void skipOnError() {
        this.consecutivePlaybackErr += 2;
        int nextMediaItemIndex = this.player.getNextMediaItemIndex();
        if (this.consecutivePlaybackErr > 5 || nextMediaItemIndex == -1) {
            this.player.setPlayWhenReady(false);
            this.consecutivePlaybackErr = 0;
            return;
        }
        this.player.seekTo(nextMediaItemIndex, -9223372036854775807L, false);
        this.player.prepare();
        CastConnectionHandler castConnectionHandler = this.castConnectionHandler;
        if (castConnectionHandler == null || !((Boolean) castConnectionHandler.isCasting.getValue()).booleanValue()) {
            this.player.setPlayWhenReady(true);
        }
    }

    public final boolean startForegroundSafely(Notification notification, boolean z) {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                startForeground(888, notification, 2);
                return true;
            }
            startForeground(888, notification);
            return true;
        } catch (ForegroundServiceStartNotAllowedException unused) {
            Timber.Forest.tag("MusicService");
            ConnectionPool.w$1(new Object[0]);
            if (z) {
                stopSelf();
            }
            return false;
        } catch (Exception e) {
            Timber.Forest.tag("MusicService");
            ConnectionPool.e$1(new Object[0]);
            e.printStackTrace();
            if (z) {
                stopSelf();
            }
            return false;
        }
    }

    public final void startRadioSeamlessly() {
        if (!((Boolean) this.playerInitialized.getValue()).booleanValue()) {
            Timber.Forest.tag("MusicService");
            ConnectionPool.w(new Object[0]);
            return;
        }
        MediaMetadata currentMetadata = IntMath.getCurrentMetadata(this.player);
        if (currentMetadata == null) {
            return;
        }
        int currentMediaItemIndex = this.player.getCurrentMediaItemIndex();
        String str = currentMetadata.id;
        AwaitKt.launch$default(this.scope, CoroutineExtKt.SilentHandler, null, new C01741(str, this, currentMediaItemIndex, null), 2);
    }

    public final void startWidgetUpdates() {
        StandaloneCoroutine standaloneCoroutine = this.widgetUpdateJob;
        Continuation continuation = null;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        if (this.isScreenOff) {
            this.widgetUpdateJob = null;
        } else {
            this.widgetUpdateJob = AwaitKt.launch$default(this.scope, null, null, new AnonymousClass37((byte) 3, this, continuation), 3);
        }
    }

    public final void syncDiscordState() {
        if (this.discordRpcEnabled) {
            MediaMetadata currentMetadata = IntMath.getCurrentMetadata(this.player);
            Continuation continuation = null;
            String str = currentMetadata != null ? currentMetadata.id : null;
            if (str == null) {
                Timber.Forest.tag("DiscordSvc");
                ConnectionPool.d(new Object[0]);
                DiscordRpcManager.INSTANCE.clear();
                return;
            }
            DiscordRpcManager discordRpcManager = DiscordRpcManager.INSTANCE;
            if (discordRpcManager.isReady()) {
                boolean zIsPlaying = this.player.isPlaying();
                if (discordRpcManager.isShowingSong(str, zIsPlaying)) {
                    Timber.Forest.tag("DiscordSvc");
                    ConnectionPool.d(str, Boolean.valueOf(zIsPlaying));
                    return;
                } else {
                    ContextScope contextScope = this.scope;
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    AwaitKt.launch$default(contextScope, DefaultIoScheduler.INSTANCE, null, new Updater$getLatestRelease$2(this, (Continuation) null), 2);
                    return;
                }
            }
            if (this.discordIntentionalDisconnect) {
                Timber.Forest.tag("DiscordSvc");
                ConnectionPool.d(new Object[0]);
                return;
            }
            String accessToken = discordRpcManager.getAccessToken();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (accessToken == null || jCurrentTimeMillis - this.lastDiscordReconnectAttemptAtMs <= 30000) {
                return;
            }
            this.lastDiscordReconnectAttemptAtMs = jCurrentTimeMillis;
            Timber.Forest.tag("DiscordSvc");
            ConnectionPool.i(new Object[0]);
            ContextScope contextScope2 = this.scope;
            DefaultScheduler defaultScheduler2 = Dispatchers.Default;
            AwaitKt.launch$default(contextScope2, DefaultIoScheduler.INSTANCE, null, new MusicService$onCreate$11$2$1(this, accessToken, continuation, (byte) 3), 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r8v5, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object toggleEpisodeSaveForLater(SongEntity songEntity, ContinuationImpl continuationImpl) {
        C01751 c01751;
        boolean z;
        String str;
        SyncUtils syncUtils;
        if (continuationImpl instanceof C01751) {
            c01751 = (C01751) continuationImpl;
            int i = c01751.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01751.label = i - Integer.MIN_VALUE;
            } else {
                c01751 = new C01751(continuationImpl);
            }
        }
        Object setVideoId = c01751.result;
        int i2 = c01751.label;
        ?? r3 = 0;
        if (i2 == 0) {
            ResultKt.throwOnFailure(setVideoId);
            boolean z2 = songEntity.inLibrary != null;
            z = !z2;
            updateNotification(Boolean.valueOf(z));
            updateWidgetUI(this.player.isPlaying(), Boolean.valueOf(z));
            getDatabase().query(new MusicService$$ExternalSyntheticLambda7(songEntity, z2, r3 == true ? 1 : 0));
            this.currentMediaMetadata.setValue(IntMath.getCurrentMetadata(this.player));
            if (z2) {
                MusicDatabase database = getDatabase();
                String str2 = songEntity.id;
                c01751.L$0 = songEntity;
                c01751.I$1 = z ? 1 : 0;
                c01751.label = 1;
                setVideoId = database.$$delegate_0.getSetVideoId(str2, c01751);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (setVideoId == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            syncUtils = this.syncUtils;
            if (syncUtils == null) {
                syncUtils.saveEpisode(songEntity.id, str, z);
                return Unit.INSTANCE;
            }
            Intrinsics.throwUninitializedPropertyAccessException("syncUtils");
            throw null;
        }
        if (i2 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ?? r8 = c01751.I$1;
        SongEntity songEntity2 = c01751.L$0;
        ResultKt.throwOnFailure(setVideoId);
        z = r8;
        songEntity = songEntity2;
        SetVideoIdEntity setVideoIdEntity = (SetVideoIdEntity) setVideoId;
        str = setVideoIdEntity != null ? setVideoIdEntity.setVideoId : null;
        syncUtils = this.syncUtils;
        if (syncUtils == null) {
        }
    }

    public final void toggleLike() {
        AwaitKt.launch$default(this.scope, null, null, new C01761((byte) 0, this, null), 3);
    }

    public final void triggerRetry() {
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImpl = this.waitingForNetworkConnection;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        StandaloneCoroutine standaloneCoroutine = this.retryJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        boolean z = this.pausedDueToNetworkError;
        this.pausedDueToNetworkError = false;
        if (this.player.getCurrentMediaItem() != null) {
            if (this.retryCount > 3) {
                Timber.Forest.tag("MusicService");
                ConnectionPool.d(new Object[0]);
                long currentPosition = this.player.getCurrentPosition();
                ExoPlayerImpl exoPlayerImpl = this.player;
                exoPlayerImpl.seekTo(exoPlayerImpl.getCurrentMediaItemIndex(), currentPosition, false);
            }
            this.player.prepare();
            if (z) {
                this.player.setPlayWhenReady(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x05bd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0473  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateDiscordRPC(Song song, boolean z, ContinuationImpl continuationImpl) throws Throwable {
        C01771 c01771;
        long j;
        boolean z2;
        Object objWithContext;
        String str;
        PresenceStatus presenceStatus;
        Long l;
        Long l2;
        String str2;
        Unit unit;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        long j2;
        long jLongValue;
        PresenceStatus presenceStatus2;
        Object objFetchArtistThumbnail;
        CoroutineSingletons coroutineSingletons;
        boolean z3;
        String str9;
        float f;
        int i;
        boolean z4;
        long j3;
        String str10;
        long j4;
        boolean z5;
        Object obj;
        PresenceStatus presenceStatus3;
        String str11;
        Song song2;
        long j5;
        Song song3;
        int i2;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        Song song4;
        String str18;
        String str19;
        String str20;
        String str21;
        boolean z6;
        boolean z7;
        boolean z8;
        String str22;
        Song song5;
        PresenceStatus presenceStatus4;
        Integer num;
        Long l3;
        Long l4;
        MusicService musicService = this;
        Song song6 = song;
        PresenceStatus presenceStatus5 = PresenceStatus.Online;
        Unit unit2 = Unit.INSTANCE;
        if (continuationImpl instanceof C01771) {
            c01771 = (C01771) continuationImpl;
            int i3 = c01771.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c01771.label = i3 - Integer.MIN_VALUE;
            } else {
                c01771 = musicService.new C01771(continuationImpl);
            }
        }
        Object obj2 = c01771.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = c01771.label;
        if (i4 == 0) {
            Continuation continuation = null;
            j = 0;
            ResultKt.throwOnFailure(obj2);
            if (!DiscordRpcManager.INSTANCE.isReady()) {
                Timber.Forest.tag("DiscordSvc");
                ConnectionPool.w(new Object[0]);
                return unit2;
            }
            if (!musicService.discordRpcEnabled) {
                Timber.Forest.tag("DiscordSvc");
                ConnectionPool.w(new Object[0]);
                return unit2;
            }
            Timber.Forest.tag("DiscordSvc");
            ConnectionPool.i(song6.song.title, Boolean.valueOf(z));
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            HandlerContext handlerContext = MainDispatcherLoader.dispatcher.immediate;
            AnonymousClass15 anonymousClass15 = new AnonymousClass15((byte) 6, musicService, continuation);
            c01771.L$0 = song6;
            z2 = z;
            c01771.Z$0 = z2;
            c01771.label = 1;
            objWithContext = AwaitKt.withContext(handlerContext, anonymousClass15, c01771);
            if (objWithContext == coroutineSingletons2) {
                return coroutineSingletons2;
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    boolean z9 = c01771.Z$3;
                    boolean z10 = c01771.Z$2;
                    int i5 = c01771.I$0;
                    boolean z11 = c01771.Z$1;
                    String str23 = c01771.L$22;
                    String str24 = c01771.L$21;
                    String str25 = c01771.L$20;
                    song5 = c01771.L$19;
                    presenceStatus4 = c01771.L$18;
                    String str26 = c01771.L$15;
                    String str27 = c01771.L$14;
                    j = 0;
                    String str28 = c01771.L$13;
                    String str29 = c01771.L$12;
                    String str30 = c01771.L$11;
                    String str31 = c01771.L$10;
                    String str32 = c01771.L$9;
                    String str33 = c01771.L$7;
                    song4 = c01771.L$0;
                    ResultKt.throwOnFailure(obj2);
                    str15 = str30;
                    str19 = str31;
                    str17 = str32;
                    str14 = str33;
                    z8 = z10;
                    i2 = i5;
                    unit = unit2;
                    z6 = z11;
                    str12 = str23;
                    str13 = str24;
                    str22 = str25;
                    str20 = str29;
                    str16 = str26;
                    str18 = str27;
                    str21 = str28;
                    z7 = z9;
                    Triple triple = (Triple) obj2;
                    long jLongValue2 = ((Number) triple.first).longValue();
                    float fFloatValue = ((Number) triple.second).floatValue();
                    boolean zBooleanValue = ((Boolean) triple.third).booleanValue();
                    long j6 = (long) (jLongValue2 / fFloatValue);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j7 = zBooleanValue ? jCurrentTimeMillis - j6 : j;
                    num = new Integer(song5.song.duration);
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    l3 = num != null ? new Long(num.intValue() * 1000) : null;
                    if (l3 != null) {
                        long jLongValue3 = l3.longValue() - jLongValue2;
                        if (jLongValue3 < j) {
                            jLongValue3 = j;
                        }
                        l4 = new Long(jLongValue3);
                    } else {
                        l4 = null;
                    }
                    Long l5 = l4 != null ? new Long((long) (l4.longValue() / fFloatValue)) : null;
                    DiscordRpcManager.INSTANCE.setActivity(EntryPoints.build(song5, str22, str13, str12, str14, j7, (!zBooleanValue || l5 == null) ? null : new Long(l5.longValue() + jCurrentTimeMillis), z6, i2, str17, str19, str15, z8, str20, str21, z7, str18, str16), song4.song.id, zBooleanValue, presenceStatus4);
                    return unit;
                }
                j = 0;
                boolean z12 = c01771.Z$3;
                boolean z13 = c01771.Z$2;
                int i6 = c01771.I$0;
                boolean z14 = c01771.Z$1;
                long j8 = c01771.J$3;
                long j9 = c01771.J$2;
                long j10 = c01771.J$1;
                float f2 = c01771.F$0;
                z5 = z12;
                obj = obj2;
                long j11 = c01771.J$0;
                boolean z15 = c01771.Z$0;
                PresenceStatus presenceStatus6 = c01771.L$18;
                String str34 = c01771.L$15;
                String str35 = c01771.L$14;
                String str36 = c01771.L$13;
                String str37 = c01771.L$12;
                String str38 = c01771.L$11;
                String str39 = c01771.L$10;
                String str40 = c01771.L$9;
                String str41 = c01771.L$7;
                Song song7 = c01771.L$0;
                ResultKt.throwOnFailure(obj);
                j3 = j9;
                unit = unit2;
                coroutineSingletons = coroutineSingletons2;
                str = "Unknown Artist";
                str6 = str38;
                str3 = str41;
                song2 = song7;
                str11 = str36;
                str4 = str40;
                z3 = z14;
                z2 = z15;
                i = i6;
                presenceStatus3 = presenceStatus6;
                z4 = z13;
                str8 = "DiscordSvc";
                j5 = j11;
                str9 = str34;
                f = f2;
                str10 = str37;
                j4 = j10;
                str7 = str35;
                str5 = str39;
                j2 = j8;
                song3 = (Song) obj;
                if (song3 != null && DiscordRpcManager.INSTANCE.isReady()) {
                    long j12 = j5;
                    if (musicService.discordRpcEnabled) {
                        Timber.Forest.tag(str8);
                        ConnectionPool.i(new Object[0]);
                        String strJoinToString$default = CollectionsKt.joinToString$default(song3.artists, null, null, null, new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 1), 31);
                        if (strJoinToString$default.length() == 0) {
                            strJoinToString$default = str;
                        }
                        AlbumEntity albumEntity = song3.album;
                        String str42 = albumEntity != null ? albumEntity.title : null;
                        boolean z16 = z2;
                        ArtistEntity artistEntity = (ArtistEntity) CollectionsKt.firstOrNull(song3.artists);
                        String str43 = artistEntity != null ? artistEntity.thumbnailUrl : null;
                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                        String str44 = str43;
                        HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher.immediate;
                        String str45 = str42;
                        String str46 = strJoinToString$default;
                        AnonymousClass15 anonymousClass152 = new AnonymousClass15((byte) 7, musicService, null);
                        c01771.L$0 = song2;
                        c01771.L$7 = str3;
                        c01771.L$9 = str4;
                        c01771.L$10 = str5;
                        c01771.L$11 = str6;
                        c01771.L$12 = str10;
                        c01771.L$13 = str11;
                        c01771.L$14 = str7;
                        c01771.L$15 = str9;
                        c01771.L$18 = presenceStatus3;
                        c01771.L$19 = song3;
                        c01771.L$20 = str46;
                        c01771.L$21 = str45;
                        c01771.L$22 = str44;
                        c01771.Z$0 = z16;
                        String str47 = str11;
                        c01771.J$0 = j12;
                        c01771.F$0 = f;
                        c01771.J$1 = j4;
                        c01771.J$2 = j3;
                        c01771.J$3 = j2;
                        boolean z17 = z3;
                        c01771.Z$1 = z17;
                        int i7 = i;
                        c01771.I$0 = i7;
                        c01771.Z$2 = z4;
                        c01771.Z$3 = z5;
                        c01771.label = 3;
                        Object objWithContext2 = AwaitKt.withContext(handlerContext2, anonymousClass152, c01771);
                        CoroutineSingletons coroutineSingletons3 = coroutineSingletons;
                        if (objWithContext2 == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                        i2 = i7;
                        str12 = str44;
                        str13 = str45;
                        str14 = str3;
                        str15 = str6;
                        str16 = str9;
                        str17 = str4;
                        song4 = song2;
                        str18 = str7;
                        str19 = str5;
                        str20 = str10;
                        str21 = str47;
                        z6 = z17;
                        z7 = z5;
                        z8 = z4;
                        str22 = str46;
                        song5 = song3;
                        presenceStatus4 = presenceStatus3;
                        obj2 = objWithContext2;
                        Triple triple2 = (Triple) obj2;
                        long jLongValue22 = ((Number) triple2.first).longValue();
                        float fFloatValue2 = ((Number) triple2.second).floatValue();
                        boolean zBooleanValue2 = ((Boolean) triple2.third).booleanValue();
                        long j62 = (long) (jLongValue22 / fFloatValue2);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (zBooleanValue2) {
                        }
                        num = new Integer(song5.song.duration);
                        if (num.intValue() <= 0) {
                        }
                        if (num != null) {
                        }
                        if (l3 != null) {
                        }
                        if (l4 != null) {
                        }
                        DiscordRpcManager.INSTANCE.setActivity(EntryPoints.build(song5, str22, str13, str12, str14, j7, (!zBooleanValue2 || l5 == null) ? null : new Long(l5.longValue() + jCurrentTimeMillis2), z6, i2, str17, str19, str15, z8, str20, str21, z7, str18, str16), song4.song.id, zBooleanValue2, presenceStatus4);
                        return unit;
                    }
                }
                Timber.Forest.tag(str8);
                ConnectionPool.i(Boolean.valueOf(song3 == null));
                return unit;
            }
            j = 0;
            boolean z18 = c01771.Z$0;
            Song song8 = c01771.L$0;
            ResultKt.throwOnFailure(obj2);
            z2 = z18;
            song6 = song8;
            objWithContext = obj2;
        }
        Pair pair = (Pair) objWithContext;
        long jLongValue4 = ((Number) pair.first).longValue();
        float fFloatValue3 = ((Number) pair.second).floatValue();
        long j13 = (long) (jLongValue4 / fFloatValue3);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        long j14 = z2 ? jCurrentTimeMillis3 - j13 : j;
        Integer num2 = new Integer(song6.song.duration);
        if (num2.intValue() <= 0) {
            num2 = null;
        }
        if (num2 != null) {
            str = "Unknown Artist";
            presenceStatus = presenceStatus5;
            l = new Long(num2.intValue() * 1000);
        } else {
            str = "Unknown Artist";
            presenceStatus = presenceStatus5;
            l = null;
        }
        if (l != null) {
            long jLongValue5 = l.longValue() - jLongValue4;
            if (jLongValue5 < j) {
                jLongValue5 = j;
            }
            l2 = new Long(jLongValue5);
        } else {
            l2 = null;
        }
        Long l6 = l2 != null ? new Long((long) (l2.longValue() / fFloatValue3)) : null;
        Long l7 = (!z2 || l6 == null) ? null : new Long(l6.longValue() + jCurrentTimeMillis3);
        String strJoinToString$default2 = CollectionsKt.joinToString$default(song6.artists, null, null, null, new DatabaseDao_Impl$$ExternalSyntheticLambda7((byte) 29), 31);
        String str48 = strJoinToString$default2.length() == 0 ? str : strJoinToString$default2;
        AlbumEntity albumEntity2 = song6.album;
        String str49 = albumEntity2 != null ? albumEntity2.title : null;
        SongEntity songEntity = song6.song;
        if (fFloatValue3 == 1.0f) {
            str2 = songEntity.title;
        } else {
            str2 = songEntity.title + " [" + String.format("%.2fx", Arrays.copyOf(new Object[]{new Float(fFloatValue3)}, 1)) + "]";
        }
        String str50 = str2;
        ArtistEntity artistEntity2 = (ArtistEntity) CollectionsKt.firstOrNull(song6.artists);
        String str51 = artistEntity2 != null ? artistEntity2.thumbnailUrl : null;
        Boolean bool = (Boolean) UtilsKt.get(UtilsKt.getDataStore(musicService), PreferenceKeysKt.DiscordAdvancedModeKey, Boolean.FALSE);
        boolean zBooleanValue3 = bool.booleanValue();
        Song song9 = song6;
        Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull((String) UtilsKt.get(UtilsKt.getDataStore(musicService), PreferenceKeysKt.DiscordActivityTypeKey, "2"));
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 2;
        unit = unit2;
        String str52 = (String) UtilsKt.get(UtilsKt.getDataStore(musicService), PreferenceKeysKt.DiscordActivityNameKey, "");
        PresenceStatus presenceStatus7 = presenceStatus;
        String str53 = (String) UtilsKt.get(UtilsKt.getDataStore(musicService), PreferenceKeysKt.DiscordStateTemplateKey, "{artist.name}");
        String str54 = (String) UtilsKt.get(UtilsKt.getDataStore(musicService), PreferenceKeysKt.DiscordDetailsTemplateKey, "{song.name}");
        DataStore dataStore = UtilsKt.getDataStore(musicService);
        Preferences$Key preferences$Key = PreferenceKeysKt.DiscordButton1EnabledKey;
        Boolean bool2 = Boolean.TRUE;
        boolean zBooleanValue4 = ((Boolean) UtilsKt.get(dataStore, preferences$Key, bool2)).booleanValue();
        String str55 = (String) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.DiscordButton1LabelKey, "Listen on YouTube Music");
        String str56 = (String) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.DiscordButton1UrlKey, "https://music.youtube.com/watch?v={song.id}");
        boolean zBooleanValue5 = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.DiscordButton2EnabledKey, bool2)).booleanValue();
        String str57 = (String) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.DiscordButton2LabelKey, "DAPZ.DEV");
        String str58 = (String) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.DiscordButton2UrlKey, "https://www.tiktok.com/@dappxml29");
        ConnectionPool connectionPool = Timber.Forest;
        connectionPool.tag("DiscordSvc");
        ConnectionPool.d(bool, new Integer(iIntValue), str52, str53, str54);
        int i8 = iIntValue;
        DiscordActivity discordActivityBuild = EntryPoints.build(song9, str48, str49, str51, str50, j14, l7, zBooleanValue3, i8, str52, str53, str54, zBooleanValue4, str55, str56, zBooleanValue5, str57, str58);
        str3 = str50;
        long j15 = j14;
        str4 = str52;
        str5 = str53;
        str6 = str54;
        str7 = str57;
        connectionPool.tag("DiscordSvc");
        str8 = "DiscordSvc";
        Integer num3 = new Integer(discordActivityBuild.activityType);
        String str59 = discordActivityBuild.name;
        String str60 = discordActivityBuild.state;
        String str61 = discordActivityBuild.details;
        Long l8 = new Long(j15);
        if (l7 != null) {
            j2 = j15;
            jLongValue = l7.longValue();
        } else {
            j2 = j15;
            jLongValue = j;
        }
        ConnectionPool.i(num3, str59, str60, str61, l8, new Long(jLongValue), Boolean.valueOf(z2));
        String str62 = (String) UtilsKt.get(UtilsKt.getDataStore(this), PreferenceKeysKt.DiscordUserStatusKey, "online");
        if (Intrinsics.areEqual(str62, "idle")) {
            presenceStatus2 = zBooleanValue3 ? PresenceStatus.Idle : presenceStatus7;
            DiscordRpcManager.INSTANCE.setActivity(discordActivityBuild, song9.song.id, z2, presenceStatus2);
            c01771.L$0 = song9;
            c01771.L$7 = str3;
            c01771.L$9 = str4;
            c01771.L$10 = str5;
            c01771.L$11 = str6;
            c01771.L$12 = str55;
            c01771.L$13 = str56;
            c01771.L$14 = str7;
            c01771.L$15 = str58;
            c01771.L$18 = presenceStatus2;
            c01771.Z$0 = z2;
            c01771.J$0 = jLongValue4;
            c01771.F$0 = fFloatValue3;
            c01771.J$1 = j13;
            c01771.J$2 = jCurrentTimeMillis3;
            c01771.J$3 = j2;
            c01771.Z$1 = zBooleanValue3;
            c01771.I$0 = i8;
            c01771.Z$2 = zBooleanValue4;
            c01771.Z$3 = zBooleanValue5;
            c01771.label = 2;
            musicService = this;
            objFetchArtistThumbnail = musicService.fetchArtistThumbnail(song9, c01771);
            if (objFetchArtistThumbnail != coroutineSingletons2) {
                return coroutineSingletons2;
            }
            coroutineSingletons = coroutineSingletons2;
            z3 = zBooleanValue3;
            str9 = str58;
            f = fFloatValue3;
            i = i8;
            z4 = zBooleanValue4;
            j3 = jCurrentTimeMillis3;
            str10 = str55;
            j4 = j13;
            z5 = zBooleanValue5;
            obj = objFetchArtistThumbnail;
            presenceStatus3 = presenceStatus2;
            str11 = str56;
            song2 = song9;
            j5 = jLongValue4;
            song3 = (Song) obj;
            if (song3 != null) {
                long j122 = j5;
                if (musicService.discordRpcEnabled) {
                }
            }
            Timber.Forest.tag(str8);
            ConnectionPool.i(Boolean.valueOf(song3 == null));
            return unit;
        }
        if (Intrinsics.areEqual(str62, "dnd") && zBooleanValue3) {
            presenceStatus2 = PresenceStatus.Dnd;
        }
        DiscordRpcManager.INSTANCE.setActivity(discordActivityBuild, song9.song.id, z2, presenceStatus2);
        c01771.L$0 = song9;
        c01771.L$7 = str3;
        c01771.L$9 = str4;
        c01771.L$10 = str5;
        c01771.L$11 = str6;
        c01771.L$12 = str55;
        c01771.L$13 = str56;
        c01771.L$14 = str7;
        c01771.L$15 = str58;
        c01771.L$18 = presenceStatus2;
        c01771.Z$0 = z2;
        c01771.J$0 = jLongValue4;
        c01771.F$0 = fFloatValue3;
        c01771.J$1 = j13;
        c01771.J$2 = jCurrentTimeMillis3;
        c01771.J$3 = j2;
        c01771.Z$1 = zBooleanValue3;
        c01771.I$0 = i8;
        c01771.Z$2 = zBooleanValue4;
        c01771.Z$3 = zBooleanValue5;
        c01771.label = 2;
        musicService = this;
        objFetchArtistThumbnail = musicService.fetchArtistThumbnail(song9, c01771);
        if (objFetchArtistThumbnail != coroutineSingletons2) {
        }
        Triple triple22 = (Triple) obj2;
        long jLongValue222 = ((Number) triple22.first).longValue();
        float fFloatValue22 = ((Number) triple22.second).floatValue();
        boolean zBooleanValue22 = ((Boolean) triple22.third).booleanValue();
        long j622 = (long) (jLongValue222 / fFloatValue22);
        long jCurrentTimeMillis22 = System.currentTimeMillis();
        if (zBooleanValue22) {
        }
        num = new Integer(song5.song.duration);
        if (num.intValue() <= 0) {
        }
        if (num != null) {
        }
        if (l3 != null) {
        }
        if (l4 != null) {
        }
        DiscordRpcManager.INSTANCE.setActivity(EntryPoints.build(song5, str22, str13, str12, str14, j7, (!zBooleanValue22 || l5 == null) ? null : new Long(l5.longValue() + jCurrentTimeMillis22), z6, i2, str17, str19, str15, z8, str20, str21, z7, str18, str16), song4.song.id, zBooleanValue22, presenceStatus4);
        return unit;
    }

    public final void updateInitialBufferRecovery(int i) {
        MediaItem currentMediaItem = this.player.getCurrentMediaItem();
        Continuation continuation = null;
        String str = currentMediaItem != null ? currentMediaItem.mediaId : null;
        if (i != 2 || !this.player.getPlayWhenReady() || this.player.getCurrentPosition() >= 5000 || str == null || Intrinsics.areEqual(this.initialBufferRecoveryAttemptedMediaId, str)) {
            StandaloneCoroutine standaloneCoroutine = this.initialBufferRecoveryJob;
            if (standaloneCoroutine != null) {
                standaloneCoroutine.cancel(null);
            }
            this.initialBufferRecoveryJob = null;
            return;
        }
        StandaloneCoroutine standaloneCoroutine2 = this.initialBufferRecoveryJob;
        if (standaloneCoroutine2 == null || !standaloneCoroutine2.isActive()) {
            this.initialBufferRecoveryJob = AwaitKt.launch$default(this.scope, null, null, new MusicService$handleAlarmTrigger$2(this, str, continuation, (byte) 12), 3);
        }
    }

    public final void updateNotification(Boolean bool) {
        int i;
        int i2;
        MediaLibraryService.MediaLibrarySession mediaLibrarySession = this.mediaSession;
        if (mediaLibrarySession != null) {
            CommandButton.Builder builder = new CommandButton.Builder(0);
            ExoPlayerImpl exoPlayerImpl = this.player;
            exoPlayerImpl.verifyApplicationThread();
            builder.displayName = getString(exoPlayerImpl.shuffleModeEnabled ? R.string.action_shuffle_off : R.string.action_shuffle_on);
            ExoPlayerImpl exoPlayerImpl2 = this.player;
            exoPlayerImpl2.verifyApplicationThread();
            builder.iconResId = exoPlayerImpl2.shuffleModeEnabled ? R.drawable.shuffle_on : R.drawable.shuffle;
            builder.setSessionCommand(MediaSessionConstants.CommandToggleShuffle);
            CommandButton commandButtonBuild = builder.build();
            CommandButton.Builder builder2 = new CommandButton.Builder(0);
            Boolean bool2 = Boolean.TRUE;
            builder2.displayName = getString(Intrinsics.areEqual(bool, bool2) ? R.string.action_remove_like : R.string.action_like);
            builder2.iconResId = Intrinsics.areEqual(bool, bool2) ? R.drawable.ic_heart : R.drawable.ic_heart_outline;
            builder2.setSessionCommand(MediaSessionConstants.CommandToggleLike);
            ReadonlyStateFlow readonlyStateFlow = this.currentSong;
            builder2.enabled = readonlyStateFlow.$$delegate_0.getValue() != null;
            CommandButton commandButtonBuild2 = builder2.build();
            CommandButton.Builder builder3 = new CommandButton.Builder(0);
            ExoPlayerImpl exoPlayerImpl3 = this.player;
            exoPlayerImpl3.verifyApplicationThread();
            int i3 = exoPlayerImpl3.repeatMode;
            if (i3 == 0) {
                i = R.string.repeat_mode_off;
            } else if (i3 == 1) {
                i = R.string.repeat_mode_one;
            } else {
                if (i3 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m();
                    return;
                }
                i = R.string.repeat_mode_all;
            }
            builder3.displayName = getString(i);
            ExoPlayerImpl exoPlayerImpl4 = this.player;
            exoPlayerImpl4.verifyApplicationThread();
            int i4 = exoPlayerImpl4.repeatMode;
            if (i4 == 0) {
                i2 = R.drawable.repeat;
            } else if (i4 == 1) {
                i2 = R.drawable.repeat_one_on;
            } else {
                if (i4 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m();
                    return;
                }
                i2 = R.drawable.repeat_on;
            }
            builder3.iconResId = i2;
            builder3.setSessionCommand(MediaSessionConstants.CommandToggleRepeatMode);
            CommandButton commandButtonBuild3 = builder3.build();
            CommandButton.Builder builder4 = new CommandButton.Builder(0);
            builder4.displayName = getString(R.string.start_radio);
            builder4.iconResId = R.drawable.radio;
            builder4.setSessionCommand(MediaSessionConstants.CommandToggleStartRadio);
            builder4.enabled = readonlyStateFlow.$$delegate_0.getValue() != null;
            CommandButton commandButtonBuild4 = builder4.build();
            CommandButton.Builder builder5 = new CommandButton.Builder(0);
            builder5.displayName = getString(R.string.android_auto_target_playlist);
            builder5.iconResId = R.drawable.playlist_add;
            builder5.setSessionCommand(MediaSessionConstants.CommandAddToTargetPlaylist);
            builder5.enabled = readonlyStateFlow.$$delegate_0.getValue() != null;
            List listListOf = CollectionsKt__IterablesKt.listOf((Object[]) new CommandButton[]{commandButtonBuild, commandButtonBuild2, commandButtonBuild3, commandButtonBuild4, builder5.build()});
            MediaLibrarySessionImpl mediaLibrarySessionImpl = mediaLibrarySession.impl;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) listListOf);
            mediaLibrarySessionImpl.customLayout = immutableListCopyOf;
            mediaLibrarySessionImpl.sessionLegacyStub.customLayout = immutableListCopyOf;
            mediaLibrarySessionImpl.dispatchRemoteControllerTaskWithoutReturn(new MediaSessionImpl$$ExternalSyntheticLambda1(immutableListCopyOf));
        }
    }

    public final void updateWidgetUI(boolean z, Boolean bool) {
        this.pendingWidgetUpdate = new Pair(Boolean.valueOf(z), bool);
        if (this.widgetUpdateInFlight) {
            return;
        }
        this.widgetUpdateInFlight = true;
        AwaitKt.launch$default(this.scope, null, null, new AnonymousClass2((byte) 21, this, null), 3);
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$onCreate$14, reason: invalid class name */
    public final class AnonymousClass14 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId;
        public /* synthetic */ float F$0;
        public boolean label;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass14(Object obj, float f, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = obj;
            this.F$0 = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj2 = this.this$0;
            switch (b) {
                case 0:
                    AnonymousClass14 anonymousClass14 = new AnonymousClass14((MusicService) obj2, continuation, (byte) 0);
                    anonymousClass14.F$0 = ((Number) obj).floatValue();
                    return anonymousClass14;
                case 1:
                    AnonymousClass14 anonymousClass142 = new AnonymousClass14((ComposeScrollCaptureCallback) obj2, continuation, (byte) 1);
                    anonymousClass142.F$0 = ((Number) obj).floatValue();
                    return anonymousClass142;
                case 2:
                    return new AnonymousClass14((LensController) obj2, this.F$0, continuation, (byte) 2);
                default:
                    return new AnonymousClass14((BottomSheetState) obj2, this.F$0, continuation, (byte) 3);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
                case 0:
                    break;
                case 1:
                    break;
            }
            return ((AnonymousClass14) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            Object obj2 = this.this$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            switch (b) {
                case 0:
                    float f = this.F$0;
                    boolean z = this.label;
                    if (z) {
                        if (z) {
                            ResultKt.throwOnFailure(obj);
                            return unit;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    AnonymousClass13 anonymousClass13 = new AnonymousClass13(f, (Continuation) null);
                    this.F$0 = f;
                    this.label = true;
                    return UtilsKt.safeDataStoreEdit((MusicService) obj2, anonymousClass13, this) == coroutineSingletons ? coroutineSingletons : unit;
                case 1:
                    ComposeScrollCaptureCallback composeScrollCaptureCallback = (ComposeScrollCaptureCallback) obj2;
                    boolean z2 = this.label;
                    if (!z2) {
                        ResultKt.throwOnFailure(obj);
                        float f2 = this.F$0;
                        Object obj3 = composeScrollCaptureCallback.node.unmergedConfig.props.get(SemanticsActions.ScrollByOffset);
                        Function2 function2 = (Function2) (obj3 != null ? obj3 : null);
                        if (function2 == null) {
                            throw Fragment$5$$ExternalSyntheticOutline0.m$2("Required value was null.");
                        }
                        Offset offset = new Offset((Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L));
                        this.label = true;
                        obj = function2.invoke(offset, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (!z2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return new Float(Float.intBitsToFloat((int) (((Offset) obj).packedValue & 4294967295L)));
                case 2:
                    boolean z3 = this.label;
                    if (z3) {
                        if (z3) {
                            ResultKt.throwOnFailure(obj);
                            return unit;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    Animatable animatable = ((LensController) obj2).pos;
                    Float f3 = new Float(this.F$0);
                    this.label = true;
                    return animatable.snapTo(f3, this) == coroutineSingletons ? coroutineSingletons : unit;
                default:
                    boolean z4 = this.label;
                    if (z4) {
                        if (z4) {
                            ResultKt.throwOnFailure(obj);
                            return unit;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    Animatable animatable2 = ((BottomSheetState) obj2).animatable;
                    Dp dp = new Dp(this.F$0);
                    this.label = true;
                    return animatable2.snapTo(dp, this) == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass14(Object obj, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = obj;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$onCreate$13, reason: invalid class name */
    public final class AnonymousClass13 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId = 1;
        public /* synthetic */ float F$0;
        public /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass13(RenderScriptContext renderScriptContext, float f, Continuation continuation) {
            super(2, continuation);
            this.this$0 = renderScriptContext;
            this.F$0 = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    AnonymousClass13 anonymousClass13 = new AnonymousClass13((MusicService) this.this$0, continuation);
                    anonymousClass13.F$0 = ((Number) obj).floatValue();
                    return anonymousClass13;
                case 1:
                    AnonymousClass13 anonymousClass132 = new AnonymousClass13(this.F$0, continuation);
                    anonymousClass132.this$0 = obj;
                    return anonymousClass132;
                default:
                    return new AnonymousClass13((RenderScriptContext) this.this$0, this.F$0, continuation);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
                case 0:
                    ((AnonymousClass13) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(unit);
                    break;
                case 1:
                    ((AnonymousClass13) create((MutablePreferences) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
                default:
                    ((AnonymousClass13) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                    break;
            }
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
                case 0:
                    float f = this.F$0;
                    ResultKt.throwOnFailure(obj);
                    MusicService musicService = (MusicService) this.this$0;
                    if (!musicService.isCrossfading) {
                        musicService.player.setVolume(f);
                        break;
                    }
                    break;
                case 1:
                    MutablePreferences mutablePreferences = (MutablePreferences) this.this$0;
                    ResultKt.throwOnFailure(obj);
                    mutablePreferences.set(PreferenceKeysKt.PlayerVolumeKey, new Float(this.F$0));
                    break;
                default:
                    ResultKt.throwOnFailure(obj);
                    RenderScriptContext renderScriptContext = (RenderScriptContext) this.this$0;
                    float f2 = this.F$0;
                    Allocation allocation = renderScriptContext.outputAlloc;
                    ScriptIntrinsicBlur scriptIntrinsicBlur = renderScriptContext.blurScript;
                    if (!renderScriptContext.isDestroyed) {
                        if (f2 > 25.0f) {
                            f2 = 25.0f;
                        }
                        scriptIntrinsicBlur.setRadius(f2);
                        scriptIntrinsicBlur.forEach(allocation);
                        if (!renderScriptContext.isDestroyed) {
                            allocation.copyTo(renderScriptContext.outputBitmap);
                            break;
                        }
                    }
                    break;
            }
            return unit;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass13(MusicService musicService, Continuation continuation) {
            super(2, continuation);
            this.this$0 = musicService;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass13(float f, Continuation continuation) {
            super(2, continuation);
            this.F$0 = f;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$playQueue$1, reason: invalid class name and case insensitive filesystem */
    public final class C01701 extends SuspendLambda implements Function2 {
        public final /* synthetic */ boolean $playWhenReady;
        public final /* synthetic */ Object $queue;
        public final /* synthetic */ byte $r8$classId = 1;
        public boolean label;
        public Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01701(Animatable animatable, boolean z, AnimationSpec animationSpec, Continuation continuation) {
            super(2, continuation);
            this.this$0 = animatable;
            this.$playWhenReady = z;
            this.$queue = animationSpec;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            boolean z = this.$playWhenReady;
            Object obj2 = this.$queue;
            switch (b) {
                case 0:
                    return new C01701((MusicService) this.this$0, (Queue) obj2, continuation, z);
                case 1:
                    return new C01701((Animatable) this.this$0, z, (AnimationSpec) obj2, continuation);
                case 2:
                    return new C01701(z, (FocusRequester) this.this$0, (SoftwareKeyboardController) obj2, continuation);
                default:
                    return new C01701((HomeViewModel) obj2, z, continuation);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
            }
            return ((C01701) create(coroutineScope, continuation)).invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlowImpl stateFlowImpl;
            Object objFirst;
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            boolean z = this.$playWhenReady;
            Object obj2 = this.$queue;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            Continuation continuation = null;
            switch (b) {
                case 0:
                    MusicService musicService = (MusicService) this.this$0;
                    boolean z2 = this.label;
                    byte b2 = 4;
                    if (!z2) {
                        ResultKt.throwOnFailure(obj);
                        StateFlowImpl stateFlowImpl2 = musicService.playerInitialized;
                        DiscordRpcManager.C01441 c01441 = new DiscordRpcManager.C01441(2, continuation, b2);
                        this.label = true;
                        if (StateFlowKt.first(stateFlowImpl2, c01441, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                    }
                    MusicService.playQueue$default(musicService, (Queue) obj2, z, 4);
                    break;
                case 1:
                    boolean z3 = this.label;
                    if (!z3) {
                        ResultKt.throwOnFailure(obj);
                        Animatable animatable = (Animatable) this.this$0;
                        float f = z ? 1.0f : 0.8f;
                        this.label = true;
                        if (Animatable.animateTo$default(animatable, new Float(f), (AnimationSpec) obj2, null, null, this, 12) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z3) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 2:
                    boolean z4 = this.label;
                    if (!z4) {
                        ResultKt.throwOnFailure(obj);
                        if (!z) {
                            this.label = true;
                            if (AwaitKt.delay(100L, this) == coroutineSingletons) {
                                break;
                            }
                        }
                    } else if (!z4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                    }
                    try {
                        FocusRequester.m415requestFocus3ESFkO8$default((FocusRequester) this.this$0);
                        SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) obj2;
                        if (softwareKeyboardController != null) {
                            ((DelegatingSoftwareKeyboardController) softwareKeyboardController).show();
                            break;
                        }
                    } catch (Exception unused) {
                        return unit;
                    }
                    break;
                default:
                    boolean z5 = this.label;
                    if (!z5) {
                        ResultKt.throwOnFailure(obj);
                        HomeViewModel homeViewModel = (HomeViewModel) obj2;
                        stateFlowImpl = homeViewModel.forgottenFavorites;
                        Flow flowForgottenFavorites = homeViewModel.database.forgottenFavorites(System.currentTimeMillis());
                        this.this$0 = stateFlowImpl;
                        this.label = true;
                        objFirst = StateFlowKt.first(flowForgottenFavorites, this);
                        if (objFirst == coroutineSingletons) {
                            break;
                        }
                    } else if (!z5) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        stateFlowImpl = (StateFlowImpl) this.this$0;
                        ResultKt.throwOnFailure(obj);
                        objFirst = obj;
                    }
                    List mutableList = CollectionsKt.toMutableList((Iterable) CollectionsKt__IterablesKt.filterVideoSongs((List) objFirst, z));
                    Collections.shuffle(mutableList);
                    List listTake = CollectionsKt.take(mutableList, 20);
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, listTake);
                    break;
            }
            return unit;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01701(MusicService musicService, Queue queue, Continuation continuation, boolean z) {
            super(2, continuation);
            this.this$0 = musicService;
            this.$queue = queue;
            this.$playWhenReady = z;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01701(HomeViewModel homeViewModel, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$queue = homeViewModel;
            this.$playWhenReady = z;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01701(boolean z, FocusRequester focusRequester, SoftwareKeyboardController softwareKeyboardController, Continuation continuation) {
            super(2, continuation);
            this.$playWhenReady = z;
            this.this$0 = focusRequester;
            this.$queue = softwareKeyboardController;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MusicService$onCreate$19, reason: invalid class name */
    public final class AnonymousClass19 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId = 0;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public boolean Z$0;
        public byte label;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass19(SyncUtils syncUtils, boolean z, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.L$1 = syncUtils;
            this.Z$0 = z;
            this.L$0 = str;
            this.this$0 = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj2 = this.this$0;
            switch (b) {
                case 0:
                    AnonymousClass19 anonymousClass19 = new AnonymousClass19((MusicService) obj2, continuation);
                    anonymousClass19.L$0 = obj;
                    return anonymousClass19;
                case 1:
                    return new AnonymousClass19(this.Z$0, (LazyLayoutItemAnimation) this.L$1, (FiniteAnimationSpec) this.L$0, (GraphicsLayer) obj2, continuation);
                default:
                    return new AnonymousClass19((SyncUtils) this.L$1, this.Z$0, (String) this.L$0, (String) obj2, continuation);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
            }
            return ((AnonymousClass19) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00a0  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objFirst;
            boolean z;
            MediaMetadata mediaMetadata;
            Object lyrics;
            Object objAnimateTo$default;
            Object objIsLoggedIn;
            Object objM1522withRetryBWLJW6A;
            Object objM1522withRetryBWLJW6A2;
            byte b = this.$r8$classId;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            Object obj2 = this.this$0;
            Unit unit = Unit.INSTANCE;
            byte b2 = 0;
            Continuation continuation = null;
            switch (b) {
                case 0:
                    MusicService musicService = (MusicService) obj2;
                    Pair pair = (Pair) this.L$0;
                    byte b3 = this.label;
                    if (b3 == 0) {
                        ResultKt.throwOnFailure(obj);
                        MediaMetadata mediaMetadata2 = (MediaMetadata) pair.first;
                        boolean zBooleanValue = ((Boolean) pair.second).booleanValue();
                        if (zBooleanValue && mediaMetadata2 != null) {
                            MusicDatabase database = musicService.getDatabase();
                            Flow flowLyrics = database.$$delegate_0.lyrics(mediaMetadata2.id);
                            this.L$0 = null;
                            this.L$1 = mediaMetadata2;
                            this.Z$0 = zBooleanValue;
                            this.label = (byte) 1;
                            objFirst = StateFlowKt.first(flowLyrics, this);
                            if (objFirst == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            z = zBooleanValue;
                            mediaMetadata = mediaMetadata2;
                        }
                        return unit;
                    }
                    if (b3 != 1) {
                        if (b3 != 2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mediaMetadata = (MediaMetadata) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        lyrics = obj;
                        musicService.getDatabase().query(new MusicService$onCreate$19$$ExternalSyntheticLambda0(mediaMetadata, (LyricsWithProvider) lyrics, b2));
                        return unit;
                    }
                    boolean z2 = this.Z$0;
                    MediaMetadata mediaMetadata3 = (MediaMetadata) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    z = z2;
                    mediaMetadata = mediaMetadata3;
                    objFirst = obj;
                    if (objFirst == null) {
                        ImageLoader$Builder imageLoader$Builder = musicService.lyricsHelper;
                        if (imageLoader$Builder == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("lyricsHelper");
                            throw null;
                        }
                        this.L$0 = null;
                        this.L$1 = mediaMetadata;
                        this.Z$0 = z;
                        this.label = (byte) 2;
                        lyrics = imageLoader$Builder.getLyrics(mediaMetadata, this);
                        if (lyrics == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        musicService.getDatabase().query(new MusicService$onCreate$19$$ExternalSyntheticLambda0(mediaMetadata, (LyricsWithProvider) lyrics, b2));
                    }
                    return unit;
                case 1:
                    LazyLayoutItemAnimation lazyLayoutItemAnimation = (LazyLayoutItemAnimation) this.L$1;
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = lazyLayoutItemAnimation.isAppearanceAnimationInProgress$delegate;
                    Animatable animatable = lazyLayoutItemAnimation.visibilityAnimation;
                    byte b4 = this.label;
                    try {
                        if (b4 == 0) {
                            ResultKt.throwOnFailure(obj);
                            if (this.Z$0) {
                                Float f = new Float(CropImageView.DEFAULT_ASPECT_RATIO);
                                this.label = (byte) 1;
                                if (animatable.snapTo(f, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            }
                        } else {
                            if (b4 != 1) {
                                if (b4 != 2) {
                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ResultKt.throwOnFailure(obj);
                                objAnimateTo$default = obj;
                                return unit;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        Float f2 = new Float(1.0f);
                        FiniteAnimationSpec finiteAnimationSpec = (FiniteAnimationSpec) this.L$0;
                        LazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0 lazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0 = new LazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0((GraphicsLayer) obj2, lazyLayoutItemAnimation, b2);
                        this.label = (byte) 2;
                        objAnimateTo$default = Animatable.animateTo$default(animatable, f2, finiteAnimationSpec, null, lazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0, this, 4);
                        if (objAnimateTo$default == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return unit;
                    } finally {
                        parcelableSnapshotMutableState.setValue(Boolean.FALSE);
                    }
                default:
                    SyncUtils syncUtils = (SyncUtils) this.L$1;
                    String str = (String) obj2;
                    byte b5 = this.label;
                    if (b5 == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = (byte) 1;
                        int i = SyncUtils.$r8$clinit;
                        objIsLoggedIn = syncUtils.isLoggedIn(this);
                        if (objIsLoggedIn == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (b5 != 1) {
                            if (b5 == 2) {
                                ResultKt.throwOnFailure(obj);
                                objM1522withRetryBWLJW6A2 = ((Result) obj).value;
                                if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                                    Timber.Forest.getClass();
                                    ConnectionPool.e$1(new Object[0]);
                                }
                                return unit;
                            }
                            if (b5 != 3) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                            objM1522withRetryBWLJW6A = ((Result) obj).value;
                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                                Timber.Forest.getClass();
                                ConnectionPool.e$1(new Object[0]);
                            }
                            return unit;
                        }
                        ResultKt.throwOnFailure(obj);
                        objIsLoggedIn = obj;
                    }
                    if (!((Boolean) objIsLoggedIn).booleanValue()) {
                        Timber.Forest.getClass();
                        ConnectionPool.d(new Object[0]);
                    } else if (this.Z$0) {
                        SyncUtils$executeLikeSong$2$1 syncUtils$executeLikeSong$2$1 = new SyncUtils$executeLikeSong$2$1(str, continuation, (byte) 4);
                        this.label = (byte) 2;
                        objM1522withRetryBWLJW6A2 = syncUtils.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeLikeSong$2$1, this);
                        if (objM1522withRetryBWLJW6A2 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                        }
                    } else {
                        String str2 = (String) this.L$0;
                        if (str2 != null) {
                            SyncUtils$executeSaveEpisode$2$3 syncUtils$executeSaveEpisode$2$3 = new SyncUtils$executeSaveEpisode$2$3(str, str2, continuation, b2);
                            this.label = (byte) 3;
                            objM1522withRetryBWLJW6A = syncUtils.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeSaveEpisode$2$3, this);
                            if (objM1522withRetryBWLJW6A == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                            }
                        }
                    }
                    return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass19(MusicService musicService, Continuation continuation) {
            super(2, continuation);
            this.this$0 = musicService;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass19(boolean z, LazyLayoutItemAnimation lazyLayoutItemAnimation, FiniteAnimationSpec finiteAnimationSpec, GraphicsLayer graphicsLayer, Continuation continuation) {
            super(2, continuation);
            this.Z$0 = z;
            this.L$1 = lazyLayoutItemAnimation;
            this.L$0 = finiteAnimationSpec;
            this.this$0 = graphicsLayer;
        }
    }
}
