package com.metrolist.music.playback;

import android.net.Uri;
import android.os.Bundle;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.session.LibraryResult;
import androidx.media3.session.MediaLibraryService;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.Artist;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.pages.SearchResult;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.db.DatabaseDao_Impl$$ExternalSyntheticLambda7;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.ui.menu.YouTubeSongMenuKt$$ExternalSyntheticLambda51;
import com.metrolist.music.utils.UtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.HexFormatKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class MediaLibrarySessionCallback$onGetSearchResult$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MediaLibraryService.LibraryParams $params;
    public final /* synthetic */ String $query;
    public int I$0;
    public List L$0;
    public List L$1;
    public byte label;
    public final /* synthetic */ MediaLibrarySessionCallback this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrarySessionCallback$onGetSearchResult$1(String str, MediaLibraryService.LibraryParams libraryParams, MediaLibrarySessionCallback mediaLibrarySessionCallback, Continuation continuation) {
        super(2, continuation);
        this.$query = str;
        this.$params = libraryParams;
        this.this$0 = mediaLibrarySessionCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrarySessionCallback$onGetSearchResult$1(this.$query, this.$params, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrarySessionCallback$onGetSearchResult$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|106|(1:(1:(12:6|108|7|35|(1:37)(1:38)|39|(6:41|(4:44|(3:115|46|118)(1:117)|116|42)|114|47|(4:50|(6:55|(3:58|(3:60|(3:67|(5:70|(3:75|(3:78|(1:1)(1:81)|76)|129)|74|82|68)|128)|83)(3:125|84|120)|56)|124|54|86|122)(3:54|86|122)|85|48)|119)(1:87)|88|(7:91|110|92|93|(2:95|131)(1:132)|96|89)|130|101|133)(2:11|12))(3:13|14|15))(2:18|(2:20|21)(2:22|(2:24|33)(1:25)))|26|(2:29|27)|112|31|(10:34|35|(0)(0)|39|(0)(0)|88|(1:89)|130|101|133)|33|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0281, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0282, code lost:
    
        r4 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cf A[Catch: Exception -> 0x0028, TryCatch #1 {Exception -> 0x0028, blocks: (B:7:0x001d, B:35:0x00c5, B:39:0x00cb, B:41:0x00cf, B:42:0x00da, B:44:0x00e0, B:46:0x00e8, B:47:0x00ec, B:48:0x0123, B:50:0x0129, B:52:0x0132, B:86:0x01d4, B:55:0x013e, B:56:0x0142, B:58:0x0148, B:60:0x015a, B:62:0x0166, B:64:0x016a, B:67:0x0171, B:68:0x0175, B:70:0x017b, B:72:0x0185, B:75:0x0190, B:76:0x0194, B:78:0x019a, B:88:0x01d9, B:89:0x01dd, B:91:0x01e3, B:93:0x01f4, B:95:0x0226, B:96:0x022d), top: B:108:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e3 A[Catch: Exception -> 0x0028, TRY_LEAVE, TryCatch #1 {Exception -> 0x0028, blocks: (B:7:0x001d, B:35:0x00c5, B:39:0x00cb, B:41:0x00cf, B:42:0x00da, B:44:0x00e0, B:46:0x00e8, B:47:0x00ec, B:48:0x0123, B:50:0x0129, B:52:0x0132, B:86:0x01d4, B:55:0x013e, B:56:0x0142, B:58:0x0148, B:60:0x015a, B:62:0x0166, B:64:0x016a, B:67:0x0171, B:68:0x0175, B:70:0x017b, B:72:0x0185, B:75:0x0190, B:76:0x0194, B:78:0x019a, B:88:0x01d9, B:89:0x01dd, B:91:0x01e3, B:93:0x01f4, B:95:0x0226, B:96:0x022d), top: B:108:0x001d }] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Iterable] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objFirst;
        List list;
        int i;
        List list2;
        Object objM1039searchMVsJJCw;
        List<Song> list3;
        SearchResult searchResult;
        ?? arrayList;
        Iterator it;
        List list4;
        List<ArtistEntity> list5;
        byte b = this.label;
        Object obj2 = null;
        MediaLibraryService.LibraryParams libraryParams = this.$params;
        EmptyList emptyList = EmptyList.INSTANCE;
        String str = this.$query;
        MediaLibrarySessionCallback mediaLibrarySessionCallback = this.this$0;
        boolean z = true;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (b == 0) {
                ResultKt.throwOnFailure(obj);
                if (str.length() == 0) {
                    return LibraryResult.ofItemList(emptyList, libraryParams);
                }
                ArrayList arrayList2 = new ArrayList();
                int iIntValue = ((Number) UtilsKt.get(UtilsKt.getDataStore(mediaLibrarySessionCallback.context), PreferenceKeysKt.AndroidAutoSearchLocalLimitKey, new Integer(75))).intValue();
                MusicDatabase musicDatabase = mediaLibrarySessionCallback.database;
                musicDatabase.getClass();
                Flow flowSearchSongsExtended = musicDatabase.$$delegate_0.searchSongsExtended(iIntValue, str);
                this.L$0 = arrayList2;
                this.I$0 = iIntValue;
                this.label = (byte) 1;
                objFirst = StateFlowKt.first(flowSearchSongsExtended, this);
                if (objFirst == coroutineSingletons) {
                    return coroutineSingletons;
                }
                list = arrayList2;
                i = iIntValue;
            } else {
                if (b != 1) {
                    if (b != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    list3 = this.L$1;
                    list2 = this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objM1039searchMVsJJCw = ((Result) obj).value;
                        if (objM1039searchMVsJJCw instanceof Result.Failure) {
                            obj2 = objM1039searchMVsJJCw;
                        }
                        searchResult = (SearchResult) obj2;
                        if (searchResult == null) {
                            List list6 = searchResult.items;
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj3 : list6) {
                                if (obj3 instanceof SongItem) {
                                    arrayList3.add(obj3);
                                }
                            }
                            DataStore dataStore = UtilsKt.getDataStore(mediaLibrarySessionCallback.context);
                            Preferences$Key preferences$Key = PreferenceKeysKt.HideExplicitKey;
                            Boolean bool = Boolean.FALSE;
                            List listFilterVideoSongs = HexFormatKt.filterVideoSongs(HexFormatKt.filterExplicit(arrayList3, ((Boolean) UtilsKt.get(dataStore, preferences$Key, bool)).booleanValue()), ((Boolean) UtilsKt.get(UtilsKt.getDataStore(mediaLibrarySessionCallback.context), PreferenceKeysKt.HideVideoSongsKey, bool)).booleanValue());
                            arrayList = new ArrayList();
                            Iterator it2 = listFilterVideoSongs.iterator();
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                SongItem songItem = (SongItem) next;
                                if (list3 == null || !list3.isEmpty()) {
                                    for (Song song : list3) {
                                        if (Intrinsics.areEqual(song.song.id, songItem.id)) {
                                            it = it2;
                                            list4 = list3;
                                            break;
                                        }
                                        if (StringsKt__StringsJVMKt.equals(song.song.title, songItem.title, z) && ((list5 = song.artists) == null || !list5.isEmpty())) {
                                            for (ArtistEntity artistEntity : list5) {
                                                List list7 = songItem.artists;
                                                if (list7 == null || !list7.isEmpty()) {
                                                    Iterator it3 = list7.iterator();
                                                    while (it3.hasNext()) {
                                                        it = it2;
                                                        list4 = list3;
                                                        if (StringsKt__StringsJVMKt.equals(((Artist) it3.next()).name, artistEntity.name, true)) {
                                                            break;
                                                        }
                                                        it2 = it;
                                                        list3 = list4;
                                                    }
                                                }
                                                it2 = it2;
                                                list3 = list3;
                                            }
                                        }
                                        it2 = it2;
                                        list3 = list3;
                                        z = true;
                                    }
                                    it = it2;
                                    list4 = list3;
                                    arrayList.add(next);
                                } else {
                                    it = it2;
                                    list4 = list3;
                                    arrayList.add(next);
                                }
                                it2 = it;
                                list3 = list4;
                                z = true;
                            }
                        } else {
                            arrayList = emptyList;
                        }
                        for (SongItem songItem2 : arrayList) {
                            try {
                                mediaLibrarySessionCallback.database.query(new YouTubeSongMenuKt$$ExternalSyntheticLambda51(songItem2, (byte) 1));
                            } catch (Exception unused) {
                            }
                            MediaItem.Builder builder = new MediaItem.Builder();
                            builder.mediaId = "search/" + str + "/" + songItem2.id;
                            MediaMetadata.Builder builder2 = new MediaMetadata.Builder();
                            builder2.title = songItem2.title;
                            Bundle bundle = new Bundle();
                            if (songItem2.explicit) {
                                bundle.putLong("android.media.IS_EXPLICIT", 1L);
                            }
                            builder2.extras = bundle;
                            builder2.subtitle = UtilsKt.joinToArtistString(songItem2.artists, UtilsKt.getArtistSeparator(mediaLibrarySessionCallback.context), new DatabaseDao_Impl$$ExternalSyntheticLambda7((byte) 26));
                            builder2.artist = UtilsKt.joinToArtistString(songItem2.artists, UtilsKt.getArtistSeparator(mediaLibrarySessionCallback.context), new DatabaseDao_Impl$$ExternalSyntheticLambda7((byte) 27));
                            builder2.artworkUri = Uri.parse(songItem2.thumbnail);
                            builder2.isPlayable = Boolean.TRUE;
                            builder2.isBrowsable = Boolean.FALSE;
                            builder2.mediaType = new Integer(1);
                            builder.mediaMetadata = new MediaMetadata(builder2);
                            list2.add(builder.build());
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        return LibraryResult.ofItemList(list2, libraryParams);
                    }
                    return LibraryResult.ofItemList(list2, libraryParams);
                }
                i = this.I$0;
                list = this.L$0;
                ResultKt.throwOnFailure(obj);
                objFirst = obj;
            }
            List list8 = (List) objFirst;
            Iterator it4 = list8.iterator();
            while (it4.hasNext()) {
                list.add(mediaLibrarySessionCallback.toMediaItem((Song) it4.next(), "search/" + str));
            }
            YouTube youTube = YouTube.INSTANCE;
            this.L$0 = list;
            this.L$1 = list8;
            this.I$0 = i;
            this.label = (byte) 2;
            objM1039searchMVsJJCw = YouTube.INSTANCE.m1039searchMVsJJCw(str, "EgWKAQIIAWoKEAkQBRAKEAMQBA%3D%3D", false, this);
            if (objM1039searchMVsJJCw != coroutineSingletons) {
                list2 = list;
                list3 = list8;
                if (objM1039searchMVsJJCw instanceof Result.Failure) {
                }
                searchResult = (SearchResult) obj2;
                if (searchResult == null) {
                }
                while (r0.hasNext()) {
                }
                return LibraryResult.ofItemList(list2, libraryParams);
            }
            return coroutineSingletons;
        } catch (Exception e2) {
            e2.printStackTrace();
            return LibraryResult.ofItemList(emptyList, libraryParams);
        }
    }
}
