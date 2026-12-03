package com.metrolist.innertube.pages;

import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.metrolist.innertube.YouTube$$ExternalSyntheticLambda2;
import com.metrolist.innertube.models.Album;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.Artist;
import com.metrolist.innertube.models.ArtistItem;
import com.metrolist.innertube.models.Badges;
import com.metrolist.innertube.models.BrowseEndpoint;
import com.metrolist.innertube.models.Button;
import com.metrolist.innertube.models.Icon;
import com.metrolist.innertube.models.MusicCardShelfRenderer;
import com.metrolist.innertube.models.NavigationEndpoint;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.PodcastItem;
import com.metrolist.innertube.models.Run;
import com.metrolist.innertube.models.Runs;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.ThumbnailRenderer;
import com.metrolist.innertube.models.WatchEndpoint;
import com.metrolist.innertube.models.YTItem;
import com.metrolist.innertube.pages.PodcastPage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SearchSummaryPage {
    public final List summaries;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public abstract class Companion {
        /* JADX WARN: Removed duplicated region for block: B:179:0x0238  */
        /* JADX WARN: Removed duplicated region for block: B:217:0x02c2  */
        /* JADX WARN: Removed duplicated region for block: B:257:0x033b  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00ad  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static YTItem fromMusicCardShelfRenderer(MusicCardShelfRenderer musicCardShelfRenderer) throws IOException {
            MusicCardShelfRenderer.Header.MusicCardShelfHeaderBasicRenderer musicCardShelfHeaderBasicRenderer;
            Runs runs;
            List list;
            Object next;
            Object next2;
            Button.ButtonRenderer buttonRenderer;
            NavigationEndpoint navigationEndpoint;
            Button.ButtonRenderer buttonRenderer2;
            NavigationEndpoint navigationEndpoint2;
            MusicCardShelfRenderer.Header.MusicCardShelfHeaderBasicRenderer musicCardShelfHeaderBasicRenderer2;
            Runs runs2;
            List list2;
            Artist artist;
            String thumbnailUrl;
            Object next3;
            Button.ButtonRenderer buttonRenderer3;
            NavigationEndpoint navigationEndpoint3;
            WatchEndpoint watchEndpoint;
            Object next4;
            Button.ButtonRenderer buttonRenderer4;
            NavigationEndpoint navigationEndpoint4;
            WatchEndpoint watchEndpoint2;
            List list3;
            Run run;
            BrowseEndpoint.BrowseEndpointContextSupportedConfigs.BrowseEndpointContextMusicConfig browseEndpointContextMusicConfig;
            Button.ButtonRenderer buttonRenderer5;
            NavigationEndpoint navigationEndpoint5;
            String str;
            List list4;
            Run run2;
            String str2;
            Icon icon;
            BrowseEndpoint.BrowseEndpointContextSupportedConfigs.BrowseEndpointContextMusicConfig browseEndpointContextMusicConfig2;
            BrowseEndpoint.BrowseEndpointContextSupportedConfigs.BrowseEndpointContextMusicConfig browseEndpointContextMusicConfig3;
            Run run3;
            String str3;
            String thumbnailUrl2;
            Object next5;
            Button.ButtonRenderer buttonRenderer6;
            NavigationEndpoint navigationEndpoint6;
            WatchEndpoint watchEndpoint3;
            Object next6;
            Button.ButtonRenderer buttonRenderer7;
            NavigationEndpoint navigationEndpoint7;
            WatchEndpoint watchEndpoint4;
            List list5;
            Run run4;
            String str4;
            Album album;
            String thumbnailUrl3;
            Icon icon2;
            List list6;
            Run run5;
            String str5;
            List list7;
            Run run6;
            BrowseEndpoint browseEndpoint;
            musicCardShelfRenderer.getClass();
            MusicCardShelfRenderer.Header header = musicCardShelfRenderer.header;
            List list8 = musicCardShelfRenderer.subtitleBadges;
            Runs runs3 = musicCardShelfRenderer.title;
            ThumbnailRenderer thumbnailRenderer = musicCardShelfRenderer.thumbnail;
            List list9 = musicCardShelfRenderer.buttons;
            NavigationEndpoint navigationEndpoint8 = musicCardShelfRenderer.onTap;
            Runs runs4 = musicCardShelfRenderer.subtitle;
            List list10 = runs4.runs;
            List list11 = runs4.runs;
            WatchEndpoint watchEndpoint5 = null;
            Object obj = null;
            Badges badges = null;
            Object obj2 = null;
            Badges badges2 = null;
            watchEndpoint5 = null;
            watchEndpoint5 = null;
            ArrayList arrayListSplitBySeparator = list10 != null ? CharsKt.splitBySeparator(list10) : null;
            WatchEndpoint watchEndpoint6 = navigationEndpoint8.watchEndpoint;
            BrowseEndpoint browseEndpoint2 = navigationEndpoint8.browseEndpoint;
            if (watchEndpoint6 != null) {
                String str6 = watchEndpoint6.videoId;
                if (str6 != null && (list5 = runs3.runs) != null && (run4 = (Run) CollectionsKt.firstOrNull(list5)) != null && (str4 = run4.text) != null) {
                    Set set = PageHelper.LIBRARY_ADD_ICONS;
                    ArrayList arrayListExtractArtists = PageHelper.extractArtists(list11);
                    if (arrayListSplitBySeparator == null || (list7 = (List) CollectionsKt.getOrNull(2, arrayListSplitBySeparator)) == null || (run6 = (Run) CollectionsKt.firstOrNull(list7)) == null) {
                        album = null;
                        Integer numM1883parseTime = (arrayListSplitBySeparator != null || (list6 = (List) CollectionsKt.lastOrNull(arrayListSplitBySeparator)) == null || (run5 = (Run) CollectionsKt.firstOrNull(list6)) == null || (str5 = run5.text) == null) ? null : StringsKt__IndentKt.m1883parseTime(str5);
                        String musicVideoType = navigationEndpoint8.getMusicVideoType();
                        thumbnailUrl3 = thumbnailRenderer.getThumbnailUrl();
                        if (thumbnailUrl3 != null) {
                            if (list8 != null) {
                                Iterator it = list8.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next7 = it.next();
                                    Badges.MusicInlineBadgeRenderer musicInlineBadgeRenderer = ((Badges) next7).musicInlineBadgeRenderer;
                                    if (Intrinsics.areEqual((musicInlineBadgeRenderer == null || (icon2 = musicInlineBadgeRenderer.icon) == null) ? null : icon2.iconType, "MUSIC_EXPLICIT_BADGE")) {
                                        obj = next7;
                                        break;
                                    }
                                }
                                badges = (Badges) obj;
                            }
                            return new SongItem(str6, str4, arrayListExtractArtists, album, numM1883parseTime, musicVideoType, null, null, thumbnailUrl3, badges != null, null, null, null, null, null, false, null, 130240);
                        }
                    } else {
                        NavigationEndpoint navigationEndpoint9 = run6.navigationEndpoint;
                        if ((navigationEndpoint9 != null ? navigationEndpoint9.browseEndpoint : null) == null) {
                            run6 = null;
                        }
                        if (run6 != null) {
                            String str7 = run6.text;
                            NavigationEndpoint navigationEndpoint10 = run6.navigationEndpoint;
                            String str8 = (navigationEndpoint10 == null || (browseEndpoint = navigationEndpoint10.browseEndpoint) == null) ? null : browseEndpoint.browseId;
                            str8.getClass();
                            album = new Album(str7, str8);
                        }
                        if (arrayListSplitBySeparator != null) {
                            String musicVideoType2 = navigationEndpoint8.getMusicVideoType();
                            thumbnailUrl3 = thumbnailRenderer.getThumbnailUrl();
                            if (thumbnailUrl3 != null) {
                            }
                        }
                    }
                }
            } else if (browseEndpoint2 != null && browseEndpoint2.isArtistEndpoint()) {
                String str9 = browseEndpoint2.browseId;
                List list12 = runs3.runs;
                if (list12 != null && (run3 = (Run) CollectionsKt.firstOrNull(list12)) != null && (str3 = run3.text) != null && (thumbnailUrl2 = thumbnailRenderer.getThumbnailUrl()) != null) {
                    Iterator it2 = list9.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next5 = null;
                            break;
                        }
                        next5 = it2.next();
                        Icon icon3 = ((Button) next5).buttonRenderer.icon;
                        if (Intrinsics.areEqual(icon3 != null ? icon3.iconType : null, "MUSIC_SHUFFLE")) {
                            break;
                        }
                    }
                    Button button = (Button) next5;
                    if (button != null && (buttonRenderer6 = button.buttonRenderer) != null && (navigationEndpoint6 = buttonRenderer6.command) != null && (watchEndpoint3 = navigationEndpoint6.watchPlaylistEndpoint) != null) {
                        Iterator it3 = list9.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                next6 = null;
                                break;
                            }
                            next6 = it3.next();
                            Icon icon4 = ((Button) next6).buttonRenderer.icon;
                            if (Intrinsics.areEqual(icon4 != null ? icon4.iconType : null, "MIX")) {
                                break;
                            }
                        }
                        Button button2 = (Button) next6;
                        if (button2 != null && (buttonRenderer7 = button2.buttonRenderer) != null && (navigationEndpoint7 = buttonRenderer7.command) != null && (watchEndpoint4 = navigationEndpoint7.watchPlaylistEndpoint) != null) {
                            return new ArtistItem(str9, str3, thumbnailUrl2, (String) null, (WatchEndpoint) null, watchEndpoint3, watchEndpoint4, 152);
                        }
                    }
                }
            } else if (browseEndpoint2 != null) {
                BrowseEndpoint.BrowseEndpointContextSupportedConfigs browseEndpointContextSupportedConfigs = browseEndpoint2.browseEndpointContextSupportedConfigs;
                if (!Intrinsics.areEqual((browseEndpointContextSupportedConfigs == null || (browseEndpointContextMusicConfig3 = browseEndpointContextSupportedConfigs.browseEndpointContextMusicConfig) == null) ? null : browseEndpointContextMusicConfig3.pageType, "MUSIC_PAGE_TYPE_ALBUM")) {
                    if (Intrinsics.areEqual((browseEndpointContextSupportedConfigs == null || (browseEndpointContextMusicConfig2 = browseEndpointContextSupportedConfigs.browseEndpointContextMusicConfig) == null) ? null : browseEndpointContextMusicConfig2.pageType, "MUSIC_PAGE_TYPE_AUDIOBOOK")) {
                    }
                }
                String str10 = browseEndpoint2.browseId;
                Button button3 = (Button) CollectionsKt.firstOrNull(list9);
                if (button3 != null && (buttonRenderer5 = button3.buttonRenderer) != null && (navigationEndpoint5 = buttonRenderer5.command) != null) {
                    WatchEndpoint watchEndpoint7 = navigationEndpoint5.watchEndpoint;
                    if (watchEndpoint7 == null) {
                        watchEndpoint7 = navigationEndpoint5.watchPlaylistEndpoint;
                    }
                    if (watchEndpoint7 != null && (str = watchEndpoint7.playlistId) != null && (list4 = runs3.runs) != null && (run2 = (Run) CollectionsKt.firstOrNull(list4)) != null && (str2 = run2.text) != null) {
                        Set set2 = PageHelper.LIBRARY_ADD_ICONS;
                        ArrayList arrayListExtractArtists2 = PageHelper.extractArtists(list11);
                        String thumbnailUrl4 = thumbnailRenderer.getThumbnailUrl();
                        if (thumbnailUrl4 != null) {
                            if (list8 != null) {
                                Iterator it4 = list8.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    Object next8 = it4.next();
                                    Badges.MusicInlineBadgeRenderer musicInlineBadgeRenderer2 = ((Badges) next8).musicInlineBadgeRenderer;
                                    if (Intrinsics.areEqual((musicInlineBadgeRenderer2 == null || (icon = musicInlineBadgeRenderer2.icon) == null) ? null : icon.iconType, "MUSIC_EXPLICIT_BADGE")) {
                                        obj2 = next8;
                                        break;
                                    }
                                }
                                badges2 = (Badges) obj2;
                            }
                            return new AlbumItem(str10, str, str2, arrayListExtractArtists2, (Integer) null, thumbnailUrl4, badges2 != null, 4);
                        }
                    }
                }
            } else if (browseEndpoint2 != null) {
                BrowseEndpoint.BrowseEndpointContextSupportedConfigs browseEndpointContextSupportedConfigs2 = browseEndpoint2.browseEndpointContextSupportedConfigs;
                if (Intrinsics.areEqual((browseEndpointContextSupportedConfigs2 == null || (browseEndpointContextMusicConfig = browseEndpointContextSupportedConfigs2.browseEndpointContextMusicConfig) == null) ? null : browseEndpointContextMusicConfig.pageType, "MUSIC_PAGE_TYPE_PLAYLIST")) {
                    String strRemovePrefix = StringsKt.removePrefix(browseEndpoint2.browseId, "VL");
                    if (header != null && (musicCardShelfHeaderBasicRenderer2 = header.musicCardShelfHeaderBasicRenderer) != null && (runs2 = musicCardShelfHeaderBasicRenderer2.title) != null && (list2 = runs2.runs) != null) {
                        String strJoinToString$default = CollectionsKt.joinToString$default(list2, "", null, null, new YouTube$$ExternalSyntheticLambda2((byte) 6), 30);
                        Artist artist2 = (Artist) CollectionsKt.firstOrNull((List) PageHelper.extractArtists(list11));
                        if (artist2 != null) {
                            artist = artist2;
                            thumbnailUrl = thumbnailRenderer.getThumbnailUrl();
                            if (thumbnailUrl != null) {
                                Iterator it5 = list9.iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        next3 = null;
                                        break;
                                    }
                                    next3 = it5.next();
                                    Icon icon5 = ((Button) next3).buttonRenderer.icon;
                                    if (Intrinsics.areEqual(icon5 != null ? icon5.iconType : null, "PLAY_ARROW")) {
                                        break;
                                    }
                                }
                                Button button4 = (Button) next3;
                                if (button4 != null && (buttonRenderer3 = button4.buttonRenderer) != null && (navigationEndpoint3 = buttonRenderer3.command) != null && (watchEndpoint = navigationEndpoint3.watchPlaylistEndpoint) != null) {
                                    Iterator it6 = list9.iterator();
                                    while (true) {
                                        if (!it6.hasNext()) {
                                            next4 = null;
                                            break;
                                        }
                                        next4 = it6.next();
                                        Icon icon6 = ((Button) next4).buttonRenderer.icon;
                                        if (Intrinsics.areEqual(icon6 != null ? icon6.iconType : null, "MUSIC_SHUFFLE")) {
                                            break;
                                        }
                                    }
                                    Button button5 = (Button) next4;
                                    if (button5 != null && (buttonRenderer4 = button5.buttonRenderer) != null && (navigationEndpoint4 = buttonRenderer4.command) != null && (watchEndpoint2 = navigationEndpoint4.watchPlaylistEndpoint) != null) {
                                        return new PlaylistItem(strRemovePrefix, strJoinToString$default, artist, (String) null, thumbnailUrl, watchEndpoint, watchEndpoint2, (WatchEndpoint) null, false, (String) null, (String) null, 3840);
                                    }
                                }
                            }
                        } else {
                            if (list11 != null && (list3 = (List) CollectionsKt.firstOrNull((List) CharsKt.splitBySeparator(list11))) != null && (run = (Run) CollectionsKt.firstOrNull(list3)) != null) {
                                if (run.navigationEndpoint != null || StringsKt.isBlank(run.text)) {
                                    run = null;
                                }
                                if (run != null) {
                                    artist2 = new Artist(StringsKt.trim(run.text).toString(), null);
                                    artist = artist2;
                                    thumbnailUrl = thumbnailRenderer.getThumbnailUrl();
                                    if (thumbnailUrl != null) {
                                    }
                                }
                            }
                            artist = null;
                            thumbnailUrl = thumbnailRenderer.getThumbnailUrl();
                            if (thumbnailUrl != null) {
                            }
                        }
                    }
                }
            } else if (browseEndpoint2 != null && browseEndpoint2.isPodcastEndpoint()) {
                String str11 = browseEndpoint2.browseId;
                if (header != null && (musicCardShelfHeaderBasicRenderer = header.musicCardShelfHeaderBasicRenderer) != null && (runs = musicCardShelfHeaderBasicRenderer.title) != null && (list = runs.runs) != null) {
                    String strJoinToString$default2 = CollectionsKt.joinToString$default(list, "", null, null, new YouTube$$ExternalSyntheticLambda2((byte) 7), 30);
                    Artist artist3 = (Artist) CollectionsKt.firstOrNull(PodcastPage.Companion.extractPodcastByline(list11));
                    String thumbnailUrl5 = thumbnailRenderer.getThumbnailUrl();
                    if (thumbnailUrl5 != null) {
                        Iterator it7 = list9.iterator();
                        while (true) {
                            if (!it7.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it7.next();
                            Icon icon7 = ((Button) next).buttonRenderer.icon;
                            if (Intrinsics.areEqual(icon7 != null ? icon7.iconType : null, "PLAY_ARROW")) {
                                break;
                            }
                        }
                        Button button6 = (Button) next;
                        WatchEndpoint watchEndpoint8 = (button6 == null || (buttonRenderer2 = button6.buttonRenderer) == null || (navigationEndpoint2 = buttonRenderer2.command) == null) ? null : navigationEndpoint2.watchPlaylistEndpoint;
                        Iterator it8 = list9.iterator();
                        while (true) {
                            if (!it8.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it8.next();
                            Icon icon8 = ((Button) next2).buttonRenderer.icon;
                            if (Intrinsics.areEqual(icon8 != null ? icon8.iconType : null, "MUSIC_SHUFFLE")) {
                                break;
                            }
                        }
                        Button button7 = (Button) next2;
                        if (button7 != null && (buttonRenderer = button7.buttonRenderer) != null && (navigationEndpoint = buttonRenderer.command) != null) {
                            watchEndpoint5 = navigationEndpoint.watchPlaylistEndpoint;
                        }
                        return new PodcastItem(str11, strJoinToString$default2, artist3, null, thumbnailUrl5, watchEndpoint8, watchEndpoint5, null, null, null, 896);
                    }
                }
            }
            return null;
        }
    }

    public SearchSummaryPage(List list) {
        this.summaries = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SearchSummaryPage) && this.summaries.equals(((SearchSummaryPage) obj).summaries);
    }

    public final int hashCode() {
        return this.summaries.hashCode();
    }

    public final String toString() {
        return Fragment$5$$ExternalSyntheticOutline0.m("SearchSummaryPage(summaries=", ")", this.summaries);
    }
}
