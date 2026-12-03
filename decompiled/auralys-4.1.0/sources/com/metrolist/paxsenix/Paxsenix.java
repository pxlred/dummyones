package com.metrolist.paxsenix;

import android.content.Context;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.navigation.NavDeepLinkRequest;
import androidx.palette.graphics.ColorCutQuantizer;
import com.metrolist.paxsenix.models.AppleMusicArtwork;
import com.metrolist.paxsenix.models.AppleMusicResources;
import com.metrolist.paxsenix.models.AppleMusicSearchResponse;
import com.metrolist.paxsenix.models.AppleMusicSongAttributes;
import com.metrolist.paxsenix.models.AppleMusicSongData;
import com.metrolist.paxsenix.models.AppleMusicSongDetail;
import com.metrolist.paxsenix.models.AppleMusicSongsResult;
import com.metrolist.paxsenix.models.LyricsContent;
import com.metrolist.paxsenix.models.LyricsResponse;
import com.metrolist.paxsenix.models.SearchResult;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClient$$ExternalSyntheticLambda1;
import io.ktor.client.HttpClientKt;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.engine.okhttp.OkHttp;
import io.ktor.client.plugins.ClientRequestException;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.client.utils.CIOKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.reflect.TypeInfo;
import j$.net.URLEncoder;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.uuid.UuidKt;
import kotlinx.serialization.json.JsonImpl;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class Paxsenix {
    public static String appVersion = "Unknown";
    public static volatile NavDeepLinkRequest appleTokenManager;
    public static volatile HttpClient client;
    public static final Paxsenix INSTANCE = new Paxsenix();
    public static final JsonImpl appleJson = UuidKt.Json$default(new HttpClient$$ExternalSyntheticLambda1(5));
    public static final List titleCleanupPatterns = CollectionsKt__IterablesKt.listOf((Object[]) new Regex[]{new Regex("\\s*\\(.*?(official|video|audio|lyrics|lyric|visualizer|hd|hq|4k|remaster|remix|live|acoustic|version|edit|extended|radio|clean|explicit).*?\\)", 0), new Regex("\\s*\\[.*?(official|video|audio|lyrics|lyric|visualizer|hd|hq|4k|remaster|remix|live|acoustic|version|edit|extended|radio|clean|explicit).*?\\]", 0), new Regex("\\s*【.*?】"), new Regex("\\s*\\|.*$"), new Regex("\\s*-\\s*(official|video|audio|lyrics|lyric|visualizer).*$", 0), new Regex("\\s*\\(feat\\..*?\\)", 0), new Regex("\\s*\\(ft\\..*?\\)", 0), new Regex("\\s*feat\\..*$", 0), new Regex("\\s*ft\\..*$", 0), new Regex("\\s*\\([^)]*\\d{4}[^)]*\\)", 0)});
    public static final List artistSeparators = CollectionsKt__IterablesKt.listOf((Object[]) new String[]{" & ", " and ", ", ", " x ", " X ", " feat. ", " feat ", " ft. ", " ft ", " featuring ", " with "});

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.paxsenix.Paxsenix$getAllLyrics$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public String L$0;
        public String L$1;
        public Function1 L$3;
        public List L$7;
        public Object L$8;
        public Iterator L$9;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Paxsenix.this.getAllLyrics(null, null, 0, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.paxsenix.Paxsenix$search$1, reason: invalid class name and case insensitive filesystem */
    public final class C02241 extends ContinuationImpl {
        public String L$0;
        public Paxsenix L$1;
        public Paxsenix L$2;
        public int label;
        public /* synthetic */ Object result;

        public C02241(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Paxsenix.this.search(null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.paxsenix.Paxsenix$searchWithToken$1, reason: invalid class name and case insensitive filesystem */
    public final class C02251 extends ContinuationImpl {
        public JsonImpl L$4;
        public int label;
        public /* synthetic */ Object result;

        public C02251(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Paxsenix.this.searchWithToken(null, null, this);
        }
    }

    public static String cleanArtist(String str) {
        String string = StringsKt.trim(str).toString();
        Iterator it = artistSeparators.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (StringsKt.contains(string, str2, true)) {
                string = (String) StringsKt.split(string, new String[]{str2}, true, 2).get(0);
                break;
            }
        }
        return StringsKt.trim(string).toString();
    }

    public static String cleanTitle(String str) {
        String string = StringsKt.trim(str).toString();
        Iterator it = titleCleanupPatterns.iterator();
        while (it.hasNext()) {
            string = ((Regex) it.next()).replace(string, "");
        }
        return StringsKt.trim(string).toString();
    }

    public static int getQuality(String str) {
        if (StringsKt.isBlank(str)) {
            return 0;
        }
        if (StringsKt.contains(str, "<", false) && StringsKt.contains(str, ">", false) && (StringsKt.contains(str, "|", false) || StringsKt.contains(str, ServerSentEventKt.COLON, false))) {
            return 3;
        }
        Pattern patternCompile = Pattern.compile("<\\d{1,2}:\\d{2}\\.\\d{2,3}>");
        patternCompile.getClass();
        if (patternCompile.matcher(str).find()) {
            return 3;
        }
        Pattern patternCompile2 = Pattern.compile("\\[\\d\\d:\\d\\d\\.\\d{2,3}\\]");
        patternCompile2.getClass();
        if (patternCompile2.matcher(str).find()) {
            return 2;
        }
        Pattern patternCompile3 = Pattern.compile("^\\[bg:.*\\]", 8);
        patternCompile3.getClass();
        return patternCompile3.matcher(str).find() ? 2 : 1;
    }

    public static List scoreAndFilterResults(int i, String str, String str2, List list) {
        double d;
        List listListOf;
        int i2;
        int i3;
        int i4 = i * CIOKt.DEFAULT_HTTP_POOL_SIZE;
        Pattern patternCompile = Pattern.compile("\\s*\\(.*?\\)|\\s*\\[.*?\\]");
        patternCompile.getClass();
        str.getClass();
        String strReplaceAll = patternCompile.matcher(str).replaceAll("");
        strReplaceAll.getClass();
        Locale locale = Locale.ROOT;
        String lowerCase = strReplaceAll.toLowerCase(locale);
        lowerCase.getClass();
        String string = StringsKt.trim(lowerCase).toString();
        String lowerCase2 = cleanArtist(str2).toLowerCase(locale);
        lowerCase2.getClass();
        boolean zContains = StringsKt.contains(str, "mixed", true);
        boolean zContains2 = StringsKt.contains(str, "remix", true);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SearchResult searchResult = (SearchResult) it.next();
            String str3 = searchResult.trackName;
            if (str3 == null && (str3 = searchResult.songName) == null) {
                str3 = "";
            }
            String str4 = searchResult.artistName;
            if (str4 == null) {
                str4 = "";
            }
            Integer num = searchResult.duration;
            if (num != null) {
                int iAbs = Math.abs(num.intValue() - i4);
                d = iAbs <= 2000 ? 100.0d : iAbs <= 5000 ? 50.0d : iAbs <= 10000 ? 10.0d : -50.0d;
            } else {
                d = 0.0d;
            }
            String strReplaceAll2 = patternCompile.matcher(str3).replaceAll("");
            strReplaceAll2.getClass();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = strReplaceAll2.toLowerCase(locale2);
            lowerCase3.getClass();
            String string2 = StringsKt.trim(lowerCase3).toString();
            boolean z = zContains2;
            if (Intrinsics.areEqual(string2, string)) {
                d += 80.0d;
            } else if (StringsKt.contains(string2, string, false) || StringsKt.contains(string, string2, false)) {
                d += 40.0d;
            }
            boolean zContains3 = StringsKt.contains(str3, "mixed", true);
            boolean zContains4 = StringsKt.contains(str3, "remix", true);
            if (zContains3 && !zContains) {
                d -= 60.0d;
            }
            if (zContains4 && !z) {
                d -= 40.0d;
            }
            String lowerCase4 = str4.toLowerCase(locale2);
            lowerCase4.getClass();
            if (StringsKt.contains(lowerCase4, lowerCase2, false)) {
                d += 50.0d;
                i3 = 0;
                i2 = i4;
            } else {
                Pattern patternCompile2 = Pattern.compile("\\s+");
                patternCompile2.getClass();
                StringsKt.requireNonNegativeLimit(0);
                Matcher matcher = patternCompile2.matcher(lowerCase2);
                if (matcher.find()) {
                    ArrayList arrayList2 = new ArrayList(10);
                    int iEnd = 0;
                    do {
                        arrayList2.add(lowerCase2.subSequence(iEnd, matcher.start()).toString());
                        iEnd = matcher.end();
                    } while (matcher.find());
                    arrayList2.add(lowerCase2.subSequence(iEnd, lowerCase2.length()).toString());
                    listListOf = arrayList2;
                } else {
                    listListOf = CollectionsKt__IterablesKt.listOf(lowerCase2.toString());
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : listListOf) {
                    int i5 = i4;
                    if (((String) obj).length() > 2) {
                        arrayList3.add(obj);
                    }
                    i4 = i5;
                }
                i2 = i4;
                if (arrayList3.isEmpty()) {
                    i3 = 0;
                } else {
                    int size = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        i3 = 0;
                        if (StringsKt.contains(lowerCase4, (String) obj2, false)) {
                            d += 25.0d;
                            break;
                        }
                    }
                    i3 = 0;
                }
            }
            Timber.Forest.getClass();
            ConnectionPool.v(new Object[i3]);
            arrayList.add(new Pair(searchResult, Double.valueOf(d)));
            i4 = i2;
            zContains2 = z;
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new ColorCutQuantizer.AnonymousClass1((byte) 17));
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : listSortedWith) {
            if (((Number) ((Pair) obj3).second).doubleValue() > 0.0d) {
                arrayList4.add(obj3);
            }
        }
        return CollectionsKt.take(arrayList4, 10);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:105|(1:(1:(3:12|13|(7:32|(5:37|106|38|42|(2:44|119))|(2:49|120)|(2:54|121)|(2:59|122)|60|(2:62|(8:64|(2:67|65)|108|68|(3:70|(3:110|72|113)(1:112)|111)|109|73|123)(5:74|(6:77|(1:79)(2:80|(1:82)(1:83))|84|(2:86|(2:88|(2:90|115)(1:118))(1:117))(1:116)|91|75)|114|92|124))(2:93|94))(2:95|96))(2:15|16))(2:17|18))(3:20|21|(3:23|(1:25)|30)(2:97|98))|26|103|27|28) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0092, code lost:
    
        if (r1 == r3) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: fetchLyricsForTrack-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m1531fetchLyricsForTrackgIAlus(String str, ContinuationImpl continuationImpl) {
        Paxsenix$fetchLyricsForTrack$1 paxsenix$fetchLyricsForTrack$1;
        String lrc;
        Paxsenix paxsenix = this;
        if (continuationImpl instanceof Paxsenix$fetchLyricsForTrack$1) {
            paxsenix$fetchLyricsForTrack$1 = (Paxsenix$fetchLyricsForTrack$1) continuationImpl;
            int i = paxsenix$fetchLyricsForTrack$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                paxsenix$fetchLyricsForTrack$1.label = i - Integer.MIN_VALUE;
            } else {
                paxsenix$fetchLyricsForTrack$1 = new Paxsenix$fetchLyricsForTrack$1(paxsenix, continuationImpl);
            }
        }
        Object objExecute = paxsenix$fetchLyricsForTrack$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = paxsenix$fetchLyricsForTrack$1.label;
        TypeReference typeReferenceTypeOf = null;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objExecute);
                Timber.Forest.getClass();
                ConnectionPool.d(new Object[0]);
                HttpClient httpClient = client;
                if (httpClient == null) {
                    throw new IllegalStateException("Paxsenix.init() must be called before using Paxsenix");
                }
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, "/apple-music/lyrics");
                UtilsKt.parameter(httpRequestBuilder, "id", str);
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                paxsenix$fetchLyricsForTrack$1.L$1 = paxsenix;
                paxsenix$fetchLyricsForTrack$1.label = 1;
                objExecute = httpStatement.execute(paxsenix$fetchLyricsForTrack$1);
                if (objExecute == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                paxsenix = paxsenix$fetchLyricsForTrack$1.L$1;
                ResultKt.throwOnFailure(objExecute);
                if (objExecute == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.metrolist.paxsenix.models.LyricsResponse");
                }
                LyricsResponse lyricsResponse = (LyricsResponse) objExecute;
                String str2 = lyricsResponse.plain;
                String str3 = lyricsResponse.elrc;
                String str4 = lyricsResponse.elrcMultiPerson;
                String str5 = lyricsResponse.ttmlContent;
                List<LyricsContent> list = lyricsResponse.content;
                String str6 = lyricsResponse.type;
                Timber.Forest.getClass();
                ConnectionPool.d(new Object[0]);
                if (str5 != null && !StringsKt.isBlank(str5)) {
                    paxsenix.getClass();
                    try {
                        lrc = StringsKt__IndentKt.toLRC(StringsKt__IndentKt.parseTTML(str5));
                    } catch (Exception e) {
                        ConnectionPool connectionPool = Timber.Forest;
                        e.getMessage();
                        connectionPool.getClass();
                        ConnectionPool.e$1(new Object[0]);
                        lrc = "";
                    }
                    if (lrc.length() > 0) {
                        ConnectionPool.d(new Object[0]);
                        return lrc;
                    }
                }
                if (str4 != null && !StringsKt.isBlank(str4)) {
                    ConnectionPool.d(new Object[0]);
                    return str4;
                }
                if (str3 != null && !StringsKt.isBlank(str3)) {
                    ConnectionPool.d(new Object[0]);
                    return str3;
                }
                if (str2 != null && !StringsKt.isBlank(str2)) {
                    ConnectionPool.d(new Object[0]);
                    return str2;
                }
                if (list.isEmpty()) {
                    throw new IllegalStateException("No lyrics found");
                }
                boolean zAreEqual = Intrinsics.areEqual(str6, "Syllable");
                ConnectionPool.d(new Object[0]);
                byte b = 10;
                if (!zAreEqual) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(CollectionsKt.joinToString$default(((LyricsContent) it.next()).text, ServerSentEventKt.SPACE, null, null, new HttpClient$$ExternalSyntheticLambda1(b), 30));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        if (!StringsKt.isBlank((String) obj)) {
                            arrayList2.add(obj);
                        }
                    }
                    String strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, "\n", null, null, null, 62);
                    ConnectionPool connectionPool2 = Timber.Forest;
                    list.size();
                    connectionPool2.getClass();
                    ConnectionPool.d(new Object[0]);
                    return strJoinToString$default;
                }
                StringBuilder sb = new StringBuilder();
                for (LyricsContent lyricsContent : list) {
                    long j = lyricsContent.timestamp;
                    long j2 = (j / 1000) / 60;
                    long j3 = (j / 1000) % 60;
                    long j4 = (j % 1000) / 10;
                    String str7 = lyricsContent.background ? "{bg}" : lyricsContent.oppositeTurn ? "{agent:v2}" : "{agent:v1}";
                    String strJoinToString$default2 = CollectionsKt.joinToString$default(lyricsContent.text, ServerSentEventKt.SPACE, null, null, new HttpClient$$ExternalSyntheticLambda1((byte) 11), 30);
                    if (!StringsKt.isBlank(strJoinToString$default2)) {
                        sb.append(String.format(Locale.US, "[%02d:%02d.%02d]%s%s", Arrays.copyOf(new Object[]{new Long(j2), new Long(j3), new Long(j4), str7, strJoinToString$default2}, 5)));
                        sb.append('\n');
                        if (!lyricsContent.text.isEmpty()) {
                            String strJoinToString$default3 = CollectionsKt.joinToString$default(lyricsContent.text, "|", null, null, new HttpClient$$ExternalSyntheticLambda1((byte) 12), 30);
                            if (strJoinToString$default3.length() > 0) {
                                sb.append("<" + strJoinToString$default3 + ">");
                                sb.append('\n');
                            }
                        }
                    }
                }
                String string = sb.toString();
                ConnectionPool connectionPool3 = Timber.Forest;
                list.size();
                connectionPool3.getClass();
                ConnectionPool.d(new Object[0]);
                return string;
            }
            paxsenix = paxsenix$fetchLyricsForTrack$1.L$1;
            ResultKt.throwOnFailure(objExecute);
            HttpClientCall call = ((HttpResponse) objExecute).getCall();
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(LyricsResponse.class);
            typeReferenceTypeOf = Reflection.typeOf(LyricsResponse.class);
            TypeInfo typeInfo = new TypeInfo((KClass<?>) orCreateKotlinClass, false, (KType) typeReferenceTypeOf);
            paxsenix$fetchLyricsForTrack$1.L$1 = paxsenix;
            paxsenix$fetchLyricsForTrack$1.label = 2;
            objExecute = call.bodyNullable(typeInfo, paxsenix$fetchLyricsForTrack$1);
        } catch (Throwable th) {
            return new Result.Failure(th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0116, code lost:
    
        if (r14 == r5) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:48:0x0129, B:30:0x00d6], limit reached: 55 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0152 A[LOOP:0: B:51:0x014c->B:53:0x0152, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v13, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.metrolist.paxsenix.Paxsenix] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00a5 -> B:23:0x00aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0116 -> B:40:0x0119). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getAllLyrics(String str, String str2, int i, Function1 function1, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        EmptyList emptyList;
        String str3;
        Iterator it;
        Function1 function12;
        int i2;
        Iterator it2;
        List list;
        int i3;
        Function1 function13;
        Iterator it3;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object obj = anonymousClass1.result;
        int i5 = anonymousClass1.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            String strCleanTitle = cleanTitle(str);
            Iterator it4 = CollectionsKt__IterablesKt.listOf((Object[]) new String[]{Fragment$5$$ExternalSyntheticOutline0.m(strCleanTitle, ServerSentEventKt.SPACE, cleanArtist(str2)), strCleanTitle}).iterator();
            emptyList = EmptyList.INSTANCE;
            str3 = str2;
            it = it4;
            function12 = function1;
            i2 = i;
            if (it.hasNext()) {
            }
            ArrayList arrayList = new ArrayList();
            it2 = CollectionsKt.take(emptyList, 5).iterator();
            list = arrayList;
            i3 = i2;
            function13 = function12;
            if (it2.hasNext()) {
            }
            it3 = CollectionsKt.sortedWith(list, new ColorCutQuantizer.AnonymousClass1((byte) 16)).iterator();
            while (it3.hasNext()) {
            }
            return Unit.INSTANCE;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = anonymousClass1.I$0;
            it2 = anonymousClass1.L$9;
            list = (List) anonymousClass1.L$8;
            function13 = anonymousClass1.L$3;
            ResultKt.throwOnFailure(obj);
            Object objM1531fetchLyricsForTrackgIAlus = ((Result) obj).value;
            if (objM1531fetchLyricsForTrackgIAlus instanceof Result.Failure) {
                objM1531fetchLyricsForTrackgIAlus = null;
            }
            String str4 = (String) objM1531fetchLyricsForTrackgIAlus;
            if (str4 != null && str4.length() > 0) {
                int quality = getQuality(str4);
                list.add(new Pair(str4, new Integer(quality)));
                if (quality != 3) {
                }
                it3 = CollectionsKt.sortedWith(list, new ColorCutQuantizer.AnonymousClass1((byte) 16)).iterator();
                while (it3.hasNext()) {
                    function13.invoke((String) ((Pair) it3.next()).first);
                }
                return Unit.INSTANCE;
            }
            if (it2.hasNext()) {
                SearchResult searchResult = (SearchResult) ((Pair) it2.next()).first;
                ConnectionPool connectionPool = Timber.Forest;
                String str5 = searchResult.trackName;
                if (str5 == null && (str5 = searchResult.songName) == null) {
                    str5 = "";
                }
                "Trying lyrics for: ".concat(str5);
                connectionPool.getClass();
                ConnectionPool.d(new Object[0]);
                String str6 = searchResult.id;
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$3 = function13;
                anonymousClass1.L$7 = null;
                anonymousClass1.L$8 = list;
                anonymousClass1.L$9 = it2;
                anonymousClass1.I$0 = i3;
                anonymousClass1.label = 2;
                objM1531fetchLyricsForTrackgIAlus = m1531fetchLyricsForTrackgIAlus(str6, anonymousClass1);
            }
            it3 = CollectionsKt.sortedWith(list, new ColorCutQuantizer.AnonymousClass1((byte) 16)).iterator();
            while (it3.hasNext()) {
            }
            return Unit.INSTANCE;
        }
        int i6 = anonymousClass1.I$0;
        it = (Iterator) anonymousClass1.L$8;
        ?? r12 = anonymousClass1.L$7;
        Function1 function14 = anonymousClass1.L$3;
        String str7 = anonymousClass1.L$1;
        String str8 = anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        i2 = i6;
        str = str8;
        EmptyList emptyList2 = r12;
        str3 = str7;
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Function1 function15 = function14;
        List list2 = (List) obj;
        if (!list2.isEmpty()) {
            ?? ScoreAndFilterResults = scoreAndFilterResults(i2, str, str3, list2);
            if (!ScoreAndFilterResults.isEmpty()) {
                AnonymousClass1 anonymousClass13 = anonymousClass12;
                emptyList = ScoreAndFilterResults;
                function12 = function15;
                anonymousClass1 = anonymousClass13;
                ArrayList arrayList2 = new ArrayList();
                it2 = CollectionsKt.take(emptyList, 5).iterator();
                list = arrayList2;
                i3 = i2;
                function13 = function12;
                if (it2.hasNext()) {
                }
                it3 = CollectionsKt.sortedWith(list, new ColorCutQuantizer.AnonymousClass1((byte) 16)).iterator();
                while (it3.hasNext()) {
                }
                return Unit.INSTANCE;
            }
        }
        function12 = function15;
        anonymousClass1 = anonymousClass12;
        emptyList = emptyList2;
        if (it.hasNext()) {
            String str9 = (String) it.next();
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = str3;
            anonymousClass1.L$3 = function12;
            anonymousClass1.L$7 = emptyList;
            anonymousClass1.L$8 = it;
            anonymousClass1.L$9 = null;
            anonymousClass1.I$0 = i2;
            anonymousClass1.label = 1;
            Object objSearch = search(str9, anonymousClass1);
            if (objSearch != coroutineSingletons) {
                AnonymousClass1 anonymousClass14 = anonymousClass1;
                function15 = function12;
                obj = objSearch;
                emptyList2 = emptyList;
                anonymousClass12 = anonymousClass14;
                List list22 = (List) obj;
                if (!list22.isEmpty()) {
                }
                function12 = function15;
                anonymousClass1 = anonymousClass12;
                emptyList = emptyList2;
                if (it.hasNext()) {
                }
            }
            return coroutineSingletons;
        }
        ArrayList arrayList22 = new ArrayList();
        it2 = CollectionsKt.take(emptyList, 5).iterator();
        list = arrayList22;
        i3 = i2;
        function13 = function12;
        if (it2.hasNext()) {
        }
        it3 = CollectionsKt.sortedWith(list, new ColorCutQuantizer.AnonymousClass1((byte) 16)).iterator();
        while (it3.hasNext()) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0179, code lost:
    
        if (r1 == r10) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e1 A[Catch: all -> 0x01e2, TryCatch #0 {all -> 0x01e2, blocks: (B:13:0x003e, B:48:0x017c, B:51:0x0181, B:43:0x013e, B:45:0x0144, B:64:0x01ac, B:66:0x01b9, B:54:0x0186, B:57:0x018d, B:59:0x01a2, B:18:0x0063, B:36:0x0114, B:38:0x011c, B:28:0x00db, B:30:0x00e1, B:32:0x00ed, B:40:0x0125, B:42:0x012b, B:68:0x01d0, B:69:0x01e1, B:21:0x0071, B:23:0x00a6, B:26:0x00ad, B:27:0x00c8), top: B:73:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011c A[Catch: all -> 0x01e2, TryCatch #0 {all -> 0x01e2, blocks: (B:13:0x003e, B:48:0x017c, B:51:0x0181, B:43:0x013e, B:45:0x0144, B:64:0x01ac, B:66:0x01b9, B:54:0x0186, B:57:0x018d, B:59:0x01a2, B:18:0x0063, B:36:0x0114, B:38:0x011c, B:28:0x00db, B:30:0x00e1, B:32:0x00ed, B:40:0x0125, B:42:0x012b, B:68:0x01d0, B:69:0x01e1, B:21:0x0071, B:23:0x00a6, B:26:0x00ad, B:27:0x00c8), top: B:73:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012b A[Catch: all -> 0x01e2, TryCatch #0 {all -> 0x01e2, blocks: (B:13:0x003e, B:48:0x017c, B:51:0x0181, B:43:0x013e, B:45:0x0144, B:64:0x01ac, B:66:0x01b9, B:54:0x0186, B:57:0x018d, B:59:0x01a2, B:18:0x0063, B:36:0x0114, B:38:0x011c, B:28:0x00db, B:30:0x00e1, B:32:0x00ed, B:40:0x0125, B:42:0x012b, B:68:0x01d0, B:69:0x01e1, B:21:0x0071, B:23:0x00a6, B:26:0x00ad, B:27:0x00c8), top: B:73:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0144 A[Catch: all -> 0x01e2, TryCatch #0 {all -> 0x01e2, blocks: (B:13:0x003e, B:48:0x017c, B:51:0x0181, B:43:0x013e, B:45:0x0144, B:64:0x01ac, B:66:0x01b9, B:54:0x0186, B:57:0x018d, B:59:0x01a2, B:18:0x0063, B:36:0x0114, B:38:0x011c, B:28:0x00db, B:30:0x00e1, B:32:0x00ed, B:40:0x0125, B:42:0x012b, B:68:0x01d0, B:69:0x01e1, B:21:0x0071, B:23:0x00a6, B:26:0x00ad, B:27:0x00c8), top: B:73:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ac A[Catch: all -> 0x01e2, TryCatch #0 {all -> 0x01e2, blocks: (B:13:0x003e, B:48:0x017c, B:51:0x0181, B:43:0x013e, B:45:0x0144, B:64:0x01ac, B:66:0x01b9, B:54:0x0186, B:57:0x018d, B:59:0x01a2, B:18:0x0063, B:36:0x0114, B:38:0x011c, B:28:0x00db, B:30:0x00e1, B:32:0x00ed, B:40:0x0125, B:42:0x012b, B:68:0x01d0, B:69:0x01e1, B:21:0x0071, B:23:0x00a6, B:26:0x00ad, B:27:0x00c8), top: B:73:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b9 A[Catch: all -> 0x01e2, TryCatch #0 {all -> 0x01e2, blocks: (B:13:0x003e, B:48:0x017c, B:51:0x0181, B:43:0x013e, B:45:0x0144, B:64:0x01ac, B:66:0x01b9, B:54:0x0186, B:57:0x018d, B:59:0x01a2, B:18:0x0063, B:36:0x0114, B:38:0x011c, B:28:0x00db, B:30:0x00e1, B:32:0x00ed, B:40:0x0125, B:42:0x012b, B:68:0x01d0, B:69:0x01e1, B:21:0x0071, B:23:0x00a6, B:26:0x00ad, B:27:0x00c8), top: B:73:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d0 A[Catch: all -> 0x01e2, TryCatch #0 {all -> 0x01e2, blocks: (B:13:0x003e, B:48:0x017c, B:51:0x0181, B:43:0x013e, B:45:0x0144, B:64:0x01ac, B:66:0x01b9, B:54:0x0186, B:57:0x018d, B:59:0x01a2, B:18:0x0063, B:36:0x0114, B:38:0x011c, B:28:0x00db, B:30:0x00e1, B:32:0x00ed, B:40:0x0125, B:42:0x012b, B:68:0x01d0, B:69:0x01e1, B:21:0x0071, B:23:0x00a6, B:26:0x00ad, B:27:0x00c8), top: B:73:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.Iterator] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0111 -> B:36:0x0114). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0179 -> B:48:0x017c). Please report as a decompilation issue!!! */
    /* renamed from: getLyrics-yxL6bBk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m1532getLyricsyxL6bBk(int i, String str, String str2, String str3, ContinuationImpl continuationImpl) {
        Paxsenix$getLyrics$1 paxsenix$getLyrics$1;
        Paxsenix paxsenix;
        String str4;
        List listScoreAndFilterResults;
        Paxsenix$getLyrics$1 paxsenix$getLyrics$12;
        String str5;
        ListIterator listIterator;
        int i2;
        Iterator it;
        Paxsenix paxsenix2;
        String str6;
        Ref$IntRef ref$IntRef;
        if (continuationImpl instanceof Paxsenix$getLyrics$1) {
            paxsenix$getLyrics$1 = (Paxsenix$getLyrics$1) continuationImpl;
            int i3 = paxsenix$getLyrics$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                paxsenix$getLyrics$1.label = i3 - Integer.MIN_VALUE;
                paxsenix = this;
            } else {
                paxsenix = this;
                paxsenix$getLyrics$1 = new Paxsenix$getLyrics$1(paxsenix, continuationImpl);
            }
        }
        Object obj = paxsenix$getLyrics$1.result;
        int i4 = paxsenix$getLyrics$1.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                String strCleanTitle = cleanTitle(str);
                String strCleanArtist = cleanArtist(str2);
                Timber.Forest.getClass();
                ConnectionPool.d(new Object[0]);
                ConnectionPool.d(new Object[0]);
                ListBuilder listBuilderCreateListBuilder = CollectionsKt__IterablesKt.createListBuilder();
                listBuilderCreateListBuilder.add(strCleanTitle + ServerSentEventKt.SPACE + strCleanArtist);
                listBuilderCreateListBuilder.add(strCleanTitle);
                if (str3 != null && !StringsKt.isBlank(str3)) {
                    listBuilderCreateListBuilder.add(strCleanTitle + ServerSentEventKt.SPACE + strCleanArtist + ServerSentEventKt.SPACE + str3);
                }
                ListBuilder listBuilderBuild = CollectionsKt__IterablesKt.build(listBuilderCreateListBuilder);
                str4 = str2;
                listScoreAndFilterResults = EmptyList.INSTANCE;
                paxsenix$getLyrics$12 = paxsenix$getLyrics$1;
                str5 = str;
                listIterator = listBuilderBuild.listIterator(0);
                i2 = i;
                while (listIterator.hasNext()) {
                }
                if (!listScoreAndFilterResults.isEmpty()) {
                }
            } else if (i4 == 1) {
                i2 = paxsenix$getLyrics$1.I$0;
                ?? r2 = (Iterator) paxsenix$getLyrics$1.L$7;
                List list = paxsenix$getLyrics$1.L$6;
                Paxsenix paxsenix3 = paxsenix$getLyrics$1.L$3;
                String str7 = paxsenix$getLyrics$1.L$1;
                String str8 = paxsenix$getLyrics$1.L$0;
                ResultKt.throwOnFailure(obj);
                Paxsenix$getLyrics$1 paxsenix$getLyrics$13 = paxsenix$getLyrics$1;
                listIterator = r2;
                str4 = str7;
                listScoreAndFilterResults = list;
                paxsenix = paxsenix3;
                paxsenix$getLyrics$12 = paxsenix$getLyrics$13;
                List list2 = (List) obj;
                if (!list2.isEmpty()) {
                    paxsenix.getClass();
                    listScoreAndFilterResults = scoreAndFilterResults(i2, str8, str4, list2);
                }
                str5 = str8;
                while (listIterator.hasNext()) {
                    String str9 = (String) listIterator.next();
                    if (listScoreAndFilterResults.isEmpty()) {
                        Timber.Forest.getClass();
                        ConnectionPool.d(new Object[0]);
                        paxsenix$getLyrics$12.L$0 = str5;
                        paxsenix$getLyrics$12.L$1 = str4;
                        paxsenix$getLyrics$12.L$3 = paxsenix;
                        paxsenix$getLyrics$12.L$6 = listScoreAndFilterResults;
                        paxsenix$getLyrics$12.L$7 = listIterator;
                        paxsenix$getLyrics$12.L$8 = null;
                        paxsenix$getLyrics$12.L$9 = null;
                        paxsenix$getLyrics$12.I$0 = i2;
                        paxsenix$getLyrics$12.label = 1;
                        Object objSearch = paxsenix.search(str9, paxsenix$getLyrics$12);
                        if (objSearch == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        str8 = str5;
                        obj = objSearch;
                        List list22 = (List) obj;
                        if (!list22.isEmpty()) {
                        }
                        str5 = str8;
                        while (listIterator.hasNext()) {
                        }
                    }
                }
                if (!listScoreAndFilterResults.isEmpty()) {
                    Timber.Forest.getClass();
                    ConnectionPool.w(new Object[0]);
                    throw new IllegalStateException("No tracks found on Paxsenix");
                }
                Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                it = CollectionsKt.take(listScoreAndFilterResults, 10).iterator();
                paxsenix2 = paxsenix;
                paxsenix$getLyrics$1 = paxsenix$getLyrics$12;
                str6 = null;
                ref$IntRef = ref$IntRef2;
                if (it.hasNext()) {
                }
                if (str6 == null) {
                }
            } else {
                if (i4 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = paxsenix$getLyrics$1.I$0;
                it = paxsenix$getLyrics$1.L$9;
                ref$IntRef = paxsenix$getLyrics$1.L$8;
                str6 = (String) paxsenix$getLyrics$1.L$7;
                paxsenix2 = paxsenix$getLyrics$1.L$3;
                ResultKt.throwOnFailure(obj);
                Object objM1531fetchLyricsForTrackgIAlus = ((Result) obj).value;
                if (objM1531fetchLyricsForTrackgIAlus instanceof Result.Failure) {
                    objM1531fetchLyricsForTrackgIAlus = null;
                }
                String str10 = (String) objM1531fetchLyricsForTrackgIAlus;
                if (str10 != null && str10.length() != 0) {
                    paxsenix2.getClass();
                    int quality = getQuality(str10);
                    Timber.Forest.getClass();
                    ConnectionPool.d(new Object[0]);
                    int i5 = ref$IntRef.element;
                    if (quality > i5) {
                        ref$IntRef.element = quality;
                        str6 = str10;
                    } else {
                        quality = i5;
                    }
                    if (quality != 3) {
                    }
                    if (str6 == null) {
                        Timber.Forest.getClass();
                        ConnectionPool.w(new Object[0]);
                        return new Result.Failure(new IllegalStateException("No lyrics available from Paxsenix"));
                    }
                    ConnectionPool connectionPool = Timber.Forest;
                    int i6 = ref$IntRef.element;
                    connectionPool.getClass();
                    ConnectionPool.d(new Object[0]);
                    return str6;
                }
                if (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    SearchResult searchResult = (SearchResult) pair.first;
                    ((Number) pair.second).doubleValue();
                    ConnectionPool connectionPool2 = Timber.Forest;
                    String str11 = searchResult.trackName;
                    String str12 = searchResult.id;
                    connectionPool2.getClass();
                    ConnectionPool.d(new Object[0]);
                    paxsenix$getLyrics$1.L$0 = null;
                    paxsenix$getLyrics$1.L$1 = null;
                    paxsenix$getLyrics$1.L$3 = paxsenix2;
                    paxsenix$getLyrics$1.L$6 = null;
                    paxsenix$getLyrics$1.L$7 = str6;
                    paxsenix$getLyrics$1.L$8 = ref$IntRef;
                    paxsenix$getLyrics$1.L$9 = it;
                    paxsenix$getLyrics$1.I$0 = i2;
                    paxsenix$getLyrics$1.label = 2;
                    objM1531fetchLyricsForTrackgIAlus = paxsenix2.m1531fetchLyricsForTrackgIAlus(str12, paxsenix$getLyrics$1);
                }
                if (str6 == null) {
                }
            }
        } catch (Throwable th) {
            return new Result.Failure(th);
        }
    }

    public final NavDeepLinkRequest getTokenManager() {
        NavDeepLinkRequest navDeepLinkRequest;
        NavDeepLinkRequest navDeepLinkRequest2 = appleTokenManager;
        if (navDeepLinkRequest2 != null) {
            return navDeepLinkRequest2;
        }
        synchronized (this) {
            try {
                navDeepLinkRequest = appleTokenManager;
                if (navDeepLinkRequest == null) {
                    HttpClient httpClient = client;
                    if (httpClient == null) {
                        throw new IllegalStateException("Paxsenix.init() must be called before using Paxsenix");
                    }
                    navDeepLinkRequest = new NavDeepLinkRequest(httpClient);
                    appleTokenManager = navDeepLinkRequest;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return navDeepLinkRequest;
    }

    public final void init(Context context) {
        String str;
        context.getClass();
        if (client != null) {
            return;
        }
        synchronized (this) {
            if (client != null) {
                return;
            }
            try {
                str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                if (str == null) {
                    str = "Unknown";
                }
            } catch (Exception unused) {
                Timber.Forest.getClass();
                ConnectionPool.e$1(new Object[0]);
                str = "Unknown";
            }
            appVersion = str;
            Timber.Forest.getClass();
            ConnectionPool.d(new Object[0]);
            client = HttpClientKt.HttpClient(OkHttp.INSTANCE, new HttpClient$$ExternalSyntheticLambda1((byte) 6));
            ConnectionPool.d(new Object[0]);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ec, code lost:
    
        if (r12 != r9) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object search(String str, ContinuationImpl continuationImpl) {
        C02241 c02241;
        Object failure;
        Object failure2;
        Throwable thM1866exceptionOrNullimpl;
        Paxsenix paxsenix;
        if (continuationImpl instanceof C02241) {
            c02241 = (C02241) continuationImpl;
            int i = c02241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02241.label = i - Integer.MIN_VALUE;
            } else {
                c02241 = new C02241(continuationImpl);
            }
        }
        Object token = c02241.result;
        int i2 = c02241.label;
        Object obj = EmptyList.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
            } catch (Throwable th) {
                failure2 = new Result.Failure(th);
            }
        } catch (Throwable th2) {
            failure = new Result.Failure(th2);
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(token);
            Timber.Forest.getClass();
            ConnectionPool.d(new Object[0]);
            NavDeepLinkRequest tokenManager = getTokenManager();
            c02241.L$0 = str;
            c02241.L$1 = this;
            c02241.label = 1;
            token = tokenManager.getToken(c02241);
            if (token == coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            this = c02241.L$1;
            str = c02241.L$0;
            ResultKt.throwOnFailure(token);
        } else {
            if (i2 == 2) {
                str = c02241.L$0;
                ResultKt.throwOnFailure(token);
                failure2 = (List) token;
                thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(failure2);
                if (thM1866exceptionOrNullimpl != null) {
                    return failure2;
                }
                if (!(thM1866exceptionOrNullimpl instanceof ClientRequestException) || ((ClientRequestException) thM1866exceptionOrNullimpl).getResponse().getStatus().getValue() != 401) {
                    ConnectionPool connectionPool = Timber.Forest;
                    thM1866exceptionOrNullimpl.getMessage();
                    connectionPool.getClass();
                    ConnectionPool.e$1(new Object[0]);
                    return obj;
                }
                paxsenix = INSTANCE;
                paxsenix.getTokenManager().action = null;
                Timber.Forest.getClass();
                ConnectionPool.d(new Object[0]);
                NavDeepLinkRequest tokenManager2 = paxsenix.getTokenManager();
                c02241.L$0 = str;
                c02241.L$1 = null;
                c02241.L$2 = paxsenix;
                c02241.label = 3;
                token = tokenManager2.getToken(c02241);
                if (token != coroutineSingletons) {
                    c02241.L$0 = null;
                    c02241.L$1 = null;
                    c02241.L$2 = null;
                    c02241.label = 4;
                    token = paxsenix.searchWithToken((String) token, str, c02241);
                }
                return coroutineSingletons;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(token);
                failure = (List) token;
                Throwable thM1866exceptionOrNullimpl2 = Result.m1866exceptionOrNullimpl(failure);
                if (thM1866exceptionOrNullimpl2 == null) {
                    obj = failure;
                } else {
                    ConnectionPool connectionPool2 = Timber.Forest;
                    thM1866exceptionOrNullimpl2.getMessage();
                    connectionPool2.getClass();
                    ConnectionPool.e$1(new Object[0]);
                }
                obj = (List) obj;
                return obj;
            }
            paxsenix = c02241.L$2;
            str = c02241.L$0;
            ResultKt.throwOnFailure(token);
            c02241.L$0 = null;
            c02241.L$1 = null;
            c02241.L$2 = null;
            c02241.label = 4;
            token = paxsenix.searchWithToken((String) token, str, c02241);
        }
        c02241.L$0 = str;
        c02241.L$1 = null;
        c02241.L$2 = null;
        c02241.label = 2;
        token = this.searchWithToken((String) token, str, c02241);
        if (token == coroutineSingletons) {
            return coroutineSingletons;
        }
        failure2 = (List) token;
        thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(failure2);
        if (thM1866exceptionOrNullimpl != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016d A[LOOP:1: B:59:0x016b->B:60:0x016d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.Serializable, kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable searchWithToken(String str, String str2, ContinuationImpl continuationImpl) throws UnsupportedEncodingException {
        C02251 c02251;
        JsonImpl jsonImpl;
        AppleMusicSongsResult appleMusicSongsResult;
        List<AppleMusicSongData> list;
        int size;
        int i;
        SearchResult searchResult;
        Map map;
        AppleMusicSongDetail appleMusicSongDetail;
        String str3;
        ?? arrayList = EmptyList.INSTANCE;
        if (continuationImpl instanceof C02251) {
            c02251 = (C02251) continuationImpl;
            int i2 = c02251.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02251.label = i2 - Integer.MIN_VALUE;
            } else {
                c02251 = new C02251(continuationImpl);
            }
        }
        Object objExecute = c02251.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = c02251.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objExecute);
                String strEncode = URLEncoder.encode(str2, "UTF-8");
                HttpClient httpClient = client;
                if (httpClient == null) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Paxsenix.init() must be called before using Paxsenix");
                    return null;
                }
                String strM = IntIntPair$$ExternalSyntheticOutline0.m("https://amp-api.music.apple.com/v1/catalog/us/search?term=", strEncode, "&types=songs&limit=25&l=en-US&platform=web&format[resources]=map&include[songs]=artists&extend=artistUrl");
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, strM);
                UtilsKt.header(httpRequestBuilder, HttpHeaders.Authorization, "Bearer " + str);
                UtilsKt.header(httpRequestBuilder, HttpHeaders.Origin, "https://music.apple.com");
                UtilsKt.header(httpRequestBuilder, HttpHeaders.Referrer, "https://music.apple.com/");
                UtilsKt.header(httpRequestBuilder, HttpHeaders.UserAgent, "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:95.0) Gecko/20100101 Firefox/95.0");
                UtilsKt.header(httpRequestBuilder, HttpHeaders.Accept, "application/json");
                UtilsKt.header(httpRequestBuilder, HttpHeaders.AcceptLanguage, "en-US,en;q=0.5");
                UtilsKt.header(httpRequestBuilder, "x-apple-renewal", "true");
                HttpStatement httpStatementM = Format$$ExternalSyntheticOutline0.m(httpRequestBuilder, HttpMethod.Get, httpRequestBuilder, httpClient);
                c02251.L$4 = null;
                c02251.label = 1;
                objExecute = httpStatementM.execute(c02251);
                if (objExecute != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jsonImpl = c02251.L$4;
                ResultKt.throwOnFailure(objExecute);
                jsonImpl.getClass();
                AppleMusicSearchResponse appleMusicSearchResponse = (AppleMusicSearchResponse) jsonImpl.decodeFromString(AppleMusicSearchResponse.INSTANCE.serializer(), (String) objExecute);
                appleMusicSongsResult = appleMusicSearchResponse.results.songs;
                if (appleMusicSongsResult != null && (list = appleMusicSongsResult.data) != null) {
                    arrayList = new ArrayList();
                    for (AppleMusicSongData appleMusicSongData : list) {
                        AppleMusicResources appleMusicResources = appleMusicSearchResponse.resources;
                        if (appleMusicResources == null || (map = appleMusicResources.songs) == null || (appleMusicSongDetail = (AppleMusicSongDetail) map.get(appleMusicSongData.id)) == null) {
                            searchResult = null;
                        } else {
                            AppleMusicSongAttributes appleMusicSongAttributes = appleMusicSongDetail.attributes;
                            String str4 = appleMusicSongData.id;
                            String str5 = appleMusicSongAttributes.name;
                            String str6 = appleMusicSongAttributes.artistName;
                            String str7 = appleMusicSongAttributes.albumName;
                            Long l = appleMusicSongAttributes.durationInMillis;
                            Integer num = l != null ? new Integer(((int) l.longValue()) / CIOKt.DEFAULT_HTTP_POOL_SIZE) : null;
                            AppleMusicArtwork appleMusicArtwork = appleMusicSongAttributes.artwork;
                            searchResult = new SearchResult(str4, str5, str6, str7, num, (appleMusicArtwork == null || (str3 = appleMusicArtwork.url) == null) ? null : StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(str3, "{w}", "100", false), "{h}", "100", false), "{f}", "png", false));
                        }
                        if (searchResult != null) {
                            arrayList.add(searchResult);
                        }
                    }
                    ConnectionPool connectionPool = Timber.Forest;
                    arrayList.size();
                    connectionPool.getClass();
                    ConnectionPool.d(new Object[0]);
                    size = arrayList.size();
                    i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ConnectionPool connectionPool2 = Timber.Forest;
                        String str8 = ((SearchResult) obj).trackName;
                        connectionPool2.getClass();
                        ConnectionPool.v(new Object[0]);
                    }
                }
                return arrayList;
            }
            ResultKt.throwOnFailure(objExecute);
            HttpResponse httpResponse = (HttpResponse) objExecute;
            JsonImpl jsonImpl2 = appleJson;
            c02251.L$4 = jsonImpl2;
            c02251.label = 2;
            objExecute = HttpResponseKt.bodyAsText$default(httpResponse, null, c02251, 1, null);
            if (objExecute != coroutineSingletons) {
                jsonImpl = jsonImpl2;
                jsonImpl.getClass();
                AppleMusicSearchResponse appleMusicSearchResponse2 = (AppleMusicSearchResponse) jsonImpl.decodeFromString(AppleMusicSearchResponse.INSTANCE.serializer(), (String) objExecute);
                appleMusicSongsResult = appleMusicSearchResponse2.results.songs;
                if (appleMusicSongsResult != null) {
                    arrayList = new ArrayList();
                    while (r2.hasNext()) {
                    }
                    ConnectionPool connectionPool3 = Timber.Forest;
                    arrayList.size();
                    connectionPool3.getClass();
                    ConnectionPool.d(new Object[0]);
                    size = arrayList.size();
                    i = 0;
                    while (i < size) {
                    }
                }
                return arrayList;
            }
            return coroutineSingletons;
        } catch (Exception unused) {
            Timber.Forest.getClass();
            ConnectionPool.e$1(new Object[0]);
            return arrayList;
        }
    }
}
