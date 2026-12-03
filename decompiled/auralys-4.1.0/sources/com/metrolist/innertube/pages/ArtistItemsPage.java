package com.metrolist.innertube.pages;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.metrolist.innertube.models.Album;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.Artist;
import com.metrolist.innertube.models.Badges;
import com.metrolist.innertube.models.BrowseEndpoint;
import com.metrolist.innertube.models.Icon;
import com.metrolist.innertube.models.Menu;
import com.metrolist.innertube.models.MusicResponsiveListItemRenderer;
import com.metrolist.innertube.models.MusicTwoRowItemRenderer;
import com.metrolist.innertube.models.NavigationEndpoint;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.Run;
import com.metrolist.innertube.models.Runs;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.ThumbnailRenderer;
import com.metrolist.innertube.models.WatchEndpoint;
import com.metrolist.innertube.models.YTItem;
import com.metrolist.innertube.pages.PageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class ArtistItemsPage {
    public final String continuation;
    public final List items;
    public final String title;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public abstract class Companion {
        /* JADX WARN: Removed duplicated region for block: B:42:0x0078 A[PHI: r6
          0x0078: PHI (r6v26 java.lang.String) = (r6v3 java.lang.String), (r6v5 java.lang.String), (r6v9 java.lang.String), (r6v35 java.lang.String) binds: [B:49:0x0086, B:63:0x00a2, B:80:0x00cc, B:40:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static SongItem fromMusicResponsiveListItemRenderer(MusicResponsiveListItemRenderer musicResponsiveListItemRenderer) {
            Album album;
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
            MusicResponsiveListItemRenderer.FlexColumn.MusicResponsiveListItemFlexColumnRenderer musicResponsiveListItemFlexColumnRenderer2;
            Runs runs2;
            List list2;
            Run run2;
            String str;
            String thumbnailUrl;
            Badges badges;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer musicItemThumbnailOverlayRenderer2;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content content2;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content.MusicPlayButtonRenderer musicPlayButtonRenderer2;
            NavigationEndpoint navigationEndpoint3;
            Object next;
            Icon icon;
            MusicResponsiveListItemRenderer.FlexColumn flexColumn;
            MusicResponsiveListItemRenderer.FlexColumn.MusicResponsiveListItemFlexColumnRenderer musicResponsiveListItemFlexColumnRenderer3;
            Runs runs3;
            List list3;
            Run run3;
            String str2;
            Menu.MenuRenderer menuRenderer;
            MusicResponsiveListItemRenderer.FlexColumn.MusicResponsiveListItemFlexColumnRenderer musicResponsiveListItemFlexColumnRenderer4;
            Runs runs4;
            List list4;
            Run run4;
            BrowseEndpoint browseEndpoint;
            MusicResponsiveListItemRenderer.FlexColumn.MusicResponsiveListItemFlexColumnRenderer musicResponsiveListItemFlexColumnRenderer5;
            Runs runs5;
            musicResponsiveListItemRenderer.getClass();
            MusicResponsiveListItemRenderer.Overlay overlay = musicResponsiveListItemRenderer.overlay;
            Set set = PageHelper.LIBRARY_ADD_ICONS;
            List list5 = musicResponsiveListItemRenderer.flexColumns;
            MusicResponsiveListItemRenderer.FlexColumn flexColumn2 = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.getOrNull(1, list5);
            WatchEndpoint watchEndpoint4 = null;
            ArrayList arrayListExtractArtists = PageHelper.extractArtists((flexColumn2 == null || (musicResponsiveListItemFlexColumnRenderer5 = flexColumn2.musicResponsiveListItemFlexColumnRenderer) == null || (runs5 = musicResponsiveListItemFlexColumnRenderer5.text) == null) ? null : runs5.runs);
            MusicResponsiveListItemRenderer.FlexColumn flexColumn3 = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.lastOrNull(list5);
            if (flexColumn3 == null || (musicResponsiveListItemFlexColumnRenderer4 = flexColumn3.musicResponsiveListItemFlexColumnRenderer) == null || (runs4 = musicResponsiveListItemFlexColumnRenderer4.text) == null || (list4 = runs4.runs) == null || (run4 = (Run) CollectionsKt.firstOrNull(list4)) == null) {
                album = null;
            } else {
                NavigationEndpoint navigationEndpoint4 = run4.navigationEndpoint;
                album = ((navigationEndpoint4 == null || (browseEndpoint = navigationEndpoint4.browseEndpoint) == null) ? null : browseEndpoint.browseId) != null ? new Album(run4.text, navigationEndpoint4.browseEndpoint.browseId) : null;
            }
            Menu menu = musicResponsiveListItemRenderer.menu;
            PageHelper.LibraryFeedbackTokens libraryFeedbackTokensExtractLibraryTokensFromMenuItems = PageHelper.extractLibraryTokensFromMenuItems((menu == null || (menuRenderer = menu.menuRenderer) == null) ? null : menuRenderer.items);
            MusicResponsiveListItemRenderer.PlaylistItemData playlistItemData = musicResponsiveListItemRenderer.playlistItemData;
            if (playlistItemData == null || (str = playlistItemData.videoId) == null) {
                NavigationEndpoint navigationEndpoint5 = musicResponsiveListItemRenderer.navigationEndpoint;
                String str3 = (navigationEndpoint5 == null || (watchEndpoint3 = navigationEndpoint5.watchEndpoint) == null) ? null : watchEndpoint3.videoId;
                if (str3 != null) {
                    String str4 = str3;
                    MusicResponsiveListItemRenderer.FlexColumn flexColumn4 = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.firstOrNull(list5);
                    if (flexColumn4 != null && (musicResponsiveListItemFlexColumnRenderer2 = flexColumn4.musicResponsiveListItemFlexColumnRenderer) != null && (runs2 = musicResponsiveListItemFlexColumnRenderer2.text) != null && (list2 = runs2.runs) != null && (run2 = (Run) CollectionsKt.firstOrNull(list2)) != null && (str = run2.text) != null) {
                        List list6 = musicResponsiveListItemRenderer.fixedColumns;
                        Integer numM1883parseTime = (list6 == null || (flexColumn = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.firstOrNull(list6)) == null || (musicResponsiveListItemFlexColumnRenderer3 = flexColumn.musicResponsiveListItemFlexColumnRenderer) == null || (runs3 = musicResponsiveListItemFlexColumnRenderer3.text) == null || (list3 = runs3.runs) == null || (run3 = (Run) CollectionsKt.firstOrNull(list3)) == null || (str2 = run3.text) == null) ? null : StringsKt__IndentKt.m1883parseTime(str2);
                        String musicVideoType = musicResponsiveListItemRenderer.getMusicVideoType();
                        ThumbnailRenderer thumbnailRenderer = musicResponsiveListItemRenderer.thumbnail;
                        if (thumbnailRenderer != null && (thumbnailUrl = thumbnailRenderer.getThumbnailUrl()) != null) {
                            List list7 = musicResponsiveListItemRenderer.badges;
                            if (list7 != null) {
                                Iterator it = list7.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                    Badges.MusicInlineBadgeRenderer musicInlineBadgeRenderer = ((Badges) next).musicInlineBadgeRenderer;
                                    if (Intrinsics.areEqual((musicInlineBadgeRenderer == null || (icon = musicInlineBadgeRenderer.icon) == null) ? null : icon.iconType, "MUSIC_EXPLICIT_BADGE")) {
                                        break;
                                    }
                                }
                                badges = (Badges) next;
                            } else {
                                badges = null;
                            }
                            boolean z = badges != null;
                            if (overlay != null && (musicItemThumbnailOverlayRenderer2 = overlay.musicItemThumbnailOverlayRenderer) != null && (content2 = musicItemThumbnailOverlayRenderer2.content) != null && (musicPlayButtonRenderer2 = content2.musicPlayButtonRenderer) != null && (navigationEndpoint3 = musicPlayButtonRenderer2.playNavigationEndpoint) != null) {
                                watchEndpoint4 = navigationEndpoint3.watchEndpoint;
                            }
                            return new SongItem(str4, str, arrayListExtractArtists, album, numM1883parseTime, musicVideoType, null, null, thumbnailUrl, z, watchEndpoint4, null, libraryFeedbackTokensExtractLibraryTokensFromMenuItems.addToken, libraryFeedbackTokensExtractLibraryTokensFromMenuItems.removeToken, null, musicResponsiveListItemRenderer.isEpisode(), null, 84160);
                        }
                    }
                } else {
                    str3 = (overlay == null || (musicItemThumbnailOverlayRenderer = overlay.musicItemThumbnailOverlayRenderer) == null || (content = musicItemThumbnailOverlayRenderer.content) == null || (musicPlayButtonRenderer = content.musicPlayButtonRenderer) == null || (navigationEndpoint2 = musicPlayButtonRenderer.playNavigationEndpoint) == null || (watchEndpoint2 = navigationEndpoint2.watchEndpoint) == null) ? null : watchEndpoint2.videoId;
                    if (str3 == null) {
                        MusicResponsiveListItemRenderer.FlexColumn flexColumn5 = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.firstOrNull(list5);
                        str3 = (flexColumn5 == null || (musicResponsiveListItemFlexColumnRenderer = flexColumn5.musicResponsiveListItemFlexColumnRenderer) == null || (runs = musicResponsiveListItemFlexColumnRenderer.text) == null || (list = runs.runs) == null || (run = (Run) CollectionsKt.firstOrNull(list)) == null || (navigationEndpoint = run.navigationEndpoint) == null || (watchEndpoint = navigationEndpoint.watchEndpoint) == null) ? null : watchEndpoint.videoId;
                        if (str3 != null) {
                        }
                    }
                }
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:121:0x017f  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x0190  */
        /* JADX WARN: Removed duplicated region for block: B:149:0x01c3  */
        /* JADX WARN: Removed duplicated region for block: B:170:0x01fc  */
        /* JADX WARN: Removed duplicated region for block: B:194:0x01df A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:198:0x0218 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static YTItem fromMusicTwoRowItemRenderer(MusicTwoRowItemRenderer musicTwoRowItemRenderer) {
            BrowseEndpoint browseEndpoint;
            String str;
            Run run;
            String str2;
            Artist artist;
            String str3;
            String thumbnailUrl;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer musicItemThumbnailOverlayRenderer;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content content;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content.MusicPlayButtonRenderer musicPlayButtonRenderer;
            NavigationEndpoint navigationEndpoint;
            WatchEndpoint watchEndpoint;
            Menu.MenuRenderer menuRenderer;
            List list;
            Iterator it;
            Object next;
            Menu.MenuRenderer.Item item;
            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer;
            NavigationEndpoint navigationEndpoint2;
            WatchEndpoint watchEndpoint2;
            Iterator it2;
            Object next2;
            Menu.MenuRenderer.Item item2;
            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer2;
            NavigationEndpoint navigationEndpoint3;
            WatchEndpoint watchEndpoint3;
            Icon icon;
            Icon icon2;
            List list2;
            Run run2;
            List list3;
            Run run3;
            Run run4;
            String str4;
            WatchEndpoint watchEndpoint4;
            String str5;
            String str6;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer musicItemThumbnailOverlayRenderer2;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content content2;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content.MusicPlayButtonRenderer musicPlayButtonRenderer2;
            NavigationEndpoint navigationEndpoint4;
            String str7;
            List list4;
            Run run5;
            String str8;
            Icon icon3;
            List list5;
            Run run6;
            String str9;
            musicTwoRowItemRenderer.getClass();
            Menu menu = musicTwoRowItemRenderer.menu;
            MusicResponsiveListItemRenderer.Overlay overlay = musicTwoRowItemRenderer.thumbnailOverlay;
            ThumbnailRenderer thumbnailRenderer = musicTwoRowItemRenderer.thumbnailRenderer;
            Runs runs = musicTwoRowItemRenderer.title;
            Runs runs2 = musicTwoRowItemRenderer.subtitle;
            NavigationEndpoint navigationEndpoint5 = musicTwoRowItemRenderer.navigationEndpoint;
            Object obj = null;
            if (musicTwoRowItemRenderer.isAlbum()) {
                BrowseEndpoint browseEndpoint2 = navigationEndpoint5.browseEndpoint;
                if (browseEndpoint2 != null && (str6 = browseEndpoint2.browseId) != null && overlay != null && (musicItemThumbnailOverlayRenderer2 = overlay.musicItemThumbnailOverlayRenderer) != null && (content2 = musicItemThumbnailOverlayRenderer2.content) != null && (musicPlayButtonRenderer2 = content2.musicPlayButtonRenderer) != null && (navigationEndpoint4 = musicPlayButtonRenderer2.playNavigationEndpoint) != null) {
                    WatchEndpoint watchEndpoint5 = navigationEndpoint4.watchEndpoint;
                    if (watchEndpoint5 == null) {
                        watchEndpoint5 = navigationEndpoint4.watchPlaylistEndpoint;
                    }
                    if (watchEndpoint5 != null && (str7 = watchEndpoint5.playlistId) != null && (list4 = runs.runs) != null && (run5 = (Run) CollectionsKt.firstOrNull(list4)) != null && (str8 = run5.text) != null) {
                        Integer intOrNull = (runs2 == null || (list5 = runs2.runs) == null || (run6 = (Run) CollectionsKt.lastOrNull(list5)) == null || (str9 = run6.text) == null) ? null : StringsKt__StringsJVMKt.toIntOrNull(10, str9);
                        String thumbnailUrl2 = thumbnailRenderer.getThumbnailUrl();
                        if (thumbnailUrl2 != null) {
                            List list6 = musicTwoRowItemRenderer.subtitleBadges;
                            if (list6 != null) {
                                Iterator it3 = list6.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it3.next();
                                    Badges.MusicInlineBadgeRenderer musicInlineBadgeRenderer = ((Badges) next3).musicInlineBadgeRenderer;
                                    if (Intrinsics.areEqual((musicInlineBadgeRenderer == null || (icon3 = musicInlineBadgeRenderer.icon) == null) ? null : icon3.iconType, "MUSIC_EXPLICIT_BADGE")) {
                                        obj = next3;
                                        break;
                                    }
                                }
                                obj = (Badges) obj;
                            }
                            return new AlbumItem(str6, str7, str8, (List) null, intOrNull, thumbnailUrl2, obj != null, 4);
                        }
                    }
                }
            } else if (musicTwoRowItemRenderer.isSong()) {
                List list7 = runs.runs;
                if (list7 != null && (run4 = (Run) CollectionsKt.firstOrNull(list7)) != null && (str4 = run4.text) != null && (watchEndpoint4 = navigationEndpoint5.watchEndpoint) != null && (str5 = watchEndpoint4.videoId) != null) {
                    Set set = PageHelper.LIBRARY_ADD_ICONS;
                    ArrayList arrayListExtractArtists = PageHelper.extractArtists(runs2 != null ? runs2.runs : null);
                    String musicVideoType = musicTwoRowItemRenderer.getMusicVideoType();
                    String thumbnailUrl3 = thumbnailRenderer.getThumbnailUrl();
                    if (thumbnailUrl3 != null) {
                        return new SongItem(str5, str4, arrayListExtractArtists, null, null, musicVideoType, null, null, thumbnailUrl3, false, navigationEndpoint5.watchEndpoint, null, null, null, null, false, null, 129728);
                    }
                }
            } else if (musicTwoRowItemRenderer.isPlaylist() && (browseEndpoint = navigationEndpoint5.browseEndpoint) != null && (str = browseEndpoint.browseId) != null) {
                String strRemovePrefix = StringsKt.removePrefix(str, "VL");
                List list8 = runs.runs;
                if (list8 != null && (run = (Run) CollectionsKt.firstOrNull(list8)) != null && (str2 = run.text) != null) {
                    List list9 = runs2 != null ? runs2.runs : null;
                    Artist artist2 = (Artist) CollectionsKt.firstOrNull((List) PageHelper.extractArtists(list9));
                    if (artist2 != null) {
                        artist = artist2;
                        str3 = (runs2 == null || (list2 = runs2.runs) == null || (run2 = (Run) CollectionsKt.getOrNull(4, list2)) == null) ? null : run2.text;
                        thumbnailUrl = thumbnailRenderer.getThumbnailUrl();
                        if (thumbnailUrl != null && overlay != null && (musicItemThumbnailOverlayRenderer = overlay.musicItemThumbnailOverlayRenderer) != null && (content = musicItemThumbnailOverlayRenderer.content) != null && (musicPlayButtonRenderer = content.musicPlayButtonRenderer) != null && (navigationEndpoint = musicPlayButtonRenderer.playNavigationEndpoint) != null && (watchEndpoint = navigationEndpoint.watchPlaylistEndpoint) != null && menu != null && (menuRenderer = menu.menuRenderer) != null && (list = menuRenderer.items) != null) {
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer3 = ((Menu.MenuRenderer.Item) next).menuNavigationItemRenderer;
                                if (Intrinsics.areEqual((menuNavigationItemRenderer3 == null || (icon2 = menuNavigationItemRenderer3.icon) == null) ? null : icon2.iconType, "MUSIC_SHUFFLE")) {
                                    break;
                                }
                            }
                            item = (Menu.MenuRenderer.Item) next;
                            if (item != null && (menuNavigationItemRenderer = item.menuNavigationItemRenderer) != null && (navigationEndpoint2 = menuNavigationItemRenderer.navigationEndpoint) != null && (watchEndpoint2 = navigationEndpoint2.watchPlaylistEndpoint) != null) {
                                it2 = menuRenderer.items.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it2.next();
                                    Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer4 = ((Menu.MenuRenderer.Item) next2).menuNavigationItemRenderer;
                                    if (Intrinsics.areEqual((menuNavigationItemRenderer4 == null || (icon = menuNavigationItemRenderer4.icon) == null) ? null : icon.iconType, "MIX")) {
                                        break;
                                    }
                                }
                                item2 = (Menu.MenuRenderer.Item) next2;
                                if (item2 != null && (menuNavigationItemRenderer2 = item2.menuNavigationItemRenderer) != null && (navigationEndpoint3 = menuNavigationItemRenderer2.navigationEndpoint) != null && (watchEndpoint3 = navigationEndpoint3.watchPlaylistEndpoint) != null) {
                                    return new PlaylistItem(strRemovePrefix, str2, artist, str3, thumbnailUrl, watchEndpoint, watchEndpoint2, watchEndpoint3, false, (String) null, (String) null, 3840);
                                }
                            }
                        }
                    } else {
                        if (list9 != null && (list3 = (List) CollectionsKt.firstOrNull((List) CharsKt.splitBySeparator(list9))) != null && (run3 = (Run) CollectionsKt.firstOrNull(list3)) != null) {
                            if (run3.navigationEndpoint != null || StringsKt.isBlank(run3.text)) {
                                run3 = null;
                            }
                            if (run3 != null) {
                                artist2 = new Artist(StringsKt.trim(run3.text).toString(), null);
                                artist = artist2;
                                if (runs2 == null) {
                                    thumbnailUrl = thumbnailRenderer.getThumbnailUrl();
                                    if (thumbnailUrl != null) {
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                            }
                                        }
                                        item = (Menu.MenuRenderer.Item) next;
                                        if (item != null) {
                                            it2 = menuRenderer.items.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                }
                                            }
                                            item2 = (Menu.MenuRenderer.Item) next2;
                                            if (item2 != null) {
                                                return new PlaylistItem(strRemovePrefix, str2, artist, str3, thumbnailUrl, watchEndpoint, watchEndpoint2, watchEndpoint3, false, (String) null, (String) null, 3840);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        artist = null;
                        if (runs2 == null) {
                        }
                    }
                }
            }
            return null;
        }
    }

    public ArtistItemsPage(String str, String str2, List list) {
        str.getClass();
        this.title = str;
        this.items = list;
        this.continuation = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ArtistItemsPage)) {
            return false;
        }
        ArtistItemsPage artistItemsPage = (ArtistItemsPage) obj;
        return Intrinsics.areEqual(this.title, artistItemsPage.title) && this.items.equals(artistItemsPage.items) && Intrinsics.areEqual(this.continuation, artistItemsPage.continuation);
    }

    public final int hashCode() {
        int iM = Fragment$5$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.items);
        String str = this.continuation;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArtistItemsPage(title=");
        sb.append(this.title);
        sb.append(", items=");
        sb.append(this.items);
        sb.append(", continuation=");
        return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.continuation, ")");
    }
}
