package androidx.datastore.core;

import android.content.Context;
import androidx.media3.common.MediaItem;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.pages.PlaylistPage;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.PlaylistSong;
import com.metrolist.music.db.entities.SetVideoIdEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.extensions.ContextExtKt$isSyncEnabled$1;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.MusicService;
import com.metrolist.music.playback.MusicService$handleAlarmTrigger$2;
import com.metrolist.music.playback.alarm.MusicAlarmStore$loadBlocking$1;
import com.metrolist.music.playback.queues.ListQueue;
import io.ktor.http.MimesKt$$ExternalSyntheticLambda0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.random.AbstractPlatformRandom;
import kotlin.random.Random;
import kotlin.text.HexFormatKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class DataStoreImpl$writeData$2 extends SuspendLambda implements Function2 {
    public Object $newData;
    public Object $newVersion;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ boolean $updateCache;
    public Object L$0;
    public Object L$1;
    public byte label;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$writeData$2(boolean z, MusicDatabase musicDatabase, PlaylistItem playlistItem, List list, Context context, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 4;
        this.$updateCache = z;
        this.L$1 = musicDatabase;
        this.$newVersion = playlistItem;
        this.$newData = list;
        this.this$0 = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.this$0;
        switch (b) {
            case 0:
                DataStoreImpl$writeData$2 dataStoreImpl$writeData$2 = new DataStoreImpl$writeData$2((Ref$IntRef) this.$newVersion, (DataStoreImpl) obj2, this.$newData, this.$updateCache, continuation);
                dataStoreImpl$writeData$2.L$0 = obj;
                return dataStoreImpl$writeData$2;
            case 1:
                return new DataStoreImpl$writeData$2((String) this.L$0, this.$updateCache, (MusicService) this.$newData, (String) obj2, continuation);
            case 2:
                return new DataStoreImpl$writeData$2(this.$updateCache, (MusicDatabase) this.L$1, this.$newVersion, (Context) obj2, continuation, (byte) 2);
            case 3:
                return new DataStoreImpl$writeData$2(this.$updateCache, (MusicDatabase) this.L$1, this.$newVersion, (Context) obj2, continuation, (byte) 3);
            default:
                return new DataStoreImpl$writeData$2(this.$updateCache, (MusicDatabase) this.L$1, (PlaylistItem) this.$newVersion, (List) this.$newData, (Context) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
        }
        return ((DataStoreImpl$writeData$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
    }

    /* JADX WARN: Code restructure failed: missing block: B:240:0x052e, code lost:
    
        if (r0 == r8) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a1, code lost:
    
        if (r7 != r8) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0451 A[Catch: all -> 0x04ad, TryCatch #0 {all -> 0x04ad, blocks: (B:175:0x039c, B:206:0x0451, B:207:0x0472, B:209:0x0478, B:211:0x0480, B:213:0x0484, B:215:0x0489, B:216:0x048c, B:217:0x048d, B:218:0x0491, B:179:0x03ad, B:201:0x0431, B:180:0x03b4, B:181:0x03b9, B:187:0x03d6, B:189:0x03de, B:191:0x03e4, B:194:0x03f6, B:195:0x0403, B:197:0x0409, B:198:0x041d, B:184:0x03c2), top: B:250:0x0389 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:262:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:267:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:269:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:273:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:274:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:276:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9 A[LOOP:0: B:38:0x00c3->B:40:0x00c9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00de A[LOOP:1: B:42:0x00dc->B:43:0x00de, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ff A[LOOP:2: B:45:0x00fd->B:46:0x00ff, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0205  */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws IOException {
        FileWriteScope fileWriteScope;
        Object num;
        Ref$IntRef ref$IntRef;
        Object objWithContext;
        Object objWithContext2;
        ArrayList arrayList;
        DefaultIoScheduler defaultIoScheduler;
        MusicService.AnonymousClass15 anonymousClass15;
        List listBuild;
        String str;
        Object objM993addEpisodeToSavedEpisodesgIAlus;
        Object setVideoId;
        String str2;
        Object objM1032removeEpisodeFromSavedEpisodes0E7RQCE;
        int i;
        int i2;
        Object objM993addEpisodeToSavedEpisodesgIAlus2;
        Object setVideoId2;
        String str3;
        Object objM1032removeEpisodeFromSavedEpisodes0E7RQCE2;
        int i3;
        int i4;
        Object objFirst;
        Playlist playlist;
        List list;
        Object objM1025playlistgIAlus;
        Object objCompletedLibrary;
        Iterator it;
        int size;
        int i5;
        ArrayList arrayList2;
        int size2;
        int i6;
        Object objM1037savePodcast0E7RQCE;
        int i7;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.this$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z = this.$updateCache;
        byte b2 = 3;
        byte b3 = 2;
        Continuation continuation = null;
        switch (b) {
            case 0:
                Object obj3 = this.$newData;
                DataStoreImpl dataStoreImpl = (DataStoreImpl) obj2;
                Ref$IntRef ref$IntRef2 = (Ref$IntRef) this.$newVersion;
                byte b4 = this.label;
                if (b4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    fileWriteScope = (FileWriteScope) this.L$0;
                    SingleProcessCoordinator coordinator = dataStoreImpl.getCoordinator();
                    this.L$0 = fileWriteScope;
                    this.L$1 = ref$IntRef2;
                    this.label = (byte) 1;
                    num = new Integer(((AtomicInteger) coordinator.version.delegate).incrementAndGet());
                    if (num != coroutineSingletons) {
                        ref$IntRef = ref$IntRef2;
                    }
                    return coroutineSingletons;
                }
                if (b4 != 1) {
                    if (b4 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (!z) {
                        return unit;
                    }
                    dataStoreImpl.inMemoryCache.tryUpdate(new Data(obj3 != null ? obj3.hashCode() : 0, ref$IntRef2.element, obj3));
                    return unit;
                }
                ref$IntRef = (Ref$IntRef) this.L$1;
                fileWriteScope = (FileWriteScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                num = obj;
                ref$IntRef.element = ((Number) num).intValue();
                this.L$0 = null;
                this.L$1 = null;
                this.label = (byte) 2;
                if (fileWriteScope.closed.get()) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("This scope has already been closed.");
                    return null;
                }
                Object objRunFileDiagnosticsIfNotCorruption = FileStorageKt.runFileDiagnosticsIfNotCorruption(fileWriteScope.file, new FileWriteScope$writeData$2(fileWriteScope, obj3, null), this);
                if (objRunFileDiagnosticsIfNotCorruption != coroutineSingletons) {
                    objRunFileDiagnosticsIfNotCorruption = unit;
                    break;
                }
                break;
            case 1:
                String str4 = (String) this.L$0;
                String str5 = (String) obj2;
                MusicService musicService = (MusicService) this.$newData;
                byte b5 = this.label;
                try {
                    if (b5 == 0) {
                        ResultKt.throwOnFailure(obj);
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        DefaultIoScheduler defaultIoScheduler2 = DefaultIoScheduler.INSTANCE;
                        MusicService$handleAlarmTrigger$2 musicService$handleAlarmTrigger$2 = new MusicService$handleAlarmTrigger$2(musicService, str5, continuation, (byte) 4);
                        this.label = (byte) 1;
                        objWithContext = AwaitKt.withContext(defaultIoScheduler2, musicService$handleAlarmTrigger$2, this);
                        if (objWithContext == coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (b5 != 1) {
                        if (b5 == 2) {
                            ResultKt.throwOnFailure(obj);
                            return unit;
                        }
                        if (b5 == 3) {
                            ?? r1 = (List) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            objWithContext2 = obj;
                            arrayList = r1;
                            String str6 = (String) objWithContext2;
                            DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                            defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                            anonymousClass15 = new MusicService.AnonymousClass15((byte) 2, musicService, null);
                            this.L$1 = arrayList;
                            this.$newVersion = str6;
                            this.label = (byte) 4;
                            if (AwaitKt.withContext(defaultIoScheduler, anonymousClass15, this) != coroutineSingletons) {
                                listBuild = arrayList;
                                str = str6;
                                if (z) {
                                }
                                musicService.player.stop();
                                musicService.player.clearMediaItems();
                                musicService.playQueue(new ListQueue(str, listBuild, 0, 0L), true, false);
                                return unit;
                            }
                            return coroutineSingletons;
                        }
                        if (b5 != 4) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        String str7 = (String) this.$newVersion;
                        listBuild = (List) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        str = str7;
                        if (z) {
                            AbstractPlatformRandom abstractPlatformRandom = Random.defaultRandom;
                            int iNextInt = Random.defaultRandom.nextInt(listBuild.size());
                            ListBuilder listBuilder = new ListBuilder(listBuild.size());
                            listBuilder.add(listBuild.get(iNextInt));
                            int i8 = 0;
                            for (Object obj4 : listBuild) {
                                int i9 = i8 + 1;
                                if (i8 < 0) {
                                    CollectionsKt__IterablesKt.throwIndexOverflow();
                                    throw null;
                                }
                                MediaItem mediaItem = (MediaItem) obj4;
                                if (i8 != iNextInt) {
                                    listBuilder.add(mediaItem);
                                }
                                i8 = i9;
                            }
                            listBuild = CollectionsKt__IterablesKt.build(listBuilder);
                        }
                        musicService.player.stop();
                        musicService.player.clearMediaItems();
                        musicService.playQueue(new ListQueue(str, listBuild, 0, 0L), true, false);
                        return unit;
                    }
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                    List list2 = (List) objWithContext;
                    if (!list2.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(UuidKt.toMediaItem(HexFormatKt.toMediaMetadata(((PlaylistSong) it2.next()).song)));
                        }
                        DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                        DefaultIoScheduler defaultIoScheduler3 = DefaultIoScheduler.INSTANCE;
                        MusicService$handleAlarmTrigger$2 musicService$handleAlarmTrigger$22 = new MusicService$handleAlarmTrigger$2(musicService, str5, continuation, b2);
                        this.L$1 = arrayList3;
                        this.label = (byte) 3;
                        objWithContext2 = AwaitKt.withContext(defaultIoScheduler3, musicService$handleAlarmTrigger$22, this);
                        arrayList = arrayList3;
                        if (objWithContext2 != coroutineSingletons) {
                            String str62 = (String) objWithContext2;
                            DefaultScheduler defaultScheduler22 = Dispatchers.Default;
                            defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                            anonymousClass15 = new MusicService.AnonymousClass15((byte) 2, musicService, null);
                            this.L$1 = arrayList;
                            this.$newVersion = str62;
                            this.label = (byte) 4;
                            if (AwaitKt.withContext(defaultIoScheduler, anonymousClass15, this) != coroutineSingletons) {
                            }
                        }
                    } else {
                        if (StringsKt.isBlank(str4)) {
                            return unit;
                        }
                        DefaultScheduler defaultScheduler4 = Dispatchers.Default;
                        DefaultIoScheduler defaultIoScheduler4 = DefaultIoScheduler.INSTANCE;
                        MusicService$handleAlarmTrigger$2 musicService$handleAlarmTrigger$23 = new MusicService$handleAlarmTrigger$2(musicService, str4, continuation, b3);
                        this.label = (byte) 2;
                        if (AwaitKt.withContext(defaultIoScheduler4, musicService$handleAlarmTrigger$23, this) != coroutineSingletons) {
                            return unit;
                        }
                    }
                    return coroutineSingletons;
                } catch (Throwable unused) {
                    Timber.Forest.tag("MusicService");
                    ConnectionPool.e$1(new Object[0]);
                    return unit;
                }
            case 2:
                Context context = (Context) obj2;
                SongEntity songEntity = (SongEntity) this.$newVersion;
                byte b6 = this.label;
                if (b6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (z) {
                        MusicDatabase musicDatabase = (MusicDatabase) this.L$1;
                        String str8 = songEntity.id;
                        this.label = (byte) 1;
                        setVideoId = musicDatabase.$$delegate_0.getSetVideoId(str8, this);
                        if (setVideoId != coroutineSingletons) {
                            SetVideoIdEntity setVideoIdEntity = (SetVideoIdEntity) setVideoId;
                            if (setVideoIdEntity == null) {
                            }
                            if (str2 != null) {
                            }
                        }
                    } else {
                        YouTube youTube = YouTube.INSTANCE;
                        String str9 = songEntity.id;
                        this.label = (byte) 4;
                        objM993addEpisodeToSavedEpisodesgIAlus = youTube.m993addEpisodeToSavedEpisodesgIAlus(str9, this);
                        if (objM993addEpisodeToSavedEpisodesgIAlus != coroutineSingletons) {
                            if (objM993addEpisodeToSavedEpisodesgIAlus instanceof Result.Failure) {
                            }
                            if (Result.m1866exceptionOrNullimpl(objM993addEpisodeToSavedEpisodesgIAlus) != null) {
                            }
                        }
                    }
                } else if (b6 == 1) {
                    ResultKt.throwOnFailure(obj);
                    setVideoId = obj;
                    SetVideoIdEntity setVideoIdEntity2 = (SetVideoIdEntity) setVideoId;
                    str2 = setVideoIdEntity2 == null ? setVideoIdEntity2.setVideoId : null;
                    if (str2 != null) {
                        return unit;
                    }
                    YouTube youTube2 = YouTube.INSTANCE;
                    String str10 = songEntity.id;
                    this.L$0 = null;
                    this.label = (byte) 2;
                    objM1032removeEpisodeFromSavedEpisodes0E7RQCE = youTube2.m1032removeEpisodeFromSavedEpisodes0E7RQCE(str10, str2, this);
                    if (objM1032removeEpisodeFromSavedEpisodes0E7RQCE != coroutineSingletons) {
                        if (objM1032removeEpisodeFromSavedEpisodes0E7RQCE instanceof Result.Failure) {
                        }
                        if (Result.m1866exceptionOrNullimpl(objM1032removeEpisodeFromSavedEpisodes0E7RQCE) != null) {
                        }
                    }
                } else {
                    if (b6 != 2) {
                        if (b6 == 3) {
                        } else if (b6 == 4) {
                            ResultKt.throwOnFailure(obj);
                            objM993addEpisodeToSavedEpisodesgIAlus = ((Result) obj).value;
                            if (objM993addEpisodeToSavedEpisodesgIAlus instanceof Result.Failure) {
                                ConnectionPool connectionPool = Timber.Forest;
                                String str11 = songEntity.id;
                                i2 = 0;
                                connectionPool.getClass();
                                ConnectionPool.d(new Object[0]);
                            } else {
                                i2 = 0;
                            }
                            if (Result.m1866exceptionOrNullimpl(objM993addEpisodeToSavedEpisodesgIAlus) != null) {
                                return unit;
                            }
                            ConnectionPool connectionPool2 = Timber.Forest;
                            String str12 = songEntity.id;
                            connectionPool2.getClass();
                            ConnectionPool.e$1(new Object[i2]);
                            DefaultScheduler defaultScheduler5 = Dispatchers.Default;
                            HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
                            ContextExtKt$isSyncEnabled$1 contextExtKt$isSyncEnabled$1 = new ContextExtKt$isSyncEnabled$1(context, continuation, (byte) 4);
                            this.L$0 = objM993addEpisodeToSavedEpisodesgIAlus;
                            this.label = (byte) 5;
                            if (AwaitKt.withContext(handlerContext, contextExtKt$isSyncEnabled$1, this) != coroutineSingletons) {
                                return unit;
                            }
                        } else if (b6 != 5) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    ResultKt.throwOnFailure(obj);
                    objM1032removeEpisodeFromSavedEpisodes0E7RQCE = ((Result) obj).value;
                    if (objM1032removeEpisodeFromSavedEpisodes0E7RQCE instanceof Result.Failure) {
                        ConnectionPool connectionPool3 = Timber.Forest;
                        String str13 = songEntity.id;
                        i = 0;
                        connectionPool3.getClass();
                        ConnectionPool.d(new Object[0]);
                    } else {
                        i = 0;
                    }
                    if (Result.m1866exceptionOrNullimpl(objM1032removeEpisodeFromSavedEpisodes0E7RQCE) != null) {
                        return unit;
                    }
                    ConnectionPool connectionPool4 = Timber.Forest;
                    String str14 = songEntity.id;
                    connectionPool4.getClass();
                    ConnectionPool.e$1(new Object[i]);
                    DefaultScheduler defaultScheduler6 = Dispatchers.Default;
                    HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher;
                    ContextExtKt$isSyncEnabled$1 contextExtKt$isSyncEnabled$12 = new ContextExtKt$isSyncEnabled$1(context, continuation, b2);
                    this.L$0 = null;
                    this.$newData = objM1032removeEpisodeFromSavedEpisodes0E7RQCE;
                    this.label = (byte) 3;
                    if (AwaitKt.withContext(handlerContext2, contextExtKt$isSyncEnabled$12, this) != coroutineSingletons) {
                        return unit;
                    }
                }
                return coroutineSingletons;
            case 3:
                Context context2 = (Context) obj2;
                SongEntity songEntity2 = ((Song) this.$newVersion).song;
                byte b7 = this.label;
                if (b7 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (z) {
                        MusicDatabase musicDatabase2 = (MusicDatabase) this.L$1;
                        String str15 = songEntity2.id;
                        this.label = (byte) 1;
                        setVideoId2 = musicDatabase2.$$delegate_0.getSetVideoId(str15, this);
                        if (setVideoId2 != coroutineSingletons) {
                            SetVideoIdEntity setVideoIdEntity3 = (SetVideoIdEntity) setVideoId2;
                            if (setVideoIdEntity3 == null) {
                            }
                            if (str3 != null) {
                            }
                        }
                    } else {
                        YouTube youTube3 = YouTube.INSTANCE;
                        String str16 = songEntity2.id;
                        this.label = (byte) 4;
                        objM993addEpisodeToSavedEpisodesgIAlus2 = youTube3.m993addEpisodeToSavedEpisodesgIAlus(str16, this);
                        if (objM993addEpisodeToSavedEpisodesgIAlus2 != coroutineSingletons) {
                            if (objM993addEpisodeToSavedEpisodesgIAlus2 instanceof Result.Failure) {
                            }
                            if (Result.m1866exceptionOrNullimpl(objM993addEpisodeToSavedEpisodesgIAlus2) != null) {
                            }
                        }
                    }
                } else if (b7 == 1) {
                    ResultKt.throwOnFailure(obj);
                    setVideoId2 = obj;
                    SetVideoIdEntity setVideoIdEntity32 = (SetVideoIdEntity) setVideoId2;
                    str3 = setVideoIdEntity32 == null ? setVideoIdEntity32.setVideoId : null;
                    if (str3 != null) {
                        return unit;
                    }
                    YouTube youTube4 = YouTube.INSTANCE;
                    String str17 = songEntity2.id;
                    this.L$0 = null;
                    this.label = (byte) 2;
                    objM1032removeEpisodeFromSavedEpisodes0E7RQCE2 = youTube4.m1032removeEpisodeFromSavedEpisodes0E7RQCE(str17, str3, this);
                    if (objM1032removeEpisodeFromSavedEpisodes0E7RQCE2 != coroutineSingletons) {
                        if (objM1032removeEpisodeFromSavedEpisodes0E7RQCE2 instanceof Result.Failure) {
                        }
                        if (Result.m1866exceptionOrNullimpl(objM1032removeEpisodeFromSavedEpisodes0E7RQCE2) != null) {
                        }
                    }
                } else {
                    if (b7 != 2) {
                        if (b7 == 3) {
                        } else if (b7 == 4) {
                            ResultKt.throwOnFailure(obj);
                            objM993addEpisodeToSavedEpisodesgIAlus2 = ((Result) obj).value;
                            if (objM993addEpisodeToSavedEpisodesgIAlus2 instanceof Result.Failure) {
                                ConnectionPool connectionPool5 = Timber.Forest;
                                String str18 = songEntity2.id;
                                i4 = 0;
                                connectionPool5.getClass();
                                ConnectionPool.d(new Object[0]);
                            } else {
                                i4 = 0;
                            }
                            if (Result.m1866exceptionOrNullimpl(objM993addEpisodeToSavedEpisodesgIAlus2) != null) {
                                return unit;
                            }
                            ConnectionPool connectionPool6 = Timber.Forest;
                            String str19 = songEntity2.id;
                            connectionPool6.getClass();
                            ConnectionPool.e$1(new Object[i4]);
                            DefaultScheduler defaultScheduler7 = Dispatchers.Default;
                            HandlerContext handlerContext3 = MainDispatcherLoader.dispatcher;
                            ContextExtKt$isSyncEnabled$1 contextExtKt$isSyncEnabled$13 = new ContextExtKt$isSyncEnabled$1(context2, continuation, (byte) 6);
                            this.L$0 = objM993addEpisodeToSavedEpisodesgIAlus2;
                            this.label = (byte) 5;
                            if (AwaitKt.withContext(handlerContext3, contextExtKt$isSyncEnabled$13, this) != coroutineSingletons) {
                                return unit;
                            }
                        } else if (b7 != 5) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    ResultKt.throwOnFailure(obj);
                    objM1032removeEpisodeFromSavedEpisodes0E7RQCE2 = ((Result) obj).value;
                    if (objM1032removeEpisodeFromSavedEpisodes0E7RQCE2 instanceof Result.Failure) {
                        ConnectionPool connectionPool7 = Timber.Forest;
                        String str20 = songEntity2.id;
                        i3 = 0;
                        connectionPool7.getClass();
                        ConnectionPool.d(new Object[0]);
                    } else {
                        i3 = 0;
                    }
                    if (Result.m1866exceptionOrNullimpl(objM1032removeEpisodeFromSavedEpisodes0E7RQCE2) != null) {
                        return unit;
                    }
                    ConnectionPool connectionPool8 = Timber.Forest;
                    String str21 = songEntity2.id;
                    connectionPool8.getClass();
                    ConnectionPool.e$1(new Object[i3]);
                    DefaultScheduler defaultScheduler8 = Dispatchers.Default;
                    HandlerContext handlerContext4 = MainDispatcherLoader.dispatcher;
                    ContextExtKt$isSyncEnabled$1 contextExtKt$isSyncEnabled$14 = new ContextExtKt$isSyncEnabled$1(context2, continuation, (byte) 5);
                    this.L$0 = null;
                    this.$newData = objM1032removeEpisodeFromSavedEpisodes0E7RQCE2;
                    this.label = (byte) 3;
                    if (AwaitKt.withContext(handlerContext4, contextExtKt$isSyncEnabled$14, this) != coroutineSingletons) {
                        return unit;
                    }
                }
                return coroutineSingletons;
            default:
                MusicDatabase musicDatabase3 = (MusicDatabase) this.L$1;
                PlaylistItem playlistItem = (PlaylistItem) this.$newVersion;
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        if (!z) {
                            Flow flowPlaylistByBrowseId = musicDatabase3.playlistByBrowseId(playlistItem.id);
                            this.label = (byte) 1;
                            objFirst = StateFlowKt.first(flowPlaylistByBrowseId, this);
                            if (objFirst != coroutineSingletons) {
                                playlist = (Playlist) objFirst;
                                if (playlist == null) {
                                    list = (List) this.$newData;
                                    if (list.isEmpty()) {
                                        YouTube youTube5 = YouTube.INSTANCE;
                                        String str22 = playlistItem.id;
                                        this.L$0 = playlist;
                                        this.label = (byte) 2;
                                        objM1025playlistgIAlus = youTube5.m1025playlistgIAlus(str22, this);
                                        if (objM1025playlistgIAlus != coroutineSingletons) {
                                            this.L$0 = playlist;
                                            this.label = (byte) 3;
                                            objCompletedLibrary = StringsKt__IndentKt.completedLibrary(objM1025playlistgIAlus, this);
                                            break;
                                        }
                                    } else {
                                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                            arrayList4.add(HexFormatKt.toMediaMetadata((SongItem) it.next()));
                                        }
                                        size = arrayList4.size();
                                        i5 = 0;
                                        while (i5 < size) {
                                            Object obj5 = arrayList4.get(i5);
                                            i5++;
                                            musicDatabase3.transaction(new MimesKt$$ExternalSyntheticLambda0((byte) 4, (MediaMetadata) obj5));
                                        }
                                        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                                        size2 = arrayList4.size();
                                        i6 = 0;
                                        while (i6 < size2) {
                                            Object obj6 = arrayList4.get(i6);
                                            i6++;
                                            MediaMetadata mediaMetadata = (MediaMetadata) obj6;
                                            arrayList2.add(new Pair(mediaMetadata.id, mediaMetadata.setVideoId));
                                        }
                                        this.L$0 = null;
                                        this.label = (byte) 4;
                                        if (musicDatabase3.addSongsToPlaylist(playlist, arrayList2, false, this) != coroutineSingletons) {
                                            if (playlistItem.isPodcast) {
                                                return unit;
                                            }
                                            this.L$0 = null;
                                            this.label = (byte) 5;
                                            objM1037savePodcast0E7RQCE = YouTube.INSTANCE.m1037savePodcast0E7RQCE(playlistItem.id, !z, this);
                                            if (objM1037savePodcast0E7RQCE != coroutineSingletons) {
                                                if (objM1037savePodcast0E7RQCE instanceof Result.Failure) {
                                                    ConnectionPool connectionPool9 = Timber.Forest;
                                                    String str23 = playlistItem.id;
                                                    i7 = 0;
                                                    connectionPool9.getClass();
                                                    ConnectionPool.d(new Object[0]);
                                                } else {
                                                    i7 = 0;
                                                }
                                                Context context3 = (Context) obj2;
                                                if (Result.m1866exceptionOrNullimpl(objM1037savePodcast0E7RQCE) != null) {
                                                    return unit;
                                                }
                                                ConnectionPool connectionPool10 = Timber.Forest;
                                                String str24 = playlistItem.id;
                                                connectionPool10.getClass();
                                                ConnectionPool.e$1(new Object[i7]);
                                                DefaultScheduler defaultScheduler9 = Dispatchers.Default;
                                                HandlerContext handlerContext5 = MainDispatcherLoader.dispatcher;
                                                MusicAlarmStore$loadBlocking$1 musicAlarmStore$loadBlocking$1 = new MusicAlarmStore$loadBlocking$1(context3, z, (Continuation) null);
                                                this.L$0 = objM1037savePodcast0E7RQCE;
                                                this.label = (byte) 6;
                                                if (AwaitKt.withContext(handlerContext5, musicAlarmStore$loadBlocking$1, this) != coroutineSingletons) {
                                                    return unit;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutineSingletons;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        objFirst = obj;
                        playlist = (Playlist) objFirst;
                        if (playlist == null) {
                        }
                        return coroutineSingletons;
                    case 2:
                        playlist = (Playlist) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objM1025playlistgIAlus = ((Result) obj).value;
                        this.L$0 = playlist;
                        this.label = (byte) 3;
                        objCompletedLibrary = StringsKt__IndentKt.completedLibrary(objM1025playlistgIAlus, this);
                        break;
                    case 3:
                        playlist = (Playlist) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objCompletedLibrary = ((Result) obj).value;
                        if (objCompletedLibrary instanceof Result.Failure) {
                            objCompletedLibrary = null;
                        }
                        PlaylistPage playlistPage = (PlaylistPage) objCompletedLibrary;
                        list = playlistPage != null ? playlistPage.songs : null;
                        if (list == null) {
                            list = EmptyList.INSTANCE;
                        }
                        ArrayList arrayList42 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        it = list.iterator();
                        while (it.hasNext()) {
                        }
                        size = arrayList42.size();
                        i5 = 0;
                        while (i5 < size) {
                        }
                        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList42, 10));
                        size2 = arrayList42.size();
                        i6 = 0;
                        while (i6 < size2) {
                        }
                        this.L$0 = null;
                        this.label = (byte) 4;
                        if (musicDatabase3.addSongsToPlaylist(playlist, arrayList2, false, this) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    case 4:
                        ResultKt.throwOnFailure(obj);
                        if (playlistItem.isPodcast) {
                        }
                        break;
                    case 5:
                        ResultKt.throwOnFailure(obj);
                        objM1037savePodcast0E7RQCE = ((Result) obj).value;
                        if (objM1037savePodcast0E7RQCE instanceof Result.Failure) {
                        }
                        Context context32 = (Context) obj2;
                        if (Result.m1866exceptionOrNullimpl(objM1037savePodcast0E7RQCE) != null) {
                        }
                        break;
                    case 6:
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    default:
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$writeData$2(Ref$IntRef ref$IntRef, DataStoreImpl dataStoreImpl, Object obj, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 0;
        this.$newVersion = ref$IntRef;
        this.this$0 = dataStoreImpl;
        this.$newData = obj;
        this.$updateCache = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$writeData$2(String str, boolean z, MusicService musicService, String str2, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 1;
        this.L$0 = str;
        this.$updateCache = z;
        this.$newData = musicService;
        this.this$0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DataStoreImpl$writeData$2(boolean z, MusicDatabase musicDatabase, Object obj, Context context, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$updateCache = z;
        this.L$1 = musicDatabase;
        this.$newVersion = obj;
        this.this$0 = context;
    }
}
