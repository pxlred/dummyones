package com.metrolist.music.playback;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.media3.common.MediaItem;
import androidx.media3.session.MediaSession$MediaItemsWithStartPosition;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.Artist;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.pages.PlaylistPage;
import com.metrolist.innertube.pages.SearchResult;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.constants.SongSortType;
import com.metrolist.music.db.entities.AlbumWithSongs;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.PlaylistSong;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.playback.queues.Queue;
import com.metrolist.music.playback.queues.YouTubeQueue;
import com.metrolist.music.ui.menu.YouTubeSongMenuKt$$ExternalSyntheticLambda51;
import com.metrolist.music.utils.SyncUtils$createPlaylist$1;
import com.metrolist.music.utils.SyncUtils$special$$inlined$map$1;
import com.metrolist.music.utils.UtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.HexFormatKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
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
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class MediaLibrarySessionCallback$onSetMediaItems$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ List $mediaItems;
    public final /* synthetic */ int $startIndex;
    public final /* synthetic */ long $startPositionMs;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public MediaSession$MediaItemsWithStartPosition L$1;
    public Object L$10;
    public Iterator L$11;
    public String L$4;
    public String L$5;
    public List L$6;
    public List L$7;
    public Song L$8;
    public Object L$9;
    public byte label;
    public final /* synthetic */ MediaLibrarySessionCallback this$0;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.playback.MediaLibrarySessionCallback$onSetMediaItems$1$20, reason: invalid class name */
    public final class AnonymousClass20 extends SuspendLambda implements Function2 {
        public final /* synthetic */ YouTubeQueue $radioQueue;
        public final /* synthetic */ Queue.Status $radioStatus;
        public final /* synthetic */ MediaLibrarySessionCallback this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass20(MediaLibrarySessionCallback mediaLibrarySessionCallback, YouTubeQueue youTubeQueue, Queue.Status status, Continuation continuation) {
            super(2, continuation);
            this.this$0 = mediaLibrarySessionCallback;
            this.$radioQueue = youTubeQueue;
            this.$radioStatus = status;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass20(this.this$0, this.$radioQueue, this.$radioStatus, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass20 anonymousClass20 = (AnonymousClass20) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass20.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResultKt.throwOnFailure(obj);
            MusicService musicService = this.this$0.service;
            if (musicService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("service");
                throw null;
            }
            Queue.Status status = this.$radioStatus;
            String title = status.getTitle();
            int size = status.getItems().size();
            YouTubeQueue youTubeQueue = this.$radioQueue;
            youTubeQueue.getClass();
            musicService.currentQueue = youTubeQueue;
            musicService.queueTitle = title;
            musicService.originalQueueSize = size;
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrarySessionCallback$onSetMediaItems$1(int i, long j, List list, MediaLibrarySessionCallback mediaLibrarySessionCallback, Continuation continuation) {
        super(2, continuation);
        this.$startIndex = i;
        this.$startPositionMs = j;
        this.$mediaItems = list;
        this.this$0 = mediaLibrarySessionCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaLibrarySessionCallback$onSetMediaItems$1 mediaLibrarySessionCallback$onSetMediaItems$1 = new MediaLibrarySessionCallback$onSetMediaItems$1(this.$startIndex, this.$startPositionMs, this.$mediaItems, this.this$0, continuation);
        mediaLibrarySessionCallback$onSetMediaItems$1.L$0 = obj;
        return mediaLibrarySessionCallback$onSetMediaItems$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrarySessionCallback$onSetMediaItems$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:260|261|(4:265|(2:266|(2:268|(2:503|270)(1:272))(2:502|273))|271|(2:275|(7:278|279|(1:281)|282|466|284|(12:287|471|288|(1:290)|291|468|(7:293|(4:296|(2:298|489)(1:490)|299|294)|488|300|(4:303|(2:305|(3:307|345|494)(6:308|(5:311|312|313|(3:315|(3:324|(5:327|(3:332|(3:335|(1:1)(1:338)|333)|501)|331|339|325)|500)|340)(3:497|341|492)|309)|496|307|345|494))(0)|342|301)|491|346)(1:347)|348|349|479|350|(8:352|353|(1:355)|356|(1:358)|479|350|(4:362|366|(3:(2:7d3|373)(3:377|(2:378|(2:380|(1:486)(1:487))(2:485|383))|384)|385|(2:387|(12:389|390|(1:392)|393|394|396|(1:398)|399|(2:401|(2:403|(6:406|407|(2:408|(2:410|(2:484|412)(1:413))(2:483|414))|(1:416)(1:417)|418|419)))|422|420|(2:424|(3:427|428|429))(1:430)))(3:422|420|(0)(0)))|421)(0))(0)))))|283|466|284|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x041a, code lost:
    
        if (r3 == r2) goto L442;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0512, code lost:
    
        if (r5 == r2) goto L442;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x07bd, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x07be, code lost:
    
        r6 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0964, code lost:
    
        if (r3 == r2) goto L442;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01f9, code lost:
    
        if (r3 == r2) goto L442;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02f7 A[Catch: Exception -> 0x00ec, TRY_LEAVE, TryCatch #3 {Exception -> 0x00ec, blocks: (B:26:0x00e1, B:118:0x02c9, B:121:0x02ce, B:123:0x02d2, B:125:0x02d6, B:126:0x02e3, B:128:0x02e9, B:129:0x02f7), top: B:470:0x00e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0391 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x063b A[Catch: Exception -> 0x0749, TryCatch #4 {Exception -> 0x0749, blocks: (B:288:0x0631, B:291:0x0637, B:293:0x063b, B:294:0x0646, B:300:0x0659, B:301:0x0694, B:303:0x069a, B:308:0x06af, B:309:0x06b3, B:311:0x06b9), top: B:471:0x0631 }] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x06af A[Catch: Exception -> 0x0749, TRY_ENTER, TryCatch #4 {Exception -> 0x0749, blocks: (B:288:0x0631, B:291:0x0637, B:293:0x063b, B:294:0x0646, B:300:0x0659, B:301:0x0694, B:303:0x069a, B:308:0x06af, B:309:0x06b3, B:311:0x06b9), top: B:471:0x0631 }] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0755 A[Catch: Exception -> 0x06ed, TryCatch #2 {Exception -> 0x06ed, blocks: (B:345:0x074e, B:313:0x06c7, B:315:0x06d1, B:317:0x06e2, B:319:0x06e6, B:324:0x06f2, B:325:0x06f6, B:327:0x06fc, B:329:0x0706, B:332:0x070f, B:333:0x0713, B:335:0x0719, B:348:0x0759, B:347:0x0755), top: B:468:0x0639 }] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x076d A[Catch: Exception -> 0x07b5, TRY_LEAVE, TryCatch #8 {Exception -> 0x07b5, blocks: (B:350:0x0767, B:352:0x076d), top: B:479:0x0767 }] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x07b1 A[Catch: Exception -> 0x0767, TRY_LEAVE, TryCatch #6 {Exception -> 0x0767, blocks: (B:14:0x0067, B:356:0x07ad, B:358:0x07b1, B:353:0x0773), top: B:475:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0863  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0869  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x08b7  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x08d1  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x08e6  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x092b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:483:0x08ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:502:0x05d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:506:0x04ec A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v100, types: [int] */
    /* JADX WARN: Type inference failed for: r3v101 */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v104, types: [int] */
    /* JADX WARN: Type inference failed for: r3v105 */
    /* JADX WARN: Type inference failed for: r3v106, types: [int] */
    /* JADX WARN: Type inference failed for: r3v108, types: [int] */
    /* JADX WARN: Type inference failed for: r3v117 */
    /* JADX WARN: Type inference failed for: r3v118 */
    /* JADX WARN: Type inference failed for: r3v121 */
    /* JADX WARN: Type inference failed for: r3v122 */
    /* JADX WARN: Type inference failed for: r3v123 */
    /* JADX WARN: Type inference failed for: r3v124 */
    /* JADX WARN: Type inference failed for: r3v127 */
    /* JADX WARN: Type inference failed for: r3v128 */
    /* JADX WARN: Type inference failed for: r3v59, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r3v60, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v61, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v72, types: [int] */
    /* JADX WARN: Type inference failed for: r3v75 */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference failed for: r3v77 */
    /* JADX WARN: Type inference failed for: r3v78 */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r3v81 */
    /* JADX WARN: Type inference failed for: r3v82 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r3v99 */
    /* JADX WARN: Type inference failed for: r5v78, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:354:0x07a9 -> B:356:0x07ad). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition;
        Song song;
        byte b;
        Song song2;
        List list;
        Song song3;
        YouTubeQueue youTubeQueue;
        byte b2;
        Object obj2;
        Queue.Status status;
        Song song4;
        Iterator<MediaItem> it;
        int i;
        int i2;
        MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition2;
        List listSplit$default;
        String str;
        String str2;
        int i3;
        String str3;
        String str4;
        Object objFirst;
        String str5;
        String str6;
        int i4;
        Object objFirst2;
        MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition3;
        int i5;
        String str7;
        Object objFirst3;
        String str8;
        String str9;
        Object objFirst4;
        MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition4;
        String str10;
        String str11;
        MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition5;
        Object obj3;
        String str12;
        String str13;
        Flow syncUtils$special$$inlined$map$1;
        Flow flowLikedSongs;
        Object objFirst5;
        MediaItem.RequestMetadata requestMetadata;
        Integer num;
        AlbumWithSongs albumWithSongs;
        PlaylistPage playlistPage;
        ?? arrayList;
        List list2;
        Iterator it2;
        Object next;
        Playlist playlist;
        Object objFirst6;
        Object objFirst7;
        MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition6;
        int i6;
        String str14;
        List list3;
        String str15;
        int i7;
        List list4;
        List<Song> list5;
        String str16;
        String str17;
        MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition7;
        Iterator it3;
        int i8;
        int i9;
        Object objFirst8;
        MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition8;
        List list6;
        ?? r3;
        Object objM1039searchMVsJJCw;
        Object obj4;
        int i10;
        Song song5;
        SearchResult searchResult;
        EmptyList emptyList;
        Iterator it4;
        MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition9;
        String str18;
        String str19;
        List list7;
        MediaLibrarySessionCallback mediaLibrarySessionCallback;
        boolean z;
        Iterator it5;
        List list8;
        byte b3;
        Object next2;
        Song songFindBest;
        Object objWithContext;
        List list9;
        Object objFirst9;
        Song song6;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        byte b4 = this.label;
        int i11 = 10;
        ?? r7 = 2;
        ?? r9 = 1;
        try {
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            b2 = b4;
            youTubeQueue = r7;
            song3 = r9;
        }
        switch (b4) {
            case 0:
                ResultKt.throwOnFailure(obj);
                mediaSession$MediaItemsWithStartPosition2 = new MediaSession$MediaItemsWithStartPosition(EmptyList.INSTANCE, this.$startIndex, this.$startPositionMs);
                MediaItem mediaItem = (MediaItem) CollectionsKt.firstOrNull(this.$mediaItems);
                String str20 = (mediaItem == null || (requestMetadata = mediaItem.requestMetadata) == null) ? null : requestMetadata.searchQuery;
                if (str20 == null || StringsKt.isBlank(str20)) {
                    MediaItem mediaItem2 = (MediaItem) CollectionsKt.firstOrNull(this.$mediaItems);
                    listSplit$default = (mediaItem2 == null || (str = mediaItem2.mediaId) == null) ? null : StringsKt.split$default(str, new String[]{"/"}, 0, 6);
                } else {
                    listSplit$default = CollectionsKt__IterablesKt.listOf((Object[]) new String[]{"search", str20, ""});
                }
                if (listSplit$default == null || (str2 = (String) CollectionsKt.firstOrNull(listSplit$default)) == null) {
                    return mediaSession$MediaItemsWithStartPosition2;
                }
                switch (str2.hashCode()) {
                    case -1409097913:
                        i3 = 0;
                        if (str2.equals("artist") && (str3 = (String) CollectionsKt.getOrNull(2, listSplit$default)) != null && (str4 = (String) CollectionsKt.getOrNull(1, listSplit$default)) != null) {
                            Flow flowArtistSongsByCreateDateAsc = this.this$0.database.artistSongsByCreateDateAsc(str4);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$4 = str3;
                            this.L$5 = null;
                            this.label = (byte) 2;
                            objFirst = StateFlowKt.first(flowArtistSongsByCreateDateAsc, this);
                            break;
                        } else {
                            return mediaSession$MediaItemsWithStartPosition2;
                        }
                        break;
                    case -906336856:
                        if (!str2.equals("search") || (str5 = (String) CollectionsKt.getOrNull(2, listSplit$default)) == null || (str6 = (String) CollectionsKt.getOrNull(1, listSplit$default)) == null) {
                            return mediaSession$MediaItemsWithStartPosition2;
                        }
                        i4 = (!StringsKt.isBlank(str5) || StringsKt.isBlank(str6)) ? 0 : 1;
                        if (i4 != 0) {
                            Flow flowSearchPlaylists = this.this$0.database.searchPlaylists(Integer.MAX_VALUE, str6);
                            this.L$0 = coroutineScope;
                            this.L$1 = mediaSession$MediaItemsWithStartPosition2;
                            this.L$4 = str5;
                            this.L$5 = str6;
                            this.I$0 = i4;
                            this.label = (byte) 6;
                            objFirst2 = StateFlowKt.first(flowSearchPlaylists, this);
                            if (objFirst2 != coroutineSingletons) {
                                int i12 = i4;
                                mediaSession$MediaItemsWithStartPosition3 = mediaSession$MediaItemsWithStartPosition2;
                                i5 = i12;
                                it2 = ((List) objFirst2).iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next = null;
                                    } else {
                                        next = it2.next();
                                        if (StringsKt__StringsJVMKt.equals(((Playlist) next).playlist.name, str6, true)) {
                                        }
                                    }
                                }
                                playlist = (Playlist) next;
                                if (playlist != null) {
                                    Flow flowPlaylistSongs = this.this$0.database.playlistSongs(playlist.playlist.id);
                                    this.L$0 = coroutineScope;
                                    this.L$1 = mediaSession$MediaItemsWithStartPosition3;
                                    this.L$4 = str5;
                                    this.L$5 = str6;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.I$0 = i5;
                                    this.label = (byte) 7;
                                    objFirst6 = StateFlowKt.first(flowPlaylistSongs, this);
                                    break;
                                }
                                MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition10 = mediaSession$MediaItemsWithStartPosition3;
                                i4 = i5;
                                mediaSession$MediaItemsWithStartPosition2 = mediaSession$MediaItemsWithStartPosition10;
                                ArrayList arrayList2 = new ArrayList();
                                int iIntValue = ((Number) UtilsKt.get(UtilsKt.getDataStore(this.this$0.context), PreferenceKeysKt.AndroidAutoSearchLocalLimitKey, Boxing.boxInt(75))).intValue();
                                Flow flowSearchSongsExtended = this.this$0.database.searchSongsExtended(iIntValue, str6);
                                this.L$0 = coroutineScope;
                                this.L$1 = mediaSession$MediaItemsWithStartPosition2;
                                this.L$4 = str5;
                                this.L$5 = str6;
                                this.L$6 = arrayList2;
                                this.L$7 = null;
                                this.I$0 = i4;
                                this.I$1 = iIntValue;
                                this.label = (byte) 8;
                                objFirst7 = StateFlowKt.first(flowSearchSongsExtended, this);
                                if (objFirst7 != coroutineSingletons) {
                                    mediaSession$MediaItemsWithStartPosition6 = mediaSession$MediaItemsWithStartPosition2;
                                    i6 = iIntValue;
                                    str14 = str5;
                                    list3 = arrayList2;
                                    int i13 = i4;
                                    str15 = str6;
                                    i7 = i13;
                                    List list10 = (List) objFirst7;
                                    list3.addAll(list10);
                                    if (i7 == 0 && !StringsKt.isBlank(str14)) {
                                        it3 = list3.iterator();
                                        i8 = 0;
                                        while (true) {
                                            if (it3.hasNext()) {
                                                i9 = -1;
                                            } else if (Intrinsics.areEqual(((Song) it3.next()).getId(), str14)) {
                                                i9 = i8;
                                            } else {
                                                i8++;
                                            }
                                        }
                                        if (i9 == -1) {
                                            Flow flowSong = this.this$0.database.song(str14);
                                            this.L$0 = coroutineScope;
                                            this.L$1 = mediaSession$MediaItemsWithStartPosition6;
                                            this.L$4 = str14;
                                            this.L$5 = str15;
                                            this.L$6 = list3;
                                            this.L$7 = list10;
                                            this.I$0 = i7;
                                            this.I$1 = i6;
                                            this.label = (byte) 9;
                                            objFirst8 = StateFlowKt.first(flowSong, this);
                                            if (objFirst8 != coroutineSingletons) {
                                                mediaSession$MediaItemsWithStartPosition8 = mediaSession$MediaItemsWithStartPosition6;
                                                list6 = list10;
                                                i10 = i6;
                                                song5 = (Song) objFirst8;
                                                if (song5 != null) {
                                                    list3.add(song5);
                                                }
                                                mediaSession$MediaItemsWithStartPosition7 = mediaSession$MediaItemsWithStartPosition8;
                                                str16 = str14;
                                                str17 = str15;
                                                list4 = list3;
                                                list5 = list6;
                                                r3 = i10;
                                                YouTube youTube = YouTube.INSTANCE;
                                                this.L$0 = coroutineScope;
                                                this.L$1 = mediaSession$MediaItemsWithStartPosition7;
                                                this.L$4 = str16;
                                                this.L$5 = str17;
                                                this.L$6 = list4;
                                                this.L$7 = list5;
                                                this.I$0 = i7;
                                                this.I$1 = r3;
                                                this.label = (byte) 10;
                                                objM1039searchMVsJJCw = YouTube.INSTANCE.m1039searchMVsJJCw(str17, "EgWKAQIIAWoKEAkQBRAKEAMQBA%3D%3D", false, this);
                                                if (objM1039searchMVsJJCw != coroutineSingletons) {
                                                    i11 = i7;
                                                    obj4 = objM1039searchMVsJJCw;
                                                    r3 = r3;
                                                    try {
                                                        if (obj4 instanceof Result.Failure) {
                                                            obj4 = null;
                                                        }
                                                        searchResult = (SearchResult) obj4;
                                                        try {
                                                            if (searchResult == null) {
                                                                List list11 = searchResult.items;
                                                                ArrayList arrayList3 = new ArrayList();
                                                                for (Object obj5 : list11) {
                                                                    if (obj5 instanceof SongItem) {
                                                                        arrayList3.add(obj5);
                                                                    }
                                                                }
                                                                DataStore dataStore = UtilsKt.getDataStore(this.this$0.context);
                                                                Preferences$Key preferences$Key = PreferenceKeysKt.HideExplicitKey;
                                                                Boolean bool = Boolean.FALSE;
                                                                List listFilterVideoSongs = HexFormatKt.filterVideoSongs(HexFormatKt.filterExplicit(arrayList3, ((Boolean) UtilsKt.get(dataStore, preferences$Key, bool)).booleanValue()), ((Boolean) UtilsKt.get(UtilsKt.getDataStore(this.this$0.context), PreferenceKeysKt.HideVideoSongsKey, bool)).booleanValue());
                                                                ?? arrayList4 = new ArrayList();
                                                                Iterator it6 = listFilterVideoSongs.iterator();
                                                                r3 = r3;
                                                                while (it6.hasNext()) {
                                                                    Object next3 = it6.next();
                                                                    SongItem songItem = (SongItem) next3;
                                                                    if (list5 != null) {
                                                                        if (list5.isEmpty()) {
                                                                            z = r3;
                                                                            it5 = it6;
                                                                            arrayList4.add(next3);
                                                                        } else {
                                                                            r3 = r3;
                                                                            for (Song song7 : list5) {
                                                                                z = r3;
                                                                                if (Intrinsics.areEqual(song7.getId(), songItem.getId())) {
                                                                                    it5 = it6;
                                                                                } else {
                                                                                    it5 = it6;
                                                                                    if (StringsKt__StringsJVMKt.equals(song7.song.title, songItem.getTitle(), true) && ((list8 = song7.artists) == null || !list8.isEmpty())) {
                                                                                        Iterator it7 = list8.iterator();
                                                                                        while (it7.hasNext()) {
                                                                                            ArtistEntity artistEntity = (ArtistEntity) it7.next();
                                                                                            List list12 = songItem.artists;
                                                                                            if (list12 == null || !list12.isEmpty()) {
                                                                                                Iterator it8 = list12.iterator();
                                                                                                while (it8.hasNext()) {
                                                                                                    Iterator it9 = it7;
                                                                                                    ArtistEntity artistEntity2 = artistEntity;
                                                                                                    if (StringsKt__StringsJVMKt.equals(((Artist) it8.next()).name, artistEntity.name, true)) {
                                                                                                        break;
                                                                                                    }
                                                                                                    it7 = it9;
                                                                                                    artistEntity = artistEntity2;
                                                                                                }
                                                                                            }
                                                                                            it7 = it7;
                                                                                        }
                                                                                    }
                                                                                    r3 = z;
                                                                                    it6 = it5;
                                                                                }
                                                                            }
                                                                            z = r3;
                                                                            it5 = it6;
                                                                            arrayList4.add(next3);
                                                                        }
                                                                    }
                                                                    r3 = z;
                                                                    it6 = it5;
                                                                }
                                                                obj = r3;
                                                                emptyList = arrayList4;
                                                            } else {
                                                                obj = r3 == true ? 1 : 0;
                                                                emptyList = EmptyList.INSTANCE;
                                                            }
                                                            MediaLibrarySessionCallback mediaLibrarySessionCallback2 = this.this$0;
                                                            it4 = emptyList.iterator();
                                                            mediaSession$MediaItemsWithStartPosition9 = mediaSession$MediaItemsWithStartPosition7;
                                                            str18 = str16;
                                                            str19 = str17;
                                                            list7 = list4;
                                                            mediaLibrarySessionCallback = mediaLibrarySessionCallback2;
                                                            r3 = obj;
                                                        } catch (Exception e) {
                                                            e = e;
                                                            r3 = obj;
                                                            UtilsKt.reportException(e);
                                                            String str21 = str17;
                                                            list7 = list4;
                                                            mediaSession$MediaItemsWithStartPosition = mediaSession$MediaItemsWithStartPosition7;
                                                            str18 = str16;
                                                            str19 = str21;
                                                            b3 = r3;
                                                            if (!list7.isEmpty()) {
                                                            }
                                                            return mediaSession$MediaItemsWithStartPosition;
                                                        }
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                    }
                                                    try {
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        list4 = list7;
                                                        str17 = str19;
                                                        str16 = str18;
                                                        mediaSession$MediaItemsWithStartPosition7 = mediaSession$MediaItemsWithStartPosition9;
                                                        UtilsKt.reportException(e);
                                                        String str212 = str17;
                                                        list7 = list4;
                                                        mediaSession$MediaItemsWithStartPosition = mediaSession$MediaItemsWithStartPosition7;
                                                        str18 = str16;
                                                        str19 = str212;
                                                        b3 = r3;
                                                        if (!list7.isEmpty()) {
                                                        }
                                                        return mediaSession$MediaItemsWithStartPosition;
                                                    }
                                                    if (!it4.hasNext()) {
                                                        SongItem songItem2 = (SongItem) it4.next();
                                                        mediaLibrarySessionCallback.database.query(new YouTubeSongMenuKt$$ExternalSyntheticLambda51(songItem2, (byte) 2));
                                                        Flow flowSong2 = mediaLibrarySessionCallback.database.song(songItem2.getId());
                                                        this.L$0 = coroutineScope;
                                                        this.L$1 = mediaSession$MediaItemsWithStartPosition9;
                                                        this.L$4 = str18;
                                                        this.L$5 = str19;
                                                        this.L$6 = list7;
                                                        this.L$7 = null;
                                                        this.L$8 = null;
                                                        this.L$9 = null;
                                                        this.L$10 = mediaLibrarySessionCallback;
                                                        this.L$11 = it4;
                                                        this.I$0 = i11;
                                                        this.I$1 = r3;
                                                        this.label = (byte) 11;
                                                        objFirst9 = StateFlowKt.first(flowSong2, this);
                                                        r3 = r3;
                                                        if (objFirst9 == coroutineSingletons) {
                                                        }
                                                        song6 = (Song) objFirst9;
                                                        if (song6 != null) {
                                                            list7.add(song6);
                                                        }
                                                        if (!it4.hasNext()) {
                                                            mediaSession$MediaItemsWithStartPosition = mediaSession$MediaItemsWithStartPosition9;
                                                            b3 = r3;
                                                            if (!list7.isEmpty()) {
                                                                if (i11 != 0) {
                                                                    synchronized (list7) {
                                                                        list9 = CollectionsKt.toList(list7);
                                                                    }
                                                                    songFindBest = VoiceSearchMatcher.findBest(str19, list9);
                                                                } else {
                                                                    Iterator it10 = list7.iterator();
                                                                    while (true) {
                                                                        if (it10.hasNext()) {
                                                                            next2 = it10.next();
                                                                            if (Intrinsics.areEqual(((Song) next2).getId(), str18)) {
                                                                            }
                                                                        } else {
                                                                            next2 = null;
                                                                        }
                                                                    }
                                                                    songFindBest = (Song) next2;
                                                                }
                                                                b = b3;
                                                                song = songFindBest;
                                                                if (((Boolean) UtilsKt.get(UtilsKt.getDataStore(this.this$0.context), PreferenceKeysKt.AutoRadioQueueKey, Boolean.TRUE)).booleanValue()) {
                                                                    YouTubeQueue.Companion companion = YouTubeQueue.INSTANCE;
                                                                    if (songFindBest != null) {
                                                                        YouTubeQueue youTubeQueueRadio = companion.radio(HexFormatKt.toMediaMetadata(songFindBest));
                                                                        MediaLibrarySessionCallback mediaLibrarySessionCallback3 = this.this$0;
                                                                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                                                                        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                                                                        MediaLibrarySessionCallback$onSetMediaItems$1$radioStatus$1$1 mediaLibrarySessionCallback$onSetMediaItems$1$radioStatus$1$1 = new MediaLibrarySessionCallback$onSetMediaItems$1$radioStatus$1$1(youTubeQueueRadio, mediaLibrarySessionCallback3, null);
                                                                        this.L$0 = null;
                                                                        this.L$1 = mediaSession$MediaItemsWithStartPosition;
                                                                        this.L$4 = null;
                                                                        this.L$5 = null;
                                                                        this.L$6 = null;
                                                                        this.L$7 = null;
                                                                        this.L$8 = songFindBest;
                                                                        this.L$9 = youTubeQueueRadio;
                                                                        this.L$10 = null;
                                                                        this.L$11 = null;
                                                                        this.I$0 = i11;
                                                                        this.I$1 = b3;
                                                                        this.label = (byte) 12;
                                                                        objWithContext = AwaitKt.withContext(defaultIoScheduler, mediaLibrarySessionCallback$onSetMediaItems$1$radioStatus$1$1, this);
                                                                        b4 = b3;
                                                                        r7 = youTubeQueueRadio;
                                                                        r9 = songFindBest;
                                                                        if (objWithContext == coroutineSingletons) {
                                                                        }
                                                                        objCreateFailure = (Queue.Status) objWithContext;
                                                                        b2 = b4;
                                                                        youTubeQueue = r7;
                                                                        song3 = r9;
                                                                        obj2 = objCreateFailure;
                                                                        if (obj2 instanceof Result.Failure) {
                                                                            obj2 = null;
                                                                        }
                                                                        status = (Queue.Status) obj2;
                                                                        b = b2;
                                                                        song = song3;
                                                                        if (status != null) {
                                                                            b = b2;
                                                                            song = song3;
                                                                            if (!status.getItems().isEmpty()) {
                                                                                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                                                                HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
                                                                                AnonymousClass20 anonymousClass20 = new AnonymousClass20(this.this$0, youTubeQueue, status, null);
                                                                                this.L$0 = null;
                                                                                this.L$1 = null;
                                                                                this.L$4 = null;
                                                                                this.L$5 = null;
                                                                                this.L$6 = null;
                                                                                this.L$7 = null;
                                                                                this.L$8 = song3;
                                                                                this.L$9 = null;
                                                                                this.L$10 = status;
                                                                                this.L$11 = null;
                                                                                this.I$0 = i11;
                                                                                this.I$1 = b2;
                                                                                this.label = (byte) 13;
                                                                                if (AwaitKt.withContext(handlerContext, anonymousClass20, this) != coroutineSingletons) {
                                                                                    song4 = song3;
                                                                                    List<MediaItem> items = status.getItems();
                                                                                    it = status.getItems().iterator();
                                                                                    i = 0;
                                                                                    while (true) {
                                                                                        if (it.hasNext()) {
                                                                                            i2 = -1;
                                                                                        } else if (Intrinsics.areEqual(it.next().mediaId, song4.getId())) {
                                                                                            i2 = i;
                                                                                        } else {
                                                                                            i++;
                                                                                        }
                                                                                    }
                                                                                    return new MediaSession$MediaItemsWithStartPosition(items, i2 >= 0 ? 0 : i2, -9223372036854775807L);
                                                                                }
                                                                            }
                                                                        }
                                                                        Continuation continuation = null;
                                                                        song2 = song;
                                                                        if (song2 == null) {
                                                                            return mediaSession$MediaItemsWithStartPosition;
                                                                        }
                                                                        List listListOf = CollectionsKt__IterablesKt.listOf(UuidKt.toMediaItem(song2));
                                                                        DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                                                                        HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher;
                                                                        SyncUtils$createPlaylist$1.AnonymousClass1 anonymousClass1 = new SyncUtils$createPlaylist$1.AnonymousClass1((Object) this.this$0, (Object) song2, (Object) listListOf, continuation, (byte) 6);
                                                                        this.L$0 = null;
                                                                        this.L$1 = null;
                                                                        this.L$4 = null;
                                                                        this.L$5 = null;
                                                                        this.L$6 = null;
                                                                        this.L$7 = null;
                                                                        this.L$8 = null;
                                                                        this.L$9 = listListOf;
                                                                        this.L$10 = null;
                                                                        this.L$11 = null;
                                                                        this.I$0 = i11;
                                                                        this.I$1 = b;
                                                                        this.label = (byte) 14;
                                                                        if (AwaitKt.withContext(handlerContext2, anonymousClass1, this) != coroutineSingletons) {
                                                                            list = listListOf;
                                                                            return new MediaSession$MediaItemsWithStartPosition(list, 0, -9223372036854775807L);
                                                                        }
                                                                    }
                                                                } else {
                                                                    Continuation continuation2 = null;
                                                                    song2 = song;
                                                                    if (song2 == null) {
                                                                    }
                                                                }
                                                            }
                                                            return mediaSession$MediaItemsWithStartPosition;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    String str22 = str15;
                                    list4 = list3;
                                    list5 = list10;
                                    str16 = str14;
                                    str17 = str22;
                                    mediaSession$MediaItemsWithStartPosition7 = mediaSession$MediaItemsWithStartPosition6;
                                    r3 = i6;
                                    YouTube youTube2 = YouTube.INSTANCE;
                                    this.L$0 = coroutineScope;
                                    this.L$1 = mediaSession$MediaItemsWithStartPosition7;
                                    this.L$4 = str16;
                                    this.L$5 = str17;
                                    this.L$6 = list4;
                                    this.L$7 = list5;
                                    this.I$0 = i7;
                                    this.I$1 = r3;
                                    this.label = (byte) 10;
                                    objM1039searchMVsJJCw = YouTube.INSTANCE.m1039searchMVsJJCw(str17, "EgWKAQIIAWoKEAkQBRAKEAMQBA%3D%3D", false, this);
                                    if (objM1039searchMVsJJCw != coroutineSingletons) {
                                    }
                                }
                            }
                        } else {
                            ArrayList arrayList22 = new ArrayList();
                            int iIntValue2 = ((Number) UtilsKt.get(UtilsKt.getDataStore(this.this$0.context), PreferenceKeysKt.AndroidAutoSearchLocalLimitKey, Boxing.boxInt(75))).intValue();
                            Flow flowSearchSongsExtended2 = this.this$0.database.searchSongsExtended(iIntValue2, str6);
                            this.L$0 = coroutineScope;
                            this.L$1 = mediaSession$MediaItemsWithStartPosition2;
                            this.L$4 = str5;
                            this.L$5 = str6;
                            this.L$6 = arrayList22;
                            this.L$7 = null;
                            this.I$0 = i4;
                            this.I$1 = iIntValue2;
                            this.label = (byte) 8;
                            objFirst7 = StateFlowKt.first(flowSearchSongsExtended2, this);
                            if (objFirst7 != coroutineSingletons) {
                            }
                        }
                        return coroutineSingletons;
                    case 3536149:
                        if (!str2.equals("song") || (str7 = (String) CollectionsKt.getOrNull(1, listSplit$default)) == null) {
                            return mediaSession$MediaItemsWithStartPosition2;
                        }
                        Flow flowSongsByCreateDateAsc = this.this$0.database.songsByCreateDateAsc();
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$4 = str7;
                        this.label = (byte) 1;
                        objFirst3 = StateFlowKt.first(flowSongsByCreateDateAsc, this);
                        break;
                    case 92896879:
                        if (!str2.equals("album") || (str8 = (String) CollectionsKt.getOrNull(2, listSplit$default)) == null || (str9 = (String) CollectionsKt.getOrNull(1, listSplit$default)) == null) {
                            return mediaSession$MediaItemsWithStartPosition2;
                        }
                        Flow flowAlbumWithSongs = this.this$0.database.albumWithSongs(str9);
                        this.L$0 = null;
                        this.L$1 = mediaSession$MediaItemsWithStartPosition2;
                        this.L$4 = str8;
                        this.L$5 = null;
                        this.label = (byte) 3;
                        objFirst4 = StateFlowKt.first(flowAlbumWithSongs, this);
                        if (objFirst4 != coroutineSingletons) {
                            mediaSession$MediaItemsWithStartPosition4 = mediaSession$MediaItemsWithStartPosition2;
                            albumWithSongs = (AlbumWithSongs) objFirst4;
                            if (albumWithSongs != null) {
                                return mediaSession$MediaItemsWithStartPosition4;
                            }
                            List list13 = albumWithSongs.songs;
                            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list13, 10));
                            Iterator it11 = list13.iterator();
                            while (it11.hasNext()) {
                                arrayList5.add(UuidKt.toMediaItem((Song) it11.next()));
                            }
                            Iterator it12 = albumWithSongs.songs.iterator();
                            int i14 = 0;
                            while (true) {
                                if (!it12.hasNext()) {
                                    i14 = -1;
                                } else if (!Intrinsics.areEqual(((Song) it12.next()).getId(), str8)) {
                                    i14++;
                                }
                            }
                            Integer numBoxInt = Boxing.boxInt(i14);
                            num = numBoxInt.intValue() != -1 ? numBoxInt : null;
                            return new MediaSession$MediaItemsWithStartPosition(arrayList5, num != null ? num.intValue() : 0, this.$startPositionMs);
                        }
                        return coroutineSingletons;
                    case 1005805422:
                        if (!str2.equals("youtube_playlist") || (str10 = (String) CollectionsKt.getOrNull(2, listSplit$default)) == null || (str11 = (String) CollectionsKt.getOrNull(1, listSplit$default)) == null) {
                            return mediaSession$MediaItemsWithStartPosition2;
                        }
                        try {
                            YouTube youTube3 = YouTube.INSTANCE;
                            this.L$0 = null;
                            this.L$1 = mediaSession$MediaItemsWithStartPosition2;
                            this.L$4 = str10;
                            this.L$5 = null;
                            this.label = (byte) 5;
                            Object objM1025playlistgIAlus = youTube3.m1025playlistgIAlus(str11, this);
                            if (objM1025playlistgIAlus != coroutineSingletons) {
                                obj3 = objM1025playlistgIAlus;
                                if (obj3 instanceof Result.Failure) {
                                    obj3 = null;
                                }
                                playlistPage = (PlaylistPage) obj3;
                                if (playlistPage != null || (list2 = playlistPage.songs) == null) {
                                    arrayList = EmptyList.INSTANCE;
                                } else {
                                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                    Iterator it13 = list2.iterator();
                                    while (it13.hasNext()) {
                                        arrayList.add(UuidKt.toMediaItem((SongItem) it13.next()));
                                    }
                                }
                                if (!Intrinsics.areEqual(str10, "__shuffle__")) {
                                    return new MediaSession$MediaItemsWithStartPosition(CollectionsKt__IterablesKt.shuffled(arrayList), 0, -9223372036854775807L);
                                }
                                Iterator it14 = arrayList.iterator();
                                int i15 = 0;
                                while (true) {
                                    if (it14.hasNext()) {
                                        String str23 = ((MediaItem) it14.next()).mediaId;
                                        str23.getClass();
                                        if (!StringsKt__StringsJVMKt.endsWith(str23, str10, false)) {
                                            i15++;
                                        }
                                    } else {
                                        i15 = -1;
                                    }
                                }
                                Integer numBoxInt2 = Boxing.boxInt(i15);
                                num = numBoxInt2.intValue() != -1 ? numBoxInt2 : null;
                                return new MediaSession$MediaItemsWithStartPosition(arrayList, num != null ? num.intValue() : 0, -9223372036854775807L);
                            }
                            return coroutineSingletons;
                        } catch (Exception e4) {
                            e = e4;
                            mediaSession$MediaItemsWithStartPosition5 = mediaSession$MediaItemsWithStartPosition2;
                            UtilsKt.reportException(e);
                            return mediaSession$MediaItemsWithStartPosition5;
                        }
                    case 1879474642:
                        if (str2.equals("playlist") && (str12 = (String) CollectionsKt.getOrNull(2, listSplit$default)) != null && (str13 = (String) CollectionsKt.getOrNull(1, listSplit$default)) != null) {
                            if (Intrinsics.areEqual(str13, "LP_LIKED")) {
                                flowLikedSongs = this.this$0.database.likedSongs(SongSortType.CREATE_DATE, true);
                            } else {
                                boolean zAreEqual = Intrinsics.areEqual(str13, "LP_DOWNLOADED");
                                MediaLibrarySessionCallback mediaLibrarySessionCallback4 = this.this$0;
                                if (zAreEqual) {
                                    Map map = (Map) mediaLibrarySessionCallback4.downloadUtil.downloads.getValue();
                                    Flow flowAllSongs = this.this$0.database.allSongs();
                                    DefaultScheduler defaultScheduler4 = Dispatchers.Default;
                                    syncUtils$special$$inlined$map$1 = new DownloadUtil$getDownload$$inlined$map$1(new DownloadUtil$getDownload$$inlined$map$1(StateFlowKt.flowOn(flowAllSongs, DefaultIoScheduler.INSTANCE), map, (byte) 2), map, (byte) 3);
                                } else {
                                    syncUtils$special$$inlined$map$1 = new SyncUtils$special$$inlined$map$1(mediaLibrarySessionCallback4.database.playlistSongs(str13), (byte) 1);
                                }
                                flowLikedSongs = syncUtils$special$$inlined$map$1;
                            }
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$4 = str12;
                            this.L$5 = null;
                            this.label = (byte) 4;
                            objFirst5 = StateFlowKt.first(flowLikedSongs, this);
                            break;
                        } else {
                            return mediaSession$MediaItemsWithStartPosition2;
                        }
                    default:
                        return mediaSession$MediaItemsWithStartPosition2;
                }
            case 1:
                str7 = this.L$4;
                ResultKt.throwOnFailure(obj);
                objFirst3 = obj;
                List list14 = (List) objFirst3;
                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list14, 10));
                Iterator it15 = list14.iterator();
                while (it15.hasNext()) {
                    arrayList6.add(UuidKt.toMediaItem((Song) it15.next()));
                }
                Iterator it16 = list14.iterator();
                int i16 = 0;
                while (true) {
                    if (!it16.hasNext()) {
                        i16 = -1;
                    } else if (!Intrinsics.areEqual(((Song) it16.next()).getId(), str7)) {
                        i16++;
                    }
                }
                Integer numBoxInt3 = Boxing.boxInt(i16);
                num = numBoxInt3.intValue() != -1 ? numBoxInt3 : null;
                return new MediaSession$MediaItemsWithStartPosition(arrayList6, num != null ? num.intValue() : 0, this.$startPositionMs);
            case 2:
                str3 = this.L$4;
                ResultKt.throwOnFailure(obj);
                objFirst = obj;
                i3 = 0;
                List list15 = (List) objFirst;
                ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list15, 10));
                Iterator it17 = list15.iterator();
                while (it17.hasNext()) {
                    arrayList7.add(UuidKt.toMediaItem((Song) it17.next()));
                }
                Iterator it18 = list15.iterator();
                int i17 = i3;
                while (true) {
                    if (!it18.hasNext()) {
                        i17 = -1;
                    } else if (!Intrinsics.areEqual(((Song) it18.next()).getId(), str3)) {
                        i17++;
                    }
                }
                Integer numBoxInt4 = Boxing.boxInt(i17);
                num = numBoxInt4.intValue() != -1 ? numBoxInt4 : null;
                return new MediaSession$MediaItemsWithStartPosition(arrayList7, num != null ? num.intValue() : i3, this.$startPositionMs);
            case 3:
                str8 = this.L$4;
                mediaSession$MediaItemsWithStartPosition4 = this.L$1;
                ResultKt.throwOnFailure(obj);
                objFirst4 = obj;
                albumWithSongs = (AlbumWithSongs) objFirst4;
                if (albumWithSongs != null) {
                }
                break;
            case 4:
                str12 = this.L$4;
                ResultKt.throwOnFailure(obj);
                objFirst5 = obj;
                List list16 = (List) objFirst5;
                if (Intrinsics.areEqual(str12, "__shuffle__")) {
                    List listShuffled = CollectionsKt__IterablesKt.shuffled(list16);
                    ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listShuffled, 10));
                    ArrayList arrayList9 = (ArrayList) listShuffled;
                    int size = arrayList9.size();
                    int i18 = 0;
                    while (i18 < size) {
                        Object obj6 = arrayList9.get(i18);
                        i18++;
                        arrayList8.add(UuidKt.toMediaItem((Song) obj6));
                    }
                    return new MediaSession$MediaItemsWithStartPosition(arrayList8, 0, -9223372036854775807L);
                }
                ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list16, 10));
                Iterator it19 = list16.iterator();
                while (it19.hasNext()) {
                    arrayList10.add(UuidKt.toMediaItem((Song) it19.next()));
                }
                Iterator it20 = list16.iterator();
                int i19 = 0;
                while (true) {
                    if (!it20.hasNext()) {
                        i19 = -1;
                    } else if (!Intrinsics.areEqual(((Song) it20.next()).getId(), str12)) {
                        i19++;
                    }
                }
                Integer numBoxInt5 = Boxing.boxInt(i19);
                num = numBoxInt5.intValue() != -1 ? numBoxInt5 : null;
                return new MediaSession$MediaItemsWithStartPosition(arrayList10, num != null ? num.intValue() : 0, this.$startPositionMs);
            case 5:
                str10 = this.L$4;
                mediaSession$MediaItemsWithStartPosition5 = this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    obj3 = ((Result) obj).value;
                    if (obj3 instanceof Result.Failure) {
                    }
                    playlistPage = (PlaylistPage) obj3;
                    if (playlistPage != null) {
                        arrayList = EmptyList.INSTANCE;
                        break;
                    }
                    if (!Intrinsics.areEqual(str10, "__shuffle__")) {
                    }
                } catch (Exception e5) {
                    e = e5;
                    UtilsKt.reportException(e);
                    return mediaSession$MediaItemsWithStartPosition5;
                }
                break;
            case 6:
                i5 = this.I$0;
                str6 = this.L$5;
                String str24 = this.L$4;
                MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition11 = this.L$1;
                ResultKt.throwOnFailure(obj);
                mediaSession$MediaItemsWithStartPosition3 = mediaSession$MediaItemsWithStartPosition11;
                str5 = str24;
                objFirst2 = obj;
                it2 = ((List) objFirst2).iterator();
                while (true) {
                    if (it2.hasNext()) {
                    }
                }
                playlist = (Playlist) next;
                if (playlist != null) {
                }
                MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition102 = mediaSession$MediaItemsWithStartPosition3;
                i4 = i5;
                mediaSession$MediaItemsWithStartPosition2 = mediaSession$MediaItemsWithStartPosition102;
                ArrayList arrayList222 = new ArrayList();
                int iIntValue22 = ((Number) UtilsKt.get(UtilsKt.getDataStore(this.this$0.context), PreferenceKeysKt.AndroidAutoSearchLocalLimitKey, Boxing.boxInt(75))).intValue();
                Flow flowSearchSongsExtended22 = this.this$0.database.searchSongsExtended(iIntValue22, str6);
                this.L$0 = coroutineScope;
                this.L$1 = mediaSession$MediaItemsWithStartPosition2;
                this.L$4 = str5;
                this.L$5 = str6;
                this.L$6 = arrayList222;
                this.L$7 = null;
                this.I$0 = i4;
                this.I$1 = iIntValue22;
                this.label = (byte) 8;
                objFirst7 = StateFlowKt.first(flowSearchSongsExtended22, this);
                if (objFirst7 != coroutineSingletons) {
                }
                return coroutineSingletons;
            case 7:
                i5 = this.I$0;
                str6 = this.L$5;
                String str25 = this.L$4;
                MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition12 = this.L$1;
                ResultKt.throwOnFailure(obj);
                mediaSession$MediaItemsWithStartPosition3 = mediaSession$MediaItemsWithStartPosition12;
                str5 = str25;
                objFirst6 = obj;
                List list17 = (List) objFirst6;
                if (!list17.isEmpty()) {
                    ArrayList arrayList11 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list17, 10));
                    Iterator it21 = list17.iterator();
                    while (it21.hasNext()) {
                        arrayList11.add(UuidKt.toMediaItem(((PlaylistSong) it21.next()).song));
                    }
                    return new MediaSession$MediaItemsWithStartPosition(arrayList11, 0, -9223372036854775807L);
                }
                MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition1022 = mediaSession$MediaItemsWithStartPosition3;
                i4 = i5;
                mediaSession$MediaItemsWithStartPosition2 = mediaSession$MediaItemsWithStartPosition1022;
                ArrayList arrayList2222 = new ArrayList();
                int iIntValue222 = ((Number) UtilsKt.get(UtilsKt.getDataStore(this.this$0.context), PreferenceKeysKt.AndroidAutoSearchLocalLimitKey, Boxing.boxInt(75))).intValue();
                Flow flowSearchSongsExtended222 = this.this$0.database.searchSongsExtended(iIntValue222, str6);
                this.L$0 = coroutineScope;
                this.L$1 = mediaSession$MediaItemsWithStartPosition2;
                this.L$4 = str5;
                this.L$5 = str6;
                this.L$6 = arrayList2222;
                this.L$7 = null;
                this.I$0 = i4;
                this.I$1 = iIntValue222;
                this.label = (byte) 8;
                objFirst7 = StateFlowKt.first(flowSearchSongsExtended222, this);
                if (objFirst7 != coroutineSingletons) {
                }
                return coroutineSingletons;
            case 8:
                int i20 = this.I$1;
                i7 = this.I$0;
                List list18 = this.L$6;
                String str26 = this.L$5;
                String str27 = this.L$4;
                MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition13 = this.L$1;
                ResultKt.throwOnFailure(obj);
                list3 = list18;
                mediaSession$MediaItemsWithStartPosition6 = mediaSession$MediaItemsWithStartPosition13;
                str14 = str27;
                str15 = str26;
                objFirst7 = obj;
                i6 = i20;
                List list102 = (List) objFirst7;
                list3.addAll(list102);
                if (i7 == 0) {
                    it3 = list3.iterator();
                    i8 = 0;
                    while (true) {
                        if (it3.hasNext()) {
                        }
                        i8++;
                    }
                    if (i9 == -1) {
                    }
                    break;
                }
                String str222 = str15;
                list4 = list3;
                list5 = list102;
                str16 = str14;
                str17 = str222;
                mediaSession$MediaItemsWithStartPosition7 = mediaSession$MediaItemsWithStartPosition6;
                r3 = i6;
                YouTube youTube22 = YouTube.INSTANCE;
                this.L$0 = coroutineScope;
                this.L$1 = mediaSession$MediaItemsWithStartPosition7;
                this.L$4 = str16;
                this.L$5 = str17;
                this.L$6 = list4;
                this.L$7 = list5;
                this.I$0 = i7;
                this.I$1 = r3;
                this.label = (byte) 10;
                objM1039searchMVsJJCw = YouTube.INSTANCE.m1039searchMVsJJCw(str17, "EgWKAQIIAWoKEAkQBRAKEAMQBA%3D%3D", false, this);
                if (objM1039searchMVsJJCw != coroutineSingletons) {
                }
                return coroutineSingletons;
            case 9:
                int i21 = this.I$1;
                i7 = this.I$0;
                list6 = this.L$7;
                list3 = this.L$6;
                str15 = this.L$5;
                str14 = this.L$4;
                mediaSession$MediaItemsWithStartPosition8 = this.L$1;
                ResultKt.throwOnFailure(obj);
                objFirst8 = obj;
                i10 = i21;
                song5 = (Song) objFirst8;
                if (song5 != null) {
                }
                mediaSession$MediaItemsWithStartPosition7 = mediaSession$MediaItemsWithStartPosition8;
                str16 = str14;
                str17 = str15;
                list4 = list3;
                list5 = list6;
                r3 = i10;
                YouTube youTube222 = YouTube.INSTANCE;
                this.L$0 = coroutineScope;
                this.L$1 = mediaSession$MediaItemsWithStartPosition7;
                this.L$4 = str16;
                this.L$5 = str17;
                this.L$6 = list4;
                this.L$7 = list5;
                this.I$0 = i7;
                this.I$1 = r3;
                this.label = (byte) 10;
                objM1039searchMVsJJCw = YouTube.INSTANCE.m1039searchMVsJJCw(str17, "EgWKAQIIAWoKEAkQBRAKEAMQBA%3D%3D", false, this);
                if (objM1039searchMVsJJCw != coroutineSingletons) {
                }
                return coroutineSingletons;
            case 10:
                r3 = this.I$1;
                i11 = this.I$0;
                list5 = this.L$7;
                list4 = this.L$6;
                str17 = this.L$5;
                str16 = this.L$4;
                mediaSession$MediaItemsWithStartPosition7 = this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    obj4 = ((Result) obj).value;
                    r3 = r3;
                    if (obj4 instanceof Result.Failure) {
                    }
                    searchResult = (SearchResult) obj4;
                    if (searchResult == null) {
                    }
                    MediaLibrarySessionCallback mediaLibrarySessionCallback22 = this.this$0;
                    it4 = emptyList.iterator();
                    mediaSession$MediaItemsWithStartPosition9 = mediaSession$MediaItemsWithStartPosition7;
                    str18 = str16;
                    str19 = str17;
                    list7 = list4;
                    mediaLibrarySessionCallback = mediaLibrarySessionCallback22;
                    r3 = obj;
                    if (!it4.hasNext()) {
                    }
                } catch (Exception e6) {
                    e = e6;
                    UtilsKt.reportException(e);
                    String str2122 = str17;
                    list7 = list4;
                    mediaSession$MediaItemsWithStartPosition = mediaSession$MediaItemsWithStartPosition7;
                    str18 = str16;
                    str19 = str2122;
                    b3 = r3;
                    if (!list7.isEmpty()) {
                    }
                    return mediaSession$MediaItemsWithStartPosition;
                }
                break;
            case 11:
                r3 = this.I$1;
                i11 = this.I$0;
                it4 = this.L$11;
                mediaLibrarySessionCallback = (MediaLibrarySessionCallback) this.L$10;
                list7 = this.L$6;
                str19 = this.L$5;
                str18 = this.L$4;
                mediaSession$MediaItemsWithStartPosition9 = this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    objFirst9 = obj;
                    r3 = r3;
                } catch (Exception unused) {
                }
                song6 = (Song) objFirst9;
                if (song6 != null) {
                }
                if (!it4.hasNext()) {
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ?? r32 = this.I$1;
                i11 = this.I$0;
                YouTubeQueue youTubeQueue2 = (YouTubeQueue) this.L$9;
                Song song8 = this.L$8;
                mediaSession$MediaItemsWithStartPosition = this.L$1;
                ResultKt.throwOnFailure(obj);
                objWithContext = obj;
                b4 = r32;
                r7 = youTubeQueue2;
                r9 = song8;
                objCreateFailure = (Queue.Status) objWithContext;
                b2 = b4;
                youTubeQueue = r7;
                song3 = r9;
                obj2 = objCreateFailure;
                if (obj2 instanceof Result.Failure) {
                }
                status = (Queue.Status) obj2;
                b = b2;
                song = song3;
                if (status != null) {
                }
                Continuation continuation22 = null;
                song2 = song;
                if (song2 == null) {
                }
                break;
            case 13:
                status = (Queue.Status) this.L$10;
                song4 = this.L$8;
                ResultKt.throwOnFailure(obj);
                List<MediaItem> items2 = status.getItems();
                it = status.getItems().iterator();
                i = 0;
                while (true) {
                    if (it.hasNext()) {
                    }
                    i++;
                }
                return new MediaSession$MediaItemsWithStartPosition(items2, i2 >= 0 ? 0 : i2, -9223372036854775807L);
            case 14:
                list = (List) this.L$9;
                ResultKt.throwOnFailure(obj);
                return new MediaSession$MediaItemsWithStartPosition(list, 0, -9223372036854775807L);
            default:
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
