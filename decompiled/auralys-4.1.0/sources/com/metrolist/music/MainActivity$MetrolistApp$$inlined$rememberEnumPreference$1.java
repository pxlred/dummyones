package com.metrolist.music;

import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences$Key;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.music.constants.AddToPlaylistPosition;
import com.metrolist.music.constants.ArtistSongSortType;
import com.metrolist.music.constants.GridItemSize;
import com.metrolist.music.constants.LibraryViewType;
import com.metrolist.music.constants.LyricsAnimationStyle;
import com.metrolist.music.constants.PlayerBackgroundStyle;
import com.metrolist.music.constants.PlaylistSortType;
import com.metrolist.music.constants.SliderStyle;
import com.metrolist.music.ui.component.ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.component.ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.component.ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$1;
import com.metrolist.music.ui.component.ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$2$1;
import com.metrolist.music.ui.component.ItemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.component.ItemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$1;
import com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$2$1;
import com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$1;
import com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$2$1;
import com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$1;
import com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$2$1;
import com.metrolist.music.ui.component.shimmer.GridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.component.shimmer.GridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.menu.AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.menu.AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.menu.AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$1;
import com.metrolist.music.ui.menu.AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$2$1;
import com.metrolist.music.ui.menu.AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.menu.AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.menu.AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$1;
import com.metrolist.music.ui.menu.AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$2$1;
import com.metrolist.music.ui.player.MiniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.player.MiniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.player.PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.player.PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.player.PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$1;
import com.metrolist.music.ui.player.PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$2$1;
import com.metrolist.music.ui.player.ThumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.player.ThumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.AccountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.AccountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.BrowseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.BrowseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.ComposableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.ComposableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.NewReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.NewReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.YouTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.YouTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.artist.ArtistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.artist.ArtistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.artist.ArtistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.artist.ArtistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.artist.ArtistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.artist.ArtistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.library.LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.library.LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.settings.DarkMode;
import com.metrolist.music.ui.screens.settings.LyricsPosition;
import com.metrolist.music.ui.theme.UiStyle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1 implements Flow {
    public final /* synthetic */ Preferences$Key $key$inlined;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* renamed from: com.metrolist.music.MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1.this.collect(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ Preferences$Key $key$inlined;
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.metrolist.music.MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            public int label;
            public /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        public AnonymousClass2(FlowCollector flowCollector, Preferences$Key preferences$Key, byte b) {
            this.$r8$classId = b;
            switch (b) {
                case 1:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 2:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 3:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 4:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 5:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 6:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 7:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 8:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 9:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 10:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 11:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 13:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 14:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 15:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 16:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 17:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 18:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 19:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 20:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 21:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 22:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 23:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 24:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 25:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 26:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 27:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 28:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                case 29:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
                default:
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = preferences$Key;
                    break;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:104:0x0198  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x01de  */
        /* JADX WARN: Removed duplicated region for block: B:142:0x0224  */
        /* JADX WARN: Removed duplicated region for block: B:161:0x026a  */
        /* JADX WARN: Removed duplicated region for block: B:180:0x02b0  */
        /* JADX WARN: Removed duplicated region for block: B:199:0x02f6  */
        /* JADX WARN: Removed duplicated region for block: B:218:0x033c  */
        /* JADX WARN: Removed duplicated region for block: B:237:0x0384  */
        /* JADX WARN: Removed duplicated region for block: B:256:0x03ca  */
        /* JADX WARN: Removed duplicated region for block: B:275:0x0410  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:294:0x0456  */
        /* JADX WARN: Removed duplicated region for block: B:313:0x049c  */
        /* JADX WARN: Removed duplicated region for block: B:332:0x04e2  */
        /* JADX WARN: Removed duplicated region for block: B:351:0x0528  */
        /* JADX WARN: Removed duplicated region for block: B:370:0x056e  */
        /* JADX WARN: Removed duplicated region for block: B:389:0x05b4  */
        /* JADX WARN: Removed duplicated region for block: B:408:0x05fa  */
        /* JADX WARN: Removed duplicated region for block: B:427:0x0642  */
        /* JADX WARN: Removed duplicated region for block: B:446:0x0688  */
        /* JADX WARN: Removed duplicated region for block: B:465:0x06ce  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:484:0x0714  */
        /* JADX WARN: Removed duplicated region for block: B:503:0x075a  */
        /* JADX WARN: Removed duplicated region for block: B:522:0x07a0  */
        /* JADX WARN: Removed duplicated region for block: B:541:0x07e6  */
        /* JADX WARN: Removed duplicated region for block: B:560:0x082c  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x010c  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0152  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1;
            MainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$2$1 mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$2$1;
            MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$2$1 mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$2$1;
            MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$2$1 mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$2$1;
            ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$2$1 experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$2$1;
            ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$2$1 experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$2$1;
            ItemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$2$1 itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$2$1;
            OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$2$1 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$2$1;
            OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$2$1 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$2$1;
            OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$2$1 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$2$1;
            OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$2$1 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$2$1;
            GridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$2$1 gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$2$1;
            AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$2$1 addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$2$1;
            AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$2$1 addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$2$1;
            AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$2$1 addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$2$1;
            AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$2$1 addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$2$1;
            MiniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$2$1 miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$2$1;
            PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$2$1 playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$2$1;
            PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$2$1 playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$2$1;
            ThumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$2$1 thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$2$1;
            AccountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$2$1 accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$2$1;
            BrowseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$2$1 browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$2$1;
            ComposableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$2$1 composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$2$1;
            HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$2$1 homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$2$1;
            NewReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$2$1 newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$2$1;
            YouTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$2$1 youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$2$1;
            ArtistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$2$1 artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$2$1;
            ArtistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$2$1 artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$2$1;
            ArtistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$2$1 artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$2$1;
            LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$2$1 libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$2$1;
            byte b = this.$r8$classId;
            UiStyle uiStyleValueOf = UiStyle.EDITORIAL;
            LyricsPosition lyricsPositionValueOf = LyricsPosition.CENTER;
            AddToPlaylistPosition addToPlaylistPositionValueOf = AddToPlaylistPosition.BEGINNING;
            PlaylistSortType playlistSortTypeValueOf = PlaylistSortType.NAME;
            PlayerBackgroundStyle playerBackgroundStyleValueOf = PlayerBackgroundStyle.DEFAULT;
            DarkMode darkModeValueOf = DarkMode.AUTO;
            GridItemSize gridItemSizeValueOf = GridItemSize.BIG;
            Unit unit = Unit.INSTANCE;
            Preferences$Key preferences$Key = this.$key$inlined;
            FlowCollector flowCollector = this.$this_unsafeFlow;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            switch (b) {
                case 0:
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        String str = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str != null) {
                            try {
                                darkModeValueOf = DarkMode.valueOf(str);
                            } catch (IllegalArgumentException unused) {
                            }
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(darkModeValueOf, anonymousClass1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i2 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj2);
                        break;
                    }
                    break;
                case 1:
                    if (continuation instanceof MainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$2$1) {
                        mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$2$1 = (MainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i3 = mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$2$1.label = i3 - Integer.MIN_VALUE;
                        } else {
                            mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$2$1 = new MainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj3 = mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$2$1.result;
                    int i4 = mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i4 == 0) {
                        ResultKt.throwOnFailure(obj3);
                        String str2 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str2 != null) {
                            try {
                                uiStyleValueOf = UiStyle.valueOf(str2);
                            } catch (IllegalArgumentException unused2) {
                            }
                        }
                        mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(uiStyleValueOf, mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i4 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj3);
                        break;
                    }
                    break;
                case 2:
                    if (continuation instanceof MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$2$1) {
                        mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$2$1 = (MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i5 = mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i5 & Integer.MIN_VALUE) != 0) {
                            mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$2$1.label = i5 - Integer.MIN_VALUE;
                        } else {
                            mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$2$1 = new MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj4 = mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$2$1.result;
                    int i6 = mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj4);
                        String str3 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str3 != null) {
                            try {
                                darkModeValueOf = DarkMode.valueOf(str3);
                            } catch (IllegalArgumentException unused3) {
                            }
                        }
                        mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(darkModeValueOf, mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i6 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj4);
                        break;
                    }
                    break;
                case 3:
                    if (continuation instanceof MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$2$1) {
                        mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$2$1 = (MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i7 = mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i7 & Integer.MIN_VALUE) != 0) {
                            mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$2$1.label = i7 - Integer.MIN_VALUE;
                        } else {
                            mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$2$1 = new MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj5 = mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$2$1.result;
                    int i8 = mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i8 == 0) {
                        ResultKt.throwOnFailure(obj5);
                        String str4 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str4 != null) {
                            try {
                                uiStyleValueOf = UiStyle.valueOf(str4);
                            } catch (IllegalArgumentException unused4) {
                            }
                        }
                        mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(uiStyleValueOf, mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i8 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj5);
                        break;
                    }
                    break;
                case 4:
                    if (continuation instanceof ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$2$1) {
                        experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$2$1 = (ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i9 = experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i9 & Integer.MIN_VALUE) != 0) {
                            experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$2$1.label = i9 - Integer.MIN_VALUE;
                        } else {
                            experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$2$1 = new ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj6 = experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$2$1.result;
                    int i10 = experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj6);
                        String str5 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str5 != null) {
                            try {
                                lyricsPositionValueOf = LyricsPosition.valueOf(str5);
                            } catch (IllegalArgumentException unused5) {
                            }
                        }
                        experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(lyricsPositionValueOf, experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i10 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj6);
                        break;
                    }
                    break;
                case 5:
                    if (continuation instanceof ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$2$1) {
                        experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$2$1 = (ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i11 = experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i11 & Integer.MIN_VALUE) != 0) {
                            experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$2$1.label = i11 - Integer.MIN_VALUE;
                        } else {
                            experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$2$1 = new ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj7 = experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$2$1.result;
                    int i12 = experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i12 == 0) {
                        ResultKt.throwOnFailure(obj7);
                        String str6 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str6 != null) {
                            try {
                                playerBackgroundStyleValueOf = PlayerBackgroundStyle.valueOf(str6);
                            } catch (IllegalArgumentException unused6) {
                            }
                        }
                        experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(playerBackgroundStyleValueOf, experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i12 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj7);
                        break;
                    }
                    break;
                case 6:
                    if (continuation instanceof ItemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$2$1) {
                        itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$2$1 = (ItemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i13 = itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i13 & Integer.MIN_VALUE) != 0) {
                            itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$2$1.label = i13 - Integer.MIN_VALUE;
                        } else {
                            itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$2$1 = new ItemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj8 = itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$2$1.result;
                    int i14 = itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i14 == 0) {
                        ResultKt.throwOnFailure(obj8);
                        String str7 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str7 != null) {
                            try {
                                gridItemSizeValueOf = GridItemSize.valueOf(str7);
                            } catch (IllegalArgumentException unused7) {
                            }
                        }
                        itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(gridItemSizeValueOf, itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i14 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj8);
                        break;
                    }
                    break;
                case 7:
                    if (continuation instanceof OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$2$1) {
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$2$1 = (OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i15 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i15 & Integer.MIN_VALUE) != 0) {
                            originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$2$1.label = i15 - Integer.MIN_VALUE;
                        } else {
                            originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$2$1 = new OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj9 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$2$1.result;
                    int i16 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i16 == 0) {
                        ResultKt.throwOnFailure(obj9);
                        String str8 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str8 != null) {
                            try {
                                lyricsPositionValueOf = LyricsPosition.valueOf(str8);
                            } catch (IllegalArgumentException unused8) {
                            }
                        }
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(lyricsPositionValueOf, originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i16 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj9);
                        break;
                    }
                    break;
                case 8:
                    if (continuation instanceof OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$2$1) {
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$2$1 = (OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i17 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i17 & Integer.MIN_VALUE) != 0) {
                            originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$2$1.label = i17 - Integer.MIN_VALUE;
                        } else {
                            originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$2$1 = new OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj10 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$2$1.result;
                    int i18 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i18 == 0) {
                        ResultKt.throwOnFailure(obj10);
                        String str9 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        LyricsAnimationStyle lyricsAnimationStyleValueOf = LyricsAnimationStyle.APPLE;
                        if (str9 != null) {
                            try {
                                lyricsAnimationStyleValueOf = LyricsAnimationStyle.valueOf(str9);
                            } catch (IllegalArgumentException unused9) {
                            }
                        }
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(lyricsAnimationStyleValueOf, originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i18 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj10);
                        break;
                    }
                    break;
                case 9:
                    if (continuation instanceof OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$2$1) {
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$2$1 = (OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$2$1) continuation;
                        int i19 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$2$1.label;
                        if ((i19 & Integer.MIN_VALUE) != 0) {
                            originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$2$1.label = i19 - Integer.MIN_VALUE;
                        } else {
                            originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$2$1 = new OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$2$1(this, continuation);
                        }
                    }
                    Object obj11 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$2$1.result;
                    int i20 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$2$1.label;
                    if (i20 == 0) {
                        ResultKt.throwOnFailure(obj11);
                        String str10 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str10 != null) {
                            try {
                                playerBackgroundStyleValueOf = PlayerBackgroundStyle.valueOf(str10);
                            } catch (IllegalArgumentException unused10) {
                            }
                        }
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$2$1.label = 1;
                        if (flowCollector.emit(playerBackgroundStyleValueOf, originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i20 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj11);
                        break;
                    }
                    break;
                case 10:
                    if (continuation instanceof OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$2$1) {
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$2$1 = (OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$2$1) continuation;
                        int i21 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$2$1.label;
                        if ((i21 & Integer.MIN_VALUE) != 0) {
                            originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$2$1.label = i21 - Integer.MIN_VALUE;
                        } else {
                            originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$2$1 = new OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$2$1(this, continuation);
                        }
                    }
                    Object obj12 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$2$1.result;
                    int i22 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$2$1.label;
                    if (i22 == 0) {
                        ResultKt.throwOnFailure(obj12);
                        String str11 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str11 != null) {
                            try {
                                darkModeValueOf = DarkMode.valueOf(str11);
                            } catch (IllegalArgumentException unused11) {
                            }
                        }
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$2$1.label = 1;
                        if (flowCollector.emit(darkModeValueOf, originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i22 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj12);
                        break;
                    }
                    break;
                case 11:
                    if (continuation instanceof GridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$2$1) {
                        gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$2$1 = (GridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i23 = gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i23 & Integer.MIN_VALUE) != 0) {
                            gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$2$1.label = i23 - Integer.MIN_VALUE;
                        } else {
                            gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$2$1 = new GridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj13 = gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$2$1.result;
                    int i24 = gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i24 == 0) {
                        ResultKt.throwOnFailure(obj13);
                        String str12 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str12 != null) {
                            try {
                                gridItemSizeValueOf = GridItemSize.valueOf(str12);
                            } catch (IllegalArgumentException unused12) {
                            }
                        }
                        gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(gridItemSizeValueOf, gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i24 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj13);
                        break;
                    }
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    if (continuation instanceof AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$2$1) {
                        addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$2$1 = (AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i25 = addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i25 & Integer.MIN_VALUE) != 0) {
                            addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$2$1.label = i25 - Integer.MIN_VALUE;
                        } else {
                            addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$2$1 = new AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj14 = addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$2$1.result;
                    int i26 = addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i26 == 0) {
                        ResultKt.throwOnFailure(obj14);
                        String str13 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str13 != null) {
                            try {
                                addToPlaylistPositionValueOf = AddToPlaylistPosition.valueOf(str13);
                            } catch (IllegalArgumentException unused13) {
                            }
                        }
                        addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(addToPlaylistPositionValueOf, addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i26 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj14);
                        break;
                    }
                    break;
                case 13:
                    if (continuation instanceof AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$2$1) {
                        addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$2$1 = (AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i27 = addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i27 & Integer.MIN_VALUE) != 0) {
                            addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$2$1.label = i27 - Integer.MIN_VALUE;
                        } else {
                            addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$2$1 = new AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj15 = addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$2$1.result;
                    int i28 = addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i28 == 0) {
                        ResultKt.throwOnFailure(obj15);
                        String str14 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str14 != null) {
                            try {
                                playlistSortTypeValueOf = PlaylistSortType.valueOf(str14);
                            } catch (IllegalArgumentException unused14) {
                            }
                        }
                        addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(playlistSortTypeValueOf, addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i28 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj15);
                        break;
                    }
                    break;
                case 14:
                    if (continuation instanceof AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$2$1) {
                        addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$2$1 = (AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i29 = addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i29 & Integer.MIN_VALUE) != 0) {
                            addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$2$1.label = i29 - Integer.MIN_VALUE;
                        } else {
                            addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$2$1 = new AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj16 = addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$2$1.result;
                    int i30 = addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i30 == 0) {
                        ResultKt.throwOnFailure(obj16);
                        String str15 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str15 != null) {
                            try {
                                addToPlaylistPositionValueOf = AddToPlaylistPosition.valueOf(str15);
                            } catch (IllegalArgumentException unused15) {
                            }
                        }
                        addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(addToPlaylistPositionValueOf, addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i30 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj16);
                        break;
                    }
                    break;
                case 15:
                    if (continuation instanceof AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$2$1) {
                        addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$2$1 = (AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i31 = addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i31 & Integer.MIN_VALUE) != 0) {
                            addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$2$1.label = i31 - Integer.MIN_VALUE;
                        } else {
                            addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$2$1 = new AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj17 = addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$2$1.result;
                    int i32 = addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i32 == 0) {
                        ResultKt.throwOnFailure(obj17);
                        String str16 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str16 != null) {
                            try {
                                playlistSortTypeValueOf = PlaylistSortType.valueOf(str16);
                            } catch (IllegalArgumentException unused16) {
                            }
                        }
                        addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(playlistSortTypeValueOf, addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i32 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj17);
                        break;
                    }
                    break;
                case 16:
                    if (continuation instanceof MiniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$2$1) {
                        miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$2$1 = (MiniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i33 = miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i33 & Integer.MIN_VALUE) != 0) {
                            miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$2$1.label = i33 - Integer.MIN_VALUE;
                        } else {
                            miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$2$1 = new MiniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj18 = miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$2$1.result;
                    int i34 = miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i34 == 0) {
                        ResultKt.throwOnFailure(obj18);
                        String str17 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str17 != null) {
                            try {
                                darkModeValueOf = DarkMode.valueOf(str17);
                            } catch (IllegalArgumentException unused17) {
                            }
                        }
                        miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(darkModeValueOf, miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i34 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj18);
                        break;
                    }
                    break;
                case 17:
                    if (continuation instanceof PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$2$1) {
                        playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$2$1 = (PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i35 = playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i35 & Integer.MIN_VALUE) != 0) {
                            playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$2$1.label = i35 - Integer.MIN_VALUE;
                        } else {
                            playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$2$1 = new PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj19 = playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$2$1.result;
                    int i36 = playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i36 == 0) {
                        ResultKt.throwOnFailure(obj19);
                        String str18 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str18 != null) {
                            try {
                                darkModeValueOf = DarkMode.valueOf(str18);
                            } catch (IllegalArgumentException unused18) {
                            }
                        }
                        playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(darkModeValueOf, playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i36 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj19);
                        break;
                    }
                    break;
                case 18:
                    if (continuation instanceof PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$2$1) {
                        playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$2$1 = (PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i37 = playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i37 & Integer.MIN_VALUE) != 0) {
                            playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$2$1.label = i37 - Integer.MIN_VALUE;
                        } else {
                            playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$2$1 = new PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj20 = playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$2$1.result;
                    int i38 = playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i38 == 0) {
                        ResultKt.throwOnFailure(obj20);
                        String str19 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        SliderStyle sliderStyleValueOf = SliderStyle.DEFAULT;
                        if (str19 != null) {
                            try {
                                sliderStyleValueOf = SliderStyle.valueOf(str19);
                            } catch (IllegalArgumentException unused19) {
                            }
                        }
                        playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(sliderStyleValueOf, playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i38 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj20);
                        break;
                    }
                    break;
                case 19:
                    if (continuation instanceof ThumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$2$1) {
                        thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$2$1 = (ThumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i39 = thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i39 & Integer.MIN_VALUE) != 0) {
                            thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$2$1.label = i39 - Integer.MIN_VALUE;
                        } else {
                            thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$2$1 = new ThumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj21 = thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$2$1.result;
                    int i40 = thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i40 == 0) {
                        ResultKt.throwOnFailure(obj21);
                        String str20 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str20 != null) {
                            try {
                                playerBackgroundStyleValueOf = PlayerBackgroundStyle.valueOf(str20);
                            } catch (IllegalArgumentException unused20) {
                            }
                        }
                        thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(playerBackgroundStyleValueOf, thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i40 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj21);
                        break;
                    }
                    break;
                case 20:
                    if (continuation instanceof AccountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$2$1) {
                        accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$2$1 = (AccountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i41 = accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i41 & Integer.MIN_VALUE) != 0) {
                            accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$2$1.label = i41 - Integer.MIN_VALUE;
                        } else {
                            accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$2$1 = new AccountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj22 = accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i42 = accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i42 == 0) {
                        ResultKt.throwOnFailure(obj22);
                        String str21 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str21 != null) {
                            try {
                                gridItemSizeValueOf = GridItemSize.valueOf(str21);
                            } catch (IllegalArgumentException unused21) {
                            }
                        }
                        accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(gridItemSizeValueOf, accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i42 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj22);
                        break;
                    }
                    break;
                case 21:
                    if (continuation instanceof BrowseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$2$1) {
                        browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$2$1 = (BrowseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i43 = browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i43 & Integer.MIN_VALUE) != 0) {
                            browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$2$1.label = i43 - Integer.MIN_VALUE;
                        } else {
                            browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$2$1 = new BrowseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj23 = browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i44 = browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i44 == 0) {
                        ResultKt.throwOnFailure(obj23);
                        String str22 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str22 != null) {
                            try {
                                gridItemSizeValueOf = GridItemSize.valueOf(str22);
                            } catch (IllegalArgumentException unused22) {
                            }
                        }
                        browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(gridItemSizeValueOf, browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i44 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj23);
                        break;
                    }
                    break;
                case 22:
                    if (continuation instanceof ComposableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$2$1) {
                        composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$2$1 = (ComposableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i45 = composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i45 & Integer.MIN_VALUE) != 0) {
                            composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$2$1.label = i45 - Integer.MIN_VALUE;
                        } else {
                            composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$2$1 = new ComposableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj24 = composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$2$1.result;
                    int i46 = composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i46 == 0) {
                        ResultKt.throwOnFailure(obj24);
                        String str23 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str23 != null) {
                            try {
                                darkModeValueOf = DarkMode.valueOf(str23);
                            } catch (IllegalArgumentException unused23) {
                            }
                        }
                        composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(darkModeValueOf, composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i46 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj24);
                        break;
                    }
                    break;
                case 23:
                    if (continuation instanceof HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$2$1) {
                        homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$2$1 = (HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i47 = homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i47 & Integer.MIN_VALUE) != 0) {
                            homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$2$1.label = i47 - Integer.MIN_VALUE;
                        } else {
                            homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$2$1 = new HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj25 = homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i48 = homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i48 == 0) {
                        ResultKt.throwOnFailure(obj25);
                        String str24 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str24 != null) {
                            try {
                                gridItemSizeValueOf = GridItemSize.valueOf(str24);
                            } catch (IllegalArgumentException unused24) {
                            }
                        }
                        homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(gridItemSizeValueOf, homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i48 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj25);
                        break;
                    }
                    break;
                case 24:
                    if (continuation instanceof NewReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$2$1) {
                        newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$2$1 = (NewReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i49 = newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i49 & Integer.MIN_VALUE) != 0) {
                            newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$2$1.label = i49 - Integer.MIN_VALUE;
                        } else {
                            newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$2$1 = new NewReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj26 = newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i50 = newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i50 == 0) {
                        ResultKt.throwOnFailure(obj26);
                        String str25 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str25 != null) {
                            try {
                                gridItemSizeValueOf = GridItemSize.valueOf(str25);
                            } catch (IllegalArgumentException unused25) {
                            }
                        }
                        newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(gridItemSizeValueOf, newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i50 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj26);
                        break;
                    }
                    break;
                case 25:
                    if (continuation instanceof YouTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$2$1) {
                        youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$2$1 = (YouTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i51 = youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i51 & Integer.MIN_VALUE) != 0) {
                            youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$2$1.label = i51 - Integer.MIN_VALUE;
                        } else {
                            youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$2$1 = new YouTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj27 = youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i52 = youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i52 == 0) {
                        ResultKt.throwOnFailure(obj27);
                        String str26 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str26 != null) {
                            try {
                                gridItemSizeValueOf = GridItemSize.valueOf(str26);
                            } catch (IllegalArgumentException unused26) {
                            }
                        }
                        youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(gridItemSizeValueOf, youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i52 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj27);
                        break;
                    }
                    break;
                case 26:
                    if (continuation instanceof ArtistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$2$1) {
                        artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$2$1 = (ArtistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i53 = artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i53 & Integer.MIN_VALUE) != 0) {
                            artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$2$1.label = i53 - Integer.MIN_VALUE;
                        } else {
                            artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$2$1 = new ArtistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj28 = artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i54 = artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i54 == 0) {
                        ResultKt.throwOnFailure(obj28);
                        String str27 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str27 != null) {
                            try {
                                gridItemSizeValueOf = GridItemSize.valueOf(str27);
                            } catch (IllegalArgumentException unused27) {
                            }
                        }
                        artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(gridItemSizeValueOf, artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i54 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj28);
                        break;
                    }
                    break;
                case 27:
                    if (continuation instanceof ArtistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$2$1) {
                        artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$2$1 = (ArtistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i55 = artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i55 & Integer.MIN_VALUE) != 0) {
                            artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$2$1.label = i55 - Integer.MIN_VALUE;
                        } else {
                            artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$2$1 = new ArtistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj29 = artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i56 = artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i56 == 0) {
                        ResultKt.throwOnFailure(obj29);
                        String str28 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str28 != null) {
                            try {
                                gridItemSizeValueOf = GridItemSize.valueOf(str28);
                            } catch (IllegalArgumentException unused28) {
                            }
                        }
                        artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(gridItemSizeValueOf, artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i56 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj29);
                        break;
                    }
                    break;
                case 28:
                    if (continuation instanceof ArtistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$2$1) {
                        artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$2$1 = (ArtistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i57 = artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i57 & Integer.MIN_VALUE) != 0) {
                            artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$2$1.label = i57 - Integer.MIN_VALUE;
                        } else {
                            artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$2$1 = new ArtistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj30 = artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i58 = artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i58 == 0) {
                        ResultKt.throwOnFailure(obj30);
                        String str29 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        ArtistSongSortType artistSongSortTypeValueOf = ArtistSongSortType.CREATE_DATE;
                        if (str29 != null) {
                            try {
                                artistSongSortTypeValueOf = ArtistSongSortType.valueOf(str29);
                            } catch (IllegalArgumentException unused29) {
                            }
                        }
                        artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(artistSongSortTypeValueOf, artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i58 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj30);
                        break;
                    }
                    break;
                default:
                    if (continuation instanceof LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$2$1) {
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$2$1 = (LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i59 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i59 & Integer.MIN_VALUE) != 0) {
                            libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$2$1.label = i59 - Integer.MIN_VALUE;
                        } else {
                            libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$2$1 = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj31 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i60 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i60 == 0) {
                        ResultKt.throwOnFailure(obj31);
                        String str30 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        LibraryViewType libraryViewTypeValueOf = LibraryViewType.GRID;
                        if (str30 != null) {
                            try {
                                libraryViewTypeValueOf = LibraryViewType.valueOf(str30);
                            } catch (IllegalArgumentException unused30) {
                            }
                        }
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(libraryViewTypeValueOf, libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
                            break;
                        }
                    } else if (i60 != 1) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj31);
                        break;
                    }
                    break;
            }
            return coroutineSingletons;
        }
    }

    public MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1(Flow flow, Preferences$Key preferences$Key, byte b) {
        this.$r8$classId = b;
        switch (b) {
            case 1:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 2:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 3:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 4:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 5:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 6:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 7:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 8:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 9:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 10:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 11:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 13:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 14:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 15:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 16:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 17:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 18:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 19:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 20:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 21:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 22:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 23:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 24:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 25:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 26:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 27:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 28:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            case 29:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
            default:
                this.$this_unsafeTransform$inlined = flow;
                this.$key$inlined = preferences$Key;
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        MainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$1 mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$1;
        MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$1 mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$1;
        MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$1 mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$1;
        ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$1 experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$1;
        ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$1 experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$1;
        ItemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$1 itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$1;
        OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$1 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$1;
        OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$1 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$1;
        OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$1 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$1;
        OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$1 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$1;
        GridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$1 gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$1;
        AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$1 addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$1;
        AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$1 addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$1;
        AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$1 addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$1;
        AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$1 addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$1;
        MiniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$1 miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$1;
        PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$1 playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$1;
        PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$1 playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$1;
        ThumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$1 thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$1;
        AccountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$1 accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$1;
        BrowseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$1 browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$1;
        ComposableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$1 composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$1;
        HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$1 homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$1;
        NewReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$1 newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$1;
        YouTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$1 youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$1;
        ArtistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$1 artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$1;
        ArtistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$1 artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$1;
        ArtistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$1 artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$1;
        LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$1 libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$1;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Preferences$Key preferences$Key = this.$key$inlined;
        Flow flow = this.$this_unsafeTransform$inlined;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (b) {
            case 0:
                if (continuation instanceof AnonymousClass1) {
                    anonymousClass1 = (AnonymousClass1) continuation;
                    int i = anonymousClass1.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        anonymousClass1.label = i - Integer.MIN_VALUE;
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                }
                Object obj = anonymousClass1.result;
                int i2 = anonymousClass1.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 0);
                    anonymousClass1.label = 1;
                    if (flow.collect(anonymousClass2, anonymousClass1) == coroutineSingletons) {
                        break;
                    }
                } else if (i2 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                break;
            case 1:
                if (continuation instanceof MainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$1) {
                    mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$1 = (MainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$1) continuation;
                    int i3 = mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$1.label;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$1.label = i3 - Integer.MIN_VALUE;
                    } else {
                        mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$1 = new MainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj2 = mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$1.result;
                int i4 = mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$1.label;
                if (i4 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    AnonymousClass2 anonymousClass22 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 1);
                    mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass22, mainActivity$MetrolistApp$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i4 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj2);
                    break;
                }
                break;
            case 2:
                if (continuation instanceof MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$1) {
                    mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$1 = (MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$1) continuation;
                    int i5 = mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$1.label;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$1.label = i5 - Integer.MIN_VALUE;
                    } else {
                        mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$1 = new MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj3 = mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$1.result;
                int i6 = mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$1.label;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj3);
                    AnonymousClass2 anonymousClass23 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 2);
                    mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass23, mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i6 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj3);
                    break;
                }
                break;
            case 3:
                if (continuation instanceof MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$1) {
                    mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$1 = (MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$1) continuation;
                    int i7 = mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$1.label;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$1.label = i7 - Integer.MIN_VALUE;
                    } else {
                        mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$1 = new MainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj4 = mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$1.result;
                int i8 = mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$1.label;
                if (i8 == 0) {
                    ResultKt.throwOnFailure(obj4);
                    AnonymousClass2 anonymousClass24 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 3);
                    mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass24, mainActivity$onCreate$lambda$3$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i8 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj4);
                    break;
                }
                break;
            case 4:
                if (continuation instanceof ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$1) {
                    experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$1 = (ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$1) continuation;
                    int i9 = experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$1.label;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$1.label = i9 - Integer.MIN_VALUE;
                    } else {
                        experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$1 = new ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj5 = experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$1.result;
                int i10 = experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$1.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj5);
                    AnonymousClass2 anonymousClass25 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 4);
                    experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass25, experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i10 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj5);
                    break;
                }
                break;
            case 5:
                if (continuation instanceof ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$1) {
                    experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$1 = (ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$1) continuation;
                    int i11 = experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$1.label;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$1.label = i11 - Integer.MIN_VALUE;
                    } else {
                        experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$1 = new ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj6 = experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$1.result;
                int i12 = experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$1.label;
                if (i12 == 0) {
                    ResultKt.throwOnFailure(obj6);
                    AnonymousClass2 anonymousClass26 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 5);
                    experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass26, experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i12 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj6);
                    break;
                }
                break;
            case 6:
                if (continuation instanceof ItemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$1) {
                    itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$1 = (ItemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$1) continuation;
                    int i13 = itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$1.label;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$1.label = i13 - Integer.MIN_VALUE;
                    } else {
                        itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$1 = new ItemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj7 = itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$1.result;
                int i14 = itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$1.label;
                if (i14 == 0) {
                    ResultKt.throwOnFailure(obj7);
                    AnonymousClass2 anonymousClass27 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 6);
                    itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass27, itemsKt$currentGridThumbnailHeight$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i14 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj7);
                    break;
                }
                break;
            case 7:
                if (continuation instanceof OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$1) {
                    originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$1 = (OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$1) continuation;
                    int i15 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$1.label;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$1.label = i15 - Integer.MIN_VALUE;
                    } else {
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$1 = new OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj8 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$1.result;
                int i16 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$1.label;
                if (i16 == 0) {
                    ResultKt.throwOnFailure(obj8);
                    AnonymousClass2 anonymousClass28 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 7);
                    originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass28, originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i16 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj8);
                    break;
                }
                break;
            case 8:
                if (continuation instanceof OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$1) {
                    originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$1 = (OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$1) continuation;
                    int i17 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$1.label;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$1.label = i17 - Integer.MIN_VALUE;
                    } else {
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$1 = new OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj9 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$1.result;
                int i18 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$1.label;
                if (i18 == 0) {
                    ResultKt.throwOnFailure(obj9);
                    AnonymousClass2 anonymousClass29 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 8);
                    originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass29, originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i18 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj9);
                    break;
                }
                break;
            case 9:
                if (continuation instanceof OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$1) {
                    originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$1 = (OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$1) continuation;
                    int i19 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$1.label;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$1.label = i19 - Integer.MIN_VALUE;
                    } else {
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$1 = new OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$1(this, continuation);
                    }
                }
                Object obj10 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$1.result;
                int i20 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$1.label;
                if (i20 == 0) {
                    ResultKt.throwOnFailure(obj10);
                    AnonymousClass2 anonymousClass210 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 9);
                    originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$1.label = 1;
                    if (flow.collect(anonymousClass210, originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$5$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i20 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj10);
                    break;
                }
                break;
            case 10:
                if (continuation instanceof OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$1) {
                    originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$1 = (OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$1) continuation;
                    int i21 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$1.label;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$1.label = i21 - Integer.MIN_VALUE;
                    } else {
                        originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$1 = new OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$1(this, continuation);
                    }
                }
                Object obj11 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$1.result;
                int i22 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$1.label;
                if (i22 == 0) {
                    ResultKt.throwOnFailure(obj11);
                    AnonymousClass2 anonymousClass211 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 10);
                    originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$1.label = 1;
                    if (flow.collect(anonymousClass211, originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$7$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i22 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj11);
                    break;
                }
                break;
            case 11:
                if (continuation instanceof GridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$1) {
                    gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$1 = (GridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$1) continuation;
                    int i23 = gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$1.label;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$1.label = i23 - Integer.MIN_VALUE;
                    } else {
                        gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$1 = new GridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj12 = gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$1.result;
                int i24 = gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$1.label;
                if (i24 == 0) {
                    ResultKt.throwOnFailure(obj12);
                    AnonymousClass2 anonymousClass212 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 11);
                    gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass212, gridItemPlaceholderKt$GridItemPlaceHolder$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i24 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj12);
                    break;
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                if (continuation instanceof AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$1) {
                    addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$1 = (AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$1) continuation;
                    int i25 = addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$1.label;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$1.label = i25 - Integer.MIN_VALUE;
                    } else {
                        addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$1 = new AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj13 = addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$1.result;
                int i26 = addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$1.label;
                if (i26 == 0) {
                    ResultKt.throwOnFailure(obj13);
                    AnonymousClass2 anonymousClass213 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 12);
                    addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass213, addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i26 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj13);
                    break;
                }
                break;
            case 13:
                if (continuation instanceof AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$1) {
                    addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$1 = (AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$1) continuation;
                    int i27 = addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$1.label;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$1.label = i27 - Integer.MIN_VALUE;
                    } else {
                        addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$1 = new AddToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj14 = addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$1.result;
                int i28 = addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$1.label;
                if (i28 == 0) {
                    ResultKt.throwOnFailure(obj14);
                    AnonymousClass2 anonymousClass214 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 13);
                    addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass214, addToPlaylistDialogKt$AddToPlaylistDialog$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i28 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj14);
                    break;
                }
                break;
            case 14:
                if (continuation instanceof AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$1) {
                    addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$1 = (AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$1) continuation;
                    int i29 = addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$1.label;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$1.label = i29 - Integer.MIN_VALUE;
                    } else {
                        addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$1 = new AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj15 = addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$1.result;
                int i30 = addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$1.label;
                if (i30 == 0) {
                    ResultKt.throwOnFailure(obj15);
                    AnonymousClass2 anonymousClass215 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 14);
                    addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass215, addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i30 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj15);
                    break;
                }
                break;
            case 15:
                if (continuation instanceof AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$1) {
                    addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$1 = (AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$1) continuation;
                    int i31 = addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$1.label;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$1.label = i31 - Integer.MIN_VALUE;
                    } else {
                        addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$1 = new AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj16 = addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$1.result;
                int i32 = addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$1.label;
                if (i32 == 0) {
                    ResultKt.throwOnFailure(obj16);
                    AnonymousClass2 anonymousClass216 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 15);
                    addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass216, addToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i32 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj16);
                    break;
                }
                break;
            case 16:
                if (continuation instanceof MiniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$1) {
                    miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$1 = (MiniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$1) continuation;
                    int i33 = miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$1.label;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$1.label = i33 - Integer.MIN_VALUE;
                    } else {
                        miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$1 = new MiniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj17 = miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$1.result;
                int i34 = miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$1.label;
                if (i34 == 0) {
                    ResultKt.throwOnFailure(obj17);
                    AnonymousClass2 anonymousClass217 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 16);
                    miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass217, miniPlayerKt$NewMiniPlayer$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i34 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj17);
                    break;
                }
                break;
            case 17:
                if (continuation instanceof PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$1) {
                    playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$1 = (PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$1) continuation;
                    int i35 = playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$1.label;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$1.label = i35 - Integer.MIN_VALUE;
                    } else {
                        playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$1 = new PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj18 = playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$1.result;
                int i36 = playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$1.label;
                if (i36 == 0) {
                    ResultKt.throwOnFailure(obj18);
                    AnonymousClass2 anonymousClass218 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 17);
                    playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass218, playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i36 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj18);
                    break;
                }
                break;
            case 18:
                if (continuation instanceof PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$1) {
                    playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$1 = (PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$1) continuation;
                    int i37 = playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$1.label;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$1.label = i37 - Integer.MIN_VALUE;
                    } else {
                        playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$1 = new PlayerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj19 = playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$1.result;
                int i38 = playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$1.label;
                if (i38 == 0) {
                    ResultKt.throwOnFailure(obj19);
                    AnonymousClass2 anonymousClass219 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 18);
                    playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass219, playerKt$BottomSheetPlayer$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i38 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj19);
                    break;
                }
                break;
            case 19:
                if (continuation instanceof ThumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$1) {
                    thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$1 = (ThumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$1) continuation;
                    int i39 = thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$1.label;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$1.label = i39 - Integer.MIN_VALUE;
                    } else {
                        thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$1 = new ThumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj20 = thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$1.result;
                int i40 = thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$1.label;
                if (i40 == 0) {
                    ResultKt.throwOnFailure(obj20);
                    AnonymousClass2 anonymousClass220 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 19);
                    thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass220, thumbnailKt$Thumbnail$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i40 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj20);
                    break;
                }
                break;
            case 20:
                if (continuation instanceof AccountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$1) {
                    accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$1 = (AccountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i41 = accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$1.label = i41 - Integer.MIN_VALUE;
                    } else {
                        accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$1 = new AccountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj21 = accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$1.result;
                int i42 = accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i42 == 0) {
                    ResultKt.throwOnFailure(obj21);
                    AnonymousClass2 anonymousClass221 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 20);
                    accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass221, accountScreenKt$AccountScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i42 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj21);
                    break;
                }
                break;
            case 21:
                if (continuation instanceof BrowseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$1) {
                    browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$1 = (BrowseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i43 = browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$1.label = i43 - Integer.MIN_VALUE;
                    } else {
                        browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$1 = new BrowseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj22 = browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$1.result;
                int i44 = browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i44 == 0) {
                    ResultKt.throwOnFailure(obj22);
                    AnonymousClass2 anonymousClass222 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 21);
                    browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass222, browseScreenKt$BrowseScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i44 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj22);
                    break;
                }
                break;
            case 22:
                if (continuation instanceof ComposableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$1) {
                    composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$1 = (ComposableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$1) continuation;
                    int i45 = composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$1.label;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$1.label = i45 - Integer.MIN_VALUE;
                    } else {
                        composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$1 = new ComposableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj23 = composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$1.result;
                int i46 = composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$1.label;
                if (i46 == 0) {
                    ResultKt.throwOnFailure(obj23);
                    AnonymousClass2 anonymousClass223 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 22);
                    composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass223, composableSingletons$NavigationBuilderKt$lambda__1906800632$lambda$0$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i46 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj23);
                    break;
                }
                break;
            case 23:
                if (continuation instanceof HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$1) {
                    homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$1 = (HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i47 = homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$1.label = i47 - Integer.MIN_VALUE;
                    } else {
                        homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$1 = new HomeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj24 = homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$1.result;
                int i48 = homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i48 == 0) {
                    ResultKt.throwOnFailure(obj24);
                    AnonymousClass2 anonymousClass224 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 23);
                    homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass224, homeScreenKt$HomeScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i48 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj24);
                    break;
                }
                break;
            case 24:
                if (continuation instanceof NewReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$1) {
                    newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$1 = (NewReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i49 = newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$1.label = i49 - Integer.MIN_VALUE;
                    } else {
                        newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$1 = new NewReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj25 = newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$1.result;
                int i50 = newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i50 == 0) {
                    ResultKt.throwOnFailure(obj25);
                    AnonymousClass2 anonymousClass225 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 24);
                    newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass225, newReleaseScreenKt$NewReleaseScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i50 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj25);
                    break;
                }
                break;
            case 25:
                if (continuation instanceof YouTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$1) {
                    youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$1 = (YouTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i51 = youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$1.label = i51 - Integer.MIN_VALUE;
                    } else {
                        youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$1 = new YouTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj26 = youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$1.result;
                int i52 = youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i52 == 0) {
                    ResultKt.throwOnFailure(obj26);
                    AnonymousClass2 anonymousClass226 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 25);
                    youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass226, youTubeBrowseScreenKt$YouTubeBrowseScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i52 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj26);
                    break;
                }
                break;
            case 26:
                if (continuation instanceof ArtistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$1) {
                    artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$1 = (ArtistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i53 = artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$1.label = i53 - Integer.MIN_VALUE;
                    } else {
                        artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$1 = new ArtistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj27 = artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$1.result;
                int i54 = artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i54 == 0) {
                    ResultKt.throwOnFailure(obj27);
                    AnonymousClass2 anonymousClass227 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 26);
                    artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass227, artistAlbumsScreenKt$ArtistAlbumsScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i54 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj27);
                    break;
                }
                break;
            case 27:
                if (continuation instanceof ArtistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$1) {
                    artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$1 = (ArtistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i55 = artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$1.label = i55 - Integer.MIN_VALUE;
                    } else {
                        artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$1 = new ArtistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj28 = artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$1.result;
                int i56 = artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i56 == 0) {
                    ResultKt.throwOnFailure(obj28);
                    AnonymousClass2 anonymousClass228 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 27);
                    artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass228, artistItemsScreenKt$ArtistItemsScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i56 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj28);
                    break;
                }
                break;
            case 28:
                if (continuation instanceof ArtistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$1) {
                    artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$1 = (ArtistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i57 = artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i57 & Integer.MIN_VALUE) != 0) {
                        artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$1.label = i57 - Integer.MIN_VALUE;
                    } else {
                        artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$1 = new ArtistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj29 = artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$1.result;
                int i58 = artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i58 == 0) {
                    ResultKt.throwOnFailure(obj29);
                    AnonymousClass2 anonymousClass229 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 28);
                    artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass229, artistSongsScreenKt$ArtistSongsScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i58 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj29);
                    break;
                }
                break;
            default:
                if (continuation instanceof LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$1) {
                    libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$1 = (LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i59 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i59 & Integer.MIN_VALUE) != 0) {
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$1.label = i59 - Integer.MIN_VALUE;
                    } else {
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$1 = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj30 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$1.result;
                int i60 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i60 == 0) {
                    ResultKt.throwOnFailure(obj30);
                    AnonymousClass2 anonymousClass230 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 29);
                    libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass230, libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
                        break;
                    }
                } else if (i60 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj30);
                    break;
                }
                break;
        }
        return coroutineSingletons;
    }
}
