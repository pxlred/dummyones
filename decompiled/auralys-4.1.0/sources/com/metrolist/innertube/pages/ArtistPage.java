package com.metrolist.innertube.pages;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.metrolist.innertube.models.Album;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.Artist;
import com.metrolist.innertube.models.ArtistItem;
import com.metrolist.innertube.models.Badges;
import com.metrolist.innertube.models.BrowseEndpoint;
import com.metrolist.innertube.models.Button;
import com.metrolist.innertube.models.DefaultServiceEndpoint;
import com.metrolist.innertube.models.EpisodeItem;
import com.metrolist.innertube.models.Icon;
import com.metrolist.innertube.models.Menu;
import com.metrolist.innertube.models.MusicCarouselShelfRenderer;
import com.metrolist.innertube.models.MusicResponsiveListItemRenderer;
import com.metrolist.innertube.models.MusicShelfRenderer;
import com.metrolist.innertube.models.MusicShelfRendererKt;
import com.metrolist.innertube.models.MusicTwoRowItemRenderer;
import com.metrolist.innertube.models.NavigationEndpoint;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.PodcastItem;
import com.metrolist.innertube.models.Run;
import com.metrolist.innertube.models.Runs;
import com.metrolist.innertube.models.SectionListRenderer;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.ThumbnailRenderer;
import com.metrolist.innertube.models.WatchEndpoint;
import com.metrolist.innertube.pages.PageHelper;
import com.metrolist.innertube.pages.PodcastPage;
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
public final class ArtistPage {
    public final ArtistItem artist;
    public final String description;
    public final List descriptionRuns;
    public final boolean isSubscribed;
    public final String monthlyListenerCount;
    public final List sections;
    public final String subscriberCountText;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public abstract class Companion {
        /* JADX WARN: Removed duplicated region for block: B:138:0x016d  */
        /* JADX WARN: Removed duplicated region for block: B:143:0x0179  */
        /* JADX WARN: Removed duplicated region for block: B:157:0x01a3  */
        /* JADX WARN: Removed duplicated region for block: B:160:0x01a9  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00a4  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x00c0 A[PHI: r7
          0x00c0: PHI (r7v26 java.lang.String) = (r7v3 java.lang.String), (r7v5 java.lang.String), (r7v9 java.lang.String), (r7v29 java.lang.String) binds: [B:73:0x00ce, B:87:0x00ea, B:104:0x0114, B:64:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static SongItem fromMusicResponsiveListItemRenderer(MusicResponsiveListItemRenderer musicResponsiveListItemRenderer) {
            Album album;
            Integer numM1883parseTime;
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
            Integer num;
            String musicVideoType;
            ThumbnailRenderer thumbnailRenderer;
            String thumbnailUrl;
            List list3;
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
            List list4;
            Run run3;
            String str2;
            Menu.MenuRenderer menuRenderer;
            Object next2;
            Run run4;
            String str3;
            String str4;
            MusicResponsiveListItemRenderer.FlexColumn.MusicResponsiveListItemFlexColumnRenderer musicResponsiveListItemFlexColumnRenderer4;
            Runs runs4;
            List list5;
            Run run5;
            BrowseEndpoint browseEndpoint;
            MusicResponsiveListItemRenderer.FlexColumn.MusicResponsiveListItemFlexColumnRenderer musicResponsiveListItemFlexColumnRenderer5;
            Runs runs5;
            List list6 = musicResponsiveListItemRenderer.flexColumns;
            MusicResponsiveListItemRenderer.Overlay overlay = musicResponsiveListItemRenderer.overlay;
            MusicResponsiveListItemRenderer.FlexColumn flexColumn2 = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.getOrNull(1, list6);
            WatchEndpoint watchEndpoint4 = null;
            List list7 = (flexColumn2 == null || (musicResponsiveListItemFlexColumnRenderer5 = flexColumn2.musicResponsiveListItemFlexColumnRenderer) == null || (runs5 = musicResponsiveListItemFlexColumnRenderer5.text) == null) ? null : runs5.runs;
            ArrayList arrayListSplitBySeparator = list7 != null ? CharsKt.splitBySeparator(list7) : null;
            ArrayList arrayListExtractArtists = PageHelper.extractArtists(list7);
            MusicResponsiveListItemRenderer.FlexColumn flexColumn3 = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.lastOrNull(list6);
            if (flexColumn3 == null || (musicResponsiveListItemFlexColumnRenderer4 = flexColumn3.musicResponsiveListItemFlexColumnRenderer) == null || (runs4 = musicResponsiveListItemFlexColumnRenderer4.text) == null || (list5 = runs4.runs) == null || (run5 = (Run) CollectionsKt.firstOrNull(list5)) == null) {
                album = null;
            } else {
                NavigationEndpoint navigationEndpoint4 = run5.navigationEndpoint;
                album = ((navigationEndpoint4 == null || (browseEndpoint = navigationEndpoint4.browseEndpoint) == null) ? null : browseEndpoint.browseId) != null ? new Album(run5.text, navigationEndpoint4.browseEndpoint.browseId) : null;
            }
            if (arrayListSplitBySeparator != null) {
                Iterator it = CollectionsKt.drop(arrayListSplitBySeparator, 1).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    Run run6 = (Run) CollectionsKt.firstOrNull((List) next2);
                    if (((run6 == null || (str4 = run6.text) == null) ? null : StringsKt__IndentKt.m1883parseTime(str4)) != null) {
                        break;
                    }
                }
                List list8 = (List) next2;
                numM1883parseTime = (list8 == null || (run4 = (Run) CollectionsKt.firstOrNull(list8)) == null || (str3 = run4.text) == null) ? null : StringsKt__IndentKt.m1883parseTime(str3);
            }
            Set set = PageHelper.LIBRARY_ADD_ICONS;
            Menu menu = musicResponsiveListItemRenderer.menu;
            PageHelper.LibraryFeedbackTokens libraryFeedbackTokensExtractLibraryTokensFromMenuItems = PageHelper.extractLibraryTokensFromMenuItems((menu == null || (menuRenderer = menu.menuRenderer) == null) ? null : menuRenderer.items);
            MusicResponsiveListItemRenderer.PlaylistItemData playlistItemData = musicResponsiveListItemRenderer.playlistItemData;
            if (playlistItemData == null || (str = playlistItemData.videoId) == null) {
                NavigationEndpoint navigationEndpoint5 = musicResponsiveListItemRenderer.navigationEndpoint;
                String str5 = (navigationEndpoint5 == null || (watchEndpoint3 = navigationEndpoint5.watchEndpoint) == null) ? null : watchEndpoint3.videoId;
                if (str5 != null) {
                    String str6 = str5;
                    MusicResponsiveListItemRenderer.FlexColumn flexColumn4 = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.firstOrNull(list6);
                    if (flexColumn4 != null && (musicResponsiveListItemFlexColumnRenderer2 = flexColumn4.musicResponsiveListItemFlexColumnRenderer) != null && (runs2 = musicResponsiveListItemFlexColumnRenderer2.text) != null && (list2 = runs2.runs) != null && (run2 = (Run) CollectionsKt.firstOrNull(list2)) != null && (str = run2.text) != null) {
                        if (numM1883parseTime != null) {
                            num = numM1883parseTime;
                            musicVideoType = musicResponsiveListItemRenderer.getMusicVideoType();
                            thumbnailRenderer = musicResponsiveListItemRenderer.thumbnail;
                            if (thumbnailRenderer != null && (thumbnailUrl = thumbnailRenderer.getThumbnailUrl()) != null) {
                                list3 = musicResponsiveListItemRenderer.badges;
                                if (list3 == null) {
                                    Iterator it2 = list3.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it2.next();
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
                                return new SongItem(str6, str, arrayListExtractArtists, album, num, musicVideoType, null, null, thumbnailUrl, z, watchEndpoint4, null, libraryFeedbackTokensExtractLibraryTokensFromMenuItems.addToken, libraryFeedbackTokensExtractLibraryTokensFromMenuItems.removeToken, null, false, null, 116928);
                            }
                        } else {
                            List list9 = musicResponsiveListItemRenderer.fixedColumns;
                            if (list9 == null || (flexColumn = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.firstOrNull(list9)) == null || (musicResponsiveListItemFlexColumnRenderer3 = flexColumn.musicResponsiveListItemFlexColumnRenderer) == null || (runs3 = musicResponsiveListItemFlexColumnRenderer3.text) == null || (list4 = runs3.runs) == null || (run3 = (Run) CollectionsKt.firstOrNull(list4)) == null || (str2 = run3.text) == null) {
                                num = null;
                                musicVideoType = musicResponsiveListItemRenderer.getMusicVideoType();
                                thumbnailRenderer = musicResponsiveListItemRenderer.thumbnail;
                                if (thumbnailRenderer != null) {
                                    list3 = musicResponsiveListItemRenderer.badges;
                                    if (list3 == null) {
                                    }
                                    boolean z2 = badges != null;
                                    if (overlay != null) {
                                        watchEndpoint4 = navigationEndpoint3.watchEndpoint;
                                    }
                                    return new SongItem(str6, str, arrayListExtractArtists, album, num, musicVideoType, null, null, thumbnailUrl, z2, watchEndpoint4, null, libraryFeedbackTokensExtractLibraryTokensFromMenuItems.addToken, libraryFeedbackTokensExtractLibraryTokensFromMenuItems.removeToken, null, false, null, 116928);
                                }
                            } else {
                                numM1883parseTime = StringsKt__IndentKt.m1883parseTime(str2);
                                num = numM1883parseTime;
                                musicVideoType = musicResponsiveListItemRenderer.getMusicVideoType();
                                thumbnailRenderer = musicResponsiveListItemRenderer.thumbnail;
                                if (thumbnailRenderer != null) {
                                }
                            }
                        }
                    }
                } else {
                    str5 = (overlay == null || (musicItemThumbnailOverlayRenderer = overlay.musicItemThumbnailOverlayRenderer) == null || (content = musicItemThumbnailOverlayRenderer.content) == null || (musicPlayButtonRenderer = content.musicPlayButtonRenderer) == null || (navigationEndpoint2 = musicPlayButtonRenderer.playNavigationEndpoint) == null || (watchEndpoint2 = navigationEndpoint2.watchEndpoint) == null) ? null : watchEndpoint2.videoId;
                    if (str5 == null) {
                        MusicResponsiveListItemRenderer.FlexColumn flexColumn5 = (MusicResponsiveListItemRenderer.FlexColumn) CollectionsKt.firstOrNull(list6);
                        str5 = (flexColumn5 == null || (musicResponsiveListItemFlexColumnRenderer = flexColumn5.musicResponsiveListItemFlexColumnRenderer) == null || (runs = musicResponsiveListItemFlexColumnRenderer.text) == null || (list = runs.runs) == null || (run = (Run) CollectionsKt.firstOrNull(list)) == null || (navigationEndpoint = run.navigationEndpoint) == null || (watchEndpoint = navigationEndpoint.watchEndpoint) == null) ? null : watchEndpoint.videoId;
                        if (str5 != null) {
                        }
                    }
                }
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:206:0x0297 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:225:0x02c1  */
        /* JADX WARN: Removed duplicated region for block: B:311:0x03b2  */
        /* JADX WARN: Removed duplicated region for block: B:457:0x055e  */
        /* JADX WARN: Removed duplicated region for block: B:462:0x0577  */
        /* JADX WARN: Removed duplicated region for block: B:499:0x02db A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x011c  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0120  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static ArtistSection fromSectionListRendererContent(SectionListRenderer.Content content) {
            MusicCarouselShelfRenderer.Header header;
            MusicCarouselShelfRenderer.Header.MusicCarouselShelfBasicHeaderRenderer musicCarouselShelfBasicHeaderRenderer;
            Runs runs;
            List list;
            Run run;
            String str;
            Button.ButtonRenderer buttonRenderer;
            NavigationEndpoint navigationEndpoint;
            Object objFromMusicResponsiveListItemRenderer;
            BrowseEndpoint browseEndpoint;
            String str2;
            List list2;
            Run run2;
            String str3;
            WatchEndpoint watchEndpoint;
            Menu.MenuRenderer menuRenderer;
            List list3;
            Object next;
            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer;
            NavigationEndpoint navigationEndpoint2;
            Icon icon;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer musicItemThumbnailOverlayRenderer;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content content2;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content.MusicPlayButtonRenderer musicPlayButtonRenderer;
            NavigationEndpoint navigationEndpoint3;
            List list4;
            Run run3;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer musicItemThumbnailOverlayRenderer2;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content content3;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content.MusicPlayButtonRenderer musicPlayButtonRenderer2;
            NavigationEndpoint navigationEndpoint4;
            WatchEndpoint watchEndpoint2;
            String str4;
            List list5;
            Run run4;
            String str5;
            List list6;
            Run run5;
            String str6;
            List list7;
            Run run6;
            String str7;
            String thumbnailUrl;
            String str8;
            Menu.MenuRenderer menuRenderer2;
            List list8;
            Object next2;
            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer2;
            NavigationEndpoint navigationEndpoint5;
            WatchEndpoint watchEndpoint3;
            Object next3;
            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer3;
            NavigationEndpoint navigationEndpoint6;
            WatchEndpoint watchEndpoint4;
            Icon icon2;
            Icon icon3;
            Menu.MenuRenderer menuRenderer3;
            List list9;
            Object next4;
            Menu.MenuRenderer.Item.ToggleMenuServiceRenderer toggleMenuServiceRenderer;
            DefaultServiceEndpoint defaultServiceEndpoint;
            DefaultServiceEndpoint.SubscribeEndpoint subscribeEndpoint;
            List list10;
            Icon icon4;
            String str9;
            Run run7;
            String str10;
            Artist artist;
            String thumbnailUrl2;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer musicItemThumbnailOverlayRenderer3;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content content4;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content.MusicPlayButtonRenderer musicPlayButtonRenderer3;
            NavigationEndpoint navigationEndpoint7;
            WatchEndpoint watchEndpoint5;
            Menu.MenuRenderer menuRenderer4;
            List list11;
            Iterator it;
            Object next5;
            Menu.MenuRenderer.Item item;
            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer4;
            NavigationEndpoint navigationEndpoint8;
            WatchEndpoint watchEndpoint6;
            Object next6;
            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer5;
            NavigationEndpoint navigationEndpoint9;
            WatchEndpoint watchEndpoint7;
            Icon icon5;
            Icon icon6;
            List list12;
            Run run8;
            String str11;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer musicItemThumbnailOverlayRenderer4;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content content5;
            MusicResponsiveListItemRenderer.Overlay.MusicItemThumbnailOverlayRenderer.Content.MusicPlayButtonRenderer musicPlayButtonRenderer4;
            NavigationEndpoint navigationEndpoint10;
            String str12;
            List list13;
            Run run9;
            String str13;
            Badges badges;
            Object next7;
            Icon icon7;
            List list14;
            Run run10;
            String str14;
            String str15;
            List list15;
            Run run11;
            String str16;
            Integer numM1883parseTime;
            String thumbnailUrl3;
            Badges badges2;
            Object next8;
            Icon icon8;
            Run run12;
            String str17;
            String str18;
            List list16;
            Run run13;
            NavigationEndpoint navigationEndpoint11;
            List list17;
            Run run14;
            content.getClass();
            MusicShelfRenderer musicShelfRenderer = content.musicShelfRenderer;
            BrowseEndpoint browseEndpoint2 = null;
            if (musicShelfRenderer != null) {
                Runs runs2 = musicShelfRenderer.title;
                if (runs2 == null || (list17 = runs2.runs) == null || (run14 = (Run) CollectionsKt.firstOrNull(list17)) == null || (str18 = run14.text) == null) {
                    str18 = "";
                }
                List list18 = musicShelfRenderer.contents;
                if (list18 != null) {
                    ArrayList items = MusicShelfRendererKt.getItems(list18);
                    ArrayList arrayList = new ArrayList();
                    int size = items.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = items.get(i);
                        i++;
                        SongItem songItemFromMusicResponsiveListItemRenderer = fromMusicResponsiveListItemRenderer((MusicResponsiveListItemRenderer) obj);
                        if (songItemFromMusicResponsiveListItemRenderer != null) {
                            arrayList.add(songItemFromMusicResponsiveListItemRenderer);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        if (runs2 != null && (list16 = runs2.runs) != null && (run13 = (Run) CollectionsKt.firstOrNull(list16)) != null && (navigationEndpoint11 = run13.navigationEndpoint) != null) {
                            browseEndpoint2 = navigationEndpoint11.browseEndpoint;
                        }
                        return new ArtistSection(str18, arrayList, browseEndpoint2);
                    }
                }
            } else {
                MusicCarouselShelfRenderer musicCarouselShelfRenderer = content.musicCarouselShelfRenderer;
                if (musicCarouselShelfRenderer != null && (header = musicCarouselShelfRenderer.header) != null && (musicCarouselShelfBasicHeaderRenderer = header.musicCarouselShelfBasicHeaderRenderer) != null && (runs = musicCarouselShelfBasicHeaderRenderer.title) != null && (list = runs.runs) != null && (run = (Run) CollectionsKt.firstOrNull(list)) != null && (str = run.text) != null) {
                    List<MusicCarouselShelfRenderer.Content> list19 = musicCarouselShelfRenderer.contents;
                    ArrayList arrayList2 = new ArrayList();
                    for (MusicCarouselShelfRenderer.Content content6 : list19) {
                        MusicTwoRowItemRenderer musicTwoRowItemRenderer = content6.musicTwoRowItemRenderer;
                        if (musicTwoRowItemRenderer != null) {
                            boolean zIsSong = musicTwoRowItemRenderer.isSong();
                            List list20 = musicTwoRowItemRenderer.subtitleBadges;
                            MusicResponsiveListItemRenderer.Overlay overlay = musicTwoRowItemRenderer.thumbnailOverlay;
                            NavigationEndpoint navigationEndpoint12 = musicTwoRowItemRenderer.navigationEndpoint;
                            Menu menu = musicTwoRowItemRenderer.menu;
                            ThumbnailRenderer thumbnailRenderer = musicTwoRowItemRenderer.thumbnailRenderer;
                            Runs runs3 = musicTwoRowItemRenderer.title;
                            Runs runs4 = musicTwoRowItemRenderer.subtitle;
                            if (zIsSong) {
                                List list21 = runs4 != null ? runs4.runs : null;
                                ArrayList arrayListSplitBySeparator = CharsKt.splitBySeparator(list21 == null ? EmptyList.INSTANCE : list21);
                                WatchEndpoint watchEndpoint8 = navigationEndpoint12.watchEndpoint;
                                if (watchEndpoint8 == null || (str15 = watchEndpoint8.videoId) == null || (list15 = runs3.runs) == null || (run11 = (Run) CollectionsKt.firstOrNull(list15)) == null || (str16 = run11.text) == null) {
                                    objFromMusicResponsiveListItemRenderer = null;
                                    if (objFromMusicResponsiveListItemRenderer == null) {
                                        MusicResponsiveListItemRenderer musicResponsiveListItemRenderer = content6.musicResponsiveListItemRenderer;
                                        objFromMusicResponsiveListItemRenderer = musicResponsiveListItemRenderer != null ? fromMusicResponsiveListItemRenderer(musicResponsiveListItemRenderer) : null;
                                    }
                                } else {
                                    ArrayList arrayListExtractArtists = PageHelper.extractArtists(list21);
                                    List list22 = (List) CollectionsKt.lastOrNull(arrayListSplitBySeparator);
                                    if (list22 == null || (run12 = (Run) CollectionsKt.firstOrNull(list22)) == null) {
                                        numM1883parseTime = null;
                                        String musicVideoType = musicTwoRowItemRenderer.getMusicVideoType();
                                        thumbnailUrl3 = thumbnailRenderer.getThumbnailUrl();
                                        if (thumbnailUrl3 == null) {
                                            if (list20 != null) {
                                                Iterator it2 = list20.iterator();
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        next8 = null;
                                                        break;
                                                    }
                                                    next8 = it2.next();
                                                    Badges.MusicInlineBadgeRenderer musicInlineBadgeRenderer = ((Badges) next8).musicInlineBadgeRenderer;
                                                    if (Intrinsics.areEqual((musicInlineBadgeRenderer == null || (icon8 = musicInlineBadgeRenderer.icon) == null) ? null : icon8.iconType, "MUSIC_EXPLICIT_BADGE")) {
                                                        break;
                                                    }
                                                }
                                                badges2 = (Badges) next8;
                                            } else {
                                                badges2 = null;
                                            }
                                            objFromMusicResponsiveListItemRenderer = new SongItem(str15, str16, arrayListExtractArtists, null, numM1883parseTime, musicVideoType, null, null, thumbnailUrl3, badges2 != null, null, null, null, null, null, false, null, 130240);
                                        }
                                        if (objFromMusicResponsiveListItemRenderer == null) {
                                        }
                                    } else {
                                        if (run12.navigationEndpoint != null) {
                                            run12 = null;
                                        }
                                        if (run12 != null && (str17 = run12.text) != null) {
                                            numM1883parseTime = StringsKt__IndentKt.m1883parseTime(str17);
                                        }
                                        String musicVideoType2 = musicTwoRowItemRenderer.getMusicVideoType();
                                        thumbnailUrl3 = thumbnailRenderer.getThumbnailUrl();
                                        if (thumbnailUrl3 == null) {
                                        }
                                        if (objFromMusicResponsiveListItemRenderer == null) {
                                        }
                                    }
                                }
                            } else if (musicTwoRowItemRenderer.isAlbum()) {
                                BrowseEndpoint browseEndpoint3 = navigationEndpoint12.browseEndpoint;
                                if (browseEndpoint3 != null && (str11 = browseEndpoint3.browseId) != null && overlay != null && (musicItemThumbnailOverlayRenderer4 = overlay.musicItemThumbnailOverlayRenderer) != null && (content5 = musicItemThumbnailOverlayRenderer4.content) != null && (musicPlayButtonRenderer4 = content5.musicPlayButtonRenderer) != null && (navigationEndpoint10 = musicPlayButtonRenderer4.playNavigationEndpoint) != null) {
                                    WatchEndpoint watchEndpoint9 = navigationEndpoint10.watchEndpoint;
                                    if (watchEndpoint9 == null) {
                                        watchEndpoint9 = navigationEndpoint10.watchPlaylistEndpoint;
                                    }
                                    if (watchEndpoint9 != null && (str12 = watchEndpoint9.playlistId) != null && (list13 = runs3.runs) != null && (run9 = (Run) CollectionsKt.firstOrNull(list13)) != null && (str13 = run9.text) != null) {
                                        Integer intOrNull = (runs4 == null || (list14 = runs4.runs) == null || (run10 = (Run) CollectionsKt.lastOrNull(list14)) == null || (str14 = run10.text) == null) ? null : StringsKt__StringsJVMKt.toIntOrNull(10, str14);
                                        String thumbnailUrl4 = thumbnailRenderer.getThumbnailUrl();
                                        if (thumbnailUrl4 != null) {
                                            if (list20 != null) {
                                                Iterator it3 = list20.iterator();
                                                while (true) {
                                                    if (!it3.hasNext()) {
                                                        next7 = null;
                                                        break;
                                                    }
                                                    next7 = it3.next();
                                                    Badges.MusicInlineBadgeRenderer musicInlineBadgeRenderer2 = ((Badges) next7).musicInlineBadgeRenderer;
                                                    if (Intrinsics.areEqual((musicInlineBadgeRenderer2 == null || (icon7 = musicInlineBadgeRenderer2.icon) == null) ? null : icon7.iconType, "MUSIC_EXPLICIT_BADGE")) {
                                                        break;
                                                    }
                                                }
                                                badges = (Badges) next7;
                                            } else {
                                                badges = null;
                                            }
                                            objFromMusicResponsiveListItemRenderer = new AlbumItem(str11, str12, str13, (List) null, intOrNull, thumbnailUrl4, badges != null, 4);
                                        }
                                        if (objFromMusicResponsiveListItemRenderer == null) {
                                        }
                                    }
                                }
                            } else if (musicTwoRowItemRenderer.isPlaylist()) {
                                BrowseEndpoint browseEndpoint4 = navigationEndpoint12.browseEndpoint;
                                if (browseEndpoint4 != null && (str9 = browseEndpoint4.browseId) != null) {
                                    String strRemovePrefix = StringsKt.removePrefix(str9, "VL");
                                    List list23 = runs3.runs;
                                    if (list23 != null && (run7 = (Run) CollectionsKt.firstOrNull(list23)) != null && (str10 = run7.text) != null) {
                                        List list24 = runs4 != null ? runs4.runs : null;
                                        Artist artist2 = (Artist) CollectionsKt.firstOrNull((List) PageHelper.extractArtists(list24));
                                        if (artist2 != null) {
                                            artist = artist2;
                                            thumbnailUrl2 = thumbnailRenderer.getThumbnailUrl();
                                            if (thumbnailUrl2 == null && overlay != null && (musicItemThumbnailOverlayRenderer3 = overlay.musicItemThumbnailOverlayRenderer) != null && (content4 = musicItemThumbnailOverlayRenderer3.content) != null && (musicPlayButtonRenderer3 = content4.musicPlayButtonRenderer) != null && (navigationEndpoint7 = musicPlayButtonRenderer3.playNavigationEndpoint) != null && (watchEndpoint5 = navigationEndpoint7.watchPlaylistEndpoint) != null && menu != null && (menuRenderer4 = menu.menuRenderer) != null && (list11 = menuRenderer4.items) != null) {
                                                it = list11.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        next5 = null;
                                                        break;
                                                    }
                                                    next5 = it.next();
                                                    Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer6 = ((Menu.MenuRenderer.Item) next5).menuNavigationItemRenderer;
                                                    if (Intrinsics.areEqual((menuNavigationItemRenderer6 == null || (icon6 = menuNavigationItemRenderer6.icon) == null) ? null : icon6.iconType, "MUSIC_SHUFFLE")) {
                                                        break;
                                                    }
                                                }
                                                item = (Menu.MenuRenderer.Item) next5;
                                                if (item == null && (menuNavigationItemRenderer4 = item.menuNavigationItemRenderer) != null && (navigationEndpoint8 = menuNavigationItemRenderer4.navigationEndpoint) != null && (watchEndpoint6 = navigationEndpoint8.watchPlaylistEndpoint) != null) {
                                                    Iterator it4 = list11.iterator();
                                                    while (true) {
                                                        if (!it4.hasNext()) {
                                                            next6 = null;
                                                            break;
                                                        }
                                                        next6 = it4.next();
                                                        Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer7 = ((Menu.MenuRenderer.Item) next6).menuNavigationItemRenderer;
                                                        if (Intrinsics.areEqual((menuNavigationItemRenderer7 == null || (icon5 = menuNavigationItemRenderer7.icon) == null) ? null : icon5.iconType, "MIX")) {
                                                            break;
                                                        }
                                                    }
                                                    Menu.MenuRenderer.Item item2 = (Menu.MenuRenderer.Item) next6;
                                                    if (item2 != null && (menuNavigationItemRenderer5 = item2.menuNavigationItemRenderer) != null && (navigationEndpoint9 = menuNavigationItemRenderer5.navigationEndpoint) != null && (watchEndpoint7 = navigationEndpoint9.watchPlaylistEndpoint) != null) {
                                                        objFromMusicResponsiveListItemRenderer = new PlaylistItem(strRemovePrefix, str10, artist, (String) null, thumbnailUrl2, watchEndpoint5, watchEndpoint6, watchEndpoint7, false, (String) null, (String) null, 3840);
                                                    }
                                                    if (objFromMusicResponsiveListItemRenderer == null) {
                                                    }
                                                }
                                            }
                                        } else {
                                            if (list24 != null && (list12 = (List) CollectionsKt.firstOrNull((List) CharsKt.splitBySeparator(list24))) != null && (run8 = (Run) CollectionsKt.firstOrNull(list12)) != null) {
                                                if (run8.navigationEndpoint != null || StringsKt.isBlank(run8.text)) {
                                                    run8 = null;
                                                }
                                                if (run8 != null) {
                                                    artist2 = new Artist(StringsKt.trim(run8.text).toString(), null);
                                                    artist = artist2;
                                                    thumbnailUrl2 = thumbnailRenderer.getThumbnailUrl();
                                                    if (thumbnailUrl2 == null) {
                                                        it = list11.iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                            }
                                                        }
                                                        item = (Menu.MenuRenderer.Item) next5;
                                                        if (item == null) {
                                                            objFromMusicResponsiveListItemRenderer = null;
                                                            if (objFromMusicResponsiveListItemRenderer == null) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            artist = null;
                                            thumbnailUrl2 = thumbnailRenderer.getThumbnailUrl();
                                            if (thumbnailUrl2 == null) {
                                            }
                                        }
                                    }
                                }
                            } else if (musicTwoRowItemRenderer.isArtist()) {
                                BrowseEndpoint browseEndpoint5 = navigationEndpoint12.browseEndpoint;
                                if (browseEndpoint5 != null && (str6 = browseEndpoint5.browseId) != null && (list7 = runs3.runs) != null && (run6 = (Run) CollectionsKt.lastOrNull(list7)) != null && (str7 = run6.text) != null && (thumbnailUrl = thumbnailRenderer.getThumbnailUrl()) != null) {
                                    if (menu == null || (menuRenderer3 = menu.menuRenderer) == null || (list9 = menuRenderer3.items) == null) {
                                        str8 = null;
                                        if (menu == null && (menuRenderer2 = menu.menuRenderer) != null && (list8 = menuRenderer2.items) != null) {
                                            Iterator it5 = list8.iterator();
                                            while (true) {
                                                if (!it5.hasNext()) {
                                                    next2 = null;
                                                    break;
                                                }
                                                next2 = it5.next();
                                                Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer8 = ((Menu.MenuRenderer.Item) next2).menuNavigationItemRenderer;
                                                if (Intrinsics.areEqual((menuNavigationItemRenderer8 == null || (icon3 = menuNavigationItemRenderer8.icon) == null) ? null : icon3.iconType, "MUSIC_SHUFFLE")) {
                                                    break;
                                                }
                                            }
                                            Menu.MenuRenderer.Item item3 = (Menu.MenuRenderer.Item) next2;
                                            if (item3 != null && (menuNavigationItemRenderer2 = item3.menuNavigationItemRenderer) != null && (navigationEndpoint5 = menuNavigationItemRenderer2.navigationEndpoint) != null && (watchEndpoint3 = navigationEndpoint5.watchPlaylistEndpoint) != null) {
                                                Iterator it6 = list8.iterator();
                                                while (true) {
                                                    if (!it6.hasNext()) {
                                                        next3 = null;
                                                        break;
                                                    }
                                                    next3 = it6.next();
                                                    Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer9 = ((Menu.MenuRenderer.Item) next3).menuNavigationItemRenderer;
                                                    if (Intrinsics.areEqual((menuNavigationItemRenderer9 == null || (icon2 = menuNavigationItemRenderer9.icon) == null) ? null : icon2.iconType, "MIX")) {
                                                        break;
                                                    }
                                                }
                                                Menu.MenuRenderer.Item item4 = (Menu.MenuRenderer.Item) next3;
                                                if (item4 != null && (menuNavigationItemRenderer3 = item4.menuNavigationItemRenderer) != null && (navigationEndpoint6 = menuNavigationItemRenderer3.navigationEndpoint) != null && (watchEndpoint4 = navigationEndpoint6.watchPlaylistEndpoint) != null) {
                                                    objFromMusicResponsiveListItemRenderer = new ArtistItem(str6, str7, thumbnailUrl, str8, (WatchEndpoint) null, watchEndpoint3, watchEndpoint4, 144);
                                                }
                                                if (objFromMusicResponsiveListItemRenderer == null) {
                                                }
                                            }
                                        }
                                    } else {
                                        Iterator it7 = list9.iterator();
                                        while (true) {
                                            if (!it7.hasNext()) {
                                                next4 = null;
                                                break;
                                            }
                                            next4 = it7.next();
                                            Menu.MenuRenderer.Item.ToggleMenuServiceRenderer toggleMenuServiceRenderer2 = ((Menu.MenuRenderer.Item) next4).toggleMenuServiceItemRenderer;
                                            if (Intrinsics.areEqual((toggleMenuServiceRenderer2 == null || (icon4 = toggleMenuServiceRenderer2.defaultIcon) == null) ? null : icon4.iconType, "SUBSCRIBE")) {
                                                break;
                                            }
                                        }
                                        Menu.MenuRenderer.Item item5 = (Menu.MenuRenderer.Item) next4;
                                        if (item5 != null && (toggleMenuServiceRenderer = item5.toggleMenuServiceItemRenderer) != null && (defaultServiceEndpoint = toggleMenuServiceRenderer.defaultServiceEndpoint) != null && (subscribeEndpoint = defaultServiceEndpoint.subscribeEndpoint) != null && (list10 = subscribeEndpoint.channelIds) != null) {
                                            str8 = (String) CollectionsKt.firstOrNull(list10);
                                        }
                                        if (menu == null) {
                                            objFromMusicResponsiveListItemRenderer = null;
                                            if (objFromMusicResponsiveListItemRenderer == null) {
                                            }
                                        }
                                    }
                                }
                            } else if (!musicTwoRowItemRenderer.isEpisode()) {
                                if (musicTwoRowItemRenderer.isPodcast() && (browseEndpoint = navigationEndpoint12.browseEndpoint) != null && (str2 = browseEndpoint.browseId) != null && (list2 = runs3.runs) != null && (run2 = (Run) CollectionsKt.firstOrNull(list2)) != null && (str3 = run2.text) != null) {
                                    Artist artist3 = (Artist) CollectionsKt.firstOrNull(PodcastPage.Companion.extractPodcastByline(runs4 != null ? runs4.runs : null));
                                    String str19 = (runs4 == null || (list4 = runs4.runs) == null || (run3 = (Run) CollectionsKt.lastOrNull(list4)) == null) ? null : run3.text;
                                    String thumbnailUrl5 = thumbnailRenderer.getThumbnailUrl();
                                    WatchEndpoint watchEndpoint10 = (overlay == null || (musicItemThumbnailOverlayRenderer = overlay.musicItemThumbnailOverlayRenderer) == null || (content2 = musicItemThumbnailOverlayRenderer.content) == null || (musicPlayButtonRenderer = content2.musicPlayButtonRenderer) == null || (navigationEndpoint3 = musicPlayButtonRenderer.playNavigationEndpoint) == null) ? null : navigationEndpoint3.watchPlaylistEndpoint;
                                    if (menu == null || (menuRenderer = menu.menuRenderer) == null || (list3 = menuRenderer.items) == null) {
                                        watchEndpoint = null;
                                        objFromMusicResponsiveListItemRenderer = new PodcastItem(str2, str3, artist3, str19, thumbnailUrl5, watchEndpoint10, watchEndpoint, null, null, null, 896);
                                    } else {
                                        Iterator it8 = list3.iterator();
                                        while (true) {
                                            if (!it8.hasNext()) {
                                                next = null;
                                                break;
                                            }
                                            next = it8.next();
                                            Menu.MenuRenderer.Item.MenuNavigationItemRenderer menuNavigationItemRenderer10 = ((Menu.MenuRenderer.Item) next).menuNavigationItemRenderer;
                                            if (Intrinsics.areEqual((menuNavigationItemRenderer10 == null || (icon = menuNavigationItemRenderer10.icon) == null) ? null : icon.iconType, "MUSIC_SHUFFLE")) {
                                                break;
                                            }
                                        }
                                        Menu.MenuRenderer.Item item6 = (Menu.MenuRenderer.Item) next;
                                        if (item6 != null && (menuNavigationItemRenderer = item6.menuNavigationItemRenderer) != null && (navigationEndpoint2 = menuNavigationItemRenderer.navigationEndpoint) != null) {
                                            watchEndpoint = navigationEndpoint2.watchPlaylistEndpoint;
                                        }
                                        objFromMusicResponsiveListItemRenderer = new PodcastItem(str2, str3, artist3, str19, thumbnailUrl5, watchEndpoint10, watchEndpoint, null, null, null, 896);
                                    }
                                }
                                if (objFromMusicResponsiveListItemRenderer == null) {
                                }
                            } else if (overlay != null && (musicItemThumbnailOverlayRenderer2 = overlay.musicItemThumbnailOverlayRenderer) != null && (content3 = musicItemThumbnailOverlayRenderer2.content) != null && (musicPlayButtonRenderer2 = content3.musicPlayButtonRenderer) != null && (navigationEndpoint4 = musicPlayButtonRenderer2.playNavigationEndpoint) != null && (watchEndpoint2 = navigationEndpoint4.watchEndpoint) != null && (str4 = watchEndpoint2.videoId) != null && (list5 = runs3.runs) != null && (run4 = (Run) CollectionsKt.firstOrNull(list5)) != null && (str5 = run4.text) != null) {
                                Artist artist4 = (Artist) CollectionsKt.firstOrNull(PodcastPage.Companion.extractPodcastByline(runs4 != null ? runs4.runs : null));
                                String thumbnailUrl6 = thumbnailRenderer.getThumbnailUrl();
                                if (thumbnailUrl6 != null) {
                                    objFromMusicResponsiveListItemRenderer = new EpisodeItem(str4, str5, artist4, null, null, (runs4 == null || (list6 = runs4.runs) == null || (run5 = (Run) CollectionsKt.lastOrNull(list6)) == null) ? null : run5.text, thumbnailUrl6, false, new WatchEndpoint(62, str4, null, null), null, null, 7832);
                                }
                                if (objFromMusicResponsiveListItemRenderer == null) {
                                }
                            }
                        }
                        Object obj2 = objFromMusicResponsiveListItemRenderer;
                        if (obj2 != null) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        arrayList2 = null;
                    }
                    if (arrayList2 != null) {
                        Button button = header.musicCarouselShelfBasicHeaderRenderer.moreContentButton;
                        if (button != null && (buttonRenderer = button.buttonRenderer) != null && (navigationEndpoint = buttonRenderer.navigationEndpoint) != null) {
                            browseEndpoint2 = navigationEndpoint.browseEndpoint;
                        }
                        return new ArtistSection(str, arrayList2, browseEndpoint2);
                    }
                }
            }
            return null;
        }
    }

    public ArtistPage(ArtistItem artistItem, List list, String str, String str2, String str3, List list2, boolean z) {
        this.artist = artistItem;
        this.sections = list;
        this.description = str;
        this.subscriberCountText = str2;
        this.monthlyListenerCount = str3;
        this.descriptionRuns = list2;
        this.isSubscribed = z;
    }

    public static ArtistPage copy$default(ArtistPage artistPage, List list) {
        ArtistItem artistItem = artistPage.artist;
        String str = artistPage.description;
        String str2 = artistPage.subscriberCountText;
        String str3 = artistPage.monthlyListenerCount;
        List list2 = artistPage.descriptionRuns;
        boolean z = artistPage.isSubscribed;
        artistPage.getClass();
        list.getClass();
        return new ArtistPage(artistItem, list, str, str2, str3, list2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ArtistPage)) {
            return false;
        }
        ArtistPage artistPage = (ArtistPage) obj;
        return this.artist.equals(artistPage.artist) && this.sections.equals(artistPage.sections) && Intrinsics.areEqual(this.description, artistPage.description) && Intrinsics.areEqual(this.subscriberCountText, artistPage.subscriberCountText) && Intrinsics.areEqual(this.monthlyListenerCount, artistPage.monthlyListenerCount) && Intrinsics.areEqual(this.descriptionRuns, artistPage.descriptionRuns) && this.isSubscribed == artistPage.isSubscribed;
    }

    public final int hashCode() {
        int iM = Fragment$5$$ExternalSyntheticOutline0.m(this.artist.hashCode() * 31, 31, this.sections);
        String str = this.description;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subscriberCountText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.monthlyListenerCount;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List list = this.descriptionRuns;
        return Boolean.hashCode(this.isSubscribed) + ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArtistPage(artist=");
        sb.append(this.artist);
        sb.append(", sections=");
        sb.append(this.sections);
        sb.append(", description=");
        IntIntPair$$ExternalSyntheticOutline0.m6m(sb, this.description, ", subscriberCountText=", this.subscriberCountText, ", monthlyListenerCount=");
        sb.append(this.monthlyListenerCount);
        sb.append(", descriptionRuns=");
        sb.append(this.descriptionRuns);
        sb.append(", isSubscribed=");
        return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.isSubscribed, ")");
    }
}
