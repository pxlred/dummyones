package com.metrolist.innertubex.extraction;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.runtime.snapshots.SnapshotApplyConflictException;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.navigation.NavDeepLinkRequest;
import coil3.network.NetworkFetcher$doFetch$fetchResult$1;
import com.metrolist.innertube.YouTube$$ExternalSyntheticLambda2;
import com.metrolist.innertubex.InnerTube;
import com.metrolist.innertubex.InnerTube$playerWithSessionBound$3;
import com.metrolist.innertubex.InnerTubeLogEvent;
import com.metrolist.innertubex.InnerTubeLogLevel;
import com.metrolist.innertubex.extraction.strategy.ClientFailureKind;
import com.metrolist.innertubex.extraction.strategy.ClientFallbackStrategy;
import com.metrolist.innertubex.extraction.strategy.ClientHealthMonitor;
import com.metrolist.innertubex.extraction.strategy.ClientHealthScope;
import com.metrolist.innertubex.extraction.strategy.ClientPoTokenCapabilities;
import com.metrolist.innertubex.extraction.strategy.ClientSelectionRequest;
import com.metrolist.innertubex.extraction.strategy.ClientSelectionResult;
import com.metrolist.innertubex.extraction.strategy.ContentAwareFallbackStrategy;
import com.metrolist.innertubex.extraction.strategy.PlaybackClientCatalog;
import com.metrolist.innertubex.extraction.strategy.PlaybackClientManifest;
import com.metrolist.innertubex.extraction.strategy.PlaybackTransportPreference;
import com.metrolist.innertubex.extraction.strategy.PoTokenProviderKind;
import com.metrolist.innertubex.extraction.strategy.PoTokenRequirement;
import com.metrolist.innertubex.extraction.strategy.PoTokenRule;
import com.metrolist.innertubex.extraction.strategy.RejectedClient;
import com.metrolist.innertubex.extraction.strategy.SelectedClient;
import com.metrolist.innertubex.models.PoTokenBinding;
import com.metrolist.innertubex.models.YouTubeClient;
import com.metrolist.innertubex.models.response.PlayerResponse;
import com.metrolist.music.App;
import com.metrolist.music.utils.potoken.PoTokenGenerator;
import dagger.hilt.EntryPoints;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlin.time.InstantJvmKt;
import kotlin.time.InstantKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonImpl;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.Path;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class PlayerClientDirector {
    public final ClientFallbackStrategy fallbackStrategy;
    public final InnerTube innerTube;
    public final JsonImpl json;
    public final PathKt$$ExternalSyntheticBUOutline0 logger;
    public final int maxPlayerRequests;
    public final TokenProvider tokenProvider;
    public final boolean usesAutomaticCatalog;
    public static final int DEFAULT_MAX_PLAYER_REQUESTS = PlaybackClientCatalog.automaticManifests.size() * 2;
    public static final Regex N_PARAMETER_REGEX = new Regex("[?&]n=[^&]+", 0);
    public static final Regex UNSAFE_PROFILE_CHARACTERS = new Regex("[^A-Za-z0-9_.-]");
    public static final Set DYNAMIC_WEB_VERSION_CLIENT_NAMES = ArraysKt.toSet(new String[]{"WEB", "WEB_EMBEDDED_PLAYER"});
    public static final Set TRANSPORT_PROBE_CLIENT_NAMES = ArraysKt.toSet(new String[]{"IOS_MUSIC", "ANDROID_KIDS", "ANDROID_PRODUCER", "MEDIA_CONNECT_FRONTEND"});
    public static final Set KNOWN_DRM_KEYS = ArraysKt.toSet(new String[]{"contentprotection", "contentprotectionids", "drmfamilies", "drmfamily", "drmparameters", "drmparams", "drmtracktype", "fairplay", "licenseinfo", "licenseinfos", "licenseurl", "playready", "widevine"});

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class ClientAttempt {
        public final PlayerResponse response;
        public final String streamingDataPoToken;
        public final boolean usedPoToken;

        public ClientAttempt(PlayerResponse playerResponse, boolean z, String str) {
            this.response = playerResponse;
            this.usedPoToken = z;
            this.streamingDataPoToken = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClientAttempt)) {
                return false;
            }
            ClientAttempt clientAttempt = (ClientAttempt) obj;
            return Intrinsics.areEqual(this.response, clientAttempt.response) && this.usedPoToken == clientAttempt.usedPoToken && Intrinsics.areEqual(this.streamingDataPoToken, clientAttempt.streamingDataPoToken);
        }

        public final int hashCode() {
            int iM = IntIntPair$$ExternalSyntheticOutline0.m(this.response.hashCode() * 31, this.usedPoToken, 31);
            String str = this.streamingDataPoToken;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ClientAttempt(response=");
            sb.append(this.response);
            sb.append(", usedPoToken=");
            sb.append(this.usedPoToken);
            sb.append(", streamingDataPoToken=");
            return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.streamingDataPoToken, ")");
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class ClientAttemptResult {
        public final ClientAttempt attempt;
        public final PlayabilityFailure failure;
        public final PlayerResponse observedResponse;
        public final Throwable requestFailure;
        public final boolean tokenFetchUnavailable;
        public final boolean tokenUnavailable;

        public ClientAttemptResult(ClientAttempt clientAttempt, PlayabilityFailure playabilityFailure, Exception exc, boolean z, PlayerResponse playerResponse, int i) {
            exc = (i & 4) != 0 ? null : exc;
            z = (i & 8) != 0 ? false : z;
            boolean z2 = (i & 16) == 0;
            playerResponse = (i & 32) != 0 ? null : playerResponse;
            this.attempt = clientAttempt;
            this.failure = playabilityFailure;
            this.requestFailure = exc;
            this.tokenUnavailable = z;
            this.tokenFetchUnavailable = z2;
            this.observedResponse = playerResponse;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClientAttemptResult)) {
                return false;
            }
            ClientAttemptResult clientAttemptResult = (ClientAttemptResult) obj;
            return Intrinsics.areEqual(this.attempt, clientAttemptResult.attempt) && Intrinsics.areEqual(this.failure, clientAttemptResult.failure) && Intrinsics.areEqual(this.requestFailure, clientAttemptResult.requestFailure) && this.tokenUnavailable == clientAttemptResult.tokenUnavailable && this.tokenFetchUnavailable == clientAttemptResult.tokenFetchUnavailable && Intrinsics.areEqual(this.observedResponse, clientAttemptResult.observedResponse);
        }

        public final int hashCode() {
            ClientAttempt clientAttempt = this.attempt;
            int iHashCode = (clientAttempt == null ? 0 : clientAttempt.hashCode()) * 31;
            PlayabilityFailure playabilityFailure = this.failure;
            int iHashCode2 = (iHashCode + (playabilityFailure == null ? 0 : playabilityFailure.hashCode())) * 31;
            Throwable th = this.requestFailure;
            int iM = IntIntPair$$ExternalSyntheticOutline0.m(IntIntPair$$ExternalSyntheticOutline0.m((iHashCode2 + (th == null ? 0 : th.hashCode())) * 31, this.tokenUnavailable, 31), this.tokenFetchUnavailable, 31);
            PlayerResponse playerResponse = this.observedResponse;
            return iM + (playerResponse != null ? playerResponse.hashCode() : 0);
        }

        public final String toString() {
            return "ClientAttemptResult(attempt=" + this.attempt + ", failure=" + this.failure + ", requestFailure=" + this.requestFailure + ", tokenUnavailable=" + this.tokenUnavailable + ", tokenFetchUnavailable=" + this.tokenFetchUnavailable + ", observedResponse=" + this.observedResponse + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class TokenPlan {
        public final PoTokenBinding gvsBinding;
        public final boolean gvsRequired;
        public final PoTokenBinding playerBinding;
        public final boolean playerRequired;

        public TokenPlan(PoTokenBinding poTokenBinding, PoTokenBinding poTokenBinding2, boolean z, boolean z2) {
            this.playerBinding = poTokenBinding;
            this.gvsBinding = poTokenBinding2;
            this.playerRequired = z;
            this.gvsRequired = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TokenPlan)) {
                return false;
            }
            TokenPlan tokenPlan = (TokenPlan) obj;
            return this.playerBinding == tokenPlan.playerBinding && this.gvsBinding == tokenPlan.gvsBinding && this.playerRequired == tokenPlan.playerRequired && this.gvsRequired == tokenPlan.gvsRequired;
        }

        public final boolean getCanMint() {
            return (this.playerBinding == null && this.gvsBinding == null) ? false : true;
        }

        public final int hashCode() {
            PoTokenBinding poTokenBinding = this.playerBinding;
            int iHashCode = (poTokenBinding == null ? 0 : poTokenBinding.hashCode()) * 31;
            PoTokenBinding poTokenBinding2 = this.gvsBinding;
            return Boolean.hashCode(this.gvsRequired) + IntIntPair$$ExternalSyntheticOutline0.m((iHashCode + (poTokenBinding2 != null ? poTokenBinding2.hashCode() : 0)) * 31, this.playerRequired, 31);
        }

        public final String toString() {
            return "TokenPlan(playerBinding=" + this.playerBinding + ", gvsBinding=" + this.gvsBinding + ", playerRequired=" + this.playerRequired + ", gvsRequired=" + this.gvsRequired + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.PlayerClientDirector$requestPlayer$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public YouTubeClient L$0;
        public NavDeepLinkRequest L$6;
        public PlayerRequestKey L$8;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayerClientDirector.this.requestPlayer(null, null, null, null, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.PlayerClientDirector$requestPlayerWithoutTimeout$1, reason: invalid class name and case insensitive filesystem */
    public final class C01261 extends ContinuationImpl {
        public long J$0;
        public YouTubeClient L$0;
        public String L$1;
        public String L$6;
        public int label;
        public /* synthetic */ Object result;

        public C01261(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayerClientDirector.this.requestPlayerWithoutTimeout(null, null, null, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.PlayerClientDirector$tryPlayer$1, reason: invalid class name and case insensitive filesystem */
    public final class C01271 extends ContinuationImpl {
        public SelectedClient L$0;
        public String L$1;
        public PlayerConfig L$2;
        public ContentHints L$3;
        public InnerTube.SessionSnapshot L$4;
        public NavDeepLinkRequest L$5;
        public Deferred L$6;
        public YouTubeClient L$7;
        public TokenPlan L$8;
        public boolean Z$0;
        public boolean Z$1;
        public boolean Z$2;
        public boolean Z$3;
        public int label;
        public /* synthetic */ Object result;

        public C01271(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayerClientDirector.this.tryPlayer(null, null, null, null, false, false, false, null, null, false, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.extraction.PlayerClientDirector$tryTokenizedPlayer$1, reason: invalid class name and case insensitive filesystem */
    public final class C01281 extends ContinuationImpl {
        public long J$0;
        public SelectedClient L$0;
        public TokenPlan L$1;
        public InnerTube.SessionSnapshot L$10;
        public String L$11;
        public String L$13;
        public String L$14;
        public String L$2;
        public PlayerConfig L$3;
        public InnerTube.SessionSnapshot L$4;
        public PlayabilityFailure L$5;
        public PlayerResponse L$6;
        public NavDeepLinkRequest L$7;
        public Deferred L$8;
        public YouTubeClient L$9;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public C01281(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayerClientDirector.this.tryTokenizedPlayer(null, null, null, null, null, null, null, null, false, null, this);
        }
    }

    public PlayerClientDirector(InnerTube innerTube, ClientFallbackStrategy clientFallbackStrategy, TokenProvider tokenProvider, ClientHealthMonitor clientHealthMonitor, PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0) {
        innerTube.getClass();
        this.innerTube = innerTube;
        this.fallbackStrategy = clientFallbackStrategy;
        this.tokenProvider = tokenProvider;
        this.logger = pathKt$$ExternalSyntheticBUOutline0;
        this.maxPlayerRequests = DEFAULT_MAX_PLAYER_REQUESTS;
        this.json = UuidKt.Json$default(new YouTube$$ExternalSyntheticLambda2((byte) 22));
        this.usesAutomaticCatalog = clientFallbackStrategy instanceof ContentAwareFallbackStrategy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean hasDrmValue(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            if (!((Map) jsonElement).isEmpty()) {
                return true;
            }
        } else if (jsonElement instanceof JsonArray) {
            Iterable<JsonElement> iterable = (Iterable) jsonElement;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                for (JsonElement jsonElement2 : iterable) {
                    if (jsonElement2 != null) {
                        if ((jsonElement2 instanceof JsonObject) || (jsonElement2 instanceof JsonArray)) {
                            return true;
                        }
                        if (jsonElement2 instanceof JsonPrimitive) {
                            String contentOrNull = JsonElementKt.getContentOrNull((JsonPrimitive) jsonElement2);
                            if (contentOrNull != null && !StringsKt.isBlank(contentOrNull) && !contentOrNull.equals("false") && !contentOrNull.equals("0")) {
                                return true;
                            }
                        }
                    }
                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                    return false;
                }
            }
        } else {
            if (!(jsonElement instanceof JsonPrimitive)) {
                PathKt$$ExternalSyntheticBUOutline0.m$1();
                return false;
            }
            String contentOrNull2 = JsonElementKt.getContentOrNull((JsonPrimitive) jsonElement);
            if (contentOrNull2 != null && !StringsKt.isBlank(contentOrNull2) && !contentOrNull2.equals("false") && !contentOrNull2.equals("0")) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasUsableSabrAudio(PlayerResponse playerResponse) {
        String str;
        PlayerResponse.PlayerConfig.MediaCommonConfig mediaCommonConfig;
        PlayerResponse.PlayerConfig.MediaCommonConfig.MediaUstreamerRequestConfig mediaUstreamerRequestConfig;
        PlayerResponse.StreamingData streamingData = playerResponse.streamingData;
        if (streamingData == null || (str = streamingData.serverAbrStreamingUrl) == null || StringsKt.isBlank(str)) {
            return false;
        }
        PlayerResponse.PlayerConfig playerConfig = playerResponse.playerConfig;
        String str2 = (playerConfig == null || (mediaCommonConfig = playerConfig.mediaCommonConfig) == null || (mediaUstreamerRequestConfig = mediaCommonConfig.mediaUstreamerRequestConfig) == null) ? null : mediaUstreamerRequestConfig.videoPlaybackUstreamerConfig;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return false;
        }
        List<PlayerResponse.StreamingData.Format> list = streamingData.adaptiveFormats;
        if (list != null && list.isEmpty()) {
            return false;
        }
        for (PlayerResponse.StreamingData.Format format : list) {
            if (format.isAudio() && format.itag > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isPlayable(PlayerResponse playerResponse, YouTubeClient youTubeClient) {
        boolean zHasUsableSabrAudio;
        String str;
        String str2;
        String str3;
        PlayerResponse.PlayabilityStatus playabilityStatus = playerResponse.playabilityStatus;
        PlayerResponse.StreamingData streamingData = playerResponse.streamingData;
        if (Intrinsics.areEqual(playabilityStatus.status, "OK") || youTubeClient.skipPlayerResponseValidation) {
            if (youTubeClient.useSabr) {
                zHasUsableSabrAudio = hasUsableSabrAudio(playerResponse);
            } else if (streamingData != null) {
                Collection collection = streamingData.formats;
                if (collection == null) {
                    collection = EmptyList.INSTANCE;
                }
                ArrayList arrayListPlus = CollectionsKt.plus((Iterable) streamingData.adaptiveFormats, collection);
                if (arrayListPlus.isEmpty()) {
                    String str4 = streamingData == null ? streamingData.hlsManifestUrl : null;
                    zHasUsableSabrAudio = str4 == null && !StringsKt.isBlank(str4);
                } else {
                    int size = arrayListPlus.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayListPlus.get(i);
                        i++;
                        PlayerResponse.StreamingData.Format format = (PlayerResponse.StreamingData.Format) obj;
                        if (format.isAudio() && (((str = format.url) != null && !StringsKt.isBlank(str)) || (((str2 = format.signatureCipher) != null && !StringsKt.isBlank(str2)) || ((str3 = format.cipher) != null && !StringsKt.isBlank(str3))))) {
                            break;
                        }
                    }
                    if (streamingData == null) {
                    }
                    if (str4 == null) {
                    }
                }
            }
            if (zHasUsableSabrAudio) {
                return true;
            }
        }
        return false;
    }

    public static boolean isSatisfiedByPremium(PoTokenRule poTokenRule, boolean z) {
        if (poTokenRule.requirement == PoTokenRequirement.REQUIRED) {
            return z && poTokenRule.premiumMayBypass;
        }
        return true;
    }

    public static JsonElement knownDrmValue(JsonObject jsonObject, String str) {
        Object next;
        Iterator it = jsonObject.content.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String lowerCase = ((String) ((Map.Entry) next).getKey()).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (lowerCase.equals(str)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (JsonElement) entry.getValue();
        }
        return null;
    }

    public static String legacyProfileId(YouTubeClient youTubeClient, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(youTubeClient.clientName);
        sb.append('_');
        String str = youTubeClient.friendlyName;
        if (str == null) {
            str = youTubeClient.clientVersion;
        }
        sb.append(str);
        if (youTubeClient.isEmbedded) {
            sb.append("_embedded");
        }
        return IntIntPair$$ExternalSyntheticOutline0.m(UNSAFE_PROFILE_CHARACTERS.replace(sb.toString(), "_"), "_", z ? "po" : "nopo");
    }

    public static String profileId(SelectedClient selectedClient, boolean z) {
        PlaybackClientManifest playbackClientManifest = selectedClient.manifest;
        if (playbackClientManifest != null) {
            return IntIntPair$$ExternalSyntheticOutline0.m(playbackClientManifest.id, "__", z ? "po" : "nopo");
        }
        return legacyProfileId(selectedClient.client, z);
    }

    public static Set profileIds(SelectedClient selectedClient, boolean z) {
        PlaybackClientManifest playbackClientManifest = selectedClient.manifest;
        if (playbackClientManifest == null) {
            return CharsKt.setOf(legacyProfileId(selectedClient.client, z));
        }
        PlaybackClientCatalog playbackClientCatalog = PlaybackClientCatalog.INSTANCE;
        return PlaybackClientCatalog.profileIds(playbackClientManifest, z);
    }

    public static String responseTransportOutcome(PlayerResponse playerResponse) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        PlayerResponse.StreamingData streamingData = playerResponse.streamingData;
        List<PlayerResponse.StreamingData.Format> list = streamingData != null ? streamingData.adaptiveFormats : null;
        List<PlayerResponse.StreamingData.Format> list2 = EmptyList.INSTANCE;
        if (list == null) {
            list = list2;
        }
        List list3 = streamingData != null ? streamingData.formats : null;
        if (list3 != null) {
            list2 = list3;
        }
        StringBuilder sb = new StringBuilder("response_shape:adaptive_direct=");
        String str7 = "absent";
        if (list.isEmpty()) {
            str = "absent";
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((PlayerResponse.StreamingData.Format) it.next()).url != null && (!StringsKt.isBlank(r8))) {
                    str = "present";
                    break;
                }
            }
            str = "absent";
        }
        sb.append(str);
        sb.append(",adaptive_cipher=");
        if (list.isEmpty()) {
            str2 = "absent";
        } else {
            for (PlayerResponse.StreamingData.Format format : list) {
                String str8 = format.signatureCipher;
                if ((str8 != null && !StringsKt.isBlank(str8)) || ((str6 = format.cipher) != null && !StringsKt.isBlank(str6))) {
                    str2 = "present";
                    break;
                }
            }
            str2 = "absent";
        }
        sb.append(str2);
        sb.append(",progressive_direct=");
        if (list2.isEmpty()) {
            str3 = "absent";
        } else {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((PlayerResponse.StreamingData.Format) it2.next()).url != null && (!StringsKt.isBlank(r4))) {
                    str3 = "present";
                    break;
                }
            }
            str3 = "absent";
        }
        sb.append(str3);
        sb.append(",progressive_cipher=");
        if (list2.isEmpty()) {
            str4 = "absent";
        } else {
            for (PlayerResponse.StreamingData.Format format2 : list2) {
                String str9 = format2.signatureCipher;
                if ((str9 != null && !StringsKt.isBlank(str9)) || ((str5 = format2.cipher) != null && !StringsKt.isBlank(str5))) {
                    str4 = "present";
                    break;
                }
            }
            str4 = "absent";
        }
        sb.append(str4);
        sb.append(",hls=");
        String str10 = streamingData != null ? streamingData.hlsManifestUrl : null;
        sb.append((str10 == null || StringsKt.isBlank(str10)) ? "absent" : "present");
        sb.append(",dash=");
        String str11 = streamingData != null ? streamingData.dashManifestUrl : null;
        sb.append((str11 == null || StringsKt.isBlank(str11)) ? "absent" : "present");
        sb.append(",sabr=");
        String str12 = streamingData != null ? streamingData.serverAbrStreamingUrl : null;
        if (str12 != null && !StringsKt.isBlank(str12)) {
            str7 = "present";
        }
        sb.append(str7);
        return sb.toString();
    }

    public static final PoTokenBinding tokenPlan$compatibleBinding(PlayerClientDirector playerClientDirector, PoTokenRule poTokenRule) {
        PoTokenBinding poTokenBinding = poTokenRule.binding;
        if (poTokenBinding == null || poTokenRule.requirement == PoTokenRequirement.NONE) {
            return null;
        }
        Set set = poTokenRule.providers;
        if ((set instanceof Collection) && set.isEmpty()) {
            return null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (playerClientDirector.tokenProvider.getCapabilities().providers.contains((PoTokenProviderKind) it.next())) {
                return poTokenBinding;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x04ab, code lost:
    
        r4.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x04ae, code lost:
    
        if (r7 == null) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x04b0, code lost:
    
        r8 = r7.request;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x04b2, code lost:
    
        if (r8 == null) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x04b6, code lost:
    
        if (r8.cookies != false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x04b8, code lost:
    
        r8 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x04bb, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x04bc, code lost:
    
        r15 = !r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x04c7, code lost:
    
        if (r0.tokenPlan(r1, false).getCanMint() == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x04c9, code lost:
    
        r8 = profileIds(r1, false);
        r60 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x04d5, code lost:
    
        if ((r8 instanceof java.util.Collection) == false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x04de, code lost:
    
        if (r8.isEmpty() == false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x04e1, code lost:
    
        r8 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x04e9, code lost:
    
        if (r8.hasNext() == false) goto L380;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x04f5, code lost:
    
        if (r13.contains((java.lang.String) r8.next()) == false) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x04f7, code lost:
    
        r8 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x04fa, code lost:
    
        r60 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x04fc, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x04fd, code lost:
    
        r15 = r8.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0501, code lost:
    
        if (r57 == false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0503, code lost:
    
        r33 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0505, code lost:
    
        r58 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0508, code lost:
    
        r33 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x050b, code lost:
    
        r39 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0516, code lost:
    
        if (r1.reasons.contains("manual override") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0521, code lost:
    
        if (r0.tokenPlan(r1, false).getCanMint() == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0523, code lost:
    
        if (r7 == null) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0525, code lost:
    
        r7 = r7.poTokens;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x052d, code lost:
    
        if (isSatisfiedByPremium(r7.player, false) == false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0535, code lost:
    
        if (isSatisfiedByPremium(r7.gvs, false) == false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x053c, code lost:
    
        if (r1.client.useWebPoTokens == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x053e, code lost:
    
        if (r33 == false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0541, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0543, code lost:
    
        r7 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0547, code lost:
    
        if (r4.playbackClientOverrideId == null) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0552, code lost:
    
        if (r0.tokenPlan(r1, false).getCanMint() == false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0556, code lost:
    
        if (r58 != false) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0558, code lost:
    
        if (r56 == false) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x055a, code lost:
    
        r8 = r14.clientName;
        com.metrolist.innertubex.models.YouTubeClient.INSTANCE.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0569, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r8, com.metrolist.innertubex.models.YouTubeClient.TVHTML5.clientName) == false) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x056c, code lost:
    
        r8 = r7;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x056f, code lost:
    
        r8 = r7;
        r7 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0572, code lost:
    
        r13 = (com.metrolist.innertubex.InnerTube.SessionSnapshot) r9.element;
        r0 = r6.contains(java.lang.Boolean.valueOf(r60));
        r12.L$0 = r2;
        r12.L$1 = r3;
        r12.L$2 = r4;
        r12.L$3 = r39;
        r12.L$5 = r11;
        r12.L$9 = r59;
        r12.L$10 = r9;
        r12.L$11 = r5;
        r33 = r6;
        r12.L$14 = r31;
        r12.L$16 = r10;
        r12.L$17 = r29;
        r12.L$18 = r28;
        r12.L$19 = r30;
        r12.L$20 = r33;
        r0 = r55;
        r12.L$21 = r0;
        r12.L$23 = r1;
        r12.L$24 = r14;
        r31 = r0;
        r12.Z$0 = r26;
        r12.Z$1 = r25;
        r0 = r24;
        r12.Z$3 = r0;
        r6 = r22;
        r12.J$0 = r6;
        r0 = r57;
        r12.I$0 = r0 ? 1 : 0;
        r23 = r0 ? 1 : 0;
        r12.I$1 = r32;
        r0 = r56;
        r12.I$2 = r0 ? 1 : 0;
        r40 = r6;
        r6 = r60;
        r12.I$3 = r6 ? 1 : 0;
        r12.I$5 = r15;
        r12.label = 2;
        r56 = r9;
        r57 = r15;
        r9 = r30;
        r36 = r34;
        r14 = r35;
        r35 = false;
        r24 = r59;
        r55 = r10;
        r34 = r28;
        r30 = r29;
        r29 = r6 ? 1 : 0;
        r28 = r0;
        r22 = r5;
        r13 = r21;
        r21 = r0 ? 1 : 0;
        r5 = tryPlayer(r1, r2, r3, r4, r8, false, r7, r13, r9, r0, r11, r12);
        r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x061c, code lost:
    
        if (r5 != r0) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x061e, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x061f, code lost:
    
        r10 = r55;
        r8 = r56;
        r56 = r2;
        r58 = r4;
        r55 = r5;
        r2 = r31;
        r0 = r14;
        r4 = r30;
        r7 = r32;
        r6 = r33;
        r15 = r39;
        r32 = r3;
        r3 = r34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:133:0x042b, B:125:0x0411], limit reached: 397 */
    /* JADX WARN: Path cross not found for [B:136:0x0431, B:141:0x043c], limit reached: 397 */
    /* JADX WARN: Path cross not found for [B:141:0x043c, B:136:0x0431], limit reached: 397 */
    /* JADX WARN: Path cross not found for [B:234:0x0684, B:252:0x06d2], limit reached: 397 */
    /* JADX WARN: Path cross not found for [B:259:0x06ed, B:263:0x06fc], limit reached: 397 */
    /* JADX WARN: Path cross not found for [B:365:0x09c0, B:358:0x096c], limit reached: 397 */
    /* JADX WARN: Path cross not found for [B:40:0x014b, B:29:0x0132], limit reached: 397 */
    /* JADX WARN: Path cross not found for [B:44:0x0173, B:48:0x017c], limit reached: 397 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x08eb  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0a02  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0a30  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x04ab A[EDGE_INSN: B:372:0x04ab->B:162:0x04ab BREAK  A[LOOP:0: B:111:0x03b7->B:161:0x04a1], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:376:0x03d7 A[EDGE_INSN: B:376:0x03d7->B:117:0x03d7 BREAK  A[LOOP:0: B:111:0x03b7->B:161:0x04a1], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x02ba A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x02c7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01f3 A[LOOP:3: B:59:0x01ed->B:61:0x01f3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [int] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r1v107, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v109, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v110, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v111, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v112, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v123 */
    /* JADX WARN: Type inference failed for: r1v71, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r1v99, types: [int] */
    /* JADX WARN: Type inference failed for: r50v0 */
    /* JADX WARN: Type inference failed for: r50v1, types: [int] */
    /* JADX WARN: Type inference failed for: r50v2 */
    /* JADX WARN: Type inference failed for: r54v0, types: [com.metrolist.innertubex.extraction.PlayerClientDirector] */
    /* JADX WARN: Type inference failed for: r8v91, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:222:0x061f -> B:223:0x0638). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPlayerResponses$com_github_MetrolistGroup_innertubex(String str, PlayerConfig playerConfig, ContentHints contentHints, Set set, boolean z, boolean z2, boolean z3, NavDeepLinkRequest navDeepLinkRequest, Deferred deferred, ContinuationImpl continuationImpl) {
        PlayerClientDirector$fetchPlayerResponses$1 playerClientDirector$fetchPlayerResponses$1;
        String str2;
        int i;
        InnerTube innerTube;
        EmptyList emptyList;
        Object obj;
        boolean z4;
        NavDeepLinkRequest navDeepLinkRequest2;
        String str3;
        Iterator it;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet;
        Ref$ObjectRef ref$ObjectRef;
        String str4;
        boolean z5;
        boolean z6;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String str5;
        Set set2;
        ClientHealthScope clientHealthScope;
        boolean z7;
        ArrayList arrayList4;
        ContentHints contentHints2;
        long j;
        int i2;
        PlayerConfig playerConfig2;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0;
        Object obj2;
        String str6;
        boolean z8;
        boolean z9;
        PlayerClientDirector$fetchPlayerResponses$1 playerClientDirector$fetchPlayerResponses$12;
        Deferred deferred2;
        boolean z10;
        boolean z11;
        Set setProfileIds;
        Iterator it2;
        boolean z12;
        TokenPlan tokenPlan;
        String str7;
        ArrayList arrayList5;
        NavDeepLinkRequest navDeepLinkRequest3;
        ArrayList arrayList6;
        String str8;
        InnerTube innerTube2;
        String str9;
        int i3;
        String str10;
        Deferred deferred3;
        NavDeepLinkRequest navDeepLinkRequest4;
        PlayerClientDirector$fetchPlayerResponses$1 playerClientDirector$fetchPlayerResponses$13;
        Throwable th;
        String strConcat;
        String str11;
        Object obj3;
        Object obj4;
        ArrayList arrayList7;
        ArrayList arrayList8;
        PlayerResponse.StreamingData streamingData;
        PlayerClientDirector playerClientDirector = this;
        if (continuationImpl instanceof PlayerClientDirector$fetchPlayerResponses$1) {
            playerClientDirector$fetchPlayerResponses$1 = (PlayerClientDirector$fetchPlayerResponses$1) continuationImpl;
            int i4 = playerClientDirector$fetchPlayerResponses$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                playerClientDirector$fetchPlayerResponses$1.label = i4 - Integer.MIN_VALUE;
            } else {
                playerClientDirector$fetchPlayerResponses$1 = new PlayerClientDirector$fetchPlayerResponses$1(playerClientDirector, continuationImpl);
            }
        }
        PlayerClientDirector$fetchPlayerResponses$1 playerClientDirector$fetchPlayerResponses$14 = playerClientDirector$fetchPlayerResponses$1;
        Object obj5 = playerClientDirector$fetchPlayerResponses$14.result;
        int i5 = playerClientDirector$fetchPlayerResponses$14.label;
        EmptyList emptyList2 = EmptyList.INSTANCE;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline02 = playerClientDirector.logger;
        int i6 = playerClientDirector.maxPlayerRequests;
        InnerTube innerTube3 = playerClientDirector.innerTube;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj5);
            long epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds();
            InnerTube.SessionSnapshot sessionSnapshot = innerTube3.sessionSnapshot();
            String str12 = playerConfig.visitorData;
            if (str12 == null || StringsKt.isBlank(str12) || (str7 = playerConfig.encryptedHostFlags) == null || StringsKt.isBlank(str7)) {
                str12 = null;
            }
            if (str12 == null) {
                str12 = sessionSnapshot.visitorData;
                if (str12 == null || StringsKt.isBlank(str12)) {
                    str12 = null;
                }
                if (str12 == null && ((str12 = playerConfig.visitorData) == null || StringsKt.isBlank(str12))) {
                    str2 = null;
                }
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                InnerTube.SessionSnapshot sessionSnapshotCopy$default = InnerTube.SessionSnapshot.copy$default(sessionSnapshot, null, str2, null, null, null, null, false, false, 0L, 509);
                ref$ObjectRef2.element = sessionSnapshotCopy$default;
                String str13 = sessionSnapshotCopy$default.sapisid;
                boolean z13 = !(str13 != null || StringsKt.isBlank(str13));
                ClientHealthScope.INSTANCE.getClass();
                ClientHealthScope clientHealthScopeFrom = ClientHealthScope.Companion.from(contentHints, z13);
                boolean z14 = z13;
                TokenProvider tokenProvider = playerClientDirector.tokenProvider;
                i = i6;
                innerTube = innerTube3;
                emptyList = emptyList2;
                obj = "resultCount";
                ClientSelectionRequest clientSelectionRequest = new ClientSelectionRequest(contentHints, z14, tokenProvider.getCapabilities().providers, !StringsKt.isBlank(playerConfig.playerUrl), tokenProvider.getCapabilities().usesWebView, z2, PlaybackTransportPreference.AUTO, set);
                ClientFallbackStrategy clientFallbackStrategy = playerClientDirector.fallbackStrategy;
                ClientSelectionResult clientSelectionResultSelectClients$com_github_MetrolistGroup_innertubex = clientFallbackStrategy instanceof ContentAwareFallbackStrategy ? ((ContentAwareFallbackStrategy) clientFallbackStrategy).selectClients$com_github_MetrolistGroup_innertubex(clientSelectionRequest, false, false) : ((ContentAwareFallbackStrategy) clientFallbackStrategy).selectClients$com_github_MetrolistGroup_innertubex(clientSelectionRequest, z3, str2 != null);
                List<RejectedClient> list = clientSelectionResultSelectClients$com_github_MetrolistGroup_innertubex.rejected;
                ArrayList arrayList9 = new ArrayList();
                for (RejectedClient rejectedClient : list) {
                    PlaybackClientManifest playbackClientManifest = rejectedClient.manifest;
                    boolean z15 = z14;
                    YouTubeClient youTubeClient = playbackClientManifest.client;
                    arrayList9.add(new StreamAttemptDiagnostic(youTubeClient.clientName, playbackClientManifest.id, youTubeClient.userAgent, "selection:".concat(CollectionsKt.joinToString$default(rejectedClient.reasons, "+", null, null, null, 62))));
                    z14 = z15;
                    list = list;
                }
                boolean z16 = z14;
                List list2 = list;
                List list3 = clientSelectionResultSelectClients$com_github_MetrolistGroup_innertubex.candidates;
                ArrayList arrayList10 = new ArrayList();
                for (Object obj6 : list3) {
                    SelectedClient selectedClient = (SelectedClient) obj6;
                    if (!set.contains(selectedClient.client.clientName)) {
                        Set setProfileIds2 = profileIds(selectedClient, false);
                        if ((setProfileIds2 instanceof Collection) && setProfileIds2.isEmpty()) {
                            z10 = true;
                            z11 = false;
                            setProfileIds = profileIds(selectedClient, z10);
                            if (setProfileIds instanceof Collection) {
                                it2 = setProfileIds.iterator();
                                while (it2.hasNext()) {
                                }
                                z12 = false;
                                if (!z11) {
                                }
                                if (playerClientDirector.tokenPlan(selectedClient, false).getCanMint()) {
                                }
                                tokenPlan = playerClientDirector.tokenPlan(selectedClient, false);
                                if (!tokenPlan.playerRequired) {
                                }
                            }
                        } else {
                            Iterator it3 = setProfileIds2.iterator();
                            while (it3.hasNext()) {
                                if (set.contains((String) it3.next())) {
                                    z10 = true;
                                    z11 = true;
                                    break;
                                }
                            }
                            z10 = true;
                            z11 = false;
                            setProfileIds = profileIds(selectedClient, z10);
                            if ((setProfileIds instanceof Collection) || !setProfileIds.isEmpty()) {
                                it2 = setProfileIds.iterator();
                                while (it2.hasNext()) {
                                    if (set.contains((String) it2.next())) {
                                        z12 = z10;
                                        break;
                                    }
                                }
                                z12 = false;
                                if (!z11 || !z12) {
                                    if (playerClientDirector.tokenPlan(selectedClient, false).getCanMint() || !z11) {
                                        tokenPlan = playerClientDirector.tokenPlan(selectedClient, false);
                                        if ((!tokenPlan.playerRequired && !tokenPlan.gvsRequired) || !z12) {
                                            arrayList10.add(obj6);
                                        }
                                    }
                                }
                            } else {
                                z12 = false;
                                if (!z11) {
                                }
                                if (playerClientDirector.tokenPlan(selectedClient, false).getCanMint()) {
                                }
                                tokenPlan = playerClientDirector.tokenPlan(selectedClient, false);
                                if (!tokenPlan.playerRequired) {
                                }
                            }
                        }
                    }
                }
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, "PlayerClientDirector", "player client selection", MapsKt__MapsKt.mapOf(new Pair("candidateCount", String.valueOf(arrayList10.size())), new Pair("rejectedCount", String.valueOf(list2.size())), new Pair("wantVideo", String.valueOf(false))), 4);
                z4 = true;
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, "PlayerClientDirector", "player response batch started", MapsKt__MapsKt.mapOf(new Pair("candidateCount", String.valueOf(arrayList10.size())), new Pair("excludedCount", String.valueOf(set.size())), new Pair("directAudioOnly", String.valueOf(z2)), new Pair("wantVideo", String.valueOf(false))), 4);
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                navDeepLinkRequest2 = navDeepLinkRequest != null ? new NavDeepLinkRequest(contentHints.playbackClientOverrideId != null ? 1 : i) : navDeepLinkRequest;
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                Iterator it4 = arrayList10.iterator();
                str3 = str;
                it = it4;
                arrayList = arrayList9;
                linkedHashSet = linkedHashSet2;
                ref$ObjectRef = ref$ObjectRef2;
                str4 = "player response batch completed";
                z5 = z;
                z6 = z2;
                arrayList2 = arrayList12;
                arrayList3 = arrayList13;
                str5 = "PlayerClientDirector";
                set2 = set;
                clientHealthScope = clientHealthScopeFrom;
                z7 = z16;
                arrayList4 = arrayList11;
                contentHints2 = contentHints;
                j = epochMilliseconds;
                i2 = 0;
                playerConfig2 = playerConfig;
                pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline02;
                obj2 = "elapsedMs";
                str6 = str2;
                z8 = false;
                z9 = z3;
                playerClientDirector$fetchPlayerResponses$12 = playerClientDirector$fetchPlayerResponses$14;
                deferred2 = deferred;
                while (true) {
                    AtomicInteger atomicInteger = (AtomicInteger) navDeepLinkRequest2.mimeType;
                    if (it.hasNext()) {
                    }
                    str6 = str8;
                    navDeepLinkRequest2 = navDeepLinkRequest3;
                    arrayList = arrayList6;
                    i2 = i3;
                }
                arrayList5 = arrayList4;
                ArrayList arrayList14 = arrayList;
                String str14 = str4;
                Object obj7 = obj2;
                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline03 = pathKt$$ExternalSyntheticBUOutline0;
                ArrayList arrayList15 = arrayList3;
                ArrayList arrayList16 = arrayList2;
                String str15 = str5;
                Object obj8 = obj;
                long epochMilliseconds2 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j;
                if (arrayList5.isEmpty()) {
                }
            }
            str2 = str12;
            Ref$ObjectRef ref$ObjectRef22 = new Ref$ObjectRef();
            InnerTube.SessionSnapshot sessionSnapshotCopy$default2 = InnerTube.SessionSnapshot.copy$default(sessionSnapshot, null, str2, null, null, null, null, false, false, 0L, 509);
            ref$ObjectRef22.element = sessionSnapshotCopy$default2;
            String str132 = sessionSnapshotCopy$default2.sapisid;
            boolean z132 = !(str132 != null || StringsKt.isBlank(str132));
            ClientHealthScope.INSTANCE.getClass();
            ClientHealthScope clientHealthScopeFrom2 = ClientHealthScope.Companion.from(contentHints, z132);
            boolean z142 = z132;
            TokenProvider tokenProvider2 = playerClientDirector.tokenProvider;
            i = i6;
            innerTube = innerTube3;
            emptyList = emptyList2;
            obj = "resultCount";
            ClientSelectionRequest clientSelectionRequest2 = new ClientSelectionRequest(contentHints, z142, tokenProvider2.getCapabilities().providers, !StringsKt.isBlank(playerConfig.playerUrl), tokenProvider2.getCapabilities().usesWebView, z2, PlaybackTransportPreference.AUTO, set);
            ClientFallbackStrategy clientFallbackStrategy2 = playerClientDirector.fallbackStrategy;
            if (clientFallbackStrategy2 instanceof ContentAwareFallbackStrategy) {
            }
            List<RejectedClient> list4 = clientSelectionResultSelectClients$com_github_MetrolistGroup_innertubex.rejected;
            ArrayList arrayList92 = new ArrayList();
            while (r8.hasNext()) {
            }
            boolean z162 = z142;
            List list22 = list4;
            List list32 = clientSelectionResultSelectClients$com_github_MetrolistGroup_innertubex.candidates;
            ArrayList arrayList102 = new ArrayList();
            while (r1.hasNext()) {
            }
            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, "PlayerClientDirector", "player client selection", MapsKt__MapsKt.mapOf(new Pair("candidateCount", String.valueOf(arrayList102.size())), new Pair("rejectedCount", String.valueOf(list22.size())), new Pair("wantVideo", String.valueOf(false))), 4);
            z4 = true;
            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, "PlayerClientDirector", "player response batch started", MapsKt__MapsKt.mapOf(new Pair("candidateCount", String.valueOf(arrayList102.size())), new Pair("excludedCount", String.valueOf(set.size())), new Pair("directAudioOnly", String.valueOf(z2)), new Pair("wantVideo", String.valueOf(false))), 4);
            ArrayList arrayList112 = new ArrayList();
            ArrayList arrayList122 = new ArrayList();
            ArrayList arrayList132 = new ArrayList();
            if (navDeepLinkRequest != null) {
            }
            LinkedHashSet linkedHashSet22 = new LinkedHashSet();
            Iterator it42 = arrayList102.iterator();
            str3 = str;
            it = it42;
            arrayList = arrayList92;
            linkedHashSet = linkedHashSet22;
            ref$ObjectRef = ref$ObjectRef22;
            str4 = "player response batch completed";
            z5 = z;
            z6 = z2;
            arrayList2 = arrayList122;
            arrayList3 = arrayList132;
            str5 = "PlayerClientDirector";
            set2 = set;
            clientHealthScope = clientHealthScopeFrom2;
            z7 = z162;
            arrayList4 = arrayList112;
            contentHints2 = contentHints;
            j = epochMilliseconds;
            i2 = 0;
            playerConfig2 = playerConfig;
            pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline02;
            obj2 = "elapsedMs";
            str6 = str2;
            z8 = false;
            z9 = z3;
            playerClientDirector$fetchPlayerResponses$12 = playerClientDirector$fetchPlayerResponses$14;
            deferred2 = deferred;
            while (true) {
                AtomicInteger atomicInteger2 = (AtomicInteger) navDeepLinkRequest2.mimeType;
                if (it.hasNext()) {
                }
                str6 = str8;
                navDeepLinkRequest2 = navDeepLinkRequest3;
                arrayList = arrayList6;
                i2 = i3;
            }
            arrayList5 = arrayList4;
            ArrayList arrayList142 = arrayList;
            String str142 = str4;
            Object obj72 = obj2;
            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline032 = pathKt$$ExternalSyntheticBUOutline0;
            ArrayList arrayList152 = arrayList3;
            ArrayList arrayList162 = arrayList2;
            String str152 = str5;
            Object obj82 = obj;
            long epochMilliseconds22 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j;
            if (arrayList5.isEmpty()) {
            }
        } else {
            if (i5 == 1) {
                Set set3 = playerClientDirector$fetchPlayerResponses$14.L$3;
                ResultKt.throwOnFailure(obj5);
                return obj5;
            }
            if (i5 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i7 = playerClientDirector$fetchPlayerResponses$14.I$5;
            int i8 = playerClientDirector$fetchPlayerResponses$14.I$3;
            ?? r1 = playerClientDirector$fetchPlayerResponses$14.I$2;
            int i9 = playerClientDirector$fetchPlayerResponses$14.I$1;
            ?? r8 = playerClientDirector$fetchPlayerResponses$14.I$0;
            long j2 = playerClientDirector$fetchPlayerResponses$14.J$0;
            boolean z17 = playerClientDirector$fetchPlayerResponses$14.Z$3;
            boolean z18 = playerClientDirector$fetchPlayerResponses$14.Z$1;
            boolean z19 = playerClientDirector$fetchPlayerResponses$14.Z$0;
            YouTubeClient youTubeClient2 = playerClientDirector$fetchPlayerResponses$14.L$24;
            SelectedClient selectedClient2 = playerClientDirector$fetchPlayerResponses$14.L$23;
            Iterator it5 = playerClientDirector$fetchPlayerResponses$14.L$21;
            Set set4 = playerClientDirector$fetchPlayerResponses$14.L$20;
            NavDeepLinkRequest navDeepLinkRequest5 = playerClientDirector$fetchPlayerResponses$14.L$19;
            ?? r12 = playerClientDirector$fetchPlayerResponses$14.L$18;
            ?? r13 = playerClientDirector$fetchPlayerResponses$14.L$17;
            ?? r14 = playerClientDirector$fetchPlayerResponses$14.L$16;
            ?? r15 = playerClientDirector$fetchPlayerResponses$14.L$14;
            ClientHealthScope clientHealthScope2 = playerClientDirector$fetchPlayerResponses$14.L$11;
            Ref$ObjectRef ref$ObjectRef3 = playerClientDirector$fetchPlayerResponses$14.L$10;
            String str16 = playerClientDirector$fetchPlayerResponses$14.L$9;
            Deferred deferred4 = playerClientDirector$fetchPlayerResponses$14.L$5;
            Set set5 = playerClientDirector$fetchPlayerResponses$14.L$3;
            ContentHints contentHints3 = playerClientDirector$fetchPlayerResponses$14.L$2;
            PlayerConfig playerConfig3 = playerClientDirector$fetchPlayerResponses$14.L$1;
            String str17 = playerClientDirector$fetchPlayerResponses$14.L$0;
            ResultKt.throwOnFailure(obj5);
            z6 = z18;
            ArrayList arrayList17 = r15;
            int i10 = i8;
            ArrayList arrayList18 = r13;
            boolean z20 = r8;
            Ref$ObjectRef ref$ObjectRef4 = ref$ObjectRef3;
            emptyList = emptyList2;
            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline04 = pathKt$$ExternalSyntheticBUOutline02;
            playerClientDirector$fetchPlayerResponses$12 = playerClientDirector$fetchPlayerResponses$14;
            deferred2 = deferred4;
            long j3 = j2;
            YouTubeClient youTubeClient3 = youTubeClient2;
            String str18 = str17;
            int i11 = i7;
            int i12 = i6;
            obj = "resultCount";
            innerTube = innerTube3;
            str4 = "player response batch completed";
            z4 = true;
            NavDeepLinkRequest navDeepLinkRequest6 = navDeepLinkRequest5;
            ArrayList arrayList19 = r12;
            arrayList4 = r14;
            ClientHealthScope clientHealthScope3 = clientHealthScope2;
            String str19 = str16;
            boolean z21 = false;
            boolean z22 = r1;
            boolean z23 = z17;
            z5 = z19;
            SelectedClient selectedClient3 = selectedClient2;
            String str20 = "PlayerClientDirector";
            int i13 = i9;
            Object obj9 = obj5;
            ContentHints contentHints4 = contentHints3;
            Iterator it6 = it5;
            LinkedHashSet linkedHashSet3 = set4;
            obj2 = "elapsedMs";
            Set set6 = set5;
            ClientAttemptResult clientAttemptResult = (ClientAttemptResult) obj9;
            LinkedHashSet linkedHashSet4 = linkedHashSet3;
            boolean z24 = clientAttemptResult.tokenFetchUnavailable;
            PlayerResponse playerResponse = clientAttemptResult.observedResponse;
            boolean z25 = clientAttemptResult.tokenUnavailable;
            PlayabilityFailure playabilityFailure = clientAttemptResult.failure;
            int i14 = i13;
            Throwable th2 = clientAttemptResult.requestFailure;
            Ref$ObjectRef ref$ObjectRef5 = ref$ObjectRef4;
            if (z24) {
                deferred3 = deferred2;
                linkedHashSet4.add(Boolean.valueOf(i10 != 0 ? z4 : z21));
            } else {
                deferred3 = deferred2;
            }
            AtomicInteger atomicInteger3 = (AtomicInteger) navDeepLinkRequest6.mimeType;
            LinkedHashSet linkedHashSet5 = (LinkedHashSet) navDeepLinkRequest6.action;
            int i15 = (i11 - atomicInteger3.get()) + i14;
            ClientAttempt clientAttempt = clientAttemptResult.attempt;
            PlaybackClientManifest playbackClientManifest2 = selectedClient3.manifest;
            if (playbackClientManifest2 != null) {
                String str21 = playbackClientManifest2.id;
                YouTubeClient.INSTANCE.getClass();
                String str22 = (Intrinsics.areEqual(youTubeClient3, YouTubeClient.VISIONOS_0_1) && (str19 == null || StringsKt.isBlank(str19))) ? null : str21;
                if (str22 != null) {
                    if (th2 != null) {
                        navDeepLinkRequest4 = navDeepLinkRequest6;
                        playerClientDirector$fetchPlayerResponses$13 = playerClientDirector$fetchPlayerResponses$12;
                        if (linkedHashSet5.add(new Pair(str22, "request"))) {
                            ClientFailureKind.Companion companion = ClientFailureKind.INSTANCE;
                        }
                    } else {
                        navDeepLinkRequest4 = navDeepLinkRequest6;
                        playerClientDirector$fetchPlayerResponses$13 = playerClientDirector$fetchPlayerResponses$12;
                        if (clientAttempt == null && !z25 && linkedHashSet5.add(new Pair(str22, "playability"))) {
                            ClientFailureKind.Companion companion2 = ClientFailureKind.INSTANCE;
                        }
                    }
                }
                String str23 = youTubeClient3.clientName;
                boolean z26 = youTubeClient3.useSabr;
                String strProfileId = clientAttempt == null ? profileId(selectedClient3, clientAttempt.usedPoToken) : null;
                String str24 = youTubeClient3.userAgent;
                Set set7 = TRANSPORT_PROBE_CLIENT_NAMES;
                if (clientAttempt == null && set7.contains(str23)) {
                    strConcat = responseTransportOutcome(clientAttempt.response);
                } else if (clientAttempt != null) {
                    strConcat = "playable_response";
                } else if (playerResponse != null && set7.contains(str23)) {
                    strConcat = responseTransportOutcome(playerResponse);
                } else if (z25) {
                    strConcat = "po_token_unavailable";
                } else {
                    if ((playabilityFailure != null ? playabilityFailure.status : null) == null) {
                        th = th2;
                        if (th == null) {
                            strConcat = "no_playable_response";
                        } else {
                            String simpleName = Reflection.getOrCreateKotlinClass(th.getClass()).getSimpleName();
                            if (simpleName == null) {
                                simpleName = "unknown";
                            }
                            strConcat = "request:".concat(simpleName);
                        }
                    } else {
                        th = th2;
                        strConcat = Fragment$5$$ExternalSyntheticOutline0.m("playability:", playabilityFailure.status);
                    }
                    arrayList17.add(new StreamAttemptDiagnostic(str23, strProfileId, str24, strConcat));
                    if (clientAttempt != null) {
                        PlayerResponse playerResponse2 = clientAttempt.response;
                        boolean z27 = clientAttempt.usedPoToken;
                        String str25 = youTubeClient3.clientName;
                        String strProfileId2 = profileId(selectedClient3, z27);
                        String str26 = youTubeClient3.userAgent;
                        PlayerResponse playerResponse3 = clientAttempt.response;
                        boolean z28 = clientAttempt.usedPoToken;
                        String str27 = clientAttempt.streamingDataPoToken;
                        Integer intOrNull = StringsKt__StringsJVMKt.toIntOrNull(youTubeClient3.clientId);
                        ClientResult clientResult = new ClientResult(str25, strProfileId2, str26, playerResponse3, z28, str27, intOrNull != null ? intOrNull.intValue() : z21, youTubeClient3.clientVersion, youTubeClient3.useSabr, 512);
                        if (!set6.contains(strProfileId2)) {
                            arrayList4.add(clientResult);
                            if (z5) {
                                Map mapSingletonMap = Collections.singletonMap(obj2, String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j3));
                                mapSingletonMap.getClass();
                                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline04, str20, "player response selected", mapSingletonMap, 4);
                                return new PlayerResponseBatch(CollectionsKt__IterablesKt.listOf(clientResult), arrayList18, arrayList19, arrayList17);
                            }
                            obj3 = obj2;
                            if (!z26 || !hasUsableSabrAudio(playerResponse2)) {
                                if (!z26 && (streamingData = playerResponse2.streamingData) != null) {
                                    List list5 = streamingData.formats;
                                    if (list5 == null) {
                                        list5 = emptyList;
                                    }
                                    ArrayList arrayListPlus = CollectionsKt.plus((Iterable) streamingData.adaptiveFormats, (Collection) list5);
                                    if (!arrayListPlus.isEmpty()) {
                                        int size = arrayListPlus.size();
                                        ?? r122 = z21;
                                        ?? r16 = arrayListPlus;
                                        while (r122 < size) {
                                            Object obj10 = r16.get(r122);
                                            int i16 = r122 + 1;
                                            Object obj11 = r16;
                                            PlayerResponse.StreamingData.Format format = (PlayerResponse.StreamingData.Format) obj10;
                                            int i17 = size;
                                            String str28 = format.url;
                                            if (format.isAudio() && str28 != null && !StringsKt.isBlank(str28) && !N_PARAMETER_REGEX.containsMatchIn(str28)) {
                                                break;
                                            }
                                            r16 = obj11;
                                            str4 = str4;
                                            size = i17;
                                            r122 = i16;
                                        }
                                    }
                                }
                                String str29 = str4;
                                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline04, str20, "client response requires processing", MapsKt__MapsKt.mapOf(new Pair("client", str23), new Pair("cipherOnly", String.valueOf(z5))), 4);
                                arrayList7 = arrayList17;
                                arrayList8 = arrayList19;
                                str11 = str29;
                                obj4 = obj;
                            }
                            pathKt$$ExternalSyntheticBUOutline04.log(new InnerTubeLogEvent(InnerTubeLogLevel.INFO, str20, "playback-ready client response", MapsKt__MapsKt.mapOf(new Pair("client", str23), new Pair("profile", clientResult.profileId), new Pair("transport", z26 ? "SABR" : "Direct"), new Pair("tokenPresent", String.valueOf(z27)))));
                            List list6 = z5 ? CollectionsKt.toList(arrayList4) : CollectionsKt__IterablesKt.listOf(clientResult);
                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline04, str20, str4, MapsKt__MapsKt.mapOf(new Pair(obj, String.valueOf(list6.size())), new Pair(obj3, String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j3))), 4);
                            return new PlayerResponseBatch(list6, arrayList18, arrayList19, arrayList17);
                        }
                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline04, str20, "client response skipped", MapsKt__MapsKt.mapOf(new Pair("client", str23), new Pair("profile", strProfileId2)), 4);
                        str11 = str4;
                        obj3 = obj2;
                        obj4 = obj;
                        arrayList7 = arrayList17;
                        arrayList8 = arrayList19;
                    } else {
                        str11 = str4;
                        obj3 = obj2;
                        obj4 = obj;
                        if (playabilityFailure != null) {
                            arrayList18.add(playabilityFailure);
                        }
                        Throwable th3 = th;
                        if (th != null) {
                            arrayList19.add(th3);
                        }
                        arrayList7 = arrayList17;
                        MapBuilder mapBuilder = new MapBuilder();
                        mapBuilder.put("client", str23);
                        PlaybackClientManifest playbackClientManifest3 = selectedClient3.manifest;
                        String str30 = playbackClientManifest3 != null ? playbackClientManifest3.id : null;
                        arrayList8 = arrayList19;
                        mapBuilder.put("profilePresent", String.valueOf(!((str30 == null || StringsKt.isBlank(str30)) ? z4 : z21)));
                        mapBuilder.put("tokenUnavailable", String.valueOf(z25));
                        mapBuilder.put("requestFailure", String.valueOf(th3 != null ? z4 : z21));
                        mapBuilder.put("failurePresent", String.valueOf(playabilityFailure != null ? z4 : z21));
                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline04, str20, "client response unavailable", mapBuilder.build(), 4);
                        YouTubeClient.INSTANCE.getClass();
                        if (youTubeClient3.equals(YouTubeClient.ANDROID_VR_1_43_32)) {
                            if (Intrinsics.areEqual(playabilityFailure != null ? playabilityFailure.status : null, "UNPLAYABLE")) {
                                Map mapSingletonMap2 = Collections.singletonMap("client", str23);
                                mapSingletonMap2.getClass();
                                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline04, str20, "tokenized fallback required", mapSingletonMap2, 4);
                                playerClientDirector = this;
                                linkedHashSet = linkedHashSet4;
                                str3 = str18;
                                i2 = i15;
                                playerClientDirector$fetchPlayerResponses$12 = playerClientDirector$fetchPlayerResponses$13;
                                arrayList2 = arrayList18;
                                obj = obj4;
                                pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline04;
                                str5 = str20;
                                set2 = set6;
                                arrayList = arrayList7;
                                navDeepLinkRequest2 = navDeepLinkRequest4;
                                z7 = z20;
                                str6 = str19;
                                z9 = z23;
                                it = it6;
                                playerConfig2 = playerConfig3;
                                i = i12;
                                z8 = z4;
                                contentHints2 = contentHints4;
                                deferred2 = deferred3;
                                str4 = str11;
                                arrayList3 = arrayList8;
                                ref$ObjectRef = ref$ObjectRef5;
                            }
                            obj2 = obj3;
                            clientHealthScope = clientHealthScope3;
                            j = j3;
                            while (true) {
                                AtomicInteger atomicInteger22 = (AtomicInteger) navDeepLinkRequest2.mimeType;
                                if (it.hasNext()) {
                                    break;
                                }
                                SelectedClient selectedClient4 = (SelectedClient) it.next();
                                navDeepLinkRequest3 = navDeepLinkRequest2;
                                int i18 = i;
                                if (i2 >= i18 || atomicInteger22.get() <= 0) {
                                    break;
                                }
                                i = i18;
                                InnerTube.SessionSnapshot sessionSnapshot2 = innerTube.sessionSnapshot();
                                arrayList6 = arrayList;
                                str8 = str6;
                                InnerTube.SessionSnapshot sessionSnapshot3 = sessionSnapshot2.generation != ((InnerTube.SessionSnapshot) ref$ObjectRef.element).generation ? sessionSnapshot2 : null;
                                if (sessionSnapshot3 != null && (str10 = sessionSnapshot3.visitorData) != null) {
                                    if (StringsKt.isBlank(str10)) {
                                        str10 = null;
                                    }
                                    if (str10 != null) {
                                        innerTube2 = innerTube;
                                        InnerTube.SessionSnapshot sessionSnapshotSessionSnapshotWithVisitorData = innerTube2.sessionSnapshotWithVisitorData((InnerTube.SessionSnapshot) ref$ObjectRef.element, str10);
                                        if (sessionSnapshotSessionSnapshotWithVisitorData != null) {
                                            ref$ObjectRef.element = sessionSnapshotSessionSnapshotWithVisitorData;
                                        }
                                    }
                                    str9 = playerConfig2.clientVersion;
                                    if (str9 != null) {
                                        if (StringsKt.isBlank(str9)) {
                                            str9 = null;
                                        }
                                        if (str9 != null) {
                                            innerTube = innerTube2;
                                            if (!DYNAMIC_WEB_VERSION_CLIENT_NAMES.contains(selectedClient4.client.clientName) || Intrinsics.areEqual(selectedClient4.client.clientVersion, str9)) {
                                                i3 = i2;
                                            } else {
                                                i3 = i2;
                                                selectedClient3 = new SelectedClient(YouTubeClient.copy$default(selectedClient4.client, str9, null, null, null, 33554429), selectedClient4.manifest, selectedClient4.score, selectedClient4.reasons);
                                                YouTubeClient youTubeClient4 = selectedClient3.client;
                                                PlaybackClientManifest playbackClientManifest4 = selectedClient3.manifest;
                                                if (!playerClientDirector.usesAutomaticCatalog) {
                                                    break;
                                                }
                                                if (!Intrinsics.areEqual(playbackClientManifest4 != null ? playbackClientManifest4.id : null, "VISIONOS_0_1") || ((str8 != null && !StringsKt.isBlank(str8)) || contentHints2.playbackClientOverrideId != null)) {
                                                    break;
                                                }
                                                str6 = str8;
                                                navDeepLinkRequest2 = navDeepLinkRequest3;
                                                arrayList = arrayList6;
                                                i2 = i3;
                                            }
                                        }
                                        selectedClient3 = selectedClient4;
                                        YouTubeClient youTubeClient42 = selectedClient3.client;
                                        PlaybackClientManifest playbackClientManifest42 = selectedClient3.manifest;
                                        if (!playerClientDirector.usesAutomaticCatalog) {
                                        }
                                    }
                                    i3 = i2;
                                    innerTube = innerTube2;
                                    selectedClient3 = selectedClient4;
                                    YouTubeClient youTubeClient422 = selectedClient3.client;
                                    PlaybackClientManifest playbackClientManifest422 = selectedClient3.manifest;
                                    if (!playerClientDirector.usesAutomaticCatalog) {
                                    }
                                }
                                innerTube2 = innerTube;
                                str9 = playerConfig2.clientVersion;
                                if (str9 != null) {
                                }
                                i3 = i2;
                                innerTube = innerTube2;
                                selectedClient3 = selectedClient4;
                                YouTubeClient youTubeClient4222 = selectedClient3.client;
                                PlaybackClientManifest playbackClientManifest4222 = selectedClient3.manifest;
                                if (!playerClientDirector.usesAutomaticCatalog) {
                                }
                            }
                            arrayList5 = arrayList4;
                            ArrayList arrayList1422 = arrayList;
                            String str1422 = str4;
                            Object obj722 = obj2;
                            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0322 = pathKt$$ExternalSyntheticBUOutline0;
                            ArrayList arrayList1522 = arrayList3;
                            ArrayList arrayList1622 = arrayList2;
                            String str1522 = str5;
                            Object obj822 = obj;
                            long epochMilliseconds222 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j;
                            if (arrayList5.isEmpty()) {
                                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0322, str1522, str1422, MapsKt__MapsKt.mapOf(new Pair(obj822, String.valueOf(arrayList5.size())), new Pair(obj722, String.valueOf(epochMilliseconds222))), 4);
                                return new PlayerResponseBatch(arrayList5, arrayList1622, arrayList1522, arrayList1422);
                            }
                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0322, str1522, str1422, MapsKt__MapsKt.mapOf(new Pair(obj822, "0"), new Pair(obj722, String.valueOf(epochMilliseconds222))), 4);
                            return new PlayerResponseBatch(emptyList, arrayList1622, arrayList1522, arrayList1422);
                        }
                    }
                    playerClientDirector = this;
                    linkedHashSet = linkedHashSet4;
                    str3 = str18;
                    i2 = i15;
                    playerClientDirector$fetchPlayerResponses$12 = playerClientDirector$fetchPlayerResponses$13;
                    arrayList2 = arrayList18;
                    obj = obj4;
                    str5 = str20;
                    arrayList = arrayList7;
                    navDeepLinkRequest2 = navDeepLinkRequest4;
                    z8 = z22;
                    z7 = z20;
                    it = it6;
                    playerConfig2 = playerConfig3;
                    i = i12;
                    contentHints2 = contentHints4;
                    deferred2 = deferred3;
                    str4 = str11;
                    pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline04;
                    set2 = set6;
                    str6 = str19;
                    z9 = z23;
                    ref$ObjectRef = ref$ObjectRef5;
                    arrayList3 = arrayList8;
                    obj2 = obj3;
                    clientHealthScope = clientHealthScope3;
                    j = j3;
                    while (true) {
                        AtomicInteger atomicInteger222 = (AtomicInteger) navDeepLinkRequest2.mimeType;
                        if (it.hasNext()) {
                        }
                        str6 = str8;
                        navDeepLinkRequest2 = navDeepLinkRequest3;
                        arrayList = arrayList6;
                        i2 = i3;
                    }
                    arrayList5 = arrayList4;
                    ArrayList arrayList14222 = arrayList;
                    String str14222 = str4;
                    Object obj7222 = obj2;
                    PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline03222 = pathKt$$ExternalSyntheticBUOutline0;
                    ArrayList arrayList15222 = arrayList3;
                    ArrayList arrayList16222 = arrayList2;
                    String str15222 = str5;
                    Object obj8222 = obj;
                    long epochMilliseconds2222 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j;
                    if (arrayList5.isEmpty()) {
                    }
                }
                th = th2;
                arrayList17.add(new StreamAttemptDiagnostic(str23, strProfileId, str24, strConcat));
                if (clientAttempt != null) {
                }
                playerClientDirector = this;
                linkedHashSet = linkedHashSet4;
                str3 = str18;
                i2 = i15;
                playerClientDirector$fetchPlayerResponses$12 = playerClientDirector$fetchPlayerResponses$13;
                arrayList2 = arrayList18;
                obj = obj4;
                str5 = str20;
                arrayList = arrayList7;
                navDeepLinkRequest2 = navDeepLinkRequest4;
                z8 = z22;
                z7 = z20;
                it = it6;
                playerConfig2 = playerConfig3;
                i = i12;
                contentHints2 = contentHints4;
                deferred2 = deferred3;
                str4 = str11;
                pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline04;
                set2 = set6;
                str6 = str19;
                z9 = z23;
                ref$ObjectRef = ref$ObjectRef5;
                arrayList3 = arrayList8;
                obj2 = obj3;
                clientHealthScope = clientHealthScope3;
                j = j3;
                while (true) {
                    AtomicInteger atomicInteger2222 = (AtomicInteger) navDeepLinkRequest2.mimeType;
                    if (it.hasNext()) {
                    }
                    str6 = str8;
                    navDeepLinkRequest2 = navDeepLinkRequest3;
                    arrayList = arrayList6;
                    i2 = i3;
                }
                arrayList5 = arrayList4;
                ArrayList arrayList142222 = arrayList;
                String str142222 = str4;
                Object obj72222 = obj2;
                PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline032222 = pathKt$$ExternalSyntheticBUOutline0;
                ArrayList arrayList152222 = arrayList3;
                ArrayList arrayList162222 = arrayList2;
                String str152222 = str5;
                Object obj82222 = obj;
                long epochMilliseconds22222 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j;
                if (arrayList5.isEmpty()) {
                }
            }
            navDeepLinkRequest4 = navDeepLinkRequest6;
            playerClientDirector$fetchPlayerResponses$13 = playerClientDirector$fetchPlayerResponses$12;
            String str232 = youTubeClient3.clientName;
            boolean z262 = youTubeClient3.useSabr;
            if (clientAttempt == null) {
            }
            String str242 = youTubeClient3.userAgent;
            Set set72 = TRANSPORT_PROBE_CLIENT_NAMES;
            if (clientAttempt == null) {
            }
            if (clientAttempt != null) {
            }
            th = th2;
            arrayList17.add(new StreamAttemptDiagnostic(str232, strProfileId, str242, strConcat));
            if (clientAttempt != null) {
            }
            playerClientDirector = this;
            linkedHashSet = linkedHashSet4;
            str3 = str18;
            i2 = i15;
            playerClientDirector$fetchPlayerResponses$12 = playerClientDirector$fetchPlayerResponses$13;
            arrayList2 = arrayList18;
            obj = obj4;
            str5 = str20;
            arrayList = arrayList7;
            navDeepLinkRequest2 = navDeepLinkRequest4;
            z8 = z22;
            z7 = z20;
            it = it6;
            playerConfig2 = playerConfig3;
            i = i12;
            contentHints2 = contentHints4;
            deferred2 = deferred3;
            str4 = str11;
            pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline04;
            set2 = set6;
            str6 = str19;
            z9 = z23;
            ref$ObjectRef = ref$ObjectRef5;
            arrayList3 = arrayList8;
            obj2 = obj3;
            clientHealthScope = clientHealthScope3;
            j = j3;
            while (true) {
                AtomicInteger atomicInteger22222 = (AtomicInteger) navDeepLinkRequest2.mimeType;
                if (it.hasNext()) {
                }
                str6 = str8;
                navDeepLinkRequest2 = navDeepLinkRequest3;
                arrayList = arrayList6;
                i2 = i3;
            }
            arrayList5 = arrayList4;
            ArrayList arrayList1422222 = arrayList;
            String str1422222 = str4;
            Object obj722222 = obj2;
            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0322222 = pathKt$$ExternalSyntheticBUOutline0;
            ArrayList arrayList1522222 = arrayList3;
            ArrayList arrayList1622222 = arrayList2;
            String str1522222 = str5;
            Object obj822222 = obj;
            long epochMilliseconds222222 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j;
            if (arrayList5.isEmpty()) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
    
        r0 = kotlin.time.Duration.Companion;
        r14 = kotlin.time.InstantKt.toDuration(com.metrolist.music.utils.potoken.PoTokenGenerator.POTOKEN_TIMEOUT_MS, kotlin.time.DurationUnit.MILLISECONDS);
        r0 = new coil3.intercept.EngineInterceptor.AnonymousClass2(r1, r2, r18, r19, r20, r21, r22, null, 2);
        r11.L$0 = r2;
        r11.L$6 = r10;
        r11.L$8 = r2;
        r11.label = 1;
        r0 = kotlinx.coroutines.AwaitKt.withTimeout(kotlinx.coroutines.AwaitKt.m1898toDelayMillisLRDsOJo(r14), r0, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cb, code lost:
    
        r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cd, code lost:
    
        if (r0 != r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cf, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
    
        r1 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object requestPlayer(YouTubeClient youTubeClient, String str, Integer num, String str2, InnerTube.SessionSnapshot sessionSnapshot, String str3, NavDeepLinkRequest navDeepLinkRequest, ContinuationImpl continuationImpl) throws SnapshotApplyConflictException, IOException {
        AnonymousClass1 anonymousClass1;
        YouTubeClient youTubeClient2;
        PlayerRequestKey playerRequestKey;
        TimeoutCancellationException e;
        PlayerClientDirector playerClientDirector = this;
        NavDeepLinkRequest navDeepLinkRequest2 = navDeepLinkRequest;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = playerClientDirector.new AnonymousClass1(continuationImpl);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object objWithTimeout = anonymousClass12.result;
        int i2 = anonymousClass12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeout);
            PlayerRequestKey playerRequestKey2 = new PlayerRequestKey(youTubeClient, str, youTubeClient.useSignatureTimestamp ? num : null, str2, sessionSnapshot, youTubeClient.isEmbedded ? str3 : null);
            youTubeClient2 = youTubeClient;
            navDeepLinkRequest2.getClass();
            LinkedHashMap linkedHashMap = (LinkedHashMap) navDeepLinkRequest2.uri;
            if (linkedHashMap.containsKey(playerRequestKey2)) {
                Map mapSingletonMap = Collections.singletonMap("client", youTubeClient2.clientName);
                mapSingletonMap.getClass();
                EntryPoints.d$default(playerClientDirector.logger, "PlayerClientDirector", "player response reused", mapSingletonMap, 4);
                return (PlayerResponse) linkedHashMap.get(playerRequestKey2);
            }
            AtomicInteger atomicInteger = (AtomicInteger) navDeepLinkRequest2.mimeType;
            while (true) {
                int i3 = atomicInteger.get();
                if (i3 <= 0) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Player request budget exhausted");
                    return null;
                }
                if (atomicInteger.compareAndSet(i3, i3 - 1)) {
                    try {
                        break;
                    } catch (TimeoutCancellationException e2) {
                        e = e2;
                        String str4 = youTubeClient2.clientName;
                        str4.getClass();
                        throw new SnapshotApplyConflictException("Player request for " + str4 + " exceeded 8000ms", e);
                    }
                }
                playerClientDirector = this;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            playerRequestKey = anonymousClass12.L$8;
            NavDeepLinkRequest navDeepLinkRequest3 = anonymousClass12.L$6;
            YouTubeClient youTubeClient3 = anonymousClass12.L$0;
            try {
                ResultKt.throwOnFailure(objWithTimeout);
                navDeepLinkRequest2 = navDeepLinkRequest3;
                youTubeClient2 = youTubeClient3;
            } catch (TimeoutCancellationException e3) {
                e = e3;
                youTubeClient2 = youTubeClient3;
                String str42 = youTubeClient2.clientName;
                str42.getClass();
                throw new SnapshotApplyConflictException("Player request for " + str42 + " exceeded 8000ms", e);
            }
        }
        PlayerResponse playerResponse = (PlayerResponse) objWithTimeout;
        if (playerRequestKey != null) {
            navDeepLinkRequest2.getClass();
            ((LinkedHashMap) navDeepLinkRequest2.uri).put(playerRequestKey, playerResponse);
        }
        return playerResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r36v1 */
    /* JADX WARN: Type inference failed for: r36v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r36v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object requestPlayerWithoutTimeout(YouTubeClient youTubeClient, String str, Integer num, String str2, InnerTube.SessionSnapshot sessionSnapshot, String str3, ContinuationImpl continuationImpl) throws Throwable {
        C01261 c01261;
        YouTubeClient youTubeClient2;
        String str4;
        String str5;
        long j;
        YouTubeClient youTubeClient3;
        String str6;
        String str7;
        long j2;
        boolean z;
        JsonImpl jsonImpl;
        Object failure;
        JsonObject jsonObject;
        long j3;
        ?? r36;
        Object obj;
        Object failure2;
        PlayerResponse playerResponse;
        boolean zEquals;
        PlayerResponse playerResponse2;
        PlayerResponse.StreamingData streamingData;
        long j4;
        Map mapMapOf;
        int i;
        int i2;
        String str8;
        int i3;
        int i4;
        String str9;
        PlayerResponse.PlayerConfig.MediaCommonConfig mediaCommonConfig;
        PlayerResponse.PlayerConfig.MediaCommonConfig.MediaUstreamerRequestConfig mediaUstreamerRequestConfig;
        List list;
        String str10;
        Object failure3;
        List listListOf;
        long j5;
        if (continuationImpl instanceof C01261) {
            c01261 = (C01261) continuationImpl;
            int i5 = c01261.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c01261.label = i5 - Integer.MIN_VALUE;
            } else {
                c01261 = new C01261(continuationImpl);
            }
        }
        C01261 c012612 = c01261;
        Object objWithSessionBoundRequest = c012612.result;
        int i6 = c012612.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objWithSessionBoundRequest);
            long epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds();
            String str11 = sessionSnapshot.visitorData;
            c012612.L$0 = youTubeClient;
            c012612.L$1 = str;
            c012612.L$6 = null;
            c012612.J$0 = epochMilliseconds;
            c012612.label = 2;
            InnerTube innerTube = this.innerTube;
            innerTube.getClass();
            objWithSessionBoundRequest = innerTube.withSessionBoundRequest(sessionSnapshot, new InnerTube$playerWithSessionBound$3(innerTube, youTubeClient, str, num, str2, str11, sessionSnapshot, str3, null), c012612);
            if (objWithSessionBoundRequest != coroutineSingletons) {
                youTubeClient2 = youTubeClient;
                str4 = str;
                str5 = null;
                j = epochMilliseconds;
            }
            return coroutineSingletons;
        }
        if (i6 == 1) {
            j = c012612.J$0;
            str5 = c012612.L$6;
            str4 = c012612.L$1;
            youTubeClient3 = c012612.L$0;
            ResultKt.throwOnFailure(objWithSessionBoundRequest);
            str6 = (String) objWithSessionBoundRequest;
            if (str6 == null) {
                return null;
            }
            str7 = str6;
            YouTubeClient youTubeClient4 = youTubeClient3;
            j2 = j;
            if (str5 != null) {
            }
            jsonImpl = this.json;
            if (z) {
            }
            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0 = this.logger;
            EmptyList emptyList = EmptyList.INSTANCE;
            if (z) {
                j3 = j2;
                r36 = 0;
                failure2 = (PlayerResponse) jsonImpl.decodeFromString(PlayerResponse.INSTANCE.serializer(), str7);
                if (failure2 instanceof Result.Failure) {
                }
                playerResponse = (PlayerResponse) failure2;
                if (playerResponse == null) {
                }
            }
            return obj;
        }
        if (i6 != 2) {
            if (i6 != 3) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = c012612.J$0;
            str5 = c012612.L$6;
            str4 = c012612.L$1;
            youTubeClient3 = c012612.L$0;
            ResultKt.throwOnFailure(objWithSessionBoundRequest);
            str6 = (String) objWithSessionBoundRequest;
            str7 = str6;
            YouTubeClient youTubeClient42 = youTubeClient3;
            j2 = j;
            z = str5 != null;
            jsonImpl = this.json;
            if (z) {
                try {
                    failure = JsonElementKt.getJsonObject(jsonImpl.parseToJsonElement(str7));
                } catch (Throwable th) {
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                jsonObject = (JsonObject) failure;
            } else {
                jsonObject = null;
            }
            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline02 = this.logger;
            EmptyList emptyList2 = EmptyList.INSTANCE;
            if (!z || jsonObject == null) {
                j3 = j2;
                r36 = 0;
                try {
                    failure2 = (PlayerResponse) jsonImpl.decodeFromString(PlayerResponse.INSTANCE.serializer(), str7);
                } catch (Throwable th2) {
                    failure2 = new Result.Failure(th2);
                }
                if (failure2 instanceof Result.Failure) {
                    failure2 = r36;
                }
                playerResponse = (PlayerResponse) failure2;
                if (playerResponse == null) {
                    if (jsonObject == null) {
                        try {
                            failure3 = JsonElementKt.getJsonObject(jsonImpl.parseToJsonElement(str7));
                        } catch (Throwable th3) {
                            failure3 = new Result.Failure(th3);
                        }
                        if (failure3 instanceof Result.Failure) {
                            failure3 = r36;
                        }
                        jsonObject = (JsonObject) failure3;
                    }
                    Map mapMapOf2 = MapsKt__MapsKt.mapOf(new Pair("client", youTubeClient42.clientName), new Pair("httpStatus", "200"), new Pair("elapsedMs", String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j3)));
                    if (jsonObject == null) {
                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, "PlayerClientDirector", "invalid player response", mapMapOf2, 4);
                        obj = r36;
                    } else if (jsonObject.containsKey("playabilityStatus")) {
                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, "PlayerClientDirector", "player response decode failed", mapMapOf2, 4);
                        obj = r36;
                    } else {
                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, "PlayerClientDirector", "player response missing status", mapMapOf2, 4);
                        obj = r36;
                    }
                } else {
                    PlayerResponse.StreamingData streamingData2 = playerResponse.streamingData;
                    PlayerResponse.VideoDetails videoDetails = playerResponse.videoDetails;
                    if (videoDetails == null || (str10 = videoDetails.videoId) == null) {
                        zEquals = true;
                        if (zEquals) {
                            EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, "PlayerClientDirector", "player response rejected", MapsKt__MapsKt.mapOf(new Pair("client", youTubeClient42.clientName), new Pair("reason", "video_identity")), 4);
                            obj = r36;
                        } else {
                            long epochMilliseconds2 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j3;
                            int size = (streamingData2 == null || (list = streamingData2.formats) == null) ? 0 : list.size();
                            List list2 = streamingData2 != null ? streamingData2.adaptiveFormats : r36;
                            if (list2 == null) {
                                list2 = emptyList2;
                            }
                            int size2 = list2.size() + size;
                            if (TRANSPORT_PROBE_CLIENT_NAMES.contains(youTubeClient42.clientName)) {
                                List<PlayerResponse.StreamingData.Format> list3 = streamingData2 != null ? streamingData2.adaptiveFormats : r36;
                                if (list3 == null) {
                                    list3 = emptyList2;
                                }
                                EmptyList emptyList3 = streamingData2 != null ? streamingData2.formats : r36;
                                if (emptyList3 != null) {
                                    emptyList2 = emptyList3;
                                }
                                Pair pair = new Pair("adaptiveFormatCount", String.valueOf(list3.size()));
                                if (list3.isEmpty()) {
                                    i = 0;
                                } else {
                                    Iterator it = list3.iterator();
                                    i = 0;
                                    while (it.hasNext()) {
                                        if (((PlayerResponse.StreamingData.Format) it.next()).url != null && (!StringsKt.isBlank(r14)) && (i = i + 1) < 0) {
                                            CollectionsKt__IterablesKt.throwCountOverflow();
                                            throw r36;
                                        }
                                    }
                                }
                                Pair pair2 = new Pair("adaptiveDirectCount", String.valueOf(i));
                                if (list3.isEmpty()) {
                                    i2 = 0;
                                } else {
                                    i2 = 0;
                                    for (PlayerResponse.StreamingData.Format format : list3) {
                                        String str12 = format.signatureCipher;
                                        if ((str12 != null && !StringsKt.isBlank(str12)) || ((str8 = format.cipher) != null && !StringsKt.isBlank(str8))) {
                                            i2++;
                                            if (i2 < 0) {
                                                CollectionsKt__IterablesKt.throwCountOverflow();
                                                throw r36;
                                            }
                                        }
                                    }
                                }
                                Pair pair3 = new Pair("adaptiveCipherCount", String.valueOf(i2));
                                Pair pair4 = new Pair("progressiveFormatCount", String.valueOf(emptyList2.size()));
                                if (emptyList2.isEmpty()) {
                                    i3 = 0;
                                } else {
                                    Iterator it2 = emptyList2.iterator();
                                    i3 = 0;
                                    while (it2.hasNext()) {
                                        long j6 = epochMilliseconds2;
                                        if (((PlayerResponse.StreamingData.Format) it2.next()).url != null && (!StringsKt.isBlank(r5)) && (i3 = i3 + 1) < 0) {
                                            CollectionsKt__IterablesKt.throwCountOverflow();
                                            throw r36;
                                        }
                                        epochMilliseconds2 = j6;
                                    }
                                }
                                j4 = epochMilliseconds2;
                                Pair pair5 = new Pair("progressiveDirectCount", String.valueOf(i3));
                                if (emptyList2.isEmpty()) {
                                    i4 = 0;
                                } else {
                                    Iterator it3 = emptyList2.iterator();
                                    i4 = 0;
                                    while (it3.hasNext()) {
                                        PlayerResponse.StreamingData.Format format2 = (PlayerResponse.StreamingData.Format) it3.next();
                                        Iterator it4 = it3;
                                        String str13 = format2.signatureCipher;
                                        if (((str13 != null && !StringsKt.isBlank(str13)) || ((str9 = format2.cipher) != null && !StringsKt.isBlank(str9))) && (i4 = i4 + 1) < 0) {
                                            CollectionsKt__IterablesKt.throwCountOverflow();
                                            throw r36;
                                        }
                                        it3 = it4;
                                    }
                                }
                                Pair pair6 = new Pair("progressiveCipherCount", String.valueOf(i4));
                                String str14 = streamingData2 != null ? streamingData2.hlsManifestUrl : r36;
                                Pair pair7 = new Pair("hlsPresent", String.valueOf(!(str14 == null || StringsKt.isBlank(str14))));
                                String str15 = streamingData2 != null ? streamingData2.dashManifestUrl : r36;
                                Pair pair8 = new Pair("dashPresent", String.valueOf(!(str15 == null || StringsKt.isBlank(str15))));
                                String str16 = streamingData2 != null ? streamingData2.serverAbrStreamingUrl : r36;
                                streamingData = streamingData2;
                                Pair pair9 = new Pair("sabrPresent", String.valueOf(!(str16 == null || StringsKt.isBlank(str16))));
                                PlayerResponse.PlayerConfig playerConfig = playerResponse.playerConfig;
                                String str17 = (playerConfig == null || (mediaCommonConfig = playerConfig.mediaCommonConfig) == null || (mediaUstreamerRequestConfig = mediaCommonConfig.mediaUstreamerRequestConfig) == null) ? r36 : mediaUstreamerRequestConfig.videoPlaybackUstreamerConfig;
                                playerResponse2 = playerResponse;
                                mapMapOf = MapsKt__MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair("sabrConfigPresent", String.valueOf(!(str17 == null || StringsKt.isBlank(str17)))));
                            } else {
                                playerResponse2 = playerResponse;
                                streamingData = streamingData2;
                                j4 = epochMilliseconds2;
                                mapMapOf = EmptyMap.INSTANCE;
                            }
                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, "PlayerClientDirector", "player response decoded", MapsKt__MapsKt.plus(MapsKt__MapsKt.mapOf(new Pair("client", youTubeClient42.clientName), new Pair("streamingPresent", String.valueOf(streamingData != null)), new Pair("formatCount", String.valueOf(size2)), new Pair("elapsedMs", String.valueOf(j4))), mapMapOf), 4);
                            obj = r36;
                            if (size2 <= 2048) {
                                return playerResponse2;
                            }
                        }
                    } else {
                        if (StringsKt.isBlank(str10)) {
                            str10 = r36;
                        }
                        if (str10 != null) {
                            zEquals = str10.equals(str4);
                        }
                        if (zEquals) {
                        }
                    }
                }
            } else {
                Object obj2 = jsonObject.get("streamingData");
                JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                if (jsonObject2 != null) {
                    Set set = KNOWN_DRM_KEYS;
                    Object obj3 = null;
                    boolean z2 = set instanceof Collection;
                    if (z2 && set.isEmpty()) {
                        listListOf = CollectionsKt__IterablesKt.listOf((Object[]) new String[]{"formats", "adaptiveFormats"});
                        if (!listListOf.isEmpty()) {
                        }
                        j3 = j2;
                        r36 = obj3;
                    } else {
                        Iterator it5 = set.iterator();
                        while (it5.hasNext()) {
                            JsonElement jsonElementKnownDrmValue = knownDrmValue(jsonObject2, (String) it5.next());
                            if (jsonElementKnownDrmValue != null && hasDrmValue(jsonElementKnownDrmValue)) {
                                break;
                            }
                        }
                        listListOf = CollectionsKt__IterablesKt.listOf((Object[]) new String[]{"formats", "adaptiveFormats"});
                        if (!listListOf.isEmpty()) {
                            Iterator it6 = listListOf.iterator();
                            loop4: while (it6.hasNext()) {
                                Object obj4 = jsonObject2.get((String) it6.next());
                                JsonObject jsonObject3 = jsonObject2;
                                Collection collection = obj4 instanceof JsonArray ? (JsonArray) obj4 : null;
                                if (collection == null) {
                                    collection = emptyList2;
                                }
                                if (!collection.isEmpty()) {
                                    Iterator it7 = collection.iterator();
                                    while (it7.hasNext()) {
                                        JsonElement jsonElement = (JsonElement) it7.next();
                                        Iterator it8 = it7;
                                        JsonObject jsonObject4 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                                        if (jsonObject4 != null && (!z2 || !set.isEmpty())) {
                                            Iterator it9 = set.iterator();
                                            while (it9.hasNext()) {
                                                Iterator it10 = it9;
                                                JsonElement jsonElementKnownDrmValue2 = knownDrmValue(jsonObject4, (String) it9.next());
                                                if (jsonElementKnownDrmValue2 != null) {
                                                    j5 = j2;
                                                    if (hasDrmValue(jsonElementKnownDrmValue2)) {
                                                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, "PlayerClientDirector", "bearer player response rejected", MapsKt__MapsKt.mapOf(new Pair("client", youTubeClient42.clientName), new Pair("reason", "drm")), 4);
                                                        obj = obj3;
                                                    }
                                                } else {
                                                    j5 = j2;
                                                }
                                                it9 = it10;
                                                j2 = j5;
                                            }
                                        }
                                        it7 = it8;
                                        j2 = j2;
                                    }
                                }
                                jsonObject2 = jsonObject3;
                                j2 = j2;
                            }
                        }
                        j3 = j2;
                        r36 = obj3;
                    }
                }
                failure2 = (PlayerResponse) jsonImpl.decodeFromString(PlayerResponse.INSTANCE.serializer(), str7);
                if (failure2 instanceof Result.Failure) {
                }
                playerResponse = (PlayerResponse) failure2;
                if (playerResponse == null) {
                }
            }
            return obj;
        }
        j = c012612.J$0;
        str5 = c012612.L$6;
        str4 = c012612.L$1;
        youTubeClient2 = c012612.L$0;
        ResultKt.throwOnFailure(objWithSessionBoundRequest);
        c012612.L$0 = youTubeClient2;
        c012612.L$1 = str4;
        c012612.L$6 = str5;
        c012612.J$0 = j;
        c012612.label = 3;
        objWithSessionBoundRequest = CollectionsKt__IterablesKt.bodyAsTextLimited((HttpResponse) objWithSessionBoundRequest, 4194304, null, c012612);
        if (objWithSessionBoundRequest != coroutineSingletons) {
            youTubeClient3 = youTubeClient2;
            str6 = (String) objWithSessionBoundRequest;
            str7 = str6;
            YouTubeClient youTubeClient422 = youTubeClient3;
            j2 = j;
            if (str5 != null) {
            }
            jsonImpl = this.json;
            if (z) {
            }
            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline022 = this.logger;
            EmptyList emptyList22 = EmptyList.INSTANCE;
            if (z) {
            }
            return obj;
        }
        return coroutineSingletons;
    }

    public final TokenPlan tokenPlan(SelectedClient selectedClient, boolean z) {
        PlaybackClientManifest playbackClientManifest = selectedClient.manifest;
        if (playbackClientManifest != null) {
            ClientPoTokenCapabilities clientPoTokenCapabilities = playbackClientManifest.poTokens;
            return new TokenPlan(tokenPlan$compatibleBinding(this, clientPoTokenCapabilities.player), tokenPlan$compatibleBinding(this, clientPoTokenCapabilities.gvs), !isSatisfiedByPremium(clientPoTokenCapabilities.player, z), !isSatisfiedByPremium(r2, z));
        }
        YouTubeClient youTubeClient = selectedClient.client;
        PoTokenBinding poTokenBinding = youTubeClient.poTokenBinding;
        boolean z2 = youTubeClient.useWebPoTokens;
        if (!z2) {
            poTokenBinding = null;
        }
        return new TokenPlan(poTokenBinding, z2 ? PoTokenBinding.VIDEO_ID : null, youTubeClient.requirePoToken, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x0312, code lost:
    
        if (r3 != r12) goto L142;
     */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02b6 A[Catch: Exception -> 0x012d, CancellationException -> 0x0392, TryCatch #2 {Exception -> 0x012d, blocks: (B:92:0x01f1, B:105:0x0238, B:110:0x0244, B:114:0x0264, B:116:0x026e, B:122:0x027e, B:126:0x02b6, B:134:0x02e2, B:97:0x01fe, B:100:0x0212, B:54:0x0124), top: B:173:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0197 A[Catch: Exception -> 0x01a9, CancellationException -> 0x0392, TryCatch #4 {Exception -> 0x01a9, blocks: (B:70:0x0191, B:72:0x0197, B:76:0x01ad, B:90:0x01e0), top: B:178:0x0191 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ad A[Catch: Exception -> 0x01a9, CancellationException -> 0x0392, TRY_LEAVE, TryCatch #4 {Exception -> 0x01a9, blocks: (B:70:0x0191, B:72:0x0197, B:76:0x01ad, B:90:0x01e0), top: B:178:0x0191 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object tryPlayer(SelectedClient selectedClient, String str, PlayerConfig playerConfig, ContentHints contentHints, boolean z, boolean z2, boolean z3, InnerTube.SessionSnapshot sessionSnapshot, NavDeepLinkRequest navDeepLinkRequest, boolean z4, Deferred deferred, ContinuationImpl continuationImpl) throws IOException {
        C01271 c01271;
        String str2;
        boolean z5;
        String strM;
        String str3;
        Deferred deferred2;
        boolean z6;
        InnerTube.SessionSnapshot sessionSnapshot2;
        NavDeepLinkRequest navDeepLinkRequest2;
        YouTubeClient youTubeClient;
        Object obj;
        boolean z7;
        TokenPlan tokenPlan;
        ContentHints contentHints2;
        boolean z8;
        String str4;
        PlayerResponse playerResponse;
        TokenPlan tokenPlan2;
        PlayabilityFailure playabilityFailure;
        boolean z9;
        boolean z10;
        SelectedClient selectedClient2;
        SelectedClient selectedClient3 = selectedClient;
        boolean z11 = z3;
        if (continuationImpl instanceof C01271) {
            c01271 = (C01271) continuationImpl;
            int i = c01271.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01271.label = i - Integer.MIN_VALUE;
            } else {
                c01271 = new C01271(continuationImpl);
            }
        }
        C01271 c012712 = c01271;
        Object objTryTokenizedPlayer = c012712.result;
        int i2 = c012712.label;
        String str5 = "PlayerClientDirector";
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0 = this.logger;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
                try {
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(objTryTokenizedPlayer);
                        try {
                            YouTubeClient youTubeClient2 = selectedClient3.client;
                            TokenPlan tokenPlan3 = tokenPlan(selectedClient3, z2);
                            boolean z12 = tokenPlan3.playerRequired;
                            if (z4) {
                                if ((z12 || tokenPlan3.gvsRequired) && !z) {
                                    return new ClientAttemptResult(null, null, null, true, null, 36);
                                }
                            }
                            if (z11 || z12) {
                                if (tokenPlan3.getCanMint()) {
                                    try {
                                        Map mapSingletonMap = Collections.singletonMap("client", youTubeClient2.clientName);
                                        mapSingletonMap.getClass();
                                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "PlayerClientDirector", "tokenized request selected", mapSingletonMap, 4);
                                        c012712.L$0 = selectedClient3;
                                        c012712.L$1 = null;
                                        c012712.L$2 = null;
                                        c012712.L$3 = null;
                                        c012712.L$4 = null;
                                        c012712.L$5 = null;
                                        c012712.L$6 = null;
                                        c012712.L$7 = null;
                                        c012712.L$8 = null;
                                        c012712.Z$0 = z;
                                        c012712.Z$1 = z2;
                                        c012712.Z$2 = z11;
                                        c012712.Z$3 = z4;
                                    } catch (Exception e) {
                                        e = e;
                                        z5 = true;
                                    }
                                    try {
                                        c012712.label = 1;
                                        Object objTryTokenizedPlayer2 = tryTokenizedPlayer(selectedClient3, tokenPlan3, str, playerConfig, sessionSnapshot, null, null, navDeepLinkRequest, z4, deferred, c012712);
                                        if (objTryTokenizedPlayer2 != obj2) {
                                            return objTryTokenizedPlayer2;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        z5 = true;
                                        str2 = null;
                                        Pair pair = new Pair("client", selectedClient3.client.clientName);
                                        PlaybackClientManifest playbackClientManifest = selectedClient3.manifest;
                                        if (playbackClientManifest == null) {
                                        }
                                        Pair pair2 = new Pair("profilePresent", String.valueOf(!((str != null || StringsKt.isBlank(str)) ? z5 : false)));
                                        strM = Format$$ExternalSyntheticOutline0.m(e);
                                        if (strM == null) {
                                        }
                                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str5, "player request failed", MapsKt__MapsKt.mapOf(pair, pair2, new Pair("exceptionType", strM)), 4);
                                        return new ClientAttemptResult(null, null, e, false, null, 56);
                                    }
                                } else {
                                    z5 = true;
                                    try {
                                        Integer num = playerConfig.signatureTimestamp;
                                        String str6 = playerConfig.encryptedHostFlags;
                                        c012712.L$0 = selectedClient3;
                                        c012712.L$1 = str;
                                        c012712.L$2 = playerConfig;
                                        str3 = "PlayerClientDirector";
                                        try {
                                            c012712.L$3 = contentHints;
                                            c012712.L$4 = sessionSnapshot;
                                            c012712.L$5 = navDeepLinkRequest;
                                            deferred2 = deferred;
                                            c012712.L$6 = deferred2;
                                            c012712.L$7 = youTubeClient2;
                                            c012712.L$8 = tokenPlan3;
                                            c012712.Z$0 = z;
                                            c012712.Z$1 = z2;
                                            c012712.Z$2 = z11;
                                            c012712.Z$3 = z4;
                                            c012712.label = 2;
                                            Object objRequestPlayer = requestPlayer(youTubeClient2, str, num, null, sessionSnapshot, str6, navDeepLinkRequest, c012712);
                                            if (objRequestPlayer != obj2) {
                                                z6 = z;
                                                sessionSnapshot2 = sessionSnapshot;
                                                navDeepLinkRequest2 = navDeepLinkRequest;
                                                youTubeClient = youTubeClient2;
                                                obj = objRequestPlayer;
                                                z7 = z2;
                                                tokenPlan = tokenPlan3;
                                                selectedClient3 = selectedClient;
                                                contentHints2 = contentHints;
                                                z8 = z4;
                                                str4 = str;
                                                PlayerConfig playerConfig2 = playerConfig;
                                                playerResponse = (PlayerResponse) obj;
                                                if (playerResponse != null) {
                                                }
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            str5 = str3;
                                            str2 = null;
                                            selectedClient3 = selectedClient;
                                            Pair pair3 = new Pair("client", selectedClient3.client.clientName);
                                            PlaybackClientManifest playbackClientManifest2 = selectedClient3.manifest;
                                            if (playbackClientManifest2 == null) {
                                            }
                                            Pair pair22 = new Pair("profilePresent", String.valueOf(!((str != null || StringsKt.isBlank(str)) ? z5 : false)));
                                            strM = Format$$ExternalSyntheticOutline0.m(e);
                                            if (strM == null) {
                                            }
                                            EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str5, "player request failed", MapsKt__MapsKt.mapOf(pair3, pair22, new Pair("exceptionType", strM)), 4);
                                            return new ClientAttemptResult(null, null, e, false, null, 56);
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                    }
                                }
                                return obj2;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            str2 = null;
                            z5 = true;
                        }
                    } else {
                        if (i2 == 1) {
                            SelectedClient selectedClient4 = c012712.L$0;
                            ResultKt.throwOnFailure(objTryTokenizedPlayer);
                            return objTryTokenizedPlayer;
                        }
                        if (i2 == 2) {
                            boolean z13 = c012712.Z$3;
                            boolean z14 = c012712.Z$2;
                            z7 = c012712.Z$1;
                            z6 = c012712.Z$0;
                            tokenPlan = c012712.L$8;
                            YouTubeClient youTubeClient3 = c012712.L$7;
                            Deferred deferred3 = c012712.L$6;
                            navDeepLinkRequest2 = c012712.L$5;
                            sessionSnapshot2 = c012712.L$4;
                            ContentHints contentHints3 = c012712.L$3;
                            playerConfig = c012712.L$2;
                            str4 = c012712.L$1;
                            selectedClient3 = c012712.L$0;
                            ResultKt.throwOnFailure(objTryTokenizedPlayer);
                            obj = objTryTokenizedPlayer;
                            youTubeClient = youTubeClient3;
                            str3 = "PlayerClientDirector";
                            z5 = true;
                            z8 = z13;
                            contentHints2 = contentHints3;
                            deferred2 = deferred3;
                            z11 = z14;
                            PlayerConfig playerConfig22 = playerConfig;
                            try {
                                playerResponse = (PlayerResponse) obj;
                                if (playerResponse != null) {
                                    return new ClientAttemptResult(null, null, null, false, null, 60);
                                }
                                boolean zIsPlayable = isPlayable(playerResponse, youTubeClient);
                                String str7 = youTubeClient.clientName;
                                NavDeepLinkRequest navDeepLinkRequest3 = navDeepLinkRequest2;
                                PlayerResponse.PlayabilityStatus playabilityStatus = playerResponse.playabilityStatus;
                                InnerTube.SessionSnapshot sessionSnapshot3 = sessionSnapshot2;
                                Deferred deferred4 = deferred2;
                                PlayabilityFailure playabilityFailure2 = new PlayabilityFailure(playabilityStatus.status, playabilityStatus.reason);
                                if (zIsPlayable) {
                                    try {
                                        if (!tokenPlan.playerRequired) {
                                            boolean z15 = tokenPlan.gvsRequired ? z5 : false;
                                            if (!z15 || z6) {
                                                str5 = str3;
                                                try {
                                                    if (tokenPlan.getCanMint() && z6) {
                                                        Map mapSingletonMap2 = Collections.singletonMap("client", str7);
                                                        mapSingletonMap2.getClass();
                                                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, str5, "untokenized response accepted", mapSingletonMap2, 4);
                                                    }
                                                    return new ClientAttemptResult(new ClientAttempt(playerResponse, false, null), null, null, false, null, 60);
                                                } catch (Exception e6) {
                                                    e = e6;
                                                    str2 = null;
                                                    Pair pair32 = new Pair("client", selectedClient3.client.clientName);
                                                    PlaybackClientManifest playbackClientManifest22 = selectedClient3.manifest;
                                                    if (playbackClientManifest22 == null) {
                                                    }
                                                    Pair pair222 = new Pair("profilePresent", String.valueOf(!((str != null || StringsKt.isBlank(str)) ? z5 : false)));
                                                    strM = Format$$ExternalSyntheticOutline0.m(e);
                                                    if (strM == null) {
                                                    }
                                                    EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str5, "player request failed", MapsKt__MapsKt.mapOf(pair32, pair222, new Pair("exceptionType", strM)), 4);
                                                    return new ClientAttemptResult(null, null, e, false, null, 56);
                                                }
                                            }
                                            Map mapSingletonMap3 = Collections.singletonMap("client", str7);
                                            mapSingletonMap3.getClass();
                                            tokenPlan2 = tokenPlan;
                                            playabilityFailure = playabilityFailure2;
                                            str5 = str3;
                                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, str5, "token required for playback stability", mapSingletonMap3, 4);
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        str5 = str3;
                                    }
                                } else {
                                    tokenPlan2 = tokenPlan;
                                    playabilityFailure = playabilityFailure2;
                                    str5 = str3;
                                }
                                if (!tokenPlan2.getCanMint()) {
                                    return new ClientAttemptResult(null, !zIsPlayable ? playabilityFailure : null, null, zIsPlayable, playerResponse, 20);
                                }
                                PlayerResponse playerResponse2 = playerResponse;
                                try {
                                    try {
                                        if (!zIsPlayable) {
                                            Boolean bool = contentHints2.isUploaded;
                                            Boolean bool2 = Boolean.TRUE;
                                            if (Intrinsics.areEqual(bool, bool2) || Intrinsics.areEqual(contentHints2.isAgeRestricted, bool2)) {
                                                z9 = z5;
                                            }
                                            if (zIsPlayable && !z9) {
                                                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, str5, "token fetch skipped", MapsKt__MapsKt.mapOf(new Pair("client", str7), new Pair("playable", "false")), 4);
                                                return new ClientAttemptResult(null, playabilityFailure, null, false, playerResponse2, 28);
                                            }
                                            PlayabilityFailure playabilityFailure3 = playabilityFailure;
                                            if (z9) {
                                                z10 = zIsPlayable;
                                            } else {
                                                z10 = zIsPlayable;
                                                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, str5, "token fetch retried", MapsKt__MapsKt.mapOf(new Pair("client", str7), new Pair("restrictedContent", "true")), 4);
                                            }
                                            if (!z10) {
                                                playabilityFailure3 = null;
                                            }
                                            if (z10) {
                                                playerResponse2 = null;
                                            }
                                            c012712.L$0 = selectedClient3;
                                            str2 = null;
                                            c012712.L$1 = null;
                                            c012712.L$2 = null;
                                            c012712.L$3 = null;
                                            c012712.L$4 = null;
                                            c012712.L$5 = null;
                                            c012712.L$6 = null;
                                            c012712.L$7 = null;
                                            c012712.L$8 = null;
                                            c012712.Z$0 = z6;
                                            c012712.Z$1 = z7;
                                            c012712.Z$2 = z11;
                                            c012712.Z$3 = z8;
                                            c012712.label = 3;
                                            selectedClient2 = selectedClient3;
                                            objTryTokenizedPlayer = tryTokenizedPlayer(selectedClient2, tokenPlan2, str4, playerConfig22, sessionSnapshot3, playabilityFailure3, playerResponse2, navDeepLinkRequest3, z8, deferred4, c012712);
                                            selectedClient3 = selectedClient2;
                                        }
                                        objTryTokenizedPlayer = tryTokenizedPlayer(selectedClient2, tokenPlan2, str4, playerConfig22, sessionSnapshot3, playabilityFailure3, playerResponse2, navDeepLinkRequest3, z8, deferred4, c012712);
                                        selectedClient3 = selectedClient2;
                                    } catch (Exception e8) {
                                        e = e8;
                                        selectedClient3 = selectedClient2;
                                    }
                                    c012712.L$1 = null;
                                    c012712.L$2 = null;
                                    c012712.L$3 = null;
                                    c012712.L$4 = null;
                                    c012712.L$5 = null;
                                    c012712.L$6 = null;
                                    c012712.L$7 = null;
                                    c012712.L$8 = null;
                                    c012712.Z$0 = z6;
                                    c012712.Z$1 = z7;
                                    c012712.Z$2 = z11;
                                    c012712.Z$3 = z8;
                                    c012712.label = 3;
                                    selectedClient2 = selectedClient3;
                                } catch (Exception e9) {
                                    e = e9;
                                }
                                z9 = false;
                                if (zIsPlayable) {
                                }
                                PlayabilityFailure playabilityFailure32 = playabilityFailure;
                                if (z9) {
                                }
                                if (!z10) {
                                }
                                if (z10) {
                                }
                                c012712.L$0 = selectedClient3;
                                str2 = null;
                            } catch (Exception e10) {
                                e = e10;
                                str5 = str3;
                            }
                        } else {
                            if (i2 != 3) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            selectedClient3 = c012712.L$0;
                            try {
                                ResultKt.throwOnFailure(objTryTokenizedPlayer);
                                z5 = true;
                                str2 = null;
                                return (ClientAttemptResult) objTryTokenizedPlayer;
                            } catch (Exception e11) {
                                e = e11;
                                z5 = true;
                                str2 = null;
                            }
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    str2 = null;
                    z5 = true;
                }
            } catch (Exception e13) {
                e = e13;
            }
            Pair pair322 = new Pair("client", selectedClient3.client.clientName);
            PlaybackClientManifest playbackClientManifest222 = selectedClient3.manifest;
            String str8 = playbackClientManifest222 == null ? playbackClientManifest222.id : str2;
            Pair pair2222 = new Pair("profilePresent", String.valueOf(!((str8 != null || StringsKt.isBlank(str8)) ? z5 : false)));
            strM = Format$$ExternalSyntheticOutline0.m(e);
            if (strM == null) {
                strM = "unknown";
            }
            EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str5, "player request failed", MapsKt__MapsKt.mapOf(pair322, pair2222, new Pair("exceptionType", strM)), 4);
            return new ClientAttemptResult(null, null, e, false, null, 56);
        } catch (CancellationException e14) {
            throw e14;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object tryTokenizedPlayer(SelectedClient selectedClient, TokenPlan tokenPlan, String str, PlayerConfig playerConfig, InnerTube.SessionSnapshot sessionSnapshot, PlayabilityFailure playabilityFailure, PlayerResponse playerResponse, NavDeepLinkRequest navDeepLinkRequest, boolean z, Deferred deferred, ContinuationImpl continuationImpl) throws SnapshotApplyConflictException, IOException {
        C01281 c01281;
        String str2;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0;
        TokenPlan tokenPlan2;
        String str3;
        PlayerResponse playerResponse2;
        Deferred deferred2;
        Object obj;
        YouTubeClient youTubeClient;
        long j;
        PlayabilityFailure playabilityFailure2;
        NavDeepLinkRequest navDeepLinkRequest2;
        boolean z2;
        InnerTube.SessionSnapshot sessionSnapshot2;
        PlayerConfig playerConfig2;
        Deferred deferred3;
        SelectedClient selectedClient2;
        long j2;
        YouTubeClient youTubeClient2;
        InnerTube.SessionSnapshot sessionSnapshot3;
        PlayerConfig playerConfig3;
        String str4;
        Object obj2;
        InnerTube.SessionSnapshot sessionSnapshot4;
        Object objM1899withTimeoutOrNullKLykuaI;
        PlayerConfig playerConfig4;
        long j3;
        String str5;
        boolean z3;
        PoTokenResult poTokenResult;
        Object obj3;
        String str6;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline02;
        PoTokenBinding poTokenBinding;
        String str7;
        PoTokenBinding poTokenBinding2;
        String str8;
        boolean z4;
        YouTubeClient youTubeClient3;
        String str9;
        PlayabilityFailure playabilityFailure3;
        String str10;
        PlayerResponse playerResponse3;
        if (continuationImpl instanceof C01281) {
            c01281 = (C01281) continuationImpl;
            int i = c01281.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01281.label = i - Integer.MIN_VALUE;
            } else {
                c01281 = new C01281(continuationImpl);
            }
        }
        Object obj4 = c01281.result;
        int i2 = c01281.label;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline03 = this.logger;
        Continuation continuation = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj4);
            if (z) {
                return new ClientAttemptResult(null, playabilityFailure, null, true, null, 36);
            }
            YouTubeClient youTubeClient4 = selectedClient.client;
            long epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds();
            String str11 = sessionSnapshot.visitorData;
            if (str11 == null || StringsKt.isBlank(str11)) {
                Map mapSingletonMap = Collections.singletonMap("client", youTubeClient4.clientName);
                mapSingletonMap.getClass();
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline03, "PlayerClientDirector", "visitor data requested", mapSingletonMap, 4);
                Path.Companion companion = Duration.Companion;
                long duration = InstantKt.toDuration(PoTokenGenerator.POTOKEN_TIMEOUT_MS, durationUnit);
                str2 = "PlayerClientDirector";
                pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline03;
                App.C01391 c01391 = new App.C01391(this, sessionSnapshot, continuation, (byte) 14);
                c01281.L$0 = selectedClient;
                tokenPlan2 = tokenPlan;
                c01281.L$1 = tokenPlan2;
                str3 = str;
                c01281.L$2 = str3;
                c01281.L$3 = playerConfig;
                c01281.L$4 = sessionSnapshot;
                c01281.L$5 = playabilityFailure;
                c01281.L$6 = playerResponse;
                c01281.L$7 = navDeepLinkRequest;
                c01281.L$8 = deferred;
                c01281.L$9 = youTubeClient4;
                c01281.Z$0 = z;
                c01281.J$0 = epochMilliseconds;
                c01281.label = 1;
                Object objM1899withTimeoutOrNullKLykuaI2 = AwaitKt.m1899withTimeoutOrNullKLykuaI(duration, c01391, c01281);
                if (objM1899withTimeoutOrNullKLykuaI2 != coroutineSingletons) {
                    playerResponse2 = playerResponse;
                    deferred2 = deferred;
                    obj = objM1899withTimeoutOrNullKLykuaI2;
                    youTubeClient = youTubeClient4;
                    j = epochMilliseconds;
                    playabilityFailure2 = playabilityFailure;
                    navDeepLinkRequest2 = navDeepLinkRequest;
                    z2 = z;
                    sessionSnapshot2 = sessionSnapshot;
                    playerConfig2 = playerConfig;
                }
                return coroutineSingletons;
            }
            tokenPlan2 = tokenPlan;
            playerResponse2 = playerResponse;
            deferred3 = deferred;
            selectedClient2 = selectedClient;
            str2 = "PlayerClientDirector";
            pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline03;
            j2 = epochMilliseconds;
            str3 = str;
            playabilityFailure2 = playabilityFailure;
            navDeepLinkRequest2 = navDeepLinkRequest;
            youTubeClient2 = youTubeClient4;
            z2 = z;
            sessionSnapshot3 = sessionSnapshot;
            playerConfig3 = playerConfig;
            str4 = sessionSnapshot3.visitorData;
            if (str4 != null) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Required value was null.");
                return null;
            }
            Path.Companion companion2 = Duration.Companion;
            obj2 = "client";
            long duration2 = InstantKt.toDuration(18000L, durationUnit);
            InnerTube.SessionSnapshot sessionSnapshot5 = sessionSnapshot3;
            NetworkFetcher$doFetch$fetchResult$1 networkFetcher$doFetch$fetchResult$1 = new NetworkFetcher$doFetch$fetchResult$1(deferred3, this, str3, str4, sessionSnapshot5, selectedClient2, null, (byte) 2);
            sessionSnapshot4 = sessionSnapshot5;
            c01281.L$0 = null;
            c01281.L$1 = tokenPlan2;
            c01281.L$2 = str3;
            c01281.L$3 = playerConfig3;
            c01281.L$4 = null;
            c01281.L$5 = playabilityFailure2;
            c01281.L$6 = playerResponse2;
            c01281.L$7 = navDeepLinkRequest2;
            c01281.L$8 = null;
            c01281.L$9 = youTubeClient2;
            c01281.L$10 = sessionSnapshot4;
            c01281.L$11 = str4;
            c01281.Z$0 = z2;
            c01281.J$0 = j2;
            c01281.label = 2;
            objM1899withTimeoutOrNullKLykuaI = AwaitKt.m1899withTimeoutOrNullKLykuaI(duration2, networkFetcher$doFetch$fetchResult$1, c01281);
            coroutineSingletons = coroutineSingletons;
            if (objM1899withTimeoutOrNullKLykuaI != coroutineSingletons) {
                long j4 = j2;
                playerConfig4 = playerConfig3;
                j3 = j4;
                boolean z5 = z2;
                str5 = str4;
                z3 = z5;
                poTokenResult = (PoTokenResult) objM1899withTimeoutOrNullKLykuaI;
                InnerTube.SessionSnapshot sessionSnapshot6 = sessionSnapshot4;
                String str12 = str3;
                Object obj5 = obj2;
                NavDeepLinkRequest navDeepLinkRequest3 = navDeepLinkRequest2;
                PlayabilityFailure playabilityFailure4 = playabilityFailure2;
                obj3 = obj5;
                str6 = str2;
                pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline0;
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str6, "token fetch completed", MapsKt__MapsKt.mapOf(new Pair(obj5, youTubeClient2.clientName), new Pair("tokenPresent", String.valueOf(poTokenResult == null)), new Pair("elapsedMs", String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j3))), 4);
                poTokenBinding = tokenPlan2.playerBinding;
                if (poTokenBinding != null) {
                }
                str7 = null;
                poTokenBinding2 = tokenPlan2.gvsBinding;
                if (poTokenBinding2 != null) {
                }
                str8 = null;
                if (tokenPlan2.playerRequired) {
                }
                if (str7 != null) {
                }
                if (poTokenResult != null) {
                }
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str10 = c01281.L$14;
                str9 = c01281.L$13;
                youTubeClient3 = c01281.L$9;
                playabilityFailure3 = c01281.L$5;
                ResultKt.throwOnFailure(obj4);
                pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline03;
                obj3 = "client";
                z4 = true;
                str6 = "PlayerClientDirector";
                playerResponse3 = (PlayerResponse) obj4;
                if (playerResponse3 != null) {
                    return new ClientAttemptResult(null, playabilityFailure3, null, false, null, 60);
                }
                PlayerResponse.PlayabilityStatus playabilityStatus = playerResponse3.playabilityStatus;
                String str13 = playabilityStatus.status;
                if (isPlayable(playerResponse3, youTubeClient3)) {
                    return new ClientAttemptResult(new ClientAttempt(playerResponse3, ((str9 == null || StringsKt.isBlank(str9)) && (str10 == null || StringsKt.isBlank(str10))) ? false : z4, str10), null, null, false, null, 60);
                }
                Map mapSingletonMap2 = Collections.singletonMap(obj3, youTubeClient3.clientName);
                mapSingletonMap2.getClass();
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str6, "tokenized response unavailable", mapSingletonMap2, 4);
                return new ClientAttemptResult(null, new PlayabilityFailure(str13, playabilityStatus.reason), null, false, null, 60);
            }
            long j5 = c01281.J$0;
            z3 = c01281.Z$0;
            str5 = c01281.L$11;
            sessionSnapshot4 = c01281.L$10;
            YouTubeClient youTubeClient5 = c01281.L$9;
            navDeepLinkRequest2 = c01281.L$7;
            playerResponse2 = c01281.L$6;
            PlayabilityFailure playabilityFailure5 = c01281.L$5;
            PlayerConfig playerConfig5 = c01281.L$3;
            String str14 = c01281.L$2;
            TokenPlan tokenPlan3 = c01281.L$1;
            ResultKt.throwOnFailure(obj4);
            playerConfig4 = playerConfig5;
            str2 = "PlayerClientDirector";
            pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline03;
            youTubeClient2 = youTubeClient5;
            obj2 = "client";
            str3 = str14;
            playabilityFailure2 = playabilityFailure5;
            objM1899withTimeoutOrNullKLykuaI = obj4;
            tokenPlan2 = tokenPlan3;
            j3 = j5;
            poTokenResult = (PoTokenResult) objM1899withTimeoutOrNullKLykuaI;
            InnerTube.SessionSnapshot sessionSnapshot62 = sessionSnapshot4;
            String str122 = str3;
            Object obj52 = obj2;
            NavDeepLinkRequest navDeepLinkRequest32 = navDeepLinkRequest2;
            PlayabilityFailure playabilityFailure42 = playabilityFailure2;
            obj3 = obj52;
            str6 = str2;
            pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline0;
            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline02, str6, "token fetch completed", MapsKt__MapsKt.mapOf(new Pair(obj52, youTubeClient2.clientName), new Pair("tokenPresent", String.valueOf(poTokenResult == null)), new Pair("elapsedMs", String.valueOf(InstantJvmKt.systemClock.now().toEpochMilliseconds() - j3))), 4);
            poTokenBinding = tokenPlan2.playerBinding;
            if (poTokenBinding != null || poTokenResult == null) {
                str7 = null;
            } else {
                int iOrdinal = poTokenBinding.ordinal();
                if (iOrdinal == 0) {
                    str7 = poTokenResult.streamingDataToken;
                } else {
                    if (iOrdinal != 1) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return null;
                    }
                    str7 = poTokenResult.playerRequestToken;
                }
            }
            poTokenBinding2 = tokenPlan2.gvsBinding;
            if (poTokenBinding2 != null || poTokenResult == null) {
                str8 = null;
            } else {
                int iOrdinal2 = poTokenBinding2.ordinal();
                if (iOrdinal2 == 0) {
                    str8 = poTokenResult.streamingDataToken;
                } else {
                    if (iOrdinal2 != 1) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return null;
                    }
                    str8 = poTokenResult.playerRequestToken;
                }
            }
            boolean z6 = (!tokenPlan2.playerRequired && (str7 == null || StringsKt.isBlank(str7))) || (tokenPlan2.gvsRequired && (str8 == null || StringsKt.isBlank(str8)));
            boolean z7 = (str7 != null || StringsKt.isBlank(str7)) && (str8 == null || StringsKt.isBlank(str8));
            if (poTokenResult != null) {
                return new ClientAttemptResult(null, playabilityFailure42, null, true, null, 36);
            }
            boolean z8 = z6;
            if (!Intrinsics.areEqual(poTokenResult.visitorData, str5) || z8 || z7) {
                Map mapSingletonMap3 = Collections.singletonMap(obj3, youTubeClient2.clientName);
                mapSingletonMap3.getClass();
                EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline02, str6, "token binding rejected", mapSingletonMap3, 4);
                return new ClientAttemptResult(null, playabilityFailure42, null, true, null, 52);
            }
            if (playerResponse2 != null && (str7 == null || StringsKt.isBlank(str7))) {
                return new ClientAttemptResult(new ClientAttempt(playerResponse2, true, str8), null, null, false, null, 60);
            }
            z4 = true;
            Integer num = playerConfig4.signatureTimestamp;
            String str15 = playerConfig4.encryptedHostFlags;
            c01281.L$0 = null;
            c01281.L$1 = null;
            c01281.L$2 = null;
            c01281.L$3 = null;
            c01281.L$4 = null;
            c01281.L$5 = playabilityFailure42;
            c01281.L$6 = null;
            c01281.L$7 = null;
            c01281.L$8 = null;
            c01281.L$9 = youTubeClient2;
            c01281.L$10 = null;
            c01281.L$11 = null;
            c01281.L$13 = str7;
            c01281.L$14 = str8;
            c01281.Z$0 = z3;
            c01281.J$0 = j3;
            c01281.label = 3;
            String str16 = str7;
            YouTubeClient youTubeClient6 = youTubeClient2;
            Object objRequestPlayer = requestPlayer(youTubeClient6, str122, num, str16, sessionSnapshot62, str15, navDeepLinkRequest32, c01281);
            youTubeClient3 = youTubeClient6;
            str9 = str16;
            if (objRequestPlayer != coroutineSingletons) {
                playabilityFailure3 = playabilityFailure42;
                obj4 = objRequestPlayer;
                str10 = str8;
                playerResponse3 = (PlayerResponse) obj4;
                if (playerResponse3 != null) {
                }
            }
            return coroutineSingletons;
        }
        long j6 = c01281.J$0;
        boolean z9 = c01281.Z$0;
        YouTubeClient youTubeClient7 = c01281.L$9;
        deferred2 = c01281.L$8;
        navDeepLinkRequest2 = c01281.L$7;
        playerResponse2 = c01281.L$6;
        playabilityFailure2 = c01281.L$5;
        InnerTube.SessionSnapshot sessionSnapshot7 = c01281.L$4;
        playerConfig2 = c01281.L$3;
        String str17 = c01281.L$2;
        TokenPlan tokenPlan4 = c01281.L$1;
        SelectedClient selectedClient3 = c01281.L$0;
        ResultKt.throwOnFailure(obj4);
        j = j6;
        selectedClient = selectedClient3;
        youTubeClient = youTubeClient7;
        str2 = "PlayerClientDirector";
        pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline03;
        str3 = str17;
        z2 = z9;
        obj = obj4;
        sessionSnapshot2 = sessionSnapshot7;
        tokenPlan2 = tokenPlan4;
        String str18 = (String) obj;
        if (str18 == null || StringsKt.isBlank(str18)) {
            String str19 = str2;
            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline04 = pathKt$$ExternalSyntheticBUOutline0;
            Map mapSingletonMap4 = Collections.singletonMap("client", youTubeClient.clientName);
            mapSingletonMap4.getClass();
            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline04, str19, "visitor data unavailable", mapSingletonMap4, 4);
            return new ClientAttemptResult(null, playabilityFailure2, null, true, null, 52);
        }
        PlayerConfig playerConfig6 = playerConfig2;
        InnerTube.SessionSnapshot sessionSnapshotSessionSnapshotWithVisitorData = this.innerTube.sessionSnapshotWithVisitorData(sessionSnapshot2, str18);
        if (sessionSnapshotSessionSnapshotWithVisitorData == null) {
            return new ClientAttemptResult(null, playabilityFailure2, null, true, null, 52);
        }
        selectedClient2 = selectedClient;
        youTubeClient2 = youTubeClient;
        sessionSnapshot3 = sessionSnapshotSessionSnapshotWithVisitorData;
        j2 = j;
        playerConfig3 = playerConfig6;
        deferred3 = deferred2;
        str4 = sessionSnapshot3.visitorData;
        if (str4 != null) {
        }
    }
}
