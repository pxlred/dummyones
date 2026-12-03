package com.metrolist.music.ui.screens.artist;

import android.content.Context;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.InsetsPaddingValues;
import androidx.compose.foundation.layout.LimitInsets;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.ScrimKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.TextFieldKt$$ExternalSyntheticLambda2;
import androidx.compose.material3.TimePickerKt$$ExternalSyntheticLambda8;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.navigation.NavHostController;
import coil3.util.FileSystemsKt;
import coil3.util.UtilsKt;
import com.google.common.math.IntMath;
import com.metrolist.innertube.models.Album;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.models.WatchEndpoint;
import com.metrolist.innertube.models.YTItem;
import com.metrolist.innertube.pages.ArtistPage;
import com.metrolist.innertube.pages.ArtistSection;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda1;
import com.metrolist.music.MainActivityKt;
import com.metrolist.music.constants.DimensionsKt;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.db.entities.Artist;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.listentogether.ListenTogetherManager;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.playback.queues.YouTubeQueue;
import com.metrolist.music.ui.component.BottomSheetMenuKt;
import com.metrolist.music.ui.component.MenuKt;
import com.metrolist.music.ui.component.MenuState;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda11;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda20;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda8;
import com.metrolist.music.ui.menu.SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda82;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda24;
import com.metrolist.music.ui.screens.AccountScreenKt$AccountScreen$1$1$11$1$1;
import com.metrolist.music.ui.screens.HomeScreenKt$$ExternalSyntheticLambda97;
import com.metrolist.music.ui.screens.LoginScreenKt$$ExternalSyntheticLambda3;
import com.metrolist.music.ui.screens.LoginScreenKt$$ExternalSyntheticLambda4;
import com.metrolist.music.ui.screens.StatsScreenKt$$ExternalSyntheticLambda9;
import com.metrolist.music.ui.utils.AppBarKt;
import com.metrolist.music.utils.ArtistNameAliases;
import com.metrolist.music.utils.DataStoreKt$rememberPreference$1$1;
import com.metrolist.music.viewmodels.ArtistViewModel;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.text.HexFormatKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class ArtistScreenKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x05d9  */
    /* JADX WARN: Type inference failed for: r11v42, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ArtistScreen(NavHostController navHostController, ArtistViewModel artistViewModel, Composer composer, final int i) {
        GapComposer gapComposer;
        final ArtistViewModel artistViewModel2;
        final ArtistViewModel artistViewModel3;
        String str;
        MutableState mutableState;
        Object obj;
        DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1;
        DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$12;
        State state;
        boolean z;
        Object obj2;
        final MutableState mutableState2;
        Context context;
        NeverEqualPolicy neverEqualPolicy;
        State state2;
        SongItem songItem;
        ArtistPage artistPage;
        MutableState mutableState3;
        String str2;
        boolean z2;
        PlayerConnection playerConnection;
        MutableState mutableState4;
        GapComposer gapComposer2;
        ArtistViewModel artistViewModel4;
        boolean z3;
        boolean z4;
        ?? r11;
        boolean zChanged;
        NeverEqualPolicy neverEqualPolicy2;
        Object obj3;
        BoxScopeInstance boxScopeInstance;
        Modifier.Companion companion;
        String str3;
        boolean z5;
        State state3;
        ArtistViewModel artistViewModel5;
        TopAppBarColors defaultTopAppBarColors$material3;
        GapComposer gapComposer3;
        boolean z6;
        final NavHostController navHostController2 = navHostController;
        navHostController2.getClass();
        GapComposer gapComposer4 = (GapComposer) composer;
        gapComposer4.startRestartGroup(-1240809037);
        int i2 = (gapComposer4.changedInstance(navHostController2) ? 4 : 2) | i | 16;
        final byte b = 0;
        if (gapComposer4.shouldExecute(i2 & 1, (i2 & 19) != 18)) {
            gapComposer4.startDefaults();
            if ((i & 1) == 0 || gapComposer4.getDefaultsInvalid()) {
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) gapComposer4.consume(LocalViewModelStoreOwner.LocalViewModelStoreOwner);
                if (viewModelStoreOwner == null) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                artistViewModel3 = (ArtistViewModel) UtilsKt.viewModel(Reflection.getOrCreateKotlinClass(ArtistViewModel.class), viewModelStoreOwner, MathKt.rememberHiltViewModelFactory(ViewModelKt.getViewModelProviderFactory(viewModelStoreOwner), gapComposer4), ViewModelKt.getViewModelCreationExtras(viewModelStoreOwner), gapComposer4);
            } else {
                gapComposer4.skipToGroupEnd();
                artistViewModel3 = artistViewModel;
            }
            gapComposer4.endDefaults();
            Context context2 = (Context) gapComposer4.consume(AndroidCompositionLocals_androidKt.LocalContext);
            final MenuState menuState = (MenuState) gapComposer4.consume(BottomSheetMenuKt.LocalMenuState);
            final HapticFeedback hapticFeedback = (HapticFeedback) gapComposer4.consume(CompositionLocalsKt.LocalHapticFeedback);
            Object objRememberedValue = gapComposer4.rememberedValue();
            NeverEqualPolicy neverEqualPolicy3 = Composer.Companion.Empty;
            Object obj4 = objRememberedValue;
            if (objRememberedValue == neverEqualPolicy3) {
                CoroutineScope coroutineScopeCreateCompositionCoroutineScope = Stack.createCompositionCoroutineScope(gapComposer4);
                gapComposer4.updateRememberedValue(coroutineScopeCreateCompositionCoroutineScope);
                obj4 = coroutineScopeCreateCompositionCoroutineScope;
            }
            final CoroutineScope coroutineScope = (CoroutineScope) obj4;
            final PlayerConnection playerConnection2 = (PlayerConnection) gapComposer4.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection2 == null) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer4.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2(navHostController2, artistViewModel3, i, b) { // from class: com.metrolist.music.ui.screens.artist.ArtistScreenKt$$ExternalSyntheticLambda0
                        public final /* synthetic */ byte $r8$classId;
                        public final /* synthetic */ NavHostController f$0;
                        public final /* synthetic */ ArtistViewModel f$1;

                        {
                            this.$r8$classId = b;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj5, Object obj6) {
                            byte b2 = this.$r8$classId;
                            Unit unit = Unit.INSTANCE;
                            ArtistViewModel artistViewModel6 = this.f$1;
                            NavHostController navHostController3 = this.f$0;
                            Composer composer2 = (Composer) obj5;
                            ((Integer) obj6).getClass();
                            switch (b2) {
                                case 0:
                                    ArtistScreenKt.ArtistScreen(navHostController3, artistViewModel6, composer2, Stack.updateChangedFlags(1));
                                    break;
                                default:
                                    ArtistScreenKt.ArtistScreen(navHostController3, artistViewModel6, composer2, Stack.updateChangedFlags(1));
                                    break;
                            }
                            return unit;
                        }
                    };
                    return;
                }
                return;
            }
            ListenTogetherManager listenTogetherManager = (ListenTogetherManager) gapComposer4.consume(MainActivityKt.LocalListenTogetherManager);
            boolean z7 = (listenTogetherManager == null || !listenTogetherManager.client.isInRoom() || listenTogetherManager.isHost()) ? false : true;
            final MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle(playerConnection2.isEffectivelyPlaying, gapComposer4);
            final MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle(playerConnection2.mediaMetadata, gapComposer4);
            final ArtistPage artistPage2 = (ArtistPage) artistViewModel3.artistPage$delegate.getValue();
            final MutableState mutableStateCollectAsStateWithLifecycle3 = FileSystemsKt.collectAsStateWithLifecycle(artistViewModel3.libraryArtist, gapComposer4);
            Map map = (Map) gapComposer4.consume(MainActivityKt.LocalArtistNameAliases);
            ArtistNameAliases artistNameAliases = ArtistNameAliases.INSTANCE;
            String str4 = artistViewModel3.artistId;
            if (artistPage2 == null || (str = artistPage2.artist.title) == null) {
                Artist artist = (Artist) mutableStateCollectAsStateWithLifecycle3.getValue();
                str = artist != null ? artist.artist.name : null;
                if (str == null) {
                    str = "";
                }
            }
            String strResolve = ArtistNameAliases.resolve(str4, str, map);
            if (strResolve.length() == 0) {
                strResolve = null;
            }
            MutableState mutableStateCollectAsStateWithLifecycle4 = FileSystemsKt.collectAsStateWithLifecycle(artistViewModel3.librarySongs, gapComposer4);
            final MutableState mutableStateCollectAsStateWithLifecycle5 = FileSystemsKt.collectAsStateWithLifecycle(artistViewModel3.libraryAlbums, gapComposer4);
            final MutableState mutableStateCollectAsStateWithLifecycle6 = FileSystemsKt.collectAsStateWithLifecycle(artistViewModel3.isChannelSubscribed, gapComposer4);
            final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.HideExplicitKey, Boolean.FALSE, gapComposer4, 48);
            Preferences$Key preferences$Key = PreferenceKeysKt.ShowArtistDescriptionKey;
            Boolean bool = Boolean.TRUE;
            final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference2 = com.metrolist.music.utils.UtilsKt.rememberPreference(preferences$Key, bool, gapComposer4, 48);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference3 = com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.ShowArtistSubscriberCountKey, bool, gapComposer4, 48);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference4 = com.metrolist.music.utils.UtilsKt.rememberPreference(PreferenceKeysKt.ShowMonthlyListenersKey, bool, gapComposer4, 48);
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(gapComposer4);
            Object objRememberedValue2 = gapComposer4.rememberedValue();
            Object obj5 = objRememberedValue2;
            if (objRememberedValue2 == neverEqualPolicy3) {
                SnackbarHostState snackbarHostState = new SnackbarHostState();
                gapComposer4.updateRememberedValue(snackbarHostState);
                obj5 = snackbarHostState;
            }
            SnackbarHostState snackbarHostState2 = (SnackbarHostState) obj5;
            Object[] objArr = new Object[0];
            Object objRememberedValue3 = gapComposer4.rememberedValue();
            if (objRememberedValue3 == neverEqualPolicy3) {
                mutableState = mutableStateCollectAsStateWithLifecycle4;
                LoginScreenKt$$ExternalSyntheticLambda4 loginScreenKt$$ExternalSyntheticLambda4 = new LoginScreenKt$$ExternalSyntheticLambda4((byte) 17);
                gapComposer4.updateRememberedValue(loginScreenKt$$ExternalSyntheticLambda4);
                obj = loginScreenKt$$ExternalSyntheticLambda4;
            } else {
                mutableState = mutableStateCollectAsStateWithLifecycle4;
                obj = objRememberedValue3;
            }
            MutableState mutableState5 = (MutableState) SaverKt.rememberSaveable(objArr, (Function0) obj, gapComposer4, 48);
            Density density = (Density) gapComposer4.consume(CompositionLocalsKt.LocalDensity);
            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
            float fMo125calculateTopPaddingD9Ej5fM = OffsetKt.asPaddingValues(OffsetKt.current(gapComposer4).systemBars, gapComposer4).mo125calculateTopPaddingD9Ej5fM();
            SpringSpec springSpec = DimensionsKt.NavigationBarAnimationSpec;
            density.mo75roundToPx0680j_4(fMo125calculateTopPaddingD9Ej5fM + 64.0f + CropImageView.DEFAULT_ASPECT_RATIO);
            Object objRememberedValue4 = gapComposer4.rememberedValue();
            Object obj6 = objRememberedValue4;
            if (objRememberedValue4 == neverEqualPolicy3) {
                DerivedSnapshotState derivedSnapshotStateDerivedStateOf = SnapshotStateKt__DerivedStateKt.derivedStateOf(new LazyListKt$$ExternalSyntheticLambda0(lazyListStateRememberLazyListState, (byte) 5));
                gapComposer4.updateRememberedValue(derivedSnapshotStateDerivedStateOf);
                obj6 = derivedSnapshotStateDerivedStateOf;
            }
            State state4 = (State) obj6;
            boolean zChanged2 = gapComposer4.changed(artistPage2 != null ? artistPage2.sections : null);
            Object objRememberedValue5 = gapComposer4.rememberedValue();
            if (zChanged2 || objRememberedValue5 == neverEqualPolicy3) {
                if (artistPage2 != null) {
                    List list = artistPage2.sections;
                    state = state4;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        List list2 = ((ArtistSection) it.next()).items;
                        Iterator it2 = it;
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj7 : list2) {
                            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$13 = dataStoreKt$rememberPreference$1$1RememberPreference4;
                            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$14 = dataStoreKt$rememberPreference$1$1RememberPreference3;
                            if (hashSet.add(((YTItem) obj7).getId())) {
                                arrayList2.add(obj7);
                            }
                            dataStoreKt$rememberPreference$1$1RememberPreference4 = dataStoreKt$rememberPreference$1$13;
                            dataStoreKt$rememberPreference$1$1RememberPreference3 = dataStoreKt$rememberPreference$1$14;
                        }
                        arrayList.add(arrayList2);
                        it = it2;
                    }
                    dataStoreKt$rememberPreference$1$1 = dataStoreKt$rememberPreference$1$1RememberPreference4;
                    dataStoreKt$rememberPreference$1$12 = dataStoreKt$rememberPreference$1$1RememberPreference3;
                    objRememberedValue5 = arrayList;
                } else {
                    dataStoreKt$rememberPreference$1$1 = dataStoreKt$rememberPreference$1$1RememberPreference4;
                    dataStoreKt$rememberPreference$1$12 = dataStoreKt$rememberPreference$1$1RememberPreference3;
                    state = state4;
                    objRememberedValue5 = EmptyList.INSTANCE;
                }
                gapComposer4.updateRememberedValue(objRememberedValue5);
            } else {
                dataStoreKt$rememberPreference$1$1 = dataStoreKt$rememberPreference$1$1RememberPreference4;
                dataStoreKt$rememberPreference$1$12 = dataStoreKt$rememberPreference$1$1RememberPreference3;
                state = state4;
            }
            final List list3 = (List) objRememberedValue5;
            Artist artist2 = (Artist) mutableStateCollectAsStateWithLifecycle3.getValue();
            boolean zChanged3 = gapComposer4.changed(mutableState5) | gapComposer4.changed(mutableStateCollectAsStateWithLifecycle3);
            Object objRememberedValue6 = gapComposer4.rememberedValue();
            if (zChanged3 || objRememberedValue6 == neverEqualPolicy3) {
                z = false;
                ArtistScreenKt$ArtistScreen$1$1 artistScreenKt$ArtistScreen$1$1 = new ArtistScreenKt$ArtistScreen$1$1(mutableStateCollectAsStateWithLifecycle3, mutableState5, null, (byte) 0);
                gapComposer4.updateRememberedValue(artistScreenKt$ArtistScreen$1$1);
                obj2 = artistScreenKt$ArtistScreen$1$1;
            } else {
                z = false;
                obj2 = objRememberedValue6;
            }
            Stack.LaunchedEffect(gapComposer4, artist2, (Function2) obj2);
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, z);
            int iHashCode = Long.hashCode(gapComposer4.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer4.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer4, fillElement);
            ComposeUiNode.Companion.getClass();
            gapComposer4.startReusableNode();
            if (gapComposer4.inserting) {
                gapComposer4.createNode(LayoutNode.Constructor);
            } else {
                gapComposer4.useNode();
            }
            Stack.m390setimpl(gapComposer4, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer4, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(gapComposer4, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(gapComposer4);
            Stack.m390setimpl(gapComposer4, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            InsetsPaddingValues insetsPaddingValuesAsPaddingValues = OffsetKt.asPaddingValues((WindowInsets) gapComposer4.consume(MainActivityKt.LocalPlayerAwareWindowInsets), gapComposer4);
            final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$15 = dataStoreKt$rememberPreference$1$12;
            final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$16 = dataStoreKt$rememberPreference$1$1;
            final MutableState mutableState6 = mutableState;
            final String str5 = strResolve;
            boolean zChangedInstance = gapComposer4.changedInstance(artistPage2) | gapComposer4.changed(mutableState5) | gapComposer4.changed(mutableStateCollectAsStateWithLifecycle3) | gapComposer4.changed(strResolve) | gapComposer4.changed(mutableStateCollectAsStateWithLifecycle6) | gapComposer4.changedInstance(artistViewModel3) | gapComposer4.changed(z7) | gapComposer4.changedInstance(playerConnection2) | gapComposer4.changed(dataStoreKt$rememberPreference$1$1RememberPreference2) | gapComposer4.changed(dataStoreKt$rememberPreference$1$15) | gapComposer4.changed(dataStoreKt$rememberPreference$1$16) | gapComposer4.changed(mutableState6) | gapComposer4.changedInstance(navHostController) | gapComposer4.changed(dataStoreKt$rememberPreference$1$1RememberPreference) | gapComposer4.changed(mutableStateCollectAsStateWithLifecycle2) | gapComposer4.changed(mutableStateCollectAsStateWithLifecycle) | gapComposer4.changedInstance(hapticFeedback) | gapComposer4.changed(menuState) | gapComposer4.changed(mutableStateCollectAsStateWithLifecycle5) | gapComposer4.changedInstance(coroutineScope) | gapComposer4.changedInstance(list3);
            Object objRememberedValue7 = gapComposer4.rememberedValue();
            if (zChangedInstance || objRememberedValue7 == neverEqualPolicy3) {
                final ArtistViewModel artistViewModel6 = artistViewModel3;
                mutableState2 = mutableState5;
                context = context2;
                neverEqualPolicy = neverEqualPolicy3;
                state2 = state;
                navHostController2 = navHostController;
                final boolean z8 = z7;
                songItem = null;
                objRememberedValue7 = new Function1() { // from class: com.metrolist.music.ui.screens.artist.ArtistScreenKt$$ExternalSyntheticLambda5
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r4v17, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r4v18, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r4v20, types: [java.util.ArrayList] */
                    /* JADX WARN: Type inference failed for: r6v1 */
                    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, byte] */
                    /* JADX WARN: Type inference failed for: r6v6 */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj8) {
                        boolean z9;
                        MenuState menuState2;
                        State state5;
                        State state6;
                        CoroutineScope coroutineScope2;
                        MutableState mutableState7;
                        List arrayList3;
                        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj8;
                        lazyListIntervalContent.getClass();
                        ArtistPage artistPage3 = artistPage2;
                        MutableState mutableState8 = mutableState2;
                        if (artistPage3 != null || ArtistScreenKt.ArtistScreen$lambda$14(mutableState8)) {
                            MutableState mutableState9 = mutableStateCollectAsStateWithLifecycle3;
                            String str6 = str5;
                            final ArtistViewModel artistViewModel7 = artistViewModel6;
                            boolean z10 = z8;
                            State state7 = mutableStateCollectAsStateWithLifecycle6;
                            PlayerConnection playerConnection3 = playerConnection2;
                            TimePickerKt$$ExternalSyntheticLambda8 timePickerKt$$ExternalSyntheticLambda8 = new TimePickerKt$$ExternalSyntheticLambda8(artistPage3, mutableState9, str6, artistViewModel7, z10, state7, mutableState8, playerConnection3);
                            final boolean z11 = z10;
                            final PlayerConnection playerConnection4 = playerConnection3;
                            final ?? r6 = 1;
                            LazyListIntervalContent.item$default(lazyListIntervalContent, "header", null, new ComposableLambdaImpl(true, -895456940, timePickerKt$$ExternalSyntheticLambda8), 2);
                            if (!ArtistScreenKt.ArtistScreen$lambda$14(mutableState8)) {
                                MutableState mutableState10 = dataStoreKt$rememberPreference$1$1RememberPreference2;
                                boolean zBooleanValue = ((Boolean) mutableState10.getValue()).booleanValue();
                                MutableState mutableState11 = dataStoreKt$rememberPreference$1$15;
                                MutableState mutableState12 = dataStoreKt$rememberPreference$1$16;
                                if (zBooleanValue || ((Boolean) mutableState11.getValue()).booleanValue() || ((Boolean) mutableState12.getValue()).booleanValue()) {
                                    String str7 = artistPage3 != null ? artistPage3.description : null;
                                    List list4 = artistPage3 != null ? artistPage3.descriptionRuns : null;
                                    String str8 = artistPage3 != null ? artistPage3.subscriberCountText : null;
                                    String str9 = artistPage3 != null ? artistPage3.monthlyListenerCount : null;
                                    if ((((Boolean) mutableState10.getValue()).booleanValue() && str7 != null && str7.length() != 0) || ((((Boolean) mutableState11.getValue()).booleanValue() && str8 != null && str8.length() != 0) || (((Boolean) mutableState12.getValue()).booleanValue() && str9 != null && str9.length() != 0))) {
                                        LazyListIntervalContent.item$default(lazyListIntervalContent, "about_artist", null, new ComposableLambdaImpl(true, -601534306, new SongMenuKt$$ExternalSyntheticLambda8(str7, list4, str8, str9, mutableState10, mutableState11, mutableState12)), 2);
                                    }
                                }
                            }
                            if (artistPage3 == null && !((Boolean) mutableState8.getValue()).booleanValue()) {
                                LazyListIntervalContent.item$default(lazyListIntervalContent, "section_shimmer", null, ArtistItemsScreenKt.f342lambda$198786494, 2);
                            }
                            boolean zBooleanValue2 = ((Boolean) mutableState8.getValue()).booleanValue();
                            final byte b2 = 0;
                            final NavHostController navHostController3 = navHostController2;
                            final HapticFeedback hapticFeedback2 = hapticFeedback;
                            MenuState menuState3 = menuState;
                            State state8 = mutableStateCollectAsStateWithLifecycle2;
                            State state9 = mutableStateCollectAsStateWithLifecycle;
                            final CoroutineScope coroutineScope3 = coroutineScope;
                            if (zBooleanValue2) {
                                State state10 = mutableState6;
                                boolean zIsEmpty = ((List) state10.getValue()).isEmpty();
                                MutableState mutableState13 = dataStoreKt$rememberPreference$1$1RememberPreference;
                                if (zIsEmpty) {
                                    menuState2 = menuState3;
                                    state5 = state8;
                                    state6 = state9;
                                    coroutineScope2 = coroutineScope3;
                                    mutableState7 = mutableState13;
                                } else {
                                    LazyListIntervalContent.item$default(lazyListIntervalContent, "local_songs_title", null, new ComposableLambdaImpl(true, 2143797222, new Function3() { // from class: com.metrolist.music.ui.screens.artist.ArtistScreenKt$$ExternalSyntheticLambda16
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj9, Object obj10, Object obj11) {
                                            byte b3 = b2;
                                            Unit unit = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy4 = Composer.Companion.Empty;
                                            final NavHostController navHostController4 = navHostController3;
                                            final ArtistViewModel artistViewModel8 = artistViewModel7;
                                            final byte b4 = 1;
                                            Object[] objArr2 = 0;
                                            switch (b3) {
                                                case 0:
                                                    Composer composer2 = (Composer) obj10;
                                                    int iIntValue = ((Integer) obj11).intValue();
                                                    ((LazyItemScopeImpl) obj9).getClass();
                                                    GapComposer gapComposer5 = (GapComposer) composer2;
                                                    if (!gapComposer5.shouldExecute(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                        gapComposer5.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        String strStringResource = MathKt.stringResource(R.string.songs, gapComposer5);
                                                        boolean zChangedInstance2 = gapComposer5.changedInstance(navHostController4) | gapComposer5.changedInstance(artistViewModel8);
                                                        Object objRememberedValue8 = gapComposer5.rememberedValue();
                                                        if (zChangedInstance2 || objRememberedValue8 == neverEqualPolicy4) {
                                                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                                                            objRememberedValue8 = new Function0() { // from class: com.metrolist.music.ui.screens.artist.ArtistScreenKt$$ExternalSyntheticLambda24
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    byte b5 = objArr3;
                                                                    Unit unit2 = Unit.INSTANCE;
                                                                    ArtistViewModel artistViewModel9 = artistViewModel8;
                                                                    NavHostController navHostController5 = navHostController4;
                                                                    switch (b5) {
                                                                        case 0:
                                                                            NavHostController.navigate$default(navHostController5, "artist/" + artistViewModel9.artistId + "/songs");
                                                                            break;
                                                                        default:
                                                                            NavHostController.navigate$default(navHostController5, "artist/" + artistViewModel9.artistId + "/albums");
                                                                            break;
                                                                    }
                                                                    return unit2;
                                                                }
                                                            };
                                                            gapComposer5.updateRememberedValue(objRememberedValue8);
                                                        }
                                                        MenuKt.NavigationTitle(strStringResource, Modifier.Companion.$$INSTANCE, null, null, (Function0) objRememberedValue8, null, gapComposer5, 48, 44);
                                                        break;
                                                    }
                                                default:
                                                    Composer composer3 = (Composer) obj10;
                                                    int iIntValue2 = ((Integer) obj11).intValue();
                                                    ((LazyItemScopeImpl) obj9).getClass();
                                                    GapComposer gapComposer6 = (GapComposer) composer3;
                                                    if (!gapComposer6.shouldExecute(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                        gapComposer6.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        String strStringResource2 = MathKt.stringResource(R.string.albums, gapComposer6);
                                                        boolean zChangedInstance3 = gapComposer6.changedInstance(navHostController4) | gapComposer6.changedInstance(artistViewModel8);
                                                        Object objRememberedValue9 = gapComposer6.rememberedValue();
                                                        if (zChangedInstance3 || objRememberedValue9 == neverEqualPolicy4) {
                                                            objRememberedValue9 = new Function0() { // from class: com.metrolist.music.ui.screens.artist.ArtistScreenKt$$ExternalSyntheticLambda24
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    byte b5 = b4;
                                                                    Unit unit2 = Unit.INSTANCE;
                                                                    ArtistViewModel artistViewModel9 = artistViewModel8;
                                                                    NavHostController navHostController5 = navHostController4;
                                                                    switch (b5) {
                                                                        case 0:
                                                                            NavHostController.navigate$default(navHostController5, "artist/" + artistViewModel9.artistId + "/songs");
                                                                            break;
                                                                        default:
                                                                            NavHostController.navigate$default(navHostController5, "artist/" + artistViewModel9.artistId + "/albums");
                                                                            break;
                                                                    }
                                                                    return unit2;
                                                                }
                                                            };
                                                            gapComposer6.updateRememberedValue(objRememberedValue9);
                                                        }
                                                        MenuKt.NavigationTitle(strStringResource2, Modifier.Companion.$$INSTANCE, null, null, (Function0) objRememberedValue9, null, gapComposer6, 48, 44);
                                                        break;
                                                    }
                                            }
                                            return unit;
                                        }
                                    }), 2);
                                    if (((Boolean) mutableState13.getValue()).booleanValue()) {
                                        List list5 = (List) state10.getValue();
                                        arrayList3 = new ArrayList();
                                        for (Object obj9 : list5) {
                                            if (!((Song) obj9).song.explicit) {
                                                arrayList3.add(obj9);
                                            }
                                        }
                                    } else {
                                        arrayList3 = (List) state10.getValue();
                                    }
                                    HomeScreenKt$$ExternalSyntheticLambda97 homeScreenKt$$ExternalSyntheticLambda97 = new HomeScreenKt$$ExternalSyntheticLambda97((byte) 18);
                                    int size = arrayList3.size();
                                    ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1 = new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(homeScreenKt$$ExternalSyntheticLambda97, arrayList3, (byte) 2);
                                    SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3 songMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3 = new SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3(arrayList3, (byte) 27);
                                    coroutineScope2 = coroutineScope3;
                                    menuState2 = menuState3;
                                    state5 = state8;
                                    mutableState7 = mutableState13;
                                    ArtistScreenKt$ArtistScreen$lambda$21$0$0$$inlined$itemsIndexed$3 artistScreenKt$ArtistScreen$lambda$21$0$0$$inlined$itemsIndexed$3 = new ArtistScreenKt$ArtistScreen$lambda$21$0$0$$inlined$itemsIndexed$3(arrayList3, hapticFeedback2, menuState2, z11, state5, playerConnection4, str6, state10, state9);
                                    state6 = state9;
                                    r6 = 1;
                                    lazyListIntervalContent.items(size, artistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1, songMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3, new ComposableLambdaImpl(true, 2039820996, artistScreenKt$ArtistScreen$lambda$21$0$0$$inlined$itemsIndexed$3));
                                }
                                State state11 = mutableStateCollectAsStateWithLifecycle5;
                                if (!((List) state11.getValue()).isEmpty()) {
                                    LazyListIntervalContent.item$default(lazyListIntervalContent, "local_albums_title", null, new ComposableLambdaImpl(r6, 2099312271, new Function3() { // from class: com.metrolist.music.ui.screens.artist.ArtistScreenKt$$ExternalSyntheticLambda16
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj92, Object obj10, Object obj11) {
                                            byte b3 = r6;
                                            Unit unit = Unit.INSTANCE;
                                            NeverEqualPolicy neverEqualPolicy4 = Composer.Companion.Empty;
                                            final NavHostController navHostController4 = navHostController3;
                                            final ArtistViewModel artistViewModel8 = artistViewModel7;
                                            final byte b4 = 1;
                                            Object[] objArr2 = 0;
                                            switch (b3) {
                                                case 0:
                                                    Composer composer2 = (Composer) obj10;
                                                    int iIntValue = ((Integer) obj11).intValue();
                                                    ((LazyItemScopeImpl) obj92).getClass();
                                                    GapComposer gapComposer5 = (GapComposer) composer2;
                                                    if (!gapComposer5.shouldExecute(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                        gapComposer5.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        String strStringResource = MathKt.stringResource(R.string.songs, gapComposer5);
                                                        boolean zChangedInstance2 = gapComposer5.changedInstance(navHostController4) | gapComposer5.changedInstance(artistViewModel8);
                                                        Object objRememberedValue8 = gapComposer5.rememberedValue();
                                                        if (zChangedInstance2 || objRememberedValue8 == neverEqualPolicy4) {
                                                            final byte objArr3 = objArr2 == true ? 1 : 0;
                                                            objRememberedValue8 = new Function0() { // from class: com.metrolist.music.ui.screens.artist.ArtistScreenKt$$ExternalSyntheticLambda24
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    byte b5 = objArr3;
                                                                    Unit unit2 = Unit.INSTANCE;
                                                                    ArtistViewModel artistViewModel9 = artistViewModel8;
                                                                    NavHostController navHostController5 = navHostController4;
                                                                    switch (b5) {
                                                                        case 0:
                                                                            NavHostController.navigate$default(navHostController5, "artist/" + artistViewModel9.artistId + "/songs");
                                                                            break;
                                                                        default:
                                                                            NavHostController.navigate$default(navHostController5, "artist/" + artistViewModel9.artistId + "/albums");
                                                                            break;
                                                                    }
                                                                    return unit2;
                                                                }
                                                            };
                                                            gapComposer5.updateRememberedValue(objRememberedValue8);
                                                        }
                                                        MenuKt.NavigationTitle(strStringResource, Modifier.Companion.$$INSTANCE, null, null, (Function0) objRememberedValue8, null, gapComposer5, 48, 44);
                                                        break;
                                                    }
                                                default:
                                                    Composer composer3 = (Composer) obj10;
                                                    int iIntValue2 = ((Integer) obj11).intValue();
                                                    ((LazyItemScopeImpl) obj92).getClass();
                                                    GapComposer gapComposer6 = (GapComposer) composer3;
                                                    if (!gapComposer6.shouldExecute(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                        gapComposer6.skipToGroupEnd();
                                                        break;
                                                    } else {
                                                        String strStringResource2 = MathKt.stringResource(R.string.albums, gapComposer6);
                                                        boolean zChangedInstance3 = gapComposer6.changedInstance(navHostController4) | gapComposer6.changedInstance(artistViewModel8);
                                                        Object objRememberedValue9 = gapComposer6.rememberedValue();
                                                        if (zChangedInstance3 || objRememberedValue9 == neverEqualPolicy4) {
                                                            objRememberedValue9 = new Function0() { // from class: com.metrolist.music.ui.screens.artist.ArtistScreenKt$$ExternalSyntheticLambda24
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    byte b5 = b4;
                                                                    Unit unit2 = Unit.INSTANCE;
                                                                    ArtistViewModel artistViewModel9 = artistViewModel8;
                                                                    NavHostController navHostController5 = navHostController4;
                                                                    switch (b5) {
                                                                        case 0:
                                                                            NavHostController.navigate$default(navHostController5, "artist/" + artistViewModel9.artistId + "/songs");
                                                                            break;
                                                                        default:
                                                                            NavHostController.navigate$default(navHostController5, "artist/" + artistViewModel9.artistId + "/albums");
                                                                            break;
                                                                    }
                                                                    return unit2;
                                                                }
                                                            };
                                                            gapComposer6.updateRememberedValue(objRememberedValue9);
                                                        }
                                                        MenuKt.NavigationTitle(strStringResource2, Modifier.Companion.$$INSTANCE, null, null, (Function0) objRememberedValue9, null, gapComposer6, 48, 44);
                                                        break;
                                                    }
                                            }
                                            return unit;
                                        }
                                    }), 2);
                                    LazyListIntervalContent.item$default(lazyListIntervalContent, "local_albums_list", null, new ComposableLambdaImpl(r6, 1723651320, new AlbumMenuKt$$ExternalSyntheticLambda20(state5, state6, hapticFeedback2, menuState2, navHostController3, coroutineScope2, mutableState7, state11)), 2);
                                }
                            } else {
                                final MenuState menuState4 = menuState3;
                                final State state12 = state8;
                                final State state13 = state9;
                                if (artistPage3 != null) {
                                    final int i3 = 0;
                                    for (Object obj10 : artistPage3.sections) {
                                        int i4 = i3 + 1;
                                        if (i3 < 0) {
                                            CollectionsKt__IterablesKt.throwIndexOverflow();
                                            throw null;
                                        }
                                        final ArtistSection artistSection = (ArtistSection) obj10;
                                        List list6 = artistSection.items;
                                        String str10 = artistSection.title;
                                        if (!list6.isEmpty()) {
                                            LazyListIntervalContent.item$default(lazyListIntervalContent, Fragment$5$$ExternalSyntheticOutline0.m("section_", str10), null, new ComposableLambdaImpl(true, 765625739, new PlayerKt$$ExternalSyntheticLambda82(artistSection, artistViewModel7, navHostController3, (byte) 13)), 2);
                                        }
                                        Object objFirstOrNull = CollectionsKt.firstOrNull(list6);
                                        SongItem songItem2 = objFirstOrNull instanceof SongItem ? (SongItem) objFirstOrNull : null;
                                        Album album = songItem2 != null ? songItem2.album : null;
                                        final List list7 = list3;
                                        if (album != null) {
                                            List list8 = (List) CollectionsKt.getOrNull(i3, list7);
                                            final List list9 = list8 == null ? list6 : list8;
                                            z9 = false;
                                            lazyListIntervalContent.items(list9.size(), new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(new StatsScreenKt$$ExternalSyntheticLambda9((byte) 9), list9, (byte) 0), new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(new StatsScreenKt$$ExternalSyntheticLambda9((byte) 10), list9, (byte) 4), new ComposableLambdaImpl(true, 802480018, new Function4() { // from class: com.metrolist.music.ui.screens.artist.ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$3
                                                @Override // kotlin.jvm.functions.Function4
                                                public final Object invoke(Object obj11, Object obj12, Object obj13, Object obj14) {
                                                    int i5;
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                                    int iIntValue = ((Number) obj12).intValue();
                                                    Composer composer2 = (Composer) obj13;
                                                    int iIntValue2 = ((Number) obj14).intValue();
                                                    if ((iIntValue2 & 6) == 0) {
                                                        i5 = (((GapComposer) composer2).changed(lazyItemScopeImpl) ? 4 : 2) | iIntValue2;
                                                    } else {
                                                        i5 = iIntValue2;
                                                    }
                                                    if ((iIntValue2 & 48) == 0) {
                                                        i5 |= ((GapComposer) composer2).changed(iIntValue) ? 32 : 16;
                                                    }
                                                    GapComposer gapComposer5 = (GapComposer) composer2;
                                                    if (gapComposer5.shouldExecute(i5 & 1, (i5 & 147) != 146)) {
                                                        final YTItem yTItem = (YTItem) list9.get(iIntValue);
                                                        gapComposer5.startReplaceGroup(-1454481977);
                                                        yTItem.getClass();
                                                        SongItem songItem3 = (SongItem) yTItem;
                                                        final State state14 = state12;
                                                        MediaMetadata mediaMetadata = (MediaMetadata) state14.getValue();
                                                        boolean zAreEqual = Intrinsics.areEqual(mediaMetadata != null ? mediaMetadata.id : null, songItem3.id);
                                                        boolean zBooleanValue3 = ((Boolean) state13.getValue()).booleanValue();
                                                        HapticFeedback hapticFeedback3 = hapticFeedback2;
                                                        boolean zChangedInstance2 = gapComposer5.changedInstance(hapticFeedback3);
                                                        MenuState menuState5 = menuState4;
                                                        boolean zChanged4 = zChangedInstance2 | gapComposer5.changed(menuState5) | gapComposer5.changedInstance(yTItem);
                                                        Object objRememberedValue8 = gapComposer5.rememberedValue();
                                                        NeverEqualPolicy neverEqualPolicy4 = Composer.Companion.Empty;
                                                        if (zChanged4 || objRememberedValue8 == neverEqualPolicy4) {
                                                            objRememberedValue8 = new AccountScreenKt$AccountScreen$1$1$11$1$1(hapticFeedback3, menuState5, yTItem, (byte) 1);
                                                            gapComposer5.updateRememberedValue(objRememberedValue8);
                                                        }
                                                        Function0 function0 = (Function0) objRememberedValue8;
                                                        final boolean z12 = z11;
                                                        boolean zChanged5 = gapComposer5.changed(z12) | gapComposer5.changedInstance(yTItem) | gapComposer5.changed(state14);
                                                        final PlayerConnection playerConnection5 = playerConnection4;
                                                        boolean zChangedInstance3 = zChanged5 | gapComposer5.changedInstance(playerConnection5);
                                                        Object objRememberedValue9 = gapComposer5.rememberedValue();
                                                        if (zChangedInstance3 || objRememberedValue9 == neverEqualPolicy4) {
                                                            objRememberedValue9 = new Function0() { // from class: com.metrolist.music.ui.screens.artist.ArtistScreenKt$ArtistScreen$2$1$1$9$4$2$1
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    if (!z12) {
                                                                        SongItem songItem4 = (SongItem) yTItem;
                                                                        String str11 = songItem4.id;
                                                                        MediaMetadata mediaMetadata2 = (MediaMetadata) state14.getValue();
                                                                        boolean zAreEqual2 = Intrinsics.areEqual(str11, mediaMetadata2 != null ? mediaMetadata2.id : null);
                                                                        PlayerConnection playerConnection6 = playerConnection5;
                                                                        if (zAreEqual2) {
                                                                            playerConnection6.togglePlayPause();
                                                                        } else {
                                                                            playerConnection6.playQueue(new YouTubeQueue(new WatchEndpoint(62, str11, null, null), HexFormatKt.toMediaMetadata(songItem4)));
                                                                        }
                                                                    }
                                                                    return Unit.INSTANCE;
                                                                }
                                                            };
                                                            gapComposer5.updateRememberedValue(objRememberedValue9);
                                                        }
                                                        MenuKt.YouTubeListItem(songItem3, ImageKt.m48combinedClickablehoGz1lA$default(Modifier.Companion.$$INSTANCE, false, function0, (Function0) objRememberedValue9, 239), false, zAreEqual, zBooleanValue3, false, null, Expect_jvmKt.rememberComposableLambda(-1006906039, new ArtistScreenKt$ArtistScreen$2$1$1$9$4$3(menuState5, yTItem), gapComposer5), null, gapComposer5, 100663296, 716);
                                                        gapComposer5.end(false);
                                                    } else {
                                                        gapComposer5.skipToGroupEnd();
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }));
                                        } else {
                                            z9 = false;
                                            String strM = Fragment$5$$ExternalSyntheticOutline0.m("section_list_", str10);
                                            final MenuState menuState5 = menuState4;
                                            final boolean z12 = z11;
                                            final State state14 = state13;
                                            final HapticFeedback hapticFeedback3 = hapticFeedback2;
                                            final State state15 = state12;
                                            final PlayerConnection playerConnection5 = playerConnection4;
                                            Function3 function3 = new Function3() { // from class: com.metrolist.music.ui.screens.artist.ArtistScreenKt$$ExternalSyntheticLambda23
                                                @Override // kotlin.jvm.functions.Function3
                                                public final Object invoke(Object obj11, Object obj12, Object obj13) {
                                                    Composer composer2 = (Composer) obj12;
                                                    int iIntValue = ((Integer) obj13).intValue();
                                                    ((LazyItemScopeImpl) obj11).getClass();
                                                    GapComposer gapComposer5 = (GapComposer) composer2;
                                                    if (gapComposer5.shouldExecute(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                        WeakHashMap weakHashMap2 = WindowInsetsHolder.viewMap;
                                                        InsetsPaddingValues insetsPaddingValuesAsPaddingValues2 = OffsetKt.asPaddingValues(new LimitInsets(OffsetKt.current(gapComposer5).systemBars, 15), gapComposer5);
                                                        final List list10 = list7;
                                                        boolean zChangedInstance2 = gapComposer5.changedInstance(list10);
                                                        final int i5 = i3;
                                                        boolean zChanged4 = zChangedInstance2 | gapComposer5.changed(i5);
                                                        final ArtistSection artistSection2 = artistSection;
                                                        boolean zChangedInstance3 = zChanged4 | gapComposer5.changedInstance(artistSection2);
                                                        final State state16 = state15;
                                                        boolean zChanged5 = zChangedInstance3 | gapComposer5.changed(state16);
                                                        final State state17 = state14;
                                                        boolean zChanged6 = zChanged5 | gapComposer5.changed(state17);
                                                        final HapticFeedback hapticFeedback4 = hapticFeedback3;
                                                        boolean zChangedInstance4 = zChanged6 | gapComposer5.changedInstance(hapticFeedback4);
                                                        final MenuState menuState6 = menuState5;
                                                        boolean zChanged7 = zChangedInstance4 | gapComposer5.changed(menuState6);
                                                        final CoroutineScope coroutineScope4 = coroutineScope3;
                                                        boolean zChangedInstance5 = zChanged7 | gapComposer5.changedInstance(coroutineScope4);
                                                        final boolean z13 = z12;
                                                        boolean zChanged8 = zChangedInstance5 | gapComposer5.changed(z13);
                                                        final PlayerConnection playerConnection6 = playerConnection5;
                                                        boolean zChangedInstance6 = zChanged8 | gapComposer5.changedInstance(playerConnection6);
                                                        final NavHostController navHostController4 = navHostController3;
                                                        boolean zChangedInstance7 = zChangedInstance6 | gapComposer5.changedInstance(navHostController4);
                                                        Object objRememberedValue8 = gapComposer5.rememberedValue();
                                                        if (zChangedInstance7 || objRememberedValue8 == Composer.Companion.Empty) {
                                                            Function1 function1 = new Function1() { // from class: com.metrolist.music.ui.screens.artist.ArtistScreenKt$$ExternalSyntheticLambda29
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj14) {
                                                                    LazyListIntervalContent lazyListIntervalContent2 = (LazyListIntervalContent) obj14;
                                                                    lazyListIntervalContent2.getClass();
                                                                    List list11 = (List) CollectionsKt.getOrNull(i5, list10);
                                                                    if (list11 == null) {
                                                                        list11 = artistSection2.items;
                                                                    }
                                                                    List list12 = list11;
                                                                    lazyListIntervalContent2.items(list12.size(), new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(new StatsScreenKt$$ExternalSyntheticLambda9((byte) 11), list12, (byte) 5), new ArtistScreenKt$ArtistScreen$lambda$21$0$0$9$$inlined$items$1(new StatsScreenKt$$ExternalSyntheticLambda9((byte) 12), list12, (byte) 6), new ComposableLambdaImpl(true, 802480018, new ArtistScreenKt$ArtistScreen$lambda$21$0$0$$inlined$itemsIndexed$3(list12, hapticFeedback4, menuState6, coroutineScope4, z13, playerConnection6, navHostController4, state16, state17)));
                                                                    return Unit.INSTANCE;
                                                                }
                                                            };
                                                            gapComposer5.updateRememberedValue(function1);
                                                            objRememberedValue8 = function1;
                                                        }
                                                        IntMath.LazyRow(null, null, insetsPaddingValuesAsPaddingValues2, null, null, null, false, null, (Function1) objRememberedValue8, gapComposer5, 0, 507);
                                                    } else {
                                                        gapComposer5.skipToGroupEnd();
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            };
                                            playerConnection4 = playerConnection5;
                                            state12 = state15;
                                            state13 = state14;
                                            hapticFeedback2 = hapticFeedback3;
                                            menuState4 = menuState5;
                                            z11 = z12;
                                            LazyListIntervalContent.item$default(lazyListIntervalContent, strM, null, new ComposableLambdaImpl(true, -2129573621, function3), 2);
                                        }
                                        i3 = i4;
                                    }
                                }
                            }
                        } else {
                            LazyListIntervalContent.item$default(lazyListIntervalContent, "shimmer", null, ArtistItemsScreenKt.f338lambda$1187489731, 2);
                        }
                        return Unit.INSTANCE;
                    }
                };
                artistPage = artistPage2;
                mutableState3 = mutableStateCollectAsStateWithLifecycle3;
                str2 = str5;
                z2 = z8;
                playerConnection = playerConnection2;
                mutableState4 = mutableState6;
                gapComposer2 = gapComposer4;
                artistViewModel4 = artistViewModel6;
                gapComposer2.updateRememberedValue(objRememberedValue7);
            } else {
                navHostController2 = navHostController;
                context = context2;
                gapComposer2 = gapComposer4;
                artistViewModel4 = artistViewModel3;
                mutableState2 = mutableState5;
                neverEqualPolicy = neverEqualPolicy3;
                z2 = z7;
                mutableState4 = mutableState6;
                str2 = str5;
                state2 = state;
                songItem = null;
                mutableState3 = mutableStateCollectAsStateWithLifecycle3;
                artistPage = artistPage2;
                playerConnection = playerConnection2;
            }
            GapComposer gapComposer5 = gapComposer2;
            MutableState mutableState7 = mutableState2;
            IntMath.LazyColumn(null, lazyListStateRememberLazyListState, insetsPaddingValuesAsPaddingValues, null, null, null, false, null, (Function1) objRememberedValue7, gapComposer5, 0, 505);
            GapComposer gapComposer6 = gapComposer5;
            boolean zIsScrollingUp = AppBarKt.isScrollingUp(lazyListStateRememberLazyListState, gapComposer6, 0);
            if (((List) mutableState4.getValue()).isEmpty()) {
                z3 = true;
            } else {
                Artist artist3 = (Artist) mutableState3.getValue();
                if (artist3 != null) {
                    z6 = true;
                    z3 = true;
                    if (artist3.artist.isLocal) {
                    }
                    int i3 = ArtistScreen$lambda$14(mutableState7) ? R.drawable.language : R.drawable.library_music;
                    zChanged = gapComposer6.changed(mutableState7) | gapComposer6.changedInstance(artistPage) | gapComposer6.changedInstance(artistViewModel4);
                    Object objRememberedValue8 = gapComposer6.rememberedValue();
                    if (zChanged) {
                        neverEqualPolicy2 = neverEqualPolicy;
                    } else {
                        neverEqualPolicy2 = neverEqualPolicy;
                        obj3 = objRememberedValue8;
                        if (objRememberedValue8 == neverEqualPolicy2) {
                        }
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        NeverEqualPolicy neverEqualPolicy4 = neverEqualPolicy2;
                        boolean z9 = z4;
                        MenuKt.HideOnScrollFAB(boxScopeInstance2, z9, lazyListStateRememberLazyListState, i3, (Function0) obj3, null, gapComposer6, 6, 16);
                        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                        if (z2) {
                            boxScopeInstance = boxScopeInstance2;
                            companion = companion2;
                            str3 = str2;
                            z5 = false;
                            gapComposer6.startReplaceGroup(607774165);
                            gapComposer6.end(false);
                            ScrimKt.SnackbarHost(snackbarHostState2, boxScopeInstance.align(OffsetKt.windowInsetsPadding(companion, (WindowInsets) gapComposer6.consume(MainActivityKt.LocalPlayerAwareWindowInsets)), Alignment.Companion.BottomCenter), null, gapComposer6, 6, 4);
                            gapComposer6.end(r11);
                            state3 = state2;
                            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(1671792759, new MainActivity$$ExternalSyntheticLambda1((Object) str3, (Object) state3, (byte) 25), gapComposer6);
                            ComposableLambdaImpl composableLambdaImplRememberComposableLambda2 = Expect_jvmKt.rememberComposableLambda(1126920185, new LoginScreenKt$$ExternalSyntheticLambda3(navHostController2, (byte) 11), gapComposer6);
                            ComposableLambdaImpl composableLambdaImplRememberComposableLambda3 = Expect_jvmKt.rememberComposableLambda(2100024674, new AlbumMenuKt$$ExternalSyntheticLambda11(artistViewModel4, context, (byte) 22), gapComposer6);
                            if (((Boolean) state3.getValue()).booleanValue()) {
                                gapComposer6.startReplaceGroup(1890324778);
                                artistViewModel5 = artistViewModel4;
                                defaultTopAppBarColors$material3 = TopAppBarDefaults.m363topAppBarColors5tl4gsc(0L, 0L, 0L, 0L, 0L, gapComposer6, 62);
                                GapComposer gapComposer7 = gapComposer6;
                                gapComposer7.end(z5);
                                gapComposer3 = gapComposer7;
                            } else {
                                artistViewModel5 = artistViewModel4;
                                gapComposer6.startReplaceGroup(1890429868);
                                PaddingValuesImpl paddingValuesImpl = TopAppBarDefaults.ContentPadding;
                                defaultTopAppBarColors$material3 = TopAppBarDefaults.getDefaultTopAppBarColors$material3(((MaterialTheme$Values) gapComposer6.consume(MaterialThemeKt._localMaterialTheme)).colorScheme);
                                gapComposer6.end(z5);
                                gapComposer3 = gapComposer6;
                            }
                            GapComposer gapComposer8 = gapComposer3;
                            MenuKt.m1493TopAppBarGHTll3U(composableLambdaImplRememberComposableLambda, null, composableLambdaImplRememberComposableLambda2, composableLambdaImplRememberComposableLambda3, CropImageView.DEFAULT_ASPECT_RATIO, null, defaultTopAppBarColors$material3, null, gapComposer8, 3462, 178);
                            gapComposer = gapComposer8;
                            artistViewModel2 = artistViewModel5;
                        } else {
                            if (!((Boolean) mutableState7.getValue()).booleanValue() || ((List) mutableState4.getValue()).isEmpty()) {
                                if (!((Boolean) mutableState7.getValue()).booleanValue() && artistPage != null) {
                                    List list4 = artistPage.sections;
                                    if (!list4.isEmpty()) {
                                        Iterator it3 = list4.iterator();
                                        while (it3.hasNext()) {
                                            Object objFirstOrNull = CollectionsKt.firstOrNull(((ArtistSection) it3.next()).items);
                                            SongItem songItem2 = objFirstOrNull instanceof SongItem ? (SongItem) objFirstOrNull : songItem;
                                            if ((songItem2 != null ? songItem2.album : songItem) == null) {
                                                artistPage = artistPage;
                                                z9 = z9;
                                            }
                                        }
                                    }
                                }
                                boxScopeInstance = boxScopeInstance2;
                                companion = companion2;
                                str3 = str2;
                                z5 = false;
                                gapComposer6.startReplaceGroup(607774165);
                                gapComposer6.end(false);
                                ScrimKt.SnackbarHost(snackbarHostState2, boxScopeInstance.align(OffsetKt.windowInsetsPadding(companion, (WindowInsets) gapComposer6.consume(MainActivityKt.LocalPlayerAwareWindowInsets)), Alignment.Companion.BottomCenter), null, gapComposer6, 6, 4);
                                gapComposer6.end(r11);
                                state3 = state2;
                                ComposableLambdaImpl composableLambdaImplRememberComposableLambda4 = Expect_jvmKt.rememberComposableLambda(1671792759, new MainActivity$$ExternalSyntheticLambda1((Object) str3, (Object) state3, (byte) 25), gapComposer6);
                                ComposableLambdaImpl composableLambdaImplRememberComposableLambda22 = Expect_jvmKt.rememberComposableLambda(1126920185, new LoginScreenKt$$ExternalSyntheticLambda3(navHostController2, (byte) 11), gapComposer6);
                                ComposableLambdaImpl composableLambdaImplRememberComposableLambda32 = Expect_jvmKt.rememberComposableLambda(2100024674, new AlbumMenuKt$$ExternalSyntheticLambda11(artistViewModel4, context, (byte) 22), gapComposer6);
                                if (((Boolean) state3.getValue()).booleanValue()) {
                                }
                                GapComposer gapComposer82 = gapComposer3;
                                MenuKt.m1493TopAppBarGHTll3U(composableLambdaImplRememberComposableLambda4, null, composableLambdaImplRememberComposableLambda22, composableLambdaImplRememberComposableLambda32, CropImageView.DEFAULT_ASPECT_RATIO, null, defaultTopAppBarColors$material3, null, gapComposer82, 3462, 178);
                                gapComposer = gapComposer82;
                                artistViewModel2 = artistViewModel5;
                            }
                            gapComposer6.startReplaceGroup(601540809);
                            Object objRememberedValue9 = gapComposer6.rememberedValue();
                            Object obj8 = objRememberedValue9;
                            if (objRememberedValue9 == neverEqualPolicy4) {
                                StatsScreenKt$$ExternalSyntheticLambda9 statsScreenKt$$ExternalSyntheticLambda9 = new StatsScreenKt$$ExternalSyntheticLambda9((byte) 14);
                                gapComposer6.updateRememberedValue(statsScreenKt$$ExternalSyntheticLambda9);
                                obj8 = statsScreenKt$$ExternalSyntheticLambda9;
                            }
                            EnterTransitionImpl enterTransitionImplSlideInVertically$default = EnterExitTransitionKt.slideInVertically$default(r11, (Function1) obj8);
                            Object objRememberedValue10 = gapComposer6.rememberedValue();
                            Object obj9 = objRememberedValue10;
                            if (objRememberedValue10 == neverEqualPolicy4) {
                                StatsScreenKt$$ExternalSyntheticLambda9 statsScreenKt$$ExternalSyntheticLambda92 = new StatsScreenKt$$ExternalSyntheticLambda9((byte) 15);
                                gapComposer6.updateRememberedValue(statsScreenKt$$ExternalSyntheticLambda92);
                                obj9 = statsScreenKt$$ExternalSyntheticLambda92;
                            }
                            ArtistPage artistPage3 = artistPage;
                            PlayerConnection playerConnection3 = playerConnection;
                            str3 = str2;
                            boxScopeInstance = boxScopeInstance2;
                            companion = companion2;
                            CrossfadeKt.AnimatedVisibility(zIsScrollingUp, OffsetKt.m139paddingqDBjuR0$default(OffsetKt.windowInsetsPadding(boxScopeInstance2.align(companion2, Alignment.Companion.BottomEnd), new LimitInsets((WindowInsets) gapComposer6.consume(MainActivityKt.LocalPlayerAwareWindowInsets), 47)), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, z9 ? 64.0f : 0.0f, 7), enterTransitionImplSlideInVertically$default, EnterExitTransitionKt.slideOutVertically$default(r11, (Function1) obj9), null, Expect_jvmKt.rememberComposableLambda(-628893094, new TextFieldKt$$ExternalSyntheticLambda2(z2, mutableState7, mutableState4, playerConnection3, str2, artistPage3, coroutineScope, z9), gapComposer6), gapComposer6, 200064, 16);
                            z5 = false;
                            gapComposer6.end(false);
                            ScrimKt.SnackbarHost(snackbarHostState2, boxScopeInstance.align(OffsetKt.windowInsetsPadding(companion, (WindowInsets) gapComposer6.consume(MainActivityKt.LocalPlayerAwareWindowInsets)), Alignment.Companion.BottomCenter), null, gapComposer6, 6, 4);
                            gapComposer6.end(r11);
                            state3 = state2;
                            ComposableLambdaImpl composableLambdaImplRememberComposableLambda42 = Expect_jvmKt.rememberComposableLambda(1671792759, new MainActivity$$ExternalSyntheticLambda1((Object) str3, (Object) state3, (byte) 25), gapComposer6);
                            ComposableLambdaImpl composableLambdaImplRememberComposableLambda222 = Expect_jvmKt.rememberComposableLambda(1126920185, new LoginScreenKt$$ExternalSyntheticLambda3(navHostController2, (byte) 11), gapComposer6);
                            ComposableLambdaImpl composableLambdaImplRememberComposableLambda322 = Expect_jvmKt.rememberComposableLambda(2100024674, new AlbumMenuKt$$ExternalSyntheticLambda11(artistViewModel4, context, (byte) 22), gapComposer6);
                            if (((Boolean) state3.getValue()).booleanValue()) {
                            }
                            GapComposer gapComposer822 = gapComposer3;
                            MenuKt.m1493TopAppBarGHTll3U(composableLambdaImplRememberComposableLambda42, null, composableLambdaImplRememberComposableLambda222, composableLambdaImplRememberComposableLambda322, CropImageView.DEFAULT_ASPECT_RATIO, null, defaultTopAppBarColors$material3, null, gapComposer822, 3462, 178);
                            gapComposer = gapComposer822;
                            artistViewModel2 = artistViewModel5;
                        }
                    }
                    QueueKt$$ExternalSyntheticLambda24 queueKt$$ExternalSyntheticLambda24 = new QueueKt$$ExternalSyntheticLambda24((Object) artistPage, (Object) artistViewModel4, (Object) mutableState7, (byte) 5);
                    gapComposer6.updateRememberedValue(queueKt$$ExternalSyntheticLambda24);
                    obj3 = queueKt$$ExternalSyntheticLambda24;
                    BoxScopeInstance boxScopeInstance22 = BoxScopeInstance.INSTANCE;
                    NeverEqualPolicy neverEqualPolicy42 = neverEqualPolicy2;
                    boolean z92 = z4;
                    MenuKt.HideOnScrollFAB(boxScopeInstance22, z92, lazyListStateRememberLazyListState, i3, (Function0) obj3, null, gapComposer6, 6, 16);
                    Modifier.Companion companion22 = Modifier.Companion.$$INSTANCE;
                    if (z2) {
                    }
                } else {
                    z6 = true;
                }
                z4 = z6;
                r11 = z6;
                int i32 = ArtistScreen$lambda$14(mutableState7) ? R.drawable.language : R.drawable.library_music;
                zChanged = gapComposer6.changed(mutableState7) | gapComposer6.changedInstance(artistPage) | gapComposer6.changedInstance(artistViewModel4);
                Object objRememberedValue82 = gapComposer6.rememberedValue();
                if (zChanged) {
                }
                QueueKt$$ExternalSyntheticLambda24 queueKt$$ExternalSyntheticLambda242 = new QueueKt$$ExternalSyntheticLambda24((Object) artistPage, (Object) artistViewModel4, (Object) mutableState7, (byte) 5);
                gapComposer6.updateRememberedValue(queueKt$$ExternalSyntheticLambda242);
                obj3 = queueKt$$ExternalSyntheticLambda242;
                BoxScopeInstance boxScopeInstance222 = BoxScopeInstance.INSTANCE;
                NeverEqualPolicy neverEqualPolicy422 = neverEqualPolicy2;
                boolean z922 = z4;
                MenuKt.HideOnScrollFAB(boxScopeInstance222, z922, lazyListStateRememberLazyListState, i32, (Function0) obj3, null, gapComposer6, 6, 16);
                Modifier.Companion companion222 = Modifier.Companion.$$INSTANCE;
                if (z2) {
                }
            }
            z4 = false;
            r11 = z3;
            int i322 = ArtistScreen$lambda$14(mutableState7) ? R.drawable.language : R.drawable.library_music;
            zChanged = gapComposer6.changed(mutableState7) | gapComposer6.changedInstance(artistPage) | gapComposer6.changedInstance(artistViewModel4);
            Object objRememberedValue822 = gapComposer6.rememberedValue();
            if (zChanged) {
            }
            QueueKt$$ExternalSyntheticLambda24 queueKt$$ExternalSyntheticLambda2422 = new QueueKt$$ExternalSyntheticLambda24((Object) artistPage, (Object) artistViewModel4, (Object) mutableState7, (byte) 5);
            gapComposer6.updateRememberedValue(queueKt$$ExternalSyntheticLambda2422);
            obj3 = queueKt$$ExternalSyntheticLambda2422;
            BoxScopeInstance boxScopeInstance2222 = BoxScopeInstance.INSTANCE;
            NeverEqualPolicy neverEqualPolicy4222 = neverEqualPolicy2;
            boolean z9222 = z4;
            MenuKt.HideOnScrollFAB(boxScopeInstance2222, z9222, lazyListStateRememberLazyListState, i322, (Function0) obj3, null, gapComposer6, 6, 16);
            Modifier.Companion companion2222 = Modifier.Companion.$$INSTANCE;
            if (z2) {
            }
        } else {
            gapComposer = gapComposer4;
            gapComposer.skipToGroupEnd();
            artistViewModel2 = artistViewModel;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            final byte b2 = 1;
            recomposeScopeImplEndRestartGroup2.block = new Function2(navHostController2, artistViewModel2, i, b2) { // from class: com.metrolist.music.ui.screens.artist.ArtistScreenKt$$ExternalSyntheticLambda0
                public final /* synthetic */ byte $r8$classId;
                public final /* synthetic */ NavHostController f$0;
                public final /* synthetic */ ArtistViewModel f$1;

                {
                    this.$r8$classId = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj52, Object obj62) {
                    byte b22 = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    ArtistViewModel artistViewModel62 = this.f$1;
                    NavHostController navHostController3 = this.f$0;
                    Composer composer2 = (Composer) obj52;
                    ((Integer) obj62).getClass();
                    switch (b22) {
                        case 0:
                            ArtistScreenKt.ArtistScreen(navHostController3, artistViewModel62, composer2, Stack.updateChangedFlags(1));
                            break;
                        default:
                            ArtistScreenKt.ArtistScreen(navHostController3, artistViewModel62, composer2, Stack.updateChangedFlags(1));
                            break;
                    }
                    return unit;
                }
            };
        }
    }

    public static final boolean ArtistScreen$lambda$14(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }
}
