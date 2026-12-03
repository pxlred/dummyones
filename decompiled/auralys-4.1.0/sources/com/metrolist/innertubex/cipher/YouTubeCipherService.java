package com.metrolist.innertubex.cipher;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.material3.IconKt$$ExternalSyntheticLambda1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import coil3.network.NetworkFetcher;
import com.metrolist.innertube.YouTube$$ExternalSyntheticLambda2;
import com.metrolist.innertubex.InnerTube$executeMutation$2$1;
import com.metrolist.innertubex.cipher.GitHubPlayerConfigClient;
import com.metrolist.innertubex.cipher.PlayerScriptParser;
import com.metrolist.innertubex.cipher.RemotePlayerConfigParser;
import com.metrolist.innertubex.extraction.InnerTubeExtractor;
import com.metrolist.innertubex.models.response.PlayerResponse;
import com.metrolist.music.utils.SyncUtils$executeLikeSong$2$1;
import com.yalantis.ucrop.view.CropImageView;
import dagger.hilt.EntryPoints;
import io.ktor.client.HttpClient;
import io.ktor.http.CodecsKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SubSequence;
import kotlin.text.MatchResult;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.InstantJvmKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.serialization.json.JsonImpl;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.Path;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class YouTubeCipherService {
    public static final Regex N_PARAMETER_REGEX = new Regex("[&?]n=([^&#]+)");
    public static final Regex QUERY_PARAMETER_NAME_REGEX = new Regex("[A-Za-z][A-Za-z0-9._~-]*");
    public final LinkedHashMap cache;
    public final MutexImpl cacheMutex;
    public final EjsChallengeSolver ejs;
    public final GitHubPlayerConfigClient githubPreprocessedPlayer;
    public final HttpClient httpClient;
    public final PathKt$$ExternalSyntheticBUOutline0 logger;
    public final MutexImpl operationMutex;
    public final LinkedHashMap playerCodeCache;
    public final LinkedHashMap playerCodeDownloads;
    public final RemotePlayerConfigStore remotePlayerConfigStore;
    public final LinkedHashMap zemerCache;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class CachedSolver {
        public final QuickJsEngine engine;
        public final YouTubeCipherService$createSolver$nSolver$1 nSolver;
        public final String playerUrl;
        public final YouTubeCipherService$createSolver$nSolver$1 sigSolver;

        public CachedSolver(String str, QuickJsEngine quickJsEngine, YouTubeCipherService$createSolver$nSolver$1 youTubeCipherService$createSolver$nSolver$1, YouTubeCipherService$createSolver$nSolver$1 youTubeCipherService$createSolver$nSolver$12) {
            str.getClass();
            quickJsEngine.getClass();
            this.playerUrl = str;
            this.engine = quickJsEngine;
            this.nSolver = youTubeCipherService$createSolver$nSolver$1;
            this.sigSolver = youTubeCipherService$createSolver$nSolver$12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof CachedSolver) {
                CachedSolver cachedSolver = (CachedSolver) obj;
                return Intrinsics.areEqual(this.playerUrl, cachedSolver.playerUrl) && Intrinsics.areEqual(this.engine, cachedSolver.engine) && this.nSolver == cachedSolver.nSolver && this.sigSolver == cachedSolver.sigSolver;
            }
            return false;
        }

        public final int hashCode() {
            return this.sigSolver.hashCode() + ((this.nSolver.hashCode() + ((this.engine.hashCode() + (this.playerUrl.hashCode() * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "CachedSolver(playerUrl=" + this.playerUrl + ", engine=" + this.engine + ", nSolver=" + this.nSolver + ", sigSolver=" + this.sigSolver + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class CachedZemerSolver {
        public final RemotePlayerConfigParser.HardcodedPlayerConfig config;
        public final long configEpoch;
        public final ZemerCipherSolver solver;

        public CachedZemerSolver(RemotePlayerConfigParser.HardcodedPlayerConfig hardcodedPlayerConfig, long j, ZemerCipherSolver zemerCipherSolver) {
            hardcodedPlayerConfig.getClass();
            zemerCipherSolver.getClass();
            this.config = hardcodedPlayerConfig;
            this.configEpoch = j;
            this.solver = zemerCipherSolver;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CachedZemerSolver)) {
                return false;
            }
            CachedZemerSolver cachedZemerSolver = (CachedZemerSolver) obj;
            return Intrinsics.areEqual(this.config, cachedZemerSolver.config) && this.configEpoch == cachedZemerSolver.configEpoch && Intrinsics.areEqual(this.solver, cachedZemerSolver.solver);
        }

        public final int hashCode() {
            return this.solver.hashCode() + IntIntPair$$ExternalSyntheticOutline0.m(this.config.hashCode() * 31, 31, this.configEpoch);
        }

        public final String toString() {
            return "CachedZemerSolver(config=" + this.config + ", configEpoch=" + this.configEpoch + ", solver=" + this.solver + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class PlayerCodeResult {
        public final String code;
        public final String source;

        public PlayerCodeResult(String str, String str2) {
            str.getClass();
            this.code = str;
            this.source = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlayerCodeResult)) {
                return false;
            }
            PlayerCodeResult playerCodeResult = (PlayerCodeResult) obj;
            return Intrinsics.areEqual(this.code, playerCodeResult.code) && this.source.equals(playerCodeResult.source);
        }

        public final int hashCode() {
            return this.source.hashCode() + (this.code.hashCode() * 31);
        }

        public final String toString() {
            return Fragment$5$$ExternalSyntheticOutline0.m("PlayerCodeResult(code=", this.code, ", source=", this.source, ")");
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class PlayerScriptHttpException extends IllegalStateException {
        public final boolean retryable;

        public PlayerScriptHttpException(int i, boolean z) {
            super(IntIntPair$$ExternalSyntheticOutline0.m(i, "Player script request failed with HTTP "));
            this.retryable = z;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class RemoteSolveResult {
        public final Map nByChallenge;
        public final Map sigByChallenge;

        public RemoteSolveResult(Map map, Map map2) {
            map.getClass();
            this.sigByChallenge = map;
            this.nByChallenge = map2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RemoteSolveResult)) {
                return false;
            }
            RemoteSolveResult remoteSolveResult = (RemoteSolveResult) obj;
            return Intrinsics.areEqual(this.sigByChallenge, remoteSolveResult.sigByChallenge) && this.nByChallenge.equals(remoteSolveResult.nByChallenge);
        }

        public final int hashCode() {
            return this.nByChallenge.hashCode() + (this.sigByChallenge.hashCode() * 31);
        }

        public final String toString() {
            return "RemoteSolveResult(sigByChallenge=" + this.sigByChallenge + ", nByChallenge=" + this.nByChallenge + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.YouTubeCipherService$createSolver$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public String L$0;
        public PlayerScriptParser.ParseResult L$2;
        public String L$3;
        public QuickJsEngine L$4;
        public Throwable L$5;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YouTubeCipherService.this.createSolver(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.YouTubeCipherService$dispose$1, reason: invalid class name and case insensitive filesystem */
    public final class C01061 extends ContinuationImpl {
        public Mutex L$0;
        public MutexImpl L$1;
        public List L$3;
        public Iterator L$4;
        public int label;
        public /* synthetic */ Object result;

        public C01061(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YouTubeCipherService.this.dispose(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.YouTubeCipherService$downloadPlayerScript$1, reason: invalid class name and case insensitive filesystem */
    public final class C01071 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public int I$2;
        public Url L$1;
        public Ref$ObjectRef L$2;
        public int label;
        public /* synthetic */ Object result;

        public C01071(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YouTubeCipherService.this.downloadPlayerScript(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.YouTubeCipherService$getOrCreateSolver$4, reason: invalid class name */
    public final class AnonymousClass4 extends ContinuationImpl {
        public String L$0;
        public String L$1;
        public Ref$ObjectRef L$2;
        public Object L$3;
        public Iterator L$5;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass4(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YouTubeCipherService.this.getOrCreateSolver(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.YouTubeCipherService$getOrCreateZemerSolver$1, reason: invalid class name and case insensitive filesystem */
    public final class C01081 extends ContinuationImpl {
        public long J$0;
        public String L$0;
        public String L$1;
        public RemotePlayerConfigParser.HardcodedPlayerConfig L$2;
        public Ref$ObjectRef L$3;
        public Ref$ObjectRef L$4;
        public Object L$5;
        public Iterator L$7;
        public int label;
        public /* synthetic */ Object result;

        public C01081(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YouTubeCipherService.this.getOrCreateZemerSolver(null, null, null, 0L, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.YouTubeCipherService$getOrDownloadPlayerCode$1, reason: invalid class name and case insensitive filesystem */
    public final class C01091 extends ContinuationImpl {
        public String L$0;
        public Ref$ObjectRef L$1;
        public Ref$ObjectRef L$2;
        public Ref$BooleanRef L$3;
        public Object L$4;
        public Serializable L$5;
        public MutexImpl L$6;
        public int label;
        public /* synthetic */ Object result;

        public C01091(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YouTubeCipherService.this.getOrDownloadPlayerCode(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.YouTubeCipherService$preloadCanonicalPlayerCode$1, reason: invalid class name and case insensitive filesystem */
    public final class C01101 extends ContinuationImpl {
        public long J$0;
        public String L$0;
        public Mutex L$1;
        public int label;
        public /* synthetic */ Object result;

        public C01101(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YouTubeCipherService.this.preloadCanonicalPlayerCode(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.YouTubeCipherService$prewarmEjs$1, reason: invalid class name and case insensitive filesystem */
    public final class C01111 extends ContinuationImpl {
        public Mutex L$0;
        public int label;
        public /* synthetic */ Object result;

        public C01111(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YouTubeCipherService.this.prewarmEjs(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.YouTubeCipherService$processFormatWithSolver$1, reason: invalid class name and case insensitive filesystem */
    public final class C01121 extends ContinuationImpl {
        public CachedSolver L$0;
        public PlayerResponse.StreamingData.Format L$1;
        public LinkedHashMap L$3;
        public Serializable L$4;
        public String L$5;
        public int label;
        public /* synthetic */ Object result;

        public C01121(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YouTubeCipherService.this.processFormatWithSolver(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.YouTubeCipherService$processNParameterWithSolver$1, reason: invalid class name and case insensitive filesystem */
    public final class C01131 extends ContinuationImpl {
        public String L$1;
        public MatcherMatchResult L$2;
        public int label;
        public /* synthetic */ Object result;

        public C01131(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YouTubeCipherService.this.processNParameterWithSolver(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.YouTubeCipherService$refreshAfterStreamRejection$1, reason: invalid class name and case insensitive filesystem */
    public final class C01141 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C01141(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YouTubeCipherService.this.refreshAfterStreamRejection(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.YouTubeCipherService$solveWithGitHubConfig$1, reason: invalid class name and case insensitive filesystem */
    public final class C01151 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C01151(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YouTubeCipherService.this.solveWithGitHubConfig(null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.YouTubeCipherService$solveWithZemerConfig$1, reason: invalid class name and case insensitive filesystem */
    public final class C01161 extends ContinuationImpl {
        public String L$0;
        public List L$1;
        public Collection L$11;
        public Iterator L$13;
        public String L$16;
        public Map L$17;
        public List L$2;
        public RemotePlayerConfigStore L$3;
        public RemotePlayerConfigParser.HardcodedPlayerConfig L$5;
        public String L$6;
        public ZemerCipherSolver L$8;
        public int label;
        public /* synthetic */ Object result;

        public C01161(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YouTubeCipherService.this.solveWithZemerConfig(null, null, null, this);
        }
    }

    public YouTubeCipherService(HttpClient httpClient, RemotePlayerConfigStore remotePlayerConfigStore, PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0) {
        httpClient.getClass();
        pathKt$$ExternalSyntheticBUOutline0.getClass();
        this.httpClient = httpClient;
        this.remotePlayerConfigStore = remotePlayerConfigStore;
        this.logger = pathKt$$ExternalSyntheticBUOutline0;
        EjsChallengeSolver ejsChallengeSolver = new EjsChallengeSolver(new QuickJsEngine(), pathKt$$ExternalSyntheticBUOutline0);
        this.ejs = ejsChallengeSolver;
        this.githubPreprocessedPlayer = new GitHubPlayerConfigClient(httpClient, ejsChallengeSolver, remotePlayerConfigStore.repository, new NetworkFetcher.AnonymousClass2(1, remotePlayerConfigStore, RemotePlayerConfigStore.class, "validatedSourceUrlOrNull", "validatedSourceUrlOrNull$com_github_MetrolistGroup_innertubex(Ljava/lang/String;)Lio/ktor/http/Url;", 0, (byte) 26), pathKt$$ExternalSyntheticBUOutline0);
        this.cache = new LinkedHashMap();
        this.zemerCache = new LinkedHashMap();
        this.playerCodeCache = new LinkedHashMap();
        this.playerCodeDownloads = new LinkedHashMap();
        this.cacheMutex = new MutexImpl();
        this.operationMutex = new MutexImpl();
    }

    public static String appendQueryParameter$com_github_MetrolistGroup_innertubex(String str, String str2, String str3) {
        str.getClass();
        if (!isApprovedMediaUrl(str) || !QUERY_PARAMETER_NAME_REGEX.matches(str2) || StringsKt.isBlank(str3) || str3.length() > 262144) {
            return null;
        }
        int iIndexOf$default = StringsKt.indexOf$default(str, '#', 0, 6);
        Integer numValueOf = iIndexOf$default >= 0 ? Integer.valueOf(iIndexOf$default) : null;
        int iIntValue = numValueOf != null ? numValueOf.intValue() : str.length();
        int iIndexOf$default2 = StringsKt.indexOf$default(str, '?', 0, 6);
        String str4 = (iIndexOf$default2 < 0 || iIndexOf$default2 >= iIntValue) ? "?" : (iIntValue <= 0 || !StringsKt.contains$default("?&", str.charAt(iIntValue + (-1)))) ? "&" : "";
        StringBuilder sb = new StringBuilder(str3.length() + str2.length() + str.length() + 2);
        sb.append((CharSequence) str, 0, iIntValue);
        sb.append(str4);
        sb.append(str2);
        sb.append('=');
        sb.append(encodeQueryComponent(str3));
        sb.append((CharSequence) str, iIntValue, str.length());
        return sb.toString();
    }

    public static String encodeQueryComponent(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (byte b : StringsKt__StringsJVMKt.encodeToByteArray(str)) {
            int i = b & 255;
            if ((48 > i || i >= 58) && ((65 > i || i >= 91) && !((97 <= i && i < 123) || i == 45 || i == 46 || i == 95 || i == 126))) {
                sb.append('%');
                sb.append("0123456789ABCDEF".charAt(i >>> 4));
                sb.append("0123456789ABCDEF".charAt(b & 15));
            } else {
                sb.append((char) i);
            }
        }
        return sb.toString();
    }

    public static String extractNParameter(String str) {
        MatcherMatchResult matcherMatchResultFindNParameter = findNParameter(str);
        if (matcherMatchResultFindNParameter != null) {
            return (String) ((ReversedListReadOnly) matcherMatchResultFindNParameter.getGroupValues()).get(1);
        }
        return null;
    }

    public static MatcherMatchResult findNParameter(String str) {
        if (isApprovedMediaUrl(str)) {
            int iIndexOf$default = StringsKt.indexOf$default(str, '#', 0, 6);
            Integer numValueOf = Integer.valueOf(iIndexOf$default);
            if (iIndexOf$default < 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : str.length();
            MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(N_PARAMETER_REGEX, str);
            if (matcherMatchResultFind$default != null && matcherMatchResultFind$default.getRange().first < iIntValue) {
                return matcherMatchResultFind$default;
            }
        }
        return null;
    }

    public static boolean isApprovedMediaUrl(String str) {
        Object failure;
        int length = str.length();
        if (1 > length || length >= 16385) {
            return false;
        }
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
            return false;
        }
        return Intrinsics.areEqual(url.getProtocol().getName(), "https") && url.getPort() == 443 && (Intrinsics.areEqual(url.getHost(), "googlevideo.com") || StringsKt__StringsJVMKt.endsWith(url.getHost(), ".googlevideo.com", false) || Intrinsics.areEqual(url.getHost(), "youtube.com") || StringsKt__StringsJVMKt.endsWith(url.getHost(), ".youtube.com", false)) && Intrinsics.areEqual(url.getEncodedPath(), "/videoplayback") && url.getUser() == null && url.getPassword() == null;
    }

    public static String logId(String str) {
        String strExtractPlayerHash = RemotePlayerConfigParser.extractPlayerHash(str);
        return strExtractPlayerHash == null ? "unknown" : strExtractPlayerHash;
    }

    public static LinkedHashMap parseCipherParams(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = StringsKt.split$default(str, new String[]{"&"}, 0, 6).iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt.split$default((String) it.next(), new String[]{"="}, 2, 2);
            if (listSplit$default.size() == 2) {
                Object obj = listSplit$default.get(0);
                String str2 = (String) listSplit$default.get(1);
                str2.getClass();
                linkedHashMap.put(obj, CodecsKt.decodeURLQueryComponent$default(str2, 0, 0, true, null, 11, null));
            }
        }
        return linkedHashMap;
    }

    public static String replaceQueryParameter$com_github_MetrolistGroup_innertubex(String str, MatchResult matchResult, String str2) {
        str.getClass();
        matchResult.getClass();
        int iIndexOf$default = StringsKt.indexOf$default(str, '#', 0, 6);
        Integer numValueOf = Integer.valueOf(iIndexOf$default);
        if (iIndexOf$default < 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : str.length();
        if (isApprovedMediaUrl(str)) {
            MatcherMatchResult matcherMatchResult = (MatcherMatchResult) matchResult;
            if (matcherMatchResult.getRange().first < iIntValue && !StringsKt.isBlank(str2) && str2.length() <= 262144) {
                return StringsKt.replaceRange(str, (matcherMatchResult.getRange().last + 1) - ((String) ((ReversedListReadOnly) matcherMatchResult.getGroupValues()).get(1)).length(), matcherMatchResult.getRange().last + 1, encodeQueryComponent(str2)).toString();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x026e A[Catch: all -> 0x0284, TRY_LEAVE, TryCatch #0 {all -> 0x0284, blocks: (B:100:0x0268, B:102:0x026e, B:93:0x024e, B:96:0x0261, B:89:0x023b), top: B:123:0x023b }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.metrolist.innertubex.cipher.PlayerScriptParser$ParseResult, com.metrolist.innertubex.cipher.QuickJsEngine, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createSolver(String str, String str2, ContinuationImpl continuationImpl) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ?? r1;
        String string;
        PlayerScriptParser.ParseResult parseResult;
        String str3;
        PlayerScriptParser.ParseResult parseResult2;
        String str4;
        PlayerScriptParser.ParseResult parseResult3;
        QuickJsEngine quickJsEngine;
        QuickJsEngine quickJsEngine2;
        QuickJsEngine quickJsEngine3;
        QuickJsEngine quickJsEngine4;
        QuickJsEngine quickJsEngine5;
        Pair pair;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object obj = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 != 0) {
            try {
            } catch (Throwable th) {
                th = th;
                r1 = 0;
                quickJsEngine = i2;
                anonymousClass1.L$0 = r1;
                anonymousClass1.L$2 = r1;
                anonymousClass1.L$3 = r1;
                anonymousClass1.L$4 = r1;
                anonymousClass1.L$5 = th;
                anonymousClass1.label = 4;
                if (quickJsEngine.dispose(anonymousClass1) != coroutineSingletons) {
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th2 = anonymousClass1.L$5;
                        ResultKt.throwOnFailure(obj);
                        throw th2;
                    }
                    QuickJsEngine quickJsEngine6 = anonymousClass1.L$4;
                    parseResult3 = anonymousClass1.L$2;
                    str4 = anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj);
                    quickJsEngine4 = quickJsEngine6;
                    parseResult2 = parseResult3;
                    quickJsEngine3 = quickJsEngine4;
                    return new CachedSolver(str4, quickJsEngine3, new YouTubeCipherService$createSolver$nSolver$1(parseResult2.nFunctionCode == null, quickJsEngine3, null, (byte) 0), new YouTubeCipherService$createSolver$nSolver$1(parseResult2.sigFunctionCode == null, quickJsEngine3, null, (byte) 1));
                }
                QuickJsEngine quickJsEngine7 = anonymousClass1.L$4;
                string = anonymousClass1.L$3;
                parseResult2 = anonymousClass1.L$2;
                String str5 = anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                str4 = str5;
                quickJsEngine2 = quickJsEngine7;
                quickJsEngine3 = quickJsEngine2;
                if (!StringsKt.isBlank(string)) {
                    anonymousClass1.L$0 = str4;
                    anonymousClass1.L$2 = parseResult2;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = quickJsEngine2;
                    anonymousClass1.label = 3;
                    if (quickJsEngine2.execute(string, anonymousClass1) != coroutineSingletons) {
                        parseResult3 = parseResult2;
                        quickJsEngine4 = quickJsEngine2;
                        parseResult2 = parseResult3;
                        quickJsEngine3 = quickJsEngine4;
                    }
                    return coroutineSingletons;
                }
                return new CachedSolver(str4, quickJsEngine3, new YouTubeCipherService$createSolver$nSolver$1(parseResult2.nFunctionCode == null, quickJsEngine3, null, (byte) 0), new YouTubeCipherService$createSolver$nSolver$1(parseResult2.sigFunctionCode == null, quickJsEngine3, null, (byte) 1));
            }
            QuickJsEngine quickJsEngine8 = anonymousClass1.L$4;
            string = anonymousClass1.L$3;
            parseResult = anonymousClass1.L$2;
            str3 = anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            quickJsEngine5 = quickJsEngine8;
        } else {
            ResultKt.throwOnFailure(obj);
            Regex regex = PlayerScriptParser.functionPattern;
            str2.getClass();
            Pair pairExtractSplitJoinByIndex = PlayerScriptParser.extractSplitJoinByIndex(0, str2);
            String str6 = (String) pairExtractSplitJoinByIndex.first;
            String str7 = (String) pairExtractSplitJoinByIndex.second;
            List list = SequencesKt.toList(SequencesKt.mapNotNull(Regex.findAll$default(PlayerScriptParser.functionPattern, str2), new IconKt$$ExternalSyntheticLambda1(str2, (byte) 12)));
            int size = list.size();
            int i3 = 1;
            try {
                while (true) {
                    if (i3 >= size) {
                        if (list.isEmpty() || str6 != null) {
                            SubSequence.AnonymousClass1 anonymousClass12 = new SubSequence.AnonymousClass1(Regex.findAll$default(new Regex("(?s)function\\s+([a-zA-Z_$][a-zA-Z0-9_$]*)\\s*\\(\\s*a\\s*\\)\\s*\\{[^{}]*a\\s*[=.][^{}]*reverse[^{}]*\\}"), str2));
                            while (anonymousClass12.hasNext()) {
                                String str8 = (String) ((ReversedListReadOnly) ((MatcherMatchResult) ((MatchResult) anonymousClass12.next())).getGroupValues()).get(1);
                                String strExtractFunctionByName = PlayerScriptParser.extractFunctionByName(str2, str8);
                                if (strExtractFunctionByName != null && !strExtractFunctionByName.equals(str6) && (StringsKt.contains(strExtractFunctionByName, "reverse", false) || StringsKt.contains(strExtractFunctionByName, "splice", false) || StringsKt.contains(strExtractFunctionByName, "slice", false))) {
                                    pair = new Pair(strExtractFunctionByName, str8);
                                    break;
                                }
                            }
                            pair = new Pair(null, null);
                        } else {
                            pair = PlayerScriptParser.extractSplitJoinByIndex(1, str2);
                            if (pair.first == null) {
                            }
                        }
                        return new CachedSolver(str4, quickJsEngine3, new YouTubeCipherService$createSolver$nSolver$1(parseResult2.nFunctionCode == null, quickJsEngine3, null, (byte) 0), new YouTubeCipherService$createSolver$nSolver$1(parseResult2.sigFunctionCode == null, quickJsEngine3, null, (byte) 1));
                    }
                    String str9 = ((PlayerScriptParser.FunctionMatch) list.get(i3)).name;
                    String strExtractFunctionByName2 = PlayerScriptParser.extractFunctionByName(str2, str9);
                    if (strExtractFunctionByName2 != null && !strExtractFunctionByName2.equals(str6)) {
                        pair = new Pair(strExtractFunctionByName2, str9);
                        break;
                    }
                    i3++;
                }
                anonymousClass1.L$0 = str;
                anonymousClass1.L$2 = parseResult;
                anonymousClass1.L$3 = string;
                anonymousClass1.L$4 = quickJsEngine2;
                anonymousClass1.label = 1;
            } catch (Throwable th3) {
                th = th3;
                r1 = 0;
                quickJsEngine = quickJsEngine2;
                anonymousClass1.L$0 = r1;
                anonymousClass1.L$2 = r1;
                anonymousClass1.L$3 = r1;
                anonymousClass1.L$4 = r1;
                anonymousClass1.L$5 = th;
                anonymousClass1.label = 4;
                if (quickJsEngine.dispose(anonymousClass1) != coroutineSingletons) {
                    return coroutineSingletons;
                }
                throw th;
            }
            String str10 = (String) pair.first;
            String str11 = (String) pair.second;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = CollectionsKt__IterablesKt.listOf((Object[]) new Regex[]{new Regex("(?s)var\\s+([a-zA-Z_$][a-zA-Z0-9_$]*)\\s*=\\s*\\{\\s*[^}]*reverse[^}]*\\}"), new Regex("(?s)var\\s+([a-zA-Z_$][a-zA-Z0-9_$]*)\\s*=\\s*\\{\\s*[^}]*slice[^}]*\\}"), new Regex("(?s)var\\s+([a-zA-Z_$][a-zA-Z0-9_$]*)\\s*=\\s*\\{\\s*[^}]*splice[^}]*\\}")}).iterator();
            while (it.hasNext()) {
                SubSequence.AnonymousClass1 anonymousClass13 = new SubSequence.AnonymousClass1(Regex.findAll$default((Regex) it.next(), str2));
                while (anonymousClass13.hasNext()) {
                    MatcherMatchResult matcherMatchResult = (MatcherMatchResult) ((MatchResult) anonymousClass13.next());
                    int i4 = matcherMatchResult.getRange().first;
                    int iFindFunctionEnd = PlayerScriptParser.findFunctionEnd(i4, str2);
                    if (iFindFunctionEnd > i4) {
                        linkedHashMap.put((String) ((ReversedListReadOnly) matcherMatchResult.getGroupValues()).get(1), str2.substring(i4, iFindFunctionEnd));
                    }
                }
            }
            parseResult = new PlayerScriptParser.ParseResult(str6, str7, str10, str11, linkedHashMap);
            Regex regex2 = PlayerScriptParser.functionPattern;
            StringBuilder sb = new StringBuilder();
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                sb.append((String) ((Map.Entry) it2.next()).getValue());
                sb.append('\n');
            }
            String str12 = parseResult.nFunctionCode;
            if (str12 != null) {
                sb.append(str12);
                sb.append('\n');
                String str13 = parseResult.nInvoker;
                if (str13 != null && !StringsKt.isBlank(str13)) {
                    sb.append(StringsKt__IndentKt.trimIndent("\n                    function _solveN(input) {\n                        try { return " + str13 + "(input); } catch(e) { return null; }\n                    }\n                    "));
                    sb.append('\n');
                }
            }
            String str14 = parseResult.sigFunctionCode;
            if (str14 != null) {
                sb.append(str14);
                sb.append('\n');
                String str15 = parseResult.sigInvoker;
                if (str15 != null && !StringsKt.isBlank(str15)) {
                    sb.append(StringsKt__IndentKt.trimIndent("\n                    function _solveSig(input) {\n                        try { return " + str15 + "(input); } catch(e) { return null; }\n                    }\n                    "));
                    sb.append('\n');
                }
            }
            string = sb.toString();
            quickJsEngine2 = new QuickJsEngine();
            if (quickJsEngine2.initialize(anonymousClass1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            str3 = str;
            quickJsEngine5 = quickJsEngine2;
        }
        anonymousClass1.L$0 = str3;
        anonymousClass1.L$2 = parseResult;
        anonymousClass1.L$3 = string;
        anonymousClass1.L$4 = quickJsEngine5;
        anonymousClass1.label = 2;
        Object objExecute = quickJsEngine5.execute("if (typeof globalThis.XMLHttpRequest === \"undefined\") {\n    globalThis.XMLHttpRequest = { prototype: {} };\n}\nif (typeof URL === \"undefined\") {\n    globalThis.location = {\n        hash: \"\",\n        host: \"www.youtube.com\",\n        hostname: \"www.youtube.com\",\n        href: \"https://www.youtube.com/watch?v=yt-dlp-wins\",\n        origin: \"https://www.youtube.com\",\n        password: \"\",\n        pathname: \"/watch\",\n        port: \"\",\n        protocol: \"https:\",\n        search: \"?v=yt-dlp-wins\",\n        username: \"\",\n    };\n} else {\n    globalThis.location = new URL(\"https://www.youtube.com/watch?v=yt-dlp-wins\");\n}\nif (typeof globalThis.document === \"undefined\") {\n    globalThis.document = Object.create(null);\n}\nif (typeof globalThis.navigator === \"undefined\") {\n    globalThis.navigator = Object.create(null);\n}\nif (typeof globalThis.self === \"undefined\") {\n    globalThis.self = globalThis;\n}\nif (typeof globalThis.window === \"undefined\") {\n    globalThis.window = globalThis;\n}\nif (typeof globalThis.Intl === \"undefined\") {\n    const NumberFormat = function(locale, options) {\n        this.options = options || {};\n    };\n    NumberFormat.supportedLocalesOf = function(locales) {\n        return Array.isArray(locales) ? locales : [locales];\n    };\n    NumberFormat.prototype.format = function(value) {\n        let formatted = String(value);\n        const minimumDigits = this.options.minimumIntegerDigits || 0;\n        while (formatted.length < minimumDigits) formatted = \"0\" + formatted;\n        return formatted;\n    };\n    const DateTimeFormat = function() {};\n    DateTimeFormat.prototype.resolvedOptions = function() {\n        return { timeZone: \"UTC\" };\n    };\n    DateTimeFormat.prototype.format = function(value) {\n        return String(value);\n    };\n    globalThis.Intl = { NumberFormat, DateTimeFormat };\n}", anonymousClass1);
        if (objExecute != coroutineSingletons) {
            objExecute = Unit.INSTANCE;
        }
        if (objExecute == coroutineSingletons) {
            return coroutineSingletons;
        }
        parseResult2 = parseResult;
        str4 = str3;
        quickJsEngine2 = quickJsEngine5;
        quickJsEngine3 = quickJsEngine2;
        if (!StringsKt.isBlank(string)) {
        }
        return new CachedSolver(str4, quickJsEngine3, new YouTubeCipherService$createSolver$nSolver$1(parseResult2.nFunctionCode == null, quickJsEngine3, null, (byte) 0), new YouTubeCipherService$createSolver$nSolver$1(parseResult2.sigFunctionCode == null, quickJsEngine3, null, (byte) 1));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(3:(1:(1:(1:(5:15|76|16|69|70)(2:20|21))(7:22|81|23|24|91|(2:54|(3:56|(2:58|90)(2:59|89)|(2:88|61)(1:92))(4:87|62|(1:65)|(1:68)(0)))|67))(11:27|85|28|29|95|(3:48|(2:93|50)(1:96)|46)|94|53|91|(3:54|(0)(0)|92)|67))(14:32|83|33|34|79|44|45|95|(1:46)|94|53|91|(3:54|(0)(0)|92)|67)|74|75)(1:37))(3:38|(0)(0)|67)|78|41|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a1, code lost:
    
        if (r3.lock(r2) == r4) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f6, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f7, code lost:
    
        r12 = r14;
        r14 = r13;
        r13 = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dd A[Catch: all -> 0x00f6, TryCatch #1 {all -> 0x00f6, blocks: (B:54:0x00ff, B:56:0x0105, B:62:0x0124, B:46:0x00d7, B:48:0x00dd, B:53:0x00fb, B:45:0x00cf, B:72:0x0149, B:73:0x014c, B:41:0x0095, B:44:0x00a5), top: B:78:0x0095, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0105 A[Catch: all -> 0x00f6, TryCatch #1 {all -> 0x00f6, blocks: (B:54:0x00ff, B:56:0x0105, B:62:0x0124, B:46:0x00d7, B:48:0x00dd, B:53:0x00fb, B:45:0x00cf, B:72:0x0149, B:73:0x014c, B:41:0x0095, B:44:0x00a5), top: B:78:0x0095, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v15, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v10, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v14, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r9v5, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object dispose(ContinuationImpl continuationImpl) throws Throwable {
        C01061 c01061;
        MutexImpl mutexImpl;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        Iterator it;
        List list;
        Iterator it2;
        LinkedHashMap linkedHashMap = this.zemerCache;
        LinkedHashMap linkedHashMap2 = this.cache;
        if (continuationImpl instanceof C01061) {
            c01061 = (C01061) continuationImpl;
            int i = c01061.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01061.label = i - Integer.MIN_VALUE;
            } else {
                c01061 = new C01061(continuationImpl);
            }
        }
        Object obj = c01061.result;
        int i2 = c01061.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        Continuation continuation = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutexImpl = this.operationMutex;
            c01061.L$0 = mutexImpl;
            c01061.label = 1;
            if (mutexImpl.lock(c01061) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                mutex = c01061.L$1;
                ?? r9 = c01061.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    mutexImpl = r9;
                    try {
                        Collection collectionValues = linkedHashMap2.values();
                        collectionValues.getClass();
                        List list2 = CollectionsKt.toList(collectionValues);
                        Collection collectionValues2 = linkedHashMap.values();
                        collectionValues2.getClass();
                        List list3 = CollectionsKt.toList(collectionValues2);
                        linkedHashMap2.clear();
                        linkedHashMap.clear();
                        this.playerCodeCache.clear();
                        this.playerCodeDownloads.clear();
                        mutex.unlock(null);
                        it = list2.iterator();
                        list = list3;
                        while (it.hasNext()) {
                        }
                        it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                            }
                        }
                        return coroutineSingletons;
                    } finally {
                        mutex.unlock(null);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    mutex2 = r9;
                }
            } else if (i2 == 3) {
                it = c01061.L$4;
                list = c01061.L$3;
                ?? r3 = c01061.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    mutexImpl = r3;
                    while (it.hasNext()) {
                        QuickJsEngine quickJsEngine = ((CachedSolver) it.next()).engine;
                        c01061.L$0 = mutexImpl;
                        c01061.L$1 = null;
                        c01061.L$3 = list;
                        c01061.L$4 = it;
                        c01061.label = 3;
                        if (quickJsEngine.dispose(c01061) == coroutineSingletons) {
                            break;
                        }
                    }
                    it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                        }
                    }
                    return coroutineSingletons;
                } catch (Throwable th3) {
                    th = th3;
                    mutex2 = r3;
                }
            } else if (i2 == 4) {
                it2 = c01061.L$4;
                ?? r1 = c01061.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    mutexImpl = r1;
                    while (true) {
                        if (it2.hasNext()) {
                            ZemerCipherSolver zemerCipherSolver = ((CachedZemerSolver) it2.next()).solver;
                            c01061.L$0 = mutexImpl;
                            c01061.L$1 = null;
                            c01061.L$3 = null;
                            c01061.L$4 = it2;
                            c01061.label = 4;
                            Object objDispose = zemerCipherSolver.engine.dispose(c01061);
                            if (objDispose != coroutineSingletons) {
                                objDispose = unit;
                            }
                            if (objDispose == coroutineSingletons) {
                                break;
                            }
                        } else {
                            EjsChallengeSolver ejsChallengeSolver = this.ejs;
                            c01061.L$0 = mutexImpl;
                            c01061.L$1 = null;
                            c01061.L$3 = null;
                            c01061.L$4 = null;
                            c01061.label = 5;
                            Object objWithContext = AwaitKt.withContext(NonCancellable.INSTANCE, new EjsChallengeSolver$dispose$2(ejsChallengeSolver, continuation, (byte) 0), c01061);
                            if (objWithContext != coroutineSingletons) {
                                objWithContext = unit;
                            }
                            if (objWithContext != coroutineSingletons) {
                                mutex2 = mutexImpl;
                            }
                        }
                    }
                    return coroutineSingletons;
                } catch (Throwable th4) {
                    th = th4;
                    mutex2 = r1;
                }
            } else {
                if (i2 != 5) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = c01061.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    return unit;
                } catch (Throwable th5) {
                    th = th5;
                }
            }
            mutex2.unlock(null);
            throw th;
        }
        ?? r32 = c01061.L$0;
        ResultKt.throwOnFailure(obj);
        mutexImpl = r32;
        mutex = this.cacheMutex;
        c01061.L$0 = mutexImpl;
        c01061.L$1 = mutex;
        c01061.label = 2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:30|31|60|32|(2:34|(3:36|48|(3:51|52|(2:56|(2:58|59)(1:67))(0)))(1:66))(1:37)) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ff, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0115, code lost:
    
        if (r3 == 2) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0139, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0098 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099 A[Catch: Exception -> 0x0053, CancellationException -> 0x013a, TRY_ENTER, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x013a, blocks: (B:22:0x006d, B:26:0x0090, B:30:0x0099, B:32:0x00b3, B:37:0x00fe, B:16:0x004f), top: B:62:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x012d -> B:52:0x0130). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object downloadPlayerScript(String str, ContinuationImpl continuationImpl) throws Exception {
        C01071 c01071;
        Url urlValidatedPlayerScriptUrl;
        C01071 c010712;
        Ref$ObjectRef ref$ObjectRef;
        int i;
        int i2;
        Ref$ObjectRef ref$ObjectRef2;
        int i3;
        int i4;
        int i5;
        String str2;
        YouTubeCipherService youTubeCipherService = this;
        if (continuationImpl instanceof C01071) {
            c01071 = (C01071) continuationImpl;
            int i6 = c01071.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c01071.label = i6 - Integer.MIN_VALUE;
            } else {
                c01071 = youTubeCipherService.new C01071(continuationImpl);
            }
        }
        Object textWithoutRedirects = c01071.result;
        int i7 = c01071.label;
        int i8 = 1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i7 == 0) {
            ResultKt.throwOnFailure(textWithoutRedirects);
            urlValidatedPlayerScriptUrl = StringsKt__IndentKt.validatedPlayerScriptUrl(str);
            c010712 = c01071;
            ref$ObjectRef = new Ref$ObjectRef();
            i = 0;
            i2 = 3;
            if (i < i2) {
            }
        } else if (i7 == 1) {
            i = c01071.I$2;
            i3 = c01071.I$1;
            i2 = c01071.I$0;
            ref$ObjectRef2 = c01071.L$2;
            urlValidatedPlayerScriptUrl = c01071.L$1;
            try {
                try {
                    ResultKt.throwOnFailure(textWithoutRedirects);
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Exception e2) {
                e = e2;
                i4 = i8;
                ref$ObjectRef2.element = e;
                if (!(e instanceof PlayerScriptHttpException)) {
                    i5 = 2;
                }
                if (i < i2) {
                }
            }
            RestrictedTextResponse restrictedTextResponse = (RestrictedTextResponse) textWithoutRedirects;
            str2 = restrictedTextResponse.body;
            HttpStatusCode httpStatusCode = restrictedTextResponse.status;
            if (str2 == null) {
            }
        } else {
            if (i7 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i9 = c01071.I$1;
            int i10 = c01071.I$0;
            Ref$ObjectRef ref$ObjectRef3 = c01071.L$2;
            Url url = c01071.L$1;
            ResultKt.throwOnFailure(textWithoutRedirects);
            c010712 = c01071;
            i4 = 1;
            i5 = 2;
            ref$ObjectRef = ref$ObjectRef3;
            urlValidatedPlayerScriptUrl = url;
            i2 = i10;
            i = i9 + 1;
            i8 = i4;
            youTubeCipherService = this;
            if (i < i2) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    i4 = i8;
                    ref$ObjectRef2 = ref$ObjectRef;
                    i3 = i;
                    c01071 = c010712;
                    ref$ObjectRef2.element = e;
                    if (!(e instanceof PlayerScriptHttpException)) {
                    }
                    if (i < i2) {
                    }
                }
                HttpClient httpClient = youTubeCipherService.httpClient;
                YouTube$$ExternalSyntheticLambda2 youTube$$ExternalSyntheticLambda2 = new YouTube$$ExternalSyntheticLambda2((byte) 19);
                c010712.L$1 = urlValidatedPlayerScriptUrl;
                c010712.L$2 = ref$ObjectRef;
                c010712.I$0 = i2;
                c010712.I$1 = i;
                c010712.I$2 = i;
                c010712.label = i8;
                textWithoutRedirects = RegexKt.getTextWithoutRedirects(httpClient, urlValidatedPlayerScriptUrl, 8388608, null, youTube$$ExternalSyntheticLambda2, c010712);
                if (textWithoutRedirects != coroutineSingletons) {
                    ref$ObjectRef2 = ref$ObjectRef;
                    i3 = i;
                    c01071 = c010712;
                    RestrictedTextResponse restrictedTextResponse2 = (RestrictedTextResponse) textWithoutRedirects;
                    str2 = restrictedTextResponse2.body;
                    HttpStatusCode httpStatusCode2 = restrictedTextResponse2.status;
                    if (str2 == null) {
                        return str2;
                    }
                    i4 = i8;
                    PlayerScriptHttpException playerScriptHttpException = new PlayerScriptHttpException(httpStatusCode2.getValue(), ArraysKt.toSet(new Integer[]{new Integer(408), new Integer(425), new Integer(429), new Integer(CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION), new Integer(502), new Integer(503), new Integer(504)}).contains(new Integer(httpStatusCode2.getValue())));
                    ref$ObjectRef2.element = playerScriptHttpException;
                    if (!playerScriptHttpException.retryable) {
                        throw playerScriptHttpException;
                    }
                    i5 = 2;
                    if (i == 2) {
                        throw playerScriptHttpException;
                    }
                    c01071.L$1 = urlValidatedPlayerScriptUrl;
                    c01071.L$2 = ref$ObjectRef2;
                    c01071.I$0 = i2;
                    c01071.I$1 = i3;
                    c01071.I$2 = i;
                    c01071.label = i5;
                    if (AwaitKt.delay(250 << i, c01071) != coroutineSingletons) {
                        c010712 = c01071;
                        i9 = i3;
                        ref$ObjectRef = ref$ObjectRef2;
                        i = i9 + 1;
                        i8 = i4;
                        youTubeCipherService = this;
                        if (i < i2) {
                            Throwable th = (Throwable) ref$ObjectRef.element;
                            if (th == null) {
                                throw new IllegalStateException("Player script request failed");
                            }
                            throw th;
                        }
                    }
                }
                return coroutineSingletons;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0 A[Catch: all -> 0x0049, TryCatch #1 {all -> 0x0049, blocks: (B:17:0x0045, B:35:0x009e, B:36:0x00a9, B:38:0x00b0, B:41:0x00c2, B:43:0x00ca, B:44:0x00ce), top: B:59:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getOrCreateSolver(String str, String str2, ContinuationImpl continuationImpl) throws Throwable {
        AnonymousClass4 anonymousClass4;
        String str3;
        Mutex mutex;
        String str4;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        Mutex mutex2;
        CachedSolver cachedSolver;
        Ref$ObjectRef ref$ObjectRef2;
        String str5;
        Iterator it;
        CachedSolver cachedSolver2;
        if (continuationImpl instanceof AnonymousClass4) {
            anonymousClass4 = (AnonymousClass4) continuationImpl;
            int i = anonymousClass4.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass4.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass4 = new AnonymousClass4(continuationImpl);
            }
        }
        Object objCreateSolver = anonymousClass4.result;
        int i2 = anonymousClass4.label;
        LinkedHashMap linkedHashMap = this.cache;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i2 == 0) {
                Ref$ObjectRef ref$ObjectRefM5m = IntIntPair$$ExternalSyntheticOutline0.m5m(objCreateSolver);
                ref$ObjectRefM5m.element = EmptyList.INSTANCE;
                anonymousClass4.L$0 = str;
                anonymousClass4.L$1 = str2;
                anonymousClass4.L$2 = ref$ObjectRefM5m;
                MutexImpl mutexImpl = this.cacheMutex;
                anonymousClass4.L$3 = mutexImpl;
                anonymousClass4.label = 1;
                if (mutexImpl.lock(anonymousClass4) != obj) {
                    str3 = str;
                    mutex = mutexImpl;
                    str4 = str2;
                    ref$ObjectRef = ref$ObjectRefM5m;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = anonymousClass4.L$5;
                    cachedSolver2 = (CachedSolver) anonymousClass4.L$3;
                    ResultKt.throwOnFailure(objCreateSolver);
                    while (it.hasNext()) {
                        QuickJsEngine quickJsEngine = ((CachedSolver) it.next()).engine;
                        anonymousClass4.L$0 = null;
                        anonymousClass4.L$1 = null;
                        anonymousClass4.L$2 = null;
                        anonymousClass4.L$3 = cachedSolver2;
                        anonymousClass4.L$5 = it;
                        anonymousClass4.label = 3;
                        if (quickJsEngine.dispose(anonymousClass4) == obj) {
                            return obj;
                        }
                    }
                    return cachedSolver2;
                }
                mutex2 = (Mutex) anonymousClass4.L$3;
                ref$ObjectRef2 = anonymousClass4.L$2;
                str5 = anonymousClass4.L$0;
                try {
                    ResultKt.throwOnFailure(objCreateSolver);
                    linkedHashMap.put(str5, (CachedSolver) objCreateSolver);
                    ArrayList arrayList = new ArrayList();
                    while (linkedHashMap.size() > 4) {
                        Set setKeySet = linkedHashMap.keySet();
                        setKeySet.getClass();
                        String str6 = (String) CollectionsKt.firstOrNull(setKeySet);
                        if (str6 == null) {
                            break;
                        }
                        CachedSolver cachedSolver3 = (CachedSolver) linkedHashMap.remove(str6);
                        if (cachedSolver3 != null) {
                            arrayList.add(cachedSolver3);
                        }
                    }
                    ref$ObjectRef2.element = arrayList;
                    cachedSolver = (CachedSolver) objCreateSolver;
                    ref$ObjectRef = ref$ObjectRef2;
                    mutex = mutex2;
                    mutex.unlock(null);
                    it = ((Iterable) ref$ObjectRef.element).iterator();
                    cachedSolver2 = cachedSolver;
                    while (it.hasNext()) {
                    }
                    return cachedSolver2;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            mutex = (Mutex) anonymousClass4.L$3;
            ref$ObjectRef = anonymousClass4.L$2;
            str4 = anonymousClass4.L$1;
            str3 = anonymousClass4.L$0;
            ResultKt.throwOnFailure(objCreateSolver);
            cachedSolver = (CachedSolver) linkedHashMap.remove(str3);
            if (cachedSolver != null) {
                linkedHashMap.put(str3, cachedSolver);
            } else {
                cachedSolver = null;
            }
            if (cachedSolver == null) {
                anonymousClass4.L$0 = str3;
                anonymousClass4.L$1 = null;
                anonymousClass4.L$2 = ref$ObjectRef;
                anonymousClass4.L$3 = mutex;
                anonymousClass4.label = 2;
                objCreateSolver = createSolver(str3, str4, anonymousClass4);
                if (objCreateSolver != obj) {
                    mutex2 = mutex;
                    ref$ObjectRef2 = ref$ObjectRef;
                    str5 = str3;
                    linkedHashMap.put(str5, (CachedSolver) objCreateSolver);
                    ArrayList arrayList2 = new ArrayList();
                    while (linkedHashMap.size() > 4) {
                    }
                    ref$ObjectRef2.element = arrayList2;
                    cachedSolver = (CachedSolver) objCreateSolver;
                    ref$ObjectRef = ref$ObjectRef2;
                    mutex = mutex2;
                }
                return obj;
            }
            mutex.unlock(null);
            it = ((Iterable) ref$ObjectRef.element).iterator();
            cachedSolver2 = cachedSolver;
            while (it.hasNext()) {
            }
            return cachedSolver2;
        } catch (Throwable th3) {
            Mutex mutex3 = mutex;
            th = th3;
            mutex2 = mutex3;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x012b A[Catch: all -> 0x00e7, TryCatch #0 {all -> 0x00e7, blocks: (B:43:0x010e, B:44:0x0124, B:46:0x012b, B:49:0x013d, B:51:0x0145, B:52:0x0149, B:28:0x00c0, B:30:0x00c8, B:32:0x00d0, B:34:0x00d8, B:39:0x00ed), top: B:78:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getOrCreateZemerSolver(String str, String str2, RemotePlayerConfigParser.HardcodedPlayerConfig hardcodedPlayerConfig, long j, ContinuationImpl continuationImpl) throws Throwable {
        C01081 c01081;
        Ref$ObjectRef ref$ObjectRefM5m;
        String str3;
        String str4;
        RemotePlayerConfigParser.HardcodedPlayerConfig hardcodedPlayerConfig2;
        long j2;
        Mutex mutex;
        Ref$ObjectRef ref$ObjectRef;
        Object obj;
        String str5;
        Ref$ObjectRef ref$ObjectRef2;
        long j3;
        String str6;
        Ref$ObjectRef ref$ObjectRef3;
        ZemerCipherSolver zemerCipherSolver;
        long j4;
        CachedZemerSolver cachedZemerSolver;
        ZemerCipherSolver zemerCipherSolver2;
        Object objDispose;
        Ref$ObjectRef ref$ObjectRef4;
        ZemerCipherSolver zemerCipherSolver3;
        Iterator it;
        if (continuationImpl instanceof C01081) {
            c01081 = (C01081) continuationImpl;
            int i = c01081.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01081.label = i - Integer.MIN_VALUE;
            } else {
                c01081 = new C01081(continuationImpl);
            }
        }
        Object obj2 = c01081.result;
        int i2 = c01081.label;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        LinkedHashMap linkedHashMap = this.zemerCache;
        try {
            if (i2 == 0) {
                ref$ObjectRefM5m = IntIntPair$$ExternalSyntheticOutline0.m5m(obj2);
                ref$ObjectRefM5m.element = EmptyList.INSTANCE;
                Ref$ObjectRef ref$ObjectRef5 = new Ref$ObjectRef();
                str3 = str;
                c01081.L$0 = str3;
                str4 = str2;
                c01081.L$1 = str4;
                hardcodedPlayerConfig2 = hardcodedPlayerConfig;
                c01081.L$2 = hardcodedPlayerConfig2;
                c01081.L$3 = ref$ObjectRefM5m;
                c01081.L$4 = ref$ObjectRef5;
                MutexImpl mutexImpl = this.cacheMutex;
                c01081.L$5 = mutexImpl;
                j2 = j;
                c01081.J$0 = j2;
                c01081.label = 1;
                if (mutexImpl.lock(c01081) != coroutineSingletons) {
                    mutex = mutexImpl;
                    ref$ObjectRef = ref$ObjectRef5;
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        j4 = c01081.J$0;
                        zemerCipherSolver = (ZemerCipherSolver) c01081.L$5;
                        ref$ObjectRef4 = c01081.L$3;
                        ResultKt.throwOnFailure(obj2);
                        ref$ObjectRef2 = ref$ObjectRef4;
                        zemerCipherSolver3 = zemerCipherSolver;
                        it = ((Iterable) ref$ObjectRef2.element).iterator();
                        while (it.hasNext()) {
                        }
                        return zemerCipherSolver3;
                    }
                    if (i2 != 4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4 = c01081.J$0;
                    it = c01081.L$7;
                    zemerCipherSolver3 = (ZemerCipherSolver) c01081.L$5;
                    ResultKt.throwOnFailure(obj2);
                    while (it.hasNext()) {
                        ZemerCipherSolver zemerCipherSolver4 = ((CachedZemerSolver) it.next()).solver;
                        c01081.L$0 = null;
                        c01081.L$1 = null;
                        c01081.L$2 = null;
                        c01081.L$3 = null;
                        c01081.L$4 = null;
                        c01081.L$5 = zemerCipherSolver3;
                        c01081.L$7 = it;
                        c01081.J$0 = j4;
                        c01081.label = 4;
                        Object objDispose2 = zemerCipherSolver4.engine.dispose(c01081);
                        if (objDispose2 != coroutineSingletons) {
                            objDispose2 = unit;
                        }
                        if (objDispose2 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return zemerCipherSolver3;
                }
                j3 = c01081.J$0;
                mutex = (Mutex) c01081.L$5;
                ref$ObjectRef = c01081.L$4;
                ref$ObjectRef2 = c01081.L$3;
                hardcodedPlayerConfig2 = c01081.L$2;
                str6 = c01081.L$0;
                try {
                    ResultKt.throwOnFailure(obj2);
                    ref$ObjectRef.element = linkedHashMap.remove(str6);
                    linkedHashMap.put(str6, new CachedZemerSolver(hardcodedPlayerConfig2, j3, (ZemerCipherSolver) obj2));
                    ArrayList arrayList = new ArrayList();
                    while (linkedHashMap.size() > 4) {
                        Set setKeySet = linkedHashMap.keySet();
                        setKeySet.getClass();
                        String str7 = (String) CollectionsKt.firstOrNull(setKeySet);
                        if (str7 == null) {
                            break;
                        }
                        CachedZemerSolver cachedZemerSolver2 = (CachedZemerSolver) linkedHashMap.remove(str7);
                        if (cachedZemerSolver2 != null) {
                            arrayList.add(cachedZemerSolver2);
                        }
                    }
                    ref$ObjectRef2.element = arrayList;
                    ZemerCipherSolver zemerCipherSolver5 = (ZemerCipherSolver) obj2;
                    ref$ObjectRef3 = ref$ObjectRef;
                    zemerCipherSolver = zemerCipherSolver5;
                    j4 = j3;
                    mutex.unlock(null);
                    cachedZemerSolver = (CachedZemerSolver) ref$ObjectRef3.element;
                    if (cachedZemerSolver != null && (zemerCipherSolver2 = cachedZemerSolver.solver) != null) {
                        c01081.L$0 = null;
                        c01081.L$1 = null;
                        c01081.L$2 = null;
                        c01081.L$3 = ref$ObjectRef2;
                        c01081.L$4 = null;
                        c01081.L$5 = zemerCipherSolver;
                        c01081.J$0 = j4;
                        c01081.label = 3;
                        objDispose = zemerCipherSolver2.engine.dispose(c01081);
                        if (objDispose != coroutineSingletons) {
                            objDispose = unit;
                        }
                        if (objDispose != coroutineSingletons) {
                            ref$ObjectRef4 = ref$ObjectRef2;
                            ref$ObjectRef2 = ref$ObjectRef4;
                        }
                        return coroutineSingletons;
                    }
                    zemerCipherSolver3 = zemerCipherSolver;
                    it = ((Iterable) ref$ObjectRef2.element).iterator();
                    while (it.hasNext()) {
                    }
                    return zemerCipherSolver3;
                } catch (Throwable th) {
                    th = th;
                    obj = null;
                    mutex.unlock(obj);
                    throw th;
                }
            }
            long j5 = c01081.J$0;
            Mutex mutex2 = (Mutex) c01081.L$5;
            Ref$ObjectRef ref$ObjectRef6 = c01081.L$4;
            Ref$ObjectRef ref$ObjectRef7 = c01081.L$3;
            RemotePlayerConfigParser.HardcodedPlayerConfig hardcodedPlayerConfig3 = c01081.L$2;
            String str8 = c01081.L$1;
            str3 = c01081.L$0;
            ResultKt.throwOnFailure(obj2);
            mutex = mutex2;
            ref$ObjectRef = ref$ObjectRef6;
            ref$ObjectRefM5m = ref$ObjectRef7;
            hardcodedPlayerConfig2 = hardcodedPlayerConfig3;
            str4 = str8;
            j2 = j5;
            CachedZemerSolver cachedZemerSolver3 = (CachedZemerSolver) linkedHashMap.get(str3);
            if (cachedZemerSolver3 == null || !Intrinsics.areEqual(cachedZemerSolver3.config, hardcodedPlayerConfig2)) {
                str5 = str4;
            } else {
                str5 = str4;
                if (cachedZemerSolver3.configEpoch == j2) {
                    linkedHashMap.remove(str3);
                    linkedHashMap.put(str3, cachedZemerSolver3);
                    ref$ObjectRef2 = ref$ObjectRefM5m;
                    ref$ObjectRef3 = ref$ObjectRef;
                    zemerCipherSolver = cachedZemerSolver3.solver;
                    j4 = j2;
                    mutex.unlock(null);
                    cachedZemerSolver = (CachedZemerSolver) ref$ObjectRef3.element;
                    if (cachedZemerSolver != null) {
                        c01081.L$0 = null;
                        c01081.L$1 = null;
                        c01081.L$2 = null;
                        c01081.L$3 = ref$ObjectRef2;
                        c01081.L$4 = null;
                        c01081.L$5 = zemerCipherSolver;
                        c01081.J$0 = j4;
                        c01081.label = 3;
                        objDispose = zemerCipherSolver2.engine.dispose(c01081);
                        if (objDispose != coroutineSingletons) {
                        }
                        if (objDispose != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    zemerCipherSolver3 = zemerCipherSolver;
                    it = ((Iterable) ref$ObjectRef2.element).iterator();
                    while (it.hasNext()) {
                    }
                    return zemerCipherSolver3;
                }
            }
            Path.Companion companion = ZemerCipherSolver.Companion;
            c01081.L$0 = str3;
            c01081.L$1 = null;
            c01081.L$2 = hardcodedPlayerConfig2;
            c01081.L$3 = ref$ObjectRefM5m;
            c01081.L$4 = ref$ObjectRef;
            c01081.L$5 = mutex;
            c01081.J$0 = j2;
            c01081.label = 2;
            Object objCreate = companion.create(str5, hardcodedPlayerConfig2, c01081);
            if (objCreate == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$ObjectRef2 = ref$ObjectRefM5m;
            obj2 = objCreate;
            j3 = j2;
            str6 = str3;
            ref$ObjectRef.element = linkedHashMap.remove(str6);
            linkedHashMap.put(str6, new CachedZemerSolver(hardcodedPlayerConfig2, j3, (ZemerCipherSolver) obj2));
            ArrayList arrayList2 = new ArrayList();
            while (linkedHashMap.size() > 4) {
            }
            ref$ObjectRef2.element = arrayList2;
            ZemerCipherSolver zemerCipherSolver52 = (ZemerCipherSolver) obj2;
            ref$ObjectRef3 = ref$ObjectRef;
            zemerCipherSolver = zemerCipherSolver52;
            j4 = j3;
            mutex.unlock(null);
            cachedZemerSolver = (CachedZemerSolver) ref$ObjectRef3.element;
            if (cachedZemerSolver != null) {
            }
            zemerCipherSolver3 = zemerCipherSolver;
            it = ((Iterable) ref$ObjectRef2.element).iterator();
            while (it.hasNext()) {
            }
            return zemerCipherSolver3;
        } catch (Throwable th2) {
            th = th2;
            obj = null;
            mutex.unlock(obj);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0117, code lost:
    
        if (r14 == r8) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013a, code lost:
    
        if (r14 == r8) goto L110;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01e3 A[Catch: all -> 0x01e7, TRY_LEAVE, TryCatch #6 {all -> 0x01e7, blocks: (B:98:0x01dd, B:100:0x01e3), top: B:128:0x01dd }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0215 A[Catch: all -> 0x0219, TRY_LEAVE, TryCatch #8 {all -> 0x0219, blocks: (B:112:0x020f, B:114:0x0215), top: B:130:0x020f }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0 A[Catch: all -> 0x00d4, TryCatch #3 {all -> 0x00d4, blocks: (B:36:0x00c8, B:38:0x00d0, B:42:0x00d8, B:44:0x00dc, B:46:0x00e4), top: B:124:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dc A[Catch: all -> 0x00d4, TryCatch #3 {all -> 0x00d4, blocks: (B:36:0x00c8, B:38:0x00d0, B:42:0x00d8, B:44:0x00dc, B:46:0x00e4), top: B:124:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0187 A[Catch: all -> 0x01a7, TryCatch #5 {all -> 0x01a7, blocks: (B:73:0x017e, B:74:0x0181, B:76:0x0187, B:79:0x0199, B:80:0x019d, B:82:0x01a3), top: B:126:0x017e }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a3 A[Catch: all -> 0x01a7, TRY_LEAVE, TryCatch #5 {all -> 0x01a7, blocks: (B:73:0x017e, B:74:0x0181, B:76:0x0187, B:79:0x0199, B:80:0x019d, B:82:0x01a3), top: B:126:0x017e }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01dc  */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.metrolist.innertubex.cipher.YouTubeCipherService] */
    /* JADX WARN: Type inference failed for: r13v14, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getOrDownloadPlayerCode(String str, ContinuationImpl continuationImpl) {
        C01091 c01091;
        CompletableDeferred completableDeferred;
        CompletableDeferred completableDeferred2;
        String str2;
        String str3;
        String str4;
        String str5;
        MutexImpl mutexImpl;
        Ref$ObjectRef ref$ObjectRefM5m;
        Ref$ObjectRef ref$ObjectRef;
        Ref$BooleanRef ref$BooleanRef;
        MutexImpl mutexImpl2;
        String str6;
        String str7;
        CompletableDeferred completableDeferred3;
        String str8;
        String str9;
        if (continuationImpl instanceof C01091) {
            c01091 = (C01091) continuationImpl;
            int i = c01091.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01091.label = i - Integer.MIN_VALUE;
            } else {
                c01091 = new C01091(continuationImpl);
            }
        }
        Object objAwaitInternal = c01091.result;
        ?? r1 = c01091.label;
        LinkedHashMap linkedHashMap = this.playerCodeCache;
        MutexImpl mutexImpl3 = this.cacheMutex;
        LinkedHashMap linkedHashMap2 = this.playerCodeDownloads;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
        } catch (CancellationException e) {
            e = e;
            completableDeferred2 = r1;
        } catch (Exception e2) {
            e = e2;
            completableDeferred = r1;
        }
        switch (r1) {
            case 0:
                ref$ObjectRefM5m = IntIntPair$$ExternalSyntheticOutline0.m5m(objAwaitInternal);
                ref$ObjectRef = new Ref$ObjectRef();
                ref$BooleanRef = new Ref$BooleanRef();
                c01091.L$0 = str;
                c01091.L$1 = ref$ObjectRefM5m;
                c01091.L$2 = ref$ObjectRef;
                c01091.L$3 = ref$BooleanRef;
                c01091.L$4 = mutexImpl3;
                c01091.label = 1;
                if (mutexImpl3.lock(c01091) != coroutineSingletons) {
                    mutexImpl2 = mutexImpl3;
                    try {
                        str6 = (String) linkedHashMap.remove(str);
                        if (str6 == null) {
                            linkedHashMap.put(str, str6);
                        } else {
                            str6 = null;
                        }
                        ref$ObjectRefM5m.element = str6;
                        if (str6 == null) {
                            Object obj = linkedHashMap2.get(str);
                            ref$ObjectRef.element = obj;
                            if (obj == null) {
                                CompletableDeferredImpl completableDeferredImplCompletableDeferred$default = AwaitKt.CompletableDeferred$default();
                                ref$ObjectRef.element = completableDeferredImplCompletableDeferred$default;
                                linkedHashMap2.put(str, completableDeferredImplCompletableDeferred$default);
                                ref$BooleanRef.element = true;
                            }
                        }
                        mutexImpl.unlock(null);
                        str7 = (String) ref$ObjectRefM5m.element;
                        if (str7 == null) {
                            return new PlayerCodeResult(str7, "preloaded");
                        }
                        CompletableDeferred completableDeferred4 = (CompletableDeferred) ref$ObjectRef.element;
                        if (completableDeferred4 == null) {
                            c01091.L$0 = null;
                            c01091.L$1 = null;
                            c01091.L$2 = null;
                            c01091.L$3 = null;
                            c01091.L$4 = null;
                            c01091.label = 2;
                            objAwaitInternal = downloadPlayerScript(str, c01091);
                            break;
                        } else if (!ref$BooleanRef.element) {
                            c01091.L$0 = null;
                            c01091.L$1 = null;
                            c01091.L$2 = null;
                            c01091.L$3 = null;
                            c01091.L$4 = null;
                            c01091.label = 3;
                            objAwaitInternal = ((CompletableDeferredImpl) completableDeferred4).awaitInternal(c01091);
                            break;
                        } else {
                            try {
                                c01091.L$0 = str;
                                c01091.L$1 = null;
                                c01091.L$2 = null;
                                c01091.L$3 = null;
                                c01091.L$4 = completableDeferred4;
                                c01091.label = 4;
                                Object objDownloadPlayerScript = downloadPlayerScript(str, c01091);
                                if (objDownloadPlayerScript != coroutineSingletons) {
                                    completableDeferred3 = completableDeferred4;
                                    objAwaitInternal = objDownloadPlayerScript;
                                    str8 = str;
                                    str9 = (String) objAwaitInternal;
                                    c01091.L$0 = str8;
                                    c01091.L$1 = null;
                                    c01091.L$2 = null;
                                    c01091.L$3 = null;
                                    c01091.L$4 = completableDeferred3;
                                    c01091.L$5 = str9;
                                    c01091.L$6 = mutexImpl3;
                                    c01091.label = 5;
                                    if (mutexImpl3.lock(c01091) != coroutineSingletons) {
                                        mutexImpl = mutexImpl3;
                                        try {
                                            linkedHashMap.put(str8, str9);
                                            while (linkedHashMap.size() > 1) {
                                                Set setKeySet = linkedHashMap.keySet();
                                                setKeySet.getClass();
                                                String str10 = (String) CollectionsKt.firstOrNull(setKeySet);
                                                if (str10 == null) {
                                                    if (linkedHashMap2.get(str8) == completableDeferred3) {
                                                        linkedHashMap2.remove(str8);
                                                    }
                                                    mutexImpl.unlock(null);
                                                    ((CompletableDeferredImpl) completableDeferred3).makeCompleting$kotlinx_coroutines_core(str9);
                                                    return new PlayerCodeResult(str9, "downloaded");
                                                }
                                                linkedHashMap.remove(str10);
                                            }
                                            if (linkedHashMap2.get(str8) == completableDeferred3) {
                                            }
                                            mutexImpl.unlock(null);
                                            ((CompletableDeferredImpl) completableDeferred3).makeCompleting$kotlinx_coroutines_core(str9);
                                            return new PlayerCodeResult(str9, "downloaded");
                                        } finally {
                                        }
                                    }
                                }
                            } catch (CancellationException e3) {
                                e = e3;
                                str4 = str;
                                completableDeferred2 = completableDeferred4;
                                c01091.L$0 = str4;
                                c01091.L$1 = null;
                                c01091.L$2 = null;
                                c01091.L$3 = null;
                                c01091.L$4 = completableDeferred2;
                                c01091.L$5 = e;
                                c01091.L$6 = mutexImpl3;
                                c01091.label = 6;
                                if (mutexImpl3.lock(c01091) != coroutineSingletons) {
                                }
                                return coroutineSingletons;
                            } catch (Exception e4) {
                                e = e4;
                                str2 = str;
                                completableDeferred = completableDeferred4;
                                c01091.L$0 = str2;
                                c01091.L$1 = null;
                                c01091.L$2 = null;
                                c01091.L$3 = null;
                                c01091.L$4 = completableDeferred;
                                c01091.L$5 = e;
                                c01091.L$6 = mutexImpl3;
                                c01091.label = 7;
                                if (mutexImpl3.lock(c01091) != coroutineSingletons) {
                                }
                                return coroutineSingletons;
                            }
                        }
                    } finally {
                    }
                }
                return coroutineSingletons;
            case 1:
                ?? r13 = (Mutex) c01091.L$4;
                ref$BooleanRef = c01091.L$3;
                ref$ObjectRef = c01091.L$2;
                ref$ObjectRefM5m = c01091.L$1;
                String str11 = c01091.L$0;
                ResultKt.throwOnFailure(objAwaitInternal);
                mutexImpl2 = r13;
                str = str11;
                str6 = (String) linkedHashMap.remove(str);
                if (str6 == null) {
                }
                ref$ObjectRefM5m.element = str6;
                if (str6 == null) {
                }
                mutexImpl.unlock(null);
                str7 = (String) ref$ObjectRefM5m.element;
                if (str7 == null) {
                }
                break;
            case 2:
                ResultKt.throwOnFailure(objAwaitInternal);
                return new PlayerCodeResult((String) objAwaitInternal, "downloaded");
            case 3:
                ResultKt.throwOnFailure(objAwaitInternal);
                return new PlayerCodeResult((String) objAwaitInternal, "in-flight");
            case 4:
                CompletableDeferred completableDeferred5 = (CompletableDeferred) c01091.L$4;
                str = c01091.L$0;
                try {
                    ResultKt.throwOnFailure(objAwaitInternal);
                    completableDeferred3 = completableDeferred5;
                    str8 = str;
                    str9 = (String) objAwaitInternal;
                    c01091.L$0 = str8;
                    c01091.L$1 = null;
                    c01091.L$2 = null;
                    c01091.L$3 = null;
                    c01091.L$4 = completableDeferred3;
                    c01091.L$5 = str9;
                    c01091.L$6 = mutexImpl3;
                    c01091.label = 5;
                    if (mutexImpl3.lock(c01091) != coroutineSingletons) {
                    }
                } catch (CancellationException e5) {
                    str4 = str;
                    completableDeferred2 = completableDeferred5;
                    e = e5;
                    c01091.L$0 = str4;
                    c01091.L$1 = null;
                    c01091.L$2 = null;
                    c01091.L$3 = null;
                    c01091.L$4 = completableDeferred2;
                    c01091.L$5 = e;
                    c01091.L$6 = mutexImpl3;
                    c01091.label = 6;
                    if (mutexImpl3.lock(c01091) != coroutineSingletons) {
                        str5 = str4;
                        try {
                            if (linkedHashMap2.get(str5) == completableDeferred2) {
                            }
                            mutexImpl.unlock(null);
                            ((CompletableDeferredImpl) completableDeferred2).completeExceptionally(e);
                            throw e;
                        } finally {
                        }
                    }
                    return coroutineSingletons;
                } catch (Exception e6) {
                    str2 = str;
                    completableDeferred = completableDeferred5;
                    e = e6;
                    c01091.L$0 = str2;
                    c01091.L$1 = null;
                    c01091.L$2 = null;
                    c01091.L$3 = null;
                    c01091.L$4 = completableDeferred;
                    c01091.L$5 = e;
                    c01091.L$6 = mutexImpl3;
                    c01091.label = 7;
                    if (mutexImpl3.lock(c01091) != coroutineSingletons) {
                        str3 = str2;
                        try {
                            if (linkedHashMap2.get(str3) == completableDeferred) {
                            }
                            mutexImpl.unlock(null);
                            ((CompletableDeferredImpl) completableDeferred).completeExceptionally(e);
                            throw e;
                        } finally {
                        }
                    }
                    return coroutineSingletons;
                }
                return coroutineSingletons;
            case 5:
                mutexImpl = c01091.L$6;
                str9 = (String) c01091.L$5;
                completableDeferred3 = (CompletableDeferred) c01091.L$4;
                str8 = c01091.L$0;
                ResultKt.throwOnFailure(objAwaitInternal);
                linkedHashMap.put(str8, str9);
                while (linkedHashMap.size() > 1) {
                }
                if (linkedHashMap2.get(str8) == completableDeferred3) {
                }
                mutexImpl.unlock(null);
                ((CompletableDeferredImpl) completableDeferred3).makeCompleting$kotlinx_coroutines_core(str9);
                return new PlayerCodeResult(str9, "downloaded");
            case 6:
                mutexImpl3 = c01091.L$6;
                e = (CancellationException) c01091.L$5;
                completableDeferred2 = (CompletableDeferred) c01091.L$4;
                str5 = c01091.L$0;
                ResultKt.throwOnFailure(objAwaitInternal);
                if (linkedHashMap2.get(str5) == completableDeferred2) {
                    linkedHashMap2.remove(str5);
                }
                mutexImpl.unlock(null);
                ((CompletableDeferredImpl) completableDeferred2).completeExceptionally(e);
                throw e;
            case 7:
                mutexImpl3 = c01091.L$6;
                e = (Exception) c01091.L$5;
                completableDeferred = (CompletableDeferred) c01091.L$4;
                str3 = c01091.L$0;
                ResultKt.throwOnFailure(objAwaitInternal);
                if (linkedHashMap2.get(str3) == completableDeferred) {
                    linkedHashMap2.remove(str3);
                }
                mutexImpl.unlock(null);
                ((CompletableDeferredImpl) completableDeferred).completeExceptionally(e);
                throw e;
            default:
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:(1:(1:(8:15|16|93|58|59|87|88|89)(2:24|25))(7:26|102|27|28|106|44|(1:46)(9:49|104|50|51|52|53|98|54|(1:108)(6:57|58|59|87|88|89))))(1:35))(4:36|(0)|38|56)|100|39|96|40|(4:43|106|44|(0)(0))|38|56) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c7, code lost:
    
        if (r0 == r9) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0153, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0154, code lost:
    
        r6 = r4;
        r4 = r5;
        r7 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0177, code lost:
    
        r0 = "Exception";
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ba A[Catch: all -> 0x0048, Exception -> 0x004c, CancellationException -> 0x004f, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0048, blocks: (B:16:0x0043, B:46:0x00ba), top: B:94:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ca A[Catch: all -> 0x0145, Exception -> 0x0148, CancellationException -> 0x014e, TRY_ENTER, TRY_LEAVE, TryCatch #11 {CancellationException -> 0x014e, Exception -> 0x0148, all -> 0x0145, blocks: (B:44:0x00b6, B:49:0x00ca, B:51:0x00e0), top: B:106:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.metrolist.innertubex.cipher.YouTubeCipherService, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [long] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [long] */
    /* JADX WARN: Type inference failed for: r4v9, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object preloadCanonicalPlayerCode(String str, ContinuationImpl continuationImpl) {
        C01101 c01101;
        Object obj;
        String simpleName;
        Object obj2;
        Mutex mutex;
        Mutex mutex2;
        String str2;
        String str3;
        long j;
        long j2;
        Object obj3;
        long j3;
        String str4;
        List listListOf;
        if (continuationImpl instanceof C01101) {
            c01101 = (C01101) continuationImpl;
            int i = c01101.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01101.label = i - Integer.MIN_VALUE;
            } else {
                c01101 = new C01101(continuationImpl);
            }
        }
        C01101 c011012 = c01101;
        Object obj4 = c011012.result;
        ?? r4 = c011012.label;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0 = this.logger;
        ?? r6 = 3;
        ?? r62 = 3;
        r6 = 3;
        ?? r7 = 2;
        Continuation continuation = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
                try {
                    try {
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (CancellationException e) {
                e = e;
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            e = e3;
        }
        try {
            if (r4 == 0) {
                ResultKt.throwOnFailure(obj4);
                str2 = str;
                c011012.L$0 = str2;
                MutexImpl mutexImpl = this.operationMutex;
                c011012.L$1 = mutexImpl;
                c011012.label = 1;
                Object objLock = mutexImpl.lock(c011012);
                r4 = mutexImpl;
                if (objLock != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (r4 == 1) {
                Mutex mutex3 = c011012.L$1;
                String str5 = c011012.L$0;
                ResultKt.throwOnFailure(obj4);
                str2 = str5;
                r4 = mutex3;
            } else {
                if (r4 != 2) {
                    if (r4 != 3 && r4 != 4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    long j4 = c011012.J$0;
                    Mutex mutex4 = c011012.L$1;
                    String str6 = c011012.L$0;
                    ResultKt.throwOnFailure(obj4);
                    r4 = j4;
                    r6 = mutex4;
                    r7 = str6;
                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "YouTubeCipherService", "player JS preload done elapsed=" + (InstantJvmKt.systemClock.now().toEpochMilliseconds() - r4) + "ms player=" + logId(r7), null, 12);
                    obj2 = null;
                    mutex2 = r6;
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock(obj2);
                    return unit;
                }
                long j5 = c011012.J$0;
                Mutex mutex5 = c011012.L$1;
                String str7 = c011012.L$0;
                try {
                    ResultKt.throwOnFailure(obj4);
                    r62 = mutex5;
                    j = j5;
                    str3 = str7;
                } catch (Exception e4) {
                    e = e4;
                    r6 = mutex5;
                    r4 = j5;
                    r7 = str7;
                    long epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds() - r4;
                    String strLogId = logId(r7);
                    simpleName = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
                    if (simpleName == null) {
                    }
                    obj2 = null;
                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "YouTubeCipherService", "player JS preload failed elapsed=" + epochMilliseconds + "ms player=" + strLogId + " type=" + simpleName, null, 12);
                    mutex2 = r6;
                    Unit unit2 = Unit.INSTANCE;
                    mutex2.unlock(obj2);
                    return unit2;
                } catch (Throwable th3) {
                    th = th3;
                    r6 = mutex5;
                    obj = null;
                    mutex = r6;
                    mutex.unlock(obj);
                    throw th;
                }
                try {
                } catch (CancellationException e5) {
                    throw e5;
                } catch (Exception e6) {
                    e = e6;
                    j2 = j;
                    obj3 = r62;
                    r7 = str3;
                } catch (Throwable th4) {
                    th = th4;
                    obj = null;
                    mutex = r62;
                    mutex.unlock(obj);
                    throw th;
                }
                if (((RemotePlayerConfigParser.HardcodedPlayerConfig) obj4) != null) {
                    EjsChallengeSolver ejsChallengeSolver = this.ejs;
                    InnerTube$executeMutation$2$1 innerTube$executeMutation$2$1 = new InnerTube$executeMutation$2$1(this, str3, continuation, (byte) 6);
                    try {
                        listListOf = CollectionsKt__IterablesKt.listOf(new Pair("sig", CollectionsKt__IterablesKt.listOf("prewarm")));
                        c011012.L$0 = str3;
                        c011012.L$1 = r62;
                        c011012.J$0 = j;
                        c011012.label = 4;
                        JsonImpl jsonImpl = EjsChallengeSolver.payloadJson;
                        j3 = j;
                        r4 = r62;
                        str4 = str3;
                        try {
                        } catch (Exception e7) {
                            e = e7;
                            r7 = str4;
                            obj3 = r4;
                            j2 = j3;
                            r6 = obj3;
                            r4 = j2;
                            long epochMilliseconds2 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - r4;
                            String strLogId2 = logId(r7);
                            simpleName = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
                            if (simpleName == null) {
                            }
                            obj2 = null;
                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "YouTubeCipherService", "player JS preload failed elapsed=" + epochMilliseconds2 + "ms player=" + strLogId2 + " type=" + simpleName, null, 12);
                            mutex2 = r6;
                            Unit unit22 = Unit.INSTANCE;
                            mutex2.unlock(obj2);
                            return unit22;
                        }
                    } catch (CancellationException e8) {
                        e = e8;
                        r4 = r62;
                        throw e;
                    } catch (Exception e9) {
                        e = e9;
                        j3 = j;
                        r4 = r62;
                        str4 = str3;
                    } catch (Throwable th5) {
                        th = th5;
                        r4 = r62;
                        r62 = r4;
                        obj = null;
                        mutex = r62;
                        mutex.unlock(obj);
                        throw th;
                    }
                    if (ejsChallengeSolver.solve(str4, innerTube$executeMutation$2$1, listListOf, true, c011012) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    r7 = str4;
                    r6 = r4;
                    r4 = j3;
                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "YouTubeCipherService", "player JS preload done elapsed=" + (InstantJvmKt.systemClock.now().toEpochMilliseconds() - r4) + "ms player=" + logId(r7), null, 12);
                    obj2 = null;
                    mutex2 = r6;
                    Unit unit222 = Unit.INSTANCE;
                    mutex2.unlock(obj2);
                    return unit222;
                }
                c011012.L$0 = str3;
                c011012.L$1 = r62;
                c011012.J$0 = j;
                c011012.label = 3;
                Object orDownloadPlayerCode = getOrDownloadPlayerCode(str3, c011012);
                r4 = j;
                r6 = r62;
                r7 = str3;
            }
            long epochMilliseconds3 = InstantJvmKt.systemClock.now().toEpochMilliseconds();
            RemotePlayerConfigStore remotePlayerConfigStore = this.remotePlayerConfigStore;
            c011012.L$0 = str2;
            c011012.L$1 = r4;
            c011012.J$0 = epochMilliseconds3;
            c011012.label = 2;
            Object config$com_github_MetrolistGroup_innertubex = remotePlayerConfigStore.getConfig$com_github_MetrolistGroup_innertubex(str2, c011012);
            if (config$com_github_MetrolistGroup_innertubex != coroutineSingletons) {
                str3 = str2;
                obj4 = config$com_github_MetrolistGroup_innertubex;
                r62 = r4;
                j = epochMilliseconds3;
                if (((RemotePlayerConfigParser.HardcodedPlayerConfig) obj4) != null) {
                }
            }
            return coroutineSingletons;
        } catch (Throwable th6) {
            th = th6;
            r62 = r4;
            obj = null;
            mutex = r62;
            mutex.unlock(obj);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object prewarmEjs(ContinuationImpl continuationImpl) throws Throwable {
        C01111 c01111;
        MutexImpl mutexImpl;
        Throwable th;
        Mutex mutex;
        if (continuationImpl instanceof C01111) {
            c01111 = (C01111) continuationImpl;
            int i = c01111.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01111.label = i - Integer.MIN_VALUE;
            } else {
                c01111 = new C01111(continuationImpl);
            }
        }
        Object obj = c01111.result;
        int i2 = c01111.label;
        Unit unit = Unit.INSTANCE;
        Continuation continuation = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                mutexImpl = this.operationMutex;
                c01111.L$0 = mutexImpl;
                c01111.label = 1;
                if (mutexImpl.lock(c01111) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex = c01111.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    mutex.unlock(null);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    mutex.unlock(null);
                    throw th;
                }
            }
            ?? r1 = c01111.L$0;
            ResultKt.throwOnFailure(obj);
            mutexImpl = r1;
            EjsChallengeSolver ejsChallengeSolver = this.ejs;
            c01111.L$0 = mutexImpl;
            c01111.label = 2;
            Object objWithActivity = ejsChallengeSolver.withActivity(new SyncUtils$executeLikeSong$2$1(ejsChallengeSolver, continuation, (byte) 3), c01111);
            if (objWithActivity != coroutineSingletons) {
                objWithActivity = unit;
            }
            if (objWithActivity != coroutineSingletons) {
                mutex = mutexImpl;
                mutex.unlock(null);
                return unit;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            MutexImpl mutexImpl2 = mutexImpl;
            th = th3;
            mutex = mutexImpl2;
            mutex.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processFormatWithSolver(CachedSolver cachedSolver, PlayerResponse.StreamingData.Format format, ContinuationImpl continuationImpl) {
        C01121 c01121;
        CachedSolver cachedSolver2;
        LinkedHashMap cipherParams;
        String str;
        Object objInvoke;
        String str2;
        String str3;
        String str4;
        Map map;
        String str5;
        PlayerResponse.StreamingData.Format format2;
        CachedSolver cachedSolver3;
        String str6;
        PlayerResponse.StreamingData.Format format3;
        String str7;
        PlayerResponse.StreamingData.Format format4 = format;
        if (continuationImpl instanceof C01121) {
            c01121 = (C01121) continuationImpl;
            int i = c01121.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01121.label = i - Integer.MIN_VALUE;
            } else {
                c01121 = new C01121(continuationImpl);
            }
        }
        Object objProcessNParameterWithSolver = c01121.result;
        int i2 = c01121.label;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objProcessNParameterWithSolver);
            String str8 = format4.signatureCipher;
            if (str8 != null && !StringsKt.isBlank(str8)) {
                cipherParams = parseCipherParams(str8);
                String str9 = (String) cipherParams.get("url");
                if (str9 == null || (str = (String) cipherParams.get("s")) == null) {
                    return format4;
                }
                YouTubeCipherService$createSolver$nSolver$1 youTubeCipherService$createSolver$nSolver$1 = cachedSolver.sigSolver;
                c01121.L$0 = cachedSolver;
                c01121.L$1 = format4;
                c01121.L$3 = cipherParams;
                c01121.L$4 = str9;
                c01121.L$5 = null;
                c01121.label = 1;
                objInvoke = youTubeCipherService$createSolver$nSolver$1.invoke(str, c01121);
                if (objInvoke != obj) {
                    cachedSolver2 = cachedSolver;
                    str2 = str9;
                }
                return obj;
            }
            cachedSolver2 = cachedSolver;
            str3 = format4.cipher;
            if (str3 != null || StringsKt.isBlank(str3)) {
                str6 = format4.url;
                if (str6 != null) {
                }
                return format4;
            }
            LinkedHashMap cipherParams2 = parseCipherParams(str3);
            String str10 = (String) cipherParams2.get("url");
            if (str10 == null || (str4 = (String) cipherParams2.get("s")) == null) {
                return format4;
            }
            YouTubeCipherService$createSolver$nSolver$1 youTubeCipherService$createSolver$nSolver$12 = cachedSolver2.sigSolver;
            c01121.L$0 = cachedSolver2;
            c01121.L$1 = format4;
            c01121.L$3 = null;
            c01121.L$4 = cipherParams2;
            c01121.L$5 = str10;
            c01121.label = 2;
            Object objInvoke2 = youTubeCipherService$createSolver$nSolver$12.invoke(str4, c01121);
            if (objInvoke2 != obj) {
                PlayerResponse.StreamingData.Format format5 = format4;
                map = cipherParams2;
                str5 = str10;
                objProcessNParameterWithSolver = objInvoke2;
                format2 = format5;
                cachedSolver3 = cachedSolver2;
                str7 = (String) objProcessNParameterWithSolver;
                if (str7 == null) {
                }
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                format3 = c01121.L$1;
                ResultKt.throwOnFailure(objProcessNParameterWithSolver);
                String str11 = (String) objProcessNParameterWithSolver;
                return str11 == null ? PlayerResponse.StreamingData.Format.copy$default(format3, str11, 524285) : format3;
            }
            str5 = c01121.L$5;
            map = (Map) c01121.L$4;
            format2 = c01121.L$1;
            cachedSolver3 = c01121.L$0;
            ResultKt.throwOnFailure(objProcessNParameterWithSolver);
            str7 = (String) objProcessNParameterWithSolver;
            if (str7 == null) {
                String str12 = (String) map.get("sp");
                String strAppendQueryParameter$com_github_MetrolistGroup_innertubex = appendQueryParameter$com_github_MetrolistGroup_innertubex(str5, str12 != null ? str12 : "signature", str7);
                return strAppendQueryParameter$com_github_MetrolistGroup_innertubex == null ? format2 : PlayerResponse.StreamingData.Format.copy$default(format2, strAppendQueryParameter$com_github_MetrolistGroup_innertubex, 262141);
            }
            format4 = format2;
            cachedSolver2 = cachedSolver3;
            str6 = format4.url;
            if (str6 != null || StringsKt.isBlank(str6) || extractNParameter(str6) == null) {
                return format4;
            }
            c01121.L$0 = null;
            c01121.L$1 = format4;
            c01121.L$3 = null;
            c01121.L$4 = null;
            c01121.L$5 = null;
            c01121.label = 3;
            objProcessNParameterWithSolver = processNParameterWithSolver(cachedSolver2, str6, c01121);
            if (objProcessNParameterWithSolver != obj) {
                format3 = format4;
                String str112 = (String) objProcessNParameterWithSolver;
                if (str112 == null) {
                }
            }
            return obj;
        }
        str2 = (String) c01121.L$4;
        LinkedHashMap linkedHashMap = c01121.L$3;
        PlayerResponse.StreamingData.Format format6 = c01121.L$1;
        cachedSolver2 = c01121.L$0;
        ResultKt.throwOnFailure(objProcessNParameterWithSolver);
        objInvoke = objProcessNParameterWithSolver;
        cipherParams = linkedHashMap;
        format4 = format6;
        String str13 = (String) objInvoke;
        if (str13 != null) {
            String str14 = (String) cipherParams.get("sp");
            String strAppendQueryParameter$com_github_MetrolistGroup_innertubex2 = appendQueryParameter$com_github_MetrolistGroup_innertubex(str2, str14 != null ? str14 : "signature", str13);
            return strAppendQueryParameter$com_github_MetrolistGroup_innertubex2 == null ? format4 : PlayerResponse.StreamingData.Format.copy$default(format4, strAppendQueryParameter$com_github_MetrolistGroup_innertubex2, 393213);
        }
        str3 = format4.cipher;
        if (str3 != null) {
        }
        str6 = format4.url;
        if (str6 != null) {
        }
        return format4;
    }

    public final Object processFormats(String str, List list, InnerTubeExtractor.C01201 c01201) {
        int i;
        String str2;
        String strCanonicalPlayerUrl = RemotePlayerConfigParserKt.canonicalPlayerUrl(str);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (true) {
            String strExtractNParameter = null;
            if (!it.hasNext()) {
                break;
            }
            String str3 = ((PlayerResponse.StreamingData.Format) it.next()).url;
            if (str3 != null) {
                strExtractNParameter = extractNParameter(str3);
            }
            arrayList.add(strExtractNParameter);
        }
        int i2 = 0;
        if (list.isEmpty()) {
            i = 0;
        } else {
            Iterator it2 = list.iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                PlayerResponse.StreamingData.Format format = (PlayerResponse.StreamingData.Format) it2.next();
                String str4 = format.signatureCipher;
                if ((str4 != null && !StringsKt.isBlank(str4)) || ((str2 = format.cipher) != null && !StringsKt.isBlank(str2))) {
                    i3++;
                    if (i3 < 0) {
                        CollectionsKt__IterablesKt.throwCountOverflow();
                        throw null;
                    }
                }
            }
            i = i3;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                if (((String) obj) != null && (i2 = i2 + 1) < 0) {
                    CollectionsKt__IterablesKt.throwCountOverflow();
                    throw null;
                }
            }
        }
        int i5 = i2;
        return (i == 0 && i5 == 0) ? list : AwaitKt.withContext(Dispatchers.Default, new YouTubeCipherService$processCanonicalFormats$2(this, list, i, i5, strCanonicalPlayerUrl, arrayList, null), c01201);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processNParameterWithSolver(CachedSolver cachedSolver, String str, ContinuationImpl continuationImpl) {
        C01131 c01131;
        MatcherMatchResult matcherMatchResult;
        if (continuationImpl instanceof C01131) {
            c01131 = (C01131) continuationImpl;
            int i = c01131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01131.label = i - Integer.MIN_VALUE;
            } else {
                c01131 = new C01131(continuationImpl);
            }
        }
        Object obj = c01131.result;
        int i2 = c01131.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MatcherMatchResult matcherMatchResultFindNParameter = findNParameter(str);
            if (matcherMatchResultFindNParameter != null) {
                String str2 = (String) ((ReversedListReadOnly) matcherMatchResultFindNParameter.getGroupValues()).get(1);
                YouTubeCipherService$createSolver$nSolver$1 youTubeCipherService$createSolver$nSolver$1 = cachedSolver.nSolver;
                c01131.L$1 = str;
                c01131.L$2 = matcherMatchResultFindNParameter;
                c01131.label = 1;
                Object objInvoke = youTubeCipherService$createSolver$nSolver$1.invoke(str2, c01131);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                matcherMatchResult = matcherMatchResultFindNParameter;
                obj = objInvoke;
            }
            return null;
        }
        if (i2 != 1) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        matcherMatchResult = c01131.L$2;
        str = c01131.L$1;
        ResultKt.throwOnFailure(obj);
        String str3 = (String) obj;
        if (str3 != null) {
            return replaceQueryParameter$com_github_MetrolistGroup_innertubex(str, matcherMatchResult, str3);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refreshAfterStreamRejection(ContinuationImpl continuationImpl) throws Throwable {
        C01141 c01141;
        if (continuationImpl instanceof C01141) {
            c01141 = (C01141) continuationImpl;
            int i = c01141.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01141.label = i - Integer.MIN_VALUE;
            } else {
                c01141 = new C01141(continuationImpl);
            }
        }
        Object objRefreshAfterStreamRejection$com_github_MetrolistGroup_innertubex = c01141.result;
        int i2 = c01141.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRefreshAfterStreamRejection$com_github_MetrolistGroup_innertubex);
            c01141.label = 1;
            objRefreshAfterStreamRejection$com_github_MetrolistGroup_innertubex = this.remotePlayerConfigStore.refreshAfterStreamRejection$com_github_MetrolistGroup_innertubex(c01141);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objRefreshAfterStreamRejection$com_github_MetrolistGroup_innertubex == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(objRefreshAfterStreamRejection$com_github_MetrolistGroup_innertubex);
        }
        return Boolean.valueOf(((Boolean) objRefreshAfterStreamRejection$com_github_MetrolistGroup_innertubex).booleanValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object solveWithGitHubConfig(String str, List list, ArrayList arrayList, ContinuationImpl continuationImpl) {
        C01151 c01151;
        if (continuationImpl instanceof C01151) {
            c01151 = (C01151) continuationImpl;
            int i = c01151.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01151.label = i - Integer.MIN_VALUE;
            } else {
                c01151 = new C01151(continuationImpl);
            }
        }
        Object objSolve = c01151.result;
        int i2 = c01151.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSolve);
            GitHubPlayerConfigClient gitHubPlayerConfigClient = this.githubPreprocessedPlayer;
            if (gitHubPlayerConfigClient == null) {
                EmptyMap emptyMap = EmptyMap.INSTANCE;
                return new RemoteSolveResult(emptyMap, emptyMap);
            }
            c01151.label = 1;
            objSolve = gitHubPlayerConfigClient.solve(str, list, arrayList, c01151);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objSolve == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(objSolve);
        }
        GitHubPlayerConfigClient.SolveResult solveResult = (GitHubPlayerConfigClient.SolveResult) objSolve;
        return new RemoteSolveResult(solveResult.sigByChallenge, solveResult.nByChallenge);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0109, code lost:
    
        if (r2 != r9) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x020d, code lost:
    
        if (r2 == r9) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0192 A[Catch: Exception -> 0x0045, CancellationException -> 0x0260, TryCatch #0 {CancellationException -> 0x0260, blocks: (B:14:0x0040, B:86:0x0210, B:88:0x0214, B:81:0x01e0, B:83:0x01e6, B:92:0x0221, B:91:0x021d, B:19:0x0056, B:74:0x01b9, B:76:0x01bd, B:69:0x018c, B:71:0x0192, B:80:0x01ca, B:79:0x01c6, B:22:0x0061, B:68:0x017b, B:25:0x0072, B:64:0x015a, B:60:0x013e), top: B:103:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01bd A[Catch: Exception -> 0x0045, CancellationException -> 0x0260, TryCatch #0 {CancellationException -> 0x0260, blocks: (B:14:0x0040, B:86:0x0210, B:88:0x0214, B:81:0x01e0, B:83:0x01e6, B:92:0x0221, B:91:0x021d, B:19:0x0056, B:74:0x01b9, B:76:0x01bd, B:69:0x018c, B:71:0x0192, B:80:0x01ca, B:79:0x01c6, B:22:0x0061, B:68:0x017b, B:25:0x0072, B:64:0x015a, B:60:0x013e), top: B:103:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6 A[Catch: Exception -> 0x0045, CancellationException -> 0x0260, TryCatch #0 {CancellationException -> 0x0260, blocks: (B:14:0x0040, B:86:0x0210, B:88:0x0214, B:81:0x01e0, B:83:0x01e6, B:92:0x0221, B:91:0x021d, B:19:0x0056, B:74:0x01b9, B:76:0x01bd, B:69:0x018c, B:71:0x0192, B:80:0x01ca, B:79:0x01c6, B:22:0x0061, B:68:0x017b, B:25:0x0072, B:64:0x015a, B:60:0x013e), top: B:103:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ca A[Catch: Exception -> 0x0045, CancellationException -> 0x0260, TryCatch #0 {CancellationException -> 0x0260, blocks: (B:14:0x0040, B:86:0x0210, B:88:0x0214, B:81:0x01e0, B:83:0x01e6, B:92:0x0221, B:91:0x021d, B:19:0x0056, B:74:0x01b9, B:76:0x01bd, B:69:0x018c, B:71:0x0192, B:80:0x01ca, B:79:0x01c6, B:22:0x0061, B:68:0x017b, B:25:0x0072, B:64:0x015a, B:60:0x013e), top: B:103:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e6 A[Catch: Exception -> 0x0045, CancellationException -> 0x0260, TryCatch #0 {CancellationException -> 0x0260, blocks: (B:14:0x0040, B:86:0x0210, B:88:0x0214, B:81:0x01e0, B:83:0x01e6, B:92:0x0221, B:91:0x021d, B:19:0x0056, B:74:0x01b9, B:76:0x01bd, B:69:0x018c, B:71:0x0192, B:80:0x01ca, B:79:0x01c6, B:22:0x0061, B:68:0x017b, B:25:0x0072, B:64:0x015a, B:60:0x013e), top: B:103:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0221 A[Catch: Exception -> 0x0045, CancellationException -> 0x0260, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0260, blocks: (B:14:0x0040, B:86:0x0210, B:88:0x0214, B:81:0x01e0, B:83:0x01e6, B:92:0x0221, B:91:0x021d, B:19:0x0056, B:74:0x01b9, B:76:0x01bd, B:69:0x018c, B:71:0x0192, B:80:0x01ca, B:79:0x01c6, B:22:0x0061, B:68:0x017b, B:25:0x0072, B:64:0x015a, B:60:0x013e), top: B:103:0x0029 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01b6 -> B:74:0x01b9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x020d -> B:86:0x0210). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object solveWithZemerConfig(String str, List list, List list2, ContinuationImpl continuationImpl) throws Throwable {
        C01161 c01161;
        String str2;
        RemotePlayerConfigStore remotePlayerConfigStore;
        List list3;
        List list4;
        Object config$com_github_MetrolistGroup_innertubex;
        RemotePlayerConfigParser.HardcodedPlayerConfig hardcodedPlayerConfig;
        String str3;
        List list5;
        List list6;
        RemotePlayerConfigParser.HardcodedPlayerConfig hardcodedPlayerConfig2;
        List list7;
        String str4;
        RemotePlayerConfigStore remotePlayerConfigStore2;
        Object orDownloadPlayerCode;
        String str5;
        List list8;
        RemotePlayerConfigParser.HardcodedPlayerConfig hardcodedPlayerConfig3;
        RemotePlayerConfigStore remotePlayerConfigStore3;
        String str6;
        List list9;
        Collection arrayList;
        Iterator it;
        List list10;
        ZemerCipherSolver zemerCipherSolver;
        Map map;
        Iterator it2;
        ZemerCipherSolver zemerCipherSolver2;
        Collection collection;
        String str7;
        Pair pair;
        String str8;
        String str9 = str;
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        if (continuationImpl instanceof C01161) {
            c01161 = (C01161) continuationImpl;
            int i = c01161.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01161.label = i - Integer.MIN_VALUE;
            } else {
                c01161 = new C01161(continuationImpl);
            }
        }
        C01161 c011612 = c01161;
        Object config$com_github_MetrolistGroup_innertubex2 = c011612.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
                switch (c011612.label) {
                    case 0:
                        ResultKt.throwOnFailure(config$com_github_MetrolistGroup_innertubex2);
                        if (list.isEmpty() && list2.isEmpty()) {
                            return new RemoteSolveResult(emptyMap, emptyMap);
                        }
                        remotePlayerConfigStore = this.remotePlayerConfigStore;
                        c011612.L$0 = str9;
                        list3 = list;
                        c011612.L$1 = list3;
                        list4 = list2;
                        c011612.L$2 = list4;
                        c011612.L$3 = remotePlayerConfigStore;
                        c011612.label = 1;
                        config$com_github_MetrolistGroup_innertubex = remotePlayerConfigStore.getConfig$com_github_MetrolistGroup_innertubex(str9, c011612);
                        if (config$com_github_MetrolistGroup_innertubex != obj) {
                            hardcodedPlayerConfig = (RemotePlayerConfigParser.HardcodedPlayerConfig) config$com_github_MetrolistGroup_innertubex;
                            if (hardcodedPlayerConfig != null) {
                                String strExtractPlayerHash = RemotePlayerConfigParser.extractPlayerHash(str9);
                                c011612.L$0 = str9;
                                c011612.L$1 = list3;
                                c011612.L$2 = list4;
                                c011612.L$3 = remotePlayerConfigStore;
                                c011612.label = 2;
                                if (remotePlayerConfigStore.forceRefresh$com_github_MetrolistGroup_innertubex(strExtractPlayerHash, c011612) != obj) {
                                    List list11 = list4;
                                    list6 = list3;
                                    list7 = list11;
                                    str4 = str9;
                                    remotePlayerConfigStore2 = remotePlayerConfigStore;
                                    c011612.L$0 = str4;
                                    c011612.L$1 = list6;
                                    c011612.L$2 = list7;
                                    c011612.L$3 = remotePlayerConfigStore2;
                                    c011612.label = 3;
                                    config$com_github_MetrolistGroup_innertubex2 = remotePlayerConfigStore2.getConfig$com_github_MetrolistGroup_innertubex(str4, c011612);
                                    break;
                                }
                            } else {
                                str3 = str9;
                                list5 = list4;
                                list6 = list3;
                                hardcodedPlayerConfig2 = hardcodedPlayerConfig;
                                if (hardcodedPlayerConfig2 != null) {
                                    return new RemoteSolveResult(emptyMap, emptyMap);
                                }
                                Regex regex = RemotePlayerConfigParserKt.LOCALIZED_IAS_PLAYER_URL;
                                str3.getClass();
                                String strExtractPlayerHash2 = RemotePlayerConfigParser.extractPlayerHash(str3);
                                String strM = strExtractPlayerHash2 != null ? IntIntPair$$ExternalSyntheticOutline0.m("https://www.youtube.com/s/player/", strExtractPlayerHash2, "/player_ias.vflset/en_GB/base.js") : null;
                                if (strM == null) {
                                    return new RemoteSolveResult(emptyMap, emptyMap);
                                }
                                c011612.L$0 = str3;
                                c011612.L$1 = list6;
                                c011612.L$2 = list5;
                                c011612.L$3 = remotePlayerConfigStore;
                                c011612.L$5 = hardcodedPlayerConfig2;
                                c011612.L$6 = strM;
                                c011612.label = 4;
                                orDownloadPlayerCode = getOrDownloadPlayerCode(strM, c011612);
                                if (orDownloadPlayerCode != obj) {
                                    str5 = str3;
                                    list8 = list6;
                                    hardcodedPlayerConfig3 = hardcodedPlayerConfig2;
                                    remotePlayerConfigStore3 = remotePlayerConfigStore;
                                    str6 = strM;
                                    try {
                                        String str10 = ((PlayerCodeResult) orDownloadPlayerCode).code;
                                        long j = remotePlayerConfigStore3.configEpoch;
                                        c011612.L$0 = str5;
                                        c011612.L$1 = list8;
                                        c011612.L$2 = list5;
                                        c011612.L$3 = null;
                                        c011612.L$5 = null;
                                        c011612.L$6 = null;
                                        c011612.label = 5;
                                        config$com_github_MetrolistGroup_innertubex2 = getOrCreateZemerSolver(str6, str10, hardcodedPlayerConfig3, j, c011612);
                                        if (config$com_github_MetrolistGroup_innertubex2 != obj) {
                                            list9 = list8;
                                            str2 = str5;
                                            List listDistinct = CollectionsKt.distinct(list9);
                                            arrayList = new ArrayList();
                                            it = listDistinct.iterator();
                                            list10 = list5;
                                            zemerCipherSolver = (ZemerCipherSolver) config$com_github_MetrolistGroup_innertubex2;
                                            if (!it.hasNext()) {
                                                str7 = (String) it.next();
                                                c011612.L$0 = str2;
                                                c011612.L$1 = null;
                                                c011612.L$2 = list10;
                                                c011612.L$3 = null;
                                                c011612.L$5 = null;
                                                c011612.L$6 = null;
                                                c011612.L$8 = zemerCipherSolver;
                                                c011612.L$11 = arrayList;
                                                c011612.L$13 = it;
                                                c011612.L$16 = str7;
                                                c011612.label = 6;
                                                config$com_github_MetrolistGroup_innertubex2 = zemerCipherSolver.solveSignature(str7, c011612);
                                                if (config$com_github_MetrolistGroup_innertubex2 == obj) {
                                                }
                                                String str11 = (String) config$com_github_MetrolistGroup_innertubex2;
                                                pair = str11 == null ? new Pair(str7, str11) : null;
                                                if (pair != null) {
                                                    arrayList.add(pair);
                                                }
                                                if (!it.hasNext()) {
                                                    map = MapsKt__MapsKt.toMap((List) arrayList);
                                                    List listDistinct2 = CollectionsKt.distinct(list10);
                                                    ArrayList arrayList2 = new ArrayList();
                                                    it2 = listDistinct2.iterator();
                                                    zemerCipherSolver2 = zemerCipherSolver;
                                                    collection = arrayList2;
                                                    if (!it2.hasNext()) {
                                                        str8 = (String) it2.next();
                                                        c011612.L$0 = str2;
                                                        c011612.L$1 = null;
                                                        c011612.L$2 = null;
                                                        c011612.L$3 = null;
                                                        c011612.L$5 = null;
                                                        c011612.L$6 = null;
                                                        c011612.L$8 = zemerCipherSolver2;
                                                        c011612.L$11 = collection;
                                                        c011612.L$13 = it2;
                                                        c011612.L$16 = str8;
                                                        c011612.L$17 = map;
                                                        c011612.label = 7;
                                                        config$com_github_MetrolistGroup_innertubex2 = zemerCipherSolver2.solveN(str8, c011612);
                                                        break;
                                                    } else {
                                                        return new RemoteSolveResult(map, MapsKt__MapsKt.toMap((List) collection));
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        str2 = str5;
                                        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0 = this.logger;
                                        String strLogId = logId(str2);
                                        String strM2 = Format$$ExternalSyntheticOutline0.m(e);
                                        if (strM2 == null) {
                                            strM2 = "Exception";
                                        }
                                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "YouTubeCipherService", "Faraday zemer config failed player=" + strLogId + " type=" + strM2, null, 12);
                                        return new RemoteSolveResult(emptyMap, emptyMap);
                                    }
                                }
                            }
                        }
                        return obj;
                    case 1:
                        RemotePlayerConfigStore remotePlayerConfigStore4 = c011612.L$3;
                        List list12 = c011612.L$2;
                        List list13 = c011612.L$1;
                        String str12 = c011612.L$0;
                        ResultKt.throwOnFailure(config$com_github_MetrolistGroup_innertubex2);
                        remotePlayerConfigStore = remotePlayerConfigStore4;
                        str9 = str12;
                        config$com_github_MetrolistGroup_innertubex = config$com_github_MetrolistGroup_innertubex2;
                        list4 = list12;
                        list3 = list13;
                        hardcodedPlayerConfig = (RemotePlayerConfigParser.HardcodedPlayerConfig) config$com_github_MetrolistGroup_innertubex;
                        if (hardcodedPlayerConfig != null) {
                        }
                        break;
                    case 2:
                        remotePlayerConfigStore2 = c011612.L$3;
                        list7 = c011612.L$2;
                        list6 = c011612.L$1;
                        str4 = c011612.L$0;
                        ResultKt.throwOnFailure(config$com_github_MetrolistGroup_innertubex2);
                        c011612.L$0 = str4;
                        c011612.L$1 = list6;
                        c011612.L$2 = list7;
                        c011612.L$3 = remotePlayerConfigStore2;
                        c011612.label = 3;
                        config$com_github_MetrolistGroup_innertubex2 = remotePlayerConfigStore2.getConfig$com_github_MetrolistGroup_innertubex(str4, c011612);
                        break;
                    case 3:
                        remotePlayerConfigStore2 = c011612.L$3;
                        list7 = c011612.L$2;
                        list6 = c011612.L$1;
                        str4 = c011612.L$0;
                        ResultKt.throwOnFailure(config$com_github_MetrolistGroup_innertubex2);
                        RemotePlayerConfigParser.HardcodedPlayerConfig hardcodedPlayerConfig4 = (RemotePlayerConfigParser.HardcodedPlayerConfig) config$com_github_MetrolistGroup_innertubex2;
                        remotePlayerConfigStore = remotePlayerConfigStore2;
                        list5 = list7;
                        hardcodedPlayerConfig2 = hardcodedPlayerConfig4;
                        str3 = str4;
                        if (hardcodedPlayerConfig2 != null) {
                        }
                        break;
                    case 4:
                        String str13 = c011612.L$6;
                        RemotePlayerConfigParser.HardcodedPlayerConfig hardcodedPlayerConfig5 = c011612.L$5;
                        RemotePlayerConfigStore remotePlayerConfigStore5 = c011612.L$3;
                        List list14 = c011612.L$2;
                        List list15 = c011612.L$1;
                        String str14 = c011612.L$0;
                        ResultKt.throwOnFailure(config$com_github_MetrolistGroup_innertubex2);
                        hardcodedPlayerConfig3 = hardcodedPlayerConfig5;
                        remotePlayerConfigStore3 = remotePlayerConfigStore5;
                        str5 = str14;
                        list8 = list15;
                        orDownloadPlayerCode = config$com_github_MetrolistGroup_innertubex2;
                        str6 = str13;
                        list5 = list14;
                        String str102 = ((PlayerCodeResult) orDownloadPlayerCode).code;
                        long j2 = remotePlayerConfigStore3.configEpoch;
                        c011612.L$0 = str5;
                        c011612.L$1 = list8;
                        c011612.L$2 = list5;
                        c011612.L$3 = null;
                        c011612.L$5 = null;
                        c011612.L$6 = null;
                        c011612.label = 5;
                        config$com_github_MetrolistGroup_innertubex2 = getOrCreateZemerSolver(str6, str102, hardcodedPlayerConfig3, j2, c011612);
                        if (config$com_github_MetrolistGroup_innertubex2 != obj) {
                        }
                        return obj;
                    case 5:
                        list5 = c011612.L$2;
                        list9 = c011612.L$1;
                        str2 = c011612.L$0;
                        ResultKt.throwOnFailure(config$com_github_MetrolistGroup_innertubex2);
                        List listDistinct3 = CollectionsKt.distinct(list9);
                        arrayList = new ArrayList();
                        it = listDistinct3.iterator();
                        list10 = list5;
                        zemerCipherSolver = (ZemerCipherSolver) config$com_github_MetrolistGroup_innertubex2;
                        if (!it.hasNext()) {
                        }
                        break;
                    case 6:
                        str7 = c011612.L$16;
                        it = c011612.L$13;
                        arrayList = c011612.L$11;
                        zemerCipherSolver = c011612.L$8;
                        list10 = c011612.L$2;
                        str2 = c011612.L$0;
                        ResultKt.throwOnFailure(config$com_github_MetrolistGroup_innertubex2);
                        String str112 = (String) config$com_github_MetrolistGroup_innertubex2;
                        if (str112 == null) {
                        }
                        if (pair != null) {
                        }
                        if (!it.hasNext()) {
                        }
                        break;
                    case 7:
                        map = c011612.L$17;
                        str8 = c011612.L$16;
                        it2 = c011612.L$13;
                        collection = c011612.L$11;
                        zemerCipherSolver2 = c011612.L$8;
                        str2 = c011612.L$0;
                        ResultKt.throwOnFailure(config$com_github_MetrolistGroup_innertubex2);
                        String str15 = (String) config$com_github_MetrolistGroup_innertubex2;
                        Pair pair2 = str15 != null ? new Pair(str8, str15) : null;
                        if (pair2 != null) {
                            collection.add(pair2);
                        }
                        if (!it2.hasNext()) {
                        }
                        break;
                    default:
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
