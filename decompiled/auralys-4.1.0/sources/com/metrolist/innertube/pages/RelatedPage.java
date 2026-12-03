package com.metrolist.innertube.pages;

import com.metrolist.innertube.models.Album;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.Artist;
import com.metrolist.innertube.models.ArtistItem;
import com.metrolist.innertube.models.Badges;
import com.metrolist.innertube.models.BrowseEndpoint;
import com.metrolist.innertube.models.Icon;
import com.metrolist.innertube.models.Menu;
import com.metrolist.innertube.models.MusicResponsiveListItemRenderer;
import com.metrolist.innertube.models.MusicTwoRowItemRenderer;
import com.metrolist.innertube.models.NavigationEndpoint;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.PodcastItem;
import com.metrolist.innertube.models.Run;
import com.metrolist.innertube.models.Runs;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.ThumbnailRenderer;
import com.metrolist.innertube.models.WatchEndpoint;
import com.metrolist.innertube.models.YTItem;
import com.metrolist.innertube.pages.PageHelper;
import com.metrolist.innertube.pages.PodcastPage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class RelatedPage {
    public final ArrayList albums;
    public final ArrayList artists;
    public final ArrayList playlists;
    public final ArrayList songs;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public abstract class Companion {
        public static SongItem fromMusicResponsiveListItemRenderer(MusicResponsiveListItemRenderer musicResponsiveListItemRenderer) {
            MusicResponsiveListItemRenderer.FlexColumn flexColumn;
            MusicResponsiveListItemRenderer.FlexColumn.MusicResponsiveListItemFlexColumnRenderer musicResponsiveListItemFlexColumnRenderer;
            Runs runs;
            List list;
            Run run;
            String str;
            Album album;
            String thumbnailUrl;
            Icon icon;
            MusicResponsiveListItemRenderer.FlexColumn flexColumn2;
            MusicResponsiveListItemRenderer.FlexColumn.MusicResponsiveListItemFlexColumnRenderer musicResponsiveListItemFlexColumnRenderer2;
            Runs runs2;
            List list2;
            Run run2;
            String str2;
            MusicResponsiveListItemRenderer.FlexColumn.MusicResponsiveListItemFlexColumnRenderer musicResponsiveListItemFlexColumnRenderer3;
            Runs runs3;
            List list3;
            Run run3;
            BrowseEndpoint browseEndpoint;
            String str3;
            MusicResponsiveListItemRenderer.FlexColumn.MusicResponsiveListItemFlexColumnRenderer musicResponsiveListItemFlexColumnRenderer4;
            Runs runs4;
            List list4;
            Menu.MenuRenderer menuRenderer;
            musicResponsiveListItemRenderer.getClass();
            List list5 = musicResponsiveListItemRenderer.flexColumns;
            Set set = PageHelper.LIBRARY_ADD_ICONS;
            Menu menu = musicResponsiveListItemRenderer.menu;
            Object obj = null;
            PageHelper.LibraryFeedbackTokens libraryFeedbackTokensExtractLibraryTokensFromMenuItems = PageHelper.extractLibraryTokensFromMenuItems((menu == null || (menuRenderer = menu.menuRenderer) == null) ? null : menuRenderer.items);
            MusicResponsiveListItemRenderer.FlexColumn flexColumn3 = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.getOrNull(1, list5);
            ArrayList arrayListSplitBySeparator = (flexColumn3 == null || (musicResponsiveListItemFlexColumnRenderer4 = flexColumn3.musicResponsiveListItemFlexColumnRenderer) == null || (runs4 = musicResponsiveListItemFlexColumnRenderer4.text) == null || (list4 = runs4.runs) == null) ? null : CharsKt.splitBySeparator(list4);
            String videoId = musicResponsiveListItemRenderer.getVideoId();
            if (videoId != null && (flexColumn = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.firstOrNull(list5)) != null && (musicResponsiveListItemFlexColumnRenderer = flexColumn.musicResponsiveListItemFlexColumnRenderer) != null && (runs = musicResponsiveListItemFlexColumnRenderer.text) != null && (list = runs.runs) != null && (run = (Run) CollectionsKt.firstOrNull(list)) != null && (str = run.text) != null) {
                ArrayList arrayListExtractArtists = PageHelper.extractArtists(arrayListSplitBySeparator != null ? (List) CollectionsKt.firstOrNull((List) arrayListSplitBySeparator) : null);
                MusicResponsiveListItemRenderer.FlexColumn flexColumn4 = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.getOrNull(2, list5);
                if (flexColumn4 == null || (musicResponsiveListItemFlexColumnRenderer3 = flexColumn4.musicResponsiveListItemFlexColumnRenderer) == null || (runs3 = musicResponsiveListItemFlexColumnRenderer3.text) == null || (list3 = runs3.runs) == null || (run3 = (Run) CollectionsKt.firstOrNull(list3)) == null) {
                    album = null;
                } else {
                    String str4 = run3.text;
                    NavigationEndpoint navigationEndpoint = run3.navigationEndpoint;
                    album = (navigationEndpoint == null || (browseEndpoint = navigationEndpoint.browseEndpoint) == null || (str3 = browseEndpoint.browseId) == null) ? null : new Album(str4, str3);
                }
                List list6 = musicResponsiveListItemRenderer.fixedColumns;
                Integer numM1883parseTime = (list6 == null || (flexColumn2 = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.firstOrNull(list6)) == null || (musicResponsiveListItemFlexColumnRenderer2 = flexColumn2.musicResponsiveListItemFlexColumnRenderer) == null || (runs2 = musicResponsiveListItemFlexColumnRenderer2.text) == null || (list2 = runs2.runs) == null || (run2 = (Run) CollectionsKt.firstOrNull(list2)) == null || (str2 = run2.text) == null) ? null : StringsKt__IndentKt.m1883parseTime(str2);
                String musicVideoType = musicResponsiveListItemRenderer.getMusicVideoType();
                ThumbnailRenderer thumbnailRenderer = musicResponsiveListItemRenderer.thumbnail;
                if (thumbnailRenderer != null && (thumbnailUrl = thumbnailRenderer.getThumbnailUrl()) != null) {
                    List list7 = musicResponsiveListItemRenderer.badges;
                    if (list7 != null) {
                        Iterator it = list7.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            Badges.MusicInlineBadgeRenderer musicInlineBadgeRenderer = ((Badges) next).musicInlineBadgeRenderer;
                            if (Intrinsics.areEqual((musicInlineBadgeRenderer == null || (icon = musicInlineBadgeRenderer.icon) == null) ? null : icon.iconType, "MUSIC_EXPLICIT_BADGE")) {
                                obj = next;
                                break;
                            }
                        }
                        obj = (Badges) obj;
                    }
                    return new SongItem(videoId, str, arrayListExtractArtists, album, numM1883parseTime, musicVideoType, null, null, thumbnailUrl, obj != null, null, null, libraryFeedbackTokensExtractLibraryTokensFromMenuItems.addToken, libraryFeedbackTokensExtractLibraryTokensFromMenuItems.removeToken, null, musicResponsiveListItemRenderer.isEpisode(), null, 85184);
                }
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:163:0x0200  */
        /* JADX WARN: Removed duplicated region for block: B:186:0x0234  */
        /* JADX WARN: Removed duplicated region for block: B:207:0x026b  */
        /* JADX WARN: Removed duplicated region for block: B:368:0x024e A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:371:0x0285 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
        /* JADX WARN: Type inference failed for: r1v30, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v36, types: [java.util.List] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static YTItem fromMusicTwoRowItemRenderer(MusicTwoRowItemRenderer musicTwoRowItemRenderer) {
            BrowseEndpoint browseEndpoint;
            String str;
            List list;
            Run run;
            String str2;
            Menu.MenuRenderer menuRenderer;
            List list2;
            Object next;
            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer;
            NavigationEndpoint navigationEndpoint;
            Icon icon;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer musicItemThumbnailOverlayRenderer;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content content;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content.MusicPlayButtonRenderer musicPlayButtonRenderer;
            NavigationEndpoint navigationEndpoint2;
            List list3;
            Run run2;
            String str3;
            List list4;
            Run run3;
            String str4;
            String thumbnailUrl;
            Menu.MenuRenderer menuRenderer2;
            List list5;
            Object next2;
            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer2;
            NavigationEndpoint navigationEndpoint3;
            WatchEndpoint watchEndpoint;
            Object next3;
            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer3;
            NavigationEndpoint navigationEndpoint4;
            WatchEndpoint watchEndpoint2;
            Icon icon2;
            Icon icon3;
            String str5;
            Run run4;
            String str6;
            String str7;
            String thumbnailUrl2;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer musicItemThumbnailOverlayRenderer2;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content content2;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content.MusicPlayButtonRenderer musicPlayButtonRenderer2;
            NavigationEndpoint navigationEndpoint5;
            WatchEndpoint watchEndpoint3;
            Menu.MenuRenderer menuRenderer3;
            List list6;
            Iterator it;
            Object next4;
            Menu.MenuRenderer.Item item;
            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer4;
            NavigationEndpoint navigationEndpoint6;
            WatchEndpoint watchEndpoint4;
            Iterator it2;
            Object next5;
            Menu.MenuRenderer.Item item2;
            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer5;
            NavigationEndpoint navigationEndpoint7;
            Icon icon4;
            Icon icon5;
            List list7;
            Object objPrevious;
            List list8;
            Run run5;
            List list9;
            String str8;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer musicItemThumbnailOverlayRenderer3;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content content3;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content.MusicPlayButtonRenderer musicPlayButtonRenderer3;
            NavigationEndpoint navigationEndpoint8;
            WatchEndpoint watchEndpoint5;
            String str9;
            List list10;
            Run run6;
            String str10;
            Icon icon6;
            List list11;
            Run run7;
            String str11;
            Artist artist;
            Menu.MenuRenderer menuRenderer4;
            List list12;
            Object next6;
            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer6;
            NavigationEndpoint navigationEndpoint9;
            BrowseEndpoint browseEndpoint2;
            Icon icon7;
            musicTwoRowItemRenderer.getClass();
            MusicResponsiveListItemRenderer.Overlay overlay = musicTwoRowItemRenderer.thumbnailOverlay;
            ThumbnailRenderer thumbnailRenderer = musicTwoRowItemRenderer.thumbnailRenderer;
            Runs runs = musicTwoRowItemRenderer.title;
            NavigationEndpoint navigationEndpoint10 = musicTwoRowItemRenderer.navigationEndpoint;
            Menu menu = musicTwoRowItemRenderer.menu;
            Runs runs2 = musicTwoRowItemRenderer.subtitle;
            WatchEndpoint watchEndpoint6 = null;
            Badges badges = null;
            Badges badges2 = null;
            watchEndpoint = null;
            watchEndpoint = null;
            WatchEndpoint watchEndpoint7 = null;
            watchEndpoint6 = null;
            watchEndpoint6 = null;
            watchEndpoint6 = null;
            watchEndpoint6 = null;
            watchEndpoint6 = null;
            if (musicTwoRowItemRenderer.isAlbum()) {
                BrowseEndpoint browseEndpoint3 = navigationEndpoint10.browseEndpoint;
                if (browseEndpoint3 != null && (str8 = browseEndpoint3.browseId) != null && overlay != null && (musicItemThumbnailOverlayRenderer3 = overlay.musicItemThumbnailOverlayRenderer) != null && (content3 = musicItemThumbnailOverlayRenderer3.content) != null && (musicPlayButtonRenderer3 = content3.musicPlayButtonRenderer) != null && (navigationEndpoint8 = musicPlayButtonRenderer3.playNavigationEndpoint) != null && (watchEndpoint5 = navigationEndpoint8.watchPlaylistEndpoint) != null && (str9 = watchEndpoint5.playlistId) != null && (list10 = runs.runs) != null && (run6 = (Run) CollectionsKt.firstOrNull(list10)) != null && (str10 = run6.text) != null) {
                    Set set = PageHelper.LIBRARY_ADD_ICONS;
                    ArrayList arrayListExtractArtists = PageHelper.extractArtists(runs2 != null ? runs2.runs : null);
                    boolean zIsEmpty = arrayListExtractArtists.isEmpty();
                    ArrayList arrayListListOfNotNull = arrayListExtractArtists;
                    if (zIsEmpty) {
                        if (menu == null || (menuRenderer4 = menu.menuRenderer) == null || (list12 = menuRenderer4.items) == null) {
                            artist = null;
                            arrayListListOfNotNull = CollectionsKt__IterablesKt.listOfNotNull(artist);
                        } else {
                            Iterator it3 = list12.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    next6 = null;
                                    break;
                                }
                                next6 = it3.next();
                                Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer7 = ((Menu.MenuRenderer.Item) next6).menuNavigationItemRenderer;
                                if (Intrinsics.areEqual((menuNavigationItemRenderer7 == null || (icon7 = menuNavigationItemRenderer7.icon) == null) ? null : icon7.iconType, "ARTIST")) {
                                    break;
                                }
                            }
                            Menu.MenuRenderer.Item item3 = (Menu.MenuRenderer.Item) next6;
                            if (item3 != null && (menuNavigationItemRenderer6 = item3.menuNavigationItemRenderer) != null && (navigationEndpoint9 = menuNavigationItemRenderer6.navigationEndpoint) != null && (browseEndpoint2 = navigationEndpoint9.browseEndpoint) != null) {
                                if (!browseEndpoint2.isArtistEndpoint() && !StringsKt__StringsJVMKt.startsWith(browseEndpoint2.browseId, "UC", false)) {
                                    browseEndpoint2 = null;
                                }
                                if (browseEndpoint2 != null) {
                                    artist = new Artist("", browseEndpoint2.browseId);
                                }
                                arrayListListOfNotNull = CollectionsKt__IterablesKt.listOfNotNull(artist);
                            }
                        }
                    }
                    ArrayList arrayList = arrayListListOfNotNull;
                    Integer intOrNull = (runs2 == null || (list11 = runs2.runs) == null || (run7 = (Run) CollectionsKt.lastOrNull(list11)) == null || (str11 = run7.text) == null) ? null : StringsKt__StringsJVMKt.toIntOrNull(10, str11);
                    String thumbnailUrl3 = thumbnailRenderer.getThumbnailUrl();
                    if (thumbnailUrl3 != null) {
                        List list13 = musicTwoRowItemRenderer.subtitleBadges;
                        if (list13 != null) {
                            Iterator it4 = list13.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    break;
                                }
                                ?? next7 = it4.next();
                                Badges.MusicInlineBadgeRenderer musicInlineBadgeRenderer = ((Badges) next7).musicInlineBadgeRenderer;
                                if (Intrinsics.areEqual((musicInlineBadgeRenderer == null || (icon6 = musicInlineBadgeRenderer.icon) == null) ? null : icon6.iconType, "MUSIC_EXPLICIT_BADGE")) {
                                    badges = next7;
                                    break;
                                }
                            }
                            badges2 = badges;
                        }
                        return new AlbumItem(str8, str9, str10, arrayList, intOrNull, thumbnailUrl3, badges2 != null, 4);
                    }
                }
            } else if (musicTwoRowItemRenderer.isPlaylist()) {
                BrowseEndpoint browseEndpoint4 = navigationEndpoint10.browseEndpoint;
                if (browseEndpoint4 != null && (str5 = browseEndpoint4.browseId) != null) {
                    String strRemovePrefix = StringsKt.removePrefix(str5, "VL");
                    List list14 = runs.runs;
                    if (list14 != null && (run4 = (Run) CollectionsKt.firstOrNull(list14)) != null && (str6 = run4.text) != null) {
                        Set set2 = PageHelper.LIBRARY_ADD_ICONS;
                        Artist artist2 = (Artist) CollectionsKt.firstOrNull((List) PageHelper.extractArtists(runs2 != null ? runs2.runs : null));
                        if (artist2 == null) {
                            List list15 = (runs2 == null || (list9 = runs2.runs) == null) ? null : (List) CollectionsKt.lastOrNull(CharsKt.splitBySeparator(list9));
                            Artist artist3 = (Artist) CollectionsKt.firstOrNull((List) PageHelper.extractArtists(list15));
                            if (artist3 != null) {
                                artist2 = artist3;
                            } else {
                                if (list15 != null && (list8 = (List) CollectionsKt.firstOrNull((List) CharsKt.splitBySeparator(list15))) != null && (run5 = (Run) CollectionsKt.firstOrNull(list8)) != null) {
                                    if (run5.navigationEndpoint != null || StringsKt.isBlank(run5.text)) {
                                        run5 = null;
                                    }
                                    if (run5 != null) {
                                        artist3 = new Artist(StringsKt.trim(run5.text).toString(), null);
                                        artist2 = artist3;
                                    }
                                }
                                artist2 = null;
                            }
                        }
                        Artist artist4 = artist2;
                        if (runs2 == null || (list7 = runs2.runs) == null) {
                            str7 = null;
                            thumbnailUrl2 = thumbnailRenderer.getThumbnailUrl();
                            if (thumbnailUrl2 != null && overlay != null && (musicItemThumbnailOverlayRenderer2 = overlay.musicItemThumbnailOverlayRenderer) != null && (content2 = musicItemThumbnailOverlayRenderer2.content) != null && (musicPlayButtonRenderer2 = content2.musicPlayButtonRenderer) != null && (navigationEndpoint5 = musicPlayButtonRenderer2.playNavigationEndpoint) != null && (watchEndpoint3 = navigationEndpoint5.watchPlaylistEndpoint) != null && menu != null && (menuRenderer3 = menu.menuRenderer) != null && (list6 = menuRenderer3.items) != null) {
                                it = list6.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next4 = null;
                                        break;
                                    }
                                    next4 = it.next();
                                    Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer8 = ((Menu.MenuRenderer.Item) next4).menuNavigationItemRenderer;
                                    if (Intrinsics.areEqual((menuNavigationItemRenderer8 == null || (icon5 = menuNavigationItemRenderer8.icon) == null) ? null : icon5.iconType, "MUSIC_SHUFFLE")) {
                                        break;
                                    }
                                }
                                item = (Menu.MenuRenderer.Item) next4;
                                if (item != null && (menuNavigationItemRenderer4 = item.menuNavigationItemRenderer) != null && (navigationEndpoint6 = menuNavigationItemRenderer4.navigationEndpoint) != null && (watchEndpoint4 = navigationEndpoint6.watchPlaylistEndpoint) != null) {
                                    it2 = menuRenderer3.items.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            next5 = null;
                                            break;
                                        }
                                        next5 = it2.next();
                                        Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer9 = ((Menu.MenuRenderer.Item) next5).menuNavigationItemRenderer;
                                        if (Intrinsics.areEqual((menuNavigationItemRenderer9 == null || (icon4 = menuNavigationItemRenderer9.icon) == null) ? null : icon4.iconType, "MIX")) {
                                            break;
                                        }
                                    }
                                    item2 = (Menu.MenuRenderer.Item) next5;
                                    if (item2 != null && (menuNavigationItemRenderer5 = item2.menuNavigationItemRenderer) != null && (navigationEndpoint7 = menuNavigationItemRenderer5.navigationEndpoint) != null) {
                                        watchEndpoint7 = navigationEndpoint7.watchPlaylistEndpoint;
                                    }
                                    return new PlaylistItem(strRemovePrefix, str6, artist4, str7, thumbnailUrl2, watchEndpoint3, watchEndpoint4, watchEndpoint7, false, (String) null, (String) null, 3840);
                                }
                            }
                        } else {
                            ListIterator listIterator = list7.listIterator(list7.size());
                            while (true) {
                                if (!listIterator.hasPrevious()) {
                                    objPrevious = null;
                                    break;
                                }
                                objPrevious = listIterator.previous();
                                Run run8 = (Run) objPrevious;
                                String str12 = run8.text;
                                int i = 0;
                                while (true) {
                                    if (i >= str12.length()) {
                                        break;
                                    }
                                    if (!Character.isDigit(str12.charAt(i))) {
                                        i++;
                                    } else if (!StringsKt.contains(run8.text, "view", true)) {
                                        break;
                                    }
                                }
                            }
                            Run run9 = (Run) objPrevious;
                            if (run9 != null) {
                                str7 = run9.text;
                            }
                            thumbnailUrl2 = thumbnailRenderer.getThumbnailUrl();
                            if (thumbnailUrl2 != null) {
                                it = list6.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                    }
                                }
                                item = (Menu.MenuRenderer.Item) next4;
                                if (item != null) {
                                    it2 = menuRenderer3.items.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                        }
                                    }
                                    item2 = (Menu.MenuRenderer.Item) next5;
                                    if (item2 != null) {
                                        watchEndpoint7 = navigationEndpoint7.watchPlaylistEndpoint;
                                    }
                                    return new PlaylistItem(strRemovePrefix, str6, artist4, str7, thumbnailUrl2, watchEndpoint3, watchEndpoint4, watchEndpoint7, false, (String) null, (String) null, 3840);
                                }
                            }
                        }
                    }
                }
            } else if (musicTwoRowItemRenderer.isArtist()) {
                BrowseEndpoint browseEndpoint5 = navigationEndpoint10.browseEndpoint;
                if (browseEndpoint5 != null && (str3 = browseEndpoint5.browseId) != null && (list4 = runs.runs) != null && (run3 = (Run) CollectionsKt.firstOrNull(list4)) != null && (str4 = run3.text) != null && (thumbnailUrl = thumbnailRenderer.getThumbnailUrl()) != null && menu != null && (menuRenderer2 = menu.menuRenderer) != null && (list5 = menuRenderer2.items) != null) {
                    Iterator it5 = list5.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it5.next();
                        Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer10 = ((Menu.MenuRenderer.Item) next2).menuNavigationItemRenderer;
                        if (Intrinsics.areEqual((menuNavigationItemRenderer10 == null || (icon3 = menuNavigationItemRenderer10.icon) == null) ? null : icon3.iconType, "MUSIC_SHUFFLE")) {
                            break;
                        }
                    }
                    Menu.MenuRenderer.Item item4 = (Menu.MenuRenderer.Item) next2;
                    if (item4 != null && (menuNavigationItemRenderer2 = item4.menuNavigationItemRenderer) != null && (navigationEndpoint3 = menuNavigationItemRenderer2.navigationEndpoint) != null && (watchEndpoint = navigationEndpoint3.watchPlaylistEndpoint) != null) {
                        Iterator it6 = menuRenderer2.items.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it6.next();
                            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer11 = ((Menu.MenuRenderer.Item) next3).menuNavigationItemRenderer;
                            if (Intrinsics.areEqual((menuNavigationItemRenderer11 == null || (icon2 = menuNavigationItemRenderer11.icon) == null) ? null : icon2.iconType, "MIX")) {
                                break;
                            }
                        }
                        Menu.MenuRenderer.Item item5 = (Menu.MenuRenderer.Item) next3;
                        if (item5 != null && (menuNavigationItemRenderer3 = item5.menuNavigationItemRenderer) != null && (navigationEndpoint4 = menuNavigationItemRenderer3.navigationEndpoint) != null && (watchEndpoint2 = navigationEndpoint4.watchPlaylistEndpoint) != null) {
                            return new ArtistItem(str3, str4, thumbnailUrl, (String) null, (WatchEndpoint) null, watchEndpoint, watchEndpoint2, 152);
                        }
                    }
                }
            } else if (musicTwoRowItemRenderer.isPodcast() && (browseEndpoint = navigationEndpoint10.browseEndpoint) != null && (str = browseEndpoint.browseId) != null && (list = runs.runs) != null && (run = (Run) CollectionsKt.firstOrNull(list)) != null && (str2 = run.text) != null) {
                Artist artist5 = (Artist) CollectionsKt.firstOrNull(PodcastPage.Companion.extractPodcastByline(runs2 != null ? runs2.runs : null));
                String str13 = (runs2 == null || (list3 = runs2.runs) == null || (run2 = (Run) CollectionsKt.lastOrNull(list3)) == null) ? null : run2.text;
                String thumbnailUrl4 = thumbnailRenderer.getThumbnailUrl();
                WatchEndpoint watchEndpoint8 = (overlay == null || (musicItemThumbnailOverlayRenderer = overlay.musicItemThumbnailOverlayRenderer) == null || (content = musicItemThumbnailOverlayRenderer.content) == null || (musicPlayButtonRenderer = content.musicPlayButtonRenderer) == null || (navigationEndpoint2 = musicPlayButtonRenderer.playNavigationEndpoint) == null) ? null : navigationEndpoint2.watchPlaylistEndpoint;
                if (menu != null && (menuRenderer = menu.menuRenderer) != null && (list2 = menuRenderer.items) != null) {
                    Iterator it7 = list2.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it7.next();
                        Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer12 = ((Menu.MenuRenderer.Item) next).menuNavigationItemRenderer;
                        if (Intrinsics.areEqual((menuNavigationItemRenderer12 == null || (icon = menuNavigationItemRenderer12.icon) == null) ? null : icon.iconType, "MUSIC_SHUFFLE")) {
                            break;
                        }
                    }
                    Menu.MenuRenderer.Item item6 = (Menu.MenuRenderer.Item) next;
                    if (item6 != null && (menuNavigationItemRenderer = item6.menuNavigationItemRenderer) != null && (navigationEndpoint = menuNavigationItemRenderer.navigationEndpoint) != null) {
                        watchEndpoint6 = navigationEndpoint.watchPlaylistEndpoint;
                    }
                }
                return new PodcastItem(str, str2, artist5, str13, thumbnailUrl4, watchEndpoint8, watchEndpoint6, null, null, null, 896);
            }
            return null;
        }
    }

    public RelatedPage(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.songs = arrayList;
        this.albums = arrayList2;
        this.artists = arrayList3;
        this.playlists = arrayList4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RelatedPage)) {
            return false;
        }
        RelatedPage relatedPage = (RelatedPage) obj;
        return this.songs.equals(relatedPage.songs) && this.albums.equals(relatedPage.albums) && this.artists.equals(relatedPage.artists) && this.playlists.equals(relatedPage.playlists);
    }

    public final int hashCode() {
        return this.playlists.hashCode() + ((this.artists.hashCode() + ((this.albums.hashCode() + (this.songs.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RelatedPage(songs=" + this.songs + ", albums=" + this.albums + ", artists=" + this.artists + ", playlists=" + this.playlists + ")";
    }
}
