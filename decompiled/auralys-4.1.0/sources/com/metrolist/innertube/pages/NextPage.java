package com.metrolist.innertube.pages;

import com.metrolist.innertube.models.Album;
import com.metrolist.innertube.models.Badges;
import com.metrolist.innertube.models.BrowseEndpoint;
import com.metrolist.innertube.models.Icon;
import com.metrolist.innertube.models.Menu;
import com.metrolist.innertube.models.NavigationEndpoint;
import com.metrolist.innertube.models.PlaylistPanelVideoRenderer;
import com.metrolist.innertube.models.Run;
import com.metrolist.innertube.models.Runs;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.Thumbnail;
import com.metrolist.innertube.models.WatchEndpoint;
import com.metrolist.innertube.pages.PageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class NextPage {
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036 A[PHI: r6
      0x0036: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v21 java.lang.String) binds: [B:13:0x0028, B:18:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SongItem fromPlaylistPanelVideoRenderer(PlaylistPanelVideoRenderer playlistPanelVideoRenderer) {
        List list;
        List list2;
        Run run;
        String str;
        Album album;
        Runs runs;
        List list3;
        Run run2;
        String str2;
        Integer numM1883parseTime;
        String musicVideoType;
        Thumbnail thumbnail;
        String str3;
        List list4;
        Icon icon;
        Run run3;
        BrowseEndpoint browseEndpoint;
        Menu.MenuRenderer menuRenderer;
        playlistPanelVideoRenderer.getClass();
        NavigationEndpoint navigationEndpoint = playlistPanelVideoRenderer.navigationEndpoint;
        Runs runs2 = playlistPanelVideoRenderer.longBylineText;
        Object obj = null;
        if (runs2 != null && (list = runs2.runs) != null) {
            ArrayList arrayListSplitBySeparator = CharsKt.splitBySeparator(list);
            Set set = PageHelper.LIBRARY_ADD_ICONS;
            Menu menu = playlistPanelVideoRenderer.menu;
            PageHelper.LibraryFeedbackTokens libraryFeedbackTokensExtractLibraryTokensFromMenuItems = PageHelper.extractLibraryTokensFromMenuItems((menu == null || (menuRenderer = menu.menuRenderer) == null) ? null : menuRenderer.items);
            String str4 = playlistPanelVideoRenderer.videoId;
            if (str4 != null) {
                String str5 = str4;
                Runs runs3 = playlistPanelVideoRenderer.title;
                if (runs3 != null && (list2 = runs3.runs) != null && (run = (Run) CollectionsKt.firstOrNull(list2)) != null && (str = run.text) != null) {
                    ArrayList arrayListExtractArtists = PageHelper.extractArtists(list);
                    List list5 = (List) CollectionsKt.getOrNull(1, arrayListSplitBySeparator);
                    if (list5 == null || (run3 = (Run) CollectionsKt.firstOrNull(list5)) == null) {
                        album = null;
                        runs = playlistPanelVideoRenderer.lengthText;
                        if (runs != null && (list3 = runs.runs) != null && (run2 = (Run) CollectionsKt.firstOrNull(list3)) != null && (str2 = run2.text) != null && (numM1883parseTime = StringsKt__IndentKt.m1883parseTime(str2)) != null) {
                            musicVideoType = navigationEndpoint.getMusicVideoType();
                            thumbnail = (Thumbnail) CollectionsKt.lastOrNull(playlistPanelVideoRenderer.thumbnail.thumbnails);
                            if (thumbnail != null && (str3 = thumbnail.url) != null) {
                                list4 = playlistPanelVideoRenderer.badges;
                                if (list4 != null) {
                                    Iterator it = list4.iterator();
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
                                return new SongItem(str5, str, arrayListExtractArtists, album, numM1883parseTime, musicVideoType, null, null, str3, obj != null, null, null, libraryFeedbackTokensExtractLibraryTokensFromMenuItems.addToken, libraryFeedbackTokensExtractLibraryTokensFromMenuItems.removeToken, null, false, null, 117952);
                            }
                        }
                    } else {
                        NavigationEndpoint navigationEndpoint2 = run3.navigationEndpoint;
                        if ((navigationEndpoint2 != null ? navigationEndpoint2.browseEndpoint : null) == null) {
                            run3 = null;
                        }
                        if (run3 != null) {
                            String str6 = run3.text;
                            NavigationEndpoint navigationEndpoint3 = run3.navigationEndpoint;
                            String str7 = (navigationEndpoint3 == null || (browseEndpoint = navigationEndpoint3.browseEndpoint) == null) ? null : browseEndpoint.browseId;
                            str7.getClass();
                            album = new Album(str6, str7);
                        }
                        runs = playlistPanelVideoRenderer.lengthText;
                        if (runs != null) {
                            musicVideoType = navigationEndpoint.getMusicVideoType();
                            thumbnail = (Thumbnail) CollectionsKt.lastOrNull(playlistPanelVideoRenderer.thumbnail.thumbnails);
                            if (thumbnail != null) {
                                list4 = playlistPanelVideoRenderer.badges;
                                if (list4 != null) {
                                }
                                return new SongItem(str5, str, arrayListExtractArtists, album, numM1883parseTime, musicVideoType, null, null, str3, obj != null, null, null, libraryFeedbackTokensExtractLibraryTokensFromMenuItems.addToken, libraryFeedbackTokensExtractLibraryTokensFromMenuItems.removeToken, null, false, null, 117952);
                            }
                        }
                    }
                }
            } else {
                WatchEndpoint watchEndpoint = navigationEndpoint.watchEndpoint;
                str4 = watchEndpoint != null ? watchEndpoint.videoId : null;
                if (str4 != null) {
                }
            }
        }
        return null;
    }
}
