package com.metrolist.lrclib;

import androidx.compose.ui.semantics.SemanticsSortKt$special$$inlined$thenBy$1;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.Artist;
import com.metrolist.innertubex.extraction.ContentHints;
import com.metrolist.innertubex.extraction.strategy.ClientSelectionRequest;
import com.metrolist.lrclib.models.Track;
import com.metrolist.music.db.DatabaseDao$songs$lambda$0$$inlined$compareBy$1;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.PlaylistSong;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class LrcLib$getAllLyrics$$inlined$sortedByDescending$1 implements Comparator {
    public final /* synthetic */ Object $cleanedArtist$inlined;
    public final /* synthetic */ Object $cleanedTitle$inlined;
    public final /* synthetic */ byte $r8$classId;

    public LrcLib$getAllLyrics$$inlined$sortedByDescending$1(SemanticsSortKt$special$$inlined$thenBy$1 semanticsSortKt$special$$inlined$thenBy$1, ClientSelectionRequest clientSelectionRequest, boolean z) {
        this.$r8$classId = (byte) 1;
        this.$cleanedTitle$inlined = semanticsSortKt$special$$inlined$thenBy$1;
        this.$cleanedArtist$inlined = clientSelectionRequest;
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[LOOP:1: B:14:0x003a->B:135:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x015a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[LOOP:4: B:56:0x00e7->B:149:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0129  */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        Integer num;
        Object next;
        Integer num2;
        Object next2;
        Object next3;
        Object next4;
        byte b = this.$r8$classId;
        Integer num3 = null;
        int i = 0;
        Object obj3 = this.$cleanedTitle$inlined;
        Object obj4 = this.$cleanedArtist$inlined;
        switch (b) {
            case 0:
                String str = (String) obj4;
                String str2 = (String) obj3;
                Track track = (Track) obj2;
                double d = track.syncedLyrics != null ? 1.0d : 0.0d;
                LrcLib lrcLib = LrcLib.INSTANCE;
                Track track2 = (Track) obj;
                return Double.valueOf(((LrcLib.calculateStringSimilarity(str, track.artistName) + LrcLib.calculateStringSimilarity(str2, track.trackName)) / 2.0d) + d).compareTo(Double.valueOf(((LrcLib.calculateStringSimilarity(str, track2.artistName) + LrcLib.calculateStringSimilarity(str2, track2.trackName)) / 2.0d) + (track2.syncedLyrics == null ? 0.0d : 1.0d)));
            case 1:
                Integer num4 = 0;
                ClientSelectionRequest clientSelectionRequest = (ClientSelectionRequest) obj4;
                ContentHints contentHints = clientSelectionRequest.hints;
                boolean z = clientSelectionRequest.authenticated;
                int iCompare = ((SemanticsSortKt$special$$inlined$thenBy$1) obj3).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                if (z) {
                    contentHints.getClass();
                }
                if (z) {
                    contentHints.getClass();
                }
                return num4.compareTo(num4);
            case 2:
                int iCompare2 = ((DatabaseDao$songs$lambda$0$$inlined$compareBy$1) obj3).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                Collator collator = (Collator) obj4;
                AlbumEntity albumEntity = ((PlaylistSong) obj).song.album;
                String str3 = albumEntity != null ? albumEntity.title : null;
                if (str3 == null) {
                    str3 = "";
                }
                AlbumEntity albumEntity2 = ((PlaylistSong) obj2).song.album;
                String str4 = albumEntity2 != null ? albumEntity2.title : null;
                return collator.compare(str3, str4 != null ? str4 : "");
            default:
                Map map = (Map) obj4;
                Map map2 = (Map) obj3;
                List list = ((AlbumItem) obj).artists;
                List list2 = EmptyList.INSTANCE;
                if (list == null) {
                    list = list2;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str5 = ((Artist) it.next()).id;
                    if (str5 != null) {
                        arrayList.add(str5);
                    }
                }
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj5 = arrayList.get(i2);
                        i2++;
                        String str6 = (String) obj5;
                        if (map2.values().contains(str6)) {
                            Iterator it2 = map2.entrySet().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next4 = it2.next();
                                    if (Intrinsics.areEqual(((Map.Entry) next4).getValue(), str6)) {
                                    }
                                } else {
                                    next4 = null;
                                }
                            }
                            Map.Entry entry = (Map.Entry) next4;
                            num = entry != null ? (Integer) entry.getKey() : null;
                            if (num == null) {
                            }
                        } else {
                            Iterator it3 = map.entrySet().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next3 = it3.next();
                                    if (Intrinsics.areEqual(((Map.Entry) next3).getValue(), str6)) {
                                    }
                                } else {
                                    next3 = null;
                                }
                            }
                            Map.Entry entry2 = (Map.Entry) next3;
                            if (entry2 != null) {
                                num = (Integer) entry2.getKey();
                            }
                            if (num == null) {
                            }
                        }
                    } else {
                        num = null;
                    }
                }
                Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
                List list3 = ((AlbumItem) obj2).artists;
                if (list3 != null) {
                    list2 = list3;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    String str7 = ((Artist) it4.next()).id;
                    if (str7 != null) {
                        arrayList2.add(str7);
                    }
                }
                int size2 = arrayList2.size();
                while (true) {
                    if (i < size2) {
                        Object obj6 = arrayList2.get(i);
                        i++;
                        String str8 = (String) obj6;
                        if (map2.values().contains(str8)) {
                            Iterator it5 = map2.entrySet().iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    next2 = it5.next();
                                    if (Intrinsics.areEqual(((Map.Entry) next2).getValue(), str8)) {
                                    }
                                } else {
                                    next2 = null;
                                }
                            }
                            Map.Entry entry3 = (Map.Entry) next2;
                            num2 = entry3 != null ? (Integer) entry3.getKey() : null;
                            if (num2 == null) {
                                num3 = num2;
                            }
                        } else {
                            Iterator it6 = map.entrySet().iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    next = it6.next();
                                    if (Intrinsics.areEqual(((Map.Entry) next).getValue(), str8)) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            Map.Entry entry4 = (Map.Entry) next;
                            if (entry4 != null) {
                                num2 = (Integer) entry4.getKey();
                            }
                            if (num2 == null) {
                            }
                        }
                    }
                }
                return numValueOf.compareTo(Integer.valueOf(num3 != null ? num3.intValue() : Integer.MAX_VALUE));
        }
    }

    public /* synthetic */ LrcLib$getAllLyrics$$inlined$sortedByDescending$1(Object obj, Object obj2, byte b) {
        this.$r8$classId = b;
        this.$cleanedTitle$inlined = obj;
        this.$cleanedArtist$inlined = obj2;
    }
}
