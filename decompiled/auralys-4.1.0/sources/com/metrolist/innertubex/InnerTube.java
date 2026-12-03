package com.metrolist.innertubex;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.datastore.core.FileWriteScope$writeData$2;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.navigation.compose.NavHostKt$NavHost$29$1;
import coil3.RealImageLoader$execute$result$1;
import com.metrolist.innertubex.InnerTube;
import com.metrolist.innertubex.models.YouTubeClient;
import com.metrolist.innertubex.models.YouTubeLocale;
import com.metrolist.innertubex.models.response.ImageUploadResponse;
import com.yalantis.ucrop.view.CropImageView;
import dagger.hilt.EntryPoints;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessage;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCodeKt;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.utils.io.ByteReadChannel;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.LinesSequence;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.FilteringSequence;
import kotlin.text.CharsKt;
import kotlin.text.HexFormatKt;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlin.time.InstantJvmKt;
import kotlin.time.InstantKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.Path;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class InnerTube {
    public static final Set MEDIA_REQUEST_HEADERS;
    public static final Regex VISITOR_DATA_REGEX;
    public final HttpClient httpClient;
    public final PathKt$$ExternalSyntheticBUOutline0 logger;
    public final StateFlowImpl mutableSessionFlow;
    public final Function2 retryDelay;
    public final AtomicReference session;
    public final AtomicReference sessionBoundRequests;
    public final MutexImpl visitorDataFetchMutex;
    public VisitorDataFlight visitorDataFlight;
    public final ContextScope visitorDataScope;
    public static final Set TRANSIENT_STATUS_CODES = ArraysKt.toSet(new Integer[]{408, 425, 429, Integer.valueOf(CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION), 502, 503, 504});
    public static final Set STATS_HOSTS = ArraysKt.toSet(new String[]{"s.youtube.com", "www.youtube.com", "music.youtube.com"});
    public static final Set STATS_PATHS = ArraysKt.toSet(new String[]{"/api/stats/playback", "/api/stats/watchtime"});

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.InnerTube$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public /* synthetic */ long J$0;
        public boolean label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.J$0 = ((Duration) obj).rawValue;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Duration duration = (Duration) obj;
            long j = duration.rawValue;
            return ((AnonymousClass1) create(duration, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long j = this.J$0;
            boolean z = this.label;
            if (!z) {
                ResultKt.throwOnFailure(obj);
                this.J$0 = j;
                this.label = true;
                Object objM1897delayVtjQ1oo = AwaitKt.m1897delayVtjQ1oo(j, this);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objM1897delayVtjQ1oo == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (!z) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class SessionBoundRequest {
        public final Job job;
        public final SessionSnapshot session;

        public SessionBoundRequest(SessionSnapshot sessionSnapshot, Job job) {
            sessionSnapshot.getClass();
            this.session = sessionSnapshot;
            this.job = job;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SessionBoundRequest)) {
                return false;
            }
            SessionBoundRequest sessionBoundRequest = (SessionBoundRequest) obj;
            return Intrinsics.areEqual(this.session, sessionBoundRequest.session) && this.job.equals(sessionBoundRequest.job);
        }

        public final int hashCode() {
            return this.job.hashCode() + (this.session.hashCode() * 31);
        }

        public final String toString() {
            return "SessionBoundRequest(session=" + this.session + ", job=" + this.job + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class SessionSnapshot {
        public final String authUser;
        public final String cookie;
        public final String dataSyncId;
        public final long generation;
        public final YouTubeLocale locale;
        public final boolean regionOverrideActive;
        public final String sapisid;
        public final boolean useLoginForBrowse;
        public final String visitorData;

        public SessionSnapshot(YouTubeLocale youTubeLocale, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, long j) {
            this.locale = youTubeLocale;
            this.visitorData = str;
            this.dataSyncId = str2;
            this.authUser = str3;
            this.cookie = str4;
            this.sapisid = str5;
            this.useLoginForBrowse = z;
            this.regionOverrideActive = z2;
            this.generation = j;
        }

        public static SessionSnapshot copy$default(SessionSnapshot sessionSnapshot, YouTubeLocale youTubeLocale, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, long j, int i) {
            if ((i & 1) != 0) {
                youTubeLocale = sessionSnapshot.locale;
            }
            YouTubeLocale youTubeLocale2 = youTubeLocale;
            if ((i & 2) != 0) {
                str = sessionSnapshot.visitorData;
            }
            String str6 = str;
            if ((i & 4) != 0) {
                str2 = sessionSnapshot.dataSyncId;
            }
            String str7 = str2;
            String str8 = (i & 8) != 0 ? sessionSnapshot.authUser : str3;
            String str9 = (i & 16) != 0 ? sessionSnapshot.cookie : str4;
            String str10 = (i & 32) != 0 ? sessionSnapshot.sapisid : str5;
            boolean z3 = (i & 64) != 0 ? sessionSnapshot.useLoginForBrowse : z;
            boolean z4 = (i & 128) != 0 ? sessionSnapshot.regionOverrideActive : z2;
            long j2 = (i & 256) != 0 ? sessionSnapshot.generation : j;
            sessionSnapshot.getClass();
            return new SessionSnapshot(youTubeLocale2, str6, str7, str8, str9, str10, z3, z4, j2);
        }

        public static String presence(String str) {
            return (str == null || StringsKt.isBlank(str)) ? "missing" : "present";
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SessionSnapshot)) {
                return false;
            }
            SessionSnapshot sessionSnapshot = (SessionSnapshot) obj;
            return this.locale.equals(sessionSnapshot.locale) && Intrinsics.areEqual(this.visitorData, sessionSnapshot.visitorData) && Intrinsics.areEqual(this.dataSyncId, sessionSnapshot.dataSyncId) && this.authUser.equals(sessionSnapshot.authUser) && Intrinsics.areEqual(this.cookie, sessionSnapshot.cookie) && Intrinsics.areEqual(this.sapisid, sessionSnapshot.sapisid) && this.useLoginForBrowse == sessionSnapshot.useLoginForBrowse && this.regionOverrideActive == sessionSnapshot.regionOverrideActive && this.generation == sessionSnapshot.generation;
        }

        public final int hashCode() {
            int iHashCode = this.locale.hashCode() * 31;
            String str = this.visitorData;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.dataSyncId;
            int iM = Fragment$5$$ExternalSyntheticOutline0.m((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.authUser);
            String str3 = this.cookie;
            int iHashCode3 = (iM + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.sapisid;
            return Long.hashCode(this.generation) + IntIntPair$$ExternalSyntheticOutline0.m(IntIntPair$$ExternalSyntheticOutline0.m((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31, this.useLoginForBrowse, 31), this.regionOverrideActive, 31);
        }

        public final String toString() {
            String strPresence = presence(this.visitorData);
            String strPresence2 = presence(this.dataSyncId);
            String strPresence3 = presence(this.authUser);
            String strPresence4 = presence(this.cookie);
            String strPresence5 = presence(this.sapisid);
            StringBuilder sb = new StringBuilder("SessionSnapshot(locale=");
            sb.append(this.locale);
            sb.append(", visitorData=");
            sb.append(strPresence);
            sb.append(", dataSyncId=");
            IntIntPair$$ExternalSyntheticOutline0.m6m(sb, strPresence2, ", authUser=", strPresence3, ", cookie=");
            IntIntPair$$ExternalSyntheticOutline0.m6m(sb, strPresence4, ", sapisid=", strPresence5, ", useLoginForBrowse=");
            Fragment$5$$ExternalSyntheticOutline0.m(sb, this.useLoginForBrowse, ", regionOverrideActive=", this.regionOverrideActive, ", generation=");
            return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.generation, ")");
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class VisitorDataFlight {
        public final CompletableDeferredImpl result;
        public final SessionSnapshot sessionIdentity;

        public VisitorDataFlight(SessionSnapshot sessionSnapshot, CompletableDeferredImpl completableDeferredImpl) {
            this.sessionIdentity = sessionSnapshot;
            this.result = completableDeferredImpl;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof VisitorDataFlight) {
                VisitorDataFlight visitorDataFlight = (VisitorDataFlight) obj;
                return this.sessionIdentity.equals(visitorDataFlight.sessionIdentity) && this.result == visitorDataFlight.result;
            }
            return false;
        }

        public final int hashCode() {
            return this.result.hashCode() + (this.sessionIdentity.hashCode() * 31);
        }

        public final String toString() {
            return "VisitorDataFlight(sessionIdentity=" + this.sessionIdentity + ", result=" + this.result + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.InnerTube$executeRequest$1, reason: invalid class name and case insensitive filesystem */
    public final class C00831 extends ContinuationImpl {
        public double D$0;
        public byte I$0;
        public int I$1;
        public int I$2;
        public short J$0;
        public long J$1;
        public String L$0;
        public Function1 L$1;
        public HttpResponse L$2;
        public Long L$3;
        public boolean Z$0;
        public boolean Z$1;
        public int label;
        public /* synthetic */ Object result;

        public C00831(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTube.this.executeRequest(null, false, false, 0, 0L, 0.0d, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.InnerTube$fetchFreshVisitorData$2, reason: invalid class name */
    public final class AnonymousClass2 extends ContinuationImpl {
        public SessionSnapshot L$0;
        public MutexImpl L$1;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass2(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTube.this.fetchFreshVisitorData(null, false, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.InnerTube$fetchFreshVisitorDataNetwork$1, reason: invalid class name and case insensitive filesystem */
    public final class C00841 extends ContinuationImpl {
        public long J$0;
        public SessionSnapshot L$0;
        public String L$1;
        public InnerTube L$2;
        public int label;
        public /* synthetic */ Object result;

        public C00841(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTube.this.fetchFreshVisitorDataNetwork(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.InnerTube$fetchHomepageVisitorData$1, reason: invalid class name and case insensitive filesystem */
    public final class C00851 extends ContinuationImpl {
        public Regex L$2;
        public int label;
        public /* synthetic */ Object result;

        public C00851(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTube.this.fetchHomepageVisitorData(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.InnerTube$mediaContentLength$1, reason: invalid class name and case insensitive filesystem */
    public final class C00861 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C00861(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTube.this.mediaContentLength(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.InnerTube$setPlaylistThumbnail$1, reason: invalid class name and case insensitive filesystem */
    public final class C00871 extends ContinuationImpl {
        public YouTubeClient L$0;
        public String L$1;
        public byte[] L$2;
        public SessionSnapshot L$3;
        public HttpResponse L$4;
        public String L$5;
        public HttpResponse L$6;
        public int label;
        public /* synthetic */ Object result;

        public C00871(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTube.this.setPlaylistThumbnail(null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.innertubex.InnerTube$withSessionBoundRequest$1, reason: invalid class name and case insensitive filesystem */
    public final class C00881 extends ContinuationImpl {
        public SessionBoundRequest L$3;
        public int label;
        public /* synthetic */ Object result;

        public C00881(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerTube.this.withSessionBoundRequest(null, null, this);
        }
    }

    static {
        Locale locale = Locale.ROOT;
        String lowerCase = HttpHeaders.Accept.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = HttpHeaders.AcceptLanguage.toLowerCase(locale);
        lowerCase2.getClass();
        String lowerCase3 = HttpHeaders.Range.toLowerCase(locale);
        lowerCase3.getClass();
        String lowerCase4 = HttpHeaders.UserAgent.toLowerCase(locale);
        lowerCase4.getClass();
        MEDIA_REQUEST_HEADERS = ArraysKt.toSet(new String[]{lowerCase, lowerCase2, lowerCase3, lowerCase4});
        VISITOR_DATA_REGEX = new Regex("\"(?:VISITOR_DATA|visitorData)\"\\s*:\\s*\"([^\"]+)\"");
    }

    public InnerTube(HttpClient httpClient) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, null);
        httpClient.getClass();
        this.httpClient = httpClient;
        this.retryDelay = anonymousClass1;
        this.logger = InnerTubeLogger$Companion.NONE;
        Locale locale = Locale.getDefault();
        locale.getClass();
        String country = locale.getCountry();
        country.getClass();
        Locale locale2 = Locale.ROOT;
        locale2.getClass();
        String upperCase = country.toUpperCase(locale2);
        upperCase.getClass();
        String languageTag = locale.toLanguageTag();
        languageTag.getClass();
        AtomicReference atomicReference = new AtomicReference(new SessionSnapshot(new YouTubeLocale(upperCase, languageTag), null, null, "0", null, null, false, false, 0L));
        this.session = atomicReference;
        this.mutableSessionFlow = StateFlowKt.MutableStateFlow(atomicReference.get());
        this.visitorDataFetchMutex = new MutexImpl();
        this.visitorDataScope = AwaitKt.CoroutineScope(StringsKt__IndentKt.plus(AwaitKt.SupervisorJob$default(), Dispatchers.Default));
        this.sessionBoundRequests = new AtomicReference(EmptyList.INSTANCE);
    }

    public static /* synthetic */ Object executeRequest$default(InnerTube innerTube, String str, Function1 function1, Continuation continuation, int i) {
        return innerTube.executeRequest(str, (i & 2) != 0, (i & 4) != 0, 3, 500L, 2.0d, function1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String parseServiceWorkerVisitorData(String str) {
        Object failure;
        try {
            String contentOrNull = JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(JsonElementKt.getJsonArray(JsonElementKt.getJsonArray(JsonElementKt.getJsonArray(JsonElementKt.getJsonArray(JsonElementKt.getJsonArray(Json.Default.parseToJsonElement(StringsKt.trimStart(StringsKt.substringAfter('\n', str, str)).toString())).get(0)).get(2)).get(0)).get(0)).get(13)));
            if (contentOrNull != null) {
                boolean zIsBlank = StringsKt.isBlank(contentOrNull);
                failure = contentOrNull;
                if (zIsBlank) {
                    failure = null;
                }
            }
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        return (String) (failure instanceof Result.Failure ? null : failure);
    }

    public static String resolveSapisidValue(String str) {
        Map linkedHashMap;
        String string;
        String string2;
        if (str != null) {
            List listSplit$default = StringsKt.split$default(HexFormatKt.sanitizeCookieString(str), new String[]{";"}, 0, 6);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.trim((String) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            int iMapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            linkedHashMap = new LinkedHashMap(iMapCapacity);
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                List listSplit$default2 = StringsKt.split$default((String) obj2, new String[]{"="}, 2, 2);
                String str2 = (String) CollectionsKt.getOrNull(0, listSplit$default2);
                String str3 = "";
                if (str2 == null || (string = StringsKt.trim(str2).toString()) == null) {
                    string = "";
                }
                String string3 = StringsKt.trim(StringsKt.removePrefix(StringsKt.removePrefix(string, "Cookie:"), "cookie:")).toString();
                String str4 = (String) CollectionsKt.getOrNull(1, listSplit$default2);
                if (str4 != null && (string2 = StringsKt.trim(str4).toString()) != null) {
                    str3 = string2;
                }
                linkedHashMap.put(string3, str3);
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            linkedHashMap = EmptyMap.INSTANCE;
        }
        String str5 = (String) linkedHashMap.get("SAPISID");
        if (str5 != null) {
            return str5;
        }
        String str6 = (String) linkedHashMap.get("__Secure-3PAPISID");
        return str6 == null ? (String) linkedHashMap.get("__Secure-1PAPISID") : str6;
    }

    public static String sanitizeAuthUser(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        return StringsKt.isBlank(string) ? "0" : string;
    }

    public static Url validatedMediaUrl(String str) {
        Url Url = URLUtilsKt.Url(str);
        if (Intrinsics.areEqual(Url.getProtocol().getName(), "https") && Url.getPort() == 443 && ((Intrinsics.areEqual(Url.getHost(), "googlevideo.com") || StringsKt__StringsJVMKt.endsWith(Url.getHost(), ".googlevideo.com", false)) && Intrinsics.areEqual(Url.getEncodedPath(), "/videoplayback") && Url.getUser() == null && Url.getPassword() == null)) {
            return Url;
        }
        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Media URL must use an approved Google Video HTTPS endpoint");
        return null;
    }

    public static void ytClient(HttpRequestBuilder httpRequestBuilder, final YouTubeClient youTubeClient, final SessionSnapshot sessionSnapshot, final boolean z, final String str, final boolean z2) {
        Triple triple;
        String strRemovePrefix = StringsKt.removePrefix(URLBuilderKt.getEncodedPath(httpRequestBuilder.getUrl()), "/");
        if (strRemovePrefix.equals("player") && youTubeClient.useMusicPlayerEndpoint) {
            triple = new Triple("https://music.youtube.com/youtubei/v1", "https://music.youtube.com", "https://music.youtube.com/");
        } else {
            String str2 = youTubeClient.clientName;
            triple = Intrinsics.areEqual(str2, "WEB_REMIX") ? new Triple("https://music.youtube.com/youtubei/v1", "https://music.youtube.com", "https://music.youtube.com/") : Intrinsics.areEqual(str2, "WEB_CREATOR") ? new Triple("https://studio.youtube.com/youtubei/v1", "https://studio.youtube.com", "https://studio.youtube.com/") : Intrinsics.areEqual(str2, "MWEB") ? new Triple("https://m.youtube.com/youtubei/v1", "https://m.youtube.com", "https://m.youtube.com/") : new Triple("https://www.youtube.com/youtubei/v1", "https://www.youtube.com", "https://www.youtube.com/");
        }
        String str3 = (String) triple.first;
        final String str4 = (String) triple.second;
        String str5 = (String) triple.third;
        if (youTubeClient.isEmbedded) {
            str5 = "https://www.reddit.com/";
        }
        final String str6 = str5;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
        HttpRequestKt.headers(httpRequestBuilder, new Function1() { // from class: com.metrolist.innertubex.InnerTube$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws NoSuchAlgorithmException {
                HeadersBuilder headersBuilder = (HeadersBuilder) obj;
                headersBuilder.getClass();
                headersBuilder.append("X-Goog-Api-Format-Version", "1");
                YouTubeClient youTubeClient2 = youTubeClient;
                String str7 = youTubeClient2.clientId;
                boolean z3 = youTubeClient2.loginSupported;
                headersBuilder.append("X-YouTube-Client-Name", str7);
                headersBuilder.append("X-YouTube-Client-Version", youTubeClient2.clientVersion);
                String str8 = str4;
                headersBuilder.append(HttpHeaders.Origin, str8);
                headersBuilder.append("X-Origin", str8);
                headersBuilder.append(HttpHeaders.Referrer, str6);
                InnerTube.SessionSnapshot sessionSnapshot2 = sessionSnapshot;
                YouTubeLocale youTubeLocale = sessionSnapshot2.locale;
                String str9 = sessionSnapshot2.cookie;
                headersBuilder.append(HttpHeaders.AcceptLanguage, youTubeLocale.acceptLanguageHeader$com_github_MetrolistGroup_innertubex());
                String str10 = str;
                if (str10 != null) {
                    headersBuilder.append("X-Goog-Visitor-Id", str10);
                }
                if (z3 && z2) {
                    YouTubeLocale youTubeLocale2 = sessionSnapshot2.locale;
                    headersBuilder.append(HttpHeaders.Cookie, UuidKt.injectPrefCookie(str9, youTubeLocale2.hl, youTubeLocale2.gl));
                }
                if (z && z3 && str9 != null && !StringsKt.isBlank(str9)) {
                    headersBuilder.append("X-Goog-AuthUser", sessionSnapshot2.authUser);
                    String str11 = sessionSnapshot2.sapisid;
                    if (str11 != null && !StringsKt.isBlank(str11)) {
                        long epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds() / 1000;
                        String strSha1 = CharsKt.sha1(epochMilliseconds + ServerSentEventKt.SPACE + str11 + ServerSentEventKt.SPACE + str8);
                        StringBuilder sb = new StringBuilder("SAPISIDHASH ");
                        sb.append(epochMilliseconds);
                        sb.append("_");
                        sb.append(strSha1);
                        headersBuilder.append(HttpHeaders.Authorization, sb.toString());
                    }
                }
                return Unit.INSTANCE;
            }
        });
        HttpRequestKt.url(httpRequestBuilder, str3 + "/" + strRemovePrefix);
        UtilsKt.parameter(httpRequestBuilder, "prettyPrint", Boolean.FALSE);
        HttpMessagePropertiesKt.userAgent(httpRequestBuilder, youTubeClient.userAgent);
    }

    public static void ytClient$default(InnerTube innerTube, HttpRequestBuilder httpRequestBuilder, YouTubeClient youTubeClient, SessionSnapshot sessionSnapshot, boolean z, String str, boolean z2, int i) {
        if ((i & 8) != 0) {
            str = sessionSnapshot.visitorData;
        }
        String str2 = str;
        if ((i & 16) != 0) {
            z2 = true;
        }
        innerTube.getClass();
        ytClient(httpRequestBuilder, youTubeClient, sessionSnapshot, z, str2, z2);
    }

    public final Object executeMutation(String str, SessionSnapshot sessionSnapshot, Function2 function2, ContinuationImpl continuationImpl) {
        return withSessionBoundRequest(sessionSnapshot, new FileWriteScope$writeData$2(this, str, function2, sessionSnapshot, null), continuationImpl);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:324|(2:265|(1:(1:(1:(1:(2:15|325)(2:16|17))(5:18|314|19|20|326))(48:24|310|25|26|255|90|91|282|92|93|286|94|(3:302|96|97)(1:100)|306|101|102|312|103|104|272|105|106|278|107|(2:268|109)(1:114)|110|276|115|116|292|117|118|119|322|120|121|308|122|123|259|124|125|266|126|127|(2:130|131)|129|327))(10:29|30|31|32|294|205|206|316|207|208))(22:35|36|37|300|45|46|(17:274|48|(0)(16:52|53|284|54|55|(0)|304|67|280|68|69|(1:76)(1:75)|(4:81|(1:185)(6:175|296|176|177|320|178)|(3:257|187|(17:192|193|251|194|195|253|196|197|270|198|199|288|200|201|(8:204|32|294|205|206|316|207|208)|129|327)(1:191))|225)(11:298|82|83|318|84|85|263|86|(45:89|255|90|91|282|92|93|286|94|(0)(0)|306|101|102|312|103|104|272|105|106|278|107|(0)(0)|110|276|115|116|292|117|118|119|322|120|121|308|122|123|259|124|125|266|126|127|(0)|129|327)|43|242)|113|237|(2:245|246)(2:240|(1:328)(2:243|244)))|60|304|67|280|68|69|(2:71|72)|76|(0)|81|(0)|185|(0)|225)|66|60|304|67|280|68|69|(0)|76|(0)|81|(0)|185|(0)|225))(1:38)|261|39|40|290|41|(20:44|300|45|46|(0)|66|60|304|67|280|68|69|(0)|76|(0)|81|(0)|185|(0)|225)|43|242) */
    /* JADX WARN: Can't wrap try/catch for region: R(11:(1:298)|82|83|318|84|85|263|86|(45:89|255|90|91|282|92|93|286|94|(0)(0)|306|101|102|312|103|104|272|105|106|278|107|(0)(0)|110|276|115|116|292|117|118|119|322|120|121|308|122|123|259|124|125|266|126|127|(0)|129|327)|43|242) */
    /* JADX WARN: Can't wrap try/catch for region: R(11:298|82|83|318|84|85|263|86|(45:89|255|90|91|282|92|93|286|94|(0)(0)|306|101|102|312|103|104|272|105|106|278|107|(0)(0)|110|276|115|116|292|117|118|119|322|120|121|308|122|123|259|124|125|266|126|127|(0)|129|327)|43|242) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:52|53|284|54|55|(0)|304|67|280|68|69|(1:76)(1:75)|(4:81|(1:185)(6:175|296|176|177|320|178)|(3:257|187|(17:192|193|251|194|195|253|196|197|270|198|199|288|200|201|(8:204|32|294|205|206|316|207|208)|129|327)(1:191))|225)(11:298|82|83|318|84|85|263|86|(45:89|255|90|91|282|92|93|286|94|(0)(0)|306|101|102|312|103|104|272|105|106|278|107|(0)(0)|110|276|115|116|292|117|118|119|322|120|121|308|122|123|259|124|125|266|126|127|(0)|129|327)|43|242)|113|237|(2:245|246)(2:240|(1:328)(2:243|244))) */
    /* JADX WARN: Can't wrap try/catch for region: R(22:35|36|37|(1:300)|45|46|(17:274|48|(0)(16:52|53|284|54|55|(0)|304|67|280|68|69|(1:76)(1:75)|(4:81|(1:185)(6:175|296|176|177|320|178)|(3:257|187|(17:192|193|251|194|195|253|196|197|270|198|199|288|200|201|(8:204|32|294|205|206|316|207|208)|129|327)(1:191))|225)(11:298|82|83|318|84|85|263|86|(45:89|255|90|91|282|92|93|286|94|(0)(0)|306|101|102|312|103|104|272|105|106|278|107|(0)(0)|110|276|115|116|292|117|118|119|322|120|121|308|122|123|259|124|125|266|126|127|(0)|129|327)|43|242)|113|237|(2:245|246)(2:240|(1:328)(2:243|244)))|60|304|67|280|68|69|(2:71|72)|76|(0)|81|(0)|185|(0)|225)|66|60|304|67|280|68|69|(0)|76|(0)|81|(0)|185|(0)|225) */
    /* JADX WARN: Can't wrap try/catch for region: R(22:35|36|37|300|45|46|(17:274|48|(0)(16:52|53|284|54|55|(0)|304|67|280|68|69|(1:76)(1:75)|(4:81|(1:185)(6:175|296|176|177|320|178)|(3:257|187|(17:192|193|251|194|195|253|196|197|270|198|199|288|200|201|(8:204|32|294|205|206|316|207|208)|129|327)(1:191))|225)(11:298|82|83|318|84|85|263|86|(45:89|255|90|91|282|92|93|286|94|(0)(0)|306|101|102|312|103|104|272|105|106|278|107|(0)(0)|110|276|115|116|292|117|118|119|322|120|121|308|122|123|259|124|125|266|126|127|(0)|129|327)|43|242)|113|237|(2:245|246)(2:240|(1:328)(2:243|244)))|60|304|67|280|68|69|(2:71|72)|76|(0)|81|(0)|185|(0)|225)|66|60|304|67|280|68|69|(0)|76|(0)|81|(0)|185|(0)|225) */
    /* JADX WARN: Can't wrap try/catch for region: R(46:24|(3:310|25|26)|255|90|91|282|92|93|286|94|(3:302|96|97)(1:100)|306|101|102|312|103|104|272|105|106|278|107|(2:268|109)(1:114)|110|276|115|116|292|117|118|119|322|120|121|308|122|123|259|124|125|266|126|127|(2:130|131)|129|327) */
    /* JADX WARN: Can't wrap try/catch for region: R(48:24|310|25|26|255|90|91|282|92|93|286|94|(3:302|96|97)(1:100)|306|101|102|312|103|104|272|105|106|278|107|(2:268|109)(1:114)|110|276|115|116|292|117|118|119|322|120|121|308|122|123|259|124|125|266|126|127|(2:130|131)|129|327) */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x041b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x041c, code lost:
    
        r2 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x041e, code lost:
    
        r22 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0420, code lost:
    
        r8 = r9;
        r9 = r10;
        r10 = r11;
        r1 = r13;
        r30 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x042a, code lost:
    
        r12 = r3;
        r3 = r7;
        r4 = r21;
        r7 = r36;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0434, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0435, code lost:
    
        r36 = r1;
        r2 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x043c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x043d, code lost:
    
        r36 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0441, code lost:
    
        r2 = r28;
        r8 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0445, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0446, code lost:
    
        r36 = r1;
        r26 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x044a, code lost:
    
        r3 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x044f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0450, code lost:
    
        r36 = r3;
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0455, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0456, code lost:
    
        r36 = r3;
        r21 = r4;
        r1 = r22;
        r3 = r24;
        r2 = r28;
        r8 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0462, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0463, code lost:
    
        r18 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0466, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0467, code lost:
    
        r5 = r36;
        r23 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x046b, code lost:
    
        r36 = r3;
        r13 = r21;
        r2 = r28;
        r8 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0474, code lost:
    
        r21 = r4;
        r3 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0479, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x047a, code lost:
    
        r5 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x047d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x047e, code lost:
    
        r2 = r5;
        r13 = r21;
        r8 = 4;
        r5 = r36;
        r36 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0489, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x048a, code lost:
    
        r26 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x048d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x048e, code lost:
    
        r26 = r1;
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0491, code lost:
    
        r13 = r21;
        r5 = r36;
        r36 = r3;
        r21 = r4;
        r3 = r24;
        r8 = r9;
        r10 = r11;
        r1 = r13;
        r30 = r26;
        r9 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x04b1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x04b2, code lost:
    
        r28 = r5;
        r5 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x04ba, code lost:
    
        r7 = r6;
        r6 = r3;
        r3 = r7;
        r30 = r40;
        r7 = r2;
        r1 = r21;
        r2 = r28;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x04c6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x04c7, code lost:
    
        r28 = r5;
        r40 = r12;
        r5 = r36;
        r12 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x05be, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x05bf, code lost:
    
        r24 = r37;
        r12 = r40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x05c3, code lost:
    
        r7 = r2;
        r38 = r3;
        r2 = r5;
        r1 = r21;
        r5 = r36;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x05ce, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x05cf, code lost:
    
        r24 = r37;
        r12 = r40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x05d8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x05d9, code lost:
    
        r19 = r2;
        r2 = r5;
        r1 = r21;
        r5 = r36;
        r20 = r14;
        r14 = r4;
        r4 = r20;
        r30 = r6;
        r6 = r19;
        r7 = r37;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x05f2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x05f3, code lost:
    
        r37 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x028d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x028e, code lost:
    
        r1 = r6;
        r6 = r3;
        r3 = r1;
        r12 = r37;
        r30 = r40;
        r7 = r2;
        r2 = r5;
        r1 = r21;
        r9 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:174:0x04da, B:185:0x0520], limit reached: 325 */
    /* JADX WARN: Path cross not found for [B:185:0x0520, B:174:0x04da], limit reached: 325 */
    /* JADX WARN: Path cross not found for [B:274:0x0257, B:66:0x02a7], limit reached: 325 */
    /* JADX WARN: Path cross not found for [B:66:0x02a7, B:274:0x0257], limit reached: 325 */
    /* JADX WARN: Path cross not found for [B:71:0x02bf, B:76:0x02cf], limit reached: 325 */
    /* JADX WARN: Path cross not found for [B:76:0x02cf, B:71:0x02bf], limit reached: 325 */
    /* JADX WARN: Path cross not found for [B:78:0x02d2, B:81:0x02d8], limit reached: 325 */
    /* JADX WARN: Path cross not found for [B:81:0x02d8, B:78:0x02d2], limit reached: 325 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04da A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05fa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0528 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0393 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0257 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0333 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02bf A[Catch: Exception -> 0x028d, InnerTubeHttpException -> 0x06bf, CancellationException -> 0x06c1, TRY_ENTER, TRY_LEAVE, TryCatch #18 {Exception -> 0x028d, blocks: (B:54:0x0275, B:71:0x02bf), top: B:284:0x0275 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r0v109, types: [int, short] */
    /* JADX WARN: Type inference failed for: r0v72, types: [int, short] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r12v45, types: [int, short] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v93, types: [io.ktor.client.statement.HttpResponse, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v20, types: [int, short] */
    /* JADX WARN: Type inference failed for: r39v1 */
    /* JADX WARN: Type inference failed for: r39v6 */
    /* JADX WARN: Type inference failed for: r39v7 */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v18, types: [byte] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r7v32, types: [int, short] */
    /* JADX WARN: Type inference failed for: r9v14, types: [int] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v52 */
    /* JADX WARN: Type inference failed for: r9v53 */
    /* JADX WARN: Type inference failed for: r9v54 */
    /* JADX WARN: Type inference failed for: r9v55 */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r9v57 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object executeRequest(String str, boolean z, boolean z2, int i, long j, double d, Function1 function1, Continuation continuation) throws Exception {
        C00831 c00831;
        String str2;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0;
        Function2 function2;
        String str3;
        double d2;
        String str4;
        ?? r39;
        long j2;
        C00831 c008312;
        CoroutineSingletons coroutineSingletons;
        String str5;
        long j3;
        boolean z3;
        long j4;
        boolean z4;
        Function1 function12;
        DurationUnit durationUnit;
        double d3;
        int i2;
        String str6;
        boolean z5;
        String str7;
        Object objInvoke;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline02;
        boolean z6;
        long j5;
        Object obj;
        HttpResponse httpResponse;
        boolean z7;
        long j6;
        int i3;
        ?? r9;
        boolean z8;
        Object obj2;
        long j7;
        int i4;
        int i5;
        Long l;
        C00831 c008313;
        String str8;
        double d4;
        long j8;
        ?? r4;
        Function1 function13;
        int i6;
        boolean z9;
        double d5;
        String str9;
        boolean z10;
        int i7;
        int i8;
        double d6;
        long jLongValue;
        long jLongValue2;
        Object objInvoke2;
        double d7;
        Long longOrNull;
        Long l2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        if (continuation instanceof C00831) {
            c00831 = (C00831) continuation;
            int i14 = c00831.label;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c00831.label = i14 - Integer.MIN_VALUE;
            } else {
                c00831 = new C00831(continuation);
            }
        }
        ?? r1 = c00831.result;
        int i15 = c00831.label;
        DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline03 = this.logger;
        Function2 function22 = this.retryDelay;
        byte b = 2;
        ?? r10 = 1;
        Object obj3 = null;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i15 != 0) {
                try {
                } catch (Exception e) {
                    e = e;
                    str2 = r1;
                    pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline03;
                    function2 = function22;
                    str3 = "ms";
                    d2 = 2.0E-323d;
                    str4 = str;
                    j2 = i15;
                    r39 = i;
                }
                if (i15 == 1) {
                    durationUnit = durationUnit2;
                    int i16 = c00831.I$1;
                    long j9 = c00831.J$1;
                    d3 = c00831.D$0;
                    long j10 = c00831.J$0;
                    b = c00831.I$0;
                    boolean z11 = c00831.Z$1;
                    boolean z12 = c00831.Z$0;
                    Function1 function14 = c00831.L$1;
                    String str10 = c00831.L$0;
                    ResultKt.throwOnFailure(r1);
                    function2 = function22;
                    str3 = "ms";
                    i2 = i16;
                    c008312 = c00831;
                    str6 = "InnerTube";
                    z5 = z11;
                    str7 = str10;
                    objInvoke = r1;
                    pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline03;
                    z6 = z12;
                    function12 = function14;
                    j5 = j9;
                    j4 = j10;
                    try {
                    } catch (Exception e2) {
                        e = e2;
                        j6 = j5;
                    }
                    httpResponse = (HttpResponse) objInvoke;
                    if (httpResponse.getStatus().getValue() == 429) {
                        try {
                        } catch (Exception e3) {
                            e = e3;
                            d7 = d3;
                        }
                        String str11 = httpResponse.getHeaders().get(HttpHeaders.RetryAfter);
                        if (str11 != null && (longOrNull = StringsKt__StringsJVMKt.toLongOrNull(10, str11)) != null) {
                            d7 = d3;
                            l2 = new Long(longOrNull.longValue() * 1000);
                            long jLongValue3 = l2.longValue();
                            if (0 > jLongValue3 || jLongValue3 >= 5001) {
                            }
                            i9 = (TRANSIENT_STATUS_CODES.contains(new Integer(httpResponse.getStatus().getValue())) || (httpResponse.getStatus().getValue() == 429 && l2 == null)) ? 0 : 1;
                            if (!z6 && i9 != 0 && (i2 == true ? 1 : 0) + 1 < b) {
                                try {
                                } catch (Exception e4) {
                                    e = e4;
                                    j3 = j5;
                                }
                                c008312.L$0 = str7;
                                c008312.L$1 = function12;
                                c008312.L$2 = httpResponse;
                                c008312.L$3 = l2;
                                c008312.Z$0 = z6;
                                c008312.Z$1 = z5;
                                c008312.I$0 = b;
                                c008312.J$0 = (int) j4;
                                double d8 = d7;
                                c008312.D$0 = d8;
                                d7 = d8;
                                j3 = j5;
                                c008312.J$1 = j3;
                                c008312.I$1 = i2 == true ? 1 : 0;
                                c008312.I$2 = i9;
                                l = l2;
                                c008312.label = 3;
                                Object objBodyAsChannel = HttpResponseKt.bodyAsChannel(httpResponse, c008312);
                                if (objBodyAsChannel != coroutineSingletons2) {
                                    obj2 = objBodyAsChannel;
                                    j7 = j3;
                                    j8 = j4;
                                    i4 = i2 == true ? 1 : 0;
                                    c008313 = c008312;
                                    i5 = i9;
                                    z8 = z5;
                                    z3 = z6;
                                    str8 = str7;
                                    d4 = d7;
                                    ByteReadChannel byteReadChannel = (ByteReadChannel) obj2;
                                    i8 = i4;
                                    byteReadChannel.cancel(null);
                                    int i17 = i8 + 1;
                                    int value = httpResponse.getStatus().getValue();
                                    if (l == null) {
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str8);
                                    CoroutineSingletons coroutineSingletons3 = coroutineSingletons2;
                                    sb.append(" returned HTTP ");
                                    sb.append(value);
                                    sb.append(" on attempt ");
                                    sb.append(i17);
                                    sb.append("/");
                                    sb.append((int) b);
                                    sb.append(", retrying in ");
                                    sb.append(jLongValue);
                                    String str12 = str3;
                                    sb.append(str12);
                                    String string = sb.toString();
                                    str5 = str6;
                                    str3 = str12;
                                    PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline04 = pathKt$$ExternalSyntheticBUOutline02;
                                    EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline04, str5, string, null, 12);
                                    Path.Companion companion = Duration.Companion;
                                    if (l == null) {
                                    }
                                    DurationUnit durationUnit3 = durationUnit;
                                    durationUnit = durationUnit3;
                                    Duration duration = new Duration(InstantKt.toDuration(jLongValue2, durationUnit3));
                                    c008313.L$0 = str8;
                                    c008313.L$1 = function12;
                                    c008313.L$2 = null;
                                    c008313.L$3 = null;
                                    c008313.Z$0 = z3;
                                    c008313.Z$1 = z8;
                                    c008313.I$0 = b;
                                    c008313.J$0 = (int) j8;
                                    String str13 = str8;
                                    Function1 function15 = function12;
                                    double d9 = d6;
                                    c008313.D$0 = d9;
                                    d6 = d9;
                                    long j11 = j7;
                                    c008313.J$1 = j11;
                                    c008313.I$1 = i17;
                                    c008313.I$2 = i5;
                                    char c = 4;
                                    c008313.label = 4;
                                    String str14 = str13;
                                    Function2 function23 = function2;
                                    objInvoke2 = function23.invoke(duration, c008313);
                                    coroutineSingletons = coroutineSingletons3;
                                    if (objInvoke2 != coroutineSingletons) {
                                    }
                                    return coroutineSingletons;
                                }
                                return coroutineSingletons2;
                            }
                            j3 = j5;
                            CoroutineSingletons coroutineSingletons4 = coroutineSingletons2;
                            pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline02;
                            str5 = str6;
                            if (i2 > 0 || i9 != 0) {
                                i10 = i9;
                                i11 = i2 == true ? 1 : 0;
                                j6 = j3;
                            } else {
                                i10 = i9;
                                int i18 = (i2 == true ? 1 : 0) + 1;
                                int i19 = i2 == true ? 1 : 0;
                                try {
                                } catch (Exception e5) {
                                    e = e5;
                                    boolean z13 = z5;
                                    z3 = z6;
                                    z4 = z13;
                                    i13 = i19;
                                    d2 = d7;
                                    str2 = str7;
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(str7);
                                j6 = j3;
                                try {
                                } catch (Exception e6) {
                                    e = e6;
                                    boolean z14 = z5;
                                    z3 = z6;
                                    z4 = z14;
                                    i13 = i19;
                                    d2 = d7;
                                    str2 = str7;
                                    j3 = j6;
                                    coroutineSingletons = coroutineSingletons4;
                                    i7 = i13;
                                    r9 = i7;
                                    i6 = r9 + 1;
                                    if (z3) {
                                    }
                                    EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str5, str2 + " failed after " + i6 + " attempts (" + UuidKt.logType(e) + ")", null, 12);
                                    throw e;
                                }
                                sb2.append(" succeeded on retry ");
                                sb2.append(i18);
                                sb2.append("/");
                                sb2.append((int) b);
                                EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str5, sb2.toString(), null, 12);
                                i11 = i19;
                            }
                            if (z5) {
                                try {
                                } catch (Exception e7) {
                                    e = e7;
                                    i12 = i11;
                                    d3 = d7;
                                }
                                int value2 = httpResponse.getStatus().getValue();
                                if (200 > value2 || value2 >= 300) {
                                    c008312.L$0 = str7;
                                    c008312.L$1 = function12;
                                    c008312.L$2 = httpResponse;
                                    c008312.L$3 = null;
                                    c008312.Z$0 = z6;
                                    c008312.Z$1 = z5;
                                    c008312.I$0 = b;
                                    c008312.J$0 = (int) j4;
                                    d3 = d7;
                                    try {
                                    } catch (Exception e8) {
                                        e = e8;
                                        i12 = i11;
                                        str2 = str7;
                                        z7 = z6;
                                        coroutineSingletons = coroutineSingletons4;
                                        int i20 = i12;
                                        z4 = z5;
                                        d2 = d3;
                                        j3 = j6;
                                        z3 = z7;
                                        r9 = i20;
                                        i6 = r9 + 1;
                                        if (z3) {
                                        }
                                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str5, str2 + " failed after " + i6 + " attempts (" + UuidKt.logType(e) + ")", null, 12);
                                        throw e;
                                    }
                                    c008312.D$0 = d3;
                                    str2 = str7;
                                    z7 = z6;
                                    long j12 = j6;
                                    try {
                                    } catch (Exception e9) {
                                        e = e9;
                                        i12 = i11;
                                    }
                                    c008312.J$1 = j12;
                                    i12 = i11;
                                    try {
                                    } catch (Exception e10) {
                                        e = e10;
                                        j6 = j12;
                                        coroutineSingletons = coroutineSingletons4;
                                        int i202 = i12;
                                        z4 = z5;
                                        d2 = d3;
                                        j3 = j6;
                                        z3 = z7;
                                        r9 = i202;
                                        i6 = r9 + 1;
                                        if (z3) {
                                        }
                                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str5, str2 + " failed after " + i6 + " attempts (" + UuidKt.logType(e) + ")", null, 12);
                                        throw e;
                                    }
                                    c008312.I$1 = i12 == true ? 1 : 0;
                                    j6 = j12;
                                    try {
                                    } catch (Exception e11) {
                                        e = e11;
                                        coroutineSingletons = coroutineSingletons4;
                                        int i2022 = i12;
                                        z4 = z5;
                                        d2 = d3;
                                        j3 = j6;
                                        z3 = z7;
                                        r9 = i2022;
                                        i6 = r9 + 1;
                                        if (z3) {
                                        }
                                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str5, str2 + " failed after " + i6 + " attempts (" + UuidKt.logType(e) + ")", null, 12);
                                        throw e;
                                    }
                                    c008312.I$2 = i10;
                                    c008312.label = 2;
                                    Object objBodyAsChannel2 = HttpResponseKt.bodyAsChannel(httpResponse, c008312);
                                    coroutineSingletons = coroutineSingletons4;
                                    if (objBodyAsChannel2 != coroutineSingletons) {
                                        obj = objBodyAsChannel2;
                                        i3 = i12;
                                        HttpResponse httpResponse2 = httpResponse;
                                        boolean z15 = z7;
                                        z10 = z15;
                                        ((ByteReadChannel) obj).cancel(null);
                                        throw new InnerTubeHttpException(str2, httpResponse2.getStatus());
                                    }
                                    return coroutineSingletons;
                                }
                            }
                            return httpResponse;
                            r9 = i7;
                            i6 = r9 + 1;
                            if (z3 || i6 >= b) {
                                EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str5, str2 + " failed after " + i6 + " attempts (" + UuidKt.logType(e) + ")", null, 12);
                                throw e;
                            }
                            String strLogType = UuidKt.logType(e);
                            CoroutineSingletons coroutineSingletons5 = coroutineSingletons;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(str2);
                            long j13 = j4;
                            sb3.append(" failed on attempt ");
                            sb3.append(i6);
                            sb3.append("/");
                            sb3.append((int) b);
                            sb3.append(" (");
                            sb3.append(strLogType);
                            sb3.append("), retrying in ");
                            String str15 = str3;
                            EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str5, IntIntPair$$ExternalSyntheticOutline0.m(sb3, j3, str15), null, 12);
                            Path.Companion companion2 = Duration.Companion;
                            DurationUnit durationUnit4 = durationUnit;
                            PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline05 = pathKt$$ExternalSyntheticBUOutline0;
                            Duration duration2 = new Duration(InstantKt.toDuration(j3, durationUnit4));
                            c008312.L$0 = str2;
                            c008312.L$1 = function12;
                            c008312.L$2 = null;
                            c008312.L$3 = null;
                            c008312.Z$0 = z3;
                            c008312.Z$1 = z4;
                            c008312.I$0 = b;
                            c008312.J$0 = (int) j13;
                            double d10 = d2;
                            c008312.D$0 = d10;
                            c008312.J$1 = j3;
                            c008312.I$1 = i6;
                            c008312.label = 5;
                            Function2 function24 = function2;
                            if (function24.invoke(duration2, c008312) == coroutineSingletons5) {
                                return coroutineSingletons5;
                            }
                            byte b2 = b;
                            function13 = function12;
                            r4 = b2;
                            j3 = (long) (j3 * d10);
                            str6 = str5;
                            pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline05;
                            durationUnit = durationUnit4;
                            obj3 = null;
                            coroutineSingletons2 = coroutineSingletons5;
                            str9 = str2;
                            function2 = function24;
                            z9 = z3;
                            str3 = str15;
                            d5 = d10;
                            j4 = j13;
                        }
                        l2 = null;
                        if (TRANSIENT_STATUS_CODES.contains(new Integer(httpResponse.getStatus().getValue()))) {
                        }
                        if (!z6) {
                        }
                        j3 = j5;
                        CoroutineSingletons coroutineSingletons42 = coroutineSingletons2;
                        pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline02;
                        str5 = str6;
                        if (i2 > 0) {
                        }
                        i10 = i9;
                        i11 = i2 == true ? 1 : 0;
                        j6 = j3;
                        if (z5) {
                        }
                        return httpResponse;
                    }
                    d7 = d3;
                    l2 = null;
                    if (TRANSIENT_STATUS_CODES.contains(new Integer(httpResponse.getStatus().getValue()))) {
                    }
                    if (!z6) {
                    }
                    j3 = j5;
                    CoroutineSingletons coroutineSingletons422 = coroutineSingletons2;
                    pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline02;
                    str5 = str6;
                    if (i2 > 0) {
                    }
                    i10 = i9;
                    i11 = i2 == true ? 1 : 0;
                    j6 = j3;
                    if (z5) {
                    }
                    return httpResponse;
                }
                if (i15 == 2) {
                    obj = r1;
                    durationUnit = durationUnit2;
                    int i21 = c00831.I$1;
                    long j14 = c00831.J$1;
                    d3 = c00831.D$0;
                    long j15 = c00831.J$0;
                    b = c00831.I$0;
                    boolean z16 = c00831.Z$1;
                    boolean z17 = c00831.Z$0;
                    httpResponse = c00831.L$2;
                    z7 = z17;
                    Function1 function16 = c00831.L$1;
                    String str16 = c00831.L$0;
                    ResultKt.throwOnFailure(obj);
                    str2 = str16;
                    pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline03;
                    function2 = function22;
                    str3 = "ms";
                    j6 = j14;
                    i3 = i21;
                    c008312 = c00831;
                    j4 = j15;
                    coroutineSingletons = coroutineSingletons2;
                    str5 = "InnerTube";
                    z5 = z16;
                    function12 = function16;
                    HttpResponse httpResponse22 = httpResponse;
                    boolean z152 = z7;
                    try {
                    } catch (Exception e12) {
                        e = e12;
                        z10 = z152;
                    }
                    z10 = z152;
                    try {
                    } catch (Exception e13) {
                        e = e13;
                        z4 = z5;
                        d2 = d3;
                        j3 = j6;
                        z3 = z10;
                        r9 = i3;
                        i6 = r9 + 1;
                        if (z3) {
                        }
                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str5, str2 + " failed after " + i6 + " attempts (" + UuidKt.logType(e) + ")", null, 12);
                        throw e;
                    }
                    ((ByteReadChannel) obj).cancel(null);
                    throw new InnerTubeHttpException(str2, httpResponse22.getStatus());
                } else {
                    if (i15 == 3) {
                        durationUnit = durationUnit2;
                        int i22 = c00831.I$2;
                        int i23 = c00831.I$1;
                        long j16 = c00831.J$1;
                        double d11 = c00831.D$0;
                        long j17 = c00831.J$0;
                        byte b3 = c00831.I$0;
                        boolean z18 = c00831.Z$1;
                        boolean z19 = c00831.Z$0;
                        Long l3 = c00831.L$3;
                        httpResponse = c00831.L$2;
                        Function1 function17 = c00831.L$1;
                        String str17 = c00831.L$0;
                        try {
                            ResultKt.throwOnFailure(r1);
                            z8 = z18;
                            obj2 = r1;
                            pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline03;
                            function2 = function22;
                            str3 = "ms";
                            j7 = j16;
                            i4 = i23;
                            i5 = i22;
                            b = b3;
                            l = l3;
                            c008313 = c00831;
                            str6 = "InnerTube";
                            z3 = z19;
                            function12 = function17;
                            str8 = str17;
                            d4 = d11;
                            j8 = j17;
                        } catch (Exception e14) {
                            e = e14;
                            str2 = str17;
                            pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline03;
                            function2 = function22;
                            str3 = "ms";
                            d2 = d11;
                            r9 = i23;
                            b = b3;
                            c008312 = c00831;
                            coroutineSingletons = coroutineSingletons2;
                            str5 = "InnerTube";
                            j3 = j16;
                            z3 = z19;
                            j4 = j17;
                            z4 = z18;
                            function12 = function17;
                        }
                        try {
                        } catch (Exception e15) {
                            e = e15;
                            double d12 = d4;
                            coroutineSingletons = coroutineSingletons2;
                            i8 = i4;
                        }
                        ByteReadChannel byteReadChannel2 = (ByteReadChannel) obj2;
                        i8 = i4;
                        byteReadChannel2.cancel(null);
                        int i172 = i8 + 1;
                        int value3 = httpResponse.getStatus().getValue();
                        if (l == null) {
                            try {
                            } catch (Exception e16) {
                                e = e16;
                                boolean z20 = z8;
                                str2 = str8;
                                z4 = z20;
                                d2 = d4;
                                coroutineSingletons = coroutineSingletons2;
                                c008312 = c008313;
                                int i24 = i172;
                                j4 = j8;
                                pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline02;
                                j3 = j7;
                                str5 = str6;
                                r9 = i24;
                                i6 = r9 + 1;
                                if (z3) {
                                }
                                EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str5, str2 + " failed after " + i6 + " attempts (" + UuidKt.logType(e) + ")", null, 12);
                                throw e;
                            }
                            d6 = d4;
                            jLongValue = l.longValue();
                        } else {
                            d6 = d4;
                            jLongValue = j7;
                        }
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(str8);
                        CoroutineSingletons coroutineSingletons32 = coroutineSingletons2;
                        sb4.append(" returned HTTP ");
                        sb4.append(value3);
                        sb4.append(" on attempt ");
                        sb4.append(i172);
                        sb4.append("/");
                        sb4.append((int) b);
                        sb4.append(", retrying in ");
                        sb4.append(jLongValue);
                        String str122 = str3;
                        sb4.append(str122);
                        String string2 = sb4.toString();
                        str5 = str6;
                        str3 = str122;
                        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline042 = pathKt$$ExternalSyntheticBUOutline02;
                        EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline042, str5, string2, null, 12);
                        Path.Companion companion3 = Duration.Companion;
                        if (l == null) {
                            try {
                            } catch (Exception e17) {
                                e = e17;
                                boolean z21 = z8;
                                str2 = str8;
                                z4 = z21;
                                c008312 = c008313;
                                i7 = i172;
                                j4 = j8;
                                pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline042;
                                j3 = j7;
                                d2 = d6;
                                coroutineSingletons = coroutineSingletons32;
                            }
                            jLongValue2 = l.longValue();
                        } else {
                            jLongValue2 = j7;
                        }
                        DurationUnit durationUnit32 = durationUnit;
                        durationUnit = durationUnit32;
                        Duration duration3 = new Duration(InstantKt.toDuration(jLongValue2, durationUnit32));
                        c008313.L$0 = str8;
                        c008313.L$1 = function12;
                        c008313.L$2 = null;
                        c008313.L$3 = null;
                        c008313.Z$0 = z3;
                        c008313.Z$1 = z8;
                        c008313.I$0 = b;
                        c008313.J$0 = (int) j8;
                        String str132 = str8;
                        Function1 function152 = function12;
                        double d92 = d6;
                        c008313.D$0 = d92;
                        d6 = d92;
                        long j112 = j7;
                        c008313.J$1 = j112;
                        c008313.I$1 = i172;
                        c008313.I$2 = i5;
                        char c2 = 4;
                        c008313.label = 4;
                        String str142 = str132;
                        Function2 function232 = function2;
                        objInvoke2 = function232.invoke(duration3, c008313);
                        coroutineSingletons = coroutineSingletons32;
                        if (objInvoke2 != coroutineSingletons) {
                            r4 = b;
                            function13 = function152;
                            z4 = z8;
                            str6 = str5;
                            c008312 = c008313;
                            i6 = i172;
                            obj3 = null;
                            coroutineSingletons2 = coroutineSingletons;
                            z9 = z3;
                            d5 = d6;
                            str9 = str142;
                            function2 = function232;
                            pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline042;
                            j3 = (long) (j112 * d6);
                            j4 = j8;
                        }
                        return coroutineSingletons;
                    }
                    if (i15 == 4) {
                        durationUnit = durationUnit2;
                        ?? r3 = c00831.I$1;
                        long j18 = c00831.J$1;
                        double d13 = c00831.D$0;
                        long j19 = c00831.J$0;
                        byte b4 = c00831.I$0;
                        z = c00831.Z$1;
                        z2 = c00831.Z$0;
                        Function1 function18 = c00831.L$1;
                        String str18 = c00831.L$0;
                        try {
                            ResultKt.throwOnFailure(r1);
                            str3 = "ms";
                            r4 = b4;
                            z4 = z;
                            function13 = function18;
                            str6 = "InnerTube";
                            c008312 = c00831;
                            i6 = r3;
                            obj3 = null;
                            coroutineSingletons2 = coroutineSingletons2;
                            z9 = z2;
                            d5 = d13;
                            str9 = str18;
                            function2 = function22;
                            pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline03;
                            j3 = (long) (j18 * d13);
                            j4 = j19;
                        } catch (Exception e18) {
                            e = e18;
                            str2 = str18;
                            pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline03;
                            function2 = function22;
                            str3 = "ms";
                            d2 = d13;
                            str4 = r3;
                            b = b4;
                            j2 = j19;
                            r10 = j18;
                            r39 = function18;
                            c008312 = c00831;
                            coroutineSingletons = coroutineSingletons2;
                            str5 = "InnerTube";
                            j3 = r10;
                            z3 = z2;
                            j4 = j2;
                            z4 = z;
                            function12 = r39;
                            r9 = str4;
                            i6 = r9 + 1;
                            if (z3) {
                            }
                            EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, str5, str2 + " failed after " + i6 + " attempts (" + UuidKt.logType(e) + ")", null, 12);
                            throw e;
                        }
                    } else {
                        if (i15 != 5) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        int i25 = c00831.I$1;
                        long j20 = c00831.J$1;
                        double d14 = c00831.D$0;
                        long j21 = c00831.J$0;
                        byte b5 = c00831.I$0;
                        boolean z22 = c00831.Z$1;
                        boolean z23 = c00831.Z$0;
                        Function1 function19 = c00831.L$1;
                        String str19 = c00831.L$0;
                        ResultKt.throwOnFailure(r1);
                        c008312 = c00831;
                        r4 = b5;
                        z4 = z22;
                        function13 = function19;
                        i6 = i25;
                        j3 = (long) (j20 * d14);
                        str6 = "InnerTube";
                        pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline03;
                        durationUnit = durationUnit2;
                        obj3 = null;
                        coroutineSingletons2 = coroutineSingletons2;
                        str9 = str19;
                        function2 = function22;
                        z9 = z23;
                        str3 = "ms";
                        d5 = d14;
                        j4 = j21;
                    }
                }
            } else {
                durationUnit = durationUnit2;
                ResultKt.throwOnFailure(r1);
                str9 = str;
                z4 = z2;
                r4 = i;
                j4 = j;
                j3 = j4;
                function13 = function1;
                str6 = "InnerTube";
                pathKt$$ExternalSyntheticBUOutline02 = pathKt$$ExternalSyntheticBUOutline03;
                function2 = function22;
                str3 = "ms";
                i6 = 0;
                d5 = d;
                c008312 = c00831;
                z9 = z;
            }
            c008312.L$0 = str9;
            c008312.L$1 = function13;
            String str20 = str9;
            ?? r12 = obj3;
            c008312.L$2 = r12;
            c008312.L$3 = r12;
            c008312.Z$0 = z9;
            c008312.Z$1 = z4;
            c008312.I$0 = r4;
            c008312.J$0 = (int) j4;
            c008312.D$0 = d5;
            c008312.J$1 = j3;
            c008312.I$1 = i6 == true ? 1 : 0;
            c008312.label = 1;
            objInvoke = function13.invoke(c008312);
            if (objInvoke != coroutineSingletons2) {
                boolean z24 = z9;
                str7 = str20;
                j5 = j3;
                d3 = d5;
                z5 = z4;
                z6 = z24;
                Function1 function110 = function13;
                b = r4;
                function12 = function110;
                i2 = i6;
                httpResponse = (HttpResponse) objInvoke;
                if (httpResponse.getStatus().getValue() == 429) {
                }
                d7 = d3;
                l2 = null;
                if (TRANSIENT_STATUS_CODES.contains(new Integer(httpResponse.getStatus().getValue()))) {
                }
                if (!z6) {
                }
                j3 = j5;
                CoroutineSingletons coroutineSingletons4222 = coroutineSingletons2;
                pathKt$$ExternalSyntheticBUOutline0 = pathKt$$ExternalSyntheticBUOutline02;
                str5 = str6;
                if (i2 > 0) {
                }
                i10 = i9;
                i11 = i2 == true ? 1 : 0;
                j6 = j3;
                if (z5) {
                }
                return httpResponse;
            }
            return coroutineSingletons2;
        } catch (InnerTubeHttpException e19) {
            throw e19;
        } catch (CancellationException e20) {
            throw e20;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a7 A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:23:0x0063, B:25:0x006d, B:41:0x00a7, B:43:0x00bd, B:48:0x00c9, B:49:0x00cc, B:30:0x0078, B:32:0x007c, B:34:0x0082, B:39:0x009d), top: B:60:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchFreshVisitorData(SessionSnapshot sessionSnapshot, boolean z, ContinuationImpl continuationImpl) throws Throwable {
        AnonymousClass2 anonymousClass2;
        SessionSnapshot sessionSnapshot2;
        MutexImpl mutexImpl;
        boolean z2;
        Continuation continuation;
        MutexImpl mutexImpl2;
        CompletableDeferredImpl completableDeferredImplCompletableDeferred$default;
        boolean z3;
        Object objAwaitInternal;
        CompletableDeferredImpl completableDeferredImplCompletableDeferred$default2;
        SessionSnapshot sessionSnapshot3;
        if (continuationImpl instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuationImpl;
            int i = anonymousClass2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuationImpl);
            }
        }
        AnonymousClass2 anonymousClass22 = anonymousClass2;
        Object obj = anonymousClass22.result;
        int i2 = anonymousClass22.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                anonymousClass22.L$0 = sessionSnapshot;
                MutexImpl mutexImpl3 = this.visitorDataFetchMutex;
                anonymousClass22.L$1 = mutexImpl3;
                anonymousClass22.Z$0 = z;
                anonymousClass22.label = 1;
                if (mutexImpl3.lock(anonymousClass22) != coroutineSingletons) {
                    sessionSnapshot2 = sessionSnapshot;
                    mutexImpl = mutexImpl3;
                    z2 = z;
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            z2 = anonymousClass22.Z$0;
            mutexImpl = anonymousClass22.L$1;
            SessionSnapshot sessionSnapshot4 = anonymousClass22.L$0;
            ResultKt.throwOnFailure(obj);
            sessionSnapshot2 = sessionSnapshot4;
            SessionSnapshot sessionSnapshot5 = (SessionSnapshot) this.session.get();
            if (!z2 || !Intrinsics.areEqual(sessionSnapshot2, sessionSnapshot5)) {
                String str = sessionSnapshot5.visitorData;
                if (str == null) {
                    SessionSnapshot sessionSnapshotCopy$default = SessionSnapshot.copy$default(sessionSnapshot2, null, null, null, null, null, null, false, false, 0L, 509);
                    VisitorDataFlight visitorDataFlight = this.visitorDataFlight;
                    try {
                        if (visitorDataFlight != null) {
                            if (!visitorDataFlight.sessionIdentity.equals(sessionSnapshotCopy$default)) {
                                visitorDataFlight = null;
                            }
                            if (visitorDataFlight != null) {
                                completableDeferredImplCompletableDeferred$default = visitorDataFlight.result;
                                z3 = z2;
                                mutexImpl2 = mutexImpl;
                                mutexImpl2.unlock(null);
                                anonymousClass22.L$0 = null;
                                anonymousClass22.L$1 = null;
                                anonymousClass22.Z$0 = z3;
                                anonymousClass22.label = 2;
                                objAwaitInternal = completableDeferredImplCompletableDeferred$default.awaitInternal(anonymousClass22);
                                if (objAwaitInternal != coroutineSingletons) {
                                    return objAwaitInternal;
                                }
                            }
                        }
                        AwaitKt.launch$default(this.visitorDataScope, null, null, new NavHostKt$NavHost$29$1((Object) completableDeferredImplCompletableDeferred$default2, (Object) this, (Object) sessionSnapshot3, continuation, (byte) 6), 3);
                        completableDeferredImplCompletableDeferred$default = completableDeferredImplCompletableDeferred$default2;
                        mutexImpl2.unlock(null);
                        anonymousClass22.L$0 = null;
                        anonymousClass22.L$1 = null;
                        anonymousClass22.Z$0 = z3;
                        anonymousClass22.label = 2;
                        objAwaitInternal = completableDeferredImplCompletableDeferred$default.awaitInternal(anonymousClass22);
                        if (objAwaitInternal != coroutineSingletons) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        mutexImpl2.unlock(null);
                        throw th;
                    }
                    boolean z4 = z2;
                    completableDeferredImplCompletableDeferred$default2 = AwaitKt.CompletableDeferred$default();
                    this.visitorDataFlight = new VisitorDataFlight(sessionSnapshotCopy$default, completableDeferredImplCompletableDeferred$default2);
                    z3 = z4;
                    sessionSnapshot3 = sessionSnapshot2;
                    mutexImpl2 = mutexImpl;
                } else {
                    if (StringsKt.isBlank(str) || !SessionSnapshot.copy$default(sessionSnapshot2, null, str, null, null, null, null, false, false, 0L, 509).equals(sessionSnapshot5)) {
                        str = null;
                    }
                    if (str != null) {
                        completableDeferredImplCompletableDeferred$default = AwaitKt.CompletableDeferred$default();
                        completableDeferredImplCompletableDeferred$default.makeCompleting$kotlinx_coroutines_core(str);
                    }
                    z3 = z2;
                    mutexImpl2 = mutexImpl;
                    mutexImpl2.unlock(null);
                    anonymousClass22.L$0 = null;
                    anonymousClass22.L$1 = null;
                    anonymousClass22.Z$0 = z3;
                    anonymousClass22.label = 2;
                    objAwaitInternal = completableDeferredImplCompletableDeferred$default.awaitInternal(anonymousClass22);
                    if (objAwaitInternal != coroutineSingletons) {
                    }
                }
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            mutexImpl2 = mutexImpl;
        }
        continuation = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012d A[Catch: Exception -> 0x004a, CancellationException -> 0x01ba, TryCatch #9 {CancellationException -> 0x01ba, Exception -> 0x004a, blocks: (B:15:0x0043, B:74:0x0140, B:78:0x014d, B:81:0x0154, B:82:0x016f, B:84:0x017c, B:89:0x0187, B:93:0x0190, B:70:0x012d, B:68:0x0111, B:94:0x01b9, B:39:0x0092, B:22:0x005b, B:63:0x0104, B:29:0x0074, B:53:0x00e4, B:34:0x0086, B:45:0x00bc, B:49:0x00ce, B:59:0x00f3, B:40:0x00a3, B:42:0x00b4), top: B:105:0x0033, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014d A[Catch: Exception -> 0x004a, CancellationException -> 0x01ba, TryCatch #9 {CancellationException -> 0x01ba, Exception -> 0x004a, blocks: (B:15:0x0043, B:74:0x0140, B:78:0x014d, B:81:0x0154, B:82:0x016f, B:84:0x017c, B:89:0x0187, B:93:0x0190, B:70:0x012d, B:68:0x0111, B:94:0x01b9, B:39:0x0092, B:22:0x005b, B:63:0x0104, B:29:0x0074, B:53:0x00e4, B:34:0x0086, B:45:0x00bc, B:49:0x00ce, B:59:0x00f3, B:40:0x00a3, B:42:0x00b4), top: B:105:0x0033, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x017c A[Catch: Exception -> 0x004a, CancellationException -> 0x01ba, TryCatch #9 {CancellationException -> 0x01ba, Exception -> 0x004a, blocks: (B:15:0x0043, B:74:0x0140, B:78:0x014d, B:81:0x0154, B:82:0x016f, B:84:0x017c, B:89:0x0187, B:93:0x0190, B:70:0x012d, B:68:0x0111, B:94:0x01b9, B:39:0x0092, B:22:0x005b, B:63:0x0104, B:29:0x0074, B:53:0x00e4, B:34:0x0086, B:45:0x00bc, B:49:0x00ce, B:59:0x00f3, B:40:0x00a3, B:42:0x00b4), top: B:105:0x0033, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018e  */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v12, types: [long] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7, types: [long] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14, types: [long] */
    /* JADX WARN: Type inference failed for: r12v15, types: [long] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0111 -> B:69:0x012b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchFreshVisitorDataNetwork(SessionSnapshot sessionSnapshot, ContinuationImpl continuationImpl) throws Throwable {
        C00841 c00841;
        boolean z;
        SessionSnapshot sessionSnapshot2;
        ?? r2;
        long j;
        boolean z2;
        String str;
        long j2;
        long j3;
        SessionSnapshot sessionSnapshot3;
        String str2;
        SessionSnapshot sessionSnapshot4;
        SessionSnapshot sessionSnapshot5;
        String str3;
        long j4;
        SessionSnapshot sessionSnapshot6;
        long j5;
        InnerTube innerTube;
        long j6;
        SessionSnapshot sessionSnapshot7;
        ?? serviceWorkerVisitorData;
        SessionSnapshot sessionSnapshot8;
        SessionSnapshot sessionSnapshot9;
        SessionSnapshot sessionSnapshot10 = sessionSnapshot;
        ?? r4 = "service-worker visitor data unavailable (";
        if (continuationImpl instanceof C00841) {
            c00841 = (C00841) continuationImpl;
            int i = c00841.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00841.label = i - Integer.MIN_VALUE;
            } else {
                c00841 = new C00841(continuationImpl);
            }
        }
        Object objFetchHomepageVisitorData = c00841.result;
        int i2 = c00841.label;
        PathKt$$ExternalSyntheticBUOutline0 pathKt$$ExternalSyntheticBUOutline0 = this.logger;
        ?? epochMilliseconds = 4;
        float f = 5.6E-45f;
        epochMilliseconds = 4;
        float f2 = 5.6E-45f;
        epochMilliseconds = 4;
        ?? r12 = 3;
        byte b = 1;
        Continuation continuation = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
                try {
                } catch (Exception e) {
                    e = e;
                }
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objFetchHomepageVisitorData);
                    epochMilliseconds = InstantJvmKt.systemClock.now().toEpochMilliseconds();
                    EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTube", "fetchFreshVisitorData start", null, 12);
                    try {
                        InnerTube$fetchHomepageVisitorData$response$1 innerTube$fetchHomepageVisitorData$response$1 = new InnerTube$fetchHomepageVisitorData$response$1(this, sessionSnapshot10, continuation, b);
                        c00841.L$0 = sessionSnapshot10;
                        c00841.J$0 = epochMilliseconds;
                        c00841.label = 1;
                        z = true;
                        try {
                            objFetchHomepageVisitorData = executeRequest$default(this, "fetchFreshVisitorData", innerTube$fetchHomepageVisitorData$response$1, c00841, 58);
                            sessionSnapshot6 = sessionSnapshot10;
                            j4 = epochMilliseconds;
                            if (objFetchHomepageVisitorData == coroutineSingletons) {
                                sessionSnapshot10 = sessionSnapshot10;
                                r4 = r4;
                                epochMilliseconds = epochMilliseconds;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            r12 = epochMilliseconds;
                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTube", ((String) r4) + UuidKt.logType(e) + ")", null, 12);
                            sessionSnapshot2 = sessionSnapshot10;
                            r2 = 0;
                            z2 = epochMilliseconds;
                            j = r12;
                            if (r2 != 0) {
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        z = true;
                        r12 = epochMilliseconds;
                        EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTube", ((String) r4) + UuidKt.logType(e) + ")", null, 12);
                        sessionSnapshot2 = sessionSnapshot10;
                        r2 = 0;
                        z2 = epochMilliseconds;
                        j = r12;
                        if (r2 != 0) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (i2 == 1) {
                    epochMilliseconds = c00841.J$0;
                    sessionSnapshot10 = c00841.L$0;
                    try {
                        ResultKt.throwOnFailure(objFetchHomepageVisitorData);
                        z = true;
                        sessionSnapshot6 = sessionSnapshot10;
                        j4 = epochMilliseconds;
                    } catch (Exception e4) {
                        e = e4;
                        r12 = epochMilliseconds;
                    }
                } else {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            j2 = c00841.J$0;
                            String str4 = c00841.L$1;
                            SessionSnapshot sessionSnapshot11 = c00841.L$0;
                            ResultKt.throwOnFailure(objFetchHomepageVisitorData);
                            z = true;
                            str3 = str4;
                            sessionSnapshot5 = sessionSnapshot11;
                            str = (String) objFetchHomepageVisitorData;
                            j3 = j2;
                            str2 = str3;
                            sessionSnapshot3 = sessionSnapshot5;
                            sessionSnapshot4 = sessionSnapshot3;
                            if (str != null && !StringsKt.isBlank(str)) {
                                publishSession(sessionSnapshot4, SessionSnapshot.copy$default(sessionSnapshot4, null, str, null, null, null, null, false, false, 0L, 509));
                            }
                            long epochMilliseconds2 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j3;
                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTube", "fetchFreshVisitorData success hasVisitorData=" + (!((str == null || StringsKt.isBlank(str)) ? z : false)) + " source=" + (str2 != null ? "service-worker" : "homepage") + " elapsed=" + epochMilliseconds2 + "ms", null, 12);
                            return str;
                        }
                        r12 = c00841.J$0;
                        sessionSnapshot10 = c00841.L$0;
                        try {
                            ResultKt.throwOnFailure(objFetchHomepageVisitorData);
                            z = true;
                            sessionSnapshot9 = sessionSnapshot10;
                            j5 = r12;
                            ((ByteReadChannel) objFetchHomepageVisitorData).cancel(null);
                            serviceWorkerVisitorData = null;
                            sessionSnapshot8 = sessionSnapshot9;
                            epochMilliseconds = f;
                            r12 = j5;
                            r4 = sessionSnapshot8;
                            sessionSnapshot10 = serviceWorkerVisitorData;
                            r2 = sessionSnapshot10;
                            sessionSnapshot2 = r4;
                            z2 = epochMilliseconds;
                            j = r12;
                        } catch (Exception e5) {
                            e = e5;
                        }
                        if (r2 != 0) {
                            str = r2;
                            str2 = r2;
                            sessionSnapshot3 = sessionSnapshot2;
                            j3 = j;
                            sessionSnapshot4 = sessionSnapshot3;
                            if (str != null) {
                            }
                            long epochMilliseconds22 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j3;
                            if (str2 != null) {
                            }
                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTube", "fetchFreshVisitorData success hasVisitorData=" + (!((str == null || StringsKt.isBlank(str)) ? z : false)) + " source=" + (str2 != null ? "service-worker" : "homepage") + " elapsed=" + epochMilliseconds22 + "ms", null, 12);
                            return str;
                        }
                        c00841.L$0 = sessionSnapshot2;
                        c00841.L$1 = r2;
                        c00841.L$2 = null;
                        c00841.J$0 = j;
                        c00841.label = 4;
                        objFetchHomepageVisitorData = fetchHomepageVisitorData(sessionSnapshot2, c00841);
                        sessionSnapshot10 = r2;
                        r4 = sessionSnapshot2;
                        epochMilliseconds = z2;
                        if (objFetchHomepageVisitorData != coroutineSingletons) {
                            j2 = j;
                            str3 = r2;
                            sessionSnapshot5 = sessionSnapshot2;
                            str = (String) objFetchHomepageVisitorData;
                            j3 = j2;
                            str2 = str3;
                            sessionSnapshot3 = sessionSnapshot5;
                            sessionSnapshot4 = sessionSnapshot3;
                            if (str != null) {
                                publishSession(sessionSnapshot4, SessionSnapshot.copy$default(sessionSnapshot4, null, str, null, null, null, null, false, false, 0L, 509));
                            }
                            long epochMilliseconds222 = InstantJvmKt.systemClock.now().toEpochMilliseconds() - j3;
                            if (str2 != null) {
                            }
                            EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTube", "fetchFreshVisitorData success hasVisitorData=" + (!((str == null || StringsKt.isBlank(str)) ? z : false)) + " source=" + (str2 != null ? "service-worker" : "homepage") + " elapsed=" + epochMilliseconds222 + "ms", null, 12);
                            return str;
                        }
                        return coroutineSingletons;
                    }
                    r12 = c00841.J$0;
                    InnerTube innerTube2 = c00841.L$2;
                    SessionSnapshot sessionSnapshot12 = c00841.L$0;
                    try {
                        ResultKt.throwOnFailure(objFetchHomepageVisitorData);
                        innerTube = innerTube2;
                        sessionSnapshot7 = sessionSnapshot12;
                        z = true;
                        j6 = r12;
                        innerTube.getClass();
                        serviceWorkerVisitorData = parseServiceWorkerVisitorData((String) objFetchHomepageVisitorData);
                        sessionSnapshot8 = sessionSnapshot7;
                        epochMilliseconds = f2;
                        r12 = j6;
                        r4 = sessionSnapshot8;
                        sessionSnapshot10 = serviceWorkerVisitorData;
                        r2 = sessionSnapshot10;
                        sessionSnapshot2 = r4;
                        z2 = epochMilliseconds;
                        j = r12;
                    } catch (Exception e6) {
                        e = e6;
                        sessionSnapshot10 = sessionSnapshot12;
                    }
                    if (r2 != 0) {
                    }
                }
                z = true;
                EntryPoints.d$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTube", ((String) r4) + UuidKt.logType(e) + ")", null, 12);
                sessionSnapshot2 = sessionSnapshot10;
                r2 = 0;
                z2 = epochMilliseconds;
                j = r12;
                if (r2 != 0) {
                }
                HttpResponse httpResponse = (HttpResponse) objFetchHomepageVisitorData;
                int value = httpResponse.getStatus().getValue();
                if (200 > value || value >= 300) {
                    c00841.L$0 = sessionSnapshot6;
                    c00841.L$1 = null;
                    c00841.J$0 = j4;
                    c00841.label = 3;
                    objFetchHomepageVisitorData = HttpResponseKt.bodyAsChannel(httpResponse, c00841);
                    sessionSnapshot10 = sessionSnapshot6;
                    r4 = r4;
                    epochMilliseconds = j4;
                    if (objFetchHomepageVisitorData != coroutineSingletons) {
                        j5 = j4;
                        sessionSnapshot9 = sessionSnapshot6;
                        f = j4;
                        ((ByteReadChannel) objFetchHomepageVisitorData).cancel(null);
                        serviceWorkerVisitorData = null;
                        sessionSnapshot8 = sessionSnapshot9;
                        epochMilliseconds = f;
                        r12 = j5;
                        r4 = sessionSnapshot8;
                        sessionSnapshot10 = serviceWorkerVisitorData;
                        r2 = sessionSnapshot10;
                        sessionSnapshot2 = r4;
                        z2 = epochMilliseconds;
                        j = r12;
                        if (r2 != 0) {
                        }
                    }
                } else {
                    c00841.L$0 = sessionSnapshot6;
                    c00841.L$1 = null;
                    c00841.L$2 = this;
                    c00841.J$0 = j4;
                    c00841.label = 2;
                    objFetchHomepageVisitorData = CollectionsKt__IterablesKt.bodyAsTextLimited(httpResponse, 4194304, null, c00841);
                    sessionSnapshot10 = sessionSnapshot6;
                    r4 = r4;
                    epochMilliseconds = j4;
                    if (objFetchHomepageVisitorData != coroutineSingletons) {
                        innerTube = this;
                        j6 = j4;
                        sessionSnapshot7 = sessionSnapshot6;
                        f2 = j4;
                        innerTube.getClass();
                        serviceWorkerVisitorData = parseServiceWorkerVisitorData((String) objFetchHomepageVisitorData);
                        sessionSnapshot8 = sessionSnapshot7;
                        epochMilliseconds = f2;
                        r12 = j6;
                        r4 = sessionSnapshot8;
                        sessionSnapshot10 = serviceWorkerVisitorData;
                        r2 = sessionSnapshot10;
                        sessionSnapshot2 = r4;
                        z2 = epochMilliseconds;
                        j = r12;
                        if (r2 != 0) {
                        }
                    }
                }
                return coroutineSingletons;
            } catch (CancellationException e7) {
                throw e7;
            }
        } catch (CancellationException e8) {
            throw e8;
        } catch (Exception e9) {
            EntryPoints.w$default(pathKt$$ExternalSyntheticBUOutline0, "InnerTube", IntIntPair$$ExternalSyntheticOutline0.m("fetchFreshVisitorData failed (", UuidKt.logType(e9), ")"), null, 12);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if (r9 == r6) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0091, code lost:
    
        if (r9 == r6) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchHomepageVisitorData(SessionSnapshot sessionSnapshot, ContinuationImpl continuationImpl) throws Throwable {
        C00851 c00851;
        Regex regex;
        if (continuationImpl instanceof C00851) {
            c00851 = (C00851) continuationImpl;
            int i = c00851.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00851.label = i - Integer.MIN_VALUE;
            } else {
                c00851 = new C00851(continuationImpl);
            }
        }
        Object objExecuteRequest$default = c00851.result;
        int i2 = c00851.label;
        Continuation continuation = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecuteRequest$default);
            InnerTube$fetchHomepageVisitorData$response$1 innerTube$fetchHomepageVisitorData$response$1 = new InnerTube$fetchHomepageVisitorData$response$1(this, sessionSnapshot, continuation, (byte) 0);
            c00851.label = 1;
            objExecuteRequest$default = executeRequest$default(this, "fetchFreshVisitorData", innerTube$fetchHomepageVisitorData$response$1, c00851, 58);
            if (objExecuteRequest$default != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objExecuteRequest$default);
                ((ByteReadChannel) objExecuteRequest$default).cancel(null);
                return null;
            }
            if (i2 != 3) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            regex = c00851.L$2;
            ResultKt.throwOnFailure(objExecuteRequest$default);
            MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(regex, (CharSequence) objExecuteRequest$default);
            if (matcherMatchResultFind$default != null) {
                return (String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(1);
            }
            return null;
        }
        ResultKt.throwOnFailure(objExecuteRequest$default);
        HttpResponse httpResponse = (HttpResponse) objExecuteRequest$default;
        int value = httpResponse.getStatus().getValue();
        if (200 > value || value >= 300) {
            c00851.label = 2;
            objExecuteRequest$default = HttpResponseKt.bodyAsChannel(httpResponse, c00851);
        } else {
            regex = VISITOR_DATA_REGEX;
            c00851.L$2 = regex;
            c00851.label = 3;
            objExecuteRequest$default = CollectionsKt__IterablesKt.bodyAsTextLimited(httpResponse, 4194304, null, c00851);
        }
        return coroutineSingletons;
    }

    public final boolean hasSapCookieAuth() {
        String str;
        SessionSnapshot sessionSnapshot = (SessionSnapshot) this.session.get();
        sessionSnapshot.getClass();
        String str2 = sessionSnapshot.cookie;
        return (str2 == null || StringsKt.isBlank(str2) || (str = sessionSnapshot.sapisid) == null || StringsKt.isBlank(str)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mediaContentLength(String str, Map map, ContinuationImpl continuationImpl) {
        C00861 c00861;
        if (continuationImpl instanceof C00861) {
            c00861 = (C00861) continuationImpl;
            int i = c00861.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00861.label = i - Integer.MIN_VALUE;
            } else {
                c00861 = new C00861(continuationImpl);
            }
        }
        Object objExecute = c00861.result;
        int i2 = c00861.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objExecute);
                Url urlValidatedMediaUrl = validatedMediaUrl(str);
                HttpClient httpClient = this.httpClient;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Head);
                URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), urlValidatedMediaUrl);
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    Set set = MEDIA_REQUEST_HEADERS;
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (set.contains(lowerCase)) {
                        UtilsKt.header(httpRequestBuilder, str2, str3);
                    }
                }
                httpRequestBuilder.setMethod(HttpMethod.Head);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                c00861.label = 1;
                objExecute = httpStatement.execute(c00861);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objExecute == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(objExecute);
            }
            Long lContentLength = HttpMessagePropertiesKt.contentLength((HttpMessage) objExecute);
            if (lContentLength != null) {
                if (lContentLength.longValue() > 0) {
                    return lContentLength;
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }

    public final boolean publishSession(SessionSnapshot sessionSnapshot, SessionSnapshot sessionSnapshot2) {
        StateFlowImpl stateFlowImpl;
        SessionSnapshot sessionSnapshot3;
        List list;
        AtomicReference atomicReference = this.session;
        SessionSnapshot sessionSnapshot4 = (SessionSnapshot) atomicReference.get();
        if (sessionSnapshot2.equals(sessionSnapshot)) {
            return Intrinsics.areEqual(sessionSnapshot4, sessionSnapshot);
        }
        byte b = 0;
        if (!Intrinsics.areEqual(sessionSnapshot4, sessionSnapshot)) {
            return false;
        }
        SessionSnapshot sessionSnapshotCopy$default = SessionSnapshot.copy$default(sessionSnapshot2, null, null, null, null, null, null, false, false, sessionSnapshot.generation + 1, 255);
        long j = sessionSnapshotCopy$default.generation;
        while (!atomicReference.compareAndSet(sessionSnapshot4, sessionSnapshotCopy$default)) {
            if (atomicReference.get() != sessionSnapshot4) {
                return false;
            }
        }
        do {
            stateFlowImpl = this.mutableSessionFlow;
            sessionSnapshot3 = (SessionSnapshot) stateFlowImpl.getValue();
            if (sessionSnapshot3.generation >= j) {
                break;
            }
        } while (!stateFlowImpl.compareAndSet(sessionSnapshot3, sessionSnapshotCopy$default));
        loop2: while (true) {
            AtomicReference atomicReference2 = this.sessionBoundRequests;
            list = (List) atomicReference2.get();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((SessionBoundRequest) obj).session.generation >= j) {
                    arrayList.add(obj);
                }
            }
            while (!atomicReference2.compareAndSet(list, arrayList)) {
                if (atomicReference2.get() != list) {
                    break;
                }
            }
        }
        FilteringSequence.AnonymousClass1 anonymousClass1 = new FilteringSequence.AnonymousClass1(new FilteringSequence(new LinesSequence((byte) 2, list), true, new InnerTube$$ExternalSyntheticLambda2(j, b)));
        while (anonymousClass1.hasNext()) {
            ((SessionBoundRequest) anonymousClass1.next()).job.cancel(new CancellationException("InnerTube session changed"));
        }
        return true;
    }

    public final SessionSnapshot sessionSnapshot() {
        return (SessionSnapshot) this.session.get();
    }

    public final SessionSnapshot sessionSnapshotWithVisitorData(SessionSnapshot sessionSnapshot, String str) {
        sessionSnapshot.getClass();
        str.getClass();
        SessionSnapshot sessionSnapshot2 = (SessionSnapshot) this.session.get();
        if (SessionSnapshot.copy$default(sessionSnapshot, null, str, null, null, null, null, false, false, sessionSnapshot2.generation, 253).equals(sessionSnapshot2)) {
            return sessionSnapshot2;
        }
        return null;
    }

    public final void setLocale(YouTubeLocale youTubeLocale) {
        while (true) {
            SessionSnapshot sessionSnapshot = (SessionSnapshot) this.session.get();
            YouTubeLocale youTubeLocale2 = youTubeLocale;
            SessionSnapshot sessionSnapshotCopy$default = SessionSnapshot.copy$default(sessionSnapshot, youTubeLocale2, null, null, null, null, null, false, false, 0L, 510);
            if (sessionSnapshotCopy$default.equals(sessionSnapshot) || publishSession(sessionSnapshot, sessionSnapshotCopy$default)) {
                return;
            } else {
                youTubeLocale = youTubeLocale2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053 A[PHI: r0 r2 r3 r5 r6 r8 r20
      0x0053: PHI (r0v18 java.lang.Object) = (r0v17 java.lang.Object), (r0v1 java.lang.Object) binds: [B:48:0x0137, B:20:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r2v14 io.ktor.client.statement.HttpResponse) = (r2v13 io.ktor.client.statement.HttpResponse), (r2v22 io.ktor.client.statement.HttpResponse) binds: [B:48:0x0137, B:20:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r3v7 com.metrolist.innertubex.InnerTube$SessionSnapshot) = (r3v6 com.metrolist.innertubex.InnerTube$SessionSnapshot), (r3v14 com.metrolist.innertubex.InnerTube$SessionSnapshot) binds: [B:48:0x0137, B:20:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r5v8 java.lang.String) = (r5v7 java.lang.String), (r5v14 java.lang.String) binds: [B:48:0x0137, B:20:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r6v7 com.metrolist.innertubex.models.YouTubeClient) = (r6v6 com.metrolist.innertubex.models.YouTubeClient), (r6v11 com.metrolist.innertubex.models.YouTubeClient) binds: [B:48:0x0137, B:20:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r8v5 ??) = (r8v8 ??), (r8v7 ??) binds: [B:48:0x0137, B:20:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r20v5 java.lang.Object) = (r20v4 java.lang.Object), (r20v8 java.lang.Object) binds: [B:48:0x0137, B:20:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [byte[], io.ktor.client.statement.HttpResponse, java.lang.String, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r8v5, types: [byte[], com.metrolist.innertubex.InnerTube$SessionSnapshot, com.metrolist.innertubex.models.YouTubeClient, io.ktor.client.statement.HttpResponse, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object setPlaylistThumbnail(YouTubeClient youTubeClient, String str, byte[] bArr, ContinuationImpl continuationImpl) throws Throwable {
        C00871 c00871;
        SessionSnapshot sessionSnapshot;
        String str2;
        YouTubeClient youTubeClient2;
        HttpResponse httpResponse;
        Object obj;
        byte[] bArr2;
        String str3;
        YouTubeClient youTubeClient3;
        String str4;
        ?? r8;
        YouTubeClient youTubeClient4;
        String str5;
        SessionSnapshot sessionSnapshot2;
        HttpResponse httpResponse2;
        ?? r82;
        byte[] bArr3 = bArr;
        if (continuationImpl instanceof C00871) {
            c00871 = (C00871) continuationImpl;
            int i = c00871.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00871.label = i - Integer.MIN_VALUE;
            } else {
                c00871 = new C00871(continuationImpl);
            }
        }
        C00871 c008712 = c00871;
        Object objExecuteMutation = c008712.result;
        int i2 = c008712.label;
        Continuation continuation = null;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecuteMutation);
            if (bArr3.length == 0) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Playlist thumbnail must not be empty");
                return null;
            }
            sessionSnapshot = sessionSnapshot();
            Function2 innerTube$feedback$2 = new InnerTube$feedback$2((Object) this, (Object) youTubeClient, (Object) bArr3, continuation, (byte) 9);
            c008712.L$0 = youTubeClient;
            str2 = str;
            c008712.L$1 = str2;
            c008712.L$2 = bArr3;
            c008712.L$3 = sessionSnapshot;
            c008712.label = 1;
            objExecuteMutation = executeMutation("setPlaylistThumbnail:start", sessionSnapshot, innerTube$feedback$2, c008712);
            if (objExecuteMutation != obj2) {
                youTubeClient2 = youTubeClient;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                String str6 = c008712.L$5;
                HttpResponse httpResponse3 = c008712.L$4;
                SessionSnapshot sessionSnapshot3 = c008712.L$3;
                bArr2 = c008712.L$2;
                str4 = c008712.L$1;
                YouTubeClient youTubeClient5 = c008712.L$0;
                ResultKt.throwOnFailure(objExecuteMutation);
                httpResponse = httpResponse3;
                obj = null;
                str3 = str6;
                youTubeClient3 = youTubeClient5;
                sessionSnapshot = sessionSnapshot3;
                if (HttpStatusCodeKt.isSuccess(httpResponse.getStatus())) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m((Object) IntIntPair$$ExternalSyntheticOutline0.m(httpResponse.getStatus().getValue(), "Playlist thumbnail upload session start failed with HTTP "));
                    return obj;
                }
                if (str3 == null || StringsKt.isBlank(str3)) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Missing playlist thumbnail upload ID");
                    return obj;
                }
                r8 = 0;
                Function2 realImageLoader$execute$result$1 = new RealImageLoader$execute$result$1(this, youTubeClient3, str3, bArr2, null, (byte) 10);
                c008712.L$0 = youTubeClient3;
                c008712.L$1 = str4;
                c008712.L$2 = null;
                c008712.L$3 = sessionSnapshot;
                c008712.L$4 = null;
                c008712.L$5 = null;
                c008712.label = 3;
                objExecuteMutation = executeMutation("setPlaylistThumbnail:upload", sessionSnapshot, realImageLoader$execute$result$1, c008712);
                if (objExecuteMutation != obj2) {
                    youTubeClient4 = youTubeClient3;
                    str5 = str4;
                    sessionSnapshot2 = sessionSnapshot;
                    httpResponse2 = (HttpResponse) objExecuteMutation;
                    c008712.L$0 = youTubeClient4;
                    c008712.L$1 = str5;
                    c008712.L$2 = r8;
                    c008712.L$3 = sessionSnapshot2;
                    c008712.L$4 = r8;
                    c008712.L$5 = r8;
                    c008712.L$6 = httpResponse2;
                    c008712.label = 4;
                    objExecuteMutation = CollectionsKt__IterablesKt.bodyAsTextLimited(httpResponse2, 65536, r8, c008712);
                    r82 = r8;
                    if (objExecuteMutation != obj2) {
                    }
                }
            }
            if (i2 == 3) {
                SessionSnapshot sessionSnapshot4 = c008712.L$3;
                String str7 = c008712.L$1;
                YouTubeClient youTubeClient6 = c008712.L$0;
                ResultKt.throwOnFailure(objExecuteMutation);
                youTubeClient4 = youTubeClient6;
                obj = null;
                str5 = str7;
                r8 = 0;
                sessionSnapshot2 = sessionSnapshot4;
                httpResponse2 = (HttpResponse) objExecuteMutation;
                c008712.L$0 = youTubeClient4;
                c008712.L$1 = str5;
                c008712.L$2 = r8;
                c008712.L$3 = sessionSnapshot2;
                c008712.L$4 = r8;
                c008712.L$5 = r8;
                c008712.L$6 = httpResponse2;
                c008712.label = 4;
                objExecuteMutation = CollectionsKt__IterablesKt.bodyAsTextLimited(httpResponse2, 65536, r8, c008712);
                r82 = r8;
                if (objExecuteMutation != obj2) {
                    SessionSnapshot sessionSnapshot5 = sessionSnapshot2;
                    String str8 = str5;
                    String str9 = (String) objExecuteMutation;
                    if (HttpStatusCodeKt.isSuccess(httpResponse2.getStatus())) {
                    }
                }
            }
            if (i2 != 4) {
                if (i2 == 5) {
                    ResultKt.throwOnFailure(objExecuteMutation);
                    return objExecuteMutation;
                }
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpResponse2 = c008712.L$6;
            sessionSnapshot2 = c008712.L$3;
            str5 = c008712.L$1;
            youTubeClient4 = c008712.L$0;
            ResultKt.throwOnFailure(objExecuteMutation);
            obj = null;
            r82 = 0;
            SessionSnapshot sessionSnapshot52 = sessionSnapshot2;
            String str82 = str5;
            String str92 = (String) objExecuteMutation;
            if (HttpStatusCodeKt.isSuccess(httpResponse2.getStatus())) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m((Object) IntIntPair$$ExternalSyntheticOutline0.m(httpResponse2.getStatus().getValue(), "Playlist thumbnail upload failed with HTTP "));
                return obj;
            }
            Json.Default r2 = Json.Default;
            r2.getClass();
            Function2 innerTube$addToPlaylist$2 = new InnerTube$addToPlaylist$2(this, youTubeClient4, str82, ((ImageUploadResponse) r2.decodeFromString(ImageUploadResponse.INSTANCE.serializer(), str92)).encryptedBlobId, null, (byte) 2);
            c008712.L$0 = r82;
            c008712.L$1 = r82;
            c008712.L$2 = r82;
            c008712.L$3 = r82;
            c008712.L$4 = r82;
            c008712.L$5 = r82;
            c008712.L$6 = r82;
            c008712.label = 5;
            Object objExecuteMutation2 = executeMutation("setPlaylistThumbnail:apply", sessionSnapshot52, innerTube$addToPlaylist$2, c008712);
            return objExecuteMutation2 == obj2 ? obj2 : objExecuteMutation2;
        }
        SessionSnapshot sessionSnapshot6 = c008712.L$3;
        bArr3 = c008712.L$2;
        str2 = c008712.L$1;
        youTubeClient2 = c008712.L$0;
        ResultKt.throwOnFailure(objExecuteMutation);
        sessionSnapshot = sessionSnapshot6;
        httpResponse = (HttpResponse) objExecuteMutation;
        obj = null;
        String str10 = httpResponse.getHeaders().get("X-Goog-Upload-Id");
        if (str10 == null) {
            str10 = httpResponse.getHeaders().get("X-Guploader-Uploadid");
        }
        c008712.L$0 = youTubeClient2;
        c008712.L$1 = str2;
        c008712.L$2 = bArr3;
        c008712.L$3 = sessionSnapshot;
        c008712.L$4 = httpResponse;
        c008712.L$5 = str10;
        c008712.label = 2;
        if (CollectionsKt__IterablesKt.bodyAsTextLimited(httpResponse, 65536, null, c008712) != obj2) {
            bArr2 = bArr3;
            str3 = str10;
            youTubeClient3 = youTubeClient2;
            str4 = str2;
            if (HttpStatusCodeKt.isSuccess(httpResponse.getStatus())) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
    
        if (((com.metrolist.innertubex.InnerTube.SessionSnapshot) r11.get()).generation != r5) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008a, code lost:
    
        r0.L$3 = r3;
        r0.label = 2;
        r13 = r12.invoke(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0092, code lost:
    
        if (r13 != r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0095, code lost:
    
        r10 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00bd, code lost:
    
        throw new java.util.concurrent.CancellationException("InnerTube session changed");
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00db A[EDGE_INSN: B:75:0x00db->B:61:0x00db BREAK  A[LOOP:2: B:53:0x00be->B:78:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object withSessionBoundRequest(SessionSnapshot sessionSnapshot, Function1 function1, Continuation continuation) throws Throwable {
        C00881 c00881;
        SessionBoundRequest sessionBoundRequest;
        List list;
        if (continuation instanceof C00881) {
            c00881 = (C00881) continuation;
            int i = c00881.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00881.label = i - Integer.MIN_VALUE;
            } else {
                c00881 = new C00881(continuation);
            }
        }
        Object objInvoke = c00881.result;
        int i2 = c00881.label;
        AtomicReference atomicReference = this.sessionBoundRequests;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(objInvoke);
                return objInvoke;
            }
            if (i2 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sessionBoundRequest = c00881.L$3;
            try {
                ResultKt.throwOnFailure(objInvoke);
                loop0: while (true) {
                    List list2 = (List) atomicReference.get();
                    if (!list2.contains(sessionBoundRequest)) {
                        break;
                    }
                    ArrayList arrayListMinus = CollectionsKt.minus(list2, sessionBoundRequest);
                    while (!atomicReference.compareAndSet(list2, arrayListMinus)) {
                        if (atomicReference.get() != list2) {
                            break;
                        }
                    }
                    break loop0;
                }
                return objInvoke;
            } catch (Throwable th) {
                th = th;
                loop2: while (true) {
                    list = (List) atomicReference.get();
                    if (!list.contains(sessionBoundRequest)) {
                    }
                }
                throw th;
            }
        }
        ResultKt.throwOnFailure(objInvoke);
        Job job = (Job) c00881.getContext().get(Job.Key.$$INSTANCE);
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (job != null) {
            SessionBoundRequest sessionBoundRequest2 = new SessionBoundRequest(sessionSnapshot, job);
            long j = sessionSnapshot.generation;
            loop4: while (true) {
                AtomicReference atomicReference2 = this.session;
                if (((SessionSnapshot) atomicReference2.get()).generation != j) {
                    throw new CancellationException("InnerTube session changed");
                }
                List list3 = (List) atomicReference.get();
                ArrayList arrayListPlus = CollectionsKt.plus(sessionBoundRequest2, list3);
                while (!atomicReference.compareAndSet(list3, arrayListPlus)) {
                    if (atomicReference.get() != list3) {
                        break;
                    }
                }
                try {
                    break loop4;
                } catch (Throwable th2) {
                    th = th2;
                    sessionBoundRequest = sessionBoundRequest2;
                    loop2: while (true) {
                        list = (List) atomicReference.get();
                        if (!list.contains(sessionBoundRequest)) {
                            ArrayList arrayListMinus2 = CollectionsKt.minus(list, sessionBoundRequest);
                            while (!atomicReference.compareAndSet(list, arrayListMinus2)) {
                                if (atomicReference.get() != list) {
                                    break;
                                }
                            }
                            break loop2;
                        }
                        break;
                    }
                    throw th;
                }
            }
        }
        c00881.label = 1;
        Object objInvoke2 = function1.invoke(c00881);
        if (objInvoke2 != obj) {
            return objInvoke2;
        }
        return obj;
    }
}
