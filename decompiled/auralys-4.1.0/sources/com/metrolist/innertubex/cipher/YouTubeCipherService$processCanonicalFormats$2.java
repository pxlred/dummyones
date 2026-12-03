package com.metrolist.innertubex.cipher;

import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.innertubex.cipher.EjsChallengeSolver;
import com.metrolist.innertubex.cipher.YouTubeCipherService;
import com.metrolist.innertubex.models.response.PlayerResponse;
import dagger.hilt.EntryPoints;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.time.InstantJvmKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class YouTubeCipherService$processCanonicalFormats$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $cipherFormats;
    public final /* synthetic */ ArrayList $directNValues;
    public final /* synthetic */ List $formats;
    public final /* synthetic */ int $nFormats;
    public final /* synthetic */ String $playerUrl;
    public int I$0;
    public int I$1;
    public long J$0;
    public long J$1;
    public Mutex L$0;
    public YouTubeCipherService L$1;
    public List L$12;
    public Ref$ObjectRef L$13;
    public YouTubeCipherService.RemoteSolveResult L$14;
    public Map L$17;
    public Object L$18;
    public List L$19;
    public List L$2;
    public Object L$20;
    public Object L$21;
    public Object L$22;
    public List L$23;
    public List L$24;
    public YouTubeCipherService.CachedSolver L$25;
    public Iterator L$26;
    public String L$3;
    public List L$4;
    public Object L$5;
    public Ref$ObjectRef L$6;
    public List L$7;
    public List L$8;
    public byte label;
    public final /* synthetic */ YouTubeCipherService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YouTubeCipherService$processCanonicalFormats$2(YouTubeCipherService youTubeCipherService, List list, int i, int i2, String str, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.this$0 = youTubeCipherService;
        this.$formats = list;
        this.$cipherFormats = i;
        this.$nFormats = i2;
        this.$playerUrl = str;
        this.$directNValues = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object invokeSuspend$lambda$0$playerCode(Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, YouTubeCipherService youTubeCipherService, String str, ContinuationImpl continuationImpl) throws IOException {
        YouTubeCipherService$processCanonicalFormats$2$1$playerCode$1 youTubeCipherService$processCanonicalFormats$2$1$playerCode$1;
        long epochMilliseconds;
        Exception e;
        String strM;
        if (continuationImpl instanceof YouTubeCipherService$processCanonicalFormats$2$1$playerCode$1) {
            youTubeCipherService$processCanonicalFormats$2$1$playerCode$1 = (YouTubeCipherService$processCanonicalFormats$2$1$playerCode$1) continuationImpl;
            int i = youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.label = i - Integer.MIN_VALUE;
            } else {
                youTubeCipherService$processCanonicalFormats$2$1$playerCode$1 = new YouTubeCipherService$processCanonicalFormats$2$1$playerCode$1(continuationImpl);
            }
        }
        Object orDownloadPlayerCode = youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.result;
        int i2 = youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(orDownloadPlayerCode);
                YouTubeCipherService.PlayerCodeResult playerCodeResult = (YouTubeCipherService.PlayerCodeResult) ref$ObjectRef.element;
                if (playerCodeResult != null) {
                    return playerCodeResult.code;
                }
                if (((Throwable) ref$ObjectRef2.element) != null) {
                    return null;
                }
                try {
                    epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                    youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.L$0 = ref$ObjectRef;
                    youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.L$1 = ref$ObjectRef2;
                    youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.L$2 = youTubeCipherService;
                    youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.L$3 = str;
                    youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.J$0 = epochMilliseconds;
                    youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.label = 1;
                    Regex regex = YouTubeCipherService.N_PARAMETER_REGEX;
                    orDownloadPlayerCode = youTubeCipherService.getOrDownloadPlayerCode(str, youTubeCipherService$processCanonicalFormats$2$1$playerCode$1);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (orDownloadPlayerCode == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (Exception e2) {
                    e = e2;
                    ref$ObjectRef2.element = e;
                    PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0 = youTubeCipherService.logger;
                    String strLogId = YouTubeCipherService.logId(str);
                    strM = Format$$ExternalSyntheticOutline0.m(e);
                    if (strM == null) {
                        strM = "Exception";
                    }
                    EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, "YouTubeCipherService", "player JS unavailable, challenges unsolvable player=" + strLogId + " type=" + strM, null, 12);
                    return null;
                }
            } else {
                if (i2 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j = youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.J$0;
                str = youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.L$3;
                youTubeCipherService = youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.L$2;
                Ref$ObjectRef ref$ObjectRef3 = youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.L$1;
                Ref$ObjectRef ref$ObjectRef4 = youTubeCipherService$processCanonicalFormats$2$1$playerCode$1.L$0;
                try {
                    ResultKt.throwOnFailure(orDownloadPlayerCode);
                    epochMilliseconds = j;
                    ref$ObjectRef = ref$ObjectRef4;
                    ref$ObjectRef2 = ref$ObjectRef3;
                } catch (Exception e3) {
                    e = e3;
                    ref$ObjectRef2 = ref$ObjectRef3;
                    ref$ObjectRef2.element = e;
                    PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline02 = youTubeCipherService.logger;
                    String strLogId2 = YouTubeCipherService.logId(str);
                    strM = Format$$ExternalSyntheticOutline0.m(e);
                    if (strM == null) {
                    }
                    EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, "YouTubeCipherService", "player JS unavailable, challenges unsolvable player=" + strLogId2 + " type=" + strM, null, 12);
                    return null;
                }
            }
            YouTubeCipherService.PlayerCodeResult playerCodeResult2 = (YouTubeCipherService.PlayerCodeResult) orDownloadPlayerCode;
            ref$ObjectRef.element = playerCodeResult2;
            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline03 = youTubeCipherService.logger;
            String str2 = playerCodeResult2.source;
            String str3 = playerCodeResult2.code;
            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline03, "YouTubeCipherService", "player JS ready source=" + str2 + " size=" + str3.length() + " elapsed=" + (InstantJvmKt.systemClock.now().toEpochMilliseconds() - epochMilliseconds) + "ms player=" + YouTubeCipherService.logId(str), null, 12);
            return str3;
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new YouTubeCipherService$processCanonicalFormats$2(this.this$0, this.$formats, this.$cipherFormats, this.$nFormats, this.$playerUrl, this.$directNValues, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((YouTubeCipherService$processCanonicalFormats$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:150:0x082e, B:156:0x0850], limit reached: 689 */
    /* JADX WARN: Path cross not found for [B:187:0x09a2, B:192:0x09ae], limit reached: 689 */
    /* JADX WARN: Removed duplicated region for block: B:120:0x073b A[Catch: all -> 0x06cd, TRY_ENTER, TryCatch #15 {all -> 0x06cd, blocks: (B:474:0x14d7, B:477:0x14df, B:468:0x1494, B:470:0x1498, B:70:0x066e, B:72:0x067e, B:75:0x068b, B:77:0x0695, B:79:0x069d, B:81:0x06a6, B:83:0x06b0, B:89:0x06c3, B:96:0x06da, B:98:0x06de, B:101:0x06e5, B:103:0x06ef, B:105:0x06f7, B:107:0x06fe, B:109:0x0706, B:114:0x0713, B:120:0x073b, B:122:0x074f, B:127:0x0764, B:129:0x077a, B:132:0x0782, B:137:0x07af, B:140:0x07b6, B:52:0x05b8), top: B:599:0x05b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0764 A[Catch: all -> 0x06cd, TRY_ENTER, TryCatch #15 {all -> 0x06cd, blocks: (B:474:0x14d7, B:477:0x14df, B:468:0x1494, B:470:0x1498, B:70:0x066e, B:72:0x067e, B:75:0x068b, B:77:0x0695, B:79:0x069d, B:81:0x06a6, B:83:0x06b0, B:89:0x06c3, B:96:0x06da, B:98:0x06de, B:101:0x06e5, B:103:0x06ef, B:105:0x06f7, B:107:0x06fe, B:109:0x0706, B:114:0x0713, B:120:0x073b, B:122:0x074f, B:127:0x0764, B:129:0x077a, B:132:0x0782, B:137:0x07af, B:140:0x07b6, B:52:0x05b8), top: B:599:0x05b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x092b A[Catch: all -> 0x0914, TRY_ENTER, TryCatch #21 {all -> 0x0914, blocks: (B:163:0x08fb, B:165:0x090c, B:173:0x092b, B:175:0x093e), top: B:608:0x08fb }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0979  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x097c  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x09b5 A[Catch: all -> 0x0b9f, TryCatch #25 {all -> 0x0b9f, blocks: (B:185:0x0986, B:193:0x09af, B:195:0x09b5, B:196:0x09c2, B:204:0x09e5, B:206:0x09eb, B:207:0x0a30, B:215:0x0a53, B:224:0x0a69), top: B:615:0x0986 }] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0cdc A[Catch: all -> 0x0c8f, TRY_ENTER, TryCatch #17 {all -> 0x0c8f, blocks: (B:496:0x15cb, B:497:0x15cf, B:499:0x15d5, B:501:0x15e7, B:504:0x15f4, B:506:0x15fc, B:509:0x1643, B:510:0x164c, B:512:0x1652, B:514:0x1664, B:517:0x166c, B:527:0x1682, B:529:0x1686, B:533:0x1694, B:535:0x16bf, B:537:0x16c3, B:539:0x16c9, B:519:0x1672, B:521:0x1676, B:542:0x16ff, B:558:0x1738, B:545:0x1711, B:546:0x1716, B:548:0x171c, B:550:0x1726, B:553:0x172d, B:556:0x1732, B:557:0x1737, B:441:0x13b7, B:442:0x13bb, B:444:0x13c1, B:446:0x13dd, B:450:0x13fa, B:453:0x1401, B:455:0x140f, B:456:0x1422, B:458:0x1428, B:460:0x1437, B:461:0x143b, B:463:0x1441, B:346:0x0f6d, B:349:0x0f7e, B:352:0x0f8c, B:360:0x0fb7, B:366:0x0fde, B:368:0x0fed, B:371:0x0ffa, B:250:0x0c3b, B:254:0x0c5e, B:256:0x0c66, B:261:0x0c7f, B:266:0x0c92, B:269:0x0ca1, B:271:0x0cab, B:273:0x0cba, B:272:0x0cb3, B:280:0x0cdc, B:282:0x0ceb, B:284:0x0cf7), top: B:601:0x0c3b }] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0d67 A[Catch: all -> 0x0dbe, TRY_LEAVE, TryCatch #8 {all -> 0x0dbe, blocks: (B:296:0x0d61, B:298:0x0d67), top: B:588:0x0d61 }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0dc2  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0dd5 A[Catch: all -> 0x0db9, TRY_LEAVE, TryCatch #5 {all -> 0x0db9, blocks: (B:402:0x111a, B:404:0x112b, B:398:0x10f2, B:380:0x1045, B:304:0x0da8, B:312:0x0dd5, B:300:0x0d78, B:291:0x0d3b), top: B:582:0x0d3b }] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0df0 A[Catch: all -> 0x0e94, TRY_LEAVE, TryCatch #22 {all -> 0x0e94, blocks: (B:314:0x0dea, B:316:0x0df0), top: B:610:0x0dea }] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0e98  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0ef9  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0f0f  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0f28  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0f6b  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0fa5 A[Catch: all -> 0x0f05, TRY_LEAVE, TryCatch #11 {all -> 0x0f05, blocks: (B:342:0x0f59, B:343:0x0f65, B:355:0x0f9f, B:357:0x0fa5, B:362:0x0fc5, B:363:0x0fd6, B:375:0x100b, B:378:0x1017, B:247:0x0c31, B:248:0x0c35, B:277:0x0ccd, B:278:0x0cd6, B:286:0x0cfb, B:289:0x0d07), top: B:593:0x0c31 }] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x10a4  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x1112  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x1114  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x112b A[Catch: all -> 0x0db9, TRY_LEAVE, TryCatch #5 {all -> 0x0db9, blocks: (B:402:0x111a, B:404:0x112b, B:398:0x10f2, B:380:0x1045, B:304:0x0da8, B:312:0x0dd5, B:300:0x0d78, B:291:0x0d3b), top: B:582:0x0d3b }] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x118d  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x11e5  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x1208 A[Catch: all -> 0x1353, TryCatch #20 {all -> 0x1353, blocks: (B:412:0x11d6, B:413:0x11df, B:421:0x1202, B:423:0x1208, B:427:0x123e), top: B:606:0x11d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x1357 A[Catch: all -> 0x134e, TRY_LEAVE, TryCatch #16 {all -> 0x134e, blocks: (B:433:0x12b6, B:429:0x127b, B:439:0x1357), top: B:590:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:444:0x13c1 A[Catch: all -> 0x0c8f, TryCatch #17 {all -> 0x0c8f, blocks: (B:496:0x15cb, B:497:0x15cf, B:499:0x15d5, B:501:0x15e7, B:504:0x15f4, B:506:0x15fc, B:509:0x1643, B:510:0x164c, B:512:0x1652, B:514:0x1664, B:517:0x166c, B:527:0x1682, B:529:0x1686, B:533:0x1694, B:535:0x16bf, B:537:0x16c3, B:539:0x16c9, B:519:0x1672, B:521:0x1676, B:542:0x16ff, B:558:0x1738, B:545:0x1711, B:546:0x1716, B:548:0x171c, B:550:0x1726, B:553:0x172d, B:556:0x1732, B:557:0x1737, B:441:0x13b7, B:442:0x13bb, B:444:0x13c1, B:446:0x13dd, B:450:0x13fa, B:453:0x1401, B:455:0x140f, B:456:0x1422, B:458:0x1428, B:460:0x1437, B:461:0x143b, B:463:0x1441, B:346:0x0f6d, B:349:0x0f7e, B:352:0x0f8c, B:360:0x0fb7, B:366:0x0fde, B:368:0x0fed, B:371:0x0ffa, B:250:0x0c3b, B:254:0x0c5e, B:256:0x0c66, B:261:0x0c7f, B:266:0x0c92, B:269:0x0ca1, B:271:0x0cab, B:273:0x0cba, B:272:0x0cb3, B:280:0x0cdc, B:282:0x0ceb, B:284:0x0cf7), top: B:601:0x0c3b }] */
    /* JADX WARN: Removed duplicated region for block: B:458:0x1428 A[Catch: all -> 0x0c8f, TryCatch #17 {all -> 0x0c8f, blocks: (B:496:0x15cb, B:497:0x15cf, B:499:0x15d5, B:501:0x15e7, B:504:0x15f4, B:506:0x15fc, B:509:0x1643, B:510:0x164c, B:512:0x1652, B:514:0x1664, B:517:0x166c, B:527:0x1682, B:529:0x1686, B:533:0x1694, B:535:0x16bf, B:537:0x16c3, B:539:0x16c9, B:519:0x1672, B:521:0x1676, B:542:0x16ff, B:558:0x1738, B:545:0x1711, B:546:0x1716, B:548:0x171c, B:550:0x1726, B:553:0x172d, B:556:0x1732, B:557:0x1737, B:441:0x13b7, B:442:0x13bb, B:444:0x13c1, B:446:0x13dd, B:450:0x13fa, B:453:0x1401, B:455:0x140f, B:456:0x1422, B:458:0x1428, B:460:0x1437, B:461:0x143b, B:463:0x1441, B:346:0x0f6d, B:349:0x0f7e, B:352:0x0f8c, B:360:0x0fb7, B:366:0x0fde, B:368:0x0fed, B:371:0x0ffa, B:250:0x0c3b, B:254:0x0c5e, B:256:0x0c66, B:261:0x0c7f, B:266:0x0c92, B:269:0x0ca1, B:271:0x0cab, B:273:0x0cba, B:272:0x0cb3, B:280:0x0cdc, B:282:0x0ceb, B:284:0x0cf7), top: B:601:0x0c3b }] */
    /* JADX WARN: Removed duplicated region for block: B:463:0x1441 A[Catch: all -> 0x0c8f, TRY_LEAVE, TryCatch #17 {all -> 0x0c8f, blocks: (B:496:0x15cb, B:497:0x15cf, B:499:0x15d5, B:501:0x15e7, B:504:0x15f4, B:506:0x15fc, B:509:0x1643, B:510:0x164c, B:512:0x1652, B:514:0x1664, B:517:0x166c, B:527:0x1682, B:529:0x1686, B:533:0x1694, B:535:0x16bf, B:537:0x16c3, B:539:0x16c9, B:519:0x1672, B:521:0x1676, B:542:0x16ff, B:558:0x1738, B:545:0x1711, B:546:0x1716, B:548:0x171c, B:550:0x1726, B:553:0x172d, B:556:0x1732, B:557:0x1737, B:441:0x13b7, B:442:0x13bb, B:444:0x13c1, B:446:0x13dd, B:450:0x13fa, B:453:0x1401, B:455:0x140f, B:456:0x1422, B:458:0x1428, B:460:0x1437, B:461:0x143b, B:463:0x1441, B:346:0x0f6d, B:349:0x0f7e, B:352:0x0f8c, B:360:0x0fb7, B:366:0x0fde, B:368:0x0fed, B:371:0x0ffa, B:250:0x0c3b, B:254:0x0c5e, B:256:0x0c66, B:261:0x0c7f, B:266:0x0c92, B:269:0x0ca1, B:271:0x0cab, B:273:0x0cba, B:272:0x0cb3, B:280:0x0cdc, B:282:0x0ceb, B:284:0x0cf7), top: B:601:0x0c3b }] */
    /* JADX WARN: Removed duplicated region for block: B:470:0x1498 A[Catch: all -> 0x06cd, TryCatch #15 {all -> 0x06cd, blocks: (B:474:0x14d7, B:477:0x14df, B:468:0x1494, B:470:0x1498, B:70:0x066e, B:72:0x067e, B:75:0x068b, B:77:0x0695, B:79:0x069d, B:81:0x06a6, B:83:0x06b0, B:89:0x06c3, B:96:0x06da, B:98:0x06de, B:101:0x06e5, B:103:0x06ef, B:105:0x06f7, B:107:0x06fe, B:109:0x0706, B:114:0x0713, B:120:0x073b, B:122:0x074f, B:127:0x0764, B:129:0x077a, B:132:0x0782, B:137:0x07af, B:140:0x07b6, B:52:0x05b8), top: B:599:0x05b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:475:0x14dc  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x14df A[Catch: all -> 0x06cd, TRY_LEAVE, TryCatch #15 {all -> 0x06cd, blocks: (B:474:0x14d7, B:477:0x14df, B:468:0x1494, B:470:0x1498, B:70:0x066e, B:72:0x067e, B:75:0x068b, B:77:0x0695, B:79:0x069d, B:81:0x06a6, B:83:0x06b0, B:89:0x06c3, B:96:0x06da, B:98:0x06de, B:101:0x06e5, B:103:0x06ef, B:105:0x06f7, B:107:0x06fe, B:109:0x0706, B:114:0x0713, B:120:0x073b, B:122:0x074f, B:127:0x0764, B:129:0x077a, B:132:0x0782, B:137:0x07af, B:140:0x07b6, B:52:0x05b8), top: B:599:0x05b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:481:0x14f4 A[Catch: all -> 0x1568, TRY_LEAVE, TryCatch #1 {all -> 0x1568, blocks: (B:479:0x14ee, B:481:0x14f4), top: B:574:0x14ee }] */
    /* JADX WARN: Removed duplicated region for block: B:492:0x156b A[Catch: all -> 0x1564, TRY_LEAVE, TryCatch #0 {all -> 0x1564, blocks: (B:487:0x1558, B:483:0x1542, B:492:0x156b), top: B:572:0x1558 }] */
    /* JADX WARN: Removed duplicated region for block: B:494:0x15b5  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x15c2  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x15d5 A[Catch: all -> 0x0c8f, TryCatch #17 {all -> 0x0c8f, blocks: (B:496:0x15cb, B:497:0x15cf, B:499:0x15d5, B:501:0x15e7, B:504:0x15f4, B:506:0x15fc, B:509:0x1643, B:510:0x164c, B:512:0x1652, B:514:0x1664, B:517:0x166c, B:527:0x1682, B:529:0x1686, B:533:0x1694, B:535:0x16bf, B:537:0x16c3, B:539:0x16c9, B:519:0x1672, B:521:0x1676, B:542:0x16ff, B:558:0x1738, B:545:0x1711, B:546:0x1716, B:548:0x171c, B:550:0x1726, B:553:0x172d, B:556:0x1732, B:557:0x1737, B:441:0x13b7, B:442:0x13bb, B:444:0x13c1, B:446:0x13dd, B:450:0x13fa, B:453:0x1401, B:455:0x140f, B:456:0x1422, B:458:0x1428, B:460:0x1437, B:461:0x143b, B:463:0x1441, B:346:0x0f6d, B:349:0x0f7e, B:352:0x0f8c, B:360:0x0fb7, B:366:0x0fde, B:368:0x0fed, B:371:0x0ffa, B:250:0x0c3b, B:254:0x0c5e, B:256:0x0c66, B:261:0x0c7f, B:266:0x0c92, B:269:0x0ca1, B:271:0x0cab, B:273:0x0cba, B:272:0x0cb3, B:280:0x0cdc, B:282:0x0ceb, B:284:0x0cf7), top: B:601:0x0c3b }] */
    /* JADX WARN: Removed duplicated region for block: B:508:0x1636  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x1652 A[Catch: all -> 0x0c8f, TryCatch #17 {all -> 0x0c8f, blocks: (B:496:0x15cb, B:497:0x15cf, B:499:0x15d5, B:501:0x15e7, B:504:0x15f4, B:506:0x15fc, B:509:0x1643, B:510:0x164c, B:512:0x1652, B:514:0x1664, B:517:0x166c, B:527:0x1682, B:529:0x1686, B:533:0x1694, B:535:0x16bf, B:537:0x16c3, B:539:0x16c9, B:519:0x1672, B:521:0x1676, B:542:0x16ff, B:558:0x1738, B:545:0x1711, B:546:0x1716, B:548:0x171c, B:550:0x1726, B:553:0x172d, B:556:0x1732, B:557:0x1737, B:441:0x13b7, B:442:0x13bb, B:444:0x13c1, B:446:0x13dd, B:450:0x13fa, B:453:0x1401, B:455:0x140f, B:456:0x1422, B:458:0x1428, B:460:0x1437, B:461:0x143b, B:463:0x1441, B:346:0x0f6d, B:349:0x0f7e, B:352:0x0f8c, B:360:0x0fb7, B:366:0x0fde, B:368:0x0fed, B:371:0x0ffa, B:250:0x0c3b, B:254:0x0c5e, B:256:0x0c66, B:261:0x0c7f, B:266:0x0c92, B:269:0x0ca1, B:271:0x0cab, B:273:0x0cba, B:272:0x0cb3, B:280:0x0cdc, B:282:0x0ceb, B:284:0x0cf7), top: B:601:0x0c3b }] */
    /* JADX WARN: Removed duplicated region for block: B:544:0x170f  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x1711 A[Catch: all -> 0x0c8f, TryCatch #17 {all -> 0x0c8f, blocks: (B:496:0x15cb, B:497:0x15cf, B:499:0x15d5, B:501:0x15e7, B:504:0x15f4, B:506:0x15fc, B:509:0x1643, B:510:0x164c, B:512:0x1652, B:514:0x1664, B:517:0x166c, B:527:0x1682, B:529:0x1686, B:533:0x1694, B:535:0x16bf, B:537:0x16c3, B:539:0x16c9, B:519:0x1672, B:521:0x1676, B:542:0x16ff, B:558:0x1738, B:545:0x1711, B:546:0x1716, B:548:0x171c, B:550:0x1726, B:553:0x172d, B:556:0x1732, B:557:0x1737, B:441:0x13b7, B:442:0x13bb, B:444:0x13c1, B:446:0x13dd, B:450:0x13fa, B:453:0x1401, B:455:0x140f, B:456:0x1422, B:458:0x1428, B:460:0x1437, B:461:0x143b, B:463:0x1441, B:346:0x0f6d, B:349:0x0f7e, B:352:0x0f8c, B:360:0x0fb7, B:366:0x0fde, B:368:0x0fed, B:371:0x0ffa, B:250:0x0c3b, B:254:0x0c5e, B:256:0x0c66, B:261:0x0c7f, B:266:0x0c92, B:269:0x0ca1, B:271:0x0cab, B:273:0x0cba, B:272:0x0cb3, B:280:0x0cdc, B:282:0x0ceb, B:284:0x0cf7), top: B:601:0x0c3b }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0600 A[Catch: all -> 0x1782, TRY_LEAVE, TryCatch #10 {all -> 0x1782, blocks: (B:56:0x05ee, B:58:0x0600), top: B:591:0x05ee, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0d01 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0c3b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x06c3 A[Catch: all -> 0x06cd, TryCatch #15 {all -> 0x06cd, blocks: (B:474:0x14d7, B:477:0x14df, B:468:0x1494, B:470:0x1498, B:70:0x066e, B:72:0x067e, B:75:0x068b, B:77:0x0695, B:79:0x069d, B:81:0x06a6, B:83:0x06b0, B:89:0x06c3, B:96:0x06da, B:98:0x06de, B:101:0x06e5, B:103:0x06ef, B:105:0x06f7, B:107:0x06fe, B:109:0x0706, B:114:0x0713, B:120:0x073b, B:122:0x074f, B:127:0x0764, B:129:0x077a, B:132:0x0782, B:137:0x07af, B:140:0x07b6, B:52:0x05b8), top: B:599:0x05b8 }] */
    /* JADX WARN: Type inference failed for: r0v108, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v134, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v36, types: [com.metrolist.innertubex.cipher.EjsChallengeSolver] */
    /* JADX WARN: Type inference failed for: r10v49, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r10v66, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v73, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v55, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v41, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r15v65, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v113, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v114, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v117, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v121, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v134, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v148, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v182, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v187, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v204, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v208, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v239, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v243, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v256, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v283, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v292 */
    /* JADX WARN: Type inference failed for: r1v293 */
    /* JADX WARN: Type inference failed for: r1v34, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v35, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v54, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v58, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v92, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v96, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v70, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v74, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v88, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r41v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v103, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v128, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v135, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v54, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v63, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v104, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v116, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v44, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v52, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v73, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v85, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v94, types: [java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:322:0x0e60 -> B:597:0x0e72). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:486:0x1555 -> B:572:0x1558). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        ?? r1;
        String str;
        Mutex mutex;
        String str2;
        int i;
        YouTubeCipherService youTubeCipherService;
        EmptyList emptyList;
        List list;
        String str3;
        String str4;
        String str5;
        ArrayList arrayList;
        Object obj4;
        int i2;
        Object obj5;
        String str6;
        long epochMilliseconds;
        String str7;
        MutexImpl mutexImpl;
        YouTubeCipherService youTubeCipherService2;
        YouTubeCipherService youTubeCipherService3;
        YouTubeCipherService.CachedSolver cachedSolver;
        long j;
        ArrayList mutableList;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        ArrayList arrayList2;
        Iterator it;
        String str8;
        Object obj6;
        String str9;
        int size;
        int i3;
        List listDistinct;
        int size2;
        int i4;
        Object obj7;
        List listDistinct2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        Mutex mutex2;
        Object objSolveWithZemerConfig;
        long j2;
        CoroutineSingletons coroutineSingletons;
        ArrayList arrayList3;
        String str10;
        ArrayList arrayList4;
        Ref$ObjectRef ref$ObjectRef5;
        YouTubeCipherService youTubeCipherService4;
        long j3;
        List list2;
        YouTubeCipherService.RemoteSolveResult remoteSolveResult;
        List list3;
        String str11;
        Mutex mutex3;
        Object obj8;
        YouTubeCipherService youTubeCipherService5;
        Ref$ObjectRef ref$ObjectRef6;
        ArrayList arrayList5;
        List list4;
        Ref$ObjectRef ref$ObjectRef7;
        Ref$ObjectRef ref$ObjectRef8;
        long j4;
        CoroutineSingletons coroutineSingletons2;
        String str12;
        Object obj9;
        ArrayList arrayList6;
        int i5;
        Object obj10;
        String str13;
        String str14;
        String str15;
        boolean z;
        Mutex mutex4;
        long j5;
        Ref$ObjectRef ref$ObjectRef9;
        ArrayList arrayList7;
        Iterator it2;
        Ref$ObjectRef ref$ObjectRef10;
        ArrayList arrayList8;
        Object objSolveWithGitHubConfig;
        CoroutineSingletons coroutineSingletons3;
        Ref$ObjectRef ref$ObjectRef11;
        Ref$ObjectRef ref$ObjectRef12;
        String str16;
        long j6;
        Ref$ObjectRef ref$ObjectRef13;
        ArrayList arrayList9;
        Map map;
        Map map2;
        Object obj11;
        YouTubeCipherService youTubeCipherService6;
        ArrayList arrayList10;
        Ref$ObjectRef ref$ObjectRef14;
        List list5;
        Ref$ObjectRef ref$ObjectRef15;
        List list6;
        String str17;
        String str18;
        String str19;
        LinkedHashMap linkedHashMapPlus;
        LinkedHashMap mutableMap;
        int i6;
        String str20;
        String str21;
        String str22;
        Object obj12;
        String str23;
        String str24;
        Ref$ObjectRef ref$ObjectRef16;
        Ref$ObjectRef ref$ObjectRef17;
        ArrayList arrayList11;
        Mutex mutex5;
        Ref$ObjectRef ref$ObjectRef18;
        String str25;
        long j7;
        Object obj13;
        Ref$ObjectRef ref$ObjectRef19;
        LinkedHashMap linkedHashMap;
        List list7;
        ArrayList<YouTubeCipherService$processCanonicalFormats$2$1$SigTask> arrayList12;
        LinkedHashMap linkedHashMap2;
        YouTubeCipherService youTubeCipherService7;
        CoroutineSingletons coroutineSingletons4;
        String str26;
        String str27;
        Ref$ObjectRef ref$ObjectRef20;
        ArrayList arrayList13;
        Ref$ObjectRef ref$ObjectRef21;
        int i7;
        YouTubeCipherService youTubeCipherService8;
        Object obj14;
        Ref$ObjectRef ref$ObjectRef22;
        Ref$ObjectRef ref$ObjectRef23;
        ArrayList arrayList14;
        long j8;
        String str28;
        Ref$ObjectRef ref$ObjectRef24;
        String str29;
        Object objSolve;
        int i8;
        CoroutineSingletons coroutineSingletons5;
        List list8;
        ArrayList arrayList15;
        Mutex mutex6;
        LinkedHashMap linkedHashMap3;
        String str30;
        LinkedHashMap linkedHashMap4;
        ArrayList arrayList16;
        long j9;
        Ref$ObjectRef ref$ObjectRef25;
        LinkedHashMap linkedHashMap5;
        long j10;
        int i9;
        Ref$ObjectRef ref$ObjectRef26;
        ArrayList arrayList17;
        long epochMilliseconds2;
        Ref$ObjectRef ref$ObjectRef27;
        ArrayList arrayList18;
        long j11;
        Mutex mutex7;
        Object objInvokeSuspend$lambda$0$playerCode;
        ArrayList arrayList19;
        CoroutineSingletons coroutineSingletons6;
        LinkedHashMap linkedHashMap6;
        int i10;
        Ref$ObjectRef ref$ObjectRef28;
        Mutex mutex8;
        long j12;
        Object obj15;
        Mutex mutex9;
        String str31;
        Mutex mutex10;
        Ref$ObjectRef ref$ObjectRef29;
        YouTubeCipherService.CachedSolver cachedSolver2;
        Ref$ObjectRef ref$ObjectRef30;
        String str32;
        ArrayList arrayList20;
        Object orCreateSolver;
        Ref$ObjectRef ref$ObjectRef31;
        CoroutineSingletons coroutineSingletons7;
        Iterator it3;
        ArrayList arrayList21;
        int i11;
        long j13;
        Ref$ObjectRef ref$ObjectRef32;
        YouTubeCipherService.CachedSolver cachedSolver3;
        Ref$ObjectRef ref$ObjectRef33;
        Ref$ObjectRef ref$ObjectRef34;
        YouTubeCipherService youTubeCipherService9;
        ArrayList arrayList22;
        Mutex mutex11;
        ArrayList arrayList23;
        Iterator it4;
        CoroutineSingletons coroutineSingletons8;
        long j14;
        String str33;
        String str34;
        String str35;
        ArrayList arrayList24;
        String str36;
        long j15;
        String str37;
        String str38;
        String str39;
        Ref$ObjectRef ref$ObjectRef35;
        LinkedHashMap linkedHashMap7;
        LinkedHashMap linkedHashMap8;
        Ref$ObjectRef ref$ObjectRef36;
        List list9;
        int i12;
        ArrayList<YouTubeCipherService$processCanonicalFormats$2$1$NTask> arrayList25;
        List list10;
        int i13;
        long j16;
        Ref$ObjectRef ref$ObjectRef37;
        Mutex mutex12;
        ArrayList arrayList26;
        EmptyList emptyList2;
        CoroutineSingletons coroutineSingletons9;
        LinkedHashMap linkedHashMap9;
        ArrayList arrayList27;
        long j17;
        LinkedHashMap linkedHashMap10;
        long j18;
        Mutex mutex13;
        Iterator it5;
        ArrayList arrayList28;
        String str40;
        int i14;
        Object objProcessFormatWithSolver;
        CoroutineSingletons coroutineSingletons10;
        int i15;
        long j19;
        long j20;
        List list11;
        Ref$ObjectRef ref$ObjectRef38;
        Ref$ObjectRef ref$ObjectRef39;
        List list12;
        ArrayList arrayList29;
        Ref$ObjectRef ref$ObjectRef40;
        String str41;
        Iterator it6;
        ArrayList arrayList30;
        long j21;
        int i16;
        Object objSolveWithGitHubConfig2;
        CoroutineSingletons coroutineSingletons11;
        ArrayList arrayList31;
        List list13;
        LinkedHashMap linkedHashMap11;
        Map map3;
        ArrayList arrayList32;
        Mutex mutex14;
        List list14;
        String str42;
        String str43;
        String str44;
        String str45;
        String str46;
        LinkedHashMap linkedHashMap12;
        int i17;
        Ref$ObjectRef ref$ObjectRef41;
        long j22;
        String str47;
        CoroutineSingletons coroutineSingletons12;
        YouTubeCipherService youTubeCipherService10;
        String str48;
        LinkedHashMap linkedHashMap13;
        Object objSolve2;
        LinkedHashMap linkedHashMap14;
        int i18;
        long j23;
        Ref$ObjectRef ref$ObjectRef42;
        String str49;
        ArrayList arrayList33;
        LinkedHashMap linkedHashMapPlus2;
        YouTubeCipherService youTubeCipherService11;
        String str50;
        LinkedHashMap linkedHashMap15;
        List list15;
        String str51;
        List list16;
        String str52;
        String str53;
        String str54;
        ArrayList arrayList34;
        long epochMilliseconds3;
        YouTubeCipherService$processCanonicalFormats$2 youTubeCipherService$processCanonicalFormats$2;
        Object objInvokeSuspend$lambda$0$playerCode2;
        YouTubeCipherService youTubeCipherService12;
        ArrayList arrayList35;
        long j24;
        String strReplaceQueryParameter$com_github_MetrolistGroup_innertubex;
        ArrayList arrayList36;
        String str55;
        YouTubeCipherService.CachedSolver cachedSolver4;
        Object orCreateSolver2;
        long j25;
        ArrayList arrayList37;
        ArrayList arrayList38;
        ArrayList arrayList39;
        int i19;
        Iterator it7;
        YouTubeCipherService.CachedSolver cachedSolver5;
        ArrayList arrayList40;
        ArrayList arrayList41;
        Mutex mutex15;
        List list17;
        Iterator it8;
        int i20;
        Iterator it9;
        int i21;
        List list18;
        long j26;
        String str56;
        String str57;
        String str58;
        String strExtractNParameter;
        int i22;
        List list19;
        long j27;
        Object objProcessFormatWithSolver2;
        CoroutineSingletons coroutineSingletons13;
        String str59;
        List list20;
        byte b = this.label;
        EmptyList emptyList3 = EmptyList.INSTANCE;
        String str60 = " player=";
        Object obj16 = "s";
        CoroutineSingletons coroutineSingletons14 = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
            } catch (Throwable th) {
                th = th;
                obj2 = null;
                r1 = b;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        switch (b) {
            case 0:
                str = " solved=";
                ResultKt.throwOnFailure(obj);
                YouTubeCipherService youTubeCipherService13 = this.this$0;
                mutex = youTubeCipherService13.operationMutex;
                this.L$0 = mutex;
                this.L$1 = youTubeCipherService13;
                List list21 = this.$formats;
                this.L$2 = list21;
                String str61 = this.$playerUrl;
                this.L$3 = str61;
                ArrayList arrayList42 = this.$directNValues;
                this.L$4 = arrayList42;
                int i23 = this.$cipherFormats;
                this.I$0 = i23;
                int i24 = this.$nFormats;
                this.I$1 = i24;
                this.label = (byte) 1;
                if (mutex.lock(this) != coroutineSingletons14) {
                    str2 = "ms player=";
                    i = i23;
                    youTubeCipherService = youTubeCipherService13;
                    emptyList = emptyList3;
                    list = list21;
                    str3 = " missing=";
                    str4 = str61;
                    str5 = " unique=";
                    arrayList = arrayList42;
                    obj4 = "n";
                    i2 = i24;
                    try {
                        obj5 = "sp";
                        str6 = "YouTubeCipherService";
                        epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                        str7 = " elapsed=";
                        mutexImpl = youTubeCipherService.cacheMutex;
                        this.L$0 = mutex;
                        this.L$1 = youTubeCipherService;
                        this.L$2 = list;
                        this.L$3 = str4;
                        this.L$4 = arrayList;
                        this.L$5 = mutexImpl;
                        youTubeCipherService2 = youTubeCipherService;
                        this.L$6 = null;
                        this.I$0 = i;
                        this.I$1 = i2;
                        this.J$0 = epochMilliseconds;
                        this.label = (byte) 2;
                    } catch (Throwable th3) {
                        th = th3;
                        obj3 = mutex;
                    }
                    if (mutexImpl.lock(this) != coroutineSingletons14) {
                        youTubeCipherService3 = youTubeCipherService2;
                        try {
                            try {
                                Regex regex = YouTubeCipherService.N_PARAMETER_REGEX;
                                ArrayList arrayList43 = arrayList;
                                LinkedHashMap linkedHashMap16 = youTubeCipherService3.cache;
                                cachedSolver = (YouTubeCipherService.CachedSolver) linkedHashMap16.remove(str4);
                                if (cachedSolver == null) {
                                    linkedHashMap16.put(str4, cachedSolver);
                                } else {
                                    cachedSolver = null;
                                }
                                try {
                                    mutexImpl.unlock(null);
                                    PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0 = youTubeCipherService3.logger;
                                    int size3 = list.size();
                                    boolean z2 = cachedSolver == null;
                                    j = epochMilliseconds;
                                    String str62 = str6;
                                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, str62, "processFormats start formats=" + size3 + " cipherFormats=" + i + " nFormats=" + i2 + " cachedSolver=" + z2 + " player=" + YouTubeCipherService.logId(str4), null, 12);
                                    mutableList = CollectionsKt.toMutableList((Collection) list);
                                    ref$ObjectRef = new Ref$ObjectRef();
                                    ref$ObjectRef2 = new Ref$ObjectRef();
                                    arrayList2 = new ArrayList();
                                    it = mutableList.iterator();
                                    int i25 = 0;
                                    while (it.hasNext()) {
                                        int i26 = i25 + 1;
                                        String str63 = str60;
                                        PlayerResponse.StreamingData.Format format = (PlayerResponse.StreamingData.Format) it.next();
                                        Iterator it10 = it;
                                        String str64 = format.signatureCipher;
                                        if (str64 == null || StringsKt.isBlank(str64)) {
                                            i5 = i26;
                                            obj10 = obj5;
                                            str13 = str62;
                                            String str65 = format.cipher;
                                            if (str65 != null && !StringsKt.isBlank(str65)) {
                                                LinkedHashMap cipherParams = YouTubeCipherService.parseCipherParams(str65);
                                                if (cipherParams.get("s") != null && (str14 = (String) cipherParams.get("url")) != null && YouTubeCipherService.isApprovedMediaUrl(str14)) {
                                                    String str66 = (String) cipherParams.get(obj10);
                                                    if (!((str66 == null || YouTubeCipherService.QUERY_PARAMETER_NAME_REGEX.matches(str66)) ? false : true)) {
                                                        arrayList2.add(new YouTubeCipherService$processCanonicalFormats$2$1$SigTask(i25, cipherParams, false));
                                                    }
                                                }
                                            }
                                            str62 = str13;
                                            str60 = str63;
                                            i25 = i5;
                                            obj5 = obj10;
                                            it = it10;
                                        } else {
                                            LinkedHashMap cipherParams2 = YouTubeCipherService.parseCipherParams(str64);
                                            if (cipherParams2.get("s") == null || (str15 = (String) cipherParams2.get("url")) == null) {
                                                i5 = i26;
                                            } else {
                                                i5 = i26;
                                                if (YouTubeCipherService.isApprovedMediaUrl(str15)) {
                                                    obj10 = obj5;
                                                    String str67 = (String) cipherParams2.get(obj10);
                                                    if (str67 != null) {
                                                        str13 = str62;
                                                        z = YouTubeCipherService.QUERY_PARAMETER_NAME_REGEX.matches(str67) ? false : true;
                                                        if (!z) {
                                                            arrayList2.add(new YouTubeCipherService$processCanonicalFormats$2$1$SigTask(i25, cipherParams2, true));
                                                        }
                                                    } else {
                                                        str13 = str62;
                                                    }
                                                    if (!z) {
                                                    }
                                                }
                                            }
                                            obj10 = obj5;
                                            str13 = str62;
                                        }
                                        str62 = str13;
                                        str60 = str63;
                                        i25 = i5;
                                        obj5 = obj10;
                                        it = it10;
                                    }
                                    str8 = str60;
                                    obj6 = obj5;
                                    str9 = str62;
                                    ArrayList arrayList44 = new ArrayList();
                                    size = arrayList2.size();
                                    i3 = 0;
                                    while (i3 < size) {
                                        Object obj17 = arrayList2.get(i3);
                                        i3++;
                                        String str68 = (String) ((YouTubeCipherService$processCanonicalFormats$2$1$SigTask) obj17).params.get("s");
                                        if (str68 != null) {
                                            arrayList44.add(str68);
                                        }
                                    }
                                    listDistinct = CollectionsKt.distinct(arrayList44);
                                    ArrayList arrayList45 = new ArrayList();
                                    size2 = arrayList2.size();
                                    i4 = 0;
                                    while (i4 < size2) {
                                        Object obj18 = arrayList2.get(i4);
                                        i4++;
                                        Object obj19 = obj16;
                                        String str69 = (String) ((YouTubeCipherService$processCanonicalFormats$2$1$SigTask) obj18).params.get("url");
                                        String strExtractNParameter2 = str69 != null ? YouTubeCipherService.extractNParameter(str69) : null;
                                        if (strExtractNParameter2 != null) {
                                            arrayList45.add(strExtractNParameter2);
                                        }
                                        obj16 = obj19;
                                    }
                                    obj7 = obj16;
                                    listDistinct2 = CollectionsKt.distinct(CollectionsKt.plus((Iterable) CollectionsKt.distinct(CollectionsKt.filterNotNull(arrayList43)), (Collection) CollectionsKt.distinct(arrayList45)));
                                    ref$ObjectRef3 = new Ref$ObjectRef();
                                    ref$ObjectRef3.element = CollectionsKt.toSet(listDistinct2);
                                } catch (Throwable th4) {
                                    th = th4;
                                    Mutex mutex16 = mutex;
                                    obj3 = mutex16;
                                    obj2 = null;
                                    r1 = obj3;
                                    r1.unlock(obj2);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                mutexImpl.unlock(null);
                                throw th5;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (listDistinct.isEmpty() && listDistinct2.isEmpty()) {
                            EmptyMap emptyMap = EmptyMap.INSTANCE;
                            remoteSolveResult = new YouTubeCipherService.RemoteSolveResult(emptyMap, emptyMap);
                            list3 = listDistinct;
                            str11 = str9;
                            mutex3 = mutex;
                            obj8 = obj6;
                            youTubeCipherService5 = youTubeCipherService3;
                            ref$ObjectRef6 = ref$ObjectRef3;
                            arrayList5 = mutableList;
                            list4 = listDistinct2;
                            ref$ObjectRef7 = ref$ObjectRef2;
                            ref$ObjectRef8 = ref$ObjectRef;
                            j4 = j;
                            coroutineSingletons2 = coroutineSingletons14;
                            str12 = str7;
                            obj9 = "url";
                            arrayList6 = arrayList2;
                            try {
                                ArrayList arrayList46 = new ArrayList();
                                for (Object obj20 : list3) {
                                    long j28 = j4;
                                    try {
                                        Ref$ObjectRef ref$ObjectRef43 = ref$ObjectRef6;
                                        if (!remoteSolveResult.sigByChallenge.containsKey((String) obj20)) {
                                            arrayList46.add(obj20);
                                        }
                                        j4 = j28;
                                        ref$ObjectRef6 = ref$ObjectRef43;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        obj3 = mutex3;
                                    }
                                }
                                j5 = j4;
                                ref$ObjectRef9 = ref$ObjectRef6;
                                arrayList7 = new ArrayList();
                                it2 = list4.iterator();
                                while (it2.hasNext()) {
                                    Object next = it2.next();
                                    Iterator it11 = it2;
                                    ArrayList arrayList47 = arrayList46;
                                    if (!remoteSolveResult.nByChallenge.containsKey((String) next)) {
                                        arrayList7.add(next);
                                    }
                                    it2 = it11;
                                    arrayList46 = arrayList47;
                                }
                                ArrayList arrayList48 = arrayList46;
                                this.L$0 = mutex3;
                                this.L$1 = youTubeCipherService5;
                                this.L$2 = list;
                                this.L$3 = str4;
                                this.L$4 = arrayList5;
                                this.L$5 = ref$ObjectRef7;
                                this.L$6 = ref$ObjectRef8;
                                this.L$7 = arrayList6;
                                this.L$8 = list3;
                                this.L$12 = list4;
                                this.L$13 = ref$ObjectRef9;
                                this.L$14 = remoteSolveResult;
                                mutex4 = mutex3;
                                ref$ObjectRef10 = ref$ObjectRef7;
                                try {
                                    this.J$0 = j5;
                                    arrayList8 = arrayList5;
                                    this.label = (byte) 4;
                                    Regex regex2 = YouTubeCipherService.N_PARAMETER_REGEX;
                                    objSolveWithGitHubConfig = youTubeCipherService5.solveWithGitHubConfig(str4, arrayList48, arrayList7, this);
                                    coroutineSingletons3 = coroutineSingletons2;
                                } catch (Throwable th8) {
                                    th = th8;
                                    obj3 = mutex4;
                                    obj2 = null;
                                    r1 = obj3;
                                    r1.unlock(obj2);
                                    throw th;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                mutex4 = mutex3;
                                obj3 = mutex4;
                                obj2 = null;
                                r1 = obj3;
                                r1.unlock(obj2);
                                throw th;
                            }
                            if (objSolveWithGitHubConfig != coroutineSingletons3) {
                                return coroutineSingletons3;
                            }
                            ref$ObjectRef11 = ref$ObjectRef8;
                            ref$ObjectRef12 = ref$ObjectRef10;
                            str16 = str4;
                            j6 = j5;
                            ref$ObjectRef13 = ref$ObjectRef9;
                            arrayList9 = arrayList8;
                            mutex4 = mutex4;
                            try {
                                YouTubeCipherService.RemoteSolveResult remoteSolveResult2 = (YouTubeCipherService.RemoteSolveResult) objSolveWithGitHubConfig;
                                linkedHashMapPlus = MapsKt__MapsKt.plus(remoteSolveResult.sigByChallenge, remoteSolveResult2.sigByChallenge);
                                LinkedHashMap linkedHashMapPlus3 = MapsKt__MapsKt.plus(remoteSolveResult.nByChallenge, remoteSolveResult2.nByChallenge);
                                mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMapPlus3);
                                i6 = (linkedHashMapPlus.isEmpty() || !linkedHashMapPlus3.isEmpty()) ? 0 : 1;
                            } catch (Throwable th10) {
                                th = th10;
                                obj7 = mutex4;
                            }
                            if (arrayList6.isEmpty()) {
                                LinkedHashMap mutableMap2 = MapsKt__MapsKt.toMutableMap(linkedHashMapPlus);
                                ArrayList arrayList49 = new ArrayList();
                                for (Object obj21 : list3) {
                                    CoroutineSingletons coroutineSingletons15 = coroutineSingletons3;
                                    int i27 = i6;
                                    if (!mutableMap2.containsKey((String) obj21)) {
                                        arrayList49.add(obj21);
                                    }
                                    coroutineSingletons3 = coroutineSingletons15;
                                    i6 = i27;
                                }
                                ?? r41 = i6;
                                CoroutineSingletons coroutineSingletons16 = coroutineSingletons3;
                                try {
                                } catch (Throwable th11) {
                                    th = th11;
                                    obj3 = obj7;
                                    obj2 = null;
                                    r1 = obj3;
                                    r1.unlock(obj2);
                                    throw th;
                                }
                                if (arrayList49.isEmpty()) {
                                    YouTubeCipherService youTubeCipherService14 = youTubeCipherService5;
                                    ArrayList arrayList50 = arrayList9;
                                    j7 = j6;
                                    String str70 = str11;
                                    String str71 = str;
                                    String str72 = str2;
                                    str20 = str12;
                                    Ref$ObjectRef ref$ObjectRef44 = ref$ObjectRef12;
                                    Ref$ObjectRef ref$ObjectRef45 = ref$ObjectRef13;
                                    String str73 = str5;
                                    String str74 = str16;
                                    obj12 = obj4;
                                    List list22 = list;
                                    obj13 = obj7;
                                    Mutex mutex17 = mutex4;
                                    String str75 = str8;
                                    PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline02 = youTubeCipherService14.logger;
                                    int size4 = arrayList6.size();
                                    int size5 = list3.size();
                                    int size6 = mutableMap2.size();
                                    String strLogId = YouTubeCipherService.logId(str74);
                                    StringBuilder sb = new StringBuilder();
                                    ArrayList arrayList51 = arrayList6;
                                    sb.append("signature remote player config reused tasks=");
                                    sb.append(size4);
                                    sb.append(str73);
                                    sb.append(size5);
                                    sb.append(str71);
                                    sb.append(size6);
                                    sb.append(str75);
                                    sb.append(strLogId);
                                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str70, sb.toString(), null, 12);
                                    str21 = str71;
                                    ref$ObjectRef19 = ref$ObjectRef45;
                                    linkedHashMap = mutableMap;
                                    list7 = list22;
                                    arrayList12 = arrayList51;
                                    mutex5 = mutex17;
                                    linkedHashMap2 = mutableMap2;
                                    youTubeCipherService7 = youTubeCipherService14;
                                    coroutineSingletons4 = coroutineSingletons16;
                                    str26 = str74;
                                    str23 = str72;
                                    str27 = str70;
                                    str8 = str75;
                                    ref$ObjectRef20 = ref$ObjectRef44;
                                    arrayList13 = arrayList50;
                                    ref$ObjectRef21 = ref$ObjectRef11;
                                    i7 = r41 == true ? 1 : 0;
                                    str22 = str73;
                                    j9 = j7;
                                    while (r20.hasNext()) {
                                    }
                                    ref$ObjectRef25 = ref$ObjectRef21;
                                    linkedHashMap5 = linkedHashMap;
                                    j10 = j9;
                                    i9 = i7;
                                    ref$ObjectRef26 = ref$ObjectRef19;
                                    arrayList17 = new ArrayList();
                                    while (r6.hasNext()) {
                                    }
                                    if (!arrayList17.isEmpty()) {
                                    }
                                } else {
                                    long j29 = j6;
                                    long epochMilliseconds4 = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                                    List list23 = list4;
                                    ?? r0 = youTubeCipherService5.ejs;
                                    YouTubeCipherService youTubeCipherService15 = youTubeCipherService5;
                                    YouTubeCipherService$processCanonicalFormats$2$1$ejsN$1 youTubeCipherService$processCanonicalFormats$2$1$ejsN$1 = new YouTubeCipherService$processCanonicalFormats$2$1$ejsN$1(ref$ObjectRef11, ref$ObjectRef12, youTubeCipherService15, str16, null, (byte) 1);
                                    Ref$ObjectRef ref$ObjectRef46 = ref$ObjectRef11;
                                    Ref$ObjectRef ref$ObjectRef47 = ref$ObjectRef12;
                                    youTubeCipherService8 = youTubeCipherService15;
                                    String str76 = str16;
                                    ListBuilder listBuilderCreateListBuilder = CollectionsKt__IterablesKt.createListBuilder();
                                    listBuilderCreateListBuilder.add(ResultKt.to("sig", arrayList49));
                                    ArrayList arrayList52 = new ArrayList();
                                    for (Object obj22 : list23) {
                                        ArrayList arrayList53 = arrayList49;
                                        Ref$ObjectRef ref$ObjectRef48 = ref$ObjectRef13;
                                        if (!mutableMap.containsKey((String) obj22)) {
                                            arrayList52.add(obj22);
                                        }
                                        arrayList49 = arrayList53;
                                        ref$ObjectRef13 = ref$ObjectRef48;
                                    }
                                    ArrayList arrayList54 = arrayList49;
                                    Ref$ObjectRef ref$ObjectRef49 = ref$ObjectRef13;
                                    if (arrayList52.isEmpty()) {
                                        arrayList52 = null;
                                    }
                                    if (arrayList52 != null) {
                                        obj14 = obj4;
                                        listBuilderCreateListBuilder.add(ResultKt.to(obj14, arrayList52));
                                    } else {
                                        obj14 = obj4;
                                    }
                                    ListBuilder listBuilderBuild = CollectionsKt__IterablesKt.build(listBuilderCreateListBuilder);
                                    this.L$0 = mutex4;
                                    this.L$1 = youTubeCipherService8;
                                    this.L$2 = list;
                                    this.L$3 = str76;
                                    this.L$4 = arrayList9;
                                    this.L$5 = ref$ObjectRef47;
                                    this.L$6 = ref$ObjectRef46;
                                    this.L$7 = arrayList6;
                                    this.L$8 = list3;
                                    this.L$12 = null;
                                    ref$ObjectRef22 = ref$ObjectRef49;
                                    this.L$13 = ref$ObjectRef22;
                                    this.L$14 = null;
                                    this.L$17 = mutableMap;
                                    this.L$18 = mutableMap2;
                                    this.L$19 = arrayList54;
                                    List list24 = list;
                                    this.J$0 = j29;
                                    this.I$0 = r41 == true ? 1 : 0;
                                    j7 = j29;
                                    this.J$1 = epochMilliseconds4;
                                    this.label = (byte) 5;
                                    ref$ObjectRef23 = ref$ObjectRef46;
                                    arrayList14 = arrayList9;
                                    j8 = epochMilliseconds4;
                                    str28 = str;
                                    obj13 = obj7;
                                    ref$ObjectRef24 = ref$ObjectRef47;
                                    Mutex mutex18 = mutex4;
                                    str29 = str8;
                                    objSolve = r0.solve(str76, youTubeCipherService$processCanonicalFormats$2$1$ejsN$1, listBuilderBuild, r41, this);
                                    i8 = r41 == true ? 1 : 0;
                                    coroutineSingletons5 = coroutineSingletons16;
                                    if (objSolve == coroutineSingletons5) {
                                        return coroutineSingletons5;
                                    }
                                    list8 = list24;
                                    arrayList15 = arrayList54;
                                    mutex6 = mutex18;
                                    linkedHashMap3 = mutableMap2;
                                    str30 = str76;
                                    linkedHashMap4 = mutableMap;
                                    arrayList16 = arrayList6;
                                    try {
                                        EjsChallengeSolver.SolveResult solveResult = (EjsChallengeSolver.SolveResult) objSolve;
                                        linkedHashMap3.putAll(solveResult.sigByChallenge);
                                        linkedHashMap4.putAll(solveResult.nByChallenge);
                                        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline03 = youTubeCipherService8.logger;
                                        int size7 = arrayList16.size();
                                        int size8 = list3.size();
                                        int size9 = arrayList15.size();
                                        int size10 = solveResult.sigByChallenge.size();
                                        LinkedHashMap linkedHashMap17 = linkedHashMap4;
                                        int size11 = linkedHashMap17.size();
                                        mutex9 = mutex6;
                                        LinkedHashMap linkedHashMap18 = linkedHashMap3;
                                        long epochMilliseconds5 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j8;
                                        YouTubeCipherService youTubeCipherService16 = youTubeCipherService8;
                                        try {
                                            String strLogId2 = YouTubeCipherService.logId(str30);
                                            Ref$ObjectRef ref$ObjectRef50 = ref$ObjectRef22;
                                            StringBuilder sb2 = new StringBuilder();
                                            obj12 = obj14;
                                            sb2.append("signature EJS done tasks=");
                                            sb2.append(size7);
                                            String str77 = str5;
                                            sb2.append(str77);
                                            sb2.append(size8);
                                            String str78 = str3;
                                            sb2.append(str78);
                                            sb2.append(size9);
                                            sb2.append(str28);
                                            sb2.append(size10);
                                            sb2.append(" nRemote=");
                                            sb2.append(size11);
                                            str20 = str12;
                                            sb2.append(str20);
                                            sb2.append(epochMilliseconds5);
                                            String str79 = str2;
                                            sb2.append(str79);
                                            sb2.append(strLogId2);
                                            String str80 = str11;
                                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline03, str80, sb2.toString(), null, 12);
                                            mutex5 = mutex9;
                                            str21 = str28;
                                            str3 = str78;
                                            linkedHashMap = linkedHashMap17;
                                            arrayList12 = arrayList16;
                                            linkedHashMap2 = linkedHashMap18;
                                            list7 = list8;
                                            youTubeCipherService7 = youTubeCipherService16;
                                            ref$ObjectRef19 = ref$ObjectRef50;
                                            coroutineSingletons4 = coroutineSingletons5;
                                            str26 = str30;
                                            str22 = str77;
                                            arrayList13 = arrayList14;
                                            i7 = i8;
                                            str23 = str79;
                                            str27 = str80;
                                            str8 = str29;
                                            ref$ObjectRef20 = ref$ObjectRef24;
                                            ref$ObjectRef21 = ref$ObjectRef23;
                                            j9 = j7;
                                            try {
                                                for (YouTubeCipherService$processCanonicalFormats$2$1$SigTask youTubeCipherService$processCanonicalFormats$2$1$SigTask : arrayList12) {
                                                    try {
                                                        int i28 = i7;
                                                        long j30 = j9;
                                                        LinkedHashMap linkedHashMap19 = youTubeCipherService$processCanonicalFormats$2$1$SigTask.params;
                                                        int i29 = youTubeCipherService$processCanonicalFormats$2$1$SigTask.index;
                                                        LinkedHashMap linkedHashMap20 = linkedHashMap;
                                                        String str81 = (String) linkedHashMap19.get(obj13);
                                                        if (str81 == null) {
                                                            i7 = i28;
                                                            linkedHashMap = linkedHashMap20;
                                                        } else {
                                                            String str82 = (String) linkedHashMap2.get(str81);
                                                            if (str82 != null) {
                                                                Ref$ObjectRef ref$ObjectRef51 = ref$ObjectRef19;
                                                                Object obj23 = obj9;
                                                                obj15 = obj23;
                                                                String str83 = (String) linkedHashMap19.get(obj23);
                                                                if (str83 == null) {
                                                                    ref$ObjectRef19 = ref$ObjectRef51;
                                                                } else {
                                                                    Ref$ObjectRef ref$ObjectRef52 = ref$ObjectRef21;
                                                                    Object obj24 = obj8;
                                                                    String str84 = (String) linkedHashMap19.get(obj24);
                                                                    if (str84 == null) {
                                                                        str84 = "signature";
                                                                    }
                                                                    String strAppendQueryParameter$com_github_MetrolistGroup_innertubex = YouTubeCipherService.appendQueryParameter$com_github_MetrolistGroup_innertubex(str83, str84, str82);
                                                                    if (strAppendQueryParameter$com_github_MetrolistGroup_innertubex != null) {
                                                                        PlayerResponse.StreamingData.Format format2 = (PlayerResponse.StreamingData.Format) arrayList13.get(i29);
                                                                        arrayList13.set(i29, youTubeCipherService$processCanonicalFormats$2$1$SigTask.useSignatureCipherField ? PlayerResponse.StreamingData.Format.copy$default(format2, strAppendQueryParameter$com_github_MetrolistGroup_innertubex, 393213) : PlayerResponse.StreamingData.Format.copy$default(format2, strAppendQueryParameter$com_github_MetrolistGroup_innertubex, 262141));
                                                                    }
                                                                    obj8 = obj24;
                                                                    ref$ObjectRef19 = ref$ObjectRef51;
                                                                    i7 = i28;
                                                                    ref$ObjectRef21 = ref$ObjectRef52;
                                                                    linkedHashMap = linkedHashMap20;
                                                                    obj9 = obj15;
                                                                }
                                                            } else {
                                                                obj15 = obj9;
                                                            }
                                                            i7 = i28;
                                                            linkedHashMap = linkedHashMap20;
                                                            obj9 = obj15;
                                                        }
                                                        j9 = j30;
                                                    } catch (Throwable th12) {
                                                        th = th12;
                                                        obj3 = mutex5;
                                                    }
                                                }
                                                ref$ObjectRef25 = ref$ObjectRef21;
                                                linkedHashMap5 = linkedHashMap;
                                                j10 = j9;
                                                i9 = i7;
                                                ref$ObjectRef26 = ref$ObjectRef19;
                                                arrayList17 = new ArrayList();
                                                for (Object obj25 : arrayList12) {
                                                    YouTubeCipherService$processCanonicalFormats$2$1$SigTask youTubeCipherService$processCanonicalFormats$2$1$SigTask2 = (YouTubeCipherService$processCanonicalFormats$2$1$SigTask) obj25;
                                                    if (youTubeCipherService$processCanonicalFormats$2$1$SigTask2.params.get(obj13) != null && linkedHashMap2.get(youTubeCipherService$processCanonicalFormats$2$1$SigTask2.params.get(obj13)) == null) {
                                                        arrayList17.add(obj25);
                                                    }
                                                }
                                            } catch (Throwable th13) {
                                                th = th13;
                                                obj3 = mutex5;
                                            }
                                        } catch (Throwable th14) {
                                            th = th14;
                                            obj3 = mutex9;
                                            obj2 = null;
                                            r1 = obj3;
                                            r1.unlock(obj2);
                                            throw th;
                                        }
                                    } catch (Throwable th15) {
                                        th = th15;
                                        mutex9 = mutex6;
                                    }
                                    if (!arrayList17.isEmpty()) {
                                        try {
                                            epochMilliseconds2 = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                                            this.L$0 = mutex5;
                                            this.L$1 = youTubeCipherService7;
                                            this.L$2 = list7;
                                            this.L$3 = str26;
                                            this.L$4 = arrayList13;
                                            this.L$5 = ref$ObjectRef20;
                                            ref$ObjectRef27 = ref$ObjectRef25;
                                            this.L$6 = ref$ObjectRef27;
                                            this.L$7 = null;
                                            this.L$8 = null;
                                            this.L$12 = null;
                                            this.L$13 = ref$ObjectRef26;
                                            this.L$14 = null;
                                            this.L$17 = linkedHashMap5;
                                            this.L$18 = null;
                                            this.L$19 = null;
                                            this.L$20 = arrayList17;
                                            arrayList18 = arrayList13;
                                            j11 = j10;
                                            this.J$0 = j11;
                                            mutex7 = mutex5;
                                            try {
                                                this.I$0 = i9;
                                                this.J$1 = epochMilliseconds2;
                                                this.label = (byte) 6;
                                                objInvokeSuspend$lambda$0$playerCode = invokeSuspend$lambda$0$playerCode(ref$ObjectRef27, ref$ObjectRef20, youTubeCipherService7, str26, this);
                                                coroutineSingletons = coroutineSingletons4;
                                            } catch (Throwable th16) {
                                                th = th16;
                                                obj3 = mutex7;
                                                obj2 = null;
                                                r1 = obj3;
                                                r1.unlock(obj2);
                                                throw th;
                                            }
                                        } catch (Throwable th17) {
                                            th = th17;
                                            mutex7 = mutex5;
                                            obj3 = mutex7;
                                            obj2 = null;
                                            r1 = obj3;
                                            r1.unlock(obj2);
                                            throw th;
                                        }
                                        if (objInvokeSuspend$lambda$0$playerCode != coroutineSingletons) {
                                            obj = objInvokeSuspend$lambda$0$playerCode;
                                            arrayList19 = arrayList17;
                                            coroutineSingletons6 = coroutineSingletons;
                                            linkedHashMap6 = linkedHashMap5;
                                            i10 = i9;
                                            ref$ObjectRef28 = ref$ObjectRef20;
                                            mutex8 = mutex7;
                                            ref$ObjectRef16 = ref$ObjectRef26;
                                            j12 = epochMilliseconds2;
                                            try {
                                                str31 = (String) obj;
                                            } catch (Throwable th18) {
                                                th = th18;
                                                mutex7 = mutex8;
                                                obj3 = mutex7;
                                                obj2 = null;
                                                r1 = obj3;
                                                r1.unlock(obj2);
                                                throw th;
                                            }
                                            if (str31 == null) {
                                                this.L$0 = mutex8;
                                                this.L$1 = youTubeCipherService7;
                                                this.L$2 = list7;
                                                this.L$3 = str26;
                                                this.L$4 = arrayList18;
                                                this.L$5 = ref$ObjectRef28;
                                                this.L$6 = ref$ObjectRef27;
                                                mutex10 = mutex8;
                                                this.L$7 = null;
                                                this.L$8 = null;
                                                this.L$12 = null;
                                                this.L$13 = ref$ObjectRef16;
                                                this.L$14 = null;
                                                this.L$17 = linkedHashMap6;
                                                this.L$18 = null;
                                                this.L$19 = null;
                                                this.L$20 = arrayList19;
                                                this.L$21 = null;
                                                this.J$0 = j11;
                                                this.I$0 = i10;
                                                arrayList20 = arrayList19;
                                                long j31 = j12;
                                                this.J$1 = j31;
                                                j12 = j31;
                                                this.label = (byte) 7;
                                                Regex regex3 = YouTubeCipherService.N_PARAMETER_REGEX;
                                                orCreateSolver = youTubeCipherService7.getOrCreateSolver(str26, str31, this);
                                                coroutineSingletons14 = coroutineSingletons6;
                                                if (orCreateSolver != coroutineSingletons14) {
                                                    ref$ObjectRef31 = ref$ObjectRef28;
                                                    cachedSolver2 = (YouTubeCipherService.CachedSolver) orCreateSolver;
                                                    ref$ObjectRef29 = ref$ObjectRef31;
                                                    ref$ObjectRef30 = ref$ObjectRef27;
                                                    youTubeCipherService5 = youTubeCipherService7;
                                                    i6 = i10;
                                                    str32 = str26;
                                                    j6 = j11;
                                                    list = list7;
                                                    arrayList19 = arrayList20;
                                                    mutableMap = linkedHashMap6;
                                                    ArrayList arrayList55 = arrayList18;
                                                    if (cachedSolver2 != null) {
                                                        coroutineSingletons7 = coroutineSingletons14;
                                                        it3 = arrayList19.iterator();
                                                        arrayList21 = arrayList19;
                                                        i11 = i6;
                                                        j13 = j6;
                                                        ref$ObjectRef32 = ref$ObjectRef30;
                                                        cachedSolver3 = cachedSolver2;
                                                        ref$ObjectRef33 = ref$ObjectRef16;
                                                        ref$ObjectRef34 = ref$ObjectRef29;
                                                        youTubeCipherService9 = youTubeCipherService5;
                                                        arrayList22 = arrayList55;
                                                        mutex11 = mutex10;
                                                        try {
                                                            if (it3.hasNext()) {
                                                                try {
                                                                    int i30 = i11;
                                                                    YouTubeCipherService$processCanonicalFormats$2$1$SigTask youTubeCipherService$processCanonicalFormats$2$1$SigTask3 = (YouTubeCipherService$processCanonicalFormats$2$1$SigTask) it3.next();
                                                                    long j32 = j13;
                                                                    PlayerResponse.StreamingData.Format format3 = (PlayerResponse.StreamingData.Format) arrayList22.get(youTubeCipherService$processCanonicalFormats$2$1$SigTask3.index);
                                                                    int i31 = youTubeCipherService$processCanonicalFormats$2$1$SigTask3.index;
                                                                    this.L$0 = mutex11;
                                                                    this.L$1 = youTubeCipherService9;
                                                                    this.L$2 = list;
                                                                    this.L$3 = str32;
                                                                    this.L$4 = arrayList22;
                                                                    this.L$5 = ref$ObjectRef34;
                                                                    this.L$6 = ref$ObjectRef32;
                                                                    this.L$7 = null;
                                                                    this.L$8 = null;
                                                                    this.L$12 = null;
                                                                    this.L$13 = ref$ObjectRef33;
                                                                    this.L$14 = null;
                                                                    this.L$17 = mutableMap;
                                                                    this.L$18 = null;
                                                                    this.L$19 = null;
                                                                    this.L$20 = arrayList21;
                                                                    this.L$21 = cachedSolver3;
                                                                    it5 = it3;
                                                                    this.L$22 = it5;
                                                                    this.L$23 = arrayList22;
                                                                    arrayList28 = arrayList22;
                                                                    this.L$24 = null;
                                                                    this.L$25 = null;
                                                                    this.J$0 = j32;
                                                                    this.I$0 = i30;
                                                                    this.I$1 = i31;
                                                                    i14 = i30;
                                                                    long j33 = j12;
                                                                    this.J$1 = j33;
                                                                    this.label = (byte) 8;
                                                                    Regex regex4 = YouTubeCipherService.N_PARAMETER_REGEX;
                                                                    objProcessFormatWithSolver = youTubeCipherService9.processFormatWithSolver(cachedSolver3, format3, this);
                                                                    coroutineSingletons10 = coroutineSingletons7;
                                                                    if (objProcessFormatWithSolver == coroutineSingletons10) {
                                                                        return coroutineSingletons10;
                                                                    }
                                                                    i15 = i31;
                                                                    j19 = j33;
                                                                    j20 = j32;
                                                                    list11 = arrayList28;
                                                                    mutex11 = mutex13;
                                                                    ref$ObjectRef38 = ref$ObjectRef33;
                                                                    ref$ObjectRef39 = ref$ObjectRef32;
                                                                    list12 = list;
                                                                    arrayList29 = arrayList21;
                                                                    ref$ObjectRef40 = ref$ObjectRef34;
                                                                    str41 = str40;
                                                                    try {
                                                                        list11.set(i15, objProcessFormatWithSolver);
                                                                        str32 = str41;
                                                                        ref$ObjectRef34 = ref$ObjectRef40;
                                                                        arrayList21 = arrayList29;
                                                                        list = list12;
                                                                        ref$ObjectRef32 = ref$ObjectRef39;
                                                                        coroutineSingletons7 = coroutineSingletons10;
                                                                        it3 = it5;
                                                                        arrayList22 = arrayList28;
                                                                        j13 = j20;
                                                                        ref$ObjectRef33 = ref$ObjectRef38;
                                                                        i11 = i14;
                                                                        j12 = j19;
                                                                        if (it3.hasNext()) {
                                                                            int i32 = i11;
                                                                            ArrayList arrayList56 = arrayList22;
                                                                            mutex13 = mutex11;
                                                                            String str85 = str32;
                                                                            long j34 = j13;
                                                                            CoroutineSingletons coroutineSingletons17 = coroutineSingletons7;
                                                                            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline04 = youTubeCipherService9.logger;
                                                                            int size12 = arrayList21.size();
                                                                            YouTubeCipherService youTubeCipherService17 = youTubeCipherService9;
                                                                            long epochMilliseconds6 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j12;
                                                                            String strLogId3 = YouTubeCipherService.logId(str85);
                                                                            StringBuilder sb3 = new StringBuilder();
                                                                            sb3.append("signature fallback done failed=");
                                                                            sb3.append(size12);
                                                                            sb3.append(str20);
                                                                            sb3.append(epochMilliseconds6);
                                                                            String str86 = str23;
                                                                            sb3.append(str86);
                                                                            sb3.append(strLogId3);
                                                                            String str87 = str27;
                                                                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline04, str87, sb3.toString(), null, 12);
                                                                            str25 = str85;
                                                                            str23 = str86;
                                                                            youTubeCipherService5 = youTubeCipherService17;
                                                                            ref$ObjectRef18 = ref$ObjectRef32;
                                                                            coroutineSingletons14 = coroutineSingletons17;
                                                                            arrayList11 = arrayList56;
                                                                            mutex5 = mutex13;
                                                                            i6 = i32;
                                                                            str24 = str87;
                                                                            ref$ObjectRef17 = ref$ObjectRef34;
                                                                            ref$ObjectRef16 = ref$ObjectRef33;
                                                                            j6 = j34;
                                                                            arrayList23 = new ArrayList();
                                                                            it4 = arrayList11.iterator();
                                                                            coroutineSingletons8 = coroutineSingletons14;
                                                                            int i33 = 0;
                                                                            while (it4.hasNext()) {
                                                                                int i34 = i33 + 1;
                                                                                int i35 = i6;
                                                                                String str88 = ((PlayerResponse.StreamingData.Format) it4.next()).url;
                                                                                if (str88 == null) {
                                                                                    j18 = j6;
                                                                                } else {
                                                                                    Regex regex5 = YouTubeCipherService.N_PARAMETER_REGEX;
                                                                                    youTubeCipherService5.getClass();
                                                                                    j18 = j6;
                                                                                    String strExtractNParameter3 = YouTubeCipherService.extractNParameter(str88);
                                                                                    if (strExtractNParameter3 != null) {
                                                                                        arrayList23.add(new YouTubeCipherService$processCanonicalFormats$2$1$NTask(i33, str88, strExtractNParameter3));
                                                                                    }
                                                                                }
                                                                                i33 = i34;
                                                                                i6 = i35;
                                                                                j6 = j18;
                                                                            }
                                                                            int i36 = i6;
                                                                            j14 = j6;
                                                                            if (!arrayList23.isEmpty()) {
                                                                                str33 = str20;
                                                                                String str89 = str25;
                                                                                str34 = str24;
                                                                                str35 = str23;
                                                                                arrayList24 = arrayList11;
                                                                                str36 = str89;
                                                                                j15 = j14;
                                                                                String str90 = str8;
                                                                                list17 = CollectionsKt.toList(arrayList24);
                                                                                it8 = list.iterator();
                                                                                int i37 = 0;
                                                                                while (it8.hasNext()) {
                                                                                }
                                                                                long j35 = j15;
                                                                                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline05 = youTubeCipherService5.logger;
                                                                                int size13 = list.size();
                                                                                if (list17.isEmpty()) {
                                                                                }
                                                                                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline05, str34, "processFormats done formats=" + size13 + " usableAudio=" + i20 + str33 + (InstantJvmKt.systemClock.now().toEpochMilliseconds() - j35) + str35 + YouTubeCipherService.logId(str36), null, 12);
                                                                                mutex5.unlock(null);
                                                                                return list17;
                                                                            }
                                                                            ArrayList arrayList57 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList23, 10));
                                                                            int size14 = arrayList23.size();
                                                                            int i38 = 0;
                                                                            while (i38 < size14) {
                                                                                Object obj26 = arrayList23.get(i38);
                                                                                i38++;
                                                                                arrayList57.add(((YouTubeCipherService$processCanonicalFormats$2$1$NTask) obj26).nValue);
                                                                            }
                                                                            List listDistinct3 = CollectionsKt.distinct(arrayList57);
                                                                            LinkedHashMap mutableMap3 = MapsKt__MapsKt.toMutableMap(mutableMap);
                                                                            ArrayList arrayList58 = new ArrayList();
                                                                            Iterator it12 = listDistinct3.iterator();
                                                                            while (it12.hasNext()) {
                                                                                Iterator it13 = it12;
                                                                                Object next2 = it13.next();
                                                                                List list25 = listDistinct3;
                                                                                String str91 = (String) next2;
                                                                                if (mutableMap3.containsKey(str91)) {
                                                                                    linkedHashMap10 = mutableMap3;
                                                                                } else {
                                                                                    linkedHashMap10 = mutableMap3;
                                                                                    if (!((Set) ref$ObjectRef16.element).contains(str91)) {
                                                                                        arrayList58.add(next2);
                                                                                    }
                                                                                }
                                                                                it12 = it13;
                                                                                listDistinct3 = list25;
                                                                                mutableMap3 = linkedHashMap10;
                                                                            }
                                                                            List list26 = listDistinct3;
                                                                            LinkedHashMap linkedHashMap21 = mutableMap3;
                                                                            if (arrayList58.isEmpty()) {
                                                                                str37 = str23;
                                                                                mutex7 = mutex5;
                                                                                str38 = str21;
                                                                                str39 = str25;
                                                                                ref$ObjectRef35 = ref$ObjectRef18;
                                                                                linkedHashMap7 = linkedHashMap21;
                                                                                linkedHashMap8 = mutableMap;
                                                                                ref$ObjectRef36 = ref$ObjectRef17;
                                                                                list9 = list26;
                                                                                i12 = i36;
                                                                                arrayList25 = arrayList23;
                                                                                mutex11 = mutex7;
                                                                                long j36 = j14;
                                                                                arrayList32 = new ArrayList();
                                                                                while (r17.hasNext()) {
                                                                                }
                                                                                String str92 = str38;
                                                                                String str93 = str37;
                                                                                if (arrayList32.isEmpty()) {
                                                                                }
                                                                            } else {
                                                                                long epochMilliseconds7 = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                                                                                this.L$0 = mutex5;
                                                                                this.L$1 = youTubeCipherService5;
                                                                                this.L$2 = list;
                                                                                this.L$3 = str25;
                                                                                this.L$4 = arrayList11;
                                                                                this.L$5 = ref$ObjectRef17;
                                                                                this.L$6 = ref$ObjectRef18;
                                                                                this.L$7 = null;
                                                                                this.L$8 = null;
                                                                                this.L$12 = null;
                                                                                this.L$13 = null;
                                                                                this.L$14 = null;
                                                                                this.L$17 = mutableMap;
                                                                                this.L$18 = arrayList23;
                                                                                this.L$19 = list26;
                                                                                this.L$20 = linkedHashMap21;
                                                                                this.L$21 = arrayList58;
                                                                                Mutex mutex19 = mutex5;
                                                                                this.L$22 = null;
                                                                                this.L$23 = null;
                                                                                this.L$24 = null;
                                                                                this.L$25 = null;
                                                                                this.J$0 = j14;
                                                                                this.I$0 = i36;
                                                                                this.J$1 = epochMilliseconds7;
                                                                                this.label = (byte) 9;
                                                                                Regex regex6 = YouTubeCipherService.N_PARAMETER_REGEX;
                                                                                EmptyList emptyList4 = emptyList;
                                                                                Object objSolveWithZemerConfig2 = youTubeCipherService5.solveWithZemerConfig(str25, emptyList4, arrayList58, this);
                                                                                if (objSolveWithZemerConfig2 == coroutineSingletons8) {
                                                                                    return coroutineSingletons8;
                                                                                }
                                                                                list10 = list26;
                                                                                i13 = i36;
                                                                                j16 = epochMilliseconds7;
                                                                                ref$ObjectRef37 = ref$ObjectRef18;
                                                                                mutex12 = mutex19;
                                                                                arrayList26 = arrayList58;
                                                                                emptyList2 = emptyList4;
                                                                                coroutineSingletons9 = coroutineSingletons8;
                                                                                linkedHashMap9 = linkedHashMap21;
                                                                                arrayList27 = arrayList23;
                                                                                obj = objSolveWithZemerConfig2;
                                                                                j17 = j14;
                                                                                try {
                                                                                    Map map4 = ((YouTubeCipherService.RemoteSolveResult) obj).nByChallenge;
                                                                                    long j37 = j17;
                                                                                    ArrayList arrayList59 = new ArrayList();
                                                                                    it6 = arrayList26.iterator();
                                                                                    while (it6.hasNext()) {
                                                                                        Iterator it14 = it6;
                                                                                        try {
                                                                                            Object next3 = it14.next();
                                                                                            LinkedHashMap linkedHashMap22 = linkedHashMap9;
                                                                                            if (!map4.containsKey((String) next3)) {
                                                                                                arrayList59.add(next3);
                                                                                            }
                                                                                            it6 = it14;
                                                                                            linkedHashMap9 = linkedHashMap22;
                                                                                        } catch (Throwable th19) {
                                                                                            th = th19;
                                                                                            obj3 = mutex12;
                                                                                        }
                                                                                    }
                                                                                    LinkedHashMap linkedHashMap23 = linkedHashMap9;
                                                                                    this.L$0 = mutex12;
                                                                                    this.L$1 = youTubeCipherService5;
                                                                                    this.L$2 = list;
                                                                                    this.L$3 = str25;
                                                                                    this.L$4 = arrayList11;
                                                                                    this.L$5 = ref$ObjectRef17;
                                                                                    this.L$6 = ref$ObjectRef37;
                                                                                    this.L$7 = null;
                                                                                    this.L$8 = null;
                                                                                    this.L$12 = null;
                                                                                    this.L$13 = null;
                                                                                    this.L$14 = null;
                                                                                    this.L$17 = mutableMap;
                                                                                    this.L$18 = arrayList27;
                                                                                    this.L$19 = list10;
                                                                                    this.L$20 = linkedHashMap23;
                                                                                    ArrayList arrayList60 = arrayList26;
                                                                                    this.L$21 = arrayList60;
                                                                                    this.L$22 = map4;
                                                                                    mutex7 = mutex12;
                                                                                    arrayList30 = arrayList60;
                                                                                    this.J$0 = j37;
                                                                                    int i39 = i13;
                                                                                    this.I$0 = i39;
                                                                                    j14 = j37;
                                                                                    j21 = j16;
                                                                                    this.J$1 = j21;
                                                                                    i16 = i39;
                                                                                    this.label = (byte) 10;
                                                                                    Regex regex7 = YouTubeCipherService.N_PARAMETER_REGEX;
                                                                                    objSolveWithGitHubConfig2 = youTubeCipherService5.solveWithGitHubConfig(str25, emptyList2, arrayList59, this);
                                                                                    coroutineSingletons11 = coroutineSingletons9;
                                                                                    if (objSolveWithGitHubConfig2 != coroutineSingletons11) {
                                                                                        return coroutineSingletons11;
                                                                                    }
                                                                                    arrayList31 = arrayList27;
                                                                                    list13 = list10;
                                                                                    linkedHashMap11 = linkedHashMap23;
                                                                                    map3 = map4;
                                                                                    linkedHashMapPlus2 = MapsKt__MapsKt.plus(map3, ((YouTubeCipherService.RemoteSolveResult) objSolveWithGitHubConfig2).nByChallenge);
                                                                                    linkedHashMap11.putAll(linkedHashMapPlus2);
                                                                                    if (linkedHashMapPlus2.isEmpty()) {
                                                                                        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline06 = youTubeCipherService5.logger;
                                                                                        int size15 = arrayList31.size();
                                                                                        youTubeCipherService11 = youTubeCipherService5;
                                                                                        int size16 = arrayList30.size();
                                                                                        coroutineSingletons8 = coroutineSingletons11;
                                                                                        int size17 = linkedHashMapPlus2.size();
                                                                                        long epochMilliseconds8 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j21;
                                                                                        str50 = str25;
                                                                                        String strLogId4 = YouTubeCipherService.logId(str50);
                                                                                        linkedHashMap15 = linkedHashMap11;
                                                                                        StringBuilder sb4 = new StringBuilder();
                                                                                        list15 = list;
                                                                                        sb4.append("n remote config done tasks=");
                                                                                        sb4.append(size15);
                                                                                        sb4.append(" requested=");
                                                                                        sb4.append(size16);
                                                                                        str38 = str21;
                                                                                        sb4.append(str38);
                                                                                        sb4.append(size17);
                                                                                        sb4.append(str20);
                                                                                        sb4.append(epochMilliseconds8);
                                                                                        str37 = str23;
                                                                                        sb4.append(str37);
                                                                                        sb4.append(strLogId4);
                                                                                        str51 = str24;
                                                                                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline06, str51, sb4.toString(), null, 12);
                                                                                    } else {
                                                                                        youTubeCipherService11 = youTubeCipherService5;
                                                                                        coroutineSingletons8 = coroutineSingletons11;
                                                                                        str50 = str25;
                                                                                        linkedHashMap15 = linkedHashMap11;
                                                                                        list15 = list;
                                                                                        str51 = str24;
                                                                                        str38 = str21;
                                                                                        str37 = str23;
                                                                                    }
                                                                                    str39 = str50;
                                                                                    str24 = str51;
                                                                                    ref$ObjectRef35 = ref$ObjectRef37;
                                                                                    linkedHashMap8 = mutableMap;
                                                                                    ref$ObjectRef36 = ref$ObjectRef17;
                                                                                    arrayList25 = arrayList31;
                                                                                    i12 = i16;
                                                                                    youTubeCipherService5 = youTubeCipherService11;
                                                                                    linkedHashMap7 = linkedHashMap15;
                                                                                    list = list15;
                                                                                    list9 = list13;
                                                                                    mutex11 = mutex7;
                                                                                    long j362 = j14;
                                                                                    try {
                                                                                        arrayList32 = new ArrayList();
                                                                                        for (Object obj27 : list9) {
                                                                                            String str94 = str38;
                                                                                            String str95 = str37;
                                                                                            if (!linkedHashMap7.containsKey((String) obj27)) {
                                                                                                arrayList32.add(obj27);
                                                                                            }
                                                                                            str38 = str94;
                                                                                            str37 = str95;
                                                                                        }
                                                                                        String str922 = str38;
                                                                                        String str932 = str37;
                                                                                        if (arrayList32.isEmpty()) {
                                                                                            mutex14 = mutex11;
                                                                                            int i40 = i12;
                                                                                            LinkedHashMap linkedHashMap24 = linkedHashMap7;
                                                                                            list14 = list;
                                                                                            str42 = str24;
                                                                                            str43 = str932;
                                                                                            String str96 = str39;
                                                                                            str44 = str20;
                                                                                            LinkedHashMap linkedHashMap25 = linkedHashMap8;
                                                                                            YouTubeCipherService youTubeCipherService18 = youTubeCipherService5;
                                                                                            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline07 = youTubeCipherService18.logger;
                                                                                            int size18 = arrayList25.size();
                                                                                            int size19 = list9.size();
                                                                                            int size20 = linkedHashMap25.size();
                                                                                            String strLogId5 = YouTubeCipherService.logId(str96);
                                                                                            StringBuilder sb5 = new StringBuilder();
                                                                                            sb5.append("n prior cipher pass reused tasks=");
                                                                                            sb5.append(size18);
                                                                                            sb5.append(str22);
                                                                                            sb5.append(size19);
                                                                                            sb5.append(str922);
                                                                                            sb5.append(size20);
                                                                                            str45 = str8;
                                                                                            sb5.append(str45);
                                                                                            sb5.append(strLogId5);
                                                                                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline07, str42, sb5.toString(), null, 12);
                                                                                            str46 = str96;
                                                                                            youTubeCipherService5 = youTubeCipherService18;
                                                                                            linkedHashMap12 = linkedHashMap24;
                                                                                            i17 = i40;
                                                                                            j15 = j362;
                                                                                            ref$ObjectRef41 = ref$ObjectRef36;
                                                                                            list16 = list14;
                                                                                            Mutex mutex20 = mutex14;
                                                                                            Ref$ObjectRef ref$ObjectRef53 = ref$ObjectRef35;
                                                                                            while (r17.hasNext()) {
                                                                                            }
                                                                                            Ref$ObjectRef ref$ObjectRef54 = ref$ObjectRef53;
                                                                                            str52 = str42;
                                                                                            str8 = str45;
                                                                                            str53 = str43;
                                                                                            str54 = str44;
                                                                                            arrayList34 = new ArrayList();
                                                                                            while (r6.hasNext()) {
                                                                                            }
                                                                                            if (arrayList34.isEmpty()) {
                                                                                            }
                                                                                        } else {
                                                                                            long epochMilliseconds9 = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                                                                                            String str97 = str20;
                                                                                            EjsChallengeSolver ejsChallengeSolver = youTubeCipherService5.ejs;
                                                                                            YouTubeCipherService youTubeCipherService19 = youTubeCipherService5;
                                                                                            YouTubeCipherService$processCanonicalFormats$2$1$ejsN$1 youTubeCipherService$processCanonicalFormats$2$1$ejsN$12 = new YouTubeCipherService$processCanonicalFormats$2$1$ejsN$1(ref$ObjectRef35, ref$ObjectRef36, youTubeCipherService19, str39, null, (byte) 0);
                                                                                            Ref$ObjectRef ref$ObjectRef55 = ref$ObjectRef35;
                                                                                            Ref$ObjectRef ref$ObjectRef56 = ref$ObjectRef36;
                                                                                            String str98 = str39;
                                                                                            List listListOf = CollectionsKt__IterablesKt.listOf(ResultKt.to(obj12, arrayList32));
                                                                                            boolean z3 = i12 != 0;
                                                                                            this.L$0 = mutex11;
                                                                                            this.L$1 = youTubeCipherService19;
                                                                                            this.L$2 = list;
                                                                                            this.L$3 = str98;
                                                                                            this.L$4 = arrayList11;
                                                                                            this.L$5 = ref$ObjectRef56;
                                                                                            this.L$6 = ref$ObjectRef55;
                                                                                            this.L$7 = null;
                                                                                            this.L$8 = null;
                                                                                            this.L$12 = null;
                                                                                            this.L$13 = null;
                                                                                            this.L$14 = null;
                                                                                            this.L$17 = linkedHashMap8;
                                                                                            this.L$18 = arrayList25;
                                                                                            this.L$19 = list9;
                                                                                            this.L$20 = linkedHashMap7;
                                                                                            this.L$21 = null;
                                                                                            this.L$22 = arrayList32;
                                                                                            this.L$23 = null;
                                                                                            this.L$24 = null;
                                                                                            this.L$25 = null;
                                                                                            LinkedHashMap linkedHashMap26 = linkedHashMap7;
                                                                                            this.J$0 = j362;
                                                                                            this.I$0 = i12;
                                                                                            mutex14 = mutex11;
                                                                                            int i41 = i12;
                                                                                            this.J$1 = epochMilliseconds9;
                                                                                            this.label = (byte) 11;
                                                                                            ref$ObjectRef35 = ref$ObjectRef55;
                                                                                            j22 = epochMilliseconds9;
                                                                                            str47 = str3;
                                                                                            str42 = str24;
                                                                                            coroutineSingletons12 = coroutineSingletons8;
                                                                                            youTubeCipherService10 = youTubeCipherService19;
                                                                                            str48 = str922;
                                                                                            str43 = str932;
                                                                                            linkedHashMap13 = linkedHashMap8;
                                                                                            boolean z4 = z3;
                                                                                            list14 = list;
                                                                                            str44 = str97;
                                                                                            objSolve2 = ejsChallengeSolver.solve(str98, youTubeCipherService$processCanonicalFormats$2$1$ejsN$12, listListOf, z4, this);
                                                                                            if (objSolve2 == coroutineSingletons12) {
                                                                                                return coroutineSingletons12;
                                                                                            }
                                                                                            linkedHashMap14 = linkedHashMap26;
                                                                                            i18 = i41;
                                                                                            j23 = j362;
                                                                                            ref$ObjectRef42 = ref$ObjectRef56;
                                                                                            str49 = str98;
                                                                                            arrayList33 = arrayList32;
                                                                                            EjsChallengeSolver.SolveResult solveResult2 = (EjsChallengeSolver.SolveResult) objSolve2;
                                                                                            ArrayList arrayList61 = arrayList33;
                                                                                            linkedHashMap14.putAll(solveResult2.nByChallenge);
                                                                                            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline08 = youTubeCipherService10.logger;
                                                                                            Ref$ObjectRef ref$ObjectRef57 = ref$ObjectRef42;
                                                                                            int size21 = arrayList25.size();
                                                                                            int size22 = list9.size();
                                                                                            LinkedHashMap linkedHashMap27 = linkedHashMap14;
                                                                                            int size23 = arrayList61.size();
                                                                                            int size24 = solveResult2.nByChallenge.size();
                                                                                            int i42 = i18;
                                                                                            int size25 = linkedHashMap13.size();
                                                                                            ArrayList arrayList62 = arrayList11;
                                                                                            YouTubeCipherService youTubeCipherService20 = youTubeCipherService10;
                                                                                            coroutineSingletons8 = coroutineSingletons12;
                                                                                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline08, str42, "n EJS done tasks=" + size21 + str22 + size22 + str47 + size23 + str48 + size24 + " reused=" + size25 + str44 + (InstantJvmKt.systemClock.now().toEpochMilliseconds() - j22) + str43 + YouTubeCipherService.logId(str49), null, 12);
                                                                                            i17 = i42;
                                                                                            ref$ObjectRef41 = ref$ObjectRef57;
                                                                                            arrayList11 = arrayList62;
                                                                                            linkedHashMap12 = linkedHashMap27;
                                                                                            j15 = j23;
                                                                                            str46 = str49;
                                                                                            arrayList25 = arrayList25;
                                                                                            str45 = str8;
                                                                                            youTubeCipherService5 = youTubeCipherService20;
                                                                                            list16 = list14;
                                                                                            Mutex mutex202 = mutex14;
                                                                                            Ref$ObjectRef ref$ObjectRef532 = ref$ObjectRef35;
                                                                                            for (YouTubeCipherService$processCanonicalFormats$2$1$NTask youTubeCipherService$processCanonicalFormats$2$1$NTask : arrayList25) {
                                                                                                String str99 = str45;
                                                                                                String str100 = str42;
                                                                                                String str101 = youTubeCipherService$processCanonicalFormats$2$1$NTask.nValue;
                                                                                                String str102 = str43;
                                                                                                String str103 = youTubeCipherService$processCanonicalFormats$2$1$NTask.url;
                                                                                                int i43 = youTubeCipherService$processCanonicalFormats$2$1$NTask.index;
                                                                                                String str104 = (String) linkedHashMap12.get(str101);
                                                                                                if (str104 != null) {
                                                                                                    String str105 = str44;
                                                                                                    PlayerResponse.StreamingData.Format format4 = (PlayerResponse.StreamingData.Format) arrayList11.get(i43);
                                                                                                    Ref$ObjectRef ref$ObjectRef58 = ref$ObjectRef532;
                                                                                                    MatcherMatchResult matcherMatchResultFindNParameter = YouTubeCipherService.findNParameter(str103);
                                                                                                    if (matcherMatchResultFindNParameter != null && (strReplaceQueryParameter$com_github_MetrolistGroup_innertubex = YouTubeCipherService.replaceQueryParameter$com_github_MetrolistGroup_innertubex(str103, matcherMatchResultFindNParameter, str104)) != null) {
                                                                                                        arrayList11.set(i43, PlayerResponse.StreamingData.Format.copy$default(format4, strReplaceQueryParameter$com_github_MetrolistGroup_innertubex, 524285));
                                                                                                    }
                                                                                                    ref$ObjectRef532 = ref$ObjectRef58;
                                                                                                    str43 = str102;
                                                                                                    str44 = str105;
                                                                                                } else {
                                                                                                    str43 = str102;
                                                                                                }
                                                                                                str42 = str100;
                                                                                                str45 = str99;
                                                                                            }
                                                                                            Ref$ObjectRef ref$ObjectRef542 = ref$ObjectRef532;
                                                                                            str52 = str42;
                                                                                            str8 = str45;
                                                                                            str53 = str43;
                                                                                            str54 = str44;
                                                                                            arrayList34 = new ArrayList();
                                                                                            for (Object obj28 : arrayList25) {
                                                                                                if (linkedHashMap12.get(((YouTubeCipherService$processCanonicalFormats$2$1$NTask) obj28).nValue) == null) {
                                                                                                    arrayList34.add(obj28);
                                                                                                }
                                                                                            }
                                                                                            if (arrayList34.isEmpty()) {
                                                                                                str35 = str53;
                                                                                                str33 = str54;
                                                                                                str34 = str52;
                                                                                                list = list16;
                                                                                                arrayList24 = arrayList11;
                                                                                                str36 = str46;
                                                                                                mutex5 = mutex202;
                                                                                                while (r0.hasNext()) {
                                                                                                }
                                                                                                String str902 = str8;
                                                                                                list17 = CollectionsKt.toList(arrayList24);
                                                                                                it8 = list.iterator();
                                                                                                int i372 = 0;
                                                                                                while (it8.hasNext()) {
                                                                                                }
                                                                                                long j352 = j15;
                                                                                                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline052 = youTubeCipherService5.logger;
                                                                                                int size132 = list.size();
                                                                                                if (list17.isEmpty()) {
                                                                                                }
                                                                                                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline052, str34, "processFormats done formats=" + size132 + " usableAudio=" + i20 + str33 + (InstantJvmKt.systemClock.now().toEpochMilliseconds() - j352) + str35 + YouTubeCipherService.logId(str36), null, 12);
                                                                                                mutex5.unlock(null);
                                                                                                return list17;
                                                                                            }
                                                                                            epochMilliseconds3 = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                                                                                            youTubeCipherService$processCanonicalFormats$2 = this;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$0 = mutex202;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$1 = youTubeCipherService5;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$2 = list16;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$3 = str46;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$4 = arrayList11;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$5 = null;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$6 = null;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$7 = null;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$8 = null;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$12 = null;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$13 = null;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$14 = null;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$17 = null;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$18 = arrayList25;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$19 = null;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$20 = null;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$21 = null;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$22 = null;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$23 = arrayList34;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$24 = null;
                                                                                            youTubeCipherService$processCanonicalFormats$2.L$25 = null;
                                                                                            youTubeCipherService$processCanonicalFormats$2.J$0 = j15;
                                                                                            youTubeCipherService$processCanonicalFormats$2.I$0 = i17;
                                                                                            youTubeCipherService$processCanonicalFormats$2.J$1 = epochMilliseconds3;
                                                                                            youTubeCipherService$processCanonicalFormats$2.label = (byte) 12;
                                                                                            objInvokeSuspend$lambda$0$playerCode2 = invokeSuspend$lambda$0$playerCode(ref$ObjectRef542, ref$ObjectRef41, youTubeCipherService5, str46, youTubeCipherService$processCanonicalFormats$2);
                                                                                            coroutineSingletons = coroutineSingletons8;
                                                                                            if (objInvokeSuspend$lambda$0$playerCode2 != coroutineSingletons) {
                                                                                                YouTubeCipherService youTubeCipherService21 = youTubeCipherService5;
                                                                                                mutex = mutex202;
                                                                                                youTubeCipherService12 = youTubeCipherService21;
                                                                                                arrayList35 = arrayList11;
                                                                                                str36 = str46;
                                                                                                j24 = j15;
                                                                                                arrayList36 = arrayList34;
                                                                                                str55 = (String) objInvokeSuspend$lambda$0$playerCode2;
                                                                                                if (str55 == null) {
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$0 = mutex;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$1 = youTubeCipherService12;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$2 = list16;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$3 = str36;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$4 = arrayList35;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$5 = null;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$6 = null;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$7 = null;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$8 = null;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$12 = null;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$13 = null;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$14 = null;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$17 = null;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$18 = arrayList25;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$19 = null;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$20 = null;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$21 = null;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$22 = null;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$23 = arrayList36;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.L$24 = null;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.J$0 = j24;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.I$0 = i17;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.J$1 = epochMilliseconds3;
                                                                                                    youTubeCipherService$processCanonicalFormats$2.label = (byte) 13;
                                                                                                    Regex regex8 = YouTubeCipherService.N_PARAMETER_REGEX;
                                                                                                    orCreateSolver2 = youTubeCipherService12.getOrCreateSolver(str36, str55, youTubeCipherService$processCanonicalFormats$2);
                                                                                                    if (orCreateSolver2 != coroutineSingletons) {
                                                                                                        j25 = epochMilliseconds3;
                                                                                                        arrayList41 = arrayList36;
                                                                                                        arrayList40 = arrayList35;
                                                                                                        cachedSolver4 = (YouTubeCipherService.CachedSolver) orCreateSolver2;
                                                                                                        epochMilliseconds3 = j25;
                                                                                                        arrayList38 = arrayList41;
                                                                                                        arrayList37 = arrayList40;
                                                                                                        if (cachedSolver4 == null) {
                                                                                                            str35 = str53;
                                                                                                            str33 = str54;
                                                                                                            str34 = str52;
                                                                                                            Mutex mutex21 = mutex;
                                                                                                            youTubeCipherService5 = youTubeCipherService12;
                                                                                                            mutex5 = mutex21;
                                                                                                            arrayList24 = arrayList37;
                                                                                                            j15 = j24;
                                                                                                            list = list16;
                                                                                                            while (r0.hasNext()) {
                                                                                                            }
                                                                                                            String str9022 = str8;
                                                                                                            list17 = CollectionsKt.toList(arrayList24);
                                                                                                            it8 = list.iterator();
                                                                                                            int i3722 = 0;
                                                                                                            while (it8.hasNext()) {
                                                                                                            }
                                                                                                            long j3522 = j15;
                                                                                                            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0522 = youTubeCipherService5.logger;
                                                                                                            int size1322 = list.size();
                                                                                                            if (list17.isEmpty()) {
                                                                                                            }
                                                                                                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0522, str34, "processFormats done formats=" + size1322 + " usableAudio=" + i20 + str33 + (InstantJvmKt.systemClock.now().toEpochMilliseconds() - j3522) + str35 + YouTubeCipherService.logId(str36), null, 12);
                                                                                                            mutex5.unlock(null);
                                                                                                            return list17;
                                                                                                        }
                                                                                                        Iterator it15 = arrayList38.iterator();
                                                                                                        arrayList39 = arrayList38;
                                                                                                        i19 = i17;
                                                                                                        it7 = it15;
                                                                                                        ArrayList arrayList63 = arrayList37;
                                                                                                        cachedSolver5 = cachedSolver4;
                                                                                                        arrayList24 = arrayList63;
                                                                                                        try {
                                                                                                            if (it7.hasNext()) {
                                                                                                                CoroutineSingletons coroutineSingletons18 = coroutineSingletons;
                                                                                                                YouTubeCipherService$processCanonicalFormats$2$1$NTask youTubeCipherService$processCanonicalFormats$2$1$NTask2 = (YouTubeCipherService$processCanonicalFormats$2$1$NTask) it7.next();
                                                                                                                long j38 = epochMilliseconds3;
                                                                                                                PlayerResponse.StreamingData.Format format5 = (PlayerResponse.StreamingData.Format) arrayList24.get(youTubeCipherService$processCanonicalFormats$2$1$NTask2.index);
                                                                                                                i22 = youTubeCipherService$processCanonicalFormats$2$1$NTask2.index;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$0 = mutex;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$1 = youTubeCipherService12;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$2 = list16;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$3 = str36;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$4 = arrayList24;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$5 = null;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$6 = null;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$7 = null;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$8 = null;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$12 = null;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$13 = null;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$14 = null;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$17 = null;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$18 = arrayList25;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$19 = null;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$20 = null;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$21 = null;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$22 = null;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$23 = arrayList39;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$24 = arrayList24;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$25 = cachedSolver5;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.L$26 = it7;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.J$0 = j24;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.I$0 = i19;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.I$1 = i22;
                                                                                                                mutex15 = mutex;
                                                                                                                list19 = list16;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.J$1 = j38;
                                                                                                                j27 = j38;
                                                                                                                youTubeCipherService$processCanonicalFormats$2.label = (byte) 14;
                                                                                                                Regex regex9 = YouTubeCipherService.N_PARAMETER_REGEX;
                                                                                                                objProcessFormatWithSolver2 = youTubeCipherService12.processFormatWithSolver(cachedSolver5, format5, youTubeCipherService$processCanonicalFormats$2);
                                                                                                                coroutineSingletons13 = coroutineSingletons18;
                                                                                                                if (objProcessFormatWithSolver2 == coroutineSingletons13) {
                                                                                                                    return coroutineSingletons13;
                                                                                                                }
                                                                                                                str59 = str36;
                                                                                                                list20 = arrayList24;
                                                                                                                try {
                                                                                                                    list20.set(i22, objProcessFormatWithSolver2);
                                                                                                                    coroutineSingletons = coroutineSingletons13;
                                                                                                                    mutex = mutex15;
                                                                                                                    list16 = list19;
                                                                                                                    epochMilliseconds3 = j27;
                                                                                                                    str36 = str59;
                                                                                                                    if (it7.hasNext()) {
                                                                                                                        List list27 = list16;
                                                                                                                        mutex15 = mutex;
                                                                                                                        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline09 = youTubeCipherService12.logger;
                                                                                                                        int size26 = arrayList39.size();
                                                                                                                        long epochMilliseconds10 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - epochMilliseconds3;
                                                                                                                        String strLogId6 = YouTubeCipherService.logId(str36);
                                                                                                                        StringBuilder sb6 = new StringBuilder();
                                                                                                                        sb6.append("n fallback done failed=");
                                                                                                                        sb6.append(size26);
                                                                                                                        str33 = str54;
                                                                                                                        sb6.append(str33);
                                                                                                                        sb6.append(epochMilliseconds10);
                                                                                                                        str35 = str53;
                                                                                                                        sb6.append(str35);
                                                                                                                        sb6.append(strLogId6);
                                                                                                                        str34 = str52;
                                                                                                                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline09, str34, sb6.toString(), null, 12);
                                                                                                                        youTubeCipherService5 = youTubeCipherService12;
                                                                                                                        mutex5 = mutex15;
                                                                                                                        j15 = j24;
                                                                                                                        list = list27;
                                                                                                                        for (YouTubeCipherService$processCanonicalFormats$2$1$NTask youTubeCipherService$processCanonicalFormats$2$1$NTask3 : arrayList25) {
                                                                                                                            PlayerResponse.StreamingData.Format format6 = (PlayerResponse.StreamingData.Format) arrayList24.get(youTubeCipherService$processCanonicalFormats$2$1$NTask3.index);
                                                                                                                            String str106 = format6.url;
                                                                                                                            if (str106 != null) {
                                                                                                                                Regex regex10 = YouTubeCipherService.N_PARAMETER_REGEX;
                                                                                                                                youTubeCipherService5.getClass();
                                                                                                                                strExtractNParameter = YouTubeCipherService.extractNParameter(str106);
                                                                                                                            } else {
                                                                                                                                strExtractNParameter = null;
                                                                                                                            }
                                                                                                                            if (strExtractNParameter == null || Intrinsics.areEqual(strExtractNParameter, youTubeCipherService$processCanonicalFormats$2$1$NTask3.nValue)) {
                                                                                                                                arrayList24.set(youTubeCipherService$processCanonicalFormats$2$1$NTask3.index, PlayerResponse.StreamingData.Format.copy$default(format6, null, 524285));
                                                                                                                                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline010 = youTubeCipherService5.logger;
                                                                                                                                int i44 = format6.itag;
                                                                                                                                String strLogId7 = YouTubeCipherService.logId(str36);
                                                                                                                                StringBuilder sb7 = new StringBuilder();
                                                                                                                                sb7.append("rejecting format with unresolved n itag=");
                                                                                                                                sb7.append(i44);
                                                                                                                                String str107 = str8;
                                                                                                                                sb7.append(str107);
                                                                                                                                sb7.append(strLogId7);
                                                                                                                                EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline010, str34, sb7.toString(), null, 12);
                                                                                                                                str8 = str107;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        String str90222 = str8;
                                                                                                                        list17 = CollectionsKt.toList(arrayList24);
                                                                                                                        it8 = list.iterator();
                                                                                                                        int i37222 = 0;
                                                                                                                        while (it8.hasNext()) {
                                                                                                                            int i45 = i37222 + 1;
                                                                                                                            PlayerResponse.StreamingData.Format format7 = (PlayerResponse.StreamingData.Format) it8.next();
                                                                                                                            PlayerResponse.StreamingData.Format format8 = (PlayerResponse.StreamingData.Format) list17.get(i37222);
                                                                                                                            if (format8.width == null) {
                                                                                                                                String str108 = format7.signatureCipher;
                                                                                                                                it9 = it8;
                                                                                                                                int i46 = format7.itag;
                                                                                                                                boolean z5 = ((str108 == null || StringsKt.isBlank(str108)) && ((str56 = format7.cipher) == null || StringsKt.isBlank(str56))) ? false : true;
                                                                                                                                if (z5 && ((str58 = format8.url) == null || StringsKt.isBlank(str58))) {
                                                                                                                                    PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline011 = youTubeCipherService5.logger;
                                                                                                                                    i21 = i45;
                                                                                                                                    String strLogId8 = YouTubeCipherService.logId(str36);
                                                                                                                                    list18 = list;
                                                                                                                                    StringBuilder sb8 = new StringBuilder();
                                                                                                                                    j26 = j15;
                                                                                                                                    sb8.append("audio format cipher deobfuscation produced no url itag=");
                                                                                                                                    sb8.append(i46);
                                                                                                                                    sb8.append(str90222);
                                                                                                                                    sb8.append(strLogId8);
                                                                                                                                    EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline011, str34, sb8.toString(), null, 12);
                                                                                                                                } else {
                                                                                                                                    i21 = i45;
                                                                                                                                    list18 = list;
                                                                                                                                    j26 = j15;
                                                                                                                                }
                                                                                                                                if (!z5 && ((str57 = format7.url) == null || StringsKt.isBlank(str57))) {
                                                                                                                                    EntryPoints.w$default(youTubeCipherService5.logger, str34, "audio format has no url and no cipher fields (DRM/SABR-only?) itag=" + i46 + " mime=" + format7.mimeType, null, 12);
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                it9 = it8;
                                                                                                                                i21 = i45;
                                                                                                                                list18 = list;
                                                                                                                                j26 = j15;
                                                                                                                            }
                                                                                                                            it8 = it9;
                                                                                                                            i37222 = i21;
                                                                                                                            list = list18;
                                                                                                                            j15 = j26;
                                                                                                                        }
                                                                                                                        long j35222 = j15;
                                                                                                                        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline05222 = youTubeCipherService5.logger;
                                                                                                                        int size13222 = list.size();
                                                                                                                        if (list17.isEmpty()) {
                                                                                                                            Iterator it16 = list17.iterator();
                                                                                                                            i20 = 0;
                                                                                                                            while (it16.hasNext()) {
                                                                                                                                String str109 = ((PlayerResponse.StreamingData.Format) it16.next()).url;
                                                                                                                                if (str109 != null && !StringsKt.isBlank(str109) && (i20 = i20 + 1) < 0) {
                                                                                                                                    CollectionsKt__IterablesKt.throwCountOverflow();
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            i20 = 0;
                                                                                                                        }
                                                                                                                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline05222, str34, "processFormats done formats=" + size13222 + " usableAudio=" + i20 + str33 + (InstantJvmKt.systemClock.now().toEpochMilliseconds() - j35222) + str35 + YouTubeCipherService.logId(str36), null, 12);
                                                                                                                        mutex5.unlock(null);
                                                                                                                        return list17;
                                                                                                                    }
                                                                                                                } catch (Throwable th20) {
                                                                                                                    th = th20;
                                                                                                                    obj3 = mutex15;
                                                                                                                    obj2 = null;
                                                                                                                    r1 = obj3;
                                                                                                                    r1.unlock(obj2);
                                                                                                                    throw th;
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (Throwable th21) {
                                                                                                            th = th21;
                                                                                                            mutex15 = mutex;
                                                                                                            obj3 = mutex15;
                                                                                                            obj2 = null;
                                                                                                            r1 = obj3;
                                                                                                            r1.unlock(obj2);
                                                                                                            throw th;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    cachedSolver4 = null;
                                                                                                    arrayList38 = arrayList36;
                                                                                                    arrayList37 = arrayList35;
                                                                                                    if (cachedSolver4 == null) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th22) {
                                                                                        th = th22;
                                                                                        obj3 = mutex11;
                                                                                        obj2 = null;
                                                                                        r1 = obj3;
                                                                                        r1.unlock(obj2);
                                                                                        throw th;
                                                                                    }
                                                                                } catch (Throwable th23) {
                                                                                    th = th23;
                                                                                    mutex7 = mutex12;
                                                                                    obj3 = mutex7;
                                                                                    obj2 = null;
                                                                                    r1 = obj3;
                                                                                    r1.unlock(obj2);
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                        }
                                                                    } catch (Throwable th24) {
                                                                        th = th24;
                                                                        obj3 = mutex11;
                                                                    }
                                                                } catch (Throwable th25) {
                                                                    th = th25;
                                                                }
                                                                mutex13 = mutex11;
                                                                str40 = str32;
                                                            }
                                                            th = th25;
                                                        } catch (Throwable th26) {
                                                            th = th26;
                                                            mutex13 = mutex11;
                                                        }
                                                        obj3 = mutex13;
                                                        obj2 = null;
                                                        r1 = obj3;
                                                        r1.unlock(obj2);
                                                        throw th;
                                                    }
                                                    arrayList11 = arrayList55;
                                                    str25 = str32;
                                                    mutex5 = mutex10;
                                                    str24 = str27;
                                                    ref$ObjectRef18 = ref$ObjectRef30;
                                                    ref$ObjectRef17 = ref$ObjectRef29;
                                                    arrayList23 = new ArrayList();
                                                    it4 = arrayList11.iterator();
                                                    coroutineSingletons8 = coroutineSingletons14;
                                                    int i332 = 0;
                                                    while (it4.hasNext()) {
                                                    }
                                                    int i362 = i6;
                                                    j14 = j6;
                                                    if (!arrayList23.isEmpty()) {
                                                    }
                                                }
                                            } else {
                                                mutex10 = mutex8;
                                                coroutineSingletons14 = coroutineSingletons6;
                                                ref$ObjectRef29 = ref$ObjectRef28;
                                                cachedSolver2 = null;
                                                ref$ObjectRef30 = ref$ObjectRef27;
                                                youTubeCipherService5 = youTubeCipherService7;
                                                i6 = i10;
                                                str32 = str26;
                                                j6 = j11;
                                                list = list7;
                                                mutableMap = linkedHashMap6;
                                                ArrayList arrayList552 = arrayList18;
                                                if (cachedSolver2 != null) {
                                                }
                                            }
                                        }
                                        return coroutineSingletons;
                                    }
                                    arrayList11 = arrayList13;
                                    coroutineSingletons14 = coroutineSingletons4;
                                    str25 = str26;
                                    j6 = j10;
                                    ref$ObjectRef16 = ref$ObjectRef26;
                                    str24 = str27;
                                    mutableMap = linkedHashMap5;
                                    list = list7;
                                    ref$ObjectRef17 = ref$ObjectRef20;
                                    youTubeCipherService5 = youTubeCipherService7;
                                    ref$ObjectRef18 = ref$ObjectRef25;
                                    i6 = i9;
                                    mutex5 = mutex5;
                                    arrayList23 = new ArrayList();
                                    it4 = arrayList11.iterator();
                                    coroutineSingletons8 = coroutineSingletons14;
                                    int i3322 = 0;
                                    while (it4.hasNext()) {
                                    }
                                    int i3622 = i6;
                                    j14 = j6;
                                    if (!arrayList23.isEmpty()) {
                                    }
                                }
                            } else {
                                ArrayList arrayList64 = arrayList9;
                                Mutex mutex22 = mutex4;
                                String str110 = str11;
                                String str111 = str2;
                                str20 = str12;
                                String str112 = str16;
                                Ref$ObjectRef ref$ObjectRef59 = ref$ObjectRef13;
                                str21 = str;
                                str22 = str5;
                                obj12 = obj4;
                                coroutineSingletons14 = coroutineSingletons3;
                                str23 = str111;
                                str24 = str110;
                                ref$ObjectRef16 = ref$ObjectRef59;
                                ref$ObjectRef17 = ref$ObjectRef12;
                                arrayList11 = arrayList64;
                                mutex5 = mutex22;
                                ref$ObjectRef18 = ref$ObjectRef11;
                                str25 = str112;
                                arrayList23 = new ArrayList();
                                it4 = arrayList11.iterator();
                                coroutineSingletons8 = coroutineSingletons14;
                                int i33222 = 0;
                                while (it4.hasNext()) {
                                }
                                int i36222 = i6;
                                j14 = j6;
                                if (!arrayList23.isEmpty()) {
                                }
                            }
                        }
                        long epochMilliseconds11 = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                        this.L$0 = mutex;
                        this.L$1 = youTubeCipherService3;
                        this.L$2 = list;
                        this.L$3 = str4;
                        this.L$4 = mutableList;
                        this.L$5 = ref$ObjectRef2;
                        this.L$6 = ref$ObjectRef;
                        this.L$7 = arrayList2;
                        this.L$8 = listDistinct;
                        this.L$12 = listDistinct2;
                        this.L$13 = ref$ObjectRef3;
                        ref$ObjectRef4 = ref$ObjectRef3;
                        this.J$0 = j;
                        this.J$1 = epochMilliseconds11;
                        mutex2 = mutex;
                        this.label = (byte) 3;
                        objSolveWithZemerConfig = youTubeCipherService3.solveWithZemerConfig(str4, listDistinct, listDistinct2, this);
                        j2 = j;
                        coroutineSingletons = coroutineSingletons14;
                        if (objSolveWithZemerConfig != coroutineSingletons) {
                            arrayList3 = mutableList;
                            str10 = str4;
                            arrayList4 = arrayList2;
                            ref$ObjectRef5 = ref$ObjectRef;
                            youTubeCipherService4 = youTubeCipherService3;
                            j3 = epochMilliseconds11;
                            list2 = listDistinct;
                            YouTubeCipherService.RemoteSolveResult remoteSolveResult3 = (YouTubeCipherService.RemoteSolveResult) objSolveWithZemerConfig;
                            long j39 = j3;
                            map = remoteSolveResult3.sigByChallenge;
                            map2 = remoteSolveResult3.nByChallenge;
                            if (map.isEmpty() || !map2.isEmpty()) {
                                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline012 = youTubeCipherService4.logger;
                                obj11 = objSolveWithZemerConfig;
                                int size27 = list2.size();
                                int size28 = remoteSolveResult3.sigByChallenge.size();
                                youTubeCipherService6 = youTubeCipherService4;
                                int size29 = listDistinct2.size();
                                int size30 = map2.size();
                                arrayList10 = arrayList3;
                                ref$ObjectRef14 = ref$ObjectRef2;
                                long epochMilliseconds12 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j39;
                                list5 = listDistinct2;
                                String strLogId9 = YouTubeCipherService.logId(str10);
                                ref$ObjectRef15 = ref$ObjectRef5;
                                StringBuilder sb9 = new StringBuilder();
                                list6 = list;
                                sb9.append("Faraday zemer config done sigRequested=");
                                sb9.append(size27);
                                sb9.append(" sigSolved=");
                                sb9.append(size28);
                                sb9.append(" nRequested=");
                                sb9.append(size29);
                                sb9.append(" nSolved=");
                                sb9.append(size30);
                                str17 = str7;
                                sb9.append(str17);
                                sb9.append(epochMilliseconds12);
                                str18 = str2;
                                sb9.append(str18);
                                sb9.append(strLogId9);
                                str19 = str9;
                                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline012, str19, sb9.toString(), null, 12);
                            } else {
                                obj11 = objSolveWithZemerConfig;
                                youTubeCipherService6 = youTubeCipherService4;
                                list5 = listDistinct2;
                                arrayList10 = arrayList3;
                                ref$ObjectRef14 = ref$ObjectRef2;
                                ref$ObjectRef15 = ref$ObjectRef5;
                                list6 = list;
                                str18 = str2;
                                str17 = str7;
                                str19 = str9;
                            }
                            str2 = str18;
                            obj8 = obj6;
                            list3 = list2;
                            obj9 = "url";
                            ref$ObjectRef6 = ref$ObjectRef4;
                            mutex3 = mutex2;
                            list4 = list5;
                            ref$ObjectRef8 = ref$ObjectRef15;
                            arrayList5 = arrayList10;
                            ref$ObjectRef7 = ref$ObjectRef14;
                            remoteSolveResult = (YouTubeCipherService.RemoteSolveResult) obj11;
                            str11 = str19;
                            arrayList6 = arrayList4;
                            str4 = str10;
                            youTubeCipherService5 = youTubeCipherService6;
                            j4 = j2;
                            coroutineSingletons2 = coroutineSingletons;
                            str12 = str17;
                            list = list6;
                            ArrayList arrayList462 = new ArrayList();
                            while (r31.hasNext()) {
                            }
                            j5 = j4;
                            ref$ObjectRef9 = ref$ObjectRef6;
                            arrayList7 = new ArrayList();
                            it2 = list4.iterator();
                            while (it2.hasNext()) {
                            }
                            ArrayList arrayList482 = arrayList462;
                            this.L$0 = mutex3;
                            this.L$1 = youTubeCipherService5;
                            this.L$2 = list;
                            this.L$3 = str4;
                            this.L$4 = arrayList5;
                            this.L$5 = ref$ObjectRef7;
                            this.L$6 = ref$ObjectRef8;
                            this.L$7 = arrayList6;
                            this.L$8 = list3;
                            this.L$12 = list4;
                            this.L$13 = ref$ObjectRef9;
                            this.L$14 = remoteSolveResult;
                            mutex4 = mutex3;
                            ref$ObjectRef10 = ref$ObjectRef7;
                            this.J$0 = j5;
                            arrayList8 = arrayList5;
                            this.label = (byte) 4;
                            Regex regex22 = YouTubeCipherService.N_PARAMETER_REGEX;
                            objSolveWithGitHubConfig = youTubeCipherService5.solveWithGitHubConfig(str4, arrayList482, arrayList7, this);
                            coroutineSingletons3 = coroutineSingletons2;
                            if (objSolveWithGitHubConfig != coroutineSingletons3) {
                            }
                        }
                        return coroutineSingletons;
                    }
                }
                return coroutineSingletons14;
            case 1:
                str = " solved=";
                int i47 = this.I$1;
                int i48 = this.I$0;
                ?? r12 = this.L$4;
                String str113 = this.L$3;
                List list28 = this.L$2;
                YouTubeCipherService youTubeCipherService22 = this.L$1;
                Mutex mutex23 = this.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex23;
                youTubeCipherService = youTubeCipherService22;
                str2 = "ms player=";
                i = i48;
                emptyList = emptyList3;
                list = list28;
                obj4 = "n";
                i2 = i47;
                str3 = " missing=";
                str4 = str113;
                str5 = " unique=";
                arrayList = r12;
                obj5 = "sp";
                str6 = "YouTubeCipherService";
                epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                str7 = " elapsed=";
                mutexImpl = youTubeCipherService.cacheMutex;
                this.L$0 = mutex;
                this.L$1 = youTubeCipherService;
                this.L$2 = list;
                this.L$3 = str4;
                this.L$4 = arrayList;
                this.L$5 = mutexImpl;
                youTubeCipherService2 = youTubeCipherService;
                this.L$6 = null;
                this.I$0 = i;
                this.I$1 = i2;
                this.J$0 = epochMilliseconds;
                this.label = (byte) 2;
                if (mutexImpl.lock(this) != coroutineSingletons14) {
                }
                return coroutineSingletons14;
            case 2:
                str = " solved=";
                long j40 = this.J$0;
                int i49 = this.I$1;
                int i50 = this.I$0;
                ?? r13 = (Mutex) this.L$5;
                ?? r14 = this.L$4;
                String str114 = this.L$3;
                List list29 = this.L$2;
                YouTubeCipherService youTubeCipherService23 = this.L$1;
                Mutex mutex24 = this.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex24;
                youTubeCipherService3 = youTubeCipherService23;
                str6 = "YouTubeCipherService";
                i = i50;
                str2 = "ms player=";
                obj5 = "sp";
                epochMilliseconds = j40;
                emptyList = emptyList3;
                str3 = " missing=";
                str4 = str114;
                list = list29;
                str7 = " elapsed=";
                mutexImpl = r13;
                obj4 = "n";
                i2 = i49;
                str5 = " unique=";
                arrayList = r14;
                Regex regex11 = YouTubeCipherService.N_PARAMETER_REGEX;
                ArrayList arrayList432 = arrayList;
                LinkedHashMap linkedHashMap162 = youTubeCipherService3.cache;
                cachedSolver = (YouTubeCipherService.CachedSolver) linkedHashMap162.remove(str4);
                if (cachedSolver == null) {
                }
                mutexImpl.unlock(null);
                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline013 = youTubeCipherService3.logger;
                int size32 = list.size();
                if (cachedSolver == null) {
                }
                j = epochMilliseconds;
                String str622 = str6;
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline013, str622, "processFormats start formats=" + size32 + " cipherFormats=" + i + " nFormats=" + i2 + " cachedSolver=" + z2 + " player=" + YouTubeCipherService.logId(str4), null, 12);
                mutableList = CollectionsKt.toMutableList((Collection) list);
                ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef2 = new Ref$ObjectRef();
                arrayList2 = new ArrayList();
                it = mutableList.iterator();
                int i252 = 0;
                while (it.hasNext()) {
                }
                str8 = str60;
                obj6 = obj5;
                str9 = str622;
                ArrayList arrayList442 = new ArrayList();
                size = arrayList2.size();
                i3 = 0;
                while (i3 < size) {
                }
                listDistinct = CollectionsKt.distinct(arrayList442);
                ArrayList arrayList452 = new ArrayList();
                size2 = arrayList2.size();
                i4 = 0;
                while (i4 < size2) {
                }
                obj7 = obj16;
                listDistinct2 = CollectionsKt.distinct(CollectionsKt.plus((Iterable) CollectionsKt.distinct(CollectionsKt.filterNotNull(arrayList432)), (Collection) CollectionsKt.distinct(arrayList452)));
                ref$ObjectRef3 = new Ref$ObjectRef();
                ref$ObjectRef3.element = CollectionsKt.toSet(listDistinct2);
                if (listDistinct.isEmpty()) {
                    EmptyMap emptyMap2 = EmptyMap.INSTANCE;
                    remoteSolveResult = new YouTubeCipherService.RemoteSolveResult(emptyMap2, emptyMap2);
                    list3 = listDistinct;
                    str11 = str9;
                    mutex3 = mutex;
                    obj8 = obj6;
                    youTubeCipherService5 = youTubeCipherService3;
                    ref$ObjectRef6 = ref$ObjectRef3;
                    arrayList5 = mutableList;
                    list4 = listDistinct2;
                    ref$ObjectRef7 = ref$ObjectRef2;
                    ref$ObjectRef8 = ref$ObjectRef;
                    j4 = j;
                    coroutineSingletons2 = coroutineSingletons14;
                    str12 = str7;
                    obj9 = "url";
                    arrayList6 = arrayList2;
                    ArrayList arrayList4622 = new ArrayList();
                    while (r31.hasNext()) {
                    }
                    j5 = j4;
                    ref$ObjectRef9 = ref$ObjectRef6;
                    arrayList7 = new ArrayList();
                    it2 = list4.iterator();
                    while (it2.hasNext()) {
                    }
                    ArrayList arrayList4822 = arrayList4622;
                    this.L$0 = mutex3;
                    this.L$1 = youTubeCipherService5;
                    this.L$2 = list;
                    this.L$3 = str4;
                    this.L$4 = arrayList5;
                    this.L$5 = ref$ObjectRef7;
                    this.L$6 = ref$ObjectRef8;
                    this.L$7 = arrayList6;
                    this.L$8 = list3;
                    this.L$12 = list4;
                    this.L$13 = ref$ObjectRef9;
                    this.L$14 = remoteSolveResult;
                    mutex4 = mutex3;
                    ref$ObjectRef10 = ref$ObjectRef7;
                    this.J$0 = j5;
                    arrayList8 = arrayList5;
                    this.label = (byte) 4;
                    Regex regex222 = YouTubeCipherService.N_PARAMETER_REGEX;
                    objSolveWithGitHubConfig = youTubeCipherService5.solveWithGitHubConfig(str4, arrayList4822, arrayList7, this);
                    coroutineSingletons3 = coroutineSingletons2;
                    if (objSolveWithGitHubConfig != coroutineSingletons3) {
                    }
                    break;
                }
                long epochMilliseconds112 = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                this.L$0 = mutex;
                this.L$1 = youTubeCipherService3;
                this.L$2 = list;
                this.L$3 = str4;
                this.L$4 = mutableList;
                this.L$5 = ref$ObjectRef2;
                this.L$6 = ref$ObjectRef;
                this.L$7 = arrayList2;
                this.L$8 = listDistinct;
                this.L$12 = listDistinct2;
                this.L$13 = ref$ObjectRef3;
                ref$ObjectRef4 = ref$ObjectRef3;
                this.J$0 = j;
                this.J$1 = epochMilliseconds112;
                mutex2 = mutex;
                this.label = (byte) 3;
                objSolveWithZemerConfig = youTubeCipherService3.solveWithZemerConfig(str4, listDistinct, listDistinct2, this);
                j2 = j;
                coroutineSingletons = coroutineSingletons14;
                if (objSolveWithZemerConfig != coroutineSingletons) {
                }
                return coroutineSingletons;
            case 3:
                str = " solved=";
                long j41 = this.J$1;
                long j42 = this.J$0;
                Ref$ObjectRef ref$ObjectRef60 = this.L$13;
                List list30 = this.L$12;
                List list31 = this.L$8;
                ?? r15 = this.L$7;
                Ref$ObjectRef ref$ObjectRef61 = this.L$6;
                Ref$ObjectRef ref$ObjectRef62 = (Ref$ObjectRef) this.L$5;
                ?? r16 = this.L$4;
                str10 = this.L$3;
                List list32 = this.L$2;
                YouTubeCipherService youTubeCipherService24 = this.L$1;
                Mutex mutex25 = this.L$0;
                ResultKt.throwOnFailure(obj);
                ref$ObjectRef4 = ref$ObjectRef60;
                obj7 = "s";
                j2 = j42;
                listDistinct2 = list30;
                str2 = "ms player=";
                coroutineSingletons = coroutineSingletons14;
                obj4 = "n";
                str5 = " unique=";
                ref$ObjectRef5 = ref$ObjectRef61;
                list2 = list31;
                str9 = "YouTubeCipherService";
                ref$ObjectRef2 = ref$ObjectRef62;
                objSolveWithZemerConfig = obj;
                mutex2 = mutex25;
                j3 = j41;
                emptyList = emptyList3;
                str3 = " missing=";
                arrayList4 = r15;
                list = list32;
                str7 = " elapsed=";
                obj6 = "sp";
                arrayList3 = r16;
                str8 = " player=";
                youTubeCipherService4 = youTubeCipherService24;
                YouTubeCipherService.RemoteSolveResult remoteSolveResult32 = (YouTubeCipherService.RemoteSolveResult) objSolveWithZemerConfig;
                long j392 = j3;
                map = remoteSolveResult32.sigByChallenge;
                map2 = remoteSolveResult32.nByChallenge;
                if (map.isEmpty()) {
                    break;
                }
                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0122 = youTubeCipherService4.logger;
                obj11 = objSolveWithZemerConfig;
                int size272 = list2.size();
                int size282 = remoteSolveResult32.sigByChallenge.size();
                youTubeCipherService6 = youTubeCipherService4;
                int size292 = listDistinct2.size();
                int size302 = map2.size();
                arrayList10 = arrayList3;
                ref$ObjectRef14 = ref$ObjectRef2;
                long epochMilliseconds122 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j392;
                list5 = listDistinct2;
                String strLogId92 = YouTubeCipherService.logId(str10);
                ref$ObjectRef15 = ref$ObjectRef5;
                StringBuilder sb92 = new StringBuilder();
                list6 = list;
                sb92.append("Faraday zemer config done sigRequested=");
                sb92.append(size272);
                sb92.append(" sigSolved=");
                sb92.append(size282);
                sb92.append(" nRequested=");
                sb92.append(size292);
                sb92.append(" nSolved=");
                sb92.append(size302);
                str17 = str7;
                sb92.append(str17);
                sb92.append(epochMilliseconds122);
                str18 = str2;
                sb92.append(str18);
                sb92.append(strLogId92);
                str19 = str9;
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0122, str19, sb92.toString(), null, 12);
                str2 = str18;
                obj8 = obj6;
                list3 = list2;
                obj9 = "url";
                ref$ObjectRef6 = ref$ObjectRef4;
                mutex3 = mutex2;
                list4 = list5;
                ref$ObjectRef8 = ref$ObjectRef15;
                arrayList5 = arrayList10;
                ref$ObjectRef7 = ref$ObjectRef14;
                remoteSolveResult = (YouTubeCipherService.RemoteSolveResult) obj11;
                str11 = str19;
                arrayList6 = arrayList4;
                str4 = str10;
                youTubeCipherService5 = youTubeCipherService6;
                j4 = j2;
                coroutineSingletons2 = coroutineSingletons;
                str12 = str17;
                list = list6;
                ArrayList arrayList46222 = new ArrayList();
                while (r31.hasNext()) {
                }
                j5 = j4;
                ref$ObjectRef9 = ref$ObjectRef6;
                arrayList7 = new ArrayList();
                it2 = list4.iterator();
                while (it2.hasNext()) {
                }
                ArrayList arrayList48222 = arrayList46222;
                this.L$0 = mutex3;
                this.L$1 = youTubeCipherService5;
                this.L$2 = list;
                this.L$3 = str4;
                this.L$4 = arrayList5;
                this.L$5 = ref$ObjectRef7;
                this.L$6 = ref$ObjectRef8;
                this.L$7 = arrayList6;
                this.L$8 = list3;
                this.L$12 = list4;
                this.L$13 = ref$ObjectRef9;
                this.L$14 = remoteSolveResult;
                mutex4 = mutex3;
                ref$ObjectRef10 = ref$ObjectRef7;
                this.J$0 = j5;
                arrayList8 = arrayList5;
                this.label = (byte) 4;
                Regex regex2222 = YouTubeCipherService.N_PARAMETER_REGEX;
                objSolveWithGitHubConfig = youTubeCipherService5.solveWithGitHubConfig(str4, arrayList48222, arrayList7, this);
                coroutineSingletons3 = coroutineSingletons2;
                if (objSolveWithGitHubConfig != coroutineSingletons3) {
                }
                break;
            case 4:
                str = " solved=";
                long j43 = this.J$0;
                YouTubeCipherService.RemoteSolveResult remoteSolveResult4 = this.L$14;
                Ref$ObjectRef ref$ObjectRef63 = this.L$13;
                list4 = this.L$12;
                List list33 = this.L$8;
                ?? r17 = this.L$7;
                Ref$ObjectRef ref$ObjectRef64 = this.L$6;
                Ref$ObjectRef ref$ObjectRef65 = (Ref$ObjectRef) this.L$5;
                ?? r18 = this.L$4;
                String str115 = this.L$3;
                List list34 = this.L$2;
                YouTubeCipherService youTubeCipherService25 = this.L$1;
                Mutex mutex26 = this.L$0;
                ResultKt.throwOnFailure(obj);
                obj7 = "s";
                str11 = "YouTubeCipherService";
                ref$ObjectRef11 = ref$ObjectRef64;
                ref$ObjectRef12 = ref$ObjectRef65;
                str16 = str115;
                mutex4 = mutex26;
                str8 = " player=";
                obj8 = "sp";
                coroutineSingletons3 = coroutineSingletons14;
                obj9 = "url";
                ref$ObjectRef13 = ref$ObjectRef63;
                arrayList6 = r17;
                objSolveWithGitHubConfig = obj;
                str2 = "ms player=";
                str5 = " unique=";
                list3 = list33;
                arrayList9 = r18;
                obj4 = "n";
                remoteSolveResult = remoteSolveResult4;
                youTubeCipherService5 = youTubeCipherService25;
                emptyList = emptyList3;
                str3 = " missing=";
                list = list34;
                str12 = " elapsed=";
                j6 = j43;
                YouTubeCipherService.RemoteSolveResult remoteSolveResult22 = (YouTubeCipherService.RemoteSolveResult) objSolveWithGitHubConfig;
                linkedHashMapPlus = MapsKt__MapsKt.plus(remoteSolveResult.sigByChallenge, remoteSolveResult22.sigByChallenge);
                LinkedHashMap linkedHashMapPlus32 = MapsKt__MapsKt.plus(remoteSolveResult.nByChallenge, remoteSolveResult22.nByChallenge);
                mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMapPlus32);
                if (linkedHashMapPlus.isEmpty()) {
                    break;
                }
                if (arrayList6.isEmpty()) {
                }
                break;
            case 5:
                long j44 = this.J$1;
                int i51 = this.I$0;
                long j45 = this.J$0;
                ?? r19 = this.L$19;
                ?? r2 = (Map) this.L$18;
                ?? r110 = this.L$17;
                Ref$ObjectRef ref$ObjectRef66 = this.L$13;
                List list35 = this.L$8;
                arrayList16 = this.L$7;
                Ref$ObjectRef ref$ObjectRef67 = this.L$6;
                Ref$ObjectRef ref$ObjectRef68 = (Ref$ObjectRef) this.L$5;
                ?? r111 = this.L$4;
                str30 = this.L$3;
                list8 = this.L$2;
                YouTubeCipherService youTubeCipherService26 = this.L$1;
                Mutex mutex27 = this.L$0;
                ResultKt.throwOnFailure(obj);
                i8 = i51;
                str11 = "YouTubeCipherService";
                j8 = j44;
                j7 = j45;
                objSolve = obj;
                str29 = " player=";
                emptyList = emptyList3;
                str3 = " missing=";
                str5 = " unique=";
                ref$ObjectRef22 = ref$ObjectRef66;
                list3 = list35;
                mutex6 = mutex27;
                obj13 = "s";
                obj8 = "sp";
                linkedHashMap4 = r110;
                youTubeCipherService8 = youTubeCipherService26;
                linkedHashMap3 = r2;
                obj9 = "url";
                arrayList15 = r19;
                ref$ObjectRef23 = ref$ObjectRef67;
                str2 = "ms player=";
                str12 = " elapsed=";
                str28 = " solved=";
                ref$ObjectRef24 = ref$ObjectRef68;
                arrayList14 = r111;
                coroutineSingletons5 = coroutineSingletons14;
                obj14 = "n";
                EjsChallengeSolver.SolveResult solveResult3 = (EjsChallengeSolver.SolveResult) objSolve;
                linkedHashMap3.putAll(solveResult3.sigByChallenge);
                linkedHashMap4.putAll(solveResult3.nByChallenge);
                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline032 = youTubeCipherService8.logger;
                int size72 = arrayList16.size();
                int size82 = list3.size();
                int size92 = arrayList15.size();
                int size102 = solveResult3.sigByChallenge.size();
                LinkedHashMap linkedHashMap172 = linkedHashMap4;
                int size112 = linkedHashMap172.size();
                mutex9 = mutex6;
                LinkedHashMap linkedHashMap182 = linkedHashMap3;
                long epochMilliseconds52 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j8;
                YouTubeCipherService youTubeCipherService162 = youTubeCipherService8;
                String strLogId22 = YouTubeCipherService.logId(str30);
                Ref$ObjectRef ref$ObjectRef502 = ref$ObjectRef22;
                StringBuilder sb22 = new StringBuilder();
                obj12 = obj14;
                sb22.append("signature EJS done tasks=");
                sb22.append(size72);
                String str772 = str5;
                sb22.append(str772);
                sb22.append(size82);
                String str782 = str3;
                sb22.append(str782);
                sb22.append(size92);
                sb22.append(str28);
                sb22.append(size102);
                sb22.append(" nRemote=");
                sb22.append(size112);
                str20 = str12;
                sb22.append(str20);
                sb22.append(epochMilliseconds52);
                String str792 = str2;
                sb22.append(str792);
                sb22.append(strLogId22);
                String str802 = str11;
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline032, str802, sb22.toString(), null, 12);
                mutex5 = mutex9;
                str21 = str28;
                str3 = str782;
                linkedHashMap = linkedHashMap172;
                arrayList12 = arrayList16;
                linkedHashMap2 = linkedHashMap182;
                list7 = list8;
                youTubeCipherService7 = youTubeCipherService162;
                ref$ObjectRef19 = ref$ObjectRef502;
                coroutineSingletons4 = coroutineSingletons5;
                str26 = str30;
                str22 = str772;
                arrayList13 = arrayList14;
                i7 = i8;
                str23 = str792;
                str27 = str802;
                str8 = str29;
                ref$ObjectRef20 = ref$ObjectRef24;
                ref$ObjectRef21 = ref$ObjectRef23;
                j9 = j7;
                while (r20.hasNext()) {
                }
                ref$ObjectRef25 = ref$ObjectRef21;
                linkedHashMap5 = linkedHashMap;
                j10 = j9;
                i9 = i7;
                ref$ObjectRef26 = ref$ObjectRef19;
                arrayList17 = new ArrayList();
                while (r6.hasNext()) {
                }
                if (!arrayList17.isEmpty()) {
                }
                break;
            case 6:
                long j46 = this.J$1;
                int i52 = this.I$0;
                long j47 = this.J$0;
                ?? r4 = (List) this.L$20;
                ?? r7 = this.L$17;
                Ref$ObjectRef ref$ObjectRef69 = this.L$13;
                Ref$ObjectRef ref$ObjectRef70 = this.L$6;
                Ref$ObjectRef ref$ObjectRef71 = (Ref$ObjectRef) this.L$5;
                ?? r112 = this.L$4;
                String str116 = this.L$3;
                List list36 = this.L$2;
                YouTubeCipherService youTubeCipherService27 = this.L$1;
                Mutex mutex28 = this.L$0;
                ResultKt.throwOnFailure(obj);
                str23 = "ms player=";
                linkedHashMap6 = r7;
                str27 = "YouTubeCipherService";
                coroutineSingletons6 = coroutineSingletons14;
                obj12 = "n";
                ref$ObjectRef16 = ref$ObjectRef69;
                str21 = " solved=";
                list7 = list36;
                youTubeCipherService7 = youTubeCipherService27;
                str8 = " player=";
                ref$ObjectRef28 = ref$ObjectRef71;
                mutex8 = mutex28;
                arrayList19 = r4;
                ref$ObjectRef27 = ref$ObjectRef70;
                str22 = " unique=";
                arrayList18 = r112;
                i10 = i52;
                str20 = " elapsed=";
                str26 = str116;
                emptyList = emptyList3;
                str3 = " missing=";
                j11 = j47;
                j12 = j46;
                str31 = (String) obj;
                if (str31 == null) {
                }
                break;
            case 7:
                long j48 = this.J$1;
                int i53 = this.I$0;
                long j49 = this.J$0;
                ?? r42 = (List) this.L$20;
                ?? r72 = this.L$17;
                Ref$ObjectRef ref$ObjectRef72 = this.L$13;
                Ref$ObjectRef ref$ObjectRef73 = this.L$6;
                ref$ObjectRef31 = (Ref$ObjectRef) this.L$5;
                ?? r113 = this.L$4;
                String str117 = this.L$3;
                List list37 = this.L$2;
                YouTubeCipherService youTubeCipherService28 = this.L$1;
                Mutex mutex29 = this.L$0;
                ResultKt.throwOnFailure(obj);
                mutex10 = mutex29;
                str23 = "ms player=";
                linkedHashMap6 = r72;
                str27 = "YouTubeCipherService";
                obj12 = "n";
                ref$ObjectRef16 = ref$ObjectRef72;
                str21 = " solved=";
                list7 = list37;
                youTubeCipherService7 = youTubeCipherService28;
                orCreateSolver = obj;
                str8 = " player=";
                arrayList20 = r42;
                ref$ObjectRef27 = ref$ObjectRef73;
                str22 = " unique=";
                arrayList18 = r113;
                i10 = i53;
                str20 = " elapsed=";
                str26 = str117;
                emptyList = emptyList3;
                str3 = " missing=";
                j11 = j49;
                j12 = j48;
                cachedSolver2 = (YouTubeCipherService.CachedSolver) orCreateSolver;
                ref$ObjectRef29 = ref$ObjectRef31;
                ref$ObjectRef30 = ref$ObjectRef27;
                youTubeCipherService5 = youTubeCipherService7;
                i6 = i10;
                str32 = str26;
                j6 = j11;
                list = list7;
                arrayList19 = arrayList20;
                mutableMap = linkedHashMap6;
                ArrayList arrayList5522 = arrayList18;
                if (cachedSolver2 != null) {
                }
                break;
            case 8:
                long j50 = this.J$1;
                int i54 = this.I$1;
                int i55 = this.I$0;
                long j51 = this.J$0;
                list11 = this.L$23;
                it5 = (Iterator) this.L$22;
                j20 = j51;
                YouTubeCipherService.CachedSolver cachedSolver6 = (YouTubeCipherService.CachedSolver) this.L$21;
                ?? r22 = (List) this.L$20;
                ?? r114 = this.L$17;
                ref$ObjectRef38 = this.L$13;
                Ref$ObjectRef ref$ObjectRef74 = this.L$6;
                Ref$ObjectRef ref$ObjectRef75 = (Ref$ObjectRef) this.L$5;
                ?? r115 = this.L$4;
                String str118 = this.L$3;
                List list38 = this.L$2;
                YouTubeCipherService youTubeCipherService29 = this.L$1;
                Mutex mutex30 = this.L$0;
                ResultKt.throwOnFailure(obj);
                str23 = "ms player=";
                obj12 = "n";
                j19 = j50;
                mutableMap = r114;
                arrayList28 = r115;
                mutex11 = mutex30;
                emptyList = emptyList3;
                str3 = " missing=";
                str21 = " solved=";
                ref$ObjectRef39 = ref$ObjectRef74;
                objProcessFormatWithSolver = obj;
                arrayList29 = r22;
                i15 = i54;
                str20 = " elapsed=";
                list12 = list38;
                str27 = "YouTubeCipherService";
                str41 = str118;
                i14 = i55;
                cachedSolver3 = cachedSolver6;
                str22 = " unique=";
                coroutineSingletons10 = coroutineSingletons14;
                ref$ObjectRef40 = ref$ObjectRef75;
                str8 = " player=";
                youTubeCipherService9 = youTubeCipherService29;
                list11.set(i15, objProcessFormatWithSolver);
                str32 = str41;
                ref$ObjectRef34 = ref$ObjectRef40;
                arrayList21 = arrayList29;
                list = list12;
                ref$ObjectRef32 = ref$ObjectRef39;
                coroutineSingletons7 = coroutineSingletons10;
                it3 = it5;
                arrayList22 = arrayList28;
                j13 = j20;
                ref$ObjectRef33 = ref$ObjectRef38;
                i11 = i14;
                j12 = j19;
                if (it3.hasNext()) {
                }
                th = th25;
                obj3 = mutex13;
                obj2 = null;
                r1 = obj3;
                r1.unlock(obj2);
                throw th;
            case 9:
                long j52 = this.J$1;
                int i56 = this.I$0;
                long j53 = this.J$0;
                ?? r43 = (List) this.L$21;
                ?? r73 = (Map) this.L$20;
                List list39 = this.L$19;
                ?? r116 = (List) this.L$18;
                ?? r23 = this.L$17;
                Ref$ObjectRef ref$ObjectRef76 = this.L$6;
                Ref$ObjectRef ref$ObjectRef77 = (Ref$ObjectRef) this.L$5;
                ?? r117 = this.L$4;
                String str119 = this.L$3;
                List list40 = this.L$2;
                YouTubeCipherService youTubeCipherService30 = this.L$1;
                Mutex mutex31 = this.L$0;
                ResultKt.throwOnFailure(obj);
                arrayList26 = r43;
                str23 = "ms player=";
                coroutineSingletons9 = coroutineSingletons14;
                obj12 = "n";
                list10 = list39;
                ref$ObjectRef17 = ref$ObjectRef77;
                str25 = str119;
                mutableMap = r23;
                str8 = " player=";
                str24 = "YouTubeCipherService";
                j17 = j53;
                youTubeCipherService5 = youTubeCipherService30;
                linkedHashMap9 = r73;
                j16 = j52;
                mutex12 = mutex31;
                emptyList2 = emptyList3;
                str3 = " missing=";
                arrayList27 = r116;
                list = list40;
                str22 = " unique=";
                str21 = " solved=";
                arrayList11 = r117;
                i13 = i56;
                str20 = " elapsed=";
                ref$ObjectRef37 = ref$ObjectRef76;
                Map map42 = ((YouTubeCipherService.RemoteSolveResult) obj).nByChallenge;
                long j372 = j17;
                ArrayList arrayList592 = new ArrayList();
                it6 = arrayList26.iterator();
                while (it6.hasNext()) {
                }
                LinkedHashMap linkedHashMap232 = linkedHashMap9;
                this.L$0 = mutex12;
                this.L$1 = youTubeCipherService5;
                this.L$2 = list;
                this.L$3 = str25;
                this.L$4 = arrayList11;
                this.L$5 = ref$ObjectRef17;
                this.L$6 = ref$ObjectRef37;
                this.L$7 = null;
                this.L$8 = null;
                this.L$12 = null;
                this.L$13 = null;
                this.L$14 = null;
                this.L$17 = mutableMap;
                this.L$18 = arrayList27;
                this.L$19 = list10;
                this.L$20 = linkedHashMap232;
                ArrayList arrayList602 = arrayList26;
                this.L$21 = arrayList602;
                this.L$22 = map42;
                mutex7 = mutex12;
                arrayList30 = arrayList602;
                this.J$0 = j372;
                int i392 = i13;
                this.I$0 = i392;
                j14 = j372;
                j21 = j16;
                this.J$1 = j21;
                i16 = i392;
                this.label = (byte) 10;
                Regex regex72 = YouTubeCipherService.N_PARAMETER_REGEX;
                objSolveWithGitHubConfig2 = youTubeCipherService5.solveWithGitHubConfig(str25, emptyList2, arrayList592, this);
                coroutineSingletons11 = coroutineSingletons9;
                if (objSolveWithGitHubConfig2 != coroutineSingletons11) {
                }
                break;
            case 10:
                long j54 = this.J$1;
                int i57 = this.I$0;
                long j55 = this.J$0;
                map3 = (Map) this.L$22;
                ?? r74 = (List) this.L$21;
                ?? r10 = (Map) this.L$20;
                List list41 = this.L$19;
                ?? r118 = (List) this.L$18;
                ?? r24 = this.L$17;
                arrayList31 = r118;
                Ref$ObjectRef ref$ObjectRef78 = this.L$6;
                Ref$ObjectRef ref$ObjectRef79 = (Ref$ObjectRef) this.L$5;
                ?? r119 = this.L$4;
                String str120 = this.L$3;
                List list42 = this.L$2;
                YouTubeCipherService youTubeCipherService31 = this.L$1;
                Mutex mutex32 = this.L$0;
                ResultKt.throwOnFailure(obj);
                str8 = " player=";
                coroutineSingletons11 = coroutineSingletons14;
                linkedHashMap11 = r10;
                list = list42;
                mutex7 = mutex32;
                str23 = "ms player=";
                obj12 = "n";
                j14 = j55;
                str25 = str120;
                objSolveWithGitHubConfig2 = obj;
                mutableMap = r24;
                youTubeCipherService5 = youTubeCipherService31;
                str21 = " solved=";
                i16 = i57;
                str20 = " elapsed=";
                ref$ObjectRef37 = ref$ObjectRef78;
                str22 = " unique=";
                arrayList11 = r119;
                str24 = "YouTubeCipherService";
                arrayList30 = r74;
                j21 = j54;
                str3 = " missing=";
                list13 = list41;
                ref$ObjectRef17 = ref$ObjectRef79;
                linkedHashMapPlus2 = MapsKt__MapsKt.plus(map3, ((YouTubeCipherService.RemoteSolveResult) objSolveWithGitHubConfig2).nByChallenge);
                linkedHashMap11.putAll(linkedHashMapPlus2);
                if (linkedHashMapPlus2.isEmpty()) {
                }
                str39 = str50;
                str24 = str51;
                ref$ObjectRef35 = ref$ObjectRef37;
                linkedHashMap8 = mutableMap;
                ref$ObjectRef36 = ref$ObjectRef17;
                arrayList25 = arrayList31;
                i12 = i16;
                youTubeCipherService5 = youTubeCipherService11;
                linkedHashMap7 = linkedHashMap15;
                list = list15;
                list9 = list13;
                mutex11 = mutex7;
                long j3622 = j14;
                arrayList32 = new ArrayList();
                while (r17.hasNext()) {
                }
                String str9222 = str38;
                String str9322 = str37;
                if (arrayList32.isEmpty()) {
                }
                break;
            case 11:
                long j56 = this.J$1;
                i18 = this.I$0;
                long j57 = this.J$0;
                ?? r02 = (List) this.L$22;
                ?? r75 = (Map) this.L$20;
                List list43 = this.L$19;
                ?? r132 = (List) this.L$18;
                ?? r152 = this.L$17;
                j23 = j57;
                Ref$ObjectRef ref$ObjectRef80 = this.L$6;
                ref$ObjectRef42 = (Ref$ObjectRef) this.L$5;
                ?? r120 = this.L$4;
                str49 = this.L$3;
                List list44 = this.L$2;
                YouTubeCipherService youTubeCipherService32 = this.L$1;
                Mutex mutex33 = this.L$0;
                ResultKt.throwOnFailure(obj);
                str22 = " unique=";
                arrayList11 = r120;
                str8 = " player=";
                linkedHashMap14 = r75;
                str47 = " missing=";
                ref$ObjectRef35 = ref$ObjectRef80;
                j22 = j56;
                list14 = list44;
                mutex14 = mutex33;
                coroutineSingletons12 = coroutineSingletons14;
                arrayList33 = r02;
                str43 = "ms player=";
                str42 = "YouTubeCipherService";
                str48 = " solved=";
                objSolve2 = obj;
                linkedHashMap13 = r152;
                arrayList25 = r132;
                list9 = list43;
                str44 = " elapsed=";
                youTubeCipherService10 = youTubeCipherService32;
                EjsChallengeSolver.SolveResult solveResult22 = (EjsChallengeSolver.SolveResult) objSolve2;
                ArrayList arrayList612 = arrayList33;
                linkedHashMap14.putAll(solveResult22.nByChallenge);
                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline082 = youTubeCipherService10.logger;
                Ref$ObjectRef ref$ObjectRef572 = ref$ObjectRef42;
                int size212 = arrayList25.size();
                int size222 = list9.size();
                LinkedHashMap linkedHashMap272 = linkedHashMap14;
                int size232 = arrayList612.size();
                int size242 = solveResult22.nByChallenge.size();
                int i422 = i18;
                int size252 = linkedHashMap13.size();
                ArrayList arrayList622 = arrayList11;
                YouTubeCipherService youTubeCipherService202 = youTubeCipherService10;
                coroutineSingletons8 = coroutineSingletons12;
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline082, str42, "n EJS done tasks=" + size212 + str22 + size222 + str47 + size232 + str48 + size242 + " reused=" + size252 + str44 + (InstantJvmKt.systemClock.now().toEpochMilliseconds() - j22) + str43 + YouTubeCipherService.logId(str49), null, 12);
                i17 = i422;
                ref$ObjectRef41 = ref$ObjectRef572;
                arrayList11 = arrayList622;
                linkedHashMap12 = linkedHashMap272;
                j15 = j23;
                str46 = str49;
                arrayList25 = arrayList25;
                str45 = str8;
                youTubeCipherService5 = youTubeCipherService202;
                list16 = list14;
                Mutex mutex2022 = mutex14;
                Ref$ObjectRef ref$ObjectRef5322 = ref$ObjectRef35;
                while (r17.hasNext()) {
                }
                Ref$ObjectRef ref$ObjectRef5422 = ref$ObjectRef5322;
                str52 = str42;
                str8 = str45;
                str53 = str43;
                str54 = str44;
                arrayList34 = new ArrayList();
                while (r6.hasNext()) {
                }
                if (arrayList34.isEmpty()) {
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                long j58 = this.J$1;
                int i58 = this.I$0;
                j24 = this.J$0;
                ?? r44 = this.L$23;
                ?? r76 = (List) this.L$18;
                ?? r102 = this.L$4;
                str36 = this.L$3;
                List list45 = this.L$2;
                YouTubeCipherService youTubeCipherService33 = this.L$1;
                Mutex mutex34 = this.L$0;
                ResultKt.throwOnFailure(obj);
                str8 = " player=";
                str53 = "ms player=";
                str52 = "YouTubeCipherService";
                coroutineSingletons = coroutineSingletons14;
                str54 = " elapsed=";
                list16 = list45;
                epochMilliseconds3 = j58;
                arrayList25 = r76;
                i17 = i58;
                mutex = mutex34;
                youTubeCipherService12 = youTubeCipherService33;
                youTubeCipherService$processCanonicalFormats$2 = this;
                objInvokeSuspend$lambda$0$playerCode2 = obj;
                arrayList36 = r44;
                arrayList35 = r102;
                str55 = (String) objInvokeSuspend$lambda$0$playerCode2;
                if (str55 == null) {
                }
                break;
            case 13:
                long j59 = this.J$1;
                int i59 = this.I$0;
                j24 = this.J$0;
                ?? r45 = this.L$23;
                ?? r77 = (List) this.L$18;
                ?? r103 = this.L$4;
                str36 = this.L$3;
                List list46 = this.L$2;
                j25 = j59;
                YouTubeCipherService youTubeCipherService34 = this.L$1;
                Mutex mutex35 = this.L$0;
                ResultKt.throwOnFailure(obj);
                str8 = " player=";
                str53 = "ms player=";
                str52 = "YouTubeCipherService";
                coroutineSingletons = coroutineSingletons14;
                str54 = " elapsed=";
                list16 = list46;
                arrayList25 = r77;
                i17 = i59;
                mutex = mutex35;
                youTubeCipherService12 = youTubeCipherService34;
                youTubeCipherService$processCanonicalFormats$2 = this;
                orCreateSolver2 = obj;
                arrayList41 = r45;
                arrayList40 = r103;
                cachedSolver4 = (YouTubeCipherService.CachedSolver) orCreateSolver2;
                epochMilliseconds3 = j25;
                arrayList38 = arrayList41;
                arrayList37 = arrayList40;
                if (cachedSolver4 == null) {
                }
                break;
            case 14:
                long j60 = this.J$1;
                int i60 = this.I$1;
                i19 = this.I$0;
                j24 = this.J$0;
                it7 = this.L$26;
                cachedSolver5 = this.L$25;
                list20 = this.L$24;
                ?? r153 = this.L$23;
                j27 = j60;
                ?? r03 = (List) this.L$18;
                ?? r121 = this.L$4;
                str59 = this.L$3;
                List list47 = this.L$2;
                YouTubeCipherService youTubeCipherService35 = this.L$1;
                Mutex mutex36 = this.L$0;
                ResultKt.throwOnFailure(obj);
                str8 = " player=";
                str53 = "ms player=";
                str52 = "YouTubeCipherService";
                coroutineSingletons13 = coroutineSingletons14;
                str54 = " elapsed=";
                arrayList39 = r153;
                arrayList25 = r03;
                mutex15 = mutex36;
                i22 = i60;
                youTubeCipherService$processCanonicalFormats$2 = this;
                arrayList24 = r121;
                list19 = list47;
                youTubeCipherService12 = youTubeCipherService35;
                objProcessFormatWithSolver2 = obj;
                list20.set(i22, objProcessFormatWithSolver2);
                coroutineSingletons = coroutineSingletons13;
                mutex = mutex15;
                list16 = list19;
                epochMilliseconds3 = j27;
                str36 = str59;
                if (it7.hasNext()) {
                }
                break;
            default:
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
