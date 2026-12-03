package com.metrolist.music.utils;

import com.metrolist.innertube.YouTube;
import com.metrolist.innertube.models.AlbumItem;
import com.metrolist.innertube.models.PlaylistItem;
import com.metrolist.innertube.models.WatchEndpoint;
import com.metrolist.innertube.pages.AlbumPage;
import com.metrolist.innertube.pages.LibraryPage;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.AlbumEntity;
import com.metrolist.music.db.entities.PlaylistEntity;
import com.metrolist.music.discord.DiscordRpcManager;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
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
import kotlin.text.MatcherMatchResult;
import kotlin.text.RegexKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SyncUtils$executeSyncSavedPlaylists$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public Object L$0;
    public SyncUtils L$1;
    public Object L$10;
    public List L$11;
    public Object L$3;
    public Set L$5;
    public List L$6;
    public Iterator L$7;
    public Object L$8;
    public byte label;
    public final /* synthetic */ SyncUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SyncUtils$executeSyncSavedPlaylists$2(SyncUtils syncUtils, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = syncUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        SyncUtils syncUtils = this.this$0;
        switch (b) {
            case 0:
                return new SyncUtils$executeSyncSavedPlaylists$2(syncUtils, continuation, (byte) 0);
            default:
                return new SyncUtils$executeSyncSavedPlaylists$2(syncUtils, continuation, (byte) 1);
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
        return ((SyncUtils$executeSyncSavedPlaylists$2) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(25:(1:338)|277|278|344|279|(1:281)|282|283|327|284|(0)|293|294|358|295|296|362|297|298|331|299|(0)|302|231|(2:306|307)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(25:338|277|278|344|279|(1:281)|282|283|327|284|(0)|293|294|358|295|296|362|297|298|331|299|(0)|302|231|(2:306|307)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x072d, code lost:
    
        r0 = r0;
        r1 = r1;
        r2 = r2;
        r3 = r3;
        r4 = r4;
        r6 = r6;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x072e, code lost:
    
        r0 = r0;
        r1 = r1;
        r2 = r2;
        r3 = r3;
        r4 = r4;
        r6 = r6;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0731, code lost:
    
        r0 = r0;
        r1 = r1;
        r2 = r2;
        r3 = r3;
        r4 = r4;
        r6 = r6;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0767, code lost:
    
        r0 = r0;
        r1 = r1;
        r2 = r2;
        r3 = r3;
        r4 = r4;
        r6 = r6;
        r9 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02ad A[Catch: Exception -> 0x02bc, TryCatch #15 {Exception -> 0x02bc, blocks: (B:94:0x027a, B:96:0x027e, B:99:0x02a9, B:101:0x02ad, B:103:0x02c2, B:105:0x02c8), top: B:354:0x027a }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02c8 A[Catch: Exception -> 0x02bc, TRY_LEAVE, TryCatch #15 {Exception -> 0x02bc, blocks: (B:94:0x027a, B:96:0x027e, B:99:0x02a9, B:101:0x02ad, B:103:0x02c2, B:105:0x02c8), top: B:354:0x027a }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02d1 A[Catch: Exception -> 0x0300, TRY_ENTER, TryCatch #13 {Exception -> 0x0300, blocks: (B:8:0x0039, B:85:0x022b, B:88:0x024e, B:90:0x0252, B:110:0x02e3, B:107:0x02d1, B:109:0x02d5, B:15:0x0075, B:18:0x0098), top: B:350:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0311 A[Catch: Exception -> 0x030f, TRY_LEAVE, TryCatch #0 {Exception -> 0x030f, blocks: (B:82:0x021f, B:84:0x0225, B:115:0x0311, B:113:0x0300), top: B:325:0x0300 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0568 A[Catch: Exception -> 0x0580, TryCatch #12 {Exception -> 0x0580, blocks: (B:206:0x0556, B:208:0x0568, B:210:0x057c, B:212:0x0583, B:214:0x058f, B:217:0x059d, B:218:0x05a1), top: B:348:0x0556 }] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x058f A[Catch: Exception -> 0x0580, TryCatch #12 {Exception -> 0x0580, blocks: (B:206:0x0556, B:208:0x0568, B:210:0x057c, B:212:0x0583, B:214:0x058f, B:217:0x059d, B:218:0x05a1), top: B:348:0x0556 }] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0600 A[Catch: Exception -> 0x05f1, TRY_LEAVE, TryCatch #11 {Exception -> 0x05f1, blocks: (B:231:0x05fa, B:233:0x0600, B:305:0x076b, B:306:0x0779, B:220:0x05a9, B:222:0x05af, B:228:0x05e3, B:230:0x05f5), top: B:346:0x05af }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0779 A[Catch: Exception -> 0x05f1, TRY_LEAVE, TryCatch #11 {Exception -> 0x05f1, blocks: (B:231:0x05fa, B:233:0x0600, B:305:0x076b, B:306:0x0779, B:220:0x05a9, B:222:0x05af, B:228:0x05e3, B:230:0x05f5), top: B:346:0x05af }] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x079d  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x05af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ac A[Catch: Exception -> 0x0323, TryCatch #22 {Exception -> 0x0323, blocks: (B:25:0x00cb, B:60:0x019b, B:61:0x01a6, B:63:0x01ac, B:65:0x01bb, B:66:0x01bf), top: B:366:0x00cb }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d0 A[Catch: Exception -> 0x0216, TRY_LEAVE, TryCatch #6 {Exception -> 0x0216, blocks: (B:68:0x01ca, B:70:0x01d0, B:80:0x0218), top: B:336:0x01ca }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0225 A[Catch: Exception -> 0x030f, TRY_LEAVE, TryCatch #0 {Exception -> 0x030f, blocks: (B:82:0x021f, B:84:0x0225, B:115:0x0311, B:113:0x0300), top: B:325:0x0300 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0252 A[Catch: Exception -> 0x0300, TRY_LEAVE, TryCatch #13 {Exception -> 0x0300, blocks: (B:8:0x0039, B:85:0x022b, B:88:0x024e, B:90:0x0252, B:110:0x02e3, B:107:0x02d1, B:109:0x02d5, B:15:0x0075, B:18:0x0098), top: B:350:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x027e A[Catch: Exception -> 0x02bc, TryCatch #15 {Exception -> 0x02bc, blocks: (B:94:0x027a, B:96:0x027e, B:99:0x02a9, B:101:0x02ad, B:103:0x02c2, B:105:0x02c8), top: B:354:0x027a }] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v34, types: [com.metrolist.music.utils.SyncUtils] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r0v69 */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v121 */
    /* JADX WARN: Type inference failed for: r1v124 */
    /* JADX WARN: Type inference failed for: r1v139 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r1v76, types: [com.metrolist.innertube.models.AlbumItem] */
    /* JADX WARN: Type inference failed for: r1v85 */
    /* JADX WARN: Type inference failed for: r1v91, types: [com.metrolist.innertube.models.AlbumItem, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v110 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v51, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v100 */
    /* JADX WARN: Type inference failed for: r3v101 */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v103 */
    /* JADX WARN: Type inference failed for: r3v104 */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v36, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v55, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v83 */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v97 */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r3v99 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v50, types: [com.metrolist.music.utils.SyncUtils] */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r4v77 */
    /* JADX WARN: Type inference failed for: r4v78 */
    /* JADX WARN: Type inference failed for: r4v86 */
    /* JADX WARN: Type inference failed for: r4v87 */
    /* JADX WARN: Type inference failed for: r4v88 */
    /* JADX WARN: Type inference failed for: r4v89 */
    /* JADX WARN: Type inference failed for: r4v90 */
    /* JADX WARN: Type inference failed for: r4v91 */
    /* JADX WARN: Type inference failed for: r4v92 */
    /* JADX WARN: Type inference failed for: r4v93 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v63 */
    /* JADX WARN: Type inference failed for: r6v64 */
    /* JADX WARN: Type inference failed for: r6v65 */
    /* JADX WARN: Type inference failed for: r6v66 */
    /* JADX WARN: Type inference failed for: r6v67 */
    /* JADX WARN: Type inference failed for: r6v68 */
    /* JADX WARN: Type inference failed for: r6v69 */
    /* JADX WARN: Type inference failed for: r6v7, types: [com.metrolist.music.utils.SyncUtils] */
    /* JADX WARN: Type inference failed for: r6v70 */
    /* JADX WARN: Type inference failed for: r6v8, types: [com.metrolist.music.utils.SyncUtils] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v52 */
    /* JADX WARN: Type inference failed for: r9v53 */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r9v57 */
    /* JADX WARN: Type inference failed for: r9v67 */
    /* JADX WARN: Type inference failed for: r9v83 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:111:0x02fd -> B:82:0x021f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:113:0x0300 -> B:82:0x021f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:300:0x075d -> B:302:0x0760). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:305:0x076b -> B:302:0x0760). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0210 -> B:336:0x01ca). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        Object obj2;
        ?? r4;
        Object obj3;
        Object obj4;
        Object obj5;
        byte b;
        byte b2;
        Iterator it;
        Object obj6;
        Object obj7;
        SyncUtils syncUtils;
        Object obj8;
        List list;
        Iterator it2;
        PlaylistItem playlistItem;
        Object obj9;
        Object obj10;
        ?? r6;
        ?? r42;
        ?? r3;
        Iterator it3;
        PlaylistItem playlistItem2;
        Object obj11;
        ?? r62;
        ?? r32;
        Iterator it4;
        ?? r0;
        Object next;
        String str;
        Integer intOrNull;
        Object obj12;
        SyncUtils syncUtils2;
        Object obj13;
        List list2;
        Iterator it5;
        Object obj14;
        Object objIsLoggedIn;
        Object objM1522withRetryBWLJW6A;
        Object obj15;
        Object obj16;
        ArrayList arrayList;
        Set set;
        Object objPlaylistEntitiesByNameAsc;
        SyncUtils syncUtils3;
        List list3;
        Object obj17;
        ?? mutableList;
        int size;
        int i2;
        int size2;
        int i3;
        SyncUtils syncUtils4;
        Iterator it6;
        PlaylistEntity playlistEntity;
        int i4;
        Object objM1522withRetryBWLJW6A2;
        Object obj18;
        Object obj19;
        Object obj20;
        SyncUtils syncUtils5;
        Object obj21;
        Iterator it7;
        AlbumItem albumItem;
        List list4;
        Object obj22;
        SyncUtils syncUtils6;
        Object obj23;
        Iterator it8;
        AlbumItem albumItem2;
        List list5;
        Object obj24;
        Throwable thM1866exceptionOrNullimpl;
        Object obj25;
        Object objAlbumEntity;
        AlbumEntity albumEntity;
        Object obj26;
        Object objAlbumEntity2;
        SyncUtils syncUtils7;
        Object obj27;
        Iterator it9;
        AlbumItem albumItem3;
        List list6;
        AlbumEntity albumEntity2;
        Object objIsLoggedIn2;
        byte b3;
        int i5;
        List listReversed;
        Set set2;
        Object objUploadedAlbumEntitiesByNameAsc;
        Set set3;
        SyncUtils syncUtils8;
        List list7;
        Iterator it10;
        Object obj28;
        SyncUtils syncUtils9;
        Object obj29;
        Object obj30;
        AlbumEntity albumEntity3;
        List list8;
        List list9;
        byte b4 = this.$r8$classId;
        ?? r9 = 3;
        ?? r92 = 3;
        ?? r1 = 2;
        ?? r12 = 2;
        ?? r2 = "call to 'resume' before 'invoke' with coroutine";
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = 1;
        Unit unit = Unit.INSTANCE;
        ?? r33 = 4;
        byte b5 = 10;
        ?? r43 = 10;
        ?? r44 = 10;
        byte b6 = 5;
        Continuation continuation = null;
        switch (b4) {
            case 0:
                byte b7 = 4;
                byte b8 = this.label;
                SyncUtils syncUtils10 = this.this$0;
                try {
                } catch (Exception unused) {
                    obj6 = syncUtils10;
                    it = r2;
                    b2 = b8;
                    b = b7;
                    obj11 = obj6;
                    playlistItem2 = r1;
                    it3 = it;
                    r3 = b2;
                    r42 = b5;
                    r6 = b;
                    obj10 = r9;
                    ConnectionPool connectionPool = Timber.Forest;
                    String str2 = playlistItem2.title;
                    connectionPool.getClass();
                    ConnectionPool.e$1(new Object[0]);
                    obj14 = obj11;
                    it5 = it3;
                    list2 = r3;
                    obj13 = r42;
                    syncUtils2 = r6;
                    obj12 = obj10;
                    r0 = obj14;
                    it4 = it5;
                    r32 = list2;
                    r4 = obj13;
                    r62 = syncUtils2;
                    obj2 = obj12;
                    if (!it4.hasNext()) {
                    }
                }
                switch (b8) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.label = (byte) 1;
                        int i7 = SyncUtils.$r8$clinit;
                        objIsLoggedIn = syncUtils10.isLoggedIn(this);
                        if (objIsLoggedIn == coroutineSingletons) {
                        }
                        if (((Boolean) objIsLoggedIn).booleanValue()) {
                            Timber.Forest.getClass();
                            ConnectionPool.w(new Object[0]);
                        } else {
                            SyncUtils$executeSyncLikedSongs$2$1 syncUtils$executeSyncLikedSongs$2$1 = new SyncUtils$executeSyncLikedSongs$2$1(i6, continuation, b7);
                            this.label = (byte) 2;
                            int i8 = SyncUtils.$r8$clinit;
                            objM1522withRetryBWLJW6A = syncUtils10.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeSyncLikedSongs$2$1, this);
                            if (objM1522withRetryBWLJW6A == coroutineSingletons) {
                            }
                            obj15 = objM1522withRetryBWLJW6A;
                            if (obj15 instanceof Result.Failure) {
                                obj16 = ((Result) obj15).value;
                                boolean z = obj16 instanceof Result.Failure;
                                Object obj31 = obj16;
                                Object obj32 = obj15;
                                if (!z) {
                                    List list10 = ((LibraryPage) obj16).items;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj33 : list10) {
                                        if (obj33 instanceof PlaylistItem) {
                                            arrayList2.add(obj33);
                                        }
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    int size3 = arrayList2.size();
                                    int i9 = 0;
                                    while (i9 < size3) {
                                        Object obj34 = arrayList2.get(i9);
                                        i9++;
                                        PlaylistItem playlistItem3 = (PlaylistItem) obj34;
                                        if (!Intrinsics.areEqual(playlistItem3.id, "LM") && !Intrinsics.areEqual(playlistItem3.id, "SE")) {
                                            arrayList3.add(obj34);
                                        }
                                    }
                                    List listReversed2 = CollectionsKt.reversed(arrayList3);
                                    HashSet hashSet = new HashSet();
                                    arrayList = new ArrayList();
                                    for (Object obj35 : listReversed2) {
                                        if (hashSet.add(((PlaylistItem) obj35).id)) {
                                            arrayList.add(obj35);
                                        }
                                    }
                                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                    int size4 = arrayList.size();
                                    int i10 = 0;
                                    while (i10 < size4) {
                                        Object obj36 = arrayList.get(i10);
                                        i10++;
                                        arrayList4.add(((PlaylistItem) obj36).id);
                                    }
                                    set = CollectionsKt.toSet(arrayList4);
                                    this.L$0 = obj15;
                                    this.L$1 = syncUtils10;
                                    this.L$3 = obj16;
                                    this.L$5 = set;
                                    this.L$6 = arrayList;
                                    this.label = (byte) 3;
                                    int i11 = SyncUtils.$r8$clinit;
                                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                                    Object objWithContext = AwaitKt.withContext(DefaultIoScheduler.INSTANCE, new DiscordRpcManager.AnonymousClass4(syncUtils10, null, b5), this);
                                    if (objWithContext != coroutineSingletons) {
                                        objWithContext = unit;
                                    }
                                    if (objWithContext == coroutineSingletons) {
                                        break;
                                    }
                                    MusicDatabase musicDatabase = syncUtils10.database;
                                    this.L$0 = obj15;
                                    this.L$1 = syncUtils10;
                                    this.L$3 = obj16;
                                    this.L$5 = set;
                                    this.L$6 = arrayList;
                                    this.label = (byte) 4;
                                    objPlaylistEntitiesByNameAsc = musicDatabase.$$delegate_0.playlistEntitiesByNameAsc(this);
                                    if (objPlaylistEntitiesByNameAsc == coroutineSingletons) {
                                        Object obj37 = obj15;
                                        syncUtils3 = syncUtils10;
                                        list3 = arrayList;
                                        obj17 = obj37;
                                        r2 = obj16;
                                        try {
                                            mutableList = CollectionsKt.toMutableList((Collection) objPlaylistEntitiesByNameAsc);
                                            ArrayList arrayList5 = new ArrayList();
                                            size = mutableList.size();
                                            i2 = 0;
                                            while (i2 < size) {
                                                Object obj38 = mutableList.get(i2);
                                                i2++;
                                                if (!CollectionsKt.contains(set, ((PlaylistEntity) obj38).browseId)) {
                                                    arrayList5.add(obj38);
                                                }
                                            }
                                            ArrayList arrayList6 = new ArrayList();
                                            size2 = arrayList5.size();
                                            i3 = 0;
                                            while (i3 < size2) {
                                                Object obj39 = arrayList5.get(i3);
                                                i3++;
                                                if (((PlaylistEntity) obj39).browseId != null) {
                                                    arrayList6.add(obj39);
                                                }
                                            }
                                            obj2 = obj17;
                                            syncUtils4 = syncUtils3;
                                            r4 = r2;
                                            it6 = arrayList6.iterator();
                                            while (it6.hasNext()) {
                                                try {
                                                    playlistEntity = (PlaylistEntity) it6.next();
                                                    MusicDatabase musicDatabase2 = syncUtils4.database;
                                                    PlaylistEntity playlistEntityLocalToggleLike = playlistEntity.localToggleLike();
                                                    musicDatabase2.getClass();
                                                    musicDatabase2.$$delegate_0.update(playlistEntityLocalToggleLike);
                                                    this.L$0 = obj2;
                                                    this.L$1 = syncUtils4;
                                                    this.L$3 = r4;
                                                    this.L$5 = null;
                                                    this.L$6 = mutableList;
                                                    this.L$7 = null;
                                                    this.L$8 = it6;
                                                    this.L$10 = playlistEntity;
                                                    this.L$11 = list3;
                                                    try {
                                                        this.label = (byte) 5;
                                                    } catch (Exception unused2) {
                                                        ConnectionPool connectionPool2 = Timber.Forest;
                                                        String str3 = playlistEntity.id;
                                                        connectionPool2.getClass();
                                                        ConnectionPool.e$1(new Object[0]);
                                                    }
                                                    if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                                                        break;
                                                    }
                                                } catch (Exception unused3) {
                                                    r2 = r4;
                                                    r44 = obj2;
                                                    i = 0;
                                                    Timber.Forest.getClass();
                                                    ConnectionPool.e$1(new Object[0]);
                                                    obj5 = r2;
                                                    obj4 = r44;
                                                    obj3 = obj4;
                                                    if (Result.m1866exceptionOrNullimpl(obj5) != null) {
                                                    }
                                                    if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                                                    }
                                                    return unit;
                                                }
                                            }
                                            it4 = list3.iterator();
                                            r0 = list3;
                                            r32 = mutableList;
                                            r4 = r4;
                                            r62 = syncUtils4;
                                            obj2 = obj2;
                                            if (!it4.hasNext()) {
                                                PlaylistItem playlistItem4 = (PlaylistItem) it4.next();
                                                Iterator it11 = r32.iterator();
                                                while (true) {
                                                    if (it11.hasNext()) {
                                                        next = it11.next();
                                                        if (Intrinsics.areEqual(((PlaylistEntity) next).browseId, playlistItem4.id)) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                PlaylistEntity playlistEntity2 = (PlaylistEntity) next;
                                                if (playlistEntity2 == null) {
                                                    String str4 = playlistItem4.title;
                                                    String str5 = playlistItem4.id;
                                                    String str6 = playlistItem4.thumbnail;
                                                    boolean z2 = playlistItem4.isEditable;
                                                    LocalDateTime localDateTimeNow = LocalDateTime.now();
                                                    String str7 = playlistItem4.songCountText;
                                                    if (str7 != null) {
                                                        try {
                                                        } catch (Exception unused4) {
                                                            obj6 = r0;
                                                            r1 = playlistItem4;
                                                            it = it4;
                                                            b2 = r32;
                                                            b5 = r4;
                                                            b = r62;
                                                            r9 = obj2;
                                                            obj11 = obj6;
                                                            playlistItem2 = r1;
                                                            it3 = it;
                                                            r3 = b2;
                                                            r42 = b5;
                                                            r6 = b;
                                                            obj10 = r9;
                                                            ConnectionPool connectionPool3 = Timber.Forest;
                                                            String str22 = playlistItem2.title;
                                                            connectionPool3.getClass();
                                                            ConnectionPool.e$1(new Object[0]);
                                                            obj14 = obj11;
                                                            it5 = it3;
                                                            list2 = r3;
                                                            obj13 = r42;
                                                            syncUtils2 = r6;
                                                            obj12 = obj10;
                                                            r0 = obj14;
                                                            it4 = it5;
                                                            r32 = list2;
                                                            r4 = obj13;
                                                            r62 = syncUtils2;
                                                            obj2 = obj12;
                                                            if (!it4.hasNext()) {
                                                            }
                                                        }
                                                        Pattern patternCompile = Pattern.compile("\\d+");
                                                        patternCompile.getClass();
                                                        Matcher matcher = patternCompile.matcher(str7);
                                                        matcher.getClass();
                                                        str = str4;
                                                        MatcherMatchResult matcherMatchResultFindNext = RegexKt.findNext(matcher, 0, str7);
                                                        intOrNull = matcherMatchResultFindNext != null ? StringsKt__StringsJVMKt.toIntOrNull(10, matcherMatchResultFindNext.getValue()) : null;
                                                    } else {
                                                        str = str4;
                                                        intOrNull = null;
                                                    }
                                                    WatchEndpoint watchEndpoint = playlistItem4.playEndpoint;
                                                    String str8 = watchEndpoint != null ? watchEndpoint.params : null;
                                                    WatchEndpoint watchEndpoint2 = playlistItem4.shuffleEndpoint;
                                                    String str9 = watchEndpoint2 != null ? watchEndpoint2.params : null;
                                                    WatchEndpoint watchEndpoint3 = playlistItem4.radioEndpoint;
                                                    playlistEntity2 = new PlaylistEntity(null, str, str5, null, z2, localDateTimeNow, intOrNull, str8, str6, str9, watchEndpoint3 != null ? watchEndpoint3.params : null, 12313);
                                                    MusicDatabase musicDatabase3 = r62.database;
                                                    musicDatabase3.getClass();
                                                    musicDatabase3.$$delegate_0.insert(playlistEntity2);
                                                    r32.add(playlistEntity2);
                                                    Timber.Forest.getClass();
                                                    ConnectionPool.d(new Object[0]);
                                                } else {
                                                    MusicDatabase musicDatabase4 = r62.database;
                                                    musicDatabase4.getClass();
                                                    playlistItem4.getClass();
                                                    musicDatabase4.$$delegate_0.update(playlistEntity2, playlistItem4);
                                                    Timber.Forest.getClass();
                                                    ConnectionPool.d(new Object[0]);
                                                }
                                                String str10 = playlistEntity2.id;
                                                int i12 = SyncUtils.$r8$clinit;
                                                AtomicInteger atomicInteger = (AtomicInteger) r62.playlistsBeingModified.get(str10);
                                                if ((atomicInteger != null ? atomicInteger.get() : 0) > 0) {
                                                    String str11 = playlistItem4.title;
                                                    ConnectionPool.d(new Object[0]);
                                                    obj11 = r0;
                                                    playlistItem2 = playlistItem4;
                                                    it3 = it4;
                                                    r3 = r32;
                                                    r42 = r4;
                                                    r6 = r62;
                                                    obj10 = obj2;
                                                    this.L$0 = obj10;
                                                    this.L$1 = r6;
                                                    this.L$3 = r42;
                                                    this.L$5 = null;
                                                    this.L$6 = r3;
                                                    this.L$7 = it3;
                                                    this.L$8 = playlistItem2;
                                                    this.L$10 = obj11;
                                                    this.L$11 = null;
                                                    this.label = (byte) 8;
                                                    obj14 = obj11;
                                                    it5 = it3;
                                                    list2 = r3;
                                                    obj13 = r42;
                                                    syncUtils2 = r6;
                                                    obj12 = obj10;
                                                    if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                                                    }
                                                    r0 = obj14;
                                                    it4 = it5;
                                                    r32 = list2;
                                                    r4 = obj13;
                                                    r62 = syncUtils2;
                                                    obj2 = obj12;
                                                    if (!it4.hasNext()) {
                                                    }
                                                } else {
                                                    try {
                                                    } catch (Exception unused5) {
                                                        break;
                                                    }
                                                    String str12 = playlistItem4.id;
                                                    String str13 = playlistEntity2.id;
                                                    this.L$0 = obj2;
                                                    this.L$1 = r62;
                                                    this.L$3 = r4;
                                                    this.L$5 = null;
                                                    this.L$6 = r32;
                                                    this.L$7 = it4;
                                                    this.L$8 = playlistItem4;
                                                    this.L$10 = r0;
                                                    this.L$11 = null;
                                                    this.label = (byte) 6;
                                                    Object objM1521executeSyncPlaylist0E7RQCE = r62.m1521executeSyncPlaylist0E7RQCE(str12, str13, this);
                                                    obj9 = r0;
                                                    playlistItem = playlistItem4;
                                                    it2 = it4;
                                                    list = r32;
                                                    obj8 = r4;
                                                    syncUtils = r62;
                                                    obj7 = obj2;
                                                    if (objM1521executeSyncPlaylist0E7RQCE == coroutineSingletons) {
                                                        break;
                                                    }
                                                    this.L$0 = obj7;
                                                    this.L$1 = syncUtils;
                                                    this.L$3 = obj8;
                                                    this.L$5 = null;
                                                    this.L$6 = list;
                                                    this.L$7 = it2;
                                                    this.L$8 = playlistItem;
                                                    this.L$10 = obj9;
                                                    this.label = (byte) 7;
                                                    obj11 = obj9;
                                                    playlistItem2 = playlistItem;
                                                    it3 = it2;
                                                    r3 = list;
                                                    r42 = obj8;
                                                    r6 = syncUtils;
                                                    obj10 = obj7;
                                                    if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                                                    }
                                                    this.L$0 = obj10;
                                                    this.L$1 = r6;
                                                    this.L$3 = r42;
                                                    this.L$5 = null;
                                                    this.L$6 = r3;
                                                    this.L$7 = it3;
                                                    this.L$8 = playlistItem2;
                                                    this.L$10 = obj11;
                                                    this.L$11 = null;
                                                    this.label = (byte) 8;
                                                    obj14 = obj11;
                                                    it5 = it3;
                                                    list2 = r3;
                                                    obj13 = r42;
                                                    syncUtils2 = r6;
                                                    obj12 = obj10;
                                                    if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                                                    }
                                                    r0 = obj14;
                                                    it4 = it5;
                                                    r32 = list2;
                                                    r4 = obj13;
                                                    r62 = syncUtils2;
                                                    obj2 = obj12;
                                                    if (!it4.hasNext()) {
                                                        ConnectionPool connectionPool4 = Timber.Forest;
                                                        r0.size();
                                                        connectionPool4.getClass();
                                                        ConnectionPool.d(new Object[0]);
                                                        obj31 = r4;
                                                        obj32 = obj2;
                                                    }
                                                }
                                            }
                                        } catch (Exception unused6) {
                                            r44 = obj17;
                                            i = 0;
                                            Timber.Forest.getClass();
                                            ConnectionPool.e$1(new Object[0]);
                                            obj5 = r2;
                                            obj4 = r44;
                                            obj3 = obj4;
                                            if (Result.m1866exceptionOrNullimpl(obj5) != null) {
                                            }
                                            if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                                            }
                                            return unit;
                                        }
                                    }
                                }
                                i = 0;
                                obj5 = obj31;
                                obj4 = obj32;
                                obj3 = obj4;
                                if (Result.m1866exceptionOrNullimpl(obj5) != null) {
                                    Timber.Forest.getClass();
                                    ConnectionPool.e$1(new Object[i]);
                                    obj3 = obj4;
                                }
                                if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                                    Timber.Forest.getClass();
                                    ConnectionPool.e$1(new Object[i]);
                                }
                            } else {
                                i = 0;
                                obj3 = obj15;
                                if (Result.m1866exceptionOrNullimpl(obj3) != null) {
                                }
                            }
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        objIsLoggedIn = obj;
                        if (((Boolean) objIsLoggedIn).booleanValue()) {
                        }
                        break;
                    case 2:
                        ResultKt.throwOnFailure(obj);
                        objM1522withRetryBWLJW6A = ((Result) obj).value;
                        obj15 = objM1522withRetryBWLJW6A;
                        if (obj15 instanceof Result.Failure) {
                        }
                        break;
                    case 3:
                        ?? r02 = this.L$6;
                        set = this.L$5;
                        obj16 = this.L$3;
                        SyncUtils syncUtils11 = this.L$1;
                        obj15 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        arrayList = r02;
                        syncUtils10 = syncUtils11;
                        MusicDatabase musicDatabase5 = syncUtils10.database;
                        this.L$0 = obj15;
                        this.L$1 = syncUtils10;
                        this.L$3 = obj16;
                        this.L$5 = set;
                        this.L$6 = arrayList;
                        this.label = (byte) 4;
                        objPlaylistEntitiesByNameAsc = musicDatabase5.$$delegate_0.playlistEntitiesByNameAsc(this);
                        if (objPlaylistEntitiesByNameAsc == coroutineSingletons) {
                        }
                        break;
                    case 4:
                        List list11 = this.L$6;
                        set = this.L$5;
                        Object obj40 = this.L$3;
                        SyncUtils syncUtils12 = this.L$1;
                        Object obj41 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        obj17 = obj41;
                        syncUtils3 = syncUtils12;
                        objPlaylistEntitiesByNameAsc = obj;
                        list3 = list11;
                        r2 = obj40;
                        mutableList = CollectionsKt.toMutableList((Collection) objPlaylistEntitiesByNameAsc);
                        ArrayList arrayList52 = new ArrayList();
                        size = mutableList.size();
                        i2 = 0;
                        while (i2 < size) {
                        }
                        ArrayList arrayList62 = new ArrayList();
                        size2 = arrayList52.size();
                        i3 = 0;
                        while (i3 < size2) {
                        }
                        obj2 = obj17;
                        syncUtils4 = syncUtils3;
                        r4 = r2;
                        it6 = arrayList62.iterator();
                        while (it6.hasNext()) {
                        }
                        it4 = list3.iterator();
                        r0 = list3;
                        r32 = mutableList;
                        r4 = r4;
                        r62 = syncUtils4;
                        obj2 = obj2;
                        if (!it4.hasNext()) {
                        }
                        break;
                    case 5:
                        list3 = this.L$11;
                        playlistEntity = (PlaylistEntity) this.L$10;
                        it6 = (Iterator) this.L$8;
                        mutableList = this.L$6;
                        Set set4 = this.L$5;
                        r4 = this.L$3;
                        syncUtils4 = this.L$1;
                        obj2 = this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (Exception unused7) {
                            ConnectionPool connectionPool5 = Timber.Forest;
                            String str14 = playlistEntity.id;
                            connectionPool5.getClass();
                            ConnectionPool.e$1(new Object[0]);
                        }
                        while (it6.hasNext()) {
                        }
                        it4 = list3.iterator();
                        r0 = list3;
                        r32 = mutableList;
                        r4 = r4;
                        r62 = syncUtils4;
                        obj2 = obj2;
                        if (!it4.hasNext()) {
                        }
                        break;
                    case 6:
                        Object obj42 = (List) this.L$10;
                        PlaylistItem playlistItem5 = (PlaylistItem) this.L$8;
                        Iterator it12 = this.L$7;
                        List list12 = this.L$6;
                        Set set5 = this.L$5;
                        Object obj43 = this.L$3;
                        SyncUtils syncUtils13 = this.L$1;
                        Object obj44 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        Object obj45 = ((Result) obj).value;
                        obj9 = obj42;
                        playlistItem = playlistItem5;
                        it2 = it12;
                        list = list12;
                        obj8 = obj43;
                        syncUtils = syncUtils13;
                        obj7 = obj44;
                        this.L$0 = obj7;
                        this.L$1 = syncUtils;
                        this.L$3 = obj8;
                        this.L$5 = null;
                        this.L$6 = list;
                        this.L$7 = it2;
                        this.L$8 = playlistItem;
                        this.L$10 = obj9;
                        this.label = (byte) 7;
                        obj11 = obj9;
                        playlistItem2 = playlistItem;
                        it3 = it2;
                        r3 = list;
                        r42 = obj8;
                        r6 = syncUtils;
                        obj10 = obj7;
                        if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                        }
                        this.L$0 = obj10;
                        this.L$1 = r6;
                        this.L$3 = r42;
                        this.L$5 = null;
                        this.L$6 = r3;
                        this.L$7 = it3;
                        this.L$8 = playlistItem2;
                        this.L$10 = obj11;
                        this.L$11 = null;
                        this.label = (byte) 8;
                        obj14 = obj11;
                        it5 = it3;
                        list2 = r3;
                        obj13 = r42;
                        syncUtils2 = r6;
                        obj12 = obj10;
                        if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                        }
                        r0 = obj14;
                        it4 = it5;
                        r32 = list2;
                        r4 = obj13;
                        r62 = syncUtils2;
                        obj2 = obj12;
                        if (!it4.hasNext()) {
                        }
                        break;
                    case 7:
                        Object obj46 = (List) this.L$10;
                        PlaylistItem playlistItem6 = (PlaylistItem) this.L$8;
                        Iterator it13 = this.L$7;
                        List list13 = this.L$6;
                        Set set6 = this.L$5;
                        Object obj47 = this.L$3;
                        SyncUtils syncUtils14 = this.L$1;
                        Object obj48 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        obj11 = obj46;
                        playlistItem2 = playlistItem6;
                        it3 = it13;
                        r3 = list13;
                        r42 = obj47;
                        r6 = syncUtils14;
                        obj10 = obj48;
                        this.L$0 = obj10;
                        this.L$1 = r6;
                        this.L$3 = r42;
                        this.L$5 = null;
                        this.L$6 = r3;
                        this.L$7 = it3;
                        this.L$8 = playlistItem2;
                        this.L$10 = obj11;
                        this.L$11 = null;
                        this.label = (byte) 8;
                        obj14 = obj11;
                        it5 = it3;
                        list2 = r3;
                        obj13 = r42;
                        syncUtils2 = r6;
                        obj12 = obj10;
                        if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                        }
                        r0 = obj14;
                        it4 = it5;
                        r32 = list2;
                        r4 = obj13;
                        r62 = syncUtils2;
                        obj2 = obj12;
                        if (!it4.hasNext()) {
                        }
                        break;
                    case 8:
                        Object obj49 = (List) this.L$10;
                        Iterator it14 = this.L$7;
                        List list14 = this.L$6;
                        Set set7 = this.L$5;
                        Object obj50 = this.L$3;
                        SyncUtils syncUtils15 = this.L$1;
                        Object obj51 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        obj14 = obj49;
                        it5 = it14;
                        list2 = list14;
                        obj13 = obj50;
                        syncUtils2 = syncUtils15;
                        obj12 = obj51;
                        r0 = obj14;
                        it4 = it5;
                        r32 = list2;
                        r4 = obj13;
                        r62 = syncUtils2;
                        obj2 = obj12;
                        if (!it4.hasNext()) {
                        }
                        break;
                    default:
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                }
            default:
                byte b9 = this.label;
                ?? r03 = this.this$0;
                switch (b9) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.label = (byte) 1;
                        int i13 = SyncUtils.$r8$clinit;
                        objIsLoggedIn2 = r03.isLoggedIn(this);
                        if (objIsLoggedIn2 == coroutineSingletons) {
                        }
                        if (((Boolean) objIsLoggedIn2).booleanValue()) {
                            Timber.Forest.getClass();
                            ConnectionPool.w(new Object[0]);
                        } else {
                            SyncUtils$executeSyncLikedSongs$2$1 syncUtils$executeSyncLikedSongs$2$12 = new SyncUtils$executeSyncLikedSongs$2$1(i6, continuation, b6);
                            this.label = (byte) 2;
                            int i14 = SyncUtils.$r8$clinit;
                            b3 = 4;
                            i5 = 10;
                            objM1522withRetryBWLJW6A2 = r03.m1522withRetryBWLJW6A(3, 1000L, syncUtils$executeSyncLikedSongs$2$12, this);
                            if (objM1522withRetryBWLJW6A2 == coroutineSingletons) {
                            }
                            if (objM1522withRetryBWLJW6A2 instanceof Result.Failure) {
                                obj18 = ((Result) objM1522withRetryBWLJW6A2).value;
                                if (obj18 instanceof Result.Failure) {
                                    i4 = 0;
                                    if (Result.m1866exceptionOrNullimpl(obj18) != null) {
                                    }
                                    if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                                    }
                                } else {
                                    try {
                                        List list15 = ((LibraryPage) obj18).items;
                                        ArrayList arrayList7 = new ArrayList();
                                        for (Object obj52 : list15) {
                                            if (obj52 instanceof AlbumItem) {
                                                arrayList7.add(obj52);
                                            }
                                        }
                                        listReversed = CollectionsKt.reversed(arrayList7);
                                        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listReversed, i5));
                                        Iterator it15 = listReversed.iterator();
                                        while (it15.hasNext()) {
                                            arrayList8.add(((AlbumItem) it15.next()).id);
                                        }
                                        set2 = CollectionsKt.toSet(arrayList8);
                                        MusicDatabase musicDatabase6 = r03.database;
                                        this.L$0 = objM1522withRetryBWLJW6A2;
                                        this.L$1 = r03;
                                        this.L$3 = obj18;
                                        this.L$5 = set2;
                                        this.L$6 = listReversed;
                                        this.label = (byte) 3;
                                        objUploadedAlbumEntitiesByNameAsc = musicDatabase6.$$delegate_0.uploadedAlbumEntitiesByNameAsc(this);
                                    } catch (Exception unused8) {
                                        r92 = objM1522withRetryBWLJW6A2;
                                        i4 = 0;
                                        Timber.Forest.getClass();
                                        ConnectionPool.e$1(new Object[0]);
                                        obj19 = r92;
                                        objM1522withRetryBWLJW6A2 = obj19;
                                        if (Result.m1866exceptionOrNullimpl(obj18) != null) {
                                        }
                                        if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                                        }
                                        return unit;
                                    }
                                    if (objUploadedAlbumEntitiesByNameAsc != coroutineSingletons) {
                                        r92 = objM1522withRetryBWLJW6A2;
                                        set3 = set2;
                                        syncUtils8 = r03;
                                        list7 = listReversed;
                                        ArrayList arrayList9 = new ArrayList();
                                        for (Object obj53 : (List) objUploadedAlbumEntitiesByNameAsc) {
                                            if (!set3.contains(((AlbumEntity) obj53).id)) {
                                                arrayList9.add(obj53);
                                            }
                                        }
                                        Object obj54 = obj18;
                                        it10 = arrayList9.iterator();
                                        obj28 = r92;
                                        syncUtils9 = syncUtils8;
                                        obj29 = obj54;
                                        list9 = list7;
                                        while (it10.hasNext()) {
                                            try {
                                                AlbumEntity albumEntity4 = (AlbumEntity) it10.next();
                                                try {
                                                } catch (Exception unused9) {
                                                    obj30 = obj28;
                                                    albumEntity3 = albumEntity4;
                                                    list8 = list9;
                                                    try {
                                                        ConnectionPool connectionPool6 = Timber.Forest;
                                                        String str15 = albumEntity3.id;
                                                        connectionPool6.getClass();
                                                        ConnectionPool.e$1(new Object[0]);
                                                        obj28 = obj30;
                                                        list9 = list8;
                                                        while (it10.hasNext()) {
                                                        }
                                                        Iterator it16 = list9.iterator();
                                                        r33 = obj29;
                                                        r43 = syncUtils9;
                                                        r92 = obj28;
                                                        r03 = list9;
                                                        r2 = it16;
                                                        if (!r2.hasNext()) {
                                                        }
                                                    } catch (Exception unused10) {
                                                        r92 = obj30;
                                                        obj18 = obj29;
                                                        i4 = 0;
                                                        Timber.Forest.getClass();
                                                        ConnectionPool.e$1(new Object[0]);
                                                        obj19 = r92;
                                                        objM1522withRetryBWLJW6A2 = obj19;
                                                        if (Result.m1866exceptionOrNullimpl(obj18) != null) {
                                                        }
                                                        if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                                                        }
                                                        return unit;
                                                    }
                                                }
                                                MusicDatabase musicDatabase7 = syncUtils9.database;
                                                AlbumEntity albumEntity5 = albumEntity4.toggleUploaded();
                                                musicDatabase7.getClass();
                                                musicDatabase7.$$delegate_0.update(albumEntity5);
                                                this.L$0 = obj28;
                                                this.L$1 = syncUtils9;
                                                this.L$3 = obj29;
                                                this.L$5 = null;
                                                this.L$6 = null;
                                                this.L$7 = it10;
                                                this.L$8 = albumEntity4;
                                                this.L$11 = list9;
                                                this.label = b3;
                                                if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                                                    break;
                                                }
                                            } catch (Exception unused11) {
                                                r92 = obj28;
                                                obj18 = obj29;
                                                i4 = 0;
                                                Timber.Forest.getClass();
                                                ConnectionPool.e$1(new Object[0]);
                                                obj19 = r92;
                                                objM1522withRetryBWLJW6A2 = obj19;
                                                if (Result.m1866exceptionOrNullimpl(obj18) != null) {
                                                }
                                                if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                                                }
                                                return unit;
                                            }
                                        }
                                        Iterator it162 = list9.iterator();
                                        r33 = obj29;
                                        r43 = syncUtils9;
                                        r92 = obj28;
                                        r03 = list9;
                                        r2 = it162;
                                        if (!r2.hasNext()) {
                                            r12 = (AlbumItem) r2.next();
                                            MusicDatabase musicDatabase8 = r43.database;
                                            String str16 = r12.id;
                                            this.L$0 = r92;
                                            this.L$1 = r43;
                                            this.L$3 = r33;
                                            this.L$5 = null;
                                            this.L$6 = null;
                                            this.L$7 = r2;
                                            this.L$8 = r12;
                                            this.L$11 = r03;
                                            this.L$10 = null;
                                            this.label = (byte) 5;
                                            objAlbumEntity2 = musicDatabase8.$$delegate_0.albumEntity(str16, this);
                                            list6 = r03;
                                            albumItem3 = r12;
                                            it9 = r2;
                                            obj27 = r33;
                                            syncUtils7 = r43;
                                            obj26 = r92;
                                            if (objAlbumEntity2 == coroutineSingletons) {
                                                break;
                                            }
                                            albumEntity2 = (AlbumEntity) objAlbumEntity2;
                                            if (albumEntity2 != null) {
                                                YouTube youTube = YouTube.INSTANCE;
                                                String str17 = albumItem3.browseId;
                                                this.L$0 = obj26;
                                                this.L$1 = syncUtils7;
                                                this.L$3 = obj27;
                                                this.L$5 = null;
                                                this.L$6 = null;
                                                this.L$7 = it9;
                                                this.L$8 = albumItem3;
                                                this.L$11 = list6;
                                                this.label = (byte) 6;
                                                Object objM996album0E7RQCE = YouTube.INSTANCE.m996album0E7RQCE(str17, true, this);
                                                if (objM996album0E7RQCE != coroutineSingletons) {
                                                    AlbumItem albumItem4 = albumItem3;
                                                    list5 = list6;
                                                    obj24 = objM996album0E7RQCE;
                                                    syncUtils6 = syncUtils7;
                                                    obj23 = obj27;
                                                    it8 = it9;
                                                    albumItem2 = albumItem4;
                                                    r92 = obj26;
                                                    try {
                                                    } catch (Exception unused12) {
                                                        r03 = list5;
                                                        r12 = albumItem2;
                                                        r2 = it8;
                                                        r33 = obj23;
                                                        r43 = syncUtils6;
                                                        try {
                                                            ConnectionPool connectionPool7 = Timber.Forest;
                                                            String str18 = r12.id;
                                                            connectionPool7.getClass();
                                                            ConnectionPool.e$1(new Object[0]);
                                                            r03 = r03;
                                                            r2 = r2;
                                                            r33 = r33;
                                                            r43 = r43;
                                                            r92 = r92;
                                                            if (!r2.hasNext()) {
                                                            }
                                                        } catch (Exception unused13) {
                                                            obj18 = r33;
                                                            i4 = 0;
                                                            Timber.Forest.getClass();
                                                            ConnectionPool.e$1(new Object[0]);
                                                            obj19 = r92;
                                                            objM1522withRetryBWLJW6A2 = obj19;
                                                            if (Result.m1866exceptionOrNullimpl(obj18) != null) {
                                                            }
                                                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                                                            }
                                                            return unit;
                                                        }
                                                    }
                                                    obj22 = r92;
                                                    if (!(obj24 instanceof Result.Failure)) {
                                                        syncUtils6.database.insert((AlbumPage) obj24);
                                                        MusicDatabase musicDatabase9 = syncUtils6.database;
                                                        String str19 = albumItem2.id;
                                                        this.L$0 = r92;
                                                        this.L$1 = syncUtils6;
                                                        this.L$3 = obj23;
                                                        this.L$5 = null;
                                                        this.L$6 = null;
                                                        this.L$7 = it8;
                                                        this.L$8 = albumItem2;
                                                        this.L$11 = list5;
                                                        this.L$10 = obj24;
                                                        this.label = (byte) 7;
                                                        objAlbumEntity = musicDatabase9.$$delegate_0.albumEntity(str19, this);
                                                        obj25 = r92;
                                                        if (objAlbumEntity == coroutineSingletons) {
                                                            break;
                                                        }
                                                        albumEntity = (AlbumEntity) objAlbumEntity;
                                                        obj22 = obj25;
                                                        if (albumEntity != null) {
                                                            MusicDatabase musicDatabase10 = syncUtils6.database;
                                                            AlbumEntity albumEntity6 = albumEntity.toggleUploaded();
                                                            musicDatabase10.getClass();
                                                            musicDatabase10.$$delegate_0.update(albumEntity6);
                                                            obj22 = obj25;
                                                        }
                                                    }
                                                    thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(obj24);
                                                    if (thM1866exceptionOrNullimpl != null) {
                                                        thM1866exceptionOrNullimpl.printStackTrace();
                                                    }
                                                    list4 = list5;
                                                    albumItem = albumItem2;
                                                    it7 = it8;
                                                    obj21 = obj23;
                                                    syncUtils5 = syncUtils6;
                                                    obj20 = obj22;
                                                    this.L$0 = obj20;
                                                    this.L$1 = syncUtils5;
                                                    this.L$3 = obj21;
                                                    this.L$5 = null;
                                                    this.L$6 = null;
                                                    this.L$7 = it7;
                                                    this.L$8 = albumItem;
                                                    this.L$11 = list4;
                                                    this.L$10 = null;
                                                    this.label = (byte) 8;
                                                    r03 = list4;
                                                    r2 = it7;
                                                    r33 = obj21;
                                                    r43 = syncUtils5;
                                                    r92 = obj20;
                                                    if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                                                    }
                                                    if (!r2.hasNext()) {
                                                        ConnectionPool connectionPool8 = Timber.Forest;
                                                        r03.size();
                                                        connectionPool8.getClass();
                                                        ConnectionPool.d(new Object[0]);
                                                        obj18 = r33;
                                                        i4 = 0;
                                                        obj19 = r92;
                                                        objM1522withRetryBWLJW6A2 = obj19;
                                                        if (Result.m1866exceptionOrNullimpl(obj18) != null) {
                                                            Timber.Forest.getClass();
                                                            ConnectionPool.e$1(new Object[i4]);
                                                        }
                                                        if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                                                            Timber.Forest.getClass();
                                                            ConnectionPool.e$1(new Object[i4]);
                                                        }
                                                    }
                                                }
                                            } else {
                                                list4 = list6;
                                                albumItem = albumItem3;
                                                it7 = it9;
                                                obj21 = obj27;
                                                syncUtils5 = syncUtils7;
                                                obj20 = obj26;
                                                if (!albumEntity2.isUploaded) {
                                                    MusicDatabase musicDatabase11 = syncUtils7.database;
                                                    AlbumEntity albumEntity7 = albumEntity2.toggleUploaded();
                                                    musicDatabase11.getClass();
                                                    musicDatabase11.$$delegate_0.update(albumEntity7);
                                                    list4 = list6;
                                                    albumItem = albumItem3;
                                                    it7 = it9;
                                                    obj21 = obj27;
                                                    syncUtils5 = syncUtils7;
                                                    obj20 = obj26;
                                                }
                                                this.L$0 = obj20;
                                                this.L$1 = syncUtils5;
                                                this.L$3 = obj21;
                                                this.L$5 = null;
                                                this.L$6 = null;
                                                this.L$7 = it7;
                                                this.L$8 = albumItem;
                                                this.L$11 = list4;
                                                this.L$10 = null;
                                                this.label = (byte) 8;
                                                r03 = list4;
                                                r2 = it7;
                                                r33 = obj21;
                                                r43 = syncUtils5;
                                                r92 = obj20;
                                                if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                                                }
                                                if (!r2.hasNext()) {
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                i4 = 0;
                                if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                                }
                            }
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        objIsLoggedIn2 = obj;
                        if (((Boolean) objIsLoggedIn2).booleanValue()) {
                        }
                        break;
                    case 2:
                        ResultKt.throwOnFailure(obj);
                        objM1522withRetryBWLJW6A2 = ((Result) obj).value;
                        b3 = 4;
                        i5 = 10;
                        if (objM1522withRetryBWLJW6A2 instanceof Result.Failure) {
                        }
                        break;
                    case 3:
                        List list16 = this.L$6;
                        set3 = this.L$5;
                        obj18 = this.L$3;
                        syncUtils8 = this.L$1;
                        r92 = this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objUploadedAlbumEntitiesByNameAsc = obj;
                            b3 = 4;
                            list7 = list16;
                            r92 = r92;
                            ArrayList arrayList92 = new ArrayList();
                            while (r6.hasNext()) {
                            }
                            Object obj542 = obj18;
                            it10 = arrayList92.iterator();
                            obj28 = r92;
                            syncUtils9 = syncUtils8;
                            obj29 = obj542;
                            list9 = list7;
                            while (it10.hasNext()) {
                            }
                            Iterator it1622 = list9.iterator();
                            r33 = obj29;
                            r43 = syncUtils9;
                            r92 = obj28;
                            r03 = list9;
                            r2 = it1622;
                            if (!r2.hasNext()) {
                            }
                        } catch (Exception unused14) {
                            i4 = 0;
                            Timber.Forest.getClass();
                            ConnectionPool.e$1(new Object[0]);
                            obj19 = r92;
                            objM1522withRetryBWLJW6A2 = obj19;
                            if (Result.m1866exceptionOrNullimpl(obj18) != null) {
                            }
                            if (Result.m1866exceptionOrNullimpl(objM1522withRetryBWLJW6A2) != null) {
                            }
                            return unit;
                        }
                        break;
                    case 4:
                        List list17 = this.L$11;
                        albumEntity3 = (AlbumEntity) this.L$8;
                        it10 = this.L$7;
                        Set set8 = this.L$5;
                        obj29 = this.L$3;
                        syncUtils9 = this.L$1;
                        Object obj55 = this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            obj28 = obj55;
                            b3 = 4;
                            list9 = list17;
                        } catch (Exception unused15) {
                            b3 = 4;
                            obj30 = obj55;
                            list8 = list17;
                            ConnectionPool connectionPool62 = Timber.Forest;
                            String str152 = albumEntity3.id;
                            connectionPool62.getClass();
                            ConnectionPool.e$1(new Object[0]);
                            obj28 = obj30;
                            list9 = list8;
                            while (it10.hasNext()) {
                            }
                            Iterator it16222 = list9.iterator();
                            r33 = obj29;
                            r43 = syncUtils9;
                            r92 = obj28;
                            r03 = list9;
                            r2 = it16222;
                            if (!r2.hasNext()) {
                            }
                        }
                        while (it10.hasNext()) {
                        }
                        Iterator it162222 = list9.iterator();
                        r33 = obj29;
                        r43 = syncUtils9;
                        r92 = obj28;
                        r03 = list9;
                        r2 = it162222;
                        if (!r2.hasNext()) {
                        }
                        break;
                    case 5:
                        List list18 = this.L$11;
                        AlbumItem albumItem5 = (AlbumItem) this.L$8;
                        Iterator it17 = this.L$7;
                        Set set9 = this.L$5;
                        Object obj56 = this.L$3;
                        SyncUtils syncUtils16 = this.L$1;
                        Object obj57 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objAlbumEntity2 = obj;
                        list6 = list18;
                        albumItem3 = albumItem5;
                        it9 = it17;
                        obj27 = obj56;
                        syncUtils7 = syncUtils16;
                        obj26 = obj57;
                        albumEntity2 = (AlbumEntity) objAlbumEntity2;
                        if (albumEntity2 != null) {
                        }
                        break;
                    case 6:
                        List list19 = this.L$11;
                        AlbumItem albumItem6 = (AlbumItem) this.L$8;
                        Iterator it18 = this.L$7;
                        Set set10 = this.L$5;
                        Object obj58 = this.L$3;
                        SyncUtils syncUtils17 = this.L$1;
                        Object obj59 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        syncUtils6 = syncUtils17;
                        obj23 = obj58;
                        it8 = it18;
                        albumItem2 = albumItem6;
                        list5 = list19;
                        obj24 = ((Result) obj).value;
                        r92 = obj59;
                        obj22 = r92;
                        if (!(obj24 instanceof Result.Failure)) {
                        }
                        thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(obj24);
                        if (thM1866exceptionOrNullimpl != null) {
                        }
                        list4 = list5;
                        albumItem = albumItem2;
                        it7 = it8;
                        obj21 = obj23;
                        syncUtils5 = syncUtils6;
                        obj20 = obj22;
                        this.L$0 = obj20;
                        this.L$1 = syncUtils5;
                        this.L$3 = obj21;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = it7;
                        this.L$8 = albumItem;
                        this.L$11 = list4;
                        this.L$10 = null;
                        this.label = (byte) 8;
                        r03 = list4;
                        r2 = it7;
                        r33 = obj21;
                        r43 = syncUtils5;
                        r92 = obj20;
                        if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                        }
                        if (!r2.hasNext()) {
                        }
                        break;
                    case 7:
                        obj24 = this.L$10;
                        list5 = this.L$11;
                        albumItem2 = (AlbumItem) this.L$8;
                        it8 = this.L$7;
                        Set set11 = this.L$5;
                        obj23 = this.L$3;
                        SyncUtils syncUtils18 = this.L$1;
                        Object obj60 = this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objAlbumEntity = obj;
                            syncUtils6 = syncUtils18;
                            obj25 = obj60;
                        } catch (Exception unused16) {
                            r03 = list5;
                            r12 = albumItem2;
                            r2 = it8;
                            r33 = obj23;
                            r43 = syncUtils18;
                            r92 = obj60;
                            ConnectionPool connectionPool72 = Timber.Forest;
                            String str182 = r12.id;
                            connectionPool72.getClass();
                            ConnectionPool.e$1(new Object[0]);
                            r03 = r03;
                            r2 = r2;
                            r33 = r33;
                            r43 = r43;
                            r92 = r92;
                            if (!r2.hasNext()) {
                            }
                        }
                        albumEntity = (AlbumEntity) objAlbumEntity;
                        obj22 = obj25;
                        if (albumEntity != null) {
                        }
                        thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(obj24);
                        if (thM1866exceptionOrNullimpl != null) {
                        }
                        list4 = list5;
                        albumItem = albumItem2;
                        it7 = it8;
                        obj21 = obj23;
                        syncUtils5 = syncUtils6;
                        obj20 = obj22;
                        this.L$0 = obj20;
                        this.L$1 = syncUtils5;
                        this.L$3 = obj21;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = it7;
                        this.L$8 = albumItem;
                        this.L$11 = list4;
                        this.L$10 = null;
                        this.label = (byte) 8;
                        r03 = list4;
                        r2 = it7;
                        r33 = obj21;
                        r43 = syncUtils5;
                        r92 = obj20;
                        if (AwaitKt.delay(50L, this) == coroutineSingletons) {
                        }
                        if (!r2.hasNext()) {
                        }
                        break;
                    case 8:
                        List list20 = this.L$11;
                        Iterator it19 = this.L$7;
                        Set set12 = this.L$5;
                        Object obj61 = this.L$3;
                        SyncUtils syncUtils19 = this.L$1;
                        Object obj62 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        r03 = list20;
                        r2 = it19;
                        r33 = obj61;
                        r43 = syncUtils19;
                        r92 = obj62;
                        if (!r2.hasNext()) {
                        }
                        break;
                    default:
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                }
        }
        return null;
    }
}
