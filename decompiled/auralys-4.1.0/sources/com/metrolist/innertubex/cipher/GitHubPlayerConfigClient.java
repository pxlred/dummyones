package com.metrolist.innertubex.cipher;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.room.coroutines.PassthroughConnection;
import coil3.network.NetworkFetcher;
import com.metrolist.innertube.YouTube$$ExternalSyntheticLambda2;
import com.metrolist.innertubex.cipher.EjsChallengeSolver;
import com.metrolist.music.utils.InnerTubeXPlayer;
import dagger.hilt.EntryPoints;
import io.ktor.client.HttpClient;
import io.ktor.http.Url;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyMap;
import kotlin.collections.ReversedListReadOnly;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.InstantJvmKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.json.JsonImpl;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class GitHubPlayerConfigClient {
    public static final Regex JSDELIVR_URL_REGEX = new Regex("^https://cdn\\.jsdelivr\\.net/gh/([^/]+)/([^@/]+)@([^/]+)/(.+)$");
    public static final Regex PLAYER_HASH_REGEX = new Regex("/s/player/([^/]+)/");
    public final MutexImpl cacheMutex;
    public final LinkedHashMap cachedConfigs;
    public final EjsChallengeSolver ejs;
    public final HttpClient httpClient;
    public final JsonImpl json;
    public final PathKt$$ExternalSyntheticBUOutline0 logger;
    public final LinkedHashMap missingConfigs;
    public final InnerTubeXPlayer.AndroidPlayerConfigRepository repository;
    public final NetworkFetcher.AnonymousClass2 validateSourceUrl;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class CachedConfig {
        public final PlayerConfig config;
        public final long fetchedAtMs;
        public final String url;

        public CachedConfig(String str, PlayerConfig playerConfig, long j) {
            str.getClass();
            playerConfig.getClass();
            this.url = str;
            this.config = playerConfig;
            this.fetchedAtMs = j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CachedConfig)) {
                return false;
            }
            CachedConfig cachedConfig = (CachedConfig) obj;
            return Intrinsics.areEqual(this.url, cachedConfig.url) && Intrinsics.areEqual(this.config, cachedConfig.config) && this.fetchedAtMs == cachedConfig.fetchedAtMs;
        }

        public final int hashCode() {
            return Long.hashCode(this.fetchedAtMs) + (((this.url.hashCode() * 31) + this.config.hashCode()) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CachedConfig(url=");
            sb.append(this.url);
            sb.append(", config=");
            sb.append(this.config);
            sb.append(", fetchedAtMs=");
            return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.fetchedAtMs, ")");
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0083\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"com/metrolist/innertubex/cipher/GitHubPlayerConfigClient$NTransformConfig", "", "Companion", "$serializer", "com.github.MetrolistGroup:innertubex"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @Serializable
    final /* data */ class NTransformConfig {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion();
        public final String preprocessedPlayer;
        public final String preprocessedPlayerEncoding;
        public final String type;

        /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/metrolist/innertubex/cipher/GitHubPlayerConfigClient$NTransformConfig$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/metrolist/innertubex/cipher/GitHubPlayerConfigClient$NTransformConfig;", "serializer", "()Lkotlinx/serialization/KSerializer;", "com.github.MetrolistGroup:innertubex"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Companion {
            public final KSerializer serializer() {
                return GitHubPlayerConfigClient$NTransformConfig$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ NTransformConfig(int i, String str, String str2, String str3) {
            if (5 != (i & 5)) {
                EnumsKt.throwMissingFieldException(GitHubPlayerConfigClient$NTransformConfig$$serializer.INSTANCE.getDescriptor(), i, 5);
                throw null;
            }
            this.type = str;
            if ((i & 2) == 0) {
                this.preprocessedPlayerEncoding = null;
            } else {
                this.preprocessedPlayerEncoding = str2;
            }
            this.preprocessedPlayer = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NTransformConfig)) {
                return false;
            }
            NTransformConfig nTransformConfig = (NTransformConfig) obj;
            return Intrinsics.areEqual(this.type, nTransformConfig.type) && Intrinsics.areEqual(this.preprocessedPlayerEncoding, nTransformConfig.preprocessedPlayerEncoding) && Intrinsics.areEqual(this.preprocessedPlayer, nTransformConfig.preprocessedPlayer);
        }

        public final int hashCode() {
            int iHashCode = this.type.hashCode() * 31;
            String str = this.preprocessedPlayerEncoding;
            return this.preprocessedPlayer.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        public final String toString() {
            return IntIntPair$$ExternalSyntheticOutline0.m(IntIntPair$$ExternalSyntheticOutline0.m("NTransformConfig(type=", this.type, ", preprocessedPlayerEncoding=", this.preprocessedPlayerEncoding, ", preprocessedPlayer="), this.preprocessedPlayer, ")");
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0083\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"com/metrolist/innertubex/cipher/GitHubPlayerConfigClient$PlayerConfig", "", "Companion", "$serializer", "com.github.MetrolistGroup:innertubex"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @Serializable
    final /* data */ class PlayerConfig {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion();
        public final NTransformConfig nTransform;
        public final String playerHash;
        public final int schemaVersion;

        /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/metrolist/innertubex/cipher/GitHubPlayerConfigClient$PlayerConfig$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/metrolist/innertubex/cipher/GitHubPlayerConfigClient$PlayerConfig;", "serializer", "()Lkotlinx/serialization/KSerializer;", "com.github.MetrolistGroup:innertubex"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Companion {
            public final KSerializer serializer() {
                return GitHubPlayerConfigClient$PlayerConfig$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ PlayerConfig(int i, int i2, String str, NTransformConfig nTransformConfig) {
            if (2 != (i & 2)) {
                EnumsKt.throwMissingFieldException(GitHubPlayerConfigClient$PlayerConfig$$serializer.INSTANCE.getDescriptor(), i, 2);
                throw null;
            }
            this.schemaVersion = (i & 1) == 0 ? 0 : i2;
            this.playerHash = str;
            if ((i & 4) == 0) {
                this.nTransform = null;
            } else {
                this.nTransform = nTransformConfig;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlayerConfig)) {
                return false;
            }
            PlayerConfig playerConfig = (PlayerConfig) obj;
            return this.schemaVersion == playerConfig.schemaVersion && Intrinsics.areEqual(this.playerHash, playerConfig.playerHash) && Intrinsics.areEqual(this.nTransform, playerConfig.nTransform);
        }

        public final int hashCode() {
            int iM = Fragment$5$$ExternalSyntheticOutline0.m(Integer.hashCode(this.schemaVersion) * 31, 31, this.playerHash);
            NTransformConfig nTransformConfig = this.nTransform;
            return iM + (nTransformConfig == null ? 0 : nTransformConfig.hashCode());
        }

        public final String toString() {
            return "PlayerConfig(schemaVersion=" + this.schemaVersion + ", playerHash=" + this.playerHash + ", nTransform=" + this.nTransform + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class SolveResult {
        public final Map nByChallenge;
        public final Map sigByChallenge;

        public SolveResult(Map map, Map map2) {
            this.sigByChallenge = map;
            this.nByChallenge = map2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SolveResult)) {
                return false;
            }
            SolveResult solveResult = (SolveResult) obj;
            return this.sigByChallenge.equals(solveResult.sigByChallenge) && this.nByChallenge.equals(solveResult.nByChallenge);
        }

        public final int hashCode() {
            return this.nByChallenge.hashCode() + (this.sigByChallenge.hashCode() * 31);
        }

        public final String toString() {
            return "SolveResult(sigByChallenge=" + this.sigByChallenge + ", nByChallenge=" + this.nByChallenge + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.GitHubPlayerConfigClient$fetchConfig$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GitHubPlayerConfigClient.this.fetchConfig(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.GitHubPlayerConfigClient$loadConfig$1, reason: invalid class name and case insensitive filesystem */
    public final class C00941 extends ContinuationImpl {
        public long J$0;
        public String L$0;
        public String L$1;
        public Object L$2;
        public MutexImpl L$3;
        public int label;
        public /* synthetic */ Object result;

        public C00941(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GitHubPlayerConfigClient.this.loadConfig(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.GitHubPlayerConfigClient$loadPreprocessedPlayer$1, reason: invalid class name and case insensitive filesystem */
    public final class C00951 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public String L$0;
        public String L$1;
        public Iterator L$2;
        public String L$3;
        public int label;
        public /* synthetic */ Object result;

        public C00951(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GitHubPlayerConfigClient.this.loadPreprocessedPlayer(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.cipher.GitHubPlayerConfigClient$solve$1, reason: invalid class name and case insensitive filesystem */
    public final class C00961 extends ContinuationImpl {
        public String L$0;
        public String L$3;
        public List L$7;
        public List L$8;
        public int label;
        public /* synthetic */ Object result;

        public C00961(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GitHubPlayerConfigClient.this.solve(null, null, null, this);
        }
    }

    public GitHubPlayerConfigClient(HttpClient httpClient, EjsChallengeSolver ejsChallengeSolver, InnerTubeXPlayer.AndroidPlayerConfigRepository androidPlayerConfigRepository, NetworkFetcher.AnonymousClass2 anonymousClass2, PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0) {
        httpClient.getClass();
        androidPlayerConfigRepository.getClass();
        this.httpClient = httpClient;
        this.ejs = ejsChallengeSolver;
        this.repository = androidPlayerConfigRepository;
        this.validateSourceUrl = anonymousClass2;
        this.logger = pathKt$$ExternalSyntheticBUOutline0;
        this.json = UuidKt.Json$default(new YouTube$$ExternalSyntheticLambda2((byte) 14));
        this.cacheMutex = new MutexImpl();
        this.cachedConfigs = new LinkedHashMap();
        this.missingConfigs = new LinkedHashMap();
    }

    public static NTransformConfig nTransformFor(PlayerConfig playerConfig, String str) {
        NTransformConfig nTransformConfig;
        if (!Intrinsics.areEqual(playerConfig.playerHash, str)) {
            playerConfig = null;
        }
        if (playerConfig == null || (nTransformConfig = playerConfig.nTransform) == null || !Intrinsics.areEqual(nTransformConfig.type, "yt-dlp-ejs-preprocessed-player") || StringsKt.isBlank(nTransformConfig.preprocessedPlayer)) {
            return null;
        }
        return nTransformConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchConfig(String str, ContinuationImpl continuationImpl) throws IOException {
        AnonymousClass1 anonymousClass1;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object textWithoutRedirects = anonymousClass12.result;
        int i2 = anonymousClass12.label;
        byte b = 12;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(textWithoutRedirects);
                Url url = (Url) this.validateSourceUrl.invoke(str);
                if (url == null) {
                    return null;
                }
                HttpClient httpClient = this.httpClient;
                YouTube$$ExternalSyntheticLambda2 youTube$$ExternalSyntheticLambda2 = new YouTube$$ExternalSyntheticLambda2(b);
                anonymousClass12.label = 1;
                textWithoutRedirects = RegexKt.getTextWithoutRedirects(httpClient, url, 4194304, null, youTube$$ExternalSyntheticLambda2, anonymousClass12);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (textWithoutRedirects == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(textWithoutRedirects);
            }
            String str2 = ((RestrictedTextResponse) textWithoutRedirects).body;
            if (str2 != null) {
                return (PlayerConfig) this.json.decodeFromString(PlayerConfig.INSTANCE.serializer(), str2);
            }
            return null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String strM = Format$$ExternalSyntheticOutline0.m(e2);
            if (strM == null) {
                strM = "Exception";
            }
            EntryPoints.d$default(this.logger, "GitHubPlayerConfigClient", IntIntPair$$ExternalSyntheticOutline0.m("GitHub config fetch failed (", strM, ")"), null, 12);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0146 A[Catch: all -> 0x015c, TryCatch #1 {all -> 0x015c, blocks: (B:69:0x012c, B:70:0x013e, B:72:0x0146, B:75:0x0158), top: B:103:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0193 A[Catch: all -> 0x01ad, TryCatch #2 {all -> 0x01ad, blocks: (B:87:0x017b, B:88:0x018d, B:90:0x0193, B:93:0x01a5), top: B:105:0x017b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadConfig(String str, String str2, ContinuationImpl continuationImpl) throws IOException {
        C00941 c00941;
        long epochMilliseconds;
        String str3;
        String str4;
        Mutex mutex;
        String str5;
        String str6;
        PlayerConfig playerConfig;
        String str7;
        String str8;
        if (continuationImpl instanceof C00941) {
            c00941 = (C00941) continuationImpl;
            int i = c00941.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00941.label = i - Integer.MIN_VALUE;
            } else {
                c00941 = new C00941(continuationImpl);
            }
        }
        Object obj = c00941.result;
        int i2 = c00941.label;
        MutexImpl mutexImpl = this.cacheMutex;
        LinkedHashMap linkedHashMap = this.cachedConfigs;
        LinkedHashMap linkedHashMap2 = this.missingConfigs;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                str3 = str;
                c00941.L$0 = str3;
                c00941.L$1 = str2;
                c00941.L$2 = mutexImpl;
                c00941.J$0 = epochMilliseconds;
                c00941.label = 1;
                if (mutexImpl.lock(c00941) != obj2) {
                    str4 = str2;
                    mutex = mutexImpl;
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    epochMilliseconds = c00941.J$0;
                    str6 = c00941.L$1;
                    str5 = c00941.L$0;
                    ResultKt.throwOnFailure(obj);
                    PlayerConfig playerConfig2 = (PlayerConfig) obj;
                    playerConfig = (playerConfig2 != null || nTransformFor(playerConfig2, str6) == null) ? null : playerConfig2;
                    if (playerConfig != null) {
                        c00941.L$0 = str5;
                        c00941.L$1 = null;
                        c00941.L$2 = null;
                        c00941.L$3 = mutexImpl;
                        c00941.J$0 = epochMilliseconds;
                        c00941.label = 3;
                        if (mutexImpl.lock(c00941) != obj2) {
                            str8 = str5;
                            linkedHashMap2.put(str8, new Long(InstantJvmKt.systemClock.now().toEpochMilliseconds()));
                            while (linkedHashMap2.size() > 8) {
                            }
                            return null;
                        }
                    } else {
                        c00941.L$0 = str5;
                        c00941.L$1 = null;
                        c00941.L$2 = playerConfig;
                        c00941.L$3 = mutexImpl;
                        c00941.J$0 = epochMilliseconds;
                        c00941.label = 4;
                        if (mutexImpl.lock(c00941) != obj2) {
                            str7 = str5;
                            linkedHashMap.put(str7, new CachedConfig(str7, playerConfig, InstantJvmKt.systemClock.now().toEpochMilliseconds()));
                            while (linkedHashMap.size() > 1) {
                            }
                            return playerConfig;
                        }
                    }
                    return obj2;
                }
                if (i2 == 3) {
                    mutexImpl = c00941.L$3;
                    str8 = c00941.L$0;
                    ResultKt.throwOnFailure(obj);
                    try {
                        linkedHashMap2.put(str8, new Long(InstantJvmKt.systemClock.now().toEpochMilliseconds()));
                        while (linkedHashMap2.size() > 8) {
                            Set setKeySet = linkedHashMap2.keySet();
                            setKeySet.getClass();
                            String str9 = (String) CollectionsKt.firstOrNull(setKeySet);
                            if (str9 == null) {
                                break;
                            }
                            linkedHashMap2.remove(str9);
                        }
                        return null;
                    } finally {
                    }
                }
                if (i2 != 4) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutexImpl = c00941.L$3;
                playerConfig = (PlayerConfig) c00941.L$2;
                str7 = c00941.L$0;
                ResultKt.throwOnFailure(obj);
                try {
                    linkedHashMap.put(str7, new CachedConfig(str7, playerConfig, InstantJvmKt.systemClock.now().toEpochMilliseconds()));
                    while (linkedHashMap.size() > 1) {
                        Set setKeySet2 = linkedHashMap.keySet();
                        setKeySet2.getClass();
                        String str10 = (String) CollectionsKt.firstOrNull(setKeySet2);
                        if (str10 == null) {
                            break;
                        }
                        linkedHashMap.remove(str10);
                    }
                    return playerConfig;
                } finally {
                }
            }
            epochMilliseconds = c00941.J$0;
            mutex = (Mutex) c00941.L$2;
            str4 = c00941.L$1;
            String str11 = c00941.L$0;
            ResultKt.throwOnFailure(obj);
            str3 = str11;
            CachedConfig cachedConfig = (CachedConfig) linkedHashMap.remove(str3);
            if (cachedConfig != null) {
                if (epochMilliseconds - cachedConfig.fetchedAtMs >= 86400000) {
                    cachedConfig = null;
                }
                if (cachedConfig != null) {
                    if (!(nTransformFor(cachedConfig.config, str4) != null)) {
                        cachedConfig = null;
                    }
                    if (cachedConfig != null) {
                        linkedHashMap.put(str3, cachedConfig);
                        return cachedConfig.config;
                    }
                }
            }
            Long l = (Long) linkedHashMap2.get(str3);
            if (l != null) {
                long jLongValue = epochMilliseconds - l.longValue();
                if (0 <= jLongValue && jLongValue < 900000) {
                    return null;
                }
            }
            mutex.unlock(null);
            c00941.L$0 = str3;
            c00941.L$1 = str4;
            c00941.L$2 = null;
            c00941.J$0 = epochMilliseconds;
            c00941.label = 2;
            Object objFetchConfig = fetchConfig(str3, c00941);
            if (objFetchConfig != obj2) {
                str5 = str3;
                obj = objFetchConfig;
                str6 = str4;
                PlayerConfig playerConfig22 = (PlayerConfig) obj;
                if (playerConfig22 != null) {
                }
                if (playerConfig != null) {
                }
            }
            return obj2;
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:35:0x00fb, B:50:0x0136], limit reached: 60 */
    /* JADX WARN: Path cross not found for [B:50:0x0136, B:38:0x0104], limit reached: 60 */
    /* JADX WARN: Path cross not found for [B:53:0x013d, B:31:0x00ef], limit reached: 60 */
    /* JADX WARN: Path cross not found for [B:53:0x013d, B:33:0x00f5], limit reached: 60 */
    /* JADX WARN: Path cross not found for [B:61:0x010c, B:53:0x013d], limit reached: 60 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0171 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.metrolist.innertubex.cipher.GitHubPlayerConfigClient] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.util.Iterator] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00dd -> B:29:0x00e5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadPreprocessedPlayer(String str, String str2, ContinuationImpl continuationImpl) throws IOException {
        C00951 c00951;
        String string;
        ListIterator listIterator;
        C00951 c009512;
        int i;
        String str3;
        String str4;
        NTransformConfig nTransformConfigNTransformFor;
        String str5 = str;
        if (continuationImpl instanceof C00951) {
            c00951 = (C00951) continuationImpl;
            int i2 = c00951.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00951.label = i2 - Integer.MIN_VALUE;
            } else {
                c00951 = new C00951(continuationImpl);
            }
        }
        Object obj = c00951.result;
        int i3 = c00951.label;
        int i4 = 1;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            ListBuilder listBuilderCreateListBuilder = CollectionsKt__IterablesKt.createListBuilder();
            listBuilderCreateListBuilder.add(str5);
            MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(JSDELIVR_URL_REGEX, str5);
            if (matcherMatchResultFind$default == null) {
                string = null;
            } else {
                String str6 = (String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(1);
                String str7 = (String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(2);
                String str8 = (String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(3);
                String str9 = (String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(4);
                StringBuilder sbM = IntIntPair$$ExternalSyntheticOutline0.m("https://raw.githubusercontent.com/", str6, "/", str7, "/");
                sbM.append(str8);
                sbM.append("/");
                sbM.append(str9);
                string = sbM.toString();
            }
            if (string != null && !listBuilderCreateListBuilder.contains(string)) {
                listBuilderCreateListBuilder.add(string);
            }
            listIterator = CollectionsKt__IterablesKt.build(listBuilderCreateListBuilder).listIterator(0);
            c009512 = c00951;
            i = 0;
            str3 = str2;
            if (listIterator.hasNext()) {
            }
        } else {
            if (i3 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i5 = c00951.I$1;
            int i6 = c00951.I$0;
            String str10 = c00951.L$3;
            ?? r9 = c00951.L$2;
            String str11 = c00951.L$1;
            String str12 = c00951.L$0;
            ResultKt.throwOnFailure(obj);
            ListIterator listIterator2 = r9;
            String str13 = str10;
            C00951 c009513 = c00951;
            i = i5;
            PlayerConfig playerConfig = (PlayerConfig) obj;
            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0 = this.logger;
            if (playerConfig != null && (nTransformConfigNTransformFor = nTransformFor(playerConfig, str11)) != null) {
                str4 = nTransformConfigNTransformFor.preprocessedPlayer;
                String str14 = nTransformConfigNTransformFor.preprocessedPlayerEncoding;
                if (str14 != null || str14.equals("plain")) {
                    if (StringsKt.isBlank(str4)) {
                    }
                    if (str4 == null) {
                        if (!Intrinsics.areEqual(str13, str12)) {
                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "GitHubPlayerConfigClient", Fragment$5$$ExternalSyntheticOutline0.m("GitHub preprocessed-player used fallback config hash=", str11), null, 12);
                        }
                        return str4;
                    }
                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "GitHubPlayerConfigClient", "GitHub preprocessed-player missing config hash=" + str11 + " source=" + i, null, 12);
                    i = i6;
                    c009512 = c009513;
                    str3 = str11;
                    str5 = str12;
                    listIterator = listIterator2;
                    i4 = 1;
                    if (listIterator.hasNext()) {
                        return null;
                    }
                    int i7 = i + 1;
                    String str15 = (String) listIterator.next();
                    c009512.L$0 = str5;
                    c009512.L$1 = str3;
                    c009512.L$2 = listIterator;
                    c009512.L$3 = str15;
                    c009512.I$0 = i7;
                    c009512.I$1 = i;
                    c009512.label = i4;
                    Object objLoadConfig = loadConfig(str15, str3, c009512);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objLoadConfig == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    c009513 = c009512;
                    i6 = i7;
                    listIterator2 = listIterator;
                    str13 = str15;
                    str11 = str3;
                    obj = objLoadConfig;
                    str12 = str5;
                    PlayerConfig playerConfig2 = (PlayerConfig) obj;
                    PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline02 = this.logger;
                    if (playerConfig2 != null) {
                        str4 = nTransformConfigNTransformFor.preprocessedPlayer;
                        String str142 = nTransformConfigNTransformFor.preprocessedPlayerEncoding;
                        if (str142 != null) {
                        }
                        if (StringsKt.isBlank(str4)) {
                        }
                        if (str4 == null) {
                        }
                    }
                } else if (str142.equals("base64")) {
                    try {
                    } catch (Exception e) {
                        String strM = Format$$ExternalSyntheticOutline0.m(e);
                        if (strM == null) {
                            strM = "Exception";
                        }
                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, "GitHubPlayerConfigClient", IntIntPair$$ExternalSyntheticOutline0.m("GitHub preprocessed-player base64 decode failed (", strM, ")"), null, 12);
                    }
                    String strDecodeToString = StringsKt__StringsJVMKt.decodeToString(Base64.decode$default(Base64.Default, str4, 0, 6));
                    if (StringsKt.isBlank(strDecodeToString)) {
                        strDecodeToString = null;
                    }
                    str4 = strDecodeToString;
                    if (str4 == null) {
                    }
                }
            }
            str4 = null;
            if (str4 == null) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0209 A[Catch: Exception -> 0x01f1, CancellationException -> 0x0293, TryCatch #1 {CancellationException -> 0x0293, blocks: (B:15:0x0042, B:93:0x01bc, B:94:0x01cd, B:96:0x01d3, B:98:0x01e5, B:101:0x01f4, B:102:0x0203, B:104:0x0209, B:106:0x021b, B:107:0x0227, B:22:0x005f, B:79:0x016d, B:81:0x0177, B:84:0x0187, B:86:0x018d, B:87:0x0197, B:89:0x01b4, B:25:0x006f, B:61:0x0129, B:63:0x012d, B:65:0x0133, B:66:0x013f, B:68:0x0145, B:71:0x0153, B:73:0x0161, B:57:0x0113), top: B:120:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0177 A[Catch: Exception -> 0x0183, CancellationException -> 0x0293, TryCatch #1 {CancellationException -> 0x0293, blocks: (B:15:0x0042, B:93:0x01bc, B:94:0x01cd, B:96:0x01d3, B:98:0x01e5, B:101:0x01f4, B:102:0x0203, B:104:0x0209, B:106:0x021b, B:107:0x0227, B:22:0x005f, B:79:0x016d, B:81:0x0177, B:84:0x0187, B:86:0x018d, B:87:0x0197, B:89:0x01b4, B:25:0x006f, B:61:0x0129, B:63:0x012d, B:65:0x0133, B:66:0x013f, B:68:0x0145, B:71:0x0153, B:73:0x0161, B:57:0x0113), top: B:120:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x018d A[Catch: Exception -> 0x0183, CancellationException -> 0x0293, TryCatch #1 {CancellationException -> 0x0293, blocks: (B:15:0x0042, B:93:0x01bc, B:94:0x01cd, B:96:0x01d3, B:98:0x01e5, B:101:0x01f4, B:102:0x0203, B:104:0x0209, B:106:0x021b, B:107:0x0227, B:22:0x005f, B:79:0x016d, B:81:0x0177, B:84:0x0187, B:86:0x018d, B:87:0x0197, B:89:0x01b4, B:25:0x006f, B:61:0x0129, B:63:0x012d, B:65:0x0133, B:66:0x013f, B:68:0x0145, B:71:0x0153, B:73:0x0161, B:57:0x0113), top: B:120:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d3 A[Catch: Exception -> 0x01f1, CancellationException -> 0x0293, TryCatch #1 {CancellationException -> 0x0293, blocks: (B:15:0x0042, B:93:0x01bc, B:94:0x01cd, B:96:0x01d3, B:98:0x01e5, B:101:0x01f4, B:102:0x0203, B:104:0x0209, B:106:0x021b, B:107:0x0227, B:22:0x005f, B:79:0x016d, B:81:0x0177, B:84:0x0187, B:86:0x018d, B:87:0x0197, B:89:0x01b4, B:25:0x006f, B:61:0x0129, B:63:0x012d, B:65:0x0133, B:66:0x013f, B:68:0x0145, B:71:0x0153, B:73:0x0161, B:57:0x0113), top: B:120:0x0034 }] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.metrolist.innertubex.cipher.GitHubPlayerConfigClient] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object solve(String str, List list, List list2, ContinuationImpl continuationImpl) {
        C00961 c00961;
        EmptyMap emptyMap;
        Map map;
        String strM;
        String str2;
        List list3;
        String str3;
        List list4;
        ?? r10;
        CoroutineSingletons coroutineSingletons;
        String str4;
        Object obj;
        String str5;
        Object objSolve;
        if (continuationImpl instanceof C00961) {
            c00961 = (C00961) continuationImpl;
            int i = c00961.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00961.label = i - Integer.MIN_VALUE;
            } else {
                c00961 = new C00961(continuationImpl);
            }
        }
        C00961 c009612 = c00961;
        Object objLoadPreprocessedPlayer = c009612.result;
        int i2 = c009612.label;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0 = this.logger;
        EjsChallengeSolver ejsChallengeSolver = this.ejs;
        int i3 = 1;
        EmptyMap emptyMap2 = EmptyMap.INSTANCE;
        Continuation continuation = null;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objLoadPreprocessedPlayer);
                    if (list.isEmpty() && list2.isEmpty()) {
                        return new SolveResult(emptyMap2, emptyMap2);
                    }
                    this.repository.getClass();
                    MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(PLAYER_HASH_REGEX, str);
                    str2 = matcherMatchResultFind$default != null ? (String) CollectionsKt.getOrNull(1, matcherMatchResultFind$default.getGroupValues()) : null;
                    if (str2 == null) {
                        return new SolveResult(emptyMap2, emptyMap2);
                    }
                    String string = StringsKt.trim("https://raw.githubusercontent.com/ZemerTeam/zemer-cipher/master/library/src/main/assets/player_configs.json").toString();
                    if (StringsKt__StringsJVMKt.endsWith(StringsKt.substringBefore$default(string, '?'), "/player_configs.json", false) || string.equals("https://github.com/MetrolistGroup/faraday/releases/download/{playerTag}/{playerHash}.json")) {
                        string = "https://cdn.jsdelivr.net/gh/MetrolistGroup/faraday@{playerTag}/registry/players/{playerHash}.json";
                    }
                    String string2 = StringsKt.trim(string).toString();
                    if (StringsKt.isBlank(string2)) {
                        string2 = null;
                    }
                    String strReplace = string2 != null ? StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(string2, "{playerHash}", str2, false), "{playerTag}", "player-".concat(str2), false) : null;
                    if (strReplace == null || StringsKt.isBlank(strReplace)) {
                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "GitHubPlayerConfigClient", "GitHub preprocessed-player skipped; config URL template is blank", null, 12);
                        return new SolveResult(emptyMap2, emptyMap2);
                    }
                    List list5 = CollectionsKt.toList(CollectionsKt.toMutableSet(list));
                    List listDistinct = CollectionsKt.distinct(list2);
                    c009612.L$0 = str;
                    c009612.L$3 = str2;
                    c009612.L$7 = list5;
                    c009612.L$8 = listDistinct;
                    c009612.label = 1;
                    objLoadPreprocessedPlayer = loadPreprocessedPlayer(strReplace, str2, c009612);
                    if (objLoadPreprocessedPlayer == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                    list3 = listDistinct;
                    str3 = str;
                    list4 = list5;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            list3 = c009612.L$8;
                            list4 = c009612.L$7;
                            str2 = c009612.L$3;
                            ResultKt.throwOnFailure(objLoadPreprocessedPlayer);
                            emptyMap = emptyMap2;
                            r10 = 0;
                            EjsChallengeSolver.SolveResult solveResult = (EjsChallengeSolver.SolveResult) objLoadPreprocessedPlayer;
                            Map map2 = solveResult.sigByChallenge;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry entry : map2.entrySet()) {
                                if (!StringsKt.isBlank((String) entry.getValue())) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            Map map3 = solveResult.nByChallenge;
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry entry2 : map3.entrySet()) {
                                if (!StringsKt.isBlank((String) entry2.getValue())) {
                                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                                }
                            }
                            SolveResult solveResult2 = new SolveResult(linkedHashMap, linkedHashMap2);
                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "GitHubPlayerConfigClient", "GitHub preprocessed-player response sigRequested=" + list4.size() + " sigSolved=" + linkedHashMap.size() + " nRequested=" + list3.size() + " nSolved=" + linkedHashMap2.size() + " hash=" + str2, r10, 12);
                            return solveResult2;
                        }
                        list3 = c009612.L$8;
                        list4 = c009612.L$7;
                        str2 = c009612.L$3;
                        str5 = c009612.L$0;
                        ResultKt.throwOnFailure(objLoadPreprocessedPlayer);
                        coroutineSingletons = coroutineSingletons2;
                        r10 = 0;
                        ListBuilder listBuilderCreateListBuilder = CollectionsKt__IterablesKt.createListBuilder();
                        if (!list4.isEmpty()) {
                            listBuilderCreateListBuilder.add(new Pair("sig", list4));
                        }
                        if (!list3.isEmpty()) {
                            listBuilderCreateListBuilder.add(new Pair("n", list3));
                        }
                        ListBuilder listBuilderBuild = CollectionsKt__IterablesKt.build(listBuilderCreateListBuilder);
                        c009612.L$0 = r10;
                        c009612.L$3 = str2;
                        c009612.L$7 = list4;
                        c009612.L$8 = list3;
                        c009612.label = 3;
                        JsonImpl jsonImpl = EjsChallengeSolver.payloadJson;
                        emptyMap = emptyMap2;
                        try {
                            objSolve = ejsChallengeSolver.solve(str5, new EjsChallengeSolver.AnonymousClass2(i3, r10, (byte) 0), listBuilderBuild, true, c009612);
                            if (objSolve != coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            objLoadPreprocessedPlayer = objSolve;
                            r10 = r10;
                            EjsChallengeSolver.SolveResult solveResult3 = (EjsChallengeSolver.SolveResult) objLoadPreprocessedPlayer;
                            Map map22 = solveResult3.sigByChallenge;
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            while (r4.hasNext()) {
                            }
                            Map map32 = solveResult3.nByChallenge;
                            LinkedHashMap linkedHashMap22 = new LinkedHashMap();
                            while (r2.hasNext()) {
                            }
                            SolveResult solveResult22 = new SolveResult(linkedHashMap3, linkedHashMap22);
                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "GitHubPlayerConfigClient", "GitHub preprocessed-player response sigRequested=" + list4.size() + " sigSolved=" + linkedHashMap3.size() + " nRequested=" + list3.size() + " nSolved=" + linkedHashMap22.size() + " hash=" + str2, r10, 12);
                            return solveResult22;
                        } catch (Exception e) {
                            e = e;
                            map = r10;
                            strM = Format$$ExternalSyntheticOutline0.m(e);
                            if (strM == null) {
                            }
                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "GitHubPlayerConfigClient", IntIntPair$$ExternalSyntheticOutline0.m("GitHub preprocessed-player failed (", strM, ")"), map, 12);
                            return new SolveResult(emptyMap, emptyMap);
                        }
                    }
                    list3 = c009612.L$8;
                    list4 = c009612.L$7;
                    str2 = c009612.L$3;
                    str3 = c009612.L$0;
                    ResultKt.throwOnFailure(objLoadPreprocessedPlayer);
                }
                String str6 = (String) objLoadPreprocessedPlayer;
                if (str6 == null) {
                    return new SolveResult(emptyMap2, emptyMap2);
                }
                c009612.L$0 = str3;
                c009612.L$3 = str2;
                c009612.L$7 = list4;
                c009612.L$8 = list3;
                c009612.label = 2;
                Object obj2 = Unit.INSTANCE;
                try {
                    if (StringsKt.isBlank(str6) || str6.length() > 8388608) {
                        coroutineSingletons = coroutineSingletons2;
                        str4 = str3;
                        obj = null;
                    } else {
                        str4 = str3;
                        coroutineSingletons = coroutineSingletons2;
                        r10 = 0;
                        try {
                            Object objWithActivity = ejsChallengeSolver.withActivity(new PassthroughConnection.AnonymousClass2(ejsChallengeSolver, str6, str4, continuation, (byte) 1), c009612);
                            obj = r10;
                            if (objWithActivity == coroutineSingletons) {
                                obj2 = objWithActivity;
                                obj = r10;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            emptyMap = emptyMap2;
                            map = r10;
                            strM = Format$$ExternalSyntheticOutline0.m(e);
                            if (strM == null) {
                            }
                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "GitHubPlayerConfigClient", IntIntPair$$ExternalSyntheticOutline0.m("GitHub preprocessed-player failed (", strM, ")"), map, 12);
                            return new SolveResult(emptyMap, emptyMap);
                        }
                    }
                    if (obj2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    str5 = str4;
                    r10 = obj;
                    ListBuilder listBuilderCreateListBuilder2 = CollectionsKt__IterablesKt.createListBuilder();
                    if (!list4.isEmpty()) {
                    }
                    if (!list3.isEmpty()) {
                    }
                    ListBuilder listBuilderBuild2 = CollectionsKt__IterablesKt.build(listBuilderCreateListBuilder2);
                    c009612.L$0 = r10;
                    c009612.L$3 = str2;
                    c009612.L$7 = list4;
                    c009612.L$8 = list3;
                    c009612.label = 3;
                    JsonImpl jsonImpl2 = EjsChallengeSolver.payloadJson;
                    emptyMap = emptyMap2;
                    objSolve = ejsChallengeSolver.solve(str5, new EjsChallengeSolver.AnonymousClass2(i3, r10, (byte) 0), listBuilderBuild2, true, c009612);
                    if (objSolve != coroutineSingletons) {
                    }
                } catch (Exception e3) {
                    e = e3;
                    r10 = 0;
                    emptyMap = emptyMap2;
                    map = r10;
                    strM = Format$$ExternalSyntheticOutline0.m(e);
                    if (strM == null) {
                        strM = "Exception";
                    }
                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "GitHubPlayerConfigClient", IntIntPair$$ExternalSyntheticOutline0.m("GitHub preprocessed-player failed (", strM, ")"), map, 12);
                    return new SolveResult(emptyMap, emptyMap);
                }
            } catch (Exception e4) {
                e = e4;
                emptyMap = emptyMap2;
                map = null;
            }
        } catch (CancellationException e5) {
            throw e5;
        }
    }
}
