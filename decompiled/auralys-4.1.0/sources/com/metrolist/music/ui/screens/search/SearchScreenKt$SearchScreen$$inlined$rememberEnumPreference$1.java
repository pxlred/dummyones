package com.metrolist.music.ui.screens.search;

import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences$Key;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.music.constants.AlbumFilter;
import com.metrolist.music.constants.AlbumSortType;
import com.metrolist.music.constants.ArtistFilter;
import com.metrolist.music.constants.ArtistSortType;
import com.metrolist.music.constants.GridItemSize;
import com.metrolist.music.constants.LibraryFilter;
import com.metrolist.music.constants.LibraryViewType;
import com.metrolist.music.constants.LyricsAnimationStyle;
import com.metrolist.music.constants.MiniPlayerBackgroundStyle;
import com.metrolist.music.constants.MixSortType;
import com.metrolist.music.constants.PlayerBackgroundStyle;
import com.metrolist.music.constants.PlaylistSongSortType;
import com.metrolist.music.constants.PlaylistSortType;
import com.metrolist.music.constants.PodcastFilter;
import com.metrolist.music.constants.SearchSource;
import com.metrolist.music.constants.SliderStyle;
import com.metrolist.music.constants.SongFilter;
import com.metrolist.music.constants.SongSortType;
import com.metrolist.music.ui.screens.library.LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$1;
import com.metrolist.music.ui.screens.library.LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$2$1;
import com.metrolist.music.ui.screens.library.LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$1;
import com.metrolist.music.ui.screens.library.LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$2$1;
import com.metrolist.music.ui.screens.library.LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$1;
import com.metrolist.music.ui.screens.library.LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$2$1;
import com.metrolist.music.ui.screens.library.LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.library.LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.library.LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$1;
import com.metrolist.music.ui.screens.library.LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$2$1;
import com.metrolist.music.ui.screens.library.LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$1;
import com.metrolist.music.ui.screens.library.LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$2$1;
import com.metrolist.music.ui.screens.library.LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$1;
import com.metrolist.music.ui.screens.library.LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$2$1;
import com.metrolist.music.ui.screens.library.LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.library.LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.library.LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$1;
import com.metrolist.music.ui.screens.library.LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$2$1;
import com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$1;
import com.metrolist.music.ui.screens.library.LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$2$1;
import com.metrolist.music.ui.screens.library.LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.library.LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.library.LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$1;
import com.metrolist.music.ui.screens.library.LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$2$1;
import com.metrolist.music.ui.screens.library.LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.library.LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.library.LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$1;
import com.metrolist.music.ui.screens.library.LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$2$1;
import com.metrolist.music.ui.screens.library.LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$1;
import com.metrolist.music.ui.screens.library.LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$2$1;
import com.metrolist.music.ui.screens.library.LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.library.LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.library.LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$1;
import com.metrolist.music.ui.screens.library.LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$2$1;
import com.metrolist.music.ui.screens.playlist.AutoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.playlist.AutoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.playlist.CachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.playlist.CachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.playlist.LocalPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.settings.AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$1;
import com.metrolist.music.ui.screens.settings.AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$2$1;
import com.metrolist.music.ui.screens.settings.AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$1;
import com.metrolist.music.ui.screens.settings.AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$2$1;
import com.metrolist.music.ui.screens.settings.AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$1;
import com.metrolist.music.ui.screens.settings.AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$2$1;
import com.metrolist.music.ui.screens.settings.AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$1;
import com.metrolist.music.ui.screens.settings.AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$2$1;
import com.metrolist.music.ui.screens.settings.AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$1;
import com.metrolist.music.ui.screens.settings.AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$2$1;
import com.metrolist.music.ui.screens.settings.AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$1;
import com.metrolist.music.ui.screens.settings.AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$2$1;
import com.metrolist.music.ui.screens.settings.AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$1;
import com.metrolist.music.ui.screens.settings.AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$2$1;
import com.metrolist.music.ui.screens.settings.DarkMode;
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
public final class SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1 implements Flow {
    public final /* synthetic */ Preferences$Key $key$inlined;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* renamed from: com.metrolist.music.ui.screens.search.SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1$1, reason: invalid class name */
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
            return SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1.this.collect(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.ui.screens.search.SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ Preferences$Key $key$inlined;
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.metrolist.music.ui.screens.search.SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:104:0x0183  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x01c8  */
        /* JADX WARN: Removed duplicated region for block: B:142:0x020d  */
        /* JADX WARN: Removed duplicated region for block: B:161:0x0252  */
        /* JADX WARN: Removed duplicated region for block: B:180:0x0297  */
        /* JADX WARN: Removed duplicated region for block: B:199:0x02da  */
        /* JADX WARN: Removed duplicated region for block: B:218:0x031d  */
        /* JADX WARN: Removed duplicated region for block: B:237:0x0362  */
        /* JADX WARN: Removed duplicated region for block: B:256:0x03a5  */
        /* JADX WARN: Removed duplicated region for block: B:275:0x03e8  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:294:0x042b  */
        /* JADX WARN: Removed duplicated region for block: B:313:0x046e  */
        /* JADX WARN: Removed duplicated region for block: B:332:0x04b1  */
        /* JADX WARN: Removed duplicated region for block: B:351:0x04f6  */
        /* JADX WARN: Removed duplicated region for block: B:370:0x0539  */
        /* JADX WARN: Removed duplicated region for block: B:389:0x057e  */
        /* JADX WARN: Removed duplicated region for block: B:408:0x05c1  */
        /* JADX WARN: Removed duplicated region for block: B:427:0x0606  */
        /* JADX WARN: Removed duplicated region for block: B:446:0x0649  */
        /* JADX WARN: Removed duplicated region for block: B:465:0x068e  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:484:0x06d3  */
        /* JADX WARN: Removed duplicated region for block: B:503:0x0716  */
        /* JADX WARN: Removed duplicated region for block: B:522:0x0759  */
        /* JADX WARN: Removed duplicated region for block: B:541:0x079e  */
        /* JADX WARN: Removed duplicated region for block: B:560:0x07e3  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x00f9  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x013e  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1;
            LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$2$1 libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$2$1;
            LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$2$1 libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$2$1;
            LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$2$1 libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$2$1;
            LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$2$1 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$2$1;
            LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$2$1 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$2$1;
            LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$2$1 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$2$1;
            LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$2$1 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$2$1;
            LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$2$1 libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$2$1;
            LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$2$1 libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$2$1;
            LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$2$1 libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$2$1;
            LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$2$1 libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$2$1;
            LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$2$1 libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$2$1;
            LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$2$1 libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$2$1;
            LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$2$1 libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$2$1;
            LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$2$1 libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$2$1;
            LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$2$1 libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$2$1;
            LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$2$1 librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$2$1;
            LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$2$1 librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$2$1;
            AutoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$2$1 autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$2$1;
            CachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$2$1 cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$2$1;
            LocalPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$2$1 localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$2$1;
            LocalPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$2$1 localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$2$1;
            AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$2$1 appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$2$1;
            AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$2$1 appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$2$1;
            AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$2$1 appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$2$1;
            AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$2$1 appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$2$1;
            AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$2$1 appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$2$1;
            AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$2$1 appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$2$1;
            AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$2$1 appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$2$1;
            byte b = this.$r8$classId;
            LibraryFilter libraryFilterValueOf = LibraryFilter.LIBRARY;
            LibraryViewType libraryViewTypeValueOf = LibraryViewType.GRID;
            GridItemSize gridItemSizeValueOf = GridItemSize.BIG;
            SongSortType songSortTypeValueOf = SongSortType.CREATE_DATE;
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
                        SearchSource searchSourceValueOf = SearchSource.ONLINE;
                        if (str != null) {
                            try {
                                searchSourceValueOf = SearchSource.valueOf(str);
                            } catch (IllegalArgumentException unused) {
                            }
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(searchSourceValueOf, anonymousClass1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$2$1) {
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$2$1 = (LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i3 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$2$1.label = i3 - Integer.MIN_VALUE;
                        } else {
                            libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$2$1 = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj3 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$2$1.result;
                    int i4 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i4 == 0) {
                        ResultKt.throwOnFailure(obj3);
                        String str2 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        AlbumFilter albumFilterValueOf = AlbumFilter.LIKED;
                        if (str2 != null) {
                            try {
                                albumFilterValueOf = AlbumFilter.valueOf(str2);
                            } catch (IllegalArgumentException unused2) {
                            }
                        }
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(albumFilterValueOf, libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$2$1) {
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$2$1 = (LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$2$1) continuation;
                        int i5 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$2$1.label;
                        if ((i5 & Integer.MIN_VALUE) != 0) {
                            libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$2$1.label = i5 - Integer.MIN_VALUE;
                        } else {
                            libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$2$1 = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$2$1(this, continuation);
                        }
                    }
                    Object obj4 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$2$1.result;
                    int i6 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$2$1.label;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj4);
                        String str3 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        AlbumSortType albumSortTypeValueOf = AlbumSortType.CREATE_DATE;
                        if (str3 != null) {
                            try {
                                albumSortTypeValueOf = AlbumSortType.valueOf(str3);
                            } catch (IllegalArgumentException unused3) {
                            }
                        }
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$2$1.label = 1;
                        if (flowCollector.emit(albumSortTypeValueOf, libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$2$1) {
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$2$1 = (LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$2$1) continuation;
                        int i7 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$2$1.label;
                        if ((i7 & Integer.MIN_VALUE) != 0) {
                            libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$2$1.label = i7 - Integer.MIN_VALUE;
                        } else {
                            libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$2$1 = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$2$1(this, continuation);
                        }
                    }
                    Object obj5 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$2$1.result;
                    int i8 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$2$1.label;
                    if (i8 == 0) {
                        ResultKt.throwOnFailure(obj5);
                        String str4 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str4 != null) {
                            try {
                                gridItemSizeValueOf = GridItemSize.valueOf(str4);
                            } catch (IllegalArgumentException unused4) {
                            }
                        }
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$2$1.label = 1;
                        if (flowCollector.emit(gridItemSizeValueOf, libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$2$1) {
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$2$1 = (LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i9 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i9 & Integer.MIN_VALUE) != 0) {
                            libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$2$1.label = i9 - Integer.MIN_VALUE;
                        } else {
                            libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$2$1 = new LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj6 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i10 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj6);
                        String str5 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str5 != null) {
                            try {
                                libraryViewTypeValueOf = LibraryViewType.valueOf(str5);
                            } catch (IllegalArgumentException unused5) {
                            }
                        }
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(libraryViewTypeValueOf, libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$2$1) {
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$2$1 = (LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i11 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i11 & Integer.MIN_VALUE) != 0) {
                            libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$2$1.label = i11 - Integer.MIN_VALUE;
                        } else {
                            libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$2$1 = new LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj7 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$2$1.result;
                    int i12 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i12 == 0) {
                        ResultKt.throwOnFailure(obj7);
                        String str6 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        ArtistFilter artistFilterValueOf = ArtistFilter.LIKED;
                        if (str6 != null) {
                            try {
                                artistFilterValueOf = ArtistFilter.valueOf(str6);
                            } catch (IllegalArgumentException unused6) {
                            }
                        }
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(artistFilterValueOf, libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$2$1) {
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$2$1 = (LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$2$1) continuation;
                        int i13 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$2$1.label;
                        if ((i13 & Integer.MIN_VALUE) != 0) {
                            libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$2$1.label = i13 - Integer.MIN_VALUE;
                        } else {
                            libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$2$1 = new LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$2$1(this, continuation);
                        }
                    }
                    Object obj8 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$2$1.result;
                    int i14 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$2$1.label;
                    if (i14 == 0) {
                        ResultKt.throwOnFailure(obj8);
                        String str7 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        ArtistSortType artistSortTypeValueOf = ArtistSortType.CREATE_DATE;
                        if (str7 != null) {
                            try {
                                artistSortTypeValueOf = ArtistSortType.valueOf(str7);
                            } catch (IllegalArgumentException unused7) {
                            }
                        }
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$2$1.label = 1;
                        if (flowCollector.emit(artistSortTypeValueOf, libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$2$1) {
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$2$1 = (LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$2$1) continuation;
                        int i15 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$2$1.label;
                        if ((i15 & Integer.MIN_VALUE) != 0) {
                            libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$2$1.label = i15 - Integer.MIN_VALUE;
                        } else {
                            libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$2$1 = new LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$2$1(this, continuation);
                        }
                    }
                    Object obj9 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$2$1.result;
                    int i16 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$2$1.label;
                    if (i16 == 0) {
                        ResultKt.throwOnFailure(obj9);
                        String str8 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str8 != null) {
                            try {
                                gridItemSizeValueOf = GridItemSize.valueOf(str8);
                            } catch (IllegalArgumentException unused8) {
                            }
                        }
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$2$1.label = 1;
                        if (flowCollector.emit(gridItemSizeValueOf, libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$2$1) {
                        libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$2$1 = (LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i17 = libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i17 & Integer.MIN_VALUE) != 0) {
                            libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$2$1.label = i17 - Integer.MIN_VALUE;
                        } else {
                            libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$2$1 = new LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj10 = libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i18 = libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i18 == 0) {
                        ResultKt.throwOnFailure(obj10);
                        String str9 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        MixSortType mixSortTypeValueOf = MixSortType.CREATE_DATE;
                        if (str9 != null) {
                            try {
                                mixSortTypeValueOf = MixSortType.valueOf(str9);
                            } catch (IllegalArgumentException unused9) {
                            }
                        }
                        libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(mixSortTypeValueOf, libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$2$1) {
                        libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$2$1 = (LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i19 = libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i19 & Integer.MIN_VALUE) != 0) {
                            libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$2$1.label = i19 - Integer.MIN_VALUE;
                        } else {
                            libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$2$1 = new LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj11 = libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$2$1.result;
                    int i20 = libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i20 == 0) {
                        ResultKt.throwOnFailure(obj11);
                        String str10 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str10 != null) {
                            try {
                                gridItemSizeValueOf = GridItemSize.valueOf(str10);
                            } catch (IllegalArgumentException unused10) {
                            }
                        }
                        libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(gridItemSizeValueOf, libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$2$1) {
                        libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$2$1 = (LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i21 = libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i21 & Integer.MIN_VALUE) != 0) {
                            libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$2$1.label = i21 - Integer.MIN_VALUE;
                        } else {
                            libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$2$1 = new LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj12 = libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i22 = libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i22 == 0) {
                        ResultKt.throwOnFailure(obj12);
                        String str11 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        PlaylistSortType playlistSortTypeValueOf = PlaylistSortType.CREATE_DATE;
                        if (str11 != null) {
                            try {
                                playlistSortTypeValueOf = PlaylistSortType.valueOf(str11);
                            } catch (IllegalArgumentException unused11) {
                            }
                        }
                        libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(playlistSortTypeValueOf, libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$2$1) {
                        libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$2$1 = (LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i23 = libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i23 & Integer.MIN_VALUE) != 0) {
                            libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$2$1.label = i23 - Integer.MIN_VALUE;
                        } else {
                            libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$2$1 = new LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj13 = libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$2$1.result;
                    int i24 = libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i24 == 0) {
                        ResultKt.throwOnFailure(obj13);
                        String str12 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str12 != null) {
                            try {
                                gridItemSizeValueOf = GridItemSize.valueOf(str12);
                            } catch (IllegalArgumentException unused12) {
                            }
                        }
                        libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(gridItemSizeValueOf, libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$2$1) {
                        libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$2$1 = (LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i25 = libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i25 & Integer.MIN_VALUE) != 0) {
                            libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$2$1.label = i25 - Integer.MIN_VALUE;
                        } else {
                            libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$2$1 = new LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj14 = libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i26 = libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i26 == 0) {
                        ResultKt.throwOnFailure(obj14);
                        String str13 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        PodcastFilter podcastFilterValueOf = PodcastFilter.EPISODES;
                        if (str13 != null) {
                            try {
                                podcastFilterValueOf = PodcastFilter.valueOf(str13);
                            } catch (IllegalArgumentException unused13) {
                            }
                        }
                        libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(podcastFilterValueOf, libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$2$1) {
                        libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$2$1 = (LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i27 = libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i27 & Integer.MIN_VALUE) != 0) {
                            libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$2$1.label = i27 - Integer.MIN_VALUE;
                        } else {
                            libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$2$1 = new LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj15 = libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$2$1.result;
                    int i28 = libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i28 == 0) {
                        ResultKt.throwOnFailure(obj15);
                        String str14 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str14 != null) {
                            try {
                                songSortTypeValueOf = SongSortType.valueOf(str14);
                            } catch (IllegalArgumentException unused14) {
                            }
                        }
                        libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(songSortTypeValueOf, libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$2$1) {
                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$2$1 = (LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i29 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i29 & Integer.MIN_VALUE) != 0) {
                            libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$2$1.label = i29 - Integer.MIN_VALUE;
                        } else {
                            libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$2$1 = new LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj16 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i30 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i30 == 0) {
                        ResultKt.throwOnFailure(obj16);
                        String str15 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str15 != null) {
                            try {
                                libraryFilterValueOf = LibraryFilter.valueOf(str15);
                            } catch (IllegalArgumentException unused15) {
                            }
                        }
                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(libraryFilterValueOf, libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$2$1) {
                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$2$1 = (LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i31 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i31 & Integer.MIN_VALUE) != 0) {
                            libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$2$1.label = i31 - Integer.MIN_VALUE;
                        } else {
                            libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$2$1 = new LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj17 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$2$1.result;
                    int i32 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i32 == 0) {
                        ResultKt.throwOnFailure(obj17);
                        String str16 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str16 != null) {
                            try {
                                libraryViewTypeValueOf = LibraryViewType.valueOf(str16);
                            } catch (IllegalArgumentException unused16) {
                            }
                        }
                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(libraryViewTypeValueOf, libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$2$1) {
                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$2$1 = (LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$2$1) continuation;
                        int i33 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$2$1.label;
                        if ((i33 & Integer.MIN_VALUE) != 0) {
                            libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$2$1.label = i33 - Integer.MIN_VALUE;
                        } else {
                            libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$2$1 = new LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$2$1(this, continuation);
                        }
                    }
                    Object obj18 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$2$1.result;
                    int i34 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$2$1.label;
                    if (i34 == 0) {
                        ResultKt.throwOnFailure(obj18);
                        String str17 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str17 != null) {
                            try {
                                libraryViewTypeValueOf = LibraryViewType.valueOf(str17);
                            } catch (IllegalArgumentException unused17) {
                            }
                        }
                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$2$1.label = 1;
                        if (flowCollector.emit(libraryViewTypeValueOf, libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$2$1) {
                        librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$2$1 = (LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i35 = librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i35 & Integer.MIN_VALUE) != 0) {
                            librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$2$1.label = i35 - Integer.MIN_VALUE;
                        } else {
                            librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$2$1 = new LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj19 = librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i36 = librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i36 == 0) {
                        ResultKt.throwOnFailure(obj19);
                        String str18 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str18 != null) {
                            try {
                                songSortTypeValueOf = SongSortType.valueOf(str18);
                            } catch (IllegalArgumentException unused18) {
                            }
                        }
                        librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(songSortTypeValueOf, librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$2$1) {
                        librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$2$1 = (LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i37 = librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i37 & Integer.MIN_VALUE) != 0) {
                            librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$2$1.label = i37 - Integer.MIN_VALUE;
                        } else {
                            librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$2$1 = new LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj20 = librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$2$1.result;
                    int i38 = librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i38 == 0) {
                        ResultKt.throwOnFailure(obj20);
                        String str19 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        SongFilter songFilterValueOf = SongFilter.LIKED;
                        if (str19 != null) {
                            try {
                                songFilterValueOf = SongFilter.valueOf(str19);
                            } catch (IllegalArgumentException unused19) {
                            }
                        }
                        librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(songFilterValueOf, librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof AutoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$2$1) {
                        autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$2$1 = (AutoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i39 = autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i39 & Integer.MIN_VALUE) != 0) {
                            autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$2$1.label = i39 - Integer.MIN_VALUE;
                        } else {
                            autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$2$1 = new AutoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj21 = autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i40 = autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i40 == 0) {
                        ResultKt.throwOnFailure(obj21);
                        String str20 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str20 != null) {
                            try {
                                songSortTypeValueOf = SongSortType.valueOf(str20);
                            } catch (IllegalArgumentException unused20) {
                            }
                        }
                        autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(songSortTypeValueOf, autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof CachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$2$1) {
                        cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$2$1 = (CachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i41 = cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i41 & Integer.MIN_VALUE) != 0) {
                            cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$2$1.label = i41 - Integer.MIN_VALUE;
                        } else {
                            cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$2$1 = new CachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj22 = cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i42 = cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i42 == 0) {
                        ResultKt.throwOnFailure(obj22);
                        String str21 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str21 != null) {
                            try {
                                songSortTypeValueOf = SongSortType.valueOf(str21);
                            } catch (IllegalArgumentException unused21) {
                            }
                        }
                        cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(songSortTypeValueOf, cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LocalPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$2$1) {
                        localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$2$1 = (LocalPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i43 = localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i43 & Integer.MIN_VALUE) != 0) {
                            localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$2$1.label = i43 - Integer.MIN_VALUE;
                        } else {
                            localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$2$1 = new LocalPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj23 = localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$2$1.result;
                    int i44 = localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i44 == 0) {
                        ResultKt.throwOnFailure(obj23);
                        String str22 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        DarkMode darkModeValueOf = DarkMode.AUTO;
                        if (str22 != null) {
                            try {
                                darkModeValueOf = DarkMode.valueOf(str22);
                            } catch (IllegalArgumentException unused22) {
                            }
                        }
                        localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(darkModeValueOf, localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof LocalPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$2$1) {
                        localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$2$1 = (LocalPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i45 = localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i45 & Integer.MIN_VALUE) != 0) {
                            localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$2$1.label = i45 - Integer.MIN_VALUE;
                        } else {
                            localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$2$1 = new LocalPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj24 = localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$2$1.result;
                    int i46 = localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i46 == 0) {
                        ResultKt.throwOnFailure(obj24);
                        String str23 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        PlaylistSongSortType playlistSongSortTypeValueOf = PlaylistSongSortType.CUSTOM;
                        if (str23 != null) {
                            try {
                                playlistSongSortTypeValueOf = PlaylistSongSortType.valueOf(str23);
                            } catch (IllegalArgumentException unused23) {
                            }
                        }
                        localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(playlistSongSortTypeValueOf, localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$2$1) {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$2$1 = (AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$2$1) continuation;
                        int i47 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$2$1.label;
                        if ((i47 & Integer.MIN_VALUE) != 0) {
                            appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$2$1.label = i47 - Integer.MIN_VALUE;
                        } else {
                            appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$2$1 = new AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$2$1(this, continuation);
                        }
                    }
                    Object obj25 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$2$1.result;
                    int i48 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$2$1.label;
                    if (i48 == 0) {
                        ResultKt.throwOnFailure(obj25);
                        String str24 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        MiniPlayerBackgroundStyle miniPlayerBackgroundStyleValueOf = MiniPlayerBackgroundStyle.DEFAULT;
                        if (str24 != null) {
                            try {
                                miniPlayerBackgroundStyleValueOf = MiniPlayerBackgroundStyle.valueOf(str24);
                            } catch (IllegalArgumentException unused24) {
                            }
                        }
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$2$1.label = 1;
                        if (flowCollector.emit(miniPlayerBackgroundStyleValueOf, appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$2$1) {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$2$1 = (AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$2$1) continuation;
                        int i49 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$2$1.label;
                        if ((i49 & Integer.MIN_VALUE) != 0) {
                            appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$2$1.label = i49 - Integer.MIN_VALUE;
                        } else {
                            appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$2$1 = new AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$2$1(this, continuation);
                        }
                    }
                    Object obj26 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$2$1.result;
                    int i50 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$2$1.label;
                    if (i50 == 0) {
                        ResultKt.throwOnFailure(obj26);
                        String str25 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        LyricsAnimationStyle lyricsAnimationStyleValueOf = LyricsAnimationStyle.FADE;
                        if (str25 != null) {
                            try {
                                lyricsAnimationStyleValueOf = LyricsAnimationStyle.valueOf(str25);
                            } catch (IllegalArgumentException unused25) {
                            }
                        }
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$2$1.label = 1;
                        if (flowCollector.emit(lyricsAnimationStyleValueOf, appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$2$1) {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$2$1 = (AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$2$1) continuation;
                        int i51 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$2$1.label;
                        if ((i51 & Integer.MIN_VALUE) != 0) {
                            appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$2$1.label = i51 - Integer.MIN_VALUE;
                        } else {
                            appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$2$1 = new AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$2$1(this, continuation);
                        }
                    }
                    Object obj27 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$2$1.result;
                    int i52 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$2$1.label;
                    if (i52 == 0) {
                        ResultKt.throwOnFailure(obj27);
                        String str26 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        SliderStyle sliderStyleValueOf = SliderStyle.DEFAULT;
                        if (str26 != null) {
                            try {
                                sliderStyleValueOf = SliderStyle.valueOf(str26);
                            } catch (IllegalArgumentException unused26) {
                            }
                        }
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$2$1.label = 1;
                        if (flowCollector.emit(sliderStyleValueOf, appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$2$1) {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$2$1 = (AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$2$1) continuation;
                        int i53 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$2$1.label;
                        if ((i53 & Integer.MIN_VALUE) != 0) {
                            appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$2$1.label = i53 - Integer.MIN_VALUE;
                        } else {
                            appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$2$1 = new AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$2$1(this, continuation);
                        }
                    }
                    Object obj28 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$2$1.result;
                    int i54 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$2$1.label;
                    if (i54 == 0) {
                        ResultKt.throwOnFailure(obj28);
                        String str27 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        GridItemSize gridItemSizeValueOf2 = GridItemSize.SMALL;
                        if (str27 != null) {
                            try {
                                gridItemSizeValueOf2 = GridItemSize.valueOf(str27);
                            } catch (IllegalArgumentException unused27) {
                            }
                        }
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$2$1.label = 1;
                        if (flowCollector.emit(gridItemSizeValueOf2, appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$2$1) {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$2$1 = (AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$2$1) continuation;
                        int i55 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$2$1.label;
                        if ((i55 & Integer.MIN_VALUE) != 0) {
                            appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$2$1.label = i55 - Integer.MIN_VALUE;
                        } else {
                            appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$2$1 = new AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$2$1(this, continuation);
                        }
                    }
                    Object obj29 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$2$1.result;
                    int i56 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$2$1.label;
                    if (i56 == 0) {
                        ResultKt.throwOnFailure(obj29);
                        String str28 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        if (str28 != null) {
                            try {
                                libraryFilterValueOf = LibraryFilter.valueOf(str28);
                            } catch (IllegalArgumentException unused28) {
                            }
                        }
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$2$1.label = 1;
                        if (flowCollector.emit(libraryFilterValueOf, appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$2$1) {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$2$1 = (AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$2$1) continuation;
                        int i57 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$2$1.label;
                        if ((i57 & Integer.MIN_VALUE) != 0) {
                            appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$2$1.label = i57 - Integer.MIN_VALUE;
                        } else {
                            appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$2$1 = new AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$2$1(this, continuation);
                        }
                    }
                    Object obj30 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$2$1.result;
                    int i58 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$2$1.label;
                    if (i58 == 0) {
                        ResultKt.throwOnFailure(obj30);
                        String str29 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        UiStyle uiStyleValueOf = UiStyle.EDITORIAL;
                        if (str29 != null) {
                            try {
                                uiStyleValueOf = UiStyle.valueOf(str29);
                            } catch (IllegalArgumentException unused29) {
                            }
                        }
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$2$1.label = 1;
                        if (flowCollector.emit(uiStyleValueOf, appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$2$1) == coroutineSingletons) {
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
                    if (continuation instanceof AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$2$1) {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$2$1 = (AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$2$1) continuation;
                        int i59 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$2$1.label;
                        if ((i59 & Integer.MIN_VALUE) != 0) {
                            appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$2$1.label = i59 - Integer.MIN_VALUE;
                        } else {
                            appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$2$1 = new AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$2$1(this, continuation);
                        }
                    }
                    Object obj31 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$2$1.result;
                    int i60 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$2$1.label;
                    if (i60 == 0) {
                        ResultKt.throwOnFailure(obj31);
                        String str30 = (String) ((MutablePreferences) obj).get(preferences$Key);
                        PlayerBackgroundStyle playerBackgroundStyleValueOf = PlayerBackgroundStyle.DEFAULT;
                        if (str30 != null) {
                            try {
                                playerBackgroundStyleValueOf = PlayerBackgroundStyle.valueOf(str30);
                            } catch (IllegalArgumentException unused30) {
                            }
                        }
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$2$1.label = 1;
                        if (flowCollector.emit(playerBackgroundStyleValueOf, appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$2$1) == coroutineSingletons) {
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

    public SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$1(Flow flow, Preferences$Key preferences$Key, byte b) {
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
        LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$1 libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$1;
        LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$1 libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$1;
        LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$1 libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$1;
        LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$1 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$1;
        LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$1 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$1;
        LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$1 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$1;
        LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$1 libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$1;
        LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$1 libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$1;
        LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$1 libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$1;
        LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$1 libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$1;
        LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$1 libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$1;
        LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$1 libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$1;
        LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$1 libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$1;
        LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$1 libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$1;
        LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$1 libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$1;
        LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$1 libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$1;
        LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$1 librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$1;
        LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$1 librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$1;
        AutoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$1 autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$1;
        CachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$1 cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$1;
        LocalPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$1 localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$1;
        LocalPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$1 localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$1;
        AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$1 appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$1;
        AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$1 appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$1;
        AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$1 appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$1;
        AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$1 appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$1;
        AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$1 appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$1;
        AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$1 appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$1;
        AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$1 appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$1;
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
                if (continuation instanceof LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$1) {
                    libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$1 = (LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$1) continuation;
                    int i3 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$1.label;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$1.label = i3 - Integer.MIN_VALUE;
                    } else {
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$1 = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj2 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$1.result;
                int i4 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$1.label;
                if (i4 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    AnonymousClass2 anonymousClass22 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 1);
                    libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass22, libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$1) {
                    libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$1 = (LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$1) continuation;
                    int i5 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$1.label;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$1.label = i5 - Integer.MIN_VALUE;
                    } else {
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$1 = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$1(this, continuation);
                    }
                }
                Object obj3 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$1.result;
                int i6 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$1.label;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj3);
                    AnonymousClass2 anonymousClass23 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 2);
                    libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$1.label = 1;
                    if (flow.collect(anonymousClass23, libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$5$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$1) {
                    libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$1 = (LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$1) continuation;
                    int i7 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$1.label;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$1.label = i7 - Integer.MIN_VALUE;
                    } else {
                        libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$1 = new LibraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$1(this, continuation);
                    }
                }
                Object obj4 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$1.result;
                int i8 = libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$1.label;
                if (i8 == 0) {
                    ResultKt.throwOnFailure(obj4);
                    AnonymousClass2 anonymousClass24 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 3);
                    libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$1.label = 1;
                    if (flow.collect(anonymousClass24, libraryAlbumsScreenKt$LibraryAlbumsScreen$$inlined$rememberEnumPreference$7$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$1) {
                    libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$1 = (LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i9 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$1.label = i9 - Integer.MIN_VALUE;
                    } else {
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$1 = new LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj5 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$1.result;
                int i10 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj5);
                    AnonymousClass2 anonymousClass25 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 4);
                    libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass25, libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$1) {
                    libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$1 = (LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$1) continuation;
                    int i11 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$1.label;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$1.label = i11 - Integer.MIN_VALUE;
                    } else {
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$1 = new LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj6 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$1.result;
                int i12 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$1.label;
                if (i12 == 0) {
                    ResultKt.throwOnFailure(obj6);
                    AnonymousClass2 anonymousClass26 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 5);
                    libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass26, libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$1) {
                    libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$1 = (LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$1) continuation;
                    int i13 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$1.label;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$1.label = i13 - Integer.MIN_VALUE;
                    } else {
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$1 = new LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$1(this, continuation);
                    }
                }
                Object obj7 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$1.result;
                int i14 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$1.label;
                if (i14 == 0) {
                    ResultKt.throwOnFailure(obj7);
                    AnonymousClass2 anonymousClass27 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 6);
                    libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$1.label = 1;
                    if (flow.collect(anonymousClass27, libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$5$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$1) {
                    libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$1 = (LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$1) continuation;
                    int i15 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$1.label;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$1.label = i15 - Integer.MIN_VALUE;
                    } else {
                        libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$1 = new LibraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$1(this, continuation);
                    }
                }
                Object obj8 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$1.result;
                int i16 = libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$1.label;
                if (i16 == 0) {
                    ResultKt.throwOnFailure(obj8);
                    AnonymousClass2 anonymousClass28 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 7);
                    libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$1.label = 1;
                    if (flow.collect(anonymousClass28, libraryArtistsScreenKt$LibraryArtistsScreen$$inlined$rememberEnumPreference$7$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$1) {
                    libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$1 = (LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i17 = libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$1.label = i17 - Integer.MIN_VALUE;
                    } else {
                        libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$1 = new LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj9 = libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$1.result;
                int i18 = libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i18 == 0) {
                    ResultKt.throwOnFailure(obj9);
                    AnonymousClass2 anonymousClass29 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 8);
                    libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass29, libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$1) {
                    libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$1 = (LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$1) continuation;
                    int i19 = libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$1.label;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$1.label = i19 - Integer.MIN_VALUE;
                    } else {
                        libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$1 = new LibraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj10 = libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$1.result;
                int i20 = libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$1.label;
                if (i20 == 0) {
                    ResultKt.throwOnFailure(obj10);
                    AnonymousClass2 anonymousClass210 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 9);
                    libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass210, libraryMixScreenKt$LibraryMixScreen$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$1) {
                    libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$1 = (LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i21 = libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$1.label = i21 - Integer.MIN_VALUE;
                    } else {
                        libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$1 = new LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj11 = libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$1.result;
                int i22 = libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i22 == 0) {
                    ResultKt.throwOnFailure(obj11);
                    AnonymousClass2 anonymousClass211 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 10);
                    libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass211, libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$1) {
                    libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$1 = (LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$1) continuation;
                    int i23 = libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$1.label;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$1.label = i23 - Integer.MIN_VALUE;
                    } else {
                        libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$1 = new LibraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj12 = libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$1.result;
                int i24 = libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$1.label;
                if (i24 == 0) {
                    ResultKt.throwOnFailure(obj12);
                    AnonymousClass2 anonymousClass212 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 11);
                    libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass212, libraryPlaylistsScreenKt$LibraryPlaylistsScreen$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$1) {
                    libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$1 = (LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i25 = libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$1.label = i25 - Integer.MIN_VALUE;
                    } else {
                        libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$1 = new LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj13 = libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$1.result;
                int i26 = libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i26 == 0) {
                    ResultKt.throwOnFailure(obj13);
                    AnonymousClass2 anonymousClass213 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 12);
                    libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass213, libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$1) {
                    libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$1 = (LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$1) continuation;
                    int i27 = libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$1.label;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$1.label = i27 - Integer.MIN_VALUE;
                    } else {
                        libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$1 = new LibraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj14 = libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$1.result;
                int i28 = libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$1.label;
                if (i28 == 0) {
                    ResultKt.throwOnFailure(obj14);
                    AnonymousClass2 anonymousClass214 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 13);
                    libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass214, libraryPodcastsScreenKt$LibraryPodcastsScreen$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$1) {
                    libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$1 = (LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i29 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$1.label = i29 - Integer.MIN_VALUE;
                    } else {
                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$1 = new LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj15 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$1.result;
                int i30 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i30 == 0) {
                    ResultKt.throwOnFailure(obj15);
                    AnonymousClass2 anonymousClass215 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 14);
                    libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass215, libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$1) {
                    libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$1 = (LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$1) continuation;
                    int i31 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$1.label;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$1.label = i31 - Integer.MIN_VALUE;
                    } else {
                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$1 = new LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj16 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$1.result;
                int i32 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$1.label;
                if (i32 == 0) {
                    ResultKt.throwOnFailure(obj16);
                    AnonymousClass2 anonymousClass216 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 15);
                    libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass216, libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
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
                if (continuation instanceof LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$1) {
                    libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$1 = (LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$1) continuation;
                    int i33 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$1.label;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$1.label = i33 - Integer.MIN_VALUE;
                    } else {
                        libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$1 = new LibraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$1(this, continuation);
                    }
                }
                Object obj17 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$1.result;
                int i34 = libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$1.label;
                if (i34 == 0) {
                    ResultKt.throwOnFailure(obj17);
                    AnonymousClass2 anonymousClass217 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 16);
                    libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$1.label = 1;
                    if (flow.collect(anonymousClass217, libraryScreenKt$LibraryScreen$$inlined$rememberEnumPreference$5$1) == coroutineSingletons) {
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
                if (continuation instanceof LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$1) {
                    librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$1 = (LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i35 = librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$1.label = i35 - Integer.MIN_VALUE;
                    } else {
                        librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$1 = new LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj18 = librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$1.result;
                int i36 = librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i36 == 0) {
                    ResultKt.throwOnFailure(obj18);
                    AnonymousClass2 anonymousClass218 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 17);
                    librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass218, librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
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
                if (continuation instanceof LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$1) {
                    librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$1 = (LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$1) continuation;
                    int i37 = librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$1.label;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$1.label = i37 - Integer.MIN_VALUE;
                    } else {
                        librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$1 = new LibrarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj19 = librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$1.result;
                int i38 = librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$1.label;
                if (i38 == 0) {
                    ResultKt.throwOnFailure(obj19);
                    AnonymousClass2 anonymousClass219 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 18);
                    librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass219, librarySongsScreenKt$LibrarySongsScreen$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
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
                if (continuation instanceof AutoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$1) {
                    autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$1 = (AutoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i39 = autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$1.label = i39 - Integer.MIN_VALUE;
                    } else {
                        autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$1 = new AutoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj20 = autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$1.result;
                int i40 = autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i40 == 0) {
                    ResultKt.throwOnFailure(obj20);
                    AnonymousClass2 anonymousClass220 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 19);
                    autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass220, autoPlaylistScreenKt$AutoPlaylistScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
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
                if (continuation instanceof CachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$1) {
                    cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$1 = (CachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i41 = cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$1.label = i41 - Integer.MIN_VALUE;
                    } else {
                        cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$1 = new CachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj21 = cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$1.result;
                int i42 = cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i42 == 0) {
                    ResultKt.throwOnFailure(obj21);
                    AnonymousClass2 anonymousClass221 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 20);
                    cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass221, cachePlaylistScreenKt$CachePlaylistScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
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
                if (continuation instanceof LocalPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$1) {
                    localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$1 = (LocalPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$1) continuation;
                    int i43 = localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$1.label;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$1.label = i43 - Integer.MIN_VALUE;
                    } else {
                        localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$1 = new LocalPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj22 = localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$1.result;
                int i44 = localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$1.label;
                if (i44 == 0) {
                    ResultKt.throwOnFailure(obj22);
                    AnonymousClass2 anonymousClass222 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 21);
                    localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass222, localPlaylistScreenKt$LocalPlaylistHeader$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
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
                if (continuation instanceof LocalPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$1) {
                    localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$1 = (LocalPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$1) continuation;
                    int i45 = localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$1.label;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$1.label = i45 - Integer.MIN_VALUE;
                    } else {
                        localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$1 = new LocalPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj23 = localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$1.result;
                int i46 = localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$1.label;
                if (i46 == 0) {
                    ResultKt.throwOnFailure(obj23);
                    AnonymousClass2 anonymousClass223 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 22);
                    localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass223, localPlaylistScreenKt$LocalPlaylistScreen$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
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
                if (continuation instanceof AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$1) {
                    appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$1 = (AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$1) continuation;
                    int i47 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$1.label;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$1.label = i47 - Integer.MIN_VALUE;
                    } else {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$1 = new AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$1(this, continuation);
                    }
                }
                Object obj24 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$1.result;
                int i48 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$1.label;
                if (i48 == 0) {
                    ResultKt.throwOnFailure(obj24);
                    AnonymousClass2 anonymousClass224 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 24);
                    appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$1.label = 1;
                    if (flow.collect(anonymousClass224, appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$11$1) == coroutineSingletons) {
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
                if (continuation instanceof AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$1) {
                    appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$1 = (AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$1) continuation;
                    int i49 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$1.label;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$1.label = i49 - Integer.MIN_VALUE;
                    } else {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$1 = new AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$1(this, continuation);
                    }
                }
                Object obj25 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$1.result;
                int i50 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$1.label;
                if (i50 == 0) {
                    ResultKt.throwOnFailure(obj25);
                    AnonymousClass2 anonymousClass225 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 25);
                    appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$1.label = 1;
                    if (flow.collect(anonymousClass225, appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$13$1) == coroutineSingletons) {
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
                if (continuation instanceof AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$1) {
                    appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$1 = (AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$1) continuation;
                    int i51 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$1.label;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$1.label = i51 - Integer.MIN_VALUE;
                    } else {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$1 = new AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$1(this, continuation);
                    }
                }
                Object obj26 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$1.result;
                int i52 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$1.label;
                if (i52 == 0) {
                    ResultKt.throwOnFailure(obj26);
                    AnonymousClass2 anonymousClass226 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 26);
                    appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$1.label = 1;
                    if (flow.collect(anonymousClass226, appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$15$1) == coroutineSingletons) {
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
                if (continuation instanceof AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$1) {
                    appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$1 = (AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$1) continuation;
                    int i53 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$1.label;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$1.label = i53 - Integer.MIN_VALUE;
                    } else {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$1 = new AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$1(this, continuation);
                    }
                }
                Object obj27 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$1.result;
                int i54 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$1.label;
                if (i54 == 0) {
                    ResultKt.throwOnFailure(obj27);
                    AnonymousClass2 anonymousClass227 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 27);
                    appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$1.label = 1;
                    if (flow.collect(anonymousClass227, appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$17$1) == coroutineSingletons) {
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
                if (continuation instanceof AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$1) {
                    appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$1 = (AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$1) continuation;
                    int i55 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$1.label;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$1.label = i55 - Integer.MIN_VALUE;
                    } else {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$1 = new AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$1(this, continuation);
                    }
                }
                Object obj28 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$1.result;
                int i56 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$1.label;
                if (i56 == 0) {
                    ResultKt.throwOnFailure(obj28);
                    AnonymousClass2 anonymousClass228 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 28);
                    appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$1.label = 1;
                    if (flow.collect(anonymousClass228, appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$19$1) == coroutineSingletons) {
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
                if (continuation instanceof AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$1) {
                    appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$1 = (AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$1) continuation;
                    int i57 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$1.label;
                    if ((i57 & Integer.MIN_VALUE) != 0) {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$1.label = i57 - Integer.MIN_VALUE;
                    } else {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$1 = new AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$1(this, continuation);
                    }
                }
                Object obj29 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$1.result;
                int i58 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$1.label;
                if (i58 == 0) {
                    ResultKt.throwOnFailure(obj29);
                    AnonymousClass2 anonymousClass229 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 23);
                    appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$1.label = 1;
                    if (flow.collect(anonymousClass229, appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$1$1) == coroutineSingletons) {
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
                if (continuation instanceof AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$1) {
                    appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$1 = (AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$1) continuation;
                    int i59 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$1.label;
                    if ((i59 & Integer.MIN_VALUE) != 0) {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$1.label = i59 - Integer.MIN_VALUE;
                    } else {
                        appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$1 = new AppearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$1(this, continuation);
                    }
                }
                Object obj30 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$1.result;
                int i60 = appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$1.label;
                if (i60 == 0) {
                    ResultKt.throwOnFailure(obj30);
                    AnonymousClass2 anonymousClass230 = new AnonymousClass2(flowCollector, preferences$Key, (byte) 29);
                    appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$1.label = 1;
                    if (flow.collect(anonymousClass230, appearanceSettingsKt$AppearanceSettings$$inlined$rememberEnumPreference$3$1) == coroutineSingletons) {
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
