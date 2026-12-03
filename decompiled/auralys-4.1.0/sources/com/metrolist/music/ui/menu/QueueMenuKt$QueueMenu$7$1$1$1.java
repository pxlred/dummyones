package com.metrolist.music.ui.menu;

import android.content.Context;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SnackbarResult;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.datastore.core.DataStoreImpl$writeData$2;
import androidx.datastore.core.SimpleActor$offer$2;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleRegistry;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.navigation.compose.NavHostKt$NavHost$29$1;
import coil3.ImageLoader$Builder;
import coil3.RealImageLoader$execute$result$1;
import com.google.common.collect.ImmutableList;
import com.metrolist.innertubex.InnerTube$feedback$2;
import com.metrolist.innertubex.cipher.RemotePlayerConfigStore;
import com.metrolist.innertubex.extraction.YtConfigParserImpl;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda21;
import com.metrolist.music.constants.AddToPlaylistPosition;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.eq.data.EQProfileRepository;
import com.metrolist.music.eq.data.ParametricEQ;
import com.metrolist.music.lyrics.LyricsPlusProvider$$ExternalSyntheticLambda6;
import com.metrolist.music.lyrics.LyricsProvider;
import com.metrolist.music.lyrics.LyricsUtils;
import com.metrolist.music.lyrics.LyricsWithProvider;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.MusicService;
import com.metrolist.music.playback.MusicService$$ExternalSyntheticLambda7;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.playback.audio.VolumeNormalizationAudioProcessor;
import com.metrolist.music.ui.screens.equalizer.EQState;
import com.metrolist.music.ui.screens.equalizer.EQViewModel;
import com.metrolist.music.utils.DataStoreKt$get$2;
import com.metrolist.music.utils.SyncOperation;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.potoken.PoTokenGenerator;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.ws.RealWebSocket$$ExternalSyntheticLambda2;
import okio.Okio__OkioKt;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class QueueMenuKt$QueueMenu$7$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $context;
    public Object $database;
    public Object $librarySong$delegate;
    public Object $mediaMetadata;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object $syncUtils;
    public Object L$0;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueMenuKt$QueueMenu$7$1$1$1(RealWebSocket$$ExternalSyntheticLambda2 realWebSocket$$ExternalSyntheticLambda2, MusicService musicService, VolumeNormalizationAudioProcessor volumeNormalizationAudioProcessor, String str, boolean z, Double d, Double d2, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 4;
        this.L$0 = realWebSocket$$ExternalSyntheticLambda2;
        this.$database = musicService;
        this.$mediaMetadata = volumeNormalizationAudioProcessor;
        this.$librarySong$delegate = str;
        this.label = z;
        this.$syncUtils = d;
        this.$context = d2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$context;
        Object obj3 = this.$syncUtils;
        switch (b) {
            case 0:
                QueueMenuKt$QueueMenu$7$1$1$1 queueMenuKt$QueueMenu$7$1$1$1 = new QueueMenuKt$QueueMenu$7$1$1$1(this.$database, this.$mediaMetadata, this.$librarySong$delegate, obj3, obj2, continuation, (byte) 0);
                queueMenuKt$QueueMenu$7$1$1$1.L$0 = obj;
                return queueMenuKt$QueueMenu$7$1$1$1;
            case 1:
                return new QueueMenuKt$QueueMenu$7$1$1$1((Lifecycle) this.$librarySong$delegate, (CoroutineScope) obj3, (SimpleActor$offer$2) obj2, continuation);
            case 2:
                QueueMenuKt$QueueMenu$7$1$1$1 queueMenuKt$QueueMenu$7$1$1$12 = new QueueMenuKt$QueueMenu$7$1$1$1((YtConfigParserImpl) this.$mediaMetadata, (String) this.$librarySong$delegate, (Ref$ObjectRef) obj3, (Ref$ObjectRef) obj2, continuation);
                queueMenuKt$QueueMenu$7$1$1$12.L$0 = obj;
                return queueMenuKt$QueueMenu$7$1$1$12;
            case 3:
                return new QueueMenuKt$QueueMenu$7$1$1$1((MediaMetadata) this.$mediaMetadata, (List) obj3, (ImageLoader$Builder) obj2, continuation);
            case 4:
                return new QueueMenuKt$QueueMenu$7$1$1$1((RealWebSocket$$ExternalSyntheticLambda2) this.L$0, (MusicService) this.$database, (VolumeNormalizationAudioProcessor) this.$mediaMetadata, (String) this.$librarySong$delegate, this.label, (Double) obj3, (Double) obj2, continuation);
            case 5:
                return new QueueMenuKt$QueueMenu$7$1$1$1((MusicDatabase) this.$database, (AddToPlaylistPosition) this.L$0, (Function0) this.$mediaMetadata, (MutableState) this.$librarySong$delegate, (MutableState) obj3, (MutableState) obj2, continuation);
            case 6:
                return new QueueMenuKt$QueueMenu$7$1$1$1((SnackbarHostState) this.L$0, (String) this.$database, (String) this.$mediaMetadata, (PlayerConnection) obj3, (SnapshotStateList) obj2, (MutableState) this.$librarySong$delegate, continuation);
            case 7:
                return new QueueMenuKt$QueueMenu$7$1$1$1(this.$database, this.$mediaMetadata, this.$librarySong$delegate, obj3, obj2, continuation, (byte) 7);
            default:
                return new QueueMenuKt$QueueMenu$7$1$1$1((MutableState) this.$librarySong$delegate, (MutableState) this.L$0, (MutableState) this.$database, (MutableState) this.$mediaMetadata, (MutableState) obj3, (String) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Exception {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case 4:
                ((QueueMenuKt$QueueMenu$7$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                break;
        }
        return ((QueueMenuKt$QueueMenu$7$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:132|265|133|134|269|135|136|137|(2:139|303)|272|140|141|(1:150)|(2:158|160)|161|130|(2:164|165)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:117|(3:267|118|119)|272|140|141|(4:(1:160)|161|130|(17:132|265|133|134|269|135|136|137|(2:139|303)|272|140|141|(1:150)|(2:158|160)|161|130|(2:164|165)(0))(0))(4:152|(1:155)|156|304)) */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x03a6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03a8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03a9, code lost:
    
        r2 = r19;
        r5 = r22;
     */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:313:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:138:0x039d -> B:272:0x03a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x03b2 -> B:141:0x03a3). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objFirstOrNull;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Job job;
        LifecycleEventObserver lifecycleEventObserver;
        Job job2;
        LifecycleEventObserver lifecycleEventObserver2;
        Object signatureTimestamp;
        Ref$ObjectRef ref$ObjectRef3;
        Iterator it;
        String str;
        ImageLoader$Builder imageLoader$Builder;
        Exception e;
        Result result;
        Object objWithTimeoutOrNull;
        Throwable thM1866exceptionOrNullimpl;
        Object obj2;
        boolean z;
        Object objShowSnackbar$default;
        String str2;
        Object value;
        byte b = this.$r8$classId;
        byte b2 = 3;
        byte b3 = 4;
        int i = 0;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Object obj3 = this.$context;
        Object obj4 = this.$syncUtils;
        switch (b) {
            case 0:
                MediaMetadata mediaMetadata = (MediaMetadata) this.$mediaMetadata;
                MusicDatabase musicDatabase = (MusicDatabase) this.$database;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                boolean z2 = this.label;
                if (!z2) {
                    ResultKt.throwOnFailure(obj);
                    musicDatabase.transaction(new SongMenuKt$$ExternalSyntheticLambda4(mediaMetadata, (MutableState) this.$librarySong$delegate, b3));
                    Flow flowSong = musicDatabase.$$delegate_0.song(mediaMetadata.id);
                    this.L$0 = coroutineScope;
                    this.label = true;
                    objFirstOrNull = StateFlowKt.firstOrNull(flowSong, this);
                    if (objFirstOrNull == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (!z2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    objFirstOrNull = obj;
                }
                Song song = (Song) objFirstOrNull;
                if (song == null) {
                    return unit;
                }
                SyncUtils syncUtils = (SyncUtils) obj4;
                Context context = (Context) obj3;
                SongEntity songEntity = song.song;
                if (songEntity.isEpisode) {
                    boolean z3 = songEntity.inLibrary != null;
                    musicDatabase.query(new MusicService$$ExternalSyntheticLambda7(songEntity, z3, (byte) 2));
                    AwaitKt.launch$default(coroutineScope, null, null, new DataStoreImpl$writeData$2(z3, musicDatabase, (Object) songEntity, context, (Continuation) null, (byte) 2), 3);
                    return unit;
                }
                SongEntity songEntity2 = songEntity.toggleLike(true);
                musicDatabase.query(new SongMenuKt$$ExternalSyntheticLambda60(songEntity2, (byte) 2));
                syncUtils.getClass();
                syncUtils.enqueue(new SyncOperation.LikeSong(songEntity2));
                return unit;
            case 1:
                Lifecycle lifecycle = (Lifecycle) this.$librarySong$delegate;
                boolean z4 = this.label;
                if (z4) {
                    if (!z4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ref$ObjectRef = (Ref$ObjectRef) this.$database;
                    ref$ObjectRef2 = (Ref$ObjectRef) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        job2 = (Job) ref$ObjectRef2.element;
                        if (job2 != null) {
                            job2.cancel(null);
                        }
                        lifecycleEventObserver2 = (LifecycleEventObserver) ref$ObjectRef.element;
                        if (lifecycleEventObserver2 != null) {
                            return unit;
                        }
                        lifecycle.removeObserver(lifecycleEventObserver2);
                        return unit;
                    } catch (Throwable th) {
                        th = th;
                        job = (Job) ref$ObjectRef2.element;
                        if (job != null) {
                        }
                        lifecycleEventObserver = (LifecycleEventObserver) ref$ObjectRef.element;
                        if (lifecycleEventObserver != null) {
                        }
                        throw th;
                    }
                }
                ResultKt.throwOnFailure(obj);
                if (((LifecycleRegistry) lifecycle).state == Lifecycle.State.DESTROYED) {
                    return unit;
                }
                final Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
                ref$ObjectRef = new Ref$ObjectRef();
                try {
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    final CoroutineScope coroutineScope2 = (CoroutineScope) obj4;
                    final SimpleActor$offer$2 simpleActor$offer$2 = (SimpleActor$offer$2) obj3;
                    this.L$0 = ref$ObjectRef4;
                    this.$database = ref$ObjectRef;
                    this.$mediaMetadata = coroutineScope2;
                    this.label = true;
                    final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, Okio__OkioKt.intercepted(this));
                    cancellableContinuationImpl.initCancellability();
                    Lifecycle.Event.Companion.getClass();
                    final Lifecycle.Event event = Lifecycle.Event.ON_START;
                    final Lifecycle.Event eventDownFrom = Lifecycle.Event.Companion.downFrom(state);
                    final MutexImpl mutexImpl = new MutexImpl();
                    LifecycleEventObserver lifecycleEventObserver3 = new LifecycleEventObserver() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event2) {
                            Lifecycle.Event event3 = event;
                            Ref$ObjectRef ref$ObjectRef5 = ref$ObjectRef4;
                            if (event2 == event3) {
                                ref$ObjectRef5.element = AwaitKt.launch$default(coroutineScope2, null, null, new NavHostKt$NavHost$29$1(mutexImpl, simpleActor$offer$2, null, (byte) 4), 3);
                                return;
                            }
                            if (event2 == eventDownFrom) {
                                Job job3 = (Job) ref$ObjectRef5.element;
                                if (job3 != null) {
                                    job3.cancel(null);
                                }
                                ref$ObjectRef5.element = null;
                            }
                            if (event2 == Lifecycle.Event.ON_DESTROY) {
                                cancellableContinuationImpl.resumeWith(Unit.INSTANCE);
                            }
                        }
                    };
                    ref$ObjectRef.element = lifecycleEventObserver3;
                    lifecycle.addObserver(lifecycleEventObserver3);
                    if (cancellableContinuationImpl.getResult() == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    ref$ObjectRef2 = ref$ObjectRef4;
                    job2 = (Job) ref$ObjectRef2.element;
                    if (job2 != null) {
                    }
                    lifecycleEventObserver2 = (LifecycleEventObserver) ref$ObjectRef.element;
                    if (lifecycleEventObserver2 != null) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    ref$ObjectRef2 = ref$ObjectRef4;
                    job = (Job) ref$ObjectRef2.element;
                    if (job != null) {
                        job.cancel(null);
                    }
                    lifecycleEventObserver = (LifecycleEventObserver) ref$ObjectRef.element;
                    if (lifecycleEventObserver != null) {
                        lifecycle.removeObserver(lifecycleEventObserver);
                    }
                    throw th;
                }
            case 2:
                Ref$ObjectRef ref$ObjectRef5 = (Ref$ObjectRef) obj3;
                Ref$ObjectRef ref$ObjectRef6 = (Ref$ObjectRef) obj4;
                YtConfigParserImpl ytConfigParserImpl = (YtConfigParserImpl) this.$mediaMetadata;
                String str3 = (String) this.L$0;
                boolean z5 = this.label;
                if (!z5) {
                    ResultKt.throwOnFailure(obj);
                    String strExtractPlayerUrl$com_github_MetrolistGroup_innertubex = ytConfigParserImpl.extractPlayerUrl$com_github_MetrolistGroup_innertubex(str3);
                    if (strExtractPlayerUrl$com_github_MetrolistGroup_innertubex == null) {
                        return Boolean.FALSE;
                    }
                    MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(YtConfigParserImpl.VISITOR_DATA_REGEX, str3);
                    if ((matcherMatchResultFind$default != null ? (String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(1) : null) != null) {
                        MatcherMatchResult matcherMatchResultFind$default2 = Regex.find$default(YtConfigParserImpl.CLIENT_VERSION_REGEX, str3);
                        if ((matcherMatchResultFind$default2 != null ? (String) ((ReversedListReadOnly) matcherMatchResultFind$default2.getGroupValues()).get(1) : null) != null) {
                            if (Intrinsics.areEqual((String) this.$librarySong$delegate, "embed")) {
                                MatcherMatchResult matcherMatchResultFind$default3 = Regex.find$default(YtConfigParserImpl.ENCRYPTED_HOST_FLAGS_REGEX, str3);
                                if ((matcherMatchResultFind$default3 != null ? (String) ((ReversedListReadOnly) matcherMatchResultFind$default3.getGroupValues()).get(1) : null) == null) {
                                    return Boolean.FALSE;
                                }
                            }
                            if (YtConfigParserImpl.extractSignatureTimestamp$com_github_MetrolistGroup_innertubex(str3) != null) {
                                return Boolean.TRUE;
                            }
                            if (!Intrinsics.areEqual(ref$ObjectRef6.element, strExtractPlayerUrl$com_github_MetrolistGroup_innertubex)) {
                                ref$ObjectRef6.element = strExtractPlayerUrl$com_github_MetrolistGroup_innertubex;
                                RemotePlayerConfigStore remotePlayerConfigStore = ytConfigParserImpl.remotePlayerConfigStore;
                                this.L$0 = null;
                                this.$database = ref$ObjectRef5;
                                this.label = true;
                                signatureTimestamp = remotePlayerConfigStore.getSignatureTimestamp(strExtractPlayerUrl$com_github_MetrolistGroup_innertubex, this);
                                if (signatureTimestamp == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                ref$ObjectRef3 = ref$ObjectRef5;
                            }
                            return Boolean.valueOf(ref$ObjectRef5.element != null);
                        }
                    }
                    return Boolean.FALSE;
                }
                if (!z5) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Ref$ObjectRef ref$ObjectRef7 = (Ref$ObjectRef) this.$database;
                ResultKt.throwOnFailure(obj);
                ref$ObjectRef3 = ref$ObjectRef7;
                signatureTimestamp = obj;
                ref$ObjectRef3.element = (Integer) signatureTimestamp;
                return Boolean.valueOf(ref$ObjectRef5.element != null);
            case 3:
                ImageLoader$Builder imageLoader$Builder2 = (ImageLoader$Builder) obj3;
                MediaMetadata mediaMetadata2 = (MediaMetadata) this.$mediaMetadata;
                boolean z6 = this.label;
                if (!z6) {
                    ResultKt.throwOnFailure(obj);
                    LyricsUtils lyricsUtils = LyricsUtils.INSTANCE;
                    String strCleanTitleForSearch = LyricsUtils.cleanTitleForSearch(mediaMetadata2.title);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj5 : (List) obj4) {
                        if (((LyricsProvider) obj5).isEnabled((Context) imageLoader$Builder2.application)) {
                            arrayList.add(obj5);
                        }
                    }
                    ConnectionPool connectionPool = Timber.Forest;
                    connectionPool.tag("LyricsHelper");
                    CollectionsKt.joinToString$default(mediaMetadata2.artists, null, null, null, new LyricsPlusProvider$$ExternalSyntheticLambda6(b2), 31);
                    ConnectionPool.d(new Object[0]);
                    connectionPool.tag("LyricsHelper");
                    "Enabled providers in order: ".concat(CollectionsKt.joinToString$default(arrayList, null, null, null, new LyricsPlusProvider$$ExternalSyntheticLambda6(b3), 31));
                    ConnectionPool.d(new Object[0]);
                    it = arrayList.iterator();
                    str = strCleanTitleForSearch;
                    if (!it.hasNext()) {
                    }
                } else {
                    if (!z6) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    LyricsProvider lyricsProvider = (LyricsProvider) this.$librarySong$delegate;
                    it = (Iterator) this.$database;
                    String str4 = (String) this.L$0;
                    try {
                        try {
                            ResultKt.throwOnFailure(obj);
                            objWithTimeoutOrNull = obj;
                            imageLoader$Builder = imageLoader$Builder2;
                        } catch (CancellationException e2) {
                            throw e2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        imageLoader$Builder = imageLoader$Builder2;
                        Timber.Forest.tag("LyricsHelper");
                        lyricsProvider.getName();
                        e.getMessage();
                        ConnectionPool.w(new Object[0]);
                        result = null;
                        str = str4;
                        if (result == null) {
                        }
                        if (result != null) {
                        }
                        Timber.Forest.tag("LyricsHelper");
                        lyricsProvider.getName();
                        ConnectionPool.w(new Object[0]);
                        imageLoader$Builder2 = imageLoader$Builder;
                        if (!it.hasNext()) {
                        }
                    }
                    result = (Result) objWithTimeoutOrNull;
                    str = str4;
                    if (result == null && !((z = (obj2 = result.value) instanceof Result.Failure))) {
                        Timber.Forest.tag("LyricsHelper");
                        lyricsProvider.getName();
                        ConnectionPool.i(new Object[0]);
                        LyricsUtils lyricsUtils2 = LyricsUtils.INSTANCE;
                        Object obj6 = z ? null : obj2;
                        obj6.getClass();
                        return new LyricsWithProvider(LyricsUtils.filterLyricsCreditLines((String) obj6), lyricsProvider.getName());
                    }
                    if (result != null && (thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(result.value)) != null) {
                        thM1866exceptionOrNullimpl.getMessage();
                    }
                    Timber.Forest.tag("LyricsHelper");
                    lyricsProvider.getName();
                    ConnectionPool.w(new Object[0]);
                    imageLoader$Builder2 = imageLoader$Builder;
                    if (!it.hasNext()) {
                        LyricsProvider lyricsProvider2 = (LyricsProvider) it.next();
                        Timber.Forest.tag("LyricsHelper");
                        lyricsProvider2.getName();
                        ConnectionPool.d(new Object[0]);
                        try {
                        } catch (Exception e4) {
                            e = e4;
                            imageLoader$Builder = imageLoader$Builder2;
                            break;
                        }
                        imageLoader$Builder = imageLoader$Builder2;
                        InnerTube$feedback$2 innerTube$feedback$2 = new InnerTube$feedback$2((Object) lyricsProvider2, (Object) imageLoader$Builder, this.$mediaMetadata, (Object) str, (Continuation) null, (byte) 11);
                        lyricsProvider = lyricsProvider2;
                        str4 = str;
                        this.L$0 = str4;
                        this.$database = it;
                        this.$librarySong$delegate = lyricsProvider;
                        this.label = true;
                        objWithTimeoutOrNull = AwaitKt.withTimeoutOrNull(PoTokenGenerator.POTOKEN_TIMEOUT_MS, innerTube$feedback$2, this);
                        if (objWithTimeoutOrNull == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        result = (Result) objWithTimeoutOrNull;
                        str = str4;
                        if (result == null) {
                        }
                        if (result != null) {
                            thM1866exceptionOrNullimpl.getMessage();
                        }
                        Timber.Forest.tag("LyricsHelper");
                        lyricsProvider.getName();
                        ConnectionPool.w(new Object[0]);
                        imageLoader$Builder2 = imageLoader$Builder;
                        if (!it.hasNext()) {
                            Timber.Forest.tag("LyricsHelper");
                            ConnectionPool.w(new Object[0]);
                            return new LyricsWithProvider("LYRICS_NOT_FOUND", "");
                        }
                    }
                }
            case 4:
                VolumeNormalizationAudioProcessor volumeNormalizationAudioProcessor = (VolumeNormalizationAudioProcessor) this.$mediaMetadata;
                String str5 = (String) this.$librarySong$delegate;
                MusicService musicService = (MusicService) this.$database;
                ResultKt.throwOnFailure(obj);
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) ((RealWebSocket$$ExternalSyntheticLambda2) this.L$0).invoke();
                if (exoPlayerImpl != null && musicService.playerNormalizationProcessors.get(exoPlayerImpl) == volumeNormalizationAudioProcessor) {
                    MediaItem currentMediaItem = exoPlayerImpl.getCurrentMediaItem();
                    if (Intrinsics.areEqual(currentMediaItem != null ? currentMediaItem.mediaId : null, str5)) {
                        ExoPlayerImpl exoPlayerImpl2 = musicService.player;
                        boolean z7 = exoPlayerImpl2 != null && exoPlayerImpl == exoPlayerImpl2;
                        if (!this.label || ((Double) obj4) != null || ((Double) obj3) != null || !z7 || !Intrinsics.areEqual(musicService.cachedNormalizationMediaId, str5)) {
                            if (z7) {
                                musicService.loudnessSetupGeneration++;
                                StandaloneCoroutine standaloneCoroutine = musicService.loudnessSetupJob;
                                if (standaloneCoroutine != null) {
                                    standaloneCoroutine.cancel(null);
                                }
                                musicService.loudnessSetupJob = null;
                            }
                            musicService.applyAudioNormalization(volumeNormalizationAudioProcessor, (String) this.$librarySong$delegate, (Double) obj4, (Double) obj3, z7);
                        }
                    }
                }
                return unit;
            case 5:
                boolean z8 = this.label;
                if (!z8) {
                    ResultKt.throwOnFailure(obj);
                    MusicDatabase musicDatabase2 = (MusicDatabase) this.$database;
                    Playlist playlist = (Playlist) ((MutableState) this.$librarySong$delegate).getValue();
                    playlist.getClass();
                    List list = (List) ((MutableState) obj4).getValue();
                    list.getClass();
                    MutableState mutableState = (MutableState) obj3;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj7 : list) {
                        if (!((List) mutableState.getValue()).contains((String) obj7)) {
                            arrayList2.add(obj7);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj8 = arrayList2.get(i);
                        i++;
                        arrayList3.add(new Pair((String) obj8, null));
                    }
                    boolean z9 = ((AddToPlaylistPosition) this.L$0).prepend;
                    this.label = true;
                    if (musicDatabase2.$$delegate_0.addSongsToPlaylist(playlist, arrayList3, z9, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (!z8) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ((Function0) this.$mediaMetadata).invoke();
                return unit;
            case 6:
                MutableState mutableState2 = (MutableState) this.$librarySong$delegate;
                PlayerConnection playerConnection = (PlayerConnection) obj4;
                boolean z10 = this.label;
                if (!z10) {
                    ResultKt.throwOnFailure(obj);
                    SnackbarHostState snackbarHostState = (SnackbarHostState) this.L$0;
                    String str6 = (String) this.$database;
                    String str7 = (String) this.$mediaMetadata;
                    this.label = true;
                    objShowSnackbar$default = SnackbarHostState.showSnackbar$default(snackbarHostState, str6, str7, this, 4);
                    if (objShowSnackbar$default == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (!z10) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    objShowSnackbar$default = obj;
                }
                if (((SnackbarResult) objShowSnackbar$default) != SnackbarResult.ActionPerformed) {
                    return unit;
                }
                ExoPlayerImpl playerSafe = playerConnection.getPlayerSafe();
                MediaItem mediaItem = ((Timeline.Window) mutableState2.getValue()).mediaItem;
                playerSafe.getClass();
                playerSafe.addMediaItems(ImmutableList.of((Object) mediaItem));
                playerConnection.getPlayerSafe().moveMediaItem(((SnapshotStateList) obj3).size(), ((Timeline.Window) mutableState2.getValue()).firstPeriodIndex);
                return unit;
            case 7:
                EQViewModel eQViewModel = (EQViewModel) obj4;
                MainActivity$$ExternalSyntheticLambda21 mainActivity$$ExternalSyntheticLambda21 = (MainActivity$$ExternalSyntheticLambda21) this.$mediaMetadata;
                InputStream inputStream = (InputStream) this.$database;
                boolean z11 = this.label;
                try {
                    if (!z11) {
                        ResultKt.throwOnFailure(obj);
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
                        try {
                            String text = RegexKt.readText(bufferedReader);
                            bufferedReader.close();
                            inputStream.close();
                            ParametricEQ text2 = RegexKt.parseText(text);
                            ArrayList arrayListValidate = RegexKt.validate(text2);
                            if (!arrayListValidate.isEmpty()) {
                                mainActivity$$ExternalSyntheticLambda21.invoke(new Exception("Invalid EQ file: " + CollectionsKt.first((List) arrayListValidate)));
                                return unit;
                            }
                            String strRemoveSuffix = StringsKt.removeSuffix((String) this.$librarySong$delegate, ".txt");
                            EQProfileRepository eQProfileRepository = eQViewModel.eqProfileRepository;
                            this.L$0 = strRemoveSuffix;
                            this.label = true;
                            eQProfileRepository.getClass();
                            DefaultScheduler defaultScheduler = Dispatchers.Default;
                            Object objWithContext = AwaitKt.withContext(DefaultIoScheduler.INSTANCE, new DataStoreKt$get$2((Object) strRemoveSuffix, (Object) text2, (Object) eQProfileRepository, (Continuation) null, (byte) 3), this);
                            if (objWithContext != coroutineSingletons) {
                                objWithContext = unit;
                            }
                            if (objWithContext == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            str2 = strRemoveSuffix;
                        } finally {
                        }
                    } else {
                        if (!z11) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        str2 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    StateFlowImpl stateFlowImpl = eQViewModel._state;
                    do {
                        value = stateFlowImpl.getValue();
                    } while (!stateFlowImpl.compareAndSet(value, EQState.copy$default((EQState) value, null, null, "Successfully imported " + str2, null, 11)));
                    ((RealWebSocket$$ExternalSyntheticLambda2) obj3).invoke();
                    return unit;
                } catch (Exception e5) {
                    mainActivity$$ExternalSyntheticLambda21.invoke(new Exception(Fragment$5$$ExternalSyntheticOutline0.m("Failed to import EQ profile: ", e5.getMessage())));
                    return unit;
                }
            default:
                MutableState mutableState3 = (MutableState) this.$librarySong$delegate;
                boolean z12 = this.label;
                if (!z12) {
                    ResultKt.throwOnFailure(obj);
                    mutableState3.setValue(Boolean.TRUE);
                    ((MutableState) this.L$0).setValue(null);
                    DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                    RealImageLoader$execute$result$1 realImageLoader$execute$result$1 = new RealImageLoader$execute$result$1(this.$database, this.$mediaMetadata, obj4, obj3, this.L$0, (Continuation) null, (byte) 17);
                    this.label = true;
                    if (AwaitKt.withContext(defaultIoScheduler, realImageLoader$execute$result$1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (!z12) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                mutableState3.setValue(Boolean.FALSE);
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueMenuKt$QueueMenu$7$1$1$1(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, String str, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 8;
        this.$librarySong$delegate = mutableState;
        this.L$0 = mutableState2;
        this.$database = mutableState3;
        this.$mediaMetadata = mutableState4;
        this.$syncUtils = mutableState5;
        this.$context = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueMenuKt$QueueMenu$7$1$1$1(Lifecycle lifecycle, CoroutineScope coroutineScope, SimpleActor$offer$2 simpleActor$offer$2, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 1;
        this.$librarySong$delegate = lifecycle;
        this.$syncUtils = coroutineScope;
        this.$context = simpleActor$offer$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueMenuKt$QueueMenu$7$1$1$1(YtConfigParserImpl ytConfigParserImpl, String str, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 2;
        this.$mediaMetadata = ytConfigParserImpl;
        this.$librarySong$delegate = str;
        this.$syncUtils = ref$ObjectRef;
        this.$context = ref$ObjectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueMenuKt$QueueMenu$7$1$1$1(MusicDatabase musicDatabase, AddToPlaylistPosition addToPlaylistPosition, Function0 function0, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 5;
        this.$database = musicDatabase;
        this.L$0 = addToPlaylistPosition;
        this.$mediaMetadata = function0;
        this.$librarySong$delegate = mutableState;
        this.$syncUtils = mutableState2;
        this.$context = mutableState3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueMenuKt$QueueMenu$7$1$1$1(MediaMetadata mediaMetadata, List list, ImageLoader$Builder imageLoader$Builder, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 3;
        this.$mediaMetadata = mediaMetadata;
        this.$syncUtils = list;
        this.$context = imageLoader$Builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ QueueMenuKt$QueueMenu$7$1$1$1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$database = obj;
        this.$mediaMetadata = obj2;
        this.$librarySong$delegate = obj3;
        this.$syncUtils = obj4;
        this.$context = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueMenuKt$QueueMenu$7$1$1$1(SnackbarHostState snackbarHostState, String str, String str2, PlayerConnection playerConnection, SnapshotStateList snapshotStateList, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 6;
        this.L$0 = snackbarHostState;
        this.$database = str;
        this.$mediaMetadata = str2;
        this.$syncUtils = playerConnection;
        this.$context = snapshotStateList;
        this.$librarySong$delegate = mutableState;
    }
}
