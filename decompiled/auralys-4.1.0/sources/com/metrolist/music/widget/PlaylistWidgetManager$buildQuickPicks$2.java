package com.metrolist.music.widget;

import android.content.Context;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.metrolist.innertube.models.PodcastItem;
import com.metrolist.innertube.pages.LibraryPage;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.db.entities.PodcastEntity;
import com.metrolist.music.db.entities.Song;
import com.metrolist.music.db.entities.SpeedDialItem;
import com.metrolist.music.utils.SyncUtils;
import com.metrolist.music.utils.SyncUtils$executeSyncEpisodesForLater$2$1;
import com.metrolist.music.utils.SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1;
import com.metrolist.music.widget.PlaylistWidgetManager;
import com.yalantis.ucrop.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DeferredCoroutine;
import kotlinx.coroutines.InterruptibleKt$runInterruptible$2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class PlaylistWidgetManager$buildQuickPicks$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public Object L$0;
    public Object L$10;
    public Object L$11;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public List L$6;
    public Set L$7;
    public List L$8;
    public Object L$9;
    public byte label;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PlaylistWidgetManager$buildQuickPicks$2(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = obj;
    }

    public static final void invokeSuspend$add(Set set, List list, PlaylistWidgetManager.QuickPick quickPick) {
        if (set.add(quickPick.key)) {
            list.add(quickPick);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.this$0;
        switch (b) {
            case 0:
                PlaylistWidgetManager$buildQuickPicks$2 playlistWidgetManager$buildQuickPicks$2 = new PlaylistWidgetManager$buildQuickPicks$2((PlaylistWidgetManager) obj2, continuation, (byte) 0);
                playlistWidgetManager$buildQuickPicks$2.L$0 = obj;
                return playlistWidgetManager$buildQuickPicks$2;
            default:
                return new PlaylistWidgetManager$buildQuickPicks$2((SyncUtils) obj2, continuation, (byte) 1);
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
        return ((PlaylistWidgetManager$buildQuickPicks$2) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:135|136|137|324|138|(1:394)|145|306|122|(10:147|148|151|(1:153)|155|(1:157)|158|(8:162|(2:164|384)|165|(4:168|(3:341|170|344)(1:343)|342|166)|340|171|172|(7:174|175|(2:177|385)|326|178|172|(0)))|183|184)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(12:70|71|(1:388)|334|74|75|318|76|77|322|78|(1:389)(8:81|332|82|(1:390)|89|336|68|(10:92|93|96|(1:98)|100|(1:102)|103|(1:391)|106|(2:108|(13:110|330|111|(4:114|(3:346|116|349)(1:348)|347|112)|345|117|(1:119)|350|120|121|306|122|(13:124|308|125|(1:392)|314|128|328|129|130|131|304|132|(1:393)(10:135|136|137|324|138|(1:394)|145|306|122|(10:147|148|151|(1:153)|155|(1:157)|158|(8:162|(2:164|384)|165|(4:168|(3:341|170|344)(1:343)|342|166)|340|171|172|(7:174|175|(2:177|385)|326|178|172|(0)))|183|184)(0)))(0))(9:150|151|(0)|155|(0)|158|(9:160|162|(0)|165|(1:166)|340|171|172|(0))|183|184))(7:154|155|(0)|158|(0)|183|184))(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(13:124|(1:308)|125|(1:392)|314|128|328|129|130|131|304|132|(1:393)(10:135|136|137|324|138|(1:394)|145|306|122|(10:147|148|151|(1:153)|155|(1:157)|158|(8:162|(2:164|384)|165|(4:168|(3:341|170|344)(1:343)|342|166)|340|171|172|(7:174|175|(2:177|385)|326|178|172|(0)))|183|184)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(13:124|308|125|(1:392)|314|128|328|129|130|131|304|132|(1:393)(10:135|136|137|324|138|(1:394)|145|306|122|(10:147|148|151|(1:153)|155|(1:157)|158|(8:162|(2:164|384)|165|(4:168|(3:341|170|344)(1:343)|342|166)|340|171|172|(7:174|175|(2:177|385)|326|178|172|(0)))|183|184)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:174|175|(2:177|385)|326|178|172|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x04f0, code lost:
    
        r10 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x04f9, code lost:
    
        r33 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x033c, code lost:
    
        r8 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x033f, code lost:
    
        r23 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0450 A[Catch: Exception -> 0x050d, TRY_LEAVE, TryCatch #1 {Exception -> 0x050d, blocks: (B:122:0x044a, B:124:0x0450, B:144:0x04fc, B:147:0x0513), top: B:306:0x044a }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0513 A[Catch: Exception -> 0x050d, TRY_LEAVE, TryCatch #1 {Exception -> 0x050d, blocks: (B:122:0x044a, B:124:0x0450, B:144:0x04fc, B:147:0x0513), top: B:306:0x044a }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0556 A[Catch: Exception -> 0x060a, TryCatch #3 {Exception -> 0x060a, blocks: (B:172:0x05bd, B:174:0x05c3, B:180:0x05fc, B:165:0x0586, B:166:0x0591, B:168:0x0597, B:170:0x05a6, B:171:0x05aa, B:158:0x0552, B:160:0x0556, B:162:0x055a), top: B:310:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0597 A[Catch: Exception -> 0x060a, TryCatch #3 {Exception -> 0x060a, blocks: (B:172:0x05bd, B:174:0x05c3, B:180:0x05fc, B:165:0x0586, B:166:0x0591, B:168:0x0597, B:170:0x05a6, B:171:0x05aa, B:158:0x0552, B:160:0x0556, B:162:0x055a), top: B:310:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x05c3 A[Catch: Exception -> 0x060a, TRY_LEAVE, TryCatch #3 {Exception -> 0x060a, blocks: (B:172:0x05bd, B:174:0x05c3, B:180:0x05fc, B:165:0x0586, B:166:0x0591, B:168:0x0597, B:170:0x05a6, B:171:0x05aa, B:158:0x0552, B:160:0x0556, B:162:0x055a), top: B:310:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x080e  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x08ca A[LOOP:9: B:259:0x08c8->B:260:0x08ca, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x08e9  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0905 A[LOOP:11: B:270:0x0903->B:271:0x0905, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x094a  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0979  */
    /* JADX WARN: Removed duplicated region for block: B:389:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:390:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:391:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:393:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:394:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:396:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:399:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:401:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02a2 A[Catch: Exception -> 0x0362, TRY_LEAVE, TryCatch #18 {Exception -> 0x0362, blocks: (B:68:0x029c, B:70:0x02a2), top: B:336:0x029c }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0365 A[Catch: Exception -> 0x035c, TRY_LEAVE, TryCatch #10 {Exception -> 0x035c, blocks: (B:88:0x0346, B:92:0x0365), top: B:320:0x0346 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0393  */
    /* JADX WARN: Type inference failed for: r18v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r1v113 */
    /* JADX WARN: Type inference failed for: r1v114 */
    /* JADX WARN: Type inference failed for: r1v115 */
    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v117 */
    /* JADX WARN: Type inference failed for: r1v118 */
    /* JADX WARN: Type inference failed for: r1v119 */
    /* JADX WARN: Type inference failed for: r1v120 */
    /* JADX WARN: Type inference failed for: r1v121 */
    /* JADX WARN: Type inference failed for: r1v27, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v34, types: [com.metrolist.innertube.models.PodcastItem] */
    /* JADX WARN: Type inference failed for: r1v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v39, types: [com.metrolist.innertube.models.PodcastItem, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v44, types: [com.metrolist.innertube.models.PodcastItem, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v57, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v58, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v33, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v34, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46, types: [com.metrolist.innertube.models.PodcastItem] */
    /* JADX WARN: Type inference failed for: r2v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v51, types: [com.metrolist.innertube.models.PodcastItem, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v57, types: [com.metrolist.innertube.models.PodcastItem, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r6v14, types: [kotlinx.coroutines.Deferred] */
    /* JADX WARN: Type inference failed for: r9v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v39, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v53 */
    /* JADX WARN: Type inference failed for: r9v57 */
    /* JADX WARN: Type inference failed for: r9v58 */
    /* JADX WARN: Type inference failed for: r9v59, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v60, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v61, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v80 */
    /* JADX WARN: Type inference failed for: r9v84 */
    /* JADX WARN: Type inference failed for: r9v85 */
    /* JADX WARN: Type inference failed for: r9v86 */
    /* JADX WARN: Type inference failed for: r9v87 */
    /* JADX WARN: Type inference failed for: r9v88 */
    /* JADX WARN: Type inference failed for: r9v92 */
    /* JADX WARN: Type inference failed for: r9v93 */
    /* JADX WARN: Type inference failed for: r9v94 */
    /* JADX WARN: Type inference failed for: r9v95 */
    /* JADX WARN: Type inference failed for: r9v96 */
    /* JADX WARN: Type inference failed for: r9v97 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:139:0x04ec -> B:145:0x050a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:144:0x04fc -> B:145:0x050a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:176:0x05eb -> B:326:0x05ee). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0338 -> B:89:0x0353). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0346 -> B:89:0x0353). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DeferredCoroutine deferredCoroutineAsync$default;
        DeferredCoroutine deferredCoroutineAsync$default2;
        List arrayList;
        LinkedHashSet linkedHashSet;
        Object objAwaitInternal;
        Deferred deferred;
        Deferred deferred2;
        Object objAwait;
        List list;
        Deferred deferred3;
        Deferred deferred4;
        Object objAwait2;
        Deferred deferred5;
        List list2;
        Deferred deferred6;
        List list3;
        Set set;
        Object objAwait3;
        List list4;
        List list5;
        List list6;
        Set set2;
        List list7;
        Object objAwait4;
        List list8;
        Set set3;
        List list9;
        List list10;
        List list11;
        List list12;
        List list13;
        int size;
        int i;
        int size2;
        int i2;
        int size3;
        int i3;
        Object next;
        Unit unit;
        Object obj2;
        SyncUtils syncUtils;
        Object obj3;
        Set set4;
        Ref$BooleanRef ref$BooleanRef;
        Ref$BooleanRef ref$BooleanRef2;
        Object objM1522withRetryBWLJW6A;
        Set linkedHashSet2;
        Ref$BooleanRef ref$BooleanRef3;
        Ref$BooleanRef ref$BooleanRef4;
        Object objM1522withRetryBWLJW6A2;
        Object obj4;
        Object objFirstOrNull;
        MusicDatabase musicDatabase;
        SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1 syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1;
        List list14;
        List list15;
        Iterator it;
        int i4;
        Object obj5;
        Ref$BooleanRef ref$BooleanRef5;
        Ref$BooleanRef ref$BooleanRef6;
        Set set5;
        Iterator it2;
        Object obj6;
        SyncUtils syncUtils2;
        Object objFirst;
        Object objFirstOrNull2;
        MusicDatabase musicDatabase2;
        SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1 syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$12;
        Object obj7;
        List list16;
        Iterator it3;
        PodcastEntity podcastEntity;
        boolean z;
        Object objIsLoggedIn;
        ?? r18;
        byte b = this.$r8$classId;
        ?? it4 = "call to 'resume' before 'invoke' with coroutine";
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Object obj8 = this.this$0;
        int i5 = 0;
        i5 = 0;
        ?? r9 = 2;
        ?? r92 = 2;
        switch (b) {
            case 0:
                PlaylistWidgetManager playlistWidgetManager = (PlaylistWidgetManager) obj8;
                Context context = playlistWidgetManager.context;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                byte b2 = this.label;
                if (b2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Continuation continuation = null;
                    DeferredCoroutine deferredCoroutineAsync$default3 = AwaitKt.async$default(coroutineScope, null, new PlaylistWidgetManager$observeQuickPickChanges$7(playlistWidgetManager, continuation, (byte) 4), 3);
                    deferredCoroutineAsync$default = AwaitKt.async$default(coroutineScope, null, new PlaylistWidgetManager$observeQuickPickChanges$7(playlistWidgetManager, continuation, (byte) 3), 3);
                    DeferredCoroutine deferredCoroutineAsync$default4 = AwaitKt.async$default(coroutineScope, null, new PlaylistWidgetManager$observeQuickPickChanges$7(playlistWidgetManager, continuation, r9), 3);
                    DeferredCoroutine deferredCoroutineAsync$default5 = AwaitKt.async$default(coroutineScope, null, new PlaylistWidgetManager$observeQuickPickChanges$7(playlistWidgetManager, continuation, (byte) 1), 3);
                    deferredCoroutineAsync$default2 = AwaitKt.async$default(coroutineScope, null, new PlaylistWidgetManager$observeQuickPickChanges$7(playlistWidgetManager, continuation, (byte) 5), 3);
                    arrayList = new ArrayList();
                    linkedHashSet = new LinkedHashSet();
                    this.L$0 = null;
                    this.L$2 = deferredCoroutineAsync$default;
                    this.L$3 = deferredCoroutineAsync$default4;
                    this.L$4 = deferredCoroutineAsync$default5;
                    this.L$5 = deferredCoroutineAsync$default2;
                    this.L$6 = arrayList;
                    this.L$7 = linkedHashSet;
                    this.label = (byte) 1;
                    objAwaitInternal = deferredCoroutineAsync$default3.awaitInternal(this);
                    if (objAwaitInternal == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    deferred = deferredCoroutineAsync$default4;
                    deferred2 = deferredCoroutineAsync$default5;
                } else if (b2 == 1) {
                    Set set6 = this.L$7;
                    List list17 = this.L$6;
                    ?? r6 = (Deferred) this.L$5;
                    deferred2 = (Deferred) this.L$4;
                    deferred = (Deferred) this.L$3;
                    deferredCoroutineAsync$default = (DeferredCoroutine) this.L$2;
                    ResultKt.throwOnFailure(obj);
                    arrayList = list17;
                    deferredCoroutineAsync$default2 = r6;
                    linkedHashSet = set6;
                    objAwaitInternal = obj;
                } else if (b2 == 2) {
                    List list18 = this.L$8;
                    Set set7 = this.L$7;
                    arrayList = this.L$6;
                    deferred4 = (Deferred) this.L$5;
                    Deferred deferred7 = (Deferred) this.L$4;
                    Deferred deferred8 = (Deferred) this.L$3;
                    ResultKt.throwOnFailure(obj);
                    linkedHashSet = set7;
                    list = list18;
                    deferred3 = deferred7;
                    deferred = deferred8;
                    objAwait = obj;
                    List list19 = (List) objAwait;
                    this.L$0 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = deferred3;
                    this.L$5 = deferred4;
                    this.L$6 = arrayList;
                    this.L$7 = linkedHashSet;
                    this.L$8 = list;
                    this.L$9 = list19;
                    this.label = (byte) 3;
                    objAwait2 = deferred.await(this);
                    if (objAwait2 != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    deferred5 = deferred3;
                    list2 = list19;
                    deferred6 = deferred4;
                    list3 = arrayList;
                    set = linkedHashSet;
                    List list20 = (List) objAwait2;
                    this.L$0 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = deferred6;
                    this.L$6 = list3;
                    this.L$7 = set;
                    this.L$8 = list;
                    this.L$9 = list2;
                    this.L$10 = list20;
                    this.label = (byte) 4;
                    objAwait3 = deferred5.await(this);
                    if (objAwait3 != coroutineSingletons) {
                    }
                } else if (b2 == 3) {
                    list2 = (List) this.L$9;
                    list = this.L$8;
                    set = this.L$7;
                    list3 = this.L$6;
                    Deferred deferred9 = (Deferred) this.L$5;
                    deferred5 = (Deferred) this.L$4;
                    ResultKt.throwOnFailure(obj);
                    deferred6 = deferred9;
                    objAwait2 = obj;
                    List list202 = (List) objAwait2;
                    this.L$0 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = deferred6;
                    this.L$6 = list3;
                    this.L$7 = set;
                    this.L$8 = list;
                    this.L$9 = list2;
                    this.L$10 = list202;
                    this.label = (byte) 4;
                    objAwait3 = deferred5.await(this);
                    if (objAwait3 != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    List list21 = list;
                    list4 = list2;
                    list5 = list202;
                    list6 = list3;
                    set2 = set;
                    list7 = list21;
                    List list22 = (List) objAwait3;
                    this.L$0 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = list6;
                    this.L$7 = set2;
                    this.L$8 = list7;
                    this.L$9 = list4;
                    this.L$10 = list5;
                    this.L$11 = list22;
                    this.label = (byte) 5;
                    objAwait4 = deferred6.await(this);
                    if (objAwait4 != coroutineSingletons) {
                    }
                } else {
                    if (b2 != 4) {
                        if (b2 != 5) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        list12 = (List) this.L$11;
                        List list23 = (List) this.L$10;
                        List list24 = (List) this.L$9;
                        List list25 = this.L$8;
                        Set set8 = this.L$7;
                        List list26 = this.L$6;
                        ResultKt.throwOnFailure(obj);
                        set3 = set8;
                        list9 = list25;
                        list10 = list24;
                        list11 = list23;
                        list8 = list26;
                        objAwait4 = obj;
                        list13 = (List) objAwait4;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj9 : list9) {
                            SpeedDialItem speedDialItem = (SpeedDialItem) obj9;
                            if (Intrinsics.areEqual(speedDialItem.type, "PLAYLIST") || Intrinsics.areEqual(speedDialItem.type, "LOCAL_PLAYLIST")) {
                                arrayList2.add(obj9);
                            }
                        }
                        size = arrayList2.size();
                        i = 0;
                        while (i < size) {
                            Object obj10 = arrayList2.get(i);
                            i++;
                            SpeedDialItem speedDialItem2 = (SpeedDialItem) obj10;
                            String str = speedDialItem2.type;
                            String str2 = speedDialItem2.id;
                            if (Intrinsics.areEqual(str, "LOCAL_PLAYLIST")) {
                                invokeSuspend$add(set3, list8, new PlaylistWidgetManager.QuickPick(R.drawable.playlist_play, Fragment$5$$ExternalSyntheticOutline0.m("local:", str2), "local", speedDialItem2.id, speedDialItem2.title, speedDialItem2.thumbnailUrl));
                            } else {
                                Iterator it5 = list10.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        next = it5.next();
                                        Playlist playlist = (Playlist) next;
                                        if (Intrinsics.areEqual(playlist.playlist.browseId, str2) || Intrinsics.areEqual(playlist.playlist.id, str2)) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                Playlist playlist2 = (Playlist) next;
                                if (playlist2 != null) {
                                    invokeSuspend$add(set3, list8, PlaylistWidgetManager.toQuickPick(playlist2));
                                } else {
                                    invokeSuspend$add(set3, list8, new PlaylistWidgetManager.QuickPick(R.drawable.playlist_play, Fragment$5$$ExternalSyntheticOutline0.m("online:", str2), "online", speedDialItem2.id, speedDialItem2.title, speedDialItem2.thumbnailUrl));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj11 : list10) {
                            PlaylistEntity playlistEntity = ((Playlist) obj11).playlist;
                            if (playlistEntity.browseId == null || playlistEntity.isLocal) {
                                arrayList3.add(obj11);
                            }
                        }
                        size2 = arrayList3.size();
                        i2 = 0;
                        while (i2 < size2) {
                            Object obj12 = arrayList3.get(i2);
                            i2++;
                            invokeSuspend$add(set3, list8, PlaylistWidgetManager.toQuickPick((Playlist) obj12));
                        }
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj13 : list10) {
                            PlaylistEntity playlistEntity2 = ((Playlist) obj13).playlist;
                            if (playlistEntity2.browseId != null && !playlistEntity2.isLocal) {
                                arrayList4.add(obj13);
                            }
                        }
                        size3 = arrayList4.size();
                        i3 = 0;
                        while (i3 < size3) {
                            Object obj14 = arrayList4.get(i3);
                            i3++;
                            invokeSuspend$add(set3, list8, PlaylistWidgetManager.toQuickPick((Playlist) obj14));
                        }
                        if (!list11.isEmpty()) {
                            String string = context.getString(R.string.liked_songs);
                            string.getClass();
                            Song song = (Song) CollectionsKt.firstOrNull(list11);
                            invokeSuspend$add(set3, list8, new PlaylistWidgetManager.QuickPick(R.drawable.ic_widget_heart_nav, "auto:liked", "liked", "liked", string, song != null ? song.song.thumbnailUrl : null));
                        }
                        if (!list12.isEmpty()) {
                            String string2 = context.getString(R.string.downloaded_songs);
                            string2.getClass();
                            Song song2 = (Song) CollectionsKt.firstOrNull(list12);
                            invokeSuspend$add(set3, list8, new PlaylistWidgetManager.QuickPick(R.drawable.cached, "auto:downloaded", "downloaded", "downloaded", string2, song2 != null ? song2.song.thumbnailUrl : null));
                        }
                        if (!list13.isEmpty()) {
                            return list8;
                        }
                        String string3 = context.getString(R.string.my_top);
                        string3.getClass();
                        Song song3 = (Song) CollectionsKt.firstOrNull(list13);
                        invokeSuspend$add(set3, list8, new PlaylistWidgetManager.QuickPick(R.drawable.trending_up, "auto:top50", "top", "50", string3, song3 != null ? song3.song.thumbnailUrl : null));
                        return list8;
                    }
                    list5 = (List) this.L$10;
                    list4 = (List) this.L$9;
                    list7 = this.L$8;
                    set2 = this.L$7;
                    list6 = this.L$6;
                    Deferred deferred10 = (Deferred) this.L$5;
                    ResultKt.throwOnFailure(obj);
                    deferred6 = deferred10;
                    objAwait3 = obj;
                    List list222 = (List) objAwait3;
                    this.L$0 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = list6;
                    this.L$7 = set2;
                    this.L$8 = list7;
                    this.L$9 = list4;
                    this.L$10 = list5;
                    this.L$11 = list222;
                    this.label = (byte) 5;
                    objAwait4 = deferred6.await(this);
                    if (objAwait4 != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    list8 = list6;
                    set3 = set2;
                    list9 = list7;
                    list10 = list4;
                    list11 = list5;
                    list12 = list222;
                    list13 = (List) objAwait4;
                    ArrayList arrayList22 = new ArrayList();
                    while (r7.hasNext()) {
                    }
                    size = arrayList22.size();
                    i = 0;
                    while (i < size) {
                    }
                    ArrayList arrayList32 = new ArrayList();
                    while (r7.hasNext()) {
                    }
                    size2 = arrayList32.size();
                    i2 = 0;
                    while (i2 < size2) {
                    }
                    ArrayList arrayList42 = new ArrayList();
                    while (r6.hasNext()) {
                    }
                    size3 = arrayList42.size();
                    i3 = 0;
                    while (i3 < size3) {
                    }
                    if (!list11.isEmpty()) {
                    }
                    if (!list12.isEmpty()) {
                    }
                    if (!list13.isEmpty()) {
                    }
                }
                List list27 = (List) objAwaitInternal;
                this.L$0 = null;
                this.L$2 = null;
                this.L$3 = deferred;
                this.L$4 = deferred2;
                this.L$5 = deferredCoroutineAsync$default2;
                this.L$6 = arrayList;
                this.L$7 = linkedHashSet;
                this.L$8 = list27;
                this.label = (byte) 2;
                objAwait = deferredCoroutineAsync$default.await(this);
                if (objAwait == coroutineSingletons) {
                    return coroutineSingletons;
                }
                DeferredCoroutine deferredCoroutine = deferredCoroutineAsync$default2;
                list = list27;
                deferred3 = deferred2;
                deferred4 = deferredCoroutine;
                List list192 = (List) objAwait;
                this.L$0 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = deferred3;
                this.L$5 = deferred4;
                this.L$6 = arrayList;
                this.L$7 = linkedHashSet;
                this.L$8 = list;
                this.L$9 = list192;
                this.label = (byte) 3;
                objAwait2 = deferred.await(this);
                if (objAwait2 != coroutineSingletons) {
                }
                break;
            default:
                SyncUtils syncUtils3 = (SyncUtils) obj8;
                ?? r1 = this.label;
                Unit unit2 = Unit.INSTANCE;
                try {
                    try {
                    } catch (Exception unused) {
                        unit = unit2;
                        ConnectionPool connectionPool = Timber.Forest;
                        it4.getId();
                        connectionPool.getClass();
                        ConnectionPool.e$1(new Object[0]);
                        list16 = r1;
                        obj7 = r92;
                        i5 = 0;
                        r1 = list16;
                        r92 = obj7;
                        try {
                            if (it2.hasNext()) {
                            }
                        } catch (Exception unused2) {
                            obj5 = obj6;
                            objM1522withRetryBWLJW6A2 = r92;
                            linkedHashSet2 = set5;
                            ref$BooleanRef4 = ref$BooleanRef5;
                            ref$BooleanRef3 = ref$BooleanRef6;
                            i4 = 0;
                            Timber.Forest.getClass();
                            ConnectionPool.e$1(new Object[0]);
                            if (Result.m1866exceptionOrNullimpl(obj5) != null) {
                            }
                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                            }
                            if (ref$BooleanRef3.element) {
                            }
                            return unit;
                        }
                    }
                } catch (Exception unused3) {
                    unit = unit2;
                    try {
                        ConnectionPool connectionPool2 = Timber.Forest;
                        r1.getId();
                        connectionPool2.getClass();
                        ConnectionPool.e$1(new Object[0]);
                        it = it4;
                        list15 = r9;
                        unit2 = unit;
                        list14 = null;
                        it4 = it;
                        r9 = list15;
                    } catch (Exception unused4) {
                        ref$BooleanRef4 = ref$BooleanRef2;
                        ref$BooleanRef3 = ref$BooleanRef;
                        linkedHashSet2 = set4;
                        obj4 = obj3;
                        objM1522withRetryBWLJW6A = obj2;
                        Timber.Forest.getClass();
                        ConnectionPool.e$1(new Object[0]);
                        if (Result.m1866exceptionOrNullimpl(obj4) != null) {
                        }
                        if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                        }
                        SyncUtils$executeSyncEpisodesForLater$2$1 syncUtils$executeSyncEpisodesForLater$2$1 = new SyncUtils$executeSyncEpisodesForLater$2$1((byte) 3);
                        this.L$7 = linkedHashSet2;
                        this.L$2 = ref$BooleanRef3;
                        this.L$3 = ref$BooleanRef4;
                        this.L$0 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$9 = null;
                        this.L$10 = null;
                        this.L$11 = null;
                        this.L$6 = null;
                        this.label = (byte) 6;
                        objM1522withRetryBWLJW6A2 = syncUtils3.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeSyncEpisodesForLater$2$1, this);
                        if (objM1522withRetryBWLJW6A2 == coroutineSingletons) {
                        }
                        if (!Result.m1867isSuccessimpl(objM1522withRetryBWLJW6A2)) {
                        }
                    }
                    try {
                        if (!it4.hasNext()) {
                        }
                    } catch (Exception unused5) {
                        unit = unit2;
                        ref$BooleanRef4 = ref$BooleanRef2;
                        ref$BooleanRef3 = ref$BooleanRef;
                        linkedHashSet2 = set4;
                        obj4 = obj3;
                        objM1522withRetryBWLJW6A = obj2;
                        Timber.Forest.getClass();
                        ConnectionPool.e$1(new Object[0]);
                        if (Result.m1866exceptionOrNullimpl(obj4) != null) {
                        }
                        if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                        }
                        SyncUtils$executeSyncEpisodesForLater$2$1 syncUtils$executeSyncEpisodesForLater$2$12 = new SyncUtils$executeSyncEpisodesForLater$2$1((byte) 3);
                        this.L$7 = linkedHashSet2;
                        this.L$2 = ref$BooleanRef3;
                        this.L$3 = ref$BooleanRef4;
                        this.L$0 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$9 = null;
                        this.L$10 = null;
                        this.L$11 = null;
                        this.L$6 = null;
                        this.label = (byte) 6;
                        objM1522withRetryBWLJW6A2 = syncUtils3.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeSyncEpisodesForLater$2$12, this);
                        if (objM1522withRetryBWLJW6A2 == coroutineSingletons) {
                        }
                        if (!Result.m1867isSuccessimpl(objM1522withRetryBWLJW6A2)) {
                        }
                    }
                }
                switch (r1) {
                    case 0:
                        z = false;
                        ResultKt.throwOnFailure(obj);
                        Timber.Forest.getClass();
                        ConnectionPool.d(new Object[0]);
                        this.label = (byte) 1;
                        int i6 = SyncUtils.$r8$clinit;
                        objIsLoggedIn = syncUtils3.isLoggedIn(this);
                        if (objIsLoggedIn == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        if (((Boolean) objIsLoggedIn).booleanValue()) {
                            Timber.Forest.getClass();
                            ConnectionPool.w(new Object[0]);
                            return unit2;
                        }
                        Timber.Forest.getClass();
                        ConnectionPool.d(new Object[0]);
                        linkedHashSet2 = new LinkedHashSet();
                        ref$BooleanRef3 = new Ref$BooleanRef();
                        ref$BooleanRef4 = new Ref$BooleanRef();
                        SyncUtils$executeSyncEpisodesForLater$2$1 syncUtils$executeSyncEpisodesForLater$2$13 = new SyncUtils$executeSyncEpisodesForLater$2$1(r9);
                        this.L$7 = linkedHashSet2;
                        this.L$2 = ref$BooleanRef3;
                        this.L$3 = ref$BooleanRef4;
                        this.label = (byte) 2;
                        objM1522withRetryBWLJW6A = syncUtils3.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeSyncEpisodesForLater$2$13, this);
                        r18 = z;
                        if (objM1522withRetryBWLJW6A == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        if (Result.m1867isSuccessimpl(objM1522withRetryBWLJW6A)) {
                            unit = unit2;
                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                            }
                            SyncUtils$executeSyncEpisodesForLater$2$1 syncUtils$executeSyncEpisodesForLater$2$122 = new SyncUtils$executeSyncEpisodesForLater$2$1((byte) 3);
                            this.L$7 = linkedHashSet2;
                            this.L$2 = ref$BooleanRef3;
                            this.L$3 = ref$BooleanRef4;
                            this.L$0 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$9 = null;
                            this.L$10 = null;
                            this.L$11 = null;
                            this.L$6 = null;
                            this.label = (byte) 6;
                            objM1522withRetryBWLJW6A2 = syncUtils3.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeSyncEpisodesForLater$2$122, this);
                            if (objM1522withRetryBWLJW6A2 == coroutineSingletons) {
                            }
                            if (!Result.m1867isSuccessimpl(objM1522withRetryBWLJW6A2)) {
                            }
                        } else {
                            obj4 = ((Result) objM1522withRetryBWLJW6A).value;
                            Timber.Forest.getClass();
                            ConnectionPool.d(new Object[0]);
                            if (Result.m1867isSuccessimpl(obj4)) {
                                List list28 = (List) obj4;
                                ref$BooleanRef3.element = true;
                                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list28, 10));
                                Iterator it6 = list28.iterator();
                                while (it6.hasNext()) {
                                    arrayList5.add(((PodcastItem) it6.next()).getId());
                                }
                                linkedHashSet2.addAll(arrayList5);
                                try {
                                    ConnectionPool connectionPool3 = Timber.Forest;
                                    list28.size();
                                    connectionPool3.getClass();
                                    ConnectionPool.d(new Object[0]);
                                    int i7 = 0;
                                    for (Object obj15 : list28) {
                                        int i8 = i7 + 1;
                                        if (i7 < 0) {
                                            CollectionsKt__IterablesKt.throwIndexOverflow();
                                            throw r18;
                                        }
                                        ConnectionPool connectionPool4 = Timber.Forest;
                                        ((PodcastItem) obj15).getId();
                                        connectionPool4.getClass();
                                        ConnectionPool.d(new Object[0]);
                                        i7 = i8;
                                    }
                                    syncUtils = syncUtils3;
                                    obj2 = objM1522withRetryBWLJW6A;
                                    ref$BooleanRef = ref$BooleanRef3;
                                    it4 = list28.iterator();
                                    obj3 = obj4;
                                    set4 = linkedHashSet2;
                                    ref$BooleanRef2 = ref$BooleanRef4;
                                    r9 = list28;
                                    list14 = r18;
                                } catch (Exception unused6) {
                                    unit = unit2;
                                    Timber.Forest.getClass();
                                    ConnectionPool.e$1(new Object[0]);
                                    if (Result.m1866exceptionOrNullimpl(obj4) != null) {
                                    }
                                    if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                                    }
                                    SyncUtils$executeSyncEpisodesForLater$2$1 syncUtils$executeSyncEpisodesForLater$2$1222 = new SyncUtils$executeSyncEpisodesForLater$2$1((byte) 3);
                                    this.L$7 = linkedHashSet2;
                                    this.L$2 = ref$BooleanRef3;
                                    this.L$3 = ref$BooleanRef4;
                                    this.L$0 = null;
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.L$9 = null;
                                    this.L$10 = null;
                                    this.L$11 = null;
                                    this.L$6 = null;
                                    this.label = (byte) 6;
                                    objM1522withRetryBWLJW6A2 = syncUtils3.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeSyncEpisodesForLater$2$1222, this);
                                    if (objM1522withRetryBWLJW6A2 == coroutineSingletons) {
                                    }
                                    if (!Result.m1867isSuccessimpl(objM1522withRetryBWLJW6A2)) {
                                    }
                                }
                                if (!it4.hasNext()) {
                                    r1 = (PodcastItem) it4.next();
                                    Flow flowPodcast = syncUtils.database.podcast(r1.getId());
                                    this.L$7 = set4;
                                    this.L$2 = ref$BooleanRef;
                                    this.L$3 = ref$BooleanRef2;
                                    this.L$0 = obj2;
                                    this.L$4 = syncUtils;
                                    this.L$5 = obj3;
                                    this.L$9 = r9;
                                    this.L$10 = it4;
                                    this.L$11 = r1;
                                    this.L$6 = list14;
                                    this.label = (byte) 3;
                                    objFirstOrNull = StateFlowKt.firstOrNull(flowPodcast, this);
                                    r1 = r1;
                                    it4 = it4;
                                    r9 = r9;
                                    if (objFirstOrNull == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    PodcastEntity podcastEntity2 = (PodcastEntity) objFirstOrNull;
                                    ConnectionPool connectionPool5 = Timber.Forest;
                                    r1.getId();
                                    Set set9 = set4;
                                    connectionPool5.getClass();
                                    ConnectionPool.d(new Object[0]);
                                    musicDatabase = syncUtils.database;
                                    unit = unit2;
                                    syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1 = new SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1(podcastEntity2, r1, null, i5 == true ? (byte) 1 : (byte) 0);
                                    this.L$7 = set9;
                                    this.L$2 = ref$BooleanRef;
                                    this.L$3 = ref$BooleanRef2;
                                    this.L$0 = obj2;
                                    this.L$4 = syncUtils;
                                    this.L$5 = obj3;
                                    this.L$9 = r9;
                                    this.L$10 = it4;
                                    this.L$11 = r1;
                                    this.L$6 = null;
                                    this.label = (byte) 4;
                                    if (musicDatabase.withTransaction(syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1, this) != coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    set4 = set9;
                                    r1 = r1;
                                    it4 = it4;
                                    r9 = r9;
                                    try {
                                    } catch (Exception unused7) {
                                        ConnectionPool connectionPool22 = Timber.Forest;
                                        r1.getId();
                                        connectionPool22.getClass();
                                        ConnectionPool.e$1(new Object[0]);
                                        it = it4;
                                        list15 = r9;
                                        unit2 = unit;
                                        list14 = null;
                                        it4 = it;
                                        r9 = list15;
                                        if (!it4.hasNext()) {
                                        }
                                    }
                                    this.L$7 = set4;
                                    this.L$2 = ref$BooleanRef;
                                    this.L$3 = ref$BooleanRef2;
                                    this.L$0 = obj2;
                                    this.L$4 = syncUtils;
                                    this.L$5 = obj3;
                                    this.L$9 = r9;
                                    this.L$10 = it4;
                                    this.L$11 = r1;
                                    this.L$6 = null;
                                    this.label = (byte) 5;
                                    it = it4;
                                    list15 = r9;
                                    if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    unit2 = unit;
                                    list14 = null;
                                    it4 = it;
                                    r9 = list15;
                                    if (!it4.hasNext()) {
                                        unit = unit2;
                                        ConnectionPool connectionPool6 = Timber.Forest;
                                        r9.size();
                                        connectionPool6.getClass();
                                        ConnectionPool.d(new Object[0]);
                                        ref$BooleanRef4 = ref$BooleanRef2;
                                        ref$BooleanRef3 = ref$BooleanRef;
                                        linkedHashSet2 = set4;
                                        obj4 = obj3;
                                        objM1522withRetryBWLJW6A = obj2;
                                        if (Result.m1866exceptionOrNullimpl(obj4) != null) {
                                            ConnectionPool.e$1(new Object[0]);
                                        }
                                        if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                                            Timber.Forest.getClass();
                                            ConnectionPool.e$1(new Object[0]);
                                        }
                                        SyncUtils$executeSyncEpisodesForLater$2$1 syncUtils$executeSyncEpisodesForLater$2$12222 = new SyncUtils$executeSyncEpisodesForLater$2$1((byte) 3);
                                        this.L$7 = linkedHashSet2;
                                        this.L$2 = ref$BooleanRef3;
                                        this.L$3 = ref$BooleanRef4;
                                        this.L$0 = null;
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.L$11 = null;
                                        this.L$6 = null;
                                        this.label = (byte) 6;
                                        objM1522withRetryBWLJW6A2 = syncUtils3.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeSyncEpisodesForLater$2$12222, this);
                                        if (objM1522withRetryBWLJW6A2 == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                        if (!Result.m1867isSuccessimpl(objM1522withRetryBWLJW6A2)) {
                                            i4 = 0;
                                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                                            }
                                            if (ref$BooleanRef3.element) {
                                            }
                                            return unit;
                                        }
                                        obj5 = ((Result) objM1522withRetryBWLJW6A2).value;
                                        Timber.Forest.getClass();
                                        ConnectionPool.d(new Object[0]);
                                        if (!Result.m1867isSuccessimpl(obj5)) {
                                            i4 = 0;
                                            if (Result.m1866exceptionOrNullimpl(obj5) != null) {
                                            }
                                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                                            }
                                            if (ref$BooleanRef3.element) {
                                                Flow flowSubscribedPodcasts = syncUtils3.database.subscribedPodcasts();
                                                this.L$7 = linkedHashSet2;
                                                this.L$2 = null;
                                                this.L$3 = null;
                                                this.L$0 = null;
                                                this.L$4 = null;
                                                this.L$5 = null;
                                                this.L$9 = null;
                                                this.L$10 = null;
                                                this.L$11 = null;
                                                this.L$6 = null;
                                                this.L$8 = null;
                                                this.label = (byte) 10;
                                                objFirst = StateFlowKt.first(flowSubscribedPodcasts, this);
                                                if (objFirst == coroutineSingletons) {
                                                }
                                                ArrayList arrayList6 = new ArrayList();
                                                while (r1.hasNext()) {
                                                }
                                                ConnectionPool connectionPool7 = Timber.Forest;
                                                arrayList6.size();
                                                connectionPool7.getClass();
                                                ConnectionPool.d(new Object[0]);
                                                it3 = arrayList6.iterator();
                                                if (it3.hasNext()) {
                                                }
                                            }
                                            return unit;
                                        }
                                        try {
                                            List list29 = ((LibraryPage) obj5).items;
                                            ArrayList arrayList7 = new ArrayList();
                                            for (Object obj16 : list29) {
                                                if (obj16 instanceof PodcastItem) {
                                                    arrayList7.add(obj16);
                                                }
                                            }
                                            ref$BooleanRef4.element = true;
                                            ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList7, 10));
                                            int size4 = arrayList7.size();
                                            int i9 = 0;
                                            while (i9 < size4) {
                                                Object obj17 = arrayList7.get(i9);
                                                i9++;
                                                arrayList8.add(((PodcastItem) obj17).getId());
                                            }
                                            linkedHashSet2.addAll(arrayList8);
                                            ConnectionPool connectionPool8 = Timber.Forest;
                                            arrayList7.size();
                                            connectionPool8.getClass();
                                            ConnectionPool.d(new Object[0]);
                                            Iterator it7 = arrayList7.iterator();
                                            ref$BooleanRef5 = ref$BooleanRef4;
                                            ref$BooleanRef6 = ref$BooleanRef3;
                                            r1 = arrayList7;
                                            set5 = linkedHashSet2;
                                            it2 = it7;
                                            r92 = objM1522withRetryBWLJW6A2;
                                            obj6 = obj5;
                                            syncUtils2 = syncUtils3;
                                        } catch (Exception unused8) {
                                            i4 = 0;
                                            Timber.Forest.getClass();
                                            ConnectionPool.e$1(new Object[0]);
                                            if (Result.m1866exceptionOrNullimpl(obj5) != null) {
                                            }
                                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                                            }
                                            if (ref$BooleanRef3.element) {
                                            }
                                            return unit;
                                        }
                                        if (it2.hasNext()) {
                                            it4 = (PodcastItem) it2.next();
                                            try {
                                            } catch (Exception unused9) {
                                                ConnectionPool connectionPool9 = Timber.Forest;
                                                it4.getId();
                                                connectionPool9.getClass();
                                                ConnectionPool.e$1(new Object[0]);
                                                list16 = r1;
                                                obj7 = r92;
                                                i5 = 0;
                                                r1 = list16;
                                                r92 = obj7;
                                                if (it2.hasNext()) {
                                                }
                                            }
                                            Flow flowPodcast2 = syncUtils2.database.podcast(it4.getId());
                                            this.L$7 = set5;
                                            this.L$2 = ref$BooleanRef6;
                                            this.L$3 = ref$BooleanRef5;
                                            this.L$0 = r92;
                                            this.L$4 = syncUtils2;
                                            this.L$5 = obj6;
                                            this.L$9 = null;
                                            this.L$10 = it2;
                                            this.L$11 = it4;
                                            this.L$6 = r1;
                                            this.L$8 = null;
                                            this.label = (byte) 7;
                                            objFirstOrNull2 = StateFlowKt.firstOrNull(flowPodcast2, this);
                                            r1 = r1;
                                            it4 = it4;
                                            r92 = r92;
                                            if (objFirstOrNull2 == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                            PodcastEntity podcastEntity3 = (PodcastEntity) objFirstOrNull2;
                                            ConnectionPool connectionPool10 = Timber.Forest;
                                            it4.getId();
                                            Object[] objArr = new Object[i5];
                                            connectionPool10.getClass();
                                            ConnectionPool.d(objArr);
                                            musicDatabase2 = syncUtils2.database;
                                            Set set10 = set5;
                                            syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$12 = new SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1(podcastEntity3, it4, null, (byte) 1);
                                            this.L$7 = set10;
                                            this.L$2 = ref$BooleanRef6;
                                            this.L$3 = ref$BooleanRef5;
                                            this.L$0 = r92;
                                            this.L$4 = syncUtils2;
                                            this.L$5 = obj6;
                                            this.L$9 = null;
                                            this.L$10 = it2;
                                            this.L$11 = it4;
                                            this.L$6 = null;
                                            this.L$8 = r1;
                                            this.label = (byte) 8;
                                            if (musicDatabase2.withTransaction(syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$12, this) != coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                            set5 = set10;
                                            r1 = r1;
                                            it4 = it4;
                                            r92 = r92;
                                            this.L$7 = set5;
                                            this.L$2 = ref$BooleanRef6;
                                            this.L$3 = ref$BooleanRef5;
                                            this.L$0 = r92;
                                            this.L$4 = syncUtils2;
                                            this.L$5 = obj6;
                                            this.L$9 = null;
                                            this.L$10 = it2;
                                            this.L$11 = it4;
                                            this.L$6 = null;
                                            this.L$8 = r1;
                                            this.label = (byte) 9;
                                            list16 = r1;
                                            obj7 = r92;
                                            if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                            i5 = 0;
                                            r1 = list16;
                                            r92 = obj7;
                                            if (it2.hasNext()) {
                                                ConnectionPool connectionPool11 = Timber.Forest;
                                                r1.size();
                                                connectionPool11.getClass();
                                                ConnectionPool.d(new Object[0]);
                                                obj5 = obj6;
                                                objM1522withRetryBWLJW6A2 = r92;
                                                linkedHashSet2 = set5;
                                                ref$BooleanRef4 = ref$BooleanRef5;
                                                ref$BooleanRef3 = ref$BooleanRef6;
                                                i4 = 0;
                                                if (Result.m1866exceptionOrNullimpl(obj5) != null) {
                                                    ConnectionPool.e$1(new Object[i4]);
                                                }
                                                if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                                                    Timber.Forest.getClass();
                                                    ConnectionPool.e$1(new Object[i4]);
                                                }
                                                if (ref$BooleanRef3.element && ref$BooleanRef4.element) {
                                                    Flow flowSubscribedPodcasts2 = syncUtils3.database.subscribedPodcasts();
                                                    this.L$7 = linkedHashSet2;
                                                    this.L$2 = null;
                                                    this.L$3 = null;
                                                    this.L$0 = null;
                                                    this.L$4 = null;
                                                    this.L$5 = null;
                                                    this.L$9 = null;
                                                    this.L$10 = null;
                                                    this.L$11 = null;
                                                    this.L$6 = null;
                                                    this.L$8 = null;
                                                    this.label = (byte) 10;
                                                    objFirst = StateFlowKt.first(flowSubscribedPodcasts2, this);
                                                    if (objFirst == coroutineSingletons) {
                                                        return coroutineSingletons;
                                                    }
                                                    ArrayList arrayList62 = new ArrayList();
                                                    for (Object obj18 : (List) objFirst) {
                                                        if (!linkedHashSet2.contains(((PodcastEntity) obj18).id)) {
                                                            arrayList62.add(obj18);
                                                        }
                                                    }
                                                    ConnectionPool connectionPool72 = Timber.Forest;
                                                    arrayList62.size();
                                                    connectionPool72.getClass();
                                                    ConnectionPool.d(new Object[0]);
                                                    it3 = arrayList62.iterator();
                                                    if (it3.hasNext()) {
                                                        podcastEntity = (PodcastEntity) it3.next();
                                                        MusicDatabase musicDatabase3 = syncUtils3.database;
                                                        InterruptibleKt$runInterruptible$2 interruptibleKt$runInterruptible$2 = new InterruptibleKt$runInterruptible$2(podcastEntity, null, (byte) 16);
                                                        this.L$7 = null;
                                                        this.L$2 = null;
                                                        this.L$3 = null;
                                                        this.L$0 = null;
                                                        this.L$4 = null;
                                                        this.L$5 = syncUtils3;
                                                        this.L$9 = it3;
                                                        this.L$10 = podcastEntity;
                                                        this.label = (byte) 11;
                                                        if (musicDatabase3.withTransaction(interruptibleKt$runInterruptible$2, this) == coroutineSingletons) {
                                                            return coroutineSingletons;
                                                        }
                                                        ConnectionPool connectionPool12 = Timber.Forest;
                                                        String str3 = podcastEntity.id;
                                                        connectionPool12.getClass();
                                                        ConnectionPool.d(new Object[0]);
                                                        if (it3.hasNext()) {
                                                        }
                                                    }
                                                }
                                                return unit;
                                            }
                                        }
                                    }
                                }
                            } else {
                                unit = unit2;
                                if (Result.m1866exceptionOrNullimpl(obj4) != null) {
                                }
                                if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A) != null) {
                                }
                                SyncUtils$executeSyncEpisodesForLater$2$1 syncUtils$executeSyncEpisodesForLater$2$122222 = new SyncUtils$executeSyncEpisodesForLater$2$1((byte) 3);
                                this.L$7 = linkedHashSet2;
                                this.L$2 = ref$BooleanRef3;
                                this.L$3 = ref$BooleanRef4;
                                this.L$0 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.L$9 = null;
                                this.L$10 = null;
                                this.L$11 = null;
                                this.L$6 = null;
                                this.label = (byte) 6;
                                objM1522withRetryBWLJW6A2 = syncUtils3.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeSyncEpisodesForLater$2$122222, this);
                                if (objM1522withRetryBWLJW6A2 == coroutineSingletons) {
                                }
                                if (!Result.m1867isSuccessimpl(objM1522withRetryBWLJW6A2)) {
                                }
                            }
                        }
                    case 1:
                        z = false;
                        ResultKt.throwOnFailure(obj);
                        objIsLoggedIn = obj;
                        if (((Boolean) objIsLoggedIn).booleanValue()) {
                        }
                        break;
                    case 2:
                        r18 = 0;
                        ref$BooleanRef4 = (Ref$BooleanRef) this.L$3;
                        ref$BooleanRef3 = (Ref$BooleanRef) this.L$2;
                        linkedHashSet2 = this.L$7;
                        ResultKt.throwOnFailure(obj);
                        objM1522withRetryBWLJW6A = ((Result) obj).value;
                        if (Result.m1867isSuccessimpl(objM1522withRetryBWLJW6A)) {
                        }
                        break;
                    case 3:
                        PodcastItem podcastItem = (PodcastItem) this.L$11;
                        Iterator it8 = (Iterator) this.L$10;
                        List list30 = (List) this.L$9;
                        obj3 = this.L$5;
                        syncUtils = (SyncUtils) this.L$4;
                        obj2 = this.L$0;
                        ref$BooleanRef2 = (Ref$BooleanRef) this.L$3;
                        ref$BooleanRef = (Ref$BooleanRef) this.L$2;
                        set4 = this.L$7;
                        ResultKt.throwOnFailure(obj);
                        objFirstOrNull = obj;
                        r1 = podcastItem;
                        it4 = it8;
                        r9 = list30;
                        PodcastEntity podcastEntity22 = (PodcastEntity) objFirstOrNull;
                        ConnectionPool connectionPool52 = Timber.Forest;
                        r1.getId();
                        Set set92 = set4;
                        connectionPool52.getClass();
                        ConnectionPool.d(new Object[0]);
                        musicDatabase = syncUtils.database;
                        unit = unit2;
                        syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1 = new SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1(podcastEntity22, r1, null, i5 == true ? (byte) 1 : (byte) 0);
                        this.L$7 = set92;
                        this.L$2 = ref$BooleanRef;
                        this.L$3 = ref$BooleanRef2;
                        this.L$0 = obj2;
                        this.L$4 = syncUtils;
                        this.L$5 = obj3;
                        this.L$9 = r9;
                        this.L$10 = it4;
                        this.L$11 = r1;
                        this.L$6 = null;
                        this.label = (byte) 4;
                        if (musicDatabase.withTransaction(syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1, this) != coroutineSingletons) {
                        }
                        break;
                    case 4:
                        PodcastItem podcastItem2 = (PodcastItem) this.L$11;
                        Iterator it9 = (Iterator) this.L$10;
                        List list31 = (List) this.L$9;
                        obj3 = this.L$5;
                        syncUtils = (SyncUtils) this.L$4;
                        obj2 = this.L$0;
                        ref$BooleanRef2 = (Ref$BooleanRef) this.L$3;
                        ref$BooleanRef = (Ref$BooleanRef) this.L$2;
                        set4 = this.L$7;
                        ResultKt.throwOnFailure(obj);
                        unit = unit2;
                        r1 = podcastItem2;
                        it4 = it9;
                        r9 = list31;
                        this.L$7 = set4;
                        this.L$2 = ref$BooleanRef;
                        this.L$3 = ref$BooleanRef2;
                        this.L$0 = obj2;
                        this.L$4 = syncUtils;
                        this.L$5 = obj3;
                        this.L$9 = r9;
                        this.L$10 = it4;
                        this.L$11 = r1;
                        this.L$6 = null;
                        this.label = (byte) 5;
                        it = it4;
                        list15 = r9;
                        if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                        }
                        unit2 = unit;
                        list14 = null;
                        it4 = it;
                        r9 = list15;
                        if (!it4.hasNext()) {
                        }
                        break;
                    case 5:
                        Iterator it10 = (Iterator) this.L$10;
                        List list32 = (List) this.L$9;
                        obj3 = this.L$5;
                        syncUtils = (SyncUtils) this.L$4;
                        obj2 = this.L$0;
                        ref$BooleanRef2 = (Ref$BooleanRef) this.L$3;
                        ref$BooleanRef = (Ref$BooleanRef) this.L$2;
                        set4 = this.L$7;
                        ResultKt.throwOnFailure(obj);
                        unit = unit2;
                        it = it10;
                        list15 = list32;
                        unit2 = unit;
                        list14 = null;
                        it4 = it;
                        r9 = list15;
                        if (!it4.hasNext()) {
                        }
                        break;
                    case 6:
                        ref$BooleanRef4 = (Ref$BooleanRef) this.L$3;
                        ref$BooleanRef3 = (Ref$BooleanRef) this.L$2;
                        linkedHashSet2 = this.L$7;
                        ResultKt.throwOnFailure(obj);
                        objM1522withRetryBWLJW6A2 = ((Result) obj).value;
                        unit = unit2;
                        if (!Result.m1867isSuccessimpl(objM1522withRetryBWLJW6A2)) {
                        }
                        break;
                    case 7:
                        List list33 = this.L$6;
                        PodcastItem podcastItem3 = (PodcastItem) this.L$11;
                        it2 = (Iterator) this.L$10;
                        obj6 = this.L$5;
                        syncUtils2 = (SyncUtils) this.L$4;
                        Object obj19 = this.L$0;
                        ref$BooleanRef5 = (Ref$BooleanRef) this.L$3;
                        ref$BooleanRef6 = (Ref$BooleanRef) this.L$2;
                        set5 = this.L$7;
                        ResultKt.throwOnFailure(obj);
                        objFirstOrNull2 = obj;
                        unit = unit2;
                        r1 = list33;
                        it4 = podcastItem3;
                        r92 = obj19;
                        PodcastEntity podcastEntity32 = (PodcastEntity) objFirstOrNull2;
                        ConnectionPool connectionPool102 = Timber.Forest;
                        it4.getId();
                        Object[] objArr2 = new Object[i5];
                        connectionPool102.getClass();
                        ConnectionPool.d(objArr2);
                        musicDatabase2 = syncUtils2.database;
                        Set set102 = set5;
                        syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$12 = new SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1(podcastEntity32, it4, null, (byte) 1);
                        this.L$7 = set102;
                        this.L$2 = ref$BooleanRef6;
                        this.L$3 = ref$BooleanRef5;
                        this.L$0 = r92;
                        this.L$4 = syncUtils2;
                        this.L$5 = obj6;
                        this.L$9 = null;
                        this.L$10 = it2;
                        this.L$11 = it4;
                        this.L$6 = null;
                        this.L$8 = r1;
                        this.label = (byte) 8;
                        if (musicDatabase2.withTransaction(syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$12, this) != coroutineSingletons) {
                        }
                        break;
                    case 8:
                        List list34 = this.L$8;
                        PodcastItem podcastItem4 = (PodcastItem) this.L$11;
                        it2 = (Iterator) this.L$10;
                        obj6 = this.L$5;
                        syncUtils2 = (SyncUtils) this.L$4;
                        Object obj20 = this.L$0;
                        ref$BooleanRef5 = (Ref$BooleanRef) this.L$3;
                        ref$BooleanRef6 = (Ref$BooleanRef) this.L$2;
                        set5 = this.L$7;
                        ResultKt.throwOnFailure(obj);
                        unit = unit2;
                        r1 = list34;
                        it4 = podcastItem4;
                        r92 = obj20;
                        this.L$7 = set5;
                        this.L$2 = ref$BooleanRef6;
                        this.L$3 = ref$BooleanRef5;
                        this.L$0 = r92;
                        this.L$4 = syncUtils2;
                        this.L$5 = obj6;
                        this.L$9 = null;
                        this.L$10 = it2;
                        this.L$11 = it4;
                        this.L$6 = null;
                        this.L$8 = r1;
                        this.label = (byte) 9;
                        list16 = r1;
                        obj7 = r92;
                        if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                        }
                        i5 = 0;
                        r1 = list16;
                        r92 = obj7;
                        if (it2.hasNext()) {
                        }
                        break;
                    case 9:
                        List list35 = this.L$8;
                        it2 = (Iterator) this.L$10;
                        obj6 = this.L$5;
                        syncUtils2 = (SyncUtils) this.L$4;
                        Object obj21 = this.L$0;
                        ref$BooleanRef5 = (Ref$BooleanRef) this.L$3;
                        ref$BooleanRef6 = (Ref$BooleanRef) this.L$2;
                        set5 = this.L$7;
                        ResultKt.throwOnFailure(obj);
                        unit = unit2;
                        list16 = list35;
                        obj7 = obj21;
                        i5 = 0;
                        r1 = list16;
                        r92 = obj7;
                        if (it2.hasNext()) {
                        }
                        break;
                    case 10:
                        Set set11 = this.L$7;
                        try {
                            ResultKt.throwOnFailure(obj);
                            linkedHashSet2 = set11;
                            unit = unit2;
                            objFirst = obj;
                            ArrayList arrayList622 = new ArrayList();
                            while (r1.hasNext()) {
                            }
                            ConnectionPool connectionPool722 = Timber.Forest;
                            arrayList622.size();
                            connectionPool722.getClass();
                            ConnectionPool.d(new Object[0]);
                            it3 = arrayList622.iterator();
                            if (it3.hasNext()) {
                            }
                        } catch (Exception unused10) {
                            unit = unit2;
                            Timber.Forest.getClass();
                            ConnectionPool.e$1(new Object[0]);
                            return unit;
                        }
                        return unit;
                    case 11:
                        podcastEntity = (PodcastEntity) this.L$10;
                        it3 = (Iterator) this.L$9;
                        syncUtils3 = (SyncUtils) this.L$5;
                        Set set12 = this.L$7;
                        try {
                            ResultKt.throwOnFailure(obj);
                            unit = unit2;
                        } catch (Exception unused11) {
                            unit = unit2;
                            ConnectionPool connectionPool13 = Timber.Forest;
                            String str4 = podcastEntity.id;
                            connectionPool13.getClass();
                            ConnectionPool.e$1(new Object[0]);
                            if (it3.hasNext()) {
                            }
                            return unit;
                        }
                        ConnectionPool connectionPool122 = Timber.Forest;
                        String str32 = podcastEntity.id;
                        connectionPool122.getClass();
                        ConnectionPool.d(new Object[0]);
                        if (it3.hasNext()) {
                        }
                        return unit;
                    default:
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
        }
    }
}
