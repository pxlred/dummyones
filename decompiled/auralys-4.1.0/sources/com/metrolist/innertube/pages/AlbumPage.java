package com.metrolist.innertube.pages;

import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.metrolist.innertube.models.Album;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.Artist;
import com.metrolist.innertube.models.Badges;
import com.metrolist.innertube.models.BrowseEndpoint;
import com.metrolist.innertube.models.Icon;
import com.metrolist.innertube.models.Menu;
import com.metrolist.innertube.models.MusicResponsiveListItemRenderer;
import com.metrolist.innertube.models.NavigationEndpoint;
import com.metrolist.innertube.models.Run;
import com.metrolist.innertube.models.Runs;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.ThumbnailRenderer;
import com.metrolist.innertube.models.WatchEndpoint;
import com.metrolist.innertube.pages.PageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class AlbumPage {
    public final AlbumItem album;
    public final List otherVersions;
    public final List songs;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public abstract class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00a9  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x00c6 A[PHI: r6
          0x00c6: PHI (r6v32 java.lang.String) = (r6v8 java.lang.String), (r6v11 java.lang.String), (r6v15 java.lang.String), (r6v41 java.lang.String) binds: [B:70:0x00d4, B:85:0x00f2, B:102:0x011c, B:61:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.collections.EmptyList] */
        /* JADX WARN: Type inference failed for: r9v1 */
        /* JADX WARN: Type inference failed for: r9v2 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static SongItem getSong(MusicResponsiveListItemRenderer musicResponsiveListItemRenderer, AlbumItem albumItem) {
            ArrayList arrayList;
            MusicResponsiveListItemRenderer.FlexColumn.MusicResponsiveListItemFlexColumnRenderer musicResponsiveListItemFlexColumnRenderer;
            Runs runs;
            List list;
            Run run;
            NavigationEndpoint navigationEndpoint;
            WatchEndpoint watchEndpoint;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer musicItemThumbnailOverlayRenderer;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content content;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content.MusicPlayButtonRenderer musicPlayButtonRenderer;
            NavigationEndpoint navigationEndpoint2;
            WatchEndpoint watchEndpoint2;
            WatchEndpoint watchEndpoint3;
            String str;
            Album album;
            MusicResponsiveListItemRenderer.FlexColumn.MusicResponsiveListItemFlexColumnRenderer musicResponsiveListItemFlexColumnRenderer2;
            Runs runs2;
            List list2;
            Run run2;
            BrowseEndpoint browseEndpoint;
            MusicResponsiveListItemRenderer.FlexColumn flexColumn;
            MusicResponsiveListItemRenderer.FlexColumn.MusicResponsiveListItemFlexColumnRenderer musicResponsiveListItemFlexColumnRenderer3;
            Runs runs3;
            List list3;
            Run run3;
            String str2;
            Integer numM1883parseTime;
            String thumbnailUrl;
            Icon icon;
            String str3;
            List list4;
            String str4;
            MusicResponsiveListItemRenderer.FlexColumn.MusicResponsiveListItemFlexColumnRenderer musicResponsiveListItemFlexColumnRenderer4;
            Runs runs4;
            Menu.MenuRenderer menuRenderer;
            musicResponsiveListItemRenderer.getClass();
            List list5 = musicResponsiveListItemRenderer.flexColumns;
            Set set = PageHelper.LIBRARY_ADD_ICONS;
            Menu menu = musicResponsiveListItemRenderer.menu;
            Badges badges = null;
            PageHelper.LibraryFeedbackTokens libraryFeedbackTokensExtractLibraryTokensFromMenuItems = PageHelper.extractLibraryTokensFromMenuItems((menu == null || (menuRenderer = menu.menuRenderer) == null) ? null : menuRenderer.items);
            MusicResponsiveListItemRenderer.FlexColumn flexColumn2 = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.getOrNull(1, list5);
            List list6 = (flexColumn2 == null || (musicResponsiveListItemFlexColumnRenderer4 = flexColumn2.musicResponsiveListItemFlexColumnRenderer) == null || (runs4 = musicResponsiveListItemFlexColumnRenderer4.text) == null) ? null : runs4.runs;
            ArrayList arrayListExtractArtists = PageHelper.extractArtists(list6);
            boolean zIsEmpty = arrayListExtractArtists.isEmpty();
            ?? r9 = EmptyList.INSTANCE;
            if (zIsEmpty) {
                if ((albumItem == null || (str4 = albumItem.playlistId) == null || !StringsKt__StringsJVMKt.startsWith(str4, "OLAK", false)) && (albumItem == null || (str3 = albumItem.browseId) == null || !StringsKt__StringsJVMKt.startsWith(str3, "FEmusic_library_privately_owned_release_detail", false))) {
                    arrayListExtractArtists = r9;
                } else {
                    if (list6 == null || (list4 = (List) CollectionsKt.firstOrNull((List) CharsKt.splitBySeparator(list6))) == null) {
                        arrayListExtractArtists = null;
                    } else {
                        ArrayList arrayListOddElements = CharsKt.oddElements(list4);
                        arrayListExtractArtists = new ArrayList();
                        int size = arrayListOddElements.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayListOddElements.get(i);
                            i++;
                            Run run4 = (Run) obj;
                            String string = StringsKt.trim(run4.text).toString();
                            if (string.length() <= 0 || run4.navigationEndpoint != null) {
                                string = null;
                            }
                            Artist artist = string != null ? new Artist(string, null) : null;
                            if (artist != null) {
                                arrayListExtractArtists.add(artist);
                            }
                        }
                    }
                    if (arrayListExtractArtists == null) {
                    }
                }
            }
            if (arrayListExtractArtists.isEmpty()) {
                List list7 = albumItem != null ? albumItem.artists : null;
                if (list7 != null) {
                    r9 = list7;
                }
                arrayList = r9;
            } else {
                arrayList = arrayListExtractArtists;
            }
            MusicResponsiveListItemRenderer.PlaylistItemData playlistItemData = musicResponsiveListItemRenderer.playlistItemData;
            if (playlistItemData == null || (str = playlistItemData.videoId) == null) {
                NavigationEndpoint navigationEndpoint3 = musicResponsiveListItemRenderer.navigationEndpoint;
                String str5 = (navigationEndpoint3 == null || (watchEndpoint3 = navigationEndpoint3.watchEndpoint) == null) ? null : watchEndpoint3.videoId;
                if (str5 != null) {
                    String str6 = str5;
                    Run run5 = (Run) CollectionsKt.firstOrNull((List) PageHelper.extractRuns("MUSIC_VIDEO", list5));
                    if (run5 != null && (str = run5.text) != null) {
                        if (albumItem != null) {
                            album = new Album(albumItem.title, albumItem.browseId);
                        } else {
                            MusicResponsiveListItemRenderer.FlexColumn flexColumn3 = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.getOrNull(2, list5);
                            if (flexColumn3 == null || (musicResponsiveListItemFlexColumnRenderer2 = flexColumn3.musicResponsiveListItemFlexColumnRenderer) == null || (runs2 = musicResponsiveListItemFlexColumnRenderer2.text) == null || (list2 = runs2.runs) == null || (run2 = (Run) CollectionsKt.firstOrNull(list2)) == null) {
                                album = null;
                            } else {
                                String str7 = run2.text;
                                NavigationEndpoint navigationEndpoint4 = run2.navigationEndpoint;
                                String str8 = (navigationEndpoint4 == null || (browseEndpoint = navigationEndpoint4.browseEndpoint) == null) ? null : browseEndpoint.browseId;
                                str8.getClass();
                                album = new Album(str7, str8);
                            }
                            album.getClass();
                        }
                        Album album2 = album;
                        List list8 = musicResponsiveListItemRenderer.fixedColumns;
                        if (list8 != null && (flexColumn = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.firstOrNull(list8)) != null && (musicResponsiveListItemFlexColumnRenderer3 = flexColumn.musicResponsiveListItemFlexColumnRenderer) != null && (runs3 = musicResponsiveListItemFlexColumnRenderer3.text) != null && (list3 = runs3.runs) != null && (run3 = (Run) CollectionsKt.firstOrNull(list3)) != null && (str2 = run3.text) != null && (numM1883parseTime = StringsKt__IndentKt.m1883parseTime(str2)) != null) {
                            String musicVideoType = musicResponsiveListItemRenderer.getMusicVideoType();
                            ThumbnailRenderer thumbnailRenderer = musicResponsiveListItemRenderer.thumbnail;
                            if (thumbnailRenderer == null || (thumbnailUrl = thumbnailRenderer.getThumbnailUrl()) == null) {
                                thumbnailUrl = albumItem != null ? albumItem.thumbnail : null;
                                thumbnailUrl.getClass();
                            }
                            String str9 = thumbnailUrl;
                            List list9 = musicResponsiveListItemRenderer.badges;
                            if (list9 != null) {
                                Iterator it = list9.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    ?? next = it.next();
                                    Badges.MusicInlineBadgeRenderer musicInlineBadgeRenderer = ((Badges) next).musicInlineBadgeRenderer;
                                    if (Intrinsics.areEqual((musicInlineBadgeRenderer == null || (icon = musicInlineBadgeRenderer.icon) == null) ? null : icon.iconType, "MUSIC_EXPLICIT_BADGE")) {
                                        badges = next;
                                        break;
                                    }
                                }
                                badges = badges;
                            }
                            return new SongItem(str6, str, arrayList, album2, numM1883parseTime, musicVideoType, null, null, str9, badges != null, null, null, libraryFeedbackTokensExtractLibraryTokensFromMenuItems.addToken, libraryFeedbackTokensExtractLibraryTokensFromMenuItems.removeToken, null, false, null, 117952);
                        }
                    }
                } else {
                    MusicResponsiveListItemRenderer.Overlay overlay = musicResponsiveListItemRenderer.overlay;
                    str5 = (overlay == null || (musicItemThumbnailOverlayRenderer = overlay.musicItemThumbnailOverlayRenderer) == null || (content = musicItemThumbnailOverlayRenderer.content) == null || (musicPlayButtonRenderer = content.musicPlayButtonRenderer) == null || (navigationEndpoint2 = musicPlayButtonRenderer.playNavigationEndpoint) == null || (watchEndpoint2 = navigationEndpoint2.watchEndpoint) == null) ? null : watchEndpoint2.videoId;
                    if (str5 == null) {
                        MusicResponsiveListItemRenderer.FlexColumn flexColumn4 = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.firstOrNull(list5);
                        str5 = (flexColumn4 == null || (musicResponsiveListItemFlexColumnRenderer = flexColumn4.musicResponsiveListItemFlexColumnRenderer) == null || (runs = musicResponsiveListItemFlexColumnRenderer.text) == null || (list = runs.runs) == null || (run = (Run) CollectionsKt.firstOrNull(list)) == null || (navigationEndpoint = run.navigationEndpoint) == null || (watchEndpoint = navigationEndpoint.watchEndpoint) == null) ? null : watchEndpoint.videoId;
                        if (str5 != null) {
                        }
                    }
                }
            }
            return null;
        }
    }

    public AlbumPage(AlbumItem albumItem, List list, List list2) {
        albumItem.getClass();
        this.album = albumItem;
        this.songs = list;
        this.otherVersions = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumPage)) {
            return false;
        }
        AlbumPage albumPage = (AlbumPage) obj;
        return Intrinsics.areEqual(this.album, albumPage.album) && this.songs.equals(albumPage.songs) && this.otherVersions.equals(albumPage.otherVersions);
    }

    public final int hashCode() {
        return this.otherVersions.hashCode() + Fragment$5$$ExternalSyntheticOutline0.m(this.album.hashCode() * 31, 31, this.songs);
    }

    public final String toString() {
        return "AlbumPage(album=" + this.album + ", songs=" + this.songs + ", otherVersions=" + this.otherVersions + ")";
    }
}
