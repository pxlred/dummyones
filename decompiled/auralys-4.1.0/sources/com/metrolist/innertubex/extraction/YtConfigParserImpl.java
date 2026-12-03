package com.metrolist.innertubex.extraction;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.NonTouchScrollingLogicKt$untilNull$1;
import androidx.compose.material3.IconKt$$ExternalSyntheticLambda1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import coil3.compose.internal.UtilsKt$$ExternalSyntheticLambda0;
import com.metrolist.innertube.YouTube$$ExternalSyntheticLambda2;
import com.metrolist.innertubex.InnerTube;
import com.metrolist.innertubex.cipher.RemotePlayerConfigStore;
import com.metrolist.innertubex.cipher.RestrictedTextResponse;
import com.metrolist.music.ui.menu.QueueMenuKt$QueueMenu$7$1$1$1;
import dagger.hilt.EntryPoints;
import io.ktor.client.HttpClient;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.HttpStatusCodeKt;
import io.ktor.http.URLParserKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.utils.io.ByteChannelKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.LinesSequence;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class YtConfigParserImpl {
    public final HttpClient httpClient;
    public final InnerTube innerTube;
    public final PathKt$$ExternalSyntheticBUOutline0 logger;
    public final RemotePlayerConfigStore remotePlayerConfigStore;
    public static final Set REDIRECT_STATUS_CODES = ArraysKt.toSet(new Integer[]{301, 302, 303, 307, 308});
    public static final Regex SAFE_VIDEO_ID = new Regex("[A-Za-z0-9_-]{1,64}");
    public static final Regex EMBED_PATH = new Regex("/embed/[A-Za-z0-9_-]{1,64}");
    public static final Regex PLAYER_PATH = new Regex("/s/player/[A-Za-z0-9_-]+/.+\\.js");
    public static final List KEYED_PLAYER_URL_PATTERNS = CollectionsKt__IterablesKt.listOf((Object[]) new Regex[]{new Regex("\"PLAYER_JS_URL\":\"([^\"]+)\""), new Regex("\"jsUrl\":\"([^\"]+)\"")});
    public static final Regex LOOSE_PLAYER_URL_PATTERN = new Regex("(?<![A-Za-z0-9:/])(/s/player/[^\"'\\\\]+/[^\"'\\\\]*\\.js[^\"'\\\\]*)");
    public static final Regex PLAYER_ID_REGEX = new Regex("/s/player/([a-zA-Z0-9_-]+)/");
    public static final List STS_PATTERNS = CollectionsKt__IterablesKt.listOf((Object[]) new Regex[]{new Regex("(?:signatureTimestamp|sts)\"?\\s*:\\s*([0-9]{5})"), new Regex("\"STS\":\\s*([0-9]{5})")});
    public static final Regex CLIENT_VERSION_REGEX = new Regex("\"INNERTUBE_CLIENT_VERSION\"\\s*:\\s*\"([^\"]+)\"");
    public static final Regex ENCRYPTED_HOST_FLAGS_REGEX = new Regex("\"encryptedHostFlags\"\\s*:\\s*\"([^\"]+)\"");
    public static final Regex VISITOR_DATA_REGEX = new Regex("\"visitorData\"\\s*:\\s*\"([^\"]+)\"");

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.YtConfigParserImpl$fetchConfigPage$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public String L$1;
        public String L$2;
        public String L$3;
        public String L$4;
        public QueueMenuKt$QueueMenu$7$1$1$1 L$7;
        public String L$8;
        public String L$9;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YtConfigParserImpl.this.fetchConfigPage(false, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.YtConfigParserImpl$fetchIframePlayerUrl$1, reason: invalid class name and case insensitive filesystem */
    public final class C01291 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C01291(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YtConfigParserImpl.this.fetchIframePlayerUrl(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.YtConfigParserImpl$fetchPlayerSignatureTimestamp$1, reason: invalid class name and case insensitive filesystem */
    public final class C01301 extends ContinuationImpl {
        public String L$0;
        public int label;
        public /* synthetic */ Object result;

        public C01301(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YtConfigParserImpl.this.fetchPlayerSignatureTimestamp(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.YtConfigParserImpl$getText$1, reason: invalid class name and case insensitive filesystem */
    public final class C01311 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public int I$2;
        public int I$3;
        public Function2 L$1;
        public Function1 L$2;
        public Ref$ObjectRef L$3;
        public int label;
        public /* synthetic */ Object result;

        public C01311(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YtConfigParserImpl.this.getText(null, 0, null, null, this);
        }
    }

    public YtConfigParserImpl(HttpClient httpClient, InnerTube innerTube, RemotePlayerConfigStore remotePlayerConfigStore, PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0) {
        httpClient.getClass();
        innerTube.getClass();
        pathKt$$ExternalSyntheticBUOutline0.getClass();
        this.httpClient = httpClient;
        this.innerTube = innerTube;
        this.remotePlayerConfigStore = remotePlayerConfigStore;
        this.logger = pathKt$$ExternalSyntheticBUOutline0;
    }

    public static boolean approvedYouTubeHost(String str) {
        return Intrinsics.areEqual(str, "youtube.com") || StringsKt__StringsJVMKt.endsWith(str, ".youtube.com", false) || str.equals("youtube-nocookie.com") || StringsKt__StringsJVMKt.endsWith(str, ".youtube-nocookie.com", false);
    }

    public static String extractPlayerId$com_github_MetrolistGroup_innertubex(String str) {
        str.getClass();
        MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(PLAYER_ID_REGEX, StringsKt__StringsJVMKt.replace(str, "\\/", "/", false));
        if (matcherMatchResultFind$default != null) {
            return (String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(1);
        }
        return null;
    }

    public static Integer extractSignatureTimestamp$com_github_MetrolistGroup_innertubex(String str) {
        str.getClass();
        return (Integer) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(STS_PATTERNS), new IconKt$$ExternalSyntheticLambda1(str, (byte) 14)));
    }

    public static String validatePlayerUrl(String str) {
        Object failure;
        try {
            failure = URLUtilsKt.Url(str);
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        Url url = (Url) failure;
        if (url == null) {
            return null;
        }
        if (!Intrinsics.areEqual(url.getProtocol().getName(), "https") || url.getPort() != 443 || !approvedYouTubeHost(url.getHost()) || url.getUser() != null || url.getPassword() != null || !PLAYER_PATH.matches(url.getEncodedPath())) {
            url = null;
        }
        if (url != null) {
            return url.getUrlString();
        }
        return null;
    }

    public final String extractPlayerUrl$com_github_MetrolistGroup_innertubex(String str) {
        str.getClass();
        return (String) SequencesKt.firstOrNull(SequencesKt.mapNotNull(SequencesKt.plus(SequencesKt.mapNotNull(CollectionsKt.asSequence(KEYED_PLAYER_URL_PATTERNS), new IconKt$$ExternalSyntheticLambda1((byte) 15, this, str)), new LinesSequence((byte) 3, new NonTouchScrollingLogicKt$untilNull$1(this, str, null))), new YouTube$$ExternalSyntheticLambda2(this)));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:135|(1:(1:(1:(1:(1:(17:16|97|99|(1:101)(1:102)|103|(1:105)(1:106)|107|(1:110)|111|(1:113)(1:114)|(1:116)(1:117)|(1:119)(1:120)|121|(1:123)(1:125)|124|126|127)(2:17|18))(3:19|91|(3:93|(17:96|97|99|(0)(0)|103|(0)(0)|107|(0)|111|(0)(0)|(0)(0)|(0)(0)|121|(0)(0)|124|126|127)|95)(16:98|99|(0)(0)|103|(0)(0)|107|(0)|111|(0)(0)|(0)(0)|(0)(0)|121|(0)(0)|124|126|127)))(3:20|80|(18:82|85|(3:87|(3:90|91|(0)(0))|95)|99|(0)(0)|103|(0)(0)|107|(0)|111|(0)(0)|(0)(0)|(0)(0)|121|(0)(0)|124|126|127)(2:83|84)))(6:21|74|59|75|(1:77)(17:85|(0)|99|(0)(0)|103|(0)(0)|107|(0)|111|(0)(0)|(0)(0)|(0)(0)|121|(0)(0)|124|126|127)|95))(4:22|136|23|24))(17:28|(9:49|50|133|51|52|138|53|(1:56)|95)(2:(1:32)|(16:34|(2:37|35)|140|38|(3:40|(1:144)(2:44|142)|45)|141|46|(1:48)(0)|50|133|51|52|138|53|(0)|95)(0))|99|(0)(0)|103|(0)(0)|107|(0)|111|(0)(0)|(0)(0)|(0)(0)|121|(0)(0)|124|126|127)|131|57|58|59|75|(0)(0)|95) */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02f7, code lost:
    
        throw r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x017e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x017f, code lost:
    
        r4 = r8;
        r8 = r3;
        r3 = r4;
        r4 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0192, code lost:
    
        r2 = androidx.media3.common.Format$$ExternalSyntheticOutline0.m(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0196, code lost:
    
        if (r2 == null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0198, code lost:
    
        r2 = "Exception";
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x019a, code lost:
    
        r2 = java.util.Collections.singletonMap("exceptionType", r2);
        r2.getClass();
        dagger.hilt.EntryPoints.w$default(r12, "YtConfigParser", "authenticated config page unavailable; retrying without cookies", r2, 4);
        r9 = null;
        r6.L$1 = null;
        r6.L$2 = r0;
        r6.L$3 = null;
        r6.L$4 = null;
        r6.L$7 = null;
        r6.L$8 = null;
        r6.Z$0 = r7;
        r6.label = 2;
        r2 = r1.getText(io.ktor.http.URLUtilsKt.Url(r13), 4194304, r4, new coil3.compose.internal.UtilsKt$$ExternalSyntheticLambda0((java.lang.Object) r8, (java.lang.Object) (false ? 1 : 0), (java.lang.Object) r1, r10), r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01ca, code lost:
    
        if (r2 != r15) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01ce, code lost:
    
        r3 = r0;
        r0 = r2;
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01f0, code lost:
    
        if (r0 == r15) goto L95;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0200 A[PHI: r0 r1 r2 r3 r6 r7 r9 r14 r15
      0x0200: PHI (r0v31 java.lang.String) = (r0v27 java.lang.String), (r0v34 java.lang.String) binds: [B:76:0x01d9, B:82:0x01f7] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r1v8 com.metrolist.innertubex.extraction.YtConfigParserImpl) = 
      (r1v6 com.metrolist.innertubex.extraction.YtConfigParserImpl)
      (r1v9 com.metrolist.innertubex.extraction.YtConfigParserImpl)
     binds: [B:76:0x01d9, B:82:0x01f7] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r2v29 boolean) = (r2v27 boolean), (r2v30 boolean) binds: [B:76:0x01d9, B:82:0x01f7] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r3v26 java.lang.String) = (r3v24 java.lang.String), (r3v28 java.lang.String) binds: [B:76:0x01d9, B:82:0x01f7] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r6v10 com.metrolist.innertubex.extraction.YtConfigParserImpl$fetchConfigPage$1) = 
      (r6v8 com.metrolist.innertubex.extraction.YtConfigParserImpl$fetchConfigPage$1)
      (r6v11 com.metrolist.innertubex.extraction.YtConfigParserImpl$fetchConfigPage$1)
     binds: [B:76:0x01d9, B:82:0x01f7] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r7v8 java.lang.String) = (r7v6 java.lang.String), (r7v10 java.lang.String) binds: [B:76:0x01d9, B:82:0x01f7] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r9v5 ??) = (r9v16 ??), (r9v7 ??) binds: [B:76:0x01d9, B:82:0x01f7] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r14v10 int) = (r14v8 int), (r14v11 int) binds: [B:76:0x01d9, B:82:0x01f7] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r15v10 kotlin.coroutines.intrinsics.CoroutineSingletons) = (r15v8 kotlin.coroutines.intrinsics.CoroutineSingletons), (r15v11 kotlin.coroutines.intrinsics.CoroutineSingletons) binds: [B:76:0x01d9, B:82:0x01f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0250  */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.metrolist.music.ui.menu.QueueMenuKt$QueueMenu$7$1$1$1, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.metrolist.music.ui.menu.QueueMenuKt$QueueMenu$7$1$1$1, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchConfigPage(boolean z, String str, String str2, String str3, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        int i;
        String str4;
        int i2;
        CoroutineSingletons coroutineSingletons;
        QueueMenuKt$QueueMenu$7$1$1$1 queueMenuKt$QueueMenu$7$1$1$1;
        AnonymousClass1 anonymousClass12;
        Exception exc;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z2;
        String str9;
        String str10;
        QueueMenuKt$QueueMenu$7$1$1$1 queueMenuKt$QueueMenu$7$1$1$12;
        String str11;
        String str12;
        ?? r9;
        String str13;
        String strExtractPlayerUrl$com_github_MetrolistGroup_innertubex;
        ?? r92;
        Integer numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        YtConfigParserImpl ytConfigParserImpl = this;
        boolean z3 = z;
        String str20 = str3;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = ytConfigParserImpl.new AnonymousClass1(continuationImpl);
            }
        }
        AnonymousClass1 anonymousClass13 = anonymousClass1;
        Object text = anonymousClass13.result;
        int i4 = anonymousClass13.label;
        byte b = 29;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0 = ytConfigParserImpl.logger;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(text);
                String str21 = ((InnerTube.SessionSnapshot) ytConfigParserImpl.innerTube.session.get()).cookie;
                if (str21 == null) {
                    i = 1;
                    str4 = null;
                    i2 = i;
                    coroutineSingletons = coroutineSingletons2;
                    queueMenuKt$QueueMenu$7$1$1$1 = new QueueMenuKt$QueueMenu$7$1$1$1(this, str2, new Ref$ObjectRef(), new Ref$ObjectRef(), null);
                    ytConfigParserImpl = this;
                    try {
                        anonymousClass13.L$1 = str;
                        anonymousClass13.L$2 = str2;
                        anonymousClass13.L$3 = str20;
                        anonymousClass13.L$4 = str4;
                        anonymousClass13.L$7 = queueMenuKt$QueueMenu$7$1$1$1;
                        anonymousClass13.Z$0 = z3;
                        anonymousClass13.label = i2;
                        anonymousClass12 = anonymousClass13;
                    } catch (Exception e) {
                        e = e;
                        anonymousClass12 = anonymousClass13;
                    }
                    try {
                        text = ytConfigParserImpl.getText(URLUtilsKt.Url(str), 4194304, queueMenuKt$QueueMenu$7$1$1$1, new UtilsKt$$ExternalSyntheticLambda0(str20, str4, ytConfigParserImpl, b), anonymousClass12);
                        if (text != coroutineSingletons) {
                            str8 = str2;
                            z2 = z3;
                            str9 = str20;
                            str10 = str4;
                            str6 = str;
                            queueMenuKt$QueueMenu$7$1$1$12 = queueMenuKt$QueueMenu$7$1$1$1;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        exc = e;
                        str5 = str4;
                        str6 = str;
                        str7 = str2;
                        if (str5 != null) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (!z3) {
                    str21 = null;
                }
                if (str21 != null) {
                    List listSplit$default = StringsKt.split$default(str21, new char[]{';'});
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                    Iterator it = listSplit$default.iterator();
                    while (it.hasNext()) {
                        arrayList.add(StringsKt.trim((String) it.next()).toString());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayList.get(i5);
                        i5++;
                        String str22 = (String) obj;
                        if (str22.length() > 0 && !StringsKt__StringsJVMKt.startsWith(str22, "PREF=", true)) {
                            arrayList2.add(obj);
                        }
                    }
                    String strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, "; ", null, null, null, 62);
                    if (strJoinToString$default.length() > 0) {
                        str4 = strJoinToString$default;
                        i = 1;
                    }
                    i2 = i;
                    coroutineSingletons = coroutineSingletons2;
                    queueMenuKt$QueueMenu$7$1$1$1 = new QueueMenuKt$QueueMenu$7$1$1$1(this, str2, new Ref$ObjectRef(), new Ref$ObjectRef(), null);
                    ytConfigParserImpl = this;
                    anonymousClass13.L$1 = str;
                    anonymousClass13.L$2 = str2;
                    anonymousClass13.L$3 = str20;
                    anonymousClass13.L$4 = str4;
                    anonymousClass13.L$7 = queueMenuKt$QueueMenu$7$1$1$1;
                    anonymousClass13.Z$0 = z3;
                    anonymousClass13.label = i2;
                    anonymousClass12 = anonymousClass13;
                    text = ytConfigParserImpl.getText(URLUtilsKt.Url(str), 4194304, queueMenuKt$QueueMenu$7$1$1$1, new UtilsKt$$ExternalSyntheticLambda0(str20, str4, ytConfigParserImpl, b), anonymousClass12);
                    if (text != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(VISITOR_DATA_REGEX, str13);
                if (matcherMatchResultFind$default == null) {
                }
                MatcherMatchResult matcherMatchResultFind$default2 = Regex.find$default(ENCRYPTED_HOST_FLAGS_REGEX, str13);
                if (matcherMatchResultFind$default2 == null) {
                }
                if (!Intrinsics.areEqual(str12, "embed")) {
                }
                int length = str13.length();
                if (numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex == null) {
                }
                if (str == null) {
                }
                if (str == null) {
                }
                StringBuilder sb = new StringBuilder("fetchConfig parsed page=");
                sb.append(str12);
                sb.append(" htmlSize=");
                sb.append(length);
                sb.append(" hasSts=");
                Fragment$5$$ExternalSyntheticOutline0.m(sb, z, " hasVisitorData=", z, " hasEncryptedHostFlags=");
                sb.append(z);
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "YtConfigParser", sb.toString(), null, 12);
                MatcherMatchResult matcherMatchResultFind$default3 = Regex.find$default(CLIENT_VERSION_REGEX, str13);
                return new PlayerConfig(strExtractPlayerUrl$com_github_MetrolistGroup_innertubex, numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex, str, matcherMatchResultFind$default3 == null ? (String) ((ReversedListReadOnly) matcherMatchResultFind$default3.getGroupValues()).get(i2) : null, str);
            }
            if (i4 != 1) {
                if (i4 == 2) {
                    z2 = anonymousClass13.Z$0;
                    String str23 = anonymousClass13.L$2;
                    ResultKt.throwOnFailure(text);
                    i2 = 1;
                    coroutineSingletons = coroutineSingletons2;
                    anonymousClass12 = anonymousClass13;
                    Object obj2 = null;
                    str11 = (String) text;
                    str12 = str23;
                    r9 = obj2;
                    str13 = str11;
                    strExtractPlayerUrl$com_github_MetrolistGroup_innertubex = ytConfigParserImpl.extractPlayerUrl$com_github_MetrolistGroup_innertubex(str13);
                    r92 = r9;
                    if (strExtractPlayerUrl$com_github_MetrolistGroup_innertubex != null) {
                        numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex = extractSignatureTimestamp$com_github_MetrolistGroup_innertubex(str13);
                        if (numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex == null) {
                        }
                        MatcherMatchResult matcherMatchResultFind$default4 = Regex.find$default(VISITOR_DATA_REGEX, str13);
                        if (matcherMatchResultFind$default4 == null) {
                        }
                        MatcherMatchResult matcherMatchResultFind$default22 = Regex.find$default(ENCRYPTED_HOST_FLAGS_REGEX, str13);
                        if (matcherMatchResultFind$default22 == null) {
                        }
                        if (!Intrinsics.areEqual(str12, "embed")) {
                        }
                        int length2 = str13.length();
                        if (numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex == null) {
                        }
                        if (str == null) {
                        }
                        if (str == null) {
                        }
                        StringBuilder sb2 = new StringBuilder("fetchConfig parsed page=");
                        sb2.append(str12);
                        sb2.append(" htmlSize=");
                        sb2.append(length2);
                        sb2.append(" hasSts=");
                        Fragment$5$$ExternalSyntheticOutline0.m(sb2, z, " hasVisitorData=", z, " hasEncryptedHostFlags=");
                        sb2.append(z);
                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "YtConfigParser", sb2.toString(), null, 12);
                        MatcherMatchResult matcherMatchResultFind$default32 = Regex.find$default(CLIENT_VERSION_REGEX, str13);
                        return new PlayerConfig(strExtractPlayerUrl$com_github_MetrolistGroup_innertubex, numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex, str, matcherMatchResultFind$default32 == null ? (String) ((ReversedListReadOnly) matcherMatchResultFind$default32.getGroupValues()).get(i2) : null, str);
                    }
                    anonymousClass12.L$1 = r9;
                    anonymousClass12.L$2 = str12;
                    anonymousClass12.L$3 = r9;
                    anonymousClass12.L$4 = r9;
                    anonymousClass12.L$7 = r9;
                    anonymousClass12.L$8 = str13;
                    anonymousClass12.Z$0 = z2;
                    anonymousClass12.label = 3;
                    text = ytConfigParserImpl.fetchIframePlayerUrl(anonymousClass12);
                    return coroutineSingletons;
                }
                if (i4 == 3) {
                    z2 = anonymousClass13.Z$0;
                    str13 = anonymousClass13.L$8;
                    str12 = anonymousClass13.L$2;
                    ResultKt.throwOnFailure(text);
                    i2 = 1;
                    coroutineSingletons = coroutineSingletons2;
                    anonymousClass12 = anonymousClass13;
                    strExtractPlayerUrl$com_github_MetrolistGroup_innertubex = (String) text;
                    if (strExtractPlayerUrl$com_github_MetrolistGroup_innertubex == null) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Unable to parse YouTube player JavaScript URL");
                        return null;
                    }
                    r92 = 0;
                    numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex = extractSignatureTimestamp$com_github_MetrolistGroup_innertubex(str13);
                    if (numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex == null) {
                        anonymousClass12.L$1 = r92;
                        anonymousClass12.L$2 = str12;
                        anonymousClass12.L$3 = r92;
                        anonymousClass12.L$4 = r92;
                        anonymousClass12.L$7 = r92;
                        anonymousClass12.L$8 = str13;
                        anonymousClass12.L$9 = strExtractPlayerUrl$com_github_MetrolistGroup_innertubex;
                        anonymousClass12.Z$0 = z2;
                        anonymousClass12.label = 4;
                        Object signatureTimestamp = ytConfigParserImpl.remotePlayerConfigStore.getSignatureTimestamp(strExtractPlayerUrl$com_github_MetrolistGroup_innertubex, anonymousClass12);
                        if (signatureTimestamp != coroutineSingletons) {
                            str14 = str12;
                            str15 = str13;
                            str16 = strExtractPlayerUrl$com_github_MetrolistGroup_innertubex;
                            text = signatureTimestamp;
                            numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex = (Integer) text;
                            if (numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex == null) {
                            }
                        }
                        return coroutineSingletons;
                    }
                    MatcherMatchResult matcherMatchResultFind$default42 = Regex.find$default(VISITOR_DATA_REGEX, str13);
                    if (matcherMatchResultFind$default42 == null) {
                    }
                    MatcherMatchResult matcherMatchResultFind$default222 = Regex.find$default(ENCRYPTED_HOST_FLAGS_REGEX, str13);
                    if (matcherMatchResultFind$default222 == null) {
                    }
                    if (!Intrinsics.areEqual(str12, "embed")) {
                    }
                    int length22 = str13.length();
                    if (numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex == null) {
                    }
                    if (str == null) {
                    }
                    if (str == null) {
                    }
                    StringBuilder sb22 = new StringBuilder("fetchConfig parsed page=");
                    sb22.append(str12);
                    sb22.append(" htmlSize=");
                    sb22.append(length22);
                    sb22.append(" hasSts=");
                    Fragment$5$$ExternalSyntheticOutline0.m(sb22, z, " hasVisitorData=", z, " hasEncryptedHostFlags=");
                    sb22.append(z);
                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "YtConfigParser", sb22.toString(), null, 12);
                    MatcherMatchResult matcherMatchResultFind$default322 = Regex.find$default(CLIENT_VERSION_REGEX, str13);
                    return new PlayerConfig(strExtractPlayerUrl$com_github_MetrolistGroup_innertubex, numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex, str, matcherMatchResultFind$default322 == null ? (String) ((ReversedListReadOnly) matcherMatchResultFind$default322.getGroupValues()).get(i2) : null, str);
                }
                if (i4 != 4) {
                    if (i4 != 5) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str17 = anonymousClass13.L$9;
                    str18 = anonymousClass13.L$8;
                    str19 = anonymousClass13.L$2;
                    ResultKt.throwOnFailure(text);
                    i2 = 1;
                    numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex = (Integer) text;
                    strExtractPlayerUrl$com_github_MetrolistGroup_innertubex = str17;
                    str12 = str19;
                    str13 = str18;
                    MatcherMatchResult matcherMatchResultFind$default422 = Regex.find$default(VISITOR_DATA_REGEX, str13);
                    String str24 = matcherMatchResultFind$default422 == null ? (String) ((ReversedListReadOnly) matcherMatchResultFind$default422.getGroupValues()).get(i2) : null;
                    MatcherMatchResult matcherMatchResultFind$default2222 = Regex.find$default(ENCRYPTED_HOST_FLAGS_REGEX, str13);
                    String str25 = matcherMatchResultFind$default2222 == null ? (String) ((ReversedListReadOnly) matcherMatchResultFind$default2222.getGroupValues()).get(i2) : null;
                    if (!Intrinsics.areEqual(str12, "embed")) {
                        str25 = null;
                    }
                    int length222 = str13.length();
                    boolean z4 = numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex == null ? i2 : 0;
                    boolean z5 = str24 == null ? i2 : 0;
                    boolean z6 = str25 == null ? i2 : 0;
                    StringBuilder sb222 = new StringBuilder("fetchConfig parsed page=");
                    sb222.append(str12);
                    sb222.append(" htmlSize=");
                    sb222.append(length222);
                    sb222.append(" hasSts=");
                    Fragment$5$$ExternalSyntheticOutline0.m(sb222, z4, " hasVisitorData=", z5, " hasEncryptedHostFlags=");
                    sb222.append(z6);
                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "YtConfigParser", sb222.toString(), null, 12);
                    MatcherMatchResult matcherMatchResultFind$default3222 = Regex.find$default(CLIENT_VERSION_REGEX, str13);
                    return new PlayerConfig(strExtractPlayerUrl$com_github_MetrolistGroup_innertubex, numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex, str24, matcherMatchResultFind$default3222 == null ? (String) ((ReversedListReadOnly) matcherMatchResultFind$default3222.getGroupValues()).get(i2) : null, str25);
                }
                z2 = anonymousClass13.Z$0;
                str16 = anonymousClass13.L$9;
                str15 = anonymousClass13.L$8;
                str14 = anonymousClass13.L$2;
                ResultKt.throwOnFailure(text);
                i2 = 1;
                coroutineSingletons = coroutineSingletons2;
                anonymousClass12 = anonymousClass13;
                numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex = (Integer) text;
                if (numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex == null) {
                    strExtractPlayerUrl$com_github_MetrolistGroup_innertubex = str16;
                    str13 = str15;
                    str12 = str14;
                    MatcherMatchResult matcherMatchResultFind$default4222 = Regex.find$default(VISITOR_DATA_REGEX, str13);
                    if (matcherMatchResultFind$default4222 == null) {
                    }
                    MatcherMatchResult matcherMatchResultFind$default22222 = Regex.find$default(ENCRYPTED_HOST_FLAGS_REGEX, str13);
                    if (matcherMatchResultFind$default22222 == null) {
                    }
                    if (!Intrinsics.areEqual(str12, "embed")) {
                    }
                    int length2222 = str13.length();
                    if (numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex == null) {
                    }
                    if (str24 == null) {
                    }
                    if (str25 == null) {
                    }
                    StringBuilder sb2222 = new StringBuilder("fetchConfig parsed page=");
                    sb2222.append(str12);
                    sb2222.append(" htmlSize=");
                    sb2222.append(length2222);
                    sb2222.append(" hasSts=");
                    Fragment$5$$ExternalSyntheticOutline0.m(sb2222, z4, " hasVisitorData=", z5, " hasEncryptedHostFlags=");
                    sb2222.append(z6);
                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "YtConfigParser", sb2222.toString(), null, 12);
                    MatcherMatchResult matcherMatchResultFind$default32222 = Regex.find$default(CLIENT_VERSION_REGEX, str13);
                    return new PlayerConfig(strExtractPlayerUrl$com_github_MetrolistGroup_innertubex, numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex, str24, matcherMatchResultFind$default32222 == null ? (String) ((ReversedListReadOnly) matcherMatchResultFind$default32222.getGroupValues()).get(i2) : null, str25);
                }
                anonymousClass12.L$1 = null;
                anonymousClass12.L$2 = str14;
                anonymousClass12.L$3 = null;
                anonymousClass12.L$4 = null;
                anonymousClass12.L$7 = null;
                anonymousClass12.L$8 = str15;
                anonymousClass12.L$9 = str16;
                anonymousClass12.Z$0 = z2;
                anonymousClass12.label = 5;
                text = ytConfigParserImpl.fetchPlayerSignatureTimestamp(str16, anonymousClass12);
                if (text != coroutineSingletons) {
                    str17 = str16;
                    str18 = str15;
                    str19 = str14;
                    numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex = (Integer) text;
                    strExtractPlayerUrl$com_github_MetrolistGroup_innertubex = str17;
                    str12 = str19;
                    str13 = str18;
                    MatcherMatchResult matcherMatchResultFind$default42222 = Regex.find$default(VISITOR_DATA_REGEX, str13);
                    if (matcherMatchResultFind$default42222 == null) {
                    }
                    MatcherMatchResult matcherMatchResultFind$default222222 = Regex.find$default(ENCRYPTED_HOST_FLAGS_REGEX, str13);
                    if (matcherMatchResultFind$default222222 == null) {
                    }
                    if (!Intrinsics.areEqual(str12, "embed")) {
                    }
                    int length22222 = str13.length();
                    if (numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex == null) {
                    }
                    if (str24 == null) {
                    }
                    if (str25 == null) {
                    }
                    StringBuilder sb22222 = new StringBuilder("fetchConfig parsed page=");
                    sb22222.append(str12);
                    sb22222.append(" htmlSize=");
                    sb22222.append(length22222);
                    sb22222.append(" hasSts=");
                    Fragment$5$$ExternalSyntheticOutline0.m(sb22222, z4, " hasVisitorData=", z5, " hasEncryptedHostFlags=");
                    sb22222.append(z6);
                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "YtConfigParser", sb22222.toString(), null, 12);
                    MatcherMatchResult matcherMatchResultFind$default322222 = Regex.find$default(CLIENT_VERSION_REGEX, str13);
                    return new PlayerConfig(strExtractPlayerUrl$com_github_MetrolistGroup_innertubex, numExtractSignatureTimestamp$com_github_MetrolistGroup_innertubex, str24, matcherMatchResultFind$default322222 == null ? (String) ((ReversedListReadOnly) matcherMatchResultFind$default322222.getGroupValues()).get(i2) : null, str25);
                }
                return coroutineSingletons;
            }
            z2 = anonymousClass13.Z$0;
            queueMenuKt$QueueMenu$7$1$1$12 = anonymousClass13.L$7;
            str10 = anonymousClass13.L$4;
            str9 = anonymousClass13.L$3;
            str8 = anonymousClass13.L$2;
            str6 = anonymousClass13.L$1;
            try {
                ResultKt.throwOnFailure(text);
                i2 = 1;
                coroutineSingletons = coroutineSingletons2;
                anonymousClass12 = anonymousClass13;
            } catch (Exception e3) {
                Exception e4 = e3;
                str20 = str9;
                str5 = str10;
                i2 = 1;
                coroutineSingletons = coroutineSingletons2;
                queueMenuKt$QueueMenu$7$1$1$1 = queueMenuKt$QueueMenu$7$1$1$12;
                anonymousClass12 = anonymousClass13;
                z3 = z2;
                exc = e4;
                str7 = str8;
                if (str5 != null) {
                }
            }
            str11 = (String) text;
            str12 = str8;
            r9 = 0;
            str13 = str11;
            strExtractPlayerUrl$com_github_MetrolistGroup_innertubex = ytConfigParserImpl.extractPlayerUrl$com_github_MetrolistGroup_innertubex(str13);
            r92 = r9;
            if (strExtractPlayerUrl$com_github_MetrolistGroup_innertubex != null) {
            }
            return coroutineSingletons;
        } catch (CancellationException e5) {
            throw e5;
        }
    }

    public final Object fetchEmbeddedConfig(String str, ContinuationImpl continuationImpl) {
        if (SAFE_VIDEO_ID.matches(str)) {
            return fetchConfigPage(false, IntIntPair$$ExternalSyntheticOutline0.m("https://www.youtube.com/embed/", str, "?html5=1"), "embed", "https://www.reddit.com/", continuationImpl);
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Invalid video ID");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchIframePlayerUrl(ContinuationImpl continuationImpl) throws IOException {
        C01291 c01291;
        YtConfigParserImpl ytConfigParserImpl;
        Url Url;
        YouTube$$ExternalSyntheticLambda2 youTube$$ExternalSyntheticLambda2;
        Exception exc;
        String strM;
        if (continuationImpl instanceof C01291) {
            c01291 = (C01291) continuationImpl;
            int i = c01291.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01291.label = i - Integer.MIN_VALUE;
            } else {
                c01291 = new C01291(continuationImpl);
            }
        }
        C01291 c012912 = c01291;
        Object text = c012912.result;
        int i2 = c012912.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(text);
                try {
                    Url = URLUtilsKt.Url("https://www.youtube.com/iframe_api");
                    youTube$$ExternalSyntheticLambda2 = new YouTube$$ExternalSyntheticLambda2((byte) 25);
                    c012912.label = 1;
                    ytConfigParserImpl = this;
                } catch (Exception e) {
                    e = e;
                    ytConfigParserImpl = this;
                    exc = e;
                    strM = Format$$ExternalSyntheticOutline0.m(exc);
                    if (strM == null) {
                    }
                    EntryPoints.d$default(ytConfigParserImpl.logger, "YtConfigParser", "iframe player URL unavailable type=".concat(strM), null, 12);
                    return null;
                }
                try {
                    text = ytConfigParserImpl.getText(Url, ByteChannelKt.CHANNEL_MAX_SIZE, null, youTube$$ExternalSyntheticLambda2, c012912);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (text == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (Exception e2) {
                    e = e2;
                    exc = e;
                    strM = Format$$ExternalSyntheticOutline0.m(exc);
                    if (strM == null) {
                    }
                    EntryPoints.d$default(ytConfigParserImpl.logger, "YtConfigParser", "iframe player URL unavailable type=".concat(strM), null, 12);
                    return null;
                }
            } else {
                if (i2 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                try {
                    ResultKt.throwOnFailure(text);
                    ytConfigParserImpl = this;
                } catch (Exception e3) {
                    exc = e3;
                    ytConfigParserImpl = this;
                    strM = Format$$ExternalSyntheticOutline0.m(exc);
                    if (strM == null) {
                        strM = "Exception";
                    }
                    EntryPoints.d$default(ytConfigParserImpl.logger, "YtConfigParser", "iframe player URL unavailable type=".concat(strM), null, 12);
                    return null;
                }
            }
            String strExtractPlayerId$com_github_MetrolistGroup_innertubex = extractPlayerId$com_github_MetrolistGroup_innertubex((String) text);
            if (strExtractPlayerId$com_github_MetrolistGroup_innertubex == null) {
                return null;
            }
            return validatePlayerUrl("https://www.youtube.com/s/player/" + strExtractPlayerId$com_github_MetrolistGroup_innertubex + "/player_ias.vflset/en_GB/base.js");
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:52|(8:(3:11|47|(1:(5:14|15|32|33|34)(2:18|19))(3:20|21|(3:24|33|34)))(1:25)|50|28|29|(1:31)|32|33|34)|48|26|27) */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006c, code lost:
    
        r1 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPlayerSignatureTimestamp(String str, ContinuationImpl continuationImpl) throws IOException {
        C01301 c01301;
        YtConfigParserImpl ytConfigParserImpl;
        Url Url;
        YouTube$$ExternalSyntheticLambda2 youTube$$ExternalSyntheticLambda2;
        Exception exc;
        String strM;
        String str2;
        if (continuationImpl instanceof C01301) {
            c01301 = (C01301) continuationImpl;
            int i = c01301.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01301.label = i - Integer.MIN_VALUE;
            } else {
                c01301 = new C01301(continuationImpl);
            }
        }
        C01301 c013012 = c01301;
        Object text = c013012.result;
        int i2 = c013012.label;
        try {
            try {
                if (i2 != 0) {
                    try {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(text);
                            ytConfigParserImpl = this;
                            str2 = (String) text;
                            return extractSignatureTimestamp$com_github_MetrolistGroup_innertubex(str2);
                        }
                        str = c013012.L$0;
                        ResultKt.throwOnFailure(text);
                        str2 = (String) text;
                        if (str2 != null) {
                            ytConfigParserImpl = this;
                            return extractSignatureTimestamp$com_github_MetrolistGroup_innertubex(str2);
                        }
                    } catch (Exception e) {
                        exc = e;
                        ytConfigParserImpl = this;
                        strM = Format$$ExternalSyntheticOutline0.m(exc);
                        if (strM == null) {
                            strM = "Exception";
                        }
                        EntryPoints.d$default(ytConfigParserImpl.logger, "YtConfigParser", "player JS timestamp unavailable type=".concat(strM), null, 12);
                        return null;
                    }
                } else {
                    ResultKt.throwOnFailure(text);
                }
                text = ytConfigParserImpl.getText(Url, 8388608, null, youTube$$ExternalSyntheticLambda2, c013012);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (text == coroutineSingletons) {
                    return coroutineSingletons;
                }
                str2 = (String) text;
                return extractSignatureTimestamp$com_github_MetrolistGroup_innertubex(str2);
            } catch (Exception e2) {
                e = e2;
                exc = e;
                strM = Format$$ExternalSyntheticOutline0.m(exc);
                if (strM == null) {
                }
                EntryPoints.d$default(ytConfigParserImpl.logger, "YtConfigParser", "player JS timestamp unavailable type=".concat(strM), null, 12);
                return null;
            }
            Url = URLUtilsKt.Url(str);
            youTube$$ExternalSyntheticLambda2 = new YouTube$$ExternalSyntheticLambda2((byte) 24);
            c013012.L$0 = null;
            c013012.label = 2;
            ytConfigParserImpl = this;
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006f -> B:20:0x0070). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getText(Url url, int i, Function2 function2, Function1 function1, ContinuationImpl continuationImpl) throws Exception {
        C01311 c01311;
        int i2;
        Function2 function22;
        Function1 function12;
        C01311 c013112;
        int i3;
        int i4;
        Ref$ObjectRef ref$ObjectRef;
        Object failure;
        if (continuationImpl instanceof C01311) {
            c01311 = (C01311) continuationImpl;
            int i5 = c01311.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c01311.label = i5 - Integer.MIN_VALUE;
            } else {
                c01311 = new C01311(continuationImpl);
            }
        }
        Object textWithoutRedirects = c01311.result;
        int i6 = c01311.label;
        if (i6 == 0) {
            Ref$ObjectRef ref$ObjectRefM5m = IntIntPair$$ExternalSyntheticOutline0.m5m(textWithoutRedirects);
            ref$ObjectRefM5m.element = url;
            i2 = i;
            function22 = function2;
            function12 = function1;
            c013112 = c01311;
            i3 = 4;
            i4 = 0;
            ref$ObjectRef = ref$ObjectRefM5m;
            if (i4 < i3) {
            }
        } else {
            if (i6 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i4 = c01311.I$3;
            int i7 = c01311.I$2;
            i3 = c01311.I$1;
            int i8 = c01311.I$0;
            ref$ObjectRef = c01311.L$3;
            Function1 function13 = c01311.L$2;
            Function2 function23 = c01311.L$1;
            ResultKt.throwOnFailure(textWithoutRedirects);
            i2 = i8;
            c013112 = c01311;
            function12 = function13;
            function22 = function23;
            RestrictedTextResponse restrictedTextResponse = (RestrictedTextResponse) textWithoutRedirects;
            HttpStatusCode httpStatusCode = restrictedTextResponse.status;
            if (HttpStatusCodeKt.isSuccess(httpStatusCode)) {
                String str = restrictedTextResponse.headers.get(HttpHeaders.Location);
                if (str != null) {
                    if (!REDIRECT_STATUS_CODES.contains(new Integer(httpStatusCode.getValue())) || i4 >= 3) {
                        str = null;
                    }
                    if (str != null) {
                        try {
                        } catch (Throwable th) {
                            failure = new Result.Failure(th);
                        }
                        failure = URLParserKt.takeFrom(URLUtilsKt.URLBuilder((Url) ref$ObjectRef.element), str).build();
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        Url url2 = (Url) failure;
                        if (url2 != null) {
                            if (!Intrinsics.areEqual(url2.getProtocol().getName(), "https") || url2.getPort() != 443 || !approvedYouTubeHost(url2.getHost()) || url2.getUser() != null || url2.getPassword() != null || (!Intrinsics.areEqual(url2.getEncodedPath(), "/watch") && !Intrinsics.areEqual(url2.getEncodedPath(), "/iframe_api") && !EMBED_PATH.matches(url2.getEncodedPath()) && !PLAYER_PATH.matches(url2.getEncodedPath()))) {
                                url2 = null;
                            }
                            if (url2 != null) {
                                ref$ObjectRef.element = url2;
                                i4 = i7 + 1;
                                if (i4 < i3) {
                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Too many redirects");
                                    return null;
                                }
                                Url url3 = (Url) ref$ObjectRef.element;
                                c013112.L$1 = function22;
                                c013112.L$2 = function12;
                                c013112.L$3 = ref$ObjectRef;
                                c013112.I$0 = i2;
                                c013112.I$1 = i3;
                                c013112.I$2 = i4;
                                c013112.I$3 = i4;
                                c013112.label = 1;
                                textWithoutRedirects = RegexKt.getTextWithoutRedirects(this.httpClient, url3, i2, function22, function12, c013112);
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (textWithoutRedirects == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                i7 = i4;
                                RestrictedTextResponse restrictedTextResponse2 = (RestrictedTextResponse) textWithoutRedirects;
                                HttpStatusCode httpStatusCode2 = restrictedTextResponse2.status;
                                if (HttpStatusCodeKt.isSuccess(httpStatusCode2)) {
                                    String str2 = restrictedTextResponse2.body;
                                    if (str2 != null) {
                                        return str2;
                                    }
                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Required value was null.");
                                    return null;
                                }
                            }
                        }
                    }
                }
                throw new IllegalStateException(("HTTP " + httpStatusCode2.getValue()).toString());
            }
        }
    }
}
