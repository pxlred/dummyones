package com.metrolist.music.ui.component;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.Layout;
import android.widget.Toast;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme$Values;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.StateListIterator;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.unit.Density;
import coil3.network.HttpException;
import com.metrolist.music.constants.AddToPlaylistPosition;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SongEntity;
import com.metrolist.music.discord.DiscordRpcManager;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.playback.PlayerConnection;
import com.metrolist.music.playback.queues.ListQueue;
import com.metrolist.music.ui.screens.AlbumScreenKt$AlbumScreen$3$1$4$3;
import com.metrolist.music.ui.screens.AlbumScreenKt$AlbumScreen$3$1$4$onCheckedChange$1$1;
import com.metrolist.music.ui.screens.playlist.TopPlaylistScreenKt$TopPlaylistScreen$8$1$1$4$1$1;
import com.metrolist.music.ui.screens.settings.LyricsPosition;
import com.metrolist.music.utils.ComposeToImage$createLyricsImage$2;
import com.metrolist.music.utils.UtilsKt;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.SemaphoreImpl;
import kotlinx.coroutines.sync.SemaphoreKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class ExperimentalLyricsKt$ExperimentalLyrics$19$1 implements Function4 {
    public final /* synthetic */ Object $arts;
    public final /* synthetic */ Object $configuration;
    public final /* synthetic */ Object $context;
    public final /* synthetic */ Object $density;
    public final /* synthetic */ Object $lyricsTextPosition$delegate;
    public final /* synthetic */ Object $mediaMetadata$delegate;
    public final /* synthetic */ byte $r8$classId = 2;
    public final /* synthetic */ Object $scope;
    public final /* synthetic */ MutableState $showColorPickerDialog$delegate;
    public final /* synthetic */ MutableState $showProgressDialog$delegate;
    public final /* synthetic */ Object $title;
    public final /* synthetic */ Object $txt;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.ui.component.ExperimentalLyricsKt$ExperimentalLyrics$19$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ String $arts;
        public final /* synthetic */ long $bgColor;
        public final /* synthetic */ Configuration $configuration;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ Density $density;
        public final /* synthetic */ ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$2 $lyricsTextPosition$delegate;
        public final /* synthetic */ MutableState $mediaMetadata$delegate;
        public final /* synthetic */ long $secTextColor;
        public final /* synthetic */ MutableState $showProgressDialog$delegate;
        public final /* synthetic */ LyricsBackgroundStyle $style;
        public final /* synthetic */ long $textColor;
        public final /* synthetic */ String $title;
        public final /* synthetic */ String $txt;
        public boolean label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, String str, String str2, String str3, Configuration configuration, Density density, long j, LyricsBackgroundStyle lyricsBackgroundStyle, long j2, long j3, MutableState mutableState, ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$2 experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$2, MutableState mutableState2, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$title = str;
            this.$arts = str2;
            this.$txt = str3;
            this.$configuration = configuration;
            this.$density = density;
            this.$bgColor = j;
            this.$style = lyricsBackgroundStyle;
            this.$textColor = j2;
            this.$secTextColor = j3;
            this.$mediaMetadata$delegate = mutableState;
            this.$lyricsTextPosition$delegate = experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$2;
            this.$showProgressDialog$delegate = mutableState2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$context, this.$title, this.$arts, this.$txt, this.$configuration, this.$density, this.$bgColor, this.$style, this.$textColor, this.$secTextColor, this.$mediaMetadata$delegate, this.$lyricsTextPosition$delegate, this.$showProgressDialog$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LyricsBackgroundStyle lyricsBackgroundStyle;
            Object objWithContext;
            Density density = this.$density;
            Configuration configuration = this.$configuration;
            boolean z = this.label;
            MutableState mutableState = this.$showProgressDialog$delegate;
            Context context = this.$context;
            try {
                try {
                    if (!z) {
                        ResultKt.throwOnFailure(obj);
                        Context context2 = this.$context;
                        MediaMetadata mediaMetadata = (MediaMetadata) this.$mediaMetadata$delegate.getValue();
                        String str = mediaMetadata != null ? mediaMetadata.thumbnailUrl : null;
                        String str2 = this.$title;
                        String str3 = this.$arts;
                        String str4 = this.$txt;
                        int i = configuration.screenWidthDp;
                        density.getDensity();
                        density.getDensity();
                        Integer num = new Integer(ColorKt.m498toArgb8_81llA(this.$bgColor));
                        int iOrdinal = this.$style.ordinal();
                        if (iOrdinal == 0) {
                            lyricsBackgroundStyle = LyricsBackgroundStyle.SOLID;
                        } else if (iOrdinal == 1) {
                            lyricsBackgroundStyle = LyricsBackgroundStyle.BLUR;
                        } else {
                            if (iOrdinal != 2) {
                                throw new HttpException();
                            }
                            lyricsBackgroundStyle = LyricsBackgroundStyle.GRADIENT;
                        }
                        LyricsBackgroundStyle lyricsBackgroundStyle2 = lyricsBackgroundStyle;
                        Integer num2 = new Integer(ColorKt.m498toArgb8_81llA(this.$textColor));
                        Integer num3 = new Integer(ColorKt.m498toArgb8_81llA(this.$secTextColor));
                        int iOrdinal2 = ((LyricsPosition) this.$lyricsTextPosition$delegate.getValue()).ordinal();
                        Layout.Alignment alignment = iOrdinal2 != 0 ? iOrdinal2 != 1 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL;
                        this.label = true;
                        objWithContext = AwaitKt.withContext(Dispatchers.Default, new ComposeToImage$createLyricsImage$2(num, num2, num3, str, context2, lyricsBackgroundStyle2, str2, str3, str4, alignment, null), this);
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objWithContext == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (!z) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        objWithContext = obj;
                    }
                    Uri uriSaveBitmapAsFile = UtilsKt.saveBitmapAsFile(context, (Bitmap) objWithContext, "lyrics_" + System.currentTimeMillis());
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/png");
                    intent.putExtra("android.intent.extra.STREAM", uriSaveBitmapAsFile);
                    intent.addFlags(1);
                    context.startActivity(Intent.createChooser(intent, context.getString(R.string.share_lyrics)));
                } catch (Exception e) {
                    Toast.makeText(context, context.getString(R.string.failed_to_create_image, e.getMessage()), 0).show();
                }
                return Unit.INSTANCE;
            } finally {
                mutableState.setValue(Boolean.FALSE);
            }
        }
    }

    public ExperimentalLyricsKt$ExperimentalLyrics$19$1(List list, List list2, MutableState mutableState, HapticFeedback hapticFeedback, MutableState mutableState2, List list3, State state, PlayerConnection playerConnection, MutableState mutableState3, State state2, MenuState menuState) {
        this.$scope = list;
        this.$context = list2;
        this.$showColorPickerDialog$delegate = mutableState;
        this.$title = hapticFeedback;
        this.$showProgressDialog$delegate = mutableState2;
        this.$arts = list3;
        this.$txt = state;
        this.$configuration = playerConnection;
        this.$mediaMetadata$delegate = mutableState3;
        this.$density = state2;
        this.$lyricsTextPosition$delegate = menuState;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        long j;
        Playlist playlist;
        Object obj5;
        int i2;
        Song song;
        final Song song2;
        byte b = this.$r8$classId;
        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.$showColorPickerDialog$delegate;
        Object obj6 = this.$mediaMetadata$delegate;
        Object obj7 = this.$lyricsTextPosition$delegate;
        Object obj8 = this.$density;
        Object obj9 = this.$scope;
        Object obj10 = this.$configuration;
        Object obj11 = this.$arts;
        boolean z = true;
        Object obj12 = this.$title;
        Object obj13 = this.$txt;
        Object obj14 = this.$context;
        switch (b) {
            case 0:
                long j2 = ((Color) obj).value;
                long j3 = ((Color) obj2).value;
                long j4 = ((Color) obj3).value;
                LyricsBackgroundStyle lyricsBackgroundStyle = (LyricsBackgroundStyle) obj4;
                lyricsBackgroundStyle.getClass();
                mutableState.setValue(Boolean.FALSE);
                Boolean bool = Boolean.TRUE;
                MutableState mutableState2 = this.$showProgressDialog$delegate;
                mutableState2.setValue(bool);
                AwaitKt.launch$default((CoroutineScope) obj9, null, null, new AnonymousClass1((Context) obj14, (String) obj12, (String) obj11, (String) obj13, (Configuration) obj10, (Density) obj8, j2, lyricsBackgroundStyle, j3, j4, (MutableState) obj6, (ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$2) obj7, mutableState2, null), 3);
                break;
            case 1:
                LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj;
                int iIntValue = ((Number) obj2).intValue();
                Composer composer = (Composer) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = (((GapComposer) composer).changed(lazyItemScopeImpl) ? 4 : 2) | iIntValue2;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((GapComposer) composer).changed(iIntValue) ? 32 : 16;
                }
                GapComposer gapComposer = (GapComposer) composer;
                if (!gapComposer.shouldExecute(i & 1, (i & 147) != 146)) {
                    gapComposer.skipToGroupEnd();
                    break;
                } else {
                    final Playlist playlist2 = (Playlist) ((List) obj6).get(iIntValue);
                    gapComposer.startReplaceGroup(-1259014618);
                    if (((Set) mutableState.getValue()).contains(playlist2.playlist.id)) {
                        gapComposer.startReplaceGroup(-179158935);
                        j = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.surfaceContainer;
                        gapComposer.end(false);
                    } else {
                        gapComposer.startReplaceGroup(-179157404);
                        gapComposer.end(false);
                        j = 0;
                    }
                    Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(ClipKt.clip(OffsetKt.m136paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 8.0f, 2.0f), RoundedCornerShapeKt.m185RoundedCornerShape0680j_4(16.0f)), ((Color) SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j, ArcSplineKt.spring$default(CropImageView.DEFAULT_ASPECT_RATIO, 400.0f, null, 5), "playlistBg", gapComposer, 432, 8).getValue()).value, ColorKt.RectangleShape);
                    boolean zChanged = gapComposer.changed((Function1) obj14) | gapComposer.changed(playlist2) | gapComposer.changedInstance((CoroutineScope) obj9) | gapComposer.changed((Function0) obj12) | gapComposer.changed((SnapshotStateList) obj11) | gapComposer.changed((Function1) obj13) | gapComposer.changedInstance((MusicDatabase) obj10) | gapComposer.changed((Function1) obj8) | gapComposer.changed(((AddToPlaylistPosition) obj7).ordinal());
                    Object objRememberedValue = gapComposer.rememberedValue();
                    if (zChanged || objRememberedValue == neverEqualPolicy) {
                        final CoroutineScope coroutineScope = (CoroutineScope) obj9;
                        final Function0 function0 = (Function0) obj12;
                        final SnapshotStateList snapshotStateList = (SnapshotStateList) obj11;
                        final Function1 function1 = (Function1) obj13;
                        final MusicDatabase musicDatabase = (MusicDatabase) obj10;
                        final AddToPlaylistPosition addToPlaylistPosition = (AddToPlaylistPosition) obj7;
                        final Function1 function12 = (Function1) obj14;
                        final Function1 function13 = (Function1) obj8;
                        final MutableState mutableState3 = this.$showProgressDialog$delegate;
                        objRememberedValue = new Function0() { // from class: com.metrolist.music.ui.menu.AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$3$1$4$1$1

                            /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
                            /* renamed from: com.metrolist.music.ui.menu.AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$3$1$4$1$1$1, reason: invalid class name */
                            public final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                public final /* synthetic */ AddToPlaylistPosition $addToPlaylistPosition;
                                public final /* synthetic */ CoroutineScope $coroutineScope;
                                public final /* synthetic */ MusicDatabase $database;
                                public final /* synthetic */ Function0 $onDismiss;
                                public final /* synthetic */ Function1 $onPercentageChange;
                                public final /* synthetic */ Function1 $onProgressStart;
                                public final /* synthetic */ Function1 $onSongChange;
                                public final /* synthetic */ Playlist $playlist;
                                public final /* synthetic */ SnapshotStateList $songs;
                                public int I$0;
                                public String[] L$2;
                                public Throwable L$3;
                                public Iterator L$5;
                                public byte label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass1(Function0 function0, SnapshotStateList snapshotStateList, Function1 function1, MusicDatabase musicDatabase, Playlist playlist, AddToPlaylistPosition addToPlaylistPosition, CoroutineScope coroutineScope, Function1 function12, Function1 function13, Continuation continuation) {
                                    super(2, continuation);
                                    this.$onDismiss = function0;
                                    this.$songs = snapshotStateList;
                                    this.$onProgressStart = function1;
                                    this.$database = musicDatabase;
                                    this.$playlist = playlist;
                                    this.$addToPlaylistPosition = addToPlaylistPosition;
                                    this.$coroutineScope = coroutineScope;
                                    this.$onSongChange = function12;
                                    this.$onPercentageChange = function13;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation create(Object obj, Continuation continuation) {
                                    return new AnonymousClass1(this.$onDismiss, this.$songs, this.$onProgressStart, this.$database, this.$playlist, this.$addToPlaylistPosition, this.$coroutineScope, this.$onSongChange, this.$onPercentageChange, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:50:0x0109, code lost:
                                
                                    r0 = r25.$database;
                                    r5 = r25.$playlist;
                                    r7 = kotlin.collections.ArraysKt.filterNotNull(r13);
                                    r8 = new java.util.ArrayList(kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r7, 10));
                                    r2 = r7.size();
                                    r9 = 0;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:51:0x011f, code lost:
                                
                                    if (r9 >= r2) goto L78;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:52:0x0121, code lost:
                                
                                    r10 = r7.get(r9);
                                    r9 = r9 + 1;
                                    r8.add(new kotlin.Pair((java.lang.String) r10, null));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:53:0x0133, code lost:
                                
                                    r2 = r25.$addToPlaylistPosition.prepend;
                                    r25.L$2 = null;
                                    r25.L$3 = null;
                                    r25.L$5 = null;
                                    r25.I$0 = r4;
                                    r25.label = 2;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:54:0x0149, code lost:
                                
                                    if (r0.$$delegate_0.addSongsToPlaylist(r5, r8, r2, r25) != r11) goto L56;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
                                
                                    r2 = r4;
                                 */
                                /* JADX WARN: Removed duplicated region for block: B:63:0x0184 A[EDGE_INSN: B:47:0x0104->B:63:0x0184 BREAK  A[LOOP:0: B:65:0x00e6->B:77:?], RETURN] */
                                /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final Object invokeSuspend(Object obj) throws Throwable {
                                    int i;
                                    int i2;
                                    Iterator it;
                                    int i3;
                                    String[] strArr;
                                    HandlerContext handlerContext;
                                    DiscordRpcManager.AnonymousClass1 anonymousClass1;
                                    HandlerContext handlerContext2;
                                    DiscordRpcManager.AnonymousClass1 anonymousClass12;
                                    byte b = this.label;
                                    Unit unit = Unit.INSTANCE;
                                    Function1 function1 = this.$onProgressStart;
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                    if (b == 0) {
                                        ResultKt.throwOnFailure(obj);
                                        this.$onDismiss.invoke();
                                        SnapshotStateList snapshotStateList = this.$songs;
                                        int size = snapshotStateList.size();
                                        if (size != 0) {
                                            AtomicInteger atomicInteger = new AtomicInteger(0);
                                            int i4 = SemaphoreKt.MAX_SPIN_CYCLES;
                                            SemaphoreImpl semaphoreImpl = new SemaphoreImpl(15);
                                            String[] strArr2 = new String[size];
                                            function1.invoke(Boolean.TRUE);
                                            try {
                                                CoroutineScope coroutineScope = this.$coroutineScope;
                                                Function1 function12 = this.$onSongChange;
                                                Function1 function13 = this.$onPercentageChange;
                                                MusicDatabase musicDatabase = this.$database;
                                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList, 10));
                                                ListIterator listIterator = snapshotStateList.listIterator();
                                                int i5 = 0;
                                                while (true) {
                                                    StateListIterator stateListIterator = (StateListIterator) listIterator;
                                                    if (!stateListIterator.hasNext()) {
                                                        int i6 = size;
                                                        String[] strArr3 = strArr2;
                                                        it = arrayList.iterator();
                                                        i3 = i6;
                                                        strArr = strArr3;
                                                        break;
                                                    }
                                                    Object next = stateListIterator.next();
                                                    int i7 = i5 + 1;
                                                    if (i5 < 0) {
                                                        CollectionsKt__IterablesKt.throwIndexOverflow();
                                                        throw null;
                                                    }
                                                    i = size;
                                                    try {
                                                        Function1 function14 = function12;
                                                        Function1 function15 = function13;
                                                        MusicDatabase musicDatabase2 = musicDatabase;
                                                        String[] strArr4 = strArr2;
                                                        arrayList.add(AwaitKt.launch$default(coroutineScope, null, null, new AddToPlaylistDialogOnlineKt$AddToPlaylistDialogOnline$3$1$4$1$1$1$jobs$1$1(semaphoreImpl, (Song) next, atomicInteger, function14, function15, i, musicDatabase2, strArr4, i5, null), 3));
                                                        function12 = function14;
                                                        function13 = function15;
                                                        size = i;
                                                        musicDatabase = musicDatabase2;
                                                        strArr2 = strArr4;
                                                        i5 = i7;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        i2 = i;
                                                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                                                        handlerContext = MainDispatcherLoader.dispatcher;
                                                        anonymousClass1 = new DiscordRpcManager.AnonymousClass1((byte) 3, null, function1);
                                                        this.L$2 = null;
                                                        this.L$3 = th;
                                                        this.L$5 = null;
                                                        this.I$0 = i2;
                                                        this.label = (byte) 4;
                                                        if (AwaitKt.withContext(handlerContext, anonymousClass1, this) == coroutineSingletons) {
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                i = size;
                                            }
                                        }
                                    }
                                    if (b == 1) {
                                        int i8 = this.I$0;
                                        it = this.L$5;
                                        strArr = this.L$2;
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            i3 = i8;
                                            while (true) {
                                                try {
                                                    if (!it.hasNext()) {
                                                        break;
                                                    }
                                                    Job job = (Job) it.next();
                                                    this.L$2 = strArr;
                                                    this.L$3 = null;
                                                    this.L$5 = it;
                                                    this.I$0 = i3;
                                                    this.label = (byte) 1;
                                                    if (job.join(this) == coroutineSingletons) {
                                                        break;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    i2 = i3;
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            i2 = i8;
                                        }
                                    }
                                    if (b != 2) {
                                        if (b == 3) {
                                            ResultKt.throwOnFailure(obj);
                                            return unit;
                                        }
                                        if (b != 4) {
                                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        Throwable th5 = this.L$3;
                                        ResultKt.throwOnFailure(obj);
                                        throw th5;
                                    }
                                    i2 = this.I$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                                        handlerContext2 = MainDispatcherLoader.dispatcher;
                                        anonymousClass12 = new DiscordRpcManager.AnonymousClass1((byte) 3, null, function1);
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.I$0 = i2;
                                        this.label = (byte) 3;
                                    } catch (Throwable th6) {
                                        th = th6;
                                    }
                                    return AwaitKt.withContext(handlerContext2, anonymousClass12, this) == coroutineSingletons ? coroutineSingletons : unit;
                                    DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                                    handlerContext = MainDispatcherLoader.dispatcher;
                                    anonymousClass1 = new DiscordRpcManager.AnonymousClass1((byte) 3, null, function1);
                                    this.L$2 = null;
                                    this.L$3 = th;
                                    this.L$5 = null;
                                    this.I$0 = i2;
                                    this.label = (byte) 4;
                                    if (AwaitKt.withContext(handlerContext, anonymousClass1, this) == coroutineSingletons) {
                                        throw th;
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                MutableState mutableState4 = mutableState3;
                                Playlist playlist3 = playlist2;
                                mutableState4.setValue(playlist3);
                                DefaultScheduler defaultScheduler = Dispatchers.Default;
                                DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                                Function1 function14 = function13;
                                Function0 function02 = function0;
                                SnapshotStateList snapshotStateList2 = snapshotStateList;
                                Function1 function15 = function1;
                                MusicDatabase musicDatabase2 = musicDatabase;
                                AddToPlaylistPosition addToPlaylistPosition2 = addToPlaylistPosition;
                                CoroutineScope coroutineScope2 = coroutineScope;
                                AwaitKt.launch$default(coroutineScope2, defaultIoScheduler, null, new AnonymousClass1(function02, snapshotStateList2, function15, musicDatabase2, playlist3, addToPlaylistPosition2, coroutineScope2, function12, function14, null), 2);
                                return Unit.INSTANCE;
                            }
                        };
                        playlist = playlist2;
                        gapComposer.updateRememberedValue(objRememberedValue);
                    } else {
                        playlist = playlist2;
                    }
                    MenuKt.PlaylistListItem(playlist, ImageKt.m46clickableoSLSa3U$default(modifierM39backgroundbw27NRU, false, null, (Function0) objRememberedValue, 15), false, null, null, gapComposer, 0, 28);
                    gapComposer.end(false);
                    break;
                }
            default:
                final MutableState mutableState4 = (MutableState) obj6;
                final PlayerConnection playerConnection = (PlayerConnection) obj10;
                LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                Composer composer2 = (Composer) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                State state = (State) obj13;
                List list = (List) obj14;
                if ((iIntValue4 & 6) == 0) {
                    obj5 = obj12;
                    i2 = iIntValue4 | (((GapComposer) composer2).changed(lazyItemScopeImpl2) ? 4 : 2);
                } else {
                    obj5 = obj12;
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((GapComposer) composer2).changed(iIntValue3) ? 32 : 16;
                }
                int i3 = i2;
                GapComposer gapComposer2 = (GapComposer) composer2;
                if (!gapComposer2.shouldExecute(i3 & 1, (i2 & 147) != 146)) {
                    gapComposer2.skipToGroupEnd();
                    break;
                } else {
                    Song song3 = (Song) ((List) obj9).get(iIntValue3);
                    gapComposer2.startReplaceGroup(-1778824098);
                    boolean zChangedInstance = gapComposer2.changedInstance(list) | gapComposer2.changed(song3);
                    Object objRememberedValue2 = gapComposer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = new AlbumScreenKt$AlbumScreen$3$1$4$onCheckedChange$1$1(list, song3, (byte) 2);
                        gapComposer2.updateRememberedValue(objRememberedValue2);
                    }
                    final Function1 function14 = (Function1) objRememberedValue2;
                    String str = song3.song.id;
                    MediaMetadata mediaMetadata = (MediaMetadata) state.getValue();
                    boolean zAreEqual = Intrinsics.areEqual(str, mediaMetadata != null ? mediaMetadata.id : null);
                    boolean zBooleanValue = ((Boolean) ((State) obj8).getValue()).booleanValue();
                    Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(Modifier.Companion.$$INSTANCE, 1.0f);
                    boolean zChangedInstance2 = gapComposer2.changedInstance((HapticFeedback) obj5) | gapComposer2.changed(mutableState) | gapComposer2.changed(function14) | gapComposer2.changed(this.$showProgressDialog$delegate) | gapComposer2.changed(song3) | gapComposer2.changedInstance((List) obj11);
                    if ((((i3 & 112) ^ 48) <= 32 || !gapComposer2.changed(iIntValue3)) && (i3 & 48) != 32) {
                        z = false;
                    }
                    boolean zChangedInstance3 = zChangedInstance2 | z | gapComposer2.changedInstance(list);
                    Object objRememberedValue3 = gapComposer2.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue3 == neverEqualPolicy) {
                        objRememberedValue3 = new TopPlaylistScreenKt$TopPlaylistScreen$8$1$1$4$1$1((HapticFeedback) obj5, function14, song3, iIntValue3, (List) obj11, (List) obj14, this.$showColorPickerDialog$delegate, this.$showProgressDialog$delegate, (byte) 2);
                        song = song3;
                        gapComposer2.updateRememberedValue(objRememberedValue3);
                    } else {
                        song = song3;
                    }
                    Function0 function02 = (Function0) objRememberedValue3;
                    boolean zChangedInstance4 = gapComposer2.changedInstance(list) | gapComposer2.changed(mutableState) | gapComposer2.changed(function14) | gapComposer2.changed(song) | gapComposer2.changed(state) | gapComposer2.changedInstance(playerConnection) | gapComposer2.changed(mutableState4);
                    Object objRememberedValue4 = gapComposer2.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue4 == neverEqualPolicy) {
                        final List list2 = (List) obj14;
                        final MutableState mutableState5 = this.$showColorPickerDialog$delegate;
                        final State state2 = (State) obj13;
                        song2 = song;
                        objRememberedValue4 = new Function0() { // from class: com.metrolist.music.ui.screens.playlist.CachePlaylistScreenKt$CachePlaylistScreen$4$1$1$4$2$1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                SongEntity songEntity = song2.song;
                                if (TopPlaylistScreenKt.CachePlaylistScreen$lambda$7(mutableState5)) {
                                    function14.invoke(Boolean.valueOf(!list2.contains(songEntity.id)));
                                } else {
                                    String str2 = songEntity.id;
                                    MediaMetadata mediaMetadata2 = (MediaMetadata) state2.getValue();
                                    boolean zAreEqual2 = Intrinsics.areEqual(str2, mediaMetadata2 != null ? mediaMetadata2.id : null);
                                    PlayerConnection playerConnection2 = playerConnection;
                                    if (zAreEqual2) {
                                        playerConnection2.togglePlayPause();
                                    } else {
                                        MutableState mutableState6 = mutableState4;
                                        List list3 = (List) mutableState6.getValue();
                                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                                        Iterator it = list3.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(UuidKt.toMediaItem((Song) it.next()));
                                        }
                                        Iterator it2 = ((List) mutableState6.getValue()).iterator();
                                        int i4 = 0;
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                i4 = -1;
                                                break;
                                            }
                                            if (Intrinsics.areEqual(((Song) it2.next()).song.id, songEntity.id)) {
                                                break;
                                            }
                                            i4++;
                                        }
                                        playerConnection2.playQueue(new ListQueue("Cache Songs", arrayList, i4, 0L, 8, null));
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        gapComposer2.updateRememberedValue(objRememberedValue4);
                    } else {
                        song2 = song;
                    }
                    MenuKt.SongListItem(song2, ImageKt.m48combinedClickablehoGz1lA$default(modifierFillMaxWidth, false, function02, (Function0) objRememberedValue4, 239), null, false, true, false, null, null, zAreEqual, zBooleanValue, false, Expect_jvmKt.rememberComposableLambda(1095740304, new AlbumScreenKt$AlbumScreen$3$1$4$3((List) obj14, song2, function14, (MenuState) obj7, this.$showColorPickerDialog$delegate, (byte) 2), gapComposer2), null, gapComposer2, 24576, 384, 10732);
                    gapComposer2.end(false);
                    break;
                }
                break;
        }
        return unit;
    }

    public ExperimentalLyricsKt$ExperimentalLyrics$19$1(List list, Function1 function1, CoroutineScope coroutineScope, Function0 function0, SnapshotStateList snapshotStateList, Function1 function12, MusicDatabase musicDatabase, Function1 function13, AddToPlaylistPosition addToPlaylistPosition, MutableState mutableState, MutableState mutableState2) {
        this.$mediaMetadata$delegate = list;
        this.$context = function1;
        this.$scope = coroutineScope;
        this.$title = function0;
        this.$arts = snapshotStateList;
        this.$txt = function12;
        this.$configuration = musicDatabase;
        this.$density = function13;
        this.$lyricsTextPosition$delegate = addToPlaylistPosition;
        this.$showColorPickerDialog$delegate = mutableState;
        this.$showProgressDialog$delegate = mutableState2;
    }

    public ExperimentalLyricsKt$ExperimentalLyrics$19$1(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, Context context, String str, String str2, String str3, Configuration configuration, Density density, MutableState mutableState3, ExperimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$2 experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$2) {
        this.$scope = coroutineScope;
        this.$showColorPickerDialog$delegate = mutableState;
        this.$showProgressDialog$delegate = mutableState2;
        this.$context = context;
        this.$title = str;
        this.$arts = str2;
        this.$txt = str3;
        this.$configuration = configuration;
        this.$density = density;
        this.$mediaMetadata$delegate = mutableState3;
        this.$lyricsTextPosition$delegate = experimentalLyricsKt$ExperimentalLyrics$$inlined$rememberEnumPreference$2;
    }
}
