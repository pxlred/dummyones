package com.metrolist.music.viewmodels;

import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.Artist;
import com.metrolist.innertube.models.ArtistItem;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.WatchEndpoint;
import com.metrolist.innertube.models.YTItem;
import com.metrolist.innertube.pages.HomePage;
import com.metrolist.music.db.entities.Album;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.ArtistEntity;
import com.metrolist.music.db.entities.LocalItem;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.db.entities.SpeedDialItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.text.StringsKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class HomeViewModel$speedDialItems$1 extends SuspendLambda implements Function5 {
    public /* synthetic */ List L$0;
    public /* synthetic */ List L$1;
    public /* synthetic */ List L$2;
    public /* synthetic */ HomePage L$3;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        HomeViewModel$speedDialItems$1 homeViewModel$speedDialItems$1 = new HomeViewModel$speedDialItems$1(5, (Continuation) obj5);
        homeViewModel$speedDialItems$1.L$0 = (List) obj;
        homeViewModel$speedDialItems$1.L$1 = (List) obj2;
        homeViewModel$speedDialItems$1.L$2 = (List) obj3;
        homeViewModel$speedDialItems$1.L$3 = (HomePage) obj4;
        return homeViewModel$speedDialItems$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e4  */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object artistItem;
        String str;
        Iterator it;
        List list;
        List list2;
        Object playlistItem;
        Object albumItem;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList;
        List list3;
        List list4;
        String str5;
        List list5 = this.L$0;
        List list6 = this.L$1;
        List list7 = this.L$2;
        HomePage homePage = this.L$3;
        ResultKt.throwOnFailure(obj);
        int i = 10;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        Iterator it2 = list5.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            ?? arrayList3 = EmptyList.INSTANCE;
            if (!zHasNext) {
                List list8 = list6;
                List list9 = list7;
                List<LocalItem> list10 = list8 == null ? arrayList3 : list8;
                ArrayList arrayList4 = new ArrayList();
                for (LocalItem localItem : list10) {
                    if (localItem != null) {
                        if (localItem instanceof Song) {
                            Song song = (Song) localItem;
                            SongEntity songEntity = song.song;
                            String str6 = songEntity.id;
                            String str7 = songEntity.title;
                            List<ArtistEntity> list11 = song.artists;
                            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list11, 10));
                            for (ArtistEntity artistEntity : list11) {
                                arrayList5.add(new Artist(artistEntity.name, artistEntity.id));
                            }
                            String str8 = songEntity.thumbnailUrl;
                            artistItem = new SongItem(str6, str7, arrayList5, null, null, null, null, null, str8 == null ? "" : str8, false, null, null, null, null, null, false, null, 130808);
                        } else if (localItem instanceof Album) {
                            Album album = (Album) localItem;
                            AlbumEntity albumEntity = album.album;
                            String str9 = albumEntity.id;
                            String str10 = albumEntity.playlistId;
                            String str11 = str10 == null ? "" : str10;
                            String str12 = albumEntity.title;
                            List<ArtistEntity> list12 = album.artists;
                            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list12, 10));
                            for (ArtistEntity artistEntity2 : list12) {
                                arrayList6.add(new Artist(artistEntity2.name, artistEntity2.id));
                            }
                            Integer num = albumEntity.year;
                            String str13 = albumEntity.thumbnailUrl;
                            artistItem = new AlbumItem(str9, str11, str12, (List) arrayList6, num, str13 == null ? "" : str13, false, 132);
                        } else if (localItem instanceof com.metrolist.music.db.entities.Artist) {
                            ArtistEntity artistEntity3 = ((com.metrolist.music.db.entities.Artist) localItem).artist;
                            artistItem = new ArtistItem(artistEntity3.id, artistEntity3.name, artistEntity3.thumbnailUrl, (String) null, (WatchEndpoint) null, (WatchEndpoint) null, (WatchEndpoint) null, 152);
                        } else {
                            artistItem = null;
                        }
                    }
                    if (artistItem != null) {
                        arrayList4.add(artistItem);
                    }
                }
                List<Song> list13 = list9 == null ? arrayList3 : list9;
                ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list13, 10));
                for (Song song2 : list13) {
                    SongEntity songEntity2 = song2.song;
                    String str14 = songEntity2.id;
                    String str15 = songEntity2.title;
                    List<ArtistEntity> list14 = song2.artists;
                    ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list14, 10));
                    for (ArtistEntity artistEntity4 : list14) {
                        arrayList8.add(new Artist(artistEntity4.name, artistEntity4.id));
                    }
                    String str16 = song2.song.thumbnailUrl;
                    arrayList7.add(new SongItem(str14, str15, arrayList8, null, null, null, null, null, str16 == null ? "" : str16, false, null, null, null, null, null, false, null, 130808));
                }
                List list15 = homePage != null ? homePage.sections : null;
                if (list15 != null) {
                    arrayList3 = list15;
                }
                ArrayList arrayList9 = new ArrayList();
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(((HomePage.Section) it3.next()).items, arrayList9);
                }
                ArrayList arrayListPlus = CollectionsKt.plus((Iterable) arrayList9, (Collection) CollectionsKt.plus((Iterable) arrayList7, (Collection) CollectionsKt.plus((Iterable) arrayList4, (Collection) arrayList2)));
                HashSet hashSet = new HashSet();
                ArrayList arrayList10 = new ArrayList();
                int size = arrayListPlus.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayListPlus.get(i2);
                    i2++;
                    if (hashSet.add(((YTItem) obj2).getId())) {
                        arrayList10.add(obj2);
                    }
                }
                return CollectionsKt.take(arrayList10, 27);
            }
            SpeedDialItem speedDialItem = (SpeedDialItem) it2.next();
            String str17 = speedDialItem.thumbnailUrl;
            String str18 = speedDialItem.subtitleIds;
            String str19 = speedDialItem.subtitle;
            str = speedDialItem.type;
            switch (str.hashCode()) {
                case -1632865838:
                    it = it2;
                    list = list6;
                    list2 = list7;
                    if (!str.equals("PLAYLIST")) {
                        break;
                    }
                    playlistItem = new PlaylistItem(speedDialItem.id, speedDialItem.title, str19 == null ? new Artist(str19, str18) : null, (String) null, speedDialItem.thumbnailUrl, (WatchEndpoint) null, (WatchEndpoint) null, (WatchEndpoint) null, false, (String) null, (String) null, 3840);
                    albumItem = playlistItem;
                    arrayList2.add(albumItem);
                    it2 = it;
                    list6 = list;
                    list7 = list2;
                    i = 10;
                case -1548369850:
                    it = it2;
                    list = list6;
                    list2 = list7;
                    if (!str.equals("LOCAL_PLAYLIST")) {
                        break;
                    }
                    playlistItem = new PlaylistItem(speedDialItem.id, speedDialItem.title, str19 == null ? new Artist(str19, str18) : null, (String) null, speedDialItem.thumbnailUrl, (WatchEndpoint) null, (WatchEndpoint) null, (WatchEndpoint) null, false, (String) null, (String) null, 3840);
                    albumItem = playlistItem;
                    arrayList2.add(albumItem);
                    it2 = it;
                    list6 = list;
                    list7 = list2;
                    i = 10;
                    break;
                case 2551061:
                    it = it2;
                    list = list6;
                    list2 = list7;
                    if (!str.equals("SONG")) {
                        break;
                    } else {
                        String str20 = speedDialItem.id;
                        String str21 = speedDialItem.title;
                        if (str19 != null) {
                            List listSplit$default = StringsKt.split$default(str19, new String[]{", "}, 0, 6);
                            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                            int i3 = 0;
                            for (Object obj3 : listSplit$default) {
                                int i4 = i3 + 1;
                                if (i3 < 0) {
                                    CollectionsKt__IterablesKt.throwIndexOverflow();
                                    throw null;
                                }
                                String str22 = (String) obj3;
                                if (str18 != null) {
                                    str3 = str20;
                                    str4 = (String) CollectionsKt.getOrNull(i3, StringsKt.split$default(str18, new String[]{", "}, 0, 6));
                                } else {
                                    str3 = str20;
                                    str4 = null;
                                }
                                arrayList3.add(new Artist(str22, str4));
                                i3 = i4;
                                str20 = str3;
                            }
                        }
                        String str23 = str20;
                        List list16 = arrayList3;
                        String str24 = speedDialItem.albumId;
                        playlistItem = new SongItem(str23, str21, list16, (str24 == null || (str2 = speedDialItem.albumName) == null) ? null : new com.metrolist.innertube.models.Album(str2, str24), null, null, null, null, str17 == null ? "" : str17, speedDialItem.explicit, null, null, null, null, null, false, null, 130288);
                        albumItem = playlistItem;
                        arrayList2.add(albumItem);
                        it2 = it;
                        list6 = list;
                        list7 = list2;
                        i = 10;
                    }
                    break;
                case 62359119:
                    if (!str.equals("ALBUM")) {
                        break;
                    } else {
                        String str25 = speedDialItem.id;
                        String str26 = speedDialItem.secondaryId;
                        String str27 = str26 == null ? "" : str26;
                        String str28 = speedDialItem.title;
                        if (str19 != null) {
                            List listSplit$default2 = StringsKt.split$default(str19, new String[]{", "}, 0, 6);
                            ArrayList arrayList11 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default2, i));
                            int i5 = 0;
                            for (Object obj4 : listSplit$default2) {
                                int i6 = i5 + 1;
                                if (i5 < 0) {
                                    CollectionsKt__IterablesKt.throwIndexOverflow();
                                    throw null;
                                }
                                String str29 = (String) obj4;
                                Iterator it4 = it2;
                                if (str18 != null) {
                                    list3 = list6;
                                    list4 = list7;
                                    str5 = (String) CollectionsKt.getOrNull(i5, StringsKt.split$default(str18, new String[]{", "}, 0, 6));
                                } else {
                                    list3 = list6;
                                    list4 = list7;
                                    str5 = null;
                                }
                                arrayList11.add(new Artist(str29, str5));
                                i5 = i6;
                                it2 = it4;
                                list6 = list3;
                                list7 = list4;
                            }
                            arrayList = arrayList11;
                        } else {
                            arrayList = null;
                        }
                        it = it2;
                        list = list6;
                        list2 = list7;
                        albumItem = new AlbumItem(str25, str27, str28, arrayList, (Integer) null, str17 == null ? "" : str17, speedDialItem.explicit, 36);
                        arrayList2.add(albumItem);
                        it2 = it;
                        list6 = list;
                        list7 = list2;
                        i = 10;
                    }
                case 1939198791:
                    if (!str.equals("ARTIST")) {
                        break;
                    } else {
                        albumItem = new ArtistItem(speedDialItem.id, speedDialItem.title, speedDialItem.thumbnailUrl, (String) null, (WatchEndpoint) null, (WatchEndpoint) null, (WatchEndpoint) null, 152);
                        it = it2;
                        list = list6;
                        list2 = list7;
                        arrayList2.add(albumItem);
                        it2 = it;
                        list6 = list;
                        list7 = list2;
                        i = 10;
                    }
            }
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Unknown type: ".concat(str));
        return null;
    }
}
