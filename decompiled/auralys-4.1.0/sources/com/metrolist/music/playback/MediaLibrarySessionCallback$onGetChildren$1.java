package com.metrolist.music.playback;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.session.LibraryResult;
import androidx.media3.session.MediaLibraryService;
import coil3.network.HttpException;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.Artist;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.pages.HomePage;
import com.metrolist.innertube.pages.PlaylistPage;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.db.DatabaseDao_Impl$$ExternalSyntheticLambda7;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.ui.screens.settings.AiSettingsKt;
import com.metrolist.music.ui.screens.settings.AndroidAutoSection;
import com.metrolist.music.utils.UtilsKt;
import com.yalantis.ucrop.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.HexFormatKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class MediaLibrarySessionCallback$onGetChildren$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $page;
    public final /* synthetic */ int $pageSize;
    public final /* synthetic */ MediaLibraryService.LibraryParams $params;
    public final /* synthetic */ String $parentId;
    public int I$0;
    public int I$1;
    public List L$0;
    public byte label;
    public final /* synthetic */ MediaLibrarySessionCallback this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrarySessionCallback$onGetChildren$1(MediaLibrarySessionCallback mediaLibrarySessionCallback, String str, int i, int i2, MediaLibraryService.LibraryParams libraryParams, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaLibrarySessionCallback;
        this.$parentId = str;
        this.$page = i;
        this.$pageSize = i2;
        this.$params = libraryParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrarySessionCallback$onGetChildren$1(this.this$0, this.$parentId, this.$page, this.$pageSize, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrarySessionCallback$onGetChildren$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x034b, code lost:
    
        if (r0 == r2) goto L135;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0275 A[Catch: Exception -> 0x0048, LOOP:1: B:99:0x026f->B:101:0x0275, LOOP_END, TryCatch #2 {Exception -> 0x0048, blocks: (B:16:0x0040, B:98:0x0260, B:99:0x026f, B:101:0x0275, B:102:0x0281, B:104:0x028d, B:106:0x0297, B:107:0x029b, B:109:0x02a7, B:111:0x02b8, B:112:0x02bc, B:114:0x02cd, B:116:0x02de, B:117:0x02e2, B:119:0x02f4, B:121:0x0313, B:123:0x0317, B:125:0x031b, B:127:0x0321, B:21:0x0051, B:83:0x022c, B:85:0x0232, B:86:0x0235, B:89:0x023a, B:95:0x024d, B:92:0x023f, B:94:0x0248, B:80:0x0218, B:78:0x020d), top: B:179:0x001a, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x028d A[Catch: Exception -> 0x0048, TryCatch #2 {Exception -> 0x0048, blocks: (B:16:0x0040, B:98:0x0260, B:99:0x026f, B:101:0x0275, B:102:0x0281, B:104:0x028d, B:106:0x0297, B:107:0x029b, B:109:0x02a7, B:111:0x02b8, B:112:0x02bc, B:114:0x02cd, B:116:0x02de, B:117:0x02e2, B:119:0x02f4, B:121:0x0313, B:123:0x0317, B:125:0x031b, B:127:0x0321, B:21:0x0051, B:83:0x022c, B:85:0x0232, B:86:0x0235, B:89:0x023a, B:95:0x024d, B:92:0x023f, B:94:0x0248, B:80:0x0218, B:78:0x020d), top: B:179:0x001a, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02a7 A[Catch: Exception -> 0x0048, TryCatch #2 {Exception -> 0x0048, blocks: (B:16:0x0040, B:98:0x0260, B:99:0x026f, B:101:0x0275, B:102:0x0281, B:104:0x028d, B:106:0x0297, B:107:0x029b, B:109:0x02a7, B:111:0x02b8, B:112:0x02bc, B:114:0x02cd, B:116:0x02de, B:117:0x02e2, B:119:0x02f4, B:121:0x0313, B:123:0x0317, B:125:0x031b, B:127:0x0321, B:21:0x0051, B:83:0x022c, B:85:0x0232, B:86:0x0235, B:89:0x023a, B:95:0x024d, B:92:0x023f, B:94:0x0248, B:80:0x0218, B:78:0x020d), top: B:179:0x001a, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02cd A[Catch: Exception -> 0x0048, TryCatch #2 {Exception -> 0x0048, blocks: (B:16:0x0040, B:98:0x0260, B:99:0x026f, B:101:0x0275, B:102:0x0281, B:104:0x028d, B:106:0x0297, B:107:0x029b, B:109:0x02a7, B:111:0x02b8, B:112:0x02bc, B:114:0x02cd, B:116:0x02de, B:117:0x02e2, B:119:0x02f4, B:121:0x0313, B:123:0x0317, B:125:0x031b, B:127:0x0321, B:21:0x0051, B:83:0x022c, B:85:0x0232, B:86:0x0235, B:89:0x023a, B:95:0x024d, B:92:0x023f, B:94:0x0248, B:80:0x0218, B:78:0x020d), top: B:179:0x001a, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02f4 A[Catch: Exception -> 0x0048, TryCatch #2 {Exception -> 0x0048, blocks: (B:16:0x0040, B:98:0x0260, B:99:0x026f, B:101:0x0275, B:102:0x0281, B:104:0x028d, B:106:0x0297, B:107:0x029b, B:109:0x02a7, B:111:0x02b8, B:112:0x02bc, B:114:0x02cd, B:116:0x02de, B:117:0x02e2, B:119:0x02f4, B:121:0x0313, B:123:0x0317, B:125:0x031b, B:127:0x0321, B:21:0x0051, B:83:0x022c, B:85:0x0232, B:86:0x0235, B:89:0x023a, B:95:0x024d, B:92:0x023f, B:94:0x0248, B:80:0x0218, B:78:0x020d), top: B:179:0x001a, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0218 A[Catch: Exception -> 0x0048, TryCatch #2 {Exception -> 0x0048, blocks: (B:16:0x0040, B:98:0x0260, B:99:0x026f, B:101:0x0275, B:102:0x0281, B:104:0x028d, B:106:0x0297, B:107:0x029b, B:109:0x02a7, B:111:0x02b8, B:112:0x02bc, B:114:0x02cd, B:116:0x02de, B:117:0x02e2, B:119:0x02f4, B:121:0x0313, B:123:0x0317, B:125:0x031b, B:127:0x0321, B:21:0x0051, B:83:0x022c, B:85:0x0232, B:86:0x0235, B:89:0x023a, B:95:0x024d, B:92:0x023f, B:94:0x0248, B:80:0x0218, B:78:0x020d), top: B:179:0x001a, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0232 A[Catch: Exception -> 0x0048, TryCatch #2 {Exception -> 0x0048, blocks: (B:16:0x0040, B:98:0x0260, B:99:0x026f, B:101:0x0275, B:102:0x0281, B:104:0x028d, B:106:0x0297, B:107:0x029b, B:109:0x02a7, B:111:0x02b8, B:112:0x02bc, B:114:0x02cd, B:116:0x02de, B:117:0x02e2, B:119:0x02f4, B:121:0x0313, B:123:0x0317, B:125:0x031b, B:127:0x0321, B:21:0x0051, B:83:0x022c, B:85:0x0232, B:86:0x0235, B:89:0x023a, B:95:0x024d, B:92:0x023f, B:94:0x0248, B:80:0x0218, B:78:0x020d), top: B:179:0x001a, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023f A[Catch: Exception -> 0x0048, TryCatch #2 {Exception -> 0x0048, blocks: (B:16:0x0040, B:98:0x0260, B:99:0x026f, B:101:0x0275, B:102:0x0281, B:104:0x028d, B:106:0x0297, B:107:0x029b, B:109:0x02a7, B:111:0x02b8, B:112:0x02bc, B:114:0x02cd, B:116:0x02de, B:117:0x02e2, B:119:0x02f4, B:121:0x0313, B:123:0x0317, B:125:0x031b, B:127:0x0321, B:21:0x0051, B:83:0x022c, B:85:0x0232, B:86:0x0235, B:89:0x023a, B:95:0x024d, B:92:0x023f, B:94:0x0248, B:80:0x0218, B:78:0x020d), top: B:179:0x001a, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x025e  */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0228 -> B:83:0x022c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List list;
        ArrayList arrayList;
        List listPlus;
        long j;
        long size;
        long j2;
        long size2;
        Object objLoadLocalChildren;
        Object obj2;
        Object objM1025playlistgIAlus;
        List arrayList2;
        int i;
        String str;
        int i2;
        MediaItem mediaItemBrowsableMediaItem;
        Object objBookmarkedPlaylistBrowseIds;
        Iterator it;
        int size3;
        int i3;
        int size4;
        int i4;
        int size5;
        int i5;
        int size6;
        int i6;
        List<SongItem> listFilterVideoSongs;
        String str2;
        List list2;
        byte b = this.label;
        int i7 = this.$pageSize;
        int i8 = this.$page;
        MediaLibraryService.LibraryParams libraryParams = this.$params;
        List list3 = EmptyList.INSTANCE;
        String str3 = this.$parentId;
        MediaLibrarySessionCallback mediaLibrarySessionCallback = this.this$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
                try {
                } catch (Exception e) {
                    e.printStackTrace();
                    arrayList = list3;
                }
            } catch (Exception e2) {
                e = e2;
                list = list3;
            }
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = (byte) 1;
                objLoadLocalChildren = mediaLibrarySessionCallback.loadLocalChildren(str3, i8, i7, this);
                if (objLoadLocalChildren == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (b != 1) {
                if (b == 2) {
                    i = this.I$1;
                    i2 = this.I$0;
                    arrayList2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    Object objM987home0E7RQCE$default = ((Result) obj).value;
                    Throwable thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objM987home0E7RQCE$default);
                    if (thM1866exceptionOrNullimpl != null) {
                        thM1866exceptionOrNullimpl.printStackTrace();
                    }
                    if (objM987home0E7RQCE$default instanceof Result.Failure) {
                        objM987home0E7RQCE$default = null;
                    }
                    HomePage homePage = (HomePage) objM987home0E7RQCE$default;
                    if (homePage == null) {
                        arrayList2.addAll(homePage.sections);
                        str = homePage.continuation;
                        if (str != null) {
                            i++;
                            if (i >= i2) {
                                YouTube youTube = YouTube.INSTANCE;
                                this.L$0 = arrayList2;
                                this.I$0 = i2;
                                this.I$1 = i;
                                this.label = (byte) 2;
                                objM987home0E7RQCE$default = YouTube.m987home0E7RQCE$default(str, null, this, 2);
                                if (objM987home0E7RQCE$default == coroutineSingletons) {
                                }
                                Throwable thM1866exceptionOrNullimpl2 = Result.m1866exceptionOrNullimpl(objM987home0E7RQCE$default);
                                if (thM1866exceptionOrNullimpl2 != null) {
                                }
                                if (objM987home0E7RQCE$default instanceof Result.Failure) {
                                }
                                HomePage homePage2 = (HomePage) objM987home0E7RQCE$default;
                                if (homePage2 == null) {
                                }
                            }
                            return coroutineSingletons;
                        }
                    }
                    MusicDatabase musicDatabase = mediaLibrarySessionCallback.database;
                    this.L$0 = arrayList2;
                    this.I$0 = i2;
                    this.label = (byte) 3;
                    objBookmarkedPlaylistBrowseIds = musicDatabase.$$delegate_0.bookmarkedPlaylistBrowseIds(this);
                    if (objBookmarkedPlaylistBrowseIds == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    Set set = CollectionsKt.toSet((Iterable) objBookmarkedPlaylistBrowseIds);
                    ArrayList arrayList3 = new ArrayList();
                    it = arrayList2.iterator();
                    while (it.hasNext()) {
                    }
                    ArrayList arrayList4 = new ArrayList();
                    size3 = arrayList3.size();
                    i3 = 0;
                    while (i3 < size3) {
                    }
                    ArrayList arrayList5 = new ArrayList();
                    size4 = arrayList4.size();
                    i4 = 0;
                    while (i4 < size4) {
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList6 = new ArrayList();
                    size5 = arrayList5.size();
                    i5 = 0;
                    while (i5 < size5) {
                    }
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
                    size6 = arrayList6.size();
                    i6 = 0;
                    while (i6 < size6) {
                    }
                    list = list3;
                    listPlus = arrayList;
                    long j3 = i7;
                    j = i8 * j3;
                    size = listPlus.size();
                    if (j > size) {
                    }
                    int i9 = (int) j;
                    j2 = i9 + j3;
                    size2 = listPlus.size();
                    if (j2 > size2) {
                    }
                    return LibraryResult.ofItemList(listPlus.subList(i9, (int) j2), libraryParams);
                }
                if (b == 3) {
                    List list4 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    arrayList2 = list4;
                    objBookmarkedPlaylistBrowseIds = obj;
                    Set set2 = CollectionsKt.toSet((Iterable) objBookmarkedPlaylistBrowseIds);
                    ArrayList arrayList32 = new ArrayList();
                    it = arrayList2.iterator();
                    while (it.hasNext()) {
                        CollectionsKt__MutableCollectionsKt.addAll(((HomePage.Section) it.next()).items, arrayList32);
                    }
                    ArrayList arrayList42 = new ArrayList();
                    size3 = arrayList32.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj3 = arrayList32.get(i3);
                        i3++;
                        if (obj3 instanceof PlaylistItem) {
                            arrayList42.add(obj3);
                        }
                    }
                    ArrayList arrayList52 = new ArrayList();
                    size4 = arrayList42.size();
                    i4 = 0;
                    while (i4 < size4) {
                        Object obj4 = arrayList42.get(i4);
                        i4++;
                        if (!set2.contains(((PlaylistItem) obj4).id)) {
                            arrayList52.add(obj4);
                        }
                    }
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList62 = new ArrayList();
                    size5 = arrayList52.size();
                    i5 = 0;
                    while (i5 < size5) {
                        Object obj5 = arrayList52.get(i5);
                        i5++;
                        if (hashSet2.add(((PlaylistItem) obj5).id)) {
                            arrayList62.add(obj5);
                        }
                    }
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList62, 10));
                    size6 = arrayList62.size();
                    i6 = 0;
                    while (i6 < size6) {
                        Object obj6 = arrayList62.get(i6);
                        i6++;
                        PlaylistItem playlistItem = (PlaylistItem) obj6;
                        String str4 = "youtube_playlist/" + playlistItem.id;
                        String str5 = playlistItem.title;
                        Artist artist = playlistItem.author;
                        String str6 = artist != null ? artist.name : null;
                        String str7 = playlistItem.thumbnail;
                        Uri uri = str7 != null ? Uri.parse(str7) : null;
                        mediaLibrarySessionCallback.getClass();
                        arrayList.add(MediaLibrarySessionCallback.browsableMediaItem(str4, str5, str6, uri, 13));
                    }
                    list = list3;
                    listPlus = arrayList;
                    long j32 = i7;
                    j = i8 * j32;
                    size = listPlus.size();
                    if (j > size) {
                    }
                    int i92 = (int) j;
                    j2 = i92 + j32;
                    size2 = listPlus.size();
                    if (j2 > size2) {
                    }
                    return LibraryResult.ofItemList(listPlus.subList(i92, (int) j2), libraryParams);
                }
                if (b != 4) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                objM1025playlistgIAlus = ((Result) obj).value;
                obj2 = null;
                PlaylistPage playlistPage = (PlaylistPage) (objM1025playlistgIAlus instanceof Result.Failure ? obj2 : objM1025playlistgIAlus);
                if (playlistPage == null || (list2 = playlistPage.songs) == null) {
                    listFilterVideoSongs = list3;
                } else {
                    List listTake = CollectionsKt.take(list2, 100);
                    DataStore dataStore = UtilsKt.getDataStore(mediaLibrarySessionCallback.context);
                    Preferences$Key preferences$Key = PreferenceKeysKt.HideExplicitKey;
                    Boolean bool = Boolean.FALSE;
                    listFilterVideoSongs = HexFormatKt.filterVideoSongs(HexFormatKt.filterExplicit(listTake, ((Boolean) UtilsKt.get(dataStore, preferences$Key, bool)).booleanValue()), ((Boolean) UtilsKt.get(UtilsKt.getDataStore(mediaLibrarySessionCallback.context), PreferenceKeysKt.HideVideoSongsKey, bool)).booleanValue());
                }
                MediaItem.Builder builder = new MediaItem.Builder();
                builder.mediaId = str3 + "/__shuffle__";
                MediaMetadata.Builder builder2 = new MediaMetadata.Builder();
                Context context = mediaLibrarySessionCallback.context;
                Context context2 = mediaLibrarySessionCallback.context;
                builder2.title = context.getString(R.string.shuffle);
                builder2.artworkUri = mediaLibrarySessionCallback.drawableUri(R.drawable.shuffle);
                builder2.isPlayable = Boolean.TRUE;
                builder2.isBrowsable = Boolean.FALSE;
                builder2.mediaType = new Integer(1);
                builder.mediaMetadata = new MediaMetadata(builder2);
                List listListOf = CollectionsKt__IterablesKt.listOf(builder.build());
                ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterVideoSongs, 10));
                for (SongItem songItem : listFilterVideoSongs) {
                    MediaItem.Builder builder3 = new MediaItem.Builder();
                    String str8 = songItem.id;
                    List list5 = songItem.artists;
                    builder3.mediaId = str3 + "/" + str8;
                    MediaMetadata.Builder builder4 = new MediaMetadata.Builder();
                    builder4.title = songItem.title;
                    Bundle bundle = new Bundle();
                    if (songItem.explicit) {
                        list = list3;
                        str2 = str3;
                        try {
                            bundle.putLong("android.media.IS_EXPLICIT", 1L);
                        } catch (Exception e3) {
                            e = e3;
                            try {
                                e.printStackTrace();
                                listPlus = list;
                                long j322 = i7;
                                j = i8 * j322;
                                size = listPlus.size();
                                if (j > size) {
                                }
                                int i922 = (int) j;
                                j2 = i922 + j322;
                                size2 = listPlus.size();
                                if (j2 > size2) {
                                }
                                return LibraryResult.ofItemList(listPlus.subList(i922, (int) j2), libraryParams);
                            } catch (Exception e4) {
                                e = e4;
                                e.printStackTrace();
                                return LibraryResult.ofItemList(list, libraryParams);
                            }
                        }
                    } else {
                        list = list3;
                        str2 = str3;
                    }
                    builder4.extras = bundle;
                    builder4.subtitle = UtilsKt.joinToArtistString(list5, UtilsKt.getArtistSeparator(context2), new DatabaseDao_Impl$$ExternalSyntheticLambda7((byte) 24));
                    builder4.artist = UtilsKt.joinToArtistString(list5, UtilsKt.getArtistSeparator(context2), new DatabaseDao_Impl$$ExternalSyntheticLambda7((byte) 25));
                    builder4.artworkUri = Uri.parse(songItem.thumbnail);
                    builder4.isPlayable = Boolean.TRUE;
                    builder4.isBrowsable = Boolean.FALSE;
                    builder4.mediaType = new Integer(1);
                    builder3.mediaMetadata = new MediaMetadata(builder4);
                    arrayList7.add(builder3.build());
                    list3 = list;
                    str3 = str2;
                }
                list = list3;
                listPlus = CollectionsKt.plus((Iterable) arrayList7, (Collection) listListOf);
                long j3222 = i7;
                j = i8 * j3222;
                size = listPlus.size();
                if (j > size) {
                    j = size;
                }
                int i9222 = (int) j;
                j2 = i9222 + j3222;
                size2 = listPlus.size();
                if (j2 > size2) {
                    j2 = size2;
                }
                return LibraryResult.ofItemList(listPlus.subList(i9222, (int) j2), libraryParams);
            }
            ResultKt.throwOnFailure(obj);
            objLoadLocalChildren = obj;
            List list6 = (List) objLoadLocalChildren;
            if (list6 != null) {
                return LibraryResult.ofItemList(list6, libraryParams);
            }
            if (Intrinsics.areEqual(str3, "root")) {
                Context context3 = mediaLibrarySessionCallback.context;
                Context context4 = mediaLibrarySessionCallback.context;
                DataStore dataStore2 = UtilsKt.getDataStore(context3);
                Preferences$Key preferences$Key2 = PreferenceKeysKt.AndroidAutoSectionsOrderKey;
                AndroidAutoSection[] androidAutoSectionArrValues = AndroidAutoSection.values();
                ArrayList arrayList8 = new ArrayList(androidAutoSectionArrValues.length);
                for (AndroidAutoSection androidAutoSection : androidAutoSectionArrValues) {
                    arrayList8.add(new Pair(androidAutoSection, Boolean.TRUE));
                }
                ArrayList arrayListDeserializeSections = AiSettingsKt.deserializeSections((String) UtilsKt.get(dataStore2, preferences$Key2, AiSettingsKt.serializeSections(arrayList8)));
                boolean zBooleanValue = ((Boolean) UtilsKt.get(UtilsKt.getDataStore(context4), PreferenceKeysKt.AndroidAutoYouTubePlaylistsKey, Boolean.FALSE)).booleanValue();
                ArrayList arrayList9 = new ArrayList();
                int size7 = arrayListDeserializeSections.size();
                int i10 = 0;
                while (i10 < size7) {
                    Object obj7 = arrayListDeserializeSections.get(i10);
                    i10++;
                    if (((Boolean) ((Pair) obj7).second).booleanValue()) {
                        arrayList9.add(obj7);
                    }
                }
                boolean zIsEmpty = arrayList9.isEmpty();
                Collection collectionListOf = arrayList9;
                if (zIsEmpty) {
                    collectionListOf = CollectionsKt__IterablesKt.listOf(new Pair(AndroidAutoSection.LIKED, Boolean.TRUE));
                }
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionListOf, 10));
                Iterator it2 = collectionListOf.iterator();
                while (it2.hasNext()) {
                    int iOrdinal = ((AndroidAutoSection) ((Pair) it2.next()).first).ordinal();
                    if (iOrdinal == 0) {
                        String string = context4.getString(R.string.liked_songs);
                        string.getClass();
                        mediaItemBrowsableMediaItem = MediaLibrarySessionCallback.browsableMediaItem("playlist/LP_LIKED", string, null, mediaLibrarySessionCallback.drawableUri(R.drawable.favorite), 13);
                    } else if (iOrdinal == 1) {
                        String string2 = context4.getString(R.string.songs);
                        string2.getClass();
                        mediaItemBrowsableMediaItem = MediaLibrarySessionCallback.browsableMediaItem("song", string2, null, mediaLibrarySessionCallback.drawableUri(R.drawable.music_note), 13);
                    } else if (iOrdinal == 2) {
                        String string3 = context4.getString(R.string.artists);
                        string3.getClass();
                        mediaItemBrowsableMediaItem = MediaLibrarySessionCallback.browsableMediaItem("artist", string3, null, mediaLibrarySessionCallback.drawableUri(R.drawable.artist), 22);
                    } else if (iOrdinal == 3) {
                        String string4 = context4.getString(R.string.albums);
                        string4.getClass();
                        mediaItemBrowsableMediaItem = MediaLibrarySessionCallback.browsableMediaItem("album", string4, null, mediaLibrarySessionCallback.drawableUri(R.drawable.album), 21);
                    } else {
                        if (iOrdinal != 4) {
                            throw new HttpException();
                        }
                        String string5 = context4.getString(R.string.playlists);
                        string5.getClass();
                        mediaItemBrowsableMediaItem = MediaLibrarySessionCallback.browsableMediaItem("playlist", string5, null, mediaLibrarySessionCallback.drawableUri(R.drawable.queue_music), 24);
                    }
                    arrayList.add(mediaItemBrowsableMediaItem);
                }
                if (zBooleanValue) {
                    String string6 = mediaLibrarySessionCallback.context.getString(R.string.mixes);
                    string6.getClass();
                    arrayList = CollectionsKt.plus(MediaLibrarySessionCallback.browsableMediaItem("youtube_playlist", string6, null, mediaLibrarySessionCallback.drawableUri(R.drawable.explore_outlined), 24), arrayList);
                }
                list = list3;
                listPlus = arrayList;
                long j32222 = i7;
                j = i8 * j32222;
                size = listPlus.size();
                if (j > size) {
                }
                int i92222 = (int) j;
                j2 = i92222 + j32222;
                size2 = listPlus.size();
                if (j2 > size2) {
                }
                return LibraryResult.ofItemList(listPlus.subList(i92222, (int) j2), libraryParams);
            }
            if (Intrinsics.areEqual(str3, "youtube_playlist")) {
                if (!((Boolean) UtilsKt.get(UtilsKt.getDataStore(mediaLibrarySessionCallback.context), PreferenceKeysKt.AndroidAutoYouTubePlaylistsKey, Boolean.FALSE)).booleanValue()) {
                    List list7 = list3;
                    list = list7;
                    listPlus = list7;
                    long j322222 = i7;
                    j = i8 * j322222;
                    size = listPlus.size();
                    if (j > size) {
                    }
                    int i922222 = (int) j;
                    j2 = i922222 + j322222;
                    size2 = listPlus.size();
                    if (j2 > size2) {
                    }
                    return LibraryResult.ofItemList(listPlus.subList(i922222, (int) j2), libraryParams);
                }
                arrayList2 = new ArrayList();
                i = 0;
                str = null;
                i2 = 4;
                if (i >= i2) {
                    MusicDatabase musicDatabase2 = mediaLibrarySessionCallback.database;
                    this.L$0 = arrayList2;
                    this.I$0 = i2;
                    this.label = (byte) 3;
                    objBookmarkedPlaylistBrowseIds = musicDatabase2.$$delegate_0.bookmarkedPlaylistBrowseIds(this);
                    if (objBookmarkedPlaylistBrowseIds == coroutineSingletons) {
                    }
                    Set set22 = CollectionsKt.toSet((Iterable) objBookmarkedPlaylistBrowseIds);
                    ArrayList arrayList322 = new ArrayList();
                    it = arrayList2.iterator();
                    while (it.hasNext()) {
                    }
                    ArrayList arrayList422 = new ArrayList();
                    size3 = arrayList322.size();
                    i3 = 0;
                    while (i3 < size3) {
                    }
                    ArrayList arrayList522 = new ArrayList();
                    size4 = arrayList422.size();
                    i4 = 0;
                    while (i4 < size4) {
                    }
                    HashSet hashSet22 = new HashSet();
                    ArrayList arrayList622 = new ArrayList();
                    size5 = arrayList522.size();
                    i5 = 0;
                    while (i5 < size5) {
                    }
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList622, 10));
                    size6 = arrayList622.size();
                    i6 = 0;
                    while (i6 < size6) {
                    }
                    list = list3;
                    listPlus = arrayList;
                    long j3222222 = i7;
                    j = i8 * j3222222;
                    size = listPlus.size();
                    if (j > size) {
                    }
                    int i9222222 = (int) j;
                    j2 = i9222222 + j3222222;
                    size2 = listPlus.size();
                    if (j2 > size2) {
                    }
                    return LibraryResult.ofItemList(listPlus.subList(i9222222, (int) j2), libraryParams);
                }
                return coroutineSingletons;
            }
            if (!StringsKt__StringsJVMKt.startsWith(str3, "youtube_playlist/", false)) {
                list = list3;
                listPlus = list;
                long j32222222 = i7;
                j = i8 * j32222222;
                size = listPlus.size();
                if (j > size) {
                }
                int i92222222 = (int) j;
                j2 = i92222222 + j32222222;
                size2 = listPlus.size();
                if (j2 > size2) {
                }
                return LibraryResult.ofItemList(listPlus.subList(i92222222, (int) j2), libraryParams);
            }
            String strRemovePrefix = StringsKt.removePrefix(str3, "youtube_playlist/");
            YouTube youTube2 = YouTube.INSTANCE;
            obj2 = null;
            this.L$0 = null;
            this.label = (byte) 4;
            objM1025playlistgIAlus = youTube2.m1025playlistgIAlus(strRemovePrefix, this);
        } catch (Exception e5) {
            e = e5;
            list = list3;
            e.printStackTrace();
            return LibraryResult.ofItemList(list, libraryParams);
        }
    }
}
