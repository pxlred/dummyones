package com.metrolist.music.utils;

import androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.text.TextRange;
import coil3.RealImageLoader$execute$result$1;
import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.SongItem;
import com.metrolist.innertube.pages.AlbumPage;
import com.metrolist.innertube.pages.LibraryPage;
import com.metrolist.innertube.pages.PlaylistPage;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.PlaylistSongMap;
import com.metrolist.music.models.MediaMetadata;
import com.metrolist.music.ui.player.QueueKt$Queue$5$1$1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.HexFormatKt;
import kotlin.text.MatcherMatchResult;
import kotlin.text.RegexKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SyncUtils$executeSyncPlaylist$2 extends SuspendLambda implements Function2 {
    public Object $browseId;
    public Object $playlistId;
    public final /* synthetic */ byte $r8$classId;
    public Object L$0;
    public SyncUtils L$1;
    public Object L$2;
    public Object L$4;
    public Object L$6;
    public List L$7;
    public Object L$8;
    public Object L$9;
    public byte label;
    public final /* synthetic */ SyncUtils this$0;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.utils.SyncUtils$executeSyncPlaylist$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function1 {
        public final /* synthetic */ Object $browseId;
        public final /* synthetic */ byte $r8$classId;
        public byte label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, Continuation continuation, byte b) {
            super(1, continuation);
            this.$r8$classId = b;
            this.$browseId = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj = this.$browseId;
            switch (b) {
                case 0:
                    return new AnonymousClass1((String) obj, continuation, (byte) 0);
                default:
                    return new AnonymousClass1((TextFieldSelectionManager) obj, continuation, (byte) 1);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            Continuation continuation = (Continuation) obj;
            switch (b) {
            }
            return ((AnonymousClass1) create(continuation)).invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM1025playlistgIAlus;
            Object objCompletedLibrary;
            Object objWithContext;
            byte b = this.$r8$classId;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            Object obj2 = this.$browseId;
            switch (b) {
                case 0:
                    byte b2 = this.label;
                    if (b2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = (byte) 1;
                        objM1025playlistgIAlus = YouTube.INSTANCE.m1025playlistgIAlus((String) obj2, this);
                        if (objM1025playlistgIAlus == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (b2 != 1) {
                            if (b2 != 2) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                            objCompletedLibrary = ((Result) obj).value;
                            return new Result(objCompletedLibrary);
                        }
                        ResultKt.throwOnFailure(obj);
                        objM1025playlistgIAlus = ((Result) obj).value;
                    }
                    this.label = (byte) 2;
                    objCompletedLibrary = StringsKt__IndentKt.completedLibrary(objM1025playlistgIAlus, this);
                    if (objCompletedLibrary == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return new Result(objCompletedLibrary);
                default:
                    TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) obj2;
                    byte b3 = this.label;
                    Unit unit = Unit.INSTANCE;
                    if (b3 == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = (byte) 1;
                        if (textFieldSelectionManager.updateClipboardEntry$foundation(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 != 2) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                            textFieldSelectionManager.textToolbarShownViaProvider = true;
                            return unit;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Pair contextTextAndSelection = textFieldSelectionManager.getContextTextAndSelection();
                    if (contextTextAndSelection != null) {
                        String str = (String) contextTextAndSelection.first;
                        long j = ((TextRange) contextTextAndSelection.second).packedValue;
                        PlatformSelectionBehaviors platformSelectionBehaviors = textFieldSelectionManager.platformSelectionBehaviors;
                        if (platformSelectionBehaviors != null) {
                            this.label = (byte) 2;
                            PlatformSelectionBehaviorsImpl platformSelectionBehaviorsImpl = (PlatformSelectionBehaviorsImpl) platformSelectionBehaviors;
                            if (str.length() == 0 || TextRange.m741getCollapsedimpl(j)) {
                                objWithContext = unit;
                            } else {
                                objWithContext = AwaitKt.withContext(platformSelectionBehaviorsImpl.coroutineContext, new PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2(platformSelectionBehaviorsImpl, new ScrollableKt$semanticsScrollBy$2(j, platformSelectionBehaviorsImpl, str, (Continuation) null), null), this);
                            }
                            if (objWithContext != coroutineSingletons) {
                                objWithContext = unit;
                            }
                            if (objWithContext == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    }
                    textFieldSelectionManager.textToolbarShownViaProvider = true;
                    return unit;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncUtils$executeSyncPlaylist$2(String str, String str2, SyncUtils syncUtils, Continuation continuation) {
        super(2, continuation);
        this.$r8$classId = (byte) 0;
        this.$browseId = str;
        this.$playlistId = str2;
        this.this$0 = syncUtils;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:60:0x0224
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x019c A[Catch: Exception -> 0x0234, TRY_LEAVE, TryCatch #2 {Exception -> 0x0234, blocks: (B:48:0x0196, B:50:0x019c, B:63:0x0238, B:64:0x0241, B:66:0x0247, B:68:0x0256, B:69:0x025a, B:60:0x0224, B:10:0x005e, B:51:0x01a2, B:54:0x01c7, B:57:0x0200, B:13:0x0083, B:16:0x00a2), top: B:94:0x000e, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0200 A[Catch: Exception -> 0x0224, PHI: r0 r1 r2 r3 r4 r10 r11 r12
      0x0200: PHI (r0v3 java.util.Set) = (r0v44 ??), (r0v45 ??) binds: [B:55:0x01fc, B:13:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r1v4 com.metrolist.innertube.models.SongItem) = (r1v6 com.metrolist.innertube.models.SongItem), (r1v50 com.metrolist.innertube.models.SongItem) binds: [B:55:0x01fc, B:13:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r2v5 ??) = (r2v41 ??), (r2v42 ??) binds: [B:55:0x01fc, B:13:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r3v1 java.util.List) = (r3v2 java.util.List), (r3v26 java.util.List) binds: [B:55:0x01fc, B:13:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r4v4 java.util.List) = (r4v5 java.util.List), (r4v21 java.util.List) binds: [B:55:0x01fc, B:13:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r10v2 java.lang.Object) = (r10v3 java.lang.Object), (r10v23 java.lang.Object) binds: [B:55:0x01fc, B:13:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r11v1 com.metrolist.music.utils.SyncUtils) = (r11v2 com.metrolist.music.utils.SyncUtils), (r11v26 com.metrolist.music.utils.SyncUtils) binds: [B:55:0x01fc, B:13:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r12v1 java.lang.Object) = (r12v2 java.lang.Object), (r12v12 java.lang.Object) binds: [B:55:0x01fc, B:13:0x0083] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {Exception -> 0x0224, blocks: (B:10:0x005e, B:51:0x01a2, B:54:0x01c7, B:57:0x0200, B:13:0x0083, B:16:0x00a2), top: B:94:0x000e, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0238 A[Catch: Exception -> 0x0234, TryCatch #2 {Exception -> 0x0234, blocks: (B:48:0x0196, B:50:0x019c, B:63:0x0238, B:64:0x0241, B:66:0x0247, B:68:0x0256, B:69:0x025a, B:60:0x0224, B:10:0x005e, B:51:0x01a2, B:54:0x01c7, B:57:0x0200, B:13:0x0083, B:16:0x00a2), top: B:94:0x000e, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0277 A[Catch: Exception -> 0x02c0, TRY_LEAVE, TryCatch #0 {Exception -> 0x02c0, blocks: (B:71:0x0271, B:73:0x0277, B:81:0x02c3, B:79:0x02b2, B:7:0x0039, B:77:0x02a4, B:74:0x027d), top: B:94:0x000e, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02c3 A[Catch: Exception -> 0x02c0, TRY_LEAVE, TryCatch #0 {Exception -> 0x02c0, blocks: (B:71:0x0271, B:73:0x0277, B:81:0x02c3, B:79:0x02b2, B:7:0x0039, B:77:0x02a4, B:74:0x027d), top: B:94:0x000e, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02fa  */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte, com.metrolist.innertube.models.SongItem] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.metrolist.music.utils.SyncUtils] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v27, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0220 -> B:61:0x0231). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x02a1 -> B:77:0x02a4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final java.lang.Object invokeSuspend$com$metrolist$music$utils$SyncUtils$executeSyncEpisodesForLater$2(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.metrolist.music.utils.SyncUtils$executeSyncPlaylist$2.invokeSuspend$com$metrolist$music$utils$SyncUtils$executeSyncEpisodesForLater$2(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        SyncUtils syncUtils = this.this$0;
        switch (b) {
            case 0:
                return new SyncUtils$executeSyncPlaylist$2((String) this.$browseId, (String) this.$playlistId, syncUtils, continuation);
            case 1:
                return new SyncUtils$executeSyncPlaylist$2(syncUtils, continuation, (byte) 1);
            default:
                return new SyncUtils$executeSyncPlaylist$2(syncUtils, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
        }
        return ((SyncUtils$executeSyncPlaylist$2) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:99|(2:101|314)|102|(4:104|(2:106|315)|107|(1:109))|113|114|274|115|(1:320)|91|(8:120|121|124|(1:126)|128|(1:130)|35|312)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02ed A[Catch: Exception -> 0x004b, TryCatch #3 {Exception -> 0x004b, blocks: (B:8:0x0044, B:94:0x029f, B:97:0x02c4, B:99:0x02c8, B:102:0x02e9, B:104:0x02ed, B:107:0x031a, B:109:0x031e, B:113:0x033f, B:110:0x032d, B:112:0x0331, B:12:0x006d, B:15:0x0092, B:18:0x00b5), top: B:266:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x031e A[Catch: Exception -> 0x004b, TryCatch #3 {Exception -> 0x004b, blocks: (B:8:0x0044, B:94:0x029f, B:97:0x02c4, B:99:0x02c8, B:102:0x02e9, B:104:0x02ed, B:107:0x031a, B:109:0x031e, B:113:0x033f, B:110:0x032d, B:112:0x0331, B:12:0x006d, B:15:0x0092, B:18:0x00b5), top: B:266:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x032d A[Catch: Exception -> 0x004b, TryCatch #3 {Exception -> 0x004b, blocks: (B:8:0x0044, B:94:0x029f, B:97:0x02c4, B:99:0x02c8, B:102:0x02e9, B:104:0x02ed, B:107:0x031a, B:109:0x031e, B:113:0x033f, B:110:0x032d, B:112:0x0331, B:12:0x006d, B:15:0x0092, B:18:0x00b5), top: B:266:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0371 A[Catch: Exception -> 0x036f, TRY_LEAVE, TryCatch #1 {Exception -> 0x036f, blocks: (B:91:0x0293, B:93:0x0299, B:118:0x0360, B:120:0x0371), top: B:262:0x0360 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0565 A[Catch: Exception -> 0x058f, TryCatch #0 {Exception -> 0x058f, blocks: (B:197:0x0559, B:199:0x0565, B:200:0x056e, B:202:0x0574, B:204:0x0583, B:206:0x058b, B:208:0x0592, B:209:0x059f, B:211:0x05a5, B:212:0x05b1, B:214:0x05bb, B:218:0x05c5, B:227:0x060f, B:228:0x062d, B:230:0x0633, B:232:0x0642, B:236:0x064d, B:237:0x0651, B:238:0x065e, B:240:0x0664, B:241:0x0670), top: B:261:0x0559 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:320:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e6 A[Catch: Exception -> 0x01f2, LOOP:0: B:63:0x01e0->B:65:0x01e6, LOOP_END, TryCatch #7 {Exception -> 0x01f2, blocks: (B:62:0x01d1, B:63:0x01e0, B:65:0x01e6, B:67:0x01f5, B:68:0x0208, B:70:0x020e, B:72:0x021d, B:73:0x0221), top: B:272:0x01d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020e A[Catch: Exception -> 0x01f2, TryCatch #7 {Exception -> 0x01f2, blocks: (B:62:0x01d1, B:63:0x01e0, B:65:0x01e6, B:67:0x01f5, B:68:0x0208, B:70:0x020e, B:72:0x021d, B:73:0x0221), top: B:272:0x01d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0230 A[Catch: Exception -> 0x027d, TRY_LEAVE, TryCatch #10 {Exception -> 0x027d, blocks: (B:75:0x022a, B:77:0x0230, B:84:0x026f, B:86:0x0281), top: B:278:0x022a }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0281 A[Catch: Exception -> 0x027d, TRY_LEAVE, TryCatch #10 {Exception -> 0x027d, blocks: (B:75:0x022a, B:77:0x0230, B:84:0x026f, B:86:0x0281), top: B:278:0x022a }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0299 A[Catch: Exception -> 0x036f, TRY_LEAVE, TryCatch #1 {Exception -> 0x036f, blocks: (B:91:0x0293, B:93:0x0299, B:118:0x0360, B:120:0x0371), top: B:262:0x0360 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02c8 A[Catch: Exception -> 0x004b, TryCatch #3 {Exception -> 0x004b, blocks: (B:8:0x0044, B:94:0x029f, B:97:0x02c4, B:99:0x02c8, B:102:0x02e9, B:104:0x02ed, B:107:0x031a, B:109:0x031e, B:113:0x033f, B:110:0x032d, B:112:0x0331, B:12:0x006d, B:15:0x0092, B:18:0x00b5), top: B:266:0x001d }] */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v108 */
    /* JADX WARN: Type inference failed for: r0v109 */
    /* JADX WARN: Type inference failed for: r0v110 */
    /* JADX WARN: Type inference failed for: r0v111 */
    /* JADX WARN: Type inference failed for: r0v112 */
    /* JADX WARN: Type inference failed for: r0v53, types: [com.metrolist.music.utils.SyncUtils] */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v61, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v65, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v110 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v41, types: [com.metrolist.innertube.models.AlbumItem] */
    /* JADX WARN: Type inference failed for: r1v44, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v54, types: [com.metrolist.innertube.models.AlbumItem, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v94 */
    /* JADX WARN: Type inference failed for: r1v95 */
    /* JADX WARN: Type inference failed for: r1v96 */
    /* JADX WARN: Type inference failed for: r1v97 */
    /* JADX WARN: Type inference failed for: r1v98 */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v34, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Type inference failed for: r3v70 */
    /* JADX WARN: Type inference failed for: r3v71 */
    /* JADX WARN: Type inference failed for: r3v75 */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference failed for: r3v77 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x035d -> B:91:0x0293). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:118:0x0360 -> B:91:0x0293). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0267 -> B:82:0x0268). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        SyncUtils syncUtils;
        ArrayList arrayList;
        Object objPlaylistSongIdsWithoutArtists;
        SyncUtils syncUtils2;
        ArrayList arrayList2;
        List list;
        List list2;
        Object obj6;
        ArrayList arrayList3;
        String str;
        String str2;
        Set set;
        Object obj7;
        List videoIdBackfills;
        List list3;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        int i2;
        Object objM1522withRetryBWLJW6A;
        Object obj13;
        Object obj14;
        SyncUtils syncUtils3;
        Object objAlbumEntity;
        Object obj15;
        Object obj16;
        Iterator it;
        AlbumItem albumItem;
        List list4;
        AlbumEntity albumEntity;
        Object objM996album0E7RQCE;
        Object obj17;
        Object obj18;
        Iterator it2;
        AlbumItem albumItem2;
        List list5;
        Object objAlbumEntity2;
        Object obj19;
        Object obj20;
        Iterator it3;
        AlbumItem albumItem3;
        List list6;
        AlbumEntity albumEntity2;
        Object objIsLoggedIn;
        String str3;
        List listReversed;
        Set set2;
        Object objLikedAlbumEntitiesByNameAsc;
        Object obj21;
        Set set3;
        SyncUtils syncUtils4;
        Iterator it4;
        Object obj22;
        Set set4;
        List list7;
        Object obj23;
        Iterator it5;
        SyncUtils syncUtils5;
        SyncUtils syncUtils6;
        SyncUtils syncUtils7;
        byte b = this.$r8$classId;
        ?? r6 = 4;
        Result result = "call to 'resume' before 'invoke' with coroutine";
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = 1;
        byte b2 = 3;
        Continuation continuation = null;
        switch (b) {
            case 0:
                String str4 = (String) this.$playlistId;
                Object obj24 = (String) this.$browseId;
                byte b3 = this.label;
                SyncUtils syncUtils8 = this.this$0;
                Continuation continuation2 = null;
                if (b3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Timber.Forest.getClass();
                    ConnectionPool.d(new Object[0]);
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(obj24, continuation2, (byte) 0);
                    this.label = (byte) 1;
                    int i4 = SyncUtils.$r8$clinit;
                    syncUtils = syncUtils8;
                    Serializable serializableM1522withRetryBWLJW6A = syncUtils.m1522withRetryBWLJW6A(3, 1000L, anonymousClass1, this);
                    result = serializableM1522withRetryBWLJW6A;
                    if (serializableM1522withRetryBWLJW6A == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                if (b3 != 4) {
                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj24 = this.L$2;
                                Object obj25 = this.L$0;
                                ResultKt.throwOnFailure(obj);
                                obj7 = obj25;
                                Timber.Forest.getClass();
                                ConnectionPool.d(new Object[0]);
                                i = 0;
                                obj5 = obj7;
                                obj3 = obj24;
                                obj4 = obj5;
                                obj2 = obj4;
                                if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                                    Timber.Forest.getClass();
                                    ConnectionPool.e$1(new Object[i]);
                                    obj2 = obj4;
                                }
                                if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                                    Timber.Forest.getClass();
                                    ConnectionPool.e$1(new Object[i]);
                                }
                                return new Result(obj2);
                            }
                            list3 = (List) this.L$9;
                            obj8 = this.L$2;
                            obj9 = this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                videoIdBackfills = list3;
                                obj10 = obj8;
                                obj11 = obj9;
                                ConnectionPool connectionPool = Timber.Forest;
                                videoIdBackfills.size();
                                connectionPool.getClass();
                                ConnectionPool.d(new Object[0]);
                                obj3 = obj10;
                                obj12 = obj11;
                                i = 0;
                                obj4 = obj12;
                            } catch (Exception unused) {
                                obj24 = obj8;
                                result = obj9;
                                i = 0;
                                Timber.Forest.getClass();
                                ConnectionPool.e$1(new Object[0]);
                                obj5 = result;
                                obj3 = obj24;
                                obj4 = obj5;
                                obj2 = obj4;
                                if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                                }
                                if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                                }
                                return new Result(obj2);
                            }
                            obj2 = obj4;
                            if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                            }
                            if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                            }
                            return new Result(obj2);
                        }
                        list2 = (List) this.L$9;
                        arrayList3 = (ArrayList) this.L$8;
                        List list8 = this.L$7;
                        ArrayList arrayList4 = (ArrayList) this.L$6;
                        Object obj26 = this.L$4;
                        str4 = (String) this.L$2;
                        syncUtils2 = this.L$1;
                        obj6 = this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            arrayList2 = arrayList4;
                            obj3 = obj26;
                            list = list8;
                            objPlaylistSongIdsWithoutArtists = obj;
                            str2 = str4;
                            try {
                                set = CollectionsKt.toSet((Iterable) objPlaylistSongIdsWithoutArtists);
                            } catch (Exception unused2) {
                                obj24 = obj3;
                                result = obj6;
                                i = 0;
                                Timber.Forest.getClass();
                                ConnectionPool.e$1(new Object[0]);
                                obj5 = result;
                                obj3 = obj24;
                                obj4 = obj5;
                                obj2 = obj4;
                                if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                                }
                                if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                                }
                                return new Result(obj2);
                            }
                        } catch (Exception unused3) {
                            obj24 = obj26;
                            result = obj6;
                            i = 0;
                            Timber.Forest.getClass();
                            ConnectionPool.e$1(new Object[0]);
                            obj5 = result;
                            obj3 = obj24;
                            obj4 = obj5;
                            obj2 = obj4;
                            if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                            }
                            if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                            }
                            return new Result(obj2);
                        }
                        if (Intrinsics.areEqual(arrayList2, arrayList3)) {
                            SyncUtils syncUtils9 = syncUtils2;
                            ConnectionPool connectionPool2 = Timber.Forest;
                            arrayList2.size();
                            arrayList3.size();
                            connectionPool2.getClass();
                            ConnectionPool.d(new Object[0]);
                            Set set5 = CollectionsKt.toSet(arrayList3);
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj27 : list2) {
                                MediaMetadata mediaMetadata = (MediaMetadata) obj27;
                                if (!set5.contains(mediaMetadata.id) || set.contains(mediaMetadata.id)) {
                                    arrayList5.add(obj27);
                                }
                            }
                            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                            Iterator it6 = list2.iterator();
                            while (it6.hasNext()) {
                                arrayList6.add(((MediaMetadata) it6.next()).setVideoId);
                            }
                            ArrayList arrayListPreservedLocalSongs = UtilsKt.preservedLocalSongs(list, arrayList2, arrayList6);
                            MusicDatabase musicDatabase = syncUtils9.database;
                            RealImageLoader$execute$result$1 realImageLoader$execute$result$1 = new RealImageLoader$execute$result$1((Object) syncUtils9, (Object) str2, (Object) arrayList5, (Object) list2, (Object) arrayListPreservedLocalSongs, (Continuation) null, (byte) 18);
                            this.L$0 = obj6;
                            this.L$1 = null;
                            this.L$2 = obj3;
                            this.L$4 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.L$8 = null;
                            this.L$9 = null;
                            this.label = (byte) 4;
                            if (musicDatabase.withTransaction(realImageLoader$execute$result$1, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            obj24 = obj3;
                            obj7 = obj6;
                            Timber.Forest.getClass();
                            ConnectionPool.d(new Object[0]);
                            i = 0;
                            obj5 = obj7;
                            obj3 = obj24;
                            obj4 = obj5;
                            obj2 = obj4;
                            if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                            }
                            if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                            }
                            return new Result(obj2);
                        }
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj28 : list2) {
                            MediaMetadata mediaMetadata2 = (MediaMetadata) obj28;
                            if (set.contains(mediaMetadata2.id) && !mediaMetadata2.artists.isEmpty()) {
                                arrayList7.add(obj28);
                            }
                        }
                        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator it7 = list2.iterator();
                        while (it7.hasNext()) {
                            arrayList8.add(((MediaMetadata) it7.next()).setVideoId);
                        }
                        videoIdBackfills = UtilsKt.setVideoIdBackfills(list, arrayList8);
                        if (arrayList7.isEmpty() && videoIdBackfills.isEmpty()) {
                            obj10 = obj3;
                            obj11 = obj6;
                            ConnectionPool connectionPool3 = Timber.Forest;
                            videoIdBackfills.size();
                            connectionPool3.getClass();
                            ConnectionPool.d(new Object[0]);
                            obj3 = obj10;
                            obj12 = obj11;
                            i = 0;
                            obj4 = obj12;
                            obj2 = obj4;
                            if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                            }
                            if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                            }
                            return new Result(obj2);
                        }
                        MusicDatabase musicDatabase2 = syncUtils2.database;
                        QueueKt$Queue$5$1$1 queueKt$Queue$5$1$1 = new QueueKt$Queue$5$1$1((Object) arrayList7, (Object) videoIdBackfills, (Object) syncUtils2, (Continuation) null, (byte) 11);
                        this.L$0 = obj6;
                        this.L$1 = null;
                        this.L$2 = obj3;
                        this.L$4 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.L$9 = videoIdBackfills;
                        this.label = (byte) 3;
                        if (musicDatabase2.withTransaction(queueKt$Queue$5$1$1, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        list3 = videoIdBackfills;
                        obj8 = obj3;
                        obj9 = obj6;
                        videoIdBackfills = list3;
                        obj10 = obj8;
                        obj11 = obj9;
                        ConnectionPool connectionPool32 = Timber.Forest;
                        videoIdBackfills.size();
                        connectionPool32.getClass();
                        ConnectionPool.d(new Object[0]);
                        obj3 = obj10;
                        obj12 = obj11;
                        i = 0;
                        obj4 = obj12;
                        obj2 = obj4;
                        if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                        }
                        if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                        }
                        return new Result(obj2);
                    }
                    ResultKt.throwOnFailure(obj);
                    result = ((Result) obj).value;
                    syncUtils = syncUtils8;
                }
                MusicDatabase musicDatabase3 = syncUtils.database;
                if (result instanceof Result.Failure) {
                    i = 0;
                    obj2 = result;
                    if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                    }
                    return new Result(obj2);
                }
                obj3 = result.value;
                obj12 = result;
                if (!(obj3 instanceof Result.Failure)) {
                    PlaylistPage playlistPage = (PlaylistPage) obj3;
                    try {
                        List list9 = playlistPage.songs;
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list9, 10));
                        Iterator it8 = list9.iterator();
                        while (it8.hasNext()) {
                            arrayList.add(HexFormatKt.toMediaMetadata((SongItem) it8.next()));
                        }
                        ConnectionPool connectionPool4 = Timber.Forest;
                        arrayList.size();
                        connectionPool4.getClass();
                        ConnectionPool.d(new Object[0]);
                    } catch (Exception unused4) {
                        obj24 = obj3;
                        i = 0;
                        Timber.Forest.getClass();
                        ConnectionPool.e$1(new Object[0]);
                        obj5 = result;
                        obj3 = obj24;
                        obj4 = obj5;
                        obj2 = obj4;
                        if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                        }
                        if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                        }
                        return new Result(obj2);
                    }
                    if (arrayList.isEmpty()) {
                        if (playlistPage.songs.isEmpty() && (str = playlistPage.playlist.songCountText) != null) {
                            Pattern patternCompile = Pattern.compile("\\d+");
                            patternCompile.getClass();
                            Matcher matcher = patternCompile.matcher(str);
                            matcher.getClass();
                            MatcherMatchResult matcherMatchResultFindNext = RegexKt.findNext(matcher, 0, str);
                            Integer intOrNull = matcherMatchResultFindNext != null ? StringsKt__StringsJVMKt.toIntOrNull(10, matcherMatchResultFindNext.getValue()) : null;
                            boolean z = intOrNull != null && intOrNull.intValue() == 0;
                            if (!z) {
                                ConnectionPool.w(new Object[0]);
                                obj12 = result;
                            }
                        }
                        if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                        }
                        return new Result(obj2);
                    }
                    ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj29 = arrayList.get(i5);
                        i5++;
                        arrayList9.add(((MediaMetadata) obj29).id);
                    }
                    List listPlaylistSongMaps = musicDatabase3.playlistSongMaps(str4);
                    ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listPlaylistSongMaps, 10));
                    Iterator it9 = listPlaylistSongMaps.iterator();
                    while (it9.hasNext()) {
                        arrayList10.add(((PlaylistSongMap) it9.next()).songId);
                    }
                    this.L$0 = result;
                    this.L$1 = syncUtils;
                    this.L$2 = str4;
                    this.L$4 = obj3;
                    this.L$6 = arrayList9;
                    this.L$7 = listPlaylistSongMaps;
                    this.L$8 = arrayList10;
                    this.L$9 = arrayList;
                    this.label = (byte) 2;
                    objPlaylistSongIdsWithoutArtists = musicDatabase3.$$delegate_0.playlistSongIdsWithoutArtists(str4, this);
                    if (objPlaylistSongIdsWithoutArtists == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    syncUtils2 = syncUtils;
                    arrayList2 = arrayList9;
                    list = listPlaylistSongMaps;
                    list2 = arrayList;
                    obj6 = result;
                    arrayList3 = arrayList10;
                    str2 = str4;
                    set = CollectionsKt.toSet((Iterable) objPlaylistSongIdsWithoutArtists);
                    if (Intrinsics.areEqual(arrayList2, arrayList3)) {
                    }
                }
                i = 0;
                obj4 = obj12;
                obj2 = obj4;
                if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                }
                if (Result.m1866exceptionOrNullimpl(obj2) != null) {
                }
                return new Result(obj2);
            case 1:
                return invokeSuspend$com$metrolist$music$utils$SyncUtils$executeSyncEpisodesForLater$2(obj);
            default:
                byte b4 = this.label;
                ?? it10 = "sync_snapshot_liked_albums";
                Unit unit = Unit.INSTANCE;
                ?? r3 = b4;
                ?? r0 = this.this$0;
                try {
                } catch (Exception unused5) {
                    try {
                        ConnectionPool connectionPool5 = Timber.Forest;
                        String str5 = result.id;
                        connectionPool5.getClass();
                        ConnectionPool.e$1(new Object[0]);
                        r0 = r0;
                        it10 = it10;
                        r3 = r3;
                        r6 = r6;
                        if (it10.hasNext()) {
                        }
                    } catch (Exception unused6) {
                        obj14 = r6;
                        i2 = 0;
                        Timber.Forest.getClass();
                        ConnectionPool.e$1(new Object[0]);
                        objM1522withRetryBWLJW6A = obj14;
                        obj13 = r3;
                        if (Result.m1866exceptionOrNullimpl(obj13) != null) {
                        }
                        if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                        }
                        return unit;
                    }
                }
                switch (r3) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.label = (byte) 1;
                        int i6 = SyncUtils.$r8$clinit;
                        objIsLoggedIn = r0.isLoggedIn(this);
                        if (objIsLoggedIn == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        if (((Boolean) objIsLoggedIn).booleanValue()) {
                            Timber.Forest.getClass();
                            ConnectionPool.w(new Object[0]);
                            return unit;
                        }
                        SyncUtils$executeSyncLikedSongs$2$1 syncUtils$executeSyncLikedSongs$2$1 = new SyncUtils$executeSyncLikedSongs$2$1(i3, continuation, b2);
                        this.label = (byte) 2;
                        int i7 = SyncUtils.$r8$clinit;
                        str3 = "sync_snapshot_liked_albums";
                        objM1522withRetryBWLJW6A = r0.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeSyncLikedSongs$2$1, this);
                        if (objM1522withRetryBWLJW6A == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        if (!(objM1522withRetryBWLJW6A instanceof Result.Failure)) {
                            i2 = 0;
                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                            }
                            return unit;
                        }
                        r3 = ((Result) objM1522withRetryBWLJW6A).value;
                        if (r3 instanceof Result.Failure) {
                            i2 = 0;
                            obj13 = r3;
                            if (Result.m1866exceptionOrNullimpl(obj13) != null) {
                            }
                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                            }
                            return unit;
                        }
                        try {
                            List list10 = ((LibraryPage) r3).items;
                            ArrayList arrayList11 = new ArrayList();
                            for (Object obj30 : list10) {
                                if (obj30 instanceof AlbumItem) {
                                    arrayList11.add(obj30);
                                }
                            }
                            listReversed = CollectionsKt.reversed(arrayList11);
                            ArrayList arrayList12 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listReversed, 10));
                            Iterator it11 = listReversed.iterator();
                            while (it11.hasNext()) {
                                arrayList12.add(((AlbumItem) it11.next()).id);
                            }
                            set2 = CollectionsKt.toSet(arrayList12);
                        } catch (Exception unused7) {
                            obj14 = objM1522withRetryBWLJW6A;
                            i2 = 0;
                            Timber.Forest.getClass();
                            ConnectionPool.e$1(new Object[0]);
                            objM1522withRetryBWLJW6A = obj14;
                            obj13 = r3;
                            if (Result.m1866exceptionOrNullimpl(obj13) != null) {
                            }
                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                            }
                            return unit;
                        }
                        if (set2.isEmpty()) {
                            obj14 = objM1522withRetryBWLJW6A;
                            syncUtils5 = r0;
                            r3 = r3;
                            syncUtils3 = syncUtils5;
                            r0 = listReversed;
                            r6 = obj14;
                            it10 = listReversed.iterator();
                            r3 = r3;
                            if (it10.hasNext()) {
                            }
                        } else {
                            MusicDatabase musicDatabase4 = r0.database;
                            this.L$0 = objM1522withRetryBWLJW6A;
                            this.L$1 = r0;
                            this.L$2 = r3;
                            this.L$6 = set2;
                            this.L$7 = listReversed;
                            this.label = (byte) 3;
                            objLikedAlbumEntitiesByNameAsc = musicDatabase4.$$delegate_0.likedAlbumEntitiesByNameAsc(this);
                            if (objLikedAlbumEntitiesByNameAsc == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            obj21 = objM1522withRetryBWLJW6A;
                            set3 = set2;
                            syncUtils4 = r0;
                            r3 = r3;
                            try {
                                List list11 = (List) objLikedAlbumEntitiesByNameAsc;
                                ArrayList arrayList13 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list11, 10));
                                it4 = list11.iterator();
                                while (it4.hasNext()) {
                                    arrayList13.add(((AlbumEntity) it4.next()).id);
                                }
                                int i8 = SyncUtils.$r8$clinit;
                                Set setIdsRemovedRemotely = UtilsKt.idsRemovedRemotely(arrayList13, syncUtils4.readSyncSnapshot(str3), set3);
                                ArrayList arrayList14 = new ArrayList();
                                for (Object obj31 : list11) {
                                    if (setIdsRemovedRemotely.contains(((AlbumEntity) obj31).id)) {
                                        arrayList14.add(obj31);
                                    }
                                }
                                obj22 = obj21;
                                set4 = set3;
                                list7 = listReversed;
                                obj23 = r3;
                                it5 = arrayList14.iterator();
                                syncUtils6 = syncUtils4;
                            } catch (Exception unused8) {
                                obj14 = obj21;
                                i2 = 0;
                                Timber.Forest.getClass();
                                ConnectionPool.e$1(new Object[0]);
                                objM1522withRetryBWLJW6A = obj14;
                                obj13 = r3;
                                if (Result.m1866exceptionOrNullimpl(obj13) != null) {
                                }
                                if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                                }
                                return unit;
                            }
                            try {
                            } catch (Exception unused9) {
                                r3 = obj23;
                                obj14 = obj22;
                                i2 = 0;
                                Timber.Forest.getClass();
                                ConnectionPool.e$1(new Object[0]);
                                objM1522withRetryBWLJW6A = obj14;
                                obj13 = r3;
                                if (Result.m1866exceptionOrNullimpl(obj13) != null) {
                                }
                                if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                                }
                                return unit;
                            }
                            if (!it5.hasNext()) {
                                AlbumEntity albumEntity3 = (AlbumEntity) it5.next();
                                try {
                                } catch (Exception unused10) {
                                    syncUtils7 = syncUtils6;
                                    ConnectionPool connectionPool6 = Timber.Forest;
                                    String str6 = albumEntity3.id;
                                    connectionPool6.getClass();
                                    ConnectionPool.e$1(new Object[0]);
                                }
                                MusicDatabase musicDatabase5 = syncUtils6.database;
                                AlbumEntity albumEntityLocalToggleLike = albumEntity3.localToggleLike();
                                musicDatabase5.getClass();
                                musicDatabase5.$$delegate_0.update(albumEntityLocalToggleLike);
                                this.L$0 = obj22;
                                this.L$1 = syncUtils6;
                                this.L$2 = obj23;
                                this.L$6 = set4;
                                this.L$7 = null;
                                this.L$8 = null;
                                this.L$4 = it5;
                                this.$browseId = null;
                                this.$playlistId = list7;
                                this.L$9 = albumEntity3;
                                this.label = (byte) 4;
                                if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                syncUtils7 = syncUtils6;
                                syncUtils6 = syncUtils7;
                                if (!it5.hasNext()) {
                                    int i9 = SyncUtils.$r8$clinit;
                                    syncUtils6.writeSyncSnapshot(str3, set4);
                                    r3 = obj23;
                                    obj14 = obj22;
                                    listReversed = list7;
                                    syncUtils5 = syncUtils6;
                                    syncUtils3 = syncUtils5;
                                    r0 = listReversed;
                                    r6 = obj14;
                                    it10 = listReversed.iterator();
                                    r3 = r3;
                                    if (it10.hasNext()) {
                                        result = (AlbumItem) it10.next();
                                        MusicDatabase musicDatabase6 = syncUtils3.database;
                                        String str7 = result.id;
                                        this.L$0 = r6;
                                        this.L$1 = syncUtils3;
                                        this.L$2 = r3;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.L$8 = it10;
                                        this.L$4 = result;
                                        this.$browseId = r0;
                                        this.$playlistId = null;
                                        this.L$9 = null;
                                        this.label = (byte) 5;
                                        objAlbumEntity2 = musicDatabase6.$$delegate_0.albumEntity(str7, this);
                                        list6 = r0;
                                        albumItem3 = result;
                                        it3 = it10;
                                        obj20 = r3;
                                        obj19 = r6;
                                        if (objAlbumEntity2 == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                        albumEntity2 = (AlbumEntity) objAlbumEntity2;
                                        if (albumEntity2 != null) {
                                            YouTube youTube = YouTube.INSTANCE;
                                            String str8 = albumItem3.browseId;
                                            this.L$0 = obj19;
                                            this.L$1 = syncUtils3;
                                            this.L$2 = obj20;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = it3;
                                            this.L$4 = albumItem3;
                                            this.$browseId = list6;
                                            this.$playlistId = null;
                                            this.label = (byte) 6;
                                            objM996album0E7RQCE = YouTube.INSTANCE.m996album0E7RQCE(str8, true, this);
                                            list5 = list6;
                                            albumItem2 = albumItem3;
                                            it2 = it3;
                                            obj18 = obj20;
                                            obj17 = obj19;
                                            if (objM996album0E7RQCE == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                            r0 = list5;
                                            result = albumItem2;
                                            it10 = it2;
                                            r3 = obj18;
                                            r6 = obj17;
                                            if (!(objM996album0E7RQCE instanceof Result.Failure)) {
                                                syncUtils3.database.insert((AlbumPage) objM996album0E7RQCE);
                                                MusicDatabase musicDatabase7 = syncUtils3.database;
                                                String str9 = albumItem2.id;
                                                this.L$0 = obj17;
                                                this.L$1 = syncUtils3;
                                                this.L$2 = obj18;
                                                this.L$6 = null;
                                                this.L$7 = null;
                                                this.L$8 = it2;
                                                this.L$4 = albumItem2;
                                                this.$browseId = list5;
                                                this.$playlistId = null;
                                                this.L$9 = objM996album0E7RQCE;
                                                this.label = (byte) 7;
                                                objAlbumEntity = musicDatabase7.$$delegate_0.albumEntity(str9, this);
                                                list4 = list5;
                                                albumItem = albumItem2;
                                                it = it2;
                                                obj16 = obj18;
                                                obj15 = obj17;
                                                if (objAlbumEntity == coroutineSingletons) {
                                                    return coroutineSingletons;
                                                }
                                                albumEntity = (AlbumEntity) objAlbumEntity;
                                                r0 = list4;
                                                result = albumItem;
                                                it10 = it;
                                                r3 = obj16;
                                                r6 = obj15;
                                                if (albumEntity != null) {
                                                    MusicDatabase musicDatabase8 = syncUtils3.database;
                                                    AlbumEntity albumEntityLocalToggleLike2 = albumEntity.localToggleLike();
                                                    musicDatabase8.getClass();
                                                    musicDatabase8.$$delegate_0.update(albumEntityLocalToggleLike2);
                                                    r0 = list4;
                                                    result = albumItem;
                                                    it10 = it;
                                                    r3 = obj16;
                                                    r6 = obj15;
                                                }
                                            }
                                            this.L$0 = r6;
                                            this.L$1 = syncUtils3;
                                            this.L$2 = r3;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = it10;
                                            this.L$4 = result;
                                            this.$browseId = r0;
                                            this.$playlistId = null;
                                            this.L$9 = null;
                                            this.label = (byte) 8;
                                            r0 = r0;
                                            it10 = it10;
                                            r3 = r3;
                                            r6 = r6;
                                            if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                            if (it10.hasNext()) {
                                                ConnectionPool connectionPool7 = Timber.Forest;
                                                r0.size();
                                                connectionPool7.getClass();
                                                ConnectionPool.d(new Object[0]);
                                                objM1522withRetryBWLJW6A = r6;
                                                i2 = 0;
                                                obj13 = r3;
                                                if (Result.m1866exceptionOrNullimpl(obj13) != null) {
                                                    Timber.Forest.getClass();
                                                    ConnectionPool.e$1(new Object[i2]);
                                                }
                                                if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                                                    Timber.Forest.getClass();
                                                    ConnectionPool.e$1(new Object[i2]);
                                                }
                                                return unit;
                                            }
                                        } else {
                                            r0 = list6;
                                            result = albumItem3;
                                            it10 = it3;
                                            r3 = obj20;
                                            r6 = obj19;
                                            if (albumEntity2.bookmarkedAt == null) {
                                                MusicDatabase musicDatabase9 = syncUtils3.database;
                                                AlbumEntity albumEntityLocalToggleLike3 = albumEntity2.localToggleLike();
                                                musicDatabase9.getClass();
                                                musicDatabase9.$$delegate_0.update(albumEntityLocalToggleLike3);
                                                r0 = list6;
                                                result = albumItem3;
                                                it10 = it3;
                                                r3 = obj20;
                                                r6 = obj19;
                                            }
                                            this.L$0 = r6;
                                            this.L$1 = syncUtils3;
                                            this.L$2 = r3;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = it10;
                                            this.L$4 = result;
                                            this.$browseId = r0;
                                            this.$playlistId = null;
                                            this.L$9 = null;
                                            this.label = (byte) 8;
                                            r0 = r0;
                                            it10 = it10;
                                            r3 = r3;
                                            r6 = r6;
                                            if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                                            }
                                            if (it10.hasNext()) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        objIsLoggedIn = obj;
                        if (((Boolean) objIsLoggedIn).booleanValue()) {
                        }
                        break;
                    case 2:
                        ResultKt.throwOnFailure(obj);
                        objM1522withRetryBWLJW6A = ((Result) obj).value;
                        str3 = "sync_snapshot_liked_albums";
                        if (!(objM1522withRetryBWLJW6A instanceof Result.Failure)) {
                        }
                        break;
                    case 3:
                        List list12 = this.L$7;
                        set3 = (Set) this.L$6;
                        r3 = this.L$2;
                        SyncUtils syncUtils10 = this.L$1;
                        obj14 = this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            listReversed = list12;
                            syncUtils4 = syncUtils10;
                            obj21 = obj14;
                            str3 = "sync_snapshot_liked_albums";
                            objLikedAlbumEntitiesByNameAsc = obj;
                            r3 = r3;
                            List list112 = (List) objLikedAlbumEntitiesByNameAsc;
                            ArrayList arrayList132 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list112, 10));
                            it4 = list112.iterator();
                            while (it4.hasNext()) {
                            }
                            int i82 = SyncUtils.$r8$clinit;
                            Set setIdsRemovedRemotely2 = UtilsKt.idsRemovedRemotely(arrayList132, syncUtils4.readSyncSnapshot(str3), set3);
                            ArrayList arrayList142 = new ArrayList();
                            while (r9.hasNext()) {
                            }
                            obj22 = obj21;
                            set4 = set3;
                            list7 = listReversed;
                            obj23 = r3;
                            it5 = arrayList142.iterator();
                            syncUtils6 = syncUtils4;
                            if (!it5.hasNext()) {
                            }
                        } catch (Exception unused11) {
                            i2 = 0;
                            Timber.Forest.getClass();
                            ConnectionPool.e$1(new Object[0]);
                            objM1522withRetryBWLJW6A = obj14;
                            obj13 = r3;
                            if (Result.m1866exceptionOrNullimpl(obj13) != null) {
                            }
                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                            }
                            return unit;
                        }
                        break;
                    case 4:
                        AlbumEntity albumEntity4 = (AlbumEntity) this.L$9;
                        list7 = (List) this.$playlistId;
                        it5 = (Iterator) this.L$4;
                        set4 = (Set) this.L$6;
                        Object obj32 = this.L$2;
                        syncUtils7 = this.L$1;
                        obj22 = this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            str3 = "sync_snapshot_liked_albums";
                            obj23 = obj32;
                        } catch (Exception unused12) {
                            str3 = "sync_snapshot_liked_albums";
                            obj23 = obj32;
                            ConnectionPool connectionPool8 = Timber.Forest;
                            String str10 = albumEntity4.id;
                            connectionPool8.getClass();
                            ConnectionPool.e$1(new Object[0]);
                        }
                        syncUtils6 = syncUtils7;
                        if (!it5.hasNext()) {
                        }
                        break;
                    case 5:
                        List list13 = (List) this.$browseId;
                        AlbumItem albumItem4 = (AlbumItem) this.L$4;
                        Iterator it12 = (Iterator) this.L$8;
                        Object obj33 = this.L$2;
                        syncUtils3 = this.L$1;
                        Object obj34 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objAlbumEntity2 = obj;
                        list6 = list13;
                        albumItem3 = albumItem4;
                        it3 = it12;
                        obj20 = obj33;
                        obj19 = obj34;
                        albumEntity2 = (AlbumEntity) objAlbumEntity2;
                        if (albumEntity2 != null) {
                        }
                        break;
                    case 6:
                        List list14 = (List) this.$browseId;
                        AlbumItem albumItem5 = (AlbumItem) this.L$4;
                        Iterator it13 = (Iterator) this.L$8;
                        Object obj35 = this.L$2;
                        syncUtils3 = this.L$1;
                        Object obj36 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objM996album0E7RQCE = ((Result) obj).value;
                        list5 = list14;
                        albumItem2 = albumItem5;
                        it2 = it13;
                        obj18 = obj35;
                        obj17 = obj36;
                        r0 = list5;
                        result = albumItem2;
                        it10 = it2;
                        r3 = obj18;
                        r6 = obj17;
                        if (!(objM996album0E7RQCE instanceof Result.Failure)) {
                        }
                        this.L$0 = r6;
                        this.L$1 = syncUtils3;
                        this.L$2 = r3;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = it10;
                        this.L$4 = result;
                        this.$browseId = r0;
                        this.$playlistId = null;
                        this.L$9 = null;
                        this.label = (byte) 8;
                        r0 = r0;
                        it10 = it10;
                        r3 = r3;
                        r6 = r6;
                        if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                        }
                        if (it10.hasNext()) {
                        }
                        break;
                    case 7:
                        List list15 = (List) this.$browseId;
                        AlbumItem albumItem6 = (AlbumItem) this.L$4;
                        Iterator it14 = (Iterator) this.L$8;
                        Object obj37 = this.L$2;
                        syncUtils3 = this.L$1;
                        Object obj38 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objAlbumEntity = obj;
                        list4 = list15;
                        albumItem = albumItem6;
                        it = it14;
                        obj16 = obj37;
                        obj15 = obj38;
                        albumEntity = (AlbumEntity) objAlbumEntity;
                        r0 = list4;
                        result = albumItem;
                        it10 = it;
                        r3 = obj16;
                        r6 = obj15;
                        if (albumEntity != null) {
                        }
                        this.L$0 = r6;
                        this.L$1 = syncUtils3;
                        this.L$2 = r3;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = it10;
                        this.L$4 = result;
                        this.$browseId = r0;
                        this.$playlistId = null;
                        this.L$9 = null;
                        this.label = (byte) 8;
                        r0 = r0;
                        it10 = it10;
                        r3 = r3;
                        r6 = r6;
                        if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                        }
                        if (it10.hasNext()) {
                        }
                        break;
                    case 8:
                        List list16 = (List) this.$browseId;
                        Iterator it15 = (Iterator) this.L$8;
                        Object obj39 = this.L$2;
                        syncUtils3 = this.L$1;
                        Object obj40 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        r0 = list16;
                        it10 = it15;
                        r3 = obj39;
                        r6 = obj40;
                        if (it10.hasNext()) {
                        }
                        break;
                    default:
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SyncUtils$executeSyncPlaylist$2(SyncUtils syncUtils, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = syncUtils;
    }
}
