package com.metrolist.music.ui.component;

import android.content.Context;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.collection.internal.Lock;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimateAsState;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.layout.AddedInsets;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.AspectRatioElement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.InsetsPaddingValues;
import androidx.compose.foundation.layout.LimitInsets;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListMeasuredItem;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AlertDialogKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater$$ExternalSyntheticLambda0;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.StateListIterator;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.LinearGradient;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.LazyWindowInfo;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.navigation.compose.NavHostKt$$ExternalSyntheticLambda13;
import coil3.util.FileSystemsKt;
import com.google.common.math.IntMath;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda29;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda30;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda6;
import com.metrolist.music.MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1;
import com.metrolist.music.MainActivityKt;
import com.metrolist.music.constants.LyricsAnimationStyle;
import com.metrolist.music.constants.PlayerBackgroundStyle;
import com.metrolist.music.constants.PreferenceKeysKt;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.CachedItem$$ExternalSyntheticLambda0;
import com.metrolist.music.db.entities.LyricsEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.discord.DiscordRpcManager;
import com.metrolist.music.listentogether.ListenTogetherManager;
import com.metrolist.music.lyrics.LyricsEntry;
import com.metrolist.music.lyrics.LyricsFormatKt;
import com.metrolist.music.lyrics.LyricsTranslationHelper;
import com.metrolist.music.lyrics.LyricsUtils;
import com.metrolist.music.lyrics.WordTimestamp;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda13;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda3;
import com.metrolist.music.ui.menu.AlbumMenuKt$$ExternalSyntheticLambda40;
import com.metrolist.music.ui.menu.QueueMenuKt$$ExternalSyntheticLambda12;
import com.metrolist.music.ui.menu.SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3;
import com.metrolist.music.ui.player.QueueKt$$ExternalSyntheticLambda21;
import com.metrolist.music.ui.player.QueueKt$Queue$5$1$1;
import com.metrolist.music.ui.player.QueueKt$Queue$5$2$1;
import com.metrolist.music.ui.screens.settings.DarkMode;
import com.metrolist.music.ui.screens.settings.LyricsPosition;
import com.metrolist.music.ui.screens.settings.RomanizationSettingsKt;
import com.metrolist.music.ui.utils.AppBarKt;
import com.metrolist.music.utils.DataStoreKt$rememberPreference$1$1;
import com.metrolist.music.utils.SyncUtils$createPlaylist$1;
import com.metrolist.music.utils.UtilsKt;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlin.time.InstantKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.Path;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class OriginalLyricsKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long LyricsPreviewTime;

    static {
        Path.Companion companion = Duration.Companion;
        LyricsPreviewTime = InstantKt.toDuration(2, DurationUnit.SECONDS);
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x07a5  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0803  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0885  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0888  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x08bf  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x08cb  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x090c  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0949  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0995  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x09a0  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x09cd  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x09f8  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0a12  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0a15  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0a4e  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0aa0  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0ada  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0b82  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OriginalLyrics(final int i, Composer composer, final Modifier modifier, final Function0 function0, final boolean z) {
        final Function0 function02;
        int i2;
        Modifier modifier2;
        GapComposer gapComposer;
        String str;
        DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1;
        DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$12;
        Object obj;
        ArrayList arrayList;
        ArrayList arrayList2;
        MusicDatabase musicDatabase;
        List list;
        final MutableState mutableState;
        DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$13;
        int i3;
        Unit unit;
        Boolean bool;
        Integer num;
        NeverEqualPolicy neverEqualPolicy;
        PlayerConnection playerConnection;
        String str2;
        boolean z2;
        DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$14;
        boolean z3;
        List list2;
        CoroutineScope coroutineScope;
        Context context;
        MutableState mutableState2;
        GapComposer gapComposer2;
        Object obj2;
        NeverEqualPolicy neverEqualPolicy2;
        int i4;
        Continuation continuation;
        Object obj3;
        Object objRememberedValue;
        Object objRememberedValue2;
        Object objRememberedValue3;
        Object obj4;
        Object objRememberedValue4;
        Continuation continuation2;
        Object obj5;
        Object objRememberedValue5;
        Object objRememberedValue6;
        Object objRememberedValue7;
        Object objRememberedValue8;
        Object objRememberedValue9;
        Object objRememberedValue10;
        Object objRememberedValue11;
        Object objRememberedValue12;
        Object objRememberedValue13;
        Object objRememberedValue14;
        Context context2;
        Object obj6;
        Object objRememberedValue15;
        Object objRememberedValue16;
        Object objRememberedValue17;
        Object objRememberedValue18;
        Object objRememberedValue19;
        LyricsEntity lyricsEntity;
        boolean z4;
        LazyListState lazyListStateRememberLazyListState;
        Object objRememberedValue20;
        MutableState mutableState3;
        Object objRememberedValue21;
        MutableState mutableState4;
        boolean zChanged;
        int i5;
        Object obj7;
        String strStringResource;
        Context context3;
        boolean zChangedInstance;
        Object anonymousClass1;
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState;
        MutableState mutableState5;
        LazyListState lazyListState;
        SnapshotStateList snapshotStateList;
        boolean z5;
        LifecycleOwner lifecycleOwner;
        boolean z6;
        boolean zChangedInstance2;
        Object obj8;
        boolean zChanged2;
        Object objRememberedValue22;
        LazyListState lazyListState2;
        MutableState mutableState6;
        boolean zChanged3;
        Object obj9;
        String str3;
        PlayerConnection playerConnection2;
        boolean zChanged4;
        Object originalLyricsKt$OriginalLyrics$10$1;
        MutableState mutableState7;
        LazyListState lazyListState3;
        MutableState mutableState8;
        final SnapshotStateList snapshotStateList2;
        final MutableState mutableState9;
        final Context context4;
        MutableState mutableState10;
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState;
        final long j;
        MutableState mutableState11;
        MutableState mutableState12;
        MutableState mutableState13;
        final String str4;
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState2;
        boolean zChanged5;
        PlayerConnection playerConnection3;
        Object obj10;
        boolean zChangedInstance3;
        Object objRememberedValue23;
        MutableState mutableState14;
        final CoroutineScope coroutineScope2;
        boolean z7;
        boolean z8;
        MutableState mutableState15;
        MutableState mutableState16;
        LazyListState lazyListState4;
        boolean zChanged6;
        Object objRememberedValue24;
        boolean z9;
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState3;
        boolean z10;
        function0.getClass();
        GapComposer gapComposer3 = (GapComposer) composer;
        gapComposer3.startRestartGroup(-648122783);
        if ((i & 6) == 0) {
            function02 = function0;
            i2 = (gapComposer3.changedInstance(function02) ? 4 : 2) | i;
        } else {
            function02 = function0;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer3.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer3.changed(z) ? 256 : 128;
        }
        if (gapComposer3.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            PlayerConnection playerConnection4 = (PlayerConnection) gapComposer3.consume(MainActivityKt.LocalPlayerConnection);
            if (playerConnection4 == null) {
                RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer3.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    final byte b = 0;
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj11, Object obj12) {
                            byte b2 = b;
                            Unit unit2 = Unit.INSTANCE;
                            int i6 = i;
                            boolean z11 = z;
                            Modifier modifier3 = modifier;
                            Function0 function03 = function02;
                            Composer composer2 = (Composer) obj11;
                            ((Integer) obj12).getClass();
                            switch (b2) {
                                case 0:
                                    OriginalLyricsKt.OriginalLyrics(Stack.updateChangedFlags(i6 | 1), composer2, modifier3, function03, z11);
                                    break;
                                default:
                                    OriginalLyricsKt.OriginalLyrics(Stack.updateChangedFlags(i6 | 1), composer2, modifier3, function03, z11);
                                    break;
                            }
                            return unit2;
                        }
                    };
                    return;
                }
                return;
            }
            MusicDatabase musicDatabase2 = (MusicDatabase) gapComposer3.consume(MainActivityKt.LocalDatabase);
            final Density density = (Density) gapComposer3.consume(CompositionLocalsKt.LocalDensity);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = AndroidCompositionLocals_androidKt.LocalContext;
            Context context5 = (Context) gapComposer3.consume(staticProvidableCompositionLocal);
            final WindowInfo windowInfo = (WindowInfo) gapComposer3.consume(CompositionLocalsKt.LocalWindowInfo);
            ListenTogetherManager listenTogetherManager = (ListenTogetherManager) gapComposer3.consume(MainActivityKt.LocalListenTogetherManager);
            final boolean z11 = (listenTogetherManager == null || !listenTogetherManager.client.isInRoom() || listenTogetherManager.isHost()) ? false : true;
            final String strStringResource2 = MathKt.stringResource(R.string.share_lyrics, gapComposer3);
            final String strStringResource3 = MathKt.stringResource(R.string.failed_to_create_image, gapComposer3);
            Preferences$Key preferences$Key = PreferenceKeysKt.LyricsTextPositionKey;
            Context context6 = (Context) gapComposer3.consume(staticProvidableCompositionLocal);
            Object objRememberedValue25 = gapComposer3.rememberedValue();
            NeverEqualPolicy neverEqualPolicy3 = Composer.Companion.Empty;
            Object obj11 = objRememberedValue25;
            if (objRememberedValue25 == neverEqualPolicy3) {
                CoroutineScope coroutineScopeCreateCompositionCoroutineScope = Stack.createCompositionCoroutineScope(gapComposer3);
                gapComposer3.updateRememberedValue(coroutineScopeCreateCompositionCoroutineScope);
                obj11 = coroutineScopeCreateCompositionCoroutineScope;
            }
            CoroutineScope coroutineScope3 = (CoroutineScope) obj11;
            Object objRememberedValue26 = gapComposer3.rememberedValue();
            Object obj12 = objRememberedValue26;
            if (objRememberedValue26 == neverEqualPolicy3) {
                Flow flowDistinctUntilChanged = StateFlowKt.distinctUntilChanged(new MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1(UtilsKt.getDataStore(context6).getData(), preferences$Key, (byte) 7));
                gapComposer3.updateRememberedValue(flowDistinctUntilChanged);
                obj12 = flowDistinctUntilChanged;
            }
            MutableState mutableStateCollectAsStateWithLifecycle = FileSystemsKt.collectAsStateWithLifecycle((Flow) obj12, LyricsPosition.CENTER, gapComposer3, 48);
            Object objRememberedValue27 = gapComposer3.rememberedValue();
            Object obj13 = objRememberedValue27;
            if (objRememberedValue27 == neverEqualPolicy3) {
                OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$2 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$2 = new OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$2(mutableStateCollectAsStateWithLifecycle, coroutineScope3, context6, preferences$Key);
                gapComposer3.updateRememberedValue(originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$2);
                obj13 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$2;
            }
            final OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$2 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$22 = (OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$2) obj13;
            Preferences$Key preferences$Key2 = PreferenceKeysKt.LyricsClickKey;
            Boolean bool2 = Boolean.TRUE;
            final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference = UtilsKt.rememberPreference(preferences$Key2, bool2, gapComposer3, 48);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference2 = UtilsKt.rememberPreference(PreferenceKeysKt.LyricsScrollKey, bool2, gapComposer3, 48);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference3 = UtilsKt.rememberPreference(PreferenceKeysKt.LyricsRomanizeList, "", gapComposer3, 48);
            Preferences$Key preferences$Key3 = PreferenceKeysKt.LyricsRomanizeAsMainKey;
            Boolean bool3 = Boolean.FALSE;
            final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference4 = UtilsKt.rememberPreference(preferences$Key3, bool3, gapComposer3, 48);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference5 = UtilsKt.rememberPreference(PreferenceKeysKt.LyricsRomanizeCyrillicByLineKey, bool3, gapComposer3, 48);
            final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference6 = UtilsKt.rememberPreference(PreferenceKeysKt.LyricsGlowEffectKey, bool3, gapComposer3, 48);
            Preferences$Key preferences$Key4 = PreferenceKeysKt.LyricsAnimationStyleKey;
            Context context7 = (Context) gapComposer3.consume(staticProvidableCompositionLocal);
            Object objRememberedValue28 = gapComposer3.rememberedValue();
            Object obj14 = objRememberedValue28;
            if (objRememberedValue28 == neverEqualPolicy3) {
                CoroutineScope coroutineScopeCreateCompositionCoroutineScope2 = Stack.createCompositionCoroutineScope(gapComposer3);
                gapComposer3.updateRememberedValue(coroutineScopeCreateCompositionCoroutineScope2);
                obj14 = coroutineScopeCreateCompositionCoroutineScope2;
            }
            CoroutineScope coroutineScope4 = (CoroutineScope) obj14;
            Object objRememberedValue29 = gapComposer3.rememberedValue();
            Object obj15 = objRememberedValue29;
            if (objRememberedValue29 == neverEqualPolicy3) {
                Flow flowDistinctUntilChanged2 = StateFlowKt.distinctUntilChanged(new MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1(UtilsKt.getDataStore(context7).getData(), preferences$Key4, (byte) 8));
                gapComposer3.updateRememberedValue(flowDistinctUntilChanged2);
                obj15 = flowDistinctUntilChanged2;
            }
            MutableState mutableStateCollectAsStateWithLifecycle2 = FileSystemsKt.collectAsStateWithLifecycle((Flow) obj15, LyricsAnimationStyle.APPLE, gapComposer3, 48);
            Object objRememberedValue30 = gapComposer3.rememberedValue();
            Object obj16 = objRememberedValue30;
            if (objRememberedValue30 == neverEqualPolicy3) {
                OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$4 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$4 = new OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$4(mutableStateCollectAsStateWithLifecycle2, coroutineScope4, context7, preferences$Key4);
                gapComposer3.updateRememberedValue(originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$4);
                obj16 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$4;
            }
            final OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$4 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$42 = (OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$4) obj16;
            final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference7 = UtilsKt.rememberPreference(PreferenceKeysKt.LyricsTextSizeKey, Float.valueOf(24.0f), gapComposer3, 48);
            final DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference8 = UtilsKt.rememberPreference(PreferenceKeysKt.LyricsLineSpacingKey, Float.valueOf(1.3f), gapComposer3, 48);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference9 = UtilsKt.rememberPreference(PreferenceKeysKt.OpenRouterApiKey, "", gapComposer3, 48);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference10 = UtilsKt.rememberPreference(PreferenceKeysKt.DeeplApiKey, "", gapComposer3, 48);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference11 = UtilsKt.rememberPreference(PreferenceKeysKt.AiProviderKey, "OpenRouter", gapComposer3, 48);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference12 = UtilsKt.rememberPreference(PreferenceKeysKt.OpenRouterBaseUrlKey, "https://openrouter.ai/api/v1/chat/completions", gapComposer3, 48);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference13 = UtilsKt.rememberPreference(PreferenceKeysKt.OpenRouterModelKey, "google/gemini-2.5-flash-lite", gapComposer3, 48);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference14 = UtilsKt.rememberPreference(PreferenceKeysKt.TranslateLanguageKey, "en", gapComposer3, 48);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference15 = UtilsKt.rememberPreference(PreferenceKeysKt.TranslateModeKey, "Literal", gapComposer3, 48);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference16 = UtilsKt.rememberPreference(PreferenceKeysKt.DeeplFormalityKey, "default", gapComposer3, 48);
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$1RememberPreference17 = UtilsKt.rememberPreference(PreferenceKeysKt.AiSystemPromptKey, "", gapComposer3, 48);
            Object objRememberedValue31 = gapComposer3.rememberedValue();
            Object obj17 = objRememberedValue31;
            if (objRememberedValue31 == neverEqualPolicy3) {
                CoroutineScope coroutineScopeCreateCompositionCoroutineScope3 = Stack.createCompositionCoroutineScope(gapComposer3);
                gapComposer3.updateRememberedValue(coroutineScopeCreateCompositionCoroutineScope3);
                obj17 = coroutineScopeCreateCompositionCoroutineScope3;
            }
            CoroutineScope coroutineScope5 = (CoroutineScope) obj17;
            final MutableState mutableStateCollectAsStateWithLifecycle3 = FileSystemsKt.collectAsStateWithLifecycle(playerConnection4.mediaMetadata, gapComposer3);
            MutableState mutableStateCollectAsStateWithLifecycle4 = FileSystemsKt.collectAsStateWithLifecycle(playerConnection4.currentLyrics, null, gapComposer3, 48);
            MutableState mutableStateCollectAsStateWithLifecycle5 = FileSystemsKt.collectAsStateWithLifecycle(playerConnection4.currentSong, null, gapComposer3, 48);
            boolean zChanged7 = gapComposer3.changed((LyricsEntity) mutableStateCollectAsStateWithLifecycle4.getValue());
            Object objRememberedValue32 = gapComposer3.rememberedValue();
            if (zChanged7 || objRememberedValue32 == neverEqualPolicy3) {
                LyricsEntity lyricsEntity2 = (LyricsEntity) mutableStateCollectAsStateWithLifecycle4.getValue();
                objRememberedValue32 = (lyricsEntity2 == null || (str = lyricsEntity2.lyrics) == null) ? null : StringsKt.trim(str).toString();
                gapComposer3.updateRememberedValue(objRememberedValue32);
            }
            String str5 = (String) objRememberedValue32;
            Preferences$Key preferences$Key5 = PreferenceKeysKt.PlayerBackgroundStyleKey;
            Context context8 = (Context) gapComposer3.consume(staticProvidableCompositionLocal);
            Object objRememberedValue33 = gapComposer3.rememberedValue();
            Object obj18 = objRememberedValue33;
            if (objRememberedValue33 == neverEqualPolicy3) {
                CoroutineScope coroutineScopeCreateCompositionCoroutineScope4 = Stack.createCompositionCoroutineScope(gapComposer3);
                gapComposer3.updateRememberedValue(coroutineScopeCreateCompositionCoroutineScope4);
                obj18 = coroutineScopeCreateCompositionCoroutineScope4;
            }
            CoroutineScope coroutineScope6 = (CoroutineScope) obj18;
            int i6 = i2;
            Object objRememberedValue34 = gapComposer3.rememberedValue();
            if (objRememberedValue34 == neverEqualPolicy3) {
                dataStoreKt$rememberPreference$1$12 = dataStoreKt$rememberPreference$1$1RememberPreference9;
                dataStoreKt$rememberPreference$1$1 = dataStoreKt$rememberPreference$1$1RememberPreference10;
                Flow flowDistinctUntilChanged3 = StateFlowKt.distinctUntilChanged(new MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1(UtilsKt.getDataStore(context8).getData(), preferences$Key5, (byte) 9));
                gapComposer3.updateRememberedValue(flowDistinctUntilChanged3);
                obj = flowDistinctUntilChanged3;
            } else {
                dataStoreKt$rememberPreference$1$1 = dataStoreKt$rememberPreference$1$1RememberPreference10;
                dataStoreKt$rememberPreference$1$12 = dataStoreKt$rememberPreference$1$1RememberPreference9;
                obj = objRememberedValue34;
            }
            MutableState mutableStateCollectAsStateWithLifecycle6 = FileSystemsKt.collectAsStateWithLifecycle((Flow) obj, PlayerBackgroundStyle.DEFAULT, gapComposer3, 48);
            Object objRememberedValue35 = gapComposer3.rememberedValue();
            Object obj19 = objRememberedValue35;
            if (objRememberedValue35 == neverEqualPolicy3) {
                OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$6 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$6 = new OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$6(mutableStateCollectAsStateWithLifecycle6, coroutineScope6, context8, preferences$Key5);
                gapComposer3.updateRememberedValue(originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$6);
                obj19 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$6;
            }
            Preferences$Key preferences$Key6 = PreferenceKeysKt.DarkModeKey;
            Context context9 = (Context) gapComposer3.consume(staticProvidableCompositionLocal);
            Object objRememberedValue36 = gapComposer3.rememberedValue();
            Object obj20 = objRememberedValue36;
            if (objRememberedValue36 == neverEqualPolicy3) {
                CoroutineScope coroutineScopeCreateCompositionCoroutineScope5 = Stack.createCompositionCoroutineScope(gapComposer3);
                gapComposer3.updateRememberedValue(coroutineScopeCreateCompositionCoroutineScope5);
                obj20 = coroutineScopeCreateCompositionCoroutineScope5;
            }
            CoroutineScope coroutineScope7 = (CoroutineScope) obj20;
            Object objRememberedValue37 = gapComposer3.rememberedValue();
            Object obj21 = objRememberedValue37;
            if (objRememberedValue37 == neverEqualPolicy3) {
                Flow flowDistinctUntilChanged4 = StateFlowKt.distinctUntilChanged(new MainActivity$MetrolistApp$$inlined$rememberEnumPreference$1(UtilsKt.getDataStore(context9).getData(), preferences$Key6, (byte) 10));
                gapComposer3.updateRememberedValue(flowDistinctUntilChanged4);
                obj21 = flowDistinctUntilChanged4;
            }
            DarkMode darkMode = DarkMode.AUTO;
            MutableState mutableStateCollectAsStateWithLifecycle7 = FileSystemsKt.collectAsStateWithLifecycle((Flow) obj21, darkMode, gapComposer3, 48);
            Object objRememberedValue38 = gapComposer3.rememberedValue();
            Object obj22 = objRememberedValue38;
            if (objRememberedValue38 == neverEqualPolicy3) {
                OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$8 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$8 = new OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$8(mutableStateCollectAsStateWithLifecycle7, coroutineScope7, context9, preferences$Key6);
                gapComposer3.updateRememberedValue(originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$8);
                obj22 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$8;
            }
            OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$8 originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$82 = (OriginalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$8) obj22;
            boolean zIsSystemInDarkTheme = ImageKt.isSystemInDarkTheme(gapComposer3);
            boolean zChanged8 = gapComposer3.changed(((DarkMode) originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$82.getValue()).ordinal()) | gapComposer3.changed(zIsSystemInDarkTheme);
            Object objRememberedValue39 = gapComposer3.rememberedValue();
            Object obj23 = objRememberedValue39;
            if (zChanged8 || objRememberedValue39 == neverEqualPolicy3) {
                if (((DarkMode) originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$82.getValue()) != darkMode) {
                    zIsSystemInDarkTheme = ((DarkMode) originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$82.getValue()) == DarkMode.ON;
                }
                Boolean boolValueOf = Boolean.valueOf(zIsSystemInDarkTheme);
                gapComposer3.updateRememberedValue(boolValueOf);
                obj23 = boolValueOf;
            }
            ((Boolean) obj23).getClass();
            if (((CharSequence) dataStoreKt$rememberPreference$1$1RememberPreference3.$state.getValue()).length() == 0) {
                arrayList = RomanizationSettingsKt.defaultList;
            } else {
                List listSplit$default = StringsKt.split$default((CharSequence) dataStoreKt$rememberPreference$1$1RememberPreference3.$state.getValue(), new String[]{","}, 0, 6);
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    List listSplit$default2 = StringsKt.split$default((String) it.next(), new String[]{ServerSentEventKt.COLON}, 0, 6);
                    arrayList3.add(new Pair((String) listSplit$default2.get(0), Boolean.valueOf(Boolean.parseBoolean((String) listSplit$default2.get(1)))));
                }
                arrayList = arrayList3;
            }
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj24 = arrayList.get(i7);
                i7++;
                if (((Boolean) ((Pair) obj24).second).booleanValue()) {
                    arrayList4.add(obj24);
                }
            }
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
            int size2 = arrayList4.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj25 = arrayList4.get(i8);
                i8++;
                arrayList5.add((String) ((Pair) obj25).first);
            }
            boolean zChanged9 = gapComposer3.changed(str5) | gapComposer3.changed(coroutineScope5);
            Object objRememberedValue40 = gapComposer3.rememberedValue();
            if (zChanged9 || objRememberedValue40 == neverEqualPolicy3) {
                if (str5 == null || str5.equals("LYRICS_NOT_FOUND")) {
                    arrayList2 = arrayList5;
                    objRememberedValue40 = EmptyList.INSTANCE;
                } else if (StringsKt__StringsJVMKt.startsWith(str5, "[", false)) {
                    LyricsUtils lyricsUtils = LyricsUtils.INSTANCE;
                    List<LyricsEntry> lyrics = LyricsUtils.parseLyrics(str5);
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(lyrics, 10));
                    for (LyricsEntry lyricsEntry : lyrics) {
                        ArrayList arrayList7 = arrayList5;
                        LyricsEntry lyricsEntry2 = new LyricsEntry(lyricsEntry.time, lyricsEntry.text, lyricsEntry.words, lyricsEntry.agent, lyricsEntry.isBackground, 24);
                        String str6 = str5;
                        AwaitKt.launch$default(coroutineScope5, null, null, new DiscordRpcManager.AnonymousClass4(lyricsEntry, str6, arrayList7, lyricsEntry2, dataStoreKt$rememberPreference$1$1RememberPreference5, null, (byte) 5), 3);
                        arrayList6.add(lyricsEntry2);
                        str5 = str6;
                        arrayList5 = arrayList7;
                    }
                    arrayList2 = arrayList5;
                    objRememberedValue40 = CollectionsKt.plus((Iterable) arrayList6, (Collection) CollectionsKt__IterablesKt.listOf(LyricsEntry.HEAD_LYRICS_ENTRY));
                } else {
                    arrayList2 = arrayList5;
                    List listLines = StringsKt.lines(str5);
                    ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLines, 10));
                    int i9 = 0;
                    for (Object obj26 : listLines) {
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            CollectionsKt__IterablesKt.throwIndexOverflow();
                            throw null;
                        }
                        String str7 = (String) obj26;
                        LyricsEntry lyricsEntry3 = new LyricsEntry(i9 * 100, str7, null, null, false, 124);
                        ArrayList arrayList9 = arrayList2;
                        arrayList2 = arrayList9;
                        AwaitKt.launch$default(coroutineScope5, null, null, new DiscordRpcManager.AnonymousClass4(str7, str5, lyricsEntry3, arrayList9, dataStoreKt$rememberPreference$1$1RememberPreference5, null, (byte) 6), 3);
                        arrayList8.add(lyricsEntry3);
                        i9 = i10;
                    }
                    str5 = str5;
                    objRememberedValue40 = arrayList8;
                }
                gapComposer3.updateRememberedValue(objRememberedValue40);
            } else {
                arrayList2 = arrayList5;
            }
            List list3 = (List) objRememberedValue40;
            boolean zChanged10 = gapComposer3.changed(str5);
            Object objRememberedValue41 = gapComposer3.rememberedValue();
            Object obj27 = objRememberedValue41;
            if (zChanged10 || objRememberedValue41 == neverEqualPolicy3) {
                Boolean boolValueOf2 = Boolean.valueOf(LyricsFormatKt.lyricsTextLooksSynced(str5));
                gapComposer3.updateRememberedValue(boolValueOf2);
                obj27 = boolValueOf2;
            }
            boolean zBooleanValue = ((Boolean) obj27).booleanValue();
            final MutableState mutableStateCollectAsStateWithLifecycle8 = FileSystemsKt.collectAsStateWithLifecycle(LyricsTranslationHelper.status, gapComposer3);
            Object objRememberedValue42 = gapComposer3.rememberedValue();
            Object obj28 = objRememberedValue42;
            if (objRememberedValue42 == neverEqualPolicy3) {
                AlbumMenuKt$$ExternalSyntheticLambda13 albumMenuKt$$ExternalSyntheticLambda13 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 19);
                gapComposer3.updateRememberedValue(albumMenuKt$$ExternalSyntheticLambda13);
                obj28 = albumMenuKt$$ExternalSyntheticLambda13;
            }
            Unit unit2 = Unit.INSTANCE;
            Stack.DisposableEffect(unit2, (Function1) obj28, gapComposer3);
            Object[] objArr = {list3, (LyricsEntity) mutableStateCollectAsStateWithLifecycle4.getValue(), (String) dataStoreKt$rememberPreference$1$1RememberPreference14.$state.getValue(), (String) dataStoreKt$rememberPreference$1$1RememberPreference15.$state.getValue()};
            boolean zChangedInstance4 = gapComposer3.changedInstance(list3) | gapComposer3.changed(mutableStateCollectAsStateWithLifecycle4) | gapComposer3.changed(dataStoreKt$rememberPreference$1$1RememberPreference14) | gapComposer3.changed(dataStoreKt$rememberPreference$1$1RememberPreference15);
            Object objRememberedValue43 = gapComposer3.rememberedValue();
            if (zChangedInstance4 || objRememberedValue43 == neverEqualPolicy3) {
                QueueKt$Queue$5$1$1 queueKt$Queue$5$1$1 = new QueueKt$Queue$5$1$1(list3, mutableStateCollectAsStateWithLifecycle4, dataStoreKt$rememberPreference$1$1RememberPreference14, dataStoreKt$rememberPreference$1$1RememberPreference15, null, (byte) 5);
                musicDatabase = musicDatabase2;
                objRememberedValue43 = queueKt$Queue$5$1$1;
                list = list3;
                mutableState = mutableStateCollectAsStateWithLifecycle4;
                dataStoreKt$rememberPreference$1$13 = dataStoreKt$rememberPreference$1$1RememberPreference15;
                gapComposer3.updateRememberedValue(objRememberedValue43);
            } else {
                mutableState = mutableStateCollectAsStateWithLifecycle4;
                musicDatabase = musicDatabase2;
                list = list3;
                dataStoreKt$rememberPreference$1$13 = dataStoreKt$rememberPreference$1$1RememberPreference15;
            }
            Stack.LaunchedEffect(objArr, (Function2) objRememberedValue43, gapComposer3);
            String strStringResource4 = MathKt.stringResource(R.string.ai_api_key_required, gapComposer3);
            Boolean boolValueOf3 = Boolean.valueOf(z);
            Integer numValueOf = Integer.valueOf(list.size());
            DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$15 = dataStoreKt$rememberPreference$1$1;
            String str8 = str5;
            int i11 = i6 & 896;
            boolean zChanged11 = gapComposer3.changed(dataStoreKt$rememberPreference$1$1RememberPreference11) | gapComposer3.changed(dataStoreKt$rememberPreference$1$15) | gapComposer3.changed(dataStoreKt$rememberPreference$1$12) | (i11 == 256) | gapComposer3.changedInstance(list) | gapComposer3.changed(dataStoreKt$rememberPreference$1$1RememberPreference14) | gapComposer3.changed(dataStoreKt$rememberPreference$1$1RememberPreference12) | gapComposer3.changed(dataStoreKt$rememberPreference$1$1RememberPreference13) | gapComposer3.changed(dataStoreKt$rememberPreference$1$13) | gapComposer3.changedInstance(coroutineScope5) | gapComposer3.changedInstance(context5) | gapComposer3.changed(dataStoreKt$rememberPreference$1$1RememberPreference16) | gapComposer3.changed(mutableStateCollectAsStateWithLifecycle5) | gapComposer3.changedInstance(musicDatabase) | gapComposer3.changed(dataStoreKt$rememberPreference$1$1RememberPreference17) | gapComposer3.changed(strStringResource4);
            Object objRememberedValue44 = gapComposer3.rememberedValue();
            if (zChanged11 || objRememberedValue44 == neverEqualPolicy3) {
                i3 = i11;
                unit = unit2;
                bool = boolValueOf3;
                num = numValueOf;
                neverEqualPolicy = neverEqualPolicy3;
                playerConnection = playerConnection4;
                str2 = str8;
                z2 = zBooleanValue;
                dataStoreKt$rememberPreference$1$14 = dataStoreKt$rememberPreference$1$1RememberPreference2;
                DataStoreKt$rememberPreference$1$1 dataStoreKt$rememberPreference$1$16 = dataStoreKt$rememberPreference$1$13;
                List list4 = list;
                OriginalLyricsKt$OriginalLyrics$3$1 originalLyricsKt$OriginalLyrics$3$1 = new OriginalLyricsKt$OriginalLyrics$3$1(z, list4, coroutineScope5, context5, musicDatabase, strStringResource4, dataStoreKt$rememberPreference$1$1RememberPreference11, dataStoreKt$rememberPreference$1$15, dataStoreKt$rememberPreference$1$12, dataStoreKt$rememberPreference$1$1RememberPreference14, dataStoreKt$rememberPreference$1$1RememberPreference12, dataStoreKt$rememberPreference$1$1RememberPreference13, dataStoreKt$rememberPreference$1$16, dataStoreKt$rememberPreference$1$1RememberPreference16, mutableStateCollectAsStateWithLifecycle5, dataStoreKt$rememberPreference$1$1RememberPreference17, null);
                z3 = z;
                list2 = list4;
                coroutineScope = coroutineScope5;
                context = context5;
                mutableState2 = mutableStateCollectAsStateWithLifecycle5;
                GapComposer gapComposer4 = gapComposer3;
                gapComposer4.updateRememberedValue(originalLyricsKt$OriginalLyrics$3$1);
                obj2 = originalLyricsKt$OriginalLyrics$3$1;
                gapComposer2 = gapComposer4;
            } else {
                z3 = z;
                i3 = i11;
                unit = unit2;
                list2 = list;
                bool = boolValueOf3;
                num = numValueOf;
                neverEqualPolicy = neverEqualPolicy3;
                coroutineScope = coroutineScope5;
                context = context5;
                gapComposer2 = gapComposer3;
                mutableState2 = mutableStateCollectAsStateWithLifecycle5;
                playerConnection = playerConnection4;
                str2 = str8;
                z2 = zBooleanValue;
                dataStoreKt$rememberPreference$1$14 = dataStoreKt$rememberPreference$1$1RememberPreference2;
                obj2 = objRememberedValue44;
            }
            Stack.LaunchedEffect(bool, num, (Function2) obj2, gapComposer2);
            boolean zChangedInstance5 = gapComposer2.changedInstance(list2);
            Object objRememberedValue45 = gapComposer2.rememberedValue();
            if (zChangedInstance5) {
                neverEqualPolicy2 = neverEqualPolicy;
            } else {
                neverEqualPolicy2 = neverEqualPolicy;
                if (objRememberedValue45 != neverEqualPolicy2) {
                    i4 = 0;
                    continuation = null;
                    obj3 = objRememberedValue45;
                }
                Stack.LaunchedEffect(gapComposer2, unit, (Function2) obj3);
                long j2 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.onSurface;
                objRememberedValue = gapComposer2.rememberedValue();
                Object objM = objRememberedValue;
                if (objRememberedValue == neverEqualPolicy2) {
                    objM = Fragment$5$$ExternalSyntheticOutline0.m(-1, gapComposer2);
                }
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = (ParcelableSnapshotMutableIntState) objM;
                objRememberedValue2 = gapComposer2.rememberedValue();
                Object obj29 = objRememberedValue2;
                if (objRememberedValue2 == neverEqualPolicy2) {
                    ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState4 = new ParcelableSnapshotMutableLongState(0L);
                    gapComposer2.updateRememberedValue(parcelableSnapshotMutableLongState4);
                    obj29 = parcelableSnapshotMutableLongState4;
                }
                final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState5 = (ParcelableSnapshotMutableLongState) obj29;
                Object[] objArr2 = new Object[i4];
                objRememberedValue3 = gapComposer2.rememberedValue();
                if (objRememberedValue3 != neverEqualPolicy2) {
                    AlbumMenuKt$$ExternalSyntheticLambda3 albumMenuKt$$ExternalSyntheticLambda3 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 1);
                    gapComposer2.updateRememberedValue(albumMenuKt$$ExternalSyntheticLambda3);
                    obj4 = albumMenuKt$$ExternalSyntheticLambda3;
                } else {
                    obj4 = objRememberedValue3;
                }
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState3 = (ParcelableSnapshotMutableIntState) SaverKt.rememberSaveable(objArr2, (Function0) obj4, gapComposer2, 48);
                Object[] objArr3 = new Object[i4];
                objRememberedValue4 = gapComposer2.rememberedValue();
                if (objRememberedValue4 != neverEqualPolicy2) {
                    continuation2 = continuation;
                    AlbumMenuKt$$ExternalSyntheticLambda3 albumMenuKt$$ExternalSyntheticLambda32 = new AlbumMenuKt$$ExternalSyntheticLambda3((byte) 2);
                    gapComposer2.updateRememberedValue(albumMenuKt$$ExternalSyntheticLambda32);
                    obj5 = albumMenuKt$$ExternalSyntheticLambda32;
                } else {
                    continuation2 = continuation;
                    obj5 = objRememberedValue4;
                }
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState4 = (ParcelableSnapshotMutableIntState) SaverKt.rememberSaveable(objArr3, (Function0) obj5, gapComposer2, 48);
                Object[] objArr4 = new Object[i4];
                objRememberedValue5 = gapComposer2.rememberedValue();
                Object obj30 = objRememberedValue5;
                if (objRememberedValue5 == neverEqualPolicy2) {
                    CachedItem$$ExternalSyntheticLambda0 cachedItem$$ExternalSyntheticLambda0 = new CachedItem$$ExternalSyntheticLambda0((byte) 23);
                    gapComposer2.updateRememberedValue(cachedItem$$ExternalSyntheticLambda0);
                    obj30 = cachedItem$$ExternalSyntheticLambda0;
                }
                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState6 = (ParcelableSnapshotMutableLongState) SaverKt.rememberSaveable(objArr4, (Function0) obj30, gapComposer2, 48);
                objRememberedValue6 = gapComposer2.rememberedValue();
                Object obj31 = objRememberedValue6;
                if (objRememberedValue6 == neverEqualPolicy2) {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default = Stack.mutableStateOf$default(Boolean.FALSE);
                    gapComposer2.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default);
                    obj31 = parcelableSnapshotMutableStateMutableStateOf$default;
                }
                MutableState mutableState17 = (MutableState) obj31;
                Object[] objArr5 = new Object[i4];
                objRememberedValue7 = gapComposer2.rememberedValue();
                Object obj32 = objRememberedValue7;
                if (objRememberedValue7 == neverEqualPolicy2) {
                    CachedItem$$ExternalSyntheticLambda0 cachedItem$$ExternalSyntheticLambda02 = new CachedItem$$ExternalSyntheticLambda0((byte) 24);
                    gapComposer2.updateRememberedValue(cachedItem$$ExternalSyntheticLambda02);
                    obj32 = cachedItem$$ExternalSyntheticLambda02;
                }
                MutableState mutableState18 = (MutableState) SaverKt.rememberSaveable(objArr5, (Function0) obj32, gapComposer2, 48);
                Object[] objArr6 = new Object[i4];
                objRememberedValue8 = gapComposer2.rememberedValue();
                Object obj33 = objRememberedValue8;
                if (objRememberedValue8 == neverEqualPolicy2) {
                    CachedItem$$ExternalSyntheticLambda0 cachedItem$$ExternalSyntheticLambda03 = new CachedItem$$ExternalSyntheticLambda0((byte) 25);
                    gapComposer2.updateRememberedValue(cachedItem$$ExternalSyntheticLambda03);
                    obj33 = cachedItem$$ExternalSyntheticLambda03;
                }
                MutableState mutableState19 = (MutableState) SaverKt.rememberSaveable(objArr6, (Function0) obj33, gapComposer2, 48);
                Object[] objArr7 = new Object[i4];
                objRememberedValue9 = gapComposer2.rememberedValue();
                Object obj34 = objRememberedValue9;
                if (objRememberedValue9 == neverEqualPolicy2) {
                    CachedItem$$ExternalSyntheticLambda0 cachedItem$$ExternalSyntheticLambda04 = new CachedItem$$ExternalSyntheticLambda0((byte) 26);
                    gapComposer2.updateRememberedValue(cachedItem$$ExternalSyntheticLambda04);
                    obj34 = cachedItem$$ExternalSyntheticLambda04;
                }
                MutableState mutableState20 = (MutableState) SaverKt.rememberSaveable(objArr7, (Function0) obj34, gapComposer2, 48);
                objRememberedValue10 = gapComposer2.rememberedValue();
                Object obj35 = objRememberedValue10;
                if (objRememberedValue10 == neverEqualPolicy2) {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default2 = Stack.mutableStateOf$default(Boolean.FALSE);
                    gapComposer2.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default2);
                    obj35 = parcelableSnapshotMutableStateMutableStateOf$default2;
                }
                final MutableState mutableState21 = (MutableState) obj35;
                objRememberedValue11 = gapComposer2.rememberedValue();
                Object obj36 = objRememberedValue11;
                if (objRememberedValue11 == neverEqualPolicy2) {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default3 = Stack.mutableStateOf$default(Boolean.FALSE);
                    gapComposer2.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default3);
                    obj36 = parcelableSnapshotMutableStateMutableStateOf$default3;
                }
                final MutableState mutableState22 = (MutableState) obj36;
                objRememberedValue12 = gapComposer2.rememberedValue();
                Object obj37 = objRememberedValue12;
                if (objRememberedValue12 == neverEqualPolicy2) {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default4 = Stack.mutableStateOf$default(continuation2);
                    gapComposer2.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default4);
                    obj37 = parcelableSnapshotMutableStateMutableStateOf$default4;
                }
                final MutableState mutableState23 = (MutableState) obj37;
                objRememberedValue13 = gapComposer2.rememberedValue();
                Object obj38 = objRememberedValue13;
                if (objRememberedValue13 == neverEqualPolicy2) {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default5 = Stack.mutableStateOf$default(Boolean.FALSE);
                    gapComposer2.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default5);
                    obj38 = parcelableSnapshotMutableStateMutableStateOf$default5;
                }
                final MutableState mutableState24 = (MutableState) obj38;
                objRememberedValue14 = gapComposer2.rememberedValue();
                if (objRememberedValue14 != neverEqualPolicy2) {
                    context2 = context;
                    ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default6 = Stack.mutableStateOf$default(new Color(-61884757838921728L));
                    gapComposer2.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default6);
                    obj6 = parcelableSnapshotMutableStateMutableStateOf$default6;
                } else {
                    context2 = context;
                    obj6 = objRememberedValue14;
                }
                final MutableState mutableState25 = (MutableState) obj6;
                objRememberedValue15 = gapComposer2.rememberedValue();
                Object obj39 = objRememberedValue15;
                if (objRememberedValue15 == neverEqualPolicy2) {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default7 = Stack.mutableStateOf$default(new Color(-4294967296L));
                    gapComposer2.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default7);
                    obj39 = parcelableSnapshotMutableStateMutableStateOf$default7;
                }
                final MutableState mutableState26 = (MutableState) obj39;
                objRememberedValue16 = gapComposer2.rememberedValue();
                Object obj40 = objRememberedValue16;
                if (objRememberedValue16 == neverEqualPolicy2) {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default8 = Stack.mutableStateOf$default(new Color(ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.7f, Color.m483getColorSpaceimpl(-4294967296L))));
                    gapComposer2.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default8);
                    obj40 = parcelableSnapshotMutableStateMutableStateOf$default8;
                }
                final MutableState mutableState27 = (MutableState) obj40;
                Object[] objArr8 = new Object[0];
                objRememberedValue17 = gapComposer2.rememberedValue();
                Object obj41 = objRememberedValue17;
                if (objRememberedValue17 == neverEqualPolicy2) {
                    CachedItem$$ExternalSyntheticLambda0 cachedItem$$ExternalSyntheticLambda05 = new CachedItem$$ExternalSyntheticLambda0((byte) 27);
                    gapComposer2.updateRememberedValue(cachedItem$$ExternalSyntheticLambda05);
                    obj41 = cachedItem$$ExternalSyntheticLambda05;
                }
                MutableState mutableState28 = (MutableState) SaverKt.rememberSaveable(objArr8, (Function0) obj41, gapComposer2, 48);
                objRememberedValue18 = gapComposer2.rememberedValue();
                Object objM2 = objRememberedValue18;
                if (objRememberedValue18 == neverEqualPolicy2) {
                    objM2 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2);
                }
                SnapshotStateList snapshotStateList3 = (SnapshotStateList) objM2;
                objRememberedValue19 = gapComposer2.rememberedValue();
                Object obj42 = objRememberedValue19;
                if (objRememberedValue19 == neverEqualPolicy2) {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default9 = Stack.mutableStateOf$default(Boolean.FALSE);
                    gapComposer2.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default9);
                    obj42 = parcelableSnapshotMutableStateMutableStateOf$default9;
                }
                final MutableState mutableState29 = (MutableState) obj42;
                lyricsEntity = (LyricsEntity) mutableState.getValue();
                if ((lyricsEntity == null ? lyricsEntity.provider : continuation2) == null) {
                    z4 = false;
                    lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(gapComposer2);
                    objRememberedValue20 = gapComposer2.rememberedValue();
                    Object obj43 = objRememberedValue20;
                    if (objRememberedValue20 == neverEqualPolicy2) {
                        ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default10 = Stack.mutableStateOf$default(Boolean.FALSE);
                        gapComposer2.updateRememberedValue(parcelableSnapshotMutableStateMutableStateOf$default10);
                        obj43 = parcelableSnapshotMutableStateMutableStateOf$default10;
                    }
                    mutableState3 = (MutableState) obj43;
                    Object[] objArr9 = new Object[0];
                    objRememberedValue21 = gapComposer2.rememberedValue();
                    Object obj44 = objRememberedValue21;
                    if (objRememberedValue21 == neverEqualPolicy2) {
                        CachedItem$$ExternalSyntheticLambda0 cachedItem$$ExternalSyntheticLambda06 = new CachedItem$$ExternalSyntheticLambda0((byte) 28);
                        gapComposer2.updateRememberedValue(cachedItem$$ExternalSyntheticLambda06);
                        obj44 = cachedItem$$ExternalSyntheticLambda06;
                    }
                    mutableState4 = (MutableState) SaverKt.rememberSaveable(objArr9, (Function0) obj44, gapComposer2, 48);
                    boolean zOriginalLyrics$lambda$85 = OriginalLyrics$lambda$85(mutableState28);
                    zChanged = gapComposer2.changed(mutableState28);
                    Object objRememberedValue46 = gapComposer2.rememberedValue();
                    if (!zChanged || objRememberedValue46 == neverEqualPolicy2) {
                        i5 = 0;
                        OriginalLyricsKt$$ExternalSyntheticLambda1 originalLyricsKt$$ExternalSyntheticLambda1 = new OriginalLyricsKt$$ExternalSyntheticLambda1(snapshotStateList3, mutableState28, (byte) 0);
                        gapComposer2.updateRememberedValue(originalLyricsKt$$ExternalSyntheticLambda1);
                        obj7 = originalLyricsKt$$ExternalSyntheticLambda1;
                    } else {
                        i5 = 0;
                        obj7 = objRememberedValue46;
                    }
                    coil3.util.UtilsKt.BackHandler(zOriginalLyrics$lambda$85, (Function0) obj7, gapComposer2, i5, i5);
                    strStringResource = MathKt.stringResource(R.string.max_selection_limit, new Object[]{5}, gapComposer2);
                    Boolean bool4 = (Boolean) mutableState29.getValue();
                    bool4.getClass();
                    context3 = context2;
                    zChangedInstance = gapComposer2.changedInstance(context3) | gapComposer2.changed(strStringResource);
                    Object objRememberedValue47 = gapComposer2.rememberedValue();
                    if (!zChangedInstance || objRememberedValue47 == neverEqualPolicy2) {
                        parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState3;
                        mutableState5 = mutableState19;
                        lazyListState = lazyListStateRememberLazyListState;
                        snapshotStateList = snapshotStateList3;
                        z5 = z4;
                        anonymousClass1 = new SyncUtils$createPlaylist$1.AnonymousClass1(context3, strStringResource, (Object) mutableState29, continuation2, (byte) 10);
                        gapComposer2.updateRememberedValue(anonymousClass1);
                    } else {
                        anonymousClass1 = objRememberedValue47;
                        snapshotStateList = snapshotStateList3;
                        parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState3;
                        mutableState5 = mutableState19;
                        lazyListState = lazyListStateRememberLazyListState;
                        z5 = z4;
                    }
                    Stack.LaunchedEffect(gapComposer2, bool4, (Function2) anonymousClass1);
                    lifecycleOwner = (LifecycleOwner) gapComposer2.consume(LocalLifecycleOwnerKt.LocalLifecycleOwner);
                    Boolean boolValueOf4 = Boolean.valueOf(z3);
                    z6 = z5;
                    zChangedInstance2 = gapComposer2.changedInstance(context3) | (i3 != 256);
                    Object objRememberedValue48 = gapComposer2.rememberedValue();
                    obj8 = objRememberedValue48;
                    if (!zChangedInstance2 || objRememberedValue48 == neverEqualPolicy2) {
                        OriginalLyricsKt$$ExternalSyntheticLambda2 originalLyricsKt$$ExternalSyntheticLambda2 = new OriginalLyricsKt$$ExternalSyntheticLambda2(context3, z3, (byte) 0);
                        gapComposer2.updateRememberedValue(originalLyricsKt$$ExternalSyntheticLambda2);
                        obj8 = originalLyricsKt$$ExternalSyntheticLambda2;
                    }
                    Stack.DisposableEffect(boolValueOf4, (Function1) obj8, gapComposer2);
                    zChanged2 = gapComposer2.changed(lazyListState) | gapComposer2.changed(mutableState18) | gapComposer2.changed(mutableState20) | gapComposer2.changedInstance(lifecycleOwner);
                    objRememberedValue22 = gapComposer2.rememberedValue();
                    if (!zChanged2 || objRememberedValue22 == neverEqualPolicy2) {
                        LazyListState lazyListState5 = lazyListState;
                        objRememberedValue22 = new AlbumMenuKt$$ExternalSyntheticLambda40(lifecycleOwner, lazyListState5, parcelableSnapshotMutableIntState2, mutableState18, mutableState20);
                        lazyListState2 = lazyListState5;
                        mutableState6 = mutableState18;
                        gapComposer2.updateRememberedValue(objRememberedValue22);
                    } else {
                        mutableState6 = mutableState18;
                        lazyListState2 = lazyListState;
                    }
                    Stack.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue22, gapComposer2);
                    zChanged3 = gapComposer2.changed(mutableState28);
                    Object objRememberedValue49 = gapComposer2.rememberedValue();
                    if (!zChanged3 || objRememberedValue49 == neverEqualPolicy2) {
                        QueueKt$Queue$5$2$1 queueKt$Queue$5$2$1 = new QueueKt$Queue$5$2$1(snapshotStateList, mutableState28, null, (byte) 1);
                        gapComposer2.updateRememberedValue(queueKt$Queue$5$2$1);
                        obj9 = queueKt$Queue$5$2$1;
                    } else {
                        obj9 = objRememberedValue49;
                    }
                    Stack.LaunchedEffect(gapComposer2, list2, (Function2) obj9);
                    str3 = str2;
                    playerConnection2 = playerConnection;
                    zChanged4 = gapComposer2.changed(str3) | ((i6 & 14) != 4) | gapComposer2.changedInstance(playerConnection2) | gapComposer2.changed(mutableState2) | gapComposer2.changedInstance(list2);
                    Object objRememberedValue50 = gapComposer2.rememberedValue();
                    if (!zChanged4 || objRememberedValue50 == neverEqualPolicy2) {
                        LazyListState lazyListState6 = lazyListState2;
                        mutableState7 = mutableState2;
                        lazyListState3 = lazyListState6;
                        mutableState8 = mutableState20;
                        snapshotStateList2 = snapshotStateList;
                        mutableState9 = mutableState28;
                        context4 = context3;
                        mutableState10 = mutableState5;
                        parcelableSnapshotMutableLongState = parcelableSnapshotMutableLongState6;
                        j = j2;
                        mutableState11 = mutableState17;
                        mutableState12 = mutableState4;
                        mutableState13 = mutableState6;
                        originalLyricsKt$OriginalLyrics$10$1 = new OriginalLyricsKt$OriginalLyrics$10$1(str3, function0, playerConnection2, list2, parcelableSnapshotMutableIntState2, mutableState11, parcelableSnapshotMutableLongState5, mutableState7, null);
                        str4 = str3;
                        gapComposer2.updateRememberedValue(originalLyricsKt$OriginalLyrics$10$1);
                    } else {
                        LazyListState lazyListState7 = lazyListState2;
                        mutableState7 = mutableState2;
                        lazyListState3 = lazyListState7;
                        mutableState8 = mutableState20;
                        snapshotStateList2 = snapshotStateList;
                        mutableState9 = mutableState28;
                        originalLyricsKt$OriginalLyrics$10$1 = objRememberedValue50;
                        context4 = context3;
                        mutableState10 = mutableState5;
                        parcelableSnapshotMutableLongState = parcelableSnapshotMutableLongState6;
                        j = j2;
                        mutableState11 = mutableState17;
                        mutableState12 = mutableState4;
                        mutableState13 = mutableState6;
                        str4 = str3;
                    }
                    Stack.LaunchedEffect(gapComposer2, str4, (Function2) originalLyricsKt$OriginalLyrics$10$1);
                    Boolean bool5 = (Boolean) mutableState11.getValue();
                    bool5.getClass();
                    Long lValueOf = Long.valueOf(parcelableSnapshotMutableLongState.getLongValue());
                    parcelableSnapshotMutableLongState2 = parcelableSnapshotMutableLongState;
                    zChanged5 = gapComposer2.changed(parcelableSnapshotMutableLongState2);
                    Object objRememberedValue51 = gapComposer2.rememberedValue();
                    if (!zChanged5 || objRememberedValue51 == neverEqualPolicy2) {
                        playerConnection3 = playerConnection2;
                        OriginalLyricsKt$OriginalLyrics$11$1 originalLyricsKt$OriginalLyrics$11$1 = new OriginalLyricsKt$OriginalLyrics$11$1(mutableState11, parcelableSnapshotMutableLongState2, null, (byte) 0);
                        gapComposer2.updateRememberedValue(originalLyricsKt$OriginalLyrics$11$1);
                        obj10 = originalLyricsKt$OriginalLyrics$11$1;
                    } else {
                        playerConnection3 = playerConnection2;
                        obj10 = objRememberedValue51;
                    }
                    Stack.LaunchedEffect(bool5, lValueOf, (Function2) obj10, gapComposer2);
                    zChangedInstance3 = gapComposer2.changedInstance(coroutineScope) | gapComposer2.changedInstance(list2) | gapComposer2.changed(z6) | gapComposer2.changed(lazyListState3) | gapComposer2.changed(mutableState12);
                    objRememberedValue23 = gapComposer2.rememberedValue();
                    if (!zChangedInstance3 || objRememberedValue23 == neverEqualPolicy2) {
                        CoroutineScope coroutineScope8 = coroutineScope;
                        mutableState14 = mutableState3;
                        objRememberedValue23 = new OriginalLyricsKt$$ExternalSyntheticLambda4(coroutineScope8, parcelableSnapshotMutableIntState2, lazyListState3, mutableState14, list2, z6, mutableState12);
                        coroutineScope2 = coroutineScope8;
                        z7 = z6;
                        parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState2;
                        gapComposer2.updateRememberedValue(objRememberedValue23);
                    } else {
                        coroutineScope2 = coroutineScope;
                        z7 = z6;
                        mutableState14 = mutableState3;
                    }
                    final MutableState mutableStateRememberUpdatedState = Stack.rememberUpdatedState((Function0) objRememberedValue23, gapComposer2);
                    Integer numValueOf2 = Integer.valueOf(parcelableSnapshotMutableIntState2.getIntValue());
                    Long lValueOf2 = Long.valueOf(parcelableSnapshotMutableLongState2.getLongValue());
                    Boolean bool6 = (Boolean) mutableState13.getValue();
                    bool6.getClass();
                    Boolean bool7 = (Boolean) mutableState12.getValue();
                    bool7.getClass();
                    Object[] objArr10 = {numValueOf2, lValueOf2, bool6, bool7};
                    z8 = z2;
                    mutableState15 = mutableState13;
                    mutableState16 = mutableState8;
                    lazyListState4 = lazyListState3;
                    zChanged6 = gapComposer2.changed(z8) | gapComposer2.changed(mutableState12) | gapComposer2.changed(mutableState10) | gapComposer2.changed(mutableState15) | gapComposer2.changedInstance(list2) | gapComposer2.changed(z7) | gapComposer2.changed(lazyListState3) | gapComposer2.changed(mutableState16) | gapComposer2.changed(parcelableSnapshotMutableIntState) | gapComposer2.changed(parcelableSnapshotMutableLongState2) | gapComposer2.changed(parcelableSnapshotMutableIntState4) | gapComposer2.changed(dataStoreKt$rememberPreference$1$14);
                    objRememberedValue24 = gapComposer2.rememberedValue();
                    if (!zChanged6 || objRememberedValue24 == neverEqualPolicy2) {
                        boolean z12 = z7;
                        z9 = z8;
                        parcelableSnapshotMutableLongState3 = parcelableSnapshotMutableLongState2;
                        objRememberedValue24 = new OriginalLyricsKt$OriginalLyrics$12$1(z9, mutableState12, parcelableSnapshotMutableIntState2, mutableState10, mutableState15, lazyListState4, mutableState14, list2, z12, mutableState16, parcelableSnapshotMutableIntState, mutableState11, parcelableSnapshotMutableLongState3, parcelableSnapshotMutableIntState4, dataStoreKt$rememberPreference$1$14, null);
                        lazyListState4 = lazyListState4;
                        z10 = z12;
                        gapComposer2.updateRememberedValue(objRememberedValue24);
                    } else {
                        z10 = z7;
                        z9 = z8;
                        parcelableSnapshotMutableLongState3 = parcelableSnapshotMutableLongState2;
                    }
                    Stack.LaunchedEffect(objArr10, (Function2) objRememberedValue24, gapComposer2);
                    modifier2 = modifier;
                    final MutableState mutableState30 = mutableState11;
                    final MutableState mutableState31 = mutableState12;
                    final boolean z13 = z9;
                    final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState5 = parcelableSnapshotMutableIntState2;
                    final boolean z14 = z10;
                    final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState6 = parcelableSnapshotMutableIntState;
                    final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState7 = parcelableSnapshotMutableLongState3;
                    final List list5 = list2;
                    final MutableState mutableState32 = mutableState7;
                    final PlayerConnection playerConnection5 = playerConnection3;
                    final ArrayList arrayList10 = arrayList2;
                    final LazyListState lazyListState8 = lazyListState4;
                    OffsetKt.BoxWithConstraints(OffsetKt.m139paddingqDBjuR0$default(modifier2.then(SizeKt.FillWholeMaxSize), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 12.0f, 7), Alignment.Companion.TopCenter, Expect_jvmKt.rememberComposableLambda(-1647824693, new Function3() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda5
                        /* JADX WARN: Removed duplicated region for block: B:118:0x06ff  */
                        /* JADX WARN: Removed duplicated region for block: B:121:0x071e  */
                        /* JADX WARN: Removed duplicated region for block: B:123:0x0766  */
                        /* JADX WARN: Removed duplicated region for block: B:36:0x01b0  */
                        /* JADX WARN: Removed duplicated region for block: B:41:0x027a  */
                        /* JADX WARN: Removed duplicated region for block: B:51:0x042b  */
                        /* JADX WARN: Removed duplicated region for block: B:52:0x042f  */
                        /* JADX WARN: Removed duplicated region for block: B:59:0x0460  */
                        /* JADX WARN: Removed duplicated region for block: B:62:0x0469  */
                        /* JADX WARN: Removed duplicated region for block: B:65:0x048a  */
                        /* JADX WARN: Removed duplicated region for block: B:68:0x04ce  */
                        /* JADX WARN: Removed duplicated region for block: B:71:0x04ed  */
                        /* JADX WARN: Removed duplicated region for block: B:74:0x054a  */
                        /* JADX WARN: Removed duplicated region for block: B:78:0x0572  */
                        /* JADX WARN: Removed duplicated region for block: B:87:0x05f1  */
                        @Override // kotlin.jvm.functions.Function3
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke(Object obj45, Object obj46, Object obj47) {
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0;
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02;
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03;
                            Function0 function03;
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04;
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05;
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda06;
                            boolean zAreEqual;
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda07;
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda08;
                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda09;
                            Object obj48;
                            Function0 function04;
                            float f;
                            final MutableState mutableState33;
                            final List list6;
                            final MutableState mutableState34;
                            GapComposer gapComposer5;
                            boolean z15;
                            Object objRememberedValue52;
                            Object objRememberedValue53;
                            GapComposer gapComposer6;
                            Object objRememberedValue54;
                            Object objRememberedValue55;
                            final MutableState mutableState35;
                            boolean zBooleanValue2;
                            String str9;
                            MutableState mutableState36;
                            String str10;
                            MutableState mutableState37;
                            int i12;
                            final int i13;
                            boolean zChanged12;
                            Object objRememberedValue56;
                            Context context10;
                            String str11;
                            Object objRememberedValue57;
                            Function0 function05;
                            BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = (BoxWithConstraintsScopeImpl) obj45;
                            Composer composer2 = (Composer) obj46;
                            int iIntValue = ((Integer) obj47).intValue();
                            boxWithConstraintsScopeImpl.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((GapComposer) composer2).changed(boxWithConstraintsScopeImpl) ? 4 : 2;
                            }
                            byte b2 = 0;
                            GapComposer gapComposer7 = (GapComposer) composer2;
                            if (gapComposer7.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                Modifier modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(ZIndexModifierKt.zIndex(SizeKt.fillMaxWidth(companion, 1.0f), 1.0f), CropImageView.DEFAULT_ASPECT_RATIO, 56.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 13);
                                BiasAlignment biasAlignment = Alignment.Companion.Center;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                int iHashCode = Long.hashCode(gapComposer7.compositeKeyHashCode);
                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer7.currentCompositionLocalScope();
                                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer7, modifierM139paddingqDBjuR0$default);
                                ComposeUiNode.Companion.getClass();
                                gapComposer7.startReusableNode();
                                boolean z16 = gapComposer7.inserting;
                                Function0 function06 = LayoutNode.Constructor;
                                if (z16) {
                                    gapComposer7.createNode(function06);
                                } else {
                                    gapComposer7.useNode();
                                }
                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda010 = ComposeUiNode.Companion.SetMeasurePolicy;
                                Stack.m390setimpl(gapComposer7, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda010);
                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda011 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                Stack.m390setimpl(gapComposer7, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda011);
                                Integer numValueOf3 = Integer.valueOf(iHashCode);
                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda012 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                Stack.m390setimpl(gapComposer7, numValueOf3, updater$$ExternalSyntheticLambda012);
                                Stack.m389reconcileimpl(gapComposer7);
                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda013 = ComposeUiNode.Companion.SetModifier;
                                Stack.m390setimpl(gapComposer7, modifierMaterializeModifier, updater$$ExternalSyntheticLambda013);
                                LyricsTranslationHelper.TranslationStatus translationStatus = (LyricsTranslationHelper.TranslationStatus) mutableStateCollectAsStateWithLifecycle8.getValue();
                                if (translationStatus != null) {
                                    if (translationStatus instanceof LyricsTranslationHelper.TranslationStatus.Translating) {
                                        gapComposer7.startReplaceGroup(1760087355);
                                        updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda012;
                                        updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda010;
                                        updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda011;
                                        updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda013;
                                        function03 = function06;
                                        CardKt.Card(null, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(16.0f), CardKt.m267cardColorsro_MJ88(((MaterialTheme$Values) gapComposer7.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primaryContainer, 0L, gapComposer7, 14), CardKt.m268cardElevationaqJV_2Y(4.0f), null, DialogKt.lambda$1827852123, gapComposer7, 196608, 17);
                                        gapComposer7 = gapComposer7;
                                        gapComposer7.end(false);
                                    } else {
                                        updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda011;
                                        updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda012;
                                        updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda010;
                                        function03 = function06;
                                        if (translationStatus instanceof LyricsTranslationHelper.TranslationStatus.Error) {
                                            gapComposer7.startReplaceGroup(1761565156);
                                            CardColors cardColorsM267cardColorsro_MJ88 = CardKt.m267cardColorsro_MJ88(((MaterialTheme$Values) gapComposer7.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.errorContainer, 0L, gapComposer7, 14);
                                            RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(16.0f);
                                            CardElevation cardElevationM268cardElevationaqJV_2Y = CardKt.m268cardElevationaqJV_2Y(4.0f);
                                            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(1538853458, new OriginalLyricsKt$$ExternalSyntheticLambda21(translationStatus, b2), gapComposer7);
                                            updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda013;
                                            CardKt.Card(null, roundedCornerShapeM185RoundedCornerShape0680j_4, cardColorsM267cardColorsro_MJ88, cardElevationM268cardElevationaqJV_2Y, null, composableLambdaImplRememberComposableLambda, gapComposer7, 196608, 17);
                                            gapComposer7 = gapComposer7;
                                            gapComposer7.end(false);
                                        } else if (translationStatus instanceof LyricsTranslationHelper.TranslationStatus.Success) {
                                            gapComposer7.startReplaceGroup(1763037532);
                                            updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda013;
                                            CardKt.Card(null, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(16.0f), CardKt.m267cardColorsro_MJ88(((MaterialTheme$Values) gapComposer7.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.tertiaryContainer, 0L, gapComposer7, 14), CardKt.m268cardElevationaqJV_2Y(4.0f), null, DialogKt.lambda$1715181715, gapComposer7, 196608, 17);
                                            gapComposer7 = gapComposer7;
                                            gapComposer7.end(false);
                                        } else {
                                            updater$$ExternalSyntheticLambda04 = updater$$ExternalSyntheticLambda013;
                                            updater$$ExternalSyntheticLambda05 = updater$$ExternalSyntheticLambda02;
                                            if (translationStatus instanceof LyricsTranslationHelper.TranslationStatus.Idle) {
                                                gapComposer7.startReplaceGroup(1764481729);
                                                gapComposer7.end(false);
                                                gapComposer7.end(true);
                                                final String str12 = str4;
                                                zAreEqual = Intrinsics.areEqual(str12, "LYRICS_NOT_FOUND");
                                                final MutableState mutableState38 = mutableState31;
                                                final MutableState mutableState39 = mutableState9;
                                                MutableState mutableState40 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$22;
                                                List list7 = list5;
                                                final MutableState mutableState41 = mutableState40;
                                                final boolean z17 = z13;
                                                final CoroutineScope coroutineScope9 = coroutineScope2;
                                                final SnapshotStateList snapshotStateList4 = snapshotStateList2;
                                                Object obj49 = Composer.Companion.Empty;
                                                if (zAreEqual) {
                                                    updater$$ExternalSyntheticLambda07 = updater$$ExternalSyntheticLambda0;
                                                    updater$$ExternalSyntheticLambda08 = updater$$ExternalSyntheticLambda05;
                                                    updater$$ExternalSyntheticLambda09 = updater$$ExternalSyntheticLambda04;
                                                    obj48 = obj49;
                                                    function04 = function03;
                                                    f = CropImageView.DEFAULT_ASPECT_RATIO;
                                                    gapComposer7.startReplaceGroup(1138093790);
                                                    WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                                                    InsetsPaddingValues insetsPaddingValuesAsPaddingValues = OffsetKt.asPaddingValues(new AddedInsets(new LimitInsets(OffsetKt.current(gapComposer7).systemBars, 16), OffsetKt.m129WindowInsetsa9UjIt4$default((boxWithConstraintsScopeImpl.m117getMaxHeightD9Ej5fM() / 3.0f) + CropImageView.DEFAULT_ASPECT_RATIO, (boxWithConstraintsScopeImpl.m117getMaxHeightD9Ej5fM() / 2.0f) + CropImageView.DEFAULT_ASPECT_RATIO, 5)), gapComposer7);
                                                    Dp dp = new Dp(64.0f);
                                                    Modifier modifierM1517fadingEdgemnoPkCQ = AppBarKt.m1517fadingEdgemnoPkCQ(companion, dp, dp);
                                                    Object objRememberedValue58 = gapComposer7.rememberedValue();
                                                    final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState8 = parcelableSnapshotMutableLongState7;
                                                    if (objRememberedValue58 == obj48) {
                                                        objRememberedValue58 = new NestedScrollConnection() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$13$3$1
                                                            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                                                            /* renamed from: onPostFling-RZ2iAVY */
                                                            public final Object mo99onPostFlingRZ2iAVY(long j3, long j4, Continuation continuation3) {
                                                                mutableState38.setValue(Boolean.FALSE);
                                                                if (!((Boolean) mutableState39.getValue()).booleanValue()) {
                                                                    parcelableSnapshotMutableLongState8.setLongValue(System.currentTimeMillis());
                                                                }
                                                                return super.mo99onPostFlingRZ2iAVY(j3, j4, continuation3);
                                                            }

                                                            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                                                            /* renamed from: onPostScroll-DzOQY0M */
                                                            public final long mo100onPostScrollDzOQY0M(int i14, long j3, long j4) {
                                                                if (i14 == 1) {
                                                                    mutableState38.setValue(Boolean.FALSE);
                                                                }
                                                                if (((Boolean) mutableState39.getValue()).booleanValue()) {
                                                                    return 0L;
                                                                }
                                                                parcelableSnapshotMutableLongState8.setLongValue(System.currentTimeMillis());
                                                                return 0L;
                                                            }
                                                        };
                                                        gapComposer7.updateRememberedValue(objRememberedValue58);
                                                    }
                                                    Modifier modifierNestedScroll = NestedScrollModifierKt.nestedScroll(modifierM1517fadingEdgemnoPkCQ, (OriginalLyricsKt$OriginalLyrics$13$3$1) objRememberedValue58, null);
                                                    boolean zChanged13 = gapComposer7.changed(mutableState38) | gapComposer7.changed(mutableState39);
                                                    final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState7 = parcelableSnapshotMutableIntState6;
                                                    boolean zChanged14 = zChanged13 | gapComposer7.changed(parcelableSnapshotMutableIntState7);
                                                    mutableState33 = mutableState38;
                                                    final boolean z18 = z14;
                                                    boolean zChanged15 = zChanged14 | gapComposer7.changed(z18);
                                                    final MutableState mutableState42 = mutableState;
                                                    boolean zChanged16 = zChanged15 | gapComposer7.changed(mutableState42) | gapComposer7.changed(str12) | gapComposer7.changed(mutableState41);
                                                    mutableState41 = mutableState41;
                                                    final State state = mutableState32;
                                                    boolean zChanged17 = zChanged16 | gapComposer7.changed(state) | gapComposer7.changedInstance(list7) | gapComposer7.changed(z17);
                                                    z17 = z17;
                                                    final MutableState mutableState43 = dataStoreKt$rememberPreference$1$1RememberPreference;
                                                    boolean zChanged18 = zChanged17 | gapComposer7.changed(mutableState43);
                                                    final boolean z19 = z11;
                                                    boolean zChanged19 = zChanged18 | gapComposer7.changed(z19);
                                                    final PlayerConnection playerConnection6 = playerConnection5;
                                                    boolean zChangedInstance6 = zChanged19 | gapComposer7.changedInstance(playerConnection6) | gapComposer7.changedInstance(coroutineScope9);
                                                    coroutineScope9 = coroutineScope9;
                                                    final LazyListState lazyListState9 = lazyListState8;
                                                    boolean zChanged20 = zChangedInstance6 | gapComposer7.changed(lazyListState9) | gapComposer7.changed(parcelableSnapshotMutableLongState8);
                                                    list6 = list7;
                                                    mutableState34 = mutableState39;
                                                    final long j3 = j;
                                                    boolean zChanged21 = zChanged20 | gapComposer7.changed(j3);
                                                    final MutableState mutableState44 = dataStoreKt$rememberPreference$1$1RememberPreference4;
                                                    boolean zChanged22 = zChanged21 | gapComposer7.changed(mutableState44);
                                                    final MutableState mutableState45 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$42;
                                                    boolean zChanged23 = zChanged22 | gapComposer7.changed(mutableState45);
                                                    final MutableState mutableState46 = dataStoreKt$rememberPreference$1$1RememberPreference7;
                                                    boolean zChanged24 = zChanged23 | gapComposer7.changed(mutableState46);
                                                    final MutableState mutableState47 = dataStoreKt$rememberPreference$1$1RememberPreference8;
                                                    boolean zChanged25 = zChanged24 | gapComposer7.changed(mutableState47);
                                                    final MutableState mutableState48 = dataStoreKt$rememberPreference$1$1RememberPreference6;
                                                    boolean zChanged26 = zChanged25 | gapComposer7.changed(mutableState48);
                                                    final ArrayList arrayList11 = arrayList10;
                                                    boolean zChangedInstance7 = zChanged26 | gapComposer7.changedInstance(arrayList11);
                                                    Object objRememberedValue59 = gapComposer7.rememberedValue();
                                                    if (zChangedInstance7 || objRememberedValue59 == obj48) {
                                                        final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState8 = parcelableSnapshotMutableIntState5;
                                                        final MutableState mutableState49 = mutableState30;
                                                        final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState9 = parcelableSnapshotMutableLongState5;
                                                        final MutableState mutableState50 = mutableState29;
                                                        objRememberedValue59 = new Function1() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda22
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj50) {
                                                                SongEntity songEntity;
                                                                LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj50;
                                                                lazyListIntervalContent.getClass();
                                                                boolean zBooleanValue3 = ((Boolean) mutableState33.getValue()).booleanValue();
                                                                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState9 = parcelableSnapshotMutableIntState8;
                                                                final MutableState mutableState51 = mutableState34;
                                                                final int intValue = !zBooleanValue3 ? parcelableSnapshotMutableIntState9.getIntValue() : (((Boolean) mutableState49.getValue()).booleanValue() || ((Boolean) mutableState51.getValue()).booleanValue()) ? parcelableSnapshotMutableIntState7.getIntValue() : parcelableSnapshotMutableIntState9.getIntValue();
                                                                byte b3 = 3;
                                                                final boolean z20 = z18;
                                                                if (z20) {
                                                                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 687599479, new QueueKt$$ExternalSyntheticLambda21(mutableState42, b3)), 3);
                                                                }
                                                                String str13 = str12;
                                                                final MutableState mutableState52 = mutableState41;
                                                                if (str13 == null) {
                                                                    LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -254293408, new QueueKt$$ExternalSyntheticLambda21(mutableState52, (byte) 4)), 3);
                                                                } else {
                                                                    final State state2 = state;
                                                                    Song song = (Song) state2.getValue();
                                                                    final long longValue = parcelableSnapshotMutableLongState9.getLongValue() + ((song == null || (songEntity = song.song) == null) ? 0L : songEntity.lyricsOffset);
                                                                    MainActivity$$ExternalSyntheticLambda30 mainActivity$$ExternalSyntheticLambda30 = new MainActivity$$ExternalSyntheticLambda30((byte) 24);
                                                                    final List list8 = list6;
                                                                    int size3 = list8.size();
                                                                    Latch$await$2$2 latch$await$2$2 = new Latch$await$2$2(mainActivity$$ExternalSyntheticLambda30, list8, (byte) 8);
                                                                    SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3 songMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3 = new SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3(list8, (byte) 3);
                                                                    final SnapshotStateList snapshotStateList5 = snapshotStateList4;
                                                                    final boolean z21 = z17;
                                                                    final MutableState mutableState53 = mutableState43;
                                                                    final boolean z22 = z19;
                                                                    final PlayerConnection playerConnection7 = playerConnection6;
                                                                    final CoroutineScope coroutineScope10 = coroutineScope9;
                                                                    final LazyListState lazyListState10 = lazyListState9;
                                                                    final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState10 = parcelableSnapshotMutableLongState8;
                                                                    final MutableState mutableState54 = mutableState50;
                                                                    final long j4 = j3;
                                                                    final ArrayList arrayList12 = arrayList11;
                                                                    final MutableState mutableState55 = mutableState44;
                                                                    final MutableState mutableState56 = mutableState45;
                                                                    final MutableState mutableState57 = mutableState46;
                                                                    final MutableState mutableState58 = mutableState47;
                                                                    final MutableState mutableState59 = mutableState48;
                                                                    lazyListIntervalContent.items(size3, latch$await$2$2, songMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3, new ComposableLambdaImpl(true, 2039820996, new Function4() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$lambda$109$3$0$$inlined$itemsIndexed$default$3
                                                                        /* JADX WARN: Removed duplicated region for block: B:147:0x0352  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:148:0x0358  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:157:0x0383  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:161:0x038f  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:167:0x03a8  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:168:0x03aa  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:171:0x03b9 A[ADDED_TO_REGION] */
                                                                        /* JADX WARN: Removed duplicated region for block: B:173:0x03bd  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:176:0x03cb A[ADDED_TO_REGION] */
                                                                        /* JADX WARN: Removed duplicated region for block: B:180:0x03db A[ADDED_TO_REGION] */
                                                                        /* JADX WARN: Removed duplicated region for block: B:182:0x03df A[ADDED_TO_REGION] */
                                                                        /* JADX WARN: Removed duplicated region for block: B:188:0x0412  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:248:0x054b  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:307:0x064b  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:315:0x069f  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:375:0x07a7  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:383:0x0800  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:385:0x0808  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:423:0x095b  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:433:0x09ae  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:434:0x09b4  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:440:0x09f7  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:448:0x0a5f  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:491:0x0bbf  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:500:0x0c07  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:502:0x0c0b  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:503:0x0c0e  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:509:0x0c51  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:583:0x0dc5  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:636:0x107c  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:656:0x1112  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:659:0x1129  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:660:0x1135  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:705:0x064e A[SYNTHETIC] */
                                                                        /* JADX WARN: Removed duplicated region for block: B:709:0x07aa A[SYNTHETIC] */
                                                                        /* JADX WARN: Removed duplicated region for block: B:713:0x09fa A[SYNTHETIC] */
                                                                        /* JADX WARN: Removed duplicated region for block: B:717:0x0c54 A[SYNTHETIC] */
                                                                        /* JADX WARN: Removed duplicated region for block: B:721:0x0dc8 A[SYNTHETIC] */
                                                                        /*
                                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                                        */
                                                                        public final void invoke(LazyItemScopeImpl lazyItemScopeImpl, final int i14, Composer composer3, int i15) {
                                                                            Object obj51;
                                                                            final boolean z23;
                                                                            Modifier modifier3;
                                                                            Modifier.Companion companion2;
                                                                            Float f2;
                                                                            final LyricsEntry lyricsEntry4;
                                                                            GapComposer gapComposer8;
                                                                            Function0 function07;
                                                                            Float f3;
                                                                            boolean z24;
                                                                            State state3;
                                                                            Float f4;
                                                                            NeverEqualPolicy neverEqualPolicy4;
                                                                            GapComposer gapComposer9;
                                                                            long jColor;
                                                                            MutableState mutableState60;
                                                                            boolean z25;
                                                                            int i16;
                                                                            BiasAlignment.Horizontal horizontal;
                                                                            int i17;
                                                                            NeverEqualPolicy neverEqualPolicy5;
                                                                            boolean z26;
                                                                            long jColor2;
                                                                            long j5;
                                                                            String strOriginalLyrics$lambda$109$3$0$3$5$0;
                                                                            MutableState mutableState61;
                                                                            boolean z27;
                                                                            float f5;
                                                                            Modifier.Companion companion3;
                                                                            float f6;
                                                                            AnnotatedString.Builder builder;
                                                                            int iPushStyle;
                                                                            GapComposer gapComposer10;
                                                                            boolean z28;
                                                                            float fCoerceIn;
                                                                            float f7;
                                                                            Shadow shadow;
                                                                            boolean z29;
                                                                            MutableState mutableState62;
                                                                            boolean z30;
                                                                            Iterator it2;
                                                                            GapComposer gapComposer11;
                                                                            long j6;
                                                                            boolean z31;
                                                                            Iterator it3;
                                                                            Float f8;
                                                                            Float f9;
                                                                            float f10;
                                                                            Shadow shadow2;
                                                                            float f11;
                                                                            Shadow shadow3;
                                                                            Song songOriginalLyrics$lambda$21;
                                                                            Modifier.Companion companion4;
                                                                            String strOriginalLyrics$lambda$109$3$0$3$5$14;
                                                                            int i18;
                                                                            GapComposer gapComposer12;
                                                                            int i19;
                                                                            float f12;
                                                                            float f13;
                                                                            final int i20 = i14;
                                                                            BiasAlignment.Horizontal horizontal2 = Alignment.Companion.CenterHorizontally;
                                                                            Float fValueOf = Float.valueOf(1.0f);
                                                                            Float fValueOf2 = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                            int i21 = (i15 & 6) == 0 ? i15 | (((GapComposer) composer3).changed(lazyItemScopeImpl) ? 4 : 2) : i15;
                                                                            if ((i15 & 48) == 0) {
                                                                                i21 |= ((GapComposer) composer3).changed(i20) ? 32 : 16;
                                                                            }
                                                                            int i22 = i21;
                                                                            GapComposer gapComposer13 = (GapComposer) composer3;
                                                                            if (!gapComposer13.shouldExecute(i22 & 1, (i22 & 147) != 146)) {
                                                                                gapComposer13.skipToGroupEnd();
                                                                                return;
                                                                            }
                                                                            LyricsEntry lyricsEntry5 = (LyricsEntry) list8.get(i20);
                                                                            gapComposer13.startReplaceGroup(-1122306257);
                                                                            boolean zContains = snapshotStateList5.contains(Integer.valueOf(i20));
                                                                            Modifier.Companion companion5 = Modifier.Companion.$$INSTANCE;
                                                                            Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth(companion5, 1.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                                                            final MutableState mutableState63 = mutableState51;
                                                                            int i23 = (i22 & 112) ^ 48;
                                                                            boolean zChanged27 = gapComposer13.changed(mutableState63) | ((i23 > 32 && gapComposer13.changed(i20)) || (i22 & 48) == 32) | gapComposer13.changed(zContains);
                                                                            Object objRememberedValue60 = gapComposer13.rememberedValue();
                                                                            NeverEqualPolicy neverEqualPolicy6 = Composer.Companion.Empty;
                                                                            if (zChanged27 || objRememberedValue60 == neverEqualPolicy6) {
                                                                                z23 = zContains;
                                                                                final SnapshotStateList snapshotStateList6 = snapshotStateList5;
                                                                                final MutableState mutableState64 = mutableState54;
                                                                                modifier3 = modifierClip;
                                                                                companion2 = companion5;
                                                                                f2 = fValueOf;
                                                                                lyricsEntry4 = lyricsEntry5;
                                                                                gapComposer8 = gapComposer13;
                                                                                obj51 = new Function0() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$13$4$1$4$itemModifier$1$1
                                                                                    @Override // kotlin.jvm.functions.Function0
                                                                                    public final Object invoke() {
                                                                                        int i24 = OriginalLyricsKt.$r8$clinit;
                                                                                        MutableState mutableState65 = mutableState63;
                                                                                        boolean zBooleanValue4 = ((Boolean) mutableState65.getValue()).booleanValue();
                                                                                        int i25 = i20;
                                                                                        SnapshotStateList snapshotStateList7 = snapshotStateList6;
                                                                                        if (zBooleanValue4) {
                                                                                            boolean z32 = z23;
                                                                                            if (!z32 && snapshotStateList7.size() < 5) {
                                                                                                snapshotStateList7.add(Integer.valueOf(i25));
                                                                                            } else if (!z32) {
                                                                                                mutableState64.setValue(Boolean.TRUE);
                                                                                            }
                                                                                        } else {
                                                                                            mutableState65.setValue(Boolean.TRUE);
                                                                                            snapshotStateList7.add(Integer.valueOf(i25));
                                                                                        }
                                                                                        return Unit.INSTANCE;
                                                                                    }
                                                                                };
                                                                                gapComposer8.updateRememberedValue(obj51);
                                                                            } else {
                                                                                lyricsEntry4 = lyricsEntry5;
                                                                                obj51 = objRememberedValue60;
                                                                                f2 = fValueOf;
                                                                                gapComposer8 = gapComposer13;
                                                                                modifier3 = modifierClip;
                                                                                companion2 = companion5;
                                                                                z23 = zContains;
                                                                            }
                                                                            Function0 function08 = (Function0) obj51;
                                                                            boolean zChanged28 = gapComposer8.changed(mutableState63) | gapComposer8.changed(z23) | ((i23 > 32 && gapComposer8.changed(i20)) || (i22 & 48) == 32);
                                                                            boolean z32 = z21;
                                                                            boolean zChanged29 = zChanged28 | gapComposer8.changed(z32) | gapComposer8.changed(mutableState53) | gapComposer8.changed(z22);
                                                                            State state4 = state2;
                                                                            boolean zChanged30 = zChanged29 | gapComposer8.changed(state4) | gapComposer8.changedInstance(playerConnection7) | gapComposer8.changedInstance(lyricsEntry4) | gapComposer8.changedInstance(coroutineScope10);
                                                                            final List list9 = list8;
                                                                            boolean zChangedInstance8 = zChanged30 | gapComposer8.changedInstance(list9) | gapComposer8.changed(z20) | gapComposer8.changed(lazyListState10) | gapComposer8.changed(parcelableSnapshotMutableLongState10);
                                                                            Object objRememberedValue61 = gapComposer8.rememberedValue();
                                                                            if (zChangedInstance8 || objRememberedValue61 == neverEqualPolicy6) {
                                                                                final boolean z33 = z20;
                                                                                final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState11 = parcelableSnapshotMutableLongState10;
                                                                                final SnapshotStateList snapshotStateList7 = snapshotStateList5;
                                                                                final boolean z34 = z21;
                                                                                final boolean z35 = z22;
                                                                                final PlayerConnection playerConnection8 = playerConnection7;
                                                                                GapComposer gapComposer14 = gapComposer8;
                                                                                final CoroutineScope coroutineScope11 = coroutineScope10;
                                                                                Float f14 = f2;
                                                                                final MutableState mutableState65 = mutableState54;
                                                                                final MutableState mutableState66 = mutableState53;
                                                                                final State state5 = state2;
                                                                                final LazyListState lazyListState11 = lazyListState10;
                                                                                function07 = function08;
                                                                                final boolean z36 = z23;
                                                                                f3 = fValueOf2;
                                                                                z24 = z32;
                                                                                state3 = state4;
                                                                                f4 = f14;
                                                                                neverEqualPolicy4 = neverEqualPolicy6;
                                                                                gapComposer9 = gapComposer14;
                                                                                Function0 function09 = new Function0() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$13$4$1$4$itemModifier$2$1

                                                                                    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
                                                                                    /* renamed from: com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$13$4$1$4$itemModifier$2$1$1, reason: invalid class name */
                                                                                    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                                                                        public final /* synthetic */ int $index;
                                                                                        public final /* synthetic */ boolean $isLyricsProviderShown;
                                                                                        public final /* synthetic */ LazyListState $lazyListState;
                                                                                        public final /* synthetic */ List $lines;
                                                                                        public int I$0;
                                                                                        public byte label;

                                                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                                        public AnonymousClass1(int i, LazyListState lazyListState, List list, boolean z, Continuation continuation) {
                                                                                            super(2, continuation);
                                                                                            this.$index = i;
                                                                                            this.$lazyListState = lazyListState;
                                                                                            this.$lines = list;
                                                                                            this.$isLyricsProviderShown = z;
                                                                                        }

                                                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                                        public final Continuation create(Object obj, Continuation continuation) {
                                                                                            return new AnonymousClass1(this.$index, this.$lazyListState, this.$lines, this.$isLyricsProviderShown, continuation);
                                                                                        }

                                                                                        @Override // kotlin.jvm.functions.Function2
                                                                                        public final Object invoke(Object obj, Object obj2) {
                                                                                            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                                                                                        }

                                                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                                        public final Object invokeSuspend(Object obj) {
                                                                                            int iIntValue;
                                                                                            Object next;
                                                                                            byte b = this.label;
                                                                                            Unit unit = Unit.INSTANCE;
                                                                                            LazyListState lazyListState = this.$lazyListState;
                                                                                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                                                                            if (b == 0) {
                                                                                                ResultKt.throwOnFailure(obj);
                                                                                                Integer numOriginalLyrics$resolveListScrollIndex = OriginalLyricsKt.OriginalLyrics$resolveListScrollIndex(this.$lines, this.$isLyricsProviderShown, lazyListState, this.$index);
                                                                                                if (numOriginalLyrics$resolveListScrollIndex != null) {
                                                                                                    iIntValue = numOriginalLyrics$resolveListScrollIndex.intValue();
                                                                                                    this.I$0 = iIntValue;
                                                                                                    this.label = (byte) 1;
                                                                                                    if (LazyListState.scrollToItem$default(lazyListState, iIntValue, this) != coroutineSingletons) {
                                                                                                    }
                                                                                                    return coroutineSingletons;
                                                                                                }
                                                                                                return unit;
                                                                                            }
                                                                                            if (b != 1) {
                                                                                                if (b == 2) {
                                                                                                    ResultKt.throwOnFailure(obj);
                                                                                                    return unit;
                                                                                                }
                                                                                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                                                                                return null;
                                                                                            }
                                                                                            iIntValue = this.I$0;
                                                                                            ResultKt.throwOnFailure(obj);
                                                                                            Iterator it = lazyListState.getLayoutInfo().visibleItemsInfo.iterator();
                                                                                            while (true) {
                                                                                                if (!it.hasNext()) {
                                                                                                    next = null;
                                                                                                    break;
                                                                                                }
                                                                                                next = it.next();
                                                                                                if (((LazyListMeasuredItem) next).index == iIntValue) {
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                            LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) next;
                                                                                            if (lazyListMeasuredItem != null) {
                                                                                                int i = ((lazyListMeasuredItem.size / 2) + lazyListMeasuredItem.offset) - (((lazyListState.getLayoutInfo().viewportEndOffset - lazyListState.getLayoutInfo().viewportStartOffset) / 2) + lazyListState.getLayoutInfo().viewportStartOffset);
                                                                                                if (Math.abs(i) > 10) {
                                                                                                    float f = i;
                                                                                                    TweenSpec tweenSpecTween$default = ArcSplineKt.tween$default(1500, 0, null, 6);
                                                                                                    this.I$0 = iIntValue;
                                                                                                    this.label = (byte) 2;
                                                                                                    if (ScrollableKt.animateScrollBy(lazyListState, f, tweenSpecTween$default, this) == coroutineSingletons) {
                                                                                                        return coroutineSingletons;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            return unit;
                                                                                        }
                                                                                    }

                                                                                    @Override // kotlin.jvm.functions.Function0
                                                                                    public final Object invoke() {
                                                                                        SongEntity songEntity2;
                                                                                        int i24 = OriginalLyricsKt.$r8$clinit;
                                                                                        MutableState mutableState67 = mutableState63;
                                                                                        if (((Boolean) mutableState67.getValue()).booleanValue()) {
                                                                                            boolean z37 = z36;
                                                                                            int i25 = i14;
                                                                                            SnapshotStateList snapshotStateList8 = snapshotStateList7;
                                                                                            if (z37) {
                                                                                                snapshotStateList8.remove(Integer.valueOf(i25));
                                                                                                if (snapshotStateList8.isEmpty()) {
                                                                                                    mutableState67.setValue(Boolean.FALSE);
                                                                                                }
                                                                                            } else if (snapshotStateList8.size() < 5) {
                                                                                                snapshotStateList8.add(Integer.valueOf(i25));
                                                                                            } else {
                                                                                                mutableState65.setValue(Boolean.TRUE);
                                                                                            }
                                                                                        } else if (z34 && ((Boolean) mutableState66.getValue()).booleanValue() && !z35) {
                                                                                            Song song2 = (Song) state5.getValue();
                                                                                            long j7 = lyricsEntry4.time - ((song2 == null || (songEntity2 = song2.song) == null) ? 0 : songEntity2.lyricsOffset);
                                                                                            if (j7 < 0) {
                                                                                                j7 = 0;
                                                                                            }
                                                                                            playerConnection8.seekTo(j7);
                                                                                            AwaitKt.launch$default(coroutineScope11, null, null, new AnonymousClass1(i14, lazyListState11, list9, z33, null), 3);
                                                                                            parcelableSnapshotMutableLongState11.setLongValue(0L);
                                                                                        }
                                                                                        return Unit.INSTANCE;
                                                                                    }
                                                                                };
                                                                                i20 = i14;
                                                                                mutableState63 = mutableState63;
                                                                                z23 = z36;
                                                                                gapComposer9.updateRememberedValue(function09);
                                                                                objRememberedValue61 = function09;
                                                                            } else {
                                                                                function07 = function08;
                                                                                z24 = z32;
                                                                                state3 = state4;
                                                                                gapComposer9 = gapComposer8;
                                                                                f3 = fValueOf2;
                                                                                f4 = f2;
                                                                                neverEqualPolicy4 = neverEqualPolicy6;
                                                                            }
                                                                            Modifier modifierM48combinedClickablehoGz1lA$default = ImageKt.m48combinedClickablehoGz1lA$default(modifier3, true, function07, (Function0) objRememberedValue61, 238);
                                                                            if (z23 && OriginalLyricsKt.OriginalLyrics$lambda$85(mutableState63)) {
                                                                                gapComposer9.startReplaceGroup(-1118754650);
                                                                                long j7 = ((MaterialTheme$Values) gapComposer9.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                                                                jColor = ColorKt.Color(Color.m485getRedimpl(j7), Color.m484getGreenimpl(j7), Color.m482getBlueimpl(j7), 0.3f, Color.m483getColorSpaceimpl(j7));
                                                                                gapComposer9.endReplaceGroup();
                                                                            } else {
                                                                                gapComposer9.startReplaceGroup(-1118535232);
                                                                                gapComposer9.endReplaceGroup();
                                                                                jColor = 0;
                                                                            }
                                                                            Modifier modifierM136paddingVpY3zN4 = OffsetKt.m136paddingVpY3zN4(ImageKt.m39backgroundbw27NRU(modifierM48combinedClickablehoGz1lA$default, jColor, ColorKt.RectangleShape), 24.0f, 8.0f);
                                                                            int i24 = intValue;
                                                                            long j8 = (i24 < 0 || i24 >= list9.size()) ? -1L : ((LyricsEntry) list9.get(i24)).time;
                                                                            long j9 = lyricsEntry4.time;
                                                                            boolean z37 = lyricsEntry4.isBackground;
                                                                            String str14 = lyricsEntry4.agent;
                                                                            List list10 = lyricsEntry4.words;
                                                                            boolean z38 = j9 == j8;
                                                                            boolean z39 = i20 == i24;
                                                                            boolean z40 = z38 && i24 >= 0;
                                                                            float f15 = 0.5f;
                                                                            GapComposer gapComposer15 = gapComposer9;
                                                                            final AnimateAsState animateAsStateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState((!z24 || (OriginalLyricsKt.OriginalLyrics$lambda$85(mutableState63) && z23) || z39 || z40) ? 1.0f : 0.5f, ArcSplineKt.tween$default(400, 0, null, 6), null, gapComposer15, 48, 28);
                                                                            final AnimateAsState animateAsStateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState((z39 || z40) ? 1.05f : 1.0f, ArcSplineKt.tween$default(400, 0, null, 6), null, gapComposer15, 48, 28);
                                                                            GapComposer gapComposer16 = gapComposer15;
                                                                            MutableState mutableState67 = mutableState52;
                                                                            if (z37) {
                                                                                mutableState60 = mutableState67;
                                                                                z25 = z37;
                                                                                horizontal = horizontal2;
                                                                                i16 = 2;
                                                                            } else {
                                                                                if (Intrinsics.areEqual(str14, "v1")) {
                                                                                    horizontal2 = Alignment.Companion.Start;
                                                                                } else if (Intrinsics.areEqual(str14, "v2")) {
                                                                                    horizontal2 = Alignment.Companion.End;
                                                                                } else if (!Intrinsics.areEqual(str14, "v1000")) {
                                                                                    mutableState60 = mutableState67;
                                                                                    int iOrdinal = ((LyricsPosition) mutableState67.getValue()).ordinal();
                                                                                    if (iOrdinal != 0) {
                                                                                        z25 = z37;
                                                                                        if (iOrdinal != 1) {
                                                                                            i16 = 2;
                                                                                            if (iOrdinal != 2) {
                                                                                                PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                                                                return;
                                                                                            }
                                                                                            horizontal2 = Alignment.Companion.End;
                                                                                        } else {
                                                                                            i16 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        z25 = z37;
                                                                                        i16 = 2;
                                                                                        horizontal2 = Alignment.Companion.Start;
                                                                                    }
                                                                                    horizontal = horizontal2;
                                                                                }
                                                                                mutableState60 = mutableState67;
                                                                                z25 = z37;
                                                                                horizontal = horizontal2;
                                                                                i16 = 2;
                                                                            }
                                                                            if (z25) {
                                                                                i17 = 3;
                                                                            } else if (Intrinsics.areEqual(str14, "v1")) {
                                                                                i17 = 1;
                                                                            } else {
                                                                                if (!Intrinsics.areEqual(str14, "v2")) {
                                                                                    if (!Intrinsics.areEqual(str14, "v1000")) {
                                                                                        int iOrdinal2 = ((LyricsPosition) mutableState60.getValue()).ordinal();
                                                                                        if (iOrdinal2 != 0) {
                                                                                            if (iOrdinal2 != 1) {
                                                                                                if (iOrdinal2 != i16) {
                                                                                                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                                                                    return;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        i17 = 1;
                                                                                    }
                                                                                    i17 = 3;
                                                                                }
                                                                                i17 = i16;
                                                                            }
                                                                            final float f16 = z25 ? 0.85f : 1.0f;
                                                                            boolean zChangedInstance9 = gapComposer16.changedInstance(lyricsEntry4) | gapComposer16.changed(animateAsStateAnimateFloatAsState) | gapComposer16.changed(animateAsStateAnimateFloatAsState2) | gapComposer16.changed(f16);
                                                                            Object objRememberedValue62 = gapComposer16.rememberedValue();
                                                                            if (!zChangedInstance9) {
                                                                                neverEqualPolicy5 = neverEqualPolicy4;
                                                                                if (objRememberedValue62 == neverEqualPolicy5) {
                                                                                }
                                                                                Modifier modifierGraphicsLayer = ColorKt.graphicsLayer(modifierM136paddingVpY3zN4, (Function1) objRememberedValue62);
                                                                                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, horizontal, gapComposer16, 0);
                                                                                int iHashCode2 = Long.hashCode(Stack.getCurrentCompositeKeyHashCode(gapComposer16));
                                                                                CompositionLocalMap currentCompositionLocalMap = gapComposer16.getCurrentCompositionLocalMap();
                                                                                Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer16, modifierGraphicsLayer);
                                                                                ComposeUiNode.Companion.getClass();
                                                                                gapComposer16.startReusableNode();
                                                                                if (gapComposer16.getInserting()) {
                                                                                    gapComposer16.useNode();
                                                                                } else {
                                                                                    gapComposer16.createNode(LayoutNode.Constructor);
                                                                                }
                                                                                Stack.m390setimpl(gapComposer16, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                                Stack.m390setimpl(gapComposer16, currentCompositionLocalMap, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                                Stack.m390setimpl(gapComposer16, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.SetCompositeKeyHash);
                                                                                Stack.m389reconcileimpl(gapComposer16);
                                                                                Stack.m390setimpl(gapComposer16, modifierMaterializeModifier2, ComposeUiNode.Companion.SetModifier);
                                                                                z26 = (!z39 || z40) && z24;
                                                                                long j10 = j4;
                                                                                if (z26) {
                                                                                    jColor2 = ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), z25 ? 0.5f : 0.7f, Color.m483getColorSpaceimpl(j10));
                                                                                } else {
                                                                                    if (!z25) {
                                                                                        j5 = j10;
                                                                                        strOriginalLyrics$lambda$109$3$0$3$5$0 = OriginalLyricsKt.OriginalLyrics$lambda$109$3$0$3$5$0(FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry4.romanizedTextFlow, gapComposer16));
                                                                                        boolean z41 = strOriginalLyrics$lambda$109$3$0$3$5$0 != null;
                                                                                        mutableState61 = mutableState55;
                                                                                        String str15 = (((Boolean) mutableState61.getValue()).booleanValue() && z41) ? strOriginalLyrics$lambda$109$3$0$3$5$0 : lyricsEntry4.text;
                                                                                        if (((Boolean) mutableState61.getValue()).booleanValue() && z41) {
                                                                                            strOriginalLyrics$lambda$109$3$0$3$5$0 = lyricsEntry4.text;
                                                                                        }
                                                                                        z27 = ((((Boolean) mutableState61.getValue()).booleanValue() && z41) || list10 == null || !(list10.isEmpty() ^ true)) ? false : true;
                                                                                        float f17 = 0.85f;
                                                                                        MutableState mutableState68 = mutableState56;
                                                                                        float f18 = 0.35f;
                                                                                        MutableState mutableState69 = mutableState58;
                                                                                        int i25 = i17;
                                                                                        MutableState mutableState70 = mutableState57;
                                                                                        String str16 = strOriginalLyrics$lambda$109$3$0$3$5$0;
                                                                                        long j11 = longValue;
                                                                                        if (z27 && OriginalLyricsKt.OriginalLyrics$lambda$7(mutableState68) == LyricsAnimationStyle.NONE) {
                                                                                            gapComposer16.startReplaceGroup(847218348);
                                                                                            builder = new AnnotatedString.Builder();
                                                                                            if (list10 != null) {
                                                                                                int i26 = 0;
                                                                                                for (Object obj52 : list10) {
                                                                                                    int i27 = i26 + 1;
                                                                                                    if (i26 < 0) {
                                                                                                        CollectionsKt__IterablesKt.throwIndexOverflow();
                                                                                                        throw null;
                                                                                                    }
                                                                                                    WordTimestamp wordTimestamp = (WordTimestamp) obj52;
                                                                                                    long j12 = (long) (wordTimestamp.startTime * 1000.0d);
                                                                                                    long j13 = (long) (wordTimestamp.endTime * 1000.0d);
                                                                                                    long j14 = j13 - j12;
                                                                                                    boolean z42 = z26 && j11 >= j12 && j11 <= j13;
                                                                                                    boolean z43 = z26 && j11 > j13;
                                                                                                    if (!z26) {
                                                                                                        f12 = 1.0f;
                                                                                                        f13 = CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                                    } else if (z43) {
                                                                                                        f12 = 1.0f;
                                                                                                        f13 = 1.0f;
                                                                                                    } else if (!z42 || j14 <= 0) {
                                                                                                        f12 = 1.0f;
                                                                                                        f13 = 0.0f;
                                                                                                    } else {
                                                                                                        float f19 = (j11 - j12) / j14;
                                                                                                        f12 = 1.0f;
                                                                                                        float fCoerceIn2 = UuidKt.coerceIn(f19, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                                                                        f13 = (3.0f - (fCoerceIn2 * 2.0f)) * fCoerceIn2 * fCoerceIn2;
                                                                                                    }
                                                                                                    long jColor3 = ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), !z26 ? 0.7f : z43 ? f12 : z42 ? (f13 * 0.5f) + 0.5f : 0.35f, Color.m483getColorSpaceimpl(j10));
                                                                                                    FontWeight fontWeight = (z26 && !z43) ? z42 ? FontWeight.ExtraBold : FontWeight.Medium : FontWeight.Bold;
                                                                                                    iPushStyle = builder.pushStyle(new SpanStyle(jColor3, 0L, fontWeight, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65530));
                                                                                                    try {
                                                                                                        builder.append(wordTimestamp.text);
                                                                                                        builder.pop(iPushStyle);
                                                                                                        if (i26 < list10.size() - 1) {
                                                                                                            builder.append(ServerSentEventKt.SPACE);
                                                                                                        }
                                                                                                        i26 = i27;
                                                                                                    } finally {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            TextKt.m353TextZ58ophY(builder.toAnnotatedString(), null, 0L, IntMath.getSp(((Number) mutableState70.getValue()).floatValue()), null, 0L, TextAlign.m773boximpl(i25), IntMath.getSp(((Number) mutableState69.getValue()).floatValue() * ((Number) mutableState70.getValue()).floatValue()), 0, false, 0, 0, null, null, null, gapComposer16, 0, 0, 521198);
                                                                                            gapComposer16.endReplaceGroup();
                                                                                        } else {
                                                                                            float f20 = 0.2f;
                                                                                            Shadow shadow4 = Shadow.None;
                                                                                            float f21 = 0.4f;
                                                                                            if (!z27 && OriginalLyricsKt.OriginalLyrics$lambda$7(mutableState68) == LyricsAnimationStyle.FADE) {
                                                                                                gapComposer16.startReplaceGroup(851204979);
                                                                                                builder = new AnnotatedString.Builder();
                                                                                                if (list10 != null) {
                                                                                                    int i28 = 0;
                                                                                                    for (Object obj53 : list10) {
                                                                                                        int i29 = i28 + 1;
                                                                                                        if (i28 < 0) {
                                                                                                            CollectionsKt__IterablesKt.throwIndexOverflow();
                                                                                                            throw null;
                                                                                                        }
                                                                                                        WordTimestamp wordTimestamp2 = (WordTimestamp) obj53;
                                                                                                        long j15 = (long) (wordTimestamp2.startTime * 1000.0d);
                                                                                                        long j16 = (long) (wordTimestamp2.endTime * 1000.0d);
                                                                                                        long j17 = j16 - j15;
                                                                                                        boolean z44 = z26 && j11 >= j15 && j11 <= j16;
                                                                                                        boolean z45 = z26 && j11 > j16;
                                                                                                        if (!z44 || j17 <= 0) {
                                                                                                            f11 = z45 ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                                        } else {
                                                                                                            float fCoerceIn3 = UuidKt.coerceIn((j11 - j15) / j17, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                                                                            f11 = fCoerceIn3 * fCoerceIn3 * (3.0f - (fCoerceIn3 * 2.0f));
                                                                                                        }
                                                                                                        long jColor4 = ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), !z26 ? 0.55f : z45 ? 1.0f : z44 ? (f11 * 0.6f) + 0.4f : 0.4f, Color.m483getColorSpaceimpl(j10));
                                                                                                        FontWeight fontWeight2 = (z26 && !z45) ? z44 ? FontWeight.ExtraBold : FontWeight.Medium : FontWeight.Bold;
                                                                                                        FontWeight fontWeight3 = fontWeight2;
                                                                                                        try {
                                                                                                            if (z44 && f11 > 0.2f) {
                                                                                                                ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), f11 * 0.35f, Color.m483getColorSpaceimpl(j10));
                                                                                                                int i30 = OriginalLyricsKt.$r8$clinit;
                                                                                                            } else if (z45) {
                                                                                                                ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.15f, Color.m483getColorSpaceimpl(j10));
                                                                                                                int i31 = OriginalLyricsKt.$r8$clinit;
                                                                                                            } else {
                                                                                                                shadow3 = null;
                                                                                                                iPushStyle = builder.pushStyle(new SpanStyle(jColor4, 0L, fontWeight3, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow3, 57338));
                                                                                                                builder.append(wordTimestamp2.text);
                                                                                                                builder.pop(iPushStyle);
                                                                                                                if (i28 >= list10.size() - 1) {
                                                                                                                    builder.append(ServerSentEventKt.SPACE);
                                                                                                                }
                                                                                                                i28 = i29;
                                                                                                            }
                                                                                                            builder.append(wordTimestamp2.text);
                                                                                                            builder.pop(iPushStyle);
                                                                                                            if (i28 >= list10.size() - 1) {
                                                                                                            }
                                                                                                            i28 = i29;
                                                                                                        } finally {
                                                                                                        }
                                                                                                        shadow3 = shadow4;
                                                                                                        iPushStyle = builder.pushStyle(new SpanStyle(jColor4, 0L, fontWeight3, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow3, 57338));
                                                                                                    }
                                                                                                }
                                                                                                TextKt.m353TextZ58ophY(builder.toAnnotatedString(), null, 0L, IntMath.getSp(((Number) mutableState70.getValue()).floatValue()), null, 0L, TextAlign.m773boximpl(i25), IntMath.getSp(((Number) mutableState69.getValue()).floatValue() * ((Number) mutableState70.getValue()).floatValue()), 0, false, 0, 0, null, null, null, gapComposer16, 0, 0, 521198);
                                                                                                gapComposer16.endReplaceGroup();
                                                                                            } else {
                                                                                                if (z27 || OriginalLyricsKt.OriginalLyrics$lambda$7(mutableState68) != LyricsAnimationStyle.GLOW) {
                                                                                                    float f22 = 0.95f;
                                                                                                    if (!z27) {
                                                                                                        float f23 = 0.03f;
                                                                                                        if (OriginalLyricsKt.OriginalLyrics$lambda$7(mutableState68) == LyricsAnimationStyle.SLIDE) {
                                                                                                            gapComposer16.startReplaceGroup(861336306);
                                                                                                            builder = new AnnotatedString.Builder();
                                                                                                            if (list10 != null) {
                                                                                                                Iterator it4 = list10.iterator();
                                                                                                                int i32 = 0;
                                                                                                                while (it4.hasNext()) {
                                                                                                                    Object next = it4.next();
                                                                                                                    int i33 = i32 + 1;
                                                                                                                    if (i32 < 0) {
                                                                                                                        CollectionsKt__IterablesKt.throwIndexOverflow();
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    WordTimestamp wordTimestamp3 = (WordTimestamp) next;
                                                                                                                    long j18 = (long) (wordTimestamp3.startTime * 1000.0d);
                                                                                                                    long j19 = (long) (wordTimestamp3.endTime * 1000.0d);
                                                                                                                    long j20 = j19 - j18;
                                                                                                                    boolean z46 = z26 && j11 >= j18 && j11 < j19;
                                                                                                                    if (!z26 || j11 < j19) {
                                                                                                                        gapComposer11 = gapComposer16;
                                                                                                                        j6 = j8;
                                                                                                                        z31 = !z26 && lyricsEntry4.time < j6;
                                                                                                                        if (z46 || j20 <= 0) {
                                                                                                                            it3 = it4;
                                                                                                                            f8 = f4;
                                                                                                                            f9 = f3;
                                                                                                                            if (z31 || !z26) {
                                                                                                                                iPushStyle = builder.pushStyle(new SpanStyle(z26 ? j5 : ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.35f, Color.m483getColorSpaceimpl(j10)), 0L, FontWeight.Medium, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65530));
                                                                                                                                try {
                                                                                                                                    builder.append(wordTimestamp3.text);
                                                                                                                                    if (i32 < list10.size() - 1) {
                                                                                                                                        builder.append(ServerSentEventKt.SPACE);
                                                                                                                                    }
                                                                                                                                    i32 = i33;
                                                                                                                                    f3 = f9;
                                                                                                                                    f4 = f8;
                                                                                                                                    it4 = it3;
                                                                                                                                    gapComposer16 = gapComposer11;
                                                                                                                                    j8 = j6;
                                                                                                                                    f21 = 0.4f;
                                                                                                                                    f23 = 0.03f;
                                                                                                                                } finally {
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                FontWeight fontWeight4 = FontWeight.Bold;
                                                                                                                                long j21 = j4;
                                                                                                                                ColorKt.Color(Color.m485getRedimpl(j21), Color.m484getGreenimpl(j21), Color.m482getBlueimpl(j21), f21, Color.m483getColorSpaceimpl(j21));
                                                                                                                                Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                                Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                                int i34 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                iPushStyle = builder.pushStyle(new SpanStyle(j21, 0L, fontWeight4, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow4, 57338));
                                                                                                                                try {
                                                                                                                                    builder.append(wordTimestamp3.text);
                                                                                                                                } finally {
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            float fCoerceIn4 = UuidKt.coerceIn((j11 - j18) / j20, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                                                                                            float fCoerceIn5 = UuidKt.coerceIn((fCoerceIn4 * 0.7f) + 0.3f + UuidKt.coerceIn(((float) Math.sin(((r11 % 3000) / 3000.0f) * 3.1415927f * 2.0f)) * f23, CropImageView.DEFAULT_ASPECT_RATIO, f23), CropImageView.DEFAULT_ASPECT_RATIO, 1.1f);
                                                                                                                            f9 = f3;
                                                                                                                            Pair pair = ResultKt.to(f9, Color.m478boximpl(j10));
                                                                                                                            it3 = it4;
                                                                                                                            Pair pair2 = ResultKt.to(Float.valueOf(UuidKt.coerceIn(fCoerceIn4 * 0.95f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(j10));
                                                                                                                            Pair pair3 = ResultKt.to(Float.valueOf(fCoerceIn4), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.9f, Color.m483getColorSpaceimpl(j10))));
                                                                                                                            Pair pair4 = ResultKt.to(Float.valueOf(UuidKt.coerceIn(0.02f + fCoerceIn4, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.5f, Color.m483getColorSpaceimpl(j10))));
                                                                                                                            Pair pair5 = ResultKt.to(Float.valueOf(UuidKt.coerceIn(fCoerceIn4 + 0.08f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.35f, Color.m483getColorSpaceimpl(j10))));
                                                                                                                            f8 = f4;
                                                                                                                            Pair[] pairArr = {pair, pair2, pair3, pair4, pair5, ResultKt.to(f8, Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.35f, Color.m483getColorSpaceimpl(j10))))};
                                                                                                                            LinearGradient linearGradientM9linearGradientmHitzGk = Lock.m9linearGradientmHitzGk((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) << 32) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) & 4294967295L), (Float.floatToRawIntBits(Float.POSITIVE_INFINITY) << 32) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) & 4294967295L));
                                                                                                                            FontWeight fontWeight5 = FontWeight.ExtraBold;
                                                                                                                            ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), fCoerceIn5 * f21, Color.m483getColorSpaceimpl(j10));
                                                                                                                            Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                            Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                            int i35 = OriginalLyricsKt.$r8$clinit;
                                                                                                                            iPushStyle = builder.pushStyle(new SpanStyle(linearGradientM9linearGradientmHitzGk, fontWeight5, 114678));
                                                                                                                            try {
                                                                                                                                builder.append(wordTimestamp3.text);
                                                                                                                            } finally {
                                                                                                                            }
                                                                                                                        }
                                                                                                                        if (i32 < list10.size() - 1) {
                                                                                                                        }
                                                                                                                        i32 = i33;
                                                                                                                        f3 = f9;
                                                                                                                        f4 = f8;
                                                                                                                        it4 = it3;
                                                                                                                        gapComposer16 = gapComposer11;
                                                                                                                        j8 = j6;
                                                                                                                        f21 = 0.4f;
                                                                                                                        f23 = 0.03f;
                                                                                                                    } else {
                                                                                                                        gapComposer11 = gapComposer16;
                                                                                                                        j6 = j8;
                                                                                                                    }
                                                                                                                    if (z46) {
                                                                                                                        it3 = it4;
                                                                                                                        f8 = f4;
                                                                                                                        f9 = f3;
                                                                                                                        if (z31) {
                                                                                                                        }
                                                                                                                        iPushStyle = builder.pushStyle(new SpanStyle(z26 ? j5 : ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.35f, Color.m483getColorSpaceimpl(j10)), 0L, FontWeight.Medium, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65530));
                                                                                                                        builder.append(wordTimestamp3.text);
                                                                                                                    }
                                                                                                                    if (i32 < list10.size() - 1) {
                                                                                                                    }
                                                                                                                    i32 = i33;
                                                                                                                    f3 = f9;
                                                                                                                    f4 = f8;
                                                                                                                    it4 = it3;
                                                                                                                    gapComposer16 = gapComposer11;
                                                                                                                    j8 = j6;
                                                                                                                    f21 = 0.4f;
                                                                                                                    f23 = 0.03f;
                                                                                                                }
                                                                                                            }
                                                                                                            GapComposer gapComposer17 = gapComposer16;
                                                                                                            TextKt.m353TextZ58ophY(builder.toAnnotatedString(), null, 0L, IntMath.getSp(((Number) mutableState70.getValue()).floatValue()), null, 0L, TextAlign.m773boximpl(i25), IntMath.getSp(((Number) mutableState69.getValue()).floatValue() * ((Number) mutableState70.getValue()).floatValue()), 0, false, 0, 0, null, null, null, gapComposer17, 0, 0, 521198);
                                                                                                            gapComposer16 = gapComposer17;
                                                                                                            gapComposer16.endReplaceGroup();
                                                                                                        } else {
                                                                                                            long j22 = j8;
                                                                                                            Float f24 = f4;
                                                                                                            Float f25 = f3;
                                                                                                            if (z27) {
                                                                                                                f5 = 0.1f;
                                                                                                                if (OriginalLyricsKt.OriginalLyrics$lambda$7(mutableState68) == LyricsAnimationStyle.KARAOKE) {
                                                                                                                    gapComposer16.startReplaceGroup(867827210);
                                                                                                                    builder = new AnnotatedString.Builder();
                                                                                                                    if (list10 != null) {
                                                                                                                        Iterator it5 = list10.iterator();
                                                                                                                        int i36 = 0;
                                                                                                                        while (it5.hasNext()) {
                                                                                                                            Object next2 = it5.next();
                                                                                                                            int i37 = i36 + 1;
                                                                                                                            if (i36 < 0) {
                                                                                                                                CollectionsKt__IterablesKt.throwIndexOverflow();
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            WordTimestamp wordTimestamp4 = (WordTimestamp) next2;
                                                                                                                            long j23 = (long) (wordTimestamp4.startTime * 1000.0d);
                                                                                                                            long j24 = (long) (wordTimestamp4.endTime * 1000.0d);
                                                                                                                            long j25 = j24 - j23;
                                                                                                                            boolean z47 = z26 && j11 >= j23 && j11 < j24;
                                                                                                                            if (!z26 || j11 < j24) {
                                                                                                                                z29 = z26;
                                                                                                                                mutableState62 = mutableState69;
                                                                                                                                z30 = !z26 && lyricsEntry4.time < j22;
                                                                                                                                if (z47 || j25 <= 0) {
                                                                                                                                    it2 = it5;
                                                                                                                                    if (z30 || !z29) {
                                                                                                                                        iPushStyle = builder.pushStyle(new SpanStyle(z29 ? j5 : ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.4f, Color.m483getColorSpaceimpl(j10)), 0L, FontWeight.Medium, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65530));
                                                                                                                                        try {
                                                                                                                                            builder.append(wordTimestamp4.text);
                                                                                                                                        } finally {
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        FontWeight fontWeight6 = FontWeight.Bold;
                                                                                                                                        long j26 = j4;
                                                                                                                                        ColorKt.Color(Color.m485getRedimpl(j26), Color.m484getGreenimpl(j26), Color.m482getBlueimpl(j26), 0.25f, Color.m483getColorSpaceimpl(j26));
                                                                                                                                        int i38 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                        iPushStyle = builder.pushStyle(new SpanStyle(j26, 0L, fontWeight6, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow4, 57338));
                                                                                                                                        try {
                                                                                                                                            builder.append(wordTimestamp4.text);
                                                                                                                                        } finally {
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    float fCoerceIn6 = UuidKt.coerceIn((j11 - j23) / j25, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                                                                                                    float f26 = (3.0f - (fCoerceIn6 * 2.0f)) * fCoerceIn6 * fCoerceIn6;
                                                                                                                                    float f27 = f26 * f26;
                                                                                                                                    it2 = it5;
                                                                                                                                    Pair[] pairArr2 = {ResultKt.to(f25, Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.4f, Color.m483getColorSpaceimpl(j10)))), ResultKt.to(Float.valueOf(UuidKt.coerceIn(f26 * 0.6f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.75f, Color.m483getColorSpaceimpl(j10)))), ResultKt.to(Float.valueOf(UuidKt.coerceIn(f26 * f17, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), f22, Color.m483getColorSpaceimpl(j10)))), ResultKt.to(Float.valueOf(f26), Color.m478boximpl(j10)), ResultKt.to(Float.valueOf(UuidKt.coerceIn(f26 + 0.03f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), f17, Color.m483getColorSpaceimpl(j10)))), ResultKt.to(Float.valueOf(UuidKt.coerceIn(f26 + 0.1f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.5f, Color.m483getColorSpaceimpl(j10)))), ResultKt.to(f24, Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), f26 >= 0.9f ? 0.95f : 0.4f, Color.m483getColorSpaceimpl(j10))))};
                                                                                                                                    LinearGradient linearGradientM9linearGradientmHitzGk2 = Lock.m9linearGradientmHitzGk((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length), (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) << 32) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) & 4294967295L), (Float.floatToRawIntBits(Float.POSITIVE_INFINITY) << 32) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) & 4294967295L));
                                                                                                                                    ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), (f27 * 0.3f) + 0.5f, Color.m483getColorSpaceimpl(j10));
                                                                                                                                    int i39 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                    iPushStyle = builder.pushStyle(new SpanStyle(linearGradientM9linearGradientmHitzGk2, FontWeight.ExtraBold, 114678));
                                                                                                                                    try {
                                                                                                                                        builder.append(wordTimestamp4.text);
                                                                                                                                        builder.pop(iPushStyle);
                                                                                                                                    } finally {
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                if (i36 >= list10.size() - 1) {
                                                                                                                                    builder.append(ServerSentEventKt.SPACE);
                                                                                                                                }
                                                                                                                                i36 = i37;
                                                                                                                                it5 = it2;
                                                                                                                                z26 = z29;
                                                                                                                                mutableState69 = mutableState62;
                                                                                                                                f17 = 0.85f;
                                                                                                                                f22 = 0.95f;
                                                                                                                            } else {
                                                                                                                                z29 = z26;
                                                                                                                                mutableState62 = mutableState69;
                                                                                                                            }
                                                                                                                            if (z47) {
                                                                                                                                it2 = it5;
                                                                                                                                if (z30) {
                                                                                                                                    iPushStyle = builder.pushStyle(new SpanStyle(z29 ? j5 : ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.4f, Color.m483getColorSpaceimpl(j10)), 0L, FontWeight.Medium, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65530));
                                                                                                                                    builder.append(wordTimestamp4.text);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            if (i36 >= list10.size() - 1) {
                                                                                                                            }
                                                                                                                            i36 = i37;
                                                                                                                            it5 = it2;
                                                                                                                            z26 = z29;
                                                                                                                            mutableState69 = mutableState62;
                                                                                                                            f17 = 0.85f;
                                                                                                                            f22 = 0.95f;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    TextKt.m353TextZ58ophY(builder.toAnnotatedString(), null, 0L, IntMath.getSp(((Number) mutableState70.getValue()).floatValue()), null, 0L, TextAlign.m773boximpl(i25), IntMath.getSp(((Number) mutableState69.getValue()).floatValue() * ((Number) mutableState70.getValue()).floatValue()), 0, false, 0, 0, null, null, null, gapComposer16, 0, 0, 521198);
                                                                                                                    gapComposer16.endReplaceGroup();
                                                                                                                }
                                                                                                            } else {
                                                                                                                f5 = 0.1f;
                                                                                                            }
                                                                                                            boolean z48 = z26;
                                                                                                            if (z27 && OriginalLyricsKt.OriginalLyrics$lambda$7(mutableState68) == LyricsAnimationStyle.APPLE) {
                                                                                                                gapComposer16.startReplaceGroup(874414214);
                                                                                                                builder = new AnnotatedString.Builder();
                                                                                                                if (list10 != null) {
                                                                                                                    int i40 = 0;
                                                                                                                    for (Object obj54 : list10) {
                                                                                                                        int i41 = i40 + 1;
                                                                                                                        if (i40 < 0) {
                                                                                                                            CollectionsKt__IterablesKt.throwIndexOverflow();
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        WordTimestamp wordTimestamp5 = (WordTimestamp) obj54;
                                                                                                                        long j27 = (long) (wordTimestamp5.startTime * 1000.0d);
                                                                                                                        long j28 = (long) (wordTimestamp5.endTime * 1000.0d);
                                                                                                                        long j29 = j28 - j27;
                                                                                                                        boolean z49 = z48 && j11 >= j27 && j11 < j28;
                                                                                                                        boolean z50 = (z48 && j11 >= j28) || (!z48 && lyricsEntry4.time < j22);
                                                                                                                        if (!z49 || j29 <= 0) {
                                                                                                                            gapComposer10 = gapComposer16;
                                                                                                                            z28 = z50;
                                                                                                                            fCoerceIn = z28 ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                                                        } else {
                                                                                                                            gapComposer10 = gapComposer16;
                                                                                                                            z28 = z50;
                                                                                                                            fCoerceIn = UuidKt.coerceIn((j11 - j27) / j29, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                                                                                        }
                                                                                                                        float f28 = (3.0f - (fCoerceIn * 2.0f)) * fCoerceIn * fCoerceIn;
                                                                                                                        long jColor5 = ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), !z48 ? 0.55f : z28 ? 1.0f : z49 ? (f28 * 0.45f) + 0.55f : 0.4f, Color.m483getColorSpaceimpl(j10));
                                                                                                                        FontWeight fontWeight7 = !z48 ? FontWeight.SemiBold : z28 ? FontWeight.Bold : z49 ? FontWeight.ExtraBold : FontWeight.Normal;
                                                                                                                        float f29 = f28 * f28;
                                                                                                                        try {
                                                                                                                            if (z49) {
                                                                                                                                ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), (f29 * 0.4f) + f20, Color.m483getColorSpaceimpl(j10));
                                                                                                                                int i42 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                f7 = f20;
                                                                                                                            } else if (z28 && z48) {
                                                                                                                                f7 = f20;
                                                                                                                                ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), f7, Color.m483getColorSpaceimpl(j10));
                                                                                                                                int i43 = OriginalLyricsKt.$r8$clinit;
                                                                                                                            } else {
                                                                                                                                f7 = f20;
                                                                                                                                shadow = null;
                                                                                                                                iPushStyle = builder.pushStyle(new SpanStyle(jColor5, 0L, fontWeight7, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow, 57338));
                                                                                                                                builder.append(wordTimestamp5.text);
                                                                                                                                builder.pop(iPushStyle);
                                                                                                                                if (i40 >= list10.size() - 1) {
                                                                                                                                    builder.append(ServerSentEventKt.SPACE);
                                                                                                                                }
                                                                                                                                i40 = i41;
                                                                                                                                f20 = f7;
                                                                                                                                gapComposer16 = gapComposer10;
                                                                                                                            }
                                                                                                                            builder.append(wordTimestamp5.text);
                                                                                                                            builder.pop(iPushStyle);
                                                                                                                            if (i40 >= list10.size() - 1) {
                                                                                                                            }
                                                                                                                            i40 = i41;
                                                                                                                            f20 = f7;
                                                                                                                            gapComposer16 = gapComposer10;
                                                                                                                        } finally {
                                                                                                                        }
                                                                                                                        shadow = shadow4;
                                                                                                                        iPushStyle = builder.pushStyle(new SpanStyle(jColor5, 0L, fontWeight7, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow, 57338));
                                                                                                                    }
                                                                                                                }
                                                                                                                GapComposer gapComposer18 = gapComposer16;
                                                                                                                TextKt.m353TextZ58ophY(builder.toAnnotatedString(), null, 0L, IntMath.getSp(((Number) mutableState70.getValue()).floatValue()), null, 0L, TextAlign.m773boximpl(i25), IntMath.getSp(((Number) mutableState69.getValue()).floatValue() * ((Number) mutableState70.getValue()).floatValue()), 0, false, 0, 0, null, null, null, gapComposer18, 0, 0, 521198);
                                                                                                                gapComposer16 = gapComposer18;
                                                                                                                gapComposer16.endReplaceGroup();
                                                                                                            } else {
                                                                                                                MutableState mutableState71 = mutableState59;
                                                                                                                if (z48 && ((Boolean) mutableState71.getValue()).booleanValue()) {
                                                                                                                    gapComposer16.startReplaceGroup(879945482);
                                                                                                                    Object objRememberedValue63 = gapComposer16.rememberedValue();
                                                                                                                    if (objRememberedValue63 == neverEqualPolicy5) {
                                                                                                                        f6 = CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                                                        objRememberedValue63 = ArcSplineKt.Animatable$default(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                        gapComposer16.updateRememberedValue(objRememberedValue63);
                                                                                                                    } else {
                                                                                                                        f6 = CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                                                    }
                                                                                                                    Animatable animatable = (Animatable) objRememberedValue63;
                                                                                                                    Object objRememberedValue64 = gapComposer16.rememberedValue();
                                                                                                                    if (objRememberedValue64 == neverEqualPolicy5) {
                                                                                                                        objRememberedValue64 = ArcSplineKt.Animatable$default(f6);
                                                                                                                        gapComposer16.updateRememberedValue(objRememberedValue64);
                                                                                                                    }
                                                                                                                    Animatable animatable2 = (Animatable) objRememberedValue64;
                                                                                                                    Integer numValueOf4 = Integer.valueOf(i14);
                                                                                                                    boolean zChangedInstance10 = gapComposer16.changedInstance(animatable);
                                                                                                                    Object objRememberedValue65 = gapComposer16.rememberedValue();
                                                                                                                    if (zChangedInstance10 || objRememberedValue65 == neverEqualPolicy5) {
                                                                                                                        objRememberedValue65 = new PlayingIndicatorKt$PlayingIndicator$1$1$1$1(animatable, null, (byte) 1);
                                                                                                                        gapComposer16.updateRememberedValue(objRememberedValue65);
                                                                                                                    }
                                                                                                                    Stack.LaunchedEffect(gapComposer16, numValueOf4, (Function2) objRememberedValue65);
                                                                                                                    boolean zChangedInstance11 = gapComposer16.changedInstance(animatable2);
                                                                                                                    Object objRememberedValue66 = gapComposer16.rememberedValue();
                                                                                                                    if (zChangedInstance11 || objRememberedValue66 == neverEqualPolicy5) {
                                                                                                                        objRememberedValue66 = new PlayingIndicatorKt$PlayingIndicator$1$1$1$1(animatable2, null, (byte) 2);
                                                                                                                        gapComposer16.updateRememberedValue(objRememberedValue66);
                                                                                                                    }
                                                                                                                    Stack.LaunchedEffect(gapComposer16, Unit.INSTANCE, (Function2) objRememberedValue66);
                                                                                                                    float fFloatValue = ((Number) animatable.getValue()).floatValue();
                                                                                                                    float fCoerceIn7 = UuidKt.coerceIn(UuidKt.coerceIn(((float) Math.sin(((Number) animatable2.getValue()).floatValue() * 3.1415927f)) * 0.15f, CropImageView.DEFAULT_ASPECT_RATIO, 0.15f) + fFloatValue, CropImageView.DEFAULT_ASPECT_RATIO, 1.2f);
                                                                                                                    Pair[] pairArr3 = {ResultKt.to(f25, Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.3f, Color.m483getColorSpaceimpl(j10)))), ResultKt.to(Float.valueOf(UuidKt.coerceIn(fFloatValue * 0.7f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.9f, Color.m483getColorSpaceimpl(j10)))), ResultKt.to(Float.valueOf(fFloatValue), Color.m478boximpl(j10)), ResultKt.to(Float.valueOf(UuidKt.coerceIn(fFloatValue + f5, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.7f, Color.m483getColorSpaceimpl(j10)))), ResultKt.to(f24, Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), fFloatValue >= 1.0f ? 1.0f : 0.3f, Color.m483getColorSpaceimpl(j10))))};
                                                                                                                    LinearGradient linearGradientM9linearGradientmHitzGk3 = Lock.m9linearGradientmHitzGk((Pair[]) Arrays.copyOf(pairArr3, pairArr3.length), (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) << 32) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) & 4294967295L), (Float.floatToRawIntBits(Float.POSITIVE_INFINITY) << 32) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) & 4294967295L));
                                                                                                                    builder = new AnnotatedString.Builder();
                                                                                                                    ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), fCoerceIn7 * 0.8f, Color.m483getColorSpaceimpl(j10));
                                                                                                                    Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                    Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                    iPushStyle = builder.pushStyle(new SpanStyle(linearGradientM9linearGradientmHitzGk3, null, 114686));
                                                                                                                    try {
                                                                                                                        builder.append(str15);
                                                                                                                        builder.pop(iPushStyle);
                                                                                                                        AnnotatedString annotatedString = builder.toAnnotatedString();
                                                                                                                        final float fSin = fFloatValue < 0.3f ? (((float) Math.sin(fFloatValue * 3.33f * 3.1415927f)) * 0.03f) + 1.0f : 1.0f;
                                                                                                                        long sp = IntMath.getSp(((Number) mutableState70.getValue()).floatValue());
                                                                                                                        FontWeight fontWeight8 = FontWeight.ExtraBold;
                                                                                                                        long sp2 = IntMath.getSp(((Number) mutableState69.getValue()).floatValue() * ((Number) mutableState70.getValue()).floatValue());
                                                                                                                        boolean zChanged31 = gapComposer16.changed(fSin);
                                                                                                                        Object objRememberedValue67 = gapComposer16.rememberedValue();
                                                                                                                        if (zChanged31 || objRememberedValue67 == neverEqualPolicy5) {
                                                                                                                            objRememberedValue67 = new Function1() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$13$4$1$4$2$3$1
                                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                                public final Object invoke(Object obj55) {
                                                                                                                                    ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj55;
                                                                                                                                    reusableGraphicsLayerScope.getClass();
                                                                                                                                    float f30 = fSin;
                                                                                                                                    reusableGraphicsLayerScope.setScaleX(f30);
                                                                                                                                    reusableGraphicsLayerScope.setScaleY(f30);
                                                                                                                                    return Unit.INSTANCE;
                                                                                                                                }
                                                                                                                            };
                                                                                                                            gapComposer16.updateRememberedValue(objRememberedValue67);
                                                                                                                        }
                                                                                                                        companion3 = companion2;
                                                                                                                        TextKt.m353TextZ58ophY(annotatedString, ColorKt.graphicsLayer(companion3, (Function1) objRememberedValue67), 0L, sp, fontWeight8, 0L, TextAlign.m773boximpl(i25), sp2, 0, false, 0, 0, null, null, null, gapComposer16, 1572864, 0, 521132);
                                                                                                                        gapComposer16.endReplaceGroup();
                                                                                                                    } finally {
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    companion3 = companion2;
                                                                                                                    if (!z48 || ((Boolean) mutableState71.getValue()).booleanValue()) {
                                                                                                                        gapComposer16.startReplaceGroup(885719263);
                                                                                                                        TextKt.m352TextNvy7gAk(str15, null, j5, IntMath.getSp(((Number) mutableState70.getValue()).floatValue()), null, FontWeight.Bold, null, 0L, TextAlign.m773boximpl(i25), IntMath.getSp(((Number) mutableState69.getValue()).floatValue() * ((Number) mutableState70.getValue()).floatValue()), 0, false, 0, 0, null, gapComposer16, 1572864, 0, 258986);
                                                                                                                        gapComposer16.endReplaceGroup();
                                                                                                                    } else {
                                                                                                                        gapComposer16.startReplaceGroup(885165107);
                                                                                                                        TextKt.m352TextNvy7gAk(str15, null, j4, IntMath.getSp(((Number) mutableState70.getValue()).floatValue()), null, FontWeight.ExtraBold, null, 0L, TextAlign.m773boximpl(i25), IntMath.getSp(((Number) mutableState69.getValue()).floatValue() * ((Number) mutableState70.getValue()).floatValue()), 0, false, 0, 0, null, gapComposer16, 1572864, 0, 258986);
                                                                                                                        gapComposer16.endReplaceGroup();
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    songOriginalLyrics$lambda$21 = OriginalLyricsKt.OriginalLyrics$lambda$21(state3);
                                                                                                    if (songOriginalLyrics$lambda$21 == null && songOriginalLyrics$lambda$21.song.romanizeLyrics && !arrayList12.isEmpty()) {
                                                                                                        gapComposer16.startReplaceGroup(2106804326);
                                                                                                        if (str16 == null) {
                                                                                                            gapComposer16.startReplaceGroup(886424667);
                                                                                                            gapComposer16.endReplaceGroup();
                                                                                                            companion4 = companion3;
                                                                                                        } else {
                                                                                                            gapComposer16.startReplaceGroup(886424668);
                                                                                                            long sp3 = IntMath.getSp(18);
                                                                                                            long jColor6 = ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.6f, Color.m483getColorSpaceimpl(j10));
                                                                                                            int iOrdinal3 = ((LyricsPosition) mutableState60.getValue()).ordinal();
                                                                                                            if (iOrdinal3 == 0) {
                                                                                                                i19 = 1;
                                                                                                            } else if (iOrdinal3 == 1) {
                                                                                                                i19 = 3;
                                                                                                            } else {
                                                                                                                if (iOrdinal3 != 2) {
                                                                                                                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                                                                                    return;
                                                                                                                }
                                                                                                                i19 = 2;
                                                                                                            }
                                                                                                            Modifier.Companion companion6 = companion3;
                                                                                                            companion4 = companion6;
                                                                                                            TextKt.m352TextNvy7gAk(str16, OffsetKt.m139paddingqDBjuR0$default(companion6, CropImageView.DEFAULT_ASPECT_RATIO, 2.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 13), jColor6, sp3, null, FontWeight.Normal, null, 0L, TextAlign.m773boximpl(i19), 0L, 0, false, 0, 0, null, gapComposer16, 1597488, 0, 261032);
                                                                                                            gapComposer16.endReplaceGroup();
                                                                                                        }
                                                                                                        gapComposer16.endReplaceGroup();
                                                                                                    } else {
                                                                                                        companion4 = companion3;
                                                                                                        gapComposer16.startReplaceGroup(887329899);
                                                                                                        gapComposer16.endReplaceGroup();
                                                                                                    }
                                                                                                    strOriginalLyrics$lambda$109$3$0$3$5$14 = OriginalLyricsKt.OriginalLyrics$lambda$109$3$0$3$5$14(FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry4.translatedTextFlow, gapComposer16));
                                                                                                    if (strOriginalLyrics$lambda$109$3$0$3$5$14 != null) {
                                                                                                        gapComposer16.startReplaceGroup(887570055);
                                                                                                        gapComposer16.endReplaceGroup();
                                                                                                        gapComposer12 = gapComposer16;
                                                                                                    } else {
                                                                                                        gapComposer16.startReplaceGroup(887570056);
                                                                                                        long sp4 = IntMath.getSp(16);
                                                                                                        long jColor7 = ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.5f, Color.m483getColorSpaceimpl(j10));
                                                                                                        int iOrdinal4 = ((LyricsPosition) mutableState60.getValue()).ordinal();
                                                                                                        if (iOrdinal4 == 0) {
                                                                                                            i18 = 1;
                                                                                                        } else if (iOrdinal4 == 1) {
                                                                                                            i18 = 3;
                                                                                                        } else {
                                                                                                            if (iOrdinal4 != 2) {
                                                                                                                PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                                                                                return;
                                                                                                            }
                                                                                                            i18 = 2;
                                                                                                        }
                                                                                                        gapComposer12 = gapComposer16;
                                                                                                        TextKt.m352TextNvy7gAk(strOriginalLyrics$lambda$109$3$0$3$5$14, OffsetKt.m139paddingqDBjuR0$default(companion4, CropImageView.DEFAULT_ASPECT_RATIO, 4.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 13), jColor7, sp4, null, FontWeight.Normal, null, 0L, TextAlign.m773boximpl(i18), 0L, 0, false, 0, 0, null, gapComposer12, 1597488, 0, 261032);
                                                                                                        gapComposer12.endReplaceGroup();
                                                                                                    }
                                                                                                    gapComposer12.endNode();
                                                                                                    gapComposer12.endReplaceGroup();
                                                                                                }
                                                                                                gapComposer16.startReplaceGroup(856318088);
                                                                                                builder = new AnnotatedString.Builder();
                                                                                                if (list10 != null) {
                                                                                                    int i44 = 0;
                                                                                                    for (Object obj55 : list10) {
                                                                                                        int i45 = i44 + 1;
                                                                                                        if (i44 < 0) {
                                                                                                            CollectionsKt__IterablesKt.throwIndexOverflow();
                                                                                                            throw null;
                                                                                                        }
                                                                                                        WordTimestamp wordTimestamp6 = (WordTimestamp) obj55;
                                                                                                        long j30 = (long) (wordTimestamp6.startTime * 1000.0d);
                                                                                                        long j31 = (long) (wordTimestamp6.endTime * 1000.0d);
                                                                                                        long j32 = j31 - j30;
                                                                                                        boolean z51 = z26 && j30 <= j11 && j11 <= j31;
                                                                                                        boolean z52 = z26 && j11 > j31;
                                                                                                        if (!z51 || j32 <= 0) {
                                                                                                            f10 = z52 ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                                        } else {
                                                                                                            float fCoerceIn8 = UuidKt.coerceIn((j11 - j30) / j32, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                                                                            f10 = fCoerceIn8 * fCoerceIn8 * (3.0f - (fCoerceIn8 * 2.0f));
                                                                                                        }
                                                                                                        float f30 = f10 * f10;
                                                                                                        long jColor8 = !z26 ? ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), f15, Color.m483getColorSpaceimpl(j10)) : (z51 || z52) ? ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), (f10 * 0.55f) + 0.45f, Color.m483getColorSpaceimpl(j10)) : ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), f18, Color.m483getColorSpaceimpl(j10));
                                                                                                        FontWeight fontWeight9 = !z26 ? FontWeight.Bold : z51 ? FontWeight.ExtraBold : z52 ? FontWeight.Bold : FontWeight.Medium;
                                                                                                        try {
                                                                                                            if (z51 && f30 > 0.05f) {
                                                                                                                ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), (f30 * 0.3f) + 0.5f, Color.m483getColorSpaceimpl(j10));
                                                                                                                int i46 = OriginalLyricsKt.$r8$clinit;
                                                                                                            } else if (z52) {
                                                                                                                ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.25f, Color.m483getColorSpaceimpl(j10));
                                                                                                                int i47 = OriginalLyricsKt.$r8$clinit;
                                                                                                            } else {
                                                                                                                shadow2 = null;
                                                                                                                iPushStyle = builder.pushStyle(new SpanStyle(jColor8, 0L, fontWeight9, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, 57338));
                                                                                                                builder.append(wordTimestamp6.text);
                                                                                                                builder.pop(iPushStyle);
                                                                                                                if (i44 >= list10.size() - 1) {
                                                                                                                    builder.append(ServerSentEventKt.SPACE);
                                                                                                                }
                                                                                                                i44 = i45;
                                                                                                                f15 = 0.5f;
                                                                                                                f18 = 0.35f;
                                                                                                            }
                                                                                                            builder.append(wordTimestamp6.text);
                                                                                                            builder.pop(iPushStyle);
                                                                                                            if (i44 >= list10.size() - 1) {
                                                                                                            }
                                                                                                            i44 = i45;
                                                                                                            f15 = 0.5f;
                                                                                                            f18 = 0.35f;
                                                                                                        } finally {
                                                                                                        }
                                                                                                        shadow2 = shadow4;
                                                                                                        iPushStyle = builder.pushStyle(new SpanStyle(jColor8, 0L, fontWeight9, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, 57338));
                                                                                                    }
                                                                                                }
                                                                                                TextKt.m353TextZ58ophY(builder.toAnnotatedString(), null, 0L, IntMath.getSp(((Number) mutableState70.getValue()).floatValue()), null, 0L, TextAlign.m773boximpl(i25), IntMath.getSp(((Number) mutableState69.getValue()).floatValue() * ((Number) mutableState70.getValue()).floatValue()), 0, false, 0, 0, null, null, null, gapComposer16, 0, 0, 521198);
                                                                                                gapComposer16.endReplaceGroup();
                                                                                            }
                                                                                        }
                                                                                        companion3 = companion2;
                                                                                        songOriginalLyrics$lambda$21 = OriginalLyricsKt.OriginalLyrics$lambda$21(state3);
                                                                                        if (songOriginalLyrics$lambda$21 == null) {
                                                                                            companion4 = companion3;
                                                                                            gapComposer16.startReplaceGroup(887329899);
                                                                                            gapComposer16.endReplaceGroup();
                                                                                        }
                                                                                        strOriginalLyrics$lambda$109$3$0$3$5$14 = OriginalLyricsKt.OriginalLyrics$lambda$109$3$0$3$5$14(FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry4.translatedTextFlow, gapComposer16));
                                                                                        if (strOriginalLyrics$lambda$109$3$0$3$5$14 != null) {
                                                                                        }
                                                                                        gapComposer12.endNode();
                                                                                        gapComposer12.endReplaceGroup();
                                                                                    }
                                                                                    jColor2 = ColorKt.Color(Color.m485getRedimpl(j10), Color.m484getGreenimpl(j10), Color.m482getBlueimpl(j10), 0.85f, Color.m483getColorSpaceimpl(j10));
                                                                                }
                                                                                j5 = jColor2;
                                                                                strOriginalLyrics$lambda$109$3$0$3$5$0 = OriginalLyricsKt.OriginalLyrics$lambda$109$3$0$3$5$0(FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry4.romanizedTextFlow, gapComposer16));
                                                                                if (strOriginalLyrics$lambda$109$3$0$3$5$0 != null) {
                                                                                }
                                                                                mutableState61 = mutableState55;
                                                                                if (((Boolean) mutableState61.getValue()).booleanValue()) {
                                                                                }
                                                                                if (((Boolean) mutableState61.getValue()).booleanValue()) {
                                                                                    strOriginalLyrics$lambda$109$3$0$3$5$0 = lyricsEntry4.text;
                                                                                }
                                                                                if (((Boolean) mutableState61.getValue()).booleanValue()) {
                                                                                }
                                                                                float f172 = 0.85f;
                                                                                MutableState mutableState682 = mutableState56;
                                                                                float f182 = 0.35f;
                                                                                MutableState mutableState692 = mutableState58;
                                                                                int i252 = i17;
                                                                                MutableState mutableState702 = mutableState57;
                                                                                String str162 = strOriginalLyrics$lambda$109$3$0$3$5$0;
                                                                                long j112 = longValue;
                                                                                if (z27) {
                                                                                    float f202 = 0.2f;
                                                                                    Shadow shadow42 = Shadow.None;
                                                                                    float f212 = 0.4f;
                                                                                    if (!z27) {
                                                                                        if (z27) {
                                                                                            float f222 = 0.95f;
                                                                                            if (!z27) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                songOriginalLyrics$lambda$21 = OriginalLyricsKt.OriginalLyrics$lambda$21(state3);
                                                                                if (songOriginalLyrics$lambda$21 == null) {
                                                                                }
                                                                                strOriginalLyrics$lambda$109$3$0$3$5$14 = OriginalLyricsKt.OriginalLyrics$lambda$109$3$0$3$5$14(FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry4.translatedTextFlow, gapComposer16));
                                                                                if (strOriginalLyrics$lambda$109$3$0$3$5$14 != null) {
                                                                                }
                                                                                gapComposer12.endNode();
                                                                                gapComposer12.endReplaceGroup();
                                                                            }
                                                                            neverEqualPolicy5 = neverEqualPolicy4;
                                                                            objRememberedValue62 = new Function1() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$13$4$1$4$1$1
                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                public final Object invoke(Object obj56) {
                                                                                    float fFloatValue2;
                                                                                    ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj56;
                                                                                    reusableGraphicsLayerScope.getClass();
                                                                                    boolean z53 = lyricsEntry4.isBackground;
                                                                                    State state6 = animateAsStateAnimateFloatAsState;
                                                                                    if (z53) {
                                                                                        int i48 = OriginalLyricsKt.$r8$clinit;
                                                                                        fFloatValue2 = ((Number) state6.getValue()).floatValue() * 0.8f;
                                                                                    } else {
                                                                                        int i49 = OriginalLyricsKt.$r8$clinit;
                                                                                        fFloatValue2 = ((Number) state6.getValue()).floatValue();
                                                                                    }
                                                                                    reusableGraphicsLayerScope.setAlpha(fFloatValue2);
                                                                                    State state7 = animateAsStateAnimateFloatAsState2;
                                                                                    float fFloatValue3 = ((Number) state7.getValue()).floatValue();
                                                                                    float f31 = f16;
                                                                                    reusableGraphicsLayerScope.setScaleX(fFloatValue3 * f31);
                                                                                    reusableGraphicsLayerScope.setScaleY(((Number) state7.getValue()).floatValue() * f31);
                                                                                    return Unit.INSTANCE;
                                                                                }
                                                                            };
                                                                            gapComposer16.updateRememberedValue(objRememberedValue62);
                                                                            Modifier modifierGraphicsLayer2 = ColorKt.graphicsLayer(modifierM136paddingVpY3zN4, (Function1) objRememberedValue62);
                                                                            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.Top, horizontal, gapComposer16, 0);
                                                                            int iHashCode22 = Long.hashCode(Stack.getCurrentCompositeKeyHashCode(gapComposer16));
                                                                            CompositionLocalMap currentCompositionLocalMap2 = gapComposer16.getCurrentCompositionLocalMap();
                                                                            Modifier modifierMaterializeModifier22 = ZIndexModifierKt.materializeModifier(gapComposer16, modifierGraphicsLayer2);
                                                                            ComposeUiNode.Companion.getClass();
                                                                            gapComposer16.startReusableNode();
                                                                            if (gapComposer16.getInserting()) {
                                                                            }
                                                                            Stack.m390setimpl(gapComposer16, columnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                            Stack.m390setimpl(gapComposer16, currentCompositionLocalMap2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                            Stack.m390setimpl(gapComposer16, Integer.valueOf(iHashCode22), ComposeUiNode.Companion.SetCompositeKeyHash);
                                                                            Stack.m389reconcileimpl(gapComposer16);
                                                                            Stack.m390setimpl(gapComposer16, modifierMaterializeModifier22, ComposeUiNode.Companion.SetModifier);
                                                                            if (z39) {
                                                                            }
                                                                            long j102 = j4;
                                                                            if (z26) {
                                                                            }
                                                                            j5 = jColor2;
                                                                            strOriginalLyrics$lambda$109$3$0$3$5$0 = OriginalLyricsKt.OriginalLyrics$lambda$109$3$0$3$5$0(FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry4.romanizedTextFlow, gapComposer16));
                                                                            if (strOriginalLyrics$lambda$109$3$0$3$5$0 != null) {
                                                                            }
                                                                            mutableState61 = mutableState55;
                                                                            if (((Boolean) mutableState61.getValue()).booleanValue()) {
                                                                            }
                                                                            if (((Boolean) mutableState61.getValue()).booleanValue()) {
                                                                            }
                                                                            if (((Boolean) mutableState61.getValue()).booleanValue()) {
                                                                            }
                                                                            float f1722 = 0.85f;
                                                                            MutableState mutableState6822 = mutableState56;
                                                                            float f1822 = 0.35f;
                                                                            MutableState mutableState6922 = mutableState58;
                                                                            int i2522 = i17;
                                                                            MutableState mutableState7022 = mutableState57;
                                                                            String str1622 = strOriginalLyrics$lambda$109$3$0$3$5$0;
                                                                            long j1122 = longValue;
                                                                            if (z27) {
                                                                            }
                                                                            songOriginalLyrics$lambda$21 = OriginalLyricsKt.OriginalLyrics$lambda$21(state3);
                                                                            if (songOriginalLyrics$lambda$21 == null) {
                                                                            }
                                                                            strOriginalLyrics$lambda$109$3$0$3$5$14 = OriginalLyricsKt.OriginalLyrics$lambda$109$3$0$3$5$14(FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry4.translatedTextFlow, gapComposer16));
                                                                            if (strOriginalLyrics$lambda$109$3$0$3$5$14 != null) {
                                                                            }
                                                                            gapComposer12.endNode();
                                                                            gapComposer12.endReplaceGroup();
                                                                        }

                                                                        @Override // kotlin.jvm.functions.Function4
                                                                        public final /* bridge */ /* synthetic */ Object invoke(Object obj51, Object obj52, Object obj53, Object obj54) {
                                                                            invoke((LazyItemScopeImpl) obj51, ((Number) obj52).intValue(), (Composer) obj53, ((Number) obj54).intValue());
                                                                            return Unit.INSTANCE;
                                                                        }
                                                                    }));
                                                                }
                                                                return Unit.INSTANCE;
                                                            }
                                                        };
                                                        gapComposer7.updateRememberedValue(objRememberedValue59);
                                                    }
                                                    GapComposer gapComposer8 = gapComposer7;
                                                    IntMath.LazyColumn(modifierNestedScroll, lazyListState9, insetsPaddingValuesAsPaddingValues, null, null, null, false, null, (Function1) objRememberedValue59, gapComposer8, 0, 504);
                                                    gapComposer5 = gapComposer8;
                                                    z15 = false;
                                                    gapComposer5.end(false);
                                                } else {
                                                    gapComposer7.startReplaceGroup(1135759335);
                                                    FillElement fillElement = SizeKt.FillWholeMaxSize;
                                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda014 = updater$$ExternalSyntheticLambda05;
                                                    int iHashCode2 = Long.hashCode(gapComposer7.compositeKeyHashCode);
                                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer7.currentCompositionLocalScope();
                                                    Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer7, fillElement);
                                                    gapComposer7.startReusableNode();
                                                    if (gapComposer7.inserting) {
                                                        function05 = function03;
                                                        gapComposer7.createNode(function05);
                                                    } else {
                                                        function05 = function03;
                                                        gapComposer7.useNode();
                                                    }
                                                    Stack.m390setimpl(gapComposer7, measurePolicyMaybeCachedBoxMeasurePolicy2, updater$$ExternalSyntheticLambda03);
                                                    Stack.m390setimpl(gapComposer7, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda0);
                                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer7, updater$$ExternalSyntheticLambda014, gapComposer7);
                                                    Stack.m390setimpl(gapComposer7, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                                                    GapComposer gapComposer9 = gapComposer7;
                                                    mutableState34 = mutableState39;
                                                    mutableState33 = mutableState38;
                                                    updater$$ExternalSyntheticLambda07 = updater$$ExternalSyntheticLambda0;
                                                    updater$$ExternalSyntheticLambda08 = updater$$ExternalSyntheticLambda014;
                                                    f = 0.0f;
                                                    function04 = function05;
                                                    updater$$ExternalSyntheticLambda09 = updater$$ExternalSyntheticLambda04;
                                                    obj48 = obj49;
                                                    TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.lyrics_not_found, gapComposer7), ClipKt.alpha(companion, 0.5f), ((MaterialTheme$Values) gapComposer7.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.secondary, IntMath.getSp(20), null, FontWeight.Bold, null, 0L, new TextAlign(3), 0L, 0, false, 0, 0, null, gapComposer9, 1597488, 0, 261032);
                                                    gapComposer5 = gapComposer9;
                                                    gapComposer5.end(true);
                                                    z15 = false;
                                                    gapComposer5.end(false);
                                                    list6 = list7;
                                                }
                                                BiasAlignment biasAlignment2 = Alignment.Companion.BottomCenter;
                                                Modifier modifierM139paddingqDBjuR0$default2 = OffsetKt.m139paddingqDBjuR0$default(boxWithConstraintsScopeImpl.align(companion, biasAlignment2), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 16.0f, 7);
                                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment2, z15);
                                                int iHashCode3 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer5.currentCompositionLocalScope();
                                                Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer5, modifierM139paddingqDBjuR0$default2);
                                                gapComposer5.startReusableNode();
                                                if (gapComposer5.inserting) {
                                                    gapComposer5.useNode();
                                                } else {
                                                    gapComposer5.createNode(function04);
                                                }
                                                Stack.m390setimpl(gapComposer5, measurePolicyMaybeCachedBoxMeasurePolicy3, updater$$ExternalSyntheticLambda03);
                                                Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda07);
                                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer5, updater$$ExternalSyntheticLambda08, gapComposer5);
                                                Stack.m390setimpl(gapComposer5, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda09);
                                                boolean z20 = ((Boolean) mutableState33.getValue()).booleanValue() && z17 && !((Boolean) mutableState34.getValue()).booleanValue();
                                                objRememberedValue52 = gapComposer5.rememberedValue();
                                                if (objRememberedValue52 == obj48) {
                                                    objRememberedValue52 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 13);
                                                    gapComposer5.updateRememberedValue(objRememberedValue52);
                                                }
                                                float f2 = f;
                                                EnterTransitionImpl enterTransitionImplPlus = EnterExitTransitionKt.slideInVertically$default(1, (Function1) objRememberedValue52).plus(EnterExitTransitionKt.fadeIn$default(null, f2, 3));
                                                objRememberedValue53 = gapComposer5.rememberedValue();
                                                if (objRememberedValue53 == obj48) {
                                                    objRememberedValue53 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 13);
                                                    gapComposer5.updateRememberedValue(objRememberedValue53);
                                                }
                                                gapComposer6 = gapComposer5;
                                                CrossfadeKt.AnimatedVisibility(z20, null, enterTransitionImplPlus, EnterExitTransitionKt.slideOutVertically$default(1, (Function1) objRememberedValue53).plus(EnterExitTransitionKt.fadeOut$default(null, f2, 3)), null, Expect_jvmKt.rememberComposableLambda(712826454, new QueueKt$$ExternalSyntheticLambda21(mutableStateRememberUpdatedState, (byte) 2), gapComposer5), gapComposer6, 200064, 18);
                                                boolean zBooleanValue3 = ((Boolean) mutableState34.getValue()).booleanValue();
                                                objRememberedValue54 = gapComposer6.rememberedValue();
                                                if (objRememberedValue54 == obj48) {
                                                    objRememberedValue54 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 13);
                                                    gapComposer6.updateRememberedValue(objRememberedValue54);
                                                }
                                                Continuation continuation3 = null;
                                                EnterTransitionImpl enterTransitionImplPlus2 = EnterExitTransitionKt.slideInVertically$default(1, (Function1) objRememberedValue54).plus(EnterExitTransitionKt.fadeIn$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3));
                                                objRememberedValue55 = gapComposer6.rememberedValue();
                                                if (objRememberedValue55 == obj48) {
                                                    objRememberedValue55 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 13);
                                                    gapComposer6.updateRememberedValue(objRememberedValue55);
                                                }
                                                ExitTransitionImpl exitTransitionImplPlus = EnterExitTransitionKt.slideOutVertically$default(1, (Function1) objRememberedValue55).plus(EnterExitTransitionKt.fadeOut$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3));
                                                final State state2 = mutableStateCollectAsStateWithLifecycle3;
                                                MutableState mutableState51 = mutableState23;
                                                MutableState mutableState52 = mutableState22;
                                                CrossfadeKt.AnimatedVisibility(zBooleanValue3, null, enterTransitionImplPlus2, exitTransitionImplPlus, null, Expect_jvmKt.rememberComposableLambda(-1379633025, new QueueMenuKt$$ExternalSyntheticLambda12(mutableState34, (Object) list6, (Object) state2, (Object) snapshotStateList4, (Object) mutableState51, (Object) mutableState52, (byte) 1), gapComposer6), gapComposer6, 200064, 18);
                                                gapComposer6.end(true);
                                                mutableState35 = mutableState21;
                                                if (((Boolean) mutableState35.getValue()).booleanValue()) {
                                                    gapComposer6.startReplaceGroup(1198675447);
                                                    gapComposer6.end(false);
                                                } else {
                                                    gapComposer6.startReplaceGroup(1197929711);
                                                    Object objRememberedValue60 = gapComposer6.rememberedValue();
                                                    if (objRememberedValue60 == obj48) {
                                                        objRememberedValue60 = new CachedItem$$ExternalSyntheticLambda0((byte) 29);
                                                        gapComposer6.updateRememberedValue(objRememberedValue60);
                                                    }
                                                    AlertDialogKt.BasicAlertDialog((Function0) objRememberedValue60, null, null, DialogKt.f15lambda$1292083341, gapComposer6, 3078, 6);
                                                    gapComposer6.end(false);
                                                }
                                                zBooleanValue2 = ((Boolean) mutableState52.getValue()).booleanValue();
                                                Context context11 = context4;
                                                str9 = strStringResource2;
                                                mutableState36 = mutableState24;
                                                if (zBooleanValue2 || ((Triple) mutableState51.getValue()) == null) {
                                                    str10 = str9;
                                                    mutableState37 = mutableState36;
                                                    gapComposer6.startReplaceGroup(1204676055);
                                                    gapComposer6.end(false);
                                                } else {
                                                    gapComposer6.startReplaceGroup(1198918704);
                                                    Triple triple = (Triple) mutableState51.getValue();
                                                    triple.getClass();
                                                    String str13 = (String) triple.first;
                                                    String str14 = (String) triple.second;
                                                    String str15 = (String) triple.third;
                                                    Object objRememberedValue61 = gapComposer6.rememberedValue();
                                                    if (objRememberedValue61 == obj48) {
                                                        objRememberedValue61 = new MainActivity$$ExternalSyntheticLambda29(mutableState52, (byte) 18);
                                                        gapComposer6.updateRememberedValue(objRememberedValue61);
                                                    }
                                                    str10 = str9;
                                                    mutableState37 = mutableState36;
                                                    AlertDialogKt.BasicAlertDialog((Function0) objRememberedValue61, null, null, Expect_jvmKt.rememberComposableLambda(1965767378, new NavHostKt$$ExternalSyntheticLambda13(state2, str13, str14, str15, context11, str10, mutableState52, mutableState51, mutableState36), gapComposer6), gapComposer6, 3078, 6);
                                                    gapComposer6.end(false);
                                                }
                                                if (((Boolean) mutableState37.getValue()).booleanValue() || ((Triple) mutableState51.getValue()) == null) {
                                                    gapComposer6.startReplaceGroup(1220142327);
                                                    gapComposer6.end(false);
                                                } else {
                                                    gapComposer6.startReplaceGroup(1205220880);
                                                    Triple triple2 = (Triple) mutableState51.getValue();
                                                    triple2.getClass();
                                                    final String str16 = (String) triple2.first;
                                                    final String str17 = (String) triple2.second;
                                                    final String str18 = (String) triple2.third;
                                                    MediaMetadata mediaMetadata = (MediaMetadata) state2.getValue();
                                                    String str19 = mediaMetadata != null ? mediaMetadata.thumbnailUrl : null;
                                                    Object objRememberedValue62 = gapComposer6.rememberedValue();
                                                    if (objRememberedValue62 == obj48) {
                                                        objRememberedValue62 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer6);
                                                    }
                                                    final SnapshotStateList snapshotStateList5 = (SnapshotStateList) objRememberedValue62;
                                                    Object objRememberedValue63 = gapComposer6.rememberedValue();
                                                    if (objRememberedValue63 == obj48) {
                                                        objRememberedValue63 = Stack.mutableStateOf$default(LyricsBackgroundStyle.SOLID);
                                                        gapComposer6.updateRememberedValue(objRememberedValue63);
                                                    }
                                                    final MutableState mutableState53 = (MutableState) objRememberedValue63;
                                                    final LazyWindowInfo lazyWindowInfo = (LazyWindowInfo) windowInfo;
                                                    float fM802getWidthD9Ej5fM = (((((DpSize.m802getWidthD9Ej5fM(lazyWindowInfo.m714getContainerDpSizeMYxV2XQ()) * 0.9f) + CropImageView.DEFAULT_ASPECT_RATIO) - 40.0f) + CropImageView.DEFAULT_ASPECT_RATIO) - 56.0f) + CropImageView.DEFAULT_ASPECT_RATIO;
                                                    int iOrdinal = ((LyricsPosition) mutableState41.getValue()).ordinal();
                                                    if (iOrdinal == 0) {
                                                        i12 = 1;
                                                    } else if (iOrdinal != 1) {
                                                        i12 = 2;
                                                        if (iOrdinal != 2) {
                                                            PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                            return null;
                                                        }
                                                    } else {
                                                        i13 = 3;
                                                        final MutableState mutableState54 = mutableState26;
                                                        TextStyle textStyle = new TextStyle(((Color) mutableState54.getValue()).value, 0L, FontWeight.Bold, null, null, 0L, i13, 0L, null, null, 16744442);
                                                        TextMeasurer textMeasurerRememberTextMeasurer = TextRangeKt.rememberTextMeasurer(gapComposer6);
                                                        long sp = IntMath.getSp(50);
                                                        long sp2 = IntMath.getSp(22);
                                                        final Density density2 = density;
                                                        MenuKt.m1498rememberAdjustedFontSizeQZzena4(str16, fM802getWidthD9Ej5fM, 178.0f, density2, sp, sp2, textStyle, textMeasurerRememberTextMeasurer, gapComposer6, 221568);
                                                        zChanged12 = gapComposer6.changed(str19) | gapComposer6.changedInstance(context11);
                                                        objRememberedValue56 = gapComposer6.rememberedValue();
                                                        if (!zChanged12 || objRememberedValue56 == obj48) {
                                                            String str20 = str19;
                                                            context10 = context11;
                                                            objRememberedValue56 = new OriginalLyricsKt$OriginalLyrics$13$9$1(str20, context10, snapshotStateList5, continuation3, (byte) 0);
                                                            str11 = str20;
                                                            gapComposer6.updateRememberedValue(objRememberedValue56);
                                                        } else {
                                                            str11 = str19;
                                                            context10 = context11;
                                                        }
                                                        Stack.LaunchedEffect(gapComposer6, str11, (Function2) objRememberedValue56);
                                                        objRememberedValue57 = gapComposer6.rememberedValue();
                                                        if (objRememberedValue57 == obj48) {
                                                            objRememberedValue57 = new MainActivity$$ExternalSyntheticLambda29(mutableState37, (byte) 19);
                                                            gapComposer6.updateRememberedValue(objRememberedValue57);
                                                        }
                                                        Function0 function07 = (Function0) objRememberedValue57;
                                                        final String str21 = strStringResource3;
                                                        final MutableState mutableState55 = mutableState25;
                                                        final MutableState mutableState56 = mutableState27;
                                                        final MutableState mutableState57 = mutableState37;
                                                        final String str22 = str11;
                                                        final Context context12 = context10;
                                                        final MutableState mutableState58 = mutableState41;
                                                        final CoroutineScope coroutineScope10 = coroutineScope9;
                                                        final String str23 = str10;
                                                        AlertDialogKt.BasicAlertDialog(function07, null, null, Expect_jvmKt.rememberComposableLambda(928650801, new Function2() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda20
                                                            @Override // kotlin.jvm.functions.Function2
                                                            public final Object invoke(Object obj50, Object obj51) {
                                                                Composer composer3 = (Composer) obj50;
                                                                int iIntValue2 = ((Integer) obj51).intValue();
                                                                GapComposer gapComposer10 = (GapComposer) composer3;
                                                                if (gapComposer10.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                                    RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(20.0f);
                                                                    Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), 20.0f);
                                                                    final CoroutineScope coroutineScope11 = coroutineScope10;
                                                                    final WindowInfo windowInfo2 = lazyWindowInfo;
                                                                    final Context context13 = context12;
                                                                    final String str24 = str22;
                                                                    final String str25 = str17;
                                                                    final String str26 = str18;
                                                                    final String str27 = str16;
                                                                    final Density density3 = density2;
                                                                    final MutableState mutableState59 = mutableState58;
                                                                    final String str28 = str23;
                                                                    final String str29 = str21;
                                                                    final MutableState mutableState60 = mutableState53;
                                                                    final int i14 = i13;
                                                                    final State state3 = state2;
                                                                    final MutableState mutableState61 = mutableState55;
                                                                    final MutableState mutableState62 = mutableState54;
                                                                    final MutableState mutableState63 = mutableState56;
                                                                    final SnapshotStateList snapshotStateList6 = snapshotStateList5;
                                                                    final MutableState mutableState64 = mutableState57;
                                                                    final MutableState mutableState65 = mutableState35;
                                                                    CardKt.Card(modifierM135padding3ABfNKs, roundedCornerShapeM185RoundedCornerShape0680j_42, null, null, null, Expect_jvmKt.rememberComposableLambda(-1067125633, new Function3() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda29
                                                                        /* JADX WARN: Multi-variable type inference failed */
                                                                        @Override // kotlin.jvm.functions.Function3
                                                                        public final Object invoke(Object obj52, Object obj53, Object obj54) {
                                                                            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3;
                                                                            final MutableState mutableState66;
                                                                            NeverEqualPolicy neverEqualPolicy4;
                                                                            final MutableState mutableState67;
                                                                            MutableState mutableState68;
                                                                            MutableState mutableState69;
                                                                            String str30;
                                                                            MutableState mutableState70;
                                                                            int i15;
                                                                            long j4;
                                                                            MutableState mutableState71;
                                                                            int i16;
                                                                            long j5;
                                                                            MutableState mutableState72;
                                                                            boolean z21;
                                                                            int i17;
                                                                            long j6;
                                                                            boolean z22;
                                                                            int i18;
                                                                            int i19;
                                                                            Composer composer4 = (Composer) obj53;
                                                                            int iIntValue3 = ((Integer) obj54).intValue();
                                                                            BiasAlignment.Vertical vertical = Alignment.Companion.Top;
                                                                            ((ColumnScopeInstance) obj52).getClass();
                                                                            int i20 = 1;
                                                                            GapComposer gapComposer11 = (GapComposer) composer4;
                                                                            if (gapComposer11.shouldExecute(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                                                BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                                                                                ScrollState scrollStateRememberScrollState = ImageKt.rememberScrollState(gapComposer11);
                                                                                Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                                                                Modifier modifierM135padding3ABfNKs2 = OffsetKt.m135padding3ABfNKs(ImageKt.scroll$default(companion2, scrollStateRememberScrollState, true), 20.0f);
                                                                                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, horizontal, gapComposer11, 48);
                                                                                int iHashCode4 = Long.hashCode(gapComposer11.compositeKeyHashCode);
                                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = gapComposer11.currentCompositionLocalScope();
                                                                                Modifier modifierMaterializeModifier4 = ZIndexModifierKt.materializeModifier(gapComposer11, modifierM135padding3ABfNKs2);
                                                                                ComposeUiNode.Companion.getClass();
                                                                                gapComposer11.startReusableNode();
                                                                                boolean z23 = gapComposer11.inserting;
                                                                                TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = LayoutNode.Constructor;
                                                                                if (z23) {
                                                                                    gapComposer11.createNode(textKt$$ExternalSyntheticLambda32);
                                                                                } else {
                                                                                    gapComposer11.useNode();
                                                                                }
                                                                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda015 = ComposeUiNode.Companion.SetMeasurePolicy;
                                                                                Stack.m390setimpl(gapComposer11, columnMeasurePolicy, updater$$ExternalSyntheticLambda015);
                                                                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda016 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                                                                Stack.m390setimpl(gapComposer11, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, updater$$ExternalSyntheticLambda016);
                                                                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda017 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode4, gapComposer11, updater$$ExternalSyntheticLambda017, gapComposer11);
                                                                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda018 = ComposeUiNode.Companion.SetModifier;
                                                                                Stack.m390setimpl(gapComposer11, modifierMaterializeModifier4, updater$$ExternalSyntheticLambda018);
                                                                                String strStringResource5 = MathKt.stringResource(R.string.customize_colors, gapComposer11);
                                                                                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = MaterialThemeKt._localMaterialTheme;
                                                                                TextKt.m352TextNvy7gAk(strStringResource5, SizeKt.fillMaxWidth(companion2, 1.0f), 0L, 0L, null, null, null, 0L, new TextAlign(3), 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer11.consume(staticProvidableCompositionLocal2)).typography.headlineSmall, gapComposer11, 48, 0, 130044);
                                                                                TextKt.m352TextNvy7gAk(Format$$ExternalSyntheticOutline0.m$1(companion2, 12.0f, gapComposer11, R.string.player_background_style, gapComposer11), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer11.consume(staticProvidableCompositionLocal2)).typography.titleMedium, gapComposer11, 0, 0, 131070);
                                                                                GapComposer gapComposer12 = gapComposer11;
                                                                                Arrangement$SpacedAligned arrangement$SpacedAligned = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                Modifier modifierM137paddingVpY3zN4$default = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$SpacedAligned, vertical, gapComposer12, 6);
                                                                                int iHashCode5 = Long.hashCode(gapComposer12.compositeKeyHashCode);
                                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = gapComposer12.currentCompositionLocalScope();
                                                                                Modifier modifierMaterializeModifier5 = ZIndexModifierKt.materializeModifier(gapComposer12, modifierM137paddingVpY3zN4$default);
                                                                                gapComposer12.startReusableNode();
                                                                                if (gapComposer12.inserting) {
                                                                                    textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                                                                                    gapComposer12.createNode(textKt$$ExternalSyntheticLambda3);
                                                                                } else {
                                                                                    textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                                                                                    gapComposer12.useNode();
                                                                                }
                                                                                Stack.m390setimpl(gapComposer12, rowMeasurePolicy, updater$$ExternalSyntheticLambda015);
                                                                                Stack.m390setimpl(gapComposer12, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, updater$$ExternalSyntheticLambda016);
                                                                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode5, gapComposer12, updater$$ExternalSyntheticLambda017, gapComposer12);
                                                                                Stack.m390setimpl(gapComposer12, modifierMaterializeModifier5, updater$$ExternalSyntheticLambda018);
                                                                                gapComposer12.startReplaceGroup(1511231925);
                                                                                Iterator it2 = LyricsBackgroundStyle.$ENTRIES.iterator();
                                                                                while (true) {
                                                                                    boolean zHasNext = it2.hasNext();
                                                                                    MutableState mutableState73 = mutableState60;
                                                                                    NeverEqualPolicy neverEqualPolicy5 = Composer.Companion.Empty;
                                                                                    if (zHasNext) {
                                                                                        LyricsBackgroundStyle lyricsBackgroundStyle = (LyricsBackgroundStyle) it2.next();
                                                                                        int iOrdinal2 = lyricsBackgroundStyle.ordinal();
                                                                                        if (iOrdinal2 == 0) {
                                                                                            z22 = false;
                                                                                            i18 = 907477373;
                                                                                            i19 = R.string.player_background_solid;
                                                                                        } else if (iOrdinal2 == i20) {
                                                                                            z22 = false;
                                                                                            i18 = 907481180;
                                                                                            i19 = R.string.player_background_blur;
                                                                                        } else {
                                                                                            if (iOrdinal2 != 2) {
                                                                                                throw Format$$ExternalSyntheticOutline0.m(gapComposer12, 907474971, false);
                                                                                            }
                                                                                            i18 = 907485070;
                                                                                            i19 = R.string.gradient;
                                                                                            z22 = false;
                                                                                        }
                                                                                        String strM = Format$$ExternalSyntheticOutline0.m(gapComposer12, i18, i19, gapComposer12, z22);
                                                                                        int i21 = ((LyricsBackgroundStyle) mutableState73.getValue()) == lyricsBackgroundStyle ? i20 : 0;
                                                                                        boolean zChanged27 = gapComposer12.changed(lyricsBackgroundStyle.ordinal());
                                                                                        Object objRememberedValue64 = gapComposer12.rememberedValue();
                                                                                        if (zChanged27 || objRememberedValue64 == neverEqualPolicy5) {
                                                                                            objRememberedValue64 = new OriginalLyricsKt$$ExternalSyntheticLambda38(lyricsBackgroundStyle, mutableState73, (byte) 0);
                                                                                            gapComposer12.updateRememberedValue(objRememberedValue64);
                                                                                        }
                                                                                        GapComposer gapComposer13 = gapComposer12;
                                                                                        ChipKt.FilterChip(i21, (Function0) objRememberedValue64, Expect_jvmKt.rememberComposableLambda(-183391206, new MainActivity$$ExternalSyntheticLambda6(strM, (byte) 14), gapComposer12), null, false, null, null, null, null, null, null, null, gapComposer13, 384, 0, 16376);
                                                                                        textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda3;
                                                                                        gapComposer12 = gapComposer13;
                                                                                        vertical = vertical;
                                                                                        i20 = 1;
                                                                                    } else {
                                                                                        BiasAlignment.Vertical vertical2 = vertical;
                                                                                        TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda33 = textKt$$ExternalSyntheticLambda3;
                                                                                        gapComposer12.end(false);
                                                                                        gapComposer12.end(true);
                                                                                        Modifier modifierClip = ClipKt.clip(OffsetKt.m135padding3ABfNKs(SizeKt.fillMaxWidth(companion2, 1.0f).then(new AspectRatioElement(1.0f)), 8.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f));
                                                                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                                                                        int iHashCode6 = Long.hashCode(gapComposer12.compositeKeyHashCode);
                                                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = gapComposer12.currentCompositionLocalScope();
                                                                                        Modifier modifierMaterializeModifier6 = ZIndexModifierKt.materializeModifier(gapComposer12, modifierClip);
                                                                                        ComposeUiNode.Companion.getClass();
                                                                                        gapComposer12.startReusableNode();
                                                                                        if (gapComposer12.inserting) {
                                                                                            gapComposer12.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                        } else {
                                                                                            gapComposer12.useNode();
                                                                                        }
                                                                                        Stack.m390setimpl(gapComposer12, measurePolicyMaybeCachedBoxMeasurePolicy4, updater$$ExternalSyntheticLambda015);
                                                                                        Stack.m390setimpl(gapComposer12, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, updater$$ExternalSyntheticLambda016);
                                                                                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode6, gapComposer12, updater$$ExternalSyntheticLambda017, gapComposer12);
                                                                                        Stack.m390setimpl(gapComposer12, modifierMaterializeModifier6, updater$$ExternalSyntheticLambda018);
                                                                                        gapComposer12.startReplaceGroup(-1302039282);
                                                                                        MediaMetadata mediaMetadata2 = (MediaMetadata) state3.getValue();
                                                                                        String str31 = str27;
                                                                                        MutableState mutableState74 = mutableState61;
                                                                                        MutableState mutableState75 = mutableState62;
                                                                                        MutableState mutableState76 = mutableState63;
                                                                                        if (mediaMetadata2 == null) {
                                                                                            gapComposer12.end(false);
                                                                                            mutableState66 = mutableState73;
                                                                                            neverEqualPolicy4 = neverEqualPolicy5;
                                                                                            str30 = str31;
                                                                                            mutableState67 = mutableState74;
                                                                                            mutableState68 = mutableState75;
                                                                                            mutableState69 = mutableState76;
                                                                                        } else {
                                                                                            Color color = (Color) mutableState74.getValue();
                                                                                            GapComposer gapComposer14 = gapComposer12;
                                                                                            long j7 = color.value;
                                                                                            LyricsBackgroundStyle lyricsBackgroundStyle2 = (LyricsBackgroundStyle) mutableState73.getValue();
                                                                                            Color color2 = (Color) mutableState75.getValue();
                                                                                            mutableState66 = mutableState73;
                                                                                            long j8 = color2.value;
                                                                                            Color color3 = (Color) mutableState76.getValue();
                                                                                            long j9 = color3.value;
                                                                                            neverEqualPolicy4 = neverEqualPolicy5;
                                                                                            mutableState67 = mutableState74;
                                                                                            mutableState68 = mutableState75;
                                                                                            mutableState69 = mutableState76;
                                                                                            MenuKt.m1485LyricsImageCardlt3F8c8(str31, mediaMetadata2, false, color, lyricsBackgroundStyle2, color2, color3, i14, gapComposer14, 0, 4);
                                                                                            str30 = str31;
                                                                                            gapComposer12 = gapComposer14;
                                                                                            gapComposer12.end(false);
                                                                                        }
                                                                                        gapComposer12.end(true);
                                                                                        OffsetKt.Spacer(gapComposer12, SizeKt.m145height3ABfNKs(companion2, 18.0f));
                                                                                        GapComposer gapComposer15 = gapComposer12;
                                                                                        final String str32 = str30;
                                                                                        TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.background_color, gapComposer12), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer12.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer15, 0, 0, 131070);
                                                                                        Arrangement$SpacedAligned arrangement$SpacedAligned2 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                        Modifier modifierM137paddingVpY3zN4$default2 = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                        BiasAlignment.Vertical vertical3 = vertical2;
                                                                                        RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned2, vertical3, gapComposer15, 6);
                                                                                        int iHashCode7 = Long.hashCode(gapComposer15.compositeKeyHashCode);
                                                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = gapComposer15.currentCompositionLocalScope();
                                                                                        Modifier modifierMaterializeModifier7 = ZIndexModifierKt.materializeModifier(gapComposer15, modifierM137paddingVpY3zN4$default2);
                                                                                        gapComposer15.startReusableNode();
                                                                                        if (gapComposer15.inserting) {
                                                                                            gapComposer15.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                        } else {
                                                                                            gapComposer15.useNode();
                                                                                        }
                                                                                        Stack.m390setimpl(gapComposer15, rowMeasurePolicy2, updater$$ExternalSyntheticLambda015);
                                                                                        Stack.m390setimpl(gapComposer15, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, updater$$ExternalSyntheticLambda016);
                                                                                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode7, gapComposer15, updater$$ExternalSyntheticLambda017, gapComposer15);
                                                                                        Stack.m390setimpl(gapComposer15, modifierMaterializeModifier7, updater$$ExternalSyntheticLambda018);
                                                                                        gapComposer15.startReplaceGroup(-968764095);
                                                                                        List listListOf = CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(-61884757838921728L), new Color(-66971175938424832L), new Color(-4294967296L), new Color(-72057594037927936L), new Color(-2825792128024576L)});
                                                                                        SnapshotStateList snapshotStateList7 = snapshotStateList6;
                                                                                        Iterator it3 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) listListOf, (Collection) snapshotStateList7))), 8).iterator();
                                                                                        while (it3.hasNext()) {
                                                                                            long j10 = ((Color) it3.next()).value;
                                                                                            Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion2, 32.0f), j10, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                                                                            boolean zChanged28 = gapComposer15.changed(j10);
                                                                                            Object objRememberedValue65 = gapComposer15.rememberedValue();
                                                                                            if (zChanged28 || objRememberedValue65 == neverEqualPolicy4) {
                                                                                                mutableState72 = mutableState67;
                                                                                                z21 = false;
                                                                                                objRememberedValue65 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j10, mutableState72, (byte) 0);
                                                                                                gapComposer15.updateRememberedValue(objRememberedValue65);
                                                                                            } else {
                                                                                                mutableState72 = mutableState67;
                                                                                                z21 = false;
                                                                                            }
                                                                                            Iterator it4 = it3;
                                                                                            BiasAlignment.Vertical vertical4 = vertical3;
                                                                                            Modifier modifierM46clickableoSLSa3U$default = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU, z21, null, (Function0) objRememberedValue65, 15);
                                                                                            if (ULong.m1869equalsimpl0(((Color) mutableState72.getValue()).value, j10)) {
                                                                                                gapComposer15.startReplaceGroup(2144558711);
                                                                                                j6 = ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                                                                                i17 = 0;
                                                                                                gapComposer15.end(false);
                                                                                            } else {
                                                                                                i17 = 0;
                                                                                                gapComposer15.startReplaceGroup(2144700071);
                                                                                                gapComposer15.end(false);
                                                                                                j6 = 0;
                                                                                            }
                                                                                            BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default, 2.0f, j6, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer15, i17);
                                                                                            mutableState67 = mutableState72;
                                                                                            vertical3 = vertical4;
                                                                                            it3 = it4;
                                                                                        }
                                                                                        BiasAlignment.Vertical vertical5 = vertical3;
                                                                                        gapComposer15.end(false);
                                                                                        gapComposer15.end(true);
                                                                                        TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.text_color, gapComposer15), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer15, 0, 0, 131070);
                                                                                        Arrangement$SpacedAligned arrangement$SpacedAligned3 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                        Modifier modifierM137paddingVpY3zN4$default3 = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                        RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned3, vertical5, gapComposer15, 6);
                                                                                        int iHashCode8 = Long.hashCode(gapComposer15.compositeKeyHashCode);
                                                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = gapComposer15.currentCompositionLocalScope();
                                                                                        Modifier modifierMaterializeModifier8 = ZIndexModifierKt.materializeModifier(gapComposer15, modifierM137paddingVpY3zN4$default3);
                                                                                        ComposeUiNode.Companion.getClass();
                                                                                        gapComposer15.startReusableNode();
                                                                                        if (gapComposer15.inserting) {
                                                                                            gapComposer15.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                        } else {
                                                                                            gapComposer15.useNode();
                                                                                        }
                                                                                        Stack.m390setimpl(gapComposer15, rowMeasurePolicy3, updater$$ExternalSyntheticLambda015);
                                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda019 = updater$$ExternalSyntheticLambda016;
                                                                                        Stack.m390setimpl(gapComposer15, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, updater$$ExternalSyntheticLambda019);
                                                                                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode8, gapComposer15, updater$$ExternalSyntheticLambda017, gapComposer15);
                                                                                        Stack.m390setimpl(gapComposer15, modifierMaterializeModifier8, updater$$ExternalSyntheticLambda018);
                                                                                        gapComposer15.startReplaceGroup(858722623);
                                                                                        Iterator it5 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(-4294967296L), new Color(-72057594037927936L), new Color(-63691049284927488L)}), (Collection) snapshotStateList7))), 8).iterator();
                                                                                        while (it5.hasNext()) {
                                                                                            long j11 = ((Color) it5.next()).value;
                                                                                            Modifier modifierM39backgroundbw27NRU2 = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion2, 32.0f), j11, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                                                                            boolean zChanged29 = gapComposer15.changed(j11);
                                                                                            Object objRememberedValue66 = gapComposer15.rememberedValue();
                                                                                            if (zChanged29 || objRememberedValue66 == neverEqualPolicy4) {
                                                                                                mutableState71 = mutableState68;
                                                                                                objRememberedValue66 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j11, mutableState71, (byte) 4);
                                                                                                gapComposer15.updateRememberedValue(objRememberedValue66);
                                                                                            } else {
                                                                                                mutableState71 = mutableState68;
                                                                                            }
                                                                                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda020 = updater$$ExternalSyntheticLambda019;
                                                                                            Iterator it6 = it5;
                                                                                            Modifier modifierM46clickableoSLSa3U$default2 = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU2, false, null, (Function0) objRememberedValue66, 15);
                                                                                            if (ULong.m1869equalsimpl0(((Color) mutableState71.getValue()).value, j11)) {
                                                                                                gapComposer15.startReplaceGroup(-458629208);
                                                                                                j5 = ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                                                                                i16 = 0;
                                                                                                gapComposer15.end(false);
                                                                                            } else {
                                                                                                i16 = 0;
                                                                                                gapComposer15.startReplaceGroup(-458628596);
                                                                                                gapComposer15.end(false);
                                                                                                j5 = 0;
                                                                                            }
                                                                                            BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default2, 2.0f, j5, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer15, i16);
                                                                                            mutableState68 = mutableState71;
                                                                                            updater$$ExternalSyntheticLambda019 = updater$$ExternalSyntheticLambda020;
                                                                                            it5 = it6;
                                                                                        }
                                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda021 = updater$$ExternalSyntheticLambda019;
                                                                                        gapComposer15.end(false);
                                                                                        gapComposer15.end(true);
                                                                                        TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.secondary_text_color, gapComposer15), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer15, 0, 0, 131070);
                                                                                        Arrangement$SpacedAligned arrangement$SpacedAligned4 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                        Modifier modifierM137paddingVpY3zN4$default4 = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                        RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned4, vertical5, gapComposer15, 6);
                                                                                        int iHashCode9 = Long.hashCode(gapComposer15.compositeKeyHashCode);
                                                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope9 = gapComposer15.currentCompositionLocalScope();
                                                                                        Modifier modifierMaterializeModifier9 = ZIndexModifierKt.materializeModifier(gapComposer15, modifierM137paddingVpY3zN4$default4);
                                                                                        ComposeUiNode.Companion.getClass();
                                                                                        gapComposer15.startReusableNode();
                                                                                        if (gapComposer15.inserting) {
                                                                                            gapComposer15.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                        } else {
                                                                                            gapComposer15.useNode();
                                                                                        }
                                                                                        Stack.m390setimpl(gapComposer15, rowMeasurePolicy4, updater$$ExternalSyntheticLambda015);
                                                                                        Stack.m390setimpl(gapComposer15, persistentCompositionLocalHashMapCurrentCompositionLocalScope9, updater$$ExternalSyntheticLambda021);
                                                                                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode9, gapComposer15, updater$$ExternalSyntheticLambda017, gapComposer15);
                                                                                        Stack.m390setimpl(gapComposer15, modifierMaterializeModifier9, updater$$ExternalSyntheticLambda018);
                                                                                        gapComposer15.startReplaceGroup(-1608739995);
                                                                                        ArrayList arrayList12 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList7, 10));
                                                                                        ListIterator listIterator = snapshotStateList7.listIterator();
                                                                                        while (true) {
                                                                                            StateListIterator stateListIterator = (StateListIterator) listIterator;
                                                                                            if (!stateListIterator.hasNext()) {
                                                                                                break;
                                                                                            }
                                                                                            long j12 = ((Color) stateListIterator.next()).value;
                                                                                            arrayList12.add(new Color(ColorKt.Color(Color.m485getRedimpl(j12), Color.m484getGreenimpl(j12), Color.m482getBlueimpl(j12), 0.7f, Color.m483getColorSpaceimpl(j12))));
                                                                                        }
                                                                                        Iterator it7 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.7f, Color.m483getColorSpaceimpl(-4294967296L))), new Color(ColorKt.Color(Color.m485getRedimpl(-72057594037927936L), Color.m484getGreenimpl(-72057594037927936L), Color.m482getBlueimpl(-72057594037927936L), 0.7f, Color.m483getColorSpaceimpl(-72057594037927936L))), new Color(-63691049284927488L)}), (Collection) arrayList12))), 8).iterator();
                                                                                        while (it7.hasNext()) {
                                                                                            long j13 = ((Color) it7.next()).value;
                                                                                            Modifier modifierM39backgroundbw27NRU3 = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion2, 32.0f), j13, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                                                                            boolean zChanged30 = gapComposer15.changed(j13);
                                                                                            Object objRememberedValue67 = gapComposer15.rememberedValue();
                                                                                            if (zChanged30 || objRememberedValue67 == neverEqualPolicy4) {
                                                                                                mutableState70 = mutableState69;
                                                                                                objRememberedValue67 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j13, mutableState70, (byte) 5);
                                                                                                gapComposer15.updateRememberedValue(objRememberedValue67);
                                                                                            } else {
                                                                                                mutableState70 = mutableState69;
                                                                                            }
                                                                                            Modifier modifierM46clickableoSLSa3U$default3 = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU3, false, null, (Function0) objRememberedValue67, 15);
                                                                                            if (ULong.m1869equalsimpl0(((Color) mutableState70.getValue()).value, j13)) {
                                                                                                gapComposer15.startReplaceGroup(-514611911);
                                                                                                j4 = ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                                                                                i15 = 0;
                                                                                                gapComposer15.end(false);
                                                                                            } else {
                                                                                                i15 = 0;
                                                                                                gapComposer15.startReplaceGroup(-514470551);
                                                                                                gapComposer15.end(false);
                                                                                                j4 = 0;
                                                                                            }
                                                                                            BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default3, 2.0f, j4, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer15, i15);
                                                                                            mutableState69 = mutableState70;
                                                                                        }
                                                                                        final MutableState mutableState77 = mutableState69;
                                                                                        gapComposer15.end(false);
                                                                                        gapComposer15.end(true);
                                                                                        OffsetKt.Spacer(gapComposer15, SizeKt.m145height3ABfNKs(companion2, 12.0f));
                                                                                        final CoroutineScope coroutineScope12 = coroutineScope11;
                                                                                        boolean zChangedInstance8 = gapComposer15.changedInstance(coroutineScope12);
                                                                                        final WindowInfo windowInfo3 = windowInfo2;
                                                                                        boolean zChanged31 = zChangedInstance8 | gapComposer15.changed(windowInfo3);
                                                                                        final Context context14 = context13;
                                                                                        boolean zChangedInstance9 = zChanged31 | gapComposer15.changedInstance(context14);
                                                                                        final String str33 = str24;
                                                                                        boolean zChanged32 = zChangedInstance9 | gapComposer15.changed(str33);
                                                                                        final String str34 = str25;
                                                                                        boolean zChanged33 = zChanged32 | gapComposer15.changed(str34);
                                                                                        final String str35 = str26;
                                                                                        boolean zChanged34 = zChanged33 | gapComposer15.changed(str35) | gapComposer15.changed(str32);
                                                                                        final Density density4 = density3;
                                                                                        boolean zChanged35 = zChanged34 | gapComposer15.changed(density4);
                                                                                        final MutableState mutableState78 = mutableState59;
                                                                                        boolean zChanged36 = zChanged35 | gapComposer15.changed(mutableState78);
                                                                                        final String str36 = str28;
                                                                                        boolean zChanged37 = zChanged36 | gapComposer15.changed(str36);
                                                                                        final String str37 = str29;
                                                                                        boolean zChanged38 = zChanged37 | gapComposer15.changed(str37);
                                                                                        Object objRememberedValue68 = gapComposer15.rememberedValue();
                                                                                        if (zChanged38 || objRememberedValue68 == neverEqualPolicy4) {
                                                                                            final MutableState mutableState79 = mutableState64;
                                                                                            final MutableState mutableState80 = mutableState65;
                                                                                            final MutableState mutableState81 = mutableState68;
                                                                                            objRememberedValue68 = new Function0() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda43
                                                                                                @Override // kotlin.jvm.functions.Function0
                                                                                                public final Object invoke() {
                                                                                                    mutableState79.setValue(Boolean.FALSE);
                                                                                                    Boolean bool8 = Boolean.TRUE;
                                                                                                    MutableState mutableState82 = mutableState80;
                                                                                                    mutableState82.setValue(bool8);
                                                                                                    AwaitKt.launch$default(coroutineScope12, null, null, new OriginalLyricsKt$OriginalLyrics$13$11$1$1$6$1$1(windowInfo3, context14, str33, str34, str35, str32, density4, str36, str37, mutableState67, mutableState66, mutableState81, mutableState77, mutableState78, mutableState82, null), 3);
                                                                                                    return Unit.INSTANCE;
                                                                                                }
                                                                                            };
                                                                                            gapComposer15.updateRememberedValue(objRememberedValue68);
                                                                                        }
                                                                                        CardKt.Button((Function0) objRememberedValue68, SizeKt.fillMaxWidth(companion2, 1.0f), false, null, null, null, null, null, null, DialogKt.f32lambda$521944103, gapComposer15, 805306416, 508);
                                                                                        gapComposer15.end(true);
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                gapComposer11.skipToGroupEnd();
                                                                            }
                                                                            return Unit.INSTANCE;
                                                                        }
                                                                    }, gapComposer10), gapComposer10, 196614, 28);
                                                                } else {
                                                                    gapComposer10.skipToGroupEnd();
                                                                }
                                                                return Unit.INSTANCE;
                                                            }
                                                        }, gapComposer6), gapComposer6, 3078, 6);
                                                        gapComposer6.end(false);
                                                    }
                                                    i13 = i12;
                                                    final MutableState mutableState542 = mutableState26;
                                                    TextStyle textStyle2 = new TextStyle(((Color) mutableState542.getValue()).value, 0L, FontWeight.Bold, null, null, 0L, i13, 0L, null, null, 16744442);
                                                    TextMeasurer textMeasurerRememberTextMeasurer2 = TextRangeKt.rememberTextMeasurer(gapComposer6);
                                                    long sp3 = IntMath.getSp(50);
                                                    long sp22 = IntMath.getSp(22);
                                                    final Density density22 = density;
                                                    MenuKt.m1498rememberAdjustedFontSizeQZzena4(str16, fM802getWidthD9Ej5fM, 178.0f, density22, sp3, sp22, textStyle2, textMeasurerRememberTextMeasurer2, gapComposer6, 221568);
                                                    zChanged12 = gapComposer6.changed(str19) | gapComposer6.changedInstance(context11);
                                                    objRememberedValue56 = gapComposer6.rememberedValue();
                                                    if (zChanged12) {
                                                        String str202 = str19;
                                                        context10 = context11;
                                                        objRememberedValue56 = new OriginalLyricsKt$OriginalLyrics$13$9$1(str202, context10, snapshotStateList5, continuation3, (byte) 0);
                                                        str11 = str202;
                                                        gapComposer6.updateRememberedValue(objRememberedValue56);
                                                        Stack.LaunchedEffect(gapComposer6, str11, (Function2) objRememberedValue56);
                                                        objRememberedValue57 = gapComposer6.rememberedValue();
                                                        if (objRememberedValue57 == obj48) {
                                                        }
                                                        Function0 function072 = (Function0) objRememberedValue57;
                                                        final String str212 = strStringResource3;
                                                        final MutableState mutableState552 = mutableState25;
                                                        final MutableState mutableState562 = mutableState27;
                                                        final MutableState mutableState572 = mutableState37;
                                                        final String str222 = str11;
                                                        final Context context122 = context10;
                                                        final MutableState mutableState582 = mutableState41;
                                                        final CoroutineScope coroutineScope102 = coroutineScope9;
                                                        final String str232 = str10;
                                                        AlertDialogKt.BasicAlertDialog(function072, null, null, Expect_jvmKt.rememberComposableLambda(928650801, new Function2() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda20
                                                            @Override // kotlin.jvm.functions.Function2
                                                            public final Object invoke(Object obj50, Object obj51) {
                                                                Composer composer3 = (Composer) obj50;
                                                                int iIntValue2 = ((Integer) obj51).intValue();
                                                                GapComposer gapComposer10 = (GapComposer) composer3;
                                                                if (gapComposer10.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                                    RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(20.0f);
                                                                    Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), 20.0f);
                                                                    final CoroutineScope coroutineScope11 = coroutineScope102;
                                                                    final WindowInfo windowInfo2 = lazyWindowInfo;
                                                                    final Context context13 = context122;
                                                                    final String str24 = str222;
                                                                    final String str25 = str17;
                                                                    final String str26 = str18;
                                                                    final String str27 = str16;
                                                                    final Density density3 = density22;
                                                                    final MutableState mutableState59 = mutableState582;
                                                                    final String str28 = str232;
                                                                    final String str29 = str212;
                                                                    final MutableState mutableState60 = mutableState53;
                                                                    final int i14 = i13;
                                                                    final State state3 = state2;
                                                                    final MutableState mutableState61 = mutableState552;
                                                                    final MutableState mutableState62 = mutableState542;
                                                                    final MutableState mutableState63 = mutableState562;
                                                                    final SnapshotStateList snapshotStateList6 = snapshotStateList5;
                                                                    final MutableState mutableState64 = mutableState572;
                                                                    final MutableState mutableState65 = mutableState35;
                                                                    CardKt.Card(modifierM135padding3ABfNKs, roundedCornerShapeM185RoundedCornerShape0680j_42, null, null, null, Expect_jvmKt.rememberComposableLambda(-1067125633, new Function3() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda29
                                                                        /* JADX WARN: Multi-variable type inference failed */
                                                                        @Override // kotlin.jvm.functions.Function3
                                                                        public final Object invoke(Object obj52, Object obj53, Object obj54) {
                                                                            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3;
                                                                            final MutableState mutableState66;
                                                                            NeverEqualPolicy neverEqualPolicy4;
                                                                            final MutableState mutableState67;
                                                                            MutableState mutableState68;
                                                                            MutableState mutableState69;
                                                                            String str30;
                                                                            MutableState mutableState70;
                                                                            int i15;
                                                                            long j4;
                                                                            MutableState mutableState71;
                                                                            int i16;
                                                                            long j5;
                                                                            MutableState mutableState72;
                                                                            boolean z21;
                                                                            int i17;
                                                                            long j6;
                                                                            boolean z22;
                                                                            int i18;
                                                                            int i19;
                                                                            Composer composer4 = (Composer) obj53;
                                                                            int iIntValue3 = ((Integer) obj54).intValue();
                                                                            BiasAlignment.Vertical vertical = Alignment.Companion.Top;
                                                                            ((ColumnScopeInstance) obj52).getClass();
                                                                            int i20 = 1;
                                                                            GapComposer gapComposer11 = (GapComposer) composer4;
                                                                            if (gapComposer11.shouldExecute(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                                                BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                                                                                ScrollState scrollStateRememberScrollState = ImageKt.rememberScrollState(gapComposer11);
                                                                                Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                                                                Modifier modifierM135padding3ABfNKs2 = OffsetKt.m135padding3ABfNKs(ImageKt.scroll$default(companion2, scrollStateRememberScrollState, true), 20.0f);
                                                                                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, horizontal, gapComposer11, 48);
                                                                                int iHashCode4 = Long.hashCode(gapComposer11.compositeKeyHashCode);
                                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = gapComposer11.currentCompositionLocalScope();
                                                                                Modifier modifierMaterializeModifier4 = ZIndexModifierKt.materializeModifier(gapComposer11, modifierM135padding3ABfNKs2);
                                                                                ComposeUiNode.Companion.getClass();
                                                                                gapComposer11.startReusableNode();
                                                                                boolean z23 = gapComposer11.inserting;
                                                                                TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = LayoutNode.Constructor;
                                                                                if (z23) {
                                                                                    gapComposer11.createNode(textKt$$ExternalSyntheticLambda32);
                                                                                } else {
                                                                                    gapComposer11.useNode();
                                                                                }
                                                                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda015 = ComposeUiNode.Companion.SetMeasurePolicy;
                                                                                Stack.m390setimpl(gapComposer11, columnMeasurePolicy, updater$$ExternalSyntheticLambda015);
                                                                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda016 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                                                                Stack.m390setimpl(gapComposer11, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, updater$$ExternalSyntheticLambda016);
                                                                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda017 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode4, gapComposer11, updater$$ExternalSyntheticLambda017, gapComposer11);
                                                                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda018 = ComposeUiNode.Companion.SetModifier;
                                                                                Stack.m390setimpl(gapComposer11, modifierMaterializeModifier4, updater$$ExternalSyntheticLambda018);
                                                                                String strStringResource5 = MathKt.stringResource(R.string.customize_colors, gapComposer11);
                                                                                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = MaterialThemeKt._localMaterialTheme;
                                                                                TextKt.m352TextNvy7gAk(strStringResource5, SizeKt.fillMaxWidth(companion2, 1.0f), 0L, 0L, null, null, null, 0L, new TextAlign(3), 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer11.consume(staticProvidableCompositionLocal2)).typography.headlineSmall, gapComposer11, 48, 0, 130044);
                                                                                TextKt.m352TextNvy7gAk(Format$$ExternalSyntheticOutline0.m$1(companion2, 12.0f, gapComposer11, R.string.player_background_style, gapComposer11), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer11.consume(staticProvidableCompositionLocal2)).typography.titleMedium, gapComposer11, 0, 0, 131070);
                                                                                GapComposer gapComposer12 = gapComposer11;
                                                                                Arrangement$SpacedAligned arrangement$SpacedAligned = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                Modifier modifierM137paddingVpY3zN4$default = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$SpacedAligned, vertical, gapComposer12, 6);
                                                                                int iHashCode5 = Long.hashCode(gapComposer12.compositeKeyHashCode);
                                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = gapComposer12.currentCompositionLocalScope();
                                                                                Modifier modifierMaterializeModifier5 = ZIndexModifierKt.materializeModifier(gapComposer12, modifierM137paddingVpY3zN4$default);
                                                                                gapComposer12.startReusableNode();
                                                                                if (gapComposer12.inserting) {
                                                                                    textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                                                                                    gapComposer12.createNode(textKt$$ExternalSyntheticLambda3);
                                                                                } else {
                                                                                    textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                                                                                    gapComposer12.useNode();
                                                                                }
                                                                                Stack.m390setimpl(gapComposer12, rowMeasurePolicy, updater$$ExternalSyntheticLambda015);
                                                                                Stack.m390setimpl(gapComposer12, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, updater$$ExternalSyntheticLambda016);
                                                                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode5, gapComposer12, updater$$ExternalSyntheticLambda017, gapComposer12);
                                                                                Stack.m390setimpl(gapComposer12, modifierMaterializeModifier5, updater$$ExternalSyntheticLambda018);
                                                                                gapComposer12.startReplaceGroup(1511231925);
                                                                                Iterator it2 = LyricsBackgroundStyle.$ENTRIES.iterator();
                                                                                while (true) {
                                                                                    boolean zHasNext = it2.hasNext();
                                                                                    MutableState mutableState73 = mutableState60;
                                                                                    NeverEqualPolicy neverEqualPolicy5 = Composer.Companion.Empty;
                                                                                    if (zHasNext) {
                                                                                        LyricsBackgroundStyle lyricsBackgroundStyle = (LyricsBackgroundStyle) it2.next();
                                                                                        int iOrdinal2 = lyricsBackgroundStyle.ordinal();
                                                                                        if (iOrdinal2 == 0) {
                                                                                            z22 = false;
                                                                                            i18 = 907477373;
                                                                                            i19 = R.string.player_background_solid;
                                                                                        } else if (iOrdinal2 == i20) {
                                                                                            z22 = false;
                                                                                            i18 = 907481180;
                                                                                            i19 = R.string.player_background_blur;
                                                                                        } else {
                                                                                            if (iOrdinal2 != 2) {
                                                                                                throw Format$$ExternalSyntheticOutline0.m(gapComposer12, 907474971, false);
                                                                                            }
                                                                                            i18 = 907485070;
                                                                                            i19 = R.string.gradient;
                                                                                            z22 = false;
                                                                                        }
                                                                                        String strM = Format$$ExternalSyntheticOutline0.m(gapComposer12, i18, i19, gapComposer12, z22);
                                                                                        int i21 = ((LyricsBackgroundStyle) mutableState73.getValue()) == lyricsBackgroundStyle ? i20 : 0;
                                                                                        boolean zChanged27 = gapComposer12.changed(lyricsBackgroundStyle.ordinal());
                                                                                        Object objRememberedValue64 = gapComposer12.rememberedValue();
                                                                                        if (zChanged27 || objRememberedValue64 == neverEqualPolicy5) {
                                                                                            objRememberedValue64 = new OriginalLyricsKt$$ExternalSyntheticLambda38(lyricsBackgroundStyle, mutableState73, (byte) 0);
                                                                                            gapComposer12.updateRememberedValue(objRememberedValue64);
                                                                                        }
                                                                                        GapComposer gapComposer13 = gapComposer12;
                                                                                        ChipKt.FilterChip(i21, (Function0) objRememberedValue64, Expect_jvmKt.rememberComposableLambda(-183391206, new MainActivity$$ExternalSyntheticLambda6(strM, (byte) 14), gapComposer12), null, false, null, null, null, null, null, null, null, gapComposer13, 384, 0, 16376);
                                                                                        textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda3;
                                                                                        gapComposer12 = gapComposer13;
                                                                                        vertical = vertical;
                                                                                        i20 = 1;
                                                                                    } else {
                                                                                        BiasAlignment.Vertical vertical2 = vertical;
                                                                                        TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda33 = textKt$$ExternalSyntheticLambda3;
                                                                                        gapComposer12.end(false);
                                                                                        gapComposer12.end(true);
                                                                                        Modifier modifierClip = ClipKt.clip(OffsetKt.m135padding3ABfNKs(SizeKt.fillMaxWidth(companion2, 1.0f).then(new AspectRatioElement(1.0f)), 8.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f));
                                                                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                                                                        int iHashCode6 = Long.hashCode(gapComposer12.compositeKeyHashCode);
                                                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = gapComposer12.currentCompositionLocalScope();
                                                                                        Modifier modifierMaterializeModifier6 = ZIndexModifierKt.materializeModifier(gapComposer12, modifierClip);
                                                                                        ComposeUiNode.Companion.getClass();
                                                                                        gapComposer12.startReusableNode();
                                                                                        if (gapComposer12.inserting) {
                                                                                            gapComposer12.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                        } else {
                                                                                            gapComposer12.useNode();
                                                                                        }
                                                                                        Stack.m390setimpl(gapComposer12, measurePolicyMaybeCachedBoxMeasurePolicy4, updater$$ExternalSyntheticLambda015);
                                                                                        Stack.m390setimpl(gapComposer12, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, updater$$ExternalSyntheticLambda016);
                                                                                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode6, gapComposer12, updater$$ExternalSyntheticLambda017, gapComposer12);
                                                                                        Stack.m390setimpl(gapComposer12, modifierMaterializeModifier6, updater$$ExternalSyntheticLambda018);
                                                                                        gapComposer12.startReplaceGroup(-1302039282);
                                                                                        MediaMetadata mediaMetadata2 = (MediaMetadata) state3.getValue();
                                                                                        String str31 = str27;
                                                                                        MutableState mutableState74 = mutableState61;
                                                                                        MutableState mutableState75 = mutableState62;
                                                                                        MutableState mutableState76 = mutableState63;
                                                                                        if (mediaMetadata2 == null) {
                                                                                            gapComposer12.end(false);
                                                                                            mutableState66 = mutableState73;
                                                                                            neverEqualPolicy4 = neverEqualPolicy5;
                                                                                            str30 = str31;
                                                                                            mutableState67 = mutableState74;
                                                                                            mutableState68 = mutableState75;
                                                                                            mutableState69 = mutableState76;
                                                                                        } else {
                                                                                            Color color = (Color) mutableState74.getValue();
                                                                                            GapComposer gapComposer14 = gapComposer12;
                                                                                            long j7 = color.value;
                                                                                            LyricsBackgroundStyle lyricsBackgroundStyle2 = (LyricsBackgroundStyle) mutableState73.getValue();
                                                                                            Color color2 = (Color) mutableState75.getValue();
                                                                                            mutableState66 = mutableState73;
                                                                                            long j8 = color2.value;
                                                                                            Color color3 = (Color) mutableState76.getValue();
                                                                                            long j9 = color3.value;
                                                                                            neverEqualPolicy4 = neverEqualPolicy5;
                                                                                            mutableState67 = mutableState74;
                                                                                            mutableState68 = mutableState75;
                                                                                            mutableState69 = mutableState76;
                                                                                            MenuKt.m1485LyricsImageCardlt3F8c8(str31, mediaMetadata2, false, color, lyricsBackgroundStyle2, color2, color3, i14, gapComposer14, 0, 4);
                                                                                            str30 = str31;
                                                                                            gapComposer12 = gapComposer14;
                                                                                            gapComposer12.end(false);
                                                                                        }
                                                                                        gapComposer12.end(true);
                                                                                        OffsetKt.Spacer(gapComposer12, SizeKt.m145height3ABfNKs(companion2, 18.0f));
                                                                                        GapComposer gapComposer15 = gapComposer12;
                                                                                        final String str32 = str30;
                                                                                        TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.background_color, gapComposer12), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer12.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer15, 0, 0, 131070);
                                                                                        Arrangement$SpacedAligned arrangement$SpacedAligned2 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                        Modifier modifierM137paddingVpY3zN4$default2 = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                        BiasAlignment.Vertical vertical3 = vertical2;
                                                                                        RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned2, vertical3, gapComposer15, 6);
                                                                                        int iHashCode7 = Long.hashCode(gapComposer15.compositeKeyHashCode);
                                                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = gapComposer15.currentCompositionLocalScope();
                                                                                        Modifier modifierMaterializeModifier7 = ZIndexModifierKt.materializeModifier(gapComposer15, modifierM137paddingVpY3zN4$default2);
                                                                                        gapComposer15.startReusableNode();
                                                                                        if (gapComposer15.inserting) {
                                                                                            gapComposer15.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                        } else {
                                                                                            gapComposer15.useNode();
                                                                                        }
                                                                                        Stack.m390setimpl(gapComposer15, rowMeasurePolicy2, updater$$ExternalSyntheticLambda015);
                                                                                        Stack.m390setimpl(gapComposer15, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, updater$$ExternalSyntheticLambda016);
                                                                                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode7, gapComposer15, updater$$ExternalSyntheticLambda017, gapComposer15);
                                                                                        Stack.m390setimpl(gapComposer15, modifierMaterializeModifier7, updater$$ExternalSyntheticLambda018);
                                                                                        gapComposer15.startReplaceGroup(-968764095);
                                                                                        List listListOf = CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(-61884757838921728L), new Color(-66971175938424832L), new Color(-4294967296L), new Color(-72057594037927936L), new Color(-2825792128024576L)});
                                                                                        SnapshotStateList snapshotStateList7 = snapshotStateList6;
                                                                                        Iterator it3 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) listListOf, (Collection) snapshotStateList7))), 8).iterator();
                                                                                        while (it3.hasNext()) {
                                                                                            long j10 = ((Color) it3.next()).value;
                                                                                            Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion2, 32.0f), j10, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                                                                            boolean zChanged28 = gapComposer15.changed(j10);
                                                                                            Object objRememberedValue65 = gapComposer15.rememberedValue();
                                                                                            if (zChanged28 || objRememberedValue65 == neverEqualPolicy4) {
                                                                                                mutableState72 = mutableState67;
                                                                                                z21 = false;
                                                                                                objRememberedValue65 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j10, mutableState72, (byte) 0);
                                                                                                gapComposer15.updateRememberedValue(objRememberedValue65);
                                                                                            } else {
                                                                                                mutableState72 = mutableState67;
                                                                                                z21 = false;
                                                                                            }
                                                                                            Iterator it4 = it3;
                                                                                            BiasAlignment.Vertical vertical4 = vertical3;
                                                                                            Modifier modifierM46clickableoSLSa3U$default = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU, z21, null, (Function0) objRememberedValue65, 15);
                                                                                            if (ULong.m1869equalsimpl0(((Color) mutableState72.getValue()).value, j10)) {
                                                                                                gapComposer15.startReplaceGroup(2144558711);
                                                                                                j6 = ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                                                                                i17 = 0;
                                                                                                gapComposer15.end(false);
                                                                                            } else {
                                                                                                i17 = 0;
                                                                                                gapComposer15.startReplaceGroup(2144700071);
                                                                                                gapComposer15.end(false);
                                                                                                j6 = 0;
                                                                                            }
                                                                                            BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default, 2.0f, j6, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer15, i17);
                                                                                            mutableState67 = mutableState72;
                                                                                            vertical3 = vertical4;
                                                                                            it3 = it4;
                                                                                        }
                                                                                        BiasAlignment.Vertical vertical5 = vertical3;
                                                                                        gapComposer15.end(false);
                                                                                        gapComposer15.end(true);
                                                                                        TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.text_color, gapComposer15), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer15, 0, 0, 131070);
                                                                                        Arrangement$SpacedAligned arrangement$SpacedAligned3 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                        Modifier modifierM137paddingVpY3zN4$default3 = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                        RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned3, vertical5, gapComposer15, 6);
                                                                                        int iHashCode8 = Long.hashCode(gapComposer15.compositeKeyHashCode);
                                                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = gapComposer15.currentCompositionLocalScope();
                                                                                        Modifier modifierMaterializeModifier8 = ZIndexModifierKt.materializeModifier(gapComposer15, modifierM137paddingVpY3zN4$default3);
                                                                                        ComposeUiNode.Companion.getClass();
                                                                                        gapComposer15.startReusableNode();
                                                                                        if (gapComposer15.inserting) {
                                                                                            gapComposer15.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                        } else {
                                                                                            gapComposer15.useNode();
                                                                                        }
                                                                                        Stack.m390setimpl(gapComposer15, rowMeasurePolicy3, updater$$ExternalSyntheticLambda015);
                                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda019 = updater$$ExternalSyntheticLambda016;
                                                                                        Stack.m390setimpl(gapComposer15, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, updater$$ExternalSyntheticLambda019);
                                                                                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode8, gapComposer15, updater$$ExternalSyntheticLambda017, gapComposer15);
                                                                                        Stack.m390setimpl(gapComposer15, modifierMaterializeModifier8, updater$$ExternalSyntheticLambda018);
                                                                                        gapComposer15.startReplaceGroup(858722623);
                                                                                        Iterator it5 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(-4294967296L), new Color(-72057594037927936L), new Color(-63691049284927488L)}), (Collection) snapshotStateList7))), 8).iterator();
                                                                                        while (it5.hasNext()) {
                                                                                            long j11 = ((Color) it5.next()).value;
                                                                                            Modifier modifierM39backgroundbw27NRU2 = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion2, 32.0f), j11, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                                                                            boolean zChanged29 = gapComposer15.changed(j11);
                                                                                            Object objRememberedValue66 = gapComposer15.rememberedValue();
                                                                                            if (zChanged29 || objRememberedValue66 == neverEqualPolicy4) {
                                                                                                mutableState71 = mutableState68;
                                                                                                objRememberedValue66 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j11, mutableState71, (byte) 4);
                                                                                                gapComposer15.updateRememberedValue(objRememberedValue66);
                                                                                            } else {
                                                                                                mutableState71 = mutableState68;
                                                                                            }
                                                                                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda020 = updater$$ExternalSyntheticLambda019;
                                                                                            Iterator it6 = it5;
                                                                                            Modifier modifierM46clickableoSLSa3U$default2 = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU2, false, null, (Function0) objRememberedValue66, 15);
                                                                                            if (ULong.m1869equalsimpl0(((Color) mutableState71.getValue()).value, j11)) {
                                                                                                gapComposer15.startReplaceGroup(-458629208);
                                                                                                j5 = ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                                                                                i16 = 0;
                                                                                                gapComposer15.end(false);
                                                                                            } else {
                                                                                                i16 = 0;
                                                                                                gapComposer15.startReplaceGroup(-458628596);
                                                                                                gapComposer15.end(false);
                                                                                                j5 = 0;
                                                                                            }
                                                                                            BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default2, 2.0f, j5, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer15, i16);
                                                                                            mutableState68 = mutableState71;
                                                                                            updater$$ExternalSyntheticLambda019 = updater$$ExternalSyntheticLambda020;
                                                                                            it5 = it6;
                                                                                        }
                                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda021 = updater$$ExternalSyntheticLambda019;
                                                                                        gapComposer15.end(false);
                                                                                        gapComposer15.end(true);
                                                                                        TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.secondary_text_color, gapComposer15), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer15, 0, 0, 131070);
                                                                                        Arrangement$SpacedAligned arrangement$SpacedAligned4 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                        Modifier modifierM137paddingVpY3zN4$default4 = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                        RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned4, vertical5, gapComposer15, 6);
                                                                                        int iHashCode9 = Long.hashCode(gapComposer15.compositeKeyHashCode);
                                                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope9 = gapComposer15.currentCompositionLocalScope();
                                                                                        Modifier modifierMaterializeModifier9 = ZIndexModifierKt.materializeModifier(gapComposer15, modifierM137paddingVpY3zN4$default4);
                                                                                        ComposeUiNode.Companion.getClass();
                                                                                        gapComposer15.startReusableNode();
                                                                                        if (gapComposer15.inserting) {
                                                                                            gapComposer15.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                        } else {
                                                                                            gapComposer15.useNode();
                                                                                        }
                                                                                        Stack.m390setimpl(gapComposer15, rowMeasurePolicy4, updater$$ExternalSyntheticLambda015);
                                                                                        Stack.m390setimpl(gapComposer15, persistentCompositionLocalHashMapCurrentCompositionLocalScope9, updater$$ExternalSyntheticLambda021);
                                                                                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode9, gapComposer15, updater$$ExternalSyntheticLambda017, gapComposer15);
                                                                                        Stack.m390setimpl(gapComposer15, modifierMaterializeModifier9, updater$$ExternalSyntheticLambda018);
                                                                                        gapComposer15.startReplaceGroup(-1608739995);
                                                                                        ArrayList arrayList12 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList7, 10));
                                                                                        ListIterator listIterator = snapshotStateList7.listIterator();
                                                                                        while (true) {
                                                                                            StateListIterator stateListIterator = (StateListIterator) listIterator;
                                                                                            if (!stateListIterator.hasNext()) {
                                                                                                break;
                                                                                            }
                                                                                            long j12 = ((Color) stateListIterator.next()).value;
                                                                                            arrayList12.add(new Color(ColorKt.Color(Color.m485getRedimpl(j12), Color.m484getGreenimpl(j12), Color.m482getBlueimpl(j12), 0.7f, Color.m483getColorSpaceimpl(j12))));
                                                                                        }
                                                                                        Iterator it7 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.7f, Color.m483getColorSpaceimpl(-4294967296L))), new Color(ColorKt.Color(Color.m485getRedimpl(-72057594037927936L), Color.m484getGreenimpl(-72057594037927936L), Color.m482getBlueimpl(-72057594037927936L), 0.7f, Color.m483getColorSpaceimpl(-72057594037927936L))), new Color(-63691049284927488L)}), (Collection) arrayList12))), 8).iterator();
                                                                                        while (it7.hasNext()) {
                                                                                            long j13 = ((Color) it7.next()).value;
                                                                                            Modifier modifierM39backgroundbw27NRU3 = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion2, 32.0f), j13, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                                                                            boolean zChanged30 = gapComposer15.changed(j13);
                                                                                            Object objRememberedValue67 = gapComposer15.rememberedValue();
                                                                                            if (zChanged30 || objRememberedValue67 == neverEqualPolicy4) {
                                                                                                mutableState70 = mutableState69;
                                                                                                objRememberedValue67 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j13, mutableState70, (byte) 5);
                                                                                                gapComposer15.updateRememberedValue(objRememberedValue67);
                                                                                            } else {
                                                                                                mutableState70 = mutableState69;
                                                                                            }
                                                                                            Modifier modifierM46clickableoSLSa3U$default3 = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU3, false, null, (Function0) objRememberedValue67, 15);
                                                                                            if (ULong.m1869equalsimpl0(((Color) mutableState70.getValue()).value, j13)) {
                                                                                                gapComposer15.startReplaceGroup(-514611911);
                                                                                                j4 = ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                                                                                i15 = 0;
                                                                                                gapComposer15.end(false);
                                                                                            } else {
                                                                                                i15 = 0;
                                                                                                gapComposer15.startReplaceGroup(-514470551);
                                                                                                gapComposer15.end(false);
                                                                                                j4 = 0;
                                                                                            }
                                                                                            BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default3, 2.0f, j4, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer15, i15);
                                                                                            mutableState69 = mutableState70;
                                                                                        }
                                                                                        final MutableState mutableState77 = mutableState69;
                                                                                        gapComposer15.end(false);
                                                                                        gapComposer15.end(true);
                                                                                        OffsetKt.Spacer(gapComposer15, SizeKt.m145height3ABfNKs(companion2, 12.0f));
                                                                                        final CoroutineScope coroutineScope12 = coroutineScope11;
                                                                                        boolean zChangedInstance8 = gapComposer15.changedInstance(coroutineScope12);
                                                                                        final WindowInfo windowInfo3 = windowInfo2;
                                                                                        boolean zChanged31 = zChangedInstance8 | gapComposer15.changed(windowInfo3);
                                                                                        final Context context14 = context13;
                                                                                        boolean zChangedInstance9 = zChanged31 | gapComposer15.changedInstance(context14);
                                                                                        final String str33 = str24;
                                                                                        boolean zChanged32 = zChangedInstance9 | gapComposer15.changed(str33);
                                                                                        final String str34 = str25;
                                                                                        boolean zChanged33 = zChanged32 | gapComposer15.changed(str34);
                                                                                        final String str35 = str26;
                                                                                        boolean zChanged34 = zChanged33 | gapComposer15.changed(str35) | gapComposer15.changed(str32);
                                                                                        final Density density4 = density3;
                                                                                        boolean zChanged35 = zChanged34 | gapComposer15.changed(density4);
                                                                                        final MutableState mutableState78 = mutableState59;
                                                                                        boolean zChanged36 = zChanged35 | gapComposer15.changed(mutableState78);
                                                                                        final String str36 = str28;
                                                                                        boolean zChanged37 = zChanged36 | gapComposer15.changed(str36);
                                                                                        final String str37 = str29;
                                                                                        boolean zChanged38 = zChanged37 | gapComposer15.changed(str37);
                                                                                        Object objRememberedValue68 = gapComposer15.rememberedValue();
                                                                                        if (zChanged38 || objRememberedValue68 == neverEqualPolicy4) {
                                                                                            final MutableState mutableState79 = mutableState64;
                                                                                            final MutableState mutableState80 = mutableState65;
                                                                                            final MutableState mutableState81 = mutableState68;
                                                                                            objRememberedValue68 = new Function0() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda43
                                                                                                @Override // kotlin.jvm.functions.Function0
                                                                                                public final Object invoke() {
                                                                                                    mutableState79.setValue(Boolean.FALSE);
                                                                                                    Boolean bool8 = Boolean.TRUE;
                                                                                                    MutableState mutableState82 = mutableState80;
                                                                                                    mutableState82.setValue(bool8);
                                                                                                    AwaitKt.launch$default(coroutineScope12, null, null, new OriginalLyricsKt$OriginalLyrics$13$11$1$1$6$1$1(windowInfo3, context14, str33, str34, str35, str32, density4, str36, str37, mutableState67, mutableState66, mutableState81, mutableState77, mutableState78, mutableState82, null), 3);
                                                                                                    return Unit.INSTANCE;
                                                                                                }
                                                                                            };
                                                                                            gapComposer15.updateRememberedValue(objRememberedValue68);
                                                                                        }
                                                                                        CardKt.Button((Function0) objRememberedValue68, SizeKt.fillMaxWidth(companion2, 1.0f), false, null, null, null, null, null, null, DialogKt.f32lambda$521944103, gapComposer15, 805306416, 508);
                                                                                        gapComposer15.end(true);
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                gapComposer11.skipToGroupEnd();
                                                                            }
                                                                            return Unit.INSTANCE;
                                                                        }
                                                                    }, gapComposer10), gapComposer10, 196614, 28);
                                                                } else {
                                                                    gapComposer10.skipToGroupEnd();
                                                                }
                                                                return Unit.INSTANCE;
                                                            }
                                                        }, gapComposer6), gapComposer6, 3078, 6);
                                                        gapComposer6.end(false);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    updater$$ExternalSyntheticLambda04 = updater$$ExternalSyntheticLambda06;
                                    updater$$ExternalSyntheticLambda05 = updater$$ExternalSyntheticLambda02;
                                    gapComposer7.end(true);
                                    final String str122 = str4;
                                    zAreEqual = Intrinsics.areEqual(str122, "LYRICS_NOT_FOUND");
                                    final MutableState mutableState382 = mutableState31;
                                    final MutableState mutableState392 = mutableState9;
                                    MutableState mutableState402 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$22;
                                    List list72 = list5;
                                    final MutableState mutableState412 = mutableState402;
                                    final boolean z172 = z13;
                                    final CoroutineScope coroutineScope92 = coroutineScope2;
                                    final SnapshotStateList snapshotStateList42 = snapshotStateList2;
                                    Object obj492 = Composer.Companion.Empty;
                                    if (zAreEqual) {
                                    }
                                    BiasAlignment biasAlignment22 = Alignment.Companion.BottomCenter;
                                    Modifier modifierM139paddingqDBjuR0$default22 = OffsetKt.m139paddingqDBjuR0$default(boxWithConstraintsScopeImpl.align(companion, biasAlignment22), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 16.0f, 7);
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy32 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment22, z15);
                                    int iHashCode32 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                    PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope32 = gapComposer5.currentCompositionLocalScope();
                                    Modifier modifierMaterializeModifier32 = ZIndexModifierKt.materializeModifier(gapComposer5, modifierM139paddingqDBjuR0$default22);
                                    gapComposer5.startReusableNode();
                                    if (gapComposer5.inserting) {
                                    }
                                    Stack.m390setimpl(gapComposer5, measurePolicyMaybeCachedBoxMeasurePolicy32, updater$$ExternalSyntheticLambda03);
                                    Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope32, updater$$ExternalSyntheticLambda07);
                                    IntIntPair$$ExternalSyntheticOutline0.m(iHashCode32, gapComposer5, updater$$ExternalSyntheticLambda08, gapComposer5);
                                    Stack.m390setimpl(gapComposer5, modifierMaterializeModifier32, updater$$ExternalSyntheticLambda09);
                                    if (((Boolean) mutableState33.getValue()).booleanValue()) {
                                        objRememberedValue52 = gapComposer5.rememberedValue();
                                        if (objRememberedValue52 == obj48) {
                                        }
                                        float f22 = f;
                                        EnterTransitionImpl enterTransitionImplPlus3 = EnterExitTransitionKt.slideInVertically$default(1, (Function1) objRememberedValue52).plus(EnterExitTransitionKt.fadeIn$default(null, f22, 3));
                                        objRememberedValue53 = gapComposer5.rememberedValue();
                                        if (objRememberedValue53 == obj48) {
                                        }
                                        gapComposer6 = gapComposer5;
                                        CrossfadeKt.AnimatedVisibility(z20, null, enterTransitionImplPlus3, EnterExitTransitionKt.slideOutVertically$default(1, (Function1) objRememberedValue53).plus(EnterExitTransitionKt.fadeOut$default(null, f22, 3)), null, Expect_jvmKt.rememberComposableLambda(712826454, new QueueKt$$ExternalSyntheticLambda21(mutableStateRememberUpdatedState, (byte) 2), gapComposer5), gapComposer6, 200064, 18);
                                        boolean zBooleanValue32 = ((Boolean) mutableState34.getValue()).booleanValue();
                                        objRememberedValue54 = gapComposer6.rememberedValue();
                                        if (objRememberedValue54 == obj48) {
                                        }
                                        Continuation continuation32 = null;
                                        EnterTransitionImpl enterTransitionImplPlus22 = EnterExitTransitionKt.slideInVertically$default(1, (Function1) objRememberedValue54).plus(EnterExitTransitionKt.fadeIn$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3));
                                        objRememberedValue55 = gapComposer6.rememberedValue();
                                        if (objRememberedValue55 == obj48) {
                                        }
                                        ExitTransitionImpl exitTransitionImplPlus2 = EnterExitTransitionKt.slideOutVertically$default(1, (Function1) objRememberedValue55).plus(EnterExitTransitionKt.fadeOut$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3));
                                        final State state22 = mutableStateCollectAsStateWithLifecycle3;
                                        MutableState mutableState512 = mutableState23;
                                        MutableState mutableState522 = mutableState22;
                                        CrossfadeKt.AnimatedVisibility(zBooleanValue32, null, enterTransitionImplPlus22, exitTransitionImplPlus2, null, Expect_jvmKt.rememberComposableLambda(-1379633025, new QueueMenuKt$$ExternalSyntheticLambda12(mutableState34, (Object) list6, (Object) state22, (Object) snapshotStateList42, (Object) mutableState512, (Object) mutableState522, (byte) 1), gapComposer6), gapComposer6, 200064, 18);
                                        gapComposer6.end(true);
                                        mutableState35 = mutableState21;
                                        if (((Boolean) mutableState35.getValue()).booleanValue()) {
                                        }
                                        zBooleanValue2 = ((Boolean) mutableState522.getValue()).booleanValue();
                                        Context context112 = context4;
                                        str9 = strStringResource2;
                                        mutableState36 = mutableState24;
                                        if (zBooleanValue2) {
                                            str10 = str9;
                                            mutableState37 = mutableState36;
                                            gapComposer6.startReplaceGroup(1204676055);
                                            gapComposer6.end(false);
                                            if (((Boolean) mutableState37.getValue()).booleanValue()) {
                                                gapComposer6.startReplaceGroup(1220142327);
                                                gapComposer6.end(false);
                                            }
                                        }
                                    }
                                }
                                throw Format$$ExternalSyntheticOutline0.m(gapComposer7, -358866096, false);
                            }
                            gapComposer7.skipToGroupEnd();
                            return Unit.INSTANCE;
                        }
                    }, gapComposer2), gapComposer2, 3120, 4);
                    gapComposer = gapComposer2;
                } else {
                    LyricsEntity lyricsEntity3 = (LyricsEntity) mutableState.getValue();
                    if (!Intrinsics.areEqual(lyricsEntity3 != null ? lyricsEntity3.provider : continuation2, "Unknown")) {
                        LyricsEntity lyricsEntity4 = (LyricsEntity) mutableState.getValue();
                        if (!Intrinsics.areEqual(lyricsEntity4 != null ? lyricsEntity4.provider : continuation2, "Manual") && !OriginalLyrics$lambda$85(mutableState28)) {
                            z4 = true;
                        }
                        lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(gapComposer2);
                        objRememberedValue20 = gapComposer2.rememberedValue();
                        Object obj432 = objRememberedValue20;
                        if (objRememberedValue20 == neverEqualPolicy2) {
                        }
                        mutableState3 = (MutableState) obj432;
                        Object[] objArr92 = new Object[0];
                        objRememberedValue21 = gapComposer2.rememberedValue();
                        Object obj442 = objRememberedValue21;
                        if (objRememberedValue21 == neverEqualPolicy2) {
                        }
                        mutableState4 = (MutableState) SaverKt.rememberSaveable(objArr92, (Function0) obj442, gapComposer2, 48);
                        boolean zOriginalLyrics$lambda$852 = OriginalLyrics$lambda$85(mutableState28);
                        zChanged = gapComposer2.changed(mutableState28);
                        Object objRememberedValue462 = gapComposer2.rememberedValue();
                        if (zChanged) {
                            i5 = 0;
                            OriginalLyricsKt$$ExternalSyntheticLambda1 originalLyricsKt$$ExternalSyntheticLambda12 = new OriginalLyricsKt$$ExternalSyntheticLambda1(snapshotStateList3, mutableState28, (byte) 0);
                            gapComposer2.updateRememberedValue(originalLyricsKt$$ExternalSyntheticLambda12);
                            obj7 = originalLyricsKt$$ExternalSyntheticLambda12;
                            coil3.util.UtilsKt.BackHandler(zOriginalLyrics$lambda$852, (Function0) obj7, gapComposer2, i5, i5);
                            strStringResource = MathKt.stringResource(R.string.max_selection_limit, new Object[]{5}, gapComposer2);
                            Boolean bool42 = (Boolean) mutableState29.getValue();
                            bool42.getClass();
                            context3 = context2;
                            zChangedInstance = gapComposer2.changedInstance(context3) | gapComposer2.changed(strStringResource);
                            Object objRememberedValue472 = gapComposer2.rememberedValue();
                            if (zChangedInstance) {
                                parcelableSnapshotMutableIntState = parcelableSnapshotMutableIntState3;
                                mutableState5 = mutableState19;
                                lazyListState = lazyListStateRememberLazyListState;
                                snapshotStateList = snapshotStateList3;
                                z5 = z4;
                                anonymousClass1 = new SyncUtils$createPlaylist$1.AnonymousClass1(context3, strStringResource, (Object) mutableState29, continuation2, (byte) 10);
                                gapComposer2.updateRememberedValue(anonymousClass1);
                                Stack.LaunchedEffect(gapComposer2, bool42, (Function2) anonymousClass1);
                                lifecycleOwner = (LifecycleOwner) gapComposer2.consume(LocalLifecycleOwnerKt.LocalLifecycleOwner);
                                Boolean boolValueOf42 = Boolean.valueOf(z3);
                                z6 = z5;
                                zChangedInstance2 = gapComposer2.changedInstance(context3) | (i3 != 256);
                                Object objRememberedValue482 = gapComposer2.rememberedValue();
                                obj8 = objRememberedValue482;
                                if (!zChangedInstance2) {
                                    OriginalLyricsKt$$ExternalSyntheticLambda2 originalLyricsKt$$ExternalSyntheticLambda22 = new OriginalLyricsKt$$ExternalSyntheticLambda2(context3, z3, (byte) 0);
                                    gapComposer2.updateRememberedValue(originalLyricsKt$$ExternalSyntheticLambda22);
                                    obj8 = originalLyricsKt$$ExternalSyntheticLambda22;
                                    Stack.DisposableEffect(boolValueOf42, (Function1) obj8, gapComposer2);
                                    zChanged2 = gapComposer2.changed(lazyListState) | gapComposer2.changed(mutableState18) | gapComposer2.changed(mutableState20) | gapComposer2.changedInstance(lifecycleOwner);
                                    objRememberedValue22 = gapComposer2.rememberedValue();
                                    if (zChanged2) {
                                        LazyListState lazyListState52 = lazyListState;
                                        objRememberedValue22 = new AlbumMenuKt$$ExternalSyntheticLambda40(lifecycleOwner, lazyListState52, parcelableSnapshotMutableIntState2, mutableState18, mutableState20);
                                        lazyListState2 = lazyListState52;
                                        mutableState6 = mutableState18;
                                        gapComposer2.updateRememberedValue(objRememberedValue22);
                                        Stack.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue22, gapComposer2);
                                        zChanged3 = gapComposer2.changed(mutableState28);
                                        Object objRememberedValue492 = gapComposer2.rememberedValue();
                                        if (zChanged3) {
                                            QueueKt$Queue$5$2$1 queueKt$Queue$5$2$12 = new QueueKt$Queue$5$2$1(snapshotStateList, mutableState28, null, (byte) 1);
                                            gapComposer2.updateRememberedValue(queueKt$Queue$5$2$12);
                                            obj9 = queueKt$Queue$5$2$12;
                                            Stack.LaunchedEffect(gapComposer2, list2, (Function2) obj9);
                                            str3 = str2;
                                            playerConnection2 = playerConnection;
                                            zChanged4 = gapComposer2.changed(str3) | ((i6 & 14) != 4) | gapComposer2.changedInstance(playerConnection2) | gapComposer2.changed(mutableState2) | gapComposer2.changedInstance(list2);
                                            Object objRememberedValue502 = gapComposer2.rememberedValue();
                                            if (zChanged4) {
                                                LazyListState lazyListState62 = lazyListState2;
                                                mutableState7 = mutableState2;
                                                lazyListState3 = lazyListState62;
                                                mutableState8 = mutableState20;
                                                snapshotStateList2 = snapshotStateList;
                                                mutableState9 = mutableState28;
                                                context4 = context3;
                                                mutableState10 = mutableState5;
                                                parcelableSnapshotMutableLongState = parcelableSnapshotMutableLongState6;
                                                j = j2;
                                                mutableState11 = mutableState17;
                                                mutableState12 = mutableState4;
                                                mutableState13 = mutableState6;
                                                originalLyricsKt$OriginalLyrics$10$1 = new OriginalLyricsKt$OriginalLyrics$10$1(str3, function0, playerConnection2, list2, parcelableSnapshotMutableIntState2, mutableState11, parcelableSnapshotMutableLongState5, mutableState7, null);
                                                str4 = str3;
                                                gapComposer2.updateRememberedValue(originalLyricsKt$OriginalLyrics$10$1);
                                                Stack.LaunchedEffect(gapComposer2, str4, (Function2) originalLyricsKt$OriginalLyrics$10$1);
                                                Boolean bool52 = (Boolean) mutableState11.getValue();
                                                bool52.getClass();
                                                Long lValueOf3 = Long.valueOf(parcelableSnapshotMutableLongState.getLongValue());
                                                parcelableSnapshotMutableLongState2 = parcelableSnapshotMutableLongState;
                                                zChanged5 = gapComposer2.changed(parcelableSnapshotMutableLongState2);
                                                Object objRememberedValue512 = gapComposer2.rememberedValue();
                                                if (zChanged5) {
                                                    playerConnection3 = playerConnection2;
                                                    OriginalLyricsKt$OriginalLyrics$11$1 originalLyricsKt$OriginalLyrics$11$12 = new OriginalLyricsKt$OriginalLyrics$11$1(mutableState11, parcelableSnapshotMutableLongState2, null, (byte) 0);
                                                    gapComposer2.updateRememberedValue(originalLyricsKt$OriginalLyrics$11$12);
                                                    obj10 = originalLyricsKt$OriginalLyrics$11$12;
                                                    Stack.LaunchedEffect(bool52, lValueOf3, (Function2) obj10, gapComposer2);
                                                    zChangedInstance3 = gapComposer2.changedInstance(coroutineScope) | gapComposer2.changedInstance(list2) | gapComposer2.changed(z6) | gapComposer2.changed(lazyListState3) | gapComposer2.changed(mutableState12);
                                                    objRememberedValue23 = gapComposer2.rememberedValue();
                                                    if (zChangedInstance3) {
                                                        CoroutineScope coroutineScope82 = coroutineScope;
                                                        mutableState14 = mutableState3;
                                                        objRememberedValue23 = new OriginalLyricsKt$$ExternalSyntheticLambda4(coroutineScope82, parcelableSnapshotMutableIntState2, lazyListState3, mutableState14, list2, z6, mutableState12);
                                                        coroutineScope2 = coroutineScope82;
                                                        z7 = z6;
                                                        parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState2;
                                                        gapComposer2.updateRememberedValue(objRememberedValue23);
                                                        final MutableState mutableStateRememberUpdatedState2 = Stack.rememberUpdatedState((Function0) objRememberedValue23, gapComposer2);
                                                        Integer numValueOf22 = Integer.valueOf(parcelableSnapshotMutableIntState2.getIntValue());
                                                        Long lValueOf22 = Long.valueOf(parcelableSnapshotMutableLongState2.getLongValue());
                                                        Boolean bool62 = (Boolean) mutableState13.getValue();
                                                        bool62.getClass();
                                                        Boolean bool72 = (Boolean) mutableState12.getValue();
                                                        bool72.getClass();
                                                        Object[] objArr102 = {numValueOf22, lValueOf22, bool62, bool72};
                                                        z8 = z2;
                                                        mutableState15 = mutableState13;
                                                        mutableState16 = mutableState8;
                                                        lazyListState4 = lazyListState3;
                                                        zChanged6 = gapComposer2.changed(z8) | gapComposer2.changed(mutableState12) | gapComposer2.changed(mutableState10) | gapComposer2.changed(mutableState15) | gapComposer2.changedInstance(list2) | gapComposer2.changed(z7) | gapComposer2.changed(lazyListState3) | gapComposer2.changed(mutableState16) | gapComposer2.changed(parcelableSnapshotMutableIntState) | gapComposer2.changed(parcelableSnapshotMutableLongState2) | gapComposer2.changed(parcelableSnapshotMutableIntState4) | gapComposer2.changed(dataStoreKt$rememberPreference$1$14);
                                                        objRememberedValue24 = gapComposer2.rememberedValue();
                                                        if (zChanged6) {
                                                            boolean z122 = z7;
                                                            z9 = z8;
                                                            parcelableSnapshotMutableLongState3 = parcelableSnapshotMutableLongState2;
                                                            objRememberedValue24 = new OriginalLyricsKt$OriginalLyrics$12$1(z9, mutableState12, parcelableSnapshotMutableIntState2, mutableState10, mutableState15, lazyListState4, mutableState14, list2, z122, mutableState16, parcelableSnapshotMutableIntState, mutableState11, parcelableSnapshotMutableLongState3, parcelableSnapshotMutableIntState4, dataStoreKt$rememberPreference$1$14, null);
                                                            lazyListState4 = lazyListState4;
                                                            z10 = z122;
                                                            gapComposer2.updateRememberedValue(objRememberedValue24);
                                                            Stack.LaunchedEffect(objArr102, (Function2) objRememberedValue24, gapComposer2);
                                                            modifier2 = modifier;
                                                            final MutableState mutableState302 = mutableState11;
                                                            final MutableState mutableState312 = mutableState12;
                                                            final boolean z132 = z9;
                                                            final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState52 = parcelableSnapshotMutableIntState2;
                                                            final boolean z142 = z10;
                                                            final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState62 = parcelableSnapshotMutableIntState;
                                                            final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState72 = parcelableSnapshotMutableLongState3;
                                                            final List list52 = list2;
                                                            final MutableState mutableState322 = mutableState7;
                                                            final PlayerConnection playerConnection52 = playerConnection3;
                                                            final ArrayList arrayList102 = arrayList2;
                                                            final LazyListState lazyListState82 = lazyListState4;
                                                            OffsetKt.BoxWithConstraints(OffsetKt.m139paddingqDBjuR0$default(modifier2.then(SizeKt.FillWholeMaxSize), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 12.0f, 7), Alignment.Companion.TopCenter, Expect_jvmKt.rememberComposableLambda(-1647824693, new Function3() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda5
                                                                /* JADX WARN: Removed duplicated region for block: B:118:0x06ff  */
                                                                /* JADX WARN: Removed duplicated region for block: B:121:0x071e  */
                                                                /* JADX WARN: Removed duplicated region for block: B:123:0x0766  */
                                                                /* JADX WARN: Removed duplicated region for block: B:36:0x01b0  */
                                                                /* JADX WARN: Removed duplicated region for block: B:41:0x027a  */
                                                                /* JADX WARN: Removed duplicated region for block: B:51:0x042b  */
                                                                /* JADX WARN: Removed duplicated region for block: B:52:0x042f  */
                                                                /* JADX WARN: Removed duplicated region for block: B:59:0x0460  */
                                                                /* JADX WARN: Removed duplicated region for block: B:62:0x0469  */
                                                                /* JADX WARN: Removed duplicated region for block: B:65:0x048a  */
                                                                /* JADX WARN: Removed duplicated region for block: B:68:0x04ce  */
                                                                /* JADX WARN: Removed duplicated region for block: B:71:0x04ed  */
                                                                /* JADX WARN: Removed duplicated region for block: B:74:0x054a  */
                                                                /* JADX WARN: Removed duplicated region for block: B:78:0x0572  */
                                                                /* JADX WARN: Removed duplicated region for block: B:87:0x05f1  */
                                                                @Override // kotlin.jvm.functions.Function3
                                                                /*
                                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                                */
                                                                public final Object invoke(Object obj45, Object obj46, Object obj47) {
                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0;
                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02;
                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03;
                                                                    Function0 function03;
                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04;
                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda05;
                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda06;
                                                                    boolean zAreEqual;
                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda07;
                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda08;
                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda09;
                                                                    Object obj48;
                                                                    Function0 function04;
                                                                    float f;
                                                                    final MutableState mutableState33;
                                                                    final List list6;
                                                                    final MutableState mutableState34;
                                                                    GapComposer gapComposer5;
                                                                    boolean z15;
                                                                    Object objRememberedValue52;
                                                                    Object objRememberedValue53;
                                                                    GapComposer gapComposer6;
                                                                    Object objRememberedValue54;
                                                                    Object objRememberedValue55;
                                                                    final MutableState mutableState35;
                                                                    boolean zBooleanValue2;
                                                                    String str9;
                                                                    MutableState mutableState36;
                                                                    String str10;
                                                                    MutableState mutableState37;
                                                                    int i12;
                                                                    final int i13;
                                                                    boolean zChanged12;
                                                                    Object objRememberedValue56;
                                                                    Context context10;
                                                                    String str11;
                                                                    Object objRememberedValue57;
                                                                    Function0 function05;
                                                                    BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = (BoxWithConstraintsScopeImpl) obj45;
                                                                    Composer composer2 = (Composer) obj46;
                                                                    int iIntValue = ((Integer) obj47).intValue();
                                                                    boxWithConstraintsScopeImpl.getClass();
                                                                    if ((iIntValue & 6) == 0) {
                                                                        iIntValue |= ((GapComposer) composer2).changed(boxWithConstraintsScopeImpl) ? 4 : 2;
                                                                    }
                                                                    byte b2 = 0;
                                                                    GapComposer gapComposer7 = (GapComposer) composer2;
                                                                    if (gapComposer7.shouldExecute(iIntValue & 1, (iIntValue & 19) != 18)) {
                                                                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                                                        Modifier modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(ZIndexModifierKt.zIndex(SizeKt.fillMaxWidth(companion, 1.0f), 1.0f), CropImageView.DEFAULT_ASPECT_RATIO, 56.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 13);
                                                                        BiasAlignment biasAlignment = Alignment.Companion.Center;
                                                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                                                        int iHashCode = Long.hashCode(gapComposer7.compositeKeyHashCode);
                                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer7.currentCompositionLocalScope();
                                                                        Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer7, modifierM139paddingqDBjuR0$default);
                                                                        ComposeUiNode.Companion.getClass();
                                                                        gapComposer7.startReusableNode();
                                                                        boolean z16 = gapComposer7.inserting;
                                                                        Function0 function06 = LayoutNode.Constructor;
                                                                        if (z16) {
                                                                            gapComposer7.createNode(function06);
                                                                        } else {
                                                                            gapComposer7.useNode();
                                                                        }
                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda010 = ComposeUiNode.Companion.SetMeasurePolicy;
                                                                        Stack.m390setimpl(gapComposer7, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda010);
                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda011 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                                                        Stack.m390setimpl(gapComposer7, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda011);
                                                                        Integer numValueOf3 = Integer.valueOf(iHashCode);
                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda012 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                        Stack.m390setimpl(gapComposer7, numValueOf3, updater$$ExternalSyntheticLambda012);
                                                                        Stack.m389reconcileimpl(gapComposer7);
                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda013 = ComposeUiNode.Companion.SetModifier;
                                                                        Stack.m390setimpl(gapComposer7, modifierMaterializeModifier, updater$$ExternalSyntheticLambda013);
                                                                        LyricsTranslationHelper.TranslationStatus translationStatus = (LyricsTranslationHelper.TranslationStatus) mutableStateCollectAsStateWithLifecycle8.getValue();
                                                                        if (translationStatus != null) {
                                                                            if (translationStatus instanceof LyricsTranslationHelper.TranslationStatus.Translating) {
                                                                                gapComposer7.startReplaceGroup(1760087355);
                                                                                updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda012;
                                                                                updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda010;
                                                                                updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda011;
                                                                                updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda013;
                                                                                function03 = function06;
                                                                                CardKt.Card(null, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(16.0f), CardKt.m267cardColorsro_MJ88(((MaterialTheme$Values) gapComposer7.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primaryContainer, 0L, gapComposer7, 14), CardKt.m268cardElevationaqJV_2Y(4.0f), null, DialogKt.lambda$1827852123, gapComposer7, 196608, 17);
                                                                                gapComposer7 = gapComposer7;
                                                                                gapComposer7.end(false);
                                                                            } else {
                                                                                updater$$ExternalSyntheticLambda0 = updater$$ExternalSyntheticLambda011;
                                                                                updater$$ExternalSyntheticLambda02 = updater$$ExternalSyntheticLambda012;
                                                                                updater$$ExternalSyntheticLambda03 = updater$$ExternalSyntheticLambda010;
                                                                                function03 = function06;
                                                                                if (translationStatus instanceof LyricsTranslationHelper.TranslationStatus.Error) {
                                                                                    gapComposer7.startReplaceGroup(1761565156);
                                                                                    CardColors cardColorsM267cardColorsro_MJ88 = CardKt.m267cardColorsro_MJ88(((MaterialTheme$Values) gapComposer7.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.errorContainer, 0L, gapComposer7, 14);
                                                                                    RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(16.0f);
                                                                                    CardElevation cardElevationM268cardElevationaqJV_2Y = CardKt.m268cardElevationaqJV_2Y(4.0f);
                                                                                    ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(1538853458, new OriginalLyricsKt$$ExternalSyntheticLambda21(translationStatus, b2), gapComposer7);
                                                                                    updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda013;
                                                                                    CardKt.Card(null, roundedCornerShapeM185RoundedCornerShape0680j_4, cardColorsM267cardColorsro_MJ88, cardElevationM268cardElevationaqJV_2Y, null, composableLambdaImplRememberComposableLambda, gapComposer7, 196608, 17);
                                                                                    gapComposer7 = gapComposer7;
                                                                                    gapComposer7.end(false);
                                                                                } else if (translationStatus instanceof LyricsTranslationHelper.TranslationStatus.Success) {
                                                                                    gapComposer7.startReplaceGroup(1763037532);
                                                                                    updater$$ExternalSyntheticLambda06 = updater$$ExternalSyntheticLambda013;
                                                                                    CardKt.Card(null, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(16.0f), CardKt.m267cardColorsro_MJ88(((MaterialTheme$Values) gapComposer7.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.tertiaryContainer, 0L, gapComposer7, 14), CardKt.m268cardElevationaqJV_2Y(4.0f), null, DialogKt.lambda$1715181715, gapComposer7, 196608, 17);
                                                                                    gapComposer7 = gapComposer7;
                                                                                    gapComposer7.end(false);
                                                                                } else {
                                                                                    updater$$ExternalSyntheticLambda04 = updater$$ExternalSyntheticLambda013;
                                                                                    updater$$ExternalSyntheticLambda05 = updater$$ExternalSyntheticLambda02;
                                                                                    if (translationStatus instanceof LyricsTranslationHelper.TranslationStatus.Idle) {
                                                                                        gapComposer7.startReplaceGroup(1764481729);
                                                                                        gapComposer7.end(false);
                                                                                        gapComposer7.end(true);
                                                                                        final String str122 = str4;
                                                                                        zAreEqual = Intrinsics.areEqual(str122, "LYRICS_NOT_FOUND");
                                                                                        final MutableState mutableState382 = mutableState312;
                                                                                        final MutableState mutableState392 = mutableState9;
                                                                                        MutableState mutableState402 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$22;
                                                                                        List list72 = list52;
                                                                                        final MutableState mutableState412 = mutableState402;
                                                                                        final boolean z172 = z132;
                                                                                        final CoroutineScope coroutineScope92 = coroutineScope2;
                                                                                        final SnapshotStateList snapshotStateList42 = snapshotStateList2;
                                                                                        Object obj492 = Composer.Companion.Empty;
                                                                                        if (zAreEqual) {
                                                                                            updater$$ExternalSyntheticLambda07 = updater$$ExternalSyntheticLambda0;
                                                                                            updater$$ExternalSyntheticLambda08 = updater$$ExternalSyntheticLambda05;
                                                                                            updater$$ExternalSyntheticLambda09 = updater$$ExternalSyntheticLambda04;
                                                                                            obj48 = obj492;
                                                                                            function04 = function03;
                                                                                            f = CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                            gapComposer7.startReplaceGroup(1138093790);
                                                                                            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                                                                                            InsetsPaddingValues insetsPaddingValuesAsPaddingValues = OffsetKt.asPaddingValues(new AddedInsets(new LimitInsets(OffsetKt.current(gapComposer7).systemBars, 16), OffsetKt.m129WindowInsetsa9UjIt4$default((boxWithConstraintsScopeImpl.m117getMaxHeightD9Ej5fM() / 3.0f) + CropImageView.DEFAULT_ASPECT_RATIO, (boxWithConstraintsScopeImpl.m117getMaxHeightD9Ej5fM() / 2.0f) + CropImageView.DEFAULT_ASPECT_RATIO, 5)), gapComposer7);
                                                                                            Dp dp = new Dp(64.0f);
                                                                                            Modifier modifierM1517fadingEdgemnoPkCQ = AppBarKt.m1517fadingEdgemnoPkCQ(companion, dp, dp);
                                                                                            Object objRememberedValue58 = gapComposer7.rememberedValue();
                                                                                            final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState8 = parcelableSnapshotMutableLongState72;
                                                                                            if (objRememberedValue58 == obj48) {
                                                                                                objRememberedValue58 = new NestedScrollConnection() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$13$3$1
                                                                                                    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                                                                                                    /* renamed from: onPostFling-RZ2iAVY */
                                                                                                    public final Object mo99onPostFlingRZ2iAVY(long j3, long j4, Continuation continuation3) {
                                                                                                        mutableState382.setValue(Boolean.FALSE);
                                                                                                        if (!((Boolean) mutableState392.getValue()).booleanValue()) {
                                                                                                            parcelableSnapshotMutableLongState8.setLongValue(System.currentTimeMillis());
                                                                                                        }
                                                                                                        return super.mo99onPostFlingRZ2iAVY(j3, j4, continuation3);
                                                                                                    }

                                                                                                    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                                                                                                    /* renamed from: onPostScroll-DzOQY0M */
                                                                                                    public final long mo100onPostScrollDzOQY0M(int i14, long j3, long j4) {
                                                                                                        if (i14 == 1) {
                                                                                                            mutableState382.setValue(Boolean.FALSE);
                                                                                                        }
                                                                                                        if (((Boolean) mutableState392.getValue()).booleanValue()) {
                                                                                                            return 0L;
                                                                                                        }
                                                                                                        parcelableSnapshotMutableLongState8.setLongValue(System.currentTimeMillis());
                                                                                                        return 0L;
                                                                                                    }
                                                                                                };
                                                                                                gapComposer7.updateRememberedValue(objRememberedValue58);
                                                                                            }
                                                                                            Modifier modifierNestedScroll = NestedScrollModifierKt.nestedScroll(modifierM1517fadingEdgemnoPkCQ, (OriginalLyricsKt$OriginalLyrics$13$3$1) objRememberedValue58, null);
                                                                                            boolean zChanged13 = gapComposer7.changed(mutableState382) | gapComposer7.changed(mutableState392);
                                                                                            final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState7 = parcelableSnapshotMutableIntState62;
                                                                                            boolean zChanged14 = zChanged13 | gapComposer7.changed(parcelableSnapshotMutableIntState7);
                                                                                            mutableState33 = mutableState382;
                                                                                            final boolean z18 = z142;
                                                                                            boolean zChanged15 = zChanged14 | gapComposer7.changed(z18);
                                                                                            final MutableState mutableState42 = mutableState;
                                                                                            boolean zChanged16 = zChanged15 | gapComposer7.changed(mutableState42) | gapComposer7.changed(str122) | gapComposer7.changed(mutableState412);
                                                                                            mutableState412 = mutableState412;
                                                                                            final State state = mutableState322;
                                                                                            boolean zChanged17 = zChanged16 | gapComposer7.changed(state) | gapComposer7.changedInstance(list72) | gapComposer7.changed(z172);
                                                                                            z172 = z172;
                                                                                            final MutableState mutableState43 = dataStoreKt$rememberPreference$1$1RememberPreference;
                                                                                            boolean zChanged18 = zChanged17 | gapComposer7.changed(mutableState43);
                                                                                            final boolean z19 = z11;
                                                                                            boolean zChanged19 = zChanged18 | gapComposer7.changed(z19);
                                                                                            final PlayerConnection playerConnection6 = playerConnection52;
                                                                                            boolean zChangedInstance6 = zChanged19 | gapComposer7.changedInstance(playerConnection6) | gapComposer7.changedInstance(coroutineScope92);
                                                                                            coroutineScope92 = coroutineScope92;
                                                                                            final LazyListState lazyListState9 = lazyListState82;
                                                                                            boolean zChanged20 = zChangedInstance6 | gapComposer7.changed(lazyListState9) | gapComposer7.changed(parcelableSnapshotMutableLongState8);
                                                                                            list6 = list72;
                                                                                            mutableState34 = mutableState392;
                                                                                            final long j3 = j;
                                                                                            boolean zChanged21 = zChanged20 | gapComposer7.changed(j3);
                                                                                            final MutableState mutableState44 = dataStoreKt$rememberPreference$1$1RememberPreference4;
                                                                                            boolean zChanged22 = zChanged21 | gapComposer7.changed(mutableState44);
                                                                                            final MutableState mutableState45 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$42;
                                                                                            boolean zChanged23 = zChanged22 | gapComposer7.changed(mutableState45);
                                                                                            final MutableState mutableState46 = dataStoreKt$rememberPreference$1$1RememberPreference7;
                                                                                            boolean zChanged24 = zChanged23 | gapComposer7.changed(mutableState46);
                                                                                            final MutableState mutableState47 = dataStoreKt$rememberPreference$1$1RememberPreference8;
                                                                                            boolean zChanged25 = zChanged24 | gapComposer7.changed(mutableState47);
                                                                                            final MutableState mutableState48 = dataStoreKt$rememberPreference$1$1RememberPreference6;
                                                                                            boolean zChanged26 = zChanged25 | gapComposer7.changed(mutableState48);
                                                                                            final ArrayList arrayList11 = arrayList102;
                                                                                            boolean zChangedInstance7 = zChanged26 | gapComposer7.changedInstance(arrayList11);
                                                                                            Object objRememberedValue59 = gapComposer7.rememberedValue();
                                                                                            if (zChangedInstance7 || objRememberedValue59 == obj48) {
                                                                                                final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState8 = parcelableSnapshotMutableIntState52;
                                                                                                final MutableState mutableState49 = mutableState302;
                                                                                                final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState9 = parcelableSnapshotMutableLongState5;
                                                                                                final MutableState mutableState50 = mutableState29;
                                                                                                objRememberedValue59 = new Function1() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda22
                                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                                    public final Object invoke(Object obj50) {
                                                                                                        SongEntity songEntity;
                                                                                                        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj50;
                                                                                                        lazyListIntervalContent.getClass();
                                                                                                        boolean zBooleanValue3 = ((Boolean) mutableState33.getValue()).booleanValue();
                                                                                                        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState9 = parcelableSnapshotMutableIntState8;
                                                                                                        final MutableState mutableState51 = mutableState34;
                                                                                                        final int intValue = !zBooleanValue3 ? parcelableSnapshotMutableIntState9.getIntValue() : (((Boolean) mutableState49.getValue()).booleanValue() || ((Boolean) mutableState51.getValue()).booleanValue()) ? parcelableSnapshotMutableIntState7.getIntValue() : parcelableSnapshotMutableIntState9.getIntValue();
                                                                                                        byte b3 = 3;
                                                                                                        final boolean z20 = z18;
                                                                                                        if (z20) {
                                                                                                            LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, 687599479, new QueueKt$$ExternalSyntheticLambda21(mutableState42, b3)), 3);
                                                                                                        }
                                                                                                        String str13 = str122;
                                                                                                        final MutableState mutableState52 = mutableState412;
                                                                                                        if (str13 == null) {
                                                                                                            LazyListIntervalContent.item$default(lazyListIntervalContent, null, null, new ComposableLambdaImpl(true, -254293408, new QueueKt$$ExternalSyntheticLambda21(mutableState52, (byte) 4)), 3);
                                                                                                        } else {
                                                                                                            final State state2 = state;
                                                                                                            Song song = (Song) state2.getValue();
                                                                                                            final long longValue = parcelableSnapshotMutableLongState9.getLongValue() + ((song == null || (songEntity = song.song) == null) ? 0L : songEntity.lyricsOffset);
                                                                                                            MainActivity$$ExternalSyntheticLambda30 mainActivity$$ExternalSyntheticLambda30 = new MainActivity$$ExternalSyntheticLambda30((byte) 24);
                                                                                                            final List list8 = list6;
                                                                                                            int size3 = list8.size();
                                                                                                            Latch$await$2$2 latch$await$2$2 = new Latch$await$2$2(mainActivity$$ExternalSyntheticLambda30, list8, (byte) 8);
                                                                                                            SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3 songMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3 = new SongMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3(list8, (byte) 3);
                                                                                                            final SnapshotStateList snapshotStateList5 = snapshotStateList42;
                                                                                                            final boolean z21 = z172;
                                                                                                            final MutableState mutableState53 = mutableState43;
                                                                                                            final boolean z22 = z19;
                                                                                                            final PlayerConnection playerConnection7 = playerConnection6;
                                                                                                            final CoroutineScope coroutineScope10 = coroutineScope92;
                                                                                                            final LazyListState lazyListState10 = lazyListState9;
                                                                                                            final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState10 = parcelableSnapshotMutableLongState8;
                                                                                                            final MutableState mutableState54 = mutableState50;
                                                                                                            final long j4 = j3;
                                                                                                            final ArrayList arrayList12 = arrayList11;
                                                                                                            final MutableState mutableState55 = mutableState44;
                                                                                                            final MutableState mutableState56 = mutableState45;
                                                                                                            final MutableState mutableState57 = mutableState46;
                                                                                                            final MutableState mutableState58 = mutableState47;
                                                                                                            final MutableState mutableState59 = mutableState48;
                                                                                                            lazyListIntervalContent.items(size3, latch$await$2$2, songMenuKt$SongMenu$lambda$33$0$$inlined$items$default$3, new ComposableLambdaImpl(true, 2039820996, new Function4() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$lambda$109$3$0$$inlined$itemsIndexed$default$3
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:147:0x0352  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:148:0x0358  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:157:0x0383  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:161:0x038f  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:167:0x03a8  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:168:0x03aa  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:171:0x03b9 A[ADDED_TO_REGION] */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:173:0x03bd  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:176:0x03cb A[ADDED_TO_REGION] */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:180:0x03db A[ADDED_TO_REGION] */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:182:0x03df A[ADDED_TO_REGION] */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:188:0x0412  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:248:0x054b  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:307:0x064b  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:315:0x069f  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:375:0x07a7  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:383:0x0800  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:385:0x0808  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:423:0x095b  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:433:0x09ae  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:434:0x09b4  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:440:0x09f7  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:448:0x0a5f  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:491:0x0bbf  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:500:0x0c07  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:502:0x0c0b  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:503:0x0c0e  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:509:0x0c51  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:583:0x0dc5  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:636:0x107c  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:656:0x1112  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:659:0x1129  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:660:0x1135  */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:705:0x064e A[SYNTHETIC] */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:709:0x07aa A[SYNTHETIC] */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:713:0x09fa A[SYNTHETIC] */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:717:0x0c54 A[SYNTHETIC] */
                                                                                                                /* JADX WARN: Removed duplicated region for block: B:721:0x0dc8 A[SYNTHETIC] */
                                                                                                                /*
                                                                                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                                                                                */
                                                                                                                public final void invoke(LazyItemScopeImpl lazyItemScopeImpl, final int i14, Composer composer3, int i15) {
                                                                                                                    Object obj51;
                                                                                                                    final boolean z23;
                                                                                                                    Modifier modifier3;
                                                                                                                    Modifier.Companion companion2;
                                                                                                                    Float f2;
                                                                                                                    final LyricsEntry lyricsEntry4;
                                                                                                                    GapComposer gapComposer8;
                                                                                                                    Function0 function07;
                                                                                                                    Float f3;
                                                                                                                    boolean z24;
                                                                                                                    State state3;
                                                                                                                    Float f4;
                                                                                                                    NeverEqualPolicy neverEqualPolicy4;
                                                                                                                    GapComposer gapComposer9;
                                                                                                                    long jColor;
                                                                                                                    MutableState mutableState60;
                                                                                                                    boolean z25;
                                                                                                                    int i16;
                                                                                                                    BiasAlignment.Horizontal horizontal;
                                                                                                                    int i17;
                                                                                                                    NeverEqualPolicy neverEqualPolicy5;
                                                                                                                    boolean z26;
                                                                                                                    long jColor2;
                                                                                                                    long j5;
                                                                                                                    String strOriginalLyrics$lambda$109$3$0$3$5$0;
                                                                                                                    MutableState mutableState61;
                                                                                                                    boolean z27;
                                                                                                                    float f5;
                                                                                                                    Modifier.Companion companion3;
                                                                                                                    float f6;
                                                                                                                    AnnotatedString.Builder builder;
                                                                                                                    int iPushStyle;
                                                                                                                    GapComposer gapComposer10;
                                                                                                                    boolean z28;
                                                                                                                    float fCoerceIn;
                                                                                                                    float f7;
                                                                                                                    Shadow shadow;
                                                                                                                    boolean z29;
                                                                                                                    MutableState mutableState62;
                                                                                                                    boolean z30;
                                                                                                                    Iterator it2;
                                                                                                                    GapComposer gapComposer11;
                                                                                                                    long j6;
                                                                                                                    boolean z31;
                                                                                                                    Iterator it3;
                                                                                                                    Float f8;
                                                                                                                    Float f9;
                                                                                                                    float f10;
                                                                                                                    Shadow shadow2;
                                                                                                                    float f11;
                                                                                                                    Shadow shadow3;
                                                                                                                    Song songOriginalLyrics$lambda$21;
                                                                                                                    Modifier.Companion companion4;
                                                                                                                    String strOriginalLyrics$lambda$109$3$0$3$5$14;
                                                                                                                    int i18;
                                                                                                                    GapComposer gapComposer12;
                                                                                                                    int i19;
                                                                                                                    float f12;
                                                                                                                    float f13;
                                                                                                                    final int i20 = i14;
                                                                                                                    BiasAlignment.Horizontal horizontal2 = Alignment.Companion.CenterHorizontally;
                                                                                                                    Float fValueOf = Float.valueOf(1.0f);
                                                                                                                    Float fValueOf2 = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                    int i21 = (i15 & 6) == 0 ? i15 | (((GapComposer) composer3).changed(lazyItemScopeImpl) ? 4 : 2) : i15;
                                                                                                                    if ((i15 & 48) == 0) {
                                                                                                                        i21 |= ((GapComposer) composer3).changed(i20) ? 32 : 16;
                                                                                                                    }
                                                                                                                    int i22 = i21;
                                                                                                                    GapComposer gapComposer13 = (GapComposer) composer3;
                                                                                                                    if (!gapComposer13.shouldExecute(i22 & 1, (i22 & 147) != 146)) {
                                                                                                                        gapComposer13.skipToGroupEnd();
                                                                                                                        return;
                                                                                                                    }
                                                                                                                    LyricsEntry lyricsEntry5 = (LyricsEntry) list8.get(i20);
                                                                                                                    gapComposer13.startReplaceGroup(-1122306257);
                                                                                                                    boolean zContains = snapshotStateList5.contains(Integer.valueOf(i20));
                                                                                                                    Modifier.Companion companion5 = Modifier.Companion.$$INSTANCE;
                                                                                                                    Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth(companion5, 1.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                                                                                                    final MutableState mutableState63 = mutableState51;
                                                                                                                    int i23 = (i22 & 112) ^ 48;
                                                                                                                    boolean zChanged27 = gapComposer13.changed(mutableState63) | ((i23 > 32 && gapComposer13.changed(i20)) || (i22 & 48) == 32) | gapComposer13.changed(zContains);
                                                                                                                    Object objRememberedValue60 = gapComposer13.rememberedValue();
                                                                                                                    NeverEqualPolicy neverEqualPolicy6 = Composer.Companion.Empty;
                                                                                                                    if (zChanged27 || objRememberedValue60 == neverEqualPolicy6) {
                                                                                                                        z23 = zContains;
                                                                                                                        final SnapshotStateList snapshotStateList6 = snapshotStateList5;
                                                                                                                        final MutableState mutableState64 = mutableState54;
                                                                                                                        modifier3 = modifierClip;
                                                                                                                        companion2 = companion5;
                                                                                                                        f2 = fValueOf;
                                                                                                                        lyricsEntry4 = lyricsEntry5;
                                                                                                                        gapComposer8 = gapComposer13;
                                                                                                                        obj51 = new Function0() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$13$4$1$4$itemModifier$1$1
                                                                                                                            @Override // kotlin.jvm.functions.Function0
                                                                                                                            public final Object invoke() {
                                                                                                                                int i24 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                MutableState mutableState65 = mutableState63;
                                                                                                                                boolean zBooleanValue4 = ((Boolean) mutableState65.getValue()).booleanValue();
                                                                                                                                int i25 = i20;
                                                                                                                                SnapshotStateList snapshotStateList7 = snapshotStateList6;
                                                                                                                                if (zBooleanValue4) {
                                                                                                                                    boolean z32 = z23;
                                                                                                                                    if (!z32 && snapshotStateList7.size() < 5) {
                                                                                                                                        snapshotStateList7.add(Integer.valueOf(i25));
                                                                                                                                    } else if (!z32) {
                                                                                                                                        mutableState64.setValue(Boolean.TRUE);
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    mutableState65.setValue(Boolean.TRUE);
                                                                                                                                    snapshotStateList7.add(Integer.valueOf(i25));
                                                                                                                                }
                                                                                                                                return Unit.INSTANCE;
                                                                                                                            }
                                                                                                                        };
                                                                                                                        gapComposer8.updateRememberedValue(obj51);
                                                                                                                    } else {
                                                                                                                        lyricsEntry4 = lyricsEntry5;
                                                                                                                        obj51 = objRememberedValue60;
                                                                                                                        f2 = fValueOf;
                                                                                                                        gapComposer8 = gapComposer13;
                                                                                                                        modifier3 = modifierClip;
                                                                                                                        companion2 = companion5;
                                                                                                                        z23 = zContains;
                                                                                                                    }
                                                                                                                    Function0 function08 = (Function0) obj51;
                                                                                                                    boolean zChanged28 = gapComposer8.changed(mutableState63) | gapComposer8.changed(z23) | ((i23 > 32 && gapComposer8.changed(i20)) || (i22 & 48) == 32);
                                                                                                                    boolean z32 = z21;
                                                                                                                    boolean zChanged29 = zChanged28 | gapComposer8.changed(z32) | gapComposer8.changed(mutableState53) | gapComposer8.changed(z22);
                                                                                                                    State state4 = state2;
                                                                                                                    boolean zChanged30 = zChanged29 | gapComposer8.changed(state4) | gapComposer8.changedInstance(playerConnection7) | gapComposer8.changedInstance(lyricsEntry4) | gapComposer8.changedInstance(coroutineScope10);
                                                                                                                    final List list9 = list8;
                                                                                                                    boolean zChangedInstance8 = zChanged30 | gapComposer8.changedInstance(list9) | gapComposer8.changed(z20) | gapComposer8.changed(lazyListState10) | gapComposer8.changed(parcelableSnapshotMutableLongState10);
                                                                                                                    Object objRememberedValue61 = gapComposer8.rememberedValue();
                                                                                                                    if (zChangedInstance8 || objRememberedValue61 == neverEqualPolicy6) {
                                                                                                                        final boolean z33 = z20;
                                                                                                                        final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState11 = parcelableSnapshotMutableLongState10;
                                                                                                                        final SnapshotStateList snapshotStateList7 = snapshotStateList5;
                                                                                                                        final boolean z34 = z21;
                                                                                                                        final boolean z35 = z22;
                                                                                                                        final PlayerConnection playerConnection8 = playerConnection7;
                                                                                                                        GapComposer gapComposer14 = gapComposer8;
                                                                                                                        final CoroutineScope coroutineScope11 = coroutineScope10;
                                                                                                                        Float f14 = f2;
                                                                                                                        final MutableState mutableState65 = mutableState54;
                                                                                                                        final MutableState mutableState66 = mutableState53;
                                                                                                                        final State state5 = state2;
                                                                                                                        final LazyListState lazyListState11 = lazyListState10;
                                                                                                                        function07 = function08;
                                                                                                                        final boolean z36 = z23;
                                                                                                                        f3 = fValueOf2;
                                                                                                                        z24 = z32;
                                                                                                                        state3 = state4;
                                                                                                                        f4 = f14;
                                                                                                                        neverEqualPolicy4 = neverEqualPolicy6;
                                                                                                                        gapComposer9 = gapComposer14;
                                                                                                                        Function0 function09 = new Function0() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$13$4$1$4$itemModifier$2$1

                                                                                                                            /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
                                                                                                                            /* renamed from: com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$13$4$1$4$itemModifier$2$1$1, reason: invalid class name */
                                                                                                                            public final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                                                                                                                public final /* synthetic */ int $index;
                                                                                                                                public final /* synthetic */ boolean $isLyricsProviderShown;
                                                                                                                                public final /* synthetic */ LazyListState $lazyListState;
                                                                                                                                public final /* synthetic */ List $lines;
                                                                                                                                public int I$0;
                                                                                                                                public byte label;

                                                                                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                                                                                public AnonymousClass1(int i, LazyListState lazyListState, List list, boolean z, Continuation continuation) {
                                                                                                                                    super(2, continuation);
                                                                                                                                    this.$index = i;
                                                                                                                                    this.$lazyListState = lazyListState;
                                                                                                                                    this.$lines = list;
                                                                                                                                    this.$isLyricsProviderShown = z;
                                                                                                                                }

                                                                                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                                                                                public final Continuation create(Object obj, Continuation continuation) {
                                                                                                                                    return new AnonymousClass1(this.$index, this.$lazyListState, this.$lines, this.$isLyricsProviderShown, continuation);
                                                                                                                                }

                                                                                                                                @Override // kotlin.jvm.functions.Function2
                                                                                                                                public final Object invoke(Object obj, Object obj2) {
                                                                                                                                    return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                                                                                                                                }

                                                                                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                                                                                public final Object invokeSuspend(Object obj) {
                                                                                                                                    int iIntValue;
                                                                                                                                    Object next;
                                                                                                                                    byte b = this.label;
                                                                                                                                    Unit unit = Unit.INSTANCE;
                                                                                                                                    LazyListState lazyListState = this.$lazyListState;
                                                                                                                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                                                                                                                    if (b == 0) {
                                                                                                                                        ResultKt.throwOnFailure(obj);
                                                                                                                                        Integer numOriginalLyrics$resolveListScrollIndex = OriginalLyricsKt.OriginalLyrics$resolveListScrollIndex(this.$lines, this.$isLyricsProviderShown, lazyListState, this.$index);
                                                                                                                                        if (numOriginalLyrics$resolveListScrollIndex != null) {
                                                                                                                                            iIntValue = numOriginalLyrics$resolveListScrollIndex.intValue();
                                                                                                                                            this.I$0 = iIntValue;
                                                                                                                                            this.label = (byte) 1;
                                                                                                                                            if (LazyListState.scrollToItem$default(lazyListState, iIntValue, this) != coroutineSingletons) {
                                                                                                                                            }
                                                                                                                                            return coroutineSingletons;
                                                                                                                                        }
                                                                                                                                        return unit;
                                                                                                                                    }
                                                                                                                                    if (b != 1) {
                                                                                                                                        if (b == 2) {
                                                                                                                                            ResultKt.throwOnFailure(obj);
                                                                                                                                            return unit;
                                                                                                                                        }
                                                                                                                                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                                                                                                                        return null;
                                                                                                                                    }
                                                                                                                                    iIntValue = this.I$0;
                                                                                                                                    ResultKt.throwOnFailure(obj);
                                                                                                                                    Iterator it = lazyListState.getLayoutInfo().visibleItemsInfo.iterator();
                                                                                                                                    while (true) {
                                                                                                                                        if (!it.hasNext()) {
                                                                                                                                            next = null;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        next = it.next();
                                                                                                                                        if (((LazyListMeasuredItem) next).index == iIntValue) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) next;
                                                                                                                                    if (lazyListMeasuredItem != null) {
                                                                                                                                        int i = ((lazyListMeasuredItem.size / 2) + lazyListMeasuredItem.offset) - (((lazyListState.getLayoutInfo().viewportEndOffset - lazyListState.getLayoutInfo().viewportStartOffset) / 2) + lazyListState.getLayoutInfo().viewportStartOffset);
                                                                                                                                        if (Math.abs(i) > 10) {
                                                                                                                                            float f = i;
                                                                                                                                            TweenSpec tweenSpecTween$default = ArcSplineKt.tween$default(1500, 0, null, 6);
                                                                                                                                            this.I$0 = iIntValue;
                                                                                                                                            this.label = (byte) 2;
                                                                                                                                            if (ScrollableKt.animateScrollBy(lazyListState, f, tweenSpecTween$default, this) == coroutineSingletons) {
                                                                                                                                                return coroutineSingletons;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    return unit;
                                                                                                                                }
                                                                                                                            }

                                                                                                                            @Override // kotlin.jvm.functions.Function0
                                                                                                                            public final Object invoke() {
                                                                                                                                SongEntity songEntity2;
                                                                                                                                int i24 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                MutableState mutableState67 = mutableState63;
                                                                                                                                if (((Boolean) mutableState67.getValue()).booleanValue()) {
                                                                                                                                    boolean z37 = z36;
                                                                                                                                    int i25 = i14;
                                                                                                                                    SnapshotStateList snapshotStateList8 = snapshotStateList7;
                                                                                                                                    if (z37) {
                                                                                                                                        snapshotStateList8.remove(Integer.valueOf(i25));
                                                                                                                                        if (snapshotStateList8.isEmpty()) {
                                                                                                                                            mutableState67.setValue(Boolean.FALSE);
                                                                                                                                        }
                                                                                                                                    } else if (snapshotStateList8.size() < 5) {
                                                                                                                                        snapshotStateList8.add(Integer.valueOf(i25));
                                                                                                                                    } else {
                                                                                                                                        mutableState65.setValue(Boolean.TRUE);
                                                                                                                                    }
                                                                                                                                } else if (z34 && ((Boolean) mutableState66.getValue()).booleanValue() && !z35) {
                                                                                                                                    Song song2 = (Song) state5.getValue();
                                                                                                                                    long j7 = lyricsEntry4.time - ((song2 == null || (songEntity2 = song2.song) == null) ? 0 : songEntity2.lyricsOffset);
                                                                                                                                    if (j7 < 0) {
                                                                                                                                        j7 = 0;
                                                                                                                                    }
                                                                                                                                    playerConnection8.seekTo(j7);
                                                                                                                                    AwaitKt.launch$default(coroutineScope11, null, null, new AnonymousClass1(i14, lazyListState11, list9, z33, null), 3);
                                                                                                                                    parcelableSnapshotMutableLongState11.setLongValue(0L);
                                                                                                                                }
                                                                                                                                return Unit.INSTANCE;
                                                                                                                            }
                                                                                                                        };
                                                                                                                        i20 = i14;
                                                                                                                        mutableState63 = mutableState63;
                                                                                                                        z23 = z36;
                                                                                                                        gapComposer9.updateRememberedValue(function09);
                                                                                                                        objRememberedValue61 = function09;
                                                                                                                    } else {
                                                                                                                        function07 = function08;
                                                                                                                        z24 = z32;
                                                                                                                        state3 = state4;
                                                                                                                        gapComposer9 = gapComposer8;
                                                                                                                        f3 = fValueOf2;
                                                                                                                        f4 = f2;
                                                                                                                        neverEqualPolicy4 = neverEqualPolicy6;
                                                                                                                    }
                                                                                                                    Modifier modifierM48combinedClickablehoGz1lA$default = ImageKt.m48combinedClickablehoGz1lA$default(modifier3, true, function07, (Function0) objRememberedValue61, 238);
                                                                                                                    if (z23 && OriginalLyricsKt.OriginalLyrics$lambda$85(mutableState63)) {
                                                                                                                        gapComposer9.startReplaceGroup(-1118754650);
                                                                                                                        long j7 = ((MaterialTheme$Values) gapComposer9.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                                                                                                        jColor = ColorKt.Color(Color.m485getRedimpl(j7), Color.m484getGreenimpl(j7), Color.m482getBlueimpl(j7), 0.3f, Color.m483getColorSpaceimpl(j7));
                                                                                                                        gapComposer9.endReplaceGroup();
                                                                                                                    } else {
                                                                                                                        gapComposer9.startReplaceGroup(-1118535232);
                                                                                                                        gapComposer9.endReplaceGroup();
                                                                                                                        jColor = 0;
                                                                                                                    }
                                                                                                                    Modifier modifierM136paddingVpY3zN4 = OffsetKt.m136paddingVpY3zN4(ImageKt.m39backgroundbw27NRU(modifierM48combinedClickablehoGz1lA$default, jColor, ColorKt.RectangleShape), 24.0f, 8.0f);
                                                                                                                    int i24 = intValue;
                                                                                                                    long j8 = (i24 < 0 || i24 >= list9.size()) ? -1L : ((LyricsEntry) list9.get(i24)).time;
                                                                                                                    long j9 = lyricsEntry4.time;
                                                                                                                    boolean z37 = lyricsEntry4.isBackground;
                                                                                                                    String str14 = lyricsEntry4.agent;
                                                                                                                    List list10 = lyricsEntry4.words;
                                                                                                                    boolean z38 = j9 == j8;
                                                                                                                    boolean z39 = i20 == i24;
                                                                                                                    boolean z40 = z38 && i24 >= 0;
                                                                                                                    float f15 = 0.5f;
                                                                                                                    GapComposer gapComposer15 = gapComposer9;
                                                                                                                    final AnimateAsState animateAsStateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState((!z24 || (OriginalLyricsKt.OriginalLyrics$lambda$85(mutableState63) && z23) || z39 || z40) ? 1.0f : 0.5f, ArcSplineKt.tween$default(400, 0, null, 6), null, gapComposer15, 48, 28);
                                                                                                                    final AnimateAsState animateAsStateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState((z39 || z40) ? 1.05f : 1.0f, ArcSplineKt.tween$default(400, 0, null, 6), null, gapComposer15, 48, 28);
                                                                                                                    GapComposer gapComposer16 = gapComposer15;
                                                                                                                    MutableState mutableState67 = mutableState52;
                                                                                                                    if (z37) {
                                                                                                                        mutableState60 = mutableState67;
                                                                                                                        z25 = z37;
                                                                                                                        horizontal = horizontal2;
                                                                                                                        i16 = 2;
                                                                                                                    } else {
                                                                                                                        if (Intrinsics.areEqual(str14, "v1")) {
                                                                                                                            horizontal2 = Alignment.Companion.Start;
                                                                                                                        } else if (Intrinsics.areEqual(str14, "v2")) {
                                                                                                                            horizontal2 = Alignment.Companion.End;
                                                                                                                        } else if (!Intrinsics.areEqual(str14, "v1000")) {
                                                                                                                            mutableState60 = mutableState67;
                                                                                                                            int iOrdinal = ((LyricsPosition) mutableState67.getValue()).ordinal();
                                                                                                                            if (iOrdinal != 0) {
                                                                                                                                z25 = z37;
                                                                                                                                if (iOrdinal != 1) {
                                                                                                                                    i16 = 2;
                                                                                                                                    if (iOrdinal != 2) {
                                                                                                                                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                                                                                                        return;
                                                                                                                                    }
                                                                                                                                    horizontal2 = Alignment.Companion.End;
                                                                                                                                } else {
                                                                                                                                    i16 = 2;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                z25 = z37;
                                                                                                                                i16 = 2;
                                                                                                                                horizontal2 = Alignment.Companion.Start;
                                                                                                                            }
                                                                                                                            horizontal = horizontal2;
                                                                                                                        }
                                                                                                                        mutableState60 = mutableState67;
                                                                                                                        z25 = z37;
                                                                                                                        horizontal = horizontal2;
                                                                                                                        i16 = 2;
                                                                                                                    }
                                                                                                                    if (z25) {
                                                                                                                        i17 = 3;
                                                                                                                    } else if (Intrinsics.areEqual(str14, "v1")) {
                                                                                                                        i17 = 1;
                                                                                                                    } else {
                                                                                                                        if (!Intrinsics.areEqual(str14, "v2")) {
                                                                                                                            if (!Intrinsics.areEqual(str14, "v1000")) {
                                                                                                                                int iOrdinal2 = ((LyricsPosition) mutableState60.getValue()).ordinal();
                                                                                                                                if (iOrdinal2 != 0) {
                                                                                                                                    if (iOrdinal2 != 1) {
                                                                                                                                        if (iOrdinal2 != i16) {
                                                                                                                                            PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                                                                                                            return;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                i17 = 1;
                                                                                                                            }
                                                                                                                            i17 = 3;
                                                                                                                        }
                                                                                                                        i17 = i16;
                                                                                                                    }
                                                                                                                    final float f16 = z25 ? 0.85f : 1.0f;
                                                                                                                    boolean zChangedInstance9 = gapComposer16.changedInstance(lyricsEntry4) | gapComposer16.changed(animateAsStateAnimateFloatAsState) | gapComposer16.changed(animateAsStateAnimateFloatAsState2) | gapComposer16.changed(f16);
                                                                                                                    Object objRememberedValue62 = gapComposer16.rememberedValue();
                                                                                                                    if (!zChangedInstance9) {
                                                                                                                        neverEqualPolicy5 = neverEqualPolicy4;
                                                                                                                        if (objRememberedValue62 == neverEqualPolicy5) {
                                                                                                                        }
                                                                                                                        Modifier modifierGraphicsLayer2 = ColorKt.graphicsLayer(modifierM136paddingVpY3zN4, (Function1) objRememberedValue62);
                                                                                                                        ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(OffsetKt.Top, horizontal, gapComposer16, 0);
                                                                                                                        int iHashCode22 = Long.hashCode(Stack.getCurrentCompositeKeyHashCode(gapComposer16));
                                                                                                                        CompositionLocalMap currentCompositionLocalMap2 = gapComposer16.getCurrentCompositionLocalMap();
                                                                                                                        Modifier modifierMaterializeModifier22 = ZIndexModifierKt.materializeModifier(gapComposer16, modifierGraphicsLayer2);
                                                                                                                        ComposeUiNode.Companion.getClass();
                                                                                                                        gapComposer16.startReusableNode();
                                                                                                                        if (gapComposer16.getInserting()) {
                                                                                                                            gapComposer16.useNode();
                                                                                                                        } else {
                                                                                                                            gapComposer16.createNode(LayoutNode.Constructor);
                                                                                                                        }
                                                                                                                        Stack.m390setimpl(gapComposer16, columnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                                                                        Stack.m390setimpl(gapComposer16, currentCompositionLocalMap2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                                                                        Stack.m390setimpl(gapComposer16, Integer.valueOf(iHashCode22), ComposeUiNode.Companion.SetCompositeKeyHash);
                                                                                                                        Stack.m389reconcileimpl(gapComposer16);
                                                                                                                        Stack.m390setimpl(gapComposer16, modifierMaterializeModifier22, ComposeUiNode.Companion.SetModifier);
                                                                                                                        z26 = (!z39 || z40) && z24;
                                                                                                                        long j102 = j4;
                                                                                                                        if (z26) {
                                                                                                                            jColor2 = ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), z25 ? 0.5f : 0.7f, Color.m483getColorSpaceimpl(j102));
                                                                                                                        } else {
                                                                                                                            if (!z25) {
                                                                                                                                j5 = j102;
                                                                                                                                strOriginalLyrics$lambda$109$3$0$3$5$0 = OriginalLyricsKt.OriginalLyrics$lambda$109$3$0$3$5$0(FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry4.romanizedTextFlow, gapComposer16));
                                                                                                                                boolean z41 = strOriginalLyrics$lambda$109$3$0$3$5$0 != null;
                                                                                                                                mutableState61 = mutableState55;
                                                                                                                                String str15 = (((Boolean) mutableState61.getValue()).booleanValue() && z41) ? strOriginalLyrics$lambda$109$3$0$3$5$0 : lyricsEntry4.text;
                                                                                                                                if (((Boolean) mutableState61.getValue()).booleanValue() && z41) {
                                                                                                                                    strOriginalLyrics$lambda$109$3$0$3$5$0 = lyricsEntry4.text;
                                                                                                                                }
                                                                                                                                z27 = ((((Boolean) mutableState61.getValue()).booleanValue() && z41) || list10 == null || !(list10.isEmpty() ^ true)) ? false : true;
                                                                                                                                float f1722 = 0.85f;
                                                                                                                                MutableState mutableState6822 = mutableState56;
                                                                                                                                float f1822 = 0.35f;
                                                                                                                                MutableState mutableState6922 = mutableState58;
                                                                                                                                int i2522 = i17;
                                                                                                                                MutableState mutableState7022 = mutableState57;
                                                                                                                                String str1622 = strOriginalLyrics$lambda$109$3$0$3$5$0;
                                                                                                                                long j1122 = longValue;
                                                                                                                                if (z27 && OriginalLyricsKt.OriginalLyrics$lambda$7(mutableState6822) == LyricsAnimationStyle.NONE) {
                                                                                                                                    gapComposer16.startReplaceGroup(847218348);
                                                                                                                                    builder = new AnnotatedString.Builder();
                                                                                                                                    if (list10 != null) {
                                                                                                                                        int i26 = 0;
                                                                                                                                        for (Object obj52 : list10) {
                                                                                                                                            int i27 = i26 + 1;
                                                                                                                                            if (i26 < 0) {
                                                                                                                                                CollectionsKt__IterablesKt.throwIndexOverflow();
                                                                                                                                                throw null;
                                                                                                                                            }
                                                                                                                                            WordTimestamp wordTimestamp = (WordTimestamp) obj52;
                                                                                                                                            long j12 = (long) (wordTimestamp.startTime * 1000.0d);
                                                                                                                                            long j13 = (long) (wordTimestamp.endTime * 1000.0d);
                                                                                                                                            long j14 = j13 - j12;
                                                                                                                                            boolean z42 = z26 && j1122 >= j12 && j1122 <= j13;
                                                                                                                                            boolean z43 = z26 && j1122 > j13;
                                                                                                                                            if (!z26) {
                                                                                                                                                f12 = 1.0f;
                                                                                                                                                f13 = CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                                                                            } else if (z43) {
                                                                                                                                                f12 = 1.0f;
                                                                                                                                                f13 = 1.0f;
                                                                                                                                            } else if (!z42 || j14 <= 0) {
                                                                                                                                                f12 = 1.0f;
                                                                                                                                                f13 = 0.0f;
                                                                                                                                            } else {
                                                                                                                                                float f19 = (j1122 - j12) / j14;
                                                                                                                                                f12 = 1.0f;
                                                                                                                                                float fCoerceIn2 = UuidKt.coerceIn(f19, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                                                                                                                f13 = (3.0f - (fCoerceIn2 * 2.0f)) * fCoerceIn2 * fCoerceIn2;
                                                                                                                                            }
                                                                                                                                            long jColor3 = ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), !z26 ? 0.7f : z43 ? f12 : z42 ? (f13 * 0.5f) + 0.5f : 0.35f, Color.m483getColorSpaceimpl(j102));
                                                                                                                                            FontWeight fontWeight = (z26 && !z43) ? z42 ? FontWeight.ExtraBold : FontWeight.Medium : FontWeight.Bold;
                                                                                                                                            iPushStyle = builder.pushStyle(new SpanStyle(jColor3, 0L, fontWeight, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65530));
                                                                                                                                            try {
                                                                                                                                                builder.append(wordTimestamp.text);
                                                                                                                                                builder.pop(iPushStyle);
                                                                                                                                                if (i26 < list10.size() - 1) {
                                                                                                                                                    builder.append(ServerSentEventKt.SPACE);
                                                                                                                                                }
                                                                                                                                                i26 = i27;
                                                                                                                                            } finally {
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    TextKt.m353TextZ58ophY(builder.toAnnotatedString(), null, 0L, IntMath.getSp(((Number) mutableState7022.getValue()).floatValue()), null, 0L, TextAlign.m773boximpl(i2522), IntMath.getSp(((Number) mutableState6922.getValue()).floatValue() * ((Number) mutableState7022.getValue()).floatValue()), 0, false, 0, 0, null, null, null, gapComposer16, 0, 0, 521198);
                                                                                                                                    gapComposer16.endReplaceGroup();
                                                                                                                                } else {
                                                                                                                                    float f202 = 0.2f;
                                                                                                                                    Shadow shadow42 = Shadow.None;
                                                                                                                                    float f212 = 0.4f;
                                                                                                                                    if (!z27 && OriginalLyricsKt.OriginalLyrics$lambda$7(mutableState6822) == LyricsAnimationStyle.FADE) {
                                                                                                                                        gapComposer16.startReplaceGroup(851204979);
                                                                                                                                        builder = new AnnotatedString.Builder();
                                                                                                                                        if (list10 != null) {
                                                                                                                                            int i28 = 0;
                                                                                                                                            for (Object obj53 : list10) {
                                                                                                                                                int i29 = i28 + 1;
                                                                                                                                                if (i28 < 0) {
                                                                                                                                                    CollectionsKt__IterablesKt.throwIndexOverflow();
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                WordTimestamp wordTimestamp2 = (WordTimestamp) obj53;
                                                                                                                                                long j15 = (long) (wordTimestamp2.startTime * 1000.0d);
                                                                                                                                                long j16 = (long) (wordTimestamp2.endTime * 1000.0d);
                                                                                                                                                long j17 = j16 - j15;
                                                                                                                                                boolean z44 = z26 && j1122 >= j15 && j1122 <= j16;
                                                                                                                                                boolean z45 = z26 && j1122 > j16;
                                                                                                                                                if (!z44 || j17 <= 0) {
                                                                                                                                                    f11 = z45 ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                                                                                } else {
                                                                                                                                                    float fCoerceIn3 = UuidKt.coerceIn((j1122 - j15) / j17, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                                                                                                                    f11 = fCoerceIn3 * fCoerceIn3 * (3.0f - (fCoerceIn3 * 2.0f));
                                                                                                                                                }
                                                                                                                                                long jColor4 = ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), !z26 ? 0.55f : z45 ? 1.0f : z44 ? (f11 * 0.6f) + 0.4f : 0.4f, Color.m483getColorSpaceimpl(j102));
                                                                                                                                                FontWeight fontWeight2 = (z26 && !z45) ? z44 ? FontWeight.ExtraBold : FontWeight.Medium : FontWeight.Bold;
                                                                                                                                                FontWeight fontWeight3 = fontWeight2;
                                                                                                                                                try {
                                                                                                                                                    if (z44 && f11 > 0.2f) {
                                                                                                                                                        ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), f11 * 0.35f, Color.m483getColorSpaceimpl(j102));
                                                                                                                                                        int i30 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                                    } else if (z45) {
                                                                                                                                                        ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.15f, Color.m483getColorSpaceimpl(j102));
                                                                                                                                                        int i31 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                                    } else {
                                                                                                                                                        shadow3 = null;
                                                                                                                                                        iPushStyle = builder.pushStyle(new SpanStyle(jColor4, 0L, fontWeight3, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow3, 57338));
                                                                                                                                                        builder.append(wordTimestamp2.text);
                                                                                                                                                        builder.pop(iPushStyle);
                                                                                                                                                        if (i28 >= list10.size() - 1) {
                                                                                                                                                            builder.append(ServerSentEventKt.SPACE);
                                                                                                                                                        }
                                                                                                                                                        i28 = i29;
                                                                                                                                                    }
                                                                                                                                                    builder.append(wordTimestamp2.text);
                                                                                                                                                    builder.pop(iPushStyle);
                                                                                                                                                    if (i28 >= list10.size() - 1) {
                                                                                                                                                    }
                                                                                                                                                    i28 = i29;
                                                                                                                                                } finally {
                                                                                                                                                }
                                                                                                                                                shadow3 = shadow42;
                                                                                                                                                iPushStyle = builder.pushStyle(new SpanStyle(jColor4, 0L, fontWeight3, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow3, 57338));
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        TextKt.m353TextZ58ophY(builder.toAnnotatedString(), null, 0L, IntMath.getSp(((Number) mutableState7022.getValue()).floatValue()), null, 0L, TextAlign.m773boximpl(i2522), IntMath.getSp(((Number) mutableState6922.getValue()).floatValue() * ((Number) mutableState7022.getValue()).floatValue()), 0, false, 0, 0, null, null, null, gapComposer16, 0, 0, 521198);
                                                                                                                                        gapComposer16.endReplaceGroup();
                                                                                                                                    } else {
                                                                                                                                        if (z27 || OriginalLyricsKt.OriginalLyrics$lambda$7(mutableState6822) != LyricsAnimationStyle.GLOW) {
                                                                                                                                            float f222 = 0.95f;
                                                                                                                                            if (!z27) {
                                                                                                                                                float f23 = 0.03f;
                                                                                                                                                if (OriginalLyricsKt.OriginalLyrics$lambda$7(mutableState6822) == LyricsAnimationStyle.SLIDE) {
                                                                                                                                                    gapComposer16.startReplaceGroup(861336306);
                                                                                                                                                    builder = new AnnotatedString.Builder();
                                                                                                                                                    if (list10 != null) {
                                                                                                                                                        Iterator it4 = list10.iterator();
                                                                                                                                                        int i32 = 0;
                                                                                                                                                        while (it4.hasNext()) {
                                                                                                                                                            Object next = it4.next();
                                                                                                                                                            int i33 = i32 + 1;
                                                                                                                                                            if (i32 < 0) {
                                                                                                                                                                CollectionsKt__IterablesKt.throwIndexOverflow();
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            WordTimestamp wordTimestamp3 = (WordTimestamp) next;
                                                                                                                                                            long j18 = (long) (wordTimestamp3.startTime * 1000.0d);
                                                                                                                                                            long j19 = (long) (wordTimestamp3.endTime * 1000.0d);
                                                                                                                                                            long j20 = j19 - j18;
                                                                                                                                                            boolean z46 = z26 && j1122 >= j18 && j1122 < j19;
                                                                                                                                                            if (!z26 || j1122 < j19) {
                                                                                                                                                                gapComposer11 = gapComposer16;
                                                                                                                                                                j6 = j8;
                                                                                                                                                                z31 = !z26 && lyricsEntry4.time < j6;
                                                                                                                                                                if (z46 || j20 <= 0) {
                                                                                                                                                                    it3 = it4;
                                                                                                                                                                    f8 = f4;
                                                                                                                                                                    f9 = f3;
                                                                                                                                                                    if (z31 || !z26) {
                                                                                                                                                                        iPushStyle = builder.pushStyle(new SpanStyle(z26 ? j5 : ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.35f, Color.m483getColorSpaceimpl(j102)), 0L, FontWeight.Medium, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65530));
                                                                                                                                                                        try {
                                                                                                                                                                            builder.append(wordTimestamp3.text);
                                                                                                                                                                            if (i32 < list10.size() - 1) {
                                                                                                                                                                                builder.append(ServerSentEventKt.SPACE);
                                                                                                                                                                            }
                                                                                                                                                                            i32 = i33;
                                                                                                                                                                            f3 = f9;
                                                                                                                                                                            f4 = f8;
                                                                                                                                                                            it4 = it3;
                                                                                                                                                                            gapComposer16 = gapComposer11;
                                                                                                                                                                            j8 = j6;
                                                                                                                                                                            f212 = 0.4f;
                                                                                                                                                                            f23 = 0.03f;
                                                                                                                                                                        } finally {
                                                                                                                                                                        }
                                                                                                                                                                    } else {
                                                                                                                                                                        FontWeight fontWeight4 = FontWeight.Bold;
                                                                                                                                                                        long j21 = j4;
                                                                                                                                                                        ColorKt.Color(Color.m485getRedimpl(j21), Color.m484getGreenimpl(j21), Color.m482getBlueimpl(j21), f212, Color.m483getColorSpaceimpl(j21));
                                                                                                                                                                        Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                                                                        Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                                                                        int i34 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                                                        iPushStyle = builder.pushStyle(new SpanStyle(j21, 0L, fontWeight4, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow42, 57338));
                                                                                                                                                                        try {
                                                                                                                                                                            builder.append(wordTimestamp3.text);
                                                                                                                                                                        } finally {
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    float fCoerceIn4 = UuidKt.coerceIn((j1122 - j18) / j20, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                                                                                                                                    float fCoerceIn5 = UuidKt.coerceIn((fCoerceIn4 * 0.7f) + 0.3f + UuidKt.coerceIn(((float) Math.sin(((r11 % 3000) / 3000.0f) * 3.1415927f * 2.0f)) * f23, CropImageView.DEFAULT_ASPECT_RATIO, f23), CropImageView.DEFAULT_ASPECT_RATIO, 1.1f);
                                                                                                                                                                    f9 = f3;
                                                                                                                                                                    Pair pair = ResultKt.to(f9, Color.m478boximpl(j102));
                                                                                                                                                                    it3 = it4;
                                                                                                                                                                    Pair pair2 = ResultKt.to(Float.valueOf(UuidKt.coerceIn(fCoerceIn4 * 0.95f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(j102));
                                                                                                                                                                    Pair pair3 = ResultKt.to(Float.valueOf(fCoerceIn4), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.9f, Color.m483getColorSpaceimpl(j102))));
                                                                                                                                                                    Pair pair4 = ResultKt.to(Float.valueOf(UuidKt.coerceIn(0.02f + fCoerceIn4, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.5f, Color.m483getColorSpaceimpl(j102))));
                                                                                                                                                                    Pair pair5 = ResultKt.to(Float.valueOf(UuidKt.coerceIn(fCoerceIn4 + 0.08f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.35f, Color.m483getColorSpaceimpl(j102))));
                                                                                                                                                                    f8 = f4;
                                                                                                                                                                    Pair[] pairArr = {pair, pair2, pair3, pair4, pair5, ResultKt.to(f8, Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.35f, Color.m483getColorSpaceimpl(j102))))};
                                                                                                                                                                    LinearGradient linearGradientM9linearGradientmHitzGk = Lock.m9linearGradientmHitzGk((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) << 32) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) & 4294967295L), (Float.floatToRawIntBits(Float.POSITIVE_INFINITY) << 32) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) & 4294967295L));
                                                                                                                                                                    FontWeight fontWeight5 = FontWeight.ExtraBold;
                                                                                                                                                                    ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), fCoerceIn5 * f212, Color.m483getColorSpaceimpl(j102));
                                                                                                                                                                    Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                                                                    Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                                                                    int i35 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                                                    iPushStyle = builder.pushStyle(new SpanStyle(linearGradientM9linearGradientmHitzGk, fontWeight5, 114678));
                                                                                                                                                                    try {
                                                                                                                                                                        builder.append(wordTimestamp3.text);
                                                                                                                                                                    } finally {
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                if (i32 < list10.size() - 1) {
                                                                                                                                                                }
                                                                                                                                                                i32 = i33;
                                                                                                                                                                f3 = f9;
                                                                                                                                                                f4 = f8;
                                                                                                                                                                it4 = it3;
                                                                                                                                                                gapComposer16 = gapComposer11;
                                                                                                                                                                j8 = j6;
                                                                                                                                                                f212 = 0.4f;
                                                                                                                                                                f23 = 0.03f;
                                                                                                                                                            } else {
                                                                                                                                                                gapComposer11 = gapComposer16;
                                                                                                                                                                j6 = j8;
                                                                                                                                                            }
                                                                                                                                                            if (z46) {
                                                                                                                                                                it3 = it4;
                                                                                                                                                                f8 = f4;
                                                                                                                                                                f9 = f3;
                                                                                                                                                                if (z31) {
                                                                                                                                                                }
                                                                                                                                                                iPushStyle = builder.pushStyle(new SpanStyle(z26 ? j5 : ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.35f, Color.m483getColorSpaceimpl(j102)), 0L, FontWeight.Medium, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65530));
                                                                                                                                                                builder.append(wordTimestamp3.text);
                                                                                                                                                            }
                                                                                                                                                            if (i32 < list10.size() - 1) {
                                                                                                                                                            }
                                                                                                                                                            i32 = i33;
                                                                                                                                                            f3 = f9;
                                                                                                                                                            f4 = f8;
                                                                                                                                                            it4 = it3;
                                                                                                                                                            gapComposer16 = gapComposer11;
                                                                                                                                                            j8 = j6;
                                                                                                                                                            f212 = 0.4f;
                                                                                                                                                            f23 = 0.03f;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    GapComposer gapComposer17 = gapComposer16;
                                                                                                                                                    TextKt.m353TextZ58ophY(builder.toAnnotatedString(), null, 0L, IntMath.getSp(((Number) mutableState7022.getValue()).floatValue()), null, 0L, TextAlign.m773boximpl(i2522), IntMath.getSp(((Number) mutableState6922.getValue()).floatValue() * ((Number) mutableState7022.getValue()).floatValue()), 0, false, 0, 0, null, null, null, gapComposer17, 0, 0, 521198);
                                                                                                                                                    gapComposer16 = gapComposer17;
                                                                                                                                                    gapComposer16.endReplaceGroup();
                                                                                                                                                } else {
                                                                                                                                                    long j22 = j8;
                                                                                                                                                    Float f24 = f4;
                                                                                                                                                    Float f25 = f3;
                                                                                                                                                    if (z27) {
                                                                                                                                                        f5 = 0.1f;
                                                                                                                                                        if (OriginalLyricsKt.OriginalLyrics$lambda$7(mutableState6822) == LyricsAnimationStyle.KARAOKE) {
                                                                                                                                                            gapComposer16.startReplaceGroup(867827210);
                                                                                                                                                            builder = new AnnotatedString.Builder();
                                                                                                                                                            if (list10 != null) {
                                                                                                                                                                Iterator it5 = list10.iterator();
                                                                                                                                                                int i36 = 0;
                                                                                                                                                                while (it5.hasNext()) {
                                                                                                                                                                    Object next2 = it5.next();
                                                                                                                                                                    int i37 = i36 + 1;
                                                                                                                                                                    if (i36 < 0) {
                                                                                                                                                                        CollectionsKt__IterablesKt.throwIndexOverflow();
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    WordTimestamp wordTimestamp4 = (WordTimestamp) next2;
                                                                                                                                                                    long j23 = (long) (wordTimestamp4.startTime * 1000.0d);
                                                                                                                                                                    long j24 = (long) (wordTimestamp4.endTime * 1000.0d);
                                                                                                                                                                    long j25 = j24 - j23;
                                                                                                                                                                    boolean z47 = z26 && j1122 >= j23 && j1122 < j24;
                                                                                                                                                                    if (!z26 || j1122 < j24) {
                                                                                                                                                                        z29 = z26;
                                                                                                                                                                        mutableState62 = mutableState6922;
                                                                                                                                                                        z30 = !z26 && lyricsEntry4.time < j22;
                                                                                                                                                                        if (z47 || j25 <= 0) {
                                                                                                                                                                            it2 = it5;
                                                                                                                                                                            if (z30 || !z29) {
                                                                                                                                                                                iPushStyle = builder.pushStyle(new SpanStyle(z29 ? j5 : ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.4f, Color.m483getColorSpaceimpl(j102)), 0L, FontWeight.Medium, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65530));
                                                                                                                                                                                try {
                                                                                                                                                                                    builder.append(wordTimestamp4.text);
                                                                                                                                                                                } finally {
                                                                                                                                                                                }
                                                                                                                                                                            } else {
                                                                                                                                                                                FontWeight fontWeight6 = FontWeight.Bold;
                                                                                                                                                                                long j26 = j4;
                                                                                                                                                                                ColorKt.Color(Color.m485getRedimpl(j26), Color.m484getGreenimpl(j26), Color.m482getBlueimpl(j26), 0.25f, Color.m483getColorSpaceimpl(j26));
                                                                                                                                                                                int i38 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                                                                iPushStyle = builder.pushStyle(new SpanStyle(j26, 0L, fontWeight6, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow42, 57338));
                                                                                                                                                                                try {
                                                                                                                                                                                    builder.append(wordTimestamp4.text);
                                                                                                                                                                                } finally {
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                            float fCoerceIn6 = UuidKt.coerceIn((j1122 - j23) / j25, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                                                                                                                                            float f26 = (3.0f - (fCoerceIn6 * 2.0f)) * fCoerceIn6 * fCoerceIn6;
                                                                                                                                                                            float f27 = f26 * f26;
                                                                                                                                                                            it2 = it5;
                                                                                                                                                                            Pair[] pairArr2 = {ResultKt.to(f25, Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.4f, Color.m483getColorSpaceimpl(j102)))), ResultKt.to(Float.valueOf(UuidKt.coerceIn(f26 * 0.6f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.75f, Color.m483getColorSpaceimpl(j102)))), ResultKt.to(Float.valueOf(UuidKt.coerceIn(f26 * f1722, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), f222, Color.m483getColorSpaceimpl(j102)))), ResultKt.to(Float.valueOf(f26), Color.m478boximpl(j102)), ResultKt.to(Float.valueOf(UuidKt.coerceIn(f26 + 0.03f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), f1722, Color.m483getColorSpaceimpl(j102)))), ResultKt.to(Float.valueOf(UuidKt.coerceIn(f26 + 0.1f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.5f, Color.m483getColorSpaceimpl(j102)))), ResultKt.to(f24, Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), f26 >= 0.9f ? 0.95f : 0.4f, Color.m483getColorSpaceimpl(j102))))};
                                                                                                                                                                            LinearGradient linearGradientM9linearGradientmHitzGk2 = Lock.m9linearGradientmHitzGk((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length), (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) << 32) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) & 4294967295L), (Float.floatToRawIntBits(Float.POSITIVE_INFINITY) << 32) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) & 4294967295L));
                                                                                                                                                                            ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), (f27 * 0.3f) + 0.5f, Color.m483getColorSpaceimpl(j102));
                                                                                                                                                                            int i39 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                                                            iPushStyle = builder.pushStyle(new SpanStyle(linearGradientM9linearGradientmHitzGk2, FontWeight.ExtraBold, 114678));
                                                                                                                                                                            try {
                                                                                                                                                                                builder.append(wordTimestamp4.text);
                                                                                                                                                                                builder.pop(iPushStyle);
                                                                                                                                                                            } finally {
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        if (i36 >= list10.size() - 1) {
                                                                                                                                                                            builder.append(ServerSentEventKt.SPACE);
                                                                                                                                                                        }
                                                                                                                                                                        i36 = i37;
                                                                                                                                                                        it5 = it2;
                                                                                                                                                                        z26 = z29;
                                                                                                                                                                        mutableState6922 = mutableState62;
                                                                                                                                                                        f1722 = 0.85f;
                                                                                                                                                                        f222 = 0.95f;
                                                                                                                                                                    } else {
                                                                                                                                                                        z29 = z26;
                                                                                                                                                                        mutableState62 = mutableState6922;
                                                                                                                                                                    }
                                                                                                                                                                    if (z47) {
                                                                                                                                                                        it2 = it5;
                                                                                                                                                                        if (z30) {
                                                                                                                                                                            iPushStyle = builder.pushStyle(new SpanStyle(z29 ? j5 : ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.4f, Color.m483getColorSpaceimpl(j102)), 0L, FontWeight.Medium, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 65530));
                                                                                                                                                                            builder.append(wordTimestamp4.text);
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    if (i36 >= list10.size() - 1) {
                                                                                                                                                                    }
                                                                                                                                                                    i36 = i37;
                                                                                                                                                                    it5 = it2;
                                                                                                                                                                    z26 = z29;
                                                                                                                                                                    mutableState6922 = mutableState62;
                                                                                                                                                                    f1722 = 0.85f;
                                                                                                                                                                    f222 = 0.95f;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            TextKt.m353TextZ58ophY(builder.toAnnotatedString(), null, 0L, IntMath.getSp(((Number) mutableState7022.getValue()).floatValue()), null, 0L, TextAlign.m773boximpl(i2522), IntMath.getSp(((Number) mutableState6922.getValue()).floatValue() * ((Number) mutableState7022.getValue()).floatValue()), 0, false, 0, 0, null, null, null, gapComposer16, 0, 0, 521198);
                                                                                                                                                            gapComposer16.endReplaceGroup();
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        f5 = 0.1f;
                                                                                                                                                    }
                                                                                                                                                    boolean z48 = z26;
                                                                                                                                                    if (z27 && OriginalLyricsKt.OriginalLyrics$lambda$7(mutableState6822) == LyricsAnimationStyle.APPLE) {
                                                                                                                                                        gapComposer16.startReplaceGroup(874414214);
                                                                                                                                                        builder = new AnnotatedString.Builder();
                                                                                                                                                        if (list10 != null) {
                                                                                                                                                            int i40 = 0;
                                                                                                                                                            for (Object obj54 : list10) {
                                                                                                                                                                int i41 = i40 + 1;
                                                                                                                                                                if (i40 < 0) {
                                                                                                                                                                    CollectionsKt__IterablesKt.throwIndexOverflow();
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                WordTimestamp wordTimestamp5 = (WordTimestamp) obj54;
                                                                                                                                                                long j27 = (long) (wordTimestamp5.startTime * 1000.0d);
                                                                                                                                                                long j28 = (long) (wordTimestamp5.endTime * 1000.0d);
                                                                                                                                                                long j29 = j28 - j27;
                                                                                                                                                                boolean z49 = z48 && j1122 >= j27 && j1122 < j28;
                                                                                                                                                                boolean z50 = (z48 && j1122 >= j28) || (!z48 && lyricsEntry4.time < j22);
                                                                                                                                                                if (!z49 || j29 <= 0) {
                                                                                                                                                                    gapComposer10 = gapComposer16;
                                                                                                                                                                    z28 = z50;
                                                                                                                                                                    fCoerceIn = z28 ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                                                                                                } else {
                                                                                                                                                                    gapComposer10 = gapComposer16;
                                                                                                                                                                    z28 = z50;
                                                                                                                                                                    fCoerceIn = UuidKt.coerceIn((j1122 - j27) / j29, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                                                                                                                                }
                                                                                                                                                                float f28 = (3.0f - (fCoerceIn * 2.0f)) * fCoerceIn * fCoerceIn;
                                                                                                                                                                long jColor5 = ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), !z48 ? 0.55f : z28 ? 1.0f : z49 ? (f28 * 0.45f) + 0.55f : 0.4f, Color.m483getColorSpaceimpl(j102));
                                                                                                                                                                FontWeight fontWeight7 = !z48 ? FontWeight.SemiBold : z28 ? FontWeight.Bold : z49 ? FontWeight.ExtraBold : FontWeight.Normal;
                                                                                                                                                                float f29 = f28 * f28;
                                                                                                                                                                try {
                                                                                                                                                                    if (z49) {
                                                                                                                                                                        ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), (f29 * 0.4f) + f202, Color.m483getColorSpaceimpl(j102));
                                                                                                                                                                        int i42 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                                                        f7 = f202;
                                                                                                                                                                    } else if (z28 && z48) {
                                                                                                                                                                        f7 = f202;
                                                                                                                                                                        ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), f7, Color.m483getColorSpaceimpl(j102));
                                                                                                                                                                        int i43 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                                                    } else {
                                                                                                                                                                        f7 = f202;
                                                                                                                                                                        shadow = null;
                                                                                                                                                                        iPushStyle = builder.pushStyle(new SpanStyle(jColor5, 0L, fontWeight7, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow, 57338));
                                                                                                                                                                        builder.append(wordTimestamp5.text);
                                                                                                                                                                        builder.pop(iPushStyle);
                                                                                                                                                                        if (i40 >= list10.size() - 1) {
                                                                                                                                                                            builder.append(ServerSentEventKt.SPACE);
                                                                                                                                                                        }
                                                                                                                                                                        i40 = i41;
                                                                                                                                                                        f202 = f7;
                                                                                                                                                                        gapComposer16 = gapComposer10;
                                                                                                                                                                    }
                                                                                                                                                                    builder.append(wordTimestamp5.text);
                                                                                                                                                                    builder.pop(iPushStyle);
                                                                                                                                                                    if (i40 >= list10.size() - 1) {
                                                                                                                                                                    }
                                                                                                                                                                    i40 = i41;
                                                                                                                                                                    f202 = f7;
                                                                                                                                                                    gapComposer16 = gapComposer10;
                                                                                                                                                                } finally {
                                                                                                                                                                }
                                                                                                                                                                shadow = shadow42;
                                                                                                                                                                iPushStyle = builder.pushStyle(new SpanStyle(jColor5, 0L, fontWeight7, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow, 57338));
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        GapComposer gapComposer18 = gapComposer16;
                                                                                                                                                        TextKt.m353TextZ58ophY(builder.toAnnotatedString(), null, 0L, IntMath.getSp(((Number) mutableState7022.getValue()).floatValue()), null, 0L, TextAlign.m773boximpl(i2522), IntMath.getSp(((Number) mutableState6922.getValue()).floatValue() * ((Number) mutableState7022.getValue()).floatValue()), 0, false, 0, 0, null, null, null, gapComposer18, 0, 0, 521198);
                                                                                                                                                        gapComposer16 = gapComposer18;
                                                                                                                                                        gapComposer16.endReplaceGroup();
                                                                                                                                                    } else {
                                                                                                                                                        MutableState mutableState71 = mutableState59;
                                                                                                                                                        if (z48 && ((Boolean) mutableState71.getValue()).booleanValue()) {
                                                                                                                                                            gapComposer16.startReplaceGroup(879945482);
                                                                                                                                                            Object objRememberedValue63 = gapComposer16.rememberedValue();
                                                                                                                                                            if (objRememberedValue63 == neverEqualPolicy5) {
                                                                                                                                                                f6 = CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                                                                                                objRememberedValue63 = ArcSplineKt.Animatable$default(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                                                                gapComposer16.updateRememberedValue(objRememberedValue63);
                                                                                                                                                            } else {
                                                                                                                                                                f6 = CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                                                                                            }
                                                                                                                                                            Animatable animatable = (Animatable) objRememberedValue63;
                                                                                                                                                            Object objRememberedValue64 = gapComposer16.rememberedValue();
                                                                                                                                                            if (objRememberedValue64 == neverEqualPolicy5) {
                                                                                                                                                                objRememberedValue64 = ArcSplineKt.Animatable$default(f6);
                                                                                                                                                                gapComposer16.updateRememberedValue(objRememberedValue64);
                                                                                                                                                            }
                                                                                                                                                            Animatable animatable2 = (Animatable) objRememberedValue64;
                                                                                                                                                            Integer numValueOf4 = Integer.valueOf(i14);
                                                                                                                                                            boolean zChangedInstance10 = gapComposer16.changedInstance(animatable);
                                                                                                                                                            Object objRememberedValue65 = gapComposer16.rememberedValue();
                                                                                                                                                            if (zChangedInstance10 || objRememberedValue65 == neverEqualPolicy5) {
                                                                                                                                                                objRememberedValue65 = new PlayingIndicatorKt$PlayingIndicator$1$1$1$1(animatable, null, (byte) 1);
                                                                                                                                                                gapComposer16.updateRememberedValue(objRememberedValue65);
                                                                                                                                                            }
                                                                                                                                                            Stack.LaunchedEffect(gapComposer16, numValueOf4, (Function2) objRememberedValue65);
                                                                                                                                                            boolean zChangedInstance11 = gapComposer16.changedInstance(animatable2);
                                                                                                                                                            Object objRememberedValue66 = gapComposer16.rememberedValue();
                                                                                                                                                            if (zChangedInstance11 || objRememberedValue66 == neverEqualPolicy5) {
                                                                                                                                                                objRememberedValue66 = new PlayingIndicatorKt$PlayingIndicator$1$1$1$1(animatable2, null, (byte) 2);
                                                                                                                                                                gapComposer16.updateRememberedValue(objRememberedValue66);
                                                                                                                                                            }
                                                                                                                                                            Stack.LaunchedEffect(gapComposer16, Unit.INSTANCE, (Function2) objRememberedValue66);
                                                                                                                                                            float fFloatValue = ((Number) animatable.getValue()).floatValue();
                                                                                                                                                            float fCoerceIn7 = UuidKt.coerceIn(UuidKt.coerceIn(((float) Math.sin(((Number) animatable2.getValue()).floatValue() * 3.1415927f)) * 0.15f, CropImageView.DEFAULT_ASPECT_RATIO, 0.15f) + fFloatValue, CropImageView.DEFAULT_ASPECT_RATIO, 1.2f);
                                                                                                                                                            Pair[] pairArr3 = {ResultKt.to(f25, Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.3f, Color.m483getColorSpaceimpl(j102)))), ResultKt.to(Float.valueOf(UuidKt.coerceIn(fFloatValue * 0.7f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.9f, Color.m483getColorSpaceimpl(j102)))), ResultKt.to(Float.valueOf(fFloatValue), Color.m478boximpl(j102)), ResultKt.to(Float.valueOf(UuidKt.coerceIn(fFloatValue + f5, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f)), Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.7f, Color.m483getColorSpaceimpl(j102)))), ResultKt.to(f24, Color.m478boximpl(ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), fFloatValue >= 1.0f ? 1.0f : 0.3f, Color.m483getColorSpaceimpl(j102))))};
                                                                                                                                                            LinearGradient linearGradientM9linearGradientmHitzGk3 = Lock.m9linearGradientmHitzGk((Pair[]) Arrays.copyOf(pairArr3, pairArr3.length), (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) << 32) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) & 4294967295L), (Float.floatToRawIntBits(Float.POSITIVE_INFINITY) << 32) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) & 4294967295L));
                                                                                                                                                            builder = new AnnotatedString.Builder();
                                                                                                                                                            ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), fCoerceIn7 * 0.8f, Color.m483getColorSpaceimpl(j102));
                                                                                                                                                            Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                                                            Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO);
                                                                                                                                                            iPushStyle = builder.pushStyle(new SpanStyle(linearGradientM9linearGradientmHitzGk3, null, 114686));
                                                                                                                                                            try {
                                                                                                                                                                builder.append(str15);
                                                                                                                                                                builder.pop(iPushStyle);
                                                                                                                                                                AnnotatedString annotatedString = builder.toAnnotatedString();
                                                                                                                                                                final float fSin = fFloatValue < 0.3f ? (((float) Math.sin(fFloatValue * 3.33f * 3.1415927f)) * 0.03f) + 1.0f : 1.0f;
                                                                                                                                                                long sp = IntMath.getSp(((Number) mutableState7022.getValue()).floatValue());
                                                                                                                                                                FontWeight fontWeight8 = FontWeight.ExtraBold;
                                                                                                                                                                long sp2 = IntMath.getSp(((Number) mutableState6922.getValue()).floatValue() * ((Number) mutableState7022.getValue()).floatValue());
                                                                                                                                                                boolean zChanged31 = gapComposer16.changed(fSin);
                                                                                                                                                                Object objRememberedValue67 = gapComposer16.rememberedValue();
                                                                                                                                                                if (zChanged31 || objRememberedValue67 == neverEqualPolicy5) {
                                                                                                                                                                    objRememberedValue67 = new Function1() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$13$4$1$4$2$3$1
                                                                                                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                                                                                                        public final Object invoke(Object obj55) {
                                                                                                                                                                            ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj55;
                                                                                                                                                                            reusableGraphicsLayerScope.getClass();
                                                                                                                                                                            float f30 = fSin;
                                                                                                                                                                            reusableGraphicsLayerScope.setScaleX(f30);
                                                                                                                                                                            reusableGraphicsLayerScope.setScaleY(f30);
                                                                                                                                                                            return Unit.INSTANCE;
                                                                                                                                                                        }
                                                                                                                                                                    };
                                                                                                                                                                    gapComposer16.updateRememberedValue(objRememberedValue67);
                                                                                                                                                                }
                                                                                                                                                                companion3 = companion2;
                                                                                                                                                                TextKt.m353TextZ58ophY(annotatedString, ColorKt.graphicsLayer(companion3, (Function1) objRememberedValue67), 0L, sp, fontWeight8, 0L, TextAlign.m773boximpl(i2522), sp2, 0, false, 0, 0, null, null, null, gapComposer16, 1572864, 0, 521132);
                                                                                                                                                                gapComposer16.endReplaceGroup();
                                                                                                                                                            } finally {
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            companion3 = companion2;
                                                                                                                                                            if (!z48 || ((Boolean) mutableState71.getValue()).booleanValue()) {
                                                                                                                                                                gapComposer16.startReplaceGroup(885719263);
                                                                                                                                                                TextKt.m352TextNvy7gAk(str15, null, j5, IntMath.getSp(((Number) mutableState7022.getValue()).floatValue()), null, FontWeight.Bold, null, 0L, TextAlign.m773boximpl(i2522), IntMath.getSp(((Number) mutableState6922.getValue()).floatValue() * ((Number) mutableState7022.getValue()).floatValue()), 0, false, 0, 0, null, gapComposer16, 1572864, 0, 258986);
                                                                                                                                                                gapComposer16.endReplaceGroup();
                                                                                                                                                            } else {
                                                                                                                                                                gapComposer16.startReplaceGroup(885165107);
                                                                                                                                                                TextKt.m352TextNvy7gAk(str15, null, j4, IntMath.getSp(((Number) mutableState7022.getValue()).floatValue()), null, FontWeight.ExtraBold, null, 0L, TextAlign.m773boximpl(i2522), IntMath.getSp(((Number) mutableState6922.getValue()).floatValue() * ((Number) mutableState7022.getValue()).floatValue()), 0, false, 0, 0, null, gapComposer16, 1572864, 0, 258986);
                                                                                                                                                                gapComposer16.endReplaceGroup();
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            songOriginalLyrics$lambda$21 = OriginalLyricsKt.OriginalLyrics$lambda$21(state3);
                                                                                                                                            if (songOriginalLyrics$lambda$21 == null && songOriginalLyrics$lambda$21.song.romanizeLyrics && !arrayList12.isEmpty()) {
                                                                                                                                                gapComposer16.startReplaceGroup(2106804326);
                                                                                                                                                if (str1622 == null) {
                                                                                                                                                    gapComposer16.startReplaceGroup(886424667);
                                                                                                                                                    gapComposer16.endReplaceGroup();
                                                                                                                                                    companion4 = companion3;
                                                                                                                                                } else {
                                                                                                                                                    gapComposer16.startReplaceGroup(886424668);
                                                                                                                                                    long sp3 = IntMath.getSp(18);
                                                                                                                                                    long jColor6 = ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.6f, Color.m483getColorSpaceimpl(j102));
                                                                                                                                                    int iOrdinal3 = ((LyricsPosition) mutableState60.getValue()).ordinal();
                                                                                                                                                    if (iOrdinal3 == 0) {
                                                                                                                                                        i19 = 1;
                                                                                                                                                    } else if (iOrdinal3 == 1) {
                                                                                                                                                        i19 = 3;
                                                                                                                                                    } else {
                                                                                                                                                        if (iOrdinal3 != 2) {
                                                                                                                                                            PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                                                                                                                            return;
                                                                                                                                                        }
                                                                                                                                                        i19 = 2;
                                                                                                                                                    }
                                                                                                                                                    Modifier.Companion companion6 = companion3;
                                                                                                                                                    companion4 = companion6;
                                                                                                                                                    TextKt.m352TextNvy7gAk(str1622, OffsetKt.m139paddingqDBjuR0$default(companion6, CropImageView.DEFAULT_ASPECT_RATIO, 2.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 13), jColor6, sp3, null, FontWeight.Normal, null, 0L, TextAlign.m773boximpl(i19), 0L, 0, false, 0, 0, null, gapComposer16, 1597488, 0, 261032);
                                                                                                                                                    gapComposer16.endReplaceGroup();
                                                                                                                                                }
                                                                                                                                                gapComposer16.endReplaceGroup();
                                                                                                                                            } else {
                                                                                                                                                companion4 = companion3;
                                                                                                                                                gapComposer16.startReplaceGroup(887329899);
                                                                                                                                                gapComposer16.endReplaceGroup();
                                                                                                                                            }
                                                                                                                                            strOriginalLyrics$lambda$109$3$0$3$5$14 = OriginalLyricsKt.OriginalLyrics$lambda$109$3$0$3$5$14(FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry4.translatedTextFlow, gapComposer16));
                                                                                                                                            if (strOriginalLyrics$lambda$109$3$0$3$5$14 != null) {
                                                                                                                                                gapComposer16.startReplaceGroup(887570055);
                                                                                                                                                gapComposer16.endReplaceGroup();
                                                                                                                                                gapComposer12 = gapComposer16;
                                                                                                                                            } else {
                                                                                                                                                gapComposer16.startReplaceGroup(887570056);
                                                                                                                                                long sp4 = IntMath.getSp(16);
                                                                                                                                                long jColor7 = ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.5f, Color.m483getColorSpaceimpl(j102));
                                                                                                                                                int iOrdinal4 = ((LyricsPosition) mutableState60.getValue()).ordinal();
                                                                                                                                                if (iOrdinal4 == 0) {
                                                                                                                                                    i18 = 1;
                                                                                                                                                } else if (iOrdinal4 == 1) {
                                                                                                                                                    i18 = 3;
                                                                                                                                                } else {
                                                                                                                                                    if (iOrdinal4 != 2) {
                                                                                                                                                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                                                                                                                        return;
                                                                                                                                                    }
                                                                                                                                                    i18 = 2;
                                                                                                                                                }
                                                                                                                                                gapComposer12 = gapComposer16;
                                                                                                                                                TextKt.m352TextNvy7gAk(strOriginalLyrics$lambda$109$3$0$3$5$14, OffsetKt.m139paddingqDBjuR0$default(companion4, CropImageView.DEFAULT_ASPECT_RATIO, 4.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 13), jColor7, sp4, null, FontWeight.Normal, null, 0L, TextAlign.m773boximpl(i18), 0L, 0, false, 0, 0, null, gapComposer12, 1597488, 0, 261032);
                                                                                                                                                gapComposer12.endReplaceGroup();
                                                                                                                                            }
                                                                                                                                            gapComposer12.endNode();
                                                                                                                                            gapComposer12.endReplaceGroup();
                                                                                                                                        }
                                                                                                                                        gapComposer16.startReplaceGroup(856318088);
                                                                                                                                        builder = new AnnotatedString.Builder();
                                                                                                                                        if (list10 != null) {
                                                                                                                                            int i44 = 0;
                                                                                                                                            for (Object obj55 : list10) {
                                                                                                                                                int i45 = i44 + 1;
                                                                                                                                                if (i44 < 0) {
                                                                                                                                                    CollectionsKt__IterablesKt.throwIndexOverflow();
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                WordTimestamp wordTimestamp6 = (WordTimestamp) obj55;
                                                                                                                                                long j30 = (long) (wordTimestamp6.startTime * 1000.0d);
                                                                                                                                                long j31 = (long) (wordTimestamp6.endTime * 1000.0d);
                                                                                                                                                long j32 = j31 - j30;
                                                                                                                                                boolean z51 = z26 && j30 <= j1122 && j1122 <= j31;
                                                                                                                                                boolean z52 = z26 && j1122 > j31;
                                                                                                                                                if (!z51 || j32 <= 0) {
                                                                                                                                                    f10 = z52 ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                                                                                } else {
                                                                                                                                                    float fCoerceIn8 = UuidKt.coerceIn((j1122 - j30) / j32, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                                                                                                                                                    f10 = fCoerceIn8 * fCoerceIn8 * (3.0f - (fCoerceIn8 * 2.0f));
                                                                                                                                                }
                                                                                                                                                float f30 = f10 * f10;
                                                                                                                                                long jColor8 = !z26 ? ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), f15, Color.m483getColorSpaceimpl(j102)) : (z51 || z52) ? ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), (f10 * 0.55f) + 0.45f, Color.m483getColorSpaceimpl(j102)) : ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), f1822, Color.m483getColorSpaceimpl(j102));
                                                                                                                                                FontWeight fontWeight9 = !z26 ? FontWeight.Bold : z51 ? FontWeight.ExtraBold : z52 ? FontWeight.Bold : FontWeight.Medium;
                                                                                                                                                try {
                                                                                                                                                    if (z51 && f30 > 0.05f) {
                                                                                                                                                        ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), (f30 * 0.3f) + 0.5f, Color.m483getColorSpaceimpl(j102));
                                                                                                                                                        int i46 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                                    } else if (z52) {
                                                                                                                                                        ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.25f, Color.m483getColorSpaceimpl(j102));
                                                                                                                                                        int i47 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                                    } else {
                                                                                                                                                        shadow2 = null;
                                                                                                                                                        iPushStyle = builder.pushStyle(new SpanStyle(jColor8, 0L, fontWeight9, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, 57338));
                                                                                                                                                        builder.append(wordTimestamp6.text);
                                                                                                                                                        builder.pop(iPushStyle);
                                                                                                                                                        if (i44 >= list10.size() - 1) {
                                                                                                                                                            builder.append(ServerSentEventKt.SPACE);
                                                                                                                                                        }
                                                                                                                                                        i44 = i45;
                                                                                                                                                        f15 = 0.5f;
                                                                                                                                                        f1822 = 0.35f;
                                                                                                                                                    }
                                                                                                                                                    builder.append(wordTimestamp6.text);
                                                                                                                                                    builder.pop(iPushStyle);
                                                                                                                                                    if (i44 >= list10.size() - 1) {
                                                                                                                                                    }
                                                                                                                                                    i44 = i45;
                                                                                                                                                    f15 = 0.5f;
                                                                                                                                                    f1822 = 0.35f;
                                                                                                                                                } finally {
                                                                                                                                                }
                                                                                                                                                shadow2 = shadow42;
                                                                                                                                                iPushStyle = builder.pushStyle(new SpanStyle(jColor8, 0L, fontWeight9, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, shadow2, 57338));
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        TextKt.m353TextZ58ophY(builder.toAnnotatedString(), null, 0L, IntMath.getSp(((Number) mutableState7022.getValue()).floatValue()), null, 0L, TextAlign.m773boximpl(i2522), IntMath.getSp(((Number) mutableState6922.getValue()).floatValue() * ((Number) mutableState7022.getValue()).floatValue()), 0, false, 0, 0, null, null, null, gapComposer16, 0, 0, 521198);
                                                                                                                                        gapComposer16.endReplaceGroup();
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                companion3 = companion2;
                                                                                                                                songOriginalLyrics$lambda$21 = OriginalLyricsKt.OriginalLyrics$lambda$21(state3);
                                                                                                                                if (songOriginalLyrics$lambda$21 == null) {
                                                                                                                                    companion4 = companion3;
                                                                                                                                    gapComposer16.startReplaceGroup(887329899);
                                                                                                                                    gapComposer16.endReplaceGroup();
                                                                                                                                }
                                                                                                                                strOriginalLyrics$lambda$109$3$0$3$5$14 = OriginalLyricsKt.OriginalLyrics$lambda$109$3$0$3$5$14(FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry4.translatedTextFlow, gapComposer16));
                                                                                                                                if (strOriginalLyrics$lambda$109$3$0$3$5$14 != null) {
                                                                                                                                }
                                                                                                                                gapComposer12.endNode();
                                                                                                                                gapComposer12.endReplaceGroup();
                                                                                                                            }
                                                                                                                            jColor2 = ColorKt.Color(Color.m485getRedimpl(j102), Color.m484getGreenimpl(j102), Color.m482getBlueimpl(j102), 0.85f, Color.m483getColorSpaceimpl(j102));
                                                                                                                        }
                                                                                                                        j5 = jColor2;
                                                                                                                        strOriginalLyrics$lambda$109$3$0$3$5$0 = OriginalLyricsKt.OriginalLyrics$lambda$109$3$0$3$5$0(FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry4.romanizedTextFlow, gapComposer16));
                                                                                                                        if (strOriginalLyrics$lambda$109$3$0$3$5$0 != null) {
                                                                                                                        }
                                                                                                                        mutableState61 = mutableState55;
                                                                                                                        if (((Boolean) mutableState61.getValue()).booleanValue()) {
                                                                                                                        }
                                                                                                                        if (((Boolean) mutableState61.getValue()).booleanValue()) {
                                                                                                                            strOriginalLyrics$lambda$109$3$0$3$5$0 = lyricsEntry4.text;
                                                                                                                        }
                                                                                                                        if (((Boolean) mutableState61.getValue()).booleanValue()) {
                                                                                                                        }
                                                                                                                        float f17222 = 0.85f;
                                                                                                                        MutableState mutableState68222 = mutableState56;
                                                                                                                        float f18222 = 0.35f;
                                                                                                                        MutableState mutableState69222 = mutableState58;
                                                                                                                        int i25222 = i17;
                                                                                                                        MutableState mutableState70222 = mutableState57;
                                                                                                                        String str16222 = strOriginalLyrics$lambda$109$3$0$3$5$0;
                                                                                                                        long j11222 = longValue;
                                                                                                                        if (z27) {
                                                                                                                            float f2022 = 0.2f;
                                                                                                                            Shadow shadow422 = Shadow.None;
                                                                                                                            float f2122 = 0.4f;
                                                                                                                            if (!z27) {
                                                                                                                                if (z27) {
                                                                                                                                    float f2222 = 0.95f;
                                                                                                                                    if (!z27) {
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                        songOriginalLyrics$lambda$21 = OriginalLyricsKt.OriginalLyrics$lambda$21(state3);
                                                                                                                        if (songOriginalLyrics$lambda$21 == null) {
                                                                                                                        }
                                                                                                                        strOriginalLyrics$lambda$109$3$0$3$5$14 = OriginalLyricsKt.OriginalLyrics$lambda$109$3$0$3$5$14(FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry4.translatedTextFlow, gapComposer16));
                                                                                                                        if (strOriginalLyrics$lambda$109$3$0$3$5$14 != null) {
                                                                                                                        }
                                                                                                                        gapComposer12.endNode();
                                                                                                                        gapComposer12.endReplaceGroup();
                                                                                                                    }
                                                                                                                    neverEqualPolicy5 = neverEqualPolicy4;
                                                                                                                    objRememberedValue62 = new Function1() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$OriginalLyrics$13$4$1$4$1$1
                                                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                                                        public final Object invoke(Object obj56) {
                                                                                                                            float fFloatValue2;
                                                                                                                            ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj56;
                                                                                                                            reusableGraphicsLayerScope.getClass();
                                                                                                                            boolean z53 = lyricsEntry4.isBackground;
                                                                                                                            State state6 = animateAsStateAnimateFloatAsState;
                                                                                                                            if (z53) {
                                                                                                                                int i48 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                fFloatValue2 = ((Number) state6.getValue()).floatValue() * 0.8f;
                                                                                                                            } else {
                                                                                                                                int i49 = OriginalLyricsKt.$r8$clinit;
                                                                                                                                fFloatValue2 = ((Number) state6.getValue()).floatValue();
                                                                                                                            }
                                                                                                                            reusableGraphicsLayerScope.setAlpha(fFloatValue2);
                                                                                                                            State state7 = animateAsStateAnimateFloatAsState2;
                                                                                                                            float fFloatValue3 = ((Number) state7.getValue()).floatValue();
                                                                                                                            float f31 = f16;
                                                                                                                            reusableGraphicsLayerScope.setScaleX(fFloatValue3 * f31);
                                                                                                                            reusableGraphicsLayerScope.setScaleY(((Number) state7.getValue()).floatValue() * f31);
                                                                                                                            return Unit.INSTANCE;
                                                                                                                        }
                                                                                                                    };
                                                                                                                    gapComposer16.updateRememberedValue(objRememberedValue62);
                                                                                                                    Modifier modifierGraphicsLayer22 = ColorKt.graphicsLayer(modifierM136paddingVpY3zN4, (Function1) objRememberedValue62);
                                                                                                                    ColumnMeasurePolicy columnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(OffsetKt.Top, horizontal, gapComposer16, 0);
                                                                                                                    int iHashCode222 = Long.hashCode(Stack.getCurrentCompositeKeyHashCode(gapComposer16));
                                                                                                                    CompositionLocalMap currentCompositionLocalMap22 = gapComposer16.getCurrentCompositionLocalMap();
                                                                                                                    Modifier modifierMaterializeModifier222 = ZIndexModifierKt.materializeModifier(gapComposer16, modifierGraphicsLayer22);
                                                                                                                    ComposeUiNode.Companion.getClass();
                                                                                                                    gapComposer16.startReusableNode();
                                                                                                                    if (gapComposer16.getInserting()) {
                                                                                                                    }
                                                                                                                    Stack.m390setimpl(gapComposer16, columnMeasurePolicy22, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                                                                    Stack.m390setimpl(gapComposer16, currentCompositionLocalMap22, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                                                                    Stack.m390setimpl(gapComposer16, Integer.valueOf(iHashCode222), ComposeUiNode.Companion.SetCompositeKeyHash);
                                                                                                                    Stack.m389reconcileimpl(gapComposer16);
                                                                                                                    Stack.m390setimpl(gapComposer16, modifierMaterializeModifier222, ComposeUiNode.Companion.SetModifier);
                                                                                                                    if (z39) {
                                                                                                                    }
                                                                                                                    long j1022 = j4;
                                                                                                                    if (z26) {
                                                                                                                    }
                                                                                                                    j5 = jColor2;
                                                                                                                    strOriginalLyrics$lambda$109$3$0$3$5$0 = OriginalLyricsKt.OriginalLyrics$lambda$109$3$0$3$5$0(FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry4.romanizedTextFlow, gapComposer16));
                                                                                                                    if (strOriginalLyrics$lambda$109$3$0$3$5$0 != null) {
                                                                                                                    }
                                                                                                                    mutableState61 = mutableState55;
                                                                                                                    if (((Boolean) mutableState61.getValue()).booleanValue()) {
                                                                                                                    }
                                                                                                                    if (((Boolean) mutableState61.getValue()).booleanValue()) {
                                                                                                                    }
                                                                                                                    if (((Boolean) mutableState61.getValue()).booleanValue()) {
                                                                                                                    }
                                                                                                                    float f172222 = 0.85f;
                                                                                                                    MutableState mutableState682222 = mutableState56;
                                                                                                                    float f182222 = 0.35f;
                                                                                                                    MutableState mutableState692222 = mutableState58;
                                                                                                                    int i252222 = i17;
                                                                                                                    MutableState mutableState702222 = mutableState57;
                                                                                                                    String str162222 = strOriginalLyrics$lambda$109$3$0$3$5$0;
                                                                                                                    long j112222 = longValue;
                                                                                                                    if (z27) {
                                                                                                                    }
                                                                                                                    songOriginalLyrics$lambda$21 = OriginalLyricsKt.OriginalLyrics$lambda$21(state3);
                                                                                                                    if (songOriginalLyrics$lambda$21 == null) {
                                                                                                                    }
                                                                                                                    strOriginalLyrics$lambda$109$3$0$3$5$14 = OriginalLyricsKt.OriginalLyrics$lambda$109$3$0$3$5$14(FileSystemsKt.collectAsStateWithLifecycle(lyricsEntry4.translatedTextFlow, gapComposer16));
                                                                                                                    if (strOriginalLyrics$lambda$109$3$0$3$5$14 != null) {
                                                                                                                    }
                                                                                                                    gapComposer12.endNode();
                                                                                                                    gapComposer12.endReplaceGroup();
                                                                                                                }

                                                                                                                @Override // kotlin.jvm.functions.Function4
                                                                                                                public final /* bridge */ /* synthetic */ Object invoke(Object obj51, Object obj52, Object obj53, Object obj54) {
                                                                                                                    invoke((LazyItemScopeImpl) obj51, ((Number) obj52).intValue(), (Composer) obj53, ((Number) obj54).intValue());
                                                                                                                    return Unit.INSTANCE;
                                                                                                                }
                                                                                                            }));
                                                                                                        }
                                                                                                        return Unit.INSTANCE;
                                                                                                    }
                                                                                                };
                                                                                                gapComposer7.updateRememberedValue(objRememberedValue59);
                                                                                            }
                                                                                            GapComposer gapComposer8 = gapComposer7;
                                                                                            IntMath.LazyColumn(modifierNestedScroll, lazyListState9, insetsPaddingValuesAsPaddingValues, null, null, null, false, null, (Function1) objRememberedValue59, gapComposer8, 0, 504);
                                                                                            gapComposer5 = gapComposer8;
                                                                                            z15 = false;
                                                                                            gapComposer5.end(false);
                                                                                        } else {
                                                                                            gapComposer7.startReplaceGroup(1135759335);
                                                                                            FillElement fillElement = SizeKt.FillWholeMaxSize;
                                                                                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                                                                            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda014 = updater$$ExternalSyntheticLambda05;
                                                                                            int iHashCode2 = Long.hashCode(gapComposer7.compositeKeyHashCode);
                                                                                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer7.currentCompositionLocalScope();
                                                                                            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer7, fillElement);
                                                                                            gapComposer7.startReusableNode();
                                                                                            if (gapComposer7.inserting) {
                                                                                                function05 = function03;
                                                                                                gapComposer7.createNode(function05);
                                                                                            } else {
                                                                                                function05 = function03;
                                                                                                gapComposer7.useNode();
                                                                                            }
                                                                                            Stack.m390setimpl(gapComposer7, measurePolicyMaybeCachedBoxMeasurePolicy2, updater$$ExternalSyntheticLambda03);
                                                                                            Stack.m390setimpl(gapComposer7, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda0);
                                                                                            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer7, updater$$ExternalSyntheticLambda014, gapComposer7);
                                                                                            Stack.m390setimpl(gapComposer7, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
                                                                                            GapComposer gapComposer9 = gapComposer7;
                                                                                            mutableState34 = mutableState392;
                                                                                            mutableState33 = mutableState382;
                                                                                            updater$$ExternalSyntheticLambda07 = updater$$ExternalSyntheticLambda0;
                                                                                            updater$$ExternalSyntheticLambda08 = updater$$ExternalSyntheticLambda014;
                                                                                            f = 0.0f;
                                                                                            function04 = function05;
                                                                                            updater$$ExternalSyntheticLambda09 = updater$$ExternalSyntheticLambda04;
                                                                                            obj48 = obj492;
                                                                                            TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.lyrics_not_found, gapComposer7), ClipKt.alpha(companion, 0.5f), ((MaterialTheme$Values) gapComposer7.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.secondary, IntMath.getSp(20), null, FontWeight.Bold, null, 0L, new TextAlign(3), 0L, 0, false, 0, 0, null, gapComposer9, 1597488, 0, 261032);
                                                                                            gapComposer5 = gapComposer9;
                                                                                            gapComposer5.end(true);
                                                                                            z15 = false;
                                                                                            gapComposer5.end(false);
                                                                                            list6 = list72;
                                                                                        }
                                                                                        BiasAlignment biasAlignment22 = Alignment.Companion.BottomCenter;
                                                                                        Modifier modifierM139paddingqDBjuR0$default22 = OffsetKt.m139paddingqDBjuR0$default(boxWithConstraintsScopeImpl.align(companion, biasAlignment22), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 16.0f, 7);
                                                                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy32 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment22, z15);
                                                                                        int iHashCode32 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope32 = gapComposer5.currentCompositionLocalScope();
                                                                                        Modifier modifierMaterializeModifier32 = ZIndexModifierKt.materializeModifier(gapComposer5, modifierM139paddingqDBjuR0$default22);
                                                                                        gapComposer5.startReusableNode();
                                                                                        if (gapComposer5.inserting) {
                                                                                            gapComposer5.useNode();
                                                                                        } else {
                                                                                            gapComposer5.createNode(function04);
                                                                                        }
                                                                                        Stack.m390setimpl(gapComposer5, measurePolicyMaybeCachedBoxMeasurePolicy32, updater$$ExternalSyntheticLambda03);
                                                                                        Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope32, updater$$ExternalSyntheticLambda07);
                                                                                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode32, gapComposer5, updater$$ExternalSyntheticLambda08, gapComposer5);
                                                                                        Stack.m390setimpl(gapComposer5, modifierMaterializeModifier32, updater$$ExternalSyntheticLambda09);
                                                                                        boolean z20 = ((Boolean) mutableState33.getValue()).booleanValue() && z172 && !((Boolean) mutableState34.getValue()).booleanValue();
                                                                                        objRememberedValue52 = gapComposer5.rememberedValue();
                                                                                        if (objRememberedValue52 == obj48) {
                                                                                            objRememberedValue52 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 13);
                                                                                            gapComposer5.updateRememberedValue(objRememberedValue52);
                                                                                        }
                                                                                        float f22 = f;
                                                                                        EnterTransitionImpl enterTransitionImplPlus3 = EnterExitTransitionKt.slideInVertically$default(1, (Function1) objRememberedValue52).plus(EnterExitTransitionKt.fadeIn$default(null, f22, 3));
                                                                                        objRememberedValue53 = gapComposer5.rememberedValue();
                                                                                        if (objRememberedValue53 == obj48) {
                                                                                            objRememberedValue53 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 13);
                                                                                            gapComposer5.updateRememberedValue(objRememberedValue53);
                                                                                        }
                                                                                        gapComposer6 = gapComposer5;
                                                                                        CrossfadeKt.AnimatedVisibility(z20, null, enterTransitionImplPlus3, EnterExitTransitionKt.slideOutVertically$default(1, (Function1) objRememberedValue53).plus(EnterExitTransitionKt.fadeOut$default(null, f22, 3)), null, Expect_jvmKt.rememberComposableLambda(712826454, new QueueKt$$ExternalSyntheticLambda21(mutableStateRememberUpdatedState2, (byte) 2), gapComposer5), gapComposer6, 200064, 18);
                                                                                        boolean zBooleanValue32 = ((Boolean) mutableState34.getValue()).booleanValue();
                                                                                        objRememberedValue54 = gapComposer6.rememberedValue();
                                                                                        if (objRememberedValue54 == obj48) {
                                                                                            objRememberedValue54 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 13);
                                                                                            gapComposer6.updateRememberedValue(objRememberedValue54);
                                                                                        }
                                                                                        Continuation continuation32 = null;
                                                                                        EnterTransitionImpl enterTransitionImplPlus22 = EnterExitTransitionKt.slideInVertically$default(1, (Function1) objRememberedValue54).plus(EnterExitTransitionKt.fadeIn$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3));
                                                                                        objRememberedValue55 = gapComposer6.rememberedValue();
                                                                                        if (objRememberedValue55 == obj48) {
                                                                                            objRememberedValue55 = new AlbumMenuKt$$ExternalSyntheticLambda13((byte) 13);
                                                                                            gapComposer6.updateRememberedValue(objRememberedValue55);
                                                                                        }
                                                                                        ExitTransitionImpl exitTransitionImplPlus2 = EnterExitTransitionKt.slideOutVertically$default(1, (Function1) objRememberedValue55).plus(EnterExitTransitionKt.fadeOut$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3));
                                                                                        final State state22 = mutableStateCollectAsStateWithLifecycle3;
                                                                                        MutableState mutableState512 = mutableState23;
                                                                                        MutableState mutableState522 = mutableState22;
                                                                                        CrossfadeKt.AnimatedVisibility(zBooleanValue32, null, enterTransitionImplPlus22, exitTransitionImplPlus2, null, Expect_jvmKt.rememberComposableLambda(-1379633025, new QueueMenuKt$$ExternalSyntheticLambda12(mutableState34, (Object) list6, (Object) state22, (Object) snapshotStateList42, (Object) mutableState512, (Object) mutableState522, (byte) 1), gapComposer6), gapComposer6, 200064, 18);
                                                                                        gapComposer6.end(true);
                                                                                        mutableState35 = mutableState21;
                                                                                        if (((Boolean) mutableState35.getValue()).booleanValue()) {
                                                                                            gapComposer6.startReplaceGroup(1198675447);
                                                                                            gapComposer6.end(false);
                                                                                        } else {
                                                                                            gapComposer6.startReplaceGroup(1197929711);
                                                                                            Object objRememberedValue60 = gapComposer6.rememberedValue();
                                                                                            if (objRememberedValue60 == obj48) {
                                                                                                objRememberedValue60 = new CachedItem$$ExternalSyntheticLambda0((byte) 29);
                                                                                                gapComposer6.updateRememberedValue(objRememberedValue60);
                                                                                            }
                                                                                            AlertDialogKt.BasicAlertDialog((Function0) objRememberedValue60, null, null, DialogKt.f15lambda$1292083341, gapComposer6, 3078, 6);
                                                                                            gapComposer6.end(false);
                                                                                        }
                                                                                        zBooleanValue2 = ((Boolean) mutableState522.getValue()).booleanValue();
                                                                                        Context context112 = context4;
                                                                                        str9 = strStringResource2;
                                                                                        mutableState36 = mutableState24;
                                                                                        if (zBooleanValue2 || ((Triple) mutableState512.getValue()) == null) {
                                                                                            str10 = str9;
                                                                                            mutableState37 = mutableState36;
                                                                                            gapComposer6.startReplaceGroup(1204676055);
                                                                                            gapComposer6.end(false);
                                                                                        } else {
                                                                                            gapComposer6.startReplaceGroup(1198918704);
                                                                                            Triple triple = (Triple) mutableState512.getValue();
                                                                                            triple.getClass();
                                                                                            String str13 = (String) triple.first;
                                                                                            String str14 = (String) triple.second;
                                                                                            String str15 = (String) triple.third;
                                                                                            Object objRememberedValue61 = gapComposer6.rememberedValue();
                                                                                            if (objRememberedValue61 == obj48) {
                                                                                                objRememberedValue61 = new MainActivity$$ExternalSyntheticLambda29(mutableState522, (byte) 18);
                                                                                                gapComposer6.updateRememberedValue(objRememberedValue61);
                                                                                            }
                                                                                            str10 = str9;
                                                                                            mutableState37 = mutableState36;
                                                                                            AlertDialogKt.BasicAlertDialog((Function0) objRememberedValue61, null, null, Expect_jvmKt.rememberComposableLambda(1965767378, new NavHostKt$$ExternalSyntheticLambda13(state22, str13, str14, str15, context112, str10, mutableState522, mutableState512, mutableState36), gapComposer6), gapComposer6, 3078, 6);
                                                                                            gapComposer6.end(false);
                                                                                        }
                                                                                        if (((Boolean) mutableState37.getValue()).booleanValue() || ((Triple) mutableState512.getValue()) == null) {
                                                                                            gapComposer6.startReplaceGroup(1220142327);
                                                                                            gapComposer6.end(false);
                                                                                        } else {
                                                                                            gapComposer6.startReplaceGroup(1205220880);
                                                                                            Triple triple2 = (Triple) mutableState512.getValue();
                                                                                            triple2.getClass();
                                                                                            final String str16 = (String) triple2.first;
                                                                                            final String str17 = (String) triple2.second;
                                                                                            final String str18 = (String) triple2.third;
                                                                                            MediaMetadata mediaMetadata = (MediaMetadata) state22.getValue();
                                                                                            String str19 = mediaMetadata != null ? mediaMetadata.thumbnailUrl : null;
                                                                                            Object objRememberedValue62 = gapComposer6.rememberedValue();
                                                                                            if (objRememberedValue62 == obj48) {
                                                                                                objRememberedValue62 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer6);
                                                                                            }
                                                                                            final SnapshotStateList snapshotStateList5 = (SnapshotStateList) objRememberedValue62;
                                                                                            Object objRememberedValue63 = gapComposer6.rememberedValue();
                                                                                            if (objRememberedValue63 == obj48) {
                                                                                                objRememberedValue63 = Stack.mutableStateOf$default(LyricsBackgroundStyle.SOLID);
                                                                                                gapComposer6.updateRememberedValue(objRememberedValue63);
                                                                                            }
                                                                                            final MutableState mutableState53 = (MutableState) objRememberedValue63;
                                                                                            final WindowInfo lazyWindowInfo = (LazyWindowInfo) windowInfo;
                                                                                            float fM802getWidthD9Ej5fM = (((((DpSize.m802getWidthD9Ej5fM(lazyWindowInfo.m714getContainerDpSizeMYxV2XQ()) * 0.9f) + CropImageView.DEFAULT_ASPECT_RATIO) - 40.0f) + CropImageView.DEFAULT_ASPECT_RATIO) - 56.0f) + CropImageView.DEFAULT_ASPECT_RATIO;
                                                                                            int iOrdinal = ((LyricsPosition) mutableState412.getValue()).ordinal();
                                                                                            if (iOrdinal == 0) {
                                                                                                i12 = 1;
                                                                                            } else if (iOrdinal != 1) {
                                                                                                i12 = 2;
                                                                                                if (iOrdinal != 2) {
                                                                                                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                                                                                                    return null;
                                                                                                }
                                                                                            } else {
                                                                                                i13 = 3;
                                                                                                final MutableState mutableState542 = mutableState26;
                                                                                                TextStyle textStyle2 = new TextStyle(((Color) mutableState542.getValue()).value, 0L, FontWeight.Bold, null, null, 0L, i13, 0L, null, null, 16744442);
                                                                                                TextMeasurer textMeasurerRememberTextMeasurer2 = TextRangeKt.rememberTextMeasurer(gapComposer6);
                                                                                                long sp3 = IntMath.getSp(50);
                                                                                                long sp22 = IntMath.getSp(22);
                                                                                                final Density density22 = density;
                                                                                                MenuKt.m1498rememberAdjustedFontSizeQZzena4(str16, fM802getWidthD9Ej5fM, 178.0f, density22, sp3, sp22, textStyle2, textMeasurerRememberTextMeasurer2, gapComposer6, 221568);
                                                                                                zChanged12 = gapComposer6.changed(str19) | gapComposer6.changedInstance(context112);
                                                                                                objRememberedValue56 = gapComposer6.rememberedValue();
                                                                                                if (!zChanged12 || objRememberedValue56 == obj48) {
                                                                                                    String str202 = str19;
                                                                                                    context10 = context112;
                                                                                                    objRememberedValue56 = new OriginalLyricsKt$OriginalLyrics$13$9$1(str202, context10, snapshotStateList5, continuation32, (byte) 0);
                                                                                                    str11 = str202;
                                                                                                    gapComposer6.updateRememberedValue(objRememberedValue56);
                                                                                                } else {
                                                                                                    str11 = str19;
                                                                                                    context10 = context112;
                                                                                                }
                                                                                                Stack.LaunchedEffect(gapComposer6, str11, (Function2) objRememberedValue56);
                                                                                                objRememberedValue57 = gapComposer6.rememberedValue();
                                                                                                if (objRememberedValue57 == obj48) {
                                                                                                    objRememberedValue57 = new MainActivity$$ExternalSyntheticLambda29(mutableState37, (byte) 19);
                                                                                                    gapComposer6.updateRememberedValue(objRememberedValue57);
                                                                                                }
                                                                                                Function0 function072 = (Function0) objRememberedValue57;
                                                                                                final String str212 = strStringResource3;
                                                                                                final MutableState mutableState552 = mutableState25;
                                                                                                final MutableState mutableState562 = mutableState27;
                                                                                                final MutableState mutableState572 = mutableState37;
                                                                                                final String str222 = str11;
                                                                                                final Context context122 = context10;
                                                                                                final MutableState mutableState582 = mutableState412;
                                                                                                final CoroutineScope coroutineScope102 = coroutineScope92;
                                                                                                final String str232 = str10;
                                                                                                AlertDialogKt.BasicAlertDialog(function072, null, null, Expect_jvmKt.rememberComposableLambda(928650801, new Function2() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda20
                                                                                                    @Override // kotlin.jvm.functions.Function2
                                                                                                    public final Object invoke(Object obj50, Object obj51) {
                                                                                                        Composer composer3 = (Composer) obj50;
                                                                                                        int iIntValue2 = ((Integer) obj51).intValue();
                                                                                                        GapComposer gapComposer10 = (GapComposer) composer3;
                                                                                                        if (gapComposer10.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                                                                            RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(20.0f);
                                                                                                            Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), 20.0f);
                                                                                                            final CoroutineScope coroutineScope11 = coroutineScope102;
                                                                                                            final WindowInfo windowInfo2 = lazyWindowInfo;
                                                                                                            final Context context13 = context122;
                                                                                                            final String str24 = str222;
                                                                                                            final String str25 = str17;
                                                                                                            final String str26 = str18;
                                                                                                            final String str27 = str16;
                                                                                                            final Density density3 = density22;
                                                                                                            final MutableState mutableState59 = mutableState582;
                                                                                                            final String str28 = str232;
                                                                                                            final String str29 = str212;
                                                                                                            final MutableState mutableState60 = mutableState53;
                                                                                                            final int i14 = i13;
                                                                                                            final State state3 = state22;
                                                                                                            final MutableState mutableState61 = mutableState552;
                                                                                                            final MutableState mutableState62 = mutableState542;
                                                                                                            final MutableState mutableState63 = mutableState562;
                                                                                                            final SnapshotStateList snapshotStateList6 = snapshotStateList5;
                                                                                                            final MutableState mutableState64 = mutableState572;
                                                                                                            final MutableState mutableState65 = mutableState35;
                                                                                                            CardKt.Card(modifierM135padding3ABfNKs, roundedCornerShapeM185RoundedCornerShape0680j_42, null, null, null, Expect_jvmKt.rememberComposableLambda(-1067125633, new Function3() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda29
                                                                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                                                                @Override // kotlin.jvm.functions.Function3
                                                                                                                public final Object invoke(Object obj52, Object obj53, Object obj54) {
                                                                                                                    TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3;
                                                                                                                    final MutableState mutableState66;
                                                                                                                    NeverEqualPolicy neverEqualPolicy4;
                                                                                                                    final MutableState mutableState67;
                                                                                                                    MutableState mutableState68;
                                                                                                                    MutableState mutableState69;
                                                                                                                    String str30;
                                                                                                                    MutableState mutableState70;
                                                                                                                    int i15;
                                                                                                                    long j4;
                                                                                                                    MutableState mutableState71;
                                                                                                                    int i16;
                                                                                                                    long j5;
                                                                                                                    MutableState mutableState72;
                                                                                                                    boolean z21;
                                                                                                                    int i17;
                                                                                                                    long j6;
                                                                                                                    boolean z22;
                                                                                                                    int i18;
                                                                                                                    int i19;
                                                                                                                    Composer composer4 = (Composer) obj53;
                                                                                                                    int iIntValue3 = ((Integer) obj54).intValue();
                                                                                                                    BiasAlignment.Vertical vertical = Alignment.Companion.Top;
                                                                                                                    ((ColumnScopeInstance) obj52).getClass();
                                                                                                                    int i20 = 1;
                                                                                                                    GapComposer gapComposer11 = (GapComposer) composer4;
                                                                                                                    if (gapComposer11.shouldExecute(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                                                                                        BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                                                                                                                        ScrollState scrollStateRememberScrollState = ImageKt.rememberScrollState(gapComposer11);
                                                                                                                        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                                                                                                        Modifier modifierM135padding3ABfNKs2 = OffsetKt.m135padding3ABfNKs(ImageKt.scroll$default(companion2, scrollStateRememberScrollState, true), 20.0f);
                                                                                                                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, horizontal, gapComposer11, 48);
                                                                                                                        int iHashCode4 = Long.hashCode(gapComposer11.compositeKeyHashCode);
                                                                                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = gapComposer11.currentCompositionLocalScope();
                                                                                                                        Modifier modifierMaterializeModifier4 = ZIndexModifierKt.materializeModifier(gapComposer11, modifierM135padding3ABfNKs2);
                                                                                                                        ComposeUiNode.Companion.getClass();
                                                                                                                        gapComposer11.startReusableNode();
                                                                                                                        boolean z23 = gapComposer11.inserting;
                                                                                                                        TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = LayoutNode.Constructor;
                                                                                                                        if (z23) {
                                                                                                                            gapComposer11.createNode(textKt$$ExternalSyntheticLambda32);
                                                                                                                        } else {
                                                                                                                            gapComposer11.useNode();
                                                                                                                        }
                                                                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda015 = ComposeUiNode.Companion.SetMeasurePolicy;
                                                                                                                        Stack.m390setimpl(gapComposer11, columnMeasurePolicy, updater$$ExternalSyntheticLambda015);
                                                                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda016 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                                                                                                        Stack.m390setimpl(gapComposer11, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, updater$$ExternalSyntheticLambda016);
                                                                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda017 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                                                                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode4, gapComposer11, updater$$ExternalSyntheticLambda017, gapComposer11);
                                                                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda018 = ComposeUiNode.Companion.SetModifier;
                                                                                                                        Stack.m390setimpl(gapComposer11, modifierMaterializeModifier4, updater$$ExternalSyntheticLambda018);
                                                                                                                        String strStringResource5 = MathKt.stringResource(R.string.customize_colors, gapComposer11);
                                                                                                                        StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = MaterialThemeKt._localMaterialTheme;
                                                                                                                        TextKt.m352TextNvy7gAk(strStringResource5, SizeKt.fillMaxWidth(companion2, 1.0f), 0L, 0L, null, null, null, 0L, new TextAlign(3), 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer11.consume(staticProvidableCompositionLocal2)).typography.headlineSmall, gapComposer11, 48, 0, 130044);
                                                                                                                        TextKt.m352TextNvy7gAk(Format$$ExternalSyntheticOutline0.m$1(companion2, 12.0f, gapComposer11, R.string.player_background_style, gapComposer11), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer11.consume(staticProvidableCompositionLocal2)).typography.titleMedium, gapComposer11, 0, 0, 131070);
                                                                                                                        GapComposer gapComposer12 = gapComposer11;
                                                                                                                        Arrangement$SpacedAligned arrangement$SpacedAligned = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                                                        Modifier modifierM137paddingVpY3zN4$default = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                                                        RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$SpacedAligned, vertical, gapComposer12, 6);
                                                                                                                        int iHashCode5 = Long.hashCode(gapComposer12.compositeKeyHashCode);
                                                                                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = gapComposer12.currentCompositionLocalScope();
                                                                                                                        Modifier modifierMaterializeModifier5 = ZIndexModifierKt.materializeModifier(gapComposer12, modifierM137paddingVpY3zN4$default);
                                                                                                                        gapComposer12.startReusableNode();
                                                                                                                        if (gapComposer12.inserting) {
                                                                                                                            textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                                                                                                                            gapComposer12.createNode(textKt$$ExternalSyntheticLambda3);
                                                                                                                        } else {
                                                                                                                            textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                                                                                                                            gapComposer12.useNode();
                                                                                                                        }
                                                                                                                        Stack.m390setimpl(gapComposer12, rowMeasurePolicy, updater$$ExternalSyntheticLambda015);
                                                                                                                        Stack.m390setimpl(gapComposer12, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, updater$$ExternalSyntheticLambda016);
                                                                                                                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode5, gapComposer12, updater$$ExternalSyntheticLambda017, gapComposer12);
                                                                                                                        Stack.m390setimpl(gapComposer12, modifierMaterializeModifier5, updater$$ExternalSyntheticLambda018);
                                                                                                                        gapComposer12.startReplaceGroup(1511231925);
                                                                                                                        Iterator it2 = LyricsBackgroundStyle.$ENTRIES.iterator();
                                                                                                                        while (true) {
                                                                                                                            boolean zHasNext = it2.hasNext();
                                                                                                                            MutableState mutableState73 = mutableState60;
                                                                                                                            NeverEqualPolicy neverEqualPolicy5 = Composer.Companion.Empty;
                                                                                                                            if (zHasNext) {
                                                                                                                                LyricsBackgroundStyle lyricsBackgroundStyle = (LyricsBackgroundStyle) it2.next();
                                                                                                                                int iOrdinal2 = lyricsBackgroundStyle.ordinal();
                                                                                                                                if (iOrdinal2 == 0) {
                                                                                                                                    z22 = false;
                                                                                                                                    i18 = 907477373;
                                                                                                                                    i19 = R.string.player_background_solid;
                                                                                                                                } else if (iOrdinal2 == i20) {
                                                                                                                                    z22 = false;
                                                                                                                                    i18 = 907481180;
                                                                                                                                    i19 = R.string.player_background_blur;
                                                                                                                                } else {
                                                                                                                                    if (iOrdinal2 != 2) {
                                                                                                                                        throw Format$$ExternalSyntheticOutline0.m(gapComposer12, 907474971, false);
                                                                                                                                    }
                                                                                                                                    i18 = 907485070;
                                                                                                                                    i19 = R.string.gradient;
                                                                                                                                    z22 = false;
                                                                                                                                }
                                                                                                                                String strM = Format$$ExternalSyntheticOutline0.m(gapComposer12, i18, i19, gapComposer12, z22);
                                                                                                                                int i21 = ((LyricsBackgroundStyle) mutableState73.getValue()) == lyricsBackgroundStyle ? i20 : 0;
                                                                                                                                boolean zChanged27 = gapComposer12.changed(lyricsBackgroundStyle.ordinal());
                                                                                                                                Object objRememberedValue64 = gapComposer12.rememberedValue();
                                                                                                                                if (zChanged27 || objRememberedValue64 == neverEqualPolicy5) {
                                                                                                                                    objRememberedValue64 = new OriginalLyricsKt$$ExternalSyntheticLambda38(lyricsBackgroundStyle, mutableState73, (byte) 0);
                                                                                                                                    gapComposer12.updateRememberedValue(objRememberedValue64);
                                                                                                                                }
                                                                                                                                GapComposer gapComposer13 = gapComposer12;
                                                                                                                                ChipKt.FilterChip(i21, (Function0) objRememberedValue64, Expect_jvmKt.rememberComposableLambda(-183391206, new MainActivity$$ExternalSyntheticLambda6(strM, (byte) 14), gapComposer12), null, false, null, null, null, null, null, null, null, gapComposer13, 384, 0, 16376);
                                                                                                                                textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda3;
                                                                                                                                gapComposer12 = gapComposer13;
                                                                                                                                vertical = vertical;
                                                                                                                                i20 = 1;
                                                                                                                            } else {
                                                                                                                                BiasAlignment.Vertical vertical2 = vertical;
                                                                                                                                TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda33 = textKt$$ExternalSyntheticLambda3;
                                                                                                                                gapComposer12.end(false);
                                                                                                                                gapComposer12.end(true);
                                                                                                                                Modifier modifierClip = ClipKt.clip(OffsetKt.m135padding3ABfNKs(SizeKt.fillMaxWidth(companion2, 1.0f).then(new AspectRatioElement(1.0f)), 8.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f));
                                                                                                                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                                                                                                                int iHashCode6 = Long.hashCode(gapComposer12.compositeKeyHashCode);
                                                                                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = gapComposer12.currentCompositionLocalScope();
                                                                                                                                Modifier modifierMaterializeModifier6 = ZIndexModifierKt.materializeModifier(gapComposer12, modifierClip);
                                                                                                                                ComposeUiNode.Companion.getClass();
                                                                                                                                gapComposer12.startReusableNode();
                                                                                                                                if (gapComposer12.inserting) {
                                                                                                                                    gapComposer12.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                                                                } else {
                                                                                                                                    gapComposer12.useNode();
                                                                                                                                }
                                                                                                                                Stack.m390setimpl(gapComposer12, measurePolicyMaybeCachedBoxMeasurePolicy4, updater$$ExternalSyntheticLambda015);
                                                                                                                                Stack.m390setimpl(gapComposer12, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, updater$$ExternalSyntheticLambda016);
                                                                                                                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode6, gapComposer12, updater$$ExternalSyntheticLambda017, gapComposer12);
                                                                                                                                Stack.m390setimpl(gapComposer12, modifierMaterializeModifier6, updater$$ExternalSyntheticLambda018);
                                                                                                                                gapComposer12.startReplaceGroup(-1302039282);
                                                                                                                                MediaMetadata mediaMetadata2 = (MediaMetadata) state3.getValue();
                                                                                                                                String str31 = str27;
                                                                                                                                MutableState mutableState74 = mutableState61;
                                                                                                                                MutableState mutableState75 = mutableState62;
                                                                                                                                MutableState mutableState76 = mutableState63;
                                                                                                                                if (mediaMetadata2 == null) {
                                                                                                                                    gapComposer12.end(false);
                                                                                                                                    mutableState66 = mutableState73;
                                                                                                                                    neverEqualPolicy4 = neverEqualPolicy5;
                                                                                                                                    str30 = str31;
                                                                                                                                    mutableState67 = mutableState74;
                                                                                                                                    mutableState68 = mutableState75;
                                                                                                                                    mutableState69 = mutableState76;
                                                                                                                                } else {
                                                                                                                                    Color color = (Color) mutableState74.getValue();
                                                                                                                                    GapComposer gapComposer14 = gapComposer12;
                                                                                                                                    long j7 = color.value;
                                                                                                                                    LyricsBackgroundStyle lyricsBackgroundStyle2 = (LyricsBackgroundStyle) mutableState73.getValue();
                                                                                                                                    Color color2 = (Color) mutableState75.getValue();
                                                                                                                                    mutableState66 = mutableState73;
                                                                                                                                    long j8 = color2.value;
                                                                                                                                    Color color3 = (Color) mutableState76.getValue();
                                                                                                                                    long j9 = color3.value;
                                                                                                                                    neverEqualPolicy4 = neverEqualPolicy5;
                                                                                                                                    mutableState67 = mutableState74;
                                                                                                                                    mutableState68 = mutableState75;
                                                                                                                                    mutableState69 = mutableState76;
                                                                                                                                    MenuKt.m1485LyricsImageCardlt3F8c8(str31, mediaMetadata2, false, color, lyricsBackgroundStyle2, color2, color3, i14, gapComposer14, 0, 4);
                                                                                                                                    str30 = str31;
                                                                                                                                    gapComposer12 = gapComposer14;
                                                                                                                                    gapComposer12.end(false);
                                                                                                                                }
                                                                                                                                gapComposer12.end(true);
                                                                                                                                OffsetKt.Spacer(gapComposer12, SizeKt.m145height3ABfNKs(companion2, 18.0f));
                                                                                                                                GapComposer gapComposer15 = gapComposer12;
                                                                                                                                final String str32 = str30;
                                                                                                                                TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.background_color, gapComposer12), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer12.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer15, 0, 0, 131070);
                                                                                                                                Arrangement$SpacedAligned arrangement$SpacedAligned2 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                                                                Modifier modifierM137paddingVpY3zN4$default2 = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                                                                BiasAlignment.Vertical vertical3 = vertical2;
                                                                                                                                RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned2, vertical3, gapComposer15, 6);
                                                                                                                                int iHashCode7 = Long.hashCode(gapComposer15.compositeKeyHashCode);
                                                                                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = gapComposer15.currentCompositionLocalScope();
                                                                                                                                Modifier modifierMaterializeModifier7 = ZIndexModifierKt.materializeModifier(gapComposer15, modifierM137paddingVpY3zN4$default2);
                                                                                                                                gapComposer15.startReusableNode();
                                                                                                                                if (gapComposer15.inserting) {
                                                                                                                                    gapComposer15.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                                                                } else {
                                                                                                                                    gapComposer15.useNode();
                                                                                                                                }
                                                                                                                                Stack.m390setimpl(gapComposer15, rowMeasurePolicy2, updater$$ExternalSyntheticLambda015);
                                                                                                                                Stack.m390setimpl(gapComposer15, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, updater$$ExternalSyntheticLambda016);
                                                                                                                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode7, gapComposer15, updater$$ExternalSyntheticLambda017, gapComposer15);
                                                                                                                                Stack.m390setimpl(gapComposer15, modifierMaterializeModifier7, updater$$ExternalSyntheticLambda018);
                                                                                                                                gapComposer15.startReplaceGroup(-968764095);
                                                                                                                                List listListOf = CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(-61884757838921728L), new Color(-66971175938424832L), new Color(-4294967296L), new Color(-72057594037927936L), new Color(-2825792128024576L)});
                                                                                                                                SnapshotStateList snapshotStateList7 = snapshotStateList6;
                                                                                                                                Iterator it3 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) listListOf, (Collection) snapshotStateList7))), 8).iterator();
                                                                                                                                while (it3.hasNext()) {
                                                                                                                                    long j10 = ((Color) it3.next()).value;
                                                                                                                                    Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion2, 32.0f), j10, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                                                                                                                    boolean zChanged28 = gapComposer15.changed(j10);
                                                                                                                                    Object objRememberedValue65 = gapComposer15.rememberedValue();
                                                                                                                                    if (zChanged28 || objRememberedValue65 == neverEqualPolicy4) {
                                                                                                                                        mutableState72 = mutableState67;
                                                                                                                                        z21 = false;
                                                                                                                                        objRememberedValue65 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j10, mutableState72, (byte) 0);
                                                                                                                                        gapComposer15.updateRememberedValue(objRememberedValue65);
                                                                                                                                    } else {
                                                                                                                                        mutableState72 = mutableState67;
                                                                                                                                        z21 = false;
                                                                                                                                    }
                                                                                                                                    Iterator it4 = it3;
                                                                                                                                    BiasAlignment.Vertical vertical4 = vertical3;
                                                                                                                                    Modifier modifierM46clickableoSLSa3U$default = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU, z21, null, (Function0) objRememberedValue65, 15);
                                                                                                                                    if (ULong.m1869equalsimpl0(((Color) mutableState72.getValue()).value, j10)) {
                                                                                                                                        gapComposer15.startReplaceGroup(2144558711);
                                                                                                                                        j6 = ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                                                                                                                        i17 = 0;
                                                                                                                                        gapComposer15.end(false);
                                                                                                                                    } else {
                                                                                                                                        i17 = 0;
                                                                                                                                        gapComposer15.startReplaceGroup(2144700071);
                                                                                                                                        gapComposer15.end(false);
                                                                                                                                        j6 = 0;
                                                                                                                                    }
                                                                                                                                    BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default, 2.0f, j6, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer15, i17);
                                                                                                                                    mutableState67 = mutableState72;
                                                                                                                                    vertical3 = vertical4;
                                                                                                                                    it3 = it4;
                                                                                                                                }
                                                                                                                                BiasAlignment.Vertical vertical5 = vertical3;
                                                                                                                                gapComposer15.end(false);
                                                                                                                                gapComposer15.end(true);
                                                                                                                                TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.text_color, gapComposer15), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer15, 0, 0, 131070);
                                                                                                                                Arrangement$SpacedAligned arrangement$SpacedAligned3 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                                                                Modifier modifierM137paddingVpY3zN4$default3 = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                                                                RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned3, vertical5, gapComposer15, 6);
                                                                                                                                int iHashCode8 = Long.hashCode(gapComposer15.compositeKeyHashCode);
                                                                                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = gapComposer15.currentCompositionLocalScope();
                                                                                                                                Modifier modifierMaterializeModifier8 = ZIndexModifierKt.materializeModifier(gapComposer15, modifierM137paddingVpY3zN4$default3);
                                                                                                                                ComposeUiNode.Companion.getClass();
                                                                                                                                gapComposer15.startReusableNode();
                                                                                                                                if (gapComposer15.inserting) {
                                                                                                                                    gapComposer15.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                                                                } else {
                                                                                                                                    gapComposer15.useNode();
                                                                                                                                }
                                                                                                                                Stack.m390setimpl(gapComposer15, rowMeasurePolicy3, updater$$ExternalSyntheticLambda015);
                                                                                                                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda019 = updater$$ExternalSyntheticLambda016;
                                                                                                                                Stack.m390setimpl(gapComposer15, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, updater$$ExternalSyntheticLambda019);
                                                                                                                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode8, gapComposer15, updater$$ExternalSyntheticLambda017, gapComposer15);
                                                                                                                                Stack.m390setimpl(gapComposer15, modifierMaterializeModifier8, updater$$ExternalSyntheticLambda018);
                                                                                                                                gapComposer15.startReplaceGroup(858722623);
                                                                                                                                Iterator it5 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(-4294967296L), new Color(-72057594037927936L), new Color(-63691049284927488L)}), (Collection) snapshotStateList7))), 8).iterator();
                                                                                                                                while (it5.hasNext()) {
                                                                                                                                    long j11 = ((Color) it5.next()).value;
                                                                                                                                    Modifier modifierM39backgroundbw27NRU2 = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion2, 32.0f), j11, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                                                                                                                    boolean zChanged29 = gapComposer15.changed(j11);
                                                                                                                                    Object objRememberedValue66 = gapComposer15.rememberedValue();
                                                                                                                                    if (zChanged29 || objRememberedValue66 == neverEqualPolicy4) {
                                                                                                                                        mutableState71 = mutableState68;
                                                                                                                                        objRememberedValue66 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j11, mutableState71, (byte) 4);
                                                                                                                                        gapComposer15.updateRememberedValue(objRememberedValue66);
                                                                                                                                    } else {
                                                                                                                                        mutableState71 = mutableState68;
                                                                                                                                    }
                                                                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda020 = updater$$ExternalSyntheticLambda019;
                                                                                                                                    Iterator it6 = it5;
                                                                                                                                    Modifier modifierM46clickableoSLSa3U$default2 = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU2, false, null, (Function0) objRememberedValue66, 15);
                                                                                                                                    if (ULong.m1869equalsimpl0(((Color) mutableState71.getValue()).value, j11)) {
                                                                                                                                        gapComposer15.startReplaceGroup(-458629208);
                                                                                                                                        j5 = ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                                                                                                                        i16 = 0;
                                                                                                                                        gapComposer15.end(false);
                                                                                                                                    } else {
                                                                                                                                        i16 = 0;
                                                                                                                                        gapComposer15.startReplaceGroup(-458628596);
                                                                                                                                        gapComposer15.end(false);
                                                                                                                                        j5 = 0;
                                                                                                                                    }
                                                                                                                                    BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default2, 2.0f, j5, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer15, i16);
                                                                                                                                    mutableState68 = mutableState71;
                                                                                                                                    updater$$ExternalSyntheticLambda019 = updater$$ExternalSyntheticLambda020;
                                                                                                                                    it5 = it6;
                                                                                                                                }
                                                                                                                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda021 = updater$$ExternalSyntheticLambda019;
                                                                                                                                gapComposer15.end(false);
                                                                                                                                gapComposer15.end(true);
                                                                                                                                TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.secondary_text_color, gapComposer15), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer15, 0, 0, 131070);
                                                                                                                                Arrangement$SpacedAligned arrangement$SpacedAligned4 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                                                                Modifier modifierM137paddingVpY3zN4$default4 = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                                                                RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned4, vertical5, gapComposer15, 6);
                                                                                                                                int iHashCode9 = Long.hashCode(gapComposer15.compositeKeyHashCode);
                                                                                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope9 = gapComposer15.currentCompositionLocalScope();
                                                                                                                                Modifier modifierMaterializeModifier9 = ZIndexModifierKt.materializeModifier(gapComposer15, modifierM137paddingVpY3zN4$default4);
                                                                                                                                ComposeUiNode.Companion.getClass();
                                                                                                                                gapComposer15.startReusableNode();
                                                                                                                                if (gapComposer15.inserting) {
                                                                                                                                    gapComposer15.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                                                                } else {
                                                                                                                                    gapComposer15.useNode();
                                                                                                                                }
                                                                                                                                Stack.m390setimpl(gapComposer15, rowMeasurePolicy4, updater$$ExternalSyntheticLambda015);
                                                                                                                                Stack.m390setimpl(gapComposer15, persistentCompositionLocalHashMapCurrentCompositionLocalScope9, updater$$ExternalSyntheticLambda021);
                                                                                                                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode9, gapComposer15, updater$$ExternalSyntheticLambda017, gapComposer15);
                                                                                                                                Stack.m390setimpl(gapComposer15, modifierMaterializeModifier9, updater$$ExternalSyntheticLambda018);
                                                                                                                                gapComposer15.startReplaceGroup(-1608739995);
                                                                                                                                ArrayList arrayList12 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList7, 10));
                                                                                                                                ListIterator listIterator = snapshotStateList7.listIterator();
                                                                                                                                while (true) {
                                                                                                                                    StateListIterator stateListIterator = (StateListIterator) listIterator;
                                                                                                                                    if (!stateListIterator.hasNext()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    long j12 = ((Color) stateListIterator.next()).value;
                                                                                                                                    arrayList12.add(new Color(ColorKt.Color(Color.m485getRedimpl(j12), Color.m484getGreenimpl(j12), Color.m482getBlueimpl(j12), 0.7f, Color.m483getColorSpaceimpl(j12))));
                                                                                                                                }
                                                                                                                                Iterator it7 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.7f, Color.m483getColorSpaceimpl(-4294967296L))), new Color(ColorKt.Color(Color.m485getRedimpl(-72057594037927936L), Color.m484getGreenimpl(-72057594037927936L), Color.m482getBlueimpl(-72057594037927936L), 0.7f, Color.m483getColorSpaceimpl(-72057594037927936L))), new Color(-63691049284927488L)}), (Collection) arrayList12))), 8).iterator();
                                                                                                                                while (it7.hasNext()) {
                                                                                                                                    long j13 = ((Color) it7.next()).value;
                                                                                                                                    Modifier modifierM39backgroundbw27NRU3 = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion2, 32.0f), j13, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                                                                                                                    boolean zChanged30 = gapComposer15.changed(j13);
                                                                                                                                    Object objRememberedValue67 = gapComposer15.rememberedValue();
                                                                                                                                    if (zChanged30 || objRememberedValue67 == neverEqualPolicy4) {
                                                                                                                                        mutableState70 = mutableState69;
                                                                                                                                        objRememberedValue67 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j13, mutableState70, (byte) 5);
                                                                                                                                        gapComposer15.updateRememberedValue(objRememberedValue67);
                                                                                                                                    } else {
                                                                                                                                        mutableState70 = mutableState69;
                                                                                                                                    }
                                                                                                                                    Modifier modifierM46clickableoSLSa3U$default3 = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU3, false, null, (Function0) objRememberedValue67, 15);
                                                                                                                                    if (ULong.m1869equalsimpl0(((Color) mutableState70.getValue()).value, j13)) {
                                                                                                                                        gapComposer15.startReplaceGroup(-514611911);
                                                                                                                                        j4 = ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                                                                                                                        i15 = 0;
                                                                                                                                        gapComposer15.end(false);
                                                                                                                                    } else {
                                                                                                                                        i15 = 0;
                                                                                                                                        gapComposer15.startReplaceGroup(-514470551);
                                                                                                                                        gapComposer15.end(false);
                                                                                                                                        j4 = 0;
                                                                                                                                    }
                                                                                                                                    BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default3, 2.0f, j4, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer15, i15);
                                                                                                                                    mutableState69 = mutableState70;
                                                                                                                                }
                                                                                                                                final MutableState mutableState77 = mutableState69;
                                                                                                                                gapComposer15.end(false);
                                                                                                                                gapComposer15.end(true);
                                                                                                                                OffsetKt.Spacer(gapComposer15, SizeKt.m145height3ABfNKs(companion2, 12.0f));
                                                                                                                                final CoroutineScope coroutineScope12 = coroutineScope11;
                                                                                                                                boolean zChangedInstance8 = gapComposer15.changedInstance(coroutineScope12);
                                                                                                                                final WindowInfo windowInfo3 = windowInfo2;
                                                                                                                                boolean zChanged31 = zChangedInstance8 | gapComposer15.changed(windowInfo3);
                                                                                                                                final Context context14 = context13;
                                                                                                                                boolean zChangedInstance9 = zChanged31 | gapComposer15.changedInstance(context14);
                                                                                                                                final String str33 = str24;
                                                                                                                                boolean zChanged32 = zChangedInstance9 | gapComposer15.changed(str33);
                                                                                                                                final String str34 = str25;
                                                                                                                                boolean zChanged33 = zChanged32 | gapComposer15.changed(str34);
                                                                                                                                final String str35 = str26;
                                                                                                                                boolean zChanged34 = zChanged33 | gapComposer15.changed(str35) | gapComposer15.changed(str32);
                                                                                                                                final Density density4 = density3;
                                                                                                                                boolean zChanged35 = zChanged34 | gapComposer15.changed(density4);
                                                                                                                                final MutableState mutableState78 = mutableState59;
                                                                                                                                boolean zChanged36 = zChanged35 | gapComposer15.changed(mutableState78);
                                                                                                                                final String str36 = str28;
                                                                                                                                boolean zChanged37 = zChanged36 | gapComposer15.changed(str36);
                                                                                                                                final String str37 = str29;
                                                                                                                                boolean zChanged38 = zChanged37 | gapComposer15.changed(str37);
                                                                                                                                Object objRememberedValue68 = gapComposer15.rememberedValue();
                                                                                                                                if (zChanged38 || objRememberedValue68 == neverEqualPolicy4) {
                                                                                                                                    final MutableState mutableState79 = mutableState64;
                                                                                                                                    final MutableState mutableState80 = mutableState65;
                                                                                                                                    final MutableState mutableState81 = mutableState68;
                                                                                                                                    objRememberedValue68 = new Function0() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda43
                                                                                                                                        @Override // kotlin.jvm.functions.Function0
                                                                                                                                        public final Object invoke() {
                                                                                                                                            mutableState79.setValue(Boolean.FALSE);
                                                                                                                                            Boolean bool8 = Boolean.TRUE;
                                                                                                                                            MutableState mutableState82 = mutableState80;
                                                                                                                                            mutableState82.setValue(bool8);
                                                                                                                                            AwaitKt.launch$default(coroutineScope12, null, null, new OriginalLyricsKt$OriginalLyrics$13$11$1$1$6$1$1(windowInfo3, context14, str33, str34, str35, str32, density4, str36, str37, mutableState67, mutableState66, mutableState81, mutableState77, mutableState78, mutableState82, null), 3);
                                                                                                                                            return Unit.INSTANCE;
                                                                                                                                        }
                                                                                                                                    };
                                                                                                                                    gapComposer15.updateRememberedValue(objRememberedValue68);
                                                                                                                                }
                                                                                                                                CardKt.Button((Function0) objRememberedValue68, SizeKt.fillMaxWidth(companion2, 1.0f), false, null, null, null, null, null, null, DialogKt.f32lambda$521944103, gapComposer15, 805306416, 508);
                                                                                                                                gapComposer15.end(true);
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        gapComposer11.skipToGroupEnd();
                                                                                                                    }
                                                                                                                    return Unit.INSTANCE;
                                                                                                                }
                                                                                                            }, gapComposer10), gapComposer10, 196614, 28);
                                                                                                        } else {
                                                                                                            gapComposer10.skipToGroupEnd();
                                                                                                        }
                                                                                                        return Unit.INSTANCE;
                                                                                                    }
                                                                                                }, gapComposer6), gapComposer6, 3078, 6);
                                                                                                gapComposer6.end(false);
                                                                                            }
                                                                                            i13 = i12;
                                                                                            final MutableState mutableState5422 = mutableState26;
                                                                                            TextStyle textStyle22 = new TextStyle(((Color) mutableState5422.getValue()).value, 0L, FontWeight.Bold, null, null, 0L, i13, 0L, null, null, 16744442);
                                                                                            TextMeasurer textMeasurerRememberTextMeasurer22 = TextRangeKt.rememberTextMeasurer(gapComposer6);
                                                                                            long sp32 = IntMath.getSp(50);
                                                                                            long sp222 = IntMath.getSp(22);
                                                                                            final Density density222 = density;
                                                                                            MenuKt.m1498rememberAdjustedFontSizeQZzena4(str16, fM802getWidthD9Ej5fM, 178.0f, density222, sp32, sp222, textStyle22, textMeasurerRememberTextMeasurer22, gapComposer6, 221568);
                                                                                            zChanged12 = gapComposer6.changed(str19) | gapComposer6.changedInstance(context112);
                                                                                            objRememberedValue56 = gapComposer6.rememberedValue();
                                                                                            if (zChanged12) {
                                                                                                String str2022 = str19;
                                                                                                context10 = context112;
                                                                                                objRememberedValue56 = new OriginalLyricsKt$OriginalLyrics$13$9$1(str2022, context10, snapshotStateList5, continuation32, (byte) 0);
                                                                                                str11 = str2022;
                                                                                                gapComposer6.updateRememberedValue(objRememberedValue56);
                                                                                                Stack.LaunchedEffect(gapComposer6, str11, (Function2) objRememberedValue56);
                                                                                                objRememberedValue57 = gapComposer6.rememberedValue();
                                                                                                if (objRememberedValue57 == obj48) {
                                                                                                }
                                                                                                Function0 function0722 = (Function0) objRememberedValue57;
                                                                                                final String str2122 = strStringResource3;
                                                                                                final MutableState mutableState5522 = mutableState25;
                                                                                                final MutableState mutableState5622 = mutableState27;
                                                                                                final MutableState mutableState5722 = mutableState37;
                                                                                                final String str2222 = str11;
                                                                                                final Context context1222 = context10;
                                                                                                final MutableState mutableState5822 = mutableState412;
                                                                                                final CoroutineScope coroutineScope1022 = coroutineScope92;
                                                                                                final String str2322 = str10;
                                                                                                AlertDialogKt.BasicAlertDialog(function0722, null, null, Expect_jvmKt.rememberComposableLambda(928650801, new Function2() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda20
                                                                                                    @Override // kotlin.jvm.functions.Function2
                                                                                                    public final Object invoke(Object obj50, Object obj51) {
                                                                                                        Composer composer3 = (Composer) obj50;
                                                                                                        int iIntValue2 = ((Integer) obj51).intValue();
                                                                                                        GapComposer gapComposer10 = (GapComposer) composer3;
                                                                                                        if (gapComposer10.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                                                                            RoundedCornerShape roundedCornerShapeM185RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(20.0f);
                                                                                                            Modifier modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f), 20.0f);
                                                                                                            final CoroutineScope coroutineScope11 = coroutineScope1022;
                                                                                                            final WindowInfo windowInfo2 = lazyWindowInfo;
                                                                                                            final Context context13 = context1222;
                                                                                                            final String str24 = str2222;
                                                                                                            final String str25 = str17;
                                                                                                            final String str26 = str18;
                                                                                                            final String str27 = str16;
                                                                                                            final Density density3 = density222;
                                                                                                            final MutableState mutableState59 = mutableState5822;
                                                                                                            final String str28 = str2322;
                                                                                                            final String str29 = str2122;
                                                                                                            final MutableState mutableState60 = mutableState53;
                                                                                                            final int i14 = i13;
                                                                                                            final State state3 = state22;
                                                                                                            final MutableState mutableState61 = mutableState5522;
                                                                                                            final MutableState mutableState62 = mutableState5422;
                                                                                                            final MutableState mutableState63 = mutableState5622;
                                                                                                            final SnapshotStateList snapshotStateList6 = snapshotStateList5;
                                                                                                            final MutableState mutableState64 = mutableState5722;
                                                                                                            final MutableState mutableState65 = mutableState35;
                                                                                                            CardKt.Card(modifierM135padding3ABfNKs, roundedCornerShapeM185RoundedCornerShape0680j_42, null, null, null, Expect_jvmKt.rememberComposableLambda(-1067125633, new Function3() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda29
                                                                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                                                                @Override // kotlin.jvm.functions.Function3
                                                                                                                public final Object invoke(Object obj52, Object obj53, Object obj54) {
                                                                                                                    TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3;
                                                                                                                    final MutableState mutableState66;
                                                                                                                    NeverEqualPolicy neverEqualPolicy4;
                                                                                                                    final MutableState mutableState67;
                                                                                                                    MutableState mutableState68;
                                                                                                                    MutableState mutableState69;
                                                                                                                    String str30;
                                                                                                                    MutableState mutableState70;
                                                                                                                    int i15;
                                                                                                                    long j4;
                                                                                                                    MutableState mutableState71;
                                                                                                                    int i16;
                                                                                                                    long j5;
                                                                                                                    MutableState mutableState72;
                                                                                                                    boolean z21;
                                                                                                                    int i17;
                                                                                                                    long j6;
                                                                                                                    boolean z22;
                                                                                                                    int i18;
                                                                                                                    int i19;
                                                                                                                    Composer composer4 = (Composer) obj53;
                                                                                                                    int iIntValue3 = ((Integer) obj54).intValue();
                                                                                                                    BiasAlignment.Vertical vertical = Alignment.Companion.Top;
                                                                                                                    ((ColumnScopeInstance) obj52).getClass();
                                                                                                                    int i20 = 1;
                                                                                                                    GapComposer gapComposer11 = (GapComposer) composer4;
                                                                                                                    if (gapComposer11.shouldExecute(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                                                                                        BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                                                                                                                        ScrollState scrollStateRememberScrollState = ImageKt.rememberScrollState(gapComposer11);
                                                                                                                        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                                                                                                        Modifier modifierM135padding3ABfNKs2 = OffsetKt.m135padding3ABfNKs(ImageKt.scroll$default(companion2, scrollStateRememberScrollState, true), 20.0f);
                                                                                                                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, horizontal, gapComposer11, 48);
                                                                                                                        int iHashCode4 = Long.hashCode(gapComposer11.compositeKeyHashCode);
                                                                                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = gapComposer11.currentCompositionLocalScope();
                                                                                                                        Modifier modifierMaterializeModifier4 = ZIndexModifierKt.materializeModifier(gapComposer11, modifierM135padding3ABfNKs2);
                                                                                                                        ComposeUiNode.Companion.getClass();
                                                                                                                        gapComposer11.startReusableNode();
                                                                                                                        boolean z23 = gapComposer11.inserting;
                                                                                                                        TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda32 = LayoutNode.Constructor;
                                                                                                                        if (z23) {
                                                                                                                            gapComposer11.createNode(textKt$$ExternalSyntheticLambda32);
                                                                                                                        } else {
                                                                                                                            gapComposer11.useNode();
                                                                                                                        }
                                                                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda015 = ComposeUiNode.Companion.SetMeasurePolicy;
                                                                                                                        Stack.m390setimpl(gapComposer11, columnMeasurePolicy, updater$$ExternalSyntheticLambda015);
                                                                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda016 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                                                                                                        Stack.m390setimpl(gapComposer11, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, updater$$ExternalSyntheticLambda016);
                                                                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda017 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                                                                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode4, gapComposer11, updater$$ExternalSyntheticLambda017, gapComposer11);
                                                                                                                        Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda018 = ComposeUiNode.Companion.SetModifier;
                                                                                                                        Stack.m390setimpl(gapComposer11, modifierMaterializeModifier4, updater$$ExternalSyntheticLambda018);
                                                                                                                        String strStringResource5 = MathKt.stringResource(R.string.customize_colors, gapComposer11);
                                                                                                                        StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = MaterialThemeKt._localMaterialTheme;
                                                                                                                        TextKt.m352TextNvy7gAk(strStringResource5, SizeKt.fillMaxWidth(companion2, 1.0f), 0L, 0L, null, null, null, 0L, new TextAlign(3), 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer11.consume(staticProvidableCompositionLocal2)).typography.headlineSmall, gapComposer11, 48, 0, 130044);
                                                                                                                        TextKt.m352TextNvy7gAk(Format$$ExternalSyntheticOutline0.m$1(companion2, 12.0f, gapComposer11, R.string.player_background_style, gapComposer11), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer11.consume(staticProvidableCompositionLocal2)).typography.titleMedium, gapComposer11, 0, 0, 131070);
                                                                                                                        GapComposer gapComposer12 = gapComposer11;
                                                                                                                        Arrangement$SpacedAligned arrangement$SpacedAligned = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                                                        Modifier modifierM137paddingVpY3zN4$default = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                                                        RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$SpacedAligned, vertical, gapComposer12, 6);
                                                                                                                        int iHashCode5 = Long.hashCode(gapComposer12.compositeKeyHashCode);
                                                                                                                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope5 = gapComposer12.currentCompositionLocalScope();
                                                                                                                        Modifier modifierMaterializeModifier5 = ZIndexModifierKt.materializeModifier(gapComposer12, modifierM137paddingVpY3zN4$default);
                                                                                                                        gapComposer12.startReusableNode();
                                                                                                                        if (gapComposer12.inserting) {
                                                                                                                            textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                                                                                                                            gapComposer12.createNode(textKt$$ExternalSyntheticLambda3);
                                                                                                                        } else {
                                                                                                                            textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda32;
                                                                                                                            gapComposer12.useNode();
                                                                                                                        }
                                                                                                                        Stack.m390setimpl(gapComposer12, rowMeasurePolicy, updater$$ExternalSyntheticLambda015);
                                                                                                                        Stack.m390setimpl(gapComposer12, persistentCompositionLocalHashMapCurrentCompositionLocalScope5, updater$$ExternalSyntheticLambda016);
                                                                                                                        IntIntPair$$ExternalSyntheticOutline0.m(iHashCode5, gapComposer12, updater$$ExternalSyntheticLambda017, gapComposer12);
                                                                                                                        Stack.m390setimpl(gapComposer12, modifierMaterializeModifier5, updater$$ExternalSyntheticLambda018);
                                                                                                                        gapComposer12.startReplaceGroup(1511231925);
                                                                                                                        Iterator it2 = LyricsBackgroundStyle.$ENTRIES.iterator();
                                                                                                                        while (true) {
                                                                                                                            boolean zHasNext = it2.hasNext();
                                                                                                                            MutableState mutableState73 = mutableState60;
                                                                                                                            NeverEqualPolicy neverEqualPolicy5 = Composer.Companion.Empty;
                                                                                                                            if (zHasNext) {
                                                                                                                                LyricsBackgroundStyle lyricsBackgroundStyle = (LyricsBackgroundStyle) it2.next();
                                                                                                                                int iOrdinal2 = lyricsBackgroundStyle.ordinal();
                                                                                                                                if (iOrdinal2 == 0) {
                                                                                                                                    z22 = false;
                                                                                                                                    i18 = 907477373;
                                                                                                                                    i19 = R.string.player_background_solid;
                                                                                                                                } else if (iOrdinal2 == i20) {
                                                                                                                                    z22 = false;
                                                                                                                                    i18 = 907481180;
                                                                                                                                    i19 = R.string.player_background_blur;
                                                                                                                                } else {
                                                                                                                                    if (iOrdinal2 != 2) {
                                                                                                                                        throw Format$$ExternalSyntheticOutline0.m(gapComposer12, 907474971, false);
                                                                                                                                    }
                                                                                                                                    i18 = 907485070;
                                                                                                                                    i19 = R.string.gradient;
                                                                                                                                    z22 = false;
                                                                                                                                }
                                                                                                                                String strM = Format$$ExternalSyntheticOutline0.m(gapComposer12, i18, i19, gapComposer12, z22);
                                                                                                                                int i21 = ((LyricsBackgroundStyle) mutableState73.getValue()) == lyricsBackgroundStyle ? i20 : 0;
                                                                                                                                boolean zChanged27 = gapComposer12.changed(lyricsBackgroundStyle.ordinal());
                                                                                                                                Object objRememberedValue64 = gapComposer12.rememberedValue();
                                                                                                                                if (zChanged27 || objRememberedValue64 == neverEqualPolicy5) {
                                                                                                                                    objRememberedValue64 = new OriginalLyricsKt$$ExternalSyntheticLambda38(lyricsBackgroundStyle, mutableState73, (byte) 0);
                                                                                                                                    gapComposer12.updateRememberedValue(objRememberedValue64);
                                                                                                                                }
                                                                                                                                GapComposer gapComposer13 = gapComposer12;
                                                                                                                                ChipKt.FilterChip(i21, (Function0) objRememberedValue64, Expect_jvmKt.rememberComposableLambda(-183391206, new MainActivity$$ExternalSyntheticLambda6(strM, (byte) 14), gapComposer12), null, false, null, null, null, null, null, null, null, gapComposer13, 384, 0, 16376);
                                                                                                                                textKt$$ExternalSyntheticLambda3 = textKt$$ExternalSyntheticLambda3;
                                                                                                                                gapComposer12 = gapComposer13;
                                                                                                                                vertical = vertical;
                                                                                                                                i20 = 1;
                                                                                                                            } else {
                                                                                                                                BiasAlignment.Vertical vertical2 = vertical;
                                                                                                                                TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda33 = textKt$$ExternalSyntheticLambda3;
                                                                                                                                gapComposer12.end(false);
                                                                                                                                gapComposer12.end(true);
                                                                                                                                Modifier modifierClip = ClipKt.clip(OffsetKt.m135padding3ABfNKs(SizeKt.fillMaxWidth(companion2, 1.0f).then(new AspectRatioElement(1.0f)), 8.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(12.0f));
                                                                                                                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                                                                                                                int iHashCode6 = Long.hashCode(gapComposer12.compositeKeyHashCode);
                                                                                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope6 = gapComposer12.currentCompositionLocalScope();
                                                                                                                                Modifier modifierMaterializeModifier6 = ZIndexModifierKt.materializeModifier(gapComposer12, modifierClip);
                                                                                                                                ComposeUiNode.Companion.getClass();
                                                                                                                                gapComposer12.startReusableNode();
                                                                                                                                if (gapComposer12.inserting) {
                                                                                                                                    gapComposer12.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                                                                } else {
                                                                                                                                    gapComposer12.useNode();
                                                                                                                                }
                                                                                                                                Stack.m390setimpl(gapComposer12, measurePolicyMaybeCachedBoxMeasurePolicy4, updater$$ExternalSyntheticLambda015);
                                                                                                                                Stack.m390setimpl(gapComposer12, persistentCompositionLocalHashMapCurrentCompositionLocalScope6, updater$$ExternalSyntheticLambda016);
                                                                                                                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode6, gapComposer12, updater$$ExternalSyntheticLambda017, gapComposer12);
                                                                                                                                Stack.m390setimpl(gapComposer12, modifierMaterializeModifier6, updater$$ExternalSyntheticLambda018);
                                                                                                                                gapComposer12.startReplaceGroup(-1302039282);
                                                                                                                                MediaMetadata mediaMetadata2 = (MediaMetadata) state3.getValue();
                                                                                                                                String str31 = str27;
                                                                                                                                MutableState mutableState74 = mutableState61;
                                                                                                                                MutableState mutableState75 = mutableState62;
                                                                                                                                MutableState mutableState76 = mutableState63;
                                                                                                                                if (mediaMetadata2 == null) {
                                                                                                                                    gapComposer12.end(false);
                                                                                                                                    mutableState66 = mutableState73;
                                                                                                                                    neverEqualPolicy4 = neverEqualPolicy5;
                                                                                                                                    str30 = str31;
                                                                                                                                    mutableState67 = mutableState74;
                                                                                                                                    mutableState68 = mutableState75;
                                                                                                                                    mutableState69 = mutableState76;
                                                                                                                                } else {
                                                                                                                                    Color color = (Color) mutableState74.getValue();
                                                                                                                                    GapComposer gapComposer14 = gapComposer12;
                                                                                                                                    long j7 = color.value;
                                                                                                                                    LyricsBackgroundStyle lyricsBackgroundStyle2 = (LyricsBackgroundStyle) mutableState73.getValue();
                                                                                                                                    Color color2 = (Color) mutableState75.getValue();
                                                                                                                                    mutableState66 = mutableState73;
                                                                                                                                    long j8 = color2.value;
                                                                                                                                    Color color3 = (Color) mutableState76.getValue();
                                                                                                                                    long j9 = color3.value;
                                                                                                                                    neverEqualPolicy4 = neverEqualPolicy5;
                                                                                                                                    mutableState67 = mutableState74;
                                                                                                                                    mutableState68 = mutableState75;
                                                                                                                                    mutableState69 = mutableState76;
                                                                                                                                    MenuKt.m1485LyricsImageCardlt3F8c8(str31, mediaMetadata2, false, color, lyricsBackgroundStyle2, color2, color3, i14, gapComposer14, 0, 4);
                                                                                                                                    str30 = str31;
                                                                                                                                    gapComposer12 = gapComposer14;
                                                                                                                                    gapComposer12.end(false);
                                                                                                                                }
                                                                                                                                gapComposer12.end(true);
                                                                                                                                OffsetKt.Spacer(gapComposer12, SizeKt.m145height3ABfNKs(companion2, 18.0f));
                                                                                                                                GapComposer gapComposer15 = gapComposer12;
                                                                                                                                final String str32 = str30;
                                                                                                                                TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.background_color, gapComposer12), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer12.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer15, 0, 0, 131070);
                                                                                                                                Arrangement$SpacedAligned arrangement$SpacedAligned2 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                                                                Modifier modifierM137paddingVpY3zN4$default2 = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                                                                BiasAlignment.Vertical vertical3 = vertical2;
                                                                                                                                RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned2, vertical3, gapComposer15, 6);
                                                                                                                                int iHashCode7 = Long.hashCode(gapComposer15.compositeKeyHashCode);
                                                                                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope7 = gapComposer15.currentCompositionLocalScope();
                                                                                                                                Modifier modifierMaterializeModifier7 = ZIndexModifierKt.materializeModifier(gapComposer15, modifierM137paddingVpY3zN4$default2);
                                                                                                                                gapComposer15.startReusableNode();
                                                                                                                                if (gapComposer15.inserting) {
                                                                                                                                    gapComposer15.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                                                                } else {
                                                                                                                                    gapComposer15.useNode();
                                                                                                                                }
                                                                                                                                Stack.m390setimpl(gapComposer15, rowMeasurePolicy2, updater$$ExternalSyntheticLambda015);
                                                                                                                                Stack.m390setimpl(gapComposer15, persistentCompositionLocalHashMapCurrentCompositionLocalScope7, updater$$ExternalSyntheticLambda016);
                                                                                                                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode7, gapComposer15, updater$$ExternalSyntheticLambda017, gapComposer15);
                                                                                                                                Stack.m390setimpl(gapComposer15, modifierMaterializeModifier7, updater$$ExternalSyntheticLambda018);
                                                                                                                                gapComposer15.startReplaceGroup(-968764095);
                                                                                                                                List listListOf = CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(-61884757838921728L), new Color(-66971175938424832L), new Color(-4294967296L), new Color(-72057594037927936L), new Color(-2825792128024576L)});
                                                                                                                                SnapshotStateList snapshotStateList7 = snapshotStateList6;
                                                                                                                                Iterator it3 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) listListOf, (Collection) snapshotStateList7))), 8).iterator();
                                                                                                                                while (it3.hasNext()) {
                                                                                                                                    long j10 = ((Color) it3.next()).value;
                                                                                                                                    Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion2, 32.0f), j10, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                                                                                                                    boolean zChanged28 = gapComposer15.changed(j10);
                                                                                                                                    Object objRememberedValue65 = gapComposer15.rememberedValue();
                                                                                                                                    if (zChanged28 || objRememberedValue65 == neverEqualPolicy4) {
                                                                                                                                        mutableState72 = mutableState67;
                                                                                                                                        z21 = false;
                                                                                                                                        objRememberedValue65 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j10, mutableState72, (byte) 0);
                                                                                                                                        gapComposer15.updateRememberedValue(objRememberedValue65);
                                                                                                                                    } else {
                                                                                                                                        mutableState72 = mutableState67;
                                                                                                                                        z21 = false;
                                                                                                                                    }
                                                                                                                                    Iterator it4 = it3;
                                                                                                                                    BiasAlignment.Vertical vertical4 = vertical3;
                                                                                                                                    Modifier modifierM46clickableoSLSa3U$default = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU, z21, null, (Function0) objRememberedValue65, 15);
                                                                                                                                    if (ULong.m1869equalsimpl0(((Color) mutableState72.getValue()).value, j10)) {
                                                                                                                                        gapComposer15.startReplaceGroup(2144558711);
                                                                                                                                        j6 = ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                                                                                                                        i17 = 0;
                                                                                                                                        gapComposer15.end(false);
                                                                                                                                    } else {
                                                                                                                                        i17 = 0;
                                                                                                                                        gapComposer15.startReplaceGroup(2144700071);
                                                                                                                                        gapComposer15.end(false);
                                                                                                                                        j6 = 0;
                                                                                                                                    }
                                                                                                                                    BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default, 2.0f, j6, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer15, i17);
                                                                                                                                    mutableState67 = mutableState72;
                                                                                                                                    vertical3 = vertical4;
                                                                                                                                    it3 = it4;
                                                                                                                                }
                                                                                                                                BiasAlignment.Vertical vertical5 = vertical3;
                                                                                                                                gapComposer15.end(false);
                                                                                                                                gapComposer15.end(true);
                                                                                                                                TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.text_color, gapComposer15), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer15, 0, 0, 131070);
                                                                                                                                Arrangement$SpacedAligned arrangement$SpacedAligned3 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                                                                Modifier modifierM137paddingVpY3zN4$default3 = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                                                                RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned3, vertical5, gapComposer15, 6);
                                                                                                                                int iHashCode8 = Long.hashCode(gapComposer15.compositeKeyHashCode);
                                                                                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope8 = gapComposer15.currentCompositionLocalScope();
                                                                                                                                Modifier modifierMaterializeModifier8 = ZIndexModifierKt.materializeModifier(gapComposer15, modifierM137paddingVpY3zN4$default3);
                                                                                                                                ComposeUiNode.Companion.getClass();
                                                                                                                                gapComposer15.startReusableNode();
                                                                                                                                if (gapComposer15.inserting) {
                                                                                                                                    gapComposer15.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                                                                } else {
                                                                                                                                    gapComposer15.useNode();
                                                                                                                                }
                                                                                                                                Stack.m390setimpl(gapComposer15, rowMeasurePolicy3, updater$$ExternalSyntheticLambda015);
                                                                                                                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda019 = updater$$ExternalSyntheticLambda016;
                                                                                                                                Stack.m390setimpl(gapComposer15, persistentCompositionLocalHashMapCurrentCompositionLocalScope8, updater$$ExternalSyntheticLambda019);
                                                                                                                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode8, gapComposer15, updater$$ExternalSyntheticLambda017, gapComposer15);
                                                                                                                                Stack.m390setimpl(gapComposer15, modifierMaterializeModifier8, updater$$ExternalSyntheticLambda018);
                                                                                                                                gapComposer15.startReplaceGroup(858722623);
                                                                                                                                Iterator it5 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(-4294967296L), new Color(-72057594037927936L), new Color(-63691049284927488L)}), (Collection) snapshotStateList7))), 8).iterator();
                                                                                                                                while (it5.hasNext()) {
                                                                                                                                    long j11 = ((Color) it5.next()).value;
                                                                                                                                    Modifier modifierM39backgroundbw27NRU2 = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion2, 32.0f), j11, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                                                                                                                    boolean zChanged29 = gapComposer15.changed(j11);
                                                                                                                                    Object objRememberedValue66 = gapComposer15.rememberedValue();
                                                                                                                                    if (zChanged29 || objRememberedValue66 == neverEqualPolicy4) {
                                                                                                                                        mutableState71 = mutableState68;
                                                                                                                                        objRememberedValue66 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j11, mutableState71, (byte) 4);
                                                                                                                                        gapComposer15.updateRememberedValue(objRememberedValue66);
                                                                                                                                    } else {
                                                                                                                                        mutableState71 = mutableState68;
                                                                                                                                    }
                                                                                                                                    Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda020 = updater$$ExternalSyntheticLambda019;
                                                                                                                                    Iterator it6 = it5;
                                                                                                                                    Modifier modifierM46clickableoSLSa3U$default2 = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU2, false, null, (Function0) objRememberedValue66, 15);
                                                                                                                                    if (ULong.m1869equalsimpl0(((Color) mutableState71.getValue()).value, j11)) {
                                                                                                                                        gapComposer15.startReplaceGroup(-458629208);
                                                                                                                                        j5 = ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                                                                                                                        i16 = 0;
                                                                                                                                        gapComposer15.end(false);
                                                                                                                                    } else {
                                                                                                                                        i16 = 0;
                                                                                                                                        gapComposer15.startReplaceGroup(-458628596);
                                                                                                                                        gapComposer15.end(false);
                                                                                                                                        j5 = 0;
                                                                                                                                    }
                                                                                                                                    BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default2, 2.0f, j5, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer15, i16);
                                                                                                                                    mutableState68 = mutableState71;
                                                                                                                                    updater$$ExternalSyntheticLambda019 = updater$$ExternalSyntheticLambda020;
                                                                                                                                    it5 = it6;
                                                                                                                                }
                                                                                                                                Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda021 = updater$$ExternalSyntheticLambda019;
                                                                                                                                gapComposer15.end(false);
                                                                                                                                gapComposer15.end(true);
                                                                                                                                TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.secondary_text_color, gapComposer15), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium, gapComposer15, 0, 0, 131070);
                                                                                                                                Arrangement$SpacedAligned arrangement$SpacedAligned4 = new Arrangement$SpacedAligned(8.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5));
                                                                                                                                Modifier modifierM137paddingVpY3zN4$default4 = OffsetKt.m137paddingVpY3zN4$default(companion2, CropImageView.DEFAULT_ASPECT_RATIO, 8.0f, 1);
                                                                                                                                RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(arrangement$SpacedAligned4, vertical5, gapComposer15, 6);
                                                                                                                                int iHashCode9 = Long.hashCode(gapComposer15.compositeKeyHashCode);
                                                                                                                                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope9 = gapComposer15.currentCompositionLocalScope();
                                                                                                                                Modifier modifierMaterializeModifier9 = ZIndexModifierKt.materializeModifier(gapComposer15, modifierM137paddingVpY3zN4$default4);
                                                                                                                                ComposeUiNode.Companion.getClass();
                                                                                                                                gapComposer15.startReusableNode();
                                                                                                                                if (gapComposer15.inserting) {
                                                                                                                                    gapComposer15.createNode(textKt$$ExternalSyntheticLambda33);
                                                                                                                                } else {
                                                                                                                                    gapComposer15.useNode();
                                                                                                                                }
                                                                                                                                Stack.m390setimpl(gapComposer15, rowMeasurePolicy4, updater$$ExternalSyntheticLambda015);
                                                                                                                                Stack.m390setimpl(gapComposer15, persistentCompositionLocalHashMapCurrentCompositionLocalScope9, updater$$ExternalSyntheticLambda021);
                                                                                                                                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode9, gapComposer15, updater$$ExternalSyntheticLambda017, gapComposer15);
                                                                                                                                Stack.m390setimpl(gapComposer15, modifierMaterializeModifier9, updater$$ExternalSyntheticLambda018);
                                                                                                                                gapComposer15.startReplaceGroup(-1608739995);
                                                                                                                                ArrayList arrayList12 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList7, 10));
                                                                                                                                ListIterator listIterator = snapshotStateList7.listIterator();
                                                                                                                                while (true) {
                                                                                                                                    StateListIterator stateListIterator = (StateListIterator) listIterator;
                                                                                                                                    if (!stateListIterator.hasNext()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    long j12 = ((Color) stateListIterator.next()).value;
                                                                                                                                    arrayList12.add(new Color(ColorKt.Color(Color.m485getRedimpl(j12), Color.m484getGreenimpl(j12), Color.m482getBlueimpl(j12), 0.7f, Color.m483getColorSpaceimpl(j12))));
                                                                                                                                }
                                                                                                                                Iterator it7 = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Iterable) CollectionsKt__IterablesKt.listOf((Object[]) new Color[]{new Color(ColorKt.Color(Color.m485getRedimpl(-4294967296L), Color.m484getGreenimpl(-4294967296L), Color.m482getBlueimpl(-4294967296L), 0.7f, Color.m483getColorSpaceimpl(-4294967296L))), new Color(ColorKt.Color(Color.m485getRedimpl(-72057594037927936L), Color.m484getGreenimpl(-72057594037927936L), Color.m482getBlueimpl(-72057594037927936L), 0.7f, Color.m483getColorSpaceimpl(-72057594037927936L))), new Color(-63691049284927488L)}), (Collection) arrayList12))), 8).iterator();
                                                                                                                                while (it7.hasNext()) {
                                                                                                                                    long j13 = ((Color) it7.next()).value;
                                                                                                                                    Modifier modifierM39backgroundbw27NRU3 = ImageKt.m39backgroundbw27NRU(SizeKt.m151size3ABfNKs(companion2, 32.0f), j13, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f));
                                                                                                                                    boolean zChanged30 = gapComposer15.changed(j13);
                                                                                                                                    Object objRememberedValue67 = gapComposer15.rememberedValue();
                                                                                                                                    if (zChanged30 || objRememberedValue67 == neverEqualPolicy4) {
                                                                                                                                        mutableState70 = mutableState69;
                                                                                                                                        objRememberedValue67 = new OriginalLyricsKt$$ExternalSyntheticLambda40(j13, mutableState70, (byte) 5);
                                                                                                                                        gapComposer15.updateRememberedValue(objRememberedValue67);
                                                                                                                                    } else {
                                                                                                                                        mutableState70 = mutableState69;
                                                                                                                                    }
                                                                                                                                    Modifier modifierM46clickableoSLSa3U$default3 = ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU3, false, null, (Function0) objRememberedValue67, 15);
                                                                                                                                    if (ULong.m1869equalsimpl0(((Color) mutableState70.getValue()).value, j13)) {
                                                                                                                                        gapComposer15.startReplaceGroup(-514611911);
                                                                                                                                        j4 = ((MaterialTheme$Values) gapComposer15.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.primary;
                                                                                                                                        i15 = 0;
                                                                                                                                        gapComposer15.end(false);
                                                                                                                                    } else {
                                                                                                                                        i15 = 0;
                                                                                                                                        gapComposer15.startReplaceGroup(-514470551);
                                                                                                                                        gapComposer15.end(false);
                                                                                                                                        j4 = 0;
                                                                                                                                    }
                                                                                                                                    BoxKt.Box(ImageKt.m42borderxT4_qwU(modifierM46clickableoSLSa3U$default3, 2.0f, j4, RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(8.0f)), gapComposer15, i15);
                                                                                                                                    mutableState69 = mutableState70;
                                                                                                                                }
                                                                                                                                final MutableState mutableState77 = mutableState69;
                                                                                                                                gapComposer15.end(false);
                                                                                                                                gapComposer15.end(true);
                                                                                                                                OffsetKt.Spacer(gapComposer15, SizeKt.m145height3ABfNKs(companion2, 12.0f));
                                                                                                                                final CoroutineScope coroutineScope12 = coroutineScope11;
                                                                                                                                boolean zChangedInstance8 = gapComposer15.changedInstance(coroutineScope12);
                                                                                                                                final WindowInfo windowInfo3 = windowInfo2;
                                                                                                                                boolean zChanged31 = zChangedInstance8 | gapComposer15.changed(windowInfo3);
                                                                                                                                final Context context14 = context13;
                                                                                                                                boolean zChangedInstance9 = zChanged31 | gapComposer15.changedInstance(context14);
                                                                                                                                final String str33 = str24;
                                                                                                                                boolean zChanged32 = zChangedInstance9 | gapComposer15.changed(str33);
                                                                                                                                final String str34 = str25;
                                                                                                                                boolean zChanged33 = zChanged32 | gapComposer15.changed(str34);
                                                                                                                                final String str35 = str26;
                                                                                                                                boolean zChanged34 = zChanged33 | gapComposer15.changed(str35) | gapComposer15.changed(str32);
                                                                                                                                final Density density4 = density3;
                                                                                                                                boolean zChanged35 = zChanged34 | gapComposer15.changed(density4);
                                                                                                                                final MutableState mutableState78 = mutableState59;
                                                                                                                                boolean zChanged36 = zChanged35 | gapComposer15.changed(mutableState78);
                                                                                                                                final String str36 = str28;
                                                                                                                                boolean zChanged37 = zChanged36 | gapComposer15.changed(str36);
                                                                                                                                final String str37 = str29;
                                                                                                                                boolean zChanged38 = zChanged37 | gapComposer15.changed(str37);
                                                                                                                                Object objRememberedValue68 = gapComposer15.rememberedValue();
                                                                                                                                if (zChanged38 || objRememberedValue68 == neverEqualPolicy4) {
                                                                                                                                    final MutableState mutableState79 = mutableState64;
                                                                                                                                    final MutableState mutableState80 = mutableState65;
                                                                                                                                    final MutableState mutableState81 = mutableState68;
                                                                                                                                    objRememberedValue68 = new Function0() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda43
                                                                                                                                        @Override // kotlin.jvm.functions.Function0
                                                                                                                                        public final Object invoke() {
                                                                                                                                            mutableState79.setValue(Boolean.FALSE);
                                                                                                                                            Boolean bool8 = Boolean.TRUE;
                                                                                                                                            MutableState mutableState82 = mutableState80;
                                                                                                                                            mutableState82.setValue(bool8);
                                                                                                                                            AwaitKt.launch$default(coroutineScope12, null, null, new OriginalLyricsKt$OriginalLyrics$13$11$1$1$6$1$1(windowInfo3, context14, str33, str34, str35, str32, density4, str36, str37, mutableState67, mutableState66, mutableState81, mutableState77, mutableState78, mutableState82, null), 3);
                                                                                                                                            return Unit.INSTANCE;
                                                                                                                                        }
                                                                                                                                    };
                                                                                                                                    gapComposer15.updateRememberedValue(objRememberedValue68);
                                                                                                                                }
                                                                                                                                CardKt.Button((Function0) objRememberedValue68, SizeKt.fillMaxWidth(companion2, 1.0f), false, null, null, null, null, null, null, DialogKt.f32lambda$521944103, gapComposer15, 805306416, 508);
                                                                                                                                gapComposer15.end(true);
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        gapComposer11.skipToGroupEnd();
                                                                                                                    }
                                                                                                                    return Unit.INSTANCE;
                                                                                                                }
                                                                                                            }, gapComposer10), gapComposer10, 196614, 28);
                                                                                                        } else {
                                                                                                            gapComposer10.skipToGroupEnd();
                                                                                                        }
                                                                                                        return Unit.INSTANCE;
                                                                                                    }
                                                                                                }, gapComposer6), gapComposer6, 3078, 6);
                                                                                                gapComposer6.end(false);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            updater$$ExternalSyntheticLambda04 = updater$$ExternalSyntheticLambda06;
                                                                            updater$$ExternalSyntheticLambda05 = updater$$ExternalSyntheticLambda02;
                                                                            gapComposer7.end(true);
                                                                            final String str1222 = str4;
                                                                            zAreEqual = Intrinsics.areEqual(str1222, "LYRICS_NOT_FOUND");
                                                                            final MutableState mutableState3822 = mutableState312;
                                                                            final MutableState mutableState3922 = mutableState9;
                                                                            MutableState mutableState4022 = originalLyricsKt$OriginalLyrics$$inlined$rememberEnumPreference$22;
                                                                            List list722 = list52;
                                                                            final MutableState mutableState4122 = mutableState4022;
                                                                            final boolean z1722 = z132;
                                                                            final CoroutineScope coroutineScope922 = coroutineScope2;
                                                                            final SnapshotStateList snapshotStateList422 = snapshotStateList2;
                                                                            Object obj4922 = Composer.Companion.Empty;
                                                                            if (zAreEqual) {
                                                                            }
                                                                            BiasAlignment biasAlignment222 = Alignment.Companion.BottomCenter;
                                                                            Modifier modifierM139paddingqDBjuR0$default222 = OffsetKt.m139paddingqDBjuR0$default(boxWithConstraintsScopeImpl.align(companion, biasAlignment222), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 16.0f, 7);
                                                                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy322 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment222, z15);
                                                                            int iHashCode322 = Long.hashCode(gapComposer5.compositeKeyHashCode);
                                                                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope322 = gapComposer5.currentCompositionLocalScope();
                                                                            Modifier modifierMaterializeModifier322 = ZIndexModifierKt.materializeModifier(gapComposer5, modifierM139paddingqDBjuR0$default222);
                                                                            gapComposer5.startReusableNode();
                                                                            if (gapComposer5.inserting) {
                                                                            }
                                                                            Stack.m390setimpl(gapComposer5, measurePolicyMaybeCachedBoxMeasurePolicy322, updater$$ExternalSyntheticLambda03);
                                                                            Stack.m390setimpl(gapComposer5, persistentCompositionLocalHashMapCurrentCompositionLocalScope322, updater$$ExternalSyntheticLambda07);
                                                                            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode322, gapComposer5, updater$$ExternalSyntheticLambda08, gapComposer5);
                                                                            Stack.m390setimpl(gapComposer5, modifierMaterializeModifier322, updater$$ExternalSyntheticLambda09);
                                                                            if (((Boolean) mutableState33.getValue()).booleanValue()) {
                                                                                objRememberedValue52 = gapComposer5.rememberedValue();
                                                                                if (objRememberedValue52 == obj48) {
                                                                                }
                                                                                float f222 = f;
                                                                                EnterTransitionImpl enterTransitionImplPlus32 = EnterExitTransitionKt.slideInVertically$default(1, (Function1) objRememberedValue52).plus(EnterExitTransitionKt.fadeIn$default(null, f222, 3));
                                                                                objRememberedValue53 = gapComposer5.rememberedValue();
                                                                                if (objRememberedValue53 == obj48) {
                                                                                }
                                                                                gapComposer6 = gapComposer5;
                                                                                CrossfadeKt.AnimatedVisibility(z20, null, enterTransitionImplPlus32, EnterExitTransitionKt.slideOutVertically$default(1, (Function1) objRememberedValue53).plus(EnterExitTransitionKt.fadeOut$default(null, f222, 3)), null, Expect_jvmKt.rememberComposableLambda(712826454, new QueueKt$$ExternalSyntheticLambda21(mutableStateRememberUpdatedState2, (byte) 2), gapComposer5), gapComposer6, 200064, 18);
                                                                                boolean zBooleanValue322 = ((Boolean) mutableState34.getValue()).booleanValue();
                                                                                objRememberedValue54 = gapComposer6.rememberedValue();
                                                                                if (objRememberedValue54 == obj48) {
                                                                                }
                                                                                Continuation continuation322 = null;
                                                                                EnterTransitionImpl enterTransitionImplPlus222 = EnterExitTransitionKt.slideInVertically$default(1, (Function1) objRememberedValue54).plus(EnterExitTransitionKt.fadeIn$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3));
                                                                                objRememberedValue55 = gapComposer6.rememberedValue();
                                                                                if (objRememberedValue55 == obj48) {
                                                                                }
                                                                                ExitTransitionImpl exitTransitionImplPlus22 = EnterExitTransitionKt.slideOutVertically$default(1, (Function1) objRememberedValue55).plus(EnterExitTransitionKt.fadeOut$default(null, CropImageView.DEFAULT_ASPECT_RATIO, 3));
                                                                                final State state222 = mutableStateCollectAsStateWithLifecycle3;
                                                                                MutableState mutableState5122 = mutableState23;
                                                                                MutableState mutableState5222 = mutableState22;
                                                                                CrossfadeKt.AnimatedVisibility(zBooleanValue322, null, enterTransitionImplPlus222, exitTransitionImplPlus22, null, Expect_jvmKt.rememberComposableLambda(-1379633025, new QueueMenuKt$$ExternalSyntheticLambda12(mutableState34, (Object) list6, (Object) state222, (Object) snapshotStateList422, (Object) mutableState5122, (Object) mutableState5222, (byte) 1), gapComposer6), gapComposer6, 200064, 18);
                                                                                gapComposer6.end(true);
                                                                                mutableState35 = mutableState21;
                                                                                if (((Boolean) mutableState35.getValue()).booleanValue()) {
                                                                                }
                                                                                zBooleanValue2 = ((Boolean) mutableState5222.getValue()).booleanValue();
                                                                                Context context1122 = context4;
                                                                                str9 = strStringResource2;
                                                                                mutableState36 = mutableState24;
                                                                                if (zBooleanValue2) {
                                                                                    str10 = str9;
                                                                                    mutableState37 = mutableState36;
                                                                                    gapComposer6.startReplaceGroup(1204676055);
                                                                                    gapComposer6.end(false);
                                                                                    if (((Boolean) mutableState37.getValue()).booleanValue()) {
                                                                                        gapComposer6.startReplaceGroup(1220142327);
                                                                                        gapComposer6.end(false);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        throw Format$$ExternalSyntheticOutline0.m(gapComposer7, -358866096, false);
                                                                    }
                                                                    gapComposer7.skipToGroupEnd();
                                                                    return Unit.INSTANCE;
                                                                }
                                                            }, gapComposer2), gapComposer2, 3120, 4);
                                                            gapComposer = gapComposer2;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            i4 = 0;
            continuation = null;
            OriginalLyricsKt$OriginalLyrics$4$1 originalLyricsKt$OriginalLyrics$4$1 = new OriginalLyricsKt$OriginalLyrics$4$1(list2, continuation, false ? 1 : 0);
            gapComposer2.updateRememberedValue(originalLyricsKt$OriginalLyrics$4$1);
            obj3 = originalLyricsKt$OriginalLyrics$4$1;
            Stack.LaunchedEffect(gapComposer2, unit, (Function2) obj3);
            long j22 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.onSurface;
            objRememberedValue = gapComposer2.rememberedValue();
            Object objM3 = objRememberedValue;
            if (objRememberedValue == neverEqualPolicy2) {
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState22 = (ParcelableSnapshotMutableIntState) objM3;
            objRememberedValue2 = gapComposer2.rememberedValue();
            Object obj292 = objRememberedValue2;
            if (objRememberedValue2 == neverEqualPolicy2) {
            }
            final ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState52 = (ParcelableSnapshotMutableLongState) obj292;
            Object[] objArr22 = new Object[i4];
            objRememberedValue3 = gapComposer2.rememberedValue();
            if (objRememberedValue3 != neverEqualPolicy2) {
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState32 = (ParcelableSnapshotMutableIntState) SaverKt.rememberSaveable(objArr22, (Function0) obj4, gapComposer2, 48);
            Object[] objArr32 = new Object[i4];
            objRememberedValue4 = gapComposer2.rememberedValue();
            if (objRememberedValue4 != neverEqualPolicy2) {
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState42 = (ParcelableSnapshotMutableIntState) SaverKt.rememberSaveable(objArr32, (Function0) obj5, gapComposer2, 48);
            Object[] objArr42 = new Object[i4];
            objRememberedValue5 = gapComposer2.rememberedValue();
            Object obj302 = objRememberedValue5;
            if (objRememberedValue5 == neverEqualPolicy2) {
            }
            ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState62 = (ParcelableSnapshotMutableLongState) SaverKt.rememberSaveable(objArr42, (Function0) obj302, gapComposer2, 48);
            objRememberedValue6 = gapComposer2.rememberedValue();
            Object obj312 = objRememberedValue6;
            if (objRememberedValue6 == neverEqualPolicy2) {
            }
            MutableState mutableState172 = (MutableState) obj312;
            Object[] objArr52 = new Object[i4];
            objRememberedValue7 = gapComposer2.rememberedValue();
            Object obj322 = objRememberedValue7;
            if (objRememberedValue7 == neverEqualPolicy2) {
            }
            MutableState mutableState182 = (MutableState) SaverKt.rememberSaveable(objArr52, (Function0) obj322, gapComposer2, 48);
            Object[] objArr62 = new Object[i4];
            objRememberedValue8 = gapComposer2.rememberedValue();
            Object obj332 = objRememberedValue8;
            if (objRememberedValue8 == neverEqualPolicy2) {
            }
            MutableState mutableState192 = (MutableState) SaverKt.rememberSaveable(objArr62, (Function0) obj332, gapComposer2, 48);
            Object[] objArr72 = new Object[i4];
            objRememberedValue9 = gapComposer2.rememberedValue();
            Object obj342 = objRememberedValue9;
            if (objRememberedValue9 == neverEqualPolicy2) {
            }
            MutableState mutableState202 = (MutableState) SaverKt.rememberSaveable(objArr72, (Function0) obj342, gapComposer2, 48);
            objRememberedValue10 = gapComposer2.rememberedValue();
            Object obj352 = objRememberedValue10;
            if (objRememberedValue10 == neverEqualPolicy2) {
            }
            final MutableState mutableState212 = (MutableState) obj352;
            objRememberedValue11 = gapComposer2.rememberedValue();
            Object obj362 = objRememberedValue11;
            if (objRememberedValue11 == neverEqualPolicy2) {
            }
            final MutableState mutableState222 = (MutableState) obj362;
            objRememberedValue12 = gapComposer2.rememberedValue();
            Object obj372 = objRememberedValue12;
            if (objRememberedValue12 == neverEqualPolicy2) {
            }
            final MutableState mutableState232 = (MutableState) obj372;
            objRememberedValue13 = gapComposer2.rememberedValue();
            Object obj382 = objRememberedValue13;
            if (objRememberedValue13 == neverEqualPolicy2) {
            }
            final MutableState mutableState242 = (MutableState) obj382;
            objRememberedValue14 = gapComposer2.rememberedValue();
            if (objRememberedValue14 != neverEqualPolicy2) {
            }
            final MutableState mutableState252 = (MutableState) obj6;
            objRememberedValue15 = gapComposer2.rememberedValue();
            Object obj392 = objRememberedValue15;
            if (objRememberedValue15 == neverEqualPolicy2) {
            }
            final MutableState mutableState262 = (MutableState) obj392;
            objRememberedValue16 = gapComposer2.rememberedValue();
            Object obj402 = objRememberedValue16;
            if (objRememberedValue16 == neverEqualPolicy2) {
            }
            final MutableState mutableState272 = (MutableState) obj402;
            Object[] objArr82 = new Object[0];
            objRememberedValue17 = gapComposer2.rememberedValue();
            Object obj412 = objRememberedValue17;
            if (objRememberedValue17 == neverEqualPolicy2) {
            }
            MutableState mutableState282 = (MutableState) SaverKt.rememberSaveable(objArr82, (Function0) obj412, gapComposer2, 48);
            objRememberedValue18 = gapComposer2.rememberedValue();
            Object objM22 = objRememberedValue18;
            if (objRememberedValue18 == neverEqualPolicy2) {
            }
            SnapshotStateList snapshotStateList32 = (SnapshotStateList) objM22;
            objRememberedValue19 = gapComposer2.rememberedValue();
            Object obj422 = objRememberedValue19;
            if (objRememberedValue19 == neverEqualPolicy2) {
            }
            final MutableState mutableState292 = (MutableState) obj422;
            lyricsEntity = (LyricsEntity) mutableState.getValue();
            if ((lyricsEntity == null ? lyricsEntity.provider : continuation2) == null) {
            }
        } else {
            GapComposer gapComposer5 = gapComposer3;
            modifier2 = modifier;
            gapComposer5.skipToGroupEnd();
            gapComposer = gapComposer5;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup2 = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup2 != null) {
            final byte b2 = 1;
            final Modifier modifier3 = modifier2;
            recomposeScopeImplEndRestartGroup2.block = new Function2() { // from class: com.metrolist.music.ui.component.OriginalLyricsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj112, Object obj122) {
                    byte b22 = b2;
                    Unit unit22 = Unit.INSTANCE;
                    int i62 = i;
                    boolean z112 = z;
                    Modifier modifier32 = modifier3;
                    Function0 function03 = function0;
                    Composer composer2 = (Composer) obj112;
                    ((Integer) obj122).getClass();
                    switch (b22) {
                        case 0:
                            OriginalLyricsKt.OriginalLyrics(Stack.updateChangedFlags(i62 | 1), composer2, modifier32, function03, z112);
                            break;
                        default:
                            OriginalLyricsKt.OriginalLyrics(Stack.updateChangedFlags(i62 | 1), composer2, modifier32, function03, z112);
                            break;
                    }
                    return unit22;
                }
            };
        }
    }

    public static final String OriginalLyrics$lambda$109$3$0$3$5$0(MutableState mutableState) {
        return (String) mutableState.getValue();
    }

    public static final String OriginalLyrics$lambda$109$3$0$3$5$14(MutableState mutableState) {
        return (String) mutableState.getValue();
    }

    public static final Song OriginalLyrics$lambda$21(State state) {
        return (Song) state.getValue();
    }

    public static final LyricsAnimationStyle OriginalLyrics$lambda$7(MutableState mutableState) {
        return (LyricsAnimationStyle) mutableState.getValue();
    }

    public static final boolean OriginalLyrics$lambda$85(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b8, code lost:
    
        if (androidx.compose.foundation.lazy.LazyListState.scrollToItem$default(r6, r8, r0) == r9) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object OriginalLyrics$performSmoothPageScroll(LazyListState lazyListState, MutableState mutableState, List list, boolean z, int i, int i2, ContinuationImpl continuationImpl) {
        OriginalLyricsKt$OriginalLyrics$performSmoothPageScroll$1 originalLyricsKt$OriginalLyrics$performSmoothPageScroll$1;
        Integer numOriginalLyrics$resolveListScrollIndex;
        Object next;
        if (continuationImpl instanceof OriginalLyricsKt$OriginalLyrics$performSmoothPageScroll$1) {
            originalLyricsKt$OriginalLyrics$performSmoothPageScroll$1 = (OriginalLyricsKt$OriginalLyrics$performSmoothPageScroll$1) continuationImpl;
            int i3 = originalLyricsKt$OriginalLyrics$performSmoothPageScroll$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                originalLyricsKt$OriginalLyrics$performSmoothPageScroll$1.label = i3 - Integer.MIN_VALUE;
            } else {
                originalLyricsKt$OriginalLyrics$performSmoothPageScroll$1 = new OriginalLyricsKt$OriginalLyrics$performSmoothPageScroll$1(continuationImpl);
            }
        }
        Object obj = originalLyricsKt$OriginalLyrics$performSmoothPageScroll$1.result;
        int i4 = originalLyricsKt$OriginalLyrics$performSmoothPageScroll$1.label;
        Unit unit = Unit.INSTANCE;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                if (((Boolean) mutableState.getValue()).booleanValue() || (numOriginalLyrics$resolveListScrollIndex = OriginalLyrics$resolveListScrollIndex(list, z, lazyListState, i)) == null) {
                    return unit;
                }
                int iIntValue = numOriginalLyrics$resolveListScrollIndex.intValue();
                mutableState.setValue(Boolean.TRUE);
                Iterator it = lazyListState.getLayoutInfo().visibleItemsInfo.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((LazyListMeasuredItem) next).index == iIntValue) {
                        break;
                    }
                }
                LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) next;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (lazyListMeasuredItem != null) {
                    int i5 = (lazyListMeasuredItem.offset + (lazyListMeasuredItem.size / 2)) - (lazyListState.getLayoutInfo().viewportStartOffset + ((lazyListState.getLayoutInfo().viewportEndOffset - lazyListState.getLayoutInfo().viewportStartOffset) / 2));
                    if (Math.abs(i5) > 10) {
                        TweenSpec tweenSpecTween$default = ArcSplineKt.tween$default(i2, 0, null, 6);
                        originalLyricsKt$OriginalLyrics$performSmoothPageScroll$1.L$1 = mutableState;
                        originalLyricsKt$OriginalLyrics$performSmoothPageScroll$1.label = 1;
                        if (ScrollableKt.animateScrollBy(lazyListState, i5, tweenSpecTween$default, originalLyricsKt$OriginalLyrics$performSmoothPageScroll$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    originalLyricsKt$OriginalLyrics$performSmoothPageScroll$1.L$1 = mutableState;
                    originalLyricsKt$OriginalLyrics$performSmoothPageScroll$1.label = 2;
                }
            } else {
                if (i4 != 1 && i4 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutableState = originalLyricsKt$OriginalLyrics$performSmoothPageScroll$1.L$1;
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        } finally {
            mutableState.setValue(Boolean.FALSE);
        }
    }

    public static final Integer OriginalLyrics$resolveListScrollIndex(List list, boolean z, LazyListState lazyListState, int i) {
        if (i < 0 || list.isEmpty()) {
            return null;
        }
        int size = list.size() - 1;
        if (i > size) {
            i = size;
        }
        if (z) {
            i++;
        }
        Integer numValueOf = Integer.valueOf(lazyListState.getLayoutInfo().totalItemsCount);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : list.size() + (z ? 1 : 0);
        if (iIntValue <= 0) {
            return null;
        }
        return Integer.valueOf(UuidKt.coerceIn(i, 0, iIntValue - 1));
    }
}
