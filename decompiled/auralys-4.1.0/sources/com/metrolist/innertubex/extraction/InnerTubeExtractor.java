package com.metrolist.innertubex.extraction;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.foundation.MutatorMutex;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.media3.exoplayer.DefaultMediaClock;
import androidx.navigation.NavDeepLinkRequest;
import androidx.room.concurrent.FileLock;
import com.metrolist.innertube.YouTube$$ExternalSyntheticLambda2;
import com.metrolist.innertubex.InnerTube;
import com.metrolist.innertubex.InnerTubeLogEvent;
import com.metrolist.innertubex.InnerTubeLogLevel;
import com.metrolist.innertubex.cipher.YouTubeCipherService;
import com.metrolist.innertubex.extraction.StreamResolveException;
import com.metrolist.innertubex.extraction.strategy.ClientFallbackStrategy;
import com.metrolist.innertubex.extraction.strategy.ClientHealthMonitor;
import com.metrolist.innertubex.extraction.strategy.ClientHealthMonitor$Companion$NONE$1;
import com.metrolist.innertubex.extraction.strategy.ClientRequestCapabilities;
import com.metrolist.innertubex.extraction.strategy.ClientSelectionMode;
import com.metrolist.innertubex.extraction.strategy.ContentAwareFallbackStrategy;
import com.metrolist.innertubex.extraction.strategy.PlaybackClientCatalog;
import com.metrolist.innertubex.extraction.strategy.PlaybackClientManifest;
import com.metrolist.innertubex.extraction.strategy.PlaybackClientOption;
import com.metrolist.innertubex.models.Thumbnails;
import com.metrolist.innertubex.models.YouTubeLocale;
import com.metrolist.innertubex.models.response.PlayerResponse;
import com.metrolist.innertubex.sabr.SabrBootstrap;
import com.metrolist.innertubex.sabr.SabrBootstrapFactoryKt;
import com.metrolist.music.discord.DiscordRpcManager;
import com.metrolist.music.utils.DataStoreKt$get$2;
import dagger.hilt.EntryPoints;
import io.ktor.http.HttpHeaders;
import io.ktor.http.URLProtocol;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyIterator;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.ReversedListReadOnly;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlin.time.Instant;
import kotlin.time.InstantJvmKt;
import kotlin.time.InstantKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DeferredCoroutine;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.Path;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class InnerTubeExtractor {
    public static final Regex CODECS_REGEX;
    public static final Regex EXPIRE_REGEX;
    public static final int MAX_PLAYER_REQUESTS_PER_EXTRACTION;
    public static final Regex N_PARAMETER_REGEX;
    public static final long PO_TOKEN_PREFETCH_TIMEOUT;
    public final YouTubeCipherService cipherService;
    public final PlayerClientDirector clientDirector;
    public final FileLock configParser;
    public final InnerTube innerTube;
    public final PathKt$$ExternalSyntheticBUOutline0 logger;
    public final LinkedHashMap playerConfigCache;
    public final MutexImpl playerConfigFetchMutex;
    public final TokenProvider tokenProvider;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class CachedPlayerConfig {
        public final long cachedAtMs;
        public final PlayerConfig config;
        public final ConfigIdentity identity;
        public final boolean usedLoginCookies;

        public CachedPlayerConfig(PlayerConfig playerConfig, long j, ConfigIdentity configIdentity, boolean z) {
            playerConfig.getClass();
            configIdentity.getClass();
            this.config = playerConfig;
            this.cachedAtMs = j;
            this.identity = configIdentity;
            this.usedLoginCookies = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CachedPlayerConfig)) {
                return false;
            }
            CachedPlayerConfig cachedPlayerConfig = (CachedPlayerConfig) obj;
            return Intrinsics.areEqual(this.config, cachedPlayerConfig.config) && this.cachedAtMs == cachedPlayerConfig.cachedAtMs && Intrinsics.areEqual(this.identity, cachedPlayerConfig.identity) && this.usedLoginCookies == cachedPlayerConfig.usedLoginCookies;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.usedLoginCookies) + ((this.identity.hashCode() + IntIntPair$$ExternalSyntheticOutline0.m(this.config.hashCode() * 31, 31, this.cachedAtMs)) * 31);
        }

        public final String toString() {
            return "CachedPlayerConfig(config=" + this.config + ", cachedAtMs=" + this.cachedAtMs + ", identity=" + this.identity + ", usedLoginCookies=" + this.usedLoginCookies + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class ConfigIdentity {
        public final String cookie;
        public final YouTubeLocale locale;

        public ConfigIdentity(YouTubeLocale youTubeLocale, String str) {
            this.locale = youTubeLocale;
            this.cookie = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConfigIdentity)) {
                return false;
            }
            ConfigIdentity configIdentity = (ConfigIdentity) obj;
            return this.locale.equals(configIdentity.locale) && Intrinsics.areEqual(this.cookie, configIdentity.cookie);
        }

        public final int hashCode() {
            int iHashCode = this.locale.hashCode() * 31;
            String str = this.cookie;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            return "ConfigIdentity(locale=" + this.locale + ", cookie=" + this.cookie + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StreamResolveException.Reason.values().length];
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.InnerTubeExtractor$extract$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public DefaultMediaClock L$5;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTubeExtractor.this.extract(null, null, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.InnerTubeExtractor$extract$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ AudioQuality $audioQuality;
        public final /* synthetic */ String $clientPlaybackNonce;
        public final /* synthetic */ DefaultMediaClock $diagnostics;
        public final /* synthetic */ Set $excludedClients;
        public final /* synthetic */ ContentHints $hints;
        public final /* synthetic */ long $totalStart;
        public final /* synthetic */ String $videoId;
        public /* synthetic */ Object L$0;
        public DeferredCoroutine L$2;
        public boolean label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ContentHints contentHints, String str, Set set, AudioQuality audioQuality, String str2, long j, DefaultMediaClock defaultMediaClock, Continuation continuation) {
            super(2, continuation);
            this.$hints = contentHints;
            this.$videoId = str;
            this.$excludedClients = set;
            this.$audioQuality = audioQuality;
            this.$clientPlaybackNonce = str2;
            this.$totalStart = j;
            this.$diagnostics = defaultMediaClock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = InnerTubeExtractor.this.new AnonymousClass2(this.$hints, this.$videoId, this.$excludedClients, this.$audioQuality, this.$clientPlaybackNonce, this.$totalStart, this.$diagnostics, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            CancellationException cancellationException;
            DeferredCoroutine deferredCoroutineAsync$default;
            DeferredCoroutine deferredCoroutine;
            Object obj2;
            String str;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            boolean z = this.label;
            Continuation continuation = null;
            if (!z) {
                ResultKt.throwOnFailure(obj);
                InnerTubeExtractor innerTubeExtractor = InnerTubeExtractor.this;
                InnerTube.SessionSnapshot sessionSnapshot = innerTubeExtractor.innerTube.sessionSnapshot();
                ContentHints contentHints = this.$hints;
                if (!Intrinsics.areEqual(contentHints.isExplicit, Boolean.TRUE) || contentHints.playbackClientOverrideId != null || (str = sessionSnapshot.visitorData) == null || StringsKt.isBlank(str) || innerTubeExtractor.tokenProvider.getCapabilities().providers.isEmpty()) {
                    cancellationException = null;
                    deferredCoroutineAsync$default = null;
                } else {
                    cancellationException = null;
                    deferredCoroutineAsync$default = AwaitKt.async$default(coroutineScope, null, new InnerTubeExtractor$prewarm$2$tokenWarmup$3$1(innerTubeExtractor, this.$videoId, sessionSnapshot, continuation, (byte) 2), 3);
                }
                try {
                    String str2 = this.$videoId;
                    ContentHints contentHints2 = this.$hints;
                    Set set = this.$excludedClients;
                    AudioQuality audioQuality = this.$audioQuality;
                    String str3 = this.$clientPlaybackNonce;
                    long j = this.$totalStart;
                    DefaultMediaClock defaultMediaClock = this.$diagnostics;
                    this.L$0 = cancellationException;
                    this.L$2 = deferredCoroutineAsync$default;
                    this.label = true;
                    Object objExtractWithDiagnostics = innerTubeExtractor.extractWithDiagnostics(str2, contentHints2, set, audioQuality, str3, j, defaultMediaClock, deferredCoroutineAsync$default, this);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objExtractWithDiagnostics == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj2 = objExtractWithDiagnostics;
                    deferredCoroutine = deferredCoroutineAsync$default;
                    ExtractedStream extractedStream = (ExtractedStream) obj2;
                    if (deferredCoroutine != null) {
                    }
                    return extractedStream;
                } catch (Throwable th) {
                    th = th;
                    deferredCoroutine = deferredCoroutineAsync$default;
                }
            } else {
                if (!z) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                deferredCoroutine = this.L$2;
                try {
                    ResultKt.throwOnFailure(obj);
                    obj2 = obj;
                    cancellationException = null;
                    try {
                        ExtractedStream extractedStream2 = (ExtractedStream) obj2;
                        if (deferredCoroutine != null) {
                            deferredCoroutine.cancel(cancellationException);
                        }
                        return extractedStream2;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cancellationException = null;
                }
            }
            if (deferredCoroutine != null) {
                deferredCoroutine.cancel(cancellationException);
            }
            throw th;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.InnerTubeExtractor$extractWithCachedConfig$1, reason: invalid class name and case insensitive filesystem */
    public final class C01191 extends ContinuationImpl {
        public long J$0;
        public long J$1;
        public long J$2;
        public String L$0;
        public ContentHints L$1;
        public Mutex L$10;
        public InnerTubeExtractor L$11;
        public ConfigIdentity L$12;
        public Set L$2;
        public String L$3;
        public AudioQuality L$4;
        public DefaultMediaClock L$5;
        public Deferred L$6;
        public CachedPlayerConfig L$8;
        public Ref$BooleanRef L$9;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public C01191(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTubeExtractor.this.extractWithCachedConfig(null, null, null, null, false, 0L, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.InnerTubeExtractor$extractWithConfig$1, reason: invalid class name and case insensitive filesystem */
    public final class C01201 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public int I$2;
        public long J$0;
        public long J$1;
        public long J$2;
        public long J$3;
        public String L$0;
        public ContentHints L$1;
        public List L$10;
        public Iterator L$11;
        public ClientResult L$12;
        public PlayerResponse L$13;
        public PlayerResponse.StreamingData L$14;
        public PlaybackTrackingData L$15;
        public List L$17;
        public PlayerResponse.StreamingData.Format L$18;
        public Object L$19;
        public Set L$2;
        public String L$20;
        public PlayerResponse.StreamingData.Format L$21;
        public PlayerResponse.StreamingData.Format L$25;
        public Serializable L$26;
        public String L$27;
        public List L$28;
        public Instant L$29;
        public String L$3;
        public Map L$30;
        public Long L$31;
        public ArrayList L$32;
        public ArrayList L$33;
        public Ref$ObjectRef L$34;
        public Object L$35;
        public Ref$ObjectRef L$37;
        public PlayerConfig L$4;
        public PlayerResponse.StreamingData.Format L$40;
        public Serializable L$41;
        public String L$42;
        public Instant L$44;
        public Map L$45;
        public Long L$46;
        public AudioQuality L$5;
        public DefaultMediaClock L$6;
        public boolean Z$0;
        public boolean Z$1;
        public boolean Z$2;
        public boolean Z$3;
        public int label;
        public /* synthetic */ Object result;

        public C01201(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTubeExtractor.this.extractWithConfig(null, null, null, null, null, 0L, false, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.InnerTubeExtractor$extractWithDiagnostics$1, reason: invalid class name and case insensitive filesystem */
    public final class C01211 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public int I$2;
        public int I$3;
        public int I$4;
        public long J$0;
        public String L$0;
        public ContentHints L$1;
        public Set L$2;
        public AudioQuality L$3;
        public String L$4;
        public DefaultMediaClock L$5;
        public Deferred L$6;
        public int label;
        public /* synthetic */ Object result;

        public C01211(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTubeExtractor.this.extractWithDiagnostics(null, null, null, null, null, 0L, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.InnerTubeExtractor$extractWithEmbeddedConfig$1, reason: invalid class name and case insensitive filesystem */
    public final class C01221 extends ContinuationImpl {
        public long J$0;
        public long J$1;
        public String L$0;
        public ContentHints L$1;
        public Set L$2;
        public String L$3;
        public AudioQuality L$4;
        public DefaultMediaClock L$5;
        public int label;
        public /* synthetic */ Object result;

        public C01221(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTubeExtractor.this.extractWithEmbeddedConfig(null, null, null, null, 0L, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.InnerTubeExtractor$extractWithWebKidsFallback$1, reason: invalid class name and case insensitive filesystem */
    public final class C01231 extends ContinuationImpl {
        public long J$0;
        public String L$0;
        public ContentHints L$1;
        public Set L$2;
        public String L$3;
        public AudioQuality L$4;
        public DefaultMediaClock L$5;
        public int label;
        public /* synthetic */ Object result;

        public C01231(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTubeExtractor.this.extractWithWebKidsFallback(null, null, null, null, 0L, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.InnerTubeExtractor$getCachedPlayerConfig$1, reason: invalid class name and case insensitive filesystem */
    public final class C01241 extends ContinuationImpl {
        public long J$0;
        public MutexImpl L$0;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public C01241(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTubeExtractor.this.getCachedPlayerConfig(false, 0L, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.InnerTubeExtractor$prewarm$1, reason: invalid class name and case insensitive filesystem */
    public final class C01251 extends ContinuationImpl {
        public long J$0;
        public String L$1;
        public int label;
        public /* synthetic */ Object result;

        public C01251(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTubeExtractor.this.prewarm(this);
        }
    }

    static {
        Path.Companion companion = Duration.Companion;
        PO_TOKEN_PREFETCH_TIMEOUT = InstantKt.toDuration(18, DurationUnit.SECONDS);
        EXPIRE_REGEX = new Regex("[?&]expire=([0-9]+)");
        N_PARAMETER_REGEX = new Regex("(?:[?&]|%26)n(?:=|%3[dD])", 0);
        CODECS_REGEX = new Regex("codecs=\"([^\"]+)\"");
        MAX_PLAYER_REQUESTS_PER_EXTRACTION = (PlaybackClientCatalog.automaticManifests.size() * 4) + 2;
    }

    public InnerTubeExtractor(FileLock fileLock, YouTubeCipherService youTubeCipherService, InnerTube innerTube, TokenProvider tokenProvider, PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0) {
        ClientHealthMonitor.Companion.getClass();
        innerTube.getClass();
        ClientHealthMonitor$Companion$NONE$1 clientHealthMonitor$Companion$NONE$1 = ClientHealthMonitor.Companion.NONE;
        clientHealthMonitor$Companion$NONE$1.getClass();
        pathKt$$ExternalSyntheticBUOutline0.getClass();
        PlaybackClientCatalog playbackClientCatalog = PlaybackClientCatalog.INSTANCE;
        ContentAwareFallbackStrategy contentAwareFallbackStrategy = new ContentAwareFallbackStrategy();
        UnavailableTokenProvider unavailableTokenProvider = UnavailableTokenProvider.INSTANCE;
        PlayerClientDirector playerClientDirector = new PlayerClientDirector(innerTube, contentAwareFallbackStrategy, tokenProvider == null ? unavailableTokenProvider : tokenProvider, clientHealthMonitor$Companion$NONE$1, pathKt$$ExternalSyntheticBUOutline0);
        tokenProvider = tokenProvider == null ? unavailableTokenProvider : tokenProvider;
        this.configParser = fileLock;
        this.clientDirector = playerClientDirector;
        this.cipherService = youTubeCipherService;
        this.innerTube = innerTube;
        this.tokenProvider = tokenProvider;
        this.logger = pathKt$$ExternalSyntheticBUOutline0;
        this.playerConfigCache = new LinkedHashMap();
        this.playerConfigFetchMutex = new MutexImpl();
    }

    public static /* synthetic */ LinkedHashMap buildHeaders$default(InnerTubeExtractor innerTubeExtractor, String str, String str2) {
        return innerTubeExtractor.buildHeaders(str, str2, null, false);
    }

    public static String extractCodecs(String str) {
        MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(CODECS_REGEX, str);
        if (matcherMatchResultFind$default != null) {
            return (String) CollectionsKt.getOrNull(1, matcherMatchResultFind$default.getGroupValues());
        }
        return null;
    }

    public static Long extractExpire(String str) {
        String str2;
        MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(EXPIRE_REGEX, str);
        if (matcherMatchResultFind$default == null || (str2 = (String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(1)) == null) {
            return null;
        }
        return StringsKt__StringsJVMKt.toLongOrNull(10, str2);
    }

    public static /* synthetic */ Object extractWithConfig$default(InnerTubeExtractor innerTubeExtractor, String str, ContentHints contentHints, Set set, String str2, PlayerConfig playerConfig, long j, boolean z, AudioQuality audioQuality, DefaultMediaClock defaultMediaClock, Deferred deferred, ContinuationImpl continuationImpl, int i) {
        return innerTubeExtractor.extractWithConfig(str, contentHints, set, str2, playerConfig, j, (i & 64) != 0 ? true : z, audioQuality, defaultMediaClock, (i & 512) != 0 ? null : deferred, continuationImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object extractWithDiagnostics$extractWithWatchConfig(InnerTubeExtractor innerTubeExtractor, String str, ContentHints contentHints, Set set, String str2, long j, AudioQuality audioQuality, DefaultMediaClock defaultMediaClock, Deferred deferred, boolean z, ContinuationImpl continuationImpl) throws Exception {
        InnerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$1 innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$1;
        InnerTubeExtractor innerTubeExtractor2;
        DefaultMediaClock defaultMediaClock2;
        boolean z2;
        if (continuationImpl instanceof InnerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$1) {
            innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$1 = (InnerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$1) continuationImpl;
            int i = innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$1.label = i - Integer.MIN_VALUE;
            } else {
                innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$1 = new InnerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$1(continuationImpl);
            }
        }
        InnerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$1 innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$12 = innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$1;
        Object objExtractWithCachedConfig = innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$12.result;
        int i2 = innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$12.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objExtractWithCachedConfig);
                try {
                    innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$12.L$0 = innerTubeExtractor;
                    innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$12.L$6 = defaultMediaClock;
                    innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$12.Z$0 = z;
                    innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$12.label = 1;
                    objExtractWithCachedConfig = innerTubeExtractor.extractWithCachedConfig(str, contentHints, set, str2, z, j, audioQuality, defaultMediaClock, deferred, innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$12);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objExtractWithCachedConfig == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    innerTubeExtractor2 = innerTubeExtractor;
                    defaultMediaClock2 = defaultMediaClock;
                    z2 = z;
                } catch (Exception e) {
                    e = e;
                    innerTubeExtractor2 = innerTubeExtractor;
                    defaultMediaClock2 = defaultMediaClock;
                    z2 = z;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    return null;
                }
            } else {
                if (i2 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z2 = innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$12.Z$0;
                defaultMediaClock2 = innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$12.L$6;
                innerTubeExtractor2 = innerTubeExtractor$extractWithDiagnostics$extractWithWatchConfig$12.L$0;
                try {
                    ResultKt.throwOnFailure(objExtractWithCachedConfig);
                } catch (Exception e2) {
                    e = e2;
                    if (z2 && !innerTubeExtractor2.innerTube.hasSapCookieAuth()) {
                        throw e;
                    }
                    if (z2) {
                        ((ArrayList) defaultMediaClock2.rendererClockSource).add(e);
                        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0 = innerTubeExtractor2.logger;
                        String strM = Format$$ExternalSyntheticOutline0.m(e);
                        if (strM == null) {
                            strM = "unknown";
                        }
                        Map mapSingletonMap = Collections.singletonMap("exceptionType", strM);
                        mapSingletonMap.getClass();
                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTubeExtractor", "authenticated watch config unavailable", mapSingletonMap, 4);
                    }
                    return null;
                }
            }
            return (ExtractedStream) objExtractWithCachedConfig;
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    public static boolean hasReadyVideoUrl(PlayerResponse.StreamingData.Format format) {
        String str = format.url;
        return (str == null || N_PARAMETER_REGEX.containsMatchIn(str) || !isAllowedMediaUrl(str)) ? false : true;
    }

    public static boolean isAllowedHlsUrl(String str) {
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
        if (url == null || !Intrinsics.areEqual(url.getProtocol(), URLProtocol.INSTANCE.getHTTPS()) || url.getPort() != 443 || url.getUser() != null || url.getPassword() != null) {
            return false;
        }
        if (Intrinsics.areEqual(url.getHost(), "googlevideo.com") || StringsKt__StringsJVMKt.endsWith(url.getHost(), ".googlevideo.com", false) || Intrinsics.areEqual(url.getHost(), "youtube.com") || StringsKt__StringsJVMKt.endsWith(url.getHost(), ".youtube.com", false)) {
            return StringsKt__StringsJVMKt.startsWith(url.getEncodedPath(), "/manifest/", false) || StringsKt__StringsJVMKt.startsWith(url.getEncodedPath(), "/api/manifest/", false);
        }
        return false;
    }

    public static boolean isAllowedMediaUrl(String str) {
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
        if (url != null && Intrinsics.areEqual(url.getProtocol(), URLProtocol.INSTANCE.getHTTPS()) && url.getPort() == 443) {
            return (Intrinsics.areEqual(url.getHost(), "googlevideo.com") || StringsKt__StringsJVMKt.endsWith(url.getHost(), ".googlevideo.com", false) || Intrinsics.areEqual(url.getHost(), "youtube.com") || StringsKt__StringsJVMKt.endsWith(url.getHost(), ".youtube.com", false)) && Intrinsics.areEqual(url.getEncodedPath(), "/videoplayback") && url.getUser() == null && url.getPassword() == null;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:34:0x0099, B:36:0x00a6, B:40:0x00c4, B:41:0x00cb), top: B:46:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4 A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:34:0x0099, B:36:0x00a6, B:40:0x00c4, B:41:0x00cb), top: B:46:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v10, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v5, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object prewarm$fetchConfig(InnerTubeExtractor innerTubeExtractor, boolean z, ContinuationImpl continuationImpl) throws Throwable {
        InnerTubeExtractor$prewarm$fetchConfig$1 innerTubeExtractor$prewarm$fetchConfig$1;
        MutexImpl mutexImpl;
        Throwable th;
        MutexImpl mutexImpl2;
        boolean z2;
        MutexImpl mutexImpl3;
        ConfigIdentity configIdentity;
        InnerTubeExtractor innerTubeExtractor2;
        if (continuationImpl instanceof InnerTubeExtractor$prewarm$fetchConfig$1) {
            innerTubeExtractor$prewarm$fetchConfig$1 = (InnerTubeExtractor$prewarm$fetchConfig$1) continuationImpl;
            int i = innerTubeExtractor$prewarm$fetchConfig$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                innerTubeExtractor$prewarm$fetchConfig$1.label = i - Integer.MIN_VALUE;
            } else {
                innerTubeExtractor$prewarm$fetchConfig$1 = new InnerTubeExtractor$prewarm$fetchConfig$1(continuationImpl);
            }
        }
        Object obj = innerTubeExtractor$prewarm$fetchConfig$1.result;
        int i2 = innerTubeExtractor$prewarm$fetchConfig$1.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                mutexImpl = innerTubeExtractor.playerConfigFetchMutex;
                innerTubeExtractor$prewarm$fetchConfig$1.L$0 = innerTubeExtractor;
                innerTubeExtractor$prewarm$fetchConfig$1.L$1 = mutexImpl;
                innerTubeExtractor$prewarm$fetchConfig$1.Z$0 = z;
                innerTubeExtractor$prewarm$fetchConfig$1.label = 1;
                if (mutexImpl.lock(innerTubeExtractor$prewarm$fetchConfig$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                boolean z3 = innerTubeExtractor$prewarm$fetchConfig$1.Z$0;
                ConfigIdentity configIdentity2 = innerTubeExtractor$prewarm$fetchConfig$1.L$3;
                innerTubeExtractor2 = innerTubeExtractor$prewarm$fetchConfig$1.L$2;
                ?? r2 = innerTubeExtractor$prewarm$fetchConfig$1.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    z2 = z3;
                    configIdentity = configIdentity2;
                    mutexImpl3 = r2;
                    PlayerConfig playerConfig = (PlayerConfig) obj;
                    if (innerTubeExtractor2.configIdentity(z2).equals(configIdentity)) {
                        throw new CancellationException("InnerTube session changed");
                    }
                    innerTubeExtractor2.playerConfigCache.put(Boolean.valueOf(z2), new CachedPlayerConfig(playerConfig, InstantJvmKt.systemClock.now().toEpochMilliseconds(), configIdentity, z2));
                    mutexImpl = mutexImpl3;
                    PlayerConfig playerConfig2 = playerConfig;
                    mutexImpl.unlock(null);
                    return playerConfig2;
                } catch (Throwable th2) {
                    th = th2;
                    mutexImpl2 = r2;
                    mutexImpl2.unlock(null);
                    throw th;
                }
            }
            z = innerTubeExtractor$prewarm$fetchConfig$1.Z$0;
            ?? r12 = innerTubeExtractor$prewarm$fetchConfig$1.L$1;
            InnerTubeExtractor innerTubeExtractor3 = innerTubeExtractor$prewarm$fetchConfig$1.L$0;
            ResultKt.throwOnFailure(obj);
            mutexImpl = r12;
            innerTubeExtractor = innerTubeExtractor3;
            CachedPlayerConfig cachedPlayerConfigLocked = innerTubeExtractor.getCachedPlayerConfigLocked(InstantJvmKt.systemClock.now().toEpochMilliseconds(), z);
            if (cachedPlayerConfigLocked != null && (playerConfig2 = cachedPlayerConfigLocked.config) != null) {
                mutexImpl.unlock(null);
                return playerConfig2;
            }
            ConfigIdentity configIdentity3 = innerTubeExtractor.configIdentity(z);
            FileLock fileLock = innerTubeExtractor.configParser;
            innerTubeExtractor$prewarm$fetchConfig$1.L$0 = null;
            innerTubeExtractor$prewarm$fetchConfig$1.L$1 = mutexImpl;
            innerTubeExtractor$prewarm$fetchConfig$1.L$2 = innerTubeExtractor;
            innerTubeExtractor$prewarm$fetchConfig$1.L$3 = configIdentity3;
            innerTubeExtractor$prewarm$fetchConfig$1.Z$0 = z;
            innerTubeExtractor$prewarm$fetchConfig$1.label = 2;
            Object objFetchConfig = fileLock.fetchConfig("dQw4w9WgXcQ", z, innerTubeExtractor$prewarm$fetchConfig$1);
            if (objFetchConfig != coroutineSingletons) {
                z2 = z;
                mutexImpl3 = mutexImpl;
                obj = objFetchConfig;
                configIdentity = configIdentity3;
                innerTubeExtractor2 = innerTubeExtractor;
                PlayerConfig playerConfig3 = (PlayerConfig) obj;
                if (innerTubeExtractor2.configIdentity(z2).equals(configIdentity)) {
                }
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            th = th3;
            mutexImpl2 = mutexImpl;
            mutexImpl2.unlock(null);
            throw th;
        }
    }

    public static void throwExtractionFailure(ContentHints contentHints, DefaultMediaClock defaultMediaClock) {
        if (!defaultMediaClock.isUsingStandaloneClock) {
            StreamResolveException.Reason reasonClassifyPlayabilityFailures = EntryPoints.classifyPlayabilityFailures((ArrayList) defaultMediaClock.listener);
            if (reasonClassifyPlayabilityFailures != null) {
                throw new StreamResolveException(reasonClassifyPlayabilityFailures, WhenMappings.$EnumSwitchMapping$0[reasonClassifyPlayabilityFailures.ordinal()] == 1 ? "This track is age-restricted." : "This track is unavailable.", null, defaultMediaClock.snapshot());
            }
            Throwable th = (Throwable) CollectionsKt.lastOrNull((ArrayList) defaultMediaClock.rendererClockSource);
            if (th != null) {
                throw new StreamResolveException(StreamResolveException.Reason.NETWORK, "Unable to fetch stream data from YouTube.", th, defaultMediaClock.snapshot());
            }
        }
        throw new StreamResolveException(Intrinsics.areEqual(contentHints.isExplicit, Boolean.TRUE) ? StreamResolveException.Reason.EXPLICIT_UNSUPPORTED : StreamResolveException.Reason.NO_PLAYABLE_STREAM, "No playable stream found for this track.", null, defaultMediaClock.snapshot());
    }

    public static PlaybackTrackingData toPlaybackTrackingData(PlayerResponse.PlaybackTracking playbackTracking, String str) {
        PlayerResponse.PlaybackTracking.VideostatsUrl videostatsUrl;
        PlayerResponse.PlaybackTracking.VideostatsUrl videostatsUrl2;
        return new PlaybackTrackingData(str, (playbackTracking == null || (videostatsUrl2 = playbackTracking.videostatsPlaybackUrl) == null) ? null : videostatsUrl2.baseUrl, (playbackTracking == null || (videostatsUrl = playbackTracking.videostatsWatchtimeUrl) == null) ? null : videostatsUrl.baseUrl, playbackTracking != null ? playbackTracking.videostatsScheduledFlushWalltimeSeconds : null, playbackTracking != null ? playbackTracking.videostatsDefaultFlushIntervalSeconds : null, InstantJvmKt.systemClock.now().toEpochMilliseconds());
    }

    public static String withPoToken(String str, String str2) {
        if (str2 == null || StringsKt.isBlank(str2)) {
            return str;
        }
        if (StringsKt.contains(str, "&pot=", false) || StringsKt.contains(str, "?pot=", false)) {
            return str;
        }
        int iIndexOf$default = StringsKt.indexOf$default(str, '#', 0, 6);
        Integer numValueOf = Integer.valueOf(iIndexOf$default);
        if (iIndexOf$default < 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : str.length();
        int iIndexOf$default2 = StringsKt.indexOf$default(str, '?', 0, 6);
        String str3 = (iIndexOf$default2 < 0 || iIndexOf$default2 >= iIntValue) ? "?" : "&";
        StringBuilder sb = new StringBuilder(str2.length() + str.length() + 6);
        sb.append((CharSequence) str, 0, iIntValue);
        sb.append(str3);
        sb.append("pot=");
        StringBuilder sb2 = new StringBuilder(str2.length());
        for (byte b : StringsKt__StringsJVMKt.encodeToByteArray(str2)) {
            int i = b & 255;
            if ((48 > i || i >= 58) && ((65 > i || i >= 91) && !((97 <= i && i < 123) || i == 45 || i == 46 || i == 95 || i == 126))) {
                sb2.append('%');
                sb2.append("0123456789ABCDEF".charAt(i >>> 4));
                sb2.append("0123456789ABCDEF".charAt(b & 15));
            } else {
                sb2.append((char) i);
            }
        }
        sb.append(sb2.toString());
        sb.append((CharSequence) str, iIntValue, str.length());
        return sb.toString();
    }

    public static void withResponseMetadata(ExtractedStream extractedStream, PlayerResponse playerResponse) {
        PlayerResponse.PlayerConfig.AudioConfig audioConfig;
        PlayerResponse.PlayerConfig playerConfig = playerResponse.playerConfig;
        ExtractedMediaMetadata extractedMediaMetadata = null;
        extractedStream.perceptualLoudnessDb = (playerConfig == null || (audioConfig = playerConfig.audioConfig) == null) ? null : audioConfig.perceptualLoudnessDb;
        PlayerResponse.VideoDetails videoDetails = playerResponse.videoDetails;
        if (videoDetails != null) {
            String str = videoDetails.title;
            String str2 = videoDetails.author;
            String str3 = videoDetails.channelId;
            String str4 = videoDetails.lengthSeconds;
            Long longOrNull = str4 != null ? StringsKt__StringsJVMKt.toLongOrNull(10, str4) : null;
            String str5 = videoDetails.musicVideoType;
            String str6 = videoDetails.viewCount;
            Thumbnails thumbnails = videoDetails.thumbnail;
            List list = thumbnails != null ? thumbnails.thumbnails : null;
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            extractedMediaMetadata = new ExtractedMediaMetadata(str, str2, str3, longOrNull, str5, str6, list, Intrinsics.areEqual(videoDetails.isLiveContent, Boolean.TRUE));
        }
        extractedStream.mediaMetadata = extractedMediaMetadata;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LinkedHashMap buildHeaders(String str, String str2, String str3, boolean z) {
        String str4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zAreEqual = Intrinsics.areEqual(str, "ANDROID_VR");
        InnerTube innerTube = this.innerTube;
        if (!zAreEqual && !Intrinsics.areEqual(str, "VISIONOS") && !Intrinsics.areEqual(str, "TVHTML5_SIMPLY")) {
            linkedHashMap.put(HttpHeaders.UserAgent, str2);
            linkedHashMap.put(HttpHeaders.Accept, "*/*");
            linkedHashMap.put(HttpHeaders.AcceptLanguage, ((InnerTube.SessionSnapshot) innerTube.session.get()).locale.acceptLanguageHeader$com_github_MetrolistGroup_innertubex());
            switch (str.hashCode()) {
                case -1613591039:
                    if (str.equals("WEB_CREATOR")) {
                        linkedHashMap.put(HttpHeaders.Referrer, "https://studio.youtube.com/");
                        linkedHashMap.put(HttpHeaders.Origin, "https://studio.youtube.com");
                        break;
                    }
                    break;
                case -1391556002:
                    if (str.equals("WEB_REMIX")) {
                        linkedHashMap.put(HttpHeaders.Referrer, "https://music.youtube.com/");
                        linkedHashMap.put(HttpHeaders.Origin, "https://music.youtube.com");
                        break;
                    }
                    break;
                case 85812:
                    if (str.equals("WEB")) {
                        linkedHashMap.put(HttpHeaders.Referrer, "https://www.youtube.com/");
                        linkedHashMap.put(HttpHeaders.Origin, "https://www.youtube.com");
                        break;
                    }
                    break;
                case 2379719:
                    if (str.equals("MWEB")) {
                        linkedHashMap.put(HttpHeaders.Referrer, "https://m.youtube.com/");
                        linkedHashMap.put(HttpHeaders.Origin, "https://m.youtube.com");
                        break;
                    }
                    break;
                case 1181560619:
                    if (str.equals("WEB_EMBEDDED_PLAYER")) {
                    }
                    break;
            }
        }
        if (z && str3 != null && isAllowedMediaUrl(str3) && (str4 = innerTube.sessionSnapshot().cookie) != null) {
            if (StringsKt.isBlank(str4)) {
                str4 = null;
            }
            if (str4 != null) {
                linkedHashMap.put(HttpHeaders.Cookie, str4);
            }
        }
        return linkedHashMap;
    }

    public final ConfigIdentity configIdentity(boolean z) {
        InnerTube.SessionSnapshot sessionSnapshot = this.innerTube.sessionSnapshot();
        YouTubeLocale youTubeLocale = sessionSnapshot.locale;
        String str = sessionSnapshot.cookie;
        if (!z) {
            str = null;
        }
        return new ConfigIdentity(youTubeLocale, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object extract(String str, ContentHints contentHints, Set set, AudioQuality audioQuality, String str2, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        DefaultMediaClock defaultMediaClock;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object objCoroutineScope = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objCoroutineScope);
                long epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                DefaultMediaClock defaultMediaClock2 = new DefaultMediaClock(contentHints.playbackClientOverrideId != null ? 1 : MAX_PLAYER_REQUESTS_PER_EXTRACTION);
                try {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(contentHints, str, set, audioQuality, str2, epochMilliseconds, defaultMediaClock2, null);
                    anonymousClass1.L$5 = defaultMediaClock2;
                    anonymousClass1.label = 1;
                    objCoroutineScope = AwaitKt.coroutineScope(anonymousClass2, anonymousClass1);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objCoroutineScope == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    defaultMediaClock = defaultMediaClock2;
                } catch (StreamResolveException e) {
                    e = e;
                    defaultMediaClock = defaultMediaClock2;
                    if (e.diagnostics == null) {
                        throw e;
                    }
                    throw new StreamResolveException(e.reason, "Unable to resolve stream data.", e, defaultMediaClock.snapshot());
                } catch (Exception e2) {
                    e = e2;
                    defaultMediaClock = defaultMediaClock2;
                    throw new StreamResolveException(StreamResolveException.Reason.NETWORK, "Unable to fetch stream data from YouTube.", e, defaultMediaClock.snapshot());
                }
            } else {
                if (i2 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                defaultMediaClock = anonymousClass1.L$5;
                try {
                    ResultKt.throwOnFailure(objCoroutineScope);
                } catch (StreamResolveException e3) {
                    e = e3;
                    if (e.diagnostics == null) {
                    }
                } catch (Exception e4) {
                    e = e4;
                    throw new StreamResolveException(StreamResolveException.Reason.NETWORK, "Unable to fetch stream data from YouTube.", e, defaultMediaClock.snapshot());
                }
            }
            return (ExtractedStream) objCoroutineScope;
        } catch (CancellationException e5) {
            throw e5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0276 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03b7 A[Catch: all -> 0x0332, TryCatch #0 {all -> 0x0332, blocks: (B:74:0x03a9, B:76:0x03b7, B:78:0x03f5, B:79:0x03fc, B:57:0x031e, B:59:0x032a, B:63:0x0338, B:68:0x034c, B:70:0x035e), top: B:93:0x031e }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03f5 A[Catch: all -> 0x0332, TryCatch #0 {all -> 0x0332, blocks: (B:74:0x03a9, B:76:0x03b7, B:78:0x03f5, B:79:0x03fc, B:57:0x031e, B:59:0x032a, B:63:0x0338, B:68:0x034c, B:70:0x035e), top: B:93:0x031e }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x04a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v12, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r10v13, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object extractWithCachedConfig(String str, ContentHints contentHints, Set set, String str2, boolean z, long j, AudioQuality audioQuality, DefaultMediaClock defaultMediaClock, Deferred deferred, ContinuationImpl continuationImpl) throws Throwable {
        C01191 c01191;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0;
        DefaultMediaClock defaultMediaClock2;
        Deferred deferred2;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        LinkedHashMap linkedHashMap;
        long j2;
        AudioQuality audioQuality2;
        ContentHints contentHints2;
        Set set2;
        String str3;
        boolean z2;
        String str4;
        long j3;
        String str5;
        Object obj2;
        CoroutineSingletons coroutineSingletons2;
        Deferred deferred3;
        ContentHints contentHints3;
        DefaultMediaClock defaultMediaClock3;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline02;
        long j4;
        boolean z3;
        Set set3;
        String str6;
        String str7;
        long j5;
        AudioQuality audioQuality3;
        CachedPlayerConfig cachedPlayerConfig;
        String str8;
        AudioQuality audioQuality4;
        boolean z4;
        long j6;
        CachedPlayerConfig cachedPlayerConfig2;
        DefaultMediaClock defaultMediaClock4;
        Deferred deferred4;
        long j7;
        Object obj3;
        String str9;
        Set set4;
        ContentHints contentHints4;
        long j8;
        Object obj4;
        CoroutineSingletons coroutineSingletons3;
        Ref$BooleanRef ref$BooleanRef;
        MutexImpl mutexImpl;
        long j9;
        CoroutineSingletons coroutineSingletons4;
        CachedPlayerConfig cachedPlayerConfig3;
        long j10;
        ExtractedStream extractedStream;
        long j11;
        Path.Companion companion;
        CoroutineSingletons coroutineSingletons5;
        CachedPlayerConfig cachedPlayerConfig4;
        long j12;
        Set set5;
        boolean z5;
        CoroutineSingletons coroutineSingletons6;
        Set set6;
        long j13;
        boolean z6;
        InnerTubeExtractor innerTubeExtractor;
        Object obj5;
        ConfigIdentity configIdentity;
        ?? r10;
        InnerTubeExtractor innerTubeExtractor2 = this;
        LinkedHashMap linkedHashMap2 = innerTubeExtractor2.playerConfigCache;
        if (continuationImpl instanceof C01191) {
            c01191 = (C01191) continuationImpl;
            int i = c01191.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01191.label = i - Integer.MIN_VALUE;
            } else {
                c01191 = innerTubeExtractor2.new C01191(continuationImpl);
            }
        }
        C01191 c011912 = c01191;
        Object obj6 = c011912.result;
        int i2 = c011912.label;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline03 = innerTubeExtractor2.logger;
        CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline03;
            ResultKt.throwOnFailure(obj6);
            long epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds();
            c011912.L$0 = str;
            c011912.L$1 = contentHints;
            c011912.L$2 = set;
            c011912.L$3 = str2;
            c011912.L$4 = audioQuality;
            c011912.L$5 = defaultMediaClock;
            c011912.L$6 = deferred;
            c011912.Z$0 = z;
            c011912.J$0 = j;
            c011912.J$1 = epochMilliseconds;
            c011912.label = 1;
            Object cachedPlayerConfig5 = innerTubeExtractor2.getCachedPlayerConfig(z, epochMilliseconds, c011912);
            if (cachedPlayerConfig5 == coroutineSingletons7) {
                return coroutineSingletons7;
            }
            defaultMediaClock2 = defaultMediaClock;
            deferred2 = deferred;
            obj = cachedPlayerConfig5;
            coroutineSingletons = coroutineSingletons7;
            linkedHashMap = linkedHashMap2;
            j2 = epochMilliseconds;
            audioQuality2 = audioQuality;
            contentHints2 = contentHints;
            set2 = set;
            str3 = str;
            z2 = z;
            str4 = str2;
            j3 = j;
        } else if (i2 == 1) {
            pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline03;
            long j14 = c011912.J$1;
            long j15 = c011912.J$0;
            boolean z7 = c011912.Z$0;
            Deferred deferred5 = c011912.L$6;
            defaultMediaClock2 = c011912.L$5;
            audioQuality2 = c011912.L$4;
            String str10 = c011912.L$3;
            Set set7 = c011912.L$2;
            ContentHints contentHints5 = c011912.L$1;
            str3 = c011912.L$0;
            ResultKt.throwOnFailure(obj6);
            obj = obj6;
            coroutineSingletons = coroutineSingletons7;
            linkedHashMap = linkedHashMap2;
            contentHints2 = contentHints5;
            j2 = j14;
            str4 = str10;
            set2 = set7;
            deferred2 = deferred5;
            j3 = j15;
            z2 = z7;
        } else if (i2 == 2) {
            long j16 = c011912.J$1;
            long j17 = c011912.J$0;
            boolean z8 = c011912.Z$0;
            CachedPlayerConfig cachedPlayerConfig6 = c011912.L$8;
            deferred4 = c011912.L$6;
            defaultMediaClock4 = c011912.L$5;
            AudioQuality audioQuality5 = c011912.L$4;
            z4 = z8;
            String str11 = c011912.L$3;
            Set set8 = c011912.L$2;
            ContentHints contentHints6 = c011912.L$1;
            str8 = c011912.L$0;
            ResultKt.throwOnFailure(obj6);
            j6 = j16;
            cachedPlayerConfig2 = cachedPlayerConfig6;
            linkedHashMap = linkedHashMap2;
            pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline03;
            set4 = set8;
            contentHints4 = contentHints6;
            obj2 = "authenticated";
            str7 = "InnerTubeExtractor";
            audioQuality4 = audioQuality5;
            coroutineSingletons2 = coroutineSingletons7;
            j7 = j17;
            str9 = str11;
            obj3 = obj6;
            String str12 = str8;
            boolean z9 = z4;
            extractedStream = (ExtractedStream) obj3;
            if (extractedStream == null) {
                return extractedStream;
            }
            Map mapSingletonMap = Collections.singletonMap(obj2, String.valueOf(z9));
            mapSingletonMap.getClass();
            EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, str7, "watch page cache unusable", mapSingletonMap, 4);
            str6 = str9;
            defaultMediaClock3 = defaultMediaClock4;
            str5 = str12;
            deferred3 = deferred4;
            j4 = j7;
            z3 = z9;
            contentHints3 = contentHints4;
            set3 = set4;
            j5 = j6;
            cachedPlayerConfig = cachedPlayerConfig2;
            audioQuality3 = audioQuality4;
            j8 = j4;
            obj4 = obj2;
            coroutineSingletons3 = coroutineSingletons2;
            long epochMilliseconds2 = InstantJvmKt.systemClock.now().toEpochMilliseconds();
            ref$BooleanRef = new Ref$BooleanRef();
            c011912.L$0 = str5;
            c011912.L$1 = contentHints3;
            c011912.L$2 = set3;
            c011912.L$3 = str6;
            c011912.L$4 = audioQuality3;
            c011912.L$5 = defaultMediaClock3;
            c011912.L$6 = deferred3;
            c011912.L$8 = cachedPlayerConfig;
            c011912.L$9 = ref$BooleanRef;
            mutexImpl = innerTubeExtractor2.playerConfigFetchMutex;
            c011912.L$10 = mutexImpl;
            c011912.Z$0 = z3;
            c011912.J$0 = j8;
            c011912.J$1 = j5;
            long j18 = j5;
            c011912.J$2 = epochMilliseconds2;
            c011912.label = 3;
            if (mutexImpl.lock(c011912) != coroutineSingletons3) {
                return coroutineSingletons3;
            }
            j9 = epochMilliseconds2;
            coroutineSingletons4 = coroutineSingletons3;
            cachedPlayerConfig3 = cachedPlayerConfig;
            j10 = j18;
            if (cachedPlayerConfig3 == null) {
            }
            if (((AtomicInteger) ((NavDeepLinkRequest) defaultMediaClock3.standaloneClock).mimeType).get() > 0) {
            }
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Set set9 = c011912.L$2;
                    ResultKt.throwOnFailure(obj6);
                    return obj6;
                }
                long j19 = c011912.J$2;
                long j20 = c011912.J$1;
                long j21 = c011912.J$0;
                boolean z10 = c011912.Z$0;
                ConfigIdentity configIdentity2 = c011912.L$12;
                InnerTubeExtractor innerTubeExtractor3 = c011912.L$11;
                r10 = c011912.L$10;
                Ref$BooleanRef ref$BooleanRef2 = c011912.L$9;
                Deferred deferred6 = c011912.L$6;
                DefaultMediaClock defaultMediaClock5 = c011912.L$5;
                AudioQuality audioQuality6 = c011912.L$4;
                String str13 = c011912.L$3;
                set6 = c011912.L$2;
                ContentHints contentHints7 = c011912.L$1;
                String str14 = c011912.L$0;
                try {
                    ResultKt.throwOnFailure(obj6);
                    j11 = j20;
                    j13 = j19;
                    obj4 = "authenticated";
                    innerTubeExtractor = innerTubeExtractor3;
                    pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline03;
                    deferred3 = deferred6;
                    str6 = str13;
                    contentHints3 = contentHints7;
                    str5 = str14;
                    obj5 = obj6;
                    configIdentity = configIdentity2;
                    str7 = "InnerTubeExtractor";
                    z6 = z10;
                    ref$BooleanRef = ref$BooleanRef2;
                    mutexImpl = r10;
                    j8 = j21;
                    coroutineSingletons6 = coroutineSingletons7;
                    defaultMediaClock3 = defaultMediaClock5;
                    audioQuality3 = audioQuality6;
                    PlayerConfig playerConfig = (PlayerConfig) obj5;
                    coroutineSingletons5 = coroutineSingletons6;
                    if (innerTubeExtractor.configIdentity(z6).equals(configIdentity)) {
                        throw new CancellationException("InnerTube session changed");
                    }
                    ref$BooleanRef.element = true;
                    Path.Companion companion2 = InstantJvmKt.systemClock;
                    boolean z11 = z6;
                    cachedPlayerConfig4 = new CachedPlayerConfig(playerConfig, companion2.now().toEpochMilliseconds(), configIdentity, z11);
                    z3 = z11;
                    innerTubeExtractor.playerConfigCache.put(Boolean.valueOf(z3), cachedPlayerConfig4);
                    set5 = set6;
                    companion = companion2;
                    z5 = true;
                    j12 = j13;
                    String str15 = str5;
                    String str16 = str6;
                    MutexImpl mutexImpl2 = mutexImpl;
                    Ref$BooleanRef ref$BooleanRef3 = ref$BooleanRef;
                    DefaultMediaClock defaultMediaClock6 = defaultMediaClock3;
                    Deferred deferred7 = deferred3;
                    long j22 = j8;
                    AudioQuality audioQuality7 = audioQuality3;
                    long j23 = j11;
                    boolean z12 = cachedPlayerConfig4.usedLoginCookies;
                    mutexImpl2.unlock(null);
                    defaultMediaClock6.standaloneClockIsStarted = (!defaultMediaClock6.standaloneClockIsStarted || z12) ? z5 : false;
                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str7, "watch page config ready", MapsKt__MapsKt.mapOf(new Pair("fetched", String.valueOf(ref$BooleanRef3.element)), new Pair(obj4, String.valueOf(z12)), new Pair("elapsedMs", String.valueOf(companion.now().toEpochMilliseconds() - j12))), 4);
                    PlayerConfig playerConfig2 = cachedPlayerConfig4.config;
                    c011912.L$0 = null;
                    c011912.L$1 = null;
                    c011912.L$2 = null;
                    c011912.L$3 = null;
                    c011912.L$4 = null;
                    c011912.L$5 = null;
                    c011912.L$6 = null;
                    c011912.L$8 = null;
                    c011912.L$9 = null;
                    c011912.L$10 = null;
                    c011912.L$11 = null;
                    c011912.L$12 = null;
                    c011912.Z$0 = z3;
                    c011912.J$0 = j22;
                    c011912.J$1 = j23;
                    c011912.J$2 = j12;
                    c011912.label = 5;
                    CoroutineSingletons coroutineSingletons8 = coroutineSingletons5;
                    Object objExtractWithConfig$default = extractWithConfig$default(this, str15, contentHints3, set5, str16, playerConfig2, j22, false, audioQuality7, defaultMediaClock6, deferred7, c011912, 64);
                    return objExtractWithConfig$default != coroutineSingletons8 ? coroutineSingletons8 : objExtractWithConfig$default;
                } catch (Throwable th) {
                    th = th;
                    r10.unlock(null);
                    throw th;
                }
            }
            long j24 = c011912.J$2;
            long j25 = c011912.J$1;
            long j26 = c011912.J$0;
            boolean z13 = c011912.Z$0;
            ?? r102 = c011912.L$10;
            Ref$BooleanRef ref$BooleanRef4 = c011912.L$9;
            CachedPlayerConfig cachedPlayerConfig7 = c011912.L$8;
            Deferred deferred8 = c011912.L$6;
            DefaultMediaClock defaultMediaClock7 = c011912.L$5;
            AudioQuality audioQuality8 = c011912.L$4;
            String str17 = c011912.L$3;
            Set set10 = c011912.L$2;
            ContentHints contentHints8 = c011912.L$1;
            String str18 = c011912.L$0;
            ResultKt.throwOnFailure(obj6);
            j9 = j24;
            j10 = j25;
            obj4 = "authenticated";
            coroutineSingletons4 = coroutineSingletons7;
            linkedHashMap = linkedHashMap2;
            pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline03;
            defaultMediaClock3 = defaultMediaClock7;
            audioQuality3 = audioQuality8;
            str6 = str17;
            str5 = str18;
            ref$BooleanRef = ref$BooleanRef4;
            str7 = "InnerTubeExtractor";
            cachedPlayerConfig3 = cachedPlayerConfig7;
            deferred3 = deferred8;
            mutexImpl = r102;
            j8 = j26;
            z3 = z13;
            set3 = set10;
            contentHints3 = contentHints8;
            if (cachedPlayerConfig3 == null) {
                j11 = j10;
                try {
                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                    if (linkedHashMap3.get(Boolean.valueOf(z3)) == cachedPlayerConfig3) {
                        linkedHashMap3.remove(Boolean.valueOf(z3));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r10 = mutexImpl;
                    r10.unlock(null);
                    throw th;
                }
            } else {
                j11 = j10;
            }
            if (((AtomicInteger) ((NavDeepLinkRequest) defaultMediaClock3.standaloneClock).mimeType).get() > 0) {
                mutexImpl.unlock(null);
                return null;
            }
            Path.Companion companion3 = InstantJvmKt.systemClock;
            companion = companion3;
            CachedPlayerConfig cachedPlayerConfigLocked = innerTubeExtractor2.getCachedPlayerConfigLocked(companion3.now().toEpochMilliseconds(), z3);
            if (cachedPlayerConfigLocked == null) {
                ConfigIdentity configIdentity3 = innerTubeExtractor2.configIdentity(z3);
                FileLock fileLock = innerTubeExtractor2.configParser;
                c011912.L$0 = str5;
                c011912.L$1 = contentHints3;
                c011912.L$2 = set3;
                c011912.L$3 = str6;
                c011912.L$4 = audioQuality3;
                c011912.L$5 = defaultMediaClock3;
                c011912.L$6 = deferred3;
                c011912.L$8 = null;
                c011912.L$9 = ref$BooleanRef;
                c011912.L$10 = mutexImpl;
                c011912.L$11 = innerTubeExtractor2;
                c011912.L$12 = configIdentity3;
                c011912.Z$0 = z3;
                c011912.J$0 = j8;
                long j27 = j11;
                c011912.J$1 = j27;
                j11 = j27;
                long j28 = j9;
                c011912.J$2 = j28;
                c011912.label = 4;
                Object objFetchConfig = fileLock.fetchConfig(str5, z3, c011912);
                coroutineSingletons6 = coroutineSingletons4;
                if (objFetchConfig == coroutineSingletons6) {
                    return coroutineSingletons6;
                }
                set6 = set3;
                j13 = j28;
                z6 = z3;
                innerTubeExtractor = this;
                obj5 = objFetchConfig;
                configIdentity = configIdentity3;
                PlayerConfig playerConfig3 = (PlayerConfig) obj5;
                coroutineSingletons5 = coroutineSingletons6;
                if (innerTubeExtractor.configIdentity(z6).equals(configIdentity)) {
                }
            } else {
                coroutineSingletons5 = coroutineSingletons4;
                cachedPlayerConfig4 = cachedPlayerConfigLocked;
                j12 = j9;
                set5 = set3;
                z5 = true;
                String str152 = str5;
                String str162 = str6;
                MutexImpl mutexImpl22 = mutexImpl;
                Ref$BooleanRef ref$BooleanRef32 = ref$BooleanRef;
                DefaultMediaClock defaultMediaClock62 = defaultMediaClock3;
                Deferred deferred72 = deferred3;
                long j222 = j8;
                AudioQuality audioQuality72 = audioQuality3;
                long j232 = j11;
                boolean z122 = cachedPlayerConfig4.usedLoginCookies;
                mutexImpl22.unlock(null);
                defaultMediaClock62.standaloneClockIsStarted = (!defaultMediaClock62.standaloneClockIsStarted || z122) ? z5 : false;
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str7, "watch page config ready", MapsKt__MapsKt.mapOf(new Pair("fetched", String.valueOf(ref$BooleanRef32.element)), new Pair(obj4, String.valueOf(z122)), new Pair("elapsedMs", String.valueOf(companion.now().toEpochMilliseconds() - j12))), 4);
                PlayerConfig playerConfig22 = cachedPlayerConfig4.config;
                c011912.L$0 = null;
                c011912.L$1 = null;
                c011912.L$2 = null;
                c011912.L$3 = null;
                c011912.L$4 = null;
                c011912.L$5 = null;
                c011912.L$6 = null;
                c011912.L$8 = null;
                c011912.L$9 = null;
                c011912.L$10 = null;
                c011912.L$11 = null;
                c011912.L$12 = null;
                c011912.Z$0 = z3;
                c011912.J$0 = j222;
                c011912.J$1 = j232;
                c011912.J$2 = j12;
                c011912.label = 5;
                CoroutineSingletons coroutineSingletons82 = coroutineSingletons5;
                Object objExtractWithConfig$default2 = extractWithConfig$default(this, str152, contentHints3, set5, str162, playerConfig22, j222, false, audioQuality72, defaultMediaClock62, deferred72, c011912, 64);
                if (objExtractWithConfig$default2 != coroutineSingletons82) {
                }
            }
        }
        CachedPlayerConfig cachedPlayerConfig8 = (CachedPlayerConfig) obj;
        if (cachedPlayerConfig8 != null) {
            Set set11 = set2;
            boolean z14 = cachedPlayerConfig8.usedLoginCookies;
            defaultMediaClock2.standaloneClockIsStarted = defaultMediaClock2.standaloneClockIsStarted || z14;
            long j29 = j2;
            long j30 = j29 - cachedPlayerConfig8.cachedAtMs;
            Map mapMapOf = MapsKt__MapsKt.mapOf(new Pair("authenticated", String.valueOf(z14)), new Pair("ageMs", String.valueOf(j30)));
            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline04 = pathKt$$ExternalSyntheticBUOutline0;
            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline04, "InnerTubeExtractor", "watch page cache hit", mapMapOf, 4);
            PlayerConfig playerConfig4 = cachedPlayerConfig8.config;
            c011912.L$0 = str3;
            c011912.L$1 = contentHints2;
            c011912.L$2 = set11;
            c011912.L$3 = str4;
            c011912.L$4 = audioQuality2;
            c011912.L$5 = defaultMediaClock2;
            c011912.L$6 = deferred2;
            c011912.L$8 = cachedPlayerConfig8;
            c011912.Z$0 = z2;
            c011912.J$0 = j3;
            str7 = "InnerTubeExtractor";
            c011912.J$1 = j29;
            c011912.J$2 = j30;
            c011912.label = 2;
            str8 = str3;
            audioQuality4 = audioQuality2;
            Deferred deferred9 = deferred2;
            z4 = z2;
            pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline04;
            j6 = j29;
            obj2 = "authenticated";
            coroutineSingletons2 = coroutineSingletons;
            innerTubeExtractor2 = this;
            cachedPlayerConfig2 = cachedPlayerConfig8;
            Object objExtractWithConfig$default3 = extractWithConfig$default(innerTubeExtractor2, str8, contentHints2, set11, str4, playerConfig4, j3, false, audioQuality4, defaultMediaClock2, deferred9, c011912, 64);
            if (objExtractWithConfig$default3 == coroutineSingletons2) {
                return coroutineSingletons2;
            }
            defaultMediaClock4 = defaultMediaClock2;
            deferred4 = deferred9;
            j7 = j3;
            obj3 = objExtractWithConfig$default3;
            str9 = str4;
            set4 = set11;
            contentHints4 = contentHints2;
            String str122 = str8;
            boolean z92 = z4;
            extractedStream = (ExtractedStream) obj3;
            if (extractedStream == null) {
            }
        } else {
            boolean z15 = z2;
            long j31 = j2;
            innerTubeExtractor2 = this;
            str5 = str3;
            obj2 = "authenticated";
            AudioQuality audioQuality9 = audioQuality2;
            coroutineSingletons2 = coroutineSingletons;
            deferred3 = deferred2;
            contentHints3 = contentHints2;
            defaultMediaClock3 = defaultMediaClock2;
            pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline0;
            j4 = j3;
            z3 = z15;
            set3 = set2;
            str6 = str4;
            str7 = "InnerTubeExtractor";
            j5 = j31;
            audioQuality3 = audioQuality9;
            cachedPlayerConfig = cachedPlayerConfig8;
            j8 = j4;
            obj4 = obj2;
            coroutineSingletons3 = coroutineSingletons2;
            long epochMilliseconds22 = InstantJvmKt.systemClock.now().toEpochMilliseconds();
            ref$BooleanRef = new Ref$BooleanRef();
            c011912.L$0 = str5;
            c011912.L$1 = contentHints3;
            c011912.L$2 = set3;
            c011912.L$3 = str6;
            c011912.L$4 = audioQuality3;
            c011912.L$5 = defaultMediaClock3;
            c011912.L$6 = deferred3;
            c011912.L$8 = cachedPlayerConfig;
            c011912.L$9 = ref$BooleanRef;
            mutexImpl = innerTubeExtractor2.playerConfigFetchMutex;
            c011912.L$10 = mutexImpl;
            c011912.Z$0 = z3;
            c011912.J$0 = j8;
            c011912.J$1 = j5;
            long j182 = j5;
            c011912.J$2 = epochMilliseconds22;
            c011912.label = 3;
            if (mutexImpl.lock(c011912) != coroutineSingletons3) {
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:(1:653)|143|144|649|145|146|147|153|(1:155)(1:156)|157|(4:159|(1:163)|164|655)(17:166|(1:174)(3:168|(1:171)|(1:173)(0))|175|(1:183)|182|184|(1:186)(1:187)|(1:189)(1:190)|(1:192)(1:193)|(1:198)(1:197)|(1:203)(1:202)|(1:205)(1:206)|(1:208)(1:209)|(1:211)(1:212)|(1:214)(1:215)|216|217)) */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0a51, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0a52, code lost:
    
        r3 = r138;
        r9 = r141;
        r15 = r146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0a5e, code lost:
    
        r0 = kotlin.ResultKt.createFailure(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:236:0x0c41, B:238:0x0c47], limit reached: 719 */
    /* JADX WARN: Path cross not found for [B:307:0x0e18, B:314:0x0e29], limit reached: 719 */
    /* JADX WARN: Path cross not found for [B:314:0x0e29, B:307:0x0e18], limit reached: 719 */
    /* JADX WARN: Path cross not found for [B:319:0x0e41, B:414:0x1294], limit reached: 719 */
    /* JADX WARN: Path cross not found for [B:414:0x1294, B:319:0x0e41], limit reached: 719 */
    /* JADX WARN: Removed duplicated region for block: B:121:0x095e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0982  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x09e9  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0a08  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0a21  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0a24 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0a67  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0a69  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0a70  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0abf  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0ae6  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0d69  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0daf  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0df6  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0dfd  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0e00  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0e07  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0e18  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0e3b  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0e3e  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0e41 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x100e  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x10f7  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x112e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x11a9  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x11b5  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x11e2  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x11e7  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x11eb  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x11f0  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x11f4  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x1207  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x120b  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x1216  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x121a  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x1223  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x1227  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x1230  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x129f  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x1428  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x14ec  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x1513  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x1543  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x156a  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x156f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x16b3  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x16dd  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x1704  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x1709  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x17a7  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x1807  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x19af  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x1a0a  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x1a16  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x1a41  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x1a46  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x1a4a  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x1a4f  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x1a53  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x1a66  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x1a6a  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x1a75  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x1a79  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x1a82  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x1a86  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x1a8f  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x1b0d  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x1b28 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:627:0x1b88  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x1b8b  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x1bcc  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x1be5 A[LOOP:15: B:633:0x1bdf->B:635:0x1be5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:638:0x1c07  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x1c31 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:645:0x1c33  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x0a0c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:663:0x12d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:693:0x1480 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:720:0x1b21 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Type inference failed for: r0v271, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v66, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v110, types: [boolean] */
    /* JADX WARN: Type inference failed for: r26v12 */
    /* JADX WARN: Type inference failed for: r26v13 */
    /* JADX WARN: Type inference failed for: r26v14, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:356:0x0fc7 -> B:54:0x06e4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:376:0x1132 -> B:54:0x06e4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:553:0x1944 -> B:554:0x195d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object extractWithConfig(String str, ContentHints contentHints, Set set, String str2, PlayerConfig playerConfig, long j, boolean z, AudioQuality audioQuality, DefaultMediaClock defaultMediaClock, Deferred deferred, ContinuationImpl continuationImpl) throws IOException {
        C01201 c01201;
        boolean z2;
        Regex regex;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0;
        Object obj;
        YouTubeCipherService youTubeCipherService;
        String str3;
        Object obj2;
        Object obj3;
        Object obj4;
        CoroutineSingletons coroutineSingletons;
        String str4;
        String str5;
        PlayerConfig playerConfig2;
        long j2;
        boolean z3;
        AudioQuality audioQuality2;
        DefaultMediaClock defaultMediaClock2;
        long j3;
        String str6;
        ContentHints contentHints2;
        Object obj5;
        Set set2;
        List list;
        Object obj6;
        String str7;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline02;
        long j4;
        AudioQuality audioQuality3;
        PlayerConfig playerConfig3;
        long j5;
        C01201 c012012;
        DefaultMediaClock defaultMediaClock3;
        boolean z4;
        String str8;
        ContentHints contentHints3;
        String str9;
        Set set3;
        List list2;
        Iterator it;
        boolean z5;
        ClientResult clientResult;
        Iterator it2;
        List list3;
        DefaultMediaClock defaultMediaClock4;
        AudioQuality audioQuality4;
        PlayerConfig playerConfig4;
        String str10;
        String str11;
        Regex regex2;
        String str12;
        Object obj7;
        long j6;
        PlayerResponse.StreamingData streamingData;
        Set set4;
        YouTubeCipherService youTubeCipherService2;
        PlaybackTrackingData playbackTrackingData;
        PlayerResponse playerResponse;
        String str13;
        C01201 c012013;
        String str14;
        PlayerResponse.StreamingData.Format format;
        CoroutineSingletons coroutineSingletons2;
        long j7;
        PlayerResponse.StreamingData.Format format2;
        List list4;
        Object objProcessFormats;
        Object obj8;
        Set set5;
        long j8;
        int i;
        int i2;
        long j9;
        String str15;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline03;
        C01201 c012014;
        YouTubeCipherService youTubeCipherService3;
        boolean z6;
        boolean z7;
        int i3;
        boolean z8;
        Instant instant;
        List list5;
        PlayerResponse playerResponse2;
        ClientResult clientResult2;
        Iterator it3;
        String str16;
        List list6;
        DefaultMediaClock defaultMediaClock5;
        AudioQuality audioQuality5;
        ContentHints contentHints4;
        String str17;
        CoroutineSingletons coroutineSingletons3;
        LinkedHashMap linkedHashMap;
        String str18;
        PlayerResponse.StreamingData.Format format3;
        PlayerResponse.StreamingData.Format format4;
        PlayerConfig playerConfig5;
        String str19;
        boolean z9;
        PlaybackTrackingData playbackTrackingData2;
        long j10;
        LinkedHashMap linkedHashMap2;
        Instant instant2;
        PlayerResponse.StreamingData.Format format5;
        PlaybackTrackingData playbackTrackingData3;
        PlayerResponse playerResponse3;
        ClientResult clientResult3;
        List list7;
        DefaultMediaClock defaultMediaClock6;
        AudioQuality audioQuality6;
        Long l;
        String str20;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline04;
        String str21;
        Object obj9;
        String str22;
        String str23;
        long j11;
        CoroutineSingletons coroutineSingletons4;
        boolean z10;
        String str24;
        boolean z11;
        Object objResolveBoundedContentLength;
        boolean z12;
        ArrayList arrayList;
        List list8;
        List list9;
        long j12;
        boolean z13;
        int i4;
        int i5;
        boolean z14;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline05;
        String str25;
        String str26;
        boolean z15;
        Object obj10;
        long j13;
        boolean z16;
        Ref$ObjectRef ref$ObjectRef;
        ArrayList arrayList2;
        List list10;
        PlaybackTrackingData playbackTrackingData4;
        PlayerResponse playerResponse4;
        ClientResult clientResult4;
        Iterator it4;
        List list11;
        AudioQuality audioQuality7;
        PlayerConfig playerConfig6;
        String str27;
        int i6;
        Ref$ObjectRef ref$ObjectRef2;
        Set set6;
        DefaultMediaClock defaultMediaClock7;
        Set set7;
        long j14;
        CoroutineSingletons coroutineSingletons5;
        String str28;
        C01201 c012015;
        ContentHints contentHints5;
        boolean z17;
        List list12;
        PlayerConfig playerConfig7;
        String str29;
        Set set8;
        ContentHints contentHints6;
        PlaybackTrackingData playbackTrackingData5;
        long j15;
        CoroutineSingletons coroutineSingletons6;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline06;
        int i7;
        Object obj11;
        long j16;
        long j17;
        PlayerResponse.StreamingData.Format format6;
        Set set9;
        ClientResult clientResult5;
        Iterator it5;
        long j18;
        String str30;
        Object obj12;
        YouTubeCipherService youTubeCipherService4;
        boolean z18;
        Ref$ObjectRef ref$ObjectRef3;
        boolean z19;
        AudioQuality audioQuality8;
        int i8;
        int i9;
        Ref$ObjectRef ref$ObjectRef4;
        Long l2;
        PlaybackTrackingData playbackTrackingData6;
        Long l3;
        LinkedHashMap linkedHashMap3;
        boolean z20;
        PlayerResponse.StreamingData.Format format7;
        boolean z21;
        String str31;
        PlayerResponse.PlayerConfig playerConfig8;
        Double d;
        String str32;
        String str33;
        PlayerResponse.PlayerConfig.AudioConfig audioConfig;
        ContentHints contentHints7;
        ArrayList arrayList3;
        List list13;
        boolean z22;
        int i10;
        long j19;
        boolean z23;
        long j20;
        CoroutineSingletons coroutineSingletons7;
        Object obj13;
        List list14;
        Set set10;
        String str34;
        ClientResult clientResult6;
        AudioQuality audioQuality9;
        PlayerResponse.StreamingData.Format format8;
        PlayerConfig playerConfig9;
        String str35;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline07;
        C01201 c012016;
        Object obj14;
        List list15;
        Iterator it6;
        String str36;
        PlayerResponse playerResponse5;
        PlaybackTrackingData playbackTrackingData7;
        Iterator it7;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline08;
        String strAppendClientPlaybackNonce;
        List list16;
        AudioQuality audioQuality10;
        Instant instantFromEpochSeconds;
        String str37;
        InnerTubeExtractor innerTubeExtractor;
        boolean z24;
        CoroutineSingletons coroutineSingletons8;
        PlayerResponse.StreamingData.Format format9;
        PlayerResponse.StreamingData.Format format10;
        Set set11;
        String str38;
        Map map;
        String str39;
        String str40;
        String strWithPoToken;
        String strWithPoToken2;
        int size;
        int i11;
        int size2;
        int i12;
        PlayerResponse.StreamingData.Format format11;
        ClientResult clientResult7;
        Ref$ObjectRef ref$ObjectRef5;
        int size3;
        int i13;
        ArrayList arrayList4;
        int size4;
        int i14;
        PlayerResponse.StreamingData.Format formatSelectBestAudioFormat;
        int i15;
        ArrayList arrayList5;
        int i16;
        PlayerResponse.StreamingData.Format next;
        PlayerResponse.StreamingData.Format format12;
        List list17;
        PlaybackTrackingData playbackTrackingData8;
        Set set12;
        String str41;
        ClientResult clientResult8;
        PlayerConfig playerConfig10;
        String str42;
        PlayerResponse.StreamingData streamingData2;
        String str43;
        PlayerConfig playerConfig11;
        Result.Failure failureCreateFailure;
        String str44;
        PlayerResponse.StreamingData.Format format13;
        PlayerResponse playerResponse6;
        SabrBootstrap sabrBootstrap;
        Instant instantM1893plusLRDsOJo;
        Double d2;
        String str45;
        String str46;
        PlayerResponse.PlayerConfig.AudioConfig audioConfig2;
        String simpleName;
        PlayerResponse.StreamingData.Format format14;
        ContentHints contentHints8;
        Set set13;
        Iterator it8;
        Object next2;
        ContentHints contentHints9;
        int size5;
        int i17;
        LinkedHashSet linkedHashSetPlus;
        String strAppendClientPlaybackNonce2;
        String str47;
        long j21;
        AudioQuality audioQuality11;
        long j22;
        boolean z25;
        int i18;
        InnerTubeExtractor innerTubeExtractor2;
        int i19;
        PlaybackTrackingData playbackTrackingData9;
        ClientResult clientResult9;
        List list18;
        String str48;
        String str49;
        String str50;
        ClientResult clientResult10;
        int size6;
        int i20;
        PlayerResponse.StreamingData.Format formatSelectBestAudioFormat2;
        int size7;
        int i21;
        PlayerResponse.StreamingData.Format formatSelectBestVideoFormat;
        PlayerResponse.StreamingData.Format format15;
        Iterator it9;
        boolean z26;
        List list19;
        String str51;
        C01201 c012017;
        PlayerConfig playerConfig12;
        CoroutineSingletons coroutineSingletons9;
        List list20;
        String str52;
        PlaybackTrackingData playbackTrackingData10;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline09;
        int i22;
        DefaultMediaClock defaultMediaClock8;
        PlayerResponse playerResponse7;
        PlayerResponse.StreamingData.Format formatSelectBestVideoFormat2;
        String str53;
        Instant instantFromEpochSeconds2;
        String str54;
        String strWithPoToken3;
        String str55;
        String str56;
        String str57;
        String str58;
        PlayerResponse.PlayerConfig.AudioConfig audioConfig3;
        String strWithPoToken4;
        PlayerResponse playerResponse8;
        PlayerResponse.StreamingData streamingData3;
        Long l4;
        String str59;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline010;
        Object obj15;
        boolean z27;
        String str60;
        Long l5;
        Instant instant3;
        ContentHints contentHints10;
        String str61;
        Set set14;
        List list21;
        PlaybackTrackingData playbackTrackingData11;
        PlayerResponse playerResponse9;
        Long l6;
        PlayerResponse.PlayerConfig playerConfig13;
        Double d3;
        String str62;
        String str63;
        PlayerResponse.PlayerConfig.AudioConfig audioConfig4;
        InnerTubeExtractor innerTubeExtractor3 = this;
        if (continuationImpl instanceof C01201) {
            c01201 = (C01201) continuationImpl;
            int i23 = c01201.label;
            if ((i23 & Integer.MIN_VALUE) != 0) {
                c01201.label = i23 - Integer.MIN_VALUE;
            } else {
                c01201 = innerTubeExtractor3.new C01201(continuationImpl);
            }
        }
        C01201 c012018 = c01201;
        Object objResolveBoundedContentLength2 = c012018.result;
        int i24 = c012018.label;
        String str64 = "boundedRange";
        String str65 = "bounded media skipped";
        Regex regex3 = N_PARAMETER_REGEX;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline011 = innerTubeExtractor3.logger;
        YouTubeCipherService youTubeCipherService5 = innerTubeExtractor3.cipherService;
        Object obj16 = "profile";
        Object obj17 = "elapsedMs";
        Object obj18 = "client";
        CoroutineSingletons coroutineSingletons10 = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (i24) {
            case 0:
                ResultKt.throwOnFailure(objResolveBoundedContentLength2);
                if (((NavDeepLinkRequest) defaultMediaClock.standaloneClock).getRemaining() <= 0) {
                    return null;
                }
                Pair pair = ResultKt.to("signatureTimestamp", String.valueOf(playerConfig.signatureTimestamp != null));
                String str66 = playerConfig.visitorData;
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline011, "InnerTubeExtractor", "player extraction pass", MapsKt__MapsKt.mapOf(pair, ResultKt.to("visitorDataPresent", String.valueOf(!(str66 == null || StringsKt.isBlank(str66))))), 4);
                long epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                if (z) {
                    z2 = false;
                } else {
                    contentHints.getClass();
                    z2 = true;
                }
                contentHints.getClass();
                NavDeepLinkRequest navDeepLinkRequest = (NavDeepLinkRequest) defaultMediaClock.standaloneClock;
                c012018.L$0 = str;
                c012018.L$1 = contentHints;
                c012018.L$2 = set;
                c012018.L$3 = str2;
                c012018.L$4 = playerConfig;
                c012018.L$5 = audioQuality;
                c012018.L$6 = defaultMediaClock;
                c012018.J$0 = j;
                c012018.Z$0 = z;
                c012018.J$1 = epochMilliseconds;
                c012018.label = 1;
                regex = regex3;
                pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline011;
                obj = "processedCount";
                youTubeCipherService = youTubeCipherService5;
                str3 = ";";
                obj2 = obj16;
                obj3 = obj17;
                obj4 = obj18;
                coroutineSingletons = coroutineSingletons10;
                str4 = "InnerTubeExtractor";
                Object objFetchPlayerResponses$com_github_MetrolistGroup_innertubex = innerTubeExtractor3.clientDirector.fetchPlayerResponses$com_github_MetrolistGroup_innertubex(str, playerConfig, contentHints, set, z, z2, false, navDeepLinkRequest, deferred, c012018);
                if (objFetchPlayerResponses$com_github_MetrolistGroup_innertubex == coroutineSingletons) {
                    return coroutineSingletons;
                }
                str5 = str2;
                playerConfig2 = playerConfig;
                j2 = j;
                z3 = z;
                audioQuality2 = audioQuality;
                defaultMediaClock2 = defaultMediaClock;
                j3 = epochMilliseconds;
                str6 = str;
                contentHints2 = contentHints;
                obj5 = objFetchPlayerResponses$com_github_MetrolistGroup_innertubex;
                set2 = set;
                PlayerResponseBatch playerResponseBatch = (PlayerResponseBatch) obj5;
                String str67 = str6;
                CollectionsKt__MutableCollectionsKt.addAll(playerResponseBatch.failures, (ArrayList) defaultMediaClock2.listener);
                CollectionsKt__MutableCollectionsKt.addAll(playerResponseBatch.requestFailures, (ArrayList) defaultMediaClock2.rendererClockSource);
                CollectionsKt__MutableCollectionsKt.addAll(playerResponseBatch.attempts, (ArrayList) defaultMediaClock2.rendererClock);
                list = playerResponseBatch.playableResponses;
                if (!list.isEmpty()) {
                    defaultMediaClock2.isUsingStandaloneClock = true;
                }
                Set set15 = set2;
                obj6 = obj3;
                long j23 = j2;
                DefaultMediaClock defaultMediaClock9 = defaultMediaClock2;
                str7 = str4;
                pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline0;
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str7, "player responses received", MapsKt__MapsKt.mapOf(ResultKt.to("count", String.valueOf(list.size())), ResultKt.to(obj6, String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j3))), 4);
                if (!list.isEmpty()) {
                    EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, str7, "no playable clients", null, 12);
                    return null;
                }
                j4 = j23;
                audioQuality3 = audioQuality2;
                playerConfig3 = playerConfig2;
                j5 = j3;
                c012012 = c012018;
                defaultMediaClock3 = defaultMediaClock9;
                z4 = z3;
                str8 = str5;
                contentHints3 = contentHints2;
                str9 = str67;
                set3 = set15;
                list2 = list;
                it = list.iterator();
                while (it.hasNext()) {
                    ClientResult clientResult11 = (ClientResult) it.next();
                    Set set16 = set3;
                    PlayerResponse playerResponse10 = clientResult11.response;
                    str12 = str64;
                    String str68 = clientResult11.userAgent;
                    obj17 = obj6;
                    String str69 = clientResult11.clientName;
                    str14 = str65;
                    String str70 = clientResult11.streamingDataPoToken;
                    boolean z28 = clientResult11.bearerAuthenticated;
                    boolean zRequiresBoundedMediaRange = UuidKt.requiresBoundedMediaRange(str69);
                    if (!zRequiresBoundedMediaRange || contentHints3.allowBoundedRange) {
                        obj7 = obj4;
                        PlayerResponse.StreamingData streamingData4 = playerResponse10.streamingData;
                        if (streamingData4 == null) {
                            EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, str7, "response missing streaming data", MapsKt__MapsKt.mapOf(ResultKt.to(obj7, str69)), 4);
                        } else {
                            CoroutineSingletons coroutineSingletons11 = coroutineSingletons;
                            PlaybackTrackingData playbackTrackingData12 = toPlaybackTrackingData(playerResponse10.playbackTracking, str8);
                            if (z28) {
                                playbackTrackingData12 = null;
                            }
                            List list22 = streamingData4.formats;
                            List list23 = EmptyList.INSTANCE;
                            if (list22 != null) {
                                list23 = list22;
                            }
                            boolean z29 = z4;
                            ArrayList arrayListPlus = CollectionsKt.plus((Iterable) streamingData4.adaptiveFormats, (Collection) list23);
                            ArrayList arrayList6 = new ArrayList();
                            playbackTrackingData = playbackTrackingData12;
                            int size8 = arrayListPlus.size();
                            Iterator it10 = it;
                            int i25 = 0;
                            while (i25 < size8) {
                                Object obj19 = arrayListPlus.get(i25);
                                int i26 = i25 + 1;
                                PlayerResponse.StreamingData.Format format16 = (PlayerResponse.StreamingData.Format) obj19;
                                int i27 = size8;
                                Integer num = format16.height;
                                if (num != null) {
                                    int iIntValue = num.intValue();
                                    if (format16.width == null || iIntValue <= 0) {
                                        num = null;
                                    }
                                }
                                if (num != null) {
                                    arrayList6.add(num);
                                }
                                i25 = i26;
                                size8 = i27;
                            }
                            List listSorted = CollectionsKt.sorted(CollectionsKt.distinct(arrayList6));
                            PlayerResponse.VideoDetails videoDetails = playerResponse10.videoDetails;
                            int iAreEqual = videoDetails != null ? Intrinsics.areEqual(videoDetails.isLiveContent, Boolean.TRUE) : 0;
                            if (clientResult11.useSabr) {
                                if (contentHints3.allowSabr) {
                                    ArrayList arrayList7 = new ArrayList();
                                    int i28 = iAreEqual;
                                    int size9 = arrayListPlus.size();
                                    int i29 = 0;
                                    while (i29 < size9) {
                                        int i30 = size9;
                                        Object obj20 = arrayListPlus.get(i29);
                                        i29++;
                                        if (((PlayerResponse.StreamingData.Format) obj20).isAudio()) {
                                            arrayList7.add(obj20);
                                        }
                                        size9 = i30;
                                    }
                                    audioQuality11 = audioQuality3;
                                    PlayerResponse.StreamingData.Format formatSelectBestAudioFormat3 = FormatSelectorsKt.selectBestAudioFormat(arrayList7, audioQuality11, false);
                                    if (formatSelectBestAudioFormat3 != null) {
                                        String str71 = streamingData4.serverAbrStreamingUrl;
                                        if (str71 != null) {
                                            streamingData3 = streamingData4;
                                            regex2 = regex;
                                            playerResponse8 = playerResponse10;
                                            if (regex2.containsMatchIn(str71) && !z29) {
                                                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str7, "SABR transform deferred", MapsKt__MapsKt.mapOf(ResultKt.to(obj7, str69)), 4);
                                                z4 = z29;
                                                str25 = str12;
                                                str52 = str7;
                                                list20 = list2;
                                                contentHints5 = contentHints3;
                                                regex = regex2;
                                                str26 = str14;
                                                coroutineSingletons9 = coroutineSingletons11;
                                                youTubeCipherService3 = youTubeCipherService;
                                                obj16 = obj2;
                                                j22 = j5;
                                                j21 = j4;
                                                c012017 = c012012;
                                                playerConfig12 = playerConfig3;
                                                pathKt$$ExternalSyntheticBUOutline09 = pathKt$$ExternalSyntheticBUOutline02;
                                                defaultMediaClock8 = defaultMediaClock3;
                                                it9 = it10;
                                            }
                                        } else {
                                            playerResponse8 = playerResponse10;
                                            streamingData3 = streamingData4;
                                            regex2 = regex;
                                        }
                                        if (str71 == null || !regex2.containsMatchIn(str71)) {
                                            playerResponse = playerResponse8;
                                            coroutineSingletons2 = coroutineSingletons11;
                                            youTubeCipherService2 = youTubeCipherService;
                                            format12 = formatSelectBestAudioFormat3;
                                            it2 = it10;
                                            audioQuality3 = audioQuality11;
                                            z5 = z29;
                                            list17 = listSorted;
                                            j5 = j5;
                                            str42 = str8;
                                            streamingData2 = streamingData3;
                                            c012012 = c012012;
                                            str43 = str71;
                                            str41 = str43;
                                            playerConfig10 = playerConfig3;
                                            defaultMediaClock3 = defaultMediaClock3;
                                            list2 = list2;
                                            j6 = j4;
                                            str9 = str9;
                                            playbackTrackingData8 = playbackTrackingData;
                                            format = null;
                                            set12 = set16;
                                            clientResult8 = clientResult11;
                                            if (str43 != null) {
                                                playerConfig11 = playerConfig10;
                                                if (regex2.containsMatchIn(str43) && str41 == null) {
                                                    EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, str7, "SABR endpoint rejected", MapsKt__MapsKt.mapOf(ResultKt.to(obj7, clientResult8.clientName)), 4);
                                                }
                                                innerTubeExtractor3 = this;
                                                playerConfig3 = playerConfig11;
                                                youTubeCipherService = youTubeCipherService2;
                                                regex = regex2;
                                                obj4 = obj7;
                                                str65 = str14;
                                                str8 = str42;
                                                obj6 = obj17;
                                                j4 = j6;
                                                z4 = z5;
                                                it = it2;
                                                str64 = str12;
                                                coroutineSingletons = coroutineSingletons2;
                                                set3 = set12;
                                                while (it.hasNext()) {
                                                }
                                            } else {
                                                playerConfig11 = playerConfig10;
                                            }
                                            if (str41 != null) {
                                                try {
                                                } catch (Throwable th) {
                                                    failureCreateFailure = ResultKt.createFailure(th);
                                                }
                                                ?? AppendClientPlaybackNonce = PlaybackNonceKt.appendClientPlaybackNonce(str41, str42);
                                                SabrBootstrapFactoryKt.requireAllowedSabrUrl(AppendClientPlaybackNonce);
                                                failureCreateFailure = AppendClientPlaybackNonce;
                                                boolean z30 = failureCreateFailure instanceof Result.Failure;
                                                Object obj21 = failureCreateFailure;
                                                if (z30) {
                                                    obj21 = null;
                                                }
                                                str44 = (String) obj21;
                                            } else {
                                                str44 = null;
                                            }
                                            if (str41 == null && str44 == null) {
                                                innerTubeExtractor3 = this;
                                                playerConfig3 = playerConfig11;
                                                youTubeCipherService = youTubeCipherService2;
                                                regex = regex2;
                                                obj4 = obj7;
                                                str65 = str14;
                                                str8 = str42;
                                                obj6 = obj17;
                                                j4 = j6;
                                                z4 = z5;
                                                it = it2;
                                                str64 = str12;
                                                coroutineSingletons = coroutineSingletons2;
                                                set3 = set12;
                                            } else {
                                                try {
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    format13 = format12;
                                                    playerResponse6 = playerResponse;
                                                    break;
                                                }
                                                PlayerResponse.StreamingData.Format format17 = format;
                                                PlayerResponse playerResponse11 = playerResponse;
                                                Object objCreateFailure = SabrBootstrapFactoryKt.toSabrBootstrap(playerResponse11, clientResult8.clientId, clientResult8.clientVersion, format12, clientResult8.streamingDataPoToken, clientResult8.userAgent, SabrBootstrapFactoryKt.sabrRequestOrigin(clientResult8.clientName), str44, format17);
                                                playerResponse6 = playerResponse11;
                                                format13 = format12;
                                                format = format17;
                                                String str72 = str42;
                                                sabrBootstrap = (SabrBootstrap) (!(objCreateFailure instanceof Result.Failure) ? null : objCreateFailure);
                                                if (sabrBootstrap == null) {
                                                    Integer num2 = streamingData2.expiresInSeconds;
                                                    if (num2 == null) {
                                                        instantM1893plusLRDsOJo = null;
                                                    } else {
                                                        if (num2.intValue() <= 0) {
                                                            num2 = null;
                                                        }
                                                        if (num2 != null) {
                                                            int iIntValue2 = num2.intValue();
                                                            Instant instantNow = InstantJvmKt.systemClock.now();
                                                            Path.Companion companion = Duration.Companion;
                                                            instantM1893plusLRDsOJo = instantNow.m1893plusLRDsOJo(InstantKt.toDuration(iIntValue2, DurationUnit.SECONDS));
                                                        }
                                                    }
                                                    pathKt$$ExternalSyntheticBUOutline02.log(new InnerTubeLogEvent(InnerTubeLogLevel.INFO, str7, "SABR stream selected", MapsKt__MapsKt.mapOf(ResultKt.to(obj7, clientResult8.clientName), ResultKt.to(obj2, clientResult8.profileId))));
                                                    String str73 = "sabr://" + str9;
                                                    PlayerResponse.PlayerConfig playerConfig14 = playerResponse6.playerConfig;
                                                    if (playerConfig14 == null || (audioConfig2 = playerConfig14.audioConfig) == null || (d2 = audioConfig2.loudnessDb) == null) {
                                                        d2 = format13.loudnessDb;
                                                    }
                                                    Double d4 = d2;
                                                    Long l7 = format13.contentLength;
                                                    String str74 = format13.mimeType;
                                                    ExtractedStream extractedStream = new ExtractedStream(str9, str73, EmptyMap.INSTANCE, d4, instantM1893plusLRDsOJo, l7, format13.itag, StringsKt.trim(StringsKt.substringBefore$default(str74, ';')).toString(), extractCodecs(str74), Boxing.boxInt(format13.bitrate), format13.audioSampleRate, clientResult8.clientName, clientResult8.profileId, false, 1048576L, false, playbackTrackingData8, defaultMediaClock3.snapshot(), format != null ? Fragment$5$$ExternalSyntheticOutline0.m("sabr-video://", str9) : null, format != null ? format.width : null, format != null ? format.height : null, (format == null || (str46 = format.mimeType) == null) ? null : StringsKt.trim(StringsKt.substringBefore$default(str46, ';')).toString(), (format == null || (str45 = format.mimeType) == null) ? null : extractCodecs(str45), format != null ? Boxing.boxInt(format.bitrate) : null, format != null ? Boxing.boxInt(format.itag) : null, format != null ? format.contentLength : null, sabrBootstrap, format != null ? sabrBootstrap : null, list17, 32768);
                                                    withResponseMetadata(extractedStream, playerResponse6);
                                                    return extractedStream;
                                                }
                                                Pair pair2 = ResultKt.to(obj7, clientResult8.clientName);
                                                Throwable thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objCreateFailure);
                                                if (thM1866exceptionOrNullimpl == null || (simpleName = Reflection.getOrCreateKotlinClass(thM1866exceptionOrNullimpl.getClass()).getSimpleName()) == null) {
                                                    simpleName = "unknown";
                                                }
                                                EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, str7, "SABR bootstrap rejected", MapsKt__MapsKt.mapOf(pair2, ResultKt.to("exceptionType", simpleName)), 4);
                                                innerTubeExtractor3 = this;
                                                playerConfig3 = playerConfig11;
                                                youTubeCipherService = youTubeCipherService2;
                                                regex = regex2;
                                                obj4 = obj7;
                                                str65 = str14;
                                                str8 = str72;
                                                obj6 = obj17;
                                                j4 = j6;
                                                z4 = z5;
                                                it = it2;
                                                str64 = str12;
                                                coroutineSingletons = coroutineSingletons2;
                                                set3 = set12;
                                            }
                                            while (it.hasNext()) {
                                            }
                                        } else {
                                            String str75 = playerConfig3.playerUrl;
                                            List listListOf = CollectionsKt__IterablesKt.listOf(PlayerResponse.StreamingData.Format.copy$default(formatSelectBestAudioFormat3, str71, 131069));
                                            C01201 c012019 = c012012;
                                            c012019.L$0 = str9;
                                            c012019.L$1 = contentHints3;
                                            String str76 = str9;
                                            c012019.L$2 = set16;
                                            c012019.L$3 = str8;
                                            c012019.L$4 = playerConfig3;
                                            c012019.L$5 = audioQuality11;
                                            DefaultMediaClock defaultMediaClock10 = defaultMediaClock3;
                                            c012019.L$6 = defaultMediaClock10;
                                            c012019.L$10 = list2;
                                            List list24 = list2;
                                            c012019.L$11 = it10;
                                            c012019.L$12 = clientResult11;
                                            PlayerResponse playerResponse12 = playerResponse8;
                                            c012019.L$13 = playerResponse12;
                                            streamingData = streamingData3;
                                            c012019.L$14 = streamingData;
                                            PlayerConfig playerConfig15 = playerConfig3;
                                            c012019.L$15 = playbackTrackingData;
                                            list4 = listSorted;
                                            c012019.L$17 = list4;
                                            c012019.L$18 = formatSelectBestAudioFormat3;
                                            c012019.L$19 = null;
                                            c012019.L$20 = str71;
                                            c012019.L$21 = null;
                                            c012019.L$25 = null;
                                            c012019.L$26 = null;
                                            c012019.L$27 = null;
                                            c012019.L$28 = null;
                                            c012019.L$29 = null;
                                            c012019.L$30 = null;
                                            c012019.L$31 = null;
                                            c012019.L$32 = null;
                                            c012019.L$33 = null;
                                            c012019.L$34 = null;
                                            c012019.L$35 = null;
                                            c012019.L$37 = null;
                                            c012019.L$40 = null;
                                            c012019.L$41 = null;
                                            c012019.L$42 = null;
                                            c012019.L$44 = null;
                                            c012019.L$45 = null;
                                            c012019.L$46 = null;
                                            playerResponse = playerResponse12;
                                            long j24 = j4;
                                            c012019.J$0 = j24;
                                            c012019.Z$0 = z29;
                                            j7 = j5;
                                            c012019.J$1 = j7;
                                            str13 = str71;
                                            c012019.Z$1 = zRequiresBoundedMediaRange;
                                            c012019.I$0 = i28;
                                            c012019.label = 2;
                                            youTubeCipherService2 = youTubeCipherService;
                                            objProcessFormats = youTubeCipherService2.processFormats(str75, listListOf, c012019);
                                            coroutineSingletons2 = coroutineSingletons11;
                                            if (objProcessFormats == coroutineSingletons2) {
                                                return coroutineSingletons2;
                                            }
                                            it2 = it10;
                                            audioQuality4 = audioQuality11;
                                            z5 = z29;
                                            str10 = str8;
                                            c012013 = c012019;
                                            playerConfig4 = playerConfig15;
                                            defaultMediaClock4 = defaultMediaClock10;
                                            list3 = list24;
                                            j6 = j24;
                                            str11 = str76;
                                            format = null;
                                            format2 = formatSelectBestAudioFormat3;
                                            set4 = set16;
                                            clientResult = clientResult11;
                                            format14 = (PlayerResponse.StreamingData.Format) CollectionsKt.firstOrNull((List) objProcessFormats);
                                            if (format14 == null) {
                                                PlayerResponse.StreamingData streamingData5 = streamingData;
                                                str9 = str11;
                                                str43 = str13;
                                                set12 = set4;
                                                streamingData2 = streamingData5;
                                                list17 = list4;
                                                j5 = j7;
                                                format12 = format2;
                                                c012012 = c012013;
                                                clientResult8 = clientResult;
                                                list2 = list3;
                                                defaultMediaClock3 = defaultMediaClock4;
                                                audioQuality3 = audioQuality4;
                                                playerConfig10 = playerConfig4;
                                                playbackTrackingData8 = playbackTrackingData;
                                                str41 = format14.url;
                                                str42 = str10;
                                            } else {
                                                PlayerResponse.StreamingData streamingData6 = streamingData;
                                                str9 = str11;
                                                str43 = str13;
                                                set12 = set4;
                                                streamingData2 = streamingData6;
                                                list17 = list4;
                                                j5 = j7;
                                                format12 = format2;
                                                c012012 = c012013;
                                                clientResult8 = clientResult;
                                                list2 = list3;
                                                defaultMediaClock3 = defaultMediaClock4;
                                                audioQuality3 = audioQuality4;
                                                playerConfig10 = playerConfig4;
                                                str42 = str10;
                                                playbackTrackingData8 = playbackTrackingData;
                                                str41 = null;
                                            }
                                            if (str43 != null) {
                                            }
                                            if (str41 != null) {
                                            }
                                            if (str41 == null) {
                                            }
                                            PlayerResponse.StreamingData.Format format172 = format;
                                            PlayerResponse playerResponse112 = playerResponse;
                                            Object objCreateFailure2 = SabrBootstrapFactoryKt.toSabrBootstrap(playerResponse112, clientResult8.clientId, clientResult8.clientVersion, format12, clientResult8.streamingDataPoToken, clientResult8.userAgent, SabrBootstrapFactoryKt.sabrRequestOrigin(clientResult8.clientName), str44, format172);
                                            playerResponse6 = playerResponse112;
                                            format13 = format12;
                                            format = format172;
                                            String str722 = str42;
                                            sabrBootstrap = (SabrBootstrap) (!(objCreateFailure2 instanceof Result.Failure) ? null : objCreateFailure2);
                                            if (sabrBootstrap == null) {
                                            }
                                        }
                                    } else {
                                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str7, "SABR response missing audio format", MapsKt__MapsKt.mapOf(ResultKt.to(obj7, str69)), 4);
                                        z4 = z29;
                                        str25 = str12;
                                        str52 = str7;
                                        pathKt$$ExternalSyntheticBUOutline09 = pathKt$$ExternalSyntheticBUOutline02;
                                        list20 = list2;
                                        contentHints5 = contentHints3;
                                        str26 = str14;
                                        coroutineSingletons9 = coroutineSingletons11;
                                        youTubeCipherService3 = youTubeCipherService;
                                        obj16 = obj2;
                                    }
                                } else {
                                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str7, "SABR client skipped by request", MapsKt__MapsKt.mapOf(ResultKt.to(obj7, str69)), 4);
                                    z4 = z29;
                                    str25 = str12;
                                    str52 = str7;
                                    pathKt$$ExternalSyntheticBUOutline09 = pathKt$$ExternalSyntheticBUOutline02;
                                    list20 = list2;
                                    contentHints5 = contentHints3;
                                    str26 = str14;
                                    coroutineSingletons9 = coroutineSingletons11;
                                    youTubeCipherService3 = youTubeCipherService;
                                    obj16 = obj2;
                                    audioQuality11 = audioQuality3;
                                }
                                defaultMediaClock8 = defaultMediaClock3;
                                j22 = j5;
                                j21 = j4;
                                c012017 = c012012;
                                playerConfig12 = playerConfig3;
                                it9 = it10;
                            } else {
                                PlayerConfig playerConfig16 = playerConfig3;
                                List list25 = list2;
                                String str77 = str9;
                                int i31 = iAreEqual;
                                Regex regex4 = regex;
                                youTubeCipherService3 = youTubeCipherService;
                                Object obj22 = obj2;
                                DefaultMediaClock defaultMediaClock11 = defaultMediaClock3;
                                j21 = j4;
                                C01201 c0120110 = c012012;
                                audioQuality11 = audioQuality3;
                                String str78 = streamingData4.hlsManifestUrl;
                                j22 = j5;
                                String strAppendClientPlaybackNonce3 = (str78 == null || (strWithPoToken4 = withPoToken(str78, str70)) == null) ? null : PlaybackNonceKt.appendClientPlaybackNonce(strWithPoToken4, str8);
                                if (arrayListPlus.isEmpty()) {
                                    z25 = z29;
                                } else {
                                    int size10 = arrayListPlus.size();
                                    z25 = z29;
                                    int i32 = 0;
                                    while (i32 < size10) {
                                        Object obj23 = arrayListPlus.get(i32);
                                        i32++;
                                        int i33 = size10;
                                        if (((PlayerResponse.StreamingData.Format) obj23).width != null) {
                                            i18 = 1;
                                            contentHints3.getClass();
                                            Boolean bool = contentHints3.isUploaded;
                                            if (strAppendClientPlaybackNonce3 != null || StringsKt.isBlank(strAppendClientPlaybackNonce3)) {
                                                innerTubeExtractor2 = this;
                                                i19 = i18;
                                                playbackTrackingData9 = playbackTrackingData;
                                                clientResult9 = clientResult11;
                                                list18 = listSorted;
                                                str48 = str68;
                                            } else {
                                                i19 = i18;
                                                if (contentHints3.allowHls && isAllowedHlsUrl(strAppendClientPlaybackNonce3)) {
                                                    if (i31 != 0 || arrayListPlus.isEmpty() || Intrinsics.areEqual(str69, "TVHTML5_SIMPLY")) {
                                                        pathKt$$ExternalSyntheticBUOutline02.log(new InnerTubeLogEvent(InnerTubeLogLevel.INFO, str7, "HLS stream selected", MapsKt__MapsKt.mapOf(ResultKt.to(obj7, str69), ResultKt.to(obj22, clientResult11.profileId))));
                                                        LinkedHashMap linkedHashMapBuildHeaders = buildHeaders(str69, str68, strAppendClientPlaybackNonce3, Intrinsics.areEqual(bool, Boolean.TRUE) && !z28);
                                                        PlayerResponse.PlayerConfig playerConfig17 = playerResponse10.playerConfig;
                                                        ExtractedStream extractedStream2 = new ExtractedStream(str77, strAppendClientPlaybackNonce3, linkedHashMapBuildHeaders, (playerConfig17 == null || (audioConfig3 = playerConfig17.audioConfig) == null) ? null : audioConfig3.loudnessDb, null, null, 96, "application/x-mpegURL", null, null, null, str69, clientResult11.profileId, false, UuidKt.mediaRangeChunkSize(str69), false, playbackTrackingData, defaultMediaClock11.snapshot(), strAppendClientPlaybackNonce3, null, null, null, null, null, null, null, null, null, null, 536346624);
                                                        withResponseMetadata(extractedStream2, playerResponse10);
                                                        return extractedStream2;
                                                    }
                                                    innerTubeExtractor2 = this;
                                                    clientResult10 = clientResult11;
                                                    list18 = listSorted;
                                                    str48 = str68;
                                                    playbackTrackingData9 = playbackTrackingData;
                                                    obj16 = obj22;
                                                    str49 = str69;
                                                    str50 = str77;
                                                    ContentHints contentHints11 = contentHints3;
                                                    String str79 = str50;
                                                    Set set17 = SequencesKt.toSet(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(arrayListPlus), new YouTube$$ExternalSyntheticLambda2((byte) 20)), new YouTube$$ExternalSyntheticLambda2((byte) 21)));
                                                    obj4 = obj7;
                                                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str7, "format inventory", MapsKt__MapsKt.mapOf(ResultKt.to(obj7, str49), ResultKt.to("formatCount", String.valueOf(arrayListPlus.size()))), 4);
                                                    ArrayList arrayList8 = new ArrayList();
                                                    size6 = arrayListPlus.size();
                                                    i20 = 0;
                                                    while (i20 < size6) {
                                                        int i34 = size6;
                                                        Object obj24 = arrayListPlus.get(i20);
                                                        int i35 = i20 + 1;
                                                        PlayerResponse.StreamingData.Format format18 = (PlayerResponse.StreamingData.Format) obj24;
                                                        String str80 = str7;
                                                        if (format18.width == null && (str58 = format18.url) != null && !StringsKt.isBlank(str58) && set17.contains(Boxing.boxInt(format18.itag))) {
                                                            arrayList8.add(obj24);
                                                        }
                                                        size6 = i34;
                                                        i20 = i35;
                                                        str7 = str80;
                                                    }
                                                    str15 = str7;
                                                    formatSelectBestAudioFormat2 = FormatSelectorsKt.selectBestAudioFormat(arrayList8, audioQuality11, true);
                                                    ArrayList arrayList9 = new ArrayList();
                                                    size7 = arrayListPlus.size();
                                                    i21 = 0;
                                                    while (i21 < size7) {
                                                        int i36 = size7;
                                                        Object obj25 = arrayListPlus.get(i21);
                                                        int i37 = i21 + 1;
                                                        PlayerResponse.StreamingData.Format format19 = (PlayerResponse.StreamingData.Format) obj25;
                                                        Set set18 = set17;
                                                        if (format19.isAudio() && (((str55 = format19.url) != null && !StringsKt.isBlank(str55)) || (((str56 = format19.signatureCipher) != null && !StringsKt.isBlank(str56)) || ((str57 = format19.cipher) != null && !StringsKt.isBlank(str57))))) {
                                                            arrayList9.add(obj25);
                                                        }
                                                        size7 = i36;
                                                        i21 = i37;
                                                        set17 = set18;
                                                    }
                                                    Set set19 = set17;
                                                    PlayerResponse.StreamingData.Format formatSelectBestAudioFormat4 = FormatSelectorsKt.selectBestAudioFormat(arrayList9, audioQuality11, false);
                                                    boolean zAreEqual = Intrinsics.areEqual(formatSelectBestAudioFormat2 != null ? Boxing.boxInt(formatSelectBestAudioFormat2.itag) : null, formatSelectBestAudioFormat4 != null ? Boxing.boxInt(formatSelectBestAudioFormat4.itag) : null);
                                                    formatSelectBestVideoFormat = FormatSelectorsKt.selectBestVideoFormat(2160, list23, true);
                                                    EmptyIterator emptyIterator = EmptyIterator.INSTANCE;
                                                    if (formatSelectBestVideoFormat != null) {
                                                        PlayerResponse.StreamingData.Format format20 = hasReadyVideoUrl(formatSelectBestVideoFormat) ? formatSelectBestVideoFormat : null;
                                                        if (format20 != null) {
                                                            format15 = format20;
                                                        }
                                                        if (formatSelectBestAudioFormat2 == null && zAreEqual) {
                                                            String str81 = formatSelectBestAudioFormat2.url;
                                                            if (str81 == null) {
                                                                str81 = "";
                                                            }
                                                            String strAppendClientPlaybackNonce4 = PlaybackNonceKt.appendClientPlaybackNonce(withPoToken(str81, str70), str8);
                                                            if (isAllowedMediaUrl(strAppendClientPlaybackNonce4)) {
                                                                list19 = list23;
                                                                String strAppendClientPlaybackNonce5 = (format15 == null || (str54 = format15.url) == null || (strWithPoToken3 = withPoToken(str54, str70)) == null) ? null : PlaybackNonceKt.appendClientPlaybackNonce(strWithPoToken3, str8);
                                                                if (!regex4.containsMatchIn(strAppendClientPlaybackNonce4)) {
                                                                    if (strAppendClientPlaybackNonce5 != null) {
                                                                        regex = regex4;
                                                                        if (regex4.containsMatchIn(strAppendClientPlaybackNonce5)) {
                                                                            it9 = it10;
                                                                            str25 = str12;
                                                                            z26 = zAreEqual;
                                                                            pathKt$$ExternalSyntheticBUOutline09 = pathKt$$ExternalSyntheticBUOutline02;
                                                                            str51 = str49;
                                                                            c012017 = c0120110;
                                                                            str26 = str14;
                                                                            playerConfig12 = playerConfig16;
                                                                            defaultMediaClock8 = defaultMediaClock11;
                                                                            coroutineSingletons9 = coroutineSingletons11;
                                                                            list20 = list25;
                                                                            playerResponse7 = playerResponse10;
                                                                            clientResult4 = clientResult10;
                                                                            contentHints5 = contentHints11;
                                                                            str52 = str15;
                                                                            obj7 = obj4;
                                                                            str9 = str79;
                                                                            playbackTrackingData10 = playbackTrackingData9;
                                                                            z4 = z25;
                                                                            i22 = i19;
                                                                            if (z4) {
                                                                                pathKt$$ExternalSyntheticBUOutline05 = pathKt$$ExternalSyntheticBUOutline09;
                                                                                obj18 = obj7;
                                                                                long epochMilliseconds2 = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                                                                                ArrayList arrayList10 = new ArrayList();
                                                                                str28 = str52;
                                                                                int size11 = arrayListPlus.size();
                                                                                int i38 = 0;
                                                                                while (i38 < size11) {
                                                                                    Object obj26 = arrayListPlus.get(i38);
                                                                                    i38++;
                                                                                    ArrayList arrayList11 = arrayListPlus;
                                                                                    if (((PlayerResponse.StreamingData.Format) obj26).width == null) {
                                                                                        arrayList10.add(obj26);
                                                                                    }
                                                                                    arrayListPlus = arrayList11;
                                                                                }
                                                                                PlayerResponse.StreamingData.Format formatSelectBestAudioFormat5 = FormatSelectorsKt.selectBestAudioFormat(arrayList10, audioQuality11, false);
                                                                                List listListOf2 = formatSelectBestAudioFormat5 != null ? CollectionsKt__IterablesKt.listOf(formatSelectBestAudioFormat5) : arrayList10;
                                                                                PlayerResponse.StreamingData.Format formatSelectBestVideoFormat3 = FormatSelectorsKt.selectBestVideoFormat(2160, list19, false);
                                                                                if (formatSelectBestVideoFormat3 == null || !hasReadyVideoUrl(formatSelectBestVideoFormat3)) {
                                                                                    ArrayList arrayList12 = new ArrayList();
                                                                                    emptyIterator.getClass();
                                                                                    formatSelectBestVideoFormat2 = FormatSelectorsKt.selectBestVideoFormat(2160, arrayList12, true);
                                                                                } else {
                                                                                    formatSelectBestVideoFormat2 = null;
                                                                                }
                                                                                ArrayList arrayListFilterNotNull = ArraysKt.filterNotNull(new PlayerResponse.StreamingData.Format[]{formatSelectBestVideoFormat3, formatSelectBestVideoFormat2});
                                                                                ArrayList arrayListPlus2 = CollectionsKt.plus((Iterable) arrayListFilterNotNull, (Collection) listListOf2);
                                                                                ref$ObjectRef = new Ref$ObjectRef();
                                                                                boolean z31 = z4;
                                                                                String str82 = playerConfig12.playerUrl;
                                                                                c012017.L$0 = str9;
                                                                                c012017.L$1 = contentHints5;
                                                                                String str83 = str9;
                                                                                c012017.L$2 = set16;
                                                                                c012017.L$3 = str8;
                                                                                c012017.L$4 = playerConfig12;
                                                                                c012017.L$5 = audioQuality11;
                                                                                c012017.L$6 = defaultMediaClock8;
                                                                                c012017.L$10 = list20;
                                                                                c012017.L$11 = it9;
                                                                                c012017.L$12 = clientResult4;
                                                                                PlayerResponse playerResponse13 = playerResponse7;
                                                                                c012017.L$13 = playerResponse13;
                                                                                Iterator it11 = it9;
                                                                                c012017.L$14 = null;
                                                                                c012017.L$15 = playbackTrackingData10;
                                                                                c012017.L$17 = list18;
                                                                                c012017.L$18 = null;
                                                                                c012017.L$19 = set19;
                                                                                c012017.L$20 = null;
                                                                                c012017.L$21 = null;
                                                                                c012017.L$25 = null;
                                                                                c012017.L$26 = arrayList10;
                                                                                c012017.L$27 = null;
                                                                                c012017.L$28 = listListOf2;
                                                                                c012017.L$29 = null;
                                                                                c012017.L$30 = null;
                                                                                c012017.L$31 = null;
                                                                                c012017.L$32 = arrayListFilterNotNull;
                                                                                c012017.L$33 = arrayListPlus2;
                                                                                c012017.L$34 = ref$ObjectRef;
                                                                                c012017.L$35 = ref$ObjectRef;
                                                                                c012017.L$37 = null;
                                                                                c012017.L$40 = null;
                                                                                c012017.L$41 = null;
                                                                                c012017.L$42 = null;
                                                                                c012017.L$44 = null;
                                                                                c012017.L$45 = null;
                                                                                c012017.L$46 = null;
                                                                                c012017.J$0 = j21;
                                                                                c012017.Z$0 = z31;
                                                                                PlayerConfig playerConfig18 = playerConfig12;
                                                                                DefaultMediaClock defaultMediaClock12 = defaultMediaClock8;
                                                                                c012017.J$1 = j22;
                                                                                c012017.Z$1 = zRequiresBoundedMediaRange;
                                                                                c012017.I$0 = i31;
                                                                                c012017.I$1 = i22;
                                                                                c012017.I$2 = 0;
                                                                                List list26 = list20;
                                                                                boolean z32 = z26;
                                                                                c012017.Z$2 = z32;
                                                                                c012017.Z$3 = false;
                                                                                c012017.J$2 = epochMilliseconds2;
                                                                                c012017.label = 5;
                                                                                Object objProcessFormats2 = youTubeCipherService3.processFormats(str82, arrayListPlus2, c012017);
                                                                                CoroutineSingletons coroutineSingletons12 = coroutineSingletons9;
                                                                                if (objProcessFormats2 == coroutineSingletons12) {
                                                                                    return coroutineSingletons12;
                                                                                }
                                                                                z13 = z32;
                                                                                playerConfig6 = playerConfig18;
                                                                                z14 = zRequiresBoundedMediaRange;
                                                                                z16 = z31;
                                                                                it4 = it11;
                                                                                j12 = j21;
                                                                                youTubeCipherService = youTubeCipherService3;
                                                                                j13 = j22;
                                                                                list8 = listListOf2;
                                                                                arrayList = arrayListPlus2;
                                                                                ref$ObjectRef2 = ref$ObjectRef;
                                                                                i5 = i31;
                                                                                defaultMediaClock7 = defaultMediaClock12;
                                                                                i4 = i22;
                                                                                list11 = list26;
                                                                                playbackTrackingData4 = playbackTrackingData10;
                                                                                z15 = false;
                                                                                arrayList2 = arrayListFilterNotNull;
                                                                                set6 = set19;
                                                                                set7 = set16;
                                                                                obj10 = objProcessFormats2;
                                                                                playerResponse4 = playerResponse13;
                                                                                coroutineSingletons5 = coroutineSingletons12;
                                                                                audioQuality7 = audioQuality11;
                                                                                i6 = 0;
                                                                                j14 = epochMilliseconds2;
                                                                                list9 = arrayList10;
                                                                                list10 = list18;
                                                                                c012015 = c012017;
                                                                                str27 = str83;
                                                                                ref$ObjectRef2.element = obj10;
                                                                                size2 = arrayList2.size();
                                                                                i12 = 0;
                                                                                while (true) {
                                                                                    if (i12 >= size2) {
                                                                                        Object obj27 = arrayList2.get(i12);
                                                                                        int i39 = i12 + 1;
                                                                                        i15 = size2;
                                                                                        PlayerResponse.StreamingData.Format format21 = (PlayerResponse.StreamingData.Format) obj27;
                                                                                        arrayList5 = arrayList2;
                                                                                        Iterator it12 = ((Iterable) ref$ObjectRef.element).iterator();
                                                                                        while (true) {
                                                                                            if (it12.hasNext()) {
                                                                                                next = it12.next();
                                                                                                Iterator it13 = it12;
                                                                                                PlayerResponse.StreamingData.Format format22 = (PlayerResponse.StreamingData.Format) next;
                                                                                                i16 = i39;
                                                                                                i9 = i6;
                                                                                                if (format22.itag != format21.itag || format22.width == null || !hasReadyVideoUrl(format22)) {
                                                                                                    it12 = it13;
                                                                                                    i39 = i16;
                                                                                                    i6 = i9;
                                                                                                }
                                                                                            } else {
                                                                                                i16 = i39;
                                                                                                i9 = i6;
                                                                                                next = 0;
                                                                                            }
                                                                                        }
                                                                                        format11 = next;
                                                                                        if (format11 == null) {
                                                                                            size2 = i15;
                                                                                            arrayList2 = arrayList5;
                                                                                            i12 = i16;
                                                                                            i6 = i9;
                                                                                        }
                                                                                    } else {
                                                                                        i9 = i6;
                                                                                        format11 = null;
                                                                                    }
                                                                                }
                                                                                playbackTrackingData5 = playbackTrackingData4;
                                                                                Object obj28 = obj;
                                                                                obj12 = obj28;
                                                                                clientResult7 = clientResult4;
                                                                                String str84 = str28;
                                                                                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline012 = pathKt$$ExternalSyntheticBUOutline05;
                                                                                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline012, str84, "cipher processing completed", MapsKt__MapsKt.mapOf(ResultKt.to(obj18, clientResult4.clientName), ResultKt.to("requestedCount", String.valueOf(arrayList.size())), ResultKt.to(obj28, String.valueOf(((List) ref$ObjectRef.element).size())), ResultKt.to(obj17, String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j14))), 4);
                                                                                Iterable iterable = (Iterable) ref$ObjectRef.element;
                                                                                ArrayList arrayList13 = new ArrayList();
                                                                                for (Object obj29 : iterable) {
                                                                                    if (((PlayerResponse.StreamingData.Format) obj29).isAudio()) {
                                                                                        arrayList13.add(obj29);
                                                                                    }
                                                                                }
                                                                                ref$ObjectRef5 = new Ref$ObjectRef();
                                                                                ArrayList arrayList14 = new ArrayList();
                                                                                pathKt$$ExternalSyntheticBUOutline06 = pathKt$$ExternalSyntheticBUOutline012;
                                                                                size3 = arrayList13.size();
                                                                                str30 = str84;
                                                                                i13 = 0;
                                                                                while (i13 < size3) {
                                                                                    int i40 = size3;
                                                                                    Object obj30 = arrayList13.get(i13);
                                                                                    i13++;
                                                                                    ArrayList arrayList15 = arrayList13;
                                                                                    String str85 = ((PlayerResponse.StreamingData.Format) obj30).url;
                                                                                    if (str85 != null && !StringsKt.isBlank(str85)) {
                                                                                        arrayList14.add(obj30);
                                                                                    }
                                                                                    size3 = i40;
                                                                                    arrayList13 = arrayList15;
                                                                                }
                                                                                ArrayList arrayList16 = arrayList13;
                                                                                ref$ObjectRef5.element = arrayList14;
                                                                                arrayList4 = new ArrayList();
                                                                                size4 = arrayList14.size();
                                                                                i14 = 0;
                                                                                while (i14 < size4) {
                                                                                    int i41 = size4;
                                                                                    Object obj31 = arrayList14.get(i14);
                                                                                    i14++;
                                                                                    ArrayList arrayList17 = arrayList14;
                                                                                    if (set6.contains(Boxing.boxInt(((PlayerResponse.StreamingData.Format) obj31).itag))) {
                                                                                        arrayList4.add(obj31);
                                                                                    }
                                                                                    size4 = i41;
                                                                                    arrayList14 = arrayList17;
                                                                                }
                                                                                formatSelectBestAudioFormat = FormatSelectorsKt.selectBestAudioFormat(!arrayList4.isEmpty() ? (List) ref$ObjectRef5.element : arrayList4, audioQuality7, true);
                                                                                if (formatSelectBestAudioFormat == null || list8.size() == list9.size()) {
                                                                                    PlayerConfig playerConfig19 = playerConfig6;
                                                                                    str34 = str30;
                                                                                    pathKt$$ExternalSyntheticBUOutline07 = pathKt$$ExternalSyntheticBUOutline06;
                                                                                    z18 = z14;
                                                                                    i8 = i5;
                                                                                    j18 = j12;
                                                                                    format6 = format11;
                                                                                    Iterator it14 = it4;
                                                                                    AudioQuality audioQuality12 = audioQuality7;
                                                                                    Set set20 = set6;
                                                                                    obj14 = obj18;
                                                                                    obj13 = obj12;
                                                                                    format8 = formatSelectBestAudioFormat;
                                                                                    list15 = list11;
                                                                                    clientResult6 = clientResult7;
                                                                                    arrayList3 = arrayList4;
                                                                                    obj17 = obj17;
                                                                                    c012016 = c012015;
                                                                                    contentHints7 = contentHints5;
                                                                                    audioQuality9 = audioQuality12;
                                                                                    j20 = j14;
                                                                                    playerConfig9 = playerConfig19;
                                                                                    z23 = z16;
                                                                                    i10 = i4;
                                                                                    j19 = j13;
                                                                                    z22 = z15;
                                                                                    set8 = set7;
                                                                                    list13 = arrayList16;
                                                                                    it6 = it14;
                                                                                    coroutineSingletons7 = coroutineSingletons5;
                                                                                    str36 = str27;
                                                                                    str35 = str8;
                                                                                    list14 = list10;
                                                                                    set10 = set20;
                                                                                    ref$ObjectRef3 = ref$ObjectRef5;
                                                                                    boolean z33 = z13;
                                                                                    int i42 = i9;
                                                                                    long j25 = j18;
                                                                                    boolean z34 = z18;
                                                                                    int i43 = i8;
                                                                                    DefaultMediaClock defaultMediaClock13 = defaultMediaClock7;
                                                                                    playerResponse5 = playerResponse4;
                                                                                    playbackTrackingData7 = playbackTrackingData5;
                                                                                    PlayerResponse.StreamingData.Format format23 = format6;
                                                                                    String str86 = clientResult6.streamingDataPoToken;
                                                                                    it7 = it6;
                                                                                    String str87 = clientResult6.clientName;
                                                                                    if (format8 != null) {
                                                                                        String str88 = format8.url;
                                                                                        String strAppendClientPlaybackNonce6 = (str88 == null || (strWithPoToken2 = withPoToken(str88, str86)) == null) ? null : PlaybackNonceKt.appendClientPlaybackNonce(strWithPoToken2, str35);
                                                                                        if (strAppendClientPlaybackNonce6 == null || StringsKt.isBlank(strAppendClientPlaybackNonce6)) {
                                                                                            String str89 = str36;
                                                                                            List list27 = list15;
                                                                                            Object obj32 = obj14;
                                                                                            c012012 = c012016;
                                                                                            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline013 = pathKt$$ExternalSyntheticBUOutline07;
                                                                                            AudioQuality audioQuality13 = audioQuality9;
                                                                                            String str90 = str34;
                                                                                            Object obj33 = obj16;
                                                                                            Object obj34 = obj17;
                                                                                            CoroutineSingletons coroutineSingletons13 = coroutineSingletons7;
                                                                                            String str91 = str3;
                                                                                            boolean z35 = z23;
                                                                                            long j26 = j19;
                                                                                            ContentHints contentHints12 = contentHints7;
                                                                                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline013, str90, "selected audio candidate unavailable", MapsKt__MapsKt.mapOf(ResultKt.to(obj32, str87)), 4);
                                                                                            str3 = str91;
                                                                                            obj6 = obj34;
                                                                                            obj2 = obj33;
                                                                                            defaultMediaClock3 = defaultMediaClock13;
                                                                                            str7 = str90;
                                                                                            audioQuality3 = audioQuality13;
                                                                                            obj4 = obj32;
                                                                                            innerTubeExtractor3 = this;
                                                                                            z4 = z35;
                                                                                            it = it7;
                                                                                            list2 = list27;
                                                                                            j4 = j25;
                                                                                            j5 = j26;
                                                                                            str65 = str26;
                                                                                            str64 = str25;
                                                                                            pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline013;
                                                                                            coroutineSingletons = coroutineSingletons13;
                                                                                            str8 = str35;
                                                                                            playerConfig3 = playerConfig9;
                                                                                            contentHints3 = contentHints12;
                                                                                            obj = obj13;
                                                                                            str9 = str89;
                                                                                            set3 = set8;
                                                                                            while (it.hasNext()) {
                                                                                            }
                                                                                        } else if (isAllowedMediaUrl(strAppendClientPlaybackNonce6)) {
                                                                                            pathKt$$ExternalSyntheticBUOutline08 = pathKt$$ExternalSyntheticBUOutline07;
                                                                                            strAppendClientPlaybackNonce = (format23 == null || (str40 = format23.url) == null || (strWithPoToken = withPoToken(str40, str86)) == null) ? null : PlaybackNonceKt.appendClientPlaybackNonce(strWithPoToken, str35);
                                                                                            contentHints7.getClass();
                                                                                            Long lExtractExpire = extractExpire(strAppendClientPlaybackNonce6);
                                                                                            list16 = list15;
                                                                                            obj4 = obj14;
                                                                                            if (lExtractExpire != null) {
                                                                                                long jLongValue = lExtractExpire.longValue();
                                                                                                Instant instant4 = Instant.MIN;
                                                                                                audioQuality10 = audioQuality9;
                                                                                                instantFromEpochSeconds = Path.Companion.fromEpochSeconds(jLongValue, 0L);
                                                                                            } else {
                                                                                                audioQuality10 = audioQuality9;
                                                                                                instantFromEpochSeconds = null;
                                                                                            }
                                                                                            ContentHints contentHints13 = contentHints7;
                                                                                            str37 = str34;
                                                                                            innerTubeExtractor = this;
                                                                                            LinkedHashMap linkedHashMapBuildHeaders2 = innerTubeExtractor.buildHeaders(str87, clientResult6.userAgent, strAppendClientPlaybackNonce6, Intrinsics.areEqual(contentHints13.isUploaded, Boolean.TRUE) && !clientResult6.bearerAuthenticated);
                                                                                            Long l8 = format8.contentLength;
                                                                                            c012016.L$0 = str36;
                                                                                            c012016.L$1 = contentHints13;
                                                                                            c012016.L$2 = set8;
                                                                                            c012016.L$3 = str35;
                                                                                            c012016.L$4 = playerConfig9;
                                                                                            AudioQuality audioQuality14 = audioQuality10;
                                                                                            c012016.L$5 = audioQuality14;
                                                                                            c012016.L$6 = defaultMediaClock13;
                                                                                            String str92 = str36;
                                                                                            c012016.L$10 = list16;
                                                                                            c012016.L$11 = it7;
                                                                                            c012016.L$12 = clientResult6;
                                                                                            c012016.L$13 = playerResponse5;
                                                                                            c012016.L$14 = null;
                                                                                            c012016.L$15 = playbackTrackingData7;
                                                                                            c012016.L$17 = list14;
                                                                                            c012016.L$18 = null;
                                                                                            Set set21 = set10;
                                                                                            c012016.L$19 = set21;
                                                                                            c012016.L$20 = null;
                                                                                            c012016.L$21 = null;
                                                                                            c012016.L$25 = null;
                                                                                            c012016.L$26 = null;
                                                                                            c012016.L$27 = null;
                                                                                            c012016.L$28 = null;
                                                                                            c012016.L$29 = null;
                                                                                            c012016.L$30 = null;
                                                                                            c012016.L$31 = null;
                                                                                            c012016.L$32 = null;
                                                                                            c012016.L$33 = null;
                                                                                            c012016.L$34 = null;
                                                                                            c012016.L$35 = format23;
                                                                                            c012016.L$37 = null;
                                                                                            c012016.L$40 = format8;
                                                                                            c012016.L$41 = strAppendClientPlaybackNonce6;
                                                                                            c012016.L$42 = strAppendClientPlaybackNonce;
                                                                                            c012016.L$44 = instantFromEpochSeconds;
                                                                                            c012016.L$45 = linkedHashMapBuildHeaders2;
                                                                                            c012016.J$0 = j25;
                                                                                            boolean z36 = z23;
                                                                                            c012016.Z$0 = z36;
                                                                                            long j27 = j19;
                                                                                            c012016.J$1 = j27;
                                                                                            c012016.Z$1 = z34;
                                                                                            c012016.I$0 = i43;
                                                                                            c012016.I$1 = i10;
                                                                                            c012016.I$2 = i42;
                                                                                            c012016.Z$2 = z33;
                                                                                            c012016.Z$3 = z22;
                                                                                            c012016.J$2 = j20;
                                                                                            c012016.label = 7;
                                                                                            C01201 c0120111 = c012016;
                                                                                            objResolveBoundedContentLength2 = innerTubeExtractor.resolveBoundedContentLength(l8, strAppendClientPlaybackNonce6, linkedHashMapBuildHeaders2, z34, c0120111);
                                                                                            z24 = z34;
                                                                                            c012012 = c0120111;
                                                                                            coroutineSingletons8 = coroutineSingletons7;
                                                                                            if (objResolveBoundedContentLength2 == coroutineSingletons8) {
                                                                                                return coroutineSingletons8;
                                                                                            }
                                                                                            defaultMediaClock3 = defaultMediaClock13;
                                                                                            format9 = format8;
                                                                                            audioQuality3 = audioQuality14;
                                                                                            z4 = z36;
                                                                                            j4 = j25;
                                                                                            j5 = j27;
                                                                                            format10 = format23;
                                                                                            set11 = set21;
                                                                                            str38 = str35;
                                                                                            contentHints3 = contentHints13;
                                                                                            set3 = set8;
                                                                                            map = linkedHashMapBuildHeaders2;
                                                                                            str39 = strAppendClientPlaybackNonce6;
                                                                                            playerConfig3 = playerConfig9;
                                                                                            str9 = str92;
                                                                                            l4 = (Long) objResolveBoundedContentLength2;
                                                                                            if (z24 || l4 != null) {
                                                                                                str59 = str37;
                                                                                                pathKt$$ExternalSyntheticBUOutline010 = pathKt$$ExternalSyntheticBUOutline08;
                                                                                                obj15 = obj4;
                                                                                                contentHints3.getClass();
                                                                                                z27 = z24;
                                                                                                str60 = str39;
                                                                                                l5 = l4;
                                                                                                instant3 = instantFromEpochSeconds;
                                                                                                contentHints10 = contentHints3;
                                                                                                str61 = str9;
                                                                                                set14 = set11;
                                                                                                list21 = list14;
                                                                                                playbackTrackingData11 = playbackTrackingData7;
                                                                                                playerResponse9 = playerResponse5;
                                                                                                l6 = null;
                                                                                                Map map2 = map;
                                                                                                String str93 = strAppendClientPlaybackNonce;
                                                                                                if (z27) {
                                                                                                    contentHints10.getClass();
                                                                                                }
                                                                                                long epochMilliseconds3 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j4;
                                                                                                int i44 = format9.itag;
                                                                                                String str94 = format9.mimeType;
                                                                                                boolean zContains = set14.contains(Boxing.boxInt(i44));
                                                                                                String str95 = clientResult6.clientName;
                                                                                                String str96 = clientResult6.clientName;
                                                                                                pathKt$$ExternalSyntheticBUOutline010.log(new InnerTubeLogEvent(InnerTubeLogLevel.INFO, str59, "stream selected", MapsKt__MapsKt.mapOf(ResultKt.to(obj15, str95), ResultKt.to(obj16, clientResult6.profileId), ResultKt.to(obj17, String.valueOf(epochMilliseconds3)), ResultKt.to("direct", String.valueOf(zContains)), ResultKt.to(str25, String.valueOf(z27)))));
                                                                                                playerConfig13 = playerResponse9.playerConfig;
                                                                                                if (playerConfig13 == null || (audioConfig4 = playerConfig13.audioConfig) == null || (d3 = audioConfig4.loudnessDb) == null) {
                                                                                                    d3 = format9.loudnessDb;
                                                                                                }
                                                                                                String str97 = str3;
                                                                                                ExtractedStream extractedStream3 = new ExtractedStream(str61, str60, map2, d3, instant3, l5, format9.itag, StringsKt.trim(StringsKt.substringBefore$default(str94, str97)).toString(), extractCodecs(str94), Boxing.boxInt(format9.bitrate), format9.audioSampleRate, str96, clientResult6.profileId, z27, UuidKt.mediaRangeChunkSize(str96), UuidKt.usesChunkedMediaRanges(str96), playbackTrackingData11, defaultMediaClock3.snapshot(), str93, format10 != null ? format10.width : null, format10 != null ? format10.height : null, (format10 == null || (str63 = format10.mimeType) == null) ? null : StringsKt.trim(StringsKt.substringBefore$default(str63, str97)).toString(), (format10 == null || (str62 = format10.mimeType) == null) ? null : extractCodecs(str62), format10 != null ? Boxing.boxInt(format10.bitrate) : null, format10 != null ? Boxing.boxInt(format10.itag) : null, l6, null, null, list21, 201326592);
                                                                                                withResponseMetadata(extractedStream3, playerResponse9);
                                                                                                return extractedStream3;
                                                                                            }
                                                                                            str7 = str37;
                                                                                            pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline08;
                                                                                            String str98 = str26;
                                                                                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str7, str98, MapsKt__MapsKt.mapOf(ResultKt.to(obj4, clientResult6.clientName)), 4);
                                                                                            coroutineSingletons = coroutineSingletons8;
                                                                                            innerTubeExtractor3 = innerTubeExtractor;
                                                                                            obj2 = obj16;
                                                                                            obj = obj13;
                                                                                            it = it7;
                                                                                            list2 = list16;
                                                                                            str8 = str38;
                                                                                            str64 = str25;
                                                                                            str65 = str98;
                                                                                            obj6 = obj17;
                                                                                            while (it.hasNext()) {
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline07, str34, "audio candidate unavailable", MapsKt__MapsKt.mapOf(ResultKt.to(obj14, str87), ResultKt.to("totalCount", String.valueOf(list13.size())), ResultKt.to("urlCount", String.valueOf(((List) ref$ObjectRef3.element).size())), ResultKt.to("directCount", String.valueOf(arrayList3.size()))), 4);
                                                                                    }
                                                                                    String str99 = str36;
                                                                                    List list28 = list15;
                                                                                    c012012 = c012016;
                                                                                    PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline014 = pathKt$$ExternalSyntheticBUOutline07;
                                                                                    str3 = str3;
                                                                                    obj6 = obj17;
                                                                                    obj2 = obj16;
                                                                                    defaultMediaClock3 = defaultMediaClock13;
                                                                                    str7 = str34;
                                                                                    audioQuality3 = audioQuality9;
                                                                                    obj4 = obj14;
                                                                                    innerTubeExtractor3 = this;
                                                                                    z4 = z23;
                                                                                    it = it7;
                                                                                    list2 = list28;
                                                                                    j4 = j25;
                                                                                    j5 = j19;
                                                                                    str65 = str26;
                                                                                    str64 = str25;
                                                                                    pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline014;
                                                                                    coroutineSingletons = coroutineSingletons7;
                                                                                    str8 = str35;
                                                                                    playerConfig3 = playerConfig9;
                                                                                    contentHints3 = contentHints7;
                                                                                    obj = obj13;
                                                                                    str9 = str99;
                                                                                    set3 = set8;
                                                                                    while (it.hasNext()) {
                                                                                    }
                                                                                } else {
                                                                                    long epochMilliseconds4 = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                                                                                    String str100 = playerConfig6.playerUrl;
                                                                                    c012015.L$0 = str27;
                                                                                    c012015.L$1 = contentHints5;
                                                                                    c012015.L$2 = set7;
                                                                                    c012015.L$3 = str8;
                                                                                    c012015.L$4 = playerConfig6;
                                                                                    c012015.L$5 = audioQuality7;
                                                                                    c012015.L$6 = defaultMediaClock7;
                                                                                    c012015.L$10 = list11;
                                                                                    it5 = it4;
                                                                                    c012015.L$11 = it5;
                                                                                    clientResult5 = clientResult7;
                                                                                    c012015.L$12 = clientResult5;
                                                                                    AudioQuality audioQuality15 = audioQuality7;
                                                                                    c012015.L$13 = playerResponse4;
                                                                                    c012015.L$14 = null;
                                                                                    c012015.L$15 = playbackTrackingData5;
                                                                                    c012015.L$17 = list10;
                                                                                    c012015.L$18 = null;
                                                                                    c012015.L$19 = set6;
                                                                                    c012015.L$20 = null;
                                                                                    c012015.L$21 = null;
                                                                                    c012015.L$25 = null;
                                                                                    c012015.L$26 = null;
                                                                                    c012015.L$27 = null;
                                                                                    c012015.L$28 = null;
                                                                                    c012015.L$29 = null;
                                                                                    c012015.L$30 = null;
                                                                                    c012015.L$31 = null;
                                                                                    c012015.L$32 = null;
                                                                                    c012015.L$33 = null;
                                                                                    c012015.L$34 = ref$ObjectRef;
                                                                                    c012015.L$35 = format11;
                                                                                    format6 = format11;
                                                                                    c012015.L$37 = ref$ObjectRef5;
                                                                                    c012015.L$40 = null;
                                                                                    c012015.L$41 = ref$ObjectRef;
                                                                                    Set set22 = set6;
                                                                                    PlayerConfig playerConfig20 = playerConfig6;
                                                                                    long j28 = j12;
                                                                                    c012015.J$0 = j28;
                                                                                    boolean z37 = z16;
                                                                                    c012015.Z$0 = z37;
                                                                                    j18 = j28;
                                                                                    long j29 = j13;
                                                                                    c012015.J$1 = j29;
                                                                                    boolean z38 = z14;
                                                                                    c012015.Z$1 = z38;
                                                                                    z18 = z38;
                                                                                    int i45 = i5;
                                                                                    c012015.I$0 = i45;
                                                                                    i8 = i45;
                                                                                    int i46 = i4;
                                                                                    c012015.I$1 = i46;
                                                                                    c012015.I$2 = i9;
                                                                                    c012015.Z$2 = z13;
                                                                                    boolean z39 = z15;
                                                                                    c012015.Z$3 = z39;
                                                                                    long j30 = j14;
                                                                                    c012015.J$2 = j30;
                                                                                    c012015.J$3 = epochMilliseconds4;
                                                                                    c012015.label = 6;
                                                                                    youTubeCipherService4 = youTubeCipherService;
                                                                                    Object objProcessFormats3 = youTubeCipherService4.processFormats(str100, list9, c012015);
                                                                                    coroutineSingletons6 = coroutineSingletons5;
                                                                                    if (objProcessFormats3 == coroutineSingletons6) {
                                                                                        return coroutineSingletons6;
                                                                                    }
                                                                                    j16 = epochMilliseconds4;
                                                                                    j15 = j30;
                                                                                    audioQuality8 = audioQuality15;
                                                                                    i7 = i46;
                                                                                    j17 = j29;
                                                                                    z17 = z39;
                                                                                    set8 = set7;
                                                                                    set9 = set22;
                                                                                    str29 = str8;
                                                                                    contentHints6 = contentHints5;
                                                                                    playerConfig7 = playerConfig20;
                                                                                    ref$ObjectRef3 = ref$ObjectRef5;
                                                                                    obj11 = objProcessFormats3;
                                                                                    c012018 = c012015;
                                                                                    ref$ObjectRef4 = ref$ObjectRef;
                                                                                    z19 = z37;
                                                                                    list12 = list11;
                                                                                    ref$ObjectRef4.element = obj11;
                                                                                    Object obj35 = obj18;
                                                                                    youTubeCipherService = youTubeCipherService4;
                                                                                    Object obj36 = obj12;
                                                                                    obj13 = obj36;
                                                                                    int i47 = i7;
                                                                                    Object obj37 = obj17;
                                                                                    Iterator it15 = it5;
                                                                                    String str101 = str27;
                                                                                    String str102 = str30;
                                                                                    pathKt$$ExternalSyntheticBUOutline07 = pathKt$$ExternalSyntheticBUOutline06;
                                                                                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline07, str102, "cipher fallback completed", MapsKt__MapsKt.mapOf(ResultKt.to(obj35, clientResult5.clientName), ResultKt.to(obj36, String.valueOf(((List) ref$ObjectRef.element).size())), ResultKt.to(obj37, String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j16))), 4);
                                                                                    List list29 = (List) ref$ObjectRef.element;
                                                                                    ArrayList arrayList18 = new ArrayList();
                                                                                    for (Object obj38 : list29) {
                                                                                        List list30 = list29;
                                                                                        String str103 = ((PlayerResponse.StreamingData.Format) obj38).url;
                                                                                        if (str103 != null && !StringsKt.isBlank(str103)) {
                                                                                            arrayList18.add(obj38);
                                                                                        }
                                                                                        list29 = list30;
                                                                                    }
                                                                                    List list31 = list29;
                                                                                    ref$ObjectRef3.element = arrayList18;
                                                                                    ArrayList arrayList19 = new ArrayList();
                                                                                    size = arrayList18.size();
                                                                                    i11 = 0;
                                                                                    while (i11 < size) {
                                                                                        int i48 = size;
                                                                                        Object obj39 = arrayList18.get(i11);
                                                                                        i11++;
                                                                                        ArrayList arrayList20 = arrayList18;
                                                                                        if (set9.contains(Boxing.boxInt(((PlayerResponse.StreamingData.Format) obj39).itag))) {
                                                                                            arrayList19.add(obj39);
                                                                                        }
                                                                                        size = i48;
                                                                                        arrayList18 = arrayList20;
                                                                                    }
                                                                                    PlayerResponse.StreamingData.Format formatSelectBestAudioFormat6 = FormatSelectorsKt.selectBestAudioFormat(!arrayList19.isEmpty() ? (List) ref$ObjectRef3.element : arrayList19, audioQuality8, true);
                                                                                    it6 = it15;
                                                                                    arrayList3 = arrayList19;
                                                                                    i10 = i47;
                                                                                    list13 = list31;
                                                                                    obj17 = obj37;
                                                                                    z23 = z19;
                                                                                    c012016 = c012018;
                                                                                    str34 = str102;
                                                                                    list14 = list10;
                                                                                    z22 = z17;
                                                                                    playerConfig9 = playerConfig7;
                                                                                    str35 = str29;
                                                                                    contentHints7 = contentHints6;
                                                                                    j19 = j17;
                                                                                    j20 = j15;
                                                                                    coroutineSingletons7 = coroutineSingletons6;
                                                                                    audioQuality9 = audioQuality8;
                                                                                    set10 = set9;
                                                                                    obj14 = obj35;
                                                                                    clientResult6 = clientResult5;
                                                                                    list15 = list12;
                                                                                    str36 = str101;
                                                                                    format8 = formatSelectBestAudioFormat6;
                                                                                    boolean z332 = z13;
                                                                                    int i422 = i9;
                                                                                    long j252 = j18;
                                                                                    boolean z342 = z18;
                                                                                    int i432 = i8;
                                                                                    DefaultMediaClock defaultMediaClock132 = defaultMediaClock7;
                                                                                    playerResponse5 = playerResponse4;
                                                                                    playbackTrackingData7 = playbackTrackingData5;
                                                                                    PlayerResponse.StreamingData.Format format232 = format6;
                                                                                    String str862 = clientResult6.streamingDataPoToken;
                                                                                    it7 = it6;
                                                                                    String str872 = clientResult6.clientName;
                                                                                    if (format8 != null) {
                                                                                    }
                                                                                    String str992 = str36;
                                                                                    List list282 = list15;
                                                                                    c012012 = c012016;
                                                                                    PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0142 = pathKt$$ExternalSyntheticBUOutline07;
                                                                                    str3 = str3;
                                                                                    obj6 = obj17;
                                                                                    obj2 = obj16;
                                                                                    defaultMediaClock3 = defaultMediaClock132;
                                                                                    str7 = str34;
                                                                                    audioQuality3 = audioQuality9;
                                                                                    obj4 = obj14;
                                                                                    innerTubeExtractor3 = this;
                                                                                    z4 = z23;
                                                                                    it = it7;
                                                                                    list2 = list282;
                                                                                    j4 = j252;
                                                                                    j5 = j19;
                                                                                    str65 = str26;
                                                                                    str64 = str25;
                                                                                    pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline0142;
                                                                                    coroutineSingletons = coroutineSingletons7;
                                                                                    str8 = str35;
                                                                                    playerConfig3 = playerConfig9;
                                                                                    contentHints3 = contentHints7;
                                                                                    obj = obj13;
                                                                                    str9 = str992;
                                                                                    set3 = set8;
                                                                                    while (it.hasNext()) {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline09, str52, "cipher pass deferred", MapsKt__MapsKt.mapOf(ResultKt.to(obj7, str51)), 4);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        regex = regex4;
                                                                    }
                                                                    Long lExtractExpire2 = extractExpire(strAppendClientPlaybackNonce4);
                                                                    if (lExtractExpire2 != null) {
                                                                        long jLongValue2 = lExtractExpire2.longValue();
                                                                        Instant instant5 = Instant.MIN;
                                                                        pathKt$$ExternalSyntheticBUOutline03 = pathKt$$ExternalSyntheticBUOutline02;
                                                                        str53 = strAppendClientPlaybackNonce5;
                                                                        instantFromEpochSeconds2 = Path.Companion.fromEpochSeconds(jLongValue2, 0L);
                                                                    } else {
                                                                        pathKt$$ExternalSyntheticBUOutline03 = pathKt$$ExternalSyntheticBUOutline02;
                                                                        str53 = strAppendClientPlaybackNonce5;
                                                                        instantFromEpochSeconds2 = null;
                                                                    }
                                                                    LinkedHashMap linkedHashMapBuildHeaders3 = innerTubeExtractor2.buildHeaders(str49, str48, strAppendClientPlaybackNonce4, Intrinsics.areEqual(bool, Boolean.TRUE) && !z28);
                                                                    Long l9 = formatSelectBestAudioFormat2.contentLength;
                                                                    c0120110.L$0 = str79;
                                                                    c0120110.L$1 = contentHints11;
                                                                    c0120110.L$2 = set16;
                                                                    c0120110.L$3 = str8;
                                                                    c0120110.L$4 = playerConfig16;
                                                                    c0120110.L$5 = audioQuality11;
                                                                    c0120110.L$6 = defaultMediaClock11;
                                                                    c0120110.L$10 = list25;
                                                                    c0120110.L$11 = it10;
                                                                    clientResult2 = clientResult10;
                                                                    c0120110.L$12 = clientResult2;
                                                                    String str104 = str53;
                                                                    c0120110.L$13 = playerResponse10;
                                                                    c0120110.L$14 = null;
                                                                    PlaybackTrackingData playbackTrackingData13 = playbackTrackingData9;
                                                                    c0120110.L$15 = playbackTrackingData13;
                                                                    c0120110.L$17 = list18;
                                                                    c0120110.L$18 = null;
                                                                    c0120110.L$19 = null;
                                                                    c0120110.L$20 = null;
                                                                    c0120110.L$21 = formatSelectBestAudioFormat2;
                                                                    c0120110.L$25 = format15;
                                                                    c0120110.L$26 = strAppendClientPlaybackNonce4;
                                                                    c0120110.L$27 = str104;
                                                                    c0120110.L$28 = null;
                                                                    c0120110.L$29 = instantFromEpochSeconds2;
                                                                    c0120110.L$30 = linkedHashMapBuildHeaders3;
                                                                    c0120110.L$31 = null;
                                                                    c0120110.L$32 = null;
                                                                    c0120110.L$33 = null;
                                                                    c0120110.L$34 = null;
                                                                    c0120110.L$35 = null;
                                                                    c0120110.L$37 = null;
                                                                    c0120110.L$40 = null;
                                                                    c0120110.L$41 = null;
                                                                    c0120110.L$42 = null;
                                                                    c0120110.L$44 = null;
                                                                    c0120110.L$45 = null;
                                                                    c0120110.L$46 = null;
                                                                    PlayerResponse.StreamingData.Format format24 = format15;
                                                                    c0120110.J$0 = j21;
                                                                    boolean z40 = z25;
                                                                    c0120110.Z$0 = z40;
                                                                    c0120110.J$1 = j22;
                                                                    Instant instant6 = instantFromEpochSeconds2;
                                                                    c0120110.Z$1 = zRequiresBoundedMediaRange;
                                                                    linkedHashMap = linkedHashMapBuildHeaders3;
                                                                    c0120110.I$0 = i31;
                                                                    int i49 = i19;
                                                                    c0120110.I$1 = i49;
                                                                    c0120110.I$2 = 0;
                                                                    c0120110.Z$2 = zAreEqual;
                                                                    c0120110.Z$3 = false;
                                                                    c0120110.label = 3;
                                                                    Object objResolveBoundedContentLength3 = resolveBoundedContentLength(l9, strAppendClientPlaybackNonce4, linkedHashMap, zRequiresBoundedMediaRange, c0120110);
                                                                    coroutineSingletons4 = coroutineSingletons11;
                                                                    if (objResolveBoundedContentLength3 != coroutineSingletons4) {
                                                                        obj8 = objResolveBoundedContentLength3;
                                                                        c012014 = c0120110;
                                                                        z8 = z40;
                                                                        j9 = j22;
                                                                        z9 = zRequiresBoundedMediaRange;
                                                                        str18 = str104;
                                                                        playerConfig5 = playerConfig16;
                                                                        i = i49;
                                                                        instant = instant6;
                                                                        j8 = j21;
                                                                        i3 = 0;
                                                                        list5 = list18;
                                                                        i2 = i31;
                                                                        defaultMediaClock5 = defaultMediaClock11;
                                                                        str19 = str8;
                                                                        contentHints4 = contentHints11;
                                                                        str16 = strAppendClientPlaybackNonce4;
                                                                        playerResponse2 = playerResponse10;
                                                                        set5 = set16;
                                                                        format4 = formatSelectBestAudioFormat2;
                                                                        z7 = zAreEqual;
                                                                        it3 = it10;
                                                                        list6 = list25;
                                                                        playbackTrackingData2 = playbackTrackingData13;
                                                                        z6 = false;
                                                                        audioQuality5 = audioQuality11;
                                                                        format3 = format24;
                                                                        coroutineSingletons3 = coroutineSingletons4;
                                                                        str17 = str79;
                                                                        Long l10 = (Long) obj8;
                                                                        if (z9 || l10 != null) {
                                                                            str21 = str14;
                                                                            str20 = str15;
                                                                            pathKt$$ExternalSyntheticBUOutline04 = pathKt$$ExternalSyntheticBUOutline03;
                                                                            obj9 = obj4;
                                                                            if (z6) {
                                                                                Long l11 = format3 != null ? format3.contentLength : null;
                                                                                if (str18 == null) {
                                                                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Required value was null.");
                                                                                    return null;
                                                                                }
                                                                                c012014.L$0 = str17;
                                                                                c012014.L$1 = contentHints4;
                                                                                str23 = str17;
                                                                                c012014.L$2 = set5;
                                                                                c012014.L$3 = str19;
                                                                                c012014.L$4 = playerConfig5;
                                                                                c012014.L$5 = audioQuality5;
                                                                                c012014.L$6 = defaultMediaClock5;
                                                                                c012014.L$10 = list6;
                                                                                c012014.L$11 = it3;
                                                                                c012014.L$12 = clientResult2;
                                                                                c012014.L$13 = playerResponse2;
                                                                                c012014.L$14 = null;
                                                                                c012014.L$15 = playbackTrackingData2;
                                                                                c012014.L$17 = list5;
                                                                                c012014.L$18 = null;
                                                                                c012014.L$19 = null;
                                                                                c012014.L$20 = null;
                                                                                c012014.L$21 = format4;
                                                                                c012014.L$25 = format3;
                                                                                String str105 = str16;
                                                                                c012014.L$26 = str105;
                                                                                PlayerResponse.StreamingData.Format format25 = format3;
                                                                                c012014.L$27 = str18;
                                                                                PlayerResponse playerResponse14 = playerResponse2;
                                                                                c012014.L$28 = null;
                                                                                Instant instant7 = instant;
                                                                                c012014.L$29 = instant7;
                                                                                c012014.L$30 = linkedHashMap;
                                                                                c012014.L$31 = l10;
                                                                                instant2 = instant7;
                                                                                AudioQuality audioQuality16 = audioQuality5;
                                                                                long j31 = j8;
                                                                                c012014.J$0 = j31;
                                                                                boolean z41 = z8;
                                                                                c012014.Z$0 = z41;
                                                                                long j32 = j9;
                                                                                c012014.J$1 = j32;
                                                                                z12 = z41;
                                                                                c012014.Z$1 = z9;
                                                                                c012014.I$0 = i2;
                                                                                c012014.I$1 = i;
                                                                                c012014.I$2 = i3;
                                                                                c012014.Z$2 = z7;
                                                                                z10 = z6;
                                                                                c012014.Z$3 = z10;
                                                                                j11 = j32;
                                                                                c012014.label = 4;
                                                                                C01201 c0120112 = c012014;
                                                                                objResolveBoundedContentLength = resolveBoundedContentLength(l11, str18, linkedHashMap, z9, c0120112);
                                                                                CoroutineSingletons coroutineSingletons14 = coroutineSingletons3;
                                                                                str22 = str105;
                                                                                coroutineSingletons4 = coroutineSingletons14;
                                                                                str24 = str18;
                                                                                LinkedHashMap linkedHashMap4 = linkedHashMap;
                                                                                z11 = z9;
                                                                                if (objResolveBoundedContentLength != coroutineSingletons4) {
                                                                                    playbackTrackingData3 = playbackTrackingData2;
                                                                                    clientResult3 = clientResult2;
                                                                                    defaultMediaClock6 = defaultMediaClock5;
                                                                                    list7 = list6;
                                                                                    audioQuality6 = audioQuality16;
                                                                                    playerResponse3 = playerResponse14;
                                                                                    j10 = j31;
                                                                                    format5 = format25;
                                                                                    linkedHashMap2 = linkedHashMap4;
                                                                                    c012018 = c0120112;
                                                                                    l = l10;
                                                                                    l3 = l;
                                                                                    l2 = (Long) objResolveBoundedContentLength;
                                                                                    j4 = j10;
                                                                                    c012012 = c012018;
                                                                                    linkedHashMap3 = linkedHashMap2;
                                                                                    playbackTrackingData6 = playbackTrackingData3;
                                                                                    playerResponse2 = playerResponse3;
                                                                                    clientResult2 = clientResult3;
                                                                                    defaultMediaClock3 = defaultMediaClock6;
                                                                                    audioQuality3 = audioQuality6;
                                                                                    z20 = z10;
                                                                                    format7 = format5;
                                                                                    z21 = z11;
                                                                                    List list32 = list5;
                                                                                    playerConfig3 = playerConfig5;
                                                                                    contentHints3 = contentHints4;
                                                                                    str31 = str23;
                                                                                    String str106 = str22;
                                                                                    j5 = j11;
                                                                                    set3 = set5;
                                                                                    Instant instant8 = instant2;
                                                                                    z4 = z12;
                                                                                    String str107 = str24;
                                                                                    if (z21) {
                                                                                    }
                                                                                    long epochMilliseconds5 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j4;
                                                                                    String str108 = clientResult2.clientName;
                                                                                    String str109 = clientResult2.clientName;
                                                                                    pathKt$$ExternalSyntheticBUOutline04.log(new InnerTubeLogEvent(InnerTubeLogLevel.INFO, str20, "direct stream selected", MapsKt__MapsKt.mapOf(ResultKt.to(obj9, str108), ResultKt.to(obj16, clientResult2.profileId), ResultKt.to(obj17, String.valueOf(epochMilliseconds5)), ResultKt.to(str12, String.valueOf(z21)))));
                                                                                    playerConfig8 = playerResponse2.playerConfig;
                                                                                    if (playerConfig8 == null) {
                                                                                        d = format4.loudnessDb;
                                                                                    }
                                                                                    Double d5 = d;
                                                                                    int i50 = format4.itag;
                                                                                    String str110 = format4.mimeType;
                                                                                    String str111 = str3;
                                                                                    ExtractedStream extractedStream4 = new ExtractedStream(str31, str106, linkedHashMap3, d5, instant8, l3, i50, StringsKt.trim(StringsKt.substringBefore$default(str110, str111)).toString(), extractCodecs(str110), Boxing.boxInt(format4.bitrate), format4.audioSampleRate, str109, clientResult2.profileId, z21, UuidKt.mediaRangeChunkSize(str109), UuidKt.usesChunkedMediaRanges(str109), playbackTrackingData6, defaultMediaClock3.snapshot(), str107, format7 != null ? format7.width : null, format7 != null ? format7.height : null, (format7 == null || (str33 = format7.mimeType) == null) ? null : StringsKt.trim(StringsKt.substringBefore$default(str33, str111)).toString(), (format7 == null || (str32 = format7.mimeType) == null) ? null : extractCodecs(str32), format7 != null ? Boxing.boxInt(format7.bitrate) : null, format7 != null ? Boxing.boxInt(format7.itag) : null, l2, null, null, list32, 201326592);
                                                                                    withResponseMetadata(extractedStream4, playerResponse2);
                                                                                    return extractedStream4;
                                                                                }
                                                                            } else {
                                                                                str24 = str18;
                                                                                str23 = str17;
                                                                                coroutineSingletons4 = coroutineSingletons3;
                                                                                instant2 = instant;
                                                                                str22 = str16;
                                                                                z12 = z8;
                                                                                j11 = j9;
                                                                                AudioQuality audioQuality17 = audioQuality5;
                                                                                z11 = z9;
                                                                                l3 = l10;
                                                                                linkedHashMap3 = linkedHashMap;
                                                                                playbackTrackingData6 = playbackTrackingData2;
                                                                                c012012 = c012014;
                                                                                defaultMediaClock3 = defaultMediaClock5;
                                                                                list7 = list6;
                                                                                audioQuality3 = audioQuality17;
                                                                                j4 = j8;
                                                                                l2 = null;
                                                                                z20 = z6;
                                                                                format7 = format3;
                                                                                z21 = z11;
                                                                                List list322 = list5;
                                                                                playerConfig3 = playerConfig5;
                                                                                contentHints3 = contentHints4;
                                                                                str31 = str23;
                                                                                String str1062 = str22;
                                                                                j5 = j11;
                                                                                set3 = set5;
                                                                                Instant instant82 = instant2;
                                                                                z4 = z12;
                                                                                String str1072 = str24;
                                                                                if (z21 || !z20 || l2 != null) {
                                                                                    long epochMilliseconds52 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j4;
                                                                                    String str1082 = clientResult2.clientName;
                                                                                    String str1092 = clientResult2.clientName;
                                                                                    pathKt$$ExternalSyntheticBUOutline04.log(new InnerTubeLogEvent(InnerTubeLogLevel.INFO, str20, "direct stream selected", MapsKt__MapsKt.mapOf(ResultKt.to(obj9, str1082), ResultKt.to(obj16, clientResult2.profileId), ResultKt.to(obj17, String.valueOf(epochMilliseconds52)), ResultKt.to(str12, String.valueOf(z21)))));
                                                                                    playerConfig8 = playerResponse2.playerConfig;
                                                                                    if (playerConfig8 == null || (audioConfig = playerConfig8.audioConfig) == null || (d = audioConfig.loudnessDb) == null) {
                                                                                        d = format4.loudnessDb;
                                                                                    }
                                                                                    Double d52 = d;
                                                                                    int i502 = format4.itag;
                                                                                    String str1102 = format4.mimeType;
                                                                                    String str1112 = str3;
                                                                                    ExtractedStream extractedStream42 = new ExtractedStream(str31, str1062, linkedHashMap3, d52, instant82, l3, i502, StringsKt.trim(StringsKt.substringBefore$default(str1102, str1112)).toString(), extractCodecs(str1102), Boxing.boxInt(format4.bitrate), format4.audioSampleRate, str1092, clientResult2.profileId, z21, UuidKt.mediaRangeChunkSize(str1092), UuidKt.usesChunkedMediaRanges(str1092), playbackTrackingData6, defaultMediaClock3.snapshot(), str1072, format7 != null ? format7.width : null, format7 != null ? format7.height : null, (format7 == null || (str33 = format7.mimeType) == null) ? null : StringsKt.trim(StringsKt.substringBefore$default(str33, str1112)).toString(), (format7 == null || (str32 = format7.mimeType) == null) ? null : extractCodecs(str32), format7 != null ? Boxing.boxInt(format7.bitrate) : null, format7 != null ? Boxing.boxInt(format7.itag) : null, l2, null, null, list322, 201326592);
                                                                                    withResponseMetadata(extractedStream42, playerResponse2);
                                                                                    return extractedStream42;
                                                                                }
                                                                                Object obj40 = obj9;
                                                                                String str112 = str20;
                                                                                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline015 = pathKt$$ExternalSyntheticBUOutline04;
                                                                                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline015, str112, "bounded video skipped", MapsKt__MapsKt.mapOf(ResultKt.to(obj40, clientResult2.clientName)), 4);
                                                                                str64 = str12;
                                                                                obj4 = obj40;
                                                                                coroutineSingletons = coroutineSingletons4;
                                                                                it = it3;
                                                                                str7 = str112;
                                                                                pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline015;
                                                                                str8 = str19;
                                                                                obj6 = obj17;
                                                                                list2 = list7;
                                                                                str9 = str31;
                                                                                youTubeCipherService = youTubeCipherService3;
                                                                                str65 = str21;
                                                                                innerTubeExtractor3 = this;
                                                                                obj2 = obj16;
                                                                                while (it.hasNext()) {
                                                                                }
                                                                            }
                                                                        } else {
                                                                            Map mapMapOf = MapsKt__MapsKt.mapOf(ResultKt.to(obj4, clientResult2.clientName));
                                                                            String str113 = str14;
                                                                            String str114 = str15;
                                                                            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline016 = pathKt$$ExternalSyntheticBUOutline03;
                                                                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline016, str114, str113, mapMapOf, 4);
                                                                            String str115 = str19;
                                                                            str65 = str113;
                                                                            str8 = str115;
                                                                            c012012 = c012014;
                                                                            audioQuality3 = audioQuality5;
                                                                            str9 = str17;
                                                                            it = it3;
                                                                            str7 = str114;
                                                                            pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline016;
                                                                            defaultMediaClock3 = defaultMediaClock5;
                                                                            list2 = list6;
                                                                            playerConfig3 = playerConfig5;
                                                                            contentHints3 = contentHints4;
                                                                            coroutineSingletons = coroutineSingletons3;
                                                                            obj2 = obj16;
                                                                            obj6 = obj17;
                                                                            set3 = set5;
                                                                            youTubeCipherService = youTubeCipherService3;
                                                                            z4 = z8;
                                                                            j5 = j9;
                                                                            j4 = j8;
                                                                            innerTubeExtractor3 = this;
                                                                            str64 = str12;
                                                                            while (it.hasNext()) {
                                                                            }
                                                                        }
                                                                    }
                                                                    return coroutineSingletons4;
                                                                }
                                                                it9 = it10;
                                                                str25 = str12;
                                                                z26 = zAreEqual;
                                                            } else {
                                                                z4 = z25;
                                                                it9 = it10;
                                                                str25 = str12;
                                                                regex = regex4;
                                                                c012017 = c0120110;
                                                                str26 = str14;
                                                                playerConfig12 = playerConfig16;
                                                                coroutineSingletons9 = coroutineSingletons11;
                                                                list20 = list25;
                                                                contentHints5 = contentHints11;
                                                                str52 = str15;
                                                                obj7 = obj4;
                                                                str9 = str79;
                                                                pathKt$$ExternalSyntheticBUOutline09 = pathKt$$ExternalSyntheticBUOutline02;
                                                                defaultMediaClock8 = defaultMediaClock11;
                                                            }
                                                        } else {
                                                            it9 = it10;
                                                            str25 = str12;
                                                            z26 = zAreEqual;
                                                            list19 = list23;
                                                        }
                                                        str51 = str49;
                                                        regex = regex4;
                                                        c012017 = c0120110;
                                                        str26 = str14;
                                                        playerConfig12 = playerConfig16;
                                                        coroutineSingletons9 = coroutineSingletons11;
                                                        list20 = list25;
                                                        clientResult4 = clientResult10;
                                                        contentHints5 = contentHints11;
                                                        str52 = str15;
                                                        obj7 = obj4;
                                                        str9 = str79;
                                                        playbackTrackingData10 = playbackTrackingData9;
                                                        z4 = z25;
                                                        pathKt$$ExternalSyntheticBUOutline09 = pathKt$$ExternalSyntheticBUOutline02;
                                                        i22 = i19;
                                                        defaultMediaClock8 = defaultMediaClock11;
                                                        playerResponse7 = playerResponse10;
                                                        if (z4) {
                                                        }
                                                    }
                                                    ArrayList arrayList21 = new ArrayList();
                                                    emptyIterator.getClass();
                                                    PlayerResponse.StreamingData.Format formatSelectBestVideoFormat4 = FormatSelectorsKt.selectBestVideoFormat(2160, arrayList21, true);
                                                    format15 = formatSelectBestVideoFormat4 == null ? formatSelectBestVideoFormat : formatSelectBestVideoFormat4;
                                                    if (formatSelectBestAudioFormat2 == null) {
                                                    }
                                                    it9 = it10;
                                                    str25 = str12;
                                                    z26 = zAreEqual;
                                                    list19 = list23;
                                                    str51 = str49;
                                                    regex = regex4;
                                                    c012017 = c0120110;
                                                    str26 = str14;
                                                    playerConfig12 = playerConfig16;
                                                    coroutineSingletons9 = coroutineSingletons11;
                                                    list20 = list25;
                                                    clientResult4 = clientResult10;
                                                    contentHints5 = contentHints11;
                                                    str52 = str15;
                                                    obj7 = obj4;
                                                    str9 = str79;
                                                    playbackTrackingData10 = playbackTrackingData9;
                                                    z4 = z25;
                                                    pathKt$$ExternalSyntheticBUOutline09 = pathKt$$ExternalSyntheticBUOutline02;
                                                    i22 = i19;
                                                    defaultMediaClock8 = defaultMediaClock11;
                                                    playerResponse7 = playerResponse10;
                                                    if (z4) {
                                                    }
                                                } else {
                                                    innerTubeExtractor2 = this;
                                                    clientResult9 = clientResult11;
                                                    list18 = listSorted;
                                                    str48 = str68;
                                                    playbackTrackingData9 = playbackTrackingData;
                                                }
                                            }
                                            obj16 = obj22;
                                            str49 = str69;
                                            str50 = str77;
                                            clientResult10 = clientResult9;
                                            ContentHints contentHints112 = contentHints3;
                                            String str792 = str50;
                                            Set set172 = SequencesKt.toSet(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(arrayListPlus), new YouTube$$ExternalSyntheticLambda2((byte) 20)), new YouTube$$ExternalSyntheticLambda2((byte) 21)));
                                            obj4 = obj7;
                                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str7, "format inventory", MapsKt__MapsKt.mapOf(ResultKt.to(obj7, str49), ResultKt.to("formatCount", String.valueOf(arrayListPlus.size()))), 4);
                                            ArrayList arrayList82 = new ArrayList();
                                            size6 = arrayListPlus.size();
                                            i20 = 0;
                                            while (i20 < size6) {
                                            }
                                            str15 = str7;
                                            formatSelectBestAudioFormat2 = FormatSelectorsKt.selectBestAudioFormat(arrayList82, audioQuality11, true);
                                            ArrayList arrayList92 = new ArrayList();
                                            size7 = arrayListPlus.size();
                                            i21 = 0;
                                            while (i21 < size7) {
                                            }
                                            Set set192 = set172;
                                            PlayerResponse.StreamingData.Format formatSelectBestAudioFormat42 = FormatSelectorsKt.selectBestAudioFormat(arrayList92, audioQuality11, false);
                                            boolean zAreEqual2 = Intrinsics.areEqual(formatSelectBestAudioFormat2 != null ? Boxing.boxInt(formatSelectBestAudioFormat2.itag) : null, formatSelectBestAudioFormat42 != null ? Boxing.boxInt(formatSelectBestAudioFormat42.itag) : null);
                                            formatSelectBestVideoFormat = FormatSelectorsKt.selectBestVideoFormat(2160, list23, true);
                                            EmptyIterator emptyIterator2 = EmptyIterator.INSTANCE;
                                            if (formatSelectBestVideoFormat != null) {
                                            }
                                            ArrayList arrayList212 = new ArrayList();
                                            emptyIterator2.getClass();
                                            PlayerResponse.StreamingData.Format formatSelectBestVideoFormat42 = FormatSelectorsKt.selectBestVideoFormat(2160, arrayList212, true);
                                            if (formatSelectBestVideoFormat42 == null) {
                                            }
                                            if (formatSelectBestAudioFormat2 == null) {
                                            }
                                            it9 = it10;
                                            str25 = str12;
                                            z26 = zAreEqual2;
                                            list19 = list23;
                                            str51 = str49;
                                            regex = regex4;
                                            c012017 = c0120110;
                                            str26 = str14;
                                            playerConfig12 = playerConfig16;
                                            coroutineSingletons9 = coroutineSingletons11;
                                            list20 = list25;
                                            clientResult4 = clientResult10;
                                            contentHints5 = contentHints112;
                                            str52 = str15;
                                            obj7 = obj4;
                                            str9 = str792;
                                            playbackTrackingData10 = playbackTrackingData9;
                                            z4 = z25;
                                            pathKt$$ExternalSyntheticBUOutline09 = pathKt$$ExternalSyntheticBUOutline02;
                                            i22 = i19;
                                            defaultMediaClock8 = defaultMediaClock11;
                                            playerResponse7 = playerResponse10;
                                            if (z4) {
                                            }
                                        } else {
                                            size10 = i33;
                                        }
                                    }
                                }
                                i18 = 0;
                                contentHints3.getClass();
                                Boolean bool2 = contentHints3.isUploaded;
                                if (strAppendClientPlaybackNonce3 != null) {
                                }
                                innerTubeExtractor2 = this;
                                i19 = i18;
                                playbackTrackingData9 = playbackTrackingData;
                                clientResult9 = clientResult11;
                                list18 = listSorted;
                                str48 = str68;
                                obj16 = obj22;
                                str49 = str69;
                                str50 = str77;
                                clientResult10 = clientResult9;
                                ContentHints contentHints1122 = contentHints3;
                                String str7922 = str50;
                                Set set1722 = SequencesKt.toSet(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(arrayListPlus), new YouTube$$ExternalSyntheticLambda2((byte) 20)), new YouTube$$ExternalSyntheticLambda2((byte) 21)));
                                obj4 = obj7;
                                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str7, "format inventory", MapsKt__MapsKt.mapOf(ResultKt.to(obj7, str49), ResultKt.to("formatCount", String.valueOf(arrayListPlus.size()))), 4);
                                ArrayList arrayList822 = new ArrayList();
                                size6 = arrayListPlus.size();
                                i20 = 0;
                                while (i20 < size6) {
                                }
                                str15 = str7;
                                formatSelectBestAudioFormat2 = FormatSelectorsKt.selectBestAudioFormat(arrayList822, audioQuality11, true);
                                ArrayList arrayList922 = new ArrayList();
                                size7 = arrayListPlus.size();
                                i21 = 0;
                                while (i21 < size7) {
                                }
                                Set set1922 = set1722;
                                PlayerResponse.StreamingData.Format formatSelectBestAudioFormat422 = FormatSelectorsKt.selectBestAudioFormat(arrayList922, audioQuality11, false);
                                boolean zAreEqual22 = Intrinsics.areEqual(formatSelectBestAudioFormat2 != null ? Boxing.boxInt(formatSelectBestAudioFormat2.itag) : null, formatSelectBestAudioFormat422 != null ? Boxing.boxInt(formatSelectBestAudioFormat422.itag) : null);
                                formatSelectBestVideoFormat = FormatSelectorsKt.selectBestVideoFormat(2160, list23, true);
                                EmptyIterator emptyIterator22 = EmptyIterator.INSTANCE;
                                if (formatSelectBestVideoFormat != null) {
                                }
                                ArrayList arrayList2122 = new ArrayList();
                                emptyIterator22.getClass();
                                PlayerResponse.StreamingData.Format formatSelectBestVideoFormat422 = FormatSelectorsKt.selectBestVideoFormat(2160, arrayList2122, true);
                                if (formatSelectBestVideoFormat422 == null) {
                                }
                                if (formatSelectBestAudioFormat2 == null) {
                                }
                                it9 = it10;
                                str25 = str12;
                                z26 = zAreEqual22;
                                list19 = list23;
                                str51 = str49;
                                regex = regex4;
                                c012017 = c0120110;
                                str26 = str14;
                                playerConfig12 = playerConfig16;
                                coroutineSingletons9 = coroutineSingletons11;
                                list20 = list25;
                                clientResult4 = clientResult10;
                                contentHints5 = contentHints1122;
                                str52 = str15;
                                obj7 = obj4;
                                str9 = str7922;
                                playbackTrackingData10 = playbackTrackingData9;
                                z4 = z25;
                                pathKt$$ExternalSyntheticBUOutline09 = pathKt$$ExternalSyntheticBUOutline02;
                                i22 = i19;
                                defaultMediaClock8 = defaultMediaClock11;
                                playerResponse7 = playerResponse10;
                                if (z4) {
                                }
                            }
                            innerTubeExtractor3 = this;
                            audioQuality3 = audioQuality11;
                            it = it9;
                            playerConfig3 = playerConfig12;
                            defaultMediaClock3 = defaultMediaClock8;
                            list2 = list20;
                            c012012 = c012017;
                            contentHints3 = contentHints5;
                            pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline09;
                            obj4 = obj7;
                            str7 = str52;
                            coroutineSingletons = coroutineSingletons9;
                            obj2 = obj16;
                            obj6 = obj17;
                            j4 = j21;
                            j5 = j22;
                            youTubeCipherService = youTubeCipherService3;
                            str65 = str26;
                            str64 = str25;
                            set3 = set16;
                        }
                    } else {
                        obj7 = obj4;
                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str7, "bounded-range client skipped by request", MapsKt__MapsKt.mapOf(ResultKt.to(obj7, str69)), 4);
                    }
                    str25 = str12;
                    str52 = str7;
                    list20 = list2;
                    contentHints5 = contentHints3;
                    coroutineSingletons9 = coroutineSingletons;
                    str26 = str14;
                    youTubeCipherService3 = youTubeCipherService;
                    obj16 = obj2;
                    j22 = j5;
                    j21 = j4;
                    c012017 = c012012;
                    playerConfig12 = playerConfig3;
                    pathKt$$ExternalSyntheticBUOutline09 = pathKt$$ExternalSyntheticBUOutline02;
                    defaultMediaClock8 = defaultMediaClock3;
                    it9 = it;
                    audioQuality11 = audioQuality3;
                    innerTubeExtractor3 = this;
                    audioQuality3 = audioQuality11;
                    it = it9;
                    playerConfig3 = playerConfig12;
                    defaultMediaClock3 = defaultMediaClock8;
                    list2 = list20;
                    c012012 = c012017;
                    contentHints3 = contentHints5;
                    pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline09;
                    obj4 = obj7;
                    str7 = str52;
                    coroutineSingletons = coroutineSingletons9;
                    obj2 = obj16;
                    obj6 = obj17;
                    j4 = j21;
                    j5 = j22;
                    youTubeCipherService = youTubeCipherService3;
                    str65 = str26;
                    str64 = str25;
                    set3 = set16;
                }
                InnerTubeExtractor innerTubeExtractor4 = innerTubeExtractor3;
                PlayerConfig playerConfig21 = playerConfig3;
                List<ClientResult> list33 = list2;
                contentHints8 = contentHints3;
                String str116 = str9;
                boolean z42 = z4;
                set13 = set3;
                CoroutineSingletons coroutineSingletons15 = coroutineSingletons;
                Object obj41 = obj2;
                Object obj42 = obj4;
                AudioQuality audioQuality18 = audioQuality3;
                DefaultMediaClock defaultMediaClock14 = defaultMediaClock3;
                long j33 = j4;
                C01201 c0120113 = c012012;
                String str117 = str7;
                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline017 = pathKt$$ExternalSyntheticBUOutline02;
                long j34 = j5;
                it8 = list33.iterator();
                while (true) {
                    if (it8.hasNext()) {
                        next2 = it8.next();
                        PlayerResponse.StreamingData streamingData7 = ((ClientResult) next2).response.streamingData;
                        if ((streamingData7 != null ? streamingData7.hlsManifestUrl : null) != null) {
                        }
                    } else {
                        next2 = null;
                    }
                }
                ClientResult clientResult12 = (ClientResult) next2;
                if (!contentHints8.allowHls || clientResult12 == null) {
                    contentHints9 = contentHints8;
                } else {
                    String str118 = clientResult12.clientName;
                    PlayerResponse playerResponse15 = clientResult12.response;
                    PlayerResponse.StreamingData streamingData8 = playerResponse15.streamingData;
                    if (streamingData8 == null || (str47 = streamingData8.hlsManifestUrl) == null) {
                        contentHints9 = contentHints8;
                    } else {
                        contentHints9 = contentHints8;
                        String strWithPoToken5 = withPoToken(str47, clientResult12.streamingDataPoToken);
                        strAppendClientPlaybackNonce2 = strWithPoToken5 != null ? PlaybackNonceKt.appendClientPlaybackNonce(strWithPoToken5, str8) : null;
                        if (strAppendClientPlaybackNonce2 != null && !StringsKt.isBlank(strAppendClientPlaybackNonce2) && isAllowedHlsUrl(strAppendClientPlaybackNonce2)) {
                            pathKt$$ExternalSyntheticBUOutline017.log(new InnerTubeLogEvent(InnerTubeLogLevel.INFO, str117, "HLS fallback selected", MapsKt__MapsKt.mapOf(ResultKt.to(obj42, str118), ResultKt.to(obj41, clientResult12.profileId))));
                            ExtractedStream extractedStream5 = new ExtractedStream(str116, strAppendClientPlaybackNonce2, buildHeaders$default(innerTubeExtractor4, str118, clientResult12.userAgent), null, null, null, 96, "application/x-mpegURL", null, null, null, str118, clientResult12.profileId, false, UuidKt.mediaRangeChunkSize(str118), false, clientResult12.bearerAuthenticated ? toPlaybackTrackingData(playerResponse15.playbackTracking, str8) : null, defaultMediaClock14.snapshot(), strAppendClientPlaybackNonce2, null, null, null, null, null, null, null, null, null, null, 536346624);
                            withResponseMetadata(extractedStream5, playerResponse15);
                            return extractedStream5;
                        }
                    }
                    if (strAppendClientPlaybackNonce2 != null) {
                        pathKt$$ExternalSyntheticBUOutline017.log(new InnerTubeLogEvent(InnerTubeLogLevel.INFO, str117, "HLS fallback selected", MapsKt__MapsKt.mapOf(ResultKt.to(obj42, str118), ResultKt.to(obj41, clientResult12.profileId))));
                        ExtractedStream extractedStream52 = new ExtractedStream(str116, strAppendClientPlaybackNonce2, buildHeaders$default(innerTubeExtractor4, str118, clientResult12.userAgent), null, null, null, 96, "application/x-mpegURL", null, null, null, str118, clientResult12.profileId, false, UuidKt.mediaRangeChunkSize(str118), false, clientResult12.bearerAuthenticated ? toPlaybackTrackingData(playerResponse15.playbackTracking, str8) : null, defaultMediaClock14.snapshot(), strAppendClientPlaybackNonce2, null, null, null, null, null, null, null, null, null, null, 536346624);
                        withResponseMetadata(extractedStream52, playerResponse15);
                        return extractedStream52;
                    }
                }
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline017, str117, "playable clients produced no usable audio", null, 12);
                ArrayList arrayList22 = new ArrayList();
                for (ClientResult clientResult13 : list33) {
                    CollectionsKt__MutableCollectionsKt.addAll(CollectionsKt__IterablesKt.listOf((Object[]) new String[]{clientResult13.profileId, clientResult13.clientName}), arrayList22);
                }
                ArrayList arrayList23 = new ArrayList();
                size5 = arrayList22.size();
                i17 = 0;
                while (i17 < size5) {
                    Object obj43 = arrayList22.get(i17);
                    i17++;
                    if (!StringsKt.isBlank((String) obj43)) {
                        arrayList23.add(obj43);
                    }
                }
                Set set23 = CollectionsKt.toSet(arrayList23);
                linkedHashSetPlus = SetsKt.plus(set13, (Iterable) set23);
                if (linkedHashSetPlus.size() == set13.size()) {
                    return null;
                }
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline017, str117, "retrying after unusable response", MapsKt__MapsKt.mapOf(ResultKt.to("excludedCount", String.valueOf(set23.size()))), 4);
                c0120113.L$0 = null;
                c0120113.L$1 = null;
                c0120113.L$2 = null;
                c0120113.L$3 = null;
                c0120113.L$4 = null;
                c0120113.L$5 = null;
                c0120113.L$6 = null;
                c0120113.L$10 = null;
                c0120113.L$11 = null;
                c0120113.L$12 = null;
                c0120113.L$13 = null;
                c0120113.L$14 = null;
                c0120113.L$15 = null;
                c0120113.L$17 = null;
                c0120113.L$18 = null;
                c0120113.L$19 = null;
                c0120113.L$20 = null;
                c0120113.L$21 = null;
                c0120113.L$25 = null;
                c0120113.L$26 = null;
                c0120113.L$27 = null;
                c0120113.L$28 = null;
                c0120113.L$29 = null;
                c0120113.L$30 = null;
                c0120113.L$31 = null;
                c0120113.L$32 = null;
                c0120113.L$33 = null;
                c0120113.L$34 = null;
                c0120113.L$35 = null;
                c0120113.L$37 = null;
                c0120113.L$40 = null;
                c0120113.L$41 = null;
                c0120113.L$42 = null;
                c0120113.L$44 = null;
                c0120113.L$45 = null;
                c0120113.L$46 = null;
                c0120113.J$0 = j33;
                c0120113.Z$0 = z42;
                c0120113.J$1 = j34;
                c0120113.label = 9;
                Object objExtractWithConfig$default = extractWithConfig$default(innerTubeExtractor4, str116, contentHints9, linkedHashSetPlus, str8, playerConfig21, j33, z42, audioQuality18, defaultMediaClock14, null, c0120113, 512);
                return objExtractWithConfig$default == coroutineSingletons15 ? coroutineSingletons15 : objExtractWithConfig$default;
            case 1:
                obj5 = objResolveBoundedContentLength2;
                long j35 = c012018.J$1;
                boolean z43 = c012018.Z$0;
                j2 = c012018.J$0;
                defaultMediaClock2 = c012018.L$6;
                audioQuality2 = c012018.L$5;
                playerConfig2 = c012018.L$4;
                z3 = z43;
                str5 = c012018.L$3;
                Set set24 = c012018.L$2;
                contentHints2 = c012018.L$1;
                str6 = c012018.L$0;
                ResultKt.throwOnFailure(obj5);
                regex = regex3;
                str4 = "InnerTubeExtractor";
                pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline011;
                obj = "processedCount";
                youTubeCipherService = youTubeCipherService5;
                str3 = ";";
                obj2 = obj16;
                obj3 = obj17;
                obj4 = obj18;
                coroutineSingletons = coroutineSingletons10;
                j3 = j35;
                set2 = set24;
                PlayerResponseBatch playerResponseBatch2 = (PlayerResponseBatch) obj5;
                String str672 = str6;
                CollectionsKt__MutableCollectionsKt.addAll(playerResponseBatch2.failures, (ArrayList) defaultMediaClock2.listener);
                CollectionsKt__MutableCollectionsKt.addAll(playerResponseBatch2.requestFailures, (ArrayList) defaultMediaClock2.rendererClockSource);
                CollectionsKt__MutableCollectionsKt.addAll(playerResponseBatch2.attempts, (ArrayList) defaultMediaClock2.rendererClock);
                list = playerResponseBatch2.playableResponses;
                if (!list.isEmpty()) {
                }
                Set set152 = set2;
                obj6 = obj3;
                long j232 = j2;
                DefaultMediaClock defaultMediaClock92 = defaultMediaClock2;
                str7 = str4;
                pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline0;
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str7, "player responses received", MapsKt__MapsKt.mapOf(ResultKt.to("count", String.valueOf(list.size())), ResultKt.to(obj6, String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j3))), 4);
                if (!list.isEmpty()) {
                }
                break;
            case 2:
                long j36 = c012018.J$1;
                boolean z44 = c012018.Z$0;
                long j37 = c012018.J$0;
                String str119 = c012018.L$20;
                PlayerResponse.StreamingData.Format format26 = (PlayerResponse.StreamingData.Format) c012018.L$19;
                PlayerResponse.StreamingData.Format format27 = c012018.L$18;
                z5 = z44;
                List list34 = c012018.L$17;
                PlaybackTrackingData playbackTrackingData14 = c012018.L$15;
                PlayerResponse.StreamingData streamingData9 = c012018.L$14;
                PlayerResponse playerResponse16 = c012018.L$13;
                clientResult = c012018.L$12;
                it2 = c012018.L$11;
                list3 = c012018.L$10;
                defaultMediaClock4 = c012018.L$6;
                audioQuality4 = c012018.L$5;
                playerConfig4 = c012018.L$4;
                str10 = c012018.L$3;
                Set set25 = c012018.L$2;
                ContentHints contentHints14 = c012018.L$1;
                str11 = c012018.L$0;
                ResultKt.throwOnFailure(objResolveBoundedContentLength2);
                regex2 = regex3;
                str12 = "boundedRange";
                obj7 = obj18;
                j6 = j37;
                str7 = "InnerTubeExtractor";
                streamingData = streamingData9;
                obj = "processedCount";
                set4 = set25;
                pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline011;
                youTubeCipherService2 = youTubeCipherService5;
                str3 = ";";
                obj2 = obj16;
                playbackTrackingData = playbackTrackingData14;
                playerResponse = playerResponse16;
                str13 = str119;
                c012013 = c012018;
                str14 = "bounded media skipped";
                format = format26;
                coroutineSingletons2 = coroutineSingletons10;
                j7 = j36;
                format2 = format27;
                list4 = list34;
                objProcessFormats = objResolveBoundedContentLength2;
                contentHints3 = contentHints14;
                format14 = (PlayerResponse.StreamingData.Format) CollectionsKt.firstOrNull((List) objProcessFormats);
                if (format14 == null) {
                }
                if (str43 != null) {
                }
                if (str41 != null) {
                }
                if (str41 == null) {
                }
                PlayerResponse.StreamingData.Format format1722 = format;
                PlayerResponse playerResponse1122 = playerResponse;
                Object objCreateFailure22 = SabrBootstrapFactoryKt.toSabrBootstrap(playerResponse1122, clientResult8.clientId, clientResult8.clientVersion, format12, clientResult8.streamingDataPoToken, clientResult8.userAgent, SabrBootstrapFactoryKt.sabrRequestOrigin(clientResult8.clientName), str44, format1722);
                playerResponse6 = playerResponse1122;
                format13 = format12;
                format = format1722;
                String str7222 = str42;
                sabrBootstrap = (SabrBootstrap) (!(objCreateFailure22 instanceof Result.Failure) ? null : objCreateFailure22);
                if (sabrBootstrap == null) {
                }
                break;
            case 3:
                obj8 = objResolveBoundedContentLength2;
                boolean z45 = c012018.Z$3;
                boolean z46 = c012018.Z$2;
                int i51 = c012018.I$2;
                int i52 = c012018.I$1;
                int i53 = c012018.I$0;
                boolean z47 = c012018.Z$1;
                long j38 = c012018.J$1;
                boolean z48 = c012018.Z$0;
                long j39 = c012018.J$0;
                ?? r0 = c012018.L$30;
                Instant instant9 = c012018.L$29;
                String str120 = c012018.L$27;
                String str121 = (String) c012018.L$26;
                PlayerResponse.StreamingData.Format format28 = c012018.L$25;
                PlayerResponse.StreamingData.Format format29 = c012018.L$21;
                List list35 = c012018.L$17;
                PlaybackTrackingData playbackTrackingData15 = c012018.L$15;
                PlayerResponse playerResponse17 = c012018.L$13;
                ClientResult clientResult14 = c012018.L$12;
                Iterator it16 = c012018.L$11;
                List list36 = c012018.L$10;
                DefaultMediaClock defaultMediaClock15 = c012018.L$6;
                AudioQuality audioQuality19 = c012018.L$5;
                PlayerConfig playerConfig22 = c012018.L$4;
                String str122 = c012018.L$3;
                Set set26 = c012018.L$2;
                ContentHints contentHints15 = c012018.L$1;
                String str123 = c012018.L$0;
                ResultKt.throwOnFailure(obj8);
                set5 = set26;
                regex = regex3;
                j8 = j39;
                i = i52;
                i2 = i53;
                j9 = j38;
                str15 = "InnerTubeExtractor";
                pathKt$$ExternalSyntheticBUOutline03 = pathKt$$ExternalSyntheticBUOutline011;
                c012014 = c012018;
                str12 = "boundedRange";
                youTubeCipherService3 = youTubeCipherService5;
                str3 = ";";
                obj4 = obj18;
                z6 = z45;
                z7 = z46;
                i3 = i51;
                z8 = z48;
                instant = instant9;
                list5 = list35;
                playerResponse2 = playerResponse17;
                clientResult2 = clientResult14;
                it3 = it16;
                str16 = str121;
                list6 = list36;
                defaultMediaClock5 = defaultMediaClock15;
                audioQuality5 = audioQuality19;
                contentHints4 = contentHints15;
                str17 = str123;
                coroutineSingletons3 = coroutineSingletons10;
                obj = "processedCount";
                str14 = "bounded media skipped";
                linkedHashMap = r0;
                str18 = str120;
                format3 = format28;
                format4 = format29;
                playerConfig5 = playerConfig22;
                str19 = str122;
                z9 = z47;
                playbackTrackingData2 = playbackTrackingData15;
                Long l102 = (Long) obj8;
                if (z9) {
                }
                str21 = str14;
                str20 = str15;
                pathKt$$ExternalSyntheticBUOutline04 = pathKt$$ExternalSyntheticBUOutline03;
                obj9 = obj4;
                if (z6) {
                }
                break;
            case 4:
                boolean z49 = c012018.Z$3;
                boolean z50 = c012018.Z$1;
                long j40 = c012018.J$1;
                boolean z51 = c012018.Z$0;
                j10 = c012018.J$0;
                Long l12 = c012018.L$31;
                linkedHashMap2 = c012018.L$30;
                instant2 = c012018.L$29;
                String str124 = c012018.L$27;
                String str125 = (String) c012018.L$26;
                format5 = c012018.L$25;
                PlayerResponse.StreamingData.Format format30 = c012018.L$21;
                List list37 = c012018.L$17;
                playbackTrackingData3 = c012018.L$15;
                playerResponse3 = c012018.L$13;
                clientResult3 = c012018.L$12;
                Iterator it17 = c012018.L$11;
                list7 = c012018.L$10;
                defaultMediaClock6 = c012018.L$6;
                audioQuality6 = c012018.L$5;
                PlayerConfig playerConfig23 = c012018.L$4;
                String str126 = c012018.L$3;
                Set set27 = c012018.L$2;
                ContentHints contentHints16 = c012018.L$1;
                String str127 = c012018.L$0;
                ResultKt.throwOnFailure(objResolveBoundedContentLength2);
                set5 = set27;
                regex = regex3;
                l = l12;
                str20 = "InnerTubeExtractor";
                pathKt$$ExternalSyntheticBUOutline04 = pathKt$$ExternalSyntheticBUOutline011;
                str12 = "boundedRange";
                str21 = "bounded media skipped";
                youTubeCipherService3 = youTubeCipherService5;
                str3 = ";";
                obj9 = obj18;
                list5 = list37;
                str22 = str125;
                str19 = str126;
                contentHints4 = contentHints16;
                str23 = str127;
                j11 = j40;
                coroutineSingletons4 = coroutineSingletons10;
                z10 = z49;
                str24 = str124;
                format4 = format30;
                z11 = z50;
                obj = "processedCount";
                objResolveBoundedContentLength = objResolveBoundedContentLength2;
                playerConfig5 = playerConfig23;
                z12 = z51;
                it3 = it17;
                l3 = l;
                l2 = (Long) objResolveBoundedContentLength;
                j4 = j10;
                c012012 = c012018;
                linkedHashMap3 = linkedHashMap2;
                playbackTrackingData6 = playbackTrackingData3;
                playerResponse2 = playerResponse3;
                clientResult2 = clientResult3;
                defaultMediaClock3 = defaultMediaClock6;
                audioQuality3 = audioQuality6;
                z20 = z10;
                format7 = format5;
                z21 = z11;
                List list3222 = list5;
                playerConfig3 = playerConfig5;
                contentHints3 = contentHints4;
                str31 = str23;
                String str10622 = str22;
                j5 = j11;
                set3 = set5;
                Instant instant822 = instant2;
                z4 = z12;
                String str10722 = str24;
                if (z21) {
                }
                long epochMilliseconds522 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j4;
                String str10822 = clientResult2.clientName;
                String str10922 = clientResult2.clientName;
                pathKt$$ExternalSyntheticBUOutline04.log(new InnerTubeLogEvent(InnerTubeLogLevel.INFO, str20, "direct stream selected", MapsKt__MapsKt.mapOf(ResultKt.to(obj9, str10822), ResultKt.to(obj16, clientResult2.profileId), ResultKt.to(obj17, String.valueOf(epochMilliseconds522)), ResultKt.to(str12, String.valueOf(z21)))));
                playerConfig8 = playerResponse2.playerConfig;
                if (playerConfig8 == null) {
                }
                Double d522 = d;
                int i5022 = format4.itag;
                String str11022 = format4.mimeType;
                String str11122 = str3;
                ExtractedStream extractedStream422 = new ExtractedStream(str31, str10622, linkedHashMap3, d522, instant822, l3, i5022, StringsKt.trim(StringsKt.substringBefore$default(str11022, str11122)).toString(), extractCodecs(str11022), Boxing.boxInt(format4.bitrate), format4.audioSampleRate, str10922, clientResult2.profileId, z21, UuidKt.mediaRangeChunkSize(str10922), UuidKt.usesChunkedMediaRanges(str10922), playbackTrackingData6, defaultMediaClock3.snapshot(), str10722, format7 != null ? format7.width : null, format7 != null ? format7.height : null, (format7 == null || (str33 = format7.mimeType) == null) ? null : StringsKt.trim(StringsKt.substringBefore$default(str33, str11122)).toString(), (format7 == null || (str32 = format7.mimeType) == null) ? null : extractCodecs(str32), format7 != null ? Boxing.boxInt(format7.bitrate) : null, format7 != null ? Boxing.boxInt(format7.itag) : null, l2, null, null, list3222, 201326592);
                withResponseMetadata(extractedStream422, playerResponse2);
                return extractedStream422;
            case 5:
                long j41 = c012018.J$2;
                boolean z52 = c012018.Z$3;
                boolean z53 = c012018.Z$2;
                int i54 = c012018.I$2;
                int i55 = c012018.I$1;
                int i56 = c012018.I$0;
                boolean z54 = c012018.Z$1;
                long j42 = c012018.J$1;
                boolean z55 = c012018.Z$0;
                long j43 = c012018.J$0;
                Ref$ObjectRef ref$ObjectRef6 = (Ref$ObjectRef) c012018.L$35;
                Ref$ObjectRef ref$ObjectRef7 = c012018.L$34;
                arrayList = c012018.L$33;
                ArrayList arrayList24 = c012018.L$32;
                list8 = c012018.L$28;
                list9 = (List) c012018.L$26;
                Set set28 = (Set) c012018.L$19;
                List list38 = c012018.L$17;
                PlaybackTrackingData playbackTrackingData16 = c012018.L$15;
                PlayerResponse playerResponse18 = c012018.L$13;
                ClientResult clientResult15 = c012018.L$12;
                Iterator it18 = c012018.L$11;
                List list39 = c012018.L$10;
                DefaultMediaClock defaultMediaClock16 = c012018.L$6;
                AudioQuality audioQuality20 = c012018.L$5;
                PlayerConfig playerConfig24 = c012018.L$4;
                String str128 = c012018.L$3;
                Set set29 = c012018.L$2;
                ContentHints contentHints17 = c012018.L$1;
                String str129 = c012018.L$0;
                ResultKt.throwOnFailure(objResolveBoundedContentLength2);
                regex = regex3;
                j12 = j43;
                z13 = z53;
                i4 = i55;
                i5 = i56;
                z14 = z54;
                pathKt$$ExternalSyntheticBUOutline05 = pathKt$$ExternalSyntheticBUOutline011;
                str25 = "boundedRange";
                str26 = "bounded media skipped";
                youTubeCipherService = youTubeCipherService5;
                str3 = ";";
                z15 = z52;
                obj10 = objResolveBoundedContentLength2;
                j13 = j42;
                z16 = z55;
                ref$ObjectRef = ref$ObjectRef7;
                arrayList2 = arrayList24;
                list10 = list38;
                playbackTrackingData4 = playbackTrackingData16;
                playerResponse4 = playerResponse18;
                clientResult4 = clientResult15;
                it4 = it18;
                list11 = list39;
                audioQuality7 = audioQuality20;
                playerConfig6 = playerConfig24;
                str27 = str129;
                i6 = i54;
                obj = "processedCount";
                ref$ObjectRef2 = ref$ObjectRef6;
                set6 = set28;
                defaultMediaClock7 = defaultMediaClock16;
                set7 = set29;
                j14 = j41;
                coroutineSingletons5 = coroutineSingletons10;
                str28 = "InnerTubeExtractor";
                c012015 = c012018;
                str8 = str128;
                contentHints5 = contentHints17;
                ref$ObjectRef2.element = obj10;
                size2 = arrayList2.size();
                i12 = 0;
                while (true) {
                    if (i12 >= size2) {
                    }
                    size2 = i15;
                    arrayList2 = arrayList5;
                    i12 = i16;
                    i6 = i9;
                }
                playbackTrackingData5 = playbackTrackingData4;
                Object obj282 = obj;
                obj12 = obj282;
                clientResult7 = clientResult4;
                String str842 = str28;
                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0122 = pathKt$$ExternalSyntheticBUOutline05;
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0122, str842, "cipher processing completed", MapsKt__MapsKt.mapOf(ResultKt.to(obj18, clientResult4.clientName), ResultKt.to("requestedCount", String.valueOf(arrayList.size())), ResultKt.to(obj282, String.valueOf(((List) ref$ObjectRef.element).size())), ResultKt.to(obj17, String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j14))), 4);
                Iterable iterable2 = (Iterable) ref$ObjectRef.element;
                ArrayList arrayList132 = new ArrayList();
                while (r1.hasNext()) {
                }
                ref$ObjectRef5 = new Ref$ObjectRef();
                ArrayList arrayList142 = new ArrayList();
                pathKt$$ExternalSyntheticBUOutline06 = pathKt$$ExternalSyntheticBUOutline0122;
                size3 = arrayList132.size();
                str30 = str842;
                i13 = 0;
                while (i13 < size3) {
                }
                ArrayList arrayList162 = arrayList132;
                ref$ObjectRef5.element = arrayList142;
                arrayList4 = new ArrayList();
                size4 = arrayList142.size();
                i14 = 0;
                while (i14 < size4) {
                }
                formatSelectBestAudioFormat = FormatSelectorsKt.selectBestAudioFormat(!arrayList4.isEmpty() ? (List) ref$ObjectRef5.element : arrayList4, audioQuality7, true);
                if (formatSelectBestAudioFormat == null) {
                    break;
                }
                PlayerConfig playerConfig192 = playerConfig6;
                str34 = str30;
                pathKt$$ExternalSyntheticBUOutline07 = pathKt$$ExternalSyntheticBUOutline06;
                z18 = z14;
                i8 = i5;
                j18 = j12;
                format6 = format11;
                Iterator it142 = it4;
                AudioQuality audioQuality122 = audioQuality7;
                Set set202 = set6;
                obj14 = obj18;
                obj13 = obj12;
                format8 = formatSelectBestAudioFormat;
                list15 = list11;
                clientResult6 = clientResult7;
                arrayList3 = arrayList4;
                obj17 = obj17;
                c012016 = c012015;
                contentHints7 = contentHints5;
                audioQuality9 = audioQuality122;
                j20 = j14;
                playerConfig9 = playerConfig192;
                z23 = z16;
                i10 = i4;
                j19 = j13;
                z22 = z15;
                set8 = set7;
                list13 = arrayList162;
                it6 = it142;
                coroutineSingletons7 = coroutineSingletons5;
                str36 = str27;
                str35 = str8;
                list14 = list10;
                set10 = set202;
                ref$ObjectRef3 = ref$ObjectRef5;
                boolean z3322 = z13;
                int i4222 = i9;
                long j2522 = j18;
                boolean z3422 = z18;
                int i4322 = i8;
                DefaultMediaClock defaultMediaClock1322 = defaultMediaClock7;
                playerResponse5 = playerResponse4;
                playbackTrackingData7 = playbackTrackingData5;
                PlayerResponse.StreamingData.Format format2322 = format6;
                String str8622 = clientResult6.streamingDataPoToken;
                it7 = it6;
                String str8722 = clientResult6.clientName;
                if (format8 != null) {
                }
                String str9922 = str36;
                List list2822 = list15;
                c012012 = c012016;
                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline01422 = pathKt$$ExternalSyntheticBUOutline07;
                str3 = str3;
                obj6 = obj17;
                obj2 = obj16;
                defaultMediaClock3 = defaultMediaClock1322;
                str7 = str34;
                audioQuality3 = audioQuality9;
                obj4 = obj14;
                innerTubeExtractor3 = this;
                z4 = z23;
                it = it7;
                list2 = list2822;
                j4 = j2522;
                j5 = j19;
                str65 = str26;
                str64 = str25;
                pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline01422;
                coroutineSingletons = coroutineSingletons7;
                str8 = str35;
                playerConfig3 = playerConfig9;
                contentHints3 = contentHints7;
                obj = obj13;
                str9 = str9922;
                set3 = set8;
                while (it.hasNext()) {
                }
                InnerTubeExtractor innerTubeExtractor42 = innerTubeExtractor3;
                PlayerConfig playerConfig212 = playerConfig3;
                List<ClientResult> list332 = list2;
                contentHints8 = contentHints3;
                String str1162 = str9;
                boolean z422 = z4;
                set13 = set3;
                CoroutineSingletons coroutineSingletons152 = coroutineSingletons;
                Object obj412 = obj2;
                Object obj422 = obj4;
                AudioQuality audioQuality182 = audioQuality3;
                DefaultMediaClock defaultMediaClock142 = defaultMediaClock3;
                long j332 = j4;
                C01201 c01201132 = c012012;
                String str1172 = str7;
                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0172 = pathKt$$ExternalSyntheticBUOutline02;
                long j342 = j5;
                it8 = list332.iterator();
                while (true) {
                    if (it8.hasNext()) {
                    }
                }
                ClientResult clientResult122 = (ClientResult) next2;
                if (contentHints8.allowHls) {
                    contentHints9 = contentHints8;
                }
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0172, str1172, "playable clients produced no usable audio", null, 12);
                ArrayList arrayList222 = new ArrayList();
                while (r3.hasNext()) {
                }
                ArrayList arrayList232 = new ArrayList();
                size5 = arrayList222.size();
                i17 = 0;
                while (i17 < size5) {
                }
                Set set232 = CollectionsKt.toSet(arrayList232);
                linkedHashSetPlus = SetsKt.plus(set13, (Iterable) set232);
                if (linkedHashSetPlus.size() == set13.size()) {
                }
                break;
            case 6:
                long j44 = c012018.J$3;
                long j45 = c012018.J$2;
                boolean z56 = c012018.Z$3;
                boolean z57 = c012018.Z$2;
                int i57 = c012018.I$2;
                z17 = z56;
                int i58 = c012018.I$1;
                int i59 = c012018.I$0;
                boolean z58 = c012018.Z$1;
                long j46 = c012018.J$1;
                boolean z59 = c012018.Z$0;
                long j47 = c012018.J$0;
                Ref$ObjectRef ref$ObjectRef8 = (Ref$ObjectRef) c012018.L$41;
                Ref$ObjectRef ref$ObjectRef9 = c012018.L$37;
                PlayerResponse.StreamingData.Format format31 = (PlayerResponse.StreamingData.Format) c012018.L$35;
                Ref$ObjectRef ref$ObjectRef10 = c012018.L$34;
                Set set30 = (Set) c012018.L$19;
                List list40 = c012018.L$17;
                PlaybackTrackingData playbackTrackingData17 = c012018.L$15;
                PlayerResponse playerResponse19 = c012018.L$13;
                ClientResult clientResult16 = c012018.L$12;
                Iterator it19 = c012018.L$11;
                list12 = c012018.L$10;
                DefaultMediaClock defaultMediaClock17 = c012018.L$6;
                AudioQuality audioQuality21 = c012018.L$5;
                playerConfig7 = c012018.L$4;
                str29 = c012018.L$3;
                set8 = c012018.L$2;
                contentHints6 = c012018.L$1;
                String str130 = c012018.L$0;
                ResultKt.throwOnFailure(objResolveBoundedContentLength2);
                playbackTrackingData5 = playbackTrackingData17;
                playerResponse4 = playerResponse19;
                regex = regex3;
                j15 = j45;
                z13 = z57;
                coroutineSingletons6 = coroutineSingletons10;
                pathKt$$ExternalSyntheticBUOutline06 = pathKt$$ExternalSyntheticBUOutline011;
                str25 = "boundedRange";
                str26 = "bounded media skipped";
                str3 = ";";
                i7 = i58;
                obj11 = objResolveBoundedContentLength2;
                j16 = j44;
                j17 = j46;
                format6 = format31;
                ref$ObjectRef = ref$ObjectRef10;
                set9 = set30;
                clientResult5 = clientResult16;
                it5 = it19;
                j18 = j47;
                str30 = "InnerTubeExtractor";
                obj12 = "processedCount";
                youTubeCipherService4 = youTubeCipherService5;
                defaultMediaClock7 = defaultMediaClock17;
                z18 = z58;
                ref$ObjectRef3 = ref$ObjectRef9;
                list10 = list40;
                z19 = z59;
                audioQuality8 = audioQuality21;
                i8 = i59;
                i9 = i57;
                str27 = str130;
                ref$ObjectRef4 = ref$ObjectRef8;
                ref$ObjectRef4.element = obj11;
                Object obj352 = obj18;
                youTubeCipherService = youTubeCipherService4;
                Object obj362 = obj12;
                obj13 = obj362;
                int i472 = i7;
                Object obj372 = obj17;
                Iterator it152 = it5;
                String str1012 = str27;
                String str1022 = str30;
                pathKt$$ExternalSyntheticBUOutline07 = pathKt$$ExternalSyntheticBUOutline06;
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline07, str1022, "cipher fallback completed", MapsKt__MapsKt.mapOf(ResultKt.to(obj352, clientResult5.clientName), ResultKt.to(obj362, String.valueOf(((List) ref$ObjectRef.element).size())), ResultKt.to(obj372, String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j16))), 4);
                List list292 = (List) ref$ObjectRef.element;
                ArrayList arrayList182 = new ArrayList();
                while (r8.hasNext()) {
                }
                List list312 = list292;
                ref$ObjectRef3.element = arrayList182;
                ArrayList arrayList192 = new ArrayList();
                size = arrayList182.size();
                i11 = 0;
                while (i11 < size) {
                }
                PlayerResponse.StreamingData.Format formatSelectBestAudioFormat62 = FormatSelectorsKt.selectBestAudioFormat(!arrayList192.isEmpty() ? (List) ref$ObjectRef3.element : arrayList192, audioQuality8, true);
                it6 = it152;
                arrayList3 = arrayList192;
                i10 = i472;
                list13 = list312;
                obj17 = obj372;
                z23 = z19;
                c012016 = c012018;
                str34 = str1022;
                list14 = list10;
                z22 = z17;
                playerConfig9 = playerConfig7;
                str35 = str29;
                contentHints7 = contentHints6;
                j19 = j17;
                j20 = j15;
                coroutineSingletons7 = coroutineSingletons6;
                audioQuality9 = audioQuality8;
                set10 = set9;
                obj14 = obj352;
                clientResult6 = clientResult5;
                list15 = list12;
                str36 = str1012;
                format8 = formatSelectBestAudioFormat62;
                boolean z33222 = z13;
                int i42222 = i9;
                long j25222 = j18;
                boolean z34222 = z18;
                int i43222 = i8;
                DefaultMediaClock defaultMediaClock13222 = defaultMediaClock7;
                playerResponse5 = playerResponse4;
                playbackTrackingData7 = playbackTrackingData5;
                PlayerResponse.StreamingData.Format format23222 = format6;
                String str86222 = clientResult6.streamingDataPoToken;
                it7 = it6;
                String str87222 = clientResult6.clientName;
                if (format8 != null) {
                }
                String str99222 = str36;
                List list28222 = list15;
                c012012 = c012016;
                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline014222 = pathKt$$ExternalSyntheticBUOutline07;
                str3 = str3;
                obj6 = obj17;
                obj2 = obj16;
                defaultMediaClock3 = defaultMediaClock13222;
                str7 = str34;
                audioQuality3 = audioQuality9;
                obj4 = obj14;
                innerTubeExtractor3 = this;
                z4 = z23;
                it = it7;
                list2 = list28222;
                j4 = j25222;
                j5 = j19;
                str65 = str26;
                str64 = str25;
                pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline014222;
                coroutineSingletons = coroutineSingletons7;
                str8 = str35;
                playerConfig3 = playerConfig9;
                contentHints3 = contentHints7;
                obj = obj13;
                str9 = str99222;
                set3 = set8;
                while (it.hasNext()) {
                }
                InnerTubeExtractor innerTubeExtractor422 = innerTubeExtractor3;
                PlayerConfig playerConfig2122 = playerConfig3;
                List<ClientResult> list3322 = list2;
                contentHints8 = contentHints3;
                String str11622 = str9;
                boolean z4222 = z4;
                set13 = set3;
                CoroutineSingletons coroutineSingletons1522 = coroutineSingletons;
                Object obj4122 = obj2;
                Object obj4222 = obj4;
                AudioQuality audioQuality1822 = audioQuality3;
                DefaultMediaClock defaultMediaClock1422 = defaultMediaClock3;
                long j3322 = j4;
                C01201 c012011322 = c012012;
                String str11722 = str7;
                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline01722 = pathKt$$ExternalSyntheticBUOutline02;
                long j3422 = j5;
                it8 = list3322.iterator();
                while (true) {
                    if (it8.hasNext()) {
                    }
                }
                ClientResult clientResult1222 = (ClientResult) next2;
                if (contentHints8.allowHls) {
                }
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline01722, str11722, "playable clients produced no usable audio", null, 12);
                ArrayList arrayList2222 = new ArrayList();
                while (r3.hasNext()) {
                }
                ArrayList arrayList2322 = new ArrayList();
                size5 = arrayList2222.size();
                i17 = 0;
                while (i17 < size5) {
                }
                Set set2322 = CollectionsKt.toSet(arrayList2322);
                linkedHashSetPlus = SetsKt.plus(set13, (Iterable) set2322);
                if (linkedHashSetPlus.size() == set13.size()) {
                }
                break;
            case 7:
                boolean z60 = c012018.Z$1;
                long j48 = c012018.J$1;
                boolean z61 = c012018.Z$0;
                long j49 = c012018.J$0;
                Map map3 = c012018.L$45;
                Instant instant10 = c012018.L$44;
                String str131 = c012018.L$42;
                String str132 = (String) c012018.L$41;
                PlayerResponse.StreamingData.Format format32 = c012018.L$40;
                PlayerResponse.StreamingData.Format format33 = (PlayerResponse.StreamingData.Format) c012018.L$35;
                Set set31 = (Set) c012018.L$19;
                List list41 = c012018.L$17;
                PlaybackTrackingData playbackTrackingData18 = c012018.L$15;
                PlayerResponse playerResponse20 = c012018.L$13;
                ClientResult clientResult17 = c012018.L$12;
                Iterator it20 = c012018.L$11;
                list16 = c012018.L$10;
                DefaultMediaClock defaultMediaClock18 = c012018.L$6;
                AudioQuality audioQuality22 = c012018.L$5;
                PlayerConfig playerConfig25 = c012018.L$4;
                str38 = c012018.L$3;
                Set set32 = c012018.L$2;
                ContentHints contentHints18 = c012018.L$1;
                String str133 = c012018.L$0;
                ResultKt.throwOnFailure(objResolveBoundedContentLength2);
                playbackTrackingData7 = playbackTrackingData18;
                playerResponse5 = playerResponse20;
                regex = regex3;
                j5 = j48;
                j4 = j49;
                map = map3;
                coroutineSingletons8 = coroutineSingletons10;
                str37 = "InnerTubeExtractor";
                pathKt$$ExternalSyntheticBUOutline08 = pathKt$$ExternalSyntheticBUOutline011;
                c012012 = c012018;
                str25 = "boundedRange";
                str26 = "bounded media skipped";
                youTubeCipherService = youTubeCipherService5;
                str3 = ";";
                obj4 = obj18;
                it7 = it20;
                defaultMediaClock3 = defaultMediaClock18;
                audioQuality3 = audioQuality22;
                playerConfig3 = playerConfig25;
                set3 = set32;
                contentHints3 = contentHints18;
                instantFromEpochSeconds = instant10;
                format9 = format32;
                set11 = set31;
                list14 = list41;
                clientResult6 = clientResult17;
                str9 = str133;
                innerTubeExtractor = innerTubeExtractor3;
                z4 = z61;
                obj13 = "processedCount";
                z24 = z60;
                strAppendClientPlaybackNonce = str131;
                str39 = str132;
                format10 = format33;
                l4 = (Long) objResolveBoundedContentLength2;
                if (z24) {
                }
                str59 = str37;
                pathKt$$ExternalSyntheticBUOutline010 = pathKt$$ExternalSyntheticBUOutline08;
                obj15 = obj4;
                contentHints3.getClass();
                z27 = z24;
                str60 = str39;
                l5 = l4;
                instant3 = instantFromEpochSeconds;
                contentHints10 = contentHints3;
                str61 = str9;
                set14 = set11;
                list21 = list14;
                playbackTrackingData11 = playbackTrackingData7;
                playerResponse9 = playerResponse5;
                l6 = null;
                Map map22 = map;
                String str932 = strAppendClientPlaybackNonce;
                if (z27) {
                }
                long epochMilliseconds32 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j4;
                int i442 = format9.itag;
                String str942 = format9.mimeType;
                boolean zContains2 = set14.contains(Boxing.boxInt(i442));
                String str952 = clientResult6.clientName;
                String str962 = clientResult6.clientName;
                pathKt$$ExternalSyntheticBUOutline010.log(new InnerTubeLogEvent(InnerTubeLogLevel.INFO, str59, "stream selected", MapsKt__MapsKt.mapOf(ResultKt.to(obj15, str952), ResultKt.to(obj16, clientResult6.profileId), ResultKt.to(obj17, String.valueOf(epochMilliseconds32)), ResultKt.to("direct", String.valueOf(zContains2)), ResultKt.to(str25, String.valueOf(z27)))));
                playerConfig13 = playerResponse9.playerConfig;
                if (playerConfig13 == null) {
                    d3 = format9.loudnessDb;
                    break;
                }
                String str972 = str3;
                if (format10 == null) {
                    break;
                }
                if (format10 == null) {
                    break;
                }
                ExtractedStream extractedStream32 = new ExtractedStream(str61, str60, map22, d3, instant3, l5, format9.itag, StringsKt.trim(StringsKt.substringBefore$default(str942, str972)).toString(), extractCodecs(str942), Boxing.boxInt(format9.bitrate), format9.audioSampleRate, str962, clientResult6.profileId, z27, UuidKt.mediaRangeChunkSize(str962), UuidKt.usesChunkedMediaRanges(str962), playbackTrackingData11, defaultMediaClock3.snapshot(), str932, format10 != null ? format10.width : null, format10 != null ? format10.height : null, (format10 == null || (str63 = format10.mimeType) == null) ? null : StringsKt.trim(StringsKt.substringBefore$default(str63, str972)).toString(), (format10 == null || (str62 = format10.mimeType) == null) ? null : extractCodecs(str62), format10 != null ? Boxing.boxInt(format10.bitrate) : null, format10 != null ? Boxing.boxInt(format10.itag) : null, l6, null, null, list21, 201326592);
                withResponseMetadata(extractedStream32, playerResponse9);
                return extractedStream32;
            case 8:
                boolean z62 = c012018.Z$1;
                long j50 = c012018.J$0;
                Long l13 = c012018.L$46;
                map = c012018.L$45;
                Instant instant11 = c012018.L$44;
                strAppendClientPlaybackNonce = c012018.L$42;
                String str134 = (String) c012018.L$41;
                format9 = c012018.L$40;
                format10 = (PlayerResponse.StreamingData.Format) c012018.L$35;
                set14 = (Set) c012018.L$19;
                List list42 = c012018.L$17;
                PlaybackTrackingData playbackTrackingData19 = c012018.L$15;
                PlayerResponse playerResponse21 = c012018.L$13;
                ClientResult clientResult18 = c012018.L$12;
                DefaultMediaClock defaultMediaClock19 = c012018.L$6;
                Set set33 = c012018.L$2;
                contentHints10 = c012018.L$1;
                String str135 = c012018.L$0;
                ResultKt.throwOnFailure(objResolveBoundedContentLength2);
                defaultMediaClock3 = defaultMediaClock19;
                l5 = l13;
                l6 = (Long) objResolveBoundedContentLength2;
                j4 = j50;
                instant3 = instant11;
                str60 = str134;
                pathKt$$ExternalSyntheticBUOutline010 = pathKt$$ExternalSyntheticBUOutline011;
                str61 = str135;
                str25 = "boundedRange";
                z27 = z62;
                str3 = ";";
                list21 = list42;
                playbackTrackingData11 = playbackTrackingData19;
                obj15 = obj18;
                playerResponse9 = playerResponse21;
                clientResult6 = clientResult18;
                str59 = "InnerTubeExtractor";
                Map map222 = map;
                String str9322 = strAppendClientPlaybackNonce;
                if (z27) {
                }
                long epochMilliseconds322 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j4;
                int i4422 = format9.itag;
                String str9422 = format9.mimeType;
                boolean zContains22 = set14.contains(Boxing.boxInt(i4422));
                String str9522 = clientResult6.clientName;
                String str9622 = clientResult6.clientName;
                pathKt$$ExternalSyntheticBUOutline010.log(new InnerTubeLogEvent(InnerTubeLogLevel.INFO, str59, "stream selected", MapsKt__MapsKt.mapOf(ResultKt.to(obj15, str9522), ResultKt.to(obj16, clientResult6.profileId), ResultKt.to(obj17, String.valueOf(epochMilliseconds322)), ResultKt.to("direct", String.valueOf(zContains22)), ResultKt.to(str25, String.valueOf(z27)))));
                playerConfig13 = playerResponse9.playerConfig;
                if (playerConfig13 == null) {
                }
                String str9722 = str3;
                ExtractedStream extractedStream322 = new ExtractedStream(str61, str60, map222, d3, instant3, l5, format9.itag, StringsKt.trim(StringsKt.substringBefore$default(str9422, str9722)).toString(), extractCodecs(str9422), Boxing.boxInt(format9.bitrate), format9.audioSampleRate, str9622, clientResult6.profileId, z27, UuidKt.mediaRangeChunkSize(str9622), UuidKt.usesChunkedMediaRanges(str9622), playbackTrackingData11, defaultMediaClock3.snapshot(), str9322, format10 != null ? format10.width : null, format10 != null ? format10.height : null, (format10 == null || (str63 = format10.mimeType) == null) ? null : StringsKt.trim(StringsKt.substringBefore$default(str63, str9722)).toString(), (format10 == null || (str62 = format10.mimeType) == null) ? null : extractCodecs(str62), format10 != null ? Boxing.boxInt(format10.bitrate) : null, format10 != null ? Boxing.boxInt(format10.itag) : null, l6, null, null, list21, 201326592);
                withResponseMetadata(extractedStream322, playerResponse9);
                return extractedStream322;
            case 9:
                Set set34 = c012018.L$2;
                ResultKt.throwOnFailure(objResolveBoundedContentLength2);
                return objResolveBoundedContentLength2;
            default:
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:88|87|89|(1:103)(8:(8:94|(0)|196|105|106|194|107|(1:206)(6:110|200|111|112|113|(1:123)(1:(2:125|(1:207)(3:128|129|(1:131)(3:132|133|(2:136|(2:138|203)(3:139|140|(1:142)(3:143|155|(5:168|167|169|(2:173|(4:181|(1:204)|184|(1:186)))|188)(2:159|(1:209)(3:162|163|(1:165)(5:166|167|169|(3:171|173|(7:175|177|179|181|(0)|184|(0)))|188))))))(2:144|(2:146|(1:208)(3:149|150|(1:152)(8:153|155|(1:157)|168|167|169|(0)|188)))(8:154|155|(0)|168|167|169|(0)|188)))))(3:134|133|(0)(0)))))(1:101)|102|196|105|106|194|107|(0)(0))|104|196|105|106|194|107|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x03bc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x03bd, code lost:
    
        r1 = r2;
        r2 = r11;
        r27 = r17;
        r17 = r4;
        r4 = r10;
        r10 = r6;
        r6 = r14;
        r7 = r27;
        r14 = r9;
        r9 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x03cc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x03cd, code lost:
    
        r18 = r1;
        r17 = r11;
        r11 = r4;
        r4 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x03d7, code lost:
    
        r30 = r1;
        ((java.util.ArrayList) r14.rendererClockSource).add(r0);
        r0 = r2;
        r1 = r13;
        r13 = null;
        r2 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x068d, code lost:
    
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x045b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04ed A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0572 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0680 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0209 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0302 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0339  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v29, types: [kotlinx.coroutines.Deferred] */
    /* JADX WARN: Type inference failed for: r13v25, types: [kotlinx.coroutines.Deferred] */
    /* JADX WARN: Type inference failed for: r29v0, types: [com.metrolist.innertubex.extraction.InnerTubeExtractor] */
    /* JADX WARN: Type inference failed for: r9v12, types: [kotlinx.coroutines.Deferred] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object extractWithDiagnostics(String str, ContentHints contentHints, Set set, AudioQuality audioQuality, String str2, long j, DefaultMediaClock defaultMediaClock, DeferredCoroutine deferredCoroutine, ContinuationImpl continuationImpl) throws Exception {
        C01211 c01211;
        int i;
        int i2;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0;
        InnerTube innerTube;
        String str3;
        int i3;
        int i4;
        CoroutineSingletons coroutineSingletons;
        String str4;
        ContentHints contentHints2;
        Set set2;
        AudioQuality audioQuality2;
        String str5;
        long j2;
        DefaultMediaClock defaultMediaClock2;
        DeferredCoroutine deferredCoroutine2;
        int i5;
        int i6;
        int i7;
        Set set3;
        AudioQuality audioQuality3;
        String str6;
        DefaultMediaClock defaultMediaClock3;
        DeferredCoroutine deferredCoroutine3;
        int i8;
        int i9;
        Object obj;
        int i10;
        String str7;
        String str8;
        PlaybackClientOption playbackClientOptionFind;
        Object objExtractWithEmbeddedConfig;
        ContentHints contentHints3;
        ExtractedStream extractedStream;
        int i11;
        Set set4;
        int i12;
        String str9;
        int i13;
        Set set5;
        DeferredCoroutine deferredCoroutine4;
        long j3;
        int i14;
        int i15;
        DefaultMediaClock defaultMediaClock4;
        int i16;
        Object objExtractWithDiagnostics$extractWithWatchConfig;
        ExtractedStream extractedStream2;
        int i17;
        int i18;
        ExtractedStream extractedStream3;
        String str10;
        AudioQuality audioQuality4;
        int i19;
        int i20;
        int i21;
        long j4;
        AudioQuality audioQuality5;
        DefaultMediaClock defaultMediaClock5;
        int i22;
        DeferredCoroutine deferredCoroutine5;
        Set set6;
        int i23;
        Set set7;
        int i24;
        Object obj2;
        long j5;
        DefaultMediaClock defaultMediaClock6;
        int i25;
        DeferredCoroutine deferredCoroutine6;
        int i26;
        int i27;
        int i28;
        CoroutineSingletons coroutineSingletons2;
        AudioQuality audioQuality6;
        int i29;
        Set set8;
        int i30;
        String str11;
        int i31;
        ContentHints contentHints4;
        int i32;
        int i33;
        Set set9;
        Object obj3;
        int i34;
        DefaultMediaClock defaultMediaClock7;
        String str12;
        int i35;
        CoroutineSingletons coroutineSingletons3;
        ContentHints contentHints5;
        int i36;
        String str13;
        Set set10;
        int i37;
        int i38;
        Object obj4;
        DefaultMediaClock defaultMediaClock8;
        String str14;
        int i39;
        ExtractedStream extractedStream4;
        ExtractedStream extractedStream5;
        String str15;
        AudioQuality audioQuality7;
        String str16;
        Set set11;
        int i40;
        Object obj5;
        int i41;
        Set set12;
        ContentHints contentHints6;
        int i42;
        int i43;
        long j6;
        ExtractedStream extractedStream6;
        String str17;
        AudioQuality audioQuality8;
        String str18;
        ContentHints contentHints7;
        DefaultMediaClock defaultMediaClock9;
        Boolean bool;
        Boolean bool2;
        ExtractedStream extractedStream7;
        ExtractedStream extractedStream8;
        DefaultMediaClock defaultMediaClock10 = defaultMediaClock;
        if (continuationImpl instanceof C01211) {
            c01211 = (C01211) continuationImpl;
            int i44 = c01211.label;
            if ((i44 & Integer.MIN_VALUE) != 0) {
                c01211.label = i44 - Integer.MIN_VALUE;
            } else {
                c01211 = new C01211(continuationImpl);
            }
        }
        C01211 c012112 = c01211;
        Object objExtractWithWebKidsFallback = c012112.result;
        int i45 = c012112.label;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline02 = this.logger;
        InnerTube innerTube2 = this.innerTube;
        CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            switch (i45) {
                case 0:
                    ResultKt.throwOnFailure(objExtractWithWebKidsFallback);
                    contentHints.getClass();
                    String str19 = contentHints.playbackClientOverrideId;
                    Map mapSingletonMap = Collections.singletonMap("wantVideo", String.valueOf(false));
                    mapSingletonMap.getClass();
                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, "InnerTubeExtractor", "stream extraction started", mapSingletonMap, 4);
                    if (str19 != null) {
                        PlaybackClientCatalog playbackClientCatalog = PlaybackClientCatalog.INSTANCE;
                        PlaybackClientManifest playbackClientManifestFindManifest = PlaybackClientCatalog.findManifest(str19);
                        String str20 = (playbackClientManifestFindManifest == null || !playbackClientManifestFindManifest.request.embedded) ? null : str19;
                        int i46 = str20 != null ? 1 : 0;
                        if (i46 != 0) {
                            c012112.L$0 = null;
                            c012112.L$1 = contentHints;
                            c012112.L$2 = null;
                            c012112.L$3 = null;
                            c012112.L$4 = null;
                            c012112.L$5 = defaultMediaClock10;
                            c012112.L$6 = null;
                            c012112.J$0 = j;
                            c012112.I$0 = i46;
                            c012112.label = 1;
                            objExtractWithEmbeddedConfig = extractWithEmbeddedConfig(str, contentHints, set, str2, j, audioQuality, defaultMediaClock10, c012112);
                            if (objExtractWithEmbeddedConfig == coroutineSingletons4) {
                                return coroutineSingletons4;
                            }
                            contentHints3 = contentHints;
                            extractedStream = (ExtractedStream) objExtractWithEmbeddedConfig;
                            if (extractedStream == null) {
                                return extractedStream;
                            }
                            throwExtractionFailure(contentHints3, defaultMediaClock10);
                            throw null;
                        }
                        if (str19 == null) {
                            Boolean bool3 = contentHints.isExplicit;
                            Boolean bool4 = Boolean.TRUE;
                            int i47 = (Intrinsics.areEqual(bool3, bool4) || Intrinsics.areEqual(contentHints.isAgeRestricted, bool4) || Intrinsics.areEqual(contentHints.isUploaded, bool4)) ? 0 : 1;
                            if (i47 == 0 || Intrinsics.areEqual(contentHints.isKidsContent, Boolean.TRUE) || !((str8 = innerTube2.sessionSnapshot().visitorData) == null || StringsKt.isBlank(str8))) {
                                i = 0;
                                if (i47 == 0 && i == 0) {
                                    c012112.L$0 = str;
                                    c012112.L$1 = contentHints;
                                    c012112.L$2 = set;
                                    c012112.L$3 = audioQuality;
                                    c012112.L$4 = str2;
                                    c012112.L$5 = defaultMediaClock10;
                                    c012112.L$6 = deferredCoroutine;
                                    c012112.J$0 = j;
                                    c012112.I$0 = i46;
                                    c012112.I$1 = 0;
                                    c012112.I$2 = i47;
                                    c012112.I$3 = i;
                                    c012112.label = 2;
                                    i2 = i;
                                    pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline02;
                                    innerTube = innerTube2;
                                    str3 = "InnerTubeExtractor";
                                    int i48 = i46;
                                    i3 = 0;
                                    coroutineSingletons = coroutineSingletons4;
                                    i4 = 1;
                                    Object objExtractWithConfig$default = extractWithConfig$default(this, str, contentHints, set, str2, new PlayerConfig("", null, innerTube2.sessionSnapshot().visitorData, null, null), j, false, audioQuality, defaultMediaClock, null, c012112, 1536);
                                    c012112 = c012112;
                                    if (objExtractWithConfig$default == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    set3 = set;
                                    audioQuality3 = audioQuality;
                                    str6 = str2;
                                    defaultMediaClock3 = defaultMediaClock;
                                    deferredCoroutine3 = deferredCoroutine;
                                    i8 = i48;
                                    i9 = i47;
                                    obj = objExtractWithConfig$default;
                                    i10 = 0;
                                    str7 = str;
                                    j2 = j;
                                    ContentHints contentHints8 = contentHints;
                                    extractedStream2 = (ExtractedStream) obj;
                                    if (extractedStream2 == null) {
                                        return extractedStream2;
                                    }
                                    contentHints2 = contentHints8;
                                    i6 = i9;
                                    i5 = i8;
                                    set2 = set3;
                                    str5 = str6;
                                    i7 = i10;
                                    audioQuality2 = audioQuality3;
                                    str4 = str7;
                                    deferredCoroutine2 = deferredCoroutine3;
                                    defaultMediaClock2 = defaultMediaClock3;
                                    i11 = i2;
                                    if (contentHints2.playbackClientOverrideId == null) {
                                        set4 = set2;
                                        i12 = i3;
                                        c012112.L$0 = str4;
                                        c012112.L$1 = contentHints2;
                                        c012112.L$2 = set4;
                                        c012112.L$3 = audioQuality2;
                                        c012112.L$4 = str5;
                                        c012112.L$5 = defaultMediaClock2;
                                        c012112.L$6 = deferredCoroutine2;
                                        c012112.J$0 = j2;
                                        c012112.I$0 = i5;
                                        c012112.I$1 = i7;
                                        c012112.I$2 = i6;
                                        c012112.I$3 = i11;
                                        c012112.I$4 = i12;
                                        c012112.label = 3;
                                        int i49 = i5;
                                        int i50 = i7;
                                        ?? r11 = i12;
                                        Set set13 = set4;
                                        objExtractWithDiagnostics$extractWithWatchConfig = extractWithDiagnostics$extractWithWatchConfig(this, str4, contentHints2, set13, str5, j2, audioQuality2, defaultMediaClock2, deferredCoroutine2, r11, c012112);
                                        if (objExtractWithDiagnostics$extractWithWatchConfig != coroutineSingletons) {
                                        }
                                    }
                                } else {
                                    i2 = i;
                                    pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline02;
                                    innerTube = innerTube2;
                                    str3 = "InnerTubeExtractor";
                                    int i51 = i46;
                                    i3 = 0;
                                    i4 = 1;
                                    coroutineSingletons = coroutineSingletons4;
                                    str4 = str;
                                    contentHints2 = contentHints;
                                    set2 = set;
                                    audioQuality2 = audioQuality;
                                    str5 = str2;
                                    j2 = j;
                                    defaultMediaClock2 = defaultMediaClock;
                                    deferredCoroutine2 = deferredCoroutine;
                                    i5 = i51;
                                    i6 = i47;
                                    i7 = 0;
                                    i11 = i2;
                                    if (contentHints2.playbackClientOverrideId == null && innerTube.hasSapCookieAuth()) {
                                        if (i7 == 0) {
                                            Boolean bool5 = contentHints2.isExplicit;
                                            set4 = set2;
                                            Boolean bool6 = Boolean.TRUE;
                                            if (Intrinsics.areEqual(bool5, bool6) || Intrinsics.areEqual(contentHints2.isAgeRestricted, bool6) || Intrinsics.areEqual(contentHints2.isUploaded, bool6)) {
                                            }
                                            c012112.L$0 = str4;
                                            c012112.L$1 = contentHints2;
                                            c012112.L$2 = set4;
                                            c012112.L$3 = audioQuality2;
                                            c012112.L$4 = str5;
                                            c012112.L$5 = defaultMediaClock2;
                                            c012112.L$6 = deferredCoroutine2;
                                            c012112.J$0 = j2;
                                            c012112.I$0 = i5;
                                            c012112.I$1 = i7;
                                            c012112.I$2 = i6;
                                            c012112.I$3 = i11;
                                            c012112.I$4 = i12;
                                            c012112.label = 3;
                                            int i492 = i5;
                                            int i502 = i7;
                                            ?? r112 = i12;
                                            Set set132 = set4;
                                            objExtractWithDiagnostics$extractWithWatchConfig = extractWithDiagnostics$extractWithWatchConfig(this, str4, contentHints2, set132, str5, j2, audioQuality2, defaultMediaClock2, deferredCoroutine2, r112, c012112);
                                            if (objExtractWithDiagnostics$extractWithWatchConfig != coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                            str9 = str4;
                                            i13 = r112 == true ? 1 : 0;
                                            set5 = set132;
                                            deferredCoroutine4 = deferredCoroutine2;
                                            j3 = j2;
                                            i14 = i6;
                                            i15 = i502;
                                            defaultMediaClock4 = defaultMediaClock2;
                                            i16 = i492;
                                            try {
                                                int i52 = i11;
                                                extractedStream3 = (ExtractedStream) objExtractWithDiagnostics$extractWithWatchConfig;
                                                i17 = i13;
                                                str10 = str9;
                                                i18 = i52;
                                            } catch (Exception e) {
                                                e = e;
                                                if (i11 != 0) {
                                                }
                                            }
                                            long j7 = j3;
                                            DeferredCoroutine deferredCoroutine7 = deferredCoroutine4;
                                            int i53 = i14;
                                            int i54 = i15;
                                            audioQuality4 = audioQuality2;
                                            int i55 = i16;
                                            if (extractedStream3 != null) {
                                                return extractedStream3;
                                            }
                                            if (i18 != 0) {
                                                c012112.L$0 = str10;
                                                c012112.L$1 = contentHints2;
                                                c012112.L$2 = set5;
                                                c012112.L$3 = audioQuality4;
                                                c012112.L$4 = str5;
                                                c012112.L$5 = defaultMediaClock4;
                                                c012112.L$6 = deferredCoroutine7;
                                                c012112.J$0 = j7;
                                                c012112.I$0 = i55;
                                                c012112.I$1 = i54;
                                                c012112.I$2 = i53;
                                                c012112.I$3 = i18;
                                                c012112.I$4 = i17;
                                                c012112.label = 4;
                                                i19 = i17;
                                                C01211 c012113 = c012112;
                                                DefaultMediaClock defaultMediaClock11 = defaultMediaClock4;
                                                i20 = i53;
                                                set7 = set5;
                                                int i56 = i18;
                                                Object objExtractWithConfig$default2 = extractWithConfig$default(this, str10, contentHints2, set7, str5, new PlayerConfig("", null, innerTube.sessionSnapshot().visitorData, null, null), j7, false, audioQuality4, defaultMediaClock11, null, c012113, 1536);
                                                c012112 = c012113;
                                                if (objExtractWithConfig$default2 == coroutineSingletons) {
                                                    return coroutineSingletons;
                                                }
                                                i24 = i56;
                                                obj2 = objExtractWithConfig$default2;
                                                j5 = j7;
                                                defaultMediaClock6 = defaultMediaClock11;
                                                i25 = i54;
                                                deferredCoroutine6 = deferredCoroutine7;
                                                i26 = i55;
                                                extractedStream4 = (ExtractedStream) obj2;
                                                if (extractedStream4 == null) {
                                                    return extractedStream4;
                                                }
                                                set6 = set7;
                                                i23 = i26;
                                                DefaultMediaClock defaultMediaClock12 = defaultMediaClock6;
                                                i21 = i24;
                                                i22 = i25;
                                                j4 = j5;
                                                audioQuality5 = audioQuality4;
                                                deferredCoroutine5 = deferredCoroutine6;
                                                defaultMediaClock5 = defaultMediaClock12;
                                                i27 = i19;
                                                int i57 = i20;
                                                if (i27 == 0) {
                                                    EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str3, "signed-out watch config fallback", null, 12);
                                                    c012112.L$0 = str10;
                                                    c012112.L$1 = contentHints2;
                                                    c012112.L$2 = set6;
                                                    c012112.L$3 = audioQuality5;
                                                    c012112.L$4 = str5;
                                                    c012112.L$5 = defaultMediaClock5;
                                                    c012112.L$6 = null;
                                                    c012112.J$0 = j4;
                                                    c012112.I$0 = i23;
                                                    c012112.I$1 = i22;
                                                    c012112.I$2 = i57;
                                                    i28 = i21;
                                                    c012112.I$3 = i28;
                                                    c012112.I$4 = i27;
                                                    c012112.label = 5;
                                                    int i58 = i23;
                                                    Set set14 = set6;
                                                    int i59 = i22;
                                                    Object objExtractWithDiagnostics$extractWithWatchConfig2 = extractWithDiagnostics$extractWithWatchConfig(this, str10, contentHints2, set14, str5, j4, audioQuality5, defaultMediaClock5, deferredCoroutine5, false, c012112);
                                                    coroutineSingletons3 = coroutineSingletons;
                                                    if (objExtractWithDiagnostics$extractWithWatchConfig2 == coroutineSingletons3) {
                                                        return coroutineSingletons3;
                                                    }
                                                    contentHints5 = contentHints2;
                                                    i36 = i57;
                                                    str13 = str10;
                                                    set10 = set14;
                                                    i37 = i59;
                                                    i38 = i27;
                                                    obj4 = objExtractWithDiagnostics$extractWithWatchConfig2;
                                                    audioQuality6 = audioQuality5;
                                                    defaultMediaClock8 = defaultMediaClock5;
                                                    str14 = str5;
                                                    i39 = i58;
                                                    extractedStream5 = (ExtractedStream) obj4;
                                                    if (extractedStream5 == null) {
                                                        return extractedStream5;
                                                    }
                                                    DefaultMediaClock defaultMediaClock13 = defaultMediaClock8;
                                                    i29 = i39;
                                                    str5 = str14;
                                                    defaultMediaClock5 = defaultMediaClock13;
                                                    i27 = i38;
                                                    set8 = set10;
                                                    str10 = str13;
                                                    coroutineSingletons2 = coroutineSingletons3;
                                                    i22 = i37;
                                                    i30 = i36;
                                                    contentHints2 = contentHints5;
                                                    if (contentHints2.playbackClientOverrideId == null || Intrinsics.areEqual(contentHints2.isUploaded, Boolean.TRUE)) {
                                                        str15 = str10;
                                                        audioQuality7 = audioQuality6;
                                                        str16 = str5;
                                                        set11 = set8;
                                                        str17 = str16;
                                                        audioQuality8 = audioQuality7;
                                                        str18 = str15;
                                                        StreamResolveException.Reason reasonClassifyPlayabilityFailures = EntryPoints.classifyPlayabilityFailures((ArrayList) defaultMediaClock5.listener);
                                                        if (contentHints2.playbackClientOverrideId == null && contentHints2.isKidsContent == null) {
                                                            bool = contentHints2.isExplicit;
                                                            bool2 = Boolean.TRUE;
                                                            if (!Intrinsics.areEqual(bool, bool2) && !Intrinsics.areEqual(contentHints2.isAgeRestricted, bool2) && !Intrinsics.areEqual(contentHints2.isUploaded, bool2) && reasonClassifyPlayabilityFailures != StreamResolveException.Reason.AGE_RESTRICTED) {
                                                                c012112.L$0 = null;
                                                                c012112.L$1 = contentHints2;
                                                                c012112.L$2 = null;
                                                                c012112.L$3 = null;
                                                                c012112.L$4 = null;
                                                                c012112.L$5 = defaultMediaClock5;
                                                                c012112.L$6 = null;
                                                                c012112.J$0 = j4;
                                                                c012112.I$0 = i29;
                                                                c012112.I$1 = i22;
                                                                c012112.I$2 = i30;
                                                                c012112.I$3 = i28;
                                                                c012112.I$4 = i27;
                                                                c012112.label = 8;
                                                                ContentHints contentHints9 = contentHints2;
                                                                DefaultMediaClock defaultMediaClock14 = defaultMediaClock5;
                                                                objExtractWithWebKidsFallback = extractWithWebKidsFallback(str18, contentHints9, set11, str17, j4, audioQuality8, defaultMediaClock14, c012112);
                                                                contentHints7 = contentHints9;
                                                                defaultMediaClock9 = defaultMediaClock14;
                                                                if (objExtractWithWebKidsFallback == coroutineSingletons2) {
                                                                    return coroutineSingletons2;
                                                                }
                                                                extractedStream8 = (ExtractedStream) objExtractWithWebKidsFallback;
                                                                if (extractedStream8 != null) {
                                                                    return extractedStream8;
                                                                }
                                                            }
                                                        }
                                                        contentHints7 = contentHints2;
                                                        defaultMediaClock9 = defaultMediaClock5;
                                                    } else {
                                                        c012112.L$0 = str10;
                                                        c012112.L$1 = contentHints2;
                                                        c012112.L$2 = set8;
                                                        c012112.L$3 = audioQuality6;
                                                        c012112.L$4 = str5;
                                                        c012112.L$5 = defaultMediaClock5;
                                                        c012112.L$6 = null;
                                                        c012112.J$0 = j4;
                                                        c012112.I$0 = i29;
                                                        c012112.I$1 = i22;
                                                        c012112.I$2 = i30;
                                                        c012112.I$3 = i28;
                                                        c012112.I$4 = i27;
                                                        c012112.label = 7;
                                                        String str21 = str10;
                                                        String str22 = str5;
                                                        AudioQuality audioQuality9 = audioQuality6;
                                                        Set set15 = set8;
                                                        Object objExtractWithEmbeddedConfig2 = extractWithEmbeddedConfig(str21, contentHints2, set15, str22, j4, audioQuality9, defaultMediaClock5, c012112);
                                                        str15 = str21;
                                                        str16 = str22;
                                                        audioQuality7 = audioQuality9;
                                                        if (objExtractWithEmbeddedConfig2 == coroutineSingletons2) {
                                                            return coroutineSingletons2;
                                                        }
                                                        i40 = i27;
                                                        obj5 = objExtractWithEmbeddedConfig2;
                                                        i41 = i22;
                                                        set12 = set15;
                                                        int i60 = i28;
                                                        contentHints6 = contentHints2;
                                                        i42 = i60;
                                                        long j8 = j4;
                                                        i43 = i29;
                                                        j6 = j8;
                                                        extractedStream7 = (ExtractedStream) obj5;
                                                        if (extractedStream7 == null) {
                                                            return extractedStream7;
                                                        }
                                                        ContentHints contentHints10 = contentHints6;
                                                        i28 = i42;
                                                        contentHints2 = contentHints10;
                                                        i29 = i43;
                                                        j4 = j6;
                                                        set11 = set12;
                                                        i27 = i40;
                                                        i22 = i41;
                                                        str17 = str16;
                                                        audioQuality8 = audioQuality7;
                                                        str18 = str15;
                                                        StreamResolveException.Reason reasonClassifyPlayabilityFailures2 = EntryPoints.classifyPlayabilityFailures((ArrayList) defaultMediaClock5.listener);
                                                        if (contentHints2.playbackClientOverrideId == null) {
                                                            bool = contentHints2.isExplicit;
                                                            bool2 = Boolean.TRUE;
                                                            if (!Intrinsics.areEqual(bool, bool2)) {
                                                                c012112.L$0 = null;
                                                                c012112.L$1 = contentHints2;
                                                                c012112.L$2 = null;
                                                                c012112.L$3 = null;
                                                                c012112.L$4 = null;
                                                                c012112.L$5 = defaultMediaClock5;
                                                                c012112.L$6 = null;
                                                                c012112.J$0 = j4;
                                                                c012112.I$0 = i29;
                                                                c012112.I$1 = i22;
                                                                c012112.I$2 = i30;
                                                                c012112.I$3 = i28;
                                                                c012112.I$4 = i27;
                                                                c012112.label = 8;
                                                                ContentHints contentHints92 = contentHints2;
                                                                DefaultMediaClock defaultMediaClock142 = defaultMediaClock5;
                                                                objExtractWithWebKidsFallback = extractWithWebKidsFallback(str18, contentHints92, set11, str17, j4, audioQuality8, defaultMediaClock142, c012112);
                                                                contentHints7 = contentHints92;
                                                                defaultMediaClock9 = defaultMediaClock142;
                                                                if (objExtractWithWebKidsFallback == coroutineSingletons2) {
                                                                }
                                                                extractedStream8 = (ExtractedStream) objExtractWithWebKidsFallback;
                                                                if (extractedStream8 != null) {
                                                                }
                                                            }
                                                        }
                                                        contentHints7 = contentHints2;
                                                        defaultMediaClock9 = defaultMediaClock5;
                                                    }
                                                } else {
                                                    int i61 = i23;
                                                    int i62 = i21;
                                                    CoroutineSingletons coroutineSingletons5 = coroutineSingletons;
                                                    Set set16 = set6;
                                                    String str23 = str3;
                                                    PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline03 = pathKt$$ExternalSyntheticBUOutline0;
                                                    if (innerTube.hasSapCookieAuth()) {
                                                        Map mapSingletonMap2 = Collections.singletonMap("authenticated", "true");
                                                        mapSingletonMap2.getClass();
                                                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline03, str23, "authenticated watch page retry", mapSingletonMap2, 4);
                                                        c012112.L$0 = str10;
                                                        c012112.L$1 = contentHints2;
                                                        c012112.L$2 = set16;
                                                        c012112.L$3 = audioQuality5;
                                                        c012112.L$4 = str5;
                                                        c012112.L$5 = defaultMediaClock5;
                                                        c012112.L$6 = null;
                                                        c012112.J$0 = j4;
                                                        c012112.I$0 = i61;
                                                        c012112.I$1 = i22;
                                                        c012112.I$2 = i57;
                                                        c012112.I$3 = i62;
                                                        c012112.I$4 = i27;
                                                        c012112.label = 6;
                                                        int i63 = i22;
                                                        coroutineSingletons2 = coroutineSingletons5;
                                                        Object objExtractWithDiagnostics$extractWithWatchConfig3 = extractWithDiagnostics$extractWithWatchConfig(this, str10, contentHints2, set16, str5, j4, audioQuality5, defaultMediaClock5, deferredCoroutine5, true, c012112);
                                                        if (objExtractWithDiagnostics$extractWithWatchConfig3 == coroutineSingletons2) {
                                                            return coroutineSingletons2;
                                                        }
                                                        str11 = str10;
                                                        i31 = i62;
                                                        contentHints4 = contentHints2;
                                                        i32 = i57;
                                                        i33 = i27;
                                                        set9 = set16;
                                                        obj3 = objExtractWithDiagnostics$extractWithWatchConfig3;
                                                        i34 = i63;
                                                        audioQuality6 = audioQuality5;
                                                        defaultMediaClock7 = defaultMediaClock5;
                                                        str12 = str5;
                                                        i35 = i61;
                                                        extractedStream6 = (ExtractedStream) obj3;
                                                        if (extractedStream6 == null) {
                                                            return extractedStream6;
                                                        }
                                                        DefaultMediaClock defaultMediaClock15 = defaultMediaClock7;
                                                        i29 = i35;
                                                        str5 = str12;
                                                        defaultMediaClock5 = defaultMediaClock15;
                                                        i27 = i33;
                                                        i22 = i34;
                                                        set8 = set9;
                                                        i30 = i32;
                                                        contentHints2 = contentHints4;
                                                        i28 = i31;
                                                        str10 = str11;
                                                        if (contentHints2.playbackClientOverrideId == null) {
                                                        }
                                                        str15 = str10;
                                                        audioQuality7 = audioQuality6;
                                                        str16 = str5;
                                                        set11 = set8;
                                                        str17 = str16;
                                                        audioQuality8 = audioQuality7;
                                                        str18 = str15;
                                                        StreamResolveException.Reason reasonClassifyPlayabilityFailures22 = EntryPoints.classifyPlayabilityFailures((ArrayList) defaultMediaClock5.listener);
                                                        if (contentHints2.playbackClientOverrideId == null) {
                                                        }
                                                        contentHints7 = contentHints2;
                                                        defaultMediaClock9 = defaultMediaClock5;
                                                    } else {
                                                        i28 = i62;
                                                        coroutineSingletons2 = coroutineSingletons5;
                                                        audioQuality6 = audioQuality5;
                                                        i29 = i61;
                                                        set8 = set16;
                                                        i30 = i57;
                                                        if (contentHints2.playbackClientOverrideId == null) {
                                                        }
                                                        str15 = str10;
                                                        audioQuality7 = audioQuality6;
                                                        str16 = str5;
                                                        set11 = set8;
                                                        str17 = str16;
                                                        audioQuality8 = audioQuality7;
                                                        str18 = str15;
                                                        StreamResolveException.Reason reasonClassifyPlayabilityFailures222 = EntryPoints.classifyPlayabilityFailures((ArrayList) defaultMediaClock5.listener);
                                                        if (contentHints2.playbackClientOverrideId == null) {
                                                        }
                                                        contentHints7 = contentHints2;
                                                        defaultMediaClock9 = defaultMediaClock5;
                                                    }
                                                }
                                            } else {
                                                i19 = i17;
                                                i20 = i53;
                                                i21 = i18;
                                                j4 = j7;
                                                audioQuality5 = audioQuality4;
                                                defaultMediaClock5 = defaultMediaClock4;
                                                i22 = i54;
                                                deferredCoroutine5 = deferredCoroutine7;
                                                set6 = set5;
                                                i23 = i55;
                                                i27 = i19;
                                                int i572 = i20;
                                                if (i27 == 0) {
                                                }
                                            }
                                        } else {
                                            set4 = set2;
                                        }
                                        i12 = i4;
                                        c012112.L$0 = str4;
                                        c012112.L$1 = contentHints2;
                                        c012112.L$2 = set4;
                                        c012112.L$3 = audioQuality2;
                                        c012112.L$4 = str5;
                                        c012112.L$5 = defaultMediaClock2;
                                        c012112.L$6 = deferredCoroutine2;
                                        c012112.J$0 = j2;
                                        c012112.I$0 = i5;
                                        c012112.I$1 = i7;
                                        c012112.I$2 = i6;
                                        c012112.I$3 = i11;
                                        c012112.I$4 = i12;
                                        c012112.label = 3;
                                        int i4922 = i5;
                                        int i5022 = i7;
                                        ?? r1122 = i12;
                                        Set set1322 = set4;
                                        objExtractWithDiagnostics$extractWithWatchConfig = extractWithDiagnostics$extractWithWatchConfig(this, str4, contentHints2, set1322, str5, j2, audioQuality2, defaultMediaClock2, deferredCoroutine2, r1122, c012112);
                                        if (objExtractWithDiagnostics$extractWithWatchConfig != coroutineSingletons) {
                                        }
                                    } else {
                                        set4 = set2;
                                    }
                                    i12 = i3;
                                    c012112.L$0 = str4;
                                    c012112.L$1 = contentHints2;
                                    c012112.L$2 = set4;
                                    c012112.L$3 = audioQuality2;
                                    c012112.L$4 = str5;
                                    c012112.L$5 = defaultMediaClock2;
                                    c012112.L$6 = deferredCoroutine2;
                                    c012112.J$0 = j2;
                                    c012112.I$0 = i5;
                                    c012112.I$1 = i7;
                                    c012112.I$2 = i6;
                                    c012112.I$3 = i11;
                                    c012112.I$4 = i12;
                                    c012112.label = 3;
                                    int i49222 = i5;
                                    int i50222 = i7;
                                    ?? r11222 = i12;
                                    Set set13222 = set4;
                                    objExtractWithDiagnostics$extractWithWatchConfig = extractWithDiagnostics$extractWithWatchConfig(this, str4, contentHints2, set13222, str5, j2, audioQuality2, defaultMediaClock2, deferredCoroutine2, r11222, c012112);
                                    if (objExtractWithDiagnostics$extractWithWatchConfig != coroutineSingletons) {
                                    }
                                }
                            } else {
                                set.getClass();
                                ClientFallbackStrategy clientFallbackStrategy = this.clientDirector.fallbackStrategy;
                                ContentAwareFallbackStrategy contentAwareFallbackStrategy = clientFallbackStrategy instanceof ContentAwareFallbackStrategy ? (ContentAwareFallbackStrategy) clientFallbackStrategy : null;
                                if (contentAwareFallbackStrategy != null && (playbackClientOptionFind = PlaybackClientCatalog.find("VISIONOS_0_1")) != null) {
                                    PlaybackClientManifest playbackClientManifest = playbackClientOptionFind.manifest;
                                    if (playbackClientManifest.selectionMode == ClientSelectionMode.PROBE_ONLY && !contentAwareFallbackStrategy.isExcluded(playbackClientManifest, set, EmptySet.INSTANCE, false)) {
                                        i = 1;
                                    }
                                    if (i47 == 0) {
                                    }
                                    i2 = i;
                                    pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline02;
                                    innerTube = innerTube2;
                                    str3 = "InnerTubeExtractor";
                                    int i512 = i46;
                                    i3 = 0;
                                    i4 = 1;
                                    coroutineSingletons = coroutineSingletons4;
                                    str4 = str;
                                    contentHints2 = contentHints;
                                    set2 = set;
                                    audioQuality2 = audioQuality;
                                    str5 = str2;
                                    j2 = j;
                                    defaultMediaClock2 = defaultMediaClock;
                                    deferredCoroutine2 = deferredCoroutine;
                                    i5 = i512;
                                    i6 = i47;
                                    i7 = 0;
                                    i11 = i2;
                                    if (contentHints2.playbackClientOverrideId == null) {
                                    }
                                }
                            }
                        }
                    }
                    throwExtractionFailure(contentHints7, defaultMediaClock9);
                    throw null;
                case 1:
                    DefaultMediaClock defaultMediaClock16 = c012112.L$5;
                    Set set17 = c012112.L$2;
                    contentHints3 = c012112.L$1;
                    ResultKt.throwOnFailure(objExtractWithWebKidsFallback);
                    defaultMediaClock10 = defaultMediaClock16;
                    objExtractWithEmbeddedConfig = objExtractWithWebKidsFallback;
                    extractedStream = (ExtractedStream) objExtractWithEmbeddedConfig;
                    if (extractedStream == null) {
                    }
                    break;
                case 2:
                    int i64 = c012112.I$3;
                    int i65 = c012112.I$2;
                    int i66 = c012112.I$1;
                    int i67 = c012112.I$0;
                    j2 = c012112.J$0;
                    ?? r9 = c012112.L$6;
                    defaultMediaClock3 = c012112.L$5;
                    String str24 = c012112.L$4;
                    i3 = 0;
                    audioQuality3 = c012112.L$3;
                    set3 = c012112.L$2;
                    contentHints = c012112.L$1;
                    str7 = c012112.L$0;
                    ResultKt.throwOnFailure(objExtractWithWebKidsFallback);
                    i2 = i64;
                    str3 = "InnerTubeExtractor";
                    pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline02;
                    i4 = 1;
                    i9 = i65;
                    i8 = i67;
                    obj = objExtractWithWebKidsFallback;
                    innerTube = innerTube2;
                    i10 = i66;
                    str6 = str24;
                    coroutineSingletons = coroutineSingletons4;
                    deferredCoroutine3 = r9;
                    ContentHints contentHints82 = contentHints;
                    extractedStream2 = (ExtractedStream) obj;
                    if (extractedStream2 == null) {
                    }
                    break;
                case 3:
                    i13 = c012112.I$4;
                    int i68 = c012112.I$3;
                    i14 = c012112.I$2;
                    i15 = c012112.I$1;
                    i16 = c012112.I$0;
                    j3 = c012112.J$0;
                    ?? r13 = c012112.L$6;
                    DefaultMediaClock defaultMediaClock17 = c012112.L$5;
                    String str25 = c012112.L$4;
                    AudioQuality audioQuality10 = c012112.L$3;
                    set5 = c012112.L$2;
                    ContentHints contentHints11 = c012112.L$1;
                    str9 = c012112.L$0;
                    try {
                        ResultKt.throwOnFailure(objExtractWithWebKidsFallback);
                        coroutineSingletons = coroutineSingletons4;
                        defaultMediaClock4 = defaultMediaClock17;
                        str3 = "InnerTubeExtractor";
                        pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline02;
                        deferredCoroutine4 = r13;
                        objExtractWithDiagnostics$extractWithWatchConfig = objExtractWithWebKidsFallback;
                        str5 = str25;
                        i11 = i68;
                        innerTube = innerTube2;
                        audioQuality2 = audioQuality10;
                        contentHints2 = contentHints11;
                        int i522 = i11;
                        extractedStream3 = (ExtractedStream) objExtractWithDiagnostics$extractWithWatchConfig;
                        i17 = i13;
                        str10 = str9;
                        i18 = i522;
                    } catch (Exception e2) {
                        e = e2;
                        coroutineSingletons = coroutineSingletons4;
                        defaultMediaClock4 = defaultMediaClock17;
                        str3 = "InnerTubeExtractor";
                        pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline02;
                        innerTube = innerTube2;
                        deferredCoroutine4 = r13;
                        str5 = str25;
                        audioQuality2 = audioQuality10;
                        i11 = i68;
                        contentHints2 = contentHints11;
                        if (i11 != 0) {
                        }
                    }
                    long j72 = j3;
                    DeferredCoroutine deferredCoroutine72 = deferredCoroutine4;
                    int i532 = i14;
                    int i542 = i15;
                    audioQuality4 = audioQuality2;
                    int i552 = i16;
                    if (extractedStream3 != null) {
                    }
                    break;
                case 4:
                    int i69 = c012112.I$4;
                    int i70 = c012112.I$3;
                    int i71 = c012112.I$2;
                    i25 = c012112.I$1;
                    i26 = c012112.I$0;
                    long j9 = c012112.J$0;
                    ?? r113 = c012112.L$6;
                    defaultMediaClock6 = c012112.L$5;
                    String str26 = c012112.L$4;
                    AudioQuality audioQuality11 = c012112.L$3;
                    Set set18 = c012112.L$2;
                    ContentHints contentHints12 = c012112.L$1;
                    String str27 = c012112.L$0;
                    ResultKt.throwOnFailure(objExtractWithWebKidsFallback);
                    i19 = i69;
                    i24 = i70;
                    i20 = i71;
                    str3 = "InnerTubeExtractor";
                    pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline02;
                    str5 = str26;
                    set7 = set18;
                    contentHints2 = contentHints12;
                    str10 = str27;
                    coroutineSingletons = coroutineSingletons4;
                    obj2 = objExtractWithWebKidsFallback;
                    innerTube = innerTube2;
                    j5 = j9;
                    audioQuality4 = audioQuality11;
                    deferredCoroutine6 = r113;
                    extractedStream4 = (ExtractedStream) obj2;
                    if (extractedStream4 == null) {
                    }
                    break;
                case 5:
                    int i72 = c012112.I$4;
                    int i73 = c012112.I$3;
                    i36 = c012112.I$2;
                    i37 = c012112.I$1;
                    i39 = c012112.I$0;
                    j4 = c012112.J$0;
                    defaultMediaClock8 = c012112.L$5;
                    str14 = c012112.L$4;
                    audioQuality6 = c012112.L$3;
                    set10 = c012112.L$2;
                    ContentHints contentHints13 = c012112.L$1;
                    str13 = c012112.L$0;
                    ResultKt.throwOnFailure(objExtractWithWebKidsFallback);
                    coroutineSingletons3 = coroutineSingletons4;
                    contentHints5 = contentHints13;
                    i28 = i73;
                    i38 = i72;
                    obj4 = objExtractWithWebKidsFallback;
                    extractedStream5 = (ExtractedStream) obj4;
                    if (extractedStream5 == null) {
                    }
                    break;
                case 6:
                    int i74 = c012112.I$4;
                    i31 = c012112.I$3;
                    i32 = c012112.I$2;
                    i34 = c012112.I$1;
                    i35 = c012112.I$0;
                    j4 = c012112.J$0;
                    defaultMediaClock7 = c012112.L$5;
                    str12 = c012112.L$4;
                    audioQuality6 = c012112.L$3;
                    set9 = c012112.L$2;
                    contentHints4 = c012112.L$1;
                    String str28 = c012112.L$0;
                    ResultKt.throwOnFailure(objExtractWithWebKidsFallback);
                    coroutineSingletons2 = coroutineSingletons4;
                    str11 = str28;
                    i33 = i74;
                    obj3 = objExtractWithWebKidsFallback;
                    extractedStream6 = (ExtractedStream) obj3;
                    if (extractedStream6 == null) {
                    }
                    break;
                case 7:
                    i40 = c012112.I$4;
                    i42 = c012112.I$3;
                    i30 = c012112.I$2;
                    i41 = c012112.I$1;
                    i43 = c012112.I$0;
                    j6 = c012112.J$0;
                    defaultMediaClock5 = c012112.L$5;
                    str16 = c012112.L$4;
                    audioQuality7 = c012112.L$3;
                    Set set19 = c012112.L$2;
                    contentHints6 = c012112.L$1;
                    String str29 = c012112.L$0;
                    ResultKt.throwOnFailure(objExtractWithWebKidsFallback);
                    set12 = set19;
                    coroutineSingletons2 = coroutineSingletons4;
                    str15 = str29;
                    obj5 = objExtractWithWebKidsFallback;
                    extractedStream7 = (ExtractedStream) obj5;
                    if (extractedStream7 == null) {
                    }
                    break;
                case 8:
                    defaultMediaClock9 = c012112.L$5;
                    Set set20 = c012112.L$2;
                    contentHints7 = c012112.L$1;
                    ResultKt.throwOnFailure(objExtractWithWebKidsFallback);
                    extractedStream8 = (ExtractedStream) objExtractWithWebKidsFallback;
                    if (extractedStream8 != null) {
                    }
                    throwExtractionFailure(contentHints7, defaultMediaClock9);
                    throw null;
                default:
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object extractWithEmbeddedConfig(String str, ContentHints contentHints, Set set, String str2, long j, AudioQuality audioQuality, DefaultMediaClock defaultMediaClock, ContinuationImpl continuationImpl) throws IOException {
        C01221 c01221;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0;
        DefaultMediaClock defaultMediaClock2;
        FileLock fileLock;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline02;
        String str3;
        long j2;
        DefaultMediaClock defaultMediaClock3;
        AudioQuality audioQuality2;
        long j3;
        String str4;
        Set set2;
        Object obj;
        ContentHints contentHints2;
        String simpleName;
        String str5;
        ClientRequestCapabilities clientRequestCapabilities;
        if (continuationImpl instanceof C01221) {
            c01221 = (C01221) continuationImpl;
            int i = c01221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01221.label = i - Integer.MIN_VALUE;
            } else {
                c01221 = new C01221(continuationImpl);
            }
        }
        C01221 c012212 = c01221;
        Object obj2 = c012212.result;
        int i2 = c012212.label;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline03 = this.logger;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i2 == 0) {
                pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline03;
                ResultKt.throwOnFailure(obj2);
                long epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                try {
                    fileLock = this.configParser;
                    c012212.L$0 = str;
                    c012212.L$1 = contentHints;
                    c012212.L$2 = set;
                    c012212.L$3 = str2;
                    c012212.L$4 = audioQuality;
                    defaultMediaClock2 = defaultMediaClock;
                } catch (Exception e) {
                    e = e;
                    defaultMediaClock2 = defaultMediaClock;
                }
                try {
                    c012212.L$5 = defaultMediaClock2;
                } catch (Exception e2) {
                    e = e2;
                    pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline0;
                    ((ArrayList) defaultMediaClock2.rendererClockSource).add(e);
                    simpleName = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
                    if (simpleName == null) {
                        simpleName = "unknown";
                    }
                    Map mapSingletonMap = Collections.singletonMap("exceptionType", simpleName);
                    mapSingletonMap.getClass();
                    EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, "InnerTubeExtractor", "embedded config unavailable", mapSingletonMap, 4);
                    return null;
                }
                try {
                    c012212.J$0 = j;
                    c012212.J$1 = epochMilliseconds;
                    c012212.label = 1;
                    Object objFetchEmbeddedConfig = ((YtConfigParserImpl) fileLock.lockFilename).fetchEmbeddedConfig(str, c012212);
                    if (objFetchEmbeddedConfig != coroutineSingletons) {
                        str3 = str;
                        j2 = epochMilliseconds;
                        defaultMediaClock3 = defaultMediaClock2;
                        pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline0;
                        audioQuality2 = audioQuality;
                        j3 = j;
                        str4 = str2;
                        set2 = set;
                        obj = objFetchEmbeddedConfig;
                        contentHints2 = contentHints;
                        PlayerConfig playerConfig = (PlayerConfig) obj;
                        str5 = playerConfig.encryptedHostFlags;
                        if (str5 != null) {
                        }
                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, "InnerTubeExtractor", "embedded config missing encrypted host flags", null, 12);
                        return null;
                    }
                    return coroutineSingletons;
                } catch (Exception e3) {
                    e = e3;
                    pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline0;
                    ((ArrayList) defaultMediaClock2.rendererClockSource).add(e);
                    simpleName = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
                    if (simpleName == null) {
                    }
                    Map mapSingletonMap2 = Collections.singletonMap("exceptionType", simpleName);
                    mapSingletonMap2.getClass();
                    EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, "InnerTubeExtractor", "embedded config unavailable", mapSingletonMap2, 4);
                    return null;
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Set set3 = c012212.L$2;
                ResultKt.throwOnFailure(obj2);
                return obj2;
            }
            long j4 = c012212.J$1;
            pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline03;
            long j5 = c012212.J$0;
            DefaultMediaClock defaultMediaClock4 = c012212.L$5;
            AudioQuality audioQuality3 = c012212.L$4;
            String str6 = c012212.L$3;
            Set set4 = c012212.L$2;
            ContentHints contentHints3 = c012212.L$1;
            String str7 = c012212.L$0;
            try {
                ResultKt.throwOnFailure(obj2);
                defaultMediaClock3 = defaultMediaClock4;
                j2 = j4;
                pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline0;
                set2 = set4;
                str3 = str7;
                j3 = j5;
                str4 = str6;
                obj = obj2;
                contentHints2 = contentHints3;
                audioQuality2 = audioQuality3;
            } catch (Exception e4) {
                e = e4;
                defaultMediaClock2 = defaultMediaClock4;
                pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline0;
                ((ArrayList) defaultMediaClock2.rendererClockSource).add(e);
                simpleName = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
                if (simpleName == null) {
                }
                Map mapSingletonMap22 = Collections.singletonMap("exceptionType", simpleName);
                mapSingletonMap22.getClass();
                EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, "InnerTubeExtractor", "embedded config unavailable", mapSingletonMap22, 4);
                return null;
            }
            try {
                PlayerConfig playerConfig2 = (PlayerConfig) obj;
                str5 = playerConfig2.encryptedHostFlags;
                if (str5 != null || StringsKt.isBlank(str5)) {
                    EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, "InnerTubeExtractor", "embedded config missing encrypted host flags", null, 12);
                    return null;
                }
                if (playerConfig2.signatureTimestamp == null) {
                    EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, "InnerTubeExtractor", "embedded config missing signature timestamp", null, 12);
                    return null;
                }
                Map mapSingletonMap3 = Collections.singletonMap("elapsedMs", String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j2));
                mapSingletonMap3.getClass();
                Set set5 = set2;
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, "InnerTubeExtractor", "embedded config ready", mapSingletonMap3, 4);
                String str8 = contentHints2.playbackClientOverrideId;
                if (str8 != null) {
                    PlaybackClientCatalog playbackClientCatalog = PlaybackClientCatalog.INSTANCE;
                    PlaybackClientManifest playbackClientManifestFindManifest = PlaybackClientCatalog.findManifest(str8);
                    if (playbackClientManifestFindManifest == null || (clientRequestCapabilities = playbackClientManifestFindManifest.request) == null || !clientRequestCapabilities.embedded) {
                        str8 = null;
                    }
                    if (str8 == null) {
                        str8 = "WEB_EMBEDDED_PLAYER";
                    }
                    ContentHints contentHintsCopy$default = ContentHints.copy$default(contentHints2, null, str8, 1787);
                    c012212.L$0 = null;
                    c012212.L$1 = null;
                    c012212.L$2 = null;
                    c012212.L$3 = null;
                    c012212.L$4 = null;
                    c012212.L$5 = null;
                    c012212.J$0 = j3;
                    c012212.J$1 = j2;
                    c012212.label = 2;
                    Object objExtractWithConfig$default = extractWithConfig$default(this, str3, contentHintsCopy$default, set5, str4, playerConfig2, j3, false, audioQuality2, defaultMediaClock3, null, c012212, 1600);
                    if (objExtractWithConfig$default != coroutineSingletons) {
                        return objExtractWithConfig$default;
                    }
                }
                return coroutineSingletons;
            } catch (Exception e5) {
                e = e5;
                defaultMediaClock2 = defaultMediaClock3;
                ((ArrayList) defaultMediaClock2.rendererClockSource).add(e);
                simpleName = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
                if (simpleName == null) {
                }
                Map mapSingletonMap222 = Collections.singletonMap("exceptionType", simpleName);
                mapSingletonMap222.getClass();
                EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, "InnerTubeExtractor", "embedded config unavailable", mapSingletonMap222, 4);
                return null;
            }
        } catch (CancellationException e6) {
            throw e6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object extractWithWebKidsFallback(String str, ContentHints contentHints, Set set, String str2, long j, AudioQuality audioQuality, DefaultMediaClock defaultMediaClock, ContinuationImpl continuationImpl) throws IOException {
        C01231 c01231;
        ContentHints contentHints2;
        DefaultMediaClock defaultMediaClock2;
        long j2;
        String str3;
        AudioQuality audioQuality2;
        Set set2;
        Object obj;
        String str4;
        PlayerConfig playerConfig;
        if (continuationImpl instanceof C01231) {
            c01231 = (C01231) continuationImpl;
            int i = c01231.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01231.label = i - Integer.MIN_VALUE;
            } else {
                c01231 = new C01231(continuationImpl);
            }
        }
        C01231 c012312 = c01231;
        Object obj2 = c012312.result;
        int i2 = c012312.label;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            long epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds();
            c012312.L$0 = str;
            contentHints2 = contentHints;
            c012312.L$1 = contentHints2;
            c012312.L$2 = set;
            c012312.L$3 = str2;
            c012312.L$4 = audioQuality;
            defaultMediaClock2 = defaultMediaClock;
            c012312.L$5 = defaultMediaClock2;
            j2 = j;
            c012312.J$0 = j2;
            c012312.label = 1;
            Object cachedPlayerConfig = getCachedPlayerConfig(false, epochMilliseconds, c012312);
            if (cachedPlayerConfig != obj3) {
                str3 = str2;
                audioQuality2 = audioQuality;
                set2 = set;
                obj = cachedPlayerConfig;
                str4 = str;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set3 = c012312.L$2;
            ResultKt.throwOnFailure(obj2);
            return obj2;
        }
        long j3 = c012312.J$0;
        DefaultMediaClock defaultMediaClock3 = c012312.L$5;
        AudioQuality audioQuality3 = c012312.L$4;
        String str5 = c012312.L$3;
        set2 = c012312.L$2;
        ContentHints contentHints3 = c012312.L$1;
        String str6 = c012312.L$0;
        ResultKt.throwOnFailure(obj2);
        j2 = j3;
        contentHints2 = contentHints3;
        defaultMediaClock2 = defaultMediaClock3;
        audioQuality2 = audioQuality3;
        str3 = str5;
        obj = obj2;
        str4 = str6;
        CachedPlayerConfig cachedPlayerConfig2 = (CachedPlayerConfig) obj;
        if (cachedPlayerConfig2 == null || (playerConfig = cachedPlayerConfig2.config) == null) {
            return null;
        }
        Map mapSingletonMap = Collections.singletonMap("fallback", "kids");
        mapSingletonMap.getClass();
        EntryPoints.d$default(this.logger, "InnerTubeExtractor", "kids fallback attempted", mapSingletonMap, 4);
        ContentHints contentHintsCopy$default = ContentHints.copy$default(contentHints2, null, "WEB_KIDS", 1789);
        c012312.L$0 = null;
        c012312.L$1 = null;
        c012312.L$2 = null;
        c012312.L$3 = null;
        c012312.L$4 = null;
        c012312.L$5 = null;
        c012312.J$0 = j2;
        c012312.label = 2;
        Object objExtractWithConfig$default = extractWithConfig$default(this, str4, contentHintsCopy$default, set2, str3, playerConfig, j2, false, audioQuality2, defaultMediaClock2, null, c012312, 1600);
        return objExtractWithConfig$default == obj3 ? obj3 : objExtractWithConfig$default;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getCachedPlayerConfig(boolean z, long j, ContinuationImpl continuationImpl) {
        C01241 c01241;
        MutexImpl mutexImpl;
        if (continuationImpl instanceof C01241) {
            c01241 = (C01241) continuationImpl;
            int i = c01241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01241.label = i - Integer.MIN_VALUE;
            } else {
                c01241 = new C01241(continuationImpl);
            }
        }
        Object obj = c01241.result;
        int i2 = c01241.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MutexImpl mutexImpl2 = this.playerConfigFetchMutex;
            c01241.L$0 = mutexImpl2;
            c01241.Z$0 = z;
            c01241.J$0 = j;
            c01241.label = 1;
            Object objLock = mutexImpl2.lock(c01241);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objLock == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutexImpl = mutexImpl2;
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = c01241.J$0;
            z = c01241.Z$0;
            mutexImpl = c01241.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            return getCachedPlayerConfigLocked(j, z);
        } finally {
            mutexImpl.unlock(null);
        }
    }

    public final CachedPlayerConfig getCachedPlayerConfigLocked(long j, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        LinkedHashMap linkedHashMap = this.playerConfigCache;
        CachedPlayerConfig cachedPlayerConfig = (CachedPlayerConfig) linkedHashMap.get(boolValueOf);
        if (cachedPlayerConfig == null) {
            return null;
        }
        if (!Intrinsics.areEqual(cachedPlayerConfig.identity, configIdentity(z))) {
            linkedHashMap.remove(Boolean.valueOf(z));
            return null;
        }
        if (j - cachedPlayerConfig.cachedAtMs <= 10800000) {
            return cachedPlayerConfig;
        }
        linkedHashMap.remove(Boolean.valueOf(z));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object prewarm(ContinuationImpl continuationImpl) throws Throwable {
        C01251 c01251;
        long epochMilliseconds;
        String strM;
        long j;
        long j2;
        String str;
        long j3;
        DiscordRpcManager.AnonymousClass4 anonymousClass4;
        InnerTube innerTube = this.innerTube;
        if (continuationImpl instanceof C01251) {
            c01251 = (C01251) continuationImpl;
            int i = c01251.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01251.label = i - Integer.MIN_VALUE;
            } else {
                c01251 = new C01251(continuationImpl);
            }
        }
        Object objFetchFreshVisitorData = c01251.result;
        int i2 = c01251.label;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0 = this.logger;
        byte b = 2;
        Continuation continuation = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
            } catch (Exception e) {
                e = e;
            }
            if (i2 == 0) {
                ResultKt.throwOnFailure(objFetchFreshVisitorData);
                epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                InnerTube.SessionSnapshot sessionSnapshot = innerTube.sessionSnapshot();
                if (this.tokenProvider.getCapabilities().providers.isEmpty()) {
                    str = null;
                } else {
                    String str2 = sessionSnapshot.visitorData;
                    if (str2 == null) {
                        c01251.J$0 = epochMilliseconds;
                        c01251.label = 1;
                        objFetchFreshVisitorData = innerTube.fetchFreshVisitorData(sessionSnapshot, false, c01251);
                        if (objFetchFreshVisitorData == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        str = str2;
                    }
                }
                MutatorMutex.AnonymousClass2 anonymousClass2 = new MutatorMutex.AnonymousClass2(this, continuation, b);
                c01251.L$1 = str;
                c01251.J$0 = epochMilliseconds;
                c01251.label = 2;
                objFetchFreshVisitorData = AwaitKt.coroutineScope(anonymousClass2, c01251);
                if (objFetchFreshVisitorData != coroutineSingletons) {
                    j3 = epochMilliseconds;
                    anonymousClass4 = new DiscordRpcManager.AnonymousClass4(this, (List) objFetchFreshVisitorData, str, (Continuation) null);
                    c01251.L$1 = null;
                    c01251.J$0 = j3;
                    c01251.label = 3;
                    if (AwaitKt.coroutineScope(anonymousClass4, c01251) != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    j3 = c01251.J$0;
                    str = c01251.L$1;
                    try {
                        ResultKt.throwOnFailure(objFetchFreshVisitorData);
                        anonymousClass4 = new DiscordRpcManager.AnonymousClass4(this, (List) objFetchFreshVisitorData, str, (Continuation) null);
                        c01251.L$1 = null;
                        c01251.J$0 = j3;
                        c01251.label = 3;
                    } catch (Exception e2) {
                        e = e2;
                        epochMilliseconds = j3;
                        strM = Format$$ExternalSyntheticOutline0.m(e);
                        if (strM == null) {
                        }
                        Map mapSingletonMap = Collections.singletonMap("exceptionType", strM);
                        mapSingletonMap.getClass();
                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTubeExtractor", "player config prewarm failed", mapSingletonMap, 4);
                        c01251.L$1 = null;
                        c01251.J$0 = epochMilliseconds;
                        c01251.label = 4;
                        if (this.cipherService.prewarmEjs(c01251) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (AwaitKt.coroutineScope(anonymousClass4, c01251) != coroutineSingletons) {
                        j2 = j3;
                        Map mapSingletonMap2 = Collections.singletonMap("elapsedMs", String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j2));
                        mapSingletonMap2.getClass();
                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTubeExtractor", "prewarm completed", mapSingletonMap2, 4);
                        return Unit.INSTANCE;
                    }
                    return coroutineSingletons;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = c01251.J$0;
                    ResultKt.throwOnFailure(objFetchFreshVisitorData);
                    j2 = j;
                    Map mapSingletonMap22 = Collections.singletonMap("elapsedMs", String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j2));
                    mapSingletonMap22.getClass();
                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTubeExtractor", "prewarm completed", mapSingletonMap22, 4);
                    return Unit.INSTANCE;
                }
                j2 = c01251.J$0;
                try {
                    ResultKt.throwOnFailure(objFetchFreshVisitorData);
                } catch (Exception e3) {
                    e = e3;
                    epochMilliseconds = j2;
                    strM = Format$$ExternalSyntheticOutline0.m(e);
                    if (strM == null) {
                        strM = "unknown";
                    }
                    Map mapSingletonMap3 = Collections.singletonMap("exceptionType", strM);
                    mapSingletonMap3.getClass();
                    EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTubeExtractor", "player config prewarm failed", mapSingletonMap3, 4);
                    c01251.L$1 = null;
                    c01251.J$0 = epochMilliseconds;
                    c01251.label = 4;
                    if (this.cipherService.prewarmEjs(c01251) != coroutineSingletons) {
                        j = epochMilliseconds;
                        j2 = j;
                        Map mapSingletonMap222 = Collections.singletonMap("elapsedMs", String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j2));
                        mapSingletonMap222.getClass();
                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTubeExtractor", "prewarm completed", mapSingletonMap222, 4);
                        return Unit.INSTANCE;
                    }
                    return coroutineSingletons;
                }
                Map mapSingletonMap2222 = Collections.singletonMap("elapsedMs", String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j2));
                mapSingletonMap2222.getClass();
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTubeExtractor", "prewarm completed", mapSingletonMap2222, 4);
                return Unit.INSTANCE;
            }
            epochMilliseconds = c01251.J$0;
            ResultKt.throwOnFailure(objFetchFreshVisitorData);
            str = (String) objFetchFreshVisitorData;
            MutatorMutex.AnonymousClass2 anonymousClass22 = new MutatorMutex.AnonymousClass2(this, continuation, b);
            c01251.L$1 = str;
            c01251.J$0 = epochMilliseconds;
            c01251.label = 2;
            objFetchFreshVisitorData = AwaitKt.coroutineScope(anonymousClass22, c01251);
            if (objFetchFreshVisitorData != coroutineSingletons) {
            }
            return coroutineSingletons;
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    public final Object resolveBoundedContentLength(Long l, String str, Map map, boolean z, C01201 c01201) {
        Continuation continuation = null;
        if (l != null) {
            if (l.longValue() <= 0) {
                l = null;
            }
            if (l != null) {
                return new Long(l.longValue());
            }
        }
        if (!z) {
            return null;
        }
        Path.Companion companion = Duration.Companion;
        return AwaitKt.m1899withTimeoutOrNullKLykuaI(InstantKt.toDuration(8, DurationUnit.SECONDS), new DataStoreKt$get$2((Object) this, (Object) str, (Object) map, continuation, (byte) 1), c01201);
    }
}
